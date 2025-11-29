package com.google.android.material.progressindicator;

import android.content.ContentResolver;
import android.os.Build;
import android.provider.Settings;

/* renamed from: com.google.android.material.progressindicator.a */
/* loaded from: classes.dex */
public class C4977a {

    /* renamed from: a */
    private static float f19166a = 1.0f;

    /* renamed from: a */
    public float m10152a(ContentResolver contentResolver) {
        int i = Build.VERSION.SDK_INT;
        return i >= 17 ? Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) : i == 16 ? Settings.System.getFloat(contentResolver, "animator_duration_scale", 1.0f) : f19166a;
    }
}
