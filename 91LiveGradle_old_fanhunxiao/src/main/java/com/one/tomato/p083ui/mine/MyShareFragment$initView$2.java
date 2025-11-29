package com.one.tomato.p083ui.mine;

import android.view.View;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.PostUtils;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.mine.MyShareFragment$initView$2 */
/* compiled from: MyShareFragment.kt */
final class MyShareFragment$initView$2 implements View.OnClickListener {
    final /* synthetic */ MyShareFragment this$0;

    MyShareFragment$initView$2(MyShareFragment myShareFragment) {
        this.this$0 = myShareFragment;
    }

    public final void onClick(View view) {
        PostUtils.INSTANCE.copyShare("", 3);
        MyShareFragment myShareFragment = this.this$0;
        String string = AppUtil.getString(R.string.my_spread_dialog_copy_url_tip);
        Intrinsics.checkExpressionValueIsNotNull(string, "AppUtil.getString(R.stri…read_dialog_copy_url_tip)");
        myShareFragment.showDialog(string);
    }
}
