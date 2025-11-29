package com.one.cucumber.p292ui.classify;

import android.content.Intent;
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
import com.one.cucumber.entity.event.GirlMovChangeEvent;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: com.one.cucumber.ui.classify.RecyclerClassifyGridFragment */
/* loaded from: classes4.dex */
public class RecyclerClassifyGridFragment extends BaseRecyclerViewFragment {

    /* renamed from: l */
    private static final int f31407l = 1;

    /* renamed from: a */
    public int f31408a;

    /* renamed from: b */
    protected ClassicsFooter f31409b;

    /* renamed from: c */
    RelativeLayout f31410c;

    /* renamed from: d */
    TextView f31411d;

    /* renamed from: e */
    TextView f31412e;

    /* renamed from: f */
    private int f31413f;

    /* renamed from: g */
    private int f31414g = 1;

    /* renamed from: h */
    private int f31415h = 10;

    /* renamed from: i */
    private int f31416i = 0;

    /* renamed from: j */
    private boolean f31417j = false;

    /* renamed from: k */
    private AbstractC11536j f31418k;

    /* renamed from: m */
    private BaseRecyclerViewAdapter<Object> f31419m;

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        m40128b();
        configGridLayoutManager(this.recyclerView, 2);
        m40127b(this.f31414g, this.f31415h);
        this.recyclerView.setAdapter(this.f31419m);
        this.f31418k.mo33373a(new AbstractC11542e() { // from class: com.one.cucumber.ui.classify.RecyclerClassifyGridFragment.1
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.classify.RecyclerClassifyGridFragment.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RecyclerClassifyGridFragment.this.loadMore();
                    }
                }, 500L);
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(final AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.classify.RecyclerClassifyGridFragment.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        jVar.mo33368b(true);
                        RecyclerClassifyGridFragment.this.refresh();
                    }
                }, 500L);
            }
        });
        return onCreateView;
    }

    /* renamed from: a */
    public void m40131a(int i, int i2) {
        this.f31413f = i;
        this.f31408a = i2;
    }

    /* renamed from: a */
    public void m40132a() {
        this.f31418k.mo33349h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f31414g = 1;
        m40127b(this.f31414g, this.f31415h);
        this.f31417j = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f31414g;
        if (i < this.f31416i) {
            this.f31414g = i + 1;
            m40127b(this.f31414g, this.f31415h);
            this.f31417j = true;
            return;
        }
        this.f31418k.mo33328t(true);
        this.f31418k.mo33364c(true);
    }

    /* renamed from: b */
    public void m40128b() {
        this.f31419m = new BaseRecyclerViewAdapter<Object>(this.mContext, C8607R.C8611layout.item_grid_view) { // from class: com.one.cucumber.ui.classify.RecyclerClassifyGridFragment.2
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
                    SearchResult searchResult = (SearchResult) RecyclerClassifyGridFragment.this.f31419m.getData().get(i);
                    Intent intent = new Intent(RecyclerClassifyGridFragment.this.getActivity(), VideoPlayActivity.class);
                    intent.setFlags(131072);
                    Bundle bundle = new Bundle();
                    bundle.putInt("movid", searchResult.getId());
                    bundle.putString(WonderfulAreaDetailActivity.f35707c, searchResult.getCover());
                    bundle.putString("movieName", searchResult.getMovName());
                    bundle.putParcelable("movUrl", searchResult.getAddress());
                    intent.setClass(RecyclerClassifyGridFragment.this.getActivity(), VideoPlayActivity.class);
                    intent.putExtras(bundle);
                    RecyclerClassifyGridFragment.this.startActivity(intent);
                    EventBus.getDefault().post(new GirlMovChangeEvent(searchResult.getId(), searchResult.getAddress()));
                }
            }
        };
    }

    /* renamed from: b */
    public void m40127b(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29123S);
        int i3 = this.f31413f;
        if (i3 != -1) {
            cucumberParams.addParameter(NavActivity.f31012a, Integer.valueOf(i3));
        }
        cucumberParams.addParameter("filter", Integer.valueOf(this.f31408a));
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(i2));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<SearchResult>>() { // from class: com.one.cucumber.ui.classify.RecyclerClassifyGridFragment.3
        }.getType()));
    }

    /* renamed from: a */
    public void m40129a(ArrayList<SearchResult> arrayList) {
        this.f31418k.mo33366c();
        if (this.f31414g == this.f31416i) {
            this.f31418k.mo33355f();
            this.f31418k.mo33328t(true);
        } else {
            this.f31418k.mo33328t(false);
            this.f31418k.mo33363d();
        }
        if (!this.f31417j) {
            this.f31419m.getData().clear();
            this.f31417j = false;
        }
        if (arrayList == null || arrayList.size() == 0) {
            this.f31410c.setVisibility(0);
            this.f31411d.setText("暂无影片数据，管理员处理中请");
            this.f31412e.setText("稍后再试！");
        } else {
            this.f31419m.addData((Collection<? extends Object>) arrayList);
            this.f31410c.setVisibility(8);
        }
        this.f31419m.notifyDataSetChanged();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.f31416i = baseModel.pageCount;
            m40129a((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_little_classify_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31418k = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f31410c = (RelativeLayout) findViewById(C8607R.C8610id.search_empty_view);
        this.f31411d = (TextView) findViewById(C8607R.C8610id.search_label_top);
        this.f31412e = (TextView) findViewById(C8607R.C8610id.search_label_bottom);
    }
}
