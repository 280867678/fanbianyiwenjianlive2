package com.liulishuo.filedownloader;

import android.text.TextUtils;
import android.util.SparseArray;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.DownloadTaskHunter;
import com.liulishuo.filedownloader.ITaskHunter;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import java.io.File;
import java.util.ArrayList;

/* renamed from: com.liulishuo.filedownloader.d */
/* loaded from: classes2.dex */
public class DownloadTask implements BaseDownloadTask, BaseDownloadTask.AbstractC4767b, DownloadTaskHunter.AbstractC4808a {

    /* renamed from: b */
    public static final int f27330b = 10;

    /* renamed from: d */
    private final ITaskHunter f27332d;

    /* renamed from: e */
    private final ITaskHunter.AbstractC4772a f27333e;

    /* renamed from: f */
    private int f27334f;

    /* renamed from: g */
    private ArrayList<BaseDownloadTask.AbstractC4766a> f27335g;

    /* renamed from: h */
    private final String f27336h;

    /* renamed from: i */
    private String f27337i;

    /* renamed from: j */
    private String f27338j;

    /* renamed from: k */
    private boolean f27339k;

    /* renamed from: l */
    private FileDownloadHeader f27340l;

    /* renamed from: m */
    private FileDownloadListener f27341m;

    /* renamed from: n */
    private SparseArray<Object> f27342n;

    /* renamed from: o */
    private Object f27343o;

    /* renamed from: p */
    private int f27344p = 0;

    /* renamed from: q */
    private boolean f27345q = false;

    /* renamed from: r */
    private boolean f27346r = false;

    /* renamed from: s */
    private int f27347s = 100;

    /* renamed from: t */
    private int f27348t = 10;

    /* renamed from: u */
    private boolean f27349u = false;

    /* renamed from: c */
    volatile int f27331c = 0;

    /* renamed from: v */
    private boolean f27350v = false;

    /* renamed from: x */
    private final Object f27352x = new Object();

    /* renamed from: y */
    private volatile boolean f27353y = false;

    /* renamed from: w */
    private final Object f27351w = new Object();

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4767b
    /* renamed from: P */
    public BaseDownloadTask mo13927P() {
        return this;
    }

