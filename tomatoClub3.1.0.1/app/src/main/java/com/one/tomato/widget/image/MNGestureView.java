package com.one.tomato.widget.image;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;
import com.one.tomato.utils.p;

/* loaded from: classes2.dex */
public class MNGestureView extends RelativeLayout {
    private float a;
    private float b;
    private float c;
    private float d;
    private boolean e;
    public boolean f;
    private b g;
    private a h;

    /* loaded from: classes2.dex */
    public interface a {
        boolean a();
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a();

        void a(float f);

        void b();
    }

    public MNGestureView(Context context) {
        this(context, null);
    }

    private void a() {
        setAlpha(1.0f);
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        setScaleX(1.0f);
        setScaleY(1.0f);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.a = motionEvent.getRawX();
            this.b = motionEvent.getRawY();
            this.c = getTranslationY();
            this.d = getTranslationX();
        } else if (actionMasked == 2) {
            int abs = Math.abs((int) (motionEvent.getRawX() - this.a));
            if (((int) (motionEvent.getRawY() - this.b)) > 50 && abs <= 50 && !this.f) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1) {
            p.a("yang", (Object) "下h來關閉執行ACTION_UP");
            if (this.e) {
                this.e = false;
                float translationY = getTranslationY();
                p.a("yang", (Object) ("currentTranslateY =" + translationY + "mHeight / 3==333"));
                if (translationY > 333.0f) {
                    b bVar = this.g;
                    if (bVar != null) {
                        bVar.b();
                    }
                }
            }
            a();
            b bVar2 = this.g;
            if (bVar2 != null) {
                bVar2.a();
            }
        } else if (action == 2) {
            if (this.f) {
                return super.onTouchEvent(motionEvent);
            }
            float rawX = motionEvent.getRawX() - this.a;
            float rawY = motionEvent.getRawY() - this.b;
            a aVar = this.h;
            if (aVar == null || aVar.a()) {
                if ((rawY > 0.0f && Math.abs(rawY) > ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2 && Math.abs(rawX) < Math.abs(rawY) / 2.0f) || this.e) {
                    b bVar3 = this.g;
                    if (bVar3 != null) {
                        bVar3.a(rawY);
                    }
                    setBackgroundColor(0);
                    this.e = true;
                    setTranslationY(this.c + rawY);
                    setTranslationX(this.d + rawX);
                    float f = 1.0f - (rawY / 1000.0f);
                    if (f < 0.3d) {
                        f = 0.3f;
                    }
                    setScaleX(f);
                    setScaleY(f);
                    return true;
                } else if (rawY < 0.0f) {
                    a();
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnGestureListener(a aVar) {
        this.h = aVar;
    }

    public void setOnSwipeListener(b bVar) {
        this.g = bVar;
    }

    public MNGestureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MNGestureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = false;
    }
}
