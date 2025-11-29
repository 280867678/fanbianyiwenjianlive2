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
    public C3435e localDnsCache = new C3435e(ContextHolder.getAppContext());
    public C3434d dnsFetcher = new C3434d();
    public Map<String, List<InetAddress>> dnsRecords = new ConcurrentHashMap();
    public Executor singleExecutor = Executors.newSingleThreadExecutor();

    /* renamed from: com.tencent.qcloud.core.http.DnsRepository$a */
    /* loaded from: classes2.dex */
    public class RunnableC3431a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ AbstractC3433c f10330b;

        public RunnableC3431a(AbstractC3433c cVar) {
            this.f10330b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            DnsRepository dnsRepository = DnsRepository.this;
            dnsRepository.addDnsRecordsMap(dnsRepository.localDnsCache.m12435a());
            DnsRepository dnsRepository2 = DnsRepository.this;
            dnsRepository2.addDnsRecordsMap(dnsRepository2.dnsFetcher.m12438a());
            DnsRepository.this.localDnsCache.m12434a(DnsRepository.this.dnsRecords);
            AbstractC3433c cVar = this.f10330b;
            if (cVar != null) {
                cVar.onComplete();
            }
        }
    }

    /* renamed from: com.tencent.qcloud.core.http.DnsRepository$b */
    /* loaded from: classes2.dex */
    public class RunnableC3432b implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ String f10332b;

        /* renamed from: c */
        public final /* synthetic */ List f10333c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC3433c f10334d;

        public RunnableC3432b(String str, List list, AbstractC3433c cVar) {
            this.f10332b = str;
            this.f10333c = list;
            this.f10334d = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!DnsRepository.this.sameInetAddresses((List) DnsRepository.this.dnsRecords.get(this.f10332b), this.f10333c)) {
                DnsRepository.this.dnsRecords.put(this.f10332b, this.f10333c);
                DnsRepository.this.localDnsCache.m12434a(DnsRepository.this.dnsRecords);
            }
            AbstractC3433c cVar = this.f10334d;
            if (cVar != null) {
                cVar.onComplete();
            }
        }
    }

    /* renamed from: com.tencent.qcloud.core.http.DnsRepository$c */
    /* loaded from: classes2.dex */
    public interface AbstractC3433c {
        void onComplete();
    }

    /* renamed from: com.tencent.qcloud.core.http.DnsRepository$d */
    /* loaded from: classes2.dex */
    public static class C3434d {

        /* renamed from: a */
        public int f10336a = 2;

        /* renamed from: b */
        public List<String> f10337b = new LinkedList();

        /* renamed from: a */
        public void m12436a(List<String> list) {
            this.f10337b.addAll(list);
        }

        /* renamed from: a */
        public Map<String, List<InetAddress>> m12438a() {
            List<InetAddress> a;
            HashMap hashMap = new HashMap();
            for (String str : this.f10337b) {
                if (!TextUtils.isEmpty(str) && (a = m12437a(str, this.f10336a)) != null) {
                    hashMap.put(str, a);
                }
            }
            return hashMap;
        }

        /* renamed from: a */
        public final List<InetAddress> m12437a(String str, int i) {
            if (i < 0) {
                return null;
            }
            try {
                return Dns.SYSTEM.lookup(str);
            } catch (UnknownHostException e) {
                e.printStackTrace();
                return m12437a(str, i - 1);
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
        for (int i = 0; i < list.size(); i++) {
            if (!list.get(i).getHostAddress().equals(list2.get(i).getHostAddress())) {
                return false;
            }
        }
        return true;
    }

    public void addPrefetchHosts(List<String> list) {
        this.dnsFetcher.m12436a(list);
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

    public void init(AbstractC3433c cVar) {
        this.singleExecutor.execute(new RunnableC3431a(cVar));
    }

    public void insertDnsRecordCache(String str, List<InetAddress> list, AbstractC3433c cVar) {
        this.singleExecutor.execute(new RunnableC3432b(str, list, cVar));
    }

    /* renamed from: com.tencent.qcloud.core.http.DnsRepository$e */
    /* loaded from: classes2.dex */
    public static class C3435e {

        /* renamed from: a */
        public String f10338a;

        public C3435e(Context context) {
            if (context != null) {
                this.f10338a = context.getCacheDir().getAbsolutePath().concat("/cosSdkDnsCache.db");
            }
        }

        /* renamed from: a */
        public void m12434a(Map<String, List<InetAddress>> map) {
            if (this.f10338a != null) {
                QCloudUtils.writeToFile(this.f10338a, QCloudUtils.toBytes(map));
            }
        }

        /* renamed from: a */
        public Map<String, List<InetAddress>> m12435a() {
            byte[] readBytesFromFile;
            String str = this.f10338a;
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
