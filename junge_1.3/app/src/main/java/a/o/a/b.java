package a.o.a;

import a.e.i;
import a.n.g;
import a.n.l;
import a.n.m;
import a.n.p;
import a.n.q;
import a.n.r;
import a.n.s;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class b extends a.o.a.a {

    /* renamed from: a  reason: collision with root package name */
    public final g f1165a;

    /* renamed from: b  reason: collision with root package name */
    public final C0023b f1166b;

    /* loaded from: classes.dex */
    public static class a<D> extends l<D> {
        @Override // androidx.lifecycle.LiveData
        public void d() {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        public void e() {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void f(m<? super D> mVar) {
            super.f(mVar);
        }

        @Override // a.n.l
        public void g(D d2) {
            super.g(d2);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(0);
            sb.append(" : ");
            a.h.b.g.c(null, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* renamed from: a.o.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0023b extends p {

        /* renamed from: c  reason: collision with root package name */
        public static final q f1167c = new a();

        /* renamed from: b  reason: collision with root package name */
        public i<a> f1168b = new i<>(10);

        /* renamed from: a.o.a.b$b$a */
        /* loaded from: classes.dex */
        public static class a implements q {
            public <T extends p> T a(Class<T> cls) {
                return new C0023b();
            }
        }

        @Override // a.n.p
        public void a() {
            if (this.f1168b.i() <= 0) {
                i<a> iVar = this.f1168b;
                int i = iVar.f606e;
                Object[] objArr = iVar.f605d;
                for (int i2 = 0; i2 < i; i2++) {
                    objArr[i2] = null;
                }
                iVar.f606e = 0;
                iVar.f603b = false;
                return;
            }
            this.f1168b.j(0).getClass();
            throw null;
        }
    }

    public b(g gVar, s sVar) {
        this.f1165a = gVar;
        q qVar = C0023b.f1167c;
        String canonicalName = C0023b.class.getCanonicalName();
        if (canonicalName != null) {
            String e2 = b.a.a.a.a.e("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
            p pVar = sVar.f1164a.get(e2);
            if (!C0023b.class.isInstance(pVar)) {
                pVar = qVar instanceof r ? ((r) qVar).a(e2, C0023b.class) : ((C0023b.a) qVar).a(C0023b.class);
                p put = sVar.f1164a.put(e2, pVar);
                if (put != null) {
                    put.a();
                }
            }
            this.f1166b = (C0023b) pVar;
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // a.o.a.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C0023b bVar = this.f1166b;
        if (bVar.f1168b.i() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            if (bVar.f1168b.i() > 0) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(bVar.f1168b.f(0));
                printWriter.print(": ");
                printWriter.println(bVar.f1168b.j(0).toString());
                printWriter.print(str2);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mArgs=");
                printWriter.println((Object) null);
                printWriter.print(str2);
                printWriter.print("mLoader=");
                printWriter.println((Object) null);
                throw null;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        a.h.b.g.c(this.f1165a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
