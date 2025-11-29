package com.one.cucumber.p292ui.comment;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.design.C0318R;
import android.support.design.widget.BottomSheetBehavior;
import android.support.design.widget.BottomSheetDialog;
import android.support.design.widget.BottomSheetDialogFragment;
import android.support.design.widget.CoordinatorLayout;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.JsonReader;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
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
import com.one.cucumber.utils.C10712p;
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

/* renamed from: com.one.cucumber.ui.comment.VideoCommentDetailDialogDouyinFragment */
/* loaded from: classes4.dex */
public class VideoCommentDetailDialogDouyinFragment extends BottomSheetDialogFragment implements Handler.Callback, ResponseObserver {

    /* renamed from: C */
    private static int f31449C = 0;

    /* renamed from: D */
    private static AbstractC10556h f31450D = null;

    /* renamed from: E */
    private static AbstractC10556h f31451E = null;

    /* renamed from: F */
    private static AbstractC10556h f31452F = null;

    /* renamed from: I */
    private static VideoDetail f31453I = null;

    /* renamed from: K */
    private static boolean f31454K = false;

    /* renamed from: a */
    public static final int f31455a = 1;

    /* renamed from: b */
    public static final int f31456b = 2;

    /* renamed from: c */
    public static int f31457c = 0;

    /* renamed from: d */
    public static CommentListBean f31458d = null;

    /* renamed from: e */
    public static final int f31459e = 224;

    /* renamed from: f */
    public static final int f31460f = 225;

    /* renamed from: g */
    public static final int f31461g = 226;

    /* renamed from: h */
    public static final int f31462h = 227;

    /* renamed from: i */
    public static final int f31463i = 220;

    /* renamed from: v */
    private static int f31464v;

    /* renamed from: A */
    private ImageView f31465A;

    /* renamed from: B */
    private ImageView f31466B;

    /* renamed from: G */
    private boolean f31467G;

    /* renamed from: H */
    private boolean f31468H;

    /* renamed from: J */
    private LinearLayout f31469J;

    /* renamed from: L */
    private LinearLayout f31470L;

    /* renamed from: j */
    private VideoCommentInputDialogFragment f31471j;

    /* renamed from: k */
    private VideoCommentInputDialogDouyinFragment f31472k;

    /* renamed from: l */
    private RecyclerView f31473l;

    /* renamed from: m */
    private CommentDetailAdapter f31474m;

    /* renamed from: p */
    private View f31477p;

    /* renamed from: q */
    private AbstractC11536j f31478q;

    /* renamed from: r */
    private boolean f31479r;

    /* renamed from: s */
    private int f31480s;

    /* renamed from: t */
    private int f31481t;

    /* renamed from: w */
    private boolean f31483w;

    /* renamed from: x */
    private ImageView f31484x;

    /* renamed from: y */
    private RelativeLayout f31485y;

    /* renamed from: z */
    private ImageView f31486z;

    /* renamed from: n */
    private List<CommentListBean.ReplysBean> f31475n = new ArrayList();

    /* renamed from: o */
    private List<CommentListBean> f31476o = new ArrayList();

    /* renamed from: u */
    private int f31482u = 1;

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
    public static VideoCommentDetailDialogDouyinFragment m40106a(int i, CommentListBean commentListBean, int i2, int i3, VideoDetail videoDetail, AbstractC10556h hVar, AbstractC10556h hVar2, AbstractC10556h hVar3) {
        f31457c = i;
        f31458d = commentListBean;
        f31464v = i2;
        f31449C = i3;
        f31450D = hVar3;
        f31451E = hVar2;
        f31452F = hVar;
        f31453I = videoDetail;
        return new VideoCommentDetailDialogDouyinFragment();
    }

