package com.tencent.qcloud.core.http;

import com.tencent.qcloud.core.auth.QCloudCredentialProvider;
import com.tencent.qcloud.core.logger.QCloudLogger;
import com.tencent.qcloud.core.task.QCloudTask;
import com.tencent.qcloud.core.task.RetryStrategy;
import com.tencent.qcloud.core.task.TaskManager;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import okhttp3.Call;
import okhttp3.Dns;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;

/* loaded from: classes2.dex */
public final class QCloudHttpClient {
    public static final String HTTP_LOG_TAG = "QCloudHttp";
    public static final String QUIC_LOG_TAG = "QCloudQuic";
    public static volatile QCloudHttpClient gDefault;
    public static Map<Integer, NetworkClient> networkClientMap = new HashMap(2);
    public boolean dnsCache;
    public final Map<String, List<InetAddress>> dnsMap;
    public final DnsRepository dnsRepository;
    public final HttpLogger httpLogger;
    public Dns mDns;
    public EventListener.Factory mEventListenerFactory;
    public HostnameVerifier mHostnameVerifier;
    public String networkClientType;
    public final TaskManager taskManager;
    public final Set<String> verifiedHost;

    /* loaded from: classes2.dex */
    public static final class Builder {
        public OkHttpClient.Builder mBuilder;
        public NetworkClient networkClient;
        public QCloudHttpRetryHandler qCloudHttpRetryHandler;
        public RetryStrategy retryStrategy;
        public int connectionTimeout = 15000;
        public int socketTimeout = 30000;
        public boolean enableDebugLog = false;
        public List<String> prefetchHost = new LinkedList();
        public boolean dnsCache = false;

        public Builder addPrefetchHost(String str) {
            this.prefetchHost.add(str);
            return this;
        }

        public QCloudHttpClient build() {
            if (this.retryStrategy == null) {
                this.retryStrategy = RetryStrategy.DEFAULT;
            }
            QCloudHttpRetryHandler qCloudHttpRetryHandler = this.qCloudHttpRetryHandler;
            if (qCloudHttpRetryHandler != null) {
                this.retryStrategy.setRetryHandler(qCloudHttpRetryHandler);
            }
            if (this.mBuilder == null) {
                this.mBuilder = new OkHttpClient.Builder();
            }
            return new QCloudHttpClient(this, null);
        }

        public Builder dnsCache(boolean z) {
            this.dnsCache = z;
            return this;
        }

        public Builder enableDebugLog(boolean z) {
            this.enableDebugLog = z;
            return this;
        }

        public Builder setConnectionTimeout(int i) {
            if (i >= 3000) {
                this.connectionTimeout = i;
                return this;
            }
            throw new IllegalArgumentException("connection timeout must be larger than 10 seconds.");
        }

        public Builder setInheritBuilder(OkHttpClient.Builder builder) {
            this.mBuilder = builder;
            return this;
        }

        public Builder setNetworkClient(NetworkClient networkClient) {
            this.networkClient = networkClient;
            return this;
        }

        public Builder setQCloudHttpRetryHandler(QCloudHttpRetryHandler qCloudHttpRetryHandler) {
            this.qCloudHttpRetryHandler = qCloudHttpRetryHandler;
            return this;
        }

        public Builder setRetryStrategy(RetryStrategy retryStrategy) {
            this.retryStrategy = retryStrategy;
            return this;
        }

        public Builder setSocketTimeout(int i) {
            if (i >= 3000) {
                this.socketTimeout = i;
                return this;
            }
            throw new IllegalArgumentException("socket timeout must be larger than 10 seconds.");
        }
    }

    /* renamed from: com.tencent.qcloud.core.http.QCloudHttpClient$a */
    /* loaded from: classes2.dex */
    public class C3440a implements HostnameVerifier {
        public C3440a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            if (QCloudHttpClient.this.verifiedHost.size() > 0) {
                for (String str2 : QCloudHttpClient.this.verifiedHost) {
                    if (HttpsURLConnection.getDefaultHostnameVerifier().verify(str2, sSLSession)) {
                        return true;
                    }
                }
            }
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    /* renamed from: com.tencent.qcloud.core.http.QCloudHttpClient$b */
    /* loaded from: classes2.dex */
    public class C3441b implements Dns {
        public C3441b() {
        }

