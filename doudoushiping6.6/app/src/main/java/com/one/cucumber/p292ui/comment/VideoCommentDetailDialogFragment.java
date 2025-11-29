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
import android.widget.LinearLayout;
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
import com.one.cucumber.entity.VideoDetail;
import com.one.cucumber.entity.event.ChangeZanStateEvent;
import com.one.cucumber.entity.event.ShowDismissDialogEvent;
import com.one.cucumber.entity.type.CommentChannel;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10712p;
import com.one.cucumber.utils.C10714r;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.umeng.socialize.net.dplus.C16398a;
import de.greenrobot.event.EventBus;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment */
/* loaded from: classes4.dex */
public class VideoCommentDetailDialogFragment extends DialogFragment implements Handler.Callback, ResponseObserver {

    /* renamed from: C */
    private static int f31497C = 0;

    /* renamed from: D */
    private static AbstractC10556h f31498D = null;

    /* renamed from: E */
    private static AbstractC10556h f31499E = null;

    /* renamed from: F */
    private static AbstractC10556h f31500F = null;

    /* renamed from: I */
    private static VideoDetail f31501I = null;

    /* renamed from: K */
    private static boolean f31502K = false;

    /* renamed from: a */
    public static final int f31503a = 1;

    /* renamed from: b */
    public static final int f31504b = 2;

    /* renamed from: c */
    public static int f31505c = 0;

    /* renamed from: d */
    public static CommentListBean f31506d = null;

    /* renamed from: e */
    public static final int f31507e = 224;

    /* renamed from: f */
    public static final int f31508f = 225;

    /* renamed from: g */
    public static final int f31509g = 226;

    /* renamed from: h */
    public static final int f31510h = 227;

    /* renamed from: i */
    public static final int f31511i = 220;

    /* renamed from: v */
    private static int f31512v;

    /* renamed from: A */
    private ImageView f31513A;

    /* renamed from: B */
    private ImageView f31514B;

    /* renamed from: G */
    private boolean f31515G;

    /* renamed from: H */
    private boolean f31516H;

    /* renamed from: J */
    private LinearLayout f31517J;

    /* renamed from: L */
    private LinearLayout f31518L;

    /* renamed from: M */
    private CommentChannel f31519M;

    /* renamed from: j */
    private VideoCommentInputDialogFragment f31520j;

    /* renamed from: k */
    private VideoCommentInputDialogDouyinFragment f31521k;

    /* renamed from: l */
    private RecyclerView f31522l;

    /* renamed from: m */
    private CommentDetailAdapter f31523m;

    /* renamed from: p */
    private View f31526p;

    /* renamed from: q */
    private AbstractC11536j f31527q;

    /* renamed from: r */
    private boolean f31528r;

    /* renamed from: s */
    private int f31529s;

    /* renamed from: t */
    private int f31530t;

    /* renamed from: w */
    private boolean f31532w;

    /* renamed from: x */
    private ImageView f31533x;

    /* renamed from: y */
    private RelativeLayout f31534y;

    /* renamed from: z */
    private ImageView f31535z;

    /* renamed from: n */
    private List<CommentListBean.ReplysBean> f31524n = new ArrayList();

    /* renamed from: o */
    private List<CommentListBean> f31525o = new ArrayList();

    /* renamed from: u */
    private int f31531u = 1;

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
    public static VideoCommentDetailDialogFragment m40079a(int i, CommentListBean commentListBean, int i2, int i3, VideoDetail videoDetail, AbstractC10556h hVar, AbstractC10556h hVar2, AbstractC10556h hVar3) {
        f31505c = i;
        f31506d = commentListBean;
        f31512v = i2;
        f31497C = i3;
        f31498D = hVar3;
        f31499E = hVar2;
        f31500F = hVar;
        f31501I = videoDetail;
        return new VideoCommentDetailDialogFragment();
    }

    /* renamed from: a */
    public void m40076a(CommentChannel commentChannel) {
        this.f31519M = commentChannel;
    }

