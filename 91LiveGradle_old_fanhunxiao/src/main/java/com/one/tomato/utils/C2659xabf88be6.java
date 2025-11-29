package com.one.tomato.utils;

import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.PostUtils$showImageNeedPayDialog$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.one.tomato.utils.PostUtils$showImageNeedPayDialog$1$2$$special$$inlined$let$lambda$2 */
/* compiled from: PostUtils.kt */
final class C2659xabf88be6 extends Lambda implements Function1<ResponseThrowable, Unit> {
    final /* synthetic */ PostUtils$showImageNeedPayDialog$1.View$OnClickListenerC26612 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    C2659xabf88be6(PostUtils$showImageNeedPayDialog$1.View$OnClickListenerC26612 r1) {
        super(1);
        this.this$0 = r1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ResponseThrowable responseThrowable) {
        invoke(responseThrowable);
        return Unit.INSTANCE;
    }

    public final void invoke(ResponseThrowable responseThrowable) {
        r0.setLoadingVisiby(false);
    }
}
