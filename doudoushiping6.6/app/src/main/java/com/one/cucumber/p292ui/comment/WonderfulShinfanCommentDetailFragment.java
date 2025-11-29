package com.one.cucumber.p292ui.comment;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.DialogFragment;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.util.JsonReader;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.CommentDetailAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.CommentListBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.ChangeZanStateEvent;
import com.one.cucumber.entity.event.ShowDismissDialogEvent;
import com.one.cucumber.entity.type.CommentChannel;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10714r;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.umeng.socialize.net.dplus.C16398a;
import de.greenrobot.event.EventBus;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.comment.WonderfulShinfanCommentDetailFragment */
/* loaded from: classes4.dex */
public class WonderfulShinfanCommentDetailFragment extends DialogFragment implements Handler.Callback, ResponseObserver {

    /* renamed from: a */
    public static final int f31605a = 1;

    /* renamed from: b */
    public static final int f31606b = 2;

    /* renamed from: c */
    public static int f31607c = 0;

    /* renamed from: d */
    public static CommentListBean f31608d = null;

    /* renamed from: e */
    public static final int f31609e = 224;

    /* renamed from: f */
    public static final int f31610f = 225;

    /* renamed from: g */
    public static final int f31611g = 226;

    /* renamed from: h */
    public static final int f31612h = 227;

    /* renamed from: i */
    public static final int f31613i = 220;

    /* renamed from: u */
    private static int f31614u;

    /* renamed from: y */
    private static int f31615y;

    /* renamed from: j */
    private VideoCommentInputDialogFragment f31616j;

    /* renamed from: k */
    private RecyclerView f31617k;

    /* renamed from: l */
    private CommentDetailAdapter f31618l;

    /* renamed from: o */
    private View f31621o;

    /* renamed from: p */
    private AbstractC11536j f31622p;

    /* renamed from: q */
    private boolean f31623q;

    /* renamed from: r */
    private int f31624r;

    /* renamed from: s */
    private int f31625s;

    /* renamed from: v */
    private boolean f31627v;

    /* renamed from: w */
    private ImageView f31628w;

    /* renamed from: x */
    private RelativeLayout f31629x;

    /* renamed from: m */
    private List<CommentListBean.ReplysBean> f31619m = new ArrayList();

    /* renamed from: n */
    private List<CommentListBean> f31620n = new ArrayList();

    /* renamed from: t */
    private int f31626t = 1;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleRequestCancel(Message message) {
        return false;
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleTokenTimeOut(Message message) {
        return false;
    }

    public void onEventMainThread(ChangeZanStateEvent changeZanStateEvent) {
    }

    /* renamed from: a */
    public static WonderfulShinfanCommentDetailFragment m40001a(int i, CommentListBean commentListBean, int i2, int i3) {
        f31607c = i;
        f31608d = commentListBean;
        f31614u = i2;
        f31615y = i3;
        return new WonderfulShinfanCommentDetailFragment();
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.width = -1;
        attributes.height = (C10714r.m36111a(getContext()) - f31607c) - C10714r.m36102c((Context) getActivity());
        window.setAttributes(attributes);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getDialog().setCanceledOnTouchOutside(false);
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, C8607R.style.MyDialog);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, @AbstractC0209ag Bundle bundle) {
        getDialog().requestWindowFeature(1);
        this.f31621o = layoutInflater.inflate(C8607R.C8611layout.layout_video_dialog_comment_details, (ViewGroup) null);
        m40004a();
        m40000a(this.f31621o);
        return this.f31621o;
    }

