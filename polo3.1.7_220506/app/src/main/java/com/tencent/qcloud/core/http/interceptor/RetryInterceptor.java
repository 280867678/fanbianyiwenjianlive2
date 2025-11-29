package com.tencent.qcloud.core.http.interceptor;

import android.support.p004v7.widget.RecyclerView;
import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudServiceException;
import com.tencent.qcloud.core.http.HttpConfiguration;
import com.tencent.qcloud.core.http.HttpTask;
import com.tencent.qcloud.core.http.QCloudHttpClient;
import com.tencent.qcloud.core.logger.QCloudLogger;
import com.tencent.qcloud.core.task.RetryStrategy;
import com.tencent.qcloud.core.task.TaskManager;
import com.tencent.qcloud.core.util.QCloudUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.security.cert.CertificateException;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* loaded from: classes2.dex */
public class RetryInterceptor implements Interceptor {
    public static final int MIN_CLOCK_SKEWED_OFFSET = 600;
    public static final int NETWORK_DETECT_RETRY_DELAY = 3000;
    public static volatile Map<String, C3452b> hostReliables = new HashMap();
    public RetryStrategy.WeightAndReliableAddition additionComputer = new RetryStrategy.WeightAndReliableAddition();
    public RetryStrategy retryStrategy;

    /* renamed from: com.tencent.qcloud.core.http.interceptor.RetryInterceptor$b */
    /* loaded from: classes2.dex */
    public static class C3452b {

        /* renamed from: a */
        public int f10344a;

        /* renamed from: com.tencent.qcloud.core.http.interceptor.RetryInterceptor$b$a */
        /* loaded from: classes2.dex */
        public class C3453a extends TimerTask {
            public C3453a(C3452b bVar) {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
            }
        }

        public C3452b(String str) {
            this.f10344a = 2;
            C3453a aVar = new C3453a(this);
            new Timer(str + "reliable").schedule(aVar, 300000L, 300000L);
        }

        /* renamed from: a */
        public final synchronized void m12430a() {
            if (this.f10344a > 0) {
                this.f10344a--;
            }
        }

        /* renamed from: b */
        public final synchronized int m12428b() {
            return this.f10344a;
        }

        /* renamed from: c */
        public final synchronized void m12426c() {
            if (this.f10344a < 4) {
                this.f10344a++;
            }
        }
    }

    public RetryInterceptor(RetryStrategy retryStrategy) {
        this.retryStrategy = retryStrategy;
    }

    private void decreaseHostAccess(String str) {
        C3452b bVar = hostReliables.get(str);
        if (bVar != null) {
            bVar.m12430a();
        } else {
            hostReliables.put(str, new C3452b(str));
        }
    }

    private Response executeTaskOnce(Interceptor.Chain chain, Request request, HttpTask httpTask) throws IOException {
        try {
            if (!httpTask.isCanceled()) {
                return processSingleRequest(chain, request);
            }
            throw new IOException("CANCELED");
        } catch (ProtocolException e) {
            if (e.getMessage() != null && e.getMessage().contains("HTTP 204 had non-zero Content-Length: ")) {
                return new Response.Builder().request(request).message(e.toString()).code(TbsListener.ErrorCode.APK_INVALID).protocol(Protocol.HTTP_1_1).build();
            }
            e.printStackTrace();
            throw e;
        } catch (IOException e2) {
            e2.printStackTrace();
            throw e2;
        }
    }

    private int getHostReliable(String str) {
        C3452b bVar = hostReliables.get(str);
        if (bVar != null) {
            return bVar.m12428b();
        }
        return 2;
    }

    private void increaseHostReliable(String str) {
        C3452b bVar = hostReliables.get(str);
        if (bVar != null) {
            bVar.m12426c();
        } else {
            hostReliables.put(str, new C3452b(str));
        }
    }

