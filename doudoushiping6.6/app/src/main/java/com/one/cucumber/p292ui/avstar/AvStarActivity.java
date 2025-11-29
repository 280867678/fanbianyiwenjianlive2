package com.one.cucumber.p292ui.avstar;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.TabLayout;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.request.RequestOptions;
import com.google.gson.reflect.TypeToken;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AvStarBean;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.success.wtsecret.base.C11999d;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.List;
import jp.wasabeef.p490a.C19070a;

/* renamed from: com.one.cucumber.ui.avstar.AvStarActivity */
/* loaded from: classes4.dex */
public class AvStarActivity extends BaseActivity {

    /* renamed from: C */
    private static long f31232C = 0;

    /* renamed from: q */
    public static final long f31233q = 1000;

    /* renamed from: r */
    private static final int f31234r = 2;

    /* renamed from: A */
    private boolean f31235A;

    /* renamed from: B */
    private Gloading.Holder f31236B;

    /* renamed from: a */
    ViewPager f31237a;

    /* renamed from: b */
    TabLayout f31238b;

    /* renamed from: c */
    TextView f31239c;

    /* renamed from: d */
    TextView f31240d;

    /* renamed from: e */
    TextView f31241e;

    /* renamed from: f */
    TextView f31242f;

    /* renamed from: g */
    TextView f31243g;

    /* renamed from: h */
    TextView f31244h;

    /* renamed from: i */
    TextView f31245i;

    /* renamed from: j */
    CircleImageView f31246j;

    /* renamed from: k */
    TextView f31247k;

    /* renamed from: l */
    ImageView f31248l;

    /* renamed from: m */
    AppBarLayout f31249m;

    /* renamed from: n */
    CircleImageView f31250n;

    /* renamed from: o */
    FrameLayout f31251o;

    /* renamed from: p */
    ImageView f31252p;

    /* renamed from: s */
    private int f31253s = 1;

    /* renamed from: t */
    private int f31254t;

    /* renamed from: u */
    private List<AvStarMovFragment> f31255u;

    /* renamed from: v */
    private AvStarMovFragment f31256v;

    /* renamed from: w */
    private AvStarMovFragment f31257w;

    /* renamed from: x */
    private C9400a f31258x;

    /* renamed from: y */
    private List<String> f31259y;

