package com.qq.ssw.v2.account;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p032ac.ShowAccountFragment;
import tencent.p191fc.AbstractActivityC1951m;
import tencent.p191fc.BaseFragment;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p748xb.LoginFragmentV2;
import tencent.p779yb.ResetPasswordFragmentV2;
import tencent.p810zb.RegisterFragmentV2;

/* compiled from: AccountActivity.kt */
/* renamed from: com.qq.ssw.v2.account.AccountActivity */
/* loaded from: classes.dex */
public final class AccountActivity extends AbstractActivityC1951m<BaseFragment> {

    /* renamed from: s */
    public int f2667s;

    /* renamed from: t */
    public String f2668t = "";

    public AccountActivity() {
        new LinkedHashMap();
    }

    /* renamed from: E */
    public static final Intent m11621E(Activity activity, int i) {
        return outline.m3592x0(activity, "activity", activity, AccountActivity.class, "key_activity_param_1", i);
    }

    @Override // tencent.p191fc.AbstractActivityC1951m, tencent.p191fc.SingleFragmentActivity
    /* renamed from: A */
    public int mo8579A() {
        return R.layout.activity_account;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        int intExtra = getIntent().getIntExtra("key_activity_param_1", 0);
        this.f2667s = intExtra;
        this.f2668t = intExtra != 1 ? intExtra != 2 ? intExtra != 3 ? "注册" : "帐密查看" : "修改密码" : "登录";
    }

    @Override // tencent.p191fc.AbstractActivityC1951m
    /* renamed from: C */
    public void mo8578C(FrameLayout frameLayout, ImageView imageView, TextView textView) {
        C5964j.m2153e(frameLayout, "navContainerUI");
        C5964j.m2153e(imageView, "navBackUI");
        C5964j.m2153e(textView, "navTitleUI");
        frameLayout.setBackgroundColor(getColor(R.color.self_color_000000));
    }

    @Override // tencent.p191fc.AbstractActivityC1951m
    /* renamed from: D */
    public String mo8577D() {
        return this.f2668t;
    }

    @Override // tencent.p191fc.AbstractActivityC1951m, tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.self_color_000000));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f2667s;
        if (i == 1) {
            return new LoginFragmentV2();
        }
        if (i == 2) {
            return new ResetPasswordFragmentV2();
        }
        if (i != 3) {
            return new RegisterFragmentV2();
        }
        return new ShowAccountFragment();
    }
}
