package com.liulishuo.filedownloader;

import android.text.TextUtils;
import android.util.SparseArray;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.DownloadTaskHunter;
import com.liulishuo.filedownloader.ITaskHunter;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import java.io.File;
import java.util.ArrayList;

/* renamed from: com.liulishuo.filedownloader.d */
/* loaded from: classes2.dex */
public class DownloadTask implements BaseDownloadTask, BaseDownloadTask.AbstractC4378b, DownloadTaskHunter.AbstractC4419a {

    /* renamed from: b */
    public static final int f25146b = 10;

    /* renamed from: d */
    private final ITaskHunter f25148d;

    /* renamed from: e */
    private final ITaskHunter.AbstractC4383a f25149e;

    /* renamed from: f */
    private int f25150f;

    /* renamed from: g */
    private ArrayList<BaseDownloadTask.AbstractC4377a> f25151g;

    /* renamed from: h */
    private final String f25152h;

    /* renamed from: i */
    private String f25153i;

    /* renamed from: j */
    private String f25154j;

    /* renamed from: k */
    private boolean f25155k;

    /* renamed from: l */
    private FileDownloadHeader f25156l;

    /* renamed from: m */
    private FileDownloadListener f25157m;

    /* renamed from: n */
    private SparseArray<Object> f25158n;

    /* renamed from: o */
    private Object f25159o;

    /* renamed from: p */
    private int f25160p = 0;

    /* renamed from: q */
    private boolean f25161q = false;

    /* renamed from: r */
    private boolean f25162r = false;

    /* renamed from: s */
    private int f25163s = 100;

    /* renamed from: t */
    private int f25164t = 10;

    /* renamed from: u */
    private boolean f25165u = false;

    /* renamed from: c */
    volatile int f25147c = 0;

    /* renamed from: v */
    private boolean f25166v = false;

    /* renamed from: x */
    private final Object f25168x = new Object();

    /* renamed from: y */
    private volatile boolean f25169y = false;

    /* renamed from: w */
    private final Object f25167w = new Object();

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4378b
    /* renamed from: P */
    public BaseDownloadTask mo11525P() {
        return this;
    }

