package p006b.p053n.p054a;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.AbstractC0623h;
import androidx.lifecycle.AbstractC0631n;
import androidx.lifecycle.AbstractC0639s;
import androidx.lifecycle.C0630m;
import androidx.lifecycle.C0640t;
import androidx.lifecycle.C0646u;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p006b.p020d.C0940h;
import p006b.p028g.p037k.C1074a;
import p006b.p053n.p055b.C1238c;

/* renamed from: b.n.a.b */
/* loaded from: classes.dex */
public class C1230b extends AbstractC1229a {

    /* renamed from: a */
    static boolean f6039a = false;

    /* renamed from: b */
    private final AbstractC0623h f6040b;

    /* renamed from: c */
    private final C1233c f6041c;

    /* renamed from: b.n.a.b$a */
    /* loaded from: classes.dex */
    public static class C1231a<D> extends C0630m<D> implements C1238c.AbstractC1241c<D> {

        /* renamed from: k */
        private final int f6042k;

        /* renamed from: l */
        private final Bundle f6043l;

        /* renamed from: m */
        private final C1238c<D> f6044m;

        /* renamed from: n */
        private AbstractC0623h f6045n;

        /* renamed from: o */
        private C1232b<D> f6046o;

        /* renamed from: p */
        private C1238c<D> f6047p;

        @Override // p006b.p053n.p055b.C1238c.AbstractC1241c
        /* renamed from: a */
        public void mo21165a(C1238c<D> c1238c, D d) {
            if (C1230b.f6039a) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                mo21213l(d);
                return;
            }
            if (C1230b.f6039a) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            mo23936j(d);
        }

        @Override // androidx.lifecycle.LiveData
        /* renamed from: h */
        protected void mo21216h() {
            if (C1230b.f6039a) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f6044m.m21170v();
        }

        @Override // androidx.lifecycle.LiveData
        /* renamed from: i */
        protected void mo21215i() {
            if (C1230b.f6039a) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f6044m.m21169w();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        /* renamed from: k */
        public void mo21214k(AbstractC0631n<? super D> abstractC0631n) {
            super.mo21214k(abstractC0631n);
            this.f6045n = null;
        }

        @Override // androidx.lifecycle.C0630m, androidx.lifecycle.LiveData
        /* renamed from: l */
        public void mo21213l(D d) {
            super.mo21213l(d);
            C1238c<D> c1238c = this.f6047p;
            if (c1238c != null) {
                c1238c.m21172t();
                this.f6047p = null;
            }
        }

        /* renamed from: m */
        C1238c<D> m21212m(boolean z) {
            if (C1230b.f6039a) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f6044m.m21190b();
            this.f6044m.m21191a();
            C1232b<D> c1232b = this.f6046o;
            if (c1232b != null) {
                mo21214k(c1232b);
                if (z) {
                    throw null;
                }
            }
            this.f6044m.m21167y(this);
            if (c1232b == null) {
                if (!z) {
                    return this.f6044m;
                }
                this.f6044m.m21172t();
                return this.f6047p;
            }
            throw null;
        }

        /* renamed from: n */
        public void m21211n(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f6042k);
            printWriter.print(" mArgs=");
            printWriter.println(this.f6043l);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f6044m);
            this.f6044m.mo21185g(str + "  ", fileDescriptor, printWriter, strArr);
            C1232b<D> c1232b = this.f6046o;
            printWriter.print(str);
            if (c1232b == null) {
                printWriter.print("mData=");
                printWriter.println(m21210o().m21188d(m23990e()));
                printWriter.print(str);
                printWriter.print("mStarted=");
                printWriter.println(m23989f());
                return;
            }
            printWriter.print("mCallbacks=");
            printWriter.println(this.f6046o);
            String str2 = str + "  ";
            throw null;
        }

        /* renamed from: o */
        C1238c<D> m21210o() {
            return this.f6044m;
        }

        /* renamed from: p */
        void m21209p() {
            AbstractC0623h abstractC0623h = this.f6045n;
            C1232b<D> c1232b = this.f6046o;
            if (abstractC0623h == null || c1232b == null) {
                return;
            }
            super.mo21214k(c1232b);
            m23988g(abstractC0623h, c1232b);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f6042k);
            sb.append(" : ");
            C1074a.m21858a(this.f6044m, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* renamed from: b.n.a.b$b */
    /* loaded from: classes.dex */
    public static class C1232b<D> implements AbstractC0631n<D> {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.n.a.b$c */
    /* loaded from: classes.dex */
    public static class C1233c extends AbstractC0639s {

        /* renamed from: c */
        private static final C0640t.AbstractC0642b f6048c = new C1234a();

        /* renamed from: d */
        private C0940h<C1231a> f6049d = new C0940h<>();

        /* renamed from: e */
        private boolean f6050e = false;

        /* renamed from: b.n.a.b$c$a */
        /* loaded from: classes.dex */
        static class C1234a implements C0640t.AbstractC0642b {
            C1234a() {
            }

            @Override // androidx.lifecycle.C0640t.AbstractC0642b
            /* renamed from: a */
            public <T extends AbstractC0639s> T mo21204a(Class<T> cls) {
                return new C1233c();
            }
        }

        C1233c() {
        }

        /* renamed from: g */
        static C1233c m21206g(C0646u c0646u) {
            return (C1233c) new C0640t(c0646u, f6048c).m23919a(C1233c.class);
        }

        @Override // androidx.lifecycle.AbstractC0639s
        /* renamed from: d */
        public void mo21208d() {
            super.mo21208d();
            int m22515m = this.f6049d.m22515m();
            for (int i = 0; i < m22515m; i++) {
                this.f6049d.m22514n(i).m21212m(true);
            }
            this.f6049d.m22525b();
        }

        /* renamed from: f */
        public void m21207f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f6049d.m22515m() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.f6049d.m22515m(); i++) {
                    C1231a m22514n = this.f6049d.m22514n(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f6049d.m22518i(i));
                    printWriter.print(": ");
                    printWriter.println(m22514n.toString());
                    m22514n.m21211n(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        /* renamed from: h */
        void m21205h() {
            int m22515m = this.f6049d.m22515m();
            for (int i = 0; i < m22515m; i++) {
                this.f6049d.m22514n(i).m21209p();
            }
        }
    }

    public C1230b(AbstractC0623h abstractC0623h, C0646u c0646u) {
        this.f6040b = abstractC0623h;
        this.f6041c = C1233c.m21206g(c0646u);
    }

    @Override // p006b.p053n.p054a.AbstractC1229a
    @Deprecated
    /* renamed from: a */
    public void mo21218a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f6041c.m21207f(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p006b.p053n.p054a.AbstractC1229a
    /* renamed from: c */
    public void mo21217c() {
        this.f6041c.m21205h();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        C1074a.m21858a(this.f6040b, sb);
        sb.append("}}");
        return sb.toString();
    }
}
