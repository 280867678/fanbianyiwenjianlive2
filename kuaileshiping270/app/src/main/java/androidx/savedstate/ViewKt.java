package androidx.savedstate;

import android.view.View;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class ViewKt {
    public static final SavedStateRegistryOwner findViewTreeSavedStateRegistryOwner(View view) {
        C1907tw.OooO0o0(view, "$this$findViewTreeSavedStateRegistryOwner");
        return ViewTreeSavedStateRegistryOwner.get(view);
    }
}
