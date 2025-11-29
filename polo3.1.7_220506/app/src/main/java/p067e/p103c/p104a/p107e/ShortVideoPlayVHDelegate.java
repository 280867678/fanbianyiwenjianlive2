package p067e.p103c.p104a.p107e;

import android.app.Dialog;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import com.blmvl.blvl.activity.BuyMemberActivity;
import com.blmvl.blvl.activity.HomePageActivity;
import com.blmvl.blvl.activity.LongVideoPlayActivity;
import com.blmvl.blvl.activity.TagVideoActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.dialog.VideoCommentDialog;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.comod.baselib.view.flow.AutoFlowLayout;
import com.like.LikeButton;
import com.makeramen.roundedimageview.RoundedImageView;
import java.util.List;
import p067e.p103c.p104a.p108f.ComplaintOptionsDialog;
import p067e.p103c.p104a.p108f.UnlockFullVersionDialog;
import p067e.p103c.p104a.p108f.VideoShareDialog;
import p067e.p103c.p104a.p110h.CommonCallback;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p136e.p142d.FlowAdapter;
import p067e.p265o.OnLikeListener;
import p067e.p273q.p276c.XPopup;
import org1.greenrobot.p524a.EventBus;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.v1 */
/* loaded from: classes.dex */
public class ShortVideoPlayVHDelegate extends VHDelegateImpl<VideoBean> implements View.OnClickListener, OnLikeListener {

    /* renamed from: g */
    public RoundedImageView f12640g;

    /* renamed from: h */
    public ImageView f12641h;

    /* renamed from: i */
    public LikeButton f12642i;

    /* renamed from: j */
    public TextView f12643j;

    /* renamed from: k */
    public TextView f12644k;

    /* renamed from: l */
    public LinearLayout f12645l;

    /* renamed from: m */
    public LinearLayout f12646m;

    /* renamed from: n */
    public AutoFlowLayout f12647n;

    /* renamed from: o */
    public TextView f12648o;

    /* renamed from: p */
    public TextView f12649p;

    /* renamed from: q */
    public LinearLayout f12650q;

    /* renamed from: r */
    public TextView f12651r;

    /* renamed from: s */
    public ImageView f12652s;

    /* renamed from: t */
    public TextView f12653t;

    /* renamed from: u */
    public ImageView f12654u;

    /* compiled from: ShortVideoPlayVHDelegate.java */
    /* renamed from: e.c.a.e.v1$a */
    /* loaded from: classes.dex */
    public class C4109a extends FlowAdapter<String> {

        /* renamed from: b */
        public final /* synthetic */ List f12655b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4109a(List list, List list2) {
            super(list);
            this.f12655b = list2;
        }

