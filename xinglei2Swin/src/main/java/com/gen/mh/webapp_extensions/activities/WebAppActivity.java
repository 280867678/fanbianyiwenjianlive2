package com.gen.mh.webapp_extensions.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.gen.mh.webapp_extensions.IActivityConfig;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.fragments.MainFragment;
import com.gen.mh.webapp_extensions.fragments.WebAppFragment;
import com.gen.mh.webapp_extensions.listener.ErrorEventListener;
import com.gen.mh.webapp_extensions.utils.DeviceUtils;
import com.gen.mh.webapp_extensions.utils.Tool;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.WACrypto;
import com.gyf.immersionbar.ImmersionBar;
import java.util.HashMap;
import java.util.Map;

public class WebAppActivity extends AppCompatActivity implements IActivityConfig {
    public static final String AEM = "is_use_aem";
    public static final String APP_ID_KEY = "appID";
    public static final String CLOSE_BUTTON_HIDDEN = "close_button_hidden";
    public static final String CONTAINER_ID = "container_id";
    public static final String DEFAULT_ID_KEY = "defaultID";
    public static final String DEFAULT_PATH_KEY = "defaultsPath";
    public static final String FRAGMENT_CLASS_KEY = "FragmentClass";
    public static final String INIT_PARAMS = "initParams";
    public static final String IS_ON_LINE = "is_on_line";
    public static final String ON_LINE_CONFIG = "on_line_config";
    public static final String ON_LINE_COVER = "on_line_cover";
    public static final String ON_LINE_CRYPTO = "on_line_crypto";
    public static final String WINDOW_FEATURE = "window_feature";
    public static final String WORK_PATH_KEY = "workPath";
    ErrorEventListener e = new WebAppActivity$2(this);
    WebAppFragment fragment;

    protected void onCreate(@Nullable Bundle bundle) {
        requestWindowFeature(1);
        Intent intent = getIntent();
        String str = "on_line_config";
        if (intent.hasExtra(str)) {
            Map map = (Map) intent.getSerializableExtra(str);
            if (map != null) {
                String str2 = "window";
                if (map.containsKey(str2)) {
                    map = (Map) map.get(str2);
                    str2 = "pageOrientation";
                    if (map.containsKey(str2)) {
                        Tool.checkOrientation(map.get(str2).toString(), this);
                    }
                }
            }
        }
        super.onCreate(bundle);
        bundle = new StringBuilder();
        bundle.append("WebAppActivity height = ");
        bundle.append(DeviceUtils.getScreenHeight(this));
        Logger.i("ScreenHeight", bundle.toString());
        bundle = new StringBuilder();
        bundle.append("WebAppActivity Width = ");
        bundle.append(DeviceUtils.getScreenWidth(this));
        Logger.i("ScreenWidth", bundle.toString());
        setContentView(R.layout.web_sdk_app_activity);
        if (intent != null) {
            bundle = FRAGMENT_CLASS_KEY;
            if (intent.hasExtra(bundle)) {
                try {
                    this.fragment = (WebAppFragment) Class.forName(intent.getStringExtra(bundle)).newInstance();
                } catch (Bundle bundle2) {
                    bundle2.printStackTrace();
                }
            }
        }
        if (this.fragment == null) {
            this.fragment = new MainFragment();
        }
        this.fragment.setOnBackPressedListener(new WebAppActivity$1(this));
        if (intent != null) {
            bundle2 = "is_on_line";
            if (intent.hasExtra(bundle2)) {
                this.fragment.setOnline(intent.getBooleanExtra(bundle2, false));
            }
            bundle2 = ON_LINE_CRYPTO;
            if (intent.hasExtra(bundle2)) {
                this.fragment.setOnLineCrypto((WACrypto) intent.getSerializableExtra(bundle2));
            }
            if (intent.hasExtra(str) != null) {
                this.fragment.setOnlineConfig((Map) intent.getSerializableExtra(str));
            }
            bundle2 = ON_LINE_COVER;
            if (intent.hasExtra(bundle2)) {
                this.fragment.setOnlineCover((Map) intent.getSerializableExtra(bundle2));
            }
            bundle2 = AEM;
            if (intent.hasExtra(bundle2)) {
                this.fragment.setAem(intent.getBooleanExtra(bundle2, false));
            }
            bundle2 = new Bundle();
            bundle2.putInt(CONTAINER_ID, R.id.main_container);
            str = "webapp_opener_id";
            if (intent.hasExtra(str)) {
                bundle2.putInt(str, intent.getIntExtra(str, -1));
            }
            this.fragment.setArguments(bundle2);
            bundle2 = DEFAULT_PATH_KEY;
            if (intent.hasExtra(bundle2)) {
                this.fragment.setDefaultsPath(intent.getStringExtra(bundle2));
                this.fragment.setLocalDefaults(true);
            }
            bundle2 = WORK_PATH_KEY;
            if (intent.hasExtra(bundle2)) {
                this.fragment.setWorkPath(intent.getStringExtra(bundle2));
            }
            bundle2 = APP_ID_KEY;
            if (intent.hasExtra(bundle2)) {
                this.fragment.setAppID(intent.getStringExtra(bundle2));
            }
            bundle2 = DEFAULT_ID_KEY;
            if (intent.hasExtra(bundle2)) {
                this.fragment.setDefaultsID(intent.getStringExtra(bundle2));
            }
            if (intent.hasExtra(INIT_PARAMS) != null) {
                this.fragment.setInitParams((HashMap) intent.getSerializableExtra(INIT_PARAMS));
            }
            if (intent.hasExtra(CLOSE_BUTTON_HIDDEN) != null) {
                this.fragment.setCloseButtonHidden(intent.getBooleanExtra(CLOSE_BUTTON_HIDDEN, false));
            }
            getWindow().clearFlags(1024);
            ImmersionBar.with((Activity) this).statusBarDarkFont(true).init();
            if (intent.hasExtra(WINDOW_FEATURE) != null) {
                checkConfig(intent.getIntExtra(WINDOW_FEATURE, 0));
            }
        }
        getSupportFragmentManager().beginTransaction().add(R.id.main_container, this.fragment).commitAllowingStateLoss();
    }

    public void addEventListener() {
        WebAppFragment webAppFragment = this.fragment;
        if (webAppFragment != null) {
            webAppFragment.addEventListener(this.e);
        }
    }

    public void removeEventListener() {
        WebAppFragment webAppFragment = this.fragment;
        if (webAppFragment != null) {
            webAppFragment.removeEventListener(this.e);
        }
    }

    public void checkConfig(int i) {
        if (i != 0) {
            if ((i & 1) != 0) {
                getWindow().setFlags(1024, 1024);
            } else if ((i & 2) != 0) {
                getWindow().clearFlags(1024);
            }
            if ((i & 4) != 0) {
                setRequestedOrientation(1);
            } else if ((i & 8) != 0) {
                setRequestedOrientation(0);
            }
            if ((i & 16) != 0) {
                ImmersionBar.with((Activity) this).statusBarDarkFont(false).init();
            } else if ((i & 32) != 0) {
                ImmersionBar.with((Activity) this).statusBarDarkFont(true).init();
            }
        }
    }

    public void onBackPressed() {
        Tool.getTopFragment(getSupportFragmentManager()).onBackPressed();
    }
}
