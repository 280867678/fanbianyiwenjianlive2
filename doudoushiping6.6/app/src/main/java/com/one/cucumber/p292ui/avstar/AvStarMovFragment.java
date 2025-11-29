package com.one.cucumber.p292ui.avstar;

import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.SearchResult;
import com.one.cucumber.entity.event.GirlMovChangeEvent;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.component.VideoTagView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.avstar.AvStarMovFragment */
/* loaded from: classes4.dex */
public class AvStarMovFragment extends BaseRecyclerViewFragment {

    /* renamed from: e */
    private static final int f31267e = 2;

    /* renamed from: h */
    private static final String f31268h = "queryType";

    /* renamed from: i */
    private static final String f31269i = "id";

    /* renamed from: a */
    RecyclerView f31270a;

    /* renamed from: b */
    SmartRefreshLayout f31271b;

    /* renamed from: c */
    public ArrayList<SearchResult> f31272c;

    /* renamed from: f */
    private View f31274f;

    /* renamed from: g */
    private C9404a f31275g;

    /* renamed from: j */
    private int f31276j;

    /* renamed from: k */
    private int f31277k;

    /* renamed from: m */
    private boolean f31279m;

    /* renamed from: n */
    private int f31280n;

    /* renamed from: o */
    private Gloading.Holder f31281o;

    /* renamed from: d */
    public boolean f31273d = false;

    /* renamed from: l */
    private int f31278l = 1;

    /* renamed from: a */
    public static AvStarMovFragment m40176a(int i, int i2) {
        AvStarMovFragment avStarMovFragment = new AvStarMovFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f31268h, i);
        bundle.putInt("id", i2);
        avStarMovFragment.setArguments(bundle);
        return avStarMovFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f31276j = getArguments().getInt(f31268h);
            this.f31277k = getArguments().getInt("id");
        }
        this.f31272c = new ArrayList<>();
        m40177a(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f31278l = 1;
        this.f31279m = false;
        m40177a(this.f31278l);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f31278l;
        if (i < this.f31280n) {
            this.f31278l = i + 1;
            this.f31279m = true;
            m40177a(this.f31278l);
            return;
        }
        this.refreshLayout.mo33363d();
        this.refreshLayout.mo33368b(false);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_history;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31270a = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
        this.f31271b = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
    }

    /* renamed from: com.one.cucumber.ui.avstar.AvStarMovFragment$a */
    /* loaded from: classes4.dex */
    class C9404a extends BaseQuickAdapter<SearchResult, BaseViewHolder> {
        public C9404a(int i, List list) {
            super(i, list);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, SearchResult searchResult) {
            baseViewHolder.setGone(C8607R.C8610id.iv_check, AvStarMovFragment.this.f31273d);
            C8930b.m41333c((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), searchResult.getThumbnail());
            baseViewHolder.setText(C8607R.C8610id.tv_title, searchResult.getMovName());
            baseViewHolder.setText(C8607R.C8610id.tv_num, searchResult.getStrPlayCnt());
            baseViewHolder.setText(C8607R.C8610id.tv_score, searchResult.getMins());
            baseViewHolder.setText(C8607R.C8610id.tv_number, searchResult.getMovSnOri().toUpperCase());
            int i = C8607R.C8610id.iv_vip;
            boolean z = true;
            if (searchResult.getVipFlag() != 1) {
                z = false;
            }
            baseViewHolder.setVisible(i, z);
            VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
            if (videoTagView != null) {
                videoTagView.m34959a(searchResult);
            }
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f31274f = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f31272c = new ArrayList<>();
        this.f31271b.mo33364c(false);
        this.f31275g = new C9404a(C8607R.C8611layout.item_av_move, this.f31272c);
        this.f31275g.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.avstar.AvStarMovFragment.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SearchResult searchResult = AvStarMovFragment.this.f31272c.get(i);
                Intent intent = new Intent(AvStarMovFragment.this.getActivity(), VideoPlayActivity.class);
                intent.setFlags(131072);
                Bundle bundle2 = new Bundle();
                bundle2.putInt("movid", searchResult.getId());
                bundle2.putString(WonderfulAreaDetailActivity.f35707c, searchResult.getCover());
                bundle2.putString("movieName", searchResult.getMovName());
                bundle2.putParcelable("movUrl", searchResult.getAddress());
                intent.setClass(AvStarMovFragment.this.getActivity(), VideoPlayActivity.class);
                intent.putExtras(bundle2);
                AvStarMovFragment.this.startActivity(intent);
                EventBus.getDefault().post(new GirlMovChangeEvent(searchResult.getId(), searchResult.getAddress()));
                C8932e.m41311a("发现", C9025c.C9058c.C9059a.f29895a, C9025c.C9058c.C9059a.f29898d, searchResult.getId() + C10724x.m35987d(searchResult.getMovName()));
            }
        });
        this.f31270a.setAdapter(this.f31275g);
        this.f31281o = Gloading.getDefault().wrap(this.view).withRetry(new Runnable() { // from class: com.one.cucumber.ui.avstar.AvStarMovFragment.2
            @Override // java.lang.Runnable
            public void run() {
            }
        });
        this.f31281o.showLoading();
        return this.f31281o.getWrapper();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 2) {
            this.f31280n = baseModel.pageCount;
            this.refreshLayout.mo33366c();
            this.refreshLayout.mo33363d();
            ArrayList arrayList = (ArrayList) baseModel.obj;
            if (this.f31279m) {
                if (arrayList != null && !arrayList.isEmpty()) {
                    this.f31272c.addAll(arrayList);
                }
                this.f31279m = false;
            } else {
                this.f31272c.clear();
                if (arrayList == null || arrayList.isEmpty()) {
                    this.f31281o.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.txt_empty_mov);
                    this.refreshLayout.mo33368b(false);
                } else {
                    this.f31272c.addAll(arrayList);
                    this.f31281o.showLoadSuccess();
                }
            }
            this.f31275g.notifyDataSetChanged();
            hideWaitingDialog();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        this.f31271b.mo33366c();
        this.f31271b.mo33363d();
        hideWaitingDialog();
        return super.handleResponseError(message);
    }

    /* renamed from: a */
    private void m40177a(int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29133aB);
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, 10);
        cucumberParams.addParameter("id", Integer.valueOf(this.f31277k));
        cucumberParams.addParameter(f31268h, Integer.valueOf(this.f31276j));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 2, new TypeToken<ArrayList<SearchResult>>() { // from class: com.one.cucumber.ui.avstar.AvStarMovFragment.3
        }.getType()));
    }
}
