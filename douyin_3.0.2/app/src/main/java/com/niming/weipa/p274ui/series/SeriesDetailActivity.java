package com.niming.weipa.p274ui.series;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.lili.dwalulu.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.SeriesType;

/* renamed from: com.niming.weipa.ui.series.SeriesDetailActivity */
/* loaded from: classes2.dex */
public class SeriesDetailActivity extends BaseActivity {

    /* renamed from: a */
    private SeriesType f28662a;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_series_detail;
    }

    /* renamed from: a */
    public static void m6881a(Context context, SeriesType seriesType) {
        Intent intent = new Intent(context, SeriesDetailActivity.class);
        intent.putExtra("seriesType", seriesType);
        context.startActivity(intent);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f28662a = (SeriesType) getIntent().getSerializableExtra("seriesType");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        SeriesDetailFragment a = SeriesDetailFragment.m6880a(this.f28662a);
        getSupportFragmentManager().mo33999a().m33850a(R.id.fl_content, a, a.getClass().getSimpleName()).mo33825h();
    }
}
