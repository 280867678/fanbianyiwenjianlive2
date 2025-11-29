package com.one.cucumber.p292ui.usernotification;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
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
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.event.RefreshAttentionEvent;
import com.one.cucumber.entity.event.RefreshUploadVideosEvent;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.component.AttentionStateButton;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.success.wtsecret.base.C11999d;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.one.cucumber.ui.usernotification.FansListActivity */
/* loaded from: classes4.dex */
public class FansListActivity extends BackBaseActivity {

    /* renamed from: n */
    private static final String f34247n = "from";

    /* renamed from: p */
    private static final String f34248p = "key_invite_code";

    /* renamed from: d */
    private SmartRefreshLayout f34249d;

    /* renamed from: e */
    private RecyclerView f34250e;

    /* renamed from: f */
    private ClassicsFooter f34251f;

    /* renamed from: h */
    private int f34253h;

    /* renamed from: j */
    private Gloading.Holder f34255j;

    /* renamed from: k */
    private BaseQuickAdapter<FansBean, BaseViewHolder> f34256k;

    /* renamed from: l */
    private ArrayList<FansBean> f34257l;

    /* renamed from: m */
    private String f34258m;

    /* renamed from: o */
    private String f34259o;

    /* renamed from: g */
    private int f34252g = 1;

    /* renamed from: i */
    private int f34254i = 10;

