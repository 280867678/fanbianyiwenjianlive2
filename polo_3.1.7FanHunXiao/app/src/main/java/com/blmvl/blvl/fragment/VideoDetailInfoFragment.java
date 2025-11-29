package com.blmvl.blvl.fragment;

import android.content.Context;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.support.transition.Transition;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.HomePageActivity;
import com.blmvl.blvl.activity.TagVideoActivity;
import com.blmvl.blvl.activity.VideoCollectDetailActivity;
import com.blmvl.blvl.adapter.VideoSetAdapter;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.blmvl.blvl.bean.VideoDetailBean;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.fragment.VideoDetailInfoFragment;
import com.comod.baselib.bean.AdBannerBean;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.util.SpacesItemDecoration;
import com.comod.baselib.view.CustomTextView;
import com.comod.baselib.view.banner.XBanner;
import com.comod.baselib.view.flow.AutoFlowLayout;
import com.cooltechworks.views.shimmer.ShimmerRecyclerView;
import com.lzy.okgo.model.HttpParams;
import com.makeramen.roundedimageview.RoundedImageView;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p107e.VideoMidCoverVHDelegate;
import p067e.p103c.p104a.p108f.VideoShareDialog;
import p067e.p103c.p104a.p110h.CommonCallback;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomAdBannerUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.RecyclerViewHelper;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ApiUrlUtil;
import p067e.p130f.p131a.p135d.C4326m;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ListUtil;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p131a.p135d.WordUtil;
import p067e.p130f.p131a.p136e.p142d.FlowAdapter;
import p522h.p523a.p524a.EventBus;
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class VideoDetailInfoFragment extends AbsLazyFragment {

    /* renamed from: A */
    public View f1386A;

    /* renamed from: B */
    public ImageView f1387B;

    /* renamed from: C */
    public TextView f1388C;

    /* renamed from: e */
    public TextView f1389e;

    /* renamed from: f */
    public TextView f1390f;

    /* renamed from: g */
    public XBanner f1391g;

    /* renamed from: h */
    public LinearLayout f1392h;

    /* renamed from: i */
    public ImageView f1393i;

    /* renamed from: j */
    public CustomTextView f1394j;

    /* renamed from: k */
    public LinearLayout f1395k;

    /* renamed from: l */
    public int f1396l;

    /* renamed from: m */
    public RecyclerViewHelper f1397m;

    /* renamed from: n */
    public AutoFlowLayout<String> f1398n;

    /* renamed from: o */
    public VideoBean f1399o;

    /* renamed from: p */
    public AppBarLayout f1400p;

    /* renamed from: q */
    public ShimmerRecyclerView f1401q;

    /* renamed from: r */
    public CoordinatorLayout f1402r;

    /* renamed from: s */
    public ProgressBar f1403s;

    /* renamed from: t */
    public RoundedImageView f1404t;

    /* renamed from: u */
    public TextView f1405u;

    /* renamed from: v */
    public TextView f1406v;

    /* renamed from: w */
    public TextView f1407w;

    /* renamed from: x */
    public LinearLayout f1408x;

    /* renamed from: y */
    public RecyclerView f1409y;

    /* renamed from: z */
    public VideoSetAdapter f1410z;

    /* renamed from: com.blmvl.blvl.fragment.VideoDetailInfoFragment$a */
    /* loaded from: classes.dex */
    public class C0787a extends CommonCallback<Integer> {
        public C0787a() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9799a(Integer num) {
            VideoDetailInfoFragment.this.f1399o.getUser().setIs_attention(num.intValue());
            VideoDetailInfoFragment.this.m20253b(num.intValue());
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.VideoDetailInfoFragment$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0788b implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ VideoCollectInfoBean f1412b;

        public View$OnClickListenerC0788b(VideoCollectInfoBean videoCollectInfoBean) {
            this.f1412b = videoCollectInfoBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoCollectDetailActivity.m20749a(VideoDetailInfoFragment.this.getContext(), this.f1412b.getId());
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.VideoDetailInfoFragment$c */
    /* loaded from: classes.dex */
    public class C0789c extends FlowAdapter<String> {

        /* renamed from: b */
        public final /* synthetic */ List f1414b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0789c(List list, List list2) {
            super(list);
            this.f1414b = list2;
        }

        @Override // p067e.p130f.p131a.p136e.p142d.FlowAdapter
        /* renamed from: a */
        public View mo9017a(int i) {
            try {
                if (!TextUtils.isEmpty(((String) this.f1414b.get(i)).trim())) {
                    View inflate = LayoutInflater.from(VideoDetailInfoFragment.this.getContext()).inflate(R.layout.item_video_detail_tag, (ViewGroup) null, false);
                    ((TextView) inflate.findViewById(R.id.text_tag)).setText(String.format("%s", ((String) this.f1414b.get(i)).trim()));
                    return inflate;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return new View(VideoDetailInfoFragment.this.getContext());
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.VideoDetailInfoFragment$d */
    /* loaded from: classes.dex */
    public class C0790d extends RecyclerViewHelper<VideoBean> {
        public C0790d(Context context, View view) {
            super(context, view);
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: a */
        public List<VideoBean> mo9379a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return JSON.parseArray(JSON.parseObject(str).getString(LitePalParser.NODE_LIST), VideoBean.class);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return new ArrayList();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public VHDelegateImpl<VideoBean> mo9376b(int i) {
            return new VideoMidCoverVHDelegate();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: c */
        public int mo9374c() {
            return R.layout.item_video_mid_video_default;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: p */
        public String mo9357p() {
            return "getRecVideoList";
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: s */
        public boolean mo9354s() {
            return true;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public String mo9377b() {
            return ApiUrlUtil.m9219a("/api/mvnew/detailRecommend");
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: a */
        public void mo9381a(HttpParams httpParams) {
            super.mo9381a(httpParams);
            if (ObjUtil.m9224a(VideoDetailInfoFragment.this.f1399o)) {
                httpParams.put(Transition.MATCH_ID_STR, VideoDetailInfoFragment.this.f1399o.getId(), new boolean[0]);
            }
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.VideoDetailInfoFragment$e */
    /* loaded from: classes.dex */
    public class C0791e extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ int f1417a;

        public C0791e(int i) {
            this.f1417a = i;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9104a(str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            VideoDetailInfoFragment.this.m20245c(this.f1417a);
            VideoDetailInfoFragment.this.f1399o.setIs_like(this.f1417a);
            if (this.f1417a == 1) {
                VideoDetailInfoFragment.this.f1396l++;
            } else {
                VideoDetailInfoFragment videoDetailInfoFragment = VideoDetailInfoFragment.this;
                videoDetailInfoFragment.f1396l = Math.max(videoDetailInfoFragment.f1396l - 1, 0);
            }
            VideoDetailInfoFragment.this.m20234x();
        }
    }

    /* renamed from: A */
    public final void m20262A() {
        try {
            this.f1401q.scrollToPosition(0);
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) this.f1400p.getLayoutParams()).getBehavior();
            if (behavior instanceof AppBarLayout.Behavior) {
                AppBarLayout.Behavior behavior2 = (AppBarLayout.Behavior) behavior;
                if (behavior2.getTopAndBottomOffset() != 0) {
                    behavior2.setTopAndBottomOffset(0);
                    this.f1400p.setExpanded(true, true);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: D */
    public final void m20261D() {
        try {
            if (this.f1399o != null) {
                C4326m.m9108a(getContext(), new VideoShareDialog((Context) Objects.requireNonNull(getContext()), this.f1399o.getTitle(), this.f1399o.getCover_thumb_url()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    public /* synthetic */ void m20239d(View view) {
        m20236v();
    }

    /* renamed from: e */
    public /* synthetic */ void m20238e(View view) {
        m20235w();
    }

    /* renamed from: f */
    public /* synthetic */ void m20237f(View view) {
        m20261D();
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        m20244c(view);
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (ObjUtil.m9224a(this.f1397m)) {
            this.f1397m.m9392C();
        }
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (this.f1399o != null && this.f1399o.getUser() != null && this.f1399o.getUser().getUid() == followEvent.getToUid()) {
                m20246b(this.f1399o.getUser().getUid() == AppUser.getInstance().getUser().getUid(), followEvent.getIsAttention());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_video_detail;
    }

    /* renamed from: v */
    public final void m20236v() {
        VideoBean videoBean = this.f1399o;
        if (videoBean != null && videoBean.getUser() != null) {
            HttpUtil.m9783a(this.f1399o.getUser().getUid(), new C0787a());
        }
    }

    /* renamed from: w */
    public final void m20235w() {
        if (ObjUtil.m9224a(this.f1399o)) {
            int i = 0;
            if (this.f1399o.getIs_like() == 0) {
                i = 1;
            }
            m20260a(i);
        }
    }

    /* renamed from: x */
    public final void m20234x() {
        this.f1394j.setText(String.format("%s", NumberUtil.m9067a(this.f1396l, 1)));
    }

    /* renamed from: a */
    public final void m20257a(VideoDetailBean videoDetailBean) {
        List<AdBannerBean> ads = videoDetailBean.getAds();
        if (ListUtil.m9075b(ads)) {
            this.f1391g.setVisibility(0);
            CustomAdBannerUtil.m9489a(getContext(), this.f1391g, R.layout.xbanner_item_normal, ads);
            return;
        }
        this.f1391g.setVisibility(8);
    }

    /* renamed from: b */
    public final void m20250b(VideoDetailBean videoDetailBean) {
        List<VideoBean> topic_mv = videoDetailBean.getTopic_mv();
        if (ListUtil.m9075b(topic_mv)) {
            this.f1408x.setVisibility(0);
            this.f1409y.setVisibility(0);
            this.f1410z.refreshAddItems(topic_mv);
            if (ObjUtil.m9224a(videoDetailBean.getTopic())) {
                VideoCollectInfoBean topic = videoDetailBean.getTopic();
                this.f1407w.setText(CustomWordUtil.m9461b(topic.getTitle()));
                this.f1408x.setOnClickListener(new View$OnClickListenerC0788b(topic));
                return;
            }
            return;
        }
        this.f1408x.setVisibility(8);
        this.f1409y.setVisibility(8);
    }

    /* renamed from: c */
    public final void m20244c(View view) {
        this.f1402r = (CoordinatorLayout) view.findViewById(R.id.layout_video_info);
        this.f1403s = (ProgressBar) view.findViewById(R.id.loading);
        this.f1403s.setVisibility(0);
        this.f1402r.setVisibility(8);
        this.f1389e = (TextView) view.findViewById(R.id.tv_title);
        this.f1390f = (TextView) view.findViewById(R.id.tv_play_num);
        this.f1392h = (LinearLayout) view.findViewById(R.id.layout_share);
        this.f1393i = (ImageView) view.findViewById(R.id.img_like);
        this.f1394j = (CustomTextView) view.findViewById(R.id.tv_like_num);
        this.f1395k = (LinearLayout) view.findViewById(R.id.layout_like);
        this.f1398n = (AutoFlowLayout) view.findViewById(R.id.layout_tags);
        this.f1391g = (XBanner) view.findViewById(R.id.banner);
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) view.findViewById(R.id.collapsingToolbarLayout);
        this.f1400p = (AppBarLayout) view.findViewById(R.id.appBarLayout);
        this.f1401q = (ShimmerRecyclerView) view.findViewById(R.id.recyclerView);
        this.f1404t = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f1405u = (TextView) view.findViewById(R.id.tv_name);
        this.f1406v = (TextView) view.findViewById(R.id.tv_signature);
        this.f1387B = (ImageView) view.findViewById(R.id.img_add);
        this.f1388C = (TextView) view.findViewById(R.id.tv_follow);
        this.f1386A = view.findViewById(R.id.btn_follow);
        this.f1386A.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoDetailInfoFragment.this.m20239d(view2);
            }
        });
        CustomAdBannerUtil.m9484d(getContext(), this.f1391g);
        this.f1395k.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoDetailInfoFragment.this.m20238e(view2);
            }
        });
        this.f1392h.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoDetailInfoFragment.this.m20237f(view2);
            }
        });
        this.f1407w = (TextView) view.findViewById(R.id.tv_set_title);
        this.f1408x = (LinearLayout) view.findViewById(R.id.layout_set_info);
        this.f1409y = (RecyclerView) view.findViewById(R.id.setRecyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(0);
        this.f1409y.setLayoutManager(linearLayoutManager);
        this.f1409y.setHasFixedSize(true);
        this.f1409y.addItemDecoration(new SpacesItemDecoration(DpUtil.m9101a((Context) Objects.requireNonNull(getContext()), 10)));
        this.f1410z = new VideoSetAdapter();
        this.f1409y.setAdapter(this.f1410z);
        m20252b(view);
        EventBus.m309d().m310c(this);
    }

    /* renamed from: a */
    public final void m20258a(VideoBean videoBean) {
        try {
            boolean z = true;
            this.f1389e.setText(String.format("%s", WordUtil.m9084a(videoBean.getTitle())));
            this.f1390f.setText(String.format("%s次播放", NumberUtil.m9067a(videoBean.getRating(), 1)));
            this.f1396l = videoBean.getLike();
            m20234x();
            m20245c(videoBean.getIs_like());
            if (ObjUtil.m9224a(videoBean.getUser())) {
                final UserBean user = videoBean.getUser();
                ImgLoader.m9428a(WordUtil.m9084a(user.getAvatar_url()), this.f1404t);
                this.f1405u.setText(WordUtil.m9084a(user.getNickname()));
                this.f1406v.setText(CustomWordUtil.m9461b(user.getPerson_signnatrue()));
                this.f1404t.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.k0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoDetailInfoFragment.this.m20259a(user, view);
                    }
                });
                this.f1405u.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.l0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoDetailInfoFragment.this.m20251b(user, view);
                    }
                });
                this.f1406v.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.f0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoDetailInfoFragment.this.m20243c(user, view);
                    }
                });
                if (user.getUid() != AppUser.getInstance().getUser().getUid()) {
                    z = false;
                }
                m20246b(z, user.getIs_attention());
            }
            if (ListUtil.m9075b(videoBean.getTags_list())) {
                this.f1398n.setVisibility(0);
                List<String> tags_list = videoBean.getTags_list();
                m20247b(tags_list.subList(0, Math.min(5, tags_list.size())));
            } else {
                this.f1398n.setVisibility(8);
            }
            if (ObjUtil.m9224a(this.f1397m)) {
                this.f1397m.m9390E();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m20251b(UserBean userBean, View view) {
        HomePageActivity.m21102a(getContext(), userBean.getUid());
    }

    /* renamed from: b */
    public final void m20246b(boolean z, int i) {
        if (z) {
            this.f1386A.setVisibility(8);
        } else {
            m20253b(i);
        }
    }

    /* renamed from: b */
    public final void m20253b(int i) {
        if (i == 1) {
            this.f1386A.setVisibility(0);
            this.f1386A.setSelected(true);
            this.f1387B.setVisibility(8);
            this.f1388C.setText(CustomWordUtil.m9463a((int) R.string.following));
            this.f1388C.setTextColor(getContext().getResources().getColor(R.color.color_b4));
            return;
        }
        this.f1386A.setVisibility(0);
        this.f1386A.setSelected(false);
        this.f1387B.setVisibility(0);
        this.f1388C.setText(CustomWordUtil.m9463a((int) R.string.follow));
        this.f1388C.setTextColor(getContext().getResources().getColor(R.color.black));
    }

    /* renamed from: b */
    public final void m20247b(final List<String> list) {
        try {
            this.f1398n.m20028a();
            this.f1398n.setAdapter(new C0789c(list, list));
            this.f1398n.setOnItemClickListener(new AutoFlowLayout.AbstractC0912c() { // from class: e.c.a.g.i0
                @Override // com.comod.baselib.view.flow.AutoFlowLayout.AbstractC0912c
                /* renamed from: a */
                public final void mo9803a(int i, View view) {
                    VideoDetailInfoFragment.this.m20254a(list, i, view);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m20259a(UserBean userBean, View view) {
        HomePageActivity.m21102a(getContext(), userBean.getUid());
    }

    /* renamed from: a */
    public /* synthetic */ void m20254a(List list, int i, View view) {
        try {
            if (i < list.size()) {
                TagVideoActivity.m20797a(getContext(), WordUtil.m9084a((String) list.get(i)));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public final void m20252b(View view) {
        this.f1397m = new C0790d(getContext(), view);
    }

    /* renamed from: a */
    public final void m20260a(int i) {
        HttpUtil.m9770a(getContext(), i, this.f1399o.getId(), new C0791e(i));
    }

    /* renamed from: c */
    public void m20242c(VideoDetailBean videoDetailBean) {
        this.f1399o = videoDetailBean.getRow();
        if (this.f1399o != null) {
            this.f1403s.setVisibility(8);
            this.f1402r.setVisibility(0);
            m20262A();
            m20258a(this.f1399o);
            m20257a(videoDetailBean);
            m20250b(videoDetailBean);
            return;
        }
        this.f1403s.setVisibility(0);
        this.f1402r.setVisibility(8);
    }

    /* renamed from: c */
    public /* synthetic */ void m20243c(UserBean userBean, View view) {
        HomePageActivity.m21102a(getContext(), userBean.getUid());
    }

    /* renamed from: c */
    public final void m20245c(int i) {
        if (i == 1) {
            this.f1393i.setImageResource(R.mipmap.ic_like_red);
            this.f1394j.setTextColor(getResources().getColor(R.color.color_ff454a));
            return;
        }
        this.f1393i.setImageResource(R.mipmap.ic_like_gray);
        this.f1394j.setTextColor(getResources().getColor(R.color.color_a1a1b2));
    }
}
