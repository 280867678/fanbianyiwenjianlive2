package tencent.p478ok;

import android.util.Base64;
import android.util.Log;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import tencent.p127dc.C1526e0;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.HttpUrl;
import tencent.p332jt.Interceptor;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;
import tencent.p633tk.ReGou_AESUtils;
import tencent.p633tk.ReGou_MD5Utils;
import tencent.p703vs.C5964j;
import tencent.p704vt.C5969f;

/* renamed from: tencent.ok.o */
/* loaded from: classes.dex */
public class ReGouRequestInterceptor implements Interceptor {
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        String str;
        HashMap hashMap = new HashMap();
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        Request d0Var = fVar.f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        aVar2.f12106c.m7594e("user-agent");
        aVar2.f12106c.m7598a("User-Agent", C1526e0.f7563f);
        if (!C1526e0.f7560c.isEmpty()) {
            HttpUrl wVar = d0Var.f12098a;
            Objects.requireNonNull(wVar);
            try {
                if (!new URL(wVar.f12298i).toString().contains("/active/v2")) {
                    Log.d("ReGouDSPVideoFragment", C1526e0.f7560c);
                    hashMap.put("K-Access-Token", C1526e0.f7560c);
                }
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            }
        }
        AbstractC2790h0 h0Var = d0Var.f12101d;
        String str2 = null;
        if (!(h0Var == null || h0Var.mo7566b() == null || h0Var.mo7566b().f12310b.contains("multipart"))) {
            C5969f fVar2 = new C5969f();
            h0Var.mo7565e(fVar2);
            if (fVar2.f22791b > 0) {
                String q0 = fVar2.m2121q0();
                byte[] bArr = ReGou_AESUtils.f20830a;
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(ReGou_AESUtils.f20830a, "AES");
                    Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
                    cipher.init(1, secretKeySpec);
                    str = Base64.encodeToString(cipher.doFinal(q0.getBytes()), 0);
                } catch (Exception unused) {
                    str = null;
                }
                String replaceAll = str.replaceAll("\r|\n", "");
                aVar2.m7659d("POST", AbstractC2790h0.m7646c(h0Var.mo7566b(), replaceAll));
                C5964j.m2153e(replaceAll, "requestParam");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("content-type", "application/json");
                String str3 = C1526e0.f7561d;
                C5964j.m2154d(str3, "DEVICE_ID");
                linkedHashMap.put("K-Device-Id", str3);
                String str4 = C1526e0.f7559b;
                C5964j.m2154d(str4, "VERSION");
                linkedHashMap.put("K-Client-Version", str4);
                String str5 = C1526e0.f7562e;
                C5964j.m2154d(str5, "DEVICE_INFO");
                linkedHashMap.put("K-Client-Agent", str5);
                String upperCase = new StringBuffer(C1526e0.f7561d).reverse().toString().toUpperCase();
                String lowerCase = ReGou_MD5Utils.m3297a("Sm013sZnZUnEcot7dwCSV0PdM3BMRb97" + upperCase + ReGou_MD5Utils.m3297a(upperCase)).toLowerCase();
                C5964j.m2154d(lowerCase, "generateKActiveKey(AppConst.ReGouConfig.DEVICE_ID)");
                linkedHashMap.put("K-Active-Check", lowerCase);
                String valueOf = String.valueOf(System.currentTimeMillis());
                linkedHashMap.put("K-Timestamp", valueOf);
                String uuid = UUID.randomUUID().toString();
                C5964j.m2154d(uuid, "randomUUID().toString()");
                linkedHashMap.put("K-Nonce", uuid);
                String a = ReGou_MD5Utils.m3297a(C1526e0.f7561d + replaceAll + uuid + valueOf + "ztPWQMxezICN5yg37M4NI5a8bQKeU3CcVfCfudruoFIme1beWn2EbhHosn5R2sIj");
                C5964j.m2154d(a, "signature");
                linkedHashMap.put("K-Signature", a);
                hashMap.putAll(linkedHashMap);
            }
        }
        if (hashMap.size() > 0) {
            for (String str6 : hashMap.keySet()) {
                if (hashMap.get(str6) != null) {
                    aVar2.f12106c.m7598a(str6, (String) hashMap.get(str6));
                }
            }
        }
        C2793i0 b = fVar.m6687b(aVar2.m7662a(), fVar.f15036b, fVar.f15037c);
        AbstractC2797k0 k0Var = b.f12177g;
        String W = k0Var.m7634W();
        byte[] bArr2 = ReGou_AESUtils.f20830a;
        try {
            SecretKeySpec secretKeySpec2 = new SecretKeySpec(ReGou_AESUtils.f20830a, "AES");
            Cipher cipher2 = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher2.init(2, secretKeySpec2);
            str2 = new String(cipher2.doFinal(Base64.decode(W, 0)));
        } catch (Exception unused2) {
        }
        AbstractC2797k0 S = AbstractC2797k0.m7635S(k0Var.mo5351Q(), str2);
        k0Var.close();
        C2793i0.C2794a aVar3 = new C2793i0.C2794a(b);
        aVar3.f12191g = S;
        return aVar3.m7641a();
    }
}