    /* renamed from: a */
    public static void m40097a(boolean z) {
        f31454K = z;
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        getDialog().getWindow().setDimAmount(0.0f);
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) getDialog()).getDelegate().findViewById(C0318R.C0321id.design_bottom_sheet);
        if (frameLayout != null) {
            ((CoordinatorLayout.C0393e) frameLayout.getLayoutParams()).height = (window.getWindowManager().getDefaultDisplay().getHeight() / 3) * 2;
            BottomSheetBehavior b = BottomSheetBehavior.m71539b(frameLayout);
            b.m71540b(3);
            b.m71538b(true);
        }
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, C8607R.style.BottomSheetDialog);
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
        getDialog().getWindow().addFlags(134217728);
        this.f31477p = layoutInflater.inflate(C8607R.C8611layout.layout_video_dialog_comment_details, (ViewGroup) null);
        m40086d();
        return this.f31477p;
    }

    /* renamed from: d */
    private void m40086d() {
        this.f31470L = (LinearLayout) this.f31477p.findViewById(C8607R.C8610id.ll_input);
        this.f31469J = (LinearLayout) this.f31477p.findViewById(C8607R.C8610id.ll_fun);
        this.f31485y = (RelativeLayout) this.f31477p.findViewById(C8607R.C8610id.rl_view_high);
        this.f31470L.setVisibility(0);
        ((RelativeLayout) this.f31477p.findViewById(C8607R.C8610id.rl_bottom_comment_layout)).setVisibility(8);
        this.f31479r = true;
        this.f31480s = f31458d.getMovId();
        this.f31481t = f31458d.getId();
        ImageButton imageButton = (ImageButton) this.f31477p.findViewById(C8607R.C8610id.image_dialog_detail_close);
        TextView textView = (TextView) this.f31477p.findViewById(C8607R.C8610id.tv_comment_input_hint);
        this.f31484x = (ImageView) this.f31477p.findViewById(C8607R.C8610id.img_user_header);
        this.f31473l = (RecyclerView) this.f31477p.findViewById(C8607R.C8610id.recyclerview_comment_detail);
        this.f31478q = (AbstractC11536j) this.f31477p.findViewById(C8607R.C8610id.refreshLayout);
        this.f31486z = (ImageView) this.f31477p.findViewById(C8607R.C8610id.img_share);
        this.f31465A = (ImageView) this.f31477p.findViewById(C8607R.C8610id.img_download);
        this.f31466B = (ImageView) this.f31477p.findViewById(C8607R.C8610id.img_favorite);
        if (f31454K) {
            this.f31469J.setVisibility(8);
        } else {
            this.f31469J.setVisibility(0);
        }
        if (f31464v == 0) {
            textView.setVisibility(8);
            this.f31484x.setVisibility(8);
        } else {
            textView.setVisibility(0);
            this.f31484x.setVisibility(0);
        }
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogDouyinFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoCommentDetailDialogDouyinFragment.this.dismiss();
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogDouyinFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("视频详情", C9025c.C9044an.C9045a.f29828a, C9025c.C9044an.C9045a.f29832e);
                if (!C10537c.m36867b(VideoCommentDetailDialogDouyinFragment.this.getContext())) {
                    return;
                }
                if (VideoCommentDetailDialogDouyinFragment.this.f31471j == null) {
                    VideoCommentDetailDialogDouyinFragment.this.f31471j = VideoCommentInputDialogFragment.m40025a(VideoCommentDetailDialogDouyinFragment.f31458d.getMovId(), VideoCommentDetailDialogDouyinFragment.this.getString(C8607R.string.comment_details_dialog_hint), false, 0, 0);
                    VideoCommentDetailDialogDouyinFragment.this.f31471j.setTargetFragment(VideoCommentDetailDialogDouyinFragment.this, 224);
                    VideoCommentDetailDialogDouyinFragment.this.f31471j.m40026a(1);
                    VideoCommentDetailDialogDouyinFragment.this.f31471j.show(VideoCommentDetailDialogDouyinFragment.this.getFragmentManager(), "comment");
                    return;
                }
                VideoCommentDetailDialogDouyinFragment.this.f31471j.m40026a(1);
                VideoCommentDetailDialogDouyinFragment.this.f31471j.show(VideoCommentDetailDialogDouyinFragment.this.getFragmentManager(), "comment");
            }
        });
        this.f31470L.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogDouyinFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("视频详情", C9025c.C9044an.C9045a.f29828a, C9025c.C9044an.C9045a.f29832e);
                if (!C10537c.m36867b(VideoCommentDetailDialogDouyinFragment.this.getContext())) {
                    return;
                }
                if (VideoCommentDetailDialogDouyinFragment.this.f31472k == null) {
                    VideoCommentDetailDialogDouyinFragment.this.f31472k = VideoCommentInputDialogDouyinFragment.m40046a(VideoCommentDetailDialogDouyinFragment.f31458d.getMovId(), VideoCommentDetailDialogDouyinFragment.this.getString(C8607R.string.comment_details_dialog_hint), false, 0, 0);
                    VideoCommentDetailDialogDouyinFragment.this.f31472k.setTargetFragment(VideoCommentDetailDialogDouyinFragment.this, 224);
                    VideoCommentDetailDialogDouyinFragment.this.f31472k.show(VideoCommentDetailDialogDouyinFragment.this.getFragmentManager(), "comment");
                    return;
                }
                VideoCommentDetailDialogDouyinFragment.this.f31472k.show(VideoCommentDetailDialogDouyinFragment.this.getFragmentManager(), "comment");
            }
        });
        this.f31486z = (ImageView) this.f31477p.findViewById(C8607R.C8610id.img_share);
        this.f31465A = (ImageView) this.f31477p.findViewById(C8607R.C8610id.img_download);
        this.f31466B = (ImageView) this.f31477p.findViewById(C8607R.C8610id.img_favorite);
        this.f31466B.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogDouyinFragment.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VideoCommentDetailDialogDouyinFragment.f31452F != null) {
                    VideoCommentDetailDialogDouyinFragment.f31452F.refreshAction(true);
                }
            }
        });
        this.f31465A.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogDouyinFragment.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VideoCommentDetailDialogDouyinFragment.f31451E != null) {
                    VideoCommentDetailDialogDouyinFragment.f31451E.refreshAction(true);
                }
            }
        });
        this.f31486z.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogDouyinFragment.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VideoCommentDetailDialogDouyinFragment.f31450D != null) {
                    VideoCommentDetailDialogDouyinFragment.f31450D.refreshAction(true);
                }
            }
        });
        m40104a(f31453I);
        m40084f();
        m40107a(1, this.f31481t, -1);
        this.f31478q.mo33335m(true);
        this.f31478q.mo33350g(true);
        this.f31478q.mo33344i(true);
        this.f31478q.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogDouyinFragment.8
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                VideoCommentDetailDialogDouyinFragment.this.m40083g();
            }
        });
        m40085e();
    }

    /* renamed from: e */
    private void m40085e() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null || l.getUserCls() == 1) {
            this.f31483w = false;
            return;
        }
        C8930b.m41342a(this.f31484x, l.getIcon());
        this.f31483w = true;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.f31483w) {
            m40085e();
        }
        VideoCommentInputDialogFragment videoCommentInputDialogFragment = this.f31471j;
        if (!(videoCommentInputDialogFragment == null || videoCommentInputDialogFragment.f31583c == null)) {
            VideoCommentInputDialogFragment videoCommentInputDialogFragment2 = this.f31471j;
            videoCommentInputDialogFragment2.m40014b(videoCommentInputDialogFragment2.f31583c);
        }
        if (this.f31474m.f27854a != null && this.f31474m.f27854a.f31583c != null) {
            this.f31474m.f27854a.m40014b(this.f31474m.f27854a.f31583c);
        }
    }

    /* renamed from: f */
    private void m40084f() {
        this.f31473l.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.f31474m = new CommentDetailAdapter(true, getContext(), C8607R.C8611layout.item_video_comment_detail, this, this.f31473l, f31464v, f31449C, getDialog());
        this.f31473l.setAdapter(this.f31474m);
    }

    /* renamed from: a */
    private void m40108a(int i) {
        if (this.f31479r) {
            CommentListBean.ReplysBean replysBean = new CommentListBean.ReplysBean();
            replysBean.setId(f31458d.getId());
            replysBean.setFirstId(f31458d.getFirstId());
            replysBean.setMovId(f31458d.getMovId());
            replysBean.setSecondId(f31458d.getSecondId());
            replysBean.setUserId(f31458d.getUserId());
            replysBean.setIcon(f31458d.getIcon());
            replysBean.setNickName(f31458d.getNickName());
            replysBean.setSex(f31458d.getSex());
            replysBean.setStrTime(f31458d.getStrTime());
            replysBean.setMsg(f31458d.getMsg());
            replysBean.setUpCnt(f31458d.getUpCnt());
            replysBean.setStrUpCnt(f31458d.getStrUpCnt());
            replysBean.setIAmUped(f31458d.getIAmUped());
            replysBean.setIsExpired(f31458d.getIsExpired());
            replysBean.setVipLogo(f31458d.getVipLogo());
            replysBean.setIsMcn(f31458d.getIsMcn());
            replysBean.setIsUper(f31458d.getIsUper());
            replysBean.setIsWanghong(f31458d.getIsWanghong());
            replysBean.setIsZhenren(f31458d.getIsZhenren());
            replysBean.setHasAuthor(f31458d.isHasAuthor());
            replysBean.setIsZhubo(f31458d.getIsZhubo());
            this.f31475n.add(replysBean);
        }
        if (this.f31476o.get(0).getReplys().size() != 0) {
            this.f31475n.addAll(this.f31476o.get(0).getReplys());
        }
        m40095b(i);
    }

    /* renamed from: b */
    private void m40095b(int i) {
        if (i == 1) {
            this.f31478q.mo33366c();
            this.f31474m.setNewData(this.f31475n);
        } else if (i != 2) {
        } else {
            if (this.f31476o.get(0).getReplys().size() != 0) {
                this.f31474m.addData((Collection) this.f31475n);
                this.f31478q.mo33363d();
                return;
            }
            this.f31478q.mo33363d();
            this.f31478q.mo33368b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m40083g() {
        if (this.f31475n.size() != 0) {
            this.f31479r = false;
            List<CommentListBean.ReplysBean> list = this.f31475n;
            int firstId = list.get(list.size() - 1).getFirstId();
            List<CommentListBean.ReplysBean> list2 = this.f31475n;
            m40107a(2, firstId, list2.get(list2.size() - 1).getId());
        }
    }

    /* renamed from: a */
    private void m40107a(int i, int i2, int i3) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29139aH, 3);
        cucumberParams.addParameter("id", Integer.valueOf(i2));
        cucumberParams.addParameter("maxId", Integer.valueOf(i3));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 225, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogDouyinFragment.9
        }.getType(), i));
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        String str;
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 225) {
            int i2 = message.arg1;
            this.f31476o.clear();
            this.f31476o = (ArrayList) baseModel.obj;
            List<CommentListBean> list = this.f31476o;
            if (list != null) {
                if (list.get(0).getReplys().size() == 0) {
                    this.f31478q.mo33368b(false);
                }
                m40108a(i2);
                return;
            }
            this.f31478q.mo33363d();
            this.f31478q.mo33368b(false);
        } else if (i == 226 && (str = baseModel.data) != null) {
            m40091b(str);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        if (i == 225 && i2 == -1 && intent != null && (extras = intent.getExtras()) != null) {
            m40098a(extras.getString("comment_text"), extras.getInt("secionid"), extras.getInt(C16398a.f51281O), C10633an.m36595a().m36558l());
        }
    }

    /* renamed from: a */
    private void m40099a(String str, int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29138aG);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("movId", this.f31480s);
            jSONObject.put("firstId", this.f31481t);
            jSONObject.put("secondId", i);
            jSONObject.put("msg", str);
            jSONObject.put("channel", CommentChannel.SHORT_VIDEO.getType());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 226, new TypeToken<ArrayList<CommentListBean>>() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogDouyinFragment.10
        }.getType()));
    }

    /* renamed from: a */
    private void m40098a(String str, int i, int i2, UserInfoBean userInfoBean) {
        if (this.f31482u <= this.f31474m.getData().size()) {
            this.f31474m.addData(this.f31482u, (int) m40090b(str, i, i2, userInfoBean));
            m40099a(str, i);
        }
    }

    /* renamed from: b */
    private CommentListBean.ReplysBean m40090b(String str, int i, int i2, UserInfoBean userInfoBean) {
        String str2;
        CommentListBean.ReplysBean replysBean = new CommentListBean.ReplysBean();
        if (i != 0) {
            replysBean.setSecondNickName(this.f31475n.get(i2).getNickName());
        }
        String str3 = "";
        if (!TextUtils.isEmpty(userInfoBean.getAliasName())) {
            if (userInfoBean.getAliasName().length() > 5) {
                str3 = userInfoBean.getAliasName().substring(5);
            }
            if (userInfoBean.getAliasName().length() == 1) {
                str2 = userInfoBean.getAliasName().substring(0, 1);
            } else {
                str2 = userInfoBean.getAliasName().substring(0, 2) + "***" + str3;
            }
            str3 = str2;
        } else if (!TextUtils.isEmpty(userInfoBean.getPhone())) {
            str3 = userInfoBean.getPhone().substring(0, 3) + "****";
            if (userInfoBean.getPhone().length() > 7) {
                str3 = str3 + userInfoBean.getPhone().substring(7);
            }
        } else if (!TextUtils.isEmpty(userInfoBean.getName())) {
            if (userInfoBean.getName().length() > 3) {
                str3 = userInfoBean.getName().substring(0, 3) + "***";
            } else {
                str3 = userInfoBean.getName();
            }
        }
        replysBean.setNickName(str3);
        replysBean.setSex(userInfoBean.getGender());
        replysBean.setIcon(userInfoBean.getIcon());
        replysBean.setMovId(f31458d.getMovId());
        replysBean.setMsg(str);
        replysBean.setStrUpCnt("0");
        replysBean.setUpCnt(0);
        replysBean.setStrTime(getString(C8607R.string.comment_content_message_state_one));
        replysBean.setSecondId(i);
        return replysBean;
    }

    /* renamed from: b */
    private void m40091b(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginObject();
                while (true) {
                    if (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("id")) {
                            m40088c(Integer.valueOf(jsonReader.nextString()).intValue());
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
    private void m40088c(int i) {
        C10650ay.m36464b(getString(C8607R.string.comment_input_sucess_message), 1);
        CommentListBean.ReplysBean replysBean = this.f31474m.getData().get(this.f31482u);
        replysBean.setStrTime(getString(C8607R.string.comment_content_message_state_two));
        replysBean.setId(i);
        this.f31474m.getData().set(this.f31482u, replysBean);
        this.f31474m.refreshNotifyItemChanged(this.f31482u);
    }

    /* renamed from: a */
    public void m40105a(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        view.startAnimation(translateAnimation);
    }

    /* renamed from: b */
    private void m40094b(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.one.cucumber.ui.comment.VideoCommentDetailDialogDouyinFragment.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                VideoCommentDetailDialogDouyinFragment.this.dismiss();
            }
        });
        view.startAnimation(translateAnimation);
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.arg1 == 1) {
            this.f31478q.mo33366c();
            return false;
        } else if (message.arg1 == 2) {
            this.f31478q.mo33363d();
            return false;
        } else if (message.what == 226) {
            this.f31474m.remove(this.f31482u);
            if (baseModel.msg == null && "".equals(baseModel.msg)) {
                return false;
            }
            C10650ay.m36464b(baseModel.msg, 1);
            return false;
        } else if (message.what != 225) {
            return false;
        } else {
            this.f31478q.mo33366c();
            this.f31478q.mo33363d();
            return false;
        }
    }

    /* renamed from: a */
    public void m40100a(String str) {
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
            this.f31466B.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
        } else if (c == 1) {
            this.f31465A.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
        }
    }

    /* renamed from: a */
    public void m40104a(VideoDetail videoDetail) {
        if (videoDetail == null) {
            this.f31469J.setVisibility(8);
            return;
        }
        if (videoDetail.isHasFavor()) {
            this.f31466B.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            this.f31467G = true;
        } else {
            this.f31467G = false;
            this.f31466B.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
        }
        if (C10712p.m36126a(videoDetail.getId())) {
            this.f31465A.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
            this.f31468H = true;
            return;
        }
        this.f31468H = false;
        this.f31465A.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_normal);
    }

    /* renamed from: b */
    public void m40093b(VideoDetail videoDetail) {
        f31453I = videoDetail;
    }
}
