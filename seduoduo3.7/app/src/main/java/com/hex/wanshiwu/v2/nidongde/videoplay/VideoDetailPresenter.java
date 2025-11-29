package com.hex.wanshiwu.v2.nidongde.videoplay;

import android.app.Activity;
import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.face.IVideo;
import com.fanchen.imovie.retrofit.RetrofitManager;
import com.fanchen.imovie.retrofit.callback.RefreshCallback;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.engine.bale.BaleService;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.HongXingService;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.request.HongXingDetailRequest;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.request.HongXingLiveDetailRequest;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeService;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMi;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiService;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.detail.request.MaoMiDetailRequest;
import com.hex.wanshiwu.v2.nidongde.engine.meimeng.MeiMengService;
import com.hex.wanshiwu.v2.nidongde.engine.p355cm.CMService;
import com.hex.wanshiwu.v2.nidongde.engine.qiukui.QiuKuiShiPinService;
import com.hex.wanshiwu.v2.nidongde.engine.sebo.SeBoService;
import com.hex.wanshiwu.v2.nidongde.engine.taiyang.TaiYangService;
import com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.WoWoSheQuService;
import com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.request.WoWoVideoDetailRequest;
import com.hex.wanshiwu.v2.nidongde.engine.xiangjiao.XiagnjiaoImpl;
import com.hex.wanshiwu.v2.nidongde.engine.xiangjiao.XiangjiaoService;
import com.hex.wanshiwu.v2.nidongde.engine.xiaozhu.XiaoZhuShiPinService;
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XFBHandler;
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XingFuBaoService;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeParser;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeRequestUrlBuilder;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeService;
import com.hex.wanshiwu.v2.nidongde.engine.yumi.YuMiService;
import com.hex.wanshiwu.v2.nidongde.engine.zhibo.ZhiBoService;
import com.hex.wanshiwu.v2.nidongde.hongxing.util.HXUtil;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengService;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMVideoDetailRequest;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.HGPlatformService;
import com.hex.wanshiwu.v2.nidongde.p357hg.util.HGRequestType;
import com.hex.wanshiwu.v2.nidongde.p357hg.util.HGUtil;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.KHPlatformService;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHUtil;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.KSService;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request.KSRequest;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSHandler;
import com.hex.wanshiwu.v2.nidongde.p364sg.api.SGService;
import com.hex.wanshiwu.v2.nidongde.p364sg.util.SGHandler;
import com.hex.wanshiwu.v2.nidongde.qiukui.util.CMUtil;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.QiYouService;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.request.QiYouRequest;
import com.hex.wanshiwu.v2.nidongde.qiyou.util.QiYouHandler;
import com.hex.wanshiwu.v2.nidongde.riye.api.RiYeService;
import com.hex.wanshiwu.v2.nidongde.riye.util.RiYeHeaderUtil;
import com.hex.wanshiwu.v2.nidongde.shanque.api.ShanQueService;
import com.hex.wanshiwu.v2.nidongde.smt.api.SMTService;
import com.hex.wanshiwu.v2.nidongde.smt.util.SMTHandler;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeService;
import com.hex.wanshiwu.v2.nidongde.tom.api.TomService;
import com.hex.wanshiwu.v2.nidongde.tom.util.TomHandler;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.util.XJUtil;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoService;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.YJService;
import com.hex.wanshiwu.v2.nidongde.yaojing.util.YJHandler;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.YTService;
import com.hex.wanshiwu.v2.nidongde.yingtao.util.YTHandler;
import com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouService;
import com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouGenerateRequestTokenUtil;
import com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouHeaderUtil;
import com.hex.wanshiwu.v2.nidongde.zyd.api.ZYDService;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDSimilarRequest;
import com.hex.wanshiwu.v2.util.DeviceUtil;
import com.hex.wanshiwu.v2.util.RandomStringGenerator;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailPresenter */
/* loaded from: classes2.dex */
public class VideoDetailPresenter {

    /* renamed from: a */
    public RetrofitManager f31583a;

    /* renamed from: b */
    public CallBack f31584b;

    /* renamed from: c */
    public Activity f31585c;

    /* renamed from: d */
    public IVideo f31586d;

    /* renamed from: e */
    public Gson f31587e = new Gson();

