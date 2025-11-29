package android.support.p014d;

import android.os.Build;
import android.view.ViewGroup;

/* renamed from: android.support.d.x */
/* loaded from: classes.dex */
class ViewGroupUtils {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ViewGroupOverlayImpl m25658a(ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new ViewGroupOverlayApi18(viewGroup);
        }
        return ViewGroupOverlayApi14.m25663a(viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m25657a(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 18) {
            ViewGroupUtilsApi18.m25653a(viewGroup, z);
        } else {
            ViewGroupUtilsApi14.m25655a(viewGroup, z);
        }
    }
}
