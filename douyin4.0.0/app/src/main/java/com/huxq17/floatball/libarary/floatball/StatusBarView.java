package com.huxq17.floatball.libarary.floatball;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import com.huxq17.floatball.libarary.FloatBallManager;
import com.huxq17.floatball.libarary.FloatBallUtil;

/* loaded from: classes2.dex */
public class StatusBarView extends View {

    /* renamed from: a */
    private Context f26648a;

    /* renamed from: b */
    private FloatBallManager f26649b;

    /* renamed from: c */
    private WindowManager.LayoutParams f26650c;

    /* renamed from: d */
    private boolean f26651d;

    /* renamed from: e */
    private View.OnLayoutChangeListener f26652e = new View.OnLayoutChangeListener() { // from class: com.huxq17.floatball.libarary.floatball.StatusBarView.1
        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            StatusBarView.this.f26649b.m14802f();
        }
    };

    public StatusBarView(Context context, FloatBallManager cVar) {
        super(context);
        this.f26648a = context;
        this.f26649b = cVar;
        this.f26650c = FloatBallUtil.m14739b(context);
    }

    /* renamed from: a */
    public void m14691a(WindowManager windowManager) {
        if (!this.f26651d) {
            addOnLayoutChangeListener(this.f26652e);
            windowManager.addView(this, this.f26650c);
            this.f26651d = true;
        }
    }

    /* renamed from: b */
    public void m14689b(WindowManager windowManager) {
        if (this.f26651d) {
            this.f26651d = false;
            removeOnLayoutChangeListener(this.f26652e);
            if (getContext() instanceof Activity) {
                windowManager.removeViewImmediate(this);
            } else {
                windowManager.removeView(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public int getStatusBarHeight() {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr);
        getLocationOnScreen(iArr2);
        return iArr2[1] - iArr[1];
    }
}
