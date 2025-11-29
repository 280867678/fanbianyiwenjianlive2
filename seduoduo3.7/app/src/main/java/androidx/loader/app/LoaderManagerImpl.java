package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.SparseArrayCompat;
import androidx.core.util.DebugUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class LoaderManagerImpl extends LoaderManager {

    /* renamed from: a */
    public static boolean f4686a;
    @NonNull

    /* renamed from: b */
    public final LifecycleOwner f4687b;
    @NonNull

    /* renamed from: c */
    public final LoaderViewModel f4688c;

    /* loaded from: classes.dex */
    static class LoaderViewModel extends ViewModel {

        /* renamed from: c */
        public static final ViewModelProvider.Factory f4698c = new ViewModelProvider.Factory() { // from class: androidx.loader.app.LoaderManagerImpl.LoaderViewModel.1
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            @NonNull
            /* renamed from: a */
            public <T extends ViewModel> T mo38151a(@NonNull Class<T> cls) {
                return new LoaderViewModel();
            }
        };

        /* renamed from: d */
        public SparseArrayCompat<LoaderInfo> f4699d = new SparseArrayCompat<>();

        /* renamed from: e */
        public boolean f4700e = false;

        @NonNull
        /* renamed from: a */
        public static LoaderViewModel m38155a(ViewModelStore viewModelStore) {
            return (LoaderViewModel) new ViewModelProvider(viewModelStore, f4698c).m38182a(LoaderViewModel.class);
        }

        @Override // androidx.lifecycle.ViewModel
        /* renamed from: b */
        public void mo38153b() {
            super.mo38153b();
            int d = this.f4699d.m41411d();
            for (int i = 0; i < d; i++) {
                this.f4699d.m41413c(i).m38164a(true);
            }
            this.f4699d.m41420a();
        }

        /* renamed from: c */
        public void m38152c() {
            int d = this.f4699d.m41411d();
            for (int i = 0; i < d; i++) {
                this.f4699d.m41413c(i).m38160g();
            }
        }

        /* renamed from: a */
        public void m38154a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f4699d.m41411d() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.f4699d.m41411d(); i++) {
                    LoaderInfo c = this.f4699d.m41413c(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f4699d.m41416b(i));
                    printWriter.print(": ");
                    printWriter.println(c.toString());
                    c.m38165a(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
    }

    public LoaderManagerImpl(@NonNull LifecycleOwner lifecycleOwner, @NonNull ViewModelStore viewModelStore) {
        this.f4687b = lifecycleOwner;
        this.f4688c = LoaderViewModel.m38155a(viewModelStore);
    }

    @Override // androidx.loader.app.LoaderManager
    /* renamed from: a */
    public void mo38167a() {
        this.f4688c.m38152c();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        DebugUtils.m39794a(this.f4687b, sb);
        sb.append("}}");
        return sb.toString();
    }

    @Override // androidx.loader.app.LoaderManager
    @Deprecated
    /* renamed from: a */
    public void mo38166a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f4688c.m38154a(str, fileDescriptor, printWriter, strArr);
    }

    /* loaded from: classes.dex */
    public static class LoaderInfo<D> extends MutableLiveData<D> implements Loader.OnLoadCompleteListener<D> {

        /* renamed from: l */
        public final int f4689l;
        @Nullable

        /* renamed from: m */
        public final Bundle f4690m;
        @NonNull

        /* renamed from: n */
        public final Loader<D> f4691n;

        /* renamed from: o */
        public LifecycleOwner f4692o;

        /* renamed from: p */
        public LoaderObserver<D> f4693p;

        /* renamed from: q */
        public Loader<D> f4694q;

        @MainThread
        /* renamed from: a */
        public Loader<D> m38164a(boolean z) {
            if (LoaderManagerImpl.f4686a) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f4691n.m38135b();
            this.f4691n.m38139a();
            LoaderObserver<D> loaderObserver = this.f4693p;
            if (loaderObserver != null) {
                mo38163b((Observer) loaderObserver);
                if (z) {
                    loaderObserver.m38156b();
                }
            }
            this.f4691n.m38138a((Loader.OnLoadCompleteListener) this);
            if ((loaderObserver == null || loaderObserver.m38159a()) && !z) {
                return this.f4691n;
            }
            this.f4691n.m38119q();
            return this.f4694q;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        /* renamed from: b */
        public void mo38163b(@NonNull Observer<? super D> observer) {
            super.mo38163b((Observer) observer);
            this.f4692o = null;
            this.f4693p = null;
        }

        @Override // androidx.lifecycle.LiveData
        /* renamed from: d */
        public void mo36842d() {
            if (LoaderManagerImpl.f4686a) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f4691n.m38117s();
        }

        @Override // androidx.lifecycle.LiveData
        /* renamed from: e */
        public void mo36841e() {
            if (LoaderManagerImpl.f4686a) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f4691n.m38116t();
        }

        @NonNull
        /* renamed from: f */
        public Loader<D> m38161f() {
            return this.f4691n;
        }

        /* renamed from: g */
        public void m38160g() {
            LifecycleOwner lifecycleOwner = this.f4692o;
            LoaderObserver<D> loaderObserver = this.f4693p;
            if (lifecycleOwner != null && loaderObserver != null) {
                super.mo38163b((Observer) loaderObserver);
                m38220a(lifecycleOwner, loaderObserver);
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f4689l);
            sb.append(" : ");
            DebugUtils.m39794a(this.f4691n, sb);
            sb.append("}}");
            return sb.toString();
        }

        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
        /* renamed from: b */
        public void mo38162b(D d) {
            super.mo38162b((LoaderInfo<D>) d);
            Loader<D> loader = this.f4694q;
            if (loader != null) {
                loader.m38119q();
                this.f4694q = null;
            }
        }

        @Override // androidx.loader.content.Loader.OnLoadCompleteListener
        /* renamed from: a */
        public void mo38113a(@NonNull Loader<D> loader, @Nullable D d) {
            if (LoaderManagerImpl.f4686a) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                mo38162b((LoaderInfo<D>) d);
                return;
            }
            if (LoaderManagerImpl.f4686a) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            mo38205a((LoaderInfo<D>) d);
        }

        /* renamed from: a */
        public void m38165a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f4689l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f4690m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f4691n);
            Loader<D> loader = this.f4691n;
            loader.mo38136a(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f4693p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f4693p);
                LoaderObserver<D> loaderObserver = this.f4693p;
                loaderObserver.m38157a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(m38161f().m38137a((Loader<D>) m38222a()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(m38214c());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class LoaderObserver<D> implements Observer<D> {
        @NonNull

        /* renamed from: a */
        public final Loader<D> f4695a;
        @NonNull

        /* renamed from: b */
        public final LoaderManager.LoaderCallbacks<D> f4696b;

        /* renamed from: c */
        public boolean f4697c;

        @Override // androidx.lifecycle.Observer
        /* renamed from: a */
        public void mo38158a(@Nullable D d) {
            if (LoaderManagerImpl.f4686a) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f4695a + ": " + this.f4695a.m38137a((Loader<D>) d));
            }
            this.f4696b.m38168a(this.f4695a, d);
            this.f4697c = true;
        }

        @MainThread
        /* renamed from: b */
        public void m38156b() {
            if (this.f4697c) {
                if (LoaderManagerImpl.f4686a) {
                    Log.v("LoaderManager", "  Resetting: " + this.f4695a);
                }
                this.f4696b.m38169a(this.f4695a);
            }
        }

        public String toString() {
            return this.f4696b.toString();
        }

        /* renamed from: a */
        public boolean m38159a() {
            return this.f4697c;
        }

        /* renamed from: a */
        public void m38157a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f4697c);
        }
    }
}
