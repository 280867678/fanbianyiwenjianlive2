package com.one.cucumber.p292ui.video;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.widget.NestedScrollView;
import android.support.p022v7.widget.LinearLayoutManager;
import android.text.TextUtils;
import android.util.JsonReader;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.WonderfulShinfanCommentAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.ShinfanCommentBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.WonderfulSendShinFanCommentEvent;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.comment.VideoCommentInputDialogFragment;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10714r;
import com.one.cucumber.widget.CustomBottomListenerRecyclerView;
import com.tencent.smtt.utils.TbsLog;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.video.WonderfulShinfanCommentFragment */
/* loaded from: classes4.dex */
public class WonderfulShinfanCommentFragment extends BaseRecyclerViewFragment {

    /* renamed from: a */
    public static final int f35757a = 8;

    /* renamed from: c */
    public static final String f35758c = "shinFanId";

    /* renamed from: d */
    public static final String f35759d = "wonderful_type";

    /* renamed from: e */
    public static final int f35760e = 222;

    /* renamed from: f */
    public static final int f35761f = 224;

    /* renamed from: g */
    public static final int f35762g = 226;

    /* renamed from: h */
    public static final int f35763h = 227;

    /* renamed from: i */
    public static final int f35764i = 226;

    /* renamed from: p */
    private static AbstractC10556h f35765p;

    /* renamed from: A */
    private int f35766A;

    /* renamed from: D */
    private int f35769D;

    /* renamed from: E */
    private long f35770E;

    /* renamed from: b */
    NestedScrollView f35771b;

    /* renamed from: j */
    private int f35772j;

    /* renamed from: k */
    private UserInfoBean f35773k;

    /* renamed from: l */
    private WonderfulShinfanCommentAdapter f35774l;

    /* renamed from: m */
    private CustomBottomListenerRecyclerView f35775m;

    /* renamed from: n */
    private RelativeLayout f35776n;

    /* renamed from: o */
    private int f35777o;

    /* renamed from: q */
    private RelativeLayout f35778q;

    /* renamed from: r */
    private RelativeLayout f35779r;

    /* renamed from: s */
    private VideoCommentInputDialogFragment f35780s;

    /* renamed from: t */
    private int f35781t;

    /* renamed from: u */
    private boolean f35782u;

    /* renamed from: z */
    private boolean f35787z;

    /* renamed from: v */
    private int f35783v = 0;

    /* renamed from: w */
    private List<ShinfanCommentBean> f35784w = new ArrayList();

    /* renamed from: x */
    private int f35785x = 1;

    /* renamed from: y */
    private int f35786y = 1;

    /* renamed from: B */
    private boolean f35767B = true;

    /* renamed from: C */
    private int f35768C = 10;

    /* renamed from: c */
    public void m36916c() {
    }

    /* renamed from: a */
    public static WonderfulShinfanCommentFragment m36931a(int i, int i2, AbstractC10556h hVar) {
        WonderfulShinfanCommentFragment wonderfulShinfanCommentFragment = new WonderfulShinfanCommentFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("shinFanId", i);
        bundle.putInt("wonderful_type", i2);
        wonderfulShinfanCommentFragment.setArguments(bundle);
        f35765p = hVar;
        return wonderfulShinfanCommentFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (getArguments() != null) {
            this.f35772j = arguments.getInt("shinFanId");
            this.f35777o = 2;
        }
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.f35770E = 0L;
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    @SuppressLint({"Range"})
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        m36933a();
        if (this.refreshLayout != null) {
            this.refreshLayout.mo33345i(20.0f);
        }
        m36914d();
        initRefreshLayout();
        m36912e();
        m36922b();
        return onCreateView;
    }

    /* renamed from: a */
    public void m36933a() {
        int b = (int) C10714r.m36109b();
        int i = (b * 9) / 16;
        new LinearLayout.LayoutParams(b, i);
        new RelativeLayout.LayoutParams(b, i);
        this.f35781t = i;
    }