    @Override // com.liulishuo.filedownloader.DownloadTaskHunter.AbstractC4419a
    /* renamed from: ac */
    public BaseDownloadTask.AbstractC4378b mo11423ac() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DownloadTask(String str) {
        this.f25152h = str;
        DownloadTaskHunter eVar = new DownloadTaskHunter(this, this.f25167w);
        this.f25148d = eVar;
        this.f25149e = eVar;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo11513a(int i) {
        this.f25148d.mo10939a(i);
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo11507a(String str) {
        return mo11505a(str, false);
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo11505a(String str, boolean z) {
        this.f25153i = str;
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "setPath %s", str);
        }
        this.f25155k = z;
        if (z) {
            this.f25154j = null;
        } else {
            this.f25154j = new File(str).getName();
        }
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo11509a(FileDownloadListener lVar) {
        this.f25157m = lVar;
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "setListener %s", lVar);
        }
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: b */
    public BaseDownloadTask mo11499b(int i) {
        this.f25163s = i;
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: c */
    public BaseDownloadTask mo11493c(int i) {
        this.f25164t = i;
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo11514a() {
        return mo11499b(-1);
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo11508a(Object obj) {
        this.f25159o = obj;
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "setTag %s", obj);
        }
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo11512a(int i, Object obj) {
        if (this.f25158n == null) {
            this.f25158n = new SparseArray<>(2);
        }
        this.f25158n.put(i, obj);
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo11504a(boolean z) {
        this.f25165u = z;
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo11511a(BaseDownloadTask.AbstractC4377a aVar) {
        mo11498b(aVar);
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: b */
    public BaseDownloadTask mo11498b(BaseDownloadTask.AbstractC4377a aVar) {
        if (this.f25151g == null) {
            this.f25151g = new ArrayList<>();
        }
        if (!this.f25151g.contains(aVar)) {
            this.f25151g.add(aVar);
        }
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: c */
    public boolean mo11492c(BaseDownloadTask.AbstractC4377a aVar) {
        ArrayList<BaseDownloadTask.AbstractC4377a> arrayList = this.f25151g;
        return arrayList != null && arrayList.remove(aVar);
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: d */
    public BaseDownloadTask mo11488d(int i) {
        this.f25160p = i;
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: a */
    public BaseDownloadTask mo11506a(String str, String str2) {
        m11501af();
        this.f25156l.m11191a(str, str2);
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: b */
    public BaseDownloadTask mo11496b(String str) {
        m11501af();
        this.f25156l.m11192a(str);
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: c */
    public BaseDownloadTask mo11491c(String str) {
        if (this.f25156l == null) {
            synchronized (this.f25168x) {
                if (this.f25156l == null) {
                    return this;
                }
            }
        }
        this.f25156l.m11190b(str);
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: b */
    public BaseDownloadTask mo11495b(boolean z) {
        this.f25161q = z;
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: c */
    public BaseDownloadTask mo11490c(boolean z) {
        this.f25162r = z;
        return this;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: b */
    public int mo11500b() {
        return mo11494c().mo11462a();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: c */
    public BaseDownloadTask.AbstractC4379c mo11494c() {
        return new C4414a();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: d */
    public boolean mo11489d() {
        if (mo11485f()) {
            FileDownloadLog.m11334d(this, "This task[%d] is running, if you want start the same task, please create a new one by FileDownloader#create", Integer.valueOf(mo11478k()));
            return false;
        }
        this.f25147c = 0;
        this.f25166v = false;
        this.f25169y = false;
        this.f25148d.mo11443h();
        return true;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: e */
    public boolean mo11487e() {
        return this.f25148d.mo11444g() != 0;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: f */
    public boolean mo11485f() {
        if (FileDownloader.m10981a().m10941n().mo11738a(this)) {
            return true;
        }
        return FileDownloadStatus.m11130b(mo11539B());
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: g */
    public boolean mo11483g() {
        return this.f25147c != 0;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: h */
    public int mo11481h() {
        if (!this.f25166v) {
            return m11502ae();
        }
        throw new IllegalStateException("If you start the task manually, it means this task doesn't belong to a queue, so you must not invoke BaseDownloadTask#ready() or InQueueTask#enqueue() before you start() this method. For detail: If this task doesn't belong to a queue, what is just an isolated task, you just need to invoke BaseDownloadTask#start() to start this task, that's all. In other words, If this task doesn't belong to a queue, you must not invoke BaseDownloadTask#ready() method or InQueueTask#enqueue() method before invoke BaseDownloadTask#start(), If you do that and if there is the same listener object to start a queue in another thread, this task may be assembled by the queue, in that case, when you invoke BaseDownloadTask#start() manually to start this task or this task is started by the queue, there is an exception buried in there, because this task object is started two times without declare BaseDownloadTask#reuse() : 1. you invoke BaseDownloadTask#start() manually;  2. the queue start this task automatically.");
    }

    /* renamed from: ae */
    private int m11502ae() {
        if (!mo11487e()) {
            if (!mo11483g()) {
                mo11521T();
            }
            this.f25148d.mo11447e();
            return mo11478k();
        } else if (mo11485f()) {
            throw new IllegalStateException(FileDownloadUtils.m11304a("This task is running %d, if you want to start the same task, please create a new one by FileDownloader.create", Integer.valueOf(mo11478k())));
        } else {
            throw new IllegalStateException("This task is dirty to restart, If you want to reuse this task, please invoke #reuse method manually and retry to restart again." + this.f25148d.toString());
        }
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: i */
    public boolean mo11480i() {
        boolean f;
        synchronized (this.f25167w) {
            f = this.f25148d.mo11445f();
        }
        return f;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: j */
    public boolean mo11479j() {
        return mo11480i();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: k */
    public int mo11478k() {
        int i = this.f25150f;
        if (i != 0) {
            return i;
        }
        if (TextUtils.isEmpty(this.f25153i) || TextUtils.isEmpty(this.f25152h)) {
            return 0;
        }
        int a = FileDownloadUtils.m11306a(this.f25152h, this.f25153i, this.f25155k);
        this.f25150f = a;
        return a;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: l */
    public int mo11477l() {
        return mo11478k();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: m */
    public String mo11476m() {
        return this.f25152h;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: n */
    public int mo11475n() {
        return this.f25163s;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: o */
    public int mo11474o() {
        return this.f25164t;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: p */
    public String mo11473p() {
        return this.f25153i;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: q */
    public boolean mo11472q() {
        return this.f25155k;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: r */
    public String mo11471r() {
        return this.f25154j;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: s */
    public String mo11470s() {
        return FileDownloadUtils.m11305a(mo11473p(), mo11472q(), mo11471r());
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: t */
    public FileDownloadListener mo11469t() {
        return this.f25157m;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: u */
    public int mo11468u() {
        return mo11467v();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: v */
    public int mo11467v() {
        if (this.f25148d.mo11442i() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) this.f25148d.mo11442i();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: w */
    public long mo11466w() {
        return this.f25148d.mo11442i();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: x */
    public int mo11465x() {
        return mo11464y();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: y */
    public int mo11464y() {
        if (this.f25148d.mo11441j() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) this.f25148d.mo11441j();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: z */
    public long mo11463z() {
        return this.f25148d.mo11441j();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: A */
    public int mo11540A() {
        return this.f25148d.mo10938b();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: B */
    public byte mo11539B() {
        return this.f25148d.mo11444g();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: C */
    public boolean mo11538C() {
        return this.f25165u;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: D */
    public Throwable mo11537D() {
        return mo11536E();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: E */
    public Throwable mo11536E() {
        return this.f25148d.mo11440k();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: F */
    public boolean mo11535F() {
        return this.f25148d.mo11438m();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: G */
    public Object mo11534G() {
        return this.f25159o;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: e */
    public Object mo11486e(int i) {
        SparseArray<Object> sparseArray = this.f25158n;
        if (sparseArray == null) {
            return null;
        }
        return sparseArray.get(i);
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: H */
    public boolean mo11533H() {
        return mo11532I();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: I */
    public boolean mo11532I() {
        return this.f25148d.mo11437n();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: J */
    public String mo11531J() {
        return this.f25148d.mo11436o();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: K */
    public int mo11530K() {
        return this.f25160p;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: L */
    public int mo11529L() {
        return this.f25148d.mo11439l();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: M */
    public boolean mo11528M() {
        return this.f25161q;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: N */
    public boolean mo11527N() {
        return this.f25148d.mo11435p();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask
    /* renamed from: O */
    public boolean mo11526O() {
        return this.f25162r;
    }

    /* renamed from: af */
    private void m11501af() {
        if (this.f25156l == null) {
            synchronized (this.f25168x) {
                if (this.f25156l == null) {
                    this.f25156l = new FileDownloadHeader();
                }
            }
        }
    }

    @Override // com.liulishuo.filedownloader.DownloadTaskHunter.AbstractC4419a
    /* renamed from: ab */
    public FileDownloadHeader mo11424ab() {
        return this.f25156l;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4378b
    /* renamed from: V */
    public void mo11519V() {
        this.f25169y = true;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4378b
    /* renamed from: W */
    public void mo11518W() {
        this.f25148d.mo11434q();
        if (FileDownloadList.m11253a().m11250a(this)) {
            this.f25169y = false;
        }
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4378b
    /* renamed from: X */
    public void mo11517X() {
        m11502ae();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4378b
    /* renamed from: Y */
    public void mo11516Y() {
        m11502ae();
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4378b
    /* renamed from: Z */
    public Object mo11515Z() {
        return this.f25167w;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4378b
    /* renamed from: aa */
    public boolean mo11503aa() {
        ArrayList<BaseDownloadTask.AbstractC4377a> arrayList = this.f25151g;
        return arrayList != null && arrayList.size() > 0;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4378b
    /* renamed from: U */
    public boolean mo11520U() {
        return this.f25169y;
    }

    @Override // com.liulishuo.filedownloader.DownloadTaskHunter.AbstractC4419a
    /* renamed from: d */
    public void mo11414d(String str) {
        this.f25154j = str;
    }

    @Override // com.liulishuo.filedownloader.DownloadTaskHunter.AbstractC4419a
    /* renamed from: ad */
    public ArrayList<BaseDownloadTask.AbstractC4377a> mo11422ad() {
        return this.f25151g;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4378b
    /* renamed from: Q */
    public ITaskHunter.AbstractC4383a mo11524Q() {
        return this.f25149e;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4378b
    /* renamed from: f */
    public boolean mo11484f(int i) {
        return mo11478k() == i;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4378b
    /* renamed from: b */
    public boolean mo11497b(FileDownloadListener lVar) {
        return mo11469t() == lVar;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4378b
    /* renamed from: R */
    public boolean mo11523R() {
        return FileDownloadStatus.m11133a(mo11539B());
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4378b
    /* renamed from: S */
    public int mo11522S() {
        return this.f25147c;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4378b
    /* renamed from: g */
    public void mo11482g(int i) {
        this.f25147c = i;
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4378b
    /* renamed from: T */
    public void mo11521T() {
        int i;
        if (mo11469t() != null) {
            i = mo11469t().hashCode();
        } else {
            i = hashCode();
        }
        this.f25147c = i;
    }

    public String toString() {
        return FileDownloadUtils.m11304a("%d@%s", Integer.valueOf(mo11478k()), super.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DownloadTask.java */
    /* renamed from: com.liulishuo.filedownloader.d$a */
    /* loaded from: classes2.dex */
    public static final class C4414a implements BaseDownloadTask.AbstractC4379c {

        /* renamed from: a */
        private final DownloadTask f25170a;

        private C4414a(DownloadTask dVar) {
            this.f25170a = dVar;
            this.f25170a.f25166v = true;
        }

        @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4379c
        /* renamed from: a */
        public int mo11462a() {
            int k = this.f25170a.mo11478k();
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "add the task[%d] to the queue", Integer.valueOf(k));
            }
            FileDownloadList.m11253a().m11241c(this.f25170a);
            return k;
        }
    }
}
