package com.github.mjdev.libaums.e.i;

import android.util.Log;
import com.github.mjdev.libaums.d.a;
import com.pgl.sys.ces.out.ISdkLite;
import e.a.a.c.b;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: FsInfoStructure.java */
/* loaded from: classes.dex */
class j {

    /* renamed from: d  reason: collision with root package name */
    static int f5267d = -1;

    /* renamed from: e  reason: collision with root package name */
    private static int f5268e = 0;

    /* renamed from: f  reason: collision with root package name */
    private static int f5269f = 484;

    /* renamed from: g  reason: collision with root package name */
    private static int f5270g = 508;

    /* renamed from: h  reason: collision with root package name */
    private static int f5271h = 488;

    /* renamed from: i  reason: collision with root package name */
    private static int f5272i = 492;

    /* renamed from: j  reason: collision with root package name */
    private static int f5273j = 1096897106;

    /* renamed from: k  reason: collision with root package name */
    private static int f5274k = 1631679090;
    private static int l = -1437270016;
    private static final String m = "j";

    /* renamed from: a  reason: collision with root package name */
    private int f5275a;

    /* renamed from: b  reason: collision with root package name */
    private a f5276b;

    /* renamed from: c  reason: collision with root package name */
    private ByteBuffer f5277c = ByteBuffer.allocate(b.FILTER_TYPE_OVERLAPPING);

    private j(a aVar, int i2) throws IOException {
        this.f5276b = aVar;
        this.f5275a = i2;
        this.f5277c.order(ByteOrder.LITTLE_ENDIAN);
        aVar.a(i2, this.f5277c);
        this.f5277c.clear();
        if (this.f5277c.getInt(f5268e) != f5273j || this.f5277c.getInt(f5269f) != f5274k || this.f5277c.getInt(f5270g) != l) {
            throw new IOException(m4284("逵﨏핥ﾞ逰行핷\uffdf逺晴픳ﾖ進輻핼\uffdf逯凞핡ﾊ逿凞핦ﾍ逹懲").intern());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static j a(a aVar, int i2) throws IOException {
        return new j(aVar, i2);
    }

    /* renamed from: ًٌٌَُُُُِِّّْْْْٟٟٕٕٕٕٕٛٚٓٚٝٗٛٓٞٗ٘ٚٚٔٛٛٙ  reason: not valid java name and contains not printable characters */
    private static int m4283(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1495253174;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍٍٍََََََُِِِّٜٟٕٕٖٜٓٝٓٔٝٔٔٗٙ٘٘ٛٔٝٞٓ  reason: not valid java name and contains not printable characters */
    private static String m4284(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36956));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64097));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 54547));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void b(long j2) {
        this.f5277c.putInt(f5271h, (int) j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(long j2) {
        this.f5277c.putInt(f5272i, (int) j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long a() {
        return this.f5277c.getInt(f5271h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long b() {
        return this.f5277c.getInt(f5272i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() throws IOException {
        Log.d(m, m4284("逫﨓핺ﾋ逵﨏해\uffdf逨﨎픳ﾛ逹益핺ﾜ逹").intern());
        this.f5276b.b(this.f5275a, this.f5277c);
        this.f5277c.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j2) {
        long a2 = a();
        if (a2 != f5267d) {
            b(a2 - j2);
        }
    }
}
