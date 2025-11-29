package razerdp.basepopup;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import razerdp.util.log.PopupLog;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: razerdp.basepopup.p */
/* loaded from: classes.dex */
public final class WindowManagerC21671p implements WindowManager {

    /* renamed from: a */
    private static final String f67306a = "WindowManagerProxy";

    /* renamed from: e */
    private static int f67307e;

    /* renamed from: b */
    private WindowManager f67308b;

    /* renamed from: c */
    private WeakReference<PopupDecorViewProxy> f67309c;

    /* renamed from: d */
    private WeakReference<BasePopupHelper> f67310d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WindowManagerC21671p(WindowManager windowManager) {
        this.f67308b = windowManager;
    }

    @Override // android.view.WindowManager
    public Display getDefaultDisplay() {
        WindowManager windowManager = this.f67308b;
        if (windowManager == null) {
            return null;
        }
        return windowManager.getDefaultDisplay();
    }

    @Override // android.view.WindowManager
    public void removeViewImmediate(View view) {
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.removeViewImmediate  >>>  ");
        sb.append(view == null ? null : view.getClass().getSimpleName());
        objArr[0] = sb.toString();
        PopupLog.m444a(f67306a, objArr);
        if (this.f67308b != null && view != null) {
            m555a(view.getContext());
            if (!m554a(view) || m547c() == null) {
                this.f67308b.removeViewImmediate(view);
                return;
            }
            PopupDecorViewProxy c = m547c();
            if (Build.VERSION.SDK_INT < 19 || c.isAttachedToWindow()) {
                this.f67308b.removeViewImmediate(c);
                this.f67309c.clear();
                this.f67309c = null;
            }
        }
    }

    @Override // android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.addView  >>>  ");
        sb.append(view == null ? null : view.getClass().getSimpleName());
        objArr[0] = sb.toString();
        PopupLog.m444a(f67306a, objArr);
        if (this.f67308b != null && view != null) {
            m555a(view.getContext());
            if (m554a(view)) {
                BasePopupHelper d = m546d();
                m552a(layoutParams, d);
                PopupDecorViewProxy a = PopupDecorViewProxy.m711a(view.getContext(), this, d);
                a.m708a(view, (WindowManager.LayoutParams) layoutParams);
                this.f67309c = new WeakReference<>(a);
                this.f67308b.addView(a, m550a(a, layoutParams));
                return;
            }
            this.f67308b.addView(view, layoutParams);
        }
    }

    /* renamed from: a */
    private void m552a(ViewGroup.LayoutParams layoutParams, BasePopupHelper basePopupHelper) {
        if ((layoutParams instanceof WindowManager.LayoutParams) && basePopupHelper != null) {
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            if (Build.VERSION.SDK_INT >= 28) {
                layoutParams2.layoutInDisplayCutoutMode = 0;
            }
            if (basePopupHelper.m738u()) {
                PopupLog.m444a(f67306a, "applyHelper  >>>  不拦截事件");
                layoutParams2.flags |= 32;
                layoutParams2.flags |= 262144;
                if (!basePopupHelper.m830B()) {
                    layoutParams2.flags |= 512;
                }
            }
            if (basePopupHelper.m829C()) {
                PopupLog.m444a(f67306a, "applyHelper  >>>  全屏");
                layoutParams2.flags |= 256;
                if (Build.VERSION.SDK_INT >= 28) {
                    layoutParams2.layoutInDisplayCutoutMode = 1;
                }
                if (!basePopupHelper.m738u()) {
                    layoutParams2.flags |= 512;
                }
            }
        }
    }

    /* renamed from: a */
    private ViewGroup.LayoutParams m550a(PopupDecorViewProxy popupDecorViewProxy, ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof WindowManager.LayoutParams) {
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            BasePopupHelper d = m546d();
            if (d != null) {
                if (d.m819M() > 1) {
                    layoutParams2.type = 1002;
                }
                if (!d.m738u()) {
                    layoutParams2.y = 0;
                    layoutParams2.x = 0;
                } else {
                    popupDecorViewProxy.m706a(layoutParams2);
                }
            }
            m552a(layoutParams2, d);
        }
        return layoutParams;
    }

    @Override // android.view.ViewManager
    public void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.updateViewLayout  >>>  ");
        sb.append(view == null ? null : view.getClass().getSimpleName());
        objArr[0] = sb.toString();
        PopupLog.m444a(f67306a, objArr);
        if (this.f67308b != null && view != null) {
            m555a(view.getContext());
            if ((!m554a(view) || m547c() == null) && view != m547c()) {
                this.f67308b.updateViewLayout(view, layoutParams);
                return;
            }
            PopupDecorViewProxy c = m547c();
            this.f67308b.updateViewLayout(c, m550a(c, layoutParams));
        }
    }

    /* renamed from: a */
    public void m553a(View view, ViewGroup.LayoutParams layoutParams) {
        this.f67308b.updateViewLayout(view, layoutParams);
    }

    /* renamed from: a */
    public void m549a(boolean z) {
        if (this.f67308b != null && m547c() != null) {
            PopupDecorViewProxy c = m547c();
            ViewGroup.LayoutParams layoutParams = c.getLayoutParams();
            if (layoutParams instanceof WindowManager.LayoutParams) {
                if (z) {
                    ((WindowManager.LayoutParams) layoutParams).flags &= -9;
                } else {
                    ((WindowManager.LayoutParams) layoutParams).flags |= 8;
                }
            }
            this.f67308b.updateViewLayout(c, layoutParams);
        }
    }

    /* renamed from: a */
    public void m556a() {
        if (this.f67308b != null && m547c() != null) {
            m547c().m697c();
        }
    }

    @Override // android.view.ViewManager
    public void removeView(View view) {
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.removeView  >>>  ");
        sb.append(view == null ? null : view.getClass().getSimpleName());
        objArr[0] = sb.toString();
        PopupLog.m444a(f67306a, objArr);
        if (this.f67308b != null && view != null) {
            m555a(view.getContext());
            if (!m554a(view) || m547c() == null) {
                this.f67308b.removeView(view);
                return;
            }
            this.f67308b.removeView(m547c());
            this.f67309c.clear();
            this.f67309c = null;
        }
    }

    /* renamed from: b */
    public void m548b() {
        try {
            removeViewImmediate(this.f67309c.get());
            this.f67309c.clear();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private boolean m554a(View view) {
        if (view == null) {
            return false;
        }
        String simpleName = view.getClass().getSimpleName();
        return TextUtils.equals(simpleName, "PopupDecorView") || TextUtils.equals(simpleName, "PopupViewContainer");
    }

    /* renamed from: c */
    private PopupDecorViewProxy m547c() {
        WeakReference<PopupDecorViewProxy> weakReference = this.f67309c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: d */
    private BasePopupHelper m546d() {
        WeakReference<BasePopupHelper> weakReference = this.f67310d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m551a(BasePopupHelper basePopupHelper) {
        this.f67310d = new WeakReference<>(basePopupHelper);
    }

    /* renamed from: a */
    private void m555a(Context context) {
        if (f67307e == 0 && context != null) {
            int i = 0;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i = context.getResources().getDimensionPixelSize(identifier);
            }
            f67307e = i;
        }
    }
}
