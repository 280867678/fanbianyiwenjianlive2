package com.one.cucumber.p292ui.usernotification;

import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.util.JsonReader;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.UserMessageCommentDetailAdapter;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.CommentListBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.type.CommentChannel;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.comment.CommentInputDialogFragment;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.usernotification.UserMessageCommentFragment */
/* loaded from: classes4.dex */
public class UserMessageCommentFragment extends BaseFragment {

    /* renamed from: a */
    public static final String f34304a = "channel_type";

    /* renamed from: b */
    public static final int f34305b = 1;

    /* renamed from: c */
    public static final int f34306c = 2;

    /* renamed from: d */
    public static final int f34307d = 225;

    /* renamed from: e */
    public static final int f34308e = 226;

    /* renamed from: f */
    public static CommentListBean f34309f;

    /* renamed from: g */
    private AbstractC11536j f34310g;

    /* renamed from: h */
    private RecyclerView f34311h;

    /* renamed from: i */
    private LinearLayout f34312i;

    /* renamed from: j */
    private ImageView f34313j;

    /* renamed from: k */
    private TextView f34314k;

    /* renamed from: l */
    private UserMessageCommentDetailAdapter f34315l;

    /* renamed from: m */
    private int f34316m = 1;

    /* renamed from: n */
    private List<CommentListBean.ReplysBean> f34317n = new ArrayList();

    /* renamed from: o */
    private List<CommentListBean> f34318o = new ArrayList();

    /* renamed from: p */
    private boolean f34319p;

    /* renamed from: q */
    private int f34320q;

    /* renamed from: r */
    private int f34321r;

    /* renamed from: s */
    private boolean f34322s;

    /* renamed from: t */
    private int f34323t;

    /* renamed from: u */
    private CommentChannel f34324u;

    /* renamed from: a */
    public static UserMessageCommentFragment m37868a() {
        return new UserMessageCommentFragment();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f34321r = arguments.getInt("firstid");
        this.f34320q = arguments.getInt("movId");
        this.f34323t = arguments.getInt("switchtalk");
        this.f34324u = CommentChannel.from(arguments.getInt("channel_type"));
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f34319p = true;
        if (this.f34323t == 0) {
            this.f34312i.setVisibility(8);
        } else {
            this.f34312i.setVisibility(0);
        }
        m37856d();
        this.f34310g.mo33349h();
        m37866a(1, this.f34321r, -1);
        m37860b();
        return onCreateView;
    }

