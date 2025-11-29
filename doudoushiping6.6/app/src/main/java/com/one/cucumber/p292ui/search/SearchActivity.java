package com.one.cucumber.p292ui.search;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentTransaction;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.entity.LabelSearch;
import com.one.cucumber.entity.Search;
import com.one.cucumber.entity.event.SearchEvent;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.utils.C10641at;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.one.cucumber.ui.search.SearchActivity */
/* loaded from: classes4.dex */
public class SearchActivity extends BaseActivity implements TextWatcher, View.OnKeyListener, TextView.OnEditorActionListener {

    /* renamed from: a */
    public static final String f33935a = "get_keyword";

    /* renamed from: b */
    public static final String f33936b = "get_tag";

    /* renamed from: c */
    public static final String f33937c = "get_tag_name";

    /* renamed from: d */
    public static final String f33938d = "get_type";

    /* renamed from: e */
    private static Map<String, Long> f33939e = new HashMap();

    /* renamed from: f */
    private EditText f33940f;

    /* renamed from: g */
    private ImageView f33941g;

    /* renamed from: h */
    private SearchSelectFragment f33942h;

    /* renamed from: i */
    private SearchResultFragment f33943i;

    /* renamed from: j */
    private LenovoListFragment f33944j;

    /* renamed from: k */
    private int f33945k = 2;

    /* renamed from: l */
    private boolean f33946l;

    /* renamed from: m */
    private boolean f33947m;

    /* renamed from: n */
    private boolean f33948n;

    /* renamed from: o */
    private boolean f33949o;

    /* renamed from: p */
    private C10641at f33950p;

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* renamed from: com.one.cucumber.ui.search.SearchActivity$a */
    /* loaded from: classes4.dex */
    private static class C10096a {

        /* renamed from: a */
        private static final int f33951a = 0;

        /* renamed from: b */
        private static final int f33952b = 1;

        /* renamed from: c */
        private static final int f33953c = 2;

        private C10096a() {
        }
    }

