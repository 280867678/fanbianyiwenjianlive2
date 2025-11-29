package com.tencent.open.utils;

import com.tencent.imsdk.TIMImageElem;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.utils.m */
/* loaded from: classes.dex */
public final class C4247m implements Cloneable {

    /* renamed from: a */
    private int f19027a;

    public C4247m(byte[] bArr) {
        this(bArr, 0);
    }

    public C4247m(byte[] bArr, int i) {
        this.f19027a = (bArr[i + 1] << 8) & 65280;
        this.f19027a += bArr[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
    }

    public C4247m(int i) {
        this.f19027a = i;
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof C4247m) && this.f19027a == ((C4247m) obj).m5431b();
    }

    /* renamed from: a */
    public byte[] m5432a() {
        int i = this.f19027a;
        return new byte[]{(byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN), (byte) ((i & 65280) >> 8)};
    }

    /* renamed from: b */
    public int m5431b() {
        return this.f19027a;
    }

    public int hashCode() {
        return this.f19027a;
    }
}
