package razerdp.basepopup;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import razerdp.util.C21697c;
import razerdp.util.log.PopupLog;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: razerdp.basepopup.f */
/* loaded from: classes.dex */
public abstract class AbstractC21654f extends PopupWindow {

    /* renamed from: a */
    private static final String f67264a = "BasePopupWindowProxy";

    /* renamed from: b */
    private static final int f67265b = 15;

    /* renamed from: c */
    private BasePopupHelper f67266c;

    /* renamed from: d */
    private WindowManagerC21671p f67267d;

    /* renamed from: e */
    private boolean f67268e = true;

    /* renamed from: f */
    private boolean f67269f;

    public AbstractC21654f(Context context, BasePopupHelper basePopupHelper) {
        super(context);
        this.f67266c = basePopupHelper;
        m662b(context);
    }

    public AbstractC21654f(Context context, AttributeSet attributeSet, BasePopupHelper basePopupHelper) {
        super(context, attributeSet);
        this.f67266c = basePopupHelper;
        m662b(context);
    }

    public AbstractC21654f(Context context, AttributeSet attributeSet, int i, BasePopupHelper basePopupHelper) {
        super(context, attributeSet, i);
        this.f67266c = basePopupHelper;
        m662b(context);
    }

    public AbstractC21654f(Context context, AttributeSet attributeSet, int i, int i2, BasePopupHelper basePopupHelper) {
        super(context, attributeSet, i, i2);
        this.f67266c = basePopupHelper;
        m662b(context);
    }

    public AbstractC21654f(View view, BasePopupHelper basePopupHelper) {
        super(view);
        this.f67266c = basePopupHelper;
        m662b(view.getContext());
    }

    public AbstractC21654f(View view, int i, int i2, BasePopupHelper basePopupHelper) {
        super(view, i, i2);
        this.f67266c = basePopupHelper;
        m662b(view.getContext());
    }

    public AbstractC21654f(View view, int i, int i2, boolean z, BasePopupHelper basePopupHelper) {
        super(view, i, i2, z);
        this.f67266c = basePopupHelper;
        m662b(view.getContext());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m664a(BasePopupHelper basePopupHelper) {
        if (this.f67267d == null) {
            m665a(this);
        }
        this.f67267d.m551a(basePopupHelper);
    }

    /* renamed from: b */
    private void m662b(Context context) {
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable());
        m665a(this);
    }

    @Override // android.widget.PopupWindow
    public void setContentView(View view) {
        super.setContentView(view);
        m665a(this);
    }

    /* renamed from: a */
    void mo630a(View view, int i, int i2, int i3) {
        if (m666a(view.getContext()) == null) {
            Log.e(f67264a, "please make sure that context is instance of activity");
        } else if (Build.VERSION.SDK_INT >= 19) {
            super.showAsDropDown(view, i, i2, i3);
        } else {
            super.showAsDropDown(view, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo629b(View view, int i, int i2, int i3) {
        super.showAtLocation(view, i, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo632a() {
        return super.isShowing();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Activity m666a(Context context) {
        return C21697c.m472a(context, 15);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        BasePopupHelper basePopupHelper = this.f67266c;
        if (basePopupHelper != null && basePopupHelper.onBeforeDismiss() && this.f67266c.callDismissAtOnce()) {
            m663b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m663b() {
        try {
            try {
                super.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            m655g();
        }
    }

    /* renamed from: g */
    private void m655g() {
        WindowManagerC21671p pVar = this.f67267d;
        if (pVar != null) {
            pVar.m548b();
        }
        C21697c.m470a(getContentView());
        C21655g.m653a(this);
    }

    /* renamed from: a */
    private void m665a(PopupWindow popupWindow) {
        if (this.f67266c != null && this.f67267d == null) {
            PopupLog.m446a((Object) ("cur api >> " + Build.VERSION.SDK_INT));
            m659c(popupWindow);
        }
    }

    /* renamed from: b */
    private void m661b(PopupWindow popupWindow) {
        try {
            WindowManager a = C21660i.m640a().m638a(popupWindow);
            if (a != null) {
                this.f67267d = new WindowManagerC21671p(a);
                C21660i.m640a().m637a(popupWindow, this.f67267d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    private void m659c(PopupWindow popupWindow) {
        try {
            Field declaredField = PopupWindow.class.getDeclaredField("mWindowManager");
            declaredField.setAccessible(true);
            WindowManager windowManager = (WindowManager) declaredField.get(popupWindow);
            if (windowManager != null) {
                this.f67267d = new WindowManagerC21671p(windowManager);
                declaredField.set(popupWindow, this.f67267d);
                PopupLog.m444a(f67264a, "尝试代理WindowManager成功");
                Field declaredField2 = PopupWindow.class.getDeclaredField("mOnScrollChangedListener");
                declaredField2.setAccessible(true);
                declaredField2.set(popupWindow, null);
            }
        } catch (NoSuchFieldException e) {
            if (Build.VERSION.SDK_INT >= 27) {
                m661b(popupWindow);
            } else {
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.widget.PopupWindow
    public void update() {
        try {
            if (this.f67266c != null) {
                if (this.f67266c.m738u()) {
                    super.update(this.f67266c.m734y(), this.f67266c.m733z() + this.f67266c.m735x(), this.f67266c.m762f(), this.f67266c.m759g(), true);
                }
                if (this.f67267d != null) {
                    this.f67267d.m556a();
                    return;
                }
                return;
            }
            super.update();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m660c() {
        return this.f67269f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m658d() {
        this.f67268e = isFocusable();
        setFocusable(false);
        this.f67269f = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m657e() {
        WindowManagerC21671p pVar = this.f67267d;
        if (pVar != null) {
            pVar.m549a(this.f67268e);
        }
        this.f67269f = false;
    }

    /* renamed from: f */
    WindowManagerC21671p m656f() {
        return this.f67267d;
    }
}
