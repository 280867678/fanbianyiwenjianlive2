package com.one.cucumber.p292ui.vip;

import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.FeedbackQABean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10624ag;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.vip.VipRcgFragment */
/* loaded from: classes4.dex */
public class VipRcgFragment extends BaseRecyclerViewFragment {

    /* renamed from: b */
    private static final int f35981b = 5;

    /* renamed from: a */
    private Gloading.Holder f35982a;

    /* renamed from: c */
    private int f35983c = 1;

    /* renamed from: d */
    private int f35984d = 20;

    /* renamed from: e */
    private int f35985e = 0;

    /* renamed from: f */
    private boolean f35986f = false;

    /* renamed from: g */
    private ArrayList<FeedbackQABean> f35987g;

    /* renamed from: h */
    private BaseQuickAdapter<FeedbackQABean, BaseViewHolder> f35988h;

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: a */
    public static VipRcgFragment m36791a() {
        return new VipRcgFragment();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.refreshLayout = (SmartRefreshLayout) onCreateView.findViewById(C8607R.C8610id.refreshLayout);
        this.f35987g = new ArrayList<>();
        this.f35988h = new BaseQuickAdapter<FeedbackQABean, BaseViewHolder>(C8607R.C8611layout.item_vip_recharge, this.f35987g) { // from class: com.one.cucumber.ui.vip.VipRcgFragment.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, FeedbackQABean feedbackQABean) {
                baseViewHolder.setText(C8607R.C8610id.tv_q, feedbackQABean.getTitle());
                baseViewHolder.setText(C8607R.C8610id.tv_a, feedbackQABean.getContent());
            }
        };
        this.recyclerView.setAdapter(this.f35988h);
        this.f35982a = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.ui.vip.VipRcgFragment.2
            @Override // java.lang.Runnable
            public void run() {
                VipRcgFragment.this.refresh();
            }
        });
        this.f35982a.showLoading();
        return this.f35982a.getWrapper();
    }

    /* renamed from: a */
    public void m36790a(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29150aS);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ShortVideoSecondLevelActivity.f35061e, i);
            jSONObject.put(RequestParams.PAGE_SIZE, i2);
            jSONObject.put("type", 2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 5, new TypeToken<ArrayList<FeedbackQABean>>() { // from class: com.one.cucumber.ui.vip.VipRcgFragment.3
        }.getType()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f35983c = 1;
        this.f35986f = false;
        m36790a(this.f35983c, this.f35984d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f35983c;
        if (i < this.f35985e) {
            this.f35983c = i + 1;
            this.f35986f = true;
            m36790a(this.f35983c, this.f35984d);
            return;
        }
        this.refreshLayout.mo33363d();
    }

    /* renamed from: a */
    public void m36789a(ArrayList<FeedbackQABean> arrayList) {
        this.refreshLayout.mo33366c();
        this.refreshLayout.mo33363d();
        if (this.f35986f) {
            if (arrayList != null && !arrayList.isEmpty()) {
                C10624ag.m36660a("jinmu", "FeedbackQABean,Success2");
                this.f35987g.addAll(arrayList);
                this.f35982a.showLoadSuccess();
            }
            this.f35986f = false;
        } else {
            this.f35987g.clear();
            if (arrayList == null || arrayList.isEmpty()) {
                C10624ag.m36660a("jinmu", "FeedbackQABean,Success4");
                this.f35982a.showEmpty();
            } else {
                this.f35987g.addAll(arrayList);
                C10624ag.m36660a("jinmu", "FeedbackQABean,Success3");
                this.f35982a.showLoadSuccess();
            }
        }
        this.f35988h.notifyDataSetChanged();
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        C10624ag.m36660a("jinmu", "FeedbackQABean,Failed");
        if (this.f35983c == 1) {
            this.refreshLayout.mo33366c();
            this.refreshLayout.mo33368b(false);
            this.f35982a.showNetError();
        } else {
            this.refreshLayout.mo33363d();
        }
        return super.handleResponseError(message);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        this.f35982a.showLoadSuccess();
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 5) {
            this.f35985e = baseModel.pageSize;
            C10624ag.m36660a("jinmu", "FeedbackQABean,Rsuccess1");
            m36789a((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_vip_re_charge;
    }
}
