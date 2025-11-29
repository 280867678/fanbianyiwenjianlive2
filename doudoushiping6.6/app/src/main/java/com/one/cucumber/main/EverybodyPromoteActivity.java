package com.one.cucumber.main;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.ParamBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.utils.C10633an;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;

/* loaded from: classes4.dex */
public class EverybodyPromoteActivity extends FragmentActivity {

    /* renamed from: a */
    private TextView f30263a;

    /* renamed from: b */
    private TextView f30264b;

    /* renamed from: c */
    private ParamBean f30265c;

    /* renamed from: d */
    private UserInfoBean f30266d;

    /* renamed from: e */
    private RelativeLayout f30267e;

    /* renamed from: a */
    public static void m41133a(@AbstractC0208af Context context) {
        context.startActivity(new Intent(context, EverybodyPromoteActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(m41134a());
        C7741b.m43974d(this, this.f30267e);
        C7741b.m43971f(this);
        m41131c();
        getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.container, EverybodyPromoteFragment.m41130a()).commit();
        this.f30265c = C10633an.m36595a().m36553q();
        this.f30266d = C10633an.m36595a().m36558l();
        m41132b();
    }

    /* renamed from: a */
    public int m41134a() {
        return C8607R.C8611layout.activity_everybody_promote;
    }

    /* renamed from: b */
    public void m41132b() {
        findViewById(C8607R.C8610id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.EverybodyPromoteActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EverybodyPromoteActivity.this.finish();
            }
        });
        View findViewById = findViewById(C8607R.C8610id.fake_status_bar);
        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
        layoutParams.height = CommonUtil.getStatusBarHeight(this);
        findViewById.setLayoutParams(layoutParams);
    }

    /* renamed from: c */
    protected void m41131c() {
        if (Build.VERSION.SDK_INT >= 21) {
            getWindow().addFlags(134217728);
            getWindow().setNavigationBarColor(getResources().getColor(C8607R.color.transparent));
        }
    }
}
