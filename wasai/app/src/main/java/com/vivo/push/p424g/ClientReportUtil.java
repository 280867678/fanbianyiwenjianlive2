package com.vivo.push.p424g;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.PushClientManager;
import com.vivo.push.p419b.ReporterCommand;
import java.util.HashMap;

/* renamed from: com.vivo.push.g.j */
/* loaded from: classes2.dex */
public final class ClientReportUtil {
    /* renamed from: a */
    public static boolean m5170a(Context context, long j, long j2) {
        C4598s.m5122d("ClientReportUtil", "report message: " + j + ", reportType: " + j2);
        ReporterCommand tVar = new ReporterCommand(j2);
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("messageID", String.valueOf(j));
        String b = C4596ad.m5211b(context, context.getPackageName());
        if (!TextUtils.isEmpty(b)) {
            hashMap.put("remoteAppId", b);
        }
        tVar.m5364a(hashMap);
        PushClientManager.m5098a().m5095a(tVar);
        return true;
    }

    /* renamed from: a */
    public static boolean m5171a(long j, HashMap<String, String> hashMap) {
        ReporterCommand tVar = new ReporterCommand(j);
        tVar.m5364a(hashMap);
        tVar.m5365a();
        PushClientManager.m5098a().m5095a(tVar);
        return true;
    }
}
