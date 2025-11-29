package com.jg.bh.c;

import com.github.mjdev.libaums.g.c;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private String f5405a = null;

    /* renamed from: b  reason: collision with root package name */
    private int f5406b = c.TRANSFER_TIMEOUT;

    /* renamed from: c  reason: collision with root package name */
    private int f5407c = c.TRANSFER_TIMEOUT;

    /* renamed from: d  reason: collision with root package name */
    private Map<String, String> f5408d = null;

    /* renamed from: e  reason: collision with root package name */
    private String f5409e = null;

    /* renamed from: f  reason: collision with root package name */
    private a f5410f;

    /* renamed from: ًًٍُُِْٖٖٜٜٜٟٜٖٖٖٕٙٙٝٛٗٚٞٛ٘ٚ٘ٞٓٝٗٙٓٙٛ٘ٓٛ  reason: not valid java name and contains not printable characters */
    private static String m4435(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61428));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48028));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20769));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍٍُِّّّْٖٖٜٕٕٖٖٜٟٟٕٓٛٔٝٚٞ٘ٙٚٓٓٗٞٛٙ  reason: not valid java name and contains not printable characters */
    private static int m4436(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-465281276);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public b() {
        this.f5410f = null;
        if (this.f5410f == null) {
            this.f5410f = new a((byte) 0);
        }
    }

    public final b a(String str) {
        this.f5405a = str;
        return this;
    }

    public final b a(String str, String str2) {
        if (this.f5408d == null) {
            this.f5408d = new HashMap();
        }
        this.f5408d.put(str, str2);
        return this;
    }

    public final b b(String str) {
        this.f5409e = str;
        return this;
    }

    public final a a() {
        a.a(this.f5410f, this.f5405a);
        a.a(this.f5410f, this.f5406b);
        a.b(this.f5410f, this.f5407c);
        a.b(this.f5410f, this.f5409e);
        a.a(this.f5410f, this.f5408d);
        return this.f5410f;
    }

    public final String toString() {
        return m4435("\uef81믮免ￂ").intern() + this.f5405a + m4435("\uefd4믾兎ﾛ\uef8d뮡").intern() + this.f5409e + m4435("\uefd4믴兄ﾞ\uef90믹兓ﾌ\uefc9").intern() + this.f5408d;
    }
}
