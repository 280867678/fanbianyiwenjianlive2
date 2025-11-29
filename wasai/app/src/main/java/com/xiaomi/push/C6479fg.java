package com.xiaomi.push;

import java.nio.ByteBuffer;

/* renamed from: com.xiaomi.push.fg */
/* loaded from: classes2.dex */
public final class C6479fg extends C6469fa {
    public C6479fg() {
        m1929a("PING", (String) null);
        m1931a("0");
        m1934a(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xiaomi.push.C6469fa
    /* renamed from: a */
    public ByteBuffer mo1893a(ByteBuffer byteBuffer) {
        return m1939a().length == 0 ? byteBuffer : super.mo1893a(byteBuffer);
    }

    @Override // com.xiaomi.push.C6469fa
    /* renamed from: c */
    public int mo1892c() {
        if (m1939a().length == 0) {
            return 0;
        }
        return super.mo1892c();
    }
}