    /* renamed from: f */
    public RefreshCallback<VideoDetails> f31588f = new RefreshCallback<VideoDetails>() { // from class: com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailPresenter.1
        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: a */
        public void mo10689a(int i) {
        }

        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: a */
        public void mo10686a(int i, String str) {
        }

        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: b */
        public void mo10685b(int i) {
        }

        /* renamed from: a */
        public void mo10687a(int i, VideoDetails videoDetails) {
            if (videoDetails == null || !videoDetails.m31565b()) {
                mo10686a(i, "未知錯誤");
                if (VideoDetailPresenter.this.f31584b != null) {
                    VideoDetailPresenter.this.f31584b.onFetchVideoDetailFail();
                    return;
                }
                return;
            }
            Video a = videoDetails.m31569a();
            if (a.getTitle().isEmpty() && VideoDetailPresenter.this.f31586d != null) {
                a.m31571e(VideoDetailPresenter.this.f31586d.getTitle());
            }
            if (VideoDetailPresenter.this.f31584b != null) {
                VideoDetailPresenter.this.f31584b.onFetchVideoDetailSuccess(a);
            }
        }
    };

    /* renamed from: com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailPresenter$CallBack */
    /* loaded from: classes2.dex */
    public interface CallBack {
        void onFetchVideoDetailFail();

        void onFetchVideoDetailSuccess(Video video);
    }

    public VideoDetailPresenter(RetrofitManager retrofitManager, CallBack callBack, Activity activity) {
        this.f31583a = retrofitManager;
        this.f31584b = callBack;
        this.f31585c = activity;
    }

    /* renamed from: c */
    public final boolean m10713c(String str, String str2) {
        if (!str2.equals(HGPlatformService.class.getName())) {
            return false;
        }
        TreeMap treeMap = new TreeMap();
        treeMap.put(VUserManagerService.ATTR_USER_VERSION, "v2");
        treeMap.put("movId", str);
        HGUtil.m13463a(HGRequestType.HG_GET, "/mov/browse2", treeMap);
        this.f31583a.m31543a(str2, this.f31588f, "details", AppConst.HGConfig.f28786a + "/mov/browse2?version=v2&movId=" + str, treeMap);
        return true;
    }

    /* renamed from: d */
    public final boolean m10712d(String str, String str2) {
        if (!str2.equals(HongXingService.class.getName())) {
            return false;
        }
        String str3 = AppConst.HXConfig.f28796a;
        if (HXUtil.f29978a.m13292b(str)) {
            RetrofitManager retrofitManager = this.f31583a;
            RefreshCallback<VideoDetails> refreshCallback = this.f31588f;
            retrofitManager.m31543a(str2, refreshCallback, "liveDetails", str3 + "/v2/app/live/detail", new HongXingLiveDetailRequest(RandomStringGenerator.m8913b(99999999) + "", HXUtil.f29978a.m13293a(str)));
        } else {
            RetrofitManager retrofitManager2 = this.f31583a;
            RefreshCallback<VideoDetails> refreshCallback2 = this.f31588f;
            retrofitManager2.m31543a(str2, refreshCallback2, "details", str3 + "/v2/app/video/detail", new HongXingDetailRequest(RandomStringGenerator.m8913b(99999999) + "", str));
        }
        return true;
    }

    /* renamed from: e */
    public final boolean m10711e(String str, String str2) {
        if (!str2.equals(KHPlatformService.class.getName())) {
            return false;
        }
        Map<String, String> c = KHUtil.m13048c();
        TreeMap treeMap = new TreeMap();
        treeMap.put(VUserManagerService.ATTR_ID, str);
        treeMap.put("type", "2");
        treeMap.put("channelId", "null");
        this.f31583a.m31543a(str2, this.f31588f, "details", AppConst.KHConfig.f28799a + "/appApi/detail/getVideoDetail", c, KHUtil.m13050a(treeMap));
        return true;
    }

    /* renamed from: f */
    public final boolean m10710f(String str, String str2) {
        if (!str2.equals(KSService.class.getName())) {
            return false;
        }
        KSRequest a = KSHandler.f30347a.m12819a(str);
        this.f31583a.m31543a(str2, this.f31588f, "details", AppConst.KSConfig.f28815g, KSHandler.f30347a.m12817b(), Long.valueOf(a.getTimestamp()), a.getData(), a.getSign());
        return true;
    }

