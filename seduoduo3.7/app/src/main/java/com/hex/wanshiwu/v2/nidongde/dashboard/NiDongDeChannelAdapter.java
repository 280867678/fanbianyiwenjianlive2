package com.hex.wanshiwu.v2.nidongde.dashboard;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.AbstractMovieApplication;
import com.fanchen.imovie.entity.VideoCategory;
import com.fanchen.imovie.util.SystemUtil;
import com.fanchen.imovie.view.TriangleLabelView;
import com.hex.wanshiwu.base.BaseAdapter;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationActivity;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationWithToolBarActivity;
import com.hex.wanshiwu.v2.model.p352ad.ADVideoCategory;
import com.hex.wanshiwu.v2.nidongde.aiqu.main.AiQuMainActivity;
import com.hex.wanshiwu.v2.nidongde.avfan.launch.AVFLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.bale.main.BaLeMainActivity;
import com.hex.wanshiwu.v2.nidongde.daxiaojie.main.DXJMainActivity;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeParser;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.launch.FGLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.hongxing.main.HXMainActivity;
import com.hex.wanshiwu.v2.nidongde.lailiao.launch.LaiLiaoLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.loufeng.main.LouFengMainActivity;
import com.hex.wanshiwu.v2.nidongde.lsj.launch.LSJLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.lutube.launch.LTLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.madou.launch.MDLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.manmanlu.launch.ManManLuLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.maomi.main.MMMainActivity;
import com.hex.wanshiwu.v2.nidongde.maomi.novel.MMNovelActivity;
import com.hex.wanshiwu.v2.nidongde.ningmeng.launch.NingMengLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.p357hg.launch.HGLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.p358kh.launch.KHLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.p361ks.launch.KSLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.p363mt.main.MTMainActivity;
import com.hex.wanshiwu.v2.nidongde.p364sg.main.SGMainActivity;
import com.hex.wanshiwu.v2.nidongde.qiukui.main.QiuKuiMainActivity;
import com.hex.wanshiwu.v2.nidongde.qiyou.launch.QiYouLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.riye.launch.RiYeLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.shanque.main.ShanQueMainActivity;
import com.hex.wanshiwu.v2.nidongde.smt.launch.SMTLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.launch.TianMeiFakeLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.tom.launch.TomLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.wowo.main.WoWoMainActivity;
import com.hex.wanshiwu.v2.nidongde.wqsq.launch.WQSQLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.xfb.main.XFBMainActivity;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.main.XJMainActivity;
import com.hex.wanshiwu.v2.nidongde.xiangyao.launch.XiangYaoLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.main.XiaoZhuMainActivity;
import com.hex.wanshiwu.v2.nidongde.xiongmao.launch.XiongMaoLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.yabo.YaBoActivity;
import com.hex.wanshiwu.v2.nidongde.yaojing.main.YJMainActivity;
import com.hex.wanshiwu.v2.nidongde.yingtao.launch.YTLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.youshou.launch.YouShouLaunchActivity;
import com.hex.wanshiwu.v2.nidongde.yumi.main.YuMiMainActivity;
import com.hex.wanshiwu.v2.nidongde.zhibo.main.ZBMainActivity;
import com.hex.wanshiwu.v2.nidongde.zyd.launch.ZYDLaunchActivity;
import com.hex.wanshiwu.v2.p353na.NativeInvoker;
import com.hex.wanshiwu.v2.util.CommonUtils;
import com.hex.wanshiwu.v2.util.ImgPathUtils;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.util.GlideUtil;
import com.hex.wanshiwu.util.RouterUtil;

/* renamed from: com.hex.wanshiwu.v2.nidongde.dashboard.NiDongDeChannelAdapter */
/* loaded from: classes2.dex */
public class NiDongDeChannelAdapter extends BaseAdapter<VideoCategory> {

    /* renamed from: d */
    public static final String f29552d = "NiDongDeChannelAdapter";

    /* renamed from: e */
    public Activity f29553e;

    /* renamed from: f */
    public Fragment f29554f;

    public NiDongDeChannelAdapter(Activity activity, Fragment fragment) {
        this.f29553e = activity;
        this.f29554f = fragment;
    }

