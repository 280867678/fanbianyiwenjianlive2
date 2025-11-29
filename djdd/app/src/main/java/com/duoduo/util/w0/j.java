package com.duoduo.util.w0;

import com.pgl.sys.ces.out.ISdkLite;
import g.d0;
import h.c;
import h.d;
import h.h;
import h.p;
import h.x;
import java.io.IOException;

/* compiled from: ProgressRequestBody.java */
/* loaded from: classes.dex */
public class j extends d0 {

    /* renamed from: a  reason: collision with root package name */
    private final d0 f5073a;

    /* renamed from: b  reason: collision with root package name */
    private final i f5074b;

    /* renamed from: c  reason: collision with root package name */
    private d f5075c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProgressRequestBody.java */
    /* loaded from: classes.dex */
    public class a extends h {

        /* renamed from: b  reason: collision with root package name */
        long f5076b = 0;

        /* renamed from: c  reason: collision with root package name */
        long f5077c = 0;

        a(x xVar) {
            super(xVar);
        }

        /* renamed from: ًٌٍٍَُِِِّّّْْٜٟٖٕٕٕٓٚٙ٘ٗ٘ٙ٘ٙ٘ٓٞٞٛ٘ٝٚٙٞٝ  reason: not valid java name and contains not printable characters */
        private static String m4177(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 39683));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 19605));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 56061));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍٍُُُُِِِِْٟٟٖٜٖٜٟٕٝٝٙٚٚ٘ٞٛٚٞٗٗٗٚ٘٘ٗٝٚ  reason: not valid java name and contains not printable characters */
        private static int m4178(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1269569694;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // h.h, h.x
        public void b(c cVar, long j2) throws IOException {
            super.b(cVar, j2);
            if (this.f5077c == 0) {
                this.f5077c = j.this.a();
            }
            this.f5076b += j2;
            if (j.this.f5074b != null) {
                i iVar = j.this.f5074b;
                long j3 = this.f5076b;
                long j4 = this.f5077c;
                iVar.a(j3, j4, j3 == j4);
            }
        }
    }

    public j(d0 d0Var, i iVar) {
        this.f5073a = d0Var;
        this.f5074b = iVar;
    }

    /* renamed from: ًًٌٌٌٌٍَََِِّّّٟٖٜٜٜٜٜٟٟٜٙ٘٘ٚٝٙٓٗٓٗٔٓٗ٘ٙ  reason: not valid java name and contains not printable characters */
    private static int m4175(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1082591157;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍٍٍََِِّّْٖٟٕٟٟٜٗ٘ٞٚٓٗٗٛٓٓٙٝٙٛ٘ٝٝٓٝٛٓ  reason: not valid java name and contains not printable characters */
    private static String m4176(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33132));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 42074));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 41512));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // g.d0
    public g.x b() {
        return this.f5073a.b();
    }

    @Override // g.d0
    public long a() throws IOException {
        return this.f5073a.a();
    }

    @Override // g.d0
    public void a(d dVar) throws IOException {
        if (this.f5075c == null) {
            this.f5075c = p.a(a((x) dVar));
        }
        this.f5073a.a(this.f5075c);
        this.f5075c.flush();
    }

    private x a(x xVar) {
        return new a(xVar);
    }
}