    /* renamed from: g */
    public final boolean m10709g(String str, String str2) {
        if (!str2.equals(LutubeService.class.getName())) {
            return false;
        }
        this.f31583a.m31543a(str2, this.f31588f, "details", LutubeHandler.f29618a.m13767j(), LutubeHandler.f29618a.m13776c(str));
        return true;
    }

    /* renamed from: h */
    public final boolean m10708h(String str, String str2) {
        if (!str2.equals(MaoMiService.class.getName())) {
            return false;
        }
        MaoMiDetailRequest maoMiDetailRequest = new MaoMiDetailRequest(str);
        this.f31583a.m31543a(str2, this.f31588f, "details", AppConst.MaoMiConfig.m14667a() + "/api/video/detail?params=" + MaoMi.m13759b(this.f31587e.m15437a(maoMiDetailRequest)));
        return true;
    }

    /* renamed from: i */
    public final boolean m10707i(String str, String str2) {
        if (!str2.equals(MeiMengService.class.getName())) {
            return false;
        }
        RetrofitManager retrofitManager = this.f31583a;
        RefreshCallback<VideoDetails> refreshCallback = this.f31588f;
        retrofitManager.m31543a(str2, refreshCallback, "details", AppConst.MeiMengConfig.m14665a() + "/apix/movie/play", AppConst.MeiMengConfig.f28865a, AppConst.MeiMengConfig.f28866b, AppConst.MeiMengConfig.f28867c, str);
        return true;
    }

