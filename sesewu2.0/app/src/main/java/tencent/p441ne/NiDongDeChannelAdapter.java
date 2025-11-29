package tencent.p441ne;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.fanchen.imovie.view.TriangleLabelView;
import com.qq.ssw.v2.analytics.QclAnalytics;
import com.qq.ssw.v2.model.p006ad.NiDongDeAppAD;
import com.qq.ssw.v2.nidongde.aiqu.main.AiQuMainActivity;
import com.qq.ssw.v2.nidongde.avfan.launch.AVFLaunchActivity;
import com.qq.ssw.v2.nidongde.bale.launch.BLLaunchActivity;
import com.qq.ssw.v2.nidongde.bangbangtang.launch.BangBangTangLaunchActivity;
import com.qq.ssw.v2.nidongde.daxiaojie.main.DXJMainActivity;
import com.qq.ssw.v2.nidongde.fiftygrey.launch.FGLaunchActivity;
import com.qq.ssw.v2.nidongde.hongxing.main.HXMainActivity;
import com.qq.ssw.v2.nidongde.kuai_gou.launch.KuaiGouLaunchActivity;
import com.qq.ssw.v2.nidongde.lailiao.launch.LaiLiaoLaunchActivity;
import com.qq.ssw.v2.nidongde.lsj.launch.LSJLaunchActivity;
import com.qq.ssw.v2.nidongde.lutube.launch.LTLaunchActivity;
import com.qq.ssw.v2.nidongde.madou.launch.MDLaunchActivity;
import com.qq.ssw.v2.nidongde.manmanlu.launch.ManManLuLaunchActivity;
import com.qq.ssw.v2.nidongde.maomi.dsp.main.MaoMiDSPMainActivity;
import com.qq.ssw.v2.nidongde.maomi.main.MMMainActivity;
import com.qq.ssw.v2.nidongde.maomi.novel.MMNovelActivity;
import com.qq.ssw.v2.nidongde.miehuoguan.main.MieHuoGuanMainActivity;
import com.qq.ssw.v2.nidongde.migu.launch.MiGuLaunchActivity;
import com.qq.ssw.v2.nidongde.ningmeng.launch.NingMengLaunchActivity;
import com.qq.ssw.v2.nidongde.p009hg.launch.HGLaunchActivity;
import com.qq.ssw.v2.nidongde.p010kh.launch.KHLaunchActivity;
import com.qq.ssw.v2.nidongde.p012ks.launch.KSLaunchActivity;
import com.qq.ssw.v2.nidongde.p014mt.main.MTMainActivity;
import com.qq.ssw.v2.nidongde.p016sg.main.SGMainActivity;
import com.qq.ssw.v2.nidongde.papa51.launch.PaPaLaunchActivity;
import com.qq.ssw.v2.nidongde.qiukui.main.QiuKuiMainActivity;
import com.qq.ssw.v2.nidongde.qiyou.launch.QiYouLaunchActivity;
import com.qq.ssw.v2.nidongde.regou.launch.ReGouLaunchActivity;
import com.qq.ssw.v2.nidongde.riye.launch.RiYeLaunchActivity;
import com.qq.ssw.v2.nidongde.shanque.main.ShanQueMainActivity;
import com.qq.ssw.v2.nidongde.smt.launch.SMTLaunchActivity;
import com.qq.ssw.v2.nidongde.tianmei_fake.launch.TianMeiFakeLaunchActivity;
import com.qq.ssw.v2.nidongde.tom.launch.TomLaunchActivity;
import com.qq.ssw.v2.nidongde.wowo.main.WoWoMainActivity;
import com.qq.ssw.v2.nidongde.wqsq.launch.WQSQLaunchActivity;
import com.qq.ssw.v2.nidongde.xiangjiao.main.XJMainActivity;
import com.qq.ssw.v2.nidongde.xiangyao.launch.XiangYaoLaunchActivity;
import com.qq.ssw.v2.nidongde.xiaohuangshu.launch.XiaoHuangShuLaunchActivity;
import com.qq.ssw.v2.nidongde.xiaozhu.main.XiaoZhuMainActivity;
import com.qq.ssw.v2.nidongde.xiongmao.launch.XiongMaoLaunchActivity;
import com.qq.ssw.v2.nidongde.yabo.YaBoActivity;
import com.qq.ssw.v2.nidongde.yaojing.dsp.YJDSPActivity;
import com.qq.ssw.v2.nidongde.yaojing.main.YJMainActivity;
import com.qq.ssw.v2.nidongde.yingtao.launch.YTLaunchActivity;
import com.qq.ssw.v2.nidongde.youshou.launch.YouShouLaunchActivity;
import com.qq.ssw.v2.nidongde.zyd.launch.ZYDLaunchActivity;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import com.umeng.commonsdk.UMLHelper;
import tencent.p077bq.CommonUtils;
import tencent.p127dc.C1566y0;
import tencent.p191fc.AbstractActivityC1950f;
import tencent.p345kb.BaseAdapter;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p523q3.NiDongDeApp;
import tencent.p542qm.EnumC4689a;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p676v1.C5708a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p730wo.YaBoYuLeConfig;
import tencent.p762xp.AccountRepo;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ne.o */
/* loaded from: classes.dex */
public class NiDongDeChannelAdapter extends BaseAdapter<NiDongDeApp> {

