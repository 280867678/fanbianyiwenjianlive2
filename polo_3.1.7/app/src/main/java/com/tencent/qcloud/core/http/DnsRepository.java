package com.tencent.qcloud.core.http;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.qcloud.core.util.ContextHolder;
import com.tencent.qcloud.core.util.QCloudUtils;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import okhttp3.Dns;

/* loaded from: classes2.dex */
public class DnsRepository {
    public static volatile DnsRepository instance;
    public e localDnsCache = new e(ContextHolder.getAppContext());
    public d dnsFetcher = new d();
    public Map<String, List<InetAddress>> dnsRecords = new ConcurrentHashMap();
    public Executor singleExecutor = Executors.newSingleThreadExecutor();

    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ c f6355b;

        public a(c cVar) {
            this.f6355b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            DnsRepository dnsRepository = DnsRepository.this;
            dnsRepository.addDnsRecordsMap(dnsRepository.localDnsCache.a());
            DnsRepository dnsRepository2 = DnsRepository.this;
            dnsRepository2.addDnsRecordsMap(dnsRepository2.dnsFetcher.a());
            DnsRepository.this.localDnsCache.a(DnsRepository.this.dnsRecords);
            c cVar = this.f6355b;
            if (cVar != null) {
                cVar.onComplete();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f6357b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ List f6358c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ c f6359d;

        public b(String str, List list, c cVar) {
            this.f6357b = str;
            this.f6358c = list;
            this.f6359d = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!DnsRepository.this.sameInetAddresses((List) DnsRepository.this.dnsRecords.get(this.f6357b), this.f6358c)) {
                DnsRepository.this.dnsRecords.put(this.f6357b, this.f6358c);
                DnsRepository.this.localDnsCache.a(DnsRepository.this.dnsRecords);
            }
            c cVar = this.f6359d;
            if (cVar != null) {
                cVar.onComplete();
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        void onComplete();
    }

    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public int f6361a = 2;

        /* renamed from: b  reason: collision with root package name */
        public List<String> f6362b = new LinkedList();

        public void a(List<String> list) {
            this.f6362b.addAll(list);
        }

        public Map<String, List<InetAddress>> a() {
            List<InetAddress> a2;
            HashMap hashMap = new HashMap();
            for (String str : this.f6362b) {
                if (!TextUtils.isEmpty(str) && (a2 = a(str, this.f6361a)) != null) {
                    hashMap.put(str, a2);
                }
            }
            return hashMap;
        }

        public final List<InetAddress> a(String str, int i2) {
            if (i2 < 0) {
                return null;
            }
            try {
                return Dns.SYSTEM.lookup(str);
            } catch (UnknownHostException e2) {
                e2.printStackTrace();
                return a(str, i2 - 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDnsRecordsMap(Map<String, List<InetAddress>> map) {
        if (map != null) {
            this.dnsRecords.putAll(map);
        }
    }

    public static DnsRepository getInstance() {
        if (instance == null) {
            synchronized (DnsRepository.class) {
                if (instance == null) {
                    instance = new DnsRepository();
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sameInetAddresses(List<InetAddress> list, List<InetAddress> list2) {
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (!list.get(i2).getHostAddress().equals(list2.get(i2).getHostAddress())) {
                return false;
            }
        }
        return true;
    }

    public void addPrefetchHosts(List<String> list) {
        this.dnsFetcher.a(list);
    }

    public List<InetAddress> getDnsRecord(String str) throws UnknownHostException {
        if (this.dnsRecords.containsKey(str)) {
            return this.dnsRecords.get(str);
        }
        throw new UnknownHostException(str);
    }

    public void init() {
        init(null);
    }

    public void insertDnsRecordCache(String str, List<InetAddress> list) {
        insertDnsRecordCache(str, list, null);
    }

    public void init(c cVar) {
        this.singleExecutor.execute(new a(cVar));
    }

    public void insertDnsRecordCache(String str, List<InetAddress> list, c cVar) {
        this.singleExecutor.execute(new b(str, list, cVar));
    }

    /* loaded from: classes2.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public String f6363a;

        public e(Context context) {
            if (context != null) {
                this.f6363a = context.getCacheDir().getAbsolutePath().concat("/cosSdkDnsCache.db");
            }
        }

        public void a(Map<String, List<InetAddress>> map) {
            if (this.f6363a != null) {
                QCloudUtils.writeToFile(this.f6363a, QCloudUtils.toBytes(map));
            }
        }

        public Map<String, List<InetAddress>> a() {
            byte[] readBytesFromFile;
            String str = this.f6363a;
            if (!(str == null || (readBytesFromFile = QCloudUtils.readBytesFromFile(str)) == null)) {
                Object object = QCloudUtils.toObject(readBytesFromFile);
                if (object instanceof Map) {
                    return (Map) object;
                }
            }
            return null;
        }
    }
}
