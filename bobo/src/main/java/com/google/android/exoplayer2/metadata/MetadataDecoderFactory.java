package com.google.android.exoplayer2.metadata;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.metadata.scte35.SpliceInfoDecoder;
import com.google.android.exoplayer2.util.MimeTypes;

public interface MetadataDecoderFactory {
    public static final MetadataDecoderFactory DEFAULT = new MetadataDecoderFactory() {
        /* class com.google.android.exoplayer2.metadata.MetadataDecoderFactory.AnonymousClass1 */

        @Override // com.google.android.exoplayer2.metadata.MetadataDecoderFactory
        public boolean supportsFormat(Format format) {
            String str = format.sampleMimeType;
            return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str);
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x0039  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0051  */
        @Override // com.google.android.exoplayer2.metadata.MetadataDecoderFactory
        public MetadataDecoder createDecoder(Format format) {
            char c;
            String str = format.sampleMimeType;
            int hashCode = str.hashCode();
            if (hashCode != -1248341703) {
                if (hashCode != 1154383568) {
                    if (hashCode == 1652648887 && str.equals(MimeTypes.APPLICATION_SCTE35)) {
                        c = 2;
                        if (c != 0) {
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
                } else if (str.equals(MimeTypes.APPLICATION_EMSG)) {
                    c = 1;
                    if (c != 0) {
                    }
                }
            } else if (str.equals(MimeTypes.APPLICATION_ID3)) {
                c = 0;
                if (c != 0) {
                }
            }
            c = 65535;
            if (c != 0) {
            }
        }
    };

    MetadataDecoder createDecoder(Format format);

    boolean supportsFormat(Format format);
}
