package a.b.h.i;

import a.b.h.i.m;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.junge.algorithmAide.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    public final Context f272a;

    /* renamed from: b  reason: collision with root package name */
    public final g f273b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f274c;

    /* renamed from: d  reason: collision with root package name */
    public final int f275d;

    /* renamed from: e  reason: collision with root package name */
    public final int f276e;

    /* renamed from: f  reason: collision with root package name */
    public View f277f;
    public boolean h;
    public m.a i;
    public k j;
    public PopupWindow.OnDismissListener k;

    /* renamed from: g  reason: collision with root package name */
    public int f278g = 8388611;
    public final PopupWindow.OnDismissListener l = new a();

    /* loaded from: classes.dex */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            l.this.c();
        }
    }

    public l(Context context, g gVar, View view, boolean z, int i, int i2) {
        this.f272a = context;
        this.f273b = gVar;
        this.f277f = view;
        this.f274c = z;
        this.f275d = i;
        this.f276e = i2;
    }

    public k a() {
        if (this.j == null) {
            Display defaultDisplay = ((WindowManager) this.f272a.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            k dVar = Math.min(point.x, point.y) >= this.f272a.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width) ? new d(this.f272a, this.f277f, this.f275d, this.f276e, this.f274c) : new q(this.f272a, this.f273b, this.f277f, this.f275d, this.f276e, this.f274c);
            dVar.o(this.f273b);
            dVar.v(this.l);
            dVar.r(this.f277f);
            dVar.l(this.i);
            dVar.s(this.h);
            dVar.t(this.f278g);
            this.j = dVar;
        }
        return this.j;
    }

    public boolean b() {
        k kVar = this.j;
        return kVar != null && kVar.b();
    }

    public void c() {
        this.j = null;
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void d(m.a aVar) {
        this.i = aVar;
        k kVar = this.j;
        if (kVar != null) {
            kVar.l(aVar);
        }
    }

    public final void e(int i, int i2, boolean z, boolean z2) {
        k a2 = a();
        a2.w(z2);
        if (z) {
            int i3 = this.f278g;
            View view = this.f277f;
            WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.f277f.getWidth();
            }
            a2.u(i);
            a2.x(i2);
            int i4 = (int) ((this.f272a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a2.f271b = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        a2.f();
    }

    public boolean f() {
        if (b()) {
            return true;
        }
        if (this.f277f == null) {
            return false;
        }
        e(0, 0, false, false);
        return true;
    }
}
