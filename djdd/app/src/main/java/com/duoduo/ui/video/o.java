package com.duoduo.ui.video;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.dj.RootActivity;
import com.duoduo.media.j;
import com.duoduo.ui.widgets.BlurImageView;
import com.duoduo.util.g;
import com.duoduo.util.h;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import d.b.a.k;
import d.b.a.u.k.l;
import d.b.a.u.l.f;
import d.e.b.g.q;
import d.e.d.h1.m;
import d.e.d.h1.r;
import d.e.d.h1.s;
import d.e.d.u0.c;
import java.util.List;
import org.json.JSONObject;

/* compiled from: UserDetailFragmentBak.java */
/* loaded from: classes.dex */
public class o extends r implements AdapterView.OnItemClickListener, View.OnClickListener {
    private static final String s1 = "UserFragment";
    private static final int t1 = 0;
    private TextView d1;
    private TextView e1;
    private TextView f1;
    private TextView g1;
    private TextView h1;
    private TextView i1;
    private TextView j1;
    private BlurImageView k1;
    private ImageView l1;
    private TextView m1;
    private TextView n1;
    private ImageView o1;
    private v p1;
    private q q1;
    private int r1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserDetailFragmentBak.java */
    /* loaded from: classes.dex */
    public class a extends l<Bitmap> {
        a() {
        }

