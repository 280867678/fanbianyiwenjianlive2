package com.contrarywind.p134c;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.contrarywind.view.WheelView;

/* renamed from: com.contrarywind.c.a */
/* loaded from: classes2.dex */
public final class C4104a extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a */
    private final WheelView f11909a;

    public C4104a(WheelView wheelView) {
        this.f11909a = wheelView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.f11909a.m56903a(f2);
        return true;
    }
}
