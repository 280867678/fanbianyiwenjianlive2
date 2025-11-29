package com.one.tomato.mvp.p080ui.login.view;

import android.view.View;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.ToastUtil;
import com.totfq.liverr.R;

/* renamed from: com.one.tomato.mvp.ui.login.view.AccoutnAprealActivity$initView$1 */
/* compiled from: AccoutnAprealActivity.kt */
final class AccoutnAprealActivity$initView$1 implements View.OnClickListener {
    final /* synthetic */ AccoutnAprealActivity this$0;

    AccoutnAprealActivity$initView$1(AccoutnAprealActivity accoutnAprealActivity) {
        this.this$0 = accoutnAprealActivity;
    }

    public final void onClick(View view) {
        if (AppUtil.isFastClick(((TextView) this.this$0._$_findCachedViewById(R$id.tv_get_code)).getId(), 3000)) {
            ToastUtil.showCenterToast((int) R.string.post_fast_click_tip);
        } else {
            AccoutnAprealActivity.access$getVerify(this.this$0);
        }
    }
}
