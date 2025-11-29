package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.method.ScrollingMovementMethod;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.dialog.R;

public class WithdrawCheckVIew extends CenterPopupView {
    private String desc;
    private TextView tvDesc;

    public WithdrawCheckVIew(@NonNull Context context) {
        super(context);
    }

    public WithdrawCheckVIew setDesc(String str) {
        this.desc = str;
        return this;
    }

    protected int getImplLayoutId() {
        return R.layout.m_withdraw_check;
    }

    protected void init() {
        super.init();
        this.tvDesc = (TextView) findViewById(R.id.tv_desc);
        this.tvDesc.setMovementMethod(ScrollingMovementMethod.getInstance());
        this.tvDesc.setText(this.desc);
    }
}
