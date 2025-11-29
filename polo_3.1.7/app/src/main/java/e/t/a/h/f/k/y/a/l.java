package e.t.a.h.f.k.y.a;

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
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import java.util.HashMap;
import java.util.LinkedList;

/* compiled from: WindowManagerProxy.java */
/* loaded from: classes2.dex */
public final class l implements WindowManager, f {

    /* renamed from: f  reason: collision with root package name */
    public static final c f13781f;

    /* renamed from: b  reason: collision with root package name */
    public WindowManager f13782b;

    /* renamed from: c  reason: collision with root package name */
    public h f13783c;

    /* renamed from: d  reason: collision with root package name */
    public BasePopupHelper f13784d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f13785e;

    /* compiled from: WindowManagerProxy.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final HashMap<String, LinkedList<l>> f13786a = new HashMap<>();

        /* compiled from: WindowManagerProxy.java */
        /* loaded from: classes2.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            public static b f13787a = new b();
        }

        public static b a() {
            return a.f13787a;
        }

        @Nullable
        public l b(l lVar) {
            LinkedList<l> linkedList;
            int indexOf;
            if (lVar == null) {
                return null;
            }
            String a2 = a(lVar);
            if (!TextUtils.isEmpty(a2) && (linkedList = f13786a.get(a2)) != null && linkedList.indexOf(lVar) - 1 >= 0 && indexOf < linkedList.size()) {
                return linkedList.get(indexOf);
            }
            return null;
        }

        public void c(l lVar) {
            if (lVar != null && !lVar.f13785e) {
                String a2 = a(lVar);
                if (!TextUtils.isEmpty(a2)) {
                    LinkedList<l> linkedList = f13786a.get(a2);
                    if (linkedList == null) {
                        linkedList = new LinkedList<>();
                        f13786a.put(a2, linkedList);
                    }
                    linkedList.addLast(lVar);
                    lVar.f13785e = true;
                    PopupLog.a("WindowManagerProxy", linkedList);
                }
            }
        }

        public void d(l lVar) {
            if (lVar != null && lVar.f13785e) {
                String a2 = a(lVar);
                if (!TextUtils.isEmpty(a2)) {
                    LinkedList<l> linkedList = f13786a.get(a2);
                    if (linkedList != null) {
                        linkedList.remove(lVar);
                    }
                    lVar.f13785e = false;
                    PopupLog.a("WindowManagerProxy", linkedList);
                }
            }
        }

        public b() {
        }

        public String a(l lVar) {
            BasePopupHelper basePopupHelper;
            BasePopupWindow basePopupWindow;
            if (lVar == null || (basePopupHelper = lVar.f13784d) == null || (basePopupWindow = basePopupHelper.f5443b) == null) {
                return null;
            }
            return String.valueOf(basePopupWindow.b());
        }

        public void a(String str) {
            LinkedList<l> linkedList = f13786a.get(str);
            if (linkedList != null) {
                linkedList.clear();
            }
            f13786a.remove(str);
            PopupLog.a("WindowManagerProxy", linkedList, f13786a);
        }
    }

    /* compiled from: WindowManagerProxy.java */
    /* loaded from: classes2.dex */
    public interface c {

        /* compiled from: WindowManagerProxy.java */
        /* loaded from: classes2.dex */
        public static class a implements c {
            @Override // e.t.a.h.f.k.y.a.l.c
            public void a(ViewGroup.LayoutParams layoutParams, BasePopupHelper basePopupHelper) {
                int g2;
                Activity b2;
                if ((layoutParams instanceof WindowManager.LayoutParams) && basePopupHelper != null) {
                    WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                    if (Build.VERSION.SDK_INT >= 28 && (b2 = basePopupHelper.f5443b.b()) != null) {
                        layoutParams2.layoutInDisplayCutoutMode = b2.getWindow().getAttributes().layoutInDisplayCutoutMode;
                    }
                    int fitInsetsTypes = layoutParams2.getFitInsetsTypes();
                    if (basePopupHelper.G()) {
                        PopupLog.c("WindowManagerProxy", "applyHelper  >>>  覆盖状态栏");
                        if (Build.VERSION.SDK_INT >= 28 && ((g2 = basePopupHelper.g()) == 48 || g2 == 80)) {
                            layoutParams2.layoutInDisplayCutoutMode = 1;
                        }
                    }
                    layoutParams2.setFitInsetsTypes((WindowInsets.Type.statusBars() ^ (-1)) & fitInsetsTypes & (WindowInsets.Type.navigationBars() ^ (-1)));
                }
            }
        }

