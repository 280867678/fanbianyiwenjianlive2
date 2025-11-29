package android.support.p025v4.app;

import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModel;
import android.arch.lifecycle.ViewModelProvider;
import android.arch.lifecycle.ViewModelStore;
import android.os.Bundle;
import android.os.Looper;
import android.support.p025v4.app.LoaderManager;
import android.support.p025v4.content.Loader;
import android.support.p025v4.p033f.DebugUtils;
import android.support.p025v4.p033f.SparseArrayCompat;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v4.app.LoaderManagerImpl */
/* loaded from: classes.dex */
public class LoaderManagerImpl extends LoaderManager {

    /* renamed from: a */
    static boolean f1559a = false;

    /* renamed from: b */
    private final LifecycleOwner f1560b;

    /* renamed from: c */
    private final LoaderViewModel f1561c;

    /* renamed from: android.support.v4.app.LoaderManagerImpl$a */
    /* loaded from: classes.dex */
    public static class C0239a<D> extends MutableLiveData<D> implements Loader.AbstractC0321c<D> {

        /* renamed from: a */
        private final int f1565a;

        /* renamed from: b */
        private final Bundle f1566b;

        /* renamed from: c */
        private final Loader<D> f1567c;

        /* renamed from: d */
        private LifecycleOwner f1568d;

        /* renamed from: e */
        private C0240b<D> f1569e;

        /* renamed from: f */
        private Loader<D> f1570f;

        C0239a(int i, Bundle bundle, Loader<D> eVar, Loader<D> eVar2) {
            this.f1565a = i;
            this.f1566b = bundle;
            this.f1567c = eVar;
            this.f1570f = eVar2;
            this.f1567c.registerListener(i, this);
        }

        /* renamed from: f */
        Loader<D> m24869f() {
            return this.f1567c;
        }

        @Override // android.arch.lifecycle.LiveData
        /* renamed from: b */
        protected void mo24872b() {
            if (LoaderManagerImpl.f1559a) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f1567c.startLoading();
        }

        @Override // android.arch.lifecycle.LiveData
        /* renamed from: c */
        protected void mo24870c() {
            if (LoaderManagerImpl.f1559a) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f1567c.stopLoading();
        }

        /* renamed from: a */
        Loader<D> m24876a(LifecycleOwner eVar, LoaderManager.AbstractC0296a<D> aVar) {
            C0240b<D> bVar = new C0240b<>(this.f1567c, aVar);
            m26249a(eVar, bVar);
            C0240b<D> bVar2 = this.f1569e;
            if (bVar2 != null) {
                mo24875a((Observer) bVar2);
            }
            this.f1568d = eVar;
            this.f1569e = bVar;
            return this.f1567c;
        }

