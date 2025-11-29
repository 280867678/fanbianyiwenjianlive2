package com;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.one.cucumber.p290i.C9025c;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;

/* compiled from: ۢۢۢۢۢۢۖۖۢۢۢۢۖۢۖۢۢۢۢۖۢۢۖۢۢۖۖۖۖۢ */
/* renamed from: com.rD */
/* loaded from: classes6.dex */
public class C11424rD implements AbstractC11423rC {

    /* renamed from: a */
    public final /* synthetic */ C11426rF f39105a;

    public C11424rD(C11426rF rFVar) {
        this.f39105a = rFVar;
    }

    /* renamed from: a */
    public void m33639a() {
        Toast.makeText(this.f39105a.f39112b.get(), "zh".equals(this.f39105a.f39118h.getLanguage()) ? C9025c.C9102z.C9105c.f30094k : "Download failed", 1).show();
        C15950tt b = C15950tt.m24771b();
        if (b.f49474a.get() != null) {
            b.f49474a.get().dismiss();
        }
    }

    /* renamed from: b */
    public void m33638b() {
        C15950tt b = C15950tt.m24771b();
        if (b.f49474a.get() != null) {
            b.f49474a.get().dismiss();
        }
        Activity activity = this.f39105a.f39112b.get();
        File file = new File(activity.getFilesDir(), "update.apk");
        StringBuilder a = C7565hQ.m44562a("arm.");
        a.append(activity.getPackageName());
        a.append(".FileProvider");
        Uri a2 = C4546e.m55442a(activity, a.toString()).mo56238a(file);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setFlags(C16398a.f51297ad);
        intent.addFlags(1);
        intent.setDataAndType(a2, "application/vnd.android.package-archive");
        activity.startActivity(intent);
    }
}
