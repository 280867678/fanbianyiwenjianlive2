package com.tomatolive.library.p400ui.view.headview;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bigkoo.pickerview.p111b.C3504b;
import com.bigkoo.pickerview.p113d.AbstractC3512g;
import com.bigkoo.pickerview.p115f.View$OnClickListenerC3524c;
import com.blankj.utilcode.util.C3671d;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.DateUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Calendar;
import java.util.Date;

/* renamed from: com.tomatolive.library.ui.view.headview.IncomeListHeadView */
/* loaded from: classes5.dex */
public class IncomeListHeadView extends LinearLayout {
    private Date currentDate;
    private boolean freeType = true;
    private int incomeType;
    private Context mContext;
    private OnDateSelectedListener onDateSelectedListener;
    private OnPropsDateSelectedListener onPropsDateSelectedListener;
    private View$OnClickListenerC3524c pvTime;
    private RelativeLayout rlPropsBg;
    private TextView tvCalendar;
    private TextView tvCalendarProps;
    private TextView tvFree;
    private TextView tvPrice;
    private TextView tvSettle;
    private TextView tvUnit;

    /* renamed from: com.tomatolive.library.ui.view.headview.IncomeListHeadView$OnDateSelectedListener */
    /* loaded from: classes5.dex */
    public interface OnDateSelectedListener {
        void onDateSelected(Date date);
    }

    /* renamed from: com.tomatolive.library.ui.view.headview.IncomeListHeadView$OnPropsDateSelectedListener */
    /* loaded from: classes5.dex */
    public interface OnPropsDateSelectedListener {
        void onDateSelected(Date date, boolean z);
    }

    public IncomeListHeadView(Context context) {
        super(context);
        initView(context);
    }

    public IncomeListHeadView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        this.mContext = context;
        inflate(context, C14375R.C14379layout.fq_layout_head_view_income, this);
        this.tvPrice = (TextView) findViewById(C14375R.C14378id.tv_gold);
        this.tvCalendar = (TextView) findViewById(C14375R.C14378id.tv_calendar);
        this.tvCalendarProps = (TextView) findViewById(C14375R.C14378id.tv_calendar_props);
        this.tvFree = (TextView) findViewById(C14375R.C14378id.tv_free);
        this.tvSettle = (TextView) findViewById(C14375R.C14378id.tv_settle);
        this.tvUnit = (TextView) findViewById(C14375R.C14378id.tv_unit);
        this.rlPropsBg = (RelativeLayout) findViewById(C14375R.C14378id.rl_props_bg);
        this.tvCalendar.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.headview.IncomeListHeadView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (IncomeListHeadView.this.pvTime != null) {
                    IncomeListHeadView.this.pvTime.m60195d();
                }
            }
        });
        this.tvCalendarProps.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.headview.IncomeListHeadView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (IncomeListHeadView.this.pvTime != null) {
                    IncomeListHeadView.this.pvTime.m60195d();
                }
            }
        });
        this.tvFree.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.headview.IncomeListHeadView.3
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
        this.tvSettle.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.headview.IncomeListHeadView.4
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
                this.tvUnit.setText(C14375R.string.fq_score);
            } else {
                this.tvUnit.setText(C14375R.string.fq_popularity);
            }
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
        this.pvTime = new C3504b(this.mContext, new AbstractC3512g() { // from class: com.tomatolive.library.ui.view.headview.IncomeListHeadView.5
            @Override // com.bigkoo.pickerview.p113d.AbstractC3512g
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
        }).m60262a(new boolean[]{true, true, true, false, false, false}).m60260b(this.mContext.getString(C14375R.string.fq_btn_cancel)).m60267a(this.mContext.getString(C14375R.string.fq_done)).m60254d(true).m60256c(false).m60251f(ContextCompat.getColor(this.mContext, C14375R.color.fq_text_black)).m60261b(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorPrimary)).m60258c(ContextCompat.getColor(this.mContext, C14375R.color.fq_text_black)).m60253e(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite)).m60255d(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite)).m60247i(20).m60265a(calendar).m60264a(calendar2, calendar3).m60266a("年", "月", "日", "时", "分", "秒").m60276a();
        if (C3671d.m58680d()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.pvTime.m60189j().getLayoutParams();
            layoutParams.bottomMargin = C3671d.m58687c();
            this.pvTime.m60189j().setLayoutParams(layoutParams);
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
        String[] split = str.split(C16737c.f52603s);
        this.tvCalendar.setText(String.format("%s年%s月%s日", split[0], split[1], split[2]));
        this.tvCalendarProps.setText(String.format("%s年%s月%s日", split[0], split[1], split[2]));
        this.currentDate = DateUtils.getCalendarFormat(str).getTime();
        this.pvTime.m60168a(DateUtils.getCalendarFormat(str));
    }
}
