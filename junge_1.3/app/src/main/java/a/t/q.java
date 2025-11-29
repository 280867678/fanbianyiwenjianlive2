package a.t;

import android.os.Build;

/* loaded from: classes.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f1450a;

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f1451b;

    /* renamed from: c  reason: collision with root package name */
    public static final boolean f1452c;

    static {
        int i = Build.VERSION.SDK_INT;
        boolean z = true;
        f1450a = i >= 19;
        f1451b = i >= 18;
        if (i < 28) {
            z = false;
        }
        f1452c = z;
    }
}
