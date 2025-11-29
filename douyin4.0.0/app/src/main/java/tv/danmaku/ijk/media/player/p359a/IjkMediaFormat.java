package tv.danmaku.ijk.media.player.p359a;

import android.annotation.TargetApi;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tv.danmaku.ijk.media.player.a.g */
/* loaded from: classes2.dex */
public class IjkMediaFormat implements IMediaFormat {

    /* renamed from: d */
    public static final String f37826d = "ijk-codec-long-name-ui";

    /* renamed from: e */
    public static final String f37827e = "ijk-codec-name-ui";

    /* renamed from: f */
    public static final String f37828f = "ijk-bit-rate-ui";

    /* renamed from: g */
    public static final String f37829g = "ijk-profile-level-ui";

    /* renamed from: h */
    public static final String f37830h = "ijk-pixel-format-ui";

    /* renamed from: i */
    public static final String f37831i = "ijk-resolution-ui";

    /* renamed from: j */
    public static final String f37832j = "ijk-frame-rate-ui";

    /* renamed from: k */
    public static final String f37833k = "ijk-sample-rate-ui";

    /* renamed from: l */
    public static final String f37834l = "ijk-channel-ui";

    /* renamed from: m */
    public static final String f37835m = "h264";

    /* renamed from: o */
    private static final Map<String, AbstractC7660a> f37836o = new HashMap();

    /* renamed from: n */
    public final IjkMediaMeta.C7672a f37837n;

