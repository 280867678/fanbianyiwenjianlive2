package com.limit.cache.p342ui.page.shortVideo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.C0464b;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.ClickNum;
import com.basics.frame.bean.ShortVideoBean;
import com.basics.frame.bean.ShortVideoHome;
import com.basics.frame.bean.ShortVideoHomeEvent;
import com.basics.frame.bean.UserAvatar;
import com.basics.frame.bean.VideoHomeBean;
import com.basics.frame.bean.VideoLocalBean;
import com.basics.frame.widget.MarqueTextView;
import com.bumptech.glide.load.p280q.p281d.C3779i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.gyf.immersionbar.C5087h;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.ShortVideoHomeAdapter;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5396r;
import com.limit.cache.p340h.C5534k;
import com.limit.shortvideo.p347dc.ActionStatus;
import com.limit.shortvideo.p347dc.PersonFollowEvent;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6201e;
import com.scwang.smart.refresh.layout.p354d.AbstractC6203g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p242k.p243a.p244e.AbstractC3159d;
import p063c.p242k.p243a.p244e.C3158c;
import p392d.p393a.AbstractC6912h;
import p421f.C7142o;
import p421f.p425s.C7170l;
import p421f.p425s.C7171m;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoHomeActivity */
/* loaded from: classes.dex */
public final class ShortVideoHomeActivity extends BaseActivity {

    /* renamed from: u */
    private ShortVideoHome f24338u;

    /* renamed from: v */
    private ShortVideoHomeAdapter f24339v;

    /* renamed from: w */
    private String f24340w = "";

    /* renamed from: x */
    private int f24341x = 1;

