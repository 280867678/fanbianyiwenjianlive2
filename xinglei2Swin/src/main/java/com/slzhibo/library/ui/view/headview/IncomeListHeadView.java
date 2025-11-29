package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.pickView.view.TimePickerView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DateUtils;
import java.util.Calendar;
import java.util.Date;
import org.apache.commons.cli.HelpFormatter;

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

    public interface OnDateSelectedListener {
        void onDateSelected(Date date);
    }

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
        LinearLayout.inflate(context, R.layout.fq_layout_head_view_income, this);
        this.tvPrice = (TextView) findViewById(R.id.tv_gold);
        this.tvCalendar = (TextView) findViewById(R.id.tv_calendar);
        this.tvCalendarProps = (TextView) findViewById(R.id.tv_calendar_props);
        this.tvFree = (TextView) findViewById(R.id.tv_free);
        this.tvSettle = (TextView) findViewById(R.id.tv_settle);
        this.tvUnit = (TextView) findViewById(R.id.tv_unit);
        this.tvPriceTips = (TextView) findViewById(R.id.tv_gold_tips);
        this.rlPropsBg = (RelativeLayout) findViewById(R.id.rl_props_bg);
        this.tvCalendar.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (IncomeListHeadView.this.pvTime != null) {
                    IncomeListHeadView.this.pvTime.show();
                }
            }
        });
        this.tvCalendarProps.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (IncomeListHeadView.this.pvTime != null) {
                    IncomeListHeadView.this.pvTime.show();
                }
            }
        });
        this.tvFree.setOnClickListener(new OnClickListener() {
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
        this.tvSettle.setOnClickListener(new OnClickListener() {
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
                this.tvUnit.setText(R.string.fq_score);
            } else {
                this.tvUnit.setText(R.string.fq_popularity);
            }
        } else if (i == 10) {
            this.tvUnit.setVisibility(8);
            this.tvPriceTips.setVisibility(0);
            this.tvPriceTips.setText(z ? R.string.fq_ml_expend_title_top_tips : R.string.fq_ml_income_title_top_tips);
        } else {
            this.tvUnit.setVisibility(8);
        }
    }

    private void initLabelView(boolean z) {
        this.freeType = z;
        this.tvFree.setSelected(z);
        this.tvSettle.setSelected(z ^ 1);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void initTimePickerView(final boolean r13) {
        /*
        r12 = this;
        r0 = java.util.Calendar.getInstance();
        r1 = java.util.Calendar.getInstance();
        r2 = 0;
        r3 = 1;
        r4 = 2017; // 0x7e1 float:2.826E-42 double:9.965E-321;
        r1.set(r4, r2, r3);
        r4 = java.util.Calendar.getInstance();
        r5 = 2030; // 0x7ee float:2.845E-42 double:1.003E-320;
        r6 = 11;
        r4.set(r5, r6, r3);
        r5 = "yyyy年MM月dd日";
        if (r13 == 0) goto L_0x0028;
    L_0x001e:
        r6 = r12.tvCalendarProps;
        r5 = com.slzhibo.library.utils.DateUtils.getCurrentDateTime(r5);
        r6.setText(r5);
        goto L_0x0031;
    L_0x0028:
        r6 = r12.tvCalendar;
        r5 = com.slzhibo.library.utils.DateUtils.getCurrentDateTime(r5);
        r6.setText(r5);
    L_0x0031:
        r5 = new com.slzhibo.library.ui.view.widget.pickView.builder.TimePickerBuilder;
        r6 = r12.mContext;
        r7 = new com.slzhibo.library.ui.view.headview.IncomeListHeadView$5;
        r7.<init>(r13);
        r5.<init>(r6, r7);
        r13 = 6;
        r13 = new boolean[r13];
        r13 = {1, 1, 1, 0, 0, 0};
        r13 = r5.setType(r13);
        r5 = r12.mContext;
        r6 = com.slzhibo.library.R.string.fq_btn_cancel;
        r5 = r5.getString(r6);
        r13 = r13.setCancelText(r5);
        r5 = r12.mContext;
        r6 = com.slzhibo.library.R.string.fq_done;
        r5 = r5.getString(r6);
        r13 = r13.setSubmitText(r5);
        r13 = r13.setOutSideCancelable(r3);
        r13 = r13.isCyclic(r2);
        r5 = r12.mContext;
        r6 = com.slzhibo.library.R.color.fq_text_black;
        r5 = androidx.core.content.ContextCompat.getColor(r5, r6);
        r13 = r13.setTitleColor(r5);
        r5 = r12.mContext;
        r6 = com.slzhibo.library.R.color.fq_colorRed;
        r5 = androidx.core.content.ContextCompat.getColor(r5, r6);
        r13 = r13.setSubmitColor(r5);
        r5 = r12.mContext;
        r6 = com.slzhibo.library.R.color.fq_text_black;
        r5 = androidx.core.content.ContextCompat.getColor(r5, r6);
        r13 = r13.setCancelColor(r5);
        r5 = r12.mContext;
        r6 = com.slzhibo.library.R.color.fq_colorWhite;
        r5 = androidx.core.content.ContextCompat.getColor(r5, r6);
        r13 = r13.setTitleBgColor(r5);
        r5 = r12.mContext;
        r6 = com.slzhibo.library.R.color.fq_colorWhite;
        r5 = androidx.core.content.ContextCompat.getColor(r5, r6);
        r13 = r13.setBgColor(r5);
        r5 = 20;
        r13 = r13.setContentTextSize(r5);
        r13 = r13.setDate(r0);
        r5 = r13.setRangDate(r1, r4);
        r6 = r12.getTimePickerTimeLabel(r2);
        r7 = r12.getTimePickerTimeLabel(r3);
        r13 = 2;
        r8 = r12.getTimePickerTimeLabel(r13);
        r13 = 3;
        r9 = r12.getTimePickerTimeLabel(r13);
        r13 = 4;
        r10 = r12.getTimePickerTimeLabel(r13);
        r13 = 5;
        r11 = r12.getTimePickerTimeLabel(r13);
        r13 = r5.setLabel(r6, r7, r8, r9, r10, r11);
        r13 = r13.build();
        r12.pvTime = r13;
        r13 = com.blankj.utilcode.util.BarUtils.isSupportNavBar();
        if (r13 == 0) goto L_0x00f8;
    L_0x00dd:
        r13 = r12.pvTime;
        r13 = r13.getDialogContainerLayout();
        r13 = r13.getLayoutParams();
        r13 = (android.widget.FrameLayout.LayoutParams) r13;
        r0 = com.blankj.utilcode.util.BarUtils.getNavBarHeight();
        r13.bottomMargin = r0;
        r0 = r12.pvTime;
        r0 = r0.getDialogContainerLayout();
        r0.setLayoutParams(r13);
    L_0x00f8:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.headview.IncomeListHeadView.initTimePickerView(boolean):void");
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
        String str2 = "%s年%s月%s日";
        this.tvCalendar.setText(String.format(str2, new Object[]{split[0], split[1], split[2]}));
        this.tvCalendarProps.setText(String.format(str2, new Object[]{split[0], split[1], split[2]}));
        this.currentDate = DateUtils.getCalendarFormat(str).getTime();
        this.pvTime.setDate(DateUtils.getCalendarFormat(str));
    }

    private String getTimePickerTimeLabel(int i) {
        return AppUtils.getTimePickerTimeLabel(this.mContext, i);
    }
}
