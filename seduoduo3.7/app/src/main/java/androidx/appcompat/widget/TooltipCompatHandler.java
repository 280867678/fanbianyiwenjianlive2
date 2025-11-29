package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import com.tencent.smtt.export.external.DexClassLoaderProvider;

/* loaded from: classes.dex */
public class TooltipCompatHandler implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    public static TooltipCompatHandler f1422a;

    /* renamed from: b */
    public static TooltipCompatHandler f1423b;

    /* renamed from: c */
    public final View f1424c;

    /* renamed from: d */
    public final CharSequence f1425d;

    /* renamed from: e */
    public final int f1426e;

    /* renamed from: f */
    public final Runnable f1427f = new Runnable() { // from class: androidx.appcompat.widget.TooltipCompatHandler.1
        @Override // java.lang.Runnable
        public void run() {
            TooltipCompatHandler.this.m41584a(false);
        }
    };

    /* renamed from: g */
    public final Runnable f1428g = new Runnable() { // from class: androidx.appcompat.widget.TooltipCompatHandler.2
        @Override // java.lang.Runnable
        public void run() {
            TooltipCompatHandler.this.m41582c();
        }
    };

    /* renamed from: h */
    public int f1429h;

    /* renamed from: i */
    public int f1430i;

    /* renamed from: j */
    public TooltipPopup f1431j;

    /* renamed from: k */
    public boolean f1432k;

    public TooltipCompatHandler(View view, CharSequence charSequence) {
        this.f1424c = view;
        this.f1425d = charSequence;
        this.f1426e = ViewConfigurationCompat.m39550a(ViewConfiguration.get(this.f1424c.getContext()));
        m41583b();
        this.f1424c.setOnLongClickListener(this);
        this.f1424c.setOnHoverListener(this);
    }

    /* renamed from: a */
    public static void m41586a(View view, CharSequence charSequence) {
        TooltipCompatHandler tooltipCompatHandler = f1422a;
        if (tooltipCompatHandler != null && tooltipCompatHandler.f1424c == view) {
            m41585a((TooltipCompatHandler) null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            TooltipCompatHandler tooltipCompatHandler2 = f1423b;
            if (tooltipCompatHandler2 != null && tooltipCompatHandler2.f1424c == view) {
                tooltipCompatHandler2.m41582c();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new TooltipCompatHandler(view, charSequence);
    }

    /* renamed from: b */
    public final void m41583b() {
        this.f1429h = Integer.MAX_VALUE;
        this.f1430i = Integer.MAX_VALUE;
    }

    /* renamed from: c */
    public void m41582c() {
        if (f1423b == this) {
            f1423b = null;
            TooltipPopup tooltipPopup = this.f1431j;
            if (tooltipPopup != null) {
                tooltipPopup.m41580a();
                this.f1431j = null;
                m41583b();
                this.f1424c.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f1422a == this) {
            m41585a((TooltipCompatHandler) null);
        }
        this.f1424c.removeCallbacks(this.f1428g);
    }

    /* renamed from: d */
    public final void m41581d() {
        this.f1424c.postDelayed(this.f1427f, ViewConfiguration.getLongPressTimeout());
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1431j != null && this.f1432k) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1424c.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                m41583b();
                m41582c();
            }
        } else if (this.f1424c.isEnabled() && this.f1431j == null && m41587a(motionEvent)) {
            m41585a(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f1429h = view.getWidth() / 2;
        this.f1430i = view.getHeight() / 2;
        m41584a(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m41582c();
    }

    /* renamed from: a */
    public void m41584a(boolean z) {
        long j;
        int i;
        long j2;
        if (ViewCompat.m39667J(this.f1424c)) {
            m41585a((TooltipCompatHandler) null);
            TooltipCompatHandler tooltipCompatHandler = f1423b;
            if (tooltipCompatHandler != null) {
                tooltipCompatHandler.m41582c();
            }
            f1423b = this;
            this.f1432k = z;
            this.f1431j = new TooltipPopup(this.f1424c.getContext());
            this.f1431j.m41577a(this.f1424c, this.f1429h, this.f1430i, this.f1432k, this.f1425d);
            this.f1424c.addOnAttachStateChangeListener(this);
            if (this.f1432k) {
                j = 2500;
            } else {
                if ((ViewCompat.m39673D(this.f1424c) & 1) == 1) {
                    j2 = DexClassLoaderProvider.LOAD_DEX_DELAY;
                    i = ViewConfiguration.getLongPressTimeout();
                } else {
                    j2 = 15000;
                    i = ViewConfiguration.getLongPressTimeout();
                }
                j = j2 - i;
            }
            this.f1424c.removeCallbacks(this.f1428g);
            this.f1424c.postDelayed(this.f1428g, j);
        }
    }

    /* renamed from: a */
    public static void m41585a(TooltipCompatHandler tooltipCompatHandler) {
        TooltipCompatHandler tooltipCompatHandler2 = f1422a;
        if (tooltipCompatHandler2 != null) {
            tooltipCompatHandler2.m41588a();
        }
        f1422a = tooltipCompatHandler;
        TooltipCompatHandler tooltipCompatHandler3 = f1422a;
        if (tooltipCompatHandler3 != null) {
            tooltipCompatHandler3.m41581d();
        }
    }

    /* renamed from: a */
    public final void m41588a() {
        this.f1424c.removeCallbacks(this.f1427f);
    }

    /* renamed from: a */
    public final boolean m41587a(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (Math.abs(x - this.f1429h) <= this.f1426e && Math.abs(y - this.f1430i) <= this.f1426e) {
            return false;
        }
        this.f1429h = x;
        this.f1430i = y;
        return true;
    }
}
