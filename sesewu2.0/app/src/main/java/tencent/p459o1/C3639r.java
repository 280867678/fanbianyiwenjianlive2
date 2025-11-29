package tencent.p459o1;

import android.os.Build;
import android.view.ViewGroup;

/* compiled from: ViewGroupUtils.java */
/* renamed from: tencent.o1.r */
/* loaded from: classes.dex */
public class C3639r {

    /* renamed from: a */
    public static boolean f15404a = true;

    /* renamed from: a */
    public static void m6448a(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            viewGroup.suppressLayout(z);
        } else if (f15404a) {
            try {
                viewGroup.suppressLayout(z);
            } catch (NoSuchMethodError unused) {
                f15404a = false;
            }
        }
    }
}