    /* renamed from: a */
    private void m40004a() {
        this.f31629x = (RelativeLayout) this.f31621o.findViewById(C8607R.C8610id.rl_view_high);
        this.f31623q = true;
        this.f31624r = f31608d.getMovId();
        this.f31625s = f31608d.getId();
        ImageButton imageButton = (ImageButton) this.f31621o.findViewById(C8607R.C8610id.image_dialog_detail_close);
        TextView textView = (TextView) this.f31621o.findViewById(C8607R.C8610id.tv_comment_input_hint);
        this.f31628w = (ImageView) this.f31621o.findViewById(C8607R.C8610id.img_user_header);
        this.f31617k = (RecyclerView) this.f31621o.findViewById(C8607R.C8610id.recyclerview_comment_detail);
        this.f31622p = (AbstractC11536j) this.f31621o.findViewById(C8607R.C8610id.refreshLayout);
        RelativeLayout relativeLayout = (RelativeLayout) this.f31621o.findViewById(C8607R.C8610id.rl_bottom_comment_layout);
        if (f31614u == 0) {
            textView.setVisibility(8);
            this.f31628w.setVisibility(8);
        } else {
            textView.setVisibility(0);
            this.f31628w.setVisibility(0);
        }
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.WonderfulShinfanCommentDetailFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WonderfulShinfanCommentDetailFragment wonderfulShinfanCommentDetailFragment = WonderfulShinfanCommentDetailFragment.this;
                wonderfulShinfanCommentDetailFragment.m39991b(wonderfulShinfanCommentDetailFragment.f31621o);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.WonderfulShinfanCommentDetailFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("视频详情", C9025c.C9044an.C9045a.f29828a, C9025c.C9044an.C9045a.f29832e);
                if (C10537c.m36867b(WonderfulShinfanCommentDetailFragment.this.getContext())) {
                    new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.comment.WonderfulShinfanCommentDetailFragment.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            WonderfulShinfanCommentDetailFragment.this.getDialog().hide();
                        }
                    }, 700L);
                    if (WonderfulShinfanCommentDetailFragment.this.f31616j == null) {
                        WonderfulShinfanCommentDetailFragment.this.f31616j = VideoCommentInputDialogFragment.m40025a(WonderfulShinfanCommentDetailFragment.f31608d.getMovId(), WonderfulShinfanCommentDetailFragment.this.getString(C8607R.string.comment_details_dialog_hint), false, 0, 0);
                        WonderfulShinfanCommentDetailFragment.this.f31616j.setTargetFragment(WonderfulShinfanCommentDetailFragment.this, 224);
                        WonderfulShinfanCommentDetailFragment.this.f31616j.m40026a(2);
                        WonderfulShinfanCommentDetailFragment.this.f31616j.show(WonderfulShinfanCommentDetailFragment.this.getFragmentManager(), "comment");
                        return;
                    }
                    WonderfulShinfanCommentDetailFragment.this.f31616j.m40026a(2);
                    WonderfulShinfanCommentDetailFragment.this.f31616j.show(WonderfulShinfanCommentDetailFragment.this.getFragmentManager(), "comment");
                }
            }
        });
        m39988c();
        m40002a(1, this.f31625s, -1);
        this.f31622p.mo33335m(true);
        this.f31622p.mo33350g(true);
        this.f31622p.mo33344i(true);
        this.f31622p.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.comment.WonderfulShinfanCommentDetailFragment.3
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                WonderfulShinfanCommentDetailFragment.this.m39985d();
            }
        });
        m39993b();
    }

    /* renamed from: b */
    private void m39993b() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null || l.getUserCls() == 1) {
            this.f31627v = false;
            return;
        }
        C8930b.m41342a(this.f31628w, l.getIcon());
        this.f31627v = true;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.f31627v) {
            m39993b();
        }
        VideoCommentInputDialogFragment videoCommentInputDialogFragment = this.f31616j;
        if (!(videoCommentInputDialogFragment == null || videoCommentInputDialogFragment.f31583c == null)) {
            VideoCommentInputDialogFragment videoCommentInputDialogFragment2 = this.f31616j;
            videoCommentInputDialogFragment2.m40014b(videoCommentInputDialogFragment2.f31583c);
        }
        if (this.f31618l.f27854a != null && this.f31618l.f27854a.f31583c != null) {
            this.f31618l.f27854a.m40014b(this.f31618l.f27854a.f31583c);
        }
    }

    /* renamed from: c */
    private void m39988c() {
        this.f31617k.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.f31618l = new CommentDetailAdapter(getContext(), C8607R.C8611layout.item_video_comment_detail, this, this.f31617k, f31614u, f31615y, getDialog());
        this.f31617k.setAdapter(this.f31618l);
    }

    /* renamed from: a */
    private void m40003a(int i) {
        if (this.f31623q) {
            CommentListBean.ReplysBean replysBean = new CommentListBean.ReplysBean();
            replysBean.setId(f31608d.getId());
            replysBean.setFirstId(f31608d.getFirstId());
            replysBean.setMovId(f31608d.getMovId());
            replysBean.setSecondId(f31608d.getSecondId());
            replysBean.setUserId(f31608d.getUserId());
            replysBean.setIcon(f31608d.getIcon());
            replysBean.setNickName(f31608d.getNickName());
            replysBean.setSex(f31608d.getSex());
            replysBean.setStrTime(f31608d.getStrTime());
            replysBean.setMsg(f31608d.getMsg());
            replysBean.setUpCnt(f31608d.getUpCnt());
            replysBean.setStrUpCnt(f31608d.getStrUpCnt());
            replysBean.setIAmUped(f31608d.getIAmUped());
            replysBean.setIsExpired(f31608d.getIsExpired());
            this.f31619m.add(replysBean);
        }
        if (this.f31620n.get(0).getReplys().size() != 0) {
            this.f31619m.addAll(this.f31620n.get(0).getReplys());
        }
        m39992b(i);
    }

    /* renamed from: b */
    private void m39992b(int i) {
        if (i == 1) {
            this.f31622p.mo33366c();
            this.f31618l.setNewData(this.f31619m);
        } else if (i != 2) {
        } else {
            if (this.f31620n.get(0).getReplys().size() != 0) {
                this.f31618l.addData((Collection) this.f31619m);
                this.f31622p.mo33363d();
                return;
            }
            this.f31622p.mo33363d();
            this.f31622p.mo33368b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m39985d() {
        if (this.f31619m.size() != 0) {
            this.f31623q = false;
            List<CommentListBean.ReplysBean> list = this.f31619m;
            int firstId = list.get(list.size() - 1).getFirstId();
            List<CommentListBean.ReplysBean> list2 = this.f31619m;
            m40002a(2, firstId, list2.get(list2.size() - 1).getId());
        }
    }

    /* renamed from: a */
    private void m40002a(int i, int i2, int i3) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29139aH, 3);
        cucumberParams.addParameter("id", Integer.valueOf(i2));
        cucumberParams.addParameter("maxId", Integer.valueOf(i3));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 225, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.comment.WonderfulShinfanCommentDetailFragment.4
        }.getType(), i));
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        String str;
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 225) {
            int i2 = message.arg1;
            this.f31620n.clear();
            this.f31620n = (ArrayList) baseModel.obj;
            List<CommentListBean> list = this.f31620n;
            if (list != null) {
                if (list.get(0).getReplys().size() == 0) {
                    this.f31622p.mo33368b(false);
                }
                m40003a(i2);
                return;
            }
            this.f31622p.mo33363d();
            this.f31622p.mo33368b(false);
        } else if (i == 226 && (str = baseModel.data) != null) {
            m39996a(str);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.comment.WonderfulShinfanCommentDetailFragment.5
            @Override // java.lang.Runnable
            public void run() {
                WonderfulShinfanCommentDetailFragment.this.getDialog().show();
            }
        }, 400L);
        if (i == 225 && i2 == -1 && intent != null && (extras = intent.getExtras()) != null) {
            m39994a(extras.getString("comment_text"), extras.getInt("secionid"), extras.getInt(C16398a.f51281O), C10633an.m36595a().m36558l());
        }
    }

    /* renamed from: a */
    private void m39995a(String str, int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29138aG);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("movId", this.f31624r);
            jSONObject.put("firstId", this.f31625s);
            jSONObject.put("secondId", i);
            jSONObject.put("msg", str);
            jSONObject.put("channel", CommentChannel.COMMUNITY.getType());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 226, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.comment.WonderfulShinfanCommentDetailFragment.6
        }.getType()));
    }

    /* renamed from: a */
    private void m39994a(String str, int i, int i2, UserInfoBean userInfoBean) {
        if (this.f31626t <= this.f31618l.getData().size()) {
            this.f31618l.addData(this.f31626t, (int) m39989b(str, i, i2, userInfoBean));
            m39995a(str, i);
        }
    }

    /* renamed from: b */
    private CommentListBean.ReplysBean m39989b(String str, int i, int i2, UserInfoBean userInfoBean) {
        CommentListBean.ReplysBean replysBean = new CommentListBean.ReplysBean();
        if (i != 0) {
            replysBean.setSecondNickName(this.f31619m.get(i2).getNickName());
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
        replysBean.setMovId(f31608d.getMovId());
        replysBean.setMsg(str);
        replysBean.setStrUpCnt("0");
        replysBean.setUpCnt(0);
        replysBean.setStrTime(getString(C8607R.string.comment_content_message_state_one));
        replysBean.setSecondId(i);
        return replysBean;
    }

    /* renamed from: a */
    private void m39996a(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginObject();
                while (true) {
                    if (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("id")) {
                            m39987c(Integer.valueOf(jsonReader.nextString()).intValue());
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
    private void m39987c(int i) {
        C10650ay.m36464b(getString(C8607R.string.comment_input_sucess_message), 1);
        CommentListBean.ReplysBean replysBean = this.f31618l.getData().get(this.f31626t);
        replysBean.setStrTime(getString(C8607R.string.comment_content_message_state_two));
        replysBean.setId(i);
        this.f31618l.getData().set(this.f31626t, replysBean);
        this.f31618l.refreshNotifyItemChanged(this.f31626t);
    }

    public void onEventMainThread(ShowDismissDialogEvent showDismissDialogEvent) {
        if (showDismissDialogEvent.isShowDialog) {
            new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.comment.WonderfulShinfanCommentDetailFragment.7
                @Override // java.lang.Runnable
                public void run() {
                    WonderfulShinfanCommentDetailFragment.this.getDialog().show();
                }
            }, 400L);
        }
    }

    /* renamed from: a */
    public void m40000a(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        view.startAnimation(translateAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m39991b(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.one.cucumber.ui.comment.WonderfulShinfanCommentDetailFragment.8
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                WonderfulShinfanCommentDetailFragment.this.dismiss();
            }
        });
        view.startAnimation(translateAnimation);
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.arg1 == 1) {
            this.f31622p.mo33366c();
            return false;
        } else if (message.arg1 == 2) {
            this.f31622p.mo33363d();
            return false;
        } else if (message.what == 226) {
            this.f31618l.remove(this.f31626t);
            if (baseModel.msg == null && "".equals(baseModel.msg)) {
                return false;
            }
            C10650ay.m36464b(baseModel.msg, 1);
            return false;
        } else if (message.what != 225) {
            return false;
        } else {
            this.f31622p.mo33366c();
            this.f31622p.mo33363d();
            return false;
        }
    }
}
