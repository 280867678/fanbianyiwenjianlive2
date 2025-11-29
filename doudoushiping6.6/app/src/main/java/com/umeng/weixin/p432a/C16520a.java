package com.umeng.weixin.p432a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.tencent.p387mm.opensdk.constants.Build;
import com.tencent.p387mm.opensdk.constants.ConstantsAPI;
import com.umeng.socialize.net.dplus.C16398a;

/* renamed from: com.umeng.weixin.a.a */
/* loaded from: classes5.dex */
public class C16520a {

    /* renamed from: a */
    private Context f51866a;

    /* renamed from: b */
    private String f51867b;

    /* renamed from: c */
    private boolean f51868c = false;

    public C16520a(Context context, String str) {
        this.f51866a = context;
        this.f51867b = str;
    }

    /* renamed from: a */
    public final void m22482a(Bundle bundle) {
        m22478b(bundle);
    }

    /* renamed from: a */
    public final boolean m22484a() {
        try {
            return this.f51866a.getPackageManager().getPackageInfo("com.tencent.mm", 64) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m22483a(Intent intent, AbstractC16525f fVar) {
        int intExtra;
        try {
            intExtra = intent.getIntExtra("_wxapi_command_type", 0);
        } catch (Exception unused) {
        }
        if (intExtra == 1) {
            fVar.mo22419a(new C16529j(intent.getExtras()));
            return true;
        } else if (intExtra != 2) {
            return intExtra == 3 || intExtra == 4 || intExtra == 5;
        } else {
            fVar.mo22419a(new C16531l(intent.getExtras()));
            return true;
        }
    }

    /* renamed from: a */
    public final boolean m22481a(AbstractC16521b bVar) {
        if (!bVar.mo22473b()) {
            return false;
        }
        Bundle bundle = new Bundle();
        bVar.mo22474a(bundle);
        m22478b(bundle);
        return true;
    }

    /* renamed from: a */
    public final boolean m22480a(String str) {
        if (!this.f51868c) {
            if (str != null) {
                this.f51867b = str;
            }
            if (this.f51866a == null) {
                return false;
            }
            Intent intent = new Intent(ConstantsAPI.ACTION_HANDLE_APP_REGISTER);
            String packageName = this.f51866a.getPackageName();
            intent.putExtra(ConstantsAPI.SDK_VERSION, Build.SCAN_QRCODE_AUTH_SUPPORTED_SDK_INT);
            intent.putExtra(ConstantsAPI.APP_PACKAGE, packageName);
            intent.putExtra(ConstantsAPI.CONTENT, "weixin://registerapp?appid=" + this.f51867b);
            intent.putExtra(ConstantsAPI.CHECK_SUM, C16530k.m22471a("weixin://registerapp?appid=" + this.f51867b, Build.SCAN_QRCODE_AUTH_SUPPORTED_SDK_INT, packageName));
            this.f51866a.sendBroadcast(intent, ConstantsAPI.WXApp.WXAPP_BROADCAST_PERMISSION);
            return true;
        }
        throw new IllegalStateException("registerApp fail, WXMsgImpl has been detached");
    }

    /* renamed from: b */
    public final boolean m22479b() {
        return true;
    }

    /* renamed from: b */
    public final boolean m22478b(Bundle bundle) {
        if (this.f51866a == null) {
            return false;
        }
        Intent intent = new Intent();
        intent.setClassName("com.tencent.mm", "com.tencent.mm.plugin.base.stub.WXEntryActivity");
        String packageName = this.f51866a.getPackageName();
        intent.putExtras(bundle);
        intent.putExtra(ConstantsAPI.SDK_VERSION, Build.SCAN_QRCODE_AUTH_SUPPORTED_SDK_INT);
        intent.putExtra(ConstantsAPI.APP_PACKAGE, packageName);
        intent.putExtra(ConstantsAPI.CONTENT, "weixin://sendreq?appid=" + this.f51867b);
        intent.putExtra(ConstantsAPI.CHECK_SUM, C16530k.m22471a("weixin://sendreq?appid=" + this.f51867b, Build.SCAN_QRCODE_AUTH_SUPPORTED_SDK_INT, packageName));
        intent.addFlags(C16398a.f51297ad).addFlags(134217728);
        try {
            this.f51866a.startActivity(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
