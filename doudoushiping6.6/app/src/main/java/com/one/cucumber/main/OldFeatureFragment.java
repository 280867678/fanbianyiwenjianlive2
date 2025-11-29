package com.one.cucumber.main;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0213ak;
import android.support.constraint.ConstraintLayout;
import android.support.p019v4.app.FragmentActivity;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.C8778f;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.AllGameBean;
import com.one.cucumber.entity.ChannelAvStarNewBean;
import com.one.cucumber.entity.ChannelBean;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.DayRecommendBean;
import com.one.cucumber.entity.GameBean;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.entity.HomeCombineBean;
import com.one.cucumber.entity.Marquee;
import com.one.cucumber.entity.PayMovieListBean;
import com.one.cucumber.entity.Selection;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.entity.rank.RankBeans;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.main.OldFeatureFragment;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.avstar.AvClassifyActivity;
import com.one.cucumber.p292ui.login.LoginActivity;
import com.one.cucumber.p292ui.main.IncomeActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.p292ui.pay.wallet.WalletActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.widget.C11030d;
import com.one.cucumber.widget.CommonRvUtils;
import com.one.cucumber.widget.GridItemDecoration;
import com.one.cucumber.widget.banner.MZBannerView;
import com.one.cucumber.widget.banner.p304a.AbstractC11018a;
import com.one.cucumber.widget.component.NoticeMarqueeBar;
import com.tomatolive.library.http.RequestParams;
import com.zhouwei.mzbanner.p458a.AbstractC17442b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class OldFeatureFragment extends AbsFeatureFragment {

    /* renamed from: C */
    private static final long f30378C = 500;

    /* renamed from: D */
    private static final long f30379D = 1000;

    /* renamed from: A */
    private int f30380A;

    /* renamed from: c */
    private CommonRvUtils.MultipleItemQuickAdapter f30385c;

    /* renamed from: d */
    private ArrayList<C11030d> f30386d;

    /* renamed from: g */
    private ArrayList<ADBean> f30389g;

    /* renamed from: i */
    private Gloading.Holder f30391i;

    /* renamed from: m */
    private boolean f30395m;

    /* renamed from: n */
    private ImageView f30396n;

    /* renamed from: o */
    private NoticeMarqueeBar f30397o;

    /* renamed from: p */
    private ListView f30398p;

    /* renamed from: q */
    private BaseAdapter f30399q;

    /* renamed from: r */
    private ConstraintLayout f30400r;

    /* renamed from: s */
    private int f30401s;

    /* renamed from: u */
    private int f30403u;

    /* renamed from: v */
    private RecyclerView f30404v;

    /* renamed from: w */
    private ADBean f30405w;

    /* renamed from: y */
    private AnimationSet f30407y;

    /* renamed from: z */
    private AnimationSet f30408z;

    /* renamed from: b */
    private int f30384b = 1;

    /* renamed from: e */
    private ArrayList<AllGameBean> f30387e = new ArrayList<>();

    /* renamed from: f */
    private Map<Integer, Integer> f30388f = new HashMap();

    /* renamed from: h */
    private final int f30390h = 4;

    /* renamed from: j */
    private boolean f30392j = true;

    /* renamed from: k */
    private boolean f30393k = false;

    /* renamed from: l */
    private int f30394l = 0;

    /* renamed from: a */
    ArrayList<Integer> f30383a = new ArrayList<>();

    /* renamed from: t */
    private List f30402t = new ArrayList();

    /* renamed from: x */
    private boolean f30406x = false;

    /* renamed from: B */
    private boolean f30381B = true;

    /* renamed from: E */
    private Timer f30382E = new Timer();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ C8778f m40990a(C8778f fVar) {
        return fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m40991a(View view, int i) {
    }

    @Override // com.one.cucumber.main.AbsFeatureFragment
    /* renamed from: b */
    public void mo40977b() {
    }

    /* renamed from: c */
    public static OldFeatureFragment m40968c() {
        return new OldFeatureFragment();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_old_feature;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_float_icon);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        ADBean aDBean;
        if (view.getId() == C8607R.C8610id.iv_float_icon && (aDBean = this.f30405w) != null) {
            touchAd(aDBean);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f30396n = (ImageView) findViewById(C8607R.C8610id.iv_float_icon);
        this.f30396n.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.one.cucumber.main.OldFeatureFragment.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                OldFeatureFragment oldFeatureFragment = OldFeatureFragment.this;
                oldFeatureFragment.f30380A = (oldFeatureFragment.f30396n.getWidth() * 2) / 3;
                OldFeatureFragment.this.f30396n.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
        ADBean a = C10606a.m36737a(12);
        if (a == null || TextUtils.isEmpty(a.getThumbnail())) {
            this.f30396n.setVisibility(8);
        } else {
            this.f30405w = a;
            C8930b.m41336b(this.f30396n, a.getThumbnail());
            this.f30396n.setVisibility(0);
        }
        this.f30397o = (NoticeMarqueeBar) findViewById(C8607R.C8610id.notice_marquee_bar);
        this.f30398p = (ListView) findViewById(C8607R.C8610id.left_bar);
        this.f30404v = (RecyclerView) findViewById(C8607R.C8610id.recyclerview_game);
        m40954e();
    }

    public void onEventMainThread(C9235b bVar) {
        if (bVar.f30688c == 1001) {
            this.recyclerView.scrollToPosition(0);
        }
    }

    /* renamed from: d */
    private void m40959d() {
        C8940b.m41304b(C8915i.f29298dH, AllGameBean.class).m41254a(4).m41253a(new RequestCallback<AllGameBean>() { // from class: com.one.cucumber.main.OldFeatureFragment.11
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AllGameBean> baseModel2, boolean z) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < baseModel2.dataList.size(); i++) {
                    if (baseModel2.dataList.get(i).getGames().size() > 0) {
                        arrayList.add(baseModel2.dataList.get(i));
                    }
                }
                OldFeatureFragment.this.f30387e.clear();
                OldFeatureFragment.this.f30387e = new ArrayList();
                AllGameBean allGameBean = new AllGameBean();
                allGameBean.setGameClsName("影视");
                OldFeatureFragment.this.f30387e.add(allGameBean);
                OldFeatureFragment.this.f30387e.addAll(arrayList);
                OldFeatureFragment.this.f30399q.notifyDataSetChanged();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AllGameBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        this.refreshLayout.mo33349h();
    }

    /* renamed from: e */
    private void m40954e() {
        final MZBannerView mZBannerView = (MZBannerView) findViewById(C8607R.C8610id.banner_normal);
        mZBannerView.setIsFullScreen(true);
        mZBannerView.setBannerPageClickListener($$Lambda$OldFeatureFragment$ffDuZa0Wmz47TSRl_C9fwGc57lQ.INSTANCE);
        mZBannerView.setIndicatorAlign(MZBannerView.IndicatorAlign.CENTER);
        mZBannerView.setIndicatorRes(C8607R.C8609drawable.shape_indicator_unselected, C8607R.C8609drawable.shape_indicator_selected);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f30402t.size(); i++) {
            arrayList.add(((ADBean) this.f30402t.get(i)).getJxThumbnail());
        }
        if (arrayList.size() == 0) {
            mZBannerView.setVisibility(8);
            return;
        }
        mZBannerView.setVisibility(0);
        final C8778f fVar = new C8778f();
        fVar.f28556b = new View.OnClickListener() { // from class: com.one.cucumber.main.OldFeatureFragment.12
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int currentItem = mZBannerView.getViewPager().getCurrentItem();
                OldFeatureFragment.this.touchAd((ADBean) OldFeatureFragment.this.f30402t.get(currentItem % OldFeatureFragment.this.f30402t.size()));
            }
        };
        mZBannerView.setPages(arrayList, new AbstractC11018a() { // from class: com.one.cucumber.main.-$$Lambda$OldFeatureFragment$OdYmfl2w8sN3swyXUF3VEuKTY0w
            @Override // com.one.cucumber.widget.banner.p304a.AbstractC11018a
            public final AbstractC17442b createViewHolder() {
                C8778f a;
                a = OldFeatureFragment.m40990a(C8778f.this);
                return a;
            }
        });
        mZBannerView.m35046a();
    }

    /* renamed from: a */
    public void m40992a(View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, -this.f30400r.getHeight());
        ofFloat.setDuration(f30378C);
        ofFloat.start();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    @AbstractC0213ak(m72228b = 23)
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f30386d = new ArrayList<>();
        this.f30400r = (ConstraintLayout) onCreateView.findViewById(C8607R.C8610id.ll_banner);
        this.f30391i = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.main.OldFeatureFragment.13
            @Override // java.lang.Runnable
            public void run() {
                OldFeatureFragment.this.m40951f();
            }
        });
        this.f30391i.showLoading();
        this.f30385c = CommonRvUtils.m35562a(this, this.recyclerView, this.f30386d, new CommonRvUtils.AbstractC10883b() { // from class: com.one.cucumber.main.OldFeatureFragment.14
            @Override // com.one.cucumber.widget.CommonRvUtils.AbstractC10883b
            /* renamed from: a */
            public void mo35511a(int i, int i2) {
            }

            @Override // com.one.cucumber.widget.CommonRvUtils.AbstractC10883b
            /* renamed from: a */
            public void mo35509a(MovBean movBean, int i) {
            }

            @Override // com.one.cucumber.widget.CommonRvUtils.AbstractC10883b
            /* renamed from: b */
            public void mo35508b(int i, int i2) {
                C11030d dVar = (C11030d) OldFeatureFragment.this.f30386d.get(i);
                int i3 = 1;
                switch (i2) {
                    case 112:
                        OldFeatureFragment.this.m40981a(dVar, i, 1);
                        return;
                    case 113:
                        if (CommonRvUtils.f37022F == 1) {
                            i3 = 5;
                        }
                        if (CommonRvUtils.f37022F == 2) {
                            i3 = 6;
                        }
                        RankActivity.m40920a(OldFeatureFragment.this.mContext, i3);
                        return;
                    case 114:
                        OldFeatureFragment.this.m40981a(dVar, i, 2);
                        return;
                    case 115:
                        OldFeatureFragment.this.m40981a(dVar, i, 3);
                        return;
                    case 116:
                        GridItem gridItem = new GridItem();
                        gridItem.setFilter(1);
                        gridItem.setNavid(0);
                        gridItem.setMovid(0);
                        gridItem.setNavCls(0);
                        gridItem.setClassId(0);
                        AvClassifyActivity.m40205a(OldFeatureFragment.this.getContext(), gridItem);
                        return;
                    default:
                        return;
                }
            }

            @Override // com.one.cucumber.widget.CommonRvUtils.AbstractC10883b
            /* renamed from: a */
            public void mo35510a(ADBean aDBean) {
                OldFeatureFragment.this.touchAd(aDBean);
            }

            @Override // com.one.cucumber.widget.CommonRvUtils.AbstractC10883b
            /* renamed from: b */
            public void mo35507b(ADBean aDBean) {
                if (aDBean == null) {
                    PromoteActivity.m38495a(OldFeatureFragment.this.mContext);
                } else {
                    OldFeatureFragment.this.touchAd(aDBean);
                }
            }

            @Override // com.one.cucumber.widget.CommonRvUtils.AbstractC10883b
            /* renamed from: a */
            public void mo35512a(int i) {
                OldFeatureFragment.this.f30385c.remove(i);
                OldFeatureFragment.this.f30395m = true;
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9101y.f30069b);
            }
        });
        this.recyclerView.setNestedScrollingEnabled(false);
        this.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.main.OldFeatureFragment.15
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                OldFeatureFragment.this.m40993a(recyclerView);
                if (OldFeatureFragment.this.f30396n.getVisibility() == 0) {
                    OldFeatureFragment.this.m40967c(i);
                }
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (OldFeatureFragment.this.f30403u == 0 && i2 > 0) {
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager instanceof LinearLayoutManager) {
                        int itemCount = recyclerView.getAdapter().getItemCount();
                        int findLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
                        if (findLastVisibleItemPosition > 0 && findLastVisibleItemPosition >= itemCount - 2 && !OldFeatureFragment.this.f30393k && OldFeatureFragment.this.f30394l != itemCount) {
                            OldFeatureFragment.this.f30394l = itemCount;
                            OldFeatureFragment.this.m40935n();
                        }
                    }
                }
            }
        });
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.recyclerView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.one.cucumber.main.OldFeatureFragment.16
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                OldFeatureFragment oldFeatureFragment = OldFeatureFragment.this;
                oldFeatureFragment.m40993a(oldFeatureFragment.recyclerView);
            }
        });
        this.recyclerView.setAdapter(this.f30385c);
        this.f30397o.setOnMarqueeBarListener(new NoticeMarqueeBar.AbstractC11023a() { // from class: com.one.cucumber.main.OldFeatureFragment.17
            @Override // com.one.cucumber.widget.component.NoticeMarqueeBar.AbstractC11023a
            /* renamed from: a */
            public void mo34985a() {
                OldFeatureFragment.this.f30395m = true;
            }
        });
        this.f30399q = new BaseAdapter() { // from class: com.one.cucumber.main.OldFeatureFragment.18
            @Override // android.widget.Adapter
            public long getItemId(int i) {
                return 0L;
            }

            @Override // android.widget.Adapter
            public int getCount() {
                if (OldFeatureFragment.this.f30387e == null) {
                    return 0;
                }
                return OldFeatureFragment.this.f30387e.size();
            }

            @Override // android.widget.Adapter
            public Object getItem(int i) {
                return OldFeatureFragment.this.f30387e.get(i);
            }

            @Override // android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup2) {
                if (view == null) {
                    view = LayoutInflater.from(OldFeatureFragment.this.getContext()).inflate(C8607R.C8611layout.item_home_game, (ViewGroup) null);
                }
                ImageView imageView = (ImageView) view.findViewById(C8607R.C8610id.iv_img);
                TextView textView = (TextView) view.findViewById(C8607R.C8610id.tv_name);
                textView.setVisibility(8);
                AllGameBean allGameBean = (AllGameBean) OldFeatureFragment.this.f30387e.get(i);
                if ("捕鱼".equals(allGameBean.getGameClsName())) {
                    if (OldFeatureFragment.this.f30403u == i) {
                        imageView.setImageResource(C8607R.C8609drawable.fish_select);
                    } else {
                        imageView.setImageResource(C8607R.C8609drawable.fish);
                    }
                } else if ("彩票".equals(allGameBean.getGameClsName())) {
                    if (OldFeatureFragment.this.f30403u == i) {
                        imageView.setImageResource(C8607R.C8609drawable.lotteries_select);
                    } else {
                        imageView.setImageResource(C8607R.C8609drawable.lotteries);
                    }
                } else if ("视讯".equals(allGameBean.getGameClsName())) {
                    if (OldFeatureFragment.this.f30403u == i) {
                        imageView.setImageResource(C8607R.C8609drawable.shixun_select);
                    } else {
                        imageView.setImageResource(C8607R.C8609drawable.shixun);
                    }
                } else if ("棋牌".equals(allGameBean.getGameClsName())) {
                    if (OldFeatureFragment.this.f30403u == i) {
                        imageView.setImageResource(C8607R.C8609drawable.card_select);
                    } else {
                        imageView.setImageResource(C8607R.C8609drawable.card);
                    }
                } else if ("牛牛".equals(allGameBean.getGameClsName())) {
                    if (OldFeatureFragment.this.f30403u == i) {
                        imageView.setImageResource(C8607R.C8609drawable.niu_select);
                    } else {
                        imageView.setImageResource(C8607R.C8609drawable.niu);
                    }
                } else if ("真人".equals(allGameBean.getGameClsName())) {
                    if (OldFeatureFragment.this.f30403u == i) {
                        imageView.setImageResource(C8607R.C8609drawable.game_person_select);
                    } else {
                        imageView.setImageResource(C8607R.C8609drawable.game_person);
                    }
                } else if ("麻将".equals(allGameBean.getGameClsName())) {
                    if (OldFeatureFragment.this.f30403u == i) {
                        imageView.setImageResource(C8607R.C8609drawable.majiang_select);
                    } else {
                        imageView.setImageResource(C8607R.C8609drawable.majiang);
                    }
                } else if (!"影视".equals(allGameBean.getGameClsName())) {
                    textView.setVisibility(0);
                    textView.setText(allGameBean.getGameClsName());
                    if (OldFeatureFragment.this.f30403u == i) {
                        view.setBackgroundColor(-591623);
                        imageView.setImageResource(C8607R.C8609drawable.game_default_select);
                    } else {
                        view.setBackgroundColor(-1);
                        imageView.setImageResource(C8607R.C8609drawable.game_default);
                    }
                } else if (OldFeatureFragment.this.f30403u == i) {
                    imageView.setImageResource(C8607R.C8609drawable.film_select);
                } else {
                    imageView.setImageResource(C8607R.C8609drawable.film);
                }
                return view;
            }
        };
        this.f30398p.setAdapter((ListAdapter) this.f30399q);
        this.f30398p.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.one.cucumber.main.OldFeatureFragment.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                OldFeatureFragment.this.f30403u = i;
                OldFeatureFragment.this.f30399q.notifyDataSetChanged();
                OldFeatureFragment.this.m40994a(i);
            }
        });
        this.f30404v.setNestedScrollingEnabled(false);
        this.f30404v.setHasFixedSize(true);
        this.f30404v.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f30404v.setVisibility(8);
        this.f30404v.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.main.OldFeatureFragment.3
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                OldFeatureFragment.this.m40967c(i);
            }
        });
        m40959d();
        return this.f30391i.getWrapper();
    }

    /* renamed from: a */
    public void m40994a(int i) {
        AllGameBean allGameBean = this.f30387e.get(i);
        if (i == 0) {
            this.refreshLayout.mo33368b(true);
            this.refreshLayout.mo33364c(true);
            this.f30404v.setVisibility(8);
            this.recyclerView.setVisibility(0);
            return;
        }
        this.refreshLayout.mo33368b(false);
        this.refreshLayout.mo33364c(false);
        this.f30404v.setAdapter(new MultipleGameAdapter(m40989a(allGameBean)));
        this.recyclerView.setVisibility(8);
        this.f30404v.setVisibility(0);
    }

    /* renamed from: a */
    public List<C11030d> m40989a(AllGameBean allGameBean) {
        ArrayList arrayList = new ArrayList();
        C11030d dVar = new C11030d();
        dVar.m34932g(121);
        arrayList.add(dVar);
        C11030d dVar2 = new C11030d();
        dVar2.m34932g(122);
        dVar2.m34952a(allGameBean.getGames());
        arrayList.add(dVar2);
        return arrayList;
    }

    /* loaded from: classes4.dex */
    public class MultipleGameAdapter extends BaseMultiItemQuickAdapter<C11030d, BaseViewHolder> {
        public MultipleGameAdapter(List<C11030d> list) {
            super(list);
            addItemType(121, C8607R.C8611layout.home_game_header);
            addItemType(122, C8607R.C8611layout.fragment_custom_recycler_view);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, C11030d dVar) {
            int itemViewType = baseViewHolder.getItemViewType();
            if (itemViewType == 121) {
                baseViewHolder.getView(C8607R.C8610id.ll_pay).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.OldFeatureFragment.MultipleGameAdapter.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        WalletActivity.m38329a((Context) OldFeatureFragment.this.getActivity(), 1);
                    }
                });
                baseViewHolder.getView(C8607R.C8610id.ll_withdraw).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.OldFeatureFragment.MultipleGameAdapter.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (TextUtils.isEmpty(C10633an.m36595a().m36569e())) {
                            LoginActivity.m39795a(OldFeatureFragment.this.getActivity());
                            return;
                        }
                        OldFeatureFragment.this.startActivity(new Intent(OldFeatureFragment.this.getActivity(), IncomeActivity.class));
                    }
                });
            } else if (itemViewType == 122) {
                RecyclerView recyclerView = (RecyclerView) baseViewHolder.itemView.findViewById(C8607R.C8610id.recyclerview);
                recyclerView.addItemDecoration(new GridItemDecoration.C10933a(OldFeatureFragment.this.getContext()).m35329c(C8607R.dimen.dp_10).m35328d(C8607R.dimen.dp_10).m35333a(C8607R.color.layer_background).m35335a());
                recyclerView.setLayoutManager(new GridLayoutManager(OldFeatureFragment.this.getContext(), 2));
                final BaseQuickAdapter<GameBean, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<GameBean, BaseViewHolder>(C8607R.C8611layout.item_feature_game, dVar.m34923o()) { // from class: com.one.cucumber.main.OldFeatureFragment.MultipleGameAdapter.3
                    /* JADX INFO: Access modifiers changed from: protected */
                    /* renamed from: a */
                    public void convert(BaseViewHolder baseViewHolder2, GameBean gameBean) {
                        baseViewHolder2.setVisible(C8607R.C8610id.tv_name, true).setText(C8607R.C8610id.tv_name, gameBean.getGameName()).setAlpha(C8607R.C8610id.iv_cover, 1.0f);
                        C8930b.m41336b((ImageView) baseViewHolder2.getView(C8607R.C8610id.iv_cover), gameBean.getPicUrl());
                    }
                };
                baseQuickAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.main.-$$Lambda$OldFeatureFragment$MultipleGameAdapter$lQ4cqWdM00B1kjLvtcoEBQttKDU
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                    public final void onItemClick(BaseQuickAdapter baseQuickAdapter2, View view, int i) {
                        OldFeatureFragment.MultipleGameAdapter.this.m40923a(baseQuickAdapter, baseQuickAdapter2, view, i);
                    }
                });
                recyclerView.setAdapter(baseQuickAdapter);
            } else {
                throw new IllegalStateException("Unexpected value: " + baseViewHolder.getItemViewType());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m40923a(BaseQuickAdapter baseQuickAdapter, BaseQuickAdapter baseQuickAdapter2, View view, int i) {
            C10680c.m36340a(OldFeatureFragment.this.getActivity(), (GameBean) baseQuickAdapter.getData().get(i));
        }
    }

    /* renamed from: b */
    private void m40976b(int i) {
        C8940b.m41307a(C8915i.f29149aR).m41250a("gameId", Integer.valueOf(i)).m41244d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m40993a(RecyclerView recyclerView) {
        String str;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        if (findFirstCompletelyVisibleItemPosition == -1) {
            this.f30383a.clear();
            return;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        while (findFirstCompletelyVisibleItemPosition <= findLastCompletelyVisibleItemPosition) {
            arrayList.add(Integer.valueOf(findFirstCompletelyVisibleItemPosition));
            findFirstCompletelyVisibleItemPosition++;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList2.removeAll(this.f30383a);
        this.f30383a = arrayList;
        for (int i = 0; i < arrayList2.size(); i++) {
            int itemType = this.f30386d.get(i).getItemType();
            if (itemType == 6) {
                str = C8911g.f29055ap;
            } else if (itemType == 7) {
                str = C8911g.f29049aj;
            } else if (itemType == 10) {
                str = C8911g.f29057ar;
            } else {
                return;
            }
            C10633an.m36595a().m36584a(str, C10633an.m36595a().m36576b(str, 0) + 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        m40935n();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        m40951f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m40951f() {
        m40949g();
        m40941k();
        m40939l();
        m40947h();
        m40945i();
    }

    /* renamed from: g */
    private void m40949g() {
        this.refreshLayout.mo33368b(true);
        this.f30384b = 1;
    }

    /* renamed from: h */
    private void m40947h() {
        C8940b.m41306a(C8915i.f29346ec, Marquee.class).m41253a(new RequestCallback<Marquee>() { // from class: com.one.cucumber.main.OldFeatureFragment.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<Marquee> baseModel2, boolean z) {
                if (!OldFeatureFragment.this.f30395m) {
                    OldFeatureFragment.this.m40962c(baseModel2.dataList);
                }
            }
        });
    }

    /* renamed from: i */
    private void m40945i() {
        C8940b.m41306a(C8915i.f29369o, MovBean.class).m41254a(2).m41253a(new RequestCallback<MovBean>() { // from class: com.one.cucumber.main.OldFeatureFragment.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<MovBean> baseModel2, boolean z) {
                if (z) {
                    int i = 4;
                    try {
                        i = new JSONObject(baseModel2.result).getInt("todayNewMov");
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    OldFeatureFragment.this.m40978a(baseModel2.dataList, i);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                OldFeatureFragment.this.f30391i.showLoadSuccess();
                OldFeatureFragment.this.m40943j();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m40943j() {
        C8940b.m41306a(C8915i.f29247cJ, HomeCombineBean.class).m41253a(new RequestCallback<HomeCombineBean>() { // from class: com.one.cucumber.main.OldFeatureFragment.6
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<HomeCombineBean> baseModel2, boolean z) {
                OldFeatureFragment.this.m40956d(baseModel2.dataList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                OldFeatureFragment.this.f30391i.showLoadSuccess();
                OldFeatureFragment.this.refreshLayout.mo33366c();
            }
        });
    }

    /* renamed from: k */
    private void m40941k() {
        this.f30389g = C10606a.m36724b(7);
    }

    /* renamed from: l */
    private void m40939l() {
        m40980a(C10606a.m36724b(1));
    }

    /* renamed from: a */
    private void m40980a(ArrayList<ADBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            m40971b(arrayList);
        }
    }

    /* renamed from: b */
    private void m40971b(ArrayList<ADBean> arrayList) {
        if (!(arrayList == null || arrayList.size() == 0)) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                ADBean aDBean = arrayList.get(i);
                if (aDBean.getModuleId() == 1) {
                    arrayList2.add(aDBean);
                }
            }
            this.f30402t = arrayList2;
            m40954e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m40962c(ArrayList<Marquee> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            this.f30397o.m34989a();
            return;
        }
        this.f30397o.setMarqueeItems(arrayList);
        this.f30397o.m34987b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m40978a(List<MovBean> list, int i) {
        if (list != null && list.size() != 0) {
            if (list.size() > 6) {
                list = list.subList(0, 6);
            }
            C11030d dVar = new C11030d();
            dVar.m34932g(4);
            dVar.m34930h(2);
            dVar.m34936e(getResources().getString(C8607R.string.txt_classify_type_most_new));
            dVar.m34953a(i <= 0 ? "" : getResources().getString(C8607R.string.txt_more_new, Integer.valueOf(i)));
            dVar.m34937e(112);
            dVar.m34952a(list);
            dVar.m34947b(true);
            dVar.m34951a(true);
            dVar.m34943c(true);
            if (!this.f30386d.isEmpty()) {
                this.f30386d.clear();
                this.f30385c.m35529c();
            }
            m40937m();
            this.f30386d.add(dVar);
            this.f30388f.put(Integer.valueOf(dVar.m34933g()), 1);
        }
    }

    /* renamed from: m */
    private void m40937m() {
        ADBean a = C10606a.m36737a(9);
        if (a != null && !TextUtils.isEmpty(a.getThumbnail())) {
            C11030d dVar = new C11030d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(a);
            dVar.m34952a(arrayList);
            dVar.m34932g(16);
            this.f30386d.add(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m40981a(final C11030d dVar, final int i, int i2) {
        if (!this.f30406x) {
            this.f30406x = true;
            HashMap hashMap = new HashMap();
            hashMap.put("type", Integer.valueOf(i2));
            hashMap.put("selectionId", Integer.valueOf(dVar.m34946c()));
            hashMap.put(NavActivity.f31012a, Integer.valueOf(dVar.m34933g()));
            hashMap.put(ShortVideoSecondLevelActivity.f35061e, this.f30388f.get(Integer.valueOf(dVar.m34933g())));
            hashMap.put(RequestParams.PAGE_SIZE, 4);
            C9314l.m40425a(this.mContext, C8915i.f29124T, new TypeToken<HttpResult<ArrayList<MovBean>>>() { // from class: com.one.cucumber.main.OldFeatureFragment.8
            }.getType(), hashMap, this.f30392j, new C9314l.AbstractC9318a<ArrayList<MovBean>>() { // from class: com.one.cucumber.main.OldFeatureFragment.7
                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35061a(HttpResult<ArrayList<MovBean>> httpResult) {
                    m40924c(httpResult);
                }

                /* renamed from: c */
                private void m40924c(HttpResult<ArrayList<MovBean>> httpResult) {
                    int intValue = ((Integer) OldFeatureFragment.this.f30388f.get(Integer.valueOf(dVar.m34933g()))).intValue();
                    if (httpResult.pageCount <= intValue) {
                        OldFeatureFragment.this.f30388f.put(Integer.valueOf(dVar.m34933g()), 1);
                    } else {
                        OldFeatureFragment.this.f30388f.put(Integer.valueOf(dVar.m34933g()), Integer.valueOf(intValue + 1));
                    }
                    if (httpResult.data != null && httpResult.data.size() != 0) {
                        dVar.m34952a(httpResult.data);
                        OldFeatureFragment.this.f30386d.set(i, dVar);
                        OldFeatureFragment.this.f30385c.notifyItemChanged(i);
                        OldFeatureFragment.this.f30406x = false;
                    }
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                    OldFeatureFragment.this.f30406x = false;
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: b */
                public void mo35059b(HttpResult<ArrayList<MovBean>> httpResult) {
                    m40924c(httpResult);
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35062a() {
                    OldFeatureFragment.this.f30406x = false;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m40956d(ArrayList<HomeCombineBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            HomeCombineBean homeCombineBean = arrayList.get(0);
            m40960c(homeCombineBean.getSquareHomeList(), homeCombineBean.getTodayNewSquare());
            m40970b(homeCombineBean.getRankingResult());
            m40969b(homeCombineBean.getMovPayRecommendList(), homeCombineBean.getMovPayRecommendCount());
            m40952e(homeCombineBean.getRecommandActorList());
            m40955d(homeCombineBean.getTodayRecommandMov());
            homeCombineBean.getWonderfulMov();
            this.f30385c.notifyDataSetChanged();
        }
    }

    /* renamed from: b */
    private void m40970b(List<RankBeans> list) {
        if (list != null && list.size() != 0) {
            C11030d dVar = new C11030d();
            dVar.m34932g(12);
            dVar.m34936e(getResources().getString(C8607R.string.txt_rank));
            dVar.m34953a(getResources().getString(C8607R.string.txt_more_rank));
            dVar.m34937e(113);
            dVar.m34952a(list);
            dVar.m34947b(true);
            dVar.m34951a(true);
            dVar.m34943c(true);
            this.f30386d.add(dVar);
        }
    }

    /* renamed from: c */
    private void m40961c(List<ChannelBean> list) {
        if (list != null && list.size() != 0) {
            C11030d dVar = new C11030d();
            dVar.m34932g(13);
            dVar.m34936e(getResources().getString(C8607R.string.txt_channel_good));
            dVar.m34937e(118);
            dVar.m34952a(list);
            dVar.m34947b(false);
            dVar.m34951a(true);
            dVar.m34943c(true);
            this.f30386d.add(dVar);
        }
    }

    /* renamed from: b */
    private void m40969b(List<PayMovieListBean> list, int i) {
        if (list != null && list.size() != 0) {
            C11030d dVar = new C11030d();
            dVar.m34932g(8);
            dVar.m34936e(getResources().getString(C8607R.string.txt_pay_movie));
            dVar.m34953a(i <= 0 ? "" : getResources().getString(C8607R.string.txt_more_pay, Integer.valueOf(i)));
            dVar.m34937e(119);
            dVar.m34952a(list);
            dVar.m34947b(false);
            dVar.m34951a(true);
            dVar.m34943c(true);
            this.f30386d.add(dVar);
        }
    }

    /* renamed from: d */
    private void m40955d(List<DayRecommendBean> list) {
        if (list != null && list.size() != 0) {
            C11030d dVar = new C11030d();
            dVar.m34932g(11);
            dVar.m34936e(getResources().getString(C8607R.string.txt_today_recommend));
            dVar.m34937e(117);
            dVar.m34952a(list);
            dVar.m34947b(false);
            dVar.m34951a(true);
            dVar.m34943c(true);
            this.f30386d.add(dVar);
        }
    }

    /* renamed from: e */
    private void m40952e(List<ChannelAvStarNewBean> list) {
        if (list != null && list.size() != 0) {
            C11030d dVar = new C11030d();
            dVar.m34932g(9);
            dVar.m34936e(getResources().getString(C8607R.string.txt_channel_recommend_star));
            dVar.m34953a(list.get(0).getTuijianCnt() <= 0 ? "" : getResources().getString(C8607R.string.txt_more_av, Integer.valueOf(list.get(0).getTuijianCnt())));
            dVar.m34937e(116);
            dVar.m34952a(list.get(0).getActors());
            dVar.m34947b(true);
            dVar.m34951a(true);
            dVar.m34943c(true);
            this.f30386d.add(dVar);
        }
    }

    /* renamed from: c */
    private void m40960c(List<CommunityBean> list, int i) {
        if (list != null && list.size() != 0) {
            C11030d dVar = new C11030d();
            dVar.m34932g(14);
            dVar.m34936e("社区：免费帖子");
            dVar.m34953a(i <= 0 ? "" : getResources().getString(C8607R.string.txt_more_square, Integer.valueOf(i)));
            dVar.m34937e(120);
            dVar.m34952a(list);
            dVar.m34947b(false);
            dVar.m34951a(true);
            dVar.m34943c(true);
            this.f30386d.add(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m40935n() {
        if (!this.f30393k) {
            this.f30393k = true;
            HashMap hashMap = new HashMap();
            hashMap.put("selectionNo", Integer.valueOf(this.f30384b));
            hashMap.put("selectionSize", 3);
            C9314l.m40425a(this.mContext, C8915i.f29370p, new TypeToken<HttpResult<ArrayList<Selection>>>() { // from class: com.one.cucumber.main.OldFeatureFragment.10
            }.getType(), hashMap, this.f30392j, new C9314l.AbstractC9318a<ArrayList<Selection>>() { // from class: com.one.cucumber.main.OldFeatureFragment.9
                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35061a(HttpResult<ArrayList<Selection>> httpResult) {
                    OldFeatureFragment.this.m40979a(httpResult.data);
                    OldFeatureFragment.this.f30393k = false;
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                    OldFeatureFragment.this.f30393k = false;
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: b */
                public void mo35059b(HttpResult<ArrayList<Selection>> httpResult) {
                    OldFeatureFragment.this.m40979a(httpResult.data);
                    OldFeatureFragment.this.f30393k = false;
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35062a() {
                    OldFeatureFragment.this.f30393k = false;
                }
            });
        }
    }

    /* renamed from: a */
    public void m40979a(List<Selection> list) {
        ArrayList<ADBean> arrayList;
        if (list == null || list.size() == 0) {
            this.refreshLayout.mo33355f();
            return;
        }
        this.refreshLayout.mo33363d();
        this.f30384b++;
        int[] iArr = {114, 115, 115};
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Selection selection = list.get(i);
            if (!(selection == null || selection.getMovList() == null || selection.getMovList().size() <= 0)) {
                C11030d dVar = new C11030d();
                int[] iArr2 = {selection.getClsId(), selection.getNavId(), selection.getNavId()};
                dVar.m34949b(selection.getId());
                dVar.m34932g(4);
                dVar.m34941d(iArr2[selection.getSelectionType() - 1]);
                dVar.m34945c(selection.getClsId());
                dVar.m34930h(2);
                dVar.m34937e(iArr[selection.getSelectionType() - 1]);
                dVar.m34936e(selection.getName());
                dVar.m34952a(selection.getMovList());
                dVar.m34947b(true);
                dVar.m34951a(true);
                dVar.m34953a(selection.getMovCount() <= 0 ? "" : getResources().getString(C8607R.string.txt_more_count, Integer.valueOf(selection.getMovCount())));
                dVar.m34943c(true);
                this.f30388f.put(Integer.valueOf(dVar.m34933g()), 1);
                arrayList2.add(dVar);
                if ((i + 1) % 3 == 0 && (arrayList = this.f30389g) != null && arrayList.size() > 0) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(C10606a.m36722b(this.f30389g));
                    C11030d dVar2 = new C11030d();
                    dVar2.m34952a(arrayList3);
                    dVar2.m34932g(6);
                    dVar2.m34930h(0);
                    arrayList2.add(dVar2);
                }
            }
        }
        this.f30385c.addData((Collection) arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m40933o() {
        if (this.f30408z == null) {
            this.f30408z = new AnimationSet(true);
            this.f30408z.setFillAfter(true);
            TranslateAnimation translateAnimation = new TranslateAnimation(this.f30380A, 0.0f, 0.0f, 0.0f);
            translateAnimation.setStartOffset(300L);
            translateAnimation.setDuration(f30378C);
            this.f30408z.addAnimation(translateAnimation);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.5f, 1.0f);
            alphaAnimation.setStartOffset(300L);
            alphaAnimation.setDuration(f30378C);
            this.f30408z.addAnimation(alphaAnimation);
        }
        this.f30381B = true;
        this.f30396n.startAnimation(this.f30408z);
    }

    /* renamed from: p */
    private void m40931p() {
        if (this.f30407y == null) {
            this.f30407y = new AnimationSet(true);
            this.f30407y.setFillAfter(true);
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, this.f30380A, 0.0f, 0.0f);
            translateAnimation.setDuration(f30378C);
            this.f30407y.addAnimation(translateAnimation);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.5f);
            alphaAnimation.setStartOffset(f30378C);
            alphaAnimation.setDuration(100L);
            this.f30407y.addAnimation(alphaAnimation);
        }
        this.f30381B = false;
        this.f30396n.startAnimation(this.f30407y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m40967c(int i) {
        if (i == 0) {
            this.f30382E = new Timer();
            this.f30382E.schedule(new C9185a(), 1000L);
            return;
        }
        Timer timer = this.f30382E;
        if (timer != null) {
            timer.cancel();
        }
        if (this.f30381B) {
            m40931p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.main.OldFeatureFragment$a */
    /* loaded from: classes4.dex */
    public class C9185a extends TimerTask {
        C9185a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            FragmentActivity activity = OldFeatureFragment.this.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new Runnable() { // from class: com.one.cucumber.main.OldFeatureFragment.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!OldFeatureFragment.this.f30381B) {
                            OldFeatureFragment.this.m40933o();
                        }
                    }
                });
            }
        }
    }
}
