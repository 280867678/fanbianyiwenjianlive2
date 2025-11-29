package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ActivityLifecycleListener.java */
/* loaded from: classes.dex */
public class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    private AtomicInteger f3465a = new AtomicInteger(0);

    /* renamed from: b  reason: collision with root package name */
    private AtomicBoolean f3466b = new AtomicBoolean(false);

    /* renamed from: c  reason: collision with root package name */
    private HashSet<Integer> f3467c = new HashSet<>();

    /* renamed from: ٌٍٍٍَََََُِِِّّّّّٟٖٖٖٔ٘ٛ٘ٙٙٚ٘ٚٔٓٗٞٝٔٛٗٛ  reason: not valid java name and contains not printable characters */
    private static int m2403(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2085305480;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٍٍٍٍَُِِِْْٟٟٜٜٖٝٙٝٛٓٚٓٚٞٓٙٛ٘ٚٔٙٓٔٝ٘ٛٞٙ  reason: not valid java name and contains not printable characters */
    private static String m2404(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 5516));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 5661));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 45251));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public boolean a() {
        return this.f3466b.get();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity != null) {
            this.f3467c.remove(Integer.valueOf(activity.hashCode()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (activity != null) {
            this.f3467c.add(Integer.valueOf(activity.hashCode()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (this.f3465a.incrementAndGet() > 0) {
            this.f3466b.set(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (this.f3465a.decrementAndGet() == 0) {
            this.f3466b.set(true);
        }
    }

    public boolean a(Activity activity) {
        return activity != null && this.f3467c.contains(Integer.valueOf(activity.hashCode()));
    }
}
