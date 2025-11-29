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
import com.seven.movie.commonservice.dialog.service.OnTimeListener;
import com.seven.movie.commonservice.pay.bean.rep.Buytimep;
import com.seven.movie.dialog.C4417R;
import java.util.List;

/* loaded from: classes11.dex */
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_buy_time_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.mVyear = (WheelView) findViewById(C4417R.C4422id.wv_year);
        this.mVmonth = (WheelView) findViewById(C4417R.C4422id.wv_month);
        this.tvLeft = (TextView) findViewById(C4417R.C4422id.tv_left);
        this.tvRight = (TextView) findViewById(C4417R.C4422id.tv_right);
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
        this.tvLeft.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.-$$Lambda$BuyTimeView$rgH5HNuqFal7ZztoP2PcFjOX7vo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BuyTimeView.this.lambda$initListener$0$BuyTimeView(view);
            }
        });
        this.tvRight.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.-$$Lambda$BuyTimeView$OWhHp4MBNS1h-8c4RhcDjxTjQto
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BuyTimeView.this.lambda$initListener$1$BuyTimeView(view);
            }
        });
        this.mVyear.setOnWheelViewListener(new WheelView.OnWheelViewListener<Buytimep>() { // from class: com.seven.movie.dialog.view.BuyTimeView.1
            public void onSelected(int i, Buytimep buytimep) {
                BuyTimeView.this.mVmonth.setItems(buytimep.getMonths());
                BuyTimeView.this.mVmonth.setSeletion(0);
                BuyTimeView.this.year = StringUtils.emptyString(buytimep.getYear());
                if (buytimep.getMonths() != null && buytimep.getMonths().size() > 0) {
                    BuyTimeView.this.month = StringUtils.emptyString(buytimep.getMonths().get(0));
                }
            }

            public String setText(Buytimep buytimep) {
                if (buytimep == null || TextUtils.isEmpty(buytimep.getYear())) {
                    return "";
                }
                return buytimep.getYear() + "年";
            }
        });
        this.mVmonth.setOnWheelViewListener(new WheelView.OnWheelViewListener<String>() { // from class: com.seven.movie.dialog.view.BuyTimeView.2
            public void onSelected(int i, String str) {
                BuyTimeView.this.month = StringUtils.emptyString(str);
            }

            public String setText(String str) {
                if (TextUtils.isEmpty(str)) {
                    return "";
                }
                return str + "月";
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$BuyTimeView(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initListener$1$BuyTimeView(View view) {
        OnTimeListener onTimeListener = this.mOnTimeListener;
        if (onTimeListener != null) {
            onTimeListener.getTime(getTime(this.month), getDate());
        }
        dismiss();
    }

    public void setYearAndMonth(int i, int i2) {
        this.mVyear.setSeletion(i);
        this.mVmonth.setSeletion(i2);
        this.mVmonth.setItems(this.mBuytimeps.get(i).getMonths());
        this.year = this.mBuytimeps.get(i).getYear();
        this.month = this.mBuytimeps.get(i).getMonths().get(i2);
    }

    public int getYearPosition() {
        if (this.time == 0) {
            return this.mBuytimeps.size() - 1;
        }
        for (int i = 0; i < this.mBuytimeps.size(); i++) {
            for (int i2 = 0; i2 < this.mBuytimeps.get(i).getMonths().size(); i2++) {
                if (this.time == getTime(this.mBuytimeps.get(i).getMonths().get(i2)).intValue()) {
                    return i;
                }
            }
        }
        return 0;
    }

    public int getMonthPosition() {
        if (this.time == 0) {
            List<Buytimep> list = this.mBuytimeps;
            return list.get(list.size() - 1).getMonths().size() - 1;
        }
        for (int i = 0; i < this.mBuytimeps.size(); i++) {
            for (int i2 = 0; i2 < this.mBuytimeps.get(i).getMonths().size(); i2++) {
                if (this.time == getTime(this.mBuytimeps.get(i).getMonths().get(i2)).intValue()) {
                    return i2;
                }
            }
        }
        return 0;
    }

    public void setOnclickListener(OnTimeListener onTimeListener) {
        this.mOnTimeListener = onTimeListener;
    }

    public Integer getTime(String str) {
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (Exception unused) {
            return 0;
        }
    }

    public String getDate() {
        return this.year + "年" + this.month + "月";
    }
}
