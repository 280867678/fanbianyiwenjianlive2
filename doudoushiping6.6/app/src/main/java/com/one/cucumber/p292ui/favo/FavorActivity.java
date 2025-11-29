package com.one.cucumber.p292ui.favo;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.flyco.tablayout.SlidingTabLayout;
import com.flyco.tablayout.p170a.AbstractC5152b;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.utils.C10650ay;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.favo.FavorActivity */
/* loaded from: classes4.dex */
public class FavorActivity extends BaseActivity {

    /* renamed from: a */
    protected TextView f31735a;

    /* renamed from: b */
    protected boolean f31736b;

    /* renamed from: c */
    protected boolean f31737c;

    /* renamed from: d */
    protected List<CommunityBean> f31738d;

    /* renamed from: e */
    private ArrayList<FavorFragment> f31739e;

    /* renamed from: f */
    private String[] f31740f;

    /* renamed from: g */
    private C9516a f31741g;

    /* renamed from: h */
    private ViewPager f31742h;

    /* renamed from: i */
    private SlidingTabLayout f31743i;

    /* renamed from: j */
    private TextView f31744j;

    /* renamed from: k */
    private TextView f31745k;

    /* renamed from: l */
    private LinearLayout f31746l;

    /* renamed from: m */
    private TextView f31747m;

    /* renamed from: n */
    private FavorFragment f31748n;

