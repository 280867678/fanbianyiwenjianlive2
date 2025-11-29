package com.one.cucumber.main;

import android.os.Bundle;
import android.support.annotation.AbstractC0213ak;
import android.support.p019v4.app.FragmentActivity;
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
import android.widget.ImageView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.ChannelAvStarNewBean;
import com.one.cucumber.entity.ChannelBean;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.DayRecommendBean;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.entity.HomeCombineBean;
import com.one.cucumber.entity.PayMovieListBean;
import com.one.cucumber.entity.Selection;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.entity.rank.RankBeans;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.avstar.AvClassifyActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.widget.C11030d;
import com.one.cucumber.widget.CommonRvUtils;
import com.tomatolive.library.http.RequestParams;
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
public class FeatureFragment extends AbsFeatureFragment {

    /* renamed from: t */
    private static final long f30282t = 500;

    /* renamed from: u */
    private static final long f30283u = 1000;

    /* renamed from: c */
    private CommonRvUtils.MultipleItemQuickAdapter f30286c;

    /* renamed from: d */
    private ArrayList<C11030d> f30287d;

    /* renamed from: f */
    private ArrayList<ADBean> f30289f;

    /* renamed from: h */
    private Gloading.Holder f30291h;

    /* renamed from: l */
    private ImageView f30295l;

    /* renamed from: m */
    private ADBean f30296m;

    /* renamed from: p */
    private AnimationSet f30299p;

    /* renamed from: q */
    private AnimationSet f30300q;

    /* renamed from: r */
    private int f30301r;

    /* renamed from: b */
    private int f30285b = 1;

    /* renamed from: e */
    private Map<Integer, Integer> f30288e = new HashMap();

    /* renamed from: g */
    private final int f30290g = 4;

    /* renamed from: i */
    private boolean f30292i = true;

    /* renamed from: j */
    private boolean f30293j = false;

    /* renamed from: k */
    private int f30294k = 0;

    /* renamed from: a */
    ArrayList<Integer> f30284a = new ArrayList<>();

    /* renamed from: n */
    private List f30297n = new ArrayList();

    /* renamed from: o */
    private boolean f30298o = false;

    /* renamed from: s */
    private boolean f30302s = true;

    /* renamed from: v */
    private Timer f30303v = new Timer();

    @Override // com.one.cucumber.main.AbsFeatureFragment
    /* renamed from: b */
    public void mo40977b() {
    }

    /* renamed from: c */
    public static FeatureFragment m41099c() {
        return new FeatureFragment();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_feature;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_float_icon);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        ADBean aDBean;
        if (view.getId() == C8607R.C8610id.iv_float_icon && (aDBean = this.f30296m) != null) {
            touchAd(aDBean);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f30295l = (ImageView) findViewById(C8607R.C8610id.iv_float_icon);
        this.f30295l.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.one.cucumber.main.FeatureFragment.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                FeatureFragment featureFragment = FeatureFragment.this;
                featureFragment.f30301r = (featureFragment.f30295l.getWidth() * 2) / 3;
                FeatureFragment.this.f30295l.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
        ADBean a = C10606a.m36737a(12);
        if (a == null || TextUtils.isEmpty(a.getThumbnail())) {
            this.f30295l.setVisibility(8);
            return;
        }
        this.f30296m = a;
        C8930b.m41336b(this.f30295l, a.getThumbnail());
        this.f30295l.setVisibility(0);
    }

