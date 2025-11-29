package com;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import com.tencent.tinker.loader.hotplug.EnvConsts;

/* compiled from: ۢۢۖۖۢۖۢۢۖۢۖۖۢۖۢۢۖۢۢۢۢۢۢۖۖۖۖۢۢۖ */
/* renamed from: com.fz */
/* loaded from: classes6.dex */
public final class C5168fz {

    /* renamed from: i */
    public static final int f15371i;

    /* renamed from: a */
    public final Context f15372a;

    /* renamed from: b */
    public ActivityManager f15373b;

    /* renamed from: c */
    public AbstractC4659fA f15374c;

    /* renamed from: e */
    public float f15376e;

    /* renamed from: d */
    public float f15375d = 2.0f;

    /* renamed from: f */
    public float f15377f = 0.4f;

    /* renamed from: g */
    public float f15378g = 0.33f;

    /* renamed from: h */
    public int f15379h = 4194304;

    static {
        f15371i = Build.VERSION.SDK_INT < 26 ? 4 : 1;
    }

    public C5168fz(Context context) {
        this.f15376e = f15371i;
        this.f15372a = context;
        this.f15373b = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        this.f15374c = new C4660fB(context.getResources().getDisplayMetrics());
        if (Build.VERSION.SDK_INT >= 26 && this.f15373b.isLowRamDevice()) {
            this.f15376e = 0.0f;
        }
    }
}
