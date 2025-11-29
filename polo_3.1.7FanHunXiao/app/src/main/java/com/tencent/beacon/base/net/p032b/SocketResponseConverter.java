package com.tencent.beacon.base.net.p032b;

import com.tencent.beacon.base.net.p033c.NetUtils;
import com.tencent.beacon.pack.JceInputStream;
import com.tencent.beacon.pack.SocketResponsePackage;

/* renamed from: com.tencent.beacon.base.net.b.e */
/* loaded from: classes2.dex */
public final class SocketResponseConverter implements Converter<byte[], SocketResponsePackage> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public SocketResponsePackage mo12671a(byte[] bArr) {
        SocketResponsePackage socketResponsePackage = new SocketResponsePackage();
        socketResponsePackage.readFrom(new JceInputStream(bArr));
        NetUtils.m12773c(socketResponsePackage.header);
        return socketResponsePackage;
    }
}
