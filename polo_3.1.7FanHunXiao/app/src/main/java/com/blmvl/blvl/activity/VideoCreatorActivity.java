package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.VideoCreatorActivity;
import com.blmvl.blvl.adapter.VideoCreatorAdapter;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCreatorRecommendBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.fragment.VideoCreatorRankFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.buildins.commonnavigator.indicators.LineGradientPagerIndicator;
import com.comod.view.magicindicator.ext.titles.ScaleTransitionPagerTitleView;
import com.makeramen.roundedimageview.RoundedImageView;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.JumpUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.VipMakerMarkUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p148b.p149a.ViewPagerHelper;
import p067e.p130f.p148b.p149a.p151e.UIUtil;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;
import p067e.p248k.p249a.ImmersionBar;
import p522h.p523a.p524a.EventBus;
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class VideoCreatorActivity extends AbsActivity {

    /* renamed from: b */
    public ImageView f892b;

    /* renamed from: c */
    public RoundedImageView f893c;

    /* renamed from: d */
    public TextView f894d;

    /* renamed from: e */
    public TextView f895e;

    /* renamed from: f */
    public TextView f896f;

    /* renamed from: g */
    public RecyclerView f897g;

    /* renamed from: h */
    public VideoCreatorAdapter f898h;

    /* renamed from: i */
    public MagicIndicator f899i;

    /* renamed from: j */
    public MyViewPager f900j;

    /* renamed from: k */
    public List<String> f901k = null;

    /* renamed from: l */
    public LinearLayout f902l;

    /* renamed from: m */
    public int f903m;

    /* renamed from: n */
    public TextView f904n;

    /* renamed from: o */
    public ImageView f905o;

    /* renamed from: p */
    public VideoCreatorRecommendBean f906p;

    /* renamed from: com.blmvl.blvl.activity.VideoCreatorActivity$a */
    /* loaded from: classes.dex */
    public class C0693a extends HttpCallback {
        public C0693a() {
        }

        /* renamed from: a */
        public /* synthetic */ void m20707a(View view) {
            VideoCreatorActivity videoCreatorActivity = VideoCreatorActivity.this;
            HomePageActivity.m21102a(videoCreatorActivity, videoCreatorActivity.f906p.getAuthor().getUid());
        }

        /* renamed from: b */
        public /* synthetic */ void m20706b(View view) {
            try {
                HttpUtil.m9783a(VideoCreatorActivity.this.f906p.getAuthor().getUid(), new p067e.p103c.p104a.p105c.VideoCreatorActivity(this));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(VideoCreatorActivity.this, str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                VideoCreatorActivity.this.f906p = (VideoCreatorRecommendBean) JSON.parseObject(str, VideoCreatorRecommendBean.class);
                if (VideoCreatorActivity.this.f906p != null) {
                    if (VideoCreatorActivity.this.f906p.getAuthor() != null) {
                        VideoCreatorActivity.this.f902l.setVisibility(0);
                        ImgLoader.m9426b(VideoCreatorActivity.this, VideoCreatorActivity.this.f906p.getAuthor().getThumb(), VideoCreatorActivity.this.f893c);
                        VideoCreatorActivity.this.f894d.setText(VideoCreatorActivity.this.f906p.getAuthor().getNickname());
                        VideoCreatorActivity.this.f895e.setText(CustomWordUtil.m9461b(VideoCreatorActivity.this.f906p.getAuthor().getPerson_signnatrue()));
                        VideoCreatorActivity.this.f902l.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.x1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                VideoCreatorActivity.C0693a.this.m20707a(view);
                            }
                        });
                        VipMakerMarkUtil.m9493b(VideoCreatorActivity.this.f905o, VideoCreatorActivity.this.f906p.getAuthor());
                        if (VideoCreatorActivity.this.f906p.getAuthor().getUid() == AppUser.getInstance().getUser().getUid()) {
                            VideoCreatorActivity.this.f896f.setVisibility(8);
                        } else {
                            VideoCreatorActivity.this.f896f.setVisibility(0);
                            VideoCreatorActivity.this.f896f.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.y1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    VideoCreatorActivity.C0693a.this.m20706b(view);
                                }
                            });
                            VideoCreatorActivity.this.m20709l(VideoCreatorActivity.this.f906p.getAuthor().getIs_attention());
                        }
                    }
                    if (VideoCreatorActivity.this.f906p.getMv_list() != null && !VideoCreatorActivity.this.f906p.getMv_list().isEmpty()) {
                        VideoCreatorActivity.this.f904n.setVisibility(0);
                        VideoCreatorActivity.this.f897g.setVisibility(0);
                        VideoCreatorActivity.this.f898h.refreshAddItems(VideoCreatorActivity.this.f906p.getMv_list());
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.VideoCreatorActivity$b */
    /* loaded from: classes.dex */
    public class C0694b extends CommonNavigatorAdapter {
        public C0694b() {
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo8987a() {
            if (VideoCreatorActivity.this.f901k == null) {
                return 0;
            }
            return VideoCreatorActivity.this.f901k.size();
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo8985a(Context context, final int i) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText((CharSequence) VideoCreatorActivity.this.f901k.get(i));
            scaleTransitionPagerTitleView.setTextSize(16.0f);
            scaleTransitionPagerTitleView.setNormalColor(VideoCreatorActivity.this.getResources().getColor(R.color.color_80fff));
            scaleTransitionPagerTitleView.setSelectedColor(VideoCreatorActivity.this.getResources().getColor(R.color.white));
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.z1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoCreatorActivity.C0694b.this.m20705a(i, view);
                }
            });
            return scaleTransitionPagerTitleView;
        }

        /* renamed from: a */
        public /* synthetic */ void m20705a(int i, View view) {
            VideoCreatorActivity.this.f900j.setCurrentItem(i);
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo8986a(Context context) {
            LineGradientPagerIndicator lineGradientPagerIndicator = new LineGradientPagerIndicator(context);
            lineGradientPagerIndicator.setMode(2);
            lineGradientPagerIndicator.setLineHeight(UIUtil.m8988a(context, 3.0d));
            lineGradientPagerIndicator.setLineWidth(UIUtil.m8988a(context, 18.0d));
            lineGradientPagerIndicator.setRoundRadius(UIUtil.m8988a(context, 3.0d));
            lineGradientPagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            lineGradientPagerIndicator.setEndInterpolator(new DecelerateInterpolator(1.5f));
            lineGradientPagerIndicator.setGradientColorList(new int[]{VideoCreatorActivity.this.getResources().getColor(R.color.color_cb4aed), VideoCreatorActivity.this.getResources().getColor(R.color.color_5d3ef9)});
            lineGradientPagerIndicator.setGradientPositionList(new float[]{0.0f, 1.0f});
            return lineGradientPagerIndicator;
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        super.mo20620B();
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5070c(false);
        b.m5072c(R.color.white);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m20730G() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(VideoCreatorRankFragment.m20277a(1));
        arrayList.add(VideoCreatorRankFragment.m20277a(2));
        arrayList.add(VideoCreatorRankFragment.m20277a(3));
        this.f900j.setAdapter(new CommonPagerAdapter(getSupportFragmentManager(), arrayList));
    }

    /* renamed from: N */
    public final void m20729N() {
        this.f901k = new ArrayList();
        this.f901k.add(CustomWordUtil.m9463a((int) R.string.str_get_like));
        this.f901k.add(CustomWordUtil.m9463a((int) R.string.str_upload));
        this.f901k.add(CustomWordUtil.m9463a((int) R.string.str_income));
    }

    /* renamed from: Q */
    public final void m20728Q() {
        HttpUtil.m9643t(new C0693a());
    }

    /* renamed from: R */
    public final void m20727R() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdjustMode(true);
            commonNavigator.setAdapter(new C0694b());
            this.f899i.setNavigator(commonNavigator);
            ViewPagerHelper.m8992a(this.f899i, this.f900j);
            this.f900j.setCurrentItem(this.f903m);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: U */
    public final void m20726U() {
        this.f892b = (ImageView) findViewById(R.id.img_back);
        this.f892b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.a2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoCreatorActivity.this.m20724a(view);
            }
        });
        this.f893c = (RoundedImageView) findViewById(R.id.img_avatar);
        this.f894d = (TextView) findViewById(R.id.tv_name);
        this.f895e = (TextView) findViewById(R.id.tv_hint);
        this.f896f = (TextView) findViewById(R.id.btn_follow);
        this.f896f.setVisibility(8);
        this.f897g = (RecyclerView) findViewById(R.id.recyclerView);
        this.f905o = (ImageView) findViewById(R.id.img_mark);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.f897g.setLayoutManager(linearLayoutManager);
        this.f898h = new VideoCreatorAdapter();
        this.f897g.setAdapter(this.f898h);
        this.f898h.setOnItemClickListener(new BaseListViewAdapter.AbstractC0888a() { // from class: e.c.a.c.b2
            @Override // com.comod.baselib.list.BaseListViewAdapter.AbstractC0888a
            /* renamed from: a */
            public final void mo9802a(View view, Object obj, int i) {
                VideoCreatorActivity.this.m20723a(view, (VideoBean) obj, i);
            }
        });
        this.f897g.setVisibility(8);
        this.f899i = (MagicIndicator) findViewById(R.id.indicator);
        this.f900j = (MyViewPager) findViewById(R.id.viewPager);
        this.f902l = (LinearLayout) findViewById(R.id.layout_user_info);
        this.f902l.setVisibility(8);
        this.f904n = (TextView) findViewById(R.id.tv_masterpiece);
        this.f904n.setVisibility(8);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        ArrayList arrayList;
        try {
            if (!(this.f898h == null || this.f898h.getItems() == null || (arrayList = (ArrayList) this.f898h.getItems()) == null || arrayList.isEmpty())) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (arrayList.get(i) != null && ((VideoBean) arrayList.get(i)).getId() == changeVideoEvent.getVid()) {
                        this.f898h.setItem(i, changeVideoEvent.getItem());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (this.f906p != null && followEvent.getToUid() == this.f906p.getAuthor().getUid()) {
                m20709l(followEvent.getIsAttention());
            }
            if (!(this.f898h == null || this.f898h.getItems().isEmpty())) {
                for (int i = 0; i < this.f898h.getItems().size(); i++) {
                    VideoBean videoBean = (VideoBean) this.f898h.getItems().get(i);
                    if (videoBean != null && videoBean.getUser().getUid() == followEvent.getToUid()) {
                        videoBean.getUser().setIs_attention(followEvent.getIsAttention());
                        this.f898h.notifyItemChanged(i);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPositionChangeEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == 2) {
                this.f897g.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_video_creator;
    }

    /* renamed from: l */
    public final void m20709l(int i) {
        if (i == 1) {
            this.f896f.setSelected(true);
            this.f896f.setText(getString(R.string.following));
            this.f896f.setTextColor(getResources().getColor(R.color.color_80fff));
            return;
        }
        this.f896f.setSelected(false);
        this.f896f.setText(getString(R.string.follow));
        this.f896f.setTextColor(getResources().getColor(R.color.color_9829ce));
    }

    /* renamed from: a */
    public static void m20725a(Context context, int i) {
        Intent intent = new Intent(context, VideoCreatorActivity.class);
        intent.putExtra("index", i);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        try {
            this.f903m = getIntent().getIntExtra("index", 0);
            m20726U();
            m20729N();
            m20730G();
            m20727R();
            m20728Q();
            EventBus.m309d().m310c(this);
            LogUtil.m9410a("BL_VIDEO_CREATOR_PAGE");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m20724a(View view) {
        finish();
    }

    /* renamed from: a */
    public /* synthetic */ void m20723a(View view, VideoBean videoBean, int i) {
        try {
            if (ObjUtil.m9224a(videoBean)) {
                JumpUtil.m9417a().m9414a(this, videoBean.getId());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
