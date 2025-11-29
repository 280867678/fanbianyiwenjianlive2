package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.AttentionListAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.event.RefreshAttentionEvent;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.AbstractC10557i;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewActivity;
import com.one.cucumber.utils.C10650ay;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.mine.AttentionListActivity */
/* loaded from: classes4.dex */
public class AttentionListActivity extends BaseRecyclerViewActivity {

    /* renamed from: h */
    public static final long f32870h = 1000;

    /* renamed from: i */
    public static final String f32871i = "inviteCode";

    /* renamed from: n */
    private static final int f32872n = 1;

    /* renamed from: o */
    private static final int f32873o = 2;

    /* renamed from: w */
    private static long f32874w;

    /* renamed from: j */
    private ArrayList<FansBean> f32875j;

    /* renamed from: k */
    private AttentionListAdapter f32876k;

    /* renamed from: l */
    private RecyclerView f32877l;

    /* renamed from: m */
    private Gloading.Holder f32878m;

    /* renamed from: s */
    private boolean f32882s;

    /* renamed from: t */
    private RelativeLayout f32883t;

    /* renamed from: u */
    private ImageView f32884u;

    /* renamed from: x */
    private String f32886x;

    /* renamed from: p */
    private int f32879p = 1;

    /* renamed from: q */
    private int f32880q = 10;

    /* renamed from: r */
    private int f32881r = 0;

    /* renamed from: v */
    private boolean f32885v = false;

    /* renamed from: a */
    public static void m39100a(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f32874w > 1000) {
            f32874w = currentTimeMillis;
            if (C10537c.m36867b(context)) {
                Bundle bundle = new Bundle();
                bundle.putString("inviteCode", str);
                Intent intent = new Intent();
                intent.setClass(context, AttentionListActivity.class);
                intent.putExtras(bundle);
                context.startActivity(intent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f32886x = getIntent().getExtras().getString("inviteCode");
        this.f32875j = new ArrayList<>();
        m39097e();
        this.f32878m = Gloading.getDefault().wrap(this.f32883t).withRetry(new Runnable() { // from class: com.one.cucumber.ui.mine.AttentionListActivity.1
            @Override // java.lang.Runnable
            public void run() {
                AttentionListActivity attentionListActivity = AttentionListActivity.this;
                attentionListActivity.m39101a(1, attentionListActivity.f32880q);
            }
        });
        this.f32878m.showLoading();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_attention_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32877l = (RecyclerView) findViewById(C8607R.C8610id.rv_attention_list);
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

    /* renamed from: e */
    private void m39097e() {
        this.f32883t = (RelativeLayout) findViewById(C8607R.C8610id.rl_empty);
        this.f32884u = (ImageView) findViewById(C8607R.C8610id.iv_back);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.f32877l.setLayoutManager(linearLayoutManager);
        this.f32876k = new AttentionListAdapter(this, new AbstractC10557i() { // from class: com.one.cucumber.ui.mine.AttentionListActivity.2
            @Override // com.one.cucumber.p292ui.video.AbstractC10557i
            /* renamed from: a */
            public void mo35460a(Object obj) {
            }

            @Override // com.one.cucumber.p292ui.video.AbstractC10557i
            /* renamed from: a */
            public void mo35459a(Object obj, Object obj2) {
            }
        });
        this.f32877l.setAdapter(this.f32876k);
        this.f32876k.m42018a(new AttentionListAdapter.AbstractC8630b() { // from class: com.one.cucumber.ui.mine.AttentionListActivity.3
            @Override // com.one.cucumber.adapter.AttentionListAdapter.AbstractC8630b
            /* renamed from: a */
            public void mo39096a(FansBean fansBean, int i) {
                C8932e.m41311a("关注", "关注列表", C9025c.C9052b.C9053a.f29860b, fansBean.getMyInviteCode() + fansBean.getName(), "关注列表");
                UserSpaceActivity.m38661a(AttentionListActivity.this, fansBean.getMyInviteCode(), "关注列表");
            }
        });
    }

    /* renamed from: a */
    public void m39101a(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29208bX);
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(i2));
        cucumberParams.addParameter("inviteCode", this.f32886x);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<FansBean>>() { // from class: com.one.cucumber.ui.mine.AttentionListActivity.4
        }.getType()));
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 1) {
            this.f32881r = baseModel.pageCount;
            this.f30798e.mo33363d();
            this.f30798e.mo33366c();
            m39098a((ArrayList) baseModel.obj);
        } else if (i == 2 && !TextUtils.isEmpty(baseModel.msg)) {
            C10650ay.m36468a(this, baseModel.msg, 1);
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        return super.handleResponseError(message);
    }

    /* renamed from: a */
    public void m39098a(ArrayList<FansBean> arrayList) {
        if (this.f32879p == this.f32881r) {
            this.f30798e.mo33355f();
            this.f30798e.mo33328t(true);
        } else {
            this.f30798e.mo33363d();
            this.f30798e.mo33328t(false);
        }
        if (arrayList != null && arrayList.size() != 0) {
            this.f32878m.showLoadSuccess();
            this.f32882s = true;
            if (this.f32879p == 1) {
                this.f32875j.clear();
            }
            this.f32875j.addAll(arrayList);
            this.f32876k.m42015a(this.f32875j);
            this.f32876k.notifyDataSetChanged();
        } else if (this.f32879p == 1) {
            this.f32878m.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.txt_no_atten);
            this.f32882s = false;
        }
    }

    public void onEventMainThread(RefreshAttentionEvent refreshAttentionEvent) {
        if (refreshAttentionEvent != null) {
            int i = refreshAttentionEvent.action;
            String str = refreshAttentionEvent.inviteCode;
            for (int i2 = 0; i2 < this.f32875j.size(); i2++) {
                if (str.equals(this.f32875j.get(i2).getMyInviteCode())) {
                    int type = this.f32875j.get(i2).getType();
                    if (type != 0) {
                        if (type != 1) {
                            if (type != 2) {
                                if (type == 3 && i == 0) {
                                    this.f32875j.get(i2).setType(1);
                                }
                            } else if (i == 0) {
                                this.f32875j.get(i2).setType(0);
                            }
                        } else if (i == 1) {
                            this.f32875j.get(i2).setType(3);
                        }
                    } else if (i == 1) {
                        this.f32875j.get(i2).setType(2);
                    }
                    this.f32876k.notifyItemChanged(i2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity
    /* renamed from: c */
    public void mo36794c() {
        super.mo36794c();
        AttentionListAdapter attentionListAdapter = this.f32876k;
        if (attentionListAdapter != null) {
            attentionListAdapter.notifyDataSetChanged();
        }
        this.f32879p = 1;
        this.f32885v = false;
        m39101a(this.f32879p, this.f32880q);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity
    /* renamed from: d */
    public void mo36793d() {
        super.mo36793d();
        int i = this.f32879p;
        if (i < this.f32881r) {
            this.f32879p = i + 1;
            m39101a(this.f32879p, this.f32880q);
            this.f32885v = true;
            return;
        }
        this.f30798e.mo33328t(true);
    }
}
