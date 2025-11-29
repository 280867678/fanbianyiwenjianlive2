package com.niming.weipa.p298ui.vip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.LogVipOrderModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.vip.p313a.BuyVipAdapter;
import com.niming.weipa.update.UploadProofDialogFragment;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.vip.VipBuyRecordActivity */
/* loaded from: classes2.dex */
public class VipBuyRecordActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f32246a = "type_vip";

    /* renamed from: b */
    public static final String f32247b = "type_game";

    /* renamed from: c */
    private BuyVipAdapter f32248c;

    /* renamed from: d */
    private String f32249d = f32246a;

    /* renamed from: e */
    private AbsHttpCallback f32250e = new AbsHttpCallback() { // from class: com.niming.weipa.ui.vip.VipBuyRecordActivity.3
        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getDataStr("data"), LogVipOrderModel.DataBean.class);
                if (VipBuyRecordActivity.this.currentPage == 1) {
                    VipBuyRecordActivity.this.f32248c.replaceAll(b);
                } else {
                    VipBuyRecordActivity.this.f32248c.addAll(b);
                    if (ObjectUtils.m30709a((Collection) b)) {
                        VipBuyRecordActivity.m6966e(VipBuyRecordActivity.this);
                    }
                }
            }
            if (VipBuyRecordActivity.this.refreshLayout != null) {
                VipBuyRecordActivity.this.refreshLayout.mo5826q();
                VipBuyRecordActivity.this.refreshLayout.mo5828p();
            }
            VipBuyRecordActivity.this.setStatusComplete();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            VipBuyRecordActivity.this.setStatusComplete();
        }
    };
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
    static /* synthetic */ int m6970b(VipBuyRecordActivity vipBuyRecordActivity) {
        int i = vipBuyRecordActivity.currentPage;
        vipBuyRecordActivity.currentPage = i + 1;
        return i;
    }

    /* renamed from: e */
    static /* synthetic */ int m6966e(VipBuyRecordActivity vipBuyRecordActivity) {
        int i = vipBuyRecordActivity.currentPage;
        vipBuyRecordActivity.currentPage = i - 1;
        return i;
    }

    /* renamed from: a */
    public static void m6974a(Context context, String str) {
        Intent intent = new Intent(context, VipBuyRecordActivity.class);
        intent.putExtra("payType", str);
        context.startActivity(intent);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        this.f32249d = getIntent().getStringExtra("payType");
        initTitle(this.titleView, "充值记录");
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.activity));
        this.f32248c = new BuyVipAdapter(this.activity);
        this.recyclerView.setAdapter(this.f32248c);
        this.refreshLayout.mo5849b(new OnRefreshListener() { // from class: com.niming.weipa.ui.vip.VipBuyRecordActivity.1
            @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5809a_(@NonNull RefreshLayout jVar) {
                VipBuyRecordActivity.this.currentPage = 1;
                VipBuyRecordActivity.this.m6969c();
            }
        });
        this.refreshLayout.mo5851b(new AbstractC6691b() { // from class: com.niming.weipa.ui.vip.VipBuyRecordActivity.2
            @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
            /* renamed from: a */
            public void mo5810a(@NonNull RefreshLayout jVar) {
                VipBuyRecordActivity.m6970b(VipBuyRecordActivity.this);
                VipBuyRecordActivity.this.m6969c();
            }
        });
        setStatusLoading(this.refreshLayout);
        m6969c();
    }

    /* renamed from: a */
    private void m6975a() {
        HttpHelper2.m11293a().m11230d(this.currentPage, this.f32250e);
    }

    /* renamed from: b */
    private void m6971b() {
        HttpHelper2.m11293a().m11221e(this.currentPage, this.f32250e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m6969c() {
        char c;
        String str = this.f32249d;
        int hashCode = str.hashCode();
        if (hashCode != -675980904) {
            if (hashCode == 518973911 && str.equals(f32247b)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals(f32246a)) {
                c = 1;
            }
            c = 65535;
        }
        switch (c) {
            case 0:
                m6971b();
                return;
            case 1:
                m6975a();
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 42) {
            EventUtils.m12180c(new UploadProofDialogFragment.C6521a(42, intent));
        } else if (i == 12) {
            EventUtils.m12180c(new UploadProofDialogFragment.C6521a(12, intent));
        }
    }
}
