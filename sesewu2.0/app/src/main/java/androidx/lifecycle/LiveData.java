package androidx.lifecycle;

import android.util.Log;
import android.view.View;
import java.util.Map;
import java.util.Objects;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleEventObserver;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.LifecycleRegistry;
import tencent.p052b1.Observer;
import tencent.p519q.ArchTaskExecutor;
import tencent.p550r.SafeIterableMap;
import tencent.p583s1.outline;
import tencent.p768y0.DialogFragment;
import tencent.p768y0.FragmentManager;

/* loaded from: classes.dex */
public abstract class LiveData<T> {

    /* renamed from: j */
    public static final Object f946j = new Object();

    /* renamed from: d */
    public boolean f950d;

    /* renamed from: e */
    public volatile Object f951e;

    /* renamed from: f */
    public volatile Object f952f;

    /* renamed from: h */
    public boolean f954h;

    /* renamed from: i */
    public boolean f955i;

    /* renamed from: a */
    public final Object f947a = new Object();

    /* renamed from: b */
    public SafeIterableMap<Observer<? super T>, LiveData<T>.AbstractC0137b> f948b = new SafeIterableMap<>();

    /* renamed from: c */
    public int f949c = 0;

    /* renamed from: g */
    public int f953g = -1;

    /* loaded from: classes.dex */
    public class LifecycleBoundObserver extends LiveData<T>.AbstractC0137b implements LifecycleEventObserver {

        /* renamed from: d */
        public final LifecycleOwner f956d;
        public final /* synthetic */ LiveData this$0;

        @Override // androidx.lifecycle.LiveData.AbstractC0137b
        /* renamed from: d */
        public void mo12269d() {
            LifecycleRegistry hVar = (LifecycleRegistry) this.f956d.mo839e();
            hVar.m9809d("removeObserver");
            hVar.f5702a.mo4463j(this);
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0137b
        /* renamed from: e */
        public boolean mo12268e() {
            return ((LifecycleRegistry) this.f956d.mo839e()).f5703b.compareTo(Lifecycle.EnumC0984b.STARTED) >= 0;
        }

        @Override // tencent.p052b1.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
            Lifecycle.EnumC0984b bVar = ((LifecycleRegistry) this.f956d.mo839e()).f5703b;
            if (bVar == Lifecycle.EnumC0984b.DESTROYED) {
                this.this$0.mo9556f(this.f957a);
                return;
            }
            Lifecycle.EnumC0984b bVar2 = null;
            while (bVar2 != bVar) {
                m12270c(mo12268e());
                bVar2 = bVar;
                bVar = ((LifecycleRegistry) this.f956d.mo839e()).f5703b;
            }
        }
    }

    /* renamed from: androidx.lifecycle.LiveData$a */
    /* loaded from: classes.dex */
    public class C0136a extends LiveData<T>.AbstractC0137b {
        public C0136a(LiveData liveData, Observer<? super T> mVar) {
            super(mVar);
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0137b
        /* renamed from: e */
        public boolean mo12268e() {
            return true;
        }
    }

    /* renamed from: androidx.lifecycle.LiveData$b */
    /* loaded from: classes.dex */
    public abstract class AbstractC0137b {

        /* renamed from: a */
        public final Observer<? super T> f957a;

        /* renamed from: b */
        public boolean f958b;

        /* renamed from: c */
        public int f959c = -1;

        public AbstractC0137b(Observer<? super T> mVar) {
            this.f957a = mVar;
        }

        /* renamed from: c */
        public void m12270c(boolean z) {
            if (z != this.f958b) {
                this.f958b = z;
                LiveData liveData = LiveData.this;
                int i = z ? 1 : -1;
                int i2 = liveData.f949c;
                liveData.f949c = i + i2;
                if (!liveData.f950d) {
                    liveData.f950d = true;
                    while (true) {
                        try {
                            int i3 = liveData.f949c;
                            if (i2 == i3) {
                                break;
                            }
                            boolean z2 = i2 == 0 && i3 > 0;
                            boolean z3 = i2 > 0 && i3 == 0;
                            if (z2) {
                                liveData.mo9558d();
                            } else if (z3) {
                                liveData.mo9557e();
                            }
                            i2 = i3;
                        } finally {
                            liveData.f950d = false;
                        }
                    }
                }
                if (this.f958b) {
                    LiveData.this.m12271c(this);
                }
            }
        }

        /* renamed from: d */
        public void mo12269d() {
        }

        /* renamed from: e */
        public abstract boolean mo12268e();
    }

    public LiveData() {
        Object obj = f946j;
        this.f952f = obj;
        this.f951e = obj;
    }

    /* renamed from: a */
    public static void m12273a(String str) {
        if (!ArchTaskExecutor.m4813c().mo4811b()) {
            throw new IllegalStateException(outline.m3661E("Cannot invoke ", str, " on a background thread"));
        }
    }

    /* renamed from: b */
    public final void m12272b(LiveData<T>.AbstractC0137b bVar) {
        if (bVar.f958b) {
            if (!bVar.mo12268e()) {
                bVar.m12270c(false);
                return;
            }
            int i = bVar.f959c;
            int i2 = this.f953g;
            if (i < i2) {
                bVar.f959c = i2;
                Observer<? super T> mVar = bVar.f957a;
                Object obj = this.f951e;
                DialogFragment.C6889d dVar = (DialogFragment.C6889d) mVar;
                Objects.requireNonNull(dVar);
                if (((LifecycleOwner) obj) != null) {
                    DialogFragment lVar = DialogFragment.this;
                    if (lVar.f25977l0) {
                        View N0 = lVar.m944N0();
                        if (N0.getParent() != null) {
                            throw new IllegalStateException("DialogFragment can not be attached to a container view");
                        } else if (DialogFragment.this.f25981p0 != null) {
                            if (FragmentManager.m1076P(3)) {
                                Log.d("FragmentManager", "DialogFragment " + dVar + " setting the content view on " + DialogFragment.this.f25981p0);
                            }
                            DialogFragment.this.f25981p0.setContentView(N0);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public void m12271c(LiveData<T>.AbstractC0137b bVar) {
        if (this.f954h) {
            this.f955i = true;
            return;
        }
        this.f954h = true;
        do {
            this.f955i = false;
            if (bVar == null) {
                SafeIterableMap<Observer<? super T>, LiveData<T>.AbstractC0137b>.C4721d g = this.f948b.m4466g();
                while (g.hasNext()) {
                    m12272b((AbstractC0137b) ((Map.Entry) g.next()).getValue());
                    if (this.f955i) {
                        break;
                    }
                }
            } else {
                m12272b(bVar);
                bVar = null;
            }
        } while (this.f955i);
        this.f954h = false;
    }

    /* renamed from: d */
    public void mo9558d() {
    }

    /* renamed from: e */
    public void mo9557e() {
    }

    /* renamed from: f */
    public void mo9556f(Observer<? super T> mVar) {
        m12273a("removeObserver");
        LiveData<T>.AbstractC0137b j = this.f948b.mo4463j(mVar);
        if (j != null) {
            j.mo12269d();
            j.m12270c(false);
        }
    }
}
