package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.method.ScrollingMovementMethod;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.dialog.C4417R;

/* loaded from: classes11.dex */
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_withdraw_check;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.tvDesc = (TextView) findViewById(C4417R.C4422id.tv_desc);
        this.tvDesc.setMovementMethod(ScrollingMovementMethod.getInstance());
        this.tvDesc.setText(this.desc);
    }
}
