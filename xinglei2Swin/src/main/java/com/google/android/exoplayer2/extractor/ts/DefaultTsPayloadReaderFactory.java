package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader.EsInfo;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader.Factory;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DefaultTsPayloadReaderFactory implements Factory {
    private static final int DESCRIPTOR_TAG_CAPTION_SERVICE = 134;
    public static final int FLAG_ALLOW_NON_IDR_KEYFRAMES = 1;
    public static final int FLAG_DETECT_ACCESS_UNITS = 8;
    public static final int FLAG_IGNORE_AAC_STREAM = 2;
    public static final int FLAG_IGNORE_H264_STREAM = 4;
    public static final int FLAG_IGNORE_SPLICE_INFO_STREAM = 16;
    public static final int FLAG_OVERRIDE_CAPTION_DESCRIPTORS = 32;
    private final List<Format> closedCaptionFormats;
    private final int flags;

    public DefaultTsPayloadReaderFactory() {
        this(0);
    }

    public DefaultTsPayloadReaderFactory(int i) {
        this(i, Collections.emptyList());
    }

    public DefaultTsPayloadReaderFactory(int i, List<Format> list) {
        this.flags = i;
        if (isSet(32) == 0 && list.isEmpty() != 0) {
            list = Collections.singletonList(Format.createTextSampleFormat(null, MimeTypes.APPLICATION_CEA608, 0, null));
        }
        this.closedCaptionFormats = list;
    }

    public SparseArray<TsPayloadReader> createInitialPayloadReaders() {
        return new SparseArray();
    }

    public TsPayloadReader createPayloadReader(int i, EsInfo esInfo) {
        if (i == 2) {
            return new PesReader(new H262Reader());
        }
        if (i == 3 || i == 4) {
            return new PesReader(new MpegAudioReader(esInfo.language));
        }
        TsPayloadReader tsPayloadReader = null;
        if (i == 15) {
            if (isSet(2) == 0) {
                tsPayloadReader = new PesReader(new AdtsReader(false, esInfo.language));
            }
            return tsPayloadReader;
        } else if (i == 17) {
            if (isSet(2) == 0) {
                tsPayloadReader = new PesReader(new LatmReader(esInfo.language));
            }
            return tsPayloadReader;
        } else if (i == 21) {
            return new PesReader(new Id3Reader());
        } else {
            if (i == 27) {
                if (isSet(4) == 0) {
                    tsPayloadReader = new PesReader(new H264Reader(buildSeiReader(esInfo), isSet(1), isSet(8)));
                }
                return tsPayloadReader;
            } else if (i == 36) {
                return new PesReader(new H265Reader(buildSeiReader(esInfo)));
            } else {
                if (i == 89) {
                    return new PesReader(new DvbSubtitleReader(esInfo.dvbSubtitleInfos));
                }
                if (i != TsExtractor.TS_STREAM_TYPE_DTS) {
                    if (i != 129) {
                        if (i != 130) {
                            if (i == 134) {
                                if (isSet(16) == 0) {
                                    tsPayloadReader = new SectionReader(new SpliceInfoSectionReader());
                                }
                                return tsPayloadReader;
                            } else if (i != TsExtractor.TS_STREAM_TYPE_E_AC3) {
                                return null;
                            }
                        }
                    }
                    return new PesReader(new Ac3Reader(esInfo.language));
                }
                return new PesReader(new DtsReader(esInfo.language));
            }
        }
    }

    private SeiReader buildSeiReader(EsInfo esInfo) {
        if (isSet(32)) {
            return new SeiReader(this.closedCaptionFormats);
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(esInfo.descriptorBytes);
        esInfo = this.closedCaptionFormats;
        while (parsableByteArray.bytesLeft() > 0) {
            int position = parsableByteArray.getPosition() + parsableByteArray.readUnsignedByte();
            if (parsableByteArray.readUnsignedByte() == 134) {
                esInfo = new ArrayList();
                int readUnsignedByte = parsableByteArray.readUnsignedByte() & 31;
                for (int i = 0; i < readUnsignedByte; i++) {
                    int i2;
                    String str;
                    String readString = parsableByteArray.readString(3);
                    int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
                    if (((readUnsignedByte2 & 128) != 0 ? 1 : null) != null) {
                        i2 = readUnsignedByte2 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i2 = 1;
                    }
                    esInfo.add(Format.createTextSampleFormat(null, str, null, -1, 0, readString, i2, null));
                    parsableByteArray.skipBytes(2);
                }
            }
            parsableByteArray.setPosition(position);
        }
        return new SeiReader(esInfo);
    }

    private boolean isSet(int i) {
        return (i & this.flags) != 0;
    }
}
