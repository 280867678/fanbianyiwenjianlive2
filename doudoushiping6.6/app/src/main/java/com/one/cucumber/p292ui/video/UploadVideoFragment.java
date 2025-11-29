package com.one.cucumber.p292ui.video;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Message;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.AttentionRecommendAdapter;
import com.one.cucumber.adapter.AttentionUserAvatarsAdapter;
import com.one.cucumber.adapter.CommunityHomeAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AttentionRecommendBean;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.RefreshUploadVideoDataEvent;
import com.one.cucumber.entity.event.RefreshUploadVideosEvent;
import com.one.cucumber.entity.event.RefreshVideoList;
import com.one.cucumber.entity.event.ReportVideosEvent;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p276a.AbstractC8623b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.AttentionListActivity;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.widget.C10987aa;
import com.one.cucumber.widget.component.ChangeRefreshView;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.shuyu.gsyvideoplayer.C11665e;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.success.wtsecret.base.C11999d;
import com.tomatolive.library.http.RequestParams;
import com.xiaomi.mipush.sdk.C16737c;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.DbManager;

/* renamed from: com.one.cucumber.ui.video.UploadVideoFragment */
/* loaded from: classes4.dex */
public class UploadVideoFragment extends BaseRecyclerViewFragment implements AbstractC8623b {

    /* renamed from: f */
    private static final int f35314f = 1;

    /* renamed from: g */
    private static final int f35315g = 3;

    /* renamed from: h */
    private static final int f35316h = 4;

    /* renamed from: i */
    private static final int f35317i = 5;

    /* renamed from: o */
    private static final String f35318o = "moduleId";

    /* renamed from: p */
    private static final String f35319p = "classifyId";

    /* renamed from: q */
    private static final String f35320q = "title";

    /* renamed from: A */
    private RelativeLayout f35321A;

    /* renamed from: B */
    private boolean f35322B;

    /* renamed from: C */
    private ArrayList<FansBean> f35323C;

    /* renamed from: G */
    private ArrayList<AttentionRecommendBean> f35327G;

    /* renamed from: H */
    private RecyclerView f35328H;

    /* renamed from: I */
    private AttentionRecommendAdapter f35329I;

    /* renamed from: J */
    private AttentionUserAvatarsAdapter f35330J;

    /* renamed from: K */
    private RelativeLayout f35331K;

    /* renamed from: L */
    private long f35332L;

    /* renamed from: M */
    private ArrayList<AttentionRecommendBean> f35333M;

    /* renamed from: N */
    private boolean f35334N;

    /* renamed from: Q */
    private int f35337Q;

    /* renamed from: R */
    private int f35338R;

    /* renamed from: S */
    private FansBean f35339S;

    /* renamed from: a */
    CommunityHomeAdapter f35340a;

    /* renamed from: b */
    ArrayList<CommunityBean> f35341b;

    /* renamed from: c */
    RelativeLayout f35342c;

    /* renamed from: d */
    private View f35343d;

    /* renamed from: e */
    private AbstractC11536j f35344e;

    /* renamed from: n */
    private boolean f35349n;

    /* renamed from: r */
    private String f35350r;

    /* renamed from: s */
    private Gloading.Holder f35351s;

    /* renamed from: t */
    private Gloading.Holder f35352t;

    /* renamed from: u */
    private DbManager f35353u;

    /* renamed from: v */
    private RecyclerView f35354v;

    /* renamed from: w */
    private RecyclerView f35355w;

    /* renamed from: z */
    private RelativeLayout f35358z;

    /* renamed from: j */
    private int f35345j = 1;

    /* renamed from: k */
    private int f35346k = 10;

    /* renamed from: l */
    private int f35347l = 0;

    /* renamed from: m */
    private boolean f35348m = false;

    /* renamed from: x */
    private int f35356x = 0;

    /* renamed from: y */
    private int f35357y = 2;

    /* renamed from: D */
    private int f35324D = 1;

    /* renamed from: E */
    private int f35325E = 30;

    /* renamed from: F */
    private int f35326F = 1;

    /* renamed from: O */
    private int f35335O = -1;

    /* renamed from: P */
    private int f35336P = -1;

    /* renamed from: b */
    private int m37228b(int i) {
        if (i == 0) {
            return 2;
        }
        if (i != 1) {
            return (i == 2 || i != 3) ? 0 : 1;
        }
        return 3;
    }

