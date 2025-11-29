package tencent.p542qm;

import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.aiqu.api.AiQuContentDetailWorker;
import com.qq.ssw.v2.nidongde.avfan.api.AVFContentDetailWorker;
import com.qq.ssw.v2.nidongde.avfan.api.AVFService;
import com.qq.ssw.v2.nidongde.bale.api.BLContentDetailWorker;
import com.qq.ssw.v2.nidongde.bangbangtang.api.BangBangTangContentDetailWorker;
import com.qq.ssw.v2.nidongde.bangbangtang.api.BangBangTangService;
import com.qq.ssw.v2.nidongde.daxiaojie.api.DXJContentDetailWorker;
import com.qq.ssw.v2.nidongde.fiftygrey.api.FGContentDetailWorker;
import com.qq.ssw.v2.nidongde.fiftygrey.api.FGService;
import com.qq.ssw.v2.nidongde.hongxing.api.HXContentDetailWorker;
import com.qq.ssw.v2.nidongde.kuai_gou.api.KuaiGouContentDetailWorker;
import com.qq.ssw.v2.nidongde.kuai_gou.api.KuaiGouService;
import com.qq.ssw.v2.nidongde.lsj.api.LSJContentDetailWorker;
import com.qq.ssw.v2.nidongde.lsj.api.LSJService;
import com.qq.ssw.v2.nidongde.lutube.api.LTContentDetailWorker;
import com.qq.ssw.v2.nidongde.lutube.api.NaNaContentDetailWorker;
import com.qq.ssw.v2.nidongde.madou.api.MDContentDetailWorker;
import com.qq.ssw.v2.nidongde.madou.api.MDPlatformService;
import com.qq.ssw.v2.nidongde.maomi.api.MMContentDetailWorker;
import com.qq.ssw.v2.nidongde.miehuoguan.api.MieHuoGuanService;
import com.qq.ssw.v2.nidongde.migu.api.MiGuContentDetailWorker;
import com.qq.ssw.v2.nidongde.migu.api.MiGuService;
import com.qq.ssw.v2.nidongde.ningmeng.api.NingMengContentDetailWorker;
import com.qq.ssw.v2.nidongde.ningmeng.api.NingMengService;
import com.qq.ssw.v2.nidongde.p012ks.api.KSContentDetailWorker;
import com.qq.ssw.v2.nidongde.p012ks.api.KSService;
import com.qq.ssw.v2.nidongde.p014mt.api.MTContentDetailWorker;
import com.qq.ssw.v2.nidongde.p014mt.api.MTService;
import com.qq.ssw.v2.nidongde.p016sg.api.SGContentDetailWorker;
import com.qq.ssw.v2.nidongde.p016sg.api.SGService;
import com.qq.ssw.v2.nidongde.papa51.api.PaPa51ContentDetailWorker;
import com.qq.ssw.v2.nidongde.papa51.api.PaPa51Service;
import com.qq.ssw.v2.nidongde.qiukui.api.QiuKuiContentDetailWorker;
import com.qq.ssw.v2.nidongde.qiyou.api.QiYouService;
import com.qq.ssw.v2.nidongde.regou.api.ReGouContentDetailWorker;
import com.qq.ssw.v2.nidongde.regou.api.ReGouService;
import com.qq.ssw.v2.nidongde.riye.api.RiYeContentDetailWorker;
import com.qq.ssw.v2.nidongde.riye.api.RiYeService;
import com.qq.ssw.v2.nidongde.shanque.api.ShanQueContentDetailWorker;
import com.qq.ssw.v2.nidongde.shanque.api.ShanQueService;
import com.qq.ssw.v2.nidongde.smt.api.SMTContentDetailWorker;
import com.qq.ssw.v2.nidongde.smt.api.SMTService;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.TMFakeContentDetailWorker;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.TianMeiFakeService;
import com.qq.ssw.v2.nidongde.tom.api.TomContentDetailWorker;
import com.qq.ssw.v2.nidongde.tom.api.TomService;
import com.qq.ssw.v2.nidongde.wowo.api.WoWoContentDetailWorker;
import com.qq.ssw.v2.nidongde.wqsq.api.WQSQContentDetailWorker;
import com.qq.ssw.v2.nidongde.wqsq.api.WQSQService;
import com.qq.ssw.v2.nidongde.xiangjiao.api.XJContentDetailWorker;
import com.qq.ssw.v2.nidongde.xiaozhu.api.XiaoZhuContentDetailWorker;
import com.qq.ssw.v2.nidongde.xiongmao.api.XiongMaoService;
import com.qq.ssw.v2.nidongde.yabo.api.YaBoContentDetailWorker;
import com.qq.ssw.v2.nidongde.yaojing.api.YJContentDetailWorker;
import com.qq.ssw.v2.nidongde.yaojing.api.YJService;
import com.qq.ssw.v2.nidongde.yingtao.api.YTContentDetailWorker;
import com.qq.ssw.v2.nidongde.yingtao.api.YTService;
import com.qq.ssw.v2.nidongde.youshou.api.YouShouContentDetailWorker;
import com.qq.ssw.v2.nidongde.youshou.api.YouShouService;
import com.qq.ssw.v2.nidongde.zyd.api.ZYDService;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.HashMap;
import java.util.Map;
import tencent.p071bk.QiuKuiService;
import tencent.p096cd.EnumCode;
import tencent.p096cd.EnumCodeMap;
import tencent.p203fo.XiaoZhuShiPinService;
import tencent.p256hf.HGPlatformService;
import tencent.p347kd.AiQuService;
import tencent.p388ln.XiangjiaoService;
import tencent.p414mi.ManManLuNovelPresenter;
import tencent.p445ni.ManManLuPresenter;
import tencent.p472oe.DXJService;
import tencent.p473of.HongXingService;
import tencent.p538qi.MaoMiService;
import tencent.p658ue.LutubeService;
import tencent.p666um.WoWoSheQuService;
import tencent.p689ve.MaoMiCartoonService;
import tencent.p690vf.KHPlatformService;
import tencent.p720we.MuMuService;
import tencent.p723wh.LutubeHandler;
import tencent.p730wo.YaBoYuLeConfig;
import tencent.p730wo.YaBoYuLeService;
import tencent.p750xd.BaleService;
import tencent.p751xe.NanGuaService;
import tencent.p782ye.XFBHandler;
import tencent.p782ye.XingFuBaoService;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: Platform.java */
/* renamed from: tencent.qm.a */
/* loaded from: classes.dex */
public enum EnumC4689a implements EnumCode {
    XiangJiaoV2(33, XiangjiaoService.class.getName(), XJContentDetailWorker.class.getName()),
    KuaiGou_ZhiBo(34, AbstractC4691b.class.getName()),
    Hong_Xing_Shi_Pin(41, HongXingService.class.getName(), HXContentDetailWorker.class.getName()),
    XingFuBao_SaoFu_LaoYa(50, XingFuBaoService.class.getName()),
    XingFuBao_QingQingCao_HUA_JIAO(52, XingFuBaoService.class.getName()),
    XingFuBao_ShaYu_SiGua(53, XingFuBaoService.class.getName()),
    XingFuBao_JiaLi(54, XingFuBaoService.class.getName()),
    XingFuBao_LaJiao_QiuKui(55, XingFuBaoService.class.getName()),
    XingFuBao_FanHao_NAN_GUA(83, XingFuBaoService.class.getName()),
    XingFuBao_XiangXue_QIE_ZI(84, XingFuBaoService.class.getName()),
    WO_WO_SHE_QU(70, WoWoSheQuService.class.getName(), WoWoContentDetailWorker.class.getName()),
    XIAO_ZHU_SHI_PIN(72, XiaoZhuShiPinService.class.getName(), XiaoZhuContentDetailWorker.class.getName()),
    AI_QU_SHI_PIN(73, AiQuService.class.getName(), AiQuContentDetailWorker.class.getName()),
    Huang_Gua_Shi_Pin(78, YaBoYuLeService.class.getName(), YaBoContentDetailWorker.class.getName()),
    Nan_Nan_Shi_Pin(79, YaBoYuLeService.class.getName(), YaBoContentDetailWorker.class.getName()),
    Nv_Nv_Shi_Pin(80, YaBoYuLeService.class.getName(), YaBoContentDetailWorker.class.getName()),
    NAN_GUA_SHI_PIN(82, NanGuaService.class.getName()),
    MaoMiShiPin(85, MaoMiService.class.getName(), MMContentDetailWorker.class.getName()),
    LuTubeAv(86, LutubeService.class.getName(), LTContentDetailWorker.class.getName()),
    LuTubeGuoNei(87, LutubeService.class.getName(), LTContentDetailWorker.class.getName()),
    MaoMiCartoon(89, MaoMiCartoonService.class.getName()),
    MaoMiNovel(90, ManManLuNovelPresenter.class.getName()),
    MuMu(91, MuMuService.class.getName()),
    HG_OFFICIAL(93, HGPlatformService.class.getName()),
    KH(94, KHPlatformService.class.getName()),
    NaNaGuoNei(95, LutubeService.class.getName(), NaNaContentDetailWorker.class.getName()),
    NaNaAv(96, LutubeService.class.getName(), NaNaContentDetailWorker.class.getName()),
    FiftyGrey(97, FGService.class.getName(), FGContentDetailWorker.class.getName()),
    XRK(44, SGService.class.getName(), SGContentDetailWorker.class.getName()),
    SG(99, SGService.class.getName(), SGContentDetailWorker.class.getName()),
    QK(100, SGService.class.getName(), SGContentDetailWorker.class.getName()),
    DXJ_AV(115, DXJService.class.getName(), DXJContentDetailWorker.class.getName()),
    DXJ_JX(116, DXJService.class.getName(), DXJContentDetailWorker.class.getName()),
    YTB(UMErrorCode.E_UM_BE_CREATE_FAILED, SGService.class.getName(), SGContentDetailWorker.class.getName()),
    ZYD(103, ZYDService.class.getName()),
    YaoJing(104, YJService.class.getName(), YJContentDetailWorker.class.getName()),
    TOM(105, TomService.class.getName(), TomContentDetailWorker.class.getName()),
    MD(108, MDPlatformService.class.getName(), MDContentDetailWorker.class.getName()),
    KS(109, KSService.class.getName(), KSContentDetailWorker.class.getName()),
    HTT(110, KSService.class.getName(), KSContentDetailWorker.class.getName()),
    YT(UMErrorCode.E_UM_BE_DEFLATE_FAILED, YTService.class.getName(), YTContentDetailWorker.class.getName()),
    MT_AV(UMErrorCode.E_UM_BE_RAW_OVERSIZE, MTService.class.getName(), MTContentDetailWorker.class.getName()),
    SMT(UMErrorCode.E_UM_BE_FILE_OVERSIZE, SMTService.class.getName(), SMTContentDetailWorker.class.getName()),
    WQSQ(117, WQSQService.class.getName(), WQSQContentDetailWorker.class.getName()),
    CM(118, QiuKuiService.class.getName(), QiuKuiContentDetailWorker.class.getName()),
    NingMeng(119, NingMengService.class.getName(), NingMengContentDetailWorker.class.getName()),
    Bala(47, BaleService.class.getName(), BLContentDetailWorker.class.getName()),
    LSJ(106, LSJService.class.getName(), LSJContentDetailWorker.class.getName()),
    CL(107, LSJService.class.getName(), LSJContentDetailWorker.class.getName()),
    AVF(9120, AVFService.class.getName(), AVFContentDetailWorker.class.getName()),
    TJJ(121, AVFService.class.getName(), AVFContentDetailWorker.class.getName()),
    SHAN_QUE(IjkMediaMeta.FF_PROFILE_H264_HIGH_422, ShanQueService.class.getName(), ShanQueContentDetailWorker.class.getName()),
    QiYou(123, QiYouService.class.getName()),
    YouShou(124, YouShouService.class.getName(), YouShouContentDetailWorker.class.getName()),
    RiYe(125, RiYeService.class.getName(), RiYeContentDetailWorker.class.getName()),
    XiongMaoDSP(126, XiongMaoService.class.getName()),
    XiongMao(127, XiongMaoService.class.getName()),
    TianMeiFake(RecyclerView.AbstractC0155d0.FLAG_IGNORE, TianMeiFakeService.class.getName(), TMFakeContentDetailWorker.class.getName()),
    TianMeiFakeShortVideo(129, TianMeiFakeService.class.getName(), TMFakeContentDetailWorker.class.getName()),
    KS_DSP(130, KSService.class.getName(), KSContentDetailWorker.class.getName()),
    LAI_LIAO(131, ""),
    XiangYao(132, ""),
    ManManLu(133, ManManLuPresenter.class.getName()),
    XiaoHuangShu(134, ManManLuPresenter.class.getName()),
    ManManLu_Novel(135, ManManLuNovelPresenter.class.getName()),
    ReGouDSP(136, ReGouService.class.getName(), ReGouContentDetailWorker.class.getName()),
    ReGouGuoNei(137, ReGouService.class.getName(), ReGouContentDetailWorker.class.getName()),
    BangBangTang(138, BangBangTangService.class.getName(), BangBangTangContentDetailWorker.class.getName()),
    KuaiGou(139, KuaiGouService.class.getName(), KuaiGouContentDetailWorker.class.getName()),
    YaoJing_DSP(140, YJService.class.getName(), YJContentDetailWorker.class.getName()),
    FuLaoYouMa_AV(141, LutubeService.class.getName(), LTContentDetailWorker.class.getName()),
    FuLaoWuMa_GuoNei(142, LutubeService.class.getName(), LTContentDetailWorker.class.getName()),
    MiGu(143, MiGuService.class.getName(), MiGuContentDetailWorker.class.getName()),
    PaPa51(IjkMediaMeta.FF_PROFILE_H264_HIGH_444, PaPa51Service.class.getName(), PaPa51ContentDetailWorker.class.getName()),
    PaPa51_DSP(145, MiGuService.class.getName(), MiGuContentDetailWorker.class.getName()),
    MaoMiDSP(146, AbstractC4691b.class.getName(), AbstractC4690a.class.getName()),
    KuaiGOu_DSP91(147, AbstractC4691b.class.getName(), AbstractC4690a.class.getName()),
    MieHuoGuan(1148, MieHuoGuanService.class.getName(), AbstractC4690a.class.getName()),
    TEMP(9999, "");
    

