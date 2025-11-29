package com.ss.android.socialbase.downloader.downloader;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import d.k.a.d.a.g.d;
import d.k.a.d.a.g.f;
import java.util.concurrent.ExecutorService;

/* compiled from: DownloaderBuilder.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private final Context f5908a;

    /* renamed from: b  reason: collision with root package name */
    private k f5909b;

    /* renamed from: c  reason: collision with root package name */
    private l f5910c;

    /* renamed from: d  reason: collision with root package name */
    private int f5911d;

    /* renamed from: e  reason: collision with root package name */
    private i f5912e;

    /* renamed from: f  reason: collision with root package name */
    private f f5913f;

    /* renamed from: g  reason: collision with root package name */
    private d f5914g;

    /* renamed from: h  reason: collision with root package name */
    private m f5915h;

    /* renamed from: i  reason: collision with root package name */
    private ExecutorService f5916i;

    /* renamed from: j  reason: collision with root package name */
    private ExecutorService f5917j;

    /* renamed from: k  reason: collision with root package name */
    private ExecutorService f5918k;
    private int l;
    private h m;
    private boolean n;
    private q o;

    public g(Context context) {
        this.f5908a = context;
    }

    /* renamed from: ًٌٌَََُُُُِِّّّْٖٟٜٕٕٜ٘ٚٛٓٓ٘ٚٓٗٗٙٔ٘ٔٝٗٙٗ  reason: not valid java name and contains not printable characters */
    private static int m5024(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1512665371);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٍٍََُّّّْٖٟٖٕٖٕٜٙٚٓٞ٘ٙ٘ٗٝٞٚٚٗ٘ٛٔ٘  reason: not valid java name and contains not printable characters */
    private static String m5025(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34960));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18725));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 54488));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public g a(f fVar) {
        this.f5913f = fVar;
        return this;
    }

    public k b() {
        return this.f5909b;
    }

    public l c() {
        return this.f5910c;
    }

    public f d() {
        return this.f5913f;
    }

    public d e() {
        return this.f5914g;
    }

    public m f() {
        return this.f5915h;
    }

    public ExecutorService g() {
        return this.f5916i;
    }

    public ExecutorService h() {
        return this.f5917j;
    }

    public ExecutorService i() {
        return this.f5918k;
    }

    public int j() {
        return this.f5911d;
    }

    public i k() {
        return this.f5912e;
    }

    public h l() {
        return this.m;
    }

    public int m() {
        return this.l;
    }

    public boolean n() {
        return this.n;
    }

    public q o() {
        return this.o;
    }

    public f p() {
        return new f(this);
    }

    public Context a() {
        return this.f5908a;
    }
}
