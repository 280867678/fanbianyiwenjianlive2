package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.C17169bk;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.dl */
/* loaded from: classes2.dex */
public class C16898dl implements AbstractC16896dj {
    /* renamed from: a */
    private void m20825a(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str) && context != null) {
                String[] split = str.split("/");
                if (split.length > 0 && !TextUtils.isEmpty(split[split.length - 1])) {
                    String str2 = split[split.length - 1];
                    if (TextUtils.isEmpty(str2)) {
                        C16889dc.m20867a(context, "provider", 1008, "B get a incorrect message");
                        return;
                    }
                    String decode = Uri.decode(str2);
                    if (TextUtils.isEmpty(decode)) {
                        C16889dc.m20867a(context, "provider", 1008, "B get a incorrect message");
                        return;
                    }
                    String b = C16888db.m20869b(decode);
                    if (!TextUtils.isEmpty(b)) {
                        C16889dc.m20867a(context, b, 1007, "play with provider successfully");
                        return;
                    }
                }
            }
            C16889dc.m20867a(context, "provider", 1008, "B get a incorrect message");
        } catch (Exception e) {
            C16889dc.m20867a(context, "provider", 1008, "B meet a exception" + e.getMessage());
        }
    }

    /* renamed from: b */
    private void m20824b(Context context, C16892df dfVar) {
        String b = dfVar.m20856b();
        String d = dfVar.m20852d();
        int e = dfVar.m20850e();
        if (context == null || TextUtils.isEmpty(b) || TextUtils.isEmpty(d)) {
            if (TextUtils.isEmpty(d)) {
                C16889dc.m20867a(context, "provider", 1008, "argument error");
            } else {
                C16889dc.m20867a(context, d, 1008, "argument error");
            }
        } else if (!C17169bk.m19348b(context, b)) {
            C16889dc.m20867a(context, d, 1003, "B is not ready");
        } else {
            C16889dc.m20867a(context, d, 1002, "B is ready");
            C16889dc.m20867a(context, d, 1004, "A is ready");
            String a = C16888db.m20872a(d);
            try {
                if (TextUtils.isEmpty(a)) {
                    C16889dc.m20867a(context, d, 1008, "info is empty");
                } else if (e != 1 || C16894dh.m20829b(context)) {
                    String type = context.getContentResolver().getType(C16888db.m20871a(b, a));
                    if (TextUtils.isEmpty(type) || !C16398a.f51290X.equals(type)) {
                        C16889dc.m20867a(context, d, 1008, "A is fail to help B's provider");
                        return;
                    }
                    C16889dc.m20867a(context, d, 1005, "A is successful");
                    C16889dc.m20867a(context, d, 1006, "The job is finished");
                } else {
                    C16889dc.m20867a(context, d, 1008, "A not in foreground");
                }
            } catch (Exception e2) {
                AbstractC16662c.m22020a(e2);
                C16889dc.m20867a(context, d, 1008, "A meet a exception when help B's provider");
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC16896dj
    /* renamed from: a */
    public void mo20820a(Context context, Intent intent, String str) {
        m20825a(context, str);
    }

    @Override // com.xiaomi.push.AbstractC16896dj
    /* renamed from: a */
    public void mo20819a(Context context, C16892df dfVar) {
        if (dfVar != null) {
            m20824b(context, dfVar);
        } else {
            C16889dc.m20867a(context, "provider", 1008, "A receive incorrect message");
        }
    }
}
