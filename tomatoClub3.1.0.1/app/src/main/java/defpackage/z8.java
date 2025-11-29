package defpackage;

import android.content.Context;
import android.os.Vibrator;

/* renamed from: z8  reason: default package */
/* loaded from: classes.dex */
public class z8 {
    public static boolean a(Context context, long j) {
        ((Vibrator) context.getSystemService("vibrator")).vibrate(new long[]{0, j}, -1);
        return true;
    }
}
