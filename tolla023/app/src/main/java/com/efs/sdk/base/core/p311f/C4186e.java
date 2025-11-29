package com.efs.sdk.base.core.p311f;

import android.text.TextUtils;
import com.efs.sdk.base.core.p305c.AbstractC4146c;
import com.efs.sdk.base.core.p308d.C4167b;
import com.efs.sdk.base.core.p311f.C4187f;
import com.efs.sdk.base.core.util.C4197b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p313b.C4202d;
import com.efs.sdk.base.core.util.p314c.C4205b;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.f.e */
/* loaded from: classes.dex */
public final class C4186e implements AbstractC4146c {
    /* renamed from: a */
    private static void m13499a(HttpResponse httpResponse) {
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

    @Override // com.efs.sdk.base.core.p305c.AbstractC4146c
    /* renamed from: a */
    public final HttpResponse mo13500a(C4167b c4167b, boolean z) {
        C4187f c4187f;
        HttpResponse httpResponse = null;
        try {
            c4187f = C4187f.C4188a.f15460a;
            C4184c c4184c = c4187f.f15456a;
            String valueOf = String.valueOf(System.currentTimeMillis());
            String m13429a = C4205b.m13429a(c4184c.f15449b + c4184c.f15450c + valueOf + "AppChk#2014");
            StringBuilder sb = new StringBuilder();
            String str = c4184c.f15448a;
            if (str.startsWith("http")) {
                sb.append(str);
            } else {
                sb.append(str);
            }
            sb.append("?chk=");
            sb.append(m13429a.substring(m13429a.length() - 8));
            sb.append("&vno=");
            sb.append(valueOf);
            sb.append("&uuid=");
            sb.append(c4184c.f15450c);
            sb.append("&app=");
            sb.append(c4184c.f15449b);
            sb.append("&zip=gzip");
            String sb2 = sb.toString();
            int i = 0;
            byte[] bArr = new byte[0];
            int i2 = c4167b.f15429a.f15424c;
            if (i2 == 0) {
                bArr = c4167b.f15431c;
                i = bArr.length;
            } else if (1 == i2) {
                bArr = C4197b.m13452a(c4167b.f15432d.getPath());
                i = bArr.length;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/x-www-form-urlencoded");
            hashMap.put("Content-Length", String.valueOf(i));
            C4202d m13435a = new C4202d(sb2).m13435a(hashMap);
            m13435a.f15482a.f15476c = bArr;
            httpResponse = m13435a.m13438a().m13439b();
            m13499a(httpResponse);
        } catch (Throwable th) {
            if (0 == 0) {
                httpResponse = new HttpResponse();
            }
            Log.m13485e("efs.wa.send", "get file size error", th);
        }
        if (!httpResponse.succ) {
            Log.m13482i("efs.base", "wa upload fail, resp is " + httpResponse.toString());
            return httpResponse;
        }
        Log.m13482i("efs.base", "wa upload succ, " + httpResponse.toString());
        C4197b.m13451b(c4167b.f15432d);
        return httpResponse;
    }
}
