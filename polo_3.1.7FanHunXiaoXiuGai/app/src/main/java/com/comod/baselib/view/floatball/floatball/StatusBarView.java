package com.comod.baselib.view.floatball.floatball;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import p067e.p130f.p131a.p136e.p138c.FloatBallManager;
import p067e.p130f.p131a.p136e.p138c.FloatBallUtil;

/* loaded from: classes.dex */
public class StatusBarView extends View {

    /* renamed from: b */
    public FloatBallManager f1693b;

    /* renamed from: c */
    public WindowManager.LayoutParams f1694c;

    /* renamed from: d */
    public boolean f1695d;

    /* renamed from: e */
    public View.OnLayoutChangeListener f1696e = new View$OnLayoutChangeListenerC0905a();

    /* renamed from: com.comod.baselib.view.floatball.floatball.StatusBarView$a */
    /* loaded from: classes.dex */
    public class View$OnLayoutChangeListenerC0905a implements View.OnLayoutChangeListener {
        public View$OnLayoutChangeListenerC0905a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            StatusBarView.this.f1693b.m9049i();
        }
    }

    public StatusBarView(Context context, FloatBallManager aVar) {
        super(context);
        this.f1693b = aVar;
        this.f1694c = FloatBallUtil.m9041b(context);
    }

    /* renamed from: b */
    public void m20053b(WindowManager windowManager) {
        if (this.f1695d) {
            this.f1695d = false;
            removeOnLayoutChangeListener(this.f1696e);
            if (getContext() instanceof Activity) {
                windowManager.removeViewImmediate(this);
            } else {
                windowManager.removeView(this);
            }
        }
    }

    public int getStatusBarHeight() {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr);
        getLocationOnScreen(iArr2);
        return iArr2[1] - iArr[1];
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    /* renamed from: a */
    public void m20055a(WindowManager windowManager) {
        if (!this.f1695d) {
            addOnLayoutChangeListener(this.f1696e);
            windowManager.addView(this, this.f1694c);
            this.f1695d = true;
        }
    }
}
