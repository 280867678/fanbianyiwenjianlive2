package p067e.p170j.p171a.p172a.p190o0;

import com.google.android.exoplayer2.Format;
import p067e.p170j.p171a.p172a.p190o0.p191f.EventMessageDecoder;
import p067e.p170j.p171a.p172a.p190o0.p192g.Id3Decoder;
import p067e.p170j.p171a.p172a.p190o0.p193h.SpliceInfoDecoder;

/* renamed from: e.j.a.a.o0.b */
/* loaded from: classes.dex */
public interface MetadataDecoderFactory {

    /* renamed from: a */
    public static final MetadataDecoderFactory f14818a = new C4476a();

    /* compiled from: MetadataDecoderFactory.java */
    /* renamed from: e.j.a.a.o0.b$a */
    /* loaded from: classes.dex */
    public static class C4476a implements MetadataDecoderFactory {
        @Override // p067e.p170j.p171a.p172a.p190o0.MetadataDecoderFactory
        /* renamed from: a */
        public boolean mo7759a(Format format) {
            String str = format.f3250h;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str);
        }

        @Override // p067e.p170j.p171a.p172a.p190o0.MetadataDecoderFactory
        /* renamed from: b */
        public MetadataDecoder mo7758b(Format format) {
            char c;
            String str = format.f3250h;
            int hashCode = str.hashCode();
            if (hashCode == -1248341703) {
                if (str.equals("application/id3")) {
                    c = 0;
                }
                c = 65535;
            } else if (hashCode != 1154383568) {
                if (hashCode == 1652648887 && str.equals("application/x-scte35")) {
                    c = 2;
                }
                c = 65535;
            } else {
                if (str.equals("application/x-emsg")) {
                    c = 1;
                }
                c = 65535;
            }
            if (c == 0) {
                return new Id3Decoder();
            }
            if (c == 1) {
                return new EventMessageDecoder();
            }
            if (c == 2) {
                return new SpliceInfoDecoder();
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
        }
    }

    /* renamed from: a */
    boolean mo7759a(Format format);

    /* renamed from: b */
    MetadataDecoder mo7758b(Format format);
}
