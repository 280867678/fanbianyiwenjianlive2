package com.github.mjdev.libaums.e.i;

import android.util.Log;
import com.github.mjdev.libaums.d.a;
import com.github.mjdev.libaums.e.b;
import com.github.mjdev.libaums.e.e;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: Fat32FileSystem.java */
/* loaded from: classes.dex */
public class d implements b {

    /* renamed from: e  reason: collision with root package name */
    private static final String f5233e = "d";

    /* renamed from: a  reason: collision with root package name */
    private c f5234a;

    /* renamed from: b  reason: collision with root package name */
    private b f5235b;

    /* renamed from: c  reason: collision with root package name */
    private j f5236c;

    /* renamed from: d  reason: collision with root package name */
    private f f5237d;

    private d(a aVar, ByteBuffer byteBuffer) throws IOException {
        this.f5234a = c.a(byteBuffer);
        this.f5236c = j.a(aVar, this.f5234a.e() * this.f5234a.b());
        this.f5235b = new b(aVar, this.f5234a, this.f5236c);
        this.f5237d = f.a(aVar, this.f5235b, this.f5234a);
        Log.d(f5233e, this.f5234a.toString());
    }

    public static d a(a aVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(e.a.a.c.b.FILTER_TYPE_OVERLAPPING);
        aVar.a(0L, allocate);
        allocate.flip();
        if (((char) allocate.get(82)) == 'F' && ((char) allocate.get(83)) == 'A' && ((char) allocate.get(84)) == 'T' && ((char) allocate.get(85)) == '3' && ((char) allocate.get(86)) == '2' && ((char) allocate.get(87)) == ' ' && ((char) allocate.get(88)) == ' ' && ((char) allocate.get(89)) == ' ') {
            return new d(aVar, allocate);
        }
        return null;
    }

    /* renamed from: ًٍٍَُُُُِْْْْٟٕٕٜٜٖٟٜٕٞٚٚٞٓٝ٘٘ٙ٘ٔٛ٘ٝٛٝٞٓ  reason: not valid java name and contains not printable characters */
    private static String m4271(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 25442));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 16802));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22880));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍٍٍٍََََُُُُِِّّْٟٟٞٓ٘ٓ٘ٓٔٗٝٗٓٓٝٞٔٛٙٝٝ  reason: not valid java name and contains not printable characters */
    private static int m4272(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1996311422);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.github.mjdev.libaums.e.b
    public int a() {
        return 2;
    }

    @Override // com.github.mjdev.libaums.e.b
    public long b() {
        return f() - c();
    }

    @Override // com.github.mjdev.libaums.e.b
    public long c() {
        return this.f5236c.a() * this.f5234a.a();
    }

    @Override // com.github.mjdev.libaums.e.b
    public e d() {
        return this.f5237d;
    }

    @Override // com.github.mjdev.libaums.e.b
    public String e() {
        String a2 = this.f5237d.a();
        return a2 == null ? this.f5234a.l() : a2;
    }

    @Override // com.github.mjdev.libaums.e.b
    public long f() {
        return this.f5234a.j() * this.f5234a.b();
    }

    @Override // com.github.mjdev.libaums.e.b
    public int g() {
        return this.f5234a.a();
    }
}
