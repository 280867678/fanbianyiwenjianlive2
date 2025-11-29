package tencent.p251ha;

import tencent.p188f9.C1941i;

/* renamed from: tencent.ha.g */
/* loaded from: classes.dex */
public class FirebaseInstallationsException extends C1941i {
    private final EnumC2247a status;

    /* compiled from: FirebaseInstallationsException.java */
    /* renamed from: tencent.ha.g$a */
    /* loaded from: classes.dex */
    public enum EnumC2247a {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public FirebaseInstallationsException(EnumC2247a aVar) {
        this.status = aVar;
    }

    public FirebaseInstallationsException(String str, EnumC2247a aVar) {
        super(str);
        this.status = aVar;
    }
}
