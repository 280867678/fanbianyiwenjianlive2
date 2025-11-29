package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.design.widget.AppBarLayout;
import android.support.p001v4.view.GravityCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.blmvl.blvl.activity.TagVideoActivity;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.fragment.TagVideoListFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p113k.CustomMagicIndicatorUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p148b.p149a.ViewPagerHelper;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;
import p522h.p523a.p524a.EventBus;
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class TagVideoActivity extends AbsActivity {

    /* renamed from: b */
    public String f826b;

    /* renamed from: c */
    public ImageView f827c;

    /* renamed from: d */
    public ImageView f828d;

    /* renamed from: e */
    public MagicIndicator f829e;

    /* renamed from: f */
    public MyViewPager f830f;

    /* renamed from: g */
    public List<String> f831g = null;

    /* renamed from: h */
    public AppBarLayout f832h;

    /* renamed from: com.blmvl.blvl.activity.TagVideoActivity$a */
    /* loaded from: classes.dex */
    public class C0683a implements AppBarLayout.OnOffsetChangedListener {
        public C0683a() {
        }

        @Override // android.support.design.widget.AppBarLayout.OnOffsetChangedListener, android.support.design.widget.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) TagVideoActivity.this.f829e.getLayoutParams();
            if (i == 0) {
                layoutParams.gravity = GravityCompat.START;
                layoutParams.setMargins(20, 0, 0, 0);
                TagVideoActivity.this.f828d.setVisibility(8);
                TagVideoActivity.this.f827c.setVisibility(0);
            } else if (i <= (-DpUtil.m9101a(TagVideoActivity.this, 44))) {
                layoutParams.gravity = 17;
                TagVideoActivity.this.f828d.setVisibility(0);
                TagVideoActivity.this.f827c.setVisibility(4);
            } else {
                TagVideoActivity.this.f828d.setVisibility(8);
                TagVideoActivity.this.f827c.setVisibility(0);
            }
            TagVideoActivity.this.f829e.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: com.blmvl.blvl.activity.TagVideoActivity$b */
    /* loaded from: classes.dex */
    public class C0684b extends CommonNavigatorAdapter {
        public C0684b() {
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo8987a() {
            if (TagVideoActivity.this.f831g == null) {
                return 0;
            }
            return TagVideoActivity.this.f831g.size();
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo8985a(Context context, int i) {
            return CustomMagicIndicatorUtil.m9466a(context, i, TagVideoActivity.this.f831g, TagVideoActivity.this.f830f, 17, TagVideoActivity.this.getResources().getColor(R.color.color_999), TagVideoActivity.this.getResources().getColor(R.color.color_1a));
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo8986a(Context context) {
            return CustomMagicIndicatorUtil.m9469a(context, TagVideoActivity.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    /* renamed from: G */
    public final void m20801G() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(TagVideoListFragment.m20300a(this.f826b, "newest"));
        arrayList.add(TagVideoListFragment.m20300a(this.f826b, "hottest"));
        this.f830f.setAdapter(new CommonPagerAdapter(getSupportFragmentManager(), arrayList));
    }

    /* renamed from: N */
    public final void m20800N() {
        this.f831g = new ArrayList();
        this.f831g.add(CustomWordUtil.m9463a((int) R.string.str_latest));
        this.f831g.add(CustomWordUtil.m9463a((int) R.string.str_hottest));
    }

    /* renamed from: Q */
    public final void m20799Q() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdapter(new C0684b());
            this.f829e.setNavigator(commonNavigator);
            ViewPagerHelper.m8992a(this.f829e, this.f830f);
            this.f830f.setCurrentItem(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: R */
    public final void m20798R() {
        this.f827c = (ImageView) findViewById(R.id.img_back);
        this.f828d = (ImageView) findViewById(R.id.img_back_1);
        this.f827c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TagVideoActivity.this.m20796a(view);
            }
        });
        this.f828d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TagVideoActivity.this.m20794b(view);
            }
        });
        this.f829e = (MagicIndicator) findViewById(R.id.indicator);
        this.f830f = (MyViewPager) findViewById(R.id.viewPager);
        m21291d(this.f826b);
        m20800N();
        m20801G();
        m20799Q();
        this.f832h = (AppBarLayout) findViewById(R.id.appBarLayout);
        this.f832h.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new C0683a());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChangePositionEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == 15 || positionChangeEvent.getFrom() == 16) {
                this.f832h.setExpanded(false, true);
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

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_video_tag;
    }

    /* renamed from: a */
    public static void m20797a(Context context, String str) {
        Intent intent = new Intent(context, TagVideoActivity.class);
        intent.putExtra("key_tag", str);
        context.startActivity(intent);
    }

    /* renamed from: b */
    public /* synthetic */ void m20794b(View view) {
        finish();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        try {
            if (getIntent() == null) {
                finish();
                return;
            }
            this.f826b = getIntent().getStringExtra("key_tag");
            if (TextUtils.isEmpty(this.f826b)) {
                finish();
                return;
            }
            m20798R();
            EventBus.m309d().m310c(this);
            LogUtil.m9410a("BL_TAG_VIDEO_PAGE");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m20796a(View view) {
        finish();
    }
}