    /* renamed from: b */
    public Activity f14817b;

    /* renamed from: c */
    public Fragment f14818c;

    /* renamed from: d */
    public AbstractC3453a f14819d;

    /* compiled from: NiDongDeChannelAdapter.java */
    /* renamed from: tencent.ne.o$a */
    /* loaded from: classes.dex */
    public interface AbstractC3453a {
        /* renamed from: m */
        void mo6775m();

        /* renamed from: o */
        void mo6774o(NiDongDeApp aVar);

        /* renamed from: t */
        void mo6773t();
    }

    /* compiled from: NiDongDeChannelAdapter.java */
    /* renamed from: tencent.ne.o$b */
    /* loaded from: classes.dex */
    public class C3454b extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public ImageView f14820a;

        /* renamed from: b */
        public TextView f14821b;

        /* renamed from: c */
        public TriangleLabelView f14822c;

        public C3454b(View view) {
            super(view);
            this.f14820a = (ImageView) view.findViewById(R.id.item_img_region);
            this.f14821b = (TextView) view.findViewById(R.id.item_title_region);
            this.f14822c = (TriangleLabelView) view.findViewById(R.id.tlv_hot);
        }
    }

    public NiDongDeChannelAdapter(Activity activity, Fragment mVar, AbstractC3453a aVar) {
        this.f14819d = null;
        this.f14817b = activity;
        this.f14818c = mVar;
        this.f14819d = aVar;
    }

    /* renamed from: b */
    public void m6781b(NiDongDeApp aVar) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        String str;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        String str2;
        String str3;
        String str4;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        boolean z30;
        boolean z31;
        String str5;
        boolean z32;
        boolean z33;
        boolean z34;
        boolean z35;
        boolean z36;
        boolean z37;
        boolean z38;
        boolean z39;
        boolean z40;
        boolean z41;
        boolean z42;
        boolean z43;
        boolean z44;
        boolean z45;
        boolean z46;
        boolean z47;
        boolean z48;
        Bundle bundle = new Bundle();
        bundle.putString(QclAnalytics.Params.QCL_USER_ID, UMLHelper.getDevId());
        bundle.putBoolean(QclAnalytics.Params.QCL_IS_VIP, AccountRepo.m1210d().m1205i());
        bundle.putString(QclAnalytics.Params.QCL_CHANNEL_NAME, aVar.title);
        if (aVar instanceof NiDongDeAppAD) {
            i = 1;
        } else {
            i = aVar.isFree ? 2 : 0;
        }
        bundle.putInt(QclAnalytics.Params.QCL_CLICK_ITEM_TYPE, i);
        AbstractApplicationC3661k.f15442a.m11633a(QclAnalytics.Event.QCL_ON_CLICK_NI_DONG_DE, bundle);
        if (aVar.type == -329) {
            if (!CommonUtils.m9645a(((NiDongDeAppAD) aVar).pkgName)) {
                C5708a.m2935B0(this.f14817b, aVar.url);
            }
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (aVar.type == 60000) {
                C5708a.m2935B0(this.f14817b, aVar.url);
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (!(aVar.playRight == 0)) {
                    AbstractC3453a aVar2 = this.f14819d;
                    if (aVar2 != null) {
                        aVar2.mo6775m();
                        return;
                    }
                    return;
                }
                int i2 = aVar.type;
                if (i2 > 10000 && i2 < 50000) {
                    AbstractC3453a aVar3 = this.f14819d;
                    if (aVar3 != null) {
                        aVar3.mo6774o(aVar);
                    }
                } else if (i2 == 60001) {
                    AbstractC3453a aVar4 = this.f14819d;
                    if (aVar4 != null) {
                        aVar4.mo6773t();
                    }
                } else {
                    if (i2 == EnumC4689a.HG_OFFICIAL.type) {
                        Activity activity = this.f14817b;
                        this.f14817b.startActivity(outline.m3594w0(activity, UContent.f3484Q, activity, HGLaunchActivity.class));
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        if (aVar.type == EnumC4689a.MaoMiShiPin.type) {
                            this.f14817b.startActivity(AbstractActivityC1950f.m8584G(this.f14817b, aVar.title, MMMainActivity.class));
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (!z4) {
                            if (aVar.type == EnumC4689a.XiangJiaoV2.type) {
                                this.f14817b.startActivity(AbstractActivityC1950f.m8584G(this.f14817b, aVar.title, XJMainActivity.class));
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (!z5) {
                                if (aVar.type == EnumC4689a.MaoMiNovel.type) {
                                    Activity activity2 = this.f14817b;
                                    String str6 = aVar.title;
                                    C5964j.m2153e(activity2, "activity");
                                    C5964j.m2153e(str6, "title");
                                    Intent intent = new Intent(activity2, MMNovelActivity.class);
                                    intent.putExtra("key_activity_param_1", str6);
                                    this.f14817b.startActivity(intent);
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (!z6) {
                                    int i3 = aVar.type;
                                    if (i3 == EnumC4689a.LuTubeAv.type || i3 == EnumC4689a.LuTubeGuoNei.type || i3 == EnumC4689a.NaNaAv.type || i3 == EnumC4689a.NaNaGuoNei.type || i3 == EnumC4689a.FuLaoYouMa_AV.type || i3 == EnumC4689a.FuLaoWuMa_GuoNei.type) {
                                        Activity activity3 = this.f14817b;
                                        String str7 = aVar.icon;
                                        C5964j.m2153e(activity3, "activity");
                                        C5964j.m2153e(str7, "iconUrl");
                                        Intent intent2 = new Intent(activity3, LTLaunchActivity.class);
                                        intent2.putExtra("key_activity_param_icon_url", str7);
                                        intent2.putExtra("key_activity_param_platform", i3);
                                        this.f14817b.startActivity(intent2);
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z7) {
                                        int i4 = aVar.type;
                                        if (i4 == EnumC4689a.Huang_Gua_Shi_Pin.type || i4 == EnumC4689a.Nv_Nv_Shi_Pin.type) {
                                            YaBoYuLeConfig.f23888b.clear();
                                            YaBoYuLeConfig.f23888b.put("Origin", C1566y0.f7791b);
                                            YaBoYuLeConfig.f23888b.put("Referer", C1566y0.f7794e);
                                            YaBoYuLeConfig.f23888b.put("Version", C1566y0.f7795f);
                                            YaBoYuLeConfig.f23888b.put("BundleID", C1566y0.f7792c);
                                            YaBoYuLeConfig.f23888b.put("User-Agent", C1566y0.f7793d);
                                            Activity activity4 = this.f14817b;
                                            str = "key_activity_param_platform";
                                            this.f14817b.startActivity(outline.m3592x0(activity4, UContent.f3484Q, activity4, YaBoActivity.class, "key_activity_param_platform", aVar.type));
                                            z8 = true;
                                        } else {
                                            str = "key_activity_param_platform";
                                            z8 = false;
                                        }
                                        if (!z8) {
                                            if (aVar.type == EnumC4689a.AI_QU_SHI_PIN.type) {
                                                this.f14817b.startActivity(AbstractActivityC1950f.m8584G(this.f14817b, aVar.title, AiQuMainActivity.class));
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            if (!z9) {
                                                if (aVar.type == EnumC4689a.XIAO_ZHU_SHI_PIN.type) {
                                                    this.f14817b.startActivity(AbstractActivityC1950f.m8584G(this.f14817b, aVar.title, XiaoZhuMainActivity.class));
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                if (!z10) {
                                                    if (aVar.type == EnumC4689a.Bala.type) {
                                                        Activity activity5 = this.f14817b;
                                                        this.f14817b.startActivity(outline.m3594w0(activity5, "activity", activity5, BLLaunchActivity.class));
                                                        z11 = true;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    if (!z11) {
                                                        if (aVar.type == EnumC4689a.WO_WO_SHE_QU.type) {
                                                            this.f14817b.startActivity(AbstractActivityC1950f.m8584G(this.f14817b, aVar.title, WoWoMainActivity.class));
                                                            z12 = true;
                                                        } else {
                                                            z12 = false;
                                                        }
                                                        if (!z12) {
                                                            if (aVar.type == EnumC4689a.Hong_Xing_Shi_Pin.type) {
                                                                this.f14817b.startActivity(AbstractActivityC1950f.m8584G(this.f14817b, aVar.title, HXMainActivity.class));
                                                                z13 = true;
                                                            } else {
                                                                z13 = false;
                                                            }
                                                            if (!z13) {
                                                                int i5 = aVar.type;
                                                                if (i5 == EnumC4689a.CM.type) {
                                                                    Activity activity6 = this.f14817b;
                                                                    this.f14817b.startActivity(outline.m3592x0(activity6, "activity", activity6, QiuKuiMainActivity.class, str, i5));
                                                                    z14 = true;
                                                                } else {
                                                                    z14 = false;
                                                                }
                                                                if (!z14) {
                                                                    if (aVar.type == EnumC4689a.KH.type) {
                                                                        Activity activity7 = this.f14817b;
                                                                        this.f14817b.startActivity(outline.m3594w0(activity7, UContent.f3484Q, activity7, KHLaunchActivity.class));
                                                                        z15 = true;
                                                                    } else {
                                                                        z15 = false;
                                                                    }
                                                                    if (!z15) {
                                                                        if (aVar.type == EnumC4689a.FiftyGrey.type) {
                                                                            Activity activity8 = this.f14817b;
                                                                            this.f14817b.startActivity(outline.m3594w0(activity8, UContent.f3484Q, activity8, FGLaunchActivity.class));
                                                                            z16 = true;
                                                                        } else {
                                                                            z16 = false;
                                                                        }
                                                                        if (!z16) {
                                                                            int i6 = aVar.type;
                                                                            if (i6 == EnumC4689a.SG.type || i6 == EnumC4689a.XRK.type || i6 == EnumC4689a.QK.type || i6 == EnumC4689a.YTB.type) {
                                                                                Activity activity9 = this.f14817b;
                                                                                String str8 = aVar.title;
                                                                                str4 = "key_activity_param_3";
                                                                                str3 = "activity";
                                                                                str2 = "key_activity_param_1";
                                                                                Intent c = outline.m3635c(activity9, UContent.f3484Q, str8, "title", activity9, SGMainActivity.class, "key_activity_param_1", i6);
                                                                                c.putExtra(str4, str8);
                                                                                this.f14817b.startActivity(c);
                                                                                z17 = true;
                                                                            } else {
                                                                                str4 = "key_activity_param_3";
                                                                                str3 = "activity";
                                                                                str2 = "key_activity_param_1";
                                                                                z17 = false;
                                                                            }
                                                                            if (!z17) {
                                                                                int i7 = aVar.type;
                                                                                if (i7 == EnumC4689a.MT_AV.type) {
                                                                                    Activity activity10 = this.f14817b;
                                                                                    this.f14817b.startActivity(outline.m3592x0(activity10, str3, activity10, MTMainActivity.class, str, i7));
                                                                                    z18 = true;
                                                                                } else {
                                                                                    z18 = false;
                                                                                }
                                                                                if (!z18) {
                                                                                    int i8 = aVar.type;
                                                                                    if (i8 == EnumC4689a.ZYD.type) {
                                                                                        Activity activity11 = this.f14817b;
                                                                                        this.f14817b.startActivity(outline.m3592x0(activity11, str3, activity11, ZYDLaunchActivity.class, str, i8));
                                                                                        z19 = true;
                                                                                    } else {
                                                                                        z19 = false;
                                                                                    }
                                                                                    if (!z19) {
                                                                                        int i9 = aVar.type;
                                                                                        if (i9 == EnumC4689a.TOM.type) {
                                                                                            Activity activity12 = this.f14817b;
                                                                                            this.f14817b.startActivity(outline.m3592x0(activity12, str3, activity12, TomLaunchActivity.class, str, i9));
                                                                                            z20 = true;
                                                                                        } else {
                                                                                            z20 = false;
                                                                                        }
                                                                                        if (!z20) {
                                                                                            int i10 = aVar.type;
                                                                                            if (i10 == EnumC4689a.YaoJing.type) {
                                                                                                Activity activity13 = this.f14817b;
                                                                                                String str9 = aVar.title;
                                                                                                Intent c2 = outline.m3635c(activity13, UContent.f3484Q, str9, "title", activity13, YJMainActivity.class, str2, i10);
                                                                                                c2.putExtra(str4, str9);
                                                                                                this.f14817b.startActivity(c2);
                                                                                                z21 = true;
                                                                                            } else {
                                                                                                z21 = false;
                                                                                            }
                                                                                            if (!z21) {
                                                                                                int i11 = aVar.type;
                                                                                                if (i11 == EnumC4689a.YaoJing_DSP.type) {
                                                                                                    Activity activity14 = this.f14817b;
                                                                                                    Intent c3 = outline.m3635c(activity14, str3, "", "requestParams", activity14, YJDSPActivity.class, str2, i11);
                                                                                                    c3.putExtra("key_activity_param_2", -1);
                                                                                                    c3.putExtra(str4, "");
                                                                                                    c3.putExtra("key_activity_param_4", -1);
                                                                                                    c3.putExtra("key_activity_param_5", -1);
                                                                                                    this.f14817b.startActivity(c3);
                                                                                                    z22 = true;
                                                                                                } else {
                                                                                                    z22 = false;
                                                                                                }
                                                                                                if (!z22) {
                                                                                                    int i12 = aVar.type;
                                                                                                    if (i12 == EnumC4689a.LSJ.type || i12 == EnumC4689a.CL.type) {
                                                                                                        Activity activity15 = this.f14817b;
                                                                                                        this.f14817b.startActivity(outline.m3592x0(activity15, str3, activity15, LSJLaunchActivity.class, str, i12));
                                                                                                        z23 = true;
                                                                                                    } else {
                                                                                                        z23 = false;
                                                                                                    }
                                                                                                    if (!z23) {
                                                                                                        if (aVar.type == EnumC4689a.MD.type) {
                                                                                                            Activity activity16 = this.f14817b;
                                                                                                            this.f14817b.startActivity(outline.m3594w0(activity16, UContent.f3484Q, activity16, MDLaunchActivity.class));
                                                                                                            z24 = true;
                                                                                                        } else {
                                                                                                            z24 = false;
                                                                                                        }
                                                                                                        if (!z24) {
                                                                                                            int i13 = aVar.type;
                                                                                                            if (i13 == EnumC4689a.KS.type || i13 == EnumC4689a.HTT.type || i13 == EnumC4689a.KS_DSP.type) {
                                                                                                                Activity activity17 = this.f14817b;
                                                                                                                this.f14817b.startActivity(outline.m3592x0(activity17, UContent.f3484Q, activity17, KSLaunchActivity.class, str2, i13));
                                                                                                                z25 = true;
                                                                                                            } else {
                                                                                                                z25 = false;
                                                                                                            }
                                                                                                            if (!z25) {
                                                                                                                int i14 = aVar.type;
                                                                                                                if (i14 == EnumC4689a.YT.type) {
                                                                                                                    Activity activity18 = this.f14817b;
                                                                                                                    this.f14817b.startActivity(outline.m3592x0(activity18, str3, activity18, YTLaunchActivity.class, str, i14));
                                                                                                                    z26 = true;
                                                                                                                } else {
                                                                                                                    z26 = false;
                                                                                                                }
                                                                                                                if (!z26) {
                                                                                                                    int i15 = aVar.type;
                                                                                                                    if (i15 == EnumC4689a.SMT.type) {
                                                                                                                        Activity activity19 = this.f14817b;
                                                                                                                        this.f14817b.startActivity(outline.m3592x0(activity19, UContent.f3484Q, activity19, SMTLaunchActivity.class, str2, i15));
                                                                                                                        z27 = true;
                                                                                                                    } else {
                                                                                                                        z27 = false;
                                                                                                                    }
                                                                                                                    if (!z27) {
                                                                                                                        int i16 = aVar.type;
                                                                                                                        if (i16 == EnumC4689a.WQSQ.type) {
                                                                                                                            Activity activity20 = this.f14817b;
                                                                                                                            this.f14817b.startActivity(outline.m3592x0(activity20, str3, activity20, WQSQLaunchActivity.class, str, i16));
                                                                                                                            z28 = true;
                                                                                                                        } else {
                                                                                                                            z28 = false;
                                                                                                                        }
                                                                                                                        if (!z28) {
                                                                                                                            int i17 = aVar.type;
                                                                                                                            if (i17 == EnumC4689a.DXJ_AV.type || i17 == EnumC4689a.DXJ_JX.type) {
                                                                                                                                Activity activity21 = this.f14817b;
                                                                                                                                String str10 = aVar.title;
                                                                                                                                Intent c4 = outline.m3635c(activity21, UContent.f3484Q, str10, "title", activity21, DXJMainActivity.class, str2, i17);
                                                                                                                                c4.putExtra(str4, str10);
                                                                                                                                this.f14817b.startActivity(c4);
                                                                                                                                z29 = true;
                                                                                                                            } else {
                                                                                                                                z29 = false;
                                                                                                                            }
                                                                                                                            if (!z29) {
                                                                                                                                if (aVar.type == EnumC4689a.NingMeng.type) {
                                                                                                                                    Activity activity22 = this.f14817b;
                                                                                                                                    this.f14817b.startActivity(outline.m3594w0(activity22, UContent.f3484Q, activity22, NingMengLaunchActivity.class));
                                                                                                                                    z30 = true;
                                                                                                                                } else {
                                                                                                                                    z30 = false;
                                                                                                                                }
                                                                                                                                if (!z30) {
                                                                                                                                    int i18 = aVar.type;
                                                                                                                                    if (i18 == EnumC4689a.AVF.type || i18 == EnumC4689a.TJJ.type) {
                                                                                                                                        Activity activity23 = this.f14817b;
                                                                                                                                        this.f14817b.startActivity(outline.m3592x0(activity23, str3, activity23, AVFLaunchActivity.class, str, i18));
                                                                                                                                        z31 = true;
                                                                                                                                    } else {
                                                                                                                                        z31 = false;
                                                                                                                                    }
                                                                                                                                    if (!z31) {
                                                                                                                                        if (aVar.type == EnumC4689a.SHAN_QUE.type) {
                                                                                                                                            Activity activity24 = this.f14817b;
                                                                                                                                            str5 = str3;
                                                                                                                                            this.f14817b.startActivity(outline.m3594w0(activity24, str5, activity24, ShanQueMainActivity.class));
                                                                                                                                            z32 = true;
                                                                                                                                        } else {
                                                                                                                                            str5 = str3;
                                                                                                                                            z32 = false;
                                                                                                                                        }
                                                                                                                                        if (!z32) {
                                                                                                                                            int i19 = aVar.type;
                                                                                                                                            if (i19 == EnumC4689a.QiYou.type) {
                                                                                                                                                Activity activity25 = this.f14817b;
                                                                                                                                                this.f14817b.startActivity(outline.m3592x0(activity25, UContent.f3484Q, activity25, QiYouLaunchActivity.class, str2, i19));
                                                                                                                                                z33 = true;
                                                                                                                                            } else {
                                                                                                                                                z33 = false;
                                                                                                                                            }
                                                                                                                                            if (!z33) {
                                                                                                                                                int i20 = aVar.type;
                                                                                                                                                if (i20 == EnumC4689a.YouShou.type) {
                                                                                                                                                    Activity activity26 = this.f14817b;
                                                                                                                                                    this.f14817b.startActivity(outline.m3592x0(activity26, str5, activity26, YouShouLaunchActivity.class, str, i20));
                                                                                                                                                    z34 = true;
                                                                                                                                                } else {
                                                                                                                                                    z34 = false;
                                                                                                                                                }
                                                                                                                                                if (!z34) {
                                                                                                                                                    int i21 = aVar.type;
                                                                                                                                                    if (i21 == EnumC4689a.RiYe.type) {
                                                                                                                                                        Activity activity27 = this.f14817b;
                                                                                                                                                        this.f14817b.startActivity(outline.m3592x0(activity27, str5, activity27, RiYeLaunchActivity.class, str, i21));
                                                                                                                                                        z35 = true;
                                                                                                                                                    } else {
                                                                                                                                                        z35 = false;
                                                                                                                                                    }
                                                                                                                                                    if (!z35) {
                                                                                                                                                        int i22 = aVar.type;
                                                                                                                                                        if (i22 == EnumC4689a.XiongMaoDSP.type || i22 == EnumC4689a.XiongMao.type) {
                                                                                                                                                            Activity activity28 = this.f14817b;
                                                                                                                                                            this.f14817b.startActivity(outline.m3592x0(activity28, UContent.f3484Q, activity28, XiongMaoLaunchActivity.class, str2, i22));
                                                                                                                                                            z36 = true;
                                                                                                                                                        } else {
                                                                                                                                                            z36 = false;
                                                                                                                                                        }
                                                                                                                                                        if (!z36) {
                                                                                                                                                            int i23 = aVar.type;
                                                                                                                                                            if (i23 == EnumC4689a.TianMeiFake.type || i23 == EnumC4689a.TianMeiFakeShortVideo.type) {
                                                                                                                                                                Activity activity29 = this.f14817b;
                                                                                                                                                                this.f14817b.startActivity(outline.m3592x0(activity29, str5, activity29, TianMeiFakeLaunchActivity.class, str, i23));
                                                                                                                                                                z37 = true;
                                                                                                                                                            } else {
                                                                                                                                                                z37 = false;
                                                                                                                                                            }
                                                                                                                                                            if (!z37) {
                                                                                                                                                                int i24 = aVar.type;
                                                                                                                                                                if (i24 == EnumC4689a.LAI_LIAO.type) {
                                                                                                                                                                    Activity activity30 = this.f14817b;
                                                                                                                                                                    this.f14817b.startActivity(outline.m3592x0(activity30, UContent.f3484Q, activity30, LaiLiaoLaunchActivity.class, str2, i24));
                                                                                                                                                                    z38 = true;
                                                                                                                                                                } else {
                                                                                                                                                                    z38 = false;
                                                                                                                                                                }
                                                                                                                                                                if (!z38) {
                                                                                                                                                                    int i25 = aVar.type;
                                                                                                                                                                    if (i25 == EnumC4689a.XiangYao.type) {
                                                                                                                                                                        Activity activity31 = this.f14817b;
                                                                                                                                                                        this.f14817b.startActivity(outline.m3592x0(activity31, str5, activity31, XiangYaoLaunchActivity.class, str, i25));
                                                                                                                                                                        z39 = true;
                                                                                                                                                                    } else {
                                                                                                                                                                        z39 = false;
                                                                                                                                                                    }
                                                                                                                                                                    if (!z39) {
                                                                                                                                                                        int i26 = aVar.type;
                                                                                                                                                                        if (i26 == EnumC4689a.ManManLu.type || i26 == EnumC4689a.ManManLu_Novel.type) {
                                                                                                                                                                            Activity activity32 = this.f14817b;
                                                                                                                                                                            this.f14817b.startActivity(outline.m3592x0(activity32, str5, activity32, ManManLuLaunchActivity.class, str, i26));
                                                                                                                                                                            z40 = true;
                                                                                                                                                                        } else {
                                                                                                                                                                            z40 = false;
                                                                                                                                                                        }
                                                                                                                                                                        if (!z40) {
                                                                                                                                                                            int i27 = aVar.type;
                                                                                                                                                                            if (i27 == EnumC4689a.XiaoHuangShu.type) {
                                                                                                                                                                                Activity activity33 = this.f14817b;
                                                                                                                                                                                this.f14817b.startActivity(outline.m3592x0(activity33, str5, activity33, XiaoHuangShuLaunchActivity.class, str, i27));
                                                                                                                                                                                z41 = true;
                                                                                                                                                                            } else {
                                                                                                                                                                                z41 = false;
                                                                                                                                                                            }
                                                                                                                                                                            if (!z41) {
                                                                                                                                                                                int i28 = aVar.type;
                                                                                                                                                                                if (i28 == EnumC4689a.ReGouDSP.type || i28 == EnumC4689a.ReGouGuoNei.type) {
                                                                                                                                                                                    Activity activity34 = this.f14817b;
                                                                                                                                                                                    this.f14817b.startActivity(outline.m3592x0(activity34, str5, activity34, ReGouLaunchActivity.class, str, i28));
                                                                                                                                                                                    z42 = true;
                                                                                                                                                                                } else {
                                                                                                                                                                                    z42 = false;
                                                                                                                                                                                }
                                                                                                                                                                                if (!z42) {
                                                                                                                                                                                    if (aVar.type == EnumC4689a.BangBangTang.type) {
                                                                                                                                                                                        Activity activity35 = this.f14817b;
                                                                                                                                                                                        this.f14817b.startActivity(outline.m3594w0(activity35, UContent.f3484Q, activity35, BangBangTangLaunchActivity.class));
                                                                                                                                                                                        z43 = true;
                                                                                                                                                                                    } else {
                                                                                                                                                                                        z43 = false;
                                                                                                                                                                                    }
                                                                                                                                                                                    if (!z43) {
                                                                                                                                                                                        int i29 = aVar.type;
                                                                                                                                                                                        if (i29 == EnumC4689a.KuaiGou.type || i29 == EnumC4689a.KuaiGOu_DSP91.type || i29 == EnumC4689a.KuaiGou_ZhiBo.type) {
                                                                                                                                                                                            Activity activity36 = this.f14817b;
                                                                                                                                                                                            this.f14817b.startActivity(outline.m3592x0(activity36, str5, activity36, KuaiGouLaunchActivity.class, str, i29));
                                                                                                                                                                                            z44 = true;
                                                                                                                                                                                        } else {
                                                                                                                                                                                            z44 = false;
                                                                                                                                                                                        }
                                                                                                                                                                                        if (!z44) {
                                                                                                                                                                                            int i30 = aVar.type;
                                                                                                                                                                                            if (i30 == EnumC4689a.MiGu.type) {
                                                                                                                                                                                                Activity activity37 = this.f14817b;
                                                                                                                                                                                                this.f14817b.startActivity(outline.m3592x0(activity37, str5, activity37, MiGuLaunchActivity.class, str, i30));
                                                                                                                                                                                                z45 = true;
                                                                                                                                                                                            } else {
                                                                                                                                                                                                z45 = false;
                                                                                                                                                                                            }
                                                                                                                                                                                            if (!z45) {
                                                                                                                                                                                                int i31 = aVar.type;
                                                                                                                                                                                                if (i31 == EnumC4689a.PaPa51.type || i31 == EnumC4689a.PaPa51_DSP.type) {
                                                                                                                                                                                                    Activity activity38 = this.f14817b;
                                                                                                                                                                                                    this.f14817b.startActivity(outline.m3592x0(activity38, str5, activity38, PaPaLaunchActivity.class, str2, i31));
                                                                                                                                                                                                    z46 = true;
                                                                                                                                                                                                } else {
                                                                                                                                                                                                    z46 = false;
                                                                                                                                                                                                }
                                                                                                                                                                                                if (!z46) {
                                                                                                                                                                                                    int i32 = aVar.type;
                                                                                                                                                                                                    if (i32 == EnumC4689a.MaoMiDSP.type) {
                                                                                                                                                                                                        Activity activity39 = this.f14817b;
                                                                                                                                                                                                        this.f14817b.startActivity(outline.m3592x0(activity39, str5, activity39, MaoMiDSPMainActivity.class, str2, i32));
                                                                                                                                                                                                        z47 = true;
                                                                                                                                                                                                    } else {
                                                                                                                                                                                                        z47 = false;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    if (!z47) {
                                                                                                                                                                                                        int i33 = aVar.type;
                                                                                                                                                                                                        if (i33 == EnumC4689a.MieHuoGuan.type) {
                                                                                                                                                                                                            Activity activity40 = this.f14817b;
                                                                                                                                                                                                            String str11 = aVar.title;
                                                                                                                                                                                                            Intent c5 = outline.m3635c(activity40, UContent.f3484Q, str11, "title", activity40, MieHuoGuanMainActivity.class, str2, i33);
                                                                                                                                                                                                            c5.putExtra(str4, str11);
                                                                                                                                                                                                            this.f14817b.startActivity(c5);
                                                                                                                                                                                                            z48 = true;
                                                                                                                                                                                                        } else {
                                                                                                                                                                                                            z48 = false;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        if (!z48) {
                                                                                                                                                                                                            AnimatorSetCompat.m2317s0("请更新app后使用");
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(RecyclerView.AbstractC0155d0 d0Var, int i) {
        final C3454b bVar = (C3454b) d0Var;
        final NiDongDeApp aVar = (NiDongDeApp) this.f12776a.get(i);
        GlideUtil.m2232c(NiDongDeChannelAdapter.this.f14818c, bVar.f14820a, XJUtil.m3476b(aVar.icon));
        int i2 = 0;
        if (aVar.isFree) {
            bVar.f14822c.setSecondaryText("免费");
            bVar.f14822c.setVisibility(0);
        } else {
            bVar.f14822c.setSecondaryText("热门");
            TriangleLabelView triangleLabelView = bVar.f14822c;
            if (!aVar.isHot) {
                i2 = 8;
            }
            triangleLabelView.setVisibility(i2);
        }
        bVar.f14821b.setText(aVar.title);
        bVar.f14821b.setOnClickListener(new View.OnClickListener() { // from class: tencent.ne.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NiDongDeChannelAdapter.C3454b bVar2 = NiDongDeChannelAdapter.C3454b.this;
                NiDongDeChannelAdapter.this.m6781b(aVar);
            }
        });
        bVar.f14820a.setOnClickListener(new View.OnClickListener() { // from class: tencent.ne.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NiDongDeChannelAdapter.C3454b bVar2 = NiDongDeChannelAdapter.C3454b.this;
                NiDongDeChannelAdapter.this.m6781b(aVar);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public RecyclerView.AbstractC0155d0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C3454b(LayoutInflater.from(this.f14817b).inflate(R.layout.item_home_category, viewGroup, false));
    }
}
