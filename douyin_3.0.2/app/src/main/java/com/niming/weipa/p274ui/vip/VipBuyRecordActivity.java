package com.niming.weipa.p274ui.vip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ObjectUtils;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.LogVipOrderModel;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.vip.p285a.BuyVipAdapter;
import com.niming.weipa.update.UploadProofDialogFragment;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.vip.VipBuyRecordActivity */
/* loaded from: classes2.dex */
public class VipBuyRecordActivity extends BaseActivity {

    /* renamed from: a */
    private BuyVipAdapter f28795a;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;
    @BindView(R.id.title_view)
    TitleView titleView;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.acticity_common_list;
    }

    /* renamed from: b */
    static /* synthetic */ int m6739b(VipBuyRecordActivity vipBuyRecordActivity) {
        int i = vipBuyRecordActivity.currentPage;
        vipBuyRecordActivity.currentPage = i + 1;
        return i;
    }

    /* renamed from: e */
    static /* synthetic */ int m6736e(VipBuyRecordActivity vipBuyRecordActivity) {
        int i = vipBuyRecordActivity.currentPage;
        vipBuyRecordActivity.currentPage = i - 1;
        return i;
    }

    /* renamed from: a */
    public static void m6742a(Context context) {
        context.startActivity(new Intent(context, VipBuyRecordActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "充值記錄");
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.activity));
        this.f28795a = new BuyVipAdapter(this.activity);
        this.recyclerView.setAdapter(this.f28795a);
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.vip.VipBuyRecordActivity.1
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(@NonNull RefreshLayout jVar) {
                VipBuyRecordActivity.this.currentPage = 1;
                VipBuyRecordActivity.this.m6743a();
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.vip.VipBuyRecordActivity.2
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(@NonNull RefreshLayout jVar) {
                VipBuyRecordActivity.m6739b(VipBuyRecordActivity.this);
                VipBuyRecordActivity.this.m6743a();
            }
        });
        setStatusLoading(this.refreshLayout);
        m6743a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6743a() {
        HttpHelper2.m8877a().m8875a(this.currentPage, new AbsHttpCallback() { // from class: com.niming.weipa.ui.vip.VipBuyRecordActivity.3
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getDataStr("data"), LogVipOrderModel.DataBean.class);
                    if (VipBuyRecordActivity.this.currentPage == 1) {
                        VipBuyRecordActivity.this.f28795a.replaceAll(b);
                    } else {
                        VipBuyRecordActivity.this.f28795a.addAll(b);
                        if (ObjectUtils.m27083a((Collection) b)) {
                            VipBuyRecordActivity.m6736e(VipBuyRecordActivity.this);
                        }
                    }
                }
                if (VipBuyRecordActivity.this.refreshLayout != null) {
                    VipBuyRecordActivity.this.refreshLayout.mo5905q();
                    VipBuyRecordActivity.this.refreshLayout.mo5907p();
                }
                VipBuyRecordActivity.this.setStatusComplete();
            }

            @Override // com.niming.weipa.p272d.AbsHttpCallback, com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
            public void onFinish() {
                super.onFinish();
                VipBuyRecordActivity.this.setStatusComplete();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 42) {
            EventUtils.m9790c(new UploadProofDialogFragment.C5484a(42, intent));
        } else if (i == 12) {
            EventUtils.m9790c(new UploadProofDialogFragment.C5484a(12, intent));
        }
    }
}
