package com.seven.movie.smallweb.mvp.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import android.os.Environment;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alipay.sdk.sys.a;
import com.common.use.util.StringUtils;
import com.facebook.common.util.UriUtil;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapp_extensions.activities.OpenWebActivity;
import com.gen.mh.webapp_extensions.activities.WebAppActivity;
import com.gen.mh.webapp_extensions.fragments.MainFragment;
import com.gen.mh.webapp_extensions.matisse.engine.impl.GlideEngine;
import com.gen.mh.webapps.webEngine.impl.DefaultWebEngine;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.Preconditions;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.JcUtils;
import com.seven.movie.commondata.entity.VipChatBean;
import com.seven.movie.commonres.utils.OTCUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ApiConstant.Applets;
import com.seven.movie.commonservice.api.ApiConstant.SMALL_WEB;
import com.seven.movie.commonservice.user.bean.SerializableMap;
import com.seven.movie.smallweb.R;
import com.seven.movie.smallweb.di.component.DaggerSmallWebComponent;
import com.seven.movie.smallweb.mvp.contract.SmallWebContract.View;
import com.seven.movie.smallweb.mvp.presenter.SmallWebPresenter;
import com.seven.movie.smallweb.mvp.ui.fragment.ChargeOrderFragment;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;
import com.wuhenzhizao.titlebar.statusbar.StatusBarUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kbuild.autoconf;
import me.jessyan.autosize.AutoSizeConfig;
import me.jessyan.autosize.internal.CancelAdapt;
import org.simple.eventbus.EventBus;

@Route(path = "/smallweb/SmallWebActivity")
public class SmallWebActivity extends HLWBaseActivity<SmallWebPresenter> implements View, CancelAdapt {
    @BindView(2131427522)
    RelativeLayout content;
    @BindView(2131427649)
    ImageView imgClose;

    public void initOnclick() {
    }

