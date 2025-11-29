package com.efs.sdk.base.core.p307f;

import android.text.TextUtils;
import com.efs.sdk.base.core.p301c.AbstractC4052c;
import com.efs.sdk.base.core.p304d.C4073b;
import com.efs.sdk.base.core.p307f.C4093f;
import com.efs.sdk.base.core.util.C4103b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p309b.C4108d;
import com.efs.sdk.base.core.util.p310c.C4111b;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.f.e */
/* loaded from: classes.dex */
public final class C4092e implements AbstractC4052c {
    /* renamed from: a */
    private static void m17846a(HttpResponse httpResponse) {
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

    @Override // com.efs.sdk.base.core.p301c.AbstractC4052c
    /* renamed from: a */
    public final HttpResponse mo14426a(C4073b c4073b, boolean z) {
        C4093f c4093f;
        HttpResponse httpResponse = null;
        try {
            c4093f = C4093f.C4094a.f15276a;
            C4090c c4090c = c4093f.f15272a;
            String valueOf = String.valueOf(System.currentTimeMillis());
            String m17918a = C4111b.m17918a(c4090c.f15265b + c4090c.f15266c + valueOf + "AppChk#2014");
            StringBuilder sb = new StringBuilder();
            String str = c4090c.f15264a;
            if (str.startsWith("http")) {
                sb.append(str);
            } else {
                sb.append(str);
            }
            sb.append("?chk=");
            sb.append(m17918a.substring(m17918a.length() - 8));
            sb.append("&vno=");
            sb.append(valueOf);
            sb.append("&uuid=");
            sb.append(c4090c.f15266c);
            sb.append("&app=");
            sb.append(c4090c.f15265b);
            sb.append("&zip=gzip");
            String sb2 = sb.toString();
            int i = 0;
            byte[] bArr = new byte[0];
            int i2 = c4073b.f15245a.f15240c;
            if (i2 == 0) {
                bArr = c4073b.f15247c;
                i = bArr.length;
            } else if (1 == i2) {
                bArr = C4103b.m17895a(c4073b.f15248d.getPath());
                i = bArr.length;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/x-www-form-urlencoded");
            hashMap.put("Content-Length", String.valueOf(i));
            C4108d mo14527a = new C4108d(sb2).mo14527a(hashMap);
            mo14527a.f15298a.f15292c = bArr;
            httpResponse = mo14527a.mo14524a().mo14523b();
            m17846a(httpResponse);
        } catch (Throwable th) {
            if (0 == 0) {
                httpResponse = new HttpResponse();
            }
            Log.m17861e("efs.wa.send", "get file size error", th);
        }
        if (!httpResponse.succ) {
            Log.m17864i("efs.base", "wa upload fail, resp is " + httpResponse.toString());
            return httpResponse;
        }
        Log.m17864i("efs.base", "wa upload succ, " + httpResponse.toString());
        C4103b.m17897b(c4073b.f15248d);
        return httpResponse;
    }
}
