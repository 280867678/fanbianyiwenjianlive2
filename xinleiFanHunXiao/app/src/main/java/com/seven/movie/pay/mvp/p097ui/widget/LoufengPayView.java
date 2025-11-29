package com.seven.movie.pay.mvp.p097ui.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.common.use.util.StringUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.C5080R;

/* renamed from: com.seven.movie.pay.mvp.ui.widget.LoufengPayView */
/* loaded from: classes2.dex */
public class LoufengPayView extends LinearLayout {
    private TextView tvAppName;
    private TextView tvMoney;
    private TextView tvName;
    private TextView tvRemark;

    public LoufengPayView(Context context) {
        this(context, null);
    }

    public LoufengPayView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LoufengPayView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5080R.C5087layout.widget_loufeng_view, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.tvName = (TextView) findViewById(C5080R.C5085id.tv_name);
        this.tvMoney = (TextView) findViewById(C5080R.C5085id.tv_new_money);
        this.tvAppName = (TextView) findViewById(C5080R.C5085id.tv_app_name);
        this.tvRemark = (TextView) findViewById(C5080R.C5085id.tv_remark);
        setTvAppName();
    }

    public void setTvName(String str) {
        this.tvName.setText(StringUtils.emptyString(str));
    }

    public void setTvMoney(int i) {
        this.tvMoney.setText(TextStyleUtils.setTwoDifferentBoldTextStyle(getContext(), MoneyUtils.getRealMoneyCent(i)));
    }

    public void setTvAppName() {
        this.tvAppName.setText(StringUtils.emptyString(ChannelInfoMgr.getChannelInfo().getThirdBean().getName()));
    }

    public void setTvRemark(String str) {
        this.tvRemark.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        this.tvRemark.setText(StringUtils.emptyString(str));
    }
}
