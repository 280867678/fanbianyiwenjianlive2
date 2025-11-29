package com;

import arm.ag;
import arm.ia;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: ۢۖۢۢۢۢۖۢۖۖۢۢۖۢۖۖۖۢۢۖۢۖۖۖۢۖۢۢۖۢ */
/* renamed from: com.gs */
/* loaded from: classes6.dex */
public class C7490gs implements ag.b<ia.b> {
    public C7490gs(C7492gu guVar) {
    }

    /* renamed from: a */
    public Object m45068a() {
        try {
            return new C7491gt(MessageDigest.getInstance(CommonUtils.f55851b));
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
