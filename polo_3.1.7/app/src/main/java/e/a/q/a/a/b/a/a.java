package e.a.q.a.a.b.a;

import android.content.res.Resources;
import android.util.DisplayMetrics;

/* compiled from: DisplayUtils.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final DisplayMetrics f7654a = Resources.getSystem().getDisplayMetrics();

    /* renamed from: b  reason: collision with root package name */
    public static int f7655b = f7654a.densityDpi / 160;

    public static int a(int i2) {
        return i2 * f7655b;
    }
}
