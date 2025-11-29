package com.one.tomato.mvp.p080ui.game.view;

import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.RegisterGiftBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameTabHeadView$requestRegisterGift$1 */
/* compiled from: GameTabHeadView.kt */
public final class GameTabHeadView$requestRegisterGift$1 extends ApiDisposableObserver<RegisterGiftBean> {
    final /* synthetic */ GameTabHeadView this$0;

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    GameTabHeadView$requestRegisterGift$1(GameTabHeadView gameTabHeadView) {
        this.this$0 = gameTabHeadView;
    }

    public void onResult(RegisterGiftBean registerGiftBean) {
        if (registerGiftBean == null || !registerGiftBean.isCanGetMoney()) {
            TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.text_gift);
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        this.this$0.registerGift = registerGiftBean;
        TextView textView2 = (TextView) this.this$0._$_findCachedViewById(R$id.text_gift);
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = (TextView) this.this$0._$_findCachedViewById(R$id.text_gift);
        if (textView3 != null) {
            textView3.setText(AppUtil.getString(R.string.game_gift));
        }
    }
}
