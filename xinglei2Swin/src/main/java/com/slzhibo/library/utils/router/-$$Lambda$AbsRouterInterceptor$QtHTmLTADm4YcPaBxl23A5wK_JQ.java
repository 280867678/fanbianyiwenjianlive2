package com.slzhibo.library.utils.router;

import android.content.Context;
import android.content.Intent;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.utils.router.callbacks.AnchorAuthCallBack;
import com.slzhibo.library.utils.router.callbacks.InterceptorCallback;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$AbsRouterInterceptor$QtHTmLTADm4YcPaBxl23A5wK_JQ implements AnchorAuthCallBack {
    private final /* synthetic */ Context f$0;
    private final /* synthetic */ InterceptorCallback f$1;
    private final /* synthetic */ Intent f$2;

    public /* synthetic */ -$$Lambda$AbsRouterInterceptor$QtHTmLTADm4YcPaBxl23A5wK_JQ(Context context, InterceptorCallback interceptorCallback, Intent intent) {
        this.f$0 = context;
        this.f$1 = interceptorCallback;
        this.f$2 = intent;
    }

    public final void onAnchorAuthCallBack(AnchorEntity anchorEntity) {
        AbsRouterInterceptor.lambda$dealPrepareLiveJump$0(this.f$0, this.f$1, this.f$2, anchorEntity);
    }
}
