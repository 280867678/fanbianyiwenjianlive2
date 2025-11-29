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
import com.tomatolive.library.http.RequestParams;
import java.util.Collection;

/* renamed from: com.one.cucumber.ui.mine.VCoinDetailActivity */
/* loaded from: classes4.dex */
public class VCoinDetailActivity extends BaseRecyclerViewActivity {

    /* renamed from: h */
    private BaseQuickAdapter<VRecordBean, BaseViewHolder> f33566h;

    /* renamed from: i */
    private Gloading.Holder f33567i;

    /* renamed from: j */
    private int f33568j = 1;

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: b */
    static /* synthetic */ int m38556b(VCoinDetailActivity vCoinDetailActivity) {
        int i = vCoinDetailActivity.f33568j;
        vCoinDetailActivity.f33568j = i + 1;
        return i;
    }

    /* renamed from: a */
    public static void m38558a(Context context) {
        context.startActivity(new Intent(context, VCoinDetailActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f30799f.setLayoutManager(new LinearLayoutManager(this, 1, false) { // from class: com.one.cucumber.ui.mine.VCoinDetailActivity.1
            @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
            public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
                try {
                    super.onLayoutChildren(recycler, state);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        this.f33566h = new BaseQuickAdapter<VRecordBean, BaseViewHolder>(C8607R.C8611layout.item_v_detail) { // from class: com.one.cucumber.ui.mine.VCoinDetailActivity.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, VRecordBean vRecordBean) {
                baseViewHolder.setText(C8607R.C8610id.tv_title, vRecordBean.getDescs());
                baseViewHolder.setText(C8607R.C8610id.tv_time, vRecordBean.getGmtCreate());
                baseViewHolder.setText(C8607R.C8610id.tv_count, vRecordBean.getVcoinNum());
            }
        };
        this.f30799f.setAdapter(this.f33566h);
        this.f33567i = Gloading.inject(this.f30798e).withRetry(new Runnable() { // from class: com.one.cucumber.ui.mine.-$$Lambda$EDmin16DwXztqQCH9C8oD7BabN8
            @Override // java.lang.Runnable
            public final void run() {
                VCoinDetailActivity.this.mo36794c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity
    /* renamed from: c */
    public void mo36794c() {
        super.mo36794c();
        this.f33568j = 1;
        this.f30798e.mo33371b();
        this.f33566h.getData().clear();
        this.f33567i.showLoading();
        m38553e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity
    /* renamed from: d */
    public void mo36793d() {
        super.mo36793d();
        m38553e();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_v_coin_detail;
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.iv_back) {
            finish();
        }
    }

    /* renamed from: e */
    private void m38553e() {
        C8940b.m41306a(C8915i.f29287cx, VRecordBean.class).m41245c(2).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f33568j)).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41253a(new RequestCallback<VRecordBean>() { // from class: com.one.cucumber.ui.mine.VCoinDetailActivity.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<VRecordBean> baseModel2, boolean z) {
                VCoinDetailActivity.this.f33567i.showLoadSuccess();
                VCoinDetailActivity.m38556b(VCoinDetailActivity.this);
                if (baseModel2.pageNo >= baseModel2.pageCount) {
                    VCoinDetailActivity.this.f30798e.mo33355f();
                }
                VCoinDetailActivity.this.f33566h.addData((Collection) baseModel2.dataList);
                VCoinDetailActivity.this.f33566h.notifyDataSetChanged();
                if (VCoinDetailActivity.this.f33566h.getData().size() <= 0) {
                    VCoinDetailActivity.this.f33567i.showEmpty();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<VRecordBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (VCoinDetailActivity.this.f33566h.getData().size() <= 0) {
                    VCoinDetailActivity.this.f33567i.showNetError();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                VCoinDetailActivity.this.f30798e.mo33366c();
                VCoinDetailActivity.this.f30798e.mo33363d();
            }
        });
    }
}
