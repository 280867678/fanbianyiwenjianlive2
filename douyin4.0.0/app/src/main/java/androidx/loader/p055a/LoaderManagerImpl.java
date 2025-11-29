package androidx.loader.p055a;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p032h.DebugUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.loader.content.Loader;
import androidx.loader.p055a.LoaderManager;
import androidx.p013b.SparseArrayCompat;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.loader.a.b */
/* loaded from: classes.dex */
public class LoaderManagerImpl extends LoaderManager {

    /* renamed from: a */
    static final String f7028a = "LoaderManager";

    /* renamed from: b */
    static boolean f7029b;
    @NonNull

    /* renamed from: c */
    private final LifecycleOwner f7030c;
    @NonNull

    /* renamed from: d */
    private final C0835c f7031d;

    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: androidx.loader.a.b$a */
    /* loaded from: classes.dex */
    public static class C0833a<D> extends MutableLiveData<D> implements Loader.AbstractC0847c<D> {

        /* renamed from: a */
        private final int f7032a;
        @Nullable

        /* renamed from: g */
        private final Bundle f7033g;
        @NonNull

        /* renamed from: h */
        private final Loader<D> f7034h;

        /* renamed from: i */
        private LifecycleOwner f7035i;

        /* renamed from: j */
        private C0834b<D> f7036j;

        /* renamed from: k */
        private Loader<D> f7037k;

        C0833a(int i, @Nullable Bundle bundle, @NonNull Loader<D> cVar, @Nullable Loader<D> cVar2) {
            this.f7032a = i;
            this.f7033g = bundle;
            this.f7034h = cVar;
            this.f7037k = cVar2;
            this.f7034h.m37013a(i, this);
        }