        /* renamed from: g */
        void m24868g() {
            LifecycleOwner eVar = this.f1568d;
            C0240b<D> bVar = this.f1569e;
            if (eVar != null && bVar != null) {
                super.mo24875a((Observer) bVar);
                m26249a(eVar, bVar);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.arch.lifecycle.LiveData
        /* renamed from: a */
        public void mo24875a(Observer<? super D> kVar) {
            super.mo24875a((Observer) kVar);
            this.f1568d = null;
            this.f1569e = null;
        }

        /* renamed from: a */
        Loader<D> m24873a(boolean z) {
            if (LoaderManagerImpl.f1559a) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f1567c.cancelLoad();
            this.f1567c.abandon();
            C0240b<D> bVar = this.f1569e;
            if (bVar != null) {
                mo24875a((Observer) bVar);
                if (z) {
                    bVar.m24864b();
                }
            }
            this.f1567c.unregisterListener(this);
            if ((bVar == null || bVar.m24867a()) && !z) {
                return this.f1567c;
            }
            this.f1567c.reset();
            return this.f1570f;
        }

        @Override // android.support.p025v4.content.Loader.AbstractC0321c
        /* renamed from: a */
        public void mo24397a(Loader<D> eVar, D d) {
            if (LoaderManagerImpl.f1559a) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                mo24871b((C0239a<D>) d);
                return;
            }
            if (LoaderManagerImpl.f1559a) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            mo26193a((C0239a<D>) d);
        }

        @Override // android.arch.lifecycle.MutableLiveData, android.arch.lifecycle.LiveData
        /* renamed from: b */
        public void mo24871b(D d) {
            super.mo24871b((C0239a<D>) d);
            Loader<D> eVar = this.f1570f;
            if (eVar != null) {
                eVar.reset();
                this.f1570f = null;
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f1565a);
            sb.append(" : ");
            DebugUtils.m24311a(this.f1567c, sb);
            sb.append("}}");
            return sb.toString();
        }

        /* renamed from: a */
        public void m24874a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f1565a);
            printWriter.print(" mArgs=");
            printWriter.println(this.f1566b);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f1567c);
            Loader<D> eVar = this.f1567c;
            eVar.dump(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f1569e != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f1569e);
                C0240b<D> bVar = this.f1569e;
                bVar.m24865a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(m24869f().dataToString(m26255a()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(m26244d());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.v4.app.LoaderManagerImpl$b */
    /* loaded from: classes.dex */
    public static class C0240b<D> implements Observer<D> {

        /* renamed from: a */
        private final Loader<D> f1571a;

        /* renamed from: b */
        private final LoaderManager.AbstractC0296a<D> f1572b;

        /* renamed from: c */
        private boolean f1573c = false;

        C0240b(Loader<D> eVar, LoaderManager.AbstractC0296a<D> aVar) {
            this.f1571a = eVar;
            this.f1572b = aVar;
        }

        @Override // android.arch.lifecycle.Observer
        /* renamed from: a */
        public void mo24866a(D d) {
            if (LoaderManagerImpl.f1559a) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f1571a + ": " + this.f1571a.dataToString(d));
            }
            this.f1572b.onLoadFinished(this.f1571a, d);
            this.f1573c = true;
        }

        /* renamed from: a */
        boolean m24867a() {
            return this.f1573c;
        }

        /* renamed from: b */
        void m24864b() {
            if (this.f1573c) {
                if (LoaderManagerImpl.f1559a) {
                    Log.v("LoaderManager", "  Resetting: " + this.f1571a);
                }
                this.f1572b.onLoaderReset(this.f1571a);
            }
        }

        public String toString() {
            return this.f1572b.toString();
        }

        /* renamed from: a */
        public void m24865a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f1573c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.v4.app.LoaderManagerImpl$LoaderViewModel */
    /* loaded from: classes.dex */
    public static class LoaderViewModel extends ViewModel {

        /* renamed from: a */
        private static final ViewModelProvider.AbstractC0019a f1562a = new ViewModelProvider.AbstractC0019a() { // from class: android.support.v4.app.LoaderManagerImpl.LoaderViewModel.1
            @Override // android.arch.lifecycle.ViewModelProvider.AbstractC0019a
            /* renamed from: a */
            public <T extends ViewModel> T mo24877a(Class<T> cls) {
                return new LoaderViewModel();
            }
        };

        /* renamed from: b */
        private SparseArrayCompat<C0239a> f1563b = new SparseArrayCompat<>();

        /* renamed from: c */
        private boolean f1564c = false;

        LoaderViewModel() {
        }

        /* renamed from: a */
        static LoaderViewModel m24884a(ViewModelStore oVar) {
            return (LoaderViewModel) new ViewModelProvider(oVar, f1562a).m26191a(LoaderViewModel.class);
        }

        /* renamed from: b */
        void m24882b() {
            this.f1564c = true;
        }

        /* renamed from: c */
        boolean m24880c() {
            return this.f1564c;
        }

        /* renamed from: d */
        void m24879d() {
            this.f1564c = false;
        }

        /* renamed from: a */
        void m24885a(int i, C0239a aVar) {
            this.f1563b.m24248b(i, aVar);
        }

        /* renamed from: a */
        <D> C0239a<D> m24886a(int i) {
            return this.f1563b.m24252a(i);
        }

        /* renamed from: b */
        void m24881b(int i) {
            this.f1563b.m24246c(i);
        }

        /* renamed from: e */
        void m24878e() {
            int b = this.f1563b.m24250b();
            for (int i = 0; i < b; i++) {
                this.f1563b.m24242e(i).m24868g();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.arch.lifecycle.ViewModel
        /* renamed from: a */
        public void mo24887a() {
            super.mo24887a();
            int b = this.f1563b.m24250b();
            for (int i = 0; i < b; i++) {
                this.f1563b.m24242e(i).m24873a(true);
            }
            this.f1563b.m24247c();
        }

        /* renamed from: a */
        public void m24883a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f1563b.m24250b() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.f1563b.m24250b(); i++) {
                    C0239a e = this.f1563b.m24242e(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f1563b.m24243d(i));
                    printWriter.print(": ");
                    printWriter.println(e.toString());
                    e.m24874a(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LoaderManagerImpl(LifecycleOwner eVar, ViewModelStore oVar) {
        this.f1560b = eVar;
        this.f1561c = LoaderViewModel.m24884a(oVar);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private <D> Loader<D> m24888a(int i, Bundle bundle, LoaderManager.AbstractC0296a<D> aVar, Loader<D> eVar) {
        try {
            this.f1561c.m24882b();
            Loader<D> onCreateLoader = aVar.onCreateLoader(i, bundle);
            if (onCreateLoader != null) {
                if (onCreateLoader.getClass().isMemberClass() && !Modifier.isStatic(onCreateLoader.getClass().getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + onCreateLoader);
                }
                C0239a aVar2 = new C0239a(i, bundle, onCreateLoader, eVar);
                if (f1559a) {
                    Log.v("LoaderManager", "  Created new loader " + aVar2);
                }
                this.f1561c.m24885a(i, aVar2);
                this.f1561c.m24879d();
                return aVar2.m24876a(this.f1560b, aVar);
            }
            throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
        } catch (Throwable th) {
            this.f1561c.m24879d();
            throw th;
        }
    }

    @Override // android.support.p025v4.app.LoaderManager
    /* renamed from: a */
    public <D> Loader<D> mo24534a(int i, Bundle bundle, LoaderManager.AbstractC0296a<D> aVar) {
        if (this.f1561c.m24880c()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            C0239a<D> a = this.f1561c.m24886a(i);
            if (f1559a) {
                Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
            }
            if (a == null) {
                return m24888a(i, bundle, aVar, (Loader) null);
            }
            if (f1559a) {
                Log.v("LoaderManager", "  Re-using existing loader " + a);
            }
            return a.m24876a(this.f1560b, aVar);
        } else {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
    }

    @Override // android.support.p025v4.app.LoaderManager
    /* renamed from: a */
    public void mo24535a(int i) {
        if (this.f1561c.m24880c()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f1559a) {
                Log.v("LoaderManager", "destroyLoader in " + this + " of " + i);
            }
            C0239a a = this.f1561c.m24886a(i);
            if (a != null) {
                a.m24873a(true);
                this.f1561c.m24881b(i);
            }
        } else {
            throw new IllegalStateException("destroyLoader must be called on the main thread");
        }
    }

    @Override // android.support.p025v4.app.LoaderManager
    /* renamed from: a */
    public void mo24536a() {
        this.f1561c.m24878e();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        DebugUtils.m24311a(this.f1560b, sb);
        sb.append("}}");
        return sb.toString();
    }

    @Override // android.support.p025v4.app.LoaderManager
    @Deprecated
    /* renamed from: a */
    public void mo24532a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f1561c.m24883a(str, fileDescriptor, printWriter, strArr);
    }
}
