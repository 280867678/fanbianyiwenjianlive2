package androidx.lifecycle;

import a.c.a.b.b;
import a.n.d;
import a.n.g;
import a.n.h;
import a.n.m;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class LiveData<T> {
    public static final Object i = new Object();

    /* renamed from: d  reason: collision with root package name */
    public volatile Object f1773d;

    /* renamed from: e  reason: collision with root package name */
    public volatile Object f1774e;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1776g;
    public boolean h;

    /* renamed from: a  reason: collision with root package name */
    public final Object f1770a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public b<m<? super T>, LiveData<T>.a> f1771b = new b<>();

    /* renamed from: c  reason: collision with root package name */
    public int f1772c = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f1775f = -1;

    /* loaded from: classes.dex */
    public class LifecycleBoundObserver extends LiveData<T>.a implements Object {

        /* renamed from: e  reason: collision with root package name */
        public final g f1777e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ LiveData f1778f;

        public void d(g gVar, d.a aVar) {
            if (((h) this.f1777e.a()).f1153b == d.b.DESTROYED) {
                this.f1778f.f(this.f1779a);
            } else {
                h(j());
            }
        }

        @Override // androidx.lifecycle.LiveData.a
        public void i() {
            ((h) this.f1777e.a()).f1152a.d(this);
        }

        @Override // androidx.lifecycle.LiveData.a
        public boolean j() {
            return ((h) this.f1777e.a()).f1153b.compareTo(d.b.STARTED) >= 0;
        }
    }

    /* loaded from: classes.dex */
    public abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final m<? super T> f1779a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f1780b;

        /* renamed from: c  reason: collision with root package name */
        public int f1781c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ LiveData f1782d;

        public void h(boolean z) {
            if (z != this.f1780b) {
                this.f1780b = z;
                LiveData liveData = this.f1782d;
                int i = liveData.f1772c;
                int i2 = 1;
                boolean z2 = i == 0;
                if (!z) {
                    i2 = -1;
                }
                liveData.f1772c = i + i2;
                if (z2 && z) {
                    liveData.d();
                }
                LiveData liveData2 = this.f1782d;
                if (liveData2.f1772c == 0 && !this.f1780b) {
                    liveData2.e();
                }
                if (this.f1780b) {
                    this.f1782d.c(this);
                }
            }
        }

        public void i() {
        }

        public abstract boolean j();
    }

    public LiveData() {
        Object obj = i;
        this.f1773d = obj;
        this.f1774e = obj;
    }

    public static void a(String str) {
        if (!a.c.a.a.a.b().f521a.a()) {
            throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
        }
    }

    public final void b(LiveData<T>.a aVar) {
        if (aVar.f1780b) {
            if (!aVar.j()) {
                aVar.h(false);
                return;
            }
            int i2 = aVar.f1781c;
            int i3 = this.f1775f;
            if (i2 < i3) {
                aVar.f1781c = i3;
                aVar.f1779a.a((Object) this.f1773d);
            }
        }
    }

    public void c(LiveData<T>.a aVar) {
        if (this.f1776g) {
            this.h = true;
            return;
        }
        this.f1776g = true;
        do {
            this.h = false;
            if (aVar == null) {
                b<m<? super T>, LiveData<T>.a>.d b2 = this.f1771b.b();
                while (b2.hasNext()) {
                    b((a) ((Map.Entry) b2.next()).getValue());
                    if (this.h) {
                        break;
                    }
                }
            } else {
                b(aVar);
                aVar = null;
            }
        } while (this.h);
        this.f1776g = false;
    }

    public void d() {
    }

    public void e() {
    }

    public void f(m<? super T> mVar) {
        a("removeObserver");
        LiveData<T>.a d2 = this.f1771b.d(mVar);
        if (d2 != null) {
            d2.i();
            d2.h(false);
        }
    }
}
