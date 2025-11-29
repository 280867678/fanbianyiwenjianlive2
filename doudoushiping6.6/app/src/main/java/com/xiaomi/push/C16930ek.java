package com.xiaomi.push;

import java.nio.ByteBuffer;

/* renamed from: com.xiaomi.push.ek */
/* loaded from: classes5.dex */
public final class C16930ek extends C16920ee {
    public C16930ek() {
        m20722a("PING", (String) null);
        m20723a("0");
        m20726a(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xiaomi.push.C16920ee
    /* renamed from: a */
    public ByteBuffer mo20681a(ByteBuffer byteBuffer) {
        return m20706k().length == 0 ? byteBuffer : super.mo20681a(byteBuffer);
    }

    @Override // com.xiaomi.push.C16920ee
    /* renamed from: l */
    public int mo20680l() {
        if (m20706k().length == 0) {
            return 0;
        }
        return super.mo20680l();
    }
}
