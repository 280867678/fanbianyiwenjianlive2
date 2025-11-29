package com.one.cucumber.p292ui.classify;

import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.AbstractC8904e;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.SearchResult;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.tomatolive.library.http.RequestParams;
import com.zhy.view.flowlayout.TagFlowLayout;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: com.one.cucumber.ui.classify.LittleClassifyGridFragment */
/* loaded from: classes4.dex */
public class LittleClassifyGridFragment extends BaseRecyclerViewFragment {

    /* renamed from: i */
    private static final int f31368i = 1;

    /* renamed from: a */
    TagFlowLayout f31369a;

    /* renamed from: b */
    RelativeLayout f31370b;

    /* renamed from: c */
    TextView f31371c;

    /* renamed from: d */
    TextView f31372d;

    /* renamed from: e */
    private int f31373e;

    /* renamed from: f */
    private int f31374f = 1;

    /* renamed from: g */
    private int f31375g = 10;

    /* renamed from: h */
    private int f31376h = 0;

    /* renamed from: j */
    private boolean f31377j = false;

    /* renamed from: k */
    private AbstractC11536j f31378k;

    /* renamed from: l */
    private BaseRecyclerViewAdapter<Object> f31379l;

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        m40144a();
        configGridLayoutManager(this.recyclerView, 2);
        m40142a(this.f31374f, this.f31375g);
        this.recyclerView.setAdapter(this.f31379l);
        this.f31378k.mo33373a(new AbstractC11542e() { // from class: com.one.cucumber.ui.classify.LittleClassifyGridFragment.1
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.classify.LittleClassifyGridFragment.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        LittleClassifyGridFragment.this.loadMore();
                    }
                }, 500L);
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(final AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.classify.LittleClassifyGridFragment.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        jVar.mo33368b(true);
                        LittleClassifyGridFragment.this.refresh();
                    }
                }, 500L);
            }
        });
        return onCreateView;
    }

    /* renamed from: a */
    public void m40143a(int i) {
        this.f31373e = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f31374f = 1;
        this.f31377j = false;
        m40142a(this.f31374f, this.f31375g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f31374f;
        if (i < this.f31376h) {
            this.f31374f = i + 1;
            m40142a(this.f31374f, this.f31375g);
            this.f31377j = true;
            return;
        }
        this.f31378k.mo33328t(true);
    }

    /* renamed from: a */
    public void m40144a() {
        this.f31379l = new BaseRecyclerViewAdapter<Object>(this.mContext, C8607R.C8611layout.item_grid_view) { // from class: com.one.cucumber.ui.classify.LittleClassifyGridFragment.2
            @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
            /* renamed from: b */
            public void mo35595b(int i) {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter, com.chad.library.adapter.base.BaseQuickAdapter
            public void convert(BaseViewHolder baseViewHolder, Object obj) {
                super.convert(baseViewHolder, obj);
                ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.list_button);
                imageView.setLayoutParams(new FrameLayout.LayoutParams(AbstractC8904e.AbstractC8906b.f28976a, AbstractC8904e.AbstractC8906b.f28977b));
                baseViewHolder.addOnClickListener(C8607R.C8610id.list_title);
                baseViewHolder.addOnClickListener(C8607R.C8610id.list_button);
                SearchResult searchResult = (SearchResult) obj;
                ((TextView) baseViewHolder.getView(C8607R.C8610id.list_title)).setText(searchResult.getMovName());
                ((TextView) baseViewHolder.getView(C8607R.C8610id.tv_score)).setText(searchResult.getMovScore());
                C8930b.m41333c(imageView, searchResult.getCover());
            }

            @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
            /* renamed from: b */
            public void mo38185b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                super.mo38185b(baseQuickAdapter, view, i);
                int id = view.getId();
                if (id == C8607R.C8610id.list_title || id == C8607R.C8610id.list_button) {
                    SearchResult searchResult = (SearchResult) LittleClassifyGridFragment.this.f31379l.getData().get(i);
                    VideoPlayActivity.m37181a(this.mContext, searchResult.getId(), searchResult.getMovName(), searchResult.getAddress());
                }
            }
        };
    }

    /* renamed from: a */
    public void m40142a(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29123S);
        int i3 = this.f31373e;
        if (i3 != -1) {
            cucumberParams.addParameter(NavActivity.f31012a, Integer.valueOf(i3));
        }
        cucumberParams.addParameter("filter", 1);
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(i2));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<SearchResult>>() { // from class: com.one.cucumber.ui.classify.LittleClassifyGridFragment.3
        }.getType()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        m40142a(this.f31374f, this.f31375g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onVisibleLoad() {
        super.onVisibleLoad();
        m40142a(this.f31374f, this.f31375g);
    }

    /* renamed from: a */
    public void m40140a(ArrayList<SearchResult> arrayList) {
        this.f31378k.mo33366c();
        if (this.f31374f == this.f31376h) {
            this.f31378k.mo33355f();
            this.f31378k.mo33328t(true);
        } else {
            this.f31378k.mo33328t(false);
            this.f31378k.mo33363d();
        }
        if (!this.f31377j) {
            this.f31379l.getData().clear();
            this.f31377j = false;
        }
        if (arrayList == null || arrayList.size() == 0) {
            this.f31370b.setVisibility(0);
            this.f31371c.setText("暂无影片数据，管理员处理中请");
            this.f31372d.setText("稍后再试！");
        } else {
            this.f31379l.addData((Collection<? extends Object>) arrayList);
            this.f31370b.setVisibility(8);
        }
        this.f31379l.notifyDataSetChanged();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.f31376h = baseModel.pageCount;
            m40140a((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_little_classify_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31378k = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f31370b = (RelativeLayout) findViewById(C8607R.C8610id.search_empty_view);
        this.f31371c = (TextView) findViewById(C8607R.C8610id.search_label_top);
        this.f31372d = (TextView) findViewById(C8607R.C8610id.search_label_bottom);
    }
}