    public IjkMediaFormat(IjkMediaMeta.C7672a aVar) {
        f37836o.put(f37826d, new AbstractC7660a() { // from class: tv.danmaku.ijk.media.player.a.g.1
            @Override // tv.danmaku.ijk.media.player.p359a.IjkMediaFormat.AbstractC7660a
            /* renamed from: a */
            public String mo210a(IjkMediaFormat gVar) {
                return IjkMediaFormat.this.f37837n.m165a(IjkMediaMeta.f38001q);
            }
        });
        f37836o.put(f37827e, new AbstractC7660a() { // from class: tv.danmaku.ijk.media.player.a.g.2
            @Override // tv.danmaku.ijk.media.player.p359a.IjkMediaFormat.AbstractC7660a
            /* renamed from: a */
            public String mo210a(IjkMediaFormat gVar) {
                return IjkMediaFormat.this.f37837n.m165a(IjkMediaMeta.f37998n);
            }
        });
        f37836o.put(f37828f, new AbstractC7660a() { // from class: tv.danmaku.ijk.media.player.a.g.3
            @Override // tv.danmaku.ijk.media.player.p359a.IjkMediaFormat.AbstractC7660a
            /* renamed from: a */
            protected String mo210a(IjkMediaFormat gVar) {
                int a = gVar.mo213a(IjkMediaMeta.f37988d);
                if (a <= 0) {
                    return null;
                }
                return a < 1000 ? String.format(Locale.US, "%d bit/s", Integer.valueOf(a)) : String.format(Locale.US, "%d kb/s", Integer.valueOf(a / 1000));
            }
        });
        f37836o.put(f37829g, new AbstractC7660a() { // from class: tv.danmaku.ijk.media.player.a.g.4
            @Override // tv.danmaku.ijk.media.player.p359a.IjkMediaFormat.AbstractC7660a
            /* renamed from: a */
            protected String mo210a(IjkMediaFormat gVar) {
                String str;
                switch (gVar.mo213a(IjkMediaMeta.f38003s)) {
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
                    case IjkMediaMeta.f37956aP /* 144 */:
                        str = "High 4:4:4";
                        break;
                    case IjkMediaMeta.f37957aQ /* 244 */:
                        str = "High 4:4:4 Predictive";
                        break;
                    case IjkMediaMeta.f37948aH /* 578 */:
                        str = "Constrained Baseline";
                        break;
                    case IjkMediaMeta.f37953aM /* 2158 */:
                        str = "High 10 Intra";
                        break;
                    case IjkMediaMeta.f37955aO /* 2170 */:
                        str = "High 4:2:2 Intra";
                        break;
                    case IjkMediaMeta.f37958aR /* 2292 */:
                        str = "High 4:4:4 Intra";
                        break;
                    default:
                        return null;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                String b = gVar.mo212b(IjkMediaMeta.f37998n);
                if (!TextUtils.isEmpty(b) && b.equalsIgnoreCase(IjkMediaFormat.f37835m)) {
                    int a = gVar.mo213a(IjkMediaMeta.f38000p);
                    if (a < 10) {
                        return sb.toString();
                    }
                    sb.append(" Profile Level ");
                    sb.append((a / 10) % 10);
                    int i = a % 10;
                    if (i != 0) {
                        sb.append(".");
                        sb.append(i);
                    }
                }
                return sb.toString();
            }
        });
        f37836o.put(f37830h, new AbstractC7660a() { // from class: tv.danmaku.ijk.media.player.a.g.5
            @Override // tv.danmaku.ijk.media.player.p359a.IjkMediaFormat.AbstractC7660a
            /* renamed from: a */
            protected String mo210a(IjkMediaFormat gVar) {
                return gVar.mo212b(IjkMediaMeta.f38002r);
            }
        });
        f37836o.put(f37831i, new AbstractC7660a() { // from class: tv.danmaku.ijk.media.player.a.g.6
            @Override // tv.danmaku.ijk.media.player.p359a.IjkMediaFormat.AbstractC7660a
            /* renamed from: a */
            protected String mo210a(IjkMediaFormat gVar) {
                int a = gVar.mo213a("width");
                int a2 = gVar.mo213a("height");
                int a3 = gVar.mo213a(IjkMediaMeta.f38010z);
                int a4 = gVar.mo213a(IjkMediaMeta.f37914A);
                if (a <= 0 || a2 <= 0) {
                    return null;
                }
                return (a3 <= 0 || a4 <= 0) ? String.format(Locale.US, "%d x %d", Integer.valueOf(a), Integer.valueOf(a2)) : String.format(Locale.US, "%d x %d [SAR %d:%d]", Integer.valueOf(a), Integer.valueOf(a2), Integer.valueOf(a3), Integer.valueOf(a4));
            }
        });
        f37836o.put(f37832j, new AbstractC7660a() { // from class: tv.danmaku.ijk.media.player.a.g.7
            @Override // tv.danmaku.ijk.media.player.p359a.IjkMediaFormat.AbstractC7660a
            /* renamed from: a */
            protected String mo210a(IjkMediaFormat gVar) {
                int a = gVar.mo213a(IjkMediaMeta.f38006v);
                int a2 = gVar.mo213a(IjkMediaMeta.f38007w);
                if (a <= 0 || a2 <= 0) {
                    return null;
                }
                return String.valueOf(a / a2);
            }
        });
        f37836o.put(f37833k, new AbstractC7660a() { // from class: tv.danmaku.ijk.media.player.a.g.8
            @Override // tv.danmaku.ijk.media.player.p359a.IjkMediaFormat.AbstractC7660a
            /* renamed from: a */
            protected String mo210a(IjkMediaFormat gVar) {
                int a = gVar.mo213a(IjkMediaMeta.f37915B);
                if (a <= 0) {
                    return null;
                }
                return String.format(Locale.US, "%d Hz", Integer.valueOf(a));
            }
        });
        f37836o.put(f37834l, new AbstractC7660a() { // from class: tv.danmaku.ijk.media.player.a.g.9
            @Override // tv.danmaku.ijk.media.player.p359a.IjkMediaFormat.AbstractC7660a
            /* renamed from: a */
            protected String mo210a(IjkMediaFormat gVar) {
                int a = gVar.mo213a(IjkMediaMeta.f37916C);
                if (a <= 0) {
                    return null;
                }
                long j = a;
                return j == 4 ? "mono" : j == 3 ? "stereo" : String.format(Locale.US, "%x", Integer.valueOf(a));
            }
        });
        this.f37837n = aVar;
    }

    @Override // tv.danmaku.ijk.media.player.p359a.IMediaFormat
    @TargetApi(16)
    /* renamed from: a */
    public int mo213a(String str) {
        IjkMediaMeta.C7672a aVar = this.f37837n;
        if (aVar == null) {
            return 0;
        }
        return aVar.m161b(str);
    }

    @Override // tv.danmaku.ijk.media.player.p359a.IMediaFormat
    /* renamed from: b */
    public String mo212b(String str) {
        if (this.f37837n == null) {
            return null;
        }
        if (f37836o.containsKey(str)) {
            return f37836o.get(str).m209b(this);
        }
        return this.f37837n.m165a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IjkMediaFormat.java */
    /* renamed from: tv.danmaku.ijk.media.player.a.g$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7660a {
        /* renamed from: a */
        protected String m211a() {
            return "N/A";
        }

        /* renamed from: a */
        protected abstract String mo210a(IjkMediaFormat gVar);

        private AbstractC7660a() {
        }

        /* renamed from: b */
        public String m209b(IjkMediaFormat gVar) {
            String a = mo210a(gVar);
            return TextUtils.isEmpty(a) ? m211a() : a;
        }
    }
}
