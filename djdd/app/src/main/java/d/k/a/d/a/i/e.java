package d.k.a.d.a.i;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import com.ss.android.socialbase.downloader.f.a;
import d.k.a.d.a.d.c;
import d.k.a.d.a.d.d0;
import d.k.a.d.a.d.e;
import d.k.a.d.a.d.e0;
import d.k.a.d.a.d.f0;
import d.k.a.d.a.d.g;
import d.k.a.d.a.d.g0;
import d.k.a.d.a.d.l;
import d.k.a.d.a.d.m;
import d.k.a.d.a.d.n;
import d.k.a.d.a.d.o;
import d.k.a.d.a.d.p;
import d.k.a.d.a.d.q;
import d.k.a.d.a.d.t;
import d.k.a.d.a.d.u;
import d.k.a.d.a.d.y;
import d.k.a.d.a.d.z;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: IPCUtils.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static Handler f9925a = new Handler(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class a implements d.k.a.d.a.d.s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.m f9926a;

        a(d.k.a.d.a.d.m mVar) {
            this.f9926a = mVar;
        }

        @Override // d.k.a.d.a.d.s
        public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar, int i2) {
            if (cVar != null) {
                try {
                    this.f9926a.a(cVar, aVar, i2);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class b0 implements d.k.a.d.a.d.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.c f9929a;

        b0(d.k.a.d.a.d.c cVar) {
            this.f9929a = cVar;
        }

        @Override // d.k.a.d.a.d.d
        public boolean a(com.ss.android.socialbase.downloader.f.c cVar) {
            try {
                return this.f9929a.a(cVar);
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return false;
            }
        }

        @Override // d.k.a.d.a.d.d
        public boolean b(com.ss.android.socialbase.downloader.f.c cVar) {
            try {
                return this.f9929a.b(cVar);
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class c extends p.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d0 f9930a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f9931b;

        /* compiled from: IPCUtils.java */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.ss.android.socialbase.downloader.f.c f9932a;

            a(com.ss.android.socialbase.downloader.f.c cVar) {
                this.f9932a = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f9930a.f(this.f9932a);
            }
        }

        /* compiled from: IPCUtils.java */
        /* loaded from: classes.dex */
        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.ss.android.socialbase.downloader.f.c f9934a;

            b(com.ss.android.socialbase.downloader.f.c cVar) {
                this.f9934a = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f9930a.d(this.f9934a);
            }
        }

        /* compiled from: IPCUtils.java */
        /* renamed from: d.k.a.d.a.i.e$c$c  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0306c implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.ss.android.socialbase.downloader.f.c f9936a;

            RunnableC0306c(com.ss.android.socialbase.downloader.f.c cVar) {
                this.f9936a = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f9930a.a(this.f9936a);
            }
        }

        /* compiled from: IPCUtils.java */
        /* loaded from: classes.dex */
        class d implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.ss.android.socialbase.downloader.f.c f9938a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ com.ss.android.socialbase.downloader.d.a f9939b;

            d(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
                this.f9938a = cVar;
                this.f9939b = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f9930a.b(this.f9938a, this.f9939b);
            }
        }

        /* compiled from: IPCUtils.java */
        /* renamed from: d.k.a.d.a.i.e$c$e  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0307e implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.ss.android.socialbase.downloader.f.c f9941a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ com.ss.android.socialbase.downloader.d.a f9942b;

            RunnableC0307e(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
                this.f9941a = cVar;
                this.f9942b = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f9930a.c(this.f9941a, this.f9942b);
            }
        }

        /* compiled from: IPCUtils.java */
        /* loaded from: classes.dex */
        class f implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.ss.android.socialbase.downloader.f.c f9944a;

            f(com.ss.android.socialbase.downloader.f.c cVar) {
                this.f9944a = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f9930a.b(this.f9944a);
            }
        }

        /* compiled from: IPCUtils.java */
        /* loaded from: classes.dex */
        class g implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.ss.android.socialbase.downloader.f.c f9946a;

            g(com.ss.android.socialbase.downloader.f.c cVar) {
                this.f9946a = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f9930a.c(this.f9946a);
            }
        }

        /* compiled from: IPCUtils.java */
        /* loaded from: classes.dex */
        class h implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.ss.android.socialbase.downloader.f.c f9948a;

            h(com.ss.android.socialbase.downloader.f.c cVar) {
                this.f9948a = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f9930a.g(this.f9948a);
            }
        }

        /* compiled from: IPCUtils.java */
        /* loaded from: classes.dex */
        class i implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.ss.android.socialbase.downloader.f.c f9950a;

            i(com.ss.android.socialbase.downloader.f.c cVar) {
                this.f9950a = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f9930a.h(this.f9950a);
            }
        }

        /* compiled from: IPCUtils.java */
        /* loaded from: classes.dex */
        class j implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.ss.android.socialbase.downloader.f.c f9952a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ com.ss.android.socialbase.downloader.d.a f9953b;

            j(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
                this.f9952a = cVar;
                this.f9953b = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f9930a.a(this.f9952a, this.f9953b);
            }
        }

        /* compiled from: IPCUtils.java */
        /* loaded from: classes.dex */
        class k implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.ss.android.socialbase.downloader.f.c f9955a;

            k(com.ss.android.socialbase.downloader.f.c cVar) {
                this.f9955a = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f9930a.e(this.f9955a);
            }
        }

        c(d0 d0Var, boolean z) {
            this.f9930a = d0Var;
            this.f9931b = z;
        }

        @Override // d.k.a.d.a.d.p
        public int a() throws RemoteException {
            return this.f9930a.hashCode();
        }

        @Override // d.k.a.d.a.d.p
        public void b(com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
            if (this.f9931b) {
                e.f9925a.post(new f(cVar));
            } else {
                this.f9930a.b(cVar);
            }
        }

        @Override // d.k.a.d.a.d.p
        public void c(com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
            if (this.f9931b) {
                e.f9925a.post(new g(cVar));
            } else {
                this.f9930a.c(cVar);
            }
        }

        @Override // d.k.a.d.a.d.p
        public void d(com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
            if (this.f9931b) {
                e.f9925a.post(new b(cVar));
            } else {
                this.f9930a.d(cVar);
            }
        }

        @Override // d.k.a.d.a.d.p
        public void e(com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
            if (this.f9931b) {
                e.f9925a.post(new k(cVar));
            } else {
                this.f9930a.e(cVar);
            }
        }

        @Override // d.k.a.d.a.d.p
        public void f(com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
            if (this.f9931b) {
                e.f9925a.post(new a(cVar));
            } else {
                this.f9930a.f(cVar);
            }
        }

        @Override // d.k.a.d.a.d.p
        public void g(com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
            if (this.f9931b) {
                e.f9925a.post(new h(cVar));
            } else {
                this.f9930a.g(cVar);
            }
        }

        @Override // d.k.a.d.a.d.p
        public void h(com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
            if (this.f9931b) {
                e.f9925a.post(new i(cVar));
            } else {
                this.f9930a.h(cVar);
            }
        }

        @Override // d.k.a.d.a.d.p
        public void a(com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
            if (this.f9931b) {
                e.f9925a.post(new RunnableC0306c(cVar));
            } else {
                this.f9930a.a(cVar);
            }
        }

        @Override // d.k.a.d.a.d.p
        public void b(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) throws RemoteException {
            if (this.f9931b) {
                e.f9925a.post(new d(cVar, aVar));
            } else {
                this.f9930a.b(cVar, aVar);
            }
        }

        @Override // d.k.a.d.a.d.p
        public void c(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) throws RemoteException {
            if (this.f9931b) {
                e.f9925a.post(new RunnableC0307e(cVar, aVar));
            } else {
                this.f9930a.c(cVar, aVar);
            }
        }

        @Override // d.k.a.d.a.d.p
        public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) throws RemoteException {
            if (this.f9931b) {
                e.f9925a.post(new j(cVar, aVar));
            } else {
                this.f9930a.a(cVar, aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class c0 implements com.ss.android.socialbase.downloader.downloader.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.l f9957a;

        c0(d.k.a.d.a.d.l lVar) {
            this.f9957a = lVar;
        }

        @Override // com.ss.android.socialbase.downloader.downloader.i
        public int a(long j2) {
            try {
                return this.f9957a.a(j2);
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return 0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class d implements d.k.a.d.a.d.b0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.z f9958a;

        d(d.k.a.d.a.d.z zVar) {
            this.f9958a = zVar;
        }

        @Override // d.k.a.d.a.d.b0
        public boolean a(d.k.a.d.a.d.a0 a0Var) {
            try {
                return this.f9958a.a(e.a(a0Var));
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* renamed from: d.k.a.d.a.i.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class BinderC0308e extends y.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.a0 f9959a;

        BinderC0308e(d.k.a.d.a.d.a0 a0Var) {
            this.f9959a = a0Var;
        }

        @Override // d.k.a.d.a.d.y
        public void a(List<String> list) {
            this.f9959a.a(list);
        }

        @Override // d.k.a.d.a.d.y
        public boolean a() {
            return this.f9959a.a();
        }
    }

    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    static class f extends g.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.h f9960a;

        f(d.k.a.d.a.d.h hVar) {
            this.f9960a = hVar;
        }

        @Override // d.k.a.d.a.d.g
        public void a(int i2, int i3) {
            this.f9960a.a(i2, i3);
        }
    }

    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    static class g implements d.k.a.d.a.d.h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.g f9961a;

        g(d.k.a.d.a.d.g gVar) {
            this.f9961a = gVar;
        }

        @Override // d.k.a.d.a.d.h
        public void a(int i2, int i3) {
            try {
                this.f9961a.a(i2, i3);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class h implements d.k.a.d.a.d.w {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.u f9962a;

        h(d.k.a.d.a.d.u uVar) {
            this.f9962a = uVar;
        }

        @Override // d.k.a.d.a.d.w
        public boolean a(long j2, long j3, d.k.a.d.a.d.v vVar) {
            try {
                return this.f9962a.a(j2, j3, e.a(vVar));
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class i extends t.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.v f9963a;

        i(d.k.a.d.a.d.v vVar) {
            this.f9963a = vVar;
        }

        @Override // d.k.a.d.a.d.t
        public void a() throws RemoteException {
            this.f9963a.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class j implements com.ss.android.socialbase.downloader.downloader.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.e f9964a;

        j(d.k.a.d.a.d.e eVar) {
            this.f9964a = eVar;
        }

        @Override // com.ss.android.socialbase.downloader.downloader.r
        public long a(int i2, int i3) {
            try {
                return this.f9964a.a(i2, i3);
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return 0L;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class k extends a.AbstractBinderC0144a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.ss.android.socialbase.downloader.f.d f9965a;

        k(com.ss.android.socialbase.downloader.f.d dVar) {
            this.f9965a = dVar;
        }

        @Override // com.ss.android.socialbase.downloader.f.a
        public com.ss.android.socialbase.downloader.f.c a() throws RemoteException {
            return this.f9965a.a();
        }

        @Override // com.ss.android.socialbase.downloader.f.a
        public d.k.a.d.a.d.l b() throws RemoteException {
            return e.a(this.f9965a.f());
        }

        @Override // com.ss.android.socialbase.downloader.f.a
        public f0 c() throws RemoteException {
            return e.a(this.f9965a.j());
        }

        @Override // com.ss.android.socialbase.downloader.f.a
        public d.k.a.d.a.d.c d() throws RemoteException {
            return e.a(this.f9965a.k());
        }

        @Override // com.ss.android.socialbase.downloader.f.a
        public d.k.a.d.a.d.o e() throws RemoteException {
            return e.a(this.f9965a.c());
        }

        @Override // com.ss.android.socialbase.downloader.f.a
        public d.k.a.d.a.d.m f() throws RemoteException {
            return e.a(this.f9965a.d());
        }

        @Override // com.ss.android.socialbase.downloader.f.a
        public d.k.a.d.a.d.z g() throws RemoteException {
            return e.a(this.f9965a.h());
        }

        @Override // com.ss.android.socialbase.downloader.f.a
        public d.k.a.d.a.d.e h() throws RemoteException {
            return e.a(this.f9965a.g());
        }

        @Override // com.ss.android.socialbase.downloader.f.a
        public d.k.a.d.a.d.u i() throws RemoteException {
            return e.a(this.f9965a.i());
        }

        @Override // com.ss.android.socialbase.downloader.f.a
        public d.k.a.d.a.d.p j(int i2) throws RemoteException {
            return e.a(this.f9965a.c(d.k.a.d.a.i.d.d(i2)), i2 != d.k.a.d.a.b.h.SUB.ordinal());
        }

        @Override // com.ss.android.socialbase.downloader.f.a
        public d.k.a.d.a.d.n k() throws RemoteException {
            return e.a(this.f9965a.l());
        }

        @Override // com.ss.android.socialbase.downloader.f.a
        public int a(int i2) throws RemoteException {
            return this.f9965a.b(d.k.a.d.a.i.d.d(i2));
        }

        @Override // com.ss.android.socialbase.downloader.f.a
        public d.k.a.d.a.d.q j() throws RemoteException {
            return e.a(this.f9965a.e());
        }

        @Override // com.ss.android.socialbase.downloader.f.a
        public d.k.a.d.a.d.p a(int i2, int i3) throws RemoteException {
            return e.a(this.f9965a.a(d.k.a.d.a.i.d.d(i2), i3), i2 != d.k.a.d.a.b.h.SUB.ordinal());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class l implements d.k.a.d.a.d.c0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.o f9966a;

        l(d.k.a.d.a.d.o oVar) {
            this.f9966a = oVar;
        }

        @Override // d.k.a.d.a.d.c0
        public boolean a() {
            try {
                return this.f9966a.a();
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class m implements d.k.a.d.a.d.x {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.n f9967a;

        m(d.k.a.d.a.d.n nVar) {
            this.f9967a = nVar;
        }

        @Override // d.k.a.d.a.d.x
        public Uri a(String str, String str2) {
            try {
                return this.f9967a.a(str, str2);
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class o extends f0.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g0 f9969a;

        o(g0 g0Var) {
            this.f9969a = g0Var;
        }

        @Override // d.k.a.d.a.d.f0
        public void a(int i2, com.ss.android.socialbase.downloader.f.c cVar, String str, String str2) throws RemoteException {
            this.f9969a.a(i2, cVar, str, str2);
        }

        @Override // d.k.a.d.a.d.f0
        public boolean a(boolean z) throws RemoteException {
            return this.f9969a.a(z);
        }

        @Override // d.k.a.d.a.d.f0
        public String a() throws RemoteException {
            return this.f9969a.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class p extends c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.d f9970a;

        p(d.k.a.d.a.d.d dVar) {
            this.f9970a = dVar;
        }

        @Override // d.k.a.d.a.d.c
        public boolean a(com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
            return this.f9970a.a(cVar);
        }

        @Override // d.k.a.d.a.d.c
        public boolean b(com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
            return this.f9970a.b(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class q extends e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.ss.android.socialbase.downloader.downloader.r f9971a;

        q(com.ss.android.socialbase.downloader.downloader.r rVar) {
            this.f9971a = rVar;
        }

        @Override // d.k.a.d.a.d.e
        public long a(int i2, int i3) throws RemoteException {
            return this.f9971a.a(i2, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class r extends z.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.b0 f9972a;

        r(d.k.a.d.a.d.b0 b0Var) {
            this.f9972a = b0Var;
        }

        @Override // d.k.a.d.a.d.z
        public boolean a(d.k.a.d.a.d.y yVar) throws RemoteException {
            return this.f9972a.a(e.a(yVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class s extends n.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.x f9973a;

        s(d.k.a.d.a.d.x xVar) {
            this.f9973a = xVar;
        }

        @Override // d.k.a.d.a.d.n
        public Uri a(String str, String str2) throws RemoteException {
            return this.f9973a.a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class u extends u.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.w f9975a;

        u(d.k.a.d.a.d.w wVar) {
            this.f9975a = wVar;
        }

        @Override // d.k.a.d.a.d.u
        public boolean a(long j2, long j3, d.k.a.d.a.d.t tVar) throws RemoteException {
            return this.f9975a.a(j2, j3, e.a(tVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class v implements d.k.a.d.a.d.v {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.t f9976a;

        v(d.k.a.d.a.d.t tVar) {
            this.f9976a = tVar;
        }

        @Override // d.k.a.d.a.d.v
        public void a() {
            try {
                this.f9976a.a();
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class w extends m.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.s f9977a;

        w(d.k.a.d.a.d.s sVar) {
            this.f9977a = sVar;
        }

        @Override // d.k.a.d.a.d.m
        public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar, int i2) throws RemoteException {
            this.f9977a.a(cVar, aVar, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class y extends l.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.ss.android.socialbase.downloader.downloader.i f9979a;

        y(com.ss.android.socialbase.downloader.downloader.i iVar) {
            this.f9979a = iVar;
        }

        @Override // d.k.a.d.a.d.l
        public int a(long j2) throws RemoteException {
            return this.f9979a.a(j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class z extends o.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.c0 f9980a;

        z(d.k.a.d.a.d.c0 c0Var) {
            this.f9980a = c0Var;
        }

        @Override // d.k.a.d.a.d.o
        public boolean a() throws RemoteException {
            return this.f9980a.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class a0 implements g0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f0 f9927a;

        a0(f0 f0Var) {
            this.f9927a = f0Var;
        }

        @Override // d.k.a.d.a.d.g0
        public void a(int i2, com.ss.android.socialbase.downloader.f.c cVar, String str, String str2) {
            try {
                this.f9927a.a(i2, cVar, str, str2);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }

        @Override // d.k.a.d.a.d.g0
        public boolean a(boolean z) {
            try {
                return this.f9927a.a(z);
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return false;
            }
        }

        @Override // d.k.a.d.a.d.g0
        public String a() {
            try {
                return this.f9927a.a();
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class b extends d.k.a.d.a.d.j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.q f9928a;

        b(d.k.a.d.a.d.q qVar) {
            this.f9928a = qVar;
        }

        @Override // d.k.a.d.a.d.e0
        public void a(JSONObject jSONObject) {
            if (jSONObject != null) {
                try {
                    this.f9928a.a(jSONObject.toString());
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // d.k.a.d.a.d.e0
        public String b() {
            try {
                return this.f9928a.a();
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return "";
            }
        }

        @Override // d.k.a.d.a.d.j
        public int[] a() {
            try {
                return this.f9928a.b();
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class n implements d0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.p f9968a;

        n(d.k.a.d.a.d.p pVar) {
            this.f9968a = pVar;
        }

        @Override // d.k.a.d.a.d.d0
        public void a(com.ss.android.socialbase.downloader.f.c cVar) {
            try {
                this.f9968a.a(cVar);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }

        @Override // d.k.a.d.a.d.d0
        public void b(com.ss.android.socialbase.downloader.f.c cVar) {
            try {
                this.f9968a.b(cVar);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }

        @Override // d.k.a.d.a.d.d0
        public void c(com.ss.android.socialbase.downloader.f.c cVar) {
            try {
                this.f9968a.c(cVar);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }

        @Override // d.k.a.d.a.d.d0
        public void d(com.ss.android.socialbase.downloader.f.c cVar) {
            try {
                this.f9968a.d(cVar);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }

        @Override // d.k.a.d.a.d.d0
        public void e(com.ss.android.socialbase.downloader.f.c cVar) {
            try {
                this.f9968a.e(cVar);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }

        @Override // d.k.a.d.a.d.d0
        public void f(com.ss.android.socialbase.downloader.f.c cVar) {
            try {
                this.f9968a.f(cVar);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }

        @Override // d.k.a.d.a.d.d0
        public void g(com.ss.android.socialbase.downloader.f.c cVar) {
            try {
                this.f9968a.g(cVar);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }

        @Override // d.k.a.d.a.d.d0
        public void h(com.ss.android.socialbase.downloader.f.c cVar) {
            try {
                this.f9968a.h(cVar);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }

        @Override // d.k.a.d.a.d.d0
        public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
            try {
                this.f9968a.a(cVar, aVar);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }

        @Override // d.k.a.d.a.d.d0
        public void b(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
            try {
                this.f9968a.b(cVar, aVar);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }

        @Override // d.k.a.d.a.d.d0
        public void c(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
            try {
                this.f9968a.c(cVar, aVar);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class t implements d.k.a.d.a.d.a0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.d.y f9974a;

        t(d.k.a.d.a.d.y yVar) {
            this.f9974a = yVar;
        }

        @Override // d.k.a.d.a.d.a0
        public void a(List<String> list) {
            try {
                this.f9974a.a(list);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }

        @Override // d.k.a.d.a.d.a0
        public boolean a() {
            try {
                return this.f9974a.a();
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return false;
            }
        }
    }

    public static com.ss.android.socialbase.downloader.f.a a(com.ss.android.socialbase.downloader.f.d dVar) {
        if (dVar == null) {
            return null;
        }
        return new k(dVar);
    }

    public static d.k.a.d.a.d.p a(d0 d0Var, boolean z2) {
        if (d0Var == null) {
            return null;
        }
        return new c(d0Var, z2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IPCUtils.java */
    /* loaded from: classes.dex */
    public static class x extends q.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e0 f9978a;

        x(e0 e0Var) {
            this.f9978a = e0Var;
        }

        @Override // d.k.a.d.a.d.q
        public void a(String str) throws RemoteException {
            if (!TextUtils.isEmpty(str)) {
                try {
                    this.f9978a.a(new JSONObject(str));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // d.k.a.d.a.d.q
        public int[] b() throws RemoteException {
            e0 e0Var = this.f9978a;
            if (e0Var instanceof d.k.a.d.a.d.j) {
                return ((d.k.a.d.a.d.j) e0Var).a();
            }
            return null;
        }

        @Override // d.k.a.d.a.d.q
        public String a() throws RemoteException {
            return this.f9978a.b();
        }
    }

    public static f0 a(g0 g0Var) {
        if (g0Var == null) {
            return null;
        }
        return new o(g0Var);
    }

    public static d.k.a.d.a.d.c a(d.k.a.d.a.d.d dVar) {
        if (dVar == null) {
            return null;
        }
        return new p(dVar);
    }

    public static d.k.a.d.a.d.e a(com.ss.android.socialbase.downloader.downloader.r rVar) {
        if (rVar == null) {
            return null;
        }
        return new q(rVar);
    }

    public static d.k.a.d.a.d.z a(d.k.a.d.a.d.b0 b0Var) {
        if (b0Var == null) {
            return null;
        }
        return new r(b0Var);
    }

    public static d.k.a.d.a.d.n a(d.k.a.d.a.d.x xVar) {
        if (xVar == null) {
            return null;
        }
        return new s(xVar);
    }

    public static d.k.a.d.a.d.a0 a(d.k.a.d.a.d.y yVar) {
        if (yVar == null) {
            return null;
        }
        return new t(yVar);
    }

    public static d.k.a.d.a.d.u a(d.k.a.d.a.d.w wVar) {
        if (wVar == null) {
            return null;
        }
        return new u(wVar);
    }

    public static d.k.a.d.a.d.v a(d.k.a.d.a.d.t tVar) {
        if (tVar == null) {
            return null;
        }
        return new v(tVar);
    }

    public static d.k.a.d.a.d.m a(d.k.a.d.a.d.s sVar) {
        if (sVar == null) {
            return null;
        }
        return new w(sVar);
    }

    public static d.k.a.d.a.d.q a(e0 e0Var) {
        if (e0Var == null) {
            return null;
        }
        return new x(e0Var);
    }

    public static d.k.a.d.a.d.l a(com.ss.android.socialbase.downloader.downloader.i iVar) {
        if (iVar == null) {
            return null;
        }
        return new y(iVar);
    }

    public static d.k.a.d.a.d.o a(d.k.a.d.a.d.c0 c0Var) {
        if (c0Var == null) {
            return null;
        }
        return new z(c0Var);
    }

    public static com.ss.android.socialbase.downloader.f.d a(com.ss.android.socialbase.downloader.f.a aVar) {
        if (aVar == null) {
            return null;
        }
        try {
            com.ss.android.socialbase.downloader.f.d dVar = new com.ss.android.socialbase.downloader.f.d(aVar.a());
            dVar.a(a(aVar.b())).a(a(aVar.c())).a(a(aVar.e())).a(a(aVar.f())).a(a(aVar.j())).a(a(aVar.g())).a(a(aVar.i())).a(a(aVar.k())).a(a(aVar.d())).a(a(aVar.h()));
            d.k.a.d.a.d.p j2 = aVar.j(d.k.a.d.a.b.h.MAIN.ordinal());
            if (j2 != null) {
                dVar.a(j2.hashCode(), a(j2));
            }
            d.k.a.d.a.d.p j3 = aVar.j(d.k.a.d.a.b.h.SUB.ordinal());
            if (j3 != null) {
                dVar.b(j3.hashCode(), a(j3));
            }
            d.k.a.d.a.d.p j4 = aVar.j(d.k.a.d.a.b.h.NOTIFICATION.ordinal());
            if (j4 != null) {
                dVar.c(j4.hashCode(), a(j4));
            }
            a(dVar, aVar, d.k.a.d.a.b.h.MAIN);
            a(dVar, aVar, d.k.a.d.a.b.h.SUB);
            a(dVar, aVar, d.k.a.d.a.b.h.NOTIFICATION);
            return dVar;
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private static void a(com.ss.android.socialbase.downloader.f.d dVar, com.ss.android.socialbase.downloader.f.a aVar, d.k.a.d.a.b.h hVar) throws RemoteException {
        SparseArray<d0> sparseArray = new SparseArray<>();
        for (int i2 = 0; i2 < aVar.a(hVar.ordinal()); i2++) {
            d.k.a.d.a.d.p a2 = aVar.a(hVar.ordinal(), i2);
            if (a2 != null) {
                sparseArray.put(a2.a(), a(a2));
            }
        }
        dVar.a(sparseArray, hVar);
    }

    public static g0 a(f0 f0Var) {
        if (f0Var == null) {
            return null;
        }
        return new a0(f0Var);
    }

    public static d.k.a.d.a.d.d a(d.k.a.d.a.d.c cVar) {
        if (cVar == null) {
            return null;
        }
        return new b0(cVar);
    }

    public static com.ss.android.socialbase.downloader.downloader.i a(d.k.a.d.a.d.l lVar) {
        if (lVar == null) {
            return null;
        }
        return new c0(lVar);
    }

    public static d.k.a.d.a.d.s a(d.k.a.d.a.d.m mVar) {
        if (mVar == null) {
            return null;
        }
        return new a(mVar);
    }

    public static e0 a(d.k.a.d.a.d.q qVar) {
        if (qVar == null) {
            return null;
        }
        return new b(qVar);
    }

    public static d.k.a.d.a.d.b0 a(d.k.a.d.a.d.z zVar) {
        if (zVar == null) {
            return null;
        }
        return new d(zVar);
    }

    public static d.k.a.d.a.d.y a(d.k.a.d.a.d.a0 a0Var) {
        if (a0Var == null) {
            return null;
        }
        return new BinderC0308e(a0Var);
    }

    public static d.k.a.d.a.d.g a(d.k.a.d.a.d.h hVar) {
        if (hVar == null) {
            return null;
        }
        return new f(hVar);
    }

    public static d.k.a.d.a.d.h a(d.k.a.d.a.d.g gVar) {
        if (gVar == null) {
            return null;
        }
        return new g(gVar);
    }

    public static d.k.a.d.a.d.w a(d.k.a.d.a.d.u uVar) {
        if (uVar == null) {
            return null;
        }
        return new h(uVar);
    }

    public static d.k.a.d.a.d.t a(d.k.a.d.a.d.v vVar) {
        if (vVar == null) {
            return null;
        }
        return new i(vVar);
    }

    public static com.ss.android.socialbase.downloader.downloader.r a(d.k.a.d.a.d.e eVar) {
        if (eVar == null) {
            return null;
        }
        return new j(eVar);
    }

    public static d.k.a.d.a.d.c0 a(d.k.a.d.a.d.o oVar) {
        if (oVar == null) {
            return null;
        }
        return new l(oVar);
    }

    public static d.k.a.d.a.d.x a(d.k.a.d.a.d.n nVar) {
        if (nVar == null) {
            return null;
        }
        return new m(nVar);
    }

    public static d0 a(d.k.a.d.a.d.p pVar) {
        if (pVar == null) {
            return null;
        }
        return new n(pVar);
    }
}
