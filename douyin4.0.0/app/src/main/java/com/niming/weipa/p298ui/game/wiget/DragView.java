package com.niming.weipa.p298ui.game.wiget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.blankj.utilcode.util.ScreenUtils;

@SuppressLint({"AppCompatCustomView"})
/* renamed from: com.niming.weipa.ui.game.wiget.DragView */
/* loaded from: classes2.dex */
public class DragView extends ImageView {

    /* renamed from: a */
    private int f30595a;

    /* renamed from: b */
    private int f30596b;

    /* renamed from: c */
    private int f30597c;

    /* renamed from: d */
    private int f30598d;

    /* renamed from: e */
    private Context f30599e;

    /* renamed from: f */
    private boolean f30600f = false;

    /* renamed from: g */
    private float f30601g;

    /* renamed from: h */
    private float f30602h;

    /* renamed from: a */
    public boolean m9196a() {
        return this.f30600f;
    }

    public DragView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30599e = context;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f30595a = getMeasuredWidth();
        this.f30596b = getMeasuredHeight();
        this.f30597c = ScreenUtils.m30387a();
        this.f30598d = ScreenUtils.m30383b();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        if (!isEnabled()) {
            return false;
        }
        switch (motionEvent.getAction()) {
            case 0:
                this.f30600f = false;
                this.f30601g = motionEvent.getX();
                this.f30602h = motionEvent.getY();
                break;
            case 1:
                setPressed(false);
                setClickable(true);
                break;
            case 2:
                Log.e("kid", "ACTION_MOVE");
                float x = motionEvent.getX() - this.f30601g;
                float y = motionEvent.getY() - this.f30602h;
                setClickable(Math.abs(x) < 2.0f && Math.abs(y) < 2.0f);
                if (Math.abs(x) > 10.0f || Math.abs(y) > 10.0f) {
                    Log.e("kid", "Drag");
                    this.f30600f = true;
                    int left = (int) (getLeft() + x);
                    int i = this.f30595a + left;
                    int top2 = (int) (getTop() + y);
                    int i2 = this.f30596b + top2;
                    if (left < 0) {
                        i = this.f30595a + 0;
                        left = 0;
                    } else {
                        int i3 = this.f30597c;
                        if (i > i3) {
                            left = i3 - this.f30595a;
                            i = i3;
                        }
                    }
                    if (top2 < 0) {
                        i2 = this.f30596b + 0;
                        top2 = 0;
                    } else {
                        int i4 = this.f30598d;
                        if (i2 > i4) {
                            top2 = i4 - this.f30596b;
                            i2 = i4;
                        }
                    }
                    layout(left, top2, i, i2);
                    break;
                }
                break;
            case 3:
                setPressed(false);
                break;
        }
        return true;
    }
}