    /* renamed from: j */
    public final boolean m10706j(String str, String str2) {
        if (!str2.equals(NingMengService.class.getName())) {
            return false;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("App-Version", AppConst.NingMengConfig.f28880c);
        hashMap.put("App-Type", AppConst.NingMengConfig.f28881d);
        hashMap.put("token", AppConst.NingMengConfig.f28879b);
        RetrofitManager retrofitManager = this.f31583a;
        RefreshCallback<VideoDetails> refreshCallback = this.f31588f;
        retrofitManager.m31543a(str2, refreshCallback, "details", hashMap, AppConst.NingMengConfig.f28878a + "/videosite/video/get/play-info", new NMVideoDetailRequest(str));
        return true;
    }

    /* renamed from: k */
    public final boolean m10705k(String str, String str2) {
        if (!str2.equals(QiYouService.class.getName())) {
            return false;
        }
        QiYouRequest c = QiYouHandler.f31159a.m11513c(str);
        this.f31583a.m31543a(str2, this.f31588f, "details", QiYouHandler.f31159a.m11514c(), Long.valueOf(c.getTimestamp()), c.getData(), c.getSign());
        return true;
    }

    /* renamed from: l */
    public final boolean m10704l(String str, String str2) {
        if (!str2.equals(QiuKuiShiPinService.class.getName())) {
            return false;
        }
        this.f31583a.m31543a(str2, this.f31588f, "details", str, DeviceUtil.m8926a(), "0");
        return true;
    }

    /* renamed from: m */
    public final boolean m10703m(String str, String str2) {
        if (!str2.equals(RiYeService.class.getName())) {
            return false;
        }
        HashMap hashMap = new HashMap(RiYeHeaderUtil.f31202a.m11403a());
        this.f31583a.m31543a(str2, this.f31588f, "details", hashMap, AppConst.RiYeConfig.m14663a() + "/apix/movie/play", str);
        return true;
    }

    /* renamed from: n */
    public final boolean m10702n(String str, String str2) {
        if (!str2.equals(SGService.class.getName())) {
            return false;
        }
        this.f31583a.m31543a(str2, this.f31588f, "details", SGHandler.f31271a.m11264b(str));
        return true;
    }

    /* renamed from: o */
    public final boolean m10701o(String str, String str2) {
        if (!str2.equals(SMTService.class.getName())) {
            return false;
        }
        KSRequest a = SMTHandler.f31349a.m11070a(str);
        this.f31583a.m31543a(str2, this.f31588f, "details", AppConst.KSConfig.f28815g, SMTHandler.f31349a.m11066c(), Long.valueOf(a.getTimestamp()), a.getData(), a.getSign());
        return true;
    }

    /* renamed from: p */
    public final boolean m10700p(String str, String str2) {
        if (!str2.equals(SeBoService.class.getName())) {
            return false;
        }
        this.f31583a.m31543a(str2, this.f31588f, "details", "1598934_4468beda76e34d3a8a2c8d40d327dcc1_1629164908000", str);
        return true;
    }

    /* renamed from: q */
    public final boolean m10699q(String str, String str2) {
        if (!str2.equals(TianMeiFakeService.class.getName())) {
            return false;
        }
        this.f31583a.m31543a(str2, this.f31588f, "details", AppConst.TianMeiFakeConfig.f28924c, AppConst.TianMeiFakeConfig.m14661a() + "/index/Get/videoInfo", str, AppConst.TianMeiFakeConfig.f28922a);
        return true;
    }

    /* renamed from: r */
    public final boolean m10698r(String str, String str2) {
        if (!str2.equals(TaiYangService.class.getName())) {
            return false;
        }
        this.f31583a.m31543a(str2, this.f31588f, "details", str, AppConst.TaiYangConfig.f28921a, 0);
        return true;
    }

    /* renamed from: s */
    public final boolean m10697s(String str, String str2) {
        if (!str2.equals(TomService.class.getName())) {
            return false;
        }
        this.f31583a.m31543a(str2, this.f31588f, "details", TomHandler.f31472a.m10807b(), TomHandler.f31472a.m10809a(str));
        return true;
    }

    /* renamed from: t */
    public final boolean m10696t(String str, String str2) {
        if (!str2.equals(WoWoSheQuService.class.getName())) {
            return false;
        }
        this.f31583a.m31543a(str2, this.f31588f, "details", AppConst.WoWoConfig.f28935b, new WoWoVideoDetailRequest(str));
        return true;
    }

    /* renamed from: u */
    public final boolean m10695u(String str, String str2) {
        if (!str2.equals(YJService.class.getName())) {
            return false;
        }
        RetrofitManager retrofitManager = this.f31583a;
        RefreshCallback<VideoDetails> refreshCallback = this.f31588f;
        TreeMap treeMap = new TreeMap();
        YJHandler.m9642a(treeMap);
        retrofitManager.m31543a(str2, refreshCallback, "details", YJHandler.m9643a(str), treeMap);
        return true;
    }

    /* renamed from: v */
    public final boolean m10694v(String str, String str2) {
        if (!str2.equals(YTService.class.getName())) {
            return false;
        }
        this.f31583a.m31543a(str2, this.f31588f, "details", YTHandler.m9553a(str), AppConst.YTConfig.f28978g, AppConst.YTConfig.f28980i);
        return true;
    }

    /* renamed from: w */
    public final boolean m10693w(String str, String str2) {
        if (!str2.equals(YaBoYuLeService.class.getName())) {
            return false;
        }
        this.f31583a.m31543a(str2, this.f31588f, "details", YaBoYuLeParser.f29694b, YaBoYuLeRequestUrlBuilder.m13739a(str, YaBoYuLeParser.f29693a));
        return true;
    }

    /* renamed from: x */
    public final boolean m10692x(String str, String str2) {
        if (!str2.equals(YouShouService.class.getName())) {
            return false;
        }
        HashMap hashMap = new HashMap(YouShouHeaderUtil.f32105a.m9445a());
        this.f31583a.m31543a(str2, this.f31588f, "details", hashMap, AppConst.YouShouConfig.f28990a + "/video-data/detail?token=" + YouShouGenerateRequestTokenUtil.m9446b() + "&videoId=" + str);
        return true;
    }

    /* renamed from: y */
    public final boolean m10691y(String str, String str2) {
        if (!str2.equals(YuMiService.class.getName())) {
            return false;
        }
        this.f31583a.m31543a(str2, this.f31588f, "details", str, RandomStringGenerator.m8916a(15), RandomStringGenerator.m8916a(15));
        return true;
    }

    /* renamed from: z */
    public final boolean m10690z(String str, String str2) {
        if (!str2.equals(ZYDService.class.getName())) {
            return false;
        }
        RetrofitManager retrofitManager = this.f31583a;
        RefreshCallback<VideoDetails> refreshCallback = this.f31588f;
        retrofitManager.m31543a(str2, refreshCallback, "details", AppConst.ZYDConfig.f29001c + "/api/v1/video/video_info", new ZYDSimilarRequest(str));
        return true;
    }

    /* renamed from: a */
    public void m10720a() {
        this.f31585c = null;
        this.f31584b = null;
    }

    /* renamed from: b */
    public final boolean m10714b(String str, String str2) {
        if (!str2.equals(CMService.class.getName())) {
            return false;
        }
        this.f31583a.m31543a(str2, this.f31588f, "details", CMUtil.m11609a(str, com.fanchen.imovie.util.DeviceUtil.m31520e(this.f31585c), "0"));
        return true;
    }

    /* renamed from: a */
    public void m10719a(IVideo iVideo) {
        this.f31586d = iVideo;
        String id = iVideo.getId();
        String i = iVideo.mo31559i();
        RetrofitManager.f12837b = id;
        FirebaseCrashlytics a = FirebaseCrashlytics.m16552a();
        a.m16549a("load video detail " + i + " id " + id + " title " + iVideo.getTitle());
        if (iVideo.getUrl() != null && (iVideo.getUrl().contains(".m3u8") || iVideo.getUrl().contains(".flv") || i.equals(ZhiBoService.class.getName()))) {
            Video video = new Video();
            video.m31572d(i);
            video.m31573c(iVideo.getId());
            video.m31571e(iVideo.getTitle());
            video.m31570f(iVideo.getUrl());
            if (i.equals(XiaoZhuShiPinService.class.getName())) {
                HashMap hashMap = new HashMap();
                hashMap.put("Origin", AppConst.XiaoZhuConfig.f28947a);
                hashMap.put("Referer", AppConst.XiaoZhuConfig.f28947a);
                hashMap.put("pv", AppConst.XiaoZhuConfig.f28950d);
                video.m31575a(hashMap);
            }
            if (i.equals(WoWoSheQuService.class.getName())) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("User-Agent", "stagefright/1.2 (Linux;Android 8.1.0)");
                video.m31575a(hashMap2);
            }
            if (i.equals(XiongMaoService.class.getName())) {
                HashMap hashMap3 = new HashMap();
                hashMap3.put("Referer", AppConst.XiongMaoConfig.f28966o);
                video.m31575a(hashMap3);
            }
            if (i.equals(ShanQueService.class.getName())) {
                HashMap hashMap4 = new HashMap();
                hashMap4.put("User-Agent", "Lavf/57.71.100");
                video.m31575a(hashMap4);
            }
            CallBack callBack = this.f31584b;
            if (callBack != null) {
                callBack.onFetchVideoDetailSuccess(video);
            }
        } else if (m10700p(id, i) || m10691y(id, i) || m10704l(id, i) || m10707i(id, i) || m10712d(id, i) || m10698r(id, i) || m10718a(iVideo, i) || m10708h(id, i) || m10709g(id, i) || m10716a(id, i) || m10713c(id, i) || m10693w(id, i) || m10711e(id, i) || m10714b(id, i) || m10696t(id, i) || m10702n(id, i) || m10697s(id, i) || m10695u(id, i) || m10710f(id, i) || m10705k(id, i) || m10694v(id, i) || m10690z(id, i) || m10706j(id, i) || m10692x(id, i) || m10703m(id, i) || m10701o(id, i) || m10699q(id, i)) {
        } else {
            if (XiangjiaoService.class.getName().equals(i)) {
                String str = XJUtil.m10220b(id) ? XiagnjiaoImpl.f29678a : null;
                String a2 = XJUtil.m10222a(id);
                if (str != null) {
                    this.f31583a.m31543a(i, this.f31588f, "details", a2, str);
                } else {
                    this.f31583a.m31543a(i, this.f31588f, "detailWithNoToken", a2, RandomKeywords.m14657a());
                }
            } else {
                this.f31583a.m31543a(i, this.f31588f, "details", id);
            }
        }
    }

    /* renamed from: a */
    public final boolean m10716a(String str, String str2) {
        if (!str2.equals(BaleService.class.getName())) {
            return false;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15404a("videoId", str);
        this.f31583a.m31543a(str2, this.f31588f, "details", jsonObject, 0);
        return true;
    }

    /* renamed from: a */
    public final boolean m10718a(IVideo iVideo, String str) {
        if (!str.equals(XingFuBaoService.class.getName())) {
            return false;
        }
        this.f31583a.m31543a(str, this.f31588f, "details", iVideo.getUrl(), XFBHandler.m13746a(iVideo.getUrl()));
        return true;
    }
}
