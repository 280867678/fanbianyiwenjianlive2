package tv.danmaku.ijk.media.player.n;

import android.annotation.TargetApi;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import tv.danmaku.ijk.media.player.i;

/* compiled from: IjkMediaFormat.java */
/* loaded from: classes2.dex */
public class g implements tv.danmaku.ijk.media.player.n.e {
    public static final String e = "ijk-codec-long-name-ui";
    public static final String f = "ijk-codec-name-ui";
    public static final String g = "ijk-bit-rate-ui";
    public static final String h = "ijk-profile-level-ui";
    public static final String i = "ijk-pixel-format-ui";
    public static final String j = "ijk-resolution-ui";
    public static final String k = "ijk-frame-rate-ui";
    public static final String l = "ijk-sample-rate-ui";
    public static final String m = "ijk-channel-ui";
    public static final String n = "h264";
    private static final Map<String, j> o = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final i.a f10717d;

    /* compiled from: IjkMediaFormat.java */
    /* loaded from: classes2.dex */
    class a extends j {
        a() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.n.g.j
        public String a(g gVar) {
            return g.this.f10717d.c(tv.danmaku.ijk.media.player.i.y);
        }
    }

    /* compiled from: IjkMediaFormat.java */
    /* loaded from: classes2.dex */
    class b extends j {
        b() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.n.g.j
        public String a(g gVar) {
            return g.this.f10717d.c(tv.danmaku.ijk.media.player.i.v);
        }
    }

    /* compiled from: IjkMediaFormat.java */
    /* loaded from: classes2.dex */
    class c extends j {
        c() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.n.g.j
        protected String a(g gVar) {
            int b2 = gVar.b(tv.danmaku.ijk.media.player.i.l);
            if (b2 <= 0) {
                return null;
            }
            return b2 < 1000 ? String.format(Locale.US, "%d bit/s", Integer.valueOf(b2)) : String.format(Locale.US, "%d kb/s", Integer.valueOf(b2 / 1000));
        }
    }

    /* compiled from: IjkMediaFormat.java */
    /* loaded from: classes2.dex */
    class d extends j {
        d() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.n.g.j
        protected String a(g gVar) {
            String str;
            switch (gVar.b(tv.danmaku.ijk.media.player.i.A)) {
                case 44:
                    str = "CAVLC 4:4:4";
                    break;
                case 66:
                    str = "Baseline";
                    break;
                case 77:
                    str = "Main";
                    break;
                case 88:
                    str = "Extended";
                    break;
                case 100:
                    str = "High";
                    break;
                case 110:
                    str = "High 10";
                    break;
                case 122:
                    str = "High 4:2:2";
                    break;
                case tv.danmaku.ijk.media.player.i.X0 /* 144 */:
                    str = "High 4:4:4";
                    break;
                case tv.danmaku.ijk.media.player.i.Y0 /* 244 */:
                    str = "High 4:4:4 Predictive";
                    break;
                case tv.danmaku.ijk.media.player.i.P0 /* 578 */:
                    str = "Constrained Baseline";
                    break;
                case tv.danmaku.ijk.media.player.i.U0 /* 2158 */:
                    str = "High 10 Intra";
                    break;
                case tv.danmaku.ijk.media.player.i.W0 /* 2170 */:
                    str = "High 4:2:2 Intra";
                    break;
                case tv.danmaku.ijk.media.player.i.Z0 /* 2292 */:
                    str = "High 4:4:4 Intra";
                    break;
                default:
                    return null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            String a2 = gVar.a(tv.danmaku.ijk.media.player.i.v);
            if (!TextUtils.isEmpty(a2) && a2.equalsIgnoreCase(g.n)) {
                int b2 = gVar.b(tv.danmaku.ijk.media.player.i.x);
                if (b2 < 10) {
                    return sb.toString();
                }
                sb.append(" Profile Level ");
                sb.append((b2 / 10) % 10);
                int i = b2 % 10;
                if (i != 0) {
                    sb.append(".");
                    sb.append(i);
                }
            }
            return sb.toString();
        }
    }

