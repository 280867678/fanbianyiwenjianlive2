package tencent.p740x3;

import android.app.ActivityManager;
import android.content.Context;

/* renamed from: tencent.x3.x1 */
/* loaded from: classes.dex */
public final class C6645x1 {
    /* renamed from: a */
    public static ActivityManager.MemoryInfo m1487a(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo;
    }
}
