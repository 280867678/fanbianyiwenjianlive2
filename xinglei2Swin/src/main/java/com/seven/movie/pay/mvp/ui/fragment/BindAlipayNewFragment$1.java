package com.seven.movie.pay.mvp.ui.fragment;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.pay.mvp.presenter.BindAlipayNewPresenter;

class BindAlipayNewFragment$1 extends HOnClickListener {
    final /* synthetic */ BindAlipayNewFragment this$0;

    BindAlipayNewFragment$1(BindAlipayNewFragment bindAlipayNewFragment) {
        this.this$0 = bindAlipayNewFragment;
    }

    public void onMultiClick(View view) {
        ((BindAlipayNewPresenter) BindAlipayNewFragment.access$000(this.this$0)).setBindAlipayInfo(this.this$0.ubkBank.getName(), this.this$0.ubkBank.getAccountName());
    }
}
