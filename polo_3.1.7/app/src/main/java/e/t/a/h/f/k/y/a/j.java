package e.t.a.h.f.k.y.a;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper;
import e.t.a.h.f.k.y.c.c;

/* compiled from: PopupWindowProxy.java */
/* loaded from: classes2.dex */
public class j extends PopupWindow implements f {

    /* renamed from: b  reason: collision with root package name */
    public a f13768b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f13769c = true;

    /* renamed from: d  reason: collision with root package name */
    public boolean f13770d;

    /* compiled from: PopupWindowProxy.java */
    /* loaded from: classes2.dex */
    public static class a extends ContextWrapper implements f {

        /* renamed from: b  reason: collision with root package name */
        public BasePopupHelper f13771b;

        /* renamed from: c  reason: collision with root package name */
        public l f13772c;

        public a(Context context, BasePopupHelper basePopupHelper) {
            super(context);
            this.f13771b = basePopupHelper;
        }

        public void a(boolean z) {
            l lVar = this.f13772c;
            if (lVar != null) {
                lVar.a(z);
            }
            if (z) {
                this.f13771b = null;
                this.f13772c = null;
            }
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Object getSystemService(String str) {
            if (!TextUtils.equals(str, "window")) {
                return super.getSystemService(str);
            }
            l lVar = this.f13772c;
            if (lVar != null) {
                return lVar;
            }
            this.f13772c = new l((WindowManager) super.getSystemService(str), this.f13771b);
            return this.f13772c;
        }
    }

    public j(a aVar) {
        super(aVar);
        this.f13768b = aVar;
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable());
        setInputMethodMode(1);
    }

    public final void a() {
        this.f13769c = isFocusable();
        setFocusable(false);
        this.f13770d = true;
    }

    public void b(boolean z) {
        l lVar;
        a aVar = this.f13768b;
        if (aVar != null && (lVar = aVar.f13772c) != null) {
            lVar.b(z);
        }
    }

    public final void c() {
        b(this.f13769c);
        setFocusable(this.f13769c);
        this.f13770d = false;
    }

    public void d() {
        try {
            try {
                super.dismiss();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } finally {
            a(false);
        }
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        BasePopupHelper basePopupHelper;
        a aVar = this.f13768b;
        if (aVar != null && (basePopupHelper = aVar.f13771b) != null) {
            basePopupHelper.b(true);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View view, int i2, int i3, int i4) {
        Activity a2;
        if (!isShowing() && (a2 = c.a(view.getContext(), false)) != null) {
            c(a2);
            super.showAtLocation(view, i2, i3, i4);
            b(a2);
        }
    }

    @Override // android.widget.PopupWindow
    public void update() {
        try {
            this.f13768b.f13772c.b();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void b(Activity activity) {
        if (this.f13770d) {
            int i2 = 5894;
            if (activity != null) {
                i2 = activity.getWindow().getDecorView().getSystemUiVisibility();
            }
            getContentView().setSystemUiVisibility(i2);
            c();
        }
    }

    public boolean a(Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int i2 = activity.getWindow().getAttributes().flags;
            int windowSystemUiVisibility = decorView.getWindowSystemUiVisibility();
            return ((i2 & 1024) == 0 && (windowSystemUiVisibility & 2) == 0 && (windowSystemUiVisibility & 512) == 0) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void c(Activity activity) {
        if (a(activity)) {
            a();
        }
    }

    public l b() {
        l lVar;
        a aVar = this.f13768b;
        if (aVar == null || (lVar = aVar.f13772c) == null) {
            return null;
        }
        return lVar.a();
    }

    public void a(boolean z) {
        a aVar = this.f13768b;
        if (aVar != null) {
            aVar.a(z);
        }
        c.a(getContentView());
        if (z) {
            this.f13768b = null;
        }
    }
}
