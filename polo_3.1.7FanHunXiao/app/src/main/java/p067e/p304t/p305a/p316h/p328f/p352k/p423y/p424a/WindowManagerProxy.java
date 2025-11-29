package p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a;

import android.app.Activity;
import android.os.Build;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupHelper;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.p018ui.view.widget.pop.util.log.PopupLog;
import java.util.HashMap;
import java.util.LinkedList;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.PopupUiUtils;

/* renamed from: e.t.a.h.f.k.y.a.l */
/* loaded from: classes2.dex */
public final class WindowManagerProxy implements WindowManager, ClearMemoryObject {

    /* renamed from: f */
    public static final AbstractC5947c f19971f;

    /* renamed from: b */
    public WindowManager f19972b;

    /* renamed from: c */
    public PopupDecorViewProxy f19973c;

    /* renamed from: d */
    public BasePopupHelper f19974d;

    /* renamed from: e */
    public boolean f19975e;

    /* compiled from: WindowManagerProxy.java */
    /* renamed from: e.t.a.h.f.k.y.a.l$b */
    /* loaded from: classes2.dex */
    public static class C5945b {

        /* renamed from: a */
        public static final HashMap<String, LinkedList<WindowManagerProxy>> f19976a = new HashMap<>();

        /* compiled from: WindowManagerProxy.java */
        /* renamed from: e.t.a.h.f.k.y.a.l$b$a */
        /* loaded from: classes2.dex */
        public static class C5946a {

            /* renamed from: a */
            public static C5945b f19977a = new C5945b();
        }

        /* renamed from: a */
        public static C5945b m1730a() {
            return C5946a.f19977a;
        }

        @Nullable
        /* renamed from: b */
        public WindowManagerProxy m1727b(WindowManagerProxy lVar) {
            LinkedList<WindowManagerProxy> linkedList;
            int indexOf;
            if (lVar == null) {
                return null;
            }
            String a = m1729a(lVar);
            if (!TextUtils.isEmpty(a) && (linkedList = f19976a.get(a)) != null && linkedList.indexOf(lVar) - 1 >= 0 && indexOf < linkedList.size()) {
                return linkedList.get(indexOf);
            }
            return null;
        }

        /* renamed from: c */
        public void m1726c(WindowManagerProxy lVar) {
            if (lVar != null && !lVar.f19975e) {
                String a = m1729a(lVar);
                if (!TextUtils.isEmpty(a)) {
                    LinkedList<WindowManagerProxy> linkedList = f19976a.get(a);
                    if (linkedList == null) {
                        linkedList = new LinkedList<>();
                        f19976a.put(a, linkedList);
                    }
                    linkedList.addLast(lVar);
                    lVar.f19975e = true;
                    PopupLog.m13483a("WindowManagerProxy", linkedList);
                }
            }
        }

        /* renamed from: d */
        public void m1725d(WindowManagerProxy lVar) {
            if (lVar != null && lVar.f19975e) {
                String a = m1729a(lVar);
                if (!TextUtils.isEmpty(a)) {
                    LinkedList<WindowManagerProxy> linkedList = f19976a.get(a);
                    if (linkedList != null) {
                        linkedList.remove(lVar);
                    }
                    lVar.f19975e = false;
                    PopupLog.m13483a("WindowManagerProxy", linkedList);
                }
            }
        }

        public C5945b() {
        }

        /* renamed from: a */
        public String m1729a(WindowManagerProxy lVar) {
            BasePopupHelper basePopupHelper;
            BasePopupWindow basePopupWindow;
            if (lVar == null || (basePopupHelper = lVar.f19974d) == null || (basePopupWindow = basePopupHelper.f9068b) == null) {
                return null;
            }
            return String.valueOf(basePopupWindow.m13574b());
        }

        /* renamed from: a */
        public void m1728a(String str) {
            LinkedList<WindowManagerProxy> linkedList = f19976a.get(str);
            if (linkedList != null) {
                linkedList.clear();
            }
            f19976a.remove(str);
            PopupLog.m13483a("WindowManagerProxy", linkedList, f19976a);
        }
    }

    /* compiled from: WindowManagerProxy.java */
    /* renamed from: e.t.a.h.f.k.y.a.l$c */
    /* loaded from: classes2.dex */
    public interface AbstractC5947c {

