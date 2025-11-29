package com.one.cucumber.p292ui.main;

import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.PayMovieListBean;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.component.VideoTagView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.one.cucumber.ui.main.MyPayMovieListActivity */
/* loaded from: classes4.dex */
public class MyPayMovieListActivity extends BaseActivity {

    /* renamed from: a */
    private RecyclerView f32590a;

    /* renamed from: b */
    private TextView f32591b;

    /* renamed from: c */
    private SmartRefreshLayout f32592c;

    /* renamed from: d */
    private int f32593d;

    /* renamed from: e */
    private int f32594e;

    /* renamed from: f */
    private ArrayList<PayMovieListBean> f32595f;

    /* renamed from: g */
    private C9762a f32596g;

    /* renamed from: h */
    private Gloading.Holder f32597h;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f32591b.setText(getResources().getString(C8607R.string.txt_pay_movie));
        this.f32591b.setVisibility(0);
        this.f32590a.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f32597h = Gloading.getDefault().wrap(this.f32592c);
        this.f32595f = new ArrayList<>();
        this.f32596g = new C9762a(C8607R.C8611layout.card_info_history, this.f32595f);
        this.f32596g.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.main.MyPayMovieListActivity.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                PayMovieListBean payMovieListBean = (PayMovieListBean) baseQuickAdapter.getData().get(i);
                if (payMovieListBean != null) {
                    if (payMovieListBean.getMovType() == 1) {
                        VideoPlayActivity.m37181a(MyPayMovieListActivity.this.mContext, payMovieListBean.getMovId(), payMovieListBean.getMovName(), payMovieListBean.getAddress());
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
                    ShortVideoSecondLevelActivity.m37396a(MyPayMovieListActivity.this.mContext, payMovieListBean.getMyInviteCode(), arrayList, 0, false, 1, myVideoBean);
                }
            }
        });
        this.f32590a.setAdapter(this.f32596g);
        this.f32592c.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.main.-$$Lambda$MyPayMovieListActivity$jxdveCCuEXaiMV6BCRvaHSq75xs
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public final void onRefresh(AbstractC11536j jVar) {
                MyPayMovieListActivity.this.m39354b(jVar);
            }
        });
        this.f32592c.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.main.-$$Lambda$MyPayMovieListActivity$7aj7qKPLtOwe9bHh3y3wkZbVIOU
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public final void onLoadMore(AbstractC11536j jVar) {
                MyPayMovieListActivity.this.m39357a(jVar);
            }
        });
        this.f32597h.showLoading();
        m39361a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m39354b(AbstractC11536j jVar) {
        m39361a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39357a(AbstractC11536j jVar) {
        m39356b();
    }

    /* renamed from: a */
    private void m39361a() {
        this.f32592c.mo33368b(true);
        this.f32593d = 1;
        this.f32592c.mo33328t(false);
        m39353c();
    }

    /* renamed from: b */
    private void m39356b() {
        this.f32593d++;
        m39353c();
    }

    /* renamed from: c */
    private void m39353c() {
        HashMap hashMap = new HashMap();
        hashMap.put(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f32593d));
        C9314l.m40425a(this.mContext, C8915i.f29331do, new TypeToken<HttpResult<ArrayList<PayMovieListBean>>>() { // from class: com.one.cucumber.ui.main.MyPayMovieListActivity.3
        }.getType(), (Map<String, Object>) hashMap, true, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<PayMovieListBean>>() { // from class: com.one.cucumber.ui.main.MyPayMovieListActivity.2
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<PayMovieListBean>> httpResult) {
                MyPayMovieListActivity.this.m39360a(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                MyPayMovieListActivity.this.f32597h.showNetError();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<PayMovieListBean>> httpResult) {
                MyPayMovieListActivity.this.m39360a(httpResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39360a(HttpResult<ArrayList<PayMovieListBean>> httpResult) {
        this.f32597h.showLoadSuccess();
        this.f32594e = httpResult.pageCount;
        this.f32592c.mo33363d();
        this.f32592c.mo33366c();
        if (this.f32593d == this.f32594e) {
            this.f32592c.mo33355f();
        }
        ArrayList<PayMovieListBean> arrayList = httpResult.data;
        if (arrayList == null || arrayList.size() == 0) {
            if (this.f32593d == 1) {
                this.f32592c.mo33368b(false);
                this.f32597h.showEmpty();
            }
        } else if (this.f32593d == 1) {
            this.f32596g.setNewData(arrayList);
        } else {
            this.f32596g.addData((Collection) arrayList);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_pay_movie_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32590a = (RecyclerView) findViewById(C8607R.C8610id.rv_list);
        this.f32591b = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f32592c = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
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
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.main.MyPayMovieListActivity$a */
    /* loaded from: classes4.dex */
    public class C9762a extends BaseQuickAdapter<PayMovieListBean, BaseViewHolder> {
        public C9762a(int i, List list) {
            super(i, list);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, PayMovieListBean payMovieListBean) {
            C8930b.m41335b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), payMovieListBean.getCover(), C8930b.m41352a(10));
            VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
            if (videoTagView != null) {
                videoTagView.m34961a(payMovieListBean);
            }
            baseViewHolder.setText(C8607R.C8610id.tv_title, payMovieListBean.getMovName());
            baseViewHolder.setText(C8607R.C8610id.tv_count, C10724x.m35985e(payMovieListBean.getPlayCnt()));
            baseViewHolder.setText(C8607R.C8610id.tv_number, payMovieListBean.getMovSnOri().toUpperCase());
            baseViewHolder.setText(C8607R.C8610id.tv_length, C10724x.m35985e(payMovieListBean.getMins()));
        }
    }
}
