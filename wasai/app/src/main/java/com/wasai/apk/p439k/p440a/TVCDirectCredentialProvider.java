package com.wasai.apk.p439k.p440a;

import com.tencent.qcloud.core.auth.BasicLifecycleCredentialProvider;
import com.tencent.qcloud.core.auth.QCloudLifecycleCredentials;
import com.tencent.qcloud.core.auth.SessionQCloudCredentials;
import com.tencent.qcloud.core.common.QCloudClientException;

/* renamed from: com.wasai.apk.k.a.d */
/* loaded from: classes2.dex */
public class TVCDirectCredentialProvider extends BasicLifecycleCredentialProvider {

    /* renamed from: a */
    private String f23163a;

    /* renamed from: b */
    private String f23164b;

    /* renamed from: c */
    private String f23165c;

    /* renamed from: d */
    private long f23166d;

    /* renamed from: e */
    private long f23167e;

    public TVCDirectCredentialProvider(String str, String str2, String str3, long j, long j2) {
        this.f23163a = str;
        this.f23164b = str2;
        this.f23165c = str3;
        this.f23167e = j;
        this.f23166d = j2;
    }

    @Override // com.tencent.qcloud.core.auth.BasicLifecycleCredentialProvider
    protected QCloudLifecycleCredentials fetchNewCredentials() throws QCloudClientException {
        return new SessionQCloudCredentials(this.f23163a, this.f23164b, this.f23165c, this.f23167e, this.f23166d);
    }
}
