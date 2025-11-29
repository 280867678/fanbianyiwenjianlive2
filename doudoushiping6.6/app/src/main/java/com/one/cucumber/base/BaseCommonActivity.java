package com.one.cucumber.base;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0239m;
import android.support.p022v7.app.AppCompatActivity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Toast;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.p277b.DialogC8842d;
import com.one.cucumber.p292ui.login.LoginActivity;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10630ak;
import com.one.cucumber.utils.C10633an;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.success.wtsecret.base.C11999d;

@SuppressLint({"LogNotTimber"})
/* loaded from: classes3.dex */
public abstract class BaseCommonActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: a */
    private static final int f28766a = 9999;

    /* renamed from: b */
    private final C10630ak f28767b = new C10630ak();

    /* renamed from: c */
    private String f28768c = getClass().getSimpleName();

    /* renamed from: d */
    private DialogC8842d f28769d;

    /* renamed from: e */
    private Dialog f28770e;

    /* renamed from: f */
    private AbstractC8853a f28771f;

    @AbstractC0203aa
    /* renamed from: a */
    protected abstract int mo38011a();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo38328a(View view) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo38007a(@AbstractC0208af Intent intent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo38003b() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void mo38320c() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void mo37999d() {
    }

    /* renamed from: e */
    protected void mo40262e() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public final void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        mo38006a(bundle);
        if (!mo38007a(getIntent())) {
            mo38003b();
            mo38320c();
            mo37999d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo38006a(@AbstractC0209ag Bundle bundle) {
        int a = mo38011a();
        if (a != 0) {
            setContentView(a);
        }
        View findViewById = findViewById(C8607R.C8610id.fake_status_bar);
        if (findViewById != null) {
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            layoutParams.height = CommonUtil.getStatusBarHeight(this);
            findViewById.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public void m41535a(CharSequence charSequence) {
        if (this.f28769d == null) {
            this.f28769d = new DialogC8842d(this);
        }
        this.f28769d.m41545a(charSequence);
        m41537a(this.f28769d);
    }

    /* renamed from: a */
    public void m41539a(@AbstractC0220ap int i) {
        m41535a((CharSequence) getString(i));
    }

    /* renamed from: f */
    public void m41522f() {
        m41535a((CharSequence) null);
    }

    /* renamed from: g */
    public void m41521g() {
        m41526b(this.f28769d);
    }

    /* renamed from: a */
    public void m41537a(@AbstractC0209ag Dialog dialog) {
        m41526b(this.f28770e);
        if (dialog != null && !dialog.isShowing()) {
            try {
                dialog.show();
                this.f28770e = dialog;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public void m41526b(@AbstractC0209ag Dialog dialog) {
        if (dialog != null && dialog.isShowing()) {
            try {
                dialog.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.f28770e = null;
    }

    /* renamed from: h */
    public boolean m41520h() {
        if (m41519i()) {
            return true;
        }
        LoginActivity.m39797a(this, 9999);
        return false;
    }

    /* renamed from: i */
    public boolean m41519i() {
        return !C11999d.m31839a(C10633an.m36595a().m36569e());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 9999 && i2 == -1) {
            mo40262e();
        }
    }

    /* renamed from: a */
    public void m41534a(Class<? extends Activity> cls) {
        startActivity(new Intent(this, cls));
    }

    /* renamed from: a */
    public void m41533a(Class<? extends Activity> cls, int i) {
        startActivityForResult(new Intent(this, cls), i);
    }

    /* renamed from: a */
    public void m41528a(View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                view.setOnClickListener(this);
            }
        }
    }

    /* renamed from: a */
    public void m41529a(int... iArr) {
        for (int i : iArr) {
            View findViewById = findViewById(i);
            if (findViewById != null) {
                findViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f28767b.m36599c()) {
            mo38328a(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m41527b(@AbstractC0220ap int i) {
        m41532a(getString(i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m41532a(String str) {
        if (!C11999d.m31839a(str)) {
            Toast.makeText(this, str, 1).show();
        }
    }

    /* renamed from: a */
    protected void m41530a(@AbstractC0209ag String str, String str2) {
        if (C11999d.m31839a(str)) {
            str = str2;
        }
        m41532a(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m41531a(@AbstractC0209ag String str, @AbstractC0220ap int i) {
        if (C11999d.m31839a(str)) {
            str = getString(i);
        }
        m41532a(str);
    }

    /* renamed from: a */
    public void m41536a(@AbstractC0209ag AbstractC8853a aVar) {
        if (this.f28771f != aVar) {
            this.f28771f = aVar;
        }
    }

    /* renamed from: b */
    public void m41525b(@AbstractC0209ag AbstractC8853a aVar) {
        if (this.f28771f == aVar) {
            this.f28771f = null;
        }
    }

    public void onBackPressed(View view) {
        if (this.f28767b.m36599c()) {
            onBackPressed();
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public final void onBackPressed() {
        AbstractC8853a aVar = this.f28771f;
        if (aVar == null || !aVar.mo37996a()) {
            mo39879j();
        }
    }

    /* renamed from: j */
    public void mo39879j() {
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m41524b(String str) {
        C10624ag.m36657b(mo39878k(), str);
    }

    /* renamed from: c */
    public void m41523c(String str) {
        if (str == null) {
            str = "";
        }
        this.f28768c = str;
    }

    /* renamed from: k */
    public String mo39878k() {
        return this.f28768c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public void m41518l() {
        m41538a(this, C8607R.color.dd_nav_bar_bg);
    }

    /* renamed from: a */
    private void m41538a(Activity activity, @AbstractC0239m int i) {
        Window window = activity.getWindow();
        if (Build.VERSION.SDK_INT >= 21) {
            window.setNavigationBarColor(activity.getResources().getColor(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public void m41517m() {
        C7741b.m44002a((Activity) this);
        C7741b.m44000a(this, getResources().getColor(C8607R.color.dd_page_bg), 0);
        C7741b.m43971f(this);
    }
}
