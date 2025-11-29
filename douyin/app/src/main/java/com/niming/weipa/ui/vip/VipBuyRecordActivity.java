package com.niming.weipa.ui.vip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.k0;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.LogVipOrderModel;
import com.niming.weipa.update.UploadProofDialogFragment;
import com.scwang.smartrefresh.layout.b.j;
import com.scwang.smartrefresh.layout.c.d;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class VipBuyRecordActivity extends BaseActivity {
    public static final String r0 = "type_vip";
    public static final String s0 = "type_game";
    private com.niming.weipa.ui.vip.b.a o0;
    private String p0 = r0;
    private com.niming.weipa.e.a q0 = new c();
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;
    @BindView(R.id.title_view)
    TitleView titleView;

    /* loaded from: classes2.dex */
    class a implements d {
        a() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public void a(@NonNull j jVar) {
            ((BaseActivity) VipBuyRecordActivity.this).currentPage = 1;
            VipBuyRecordActivity.this.c();
        }
    }

    /* loaded from: classes2.dex */
    class b implements com.scwang.smartrefresh.layout.c.b {
        b() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public void b(@NonNull j jVar) {
            VipBuyRecordActivity.b(VipBuyRecordActivity.this);
            VipBuyRecordActivity.this.c();
        }
    }

    /* loaded from: classes2.dex */
    class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            VipBuyRecordActivity.this.setStatusComplete();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List a2 = g.a(result.getDataStr("data"), LogVipOrderModel.DataBean.class);
                if (((BaseActivity) VipBuyRecordActivity.this).currentPage == 1) {
                    VipBuyRecordActivity.this.o0.replaceAll(a2);
                } else {
                    VipBuyRecordActivity.this.o0.addAll(a2);
                    if (k0.a((Collection) a2)) {
                        VipBuyRecordActivity.e(VipBuyRecordActivity.this);
                    }
                }
            }
            XRefreshLayout xRefreshLayout = VipBuyRecordActivity.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
                VipBuyRecordActivity.this.refreshLayout.b();
            }
            VipBuyRecordActivity.this.setStatusComplete();
        }
    }

    static /* synthetic */ int b(VipBuyRecordActivity vipBuyRecordActivity) {
        int i = ((BaseActivity) vipBuyRecordActivity).currentPage;
        ((BaseActivity) vipBuyRecordActivity).currentPage = i + 1;
        return i;
    }

    static /* synthetic */ int e(VipBuyRecordActivity vipBuyRecordActivity) {
        int i = ((BaseActivity) vipBuyRecordActivity).currentPage;
        ((BaseActivity) vipBuyRecordActivity).currentPage = i - 1;
        return i;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.acticity_common_list;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(Bundle bundle) {
        super.initView(bundle);
        this.p0 = getIntent().getStringExtra("payType");
        initTitle(this.titleView, "充值记录");
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.activity));
        this.o0 = new com.niming.weipa.ui.vip.b.a(this.activity);
        this.recyclerView.setAdapter(this.o0);
        this.refreshLayout.a((d) new a());
        this.refreshLayout.a((com.scwang.smartrefresh.layout.c.b) new b());
        setStatusLoading(this.refreshLayout);
        c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 42) {
            com.niming.framework.b.d.b(new UploadProofDialogFragment.e(42, intent));
        } else if (i == 12) {
            com.niming.framework.b.d.b(new UploadProofDialogFragment.e(12, intent));
        }
    }

    private void b() {
        com.niming.weipa.e.c.b().j(((BaseActivity) this).currentPage, this.q0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        char c2;
        String str = this.p0;
        int hashCode = str.hashCode();
        if (hashCode != -675980904) {
            if (hashCode == 518973911 && str.equals(s0)) {
                c2 = 0;
            }
            c2 = 65535;
        } else {
            if (str.equals(r0)) {
                c2 = 1;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            b();
        } else if (c2 == 1) {
            d();
        }
    }

    private void d() {
        com.niming.weipa.e.c.b().m(((BaseActivity) this).currentPage, this.q0);
    }

    public static void a(Context context, String str) {
        Intent intent = new Intent(context, VipBuyRecordActivity.class);
        intent.putExtra("payType", str);
        context.startActivity(intent);
    }
}
