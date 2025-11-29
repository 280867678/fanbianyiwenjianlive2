package tencent.p109cq;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.CharacterStyle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.fanchen.imovie.view.TriangleLabelView;
import com.qq.ssw.v2.analytics.QclAnalytics;
import com.qq.ssw.v2.model.p006ad.ADVAppData;
import com.qq.ssw.widgets.LauncherIconView;
import com.qq.ssw6.R;
import com.umeng.commonsdk.UMLHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p077bq.CommonUtils;
import tencent.p077bq.ImageLoaderHelper;
import tencent.p316jd.C2645b0;
import tencent.p316jd.C2661j0;
import tencent.p316jd.C2663k0;
import tencent.p316jd.C2683x;
import tencent.p316jd.HeiKeJiDashboardFragment;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p614t1.AwesomeOneBtnDialog;
import tencent.p614t1.AwesomeTwoBtnDialog;
import tencent.p614t1.View$OnClickListenerC5388c;
import tencent.p614t1.View$OnClickListenerC5389d;
import tencent.p614t1.View$OnClickListenerC5390e;
import tencent.p676v1.C5708a;
import tencent.p703vs.C5964j;
import tencent.p762xp.AccountRepo;
import tencent.p762xp.SPRepo;

/* renamed from: tencent.cq.c */
/* loaded from: classes.dex */
public class LauncherAdapter extends RecyclerView.AbstractC0158g<C1434a> {

    /* renamed from: a */
    public List<VAppData> f7035a = new ArrayList();

    /* renamed from: b */
    public C1434a.AbstractC1435a f7036b;

    /* renamed from: c */
    public ImageLoaderHelper f7037c;

    /* compiled from: LauncherAdapter.java */
    /* renamed from: tencent.cq.c$a */
    /* loaded from: classes.dex */
    public static class C1434a extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public LauncherIconView f7038a;

        /* renamed from: b */
        public TextView f7039b;

        /* renamed from: c */
        public VAppData f7040c;

        /* renamed from: d */
        public TriangleLabelView f7041d;

        /* compiled from: LauncherAdapter.java */
        /* renamed from: tencent.cq.c$a$a */
        /* loaded from: classes.dex */
        public interface AbstractC1435a {
        }

