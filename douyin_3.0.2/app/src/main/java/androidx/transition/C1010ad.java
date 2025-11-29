package androidx.transition;

import android.os.Build;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* compiled from: ViewGroupUtils.java */
/* renamed from: androidx.transition.ad */
/* loaded from: classes.dex */
class C1010ad {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ViewGroupOverlayImpl m31535a(@NonNull ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new ViewGroupOverlayApi18(viewGroup);
        }
        return ViewGroupOverlayApi14.m31538a(viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m31534a(@NonNull ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 18) {
            ViewGroupUtilsApi18.m31530a(viewGroup, z);
        } else {
            ViewGroupUtilsApi14.m31532a(viewGroup, z);
        }
    }

    private C1010ad() {
    }
}
