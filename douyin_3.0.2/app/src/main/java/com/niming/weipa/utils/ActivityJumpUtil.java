package com.niming.weipa.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.browser.activity.AdWebGameActivity2;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.SplashAd;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p274ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.p274ui.main.MainActivity;
import com.niming.weipa.p274ui.vip.DiamondDetailActivity;
import com.niming.weipa.p274ui.vip.VipDetailActivity3;
import java.util.ArrayList;

/* renamed from: com.niming.weipa.utils.b */
/* loaded from: classes2.dex */
public class ActivityJumpUtil {
    /* renamed from: a */
    public static void m6492a(Activity activity, String str, boolean z) {
        m6491a(activity, str, z, false);
    }

    /* renamed from: a */
    public static void m6491a(final Activity activity, String str, final boolean z, final boolean z2) {
        if (str.startsWith("video://")) {
            HttpHelper2.m8877a().m8843d(Integer.valueOf(str.substring(8)).intValue(), new AbsHttpCallback() { // from class: com.niming.weipa.utils.b.1
                @Override // com.niming.weipa.p272d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        VideoDetails videoDetails = (VideoDetails) JSONUtil.m9779a(result.getData(), VideoDetails.class);
                        VideoInfo2 videoInfo2 = new VideoInfo2();
                        videoInfo2.setMu(videoDetails.getMu());
                        videoInfo2.setId(videoDetails.getId());
                        videoInfo2.setTitle(videoDetails.getTitle());
                        videoInfo2.setCover(videoDetails.getCover());
                        videoInfo2.setStatus(videoDetails.getStatus());
                        videoInfo2.setCoins(videoDetails.getCoins());
                        if (TextUtils.isEmpty(videoDetails.getMu())) {
                            videoInfo2.setSmu(videoDetails.getSmu());
                        } else {
                            videoInfo2.setSmu(videoDetails.getMu());
                        }
                        videoInfo2.setLike(videoDetails.getLike());
                        videoInfo2.setComment(videoDetails.getComment());
                        videoInfo2.setIs_free(videoDetails.getIs_free());
                        videoInfo2.setFrom(videoDetails.getFrom());
                        videoInfo2.setIs_long(videoDetails.getIs_long() ? 1 : 0);
                        videoInfo2.setUser(videoDetails.getUser());
                        videoInfo2.setDuration(videoDetails.getDuration() / 1000);
                        if (videoInfo2.getIs_long() == 1) {
                            if (z2) {
                                VideoDetailActivity.f27502c.m8348a(activity, videoInfo2, z2);
                            } else {
                                VideoDetailActivity.f27502c.m8349a(activity, videoInfo2);
                            }
                            if (z) {
                                activity.finish();
                                return;
                            }
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(videoInfo2);
                        VideoListActivity.m8048a(activity, arrayList, 0, z);
                        if (z) {
                            activity.finish();
                            return;
                        }
                        return;
                    }
                    ToastUtils.m26597a(result.getMessage());
                    if (z) {
                        MainActivity.m7649a(activity);
                        activity.finish();
                    }
                }
            });
        } else if (str.startsWith("buycoins://")) {
            if (z) {
                MainActivity.m7634b(activity, SplashAd.DIAMENT_RECHARGE_DETAIL);
                activity.finish();
                return;
            }
            DiamondDetailActivity.f28780b.m6755a(activity);
        } else if (str.startsWith("buyvip://")) {
            if (z) {
                MainActivity.m7648a(activity, "MEMBER_RECHARGE_DETAIL");
                activity.finish();
                return;
            }
            VipDetailActivity3.f28800b.m6720a(activity);
        } else if (str.startsWith("url://")) {
            try {
                activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str.substring(6))));
            } catch (Exception unused) {
                ToastUtils.m26597a("跳转失败");
            }
        } else if (str.startsWith("urlself://")) {
            try {
                AdWebGameActivity2.m9105a(activity, str.substring(10), true, false);
            } catch (Exception unused2) {
                ToastUtils.m26597a("跳转失败");
            }
        }
    }

    /* renamed from: a */
    public static void m6490a(Context context) {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.SysBean sys;
        int a = BarUtils.m26436a();
        LogUtils.m27671b("statusBarHeight= " + a);
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null && (config = authLoginDeviceModel.getConfig()) != null && (sys = config.getSys()) != null) {
            String invite_h5 = sys.getInvite_h5();
            LogUtils.m27671b("invite_h5= " + invite_h5);
            AdWebGameActivity2.m9105a(context, invite_h5 + "?height=" + SizeUtils.m26793b(a), true, false);
        }
    }
}
