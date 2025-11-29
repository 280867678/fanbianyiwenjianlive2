package uk.p361co.senab.photoview.p364c;

import android.annotation.TargetApi;
import android.content.Context;

@TargetApi(14)
/* renamed from: uk.co.senab.photoview.c.b */
/* loaded from: classes2.dex */
public class IcsScroller extends GingerScroller {
    public IcsScroller(Context context) {
        super(context);
    }

    @Override // uk.p361co.senab.photoview.p364c.GingerScroller, uk.p361co.senab.photoview.p364c.ScrollerProxy
    /* renamed from: a */
    public boolean mo71a() {
        return this.f38091a.computeScrollOffset();
    }
}