    /* renamed from: b */
    private void m37860b() {
        this.f34310g.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.usernotification.UserMessageCommentFragment.1
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                UserMessageCommentFragment.this.m37855e();
            }
        });
        this.f34314k.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.usernotification.UserMessageCommentFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C10537c.m36867b(UserMessageCommentFragment.this.getContext())) {
                    CommentInputDialogFragment a = CommentInputDialogFragment.m40125a(UserMessageCommentFragment.f34309f.getMovId(), UserMessageCommentFragment.this.getString(C8607R.string.comment_details_dialog_hint), false, 0, 0);
                    a.setTargetFragment(UserMessageCommentFragment.this, 225);
                    a.show(UserMessageCommentFragment.this.getFragmentManager(), "comment");
                }
            }
        });
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.f34322s) {
            m37858c();
        }
    }

    /* renamed from: c */
    private void m37858c() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null || l.getUserCls() == 1) {
            this.f34322s = false;
            return;
        }
        C8930b.m41342a(this.f34313j, l.getIcon());
        this.f34322s = true;
    }

    /* renamed from: d */
    private void m37856d() {
        this.f34311h.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.f34315l = new UserMessageCommentDetailAdapter(getContext(), C8607R.C8611layout.item_user_message_comment_detail, this, this.f34311h, this.f34323t);
        this.f34311h.setAdapter(this.f34315l);
    }

    /* renamed from: a */
    private void m37867a(int i) {
        if (this.f34319p) {
            f34309f = this.f34318o.get(0);
            CommentListBean.ReplysBean replysBean = new CommentListBean.ReplysBean();
            replysBean.setId(f34309f.getId());
            replysBean.setFirstId(f34309f.getFirstId());
            replysBean.setMovId(f34309f.getMovId());
            replysBean.setSecondId(f34309f.getSecondId());
            replysBean.setUserId(f34309f.getUserId());
            replysBean.setIcon(f34309f.getIcon());
            replysBean.setNickName(f34309f.getNickName());
            replysBean.setSex(f34309f.getSex());
            replysBean.setStrTime(f34309f.getStrTime());
            replysBean.setMsg(f34309f.getMsg());
            replysBean.setUpCnt(f34309f.getUpCnt());
            replysBean.setStrUpCnt(f34309f.getStrUpCnt());
            replysBean.setIAmUped(f34309f.getIAmUped());
            replysBean.setIsMcn(f34309f.getIsMcn());
            replysBean.setIsUper(f34309f.getIsUper());
            replysBean.setIsWanghong(f34309f.getIsWanghong());
            replysBean.setIsZhenren(f34309f.getIsZhenren());
            replysBean.setHasAuthor(f34309f.isHasAuthor());
            replysBean.setIsZhubo(f34309f.getIsZhubo());
            this.f34317n.add(replysBean);
        }
        if (this.f34318o.get(0).getReplys().size() != 0) {
            this.f34317n.addAll(this.f34318o.get(0).getReplys());
        }
        m37859b(i);
    }

    /* renamed from: b */
    private void m37859b(int i) {
        if (i == 1) {
            this.f34310g.mo33366c();
            this.f34315l.m41690a(this.f34318o.get(0).getThumbnail(), this.f34318o.get(0).getMovName());
            this.f34315l.setNewData(this.f34317n);
        } else if (i != 2) {
        } else {
            if (this.f34318o.get(0).getReplys().size() != 0) {
                this.f34315l.addData((Collection) this.f34317n);
                this.f34310g.mo33363d();
                return;
            }
            this.f34310g.mo33363d();
            this.f34310g.mo33368b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m37855e() {
        if (this.f34317n.size() != 0) {
            this.f34319p = false;
            List<CommentListBean.ReplysBean> list = this.f34317n;
            int firstId = list.get(list.size() - 1).getFirstId();
            List<CommentListBean.ReplysBean> list2 = this.f34317n;
            m37866a(2, firstId, list2.get(list2.size() - 1).getId());
        }
    }

    /* renamed from: a */
    private void m37866a(int i, int i2, int i3) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29139aH, 3);
        cucumberParams.addParameter("id", Integer.valueOf(i2));
        cucumberParams.addParameter("maxId", Integer.valueOf(i3));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 225, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.usernotification.UserMessageCommentFragment.3
        }.getType(), i));
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        String str;
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 225) {
            int i2 = message.arg1;
            this.f34318o.clear();
            this.f34318o = (ArrayList) baseModel.obj;
            List<CommentListBean> list = this.f34318o;
            if (list != null) {
                if (list.get(0).getReplys().size() == 0) {
                    this.f34310g.mo33368b(false);
                }
                m37867a(i2);
                return;
            }
            this.f34310g.mo33363d();
            this.f34310g.mo33368b(false);
        } else if (i == 226 && (str = baseModel.data) != null) {
            m37864a(str);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.arg1 == 1) {
            this.f34310g.mo33366c();
            return false;
        } else if (message.arg1 == 2) {
            this.f34310g.mo33363d();
            return false;
        } else if (message.what == 226) {
            this.f34315l.remove(this.f34316m);
            if (baseModel.msg == null && "".equals(baseModel.msg)) {
                return false;
            }
            C10650ay.m36464b(baseModel.msg, 1);
            return false;
        } else if (message.what != 225) {
            return false;
        } else {
            this.f34310g.mo33366c();
            this.f34310g.mo33363d();
            return false;
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        if (i == 225 && i2 == -1 && intent != null && (extras = intent.getExtras()) != null) {
            m37861a(extras.getString("comment_text"), extras.getInt("secionid"), extras.getInt(C16398a.f51281O), C10633an.m36595a().m36558l(), this.f34321r, this.f34320q, this.f34324u);
        }
    }

    /* renamed from: a */
    private void m37863a(String str, int i, int i2, int i3, CommentChannel commentChannel) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29138aG);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("movId", i2);
            jSONObject.put("firstId", i3);
            jSONObject.put("secondId", i);
            jSONObject.put("msg", str);
            if (commentChannel != null) {
                jSONObject.put("channel", commentChannel.getType());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 226, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.usernotification.UserMessageCommentFragment.4
        }.getType()));
    }

    /* renamed from: a */
    private void m37861a(String str, int i, int i2, UserInfoBean userInfoBean, int i3, int i4, CommentChannel commentChannel) {
        this.f34315l.addData(this.f34316m, (int) m37862a(str, i, i2, userInfoBean));
        m37863a(str, i, i4, i3, commentChannel);
    }

    /* renamed from: a */
    private CommentListBean.ReplysBean m37862a(String str, int i, int i2, UserInfoBean userInfoBean) {
        CommentListBean.ReplysBean replysBean = new CommentListBean.ReplysBean();
        if (i != 0) {
            replysBean.setSecondNickName(this.f34317n.get(i2).getNickName());
        }
        if (userInfoBean.getAliasName() != null) {
            replysBean.setNickName(userInfoBean.getAliasName());
        } else if (userInfoBean.getName() != null) {
            replysBean.setNickName(userInfoBean.getName());
        } else {
            replysBean.setNickName(C10680c.m36297e(userInfoBean.getPhone()));
        }
        replysBean.setSex(userInfoBean.getGender());
        replysBean.setIcon(userInfoBean.getIcon());
        replysBean.setMovId(f34309f.getMovId());
        replysBean.setMsg(str);
        replysBean.setStrUpCnt("0");
        replysBean.setUpCnt(0);
        replysBean.setStrTime(getString(C8607R.string.comment_content_message_state_one));
        replysBean.setSecondId(i);
        replysBean.setVipLogo(userInfoBean.getVipLogo());
        replysBean.setIsMcn(f34309f.getIsMcn());
        replysBean.setIsUper(f34309f.getIsUper());
        replysBean.setIsWanghong(f34309f.getIsWanghong());
        replysBean.setIsZhenren(f34309f.getIsZhenren());
        replysBean.setHasAuthor(f34309f.isHasAuthor());
        replysBean.setIsZhubo(f34309f.getIsZhubo());
        return replysBean;
    }

    /* renamed from: a */
    private void m37864a(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginObject();
                while (true) {
                    if (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("id")) {
                            m37857c(Integer.valueOf(jsonReader.nextString()).intValue());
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

    /* renamed from: c */
    private void m37857c(int i) {
        C10650ay.m36464b(getString(C8607R.string.comment_input_sucess_message), 1);
        CommentListBean.ReplysBean replysBean = this.f34315l.getData().get(this.f34316m);
        replysBean.setStrTime(getString(C8607R.string.comment_content_message_state_two));
        replysBean.setId(i);
        this.f34315l.getData().set(this.f34316m, replysBean);
        this.f34315l.refreshNotifyItemChanged(this.f34316m);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_user_message_comment;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34310g = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f34311h = (RecyclerView) findViewById(C8607R.C8610id.recyclerview_user_message_comment);
        this.f34312i = (LinearLayout) findViewById(C8607R.C8610id.message_comment_details_input_switch);
        this.f34313j = (ImageView) findViewById(C8607R.C8610id.image_user_message_detail_user);
        this.f34314k = (TextView) findViewById(C8607R.C8610id.text_user_message_detail_input);
    }
}
