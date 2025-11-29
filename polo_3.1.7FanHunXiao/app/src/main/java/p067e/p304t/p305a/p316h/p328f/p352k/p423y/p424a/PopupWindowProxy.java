package p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupHelper;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.PopupUtils;

/* renamed from: e.t.a.h.f.k.y.a.j */
/* loaded from: classes2.dex */
public class PopupWindowProxy extends PopupWindow implements ClearMemoryObject {

    /* renamed from: b */
    public C5943a f19939b;

    /* renamed from: c */
    public boolean f19940c = true;

    /* renamed from: d */
    public boolean f19941d;

    /* compiled from: PopupWindowProxy.java */
    /* renamed from: e.t.a.h.f.k.y.a.j$a */
    /* loaded from: classes2.dex */
    public static class C5943a extends ContextWrapper implements ClearMemoryObject {

        /* renamed from: b */
        public BasePopupHelper f19942b;

        /* renamed from: c */
        public WindowManagerProxy f19943c;

        public C5943a(Context context, BasePopupHelper basePopupHelper) {
            super(context);
            this.f19942b = basePopupHelper;
        }

        /* renamed from: a */
        public void m1772a(boolean z) {
            WindowManagerProxy lVar = this.f19943c;
            if (lVar != null) {
                lVar.m1733a(z);
            }
            if (z) {
                this.f19942b = null;
                this.f19943c = null;
            }
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Object getSystemService(String str) {
            if (!TextUtils.equals(str, "window")) {
                return super.getSystemService(str);
            }
            WindowManagerProxy lVar = this.f19943c;
            if (lVar != null) {
                return lVar;
            }
            this.f19943c = new WindowManagerProxy((WindowManager) super.getSystemService(str), this.f19942b);
            return this.f19943c;
        }
    }

    public PopupWindowProxy(C5943a aVar) {
        super(aVar);
        this.f19939b = aVar;
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable());
        setInputMethodMode(1);
    }

    /* renamed from: a */
    public final void m1781a() {
        this.f19940c = isFocusable();
        setFocusable(false);
        this.f19941d = true;
    }

    /* renamed from: b */
    public void m1776b(boolean z) {
        WindowManagerProxy lVar;
        C5943a aVar = this.f19939b;
        if (aVar != null && (lVar = aVar.f19943c) != null) {
            lVar.m1731b(z);
        }
    }

    /* renamed from: c */
    public final void m1775c() {
        m1776b(this.f19940c);
        setFocusable(this.f19940c);
        this.f19941d = false;
    }

    /* renamed from: d */
    public void m1773d() {
        try {
            try {
                super.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            m1779a(false);
        }
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        BasePopupHelper basePopupHelper;
        C5943a aVar = this.f19939b;
        if (aVar != null && (basePopupHelper = aVar.f19942b) != null) {
            basePopupHelper.m13640b(true);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View view, int i, int i2, int i3) {
        Activity a;
        if (!isShowing() && (a = PopupUtils.m1674a(view.getContext(), false)) != null) {
            m1774c(a);
            super.showAtLocation(view, i, i2, i3);
            m1777b(a);
        }
    }

    @Override // android.widget.PopupWindow
    public void update() {
        try {
            this.f19939b.f19943c.m1732b();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m1777b(Activity activity) {
        if (this.f19941d) {
            int i = 5894;
            if (activity != null) {
                i = activity.getWindow().getDecorView().getSystemUiVisibility();
            }
            getContentView().setSystemUiVisibility(i);
            m1775c();
        }
    }

    /* renamed from: a */
    public boolean m1780a(Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int i = activity.getWindow().getAttributes().flags;
            int windowSystemUiVisibility = decorView.getWindowSystemUiVisibility();
            return ((i & 1024) == 0 && (windowSystemUiVisibility & 2) == 0 && (windowSystemUiVisibility & 512) == 0) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: c */
    public void m1774c(Activity activity) {
        if (m1780a(activity)) {
            m1781a();
        }
    }

    /* renamed from: b */
    public WindowManagerProxy m1778b() {
        WindowManagerProxy lVar;
        C5943a aVar = this.f19939b;
        if (aVar == null || (lVar = aVar.f19943c) == null) {
            return null;
        }
        return lVar.m1737a();
    }

    /* renamed from: a */
    public void m1779a(boolean z) {
        C5943a aVar = this.f19939b;
        if (aVar != null) {
            aVar.m1772a(z);
        }
        PopupUtils.m1672a(getContentView());
        if (z) {
            this.f19939b = null;
        }
    }
}