    @Override // com.liulishuo.filedownloader.DownloadTaskHunter.AbstractC4808a
    /* renamed from: ac */
    public BaseDownloadTask.AbstractC4767b mo13825ac() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DownloadTask(String str) {
        this.f27336h = str;
        DownloadTaskHunter eVar = new DownloadTaskHunter(this, this.f27351w);
        this.f27332d = eVar;
        this.f27333e = eVar;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo13915a(int i) {
        this.f27332d.mo13341a(i);
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo13909a(String str) {
        return mo13907a(str, false);
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo13907a(String str, boolean z) {
        this.f27337i = str;
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "setPath %s", str);
        }
        this.f27339k = z;
        if (z) {
            this.f27338j = null;
        } else {
            this.f27338j = new File(str).getName();
        }
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo13911a(FileDownloadListener lVar) {
        this.f27341m = lVar;
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "setListener %s", lVar);
        }
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: b */
    public BaseDownloadTask mo13901b(int i) {
        this.f27347s = i;
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: c */
    public BaseDownloadTask mo13895c(int i) {
        this.f27348t = i;
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo13916a() {
        return mo13901b(-1);
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo13910a(Object obj) {
        this.f27343o = obj;
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "setTag %s", obj);
        }
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo13914a(int i, Object obj) {
        if (this.f27342n == null) {
            this.f27342n = new SparseArray<>(2);
        }
        this.f27342n.put(i, obj);
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo13906a(boolean z) {
        this.f27349u = z;
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo13913a(BaseDownloadTask.AbstractC4766a aVar) {
        mo13900b(aVar);
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: b */
    public BaseDownloadTask mo13900b(BaseDownloadTask.AbstractC4766a aVar) {
        if (this.f27335g == null) {
            this.f27335g = new ArrayList<>();
        }
        if (!this.f27335g.contains(aVar)) {
            this.f27335g.add(aVar);
        }
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: c */
    public boolean mo13894c(BaseDownloadTask.AbstractC4766a aVar) {
        ArrayList<BaseDownloadTask.AbstractC4766a> arrayList = this.f27335g;
        return arrayList != null && arrayList.remove(aVar);
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: d */
    public BaseDownloadTask mo13890d(int i) {
        this.f27344p = i;
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo13908a(String str, String str2) {
        m13903af();
        this.f27340l.m13593a(str, str2);
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: b */
    public BaseDownloadTask mo13898b(String str) {
        m13903af();
        this.f27340l.m13594a(str);
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: c */
    public BaseDownloadTask mo13893c(String str) {
        if (this.f27340l == null) {
            synchronized (this.f27352x) {
                if (this.f27340l == null) {
                    return this;
                }
            }
        }
        this.f27340l.m13592b(str);
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: b */
    public BaseDownloadTask mo13897b(boolean z) {
        this.f27345q = z;
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: c */
    public BaseDownloadTask mo13892c(boolean z) {
        this.f27346r = z;
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: b */
    public int mo13902b() {
        return mo13896c().mo13864a();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: c */
    public BaseDownloadTask.AbstractC4768c mo13896c() {
        return new C4803a();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: d */
    public boolean mo13891d() {
        if (mo13887f()) {
            FileDownloadLog.m13736d(this, "This task[%d] is running, if you want start the same task, please create a new one by FileDownloader#create", Integer.valueOf(mo13880k()));
            return false;
        }
        this.f27331c = 0;
        this.f27350v = false;
        this.f27353y = false;
        this.f27332d.mo13845h();
        return true;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: e */
    public boolean mo13889e() {
        return this.f27332d.mo13846g() != 0;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: f */
    public boolean mo13887f() {
        if (FileDownloader.m13383a().m13343n().mo14140a(this)) {
            return true;
        }
        return FileDownloadStatus.m13532b(mo13941B());
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: g */
    public boolean mo13885g() {
        return this.f27331c != 0;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: h */
    public int mo13883h() {
        if (!this.f27350v) {
            return m13904ae();
        }
        throw new IllegalStateException("If you start the task manually, it means this task doesn't belong to a queue, so you must not invoke BaseDownloadTask#ready() or InQueueTask#enqueue() before you start() this method. For detail: If this task doesn't belong to a queue, what is just an isolated task, you just need to invoke BaseDownloadTask#start() to start this task, that's all. In other words, If this task doesn't belong to a queue, you must not invoke BaseDownloadTask#ready() method or InQueueTask#enqueue() method before invoke BaseDownloadTask#start(), If you do that and if there is the same listener object to start a queue in another thread, this task may be assembled by the queue, in that case, when you invoke BaseDownloadTask#start() manually to start this task or this task is started by the queue, there is an exception buried in there, because this task object is started two times without declare BaseDownloadTask#reuse() : 1. you invoke BaseDownloadTask#start() manually;  2. the queue start this task automatically.");
    }

    /* renamed from: ae */
    private int m13904ae() {
        if (!mo13889e()) {
            if (!mo13885g()) {
                mo13923T();
            }
            this.f27332d.mo13849e();
            return mo13880k();
        } else if (mo13887f()) {
            throw new IllegalStateException(FileDownloadUtils.m13706a("This task is running %d, if you want to start the same task, please create a new one by FileDownloader.create", Integer.valueOf(mo13880k())));
        } else {
            throw new IllegalStateException("This task is dirty to restart, If you want to reuse this task, please invoke #reuse method manually and retry to restart again." + this.f27332d.toString());
        }
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: i */
    public boolean mo13882i() {
        boolean f;
        synchronized (this.f27351w) {
            f = this.f27332d.mo13847f();
        }
        return f;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: j */
    public boolean mo13881j() {
        return mo13882i();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: k */
    public int mo13880k() {
        int i = this.f27334f;
        if (i != 0) {
            return i;
        }
        if (TextUtils.isEmpty(this.f27337i) || TextUtils.isEmpty(this.f27336h)) {
            return 0;
        }
        int a = FileDownloadUtils.m13708a(this.f27336h, this.f27337i, this.f27339k);
        this.f27334f = a;
        return a;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: l */
    public int mo13879l() {
        return mo13880k();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: m */
    public String mo13878m() {
        return this.f27336h;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: n */
    public int mo13877n() {
        return this.f27347s;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: o */
    public int mo13876o() {
        return this.f27348t;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: p */
    public String mo13875p() {
        return this.f27337i;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: q */
    public boolean mo13874q() {
        return this.f27339k;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: r */
    public String mo13873r() {
        return this.f27338j;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: s */
    public String mo13872s() {
        return FileDownloadUtils.m13707a(mo13875p(), mo13874q(), mo13873r());
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: t */
    public FileDownloadListener mo13871t() {
        return this.f27341m;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: u */
    public int mo13870u() {
        return mo13869v();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: v */
    public int mo13869v() {
        if (this.f27332d.mo13844i() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) this.f27332d.mo13844i();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: w */
    public long mo13868w() {
        return this.f27332d.mo13844i();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: x */
    public int mo13867x() {
        return mo13866y();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: y */
    public int mo13866y() {
        if (this.f27332d.mo13843j() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) this.f27332d.mo13843j();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: z */
    public long mo13865z() {
        return this.f27332d.mo13843j();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: A */
    public int mo13942A() {
        return this.f27332d.mo13340b();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: B */
    public byte mo13941B() {
        return this.f27332d.mo13846g();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: C */
    public boolean mo13940C() {
        return this.f27349u;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: D */
    public Throwable mo13939D() {
        return mo13938E();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: E */
    public Throwable mo13938E() {
        return this.f27332d.mo13842k();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: F */
    public boolean mo13937F() {
        return this.f27332d.mo13840m();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: G */
    public Object mo13936G() {
        return this.f27343o;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: e */
    public Object mo13888e(int i) {
        SparseArray<Object> sparseArray = this.f27342n;
        if (sparseArray == null) {
            return null;
        }
        return sparseArray.get(i);
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: H */
    public boolean mo13935H() {
        return mo13934I();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: I */
    public boolean mo13934I() {
        return this.f27332d.mo13839n();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: J */
    public String mo13933J() {
        return this.f27332d.mo13838o();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: K */
    public int mo13932K() {
        return this.f27344p;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: L */
    public int mo13931L() {
        return this.f27332d.mo13841l();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: M */
    public boolean mo13930M() {
        return this.f27345q;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: N */
    public boolean mo13929N() {
        return this.f27332d.mo13837p();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: O */
    public boolean mo13928O() {
        return this.f27346r;
    }

    /* renamed from: af */
    private void m13903af() {
        if (this.f27340l == null) {
            synchronized (this.f27352x) {
                if (this.f27340l == null) {
                    this.f27340l = new FileDownloadHeader();
                }
            }
        }
    }

    @Override // com.liulishuo.filedownloader.DownloadTaskHunter.AbstractC4808a
    /* renamed from: ab */
    public FileDownloadHeader mo13826ab() {
        return this.f27340l;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4767b
    /* renamed from: V */
    public void mo13921V() {
        this.f27353y = true;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4767b
    /* renamed from: W */
    public void mo13920W() {
        this.f27332d.mo13836q();
        if (FileDownloadList.m13655a().m13652a(this)) {
            this.f27353y = false;
        }
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4767b
    /* renamed from: X */
    public void mo13919X() {
        m13904ae();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4767b
    /* renamed from: Y */
    public void mo13918Y() {
        m13904ae();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4767b
    /* renamed from: Z */
    public Object mo13917Z() {
        return this.f27351w;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4767b
    /* renamed from: aa */
    public boolean mo13905aa() {
        ArrayList<BaseDownloadTask.AbstractC4766a> arrayList = this.f27335g;
        return arrayList != null && arrayList.size() > 0;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4767b
    /* renamed from: U */
    public boolean mo13922U() {
        return this.f27353y;
    }

    @Override // com.liulishuo.filedownloader.DownloadTaskHunter.AbstractC4808a
    /* renamed from: d */
    public void mo13816d(String str) {
        this.f27338j = str;
    }

    @Override // com.liulishuo.filedownloader.DownloadTaskHunter.AbstractC4808a
    /* renamed from: ad */
    public ArrayList<BaseDownloadTask.AbstractC4766a> mo13824ad() {
        return this.f27335g;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4767b
    /* renamed from: Q */
    public ITaskHunter.AbstractC4772a mo13926Q() {
        return this.f27333e;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4767b
    /* renamed from: f */
    public boolean mo13886f(int i) {
        return mo13880k() == i;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4767b
    /* renamed from: b */
    public boolean mo13899b(FileDownloadListener lVar) {
        return mo13871t() == lVar;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4767b
    /* renamed from: R */
    public boolean mo13925R() {
        return FileDownloadStatus.m13535a(mo13941B());
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4767b
    /* renamed from: S */
    public int mo13924S() {
        return this.f27331c;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4767b
    /* renamed from: g */
    public void mo13884g(int i) {
        this.f27331c = i;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4767b
    /* renamed from: T */
    public void mo13923T() {
        int i;
        if (mo13871t() != null) {
            i = mo13871t().hashCode();
        } else {
            i = hashCode();
        }
        this.f27331c = i;
    }

    public String toString() {
        return FileDownloadUtils.m13706a("%d@%s", Integer.valueOf(mo13880k()), super.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DownloadTask.java */
    /* renamed from: com.liulishuo.filedownloader.d$a */
    /* loaded from: classes2.dex */
    public static final class C4803a implements BaseDownloadTask.AbstractC4768c {

        /* renamed from: a */
        private final DownloadTask f27354a;

        private C4803a(DownloadTask dVar) {
            this.f27354a = dVar;
            this.f27354a.f27350v = true;
        }

        @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4768c
        /* renamed from: a */
        public int mo13864a() {
            int k = this.f27354a.mo13880k();
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "add the task[%d] to the queue", Integer.valueOf(k));
            }
            FileDownloadList.m13655a().m13643c(this.f27354a);
            return k;
        }
    }
}
