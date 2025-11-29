package com.tomatolive.library.p400ui.view.headview;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bigkoo.pickerview.p111b.C3504b;
import com.bigkoo.pickerview.p113d.AbstractC3512g;
import com.bigkoo.pickerview.p115f.View$OnClickListenerC3524c;
import com.blankj.utilcode.util.C3671d;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.utils.DateUtils;
import java.util.Calendar;
import java.util.Date;

/* renamed from: com.tomatolive.library.ui.view.headview.LotteryRecordHeadView */
/* loaded from: classes5.dex */
public class LotteryRecordHeadView extends LinearLayout {
    private Context mContext;
    private OnDateSelectedListener onDateSelectedListener;
    private View$OnClickListenerC3524c pvTime;
    private TextView tvCalendar;

    /* renamed from: com.tomatolive.library.ui.view.headview.LotteryRecordHeadView$OnDateSelectedListener */
    /* loaded from: classes5.dex */
    public interface OnDateSelectedListener {
        void onDateSelected(Date date);
    }

    public LotteryRecordHeadView(Context context) {
        super(context);
        initView(context);
    }

    public LotteryRecordHeadView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        this.mContext = context;
        inflate(context, C14375R.C14379layout.fq_layout_head_view_lottery_record, this);
        this.tvCalendar = (TextView) findViewById(C14375R.C14378id.tv_date);
        initTimePickerView();
        setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.headview.LotteryRecordHeadView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (LotteryRecordHeadView.this.pvTime != null) {
                    LotteryRecordHeadView.this.pvTime.m60195d();
                }
            }
        });
    }

    private void initTimePickerView() {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(2017, 0, 1);
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(2030, 11, 1);
        this.tvCalendar.setText(DateUtils.getCurrentDateTime(DateUtils.C_DATE_PATTON_DATE_CHINA_2));
        this.pvTime = new C3504b(this.mContext, new AbstractC3512g() { // from class: com.tomatolive.library.ui.view.headview.-$$Lambda$LotteryRecordHeadView$xYz8kz1kp2-v99vf6B8A1aMyF8g
            @Override // com.bigkoo.pickerview.p113d.AbstractC3512g
            public final void onTimeSelect(Date date, View view) {
                LotteryRecordHeadView.this.lambda$initTimePickerView$0$LotteryRecordHeadView(date, view);
            }
        }).m60262a(new boolean[]{true, true, true, false, false, false}).m60260b(this.mContext.getString(C14375R.string.fq_btn_cancel)).m60267a(this.mContext.getString(C14375R.string.fq_done)).m60254d(true).m60256c(false).m60251f(ContextCompat.getColor(this.mContext, C14375R.color.fq_text_black)).m60261b(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorPrimary)).m60258c(ContextCompat.getColor(this.mContext, C14375R.color.fq_text_black)).m60253e(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite)).m60255d(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite)).m60247i(20).m60265a(calendar).m60264a(calendar2, calendar3).m60266a("年", "月", "日", "时", "分", "秒").m60263a(true).m60276a();
        if (C3671d.m58680d()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.pvTime.m60189j().getLayoutParams();
            layoutParams.bottomMargin = C3671d.m58687c();
            this.pvTime.m60189j().setLayoutParams(layoutParams);
        }
    }

    public /* synthetic */ void lambda$initTimePickerView$0$LotteryRecordHeadView(Date date, View view) {
        this.tvCalendar.setText(DateUtils.dateToString(date, DateUtils.C_DATE_PATTON_DATE_CHINA_2));
        OnDateSelectedListener onDateSelectedListener = this.onDateSelectedListener;
        if (onDateSelectedListener != null) {
            onDateSelectedListener.onDateSelected(date);
        }
    }

    public void setOnDateSelectedListener(OnDateSelectedListener onDateSelectedListener) {
        this.onDateSelectedListener = onDateSelectedListener;
    }
}
