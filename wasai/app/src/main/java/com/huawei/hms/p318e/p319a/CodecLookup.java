package com.huawei.hms.p318e.p319a;

/* renamed from: com.huawei.hms.e.a.e */
/* loaded from: classes.dex */
public final class CodecLookup {
    /* renamed from: a */
    public static MessageCodec m9034a(int i) {
        if (i == 2) {
            return new MessageCodecV2();
        }
        return new MessageCodec();
    }
}
