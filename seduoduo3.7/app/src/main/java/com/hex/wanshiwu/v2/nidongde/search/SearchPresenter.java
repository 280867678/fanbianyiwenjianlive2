package com.hex.wanshiwu.v2.nidongde.search;

import android.app.Activity;
import android.os.Build;
import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoHome;
import com.fanchen.imovie.retrofit.RetrofitManager;
import com.fanchen.imovie.retrofit.callback.RefreshCallback;
import com.fanchen.imovie.retrofit.callback.RetrofitCallback;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.avfan.api.AVFService;
import com.hex.wanshiwu.v2.nidongde.avfan.util.AVFRequestHandler;
import com.hex.wanshiwu.v2.nidongde.engine.aiqu.AiQuService;
import com.hex.wanshiwu.v2.nidongde.engine.aiqu.model.request.AiQuSearchRequest;
import com.hex.wanshiwu.v2.nidongde.engine.bale.BaleService;
import com.hex.wanshiwu.v2.nidongde.engine.cangjige.CangJiGeService;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.HongXingService;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.request.HongXingSearchRequest;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeService;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiService;
import com.hex.wanshiwu.v2.nidongde.engine.meimeng.MeiMengService;
import com.hex.wanshiwu.v2.nidongde.engine.nangua.NanGuaService;
import com.hex.wanshiwu.v2.nidongde.engine.p355cm.CMService;
import com.hex.wanshiwu.v2.nidongde.engine.qiukui.QiuKuiShiPinService;
import com.hex.wanshiwu.v2.nidongde.engine.sebo.SeBoService;
import com.hex.wanshiwu.v2.nidongde.engine.taiyang.TaiYangService;
import com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.WoWoSheQuService;
import com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.request.WoWoSheQuSearchRequest;
import com.hex.wanshiwu.v2.nidongde.engine.xiangjiao.XiangjiaoService;
import com.hex.wanshiwu.v2.nidongde.engine.xiaozhu.XiaoZhuShiPinService;
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XFBHandler;
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XingFuBaoService;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeParser;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeRequestUrlBuilder;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeService;
import com.hex.wanshiwu.v2.nidongde.engine.yumi.YuMiService;
import com.hex.wanshiwu.v2.nidongde.engine.zhibo.ZhiBoService;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.FGService;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGRequestBuilder;
import com.hex.wanshiwu.v2.nidongde.lsj.api.LSJService;
import com.hex.wanshiwu.v2.nidongde.lsj.util.LSJRequestHandler;
import com.hex.wanshiwu.v2.nidongde.madou.api.MDPlatformService;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.request.MDSearchRequest;
import com.hex.wanshiwu.v2.nidongde.madou.util.MDHandler;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengService;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMRelevantVideoRequest;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.HGPlatformService;
import com.hex.wanshiwu.v2.nidongde.p357hg.util.HGRequestType;
import com.hex.wanshiwu.v2.nidongde.p357hg.util.HGUtil;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.KHPlatformService;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHLabelRequestModel;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHUtil;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.KSService;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request.KSRequest;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSHandler;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.MTService;
import com.hex.wanshiwu.v2.nidongde.p364sg.api.SGService;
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
import com.hex.wanshiwu.v2.nidongde.wqsq.api.WQSQService;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request.WQSQRelateVideoRequest;
import com.hex.wanshiwu.v2.nidongde.wqsq.util.WQSQRequestUtil;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoService;
import com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoRequestHelper;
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
import com.hex.wanshiwu.util.ExtentionFunc;
import com.hex.wanshiwu.util.GsonUtil;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* renamed from: com.hex.wanshiwu.v2.nidongde.search.SearchPresenter */
/* loaded from: classes2.dex */
public class SearchPresenter {

    /* renamed from: a */
    public CallBack f31213a;

    /* renamed from: c */
    public RetrofitManager f31215c;

    /* renamed from: d */
    public String f31216d;

