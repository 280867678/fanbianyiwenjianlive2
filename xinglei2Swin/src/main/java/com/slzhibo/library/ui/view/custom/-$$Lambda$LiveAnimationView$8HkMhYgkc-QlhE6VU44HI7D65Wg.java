package com.slzhibo.library.ui.view.custom;

import com.slzhibo.library.utils.AppUtils;
import io.reactivex.functions.Function;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$LiveAnimationView$8HkMhYgkc-QlhE6VU44HI7D65Wg implements Function {
    private final /* synthetic */ String f$0;

    public /* synthetic */ -$$Lambda$LiveAnimationView$8HkMhYgkc-QlhE6VU44HI7D65Wg(String str) {
        this.f$0 = str;
    }

    public final Object apply(Object obj) {
        return AppUtils.getCarSVGAFileInputStream(this.f$0);
    }
}
