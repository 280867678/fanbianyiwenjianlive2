package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.AbstractC0141m;
import p006b.p007a.C0874d;
import p006b.p028g.p038l.C1109e;
import p006b.p028g.p038l.C1158w;

/* renamed from: androidx.appcompat.view.menu.l */
/* loaded from: classes.dex */
public class C0139l {

    /* renamed from: a */
    private final Context f612a;

    /* renamed from: b */
    private final C0126g f613b;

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
    private AbstractC0141m.AbstractC0142a f620i;

    /* renamed from: j */
    private AbstractC0138k f621j;

    /* renamed from: k */
    private PopupWindow.OnDismissListener f622k;

    /* renamed from: l */
    private final PopupWindow.OnDismissListener f623l;

    /* renamed from: androidx.appcompat.view.menu.l$a */
    /* loaded from: classes.dex */
    class C0140a implements PopupWindow.OnDismissListener {
        C0140a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C0139l.this.mo26799e();
        }
    }

    public C0139l(Context context, C0126g c0126g, View view, boolean z, int i) {
        this(context, c0126g, view, z, i, 0);
    }

    public C0139l(Context context, C0126g c0126g, View view, boolean z, int i, int i2) {
        this.f618g = 8388611;
        this.f623l = new C0140a();
        this.f612a = context;
        this.f613b = c0126g;
        this.f617f = view;
        this.f614c = z;
        this.f615d = i;
        this.f616e = i2;
    }

    /* renamed from: a */
    private AbstractC0138k m27143a() {
        Display defaultDisplay = ((WindowManager) this.f612a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        AbstractC0138k view$OnKeyListenerC0117d = Math.min(point.x, point.y) >= this.f612a.getResources().getDimensionPixelSize(C0874d.f4253c) ? new View$OnKeyListenerC0117d(this.f612a, this.f617f, this.f615d, this.f616e, this.f614c) : new View$OnKeyListenerC0147q(this.f612a, this.f613b, this.f617f, this.f615d, this.f616e, this.f614c);
        view$OnKeyListenerC0117d.mo27128n(this.f613b);
        view$OnKeyListenerC0117d.mo27123w(this.f623l);
        view$OnKeyListenerC0117d.mo27127r(this.f617f);
        view$OnKeyListenerC0117d.mo27129h(this.f620i);
        view$OnKeyListenerC0117d.mo27126t(this.f619h);
        view$OnKeyListenerC0117d.mo27125u(this.f618g);
        return view$OnKeyListenerC0117d;
    }

    /* renamed from: l */
    private void m27133l(int i, int i2, boolean z, boolean z2) {
        AbstractC0138k m27141c = m27141c();
        m27141c.mo27122x(z2);
        if (z) {
            if ((C1109e.m22842b(this.f618g, C1158w.m22644B(this.f617f)) & 7) == 5) {
                i -= this.f617f.getWidth();
            }
            m27141c.mo27124v(i);
            m27141c.mo27121y(i2);
            int i3 = (int) ((this.f612a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            m27141c.m27145s(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        m27141c.show();
    }

    /* renamed from: b */
    public void m27142b() {
        if (m27140d()) {
            this.f621j.dismiss();
        }
    }

    /* renamed from: c */
    public AbstractC0138k m27141c() {
        if (this.f621j == null) {
            this.f621j = m27143a();
        }
        return this.f621j;
    }

    /* renamed from: d */
    public boolean m27140d() {
        AbstractC0138k abstractC0138k = this.f621j;
        return abstractC0138k != null && abstractC0138k.mo26535a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void mo26799e() {
        this.f621j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f622k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* renamed from: f */
    public void m27139f(View view) {
        this.f617f = view;
    }

    /* renamed from: g */
    public void m27138g(boolean z) {
        this.f619h = z;
        AbstractC0138k abstractC0138k = this.f621j;
        if (abstractC0138k != null) {
            abstractC0138k.mo27126t(z);
        }
    }

    /* renamed from: h */
    public void m27137h(int i) {
        this.f618g = i;
    }

    /* renamed from: i */
    public void m27136i(PopupWindow.OnDismissListener onDismissListener) {
        this.f622k = onDismissListener;
    }

    /* renamed from: j */
    public void m27135j(AbstractC0141m.AbstractC0142a abstractC0142a) {
        this.f620i = abstractC0142a;
        AbstractC0138k abstractC0138k = this.f621j;
        if (abstractC0138k != null) {
            abstractC0138k.mo27129h(abstractC0142a);
        }
    }

    /* renamed from: k */
    public void m27134k() {
        if (m27132m()) {
            return;
        }
        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
    }

    /* renamed from: m */
    public boolean m27132m() {
        if (m27140d()) {
            return true;
        }
        if (this.f617f == null) {
            return false;
        }
        m27133l(0, 0, false, false);
        return true;
    }

    /* renamed from: n */
    public boolean m27131n(int i, int i2) {
        if (m27140d()) {
            return true;
        }
        if (this.f617f == null) {
            return false;
        }
        m27133l(i, i2, true, true);
        return true;
    }
}
