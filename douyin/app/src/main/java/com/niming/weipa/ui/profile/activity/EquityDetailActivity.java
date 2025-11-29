package com.niming.weipa.ui.profile.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.niming.weipa.base.BaseActivity;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class EquityDetailActivity extends BaseActivity {
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;

    public static void a(Context context) {
        context.startActivity(new Intent(context, EquityDetailActivity.class));
    }

    private void b() {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_equity_detail;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(Bundle bundle) {
        super.initView(bundle);
        b();
    }
}
