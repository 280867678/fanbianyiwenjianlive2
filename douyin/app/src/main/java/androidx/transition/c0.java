package androidx.transition;

import android.os.Build;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* compiled from: ViewGroupUtils.java */
/* loaded from: classes.dex */
class c0 {
    private c0() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b0 a(@NonNull ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new a0(viewGroup);
        }
        return z.a(viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(@NonNull ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 18) {
            e0.a(viewGroup, z);
        } else {
            d0.a(viewGroup, z);
        }
    }
}
