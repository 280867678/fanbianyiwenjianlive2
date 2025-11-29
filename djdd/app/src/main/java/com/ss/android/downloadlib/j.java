package com.ss.android.downloadlib;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.b;
import com.ss.android.downloadlib.e;
import com.ss.android.socialbase.appdownloader.d;
import com.ss.android.socialbase.downloader.downloader.f;
import d.k.a.a.a.c.a.a;
import d.k.a.a.a.c.c;
import d.k.a.b.b.b;

/* compiled from: TTDownloader.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: e  reason: collision with root package name */
    private static volatile j f5750e;

    /* renamed from: c  reason: collision with root package name */
    private b f5753c;

    /* renamed from: b  reason: collision with root package name */
    private h f5752b = i.a();

    /* renamed from: a  reason: collision with root package name */
    private d.k.a.a.a.b f5751a = new g();

    /* renamed from: d  reason: collision with root package name */
    private long f5754d = System.currentTimeMillis();

    private j(Context context) {
        b(context);
    }

    public static j a(Context context) {
        if (f5750e == null) {
            synchronized (j.class) {
                if (f5750e == null) {
                    f5750e = new j(context);
                }
            }
        }
        return f5750e;
    }

    private void b(Context context) {
        b.r.a(context);
        f.a(b.r.a());
        d.m().a(b.r.a(), m4870("܁ꈩ\udd33ﾜܳꈣ\udd2fﾑ܊ꈩ\udd27").intern(), new e.C0134e(), new e.d(context), new d());
    }

    private h g() {
        return this.f5752b;
    }

    /* renamed from: ًٌٍََُُِِّّّٕٜٕٖٟٖٖٗٔٝٓٙٝٚٗ٘٘ٛٞٙٙ٘ٓٛ٘ٛٚٛ  reason: not valid java name and contains not printable characters */
    private static String m4870(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 1900));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41536));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 56640));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍٍَََُِِّّّْْْٖٕٕٕٟٜٟٟٖٞٗٛٗٛٝٓٛٔٙ٘ٙ٘  reason: not valid java name and contains not printable characters */
    private static int m4871(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1414430448);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void c() {
        this.f5754d = System.currentTimeMillis();
    }

    public d.k.a.b.b.b d() {
        if (this.f5753c == null) {
            this.f5753c = b.a();
        }
        return this.f5753c;
    }

    public String e() {
        return b.r.k();
    }

    public void f() {
        e.c().b();
    }

    public long b() {
        return this.f5754d;
    }

    public d.k.a.a.a.b a() {
        return this.f5751a;
    }

    public void a(Context context, int i2, d.k.a.a.a.c.e eVar, d.k.a.a.a.c.d dVar) {
        g().a(context, i2, eVar, dVar);
    }

    public void a(String str, long j2, int i2, c cVar, d.k.a.a.a.c.b bVar) {
        g().a(str, j2, i2, cVar, bVar);
    }

    public void a(String str, long j2, int i2) {
        g().a(str, j2, i2);
    }

    public void a(String str, int i2) {
        g().a(str, i2);
    }

    public void a(String str, boolean z) {
        g().a(str, z);
    }

    public void a(a aVar) {
        g().a(aVar);
    }
}
