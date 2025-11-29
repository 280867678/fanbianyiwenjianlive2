package com.one.cucumber.p292ui.classify;

import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.design.widget.TabLayout;
import android.support.p019v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.LittlePageFragmentAdapter;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.Classify;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.classify.LittleClassifyFragment */
/* loaded from: classes4.dex */
public class LittleClassifyFragment extends BaseFragment {

    /* renamed from: f */
    private static final int f31354f = 2;

    /* renamed from: a */
    private String f31355a;

    /* renamed from: b */
    private ViewPager f31356b;

    /* renamed from: c */
    private TabLayout f31357c;

    /* renamed from: d */
    private int f31358d;

    /* renamed from: e */
    private int f31359e;

    /* renamed from: g */
    private ArrayList<Classify> f31360g;

    /* renamed from: h */
    private int f31361h;

    /* renamed from: i */
    private ArrayList<LittleClassifyListFragment> f31362i;

    /* renamed from: j */
    private ArrayList<LittleClassifyGridFragment> f31363j;

    /* renamed from: k */
    private LittlePageFragmentAdapter f31364k;

    /* renamed from: a */
    public void m40150a(int i) {
        this.f31361h = i;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f31355a = (String) getArguments().getSerializable("item");
        if (this.f31355a.equals("")) {
            this.f31355a = "重磅热播";
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        m40151a();
        this.f31357c.setTabMode(0);
        this.f31357c.addOnTabSelectedListener(new TabLayout.AbstractC0415c() { // from class: com.one.cucumber.ui.classify.LittleClassifyFragment.1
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
        this.f31362i = new ArrayList<>();
        this.f31363j = new ArrayList<>();
        this.f31364k = new LittlePageFragmentAdapter(getChildFragmentManager(), this.mContext);
        showWaitingDialog();
        return onCreateView;
    }

    /* renamed from: a */
    public void m40151a() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29367m);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 2, new TypeToken<ArrayList<Classify>>() { // from class: com.one.cucumber.ui.classify.LittleClassifyFragment.2
        }.getType()));
    }

    /* renamed from: a */
    public void m40148a(ArrayList<Classify> arrayList) {
        this.f31360g = arrayList;
        Classify classify = new Classify();
        classify.setClsName("全部");
        classify.setId(-1);
        arrayList.add(0, classify);
        for (int i = 0; i < arrayList.size(); i++) {
            Classify classify2 = arrayList.get(i);
            TabLayout.Tab newTab = this.f31357c.newTab();
            newTab.setCustomView(this.f31364k.m41856a(arrayList.get(i).getClsName()));
            this.f31357c.addTab(newTab);
            if (this.f31355a.equals(classify2.getClsName())) {
                this.f31358d = i;
            }
            int i2 = this.f31361h;
            if (i2 == 1) {
                LittleClassifyListFragment littleClassifyListFragment = new LittleClassifyListFragment();
                this.f31362i.add(littleClassifyListFragment);
                littleClassifyListFragment.m40138a(classify2.getId());
                this.f31364k.m41853b(this.f31362i);
            } else if (i2 == 2) {
                LittleClassifyGridFragment littleClassifyGridFragment = new LittleClassifyGridFragment();
                this.f31363j.add(littleClassifyGridFragment);
                littleClassifyGridFragment.m40143a(classify2.getId());
                this.f31364k.m41853b(this.f31363j);
            }
        }
        this.f31357c.setupWithViewPager(this.f31356b);
        this.f31356b.setAdapter(this.f31364k);
        this.f31356b.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.classify.LittleClassifyFragment.3
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i3) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i3, float f, int i4) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i3) {
                if (LittleClassifyFragment.this.f31360g != null) {
                    ((Classify) LittleClassifyFragment.this.f31360g.get(i3)).getClsName();
                }
            }
        });
        for (int i3 = 0; i3 < this.f31357c.getTabCount(); i3++) {
            this.f31357c.getTabAt(i3).setCustomView(this.f31364k.m41856a(arrayList.get(i3).getClsName()));
        }
        this.f31357c.getTabAt(this.f31358d).select();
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
            m40148a((ArrayList) baseModel.obj);
            hideWaitingDialog();
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_little_classify;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31356b = (ViewPager) findViewById(C8607R.C8610id.view_pager);
        this.f31357c = (TabLayout) findViewById(C8607R.C8610id.tabLayout);
    }
}
