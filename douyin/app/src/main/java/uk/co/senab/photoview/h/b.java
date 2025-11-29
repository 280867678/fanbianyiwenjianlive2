package uk.co.senab.photoview.h;

import android.annotation.TargetApi;
import android.content.Context;

/* compiled from: IcsScroller.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class b extends a {
    public b(Context context) {
        super(context);
    }

    @Override // uk.co.senab.photoview.h.a, uk.co.senab.photoview.h.d
    public boolean a() {
        return this.f10748a.computeScrollOffset();
    }
}
