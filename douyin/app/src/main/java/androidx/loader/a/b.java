package androidx.loader.a;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.i;
import androidx.lifecycle.n;
import androidx.lifecycle.o;
import androidx.lifecycle.s;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import androidx.loader.a.a;
import androidx.loader.content.c;
import b.b.j;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoaderManagerImpl.java */
/* loaded from: classes.dex */
public class b extends androidx.loader.a.a {

    /* renamed from: c  reason: collision with root package name */
    static final String f1418c = "LoaderManager";

    /* renamed from: d  reason: collision with root package name */
    static boolean f1419d;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final i f1420a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final c f1421b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoaderManagerImpl.java */
    /* loaded from: classes.dex */
    public static class c extends s {
        private static final t.b e = new a();

        /* renamed from: c  reason: collision with root package name */
        private j<a> f1425c = new j<>();

        /* renamed from: d  reason: collision with root package name */
        private boolean f1426d = false;

        /* compiled from: LoaderManagerImpl.java */
        /* loaded from: classes.dex */
        static class a implements t.b {
            a() {
            }

            @Override // androidx.lifecycle.t.b
            @NonNull
            public <T extends s> T a(@NonNull Class<T> cls) {
                return new c();
            }
        }

        c() {
        }

        @NonNull
        static c a(u uVar) {
            return (c) new t(uVar, e).a(c.class);
        }

        void b(int i) {
            this.f1425c.f(i);
        }

        void c() {
            this.f1426d = false;
        }

        boolean d() {
            int e2 = this.f1425c.e();
            for (int i = 0; i < e2; i++) {
                if (this.f1425c.h(i).h()) {
                    return true;
                }
            }
            return false;
        }

        boolean e() {
            return this.f1426d;
        }

        void f() {
            int e2 = this.f1425c.e();
            for (int i = 0; i < e2; i++) {
                this.f1425c.h(i).i();
            }
        }

        void g() {
            this.f1426d = true;
        }

