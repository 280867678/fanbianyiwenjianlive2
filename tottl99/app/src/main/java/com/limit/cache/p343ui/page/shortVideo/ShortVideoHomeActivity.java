package com.limit.cache.p343ui.page.shortVideo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.C0453b;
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
import com.bumptech.glide.load.p281q.p282d.C3761i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.gyf.immersionbar.C5062h;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.ShortVideoHomeAdapter;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5371r;
import com.limit.cache.p341h.C5508k;
import com.limit.shortvideo.p348dc.ActionStatus;
import com.limit.shortvideo.p348dc.PersonFollowEvent;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6174e;
import com.scwang.smart.refresh.layout.p355d.AbstractC6176g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p242k.p243a.p244e.AbstractC3141d;
import p063c.p242k.p243a.p244e.C3140c;
import p393d.p394a.AbstractC6885h;
import p423f.C7115o;
import p423f.p427s.C7143l;
import p423f.p427s.C7144m;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoHomeActivity */
/* loaded from: classes.dex */
public final class ShortVideoHomeActivity extends BaseActivity {

    /* renamed from: u */
    private ShortVideoHome f22186u;

    /* renamed from: v */
    private ShortVideoHomeAdapter f22187v;

    /* renamed from: w */
    private String f22188w = "";

    /* renamed from: x */
    private int f22189x = 1;