    /* compiled from: IjkMediaFormat.java */
    /* loaded from: classes2.dex */
    class e extends j {
        e() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.n.g.j
        protected String a(g gVar) {
            return gVar.a(tv.danmaku.ijk.media.player.i.z);
        }
    }

    /* compiled from: IjkMediaFormat.java */
    /* loaded from: classes2.dex */
    class f extends j {
        f() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.n.g.j
        protected String a(g gVar) {
            int b2 = gVar.b("width");
            int b3 = gVar.b("height");
            int b4 = gVar.b(tv.danmaku.ijk.media.player.i.H);
            int b5 = gVar.b(tv.danmaku.ijk.media.player.i.I);
            if (b2 <= 0 || b3 <= 0) {
                return null;
            }
            return (b4 <= 0 || b5 <= 0) ? String.format(Locale.US, "%d x %d", Integer.valueOf(b2), Integer.valueOf(b3)) : String.format(Locale.US, "%d x %d [SAR %d:%d]", Integer.valueOf(b2), Integer.valueOf(b3), Integer.valueOf(b4), Integer.valueOf(b5));
        }
    }

    /* compiled from: IjkMediaFormat.java */
    /* renamed from: tv.danmaku.ijk.media.player.n.g$g  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0403g extends j {
        C0403g() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.n.g.j
        protected String a(g gVar) {
            int b2 = gVar.b(tv.danmaku.ijk.media.player.i.D);
            int b3 = gVar.b(tv.danmaku.ijk.media.player.i.E);
            if (b2 <= 0 || b3 <= 0) {
                return null;
            }
            return String.valueOf(b2 / b3);
        }
    }

    /* compiled from: IjkMediaFormat.java */
    /* loaded from: classes2.dex */
    class h extends j {
        h() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.n.g.j
        protected String a(g gVar) {
            int b2 = gVar.b(tv.danmaku.ijk.media.player.i.J);
            if (b2 <= 0) {
                return null;
            }
            return String.format(Locale.US, "%d Hz", Integer.valueOf(b2));
        }
    }

    /* compiled from: IjkMediaFormat.java */
    /* loaded from: classes2.dex */
    class i extends j {
        i() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.n.g.j
        protected String a(g gVar) {
            int b2 = gVar.b(tv.danmaku.ijk.media.player.i.K);
            if (b2 <= 0) {
                return null;
            }
            long j = b2;
            return j == 4 ? "mono" : j == 3 ? "stereo" : String.format(Locale.US, "%x", Integer.valueOf(b2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IjkMediaFormat.java */
    /* loaded from: classes2.dex */
    public static abstract class j {
        private j() {
        }

        protected String a() {
            return "N/A";
        }

        protected abstract String a(g gVar);

        public String b(g gVar) {
            String a2 = a(gVar);
            return TextUtils.isEmpty(a2) ? a() : a2;
        }

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    public g(i.a aVar) {
        o.put(e, new a());
        o.put(f, new b());
        o.put(g, new c());
        o.put(h, new d());
        o.put(i, new e());
        o.put(j, new f());
        o.put(k, new C0403g());
        o.put(l, new h());
        o.put(m, new i());
        this.f10717d = aVar;
    }

    @Override // tv.danmaku.ijk.media.player.n.e
    public String a(String str) {
        if (this.f10717d == null) {
            return null;
        }
        if (o.containsKey(str)) {
            return o.get(str).b(this);
        }
        return this.f10717d.c(str);
    }

    @Override // tv.danmaku.ijk.media.player.n.e
    @TargetApi(16)
    public int b(String str) {
        i.a aVar = this.f10717d;
        if (aVar == null) {
            return 0;
        }
        return aVar.a(str);
    }
}
