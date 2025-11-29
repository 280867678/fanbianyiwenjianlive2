package com.slzhibo.library.p018ui.activity.live;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.view.PagerAdapter;
import android.support.p001v4.view.ViewPager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.p018ui.activity.live.SLLiveActivity;
import com.slzhibo.library.p018ui.activity.live.SLLiveFragment;
import com.slzhibo.library.p018ui.view.widget.CustomVerticalViewPager;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import java.util.ArrayList;
import java.util.List;
import p067e.p099b.p100a.p102b.SPUtils;
import p067e.p304t.p305a.p311e.BasePresenter;
import p067e.p304t.p305a.p432i.p437k0.LiveManagerUtils;
import p067e.p304t.p305a.p432i.p440l0.PermissionX;
import p067e.p304t.p305a.p432i.p440l0.p441c.RequestCallback;

/* renamed from: com.slzhibo.library.ui.activity.live.SLLiveActivity */
/* loaded from: classes2.dex */
public class SLLiveActivity extends BaseActivity<BasePresenter> implements SLLiveFragment.AbstractC2063k2 {

    /* renamed from: n */
    public CustomVerticalViewPager f4808n;

    /* renamed from: o */
    public FragmentManager f4809o;

    /* renamed from: p */
    public RelativeLayout f4810p;

    /* renamed from: q */
    public FrameLayout f4811q;

    /* renamed from: r */
    public SLLiveFragment f4812r;

    /* renamed from: s */
    public C2013d f4813s;

    /* renamed from: u */
    public int f4815u;

    /* renamed from: x */
    public ArrayList<LiveEntity> f4818x;

    /* renamed from: y */
    public LiveEntity f4819y;

    /* renamed from: z */
    public String f4820z;

    /* renamed from: t */
    public boolean f4814t = false;

    /* renamed from: v */
    public int f4816v = -1;

    /* renamed from: w */
    public int f4817w = -1;

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveActivity$a */
    /* loaded from: classes2.dex */
    public class C2010a extends ViewPager.SimpleOnPageChangeListener {
        public C2010a() {
        }

        @Override // android.support.p001v4.view.ViewPager.SimpleOnPageChangeListener, android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            SLLiveActivity.this.f4815u = i;
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveActivity$b */
    /* loaded from: classes2.dex */
    public class C2011b implements RequestCallback {
        public C2011b(SLLiveActivity sLLiveActivity) {
        }

        @Override // p067e.p304t.p305a.p432i.p440l0.p441c.RequestCallback
        /* renamed from: a */
        public void mo1208a(boolean z, List<String> list, List<String> list2) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveActivity$c */
    /* loaded from: classes2.dex */
    public class C2012c implements ResultCallBack<List<LiveEntity>> {
        public C2012c() {
        }

