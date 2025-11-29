package com.google.android.exoplayer2.metadata;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.metadata.scte35.SpliceInfoDecoder;
import com.google.android.exoplayer2.util.MimeTypes;

class MetadataDecoderFactory$1 implements MetadataDecoderFactory {
    MetadataDecoderFactory$1() {
    }

    public boolean supportsFormat(Format format) {
        format = format.sampleMimeType;
        if (!(MimeTypes.APPLICATION_ID3.equals(format) || MimeTypes.APPLICATION_EMSG.equals(format))) {
            if (MimeTypes.APPLICATION_SCTE35.equals(format) == null) {
                return null;
            }
        }
        return true;
    }

    public MetadataDecoder createDecoder(Format format) {
        format = format.sampleMimeType;
        int hashCode = format.hashCode();
        if (hashCode != -1248341703) {
            if (hashCode != 1154383568) {
                if (hashCode == 1652648887) {
                    if (format.equals(MimeTypes.APPLICATION_SCTE35) != null) {
                        format = 2;
                        if (format == null) {
                            return new Id3Decoder();
                        }
                        if (format == 1) {
                            return new EventMessageDecoder();
                        }
                        if (format != 2) {
                            return new SpliceInfoDecoder();
                        }
                        throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
                    }
                }
            } else if (format.equals(MimeTypes.APPLICATION_EMSG) != null) {
                format = true;
                if (format == null) {
                    return new Id3Decoder();
                }
                if (format == 1) {
                    return new EventMessageDecoder();
                }
                if (format != 2) {
                    return new SpliceInfoDecoder();
                }
                throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
            }
        } else if (format.equals(MimeTypes.APPLICATION_ID3) != null) {
            format = null;
            if (format == null) {
                return new Id3Decoder();
            }
            if (format == 1) {
                return new EventMessageDecoder();
            }
            if (format != 2) {
                return new SpliceInfoDecoder();
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
        }
        format = -1;
        if (format == null) {
            return new Id3Decoder();
        }
        if (format == 1) {
            return new EventMessageDecoder();
        }
        if (format != 2) {
            return new SpliceInfoDecoder();
        }
        throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
    }
}
