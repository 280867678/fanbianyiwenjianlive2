package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.widget.ai */
/* loaded from: classes.dex */
class TooltipCompatHandler implements View.OnAttachStateChangeListener, View.OnHoverListener, View.OnLongClickListener {

    /* renamed from: a */
    private static final String f1497a = "TooltipCompatHandler";

    /* renamed from: b */
    private static final long f1498b = 2500;

    /* renamed from: c */
    private static final long f1499c = 15000;

    /* renamed from: d */
    private static final long f1500d = 3000;

    /* renamed from: n */
    private static TooltipCompatHandler f1501n;

    /* renamed from: o */
    private static TooltipCompatHandler f1502o;

    /* renamed from: e */
    private final View f1503e;

    /* renamed from: f */
    private final CharSequence f1504f;

    /* renamed from: g */
    private final int f1505g;

    /* renamed from: h */
    private final Runnable f1506h = new Runnable() { // from class: androidx.appcompat.widget.ai.1
        @Override // java.lang.Runnable
        public void run() {
            TooltipCompatHandler.this.m42673a(false);
        }
    };

    /* renamed from: i */
    private final Runnable f1507i = new Runnable() { // from class: androidx.appcompat.widget.ai.2
        @Override // java.lang.Runnable
        public void run() {
            TooltipCompatHandler.this.m42677a();
        }
    };

    /* renamed from: j */
    private int f1508j;

    /* renamed from: k */
    private int f1509k;

    /* renamed from: l */
    private TooltipPopup f1510l;

    /* renamed from: m */
    private boolean f1511m;

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    /* renamed from: a */
    public static void m42675a(View view, CharSequence charSequence) {
        TooltipCompatHandler aiVar = f1501n;
        if (aiVar != null && aiVar.f1503e == view) {
            m42674a((TooltipCompatHandler) null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            TooltipCompatHandler aiVar2 = f1502o;
            if (aiVar2 != null && aiVar2.f1503e == view) {
                aiVar2.m42677a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new TooltipCompatHandler(view, charSequence);
    }

    private TooltipCompatHandler(View view, CharSequence charSequence) {
        this.f1503e = view;
        this.f1504f = charSequence;
        this.f1505g = ViewConfigurationCompat.m38609c(ViewConfiguration.get(this.f1503e.getContext()));
        m42670d();
        this.f1503e.setOnLongClickListener(this);
        this.f1503e.setOnHoverListener(this);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f1508j = view.getWidth() / 2;
        this.f1509k = view.getHeight() / 2;
        m42673a(true);
        return true;
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1510l != null && this.f1511m) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1503e.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                m42670d();
                m42677a();
            }
        } else if (this.f1503e.isEnabled() && this.f1510l == null && m42676a(motionEvent)) {
            m42674a(this);
        }
        return false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m42677a();
    }

    /* renamed from: a */
    void m42673a(boolean z) {
        long j;
        if (ViewCompat.m39031ak(this.f1503e)) {
            m42674a((TooltipCompatHandler) null);
            TooltipCompatHandler aiVar = f1502o;
            if (aiVar != null) {
                aiVar.m42677a();
            }
            f1502o = this;
            this.f1511m = z;
            this.f1510l = new TooltipPopup(this.f1503e.getContext());
            this.f1510l.m42666a(this.f1503e, this.f1508j, this.f1509k, this.f1511m, this.f1504f);
            this.f1503e.addOnAttachStateChangeListener(this);
            if (this.f1511m) {
                j = f1498b;
            } else if ((ViewCompat.m39099S(this.f1503e) & 1) == 1) {
                j = f1500d - ViewConfiguration.getLongPressTimeout();
            } else {
                j = f1499c - ViewConfiguration.getLongPressTimeout();
            }
            this.f1503e.removeCallbacks(this.f1507i);
            this.f1503e.postDelayed(this.f1507i, j);
        }
    }

    /* renamed from: a */
    void m42677a() {
        if (f1502o == this) {
            f1502o = null;
            TooltipPopup ajVar = this.f1510l;
            if (ajVar != null) {
                ajVar.m42669a();
                this.f1510l = null;
                m42670d();
                this.f1503e.removeOnAttachStateChangeListener(this);
            } else {
                Log.e(f1497a, "sActiveHandler.mPopup == null");
            }
        }
        if (f1501n == this) {
            m42674a((TooltipCompatHandler) null);
        }
        this.f1503e.removeCallbacks(this.f1507i);
    }

    /* renamed from: a */
    private static void m42674a(TooltipCompatHandler aiVar) {
        TooltipCompatHandler aiVar2 = f1501n;
        if (aiVar2 != null) {
            aiVar2.m42671c();
        }
        f1501n = aiVar;
        TooltipCompatHandler aiVar3 = f1501n;
        if (aiVar3 != null) {
            aiVar3.m42672b();
        }
    }

    /* renamed from: b */
    private void m42672b() {
        this.f1503e.postDelayed(this.f1506h, ViewConfiguration.getLongPressTimeout());
    }

    /* renamed from: c */
    private void m42671c() {
        this.f1503e.removeCallbacks(this.f1506h);
    }

    /* renamed from: a */
    private boolean m42676a(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (Math.abs(x - this.f1508j) <= this.f1505g && Math.abs(y - this.f1509k) <= this.f1505g) {
            return false;
        }
        this.f1508j = x;
        this.f1509k = y;
        return true;
    }

    /* renamed from: d */
    private void m42670d() {
        this.f1508j = Integer.MAX_VALUE;
        this.f1509k = Integer.MAX_VALUE;
    }
}