    /* renamed from: z */
    private int f31260z;

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_avstar;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.ic_back, C8607R.C8610id.tv_content_less, C8607R.C8610id.tv_content_all, C8607R.C8610id.tv_more, C8607R.C8610id.iv_more);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31237a = (ViewPager) findViewById(C8607R.C8610id.viewPager);
        this.f31238b = (TabLayout) findViewById(C8607R.C8610id.tabLayout);
        this.f31239c = (TextView) findViewById(C8607R.C8610id.tv_content_all);
        this.f31240d = (TextView) findViewById(C8607R.C8610id.tv_content_less);
        this.f31241e = (TextView) findViewById(C8607R.C8610id.tv_move_num);
        this.f31242f = (TextView) findViewById(C8607R.C8610id.tv_size);
        this.f31243g = (TextView) findViewById(C8607R.C8610id.tv_name);
        this.f31244h = (TextView) findViewById(C8607R.C8610id.tv_height);
        this.f31245i = (TextView) findViewById(C8607R.C8610id.tv_cup);
        this.f31246j = (CircleImageView) findViewById(C8607R.C8610id.iv_head);
        this.f31247k = (TextView) findViewById(C8607R.C8610id.tv_more);
        this.f31248l = (ImageView) findViewById(C8607R.C8610id.iv_more);
        this.f31249m = (AppBarLayout) findViewById(C8607R.C8610id.apl);
        this.f31250n = (CircleImageView) findViewById(C8607R.C8610id.iv_img);
        this.f31251o = (FrameLayout) findViewById(C8607R.C8610id.ll_img);
        this.f31252p = (ImageView) findViewById(C8607R.C8610id.ic_back);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.ic_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_more || id == C8607R.C8610id.iv_more) {
            if (this.f31235A) {
                this.f31239c.setVisibility(8);
                this.f31240d.setVisibility(0);
                this.f31247k.setText(C8607R.string.txt_more);
            } else {
                this.f31239c.setVisibility(0);
                this.f31240d.setVisibility(8);
                this.f31247k.setText(C8607R.string.txt_less);
                C8932e.m41311a("发现", C9025c.C9058c.C9059a.f29895a, C9025c.C9058c.C9059a.f29896b);
            }
            this.f31248l.setRotation(180.0f);
            this.f31235A = !this.f31235A;
        }
    }

    /* renamed from: a */
    public static void m40184a(Context context, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f31232C > 1000) {
            f31232C = currentTimeMillis;
            Intent intent = new Intent();
            intent.setClass(context, AvStarActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("id", i);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setLayoutBgFullScreen();
        this.f31249m.addOnOffsetChangedListener(new AppBarLayout.AbstractC0347a() { // from class: com.one.cucumber.ui.avstar.AvStarActivity.1
            @Override // android.support.design.widget.AppBarLayout.AbstractC0347a
            public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                if (i != 0) {
                    if (Math.abs(i) >= appBarLayout.getTotalScrollRange()) {
                        C7741b.m44000a(AvStarActivity.this, -1, 0);
                        C7741b.m43973e(AvStarActivity.this);
                        AvStarActivity.this.f31252p.setImageResource(C8607R.C8609drawable.icon_back);
                        return;
                    }
                    AvStarActivity.this.setLayoutBgFullScreen();
                    AvStarActivity.this.f31252p.setImageResource(C8607R.C8609drawable.icon_back_cor_white);
                }
            }
        });
        this.f31260z = getIntent().getExtras().getInt("id");
        this.f31259y = new ArrayList();
        this.f31259y.add(getString(C8607R.string.txt_new));
        this.f31259y.add(getString(C8607R.string.txt_most));
        this.f31255u = new ArrayList();
        if (this.f31256v == null) {
            this.f31256v = AvStarMovFragment.m40176a(2, this.f31260z);
            this.f31255u.add(this.f31256v);
        }
        if (this.f31257w == null) {
            this.f31257w = AvStarMovFragment.m40176a(1, this.f31260z);
            this.f31255u.add(this.f31257w);
        }
        this.f31258x = new C9400a(getSupportFragmentManager());
        for (int i = 0; i < this.f31258x.getCount(); i++) {
            TabLayout.Tab newTab = this.f31238b.newTab();
            newTab.setCustomView(this.f31258x.m40178a(this.f31259y.get(i)));
            this.f31238b.addTab(newTab);
        }
        this.f31238b.setupWithViewPager(this.f31237a);
        this.f31237a.setAdapter(this.f31258x);
        this.f31237a.setOffscreenPageLimit(this.f31255u.size());
        for (int i2 = 0; i2 < this.f31238b.getTabCount(); i2++) {
            this.f31238b.getTabAt(i2).setCustomView(this.f31258x.m40178a(this.f31259y.get(i2)));
        }
        this.f31238b.getTabAt(1).select();
        this.f31238b.addOnTabSelectedListener(new TabLayout.AbstractC0415c() { // from class: com.one.cucumber.ui.avstar.AvStarActivity.2
            @Override // android.support.design.widget.TabLayout.AbstractC0415c
            /* renamed from: b */
            public void mo40146b(TabLayout.Tab tab) {
            }

            @Override // android.support.design.widget.TabLayout.AbstractC0415c
            /* renamed from: c */
            public void mo40145c(TabLayout.Tab tab) {
            }

            @Override // android.support.design.widget.TabLayout.AbstractC0415c
            /* renamed from: a */
            public void mo40147a(TabLayout.Tab tab) {
                C8932e.m41311a("发现", C9025c.C9058c.C9059a.f29895a, C9025c.C9058c.C9059a.f29897c, (String) AvStarActivity.this.f31259y.get(tab.getPosition()));
            }
        });
        this.f31236B = Gloading.getDefault().wrap(this).withRetry(new Runnable() { // from class: com.one.cucumber.ui.avstar.AvStarActivity.3
            @Override // java.lang.Runnable
            public void run() {
            }
        });
        this.f31236B.showLoading();
        m40185a();
    }

    /* renamed from: com.one.cucumber.ui.avstar.AvStarActivity$a */
    /* loaded from: classes4.dex */
    class C9400a extends FragmentPagerAdapter {
        public C9400a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) AvStarActivity.this.f31255u.get(i);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return AvStarActivity.this.f31255u.size();
        }

        /* renamed from: a */
        public View m40178a(String str) {
            View inflate = LayoutInflater.from(AvStarActivity.this.mContext).inflate(C8607R.C8611layout.classify_textview, (ViewGroup) null);
            ((TextView) inflate.findViewById(C8607R.C8610id.tab_item)).setText(str);
            return inflate;
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        return super.handleResponseError(message);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        ArrayList arrayList;
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 2 && (arrayList = (ArrayList) baseModel.obj) != null && arrayList.get(0) != null) {
            this.f31241e.setText(getResources().getString(C8607R.string.text_mov_num, Integer.valueOf(((AvStarBean) arrayList.get(0)).getVideosCount())));
            this.f31244h.setText(getResources().getString(C8607R.string.text_height, Integer.valueOf(((AvStarBean) arrayList.get(0)).getHeight())));
            this.f31242f.setText(getResources().getString(C8607R.string.text_three, Integer.valueOf(((AvStarBean) arrayList.get(0)).getBust()), Integer.valueOf(((AvStarBean) arrayList.get(0)).getWaist()), Integer.valueOf(((AvStarBean) arrayList.get(0)).getHips())));
            this.f31245i.setText(getResources().getString(C8607R.string.text_cup, ((AvStarBean) arrayList.get(0)).getCup()));
            String briefIntroduction = ((AvStarBean) arrayList.get(0)).getBriefIntroduction();
            this.f31239c.setText(briefIntroduction);
            this.f31240d.setText(briefIntroduction);
            if (!C11999d.m31839a(briefIntroduction) && briefIntroduction.length() > 35) {
                TextView textView = this.f31240d;
                textView.setText(briefIntroduction.substring(0, 35) + "...");
                this.f31240d.setVisibility(0);
            } else if (!C11999d.m31839a(briefIntroduction)) {
                this.f31239c.setVisibility(0);
            }
            this.f31243g.setText(((AvStarBean) arrayList.get(0)).getNameCn());
            C8930b.m41341a(this.f31246j, ((AvStarBean) arrayList.get(0)).getPhotoUrl(), C8607R.C8609drawable.customize_head_small_bg);
            C8930b.m41340a(this.f31250n, ((AvStarBean) arrayList.get(0)).getPhotoUrl(), (RequestOptions) null);
            this.f31250n.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.avstar.AvStarActivity.4
                @Override // java.lang.Runnable
                public void run() {
                    C19070a.m14647a(AvStarActivity.this.mContext).m14638a(10).m14629b(4).m14639a().m14635a((ViewGroup) AvStarActivity.this.f31251o);
                }
            }, 100L);
            this.f31236B.showLoadSuccess();
        }
    }

    /* renamed from: a */
    private void m40185a() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29132aA);
        cucumberParams.addParameter("id", Integer.valueOf(this.f31260z));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 2, new TypeToken<ArrayList<AvStarBean>>() { // from class: com.one.cucumber.ui.avstar.AvStarActivity.5
        }.getType()));
    }
}