    /* renamed from: e */
    public Activity f31217e;

    /* renamed from: b */
    public int f31214b = 1;

    /* renamed from: f */
    public RetrofitCallback<VideoHome> f31218f = new RefreshCallback<VideoHome>() { // from class: com.hex.wanshiwu.v2.nidongde.search.SearchPresenter.1
        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: a */
        public void mo10689a(int i) {
        }

        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: b */
        public void mo10685b(int i) {
        }

        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: a */
        public void mo10686a(int i, String str) {
            if (SearchPresenter.this.f31213a != null) {
                SearchPresenter.this.f31213a.onLoadSearchFail(str);
            }
        }

        /* renamed from: a */
        public void mo10687a(int i, VideoHome videoHome) {
            FirebaseCrashlytics a = FirebaseCrashlytics.m16552a();
            a.m16549a("search fragment load data with " + SearchPresenter.this.f31216d + " page " + SearchPresenter.this.f31214b + " end ");
            if (SearchPresenter.this.f31213a != null) {
                if (videoHome == null || !videoHome.m31560k()) {
                    SearchPresenter.this.f31213a.onLoadSearchFail("请求网络数据出错");
                    return;
                }
                List<Video> b = videoHome.m31561b();
                SearchPresenter.this.f31213a.onLoadSearchSuccess(SearchPresenter.this.f31214b, b);
                if (b != null && b.size() != 0) {
                    SearchPresenter.m11367d(SearchPresenter.this);
                }
            }
        }
    };

    /* renamed from: com.hex.wanshiwu.v2.nidongde.search.SearchPresenter$CallBack */
    /* loaded from: classes2.dex */
    public interface CallBack {
        void onLoadSearchFail(String str);

        void onLoadSearchSuccess(int i, List<Video> list);
    }

    public SearchPresenter(Activity activity, RetrofitManager retrofitManager, CallBack callBack) {
        this.f31217e = activity;
        this.f31213a = callBack;
        this.f31215c = retrofitManager;
    }

    /* renamed from: d */
    public static /* synthetic */ int m11367d(SearchPresenter searchPresenter) {
        int i = searchPresenter.f31214b;
        searchPresenter.f31214b = i + 1;
        return i;
    }

