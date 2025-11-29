package tencent.p084c1;

import androidx.recyclerview.widget.RecyclerView;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Objects;
import tencent.p052b1.AbstractC0987r;
import tencent.p052b1.C0988s;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.MutableLiveData;
import tencent.p052b1.Observer;
import tencent.p052b1.ViewModel;
import tencent.p052b1.ViewModelProvider;
import tencent.p052b1.ViewModelStore;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p583s1.outline;
import tencent.p643u.SparseArrayCompat;

/* renamed from: tencent.c1.b */
/* loaded from: classes.dex */
public class LoaderManagerImpl extends LoaderManager {

    /* renamed from: a */
    public final LifecycleOwner f6411a;

    /* renamed from: b */
    public final C1223b f6412b;

    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: tencent.c1.b$a */
    /* loaded from: classes.dex */
    public static class C1222a<D> extends MutableLiveData<D> {
        @Override // androidx.lifecycle.LiveData
        /* renamed from: d */
        public void mo9558d() {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        /* renamed from: e */
        public void mo9557e() {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        /* renamed from: f */
        public void mo9556f(Observer<? super D> mVar) {
            super.mo9556f(mVar);
        }

        @Override // tencent.p052b1.MutableLiveData
        /* renamed from: g */
        public void mo9555g(D d) {
            super.mo9555g(d);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(0);
            sb.append(" : ");
            AppOpsManagerCompat.m9005c(null, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: tencent.c1.b$b */
    /* loaded from: classes.dex */
    public static class C1223b extends ViewModel {

        /* renamed from: c */
        public static final ViewModelProvider f6413c = new C1224a();

        /* renamed from: b */
        public SparseArrayCompat<C1222a> f6414b = new SparseArrayCompat<>();

        /* compiled from: LoaderManagerImpl.java */
        /* renamed from: tencent.c1.b$b$a */
        /* loaded from: classes.dex */
        public static class C1224a implements ViewModelProvider {
            /* renamed from: a */
            public <T extends ViewModel> T m9554a(Class<T> cls) {
                return new C1223b();
            }
        }

        @Override // tencent.p052b1.ViewModel
        /* renamed from: a */
        public void mo1012a() {
            if (this.f6414b.m3219g() <= 0) {
                SparseArrayCompat<C1222a> iVar = this.f6414b;
                int i = iVar.f20937c;
                Object[] objArr = iVar.f20936b;
                for (int i2 = 0; i2 < i; i2++) {
                    objArr[i2] = null;
                }
                iVar.f20937c = 0;
                return;
            }
            Objects.requireNonNull(this.f6414b.m3218h(0));
            throw null;
        }
    }

    public LoaderManagerImpl(LifecycleOwner gVar, ViewModelStore tVar) {
        ViewModel pVar;
        this.f6411a = gVar;
        ViewModelProvider qVar = C1223b.f6413c;
        String canonicalName = C1223b.class.getCanonicalName();
        if (canonicalName != null) {
            String D = outline.m3662D("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
            ViewModel pVar2 = tVar.f5715a.get(D);
            if (!C1223b.class.isInstance(pVar2)) {
                if (qVar instanceof AbstractC0987r) {
                    pVar = ((AbstractC0987r) qVar).m9796a(D, C1223b.class);
                } else {
                    pVar = ((C1223b.C1224a) qVar).m9554a(C1223b.class);
                }
                pVar2 = pVar;
                ViewModel put = tVar.f5715a.put(D, pVar2);
                if (put != null) {
                    put.mo1012a();
                }
            } else if (qVar instanceof C0988s) {
                C0988s sVar = (C0988s) qVar;
            }
            this.f6412b = (C1223b) pVar2;
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // tencent.p084c1.LoaderManager
    @Deprecated
    /* renamed from: a */
    public void mo9559a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C1223b bVar = this.f6412b;
        if (bVar.f6414b.m3219g() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            if (bVar.f6414b.m3219g() > 0) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(bVar.f6414b.m3221e(0));
                printWriter.print(": ");
                printWriter.println(bVar.f6414b.m3218h(0).toString());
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
        StringBuilder sb = new StringBuilder((int) RecyclerView.AbstractC0155d0.FLAG_IGNORE);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        AppOpsManagerCompat.m9005c(this.f6411a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
