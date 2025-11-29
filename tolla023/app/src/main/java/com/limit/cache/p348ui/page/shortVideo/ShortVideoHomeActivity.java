package com.limit.cache.p348ui.page.shortVideo;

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
import com.bumptech.glide.load.p285q.p286d.C3852i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.gyf.immersionbar.C5160h;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.ShortVideoHomeAdapter;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5499u;
import com.limit.cache.p346h.C5677p;
import com.limit.shortvideo.p352dc.ActionStatus;
import com.limit.shortvideo.p352dc.PersonFollowEvent;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6543e;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p244l.p245a.p246e.AbstractC3183d;
import p063c.p244l.p245a.p246e.C3182c;
import p397d.p398a.AbstractC7254h;
import p426f.C7484o;
import p426f.p430s.C7512l;
import p426f.p430s.C7513m;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoHomeActivity */
/* loaded from: classes.dex */
public final class ShortVideoHomeActivity extends BaseActivity {

    /* renamed from: u */
    private ShortVideoHome f25008u;

    /* renamed from: v */
    private ShortVideoHomeAdapter f25009v;

    /* renamed from: w */
    private String f25010w = "";

    /* renamed from: x */
    private int f25011x = 1;

    /* renamed from: y */
    private int f25012y = 21;

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoHomeActivity$a */
    /* loaded from: classes.dex */
    public static final class C6365a extends AbstractC3183d<ActionStatus> {
        C6365a() {
            super(ShortVideoHomeActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(ActionStatus actionStatus) {
            TextView textView;
            int parseInt;
            C7603l.m1980e(actionStatus, "status");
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
            ShortVideoHomeActivity.this.m5683j1(actionStatus.getStatus());
            C8162c.m177c().m168l(new PersonFollowEvent(ShortVideoHomeActivity.this.f25010w, actionStatus.getStatus()));
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoHomeActivity$b */
    /* loaded from: classes.dex */
    public static final class C6366b extends AbstractC3183d<ShortVideoHome> {
        C6366b(boolean z) {
            super(ShortVideoHomeActivity.this, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            ShortVideoHomeAdapter shortVideoHomeAdapter;
            ShortVideoHomeActivity shortVideoHomeActivity = ShortVideoHomeActivity.this;
            int i = R$id.mRefresh;
            ((SmartRefreshLayout) shortVideoHomeActivity.findViewById(i)).m5242w();
            ((SmartRefreshLayout) ShortVideoHomeActivity.this.findViewById(i)).m5247r();
            ShortVideoHomeAdapter shortVideoHomeAdapter2 = ShortVideoHomeActivity.this.f25009v;
            boolean z = false;
            if (shortVideoHomeAdapter2 != null && shortVideoHomeAdapter2.getItemCount() == 0) {
                z = true;
            }
            if (z || (shortVideoHomeAdapter = ShortVideoHomeActivity.this.f25009v) == null) {
                return;
            }
            shortVideoHomeAdapter.setEmptyView(R.layout.empty_layout_short_video, (RecyclerView) ShortVideoHomeActivity.this.findViewById(R$id.rvVideos));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(ShortVideoHome shortVideoHome) {
            ShortVideoHomeAdapter shortVideoHomeAdapter;
            C7603l.m1980e(shortVideoHome, "bean");
            boolean z = true;
            if (ShortVideoHomeActivity.this.f25011x == 1) {
                ((SmartRefreshLayout) ShortVideoHomeActivity.this.findViewById(R$id.mRefresh)).m5242w();
                ShortVideoHomeAdapter shortVideoHomeAdapter2 = ShortVideoHomeActivity.this.f25009v;
                if (shortVideoHomeAdapter2 != null) {
                    List<VideoHomeBean> videoList = shortVideoHome.getVideoList();
                    if (videoList == null) {
                        videoList = new ArrayList<>();
                    }
                    shortVideoHomeAdapter2.setNewData(videoList);
                }
            } else {
                ((SmartRefreshLayout) ShortVideoHomeActivity.this.findViewById(R$id.mRefresh)).m5247r();
                ShortVideoHomeAdapter shortVideoHomeAdapter3 = ShortVideoHomeActivity.this.f25009v;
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
            if (videoList3.size() < ShortVideoHomeActivity.this.f25012y) {
                ((SmartRefreshLayout) ShortVideoHomeActivity.this.findViewById(R$id.mRefresh)).m5243v();
            }
            if (!C7603l.m1984a(ApplicationC5437b.f23061h.m15538h().getUserId(), ShortVideoHomeActivity.this.f25010w)) {
                ((TextView) ShortVideoHomeActivity.this.findViewById(R$id.tvFollowTo)).setVisibility(0);
            }
            C1457d.C1458a c1458a = C1457d.f6844a;
            String avatar = shortVideoHome.getAvatar();
            if (avatar == null) {
                avatar = "";
            }
            ImageView imageView = (ImageView) ShortVideoHomeActivity.this.findViewById(R$id.ivAvatar);
            C7603l.m1981d(imageView, "ivAvatar");
            c1458a.m21749b(avatar, imageView, R.drawable.icon_round);
            c1458a.m21748c((ImageView) ShortVideoHomeActivity.this.findViewById(R$id.ivCover), shortVideoHome.getCover_picture(), R.drawable.short_video_top_bg, new C3852i());
            ShortVideoHomeActivity.this.f25008u = shortVideoHome;
            ((MarqueTextView) ShortVideoHomeActivity.this.findViewById(R$id.tvName)).setText(shortVideoHome.getNickName());
            ((TextView) ShortVideoHomeActivity.this.findViewById(R$id.tvHomeTitle)).setText(shortVideoHome.getNickName());
            ((TextView) ShortVideoHomeActivity.this.findViewById(R$id.tvPraise)).setText(String.valueOf(shortVideoHome.getLikes()));
            ((TextView) ShortVideoHomeActivity.this.findViewById(R$id.tvFollow)).setText(String.valueOf(shortVideoHome.getFollowers()));
            ((TextView) ShortVideoHomeActivity.this.findViewById(R$id.tvFans)).setText(String.valueOf(shortVideoHome.getFans()));
            shortVideoHome.isAttention();
            ShortVideoHomeActivity.this.m5683j1(shortVideoHome.isAttention());
            ShortVideoHomeAdapter shortVideoHomeAdapter4 = ShortVideoHomeActivity.this.f25009v;
            if (!(shortVideoHomeAdapter4 != null && shortVideoHomeAdapter4.getItemCount() == 0)) {
                List<VideoHomeBean> videoList4 = shortVideoHome.getVideoList();
                if (videoList4 != null && !videoList4.isEmpty()) {
                    z = false;
                }
                if (!z || (shortVideoHomeAdapter = ShortVideoHomeActivity.this.f25009v) == null) {
                    return;
                }
                shortVideoHomeAdapter.setEmptyView(R.layout.empty_layout_short_video, (RecyclerView) ShortVideoHomeActivity.this.findViewById(R$id.rvVideos));
            }
        }
    }

    /* renamed from: W0 */
    private final void m5696W0() {
        C3182c.m15947d().m15920s(this.f25010w).m2583k(C1493w.m21634f(this)).mo2505d(new C6365a());
    }

    /* renamed from: X0 */
    private final void m5695X0() {
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("userId");
        String str = "";
        if (stringExtra == null) {
            stringExtra = str;
        }
        this.f25010w = stringExtra;
        String stringExtra2 = intent.getStringExtra("avatar");
        if (stringExtra2 == null) {
            stringExtra2 = str;
        }
        String stringExtra3 = intent.getStringExtra("userName");
        if (stringExtra3 != null) {
            str = stringExtra3;
        }
        m5683j1(intent.getIntExtra("isFollow", 0));
        ((MarqueTextView) findViewById(R$id.tvName)).setText(str);
        ((TextView) findViewById(R$id.tvHomeTitle)).setText(str);
        C1457d.C1458a c1458a = C1457d.f6844a;
        ImageView imageView = (ImageView) findViewById(R$id.ivAvatar);
        C7603l.m1981d(imageView, "ivAvatar");
        c1458a.m21749b(stringExtra2, imageView, R.drawable.icon_round);
    }

    /* renamed from: Y0 */
    private final void m5694Y0() {
        AbstractC7254h m2583k = C3182c.m15947d().m15918u(this.f25010w, this.f25011x, this.f25012y).m2583k(C1493w.m21634f(this));
        boolean z = true;
        if (this.f25011x != 1) {
            z = false;
        }
        m2583k.mo2505d(new C6366b(z));
    }

    /* renamed from: Z0 */
    private final void m5693Z0() {
        this.f25009v = new ShortVideoHomeAdapter();
        int i = R$id.rvVideos;
        ((RecyclerView) findViewById(i)).setLayoutManager(new GridLayoutManager(this, 3));
        ((RecyclerView) findViewById(i)).m24767h(new C5499u.C5501b(this).m8184c(R.color.black).m8183d(8.0f).m8181f(8.0f).m8182e(true).m8186a());
        ShortVideoHomeAdapter shortVideoHomeAdapter = this.f25009v;
        if (shortVideoHomeAdapter != null) {
            shortVideoHomeAdapter.bindToRecyclerView((RecyclerView) findViewById(i));
        }
        m5682k1();
        if (C7603l.m1984a(ApplicationC5437b.f23061h.m15538h().getUserId(), this.f25010w)) {
            ((TextView) findViewById(R$id.tvFollowTo)).setVisibility(8);
            ((TextView) findViewById(R$id.tvFocus)).setVisibility(8);
        }
        ((TextView) findViewById(R$id.tvFollowTo)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoHomeActivity.m5692a1(ShortVideoHomeActivity.this, view);
            }
        });
        int i2 = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i2)).m5264N(new AbstractC6545g() { // from class: com.limit.cache.ui.page.shortVideo.s
            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
            /* renamed from: p */
            public final void mo5216p(AbstractC6532f abstractC6532f) {
                ShortVideoHomeActivity.m5691b1(ShortVideoHomeActivity.this, abstractC6532f);
            }
        });
        ((SmartRefreshLayout) findViewById(i2)).m5265M(new AbstractC6543e() { // from class: com.limit.cache.ui.page.shortVideo.q
            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
            /* renamed from: l */
            public final void mo5225l(AbstractC6532f abstractC6532f) {
                ShortVideoHomeActivity.m5690c1(ShortVideoHomeActivity.this, abstractC6532f);
            }
        });
        ShortVideoHomeAdapter shortVideoHomeAdapter2 = this.f25009v;
        if (shortVideoHomeAdapter2 == null) {
            return;
        }
        shortVideoHomeAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.shortVideo.r
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                ShortVideoHomeActivity.m5689d1(ShortVideoHomeActivity.this, baseQuickAdapter, view, i3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public static final void m5692a1(ShortVideoHomeActivity shortVideoHomeActivity, View view) {
        C7603l.m1980e(shortVideoHomeActivity, "this$0");
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8341B(shortVideoHomeActivity);
        } else {
            shortVideoHomeActivity.m5696W0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public static final void m5691b1(ShortVideoHomeActivity shortVideoHomeActivity, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(shortVideoHomeActivity, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        shortVideoHomeActivity.f25011x = 1;
        shortVideoHomeActivity.m5694Y0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c1 */
    public static final void m5690c1(ShortVideoHomeActivity shortVideoHomeActivity, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(shortVideoHomeActivity, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        shortVideoHomeActivity.f25011x++;
        shortVideoHomeActivity.m5694Y0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d1 */
    public static final void m5689d1(ShortVideoHomeActivity shortVideoHomeActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<VideoHomeBean> data;
        String nickName;
        String avatar;
        C7603l.m1980e(shortVideoHomeActivity, "this$0");
        ArrayList arrayList = new ArrayList();
        ShortVideoHomeAdapter shortVideoHomeAdapter = shortVideoHomeActivity.f25009v;
        if (shortVideoHomeAdapter != null && (data = shortVideoHomeAdapter.getData()) != null) {
            for (VideoHomeBean videoHomeBean : data) {
                String video_id = videoHomeBean.getVideo_id();
                ShortVideoHome shortVideoHome = shortVideoHomeActivity.f25008u;
                String str = "";
                String str2 = (shortVideoHome == null || (nickName = shortVideoHome.getNickName()) == null) ? str : nickName;
                String address = videoHomeBean.getAddress();
                String str3 = address == null ? str : address;
                String video_name = videoHomeBean.getVideo_name();
                String video_time = videoHomeBean.getVideo_time();
                String video_img = videoHomeBean.getVideo_img();
                String str4 = video_img == null ? str : video_img;
                String video_path = videoHomeBean.getVideo_path();
                int is_like = videoHomeBean.is_like();
                ShortVideoHome shortVideoHome2 = shortVideoHomeActivity.f25008u;
                int isAttention = shortVideoHome2 == null ? 0 : shortVideoHome2.isAttention();
                ClickNum clickNum = videoHomeBean.getClickNum();
                ShortVideoHome shortVideoHome3 = shortVideoHomeActivity.f25008u;
                if (shortVideoHome3 != null && (avatar = shortVideoHome3.getAvatar()) != null) {
                    str = avatar;
                }
                arrayList.add(new ShortVideoBean(0, 0, 0, video_id, "", str2, str3, "", video_name, video_time, str4, video_path, is_like, isAttention, clickNum, new UserAvatar(str), true, false, false, C7603l.m1984a(ApplicationC5437b.f23061h.m15538h().getUserId(), shortVideoHomeActivity.f25010w), 7, null));
            }
        }
        C5677p.m7632n(shortVideoHomeActivity, new ShortVideoFragment(), 0, C7484o.m2193a("data", new VideoLocalBean(i, arrayList)), view, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j1 */
    public final void m5683j1(int i) {
        int i2;
        TextView textView;
        int i3;
        if (i == 1) {
            int i4 = R$id.tvFollowTo;
            ((TextView) findViewById(i4)).setBackgroundResource(R.drawable.btn_video_check);
            ((TextView) findViewById(i4)).setTextColor(C0464b.m25682b(this, R.color.white));
            i2 = R$id.tvFocus;
            ((TextView) findViewById(i2)).setBackgroundResource(R.drawable.btn_video_check);
            ((TextView) findViewById(i2)).setTextColor(C0464b.m25682b(this, R.color.white));
            textView = (TextView) findViewById(i4);
            i3 = R.string.cancel_follow;
        } else {
            int i5 = R$id.tvFollowTo;
            ((TextView) findViewById(i5)).setBackgroundResource(R.drawable.btn_video_publish);
            ((TextView) findViewById(i5)).setTextColor(C0464b.m25682b(this, R.color.black));
            i2 = R$id.tvFocus;
            ((TextView) findViewById(i2)).setBackgroundResource(R.drawable.btn_video_publish);
            ((TextView) findViewById(i2)).setTextColor(C0464b.m25682b(this, R.color.black));
            textView = (TextView) findViewById(i5);
            i3 = R.string.follow;
        }
        textView.setText(getString(i3));
        ((TextView) findViewById(i2)).setText(getString(i3));
    }

    /* renamed from: k1 */
    private final void m5682k1() {
        ((AppBarLayout) findViewById(R$id.appBarLayout)).m11437b(new AppBarLayout.AbstractC4738e() { // from class: com.limit.cache.ui.page.shortVideo.t
            @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4736c
            /* renamed from: a */
            public final void mo5214a(AppBarLayout appBarLayout, int i) {
                ShortVideoHomeActivity.m5681l1(ShortVideoHomeActivity.this, appBarLayout, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l1 */
    public static final void m5681l1(ShortVideoHomeActivity shortVideoHomeActivity, AppBarLayout appBarLayout, int i) {
        C7603l.m1980e(shortVideoHomeActivity, "this$0");
        C7603l.m1980e(appBarLayout, "appBarLayout");
        float abs = Math.abs(i * 1.0f) / appBarLayout.getTotalScrollRange();
        if (abs <= 0.8d) {
            ((TextView) shortVideoHomeActivity.findViewById(R$id.tvHomeTitle)).setVisibility(8);
            ((TextView) shortVideoHomeActivity.findViewById(R$id.tvFocus)).setVisibility(8);
            return;
        }
        int i2 = R$id.tvHomeTitle;
        ((TextView) shortVideoHomeActivity.findViewById(i2)).setVisibility(0);
        if (!C7603l.m1984a(ApplicationC5437b.f23061h.m15538h().getUserId(), shortVideoHomeActivity.f25010w)) {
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
        C5160h.m9301q0(this).m9315j0(false).m9311l0((Toolbar) findViewById(R$id.toolbar)).m9355E();
        C8162c.m177c().m164p(this);
        m5695X0();
        m5693Z0();
        m5694Y0();
    }

    @AbstractC8178m
    public final void onHomeLikeEvent(ShortVideoHomeEvent shortVideoHomeEvent) {
        List<VideoHomeBean> data;
        int m2090q;
        List<VideoHomeBean> data2;
        C7603l.m1980e(shortVideoHomeEvent, "event");
        ShortVideoHomeAdapter shortVideoHomeAdapter = this.f25009v;
        int i = 0;
        if (shortVideoHomeAdapter != null && (data2 = shortVideoHomeAdapter.getData()) != null) {
            int i2 = 0;
            for (Object obj : data2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    C7512l.m2091p();
                }
                VideoHomeBean videoHomeBean = (VideoHomeBean) obj;
                if (C7603l.m1984a(shortVideoHomeEvent.getVideoId(), videoHomeBean.getVideo_id())) {
                    videoHomeBean.set_like(shortVideoHomeEvent.is_like());
                    ClickNum clickNum = videoHomeBean.getClickNum();
                    if (clickNum != null) {
                        clickNum.setLike(shortVideoHomeEvent.getLikeCount());
                    }
                    ClickNum clickNum2 = videoHomeBean.getClickNum();
                    if (clickNum2 != null) {
                        clickNum2.setComment(shortVideoHomeEvent.getComment());
                    }
                    ShortVideoHomeAdapter shortVideoHomeAdapter2 = this.f25009v;
                    if (shortVideoHomeAdapter2 != null) {
                        shortVideoHomeAdapter2.notifyDataSetChanged();
                    }
                }
                i2 = i3;
            }
        }
        TextView textView = (TextView) findViewById(R$id.tvPraise);
        ShortVideoHomeAdapter shortVideoHomeAdapter3 = this.f25009v;
        Integer num = null;
        if (shortVideoHomeAdapter3 != null && (data = shortVideoHomeAdapter3.getData()) != null) {
            m2090q = C7513m.m2090q(data, 10);
            ArrayList<Integer> arrayList = new ArrayList(m2090q);
            for (VideoHomeBean videoHomeBean2 : data) {
                ClickNum clickNum3 = videoHomeBean2.getClickNum();
                arrayList.add(clickNum3 == null ? null : Integer.valueOf(clickNum3.getLike()));
            }
            for (Integer num2 : arrayList) {
                C7603l.m1982c(num2);
                i += num2.intValue() * 1;
            }
            num = Integer.valueOf(i);
        }
        textView.setText(String.valueOf(num));
    }
}
