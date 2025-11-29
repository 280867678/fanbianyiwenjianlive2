package com.duoduo.service;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import com.duoduo.data.model.r;
import com.duoduo.dj.App;
import com.duoduo.media.e;
import com.duoduo.ui.widgets.f;
import com.duoduo.util.g;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DDMediaSessionManager.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: c  reason: collision with root package name */
    private static final String f4127c = "DDMediaSessionManager";

    /* renamed from: d  reason: collision with root package name */
    private static final long f4128d = 823;

    /* renamed from: a  reason: collision with root package name */
    private MediaSessionCompat f4129a;

    /* renamed from: b  reason: collision with root package name */
    private MediaSessionCompat.d f4130b = new C0089a();

    /* compiled from: DDMediaSessionManager.java */
    /* renamed from: com.duoduo.service.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0089a extends MediaSessionCompat.d {
        C0089a() {
        }

        /* renamed from: ًٌٌٍٍَُُُِِِِِِّّّْْٕٜٟٟٖٟٕٓٙٚٔٝٛٔٚ٘ٓٗٞٙ  reason: not valid java name and contains not printable characters */
        private static int m3125(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1704452920);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٌٍٍَََِِِْْْٜٖٜٜٕٟٖٜٜٔٛٚٞٚٛٗٝٞٛٔٙٓٛ  reason: not valid java name and contains not printable characters */
        private static String m3126(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49838));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 27394));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 18147));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(long j2) {
            e.x().d((int) j2);
        }

        public void b() {
            e.x().v();
        }

        public void c() {
            e.x().v();
        }

        public void f() {
            e.x().s();
        }

        public void g() {
            e.x().w();
        }

        public void h() {
            e.x().v();
        }
    }

    public a() {
        d();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.duoduo.dj.App] */
    private void d() {
        this.f4129a = new MediaSessionCompat((Context) App.d(), m3123("娚꿉\uf3adﾚ娺꿤\uf381ﾬ娻꿾\uf393ﾖ娱꿣\uf3adﾞ娰꿬\uf387ﾚ娬").intern());
        this.f4129a.a(3);
        this.f4129a.a(this.f4130b);
        this.f4129a.a(true);
    }

    /* renamed from: ًًٌٌٌٌٌٌٍَّْْْٕٖٖٖٕٖٜٕٜٕٜٝٝٙٓٝٙٓٗٛٗٝٗٔٓٔ  reason: not valid java name and contains not printable characters */
    private static String m3123(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 23134));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44941));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62432));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍََُِِِِّّّّْٟٟٜٜٕٕٜٖٜٝٗٗٝٚٚٝٔٚٓٓٓٗٝٝٚ  reason: not valid java name and contains not printable characters */
    private static int m3124(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1906101562);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(Bitmap bitmap) {
        MediaMetadataCompat.c a2 = new MediaMetadataCompat.c().a(m3123("娿꿣\uf384ﾍ娱꿤\uf384\uffd1娳꿨\uf384ﾖ娿꾣\uf38dﾚ娪꿬\uf384ﾞ娪꿬\uf3ceﾾ娒꿏\uf3b5ﾲ威꿌\uf3b2ﾫ").intern(), bitmap);
        if (Build.VERSION.SDK_INT >= 21) {
            a2.a(m3123("娿꿣\uf384ﾍ娱꿤\uf384\uffd1娳꿨\uf384ﾖ娿꾣\uf38dﾚ娪꿬\uf384ﾞ娪꿬\uf3ceﾱ娋꿀\uf3bfﾫ娌꿌\uf3a3ﾴ娍").intern(), e.x().f());
        }
        this.f4129a.a(a2.a());
    }

    public void b() {
        r m = e.x().m();
        if (m == null) {
            this.f4129a.a((MediaMetadataCompat) null);
            return;
        }
        MediaMetadataCompat.c a2 = new MediaMetadataCompat.c().a(m3123("娿꿣\uf384ﾍ娱꿤\uf384\uffd1娳꿨\uf384ﾖ娿꾣\uf38dﾚ娪꿬\uf384ﾞ娪꿬\uf3ceﾫ娗꿙\uf3acﾺ").intern(), m.f3688b).a(m3123("娿꿣\uf384ﾍ娱꿤\uf384\uffd1娳꿨\uf384ﾖ娿꾣\uf38dﾚ娪꿬\uf384ﾞ娪꿬\uf3ceﾾ娌꿙\uf3a9ﾬ娊").intern(), m.b()).a(m3123("娿꿣\uf384ﾍ娱꿤\uf384\uffd1娳꿨\uf384ﾖ娿꾣\uf38dﾚ娪꿬\uf384ﾞ娪꿬\uf3ceﾾ娒꿏\uf3b5ﾲ").intern(), g.APP_NAME);
        String b2 = m.b();
        MediaMetadataCompat.c a3 = a2.a(m3123("娿꿣\uf384ﾍ娱꿤\uf384\uffd1娳꿨\uf384ﾖ娿꾣\uf38dﾚ娪꿬\uf384ﾞ娪꿬\uf3ceﾾ娒꿏\uf3b5ﾲ威꿌\uf3b2ﾫ娗꿞\uf3b4").intern(), b2).a(m3123("娿꿣\uf384ﾍ娱꿤\uf384\uffd1娳꿨\uf384ﾖ娿꾣\uf38dﾚ娪꿬\uf384ﾞ娪꿬\uf3ceﾻ娋꿟\uf3a1ﾫ娗꿂\uf3ae").intern(), m.f3695i).a(m3123("娿꿣\uf384ﾍ娱꿤\uf384\uffd1娳꿨\uf384ﾖ娿꾣\uf38dﾚ娪꿬\uf384ﾞ娪꿬\uf3ceﾾ娒꿏\uf3b5ﾲ威꿌\uf3b2ﾫ").intern(), f.a(m));
        int i2 = Build.VERSION.SDK_INT;
        this.f4129a.a(a3.a());
    }

    public void c() {
        this.f4129a.a(new PlaybackStateCompat.c().a((long) f4128d).a((e.x().q() || e.x().r()) ? 3 : 2, e.x().k(), 1.0f).a());
    }

    public void a() {
        this.f4129a.a((MediaSessionCompat.d) null);
        this.f4129a.a(false);
        this.f4129a.h();
    }
}
