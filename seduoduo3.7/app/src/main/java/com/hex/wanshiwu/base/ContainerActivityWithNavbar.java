package com.hex.wanshiwu.base;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.module.account.TempAccountFragment;
import com.hex.wanshiwu.module.detail.DetailBridWebView;
import com.hex.wanshiwu.module.login.LoginFragment;
import com.hex.wanshiwu.module.register.RegisterFragment;
import com.hex.wanshiwu.module.webview.BDWebChromeClient;
import com.hex.wanshiwu.module.webview.WebViewFragment;
import com.hex.wanshiwu.resetpwd.SetPwdFragment;

/* loaded from: classes2.dex */
public class ContainerActivityWithNavbar extends BaseActivityWithNavBar {
    public static final String DATA = "DATA_BUNDLE";
    public static final String KEY = "FRA_CLASS";
    public static boolean issOpen;

    /* renamed from: A */
    public FragmentManager f28553A;

    /* renamed from: a */
    public static void m14964a(Context context, Class<?> cls, Bundle bundle) {
        Intent intent = new Intent(context, ContainerActivityWithNavbar.class);
        intent.putExtra(KEY, cls.getName());
        if (bundle != null) {
            intent.putExtra(DATA, bundle);
        }
        context.startActivity(intent);
        issOpen = true;
    }

    public static void showTempAccountFragment(Context context) {
        m14964a(context, TempAccountFragment.class, null);
    }

    public static void startDetailFragment(Context context, Bundle bundle) {
        m14964a(context, DetailBridWebView.class, bundle);
        issOpen = true;
    }

    public static void startLoginFragment(Context context) {
        m14964a(context, LoginFragment.class, null);
    }

    public static void startRegisterFragment(Context context) {
        m14964a(context, RegisterFragment.class, null);
    }

    public static void startSetPwdFragment(Context context) {
        m14964a(context, SetPwdFragment.class, null);
    }

    /* renamed from: b */
    public final void m14962b(int i, Intent intent) {
        if (-1 == i) {
            m14960m();
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    BDWebChromeClient.f28682a.onReceiveValue(data);
                } else {
                    BDWebChromeClient.f28682a.onReceiveValue(null);
                }
            } else {
                BDWebChromeClient.f28682a.onReceiveValue(this.f28535z);
            }
        } else {
            BDWebChromeClient.f28682a.onReceiveValue(null);
        }
        BDWebChromeClient.f28682a = null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean bindService(Intent intent, ServiceConnection serviceConnection, int i) {
        return super.bindService(intent, serviceConnection, i);
    }

    @Override // android.app.Activity
    public void finish() {
        dismissProgressDialog();
        super.finish();
    }

    @Override // com.hex.wanshiwu.base.BaseActivity
    /* renamed from: g */
    public int mo14862g() {
        return R.layout.base_fragment_container;
    }

    @Override // com.hex.wanshiwu.base.BaseActivity
    /* renamed from: h */
    public void mo14861h() {
    }

    @Override // com.hex.wanshiwu.base.BaseActivity
    /* renamed from: i */
    public void mo14860i() {
    }

    @Override // com.hex.wanshiwu.base.BaseActivityWithNavBar
    /* renamed from: k */
    public void mo14859k() {
        this.f28533x.setBackgroundColor(ContextCompat.m40149a(this, (int) R.color.dui_huan_top_bg));
    }

    /* renamed from: l */
    public final void m14961l() {
        Fragment b = this.f28553A.m38548b(R.id.fragmentContainer);
        if (b instanceof BaseFragment) {
            ((BaseFragment) b).mo14776Na();
        }
        if (b instanceof DetailBridWebView) {
            ((WebViewFragment) b).m14773Qa();
        } else if (this.f28553A.m38487w() == 1) {
            finish();
        } else {
            snailPopBackStack();
        }
    }

    /* renamed from: m */
    public final void m14960m() {
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(this.f28535z);
        sendBroadcast(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 103) {
            return;
        }
        if (BDWebChromeClient.f28682a != null) {
            m14962b(i2, intent);
        } else if (BDWebChromeClient.f28683b != null) {
            m14965a(i2, intent);
        } else {
            Toast.makeText(this, "发生错误", 0).show();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m14961l();
    }

    @Override // com.hex.wanshiwu.base.BaseActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra(KEY);
        C4194L.m14954a("from class name is222 " + stringExtra);
        if (TextUtils.isEmpty(stringExtra)) {
            finish();
            return;
        }
        this.f28553A = getSupportFragmentManager();
        C4194L.m14954a("from class name is " + stringExtra);
        try {
            setCurrentFragment(Class.forName(stringExtra), getIntent().getBundleExtra(DATA));
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    @Override // com.hex.wanshiwu.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    public void setCurrentFragment(Class<?> cls, Bundle bundle) {
        C4194L.m14954a("from class name is " + cls.getName());
        Fragment a = Fragment.m38778a(this, cls.getName());
        if (bundle != null && bundle.size() > 0) {
            a.m38703m(bundle);
        }
        m14963a(a);
    }

    public void snailPopBackStack() {
        this.f28553A.m38596L();
    }

    /* renamed from: a */
    public final void m14963a(Fragment fragment) {
        C4194L.m14954a("from class name is commitFragment");
        if (!isFinishing()) {
            C4194L.m14954a("from class name is commitFragment isFinishing");
            FragmentTransaction b = this.f28553A.m38549b();
            b.m38373b(R.id.fragmentContainer, fragment);
            b.m38376a((String) null);
            getSupportFragmentManager().m38491u();
            b.mo38385a();
        }
    }

    /* renamed from: a */
    public final void m14965a(int i, Intent intent) {
        if (-1 == i) {
            m14960m();
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    Uri[] uriArr = {data};
                    for (Uri uri : uriArr) {
                    }
                    BDWebChromeClient.f28683b.onReceiveValue(uriArr);
                } else {
                    BDWebChromeClient.f28683b.onReceiveValue(null);
                }
            } else {
                BDWebChromeClient.f28683b.onReceiveValue(new Uri[]{this.f28535z});
            }
        } else {
            BDWebChromeClient.f28683b.onReceiveValue(null);
        }
        BDWebChromeClient.f28683b = null;
    }
}