    /* renamed from: a */
    public static void m39926a(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, FavorActivity.class);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f31744j.setText(C8607R.string.function_collection);
        this.f31744j.setVisibility(0);
        this.f31744j.setVisibility(0);
        this.f31745k.setText(C8607R.string.txt_edit);
        this.f31745k.setVisibility(0);
        this.f31738d = new ArrayList();
        this.f31739e = new ArrayList<>();
        this.f31740f = new String[]{"长视频", "短视频", "GIF", "短文", "图文"};
        this.f31739e.add(FavorFragment.m39917a(1));
        this.f31739e.add(FavorFragment.m39917a(3));
        this.f31739e.add(FavorFragment.m39917a(2));
        this.f31739e.add(FavorFragment.m39917a(6));
        this.f31739e.add(FavorFragment.m39917a(5));
        this.f31748n = this.f31739e.get(0);
        this.f31741g = new C9516a(getSupportFragmentManager());
        this.f31742h.setAdapter(this.f31741g);
        this.f31743i.setViewPager(this.f31742h);
        this.f31742h.setOffscreenPageLimit(this.f31739e.size());
        this.f31743i.setOnTabSelectListener(new AbstractC5152b() { // from class: com.one.cucumber.ui.favo.FavorActivity.1
            @Override // com.flyco.tablayout.p170a.AbstractC5152b
            /* renamed from: a */
            public void mo35517a(int i) {
                FavorActivity.this.m39927a(i);
            }

            @Override // com.flyco.tablayout.p170a.AbstractC5152b
            /* renamed from: b */
            public void mo35516b(int i) {
                FavorActivity.this.m39927a(i);
                ((FavorFragment) FavorActivity.this.f31739e.get(i)).m39900l();
            }
        });
    }

    /* renamed from: a */
    public void m39927a(int i) {
        this.f31748n = this.f31739e.get(i);
        this.f31738d = this.f31748n.m39895q();
        this.f31737c = this.f31748n.m39897o();
        if (this.f31748n.m39897o()) {
            this.f31747m.setText(C8607R.string.txt_cancel_check_all);
        } else {
            this.f31747m.setText(C8607R.string.txt_check_all);
        }
        m39923b();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_feature, C8607R.C8610id.tv_check_all, C8607R.C8610id.tv_delete);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        FavorFragment favorFragment = this.f31739e.get(this.f31743i.getCurrentTab());
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_feature) {
            if (!favorFragment.m39898n()) {
                this.f31736b = !this.f31736b;
                m39919d();
            }
        } else if (id == C8607R.C8610id.tv_check_all) {
            this.f31737c = !this.f31737c;
            if (this.f31737c) {
                this.f31738d = this.f31748n.m39896p();
            } else {
                this.f31738d.clear();
            }
            this.f31748n.m39908a(this.f31737c);
            m39923b();
            this.f31748n.m39900l();
            if (this.f31737c) {
                this.f31747m.setText(C8607R.string.txt_cancel_check_all);
            } else {
                this.f31747m.setText(C8607R.string.txt_check_all);
            }
        } else if (id == C8607R.C8610id.tv_delete) {
            m39921c();
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_favor;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31742h = (ViewPager) findViewById(C8607R.C8610id.viewPager);
        this.f31743i = (SlidingTabLayout) findViewById(C8607R.C8610id.st_tab);
        this.f31744j = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f31745k = (TextView) findViewById(C8607R.C8610id.tv_feature);
        this.f31746l = (LinearLayout) findViewById(C8607R.C8610id.ll_edit);
        this.f31747m = (TextView) findViewById(C8607R.C8610id.tv_check_all);
        this.f31735a = (TextView) findViewById(C8607R.C8610id.tv_delete);
    }

    /* renamed from: com.one.cucumber.ui.favo.FavorActivity$a */
    /* loaded from: classes4.dex */
    private class C9516a extends FragmentPagerAdapter {
        public C9516a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return FavorActivity.this.f31739e.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return FavorActivity.this.f31740f[i];
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) FavorActivity.this.f31739e.get(i);
        }
    }

    /* renamed from: d */
    private void m39919d() {
        if (this.f31736b) {
            this.f31745k.setText(C8607R.string.txt_complete);
            this.f31746l.setVisibility(0);
        } else {
            this.f31745k.setText(C8607R.string.txt_edit);
            this.f31746l.setVisibility(8);
        }
        for (int i = 0; i < this.f31739e.size(); i++) {
            FavorFragment favorFragment = this.f31739e.get(i);
            favorFragment.m39901k();
            favorFragment.m39908a(false);
        }
        this.f31737c = false;
        this.f31735a.setText(C8607R.string.txt_delete);
        this.f31747m.setText(C8607R.string.txt_check_all);
        this.f31738d.clear();
    }

    /* renamed from: a */
    public void m39928a() {
        for (int i = 0; i < this.f31739e.size(); i++) {
            if (!this.f31739e.get(i).m39897o()) {
                this.f31747m.setText(C8607R.string.txt_check_all);
                this.f31737c = false;
                return;
            }
        }
        this.f31747m.setText(C8607R.string.txt_cancel_check_all);
        this.f31737c = true;
        m39923b();
    }

    /* renamed from: b */
    public void m39923b() {
        int size = this.f31738d.size();
        if (size != 0) {
            TextView textView = this.f31735a;
            textView.setText(getString(C8607R.string.txt_delete) + " (" + size + ")");
            this.f31735a.setTextColor(getResources().getColor(C8607R.color.color_FF5252));
            return;
        }
        this.f31735a.setText(getString(C8607R.string.txt_delete));
        this.f31735a.setTextColor(getResources().getColor(C8607R.color.desc));
    }

    /* renamed from: c */
    public void m39921c() {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < this.f31738d.size(); i++) {
            CommunityBean communityBean = this.f31738d.get(i);
            if (communityBean.isMySelector() && communityBean.getId() >= 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", communityBean.getId());
                    int i2 = 1;
                    if (!(this.f31743i.getCurrentTab() == 0 || this.f31743i.getCurrentTab() == 1)) {
                        i2 = 2;
                    }
                    jSONObject.put("type", i2);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jSONArray.put(jSONObject);
            }
        }
        if (jSONArray.length() == 0) {
            C10650ay.m36467a("请选择影片");
        } else {
            m39924a(jSONArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m39918e() {
        for (int i = 0; i < this.f31739e.size(); i++) {
            this.f31739e.get(i).m39899m();
        }
        this.f31736b = false;
        m39919d();
    }

    /* renamed from: a */
    private void m39924a(JSONArray jSONArray) {
        C8940b.m41306a(C8915i.f29176as, Object.class).m41250a("movIds", jSONArray.toString()).m41248b().m41253a(new RequestCallback<Object>() { // from class: com.one.cucumber.ui.favo.FavorActivity.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<Object> baseModel2, boolean z) {
                FavorActivity.this.m39918e();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<Object> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                FavorActivity.this.hideWaitingDialog();
            }
        });
    }
}
