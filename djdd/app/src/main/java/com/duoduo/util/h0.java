package com.duoduo.util;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: StartAdConfig.java */
/* loaded from: classes.dex */
public class h0 {

    /* renamed from: k  reason: collision with root package name */
    private static final String f4822k = "StartAdConfig";

    /* renamed from: a  reason: collision with root package name */
    private String f4823a;

    /* renamed from: b  reason: collision with root package name */
    private String f4824b;

    /* renamed from: c  reason: collision with root package name */
    private long f4825c;

    /* renamed from: d  reason: collision with root package name */
    private String f4826d;

    /* renamed from: e  reason: collision with root package name */
    private String f4827e;

    /* renamed from: f  reason: collision with root package name */
    private String f4828f;

    /* renamed from: g  reason: collision with root package name */
    private int f4829g;

    /* renamed from: h  reason: collision with root package name */
    private String f4830h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f4831i;

    /* renamed from: j  reason: collision with root package name */
    private int f4832j;

    public h0(String str) {
        this.f4830h = str;
        if (k0.e(str) || m3944("Ǖ\uf1ac쵧ﾓ").intern() == str) {
            this.f4831i = false;
        } else {
            this.f4831i = j();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: JSONException -> 0x0184
        	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
        */
    private synchronized boolean j() {
        /*
            Method dump skipped, instructions count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.h0.j():boolean");
    }

    /* renamed from: ًًٌٌٌٍٍٍَُُُِّّْٜٜٟٕٟٗٔٙٓٓٙٔ٘ٛٔٗٗٗٝٙٛٙٔٗ  reason: not valid java name and contains not printable characters */
    private static int m3943(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1799594133;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍٍَُِِّّّْْٕٕٖٜٖٟٜٕٕٚٓ٘ٛ٘ٙٗ٘ٗٗٛٔٓٔٔ  reason: not valid java name and contains not printable characters */
    private static String m3944(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 443));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61913));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 52491));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public boolean a() {
        return this.f4831i;
    }

    public int b() {
        int i2 = this.f4829g;
        if (i2 > 5) {
            i2 = 5;
        }
        if (i2 < 1) {
            return 1;
        }
        return i2;
    }

    public String c() {
        return this.f4828f;
    }

    public String d() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4827e);
        if (!k0.e(this.f4827e)) {
            if (this.f4827e.contains(m3944("Ƅ").intern())) {
                sb.append(m3944("Ɲ\uf1bd쵮ﾉǒ\uf1ba쵮ﾠǒ\uf1bd촶").intern());
            } else {
                sb.append(m3944("Ƅ\uf1bd쵮ﾉǒ\uf1ba쵮ﾠǒ\uf1bd촶").intern());
            }
            sb.append(h.DEVICE_ID);
        }
        return sb.toString();
    }

    public String e() {
        return this.f4824b;
    }

    public String f() {
        return this.f4826d;
    }

    public String g() {
        return this.f4823a;
    }

    public long h() {
        return this.f4825c;
    }

    public boolean i() {
        return this.f4832j == 1;
    }
}
