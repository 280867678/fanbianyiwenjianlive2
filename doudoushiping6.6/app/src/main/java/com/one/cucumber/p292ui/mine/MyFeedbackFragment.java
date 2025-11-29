package com.one.cucumber.p292ui.mine;

import android.os.Bundle;
import android.os.Message;
import android.support.p022v7.widget.LinearLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.MyFeedBackAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.FeedbackBean;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.mine.MyFeedbackFragment */
/* loaded from: classes4.dex */
public class MyFeedbackFragment extends BaseRecyclerViewFragment implements MyFeedBackAdapter.AbstractC8702b {

    /* renamed from: c */
    private static final int f33207c = 5;

    /* renamed from: l */
    private static final String f33208l = "MyFeedbackFragment";

    /* renamed from: a */
    RelativeLayout f33209a;

    /* renamed from: b */
    TextView f33210b;

    /* renamed from: d */
    private View f33211d;

    /* renamed from: e */
    private List<FeedbackBean> f33212e;

    /* renamed from: f */
    private MyFeedBackAdapter f33213f;

    /* renamed from: g */
    private int f33214g = 1;

    /* renamed from: h */
    private int f33215h = 10;

    /* renamed from: i */
    private int f33216i = 0;

    /* renamed from: j */
    private boolean f33217j = false;

    /* renamed from: k */
    private AbstractC11536j f33218k;

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f33211d = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f33212e = new ArrayList();
        this.f33213f = new MyFeedBackAdapter(this.f33212e);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.recyclerView.setAdapter(this.f33213f);
        return this.f33211d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onVisibleLoad() {
        super.onVisibleLoad();
        this.f33214g = 1;
        this.f33212e.clear();
        this.f33213f.m41847b();
        m38871a(this.f33214g, this.f33215h);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f33214g = 1;
        this.f33212e.clear();
        this.f33213f.m41847b();
        m38871a(this.f33214g, this.f33215h);
    }

    /* renamed from: a */
    public void m38871a(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29172ao);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ShortVideoSecondLevelActivity.f35061e, i);
            jSONObject.put(RequestParams.PAGE_SIZE, i2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 5, new TypeToken<ArrayList<FeedbackBean>>() { // from class: com.one.cucumber.ui.mine.MyFeedbackFragment.1
        }.getType()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f33214g = 1;
        this.f33217j = false;
        m38871a(this.f33214g, this.f33215h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f33214g;
        if (i < this.f33216i) {
            this.f33214g = i + 1;
            this.f33217j = true;
            m38871a(this.f33214g, this.f33215h);
            return;
        }
        this.f33218k.mo33363d();
    }

    /* renamed from: a */
    public void m38870a(ArrayList<FeedbackBean> arrayList) {
        this.f33218k.mo33366c();
        this.f33218k.mo33363d();
        int i = 0;
        if (this.f33217j) {
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f33212e.addAll(arrayList);
            }
            this.f33217j = false;
        } else {
            this.f33212e.clear();
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f33212e.addAll(arrayList);
            }
        }
        this.f33213f.notifyDataSetChanged();
        List<FeedbackBean> list = this.f33212e;
        if (!(list == null || list.size() == 0)) {
            i = 8;
        }
        this.f33209a.setVisibility(i);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 5) {
            this.f33216i = baseModel.pageCount;
            m38870a((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        return super.handleResponseError(message);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleTokenTimeOut(Message message) {
        return super.handleTokenTimeOut(message);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleRequestCancel(Message message) {
        return super.handleRequestCancel(message);
    }

    @Override // com.one.cucumber.adapter.MyFeedBackAdapter.AbstractC8702b
    /* renamed from: a */
    public void mo38872a(int i) {
        if (C10537c.m36867b(getActivity())) {
            FeedbackDetailActivity.m38928a(getActivity(), this.f33212e.get(i));
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_my_feedback;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33218k = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f33209a = (RelativeLayout) findViewById(C8607R.C8610id.search_empty_view);
        this.f33210b = (TextView) findViewById(C8607R.C8610id.search_label_top);
    }
}
