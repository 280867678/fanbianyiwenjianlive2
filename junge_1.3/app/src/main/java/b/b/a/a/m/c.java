package b.b.a.a.m;

import android.os.Build;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final int f2133a;

    static {
        int i = Build.VERSION.SDK_INT;
        f2133a = i >= 21 ? 2 : i >= 18 ? 1 : 0;
    }
}
