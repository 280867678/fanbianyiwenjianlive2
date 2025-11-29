package com.ss.android.downloadlib;

import a.b.a.g0;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.b;
import d.k.a.a.a.a.d;
import d.k.a.a.a.a.e;
import d.k.a.a.a.a.f;
import d.k.a.a.a.a.i;
import d.k.a.a.a.b;
import d.k.a.a.a.d.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DownloadConfigureImpl.java */
/* loaded from: classes.dex */
public class g implements b {
    /* renamed from: ًًٌٌٍٍٍَُِِِّّْْٜٕٖٕٜٕٕٖٜٜٜٗٓٙٙ٘ٞٛٞٓٓ٘٘ٞ  reason: not valid java name and contains not printable characters */
    private static int m4864(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2050199399;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٍٍََِّّّّّٜٕٖٜٟٖٖٟٖٛٗٚٛٙٗٓٓٓٛ٘ٙٗٞ٘ٗ  reason: not valid java name and contains not printable characters */
    private static String m4865(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 41665));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 4751));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29886));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // d.k.a.a.a.b
    public b a(@g0 f fVar) {
        b.r.a(fVar);
        return this;
    }

    @Override // d.k.a.a.a.b
    public d.k.a.a.a.b a(@g0 d dVar) {
        b.r.a(dVar);
        return this;
    }

    @Override // d.k.a.a.a.b
    public d.k.a.a.a.b a(@g0 i iVar) {
        b.r.a(iVar);
        return this;
    }

    @Override // d.k.a.a.a.b
    public d.k.a.a.a.b a(@g0 e eVar) {
        b.r.a(eVar);
        return this;
    }

    @Override // d.k.a.a.a.b
    public d.k.a.a.a.b a(@g0 d.k.a.a.a.a.g gVar) {
        b.r.a(gVar);
        return this;
    }

    @Override // d.k.a.a.a.b
    public d.k.a.a.a.b a(@g0 a aVar) {
        b.r.a(aVar);
        return this;
    }

    @Override // d.k.a.a.a.b
    public d.k.a.a.a.b a(String str) {
        b.r.a(str);
        return this;
    }

    @Override // d.k.a.a.a.b
    public d.k.a.a.a.b a(@g0 d.k.a.a.a.a.a aVar) {
        b.r.a(aVar);
        return this;
    }
}