    /* renamed from: a */
    public static void m38174a(Context context) {
        if (!m38176a()) {
            Intent intent = new Intent(context, SearchActivity.class);
            intent.putExtra(f33938d, 2);
            context.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m38172a(Context context, String str) {
        if (!m38176a()) {
            Intent intent = new Intent(context, SearchActivity.class);
            intent.putExtra(f33938d, 0);
            intent.putExtra(f33935a, str);
            context.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m38173a(Context context, int i, String str) {
        if (!m38176a()) {
            Intent intent = new Intent(context, SearchActivity.class);
            intent.putExtra(f33938d, 1);
            intent.putExtra(f33936b, i);
            intent.putExtra(f33937c, str);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        setDefaultNavigationBarColor();
        Intent intent = getIntent();
        this.f33944j = LenovoListFragment.m38183a();
        this.f33943i = SearchResultFragment.m38120a();
        this.f33950p = C10641at.m36518a(toString());
        this.f33945k = intent.getIntExtra(f33938d, 2);
        getSupportFragmentManager().beginTransaction().add(C8607R.C8610id.fragment_container, this.f33943i).add(C8607R.C8610id.fragment_container, this.f33944j).commit();
        this.f33940f.setOnEditorActionListener(this);
        this.f33940f.addTextChangedListener(this);
        this.f33940f.setOnKeyListener(this);
        int i = this.f33945k;
        int i2 = 8;
        if (i == 0) {
            String stringExtra = intent.getStringExtra(f33935a);
            this.f33940f.setText(stringExtra);
            ImageView imageView = this.f33941g;
            if (!TextUtils.isEmpty(stringExtra)) {
                i2 = 0;
            }
            imageView.setVisibility(i2);
            new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.search.-$$Lambda$SearchActivity$mjUHfWU5VUNa5tL1jEc3fJAEPR0
                @Override // java.lang.Runnable
                public final void run() {
                    SearchActivity.this.m38170b();
                }
            }, 200L);
        } else if (i == 1) {
            final String stringExtra2 = intent.getStringExtra(f33937c);
            final int intExtra = intent.getIntExtra(f33936b, -1);
            this.f33940f.setText(stringExtra2);
            ImageView imageView2 = this.f33941g;
            if (!TextUtils.isEmpty(stringExtra2)) {
                i2 = 0;
            }
            imageView2.setVisibility(i2);
            new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.search.-$$Lambda$SearchActivity$3EaSc1rWb8bK1wTgJwXX1uew3Z8
                @Override // java.lang.Runnable
                public final void run() {
                    SearchActivity.this.m38169b(intExtra, stringExtra2);
                }
            }, 200L);
        } else if (i == 2) {
            this.f33942h = SearchSelectFragment.m38111a(this.f33950p);
            getSupportFragmentManager().beginTransaction().add(C8607R.C8610id.fragment_container, this.f33942h).commit();
        }
    }

    @Override // android.support.p022v7.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        int i2;
        if (i != 4 || (i2 = this.f33945k) == 0 || i2 != 2 || this.f33943i == null || !this.f33947m) {
            return super.onKeyDown(i, keyEvent);
        }
        this.f33947m = false;
        m38171a(this.f33942h);
        return true;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_search;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_search, C8607R.C8610id.iv_clear);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33940f = (EditText) findViewById(C8607R.C8610id.et_search);
        this.f33941g = (ImageView) findViewById(C8607R.C8610id.iv_clear);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            if (this.f33945k != 2 || this.f33943i == null || !this.f33947m) {
                finish();
                return;
            }
            this.f33947m = false;
            m38171a(this.f33942h);
        } else if (id == C8607R.C8610id.tv_search) {
            m38166e();
            C8932e.m41311a("首页", "搜索", C9025c.C9089w.C9097h.f30050i);
            C8967c.m41225a(C8987b.C8990b.C8991a.f29665e);
            m38170b();
        } else if (id == C8607R.C8610id.iv_clear) {
            C8932e.m41311a("首页", "搜索", C9025c.C9089w.C9097h.f30051j);
            this.f33950p.m36501h();
            SearchSelectFragment searchSelectFragment = this.f33942h;
            if (searchSelectFragment != null) {
                searchSelectFragment.m38101d(this.f33950p.m36504e());
            }
            this.f33940f.setText("");
        }
    }

    public void onEventMainThread(SearchEvent searchEvent) {
        if (searchEvent.what == 1002) {
            C10650ay.m36467a(getString(C8607R.string.max_choose_label5));
        } else if (searchEvent.what == 1001) {
            this.f33940f.setText(m38168c());
            EditText editText = this.f33940f;
            editText.setSelection(editText.getText().length());
        } else if (searchEvent.what == 1003) {
            this.f33948n = true;
            this.f33943i.m38118a(searchEvent.getKeyword());
            m38171a(this.f33943i);
            this.f33940f.setText(searchEvent.getKeyword());
            m38166e();
            hideKeyBoard(this);
            this.f33946l = true;
            this.f33947m = true;
        } else if (searchEvent.what == 1004) {
            Search search = (Search) searchEvent.getObj();
            if (search.getSrchType() == 2) {
                this.f33950p.m36519a(search);
                this.f33940f.setText(m38168c());
                EditText editText2 = this.f33940f;
                editText2.setSelection(editText2.getText().length());
                this.f33942h.m38101d(this.f33950p.m36504e());
                m38170b();
            } else if (search.getSrchType() == 1 || search.getSrchType() == 0) {
                this.f33942h.m38101d(this.f33950p.m36504e());
                String srchWord = search.getSrchWord();
                this.f33949o = true;
                this.f33940f.setText(srchWord);
                EditText editText3 = this.f33940f;
                editText3.setSelection(editText3.getText().length());
                this.f33943i.m38118a(srchWord);
                m38171a(this.f33943i);
                this.f33946l = true;
                this.f33947m = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m38170b() {
        String trim = this.f33940f.getText().toString().trim();
        if (!TextUtils.isEmpty(trim)) {
            ArrayList<Point> b = this.f33950p.m36516b();
            if (b != null && b.size() == 0 && trim.length() > 20) {
                C10650ay.m36467a(getString(C8607R.string.cant_over_text));
            } else if (C10680c.m36294f(trim)) {
                C10650ay.m36467a(getString(C8607R.string.cant_input_emoji));
            } else {
                hideKeyBoard(this);
                this.f33940f.setText(trim);
                this.f33940f.setSelection(trim.length());
                this.f33947m = true;
                m38171a(this.f33943i);
                if (b == null || b.size() <= 0) {
                    this.f33943i.m38118a(trim);
                    return;
                }
                this.f33943i.m38117a(m38167d());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38169b(int i, String str) {
        String trim = this.f33940f.getText().toString().trim();
        if (!TextUtils.isEmpty(trim)) {
            if (C10680c.m36294f(trim)) {
                C10650ay.m36467a(getString(C8607R.string.cant_input_emoji));
                return;
            }
            hideKeyBoard(this);
            this.f33940f.setText(trim);
            this.f33940f.setSelection(trim.length());
            this.f33947m = true;
            m38171a(this.f33943i);
            ArrayList<LabelSearch.SubclassBean> arrayList = new ArrayList<>();
            LabelSearch.SubclassBean subclassBean = new LabelSearch.SubclassBean();
            subclassBean.setId(i);
            subclassBean.setName(str);
            arrayList.add(subclassBean);
            this.f33943i.m38117a(arrayList);
        }
    }

    /* renamed from: c */
    private String m38168c() {
        ArrayList<Point> b = this.f33950p.m36516b();
        ArrayList<LabelSearch> e = this.f33950p.m36504e();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < b.size(); i++) {
            Point point = b.get(i);
            sb.append(e.get(point.x).getSubclass().get(point.y).getName());
            if (i != b.size() - 1) {
                sb.append("/");
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public void m38171a(Fragment fragment) {
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        SearchSelectFragment searchSelectFragment = this.f33942h;
        if (searchSelectFragment != null) {
            beginTransaction.hide(searchSelectFragment);
        }
        beginTransaction.hide(this.f33943i);
        beginTransaction.hide(this.f33944j);
        beginTransaction.show(fragment);
        beginTransaction.commit();
    }

    /* renamed from: d */
    private ArrayList<LabelSearch.SubclassBean> m38167d() {
        ArrayList<LabelSearch> e = this.f33950p.m36504e();
        ArrayList<Point> b = this.f33950p.m36516b();
        ArrayList<LabelSearch.SubclassBean> arrayList = new ArrayList<>();
        for (int i = 0; i < b.size(); i++) {
            Point point = b.get(i);
            arrayList.add(e.get(point.x).getSubclass().get(point.y));
        }
        return arrayList;
    }

    /* renamed from: e */
    private void m38166e() {
        ArrayList<LabelSearch> e = this.f33950p.m36504e();
        ArrayList<Point> b = this.f33950p.m36516b();
        if (b.size() > 0) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < b.size(); i++) {
                Point point = b.get(i);
                sb.append(e.get(point.x).getSubclass().get(point.y).getName());
                if (i != b.size() - 1) {
                    sb.append("、");
                }
            }
            C8932e.m41311a("首页", "搜索", C9025c.C9089w.C9097h.f30046e, sb.toString());
            return;
        }
        C8932e.m41311a("首页", "搜索", C9025c.C9089w.C9097h.f30045d, this.f33940f.getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C10641at.m36498k();
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0 || i != 67) {
            return false;
        }
        if (this.f33950p.m36516b().size() <= 0) {
            return this.f33940f.getText().toString().length() <= 0;
        }
        this.f33950p.m36520a(this.f33940f);
        this.f33942h.m38101d(this.f33950p.m36504e());
        return true;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 3) {
            return false;
        }
        m38166e();
        C8932e.m41311a("首页", "搜索", C9025c.C9089w.C9097h.f30050i);
        C8967c.m41225a(C8987b.C8990b.C8991a.f29665e);
        m38170b();
        return false;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.f33948n) {
            this.f33940f.setSelection(charSequence.length());
            return;
        }
        ArrayList<Point> b = this.f33950p.m36516b();
        ArrayList<LabelSearch> e = this.f33950p.m36504e();
        this.f33941g.setVisibility(!TextUtils.isEmpty(charSequence) ? 0 : 4);
        if (b.size() != 0) {
            String i4 = this.f33950p.m36500i();
            String charSequence2 = charSequence.toString();
            String replace = charSequence2.replace(i4, "");
            if (!TextUtils.isEmpty(replace)) {
                this.f33950p.m36501h();
                this.f33942h.m38101d(e);
                if (this.f33949o) {
                    this.f33940f.setSelection(charSequence.length());
                    return;
                }
                String[] b2 = C10680c.m36310b(i4, charSequence2);
                if (b2.length == 2) {
                    replace = b2[1].trim();
                }
                this.f33940f.setText(replace);
            }
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (this.f33949o) {
            this.f33949o = false;
        } else if (this.f33948n) {
            this.f33948n = false;
        } else {
            ArrayList<Point> b = this.f33950p.m36516b();
            String trim = editable.toString().trim();
            if (TextUtils.isEmpty(trim) || trim.getBytes().length < 2 || b.size() != 0) {
                Fragment fragment = this.f33942h;
                if (fragment != null) {
                    if (this.f33947m) {
                        fragment = this.f33943i;
                    }
                    m38171a(fragment);
                    return;
                }
                m38171a(this.f33943i);
            } else if (this.f33946l) {
                this.f33946l = false;
            } else {
                this.f33944j.m38181a(trim);
                m38171a(this.f33944j);
            }
        }
    }

    /* renamed from: a */
    public static boolean m38176a() {
        if (f33939e.size() > 100) {
            f33939e.clear();
        }
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str = stackTraceElement.getFileName() + stackTraceElement.getLineNumber();
        Long l = f33939e.get(str);
        long currentTimeMillis = System.currentTimeMillis();
        f33939e.put(str, Long.valueOf(currentTimeMillis));
        if (l == null) {
            l = 0L;
        }
        long longValue = currentTimeMillis - l.longValue();
        return 0 < longValue && longValue < 500;
    }
}
