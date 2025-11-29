package com.niming.weipa.p298ui.lock;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.niming.framework.p291a.XStatusBarHelper;
import com.niming.weipa.base.BaseActivity;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.lock.ValidatePasswordActivity */
/* loaded from: classes2.dex */
public class ValidatePasswordActivity extends BaseActivity {

    /* renamed from: a */
    public static final int f31043a = 1;

    /* renamed from: b */
    public static final int f31044b = 2;

    /* renamed from: c */
    public static final int f31045c = 42;

    /* renamed from: d */
    public static final int f31046d = 43;

    /* renamed from: e */
    private View f31047e;

    /* renamed from: f */
    private int f31048f;

    /* renamed from: g */
    private boolean f31049g;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.hp_activity_validate_gesture_password;
    }

    /* renamed from: a */
    public static void m8740a(Activity activity, int i) {
        Intent intent = new Intent(activity, ValidatePasswordActivity.class);
        intent.putExtra("type", i);
        activity.startActivityForResult(intent, 42);
    }

    /* renamed from: a */
    public static void m8739a(Activity activity, int i, boolean z) {
        Intent intent = new Intent(activity, ValidatePasswordActivity.class);
        intent.putExtra("type", i);
        intent.putExtra("isClosePassword", z);
        activity.startActivityForResult(intent, 42);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f31048f = getIntent().getIntExtra("type", 1);
        this.f31049g = getIntent().getBooleanExtra("isClosePassword", false);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        this.f31047e = findViewById(R.id.rl_root);
        XStatusBarHelper.m12137c(this.activity);
        XStatusBarHelper.m12160a(this.activity);
        XStatusBarHelper.m12140b(this.activity, this.f31047e);
        if (this.f31048f == 1) {
            m8738a(ValidateGesturePasswordFragment.m8734c(this.f31049g));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Log.d("stateless", "onNewIntent");
        super.onNewIntent(intent);
    }

    /* renamed from: a */
    public void m8738a(Fragment fragment) {
        getSupportFragmentManager().mo37677a().m37517b(R.id.container, fragment, fragment.getClass().getSimpleName()).mo37504g();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f31049g) {
            super.onBackPressed();
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        setResult(43);
        super.onDestroy();
    }
}
