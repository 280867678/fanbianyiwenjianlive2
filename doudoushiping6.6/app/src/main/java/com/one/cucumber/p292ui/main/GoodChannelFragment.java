package com.one.cucumber.p292ui.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.Fragment;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.util.MultiTypeDelegate;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8614a;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.ChannelBean;
import com.one.cucumber.entity.DownloadMove;
import com.one.cucumber.entity.GIfBean;
import com.one.cucumber.entity.event.ChangeSnoriInputStateEvent;
import com.one.cucumber.entity.event.GoodColumnEvent;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.main.GoodChannelFragment;
import com.one.cucumber.p292ui.mine.C9989d;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.CommunityDetailActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.AbstractC10715s;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10712p;
import com.one.cucumber.utils.C10716t;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.C11060k;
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
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.main.GoodChannelFragment */
/* loaded from: classes4.dex */
public class GoodChannelFragment extends BaseFragment {

    /* renamed from: a */
    private ArrayList<C11060k> f32353a;

    /* renamed from: b */
    private BaseQuickAdapter<C11060k, BaseViewHolder> f32354b;

    /* renamed from: c */
    private RecyclerView f32355c;

    /* renamed from: d */
    private SmartRefreshLayout f32356d;

    /* renamed from: e */
    private Gloading.Holder f32357e;

    /* renamed from: f */
    private ArrayList<ADBean> f32358f;

    /* renamed from: g */
    private TextView f32359g;

    /* renamed from: h */
    private ImageView f32360h;

    /* renamed from: i */
    private ImageView f32361i;

    /* renamed from: j */
    private int f32362j;

    /* renamed from: k */
    private ImageView f32363k;

    /* renamed from: l */
    private ChannelBean f32364l;

    /* renamed from: m */
    private int f32365m;

    /* renamed from: n */
    private ImageView f32366n;

    /* renamed from: o */
    private int f32367o = -1;

    /* renamed from: p */
    private int f32368p = -1;

