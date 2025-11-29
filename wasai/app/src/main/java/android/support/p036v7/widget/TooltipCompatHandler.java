package android.support.p036v7.widget;

import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.ViewConfigurationCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import com.zhihu.matisse.filter.Filter;

/* renamed from: android.support.v7.widget.bt */
/* loaded from: classes.dex */
class TooltipCompatHandler implements View.OnAttachStateChangeListener, View.OnHoverListener, View.OnLongClickListener {

    /* renamed from: j */
    private static TooltipCompatHandler f4156j;

    /* renamed from: k */
    private static TooltipCompatHandler f4157k;

    /* renamed from: a */
    private final View f4158a;

    /* renamed from: b */
    private final CharSequence f4159b;

    /* renamed from: c */
    private final int f4160c;

    /* renamed from: d */
    private final Runnable f4161d = new Runnable() { // from class: android.support.v7.widget.bt.1
        @Override // java.lang.Runnable
        public void run() {
            TooltipCompatHandler.this.m21941a(false);
        }
    };

    /* renamed from: e */
    private final Runnable f4162e = new Runnable() { // from class: android.support.v7.widget.bt.2
        @Override // java.lang.Runnable
        public void run() {
            TooltipCompatHandler.this.m21945a();
        }
    };

    /* renamed from: f */
    private int f4163f;

    /* renamed from: g */
    private int f4164g;

    /* renamed from: h */
    private TooltipPopup f4165h;

    /* renamed from: i */
    private boolean f4166i;

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    /* renamed from: a */
    public static void m21942a(View view, CharSequence charSequence) {
        TooltipCompatHandler btVar = f4156j;
        if (btVar != null && btVar.f4158a == view) {
            m21944a((TooltipCompatHandler) null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            TooltipCompatHandler btVar2 = f4157k;
            if (btVar2 != null && btVar2.f4158a == view) {
                btVar2.m21945a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new TooltipCompatHandler(view, charSequence);
    }

    private TooltipCompatHandler(View view, CharSequence charSequence) {
        this.f4158a = view;
        this.f4159b = charSequence;
        this.f4160c = ViewConfigurationCompat.m23639a(ViewConfiguration.get(this.f4158a.getContext()));
        m21938d();
        this.f4158a.setOnLongClickListener(this);
        this.f4158a.setOnHoverListener(this);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f4163f = view.getWidth() / 2;
        this.f4164g = view.getHeight() / 2;
        m21941a(true);
        return true;
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f4165h != null && this.f4166i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f4158a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                m21938d();
                m21945a();
            }
        } else if (this.f4158a.isEnabled() && this.f4165h == null && m21943a(motionEvent)) {
            m21944a(this);
        }
        return false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m21945a();
    }

    /* renamed from: a */
    void m21941a(boolean z) {
        long j;
        if (ViewCompat.m23648z(this.f4158a)) {
            m21944a((TooltipCompatHandler) null);
            TooltipCompatHandler btVar = f4157k;
            if (btVar != null) {
                btVar.m21945a();
            }
            f4157k = this;
            this.f4166i = z;
            this.f4165h = new TooltipPopup(this.f4158a.getContext());
            this.f4165h.m21934a(this.f4158a, this.f4163f, this.f4164g, this.f4166i, this.f4159b);
            this.f4158a.addOnAttachStateChangeListener(this);
            if (this.f4166i) {
                j = 2500;
            } else if ((ViewCompat.m23660n(this.f4158a) & 1) == 1) {
                j = 3000 - ViewConfiguration.getLongPressTimeout();
            } else {
                j = 15000 - ViewConfiguration.getLongPressTimeout();
            }
            this.f4158a.removeCallbacks(this.f4162e);
            this.f4158a.postDelayed(this.f4162e, j);
        }
    }

    /* renamed from: a */
    void m21945a() {
        if (f4157k == this) {
            f4157k = null;
            TooltipPopup buVar = this.f4165h;
            if (buVar != null) {
                buVar.m21937a();
                this.f4165h = null;
                m21938d();
                this.f4158a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f4156j == this) {
            m21944a((TooltipCompatHandler) null);
        }
        this.f4158a.removeCallbacks(this.f4162e);
    }

    /* renamed from: a */
    private static void m21944a(TooltipCompatHandler btVar) {
        TooltipCompatHandler btVar2 = f4156j;
        if (btVar2 != null) {
            btVar2.m21939c();
        }
        f4156j = btVar;
        TooltipCompatHandler btVar3 = f4156j;
        if (btVar3 != null) {
            btVar3.m21940b();
        }
    }

    /* renamed from: b */
    private void m21940b() {
        this.f4158a.postDelayed(this.f4161d, ViewConfiguration.getLongPressTimeout());
    }

    /* renamed from: c */
    private void m21939c() {
        this.f4158a.removeCallbacks(this.f4161d);
    }

    /* renamed from: a */
    private boolean m21943a(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (Math.abs(x - this.f4163f) <= this.f4160c && Math.abs(y - this.f4164g) <= this.f4160c) {
            return false;
        }
        this.f4163f = x;
        this.f4164g = y;
        return true;
    }

    /* renamed from: d */
    private void m21938d() {
        this.f4163f = Filter.MAX;
        this.f4164g = Filter.MAX;
    }
}
