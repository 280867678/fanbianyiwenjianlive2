package tencent.p179f0;

import android.content.Context;
import android.os.Process;

/* renamed from: tencent.f0.a */
/* loaded from: classes.dex */
public class ContextCompat {

    /* renamed from: a */
    public static final Object f8603a = new Object();

    /* renamed from: a */
    public static int m8849a(Context context, String str) {
        if (str != null) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        throw new IllegalArgumentException("permission is null");
    }
}
