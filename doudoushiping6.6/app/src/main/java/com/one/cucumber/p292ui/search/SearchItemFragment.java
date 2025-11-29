package com.one.cucumber.p292ui.search;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.danikula.videocache.p155g.C4450b;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.CommunityHomeAdapter;
import com.one.cucumber.adapter.SearchUserAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.SearchNewBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8949d;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.search.SearchItemFragment */
/* loaded from: classes4.dex */
public class SearchItemFragment extends BaseRecyclerViewFragment {

    /* renamed from: a */
    public static final String f33954a = "channel";

    /* renamed from: b */
    public static final String f33955b = "keyword";

    /* renamed from: c */
    public static final String f33956c = "label";

    /* renamed from: d */
    private int f33957d;

    /* renamed from: e */
    private String f33958e;

    /* renamed from: f */
    private String f33959f;

    /* renamed from: g */
    private ArrayList<CommunityBean> f33960g;

    /* renamed from: h */
    private CommunityHomeAdapter f33961h;

    /* renamed from: i */
    private SearchUserAdapter f33962i;

    /* renamed from: j */
    private Gloading.Holder f33963j;

    /* renamed from: k */
    private boolean f33964k;

    /* renamed from: l */
    private boolean f33965l;

    /* renamed from: m */
    private boolean f33966m;

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: c */
    protected void m38157c() {
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_search_list;
    }

    /* renamed from: a */
    public static SearchItemFragment m38161a(@AbstractC0209ag String str, @AbstractC0209ag String str2, int i) {
        SearchItemFragment searchItemFragment = new SearchItemFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("channel", i);
        bundle.putString(f33955b, str);
        bundle.putString(f33956c, str2);
        searchItemFragment.setArguments(bundle);
        return searchItemFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f33957d = arguments != null ? arguments.getInt("channel") : -1;
        String str = null;
        this.f33958e = arguments != null ? arguments.getString(f33955b) : null;
        if (arguments != null) {
            str = arguments.getString(f33956c);
        }
        this.f33959f = str;
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f33963j = Gloading.getDefault().wrap(super.onCreateView(layoutInflater, viewGroup, bundle));
        this.f33964k = true;
        this.f33963j.showLoading();
        m38159b();
        return this.f33963j.getWrapper();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void init() {
        this.f33960g = new ArrayList<>();
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        this.f33961h = new CommunityHomeAdapter(getActivity());
        this.f33962i = new SearchUserAdapter();
        if (this.f33957d == 6) {
            this.recyclerView.setAdapter(this.f33962i);
        } else {
            this.recyclerView.setAdapter(this.f33961h);
        }
        this.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.ui.search.SearchItemFragment.1
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                SearchItemFragment searchItemFragment = SearchItemFragment.this;
                searchItemFragment.setGifLogic(i, searchItemFragment.f33960g, SearchItemFragment.this.f33961h);
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
            }
        });
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (getUserVisibleHint()) {
            this.f33965l = true;
            m38165a();
            return;
        }
        this.f33965l = false;
        m38157c();
    }

    /* renamed from: a */
    protected void m38165a() {
        m38159b();
    }

    /* renamed from: b */
    protected void m38159b() {
        if (this.f33965l && this.f33964k) {
            m38155d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.pageNo = 1;
        this.f33966m = true;
        m38155d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        this.pageNo++;
        this.f33966m = false;
        m38155d();
    }

    /* renamed from: d */
    public void m38155d() {
        C8949d a = C8940b.m41302c(C8915i.f29304dN, SearchNewBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.pageNo));
        String str = this.f33958e;
        C8949d a2 = a.m41249a("q", str, !TextUtils.isEmpty(str)).m41250a("type", Integer.valueOf(this.f33957d));
        String str2 = this.f33959f;
        a2.m41249a(ConstantUtils.TAB_TAG_ID, str2, !TextUtils.isEmpty(str2)).m41250a("qfState", (Object) 1).m41250a("orderType", (Object) 0).m41253a(new RequestCallback<SearchNewBean>() { // from class: com.one.cucumber.ui.search.SearchItemFragment.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<SearchNewBean> baseModel2, boolean z) {
                SearchItemFragment.this.hideWaitingDialog();
                SearchItemFragment.this.f33963j.showLoadSuccess();
                if (SearchItemFragment.this.f33966m) {
                    SearchItemFragment.this.f33960g.clear();
                }
                if (baseModel2.dataList.size() > 0) {
                    SearchItemFragment.this.m38160a(baseModel2.dataList.get(0).getList());
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                if (SearchItemFragment.this.pageNo != 1) {
                    return;
                }
                if (!C4450b.m55742c(SearchItemFragment.this.mContext)) {
                    SearchItemFragment.this.f33963j.showNetError();
                } else {
                    SearchItemFragment.this.f33963j.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.network_not_work, C8607R.string.txt_restart_player);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                SearchItemFragment.this.refreshLayout.mo33363d();
                SearchItemFragment.this.refreshLayout.mo33366c();
                SearchItemFragment.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38160a(List<CommunityBean> list) {
        if (list.size() < 10) {
            this.refreshLayout.mo33355f();
            this.refreshLayout.mo33328t(true);
        } else {
            this.refreshLayout.mo33363d();
            this.refreshLayout.mo33328t(false);
        }
        this.f33963j.showLoadSuccess();
        if (list.size() != 0) {
            if (this.f33957d == 6) {
                ArrayList arrayList = new ArrayList();
                arrayList.add("123");
                arrayList.add("123");
                arrayList.add("123");
                arrayList.add("123");
                arrayList.add("123");
                arrayList.add("123");
                this.f33962i.notifyDataSetChanged();
            } else {
                this.f33960g.addAll(list);
                this.f33961h.m41959b(this.f33960g);
            }
            this.f33961h.notifyDataSetChanged();
        } else if (this.pageNo == 1) {
            this.f33963j.showEmpty();
        }
    }
}