    /* renamed from: L0 */
    public static final EnumCodeMap<EnumC4689a> f18297L0 = new EnumCodeMap<>(EnumC4689a.class);

    /* renamed from: M0 */
    public static final C4692c f18298M0 = new C4692c();
    public final String contendDetailWorkerName;
    public final String serviceName;
    public final int type;

    /* compiled from: Platform.java */
    /* renamed from: tencent.qm.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC4690a {
    }

    /* compiled from: Platform.java */
    /* renamed from: tencent.qm.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC4691b {
    }

    /* compiled from: Platform.java */
    /* renamed from: tencent.qm.a$c */
    /* loaded from: classes.dex */
    public static class C4692c {

        /* renamed from: a */
        public final Map<String, EnumC4689a> f18364a = new HashMap();

        public C4692c() {
            EnumC4689a[] aVarArr;
            for (EnumC4689a aVar : (EnumC4689a[]) EnumC4689a.class.getEnumConstants()) {
                this.f18364a.put(aVar.serviceName, aVar);
            }
        }
    }

    EnumC4689a(int i, String str) {
        this.type = i;
        this.serviceName = str;
        this.contendDetailWorkerName = "";
    }

    /* renamed from: b */
    public static EnumC4689a m4489b(int i) {
        return (EnumC4689a) f18297L0.m9377a(i);
    }

    /* renamed from: f */
    public static EnumC4689a m4488f(String str) {
        EnumC4689a aVar = f18298M0.f18364a.get(str);
        if (aVar.serviceName.equals(XingFuBaoService.class.getName())) {
            return XFBHandler.f26482a;
        }
        if (aVar.serviceName.equals(YaBoYuLeService.class.getName())) {
            return YaBoYuLeConfig.f23889c;
        }
        if (!aVar.serviceName.equals(LutubeService.class.getName())) {
            return aVar;
        }
        LutubeHandler bVar = LutubeHandler.f23749a;
        return LutubeHandler.f23750b;
    }

    @Override // tencent.p096cd.EnumCode
    /* renamed from: a */
    public int mo4490a() {
        return this.type;
    }

    EnumC4689a(int i, String str, String str2) {
        this.type = i;
        this.serviceName = str;
        this.contendDetailWorkerName = str2;
    }
}
