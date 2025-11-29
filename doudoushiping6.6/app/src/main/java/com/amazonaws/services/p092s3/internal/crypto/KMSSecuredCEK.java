package com.amazonaws.services.p092s3.internal.crypto;

import java.util.Map;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.KMSSecuredCEK */
/* loaded from: classes2.dex */
final class KMSSecuredCEK extends SecuredCEK {

    /* renamed from: a */
    static final String f8533a = "kms";

    /* JADX INFO: Access modifiers changed from: package-private */
    public KMSSecuredCEK(byte[] bArr, Map<String, String> map) {
        super(bArr, f8533a, map);
    }

    /* renamed from: a */
    public static boolean m63081a(String str) {
        return f8533a.equals(str);
    }
}
