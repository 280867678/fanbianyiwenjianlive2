package com;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.Log;

/* compiled from: ۖۖۖۖۖۖۖۖۖۢۖۢۢۖۖۢۖۖۖۖۢۢۢۢۖۢۖۖۢۖ */
/* renamed from: com.fC */
/* loaded from: classes6.dex */
public final class C4661fC {

    /* renamed from: a */
    public final int f13554a;

    /* renamed from: b */
    public final int f13555b;

    /* renamed from: c */
    public final Context f13556c;

    /* renamed from: d */
    public final int f13557d;

    public C4661fC(C5168fz fzVar) {
        this.f13556c = fzVar.f15372a;
        this.f13557d = fzVar.f15373b.isLowRamDevice() ? fzVar.f15379h / 2 : fzVar.f15379h;
        ActivityManager activityManager = fzVar.f15373b;
        float f = fzVar.f15377f;
        f = fzVar.f15378g;
        boolean isLowRamDevice = activityManager.isLowRamDevice();
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (isLowRamDevice) {
        }
        int round = Math.round(memoryClass * f);
        AbstractC4659fA fAVar = fzVar.f15374c;
        float f2 = ((C4660fB) fAVar).f13553a.widthPixels * ((C4660fB) fAVar).f13553a.heightPixels * 4;
        int round2 = Math.round(fzVar.f15376e * f2);
        int round3 = Math.round(f2 * fzVar.f15375d);
        int i = round - this.f13557d;
        if (round3 + round2 <= i) {
            this.f13555b = round3;
            this.f13554a = round2;
        } else {
            float f3 = i;
            float f4 = fzVar.f15376e;
            float f5 = fzVar.f15375d;
            float f6 = f3 / (f4 + f5);
            this.f13555b = Math.round(f5 * f6);
            this.f13554a = Math.round(f6 * fzVar.f15376e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            m55176a(this.f13555b);
            m55176a(this.f13554a);
            m55176a(this.f13557d);
            m55176a(round);
            fzVar.f15373b.getMemoryClass();
            fzVar.f15373b.isLowRamDevice();
        }
    }

    /* renamed from: a */
    public final String m55176a(int i) {
        return Formatter.formatFileSize(this.f13556c, i);
    }
}
