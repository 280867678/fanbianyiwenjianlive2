package com.google.zxing.qrcode.decoder;

import com.google.zxing.l;

/* compiled from: QRCodeDecoderMetaData.java */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f7531a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(boolean z) {
        this.f7531a = z;
    }

    public boolean a() {
        return this.f7531a;
    }

    public void a(l[] lVarArr) {
        if (this.f7531a && lVarArr != null && lVarArr.length >= 3) {
            l lVar = lVarArr[0];
            lVarArr[0] = lVarArr[2];
            lVarArr[2] = lVar;
        }
    }
}
