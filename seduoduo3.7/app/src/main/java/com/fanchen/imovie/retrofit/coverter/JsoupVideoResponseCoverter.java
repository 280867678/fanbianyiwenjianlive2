package com.fanchen.imovie.retrofit.coverter;

import android.text.TextUtils;
import com.fanchen.imovie.annotation.JsoupSource;
import com.fanchen.imovie.annotation.MethodSource;
import com.hex.wanshiwu.v2.nidongde.avfan.api.AVFPlatformParser;
import com.hex.wanshiwu.v2.nidongde.engine.AbstractIVideoParserWrapper;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.InitParser;
import com.hex.wanshiwu.v2.nidongde.engine.aiqu.AiQuShiPinParser;
import com.hex.wanshiwu.v2.nidongde.engine.bale.Balelmpl;
import com.hex.wanshiwu.v2.nidongde.engine.cangjige.CangJiGeParser;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.HongXingParser;
import com.hex.wanshiwu.v2.nidongde.engine.loufeng.LouFengParser;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeParser;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiCartoonParser;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiNovelParser;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiParser;
import com.hex.wanshiwu.v2.nidongde.engine.meimeng.MeiMengParser;
import com.hex.wanshiwu.v2.nidongde.engine.mumu.MuMuParser;
import com.hex.wanshiwu.v2.nidongde.engine.nangua.NanGuaShiPinParser;
import com.hex.wanshiwu.v2.nidongde.engine.p355cm.CMParser;
import com.hex.wanshiwu.v2.nidongde.engine.qiukui.QiuKuiShiPinParser;
import com.hex.wanshiwu.v2.nidongde.engine.sebo.SeBoParser;
import com.hex.wanshiwu.v2.nidongde.engine.taiyang.TaiYangParser;
import com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.WoWoSheQuParser;
import com.hex.wanshiwu.v2.nidongde.engine.xiangjiao.XiagnjiaoImpl;
import com.hex.wanshiwu.v2.nidongde.engine.xiaozhu.XiaoZhuShiPinParser;
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XingFuBaoParser;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeParser;
import com.hex.wanshiwu.v2.nidongde.engine.yumi.YuMiParser;
import com.hex.wanshiwu.v2.nidongde.engine.zhibo.ZhiBoParser;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.FGServiceParser;
import com.hex.wanshiwu.v2.nidongde.lsj.api.LSJPlatformParser;
import com.hex.wanshiwu.v2.nidongde.madou.api.MDPlatformParser;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengParser;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGPlatformParser;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.KHPlatformParser;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.KSServiceParser;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.MTPlatformParser;
import com.hex.wanshiwu.v2.nidongde.p364sg.api.SGParser;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.QiYouServiceParser;
import com.hex.wanshiwu.v2.nidongde.riye.api.RiYeParser;
import com.hex.wanshiwu.v2.nidongde.shanque.api.ShanQueParser;
import com.hex.wanshiwu.v2.nidongde.smt.api.SMTServiceParser;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeParser;
import com.hex.wanshiwu.v2.nidongde.tom.api.TomPlatformParser;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.WQSQServiceParser;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoParser;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.YaoJingPlatformParser;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.YTParser;
import com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouParser;
import com.hex.wanshiwu.v2.nidongde.zyd.api.ZYDParser;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import retrofit2.Retrofit;

/* loaded from: classes.dex */
public class JsoupVideoResponseCoverter extends StringResponseConverter {

    /* renamed from: b */
    public static Map<JsoupSource, IVideoParser> f12854b = new HashMap();

    /* renamed from: c */
    public MethodSource f12855c;

    /* renamed from: d */
    public JsoupSource f12856d;

