package com.one.cucumber.p292ui.main;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.FeedbackQABean;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.main.IncomeHelpFragment */
/* loaded from: classes4.dex */
public class IncomeHelpFragment extends BaseRecyclerViewFragment {

    /* renamed from: a */
    private List<FeedbackQABean> f32448a;

    /* renamed from: b */
    private BaseQuickAdapter<FeedbackQABean, BaseViewHolder> f32449b;

    /* renamed from: c */
    private int f32450c = 1;

    /* renamed from: d */
    private int f32451d = 10;

    /* renamed from: e */
    private int f32452e = 0;

    /* renamed from: f */
    private boolean f32453f = false;

    /* renamed from: g */
    private Gloading.Holder f32454g;

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f32448a = new ArrayList();
        this.f32449b = new BaseQuickAdapter<FeedbackQABean, BaseViewHolder>(C8607R.C8611layout.item_qa, this.f32448a) { // from class: com.one.cucumber.ui.main.IncomeHelpFragment.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, FeedbackQABean feedbackQABean) {
                baseViewHolder.setText(C8607R.C8610id.tv_q, feedbackQABean.getTitle());
                baseViewHolder.setText(C8607R.C8610id.tv_a, feedbackQABean.getContent());
            }
        };
        this.recyclerView.setAdapter(this.f32449b);
        this.f32454g = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.ui.main.IncomeHelpFragment.2
            @Override // java.lang.Runnable
            public void run() {
                IncomeHelpFragment incomeHelpFragment = IncomeHelpFragment.this;
                incomeHelpFragment.m39453a(incomeHelpFragment.pageNo, IncomeHelpFragment.this.f32451d);
            }
        });
        m39453a(this.pageNo, this.f32451d);
        return this.f32454g.getWrapper();
    }

    /* renamed from: a */
    public void m39453a(int i, int i2) {
        this.f32454g.showLoading();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ShortVideoSecondLevelActivity.f35061e, i);
            jSONObject.put(RequestParams.PAGE_SIZE, i2);
            jSONObject.put("type", 3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C9314l.m40420a(this.mContext, C8915i.f29150aS, new TypeToken<HttpResult<ArrayList<FeedbackQABean>>>() { // from class: com.one.cucumber.ui.main.IncomeHelpFragment.4
        }.getType(), true, jSONObject, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<FeedbackQABean>>() { // from class: com.one.cucumber.ui.main.IncomeHelpFragment.3
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<FeedbackQABean>> httpResult) {
                m39439c(httpResult);
            }

            /* renamed from: c */
            private void m39439c(HttpResult<ArrayList<FeedbackQABean>> httpResult) {
                IncomeHelpFragment.this.f32452e = httpResult.pageCount;
                IncomeHelpFragment.this.refreshLayout.mo33363d();
                IncomeHelpFragment.this.refreshLayout.mo33366c();
                if (IncomeHelpFragment.this.f32450c == IncomeHelpFragment.this.f32452e) {
                    IncomeHelpFragment.this.refreshLayout.mo33355f();
                    IncomeHelpFragment.this.refreshLayout.mo33328t(true);
                }
                IncomeHelpFragment.this.f32454g.showLoadSuccess();
                IncomeHelpFragment.this.m39449a(httpResult.data);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                IncomeHelpFragment.this.f32454g.showNetError();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<FeedbackQABean>> httpResult) {
                m39439c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                IncomeHelpFragment.this.f32454g.showNetError();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39449a(ArrayList<FeedbackQABean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            if (this.f32450c == 1) {
                this.f32449b.getData().clear();
            }
            this.f32449b.addData(arrayList);
        } else if (this.f32450c == 1) {
            this.refreshLayout.mo33328t(false);
            this.refreshLayout.mo33368b(false);
            this.f32454g.showEmpty();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f32450c = 1;
        this.f32453f = false;
        m39453a(this.f32450c, this.f32451d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f32450c;
        if (i < this.f32452e) {
            this.f32450c = i + 1;
            this.f32453f = true;
            m39453a(this.f32450c, this.f32451d);
            return;
        }
        this.refreshLayout.mo33363d();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.layout_recyclerview;
    }
}