    public boolean isWebview() {
        return true;
    }

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerSmallWebComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_small_web;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected void initWidget() {
        AutoSizeConfig.getInstance().getExternalAdaptManager().addCancelAdaptOfActivity(WebAppActivity.class);
        super.initWidget();
        StatusBarUtils.setLightMode(getWindow());
        ImmersionBar.with(this).init();
        if (WebApplication.getInstance().getApplication() == null) {
            WebApplication.getInstance().init(getApplication()).setImageEngine(new GlideEngine(false)).setWebEngine(new DefaultWebEngine()).setDebug(false).setWebViewDebug(false);
        }
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        Fragment chargeOrderFragment = new ChargeOrderFragment();
        chargeOrderFragment.setOnBackPressedListener(new SmallWebActivity$1(this));
        String str = "type";
        int intExtra = getIntent().getIntExtra(str, 0);
        Map hashMap = new HashMap();
        hashMap.put("id", ChannelInfoMgr.getChannelInfo().getAppletAppID());
        hashMap.put("key", ChannelInfoMgr.getChannelInfo().getAppletAppKey());
        MainFragment.setup(hashMap);
        MainFragment.setApiHost(ChannelInfoMgr.getChannelInfo().getAppletDomain());
        if (getIntent().getBooleanExtra("is_on_line", false)) {
            setH5Applets(beginTransaction, intExtra, chargeOrderFragment);
            return;
        }
        String agentPayAppletAlias;
        intExtra = getIntent().getIntExtra(str, 0);
        if (intExtra == 1) {
            chargeOrderFragment.setVipChatWeb((VipChatBean) getIntent().getParcelableExtra(SMALL_WEB.VIP_CHAT_PLUGIN));
            agentPayAppletAlias = ChannelInfoMgr.getChannelInfo().getAgentPayAppletAlias();
        } else {
            agentPayAppletAlias = getIntent().getStringExtra(SMALL_WEB.ALIAS);
        }
        if (StringUtils.isNotEmpty(agentPayAppletAlias)) {
            String[] split = agentPayAppletAlias.split("\\?");
            if (split.length > 1) {
                agentPayAppletAlias = split[0];
                chargeOrderFragment.setInitParams(getUrlParams(split[1]));
            }
        }
        if (intExtra == 3) {
            int intExtra2 = getIntent().getIntExtra(ApiConstant.PRICE, 0);
            int intExtra3 = getIntent().getIntExtra(ApiConstant.GOODS_ID, 0);
            String str2 = "";
            StringBuilder stringBuilder;
            if (getIntent().getIntExtra(ApiConstant.BUY_NUM, 0) == 0) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(intExtra3);
                stringBuilder.append(str2);
                chargeOrderFragment.setInitParams(JcUtils.setJcBuyGoods(stringBuilder.toString(), intExtra2));
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(intExtra3);
                stringBuilder.append(str2);
                chargeOrderFragment.setInitParams(JcUtils.setJcBuyWallet(stringBuilder.toString(), intExtra2));
            }
        }
        if (intExtra == 4) {
            chargeOrderFragment.setInitParams(JcUtils.setJcOrderList());
        }
        if (intExtra == 6) {
            chargeOrderFragment.setInitParams(JcUtils.getJcService(getIntent().getIntExtra(ApiConstant.JC_SERVICE_TYPE, 2)));
        }
        if (intExtra == 5) {
            chargeOrderFragment.setInitParams(OTCUtils.getOTCUData());
        }
        chargeOrderFragment.setAppID(agentPayAppletAlias);
        beginTransaction.replace(R.id.content, chargeOrderFragment, UriUtil.LOCAL_CONTENT_SCHEME).commitAllowingStateLoss();
        initOnclick();
    }

    public void setH5Applets(FragmentTransaction fragmentTransaction, int i, ChargeOrderFragment chargeOrderFragment) {
        chargeOrderFragment.setOnline(true);
        Map stringObjectMap = ((SerializableMap) getIntent().getSerializableExtra(Applets.INIT_PARAMS)).getStringObjectMap();
        Map hashMap = new HashMap();
        Map hashMap2 = new HashMap();
        String str = "pageOrientation";
        if (stringObjectMap.containsKey(str)) {
            if (((String) stringObjectMap.get(str)).equals("landscape")) {
                setRequestedOrientation(0);
            } else {
                setRequestedOrientation(1);
            }
            hashMap2.put(str, stringObjectMap.get(str));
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
        i = "cover";
        if (stringObjectMap.containsKey(i)) {
            chargeOrderFragment.setOnlineCover((Map) stringObjectMap.get(i));
        }
        i = getIntent().getStringExtra(Applets.WORK_PATH_KEY);
        if (StringUtils.isNotEmpty(i)) {
            String[] split = i.split("\\?");
            if (split.length > 1) {
                chargeOrderFragment.setInitParams(getUrlParams(split[1]));
            }
        }
        chargeOrderFragment.setWorkPath(i);
        chargeOrderFragment.initMenuClick();
        fragmentTransaction.replace(R.id.content, chargeOrderFragment, UriUtil.LOCAL_CONTENT_SCHEME).commitAllowingStateLoss();
    }

    public void setVGGame(String str) {
        if (VERSION.SDK_INT >= 19) {
            getWindow().addFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
        }
        Intent intent = new Intent(this, OpenWebActivity.class);
        Serializable hashMap = new HashMap();
        hashMap.put("nav-bar", "transparent");
        intent.putExtra("open_url", str);
        intent.putExtra("open_option", hashMap);
        intent.putExtra("fitSystemWindow", true);
        startActivity(intent);
        finish();
    }

    public static HashMap<String, Object> getUrlParams(String str) {
        HashMap<String, Object> hashMap = new HashMap();
        if (StringUtils.isEmpty(str)) {
            return hashMap;
        }
        str = str.split(a.b);
        for (String split : str) {
            String[] split2 = split.split("=");
            if (split2.length == 2) {
                hashMap.put(split2[0], split2[1]);
            }
        }
        return hashMap;
    }

    public static File getExternalCacheDir(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), autoconf.CONFIG_USERLAND_NAME), "data"), context.getPackageName()), "cache");
        return (file.exists() == null && file.mkdirs() == null) ? null : file;
    }

    public String getAssetsPath(String str) throws IOException {
        InputStream open = getAssets().open(str);
        if (open == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getExternalCacheDir(this).getAbsolutePath());
        stringBuilder.append(File.separator);
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(stringBuilder2);
        stringBuilder3.append(str.split("[.]")[0]);
        str = stringBuilder3.toString();
        onComplete(open, str);
        return str;
    }

    public void onComplete(InputStream inputStream, String str) {
        try {
            ZipInputStream zipInputStream = new ZipInputStream(inputStream);
            byte[] bArr = new byte[1024];
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    String name = nextEntry.getName();
                    String str2 = "/";
                    StringBuilder stringBuilder;
                    File file;
                    if (nextEntry.isDirectory()) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(str2);
                        stringBuilder.append(name);
                        file = new File(stringBuilder.toString());
                        if (!file.exists()) {
                            file.mkdirs();
                        } else if (!file.isDirectory()) {
                            file.delete();
                            file.mkdirs();
                        }
                    } else {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(str2);
                        stringBuilder.append(name);
                        file = new File(stringBuilder.toString());
                        File parentFile = file.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdirs();
                        } else if (!parentFile.isDirectory()) {
                            parentFile.delete();
                            parentFile.mkdirs();
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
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
        } catch (InputStream inputStream2) {
            inputStream2.printStackTrace();
        }
    }

    public void showMessage(@NonNull String str) {
        Preconditions.checkNotNull(str);
        ArmsUtils.snackbarText(str);
    }

    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().post(Integer.valueOf(7), EventBusHub.REFRESH_USERINFO);
        EventBus.getDefault().post(Boolean.valueOf(true), "data");
    }
}
