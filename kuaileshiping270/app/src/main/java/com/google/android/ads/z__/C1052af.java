package com.google.android.ads.z__;

import android.os.Build;
import android.util.DisplayMetrics;
import android.view.MotionEvent;

/* renamed from: com.google.android.ads.z__.af */
/* loaded from: classes8.dex */
public class C1052af {
    /* renamed from: a */
    public static String m1016a(MotionEvent motionEvent, DisplayMetrics displayMetrics) {
        long j = 0;
        C1058e eVar = new C1058e();
        if (motionEvent.getAction() == 1) {
            eVar.f1153c = Long.valueOf(motionEvent.getEventTime() - motionEvent.getDownTime());
        }
        eVar.f1154d = Long.valueOf(Math.round(motionEvent.getPressure() * 100.0f));
        eVar.f1156f = Long.valueOf(motionEvent.getFlags() & 1);
        long j2 = 0;
        for (int i = 0; i < motionEvent.getHistorySize(); i++) {
            j2 += Math.round(motionEvent.getHistoricalPressure(i) * 100.0f);
            if (C1061h.m1009a(displayMetrics)) {
                j += C1061h.m1011a(motionEvent.getHistoricalTouchMajor(i), 100, displayMetrics);
            }
        }
        eVar.f1157g = Long.valueOf(j2);
        if (C1061h.m1009a(displayMetrics)) {
            eVar.f1151a = Long.valueOf(C1061h.m1010a(motionEvent.getX(), displayMetrics));
            eVar.f1152b = Long.valueOf(C1061h.m1010a(motionEvent.getY(), displayMetrics));
            eVar.f1155e = Long.valueOf(C1061h.m1011a(motionEvent.getTouchMajor(), 100, displayMetrics));
            eVar.f1158h = Long.valueOf(j);
        }
        eVar.f1159i = Long.valueOf(motionEvent.getSource());
        if (Build.VERSION.SDK_INT >= 14) {
            eVar.f1160j = Long.valueOf(motionEvent.getToolType(0));
        }
        eVar.f1161k = Long.valueOf(motionEvent.getDeviceId());
        return eVar.toString();
    }
}
