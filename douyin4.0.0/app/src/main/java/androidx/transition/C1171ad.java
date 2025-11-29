package androidx.transition;

import android.os.Build;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* compiled from: ViewGroupUtils.java */
/* renamed from: androidx.transition.ad */
/* loaded from: classes.dex */
class C1171ad {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ViewGroupOverlayImpl m35521a(@NonNull ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new ViewGroupOverlayApi18(viewGroup);
        }
        return ViewGroupOverlayApi14.m35524a(viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m35520a(@NonNull ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 18) {
            ViewGroupUtilsApi18.m35516a(viewGroup, z);
        } else {
            ViewGroupUtilsApi14.m35518a(viewGroup, z);
        }
    }

    private C1171ad() {
    }
}
