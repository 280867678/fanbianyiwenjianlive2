package androidx.core.view;

import android.view.ViewParent;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1835rw;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public /* synthetic */ class ViewKt$ancestors$1 extends C1835rw implements AbstractC2015wv<ViewParent, ViewParent> {
    public static final ViewKt$ancestors$1 INSTANCE = new ViewKt$ancestors$1();

    public ViewKt$ancestors$1() {
        super(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);
    }

    public final ViewParent invoke(ViewParent viewParent) {
        C1907tw.OooO0o0(viewParent, "p0");
        return viewParent.getParent();
    }
}
