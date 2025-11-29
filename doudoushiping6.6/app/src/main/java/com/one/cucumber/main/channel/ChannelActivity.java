package com.one.cucumber.main.channel;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.constraint.ConstraintLayout;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.support.p019v4.view.MotionEventCompat;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.helper.ItemTouchHelper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.androidkun.xtablayout.XTabLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.main.AllChannelBean;
import com.one.cucumber.entity.main.ChannelBean;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.main.C9235b;
import com.one.cucumber.main.C9236c;
import com.one.cucumber.main.channel.ChannelActivity;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.retrofit.C9298a;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ChannelActivity extends BaseActivity {

    /* renamed from: a */
    private static final String f30692a = "ChannelActivity";

    /* renamed from: b */
    private static final String f30693b = "key_default_tab";

    /* renamed from: A */
    private CoordinatorLayout f30694A;

    /* renamed from: B */
    private LinearLayout f30695B;

    /* renamed from: C */
    private boolean f30696C;

    /* renamed from: D */
    private ArrayList<ChannelBean> f30697D;

    /* renamed from: c */
    private TextView f30698c;

    /* renamed from: d */
    private TextView f30699d;

    /* renamed from: e */
    private TextView f30700e;

    /* renamed from: f */
    private XTabLayout f30701f;

    /* renamed from: g */
    private RecyclerView f30702g;

    /* renamed from: h */
    private RecyclerView f30703h;

    /* renamed from: i */
    private ImageView f30704i;

    /* renamed from: j */
    private LinearLayout f30705j;

    /* renamed from: k */
    private LinearLayoutManager f30706k;

    /* renamed from: l */
    private boolean f30707l;

    /* renamed from: m */
    private int f30708m;

    /* renamed from: n */
    private boolean f30709n;

    /* renamed from: o */
    private int f30710o;

    /* renamed from: p */
    private ItemTouchHelper f30711p;

    /* renamed from: q */
    private MyChannelAdapter f30712q;

    /* renamed from: r */
    private ArrayList<ChannelBean> f30713r;

    /* renamed from: s */
    private ArrayList<AllChannelBean> f30714s;

    /* renamed from: t */
    private AllChannelAdapter f30715t;

    /* renamed from: u */
    private List<ChannelBean> f30716u;

    /* renamed from: v */
    private boolean f30717v = true;

    /* renamed from: w */
    private boolean f30718w;

    /* renamed from: x */
    private boolean f30719x;

    /* renamed from: y */
    private Gloading.Holder f30720y;

    /* renamed from: z */
    private AppBarLayout f30721z;

    /* renamed from: a */
    public static void m40719a(Context context, ArrayList<String> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (i < arrayList.size()) {
            ChannelBean channelBean = new ChannelBean();
            channelBean.setName(arrayList.get(i));
            i++;
            channelBean.setId(-i);
            arrayList2.add(channelBean);
        }
        Intent intent = new Intent(context, ChannelActivity.class);
        intent.putExtra(f30693b, arrayList2);
        context.startActivity(intent);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_channel;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_feature, C8607R.C8610id.iv_toggle);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f30698c = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f30699d = (TextView) findViewById(C8607R.C8610id.tv_feature);
        this.f30700e = (TextView) findViewById(C8607R.C8610id.tv_channel_des);
        this.f30701f = (XTabLayout) findViewById(C8607R.C8610id.tl_horizontal);
        this.f30702g = (RecyclerView) findViewById(C8607R.C8610id.rv_vertical);
        this.f30703h = (RecyclerView) findViewById(C8607R.C8610id.rv_my_channel);
        this.f30704i = (ImageView) findViewById(C8607R.C8610id.iv_toggle);
        this.f30705j = (LinearLayout) findViewById(C8607R.C8610id.ll_top);
        this.f30721z = (AppBarLayout) findViewById(C8607R.C8610id.apl);
        this.f30694A = (CoordinatorLayout) findViewById(C8607R.C8610id.f27762cl);
        this.f30695B = (LinearLayout) findViewById(C8607R.C8610id.f27765ll);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_feature) {
            if (this.f30715t != null) {
                this.f30718w = !this.f30718w;
                if (this.f30718w) {
                    C8932e.m41311a("首页", "频道", C9025c.C9089w.C9094e.f30018c, C9025c.C9089w.C9094e.f30020e);
                } else {
                    C8932e.m41311a("首页", "频道", C9025c.C9089w.C9094e.f30024i);
                }
                m40702d();
            }
        } else if (id == C8607R.C8610id.iv_toggle) {
            this.f30719x = !this.f30719x;
            if (this.f30719x) {
                C8932e.m41311a("首页", "频道", C9025c.C9089w.C9094e.f30021f, C9025c.C9089w.C9094e.f30023h);
            } else {
                C8932e.m41311a("首页", "频道", C9025c.C9089w.C9094e.f30021f, C9025c.C9089w.C9094e.f30022g);
            }
            showWaitingDialog();
            m40720a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        this.f30697D = (ArrayList) intent.getSerializableExtra(f30693b);
        if (this.f30697D == null) {
            finish();
            return;
        }
        this.f30720y = Gloading.getDefault().wrap(this.f30694A);
        this.f30720y.showLoading();
        this.f30698c.setText(C8607R.string.txt_channel);
        this.f30699d.setText(C8607R.string.txt_edit);
        this.f30698c.setVisibility(0);
        this.f30699d.setVisibility(0);
        m40710b();
        m40705c();
        m40692i();
        this.f30719x = C10633an.m36595a().m36568e("manualMode");
        m40720a();
        m40690j();
    }

    /* renamed from: a */
    public void m40720a() {
        if (!this.f30719x) {
            this.f30704i.setImageResource(C8607R.C8609drawable.home_sort_icon_automatic);
            this.f30700e.setText(getResources().getString(C8607R.string.txt_my_channel_auto));
        } else {
            this.f30704i.setImageResource(C8607R.C8609drawable.home_sort_icon_manual);
            this.f30700e.setText(getResources().getString(C8607R.string.txt_my_channel_manual));
        }
        m40696g();
    }

    /* renamed from: a */
    public void m40716a(ChannelBean channelBean) {
        if (channelBean.isAdd()) {
            this.f30713r.add(channelBean);
        } else {
            this.f30713r.remove(channelBean);
        }
        this.f30712q.notifyDataSetChanged();
    }

    /* renamed from: c */
    private void m40705c() {
        this.f30713r = new ArrayList<>();
        this.f30712q = new MyChannelAdapter(C8607R.C8611layout.layout_channel_item, this.f30713r, this.f30711p);
        this.f30703h.setLayoutManager(new GridLayoutManager(this, 4));
        this.f30703h.setAdapter(this.f30712q);
        this.f30712q.setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() { // from class: com.one.cucumber.main.channel.-$$Lambda$ChannelActivity$Fy1Aw8QwgeIZXiWHGZpvlq_K6Qw
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemLongClickListener
            public final boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                boolean a;
                a = ChannelActivity.this.m40717a(baseQuickAdapter, view, i);
                return a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ boolean m40717a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C8932e.m41311a("首页", "频道", C9025c.C9089w.C9094e.f30018c, C9025c.C9089w.C9094e.f30019d);
        this.f30718w = true;
        m40702d();
        return false;
    }

    /* renamed from: d */
    private void m40702d() {
        if (this.f30718w) {
            this.f30699d.setText(C8607R.string.txt_complete);
            this.f30700e.setVisibility(4);
            this.f30704i.setVisibility(4);
        } else {
            this.f30699d.setText(C8607R.string.txt_edit);
            this.f30700e.setVisibility(0);
            this.f30704i.setVisibility(0);
            if (!m40700e()) {
                m40688k();
            }
        }
        this.f30712q.notifyDataSetChanged();
        this.f30715t.notifyDataSetChanged();
    }

    /* renamed from: e */
    private boolean m40700e() {
        ArrayList<ChannelBean> arrayList;
        List<ChannelBean> list = this.f30716u;
        if (list == null || (arrayList = this.f30713r) == null) {
            return false;
        }
        return list.equals(arrayList);
    }

    /* renamed from: b */
    public void m40710b() {
        this.f30711p = new ItemTouchHelper(new ChannelButtonCallback(this));
        this.f30711p.attachToRecyclerView(this.f30703h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m40698f() {
        ArrayList<ChannelBean> arrayList = this.f30713r;
        if (arrayList == null || arrayList.size() == 0) {
            this.f30713r = new ArrayList<>();
        }
        for (int i = 0; i < this.f30697D.size(); i++) {
            this.f30713r.add(i, this.f30697D.get(i));
        }
        if (this.f30717v) {
            this.f30716u = new ArrayList(this.f30713r);
            this.f30717v = false;
        }
        this.f30712q.setNewData(this.f30713r);
        if (C10633an.m36595a().m36568e("manualMode") != this.f30719x) {
            EventBus.getDefault().post(new C9236c(new ArrayList(this.f30713r)));
            C10633an.m36595a().m36580a("manualMode", this.f30719x);
            if (!m40700e()) {
                m40688k();
            } else {
                hideWaitingDialog();
            }
        }
    }

    /* renamed from: g */
    private void m40696g() {
        C9314l.m40425a(this.mContext, this.f30719x ? C8915i.f29216bf : C8915i.f29217bg, new TypeToken<HttpResult<ArrayList<ChannelBean>>>() { // from class: com.one.cucumber.main.channel.ChannelActivity.2
        }.getType(), (Map<String, Object>) null, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<ChannelBean>>() { // from class: com.one.cucumber.main.channel.ChannelActivity.1
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<ChannelBean>> httpResult) {
                m40674c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                ChannelActivity.this.hideWaitingDialog();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<ChannelBean>> httpResult) {
                m40674c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                ChannelActivity.this.f30720y.showNetError();
            }

            /* renamed from: c */
            private void m40674c(HttpResult<ArrayList<ChannelBean>> httpResult) {
                ChannelActivity.this.f30713r = httpResult.data;
                ChannelActivity.this.m40698f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m40694h() {
        if (this.f30714s != null) {
            for (int i = 0; i < this.f30714s.size(); i++) {
                XTabLayout xTabLayout = this.f30701f;
                xTabLayout.m61573a(xTabLayout.m61582a().m61491a((CharSequence) this.f30714s.get(i).getModuleName()));
            }
            this.f30701f.addOnTabSelectedListener(new XTabLayout.AbstractC3162b() { // from class: com.one.cucumber.main.channel.ChannelActivity.3
                @Override // com.androidkun.xtablayout.XTabLayout.AbstractC3162b
                /* renamed from: b */
                public void mo40672b(XTabLayout.C3164d dVar) {
                }

                @Override // com.androidkun.xtablayout.XTabLayout.AbstractC3162b
                /* renamed from: a */
                public void mo40673a(XTabLayout.C3164d dVar) {
                    int e = dVar.m61479e();
                    if (e != 0) {
                        ((CoordinatorLayout.C0393e) ChannelActivity.this.f30721z.getLayoutParams()).m71427b().mo35611a(ChannelActivity.this.f30694A, (CoordinatorLayout) ChannelActivity.this.f30721z, (View) ChannelActivity.this.f30695B, 0, ChannelActivity.this.f30721z.getHeight(), new int[]{0, 0}, 0);
                    }
                    ChannelActivity.this.f30707l = false;
                    ChannelActivity channelActivity = ChannelActivity.this;
                    channelActivity.m40718a(channelActivity.f30706k, ChannelActivity.this.f30702g, e);
                    C8932e.m41311a("首页", "频道", C9025c.C9089w.C9094e.f30026k, dVar.m61477f().toString());
                }

                @Override // com.androidkun.xtablayout.XTabLayout.AbstractC3162b
                /* renamed from: c */
                public void mo40671c(XTabLayout.C3164d dVar) {
                    int e = dVar.m61479e();
                    if (e != 0) {
                        ((CoordinatorLayout.C0393e) ChannelActivity.this.f30721z.getLayoutParams()).m71427b().mo35611a(ChannelActivity.this.f30694A, (CoordinatorLayout) ChannelActivity.this.f30721z, (View) ChannelActivity.this.f30695B, 0, ChannelActivity.this.f30721z.getHeight(), new int[]{0, 0}, 0);
                        ChannelActivity.this.f30707l = false;
                        ChannelActivity.this.f30701f.setScrollPosition(e, 0.0f, true);
                        ChannelActivity channelActivity = ChannelActivity.this;
                        channelActivity.m40718a(channelActivity.f30706k, ChannelActivity.this.f30702g, e);
                        C8932e.m41311a("首页", "频道", C9025c.C9089w.C9094e.f30026k, dVar.m61477f().toString());
                    }
                }
            });
            int screenHeight = (((CommonUtil.getScreenHeight(this) - CommonUtil.getStatusBarHeight(this)) - this.f30701f.getHeight()) - CommonUtil.dip2px(this.mContext, 15.0f)) - this.f30705j.getHeight();
            this.f30706k = new LinearLayoutManager(this);
            this.f30702g.setLayoutManager(this.f30706k);
            this.f30715t = new AllChannelAdapter(this, screenHeight);
            this.f30702g.setAdapter(this.f30715t);
        }
    }

    /* renamed from: i */
    private void m40692i() {
        this.f30714s = new ArrayList<>();
        this.f30702g.setLayoutManager(new LinearLayoutManager(this));
        this.f30702g.setOnTouchListener(new View.OnTouchListener() { // from class: com.one.cucumber.main.channel.ChannelActivity.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                    return false;
                }
                ChannelActivity.this.f30707l = true;
                return false;
            }
        });
        this.f30702g.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.main.channel.ChannelActivity.5
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (ChannelActivity.this.f30709n) {
                    ChannelActivity.this.f30709n = false;
                    ChannelActivity channelActivity = ChannelActivity.this;
                    channelActivity.m40718a(channelActivity.f30706k, recyclerView, ChannelActivity.this.f30710o);
                }
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (ChannelActivity.this.f30707l) {
                    ChannelActivity.this.f30701f.setScrollPosition(ChannelActivity.this.f30706k.findFirstVisibleItemPosition(), 0.0f, true);
                }
            }
        });
    }

    /* renamed from: a */
    public void m40718a(LinearLayoutManager linearLayoutManager, RecyclerView recyclerView, int i) {
        int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (i <= findFirstVisibleItemPosition) {
            recyclerView.smoothScrollToPosition(i);
        } else if (i <= findLastVisibleItemPosition) {
            recyclerView.smoothScrollBy(0, recyclerView.getChildAt(i - findFirstVisibleItemPosition).getTop());
        } else {
            recyclerView.smoothScrollToPosition(i);
            this.f30710o = i;
            this.f30709n = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m40690j() {
        C9314l.m40423a(this.mContext, C8915i.f29218bh, new TypeToken<HttpResult<ArrayList<AllChannelBean>>>() { // from class: com.one.cucumber.main.channel.ChannelActivity.7
        }.getType(), false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<AllChannelBean>>() { // from class: com.one.cucumber.main.channel.ChannelActivity.6
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<AllChannelBean>> httpResult) {
                m40670c(httpResult);
            }

            /* renamed from: c */
            private void m40670c(HttpResult<ArrayList<AllChannelBean>> httpResult) {
                ChannelActivity.this.f30714s = httpResult.data;
                ChannelActivity.this.m40694h();
                ChannelActivity.this.f30720y.showLoadSuccess();
                ChannelActivity.this.hideWaitingDialog();
                if (ChannelActivity.this.f30696C) {
                    ChannelActivity.this.f30705j.postDelayed(new Runnable() { // from class: com.one.cucumber.main.channel.ChannelActivity.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C10650ay.m36472a(C8607R.string.txt_save_success);
                            ChannelActivity.this.f30696C = false;
                        }
                    }, 200L);
                }
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                ChannelActivity.this.hideWaitingDialog();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<AllChannelBean>> httpResult) {
                m40670c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                ChannelActivity.this.f30720y.showNetError();
            }
        });
    }

    /* renamed from: k */
    private void m40688k() {
        this.f30696C = true;
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < this.f30713r.size(); i++) {
            ChannelBean channelBean = this.f30713r.get(i);
            if (channelBean.getId() >= 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(NavActivity.f31012a, channelBean.getId());
                    jSONObject.put("channelType", channelBean.getChannelType());
                    jSONObject.put("parentModule", channelBean.getParentModule());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jSONArray.put(jSONObject);
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("myChannels", jSONArray.length() != 0 ? jSONArray.toString() : "");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        C9314l.m40424a(this.mContext, C8915i.f29220bj, new TypeToken<HttpResult<Object>>() { // from class: com.one.cucumber.main.channel.ChannelActivity.9
        }.getType(), jSONObject2, new C9314l.AbstractC9318a<Object>() { // from class: com.one.cucumber.main.channel.ChannelActivity.8
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<Object> httpResult) {
                m40668c();
                m40669b();
            }

            /* renamed from: b */
            private void m40669b() {
                String str = ChannelActivity.this.f30719x ? C8915i.f29216bf : C8915i.f29217bg;
                C9298a a = C9298a.m40518a(ChannelActivity.this);
                ArrayList arrayList = new ArrayList();
                for (int size = ChannelActivity.this.f30697D.size(); size < ChannelActivity.this.f30713r.size(); size++) {
                    arrayList.add(ChannelActivity.this.f30713r.get(size));
                }
                a.m40508a(str, arrayList);
            }

            /* renamed from: c */
            private void m40668c() {
                ChannelActivity.this.m40690j();
                ChannelActivity channelActivity = ChannelActivity.this;
                channelActivity.f30716u = new ArrayList(channelActivity.f30713r);
                EventBus.getDefault().post(new C9236c(new ArrayList(ChannelActivity.this.f30713r)));
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                C10650ay.m36467a(responseThrowable.message);
                ChannelActivity.this.hideWaitingDialog();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<Object> httpResult) {
                m40668c();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                ChannelActivity.this.f30720y.showNetError();
            }
        });
    }

    /* loaded from: classes4.dex */
    public class MyChannelAdapter extends BaseQuickAdapter<ChannelBean, BaseViewHolder> implements AbstractC9253b {

        /* renamed from: d */
        private static final long f30748d = 100;

        /* renamed from: a */
        public Activity f30749a;

        /* renamed from: c */
        private long f30751c;

        /* renamed from: e */
        private ItemTouchHelper f30752e;

        public MyChannelAdapter(int i, List list, @AbstractC0209ag ItemTouchHelper itemTouchHelper) {
            super(i, list);
            this.f30752e = itemTouchHelper;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(final BaseViewHolder baseViewHolder, final ChannelBean channelBean) {
            baseViewHolder.setText(C8607R.C8610id.tv_name, channelBean.getName());
            baseViewHolder.setVisible(C8607R.C8610id.iv_toggle, ChannelActivity.this.f30718w && channelBean.getId() > 0);
            baseViewHolder.getView(C8607R.C8610id.cl_channel_item).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.channel.-$$Lambda$ChannelActivity$MyChannelAdapter$a1XNnCvtbM9tpfTF1EMyu458Q28
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChannelActivity.MyChannelAdapter.this.m40659a(channelBean, view);
                }
            });
            baseViewHolder.setOnTouchListener(C8607R.C8610id.cl_channel_item, new View.OnTouchListener() { // from class: com.one.cucumber.main.channel.ChannelActivity.MyChannelAdapter.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!ChannelActivity.this.f30718w || channelBean.getId() <= 0) {
                        return false;
                    }
                    int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
                    if (actionMasked != 0) {
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    return false;
                                }
                            } else if (System.currentTimeMillis() - MyChannelAdapter.this.f30751c <= 100) {
                                return false;
                            } else {
                                MyChannelAdapter.this.f30752e.startDrag(baseViewHolder);
                                return false;
                            }
                        }
                        MyChannelAdapter.this.f30751c = 0L;
                        return false;
                    }
                    MyChannelAdapter.this.f30751c = System.currentTimeMillis();
                    return false;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m40659a(ChannelBean channelBean, View view) {
            if (!ChannelActivity.this.f30718w) {
                C8932e.m41311a("首页", "频道", C9025c.C9089w.C9094e.f30017b, channelBean.getName());
                EventBus.getDefault().post(new C9235b(channelBean));
                ChannelActivity.this.finish();
            } else if (channelBean.getId() >= 0) {
                getData().remove(channelBean);
                notifyDataSetChanged();
                ChannelActivity.this.m40686l();
                ChannelActivity.this.m40709b(channelBean);
            }
        }

        @Override // com.one.cucumber.main.channel.AbstractC9253b
        /* renamed from: a */
        public void mo38957a(int i, int i2) {
            ChannelBean channelBean = (ChannelBean) this.mData.get(i);
            if (this.mData.size() > ChannelActivity.this.f30697D.size() && i2 <= this.mData.size() && i2 >= ChannelActivity.this.f30697D.size()) {
                this.mData.remove(i);
                this.mData.add(i2, channelBean);
                notifyItemMoved(i, i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m40686l() {
        this.f30719x = true;
        this.f30704i.setImageResource(C8607R.C8609drawable.home_sort_icon_manual);
        this.f30700e.setText(getResources().getString(C8607R.string.txt_my_channel_manual));
        C10633an.m36595a().m36580a("manualMode", this.f30719x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m40709b(ChannelBean channelBean) {
        if (channelBean.getChannelType() == 1) {
            for (int i = 0; i < this.f30714s.size(); i++) {
                AllChannelBean allChannelBean = this.f30714s.get(i);
                if (allChannelBean.getModuleId() == channelBean.getParentModule()) {
                    allChannelBean.setAdd(false);
                    this.f30715t.notifyDataSetChanged();
                }
            }
            return;
        }
        for (int i2 = 0; i2 < this.f30714s.size(); i2++) {
            AllChannelBean allChannelBean2 = this.f30714s.get(i2);
            if (allChannelBean2.getModuleId() == channelBean.getParentModule()) {
                List<ChannelBean> clsList = allChannelBean2.getClsList();
                for (int i3 = 0; i3 < clsList.size(); i3++) {
                    ChannelBean channelBean2 = clsList.get(i3);
                    if (channelBean2.getId() == channelBean.getId()) {
                        channelBean2.setAdd(false);
                        this.f30715t.notifyDataSetChanged();
                    }
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class AllChannelAdapter extends RecyclerView.Adapter<MyViewHolder> {

        /* renamed from: b */
        private Context f30733b;

        /* renamed from: c */
        private int f30734c;

        /* renamed from: d */
        private BaseQuickAdapter<ChannelBean, BaseViewHolder> f30735d;

        public AllChannelAdapter(Context context, int i) {
            this.f30733b = context;
            this.f30734c = i;
        }

        /* renamed from: a */
        public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new MyViewHolder(LayoutInflater.from(this.f30733b).inflate(C8607R.C8611layout.channel_adapter_view, viewGroup, false));
        }

        /* renamed from: a */
        public void onBindViewHolder(MyViewHolder myViewHolder, int i) {
            m40666a((AllChannelBean) ChannelActivity.this.f30714s.get(i), myViewHolder.f30746c, myViewHolder.f30745b, myViewHolder.f30747d);
            if (i != ChannelActivity.this.f30714s.size() - 1) {
                myViewHolder.itemView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
            } else if (myViewHolder.itemView.getHeight() < this.f30734c) {
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
                layoutParams.height = this.f30734c;
                myViewHolder.itemView.setLayoutParams(layoutParams);
            }
        }

        @Override // android.support.p022v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            return ChannelActivity.this.f30714s.size();
        }

        /* loaded from: classes4.dex */
        public class MyViewHolder extends RecyclerView.ViewHolder {

            /* renamed from: b */
            private TextView f30745b;

            /* renamed from: c */
            private RecyclerView f30746c;

            /* renamed from: d */
            private ImageView f30747d;

            public MyViewHolder(View view) {
                super(view);
                this.f30745b = (TextView) view.findViewById(C8607R.C8610id.tv_anchor);
                this.f30746c = (RecyclerView) view.findViewById(C8607R.C8610id.rv_channel);
                this.f30747d = (ImageView) view.findViewById(C8607R.C8610id.iv_toggle);
            }
        }

        /* renamed from: a */
        public void m40666a(final AllChannelBean allChannelBean, RecyclerView recyclerView, TextView textView, final ImageView imageView) {
            recyclerView.setLayoutManager(new GridLayoutManager(ChannelActivity.this.mContext, 4));
            this.f30735d = new BaseQuickAdapter<ChannelBean, BaseViewHolder>(C8607R.C8611layout.layout_channel_item, allChannelBean.getClsList()) { // from class: com.one.cucumber.main.channel.ChannelActivity.AllChannelAdapter.1
                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public void convert(final BaseViewHolder baseViewHolder, final ChannelBean channelBean) {
                    baseViewHolder.setText(C8607R.C8610id.tv_name, channelBean.getName());
                    baseViewHolder.setImageResource(C8607R.C8610id.iv_toggle, C8607R.C8609drawable.home_sort_icon_sort_add);
                    if (ChannelActivity.this.f30718w) {
                        baseViewHolder.setVisible(C8607R.C8610id.iv_toggle, true);
                        if (channelBean.isAdd()) {
                            baseViewHolder.setImageResource(C8607R.C8610id.iv_toggle, C8607R.C8609drawable.home_sort_icon_sort_selected);
                        } else {
                            baseViewHolder.setImageResource(C8607R.C8610id.iv_toggle, C8607R.C8609drawable.home_sort_icon_sort_add);
                        }
                    } else {
                        baseViewHolder.setVisible(C8607R.C8610id.iv_toggle, false);
                    }
                    baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.channel.ChannelActivity.AllChannelAdapter.1.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            if (ChannelActivity.this.f30718w) {
                                if (channelBean.isAdd()) {
                                    baseViewHolder.setImageResource(C8607R.C8610id.iv_toggle, C8607R.C8609drawable.home_sort_icon_sort_add);
                                } else {
                                    baseViewHolder.setImageResource(C8607R.C8610id.iv_toggle, C8607R.C8609drawable.home_sort_icon_sort_selected);
                                }
                                ChannelBean channelBean2 = channelBean;
                                channelBean2.setAdd(true ^ channelBean2.isAdd());
                                channelBean.setParentModule(allChannelBean.getModuleId());
                                ChannelActivity.this.m40716a(channelBean);
                                ChannelActivity.this.m40686l();
                                return;
                            }
                            C8932e.m41311a("首页", "频道", C9025c.C9089w.C9094e.f30017b, channelBean.getName());
                            EventBus.getDefault().post(new C9235b(channelBean));
                            ChannelActivity.this.finish();
                        }
                    });
                }
            };
            recyclerView.setAdapter(this.f30735d);
            textView.setText(allChannelBean.getModuleName());
            if (ChannelActivity.this.f30718w) {
                imageView.setVisibility(0);
                if (allChannelBean.isAdd()) {
                    imageView.setImageResource(C8607R.C8609drawable.home_sort_icon_tab_selected);
                } else {
                    imageView.setImageResource(C8607R.C8609drawable.home_sort_icon_tab_add);
                }
            } else {
                imageView.setVisibility(8);
            }
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.channel.ChannelActivity.AllChannelAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ChannelActivity.this.f30718w) {
                        if (allChannelBean.isAdd()) {
                            imageView.setImageResource(C8607R.C8609drawable.home_sort_icon_tab_add);
                        } else {
                            imageView.setImageResource(C8607R.C8609drawable.home_sort_icon_tab_selected);
                        }
                        AllChannelBean allChannelBean2 = allChannelBean;
                        allChannelBean2.setAdd(!allChannelBean2.isAdd());
                        ChannelBean channelBean = new ChannelBean();
                        channelBean.setAdd(allChannelBean.isAdd());
                        channelBean.setChannelType(1);
                        channelBean.setParentModule(allChannelBean.getModuleId());
                        channelBean.setName(allChannelBean.getModuleName());
                        channelBean.setId(allChannelBean.getModuleId());
                        ChannelActivity.this.m40716a(channelBean);
                        ChannelActivity.this.m40686l();
                    }
                }
            });
        }
    }
}
