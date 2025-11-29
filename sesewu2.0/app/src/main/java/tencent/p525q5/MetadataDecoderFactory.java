package tencent.p525q5;

import tencent.p556r5.AppInfoTableDecoder;
import tencent.p587s5.EventMessageDecoder;
import tencent.p649u5.IcyDecoder;
import tencent.p679v4.Format;
import tencent.p680v5.Id3Decoder;
import tencent.p742x5.SpliceInfoDecoder;

/* renamed from: tencent.q5.c */
/* loaded from: classes.dex */
public interface MetadataDecoderFactory {

    /* renamed from: a */
    public static final MetadataDecoderFactory f17735a = new C4478a();

    /* compiled from: MetadataDecoderFactory.java */
    /* renamed from: tencent.q5.c$a */
    /* loaded from: classes.dex */
    public class C4478a implements MetadataDecoderFactory {
        @Override // tencent.p525q5.MetadataDecoderFactory
        /* renamed from: a */
        public MetadataDecoder mo4718a(Format y0Var) {
            String str = y0Var.f22205l;
            if (str != null) {
                char c = 65535;
                switch (str.hashCode()) {
                    case -1354451219:
                        if (str.equals("application/vnd.dvb.ait")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1348231605:
                        if (str.equals("application/x-icy")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -1248341703:
                        if (str.equals("application/id3")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1154383568:
                        if (str.equals("application/x-emsg")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 1652648887:
                        if (str.equals("application/x-scte35")) {
                            c = 4;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        return new AppInfoTableDecoder();
                    case 1:
                        return new IcyDecoder();
                    case 2:
                        return new Id3Decoder();
                    case 3:
                        return new EventMessageDecoder();
                    case 4:
                        return new SpliceInfoDecoder();
                }
            }
            String valueOf = String.valueOf(str);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(valueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
        }

        @Override // tencent.p525q5.MetadataDecoderFactory
        /* renamed from: c */
        public boolean mo4717c(Format y0Var) {
            String str = y0Var.f22205l;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }
    }

    /* renamed from: a */
    MetadataDecoder mo4718a(Format y0Var);

    /* renamed from: c */
    boolean mo4717c(Format y0Var);
}
