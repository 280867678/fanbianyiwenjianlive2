package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.SearchLabelAdapter;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.LabelSearch;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.WatchPreEvent;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.FilmTypeFragment;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10641at;
import com.one.cucumber.widget.FixTabLayout;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import org.xutils.common.util.DensityUtil;

/* renamed from: com.one.cucumber.ui.mine.WatchPrefActivity */
/* loaded from: classes4.dex */
public class WatchPrefActivity extends BackBaseActivity implements FilmTypeFragment.AbstractC9888a {

    /* renamed from: d */
    TextView f33578d;

    /* renamed from: e */
    FixTabLayout f33579e;

    /* renamed from: f */
    RecyclerView f33580f;

    /* renamed from: g */
    TextView f33581g;

    /* renamed from: h */
    LinearLayoutManager f33582h;

    /* renamed from: i */
    private SearchLabelAdapter f33583i;

    /* renamed from: j */
    private FilmTypeFragment f33584j;

    /* renamed from: k */
    private C10641at f33585k;

    /* renamed from: l */
    private boolean f33586l;

    /* renamed from: a */
    public static void m38540a(Context context, boolean z) {
        Intent intent = new Intent(context, WatchPrefActivity.class);
        intent.putExtra("comAble", z);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m38534c();
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.watch_pre;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m38533d();
    }

