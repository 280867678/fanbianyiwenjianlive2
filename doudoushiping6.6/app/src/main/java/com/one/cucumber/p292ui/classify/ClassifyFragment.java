package com.one.cucumber.p292ui.classify;

import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.design.widget.TabLayout;
import android.support.p019v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.PageFragmentAdapter2;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.Classify;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10650ay;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.classify.ClassifyFragment */
/* loaded from: classes4.dex */
public class ClassifyFragment extends BaseFragment {

    /* renamed from: a */
    public static final int f31292a = 0;

    /* renamed from: b */
    public static final int f31293b = 1;

    /* renamed from: c */
    public static final int f31294c = 2;

    /* renamed from: l */
    private static final int f31295l = 2;

    /* renamed from: d */
    private GridItem f31296d;

    /* renamed from: e */
    private int f31297e;

    /* renamed from: g */
    private int f31299g;

    /* renamed from: j */
    private int f31302j;

    /* renamed from: k */
    private ArrayList<Classify> f31303k;

    /* renamed from: m */
    private TabLayout f31304m;

    /* renamed from: n */
    private TabLayout f31305n;

    /* renamed from: o */
    private ViewPager f31306o;

    /* renamed from: p */
    private TextView f31307p;

    /* renamed from: q */
    private TextView f31308q;

    /* renamed from: r */
    private ArrayList<RecyclerClassifyGridFragment> f31309r;

    /* renamed from: s */
    private PageFragmentAdapter2 f31310s;

    /* renamed from: f */
    private int f31298f = 0;

    /* renamed from: h */
    private int f31300h = 1;

    /* renamed from: i */
    private int f31301i = 10;

