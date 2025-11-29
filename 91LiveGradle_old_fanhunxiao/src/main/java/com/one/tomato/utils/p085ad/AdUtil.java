package com.one.tomato.utils.p085ad;

import android.app.Activity;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.luck.picture.lib.permissions.RxPermissions;
import com.one.tomato.entity.p079db.AdPage;
import com.one.tomato.entity.p079db.SubGamesBean;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.p080ui.cinema.view.CinemaDetailActivity;
import com.one.tomato.mvp.p080ui.cinema.view.CinemaHotCompilationDetailActivity;
import com.one.tomato.thirdpart.tomatolive.TomatoLiveSDKUtils;
import com.one.tomato.thirdpart.webapp.WebAppUtil;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DataUploadUtil;
import com.one.tomato.utils.GameUtils;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.ToastUtil;
import com.totfq.liverr.R;
import java.util.HashMap;
import p114io.reactivex.Observer;
import p114io.reactivex.disposables.Disposable;

/* renamed from: com.one.tomato.utils.ad.AdUtil */
public class AdUtil {
    private Activity activity;
    private WebAppUtil webAppUtil = new WebAppUtil();

    public AdUtil(@Nullable Activity activity2) {
        this.activity = activity2;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0186, code lost:
        if (r0.equals("1") != false) goto L_0x018a;
     */
    public void clickAd(AdPage adPage) {
        int adType = adPage.getAdType();
        char c = 0;
        if (adType == 1) {
            String adJumpModule = adPage.getAdJumpModule();
            String adJumpDetail = adPage.getAdJumpDetail();
            LogUtil.m2060i("广告点击跳转站内：adJumpModule = " + adJumpModule + ", adJumpDetail = " + adJumpDetail);
            switch (adJumpModule.hashCode()) {
                case 49:
                    break;
                case 50:
                    if (adJumpModule.equals("2")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 51:
                    if (adJumpModule.equals("3")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 52:
                    if (adJumpModule.equals("4")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (!(c == 0 || c == 1)) {
                if (c == 2) {
                    CinemaHotCompilationDetailActivity.Companion.startAct(this.activity, Integer.parseInt(adJumpDetail));
                } else if (c == 3 && !TextUtils.isEmpty(adJumpDetail)) {
                    try {
                        CinemaDetailActivity.Companion.startAct(this.activity, Integer.parseInt(adJumpDetail));
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                }
            }
        } else if (adType == 2) {
            String adLink = adPage.getAdLink();
            LogUtil.m2060i("广告点击跳转站外：url = " + adLink);
            if (!TextUtils.isEmpty(adLink)) {
                if (adLink.endsWith(".apk")) {
                    downloadApk(adLink);
                } else {
                    AppUtil.startActionView(adPage.getOpenType(), adLink, this.activity);
                }
            } else {
                return;
            }
        } else if (adType == 3) {
            String adLink2 = adPage.getAdLink();
            LogUtil.m2060i("广告点击跳转小程序：webAppParam = " + adLink2);
            if (!TextUtils.isEmpty(adLink2)) {
                String[] split = adLink2.split(";");
                if (split.length >= 4) {
                    HashMap<String, String> hashMap = new HashMap<>();
                    hashMap.put("alias", split[0]);
                    hashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, split[1]);
                    hashMap.put("host", split[2]);
                    hashMap.put("key", split[3]);
                    HashMap<String, String> hashMap2 = new HashMap<>();
                    if (split.length == 5) {
                        hashMap2.put("appid", split[4]);
                        hashMap2.put("packageId", split[4]);
                    }
                    if (this.webAppUtil == null) {
                        this.webAppUtil = new WebAppUtil();
                    }
                    this.webAppUtil.startWebAppActivity(this.activity, hashMap, hashMap2);
                } else {
                    return;
                }
            } else {
                return;
            }
        } else if (adType == 10) {
            String adGameId = adPage.getAdGameId();
            LogUtil.m2060i("广告点击跳转直播间：liveId = " + adGameId);
            if (!TextUtils.isEmpty(adGameId)) {
                TomatoLiveSDKUtils.getSingleton().startLiveActivity(this.activity, adGameId);
            } else {
                return;
            }
        } else if (adType == 11) {
            String adGameJson = adPage.getAdGameJson();
            LogUtil.m2060i("广告点击跳转游戏：gameBeanJson = " + adGameJson);
            if (!TextUtils.isEmpty(adGameJson)) {
                GameUtils.INSTANCE.clickGame(this.activity, (SubGamesBean) BaseApplication.getGson().fromJson(adGameJson, SubGamesBean.class));
            } else {
                return;
            }
        }
        if (adPage.getAdId() > 0) {
            DataUploadUtil.uploadAD(adPage.getAdId(), 2);
        }
    }

    private void downloadApk(final String str) {
        Activity activity2 = this.activity;
        if (activity2 != null) {
            new RxPermissions(activity2).request("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE").subscribe(new Observer<Boolean>(this) {
                /* class com.one.tomato.utils.p085ad.AdUtil.C26781 */

                @Override // p114io.reactivex.Observer
                public void onComplete() {
                }

                @Override // p114io.reactivex.Observer
                public void onError(Throwable th) {
                }

                @Override // p114io.reactivex.Observer
                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(Boolean bool) {
                    if (bool.booleanValue()) {
                        AdApkDownloadUtil.getInstance().downloadApk(str);
                    } else {
                        ToastUtil.showCenterToast((int) R.string.permission_storage);
                    }
                }
            });
        }
    }
}