    /* renamed from: A */
    public final boolean m13903A(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.TOM.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(TomLaunchActivity.Companion.m10857a(this.f29553e, videoCategory.getType()));
        return true;
    }

    /* renamed from: B */
    public final boolean m13902B(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.TianMeiFake.f31561ua && videoCategory.getType() != Platform.TianMeiFakeShortVideo.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(TianMeiFakeLaunchActivity.Companion.m10990a(this.f29553e, videoCategory.getType()));
        return true;
    }

    /* renamed from: C */
    public final boolean m13901C(VideoCategory videoCategory) {
        if (videoCategory.getType() != 60000) {
            return false;
        }
        SystemUtil.m31506a(this.f29553e, videoCategory.getUrl());
        return true;
    }

    /* renamed from: D */
    public final boolean m13900D(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.WQSQ.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(WQSQLaunchActivity.Companion.m10531a(this.f29553e, videoCategory.type));
        return true;
    }

    /* renamed from: E */
    public final boolean m13899E(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.WO_WO_SHE_QU.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(AbsBottomNavigationWithToolBarActivity.newIntent(this.f29553e, videoCategory.title, WoWoMainActivity.class));
        return true;
    }

    /* renamed from: F */
    public final boolean m13898F(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.XingFuBao_SaoFu_LaoYa.f31561ua && videoCategory.getType() != Platform.XingFuBao_QingQingCao_HUA_JIAO.f31561ua && videoCategory.getType() != Platform.XingFuBao_ShaYu_SiGua.f31561ua && videoCategory.getType() != Platform.XingFuBao_JiaLi.f31561ua && videoCategory.getType() != Platform.XingFuBao_LaJiao_QiuKui.f31561ua && videoCategory.getType() != Platform.XingFuBao_FanHao_NAN_GUA.f31561ua && videoCategory.getType() != Platform.XingFuBao_XiangXue_QIE_ZI.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(XFBMainActivity.Companion.m10432a(this.f29553e, videoCategory.getType(), videoCategory.channels, videoCategory.getTitle()));
        return true;
    }

    /* renamed from: G */
    public final boolean m13897G(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.XiangJiaoV2.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(AbsBottomNavigationWithToolBarActivity.newIntent(this.f29553e, videoCategory.title, XJMainActivity.class));
        return true;
    }

    /* renamed from: H */
    public final boolean m13896H(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.XiangYao.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(XiangYaoLaunchActivity.Companion.m10205a(this.f29553e, videoCategory.getType()));
        return true;
    }

    /* renamed from: I */
    public final boolean m13895I(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.XIAO_ZHU_SHI_PIN.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(AbsBottomNavigationWithToolBarActivity.newIntent(this.f29553e, videoCategory.title, XiaoZhuMainActivity.class));
        return true;
    }

    /* renamed from: J */
    public final boolean m13894J(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.XiongMaoDSP.f31561ua && videoCategory.getType() != Platform.XiongMao.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(XiongMaoLaunchActivity.Companion.m9778a(this.f29553e, videoCategory.getType()));
        return true;
    }

    /* renamed from: K */
    public final boolean m13893K(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.YaoJing.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(YJMainActivity.Companion.m9659a(this.f29553e, videoCategory.getType(), videoCategory.title));
        return true;
    }

    /* renamed from: L */
    public final boolean m13892L(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.YT.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(YTLaunchActivity.Companion.m9618a(this.f29553e, videoCategory.type));
        return true;
    }

