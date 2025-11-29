package tencent.p459o1;

import android.os.Build;

/* renamed from: tencent.o1.o */
/* loaded from: classes.dex */
public class TransitionUtils {

    /* renamed from: a */
    public static final boolean f15394a = true;

    /* renamed from: b */
    public static final boolean f15395b = true;

    /* renamed from: c */
    public static final boolean f15396c;

    static {
        boolean z = true;
        if (Build.VERSION.SDK_INT < 28) {
            z = false;
        }
        f15396c = z;
    }
}
