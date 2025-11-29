package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.C1144x;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.j0 */
/* loaded from: classes.dex */
public class View$OnLongClickListenerC0239j0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    private static View$OnLongClickListenerC0239j0 f1184a;

    /* renamed from: b */
    private static View$OnLongClickListenerC0239j0 f1185b;

    /* renamed from: c */
    private final View f1186c;

    /* renamed from: d */
    private final CharSequence f1187d;

    /* renamed from: e */
    private final int f1188e;

    /* renamed from: f */
    private final Runnable f1189f = new RunnableC0240a();

    /* renamed from: g */
    private final Runnable f1190g = new RunnableC0241b();

    /* renamed from: h */
    private int f1191h;

    /* renamed from: i */
    private int f1192i;

    /* renamed from: j */
    private C0243k0 f1193j;

    /* renamed from: k */
    private boolean f1194k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.j0$a */
    /* loaded from: classes.dex */
    public class RunnableC0240a implements Runnable {
        RunnableC0240a() {
            View$OnLongClickListenerC0239j0.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            View$OnLongClickListenerC0239j0.this.mo1771g(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.j0$b */
    /* loaded from: classes.dex */
    public class RunnableC0241b implements Runnable {
        RunnableC0241b() {
            View$OnLongClickListenerC0239j0.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            View$OnLongClickListenerC0239j0.this.mo1770c();
        }
    }

    private View$OnLongClickListenerC0239j0(View view, CharSequence charSequence) {
        this.f1186c = view;
        this.f1187d = charSequence;
        this.f1188e = C1144x.m6385c(ViewConfiguration.get(view.getContext()));
        m1269b();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    /* renamed from: a */
    private void m1268a() {
        this.f1186c.removeCallbacks(this.f1189f);
    }

    /* renamed from: b */
    private void m1269b() {
        this.f1191h = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        this.f1192i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
    }

    /* renamed from: d */
    private void m1270d() {
        this.f1186c.postDelayed(this.f1189f, ViewConfiguration.getLongPressTimeout());
    }

    /* renamed from: e */
    private static void m1271e(View$OnLongClickListenerC0239j0 view$OnLongClickListenerC0239j0) {
        View$OnLongClickListenerC0239j0 view$OnLongClickListenerC0239j02 = f1184a;
        if (view$OnLongClickListenerC0239j02 != null) {
            view$OnLongClickListenerC0239j02.m1268a();
        }
        f1184a = view$OnLongClickListenerC0239j0;
        if (view$OnLongClickListenerC0239j0 != null) {
            view$OnLongClickListenerC0239j0.m1270d();
        }
    }

    /* renamed from: f */
    public static void m1272f(View view, CharSequence charSequence) {
        View$OnLongClickListenerC0239j0 view$OnLongClickListenerC0239j0 = f1184a;
        if (view$OnLongClickListenerC0239j0 != null && view$OnLongClickListenerC0239j0.f1186c == view) {
            m1271e(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new View$OnLongClickListenerC0239j0(view, charSequence);
            return;
        }
        View$OnLongClickListenerC0239j0 view$OnLongClickListenerC0239j02 = f1185b;
        if (view$OnLongClickListenerC0239j02 != null && view$OnLongClickListenerC0239j02.f1186c == view) {
            view$OnLongClickListenerC0239j02.mo1770c();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    /* renamed from: h */
    private boolean m1273h(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (Math.abs(x - this.f1191h) > this.f1188e || Math.abs(y - this.f1192i) > this.f1188e) {
            this.f1191h = x;
            this.f1192i = y;
            return true;
        }
        return false;
    }

    /* renamed from: c */
    void mo1770c() {
        if (f1185b == this) {
            f1185b = null;
            C0243k0 c0243k0 = this.f1193j;
            if (c0243k0 != null) {
                c0243k0.mo1780c();
                this.f1193j = null;
                m1269b();
                this.f1186c.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f1184a == this) {
            m1271e(null);
        }
        this.f1186c.removeCallbacks(this.f1190g);
    }

    /* renamed from: g */
    void mo1771g(boolean z) {
        long longPressTimeout;
        if (!C1132w.m6281R(this.f1186c)) {
            return;
        }
        m1271e(null);
        View$OnLongClickListenerC0239j0 view$OnLongClickListenerC0239j0 = f1185b;
        if (view$OnLongClickListenerC0239j0 != null) {
            view$OnLongClickListenerC0239j0.mo1770c();
        }
        f1185b = this;
        this.f1194k = z;
        C0243k0 c0243k0 = new C0243k0(this.f1186c.getContext());
        this.f1193j = c0243k0;
        c0243k0.mo1782e(this.f1186c, this.f1191h, this.f1192i, this.f1194k, this.f1187d);
        this.f1186c.addOnAttachStateChangeListener(this);
        if (this.f1194k) {
            longPressTimeout = 2500;
        } else {
            longPressTimeout = ((C1132w.m6269L(this.f1186c) & 1) == 1 ? 3000L : 15000L) - ViewConfiguration.getLongPressTimeout();
        }
        this.f1186c.removeCallbacks(this.f1190g);
        this.f1186c.postDelayed(this.f1190g, longPressTimeout);
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1193j == null || !this.f1194k) {
            AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1186c.getContext().getSystemService("accessibility");
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                return false;
            }
            int action = motionEvent.getAction();
            if (action != 7) {
                if (action == 10) {
                    m1269b();
                    mo1770c();
                }
            } else if (this.f1186c.isEnabled() && this.f1193j == null && m1273h(motionEvent)) {
                m1271e(this);
            }
            return false;
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f1191h = view.getWidth() / 2;
        this.f1192i = view.getHeight() / 2;
        mo1771g(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        mo1770c();
    }
}
