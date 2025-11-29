package b.b.a.a.n;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class f<S> extends t<S> {
    public static final /* synthetic */ int g0 = 0;
    public int W;
    public b.b.a.a.n.d<S> X;
    public b.b.a.a.n.a Y;
    public o Z;
    public e a0;
    public b.b.a.a.n.c b0;
    public RecyclerView c0;
    public RecyclerView d0;
    public View e0;
    public View f0;

    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f2164b;

        public a(int i) {
            this.f2164b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = f.this.d0;
            int i = this.f2164b;
            if (!recyclerView.x) {
                RecyclerView.l lVar = recyclerView.m;
                if (lVar == null) {
                    Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                } else {
                    lVar.V0(recyclerView, recyclerView.f0, i);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends a.h.j.a {
        public b(f fVar) {
        }

        @Override // a.h.j.a
        public void d(View view, a.h.j.w.b bVar) {
            this.f892a.onInitializeAccessibilityNodeInfo(view, bVar.f935a);
            bVar.n(null);
        }
    }

    /* loaded from: classes.dex */
    public class c extends u {
        public final /* synthetic */ int G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            this.G = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void Y0(RecyclerView.w wVar, int[] iArr) {
            if (this.G == 0) {
                iArr[0] = f.this.d0.getWidth();
                iArr[1] = f.this.d0.getWidth();
                return;
            }
            iArr[0] = f.this.d0.getHeight();
            iArr[1] = f.this.d0.getHeight();
        }
    }

    /* loaded from: classes.dex */
    public class d implements AbstractC0043f {
        public d() {
        }
    }

    /* loaded from: classes.dex */
    public enum e {
        DAY,
        YEAR
    }

    /* renamed from: b.b.a.a.n.f$f  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0043f {
    }

    @Override // androidx.fragment.app.Fragment
    public void A(Bundle bundle) {
        super.A(bundle);
        if (bundle == null) {
            bundle = this.f1758g;
        }
        this.W = bundle.getInt("THEME_RES_ID_KEY");
        this.X = (b.b.a.a.n.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.Y = (b.b.a.a.n.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.Z = (o) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x013b, code lost:
        r13 = new a.r.c.p();
     */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View B(android.view.LayoutInflater r11, android.view.ViewGroup r12, android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.a.a.n.f.B(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // androidx.fragment.app.Fragment
    public void I(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.W);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.X);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.Y);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.Z);
    }

    public LinearLayoutManager c0() {
        return (LinearLayoutManager) this.d0.getLayoutManager();
    }

    public final void d0(int i) {
        this.d0.post(new a(i));
    }

    public void e0(o oVar) {
        RecyclerView recyclerView;
        int i;
        r rVar = (r) this.d0.getAdapter();
        int i2 = rVar.f2195c.f2141b.i(oVar);
        int h = i2 - rVar.h(this.Z);
        boolean z = true;
        boolean z2 = Math.abs(h) > 3;
        if (h <= 0) {
            z = false;
        }
        this.Z = oVar;
        if (!z2 || !z) {
            if (z2) {
                recyclerView = this.d0;
                i = i2 + 3;
            }
            d0(i2);
        }
        recyclerView = this.d0;
        i = i2 - 3;
        recyclerView.i0(i);
        d0(i2);
    }

    public void f0(e eVar) {
        this.a0 = eVar;
        if (eVar == e.YEAR) {
            this.c0.getLayoutManager().L0(((y) this.c0.getAdapter()).g(this.Z.f2185e));
            this.e0.setVisibility(0);
            this.f0.setVisibility(8);
        } else if (eVar == e.DAY) {
            this.e0.setVisibility(8);
            this.f0.setVisibility(0);
            e0(this.Z);
        }
    }
}