        @NonNull
        /* renamed from: g */
        Loader<D> m37085g() {
            return this.f7034h;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.LiveData
        /* renamed from: a */
        public void mo35868a() {
            if (LoaderManagerImpl.f7029b) {
                Log.v(LoaderManagerImpl.f7028a, "  Starting: " + this);
            }
            this.f7034h.m36996x();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.LiveData
        /* renamed from: d */
        public void mo35866d() {
            if (LoaderManagerImpl.f7029b) {
                Log.v(LoaderManagerImpl.f7028a, "  Stopping: " + this);
            }
            this.f7034h.m37022A();
        }

        @NonNull
        @MainThread
        /* renamed from: a */
        Loader<D> m37090a(@NonNull LifecycleOwner iVar, @NonNull LoaderManager.AbstractC0832a<D> aVar) {
            C0834b<D> bVar = new C0834b<>(this.f7034h, aVar);
            m37197a(iVar, bVar);
            C0834b<D> bVar2 = this.f7036j;
            if (bVar2 != null) {
                mo37087b((Observer) bVar2);
            }
            this.f7035i = iVar;
            this.f7036j = bVar;
            return this.f7034h;
        }

        /* renamed from: h */
        void m37084h() {
            LifecycleOwner iVar = this.f7035i;
            C0834b<D> bVar = this.f7036j;
            if (iVar != null && bVar != null) {
                super.mo37087b((Observer) bVar);
                m37197a(iVar, bVar);
            }
        }

        /* renamed from: i */
        boolean m37083i() {
            C0834b<D> bVar;
            return m37190f() && (bVar = this.f7036j) != null && !bVar.m37082a();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        /* renamed from: b */
        public void mo37087b(@NonNull Observer<? super D> pVar) {
            super.mo37087b((Observer) pVar);
            this.f7035i = null;
            this.f7036j = null;
        }

        @MainThread
        /* renamed from: a */
        Loader<D> m37088a(boolean z) {
            if (LoaderManagerImpl.f7029b) {
                Log.v(LoaderManagerImpl.f7028a, "  Destroying: " + this);
            }
            this.f7034h.m36995y();
            this.f7034h.m37021B();
            C0834b<D> bVar = this.f7036j;
            if (bVar != null) {
                mo37087b((Observer) bVar);
                if (z) {
                    bVar.m37080b();
                }
            }
            this.f7034h.m37011a(this);
            if ((bVar == null || bVar.m37082a()) && !z) {
                return this.f7034h;
            }
            this.f7034h.m37019D();
            return this.f7037k;
        }

        @Override // androidx.loader.content.Loader.AbstractC0847c
        /* renamed from: a */
        public void mo36992a(@NonNull Loader<D> cVar, @Nullable D d) {
            if (LoaderManagerImpl.f7029b) {
                Log.v(LoaderManagerImpl.f7028a, "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                mo37086b((C0833a<D>) d);
                return;
            }
            if (LoaderManagerImpl.f7029b) {
                Log.w(LoaderManagerImpl.f7028a, "onLoadComplete was incorrectly called on a background thread");
            }
            mo37125a((C0833a<D>) d);
        }

        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
        /* renamed from: b */
        public void mo37086b(D d) {
            super.mo37086b((C0833a<D>) d);
            Loader<D> cVar = this.f7037k;
            if (cVar != null) {
                cVar.m37019D();
                this.f7037k = null;
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f7032a);
            sb.append(" : ");
            DebugUtils.m39349a(this.f7034h, sb);
            sb.append("}}");
            return sb.toString();
        }

        /* renamed from: a */
        public void m37089a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f7032a);
            printWriter.print(" mArgs=");
            printWriter.println(this.f7033g);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f7034h);
            Loader<D> cVar = this.f7034h;
            cVar.mo37010a(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f7036j != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f7036j);
                C0834b<D> bVar = this.f7036j;
                bVar.m37081a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(m37085g().m37006c(m37194b()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(m37190f());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: androidx.loader.a.b$b */
    /* loaded from: classes.dex */
    public static class C0834b<D> implements Observer<D> {
        @NonNull

        /* renamed from: a */
        private final Loader<D> f7038a;
        @NonNull

        /* renamed from: b */
        private final LoaderManager.AbstractC0832a<D> f7039b;

        /* renamed from: c */
        private boolean f7040c = false;

        C0834b(@NonNull Loader<D> cVar, @NonNull LoaderManager.AbstractC0832a<D> aVar) {
            this.f7038a = cVar;
            this.f7039b = aVar;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a */
        public void mo8377a(@Nullable D d) {
            if (LoaderManagerImpl.f7029b) {
                Log.v(LoaderManagerImpl.f7028a, "  onLoadFinished in " + this.f7038a + ": " + this.f7038a.m37006c(d));
            }
            this.f7039b.m37099a((Loader<Loader<D>>) this.f7038a, (Loader<D>) d);
            this.f7040c = true;
        }

        /* renamed from: a */
        boolean m37082a() {
            return this.f7040c;
        }

        @MainThread
        /* renamed from: b */
        void m37080b() {
            if (this.f7040c) {
                if (LoaderManagerImpl.f7029b) {
                    Log.v(LoaderManagerImpl.f7028a, "  Resetting: " + this.f7038a);
                }
                this.f7039b.m37100a(this.f7038a);
            }
        }

        public String toString() {
            return this.f7039b.toString();
        }

        /* renamed from: a */
        public void m37081a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f7040c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: androidx.loader.a.b$c */
    /* loaded from: classes.dex */
    public static class C0835c extends ViewModel {

        /* renamed from: a */
        private static final ViewModelProvider.AbstractC0825b f7041a = new ViewModelProvider.AbstractC0825b() { // from class: androidx.loader.a.b.c.1
            @Override // androidx.lifecycle.ViewModelProvider.AbstractC0825b
            @NonNull
            /* renamed from: a */
            public <T extends ViewModel> T mo37068a(@NonNull Class<T> cls) {
                return new C0835c();
            }
        };

        /* renamed from: b */
        private SparseArrayCompat<C0833a> f7042b = new SparseArrayCompat<>();

        /* renamed from: c */
        private boolean f7043c = false;

        C0835c() {
        }

        @NonNull
        /* renamed from: a */
        static C0835c m37076a(ViewModelStore vVar) {
            return (C0835c) new ViewModelProvider(vVar, f7041a).m37111a(C0835c.class);
        }

        /* renamed from: b */
        void m37074b() {
            this.f7043c = true;
        }

        /* renamed from: c */
        boolean m37072c() {
            return this.f7043c;
        }

        /* renamed from: d */
        void m37071d() {
            this.f7043c = false;
        }

        /* renamed from: a */
        void m37077a(int i, @NonNull C0833a aVar) {
            this.f7042b.m42181d(i, aVar);
        }

        /* renamed from: a */
        <D> C0833a<D> m37078a(int i) {
            return this.f7042b.m42196a(i);
        }

        /* renamed from: b */
        void m37073b(int i) {
            this.f7042b.m42185c(i);
        }

        /* renamed from: f */
        boolean m37070f() {
            int b = this.f7042b.m42190b();
            for (int i = 0; i < b; i++) {
                if (this.f7042b.m42177f(i).m37083i()) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: g */
        void m37069g() {
            int b = this.f7042b.m42190b();
            for (int i = 0; i < b; i++) {
                this.f7042b.m42177f(i).m37084h();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.ViewModel
        /* renamed from: a */
        public void mo37079a() {
            super.mo37079a();
            int b = this.f7042b.m42190b();
            for (int i = 0; i < b; i++) {
                this.f7042b.m42177f(i).m37088a(true);
            }
            this.f7042b.m42183d();
        }

        /* renamed from: a */
        public void m37075a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f7042b.m42190b() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.f7042b.m42190b(); i++) {
                    C0833a f = this.f7042b.m42177f(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f7042b.m42179e(i));
                    printWriter.print(": ");
                    printWriter.println(f.toString());
                    f.m37089a(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LoaderManagerImpl(@NonNull LifecycleOwner iVar, @NonNull ViewModelStore vVar) {
        this.f7030c = iVar;
        this.f7031d = C0835c.m37076a(vVar);
    }

    /* JADX WARN: Finally extract failed */
    @NonNull
    @MainThread
    /* renamed from: a */
    private <D> Loader<D> m37095a(int i, @Nullable Bundle bundle, @NonNull LoaderManager.AbstractC0832a<D> aVar, @Nullable Loader<D> cVar) {
        try {
            this.f7031d.m37074b();
            Loader<D> a = aVar.m37101a(i, bundle);
            if (a != null) {
                if (a.getClass().isMemberClass() && !Modifier.isStatic(a.getClass().getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + a);
                }
                C0833a aVar2 = new C0833a(i, bundle, a, cVar);
                if (f7029b) {
                    Log.v(f7028a, "  Created new loader " + aVar2);
                }
                this.f7031d.m37077a(i, aVar2);
                this.f7031d.m37071d();
                return aVar2.m37090a(this.f7030c, aVar);
            }
            throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
        } catch (Throwable th) {
            this.f7031d.m37071d();
            throw th;
        }
    }

    @Override // androidx.loader.p055a.LoaderManager
    @NonNull
    @MainThread
    /* renamed from: a */
    public <D> Loader<D> mo37096a(int i, @Nullable Bundle bundle, @NonNull LoaderManager.AbstractC0832a<D> aVar) {
        if (this.f7031d.m37072c()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            C0833a<D> a = this.f7031d.m37078a(i);
            if (f7029b) {
                Log.v(f7028a, "initLoader in " + this + ": args=" + bundle);
            }
            if (a == null) {
                return m37095a(i, bundle, aVar, (Loader) null);
            }
            if (f7029b) {
                Log.v(f7028a, "  Re-using existing loader " + a);
            }
            return a.m37090a(this.f7030c, aVar);
        } else {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
    }

    @Override // androidx.loader.p055a.LoaderManager
    @NonNull
    @MainThread
    /* renamed from: b */
    public <D> Loader<D> mo37091b(int i, @Nullable Bundle bundle, @NonNull LoaderManager.AbstractC0832a<D> aVar) {
        if (this.f7031d.m37072c()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f7029b) {
                Log.v(f7028a, "restartLoader in " + this + ": args=" + bundle);
            }
            C0833a<D> a = this.f7031d.m37078a(i);
            Loader<D> cVar = null;
            if (a != null) {
                cVar = a.m37088a(false);
            }
            return m37095a(i, bundle, aVar, cVar);
        } else {
            throw new IllegalStateException("restartLoader must be called on the main thread");
        }
    }

    @Override // androidx.loader.p055a.LoaderManager
    @MainThread
    /* renamed from: a */
    public void mo37097a(int i) {
        if (this.f7031d.m37072c()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f7029b) {
                Log.v(f7028a, "destroyLoader in " + this + " of " + i);
            }
            C0833a a = this.f7031d.m37078a(i);
            if (a != null) {
                a.m37088a(true);
                this.f7031d.m37073b(i);
            }
        } else {
            throw new IllegalStateException("destroyLoader must be called on the main thread");
        }
    }

    @Override // androidx.loader.p055a.LoaderManager
    @Nullable
    /* renamed from: b */
    public <D> Loader<D> mo37092b(int i) {
        if (!this.f7031d.m37072c()) {
            C0833a<D> a = this.f7031d.m37078a(i);
            if (a != null) {
                return a.m37085g();
            }
            return null;
        }
        throw new IllegalStateException("Called while creating a loader");
    }

    @Override // androidx.loader.p055a.LoaderManager
    /* renamed from: a */
    public void mo37098a() {
        this.f7031d.m37069g();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        DebugUtils.m39349a(this.f7030c, sb);
        sb.append("}}");
        return sb.toString();
    }

    @Override // androidx.loader.p055a.LoaderManager
    @Deprecated
    /* renamed from: a */
    public void mo37094a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f7031d.m37075a(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.p055a.LoaderManager
    /* renamed from: b */
    public boolean mo37093b() {
        return this.f7031d.m37070f();
    }
}