        /* renamed from: a */
        public void onSuccess(List<LiveEntity> list) {
            SLLiveActivity.this.f4818x = new ArrayList(list);
            SLLiveActivity.this.f4813s.notifyDataSetChanged();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.live.SLLiveActivity$d */
    /* loaded from: classes2.dex */
    public class C2013d extends PagerAdapter {
        public C2013d() {
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView(viewGroup.findViewById(i));
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public int getCount() {
            return (SLLiveActivity.this.f4818x.isEmpty() || SLLiveActivity.this.f4818x.size() == 1) ? 1 : Integer.MAX_VALUE;
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.fq_view_room_item, (ViewGroup) null);
            inflate.setId(i);
            ImageView imageView = (ImageView) inflate.findViewById(R$id.anchor_img);
            if (SLLiveActivity.this.f4818x.size() > 0) {
                LiveEntity l = SLLiveActivity.this.m18201l(i);
                if (l != null) {
                    GlideUtils.loadImageBlur(SLLiveActivity.this.f4601c, imageView, TextUtils.isEmpty(l.liveCoverUrl) ? l.avatar : l.liveCoverUrl, R$drawable.fq_shape_default_cover_bg);
                } else {
                    GlideUtils.loadImageBlur(SLLiveActivity.this.f4601c, imageView, null, R$drawable.fq_shape_default_cover_bg);
                }
            }
            viewGroup.addView(inflate);
            return inflate;
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        public /* synthetic */ C2013d(SLLiveActivity sLLiveActivity, C2010a aVar) {
            this();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_sl_live;
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.service.NetworkChangeReceiver.AbstractC1977a
    /* renamed from: h */
    public void mo18205h(int i) {
        try {
            if (i != -1) {
                if (i == 0) {
                    m18203i0();
                }
            } else if (this.f4812r != null && this.f4812r.isAdded()) {
                this.f4812r.m18069U0();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: h0 */
    public final void m18204h0() {
        PermissionX.m1212a(this).m1214a("android.permission.RECORD_AUDIO").m1203a(new C2011b(this));
    }

    /* renamed from: i0 */
    public final void m18203i0() {
        if (!SPUtils.m10252a().m10244a(ConstantUtils.SHOW_MOBIE_TIP, false)) {
            SLLiveFragment sLLiveFragment = this.f4812r;
            if (sLLiveFragment != null && sLLiveFragment.isAdded()) {
                this.f4812r.m18104O0();
            }
        } else if (!BaseActivity.f4599m) {
            BaseActivity.f4599m = true;
            m18393j(R$string.fq_mobile_tip);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setTitle(getString(R$string.fq_title_user_watch_live));
        this.f4810p = (RelativeLayout) LayoutInflater.from(this).inflate(R$layout.fq_view_room_container, (ViewGroup) null);
        this.f4811q = (FrameLayout) this.f4810p.findViewById(R$id.fragment_container);
        this.f4808n = (CustomVerticalViewPager) findViewById(R$id.view_pager);
        this.f4812r = SLLiveFragment.m17930b(this.f4819y, this.f4820z);
        this.f4809o = getSupportFragmentManager();
        this.f4813s = new C2013d(this, null);
        this.f4808n.setOnPageChangeListener(new C2010a());
        this.f4808n.setPageTransformer(false, new ViewPager.PageTransformer() { // from class: e.t.a.h.a.b.i
            @Override // android.support.p001v4.view.ViewPager.PageTransformer
            public final void transformPage(View view, float f) {
                SLLiveActivity.this.m18214a(view, f);
            }
        });
        this.f4808n.setAdapter(this.f4813s);
        if (this.f4818x.size() > 1) {
            this.f4808n.setCurrentItem((this.f4818x.size() * 1000) + this.f4817w);
        }
        m18204h0();
    }

    /* renamed from: k */
    public final int m18202k(int i) {
        if (i < 0 || i >= this.f4818x.size()) {
            return 0;
        }
        return i;
    }

    /* renamed from: l */
    public final LiveEntity m18201l(int i) {
        ArrayList<LiveEntity> arrayList = this.f4818x;
        return arrayList.get(m18202k(i % arrayList.size()));
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        this.f4818x = LiveManagerUtils.m1312d().m1313c();
        this.f4819y = LiveManagerUtils.m1312d().m1317a();
        this.f4817w = LiveManagerUtils.m1312d().m1314b();
        this.f4820z = getIntent().getStringExtra(ConstantUtils.RESULT_FLAG);
        super.onCreate(bundle);
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
    }

    @Override // com.slzhibo.library.p018ui.activity.live.SLLiveFragment.AbstractC2063k2
    /* renamed from: u */
    public void mo17654u() {
        SLLiveSDK.getSingleton().onAllLiveListUpdate(bindToLifecycle(), new C2012c());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z */
    public BasePresenter mo17085z() {
        return null;
    }

    @Override // com.slzhibo.library.p018ui.activity.live.SLLiveFragment.AbstractC2063k2
    /* renamed from: b */
    public void mo17655b(boolean z) {
        this.f4808n.setScroll(z);
    }

    /* renamed from: a */
    public /* synthetic */ void m18214a(View view, float f) {
        View findViewById;
        ViewGroup viewGroup = (ViewGroup) view;
        if (!(f >= 0.0f || viewGroup.getId() == this.f4815u || (findViewById = viewGroup.findViewById(R$id.room_container)) == null || findViewById.getParent() == null || !(findViewById.getParent() instanceof ViewGroup))) {
            SLLiveFragment sLLiveFragment = this.f4812r;
            if (sLLiveFragment != null && sLLiveFragment.isAdded()) {
                this.f4812r.m18080S0();
            }
            ((ViewGroup) findViewById.getParent()).removeView(findViewById);
        }
        int id = viewGroup.getId();
        int i = this.f4815u;
        if (id == i && f == 0.0f && i != this.f4816v) {
            if (this.f4810p.getParent() != null && (this.f4810p.getParent() instanceof ViewGroup)) {
                ((ViewGroup) this.f4810p.getParent()).removeView(this.f4810p);
            }
            m18213a(viewGroup, this.f4815u);
        }
    }

    /* renamed from: a */
    public final void m18213a(ViewGroup viewGroup, int i) {
        if (!this.f4814t) {
            this.f4809o.beginTransaction().add(this.f4811q.getId(), this.f4812r).commitAllowingStateLoss();
            this.f4814t = true;
        } else if (this.f4818x.size() > 0) {
            this.f4812r.m18023a(m18201l(i), "1");
        }
        viewGroup.addView(this.f4810p);
        this.f4816v = i;
    }
}
