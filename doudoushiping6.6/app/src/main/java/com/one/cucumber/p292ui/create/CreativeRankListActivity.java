package com.one.cucumber.p292ui.create;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.CreativeRankListAdapter;
import com.one.cucumber.base.BaseCommonActivity;
import com.one.cucumber.entity.CreativeCenterRankItemBean;
import com.one.cucumber.widget.CommonTitleBar;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: com.one.cucumber.ui.create.CreativeRankListActivity */
/* loaded from: classes4.dex */
public class CreativeRankListActivity extends BaseCommonActivity {
    /* renamed from: a */
    public static void m39961a(@AbstractC0208af Context context, int i, ArrayList<CreativeCenterRankItemBean> arrayList) {
        Intent intent = new Intent(context, CreativeRankListActivity.class);
        intent.putExtra("type", i);
        intent.putParcelableArrayListExtra("bean", arrayList);
        context.startActivity(intent);
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected int mo38011a() {
        return C8607R.C8611layout.activity_refresh_list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    public void mo38006a(@AbstractC0209ag Bundle bundle) {
        super.mo38006a(bundle);
        m41517m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: b */
    public void mo38003b() {
        super.mo38003b();
        CommonTitleBar commonTitleBar = (CommonTitleBar) findViewById(C8607R.C8610id.title_bar);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) findViewById(C8607R.C8610id.refresh_layout);
        RecyclerView recyclerView = (RecyclerView) findViewById(C8607R.C8610id.recycler_list);
        smartRefreshLayout.mo33364c(false);
        smartRefreshLayout.mo33368b(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.ui.create.CreativeRankListActivity.1

            /* renamed from: b */
            private final int f31705b;

            {
                this.f31705b = CreativeRankListActivity.this.getResources().getDimensionPixelOffset(C8607R.dimen.dp_10);
            }

            @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                int i = this.f31705b;
                rect.top = i;
                rect.bottom = i;
            }
        });
        CreativeRankListAdapter creativeRankListAdapter = new CreativeRankListAdapter();
        recyclerView.setAdapter(creativeRankListAdapter);
        Intent intent = getIntent();
        int intExtra = intent.getIntExtra("type", 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("bean");
        creativeRankListAdapter.m41885c(intExtra);
        creativeRankListAdapter.mo40618a((Collection) parcelableArrayListExtra);
        if (intExtra == 1) {
            commonTitleBar.setTitle(C8607R.string.creative_center_rank2);
        } else if (intExtra == 2) {
            commonTitleBar.setTitle(C8607R.string.creative_center_rank3);
        } else if (intExtra != 3) {
            commonTitleBar.setTitle(C8607R.string.creative_center_rank1);
        } else {
            commonTitleBar.setTitle(C8607R.string.creative_center_rank4);
        }
    }
}
