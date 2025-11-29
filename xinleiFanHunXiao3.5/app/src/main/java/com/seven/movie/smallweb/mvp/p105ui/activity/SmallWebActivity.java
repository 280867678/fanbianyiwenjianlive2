package com.seven.movie.smallweb.mvp.p105ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentTransaction;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alipay.sdk.sys.C1031a;
import com.common.use.util.StringUtils;
import com.facebook.common.util.UriUtil;
import com.gen.p031mh.webapp_extensions.WebApplication;
import com.gen.p031mh.webapp_extensions.activities.OpenWebActivity;
import com.gen.p031mh.webapp_extensions.activities.WebAppActivity;
import com.gen.p031mh.webapp_extensions.fragments.MainFragment;
import com.gen.p031mh.webapp_extensions.matisse.engine.impl.GlideEngine;
import com.gen.p031mh.webapps.listener.OnBackPressedListener;
import com.gen.p031mh.webapps.webEngine.impl.DefaultWebEngine;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.Preconditions;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.JcUtils;
import com.seven.movie.commondata.entity.VipChatBean;
import com.seven.movie.commonres.utils.OTCUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.user.bean.SerializableMap;
import com.seven.movie.smallweb.C5533R;
import com.seven.movie.smallweb.mvp.contract.SmallWebContract;
import com.seven.movie.smallweb.mvp.p105ui.fragment.ChargeOrderFragment;
import com.seven.movie.smallweb.mvp.presenter.SmallWebPresenter;
import com.seven.movie.smallweb.p104di.component.DaggerSmallWebComponent;
import com.slzhibo.library.p115ui.view.widget.pop.basepopup.BasePopupFlag;
import com.wuhenzhizao.titlebar.statusbar.StatusBarUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kbuild.autoconf;
import me.jessyan.autosize.AutoSizeConfig;
import me.jessyan.autosize.internal.CancelAdapt;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.SMALL_WEB_ACTIVITY)
/* renamed from: com.seven.movie.smallweb.mvp.ui.activity.SmallWebActivity */
/* loaded from: classes4.dex */
public class SmallWebActivity extends HLWBaseActivity<SmallWebPresenter> implements SmallWebContract.View, CancelAdapt {
    @BindView(2131427522)
    RelativeLayout content;
    @BindView(2131427649)
    ImageView imgClose;

