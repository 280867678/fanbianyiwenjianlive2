package p006b.p053n.p054a;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.AbstractC0610h;
import androidx.lifecycle.AbstractC0618n;
import androidx.lifecycle.AbstractC0626s;
import androidx.lifecycle.C0617m;
import androidx.lifecycle.C0627t;
import androidx.lifecycle.C0633u;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p006b.p020d.C0922h;
import p006b.p028g.p037k.C1056a;
import p006b.p053n.p055b.C1220c;

/* renamed from: b.n.a.b */
/* loaded from: classes.dex */
public class C1212b extends AbstractC1211a {

    /* renamed from: a */
    static boolean f6033a = false;

    /* renamed from: b */
    private final AbstractC0610h f6034b;

    /* renamed from: c */
    private final C1215c f6035c;

    /* renamed from: b.n.a.b$a */
    /* loaded from: classes.dex */
    public static class C1213a<D> extends C0617m<D> implements C1220c.AbstractC1223c<D> {

        /* renamed from: k */
        private final int f6036k;

        /* renamed from: l */
        private final Bundle f6037l;

        /* renamed from: m */
        private final C1220c<D> f6038m;

        /* renamed from: n */
        private AbstractC0610h f6039n;

        /* renamed from: o */
        private C1214b<D> f6040o;

        /* renamed from: p */
        private C1220c<D> f6041p;

        @Override // p006b.p053n.p055b.C1220c.AbstractC1223c
        /* renamed from: a */
        public void mo6296a(C1220c<D> c1220c, D d) {
            if (C1212b.f6033a) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                mo3555l(d);
                return;
            }
            if (C1212b.f6033a) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            mo3553j(d);
        }

        @Override // androidx.lifecycle.LiveData
        /* renamed from: h */
        protected void mo3551h() {
            if (C1212b.f6033a) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f6038m.mo6342v();
        }

        @Override // androidx.lifecycle.LiveData
        /* renamed from: i */
        protected void mo3552i() {
            if (C1212b.f6033a) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f6038m.mo6343w();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        /* renamed from: k */
        public void mo3554k(AbstractC0618n<? super D> abstractC0618n) {
            super.mo3554k(abstractC0618n);
            this.f6039n = null;
        }

        @Override // androidx.lifecycle.C0617m, androidx.lifecycle.LiveData
        /* renamed from: l */
        public void mo3555l(D d) {
            super.mo3555l(d);
            C1220c<D> c1220c = this.f6041p;
            if (c1220c != null) {
                c1220c.mo6339t();
                this.f6041p = null;
            }
        }

        /* renamed from: m */
        C1220c<D> mo6297m(boolean z) {
            if (C1212b.f6033a) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f6038m.mo6328b();
            this.f6038m.mo6327a();
            C1214b<D> c1214b = this.f6040o;
            if (c1214b != null) {
                mo3554k(c1214b);
                if (z) {
                    throw null;
                }
            }
            this.f6038m.mo6345y(this);
            if (c1214b == null) {
                if (!z) {
                    return this.f6038m;
                }
                this.f6038m.mo6339t();
                return this.f6041p;
            }
            throw null;
        }

        /* renamed from: n */
        public void mo6298n(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f6036k);
            printWriter.print(" mArgs=");
            printWriter.println(this.f6037l);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f6038m);
            this.f6038m.mo6311g(str + "  ", fileDescriptor, printWriter, strArr);
            C1214b<D> c1214b = this.f6040o;
            printWriter.print(str);
            if (c1214b == null) {
                printWriter.print("mData=");
                printWriter.println(mo6299o().mo6330d(mo3548e()));
                printWriter.print(str);
                printWriter.print("mStarted=");
                printWriter.println(mo3549f());
                return;
            }
            printWriter.print("mCallbacks=");
            printWriter.println(this.f6040o);
            String str2 = str + "  ";
            throw null;
        }

        /* renamed from: o */
        C1220c<D> mo6299o() {
            return this.f6038m;
        }

        /* renamed from: p */
        void mo6300p() {
            AbstractC0610h abstractC0610h = this.f6039n;
            C1214b<D> c1214b = this.f6040o;
            if (abstractC0610h == null || c1214b == null) {
                return;
            }
            super.mo3554k(c1214b);
            mo3550g(abstractC0610h, c1214b);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f6036k);
            sb.append(" : ");
            C1056a.m5952a(this.f6038m, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* renamed from: b.n.a.b$b */
    /* loaded from: classes.dex */
    public static class C1214b<D> implements AbstractC0618n<D> {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.n.a.b$c */
    /* loaded from: classes.dex */
    public static class C1215c extends AbstractC0626s {

        /* renamed from: c */
        private static final C0627t.AbstractC0629b f6042c = new C1216a();

        /* renamed from: d */
        private C0922h<C1213a> f6043d = new C0922h<>();

        /* renamed from: e */
        private boolean f6044e = false;

        /* renamed from: b.n.a.b$c$a */
        /* loaded from: classes.dex */
        static class C1216a implements C0627t.AbstractC0629b {
            C1216a() {
            }

            @Override // androidx.lifecycle.C0627t.AbstractC0629b
            /* renamed from: a */
            public <T extends AbstractC0626s> T mo3413a(Class<T> cls) {
                return new C1215c();
            }
        }

        C1215c() {
        }

        /* renamed from: g */
        static C1215c m6712g(C0633u c0633u) {
            return (C1215c) new C0627t(c0633u, f6042c).mo3617a(C1215c.class);
        }

        @Override // androidx.lifecycle.AbstractC0626s
        /* renamed from: d */
        public void mo3400d() {
            super.mo3400d();
            int mo5409m = this.f6043d.mo5409m();
            for (int i = 0; i < mo5409m; i++) {
                this.f6043d.mo5410n(i).mo6297m(true);
            }
            this.f6043d.mo5399b();
        }

        /* renamed from: f */
        public void mo6302f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f6043d.mo5409m() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.f6043d.mo5409m(); i++) {
                    C1213a mo5410n = this.f6043d.mo5410n(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f6043d.mo5406i(i));
                    printWriter.print(": ");
                    printWriter.println(mo5410n.toString());
                    mo5410n.mo6298n(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        /* renamed from: h */
        void mo6303h() {
            int mo5409m = this.f6043d.mo5409m();
            for (int i = 0; i < mo5409m; i++) {
                this.f6043d.mo5410n(i).mo6300p();
            }
        }
    }

    public C1212b(AbstractC0610h abstractC0610h, C0633u c0633u) {
        this.f6034b = abstractC0610h;
        this.f6035c = C1215c.m6712g(c0633u);
    }

    @Override // p006b.p053n.p054a.AbstractC1211a
    @Deprecated
    /* renamed from: a */
    public void mo6293a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f6035c.mo6302f(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p006b.p053n.p054a.AbstractC1211a
    /* renamed from: c */
    public void mo6294c() {
        this.f6035c.mo6303h();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        C1056a.m5952a(this.f6034b, sb);
        sb.append("}}");
        return sb.toString();
    }
}
