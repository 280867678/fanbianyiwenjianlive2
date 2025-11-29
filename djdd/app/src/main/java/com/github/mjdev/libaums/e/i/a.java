package com.github.mjdev.libaums.e.i;

import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: ClusterChain.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: f  reason: collision with root package name */
    private static final String f5210f = "a";

    /* renamed from: a  reason: collision with root package name */
    private com.github.mjdev.libaums.d.a f5211a;

    /* renamed from: b  reason: collision with root package name */
    private b f5212b;

    /* renamed from: c  reason: collision with root package name */
    private Long[] f5213c;

    /* renamed from: d  reason: collision with root package name */
    private long f5214d;

    /* renamed from: e  reason: collision with root package name */
    private long f5215e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(long j2, com.github.mjdev.libaums.d.a aVar, b bVar, c cVar) throws IOException {
        Log.d(f5210f, m4265("颅\uea4b煠ﾋ飬\uea44焩ﾜ颠\uea50煺ﾋ颩\uea57焩ﾜ颤\uea44煠ﾑ飠\uea05煻ﾚ颭\uea41煠ﾑ颫\uea05煯ﾍ颣\uea48焩ﾹ颍\uea71").intern());
        this.f5212b = bVar;
        this.f5211a = aVar;
        this.f5213c = bVar.a(j2);
        this.f5214d = cVar.a();
        this.f5215e = cVar.c();
        Log.d(f5210f, m4265("颊\uea4c照ﾖ颿\uea4d煬ﾛ飬\uea4c照ﾖ颸\uea05煦ﾙ飬\uea44焩ﾜ颠\uea50煺ﾋ颩\uea57焩ﾜ颤\uea44煠ﾑ").intern());
    }

    /* renamed from: ًٌٌٌٌٍٍٍُُِِِِْْٖٟٖٜٕٝٞٗٝٓٝٙٝٞٓٝٛٛٙٞ٘٘ٞٔ  reason: not valid java name and contains not printable characters */
    private static String m4265(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 39116));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 59941));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 28937));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌُُُِِِِِّّْْٖٟٕٕٖٕٛٓٙٙٝٞ٘ٔ٘ٗٓ٘ٛٗٝٓٓٚ  reason: not valid java name and contains not printable characters */
    private static int m4266(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2129203547);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j2, ByteBuffer byteBuffer) throws IOException {
        int remaining = byteBuffer.remaining();
        long j3 = this.f5214d;
        int i2 = (int) (j2 / j3);
        if (j2 % j3 != 0) {
            int i3 = (int) (j2 % j3);
            int min = Math.min(remaining, (int) (j3 - i3));
            byteBuffer.limit(byteBuffer.position() + min);
            this.f5211a.a(a(this.f5213c[i2].longValue(), i3), byteBuffer);
            i2++;
            remaining -= min;
        }
        while (remaining > 0) {
            int min2 = (int) Math.min(this.f5214d, remaining);
            byteBuffer.limit(byteBuffer.position() + min2);
            this.f5211a.a(a(this.f5213c[i2].longValue(), 0), byteBuffer);
            i2++;
            remaining -= min2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(long j2, ByteBuffer byteBuffer) throws IOException {
        int remaining = byteBuffer.remaining();
        long j3 = this.f5214d;
        int i2 = (int) (j2 / j3);
        if (j2 % j3 != 0) {
            int i3 = (int) (j2 % j3);
            int min = Math.min(remaining, (int) (j3 - i3));
            byteBuffer.limit(byteBuffer.position() + min);
            this.f5211a.b(a(this.f5213c[i2].longValue(), i3), byteBuffer);
            i2++;
            remaining -= min;
        }
        while (remaining > 0) {
            int min2 = (int) Math.min(this.f5214d, remaining);
            byteBuffer.limit(byteBuffer.position() + min2);
            this.f5211a.b(a(this.f5213c[i2].longValue(), 0), byteBuffer);
            i2++;
            remaining -= min2;
        }
    }

    private long a(long j2, int i2) {
        return this.f5215e + i2 + ((j2 - 2) * this.f5214d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long b() {
        return this.f5213c.length * this.f5214d;
    }

    void a(int i2) throws IOException {
        int a2 = a();
        if (i2 != a2) {
            if (i2 > a2) {
                Log.d(f5210f, m4265("颫\uea57煦ﾈ飬\uea46煡ﾞ颥\uea4b").intern());
                this.f5213c = this.f5212b.a(this.f5213c, i2 - a2);
                return;
            }
            Log.d(f5210f, m4265("颿\uea4d煻ﾖ颢\uea4e焩ﾜ颤\uea44煠ﾑ").intern());
            this.f5213c = this.f5212b.b(this.f5213c, a2 - i2);
        }
    }

    int a() {
        return this.f5213c.length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j2) throws IOException {
        long j3 = this.f5214d;
        a((int) (((j2 + j3) - 1) / j3));
    }
}