    /* renamed from: b */
    public void m36922b() {
        m36916c();
        if (this.f35785x == 1) {
            this.f35769D = 1;
            this.f35776n.setVisibility(0);
            m36932a(this.f35769D);
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        String str;
        super.handleResponse(message);
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 222) {
            hideWaitingDialog();
            this.f35784w = (ArrayList) baseModel.obj;
            if (this.f35782u) {
                m36919b(baseModel.result);
                List<ShinfanCommentBean> list = this.f35784w;
                if (list == null) {
                    this.f35776n.setVisibility(0);
                } else if (list != null && list.size() > 0) {
                    this.f35776n.setVisibility(8);
                    C10624ag.m36660a("DDDDDDDDD", "handleResponse:  rl_bottom_tip.setVisibility(View.VISIBLE)");
                }
            }
            m36923a(true);
            this.refreshLayout.mo33366c();
            this.refreshLayout.mo33363d();
        } else if (i == 224 && (str = baseModel.data) != null) {
            m36926a(str);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 222) {
            if (this.f35782u) {
                this.f35776n.setVisibility(0);
            }
            this.refreshLayout.mo33363d();
            this.refreshLayout.mo33366c();
        } else if (i == 224) {
            this.f35774l.remove(this.f35783v);
            if (baseModel.msg != null || !"".equals(baseModel.msg)) {
                C10650ay.m36464b(baseModel.msg, 1);
            }
        }
        return false;
    }

