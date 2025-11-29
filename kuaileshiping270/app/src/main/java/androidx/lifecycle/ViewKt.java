package androidx.lifecycle;

import android.view.View;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class ViewKt {
    public static final LifecycleOwner findViewTreeLifecycleOwner(View view) {
        C1907tw.OooO0o0(view, "$this$findViewTreeLifecycleOwner");
        return ViewTreeLifecycleOwner.get(view);
    }
}