        /* renamed from: ًًًًٌٌٍٍَََُُِِِّْْْْْْٖٖٜٟٟٖٟٕٓٗٙٚٙٓٛ٘ٙ  reason: not valid java name and contains not printable characters */
        private static int m3401(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-918955737);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٍَُُِِِّٟٖٖٜٖٕٕٝ٘ٓٔٚٓٚٗٞٔٞٓٞٚ٘ٛٝٓ٘  reason: not valid java name and contains not printable characters */
        private static String m3402(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 47223));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 7365));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 47111));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.b.a.u.k.n
        public /* bridge */ /* synthetic */ void a(@g0 Object obj, @h0 f fVar) {
            a((Bitmap) obj, (f<? super Bitmap>) fVar);
        }

        public void a(@g0 Bitmap bitmap, @h0 f<? super Bitmap> fVar) {
            o.this.k1.setImageBitmap(bitmap);
        }
    }

    /* compiled from: UserDetailFragmentBak.java */
    /* loaded from: classes.dex */
    class b implements q.g {
        b() {
        }

        /* renamed from: ًًًًٌٌٌٍٍََُُّّٖٖٜٟٖٟٜٖٜٝٙ٘ٚٓ٘ٔٓ٘ٝٝٓٙٝ٘ٓ  reason: not valid java name and contains not printable characters */
        private static int m3403(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-667762081);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٍَِِّْْْْٖٖٕٕٖٖٓٓٝٝٓ٘ٝ٘ٚٝٚٛ٘ٛٛ٘٘ٓٙٝ  reason: not valid java name and contains not printable characters */
        private static String m3404(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6255));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60227));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 49579));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.e.b.g.q.g
        public void a() {
            o.this.M0();
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserDetailFragmentBak.java */
    /* loaded from: classes.dex */
    public class c implements c.n0 {
        c() {
        }

        /* renamed from: ًٌٌٍٍٍَُُِِِّْْْْٟٟٕٖٕٟٖ٘ٞٝٝٓٓٚٓٚٓٛٝٝٚٓٔ  reason: not valid java name and contains not printable characters */
        private static String m3405(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 41640));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 37949));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 27391));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٌٍٍِِِّْٕٜٕٕٖٖٜٖٟٙٓٙٓٔٓٝٙٛ٘ٗٗٗٙٔٝٗٚٙ  reason: not valid java name and contains not printable characters */
        private static int m3406(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1229576503);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.d.u0.c.n0
        public void a() {
        }

        @Override // d.e.d.u0.c.n0
        public void onSuccess() {
            int i2 = m3406(-1228485892);
            boolean equals = k0.b(i2).equals(o.this.m1.getText());
            int i3 = m3406(-1228486005);
            if (equals) {
                o.this.m1.setText(k0.b(m3406(-1228486066)));
                TextView textView = o.this.i1;
                String b2 = k0.b(i3);
                v vVar = o.this.p1;
                int i4 = vVar.m - 1;
                vVar.m = i4;
                textView.setText(String.format(b2, Integer.valueOf(i4)));
                o.this.p1.t = 0;
                return;
            }
            o.this.m1.setText(k0.b(i2));
            TextView textView2 = o.this.i1;
            String b3 = k0.b(i3);
            v vVar2 = o.this.p1;
            int i5 = vVar2.m + 1;
            vVar2.m = i5;
            textView2.setText(String.format(b3, Integer.valueOf(i5)));
            o.this.p1.t = 1;
        }
    }

    /* compiled from: UserDetailFragmentBak.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f4320a = new int[j.values().length];

        static {
            try {
                f4320a[j.STOPPED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4320a[j.TRACK_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }

        /* renamed from: ًٌٍٍَُُُْٜٜٕٜٟٜٟٟٖٟٜٕ٘ٚ٘ٝٚٝٓٛٗ٘٘ٙٔٙٗٚٚٗٝ  reason: not valid java name and contains not printable characters */
        private static String m3407(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60333));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 17281));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61375));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍٍََُُُُِِِّٟٟٖٖٟٜٟٟٜٕٞٔٙٝٔٝٙٗٓٛٝٗٓ٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m3408(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2001339901);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    public o() {
        this.I0 = true;
        this.f0 = k0.b(m3399(-1729566830));
        this.g0 = k0.b(m3399(-1729567602));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0() {
        d.e.d.u0.c.a(this.p1, k0.b(m3399(-1729567534)).equals(this.m1.getText()), this.w0, new c());
    }

    private void N0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = new com.duoduo.data.model.q(q.b.Category);
            this.H0.f3681e = g2.getInt(g.PARAM_KEY_ID);
            this.H0.f3682f = g2.getString(g.PARAM_KEY_TITLE);
            com.duoduo.data.model.q qVar = this.H0;
            qVar.f3678b = q.c.MusicLib;
            qVar.f3679c = q.c.User;
            this.p1 = (v) d.e.b.a.UserMap.get(qVar.f3681e);
        }
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [android.content.Context, com.duoduo.dj.App] */
    private void O0() {
        if (!k0.e(this.p1.r)) {
            this.f1.setText(this.p1.r);
        } else {
            this.f1.setText(g.NO_USER_INTRO);
        }
        if (!k0.e(this.p1.f3723g)) {
            d.b.a.c.f(App.d()).d().a(this.p1.b()).b((k<Bitmap>) new a());
        } else {
            this.k1.setImageResource(m3399(-1729108283));
        }
        boolean e2 = k0.e(this.p1.f3723g);
        int i2 = m3399(-1729108626);
        if (!e2) {
            com.duoduo.util.u0.b.c(this.p1.b(), this.o1, i2);
        } else {
            this.o1.setImageResource(i2);
        }
        if (this.p1.j()) {
            if (this.p1.v == 5) {
                this.l1.setImageResource(m3399(-1729108706));
            } else {
                this.l1.setImageResource(m3399(-1729108754));
            }
            this.l1.setVisibility(0);
        } else {
            this.l1.setVisibility(4);
        }
        TextView textView = this.e1;
        textView.setText(k0.b(m3399(-1729567747)) + this.p1.f3717a);
        this.d1.setText(this.p1.f3720d);
        if (!k0.e(this.p1.r)) {
            this.f1.setText(this.p1.r);
        }
        TextView textView2 = this.g1;
        textView2.setText("" + this.p1.p);
        this.h1.setText(String.format(k0.b(m3399(-1729567536)), k0.a(this.p1.o)));
        this.i1.setText(String.format(k0.b(m3399(-1729567578)), k0.a(this.p1.m)));
        this.j1.setText(String.format(k0.b(m3399(-1729567583)), k0.a(this.p1.n)));
        int i3 = this.p1.t;
        if (i3 == 1) {
            this.m1.setText(m3399(-1729567534));
        } else if (i3 == 0) {
            this.m1.setText(m3399(-1729567648));
        }
    }

    /* renamed from: ًًًًًًٌٌٌٍٍٍُُّّّْٕٖٟٟٖٟٖٖٝٙٙٙ٘ٞٚٛٞٓٞٓٔٔ  reason: not valid java name and contains not printable characters */
    private static int m3399(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1682030311;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٌٍٍٍَََِّّْٕٜٟٖٖٟٟٜٜٕٟٜٙٙ٘ٗٗٙٛٔٗٞٞٚٚٚ٘  reason: not valid java name and contains not printable characters */
    private static String m3400(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4724));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 23078));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 59844));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // d.e.d.h1.m
    protected com.duoduo.util.w0.f A0() {
        if (this.H0 == null) {
            return null;
        }
        return d.e.b.c.b(this.p1.f3717a, d.e.b.g.q.k().f8059c != null ? d.e.b.g.q.k().f8059c.f3717a : 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
        this.E0.setVisibility(0);
    }

    @Override // d.e.d.h1.m
    protected void D0() {
        if (!d.e.b.g.q.k().f8060d || this.p1.f3717a != d.e.b.g.q.k().f8059c.f3717a) {
            this.F0.setVisibility(8);
            return;
        }
        this.F0.setVisibility(0);
        this.F0.setImageResource(m3399(-1729108136));
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void F0() {
        d.e.d.o.b(b());
    }

    @Override // d.e.d.h1.m
    protected void G0() {
        if (d.e.b.g.q.k().f8060d && this.p1.f3717a == d.e.b.g.q.k().f8059c.f3717a) {
            d.e.b.g.q.k().a((Activity) b());
            d.e.d.o.b(b());
        }
    }

    public void e0() {
        o.super.e0();
        o0.b(m3400("ሡ婕\ue9a1ﾍሰ婃\ue9b0ﾞም婊\ue982ﾍሕ婁\ue9a9ﾚሚ婒").intern());
    }

    public void f0() {
        o.super.f0();
        o0.c(m3400("ሡ婕\ue9a1ﾍሰ婃\ue9b0ﾞም婊\ue982ﾍሕ婁\ue9a9ﾚሚ婒").intern());
    }

    public void g0() {
        o.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        o.super.h0();
        i.b.a.c.e().g(this);
    }

    @Override // d.e.d.h1.r
    protected com.duoduo.util.w0.f j(int i2) {
        return d.e.b.c.i(this.H0.f3681e, i2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tv_cnt_comment /* 2131297380 */:
                d.e.d.o.c(b(), this.p1);
                return;
            case R.id.tv_cnt_fans /* 2131297382 */:
                d.e.d.o.a(b(), this.p1, 0);
                return;
            case R.id.tv_cnt_follower /* 2131297384 */:
                d.e.d.o.a(b(), this.p1, 1);
                return;
            case R.id.tv_edit_info /* 2131297401 */:
                d.e.d.o.l(b());
                return;
            case R.id.tv_follow_user /* 2131297405 */:
                d.e.b.g.q.k().a((Activity) b(), (q.g) new b());
                return;
            default:
                return;
        }
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        Video f2 = this.q1.f(((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position - 1);
        if (f2 != null) {
            contextMenu.setHeaderTitle(f2.f3578b);
            contextMenu.add(0, 0, 0, g.CONTEXT_MENU_OFFLINE);
            o.super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayStateChanged(d.e.b.f.b0.f fVar) {
        int i2 = d.f4320a[fVar.f7831b.ordinal()];
        if (i2 == 1 || i2 == 2) {
            com.duoduo.util.v0.a.c(m3400("ሡ婕\ue9a1ﾍሲ婔\ue9a5ﾘሙ婃\ue9aaﾋ").intern(), m3400("ሤ婊\ue9a5ﾆቔ婣\ue9b2ﾚሚ婒\ue9fe\uffdfሤ婪\ue985ﾦሽ婨\ue983").intern());
            H0();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        int i3 = i2 - 1;
        if (i3 >= 0) {
            this.q1.f(i3);
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return m3399(-1729370259);
    }

    public static o a(com.duoduo.data.model.q qVar) {
        o oVar = new o();
        oVar.m(a(qVar.f3682f, qVar.f3681e));
        return oVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        v a2;
        if (!m.b(jSONObject) && (a2 = v.a(jSONObject)) != null) {
            this.p1 = a2;
            O0();
            List<Video> b2 = Video.b(jSONObject);
            if (b2 != null) {
                this.z0 = true;
                this.q1.c(b2);
                return;
            }
            K0();
        }
    }

    public final void c(Bundle bundle) {
        o.super.c(bundle);
        N0();
        this.q1 = new q(b());
        com.duoduo.data.model.q qVar = this.H0;
        String intern = m3400("ሡ婕\ue9a1ﾍሰ婃\ue9b0ﾞም婊").intern();
        if (qVar != null) {
            o0.d(intern, qVar.b());
        } else {
            o0.d(intern, m3400("ሡ婈\ue9afﾑማ婑\ue9aaﾬሆ婅").intern());
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context, com.duoduo.dj.App] */
    @Override // d.e.d.h1.r, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        View inflate = LayoutInflater.from(App.d()).inflate(m3399(-1729370374), (ViewGroup) null);
        this.r1 = s.a(App.d(), h.DP_WIDTH);
        this.k1 = (BlurImageView) inflate.findViewById(R.id.iv_song_cover);
        this.l1 = (ImageView) inflate.findViewById(R.id.hot_user_vip_icon);
        int i2 = this.r1;
        double d2 = i2;
        Double.isNaN(d2);
        this.k1.setLayoutParams(new RelativeLayout.LayoutParams(i2, (int) (d2 * 0.6d)));
        this.o1 = (ImageView) inflate.findViewById(R.id.iv_user_header);
        this.d1 = (TextView) inflate.findViewById(R.id.tv_user_name);
        this.e1 = (TextView) inflate.findViewById(R.id.tv_user_id);
        this.f1 = (TextView) inflate.findViewById(R.id.tv_user_intro);
        this.n1 = (TextView) inflate.findViewById(R.id.tv_edit_info);
        this.n1.setOnClickListener(this);
        this.m1 = (TextView) inflate.findViewById(R.id.tv_follow_user);
        this.m1.setOnClickListener(this);
        if (!d.e.b.g.q.k().f8060d || this.p1.f3717a != d.e.b.g.q.k().f8059c.f3717a) {
            this.m1.setVisibility(0);
            this.n1.setVisibility(8);
        } else {
            this.m1.setVisibility(8);
            this.n1.setVisibility(0);
        }
        this.g1 = (TextView) inflate.findViewById(R.id.tv_cnt_play);
        this.h1 = (TextView) inflate.findViewById(R.id.tv_cnt_comment);
        this.i1 = (TextView) inflate.findViewById(R.id.tv_cnt_fans);
        this.j1 = (TextView) inflate.findViewById(R.id.tv_cnt_follower);
        this.h1.setOnClickListener(this);
        this.i1.setOnClickListener(this);
        this.j1.setOnClickListener(this);
        O0();
        this.S0 = this.v0;
        this.q1.b(inflate);
        this.S0.setAdapter(this.q1);
        if (d.e.b.g.q.k().f8059c != null && d.e.b.g.q.k().f8059c.f3717a == this.p1.f3717a) {
            a(this.S0);
        }
        if (d.e.b.a.IsNeedRefreshUserInfo) {
            H0();
            d.e.b.a.IsNeedRefreshUserInfo = false;
        }
        RootActivity.a(view);
    }

    protected static Bundle a(String str, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt(g.PARAM_KEY_ID, i2);
        bundle.putString(g.PARAM_KEY_TITLE, str);
        return bundle;
    }

    public boolean a(MenuItem menuItem) {
        if (!G() || !Y()) {
            return false;
        }
        int a2 = this.q1.a();
        int i2 = ((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position;
        if (a2 <= i2) {
            return false;
        }
        this.q1.f(i2 - 1);
        menuItem.getItemId();
        return o.super.a(menuItem);
    }

    private void a(com.duoduo.data.model.r rVar) {
        d.e.d.u0.c.a(rVar, (c.n0) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.r
    public void a(JSONObject jSONObject, int i2) {
        if (!m.b(jSONObject)) {
            List<Video> b2 = Video.b(jSONObject);
            if (b2 != null) {
                this.z0 = true;
                this.q1.a(b2);
                com.duoduo.util.v0.a.a(m3400("ሡ婯\ue9e4ﾬማ婈\ue9a3ﾯሕ婔\ue9b7ﾚሆ").intern(), m3400("ሺ婉\ue9e4ﾏሕ婔\ue9b7ﾚሆ娆\ue9a7ﾐሚ婒\ue9a1ﾑሀ娈").intern() + b2.size());
                return;
            }
            K0();
        }
    }
}