    /* renamed from: a */
    public static void m40066a(boolean z) {
        f31502K = z;
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.width = -1;
        attributes.height = (C10714r.m36111a(getContext()) - f31505c) - C10714r.m36102c((Context) getActivity());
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
        this.f31526p = layoutInflater.inflate(C8607R.C8611layout.layout_video_dialog_comment_details, (ViewGroup) null);
        m40055d();
        m40078a(this.f31526p);
        return this.f31526p;
    }

    /* renamed from: d */
    private void m40055d() {
        this.f31518L = (LinearLayout) this.f31526p.findViewById(C8607R.C8610id.ll_input);
        this.f31517J = (LinearLayout) this.f31526p.findViewById(C8607R.C8610id.ll_fun);
        this.f31534y = (RelativeLayout) this.f31526p.findViewById(C8607R.C8610id.rl_view_high);
        RelativeLayout relativeLayout = (RelativeLayout) this.f31526p.findViewById(C8607R.C8610id.rl_bottom_comment_layout);
        this.f31528r = true;
        this.f31529s = f31506d.getMovId();
        this.f31530t = f31506d.getId();
        ImageButton imageButton = (ImageButton) this.f31526p.findViewById(C8607R.C8610id.image_dialog_detail_close);
        TextView textView = (TextView) this.f31526p.findViewById(C8607R.C8610id.tv_comment_input_hint);
        this.f31533x = (ImageView) this.f31526p.findViewById(C8607R.C8610id.img_user_header);
        this.f31522l = (RecyclerView) this.f31526p.findViewById(C8607R.C8610id.recyclerview_comment_detail);
        this.f31527q = (AbstractC11536j) this.f31526p.findViewById(C8607R.C8610id.refreshLayout);
        this.f31535z = (ImageView) this.f31526p.findViewById(C8607R.C8610id.img_share);
        this.f31513A = (ImageView) this.f31526p.findViewById(C8607R.C8610id.img_download);
        this.f31514B = (ImageView) this.f31526p.findViewById(C8607R.C8610id.img_favorite);
        if (f31502K) {
            this.f31517J.setVisibility(8);
        } else {
            this.f31517J.setVisibility(0);
        }
        if (f31512v == 0) {
            textView.setVisibility(8);
            this.f31533x.setVisibility(8);
        } else {
            textView.setVisibility(0);
            this.f31533x.setVisibility(0);
        }
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoCommentDetailDialogFragment videoCommentDetailDialogFragment = VideoCommentDetailDialogFragment.this;
                videoCommentDetailDialogFragment.m40063b(videoCommentDetailDialogFragment.f31526p);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("视频详情", C9025c.C9044an.C9045a.f29828a, C9025c.C9044an.C9045a.f29832e);
                if (C10537c.m36867b(VideoCommentDetailDialogFragment.this.getContext())) {
                    new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            VideoCommentDetailDialogFragment.this.getDialog().hide();
                        }
                    }, 700L);
                    if (VideoCommentDetailDialogFragment.this.f31520j == null) {
                        VideoCommentDetailDialogFragment.this.f31520j = VideoCommentInputDialogFragment.m40025a(VideoCommentDetailDialogFragment.f31506d.getMovId(), VideoCommentDetailDialogFragment.this.getString(C8607R.string.comment_details_dialog_hint), false, 0, 0);
                        VideoCommentDetailDialogFragment.this.f31520j.setTargetFragment(VideoCommentDetailDialogFragment.this, 224);
                        VideoCommentDetailDialogFragment.this.f31520j.show(VideoCommentDetailDialogFragment.this.getFragmentManager(), "comment");
                        return;
                    }
                    VideoCommentDetailDialogFragment.this.f31520j.show(VideoCommentDetailDialogFragment.this.getFragmentManager(), "comment");
                }
            }
        });
        this.f31518L.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("视频详情", C9025c.C9044an.C9045a.f29828a, C9025c.C9044an.C9045a.f29832e);
                if (C10537c.m36867b(VideoCommentDetailDialogFragment.this.getContext())) {
                    new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            VideoCommentDetailDialogFragment.this.getDialog().hide();
                        }
                    }, 700L);
                    if (VideoCommentDetailDialogFragment.this.f31521k == null) {
                        VideoCommentDetailDialogFragment.this.f31521k = VideoCommentInputDialogDouyinFragment.m40046a(VideoCommentDetailDialogFragment.f31506d.getMovId(), VideoCommentDetailDialogFragment.this.getString(C8607R.string.comment_details_dialog_hint), false, 0, 0);
                        VideoCommentDetailDialogFragment.this.f31521k.setTargetFragment(VideoCommentDetailDialogFragment.this, 224);
                        VideoCommentDetailDialogFragment.this.f31521k.show(VideoCommentDetailDialogFragment.this.getFragmentManager(), "comment");
                        return;
                    }
                    VideoCommentDetailDialogFragment.this.f31521k.show(VideoCommentDetailDialogFragment.this.getFragmentManager(), "comment");
                }
            }
        });
        this.f31535z = (ImageView) this.f31526p.findViewById(C8607R.C8610id.img_share);
        this.f31513A = (ImageView) this.f31526p.findViewById(C8607R.C8610id.img_download);
        this.f31514B = (ImageView) this.f31526p.findViewById(C8607R.C8610id.img_favorite);
        this.f31514B.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VideoCommentDetailDialogFragment.f31500F != null) {
                    VideoCommentDetailDialogFragment.f31500F.refreshAction(true);
                }
            }
        });
        this.f31513A.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VideoCommentDetailDialogFragment.f31499E != null) {
                    VideoCommentDetailDialogFragment.f31499E.refreshAction(true);
                }
            }
        });
        this.f31535z.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VideoCommentDetailDialogFragment.f31498D != null) {
                    VideoCommentDetailDialogFragment.f31498D.refreshAction(true);
                }
            }
        });
        m40077a(f31501I);
        m40051f();
        m40080a(1, this.f31530t, -1);
        this.f31527q.mo33335m(true);
        this.f31527q.mo33350g(true);
        this.f31527q.mo33344i(true);
        this.f31527q.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment.11
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(@AbstractC0208af AbstractC11536j jVar) {
                VideoCommentDetailDialogFragment.this.f31528r = true;
                VideoCommentDetailDialogFragment.this.f31524n.clear();
                VideoCommentDetailDialogFragment videoCommentDetailDialogFragment = VideoCommentDetailDialogFragment.this;
                videoCommentDetailDialogFragment.m40080a(1, videoCommentDetailDialogFragment.f31530t, -1);
            }
        });
        this.f31527q.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment.12
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                VideoCommentDetailDialogFragment.this.m40049g();
            }
        });
        m40053e();
    }

    /* renamed from: e */
    private void m40053e() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null || l.getUserCls() == 1) {
            this.f31532w = false;
            return;
        }
        C8930b.m41342a(this.f31533x, l.getIcon());
        this.f31532w = true;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.f31532w) {
            m40053e();
        }
        VideoCommentInputDialogFragment videoCommentInputDialogFragment = this.f31520j;
        if (!(videoCommentInputDialogFragment == null || videoCommentInputDialogFragment.f31583c == null)) {
            VideoCommentInputDialogFragment videoCommentInputDialogFragment2 = this.f31520j;
            videoCommentInputDialogFragment2.m40014b(videoCommentInputDialogFragment2.f31583c);
        }
        if (this.f31523m.f27854a != null && this.f31523m.f27854a.f31583c != null) {
            this.f31523m.f27854a.m40014b(this.f31523m.f27854a.f31583c);
        }
    }

    /* renamed from: f */
    private void m40051f() {
        this.f31522l.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.f31523m = new CommentDetailAdapter(getContext(), C8607R.C8611layout.item_video_comment_detail, this, this.f31522l, f31512v, f31497C, getDialog());
        this.f31522l.setAdapter(this.f31523m);
    }

    /* renamed from: a */
    private void m40081a(int i) {
        if (this.f31528r) {
            this.f31528r = false;
            CommentListBean.ReplysBean replysBean = new CommentListBean.ReplysBean();
            replysBean.setId(f31506d.getId());
            replysBean.setFirstId(f31506d.getFirstId());
            replysBean.setMovId(f31506d.getMovId());
            replysBean.setSecondId(f31506d.getSecondId());
            replysBean.setUserId(f31506d.getUserId());
            replysBean.setIcon(f31506d.getIcon());
            replysBean.setNickName(f31506d.getNickName());
            replysBean.setSex(f31506d.getSex());
            replysBean.setStrTime(f31506d.getStrTime());
            replysBean.setMsg(f31506d.getMsg());
            replysBean.setUpCnt(f31506d.getUpCnt());
            replysBean.setStrUpCnt(f31506d.getStrUpCnt());
            replysBean.setIAmUped(f31506d.getIAmUped());
            replysBean.setIsExpired(f31506d.getIsExpired());
            replysBean.setVipLogo(f31506d.getVipLogo());
            replysBean.setIsMcn(f31506d.getIsMcn());
            replysBean.setIsUper(f31506d.getIsUper());
            replysBean.setIsWanghong(f31506d.getIsWanghong());
            replysBean.setIsZhenren(f31506d.getIsZhenren());
            replysBean.setHasAuthor(f31506d.isHasAuthor());
            replysBean.setIsZhubo(f31506d.getIsZhubo());
            replysBean.setIsOfficial(f31506d.getIsOfficial());
            this.f31524n.add(replysBean);
        }
        if (this.f31525o.get(0).getReplys().size() != 0) {
            this.f31524n.addAll(this.f31525o.get(0).getReplys());
        }
        m40064b(i);
    }

    /* renamed from: b */
    private void m40064b(int i) {
        this.f31523m.setNewData(this.f31524n);
        if (i == 1) {
            this.f31527q.mo33366c();
        } else if (i == 2) {
            this.f31527q.mo33363d();
            if (this.f31525o.get(0).getReplys().size() == 0) {
                this.f31527q.mo33368b(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m40049g() {
        if (this.f31524n.size() != 0) {
            this.f31528r = false;
            List<CommentListBean.ReplysBean> list = this.f31524n;
            int firstId = list.get(list.size() - 1).getFirstId();
            List<CommentListBean.ReplysBean> list2 = this.f31524n;
            m40080a(2, firstId, list2.get(list2.size() - 1).getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m40080a(int i, int i2, int i3) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29139aH, 3);
        cucumberParams.addParameter("id", Integer.valueOf(i2));
        cucumberParams.addParameter("maxId", Integer.valueOf(i3));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 225, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment.13
        }.getType(), i));
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        String str;
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 225) {
            int i2 = message.arg1;
            this.f31525o.clear();
            this.f31525o = (ArrayList) baseModel.obj;
            List<CommentListBean> list = this.f31525o;
            if (list != null) {
                if (list.get(0).getReplys().size() == 0) {
                    this.f31527q.mo33368b(false);
                }
                m40081a(i2);
                return;
            }
            this.f31527q.mo33363d();
            this.f31527q.mo33368b(false);
        } else if (i == 226 && (str = baseModel.data) != null) {
            m40060b(str);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment.2
            @Override // java.lang.Runnable
            public void run() {
                VideoCommentDetailDialogFragment.this.getDialog().show();
            }
        }, 400L);
        if (i == 225 && i2 == -1 && intent != null && (extras = intent.getExtras()) != null) {
            m40068a(extras.getString("comment_text"), extras.getInt("secionid"), extras.getInt(C16398a.f51281O), C10633an.m36595a().m36558l());
        }
    }

    /* renamed from: a */
    private void m40067a(String str, int i, CommentChannel commentChannel) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29138aG);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("movId", this.f31529s);
            jSONObject.put("firstId", this.f31530t);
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
        cucumberParams.post(new CucumberCallback(this, 226, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment.3
        }.getType()));
    }

    /* renamed from: a */
    private void m40068a(String str, int i, int i2, UserInfoBean userInfoBean) {
        if (this.f31531u <= this.f31523m.getData().size()) {
            this.f31523m.addData(this.f31531u, (int) m40059b(str, i, i2, userInfoBean));
            m40067a(str, i, this.f31519M);
        }
    }

    /* renamed from: b */
    private CommentListBean.ReplysBean m40059b(String str, int i, int i2, UserInfoBean userInfoBean) {
        CommentListBean.ReplysBean replysBean = new CommentListBean.ReplysBean();
        if (i != 0) {
            replysBean.setSecondNickName(this.f31524n.get(i2).getNickName());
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
        replysBean.setMovId(f31506d.getMovId());
        replysBean.setMsg(str);
        replysBean.setStrUpCnt("0");
        replysBean.setUpCnt(0);
        replysBean.setStrTime(getString(C8607R.string.comment_content_message_state_one));
        replysBean.setSecondId(i);
        replysBean.setVipLogo(userInfoBean.getVipLogo());
        return replysBean;
    }

    /* renamed from: b */
    private void m40060b(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginObject();
                while (true) {
                    if (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("id")) {
                            m40057c(Integer.valueOf(jsonReader.nextString()).intValue());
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
    private void m40057c(int i) {
        C10650ay.m36464b(getString(C8607R.string.comment_input_sucess_message), 1);
        CommentListBean.ReplysBean replysBean = this.f31523m.getData().get(this.f31531u);
        replysBean.setStrTime(getString(C8607R.string.comment_content_message_state_two));
        replysBean.setId(i);
        this.f31523m.getData().set(this.f31531u, replysBean);
        this.f31523m.refreshNotifyItemChanged(this.f31531u);
    }

    public void onEventMainThread(ShowDismissDialogEvent showDismissDialogEvent) {
        if (showDismissDialogEvent.isShowDialog) {
            new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment.4
                @Override // java.lang.Runnable
                public void run() {
                    VideoCommentDetailDialogFragment.this.getDialog().show();
                }
            }, 400L);
        }
    }

    /* renamed from: a */
    public void m40078a(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        view.startAnimation(translateAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m40063b(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogFragment.5
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                VideoCommentDetailDialogFragment.this.dismiss();
            }
        });
        view.startAnimation(translateAnimation);
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.arg1 == 1) {
            this.f31527q.mo33366c();
            return false;
        } else if (message.arg1 == 2) {
            this.f31527q.mo33363d();
            return false;
        } else if (message.what == 226) {
            this.f31523m.remove(this.f31531u);
            if (baseModel.msg == null && "".equals(baseModel.msg)) {
                return false;
            }
            C10650ay.m36464b(baseModel.msg, 1);
            return false;
        } else if (message.what != 225) {
            return false;
        } else {
            this.f31527q.mo33366c();
            this.f31527q.mo33363d();
            return false;
        }
    }

    /* renamed from: a */
    public void m40069a(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != -2084521848) {
            if (hashCode == 1833417116 && str.equals("FAVORITE")) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals("DOWNLOAD")) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            this.f31514B.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
        } else if (c == 1) {
            this.f31513A.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
        }
    }

    /* renamed from: a */
    public void m40077a(VideoDetail videoDetail) {
        if (videoDetail == null) {
            this.f31517J.setVisibility(8);
            return;
        }
        if (videoDetail.isHasFavor()) {
            this.f31514B.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            this.f31515G = true;
        } else {
            this.f31515G = false;
            this.f31514B.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
        }
        if (C10712p.m36126a(videoDetail.getId())) {
            this.f31513A.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
            this.f31516H = true;
            return;
        }
        this.f31516H = false;
        this.f31513A.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_normal);
    }

    /* renamed from: b */
    public void m40062b(VideoDetail videoDetail) {
        f31501I = videoDetail;
    }
}
