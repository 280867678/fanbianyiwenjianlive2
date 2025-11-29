package com.cxw.hv_launch;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_launch.bean.AppsEntity;
import com.cxw.hv_launch.bean.InfoEntity;
import com.cxw.hv_launch.databinding.ActivityLaunchBinding;
import com.cxw.hv_launch.net.LaunchViewModel;
import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.util.AbstractC1471hp;
import com.google.android.exoplayer2.util.AbstractC1577kp;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.C1221aq;
import com.google.android.exoplayer2.util.C1233b1;
import com.google.android.exoplayer2.util.C1295cq;
import com.google.android.exoplayer2.util.C1378f;
import com.google.android.exoplayer2.util.C1437gp;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1482i;
import com.google.android.exoplayer2.util.C1546jt;
import com.google.android.exoplayer2.util.C1659n;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1810r6;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2090yw;
import com.google.android.exoplayer2.util.DialogC1196a;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.oo00;
import com.hanbing.wltc.han;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/* loaded from: classes4.dex */
public final class ModuleActivity extends BaseActivity<LaunchViewModel, ActivityLaunchBinding> {
    public DialogC1196a OooO0oO;
    public DialogC1196a OooO0oo;
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooO0o.OooO0Oo);
    public final ArrayList<AppsEntity> OooOO0 = C1546jt.OooO0Oo(new AppsEntity("撸先生", R$mipmap.lusir_ic_app, "/luSir/MainActivity", null, 8, null), new AppsEntity("91视频", R$mipmap.ic_m91_app, "/M91/MainActivity", null, 8, null), new AppsEntity("糟老头", R$mipmap.zlt_ic_app, "/Zlt/MainActivity", null, 8, null), new AppsEntity("香蕉视频", R$mipmap.xj_ic_app, "/Xj/MainActivity", null, 8, null), new AppsEntity("FuLao2", R$mipmap.ic_app_fl2, "/Fl2/MainActivity", null, 8, null), new AppsEntity("梅花视频", R$mipmap.mh_ic_app, "/MhSp/MainActivity", null, 8, null), new AppsEntity("快活视频", R$mipmap.ic_app_khsp, "/KhSp/MainActivity", null, 8, null), new AppsEntity("知音视频", R$mipmap.ic_zy_app, "/ZY/MainActivity", null, 8, null), new AppsEntity("陌陌视频", R$mipmap.mmsp_app, "/MmSp/MainActivity", null, 8, null), new AppsEntity("蜜桃视频", R$mipmap.mt_ic_app, "/MT/MainActivity", null, 8, null), new AppsEntity("老司机", R$mipmap.lsj_ic_app, "/Lsj/MainActivity", null, 8, null), new AppsEntity("水果派", R$mipmap.sgp_ic_app, "/Sgp/MainActivity", null, 8, null), new AppsEntity("91Porn", R$mipmap.m91porn_ic_app, "/M91Porn/MainActivity", null, 8, null), new AppsEntity("大小姐", R$mipmap.ic_app_dxj, "/Dxj/MainActivity", null, 8, null), new AppsEntity("爱趣", R$mipmap.ic_app_aq, "/Aq/MainActivity", null, 8, null), new AppsEntity("51风流", R$mipmap.m51fl_ic_app, "/M51Fl/MainActivity", "1"), new AppsEntity("一品楼", R$mipmap.ic_ypl_app, "/M51Fl/MainActivity", ExifInterface.GPS_MEASUREMENT_3D), new AppsEntity("寻欢阁", R$mipmap.xhg_ic_app, "/M51Fl/MainActivity", "4"), new AppsEntity("楼凤宫", R$mipmap.ic_app_x18, "/M51Fl/MainActivity", "6"), new AppsEntity("杏十八", R$mipmap.ic_app_x18, "/M51Fl/MainActivity", "7"), new AppsEntity("花间堂", R$mipmap.ic_hjt_app, "/Hjt/MainActivity", null, 8, null), new AppsEntity("快猫", R$mipmap.km_ic_app, "/KM/MainActivity", null, 8, null), new AppsEntity("迷妹漫画", R$mipmap.mmmh_ic_app, "/MiMei/MainActivity", null, 8, null), new AppsEntity("嘿嘿连载", R$mipmap.hhlz_icon, "/HhLz/MainActivity", null, 8, null), new AppsEntity("银杏FM", R$mipmap.yxfm_ic_app, "/yxFm/MainActivity", null, 8, null), new AppsEntity("丝瓜视频", R$mipmap.sgsp_ic_app, "/Sg/MainActivity", null, 8, null), new AppsEntity("芭乐视频", R$mipmap.ic_app_bl, "/Bl/MainActivity", null, 8, null), new AppsEntity("向日葵", R$mipmap.xrk_ic_app, "/Xrk/MainActivity", null, 8, null), new AppsEntity("草莓视频", R$mipmap.ic_app_cm, "/Cm/MainActivity", null, 8, null), new AppsEntity("小猪视频", R$mipmap.xzsp_ic_app, "/Xz/MainActivity", null, 8, null), new AppsEntity("直播盒子", R$mipmap.ic_app, "/LiveBox/MainActivity", null, 8, null), new AppsEntity("在线小姐姐", R$mipmap.ic_app, "/OnlineGirl/MainActivity", null, 8, null), new AppsEntity("", R$mipmap.tg_app_icon, "", null, 8, null));

    /* loaded from: classes4.dex */
    public static final class OooO implements View.OnClickListener {
        public final /* synthetic */ InfoEntity OooO0o0;

        public OooO(InfoEntity infoEntity) {
            this.OooO0o0 = infoEntity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C1482i.OooO00o(ModuleActivity.this, this.OooO0o0.getUpdate().getUrl());
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO00o implements AbstractC1471hp {
        public static final OooO00o OooO00o = new OooO00o();

        @Override // com.google.android.exoplayer2.util.AbstractC1471hp
        public final void OooO00o(C1221aq aqVar, List<String> list) {
            C1907tw.OooO0o0(aqVar, "scope");
            C1907tw.OooO0o0(list, "deniedList");
            aqVar.OooO00o(list, "由于某些模块视频解密出是字符串,需要生成m3u8文件,写入本地,然后播放本地m3u8文件,当页面关闭试删除本地m3u8不会占用手机内存~", "同意", "拒绝");
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements AbstractC1577kp {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1577kp
        public final void OooO00o(boolean z, List<String> list, List<String> list2) {
            C1907tw.OooO0o0(list, "<anonymous parameter 1>");
            C1907tw.OooO0o0(list2, "<anonymous parameter 2>");
            if (z) {
                ModuleActivity.this.OooOOOO().OoooOoo(ModuleActivity.this.OooOO0);
                if (C1450h1.OooO0Oo(C1450h1.OooO0O0, "OAID", null, 2, null).length() == 0) {
                    C1450h1 h1Var = C1450h1.OooO0O0;
                    long currentTimeMillis = System.currentTimeMillis();
                    UUID randomUUID = UUID.randomUUID();
                    C1907tw.OooO0Oo(randomUUID, "UUID.randomUUID()");
                    h1Var.OooO0o0("OAID", C1233b1.OooO0OO(String.valueOf(currentTimeMillis + randomUUID.getLeastSignificantBits())));
                }
                ModuleActivity moduleActivity = ModuleActivity.this;
                Parcelable parcelableExtra = moduleActivity.getIntent().getParcelableExtra("Update");
                C1907tw.OooO0Oo(parcelableExtra, "intent.getParcelableExtra(\"Update\")");
                moduleActivity.OooOOOo((InfoEntity) parcelableExtra);
                return;
            }
            C1378f.OooO0O0.OooO0O0();
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0OO implements oOO {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            ModuleActivity.this.OooOO0("启动中...");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                AppsEntity appsEntity = (AppsEntity) item;
                if (i == baseQuickAdapter.OooOOoo().size() - 1) {
                    C1482i.OooO00o(ModuleActivity.this, "https://jq.qq.com/?_wv=1027&k=vTP9eP81");
                } else {
                    C1810r6.OooO00o(appsEntity.getPath()).OooO0oO("Key", appsEntity.getParam()).OooOO0o(ModuleActivity.this);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_launch.bean.AppsEntity");
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<AppAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final AppAdapter invoke() {
            return new AppAdapter(0, 1, null);
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooOO0 implements View.OnClickListener {
        public OooOO0() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DialogC1196a OooOOO0 = ModuleActivity.OooOOO0(ModuleActivity.this);
            if (OooOOO0 != null) {
                OooOOO0.dismiss();
            }
        }
    }

    public static final /* synthetic */ DialogC1196a OooOOO0(ModuleActivity moduleActivity) {
        han.diaoyon(moduleActivity);
        return moduleActivity.OooO0oo;
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        C1295cq OooO0O02 = C1437gp.OooO00o(this).OooO0O0("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE");
        OooO0O02.OooO0oo(OooO00o.OooO00o);
        OooO0O02.OooO00o();
        OooO0O02.OooOO0(new OooO0O0());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOOOO().OooooOo(new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        oo00.OooO0O0(oo00.OooO00o, this, null, null, null, 14, null);
        ActivityLaunchBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.Oooo00o();
        TextView textView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(textView, VersionTable.COLUMN_VERSION);
        C2090yw ywVar = C2090yw.OooO00o;
        String format = String.format("当前版本:%s", Arrays.copyOf(new Object[]{C1659n.OooO0O0(this)}, 1));
        C1907tw.OooO0Oo(format, "java.lang.String.format(format, *args)");
        textView.setText(format);
        RecyclerView recyclerView = OooO0Oo.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 4), OooOOOO(), false, 4, null);
    }

    public final AppAdapter OooOOOO() {
        return (AppAdapter) this.OooO.getValue();
    }

    public final void OooOOOo(InfoEntity infoEntity) {
        boolean z = false;
        if (C1659n.OooO00o(this) < infoEntity.getUpdate().getCode()) {
            DialogC1196a.OooO00o oooO00o = new DialogC1196a.OooO00o(this, 0, 2, null);
            oooO00o.OooO0o0(R$layout.dialog_layout);
            oooO00o.OooO0oO(R$id.tip, infoEntity.getUpdate().getTip());
            oooO00o.OooO0oO(R$id.f462go, "去更新");
            oooO00o.OooO0o(R$id.f462go, new OooO(infoEntity));
            oooO00o.OooO0OO();
            if (infoEntity.getUpdate().getUpdate() == 1) {
                z = true;
            }
            oooO00o.OooO0Oo(z);
            this.OooO0oO = oooO00o.OooO0oo();
        } else if (infoEntity.getNotice().getShow() == 1) {
            DialogC1196a.OooO00o oooO00o2 = new DialogC1196a.OooO00o(this, 0, 2, null);
            oooO00o2.OooO0o0(R$layout.dialog_layout);
            oooO00o2.OooO0oO(R$id.tip, infoEntity.getNotice().getContent());
            oooO00o2.OooO0oO(R$id.f462go, "知道了");
            oooO00o2.OooO0o(R$id.f462go, new OooOO0());
            oooO00o2.OooO0Oo(true);
            oooO00o2.OooO0OO();
            this.OooO0oo = oooO00o2.OooO0oo();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        OooO0OO();
    }
}
