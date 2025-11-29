package p007b.p023c.p024a.p028d;

import android.content.Context;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.crypt.SDKCryptUtil;
import com.zzz.ipfssdk.sdkReport.Dao.ReportItemJsonWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p007b.p008a.p009a.p010a.C0576a;
import p007b.p008a.p009a.p011b.C0582f;
import p007b.p008a.p009a.p011b.C0583g;
import p007b.p023c.p024a.C0730H;
import p007b.p023c.p024a.p028d.p029a.C0760a;

/* renamed from: b.c.a.d.l */
public class RunnableC0771l implements Runnable {

    /* renamed from: a */
    public static RunnableC0771l f596a;

    /* renamed from: b */
    public String f597b;

    /* renamed from: c */
    public C0583g<ReportItemJsonWrapper> f598c;

    /* renamed from: d */
    public ConcurrentHashMap<String, ConcurrentLinkedQueue<ReportItemJsonWrapper>> f599d = new ConcurrentHashMap<>();

    /* renamed from: e */
    public LinkedBlockingDeque<Runnable> f600e = new LinkedBlockingDeque<>();

    /* renamed from: f */
    public AtomicBoolean f601f = new AtomicBoolean(false);

    /* renamed from: g */
    public volatile int f602g = 0;

    /* renamed from: h */
    public ArrayList<String> f603h;

    /* renamed from: i */
    public long f604i = 0;

    /* renamed from: a */
    public static RunnableC0771l m670a() {
        if (f596a == null) {
            synchronized (RunnableC0771l.class) {
                f596a = new RunnableC0771l();
            }
        }
        return f596a;
    }

    /* renamed from: a */
    public final String mo11707a(int i) {
        StringBuilder sb;
        String str;
        String str2 = this.f597b;
        if (str2 != null && !str2.equals("")) {
            if (i == 100) {
                sb = new StringBuilder();
                sb.append(this.f597b);
                str = "flowreport";
            } else if (i == 101) {
                sb = new StringBuilder();
                sb.append(this.f597b);
                str = "prereqreport";
            } else if (i == 102) {
                sb = new StringBuilder();
                sb.append(this.f597b);
                str = "p2pconnreport";
            }
            sb.append(str);
            return sb.toString();
        }
        return "";
    }

    /* renamed from: a */
    public void mo11708a(Context context) {
        C0576a.m13a().mo11201a(context);
        C0576a.m13a().mo11202a(true);
        C0760a.m582b().mo11208a(new C0582f("ormlite_default.db", 4));
        this.f598c = C0760a.m582b().mo11204a(C0730H.m414a().mo11496d(), ReportItemJsonWrapper.class);
        for (ReportItemJsonWrapper reportItemJsonWrapper : this.f598c.mo11226a()) {
            mo11709a(reportItemJsonWrapper);
        }
        new Thread(this).start();
    }

    /* renamed from: a */
    public void mo11709a(ReportItemJsonWrapper reportItemJsonWrapper) {
        String playId = reportItemJsonWrapper.getPlayId();
        if (playId != null && playId.length() != 0) {
            ConcurrentLinkedQueue<ReportItemJsonWrapper> concurrentLinkedQueue = this.f599d.get(playId);
            if (concurrentLinkedQueue == null) {
                concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                this.f599d.put(playId, concurrentLinkedQueue);
            }
            concurrentLinkedQueue.add(reportItemJsonWrapper);
        }
    }

    /* renamed from: a */
    public void mo11710a(ReportItemJsonWrapper reportItemJsonWrapper, String str) {
        String tempDecode = SDKCryptUtil.tempDecode(reportItemJsonWrapper.getTempEncodeData());
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "从数据库解密出原始json:" + tempDecode);
        mo11711a(new RunnableC0770k(this, reportItemJsonWrapper, SDKCryptUtil.nativeEncode(str, tempDecode)));
    }

    /* renamed from: a */
    public void mo11711a(Runnable runnable) {
        this.f600e.push(runnable);
    }

    /* renamed from: a */
    public void mo11712a(String str) {
        this.f597b = str;
        C0762c.m584a().mo11620c(str);
    }

    /* renamed from: a */
    public void mo11713a(String str, int i, String str2) {
        String tempEncode = SDKCryptUtil.tempEncode(str2);
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.f604i;
        this.f604i = j + 1;
        ReportItemJsonWrapper reportItemJsonWrapper = new ReportItemJsonWrapper(str, i, currentTimeMillis + j, tempEncode);
        this.f598c.mo11227a(reportItemJsonWrapper);
        ConcurrentLinkedQueue<ReportItemJsonWrapper> concurrentLinkedQueue = this.f599d.get(str);
        if (concurrentLinkedQueue == null) {
            concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
            this.f599d.put(str, concurrentLinkedQueue);
        }
        concurrentLinkedQueue.add(reportItemJsonWrapper);
    }

    /* renamed from: a */
    public void mo11714a(String str, int i, String str2, String str3) {
        String tempEncode = SDKCryptUtil.tempEncode(str2);
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.f604i;
        this.f604i = j + 1;
        ReportItemJsonWrapper reportItemJsonWrapper = new ReportItemJsonWrapper(str, i, currentTimeMillis + j, tempEncode);
        if (this.f598c.mo11227a(reportItemJsonWrapper)) {
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "UploadReportItem save report successfully!");
        }
        mo11711a(new RunnableC0769j(this, reportItemJsonWrapper, SDKCryptUtil.nativeEncode(str3, str2)));
    }

    /* renamed from: a */
    public synchronized void mo11715a(ArrayList<String> arrayList) {
        this.f603h = arrayList;
    }

    /* renamed from: b */
    public synchronized ArrayList<String> mo11716b() {
        return this.f603h;
    }

    /* renamed from: b */
    public synchronized void mo11717b(int i) {
        this.f602g = i;
    }

    /* renamed from: c */
    public synchronized int mo11718c() {
        return this.f602g;
    }

    /* renamed from: d */
    public void mo11719d() {
        String str = this.f597b;
        if (str != null && str.length() != 0) {
            Iterator<Map.Entry<String, ConcurrentLinkedQueue<ReportItemJsonWrapper>>> it = this.f599d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, ConcurrentLinkedQueue<ReportItemJsonWrapper>> next = it.next();
                String key = next.getKey();
                ConcurrentLinkedQueue<ReportItemJsonWrapper> value = next.getValue();
                String a = C0762c.m584a().mo11617a(key);
                if (a == null) {
                    C0762c.m584a().mo11619b(key);
                } else {
                    while (!value.isEmpty()) {
                        ReportItemJsonWrapper poll = value.poll();
                        if (poll != null) {
                            mo11710a(poll, a);
                        }
                    }
                    it.remove();
                    return;
                }
            }
        }
    }

    /* renamed from: e */
    public void mo11720e() {
        this.f601f.set(true);
    }

    public void run() {
        while (!this.f601f.get()) {
            mo11719d();
            try {
                Runnable poll = this.f600e.poll(1, TimeUnit.SECONDS);
                if (poll != null) {
                    poll.run();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
