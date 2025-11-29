package com.hex.wanshiwu.v2.nidongde.videolist;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.hex.wanshiwu.v2.core.adapter.FragmentStateWithTitleAdapter;
import com.hex.wanshiwu.v2.core.utils.EnumCode;
import com.hex.wanshiwu.v2.core.utils.EnumCodeMap;
import com.hex.wanshiwu.v2.nidongde.avfan.api.AVFService;
import com.hex.wanshiwu.v2.nidongde.engine.aiqu.AiQuService;
import com.hex.wanshiwu.v2.nidongde.engine.bale.BaleService;
import com.hex.wanshiwu.v2.nidongde.engine.cangjige.CangJiGeService;
import com.hex.wanshiwu.v2.nidongde.engine.common.Channel;
import com.hex.wanshiwu.v2.nidongde.engine.common.VideoListPagerAdapter;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.HongXingService;
import com.hex.wanshiwu.v2.nidongde.engine.loufeng.LouFengService;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeService;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiCartoonService;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiNovelService;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiService;
import com.hex.wanshiwu.v2.nidongde.engine.meimeng.MeiMengService;
import com.hex.wanshiwu.v2.nidongde.engine.mumu.MuMuService;
import com.hex.wanshiwu.v2.nidongde.engine.nangua.NanGuaService;
import com.hex.wanshiwu.v2.nidongde.engine.p355cm.CMService;
import com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.WoWoSheQuService;
import com.hex.wanshiwu.v2.nidongde.engine.xiangjiao.XiangjiaoService;
import com.hex.wanshiwu.v2.nidongde.engine.xiaozhu.XiaoZhuShiPinService;
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XFBHandler;
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XingFuBaoService;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeParser;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeService;
import com.hex.wanshiwu.v2.nidongde.engine.yumi.YuMiService;
import com.hex.wanshiwu.v2.nidongde.engine.zhibo.ZhiBoService;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.FGService;
import com.hex.wanshiwu.v2.nidongde.lsj.api.LSJService;
import com.hex.wanshiwu.v2.nidongde.madou.api.MDPlatformService;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengService;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.HGPlatformService;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.KHPlatformService;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.KSService;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.MTService;
import com.hex.wanshiwu.v2.nidongde.p364sg.api.SGService;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.QiYouService;
import com.hex.wanshiwu.v2.nidongde.riye.api.RiYeService;
import com.hex.wanshiwu.v2.nidongde.shanque.api.ShanQueService;
import com.hex.wanshiwu.v2.nidongde.smt.api.SMTService;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeService;
import com.hex.wanshiwu.v2.nidongde.tom.api.TomService;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.WQSQService;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoService;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.YJService;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.YTService;
import com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouService;
import com.hex.wanshiwu.v2.nidongde.zyd.api.ZYDService;
import com.tencent.smtt.utils.TbsLog;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.hex.wanshiwu.v2.nidongde.videolist.Platform */
/* loaded from: classes2.dex */
public enum Platform implements EnumCode {
    XiangJiaoV2(33, XiangjiaoService.class.getName()),
    ZhiBo(34, ZhiBoService.class.getName()),
    Hong_Xing_Shi_Pin(41, HongXingService.class.getName()),
    XingFuBao_SaoFu_LaoYa(50, XingFuBaoService.class.getName()),
    XingFuBao_QingQingCao_HUA_JIAO(52, XingFuBaoService.class.getName()),
    XingFuBao_ShaYu_SiGua(53, XingFuBaoService.class.getName()),
    XingFuBao_JiaLi(54, XingFuBaoService.class.getName()),
    XingFuBao_LaJiao_QiuKui(55, XingFuBaoService.class.getName()),
    XingFuBao_FanHao_NAN_GUA(83, XingFuBaoService.class.getName()),
    XingFuBao_XiangXue_QIE_ZI(84, XingFuBaoService.class.getName()),
    WO_WO_SHE_QU(70, WoWoSheQuService.class.getName()),
    YU_MI_SHI_PIN(71, YuMiService.class.getName()),
    XIAO_ZHU_SHI_PIN(72, XiaoZhuShiPinService.class.getName()),
    AI_QU_SHI_PIN(73, AiQuService.class.getName()),
    CANG_JI_GE(74, CangJiGeService.class.getName()),
    Huang_Gua_Shi_Pin(78, YaBoYuLeService.class.getName()),
    Nan_Nan_Shi_Pin(79, YaBoYuLeService.class.getName()),
    Nv_Nv_Shi_Pin(80, YaBoYuLeService.class.getName()),
    Mei_Meng_Shi_Pin(81, MeiMengService.class.getName()),
    NAN_GUA_SHI_PIN(82, NanGuaService.class.getName()),
    MaoMiShiPin(85, MaoMiService.class.getName()),
    LuTubeAv(86, LutubeService.class.getName()),
    LuTubeGuoNei(87, LutubeService.class.getName()),
    LouFeng(88, LouFengService.class.getName()),
    MaoMiCartoon(89, MaoMiCartoonService.class.getName()),
    MaoMiNovel(90, MaoMiNovelService.class.getName()),
    MuMu(91, MuMuService.class.getName()),
    HG_OFFICIAL(93, HGPlatformService.class.getName()),
    KH(94, KHPlatformService.class.getName()),
    NaNaGuoNei(95, LutubeService.class.getName()),
    NaNaAv(96, LutubeService.class.getName()),
    FiftyGrey(97, FGService.class.getName()),
    XRK(44, SGService.class.getName()),
    SG(99, SGService.class.getName()),
    QK(100, SGService.class.getName()),
    MT_GuoNei(102, MTService.class.getName()),
    ZYD(103, ZYDService.class.getName()),
    YaoJing(104, YJService.class.getName()),
    TOM(105, TomService.class.getName()),
    LSJ(106, LSJService.class.getName()),
    CL(107, LSJService.class.getName()),
    MD(108, MDPlatformService.class.getName()),
    KS(109, KSService.class.getName()),
    HTT(110, KSService.class.getName()),
    YT(112, YTService.class.getName()),
    MT_AV(113, MTService.class.getName()),
    SMT(114, SMTService.class.getName()),
    DXJ_AV(115, SGService.class.getName()),
    DXJ_JX(116, SGService.class.getName()),
    WQSQ(117, WQSQService.class.getName()),
    CM(118, CMService.class.getName()),
    NingMeng(119, NingMengService.class.getName()),
    Bala(47, BaleService.class.getName()),
    AVF(120, AVFService.class.getName()),
    TJJ(121, AVFService.class.getName()),
    SHAN_QUE(122, ShanQueService.class.getName()),
    QiYou(123, QiYouService.class.getName()),
    YouShou(124, YouShouService.class.getName()),
    RiYe(125, RiYeService.class.getName()),
    XiongMaoDSP(126, XiongMaoService.class.getName()),
    XiongMao(127, XiongMaoService.class.getName()),
    TianMeiFake(128, TianMeiFakeService.class.getName()),
    TianMeiFakeShortVideo(129, TianMeiFakeService.class.getName()),
    KS_DSP(130, KSService.class.getName()),
    LAI_LIAO(131, KSService.class.getName()),
    XiangYao(132, KSService.class.getName()),
    ManManLu(1111, KSService.class.getName()),
    YTB(111, SGService.class.getName()),
    TEMP(TbsLog.TBSLOG_CODE_SDK_INIT, NingMengService.class.getName());
    

