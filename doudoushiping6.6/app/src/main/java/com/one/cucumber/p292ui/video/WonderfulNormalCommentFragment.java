package com.one.cucumber.p292ui.video;

import android.annotation.SuppressLint;
import android.os.Bundle;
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
import com.one.cucumber.adapter.VideoCommentAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.CommentListBean;
import com.one.cucumber.entity.CommonCount;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.WonderfulSendCommentEvent;
import com.one.cucumber.entity.type.CommentChannel;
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
import de.greenrobot.event.EventBus;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.video.WonderfulNormalCommentFragment */
/* loaded from: classes4.dex */
public class WonderfulNormalCommentFragment extends BaseRecyclerViewFragment {

    /* renamed from: a */
    public static final int f35720a = 8;

    /* renamed from: c */
    public static final String f35721c = "movid";

    /* renamed from: d */
    public static final String f35722d = "wonderful_type";

    /* renamed from: e */
    public static final String f35723e = "wonderfulUploadInViteCode";

    /* renamed from: f */
    public static final int f35724f = 222;

    /* renamed from: g */
    public static final int f35725g = 228;

    /* renamed from: h */
    public static final int f35726h = 224;

    /* renamed from: i */
    public static final int f35727i = 226;

    /* renamed from: j */
    public static final int f35728j = 227;

    /* renamed from: k */
    public static final int f35729k = 226;

    /* renamed from: s */
    private static AbstractC10556h f35730s;

    /* renamed from: A */
    private boolean f35731A;

    /* renamed from: B */
    private int f35732B;

    /* renamed from: E */
    private int f35735E;

    /* renamed from: F */
    private long f35736F;

    /* renamed from: b */
    NestedScrollView f35737b;

    /* renamed from: l */
    private int f35738l;

    /* renamed from: m */
    private UserInfoBean f35739m;

    /* renamed from: n */
    private VideoCommentAdapter f35740n;

    /* renamed from: o */
    private CustomBottomListenerRecyclerView f35741o;

    /* renamed from: p */
    private RelativeLayout f35742p;

    /* renamed from: q */
    private int f35743q;

    /* renamed from: r */
    private String f35744r;

    /* renamed from: t */
    private VideoCommentInputDialogFragment f35745t;

    /* renamed from: u */
    private int f35746u;

    /* renamed from: v */
    private boolean f35747v;

    /* renamed from: w */
    private int f35748w = 0;

    /* renamed from: x */
    private List<CommentListBean> f35749x = new ArrayList();

    /* renamed from: y */
    private int f35750y = 1;

    /* renamed from: z */
    private int f35751z = 1;

    /* renamed from: C */
    private boolean f35733C = true;

    /* renamed from: D */
    private int f35734D = 20;

    /* renamed from: a */
    public static WonderfulNormalCommentFragment m36956a(String str, int i, int i2, AbstractC10556h hVar) {
        WonderfulNormalCommentFragment wonderfulNormalCommentFragment = new WonderfulNormalCommentFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("movid", i);
        bundle.putInt("wonderful_type", i2);
        bundle.putString(f35723e, str);
        wonderfulNormalCommentFragment.setArguments(bundle);
        f35730s = hVar;
        return wonderfulNormalCommentFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (getArguments() != null) {
            this.f35738l = arguments.getInt("movid");
            this.f35743q = arguments.getInt("wonderful_type");
            this.f35744r = arguments.getString(f35723e);
        }
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.f35736F = 0L;
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    @SuppressLint({"Range"})
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        m36963a();
        this.f35742p = (RelativeLayout) onCreateView.findViewById(C8607R.C8610id.rl_comment_empty_layout);
        if (this.refreshLayout != null) {
            this.refreshLayout.mo33345i(20.0f);
        }
        m36943d();
        m36940e();
        m36952b();
        return onCreateView;
    }

    /* renamed from: a */
    public void m36963a() {
        int b = (int) C10714r.m36109b();
        int i = (b * 9) / 16;
        new LinearLayout.LayoutParams(b, i);
        new RelativeLayout.LayoutParams(b, i);
        this.f35746u = i;
    }

    /* renamed from: b */
    public void m36952b() {
        m36947c();
        if (this.f35750y == 1) {
            m36962a(-1);
        }
    }

