package com.efs.sdk.base.core.f;

import android.text.TextUtils;
import com.efs.sdk.base.core.f.f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;
import org.eclipse.jetty.http.MimeTypes;

/* loaded from: classes7.dex */
public final class e implements com.efs.sdk.base.core.c.c {
    private static void a(HttpResponse httpResponse) {
        if (httpResponse != null && !TextUtils.isEmpty(httpResponse.data)) {
            for (String str : httpResponse.data.split("`")) {
                String[] split = str.split("=");
                if (split.length >= 2) {
                    if (split[0].equalsIgnoreCase("retcode")) {
                        httpResponse.setBizCode(split[1]);
                    } else {
                        ((Map) httpResponse.extra).put(split[0], split[1]);
                    }
                }
            }
        }
    }

    @Override // com.efs.sdk.base.core.c.c
    public final HttpResponse a(com.efs.sdk.base.core.d.b bVar, boolean z) {
        f fVar;
        HttpResponse httpResponse = null;
        try {
            fVar = f.a.f1228a;
            c cVar = fVar.f1226a;
            String valueOf = String.valueOf(System.currentTimeMillis());
            String a2 = com.efs.sdk.base.core.util.b.b.a(cVar.f1224b + cVar.c + valueOf + "AppChk#2014");
            StringBuilder sb = new StringBuilder();
            String str = cVar.f1223a;
            if (str.startsWith("http")) {
                sb.append(str);
                sb.append("?chk=");
            } else {
                sb.append(str);
                sb.append("?chk=");
            }
            sb.append(a2.substring(a2.length() - 8));
            sb.append("&vno=");
            sb.append(valueOf);
            sb.append("&uuid=");
            sb.append(cVar.c);
            sb.append("&app=");
            sb.append(cVar.f1224b);
            sb.append("&zip=gzip");
            String sb2 = sb.toString();
            int i = 0;
            byte[] bArr = new byte[0];
            if (bVar.f1209a.c == 0) {
                bArr = bVar.c;
                i = bArr.length;
            } else if (1 == bVar.f1209a.c) {
                bArr = com.efs.sdk.base.core.util.b.a(bVar.d.getPath());
                i = bArr.length;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", MimeTypes.FORM_ENCODED);
            hashMap.put("Content-Length", String.valueOf(i));
            com.efs.sdk.base.core.util.a.d a3 = new com.efs.sdk.base.core.util.a.d(sb2).a(hashMap);
            a3.f1240a.c = bArr;
            httpResponse = a3.a().b();
            a(httpResponse);
        } catch (Throwable th) {
            if (0 == 0) {
                httpResponse = new HttpResponse();
            }
            Log.e("efs.wa.send", "get file size error", th);
        }
        if (httpResponse.succ) {
            Log.i("efs.base", "wa upload succ, " + httpResponse.toString());
            com.efs.sdk.base.core.util.b.b(bVar.d);
            return httpResponse;
        }
        Log.i("efs.base", "wa upload fail, resp is " + httpResponse.toString());
        return httpResponse;
    }
}
