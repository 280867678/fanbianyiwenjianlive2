package com.one.cucumber.p292ui.main;

import android.os.Bundle;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.C8779g;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8949d;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.component.VideoTagView;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.tomatolive.library.http.RequestParams;
import com.zhouwei.mzbanner.MZBannerView;
import com.zhouwei.mzbanner.p458a.AbstractC17441a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.one.cucumber.ui.main.MovieListByClsIdFragment */
/* loaded from: classes4.dex */
public class MovieListByClsIdFragment extends BaseFragment {

    /* renamed from: a */
    private static final int f32565a = 1;

    /* renamed from: b */
    private static final int f32566b = 7;

    /* renamed from: c */
    private static final int f32567c = 3;

    /* renamed from: d */
    private static final String f32568d = "cls_id";

    /* renamed from: e */
    private static final String f32569e = "cls_name";

    /* renamed from: f */
    private Gloading.Holder f32570f;

    /* renamed from: g */
    private AbstractC11536j f32571g;

    /* renamed from: h */
    private RecyclerView f32572h;

    /* renamed from: i */
    private int f32573i;

    /* renamed from: j */
    private String f32574j;

    /* renamed from: k */
    private int f32575k;

    /* renamed from: m */
    private MZBannerView<MovBean> f32577m;

    /* renamed from: o */
    private C9758a f32579o;

    /* renamed from: l */
    private int f32576l = 1;

