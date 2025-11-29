package tencent.p457o;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.qq.ssw6.R;
import java.util.concurrent.atomic.AtomicInteger;

import tencent.p458o0.ViewCompat;

/* renamed from: tencent.o.l */
/* loaded from: classes.dex */
public class MenuPopupHelper {

    /* renamed from: a */
    public final Context f15191a;

    /* renamed from: b */
    public final MenuBuilder f15192b;

    /* renamed from: c */
    public final boolean f15193c;

    /* renamed from: d */
    public final int f15194d;

    /* renamed from: e */
    public final int f15195e;

    /* renamed from: f */
    public View f15196f;

    /* renamed from: h */
    public boolean f15198h;

    /* renamed from: i */
    public MenuPresenter.AbstractC3581a f15199i;

    /* renamed from: j */
    public MenuPopup f15200j;

    /* renamed from: k */
    public PopupWindow.OnDismissListener f15201k;

    /* renamed from: g */
    public int f15197g = 8388611;

    /* renamed from: l */
    public final PopupWindow.OnDismissListener f15202l = new C3580a();

    /* compiled from: MenuPopupHelper.java */
    /* renamed from: tencent.o.l$a */
    /* loaded from: classes.dex */
    public class C3580a implements PopupWindow.OnDismissListener {
        public C3580a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            MenuPopupHelper.this.mo5217c();
        }
    }

    public MenuPopupHelper(Context context, MenuBuilder gVar, View view, boolean z, int i, int i2) {
        this.f15191a = context;
        this.f15192b = gVar;
        this.f15196f = view;
        this.f15193c = z;
        this.f15194d = i;
        this.f15195e = i2;
    }

    /* renamed from: a */
    public MenuPopup m6632a() {
        MenuPopup kVar;
        if (this.f15200j == null) {
            Display defaultDisplay = ((WindowManager) this.f15191a.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= this.f15191a.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                kVar = new CascadingMenuPopup(this.f15191a, this.f15196f, this.f15194d, this.f15195e, this.f15193c);
            } else {
                kVar = new StandardMenuPopup(this.f15191a, this.f15192b, this.f15196f, this.f15194d, this.f15195e, this.f15193c);
            }
            kVar.mo6622l(this.f15192b);
            kVar.mo6617s(this.f15202l);
            kVar.mo6621o(this.f15196f);
            kVar.mo6623k(this.f15199i);
            kVar.mo6620p(this.f15198h);
            kVar.mo6619q(this.f15197g);
            this.f15200j = kVar;
        }
        return this.f15200j;
    }

    /* renamed from: b */
    public boolean m6631b() {
        MenuPopup kVar = this.f15200j;
        return kVar != null && kVar.isShowing();
    }

    /* renamed from: c */
    public void mo5217c() {
        this.f15200j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f15201k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* renamed from: d */
    public void m6630d(MenuPresenter.AbstractC3581a aVar) {
        this.f15199i = aVar;
        MenuPopup kVar = this.f15200j;
        if (kVar != null) {
            kVar.mo6623k(aVar);
        }
    }

    /* renamed from: e */
    public final void m6629e(int i, int i2, boolean z, boolean z2) {
        MenuPopup a = m6632a();
        a.mo6616t(z2);
        if (z) {
            int i3 = this.f15197g;
            View view = this.f15196f;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.f15196f.getWidth();
            }
            a.mo6618r(i);
            a.mo6615u(i2);
            int i4 = (int) ((this.f15191a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.f15190a = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        a.show();
    }

    /* renamed from: f */
    public boolean m6628f() {
        if (m6631b()) {
            return true;
        }
        if (this.f15196f == null) {
            return false;
        }
        m6629e(0, 0, false, false);
        return true;
    }
}
