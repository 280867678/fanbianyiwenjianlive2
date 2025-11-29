package com.slzhibo.library.p115ui.view.custom;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.C6134R;

/* renamed from: com.slzhibo.library.ui.view.custom.AddressInfoView */
/* loaded from: classes6.dex */
public class AddressInfoView extends RelativeLayout {
    private Context mContext;
    private TextView mTextView;
    private TextView mTvHasGivenPrize;

    public AddressInfoView(Context context) {
        super(context);
        this.mContext = context;
        initView();
    }

    private void initView() {
        RelativeLayout.inflate(this.mContext, C6134R.C6141layout.fq_hd_address_info_view, this);
        this.mTextView = (TextView) findViewById(C6134R.C6139id.tv_address);
        this.mTvHasGivenPrize = (TextView) findViewById(C6134R.C6139id.tv_has_given_prize);
    }

    public void setText(String str) {
        this.mTextView.setText(str);
    }

    public void showHasGivePrizeBtn(View.OnClickListener onClickListener) {
        this.mTvHasGivenPrize.setVisibility(0);
        this.mTvHasGivenPrize.setOnClickListener(onClickListener);
    }
}
