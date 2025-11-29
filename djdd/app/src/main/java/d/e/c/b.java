package d.e.c;

import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.SparseIntArray;
import com.ali.auth.third.login.LoginConstants;
import com.duoduo.data.model.h;
import com.duoduo.data.model.t;
import com.duoduo.dj.App;
import com.duoduo.media.e;
import com.duoduo.media.i;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.duoduo.util.m;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.p;
import d.e.b.f.l;
import i.b.a.j;
import i.b.a.o;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: DlAgentImpl.java */
/* loaded from: classes.dex */
public class b implements i {

    /* renamed from: c  reason: collision with root package name */
    private static final String f8196c = "DownloadAgentImpl";

    /* renamed from: d  reason: collision with root package name */
    private static HashSet<t> f8197d = new HashSet<>();

    /* renamed from: e  reason: collision with root package name */
    private static List<e> f8198e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private static HashMap<t, e> f8199f = new HashMap<>();

    /* renamed from: g  reason: collision with root package name */
    private static final String[] f8200g = {"LQ", "NQ", "HQ", "SQ"};

    /* renamed from: h  reason: collision with root package name */
    private static final int f8201h = 1;

    /* renamed from: i  reason: collision with root package name */
    private static b f8202i;

    /* renamed from: a  reason: collision with root package name */
    private d.e.c.a f8203a = new d.e.c.a();

