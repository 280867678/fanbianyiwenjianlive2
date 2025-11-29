package androidx.transition;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class GhostViewUtils {
    @Nullable
    /* renamed from: a */
    public static GhostView m36551a(@NonNull View view, @NonNull ViewGroup viewGroup, @Nullable Matrix matrix) {
        if (Build.VERSION.SDK_INT == 28) {
            return GhostViewPlatform.m36563a(view, viewGroup, matrix);
        }
        return GhostViewPort.m36557a(view, viewGroup, matrix);
    }

    /* renamed from: a */
    public static void m36552a(View view) {
        if (Build.VERSION.SDK_INT == 28) {
            GhostViewPlatform.m36564a(view);
        } else {
            GhostViewPort.m36554b(view);
        }
    }
}
