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
import p006b.p020d.C0948h;
import p006b.p028g.p037k.C1082a;
import p006b.p053n.p055b.C1246c;

/* renamed from: b.n.a.b */
/* loaded from: classes.dex */
public class C1238b extends AbstractC1237a {

    /* renamed from: a */
    static boolean f6024a = false;

    /* renamed from: b */
    private final AbstractC0623h f6025b;

    /* renamed from: c */
    private final C1241c f6026c;

    /* renamed from: b.n.a.b$a */
    /* loaded from: classes.dex */
    public static class C1239a<D> extends C0630m<D> implements C1246c.AbstractC1249c<D> {

        /* renamed from: k */
        private final int f6027k;

        /* renamed from: l */
        private final Bundle f6028l;

        /* renamed from: m */
        private final C1246c<D> f6029m;

        /* renamed from: n */
        private AbstractC0623h f6030n;

        /* renamed from: o */
        private C1240b<D> f6031o;

        /* renamed from: p */
        private C1246c<D> f6032p;

        @Override // p006b.p053n.p055b.C1246c.AbstractC1249c
        /* renamed from: a */
        public void mo22210a(C1246c<D> c1246c, D d) {
            if (C1238b.f6024a) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                mo22258l(d);
                return;
            }
            if (C1238b.f6024a) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            mo24971j(d);
        }

        @Override // androidx.lifecycle.LiveData
        /* renamed from: h */
        protected void mo22261h() {
            if (C1238b.f6024a) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f6029m.m22215v();
        }

        @Override // androidx.lifecycle.LiveData
        /* renamed from: i */
        protected void mo22260i() {
            if (C1238b.f6024a) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f6029m.m22214w();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        /* renamed from: k */
        public void mo22259k(AbstractC0631n<? super D> abstractC0631n) {
            super.mo22259k(abstractC0631n);
            this.f6030n = null;
        }

        @Override // androidx.lifecycle.C0630m, androidx.lifecycle.LiveData
        /* renamed from: l */
        public void mo22258l(D d) {
            super.mo22258l(d);
            C1246c<D> c1246c = this.f6032p;
            if (c1246c != null) {
                c1246c.m22217t();
                this.f6032p = null;
            }
        }

        /* renamed from: m */
        C1246c<D> m22257m(boolean z) {
            if (C1238b.f6024a) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f6029m.m22235b();
            this.f6029m.m22236a();
            C1240b<D> c1240b = this.f6031o;
            if (c1240b != null) {
                mo22259k(c1240b);
                if (z) {
                    throw null;
                }
            }
            this.f6029m.m22212y(this);
            if (c1240b == null) {
                if (!z) {
                    return this.f6029m;
                }
                this.f6029m.m22217t();
                return this.f6032p;
            }
            throw null;
        }

        /* renamed from: n */
        public void m22256n(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f6027k);
            printWriter.print(" mArgs=");
            printWriter.println(this.f6028l);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f6029m);
            this.f6029m.mo22230g(str + "  ", fileDescriptor, printWriter, strArr);
            C1240b<D> c1240b = this.f6031o;
            printWriter.print(str);
            if (c1240b == null) {
                printWriter.print("mData=");
                printWriter.println(m22255o().m22233d(m25025e()));
                printWriter.print(str);
                printWriter.print("mStarted=");
                printWriter.println(m25024f());
                return;
            }
            printWriter.print("mCallbacks=");
            printWriter.println(this.f6031o);
            String str2 = str + "  ";
            throw null;
        }

        /* renamed from: o */
        C1246c<D> m22255o() {
            return this.f6029m;
        }

        /* renamed from: p */
        void m22254p() {
            AbstractC0623h abstractC0623h = this.f6030n;
            C1240b<D> c1240b = this.f6031o;
            if (abstractC0623h == null || c1240b == null) {
                return;
            }
            super.mo22259k(c1240b);
            m25023g(abstractC0623h, c1240b);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f6027k);
            sb.append(" : ");
            C1082a.m22903a(this.f6029m, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* renamed from: b.n.a.b$b */
    /* loaded from: classes.dex */
    public static class C1240b<D> implements AbstractC0631n<D> {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.n.a.b$c */
    /* loaded from: classes.dex */
    public static class C1241c extends AbstractC0639s {

        /* renamed from: c */
        private static final C0640t.AbstractC0642b f6033c = new C1242a();

        /* renamed from: d */
        private C0948h<C1239a> f6034d = new C0948h<>();

        /* renamed from: e */
        private boolean f6035e = false;

        /* renamed from: b.n.a.b$c$a */
        /* loaded from: classes.dex */
        static class C1242a implements C0640t.AbstractC0642b {
            C1242a() {
            }

            @Override // androidx.lifecycle.C0640t.AbstractC0642b
            /* renamed from: a */
            public <T extends AbstractC0639s> T mo22249a(Class<T> cls) {
                return new C1241c();
            }
        }

        C1241c() {
        }

        /* renamed from: g */
        static C1241c m22251g(C0646u c0646u) {
            return (C1241c) new C0640t(c0646u, f6033c).m24954a(C1241c.class);
        }

        @Override // androidx.lifecycle.AbstractC0639s
        /* renamed from: d */
        public void mo22253d() {
            super.mo22253d();
            int m23560l = this.f6034d.m23560l();
            for (int i = 0; i < m23560l; i++) {
                this.f6034d.m23559m(i).m22257m(true);
            }
            this.f6034d.m23570b();
        }

        /* renamed from: f */
        public void m22252f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f6034d.m23560l() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.f6034d.m23560l(); i++) {
                    C1239a m23559m = this.f6034d.m23559m(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f6034d.m23563i(i));
                    printWriter.print(": ");
                    printWriter.println(m23559m.toString());
                    m23559m.m22256n(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        /* renamed from: h */
        void m22250h() {
            int m23560l = this.f6034d.m23560l();
            for (int i = 0; i < m23560l; i++) {
                this.f6034d.m23559m(i).m22254p();
            }
        }
    }

    public C1238b(AbstractC0623h abstractC0623h, C0646u c0646u) {
        this.f6025b = abstractC0623h;
        this.f6026c = C1241c.m22251g(c0646u);
    }

    @Override // p006b.p053n.p054a.AbstractC1237a
    @Deprecated
    /* renamed from: a */
    public void mo22263a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f6026c.m22252f(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p006b.p053n.p054a.AbstractC1237a
    /* renamed from: c */
    public void mo22262c() {
        this.f6026c.m22250h();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        C1082a.m22903a(this.f6025b, sb);
        sb.append("}}");
        return sb.toString();
    }
}