    /* renamed from: A */
    public final boolean m11388A(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(XiongMaoService.class.getName())) {
            return false;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "similar", XiongMaoRequestHelper.f31976a.m9745a("video_id=" + str, AppConst.XiongMaoConfig.f28953b + "/api/home/recommend_video"), str);
        return true;
    }

    /* renamed from: B */
    public final boolean m11387B(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(YJService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        TreeMap treeMap = new TreeMap();
        treeMap.put("page", String.valueOf(i));
        treeMap.put("type", "vod");
        String str2 = this.f31216d;
        RetrofitCallback<VideoHome> retrofitCallback = this.f31218f;
        YJHandler.m9642a(treeMap);
        retrofitManager.m31543a(str2, retrofitCallback, "search", YJHandler.m9644a(), treeMap);
        return true;
    }

    /* renamed from: C */
    public final boolean m11386C(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(YTService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        HashMap<String, String> a = YTHandler.m9554a();
        a.put("xx-device-type", AppConst.YTConfig.f28978g);
        a.put("xx-token", AppConst.YTConfig.f28980i);
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", YTHandler.m9552a(str, String.valueOf(i)), a);
        return true;
    }

    /* renamed from: D */
    public final boolean m11385D(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(YaBoYuLeService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", YaBoYuLeParser.f29694b, YaBoYuLeRequestUrlBuilder.m13738a(str, String.valueOf(i), YaBoYuLeParser.f29693a));
        return true;
    }

    /* renamed from: E */
    public final boolean m11384E(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(YouShouService.class.getName())) {
            return false;
        }
        HashMap hashMap = new HashMap(YouShouHeaderUtil.f32105a.m9445a());
        retrofitManager.m31543a(this.f31216d, this.f31218f, "similar", hashMap, AppConst.YouShouConfig.f28990a + "/video-data/detail?token=" + YouShouGenerateRequestTokenUtil.m9446b() + "&videoId=" + str);
        return true;
    }

    /* renamed from: F */
    public final boolean m11383F(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(YuMiService.class.getName())) {
            return false;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", str, Integer.valueOf(i), "d2e213", "293829adf");
        return true;
    }

    /* renamed from: G */
    public final boolean m11382G(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(ZYDService.class.getName())) {
            return false;
        }
        String str2 = this.f31216d;
        RetrofitCallback<VideoHome> retrofitCallback = this.f31218f;
        retrofitManager.m31543a(str2, retrofitCallback, "similar", AppConst.ZYDConfig.f29001c + "/api/v1/video/video_info", new ZYDSimilarRequest(str));
        return true;
    }

    /* renamed from: e */
    public final boolean m11366e(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(FGService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", FGRequestBuilder.f29854a.m13566f(), FGRequestBuilder.f29854a.m13571b(i, str));
        return true;
    }

    /* renamed from: f */
    public final boolean m11365f(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(KSService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        KSRequest a = KSHandler.f30347a.m12818a(str, i);
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", AppConst.KSConfig.f28815g, KSHandler.f30347a.m12814c(), Long.valueOf(a.getTimestamp()), a.getData(), a.getSign());
        return true;
    }

    /* renamed from: g */
    public final boolean m11364g(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(LSJService.class.getName())) {
            return false;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", AppConst.LSJConfig.m14670a() + "/api/video/queryVideoByTitle?pageSize=30&title=" + str + "&lastId=0&videoType=1", LSJRequestHandler.m12454a());
        return true;
    }

    /* renamed from: h */
    public final boolean m11363h(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(LutubeService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", LutubeHandler.f29618a.m13767j(), LutubeHandler.f29618a.m13775c(str, i));
        return true;
    }

    /* renamed from: i */
    public final boolean m11362i(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(MDPlatformService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", MDHandler.f30900a.m12088d(), ExtentionFunc.m14710a(new MDSearchRequest(str, i, 15)));
        return true;
    }

    /* renamed from: j */
    public final boolean m11361j(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(MTService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", AppConst.MTConfig.f28850a + "/api.php//provide/vod/search/?ac=detail&wd=" + str + "&pg=" + i);
        return true;
    }

    /* renamed from: k */
    public final boolean m11360k(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(MeiMengService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        String str2 = this.f31216d;
        RetrofitCallback<VideoHome> retrofitCallback = this.f31218f;
        retrofitManager.m31543a(str2, retrofitCallback, "search", AppConst.MeiMengConfig.m14665a() + "/apix/movie/search", AppConst.MeiMengConfig.f28865a, AppConst.MeiMengConfig.f28866b, AppConst.MeiMengConfig.f28867c, str, String.valueOf(i));
        return true;
    }

    /* renamed from: l */
    public final boolean m11359l(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(NanGuaService.class.getName())) {
            return false;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", new AiQuSearchRequest(str, i));
        return true;
    }

    /* renamed from: m */
    public final boolean m11358m(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(NingMengService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("App-Version", AppConst.NingMengConfig.f28880c);
        hashMap.put("App-Type", AppConst.NingMengConfig.f28881d);
        hashMap.put("token", AppConst.NingMengConfig.f28879b);
        String str2 = this.f31216d;
        RetrofitCallback<VideoHome> retrofitCallback = this.f31218f;
        retrofitManager.m31543a(str2, retrofitCallback, "similar", hashMap, AppConst.NingMengConfig.f28878a + "/videosite/video/get/relevant", new NMRelevantVideoRequest(str, i, 6));
        return true;
    }

    /* renamed from: n */
    public final boolean m11357n(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(QiYouService.class.getName())) {
            return false;
        }
        QiYouRequest b = QiYouHandler.f31159a.m11515b(str);
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", QiYouHandler.f31159a.m11514c(), Long.valueOf(b.getTimestamp()), b.getData(), b.getSign());
        return true;
    }

    /* renamed from: o */
    public final boolean m11356o(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(QiuKuiShiPinService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", str, Integer.valueOf(i), DeviceUtil.m8926a(), "0");
        return true;
    }

    /* renamed from: p */
    public final boolean m11355p(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(RiYeService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        HashMap hashMap = new HashMap(RiYeHeaderUtil.f31202a.m11403a());
        retrofitManager.m31543a(this.f31216d, this.f31218f, "similar", hashMap, AppConst.RiYeConfig.m14663a() + "/apix/tag/movie_list", str, Integer.valueOf(i));
        return true;
    }

    /* renamed from: q */
    public final boolean m11354q(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(SMTService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        KSRequest b = SMTHandler.f31349a.m11067b(i, str);
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", AppConst.KSConfig.f28815g, SMTHandler.f31349a.m11068b(), Long.valueOf(b.getTimestamp()), b.getData(), b.getSign());
        return true;
    }

    /* renamed from: r */
    public final boolean m11353r(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(SeBoService.class.getName())) {
            return false;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", "20", Integer.valueOf(i), str);
        return true;
    }

    /* renamed from: s */
    public final boolean m11352s(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(ShanQueService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "userVideo", AppConst.ShanQueConfig.f28914a + "/api/public/?service=Video.getHomeVideo&uid=-1&touid=" + str + "&p=" + i);
        return true;
    }

    /* renamed from: t */
    public final boolean m11351t(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(TaiYangService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", str, AppConst.TaiYangConfig.f28921a, 0, Integer.valueOf(i));
        return true;
    }

    /* renamed from: u */
    public final boolean m11350u(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(TianMeiFakeService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "similar", AppConst.TianMeiFakeConfig.f28924c, AppConst.TianMeiFakeConfig.m14661a() + "/index/Get/recommendList", Integer.valueOf(i), AppConst.TianMeiFakeConfig.f28922a);
        return true;
    }

    /* renamed from: v */
    public final boolean m11349v(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(TomService.class.getName())) {
            return false;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", TomHandler.f31472a.m10807b(), TomHandler.f31472a.m10809a(str));
        return true;
    }

    /* renamed from: w */
    public final boolean m11348w(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(WQSQService.class.getName())) {
            return false;
        }
        WQSQRelateVideoRequest wQSQRelateVideoRequest = new WQSQRelateVideoRequest("0", str);
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", AppConst.WQSQConfig.f28933a + "/index/cate/rel_video?params=" + WQSQRequestUtil.m10468a(GsonUtil.m14696a(wQSQRelateVideoRequest)));
        return true;
    }

    /* renamed from: x */
    public final boolean m11347x(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(WoWoSheQuService.class.getName())) {
            return false;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", AppConst.WoWoConfig.f28935b, new WoWoSheQuSearchRequest(String.valueOf(i), str));
        return true;
    }

    /* renamed from: y */
    public final boolean m11346y(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(XiaoZhuShiPinService.class.getName())) {
            return false;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("Origin", AppConst.XiaoZhuConfig.f28947a);
        hashMap.put("Referer", AppConst.XiaoZhuConfig.f28947a);
        hashMap.put("pv", AppConst.XiaoZhuConfig.f28950d);
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", AppConst.XiaoZhuConfig.f28947a + "/v1/videos", str, Integer.valueOf(i * 10), Integer.valueOf(((i + 1) * 10) - 1), hashMap);
        return true;
    }

    /* renamed from: z */
    public final boolean m11345z(RetrofitManager retrofitManager, int i, String str) {
        if (!XingFuBaoService.class.getName().equals(this.f31216d)) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        String b = XFBHandler.m13743b(str, i);
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", b, XFBHandler.m13746a(b));
        return true;
    }

    /* renamed from: a */
    public void m11381a() {
        this.f31213a = null;
        this.f31217e = null;
        this.f31215c = null;
    }

    /* renamed from: b */
    public void m11373b(SearchOption searchOption) {
        this.f31216d = searchOption.f31212b;
        if (this.f31216d.equals(CangJiGeService.class.getName()) || this.f31216d.equals(MaoMiService.class.getName()) || this.f31216d.equals(SGService.class.getName())) {
            if (!this.f31216d.equals(MaoMiService.class.getName())) {
                searchOption.f31211a = RandomKeywords.m14653c();
            }
            this.f31216d = AppConst.DEFAULT_SEARCH_ENGINE.m14675a();
        }
        this.f31214b = 1;
        if (Build.VERSION.SDK_INT >= 26) {
            m11371b(searchOption.f31211a);
        }
    }

    /* renamed from: c */
    public final boolean m11370c(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(BaleService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", str, Integer.valueOf(i));
        return true;
    }

    /* renamed from: d */
    public final boolean m11368d(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(CMService.class.getName())) {
            return false;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", CMUtil.m11608a(str, String.valueOf(i), com.fanchen.imovie.util.DeviceUtil.m31520e(this.f31217e), "0"));
        return true;
    }

    /* renamed from: a */
    public void m11377a(SearchOption searchOption) {
        m11371b(searchOption.f31211a);
    }

    /* renamed from: a */
    public final boolean m11378a(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(AVFService.class.getName())) {
            return false;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", AppConst.AVFConfig.f28753a + "/api/video/queryVideoByTitle?pageSize=30&title=" + str + "&lastId=0", AVFRequestHandler.m14097a());
        return true;
    }

    /* renamed from: a */
    public final boolean m11379a(int i, String str) {
        if (!this.f31216d.equals(KHPlatformService.class.getName())) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        Map<String, String> c = KHUtil.m13048c();
        String[] split = str.split(",");
        ArrayList arrayList = new ArrayList();
        for (int i2 = 2; i2 < split.length; i2++) {
            arrayList.add(new KHLabelRequestModel(split[i2]));
        }
        TreeMap treeMap = new TreeMap();
        String str2 = "";
        treeMap.put(VUserManagerService.ATTR_ID, split.length > 1 ? split[0] : str2);
        if (split.length > 2) {
            str2 = split[1];
        }
        treeMap.put("channelId", str2);
        treeMap.put("lableConditionsIds", arrayList);
        treeMap.put("type", "2");
        treeMap.put("pageIndex", Integer.valueOf(i));
        treeMap.put("pageSize", "10");
        this.f31215c.m31543a(this.f31216d, this.f31218f, "search", AppConst.KHConfig.f28799a + "/appApi/detail/getResembleList", c, KHUtil.m13050a(treeMap));
        return true;
    }

    /* renamed from: b */
    public void m11371b(String str) {
        RetrofitManager retrofitManager = this.f31215c;
        if (retrofitManager == null || m11353r(retrofitManager, this.f31214b, str) || m11347x(this.f31215c, this.f31214b, str) || m11383F(this.f31215c, this.f31214b, str) || m11346y(this.f31215c, this.f31214b, str) || m11374b(this.f31215c, this.f31214b, str) || m11359l(this.f31215c, this.f31214b, str) || m11385D(this.f31215c, this.f31214b, str) || m11356o(this.f31215c, this.f31214b, str) || m11360k(this.f31215c, this.f31214b, str) || m11361j(this.f31215c, this.f31214b, str) || m11345z(this.f31215c, this.f31214b, str) || m11351t(this.f31215c, this.f31214b, str) || m11363h(this.f31215c, this.f31214b, str) || m11370c(this.f31215c, this.f31214b, str) || m11380a(this.f31214b) || m11375a(str) || m11379a(this.f31214b, str) || m11368d(this.f31215c, this.f31214b, str) || m11366e(this.f31215c, this.f31214b, str) || m11382G(this.f31215c, this.f31214b, str) || m11349v(this.f31215c, this.f31214b, str) || m11387B(this.f31215c, this.f31214b, str) || m11364g(this.f31215c, this.f31214b, str) || m11362i(this.f31215c, this.f31214b, str) || m11365f(this.f31215c, this.f31214b, str) || m11354q(this.f31215c, this.f31214b, str) || m11357n(this.f31215c, this.f31214b, str) || m11386C(this.f31215c, this.f31214b, str) || m11348w(this.f31215c, this.f31214b, str) || m11358m(this.f31215c, this.f31214b, str) || m11378a(this.f31215c, this.f31214b, str) || m11352s(this.f31215c, this.f31214b, str) || m11384E(this.f31215c, this.f31214b, str) || m11355p(this.f31215c, this.f31214b, str) || m11388A(this.f31215c, this.f31214b, str) || m11350u(this.f31215c, this.f31214b, str)) {
            return;
        }
        if (this.f31216d.equals(BaleService.class.getName())) {
            if (this.f31214b < 1) {
                this.f31214b = 1;
            }
            RequestBody a = RequestBody.m3144a(MediaType.m3229b("application/json;charset=UTF-8"), String.format("keyWords=%s", str));
            RetrofitManager retrofitManager2 = this.f31215c;
            String str2 = this.f31216d;
            RetrofitCallback<VideoHome> retrofitCallback = this.f31218f;
            retrofitManager2.m31543a(str2, retrofitCallback, "search", a, this.f31214b + "");
        } else if (this.f31216d.equals(XiangjiaoService.class.getName())) {
            if (this.f31214b < 1) {
                this.f31214b = 1;
            }
            RetrofitManager retrofitManager3 = this.f31215c;
            String str3 = this.f31216d;
            RetrofitCallback<VideoHome> retrofitCallback2 = this.f31218f;
            retrofitManager3.m31543a(str3, retrofitCallback2, "search", this.f31214b + "", str);
        } else if (this.f31216d.equals(HongXingService.class.getName())) {
            if (this.f31214b < 1) {
                this.f31214b = 1;
            }
            RetrofitManager retrofitManager4 = this.f31215c;
            String str4 = this.f31216d;
            RetrofitCallback<VideoHome> retrofitCallback3 = this.f31218f;
            retrofitManager4.m31543a(str4, retrofitCallback3, "search", AppConst.HXConfig.f28796a + "/v2/app/search/keyword", new HongXingSearchRequest(str, this.f31214b + ""));
        }
    }

    /* renamed from: a */
    public final boolean m11375a(String str) {
        if (!HGPlatformService.class.getName().equals(this.f31216d)) {
            return false;
        }
        TreeMap treeMap = new TreeMap();
        treeMap.put("movId", str);
        HGUtil.m13463a(HGRequestType.HG_GET, "/es/mov/similar", treeMap);
        this.f31215c.m31543a(this.f31216d, this.f31218f, "search", AppConst.HGConfig.f28786a + "/es/mov/similar?movId=" + str, treeMap);
        return true;
    }

    /* renamed from: a */
    public final boolean m11380a(int i) {
        if (!ZhiBoService.class.getName().equals(this.f31216d)) {
            return false;
        }
        if (i <= 1) {
            this.f31215c.m31543a(this.f31216d, this.f31218f, "search", AppConst.ZhiBoConfig.f29005a);
        }
        return true;
    }

    /* renamed from: b */
    public final boolean m11374b(RetrofitManager retrofitManager, int i, String str) {
        if (!this.f31216d.equals(AiQuService.class.getName())) {
            return false;
        }
        retrofitManager.m31543a(this.f31216d, this.f31218f, "search", new AiQuSearchRequest(str, i));
        return true;
    }
}