    /* renamed from: c */
    private void m38534c() {
        this.f33586l = getIntent().getBooleanExtra("comAble", true);
        m38535b(this.f33586l);
        this.f33585k = C10641at.m36518a(toString());
        this.f33583i = new SearchLabelAdapter(this, 1002, this.f33585k);
        this.f33579e.setTabMode(0);
        this.f33580f.setAdapter(this.f33583i);
        this.f33582h = new LinearLayoutManager(this);
        this.f33580f.setLayoutManager(this.f33582h);
        this.f33579e.setSelectedTabIndicatorWidth(DensityUtil.dip2px(20.0f));
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null && !TextUtils.isEmpty(l.getPreferenceCustom())) {
            this.f33578d.setText(l.getPreferenceCustom());
        }
        this.f33579e.addOnTabSelectedListener(new FixTabLayout.AbstractC10922c() { // from class: com.one.cucumber.ui.mine.WatchPrefActivity.1
            @Override // com.one.cucumber.widget.FixTabLayout.AbstractC10922c
            /* renamed from: b */
            public void mo35376b(FixTabLayout.C10924e eVar) {
            }

            @Override // com.one.cucumber.widget.FixTabLayout.AbstractC10922c
            /* renamed from: c */
            public void mo35375c(FixTabLayout.C10924e eVar) {
            }

            @Override // com.one.cucumber.widget.FixTabLayout.AbstractC10922c
            /* renamed from: a */
            public void mo35377a(FixTabLayout.C10924e eVar) {
                WatchPrefActivity.this.f33582h.scrollToPositionWithOffset(eVar.m35386d(), 0);
            }
        });
        this.f33580f.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.ui.mine.WatchPrefActivity.2
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                WatchPrefActivity.this.f33579e.setScrollPosition(WatchPrefActivity.this.f33582h.findFirstVisibleItemPosition(), 0.0f, true);
            }
        });
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.tv_complete, C8607R.C8610id.tv_type);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_watch_pref;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33578d = (TextView) findViewById(C8607R.C8610id.tv_type);
        this.f33579e = (FixTabLayout) findViewById(C8607R.C8610id.tabLayout);
        this.f33580f = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
        this.f33581g = (TextView) findViewById(C8607R.C8610id.tv_complete);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.tv_complete) {
            showWaitingDialog();
            C8932e.m41311a("我的", C9025c.C9102z.C9110h.f30118a, C9025c.C9102z.C9110h.f30129l);
            ArrayList<LabelSearch> a = this.f33583i.m41796a();
            String str = "";
            String str2 = str;
            for (int i = 0; i < a.size(); i++) {
                if (a.get(i) != null) {
                    ArrayList<LabelSearch.SubclassBean> subclass = a.get(i).getSubclass();
                    String str3 = str2;
                    String str4 = str;
                    for (int i2 = 0; i2 < subclass.size(); i2++) {
                        if (subclass.get(i2).isSelected()) {
                            str4 = str4 + subclass.get(i2).getId() + C16737c.f52602r;
                            str3 = str3 + subclass.get(i2).getName() + C16737c.f52602r;
                        }
                    }
                    str = str4;
                    str2 = str3;
                }
            }
            if (str.endsWith(C16737c.f52602r)) {
                str = str.substring(0, str.length() - 1);
            }
            if (str2.endsWith(C16737c.f52602r)) {
                str2 = str2.substring(0, str2.length() - 1);
            }
            String charSequence = this.f33578d.getText().toString();
            UserInfoBean l = C10633an.m36595a().m36558l();
            l.setTagNames(str2);
            l.setTagIds(str);
            l.setPreferenceCustom(charSequence);
            C10633an.m36595a().m36587a(l);
            m38537a(str, charSequence);
        } else if (id == C8607R.C8610id.tv_type) {
            if (this.f33584j == null) {
                this.f33584j = FilmTypeFragment.m38909a();
                this.f33584j.m38904a(this);
            }
            this.f33584j.m38907a(getSupportFragmentManager(), "type", C10633an.m36595a().m36558l().getPreferenceCustom());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38536a(ArrayList<LabelSearch> arrayList) {
        this.f33583i.m41792a(arrayList);
        this.f33585k.m36517a(arrayList);
        if (this.f33579e.getTabCount() == 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    FixTabLayout.C10924e b = this.f33579e.m35434b();
                    b.m35393a((CharSequence) arrayList.get(i).getPname());
                    this.f33579e.m35440a(b);
                }
            }
        }
        String tagNames = C10633an.m36595a().m36558l().getTagNames();
        if (!TextUtils.isEmpty(tagNames)) {
            m38535b(true);
            this.f33585k.m36513b(tagNames);
        } else if (TextUtils.isEmpty(this.f33578d.getText().toString().trim())) {
            m38535b(false);
            this.f33586l = false;
        } else {
            m38535b(true);
            this.f33586l = true;
        }
        this.f33580f.invalidate();
    }

    public void onEventMainThread(WatchPreEvent watchPreEvent) {
        int i = watchPreEvent.what;
        if (i == 10) {
            Toast.makeText(this.mContext, getString(C8607R.string.max_choose_label10), 0).show();
        } else if (i != 20) {
            if (i == 30) {
                m38535b(true);
                this.f33586l = true;
            }
        } else if (TextUtils.isEmpty(this.f33578d.getText().toString().trim())) {
            m38535b(false);
            this.f33586l = false;
        }
    }

    /* renamed from: b */
    private void m38535b(boolean z) {
        this.f33581g.setEnabled(z);
    }

    /* renamed from: d */
    private void m38533d() {
        C8940b.m41306a(C8915i.f29378x, LabelSearch.class).m41254a(4).m41253a(new RequestCallback<LabelSearch>() { // from class: com.one.cucumber.ui.mine.WatchPrefActivity.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<LabelSearch> baseModel2, boolean z) {
                WatchPrefActivity.this.m38536a(baseModel2.dataList);
            }
        });
    }

    @Override // com.one.cucumber.p292ui.mine.FilmTypeFragment.AbstractC9888a
    /* renamed from: a */
    public void mo38538a(String str) {
        this.f33578d.setText(str);
        if (!TextUtils.isEmpty(str)) {
            m38535b(true);
        } else if (this.f33585k.m36516b().size() > 0) {
            m38535b(true);
        } else {
            m38535b(false);
        }
    }

    /* renamed from: a */
    private void m38537a(String str, String str2) {
        C8940b.m41303c(C8915i.f29224bn).m41250a("preferenceTag", str).m41250a("preferenceCustom", str2).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.mine.WatchPrefActivity.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                WatchPrefActivity.this.finish();
            }
        });
    }
}
