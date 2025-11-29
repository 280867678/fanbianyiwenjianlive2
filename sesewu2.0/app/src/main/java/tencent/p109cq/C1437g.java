package tencent.p109cq;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.CharacterStyle;
import android.widget.TextView;
import com.umeng.commonsdk.UMLHelper;
import java.util.Objects;
import tencent.p048as.CompletableFromRunnable;
import tencent.p316jd.C2649d0;
import tencent.p316jd.C2655g0;
import tencent.p316jd.C2657h0;
import tencent.p316jd.C2659i0;
import tencent.p316jd.C2683x;
import tencent.p362ks.Schedulers;
import tencent.p438nb.DownInfo;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p583s1.outline;
import tencent.p593sb.C5270d;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p614t1.AwesomeDialogBuilder;
import tencent.p614t1.AwesomeOneBtnDialog;
import tencent.p614t1.AwesomeTwoBtnDialog;
import tencent.p614t1.View$OnClickListenerC5388c;
import tencent.p614t1.View$OnClickListenerC5389d;
import tencent.p614t1.View$OnClickListenerC5390e;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;

/* compiled from: VAppLaunchPresenter.java */
/* renamed from: tencent.cq.g */
/* loaded from: classes.dex */
public class C1437g implements C5270d.AbstractC5271a {

    /* renamed from: a */
    public VAppLaunchUI f7044a;

    /* renamed from: b */
    public VAppData f7045b;

    /* renamed from: a */
    public void m9329a(VAppData dVar) {
        if (dVar.apkDownloadInfo.f18100a.endsWith("apk") || dVar.apkDownloadInfo.f18100a.endsWith(".zip")) {
            VAppLaunchUI hVar = this.f7044a;
            if (hVar != null) {
                ((C2683x) hVar).f11829k0.setEnabled(false);
            }
            this.f7045b = dVar;
            dVar.startInstallVAppFlow();
            m9328b();
            C5270d dVar2 = C5270d.f20203h;
            dVar2.f20209f = this;
            dVar2.m3525d(this.f7045b);
            return;
        }
        AnimatorSetCompat.m2317s0(dVar.appTitle + "连接错误,请联系管理员");
        this.f7045b = null;
    }

    /* renamed from: b */
    public final void m9328b() {
        VAppLaunchUI hVar = this.f7044a;
        if (hVar != null) {
            VAppData dVar = this.f7045b;
            LauncherAdapter cVar = ((C2683x) hVar).f11831m0;
            int indexOf = cVar.f7035a.indexOf(dVar);
            if (indexOf != -1) {
                cVar.notifyItemChanged(indexOf);
            }
        }
    }