    public void initOnclick() {
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    public boolean isWebview() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerSmallWebComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5533R.C5540layout.activity_small_web;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initWidget() {
        String str;
        AutoSizeConfig.getInstance().getExternalAdaptManager().addCancelAdaptOfActivity(WebAppActivity.class);
        super.initWidget();
        StatusBarUtils.setLightMode(getWindow());
        ImmersionBar.with(this).init();
        if (WebApplication.getInstance().getApplication() == null) {
            WebApplication.getInstance().init(getApplication()).setImageEngine(new GlideEngine(false)).setWebEngine(new DefaultWebEngine()).setDebug(false).setWebViewDebug(false);
        }
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        ChargeOrderFragment chargeOrderFragment = new ChargeOrderFragment();
        chargeOrderFragment.setOnBackPressedListener(new OnBackPressedListener() { // from class: com.seven.movie.smallweb.mvp.ui.activity.SmallWebActivity.1
            @Override // com.gen.p031mh.webapps.listener.OnBackPressedListener
            public void onPressed() {
                SmallWebActivity.this.onBackPressed();
            }
        });
        int intExtra = getIntent().getIntExtra("type", 0);
        HashMap hashMap = new HashMap();
        hashMap.put("id", ChannelInfoMgr.getChannelInfo().getAppletAppID());
        hashMap.put("key", ChannelInfoMgr.getChannelInfo().getAppletAppKey());
        MainFragment.setup(hashMap);
        MainFragment.setApiHost(ChannelInfoMgr.getChannelInfo().getAppletDomain());
        if (getIntent().getBooleanExtra("is_on_line", false)) {
            setH5Applets(beginTransaction, intExtra, chargeOrderFragment);
            return;
        }
        int intExtra2 = getIntent().getIntExtra("type", 0);
        if (intExtra2 == 1) {
            chargeOrderFragment.setVipChatWeb((VipChatBean) getIntent().getParcelableExtra(ApiConstant.SMALL_WEB.VIP_CHAT_PLUGIN));
            str = ChannelInfoMgr.getChannelInfo().getAgentPayAppletAlias();
        } else {
            str = getIntent().getStringExtra(ApiConstant.SMALL_WEB.ALIAS);
        }
        if (StringUtils.isNotEmpty(str)) {
            String[] split = str.split("\\?");
            if (split.length > 1) {
                str = split[0];
                chargeOrderFragment.setInitParams(getUrlParams(split[1]));
            }
        }
        if (intExtra2 == 3) {
            int intExtra3 = getIntent().getIntExtra(ApiConstant.PRICE, 0);
            int intExtra4 = getIntent().getIntExtra(ApiConstant.GOODS_ID, 0);
            if (getIntent().getIntExtra(ApiConstant.BUY_NUM, 0) == 0) {
                chargeOrderFragment.setInitParams(JcUtils.setJcBuyGoods(intExtra4 + "", intExtra3));
            } else {
                chargeOrderFragment.setInitParams(JcUtils.setJcBuyWallet(intExtra4 + "", intExtra3));
            }
        }
        if (intExtra2 == 4) {
            chargeOrderFragment.setInitParams(JcUtils.setJcOrderList());
        }
        if (intExtra2 == 6) {
            chargeOrderFragment.setInitParams(JcUtils.getJcService(getIntent().getIntExtra(ApiConstant.JC_SERVICE_TYPE, 2)));
        }
        if (intExtra2 == 5) {
            chargeOrderFragment.setInitParams(OTCUtils.getOTCUData());
        }
        chargeOrderFragment.setAppID(str);
        beginTransaction.replace(C5533R.C5538id.content, chargeOrderFragment, UriUtil.LOCAL_CONTENT_SCHEME).commitAllowingStateLoss();
        initOnclick();
    }

    public void setH5Applets(FragmentTransaction fragmentTransaction, int i, ChargeOrderFragment chargeOrderFragment) {
        chargeOrderFragment.setOnline(true);
        Map<String, Object> stringObjectMap = ((SerializableMap) getIntent().getSerializableExtra(ApiConstant.Applets.INIT_PARAMS)).getStringObjectMap();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        if (stringObjectMap.containsKey("pageOrientation")) {
            if (((String) stringObjectMap.get("pageOrientation")).equals("landscape")) {
                setRequestedOrientation(0);
            } else {
                setRequestedOrientation(1);
            }
            hashMap2.put("pageOrientation", stringObjectMap.get("pageOrientation"));
        }
        hashMap2.put("keyboardAppear", "resize");
        hashMap2.put("statusBarHidden", "true");
        hashMap.put("window", hashMap2);
        chargeOrderFragment.setOnlineConfig(hashMap);
        chargeOrderFragment.setAem(true);
        if (i == 8) {
            chargeOrderFragment.setUseApi(false);
        }
        if (i == 11) {
            chargeOrderFragment.setUseLifecycle(false);
        }
        if (stringObjectMap.containsKey("cover")) {
            chargeOrderFragment.setOnlineCover((Map) stringObjectMap.get("cover"));
        }
        String stringExtra = getIntent().getStringExtra(ApiConstant.Applets.WORK_PATH_KEY);
        if (StringUtils.isNotEmpty(stringExtra)) {
            String[] split = stringExtra.split("\\?");
            if (split.length > 1) {
                chargeOrderFragment.setInitParams(getUrlParams(split[1]));
            }
        }
        chargeOrderFragment.setWorkPath(stringExtra);
        chargeOrderFragment.initMenuClick();
        fragmentTransaction.replace(C5533R.C5538id.content, chargeOrderFragment, UriUtil.LOCAL_CONTENT_SCHEME).commitAllowingStateLoss();
    }

    public void setVGGame(String str) {
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().addFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
        }
        Intent intent = new Intent(this, OpenWebActivity.class);
        HashMap hashMap = new HashMap();
        hashMap.put("nav-bar", "transparent");
        intent.putExtra("open_url", str);
        intent.putExtra("open_option", hashMap);
        intent.putExtra("fitSystemWindow", true);
        startActivity(intent);
        finish();
    }

    public static HashMap<String, Object> getUrlParams(String str) {
        HashMap<String, Object> hashMap = new HashMap<>();
        if (StringUtils.isEmpty(str)) {
            return hashMap;
        }
        for (String str2 : str.split(C1031a.f565b)) {
            String[] split = str2.split("=");
            if (split.length == 2) {
                hashMap.put(split[0], split[1]);
            }
        }
        return hashMap;
    }

    public static File getExternalCacheDir(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), autoconf.CONFIG_USERLAND_NAME), "data"), context.getPackageName()), "cache");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public String getAssetsPath(String str) throws IOException {
        InputStream open = getAssets().open(str);
        if (open == null) {
            return null;
        }
        String str2 = (getExternalCacheDir(this).getAbsolutePath() + File.separator) + str.split("[.]")[0];
        onComplete(open, str2);
        return str2;
    }

    public void onComplete(InputStream inputStream, String str) {
        try {
            ZipInputStream zipInputStream = new ZipInputStream(inputStream);
            byte[] bArr = new byte[1024];
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    String name = nextEntry.getName();
                    if (nextEntry.isDirectory()) {
                        File file = new File(str + "/" + name);
                        if (!file.exists()) {
                            file.mkdirs();
                        } else if (!file.isDirectory()) {
                            file.delete();
                            file.mkdirs();
                        }
                    } else {
                        File file2 = new File(str + "/" + name);
                        File parentFile = file2.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdirs();
                        } else if (!parentFile.isDirectory()) {
                            parentFile.delete();
                            parentFile.mkdirs();
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        while (true) {
                            int read = zipInputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                        }
                        fileOutputStream.close();
                        zipInputStream.closeEntry();
                    }
                } else {
                    zipInputStream.close();
                    inputStream.close();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showMessage(@NonNull String str) {
        Preconditions.checkNotNull(str);
        ArmsUtils.snackbarText(str);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().post(7, EventBusHub.REFRESH_USERINFO);
        EventBus.getDefault().post(true, "data");
    }
}
