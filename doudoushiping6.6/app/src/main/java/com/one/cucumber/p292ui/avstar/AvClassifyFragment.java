package com.one.cucumber.p292ui.avstar;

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
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.PageFragmentAdapter3;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.CupBean;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10650ay;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.avstar.AvClassifyFragment */
/* loaded from: classes4.dex */
public class AvClassifyFragment extends BaseFragment {

    /* renamed from: a */
    public static final int f31187a = 0;

    /* renamed from: b */
    public static final int f31188b = 1;

    /* renamed from: c */
    public static final int f31189c = 2;

    /* renamed from: l */
    private static final int f31190l = 2;

    /* renamed from: d */
    private GridItem f31191d;

    /* renamed from: e */
    private int f31192e;

    /* renamed from: g */
    private int f31194g;

    /* renamed from: j */
    private int f31197j;

    /* renamed from: k */
    private ArrayList<CupBean> f31198k;

    /* renamed from: m */
    private TabLayout f31199m;

    /* renamed from: n */
    private TabLayout f31200n;

    /* renamed from: o */
    private ViewPager f31201o;

    /* renamed from: p */
    private TextView f31202p;

    /* renamed from: q */
    private TextView f31203q;

    /* renamed from: r */
    private ArrayList<AvClassifyGridFragment> f31204r;

    /* renamed from: s */
    private PageFragmentAdapter3 f31205s;

    /* renamed from: t */
    private Gloading.Holder f31206t;

    /* renamed from: f */
    private int f31193f = 1;

    /* renamed from: h */
    private int f31195h = 1;

    /* renamed from: i */
    private int f31196i = 10;

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f31191d = (GridItem) getArguments().getSerializable("item");
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f31200n.setTabMode(0);
        this.f31199m.setTabMode(0);
        this.f31204r = new ArrayList<>();
        this.f31205s = new PageFragmentAdapter3(getChildFragmentManager(), this.mContext);
        final ArrayList arrayList = new ArrayList();
        arrayList.add(getString(C8607R.string.txt_avstar_popular));
        arrayList.add(getString(C8607R.string.txt_avstar_most_num));
        arrayList.add(getString(C8607R.string.txt_avstar_a_z));
        for (int i = 0; i < arrayList.size(); i++) {
            TabLayout.Tab newTab = this.f31200n.newTab();
            newTab.setCustomView(m40200a((String) arrayList.get(i)));
            this.f31200n.addTab(newTab);
        }
        this.f31200n.addOnTabSelectedListener(new TabLayout.AbstractC0415c() { // from class: com.one.cucumber.ui.avstar.AvClassifyFragment.1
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
                if (AvClassifyFragment.this.f31204r == null || AvClassifyFragment.this.f31204r.size() == 0) {
                    C10650ay.m36467a("请等待数据加载完成");
                    return;
                }
                String str = (String) arrayList.get(tab.getPosition());
                TextView textView = AvClassifyFragment.this.f31202p;
                textView.setText(str + " · ");
                C8932e.m41311a("发现", C9025c.C9058c.C9061c.f29903a, C9025c.C9058c.C9061c.f29906d, str);
                AvClassifyFragment.this.f31193f = tab.getPosition() + 1;
                AvClassifyFragment.this.m40196c().f31213a = tab.getPosition() + 1;
                AvClassifyFragment.this.m40198b();
            }
        });
        this.f31199m.addOnTabSelectedListener(new TabLayout.AbstractC0415c() { // from class: com.one.cucumber.ui.avstar.AvClassifyFragment.2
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
                int position = tab.getPosition();
                if (AvClassifyFragment.this.f31198k != null) {
                    String value = ((CupBean) AvClassifyFragment.this.f31198k.get(position)).getValue();
                    C8932e.m41311a("发现", C9025c.C9058c.C9061c.f29903a, C9025c.C9058c.C9061c.f29905c, value);
                    AvClassifyFragment.this.f31203q.setText(value);
                    C10624ag.m36654d(value);
                }
            }
        });
        this.f31206t = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.ui.avstar.AvClassifyFragment.3
            @Override // java.lang.Runnable
            public void run() {
            }
        });
        this.f31206t.showLoading();
        m40203a();
        return this.f31206t.getWrapper();
    }

    /* renamed from: a */
    public void m40203a() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29183az);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 2, new TypeToken<ArrayList<CupBean>>() { // from class: com.one.cucumber.ui.avstar.AvClassifyFragment.4
        }.getType()));
    }

    /* renamed from: a */
    public void m40199a(ArrayList<CupBean> arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                AvClassifyGridFragment avClassifyGridFragment = new AvClassifyGridFragment();
                avClassifyGridFragment.m40190a(arrayList.get(i).getKey(), this.f31193f);
                this.f31204r.add(avClassifyGridFragment);
                this.f31194g = 0;
                TabLayout.Tab newTab = this.f31199m.newTab();
                newTab.setCustomView(this.f31205s.m41835a(arrayList.get(i).getValue()));
                this.f31199m.addTab(newTab);
            }
            this.f31198k = arrayList;
            this.f31205s.m41832b(this.f31204r);
            this.f31199m.setupWithViewPager(this.f31201o);
            this.f31201o.setAdapter(this.f31205s);
            this.f31201o.setOffscreenPageLimit(this.f31204r.size());
            for (int i2 = 0; i2 < this.f31199m.getTabCount(); i2++) {
                this.f31199m.getTabAt(i2).setCustomView(this.f31205s.m41835a(arrayList.get(i2).getValue()));
            }
            this.f31199m.getTabAt(this.f31194g).select();
        }
    }

    /* renamed from: b */
    public void m40198b() {
        if (this.f31204r.size() != 0) {
            m40196c().m40193a();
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
            m40199a((ArrayList) baseModel.obj);
            this.f31206t.showLoadSuccess();
        }
    }

    /* renamed from: c */
    public AvClassifyGridFragment m40196c() {
        return this.f31204r.get(this.f31199m.getSelectedTabPosition());
    }

    /* renamed from: a */
    public View m40200a(String str) {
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
        this.f31199m = (TabLayout) findViewById(C8607R.C8610id.tabLayout_bottom);
        this.f31200n = (TabLayout) findViewById(C8607R.C8610id.tabLayout_top);
        this.f31201o = (ViewPager) findViewById(C8607R.C8610id.view_pager);
        this.f31202p = (TextView) findViewById(C8607R.C8610id.tv_tablayout_top);
        this.f31203q = (TextView) findViewById(C8607R.C8610id.tv_tablayout_bottom);
    }
}
