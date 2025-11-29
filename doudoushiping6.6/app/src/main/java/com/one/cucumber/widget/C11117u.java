package com.one.cucumber.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.constants.ShareVideoType;
import com.one.cucumber.p282e.p284b.C8942a;
import com.one.cucumber.p282e.p284b.C8943b;
import com.one.cucumber.p282e.p284b.C8944c;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10709n;
import com.tencent.smtt.sdk.TbsConfig;
import java.util.List;

/* renamed from: com.one.cucumber.widget.u */
/* loaded from: classes4.dex */
public class C11117u {

    /* renamed from: a */
    static final boolean[] f38032a = new boolean[1];

    /* renamed from: b */
    private static Dialog f38033b;

    /* renamed from: a */
    public static void m34589a(Activity activity, String str, String str2, ShareVideoType shareVideoType, int i) {
        Dialog a = m34591a(activity);
        m34586a(a, activity, str, str2, shareVideoType, i);
        m34588a(a);
    }

    /* renamed from: a */
    private static void m34586a(final Dialog dialog, final Activity activity, final String str, String str2, final ShareVideoType shareVideoType, final int i) {
        TextView textView = (TextView) dialog.findViewById(C8607R.C8610id.tv_jump_platform);
        textView.setText(C10709n.m36136a(C10709n.f36359a, str + "", "去{$targetName}发送给好友"));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.u.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C11117u.m34583b(activity, str, shareVideoType, i);
                dialog.dismiss();
            }
        });
        dialog.findViewById(C8607R.C8610id.img_close).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.u.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m34583b(Activity activity, String str, ShareVideoType shareVideoType, int i) {
        char c;
        C8932e.m41311a("视频详情", C9025c.C9044an.C9046b.f29833a, C9025c.C9044an.C9046b.f29834b, str);
        int hashCode = str.hashCode();
        if (hashCode == 2592) {
            if (str.equals("QQ")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode == 779763) {
            if (str.equals("微信")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode != 835002) {
            if (hashCode == 1781120533 && str.equals("微信朋友圈")) {
                c = 2;
            }
            c = 65535;
        } else {
            if (str.equals("新浪")) {
                c = 3;
            }
            c = 65535;
        }
        if (c == 0) {
            try {
                activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("mqqapi://card/show_pslcard?src_type=internal&version=1&card_type=group&uin={0}")));
                m34584a(shareVideoType, i);
                C10537c.m36890a(5);
            } catch (Exception unused) {
                C10650ay.m36468a(activity, "未检测到QQ客户端，请安装后重试", 1);
            }
        } else if (c == 1 || c == 2) {
            try {
                activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("weixin://dl/moments")));
                m34584a(shareVideoType, i);
                C10537c.m36890a(5);
            } catch (Exception unused2) {
                C10650ay.m36468a(activity, "未检测到微信客户端，请安装后重试", 1);
            }
        } else if (c == 3) {
            try {
                activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("sinaweibo://gotohome")));
                m34584a(shareVideoType, i);
                C10537c.m36890a(5);
            } catch (Exception unused3) {
                C10650ay.m36468a(activity, "未检测到新浪客户端，请安装后重试。", 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.widget.u$4 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C111214 {

        /* renamed from: a */
        static final /* synthetic */ int[] f38040a = new int[ShareVideoType.values().length];

        static {
            try {
                f38040a[ShareVideoType.LIMIT_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38040a[ShareVideoType.HOT_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38040a[ShareVideoType.FREE_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    private static void m34584a(ShareVideoType shareVideoType, int i) {
        if (shareVideoType != null) {
            int i2 = C111214.f38040a[shareVideoType.ordinal()];
            if (i2 == 1) {
                C8944c.m41285a(i);
                C10624ag.m36658b("share video success LIMIT_VIDEO movId" + i);
            } else if (i2 == 2) {
                C8943b.m41293a(i);
                C10624ag.m36658b("share video success HOT_VIDEO movId" + i);
            } else if (i2 == 3) {
                C8942a.m41300a(i);
                C10624ag.m36658b("share video success FREE_VIDEO movId" + i);
            }
        }
    }

    /* renamed from: a */
    public static boolean m34585a(Context context) {
        return new Intent("android.intent.action.VIEW", Uri.parse("alipays://platformapi/startApp")).resolveActivity(context.getPackageManager()) != null;
    }

    /* renamed from: b */
    public static boolean m34582b(Context context) {
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        if (installedPackages != null) {
            for (int i = 0; i < installedPackages.size(); i++) {
                if (installedPackages.get(i).packageName.equals("com.tencent.mm")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m34581c(Context context) {
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        if (installedPackages != null) {
            for (int i = 0; i < installedPackages.size(); i++) {
                String str = installedPackages.get(i).packageName;
                if (str.equalsIgnoreCase("com.tencent.qqlite") || str.equalsIgnoreCase(TbsConfig.APP_QQ)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m34580d(Context context) {
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        if (installedPackages != null) {
            for (int i = 0; i < installedPackages.size(); i++) {
                if (installedPackages.get(i).packageName.equals("com.sina.weibo")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private static Dialog m34591a(Activity activity) {
        Dialog dialog = f38033b;
        if (dialog != null) {
            dialog.dismiss();
            f38033b = null;
        }
        f38033b = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m34587a(f38033b, activity, C8607R.color.black);
        f38033b.setContentView(C8607R.C8611layout.layout_share_normal_dialog);
        f38033b.setCancelable(true);
        f38033b.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.u.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        return f38033b;
    }

    /* renamed from: a */
    private static void m34588a(Dialog dialog) {
        dialog.getWindow().getAttributes();
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
        dialog.show();
    }

    /* renamed from: a */
    private static void m34587a(Dialog dialog, Activity activity, int i) {
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                Window window = dialog.getWindow();
                window.addFlags(Integer.MIN_VALUE);
                window.setNavigationBarColor(activity.getResources().getColor(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
