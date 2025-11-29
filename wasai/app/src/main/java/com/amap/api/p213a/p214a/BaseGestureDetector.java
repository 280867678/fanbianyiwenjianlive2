package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.PointF;
import android.os.Build;
import android.view.MotionEvent;
import com.tencent.imsdk.TIMImageElem;

/* renamed from: com.amap.api.a.a.q */
/* loaded from: classes.dex */
public abstract class BaseGestureDetector {

    /* renamed from: e */
    protected final Context f10865e;

    /* renamed from: f */
    protected boolean f10866f;

    /* renamed from: g */
    protected MotionEvent f10867g;

    /* renamed from: h */
    protected MotionEvent f10868h;

    /* renamed from: i */
    protected float f10869i;

    /* renamed from: j */
    protected float f10870j;

    /* renamed from: k */
    protected long f10871k;

    /* renamed from: a */
    protected abstract void mo13756a(int i, MotionEvent motionEvent);

    /* renamed from: b */
    protected abstract void mo13754b(int i, MotionEvent motionEvent);

    public BaseGestureDetector(Context context) {
        this.f10865e = context;
    }

    /* renamed from: c */
    public boolean m13791c(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
        if (!this.f10866f) {
            mo13756a(action, motionEvent);
            return true;
        }
        mo13754b(action, motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo13755a(MotionEvent motionEvent) {
        MotionEvent motionEvent2 = this.f10867g;
        MotionEvent motionEvent3 = this.f10868h;
        if (motionEvent3 != null) {
            motionEvent3.recycle();
            this.f10868h = null;
        }
        this.f10868h = MotionEvent.obtain(motionEvent);
        this.f10871k = motionEvent.getEventTime() - motionEvent2.getEventTime();
        if (Build.VERSION.SDK_INT >= 8) {
            this.f10869i = motionEvent.getPressure(motionEvent.getActionIndex());
            this.f10870j = motionEvent2.getPressure(motionEvent2.getActionIndex());
            return;
        }
        this.f10869i = motionEvent.getPressure(0);
        this.f10870j = motionEvent2.getPressure(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo13757a() {
        MotionEvent motionEvent = this.f10867g;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.f10867g = null;
        }
        MotionEvent motionEvent2 = this.f10868h;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
            this.f10868h = null;
        }
        this.f10866f = false;
    }

    /* renamed from: b */
    public long m13793b() {
        return this.f10871k;
    }

    /* renamed from: d */
    public static PointF m13790d(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i = 0; i < pointerCount; i++) {
            f += motionEvent.getX(i);
            f2 += motionEvent.getY(i);
        }
        float f3 = pointerCount;
        return new PointF(f / f3, f2 / f3);
    }

    /* renamed from: c */
    public MotionEvent m13792c() {
        return this.f10868h;
    }
}
