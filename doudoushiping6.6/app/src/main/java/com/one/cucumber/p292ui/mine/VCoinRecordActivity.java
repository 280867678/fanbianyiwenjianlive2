package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.VRecordBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewActivity;
import com.one.cucumber.widget.GridItemDecoration;
import com.tomatolive.library.http.RequestParams;
import java.util.Collection;

/* renamed from: com.one.cucumber.ui.mine.VCoinRecordActivity */
/* loaded from: classes4.dex */
public class VCoinRecordActivity extends BaseRecyclerViewActivity {

    /* renamed from: h */
    private BaseQuickAdapter<VRecordBean, BaseViewHolder> f33572h;

    /* renamed from: i */
    private Gloading.Holder f33573i;

    /* renamed from: j */
    private int f33574j = 1;

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: b */
    static /* synthetic */ int m38547b(VCoinRecordActivity vCoinRecordActivity) {
        int i = vCoinRecordActivity.f33574j;
        vCoinRecordActivity.f33574j = i + 1;
        return i;
    }

    /* renamed from: a */
    public static void m38549a(Context context) {
        context.startActivity(new Intent(context, VCoinRecordActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f30799f.setLayoutManager(new LinearLayoutManager(this, 1, false) { // from class: com.one.cucumber.ui.mine.VCoinRecordActivity.1
            @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
            public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
                try {
                    super.onLayoutChildren(recycler, state);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        this.f33572h = new BaseQuickAdapter<VRecordBean, BaseViewHolder>(C8607R.C8611layout.item_v_record) { // from class: com.one.cucumber.ui.mine.VCoinRecordActivity.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, VRecordBean vRecordBean) {
                baseViewHolder.setText(C8607R.C8610id.tv_title, vRecordBean.getDescs());
                baseViewHolder.setText(C8607R.C8610id.tv_time, vRecordBean.getGmtCreate());
                baseViewHolder.setText(C8607R.C8610id.tv_count, vRecordBean.getVcoinNum());
            }
        };
        this.f30799f.setAdapter(this.f33572h);
        this.f30799f.addItemDecoration(new GridItemDecoration.C10933a(this).m35328d(C8607R.dimen.dimen_20).m35329c(C8607R.dimen.dimen_1).m35333a(C8607R.color.background).m35335a());
        this.f33573i = Gloading.inject(this.f30798e).withRetry(new Runnable() { // from class: com.one.cucumber.ui.mine.-$$Lambda$rCDjDqUIIfS3zHUsu4UXIzcvcsM
            @Override // java.lang.Runnable
            public final void run() {
                VCoinRecordActivity.this.mo36794c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity
    /* renamed from: c */
    public void mo36794c() {
        super.mo36794c();
        this.f33574j = 1;
        this.f30798e.mo33371b();
        this.f33572h.getData().clear();
        this.f33573i.showLoading();
        m38544e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity
    /* renamed from: d */
    public void mo36793d() {
        super.mo36793d();
        m38544e();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_v_coin_record;
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.iv_back) {
            finish();
        }
    }

    /* renamed from: e */
    private void m38544e() {
        C8940b.m41306a(C8915i.f29287cx, VRecordBean.class).m41245c(2).m41250a("recordType", (Object) 1).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f33574j)).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41253a(new RequestCallback<VRecordBean>() { // from class: com.one.cucumber.ui.mine.VCoinRecordActivity.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<VRecordBean> baseModel2, boolean z) {
                VCoinRecordActivity.this.f33573i.showLoadSuccess();
                VCoinRecordActivity.m38547b(VCoinRecordActivity.this);
                if (baseModel2.pageNo >= baseModel2.pageCount) {
                    VCoinRecordActivity.this.f30798e.mo33355f();
                }
                VCoinRecordActivity.this.f33572h.addData((Collection) baseModel2.dataList);
                VCoinRecordActivity.this.f33572h.notifyDataSetChanged();
                if (VCoinRecordActivity.this.f33572h.getData().size() <= 0) {
                    VCoinRecordActivity.this.f33573i.showEmpty();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<VRecordBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (VCoinRecordActivity.this.f33572h.getData().size() <= 0) {
                    VCoinRecordActivity.this.f33573i.showNetError();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                VCoinRecordActivity.this.f30798e.mo33366c();
                VCoinRecordActivity.this.f30798e.mo33363d();
            }
        });
    }
}
