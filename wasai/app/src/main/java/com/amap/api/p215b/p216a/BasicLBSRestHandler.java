package com.amap.api.p215b.p216a;

import android.content.Context;
import com.amap.api.p215b.p219d.ServiceSettings;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.amap.api.b.a.g */
/* loaded from: classes.dex */
public abstract class BasicLBSRestHandler<T, V> extends BasicHandler<T, V> {
    @Override // com.amap.api.p215b.p216a.BasicHandler, com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: d */
    public Map<String, String> mo13249d() {
        return null;
    }

    @Override // com.amap.api.p215b.p216a.BasicHandler
    /* renamed from: f */
    protected V mo13247f() {
        return null;
    }

    /* renamed from: g */
    protected abstract String mo13246g();

    public BasicLBSRestHandler(Context context, T t) {
        super(context, t);
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: h */
    public byte[] mo13245h() {
        try {
            StringBuffer stringBuffer = new StringBuffer(mo13246g());
            stringBuffer.append("&language=");
            stringBuffer.append(ServiceSettings.m13005c().m13004d());
            String stringBuffer2 = stringBuffer.toString();
            String b = m13251b(stringBuffer2);
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(stringBuffer2);
            String a = C2354l.m13208a();
            stringBuffer3.append("&ts=" + a);
            stringBuffer3.append("&scode=" + C2354l.m13204a(this.f10949d, a, b));
            return stringBuffer3.toString().getBytes("utf-8");
        } catch (Throwable th) {
            C2325co.m13318a(th, "ProtocalHandler", "getEntity");
            return null;
        }
    }

    @Override // com.amap.api.p215b.p216a.BasicHandler, com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: e */
    public Map<String, String> mo13212e() {
        HashMap hashMap = new HashMap();
        hashMap.put(HttpConstants.Header.CONTENT_TYPE, HttpConstants.ContentType.X_WWW_FORM_URLENCODED);
        hashMap.put("Accept-Encoding", "gzip");
        hashMap.put(HttpConstants.Header.USER_AGENT, "AMAP SDK Android Search 6.5.0");
        hashMap.put("X-INFO", C2354l.m13207a(this.f10949d));
        hashMap.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "6.5.0", "sea"));
        hashMap.put("logversion", "2.1");
        return hashMap;
    }

    /* renamed from: b */
    public String m13251b(String str) {
        String[] split = str.split(ContainerUtils.FIELD_DELIMITER);
        Arrays.sort(split);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : split) {
            stringBuffer.append(m13248d(str2));
            stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
        }
        String stringBuffer2 = stringBuffer.toString();
        return stringBuffer2.length() > 1 ? (String) stringBuffer2.subSequence(0, stringBuffer2.length() - 1) : str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public String m13250c(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLEncoder.encode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            C2325co.m13318a(e, "ProtocalHandler", "strEncoderUnsupportedEncodingException");
            return "";
        } catch (Exception e2) {
            C2325co.m13318a(e2, "ProtocalHandler", "strEncoderException");
            return "";
        }
    }

    /* renamed from: d */
    protected String m13248d(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            C2325co.m13318a(e, "ProtocalHandler", "strReEncoder");
            return "";
        } catch (Exception e2) {
            C2325co.m13318a(e2, "ProtocalHandler", "strReEncoderException");
            return "";
        }
    }
}
