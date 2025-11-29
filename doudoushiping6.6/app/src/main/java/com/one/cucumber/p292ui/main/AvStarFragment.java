package com.one.cucumber.p292ui.main;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0213ak;
import android.support.p019v4.widget.NestedScrollView;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.C8782j;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.ChannelAvStarBean;
import com.one.cucumber.entity.ChannelAvStarNewBean;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.common.ContentRecyclerViewFragment;
import com.one.cucumber.p292ui.main.AvStarFragment;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10633an;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.zhouwei.mzbanner.MZBannerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.one.cucumber.ui.main.AvStarFragment */
/* loaded from: classes4.dex */
public class AvStarFragment extends BaseFragment {

    /* renamed from: f */
    private static final int f32127f = 9;

    /* renamed from: a */
    RecyclerView f32128a;

    /* renamed from: b */
    TextView f32129b;

    /* renamed from: c */
    private NestedScrollView f32130c;

    /* renamed from: d */
    private TextView f32131d;

    /* renamed from: e */
    private MZBannerView f32132e;

    /* renamed from: g */
    private LinearLayout f32133g;

    /* renamed from: h */
    private AbstractC11536j f32134h;

    /* renamed from: i */
    private ArrayList<ADBean> f32135i;

    /* renamed from: j */
    private Gloading.Holder f32136j;

    /* renamed from: k */
    private int[] f32137k;

    /* renamed from: l */
    private int[] f32138l;

    /* renamed from: m */
    private Map<View, Boolean> f32139m;

