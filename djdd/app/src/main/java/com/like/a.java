package com.like;

import a.b.a.p;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: Icon.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private int f5526a;

    /* renamed from: b  reason: collision with root package name */
    private int f5527b;

    /* renamed from: c  reason: collision with root package name */
    private b f5528c;

    public a(@p int i2, @p int i3, b bVar) {
        this.f5526a = i2;
        this.f5527b = i3;
        this.f5528c = bVar;
    }

    /* renamed from: ًًًٌٌٌٌٍَِِّّّْْْٕٖٕٟٟٕٙٗٛٙ٘ٗ٘٘ٙٓٝٗٙ٘ٓٙ٘  reason: not valid java name and contains not printable characters */
    private static int m4547(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-763926166);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًًٌََُِّّّْْٜٟٖٕٜٖٜٜٟٟٛٙٞٚٔٓٚ٘ٞٙ٘٘٘ٗ  reason: not valid java name and contains not printable characters */
    private static String m4548(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14756));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11468));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9418));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a(@p int i2) {
        this.f5527b = i2;
    }

    public int b() {
        return this.f5527b;
    }

    public int c() {
        return this.f5526a;
    }

    public b a() {
        return this.f5528c;
    }

    public void b(@p int i2) {
        this.f5526a = i2;
    }

    public void a(b bVar) {
        this.f5528c = bVar;
    }
}