        @Override // okhttp3.Dns
        public List<InetAddress> lookup(String str) throws UnknownHostException {
            if (QCloudHttpClient.this.dnsMap.containsKey(str)) {
                return (List) QCloudHttpClient.this.dnsMap.get(str);
            }
            try {
                return Dns.SYSTEM.lookup(str);
            } catch (UnknownHostException unused) {
                QCloudLogger.m12404w(QCloudHttpClient.HTTP_LOG_TAG, "system dns failed, retry cache dns records.", new Object[0]);
                if (QCloudHttpClient.this.dnsCache) {
                    return QCloudHttpClient.this.dnsRepository.getDnsRecord(str);
                }
                throw new UnknownHostException("can not resolve host name " + str);
            }
        }
    }

    /* renamed from: com.tencent.qcloud.core.http.QCloudHttpClient$c */
    /* loaded from: classes2.dex */
    public class C3442c implements EventListener.Factory {
        public C3442c(QCloudHttpClient qCloudHttpClient) {
        }

        @Override // okhttp3.EventListener.Factory
        public EventListener create(Call call) {
            return new CallMetricsListener(call);
        }
    }

    public /* synthetic */ QCloudHttpClient(Builder builder, C3440a aVar) {
        this(builder);
    }

    public static QCloudHttpClient getDefault() {
        if (gDefault == null) {
            synchronized (QCloudHttpClient.class) {
                if (gDefault == null) {
                    gDefault = new Builder().build();
                }
            }
        }
        return gDefault;
    }

    private <T> HttpTask<T> handleRequest(HttpRequest<T> httpRequest, QCloudCredentialProvider qCloudCredentialProvider) {
        return new HttpTask<>(httpRequest, qCloudCredentialProvider, networkClientMap.get(Integer.valueOf(this.networkClientType.hashCode())));
    }

    private HostnameVerifier hostnameVerifier() {
        return this.mHostnameVerifier;
    }

    public void addDnsRecord(String str, String[] strArr) throws UnknownHostException {
        if (strArr.length > 0) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str2 : strArr) {
                arrayList.add(InetAddress.getByName(str2));
            }
            this.dnsMap.put(str, arrayList);
        }
    }

    public void addVerifiedHost(String str) {
        if (str != null) {
            this.verifiedHost.add(str);
        }
    }

    public List<HttpTask> getTasksByTag(String str) {
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            return arrayList;
        }
        for (QCloudTask qCloudTask : this.taskManager.snapshot()) {
            if ((qCloudTask instanceof HttpTask) && str.equals(qCloudTask.getTag())) {
                arrayList.add((HttpTask) qCloudTask);
            }
        }
        return arrayList;
    }

    public <T> HttpTask<T> resolveRequest(HttpRequest<T> httpRequest) {
        return handleRequest(httpRequest, null);
    }

    public void setDebuggable(boolean z) {
        this.httpLogger.setDebug(z || QCloudLogger.isLoggableOnLogcat(3, HTTP_LOG_TAG));
    }

    public void setNetworkClientType(Builder builder) {
        NetworkClient networkClient = builder.networkClient;
        if (networkClient != null) {
            String name = networkClient.getClass().getName();
            int hashCode = name.hashCode();
            if (!networkClientMap.containsKey(Integer.valueOf(hashCode))) {
                networkClient.init(builder, hostnameVerifier(), this.mDns, this.httpLogger);
                networkClientMap.put(Integer.valueOf(hashCode), networkClient);
            }
            this.networkClientType = name;
        }
    }

    public QCloudHttpClient(Builder builder) {
        this.networkClientType = OkHttpClientImpl.class.getName();
        this.dnsCache = true;
        this.mHostnameVerifier = new C3440a();
        this.mDns = new C3441b();
        this.mEventListenerFactory = new C3442c(this);
        this.verifiedHost = new HashSet(5);
        this.dnsMap = new HashMap(3);
        this.taskManager = TaskManager.getInstance();
        this.dnsRepository = DnsRepository.getInstance();
        this.httpLogger = new HttpLogger(false);
        setDebuggable(false);
        NetworkClient networkClient = builder.networkClient;
        networkClient = networkClient == null ? new OkHttpClientImpl() : networkClient;
        this.networkClientType = networkClient.getClass().getName();
        int hashCode = this.networkClientType.hashCode();
        if (!networkClientMap.containsKey(Integer.valueOf(hashCode))) {
            networkClient.init(builder, hostnameVerifier(), this.mDns, this.httpLogger);
            networkClientMap.put(Integer.valueOf(hashCode), networkClient);
        }
        this.dnsRepository.addPrefetchHosts(builder.prefetchHost);
        this.dnsRepository.init();
    }

    public <T> HttpTask<T> resolveRequest(QCloudHttpRequest<T> qCloudHttpRequest, QCloudCredentialProvider qCloudCredentialProvider) {
        return handleRequest(qCloudHttpRequest, qCloudCredentialProvider);
    }
}
