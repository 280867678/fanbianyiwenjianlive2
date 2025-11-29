package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.commonres.widget.WheelView;
import com.seven.movie.commonres.widget.WheelView.OnWheelViewListener;
import com.seven.movie.commonservice.dialog.service.OnTimeListener;
import com.seven.movie.commonservice.pay.bean.rep.Buytimep;
import com.seven.movie.dialog.R;
import java.util.List;

public class BuyTimeView extends BottomPopupView {
    private List<Buytimep> mBuytimeps;
    private OnTimeListener mOnTimeListener;
    private WheelView mVmonth;
    private WheelView mVyear;
    private String month;
    private int time;
    private TextView tvLeft;
    private TextView tvRight;
    private String year;

    public BuyTimeView(@NonNull Context context, List<Buytimep> list, int i) {
        super(context);
        this.mBuytimeps = list;
        this.time = i;
    }

    protected int getImplLayoutId() {
        return R.layout.m_buy_time_view;
    }

    protected void init() {
        super.init();
        this.mVyear = (WheelView) findViewById(R.id.wv_year);
        this.mVmonth = (WheelView) findViewById(R.id.wv_month);
        this.tvLeft = (TextView) findViewById(R.id.tv_left);
        this.tvRight = (TextView) findViewById(R.id.tv_right);
        int screenWidth = (int) (DeviceUtils.getScreenWidth(getContext()) / 4.0f);
        this.mVyear.setWidth(screenWidth);
        this.mVmonth.setWidth(screenWidth);
        this.mVyear.setOffset(2);
        this.mVmonth.setOffset(2);
        initListener();
        this.mVyear.setItems(this.mBuytimeps);
        setYearAndMonth(getYearPosition(), getMonthPosition());
    }

    public void initListener() {
        this.tvLeft.setOnClickListener(new -$$Lambda$BuyTimeView$rgH5HNuqFal7ZztoP2PcFjOX7vo(this));
        this.tvRight.setOnClickListener(new -$$Lambda$BuyTimeView$OWhHp4MBNS1h-8c4RhcDjxTjQto(this));
        this.mVyear.setOnWheelViewListener(new OnWheelViewListener<Buytimep>() {
            public void onSelected(int i, Buytimep buytimep) {
                BuyTimeView.this.mVmonth.setItems(buytimep.getMonths());
                BuyTimeView.this.mVmonth.setSeletion(0);
                BuyTimeView.this.year = StringUtils.emptyString(buytimep.getYear());
                if (buytimep.getMonths() != 0 && buytimep.getMonths().size() > 0) {
                    BuyTimeView.this.month = StringUtils.emptyString((String) buytimep.getMonths().get(0));
                }
            }

            public String setText(Buytimep buytimep) {
                String str = "";
                if (buytimep == null) {
                    return str;
                }
                if (TextUtils.isEmpty(buytimep.getYear())) {
                    return str;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(buytimep.getYear());
                stringBuilder.append("年");
                return stringBuilder.toString();
            }
        });
        this.mVmonth.setOnWheelViewListener(new OnWheelViewListener<String>() {
            public void onSelected(int i, String str) {
                BuyTimeView.this.month = StringUtils.emptyString(str);
            }

            public String setText(String str) {
                if (TextUtils.isEmpty(str)) {
                    return "";
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append("月");
                return stringBuilder.toString();
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$BuyTimeView(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initListener$1$BuyTimeView(View view) {
        view = this.mOnTimeListener;
        if (view != null) {
            view.getTime(getTime(this.month), getDate());
        }
        dismiss();
    }

    public void setYearAndMonth(int i, int i2) {
        this.mVyear.setSeletion(i);
        this.mVmonth.setSeletion(i2);
        this.mVmonth.setItems(((Buytimep) this.mBuytimeps.get(i)).getMonths());
        this.year = ((Buytimep) this.mBuytimeps.get(i)).getYear();
        this.month = (String) ((Buytimep) this.mBuytimeps.get(i)).getMonths().get(i2);
    }

    public int getYearPosition() {
        if (this.time == 0) {
            return this.mBuytimeps.size() - 1;
        }
        for (int i = 0; i < this.mBuytimeps.size(); i++) {
            for (int i2 = 0; i2 < ((Buytimep) this.mBuytimeps.get(i)).getMonths().size(); i2++) {
                if (this.time == getTime((String) ((Buytimep) this.mBuytimeps.get(i)).getMonths().get(i2)).intValue()) {
                    return i;
                }
            }
        }
        return 0;
    }

    public int getMonthPosition() {
        if (this.time == 0) {
            List list = this.mBuytimeps;
            return ((Buytimep) list.get(list.size() - 1)).getMonths().size() - 1;
        }
        for (int i = 0; i < this.mBuytimeps.size(); i++) {
            for (int i2 = 0; i2 < ((Buytimep) this.mBuytimeps.get(i)).getMonths().size(); i2++) {
                if (this.time == getTime((String) ((Buytimep) this.mBuytimeps.get(i)).getMonths().get(i2)).intValue()) {
                    return i2;
                }
            }
        }
        return 0;
    }

    public void setOnclickListener(OnTimeListener onTimeListener) {
        this.mOnTimeListener = onTimeListener;
    }

    public java.lang.Integer getTime(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = java.lang.Integer.parseInt(r1);	 Catch:{ Exception -> 0x0009 }
        r1 = java.lang.Integer.valueOf(r1);	 Catch:{ Exception -> 0x0009 }
        return r1;
    L_0x0009:
        r1 = 0;
        r1 = java.lang.Integer.valueOf(r1);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.dialog.view.BuyTimeView.getTime(java.lang.String):java.lang.Integer");
    }

    public String getDate() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.year);
        stringBuilder.append("年");
        stringBuilder.append(this.month);
        stringBuilder.append("月");
        return stringBuilder.toString();
    }
}