    /* renamed from: b  reason: collision with root package name */
    private Handler f8204b = new c(this);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DlAgentImpl.java */
    /* loaded from: classes.dex */
    public class a implements MediaScannerConnection.OnScanCompletedListener {
        a() {
        }

        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
        public void onScanCompleted(String str, Uri uri) {
            com.duoduo.util.v0.a.c("ExternalStorage", "Scanned " + str + ":");
            StringBuilder sb = new StringBuilder();
            sb.append("-> uri=");
            sb.append(uri);
            com.duoduo.util.v0.a.c("ExternalStorage", sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DlAgentImpl.java */
    /* renamed from: d.e.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0209b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8206a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f8207b = new int[d.values().length];

        static {
            try {
                f8207b[d.WAITING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8207b[d.DOWNLOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8207b[d.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8207b[d.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8207b[d.PAUSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f8206a = new int[g.values().length];
            try {
                f8206a[g.STATE_CHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8206a[g.PROGRESS_REPORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8206a[g.FILE_LENGTH_REPORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8206a[g.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: DlAgentImpl.java */
    /* loaded from: classes.dex */
    private static class c extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<b> f8208a;

        c(b bVar) {
            this.f8208a = new WeakReference<>(bVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            h hVar = (h) message.obj;
            if (hVar != null) {
                b bVar = this.f8208a.get();
                int i2 = C0209b.f8206a[g.values()[message.what].ordinal()];
                if (i2 == 1) {
                    bVar.a(hVar, message.arg1);
                } else if (i2 == 2) {
                    bVar.e(hVar);
                } else if (i2 == 3) {
                    bVar.b(hVar, message.arg1);
                } else if (i2 == 4) {
                    if (!NetworkStateUtil.n()) {
                        bVar.h();
                        return;
                    }
                    try {
                        if (i.values()[message.arg1] == i.NOT_ENOUGH_SPACE) {
                            if (!e.x().c(hVar.f3631a.f3687a)) {
                                n0.d(g.TIP_NO_SPACE);
                            }
                            bVar.h();
                            return;
                        }
                    } catch (Exception e2) {
                        com.duoduo.util.v0.a.a(b.f8196c, e2);
                    }
                    bVar.a(hVar, d.FAILED.ordinal());
                }
            }
        }
    }

    private b() {
    }

    private boolean g() {
        h c2;
        Iterator<t> it = f8197d.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            e eVar = f8199f.get(it.next());
            if (!(eVar == null || (c2 = eVar.c()) == null || !c2.f3640j.a(h.DOWNLOAD))) {
                i2++;
            }
        }
        return i2 >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        for (e eVar : f8199f.values()) {
            if (eVar.d() == d.WAITING) {
                eVar.g();
            }
        }
        f8197d.clear();
        l();
    }

    private void i() {
        ArrayList arrayList = new ArrayList();
        for (e eVar : f8199f.values()) {
            if (eVar.d() == d.FAILED) {
                eVar.c(false);
                arrayList.add(eVar.c());
            }
        }
        if (arrayList.size() != 0) {
            j();
            d.e.c.a aVar = this.f8203a;
            if (aVar != null && aVar.c()) {
                c(this.f8203a.b());
            }
            l();
        }
    }

    private void j() {
        boolean g2 = g();
        com.duoduo.util.v0.a.c(f8196c, "StartALlTASK::" + g2);
        e eVar = null;
        for (e eVar2 : f8198e) {
            if (eVar2.d() != d.COMPLETED && eVar2.c().f3640j.a(h.DOWNLOAD)) {
                if (!g2) {
                    g2 = true;
                    eVar = eVar2;
                } else {
                    eVar2.c(false);
                }
            }
        }
        if (eVar != null) {
            c(eVar);
        }
    }

    private void k() {
        h c2;
        ArrayList arrayList = new ArrayList();
        Iterator<t> it = f8197d.iterator();
        while (it.hasNext()) {
            e eVar = f8199f.get(it.next());
            if (!(eVar == null || (c2 = eVar.c()) == null || c2.f3641k != d.DOWNLOADING)) {
                arrayList.add(c2);
            }
        }
        d.e.b.e.b.k().b(arrayList);
    }

    private void l() {
        com.duoduo.util.v0.a.c(o0.ACTION_DOWN, "更新全书：");
        i.b.a.c.e().c(new d.e.b.f.a0.a());
    }

    private void m() {
        e e2;
        if (!g() && (e2 = e()) != null) {
            c(e2);
        }
    }

    private void n() {
        if (!g()) {
            com.duoduo.util.v0.a.c(f8196c, "start next task");
            e e2 = e();
            if (e2 != null) {
                c(e2);
            } else {
                m();
            }
        }
    }

    private void o() {
        d.e.c.a aVar = this.f8203a;
        if (aVar != null && aVar.c()) {
            com.duoduo.util.v0.a.c(f8196c, "暂停正在缓存：");
            f8197d.remove(this.f8203a.a());
            this.f8203a.d();
        }
    }

    @Override // d.e.c.i
    public List<h> c(int i2) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<t, e> entry : f8199f.entrySet()) {
            e value = entry.getValue();
            if (entry.getKey().f3709a == i2) {
                h c2 = value.c();
                if (c2.f3640j.a(h.DOWNLOAD)) {
                    arrayList.add(c2);
                }
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return b(arrayList);
    }

    @Override // d.e.c.i
    public boolean d(int i2) {
        if (d.e.b.e.b.k().d(i2)) {
            return true;
        }
        List<h> c2 = c(i2);
        return (c2 == null || c2.size() == 0) ? false : true;
    }

    @Override // d.e.c.i
    public void e(t tVar) {
        e eVar = f8199f.get(tVar);
        if (eVar != null && eVar.d() != d.COMPLETED && eVar.d() != d.PAUSE) {
            com.duoduo.util.v0.a.b(f8196c, "downloadNextBlock");
            eVar.a();
        }
    }

    @Override // d.e.c.i
    public void f(t tVar) {
        e eVar = f8199f.get(tVar);
        if (eVar != null && eVar.d() != d.COMPLETED && eVar.d() != d.PAUSE) {
            eVar.a(false);
            f(eVar.c());
        }
    }

    @j(threadMode = o.MAIN)
    public void onEventNetworkStateChanged(l lVar) {
        if (lVar != null && lVar.f7858b) {
            i();
        }
    }

    @Override // d.e.c.i
    public List<h> b() {
        ArrayList arrayList = new ArrayList();
        SparseIntArray sparseIntArray = new SparseIntArray();
        for (e eVar : f8198e) {
            h c2 = eVar.c();
            if (c2 != null && c2.f3640j.a(h.DOWNLOAD)) {
                arrayList.add(i(c2));
                int i2 = sparseIntArray.get(c2.a().f3709a, -1);
                if (i2 == -1 || i2 < c2.n) {
                    sparseIntArray.put(c2.a().f3709a, c2.n);
                }
            }
        }
        int i3 = 0;
        while (i3 < arrayList.size()) {
            h hVar = (h) arrayList.get(i3);
            if (hVar.n < sparseIntArray.get(hVar.a().f3709a)) {
                arrayList.remove(i3);
            } else {
                i3++;
            }
        }
        return arrayList;
    }

    @Override // d.e.c.i
    public boolean a(int i2, int i3) {
        return d.e.b.e.b.k().e(i2, i3) || a(new t(i2, i3)) != null;
    }

    @Override // d.e.c.i
    public h d(t tVar) {
        e eVar = f8199f.get(tVar);
        if (eVar == null) {
            return null;
        }
        return h(eVar.c());
    }

    private e e() {
        for (e eVar : f8198e) {
            h c2 = eVar.c();
            if (c2 != null && eVar.d() == d.WAITING && c2.f3640j.a(h.DOWNLOAD)) {
                return eVar;
            }
        }
        return null;
    }

    private void f(h hVar) {
        if (hVar.f3640j.a(h.CACHE) && hVar.a().equals(this.f8203a.a())) {
            com.duoduo.util.v0.a.c(f8196c, "CACHE RELEASE");
            this.f8203a.d();
        }
        f8197d.remove(hVar.a());
        if (hVar.f3640j.a(h.DOWNLOAD)) {
            n();
        }
    }

    private boolean g(h hVar) {
        if (hVar.f3640j != f.Cache) {
            return false;
        }
        hVar.f3640j = f.CAndD;
        hVar.f3637g = b(hVar);
        d dVar = hVar.f3641k;
        if (dVar == d.COMPLETED) {
            if (e.x().c(hVar.f3631a.f3687a)) {
                p.b(hVar.f3638h, hVar.f3637g);
                return true;
            }
            p.c(hVar.f3638h, hVar.f3637g);
            return true;
        } else if (dVar == d.DOWNLOADING) {
            return true;
        } else {
            hVar.f3641k = d.WAITING;
            return true;
        }
    }

    private void d(h hVar) {
        hVar.f3641k = d.PAUSE;
        hVar.f3635e = 0L;
        hVar.f3636f = 0;
        d.e.b.e.b.k().b(hVar);
    }

    private h h(h hVar) {
        if (hVar == null) {
            return null;
        }
        if (hVar.f3641k == d.COMPLETED) {
            if (!p.p(hVar.f3638h) && !p.p(hVar.f3637g)) {
                d(hVar);
            }
        } else if (hVar.f3635e != 0 && !p.p(hVar.f3638h)) {
            d(hVar);
        }
        return hVar;
    }

    @Override // d.e.c.i
    public h a(t tVar) {
        e eVar = f8199f.get(tVar);
        if (eVar == null) {
            return null;
        }
        h c2 = eVar.c();
        if (!c2.f3640j.a(h.DOWNLOAD)) {
            return null;
        }
        return h(c2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(h hVar) {
        i.b.a.c.e().c(new d.e.b.f.a0.c(hVar, hVar.f3636f));
    }

    public static b d() {
        if (f8202i == null) {
            f8202i = new b();
            f8202i.f();
        }
        return f8202i;
    }

    @Override // d.e.c.i
    public h a(int i2) {
        List<h> e2 = d.e.b.e.b.k().e(i2);
        h hVar = null;
        if (!(e2 == null || e2.size() == 0)) {
            Iterator<h> it = e2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                h next = it.next();
                if (next.f3641k == d.COMPLETED) {
                    hVar = next;
                    break;
                } else if (hVar == null && next.n == 0) {
                    hVar = next;
                }
            }
            c(hVar);
        }
        return hVar;
    }

    @Override // d.e.c.i
    public void c(t tVar) {
        e eVar = f8199f.get(tVar);
        if (eVar != null && eVar.d() != d.DOWNLOADING && eVar.d() != d.COMPLETED) {
            if (g()) {
                eVar.c(true);
            } else {
                c(eVar);
            }
        }
    }

    private void f() {
        List<h> e2 = d.e.b.e.b.k().e();
        if (e2 != null) {
            for (h hVar : e2) {
                if (hVar.f3640j.a(h.DOWNLOAD) && hVar.f3641k != d.COMPLETED) {
                    hVar.f3641k = d.PAUSE;
                }
                long j2 = hVar.f3632b;
                if (j2 != 0) {
                    double d2 = hVar.f3635e;
                    Double.isNaN(d2);
                    double d3 = j2;
                    Double.isNaN(d3);
                    int i2 = (int) ((d2 * 100.0d) / d3);
                    if (i2 > 100) {
                        i2 = 100;
                    }
                    hVar.f3636f = i2;
                }
            }
            a(e2);
        }
        i.b.a.c.e().e(this);
    }

    private h i(h hVar) {
        if (hVar == null) {
            return null;
        }
        if (hVar.f3641k == d.COMPLETED) {
            if (hVar.n <= 0) {
                if (!p.p(hVar.f3638h) && !p.p(hVar.f3637g)) {
                    d(hVar);
                }
            } else if (!p.p(hVar.f3637g)) {
                d(hVar);
            }
        } else if (hVar.f3635e != 0 && !p.p(hVar.f3638h)) {
            d(hVar);
        }
        return hVar;
    }

    private static String c() {
        return d.e.c.c.d();
    }

    @Override // d.e.c.i
    public boolean b(int i2) {
        if (i2 < 0) {
            return true;
        }
        boolean d2 = d.e.b.e.b.k().d(i2);
        t a2 = d.e.b.a.a(i2);
        h d3 = d.e.b.e.b.k().d(a2);
        if (!d2) {
            if (!d.e.b.e.b.k().c(a2)) {
                List<h> c2 = c(i2);
                if (c2 == null || c2.size() == 0) {
                    return false;
                }
            } else if (d3 != null && !p.p(d3.f3638h)) {
                return false;
            }
        } else if (d3 != null && !p.p(d3.f3637g)) {
            return false;
        }
        return true;
    }

    private void c(e eVar) {
        HashSet<t> hashSet;
        if (eVar != null && (hashSet = f8197d) != null) {
            hashSet.add(eVar.e());
            eVar.h();
        }
    }

    @Override // d.e.c.i
    public void a() {
        k();
        d.e.c.a aVar = this.f8203a;
        if (aVar != null) {
            aVar.d();
        }
    }

    private void c(h hVar) {
        if (hVar != null && hVar.f3638h != null && hVar.f3640j.c() && hVar.f3638h.contains("/DJDD/PlayData/")) {
            hVar.f3638h = d().b(hVar.f3631a.f3687a, hVar.n);
            hVar.f3635e = 0L;
        }
    }

    @Override // d.e.c.i
    public void a(h hVar) {
        com.duoduo.util.v0.a.c(f8196c, "缓存：" + hVar.f3631a.f3688b);
        if (!f8197d.contains(hVar.a())) {
            e eVar = f8199f.get(hVar.a());
            if (eVar == null) {
                hVar.f3640j = f.Cache;
                hVar.f3641k = d.WAITING;
                d.e.b.e.b.k().a(hVar);
                e eVar2 = new e(hVar, this.f8204b);
                a(eVar2);
                o();
                this.f8203a = new d.e.c.a(eVar2, d.PAUSE);
                c(eVar2);
                return;
            }
            h c2 = eVar.c();
            if (c2 == null) {
                b(eVar);
                a(hVar);
            } else if (c2.f3640j.a(h.CACHE) && eVar.f()) {
                com.duoduo.util.v0.a.c(f8196c, "已经开始缓冲，不用重复开启");
            } else if (eVar.d() != d.COMPLETED || !p.p(c2.f3637g)) {
                if (c2.f3640j == f.Download) {
                    c2.f3640j = f.CAndD;
                    d.e.b.e.b.k().b(c2);
                }
                o();
                this.f8203a = new d.e.c.a(eVar, eVar.d());
                c(eVar);
            } else {
                com.duoduo.util.v0.a.c(f8196c, "已经缓冲完成，不用重复缓冲");
                e(c2);
            }
        }
    }

    @Override // d.e.c.i
    public void b(t tVar) {
        h c2;
        e eVar = f8199f.get(tVar);
        if (eVar == null) {
            d.e.b.e.b.k().a(tVar);
            i.b.a.c.e().c(new d.e.b.f.g());
            return;
        }
        eVar.i();
        if (f0.a(g.SP_DEL_DL_WITH_FILE, true) && (c2 = eVar.c()) != null) {
            p.d(c2.f3638h);
            p.d(c2.f3637g);
        }
        d.e.b.e.b.k().b(tVar);
        d.e.b.e.b.k().a(tVar);
        b(eVar);
        f8197d.remove(tVar);
        i.b.a.c.e().c(new d.e.b.f.g());
    }

    public String b(int i2, int i3) {
        String a2 = com.duoduo.util.i.a(7);
        if (i3 == 0) {
            return a2 + i2 + ".mp3.dat";
        }
        return a2 + i2 + LoginConstants.UNDER_LINE + i3 + ".dat";
    }

    public static String b(h hVar) {
        String str;
        if (hVar == null) {
            return null;
        }
        if (!k0.e(hVar.f3637g)) {
            return hVar.f3637g;
        }
        int i2 = hVar.n;
        if (i2 >= 0) {
            String[] strArr = f8200g;
            if (i2 <= strArr.length) {
                str = strArr[i2];
                String b2 = m.b(hVar.f3631a.f3688b);
                return new File(new File(c()), String.format(g.DOWNLOAD_FILE_SUFF + "%s[%s].%s", b2, str, hVar.f3634d)).getAbsolutePath();
            }
        }
        str = "LQ";
        String b22 = m.b(hVar.f3631a.f3688b);
        return new File(new File(c()), String.format(g.DOWNLOAD_FILE_SUFF + "%s[%s].%s", b22, str, hVar.f3634d)).getAbsolutePath();
    }

    @Override // d.e.c.i
    public boolean a(h hVar, boolean z) {
        if (f8197d.contains(hVar.a())) {
            h c2 = f8199f.get(hVar.a()).c();
            if (c2.a().equals(hVar.a()) && c2.f3640j == f.Cache) {
                c2.f3640j = f.CAndD;
                c2.f3637g = b(hVar);
                d.e.b.e.b.k().b(c2);
                i.b.a.c.e().c(new d.e.b.f.g());
                if (z) {
                    d.e.b.g.c.c().a(hVar.e().f3687a);
                }
            }
            return true;
        }
        e eVar = f8199f.get(hVar.a());
        if (eVar != null) {
            h c3 = eVar.c();
            if (g(c3)) {
                d.e.b.e.b.k().b(c3);
            }
        } else {
            hVar.f3640j = f.Download;
            hVar.f3641k = d.WAITING;
            d.e.b.e.b.k().a(hVar);
            a(new e(hVar, this.f8204b));
            if (z) {
                d.e.b.g.c.c().a(hVar.e().f3687a);
            }
        }
        if (z) {
            m();
        }
        i.b.a.c.e().c(new d.e.b.f.g());
        return true;
    }

    private List<h> b(List<h> list) {
        if (list == null) {
            return null;
        }
        for (h hVar : list) {
            h(hVar);
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(h hVar, int i2) {
        i.b.a.c.e().c(new d.e.b.f.a0.e(hVar, i2));
    }

    private void b(e eVar) {
        if (eVar != null) {
            f8199f.remove(eVar.e());
            f8198e.remove(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        if (r0 != 5) goto L_0x004d;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.duoduo.data.model.h r3, int r4) {
        /*
            r2 = this;
            d.e.c.d[] r0 = d.e.c.d.values()
            r4 = r0[r4]
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            com.duoduo.data.model.r r1 = r3.f3631a
            java.lang.String r1 = r1.f3688b
            r0.append(r1)
            java.lang.String r1 = ":  "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "DownloadAgentImpl"
            com.duoduo.util.v0.a.c(r1, r0)
            int[] r0 = d.e.c.b.C0209b.f8207b
            int r1 = r4.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L_0x004d
            r1 = 2
            if (r0 == r1) goto L_0x004d
            r1 = 3
            if (r0 == r1) goto L_0x003b
            r1 = 4
            if (r0 == r1) goto L_0x004a
            r1 = 5
            if (r0 == r1) goto L_0x004a
            goto L_0x004d
        L_0x003b:
            d.e.c.f r0 = r3.f3640j
            boolean r0 = r0.d()
            if (r0 == 0) goto L_0x004a
            java.lang.String r0 = r3.f3637g
            if (r0 == 0) goto L_0x004a
            r2.a(r0)
        L_0x004a:
            r2.f(r3)
        L_0x004d:
            i.b.a.c r0 = i.b.a.c.e()
            d.e.b.f.a0.d r1 = new d.e.b.f.a0.d
            r1.<init>(r3, r4)
            r0.c(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.c.b.a(com.duoduo.data.model.h, int):void");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    private void a(String str) {
        try {
            MediaScannerConnection.scanFile(App.d(), new String[]{str}, new String[]{"audio/aac", "audio/mp3", "audio/m4a", "audio/flac"}, new a());
        } catch (Exception unused) {
        }
    }

    private void a(e eVar) {
        if (eVar != null) {
            f8199f.put(eVar.e(), eVar);
            f8198e.add(0, eVar);
        }
    }

    private void a(List<h> list) {
        if (list != null) {
            for (h hVar : list) {
                c(hVar);
                e eVar = new e(hVar, this.f8204b);
                f8199f.put(hVar.a(), eVar);
                f8198e.add(eVar);
            }
        }
    }
}