    /* renamed from: c */
    public void m9327c(VAppData dVar) {
        PackageInfo packageInfo;
        VAppData dVar2 = this.f7045b;
        boolean z = false;
        if (dVar2 == null ? false : dVar2.appPkg.equals(dVar.appPkg)) {
            AnimatorSetCompat.m2317s0("应用下载中，请稍后！");
            return;
        }
        VAppData dVar3 = this.f7045b;
        if (dVar3 != null && dVar3.appPkg.equals(dVar.appPkg) && this.f7045b.isInstalling) {
            AnimatorSetCompat.m2317s0("应用安装中，请稍后！");
            return;
        }
        try {
            packageInfo = AbstractApplicationC3661k.f15444c.getPackageManager().getPackageInfo(dVar.appPkg, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo != null) {
            if (!(dVar.versionCode.intValue() != packageInfo.versionCode)) {
                Intent s = XJUtil.m3459s(dVar.appPkg);
                if (s != null) {
                    ((C2683x) this.f7044a).m950K0().startActivity(s);
                    return;
                } else {
                    AnimatorSetCompat.m2317s0("打开失败,请联系客服");
                    return;
                }
            }
        }
        VAppData dVar4 = this.f7045b;
        if (dVar4 != null) {
            AnimatorSetCompat.m2317s0("当前有应用在下载中，请稍后！");
            return;
        }
        if (dVar4 == null ? false : dVar4.isInstalling) {
            AnimatorSetCompat.m2317s0("当前有应用在安装中，请稍后！");
        } else if (AbstractApplicationC3661k.f15444c.getPackageManager().canRequestPackageInstalls()) {
            if (C5270d.f20203h.f20204a) {
                VAppLaunchUI hVar = this.f7044a;
                if (hVar != null) {
                    C2683x xVar = (C2683x) hVar;
                    AwesomeOneBtnDialog hVar2 = new AwesomeOneBtnDialog(xVar.m946M0());
                    hVar2.m3420f("温馨提示");
                    hVar2.m3421e("请一个一个下载哦～");
                    hVar2.m3418h("好的");
                    hVar2.f20447f.setOnClickListener(new View$OnClickListenerC5388c(new C2649d0(xVar), hVar2));
                }
            } else if (!((ConnectivityManager) AbstractApplicationC3661k.f15444c.getSystemService("connectivity")).getNetworkInfo(1).isConnected()) {
                new CompletableFromRunnable(new RunnableC1436f(this, dVar)).m3729d(Schedulers.f12965b).m3732a(AndroidSchedulers.m3436a()).m3731b(new VAppLaunchPresenter(this, dVar));
            } else {
                z = true;
            }
            if (z) {
                m9329a(dVar);
            }
        } else {
            C2683x xVar2 = (C2683x) this.f7044a;
            Objects.requireNonNull(xVar2);
            StringBuilder sb = new StringBuilder();
            outline.m3602s0(sb, dVar.appTitle, "由涩涩屋独家破解", "\n", "畅享原版App会员");
            String M = outline.m3653M(sb, "\n", "需要您赋予安装软件权限即可体验");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
            int indexOf = M.indexOf(dVar.appTitle);
            int length = dVar.appTitle.length() + indexOf;
            M.indexOf("畅享原版App会员");
            spannableStringBuilder.setSpan(CharacterStyle.wrap(new AbsoluteSizeSpan(14, true)), indexOf, length, 33);
            spannableStringBuilder.setSpan(CharacterStyle.wrap(xVar2.f11824f0), indexOf, length, 33);
            xVar2.f11835q0.m3421e(spannableStringBuilder);
            xVar2.f11835q0.m3419g();
        }
    }

    /* renamed from: d */
    public final void m9326d() {
        this.f7045b.resetInstallVAppFlow();
        m9328b();
        C5270d.f20203h.f20209f = null;
        VAppLaunchUI hVar = this.f7044a;
        if (hVar != null) {
            C2683x xVar = (C2683x) hVar;
            xVar.f11829k0.setEnabled(true);
            xVar.m7714f1();
        }
        C5270d.f20203h.m3528a();
        this.f7045b = null;
    }

    @Override // tencent.p593sb.C5270d.AbstractC5271a
    /* renamed from: i */
    public void mo3524i(DownInfo aVar) {
        AnimatorSetCompat.m2317s0("黑科技下载失败，请重试！");
        m9326d();
    }

    @Override // tencent.p593sb.C5270d.AbstractC5271a
    /* renamed from: n */
    public void mo3523n(DownInfo aVar, Boolean bool) {
        AwesomeDialogBuilder fVar;
        this.f7045b.downloadProgress = 100;
        String plainFile = UMLHelper.plainFile(aVar.f14755b);
        C2683x xVar = (C2683x) this.f7044a;
        VAppData a = xVar.f11831m0.m9330a(aVar.f14763j);
        if (a.canShare()) {
            AwesomeTwoBtnDialog jVar = xVar.f11837s0;
            C2655g0 g0Var = new C2655g0(xVar, plainFile);
            TextView textView = jVar.f20449f;
            C5964j.m2155c(textView);
            textView.setOnClickListener(new View$OnClickListenerC5389d(g0Var, jVar));
            AwesomeTwoBtnDialog jVar2 = xVar.f11837s0;
            C2657h0 h0Var = new C2657h0(xVar, a);
            TextView textView2 = jVar2.f20450g;
            C5964j.m2155c(textView2);
            textView2.setOnClickListener(new View$OnClickListenerC5390e(h0Var, jVar2));
            fVar = xVar.f11837s0;
        } else {
            AwesomeOneBtnDialog hVar = xVar.f11836r0;
            hVar.f20447f.setOnClickListener(new View$OnClickListenerC5388c(new C2659i0(xVar, plainFile), hVar));
            fVar = xVar.f11836r0;
        }
        StringBuilder sb = new StringBuilder();
        outline.m3602s0(sb, aVar.f14761h, "由涩涩屋独家破解", "\n", "畅享原版App会员");
        String M = outline.m3653M(sb, "\n", "安装后回到涩涩屋打开");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
        int indexOf = M.indexOf(aVar.f14761h);
        int length = aVar.f14761h.length() + indexOf;
        int indexOf2 = M.indexOf("安装后回到涩涩屋打开");
        spannableStringBuilder.setSpan(CharacterStyle.wrap(new AbsoluteSizeSpan(14, true)), indexOf, length, 33);
        spannableStringBuilder.setSpan(CharacterStyle.wrap(xVar.f11824f0), indexOf, length, 33);
        spannableStringBuilder.setSpan(CharacterStyle.wrap(xVar.f11825g0), indexOf2, indexOf2 + 10, 33);
        fVar.m3421e(spannableStringBuilder);
        fVar.m3419g();
        m9326d();
    }

    @Override // tencent.p593sb.C5270d.AbstractC5271a
    /* renamed from: u */
    public void mo3522u(int i, DownInfo aVar) {
        this.f7045b.downloadProgress = i;
        m9328b();
    }
}
