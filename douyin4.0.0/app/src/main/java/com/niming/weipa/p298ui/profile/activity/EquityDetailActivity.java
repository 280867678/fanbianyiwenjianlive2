package com.niming.weipa.p298ui.profile.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.niming.weipa.base.BaseActivity;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.profile.activity.EquityDetailActivity */
/* loaded from: classes2.dex */
public class EquityDetailActivity extends BaseActivity {
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_equity_detail;
    }

    /* renamed from: a */
    public static void m8531a(Context context) {
        context.startActivity(new Intent(context, EquityDetailActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        m8532a();
    }

    /* renamed from: a */
    private void m8532a() {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}
