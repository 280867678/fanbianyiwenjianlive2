package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.AbstractC0131m;
import p006b.p007a.C0848d;
import p006b.p028g.p038l.C1083e;
import p006b.p028g.p038l.C1132w;

/* renamed from: androidx.appcompat.view.menu.l */
/* loaded from: classes.dex */
public class C0129l {

    /* renamed from: a */
    private final Context f612a;

    /* renamed from: b */
    private final C0116g f613b;

    /* renamed from: c */
    private final boolean f614c;

    /* renamed from: d */
    private final int f615d;

    /* renamed from: e */
    private final int f616e;

    /* renamed from: f */
    private View f617f;

    /* renamed from: g */
    private int f618g;

    /* renamed from: h */
    private boolean f619h;

    /* renamed from: i */
    private AbstractC0131m.AbstractC0132a f620i;

    /* renamed from: j */
    private AbstractC0128k f621j;

    /* renamed from: k */
    private PopupWindow.OnDismissListener f622k;

    /* renamed from: l */
    private final PopupWindow.OnDismissListener f623l;

    /* renamed from: androidx.appcompat.view.menu.l$a */
    /* loaded from: classes.dex */
    class C0130a implements PopupWindow.OnDismissListener {
        C0130a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C0129l.this.mo820e();
        }
    }

    public C0129l(Context context, C0116g c0116g, View view, boolean z, int i) {
        this(context, c0116g, view, z, i, 0);
    }

    public C0129l(Context context, C0116g c0116g, View view, boolean z, int i, int i2) {
        this.f618g = 8388611;
        this.f623l = new C0130a();
        this.f612a = context;
        this.f613b = c0116g;
        this.f617f = view;
        this.f614c = z;
        this.f615d = i;
        this.f616e = i2;
    }

    /* renamed from: a */
    private AbstractC0128k m701a() {
        Display defaultDisplay = ((WindowManager) this.f612a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        AbstractC0128k view$OnKeyListenerC0107d = Math.min(point.x, point.y) >= this.f612a.getResources().getDimensionPixelSize(C0848d.f4262c) ? new View$OnKeyListenerC0107d(this.f612a, this.f617f, this.f615d, this.f616e, this.f614c) : new View$OnKeyListenerC0137q(this.f612a, this.f613b, this.f617f, this.f615d, this.f616e, this.f614c);
        view$OnKeyListenerC0107d.mo564n(this.f613b);
        view$OnKeyListenerC0107d.mo573w(this.f623l);
        view$OnKeyListenerC0107d.mo568r(this.f617f);
        view$OnKeyListenerC0107d.mo541h(this.f620i);
        view$OnKeyListenerC0107d.mo570t(this.f619h);
        view$OnKeyListenerC0107d.mo571u(this.f618g);
        return view$OnKeyListenerC0107d;
    }

    /* renamed from: l */
    private void m702l(int i, int i2, boolean z, boolean z2) {
        AbstractC0128k mo818c = mo818c();
        mo818c.mo574x(z2);
        if (z) {
            if ((C1083e.m6030b(this.f618g, C1132w.m6249B(this.f617f)) & 7) == 5) {
                i -= this.f617f.getWidth();
            }
            mo818c.mo572v(i);
            mo818c.mo575y(i2);
            int i3 = (int) ((this.f612a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            mo818c.mo816s(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        mo818c.show();
    }

    /* renamed from: b */
    public void mo817b() {
        if (mo819d()) {
            this.f621j.dismiss();
        }
    }

    /* renamed from: c */
    public AbstractC0128k mo818c() {
        if (this.f621j == null) {
            this.f621j = m701a();
        }
        return this.f621j;
    }

    /* renamed from: d */
    public boolean mo819d() {
        AbstractC0128k abstractC0128k = this.f621j;
        return abstractC0128k != null && abstractC0128k.mo558a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void mo820e() {
        this.f621j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f622k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* renamed from: f */
    public void mo821f(View view) {
        this.f617f = view;
    }

    /* renamed from: g */
    public void mo822g(boolean z) {
        this.f619h = z;
        AbstractC0128k abstractC0128k = this.f621j;
        if (abstractC0128k != null) {
            abstractC0128k.mo570t(z);
        }
    }

    /* renamed from: h */
    public void mo823h(int i) {
        this.f618g = i;
    }

    /* renamed from: i */
    public void mo824i(PopupWindow.OnDismissListener onDismissListener) {
        this.f622k = onDismissListener;
    }

    /* renamed from: j */
    public void mo825j(AbstractC0131m.AbstractC0132a abstractC0132a) {
        this.f620i = abstractC0132a;
        AbstractC0128k abstractC0128k = this.f621j;
        if (abstractC0128k != null) {
            abstractC0128k.mo541h(abstractC0132a);
        }
    }

    /* renamed from: k */
    public void mo826k() {
        if (mo827m()) {
            return;
        }
        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
    }

    /* renamed from: m */
    public boolean mo827m() {
        if (mo819d()) {
            return true;
        }
        if (this.f617f == null) {
            return false;
        }
        m702l(0, 0, false, false);
        return true;
    }

    /* renamed from: n */
    public boolean mo828n(int i, int i2) {
        if (mo819d()) {
            return true;
        }
        if (this.f617f == null) {
            return false;
        }
        m702l(i, i2, true, true);
        return true;
    }
}