    /* renamed from: d */
    private void m36914d() {
        if (this.f35780s == null) {
            this.f35780s = VideoCommentInputDialogFragment.m40025a(this.f35772j, "", true, 0, 0);
            this.f35780s.setTargetFragment(this, 224);
            this.f35780s.m40026a(this.f35777o);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f35775m.setNestedScrollingEnabled(true);
    }

    /* renamed from: e */
    private void m36912e() {
        if (this.f35774l == null) {
            this.f35782u = true;
            this.f35775m.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
            this.f35774l = new WonderfulShinfanCommentAdapter(this.mContext, C8607R.C8611layout.item_woderful_shinfan_comment_index, getFragmentManager(), this.f35781t, this.f35775m, this.f35773k, this.f35786y, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.WonderfulShinfanCommentFragment.1
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    C10624ag.m36660a("TCTT", "faiuled,mWoderfulType=" + WonderfulShinfanCommentFragment.this.f35777o);
                    if (C10537c.m36867b(WonderfulShinfanCommentFragment.this.getContext())) {
                        WonderfulShinfanCommentFragment.this.f35780s.m40017a(true);
                        WonderfulShinfanCommentFragment.this.f35780s.m40026a(WonderfulShinfanCommentFragment.this.f35777o);
                        if (WonderfulShinfanCommentFragment.this.getFragmentManager() != null) {
                            WonderfulShinfanCommentFragment.this.f35780s.show(WonderfulShinfanCommentFragment.this.getFragmentManager(), WonderfulShinfanCommentFragment.this.TAG);
                            WonderfulShinfanCommentFragment.this.f35780s.m40015b(WonderfulShinfanCommentFragment.this.f35777o);
                        }
                    }
                }
            });
            this.f35775m.setAdapter(this.f35774l);
        }
        this.f35771b.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.one.cucumber.ui.video.WonderfulShinfanCommentFragment.2
            @Override // android.support.p019v4.widget.NestedScrollView.OnScrollChangeListener
            public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                C10624ag.m36660a("WONDERFUL1", i2 + "");
                if (i2 == 0) {
                    WonderfulShinfanCommentFragment.this.f35775m.setNestedScrollingEnabled(true);
                } else {
                    WonderfulShinfanCommentFragment.this.f35775m.setNestedScrollingEnabled(false);
                }
                if (WonderfulShinfanCommentFragment.this.f35775m.m35498a()) {
                    C10624ag.m36660a("WONDERFUL1", i2 + "底部");
                    WonderfulShinfanCommentFragment.this.f35775m.setNestedScrollingEnabled(true);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m36923a(boolean z) {
        if (this.f35782u) {
            C10624ag.m36660a("WONDERFUL1", "loadCommentData,setNewData");
            this.f35774l.setNewData(this.f35784w);
            if (this.f35784w.size() != this.f35768C) {
                this.refreshLayout.mo33368b(false);
            }
            this.f35782u = false;
            return;
        }
        C10624ag.m36660a("WONDERFUL1", "loadCommentData,finishLoadMore");
        this.f35774l.addData((Collection) this.f35784w);
        this.refreshLayout.mo33363d();
        if (this.f35784w.size() != this.f35768C) {
            this.refreshLayout.mo33368b(false);
        }
    }

    /* renamed from: b */
    private void m36917b(boolean z) {
        this.f35769D++;
        m36932a(this.f35769D);
    }

    /* renamed from: a */
    private void m36932a(int i) {
        C8940b.m41306a(C8915i.f29249cL, ShinfanCommentBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i)).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(this.f35772j)).m41253a(new RequestCallback<ShinfanCommentBean>() { // from class: com.one.cucumber.ui.video.WonderfulShinfanCommentFragment.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<ShinfanCommentBean> baseModel2, boolean z) {
                WonderfulShinfanCommentFragment.this.hideWaitingDialog();
                WonderfulShinfanCommentFragment.this.f35784w = baseModel2.dataList;
                String str = baseModel2.result;
                if (WonderfulShinfanCommentFragment.this.f35782u) {
                    WonderfulShinfanCommentFragment.this.m36919b(str);
                    new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.WonderfulShinfanCommentFragment.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            WonderfulShinfanCommentFragment.this.f35778q.setVisibility(8);
                            WonderfulShinfanCommentFragment.this.f35779r.setVisibility(0);
                        }
                    }, 700L);
                    WonderfulShinfanCommentFragment.this.m36910f();
                }
                if (WonderfulShinfanCommentFragment.this.f35784w != null && WonderfulShinfanCommentFragment.this.f35784w.size() > 0) {
                    WonderfulShinfanCommentFragment.this.f35776n.setVisibility(8);
                    WonderfulShinfanCommentFragment.this.f35779r.setVisibility(8);
                    WonderfulShinfanCommentFragment.this.f35775m.setVisibility(0);
                } else if (WonderfulShinfanCommentFragment.this.f35782u) {
                    WonderfulShinfanCommentFragment.this.f35778q.setVisibility(8);
                    WonderfulShinfanCommentFragment.this.f35779r.setVisibility(0);
                }
                WonderfulShinfanCommentFragment.this.m36923a(true);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                WonderfulShinfanCommentFragment.this.refreshLayout.mo33363d();
                WonderfulShinfanCommentFragment.this.refreshLayout.mo33366c();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                WonderfulShinfanCommentFragment.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m36910f() {
        List<ShinfanCommentBean> list = this.f35784w;
        if (list != null && list.size() > 0) {
            this.f35776n.setVisibility(8);
            this.f35775m.setVisibility(0);
            C10624ag.m36660a("DDDDDDDDD", "handleResponse:  rl_bottom_tip.setVisibility(View.VISIBLE)");
        }
    }

    /* renamed from: a */
    private void m36925a(String str, String str2) {
        this.f35774l.addData(this.f35783v, (int) m36924a(str, str2, C10633an.m36595a().m36558l()));
        this.f35774l.notifyDataSetChanged();
        m36918b(str, str2);
    }

    /* renamed from: b */
    private void m36918b(String str, String str2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29250cM);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(WonderfulAreaDetailActivity.f35705a, this.f35772j);
            jSONObject.put("movSnOri", str2);
            jSONObject.put("msg", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 224, new TypeToken<ArrayList<ShinfanCommentBean>>() { // from class: com.one.cucumber.ui.video.WonderfulShinfanCommentFragment.4
        }.getType()));
    }

    /* renamed from: b */
    private void m36921b(int i) {
        C10650ay.m36464b(getString(C8607R.string.comment_input_sucess_message), 1);
        if (this.f35787z) {
            this.f35766A++;
        }
        ShinfanCommentBean shinfanCommentBean = this.f35774l.getData().get(this.f35783v);
        shinfanCommentBean.setGmtCreate(getString(C8607R.string.comment_content_message_state_two));
        shinfanCommentBean.setId(i);
        this.f35774l.getData().set(this.f35783v, shinfanCommentBean);
        this.f35774l.refreshNotifyItemChanged(this.f35783v);
    }

    /* renamed from: a */
    private ShinfanCommentBean m36924a(String str, String str2, UserInfoBean userInfoBean) {
        ShinfanCommentBean shinfanCommentBean = new ShinfanCommentBean();
        if (userInfoBean.getAliasName() != null) {
            shinfanCommentBean.setAliasName(userInfoBean.getAliasName());
        } else if (userInfoBean.getName() != null) {
            shinfanCommentBean.setAliasName(userInfoBean.getName());
        } else {
            shinfanCommentBean.setAliasName(C10680c.m36297e(userInfoBean.getPhone()));
        }
        shinfanCommentBean.setMsg(str);
        shinfanCommentBean.setSnori(str2);
        shinfanCommentBean.setUserIsUp(0);
        shinfanCommentBean.setUpCnt(0);
        shinfanCommentBean.setId(TbsLog.TBSLOG_CODE_SDK_INIT);
        shinfanCommentBean.setWonderfulId(this.f35772j);
        shinfanCommentBean.setState(0);
        shinfanCommentBean.setGmtCreate(getString(C8607R.string.comment_content_message_state_one));
        shinfanCommentBean.setUserId(userInfoBean.getUserId());
        shinfanCommentBean.setIsExist(0);
        shinfanCommentBean.setGender(userInfoBean.getGender());
        shinfanCommentBean.setIcon(userInfoBean.getIcon());
        return shinfanCommentBean;
    }

    /* renamed from: a */
    private void m36926a(String str) {
        if (this.f35776n.getVisibility() == 0) {
            this.f35776n.setVisibility(8);
        }
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginObject();
                while (true) {
                    if (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("id")) {
                            m36921b(Integer.valueOf(jsonReader.nextString()).intValue());
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m36919b(String str) {
        try {
            this.f35766A = new JSONObject(str).getInt("count");
            if (this.f35766A < 1000) {
                this.f35787z = true;
            } else {
                this.f35787z = false;
            }
            if (f35765p != null) {
                f35765p.refreshAction(Integer.valueOf(this.f35766A));
            }
            m36908g();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: g */
    private void m36908g() {
        this.f35774l.m41650a(this.f35786y);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void initRefreshLayout() {
        super.initRefreshLayout();
        if (this.refreshLayout != null) {
            this.refreshLayout.mo33364c(true);
            this.refreshLayout.mo33368b(true);
            this.refreshLayout.mo33360d(false);
            this.refreshLayout.mo33335m(false);
            this.refreshLayout.mo33344i(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        m36917b(this.f35767B);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        m36906h();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    /* renamed from: h */
    private void m36906h() {
        this.f35782u = true;
        this.f35769D = 1;
        this.f35776n.setVisibility(0);
        m36932a(this.f35769D);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_wonderful_shinfan_comment;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        addClickListener(C8607R.C8610id.img_close_marquee);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35775m = (CustomBottomListenerRecyclerView) findViewById(C8607R.C8610id.recyclerview_comment_index);
        this.f35771b = (NestedScrollView) findViewById(C8607R.C8610id.sl_comment);
        this.f35776n = (RelativeLayout) findViewById(C8607R.C8610id.rl_comment_empty_layout);
        this.f35778q = (RelativeLayout) findViewById(C8607R.C8610id.rl_comment_loading_show);
        this.f35779r = (RelativeLayout) findViewById(C8607R.C8610id.rl_comment_empty_show);
    }

    public void onEventMainThread(WonderfulSendShinFanCommentEvent wonderfulSendShinFanCommentEvent) {
        if (wonderfulSendShinFanCommentEvent != null && !TextUtils.isEmpty(wonderfulSendShinFanCommentEvent.snori)) {
            m36925a(wonderfulSendShinFanCommentEvent.content, wonderfulSendShinFanCommentEvent.snori);
        }
    }
}