        /* compiled from: WindowManagerProxy.java */
        /* renamed from: e.t.a.h.f.k.y.a.l$c$a */
        /* loaded from: classes2.dex */
        public static class C5948a implements AbstractC5947c {
            @Override // p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.WindowManagerProxy.AbstractC5947c
            /* renamed from: a */
            public void mo1723a(ViewGroup.LayoutParams layoutParams, BasePopupHelper basePopupHelper) {
                int g;
                Activity b;
                if ((layoutParams instanceof WindowManager.LayoutParams) && basePopupHelper != null) {
                    WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                    if (Build.VERSION.SDK_INT >= 28 && (b = basePopupHelper.f9068b.m13574b()) != null) {
                        layoutParams2.layoutInDisplayCutoutMode = b.getWindow().getAttributes().layoutInDisplayCutoutMode;
                    }
                    int fitInsetsTypes = layoutParams2.getFitInsetsTypes();
                    if (basePopupHelper.m13681G()) {
                        PopupLog.m13476c("WindowManagerProxy", "applyHelper  >>>  覆盖状态栏");
                        if (Build.VERSION.SDK_INT >= 28 && ((g = basePopupHelper.m13621g()) == 48 || g == 80)) {
                            layoutParams2.layoutInDisplayCutoutMode = 1;
                        }
                    }
                    layoutParams2.setFitInsetsTypes((WindowInsets.Type.statusBars() ^ (-1)) & fitInsetsTypes & (WindowInsets.Type.navigationBars() ^ (-1)));
                }
            }
        }

        /* compiled from: WindowManagerProxy.java */
        /* renamed from: e.t.a.h.f.k.y.a.l$c$b */
        /* loaded from: classes2.dex */
        public static class C5949b implements AbstractC5947c {
            @Override // p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.WindowManagerProxy.AbstractC5947c
            /* renamed from: a */
            public void mo1723a(ViewGroup.LayoutParams layoutParams, BasePopupHelper basePopupHelper) {
                int g;
                Activity b;
                if ((layoutParams instanceof WindowManager.LayoutParams) && basePopupHelper != null) {
                    WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                    if (Build.VERSION.SDK_INT >= 28 && (b = basePopupHelper.f9068b.m13574b()) != null) {
                        layoutParams2.layoutInDisplayCutoutMode = b.getWindow().getAttributes().layoutInDisplayCutoutMode;
                    }
                    if (basePopupHelper.m13681G()) {
                        PopupLog.m13476c("WindowManagerProxy", "applyHelper  >>>  覆盖状态栏");
                        if (Build.VERSION.SDK_INT >= 28 && ((g = basePopupHelper.m13621g()) == 48 || g == 80)) {
                            layoutParams2.layoutInDisplayCutoutMode = 1;
                        }
                    }
                    layoutParams2.flags |= 256;
                    layoutParams2.flags |= 512;
                    if (Build.VERSION.SDK_INT >= 18) {
                        layoutParams2.flags |= 33554432;
                    }
                }
            }
        }