    /* renamed from: c */
    public void m36947c() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), "discuz/count");
        cucumberParams.addParameter("movId", Integer.valueOf(this.f35738l));
        cucumberParams.addParameter("channel", Integer.valueOf(this.f35743q));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 8, new TypeToken<ArrayList<CommonCount>>() { // from class: com.one.cucumber.ui.video.WonderfulNormalCommentFragment.1
        }.getType()));
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 224) {
            String str = baseModel.data;
            if (str != null) {
                m36944c(str);
            }
        } else if (i == 228) {
            hideWaitingDialog();
            this.f35749x = (ArrayList) baseModel.obj;
            m36953a(false);
            this.refreshLayout.mo33366c();
            this.refreshLayout.mo33363d();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 222) {
            if (this.f35747v) {
                this.f35742p.setVisibility(0);
            }
            this.refreshLayout.mo33363d();
            this.refreshLayout.mo33366c();
        } else if (i == 224) {
            this.f35740n.remove(this.f35748w);
            if (baseModel.msg != null || !"".equals(baseModel.msg)) {
                C10650ay.m36464b(baseModel.msg, 1);
            }
        } else if (i == 228) {
            this.refreshLayout.mo33363d();
            this.refreshLayout.mo33366c();
        }
        return false;
    }

    /* renamed from: d */
    private void m36943d() {
        if (this.f35745t == null) {
            this.f35745t = VideoCommentInputDialogFragment.m40025a(this.f35738l, "", true, 0, 0);
            this.f35745t.setTargetFragment(this, 224);
            this.f35745t.m40026a(2);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f35741o.setNestedScrollingEnabled(true);
    }

    /* renamed from: e */
    private void m36940e() {
        if (this.f35740n == null) {
            this.f35747v = true;
            this.f35741o.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
            this.f35740n = new VideoCommentAdapter(this.mContext, CommentChannel.COMMUNITY, C8607R.C8611layout.item_video_comment_index, getFragmentManager(), this.f35746u, this.f35741o, this.f35739m, null, null, null);
            this.f35741o.setAdapter(this.f35740n);
        }
        this.f35737b.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.one.cucumber.ui.video.WonderfulNormalCommentFragment.2
            @Override // android.support.p019v4.widget.NestedScrollView.OnScrollChangeListener
            public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                C10624ag.m36660a("WONDERFUL1", i2 + "");
                if (i2 == 0) {
                    WonderfulNormalCommentFragment.this.f35741o.setNestedScrollingEnabled(true);
                } else {
                    WonderfulNormalCommentFragment.this.f35741o.setNestedScrollingEnabled(false);
                }
                if (WonderfulNormalCommentFragment.this.f35741o.m35498a()) {
                    C10624ag.m36660a("WONDERFUL1", i2 + "底部");
                    WonderfulNormalCommentFragment.this.f35741o.setNestedScrollingEnabled(true);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m36953a(boolean z) {
        if (z) {
            if (this.f35747v) {
                this.f35740n.setNewData(this.f35749x);
                this.f35747v = false;
                if (this.f35749x == null) {
                    this.refreshLayout.mo33368b(false);
                    return;
                }
                return;
            }
            this.refreshLayout.mo33363d();
            List<CommentListBean> list = this.f35749x;
            if (list != null) {
                this.f35740n.addData((Collection) list);
            } else {
                this.refreshLayout.mo33368b(false);
            }
        } else if (this.f35747v) {
            this.f35740n.setNewData(this.f35749x);
            if (this.f35749x.size() != this.f35734D) {
                this.refreshLayout.mo33368b(false);
            }
            this.f35747v = false;
        } else {
            this.f35740n.addData((Collection) this.f35749x);
            this.refreshLayout.mo33363d();
            if (this.f35749x.size() != this.f35734D) {
                this.refreshLayout.mo33368b(false);
            }
        }
    }

    /* renamed from: b */
    private void m36948b(boolean z) {
        if (z) {
            int size = this.f35749x.size();
            if (size != 0) {
                m36962a(this.f35749x.get(size - 1).getId());
                return;
            }
            return;
        }
        this.f35735E++;
        m36951b(this.f35735E);
    }

    /* renamed from: a */
    private void m36962a(int i) {
        C8940b.m41306a(C8915i.f29134aC, CommentListBean.class).m41250a("movId", Integer.valueOf(this.f35738l)).m41250a("maxId", Integer.valueOf(i)).m41250a("channel", Integer.valueOf(this.f35743q)).m41253a(new RequestCallback<CommentListBean>() { // from class: com.one.cucumber.ui.video.WonderfulNormalCommentFragment.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CommentListBean> baseModel2, boolean z) {
                WonderfulNormalCommentFragment.this.hideWaitingDialog();
                WonderfulNormalCommentFragment.this.f35749x = baseModel2.dataList;
                String str = baseModel2.result;
                if (WonderfulNormalCommentFragment.this.f35747v) {
                    WonderfulNormalCommentFragment.this.m36941d(str);
                    if (WonderfulNormalCommentFragment.this.f35749x == null) {
                        WonderfulNormalCommentFragment.this.f35742p.setVisibility(0);
                    } else if (WonderfulNormalCommentFragment.this.f35749x != null && WonderfulNormalCommentFragment.this.f35749x.size() > 0) {
                        WonderfulNormalCommentFragment.this.f35742p.setVisibility(8);
                    }
                }
                WonderfulNormalCommentFragment.this.m36953a(true);
                WonderfulNormalCommentFragment.this.refreshLayout.mo33366c();
                WonderfulNormalCommentFragment.this.refreshLayout.mo33363d();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                if (WonderfulNormalCommentFragment.this.f35747v) {
                    WonderfulNormalCommentFragment.this.f35742p.setVisibility(0);
                }
                WonderfulNormalCommentFragment.this.refreshLayout.mo33363d();
                WonderfulNormalCommentFragment.this.refreshLayout.mo33366c();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                WonderfulNormalCommentFragment.this.hideWaitingDialog();
            }
        });
    }

    /* renamed from: b */
    private void m36951b(int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29135aD, 3);
        cucumberParams.addParameter("movId", Integer.valueOf(this.f35738l));
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter("channel", Integer.valueOf(this.f35743q));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 228, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.video.WonderfulNormalCommentFragment.4
        }.getType()));
    }

    /* renamed from: a */
    private void m36957a(String str) {
        this.f35740n.addData(this.f35748w, (int) m36955a(str, C10633an.m36595a().m36558l()));
        m36949b(str);
    }

    /* renamed from: b */
    private void m36949b(String str) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29137aF);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("movId", this.f35738l);
            jSONObject.put("msg", str);
            jSONObject.put("channel", this.f35743q);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 224, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.video.WonderfulNormalCommentFragment.5
        }.getType()));
    }

    /* renamed from: c */
    private void m36946c(int i) {
        C10650ay.m36464b(getString(C8607R.string.comment_input_sucess_message), 1);
        if (this.f35731A) {
            this.f35732B++;
        }
        CommentListBean commentListBean = this.f35740n.getData().get(this.f35748w);
        commentListBean.setStrTime(getString(C8607R.string.comment_content_message_state_two));
        commentListBean.setId(i);
        this.f35740n.getData().set(this.f35748w, commentListBean);
        this.f35740n.refreshNotifyItemChanged(this.f35748w);
    }

    /* renamed from: a */
    private CommentListBean m36955a(String str, UserInfoBean userInfoBean) {
        CommentListBean commentListBean = new CommentListBean();
        if (userInfoBean.getAliasName() != null) {
            commentListBean.setNickName(userInfoBean.getAliasName());
        } else if (userInfoBean.getName() != null) {
            commentListBean.setNickName(userInfoBean.getName());
        } else {
            commentListBean.setNickName(C10680c.m36297e(userInfoBean.getPhone()));
        }
        commentListBean.setSex(userInfoBean.getGender());
        commentListBean.setMsg(str);
        commentListBean.setStrUpCnt("0");
        commentListBean.setUpCnt(0);
        commentListBean.setStrTime(getString(C8607R.string.comment_content_message_state_one));
        commentListBean.setSecondId(0);
        commentListBean.setIcon(userInfoBean.getIcon());
        commentListBean.setIsExpired(userInfoBean.getIsExpired());
        commentListBean.setVipLogo(userInfoBean.getVipLogo());
        if (!TextUtils.isEmpty(userInfoBean.getMyInviteCode())) {
            commentListBean.setHasAuthor(userInfoBean.getMyInviteCode().equals(this.f35744r));
        }
        return commentListBean;
    }

    /* renamed from: c */
    private void m36944c(String str) {
        if (this.f35742p.getVisibility() == 0) {
            this.f35742p.setVisibility(8);
        }
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginObject();
                while (true) {
                    if (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("id")) {
                            m36946c(Integer.valueOf(jsonReader.nextString()).intValue());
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
    /* renamed from: d */
    public void m36941d(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("dataExt");
            this.f35732B = jSONObject.getInt("cnt");
            this.f35750y = jSONObject.getInt("switch_discuz_show");
            this.f35751z = jSONObject.getInt("switch_discuz_talk");
            if (f35730s != null) {
                f35730s.refreshAction(Integer.valueOf(this.f35732B));
            }
            if (this.f35732B < 1000) {
                this.f35731A = true;
            } else {
                this.f35731A = false;
            }
            m36938f();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: f */
    private void m36938f() {
        this.f35740n.m41678a(this.f35751z);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void initRefreshLayout() {
        super.initRefreshLayout();
        this.refreshLayout.mo33364c(true);
        this.refreshLayout.mo33368b(true);
        this.refreshLayout.mo33360d(false);
        this.refreshLayout.mo33335m(false);
        this.refreshLayout.mo33344i(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        m36948b(this.f35733C);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        m36936g();
    }

    /* renamed from: a */
    private void m36954a(String str, boolean z) {
        this.f35740n.addData(this.f35748w, (int) m36955a(str, C10633an.m36595a().m36558l()));
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    /* renamed from: g */
    private void m36936g() {
        this.f35747v = true;
        this.f35735E = 1;
        m36962a(-1);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_wonderful_shinfan_comment;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35741o = (CustomBottomListenerRecyclerView) findViewById(C8607R.C8610id.recyclerview_comment_index);
        this.f35737b = (NestedScrollView) findViewById(C8607R.C8610id.sl_comment);
    }

    public void onEventMainThread(WonderfulSendCommentEvent wonderfulSendCommentEvent) {
        if (wonderfulSendCommentEvent != null && !TextUtils.isEmpty(wonderfulSendCommentEvent.content)) {
            C10624ag.m36660a("WONDERFUL1", "精彩专区正常评论页面，刷新的评论,event.content=" + wonderfulSendCommentEvent.content);
            m36957a(wonderfulSendCommentEvent.content);
        }
    }
}
