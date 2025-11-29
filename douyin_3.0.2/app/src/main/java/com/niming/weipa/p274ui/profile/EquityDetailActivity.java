package com.niming.weipa.p274ui.profile;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.lili.dwalulu.R;
import com.niming.weipa.base.BaseActivity;

/* renamed from: com.niming.weipa.ui.profile.EquityDetailActivity */
/* loaded from: classes2.dex */
public class EquityDetailActivity extends BaseActivity {
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_equity_detail;
    }

    /* renamed from: a */
    public static void m7560a(Context context) {
        context.startActivity(new Intent(context, EquityDetailActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        m7561a();
    }

    /* renamed from: a */
    private void m7561a() {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}
