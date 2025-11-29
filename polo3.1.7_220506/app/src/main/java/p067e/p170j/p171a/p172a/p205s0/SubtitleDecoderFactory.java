package p067e.p170j.p171a.p172a.p205s0;

import com.google.android.exoplayer2.Format;
import p067e.p170j.p171a.p172a.p205s0.p206l.Cea608Decoder;
import p067e.p170j.p171a.p172a.p205s0.p206l.Cea708Decoder;
import p067e.p170j.p171a.p172a.p205s0.p207m.DvbDecoder;
import p067e.p170j.p171a.p172a.p205s0.p208n.PgsDecoder;
import p067e.p170j.p171a.p172a.p205s0.p209o.SsaDecoder;
import p067e.p170j.p171a.p172a.p205s0.p210p.SubripDecoder;
import p067e.p170j.p171a.p172a.p205s0.p211q.TtmlDecoder;
import p067e.p170j.p171a.p172a.p205s0.p212r.Tx3gDecoder;
import p067e.p170j.p171a.p172a.p205s0.p213s.Mp4WebvttDecoder;
import p067e.p170j.p171a.p172a.p205s0.p213s.WebvttDecoder;

/* renamed from: e.j.a.a.s0.g */
/* loaded from: classes.dex */
public interface SubtitleDecoderFactory {

    /* renamed from: a */
    public static final SubtitleDecoderFactory f15747a = new C4576a();

    /* compiled from: SubtitleDecoderFactory.java */
    /* renamed from: e.j.a.a.s0.g$a */
    /* loaded from: classes.dex */
    public static class C4576a implements SubtitleDecoderFactory {
        @Override // p067e.p170j.p171a.p172a.p205s0.SubtitleDecoderFactory
        /* renamed from: a */
        public boolean mo6965a(Format format) {
            String str = format.f3250h;
            return "text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // p067e.p170j.p171a.p172a.p205s0.SubtitleDecoderFactory
        /* renamed from: b */
        public SubtitleDecoder mo6964b(Format format) {
            char c;
            String str = format.f3250h;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 930165504:
                    if (str.equals("application/x-mp4-cea-608")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1566015601:
                    if (str.equals("application/cea-608")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 1566016562:
                    if (str.equals("application/cea-708")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return new WebvttDecoder();
                case 1:
                    return new SsaDecoder(format.f3252j);
                case 2:
                    return new Mp4WebvttDecoder();
                case 3:
                    return new TtmlDecoder();
                case 4:
                    return new SubripDecoder();
                case 5:
                    return new Tx3gDecoder(format.f3252j);
                case 6:
                case 7:
                    return new Cea608Decoder(format.f3250h, format.f3242B);
                case '\b':
                    return new Cea708Decoder(format.f3242B, format.f3252j);
                case '\t':
                    return new DvbDecoder(format.f3252j);
                case '\n':
                    return new PgsDecoder();
                default:
                    throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
            }
        }
    }

    /* renamed from: a */
    boolean mo6965a(Format format);

    /* renamed from: b */
    SubtitleDecoder mo6964b(Format format);
}
