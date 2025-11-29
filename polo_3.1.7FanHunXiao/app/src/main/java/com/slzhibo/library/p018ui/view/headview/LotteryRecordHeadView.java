package com.slzhibo.library.p018ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p018ui.view.headview.LotteryRecordHeadView;
import com.slzhibo.library.utils.AppUtils;
import java.util.Calendar;
import java.util.Date;
import p067e.p099b.p100a.p102b.BarUtils;
import p067e.p304t.p305a.p316h.p328f.p352k.p414x.p416b.TimePickerBuilder;
import p067e.p304t.p305a.p316h.p328f.p352k.p414x.p418d.OnTimeSelectListener;
import p067e.p304t.p305a.p316h.p328f.p352k.p414x.p422h.TimePickerView;
import p067e.p304t.p305a.p432i.C5991i;

/* renamed from: com.slzhibo.library.ui.view.headview.LotteryRecordHeadView */
/* loaded from: classes2.dex */
public class LotteryRecordHeadView extends LinearLayout {

    /* renamed from: b */
    public Context f7876b;

    /* renamed from: c */
    public TextView f7877c;

    /* renamed from: d */
    public TimePickerView f7878d;

    /* renamed from: e */
    public AbstractC2817b f7879e;

    /* renamed from: com.slzhibo.library.ui.view.headview.LotteryRecordHeadView$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2816a implements View.OnClickListener {
        public View$OnClickListenerC2816a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryRecordHeadView.this.f7878d != null) {
                LotteryRecordHeadView.this.f7878d.m1903n();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.headview.LotteryRecordHeadView$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2817b {
        /* renamed from: a */
        void mo3416a(Date date);
    }

    public LotteryRecordHeadView(Context context) {
        super(context);
        m14514a(context);
    }

    public void setOnDateSelectedListener(AbstractC2817b bVar) {
        this.f7879e = bVar;
    }

    /* renamed from: a */
    public final void m14514a(Context context) {
        this.f7876b = context;
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_lottery_record, this);
        this.f7877c = (TextView) findViewById(R$id.tv_date);
        m14516a();
        setOnClickListener(new View$OnClickListenerC2816a());
    }

    public LotteryRecordHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m14514a(context);
    }

    /* renamed from: a */
    public final void m14516a() {
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(2017, 0, 1);
        Calendar instance3 = Calendar.getInstance();
        instance3.set(2030, 11, 1);
        this.f7877c.setText(C5991i.m1480c("yyyy年MM月dd日"));
        TimePickerBuilder bVar = new TimePickerBuilder(this.f7876b, new OnTimeSelectListener() { // from class: e.t.a.h.f.e.e
            @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p418d.OnTimeSelectListener
            /* renamed from: a */
            public final void mo1937a(Date date, View view) {
                LotteryRecordHeadView.this.m14512a(date, view);
            }
        });
        bVar.m1953a(new boolean[]{true, true, true, false, false, false});
        bVar.m1958a(this.f7876b.getString(R$string.fq_btn_cancel));
        bVar.m1951b(this.f7876b.getString(R$string.fq_done));
        bVar.m1947c(true);
        bVar.m1954a(false);
        bVar.m1944f(ContextCompat.getColor(this.f7876b, R$color.fq_text_black));
        bVar.m1946d(ContextCompat.getColor(this.f7876b, R$color.fq_colorRed));
        bVar.m1952b(ContextCompat.getColor(this.f7876b, R$color.fq_text_black));
        bVar.m1945e(ContextCompat.getColor(this.f7876b, R$color.fq_colorWhite));
        bVar.m1959a(ContextCompat.getColor(this.f7876b, R$color.fq_colorWhite));
        bVar.m1949c(20);
        bVar.m1956a(instance);
        bVar.m1955a(instance2, instance3);
        bVar.m1957a(m14515a(0), m14515a(1), m14515a(2), m14515a(3), m14515a(4), m14515a(5));
        bVar.m1950b(true);
        this.f7878d = bVar.m1960a();
        if (BarUtils.m10409b()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f7878d.m1911e().getLayoutParams();
            layoutParams.bottomMargin = BarUtils.m10412a();
            this.f7878d.m1911e().setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m14512a(Date date, View view) {
        this.f7877c.setText(C5991i.m1489a(date, "yyyy年MM月dd日"));
        AbstractC2817b bVar = this.f7879e;
        if (bVar != null) {
            bVar.mo3416a(date);
        }
    }

    /* renamed from: a */
    public final String m14515a(int i) {
        return AppUtils.getTimePickerTimeLabel(this.f7876b, i);
    }
}
