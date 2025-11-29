package com.tencent.p409mm.opensdk.diffdev.p411a;

/* renamed from: com.tencent.mm.opensdk.diffdev.a.g */
/* loaded from: classes.dex */
public enum EnumC4173g {
    UUID_EXPIRED(402),
    UUID_CANCELED(403),
    UUID_SCANED(404),
    UUID_CONFIRM(405),
    UUID_KEEP_CONNECT(408),
    UUID_ERROR(500);
    
    private int code;

    EnumC4173g(int i) {
        this.code = i;
    }

    public final int getCode() {
        return this.code;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "UUIDStatusCode:" + this.code;
    }
}
