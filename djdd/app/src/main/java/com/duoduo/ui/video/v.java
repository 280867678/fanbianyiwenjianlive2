package com.duoduo.ui.video;

import android.graphics.Rect;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.View;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.q;
import com.duoduo.media.e;
import com.duoduo.util.b0;
import com.duoduo.util.w0.f;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.c;
import d.e.b.f.h;
import d.e.b.f.x;
import d.e.b.f.y;
import d.e.d.h1.m;
import d.e.d.h1.r;
import d.e.d.o;
import d.e.d.v0.a.b;
import i.b.a.j;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: VideoFragment.java */
/* loaded from: classes.dex */
public class v extends r {
    protected t d1;
    private String e1;

    /* compiled from: VideoFragment.java */
    /* loaded from: classes.dex */
    class a implements b.c {
        a() {
        }

        /* renamed from: ًًٌٌَُُِِِّّّْٖٕٟٟٜٖٖٕٜٜٜٓٗٗٔٛٛٓٗٓٙٔ٘ٛٙٞ  reason: not valid java name and contains not printable characters */
        private static int m3497(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-387539484);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍٍَََِّْْْْٜٟٕٜٜٟٙٓٓٞٛٙٗٚٗٛٓٓٙٝٚ٘ٞٚٓ  reason: not valid java name and contains not printable characters */
        private static String m3498(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 41082));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32960));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10191));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.e.d.v0.a.b.c
        public void a(View view, RecyclerView.d0 d0Var, int i2) {
            Video f2;
            if (b0.a(m3498("ꀵ肮➙ﾖꀞ肥➠ﾳꀓ肳➻ﾶꀎ肥➢").intern()).booleanValue() && (f2 = v.this.d1.f(i2)) != null && f2.w != 2) {
                if (e.x().q()) {
                    e.x().v();
                }
                o.a(v.this.b(), (ArrayList) v.this.d1.f(), f2, ((m) v.this).H0, ((r) v.this).Y0, v.this.e1);
            }
        }

        @Override // d.e.d.v0.a.b.c
        public boolean b(View view, RecyclerView.d0 d0Var, int i2) {
            return false;
        }
    }

    /* compiled from: VideoFragment.java */
    /* loaded from: classes.dex */
    private class b extends RecyclerView.n {

        /* renamed from: a  reason: collision with root package name */
        private int f4369a;

        public b(int i2) {
            this.f4369a = i2;
        }

        /* renamed from: ًًٌٌٍٍٍَََََُْٖٜٕٟٖٜٖٖٕٕٗٞ٘ٛ٘ٗٔٝٔ٘ٔٓ٘ٝٛٗ  reason: not valid java name and contains not printable characters */
        private static int m3499(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 413743932;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌَََُِِِِْٟٜٟٜٜٟٖٖٜٟٜٖٕ٘ٓٙٝٙٝٙ٘ٞ٘ٝٓٙٛٙٗ  reason: not valid java name and contains not printable characters */
        private static String m3500(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 40064));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 62019));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 51717));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            rect.left = 0;
            rect.right = 0;
            rect.bottom = 0;
            if (view.getLayoutParams().h() % 2 == 0) {
                rect.right = this.f4369a / 2;
            } else {
                rect.left = this.f4369a / 2;
            }
        }
    }

    private f M0() {
        q qVar = this.H0;
        if (qVar.f3678b == q.c.Recommend && qVar.f3679c == q.c.Hottest) {
            return c.g(qVar, 0);
        }
        return c.g(this.H0, 0);
    }

    /* renamed from: ًٌٌٍَََُُِِِِْْْْٟٖٕٜٕٜٕٞٚٛٚٝٝٝٛٔٛٚٓٔٙٔٛ  reason: not valid java name and contains not printable characters */
    private static int m3495(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1657803999);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍٍَُُِِِّٖٖٖٜٟٟٖٟٕٜٜٜٜٖٜٕٜٕٔٝٔ٘ٙ٘ٚٚٚٚ  reason: not valid java name and contains not printable characters */
    private static String m3496(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22147));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55644));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42917));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        return M0();
    }

    @Override // d.e.d.h1.r, d.e.d.h1.m
    protected void d(View view) {
        super.d(view);
        I0().setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        I0().setAdapter(this.d1);
    }

    @Override // d.e.d.h1.m, d.e.d.h1.c
    public void g(int i2) {
        super.g(i2);
    }

    public void g0() {
        v.super.g0();
        i.b.a.c.e().e(this);
        this.d1.i();
    }

    public void h0() {
        v.super.h0();
        i.b.a.c.e().g(this);
    }

    @Override // d.e.d.h1.r
    protected f j(int i2) {
        q qVar = this.H0;
        if (qVar.f3678b == q.c.Recommend && qVar.f3679c == q.c.Hottest) {
            return c.g(qVar, i2);
        }
        return c.g(this.H0, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m, d.e.d.h1.c
    public void m(boolean z) {
        if (this.h0 && z) {
            this.d1.i();
        }
        super.m(z);
    }

    @j(threadMode = i.b.a.o.MAIN)
    public void onEventFeedAdLoaded(d.e.b.f.a aVar) {
        if (aVar.f7815a == 1) {
            this.d1.j();
        }
    }

    @j(threadMode = i.b.a.o.MAIN)
    public void onEventUserStateChanged(x xVar) {
        if (xVar.f7870a == h.UserLogin && this.i0) {
            if (xVar.f7871b == 1 && d.e.b.g.q.k().i()) {
                this.d1.h();
            } else if (xVar.f7871b == 2) {
                this.d1.j();
            }
        }
    }

    @j(threadMode = i.b.a.o.MAIN)
    public void onEventVideoPosChanged(y yVar) {
        int i2;
        com.duoduo.util.v0.a.b(m3496("囕\ud935\ua7c1ﾚ囬\ud908\ua7c4ﾘ").intern(), m3496("囬\ud932\ua7e0ﾉ囦\ud932\ua7d1ﾩ囪\ud938\ua7c0ﾐ囓\ud933\ua7d6ﾼ囫\ud93d\ua7cbﾘ囦\ud938\ua79eﾋ囫\ud935\ua7d6ￂ").intern() + toString());
        if (this.e1.equals(yVar.f7873b)) {
            List<Video> list = yVar.f7875d;
            if (list == null) {
                i2 = this.d1.f().indexOf(yVar.f7874c);
            } else {
                this.d1.b(list);
                i2 = this.d1.f().indexOf(yVar.f7874c);
            }
            if (i2 >= 0) {
                I0().m(i2);
            }
            int i3 = yVar.f7872a;
            if (i3 > 0) {
                this.Y0 = i3;
            }
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return m3495(1580016050);
    }

    public static v a(q qVar) {
        v vVar = new v();
        Bundle bundle = new Bundle();
        bundle.putSerializable(m3496("囱\ud939\ua7d4ﾊ囦\ud92f\ua7d1").intern(), qVar);
        vVar.m(bundle);
        return vVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        List<Video> b2 = Video.b(jSONObject);
        if (b2 != null) {
            this.z0 = true;
            this.d1.b(b2);
            com.duoduo.util.v0.a.a(m3496("囖\ud915ꞅﾬ囬\ud932\ua7c2ﾯ团\ud92e\ua7d6ﾚ囱").intern(), m3496("囍\ud933ꞅﾏ团\ud92e\ua7d6ﾚ囱\ud97c\ua7c6ﾐ园\ud928\ua7c0ﾑ囷\ud972").intern() + b2.size());
        }
    }

    public final void c(Bundle bundle) {
        v.super.c(bundle);
        this.H0 = (q) g().getSerializable(m3496("囱\ud939\ua7d4ﾊ囦\ud92f\ua7d1").intern());
        if (this.H0.f3679c == q.c.Hottest) {
            this.e1 = m3496("囫\ud933\ua7d1").intern();
        } else {
            this.e1 = m3496("园\ud939\ua7d2").intern();
        }
        this.Z0 = true;
        this.d1 = new t(b());
        this.d1.a(new a());
    }

    @Override // d.e.d.h1.r
    protected void a(JSONObject jSONObject, int i2) {
        List<Video> b2 = Video.b(jSONObject);
        if (b2 != null) {
            this.z0 = true;
            this.d1.a(b2);
            com.duoduo.util.v0.a.a(m3496("囖\ud915ꞅﾬ囬\ud932\ua7c2ﾯ团\ud92e\ua7d6ﾚ囱").intern(), m3496("囍\ud933ꞅﾏ团\ud92e\ua7d6ﾚ囱\ud97c\ua7c6ﾐ园\ud928\ua7c0ﾑ囷\ud972").intern() + b2.size());
        }
    }
}