    /* renamed from: a */
    public static UploadVideoFragment m37236a(int i, int i2, String str) {
        UploadVideoFragment uploadVideoFragment = new UploadVideoFragment();
        C10624ag.m36660a("AAAAAA", "newInstance11");
        Bundle bundle = new Bundle();
        bundle.putInt(f35318o, i);
        bundle.putInt(f35319p, i2);
        bundle.putString("title", str);
        uploadVideoFragment.setArguments(bundle);
        return uploadVideoFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.f35332L = System.currentTimeMillis();
        this.f35350r = "";
        this.f35341b = new ArrayList<>();
        this.f35323C = new ArrayList<>();
        this.f35327G = new ArrayList<>();
        this.f35333M = new ArrayList<>();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.f35343d == null) {
            this.f35343d = super.onCreateView(layoutInflater, viewGroup, bundle);
            C10624ag.m36660a("AAAAAA", "onCreateView333");
            this.f35340a = new CommunityHomeAdapter(this.mContext);
            this.f35340a.m41966a(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.1
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    if (obj != null) {
                        UploadVideoFragment.this.parentInitSpeed((TextView) obj);
                    }
                }
            }, new AbstractC10557i() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.8
                @Override // com.one.cucumber.p292ui.video.AbstractC10557i
                /* renamed from: a */
                public void mo35460a(Object obj) {
                }