    /* renamed from: n */
    private final List<MovBean> f32578n = new ArrayList();

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_movie_list_by_cls_id;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32571g = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f32572h = (RecyclerView) findViewById(C8607R.C8610id.recycler_view);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f32573i = arguments.getInt(f32568d);
            this.f32574j = arguments.getString(f32569e);
        }
    }

    /* renamed from: a */
    public static MovieListByClsIdFragment m39379a(int i, String str) {
        MovieListByClsIdFragment movieListByClsIdFragment = new MovieListByClsIdFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f32568d, i);
        bundle.putString(f32569e, str);
        movieListByClsIdFragment.setArguments(bundle);
        return movieListByClsIdFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f32577m != null && this.f32578n.size() > 0) {
            this.f32577m.m18283a();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        MZBannerView<MovBean> mZBannerView = this.f32577m;
        if (mZBannerView != null) {
            mZBannerView.m18276b();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        setTopFocus(onCreateView);
        this.f32571g.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.main.MovieListByClsIdFragment.1
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.main.MovieListByClsIdFragment.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MovieListByClsIdFragment.this.m39381a();
                    }
                }, 500L);
            }
        });
        this.f32571g.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.main.MovieListByClsIdFragment.2
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                MovieListByClsIdFragment.this.m39374b();
            }
        });
        this.f32577m = (MZBannerView) LayoutInflater.from(this.mContext).inflate(C8607R.C8611layout.component_new_movie_top_banner, (ViewGroup) null).findViewById(C8607R.C8610id.banner);
        this.f32577m.setIndicatorRes(C8607R.C8609drawable.shape_indicator_unselected, C8607R.C8609drawable.shape_indicator_selected);
        this.f32577m.setBannerPageClickListener(new MZBannerView.AbstractC17433a() { // from class: com.one.cucumber.ui.main.MovieListByClsIdFragment.3
            @Override // com.zhouwei.mzbanner.MZBannerView.AbstractC17433a
            /* renamed from: a */
            public void mo18252a(View view, int i) {
                MovBean movBean = (MovBean) MovieListByClsIdFragment.this.f32578n.get(i);
                if (movBean != null) {
                    C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30055d, MovieListByClsIdFragment.this.f32574j, movBean.getId() + C10724x.m35987d(movBean.getMovName()));
                    VideoPlayActivity.m37181a(MovieListByClsIdFragment.this.mContext, movBean.getId(), movBean.getMovName(), movBean.getAddress());
                }
            }
        });
        this.f32579o = new C9758a(new ArrayList());
        this.f32579o.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.main.MovieListByClsIdFragment.4
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MovBean movBean = (MovBean) baseQuickAdapter.getItem(i);
                if (movBean != null) {
                    C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30055d, MovieListByClsIdFragment.this.f32574j, movBean.getId() + C10724x.m35987d(movBean.getMovName()));
                    VideoPlayActivity.m37181a(MovieListByClsIdFragment.this.mContext, movBean.getId(), movBean.getMovName(), movBean.getAddress());
                }
            }
        });
        if (this.f32577m.getParent() != null) {
            ((ViewGroup) this.f32577m.getParent()).removeAllViews();
        }
        this.f32579o.setHeaderView(this.f32577m);
        this.f32572h.setAdapter(this.f32579o);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 2);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.one.cucumber.ui.main.MovieListByClsIdFragment.5
            @Override // android.support.p022v7.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                return i % 7 == 0 ? 2 : 1;
            }
        });
        this.f32572h.setLayoutManager(gridLayoutManager);
        m39381a();
        this.f32570f = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.ui.main.MovieListByClsIdFragment.6
            @Override // java.lang.Runnable
            public void run() {
            }
        });
        this.f32570f.showLoading();
        return this.f32570f.getWrapper();
    }

    /* renamed from: a */
    private void m39380a(final int i) {
        boolean z = true;
        this.f32571g.mo33368b(true);
        C8949d a = C8940b.m41306a(C8915i.f29123S, MovBean.class);
        Integer valueOf = Integer.valueOf(this.f32573i);
        if (this.f32573i == -1) {
            z = false;
        }
        a.m41249a(NavActivity.f31012a, valueOf, z).m41250a("filter", (Object) 2).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i)).m41250a(RequestParams.PAGE_SIZE, (Object) 14).m41253a(new RequestCallback<MovBean>() { // from class: com.one.cucumber.ui.main.MovieListByClsIdFragment.7
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<MovBean> baseModel2, boolean z2) {
                MovieListByClsIdFragment.this.f32576l = i;
                MovieListByClsIdFragment.this.f32575k = baseModel2.pageCount;
                MovieListByClsIdFragment.this.m39376a(baseModel2.dataList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                int i2 = i;
                if (1 == i2) {
                    MovieListByClsIdFragment.this.f32571g.mo33366c();
                    if (MovieListByClsIdFragment.this.f32579o != null && MovieListByClsIdFragment.this.f32579o.getItemCount() <= 0) {
                        MovieListByClsIdFragment.this.f32570f.showEmpty();
                    }
                } else if (i2 == MovieListByClsIdFragment.this.f32575k) {
                    MovieListByClsIdFragment.this.f32571g.mo33355f();
                    MovieListByClsIdFragment.this.f32571g.mo33328t(true);
                } else {
                    MovieListByClsIdFragment.this.f32571g.mo33328t(false);
                    MovieListByClsIdFragment.this.f32571g.mo33363d();
                }
            }
        });
    }

    /* renamed from: a */
    public void m39376a(ArrayList<MovBean> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            this.f32571g.mo33368b(false);
            if (this.f32576l == 1) {
                this.f32570f.showEmpty();
                return;
            }
            return;
        }
        this.f32570f.showLoadSuccess();
        if (this.f32576l != 1) {
            this.f32579o.addData((Collection) arrayList);
        } else if (arrayList.size() >= 3) {
            m39375a(arrayList.subList(0, 3));
            this.f32579o.setNewData(arrayList.subList(3, arrayList.size()));
        } else {
            m39375a((List<MovBean>) arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39381a() {
        this.f32571g.mo33368b(true);
        this.f32571g.mo33328t(false);
        m39380a(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m39374b() {
        m39380a(this.f32576l + 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        m39381a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.main.MovieListByClsIdFragment$a */
    /* loaded from: classes4.dex */
    public static class C9758a extends BaseQuickAdapter<MovBean, BaseViewHolder> {
        public C9758a(List<MovBean> list) {
            super(C8607R.C8611layout.layout_movie_item, list);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, MovBean movBean) {
            TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.tv_name);
            textView.setText(movBean.getMovName());
            textView.setMaxLines(2);
            baseViewHolder.setText(C8607R.C8610id.tv_score, C10724x.m35985e(movBean.getMins()));
            VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
            if (videoTagView != null) {
                videoTagView.m34956a(movBean);
            }
            C8930b.m41335b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), movBean.getThumbnail(), C8930b.m41352a(10));
        }
    }

    /* renamed from: a */
    private void m39375a(List<MovBean> list) {
        this.f32578n.clear();
        this.f32578n.addAll(list);
        this.f32577m.setPages(this.f32578n, new AbstractC17441a<C8779g>() { // from class: com.one.cucumber.ui.main.MovieListByClsIdFragment.8
            /* renamed from: a */
            public C8779g createViewHolder() {
                return new C8779g();
            }
        });
        if (this.f32578n.size() > 0) {
            this.f32577m.m18283a();
        }
    }
}
