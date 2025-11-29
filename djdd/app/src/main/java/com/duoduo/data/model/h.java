package com.duoduo.data.model;

import com.duoduo.media.i;
import com.duoduo.util.c;
import com.duoduo.util.v0.a;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.c.b;
import d.e.c.d;
import d.e.c.f;
import java.util.Locale;

/* compiled from: DlInfo.java */
/* loaded from: classes.dex */
public class h {
    public static final String[] QUALITY_FORMATS;
    private static final String p = "DownloadBean";

    /* renamed from: a  reason: collision with root package name */
    public r f3631a;

    /* renamed from: b  reason: collision with root package name */
    public long f3632b;

    /* renamed from: c  reason: collision with root package name */
    public int f3633c;

    /* renamed from: d  reason: collision with root package name */
    public String f3634d;

    /* renamed from: e  reason: collision with root package name */
    public long f3635e;

    /* renamed from: f  reason: collision with root package name */
    public int f3636f;

    /* renamed from: j  reason: collision with root package name */
    public f f3640j;

    /* renamed from: k  reason: collision with root package name */
    public d f3641k;
    public Exception l;
    public i m;
    private t o;

    /* renamed from: g  reason: collision with root package name */
    public String f3637g = "";

    /* renamed from: h  reason: collision with root package name */
    public String f3638h = "";

    /* renamed from: i  reason: collision with root package name */
    public String f3639i = "";
    public int n = 0;

    static {
        String intern = m2578("짒\uabaa㟬").intern();
        QUALITY_FORMATS = new String[]{m2578("짛\uabbb㞫").intern(), intern, intern, m2578("짙\uabb6㞾ﾜ").intern()};
    }

    public h() {
    }

    /* renamed from: ًًٌٍَُُُُُِِْٖٕٟٕٜٟٛٗٚٝٔٝٔٚٛٞٗٓ٘ٔٓٔٙٗٙٞٗ  reason: not valid java name and contains not printable characters */
    private static int m2577(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-69651214);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍََُُُِِِِِِّْْٜٜٜٟٖٜ٘ٞٚٚ٘ٙٞٓٔٛٙ٘٘ٓ  reason: not valid java name and contains not printable characters */
    private static String m2578(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 51647));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43994));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 14303));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public t a() {
        if (this.o == null) {
            this.o = new t(this.f3631a.f3687a, this.n);
        }
        return this.o;
    }

    public String b() {
        return String.format(Locale.CHINA, m2578("즚\uaba9").intern(), c.a(this.f3632b, this.f3636f), Integer.valueOf(this.f3636f));
    }

    public String c() {
        r rVar = this.f3631a;
        if (rVar != null) {
            return rVar.e();
        }
        return null;
    }

    public String d() {
        return this.f3631a.a(this.n);
    }

    public final r e() {
        return this.f3631a;
    }

    public final String toString() {
        return m2578("짶\uabbe㟿ￂ즟").intern() + a() + m2578("즄\uabfa㞮ﾊ짞\uabb6㞶ﾋ짆ꯧ").intern() + this.n + m2578("즄\uabfa㞋ﾆ짏\uabbf㟢").intern() + this.f3640j + m2578("즄\uabfa㞱ﾞ짒\uabbf㟿ￂ즟").intern() + this.f3631a.f3688b + m2578("즄\uabfa㞬ﾋ짞\uabae㞪ﾌ즟ꯧ㟿").intern() + this.f3641k + m2578("즄\uabfa㞹ﾖ짓\uabbf㟲ﾓ짚\uabb4㞸ﾋ짗\uabfa㟢\uffdf").intern() + this.f3632b + m2578("즄\uabfa㞻ﾐ질\uabb4㟲ﾓ짚\uabb4㞸ﾋ짗\uabfa㟢\uffdf").intern() + this.f3635e + m2578("즄\uabfa㞹ﾐ짍\uabb7㞾ﾋ즟ꯧ㟿").intern() + this.f3634d + m2578("즄\uabfa㞯ﾍ짐\uabbd㞭ﾚ짌\uaba9㟿ￂ즟").intern() + this.f3636f + m2578("즄").intern();
    }

    private void a(r rVar, b bVar) {
        if (rVar == null) {
            a.b(m2578("짻\uabb5㞨ﾑ짓\uabb5㞾ﾛ짽\uabbf㞾ﾑ").intern(), m2578("ꋳ촨砾龐螅토").intern());
            return;
        }
        this.f3631a = new r();
        rVar.a(this.f3631a);
        this.f3641k = d.WAITING;
        this.f3632b = 0L;
        this.f3635e = 0L;
        this.f3636f = 0;
        if (bVar == null) {
            this.n = 0;
            this.f3634d = QUALITY_FORMATS[0];
        } else {
            int i2 = bVar.f3600a;
            this.n = i2;
            this.f3634d = QUALITY_FORMATS[i2];
            r rVar2 = this.f3631a;
            rVar2.p = bVar.f3602c;
            rVar2.q = bVar.f3603d;
            rVar2.f3696j = bVar.f3601b;
        }
        this.f3639i = this.f3631a.a(this.n);
        b.d();
        this.f3637g = b.b(this);
        this.f3638h = b.d().b(this.f3631a.f3687a, this.n);
        this.o = new t(this.f3631a.f3687a, this.n);
    }

    public h(r rVar) {
        a(rVar, null);
    }

    public h(r rVar, b bVar) {
        a(rVar, bVar);
    }

    public void a(h hVar) {
        this.f3631a = new r();
        hVar.f3631a.a(this.f3631a);
        this.f3641k = hVar.f3641k;
        this.f3632b = hVar.f3632b;
        this.f3635e = hVar.f3635e;
        this.f3636f = hVar.f3636f;
        this.f3634d = hVar.f3634d;
        this.f3633c = hVar.f3633c;
        this.f3638h = hVar.f3638h;
        this.f3637g = hVar.f3637g;
        r rVar = this.f3631a;
        rVar.F = hVar.f3637g;
        this.f3640j = hVar.f3640j;
        this.m = hVar.m;
        this.l = hVar.l;
        this.n = hVar.n;
        this.f3639i = hVar.f3639i;
        this.o = new t(rVar.f3687a, this.n);
    }
}
