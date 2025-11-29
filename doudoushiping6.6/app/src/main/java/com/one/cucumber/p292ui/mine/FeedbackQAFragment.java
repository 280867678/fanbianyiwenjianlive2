package com.one.cucumber.p292ui.mine;

import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.FeedbackQABean;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.mine.FeedbackQAFragment */
/* loaded from: classes4.dex */
public class FeedbackQAFragment extends BaseRecyclerViewFragment {

    /* renamed from: f */
    private static final int f33136f = 5;

    /* renamed from: a */
    SmartRefreshLayout f33137a;

    /* renamed from: b */
    RelativeLayout f33138b;

    /* renamed from: c */
    TextView f33139c;

    /* renamed from: d */
    TextView f33140d;

    /* renamed from: e */
    TextView f33141e;

    /* renamed from: g */
    private View f33142g;

    /* renamed from: h */
    private List<FeedbackQABean> f33143h;

    /* renamed from: i */
    private BaseQuickAdapter<FeedbackQABean, BaseViewHolder> f33144i;

    /* renamed from: j */
    private int f33145j = 1;

    /* renamed from: k */
    private int f33146k = 10;

    /* renamed from: l */
    private int f33147l = 0;

    /* renamed from: m */
    private boolean f33148m = false;

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f33142g = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f33143h = new ArrayList();
        this.f33144i = new BaseQuickAdapter<FeedbackQABean, BaseViewHolder>(C8607R.C8611layout.item_feedback_qa, this.f33143h) { // from class: com.one.cucumber.ui.mine.FeedbackQAFragment.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, FeedbackQABean feedbackQABean) {
                baseViewHolder.setText(C8607R.C8610id.tv_q, feedbackQABean.getTitle());
                baseViewHolder.setText(C8607R.C8610id.tv_a, feedbackQABean.getContent());
            }
        };
        this.recyclerView.setAdapter(this.f33144i);
        this.f33137a.mo33349h();
        return this.f33142g;
    }

    /* renamed from: a */
    public void m38917a(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29150aS);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ShortVideoSecondLevelActivity.f35061e, i);
            jSONObject.put(RequestParams.PAGE_SIZE, i2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 5, new TypeToken<ArrayList<FeedbackQABean>>() { // from class: com.one.cucumber.ui.mine.FeedbackQAFragment.2
        }.getType()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f33145j = 1;
        this.f33148m = false;
        m38917a(this.f33145j, this.f33146k);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f33145j;
        if (i < this.f33147l) {
            this.f33145j = i + 1;
            this.f33148m = true;
            m38917a(this.f33145j, this.f33146k);
            return;
        }
        this.f33137a.mo33363d();
    }

    /* renamed from: a */
    public void m38916a(ArrayList<FeedbackQABean> arrayList) {
        this.f33137a.mo33366c();
        this.f33137a.mo33363d();
        if (this.f33148m) {
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f33143h.addAll(arrayList);
            }
            this.f33148m = false;
        } else {
            this.f33143h.clear();
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f33143h.addAll(arrayList);
            }
        }
        this.f33144i.notifyDataSetChanged();
        List<FeedbackQABean> list = this.f33143h;
        if (list == null || list.size() == 0) {
            this.f33138b.setVisibility(0);
            this.f33139c.setText("您的宝贵意见将是我们改进的源泉");
            return;
        }
        this.f33138b.setVisibility(8);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 5) {
            this.f33147l = baseModel.pageSize;
            m38916a((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_feedback_qa;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33137a = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f33138b = (RelativeLayout) findViewById(C8607R.C8610id.search_empty_view);
        this.f33139c = (TextView) findViewById(C8607R.C8610id.search_label_top);
        this.f33140d = (TextView) findViewById(C8607R.C8610id.search_label_bottom);
        this.f33141e = (TextView) findViewById(C8607R.C8610id.search_label_bottom_right);
    }
}