    /* renamed from: q */
    private List<Integer> f32369q = new ArrayList();

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_good_channel;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32355c = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
        this.f32356d = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f32359g = (TextView) findViewById(C8607R.C8610id.tv_tips);
        this.f32360h = (ImageView) findViewById(C8607R.C8610id.iv_close);
        this.f32361i = (ImageView) findViewById(C8607R.C8610id.iv_tips_bg);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_close, C8607R.C8610id.ll_upload);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.iv_close) {
            this.f32359g.setVisibility(8);
            this.f32360h.setVisibility(8);
            this.f32361i.setVisibility(8);
            C8614a.f27781a = false;
        } else if (view.getId() == C8607R.C8610id.ll_upload) {
            C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29936k);
            C10680c.m36343a((Activity) getActivity(), (Fragment) this);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C10680c.m36335a(getContext(), intent, i, i2);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f32357e = Gloading.getDefault().wrap(super.onCreateView(layoutInflater, viewGroup, bundle)).withRetry(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$GoodChannelFragment$SfxARlN7VJJC7yIRYAbpJXTvI9k
            @Override // java.lang.Runnable
            public final void run() {
                GoodChannelFragment.this.m39497f();
            }
        });
        this.f32356d.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.main.-$$Lambda$GoodChannelFragment$M-9eKlJ3KeaRtx7yG0Szr3iz12I
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public final void onRefresh(AbstractC11536j jVar) {
                GoodChannelFragment.this.m39507b(jVar);
            }
        });
        this.f32357e.showLoading();
        this.f32356d.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.main.-$$Lambda$GoodChannelFragment$vn066sIuznhlVUAlhvGBftvlBMY
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public final void onLoadMore(AbstractC11536j jVar) {
                GoodChannelFragment.this.m39519a(jVar);
            }
        });
        m39514b();
        int i = 0;
        this.f32359g.setVisibility(C8614a.f27781a ? 0 : 8);
        this.f32360h.setVisibility(C8614a.f27781a ? 0 : 8);
        ImageView imageView = this.f32361i;
        if (!C8614a.f27781a) {
            i = 8;
        }
        imageView.setVisibility(i);
        this.f32359g.setText(Html.fromHtml(getResources().getString(C8607R.string.txt_good_channel_tips)));
        m39536a();
        this.f32355c.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.1
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                super.onScrollStateChanged(recyclerView, i2);
                GoodChannelFragment.this.m39496f(i2);
            }
        });
        return this.f32357e.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m39497f() {
        this.f32357e.showLoading();
        m39536a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m39507b(AbstractC11536j jVar) {
        m39536a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39519a(AbstractC11536j jVar) {
        m39506c();
    }

    /* renamed from: a */
    private void m39536a() {
        this.f32353a.clear();
        this.f32369q.clear();
        this.f32362j = 1;
        this.f32356d.mo33368b(true);
        m39503d();
        m39506c();
    }

    /* renamed from: b */
    private void m39514b() {
        this.f32353a = new ArrayList<>();
        this.f32355c.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f32354b = new MultiDelegateAdapter();
        this.f32354b.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$GoodChannelFragment$JzjD2kkPrL7A-oUgwveJZVWCILs
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                GoodChannelFragment.this.m39532a(baseQuickAdapter, view, i);
            }
        });
        this.f32355c.setAdapter(this.f32354b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39532a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        UserSpaceActivity.m38661a(this.mContext, ((ChannelBean) this.f32353a.get(i).m34824a()).getMyInviteCode(), C9025c.C9052b.C9055c.f29877g);
    }

    /* renamed from: c */
    private void m39506c() {
        HashMap hashMap = new HashMap();
        hashMap.put(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f32362j));
        hashMap.put(RequestParams.PAGE_SIZE, 10);
        C9314l.m40425a(this.mContext, C8915i.f29242cE, new TypeToken<HttpResult<ArrayList<ChannelBean>>>() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.10
        }.getType(), (Map<String, Object>) hashMap, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<ChannelBean>>() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.9
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<ChannelBean>> httpResult) {
                GoodChannelFragment.this.m39530a(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                GoodChannelFragment.this.f32356d.mo33366c();
                GoodChannelFragment.this.f32356d.mo33363d();
                GoodChannelFragment.this.f32357e.showNetError();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<ChannelBean>> httpResult) {
                GoodChannelFragment.this.m39530a(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                GoodChannelFragment.this.f32357e.showNetError();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39530a(HttpResult<ArrayList<ChannelBean>> httpResult) {
        ADBean b;
        this.f32356d.mo33366c();
        this.f32356d.mo33363d();
        if (httpResult.pageCount <= this.f32362j) {
            this.f32356d.mo33355f();
        }
        ArrayList<ChannelBean> arrayList = httpResult.data;
        this.f32357e.showLoadSuccess();
        if (arrayList == null || arrayList.size() == 0) {
            if (this.f32362j == 1) {
                this.f32357e.showEmpty();
            }
            this.f32356d.mo33355f();
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            if ((i == 4 || (i - 4) % 10 == 0) && (b = C10606a.m36722b(this.f32358f)) != null) {
                C11060k kVar = new C11060k();
                kVar.m34823a(2);
                kVar.m34822a((C11060k) b);
                arrayList2.add(kVar);
            }
            C11060k kVar2 = new C11060k();
            kVar2.m34823a(1);
            kVar2.m34822a((C11060k) arrayList.get(i));
            arrayList2.add(kVar2);
        }
        if (this.f32362j == 1) {
            this.f32354b.setNewData(arrayList2);
        } else {
            this.f32354b.addData(arrayList2);
        }
        this.f32353a.addAll(arrayList2);
        this.f32362j++;
        this.f32367o = -1;
        this.f32368p = -1;
        m39496f(0);
    }

    /* renamed from: a */
    private void m39518a(String str, String str2, long j) {
        new C10716t().m36086a(this.mContext, str, str2, j, new AbstractC10715s() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.11
            @Override // com.one.cucumber.utils.AbstractC10715s
            /* renamed from: a */
            public void mo36075a(int i) {
            }

            @Override // com.one.cucumber.utils.AbstractC10715s
            /* renamed from: a */
            public void mo36076a() {
                GoodChannelFragment.this.m39515a(false);
            }

            @Override // com.one.cucumber.utils.AbstractC10715s
            /* renamed from: a */
            public void mo36069a(String str3) {
                C10650ay.m36467a(GoodChannelFragment.this.getString(C8607R.string.txt_pic_downloaded));
                GoodChannelFragment.this.m39515a(true);
            }

            @Override // com.one.cucumber.utils.AbstractC10715s
            /* renamed from: b */
            public void mo36068b() {
                C10650ay.m36467a(C9025c.C9102z.C9105c.f30094k);
            }
        }, $$Lambda$GoodChannelFragment$pkxh1JZJN0qjwqD3EfWLMBo3fgs.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static /* synthetic */ void m39500e() {
        C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29935j);
    }

    /* renamed from: d */
    private void m39503d() {
        this.f32358f = C10606a.m36724b(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39533a(int i, final String str, final long j) {
        HashMap hashMap = new HashMap();
        hashMap.put(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(i));
        C9314l.m40421a(this.mContext, C8915i.f29246cI, new TypeToken<HttpResult<ArrayList<GIfBean>>>() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.13
        }.getType(), false, (Map<String, Object>) hashMap, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<GIfBean>>() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.12
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<GIfBean>> httpResult) {
                GoodChannelFragment.this.m39516a(httpResult.data, str, j);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                if (responseThrowable.code == -2) {
                    C8932e.m41311a("发现", C9025c.C9066f.C9067a.f29920a, C9025c.C9066f.C9067a.f29921b);
                }
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<GIfBean>> httpResult) {
                GoodChannelFragment.this.m39516a(httpResult.data, str, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39516a(ArrayList<GIfBean> arrayList, String str, long j) {
        if (arrayList != null && arrayList.size() != 0) {
            m39518a(arrayList.get(0).getDownAddr(), str, j);
            C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, "保存GIF到相册");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39531a(final ChannelBean channelBean) {
        HashMap hashMap = new HashMap();
        hashMap.put("movId", Integer.valueOf(channelBean.getMovId()));
        C9314l.m40421a(this.mContext, C8915i.f29108D, new TypeToken<HttpResult<ArrayList<DownloadMove>>>() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.15
        }.getType(), false, (Map<String, Object>) hashMap, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<DownloadMove>>() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.14
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<DownloadMove>> httpResult) {
                GoodChannelFragment.this.m39517a(httpResult.data, channelBean);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                C11042g.m34867a((Activity) GoodChannelFragment.this.mContext, new AbstractC10556h() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.14.1
                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                    public void refreshAction(Object obj) {
                        C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                        PromoteActivity.m38495a(GoodChannelFragment.this.mContext);
                    }
                }, new AbstractC10556h() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.14.2
                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                    public void refreshAction(Object obj) {
                        C8932e.m41311a("我的", "VIP", C9025c.C9102z.C9119q.f30222b);
                        VipRechargeActivity.m38389a(GoodChannelFragment.this.mContext);
                    }
                }, null, GoodChannelFragment.this.mContext.getString(C8607R.string.null_remaining_download_times), GoodChannelFragment.this.mContext.getString(C8607R.string.null_remaining_download_times_des), GoodChannelFragment.this.mContext.getString(C8607R.string.free_access_number), GoodChannelFragment.this.mContext.getString(C8607R.string.txt_purchase_vip), true);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<DownloadMove>> httpResult) {
                GoodChannelFragment.this.m39517a(httpResult.data, channelBean);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39517a(ArrayList<DownloadMove> arrayList, ChannelBean channelBean) {
        if (arrayList != null && arrayList.size() != 0) {
            DownloadMove downloadMove = arrayList.get(0);
            C9989d.m38529a().m38522a(channelBean.getName(), channelBean.getId(), channelBean.getMovId(), channelBean.getCover(), downloadMove.getMovSize(), downloadMove.getMovAddress(), downloadMove.getEncryKey(), 0, channelBean.getMins(), false);
            C10650ay.m36467a(getString(C8607R.string.txt_download_mov_tips));
            C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, "下载视频");
        }
    }

    /* renamed from: com.one.cucumber.ui.main.GoodChannelFragment$MultiDelegateAdapter */
    /* loaded from: classes4.dex */
    public class MultiDelegateAdapter extends BaseQuickAdapter<C11060k, BaseViewHolder> {
        public MultiDelegateAdapter() {
            super((List) null);
            setMultiTypeDelegate(new MultiTypeDelegate<C11060k>() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.MultiDelegateAdapter.1
                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public int getItemType(C11060k kVar) {
                    return kVar.getItemType();
                }
            });
            getMultiTypeDelegate().registerItemType(1, C8607R.C8611layout.item_good_channel).registerItemType(2, C8607R.C8611layout.main_ad_layout);
        }

        /* renamed from: a */
        public void onBindViewHolder(@AbstractC0208af BaseViewHolder baseViewHolder, int i, @AbstractC0208af List<Object> list) {
            if (list.isEmpty()) {
                super.onBindViewHolder((MultiDelegateAdapter) baseViewHolder, i);
            } else if (list.get(0) instanceof Integer) {
                try {
                    ChannelBean channelBean = (ChannelBean) ((C11060k) GoodChannelFragment.this.f32353a.get(i)).m34824a();
                    ImageView imageView = (ImageView) baseViewHolder.itemView.findViewById(C8607R.C8610id.iv_img);
                    if (channelBean.isShowGif()) {
                        C8930b.m41335b(imageView, channelBean.getCover(), C8930b.m41352a(10));
                        GoodChannelFragment.this.f32366n = imageView;
                    }
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(final BaseViewHolder baseViewHolder, C11060k kVar) {
            int i;
            GoodChannelFragment goodChannelFragment;
            int i2;
            GoodChannelFragment goodChannelFragment2;
            int itemViewType = baseViewHolder.getItemViewType();
            if (itemViewType == 1) {
                final ChannelBean channelBean = (ChannelBean) kVar.m34824a();
                ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img);
                if (channelBean.getType() == 1) {
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
                baseViewHolder.addOnClickListener(C8607R.C8610id.tv_download);
                int i3 = C8607R.C8610id.tv_comment;
                baseViewHolder.setText(i3, channelBean.getDisCnt() + GoodChannelFragment.this.getString(C8607R.string.comment));
                int i4 = C8607R.C8610id.tv_good;
                baseViewHolder.setText(i4, channelBean.getUpCnt() + GoodChannelFragment.this.getString(C8607R.string.favor));
                baseViewHolder.setText(C8607R.C8610id.tv_name, channelBean.getAliasName());
                baseViewHolder.setText(C8607R.C8610id.tv_date, channelBean.getGmtCreate());
                baseViewHolder.setText(C8607R.C8610id.tv_des, channelBean.getName());
                int i5 = C8607R.C8610id.tv_submit;
                if (channelBean.getOriginalMovid() > 0) {
                    goodChannelFragment = GoodChannelFragment.this;
                    i = C8607R.string.txt_watch_ori;
                } else {
                    goodChannelFragment = GoodChannelFragment.this;
                    i = C8607R.string.txt_provide_num;
                }
                baseViewHolder.setText(i5, goodChannelFragment.getString(i));
                boolean z = false;
                baseViewHolder.setGone(C8607R.C8610id.tv_gif, channelBean.getType() == 2);
                baseViewHolder.setGone(C8607R.C8610id.iv_play, channelBean.getType() == 1);
                int i6 = C8607R.C8610id.tv_download;
                if (channelBean.getType() == 2) {
                    goodChannelFragment2 = GoodChannelFragment.this;
                    i2 = C8607R.string.txt_download_gif;
                } else {
                    goodChannelFragment2 = GoodChannelFragment.this;
                    i2 = C8607R.string.txt_download_movie;
                }
                baseViewHolder.setText(i6, goodChannelFragment2.getString(i2));
                baseViewHolder.setText(C8607R.C8610id.tv_length, this.mContext.getString(C8607R.string.play_times, channelBean.getBrowCntStr()));
                int i7 = C8607R.C8610id.iv_vip;
                if (channelBean.getVipFlag() == 1) {
                    z = true;
                }
                baseViewHolder.setGone(i7, z);
                C8930b.m41342a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_head), channelBean.getIcon());
                if (channelBean.isShowGif() || channelBean.getType() == 1) {
                    C8930b.m41335b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), channelBean.getCover(), C8930b.m41352a(10));
                    GoodChannelFragment.this.f32366n = imageView;
                } else {
                    C8930b.m41335b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), channelBean.getCover(), C8930b.m41352a(10));
                }
                baseViewHolder.addOnClickListener(C8607R.C8610id.iv_head);
                baseViewHolder.addOnClickListener(C8607R.C8610id.tv_name);
                baseViewHolder.setOnClickListener(C8607R.C8610id.tv_submit, new View.OnClickListener() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.MultiDelegateAdapter.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (channelBean.getOriginalMovid() > 0) {
                            C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29929d, channelBean.getId() + C10724x.m35987d(channelBean.getName()));
                            VideoPlayActivity.m37182a(MultiDelegateAdapter.this.mContext, channelBean.getOriginalMovid());
                            return;
                        }
                        C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29930e);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(channelBean.getCover());
                        CommunityDetailActivity.m37706a(MultiDelegateAdapter.this.mContext, channelBean.getId(), 2, arrayList);
                        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.MultiDelegateAdapter.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                EventBus.getDefault().post(new ChangeSnoriInputStateEvent(true));
                            }
                        }, 700L);
                    }
                });
                baseViewHolder.setOnClickListener(C8607R.C8610id.iv_good, new View.OnClickListener() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.MultiDelegateAdapter.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (C10537c.m36867b(MultiDelegateAdapter.this.mContext)) {
                            GoodChannelFragment.this.f32363k = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_good);
                            GoodChannelFragment.this.m39512b(channelBean.getType() == 1 ? channelBean.getMovId() : channelBean.getId(), channelBean.getType());
                            GoodChannelFragment.this.f32365m = baseViewHolder.getAdapterPosition();
                            GoodChannelFragment.this.f32364l = channelBean;
                            GoodChannelFragment.this.f32363k.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                            GoodChannelFragment.this.f32364l.setUpCnt(GoodChannelFragment.this.f32364l.getUpCnt() + 1);
                            GoodChannelFragment.this.f32364l.setHasUp(true);
                            GoodChannelFragment.this.f32354b.notifyItemChanged(GoodChannelFragment.this.f32365m);
                        }
                    }
                });
                baseViewHolder.setOnClickListener(C8607R.C8610id.tv_good, new View.OnClickListener() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.MultiDelegateAdapter.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (C10537c.m36867b(MultiDelegateAdapter.this.mContext)) {
                            GoodChannelFragment.this.f32363k = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_good);
                            GoodChannelFragment.this.m39512b(channelBean.getType() == 1 ? channelBean.getMovId() : channelBean.getId(), channelBean.getType());
                            GoodChannelFragment.this.f32365m = baseViewHolder.getAdapterPosition();
                            GoodChannelFragment.this.f32364l = channelBean;
                            GoodChannelFragment.this.f32363k.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                            GoodChannelFragment.this.f32364l.setUpCnt(GoodChannelFragment.this.f32364l.getUpCnt() + 1);
                            GoodChannelFragment.this.f32364l.setHasUp(true);
                            GoodChannelFragment.this.f32354b.notifyItemChanged(GoodChannelFragment.this.f32365m);
                        }
                    }
                });
                baseViewHolder.setOnClickListener(C8607R.C8610id.tv_download, new View.OnClickListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$GoodChannelFragment$MultiDelegateAdapter$1SnuyG-woPtXga0sd1oWfobnmHA
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GoodChannelFragment.MultiDelegateAdapter.this.m39480b(channelBean, view);
                    }
                });
                baseViewHolder.setOnClickListener(C8607R.C8610id.iv_download, new View.OnClickListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$GoodChannelFragment$MultiDelegateAdapter$0TjSC71lcaurd6rD0HsNOLKOpio
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GoodChannelFragment.MultiDelegateAdapter.this.m39482a(channelBean, view);
                    }
                });
                baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.MultiDelegateAdapter.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        GoodChannelFragment.this.f32365m = baseViewHolder.getAdapterPosition();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(channelBean.getCover());
                        CommunityDetailActivity.m37706a(MultiDelegateAdapter.this.mContext, channelBean.getId(), 2, arrayList);
                        if (channelBean.getType() == 1) {
                            C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29927b, channelBean.getId() + C10724x.m35987d(channelBean.getName()));
                            return;
                        }
                        C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29928c, channelBean.getId() + C10724x.m35987d(channelBean.getName()));
                    }
                });
                baseViewHolder.setOnClickListener(C8607R.C8610id.iv_comment, new View.OnClickListener() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.MultiDelegateAdapter.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29933h);
                        GoodChannelFragment.this.f32365m = baseViewHolder.getAdapterPosition();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(channelBean.getCover());
                        CommunityDetailActivity.m37706a(MultiDelegateAdapter.this.mContext, channelBean.getId(), 2, arrayList);
                        if (channelBean.getType() == 1) {
                            C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29927b, channelBean.getId() + C10724x.m35987d(channelBean.getName()));
                            return;
                        }
                        C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29928c, channelBean.getId() + C10724x.m35987d(channelBean.getName()));
                    }
                });
                baseViewHolder.setOnClickListener(C8607R.C8610id.tv_comment, new View.OnClickListener() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.MultiDelegateAdapter.7
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29933h);
                        GoodChannelFragment.this.f32365m = baseViewHolder.getAdapterPosition();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(channelBean.getCover());
                        CommunityDetailActivity.m37706a(MultiDelegateAdapter.this.mContext, channelBean.getId(), 2, arrayList);
                        if (channelBean.getType() == 1) {
                            C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29927b, channelBean.getId() + C10724x.m35987d(channelBean.getName()));
                            return;
                        }
                        C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29928c, channelBean.getId() + C10724x.m35987d(channelBean.getName()));
                    }
                });
                baseViewHolder.setImageResource(C8607R.C8610id.iv_good, channelBean.isHasUp() ? C8607R.C8609drawable.common_icon_collect_selected : C8607R.C8609drawable.common_icon_collect_normal);
            } else if (itemViewType == 2) {
                final ADBean aDBean = (ADBean) kVar.m34824a();
                ImageView imageView2 = (ImageView) baseViewHolder.itemView.findViewById(C8607R.C8610id.ad_image);
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$GoodChannelFragment$MultiDelegateAdapter$vJ_uSaHPfjqlTUpLA0Ky_QGR7Po
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GoodChannelFragment.MultiDelegateAdapter.this.m39483a(aDBean, view);
                    }
                });
                C8930b.m41340a(imageView2, aDBean.getThumbnail(), C8930b.m41352a(10));
                ((TextView) baseViewHolder.itemView.findViewById(C8607R.C8610id.ad_text)).setText(aDBean.getAdName());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m39480b(ChannelBean channelBean, View view) {
            if (channelBean.getType() != 2) {
                GoodChannelFragment.this.m39531a(channelBean);
            } else if (C10716t.m36078b(channelBean.getName())) {
                GoodChannelFragment.this.m39533a(channelBean.getId(), channelBean.getName(), channelBean.getSize());
            } else {
                GoodChannelFragment.this.m39533a(channelBean.getId(), channelBean.getName(), channelBean.getSize());
                C8932e.m41311a("发现", C9025c.C9066f.C9067a.f29920a, C9025c.C9066f.C9067a.f29924e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m39482a(ChannelBean channelBean, View view) {
            if (channelBean.getType() == 2) {
                if (C10716t.m36078b(channelBean.getName())) {
                    GoodChannelFragment.this.m39533a(channelBean.getId(), channelBean.getName(), channelBean.getSize());
                    return;
                }
                GoodChannelFragment.this.m39533a(channelBean.getId(), channelBean.getName(), channelBean.getSize());
                C8932e.m41311a("发现", C9025c.C9066f.C9067a.f29920a, C9025c.C9066f.C9067a.f29924e);
            } else if (C10712p.m36126a(channelBean.getId())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(channelBean.getCover());
                CommunityDetailActivity.m37706a(this.mContext, channelBean.getId(), 2, arrayList);
            } else {
                GoodChannelFragment.this.m39531a(channelBean);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m39483a(ADBean aDBean, View view) {
            GoodChannelFragment.this.touchAd(aDBean);
        }
    }

    /* renamed from: a */
    private void m39534a(int i, int i2) {
        if (i2 == 2) {
            m39499e(i);
        } else {
            m39502d(i);
        }
        C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29934i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m39512b(int i, int i2) {
        if (i2 == 2) {
            m39513b(i);
        } else {
            m39535a(i);
        }
    }

    /* renamed from: a */
    private void m39535a(int i) {
        if (C10537c.m36867b(this.mContext)) {
            C10537c.m36889a(i, this);
        }
    }

    /* renamed from: b */
    private void m39513b(int i) {
        if (C10537c.m36867b(this.mContext)) {
            HashMap hashMap = new HashMap();
            hashMap.put("movId", Integer.valueOf(i));
            hashMap.put("type", 1);
            C9314l.m40421a(this.mContext, C8915i.f29107C, new TypeToken<HttpResult<ArrayList<Object>>>() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.2
            }.getType(), false, (Map<String, Object>) hashMap, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<Object>>() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.16
                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35062a() {
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35061a(HttpResult<ArrayList<Object>> httpResult) {
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: b */
                public void mo35059b(HttpResult<ArrayList<Object>> httpResult) {
                }
            });
        }
    }

    /* renamed from: c */
    private void m39505c(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(i));
        C9314l.m40421a(this.mContext, C8915i.f29252cO, new TypeToken<HttpResult<ArrayList<Object>>>() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.4
        }.getType(), false, (Map<String, Object>) hashMap, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<Object>>() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.3
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<Object>> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<Object>> httpResult) {
            }
        });
    }

    /* renamed from: d */
    private void m39502d(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("movId", i);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C9314l.m40419a(this.mContext, C8915i.f29112H, new TypeToken<HttpResult<ArrayList<Object>>>() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.6
        }.getType(), false, true, jSONObject, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<Object>() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.5
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<Object> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<Object> httpResult) {
            }
        });
    }

    /* renamed from: e */
    private void m39499e(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(i));
        hashMap.put("type", 1);
        C9314l.m40421a(this.mContext, C8915i.f29253cP, new TypeToken<HttpResult<ArrayList<Object>>>() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.8
        }.getType(), false, (Map<String, Object>) hashMap, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<Object>>() { // from class: com.one.cucumber.ui.main.GoodChannelFragment.7
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<Object>> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<Object>> httpResult) {
            }
        });
    }

    public void onEventMainThread(GoodColumnEvent goodColumnEvent) {
        if (goodColumnEvent.type == 1) {
            this.f32363k.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            ChannelBean channelBean = this.f32364l;
            channelBean.setUpCnt(channelBean.getUpCnt() + 1);
            this.f32364l.setHasUp(true);
        }
        this.f32354b.notifyItemChanged(this.f32365m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m39496f(final int i) {
        this.f32355c.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$GoodChannelFragment$fIxPQnDvQ8GLXrRaEJzHIYByN7A
            @Override // java.lang.Runnable
            public final void run() {
                GoodChannelFragment.this.m39494g(i);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ void m39494g(int i) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f32355c.getLayoutManager();
        int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        if (findFirstCompletelyVisibleItemPosition >= 0 && findLastCompletelyVisibleItemPosition <= this.f32353a.size()) {
            try {
                if (((ChannelBean) this.f32353a.get(findFirstCompletelyVisibleItemPosition).m34824a()).getType() == 1) {
                    return;
                }
            } catch (Exception unused) {
            }
            if (i != 0) {
                return;
            }
            if (!(findFirstCompletelyVisibleItemPosition == this.f32367o && this.f32368p == findLastCompletelyVisibleItemPosition)) {
                this.f32367o = findFirstCompletelyVisibleItemPosition;
                this.f32368p = findLastCompletelyVisibleItemPosition;
                for (int i2 = 0; i2 < this.f32369q.size(); i2++) {
                    Integer num = this.f32369q.get(i2);
                    ((ChannelBean) this.f32353a.get(num.intValue()).m34824a()).setShowGif(false);
                    this.f32354b.notifyItemChanged(num.intValue());
                }
                this.f32369q.clear();
                for (int i3 = findFirstCompletelyVisibleItemPosition; i3 <= findLastCompletelyVisibleItemPosition; i3++) {
                    try {
                        ChannelBean channelBean = (ChannelBean) this.f32353a.get(i3).m34824a();
                        if (this.f32369q.size() < 2) {
                            channelBean.setShowGif(true);
                            this.f32369q.add(Integer.valueOf(i3));
                        }
                    } catch (Exception unused2) {
                    }
                }
                this.f32354b.notifyItemChanged(findFirstCompletelyVisibleItemPosition, 123);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39515a(boolean z) {
        List<Integer> list = this.f32369q;
        if (list != null && list.size() != 0) {
            ChannelBean channelBean = (ChannelBean) this.f32353a.get(this.f32369q.get(0).intValue()).m34824a();
            if (z) {
                C8930b.m41335b(this.f32366n, channelBean.getCover(), C8930b.m41352a(10));
            } else {
                C8930b.m41335b(this.f32366n, channelBean.getCover(), C8930b.m41352a(10));
            }
        }
    }
}