    /* renamed from: n */
    private MainActivity f32140n;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39724a(View view, String str) {
        if (this.f32137k != null) {
            Point point = new Point();
            getActivity().getWindowManager().getDefaultDisplay().getSize(point);
            if (!view.getLocalVisibleRect(new Rect(0, 0, point.x, (((point.y - this.f32137k[1]) + this.f32131d.getHeight()) - this.f32140n.f32510h.getHeight()) - view.getPaddingTop()))) {
                this.f32139m.put(view, true);
            } else if (this.f32139m.get(view).booleanValue()) {
                C10633an.m36595a().m36584a(str, C10633an.m36595a().m36576b(str, 0) + 1);
                this.f32139m.put(view, false);
            }
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f32139m = new HashMap();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    @AbstractC0213ak(m72228b = 23)
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(0);
        this.f32128a.setLayoutManager(linearLayoutManager);
        this.f32134h.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.main.AvStarFragment.1
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.main.AvStarFragment.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AvStarFragment.this.m39725a();
                    }
                }, 500L);
            }
        });
        this.f32132e.setBannerPageClickListener(new MZBannerView.AbstractC17433a() { // from class: com.one.cucumber.ui.main.AvStarFragment.2
            @Override // com.zhouwei.mzbanner.MZBannerView.AbstractC17433a
            /* renamed from: a */
            public void mo18252a(View view, int i) {
                AvStarFragment.this.touchAd((ADBean) AvStarFragment.this.f32135i.get(i));
            }
        });
        this.f32132e.setIndicatorAlign(MZBannerView.IndicatorAlign.RIGHT);
        this.f32132e.setIndicatorPadding(0, 0, 60, 0);
        this.f32132e.setIndicatorRes(C8607R.C8609drawable.shape_indicator_unselected, C8607R.C8609drawable.shape_indicator_selected);
        this.f32140n = (MainActivity) getActivity();
        this.f32139m.put(this.f32132e, true);
        this.f32131d.post(new Runnable() { // from class: com.one.cucumber.ui.main.AvStarFragment.3
            @Override // java.lang.Runnable
            public void run() {
                AvStarFragment.this.f32137k = new int[2];
                AvStarFragment.this.f32131d.getLocationOnScreen(AvStarFragment.this.f32137k);
            }
        });
        this.f32138l = new int[2];
        this.f32140n.f32510h.getLocationOnScreen(this.f32138l);
        this.f32130c.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.one.cucumber.ui.main.AvStarFragment.4
            @Override // android.support.p019v4.widget.NestedScrollView.OnScrollChangeListener
            public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                AvStarFragment avStarFragment = AvStarFragment.this;
                avStarFragment.m39724a(avStarFragment.f32132e, C8911g.f29050ak);
            }
        });
        this.f32136j = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$AvStarFragment$ZDq-X1sxzO5sinss8gjdTp1Uosc
            @Override // java.lang.Runnable
            public final void run() {
                AvStarFragment.this.m39709f();
            }
        });
        this.f32136j.showLoading();
        return this.f32136j.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m39709f() {
        this.f32136j.showLoading();
        m39725a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        m39725a();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        m39713d();
    }

    /* renamed from: d */
    private void m39713d() {
        this.f32132e.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.main.AvStarFragment.5
            @Override // java.lang.Runnable
            public void run() {
                AvStarFragment.this.f32132e.m18283a();
            }
        }, 3000L);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        this.f32132e.m18276b();
    }

    /* renamed from: a */
    public void m39725a() {
        this.f32135i = C10606a.m36724b(2);
        ArrayList<ADBean> arrayList = this.f32135i;
        if (arrayList == null || arrayList.size() == 0) {
            this.f32132e.setVisibility(8);
        } else {
            this.f32132e.setVisibility(0);
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < this.f32135i.size(); i++) {
                arrayList2.add(this.f32135i.get(i).getThumbnail());
            }
            this.f32132e.setPages(arrayList2, $$Lambda$AvStarFragment$zvL8AatOoHBqwrfwhfd0oV5lbXI.INSTANCE);
        }
        m39713d();
        m39718b();
        m39715c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static /* synthetic */ C8782j m39711e() {
        return new C8782j();
    }

    /* renamed from: b */
    public void m39718b() {
        C9314l.m40425a(this.mContext, C8915i.f29243cF, new TypeToken<HttpResult<ArrayList<ChannelAvStarBean.ActorDTOBean>>>() { // from class: com.one.cucumber.ui.main.AvStarFragment.7
        }.getType(), (Map<String, Object>) null, true, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<ChannelAvStarBean.ActorDTOBean>>() { // from class: com.one.cucumber.ui.main.AvStarFragment.6
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<ChannelAvStarBean.ActorDTOBean>> httpResult) {
                AvStarFragment.this.m39716b(httpResult.data);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                AvStarFragment.this.f32136j.showLoadSuccess();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<ChannelAvStarBean.ActorDTOBean>> httpResult) {
                AvStarFragment.this.m39716b(httpResult.data);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                AvStarFragment.this.f32136j.showNetError();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.main.AvStarFragment$8 */
    /* loaded from: classes4.dex */
    public class C96288 extends BaseQuickAdapter<ChannelAvStarBean.ActorDTOBean, BaseViewHolder> {
        C96288(int i, List list) {
            super(i, list);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, final ChannelAvStarBean.ActorDTOBean actorDTOBean) {
            C8930b.m41342a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_head), actorDTOBean.getPhotoUrl());
            baseViewHolder.setText(C8607R.C8610id.tv_title, actorDTOBean.getNameCn());
            int i = C8607R.C8610id.tv_date;
            baseViewHolder.setText(i, "影片数量:" + actorDTOBean.getVideosCount());
            baseViewHolder.setText(C8607R.C8610id.tv_des, actorDTOBean.getBriefIntroduction());
            baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$AvStarFragment$8$1WsaB61BOeJhsO4CS8N7hpvuxK8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AvStarFragment.C96288.this.m39707a(actorDTOBean, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m39707a(ChannelAvStarBean.ActorDTOBean actorDTOBean, View view) {
            UserSpaceActivity.m38662a(this.mContext, actorDTOBean.getMyInviteCode());
            C8932e.m41311a("发现", C9025c.C9058c.C9060b.f29899a, "演员推荐列表", actorDTOBean.getNameCn());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m39716b(ArrayList<ChannelAvStarBean.ActorDTOBean> arrayList) {
        this.f32128a.setAdapter(new C96288(C8607R.C8611layout.item_zhuanlan, arrayList));
    }

    /* renamed from: c */
    public void m39715c() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29380z);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 9, new TypeToken<ArrayList<ChannelAvStarNewBean>>() { // from class: com.one.cucumber.ui.main.AvStarFragment.9
        }.getType()));
    }

    /* renamed from: a */
    public void m39719a(ArrayList<ChannelAvStarNewBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            ContentRecyclerViewFragment contentRecyclerViewFragment = new ContentRecyclerViewFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("datas", arrayList);
            contentRecyclerViewFragment.setArguments(bundle);
            getChildFragmentManager().beginTransaction().replace(C8607R.C8610id.content_fragment_container, contentRecyclerViewFragment).commit();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        this.f32134h.mo33366c();
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 9) {
            m39719a((ArrayList) baseModel.obj);
            this.f32136j.showLoadSuccess();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        this.f32134h.mo33366c();
        this.f32136j.showLoadFailed();
        return super.handleResponseError(message);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_av_star;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32130c = (NestedScrollView) findViewById(C8607R.C8610id.channel_scrollView);
        this.f32131d = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f32132e = (MZBannerView) findViewById(C8607R.C8610id.banner_normal);
        this.f32133g = (LinearLayout) findViewById(C8607R.C8610id.channel_content);
        this.f32134h = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f32128a = (RecyclerView) findViewById(C8607R.C8610id.channel_recommon);
        this.f32129b = (TextView) findViewById(C8607R.C8610id.content_name);
    }
}
