package com.one.cucumber;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import co.tinode.tinodesdk.JCCoreApplication;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.base.C8855c;
import com.one.cucumber.constants.C8890b;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BannerEntityList;
import com.one.cucumber.entity.LiveGameBean;
import com.one.cucumber.entity.LiveLoginInfo;
import com.one.cucumber.entity.PatLivAdBean;
import com.one.cucumber.loading.ZoomLoader;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8946c;
import com.one.cucumber.p282e.p284b.C8943b;
import com.one.cucumber.p282e.p284b.C8944c;
import com.one.cucumber.p282e.p284b.C8945d;
import com.one.cucumber.p286f.C8961a;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p292ui.login.LoginActivity;
import com.one.cucumber.p292ui.main.IncomeActivity;
import com.one.cucumber.p292ui.mine.C9988c;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.pay.wallet.WalletActivity;
import com.one.cucumber.p292ui.seting.LanguageActivity;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10646aw;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10710o;
import com.one.cucumber.utils.C10723w;
import com.previewlibrary.C11290b;
import com.security.sdk.open.Security;
import com.tape.applet.C12143a;
import com.tomatolive.library.TomatoLiveSDK;
import com.tomatolive.library.model.BannerEntity;
import com.tomatolive.library.model.UserEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GsonUtils;
import com.tomatolive.library.utils.language.MultiLanguageUtil;
import com.umeng.commonsdk.C15964b;
import com.umeng.socialize.Config;
import com.umeng.socialize.PlatformConfig;
import com.uuzuche.lib_zxing.activity.C16570b;
import com.xiaomi.mipush.sdk.AbstractC16744j;
import com.xiaomi.mipush.sdk.C16743i;
import com.xiaomi.p442a.p443a.p444a.AbstractC16660a;
import java.util.ArrayList;
import java.util.Locale;
import jaygoo.library.m3u8downloader.C18707f;
import jaygoo.library.m3u8downloader.p476b.C18690d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.C21620x;
import org.xutils.DbManager;
import org.xutils.p603ex.DbException;
import p026c.p027a.C1002b;

/* renamed from: com.one.cucumber.a */
/* loaded from: classes3.dex */
public class C8614a {

    /* renamed from: a */
    public static boolean f27781a = true;

    /* renamed from: b */
    public static boolean f27782b = true;

    /* renamed from: c */
    public static DbManager.DaoConfig f27783c = null;

    /* renamed from: d */
    public static byte[] f27784d = null;

    /* renamed from: e */
    private static final String f27785e = "AppInitHelper";

    /* renamed from: g */
    private static long f27786g = 20190101;

    /* renamed from: h */
    private static volatile C8614a f27787h;

    /* renamed from: f */
    private ArrayList<BannerEntityList> f27788f;

    private C8614a() {
    }

    /* renamed from: a */
    public static C8614a m42038a() {
        if (f27787h == null) {
            synchronized (C8614a.class) {
                if (f27787h == null) {
                    f27787h = new C8614a();
                }
            }
        }
        return f27787h;
    }

