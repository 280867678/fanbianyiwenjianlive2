package com.one.cucumber.p292ui.main;

import android.app.Activity;
import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.util.MultiTypeDelegate;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.PayMovieListBean;
import com.one.cucumber.entity.PayMovieMultiType;
import com.one.cucumber.entity.event.RefreshAttentionEvent;
import com.one.cucumber.entity.event.RefreshAttentionRedPointEvent;
import com.one.cucumber.entity.event.RefreshUploadVideosEvent;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.main.PayMovieListActivity;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10709n;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.component.AttentionStateButton;
import com.one.cucumber.widget.component.VideoTagView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.one.cucumber.ui.main.PayMovieListActivity */
/* loaded from: classes4.dex */
public class PayMovieListActivity extends BaseActivity {

    /* renamed from: a */
    private RecyclerView f32602a;

    /* renamed from: b */
    private TextView f32603b;

    /* renamed from: c */
    private SmartRefreshLayout f32604c;

    /* renamed from: d */
    private int f32605d;

    /* renamed from: e */
    private int f32606e;

    /* renamed from: f */
    private BaseQuickAdapter<PayMovieMultiType, BaseViewHolder> f32607f;

    /* renamed from: g */
    private Gloading.Holder f32608g;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f32603b.setText(getResources().getString(C8607R.string.txt_pay_movie));
        this.f32603b.setVisibility(0);
        this.f32602a.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f32608g = Gloading.getDefault().wrap(this.f32604c);
        this.f32607f = new C9766a();
        this.f32607f.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$PayMovieListActivity$3p2gAGOP2WOIcB2PmftKxEiMtio
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                PayMovieListActivity.this.m39349a(baseQuickAdapter, view, i);
            }
        });
        this.f32607f.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.main.PayMovieListActivity.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                PayMovieListBean payMovieListBean = (PayMovieListBean) ((PayMovieMultiType) baseQuickAdapter.getItem(i)).getData();
                if (payMovieListBean != null) {
                    int id = view.getId();
                    int i2 = C8607R.C8610id.iv_comment;
                    String str = C9025c.C9030ac.f29769j;
                    if (id == i2 || view.getId() == C8607R.C8610id.tv_comment) {
                        String[] strArr = new String[3];
                        strArr[0] = C9025c.C9030ac.f29764e;
                        if (payMovieListBean.getMovType() != 1) {
                            str = C9025c.C9030ac.f29770k;
                        }
                        strArr[1] = str;
                        strArr[2] = payMovieListBean.getMovId() + C10724x.m35987d(payMovieListBean.getMovName());
                        C8932e.m41311a("首页", C9025c.C9030ac.f29760a, strArr);
                    } else {
                        String[] strArr2 = new String[3];
                        strArr2[0] = C9025c.C9030ac.f29761b;
                        if (payMovieListBean.getMovType() != 1) {
                            str = C9025c.C9030ac.f29770k;
                        }
                        strArr2[1] = str;
                        strArr2[2] = payMovieListBean.getMovId() + C10724x.m35987d(payMovieListBean.getMovName());
                        C8932e.m41311a("首页", C9025c.C9030ac.f29760a, strArr2);
                    }
                    if (payMovieListBean.getMovType() == 1) {
                        VideoPlayActivity.m37181a(PayMovieListActivity.this.mContext, payMovieListBean.getMovId(), payMovieListBean.getMovName(), payMovieListBean.getAddress());
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    MyVideoBean myVideoBean = new MyVideoBean();
                    myVideoBean.setUploadIcon(payMovieListBean.getIcon());
                    myVideoBean.setUploadInviteCode(payMovieListBean.getMyInviteCode());
                    myVideoBean.setUploadName(payMovieListBean.getNickName());
                    myVideoBean.setState(payMovieListBean.isHasAtten() ? 1 : 0);
                    myVideoBean.setAddress(payMovieListBean.getAddress());
                    myVideoBean.setMovName(payMovieListBean.getMovName());
                    myVideoBean.setCover(payMovieListBean.getCover());
                    myVideoBean.setFavorCnt(payMovieListBean.getFavoCnt());
                    myVideoBean.setHasFavor(payMovieListBean.isHasFavor());
                    myVideoBean.setCommentCnt(payMovieListBean.getDisCnt());
                    myVideoBean.setMovDesc(payMovieListBean.getMovName());
                    myVideoBean.setMovId(payMovieListBean.getMovId());
                    myVideoBean.setTag(payMovieListBean.getTag());
                    arrayList.add(myVideoBean);
                    ShortVideoSecondLevelActivity.m37396a(PayMovieListActivity.this.mContext, payMovieListBean.getMyInviteCode(), arrayList, 0, false, 1, myVideoBean);
                }
            }
        });
        this.f32602a.setAdapter(this.f32607f);
        this.f32604c.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.main.-$$Lambda$PayMovieListActivity$BsbfLz42tnYCv_UltwVjRO9mh8U
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public final void onRefresh(AbstractC11536j jVar) {
                PayMovieListActivity.this.m39342b(jVar);
            }
        });
        this.f32604c.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.main.-$$Lambda$PayMovieListActivity$CYaRnZeZH0aB30psBX9E711Kt8A
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public final void onLoadMore(AbstractC11536j jVar) {
                PayMovieListActivity.this.m39345a(jVar);
            }
        });
        this.f32608g.showLoading();
        m39350a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39349a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        PayMovieListBean payMovieListBean = (PayMovieListBean) ((PayMovieMultiType) baseQuickAdapter.getItem(i)).getData();
        int id = view.getId();
        if (id == C8607R.C8610id.iv_head) {
            C8932e.m41311a("首页", C9025c.C9030ac.f29760a, C9025c.C9030ac.f29768i, C9025c.C9030ac.f29773n, payMovieListBean.getMovId() + payMovieListBean.getNickName());
            UserSpaceActivity.m38661a(this.mContext, payMovieListBean.getMyInviteCode(), C9025c.C9029ab.f29751a);
        } else if (id == C8607R.C8610id.iv_share || id == C8607R.C8610id.tv_share) {
            String[] strArr = new String[3];
            strArr[0] = C9025c.C9030ac.f29765f;
            strArr[1] = payMovieListBean.getMovType() == 1 ? C9025c.C9030ac.f29769j : C9025c.C9030ac.f29770k;
            strArr[2] = payMovieListBean.getMovId() + C10724x.m35987d(payMovieListBean.getMovName());
            C8932e.m41311a("首页", C9025c.C9030ac.f29760a, strArr);
            C10537c.m36884a(this.mContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m39342b(AbstractC11536j jVar) {
        m39350a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39345a(AbstractC11536j jVar) {
        m39344b();
    }

    /* renamed from: a */
    private void m39350a() {
        this.f32604c.mo33368b(true);
        this.f32605d = 1;
        this.f32604c.mo33328t(false);
        m39341c();
    }

    /* renamed from: b */
    private void m39344b() {
        this.f32605d++;
        m39341c();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.iv_back) {
            C8932e.m41311a("首页", C9025c.C9030ac.f29760a, C9025c.C9030ac.f29762c);
            finish();
        }
    }

    /* renamed from: c */
    private void m39341c() {
        HashMap hashMap = new HashMap();
        hashMap.put(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f32605d));
        hashMap.put(RequestParams.PAGE_SIZE, 10);
        C9314l.m40425a(this.mContext, C8915i.f29325di, new TypeToken<HttpResult<ArrayList<PayMovieListBean>>>() { // from class: com.one.cucumber.ui.main.PayMovieListActivity.3
        }.getType(), (Map<String, Object>) hashMap, true, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<PayMovieListBean>>() { // from class: com.one.cucumber.ui.main.PayMovieListActivity.2
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<PayMovieListBean>> httpResult) {
                PayMovieListActivity.this.m39348a(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                PayMovieListActivity.this.f32608g.showNetError();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<PayMovieListBean>> httpResult) {
                PayMovieListActivity.this.m39348a(httpResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39348a(HttpResult<ArrayList<PayMovieListBean>> httpResult) {
        this.f32608g.showLoadSuccess();
        this.f32606e = httpResult.pageCount;
        this.f32604c.mo33363d();
        this.f32604c.mo33366c();
        if (this.f32605d == this.f32606e) {
            this.f32604c.mo33355f();
        }
        ArrayList<PayMovieListBean> arrayList = httpResult.data;
        if (arrayList != null && arrayList.size() != 0) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                PayMovieMultiType payMovieMultiType = new PayMovieMultiType();
                payMovieMultiType.setItemType(arrayList.get(i).getMovType());
                payMovieMultiType.setData(arrayList.get(i));
                arrayList2.add(payMovieMultiType);
            }
            if (this.f32605d == 1) {
                this.f32607f.setNewData(arrayList2);
            } else {
                this.f32607f.addData(arrayList2);
            }
        } else if (this.f32605d == 1) {
            this.f32608g.showEmpty();
            this.f32604c.mo33368b(false);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_pay_movie_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32602a = (RecyclerView) findViewById(C8607R.C8610id.rv_list);
        this.f32603b = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f32604c = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.main.PayMovieListActivity$a */
    /* loaded from: classes4.dex */
    public class C9766a extends BaseQuickAdapter<PayMovieMultiType, BaseViewHolder> {
        C9766a() {
            super((List) null);
            setMultiTypeDelegate(new MultiTypeDelegate<PayMovieMultiType>() { // from class: com.one.cucumber.ui.main.PayMovieListActivity.a.1
                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public int getItemType(PayMovieMultiType payMovieMultiType) {
                    return payMovieMultiType.getItemType();
                }
            });
            getMultiTypeDelegate().registerItemType(1, C8607R.C8611layout.item_pay_movie_normal).registerItemType(2, C8607R.C8611layout.item_pay_movie_normal);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(final BaseViewHolder baseViewHolder, PayMovieMultiType payMovieMultiType) {
            baseViewHolder.addOnClickListener(C8607R.C8610id.iv_head);
            baseViewHolder.addOnClickListener(C8607R.C8610id.iv_like);
            baseViewHolder.addOnClickListener(C8607R.C8610id.tv_like);
            baseViewHolder.addOnClickListener(C8607R.C8610id.iv_share);
            baseViewHolder.addOnClickListener(C8607R.C8610id.tv_share);
            final PayMovieListBean payMovieListBean = (PayMovieListBean) payMovieMultiType.getData();
            ((UserBadgeView) baseViewHolder.getView(C8607R.C8610id.view_badge)).m35142a(payMovieListBean);
            C8930b.m41342a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_head), payMovieListBean.getIcon());
            C8930b.m41333c((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), payMovieListBean.getCover());
            baseViewHolder.setText(C8607R.C8610id.tv_length, C10724x.m35985e(payMovieListBean.getMins()));
            baseViewHolder.setText(C8607R.C8610id.tv_comment, C10724x.m35986e(payMovieListBean.getDisCnt()));
            baseViewHolder.setText(C8607R.C8610id.tv_like, C10724x.m35986e(payMovieListBean.getFavoCnt()));
            baseViewHolder.setText(C8607R.C8610id.tv_title, payMovieListBean.getMovName());
            baseViewHolder.setText(C8607R.C8610id.tv_username, payMovieListBean.getNickName());
            int i = C8607R.C8610id.tv_fans;
            baseViewHolder.setText(i, C10709n.m36136a(C10709n.f36361c, payMovieListBean.getFansNum() + "", this.mContext.getString(C8607R.string.fans_number)));
            VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
            if (videoTagView != null) {
                videoTagView.m34960a(payMovieListBean, true);
            }
            m39339a(baseViewHolder.getView(C8607R.C8610id.tv_attention), payMovieListBean.isHasAtten());
            baseViewHolder.getView(C8607R.C8610id.tv_like).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.PayMovieListActivity.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C10537c.m36867b(C9766a.this.mContext) && !payMovieListBean.isHasFavor()) {
                        baseViewHolder.setImageResource(C8607R.C8610id.iv_like, payMovieListBean.isHasFavor() ? C8607R.C8609drawable.common_icon_collect_normal : C8607R.C8609drawable.common_icon_collect_selected);
                        BaseViewHolder baseViewHolder2 = baseViewHolder;
                        int i2 = C8607R.C8610id.tv_like;
                        baseViewHolder2.setText(i2, (payMovieListBean.getFavoCnt() + 1) + "");
                        PayMovieListBean payMovieListBean2 = payMovieListBean;
                        payMovieListBean2.setHasFavor(payMovieListBean2.isHasFavor() ^ true);
                        C10537c.m36889a(payMovieListBean.getMovId(), PayMovieListActivity.this);
                        String[] strArr = new String[3];
                        strArr[0] = C9025c.C9030ac.f29763d;
                        strArr[1] = payMovieListBean.getMovType() == 1 ? C9025c.C9030ac.f29769j : C9025c.C9030ac.f29770k;
                        strArr[2] = payMovieListBean.getMovId() + C10724x.m35987d(payMovieListBean.getMovName());
                        C8932e.m41311a("首页", C9025c.C9030ac.f29760a, strArr);
                    }
                }
            });
            baseViewHolder.getView(C8607R.C8610id.iv_like).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.PayMovieListActivity.a.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C10537c.m36867b(C9766a.this.mContext) && !payMovieListBean.isHasFavor()) {
                        baseViewHolder.setImageResource(C8607R.C8610id.iv_like, payMovieListBean.isHasFavor() ? C8607R.C8609drawable.common_icon_collect_normal : C8607R.C8609drawable.common_icon_collect_selected);
                        BaseViewHolder baseViewHolder2 = baseViewHolder;
                        int i2 = C8607R.C8610id.tv_like;
                        baseViewHolder2.setText(i2, (payMovieListBean.getFavoCnt() + 1) + "");
                        PayMovieListBean payMovieListBean2 = payMovieListBean;
                        payMovieListBean2.setHasFavor(payMovieListBean2.isHasFavor() ^ true);
                        C10537c.m36889a(payMovieListBean.getMovId(), PayMovieListActivity.this);
                        String[] strArr = new String[3];
                        strArr[0] = C9025c.C9030ac.f29763d;
                        strArr[1] = payMovieListBean.getMovType() == 1 ? C9025c.C9030ac.f29769j : C9025c.C9030ac.f29770k;
                        strArr[2] = payMovieListBean.getMovId() + C10724x.m35987d(payMovieListBean.getMovName());
                        C8932e.m41311a("首页", C9025c.C9030ac.f29760a, strArr);
                    }
                }
            });
            baseViewHolder.getView(C8607R.C8610id.tv_attention).setOnClickListener(new View$OnClickListenerC97704(payMovieListBean, baseViewHolder));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.one.cucumber.ui.main.PayMovieListActivity$a$4 */
        /* loaded from: classes4.dex */
        public class View$OnClickListenerC97704 implements View.OnClickListener {

            /* renamed from: a */
            final /* synthetic */ PayMovieListBean f32621a;

            /* renamed from: b */
            final /* synthetic */ BaseViewHolder f32622b;

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public static /* synthetic */ void m39327a(Object obj) {
            }

            View$OnClickListenerC97704(PayMovieListBean payMovieListBean, BaseViewHolder baseViewHolder) {
                this.f32621a = payMovieListBean;
                this.f32622b = baseViewHolder;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C10537c.m36867b(C9766a.this.mContext)) {
                    if (this.f32621a.isHasAtten()) {
                        Activity activity = (Activity) C9766a.this.mContext;
                        final PayMovieListBean payMovieListBean = this.f32621a;
                        final BaseViewHolder baseViewHolder = this.f32622b;
                        C11042g.m34867a(activity, new AbstractC10556h() { // from class: com.one.cucumber.ui.main.-$$Lambda$PayMovieListActivity$a$4$KQ4Wd3pO1QdCf9ZmfI1agmtI5Vc
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public final void refreshAction(Object obj) {
                                PayMovieListActivity.C9766a.View$OnClickListenerC97704.this.m39328a(payMovieListBean, baseViewHolder, obj);
                            }
                        }, $$Lambda$PayMovieListActivity$a$4$3yEP3bApQ8QWBVby0QYo9jhKY.INSTANCE, null, C9766a.this.mContext.getResources().getString(C8607R.string.cancel_attention), "", C9766a.this.mContext.getResources().getString(C8607R.string.pay_txt_confirm), C9766a.this.mContext.getResources().getString(C8607R.string.cancel), false);
                        return;
                    }
                    FansBean fansBean = new FansBean();
                    fansBean.setMyInviteCode(this.f32621a.getMyInviteCode());
                    fansBean.setIcon(this.f32621a.getIcon());
                    fansBean.setName(this.f32621a.getNickName());
                    fansBean.setType(2);
                    EventBus.getDefault().post(new RefreshAttentionRedPointEvent(true));
                    EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean, -1));
                    EventBus.getDefault().post(new RefreshAttentionEvent(fansBean.getMyInviteCode(), 1));
                    PayMovieListBean payMovieListBean2 = this.f32621a;
                    payMovieListBean2.setHasAtten(!payMovieListBean2.isHasAtten());
                    C9766a.this.m39339a(this.f32622b.getView(C8607R.C8610id.tv_attention), this.f32621a.isHasAtten());
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public /* synthetic */ void m39328a(PayMovieListBean payMovieListBean, BaseViewHolder baseViewHolder, Object obj) {
                FansBean fansBean = new FansBean();
                fansBean.setMyInviteCode(payMovieListBean.getMyInviteCode());
                fansBean.setIcon(payMovieListBean.getIcon());
                fansBean.setName(payMovieListBean.getNickName());
                fansBean.setType(0);
                EventBus.getDefault().post(new RefreshAttentionRedPointEvent(true));
                EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean, -1));
                EventBus.getDefault().post(new RefreshAttentionEvent(fansBean.getMyInviteCode(), 0));
                payMovieListBean.setHasAtten(!payMovieListBean.isHasAtten());
                C9766a.this.m39339a(baseViewHolder.getView(C8607R.C8610id.tv_attention), payMovieListBean.isHasAtten());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m39339a(View view, boolean z) {
            if (view instanceof AttentionStateButton) {
                ((AttentionStateButton) view).setAttentionState(z ? AttentionStateButton.AttentionState.FOLLOWED : AttentionStateButton.AttentionState.FOLLOW);
            }
        }
    }
}
