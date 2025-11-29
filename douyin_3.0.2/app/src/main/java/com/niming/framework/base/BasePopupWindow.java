package com.niming.framework.base;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* renamed from: com.niming.framework.base.b */
/* loaded from: classes2.dex */
public class BasePopupWindow extends PopupWindow {

    /* renamed from: a */
    protected Context f26518a;

    /* renamed from: b */
    private float f26519b = 0.88f;

    /* renamed from: c */
    private Drawable f26520c;

    public BasePopupWindow(Context context) {
        super(context);
        m9730a(context);
    }

    /* renamed from: a */
    private void m9730a(Context context) {
        this.f26518a = context;
        setAnimationStyle(16973826);
        setOutsideTouchable(true);
        setFocusable(true);
    }

    @Override // android.widget.PopupWindow
    public void setOutsideTouchable(boolean z) {
        super.setOutsideTouchable(z);
        if (z) {
            if (this.f26520c == null) {
                this.f26520c = new ColorDrawable(0);
            }
            setBackgroundDrawable(this.f26520c);
            return;
        }
        setBackgroundDrawable(null);
    }

    /* renamed from: a */
    public void m9729a(Drawable drawable) {
        this.f26520c = drawable;
        setOutsideTouchable(isOutsideTouchable());
    }

    @Override // android.widget.PopupWindow
    public void setContentView(View view) {
        super.setContentView(view);
        if (view != null) {
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.setOnKeyListener(new View.OnKeyListener() { // from class: com.niming.framework.base.b.1
                @Override // android.view.View.OnKeyListener
                public boolean onKey(View view2, int i, KeyEvent keyEvent) {
                    if (i != 4) {
                        return false;
                    }
                    BasePopupWindow.this.dismiss();
                    return true;
                }
            });
        }
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View view, int i, int i2, int i3) {
        super.showAtLocation(view, i, i2, i3);
        m9731a(1.0f, this.f26519b).start();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        super.showAsDropDown(view);
        m9731a(1.0f, this.f26519b).start();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2) {
        super.showAsDropDown(view, i, i2);
        m9731a(1.0f, this.f26519b).start();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2, int i3) {
        super.showAsDropDown(view, i, i2, i3);
        m9731a(1.0f, this.f26519b).start();
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        super.dismiss();
        m9731a(this.f26519b, 1.0f).start();
    }

    /* renamed from: a */
    private ValueAnimator m9731a(float f, float f2) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.niming.framework.base.b.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BasePopupWindow.this.m9732a(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat.setDuration(300L);
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9732a(float f) {
        Window window = ((Activity) this.f26518a).getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = f;
        window.setAttributes(attributes);
    }
}
