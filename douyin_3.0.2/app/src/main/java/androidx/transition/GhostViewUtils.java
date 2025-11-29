package androidx.transition;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.transition.h */
/* loaded from: classes.dex */
class GhostViewUtils {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static GhostViewImpl m31446a(View view, ViewGroup viewGroup, Matrix matrix) {
        if (Build.VERSION.SDK_INT >= 21) {
            return GhostViewApi21.m31451a(view, viewGroup, matrix);
        }
        return GhostViewApi14.m31457a(view, viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m31447a(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            GhostViewApi21.m31452a(view);
        } else {
            GhostViewApi14.m31458a(view);
        }
    }

    private GhostViewUtils() {
    }
}