    static {
        f12854b.put(JsoupSource.xiangjiao, new XiagnjiaoImpl());
        f12854b.put(JsoupSource.cm, new CMParser());
        f12854b.put(JsoupSource.ya_bo_yu_le, new YaBoYuLeParser());
        f12854b.put(JsoupSource.mei_meng, new MeiMengParser());
        f12854b.put(JsoupSource.hongXing, new HongXingParser());
        f12854b.put(JsoupSource.fg, new FGServiceParser());
        f12854b.put(JsoupSource.maomi, new MaoMiParser());
        f12854b.put(JsoupSource.hg, new HGPlatformParser());
        f12854b.put(JsoupSource.kh, new KHPlatformParser());
        f12854b.put(JsoupSource.sg, new SGParser());
        f12854b.put(JsoupSource.zyd, new ZYDParser());
        f12854b.put(JsoupSource.maomi_novel, new MaoMiNovelParser());
        f12854b.put(JsoupSource.maomi_cartoon, new MaoMiCartoonParser());
        f12854b.put(JsoupSource.mumu, new MuMuParser());
        f12854b.put(JsoupSource.se_bo, new SeBoParser());
        f12854b.put(JsoupSource.wo_wo_she_qu, new WoWoSheQuParser());
        f12854b.put(JsoupSource.yu_mi, new YuMiParser());
        f12854b.put(JsoupSource.xiao_zhu_shi_pin, new XiaoZhuShiPinParser());
        f12854b.put(JsoupSource.qiu_kui_shi_pin, new QiuKuiShiPinParser());
        f12854b.put(JsoupSource.tai_yang, new TaiYangParser());
        f12854b.put(JsoupSource.ai_qu, new AiQuShiPinParser());
        f12854b.put(JsoupSource.nan_gua, new NanGuaShiPinParser());
        f12854b.put(JsoupSource.cang_ji_ge, new CangJiGeParser());
        f12854b.put(JsoupSource.mi_tao, new MTPlatformParser());
        f12854b.put(JsoupSource.tom, new TomPlatformParser());
        f12854b.put(JsoupSource.lsj, new LSJPlatformParser());
        f12854b.put(JsoupSource.md, new MDPlatformParser());
        f12854b.put(JsoupSource.yaojing, new YaoJingPlatformParser());
        f12854b.put(JsoupSource.xing_fu_bao, new XingFuBaoParser());
        f12854b.put(JsoupSource.bale, new Balelmpl());
        f12854b.put(JsoupSource.lutube, new LutubeParser());
        f12854b.put(JsoupSource.loufeng, new LouFengParser());
        f12854b.put(JsoupSource.zhibo, new ZhiBoParser());
        f12854b.put(JsoupSource.ks, new KSServiceParser());
        f12854b.put(JsoupSource.yt, new YTParser());
        f12854b.put(JsoupSource.smt, new SMTServiceParser());
        f12854b.put(JsoupSource.wqsq, new WQSQServiceParser());
        f12854b.put(JsoupSource.ning_meng, new NingMengParser());
        f12854b.put(JsoupSource.avf, new AVFPlatformParser());
        f12854b.put(JsoupSource.shan_que, new ShanQueParser());
        f12854b.put(JsoupSource.qi_you, new QiYouServiceParser());
        f12854b.put(JsoupSource.you_shou, new YouShouParser());
        f12854b.put(JsoupSource.ri_ye, new RiYeParser());
        f12854b.put(JsoupSource.xiong_mao_shi_pin, new XiongMaoParser());
        f12854b.put(JsoupSource.tian_mei_fake, new TianMeiFakeParser());
    }

    public JsoupVideoResponseCoverter(Retrofit retrofit, MethodSource methodSource, JsoupSource jsoupSource) {
        super(retrofit);
        this.f12855c = methodSource;
        this.f12856d = jsoupSource;
    }

    @Override // com.fanchen.imovie.retrofit.coverter.StringResponseConverter
    /* renamed from: a */
    public Object mo31540a(String str) throws IOException {
        IVideoParser iVideoParser = f12854b.get(this.f12856d);
        if (iVideoParser != null) {
            Retrofit retrofit = this.f12857a;
            if (retrofit != null) {
                String httpUrl = retrofit.m168a().toString();
                if (!TextUtils.isEmpty(httpUrl)) {
                    MethodSource methodSource = this.f12855c;
                    if (methodSource == MethodSource.HOME) {
                        return iVideoParser.home(this.f12857a, httpUrl.substring(0, httpUrl.length() - 1), str);
                    }
                    if (methodSource == MethodSource.SEARCH) {
                        return iVideoParser.search(this.f12857a, httpUrl.substring(0, httpUrl.length() - 1), str);
                    }
                    if (methodSource == MethodSource.DETAILS) {
                        return iVideoParser.details(this.f12857a, httpUrl.substring(0, httpUrl.length() - 1), str);
                    }
                    if (methodSource == MethodSource.INIT) {
                        return ((InitParser) iVideoParser).init(this.f12857a, httpUrl.substring(0, httpUrl.length() - 1), str);
                    }
                    if (methodSource == MethodSource.EXTEND) {
                        return ((AbstractIVideoParserWrapper) iVideoParser).mo10541a(this.f12857a, httpUrl.substring(0, httpUrl.length() - 1), str);
                    }
                    if (methodSource == MethodSource.EXTEND1) {
                        return ((AbstractIVideoParserWrapper) iVideoParser).mo13748b(this.f12857a, httpUrl.substring(0, httpUrl.length() - 1), str);
                    }
                    return null;
                }
                throw new IOException("baseUrl not null");
            }
            throw new IOException("retrofit not null");
        }
        throw new IOException("Parser not found");
    }
}
