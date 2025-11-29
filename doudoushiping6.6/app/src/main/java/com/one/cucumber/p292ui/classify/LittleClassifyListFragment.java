package com.one.cucumber.p292ui.classify;

import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.SearchResult;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.search.SearchActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10624ag;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.tomatolive.library.http.RequestParams;
import com.zhy.view.flowlayout.AbstractC17453b;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagFlowLayout;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: com.one.cucumber.ui.classify.LittleClassifyListFragment */
/* loaded from: classes4.dex */
public class LittleClassifyListFragment extends BaseRecyclerViewFragment {

    /* renamed from: i */
    private static final int f31386i = 1;

    /* renamed from: a */
    TagFlowLayout f31387a;

    /* renamed from: b */
    RelativeLayout f31388b;

    /* renamed from: c */
    TextView f31389c;

    /* renamed from: d */
    TextView f31390d;

    /* renamed from: e */
    private int f31391e;

    /* renamed from: f */
    private int f31392f = 1;

    /* renamed from: g */
    private int f31393g = 10;

    /* renamed from: h */
    private int f31394h = 0;

    /* renamed from: j */
    private boolean f31395j = false;

    /* renamed from: k */
    private AbstractC11536j f31396k;

    /* renamed from: l */
    private BaseRecyclerViewAdapter<Object> f31397l;

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        m40139a();
        m40137a(this.f31392f, this.f31393g);
        this.recyclerView.setAdapter(this.f31397l);
        this.f31396k.mo33373a(new AbstractC11542e() { // from class: com.one.cucumber.ui.classify.LittleClassifyListFragment.1
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.classify.LittleClassifyListFragment.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        LittleClassifyListFragment.this.loadMore();
                    }
                }, 500L);
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(final AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.classify.LittleClassifyListFragment.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        jVar.mo33368b(true);
                        LittleClassifyListFragment.this.refresh();
                    }
                }, 500L);
            }
        });
        return onCreateView;
    }

    /* renamed from: a */
    public void m40138a(int i) {
        this.f31391e = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f31392f = 1;
        this.f31395j = false;
        m40137a(this.f31392f, this.f31393g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f31392f;
        if (i < this.f31394h) {
            this.f31392f = i + 1;
            m40137a(this.f31392f, this.f31393g);
            this.f31395j = true;
            return;
        }
        this.f31396k.mo33328t(true);
    }

    /* renamed from: a */
    public void m40139a() {
        this.f31397l = new BaseRecyclerViewAdapter<Object>(this.mContext, C8607R.C8611layout.guess_like) { // from class: com.one.cucumber.ui.classify.LittleClassifyListFragment.2
            @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
            /* renamed from: b */
            public void mo35595b(int i) {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter, com.chad.library.adapter.base.BaseQuickAdapter
            public void convert(BaseViewHolder baseViewHolder, Object obj) {
                super.convert(baseViewHolder, obj);
                TagFlowLayout tagFlowLayout = (TagFlowLayout) baseViewHolder.getView(C8607R.C8610id.mov_label);
                baseViewHolder.addOnClickListener(C8607R.C8610id.guess_pic);
                baseViewHolder.addOnClickListener(C8607R.C8610id.mov_name);
                SearchResult searchResult = (SearchResult) obj;
                ((TextView) baseViewHolder.getView(C8607R.C8610id.mov_name)).setText(searchResult.getMovName());
                ((TextView) baseViewHolder.getView(C8607R.C8610id.tv_score)).setText(searchResult.getMovScore());
                ((TextView) baseViewHolder.getView(C8607R.C8610id.mov_play_times)).setText(searchResult.getStrPlayCnt());
                C8930b.m41333c((ImageView) baseViewHolder.getView(C8607R.C8610id.guess_pic), searchResult.getCover());
                final ArrayList<SearchResult.RelTagNameBean> relTagName = searchResult.getRelTagName();
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < relTagName.size(); i++) {
                    arrayList.add(relTagName.get(i).getName());
                }
                LittleClassifyListFragment.this.f31387a = (TagFlowLayout) baseViewHolder.getView(C8607R.C8610id.mov_label);
                tagFlowLayout.setAdapter(new AbstractC17453b<String>(arrayList) { // from class: com.one.cucumber.ui.classify.LittleClassifyListFragment.2.1

                    /* renamed from: a */
                    final LayoutInflater f31403a;

                    {
                        this.f31403a = LayoutInflater.from(LittleClassifyListFragment.this.getActivity());
                    }

                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public View mo18231a(FlowLayout flowLayout, int i2, String str) {
                        TextView textView = (TextView) this.f31403a.inflate(C8607R.C8611layout.video_textview, (ViewGroup) LittleClassifyListFragment.this.f31387a, false);
                        textView.setText(str);
                        return textView;
                    }

                    @Override // com.zhy.view.flowlayout.AbstractC17453b
                    /* renamed from: a */
                    public void mo18233a(int i2, View view) {
                        super.mo18233a(i2, view);
                        SearchActivity.m38172a(C94282.this.mContext, ((SearchResult.RelTagNameBean) relTagName.get(i2)).getName());
                    }
                });
            }

            @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
            /* renamed from: b */
            public void mo38185b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                super.mo38185b(baseQuickAdapter, view, i);
                int id = view.getId();
                if (id == C8607R.C8610id.guess_pic || id == C8607R.C8610id.mov_name) {
                    SearchResult searchResult = (SearchResult) LittleClassifyListFragment.this.f31397l.getData().get(i);
                    VideoPlayActivity.m37181a(this.mContext, searchResult.getId(), searchResult.getMovName(), searchResult.getAddress());
                }
            }
        };
    }

    /* renamed from: a */
    public void m40137a(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29125U);
        int i3 = this.f31391e;
        if (i3 != -1) {
            cucumberParams.addParameter(NavActivity.f31012a, Integer.valueOf(i3));
        }
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(i2));
        cucumberParams.setAsJsonContent(true);
        C10624ag.m36654d(cucumberParams);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<SearchResult>>() { // from class: com.one.cucumber.ui.classify.LittleClassifyListFragment.3
        }.getType()));
    }

    /* renamed from: a */
    public void m40135a(ArrayList<SearchResult> arrayList) {
        this.f31396k.mo33366c();
        if (this.f31392f == this.f31394h) {
            this.f31396k.mo33355f();
            this.f31396k.mo33328t(true);
        } else {
            this.f31396k.mo33328t(false);
            this.f31396k.mo33363d();
        }
        if (!this.f31395j) {
            this.f31397l.getData().clear();
            this.f31395j = false;
        }
        if (arrayList == null || arrayList.size() == 0) {
            this.f31388b.setVisibility(0);
            this.f31389c.setText("暂无影片数据，管理员处理中请");
            this.f31390d.setText("稍后再试！");
        } else {
            this.f31397l.addData((Collection<? extends Object>) arrayList);
            this.f31388b.setVisibility(8);
        }
        this.f31397l.notifyDataSetChanged();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.f31394h = baseModel.pageCount;
            m40135a((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_little_classify_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31396k = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f31388b = (RelativeLayout) findViewById(C8607R.C8610id.search_empty_view);
        this.f31389c = (TextView) findViewById(C8607R.C8610id.search_label_top);
        this.f31390d = (TextView) findViewById(C8607R.C8610id.search_label_bottom);
    }
}
