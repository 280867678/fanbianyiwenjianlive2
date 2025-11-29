package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.C1162x;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.j0 */
/* loaded from: classes.dex */
public class View$OnLongClickListenerC0250j0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    private static View$OnLongClickListenerC0250j0 f1184a;

    /* renamed from: b */
    private static View$OnLongClickListenerC0250j0 f1185b;

    /* renamed from: c */
    private final View f1186c;

    /* renamed from: d */
    private final CharSequence f1187d;

    /* renamed from: e */
    private final int f1188e;

    /* renamed from: f */
    private final Runnable f1189f = new RunnableC0251a();

    /* renamed from: g */
    private final Runnable f1190g = new RunnableC0252b();

    /* renamed from: h */
    private int f1191h;

    /* renamed from: i */
    private int f1192i;

    /* renamed from: j */
    private C0254k0 f1193j;

    /* renamed from: k */
    private boolean f1194k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.j0$a */
    /* loaded from: classes.dex */
    public class RunnableC0251a implements Runnable {
        RunnableC0251a() {
            View$OnLongClickListenerC0250j0.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            View$OnLongClickListenerC0250j0.this.m25665g(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.j0$b */
    /* loaded from: classes.dex */
    public class RunnableC0252b implements Runnable {
        RunnableC0252b() {
            View$OnLongClickListenerC0250j0.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            View$OnLongClickListenerC0250j0.this.m25669c();
        }
    }

    private View$OnLongClickListenerC0250j0(View view, CharSequence charSequence) {
        this.f1186c = view;
        this.f1187d = charSequence;
        this.f1188e = C1162x.m21472c(ViewConfiguration.get(view.getContext()));
        m25670b();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    /* renamed from: a */
    private void m25671a() {
        this.f1186c.removeCallbacks(this.f1189f);
    }

    /* renamed from: b */
    private void m25670b() {
        this.f1191h = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        this.f1192i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
    }

    /* renamed from: d */
    private void m25668d() {
        this.f1186c.postDelayed(this.f1189f, ViewConfiguration.getLongPressTimeout());
    }

    /* renamed from: e */
    private static void m25667e(View$OnLongClickListenerC0250j0 view$OnLongClickListenerC0250j0) {
        View$OnLongClickListenerC0250j0 view$OnLongClickListenerC0250j02 = f1184a;
        if (view$OnLongClickListenerC0250j02 != null) {
            view$OnLongClickListenerC0250j02.m25671a();
        }
        f1184a = view$OnLongClickListenerC0250j0;
        if (view$OnLongClickListenerC0250j0 != null) {
            view$OnLongClickListenerC0250j0.m25668d();
        }
    }

    /* renamed from: f */
    public static void m25666f(View view, CharSequence charSequence) {
        View$OnLongClickListenerC0250j0 view$OnLongClickListenerC0250j0 = f1184a;
        if (view$OnLongClickListenerC0250j0 != null && view$OnLongClickListenerC0250j0.f1186c == view) {
            m25667e(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new View$OnLongClickListenerC0250j0(view, charSequence);
            return;
        }
        View$OnLongClickListenerC0250j0 view$OnLongClickListenerC0250j02 = f1185b;
        if (view$OnLongClickListenerC0250j02 != null && view$OnLongClickListenerC0250j02.f1186c == view) {
            view$OnLongClickListenerC0250j02.m25669c();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    /* renamed from: h */
    private boolean m25664h(MotionEvent motionEvent) {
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
    void m25669c() {
        if (f1185b == this) {
            f1185b = null;
            C0254k0 c0254k0 = this.f1193j;
            if (c0254k0 != null) {
                c0254k0.m25657c();
                this.f1193j = null;
                m25670b();
                this.f1186c.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f1184a == this) {
            m25667e(null);
        }
        this.f1186c.removeCallbacks(this.f1190g);
    }

    /* renamed from: g */
    void m25665g(boolean z) {
        long longPressTimeout;
        if (!C1150w.m21567R(this.f1186c)) {
            return;
        }
        m25667e(null);
        View$OnLongClickListenerC0250j0 view$OnLongClickListenerC0250j0 = f1185b;
        if (view$OnLongClickListenerC0250j0 != null) {
            view$OnLongClickListenerC0250j0.m25669c();
        }
        f1185b = this;
        this.f1194k = z;
        C0254k0 c0254k0 = new C0254k0(this.f1186c.getContext());
        this.f1193j = c0254k0;
        c0254k0.m25655e(this.f1186c, this.f1191h, this.f1192i, this.f1194k, this.f1187d);
        this.f1186c.addOnAttachStateChangeListener(this);
        if (this.f1194k) {
            longPressTimeout = 2500;
        } else {
            longPressTimeout = ((C1150w.m21579L(this.f1186c) & 1) == 1 ? 3000L : 15000L) - ViewConfiguration.getLongPressTimeout();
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
                    m25670b();
                    m25669c();
                }
            } else if (this.f1186c.isEnabled() && this.f1193j == null && m25664h(motionEvent)) {
                m25667e(this);
            }
            return false;
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f1191h = view.getWidth() / 2;
        this.f1192i = view.getHeight() / 2;
        m25665g(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m25669c();
    }
}
