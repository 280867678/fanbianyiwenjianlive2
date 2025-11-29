package p067e.p068a.p077q.p078a.p079a.p080b.p081a;

import android.content.res.Resources;
import android.util.DisplayMetrics;

/* renamed from: e.a.q.a.a.b.a.a */
/* loaded from: classes.dex */
public class DisplayUtils {

    /* renamed from: a */
    public static final DisplayMetrics f11874a = Resources.getSystem().getDisplayMetrics();

    /* renamed from: b */
    public static int f11875b = f11874a.densityDpi / 160;

    /* renamed from: a */
    public static int m10766a(int i) {
        return i * f11875b;
    }
}