        void a(int i, @NonNull a aVar) {
            this.f1425c.c(i, aVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.s
        public void b() {
            super.b();
            int e2 = this.f1425c.e();
            for (int i = 0; i < e2; i++) {
                this.f1425c.h(i).a(true);
            }
            this.f1425c.c();
        }

        <D> a<D> a(int i) {
            return this.f1425c.c(i);
        }

        public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f1425c.e() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.f1425c.e(); i++) {
                    a h = this.f1425c.h(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f1425c.e(i));
                    printWriter.print(": ");
                    printWriter.println(h.toString());
                    h.a(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(@NonNull i iVar, @NonNull u uVar) {
        this.f1420a = iVar;
        this.f1421b = c.a(uVar);
    }

    /* JADX WARN: Finally extract failed */
    @NonNull
    @MainThread
    private <D> androidx.loader.content.c<D> a(int i, @Nullable Bundle bundle, @NonNull a.AbstractC0043a<D> aVar, @Nullable androidx.loader.content.c<D> cVar) {
        try {
            this.f1421b.g();
            androidx.loader.content.c<D> a2 = aVar.a(i, bundle);
            if (a2 != null) {
                if (a2.getClass().isMemberClass() && !Modifier.isStatic(a2.getClass().getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + a2);
                }
                a aVar2 = new a(i, bundle, a2, cVar);
                if (f1419d) {
                    Log.v(f1418c, "  Created new loader " + aVar2);
                }
                this.f1421b.a(i, aVar2);
                this.f1421b.c();
                return aVar2.a(this.f1420a, aVar);
            }
            throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
        } catch (Throwable th) {
            this.f1421b.c();
            throw th;
        }
    }

    @Override // androidx.loader.a.a
    @NonNull
    @MainThread
    public <D> androidx.loader.content.c<D> b(int i, @Nullable Bundle bundle, @NonNull a.AbstractC0043a<D> aVar) {
        if (this.f1421b.e()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f1419d) {
                Log.v(f1418c, "restartLoader in " + this + ": args=" + bundle);
            }
            a<D> a2 = this.f1421b.a(i);
            androidx.loader.content.c<D> cVar = null;
            if (a2 != null) {
                cVar = a2.a(false);
            }
            return a(i, bundle, aVar, cVar);
        } else {
            throw new IllegalStateException("restartLoader must be called on the main thread");
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        androidx.core.i.c.a(this.f1420a, sb);
        sb.append("}}");
        return sb.toString();
    }

    /* compiled from: LoaderManagerImpl.java */
    /* loaded from: classes.dex */
    public static class a<D> extends n<D> implements c.AbstractC0046c<D> {
        private final int l;
        @Nullable
        private final Bundle m;
        @NonNull
        private final androidx.loader.content.c<D> n;
        private i o;
        private C0044b<D> p;
        private androidx.loader.content.c<D> q;

        a(int i, @Nullable Bundle bundle, @NonNull androidx.loader.content.c<D> cVar, @Nullable androidx.loader.content.c<D> cVar2) {
            this.l = i;
            this.m = bundle;
            this.n = cVar;
            this.q = cVar2;
            this.n.a(i, this);
        }

        @NonNull
        @MainThread
        androidx.loader.content.c<D> a(@NonNull i iVar, @NonNull a.AbstractC0043a<D> aVar) {
            C0044b<D> bVar = new C0044b<>(this.n, aVar);
            a(iVar, bVar);
            C0044b<D> bVar2 = this.p;
            if (bVar2 != null) {
                b((o) bVar2);
            }
            this.o = iVar;
            this.p = bVar;
            return this.n;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void b(@NonNull o<? super D> oVar) {
            super.b((o) oVar);
            this.o = null;
            this.p = null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.LiveData
        public void e() {
            if (b.f1419d) {
                Log.v(b.f1418c, "  Starting: " + this);
            }
            this.n.t();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.LiveData
        public void f() {
            if (b.f1419d) {
                Log.v(b.f1418c, "  Stopping: " + this);
            }
            this.n.u();
        }

        @NonNull
        androidx.loader.content.c<D> g() {
            return this.n;
        }

        boolean h() {
            C0044b<D> bVar;
            return c() && (bVar = this.p) != null && !bVar.a();
        }

        void i() {
            i iVar = this.o;
            C0044b<D> bVar = this.p;
            if (iVar != null && bVar != null) {
                super.b((o) bVar);
                a(iVar, bVar);
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.l);
            sb.append(" : ");
            androidx.core.i.c.a(this.n, sb);
            sb.append("}}");
            return sb.toString();
        }

        @Override // androidx.lifecycle.n, androidx.lifecycle.LiveData
        public void b(D d2) {
            super.b((a<D>) d2);
            androidx.loader.content.c<D> cVar = this.q;
            if (cVar != null) {
                cVar.r();
                this.q = null;
            }
        }

        @MainThread
        androidx.loader.content.c<D> a(boolean z) {
            if (b.f1419d) {
                Log.v(b.f1418c, "  Destroying: " + this);
            }
            this.n.b();
            this.n.a();
            C0044b<D> bVar = this.p;
            if (bVar != null) {
                b((o) bVar);
                if (z) {
                    bVar.b();
                }
            }
            this.n.a((c.AbstractC0046c) this);
            if ((bVar == null || bVar.a()) && !z) {
                return this.n;
            }
            this.n.r();
            return this.q;
        }

        @Override // androidx.loader.content.c.AbstractC0046c
        public void a(@NonNull androidx.loader.content.c<D> cVar, @Nullable D d2) {
            if (b.f1419d) {
                Log.v(b.f1418c, "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                b((a<D>) d2);
                return;
            }
            if (b.f1419d) {
                Log.w(b.f1418c, "onLoadComplete was incorrectly called on a background thread");
            }
            a((a<D>) d2);
        }

        public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.l);
            printWriter.print(" mArgs=");
            printWriter.println(this.m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.n);
            androidx.loader.content.c<D> cVar = this.n;
            cVar.a(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.p);
                C0044b<D> bVar = this.p;
                bVar.a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(g().a((androidx.loader.content.c<D>) a()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(c());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: androidx.loader.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0044b<D> implements o<D> {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final androidx.loader.content.c<D> f1422a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final a.AbstractC0043a<D> f1423b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f1424c = false;

        C0044b(@NonNull androidx.loader.content.c<D> cVar, @NonNull a.AbstractC0043a<D> aVar) {
            this.f1422a = cVar;
            this.f1423b = aVar;
        }

        @Override // androidx.lifecycle.o
        public void a(@Nullable D d2) {
            if (b.f1419d) {
                Log.v(b.f1418c, "  onLoadFinished in " + this.f1422a + ": " + this.f1422a.a((androidx.loader.content.c<D>) d2));
            }
            this.f1423b.a((androidx.loader.content.c<androidx.loader.content.c<D>>) this.f1422a, (androidx.loader.content.c<D>) d2);
            this.f1424c = true;
        }

        @MainThread
        void b() {
            if (this.f1424c) {
                if (b.f1419d) {
                    Log.v(b.f1418c, "  Resetting: " + this.f1422a);
                }
                this.f1423b.a(this.f1422a);
            }
        }

        public String toString() {
            return this.f1423b.toString();
        }

        boolean a() {
            return this.f1424c;
        }

        public void a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f1424c);
        }
    }

    @Override // androidx.loader.a.a
    @Nullable
    public <D> androidx.loader.content.c<D> b(int i) {
        if (!this.f1421b.e()) {
            a<D> a2 = this.f1421b.a(i);
            if (a2 != null) {
                return a2.g();
            }
            return null;
        }
        throw new IllegalStateException("Called while creating a loader");
    }

    @Override // androidx.loader.a.a
    @NonNull
    @MainThread
    public <D> androidx.loader.content.c<D> a(int i, @Nullable Bundle bundle, @NonNull a.AbstractC0043a<D> aVar) {
        if (this.f1421b.e()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            a<D> a2 = this.f1421b.a(i);
            if (f1419d) {
                Log.v(f1418c, "initLoader in " + this + ": args=" + bundle);
            }
            if (a2 == null) {
                return a(i, bundle, aVar, (androidx.loader.content.c) null);
            }
            if (f1419d) {
                Log.v(f1418c, "  Re-using existing loader " + a2);
            }
            return a2.a(this.f1420a, aVar);
        } else {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
    }

    @Override // androidx.loader.a.a
    public void b() {
        this.f1421b.f();
    }

    @Override // androidx.loader.a.a
    @MainThread
    public void a(int i) {
        if (this.f1421b.e()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f1419d) {
                Log.v(f1418c, "destroyLoader in " + this + " of " + i);
            }
            a a2 = this.f1421b.a(i);
            if (a2 != null) {
                a2.a(true);
                this.f1421b.b(i);
            }
        } else {
            throw new IllegalStateException("destroyLoader must be called on the main thread");
        }
    }

    @Override // androidx.loader.a.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f1421b.a(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.a.a
    public boolean a() {
        return this.f1421b.d();
    }
}
