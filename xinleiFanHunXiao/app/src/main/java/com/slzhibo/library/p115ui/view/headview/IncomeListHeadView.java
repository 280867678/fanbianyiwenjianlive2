package com.slzhibo.library.p115ui.view.headview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.BarUtils;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.p115ui.view.widget.pickView.builder.TimePickerBuilder;
import com.slzhibo.library.p115ui.view.widget.pickView.interfaces.OnTimeSelectListener;
import com.slzhibo.library.p115ui.view.widget.pickView.view.TimePickerView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DateUtils;
import java.util.Calendar;
import java.util.Date;
import org.apache.commons.cli.HelpFormatter;

/* renamed from: com.slzhibo.library.ui.view.headview.IncomeListHeadView */
/* loaded from: classes11.dex */
public class IncomeListHeadView extends LinearLayout {
    private Date currentDate;
    private boolean freeType = true;
    private int incomeType;
    private Context mContext;
    private OnDateSelectedListener onDateSelectedListener;
    private OnPropsDateSelectedListener onPropsDateSelectedListener;
    private TimePickerView pvTime;
    private RelativeLayout rlPropsBg;
    private TextView tvCalendar;
    private TextView tvCalendarProps;
    private TextView tvFree;
    private TextView tvPrice;
    private TextView tvPriceTips;
    private TextView tvSettle;
    private TextView tvUnit;

    /* renamed from: com.slzhibo.library.ui.view.headview.IncomeListHeadView$OnDateSelectedListener */
    /* loaded from: classes11.dex */
    public interface OnDateSelectedListener {
        void onDateSelected(Date date);
    }

    /* renamed from: com.slzhibo.library.ui.view.headview.IncomeListHeadView$OnPropsDateSelectedListener */
    /* loaded from: classes11.dex */
    public interface OnPropsDateSelectedListener {
        void onDateSelected(Date date, boolean z);
    }

    public IncomeListHeadView(Context context) {
        super(context);
        initView(context);
    }

