package cd;

import android.support.annotation.RestrictTo;
import android.support.p019v4.view.ViewCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̖̙̖̙̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class View$OnAttachStateChangeListenerC22576 implements View.OnAttachStateChangeListener, View.OnHoverListener, View.OnLongClickListener {
    private static final String TAG = "TooltipCompatHandler";

    /* renamed from: ̖̙̖̙̖̖̖  reason: not valid java name and contains not printable characters */
    private static final long f68436 = 2500;

    /* renamed from: ̖̙̖̙̙̖̖  reason: not valid java name and contains not printable characters */
    private static final long f68437 = 3000;

    /* renamed from: ̙̖̖̖̖̗̖  reason: not valid java name and contains not printable characters */
    private static View$OnAttachStateChangeListenerC22576 f68438 = null;

    /* renamed from: ̙̖̖̖̙̖̖  reason: not valid java name and contains not printable characters */
    private static final long f68439 = 15000;

    /* renamed from: ̙̙̖̖̖̖̖  reason: not valid java name and contains not printable characters */
    private static View$OnAttachStateChangeListenerC22576 f68440;

    /* renamed from: ̖̙̖̖̙̖̙  reason: not valid java name and contains not printable characters */
    private C22580 f68441;

    /* renamed from: ̖̙̖̙̙̗̙  reason: not valid java name and contains not printable characters */
    private int f68442;

    /* renamed from: ̗̖̖̙̖̗̖  reason: not valid java name and contains not printable characters */
    private final CharSequence f68443;

    /* renamed from: ̗̗̗̙̖̖̗  reason: not valid java name and contains not printable characters */
    private final View f68444;

    /* renamed from: ̙̖̙̖̖̙̙  reason: not valid java name and contains not printable characters */
    private boolean f68446;

    /* renamed from: ̙̙̖̙̗̙̙  reason: not valid java name and contains not printable characters */
    private int f68447;

    /* renamed from: ̙̙̙̖̗̙̙  reason: not valid java name and contains not printable characters */
    private final Runnable f68448 = new RunnableC22575(this);

    /* renamed from: ̙̖̖̙̙̙̗  reason: not valid java name and contains not printable characters */
    private final Runnable f68445 = new RunnableC22574(this);

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    public static void setTooltipText(View view, CharSequence charSequence) {
        View$OnAttachStateChangeListenerC22576 r0 = f68440;
        if (r0 != null && r0.f68444 == view) {
            m69309(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            View$OnAttachStateChangeListenerC22576 r3 = f68438;
            if (r3 != null && r3.f68444 == view) {
                r3.hide();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new View$OnAttachStateChangeListenerC22576(view, charSequence);
    }

    private View$OnAttachStateChangeListenerC22576(View view, CharSequence charSequence) {
        this.f68444 = view;
        this.f68443 = charSequence;
        this.f68444.setOnLongClickListener(this);
        this.f68444.setOnHoverListener(this);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f68442 = view.getWidth() / 2;
        this.f68447 = view.getHeight() / 2;
        m72957(true);
        return true;
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f68441 != null && this.f68446) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f68444.getContext().getSystemService(CryptoBox.decrypt("E9A14C337FFF15C35E30BCAA1D0D6632"));
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                hide();
            }
        } else if (this.f68444.isEnabled() && this.f68441 == null) {
            this.f68442 = (int) motionEvent.getX();
            this.f68447 = (int) motionEvent.getY();
            m69309(this);
        }
        return false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        hide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗̗̖̗  reason: not valid java name and contains not printable characters */
    public void m72957(boolean z) {
        long j;
        if (ViewCompat.isAttachedToWindow(this.f68444)) {
            m69309(null);
            View$OnAttachStateChangeListenerC22576 r0 = f68438;
            if (r0 != null) {
                r0.hide();
            }
            f68438 = this;
            this.f68446 = z;
            this.f68441 = new C22580(this.f68444.getContext());
            this.f68441.m69305(this.f68444, this.f68442, this.f68447, this.f68446, this.f68443);
            this.f68444.addOnAttachStateChangeListener(this);
            if (this.f68446) {
                j = f68436;
            } else if ((ViewCompat.getWindowSystemUiVisibility(this.f68444) & 1) == 1) {
                j = f68437 - ViewConfiguration.getLongPressTimeout();
            } else {
                j = f68439 - ViewConfiguration.getLongPressTimeout();
            }
            this.f68444.removeCallbacks(this.f68445);
            this.f68444.postDelayed(this.f68445, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hide() {
        if (f68438 == this) {
            f68438 = null;
            C22580 r0 = this.f68441;
            if (r0 != null) {
                r0.hide();
                this.f68441 = null;
                this.f68444.removeOnAttachStateChangeListener(this);
            } else {
                Log.e(CryptoBox.decrypt("5D6F725D4AFDACDB2EEC5BE853E2E76A642C42228617DBF8"), CryptoBox.decrypt("5BB8A50A31162CC9B55A3106FE59AA8AF0617919DC027C452BF1F075B8A29151"));
            }
        }
        if (f68440 == this) {
            m69309(null);
        }
        this.f68444.removeCallbacks(this.f68445);
    }

    /* renamed from: ̗ */
    private static void m69309(View$OnAttachStateChangeListenerC22576 r1) {
        View$OnAttachStateChangeListenerC22576 r0 = f68440;
        if (r0 != null) {
            r0.m72958();
        }
        f68440 = r1;
        View$OnAttachStateChangeListenerC22576 r12 = f68440;
        if (r12 != null) {
            r12.m72956();
        }
    }

    /* renamed from: ̗̖̗̗̙̗  reason: not valid java name and contains not printable characters */
    private void m72956() {
        this.f68444.postDelayed(this.f68448, ViewConfiguration.getLongPressTimeout());
    }

    /* renamed from: ̗̙̗̖̖̖  reason: not valid java name and contains not printable characters */
    private void m72958() {
        this.f68444.removeCallbacks(this.f68448);
    }
}