                @Override // com.one.cucumber.p292ui.video.AbstractC10557i
                /* renamed from: a */
                public void mo35459a(Object obj, Object obj2) {
                    if (obj != null && obj2 != null) {
                        final int intValue = ((Integer) obj).intValue();
                        final String str = (String) obj2;
                        C10987aa.m35112a((Activity) UploadVideoFragment.this.mContext, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.8.1
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj3) {
                                if (obj3 != null) {
                                    UploadVideoFragment uploadVideoFragment = UploadVideoFragment.this;
                                    String string = UploadVideoFragment.this.getString(C8607R.string.unable_to_player);
                                    uploadVideoFragment.requestUserFeedBack(string, str + "", intValue);
                                }
                            }
                        });
                    }
                }
            }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.9
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    UploadVideoFragment.this.m37229b();
                }
            }, true);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext, 1, false);
            this.f35355w.setAdapter(this.f35340a);
            this.f35355w.setLayoutManager(linearLayoutManager);
            this.f35355w.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.10
                @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    super.onScrollStateChanged(recyclerView, i);
                    UploadVideoFragment.this.m37221c(i);
                }

                @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    super.onScrolled(recyclerView, i, i2);
                }
            });
            m37217d();
            this.f35352t = Gloading.getDefault().wrap(this.f35331K).withRetry(new Runnable() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.11
                @Override // java.lang.Runnable
                public void run() {
                    UploadVideoFragment.this.f35345j = 1;
                    UploadVideoFragment.this.m37222c();
                }
            });
            this.f35351s = Gloading.getDefault().wrap(this.f35343d).withRetry(new Runnable() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.12
                @Override // java.lang.Runnable
                public void run() {
                    UploadVideoFragment.this.f35345j = 1;
                    UploadVideoFragment.this.m37222c();
                }
            });
            this.f35358z.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.13
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    UploadVideoFragment.this.f35345j = 1;
                    UploadVideoFragment.this.m37222c();
                }
            });
            this.f35352t.showLoading();
        }
        return this.f35351s.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        if (this.f35334N) {
            C10624ag.m36660a("PAPATTTT", "触发Upload,onLazyLoad");
            m37222c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m37222c() {
        m37210f();
        m37220c(1, 10);
        m37238a(1);
    }

    /* renamed from: d */
    private void m37217d() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(0);
        this.f35354v.setLayoutManager(linearLayoutManager);
        this.f35330J = new AttentionUserAvatarsAdapter(getActivity());
        this.f35354v.setAdapter(this.f35330J);
        this.f35330J.m42005a(new AttentionUserAvatarsAdapter.AbstractC8638b() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.14
            @Override // com.one.cucumber.adapter.AttentionUserAvatarsAdapter.AbstractC8638b
            /* renamed from: a */
            public void mo37202a(FansBean fansBean, int i) {
                C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f29994b, fansBean.getMyInviteCode(), fansBean.getName());
                UserSpaceActivity.m38661a(UploadVideoFragment.this.getActivity(), fansBean.getMyInviteCode(), C9025c.C9052b.C9055c.f29876f);
            }
        });
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 3);
        gridLayoutManager.setAutoMeasureEnabled(true);
        this.f35328H.setLayoutManager(gridLayoutManager);
        this.f35329I = new AttentionRecommendAdapter(getActivity());
        this.f35328H.setAdapter(this.f35329I);
        this.f35329I.m42011a(new AttentionRecommendAdapter.AbstractC8636b() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.15
            @Override // com.one.cucumber.adapter.AttentionRecommendAdapter.AbstractC8636b
            /* renamed from: a */
            public void mo37201a(AttentionRecommendBean attentionRecommendBean, int i) {
                C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f29994b, attentionRecommendBean.getMyInviteCode(), attentionRecommendBean.getName());
                UserSpaceActivity.m38661a(UploadVideoFragment.this.getActivity(), attentionRecommendBean.getMyInviteCode(), C9025c.C9052b.C9055c.f29876f);
            }
        });
    }

    /* renamed from: e */
    private void m37213e() {
        this.f35330J.m42004a(this.f35323C);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        this.f35345j++;
        this.f35348m = true;
        m37237a(this.f35345j, this.f35346k);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        C10624ag.m36660a("AAAAAA", "responseInitData1");
        this.f35345j = 1;
        this.f35348m = false;
        this.f35322B = false;
        m37222c();
    }

    /* renamed from: a */
    public void m37237a(int i, int i2) {
        m37227b(i, i2);
    }

    /* renamed from: b */
    public void m37227b(final int i, int i2) {
        C8940b.m41306a(C8915i.f29207bW, CommunityBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i)).m41250a(RequestParams.PAGE_SIZE, Integer.valueOf(i2)).m41253a(new RequestCallback<CommunityBean>() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CommunityBean> baseModel2, boolean z) {
                UploadVideoFragment.this.f35344e.mo33363d();
                UploadVideoFragment.this.f35344e.mo33366c();
                UploadVideoFragment.this.m37230a(baseModel2.dataList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                if (i == 1) {
                    if (!NetworkUtils.isConnected(UploadVideoFragment.this.mContext)) {
                        C10624ag.m36660a("AAAA", "responseAttentionList = false2");
                        UploadVideoFragment.this.f35352t.showNetError();
                    } else {
                        C10624ag.m36660a("AAAA", "responseAttentionList = false1");
                        UploadVideoFragment.this.f35352t.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.attention_users_no_upload_video);
                    }
                    UploadVideoFragment.this.f35322B = false;
                }
                UploadVideoFragment.this.f35344e.mo33363d();
                UploadVideoFragment.this.f35344e.mo33366c();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                UploadVideoFragment.this.hideWaitingDialog();
            }
        });
    }

    /* renamed from: c */
    public void m37220c(int i, int i2) {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null && !C11999d.m31839a(l.getMyInviteCode())) {
            CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29208bX);
            cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
            cucumberParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(i2));
            cucumberParams.addParameter("inviteCode", l.getMyInviteCode());
            cucumberParams.setAsJsonContent(true);
            cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<FansBean>>() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.3
            }.getType()));
        }
    }

    /* renamed from: d */
    public void m37215d(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29209bY);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("movId", i);
            jSONObject.put("type", i2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 3, new TypeToken<ArrayList<String>>() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.4
        }.getType()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m37230a(ArrayList<CommunityBean> arrayList) {
        if (arrayList.size() < 10) {
            C10624ag.m36660a("AAAAAA", "responseInitData1,触发没有下一页");
            this.f35344e.mo33355f();
            this.f35344e.mo33328t(true);
        } else {
            C10624ag.m36660a("AAAAAA", "responseInitData1,没有触发没下一页");
            this.f35344e.mo33363d();
            this.f35344e.mo33328t(false);
        }
        if (arrayList != null && arrayList.size() != 0) {
            this.f35321A.setVisibility(8);
            this.f35322B = true;
            this.f35352t.showLoadSuccess();
            new ArrayList();
            if (this.f35348m) {
                ArrayList<CommunityBean> b = this.f35340a.m41962b();
                if (b != null) {
                    b.addAll(arrayList);
                }
                this.f35348m = false;
                arrayList = b;
            }
            this.f35341b = arrayList;
            C10624ag.m36660a("AAA", "dataList=" + this.f35341b.size());
            this.f35340a.m41959b(this.f35341b);
            if (this.f35345j == 1) {
                this.f35340a.m41964a(this.f35327G);
            }
            this.f35340a.notifyDataSetChanged();
        } else if (this.f35345j == 1) {
            this.f35322B = false;
            this.f35321A.setVisibility(0);
            C10624ag.m36660a("TTTT", "responseInitData = false");
        }
    }

    /* renamed from: b */
    public void m37223b(ArrayList<FansBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            this.f35358z.setVisibility(8);
            C10624ag.m36660a("TTTT", "responseAttentionList = mInitData");
            this.f35323C.clear();
            this.f35323C.addAll(arrayList);
            m37213e();
        } else if (this.f35345j == 1) {
            this.f35358z.setVisibility(0);
            this.f35322B = false;
        }
    }

    /* renamed from: a */
    private void m37235a(FansBean fansBean) {
        C8940b.m41306a(C8915i.f29206bV, String.class).m41250a("attentionInviteCode", fansBean.getMyInviteCode()).m41250a("type", Integer.valueOf((fansBean.getType() == 2 || fansBean.getType() == 3) ? 1 : 0)).m41248b().m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                boolean z2;
                if (!(C11999d.m31839a(baseModel2.msg) || UploadVideoFragment.this.f35339S == null)) {
                    if (UploadVideoFragment.this.f35339S.getType() == 0 || UploadVideoFragment.this.f35339S.getType() == 1) {
                        for (int i = 0; i < UploadVideoFragment.this.f35323C.size(); i++) {
                            if (((FansBean) UploadVideoFragment.this.f35323C.get(i)).getMyInviteCode().equals(UploadVideoFragment.this.f35339S.getMyInviteCode())) {
                                C10624ag.m36660a("AAA", "移除" + UploadVideoFragment.this.f35339S.getMyInviteCode());
                                UploadVideoFragment.this.f35323C.remove(i);
                                if (UploadVideoFragment.this.f35323C.size() == 0) {
                                    UploadVideoFragment.this.f35358z.setVisibility(0);
                                    UploadVideoFragment.this.m37210f();
                                    UploadVideoFragment.this.f35322B = false;
                                }
                            }
                        }
                        C10650ay.m36468a(UploadVideoFragment.this.getActivity(), baseModel2.msg, 1);
                        UploadVideoFragment.this.f35330J.m42004a(UploadVideoFragment.this.f35323C);
                        UploadVideoFragment.this.f35330J.notifyDataSetChanged();
                    } else {
                        C10624ag.m36660a("AAA", "不刷新数据,smallVideoAdapter.getItemCount()=" + UploadVideoFragment.this.f35340a.getItemCount() + ".dataList.size()=" + UploadVideoFragment.this.f35341b.size());
                        if (UploadVideoFragment.this.f35323C.size() == 0 || !((FansBean) UploadVideoFragment.this.f35323C.get(0)).getMyInviteCode().equals(UploadVideoFragment.this.f35339S.getMyInviteCode())) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= UploadVideoFragment.this.f35323C.size()) {
                                    z2 = false;
                                    break;
                                } else if (((FansBean) UploadVideoFragment.this.f35323C.get(i2)).getMyInviteCode().equals(UploadVideoFragment.this.f35339S.getMyInviteCode())) {
                                    C10624ag.m36660a("AAA", "移除" + UploadVideoFragment.this.f35339S.getMyInviteCode());
                                    z2 = true;
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                            if (!z2) {
                                C10650ay.m36468a(UploadVideoFragment.this.getActivity(), baseModel2.msg, 1);
                                if (UploadVideoFragment.this.f35323C.size() == 0) {
                                    UploadVideoFragment.this.refresh();
                                } else {
                                    UploadVideoFragment.this.f35322B = true;
                                    UploadVideoFragment.this.f35323C.add(0, UploadVideoFragment.this.f35339S);
                                    UploadVideoFragment.this.f35330J.notifyDataSetChanged();
                                }
                                UploadVideoFragment.this.f35352t.showLoadSuccess();
                                UploadVideoFragment.this.f35358z.setVisibility(8);
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    if (UploadVideoFragment.this.f35340a.getItemCount() <= 0 && (UploadVideoFragment.this.f35339S.getType() == 2 || UploadVideoFragment.this.f35339S.getType() == 3)) {
                        C10624ag.m36660a("AAA", "刷新数据1,smallVideoAdapter.getItemCount()=" + UploadVideoFragment.this.f35340a.getItemCount() + ".dataList.size()=" + UploadVideoFragment.this.f35341b.size());
                        UploadVideoFragment.this.m37222c();
                    }
                    if (UploadVideoFragment.this.f35340a.m41975a().size() > 0 && !C11999d.m31839a(UploadVideoFragment.this.f35339S.getMyInviteCode())) {
                        for (int i3 = 0; i3 < UploadVideoFragment.this.f35340a.m41975a().size(); i3++) {
                            if (UploadVideoFragment.this.f35339S.getMyInviteCode().equals(UploadVideoFragment.this.f35340a.m41975a().get(i3).getMyInviteCode())) {
                                UploadVideoFragment.this.f35340a.m41975a().get(i3).setType(UploadVideoFragment.this.f35339S.getType());
                                if (UploadVideoFragment.this.f35340a.f27890l.get(0) == null) {
                                    return;
                                }
                                if (!(UploadVideoFragment.this.f35340a.f27890l == null || UploadVideoFragment.this.f35340a.m41975a().get(i3) == null)) {
                                    switch (UploadVideoFragment.this.f35340a.f27890l.get(0).getItemViewType()) {
                                        case 21:
                                            CommunityHomeAdapter.GifHolder gifHolder = (CommunityHomeAdapter.GifHolder) UploadVideoFragment.this.f35340a.f27890l.get(0);
                                            if (!(gifHolder == null || gifHolder.m41937a() == null)) {
                                                gifHolder.m41937a().notifyItemChanged(i3);
                                                continue;
                                            }
                                            break;
                                        case 22:
                                            CommunityHomeAdapter.GraphicHolder graphicHolder = (CommunityHomeAdapter.GraphicHolder) UploadVideoFragment.this.f35340a.f27890l.get(0);
                                            if (graphicHolder != null) {
                                                if (graphicHolder.m41928a() != null) {
                                                    graphicHolder.m41928a().notifyItemChanged(i3);
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            } else {
                                                continue;
                                            }
                                        case 23:
                                            CommunityHomeAdapter.BegNumberHolder begNumberHolder = (CommunityHomeAdapter.BegNumberHolder) UploadVideoFragment.this.f35340a.f27890l.get(0);
                                            if (begNumberHolder != null) {
                                                if (begNumberHolder.m41945a() != null) {
                                                    begNumberHolder.m41945a().notifyItemChanged(i3);
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            } else {
                                                continue;
                                            }
                                        case 24:
                                            CommunityHomeAdapter.RecyclerItemViewHolder recyclerItemViewHolder = (CommunityHomeAdapter.RecyclerItemViewHolder) UploadVideoFragment.this.f35340a.f27890l.get(0);
                                            if (recyclerItemViewHolder != null) {
                                                if (recyclerItemViewHolder.m41920a() != null) {
                                                    recyclerItemViewHolder.m41920a().notifyItemChanged(i3);
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            } else {
                                                continue;
                                            }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (!C11999d.m31839a(baseModel2.msg)) {
                    C10650ay.m36468a(UploadVideoFragment.this.getActivity(), baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                UploadVideoFragment.this.hideWaitingDialog();
            }
        });
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        FansBean fansBean;
        boolean z;
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 1) {
            this.f35352t.showLoadSuccess();
            m37223b((ArrayList) baseModel.obj);
        } else if (i != 3) {
            if (i != 4) {
                if (i == 5) {
                    m37218c((ArrayList) baseModel.obj);
                }
            } else if (!TextUtils.isEmpty(baseModel.msg) && (fansBean = this.f35339S) != null) {
                if (fansBean.getType() == 0 || this.f35339S.getType() == 1) {
                    for (int i2 = 0; i2 < this.f35323C.size(); i2++) {
                        if (this.f35323C.get(i2).getMyInviteCode().equals(this.f35339S.getMyInviteCode())) {
                            C10624ag.m36660a("AAA", "移除" + this.f35339S.getMyInviteCode());
                            this.f35323C.remove(i2);
                            if (this.f35323C.size() == 0) {
                                this.f35358z.setVisibility(0);
                                m37210f();
                                this.f35322B = false;
                            }
                        }
                    }
                    C10650ay.m36468a(getActivity(), baseModel.msg, 1);
                    this.f35330J.m42004a(this.f35323C);
                    this.f35330J.notifyDataSetChanged();
                } else {
                    C10624ag.m36660a("AAA", "不刷新数据,smallVideoAdapter.getItemCount()=" + this.f35340a.getItemCount() + ".dataList.size()=" + this.f35341b.size());
                    if (this.f35323C.size() == 0 || !this.f35323C.get(0).getMyInviteCode().equals(this.f35339S.getMyInviteCode())) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= this.f35323C.size()) {
                                z = false;
                                break;
                            } else if (this.f35323C.get(i3).getMyInviteCode().equals(this.f35339S.getMyInviteCode())) {
                                C10624ag.m36660a("AAA", "移除" + this.f35339S.getMyInviteCode());
                                z = true;
                                break;
                            } else {
                                i3++;
                            }
                        }
                        if (!z) {
                            C10650ay.m36468a(getActivity(), baseModel.msg, 1);
                            if (this.f35323C.size() == 0) {
                                refresh();
                            } else {
                                this.f35322B = true;
                                this.f35323C.add(0, this.f35339S);
                                this.f35330J.notifyDataSetChanged();
                            }
                            this.f35352t.showLoadSuccess();
                            this.f35358z.setVisibility(8);
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (this.f35340a.getItemCount() <= 0 && (this.f35339S.getType() == 2 || this.f35339S.getType() == 3)) {
                    C10624ag.m36660a("AAA", "刷新数据1,smallVideoAdapter.getItemCount()=" + this.f35340a.getItemCount() + ".dataList.size()=" + this.f35341b.size());
                    m37222c();
                }
                if (this.f35340a.m41975a().size() > 0 && !C11999d.m31839a(this.f35339S.getMyInviteCode())) {
                    for (int i4 = 0; i4 < this.f35340a.m41975a().size(); i4++) {
                        if (this.f35339S.getMyInviteCode().equals(this.f35340a.m41975a().get(i4).getMyInviteCode())) {
                            this.f35340a.m41975a().get(i4).setType(this.f35339S.getType());
                            if (this.f35340a.f27890l.get(0) == null) {
                                return;
                            }
                            if (!(this.f35340a.f27890l == null || this.f35340a.m41975a().get(i4) == null)) {
                                switch (this.f35340a.f27890l.get(0).getItemViewType()) {
                                    case 21:
                                        CommunityHomeAdapter.GifHolder gifHolder = (CommunityHomeAdapter.GifHolder) this.f35340a.f27890l.get(0);
                                        if (!(gifHolder == null || gifHolder.m41937a() == null)) {
                                            gifHolder.m41937a().notifyItemChanged(i4);
                                            continue;
                                        }
                                        break;
                                    case 22:
                                        CommunityHomeAdapter.GraphicHolder graphicHolder = (CommunityHomeAdapter.GraphicHolder) this.f35340a.f27890l.get(0);
                                        if (graphicHolder != null) {
                                            if (graphicHolder.m41928a() != null) {
                                                graphicHolder.m41928a().notifyItemChanged(i4);
                                                break;
                                            } else {
                                                break;
                                            }
                                        } else {
                                            continue;
                                        }
                                    case 23:
                                        CommunityHomeAdapter.BegNumberHolder begNumberHolder = (CommunityHomeAdapter.BegNumberHolder) this.f35340a.f27890l.get(0);
                                        if (begNumberHolder != null) {
                                            if (begNumberHolder.m41945a() != null) {
                                                begNumberHolder.m41945a().notifyItemChanged(i4);
                                                break;
                                            } else {
                                                break;
                                            }
                                        } else {
                                            continue;
                                        }
                                    case 24:
                                        CommunityHomeAdapter.RecyclerItemViewHolder recyclerItemViewHolder = (CommunityHomeAdapter.RecyclerItemViewHolder) this.f35340a.f27890l.get(0);
                                        if (recyclerItemViewHolder != null) {
                                            if (recyclerItemViewHolder.m41920a() != null) {
                                                recyclerItemViewHolder.m41920a().notifyItemChanged(i4);
                                                break;
                                            } else {
                                                break;
                                            }
                                        } else {
                                            continue;
                                        }
                                }
                            }
                        }
                    }
                }
            }
        } else if (!TextUtils.isEmpty(baseModel.msg)) {
            C10650ay.m36468a(getActivity(), baseModel.msg, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m37210f() {
        this.f35324D = 1;
        m37212e(this.f35324D, this.f35325E);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i != 1) {
            if (i != 3) {
                if (i == 4 && !TextUtils.isEmpty(baseModel.msg)) {
                    C10650ay.m36468a(getActivity(), baseModel.msg, 1);
                }
            } else if (!TextUtils.isEmpty(baseModel.msg)) {
                C10650ay.m36468a(getActivity(), baseModel.msg, 1);
            }
        } else if (this.f35323C.size() == 0) {
            this.f35358z.setVisibility(0);
            this.f35322B = false;
        }
        return super.handleResponseError(message);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_upload_video;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.btn_focus_all);
        addClickListener(C8607R.C8610id.change_refresh_view);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35321A = (RelativeLayout) findViewById(C8607R.C8610id.rl_comment_empty_show);
        this.f35344e = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f35344e.mo33330r(true);
        this.f35354v = (RecyclerView) findViewById(C8607R.C8610id.rv_focus_avatars);
        this.f35355w = (RecyclerView) findViewById(C8607R.C8610id.recycler_video);
        this.f35358z = (RelativeLayout) findViewById(C8607R.C8610id.rl_comment_empty_layout);
        this.f35342c = (RelativeLayout) findViewById(C8607R.C8610id.rl_empty);
        this.f35328H = (RecyclerView) findViewById(C8607R.C8610id.rv_recommend_list);
        this.f35331K = (RelativeLayout) findViewById(C8607R.C8610id.rl_attention_recommend);
    }

    /* renamed from: com.one.cucumber.ui.video.UploadVideoFragment$b */
    /* loaded from: classes4.dex */
    public class DialogInterface$OnClickListenerC10425b implements DialogInterface.OnClickListener {
        public DialogInterface$OnClickListenerC10425b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            PromoteActivity.m38495a(UploadVideoFragment.this.mContext);
        }
    }

    /* renamed from: com.one.cucumber.ui.video.UploadVideoFragment$a */
    /* loaded from: classes4.dex */
    public class C10424a {
        public C10424a() {
        }

        /* renamed from: a */
        public void m37200a(TextView textView) {
            UploadVideoFragment.this.parentInitSpeed(textView);
        }
    }

    /* renamed from: a */
    public void m37238a(int i) {
        this.f35344e.mo33368b(true);
        m37227b(i, 10);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.btn_focus_all) {
            C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f29995c);
            UserInfoBean l = C10633an.m36595a().m36558l();
            if (l != null && !C11999d.m31839a(l.getMyInviteCode())) {
                AttentionListActivity.m39100a(getActivity(), l.getMyInviteCode());
            }
        } else if (view.getId() != C8607R.C8610id.change_refresh_view) {
        } else {
            if (System.currentTimeMillis() - this.f35332L < 1000) {
                this.f35332L = System.currentTimeMillis();
                return;
            }
            this.f35332L = System.currentTimeMillis();
            C10624ag.m36660a("TCTT", "mAttentionRecommendLists.size()" + this.f35327G.size());
            if (this.f35327G.size() <= 6) {
                C10624ag.m36660a("TCTT", "小于6个" + this.f35327G.size());
                return;
            }
            C8932e.m41311a("关注", "关注推荐", C9025c.C9052b.C9056d.f29881c);
            this.f35326F++;
            this.f35338R = (this.f35326F - 1) * 6;
            int size = this.f35327G.size();
            int i = this.f35326F;
            if (size <= i * 6) {
                this.f35337Q = this.f35327G.size();
                this.f35326F = 0;
            } else {
                this.f35337Q = i * 6;
            }
            this.f35333M.clear();
            C10624ag.m36660a("TCTT", "mStartChange=" + this.f35338R + ",mEndChange" + this.f35337Q);
            this.f35333M.addAll(this.f35327G.subList(this.f35338R, this.f35337Q));
            this.f35329I.m42008a(this.f35333M);
            this.f35329I.notifyDataSetChanged();
            if (view instanceof ChangeRefreshView) {
                ((ChangeRefreshView) view).m34993a();
            }
        }
    }

    /* renamed from: b */
    public void m37229b() {
        onInvisibleLoad();
    }

    public void onEventMainThread(RefreshUploadVideosEvent refreshUploadVideosEvent) {
        if (refreshUploadVideosEvent != null) {
            this.f35339S = refreshUploadVideosEvent.fansBean;
            m37235a(this.f35339S);
        }
    }

    public void onEventMainThread(ReportVideosEvent reportVideosEvent) {
        if (reportVideosEvent != null) {
            int i = reportVideosEvent.type + 1;
            C10624ag.m36660a("TCT", "举报,position=" + i);
            if (i >= 2) {
                i++;
            }
            m37215d(reportVideosEvent.movId, i);
        }
    }

    public void onEventMainThread(RefreshUploadVideoDataEvent refreshUploadVideoDataEvent) {
        if (refreshUploadVideoDataEvent != null) {
            int i = refreshUploadVideoDataEvent.action;
            C10624ag.m36660a("TCT", "点击切换到关注列表的处理,action=" + i);
            UserInfoBean l = C10633an.m36595a().m36558l();
            if (l != null) {
                l.getUserCls();
            }
            if (i != -1 && i != 4 && i != 1 && i == 2) {
                if (!this.f35322B) {
                    C10624ag.m36660a("AAAAAA", "RefreshUploadVideoDataEvent--1");
                    m37222c();
                } else if (l != null && l.getUserCls() == 2) {
                    C10624ag.m36660a("AAAAAA", "RefreshUploadVideoDataEvent--2");
                    this.f35358z.setVisibility(8);
                } else if (l != null && l.getUserCls() != 2) {
                    C10624ag.m36660a("AAAAAA", "RefreshUploadVideoDataEvent--3");
                    this.f35324D = 1;
                    this.f35322B = false;
                    this.f35358z.setVisibility(0);
                }
            }
        }
    }

    /* renamed from: e */
    public void m37212e(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29265cb);
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(i2));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 5, new TypeToken<ArrayList<AttentionRecommendBean>>() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.6
        }.getType()));
    }

    /* renamed from: c */
    public void m37218c(ArrayList<AttentionRecommendBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            this.f35324D++;
            this.f35331K.setVisibility(0);
            this.f35327G.clear();
            this.f35327G.addAll(arrayList);
            C10624ag.m36660a("TCTT", "BresponseRecommendList,mAttentionRecommendLists.size()" + this.f35327G.size());
            this.f35329I.m42008a(this.f35327G);
            this.f35329I.notifyDataSetChanged();
        } else if (this.f35324D == 1) {
            this.f35352t.showLoadFailed();
            this.f35327G.clear();
            this.f35329I.m42008a(this.f35327G);
            C10624ag.m36660a("TCTT", "AresponseRecommendList,mAttentionRecommendLists.size()" + this.f35327G.size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m37221c(final int i) {
        this.f35355w.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.-$$Lambda$UploadVideoFragment$4czvaxOHkmSvTztiC6LJIm13VTc
            @Override // java.lang.Runnable
            public final void run() {
                UploadVideoFragment.this.m37216d(i);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m37216d(int i) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f35355w.getLayoutManager();
        int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        if (findFirstCompletelyVisibleItemPosition >= 0 && findLastCompletelyVisibleItemPosition <= this.f35341b.size()) {
            try {
                CommunityBean communityBean = (CommunityBean) this.f35341b.get(findFirstCompletelyVisibleItemPosition).getData();
                if (communityBean.getType() != 2) {
                    if (communityBean.getType() != 4) {
                        return;
                    }
                }
            } catch (Exception unused) {
            }
            C10624ag.m36660a("DDDDDDDDDDDD", "setGifLogic: 1111111111,newState=" + i + C16737c.f52602r);
            if (i != 0) {
                return;
            }
            if (findFirstCompletelyVisibleItemPosition != this.f35335O || this.f35336P != findLastCompletelyVisibleItemPosition) {
                this.f35335O = findFirstCompletelyVisibleItemPosition;
                this.f35336P = findLastCompletelyVisibleItemPosition;
                int i2 = findFirstCompletelyVisibleItemPosition - 1;
                if (i2 >= 0 && this.f35341b.get(i2) != null && (this.f35341b.get(i2).getType() == 2 || this.f35341b.get(i2).getType() == 4)) {
                    this.f35341b.get(i2).setShowGif(false);
                    this.f35340a.notifyItemChanged(i2);
                }
                if (this.f35341b.size() >= 1 && this.f35341b.get(findFirstCompletelyVisibleItemPosition) != null && (this.f35341b.get(findFirstCompletelyVisibleItemPosition).getType() == 2 || this.f35341b.get(findFirstCompletelyVisibleItemPosition).getType() == 4)) {
                    this.f35341b.get(findFirstCompletelyVisibleItemPosition).setShowGif(true);
                    this.f35340a.notifyItemChanged(findFirstCompletelyVisibleItemPosition);
                }
                int i3 = findFirstCompletelyVisibleItemPosition + 1;
                if (i3 < this.f35341b.size() && this.f35341b.get(i3) != null) {
                    if (this.f35341b.get(i3).getType() == 2 || this.f35341b.get(i3).getType() == 4) {
                        this.f35341b.get(i3).setShowGif(false);
                        this.f35340a.notifyItemChanged(i3);
                    }
                }
            }
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, android.support.p019v4.app.Fragment
    public void onStop() {
        super.onStop();
        C10624ag.m36660a("ZZZQQQ", "communityHome，onStop,GSYVideoManager.instance().getPlayPosition()=" + C11665e.m33031a().getPlayPosition());
        if (C11665e.m33031a().getPlayPosition() >= 0 && this.f35340a != null && this.f35341b.size() > C11665e.m33031a().getPlayPosition() && this.f35340a.m41968a(this.f35341b.get(C11665e.m33031a().getPlayPosition()))) {
            CommunityHomeAdapter.RecyclerItemViewHolder recyclerItemViewHolder = (CommunityHomeAdapter.RecyclerItemViewHolder) this.f35340a.f27890l.get(Integer.valueOf(C11665e.m33031a().getPlayPosition()));
            if (recyclerItemViewHolder != null && recyclerItemViewHolder.f28085x != null) {
                recyclerItemViewHolder.f28085x.m35496a();
                recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.img_item_start).setVisibility(0);
            }
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        CommunityHomeAdapter communityHomeAdapter = this.f35340a;
        if (communityHomeAdapter != null) {
            communityHomeAdapter.notifyDataSetChanged();
        }
        m37208g();
    }

    /* renamed from: g */
    private void m37208g() {
        getView().setFocusableInTouchMode(true);
        getView().requestFocus();
        getView().setOnKeyListener(new View.OnKeyListener() { // from class: com.one.cucumber.ui.video.UploadVideoFragment.7
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == 0 && i == 4 && C11665e.m33031a().getPlayPosition() >= 0 && UploadVideoFragment.this.f35340a != null && UploadVideoFragment.this.f35341b.size() > C11665e.m33031a().getPlayPosition() && UploadVideoFragment.this.f35340a.m41968a(UploadVideoFragment.this.f35341b.get(C11665e.m33031a().getPlayPosition()))) {
                    CommunityHomeAdapter.RecyclerItemViewHolder recyclerItemViewHolder = (CommunityHomeAdapter.RecyclerItemViewHolder) UploadVideoFragment.this.f35340a.f27890l.get(Integer.valueOf(C11665e.m33031a().getPlayPosition()));
                    C10624ag.m36660a("ZZZQQQQ", "getOnBackListener1");
                    if (!(recyclerItemViewHolder == null || recyclerItemViewHolder.f28085x == null || recyclerItemViewHolder.f28085x.getVideoPlayer() == null || recyclerItemViewHolder.f28085x.getVideoPlayer().getORientationUtils() == null || recyclerItemViewHolder.f28085x.getVideoPlayer().getORientationUtils().getIsLand() != 1)) {
                        C10624ag.m36660a("ZZZQQQQ", "getOnBackListener2");
                        recyclerItemViewHolder.f28085x.m35473b();
                        return true;
                    }
                }
                return false;
            }
        });
    }

    public void onEventMainThread(RefreshVideoList refreshVideoList) {
        CommunityHomeAdapter communityHomeAdapter;
        if (refreshVideoList != null && (communityHomeAdapter = this.f35340a) != null) {
            communityHomeAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.one.cucumber.p276a.AbstractC8623b
    /* renamed from: a */
    public void mo37239a() {
        RecyclerView recyclerView = this.f35355w;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
    }
}