    public IncomeListHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        this.mContext = context;
        LinearLayout.inflate(context, C6128R.C6135layout.fq_layout_head_view_income, this);
        this.tvPrice = (TextView) findViewById(C6128R.C6133id.tv_gold);
        this.tvCalendar = (TextView) findViewById(C6128R.C6133id.tv_calendar);
        this.tvCalendarProps = (TextView) findViewById(C6128R.C6133id.tv_calendar_props);
        this.tvFree = (TextView) findViewById(C6128R.C6133id.tv_free);
        this.tvSettle = (TextView) findViewById(C6128R.C6133id.tv_settle);
        this.tvUnit = (TextView) findViewById(C6128R.C6133id.tv_unit);
        this.tvPriceTips = (TextView) findViewById(C6128R.C6133id.tv_gold_tips);
        this.rlPropsBg = (RelativeLayout) findViewById(C6128R.C6133id.rl_props_bg);
        this.tvCalendar.setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.headview.IncomeListHeadView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (IncomeListHeadView.this.pvTime != null) {
                    IncomeListHeadView.this.pvTime.show();
                }
            }
        });
        this.tvCalendarProps.setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.headview.IncomeListHeadView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (IncomeListHeadView.this.pvTime != null) {
                    IncomeListHeadView.this.pvTime.show();
                }
            }
        });
        this.tvFree.setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.headview.IncomeListHeadView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                IncomeListHeadView.this.initLabelView(true);
                if (IncomeListHeadView.this.onPropsDateSelectedListener != null) {
                    if (IncomeListHeadView.this.currentDate == null) {
                        IncomeListHeadView.this.currentDate = Calendar.getInstance().getTime();
                    }
                    IncomeListHeadView.this.onPropsDateSelectedListener.onDateSelected(IncomeListHeadView.this.currentDate, IncomeListHeadView.this.freeType);
                }
            }
        });
        this.tvSettle.setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.headview.IncomeListHeadView.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                IncomeListHeadView.this.initLabelView(false);
                if (IncomeListHeadView.this.onPropsDateSelectedListener != null) {
                    if (IncomeListHeadView.this.currentDate == null) {
                        IncomeListHeadView.this.currentDate = Calendar.getInstance().getTime();
                    }
                    IncomeListHeadView.this.onPropsDateSelectedListener.onDateSelected(IncomeListHeadView.this.currentDate, IncomeListHeadView.this.freeType);
                }
            }
        });
    }

    public void initData(int i, boolean z) {
        this.incomeType = i;
        int i2 = 4;
        boolean z2 = i == 4;
        this.rlPropsBg.setVisibility(z2 ? 0 : 4);
        TextView textView = this.tvCalendar;
        if (!z2) {
            i2 = 0;
        }
        textView.setVisibility(i2);
        initLabelView(true);
        initTimePickerView(z2);
        if (i == 7) {
            this.tvUnit.setVisibility(0);
            if (z) {
                this.tvUnit.setText(C6128R.string.fq_score);
            } else {
                this.tvUnit.setText(C6128R.string.fq_popularity);
            }
        } else if (i == 10) {
            this.tvUnit.setVisibility(8);
            this.tvPriceTips.setVisibility(0);
            this.tvPriceTips.setText(z ? C6128R.string.fq_ml_expend_title_top_tips : C6128R.string.fq_ml_income_title_top_tips);
        } else {
            this.tvUnit.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initLabelView(boolean z) {
        this.freeType = z;
        this.tvFree.setSelected(z);
        this.tvSettle.setSelected(!z);
    }

    private void initTimePickerView(final boolean z) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(2017, 0, 1);
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(2030, 11, 1);
        if (z) {
            this.tvCalendarProps.setText(DateUtils.getCurrentDateTime(DateUtils.C_DATE_PATTON_DATE_CHINA_2));
        } else {
            this.tvCalendar.setText(DateUtils.getCurrentDateTime(DateUtils.C_DATE_PATTON_DATE_CHINA_2));
        }
        this.pvTime = new TimePickerBuilder(this.mContext, new OnTimeSelectListener() { // from class: com.slzhibo.library.ui.view.headview.IncomeListHeadView.5
            @Override // com.slzhibo.library.p115ui.view.widget.pickView.interfaces.OnTimeSelectListener
            public void onTimeSelect(Date date, View view) {
                IncomeListHeadView.this.currentDate = date;
                if (z) {
                    IncomeListHeadView.this.tvCalendarProps.setText(DateUtils.dateToString(date, DateUtils.C_DATE_PATTON_DATE_CHINA_2));
                    if (IncomeListHeadView.this.onPropsDateSelectedListener != null) {
                        IncomeListHeadView.this.onPropsDateSelectedListener.onDateSelected(date, IncomeListHeadView.this.freeType);
                        return;
                    }
                    return;
                }
                IncomeListHeadView.this.tvCalendar.setText(DateUtils.dateToString(date, DateUtils.C_DATE_PATTON_DATE_CHINA_2));
                if (IncomeListHeadView.this.onDateSelectedListener != null) {
                    IncomeListHeadView.this.onDateSelectedListener.onDateSelected(date);
                }
            }
        }).setType(new boolean[]{true, true, true, false, false, false}).setCancelText(this.mContext.getString(C6128R.string.fq_btn_cancel)).setSubmitText(this.mContext.getString(C6128R.string.fq_done)).setOutSideCancelable(true).isCyclic(false).setTitleColor(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_text_black)).setSubmitColor(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_colorRed)).setCancelColor(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_text_black)).setTitleBgColor(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_colorWhite)).setBgColor(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_colorWhite)).setContentTextSize(20).setDate(calendar).setRangDate(calendar2, calendar3).setLabel(getTimePickerTimeLabel(0), getTimePickerTimeLabel(1), getTimePickerTimeLabel(2), getTimePickerTimeLabel(3), getTimePickerTimeLabel(4), getTimePickerTimeLabel(5)).build();
        if (BarUtils.isSupportNavBar()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.pvTime.getDialogContainerLayout().getLayoutParams();
            layoutParams.bottomMargin = BarUtils.getNavBarHeight();
            this.pvTime.getDialogContainerLayout().setLayoutParams(layoutParams);
        }
    }

    public void setOnDateSelectedListener(OnDateSelectedListener onDateSelectedListener) {
        this.onDateSelectedListener = onDateSelectedListener;
    }

    public void setOnPropsDateSelectedListener(OnPropsDateSelectedListener onPropsDateSelectedListener) {
        this.onPropsDateSelectedListener = onPropsDateSelectedListener;
    }

    public void setCurrentGold(String str) {
        if (this.incomeType == 7) {
            this.tvPrice.setText(str);
        } else {
            this.tvPrice.setText(AppUtils.formatDisplayPrice(str, true));
        }
    }

    public void setSelectDate(String str) {
        String[] split = str.split(HelpFormatter.DEFAULT_OPT_PREFIX);
        this.tvCalendar.setText(String.format("%s年%s月%s日", split[0], split[1], split[2]));
        this.tvCalendarProps.setText(String.format("%s年%s月%s日", split[0], split[1], split[2]));
        this.currentDate = DateUtils.getCalendarFormat(str).getTime();
        this.pvTime.setDate(DateUtils.getCalendarFormat(str));
    }

    private String getTimePickerTimeLabel(int i) {
        return AppUtils.getTimePickerTimeLabel(this.mContext, i);
    }
}