    /* renamed from: M */
    public final boolean m13891M(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.Huang_Gua_Shi_Pin.f31561ua && videoCategory.getType() != Platform.Nv_Nv_Shi_Pin.f31561ua) {
            return false;
        }
        YaBoYuLeParser.f29694b.clear();
        YaBoYuLeParser.f29694b.put("Origin", AppConst.YaBoYuLeConfig.f28982b);
        YaBoYuLeParser.f29694b.put("Referer", AppConst.YaBoYuLeConfig.f28985e);
        YaBoYuLeParser.f29694b.put("Version", AppConst.YaBoYuLeConfig.f28986f);
        YaBoYuLeParser.f29694b.put("BundleID", AppConst.YaBoYuLeConfig.f28983c);
        YaBoYuLeParser.f29694b.put("User-Agent", AppConst.YaBoYuLeConfig.f28984d);
        this.f29553e.startActivity(YaBoActivity.Companion.m9743a(this.f29553e, videoCategory.getType()));
        return true;
    }

    /* renamed from: N */
    public final boolean m13890N(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.YouShou.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(YouShouLaunchActivity.Companion.m9510a(this.f29553e, videoCategory.getType()));
        return true;
    }

    /* renamed from: O */
    public final boolean m13889O(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.AI_QU_SHI_PIN.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(AbsBottomNavigationWithToolBarActivity.newIntent(this.f29553e, videoCategory.title, AiQuMainActivity.class));
        return true;
    }

    /* renamed from: P */
    public final boolean m13888P(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.ZhiBo.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(AbsBottomNavigationWithToolBarActivity.newIntent(this.f29553e, videoCategory.title, ZBMainActivity.class));
        return true;
    }

    /* renamed from: Q */
    public final boolean m13887Q(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.ZYD.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(ZYDLaunchActivity.Companion.m9241a(this.f29553e, videoCategory.getType()));
        return true;
    }

    /* renamed from: R */
    public final void m13886R(VideoCategory videoCategory) {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("qcl_user_id", NativeInvoker.m14379a());
        bundle.putBoolean("qcl_is_vip", RouterUtil.m14682c());
        bundle.putString("qcl_channel_name", videoCategory.title);
        if (videoCategory instanceof ADVideoCategory) {
            i = 1;
        } else {
            i = videoCategory.isFree ? 2 : 0;
        }
        bundle.putInt("qcl_click_item_type", i);
        AbstractMovieApplication.analyticsInstance.m16660a("qcl_on_click_ni_dong_de", bundle);
    }

    /* renamed from: S */
    public void m13885S(VideoCategory videoCategory) {
        m13886R(videoCategory);
        if (!m13884a(videoCategory) && !m13901C(videoCategory) && !m13875h(videoCategory) && !m13863t(videoCategory) && !m13897G(videoCategory) && !m13866q(videoCategory) && !m13869n(videoCategory) && !m13891M(videoCategory) && !m13880c(videoCategory) && !m13889O(videoCategory) && !m13895I(videoCategory) && !m13879d(videoCategory) && !m13871l(videoCategory) && !m13899E(videoCategory) && !m13874i(videoCategory) && !m13878e(videoCategory) && !m13873j(videoCategory) && !m13888P(videoCategory) && !m13876g(videoCategory) && !m13898F(videoCategory) && !m13859x(videoCategory) && !m13865r(videoCategory) && !m13887Q(videoCategory) && !m13903A(videoCategory) && !m13893K(videoCategory) && !m13870m(videoCategory) && !m13867p(videoCategory) && !m13872k(videoCategory) && !m13892L(videoCategory) && !m13858y(videoCategory) && !m13900D(videoCategory) && !m13877f(videoCategory) && !m13862u(videoCategory) && !m13881b(videoCategory) && !m13857z(videoCategory) && !m13861v(videoCategory) && !m13890N(videoCategory) && !m13860w(videoCategory) && !m13894J(videoCategory) && !m13902B(videoCategory) && !m13868o(videoCategory) && !m13896H(videoCategory) && !m13864s(videoCategory)) {
            try {
                m13882a(Platform.m10779a(videoCategory.getType()), videoCategory);
                NiDongDeListActivity.startActivity(this.f29553e, videoCategory.getTitle(), videoCategory.getType(), videoCategory.channels, videoCategory.isFree);
            } catch (Exception unused) {
                ToastUtil.m8893a("请更新app后使用");
                String str = f29552d;
                Log.e(str, "not found handle nidongde " + videoCategory.getType());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public RecyclerView.ViewHolder mo8887b(ViewGroup viewGroup, int i) {
        return new ImageViewHolder(LayoutInflater.from(this.f29553e).inflate(R.layout.item_home_category, viewGroup, false));
    }

    /* renamed from: c */
    public final boolean m13880c(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.YU_MI_SHI_PIN.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(AbsBottomNavigationActivity.newIntent(this.f29553e, YuMiMainActivity.class));
        return true;
    }

    /* renamed from: d */
    public final boolean m13879d(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.Bala.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(AbsBottomNavigationActivity.newIntent(this.f29553e, BaLeMainActivity.class));
        return true;
    }

    /* renamed from: e */
    public final boolean m13878e(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.CM.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(QiuKuiMainActivity.Companion.m11641a(this.f29553e, videoCategory.type));
        return true;
    }

    /* renamed from: f */
    public final boolean m13877f(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.DXJ_AV.f31561ua && videoCategory.getType() != Platform.DXJ_JX.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(DXJMainActivity.Companion.m13820a(this.f29553e, videoCategory.type, videoCategory.title));
        return true;
    }

    /* renamed from: g */
    public final boolean m13876g(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.FiftyGrey.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(FGLaunchActivity.Companion.m13705a(this.f29553e));
        return true;
    }

    /* renamed from: h */
    public final boolean m13875h(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.HG_OFFICIAL.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(HGLaunchActivity.Companion.m13527a(this.f29553e));
        return true;
    }

    /* renamed from: i */
    public final boolean m13874i(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.Hong_Xing_Shi_Pin.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(AbsBottomNavigationWithToolBarActivity.newIntent(this.f29553e, videoCategory.title, HXMainActivity.class));
        return true;
    }

    /* renamed from: j */
    public final boolean m13873j(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.KH.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(KHLaunchActivity.Companion.m13188a(this.f29553e));
        return true;
    }

    /* renamed from: k */
    public final boolean m13872k(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.KS.f31561ua && videoCategory.getType() != Platform.HTT.f31561ua && videoCategory.getType() != Platform.KS_DSP.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(KSLaunchActivity.Companion.m12936a(this.f29553e, videoCategory.type));
        return true;
    }

    /* renamed from: l */
    public final boolean m13871l(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.LouFeng.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(LouFengMainActivity.Companion.m12623a(this.f29553e, videoCategory.channels));
        return true;
    }

    /* renamed from: m */
    public final boolean m13870m(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.LSJ.f31561ua && videoCategory.getType() != Platform.CL.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(LSJLaunchActivity.Companion.m12574a(this.f29553e, videoCategory.getType()));
        return true;
    }

    /* renamed from: n */
    public final boolean m13869n(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.LuTubeAv.f31561ua && videoCategory.getType() != Platform.LuTubeGuoNei.f31561ua && videoCategory.getType() != Platform.NaNaAv.f31561ua && videoCategory.getType() != Platform.NaNaGuoNei.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(LTLaunchActivity.Companion.m12343a(this.f29553e, videoCategory.icon, videoCategory.channels, videoCategory.getType()));
        return true;
    }

    /* renamed from: o */
    public final boolean m13868o(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.LAI_LIAO.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(LaiLiaoLaunchActivity.Companion.m12762a(this.f29553e, videoCategory.getType()));
        return true;
    }

    /* renamed from: p */
    public final boolean m13867p(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.MD.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(MDLaunchActivity.Companion.m12197a(this.f29553e));
        return true;
    }

    /* renamed from: q */
    public final boolean m13866q(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.MaoMiNovel.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(MMNovelActivity.Companion.m11913a(this.f29553e));
        return true;
    }

    /* renamed from: r */
    public final boolean m13865r(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.MT_AV.f31561ua && videoCategory.getType() != Platform.MT_GuoNei.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(MTMainActivity.Companion.m11884a(this.f29553e, videoCategory.getType()));
        return true;
    }

    /* renamed from: s */
    public final boolean m13864s(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.ManManLu.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(ManManLuLaunchActivity.Companion.m12014a(this.f29553e, videoCategory.getType()));
        return true;
    }

    /* renamed from: t */
    public final boolean m13863t(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.MaoMiShiPin.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(AbsBottomNavigationWithToolBarActivity.newIntent(this.f29553e, videoCategory.title, MMMainActivity.class));
        return true;
    }

    /* renamed from: u */
    public final boolean m13862u(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.NingMeng.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(NingMengLaunchActivity.Companion.m11786a(this.f29553e));
        return true;
    }

    /* renamed from: v */
    public final boolean m13861v(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.QiYou.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(QiYouLaunchActivity.Companion.m11600a(this.f29553e, videoCategory.type));
        return true;
    }

    /* renamed from: w */
    public final boolean m13860w(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.RiYe.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(RiYeLaunchActivity.Companion.m11478a(this.f29553e, videoCategory.getType()));
        return true;
    }

    /* renamed from: x */
    public final boolean m13859x(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.SG.f31561ua && videoCategory.getType() != Platform.XRK.f31561ua && videoCategory.getType() != Platform.QK.f31561ua && videoCategory.getType() != Platform.YTB.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(SGMainActivity.Companion.m11284a(this.f29553e, videoCategory.getType(), videoCategory.getTitle()));
        return true;
    }

    /* renamed from: y */
    public final boolean m13858y(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.SMT.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(SMTLaunchActivity.Companion.m11154a(this.f29553e, videoCategory.type));
        return true;
    }

    /* renamed from: z */
    public final boolean m13857z(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.SHAN_QUE.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(ShanQueMainActivity.Companion.m11241a(this.f29553e));
        return true;
    }

    /* renamed from: a */
    public final void m13882a(Platform platform, VideoCategory videoCategory) {
        Platform platform2 = Platform.Mei_Meng_Shi_Pin;
    }

    /* renamed from: a */
    public final boolean m13884a(VideoCategory videoCategory) {
        if (videoCategory.getType() != -329) {
            return false;
        }
        if (CommonUtils.m8927a(((ADVideoCategory) videoCategory).pkgName)) {
            return true;
        }
        SystemUtil.m31506a(this.f29553e, videoCategory.getUrl());
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public void mo8886b(RecyclerView.ViewHolder viewHolder, int i) {
        ((ImageViewHolder) viewHolder).m13856a(m14972f().get(i));
    }

    /* renamed from: b */
    public final boolean m13881b(VideoCategory videoCategory) {
        if (videoCategory.getType() != Platform.AVF.f31561ua && videoCategory.getType() != Platform.TJJ.f31561ua) {
            return false;
        }
        this.f29553e.startActivity(AVFLaunchActivity.Companion.m14199a(this.f29553e, videoCategory.getType()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.dashboard.NiDongDeChannelAdapter$ImageViewHolder */
    /* loaded from: classes2.dex */
    public class ImageViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f29555a;

        /* renamed from: b */
        public TextView f29556b;

        /* renamed from: c */
        public TriangleLabelView f29557c;

        public ImageViewHolder(View view) {
            super(view);
            this.f29555a = (ImageView) view.findViewById(R.id.item_img_region);
            this.f29556b = (TextView) view.findViewById(R.id.item_title_region);
            this.f29557c = (TriangleLabelView) view.findViewById(R.id.tlv_hot);
        }

        /* renamed from: a */
        public void m13856a(final VideoCategory videoCategory) {
            if (videoCategory instanceof ADVideoCategory) {
                GlideUtil.m14699b(NiDongDeChannelAdapter.this.f29554f, this.f29555a, videoCategory.getJxUrl());
            } else {
                GlideUtil.m14699b(NiDongDeChannelAdapter.this.f29554f, this.f29555a, ImgPathUtils.m8924a(videoCategory.icon));
            }
            int i = 0;
            if (videoCategory.isFree) {
                this.f29557c.setSecondaryText("免费");
                this.f29557c.setVisibility(0);
            } else {
                this.f29557c.setSecondaryText("热门");
                TriangleLabelView triangleLabelView = this.f29557c;
                if (!videoCategory.isHot()) {
                    i = 8;
                }
                triangleLabelView.setVisibility(i);
            }
            this.f29556b.setText(videoCategory.getTitle());
            this.f29556b.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.f.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NiDongDeChannelAdapter.ImageViewHolder.this.m13855a(videoCategory, view);
                }
            });
            this.f29555a.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.f.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NiDongDeChannelAdapter.ImageViewHolder.this.m13854b(videoCategory, view);
                }
            });
        }

        /* renamed from: b */
        public /* synthetic */ void m13854b(VideoCategory videoCategory, View view) {
            NiDongDeChannelAdapter.this.m13885S(videoCategory);
        }

        /* renamed from: a */
        public /* synthetic */ void m13855a(VideoCategory videoCategory, View view) {
            NiDongDeChannelAdapter.this.m13885S(videoCategory);
        }
    }
}
