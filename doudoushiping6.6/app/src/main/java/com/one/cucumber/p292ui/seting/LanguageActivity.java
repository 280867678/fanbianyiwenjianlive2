package com.one.cucumber.p292ui.seting;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.constants.C8890b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.main.MainActivity;
import com.one.cucumber.utils.C10633an;
import com.tomatolive.library.utils.language.MultiLanguageUtil;

/* renamed from: com.one.cucumber.ui.seting.LanguageActivity */
/* loaded from: classes3.dex */
public class LanguageActivity extends BackBaseActivity {

    /* renamed from: d */
    public static String f34031d = "language";

    /* renamed from: e */
    public static final int f34032e = 1;

    /* renamed from: f */
    public static final int f34033f = 2;

    /* renamed from: g */
    public static final int f34034g = 3;

    /* renamed from: h */
    TextView f34035h;

    /* renamed from: i */
    TextView f34036i;

    /* renamed from: j */
    TextView f34037j;

    /* renamed from: k */
    private Drawable f34038k;

    /* renamed from: a */
    public static void m38099a(Context context) {
        context.startActivity(new Intent(context, LanguageActivity.class));
    }

    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int b = C10633an.m36595a().m36576b(f34031d, C8890b.f28913k);
        this.f34038k = getResources().getDrawable(C8607R.C8609drawable.common_icon_selected_circle_yellow);
        Drawable drawable = this.f34038k;
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), this.f34038k.getMinimumHeight());
        if (b == 1) {
            C8932e.m41311a("我的", C9025c.C9102z.C9117o.f30200a, C9025c.C9102z.C9117o.f30206g, "繁體中文");
            this.f34035h.setCompoundDrawables(null, null, this.f34038k, null);
        } else if (b == 2) {
            C8932e.m41311a("我的", C9025c.C9102z.C9117o.f30200a, C9025c.C9102z.C9117o.f30206g, "English");
            this.f34036i.setCompoundDrawables(null, null, this.f34038k, null);
        } else if (b == 3) {
            C8932e.m41311a("我的", C9025c.C9102z.C9117o.f30200a, C9025c.C9102z.C9117o.f30206g, "简体中文");
            this.f34037j.setCompoundDrawables(null, null, this.f34038k, null);
        }
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.language_setting;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_language;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.tv_tr_chinese, C8607R.C8610id.tv_english, C8607R.C8610id.tv_sim_chinese);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34035h = (TextView) findViewById(C8607R.C8610id.tv_tr_chinese);
        this.f34036i = (TextView) findViewById(C8607R.C8610id.tv_english);
        this.f34037j = (TextView) findViewById(C8607R.C8610id.tv_sim_chinese);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        int i = 3;
        if (id == C8607R.C8610id.tv_tr_chinese) {
            C10633an.m36595a().m36584a(f34031d, 1);
        } else if (id == C8607R.C8610id.tv_english) {
            C10633an.m36595a().m36584a(f34031d, 2);
            i = 1;
        } else if (id == C8607R.C8610id.tv_sim_chinese) {
            C10633an.m36595a().m36584a(f34031d, 3);
            i = 2;
        }
        MultiLanguageUtil.getInstance().updateLanguage(this, i);
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(268468224);
        startActivity(intent);
    }
}
