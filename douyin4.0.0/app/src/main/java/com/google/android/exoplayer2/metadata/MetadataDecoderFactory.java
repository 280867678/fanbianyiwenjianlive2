package com.google.android.exoplayer2.metadata;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.metadata.scte35.SpliceInfoDecoder;
import com.google.android.exoplayer2.util.MimeTypes;

/* renamed from: com.google.android.exoplayer2.metadata.b */
/* loaded from: classes.dex */
public interface MetadataDecoderFactory {

    /* renamed from: a */
    public static final MetadataDecoderFactory f17421a = new MetadataDecoderFactory() { // from class: com.google.android.exoplayer2.metadata.b.1
        @Override // com.google.android.exoplayer2.metadata.MetadataDecoderFactory
        /* renamed from: a */
        public boolean mo25123a(Format format) {
            String str = format.f15213h;
            return MimeTypes.f20436V.equals(str) || MimeTypes.f20450ai.equals(str) || MimeTypes.f20448ag.equals(str);
        }

        @Override // com.google.android.exoplayer2.metadata.MetadataDecoderFactory
        /* renamed from: b */
        public MetadataDecoder mo25122b(Format format) {
            char c;
            String str = format.f15213h;
            int hashCode = str.hashCode();
            if (hashCode == -1248341703) {
                if (str.equals(MimeTypes.f20436V)) {
                    c = 0;
                }
                c = 65535;
            } else if (hashCode != 1154383568) {
                if (hashCode == 1652648887 && str.equals(MimeTypes.f20448ag)) {
                    c = 2;
                }
                c = 65535;
            } else {
                if (str.equals(MimeTypes.f20450ai)) {
                    c = 1;
                }
                c = 65535;
            }
            switch (c) {
                case 0:
                    return new Id3Decoder();
                case 1:
                    return new EventMessageDecoder();
                case 2:
                    return new SpliceInfoDecoder();
                default:
                    throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
            }
        }
    };

    /* renamed from: a */
    boolean mo25123a(Format format);

    /* renamed from: b */
    MetadataDecoder mo25122b(Format format);
}
