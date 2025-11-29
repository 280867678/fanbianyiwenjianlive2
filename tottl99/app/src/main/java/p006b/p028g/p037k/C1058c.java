package p006b.p028g.p037k;

import android.os.Build;
import java.util.Arrays;
import java.util.Objects;

/* renamed from: b.g.k.c */
/* loaded from: classes.dex */
public class C1058c {
    /* renamed from: a */
    public static boolean m5954a(Object obj, Object obj2) {
        return Build.VERSION.SDK_INT >= 19 ? Objects.equals(obj, obj2) : obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: b */
    public static int m5955b(Object... objArr) {
        return Build.VERSION.SDK_INT >= 19 ? Objects.hash(objArr) : Arrays.hashCode(objArr);
    }
}
