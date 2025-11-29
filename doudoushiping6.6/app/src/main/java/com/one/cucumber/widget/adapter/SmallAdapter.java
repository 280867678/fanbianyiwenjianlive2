package com.one.cucumber.widget.adapter;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AmountBalanceBean;
import com.one.cucumber.entity.DownloadMove;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.C9989d;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10712p;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.C11084p;
import com.one.cucumber.widget.LoadingDialog;
import com.one.cucumber.widget.component.VideoTagView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class SmallAdapter extends BaseQuickAdapter<MovBean, BaseViewHolder> {

    /* renamed from: a */
    protected LoadingDialog f37656a;

    public SmallAdapter(List<MovBean> list) {
        super(C8607R.C8611layout.item_small, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(final BaseViewHolder baseViewHolder, final MovBean movBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img);
        if (TextUtils.isEmpty(movBean.getName())) {
            movBean.setName(movBean.getMovName());
        }
        VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
        if (videoTagView != null) {
            videoTagView.m34956a(movBean);
        }
        baseViewHolder.setText(C8607R.C8610id.tv_name, movBean.getName());
        baseViewHolder.setImageResource(C8607R.C8610id.iv_good, movBean.getHasFavor() ? C8607R.C8609drawable.common_icon_collect_selected : C8607R.C8609drawable.common_icon_collect_normal);
        if (movBean.getIsLimit() == 1 || movBean.getIsHot() == 1) {
            baseViewHolder.setGone(C8607R.C8610id.iv_download, false);
        } else {
            baseViewHolder.setGone(C8607R.C8610id.iv_download, true);
        }
        if (movBean.getAllCovers() == null || TextUtils.isEmpty(movBean.getAllCovers().getHorizontal_large())) {
            C8930b.m41333c(imageView, movBean.getCover());
        } else {
            C8930b.m41333c(imageView, movBean.getAllCovers().getHorizontal_large());
        }
        baseViewHolder.setText(C8607R.C8610id.tv_score, C10724x.m35985e(movBean.getMins()));
        baseViewHolder.setOnClickListener(C8607R.C8610id.iv_download, new View.OnClickListener() { // from class: com.one.cucumber.widget.adapter.-$$Lambda$SmallAdapter$OSXcJ3Wf_33_K90k6GfGE1w1QEM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmallAdapter.this.m35067b(movBean, baseViewHolder, view);
            }
        });
        baseViewHolder.setOnClickListener(C8607R.C8610id.iv_good, new View.OnClickListener() { // from class: com.one.cucumber.widget.adapter.-$$Lambda$SmallAdapter$ncOmVmBKzfhsdcSHhQ6y_Nq-VkE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmallAdapter.this.m35074a(movBean, baseViewHolder, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m35067b(MovBean movBean, BaseViewHolder baseViewHolder, View view) {
        if (C10712p.m36126a(movBean.getId())) {
            VideoPlayActivity.m37181a(this.mContext, movBean.getId(), movBean.getMovName(), movBean.getAddress());
        } else {
            m35068b(movBean, baseViewHolder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m35074a(MovBean movBean, BaseViewHolder baseViewHolder, View view) {
        if (movBean.getHasFavor()) {
            VideoPlayActivity.m37181a(this.mContext, movBean.getId(), movBean.getMovName(), movBean.getAddress());
        } else {
            m35075a(movBean, baseViewHolder);
        }
    }

    /* renamed from: a */
    private void m35075a(final MovBean movBean, BaseViewHolder baseViewHolder) {
        if (C10537c.m36867b(this.mContext)) {
            baseViewHolder.setImageResource(C8607R.C8610id.iv_good, C8607R.C8609drawable.common_icon_collect_selected);
            HashMap hashMap = new HashMap();
            hashMap.put("movId", Integer.valueOf(movBean.getId()));
            C9314l.m40421a(this.mContext, C8915i.f29107C, new TypeToken<HttpResult<ArrayList<Object>>>() { // from class: com.one.cucumber.widget.adapter.SmallAdapter.2
            }.getType(), false, (Map<String, Object>) hashMap, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<Object>>() { // from class: com.one.cucumber.widget.adapter.SmallAdapter.1
                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35062a() {
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: b */
                public void mo35059b(HttpResult<ArrayList<Object>> httpResult) {
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35061a(HttpResult<ArrayList<Object>> httpResult) {
                    movBean.setHasFavor(true);
                }
            });
        }
    }

    /* renamed from: b */
    private void m35068b(final MovBean movBean, final BaseViewHolder baseViewHolder) {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null || l.getIsExpired() == 1) {
            C8932e.m41311a("首页", C9025c.C9089w.C9095f.f30027a, C9025c.C9089w.C9095f.f30032f, movBean.getId() + C10724x.m35987d(movBean.getMovName()));
            HashMap hashMap = new HashMap();
            hashMap.put("movId", Integer.valueOf(movBean.getId()));
            C9314l.m40421a(this.mContext, C8915i.f29108D, new TypeToken<HttpResult<ArrayList<DownloadMove>>>() { // from class: com.one.cucumber.widget.adapter.SmallAdapter.6
            }.getType(), false, (Map<String, Object>) hashMap, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<DownloadMove>>() { // from class: com.one.cucumber.widget.adapter.SmallAdapter.5
                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35062a() {
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35061a(HttpResult<ArrayList<DownloadMove>> httpResult) {
                    SmallAdapter.this.m35070a(httpResult.data, movBean, baseViewHolder);
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: b */
                public void mo35059b(HttpResult<ArrayList<DownloadMove>> httpResult) {
                    SmallAdapter.this.m35070a(httpResult.data, movBean, baseViewHolder);
                }
            });
            return;
        }
        C11042g.m34867a((Activity) this.mContext, new AbstractC10556h() { // from class: com.one.cucumber.widget.adapter.SmallAdapter.3
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                PromoteActivity.m38495a(SmallAdapter.this.mContext);
            }
        }, new AbstractC10556h() { // from class: com.one.cucumber.widget.adapter.SmallAdapter.4
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                C8932e.m41311a("我的", "VIP", C9025c.C9102z.C9119q.f30222b);
                VipRechargeActivity.m38389a(SmallAdapter.this.mContext);
            }
        }, null, this.mContext.getString(C8607R.string.null_remaining_download_times), this.mContext.getString(C8607R.string.null_remaining_download_times_des), "推广获得VIP", this.mContext.getString(C8607R.string.txt_purchase_vip), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m35070a(ArrayList<DownloadMove> arrayList, MovBean movBean, BaseViewHolder baseViewHolder) {
        if (arrayList != null && arrayList.size() != 0) {
            if (arrayList.get(0).getState() == 1) {
                baseViewHolder.setImageResource(C8607R.C8610id.iv_download, C8607R.C8609drawable.common_shortvideo_icon_download_selected);
                C9989d.m38529a().m38525a(movBean.getMovName(), movBean.getId(), arrayList.get(0).getDownId(), movBean.getCover(), arrayList.get(0).getMovSize(), arrayList.get(0).getMovAddress(), arrayList.get(0).getEncryKey(), movBean.getVipFlag(), movBean.getMovPackageId(), movBean.getMins());
                return;
            }
            m35073a(movBean, arrayList.get(0));
        }
    }

    /* renamed from: a */
    public void m35073a(final MovBean movBean, final DownloadMove downloadMove) {
        m35078a();
        final int id = movBean.getId();
        C8940b.m41306a(C8915i.f29327dk, AmountBalanceBean.class).m41253a(new RequestCallback<AmountBalanceBean>() { // from class: com.one.cucumber.widget.adapter.SmallAdapter.7
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AmountBalanceBean> baseModel2, boolean z) {
                if (baseModel2.dataList != null && baseModel2.dataList.size() > 0) {
                    C11084p.m34772a((Activity) SmallAdapter.this.mContext, baseModel2.dataList.get(0), id, movBean.getMovName(), movBean.getResourceType(), downloadMove.getVipPrice(), downloadMove.getOrignalPrice(), new AbstractC10556h() { // from class: com.one.cucumber.widget.adapter.SmallAdapter.7.1
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                            SmallAdapter.this.m35077a(id);
                        }
                    }, new AbstractC10556h() { // from class: com.one.cucumber.widget.adapter.SmallAdapter.7.2
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                        }
                    }, true);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AmountBalanceBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                SmallAdapter.this.m35065c();
                C10650ay.m36464b(baseModel2.msg, 1);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                SmallAdapter.this.m35065c();
            }
        });
    }

    /* renamed from: a */
    public void m35077a(int i) {
        m35078a();
        C8940b.m41306a(C8915i.f29326dj, String.class).m41250a("movId", Integer.valueOf(i)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.widget.adapter.SmallAdapter.8
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                SmallAdapter.this.m35065c();
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                SmallAdapter.this.m35065c();
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                SmallAdapter.this.m35065c();
            }
        });
    }

    /* renamed from: a */
    public void m35078a() {
        m35063d();
        if (!this.f37656a.isShowing()) {
            try {
                this.f37656a.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public boolean m35069b() {
        m35063d();
        return this.f37656a.isShowing();
    }

    /* renamed from: c */
    public void m35065c() {
        m35063d();
        LoadingDialog loadingDialog = this.f37656a;
        if (loadingDialog != null && loadingDialog.isShowing()) {
            try {
                this.f37656a.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    private void m35063d() {
        if (this.f37656a == null && this.mContext != null) {
            this.f37656a = new LoadingDialog(this.mContext);
        }
    }
}