    /* renamed from: y */
    private int f24342y = 21;

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoHomeActivity$a */
    /* loaded from: classes.dex */
    public static final class C6063a extends AbstractC3159d<ActionStatus> {
        C6063a() {
            super(ShortVideoHomeActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(ActionStatus actionStatus) {
            TextView textView;
            int parseInt;
            C7261l.m1863e(actionStatus, "status");
            if (actionStatus.getStatus() == 1) {
                ShortVideoHomeActivity shortVideoHomeActivity = ShortVideoHomeActivity.this;
                int i = R$id.tvFans;
                textView = (TextView) shortVideoHomeActivity.findViewById(i);
                parseInt = Integer.parseInt(((TextView) ShortVideoHomeActivity.this.findViewById(i)).getText().toString()) + 1;
            } else {
                ShortVideoHomeActivity shortVideoHomeActivity2 = ShortVideoHomeActivity.this;
                int i2 = R$id.tvFans;
                textView = (TextView) shortVideoHomeActivity2.findViewById(i2);
                parseInt = Integer.parseInt(((TextView) ShortVideoHomeActivity.this.findViewById(i2)).getText().toString()) - 1;
            }
            textView.setText(String.valueOf(parseInt));
            ShortVideoHomeActivity.this.m5455Z0(actionStatus.getStatus());
            C7786c.m177c().m168l(new PersonFollowEvent(ShortVideoHomeActivity.this.f24340w, actionStatus.getStatus()));
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoHomeActivity$b */
    /* loaded from: classes.dex */
    public static final class C6064b extends AbstractC3159d<ShortVideoHome> {
        C6064b(boolean z) {
            super(ShortVideoHomeActivity.this, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
            ShortVideoHomeAdapter shortVideoHomeAdapter;
            ShortVideoHomeActivity shortVideoHomeActivity = ShortVideoHomeActivity.this;
            int i = R$id.mRefresh;
            ((SmartRefreshLayout) shortVideoHomeActivity.findViewById(i)).m5115w();
            ((SmartRefreshLayout) ShortVideoHomeActivity.this.findViewById(i)).m5120r();
            ShortVideoHomeAdapter shortVideoHomeAdapter2 = ShortVideoHomeActivity.this.f24339v;
            boolean z = false;
            if (shortVideoHomeAdapter2 != null && shortVideoHomeAdapter2.getItemCount() == 0) {
                z = true;
            }
            if (z || (shortVideoHomeAdapter = ShortVideoHomeActivity.this.f24339v) == null) {
                return;
            }
            shortVideoHomeAdapter.setEmptyView(R.layout.empty_layout_short_video, (RecyclerView) ShortVideoHomeActivity.this.findViewById(R$id.rvVideos));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(ShortVideoHome shortVideoHome) {
            ShortVideoHomeAdapter shortVideoHomeAdapter;
            C7261l.m1863e(shortVideoHome, "bean");
            boolean z = true;
            if (ShortVideoHomeActivity.this.f24341x == 1) {
                ((SmartRefreshLayout) ShortVideoHomeActivity.this.findViewById(R$id.mRefresh)).m5115w();
                ShortVideoHomeAdapter shortVideoHomeAdapter2 = ShortVideoHomeActivity.this.f24339v;
                if (shortVideoHomeAdapter2 != null) {
                    List<VideoHomeBean> videoList = shortVideoHome.getVideoList();
                    if (videoList == null) {
                        videoList = new ArrayList<>();
                    }
                    shortVideoHomeAdapter2.setNewData(videoList);
                }
            } else {
                ((SmartRefreshLayout) ShortVideoHomeActivity.this.findViewById(R$id.mRefresh)).m5120r();
                ShortVideoHomeAdapter shortVideoHomeAdapter3 = ShortVideoHomeActivity.this.f24339v;
                if (shortVideoHomeAdapter3 != null) {
                    List<VideoHomeBean> videoList2 = shortVideoHome.getVideoList();
                    if (videoList2 == null) {
                        videoList2 = new ArrayList<>();
                    }
                    shortVideoHomeAdapter3.addData((Collection) videoList2);
                }
            }
            List<VideoHomeBean> videoList3 = shortVideoHome.getVideoList();
            if (videoList3 == null) {
                videoList3 = new ArrayList<>();
            }
            if (videoList3.size() < ShortVideoHomeActivity.this.f24342y) {
                ((SmartRefreshLayout) ShortVideoHomeActivity.this.findViewById(R$id.mRefresh)).m5116v();
            }
            if (!C7261l.m1867a(ApplicationC5344b.f22811h.m14601h().getUserId(), ShortVideoHomeActivity.this.f24340w)) {
                ((TextView) ShortVideoHomeActivity.this.findViewById(R$id.tvFollowTo)).setVisibility(0);
            }
            C1445c.C1446a c1446a = C1445c.f6845a;
            String avatar = shortVideoHome.getAvatar();
            if (avatar == null) {
                avatar = "";
            }
            ImageView imageView = (ImageView) ShortVideoHomeActivity.this.findViewById(R$id.ivAvatar);
            C7261l.m1864d(imageView, "ivAvatar");
            c1446a.m20706b(avatar, imageView, R.mipmap.icon_round);
            c1446a.m20705c((ImageView) ShortVideoHomeActivity.this.findViewById(R$id.ivCover), shortVideoHome.getCover_picture(), R.drawable.short_video_top_bg, new C3779i());
            ShortVideoHomeActivity.this.f24338u = shortVideoHome;
            ((MarqueTextView) ShortVideoHomeActivity.this.findViewById(R$id.tvName)).setText(shortVideoHome.getNickName());
            ((TextView) ShortVideoHomeActivity.this.findViewById(R$id.tvHomeTitle)).setText(shortVideoHome.getNickName());
            ((TextView) ShortVideoHomeActivity.this.findViewById(R$id.tvPraise)).setText(String.valueOf(shortVideoHome.getLikes()));
            ((TextView) ShortVideoHomeActivity.this.findViewById(R$id.tvFollow)).setText(String.valueOf(shortVideoHome.getFollowers()));
            ((TextView) ShortVideoHomeActivity.this.findViewById(R$id.tvFans)).setText(String.valueOf(shortVideoHome.getFans()));
            shortVideoHome.isAttention();
            ShortVideoHomeActivity.this.m5455Z0(shortVideoHome.isAttention());
            ShortVideoHomeAdapter shortVideoHomeAdapter4 = ShortVideoHomeActivity.this.f24339v;
            if (!(shortVideoHomeAdapter4 != null && shortVideoHomeAdapter4.getItemCount() == 0)) {
                List<VideoHomeBean> videoList4 = shortVideoHome.getVideoList();
                if (videoList4 != null && !videoList4.isEmpty()) {
                    z = false;
                }
                if (!z || (shortVideoHomeAdapter = ShortVideoHomeActivity.this.f24339v) == null) {
                    return;
                }
                shortVideoHomeAdapter.setEmptyView(R.layout.empty_layout_short_video, (RecyclerView) ShortVideoHomeActivity.this.findViewById(R$id.rvVideos));
            }
        }
    }

    /* renamed from: M0 */
    private final void m5468M0() {
        C3158c.m14947c().m14930m(this.f24340w).m2454k(C1477v.m20621f(this)).mo2376d(new C6063a());
    }

    /* renamed from: N0 */
    private final void m5467N0() {
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("userId");
        String str = "";
        if (stringExtra == null) {
            stringExtra = str;
        }
        this.f24340w = stringExtra;
        String stringExtra2 = intent.getStringExtra("avatar");
        if (stringExtra2 == null) {
            stringExtra2 = str;
        }
        String stringExtra3 = intent.getStringExtra("userName");
        if (stringExtra3 != null) {
            str = stringExtra3;
        }
        m5455Z0(intent.getIntExtra("isFollow", 0));
        ((MarqueTextView) findViewById(R$id.tvName)).setText(str);
        ((TextView) findViewById(R$id.tvHomeTitle)).setText(str);
        C1445c.C1446a c1446a = C1445c.f6845a;
        ImageView imageView = (ImageView) findViewById(R$id.ivAvatar);
        C7261l.m1864d(imageView, "ivAvatar");
        c1446a.m20706b(stringExtra2, imageView, R.mipmap.icon_round);
    }

    /* renamed from: O0 */
    private final void m5466O0() {
        AbstractC6912h m2454k = C3158c.m14947c().m14929n(this.f24340w, this.f24341x, this.f24342y).m2454k(C1477v.m20621f(this));
        boolean z = true;
        if (this.f24341x != 1) {
            z = false;
        }
        m2454k.mo2376d(new C6064b(z));
    }

    /* renamed from: P0 */
    private final void m5465P0() {
        this.f24339v = new ShortVideoHomeAdapter();
        int i = R$id.rvVideos;
        ((RecyclerView) findViewById(i)).setLayoutManager(new GridLayoutManager(this, 3));
        ((RecyclerView) findViewById(i)).m23733h(new C5396r.C5398b(this).m7394c(R.color.black).m7393d(8.0f).m7391f(8.0f).m7392e(true).m7396a());
        ShortVideoHomeAdapter shortVideoHomeAdapter = this.f24339v;
        if (shortVideoHomeAdapter != null) {
            shortVideoHomeAdapter.bindToRecyclerView((RecyclerView) findViewById(i));
        }
        m5454a1();
        if (C7261l.m1867a(ApplicationC5344b.f22811h.m14601h().getUserId(), this.f24340w)) {
            ((TextView) findViewById(R$id.tvFollowTo)).setVisibility(8);
            ((TextView) findViewById(R$id.tvFocus)).setVisibility(8);
        }
        ((TextView) findViewById(R$id.tvFollowTo)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoHomeActivity.m5464Q0(ShortVideoHomeActivity.this, view);
            }
        });
        int i2 = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i2)).m5137N(new AbstractC6203g() { // from class: com.limit.cache.ui.page.shortVideo.k
            @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
            /* renamed from: g */
            public final void mo5089g(AbstractC6190f abstractC6190f) {
                ShortVideoHomeActivity.m5463R0(ShortVideoHomeActivity.this, abstractC6190f);
            }
        });
        ((SmartRefreshLayout) findViewById(i2)).m5138M(new AbstractC6201e() { // from class: com.limit.cache.ui.page.shortVideo.i
            @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
            /* renamed from: p */
            public final void mo5098p(AbstractC6190f abstractC6190f) {
                ShortVideoHomeActivity.m5462S0(ShortVideoHomeActivity.this, abstractC6190f);
            }
        });
        ShortVideoHomeAdapter shortVideoHomeAdapter2 = this.f24339v;
        if (shortVideoHomeAdapter2 == null) {
            return;
        }
        shortVideoHomeAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.shortVideo.j
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                ShortVideoHomeActivity.m5461T0(ShortVideoHomeActivity.this, baseQuickAdapter, view, i3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public static final void m5464Q0(ShortVideoHomeActivity shortVideoHomeActivity, View view) {
        C7261l.m1863e(shortVideoHomeActivity, "this$0");
        if (ApplicationC5344b.f22811h.m14597l()) {
            C5377i.m7491w(shortVideoHomeActivity);
        } else {
            shortVideoHomeActivity.m5468M0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m5463R0(ShortVideoHomeActivity shortVideoHomeActivity, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(shortVideoHomeActivity, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        shortVideoHomeActivity.f24341x = 1;
        shortVideoHomeActivity.m5466O0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S0 */
    public static final void m5462S0(ShortVideoHomeActivity shortVideoHomeActivity, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(shortVideoHomeActivity, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        shortVideoHomeActivity.f24341x++;
        shortVideoHomeActivity.m5466O0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public static final void m5461T0(ShortVideoHomeActivity shortVideoHomeActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<VideoHomeBean> data;
        String nickName;
        String avatar;
        String avatar2;
        C7261l.m1863e(shortVideoHomeActivity, "this$0");
        ArrayList arrayList = new ArrayList();
        ShortVideoHomeAdapter shortVideoHomeAdapter = shortVideoHomeActivity.f24339v;
        if (shortVideoHomeAdapter != null && (data = shortVideoHomeAdapter.getData()) != null) {
            for (VideoHomeBean videoHomeBean : data) {
                String video_id = videoHomeBean.getVideo_id();
                ShortVideoHome shortVideoHome = shortVideoHomeActivity.f24338u;
                String str = (shortVideoHome == null || (nickName = shortVideoHome.getNickName()) == null) ? "" : nickName;
                String address = videoHomeBean.getAddress();
                String str2 = address == null ? "" : address;
                String video_name = videoHomeBean.getVideo_name();
                String video_time = videoHomeBean.getVideo_time();
                String video_img = videoHomeBean.getVideo_img();
                String str3 = video_img == null ? "" : video_img;
                String video_path = videoHomeBean.getVideo_path();
                int is_like = videoHomeBean.is_like();
                ShortVideoHome shortVideoHome2 = shortVideoHomeActivity.f24338u;
                int isAttention = shortVideoHome2 == null ? 0 : shortVideoHome2.isAttention();
                ClickNum clickNum = videoHomeBean.getClickNum();
                ShortVideoHome shortVideoHome3 = shortVideoHomeActivity.f24338u;
                if (shortVideoHome3 == null || (avatar = shortVideoHome3.getAvatar()) == null) {
                    avatar = "";
                }
                UserAvatar userAvatar = new UserAvatar(avatar);
                ShortVideoHome shortVideoHome4 = shortVideoHomeActivity.f24338u;
                arrayList.add(new ShortVideoBean(0, 0, 0, video_id, "", str, str2, "", video_name, video_time, str3, video_path, is_like, isAttention, clickNum, userAvatar, (shortVideoHome4 == null || (avatar2 = shortVideoHome4.getAvatar()) == null) ? "" : avatar2, true, false, false, C7261l.m1867a(ApplicationC5344b.f22811h.m14601h().getUserId(), shortVideoHomeActivity.f24340w), 7, null));
            }
        }
        C5534k.m6977n(shortVideoHomeActivity, new ShortVideoFragment(), 0, C7142o.m2069a("data", new VideoLocalBean(i, arrayList)), view, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z0 */
    public final void m5455Z0(int i) {
        int i2;
        TextView textView;
        int i3;
        if (i == 1) {
            int i4 = R$id.tvFollowTo;
            ((TextView) findViewById(i4)).setBackgroundResource(R.drawable.btn_video_check);
            ((TextView) findViewById(i4)).setTextColor(C0464b.m24647b(this, R.color.white));
            i2 = R$id.tvFocus;
            ((TextView) findViewById(i2)).setBackgroundResource(R.drawable.btn_video_check);
            ((TextView) findViewById(i2)).setTextColor(C0464b.m24647b(this, R.color.white));
            textView = (TextView) findViewById(i4);
            i3 = R.string.cancel_follow;
        } else {
            int i5 = R$id.tvFollowTo;
            ((TextView) findViewById(i5)).setBackgroundResource(R.drawable.btn_video_publish);
            ((TextView) findViewById(i5)).setTextColor(C0464b.m24647b(this, R.color.black));
            i2 = R$id.tvFocus;
            ((TextView) findViewById(i2)).setBackgroundResource(R.drawable.btn_video_publish);
            ((TextView) findViewById(i2)).setTextColor(C0464b.m24647b(this, R.color.black));
            textView = (TextView) findViewById(i5);
            i3 = R.string.follow;
        }
        textView.setText(getString(i3));
        ((TextView) findViewById(i2)).setText(getString(i3));
    }

    /* renamed from: a1 */
    private final void m5454a1() {
        ((AppBarLayout) findViewById(R$id.appBarLayout)).m10527b(new AppBarLayout.AbstractC4665e() { // from class: com.limit.cache.ui.page.shortVideo.l
            @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4663c
            /* renamed from: a */
            public final void mo5087a(AppBarLayout appBarLayout, int i) {
                ShortVideoHomeActivity.m5453b1(ShortVideoHomeActivity.this, appBarLayout, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public static final void m5453b1(ShortVideoHomeActivity shortVideoHomeActivity, AppBarLayout appBarLayout, int i) {
        C7261l.m1863e(shortVideoHomeActivity, "this$0");
        C7261l.m1863e(appBarLayout, "appBarLayout");
        float abs = Math.abs(i * 1.0f) / appBarLayout.getTotalScrollRange();
        if (abs <= 0.8d) {
            ((TextView) shortVideoHomeActivity.findViewById(R$id.tvHomeTitle)).setVisibility(8);
            ((TextView) shortVideoHomeActivity.findViewById(R$id.tvFocus)).setVisibility(8);
            return;
        }
        int i2 = R$id.tvHomeTitle;
        ((TextView) shortVideoHomeActivity.findViewById(i2)).setVisibility(0);
        if (!C7261l.m1867a(ApplicationC5344b.f22811h.m14601h().getUserId(), shortVideoHomeActivity.f24340w)) {
            ((TextView) shortVideoHomeActivity.findViewById(R$id.tvFocus)).setVisibility(0);
        }
        float f = 1;
        float f2 = f - ((f - abs) * 5);
        ((TextView) shortVideoHomeActivity.findViewById(i2)).setAlpha(f2);
        ((TextView) shortVideoHomeActivity.findViewById(R$id.tvFocus)).setAlpha(f2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_short_video_home);
        C5087h.m8391q0(this).m8405j0(false).m8401l0((Toolbar) findViewById(R$id.toolbar)).m8445E();
        C7786c.m177c().m164p(this);
        m5467N0();
        m5465P0();
        m5466O0();
    }

    @AbstractC7802m
    public final void onHomeLikeEvent(ShortVideoHomeEvent shortVideoHomeEvent) {
        List<VideoHomeBean> data;
        int m1971p;
        List<VideoHomeBean> data2;
        C7261l.m1863e(shortVideoHomeEvent, "event");
        ShortVideoHomeAdapter shortVideoHomeAdapter = this.f24339v;
        int i = 0;
        if (shortVideoHomeAdapter != null && (data2 = shortVideoHomeAdapter.getData()) != null) {
            int i2 = 0;
            for (Object obj : data2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    C7170l.m1972o();
                }
                VideoHomeBean videoHomeBean = (VideoHomeBean) obj;
                if (C7261l.m1867a(shortVideoHomeEvent.getVideoId(), videoHomeBean.getVideo_id())) {
                    videoHomeBean.set_like(shortVideoHomeEvent.is_like());
                    ClickNum clickNum = videoHomeBean.getClickNum();
                    if (clickNum != null) {
                        clickNum.setLike(shortVideoHomeEvent.getLikeCount());
                    }
                    ClickNum clickNum2 = videoHomeBean.getClickNum();
                    if (clickNum2 != null) {
                        clickNum2.setComment(shortVideoHomeEvent.getComment());
                    }
                    ShortVideoHomeAdapter shortVideoHomeAdapter2 = this.f24339v;
                    if (shortVideoHomeAdapter2 != null) {
                        shortVideoHomeAdapter2.notifyDataSetChanged();
                    }
                }
                i2 = i3;
            }
        }
        TextView textView = (TextView) findViewById(R$id.tvPraise);
        ShortVideoHomeAdapter shortVideoHomeAdapter3 = this.f24339v;
        Integer num = null;
        if (shortVideoHomeAdapter3 != null && (data = shortVideoHomeAdapter3.getData()) != null) {
            m1971p = C7171m.m1971p(data, 10);
            ArrayList<Integer> arrayList = new ArrayList(m1971p);
            for (VideoHomeBean videoHomeBean2 : data) {
                ClickNum clickNum3 = videoHomeBean2.getClickNum();
                arrayList.add(clickNum3 == null ? null : Integer.valueOf(clickNum3.getLike()));
            }
            for (Integer num2 : arrayList) {
                C7261l.m1865c(num2);
                i += num2.intValue() * 1;
            }
            num = Integer.valueOf(i);
        }
        textView.setText(String.valueOf(num));
    }
}
