package com.ss.android.socialbase.appdownloader;

import a.b.a.g0;
import android.app.Activity;
import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.appdownloader.d;
import com.ss.android.socialbase.downloader.downloader.i;
import com.ss.android.socialbase.downloader.downloader.r;
import com.ss.android.socialbase.downloader.f.e;
import com.ss.android.socialbase.downloader.notification.a;
import com.stub.StubApp;
import d.k.a.d.a.d.d0;
import d.k.a.d.a.d.e0;
import d.k.a.d.a.d.s;
import d.k.a.d.a.d.x;
import java.util.List;

/* compiled from: AppTaskBuilder.java */
/* loaded from: classes.dex */
public class g {
    private boolean A;
    private boolean B;
    private boolean C;
    private int F;
    private e0 H;
    private s I;
    private d.h J;
    private x K;
    private d.k.a.d.a.d.d L;
    private boolean M;

    /* renamed from: a  reason: collision with root package name */
    private Activity f5798a;

    /* renamed from: b  reason: collision with root package name */
    private Context f5799b;

    /* renamed from: c  reason: collision with root package name */
    private String f5800c;

    /* renamed from: d  reason: collision with root package name */
    private String f5801d;

    /* renamed from: e  reason: collision with root package name */
    private String f5802e;

    /* renamed from: f  reason: collision with root package name */
    private String f5803f;

    /* renamed from: g  reason: collision with root package name */
    private List<e> f5804g;
    private d0 l;
    private d0 m;
    private String n;
    private boolean p;
    private i q;
    private r r;
    private a s;
    private boolean t;
    private boolean u;
    private String v;
    private String w;
    private boolean x;
    private boolean y;
    private boolean z;

    /* renamed from: h  reason: collision with root package name */
    private boolean f5805h = true;

    /* renamed from: i  reason: collision with root package name */
    private boolean f5806i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f5807j = true;

    /* renamed from: k  reason: collision with root package name */
    private boolean f5808k = false;
    private String o = m4943("杘떶钏ﾓ材떥钞ﾋ材떩钑\uffd0杏떨钛\uffd1杘떨钛ﾍ杖떯钛\uffd1杉떧钜ﾔ杘떡钚ￒ杘떴钜ﾗ材떰钚").intern();
    private d.k.a.d.a.b.g D = d.k.a.d.a.b.g.ENQUEUE_NONE;
    private int E = 150;
    private boolean G = true;

    public g(@g0 Context context, @g0 String str) {
        this.f5799b = StubApp.getOrigApplicationContext(context.getApplicationContext());
        this.f5800c = str;
    }

    /* renamed from: ًٌٌٌٌَُُُُِِِِِِِّْْْٕٜٜٖٜٟٖٕٜٞٚٝٓٙٗٗٚٓٞ  reason: not valid java name and contains not printable characters */
    private static int m4942(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1758170764);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍٍٍَََُُُُّّّٖٕٜٕٜٕٜٝٝٗٚ٘ٗٛٗ٘ٞٛٝٛٞ٘  reason: not valid java name and contains not printable characters */
    private static String m4943(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26425));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 46534));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38143));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String A() {
        return this.o;
    }

    public boolean B() {
        return this.p;
    }

    public a C() {
        return this.s;
    }

    public i D() {
        return this.q;
    }

    public boolean E() {
        return this.t;
    }

    public boolean F() {
        return this.u;
    }

    public String G() {
        return this.v;
    }

    public String H() {
        return this.w;
    }

    public boolean I() {
        return this.y;
    }

    public boolean J() {
        return this.z;
    }

    public boolean K() {
        return this.A;
    }

    public r L() {
        return this.r;
    }

    public int M() {
        return this.E;
    }

    public int a() {
        return this.F;
    }

    public boolean b() {
        return this.B;
    }

    public boolean c() {
        return this.C;
    }

    public boolean d() {
        return this.G;
    }

    public d.k.a.d.a.b.g e() {
        return this.D;
    }

    public boolean f() {
        return this.x;
    }

    public String g() {
        return this.f5802e;
    }

    public e0 h() {
        return this.H;
    }

    public s i() {
        return this.I;
    }

    public d.h j() {
        return this.J;
    }

    public x k() {
        return this.K;
    }

    public d.k.a.d.a.d.d l() {
        return this.L;
    }

    public boolean m() {
        return this.M;
    }

    public Activity n() {
        return this.f5798a;
    }

    public Context o() {
        return this.f5799b;
    }

    public String p() {
        return this.f5800c;
    }

    public String q() {
        return this.f5801d;
    }

    public String r() {
        return this.f5803f;
    }

    public List<e> s() {
        return this.f5804g;
    }

    public boolean t() {
        return this.f5805h;
    }

    public boolean u() {
        return this.f5806i;
    }

    public boolean v() {
        return this.f5807j;
    }

    public boolean w() {
        return this.f5808k;
    }

    public d0 x() {
        return this.l;
    }

    public d0 y() {
        return this.m;
    }

    public String z() {
        return this.n;
    }

    public g a(String str) {
        this.f5801d = str;
        return this;
    }

    public g b(String str) {
        this.f5802e = str;
        return this;
    }

    public g c(@g0 String str) {
        this.f5803f = str;
        return this;
    }

    public g d(String str) {
        this.n = str;
        return this;
    }

    public g e(String str) {
        this.o = str;
        return this;
    }

    public g f(boolean z) {
        this.u = z;
        return this;
    }

    public g g(String str) {
        this.w = str;
        return this;
    }

    public g h(boolean z) {
        this.z = z;
        return this;
    }

    public g i(boolean z) {
        this.A = z;
        return this;
    }

    public g j(boolean z) {
        this.B = z;
        return this;
    }

    public g k(boolean z) {
        this.C = z;
        return this;
    }

    public g l(boolean z) {
        this.G = z;
        return this;
    }

    public g m(boolean z) {
        this.x = z;
        return this;
    }

    public g a(List<e> list) {
        this.f5804g = list;
        return this;
    }

    public g b(boolean z) {
        this.f5806i = z;
        return this;
    }

    public g c(boolean z) {
        this.f5808k = z;
        return this;
    }

    public g d(boolean z) {
        this.p = z;
        return this;
    }

    public g e(boolean z) {
        this.t = z;
        return this;
    }

    public g f(String str) {
        this.v = str;
        return this;
    }

    public g g(boolean z) {
        this.y = z;
        return this;
    }

    public g a(boolean z) {
        this.f5805h = z;
        return this;
    }

    public g b(int i2) {
        this.F = i2;
        return this;
    }

    public g a(d0 d0Var) {
        this.l = d0Var;
        return this;
    }

    public g a(i iVar) {
        this.q = iVar;
        return this;
    }

    public g a(int i2) {
        this.E = i2;
        return this;
    }

    public g a(d.k.a.d.a.b.g gVar) {
        this.D = gVar;
        return this;
    }

    public g a(x xVar) {
        this.K = xVar;
        return this;
    }
}
