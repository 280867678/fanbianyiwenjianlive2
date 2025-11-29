package com.uuzuche.lib_zxing.p434a;

import android.graphics.Bitmap;
import com.google.zxing.AbstractC7100e;

/* renamed from: com.uuzuche.lib_zxing.a.b */
/* loaded from: classes5.dex */
public class C16558b extends AbstractC7100e {

    /* renamed from: a */
    private byte[] f51987a;

    public C16558b(Bitmap bitmap) {
        super(bitmap.getWidth(), bitmap.getHeight());
        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
        this.f51987a = new byte[bitmap.getWidth() * bitmap.getHeight()];
        bitmap.getPixels(iArr, 0, m46565g(), 0, 0, m46565g(), m46564h());
        for (int i = 0; i < iArr.length; i++) {
            this.f51987a[i] = (byte) iArr[i];
        }
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: a */
    public byte[] mo22357a() {
        return this.f51987a;
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: a */
    public byte[] mo22356a(int i, byte[] bArr) {
        System.arraycopy(this.f51987a, i * m46565g(), bArr, 0, m46565g());
        return bArr;
    }
}
