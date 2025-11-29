package e.j.a.a.s0;

import com.google.android.exoplayer2.Format;
import e.j.a.a.s0.l.c;
import e.j.a.a.s0.s.b;

/* compiled from: SubtitleDecoderFactory.java */
/* loaded from: classes.dex */
public interface g {

    /* renamed from: a  reason: collision with root package name */
    public static final g f10392a = new a();

    /* compiled from: SubtitleDecoderFactory.java */
    /* loaded from: classes.dex */
    public static class a implements g {
        @Override // e.j.a.a.s0.g
        public boolean a(Format format) {
            String str = format.f2379h;
            return "text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // e.j.a.a.s0.g
        public f b(Format format) {
            char c2;
            String str = format.f2379h;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c2 = '\t';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c2 = '\n';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 930165504:
                    if (str.equals("application/x-mp4-cea-608")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1566015601:
                    if (str.equals("application/cea-608")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1566016562:
                    if (str.equals("application/cea-708")) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    return new e.j.a.a.s0.s.g();
                case 1:
                    return new e.j.a.a.s0.o.a(format.j);
                case 2:
                    return new b();
                case 3:
                    return new e.j.a.a.s0.q.a();
                case 4:
                    return new e.j.a.a.s0.p.a();
                case 5:
                    return new e.j.a.a.s0.r.a(format.j);
                case 6:
                case 7:
                    return new e.j.a.a.s0.l.a(format.f2379h, format.B);
                case '\b':
                    return new c(format.B, format.j);
                case '\t':
                    return new e.j.a.a.s0.m.a(format.j);
                case '\n':
                    return new e.j.a.a.s0.n.a();
                default:
                    throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
            }
        }
    }

    boolean a(Format format);

    f b(Format format);
}
