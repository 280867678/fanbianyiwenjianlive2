package androidx.fragment.app;

import android.view.View;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class ViewKt {
    public static final <F extends Fragment> F findFragment(View view) {
        C1907tw.OooO0o0(view, "$this$findFragment");
        F f = (F) FragmentManager.findFragment(view);
        C1907tw.OooO0Oo(f, "FragmentManager.findFragment(this)");
        return f;
    }
}