    public void onEventMainThread(C9235b bVar) {
        if (bVar.f30688c == 1001) {
            this.recyclerView.scrollToPosition(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        this.refreshLayout.mo33349h();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    @AbstractC0213ak(m72228b = 23)
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f30287d = new ArrayList<>();
        this.f30291h = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.main.FeatureFragment.4
            @Override // java.lang.Runnable
            public void run() {
                FeatureFragment.this.m41093d();
            }
        });
        this.f30291h.showLoading();
        this.f30286c = CommonRvUtils.m35562a(this, this.recyclerView, this.f30287d, new CommonRvUtils.AbstractC10883b() { // from class: com.one.cucumber.main.FeatureFragment.5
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
                C11030d dVar = (C11030d) FeatureFragment.this.f30287d.get(i);
                int i3 = 1;
                switch (i2) {
                    case 112:
                        FeatureFragment.this.m41109a(dVar, i, 1);
                        return;
                    case 113:
                        if (CommonRvUtils.f37022F == 1) {
                            i3 = 5;
                        }
                        if (CommonRvUtils.f37022F == 2) {
                            i3 = 6;
                        }
                        RankActivity.m40920a(FeatureFragment.this.mContext, i3);
                        return;
                    case 114:
                        FeatureFragment.this.m41109a(dVar, i, 2);
                        return;
                    case 115:
                        FeatureFragment.this.m41109a(dVar, i, 3);
                        return;
                    case 116:
                        GridItem gridItem = new GridItem();
                        gridItem.setFilter(1);
                        gridItem.setNavid(0);
                        gridItem.setMovid(0);
                        gridItem.setNavCls(0);
                        gridItem.setClassId(0);
                        AvClassifyActivity.m40205a(FeatureFragment.this.getContext(), gridItem);
                        return;
                    default:
                        return;
                }
            }

            @Override // com.one.cucumber.widget.CommonRvUtils.AbstractC10883b
            /* renamed from: a */
            public void mo35510a(ADBean aDBean) {
                FeatureFragment.this.touchAd(aDBean);
            }

            @Override // com.one.cucumber.widget.CommonRvUtils.AbstractC10883b
            /* renamed from: b */
            public void mo35507b(ADBean aDBean) {
                if (aDBean == null) {
                    PromoteActivity.m38495a(FeatureFragment.this.mContext);
                } else {
                    FeatureFragment.this.touchAd(aDBean);
                }
            }

            @Override // com.one.cucumber.widget.CommonRvUtils.AbstractC10883b
            /* renamed from: a */
            public void mo35512a(int i) {
                FeatureFragment.this.f30286c.remove(i);
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9101y.f30069b);
            }
        });
        this.recyclerView.setNestedScrollingEnabled(false);
        this.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.main.FeatureFragment.6
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                FeatureFragment.this.m41117a(recyclerView);
                if (FeatureFragment.this.f30295l.getVisibility() == 0) {
                    FeatureFragment.this.m41118a(i);
                }
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (i2 > 0) {
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager instanceof LinearLayoutManager) {
                        int itemCount = recyclerView.getAdapter().getItemCount();
                        int findLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
                        if (findLastVisibleItemPosition > 0 && findLastVisibleItemPosition >= itemCount - 2 && !FeatureFragment.this.f30293j && FeatureFragment.this.f30294k != itemCount) {
                            FeatureFragment.this.f30294k = itemCount;
                            FeatureFragment.this.m41077k();
                        }
                    }
                }
            }
        });
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.recyclerView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.one.cucumber.main.FeatureFragment.7
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                FeatureFragment featureFragment = FeatureFragment.this;
                featureFragment.m41117a(featureFragment.recyclerView);
            }
        });
        this.recyclerView.setAdapter(this.f30286c);
        return this.f30291h.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41117a(RecyclerView recyclerView) {
        String str;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        if (findFirstCompletelyVisibleItemPosition == -1) {
            this.f30284a.clear();
            return;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        while (findFirstCompletelyVisibleItemPosition <= findLastCompletelyVisibleItemPosition) {
            arrayList.add(Integer.valueOf(findFirstCompletelyVisibleItemPosition));
            findFirstCompletelyVisibleItemPosition++;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList2.removeAll(this.f30284a);
        this.f30284a = arrayList;
        for (int i = 0; i < arrayList2.size(); i++) {
            int itemType = this.f30287d.get(i).getItemType();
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
        m41077k();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        m41093d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m41093d() {
        m41090e();
        if (!this.f30287d.isEmpty()) {
            this.f30287d.clear();
            this.f30286c.m35529c();
        }
        m41083h();
        m41081i();
        m41087f();
    }

    /* renamed from: e */
    private void m41090e() {
        this.refreshLayout.mo33368b(true);
        this.f30285b = 1;
    }

    /* renamed from: f */
    private void m41087f() {
        C8940b.m41306a(C8915i.f29369o, MovBean.class).m41254a(2).m41253a(new RequestCallback<MovBean>() { // from class: com.one.cucumber.main.FeatureFragment.8
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<MovBean> baseModel2, boolean z) {
                if (z) {
                    int i = 4;
                    try {
                        i = new JSONObject(baseModel2.result).getInt("todayNewMov");
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    FeatureFragment.this.m41106a(baseModel2.dataList, i);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                FeatureFragment.this.f30291h.showLoadSuccess();
                FeatureFragment.this.refreshLayout.mo33366c();
                FeatureFragment.this.m41077k();
            }
        });
    }

    /* renamed from: g */
    private void m41085g() {
        C8940b.m41306a(C8915i.f29247cJ, HomeCombineBean.class).m41253a(new RequestCallback<HomeCombineBean>() { // from class: com.one.cucumber.main.FeatureFragment.9
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<HomeCombineBean> baseModel2, boolean z) {
                FeatureFragment.this.m41096c(baseModel2.dataList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                FeatureFragment.this.f30291h.showLoadSuccess();
                FeatureFragment.this.refreshLayout.mo33366c();
            }
        });
    }

    /* renamed from: h */
    private void m41083h() {
        this.f30289f = C10606a.m36724b(7);
    }

    /* renamed from: i */
    private void m41081i() {
        m41108a(C10606a.m36724b(1));
    }

    /* renamed from: a */
    private void m41108a(ArrayList<ADBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            m41102b(arrayList);
        }
    }

    /* renamed from: b */
    private void m41102b(ArrayList<ADBean> arrayList) {
        if (!(arrayList == null || arrayList.size() == 0)) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                ADBean aDBean = arrayList.get(i);
                if (aDBean.getModuleId() == 1) {
                    arrayList2.add(aDBean);
                }
            }
            this.f30297n = arrayList2;
            C11030d dVar = new C11030d();
            dVar.m34939d(true);
            dVar.m34952a(arrayList2);
            dVar.m34932g(7);
            dVar.m34930h(0);
            this.f30287d.add(0, dVar);
        }
    }

    /* renamed from: j */
    private void m41079j() {
        ADBean a = C10606a.m36737a(9);
        if (a != null && !TextUtils.isEmpty(a.getThumbnail())) {
            C11030d dVar = new C11030d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(a);
            dVar.m34952a(arrayList);
            dVar.m34932g(16);
            dVar.m34941d(-1);
            this.f30287d.add(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41106a(List<MovBean> list, int i) {
        if (list != null && list.size() != 0) {
            m41079j();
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
            this.f30287d.add(dVar);
            this.f30288e.put(Integer.valueOf(dVar.m34933g()), 1);
            CommonRvUtils.MultipleItemQuickAdapter multipleItemQuickAdapter = this.f30286c;
            if (multipleItemQuickAdapter != null) {
                multipleItemQuickAdapter.notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41109a(final C11030d dVar, final int i, int i2) {
        if (!this.f30298o) {
            this.f30298o = true;
            HashMap hashMap = new HashMap();
            hashMap.put("type", Integer.valueOf(i2));
            hashMap.put("selectionId", Integer.valueOf(dVar.m34946c()));
            hashMap.put(NavActivity.f31012a, Integer.valueOf(dVar.m34933g()));
            hashMap.put(ShortVideoSecondLevelActivity.f35061e, this.f30288e.get(Integer.valueOf(dVar.m34933g())));
            hashMap.put(RequestParams.PAGE_SIZE, 4);
            C9314l.m40425a(this.mContext, C8915i.f29124T, new TypeToken<HttpResult<ArrayList<MovBean>>>() { // from class: com.one.cucumber.main.FeatureFragment.11
            }.getType(), hashMap, this.f30292i, new C9314l.AbstractC9318a<ArrayList<MovBean>>() { // from class: com.one.cucumber.main.FeatureFragment.10
                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35061a(HttpResult<ArrayList<MovBean>> httpResult) {
                    m41068c(httpResult);
                }

                /* renamed from: c */
                private void m41068c(HttpResult<ArrayList<MovBean>> httpResult) {
                    int intValue = ((Integer) FeatureFragment.this.f30288e.get(Integer.valueOf(dVar.m34933g()))).intValue();
                    if (httpResult.pageCount <= intValue) {
                        FeatureFragment.this.f30288e.put(Integer.valueOf(dVar.m34933g()), 1);
                    } else {
                        FeatureFragment.this.f30288e.put(Integer.valueOf(dVar.m34933g()), Integer.valueOf(intValue + 1));
                    }
                    if (httpResult.data != null && httpResult.data.size() != 0) {
                        dVar.m34952a(httpResult.data);
                        FeatureFragment.this.f30287d.set(i, dVar);
                        FeatureFragment.this.f30286c.notifyItemChanged(i);
                        FeatureFragment.this.f30298o = false;
                    }
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                    FeatureFragment.this.f30298o = false;
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: b */
                public void mo35059b(HttpResult<ArrayList<MovBean>> httpResult) {
                    m41068c(httpResult);
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35062a() {
                    FeatureFragment.this.f30298o = false;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m41096c(ArrayList<HomeCombineBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            HomeCombineBean homeCombineBean = arrayList.get(0);
            m41094c(homeCombineBean.getSquareHomeList(), homeCombineBean.getTodayNewSquare());
            m41101b(homeCombineBean.getRankingResult());
            m41100b(homeCombineBean.getMovPayRecommendList(), homeCombineBean.getMovPayRecommendCount());
            m41088e(homeCombineBean.getRecommandActorList());
            m41091d(homeCombineBean.getTodayRecommandMov());
            homeCombineBean.getWonderfulMov();
            this.f30286c.notifyDataSetChanged();
        }
    }

    /* renamed from: b */
    private void m41101b(List<RankBeans> list) {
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
            this.f30287d.add(dVar);
        }
    }

    /* renamed from: c */
    private void m41095c(List<ChannelBean> list) {
        if (list != null && list.size() != 0) {
            C11030d dVar = new C11030d();
            dVar.m34932g(13);
            dVar.m34936e(getResources().getString(C8607R.string.txt_channel_good));
            dVar.m34937e(118);
            dVar.m34952a(list);
            dVar.m34947b(false);
            dVar.m34951a(true);
            dVar.m34943c(true);
            this.f30287d.add(dVar);
        }
    }

    /* renamed from: b */
    private void m41100b(List<PayMovieListBean> list, int i) {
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
            this.f30287d.add(dVar);
        }
    }

    /* renamed from: d */
    private void m41091d(List<DayRecommendBean> list) {
        if (list != null && list.size() != 0) {
            C11030d dVar = new C11030d();
            dVar.m34932g(11);
            dVar.m34936e(getResources().getString(C8607R.string.txt_today_recommend));
            dVar.m34937e(117);
            dVar.m34952a(list);
            dVar.m34947b(false);
            dVar.m34951a(true);
            dVar.m34943c(true);
            this.f30287d.add(dVar);
        }
    }

    /* renamed from: e */
    private void m41088e(List<ChannelAvStarNewBean> list) {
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
            this.f30287d.add(dVar);
        }
    }

    /* renamed from: c */
    private void m41094c(List<CommunityBean> list, int i) {
        if (list != null && list.size() != 0) {
            C11030d dVar = new C11030d();
            dVar.m34932g(14);
            dVar.m34936e("社区：免费帖子，畅所欲言");
            dVar.m34953a(i <= 0 ? "" : getResources().getString(C8607R.string.txt_more_square, Integer.valueOf(i)));
            dVar.m34937e(120);
            dVar.m34952a(list);
            dVar.m34947b(false);
            dVar.m34951a(true);
            dVar.m34943c(true);
            this.f30287d.add(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m41077k() {
        if (!this.f30293j) {
            this.f30293j = true;
            HashMap hashMap = new HashMap();
            hashMap.put("selectionNo", Integer.valueOf(this.f30285b));
            hashMap.put("selectionSize", 3);
            C9314l.m40425a(this.mContext, C8915i.f29370p, new TypeToken<HttpResult<ArrayList<Selection>>>() { // from class: com.one.cucumber.main.FeatureFragment.3
            }.getType(), hashMap, this.f30292i, new C9314l.AbstractC9318a<ArrayList<Selection>>() { // from class: com.one.cucumber.main.FeatureFragment.2
                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35061a(HttpResult<ArrayList<Selection>> httpResult) {
                    FeatureFragment.this.m41107a(httpResult.data);
                    FeatureFragment.this.f30293j = false;
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                    FeatureFragment.this.f30293j = false;
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: b */
                public void mo35059b(HttpResult<ArrayList<Selection>> httpResult) {
                    FeatureFragment.this.m41107a(httpResult.data);
                    FeatureFragment.this.f30293j = false;
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35062a() {
                    FeatureFragment.this.f30293j = false;
                }
            });
        }
    }

    /* renamed from: a */
    public void m41107a(List<Selection> list) {
        ArrayList<ADBean> arrayList;
        if (list == null || list.size() == 0) {
            this.refreshLayout.mo33355f();
            return;
        }
        this.refreshLayout.mo33363d();
        this.f30285b++;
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
                this.f30288e.put(Integer.valueOf(dVar.m34933g()), 1);
                arrayList2.add(dVar);
                if ((i + 1) % 3 == 0 && (arrayList = this.f30289f) != null && arrayList.size() > 0) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(C10606a.m36722b(this.f30289f));
                    C11030d dVar2 = new C11030d();
                    dVar2.m34952a(arrayList3);
                    dVar2.m34932g(6);
                    dVar2.m34930h(0);
                    arrayList2.add(dVar2);
                }
            }
        }
        this.f30286c.addData((Collection) arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m41075l() {
        if (this.f30300q == null) {
            this.f30300q = new AnimationSet(true);
            this.f30300q.setFillAfter(true);
            TranslateAnimation translateAnimation = new TranslateAnimation(this.f30301r, 0.0f, 0.0f, 0.0f);
            translateAnimation.setStartOffset(300L);
            translateAnimation.setDuration(f30282t);
            this.f30300q.addAnimation(translateAnimation);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.5f, 1.0f);
            alphaAnimation.setStartOffset(300L);
            alphaAnimation.setDuration(f30282t);
            this.f30300q.addAnimation(alphaAnimation);
        }
        this.f30295l.startAnimation(this.f30300q);
        this.f30302s = true;
    }

    /* renamed from: m */
    private void m41073m() {
        if (this.f30299p == null) {
            this.f30299p = new AnimationSet(true);
            this.f30299p.setFillAfter(true);
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, this.f30301r, 0.0f, 0.0f);
            translateAnimation.setDuration(f30282t);
            this.f30299p.addAnimation(translateAnimation);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.5f);
            alphaAnimation.setStartOffset(f30282t);
            alphaAnimation.setDuration(100L);
            this.f30299p.addAnimation(alphaAnimation);
        }
        this.f30295l.startAnimation(this.f30299p);
        this.f30302s = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41118a(int i) {
        if (i == 0) {
            this.f30303v = new Timer();
            this.f30303v.schedule(new C9146a(), 1000L);
            return;
        }
        Timer timer = this.f30303v;
        if (timer != null) {
            timer.cancel();
        }
        if (this.f30302s) {
            m41073m();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.main.FeatureFragment$a */
    /* loaded from: classes4.dex */
    public class C9146a extends TimerTask {
        C9146a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            FragmentActivity activity = FeatureFragment.this.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new Runnable() { // from class: com.one.cucumber.main.FeatureFragment.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!FeatureFragment.this.f30302s) {
                            FeatureFragment.this.m41075l();
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onVisibleLoad() {
        CommonRvUtils.MultipleItemQuickAdapter multipleItemQuickAdapter = this.f30286c;
        if (multipleItemQuickAdapter != null) {
            multipleItemQuickAdapter.m35552a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onInvisibleLoad() {
        CommonRvUtils.MultipleItemQuickAdapter multipleItemQuickAdapter = this.f30286c;
        if (multipleItemQuickAdapter != null) {
            multipleItemQuickAdapter.m35535b();
        }
    }
}
