package tv.danmaku.ijk.media.player.p332a;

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
    public static final String f34308d = "ijk-codec-long-name-ui";

    /* renamed from: e */
    public static final String f34309e = "ijk-codec-name-ui";

    /* renamed from: f */
    public static final String f34310f = "ijk-bit-rate-ui";

    /* renamed from: g */
    public static final String f34311g = "ijk-profile-level-ui";

    /* renamed from: h */
    public static final String f34312h = "ijk-pixel-format-ui";

    /* renamed from: i */
    public static final String f34313i = "ijk-resolution-ui";

    /* renamed from: j */
    public static final String f34314j = "ijk-frame-rate-ui";

    /* renamed from: k */
    public static final String f34315k = "ijk-sample-rate-ui";

    /* renamed from: l */
    public static final String f34316l = "ijk-channel-ui";

    /* renamed from: m */
    public static final String f34317m = "h264";

    /* renamed from: o */
    private static final Map<String, AbstractC6592a> f34318o = new HashMap();

    /* renamed from: n */
    public final IjkMediaMeta.C6604a f34319n;

    public IjkMediaFormat(IjkMediaMeta.C6604a aVar) {
        f34318o.put(f34308d, new AbstractC6592a() { // from class: tv.danmaku.ijk.media.player.a.g.1
            @Override // tv.danmaku.ijk.media.player.p332a.IjkMediaFormat.AbstractC6592a
            /* renamed from: a */
            public String mo210a(IjkMediaFormat gVar) {
                return IjkMediaFormat.this.f34319n.m165a(IjkMediaMeta.f34483q);
            }
        });
        f34318o.put(f34309e, new AbstractC6592a() { // from class: tv.danmaku.ijk.media.player.a.g.2
            @Override // tv.danmaku.ijk.media.player.p332a.IjkMediaFormat.AbstractC6592a
            /* renamed from: a */
            public String mo210a(IjkMediaFormat gVar) {
                return IjkMediaFormat.this.f34319n.m165a(IjkMediaMeta.f34480n);
            }
        });
        f34318o.put(f34310f, new AbstractC6592a() { // from class: tv.danmaku.ijk.media.player.a.g.3
            @Override // tv.danmaku.ijk.media.player.p332a.IjkMediaFormat.AbstractC6592a
            /* renamed from: a */
            protected String mo210a(IjkMediaFormat gVar) {
                int a = gVar.mo213a(IjkMediaMeta.f34470d);
                if (a <= 0) {
                    return null;
                }
                return a < 1000 ? String.format(Locale.US, "%d bit/s", Integer.valueOf(a)) : String.format(Locale.US, "%d kb/s", Integer.valueOf(a / 1000));
            }
        });
        f34318o.put(f34311g, new AbstractC6592a() { // from class: tv.danmaku.ijk.media.player.a.g.4
            @Override // tv.danmaku.ijk.media.player.p332a.IjkMediaFormat.AbstractC6592a
            /* renamed from: a */
            protected String mo210a(IjkMediaFormat gVar) {
                String str;
                switch (gVar.mo213a(IjkMediaMeta.f34485s)) {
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
                    case IjkMediaMeta.f34438aP /* 144 */:
                        str = "High 4:4:4";
                        break;
                    case IjkMediaMeta.f34439aQ /* 244 */:
                        str = "High 4:4:4 Predictive";
                        break;
                    case IjkMediaMeta.f34430aH /* 578 */:
                        str = "Constrained Baseline";
                        break;
                    case IjkMediaMeta.f34435aM /* 2158 */:
                        str = "High 10 Intra";
                        break;
                    case IjkMediaMeta.f34437aO /* 2170 */:
                        str = "High 4:2:2 Intra";
                        break;
                    case IjkMediaMeta.f34440aR /* 2292 */:
                        str = "High 4:4:4 Intra";
                        break;
                    default:
                        return null;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                String b = gVar.mo212b(IjkMediaMeta.f34480n);
                if (!TextUtils.isEmpty(b) && b.equalsIgnoreCase(IjkMediaFormat.f34317m)) {
                    int a = gVar.mo213a(IjkMediaMeta.f34482p);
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
        f34318o.put(f34312h, new AbstractC6592a() { // from class: tv.danmaku.ijk.media.player.a.g.5
            @Override // tv.danmaku.ijk.media.player.p332a.IjkMediaFormat.AbstractC6592a
            /* renamed from: a */
            protected String mo210a(IjkMediaFormat gVar) {
                return gVar.mo212b(IjkMediaMeta.f34484r);
            }
        });
        f34318o.put(f34313i, new AbstractC6592a() { // from class: tv.danmaku.ijk.media.player.a.g.6
            @Override // tv.danmaku.ijk.media.player.p332a.IjkMediaFormat.AbstractC6592a
            /* renamed from: a */
            protected String mo210a(IjkMediaFormat gVar) {
                int a = gVar.mo213a("width");
                int a2 = gVar.mo213a("height");
                int a3 = gVar.mo213a(IjkMediaMeta.f34492z);
                int a4 = gVar.mo213a(IjkMediaMeta.f34396A);
                if (a <= 0 || a2 <= 0) {
                    return null;
                }
                return (a3 <= 0 || a4 <= 0) ? String.format(Locale.US, "%d x %d", Integer.valueOf(a), Integer.valueOf(a2)) : String.format(Locale.US, "%d x %d [SAR %d:%d]", Integer.valueOf(a), Integer.valueOf(a2), Integer.valueOf(a3), Integer.valueOf(a4));
            }
        });
        f34318o.put(f34314j, new AbstractC6592a() { // from class: tv.danmaku.ijk.media.player.a.g.7
            @Override // tv.danmaku.ijk.media.player.p332a.IjkMediaFormat.AbstractC6592a
            /* renamed from: a */
            protected String mo210a(IjkMediaFormat gVar) {
                int a = gVar.mo213a(IjkMediaMeta.f34488v);
                int a2 = gVar.mo213a(IjkMediaMeta.f34489w);
                if (a <= 0 || a2 <= 0) {
                    return null;
                }
                return String.valueOf(a / a2);
            }
        });
        f34318o.put(f34315k, new AbstractC6592a() { // from class: tv.danmaku.ijk.media.player.a.g.8
            @Override // tv.danmaku.ijk.media.player.p332a.IjkMediaFormat.AbstractC6592a
            /* renamed from: a */
            protected String mo210a(IjkMediaFormat gVar) {
                int a = gVar.mo213a(IjkMediaMeta.f34397B);
                if (a <= 0) {
                    return null;
                }
                return String.format(Locale.US, "%d Hz", Integer.valueOf(a));
            }
        });
        f34318o.put(f34316l, new AbstractC6592a() { // from class: tv.danmaku.ijk.media.player.a.g.9
            @Override // tv.danmaku.ijk.media.player.p332a.IjkMediaFormat.AbstractC6592a
            /* renamed from: a */
            protected String mo210a(IjkMediaFormat gVar) {
                int a = gVar.mo213a(IjkMediaMeta.f34398C);
                if (a <= 0) {
                    return null;
                }
                long j = a;
                return j == 4 ? "mono" : j == 3 ? "stereo" : String.format(Locale.US, "%x", Integer.valueOf(a));
            }
        });
        this.f34319n = aVar;
    }

    @Override // tv.danmaku.ijk.media.player.p332a.IMediaFormat
    @TargetApi(16)
    /* renamed from: a */
    public int mo213a(String str) {
        IjkMediaMeta.C6604a aVar = this.f34319n;
        if (aVar == null) {
            return 0;
        }
        return aVar.m161b(str);
    }

    @Override // tv.danmaku.ijk.media.player.p332a.IMediaFormat
    /* renamed from: b */
    public String mo212b(String str) {
        if (this.f34319n == null) {
            return null;
        }
        if (f34318o.containsKey(str)) {
            return f34318o.get(str).m209b(this);
        }
        return this.f34319n.m165a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IjkMediaFormat.java */
    /* renamed from: tv.danmaku.ijk.media.player.a.g$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6592a {
        /* renamed from: a */
        protected String m211a() {
            return "N/A";
        }

        /* renamed from: a */
        protected abstract String mo210a(IjkMediaFormat gVar);

        private AbstractC6592a() {
        }

        /* renamed from: b */
        public String m209b(IjkMediaFormat gVar) {
            String a = mo210a(gVar);
            return TextUtils.isEmpty(a) ? m211a() : a;
        }
    }
}
