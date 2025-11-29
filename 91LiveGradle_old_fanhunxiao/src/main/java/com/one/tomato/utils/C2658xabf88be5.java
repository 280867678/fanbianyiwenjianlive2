package com.one.tomato.utils;

import android.widget.TextView;
import com.one.tomato.utils.PostUtils$showImageNeedPayDialog$1;
import com.totfq.liverr.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.one.tomato.utils.PostUtils$showImageNeedPayDialog$1$2$$special$$inlined$let$lambda$1 */
/* compiled from: PostUtils.kt */
final class C2658xabf88be5 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ TextView $tvPostCurrencyPlay;
    final /* synthetic */ PostUtils$showImageNeedPayDialog$1.View$OnClickListenerC26612 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    C2658xabf88be5(TextView textView, PostUtils$showImageNeedPayDialog$1.View$OnClickListenerC26612 r2) {
        super(1);
        this.$tvPostCurrencyPlay = textView;
        this.this$0 = r2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke(str);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        this.this$0.this$0.$confimCallBack.invoke();
        TextView textView = this.$tvPostCurrencyPlay;
        if (textView != null) {
            textView.setText(AppUtil.getString(R.string.post_pay_sucess));
        }
        ToastUtil.showCenterToast(AppUtil.getString(R.string.post_pay_sucess));
        r0.dismiss();
        PostRewardPayUtils.INSTANCE.setPayPost(Integer.parseInt(this.this$0.this$0.$articleId));
    }
}