        @Override // p067e.p130f.p131a.p136e.p142d.FlowAdapter
        /* renamed from: a */
        public View mo9017a(int i) {
            try {
                if (!TextUtils.isEmpty(((String) this.f12655b.get(i)).trim())) {
                    View inflate = LayoutInflater.from(ShortVideoPlayVHDelegate.this.m9232b()).inflate(R.layout.item_index_tag_bg, (ViewGroup) null, false);
                    TextView textView = (TextView) inflate.findViewById(R.id.text_tag);
                    if (!TextUtils.isEmpty(((String) this.f12655b.get(i)).trim())) {
                        textView.setText(String.format("#%s", ((String) this.f12655b.get(i)).trim()));
                    }
                    return inflate;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }
    }

    /* compiled from: ShortVideoPlayVHDelegate.java */
    /* renamed from: e.c.a.e.v1$b */
    /* loaded from: classes.dex */
    public class C4110b implements DialogUtil.AbstractC4243c {
        public C4110b() {
        }

        @Override // p067e.p103c.p104a.p113k.DialogUtil.AbstractC4243c
        /* renamed from: a */
        public void mo9438a() {
        }

        @Override // p067e.p103c.p104a.p113k.DialogUtil.AbstractC4244d
        /* renamed from: a */
        public void mo9437a(Dialog dialog, String str) {
            try {
                BuyMemberActivity.m21257a(ShortVideoPlayVHDelegate.this.m9232b());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p113k.DialogUtil.AbstractC4242b
        /* renamed from: b */
        public void mo9439b() {
        }
    }

    /* compiled from: ShortVideoPlayVHDelegate.java */
    /* renamed from: e.c.a.e.v1$c */
    /* loaded from: classes.dex */
    public class C4111c extends CommonCallback<Integer> {
        public C4111c() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9799a(Integer num) {
            try {
                int intValue = num.intValue();
                ShortVideoPlayVHDelegate.this.m9230c().getUser().setIs_attention(intValue);
                ShortVideoPlayVHDelegate.this.f12641h.setVisibility(intValue == 1 ? 8 : 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: ShortVideoPlayVHDelegate.java */
    /* renamed from: e.c.a.e.v1$d */
    /* loaded from: classes.dex */
    public class C4112d extends HttpCallback {
        public C4112d() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            ShortVideoPlayVHDelegate.this.m9230c().setIs_like(1);
            ShortVideoPlayVHDelegate.this.m9230c().setLike(ShortVideoPlayVHDelegate.this.m9230c().getLike() + 1);
            ShortVideoPlayVHDelegate.this.f12643j.setText(NumberUtil.m9066a(String.valueOf(ShortVideoPlayVHDelegate.this.m9230c().getLike()), 2));
            EventBus.m309d().m320a(new ChangeVideoEvent(ShortVideoPlayVHDelegate.this.m9230c().getId(), ShortVideoPlayVHDelegate.this.m9230c()));
        }
    }

    /* compiled from: ShortVideoPlayVHDelegate.java */
    /* renamed from: e.c.a.e.v1$e */
    /* loaded from: classes.dex */
    public class C4113e extends HttpCallback {
        public C4113e() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            ShortVideoPlayVHDelegate.this.m9230c().setIs_like(0);
            if (ShortVideoPlayVHDelegate.this.m9230c().getLike() > 0) {
                ShortVideoPlayVHDelegate.this.m9230c().setLike(ShortVideoPlayVHDelegate.this.m9230c().getLike() - 1);
            }
            ShortVideoPlayVHDelegate.this.f12643j.setText(NumberUtil.m9066a(String.valueOf(ShortVideoPlayVHDelegate.this.m9230c().getLike()), 2));
            EventBus.m309d().m320a(new ChangeVideoEvent(ShortVideoPlayVHDelegate.this.m9230c().getId(), ShortVideoPlayVHDelegate.this.m9230c()));
        }
    }

    public ShortVideoPlayVHDelegate(int i) {
    }

    /* renamed from: a */
    public final void m10003a(VideoBean videoBean) {
    }

    /* renamed from: d */
    public final void m9994d(VideoBean videoBean) {
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_short_video;
    }

    /* renamed from: e */
    public final void m9992e(VideoBean videoBean) {
        try {
            this.f12647n.m20028a();
            if (videoBean.getTags_list() != null && !videoBean.getTags_list().isEmpty()) {
                final List<String> subList = videoBean.getTags_list().subList(0, Math.min(videoBean.getTags_list().size(), 4));
                this.f12647n.setAdapter(new C4109a(subList, subList));
                this.f12647n.setOnItemClickListener(new AutoFlowLayout.AbstractC0912c() { // from class: e.c.a.e.i
                    @Override // com.comod.baselib.view.flow.AutoFlowLayout.AbstractC0912c
                    /* renamed from: a */
                    public final void mo9803a(int i, View view) {
                        ShortVideoPlayVHDelegate.this.m9999a(subList, i, view);
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: f */
    public final void m9991f(VideoBean videoBean) {
        if (videoBean.getUser() != null) {
            if (!TextUtils.isEmpty(videoBean.getUser().getAvatar_url())) {
                ImgLoader.m9426b(m9232b(), CustomWordUtil.m9462a(videoBean.getUser().getAvatar_url()), this.f12640g);
            }
            int i = 0;
            if (!TextUtils.isEmpty(videoBean.getUser().getNickname())) {
                this.f12648o.setText(String.format("@%s", videoBean.getUser().getNickname()));
            }
            if (videoBean.getUser().getUid() == AppUser.getInstance().getUser().getUid()) {
                this.f12641h.setVisibility(8);
                return;
            }
            ImageView imageView = this.f12641h;
            if (videoBean.getUser().getIs_attention() == 1) {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    /* renamed from: g */
    public final void m9990g() {
        try {
            HttpUtil.m9783a(m9230c().getUser().getUid(), new C4111c());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: h */
    public final void m9989h() {
        try {
            VideoCommentDialog videoCommentDialog = new VideoCommentDialog(m9232b(), m9230c());
            XPopup.C4735a aVar = new XPopup.C4735a(m9232b());
            aVar.m4894a((Boolean) false);
            aVar.m4896a(videoCommentDialog);
            videoCommentDialog.m18624o();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: i */
    public final void m9988i() {
        try {
            DialogUtil.m9457a(m9232b(), new VideoShareDialog(m9232b(), m9230c().getTitle(), m9230c().getCover_thumb_url()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(2:49|2)|(5:7|(1:9)(2:10|(1:12)(5:13|(2:46|37)(2:17|(3:54|19|(1:21)(2:22|(2:24|(1:26)(1:27))(2:28|(1:30)(1:31))))(2:34|(1:36)))|43|44|56))|48|53|45)|51|40|48|53|45|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0105, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0106, code lost:
        r3.printStackTrace();
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00c6 -> B:48:0x010e). Please submit an issue!!! */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        int id;
        try {
            id = view.getId();
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }
        if (!(id == R.id.image_msg || id == R.id.tv_comment)) {
            if (id == R.id.image_share) {
                m9988i();
            } else if (id == R.id.image_following) {
                m9990g();
            } else {
                if (id == R.id.img_avatar || id == R.id.text_name) {
                    try {
                        HomePageActivity.m21102a(m9232b(), m9230c().getUser().getUid());
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } else if (id == R.id.linear_all_video) {
                    try {
                        UserBean user = AppUser.getInstance().getUser();
                        if (m9230c().getUser().getUid() == user.getUid()) {
                            LongVideoPlayActivity.m21058a(m9232b(), m9230c());
                        } else if (m9230c().getCoins() > 0) {
                            if (m9230c().getIs_pay() == 1) {
                                LongVideoPlayActivity.m21058a(m9232b(), m9230c());
                            } else {
                                DialogUtil.m9458a(m9232b());
                                DialogUtil.m9457a(m9232b(), new UnlockFullVersionDialog(m9232b(), m9230c()));
                            }
                        } else if (user.getIs_vip() == 1) {
                            LongVideoPlayActivity.m21058a(m9232b(), m9230c());
                        } else {
                            m10000a(CustomWordUtil.m9463a((int) R.string.become_member_to_watch_long_video_hint));
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                } else if (id == R.id.img_more) {
                    DialogUtil.m9457a(m9232b(), new ComplaintOptionsDialog(m9232b(), m9230c()));
                }
                e.printStackTrace();
                return;
            }
        }
        m9989h();
    }

    /* renamed from: b */
    public final void m9998b(VideoBean videoBean) {
        try {
            if (videoBean.getCoins() > 0) {
                this.f12650q.setVisibility(0);
                this.f12650q.setBackgroundResource(R.mipmap.bg_unlock_all_video);
                this.f12652s.setImageResource(R.mipmap.ic_all_sign_diamond);
                UserBean user = AppUser.getInstance().getUser();
                if (!(videoBean.getIs_pay() == 1 || m9230c().getUser().getUid() == user.getUid())) {
                    this.f12653t.setText(R.string.unlock_full_version);
                    this.f12653t.setTextColor(m9232b().getResources().getColor(R.color.color_722b08));
                    this.f12649p.setTextColor(m9232b().getResources().getColor(R.color.color_722b08));
                }
                this.f12653t.setText(R.string.watch_full_version);
                this.f12653t.setTextColor(m9232b().getResources().getColor(R.color.color_722b08));
                this.f12649p.setTextColor(m9232b().getResources().getColor(R.color.color_722b08));
            } else if (videoBean.isHasLongVideo()) {
                this.f12650q.setVisibility(0);
                this.f12650q.setBackgroundResource(R.drawable.shape_play_all_bg);
                this.f12652s.setImageResource(R.mipmap.icon_video_play_detail_white);
                this.f12653t.setText(R.string.watch_full_version);
                this.f12653t.setTextColor(m9232b().getResources().getColor(R.color.white));
                this.f12649p.setTextColor(m9232b().getResources().getColor(R.color.white));
            } else {
                this.f12650q.setVisibility(8);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public final void m9996c(VideoBean videoBean) {
        try {
            LikeButton likeButton = this.f12642i;
            boolean z = true;
            if (videoBean.getIs_like() != 1) {
                z = false;
            }
            likeButton.setLiked(Boolean.valueOf(z));
            if (videoBean.getLike() >= 0) {
                this.f12643j.setText(NumberUtil.m9067a(videoBean.getLike(), 2));
            }
            if (videoBean.getComment() >= 0) {
                this.f12644k.setText(NumberUtil.m9067a(videoBean.getComment(), 2));
            }
            if (!TextUtils.isEmpty(videoBean.getDuration_str())) {
                this.f12649p.setText(CustomWordUtil.m9462a(videoBean.getDuration_str()));
            } else {
                this.f12649p.setText("");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        try {
            FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.container);
            this.f12640g = (RoundedImageView) view.findViewById(R.id.img_avatar);
            this.f12640g.setOnClickListener(this);
            this.f12641h = (ImageView) view.findViewById(R.id.image_following);
            this.f12641h.setOnClickListener(this);
            this.f12642i = (LikeButton) view.findViewById(R.id.likeBtn);
            this.f12643j = (TextView) view.findViewById(R.id.text_like_num);
            this.f12644k = (TextView) view.findViewById(R.id.text_comment_num);
            this.f12645l = (LinearLayout) view.findViewById(R.id.image_msg);
            this.f12645l.setOnClickListener(this);
            this.f12646m = (LinearLayout) view.findViewById(R.id.image_share);
            this.f12646m.setOnClickListener(this);
            this.f12647n = (AutoFlowLayout) view.findViewById(R.id.layout_tags);
            this.f12648o = (TextView) view.findViewById(R.id.text_name);
            this.f12648o.setOnClickListener(this);
            TextView textView = (TextView) view.findViewById(R.id.text_video_desc);
            this.f12651r = (TextView) view.findViewById(R.id.tv_comment);
            this.f12651r.setOnClickListener(this);
            ViewFlipper viewFlipper = (ViewFlipper) view.findViewById(R.id.viewFlipper);
            this.f12649p = (TextView) view.findViewById(R.id.text_duration);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.linear_video_oper);
            TextView textView2 = (TextView) view.findViewById(R.id.text_ad_view);
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.linear_content);
            this.f12642i.setOnLikeListener(this);
            this.f12650q = (LinearLayout) view.findViewById(R.id.linear_all_video);
            this.f12650q.setVisibility(8);
            this.f12650q.setOnClickListener(this);
            this.f12652s = (ImageView) view.findViewById(R.id.ic_all_sign);
            this.f12653t = (TextView) view.findViewById(R.id.tv_all_hint);
            LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.layout_ad);
            this.f12654u = (ImageView) view.findViewById(R.id.img_more);
            this.f12654u.setOnClickListener(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p265o.OnLikeListener
    /* renamed from: b */
    public void mo4916b(LikeButton likeButton) {
        try {
            if (m9230c() != null && m9230c().getIs_like() == 1) {
                HttpUtil.m9770a(m9232b(), 0, m9230c().getId(), new C4113e());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoBean videoBean, int i) {
        super.mo9233a((ShortVideoPlayVHDelegate) videoBean, i);
        if (videoBean != null) {
            try {
                m9991f(videoBean);
                m9996c(videoBean);
                m9992e(videoBean);
                m10003a(videoBean);
                m9994d(videoBean);
                m9998b(videoBean);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m9999a(List list, int i, View view) {
        try {
            if (i < list.size()) {
                TagVideoActivity.m20797a(m9232b(), (String) list.get(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m10000a(String str) {
        DialogUtil.m9453a(m9232b(), CustomWordUtil.m9463a((int) R.string.str_tips), str, CustomWordUtil.m9463a((int) R.string.no_need), CustomWordUtil.m9463a((int) R.string.str_become_vip), false, false, new C4110b());
    }

    @Override // p067e.p265o.OnLikeListener
    /* renamed from: a */
    public void mo4917a(LikeButton likeButton) {
        try {
            if (m9230c() != null && m9230c().getIs_like() == 0) {
                HttpUtil.m9770a(m9232b(), 1, m9230c().getId(), new C4112d());
                LogUtil.m9410a("BL_VIDEO_LIKE");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