    private boolean isRecoverable(IOException iOException) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            return iOException instanceof SocketTimeoutException;
        }
        return (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException);
    }

    private boolean isUserCancelled(IOException iOException) {
        return (iOException == null || iOException.getMessage() == null || !iOException.getMessage().toLowerCase().equals("canceled")) ? false : true;
    }

    private boolean shouldRetry(Request request, Response response, int i, int i2, long j, IOException iOException, int i3) {
        if (isUserCancelled(iOException)) {
            return false;
        }
        int hostReliable = getHostReliable(request.url().host());
        int retryAddition = this.additionComputer.getRetryAddition(i2, hostReliable);
        QCloudLogger.m12408i(QCloudHttpClient.HTTP_LOG_TAG, String.format(Locale.ENGLISH, "attempts = %d, weight = %d, reliable = %d, addition = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(hostReliable), Integer.valueOf(retryAddition)), new Object[0]);
        if (this.retryStrategy.shouldRetry(i, System.nanoTime() - j, retryAddition) && this.retryStrategy.getQCloudHttpRetryHandler().shouldRetry(request, response, iOException)) {
            return (iOException != null && isRecoverable(iOException)) || i3 == 500 || i3 == 502 || i3 == 503 || i3 == 504;
        }
        return false;
    }

    public String getClockSkewError(Response response, int i) {
        if (response == null || i != 403) {
            return null;
        }
        if (response.request().method().toUpperCase().equals("HEAD")) {
            return QCloudServiceException.ERR0R_REQUEST_IS_EXPIRED;
        }
        ResponseBody body = response.body();
        if (body == null) {
            return null;
        }
        try {
            BufferedSource source = body.source();
            source.request(RecyclerView.FOREVER_NS);
            String readString = source.buffer().clone().readString(Charset.forName("UTF-8"));
            Pattern compile = Pattern.compile("<Code>(RequestTimeTooSkewed|AccessDenied)</Code>");
            Pattern compile2 = Pattern.compile("<Message>Request has expired</Message>");
            Matcher matcher = compile.matcher(readString);
            Matcher matcher2 = compile2.matcher(readString);
            if (!matcher.find()) {
                return null;
            }
            String group = matcher.group(1);
            if (QCloudServiceException.ERR0R_REQUEST_TIME_TOO_SKEWED.equals(group)) {
                return QCloudServiceException.ERR0R_REQUEST_TIME_TOO_SKEWED;
            }
            if (!"AccessDenied".equals(group)) {
                return null;
            }
            if (matcher2.find()) {
                return QCloudServiceException.ERR0R_REQUEST_IS_EXPIRED;
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        return processRequest(chain, request, (HttpTask) TaskManager.getInstance().get((String) request.tag()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d5, code lost:
        r3 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0119, code lost:
        r3 = r6;
        com.tencent.qcloud.core.logger.QCloudLogger.m12408i(com.tencent.qcloud.core.http.QCloudHttpClient.HTTP_LOG_TAG, "%s ends for %s, code is %d", r22, r3, java.lang.Integer.valueOf(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x012c, code lost:
        r2 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Response processRequest(Interceptor.Chain chain, Request request, HttpTask httpTask) throws IOException {
        IOException iOException;
        int i;
        IOException e;
        if (httpTask == null || httpTask.isCanceled()) {
            throw new IOException("CANCELED");
        }
        long nanoTime = System.nanoTime();
        IOException iOException2 = null;
        Response response = null;
        int i2 = 0;
        while (true) {
            long nextDelay = this.retryStrategy.getNextDelay(i2);
            if (nextDelay > 0) {
                try {
                    TimeUnit.MILLISECONDS.sleep(nextDelay);
                } catch (InterruptedException unused) {
                }
            }
            if (!QCloudUtils.isNetworkConnected()) {
                try {
                    TimeUnit.MILLISECONDS.sleep(3000L);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                if (!QCloudUtils.isNetworkConnected()) {
                    iOException = new IOException(new QCloudClientException("NetworkNotConnected"));
                    break;
                }
            }
            QCloudLogger.m12408i(QCloudHttpClient.HTTP_LOG_TAG, "%s start to execute, attempts is %d", request, Integer.valueOf(i2));
            int i3 = i2 + 1;
            try {
                response = executeTaskOnce(chain, request, httpTask);
                i = response.code();
                response = response;
                e = iOException2;
            } catch (IOException e3) {
                e = e3;
                i = -1;
            }
            String header = response != null ? response.header("Date") : iOException2;
            if (e != null || !response.isSuccessful()) {
                String clockSkewError = getClockSkewError(response, i);
                if (clockSkewError != null) {
                    QCloudLogger.m12408i(QCloudHttpClient.HTTP_LOG_TAG, "%s failed for %s", request, clockSkewError);
                    if (header != null && HttpConfiguration.calculateGlobalTimeOffset(header, new Date()) > 2) {
                        IOException iOException3 = new IOException(new QCloudServiceException("client clock skewed").setErrorCode(clockSkewError));
                        response = response;
                        iOException = iOException3;
                    }
                } else if (!shouldRetry(request, response, i3, httpTask.getWeight(), nanoTime, e, i) || httpTask.isCanceled()) {
                    break;
                } else {
                    QCloudLogger.m12408i(QCloudHttpClient.HTTP_LOG_TAG, "%s failed for %s, code is %d", request, e, Integer.valueOf(i));
                    this.retryStrategy.onTaskEnd(false, e);
                    response = response;
                    i2 = i3;
                    iOException2 = null;
                }
            } else {
                if (header != null) {
                    HttpConfiguration.calculateGlobalTimeOffset(header, new Date(), 600);
                }
                increaseHostReliable(request.url().host());
                this.retryStrategy.onTaskEnd(true, iOException2);
            }
        }
        if (iOException == null) {
            return response;
        }
        decreaseHostAccess(request.url().host());
        this.retryStrategy.onTaskEnd(false, iOException);
        throw iOException;
    }

    public Response processSingleRequest(Interceptor.Chain chain, Request request) throws IOException {
        return chain.proceed(request);
    }
}
