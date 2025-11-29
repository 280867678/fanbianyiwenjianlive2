package com.google.android.ads.z__;

import android.util.DisplayMetrics;
import android.view.MotionEvent;

/* renamed from: com.google.android.ads.z__.ae */
/* loaded from: classes8.dex */
public class C1051ae {
    /* renamed from: a */
    public static String m1017a(MotionEvent motionEvent, DisplayMetrics displayMetrics) {
        C1058e eVar = new C1058e();
        if (!(displayMetrics == null || displayMetrics.density == 0.0f)) {
            eVar.f1151a = Long.valueOf(motionEvent.getX() / displayMetrics.density);
            eVar.f1152b = Long.valueOf(motionEvent.getY() / displayMetrics.density);
            eVar.f1155e = Long.valueOf(motionEvent.getTouchMajor() / displayMetrics.density);
        }
        if (motionEvent.getAction() == 1) {
            eVar.f1153c = Long.valueOf(motionEvent.getEventTime() - motionEvent.getDownTime());
        }
        eVar.f1154d = Long.valueOf(motionEvent.getPressure() * 100.0f);
        return eVar.toString();
    }
}
