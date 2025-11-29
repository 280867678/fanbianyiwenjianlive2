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
    private static final String f1503a = "TooltipCompatHandler";

    /* renamed from: b */
    private static final long f1504b = 2500;

    /* renamed from: c */
    private static final long f1505c = 15000;

    /* renamed from: d */
    private static final long f1506d = 3000;

    /* renamed from: n */
    private static TooltipCompatHandler f1507n;

    /* renamed from: o */
    private static TooltipCompatHandler f1508o;

    /* renamed from: e */
    private final View f1509e;

    /* renamed from: f */
    private final CharSequence f1510f;

    /* renamed from: g */
    private final int f1511g;

    /* renamed from: h */
    private final Runnable f1512h = new Runnable() { // from class: androidx.appcompat.widget.ai.1
        @Override // java.lang.Runnable
        public void run() {
            TooltipCompatHandler.this.m37753a(false);
        }
    };

    /* renamed from: i */
    private final Runnable f1513i = new Runnable() { // from class: androidx.appcompat.widget.ai.2
        @Override // java.lang.Runnable
        public void run() {
            TooltipCompatHandler.this.m37757a();
        }
    };

    /* renamed from: j */
    private int f1514j;

    /* renamed from: k */
    private int f1515k;

    /* renamed from: l */
    private TooltipPopup f1516l;

    /* renamed from: m */
    private boolean f1517m;

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    /* renamed from: a */
    public static void m37755a(View view, CharSequence charSequence) {
        TooltipCompatHandler aiVar = f1507n;
        if (aiVar != null && aiVar.f1509e == view) {
            m37754a((TooltipCompatHandler) null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            TooltipCompatHandler aiVar2 = f1508o;
            if (aiVar2 != null && aiVar2.f1509e == view) {
                aiVar2.m37757a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new TooltipCompatHandler(view, charSequence);
    }

    private TooltipCompatHandler(View view, CharSequence charSequence) {
        this.f1509e = view;
        this.f1510f = charSequence;
        this.f1511g = ViewConfigurationCompat.m34857c(ViewConfiguration.get(this.f1509e.getContext()));
        m37750d();
        this.f1509e.setOnLongClickListener(this);
        this.f1509e.setOnHoverListener(this);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f1514j = view.getWidth() / 2;
        this.f1515k = view.getHeight() / 2;
        m37753a(true);
        return true;
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1516l != null && this.f1517m) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1509e.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                m37750d();
                m37757a();
            }
        } else if (this.f1509e.isEnabled() && this.f1516l == null && m37756a(motionEvent)) {
            m37754a(this);
        }
        return false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m37757a();
    }

    /* renamed from: a */
    void m37753a(boolean z) {
        long j;
        if (ViewCompat.m35270ai(this.f1509e)) {
            m37754a((TooltipCompatHandler) null);
            TooltipCompatHandler aiVar = f1508o;
            if (aiVar != null) {
                aiVar.m37757a();
            }
            f1508o = this;
            this.f1517m = z;
            this.f1516l = new TooltipPopup(this.f1509e.getContext());
            this.f1516l.m37746a(this.f1509e, this.f1514j, this.f1515k, this.f1517m, this.f1510f);
            this.f1509e.addOnAttachStateChangeListener(this);
            if (this.f1517m) {
                j = f1504b;
            } else if ((ViewCompat.m35331S(this.f1509e) & 1) == 1) {
                j = f1506d - ViewConfiguration.getLongPressTimeout();
            } else {
                j = f1505c - ViewConfiguration.getLongPressTimeout();
            }
            this.f1509e.removeCallbacks(this.f1513i);
            this.f1509e.postDelayed(this.f1513i, j);
        }
    }

    /* renamed from: a */
    void m37757a() {
        if (f1508o == this) {
            f1508o = null;
            TooltipPopup ajVar = this.f1516l;
            if (ajVar != null) {
                ajVar.m37749a();
                this.f1516l = null;
                m37750d();
                this.f1509e.removeOnAttachStateChangeListener(this);
            } else {
                Log.e(f1503a, "sActiveHandler.mPopup == null");
            }
        }
        if (f1507n == this) {
            m37754a((TooltipCompatHandler) null);
        }
        this.f1509e.removeCallbacks(this.f1513i);
    }

    /* renamed from: a */
    private static void m37754a(TooltipCompatHandler aiVar) {
        TooltipCompatHandler aiVar2 = f1507n;
        if (aiVar2 != null) {
            aiVar2.m37751c();
        }
        f1507n = aiVar;
        TooltipCompatHandler aiVar3 = f1507n;
        if (aiVar3 != null) {
            aiVar3.m37752b();
        }
    }

    /* renamed from: b */
    private void m37752b() {
        this.f1509e.postDelayed(this.f1512h, ViewConfiguration.getLongPressTimeout());
    }

    /* renamed from: c */
    private void m37751c() {
        this.f1509e.removeCallbacks(this.f1512h);
    }

    /* renamed from: a */
    private boolean m37756a(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (Math.abs(x - this.f1514j) <= this.f1511g && Math.abs(y - this.f1515k) <= this.f1511g) {
            return false;
        }
        this.f1514j = x;
        this.f1515k = y;
        return true;
    }

    /* renamed from: d */
    private void m37750d() {
        this.f1514j = Integer.MAX_VALUE;
        this.f1515k = Integer.MAX_VALUE;
    }
}