    /* renamed from: a */
    public static void m37913a(Context context, String str, String str2) {
        if (C10537c.m36867b(context)) {
            Intent intent = new Intent(context, FansListActivity.class);
            intent.putExtra(f34247n, str2);
            intent.putExtra(f34248p, str);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f34258m = getIntent().getStringExtra(f34247n);
        this.f34259o = getIntent().getStringExtra(f34248p);
        if (C11999d.m31839a(this.f34258m)) {
            this.f34258m = "粉丝列表";
        }
        initView();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        this.f34255j = Gloading.inject(this.f34249d).withRetry(new Runnable() { // from class: com.one.cucumber.ui.usernotification.FansListActivity.1
            @Override // java.lang.Runnable
            public void run() {
                C10680c.m36261w();
                FansListActivity.this.m37907c();
            }
        });
        this.f34255j.showLoading();
        this.f34249d.mo33373a(new AbstractC11542e() { // from class: com.one.cucumber.ui.usernotification.FansListActivity.2
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.usernotification.FansListActivity.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        FansListActivity.this.m37905d();
                    }
                }, 500L);
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.usernotification.FansListActivity.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        FansListActivity.this.m37907c();
                    }
                }, 500L);
            }
        });
        this.f34251f = (ClassicsFooter) findViewById(C8607R.C8610id.footer);
        this.f34251f.mo33243b(getResources().getColor(C8607R.color.dd_desc));
        m37903e();
        m37907c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m37907c() {
        this.f34252g = 1;
        m37901f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m37905d() {
        this.f34252g++;
        m37901f();
    }

    /* renamed from: e */
    private void m37903e() {
        this.f34257l = new ArrayList<>();
        this.f34250e.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.f34256k = new BaseQuickAdapter<FansBean, BaseViewHolder>(C8607R.C8611layout.layout_square_user_info, this.f34257l) { // from class: com.one.cucumber.ui.usernotification.FansListActivity.3
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, FansBean fansBean) {
                C8930b.m41342a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_avatar), fansBean.getIcon());
                baseViewHolder.setText(C8607R.C8610id.tv_nickname, fansBean.getName());
                baseViewHolder.setText(C8607R.C8610id.tv_time, fansBean.getAttentionTime());
                ((UserBadgeView) baseViewHolder.getView(C8607R.C8610id.badge_view)).m35128b(fansBean);
                AttentionStateButton attentionStateButton = (AttentionStateButton) baseViewHolder.getView(C8607R.C8610id.btn_attention);
                int type = fansBean.getType();
                if (type == 0 || type == 1) {
                    m37892a(attentionStateButton, AttentionStateButton.AttentionState.FOLLOW);
                } else if (type == 2 || type == 3) {
                    m37892a(attentionStateButton, AttentionStateButton.AttentionState.MUTUAL_FOLLOWED);
                }
                baseViewHolder.addOnClickListener(C8607R.C8610id.btn_attention);
                baseViewHolder.setVisible(C8607R.C8610id.btn_attention, true);
                if (C10633an.m36595a().m36558l().getMyInviteCode().equals(fansBean.getMyInviteCode())) {
                    baseViewHolder.setVisible(C8607R.C8610id.btn_attention, false);
                }
            }

            /* renamed from: a */
            private void m37892a(AttentionStateButton attentionStateButton, AttentionStateButton.AttentionState attentionState) {
                if (attentionStateButton != null) {
                    attentionStateButton.setAttentionState(attentionState);
                }
            }
        };
        this.f34256k.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.one.cucumber.ui.usernotification.FansListActivity.4
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(final BaseQuickAdapter baseQuickAdapter, View view, final int i) {
                final FansBean fansBean = (FansBean) FansListActivity.this.f34257l.get(i);
                int type = fansBean.getType();
                if (type == 0 || type == 1) {
                    fansBean.setType(2);
                    C8932e.m41311a("关注", "粉丝列表", C9025c.C9052b.C9054b.f29867c, fansBean.getMyInviteCode() + fansBean.getName(), FansListActivity.this.f34258m);
                    FansBean fansBean2 = new FansBean();
                    fansBean2.setName(fansBean.getName());
                    fansBean2.setIcon(fansBean.getIcon());
                    fansBean2.setMyInviteCode(fansBean.getMyInviteCode());
                    fansBean2.setType(2);
                    EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean2, -1));
                    EventBus.getDefault().post(new RefreshAttentionEvent(fansBean.getMyInviteCode(), 1));
                    baseQuickAdapter.notifyItemChanged(i);
                } else if (type == 2 || type == 3) {
                    C8932e.m41311a("关注", "粉丝列表", C9025c.C9052b.C9054b.f29868d, fansBean.getMyInviteCode() + fansBean.getName(), FansListActivity.this.f34258m);
                    C11042g.m34867a((Activity) FansListActivity.this.mContext, new AbstractC10556h() { // from class: com.one.cucumber.ui.usernotification.FansListActivity.4.1
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                            C8932e.m41311a("关注", "粉丝列表", C9025c.C9052b.C9054b.f29869e, fansBean.getMyInviteCode() + fansBean.getName(), FansListActivity.this.f34258m);
                            fansBean.setType(0);
                            FansBean fansBean3 = new FansBean();
                            fansBean3.setName(fansBean.getName());
                            fansBean3.setIcon(fansBean.getIcon());
                            fansBean3.setMyInviteCode(fansBean.getMyInviteCode());
                            fansBean3.setType(0);
                            EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean3, -1));
                            EventBus.getDefault().post(new RefreshAttentionEvent(fansBean.getMyInviteCode(), 0));
                            baseQuickAdapter.notifyItemChanged(i);
                        }
                    }, new AbstractC10556h() { // from class: com.one.cucumber.ui.usernotification.FansListActivity.4.2
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                        }
                    }, null, FansListActivity.this.mContext.getResources().getString(C8607R.string.cancel_attention), "", FansListActivity.this.mContext.getResources().getString(C8607R.string.pay_txt_confirm), FansListActivity.this.mContext.getResources().getString(C8607R.string.cancel), false);
                }
            }
        });
        this.f34256k.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.usernotification.FansListActivity.5
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                C8932e.m41311a("关注", "粉丝列表", C9025c.C9052b.C9054b.f29866b, ((FansBean) FansListActivity.this.f34257l.get(i)).getMyInviteCode() + ((TextView) view.findViewById(C8607R.C8610id.tv_nickname)).getText().toString(), FansListActivity.this.f34258m);
                FansListActivity fansListActivity = FansListActivity.this;
                UserSpaceActivity.m38661a(fansListActivity, ((FansBean) fansListActivity.f34257l.get(i)).getMyInviteCode(), FansListActivity.this.f34258m);
            }
        });
        this.f34250e.setAdapter(this.f34256k);
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.fans;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_fans_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34249d = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f34250e = (RecyclerView) findViewById(C8607R.C8610id.recyclerview);
        this.f34251f = (ClassicsFooter) findViewById(C8607R.C8610id.footer);
    }

    /* renamed from: f */
    private void m37901f() {
        HashMap hashMap = new HashMap();
        hashMap.put("inviteCode", this.f34259o);
        hashMap.put(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f34252g));
        hashMap.put(RequestParams.PAGE_SIZE, Integer.valueOf(this.f34254i));
        C9314l.m40425a(this.mContext, C8915i.f29203bS, new TypeToken<HttpResult<ArrayList<FansBean>>>() { // from class: com.one.cucumber.ui.usernotification.FansListActivity.7
        }.getType(), (Map<String, Object>) hashMap, true, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<FansBean>>() { // from class: com.one.cucumber.ui.usernotification.FansListActivity.6
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<FansBean>> httpResult) {
                m37891c(httpResult);
            }

            /* renamed from: c */
            private void m37891c(HttpResult<ArrayList<FansBean>> httpResult) {
                FansListActivity.this.f34253h = httpResult.pageCount;
                FansListActivity.this.f34249d.mo33363d();
                FansListActivity.this.f34249d.mo33366c();
                if (FansListActivity.this.f34252g == FansListActivity.this.f34253h) {
                    FansListActivity.this.f34249d.mo33355f();
                    FansListActivity.this.f34249d.mo33328t(true);
                }
                FansListActivity.this.m37909a(httpResult.data);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                FansListActivity.this.f34255j.showLoadFailed();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<FansBean>> httpResult) {
                m37891c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                FansListActivity.this.f34255j.showNetError();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m37909a(ArrayList<FansBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            if (this.f34252g == 1) {
                this.f34256k.getData().clear();
            }
            this.f34256k.addData(arrayList);
            this.f34255j.showLoadSuccess();
        } else if (this.f34252g == 1) {
            this.f34255j.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.txt_no_fans);
            this.f34249d.mo33328t(false);
            this.f34249d.mo33368b(false);
        }
    }
}