        /* renamed from: a */
        void mo1723a(ViewGroup.LayoutParams layoutParams, BasePopupHelper basePopupHelper);
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f19971f = new AbstractC5947c.C5948a();
        } else {
            f19971f = new AbstractC5947c.C5949b();
        }
    }

    public WindowManagerProxy(WindowManager windowManager, BasePopupHelper basePopupHelper) {
        this.f19972b = windowManager;
        this.f19974d = basePopupHelper;
    }

    /* renamed from: a */
    public final ViewGroup.LayoutParams m1734a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof WindowManager.LayoutParams) {
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            BasePopupHelper basePopupHelper = this.f19974d;
            if (basePopupHelper != null) {
                if (basePopupHelper.m13609s() > 1) {
                    layoutParams2.type = 1002;
                }
                layoutParams2.y = 0;
                layoutParams2.x = 0;
                layoutParams2.width = -1;
                layoutParams2.height = -1;
            }
            f19971f.mo1723a(layoutParams2, this.f19974d);
        }
        return layoutParams;
    }

    @Override // android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.addView  >>>  ");
        sb.append(view == null ? null : view.getClass().getName());
        objArr[0] = sb.toString();
        PopupLog.m13476c("WindowManagerProxy", objArr);
        C5945b.m1730a().m1726c(this);
        if (this.f19972b != null && view != null) {
            if (m1735a(view)) {
                f19971f.mo1723a(layoutParams, this.f19974d);
                this.f19973c = new PopupDecorViewProxy(view.getContext(), this.f19974d);
                this.f19973c.m1803a(view, (WindowManager.LayoutParams) layoutParams);
                WindowManager windowManager = this.f19972b;
                PopupDecorViewProxy hVar = this.f19973c;
                m1734a(layoutParams);
                windowManager.addView(hVar, layoutParams);
                return;
            }
            this.f19972b.addView(view, layoutParams);
        }
    }

    /* renamed from: b */
    public void m1731b(boolean z) {
        PopupDecorViewProxy hVar;
        if (this.f19972b != null && (hVar = this.f19973c) != null) {
            ViewGroup.LayoutParams layoutParams = hVar.getLayoutParams();
            if (layoutParams instanceof WindowManager.LayoutParams) {
                if (z) {
                    ((WindowManager.LayoutParams) layoutParams).flags &= -131081;
                } else {
                    ((WindowManager.LayoutParams) layoutParams).flags |= 8;
                }
            }
            this.f19972b.updateViewLayout(hVar, layoutParams);
        }
    }

    @Override // android.view.WindowManager
    public Display getDefaultDisplay() {
        WindowManager windowManager = this.f19972b;
        if (windowManager == null) {
            return null;
        }
        return windowManager.getDefaultDisplay();
    }

    @Override // android.view.ViewManager
    public void removeView(View view) {
        PopupDecorViewProxy hVar;
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.removeView  >>>  ");
        sb.append(view == null ? null : view.getClass().getSimpleName());
        objArr[0] = sb.toString();
        PopupLog.m13476c("WindowManagerProxy", objArr);
        C5945b.m1730a().m1725d(this);
        if (this.f19972b != null && view != null) {
            if (!m1735a(view) || (hVar = this.f19973c) == null) {
                this.f19972b.removeView(view);
                return;
            }
            this.f19972b.removeView(hVar);
            this.f19973c = null;
        }
    }

    @Override // android.view.WindowManager
    public void removeViewImmediate(View view) {
        PopupDecorViewProxy hVar;
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.removeViewImmediate  >>>  ");
        sb.append(view == null ? null : view.getClass().getSimpleName());
        objArr[0] = sb.toString();
        PopupLog.m13476c("WindowManagerProxy", objArr);
        C5945b.m1730a().m1725d(this);
        if (this.f19972b != null && view != null) {
            if (!m1735a(view) || (hVar = this.f19973c) == null) {
                this.f19972b.removeViewImmediate(view);
            } else if (Build.VERSION.SDK_INT < 19 || hVar.isAttachedToWindow()) {
                this.f19972b.removeViewImmediate(hVar);
                this.f19973c.m1800a(true);
                this.f19973c = null;
            }
        }
    }

    @Override // android.view.ViewManager
    public void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.updateViewLayout  >>>  ");
        sb.append(view == null ? null : view.getClass().getName());
        objArr[0] = sb.toString();
        PopupLog.m13476c("WindowManagerProxy", objArr);
        if (this.f19972b != null && view != null) {
            if ((!m1735a(view) || this.f19973c == null) && view != this.f19973c) {
                this.f19972b.updateViewLayout(view, layoutParams);
                return;
            }
            WindowManager windowManager = this.f19972b;
            PopupDecorViewProxy hVar = this.f19973c;
            m1734a(layoutParams);
            windowManager.updateViewLayout(hVar, layoutParams);
        }
    }

    /* renamed from: b */
    public void m1732b() {
        PopupDecorViewProxy hVar;
        if (this.f19972b != null && (hVar = this.f19973c) != null) {
            hVar.m1807a();
        }
    }

    /* renamed from: a */
    public final boolean m1735a(View view) {
        return PopupUiUtils.m1682b(view) || PopupUiUtils.m1679c(view);
    }

    /* renamed from: a */
    public void m1733a(boolean z) {
        try {
            if (this.f19973c != null) {
                removeViewImmediate(this.f19973c);
            }
        } catch (Exception unused) {
        }
        if (z) {
            C5945b.m1730a().m1728a(C5945b.m1730a().m1729a(this));
            this.f19972b = null;
            this.f19973c = null;
            this.f19974d = null;
        }
    }

    @Nullable
    /* renamed from: a */
    public WindowManagerProxy m1737a() {
        return C5945b.m1730a().m1727b(this);
    }

    /* renamed from: a */
    public void m1736a(MotionEvent motionEvent) {
        PopupDecorViewProxy hVar = this.f19973c;
        if (hVar != null) {
            hVar.dispatchTouchEvent(motionEvent);
        }
    }
}
