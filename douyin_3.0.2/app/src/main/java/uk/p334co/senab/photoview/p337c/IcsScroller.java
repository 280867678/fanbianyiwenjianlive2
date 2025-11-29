package uk.p334co.senab.photoview.p337c;

import android.annotation.TargetApi;
import android.content.Context;

@TargetApi(14)
/* renamed from: uk.co.senab.photoview.c.b */
/* loaded from: classes2.dex */
public class IcsScroller extends GingerScroller {
    public IcsScroller(Context context) {
        super(context);
    }

    @Override // uk.p334co.senab.photoview.p337c.GingerScroller, uk.p334co.senab.photoview.p337c.ScrollerProxy
    /* renamed from: a */
    public boolean mo71a() {
        return this.f34573a.computeScrollOffset();
    }
}