    /* renamed from: a */
    public void m42037a(Application application) {
        C8961a.m41243a().m41242a(application);
        C8961a.m41243a().m41241a((Boolean) false);
        C8915i.m41415b().m41416a(application);
        C16570b.m22333a(application);
        C21620x.Ext.init(application);
        C12143a.m31177a(application);
        C10633an.m36579b();
        AbstractC16744j.m21631a(application, C8890b.C8898h.f28951a, C8890b.C8898h.f28952b);
        C16743i.m21656a(application, new AbstractC16660a() { // from class: com.one.cucumber.a.1
            @Override // com.xiaomi.p442a.p443a.p444a.AbstractC16660a
            /* renamed from: a */
            public void mo21114a(String str) {
            }

            @Override // com.xiaomi.p442a.p443a.p444a.AbstractC16660a
            /* renamed from: a */
            public void mo21113a(String str, Throwable th) {
                Log.e(C8614a.f27785e, str, th);
            }

            @Override // com.xiaomi.p442a.p443a.p444a.AbstractC16660a
            /* renamed from: b */
            public void mo21110b(String str) {
                Log.d(C8614a.f27785e, str);
            }
        });
        C10624ag.m36659a(false);
        C21620x.Ext.setDebug(false);
        C10710o.m36132a().m36131a(application);
        m42028b();
        C18707f.m14770a(application).m14769a(C10723w.m36016g().getAbsolutePath()).m14768a(false);
        f27784d = C18690d.m14877a(f27786g);
        Security.init(application);
        this.f27788f = new ArrayList<>();
        TomatoLiveSDK.getSingleton().initSDK(application, C8915i.f29290d, C8915i.f29343e, C10680c.m36314b(application), C8915i.m41417a(1010), C8915i.m41417a(1011), C8915i.m41417a(1012), C8915i.f29360f, "2", true, C8855c.m41488a(), C8915i.f29184b == 3, true, true, C8890b.f28917o, "2", C8915i.m41417a(1016), m42022d());
        m42036a((Context) application);
        C8946c.m41261b();
        C8945d.m41272c();
        C8943b.m41294a();
        C8944c.m41286a();
        C1002b.m70392a(new C1002b.C1004a());
        C15964b.m24696a(false);
        C15964b.m24705a(application, "59892f08310c9307b60023d0", "Umeng", 1, "669c30a9584623e70e8cd01b0381dcb4");
        JCCoreApplication.jcInitApplication(application);
        PlatformConfig.setWeixin("wxdc1e388c3822c80b", "3baf1193c85774b3fd9d18447d76cab0");
        PlatformConfig.setSinaWeibo("3921700954", "04b48b094faeb16683c32669824ebdad", "http://sns.whalecloud.com");
        PlatformConfig.setYixin("yxc0614e80c9304c11b0391514d09f13bf");
        PlatformConfig.setQQZone("100424468", "c7394704798a158208a74ab60104f0ba");
        PlatformConfig.setTwitter("3aIN7fuF685MuZ7jtXkQxalyi", "MK6FEYG63eWcpDFgRYw4w9puJhzDl0tyuqWjZ3M7XJuuG7mMbO");
        PlatformConfig.setAlipay("2015111700822536");
        PlatformConfig.setLaiwang("laiwangd497e70d4", "d497e70d4c3e4efeab1381476bac4c5e");
        PlatformConfig.setPinterest("1439206");
        PlatformConfig.setKakao("e4f60e065048eb031e235c806b31c70f");
        PlatformConfig.setDing("dingoalmlnohc0wggfedpk");
        PlatformConfig.setVKontakte("5764965", "5My6SNliAaLxEm3Lyd9J");
        PlatformConfig.setDropbox("oz8v5apet3arcdy", "h7p2pjbzkkxt02a");
        Config.DEBUG = true;
        C11290b.m34009a().m34008a(new ZoomLoader());
        C10646aw.m36481a("init");
        C8967c.m41226a(application);
    }

    /* renamed from: a */
    public void m42036a(Context context) {
        m42034a(context, m42027b(context));
    }