    /* renamed from: t */
    private boolean f31311t = true;

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f31296d = (GridItem) getArguments().getSerializable("item");
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        m40171a();
        this.f31305n.setTabMode(0);
        this.f31304m.setTabMode(0);
        this.f31309r = new ArrayList<>();
        this.f31310s = new PageFragmentAdapter2(getChildFragmentManager(), this.mContext);
        ArrayList arrayList = new ArrayList();
        arrayList.add("综合");
        arrayList.add("最多播放");
        arrayList.add("最近更新");
        arrayList.add("最多喜欢");
        this.f31307p.setText("综合");
        for (int i = 0; i < 4; i++) {
            TabLayout.Tab newTab = this.f31305n.newTab();
            newTab.setCustomView(m40168a((String) arrayList.get(i)));
            this.f31305n.addTab(newTab);
        }
        this.f31305n.addOnTabSelectedListener(new TabLayout.AbstractC0415c() { // from class: com.one.cucumber.ui.classify.ClassifyFragment.1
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
                if (ClassifyFragment.this.f31309r == null || ClassifyFragment.this.f31309r.size() == 0) {
                    C10650ay.m36467a("请等待数据加载完成");
                    return;
                }
                int position = tab.getPosition();
                ClassifyFragment.this.f31307p.setText(position != 0 ? position != 1 ? position != 2 ? position != 3 ? "" : "最多喜欢" : "最近更新" : "最多播放" : "综合");
                ClassifyFragment.this.f31298f = tab.getPosition();
                ClassifyFragment.this.m40164c().f31408a = tab.getPosition();
                ClassifyFragment.this.m40166b();
            }
        });
        this.f31304m.addOnTabSelectedListener(new TabLayout.AbstractC0415c() { // from class: com.one.cucumber.ui.classify.ClassifyFragment.2
            @Override // android.support.design.widget.TabLayout.AbstractC0415c
            /* renamed from: a */
            public void mo40147a(TabLayout.Tab tab) {
            }

            @Override // android.support.design.widget.TabLayout.AbstractC0415c
            /* renamed from: b */
            public void mo40146b(TabLayout.Tab tab) {
            }

            @Override // android.support.design.widget.TabLayout.AbstractC0415c
            /* renamed from: c */
            public void mo40145c(TabLayout.Tab tab) {
            }
        });
        showWaitingDialog();
        return onCreateView;
    }

    /* renamed from: a */
    public void m40171a() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29367m);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 2, new TypeToken<ArrayList<Classify>>() { // from class: com.one.cucumber.ui.classify.ClassifyFragment.3
        }.getType()));
    }

    /* renamed from: a */
    public void m40167a(ArrayList<Classify> arrayList) {
        if (arrayList != null) {
            Classify classify = new Classify();
            classify.setClsName("全部");
            classify.setId(-1);
            arrayList.add(0, classify);
            for (int i = 0; i < arrayList.size(); i++) {
                RecyclerClassifyGridFragment recyclerClassifyGridFragment = new RecyclerClassifyGridFragment();
                Classify classify2 = arrayList.get(i);
                recyclerClassifyGridFragment.m40131a(classify2.getId(), this.f31298f);
                this.f31309r.add(recyclerClassifyGridFragment);
                if (classify2.getId() == this.f31296d.getClassId()) {
                    this.f31299g = i;
                } else if (this.f31296d.getClassId() == 0) {
                    this.f31299g = 0;
                }
                TabLayout.Tab newTab = this.f31304m.newTab();
                newTab.setCustomView(this.f31310s.m41840a(arrayList.get(i).getClsName()));
                this.f31304m.addTab(newTab);
            }
            this.f31303k = arrayList;
            this.f31310s.m41837b(this.f31309r);
            this.f31304m.setupWithViewPager(this.f31306o);
            this.f31311t = false;
            this.f31306o.setAdapter(this.f31310s);
            this.f31306o.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.classify.ClassifyFragment.4
                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int i2) {
                }

                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                public void onPageScrolled(int i2, float f, int i3) {
                }

                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                public void onPageSelected(int i2) {
                    if (ClassifyFragment.this.f31303k != null) {
                        String clsName = ((Classify) ClassifyFragment.this.f31303k.get(i2)).getClsName();
                        ClassifyFragment.this.f31308q.setText(clsName);
                        C10624ag.m36654d(clsName);
                    }
                }
            });
            for (int i2 = 0; i2 < this.f31304m.getTabCount(); i2++) {
                this.f31304m.getTabAt(i2).setCustomView(this.f31310s.m41840a(arrayList.get(i2).getClsName()));
            }
            this.f31311t = true;
            int selectedTabPosition = this.f31304m.getSelectedTabPosition();
            this.f31304m.getTabAt(this.f31299g).select();
            int i3 = this.f31299g;
            if (selectedTabPosition == i3) {
                this.f31303k.get(i3).getClsName();
            }
            int selectedTabPosition2 = this.f31305n.getSelectedTabPosition();
            this.f31298f = this.f31296d.getFilter();
            int i4 = this.f31298f;
            if (selectedTabPosition2 != i4 || i4 == 0 || i4 == 1 || i4 != 2) {
            }
            this.f31305n.getTabAt(this.f31298f).select();
        }
    }

    /* renamed from: b */
    public void m40166b() {
        if (this.f31309r.size() != 0) {
            m40164c().m40132a();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        return super.handleResponseError(message);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 2) {
            m40167a((ArrayList) baseModel.obj);
            hideWaitingDialog();
        }
    }

    /* renamed from: c */
    public RecyclerClassifyGridFragment m40164c() {
        return this.f31309r.get(this.f31304m.getSelectedTabPosition());
    }

    /* renamed from: a */
    public View m40168a(String str) {
        View inflate = LayoutInflater.from(this.mContext).inflate(C8607R.C8611layout.classify_textview, (ViewGroup) null);
        ((TextView) inflate.findViewById(C8607R.C8610id.tab_item)).setText(str);
        return inflate;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_classify;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31304m = (TabLayout) findViewById(C8607R.C8610id.tabLayout_bottom);
        this.f31305n = (TabLayout) findViewById(C8607R.C8610id.tabLayout_top);
        this.f31306o = (ViewPager) findViewById(C8607R.C8610id.view_pager);
        this.f31307p = (TextView) findViewById(C8607R.C8610id.tv_tablayout_top);
        this.f31308q = (TextView) findViewById(C8607R.C8610id.tv_tablayout_bottom);
    }
}
