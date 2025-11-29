package com.duoduo.mobads.toutiao;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: TTAdConfig.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f4075a;

    /* renamed from: b  reason: collision with root package name */
    private String f4076b;

    /* renamed from: c  reason: collision with root package name */
    private Boolean f4077c;

    /* renamed from: d  reason: collision with root package name */
    private Integer f4078d;

    /* renamed from: e  reason: collision with root package name */
    private Integer f4079e;

    /* renamed from: f  reason: collision with root package name */
    private String f4080f;

    /* renamed from: g  reason: collision with root package name */
    private String f4081g;

    /* renamed from: h  reason: collision with root package name */
    private Integer f4082h;

    /* renamed from: i  reason: collision with root package name */
    private Boolean f4083i;

    /* renamed from: j  reason: collision with root package name */
    private Boolean f4084j;

    /* renamed from: k  reason: collision with root package name */
    private Boolean f4085k;
    private ITTGlobalAppDownloadListener l;
    private int[] m;

    /* renamed from: ٌٌٌٌٌٌٍٍٍَِِّّْْْْٟٟٖٖٕٟٖٟٔ٘ٛٞ٘ٙٞٗٛٓٛٛٞٛ  reason: not valid java name and contains not printable characters */
    private static String m3091(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 51633));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 19513));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21383));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌََُِِّّْْْٜٜٟٜٖٟٜٟٔٙٓٗٚٗٛٙٛٛٓٗٝٚٔٚٓ  reason: not valid java name and contains not printable characters */
    private static int m3092(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-616836674);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public Integer a() {
        return this.f4079e;
    }

    public String b() {
        return this.f4075a;
    }

    public String c() {
        return this.f4081g;
    }

    public int[] d() {
        return this.m;
    }

    public ITTGlobalAppDownloadListener e() {
        return this.l;
    }

    public Integer f() {
        return this.f4078d;
    }

    public String g() {
        return this.f4080f;
    }

    public String h() {
        return this.f4076b;
    }

    public Integer i() {
        return this.f4082h;
    }

    public Boolean j() {
        return this.f4085k;
    }

    public Boolean k() {
        return this.f4083i;
    }

    public Boolean l() {
        return this.f4077c;
    }

    public Boolean m() {
        return this.f4084j;
    }

    public a n() {
        this.f4084j = Boolean.TRUE;
        return this;
    }

    public a a(String str) {
        this.f4075a = str;
        return this;
    }

    public a b(int i2) {
        this.f4078d = Integer.valueOf(i2);
        return this;
    }

    public a c(boolean z) {
        this.f4077c = new Boolean(z);
        return this;
    }

    public a d(String str) {
        this.f4076b = str;
        return this;
    }

    public a a(int i2) {
        this.f4079e = Integer.valueOf(i2);
        return this;
    }

    public a b(String str) {
        this.f4081g = str;
        return this;
    }

    public a c(String str) {
        this.f4080f = str;
        return this;
    }

    public a a(boolean z) {
        this.f4085k = new Boolean(z);
        return this;
    }

    public a b(boolean z) {
        this.f4083i = new Boolean(z);
        return this;
    }

    public a c(int i2) {
        this.f4082h = Integer.valueOf(i2);
        return this;
    }

    public a a(ITTGlobalAppDownloadListener iTTGlobalAppDownloadListener) {
        this.l = iTTGlobalAppDownloadListener;
        return this;
    }

    public a a(int... iArr) {
        this.m = iArr;
        return this;
    }
}
