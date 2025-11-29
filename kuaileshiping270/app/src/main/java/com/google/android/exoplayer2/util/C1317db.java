package com.google.android.exoplayer2.util;

import android.app.ActivityManager;
import android.content.Context;
import androidx.appcompat.widget.ActivityChooserModel;

/* renamed from: com.google.android.exoplayer2.util.db */
/* loaded from: classes6.dex */
public final class C1317db {
    public static ActivityManager.MemoryInfo OooO00o(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY)).getMemoryInfo(memoryInfo);
        return memoryInfo;
    }
}
