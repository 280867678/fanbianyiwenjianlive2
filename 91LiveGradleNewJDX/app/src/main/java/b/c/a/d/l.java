package b.c.a.d;

import android.content.Context;
import b.a.a.a.a;
import b.a.a.b.f;
import b.a.a.b.g;
import b.c.a.H;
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

/* loaded from: classes2.dex */
public class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public static l f196a;

    /* renamed from: b  reason: collision with root package name */
    public String f197b;
    public g<ReportItemJsonWrapper> c;
    public ArrayList<String> h;
    public long i = 0;
    public volatile int g = 0;
    public AtomicBoolean f = new AtomicBoolean(false);
    public ConcurrentHashMap<String, ConcurrentLinkedQueue<ReportItemJsonWrapper>> d = new ConcurrentHashMap<>();
    public LinkedBlockingDeque<Runnable> e = new LinkedBlockingDeque<>();

    public static l a() {
        if (f196a == null) {
            synchronized (l.class) {
                f196a = new l();
            }
        }
        return f196a;
    }

    public final String a(int i) {
        StringBuilder sb;
        String str;
        String str2 = this.f197b;
        if (str2 != null && !str2.equals("")) {
            if (i == 100) {
                sb = new StringBuilder();
                sb.append(this.f197b);
                str = "flowreport";
            } else if (i == 101) {
                sb = new StringBuilder();
                sb.append(this.f197b);
                str = "prereqreport";
            } else if (i == 102) {
                sb = new StringBuilder();
                sb.append(this.f197b);
                str = "p2pconnreport";
            }
            sb.append(str);
            return sb.toString();
        }
        return "";
    }

    public void a(Context context) {
        a.a().a(context);
        a.a().a(true);
        b.c.a.d.a.a.b().a(new f("ormlite_default.db", 4));
        this.c = b.c.a.d.a.a.b().a(H.a().d(), ReportItemJsonWrapper.class);
        for (ReportItemJsonWrapper reportItemJsonWrapper : this.c.a()) {
            a(reportItemJsonWrapper);
        }
        new Thread(this).start();
    }

    public void a(ReportItemJsonWrapper reportItemJsonWrapper) {
        String playId = reportItemJsonWrapper.getPlayId();
        if (playId != null && playId.length() != 0) {
            ConcurrentLinkedQueue<ReportItemJsonWrapper> concurrentLinkedQueue = this.d.get(playId);
            if (concurrentLinkedQueue == null) {
                concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                this.d.put(playId, concurrentLinkedQueue);
            }
            concurrentLinkedQueue.add(reportItemJsonWrapper);
        }
    }

    public void a(ReportItemJsonWrapper reportItemJsonWrapper, String str) {
        String tempDecode = SDKCryptUtil.tempDecode(reportItemJsonWrapper.getTempEncodeData());
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "从数据库解密出原始json:" + tempDecode);
        a(new k(this, reportItemJsonWrapper, SDKCryptUtil.nativeEncode(str, tempDecode)));
    }

    public void a(Runnable runnable) {
        this.e.push(runnable);
    }

    public void a(String str) {
        this.f197b = str;
        c.a().c(str);
    }

    public void a(String str, int i, String str2) {
        String tempEncode = SDKCryptUtil.tempEncode(str2);
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.i;
        this.i = j + 1;
        ReportItemJsonWrapper reportItemJsonWrapper = new ReportItemJsonWrapper(str, i, currentTimeMillis + j, tempEncode);
        this.c.a((g<ReportItemJsonWrapper>) reportItemJsonWrapper);
        ConcurrentLinkedQueue<ReportItemJsonWrapper> concurrentLinkedQueue = this.d.get(str);
        if (concurrentLinkedQueue == null) {
            concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
            this.d.put(str, concurrentLinkedQueue);
        }
        concurrentLinkedQueue.add(reportItemJsonWrapper);
    }

    public void a(String str, int i, String str2, String str3) {
        String tempEncode = SDKCryptUtil.tempEncode(str2);
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.i;
        this.i = j + 1;
        ReportItemJsonWrapper reportItemJsonWrapper = new ReportItemJsonWrapper(str, i, currentTimeMillis + j, tempEncode);
        if (this.c.a((g<ReportItemJsonWrapper>) reportItemJsonWrapper)) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "UploadReportItem save report successfully!");
        }
        a(new j(this, reportItemJsonWrapper, SDKCryptUtil.nativeEncode(str3, str2)));
    }

    public synchronized void a(ArrayList<String> arrayList) {
        this.h = arrayList;
    }

    public synchronized ArrayList<String> b() {
        return this.h;
    }

    public synchronized void b(int i) {
        this.g = i;
    }

    public synchronized int c() {
        return this.g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
        if (r1.isEmpty() != false) goto L_0x0051;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
        r2 = r1.poll();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
        if (r2 == null) goto L_0x003f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
        a(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
        r0.remove();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d() {
        String str = this.f197b;
        if (str != null && str.length() != 0) {
            Iterator<Map.Entry<String, ConcurrentLinkedQueue<ReportItemJsonWrapper>>> it2 = this.d.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<String, ConcurrentLinkedQueue<ReportItemJsonWrapper>> next = it2.next();
                String key = next.getKey();
                ConcurrentLinkedQueue<ReportItemJsonWrapper> value = next.getValue();
                String a2 = c.a().a(key);
                if (a2 == null) {
                    c.a().b(key);
                }
            }
        }
    }

    public void e() {
        this.f.set(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!this.f.get()) {
            d();
            try {
                Runnable poll = this.e.poll(1L, TimeUnit.SECONDS);
                if (poll != null) {
                    poll.run();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
