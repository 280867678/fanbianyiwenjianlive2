package androidx.loader.p053a;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p029h.DebugUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.loader.content.Loader;
import androidx.loader.p053a.LoaderManager;
import androidx.p013b.SparseArrayCompat;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.loader.a.b */
/* loaded from: classes.dex */
public class LoaderManagerImpl extends LoaderManager {

    /* renamed from: a */
    static final String f5585a = "LoaderManager";

    /* renamed from: b */
    static boolean f5586b;
    @NonNull

    /* renamed from: c */
    private final LifecycleOwner f5587c;
    @NonNull

    /* renamed from: d */
    private final C0709c f5588d;

    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: androidx.loader.a.b$a */
    /* loaded from: classes.dex */
    public static class C0707a<D> extends MutableLiveData<D> implements Loader.AbstractC0721c<D> {

        /* renamed from: a */
        private final int f5589a;
        @Nullable

        /* renamed from: g */
        private final Bundle f5590g;
        @NonNull

        /* renamed from: h */
        private final Loader<D> f5591h;

        /* renamed from: i */
        private LifecycleOwner f5592i;

        /* renamed from: j */
        private C0708b<D> f5593j;

        /* renamed from: k */
        private Loader<D> f5594k;

        C0707a(int i, @Nullable Bundle bundle, @NonNull Loader<D> cVar, @Nullable Loader<D> cVar2) {
            this.f5589a = i;
            this.f5590g = bundle;
            this.f5591h = cVar;
            this.f5594k = cVar2;
            this.f5591h.m33315a(i, this);
        }

