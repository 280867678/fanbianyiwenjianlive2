package com.slzhibo.library.p018ui.view.widget.pop.basepopup;

import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.OnLifecycleEvent;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p001v4.app.Fragment;
import android.util.AndroidRuntimeException;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.PopupWindow;
import com.slzhibo.library.p018ui.view.widget.pop.util.log.PopupLog;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.PopupWindowProxy;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.WindowManagerProxy;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p425b.PopupBlurOption;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.C5951a;

/* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow */
/* loaded from: classes.dex */
public abstract class BasePopupWindow implements PopupWindow.OnDismissListener, LifecycleObserver {

    /* renamed from: k */
    public static int f9114k = Color.parseColor("#8f000000");

    /* renamed from: b */
    public View f9115b;

    /* renamed from: c */
    public boolean f9116c;

    /* renamed from: d */
    public BasePopupHelper f9117d;

    /* renamed from: e */
    public Activity f9118e;

    /* renamed from: f */
    public Object f9119f;

    /* renamed from: g */
    public boolean f9120g;

    /* renamed from: h */
    public PopupWindowProxy f9121h;

    /* renamed from: i */
    public View f9122i;

    /* renamed from: j */
    public View f9123j;

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow$CalledFromWrongThreadException */
    /* loaded from: classes2.dex */
    public static final class CalledFromWrongThreadException extends AndroidRuntimeException {
        public CalledFromWrongThreadException(String str) {
            super(str);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow$GravityMode */
    /* loaded from: classes2.dex */
    public enum GravityMode {
        RELATIVE_TO_ANCHOR,
        ALIGN_TO_ANCHOR_SIDE
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow$a */
    /* loaded from: classes2.dex */
    public class View$OnAttachStateChangeListenerC2946a implements View.OnAttachStateChangeListener {
        public View$OnAttachStateChangeListenerC2946a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            BasePopupWindow.this.onDestroy();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow$b */
    /* loaded from: classes2.dex */
    public class View$OnAttachStateChangeListenerC2947b implements View.OnAttachStateChangeListener {

        /* renamed from: b */
        public final /* synthetic */ View f9125b;

        /* renamed from: c */
        public final /* synthetic */ boolean f9126c;

        /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow$b$a */
        /* loaded from: classes2.dex */
        public class RunnableC2948a implements Runnable {
            public RunnableC2948a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                View$OnAttachStateChangeListenerC2947b bVar = View$OnAttachStateChangeListenerC2947b.this;
                BasePopupWindow.this.mo13569b(bVar.f9125b, bVar.f9126c);
            }
        }

        public View$OnAttachStateChangeListenerC2947b(View view, boolean z) {
            this.f9125b = view;
            this.f9126c = z;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            BasePopupWindow.this.f9120g = false;
            view.removeOnAttachStateChangeListener(this);
            view.post(new RunnableC2948a());
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow$c */
    /* loaded from: classes2.dex */
    public interface AbstractC2949c {
        /* renamed from: a */
        boolean m13526a(KeyEvent keyEvent);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow$d */
    /* loaded from: classes2.dex */
    public interface AbstractC2950d {
        /* renamed from: a */
        boolean m13525a(View view, View view2, boolean z);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow$e */
    /* loaded from: classes2.dex */
    public interface AbstractC2951e {
        /* renamed from: a */
        void m13524a(PopupBlurOption cVar);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow$f */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC2952f implements PopupWindow.OnDismissListener {
        /* renamed from: a */
        public boolean m13523a() {
            return true;
        }

        /* renamed from: b */
        public void m13522b() {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow$g */
    /* loaded from: classes2.dex */
    public interface AbstractC2953g {
        /* renamed from: a */
        void m13521a();
    }

    public BasePopupWindow(Context context) {
        this(context, 0, 0);
    }

    /* renamed from: a */
    public BasePopupWindow m13592a(LifecycleOwner lifecycleOwner) {
        if (m13574b() instanceof LifecycleOwner) {
            ((LifecycleOwner) m13574b()).getLifecycle().removeObserver(this);
        }
        lifecycleOwner.getLifecycle().addObserver(this);
        return this;
    }

    /* renamed from: a */
    public void m13591a(@NonNull Rect rect, @NonNull Rect rect2) {
    }

    /* renamed from: a */
    public void m13585a(View view, boolean z) {
    }

    /* renamed from: a */
    public void mo13578a(Object obj, int i, int i2) {
    }

    /* renamed from: a */
    public boolean m13589a(KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: b */
    public Animation m13572b(int i, int i2) {
        return mo13472k();
    }

    /* renamed from: b */
    public boolean m13571b(MotionEvent motionEvent) {
        return false;
    }

    /* renamed from: c */
    public Animator m13564c(int i, int i2) {
        return mo13471l();
    }

    /* renamed from: c */
    public void mo13474c(@NonNull View view) {
    }

    /* renamed from: c */
    public boolean m13563c(MotionEvent motionEvent) {
        return false;
    }

    /* renamed from: d */
    public Animation m13559d(int i, int i2) {
        return mo13470m();
    }

    /* renamed from: e */
    public Animator m13554e(int i, int i2) {
        return mo13469n();
    }

    /* renamed from: f */
    public BasePopupWindow m13551f(int i) {
        this.f9117d.f9095y = i;
        return this;
    }

    /* renamed from: g */
    public BasePopupWindow m13548g(int i) {
        this.f9117d.f9096z = i;
        return this;
    }

    /* renamed from: g */
    public boolean m13549g() {
        return true;
    }

    /* renamed from: h */
    public BasePopupWindow m13544h(boolean z) {
        this.f9117d.m13633c(z);
        return this;
    }

    /* renamed from: h */
    public boolean m13546h() {
        return true;
    }

    /* renamed from: i */
    public View m13543i() {
        return null;
    }

    /* renamed from: i */
    public BasePopupWindow m13541i(boolean z) {
        this.f9117d.m13629d(z);
        return this;
    }

    /* renamed from: j */
    public abstract View mo13473j();

    /* renamed from: j */
    public BasePopupWindow m13539j(boolean z) {
        this.f9117d.m13666a(128, z);
        return this;
    }

    /* renamed from: k */
    public Animation mo13472k() {
        return null;
    }

    @Deprecated
    /* renamed from: k */
    public BasePopupWindow m13537k(boolean z) {
        return m13541i(z);
    }

    /* renamed from: l */
    public Animator mo13471l() {
        return null;
    }

    /* renamed from: l */
    public BasePopupWindow m13536l(int i) {
        this.f9117d.f9093w = i;
        return this;
    }

    /* renamed from: m */
    public Animation mo13470m() {
        return null;
    }

    /* renamed from: m */
    public BasePopupWindow m13535m(int i) {
        this.f9117d.f9094x = i;
        return this;
    }

    /* renamed from: n */
    public Animator mo13469n() {
        return null;
    }

    /* renamed from: n */
    public BasePopupWindow m13534n(int i) {
        this.f9117d.m13646b(i);
        return this;
    }

    /* renamed from: o */
    public BasePopupWindow m13532o(int i) {
        this.f9117d.m13638c(i);
        return this;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.f9116c = true;
        m13577a("onDestroy");
        this.f9117d.m13647b();
        PopupWindowProxy jVar = this.f9121h;
        if (jVar != null) {
            jVar.m1779a(true);
        }
        BasePopupHelper basePopupHelper = this.f9117d;
        if (basePopupHelper != null) {
            basePopupHelper.m13648a(true);
        }
        this.f9119f = null;
        this.f9115b = null;
        this.f9121h = null;
        this.f9123j = null;
        this.f9122i = null;
        this.f9118e = null;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        AbstractC2952f fVar = this.f9117d.f9087q;
        if (fVar != null) {
            fVar.onDismiss();
        }
    }

    /* renamed from: p */
    public BasePopupWindow m13530p(int i) {
        this.f9117d.f9086p = i;
        return this;
    }

    /* renamed from: p */
    public void m13531p() {
    }

    /* renamed from: q */
    public BasePopupWindow m13528q(int i) {
        this.f9117d.f9092v = i;
        return this;
    }

    /* renamed from: r */
    public BasePopupWindow m13527r(int i) {
        this.f9117d.m13627e(i);
        return this;
    }

    public BasePopupWindow(Context context, int i, int i2) {
        this(context, i, i2, 0);
    }

    /* renamed from: b */
    public void mo13569b(View view, boolean z) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new CalledFromWrongThreadException("CalledFromWrongThreadException");
        } else if (!m13556e() && this.f9122i != null) {
            if (this.f9116c) {
                m13579a(new IllegalAccessException("IllegalAccessException"));
                return;
            }
            View c = m13566c();
            if (c == null) {
                m13579a(new NullPointerException());
            } else if (c.getWindowToken() == null) {
                m13579a(new IllegalStateException("IllegalStateException"));
                m13586a(c, view, z);
            } else if (m13546h()) {
                this.f9117d.m13657a(view, z);
                try {
                    if (m13556e()) {
                        m13579a(new IllegalStateException("IllegalStateException"));
                        return;
                    }
                    this.f9117d.m13673O();
                    this.f9121h.showAtLocation(c, 0, 0, 0);
                } catch (Exception e) {
                    e.printStackTrace();
                    m13529q();
                    m13579a(e);
                }
            }
        }
    }

    @Nullable
    /* renamed from: c */
    public final View m13566c() {
        this.f9115b = BasePopupHelper.m13634c(this.f9119f);
        return this.f9115b;
    }

    /* renamed from: d */
    public void m13558d(View view) {
        if (m13587a(view)) {
            if (view != null) {
                this.f9117d.m13622f(true);
            }
            mo13569b(view, false);
        }
    }

    /* renamed from: e */
    public boolean m13556e() {
        PopupWindowProxy jVar = this.f9121h;
        if (jVar == null) {
            return false;
        }
        return jVar.isShowing();
    }

    /* renamed from: f */
    public BasePopupWindow m13550f(boolean z) {
        this.f9117d.m13666a(1, z);
        return this;
    }

    /* renamed from: g */
    public BasePopupWindow m13547g(boolean z) {
        this.f9117d.m13666a(2, z);
        return this;
    }

    /* renamed from: h */
    public BasePopupWindow m13545h(int i) {
        this.f9117d.f9056P = i;
        return this;
    }

    /* renamed from: i */
    public BasePopupWindow m13542i(int i) {
        this.f9117d.f9055O = i;
        return this;
    }

    /* renamed from: j */
    public BasePopupWindow m13540j(int i) {
        this.f9117d.f9058R = i;
        return this;
    }

    /* renamed from: k */
    public BasePopupWindow m13538k(int i) {
        this.f9117d.f9057Q = i;
        return this;
    }

    /* renamed from: o */
    public boolean m13533o() {
        if (!this.f9117d.m13684D()) {
            return !this.f9117d.m13683E();
        }
        m13596a();
        return true;
    }

    /* renamed from: q */
    public void m13529q() {
        try {
            try {
                this.f9121h.m1773d();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.f9117d.m13675M();
        }
    }

    public BasePopupWindow(Fragment fragment) {
        this(fragment, 0, 0);
    }

    /* renamed from: e */
    public BasePopupWindow m13553e(boolean z) {
        this.f9117d.m13666a(16, z);
        return this;
    }

    /* renamed from: f */
    public boolean m13552f() {
        if (!this.f9117d.m13687A()) {
            return false;
        }
        m13596a();
        return true;
    }

    public BasePopupWindow(Fragment fragment, int i, int i2) {
        this(fragment, i, i2, 0);
    }

    /* renamed from: a */
    public final void m13593a(Activity activity) {
        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new View$OnAttachStateChangeListenerC2946a());
    }

    /* renamed from: c */
    public BasePopupWindow m13562c(boolean z) {
        this.f9117d.m13666a(256, z);
        return this;
    }

    /* renamed from: e */
    public BasePopupWindow m13555e(int i) {
        this.f9117d.m13631d(i);
        return this;
    }

    public BasePopupWindow(Dialog dialog, int i, int i2) {
        this(dialog, i, i2, 0);
    }

    /* renamed from: c */
    public BasePopupWindow m13565c(int i) {
        this.f9117d.m13668a(i);
        return this;
    }

    /* renamed from: d */
    public BasePopupWindow m13557d(boolean z) {
        this.f9117d.m13666a(4, z);
        return this;
    }

    public BasePopupWindow(Object obj, int i, int i2, int i3) {
        this.f9119f = obj;
        Activity b = BasePopupHelper.m13641b(obj);
        if (b != null) {
            if (b instanceof LifecycleOwner) {
                m13592a((LifecycleOwner) b);
            } else {
                m13593a(b);
            }
            mo13578a(obj, i, i2);
            this.f9118e = b;
            this.f9117d = new BasePopupHelper(this);
            mo13594a(i, i2);
            return;
        }
        throw new NullPointerException();
    }

    /* renamed from: d */
    public BasePopupWindow m13560d(int i) {
        if (i == 0) {
            return m13590a((Drawable) null);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            return m13590a(m13574b().getDrawable(i));
        }
        return m13590a(m13574b().getResources().getDrawable(i));
    }

    /* renamed from: a */
    public void mo13594a(int i, int i2) {
        this.f9122i = mo13473j();
        this.f9117d.m13635c(this.f9122i);
        this.f9123j = m13543i();
        if (this.f9123j == null) {
            this.f9123j = this.f9122i;
        }
        m13527r(i);
        m13555e(i2);
        this.f9121h = new PopupWindowProxy(new PopupWindowProxy.C5943a(m13574b(), this.f9117d));
        this.f9121h.setContentView(this.f9122i);
        this.f9121h.setOnDismissListener(this);
        m13530p(0);
        View view = this.f9122i;
        if (view != null) {
            mo13474c(view);
        }
    }

    /* renamed from: d */
    public View m13561d() {
        return this.f9123j;
    }

    /* renamed from: a */
    public final boolean m13582a(@Nullable AbstractC2952f fVar) {
        boolean g = m13549g();
        return fVar != null ? g && fVar.m13523a() : g;
    }

    /* renamed from: b */
    public <T extends View> T m13573b(int i) {
        View view = this.f9122i;
        if (view == null || i == 0) {
            return null;
        }
        return (T) view.findViewById(i);
    }

    /* renamed from: a */
    public void m13579a(Exception exc) {
        PopupLog.m13478b("BasePopupWindow", "onShowError: ", exc);
        m13577a(exc.getMessage());
    }

    /* renamed from: b */
    public BasePopupWindow m13568b(AbstractC2952f fVar) {
        this.f9117d.f9087q = fVar;
        return this;
    }

    /* renamed from: b */
    public Activity m13574b() {
        return this.f9118e;
    }

    /* renamed from: a */
    public void m13588a(MotionEvent motionEvent) {
        if (this.f9117d.m13683E()) {
            WindowManagerProxy b = this.f9121h.m1778b();
            if (b == null) {
                View view = this.f9115b;
                if (view != null) {
                    view.getRootView().dispatchTouchEvent(motionEvent);
                } else {
                    this.f9118e.getWindow().getDecorView().getRootView().dispatchTouchEvent(motionEvent);
                }
            } else {
                b.m1736a(motionEvent);
            }
        }
    }

    /* renamed from: b */
    public BasePopupWindow m13567b(boolean z) {
        this.f9117d.m13625e(z);
        return this;
    }

    /* renamed from: b */
    public BasePopupWindow m13570b(View view) {
        this.f9117d.m13643b(view);
        return this;
    }

    /* renamed from: a */
    public final void m13586a(@NonNull View view, @Nullable View view2, boolean z) {
        if (!this.f9120g) {
            this.f9120g = true;
            view.addOnAttachStateChangeListener(new View$OnAttachStateChangeListenerC2947b(view2, z));
        }
    }

    /* renamed from: a */
    public View m13595a(int i) {
        return this.f9117d.m13665a(m13574b(), i);
    }

    /* renamed from: a */
    public BasePopupWindow m13590a(Drawable drawable) {
        this.f9117d.m13662a(drawable);
        return this;
    }

    /* renamed from: a */
    public BasePopupWindow m13575a(boolean z, AbstractC2951e eVar) {
        Activity b = m13574b();
        if (b == null) {
            m13577a("无法配置默认模糊脚本，因为context不是activity");
            return this;
        }
        PopupBlurOption cVar = null;
        if (z) {
            cVar = new PopupBlurOption();
            cVar.m1709a(true);
            cVar.m1711a(-1L);
            cVar.m1707b(-1L);
            if (eVar != null) {
                eVar.m13524a(cVar);
            }
            View c = m13566c();
            if (!(c instanceof ViewGroup) || c.getId() != 16908290) {
                cVar.m1710a(c);
            } else {
                cVar.m1710a(((ViewGroup) b.getWindow().getDecorView()).getChildAt(0));
                cVar.m1709a(true);
            }
        }
        return m13581a(cVar);
    }

    /* renamed from: a */
    public BasePopupWindow m13581a(PopupBlurOption cVar) {
        this.f9117d.m13652a(cVar);
        return this;
    }

    /* renamed from: a */
    public BasePopupWindow m13584a(GravityMode gravityMode, int i) {
        this.f9117d.m13654a(gravityMode, i);
        return this;
    }

    /* renamed from: a */
    public BasePopupWindow m13580a(C5951a.AbstractC5954c cVar) {
        this.f9117d.f9051K = cVar;
        return this;
    }

    /* renamed from: a */
    public BasePopupWindow m13583a(AbstractC2949c cVar) {
        this.f9117d.f9052L = cVar;
        return this;
    }

    /* renamed from: a */
    public void m13596a() {
        m13576a(true);
    }

    /* renamed from: a */
    public void m13576a(boolean z) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new CalledFromWrongThreadException("CalledFromWrongThreadException");
        } else if (m13556e() && this.f9122i != null) {
            this.f9117d.m13640b(z);
        }
    }

    /* renamed from: a */
    public final boolean m13587a(View view) {
        BasePopupHelper basePopupHelper = this.f9117d;
        AbstractC2950d dVar = basePopupHelper.f9088r;
        boolean z = true;
        if (dVar == null) {
            return true;
        }
        View view2 = this.f9122i;
        if (basePopupHelper.f9078h == null && basePopupHelper.f9079i == null) {
            z = false;
        }
        return dVar.m13525a(view2, view, z);
    }

    /* renamed from: a */
    public void m13577a(String str) {
        PopupLog.m13483a("BasePopupWindow", str);
    }
}
