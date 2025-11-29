package com.ss.android.socialbase.downloader.notification;

import android.app.Notification;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.f.c;

/* compiled from: AbsNotificationItem.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private int f6046a;

    /* renamed from: b  reason: collision with root package name */
    private long f6047b;

    /* renamed from: c  reason: collision with root package name */
    private long f6048c;

    /* renamed from: d  reason: collision with root package name */
    private String f6049d;

    /* renamed from: e  reason: collision with root package name */
    private int f6050e = 0;

    /* renamed from: f  reason: collision with root package name */
    private long f6051f;

    public a(int i2, String str) {
        this.f6046a = i2;
        this.f6049d = str;
    }

    /* renamed from: ًًٌٍٍٍََََََُِّْٕٕٖٖٟٟٟٜٚٗٞٙٗٞٗٔٔٚٔٓٓٞٗٝ  reason: not valid java name and contains not printable characters */
    private static int m5142(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1285533888;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٍٍٍٍُّّْٕٕٟٜٟٟٜٖٟٗٚٔٞٓٔ٘ٝٗٙٝٚٔٙٙٛٚ  reason: not valid java name and contains not printable characters */
    private static String m5143(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 16535));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 21251));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29190));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    protected abstract void a(com.ss.android.socialbase.downloader.d.a aVar, boolean z);

    public void a(c cVar) {
        if (cVar != null) {
            this.f6046a = cVar.q0();
            this.f6049d = cVar.s0();
        }
    }

    public long b() {
        return this.f6047b;
    }

    public long c() {
        return this.f6048c;
    }

    public String d() {
        return this.f6049d;
    }

    public int e() {
        return this.f6050e;
    }

    public long f() {
        if (this.f6051f == 0) {
            this.f6051f = System.currentTimeMillis();
        }
        return this.f6051f;
    }

    public void b(long j2) {
        this.f6048c = j2;
    }

    public int a() {
        return this.f6046a;
    }

    public void a(long j2) {
        this.f6047b = j2;
    }

    public void a(int i2, com.ss.android.socialbase.downloader.d.a aVar, boolean z) {
        if (this.f6050e != i2) {
            this.f6050e = i2;
            a(aVar, z);
        }
    }

    public void a(long j2, long j3) {
        this.f6047b = j2;
        this.f6048c = j3;
        this.f6050e = 4;
        a((com.ss.android.socialbase.downloader.d.a) null, false);
    }

    public void a(Notification notification) {
        if (this.f6046a != 0 && notification != null) {
            b.a().a(this.f6046a, this.f6050e, notification);
        }
    }
}
