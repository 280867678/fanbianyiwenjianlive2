package com.efs.sdk.base.core.p306f;

import android.text.TextUtils;
import com.efs.sdk.base.core.p300c.AbstractC4073c;
import com.efs.sdk.base.core.p303d.C4094b;
import com.efs.sdk.base.core.p306f.C4114f;
import com.efs.sdk.base.core.util.C4124b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p308b.C4129d;
import com.efs.sdk.base.core.util.p309c.C4132b;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.f.e */
/* loaded from: classes.dex */
public final class C4113e implements AbstractC4073c {
    /* renamed from: a */
    private static void m12588a(HttpResponse httpResponse) {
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

    @Override // com.efs.sdk.base.core.p300c.AbstractC4073c
    /* renamed from: a */
    public final HttpResponse mo12589a(C4094b c4094b, boolean z) {
        C4114f c4114f;
        HttpResponse httpResponse = null;
        try {
            c4114f = C4114f.C4115a.f15287a;
            C4111c c4111c = c4114f.f15283a;
            String valueOf = String.valueOf(System.currentTimeMillis());
            String m12518a = C4132b.m12518a(c4111c.f15276b + c4111c.f15277c + valueOf + "AppChk#2014");
            StringBuilder sb = new StringBuilder();
            String str = c4111c.f15275a;
            if (str.startsWith("http")) {
                sb.append(str);
            } else {
                sb.append(str);
            }
            sb.append("?chk=");
            sb.append(m12518a.substring(m12518a.length() - 8));
            sb.append("&vno=");
            sb.append(valueOf);
            sb.append("&uuid=");
            sb.append(c4111c.f15277c);
            sb.append("&app=");
            sb.append(c4111c.f15276b);
            sb.append("&zip=gzip");
            String sb2 = sb.toString();
            int i = 0;
            byte[] bArr = new byte[0];
            int i2 = c4094b.f15256a.f15251c;
            if (i2 == 0) {
                bArr = c4094b.f15258c;
                i = bArr.length;
            } else if (1 == i2) {
                bArr = C4124b.m12541a(c4094b.f15259d.getPath());
                i = bArr.length;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/x-www-form-urlencoded");
            hashMap.put("Content-Length", String.valueOf(i));
            C4129d m12524a = new C4129d(sb2).m12524a(hashMap);
            m12524a.f15309a.f15303c = bArr;
            httpResponse = m12524a.m12527a().m12528b();
            m12588a(httpResponse);
        } catch (Throwable th) {
            if (0 == 0) {
                httpResponse = new HttpResponse();
            }
            Log.m12574e("efs.wa.send", "get file size error", th);
        }
        if (!httpResponse.succ) {
            Log.m12571i("efs.base", "wa upload fail, resp is " + httpResponse.toString());
            return httpResponse;
        }
        Log.m12571i("efs.base", "wa upload succ, " + httpResponse.toString());
        C4124b.m12540b(c4094b.f15259d);
        return httpResponse;
    }
}