        @NonNull
        /* renamed from: g */
        Loader<D> m33387g() {
            return this.f5591h;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.LiveData
        /* renamed from: a */
        public void mo30549a() {
            if (LoaderManagerImpl.f5586b) {
                Log.v(LoaderManagerImpl.f5585a, "  Starting: " + this);
            }
            this.f5591h.m33298x();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.LiveData
        /* renamed from: d */
        public void mo30548d() {
            if (LoaderManagerImpl.f5586b) {
                Log.v(LoaderManagerImpl.f5585a, "  Stopping: " + this);
            }
            this.f5591h.m33324A();
        }

        @NonNull
        @MainThread
        /* renamed from: a */
        Loader<D> m33392a(@NonNull LifecycleOwner kVar, @NonNull LoaderManager.AbstractC0706a<D> aVar) {
            C0708b<D> bVar = new C0708b<>(this.f5591h, aVar);
            m33516a(kVar, bVar);
            C0708b<D> bVar2 = this.f5593j;
            if (bVar2 != null) {
                mo33389b((Observer) bVar2);
            }
            this.f5592i = kVar;
            this.f5593j = bVar;
            return this.f5591h;
        }

        /* renamed from: h */
        void m33386h() {
            LifecycleOwner kVar = this.f5592i;
            C0708b<D> bVar = this.f5593j;
            if (kVar != null && bVar != null) {
                super.mo33389b((Observer) bVar);
                m33516a(kVar, bVar);
            }
        }

        /* renamed from: i */
        boolean m33385i() {
            C0708b<D> bVar;
            return m33509f() && (bVar = this.f5593j) != null && !bVar.m33384a();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        /* renamed from: b */
        public void mo33389b(@NonNull Observer<? super D> rVar) {
            super.mo33389b((Observer) rVar);
            this.f5592i = null;
            this.f5593j = null;
        }

        @MainThread
        /* renamed from: a */
        Loader<D> m33390a(boolean z) {
            if (LoaderManagerImpl.f5586b) {
                Log.v(LoaderManagerImpl.f5585a, "  Destroying: " + this);
            }
            this.f5591h.m33297y();
            this.f5591h.m33323B();
            C0708b<D> bVar = this.f5593j;
            if (bVar != null) {
                mo33389b((Observer) bVar);
                if (z) {
                    bVar.m33382b();
                }
            }
            this.f5591h.m33313a(this);
            if ((bVar == null || bVar.m33384a()) && !z) {
                return this.f5591h;
            }
            this.f5591h.m33321D();
            return this.f5594k;
        }

        @Override // androidx.loader.content.Loader.AbstractC0721c
        /* renamed from: a */
        public void mo33294a(@NonNull Loader<D> cVar, @Nullable D d) {
            if (LoaderManagerImpl.f5586b) {
                Log.v(LoaderManagerImpl.f5585a, "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                mo33388b((C0707a<D>) d);
                return;
            }
            if (LoaderManagerImpl.f5586b) {
                Log.w(LoaderManagerImpl.f5585a, "onLoadComplete was incorrectly called on a background thread");
            }
            mo33444a((C0707a<D>) d);
        }

        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
        /* renamed from: b */
        public void mo33388b(D d) {
            super.mo33388b((C0707a<D>) d);
            Loader<D> cVar = this.f5594k;
            if (cVar != null) {
                cVar.m33321D();
                this.f5594k = null;
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f5589a);
            sb.append(" : ");
            DebugUtils.m35574a(this.f5591h, sb);
            sb.append("}}");
            return sb.toString();
        }

        /* renamed from: a */
        public void m33391a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f5589a);
            printWriter.print(" mArgs=");
            printWriter.println(this.f5590g);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f5591h);
            Loader<D> cVar = this.f5591h;
            cVar.mo33312a(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f5593j != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f5593j);
                C0708b<D> bVar = this.f5593j;
                bVar.m33383a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(m33387g().m33308c(m33513b()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(m33509f());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: androidx.loader.a.b$b */
    /* loaded from: classes.dex */
    public static class C0708b<D> implements Observer<D> {
        @NonNull

        /* renamed from: a */
        private final Loader<D> f5595a;
        @NonNull

        /* renamed from: b */
        private final LoaderManager.AbstractC0706a<D> f5596b;

        /* renamed from: c */
        private boolean f5597c = false;

        C0708b(@NonNull Loader<D> cVar, @NonNull LoaderManager.AbstractC0706a<D> aVar) {
            this.f5595a = cVar;
            this.f5596b = aVar;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a */
        public void mo30559a(@Nullable D d) {
            if (LoaderManagerImpl.f5586b) {
                Log.v(LoaderManagerImpl.f5585a, "  onLoadFinished in " + this.f5595a + ": " + this.f5595a.m33308c(d));
            }
            this.f5596b.m33401a((Loader<Loader<D>>) this.f5595a, (Loader<D>) d);
            this.f5597c = true;
        }

        /* renamed from: a */
        boolean m33384a() {
            return this.f5597c;
        }

        @MainThread
        /* renamed from: b */
        void m33382b() {
            if (this.f5597c) {
                if (LoaderManagerImpl.f5586b) {
                    Log.v(LoaderManagerImpl.f5585a, "  Resetting: " + this.f5595a);
                }
                this.f5596b.m33402a(this.f5595a);
            }
        }

        public String toString() {
            return this.f5596b.toString();
        }

        /* renamed from: a */
        public void m33383a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f5597c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: androidx.loader.a.b$c */
    /* loaded from: classes.dex */
    public static class C0709c extends ViewModel {

        /* renamed from: a */
        private static final ViewModelProvider.AbstractC0698b f5598a = new ViewModelProvider.AbstractC0698b() { // from class: androidx.loader.a.b.c.1
            @Override // androidx.lifecycle.ViewModelProvider.AbstractC0698b
            @NonNull
            /* renamed from: a */
            public <T extends ViewModel> T mo33370a(@NonNull Class<T> cls) {
                return new C0709c();
            }
        };

        /* renamed from: b */
        private SparseArrayCompat<C0707a> f5599b = new SparseArrayCompat<>();

        /* renamed from: c */
        private boolean f5600c = false;

        C0709c() {
        }

        @NonNull
        /* renamed from: a */
        static C0709c m33378a(ViewModelStore zVar) {
            return (C0709c) new ViewModelProvider(zVar, f5598a).m33419a(C0709c.class);
        }

        /* renamed from: b */
        void m33376b() {
            this.f5600c = true;
        }

        /* renamed from: c */
        boolean m33374c() {
            return this.f5600c;
        }

        /* renamed from: d */
        void m33373d() {
            this.f5600c = false;
        }

        /* renamed from: a */
        void m33379a(int i, @NonNull C0707a aVar) {
            this.f5599b.m37259d(i, aVar);
        }

        /* renamed from: a */
        <D> C0707a<D> m33380a(int i) {
            return this.f5599b.m37274a(i);
        }

        /* renamed from: b */
        void m33375b(int i) {
            this.f5599b.m37263c(i);
        }

        /* renamed from: f */
        boolean m33372f() {
            int b = this.f5599b.m37268b();
            for (int i = 0; i < b; i++) {
                if (this.f5599b.m37255f(i).m33385i()) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: g */
        void m33371g() {
            int b = this.f5599b.m37268b();
            for (int i = 0; i < b; i++) {
                this.f5599b.m37255f(i).m33386h();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.ViewModel
        /* renamed from: a */
        public void mo33381a() {
            super.mo33381a();
            int b = this.f5599b.m37268b();
            for (int i = 0; i < b; i++) {
                this.f5599b.m37255f(i).m33390a(true);
            }
            this.f5599b.m37261d();
        }

        /* renamed from: a */
        public void m33377a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f5599b.m37268b() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.f5599b.m37268b(); i++) {
                    C0707a f = this.f5599b.m37255f(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f5599b.m37257e(i));
                    printWriter.print(": ");
                    printWriter.println(f.toString());
                    f.m33391a(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LoaderManagerImpl(@NonNull LifecycleOwner kVar, @NonNull ViewModelStore zVar) {
        this.f5587c = kVar;
        this.f5588d = C0709c.m33378a(zVar);
    }

    /* JADX WARN: Finally extract failed */
    @NonNull
    @MainThread
    /* renamed from: a */
    private <D> Loader<D> m33397a(int i, @Nullable Bundle bundle, @NonNull LoaderManager.AbstractC0706a<D> aVar, @Nullable Loader<D> cVar) {
        try {
            this.f5588d.m33376b();
            Loader<D> a = aVar.m33403a(i, bundle);
            if (a != null) {
                if (a.getClass().isMemberClass() && !Modifier.isStatic(a.getClass().getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + a);
                }
                C0707a aVar2 = new C0707a(i, bundle, a, cVar);
                if (f5586b) {
                    Log.v(f5585a, "  Created new loader " + aVar2);
                }
                this.f5588d.m33379a(i, aVar2);
                this.f5588d.m33373d();
                return aVar2.m33392a(this.f5587c, aVar);
            }
            throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
        } catch (Throwable th) {
            this.f5588d.m33373d();
            throw th;
        }
    }

    @Override // androidx.loader.p053a.LoaderManager
    @NonNull
    @MainThread
    /* renamed from: a */
    public <D> Loader<D> mo33398a(int i, @Nullable Bundle bundle, @NonNull LoaderManager.AbstractC0706a<D> aVar) {
        if (this.f5588d.m33374c()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            C0707a<D> a = this.f5588d.m33380a(i);
            if (f5586b) {
                Log.v(f5585a, "initLoader in " + this + ": args=" + bundle);
            }
            if (a == null) {
                return m33397a(i, bundle, aVar, (Loader) null);
            }
            if (f5586b) {
                Log.v(f5585a, "  Re-using existing loader " + a);
            }
            return a.m33392a(this.f5587c, aVar);
        } else {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
    }

    @Override // androidx.loader.p053a.LoaderManager
    @NonNull
    @MainThread
    /* renamed from: b */
    public <D> Loader<D> mo33393b(int i, @Nullable Bundle bundle, @NonNull LoaderManager.AbstractC0706a<D> aVar) {
        if (this.f5588d.m33374c()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f5586b) {
                Log.v(f5585a, "restartLoader in " + this + ": args=" + bundle);
            }
            C0707a<D> a = this.f5588d.m33380a(i);
            Loader<D> cVar = null;
            if (a != null) {
                cVar = a.m33390a(false);
            }
            return m33397a(i, bundle, aVar, cVar);
        } else {
            throw new IllegalStateException("restartLoader must be called on the main thread");
        }
    }

    @Override // androidx.loader.p053a.LoaderManager
    @MainThread
    /* renamed from: a */
    public void mo33399a(int i) {
        if (this.f5588d.m33374c()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f5586b) {
                Log.v(f5585a, "destroyLoader in " + this + " of " + i);
            }
            C0707a a = this.f5588d.m33380a(i);
            if (a != null) {
                a.m33390a(true);
                this.f5588d.m33375b(i);
            }
        } else {
            throw new IllegalStateException("destroyLoader must be called on the main thread");
        }
    }

    @Override // androidx.loader.p053a.LoaderManager
    @Nullable
    /* renamed from: b */
    public <D> Loader<D> mo33394b(int i) {
        if (!this.f5588d.m33374c()) {
            C0707a<D> a = this.f5588d.m33380a(i);
            if (a != null) {
                return a.m33387g();
            }
            return null;
        }
        throw new IllegalStateException("Called while creating a loader");
    }

    @Override // androidx.loader.p053a.LoaderManager
    /* renamed from: a */
    public void mo33400a() {
        this.f5588d.m33371g();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        DebugUtils.m35574a(this.f5587c, sb);
        sb.append("}}");
        return sb.toString();
    }

    @Override // androidx.loader.p053a.LoaderManager
    @Deprecated
    /* renamed from: a */
    public void mo33396a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f5588d.m33377a(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.p053a.LoaderManager
    /* renamed from: b */
    public boolean mo33395b() {
        return this.f5588d.m33372f();
    }
}
