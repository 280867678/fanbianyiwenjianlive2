package com.niming.weipa.p274ui.series.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.C1699ax;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.framework.widget.XTextView;
import com.niming.weipa.model.SeriesType;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p274ui.series.SeriesDetailActivity;
import com.niming.weipa.utils.NumericFormatUtils;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: com.niming.weipa.ui.series.widget.SeriesItemView */
/* loaded from: classes2.dex */
public class SeriesItemView extends BaseView<SeriesType> {

    /* renamed from: a */
    private XTextView f28690a;

    /* renamed from: b */
    private ImageView f28691b;

    /* renamed from: c */
    private TextView f28692c;

    /* renamed from: d */
    private TextView f28693d;

    /* renamed from: e */
    private TextView f28694e;

    /* renamed from: f */
    private int f28695f;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_series;
    }

    public SeriesItemView(Context context) {
        super(context);
    }

    public SeriesItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SeriesItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setPosition(int i) {
        this.f28695f = i;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f28690a = (XTextView) findViewById(R.id.tv_title);
        this.f28691b = (ImageView) findViewById(R.id.iv_cover);
        this.f28692c = (TextView) findViewById(R.id.tv_like_num);
        this.f28693d = (TextView) findViewById(R.id.tv_qi_shu);
        this.f28694e = (TextView) findViewById(R.id.tv_date);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f28690a.setText(((SeriesType) this.data).getViewKeyTitle());
        ImageLoaderUtils.m9143f(this.context.getApplicationContext(), ((SeriesType) this.data).getCover(), this.f28691b);
        this.f28692c.setText(NumericFormatUtils.m6498a(((SeriesType) this.data).getRecommend()));
        this.f28693d.setText(String.format("第%1$d期", Integer.valueOf(this.f28695f + 1)));
        this.f28694e.setText(C1699ax.m26688a(((SeriesType) this.data).getUpdatedAt(), new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())));
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        SeriesDetailActivity.m6881a(this.context, (SeriesType) this.data);
    }
}
