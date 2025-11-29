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
    public static final MetadataDecoderFactory f15395a = new MetadataDecoderFactory() { // from class: com.google.android.exoplayer2.metadata.b.1
        @Override // com.google.android.exoplayer2.metadata.MetadataDecoderFactory
        /* renamed from: a */
        public boolean mo22538a(Format format) {
            String str = format.f13187h;
            return MimeTypes.f18410V.equals(str) || MimeTypes.f18424ai.equals(str) || MimeTypes.f18422ag.equals(str);
        }

        @Override // com.google.android.exoplayer2.metadata.MetadataDecoderFactory
        /* renamed from: b */
        public MetadataDecoder mo22537b(Format format) {
            char c;
            String str = format.f13187h;
            int hashCode = str.hashCode();
            if (hashCode == -1248341703) {
                if (str.equals(MimeTypes.f18410V)) {
                    c = 0;
                }
                c = 65535;
            } else if (hashCode != 1154383568) {
                if (hashCode == 1652648887 && str.equals(MimeTypes.f18422ag)) {
                    c = 2;
                }
                c = 65535;
            } else {
                if (str.equals(MimeTypes.f18424ai)) {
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
    boolean mo22538a(Format format);

    /* renamed from: b */
    MetadataDecoder mo22537b(Format format);
}