    /* renamed from: a */
    public static void m42034a(Context context, Locale locale) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        if (Build.VERSION.SDK_INT >= 24) {
            LocaleList localeList = new LocaleList(locale);
            LocaleList.setDefault(localeList);
            configuration.setLocales(localeList);
            context.createConfigurationContext(configuration);
            Locale.setDefault(locale);
        }
        resources.updateConfiguration(configuration, displayMetrics);
    }

    /* renamed from: b */
    public Locale m42027b(Context context) {
        int i = context.getSharedPreferences(C8911g.f28993C, 0).getInt(LanguageActivity.f34031d, 3);
        if (i == 1) {
            MultiLanguageUtil.getInstance().updateLanguage(context, 3);
            return Locale.TAIWAN;
        } else if (i != 3) {
            MultiLanguageUtil.getInstance().updateLanguage(context, 1);
            return Locale.ENGLISH;
        } else {
            MultiLanguageUtil.getInstance().updateLanguage(context, 2);
            return Locale.CHINA;
        }
    }

    /* renamed from: c */
    public Context m42023c(Context context) {
        return m42026b(context, m42027b(context));
    }

    /* renamed from: b */
    public static Context m42026b(Context context, Locale locale) {
        Locale.setDefault(locale);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(locale);
        return context.createConfigurationContext(configuration);
    }

    /* renamed from: d */
    private TomatoLiveSDK.TomatoLiveSDKCallbackListener m42022d() {
        return new TomatoLiveSDK.TomatoLiveSDKCallbackListener() { // from class: com.one.cucumber.a.2
            @Override // com.tomatolive.library.TomatoLiveSDK.TomatoLiveSDKCallbackListener
            public boolean onEnterLivePermissionListener(Context context, int i) {
                return false;
            }

            @Override // com.tomatolive.library.TomatoLiveSDK.TomatoLiveSDKCallbackListener
            public void onScoreListener(Context context) {
            }

            @Override // com.tomatolive.library.TomatoLiveSDK.TomatoLiveSDKCallbackListener
            public void onGiftRechargeListener(Context context) {
                C10624ag.m36660a("PATT", "渠道开发小组跳转充值页面");
                WalletActivity.m38330a(context);
            }

            @Override // com.tomatolive.library.TomatoLiveSDK.TomatoLiveSDKCallbackListener
            public void onLoginListener(Context context) {
                C10624ag.m36660a("PATT", "渠道开发小组跳转登陆页面");
                LoginActivity.m39795a(context);
            }

            @Override // com.tomatolive.library.TomatoLiveSDK.TomatoLiveSDKCallbackListener
            public void onIncomeWithdrawalListener(Context context) {
                C10624ag.m36660a("PATT", "渠道开发小组跳转收益提现页面");
                context.startActivity(new Intent(context, IncomeActivity.class));
            }

            @Override // com.tomatolive.library.TomatoLiveSDK.TomatoLiveSDKCallbackListener
            public void onUserOfflineListener(Context context) {
                C10624ag.m36660a("PATT", "用户被挤下线回调");
                TomatoLiveSDK.getSingleton().clearUserTokenInfo();
                LoginActivity.m39795a(context);
            }

            @Override // com.tomatolive.library.TomatoLiveSDK.TomatoLiveSDKCallbackListener
            public void onAdClickListener(Context context, String str) {
                C10624ag.m36660a("PATT", "自定义广告点击,jsonParams=" + str);
                PatLivAdBean patLivAdBean = (PatLivAdBean) BaseApplication.getGson().fromJson(str, new TypeToken<PatLivAdBean>() { // from class: com.one.cucumber.a.2.1
                }.getType());
                if (patLivAdBean != null) {
                    C8967c.m41225a(C8987b.C8988a.C8989a.f29658d);
                    C10606a.m36735a(context, patLivAdBean.convertToADBean());
                }
            }

            @Override // com.tomatolive.library.TomatoLiveSDK.TomatoLiveSDKCallbackListener
            public void onAdvChannelListener(final Context context, final String str, final TomatoLiveSDK.OnAdvChannelCallbackListener onAdvChannelCallbackListener) {
                if (C8614a.this.f27788f == null || C8614a.this.f27788f.size() == 0) {
                    C8940b.m41306a(C8915i.f29255cR, BannerEntityList.class).m41250a("type", str).m41253a(new RequestCallback<BannerEntityList>() { // from class: com.one.cucumber.a.2.2
                        @Override // com.one.cucumber.net.net2.RequestCallback
                        public void onSuccess(BaseModel2<BannerEntityList> baseModel2, boolean z) {
                            if (baseModel2.dataList == null || baseModel2.dataList.get(0) == null) {
                                onAdvChannelCallbackListener.onAdvDataSuccess(context, "");
                                return;
                            }
                            C8614a.this.f27788f.clear();
                            C8614a.this.f27788f = baseModel2.dataList;
                            C8614a.this.m42035a(context, C8614a.this.f27788f, str, onAdvChannelCallbackListener);
                        }

                        @Override // com.one.cucumber.net.net2.RequestCallback
                        public void onFail(Throwable th) {
                            super.onFail(th);
                            onAdvChannelCallbackListener.onAdvDataFail(400, th.getMessage());
                        }
                    });
                    return;
                }
                C8614a aVar = C8614a.this;
                aVar.m42035a(context, aVar.f27788f, str, onAdvChannelCallbackListener);
            }

            @Override // com.tomatolive.library.TomatoLiveSDK.TomatoLiveSDKCallbackListener
            public void onAdvChannelLiveNoticeListener(Context context, TomatoLiveSDK.OnAdvChannelCallbackListener onAdvChannelCallbackListener) {
                C10624ag.m36660a("PATT", "onAdvChannelLiveNoticeListener");
                if (onAdvChannelCallbackListener != null) {
                    onAdvChannelCallbackListener.onAdvDataSuccess(context, GsonUtils.toJson(""));
                }
            }

            @Override // com.tomatolive.library.TomatoLiveSDK.TomatoLiveSDKCallbackListener
            public void onAdvChannelHitsListener(Context context, String str, String str2) {
                C10624ag.m36660a("PATT", "onAdvChannelHitsListener");
                C10606a.m36729a(str, str2, true);
            }

            @Override // com.tomatolive.library.TomatoLiveSDK.TomatoLiveSDKCallbackListener
            public void onUserHomepageListener(Context context, UserEntity userEntity) {
                C10624ag.m36660a("PATT", "onUserHomepageListener");
                UserSpaceActivity.m38659b(context, userEntity.getUserId());
            }

            @Override // com.tomatolive.library.TomatoLiveSDK.TomatoLiveSDKCallbackListener
            public void onAppCommonCallbackListener(final Context context, int i, final TomatoLiveSDK.OnCommonCallbackListener onCommonCallbackListener) {
                switch (i) {
                    case 273:
                        C8940b.m41306a(C8915i.f29282cs, LiveLoginInfo.class).m41253a(new RequestCallback<LiveLoginInfo>() { // from class: com.one.cucumber.a.2.3
                            @Override // com.one.cucumber.net.net2.RequestCallback
                            public void onSuccess(BaseModel2<LiveLoginInfo> baseModel2, boolean z) {
                                if (baseModel2.dataList.size() > 0) {
                                    C10633an.m36595a().m36582a(C8911g.f29005O, baseModel2.dataList.get(0).getToken());
                                    C10633an.m36595a().m36591a(baseModel2.dataList.get(0));
                                    TomatoLiveSDK.OnCommonCallbackListener onCommonCallbackListener2 = onCommonCallbackListener;
                                    if (onCommonCallbackListener2 != null) {
                                        onCommonCallbackListener2.onDataSuccess(context, baseModel2.dataList.get(0).getToken());
                                    }
                                }
                            }

                            @Override // com.one.cucumber.net.net2.RequestCallback
                            public void onFail(BaseModel2<LiveLoginInfo> baseModel2, Throwable th) {
                                super.onFail(baseModel2, th);
                                TomatoLiveSDK.OnCommonCallbackListener onCommonCallbackListener2 = onCommonCallbackListener;
                                if (onCommonCallbackListener2 != null) {
                                    onCommonCallbackListener2.onDataFail(th, -1);
                                }
                            }
                        });
                        return;
                    case 274:
                        C8940b.m41306a(C8915i.f29283ct, LiveGameBean.class).m41254a(1).m41253a(new RequestCallback<LiveGameBean>() { // from class: com.one.cucumber.a.2.4
                            @Override // com.one.cucumber.net.net2.RequestCallback
                            public void onSuccess(BaseModel2<LiveGameBean> baseModel2, boolean z) {
                                if (baseModel2.dataList.size() > 0) {
                                    try {
                                        TomatoLiveSDK.getSingleton().updateGameChannelField(baseModel2.dataList.get(0).getGameChannel(), "2");
                                        JSONArray jSONArray = new JSONObject(baseModel2.result).getJSONArray("data");
                                        if (onCommonCallbackListener != null) {
                                            onCommonCallbackListener.onDataSuccess(context, jSONArray.toString());
                                        }
                                    } catch (JSONException e) {
                                        TomatoLiveSDK.OnCommonCallbackListener onCommonCallbackListener2 = onCommonCallbackListener;
                                        if (onCommonCallbackListener2 != null) {
                                            onCommonCallbackListener2.onDataFail(e, -1);
                                        }
                                    }
                                } else {
                                    TomatoLiveSDK.OnCommonCallbackListener onCommonCallbackListener3 = onCommonCallbackListener;
                                    if (onCommonCallbackListener3 != null) {
                                        onCommonCallbackListener3.onDataFail(new NullPointerException(), -1);
                                    }
                                }
                            }

                            @Override // com.one.cucumber.net.net2.RequestCallback
                            public void onFail(BaseModel2<LiveGameBean> baseModel2, Throwable th) {
                                super.onFail(baseModel2, th);
                                TomatoLiveSDK.OnCommonCallbackListener onCommonCallbackListener2 = onCommonCallbackListener;
                                if (onCommonCallbackListener2 != null) {
                                    onCommonCallbackListener2.onDataFail(th, -1);
                                }
                            }
                        });
                        return;
                    case 275:
                        C8940b.m41306a(C8915i.f29281cr, LiveLoginInfo.class).m41253a(new RequestCallback<LiveLoginInfo>() { // from class: com.one.cucumber.a.2.5
                            @Override // com.one.cucumber.net.net2.RequestCallback
                            public void onSuccess(BaseModel2<LiveLoginInfo> baseModel2, boolean z) {
                                if (baseModel2.dataList.size() > 0) {
                                    C10633an.m36595a().m36582a(C8911g.f29005O, baseModel2.dataList.get(0).getToken());
                                    C10633an.m36595a().m36591a(baseModel2.dataList.get(0));
                                    TomatoLiveSDK.OnCommonCallbackListener onCommonCallbackListener2 = onCommonCallbackListener;
                                    if (onCommonCallbackListener2 != null) {
                                        onCommonCallbackListener2.onDataSuccess(context, baseModel2.dataList.get(0).getToken());
                                    }
                                }
                            }

                            @Override // com.one.cucumber.net.net2.RequestCallback
                            public void onFail(BaseModel2<LiveLoginInfo> baseModel2, Throwable th) {
                                super.onFail(baseModel2, th);
                                TomatoLiveSDK.OnCommonCallbackListener onCommonCallbackListener2 = onCommonCallbackListener;
                                if (onCommonCallbackListener2 != null) {
                                    onCommonCallbackListener2.onDataFail(th, -1);
                                }
                            }
                        });
                        return;
                    default:
                        return;
                }
            }

            @Override // com.tomatolive.library.TomatoLiveSDK.TomatoLiveSDKCallbackListener
            public void onLiveGameJSListener(Context context, String str) {
                C10624ag.m36660a("PATT", "onLiveGameJSListener:" + str);
                if (!TextUtils.equals(str, "live_open_recharge")) {
                    return;
                }
                if (!TextUtils.isEmpty(C10633an.m36595a().m36569e())) {
                    AppUtils.onRechargeListener(context);
                } else {
                    AppUtils.onLoginListener(context);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public void m42035a(Context context, ArrayList<BannerEntityList> arrayList, String str, TomatoLiveSDK.OnAdvChannelCallbackListener onAdvChannelCallbackListener) {
        char c;
        ArrayList<BannerEntity> arrayList2 = new ArrayList<>();
        int hashCode = str.hashCode();
        if (hashCode != 55) {
            switch (hashCode) {
                case 49:
                    if (str.equals("1")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 50:
                    if (str.equals("2")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 51:
                    if (str.equals("3")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
        } else {
            if (str.equals("7")) {
                c = 3;
            }
            c = 65535;
        }
        if (c == 0) {
            arrayList2 = arrayList.get(0).recBanner;
        } else if (c == 1) {
            arrayList2 = arrayList.get(0).bigAd;
        } else if (c == 2) {
            arrayList2 = arrayList.get(0).smallAd;
        } else if (c == 3) {
            arrayList2 = arrayList.get(0).rightBottom;
        }
        if (onAdvChannelCallbackListener == null || arrayList2 == null || arrayList2.size() <= 0) {
            onAdvChannelCallbackListener.onAdvDataSuccess(context, "");
        } else {
            onAdvChannelCallbackListener.onAdvDataSuccess(context, GsonUtils.toJson(arrayList2));
        }
    }

    /* renamed from: b */
    public static void m42028b() {
        f27783c = new DbManager.DaoConfig().setDbName("download.db").setDbVersion(4).setDbOpenListener($$Lambda$a$IlQ1NVLTRf4uQIoThbxMgZcEqM.INSTANCE).setDbUpgradeListener($$Lambda$a$vU41524ZOhBTOjuVxDg9RUUEXQg.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m42030a(DbManager dbManager) {
        dbManager.getDatabase().enableWriteAheadLogging();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m42029a(DbManager dbManager, int i, int i2) {
        if (i < i2) {
            if (i == 1) {
                try {
                    dbManager.addColumn(C9988c.class, "isDouyin");
                } catch (DbException e) {
                    e.printStackTrace();
                    return;
                }
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                dbManager.addColumn(C9988c.class, "isSquareVideo");
            }
            dbManager.addColumn(C9988c.class, "payFlag");
            dbManager.addColumn(C9988c.class, "isSquareVideo");
        }
    }

    /* renamed from: c */
    public static byte[] m42024c() {
        return f27784d;
    }
}