    /* renamed from: ua */
    public final int f31561ua;

    /* renamed from: va */
    public final String f31562va;

    /* renamed from: ra */
    public static final EnumCodeMap<Platform> f31550ra = new EnumCodeMap<>(Platform.class);

    /* renamed from: sa */
    public static final NameMapper f31552sa = new NameMapper();

    /* renamed from: com.hex.wanshiwu.v2.nidongde.videolist.Platform$NameMapper */
    /* loaded from: classes2.dex */
    private static class NameMapper {

        /* renamed from: a */
        public final Map<String, Platform> f31563a = new HashMap();

        public NameMapper() {
            Platform[] platformArr;
            for (Platform platform : (Platform[]) Platform.class.getEnumConstants()) {
                this.f31563a.put(platform.f31562va, platform);
            }
        }

        /* renamed from: a */
        public Platform m10775a(String str) {
            Platform platform = this.f31563a.get(str);
            if (platform.f31562va.equals(XingFuBaoService.class.getName())) {
                return XFBHandler.f29686a;
            }
            if (platform.f31562va.equals(YaBoYuLeService.class.getName())) {
                return YaBoYuLeParser.f29695c;
            }
            return platform.f31562va.equals(LutubeService.class.getName()) ? LutubeHandler.f29618a.m13764m() : platform;
        }
    }

    Platform(int i, String str) {
        this.f31561ua = i;
        this.f31562va = str;
    }

    @NonNull
    /* renamed from: a */
    public static Platform m10779a(int i) {
        return (Platform) f31550ra.m14513a(i);
    }

    @Override // com.hex.wanshiwu.p345v2.core.utils.EnumCode
    /* renamed from: c */
    public int mo10776c() {
        return this.f31561ua;
    }

    /* renamed from: a */
    public static Platform m10777a(String str) {
        return f31552sa.m10775a(str);
    }

    /* renamed from: a */
    public FragmentStateWithTitleAdapter m10778a(FragmentActivity fragmentActivity, List<Channel> list) {
        return new VideoListPagerAdapter(fragmentActivity, list, this.f31562va);
    }
}
