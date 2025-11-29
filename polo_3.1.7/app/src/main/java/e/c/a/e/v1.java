package e.c.a.e;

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
import com.blmvl.blvl.activity.TagVideoActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.dialog.VideoCommentDialog;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.comod.baselib.view.flow.AutoFlowLayout;
import com.like.LikeButton;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.f.r0;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.s;
import e.c.a.k.v;
import e.f.a.d.z;
import e.q.c.a;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* compiled from: ShortVideoPlayVHDelegate.java */
/* loaded from: classes.dex */
public class v1 extends e.f.a.b.d<VideoBean> implements View.OnClickListener, e.o.c {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8265g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f8266h;

    /* renamed from: i  reason: collision with root package name */
    public LikeButton f8267i;
    public TextView j;
    public TextView k;
    public LinearLayout l;
    public LinearLayout m;
    public AutoFlowLayout n;
    public TextView o;
    public TextView p;
    public LinearLayout q;
    public TextView r;
    public ImageView s;
    public TextView t;
    public ImageView u;

    /* compiled from: ShortVideoPlayVHDelegate.java */
    /* loaded from: classes.dex */
    public class a extends e.f.a.e.d.a<String> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f8268b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List list, List list2) {
            super(list);
            this.f8268b = list2;
        }

        @Override // e.f.a.e.d.a
        public View a(int i2) {
            try {
                if (!TextUtils.isEmpty(((String) this.f8268b.get(i2)).trim())) {
                    View inflate = LayoutInflater.from(v1.this.b()).inflate(R.layout.item_index_tag_bg, (ViewGroup) null, false);
                    TextView textView = (TextView) inflate.findViewById(R.id.text_tag);
                    if (!TextUtils.isEmpty(((String) this.f8268b.get(i2)).trim())) {
                        textView.setText(String.format("#%s", ((String) this.f8268b.get(i2)).trim()));
                    }
                    return inflate;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return null;
        }
    }

    /* compiled from: ShortVideoPlayVHDelegate.java */
    /* loaded from: classes.dex */
    public class b implements p.c {
        public b() {
        }

        @Override // e.c.a.k.p.c
        public void a() {
        }

        @Override // e.c.a.k.p.d
        public void a(Dialog dialog, String str) {
            try {
                BuyMemberActivity.a(v1.this.b());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.k.p.b
        public void b() {
        }
    }

    /* compiled from: ShortVideoPlayVHDelegate.java */
    /* loaded from: classes.dex */
    public class c extends e.c.a.h.a<Integer> {
        public c() {
        }

        public void a(Integer num) {
            try {
                int intValue = num.intValue();
                v1.this.c().getUser().setIs_attention(intValue);
                v1.this.f8266h.setVisibility(intValue == 1 ? 8 : 0);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: ShortVideoPlayVHDelegate.java */
    /* loaded from: classes.dex */
    public class d extends e.c.a.i.a {
        public d() {
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            v1.this.c().setIs_like(1);
            v1.this.c().setLike(v1.this.c().getLike() + 1);
            v1.this.j.setText(z.a(String.valueOf(v1.this.c().getLike()), 2));
            h.a.a.c.d().a(new ChangeVideoEvent(v1.this.c().getId(), v1.this.c()));
        }
    }

    /* compiled from: ShortVideoPlayVHDelegate.java */
    /* loaded from: classes.dex */
    public class e extends e.c.a.i.a {
        public e() {
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            v1.this.c().setIs_like(0);
            if (v1.this.c().getLike() > 0) {
                v1.this.c().setLike(v1.this.c().getLike() - 1);
            }
            v1.this.j.setText(z.a(String.valueOf(v1.this.c().getLike()), 2));
            h.a.a.c.d().a(new ChangeVideoEvent(v1.this.c().getId(), v1.this.c()));
        }
    }

    public v1(int i2) {
    }

    public final void a(VideoBean videoBean) {
    }

    public final void d(VideoBean videoBean) {
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_short_video;
    }

    public final void e(VideoBean videoBean) {
        try {
            this.n.a();
            if (videoBean.getTags_list() != null && !videoBean.getTags_list().isEmpty()) {
                final List<String> subList = videoBean.getTags_list().subList(0, Math.min(videoBean.getTags_list().size(), 4));
                this.n.setAdapter(new a(subList, subList));
                this.n.setOnItemClickListener(new AutoFlowLayout.c() { // from class: e.c.a.e.i
                    @Override // com.comod.baselib.view.flow.AutoFlowLayout.c
                    public final void a(int i2, View view) {
                        v1.this.a(subList, i2, view);
                    }
                });
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void f(VideoBean videoBean) {
        if (videoBean.getUser() != null) {
            if (!TextUtils.isEmpty(videoBean.getUser().getAvatar_url())) {
                s.b(b(), n.a(videoBean.getUser().getAvatar_url()), this.f8265g);
            }
            int i2 = 0;
            if (!TextUtils.isEmpty(videoBean.getUser().getNickname())) {
                this.o.setText(String.format("@%s", videoBean.getUser().getNickname()));
            }
            if (videoBean.getUser().getUid() == AppUser.getInstance().getUser().getUid()) {
                this.f8266h.setVisibility(8);
                return;
            }
            ImageView imageView = this.f8266h;
            if (videoBean.getUser().getIs_attention() == 1) {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
    }

    public final void g() {
        try {
            e.c.a.i.d.a(c().getUser().getUid(), new c());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void h() {
        try {
            VideoCommentDialog videoCommentDialog = new VideoCommentDialog(b(), c());
            a.C0114a aVar = new a.C0114a(b());
            aVar.a((Boolean) false);
            aVar.a(videoCommentDialog);
            videoCommentDialog.o();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void i() {
        try {
            p.a(b(), new r0(b(), c().getTitle(), c().getCover_thumb_url()));
        } catch (Exception e2) {
            e2.printStackTrace();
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r3) {
        /*
            r2 = this;
            int r3 = r3.getId()     // Catch: Exception -> 0x010a
            r0 = 2131296731(0x7f0901db, float:1.8211387E38)
            if (r3 == r0) goto L_0x0101
            r0 = 2131297872(0x7f090650, float:1.8213701E38)
            if (r3 != r0) goto L_0x0010
            goto L_0x0101
        L_0x0010:
            r0 = 2131296735(0x7f0901df, float:1.8211395E38)
            if (r3 != r0) goto L_0x001a
            r2.i()     // Catch: Exception -> 0x010a
            goto L_0x010e
        L_0x001a:
            r0 = 2131296729(0x7f0901d9, float:1.8211383E38)
            if (r3 != r0) goto L_0x0024
            r2.g()     // Catch: Exception -> 0x010a
            goto L_0x010e
        L_0x0024:
            r0 = 2131296756(0x7f0901f4, float:1.8211438E38)
            if (r3 == r0) goto L_0x00e6
            r0 = 2131297729(0x7f0905c1, float:1.8213411E38)
            if (r3 != r0) goto L_0x0030
            goto L_0x00e6
        L_0x0030:
            r0 = 2131297153(0x7f090381, float:1.8212243E38)
            if (r3 != r0) goto L_0x00ca
            com.blmvl.blvl.bean.AppUser r3 = com.blmvl.blvl.bean.AppUser.getInstance()     // Catch: Exception -> 0x00c5
            com.blmvl.blvl.bean.UserBean r3 = r3.getUser()     // Catch: Exception -> 0x00c5
            com.comod.baselib.list.BaseListViewAdapter$c r0 = r2.c()     // Catch: Exception -> 0x00c5
            com.blmvl.blvl.bean.VideoBean r0 = (com.blmvl.blvl.bean.VideoBean) r0     // Catch: Exception -> 0x00c5
            com.blmvl.blvl.bean.UserBean r0 = r0.getUser()     // Catch: Exception -> 0x00c5
            int r0 = r0.getUid()     // Catch: Exception -> 0x00c5
            int r1 = r3.getUid()     // Catch: Exception -> 0x00c5
            if (r0 != r1) goto L_0x0060
            android.content.Context r3 = r2.b()     // Catch: Exception -> 0x00c5
            com.comod.baselib.list.BaseListViewAdapter$c r0 = r2.c()     // Catch: Exception -> 0x00c5
            com.blmvl.blvl.bean.VideoBean r0 = (com.blmvl.blvl.bean.VideoBean) r0     // Catch: Exception -> 0x00c5
            com.blmvl.blvl.activity.LongVideoPlayActivity.a(r3, r0)     // Catch: Exception -> 0x00c5
            goto L_0x010e
        L_0x0060:
            com.comod.baselib.list.BaseListViewAdapter$c r0 = r2.c()     // Catch: Exception -> 0x00c5
            com.blmvl.blvl.bean.VideoBean r0 = (com.blmvl.blvl.bean.VideoBean) r0     // Catch: Exception -> 0x00c5
            int r0 = r0.getCoins()     // Catch: Exception -> 0x00c5
            r1 = 1
            if (r0 <= 0) goto L_0x00a6
            com.comod.baselib.list.BaseListViewAdapter$c r3 = r2.c()     // Catch: Exception -> 0x00c5
            com.blmvl.blvl.bean.VideoBean r3 = (com.blmvl.blvl.bean.VideoBean) r3     // Catch: Exception -> 0x00c5
            int r3 = r3.getIs_pay()     // Catch: Exception -> 0x00c5
            if (r3 != r1) goto L_0x0088
            android.content.Context r3 = r2.b()     // Catch: Exception -> 0x00c5
            com.comod.baselib.list.BaseListViewAdapter$c r0 = r2.c()     // Catch: Exception -> 0x00c5
            com.blmvl.blvl.bean.VideoBean r0 = (com.blmvl.blvl.bean.VideoBean) r0     // Catch: Exception -> 0x00c5
            com.blmvl.blvl.activity.LongVideoPlayActivity.a(r3, r0)     // Catch: Exception -> 0x00c5
            goto L_0x010e
        L_0x0088:
            android.content.Context r3 = r2.b()     // Catch: Exception -> 0x00c5
            e.c.a.k.p.a(r3)     // Catch: Exception -> 0x00c5
            e.c.a.f.m0 r3 = new e.c.a.f.m0     // Catch: Exception -> 0x00c5
            android.content.Context r0 = r2.b()     // Catch: Exception -> 0x00c5
            com.comod.baselib.list.BaseListViewAdapter$c r1 = r2.c()     // Catch: Exception -> 0x00c5
            com.blmvl.blvl.bean.VideoBean r1 = (com.blmvl.blvl.bean.VideoBean) r1     // Catch: Exception -> 0x00c5
            r3.<init>(r0, r1)     // Catch: Exception -> 0x00c5
            android.content.Context r0 = r2.b()     // Catch: Exception -> 0x00c5
            e.c.a.k.p.a(r0, r3)     // Catch: Exception -> 0x00c5
            goto L_0x010e
        L_0x00a6:
            int r3 = r3.getIs_vip()     // Catch: Exception -> 0x00c5
            if (r3 != r1) goto L_0x00ba
            android.content.Context r3 = r2.b()     // Catch: Exception -> 0x00c5
            com.comod.baselib.list.BaseListViewAdapter$c r0 = r2.c()     // Catch: Exception -> 0x00c5
            com.blmvl.blvl.bean.VideoBean r0 = (com.blmvl.blvl.bean.VideoBean) r0     // Catch: Exception -> 0x00c5
            com.blmvl.blvl.activity.LongVideoPlayActivity.a(r3, r0)     // Catch: Exception -> 0x00c5
            goto L_0x010e
        L_0x00ba:
            r3 = 2131755056(0x7f100030, float:1.914098E38)
            java.lang.String r3 = e.c.a.k.n.a(r3)     // Catch: Exception -> 0x00c5
            r2.a(r3)     // Catch: Exception -> 0x00c5
            goto L_0x010e
        L_0x00c5:
            r3 = move-exception
            r3.printStackTrace()     // Catch: Exception -> 0x010a
            goto L_0x010e
        L_0x00ca:
            r0 = 2131296790(0x7f090216, float:1.8211507E38)
            if (r3 != r0) goto L_0x010e
            e.c.a.f.a0 r3 = new e.c.a.f.a0     // Catch: Exception -> 0x010a
            android.content.Context r0 = r2.b()     // Catch: Exception -> 0x010a
            com.comod.baselib.list.BaseListViewAdapter$c r1 = r2.c()     // Catch: Exception -> 0x010a
            com.blmvl.blvl.bean.VideoBean r1 = (com.blmvl.blvl.bean.VideoBean) r1     // Catch: Exception -> 0x010a
            r3.<init>(r0, r1)     // Catch: Exception -> 0x010a
            android.content.Context r0 = r2.b()     // Catch: Exception -> 0x010a
            e.c.a.k.p.a(r0, r3)     // Catch: Exception -> 0x010a
            goto L_0x010e
        L_0x00e6:
            android.content.Context r3 = r2.b()     // Catch: Exception -> 0x00fc
            com.comod.baselib.list.BaseListViewAdapter$c r0 = r2.c()     // Catch: Exception -> 0x00fc
            com.blmvl.blvl.bean.VideoBean r0 = (com.blmvl.blvl.bean.VideoBean) r0     // Catch: Exception -> 0x00fc
            com.blmvl.blvl.bean.UserBean r0 = r0.getUser()     // Catch: Exception -> 0x00fc
            int r0 = r0.getUid()     // Catch: Exception -> 0x00fc
            com.blmvl.blvl.activity.HomePageActivity.a(r3, r0)     // Catch: Exception -> 0x00fc
            goto L_0x010e
        L_0x00fc:
            r3 = move-exception
            r3.printStackTrace()     // Catch: Exception -> 0x010a
            goto L_0x010e
        L_0x0101:
            r2.h()     // Catch: Exception -> 0x0105
            goto L_0x010e
        L_0x0105:
            r3 = move-exception
            r3.printStackTrace()     // Catch: Exception -> 0x010a
            goto L_0x010e
        L_0x010a:
            r3 = move-exception
            r3.printStackTrace()
        L_0x010e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.c.a.e.v1.onClick(android.view.View):void");
    }

    public final void b(VideoBean videoBean) {
        try {
            if (videoBean.getCoins() > 0) {
                this.q.setVisibility(0);
                this.q.setBackgroundResource(R.mipmap.bg_unlock_all_video);
                this.s.setImageResource(R.mipmap.ic_all_sign_diamond);
                UserBean user = AppUser.getInstance().getUser();
                if (!(videoBean.getIs_pay() == 1 || c().getUser().getUid() == user.getUid())) {
                    this.t.setText(R.string.unlock_full_version);
                    this.t.setTextColor(b().getResources().getColor(R.color.color_722b08));
                    this.p.setTextColor(b().getResources().getColor(R.color.color_722b08));
                }
                this.t.setText(R.string.watch_full_version);
                this.t.setTextColor(b().getResources().getColor(R.color.color_722b08));
                this.p.setTextColor(b().getResources().getColor(R.color.color_722b08));
            } else if (videoBean.isHasLongVideo()) {
                this.q.setVisibility(0);
                this.q.setBackgroundResource(R.drawable.shape_play_all_bg);
                this.s.setImageResource(R.mipmap.icon_video_play_detail_white);
                this.t.setText(R.string.watch_full_version);
                this.t.setTextColor(b().getResources().getColor(R.color.white));
                this.p.setTextColor(b().getResources().getColor(R.color.white));
            } else {
                this.q.setVisibility(8);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c(VideoBean videoBean) {
        try {
            LikeButton likeButton = this.f8267i;
            boolean z = true;
            if (videoBean.getIs_like() != 1) {
                z = false;
            }
            likeButton.setLiked(Boolean.valueOf(z));
            if (videoBean.getLike() >= 0) {
                this.j.setText(z.a(videoBean.getLike(), 2));
            }
            if (videoBean.getComment() >= 0) {
                this.k.setText(z.a(videoBean.getComment(), 2));
            }
            if (!TextUtils.isEmpty(videoBean.getDuration_str())) {
                this.p.setText(n.a(videoBean.getDuration_str()));
            } else {
                this.p.setText("");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        try {
            FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.container);
            this.f8265g = (RoundedImageView) view.findViewById(R.id.img_avatar);
            this.f8265g.setOnClickListener(this);
            this.f8266h = (ImageView) view.findViewById(R.id.image_following);
            this.f8266h.setOnClickListener(this);
            this.f8267i = (LikeButton) view.findViewById(R.id.likeBtn);
            this.j = (TextView) view.findViewById(R.id.text_like_num);
            this.k = (TextView) view.findViewById(R.id.text_comment_num);
            this.l = (LinearLayout) view.findViewById(R.id.image_msg);
            this.l.setOnClickListener(this);
            this.m = (LinearLayout) view.findViewById(R.id.image_share);
            this.m.setOnClickListener(this);
            this.n = (AutoFlowLayout) view.findViewById(R.id.layout_tags);
            this.o = (TextView) view.findViewById(R.id.text_name);
            this.o.setOnClickListener(this);
            TextView textView = (TextView) view.findViewById(R.id.text_video_desc);
            this.r = (TextView) view.findViewById(R.id.tv_comment);
            this.r.setOnClickListener(this);
            ViewFlipper viewFlipper = (ViewFlipper) view.findViewById(R.id.viewFlipper);
            this.p = (TextView) view.findViewById(R.id.text_duration);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.linear_video_oper);
            TextView textView2 = (TextView) view.findViewById(R.id.text_ad_view);
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.linear_content);
            this.f8267i.setOnLikeListener(this);
            this.q = (LinearLayout) view.findViewById(R.id.linear_all_video);
            this.q.setVisibility(8);
            this.q.setOnClickListener(this);
            this.s = (ImageView) view.findViewById(R.id.ic_all_sign);
            this.t = (TextView) view.findViewById(R.id.tv_all_hint);
            LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.layout_ad);
            this.u = (ImageView) view.findViewById(R.id.img_more);
            this.u.setOnClickListener(this);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.o.c
    public void b(LikeButton likeButton) {
        try {
            if (c() != null && c().getIs_like() == 1) {
                e.c.a.i.d.a(b(), 0, c().getId(), new e());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(VideoBean videoBean, int i2) {
        super.a((v1) videoBean, i2);
        if (videoBean != null) {
            try {
                f(videoBean);
                c(videoBean);
                e(videoBean);
                a(videoBean);
                d(videoBean);
                b(videoBean);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public /* synthetic */ void a(List list, int i2, View view) {
        try {
            if (i2 < list.size()) {
                TagVideoActivity.a(b(), (String) list.get(i2));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(String str) {
        p.a(b(), n.a((int) R.string.str_tips), str, n.a((int) R.string.no_need), n.a((int) R.string.str_become_vip), false, false, new b());
    }

    @Override // e.o.c
    public void a(LikeButton likeButton) {
        try {
            if (c() != null && c().getIs_like() == 0) {
                e.c.a.i.d.a(b(), 1, c().getId(), new d());
                v.a("BL_VIDEO_LIKE");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