        public C1434a(View view, final AbstractC1435a aVar) {
            super(view);
            this.f7038a = (LauncherIconView) view.findViewById(R.id.item_app_icon);
            this.f7039b = (TextView) view.findViewById(R.id.item_app_name);
            this.f7041d = (TriangleLabelView) view.findViewById(R.id.item_app_tips);
            view.setOnClickListener(new View.OnClickListener() { // from class: tencent.cq.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i;
                    boolean z;
                    LauncherAdapter.C1434a aVar2 = LauncherAdapter.C1434a.this;
                    LauncherAdapter.C1434a.AbstractC1435a aVar3 = aVar;
                    VAppData dVar = aVar2.f7040c;
                    C2683x.C2686c cVar = (C2683x.C2686c) aVar3;
                    Objects.requireNonNull(cVar);
                    boolean z2 = false;
                    if (!dVar.shareUrl.isEmpty()) {
                        Objects.requireNonNull(SPRepo.m1193e());
                        if (!SPRepo.f25592c.m9644a("sp_is_showed_hei_ke_ji_share_tip_dialog", Boolean.FALSE).booleanValue()) {
                            C2683x xVar = C2683x.this;
                            String str = C2683x.f11823x0;
                            Objects.requireNonNull(xVar);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("带有可分享角标的破解软件,长按支持分享\n快分享给你的好朋友吧\n\n破解软件永久免费更新\n\n破解软件永久免费更新\n\n破解软件永久免费更新");
                            spannableStringBuilder.setSpan(CharacterStyle.wrap(xVar.f11824f0), 3, 6, 33);
                            spannableStringBuilder.setSpan(CharacterStyle.wrap(xVar.f11824f0), 13, 15, 33);
                            spannableStringBuilder.setSpan(CharacterStyle.wrap(xVar.f11824f0), 32, 66, 33);
                            AwesomeOneBtnDialog hVar = new AwesomeOneBtnDialog(xVar.m946M0());
                            hVar.m3418h("我知道了");
                            hVar.m3422d(false);
                            hVar.f20447f.setOnClickListener(new View$OnClickListenerC5388c(new HeiKeJiDashboardFragment(xVar), hVar));
                            hVar.m3420f("温馨提示");
                            hVar.m3421e(spannableStringBuilder);
                            xVar.f11839u0 = hVar;
                            hVar.m3419g();
                            return;
                        }
                    }
                    C2683x xVar2 = C2683x.this;
                    String str2 = C2683x.f11823x0;
                    Objects.requireNonNull(xVar2);
                    Bundle bundle = new Bundle();
                    bundle.putString(QclAnalytics.Params.QCL_USER_ID, UMLHelper.getDevId());
                    bundle.putBoolean(QclAnalytics.Params.QCL_IS_VIP, AccountRepo.m1210d().m1205i());
                    bundle.putString(QclAnalytics.Params.QCL_CHANNEL_NAME, dVar.appTitle);
                    boolean z3 = dVar instanceof ADVAppData;
                    if (z3) {
                        i = 1;
                    } else {
                        i = dVar.isFree ? 2 : 0;
                    }
                    bundle.putInt(QclAnalytics.Params.QCL_CLICK_ITEM_TYPE, i);
                    AbstractApplicationC3661k.f15442a.m11633a(QclAnalytics.Event.QCL_ON_CLICK_HEI_KE_JI, bundle);
                    C2683x xVar3 = C2683x.this;
                    Objects.requireNonNull(xVar3);
                    if (z3) {
                        ADVAppData aDVAppData = (ADVAppData) dVar;
                        if (!CommonUtils.m9645a(aDVAppData.appPkg)) {
                            C5708a.m2935B0(xVar3.m946M0(), aDVAppData.actionHref);
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        if (!dVar.isFree) {
                            C2683x xVar4 = C2683x.this;
                            Objects.requireNonNull(xVar4);
                            if (AccountRepo.m1210d().m1205i()) {
                                z2 = true;
                            } else if (!xVar4.m950K0().isFinishing()) {
                                AwesomeOneBtnDialog hVar2 = new AwesomeOneBtnDialog(xVar4.m946M0());
                                hVar2.m3420f(AbstractApplicationC3661k.f15443b[0]);
                                hVar2.m3421e(AbstractApplicationC3661k.f15443b[1] + "\n" + AbstractApplicationC3661k.f15443b[2]);
                                hVar2.m3418h(AbstractApplicationC3661k.f15443b[3]);
                                hVar2.f20447f.setOnClickListener(new View$OnClickListenerC5388c(new C2645b0(xVar4), hVar2));
                                hVar2.m3419g();
                            }
                            if (!z2) {
                                return;
                            }
                        }
                        if (dVar.isNeedUpdate) {
                            C2683x xVar5 = C2683x.this;
                            Objects.requireNonNull(xVar5);
                            StringBuilder sb = new StringBuilder();
                            outline.m3602s0(sb, dVar.appTitle, "已更新", "\n", "已对最新版进行破解");
                            outline.m3602s0(sb, "\n", "更新后即可使用", "\n", "若");
                            String M = outline.m3653M(sb, "更新失败", "，请点击去卸载，卸载后再安装即可");
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M);
                            int indexOf = M.indexOf(dVar.appTitle);
                            int length = dVar.appTitle.length() + indexOf;
                            int indexOf2 = M.indexOf("更新失败");
                            spannableStringBuilder2.setSpan(CharacterStyle.wrap(new AbsoluteSizeSpan(14, true)), indexOf, length, 33);
                            spannableStringBuilder2.setSpan(CharacterStyle.wrap(xVar5.f11824f0), indexOf, length, 33);
                            spannableStringBuilder2.setSpan(CharacterStyle.wrap(xVar5.f11824f0), indexOf2, indexOf2 + 4, 33);
                            xVar5.f11838t0.m3421e(spannableStringBuilder2);
                            AwesomeTwoBtnDialog jVar = xVar5.f11838t0;
                            C2661j0 j0Var = new C2661j0(xVar5, dVar);
                            TextView textView = jVar.f20450g;
                            C5964j.m2155c(textView);
                            textView.setOnClickListener(new View$OnClickListenerC5390e(j0Var, jVar));
                            AwesomeTwoBtnDialog jVar2 = xVar5.f11838t0;
                            C2663k0 k0Var = new C2663k0(xVar5, dVar);
                            TextView textView2 = jVar2.f20449f;
                            C5964j.m2155c(textView2);
                            textView2.setOnClickListener(new View$OnClickListenerC5389d(k0Var, jVar2));
                            xVar5.f11838t0.m3419g();
                            return;
                        }
                        C2683x.this.f11826h0.m9327c(dVar);
                    }
                }
            });
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: tencent.cq.a
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    LauncherAdapter.C1434a aVar2 = LauncherAdapter.C1434a.this;
                    LauncherAdapter.C1434a.AbstractC1435a aVar3 = aVar;
                    VAppData dVar = aVar2.f7040c;
                    C2683x.C2686c cVar = (C2683x.C2686c) aVar3;
                    Objects.requireNonNull(cVar);
                    if (dVar.shareUrl.isEmpty()) {
                        return true;
                    }
                    C2683x.m7716d1(C2683x.this, dVar);
                    return true;
                }
            });
        }
    }

    public LauncherAdapter(ImageLoaderHelper bVar, C1434a.AbstractC1435a aVar) {
        this.f7036b = aVar;
        this.f7037c = bVar;
    }

    /* renamed from: a */
    public VAppData m9330a(String str) {
        VAppData dVar = null;
        for (VAppData dVar2 : this.f7035a) {
            if (dVar2.appPkg.equals(str)) {
                dVar = dVar2;
            }
        }
        return dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f7035a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(C1434a aVar, int i) {
        C1434a aVar2 = aVar;
        ImageLoaderHelper bVar = this.f7037c;
        VAppData dVar = this.f7035a.get(i);
        Objects.requireNonNull(aVar2);
        if (dVar.isNeedUpdate) {
            aVar2.f7041d.setSecondaryText("更新");
            aVar2.f7041d.setVisibility(0);
        } else if (dVar.isInstalled) {
            aVar2.f7041d.setSecondaryText("已安装");
            aVar2.f7041d.setVisibility(0);
        } else if (dVar.isFree) {
            aVar2.f7041d.setSecondaryText("免费");
            aVar2.f7041d.setVisibility(0);
        } else if (dVar.isHot) {
            aVar2.f7041d.setSecondaryText("热门");
            aVar2.f7041d.setVisibility(0);
        } else {
            aVar2.f7041d.setVisibility(4);
        }
        if (!dVar.shareUrl.isEmpty()) {
            aVar2.f7041d.setSecondaryText("可分享");
            aVar2.f7041d.setVisibility(0);
        }
        aVar2.f7040c = dVar;
        bVar.mo3488a(aVar2.f7038a, XJUtil.m3476b(dVar.iconUrl));
        aVar2.f7039b.setText(dVar.appTitle);
        aVar2.f7038a.m11351d(dVar.getVAppInstallProgress(), false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public C1434a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C1434a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_launcher_app_v2, viewGroup, false), this.f7036b);
    }
}