    /* renamed from: y */
    private int f22190y = 21;

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoHomeActivity$a */
    /* loaded from: classes.dex */
    public static final class C6036a extends AbstractC3141d<ActionStatus> {
        C6036a() {
            super(ShortVideoHomeActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(ActionStatus actionStatus) {
            TextView textView;
            int parseInt;
            C7234l.m30617e(actionStatus, "status");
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
            ShortVideoHomeActivity.this.m26453Z0(actionStatus.getStatus());
            C7759c.m32683c().mo26425l(new PersonFollowEvent(ShortVideoHomeActivity.this.f22188w, actionStatus.getStatus()));
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoHomeActivity$b */
    /* loaded from: classes.dex */
    public static final class C6037b extends AbstractC3141d<ShortVideoHome> {
        C6037b(boolean z) {
            super(ShortVideoHomeActivity.this, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
            ShortVideoHomeAdapter shortVideoHomeAdapter;
            ShortVideoHomeActivity shortVideoHomeActivity = ShortVideoHomeActivity.this;
            int i = R$id.mRefresh;
            ((SmartRefreshLayout) shortVideoHomeActivity.findViewById(i)).mo22393w();
            ((SmartRefreshLayout) ShortVideoHomeActivity.this.findViewById(i)).mo22382r();
            ShortVideoHomeAdapter shortVideoHomeAdapter2 = ShortVideoHomeActivity.this.f22187v;
            boolean z = false;
            if (shortVideoHomeAdapter2 != null && shortVideoHomeAdapter2.getItemCount() == 0) {
                z = true;
            }
            if (z || (shortVideoHomeAdapter = ShortVideoHomeActivity.this.f22187v) == null) {
                return;
            }
            shortVideoHomeAdapter.setEmptyView(R.layout.empty_layout_short_video, (RecyclerView) ShortVideoHomeActivity.this.findViewById(R$id.rvVideos));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(ShortVideoHome shortVideoHome) {
            ShortVideoHomeAdapter shortVideoHomeAdapter;
            C7234l.m30617e(shortVideoHome, "bean");
            boolean z = true;
            if (ShortVideoHomeActivity.this.f22189x == 1) {
                ((SmartRefreshLayout) ShortVideoHomeActivity.this.findViewById(R$id.mRefresh)).mo22393w();
                ShortVideoHomeAdapter shortVideoHomeAdapter2 = ShortVideoHomeActivity.this.f22187v;
                if (shortVideoHomeAdapter2 != null) {
                    List<VideoHomeBean> videoList = shortVideoHome.getVideoList();
                    if (videoList == null) {
                        videoList = new ArrayList<>();
                    }
                    shortVideoHomeAdapter2.setNewData(videoList);
                }
            } else {
                ((SmartRefreshLayout) ShortVideoHomeActivity.this.findViewById(R$id.mRefresh)).mo22382r();
                ShortVideoHomeAdapter shortVideoHomeAdapter3 = ShortVideoHomeActivity.this.f22187v;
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
            if (videoList3.size() < ShortVideoHomeActivity.this.f22190y) {
                ((SmartRefreshLayout) ShortVideoHomeActivity.this.findViewById(R$id.mRefresh)).mo22392v();
            }
            if (!C7234l.m30613a(ApplicationC5319b.f20658h.mo12205h().getUserId(), ShortVideoHomeActivity.this.f22188w)) {
                ((TextView) ShortVideoHomeActivity.this.findViewById(R$id.tvFollowTo)).setVisibility(0);
            }
            C1427c.C1428a c1428a = C1427c.f6839a;
            String avatar = shortVideoHome.getAvatar();
            if (avatar == null) {
                avatar = "";
            }
            ImageView imageView = (ImageView) ShortVideoHomeActivity.this.findViewById(R$id.ivAvatar);
            C7234l.m30616d(imageView, "ivAvatar");
            c1428a.mo6738b(avatar, imageView, R.mipmap.icon_round);
            c1428a.mo6739c((ImageView) ShortVideoHomeActivity.this.findViewById(R$id.ivCover), shortVideoHome.getCover_picture(), R.drawable.short_video_top_bg, new C3761i());
            ShortVideoHomeActivity.this.f22186u = shortVideoHome;
            ((MarqueTextView) ShortVideoHomeActivity.this.findViewById(R$id.tvName)).setText(shortVideoHome.getNickName());
            ((TextView) ShortVideoHomeActivity.this.findViewById(R$id.tvHomeTitle)).setText(shortVideoHome.getNickName());
            ((TextView) ShortVideoHomeActivity.this.findViewById(R$id.tvPraise)).setText(String.valueOf(shortVideoHome.getLikes()));
            ((TextView) ShortVideoHomeActivity.this.findViewById(R$id.tvFollow)).setText(String.valueOf(shortVideoHome.getFollowers()));
            ((TextView) ShortVideoHomeActivity.this.findViewById(R$id.tvFans)).setText(String.valueOf(shortVideoHome.getFans()));
            shortVideoHome.isAttention();
            ShortVideoHomeActivity.this.m26453Z0(shortVideoHome.isAttention());
            ShortVideoHomeAdapter shortVideoHomeAdapter4 = ShortVideoHomeActivity.this.f22187v;
            if (!(shortVideoHomeAdapter4 != null && shortVideoHomeAdapter4.getItemCount() == 0)) {
                List<VideoHomeBean> videoList4 = shortVideoHome.getVideoList();
                if (videoList4 != null && !videoList4.isEmpty()) {
                    z = false;
                }
                if (!z || (shortVideoHomeAdapter = ShortVideoHomeActivity.this.f22187v) == null) {
                    return;
                }
                shortVideoHomeAdapter.setEmptyView(R.layout.empty_layout_short_video, (RecyclerView) ShortVideoHomeActivity.this.findViewById(R$id.rvVideos));
            }
        }
    }

    /* renamed from: M0 */
    private final void m26440M0() {
        C3140c.m14823c().mo10592m(this.f22188w).mo24599k(C1459v.m7424f(this)).mo24598d(new C6036a());
    }

    /* renamed from: N0 */
    private final void m26441N0() {
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("userId");
        String str = "";
        if (stringExtra == null) {
            stringExtra = str;
        }
        this.f22188w = stringExtra;
        String stringExtra2 = intent.getStringExtra("avatar");
        if (stringExtra2 == null) {
            stringExtra2 = str;
        }
        String stringExtra3 = intent.getStringExtra("userName");
        if (stringExtra3 != null) {
            str = stringExtra3;
        }
        m26453Z0(intent.getIntExtra("isFollow", 0));
        ((MarqueTextView) findViewById(R$id.tvName)).setText(str);
        ((TextView) findViewById(R$id.tvHomeTitle)).setText(str);
        C1427c.C1428a c1428a = C1427c.f6839a;
        ImageView imageView = (ImageView) findViewById(R$id.ivAvatar);
        C7234l.m30616d(imageView, "ivAvatar");
        c1428a.mo6738b(stringExtra2, imageView, R.mipmap.icon_round);
    }

    /* renamed from: O0 */
    private final void m26442O0() {
        AbstractC6885h mo24599k = C3140c.m14823c().mo10593n(this.f22188w, this.f22189x, this.f22190y).mo24599k(C1459v.m7424f(this));
        boolean z = true;
        if (this.f22189x != 1) {
            z = false;
        }
        mo24599k.mo24598d(new C6037b(z));
    }

    /* renamed from: P0 */
    private final void m26443P0() {
        this.f22187v = new ShortVideoHomeAdapter();
        int i = R$id.rvVideos;
        ((RecyclerView) findViewById(i)).setLayoutManager(new GridLayoutManager(this, 3));
        ((RecyclerView) findViewById(i)).mo3835h(new C5371r.C5373b(this).mo20849c(R.color.black).mo20850d(8.0f).mo20852f(8.0f).mo20851e(true).mo20847a());
        ShortVideoHomeAdapter shortVideoHomeAdapter = this.f22187v;
        if (shortVideoHomeAdapter != null) {
            shortVideoHomeAdapter.bindToRecyclerView((RecyclerView) findViewById(i));
        }
        m26454a1();
        if (C7234l.m30613a(ApplicationC5319b.f20658h.mo12205h().getUserId(), this.f22188w)) {
            ((TextView) findViewById(R$id.tvFollowTo)).setVisibility(8);
            ((TextView) findViewById(R$id.tvFocus)).setVisibility(8);
        }
        ((TextView) findViewById(R$id.tvFollowTo)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoHomeActivity.m26444Q0(ShortVideoHomeActivity.this, view);
            }
        });
        int i2 = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i2)).mo22355N(new AbstractC6176g() { // from class: com.limit.cache.ui.page.shortVideo.k
            @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
            /* renamed from: g */
            public final void mo20900g(AbstractC6163f abstractC6163f) {
                ShortVideoHomeActivity.m26445R0(ShortVideoHomeActivity.this, abstractC6163f);
            }
        });
        ((SmartRefreshLayout) findViewById(i2)).mo22354M(new AbstractC6174e() { // from class: com.limit.cache.ui.page.shortVideo.i
            @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
            /* renamed from: p */
            public final void mo20881p(AbstractC6163f abstractC6163f) {
                ShortVideoHomeActivity.m26446S0(ShortVideoHomeActivity.this, abstractC6163f);
            }
        });
        ShortVideoHomeAdapter shortVideoHomeAdapter2 = this.f22187v;
        if (shortVideoHomeAdapter2 == null) {
            return;
        }
        shortVideoHomeAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.shortVideo.j
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                ShortVideoHomeActivity.m26447T0(ShortVideoHomeActivity.this, baseQuickAdapter, view, i3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public static final void m26444Q0(ShortVideoHomeActivity shortVideoHomeActivity, View view) {
        C7234l.m30617e(shortVideoHomeActivity, "this$0");
        if (ApplicationC5319b.f20658h.mo12209l()) {
            C5352i.m23845w(shortVideoHomeActivity);
        } else {
            shortVideoHomeActivity.m26440M0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m26445R0(ShortVideoHomeActivity shortVideoHomeActivity, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(shortVideoHomeActivity, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        shortVideoHomeActivity.f22189x = 1;
        shortVideoHomeActivity.m26442O0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S0 */
    public static final void m26446S0(ShortVideoHomeActivity shortVideoHomeActivity, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(shortVideoHomeActivity, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        shortVideoHomeActivity.f22189x++;
        shortVideoHomeActivity.m26442O0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public static final void m26447T0(ShortVideoHomeActivity shortVideoHomeActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<VideoHomeBean> data;
        String nickName;
        String avatar;
        String avatar2;
        C7234l.m30617e(shortVideoHomeActivity, "this$0");
        ArrayList arrayList = new ArrayList();
        ShortVideoHomeAdapter shortVideoHomeAdapter = shortVideoHomeActivity.f22187v;
        if (shortVideoHomeAdapter != null && (data = shortVideoHomeAdapter.getData()) != null) {
            for (VideoHomeBean videoHomeBean : data) {
                String video_id = videoHomeBean.getVideo_id();
                ShortVideoHome shortVideoHome = shortVideoHomeActivity.f22186u;
                String str = (shortVideoHome == null || (nickName = shortVideoHome.getNickName()) == null) ? "" : nickName;
                String address = videoHomeBean.getAddress();
                String str2 = address == null ? "" : address;
                String video_name = videoHomeBean.getVideo_name();
                String video_time = videoHomeBean.getVideo_time();
                String video_img = videoHomeBean.getVideo_img();
                String str3 = video_img == null ? "" : video_img;
                String video_path = videoHomeBean.getVideo_path();
                int is_like = videoHomeBean.is_like();
                ShortVideoHome shortVideoHome2 = shortVideoHomeActivity.f22186u;
                int isAttention = shortVideoHome2 == null ? 0 : shortVideoHome2.isAttention();
                ClickNum clickNum = videoHomeBean.getClickNum();
                ShortVideoHome shortVideoHome3 = shortVideoHomeActivity.f22186u;
                if (shortVideoHome3 == null || (avatar = shortVideoHome3.getAvatar()) == null) {
                    avatar = "";
                }
                UserAvatar userAvatar = new UserAvatar(avatar);
                ShortVideoHome shortVideoHome4 = shortVideoHomeActivity.f22186u;
                arrayList.add(new ShortVideoBean(0, 0, 0, video_id, "", str, str2, "", video_name, video_time, str3, video_path, is_like, isAttention, clickNum, userAvatar, (shortVideoHome4 == null || (avatar2 = shortVideoHome4.getAvatar()) == null) ? "" : avatar2, true, false, false, C7234l.m30613a(ApplicationC5319b.f20658h.mo12205h().getUserId(), shortVideoHomeActivity.f22188w), 7, null));
            }
        }
        C5508k.m24464n(shortVideoHomeActivity, new ShortVideoFragment(), 0, C7115o.m30394a("data", new VideoLocalBean(i, arrayList)), view, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z0 */
    public final void m26453Z0(int i) {
        int i2;
        TextView textView;
        int i3;
        if (i == 1) {
            int i4 = R$id.tvFollowTo;
            ((TextView) findViewById(i4)).setBackgroundResource(R.drawable.btn_video_check);
            ((TextView) findViewById(i4)).setTextColor(C0453b.m2466b(this, R.color.white));
            i2 = R$id.tvFocus;
            ((TextView) findViewById(i2)).setBackgroundResource(R.drawable.btn_video_check);
            ((TextView) findViewById(i2)).setTextColor(C0453b.m2466b(this, R.color.white));
            textView = (TextView) findViewById(i4);
            i3 = R.string.cancel_follow;
        } else {
            int i5 = R$id.tvFollowTo;
            ((TextView) findViewById(i5)).setBackgroundResource(R.drawable.btn_video_publish);
            ((TextView) findViewById(i5)).setTextColor(C0453b.m2466b(this, R.color.black));
            i2 = R$id.tvFocus;
            ((TextView) findViewById(i2)).setBackgroundResource(R.drawable.btn_video_publish);
            ((TextView) findViewById(i2)).setTextColor(C0453b.m2466b(this, R.color.black));
            textView = (TextView) findViewById(i5);
            i3 = R.string.follow;
        }
        textView.setText(getString(i3));
        ((TextView) findViewById(i2)).setText(getString(i3));
    }

    /* renamed from: a1 */
    private final void m26454a1() {
        ((AppBarLayout) findViewById(R$id.appBarLayout)).mo16119b(new AppBarLayout.AbstractC4643e() { // from class: com.limit.cache.ui.page.shortVideo.l
            @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4641c
            /* renamed from: a */
            public final void mo16199a(AppBarLayout appBarLayout, int i) {
                ShortVideoHomeActivity.m26455b1(ShortVideoHomeActivity.this, appBarLayout, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public static final void m26455b1(ShortVideoHomeActivity shortVideoHomeActivity, AppBarLayout appBarLayout, int i) {
        C7234l.m30617e(shortVideoHomeActivity, "this$0");
        C7234l.m30617e(appBarLayout, "appBarLayout");
        float abs = Math.abs(i * 1.0f) / appBarLayout.getTotalScrollRange();
        if (abs <= 0.8d) {
            ((TextView) shortVideoHomeActivity.findViewById(R$id.tvHomeTitle)).setVisibility(8);
            ((TextView) shortVideoHomeActivity.findViewById(R$id.tvFocus)).setVisibility(8);
            return;
        }
        int i2 = R$id.tvHomeTitle;
        ((TextView) shortVideoHomeActivity.findViewById(i2)).setVisibility(0);
        if (!C7234l.m30613a(ApplicationC5319b.f20658h.mo12205h().getUserId(), shortVideoHomeActivity.f22188w)) {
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
        C5062h.m22686q0(this).mo18449j0(false).mo18451l0((Toolbar) findViewById(R$id.toolbar)).mo18432E();
        C7759c.m32683c().mo26426p(this);
        m26441N0();
        m26443P0();
        m26442O0();
    }

    @AbstractC7775m
    public final void onHomeLikeEvent(ShortVideoHomeEvent shortVideoHomeEvent) {
        List<VideoHomeBean> data;
        int m30495p;
        List<VideoHomeBean> data2;
        C7234l.m30617e(shortVideoHomeEvent, "event");
        ShortVideoHomeAdapter shortVideoHomeAdapter = this.f22187v;
        int i = 0;
        if (shortVideoHomeAdapter != null && (data2 = shortVideoHomeAdapter.getData()) != null) {
            int i2 = 0;
            for (Object obj : data2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    C7143l.m30494o();
                }
                VideoHomeBean videoHomeBean = (VideoHomeBean) obj;
                if (C7234l.m30613a(shortVideoHomeEvent.getVideoId(), videoHomeBean.getVideo_id())) {
                    videoHomeBean.set_like(shortVideoHomeEvent.is_like());
                    ClickNum clickNum = videoHomeBean.getClickNum();
                    if (clickNum != null) {
                        clickNum.setLike(shortVideoHomeEvent.getLikeCount());
                    }
                    ClickNum clickNum2 = videoHomeBean.getClickNum();
                    if (clickNum2 != null) {
                        clickNum2.setComment(shortVideoHomeEvent.getComment());
                    }
                    ShortVideoHomeAdapter shortVideoHomeAdapter2 = this.f22187v;
                    if (shortVideoHomeAdapter2 != null) {
                        shortVideoHomeAdapter2.notifyDataSetChanged();
                    }
                }
                i2 = i3;
            }
        }
        TextView textView = (TextView) findViewById(R$id.tvPraise);
        ShortVideoHomeAdapter shortVideoHomeAdapter3 = this.f22187v;
        Integer num = null;
        if (shortVideoHomeAdapter3 != null && (data = shortVideoHomeAdapter3.getData()) != null) {
            m30495p = C7144m.m30495p(data, 10);
            ArrayList<Integer> arrayList = new ArrayList(m30495p);
            for (VideoHomeBean videoHomeBean2 : data) {
                ClickNum clickNum3 = videoHomeBean2.getClickNum();
                arrayList.add(clickNum3 == null ? null : Integer.valueOf(clickNum3.getLike()));
            }
            for (Integer num2 : arrayList) {
                C7234l.m30615c(num2);
                i += num2.intValue() * 1;
            }
            num = Integer.valueOf(i);
        }
        textView.setText(String.valueOf(num));
    }
}
