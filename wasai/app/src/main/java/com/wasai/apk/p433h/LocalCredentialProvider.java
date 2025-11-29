package com.wasai.apk.p433h;

import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.utils.StringUtils;
import com.tencent.qcloud.core.auth.BasicLifecycleCredentialProvider;
import com.tencent.qcloud.core.auth.BasicQCloudCredentials;
import com.tencent.qcloud.core.auth.QCloudLifecycleCredentials;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.wasai.apk.h.a */
/* loaded from: classes2.dex */
public class LocalCredentialProvider extends BasicLifecycleCredentialProvider {

    /* renamed from: a */
    private String f22993a;

    /* renamed from: b */
    private long f22994b;

    /* renamed from: c */
    private String f22995c;

    public LocalCredentialProvider(String str, String str2, long j) {
        this.f22995c = str;
        this.f22993a = str2;
        this.f22994b = j;
    }

    @Override // com.tencent.qcloud.core.auth.BasicLifecycleCredentialProvider
    public QCloudLifecycleCredentials fetchNewCredentials() throws CosXmlClientException {
        long currentTimeMillis;
        String str = (System.currentTimeMillis() / 1000) + ";" + (this.f22994b + currentTimeMillis);
        return new BasicQCloudCredentials(this.f22995c, m3979a(this.f22993a, str), str);
    }

    /* renamed from: a */
    private String m3979a(String str, String str2) {
        try {
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        if (str != null) {
            if (str2 == null) {
                throw new IllegalArgumentException("qKeyTime is null");
            }
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes("utf-8"), "HmacSHA1");
                Mac instance = Mac.getInstance("HmacSHA1");
                instance.init(secretKeySpec);
                return StringUtils.toHexString(instance.doFinal(str2.getBytes("utf-8")));
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        } else {
            throw new IllegalArgumentException("secretKey is null");
        }
    }
}