        /* compiled from: WindowManagerProxy.java */
        /* loaded from: classes2.dex */
        public static class b implements c {
            @Override // e.t.a.h.f.k.y.a.l.c
            public void a(ViewGroup.LayoutParams layoutParams, BasePopupHelper basePopupHelper) {
                int g2;
                Activity b2;
                if ((layoutParams instanceof WindowManager.LayoutParams) && basePopupHelper != null) {
                    WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                    if (Build.VERSION.SDK_INT >= 28 && (b2 = basePopupHelper.f5443b.b()) != null) {
                        layoutParams2.layoutInDisplayCutoutMode = b2.getWindow().getAttributes().layoutInDisplayCutoutMode;
                    }
                    if (basePopupHelper.G()) {
                        PopupLog.c("WindowManagerProxy", "applyHelper  >>>  覆盖状态栏");
                        if (Build.VERSION.SDK_INT >= 28 && ((g2 = basePopupHelper.g()) == 48 || g2 == 80)) {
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

        void a(ViewGroup.LayoutParams layoutParams, BasePopupHelper basePopupHelper);
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f13781f = new c.a();
        } else {
            f13781f = new c.b();
        }
    }

    public l(WindowManager windowManager, BasePopupHelper basePopupHelper) {
        this.f13782b = windowManager;
        this.f13784d = basePopupHelper;
    }

    public final ViewGroup.LayoutParams a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof WindowManager.LayoutParams) {
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            BasePopupHelper basePopupHelper = this.f13784d;
            if (basePopupHelper != null) {
                if (basePopupHelper.s() > 1) {
                    layoutParams2.type = 1002;
                }
                layoutParams2.y = 0;
                layoutParams2.x = 0;
                layoutParams2.width = -1;
                layoutParams2.height = -1;
            }
            f13781f.a(layoutParams2, this.f13784d);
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
        PopupLog.c("WindowManagerProxy", objArr);
        b.a().c(this);
        if (this.f13782b != null && view != null) {
            if (a(view)) {
                f13781f.a(layoutParams, this.f13784d);
                this.f13783c = new h(view.getContext(), this.f13784d);
                this.f13783c.a(view, (WindowManager.LayoutParams) layoutParams);
                WindowManager windowManager = this.f13782b;
                h hVar = this.f13783c;
                a(layoutParams);
                windowManager.addView(hVar, layoutParams);
                return;
            }
            this.f13782b.addView(view, layoutParams);
        }
    }

    public void b(boolean z) {
        h hVar;
        if (this.f13782b != null && (hVar = this.f13783c) != null) {
            ViewGroup.LayoutParams layoutParams = hVar.getLayoutParams();
            if (layoutParams instanceof WindowManager.LayoutParams) {
                if (z) {
                    ((WindowManager.LayoutParams) layoutParams).flags &= -131081;
                } else {
                    ((WindowManager.LayoutParams) layoutParams).flags |= 8;
                }
            }
            this.f13782b.updateViewLayout(hVar, layoutParams);
        }
    }

    @Override // android.view.WindowManager
    public Display getDefaultDisplay() {
        WindowManager windowManager = this.f13782b;
        if (windowManager == null) {
            return null;
        }
        return windowManager.getDefaultDisplay();
    }

    @Override // android.view.ViewManager
    public void removeView(View view) {
        h hVar;
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.removeView  >>>  ");
        sb.append(view == null ? null : view.getClass().getSimpleName());
        objArr[0] = sb.toString();
        PopupLog.c("WindowManagerProxy", objArr);
        b.a().d(this);
        if (this.f13782b != null && view != null) {
            if (!a(view) || (hVar = this.f13783c) == null) {
                this.f13782b.removeView(view);
                return;
            }
            this.f13782b.removeView(hVar);
            this.f13783c = null;
        }
    }

    @Override // android.view.WindowManager
    public void removeViewImmediate(View view) {
        h hVar;
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.removeViewImmediate  >>>  ");
        sb.append(view == null ? null : view.getClass().getSimpleName());
        objArr[0] = sb.toString();
        PopupLog.c("WindowManagerProxy", objArr);
        b.a().d(this);
        if (this.f13782b != null && view != null) {
            if (!a(view) || (hVar = this.f13783c) == null) {
                this.f13782b.removeViewImmediate(view);
            } else if (Build.VERSION.SDK_INT < 19 || hVar.isAttachedToWindow()) {
                this.f13782b.removeViewImmediate(hVar);
                this.f13783c.a(true);
                this.f13783c = null;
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
        PopupLog.c("WindowManagerProxy", objArr);
        if (this.f13782b != null && view != null) {
            if ((!a(view) || this.f13783c == null) && view != this.f13783c) {
                this.f13782b.updateViewLayout(view, layoutParams);
                return;
            }
            WindowManager windowManager = this.f13782b;
            h hVar = this.f13783c;
            a(layoutParams);
            windowManager.updateViewLayout(hVar, layoutParams);
        }
    }

    public void b() {
        h hVar;
        if (this.f13782b != null && (hVar = this.f13783c) != null) {
            hVar.a();
        }
    }

    public final boolean a(View view) {
        return e.t.a.h.f.k.y.c.b.b(view) || e.t.a.h.f.k.y.c.b.c(view);
    }

    public void a(boolean z) {
        try {
            if (this.f13783c != null) {
                removeViewImmediate(this.f13783c);
            }
        } catch (Exception unused) {
        }
        if (z) {
            b.a().a(b.a().a(this));
            this.f13782b = null;
            this.f13783c = null;
            this.f13784d = null;
        }
    }

    @Nullable
    public l a() {
        return b.a().b(this);
    }

    public void a(MotionEvent motionEvent) {
        h hVar = this.f13783c;
        if (hVar != null) {
            hVar.dispatchTouchEvent(motionEvent);
        }
    }
}
