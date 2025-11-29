package com.niming.weipa.p274ui.lock;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.lili.dwalulu.R;
import com.niming.framework.p267a.XStatusBarHelper;
import com.niming.weipa.base.BaseActivity;

/* renamed from: com.niming.weipa.ui.lock.ValidatePasswordActivity */
/* loaded from: classes2.dex */
public class ValidatePasswordActivity extends BaseActivity {

    /* renamed from: a */
    public static final int f28032a = 1;

    /* renamed from: b */
    public static final int f28033b = 2;

    /* renamed from: c */
    public static final int f28034c = 42;

    /* renamed from: d */
    public static final int f28035d = 43;

    /* renamed from: e */
    private View f28036e;

    /* renamed from: f */
    private int f28037f;

    /* renamed from: g */
    private boolean f28038g;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.hp_activity_validate_gesture_password;
    }

    /* renamed from: a */
    public static void m7730a(Activity activity, int i) {
        Intent intent = new Intent(activity, ValidatePasswordActivity.class);
        intent.putExtra("type", i);
        activity.startActivityForResult(intent, 42);
    }

    /* renamed from: a */
    public static void m7729a(Activity activity, int i, boolean z) {
        Intent intent = new Intent(activity, ValidatePasswordActivity.class);
        intent.putExtra("type", i);
        intent.putExtra("isClosePassword", z);
        activity.startActivityForResult(intent, 42);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f28037f = getIntent().getIntExtra("type", 1);
        this.f28038g = getIntent().getBooleanExtra("isClosePassword", false);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        this.f28036e = findViewById(R.id.rl_root);
        XStatusBarHelper.m9747c(this.activity);
        XStatusBarHelper.m9770a(this.activity);
        XStatusBarHelper.m9750b(this.activity, this.f28036e);
        if (this.f28037f == 1) {
            m7728a(ValidateGesturePasswordFragment.m7724c(this.f28038g));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Log.d("stateless", "onNewIntent");
        super.onNewIntent(intent);
    }

    /* renamed from: a */
    public void m7728a(Fragment fragment) {
        getSupportFragmentManager().mo33999a().m33839b(R.id.container, fragment, fragment.getClass().getSimpleName()).mo33826g();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f28038g) {
            super.onBackPressed();
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        setResult(43);
        super.onDestroy();
    }
}
