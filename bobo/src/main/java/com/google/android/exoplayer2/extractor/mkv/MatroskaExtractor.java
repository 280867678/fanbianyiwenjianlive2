package com.google.android.exoplayer2.extractor.mkv;

import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.exoplayer2.video.HevcConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

public final class MatroskaExtractor implements Extractor {
    private static final int BLOCK_STATE_DATA;
    private static final int BLOCK_STATE_HEADER;
    private static final int BLOCK_STATE_START;
    private static final String CODEC_ID_AAC;
    private static final String CODEC_ID_AC3;
    private static final String CODEC_ID_ACM;
    private static final String CODEC_ID_ASS;
    private static final String CODEC_ID_DTS;
    private static final String CODEC_ID_DTS_EXPRESS;
    private static final String CODEC_ID_DTS_LOSSLESS;
    private static final String CODEC_ID_DVBSUB;
    private static final String CODEC_ID_E_AC3;
    private static final String CODEC_ID_FLAC;
    private static final String CODEC_ID_FOURCC;
    private static final String CODEC_ID_H264;
    private static final String CODEC_ID_H265;
    private static final String CODEC_ID_MP2;
    private static final String CODEC_ID_MP3;
    private static final String CODEC_ID_MPEG2;
    private static final String CODEC_ID_MPEG4_AP;
    private static final String CODEC_ID_MPEG4_ASP;
    private static final String CODEC_ID_MPEG4_SP;
    private static final String CODEC_ID_OPUS;
    private static final String CODEC_ID_PCM_INT_LIT;
    private static final String CODEC_ID_PGS;
    private static final String CODEC_ID_SUBRIP;
    private static final String CODEC_ID_THEORA;
    private static final String CODEC_ID_TRUEHD;
    private static final String CODEC_ID_VOBSUB;
    private static final String CODEC_ID_VORBIS;
    private static final String CODEC_ID_VP8;
    private static final String CODEC_ID_VP9;
    private static final String DOC_TYPE_MATROSKA;
    private static final String DOC_TYPE_WEBM;
    private static final int ENCRYPTION_IV_SIZE;
    public static final ExtractorsFactory FACTORY = $$Lambda$MatroskaExtractor$jNXW0tyYIOPE6N2jicocV6rRvBs.INSTANCE;
    public static final int FLAG_DISABLE_SEEK_FOR_CUES;
    private static final int FOURCC_COMPRESSION_DIVX;
    private static final int FOURCC_COMPRESSION_VC1;
    private static final int ID_AUDIO;
    private static final int ID_AUDIO_BIT_DEPTH;
    private static final int ID_BLOCK;
    private static final int ID_BLOCK_DURATION;
    private static final int ID_BLOCK_GROUP;
    private static final int ID_CHANNELS;
    private static final int ID_CLUSTER;
    private static final int ID_CODEC_DELAY;
    private static final int ID_CODEC_ID;
    private static final int ID_CODEC_PRIVATE;
    private static final int ID_COLOUR;
    private static final int ID_COLOUR_PRIMARIES;
    private static final int ID_COLOUR_RANGE;
    private static final int ID_COLOUR_TRANSFER;
    private static final int ID_CONTENT_COMPRESSION;
    private static final int ID_CONTENT_COMPRESSION_ALGORITHM;
    private static final int ID_CONTENT_COMPRESSION_SETTINGS;
    private static final int ID_CONTENT_ENCODING;
    private static final int ID_CONTENT_ENCODINGS;
    private static final int ID_CONTENT_ENCODING_ORDER;
    private static final int ID_CONTENT_ENCODING_SCOPE;
    private static final int ID_CONTENT_ENCRYPTION;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE;
    private static final int ID_CONTENT_ENCRYPTION_ALGORITHM;
    private static final int ID_CONTENT_ENCRYPTION_KEY_ID;
    private static final int ID_CUES;
    private static final int ID_CUE_CLUSTER_POSITION;
    private static final int ID_CUE_POINT;
    private static final int ID_CUE_TIME;
    private static final int ID_CUE_TRACK_POSITIONS;
    private static final int ID_DEFAULT_DURATION;
    private static final int ID_DISPLAY_HEIGHT;
    private static final int ID_DISPLAY_UNIT;
    private static final int ID_DISPLAY_WIDTH;
    private static final int ID_DOC_TYPE;
    private static final int ID_DOC_TYPE_READ_VERSION;
    private static final int ID_DURATION;
    private static final int ID_EBML;
    private static final int ID_EBML_READ_VERSION;
    private static final int ID_FLAG_DEFAULT;
    private static final int ID_FLAG_FORCED;
    private static final int ID_INFO;
    private static final int ID_LANGUAGE;
    private static final int ID_LUMNINANCE_MAX;
    private static final int ID_LUMNINANCE_MIN;
    private static final int ID_MASTERING_METADATA;
    private static final int ID_MAX_CLL;
    private static final int ID_MAX_FALL;
    private static final int ID_NAME;
    private static final int ID_PIXEL_HEIGHT;
    private static final int ID_PIXEL_WIDTH;
    private static final int ID_PRIMARY_B_CHROMATICITY_X;
    private static final int ID_PRIMARY_B_CHROMATICITY_Y;
    private static final int ID_PRIMARY_G_CHROMATICITY_X;
    private static final int ID_PRIMARY_G_CHROMATICITY_Y;
    private static final int ID_PRIMARY_R_CHROMATICITY_X;
    private static final int ID_PRIMARY_R_CHROMATICITY_Y;
    private static final int ID_PROJECTION;
    private static final int ID_PROJECTION_POSE_PITCH;
    private static final int ID_PROJECTION_POSE_ROLL;
    private static final int ID_PROJECTION_POSE_YAW;
    private static final int ID_PROJECTION_PRIVATE;
    private static final int ID_PROJECTION_TYPE;
    private static final int ID_REFERENCE_BLOCK;
    private static final int ID_SAMPLING_FREQUENCY;
    private static final int ID_SEEK;
    private static final int ID_SEEK_HEAD;
    private static final int ID_SEEK_ID;
    private static final int ID_SEEK_POSITION;
    private static final int ID_SEEK_PRE_ROLL;
    private static final int ID_SEGMENT;
    private static final int ID_SEGMENT_INFO;
    private static final int ID_SIMPLE_BLOCK;
    private static final int ID_STEREO_MODE;
    private static final int ID_TIMECODE_SCALE;
    private static final int ID_TIME_CODE;
    private static final int ID_TRACKS;
    private static final int ID_TRACK_ENTRY;
    private static final int ID_TRACK_NUMBER;
    private static final int ID_TRACK_TYPE;
    private static final int ID_VIDEO;
    private static final int ID_WHITE_POINT_CHROMATICITY_X;
    private static final int ID_WHITE_POINT_CHROMATICITY_Y;
    private static final int LACING_EBML;
    private static final int LACING_FIXED_SIZE;
    private static final int LACING_NONE;
    private static final int LACING_XIPH;
    private static final int OPUS_MAX_INPUT_SIZE;
    private static final byte[] SSA_DIALOGUE_FORMAT = Util.getUtf8Bytes("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] SSA_PREFIX = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final int SSA_PREFIX_END_TIMECODE_OFFSET;
    private static final byte[] SSA_TIMECODE_EMPTY = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final String SSA_TIMECODE_FORMAT;
    private static final long SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR;
    private static final byte[] SUBRIP_PREFIX = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final int SUBRIP_PREFIX_END_TIMECODE_OFFSET;
    private static final byte[] SUBRIP_TIMECODE_EMPTY = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final String SUBRIP_TIMECODE_FORMAT;
    private static final long SUBRIP_TIMECODE_LAST_VALUE_SCALING_FACTOR;
    private static final String TAG;
    private static final int TRACK_TYPE_AUDIO;
    private static final int UNSET_ENTRY_ID;
    private static final int VORBIS_MAX_INPUT_SIZE;
    private static final int WAVE_FORMAT_EXTENSIBLE;
    private static final int WAVE_FORMAT_PCM;
    private static final int WAVE_FORMAT_SIZE;
    private static final UUID WAVE_SUBFORMAT_PCM = new UUID(72057594037932032L, -9223371306706625679L);
    private long blockDurationUs;
    private int blockFlags;
    private int blockLacingSampleCount;
    private int blockLacingSampleIndex;
    private int[] blockLacingSampleSizes;
    private int blockState;
    private long blockTimeUs;
    private int blockTrackNumber;
    private int blockTrackNumberLength;
    private long clusterTimecodeUs;
    private LongArray cueClusterPositions;
    private LongArray cueTimesUs;
    private long cuesContentPosition;
    private Track currentTrack;
    private long durationTimecode;
    private long durationUs;
    private final ParsableByteArray encryptionInitializationVector;
    private final ParsableByteArray encryptionSubsampleData;
    private ByteBuffer encryptionSubsampleDataBuffer;
    private ExtractorOutput extractorOutput;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private final EbmlReader reader;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private boolean sampleEncodingHandled;
    private boolean sampleInitializationVectorRead;
    private int samplePartitionCount;
    private boolean samplePartitionCountRead;
    private boolean sampleRead;
    private boolean sampleSeenReferenceBlock;
    private byte sampleSignalByte;
    private boolean sampleSignalByteRead;
    private final ParsableByteArray sampleStrippedBytes;
    private final ParsableByteArray scratch;
    private int seekEntryId;
    private final ParsableByteArray seekEntryIdBytes;
    private long seekEntryPosition;
    private boolean seekForCues;
    private final boolean seekForCuesEnabled;
    private long seekPositionAfterBuildingCues;
    private boolean seenClusterPositionForCurrentCuePoint;
    private long segmentContentPosition;
    private long segmentContentSize;
    private boolean sentSeekMap;
    private final ParsableByteArray subtitleSample;
    private long timecodeScale;
    private final SparseArray<Track> tracks;
    private final VarintReader varintReader;
    private final ParsableByteArray vorbisNumPageSamples;

    public @interface Flags {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    static /* synthetic */ Extractor[] lambda$static$0() {
        return new Extractor[]{new MatroskaExtractor()};
    }

    public MatroskaExtractor() {
        this(0);
    }

    public MatroskaExtractor(int i) {
        this(new DefaultEbmlReader(), i);
    }

    MatroskaExtractor(EbmlReader ebmlReader, int i) {
        this.segmentContentPosition = -1;
        this.timecodeScale = C.TIME_UNSET;
        this.durationTimecode = C.TIME_UNSET;
        this.durationUs = C.TIME_UNSET;
        this.cuesContentPosition = -1;
        this.seekPositionAfterBuildingCues = -1;
        this.clusterTimecodeUs = C.TIME_UNSET;
        this.reader = ebmlReader;
        this.reader.init(new InnerEbmlReaderOutput());
        this.seekForCuesEnabled = (i & 1) != 0 ? false : true;
        this.varintReader = new VarintReader();
        this.tracks = new SparseArray<>();
        this.scratch = new ParsableByteArray(4);
        this.vorbisNumPageSamples = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.seekEntryIdBytes = new ParsableByteArray(4);
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
        this.sampleStrippedBytes = new ParsableByteArray();
        this.subtitleSample = new ParsableByteArray();
        this.encryptionInitializationVector = new ParsableByteArray(8);
        this.encryptionSubsampleData = new ParsableByteArray();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput) {
        return new Sniffer().sniff(extractorInput);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(ExtractorOutput extractorOutput2) {
        this.extractorOutput = extractorOutput2;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        this.clusterTimecodeUs = C.TIME_UNSET;
        this.blockState = 0;
        this.reader.reset();
        this.varintReader.reset();
        resetSample();
        for (int i = 0; i < this.tracks.size(); i++) {
            this.tracks.valueAt(i).reset();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        this.sampleRead = false;
        boolean z = true;
        while (z && !this.sampleRead) {
            z = this.reader.read(extractorInput);
            if (z && maybeSeekForCues(positionHolder, extractorInput.getPosition())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i = 0; i < this.tracks.size(); i++) {
            this.tracks.valueAt(i).outputPendingSampleMetadata();
        }
        return -1;
    }

    public void startMasterElement(int i, long j, long j2) {
        if (i == 160) {
            this.sampleSeenReferenceBlock = false;
        } else if (i == 174) {
            this.currentTrack = new Track();
        } else if (i == 187) {
            this.seenClusterPositionForCurrentCuePoint = false;
        } else if (i == ID_SEEK) {
            this.seekEntryId = -1;
            this.seekEntryPosition = -1;
        } else if (i == ID_CONTENT_ENCRYPTION) {
            this.currentTrack.hasContentEncryption = true;
        } else if (i == ID_MASTERING_METADATA) {
            this.currentTrack.hasColorInfo = true;
        } else if (i == ID_CONTENT_ENCODING) {
        } else {
            if (i == ID_SEGMENT) {
                long j3 = this.segmentContentPosition;
                if (j3 == -1 || j3 == j) {
                    this.segmentContentPosition = j;
                    this.segmentContentSize = j2;
                    return;
                }
                throw new ParserException("Multiple Segment elements not supported");
            } else if (i == ID_CUES) {
                this.cueTimesUs = new LongArray();
                this.cueClusterPositions = new LongArray();
            } else if (i != ID_CLUSTER || this.sentSeekMap) {
            } else {
                if (!this.seekForCuesEnabled || this.cuesContentPosition == -1) {
                    this.extractorOutput.seekMap(new SeekMap.Unseekable(this.durationUs));
                    this.sentSeekMap = true;
                    return;
                }
                this.seekForCues = true;
            }
        }
    }

    public void endMasterElement(int i) {
        if (i != 160) {
            if (i == 174) {
                if (isCodecSupported(this.currentTrack.codecId)) {
                    Track track = this.currentTrack;
                    track.initializeOutput(this.extractorOutput, track.number);
                    this.tracks.put(this.currentTrack.number, this.currentTrack);
                }
                this.currentTrack = null;
            } else if (i == ID_SEEK) {
                int i2 = this.seekEntryId;
                if (i2 != -1) {
                    long j = this.seekEntryPosition;
                    if (j != -1) {
                        if (i2 == ID_CUES) {
                            this.cuesContentPosition = j;
                            return;
                        }
                        return;
                    }
                }
                throw new ParserException("Mandatory element SeekID or SeekPosition not found");
            } else if (i != ID_CONTENT_ENCODING) {
                if (i != ID_CONTENT_ENCODINGS) {
                    if (i == 357149030) {
                        if (this.timecodeScale == C.TIME_UNSET) {
                            this.timecodeScale = 1000000;
                        }
                        long j2 = this.durationTimecode;
                        if (j2 != C.TIME_UNSET) {
                            this.durationUs = scaleTimecodeToUs(j2);
                        }
                    } else if (i != ID_TRACKS) {
                        if (i == ID_CUES && !this.sentSeekMap) {
                            this.extractorOutput.seekMap(buildSeekMap());
                            this.sentSeekMap = true;
                        }
                    } else if (this.tracks.size() != 0) {
                        this.extractorOutput.endTracks();
                    } else {
                        throw new ParserException("No valid tracks were found");
                    }
                } else if (this.currentTrack.hasContentEncryption && this.currentTrack.sampleStrippedBytes != null) {
                    throw new ParserException("Combining encryption and compression is not supported");
                }
            } else if (!this.currentTrack.hasContentEncryption) {
            } else {
                if (this.currentTrack.cryptoData != null) {
                    this.currentTrack.drmInitData = new DrmInitData(new DrmInitData.SchemeData(C.UUID_NIL, MimeTypes.VIDEO_WEBM, this.currentTrack.cryptoData.encryptionKey));
                    return;
                }
                throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
            }
        } else if (this.blockState == 2) {
            if (!this.sampleSeenReferenceBlock) {
                this.blockFlags |= 1;
            }
            commitSampleToOutput(this.tracks.get(this.blockTrackNumber), this.blockTimeUs);
            this.blockState = 0;
        }
    }

    public void integerElement(int i, long j) {
        if (i != ID_CONTENT_ENCODING_ORDER) {
            if (i != ID_CONTENT_ENCODING_SCOPE) {
                boolean z = false;
                switch (i) {
                    case 131:
                        this.currentTrack.type = (int) j;
                        return;
                    case 136:
                        Track track = this.currentTrack;
                        if (j == 1) {
                            z = true;
                        }
                        track.flagDefault = z;
                        return;
                    case 155:
                        this.blockDurationUs = scaleTimecodeToUs(j);
                        return;
                    case 159:
                        this.currentTrack.channelCount = (int) j;
                        return;
                    case 176:
                        this.currentTrack.width = (int) j;
                        return;
                    case 179:
                        this.cueTimesUs.add(scaleTimecodeToUs(j));
                        return;
                    case 186:
                        this.currentTrack.height = (int) j;
                        return;
                    case 215:
                        this.currentTrack.number = (int) j;
                        return;
                    case 231:
                        this.clusterTimecodeUs = scaleTimecodeToUs(j);
                        return;
                    case 241:
                        if (!this.seenClusterPositionForCurrentCuePoint) {
                            this.cueClusterPositions.add(j);
                            this.seenClusterPositionForCurrentCuePoint = true;
                            return;
                        }
                        return;
                    case ID_REFERENCE_BLOCK:
                        this.sampleSeenReferenceBlock = true;
                        return;
                    case ID_CONTENT_COMPRESSION_ALGORITHM:
                        if (j != 3) {
                            throw new ParserException("ContentCompAlgo " + j + " not supported");
                        }
                        return;
                    case ID_DOC_TYPE_READ_VERSION:
                        if (j < 1 || j > 2) {
                            throw new ParserException("DocTypeReadVersion " + j + " not supported");
                        }
                        return;
                    case ID_EBML_READ_VERSION:
                        if (j != 1) {
                            throw new ParserException("EBMLReadVersion " + j + " not supported");
                        }
                        return;
                    case ID_CONTENT_ENCRYPTION_ALGORITHM:
                        if (j != 5) {
                            throw new ParserException("ContentEncAlgo " + j + " not supported");
                        }
                        return;
                    case ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE:
                        if (j != 1) {
                            throw new ParserException("AESSettingsCipherMode " + j + " not supported");
                        }
                        return;
                    case ID_SEEK_POSITION:
                        this.seekEntryPosition = j + this.segmentContentPosition;
                        return;
                    case ID_STEREO_MODE:
                        int i2 = (int) j;
                        if (i2 == 0) {
                            this.currentTrack.stereoMode = 0;
                            return;
                        } else if (i2 == 1) {
                            this.currentTrack.stereoMode = 2;
                            return;
                        } else if (i2 == 3) {
                            this.currentTrack.stereoMode = 1;
                            return;
                        } else if (i2 == 15) {
                            this.currentTrack.stereoMode = 3;
                            return;
                        } else {
                            return;
                        }
                    case ID_DISPLAY_WIDTH:
                        this.currentTrack.displayWidth = (int) j;
                        return;
                    case ID_DISPLAY_UNIT:
                        this.currentTrack.displayUnit = (int) j;
                        return;
                    case ID_DISPLAY_HEIGHT:
                        this.currentTrack.displayHeight = (int) j;
                        return;
                    case ID_FLAG_FORCED:
                        Track track2 = this.currentTrack;
                        if (j == 1) {
                            z = true;
                        }
                        track2.flagForced = z;
                        return;
                    case ID_CODEC_DELAY:
                        this.currentTrack.codecDelayNs = j;
                        return;
                    case ID_SEEK_PRE_ROLL:
                        this.currentTrack.seekPreRollNs = j;
                        return;
                    case ID_AUDIO_BIT_DEPTH:
                        this.currentTrack.audioBitDepth = (int) j;
                        return;
                    case ID_PROJECTION_TYPE:
                        int i3 = (int) j;
                        if (i3 == 0) {
                            this.currentTrack.projectionType = 0;
                            return;
                        } else if (i3 == 1) {
                            this.currentTrack.projectionType = 1;
                            return;
                        } else if (i3 == 2) {
                            this.currentTrack.projectionType = 2;
                            return;
                        } else if (i3 == 3) {
                            this.currentTrack.projectionType = 3;
                            return;
                        } else {
                            return;
                        }
                    case ID_DEFAULT_DURATION:
                        this.currentTrack.defaultSampleDurationNs = (int) j;
                        return;
                    case ID_TIMECODE_SCALE:
                        this.timecodeScale = j;
                        return;
                    default:
                        switch (i) {
                            case ID_COLOUR_RANGE:
                                int i4 = (int) j;
                                if (i4 == 1) {
                                    this.currentTrack.colorRange = 2;
                                    return;
                                } else if (i4 == 2) {
                                    this.currentTrack.colorRange = 1;
                                    return;
                                } else {
                                    return;
                                }
                            case ID_COLOUR_TRANSFER:
                                int i5 = (int) j;
                                if (i5 != 1) {
                                    if (i5 == 16) {
                                        this.currentTrack.colorTransfer = 6;
                                        return;
                                    } else if (i5 == 18) {
                                        this.currentTrack.colorTransfer = 7;
                                        return;
                                    } else if (!(i5 == 6 || i5 == 7)) {
                                        return;
                                    }
                                }
                                this.currentTrack.colorTransfer = 3;
                                return;
                            case ID_COLOUR_PRIMARIES:
                                Track track3 = this.currentTrack;
                                track3.hasColorInfo = true;
                                int i6 = (int) j;
                                if (i6 == 1) {
                                    track3.colorSpace = 1;
                                    return;
                                } else if (i6 == 9) {
                                    track3.colorSpace = 6;
                                    return;
                                } else if (i6 == 4 || i6 == 5 || i6 == 6 || i6 == 7) {
                                    this.currentTrack.colorSpace = 2;
                                    return;
                                } else {
                                    return;
                                }
                            case ID_MAX_CLL:
                                this.currentTrack.maxContentLuminance = (int) j;
                                return;
                            case ID_MAX_FALL:
                                this.currentTrack.maxFrameAverageLuminance = (int) j;
                                return;
                            default:
                                return;
                        }
                }
            } else if (j != 1) {
                throw new ParserException("ContentEncodingScope " + j + " not supported");
            }
        } else if (j != 0) {
            throw new ParserException("ContentEncodingOrder " + j + " not supported");
        }
    }

    public void floatElement(int i, double d) {
        if (i == 181) {
            this.currentTrack.sampleRate = (int) d;
        } else if (i != ID_DURATION) {
            switch (i) {
                case ID_PRIMARY_R_CHROMATICITY_X:
                    this.currentTrack.primaryRChromaticityX = (float) d;
                    return;
                case ID_PRIMARY_R_CHROMATICITY_Y:
                    this.currentTrack.primaryRChromaticityY = (float) d;
                    return;
                case ID_PRIMARY_G_CHROMATICITY_X:
                    this.currentTrack.primaryGChromaticityX = (float) d;
                    return;
                case ID_PRIMARY_G_CHROMATICITY_Y:
                    this.currentTrack.primaryGChromaticityY = (float) d;
                    return;
                case ID_PRIMARY_B_CHROMATICITY_X:
                    this.currentTrack.primaryBChromaticityX = (float) d;
                    return;
                case ID_PRIMARY_B_CHROMATICITY_Y:
                    this.currentTrack.primaryBChromaticityY = (float) d;
                    return;
                case ID_WHITE_POINT_CHROMATICITY_X:
                    this.currentTrack.whitePointChromaticityX = (float) d;
                    return;
                case ID_WHITE_POINT_CHROMATICITY_Y:
                    this.currentTrack.whitePointChromaticityY = (float) d;
                    return;
                case ID_LUMNINANCE_MAX:
                    this.currentTrack.maxMasteringLuminance = (float) d;
                    return;
                case ID_LUMNINANCE_MIN:
                    this.currentTrack.minMasteringLuminance = (float) d;
                    return;
                default:
                    switch (i) {
                        case ID_PROJECTION_POSE_YAW:
                            this.currentTrack.projectionPoseYaw = (float) d;
                            return;
                        case ID_PROJECTION_POSE_PITCH:
                            this.currentTrack.projectionPosePitch = (float) d;
                            return;
                        case ID_PROJECTION_POSE_ROLL:
                            this.currentTrack.projectionPoseRoll = (float) d;
                            return;
                        default:
                            return;
                    }
            }
        } else {
            this.durationTimecode = (long) d;
        }
    }

    public void stringElement(int i, String str) {
        if (i == 134) {
            this.currentTrack.codecId = str;
        } else if (i != ID_DOC_TYPE) {
            if (i == ID_NAME) {
                this.currentTrack.name = str;
            } else if (i == ID_LANGUAGE) {
                this.currentTrack.language = str;
            }
        } else if (!DOC_TYPE_WEBM.equals(str) && !DOC_TYPE_MATROSKA.equals(str)) {
            throw new ParserException("DocType " + str + " not supported");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0201, code lost:
        throw new com.google.android.exoplayer2.ParserException("EBML lacing sample size out of range.");
     */
    public void binaryElement(int i, int i2, ExtractorInput extractorInput) {
        int i3;
        int i4;
        int[] iArr;
        int i5 = 0;
        int i6 = 1;
        if (i == 161 || i == 163) {
            if (this.blockState == 0) {
                this.blockTrackNumber = (int) this.varintReader.readUnsignedVarint(extractorInput, false, true, 8);
                this.blockTrackNumberLength = this.varintReader.getLastLength();
                this.blockDurationUs = C.TIME_UNSET;
                this.blockState = 1;
                this.scratch.reset();
            }
            Track track = this.tracks.get(this.blockTrackNumber);
            if (track == null) {
                extractorInput.skipFully(i2 - this.blockTrackNumberLength);
                this.blockState = 0;
                return;
            }
            if (this.blockState == 1) {
                readScratch(extractorInput, 3);
                int i7 = (this.scratch.data[2] & 6) >> 1;
                byte b = UByte.MAX_VALUE;
                if (i7 == 0) {
                    this.blockLacingSampleCount = 1;
                    this.blockLacingSampleSizes = ensureArrayCapacity(this.blockLacingSampleSizes, 1);
                    this.blockLacingSampleSizes[0] = (i2 - this.blockTrackNumberLength) - 3;
                } else if (i == 163) {
                    readScratch(extractorInput, 4);
                    this.blockLacingSampleCount = (this.scratch.data[3] & UByte.MAX_VALUE) + 1;
                    this.blockLacingSampleSizes = ensureArrayCapacity(this.blockLacingSampleSizes, this.blockLacingSampleCount);
                    if (i7 == 2) {
                        int i8 = this.blockLacingSampleCount;
                        Arrays.fill(this.blockLacingSampleSizes, 0, i8, ((i2 - this.blockTrackNumberLength) - 4) / i8);
                    } else if (i7 == 1) {
                        int i9 = 0;
                        int i10 = 4;
                        int i11 = 0;
                        while (true) {
                            i3 = this.blockLacingSampleCount;
                            if (i9 >= i3 - 1) {
                                break;
                            }
                            this.blockLacingSampleSizes[i9] = 0;
                            do {
                                i10++;
                                readScratch(extractorInput, i10);
                                i4 = this.scratch.data[i10 - 1] & UByte.MAX_VALUE;
                                iArr = this.blockLacingSampleSizes;
                                iArr[i9] = iArr[i9] + i4;
                            } while (i4 == 255);
                            i11 += iArr[i9];
                            i9++;
                        }
                        this.blockLacingSampleSizes[i3 - 1] = ((i2 - this.blockTrackNumberLength) - i10) - i11;
                    } else if (i7 == 3) {
                        int i12 = 0;
                        int i13 = 4;
                        int i14 = 0;
                        while (true) {
                            int i15 = this.blockLacingSampleCount;
                            if (i12 >= i15 - 1) {
                                this.blockLacingSampleSizes[i15 - 1] = ((i2 - this.blockTrackNumberLength) - i13) - i14;
                                break;
                            }
                            this.blockLacingSampleSizes[i12] = i5;
                            i13++;
                            readScratch(extractorInput, i13);
                            int i16 = i13 - 1;
                            if (this.scratch.data[i16] != 0) {
                                long j = 0;
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= 8) {
                                        break;
                                    }
                                    int i18 = i6 << (7 - i17);
                                    if ((this.scratch.data[i16] & i18) != 0) {
                                        i13 += i17;
                                        readScratch(extractorInput, i13);
                                        long j2 = (long) (this.scratch.data[i16] & b & (i18 ^ -1));
                                        int i19 = i16 + 1;
                                        while (true) {
                                            j = j2;
                                            if (i19 >= i13) {
                                                break;
                                            }
                                            j2 = (j << 8) | ((long) (this.scratch.data[i19] & b));
                                            i19++;
                                            b = UByte.MAX_VALUE;
                                        }
                                        if (i12 > 0) {
                                            j -= (1 << ((i17 * 7) + 6)) - 1;
                                        }
                                    } else {
                                        i17++;
                                        i6 = 1;
                                        b = UByte.MAX_VALUE;
                                    }
                                }
                                if (j >= -2147483648L && j <= 2147483647L) {
                                    int i20 = (int) j;
                                    int[] iArr2 = this.blockLacingSampleSizes;
                                    if (i12 != 0) {
                                        i20 += iArr2[i12 - 1];
                                    }
                                    iArr2[i12] = i20;
                                    i14 += this.blockLacingSampleSizes[i12];
                                    i12++;
                                    i5 = 0;
                                    i6 = 1;
                                    b = UByte.MAX_VALUE;
                                }
                            } else {
                                throw new ParserException("No valid varint length mask found");
                            }
                        }
                    } else {
                        throw new ParserException("Unexpected lacing value: " + i7);
                    }
                } else {
                    throw new ParserException("Lacing only supported in SimpleBlocks.");
                }
                this.blockTimeUs = this.clusterTimecodeUs + scaleTimecodeToUs((long) ((this.scratch.data[0] << 8) | (this.scratch.data[1] & UByte.MAX_VALUE)));
                this.blockFlags = ((track.type == 2 || (i == 163 && (this.scratch.data[2] & ByteCompanionObject.MIN_VALUE) == 128)) ? 1 : 0) | ((this.scratch.data[2] & 8) == 8 ? Integer.MIN_VALUE : 0);
                this.blockState = 2;
                this.blockLacingSampleIndex = 0;
            }
            if (i == 163) {
                while (true) {
                    int i21 = this.blockLacingSampleIndex;
                    if (i21 < this.blockLacingSampleCount) {
                        writeSampleData(extractorInput, track, this.blockLacingSampleSizes[i21]);
                        commitSampleToOutput(track, this.blockTimeUs + ((long) ((this.blockLacingSampleIndex * track.defaultSampleDurationNs) / 1000)));
                        this.blockLacingSampleIndex++;
                    } else {
                        this.blockState = 0;
                        return;
                    }
                }
            } else {
                writeSampleData(extractorInput, track, this.blockLacingSampleSizes[0]);
            }
        } else if (i == ID_CONTENT_COMPRESSION_SETTINGS) {
            Track track2 = this.currentTrack;
            track2.sampleStrippedBytes = new byte[i2];
            extractorInput.readFully(track2.sampleStrippedBytes, 0, i2);
        } else if (i == ID_CONTENT_ENCRYPTION_KEY_ID) {
            byte[] bArr = new byte[i2];
            extractorInput.readFully(bArr, 0, i2);
            this.currentTrack.cryptoData = new TrackOutput.CryptoData(1, bArr, 0, 0);
        } else if (i == ID_SEEK_ID) {
            Arrays.fill(this.seekEntryIdBytes.data, (byte) 0);
            extractorInput.readFully(this.seekEntryIdBytes.data, 4 - i2, i2);
            this.seekEntryIdBytes.setPosition(0);
            this.seekEntryId = (int) this.seekEntryIdBytes.readUnsignedInt();
        } else if (i == ID_CODEC_PRIVATE) {
            Track track3 = this.currentTrack;
            track3.codecPrivate = new byte[i2];
            extractorInput.readFully(track3.codecPrivate, 0, i2);
        } else if (i == ID_PROJECTION_PRIVATE) {
            Track track4 = this.currentTrack;
            track4.projectionData = new byte[i2];
            extractorInput.readFully(track4.projectionData, 0, i2);
        } else {
            throw new ParserException("Unexpected id: " + i);
        }
    }

    private void commitSampleToOutput(Track track, long j) {
        if (track.trueHdSampleRechunker != null) {
            track.trueHdSampleRechunker.sampleMetadata(track, j);
        } else {
            if (CODEC_ID_SUBRIP.equals(track.codecId)) {
                commitSubtitleSample(track, SUBRIP_TIMECODE_FORMAT, 19, 1000, SUBRIP_TIMECODE_EMPTY);
            } else if (CODEC_ID_ASS.equals(track.codecId)) {
                commitSubtitleSample(track, SSA_TIMECODE_FORMAT, 21, SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR, SSA_TIMECODE_EMPTY);
            }
            track.output.sampleMetadata(j, this.blockFlags, this.sampleBytesWritten, 0, track.cryptoData);
        }
        this.sampleRead = true;
        resetSample();
    }

    private void resetSample() {
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        this.sampleEncodingHandled = false;
        this.sampleSignalByteRead = false;
        this.samplePartitionCountRead = false;
        this.samplePartitionCount = 0;
        this.sampleSignalByte = 0;
        this.sampleInitializationVectorRead = false;
        this.sampleStrippedBytes.reset();
    }

    private void readScratch(ExtractorInput extractorInput, int i) {
        if (this.scratch.limit() < i) {
            if (this.scratch.capacity() < i) {
                ParsableByteArray parsableByteArray = this.scratch;
                parsableByteArray.reset(Arrays.copyOf(parsableByteArray.data, Math.max(this.scratch.data.length * 2, i)), this.scratch.limit());
            }
            extractorInput.readFully(this.scratch.data, this.scratch.limit(), i - this.scratch.limit());
            this.scratch.setLimit(i);
        }
    }

    private void writeSampleData(ExtractorInput extractorInput, Track track, int i) {
        int i2;
        if (CODEC_ID_SUBRIP.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SUBRIP_PREFIX, i);
        } else if (CODEC_ID_ASS.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SSA_PREFIX, i);
        } else {
            TrackOutput trackOutput = track.output;
            boolean z = true;
            if (!this.sampleEncodingHandled) {
                if (track.hasContentEncryption) {
                    this.blockFlags &= -1073741825;
                    int i3 = 128;
                    if (!this.sampleSignalByteRead) {
                        extractorInput.readFully(this.scratch.data, 0, 1);
                        this.sampleBytesRead++;
                        if ((this.scratch.data[0] & ByteCompanionObject.MIN_VALUE) != 128) {
                            this.sampleSignalByte = this.scratch.data[0];
                            this.sampleSignalByteRead = true;
                        } else {
                            throw new ParserException("Extension bit is set in signal byte");
                        }
                    }
                    if ((this.sampleSignalByte & 1) == 1) {
                        boolean z2 = (this.sampleSignalByte & 2) == 2;
                        this.blockFlags |= 1073741824;
                        if (!this.sampleInitializationVectorRead) {
                            extractorInput.readFully(this.encryptionInitializationVector.data, 0, 8);
                            this.sampleBytesRead += 8;
                            this.sampleInitializationVectorRead = true;
                            byte[] bArr = this.scratch.data;
                            if (!z2) {
                                i3 = 0;
                            }
                            bArr[0] = (byte) (i3 | 8);
                            this.scratch.setPosition(0);
                            trackOutput.sampleData(this.scratch, 1);
                            this.sampleBytesWritten++;
                            this.encryptionInitializationVector.setPosition(0);
                            trackOutput.sampleData(this.encryptionInitializationVector, 8);
                            this.sampleBytesWritten += 8;
                        }
                        if (z2) {
                            if (!this.samplePartitionCountRead) {
                                extractorInput.readFully(this.scratch.data, 0, 1);
                                this.sampleBytesRead++;
                                this.scratch.setPosition(0);
                                this.samplePartitionCount = this.scratch.readUnsignedByte();
                                this.samplePartitionCountRead = true;
                            }
                            int i4 = this.samplePartitionCount * 4;
                            this.scratch.reset(i4);
                            extractorInput.readFully(this.scratch.data, 0, i4);
                            this.sampleBytesRead += i4;
                            short s = (short) ((this.samplePartitionCount / 2) + 1);
                            int i5 = (s * 6) + 2;
                            ByteBuffer byteBuffer = this.encryptionSubsampleDataBuffer;
                            if (byteBuffer == null || byteBuffer.capacity() < i5) {
                                this.encryptionSubsampleDataBuffer = ByteBuffer.allocate(i5);
                            }
                            this.encryptionSubsampleDataBuffer.position(0);
                            this.encryptionSubsampleDataBuffer.putShort(s);
                            int i6 = 0;
                            int i7 = 0;
                            while (true) {
                                i2 = this.samplePartitionCount;
                                if (i6 >= i2) {
                                    break;
                                }
                                int readUnsignedIntToInt = this.scratch.readUnsignedIntToInt();
                                if (i6 % 2 == 0) {
                                    this.encryptionSubsampleDataBuffer.putShort((short) (readUnsignedIntToInt - i7));
                                } else {
                                    this.encryptionSubsampleDataBuffer.putInt(readUnsignedIntToInt - i7);
                                }
                                i6++;
                                i7 = readUnsignedIntToInt;
                            }
                            int i8 = (i - this.sampleBytesRead) - i7;
                            if (i2 % 2 == 1) {
                                this.encryptionSubsampleDataBuffer.putInt(i8);
                            } else {
                                this.encryptionSubsampleDataBuffer.putShort((short) i8);
                                this.encryptionSubsampleDataBuffer.putInt(0);
                            }
                            this.encryptionSubsampleData.reset(this.encryptionSubsampleDataBuffer.array(), i5);
                            trackOutput.sampleData(this.encryptionSubsampleData, i5);
                            this.sampleBytesWritten += i5;
                        }
                    }
                } else if (track.sampleStrippedBytes != null) {
                    this.sampleStrippedBytes.reset(track.sampleStrippedBytes, track.sampleStrippedBytes.length);
                }
                this.sampleEncodingHandled = true;
            }
            int limit = i + this.sampleStrippedBytes.limit();
            if (!CODEC_ID_H264.equals(track.codecId) && !CODEC_ID_H265.equals(track.codecId)) {
                if (track.trueHdSampleRechunker != null) {
                    if (this.sampleStrippedBytes.limit() != 0) {
                        z = false;
                    }
                    Assertions.checkState(z);
                    track.trueHdSampleRechunker.startSample(extractorInput, this.blockFlags, limit);
                }
                while (true) {
                    int i9 = this.sampleBytesRead;
                    if (i9 >= limit) {
                        break;
                    }
                    readToOutput(extractorInput, trackOutput, limit - i9);
                }
            } else {
                byte[] bArr2 = this.nalLength.data;
                bArr2[0] = 0;
                bArr2[1] = 0;
                bArr2[2] = 0;
                int i10 = track.nalUnitLengthFieldLength;
                int i11 = 4 - track.nalUnitLengthFieldLength;
                while (this.sampleBytesRead < limit) {
                    int i12 = this.sampleCurrentNalBytesRemaining;
                    if (i12 == 0) {
                        readToTarget(extractorInput, bArr2, i11, i10);
                        this.nalLength.setPosition(0);
                        this.sampleCurrentNalBytesRemaining = this.nalLength.readUnsignedIntToInt();
                        this.nalStartCode.setPosition(0);
                        trackOutput.sampleData(this.nalStartCode, 4);
                        this.sampleBytesWritten += 4;
                    } else {
                        this.sampleCurrentNalBytesRemaining = i12 - readToOutput(extractorInput, trackOutput, i12);
                    }
                }
            }
            if (CODEC_ID_VORBIS.equals(track.codecId)) {
                this.vorbisNumPageSamples.setPosition(0);
                trackOutput.sampleData(this.vorbisNumPageSamples, 4);
                this.sampleBytesWritten += 4;
            }
        }
    }

    private void writeSubtitleSampleData(ExtractorInput extractorInput, byte[] bArr, int i) {
        int length = bArr.length + i;
        if (this.subtitleSample.capacity() < length) {
            this.subtitleSample.data = Arrays.copyOf(bArr, length + i);
        } else {
            System.arraycopy(bArr, 0, this.subtitleSample.data, 0, bArr.length);
        }
        extractorInput.readFully(this.subtitleSample.data, bArr.length, i);
        this.subtitleSample.reset(length);
    }

    private void commitSubtitleSample(Track track, String str, int i, long j, byte[] bArr) {
        setSampleDuration(this.subtitleSample.data, this.blockDurationUs, str, i, j, bArr);
        TrackOutput trackOutput = track.output;
        ParsableByteArray parsableByteArray = this.subtitleSample;
        trackOutput.sampleData(parsableByteArray, parsableByteArray.limit());
        this.sampleBytesWritten += this.subtitleSample.limit();
    }

    private static void setSampleDuration(byte[] bArr, long j, String str, int i, long j2, byte[] bArr2) {
        byte[] bArr3;
        byte[] bArr4;
        if (j == C.TIME_UNSET) {
            bArr4 = bArr2;
            bArr3 = bArr4;
        } else {
            int i2 = (int) (j / 3600000000L);
            long j3 = j - (((long) (i2 * 3600)) * 1000000);
            int i3 = (int) (j3 / 60000000);
            long j4 = j3 - (((long) (i3 * 60)) * 1000000);
            int i4 = (int) (j4 / 1000000);
            int i5 = (int) ((j4 - (((long) i4) * 1000000)) / j2);
            bArr3 = Util.getUtf8Bytes(String.format(Locale.US, str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)));
            bArr4 = bArr2;
        }
        System.arraycopy(bArr3, 0, bArr, i, bArr4.length);
    }

    private void readToTarget(ExtractorInput extractorInput, byte[] bArr, int i, int i2) {
        int min = Math.min(i2, this.sampleStrippedBytes.bytesLeft());
        extractorInput.readFully(bArr, i + min, i2 - min);
        if (min > 0) {
            this.sampleStrippedBytes.readBytes(bArr, i, min);
        }
        this.sampleBytesRead += i2;
    }

    private int readToOutput(ExtractorInput extractorInput, TrackOutput trackOutput, int i) {
        int i2;
        int bytesLeft = this.sampleStrippedBytes.bytesLeft();
        if (bytesLeft > 0) {
            i2 = Math.min(i, bytesLeft);
            trackOutput.sampleData(this.sampleStrippedBytes, i2);
        } else {
            i2 = trackOutput.sampleData(extractorInput, i, false);
        }
        this.sampleBytesRead += i2;
        this.sampleBytesWritten += i2;
        return i2;
    }

    private SeekMap buildSeekMap() {
        LongArray longArray;
        LongArray longArray2;
        if (this.segmentContentPosition == -1 || this.durationUs == C.TIME_UNSET || (longArray = this.cueTimesUs) == null || longArray.size() == 0 || (longArray2 = this.cueClusterPositions) == null || longArray2.size() != this.cueTimesUs.size()) {
            this.cueTimesUs = null;
            this.cueClusterPositions = null;
            return new SeekMap.Unseekable(this.durationUs);
        }
        int size = this.cueTimesUs.size();
        int[] iArr = new int[size];
        long[] jArr = new long[size];
        long[] jArr2 = new long[size];
        long[] jArr3 = new long[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            jArr3[i2] = this.cueTimesUs.get(i2);
            jArr[i2] = this.segmentContentPosition + this.cueClusterPositions.get(i2);
        }
        while (true) {
            int i3 = size - 1;
            if (i < i3) {
                int i4 = i + 1;
                iArr[i] = (int) (jArr[i4] - jArr[i]);
                jArr2[i] = jArr3[i4] - jArr3[i];
                i = i4;
            } else {
                iArr[i3] = (int) ((this.segmentContentPosition + this.segmentContentSize) - jArr[i3]);
                jArr2[i3] = this.durationUs - jArr3[i3];
                this.cueTimesUs = null;
                this.cueClusterPositions = null;
                return new ChunkIndex(iArr, jArr, jArr2, jArr3);
            }
        }
    }

    private boolean maybeSeekForCues(PositionHolder positionHolder, long j) {
        if (this.seekForCues) {
            this.seekPositionAfterBuildingCues = j;
            positionHolder.position = this.cuesContentPosition;
            this.seekForCues = false;
            return true;
        }
        if (this.sentSeekMap) {
            long j2 = this.seekPositionAfterBuildingCues;
            if (j2 != -1) {
                positionHolder.position = j2;
                this.seekPositionAfterBuildingCues = -1;
                return true;
            }
        }
        return false;
    }

    private long scaleTimecodeToUs(long j) {
        long j2 = this.timecodeScale;
        if (j2 != C.TIME_UNSET) {
            return Util.scaleLargeTimestamp(j, j2, 1000);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    private static boolean isCodecSupported(String str) {
        return CODEC_ID_VP8.equals(str) || CODEC_ID_VP9.equals(str) || CODEC_ID_MPEG2.equals(str) || CODEC_ID_MPEG4_SP.equals(str) || CODEC_ID_MPEG4_ASP.equals(str) || CODEC_ID_MPEG4_AP.equals(str) || CODEC_ID_H264.equals(str) || CODEC_ID_H265.equals(str) || CODEC_ID_FOURCC.equals(str) || CODEC_ID_THEORA.equals(str) || CODEC_ID_OPUS.equals(str) || CODEC_ID_VORBIS.equals(str) || CODEC_ID_AAC.equals(str) || CODEC_ID_MP2.equals(str) || CODEC_ID_MP3.equals(str) || CODEC_ID_AC3.equals(str) || CODEC_ID_E_AC3.equals(str) || CODEC_ID_TRUEHD.equals(str) || CODEC_ID_DTS.equals(str) || CODEC_ID_DTS_EXPRESS.equals(str) || CODEC_ID_DTS_LOSSLESS.equals(str) || CODEC_ID_FLAC.equals(str) || CODEC_ID_ACM.equals(str) || CODEC_ID_PCM_INT_LIT.equals(str) || CODEC_ID_SUBRIP.equals(str) || CODEC_ID_ASS.equals(str) || CODEC_ID_VOBSUB.equals(str) || CODEC_ID_PGS.equals(str) || CODEC_ID_DVBSUB.equals(str);
    }

    private static int[] ensureArrayCapacity(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        if (iArr.length >= i) {
            return iArr;
        }
        return new int[Math.max(iArr.length * 2, i)];
    }

    /* access modifiers changed from: private */
    public final class InnerEbmlReaderOutput implements EbmlReaderOutput {
        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public int getElementType(int i) {
            switch (i) {
                case 131:
                case 136:
                case 155:
                case 159:
                case 176:
                case 179:
                case 186:
                case 215:
                case 231:
                case 241:
                case MatroskaExtractor.ID_REFERENCE_BLOCK:
                case MatroskaExtractor.ID_CONTENT_COMPRESSION_ALGORITHM:
                case MatroskaExtractor.ID_DOC_TYPE_READ_VERSION:
                case MatroskaExtractor.ID_EBML_READ_VERSION:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_ALGORITHM:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE:
                case MatroskaExtractor.ID_CONTENT_ENCODING_ORDER:
                case MatroskaExtractor.ID_CONTENT_ENCODING_SCOPE:
                case MatroskaExtractor.ID_SEEK_POSITION:
                case MatroskaExtractor.ID_STEREO_MODE:
                case MatroskaExtractor.ID_DISPLAY_WIDTH:
                case MatroskaExtractor.ID_DISPLAY_UNIT:
                case MatroskaExtractor.ID_DISPLAY_HEIGHT:
                case MatroskaExtractor.ID_FLAG_FORCED:
                case MatroskaExtractor.ID_COLOUR_RANGE:
                case MatroskaExtractor.ID_COLOUR_TRANSFER:
                case MatroskaExtractor.ID_COLOUR_PRIMARIES:
                case MatroskaExtractor.ID_MAX_CLL:
                case MatroskaExtractor.ID_MAX_FALL:
                case MatroskaExtractor.ID_CODEC_DELAY:
                case MatroskaExtractor.ID_SEEK_PRE_ROLL:
                case MatroskaExtractor.ID_AUDIO_BIT_DEPTH:
                case MatroskaExtractor.ID_PROJECTION_TYPE:
                case MatroskaExtractor.ID_DEFAULT_DURATION:
                case MatroskaExtractor.ID_TIMECODE_SCALE:
                    return 2;
                case 134:
                case MatroskaExtractor.ID_DOC_TYPE:
                case MatroskaExtractor.ID_NAME:
                case MatroskaExtractor.ID_LANGUAGE:
                    return 3;
                case 160:
                case 174:
                case 183:
                case 187:
                case 224:
                case 225:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_AES_SETTINGS:
                case MatroskaExtractor.ID_SEEK:
                case MatroskaExtractor.ID_CONTENT_COMPRESSION:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION:
                case MatroskaExtractor.ID_COLOUR:
                case MatroskaExtractor.ID_MASTERING_METADATA:
                case MatroskaExtractor.ID_CONTENT_ENCODING:
                case MatroskaExtractor.ID_CONTENT_ENCODINGS:
                case MatroskaExtractor.ID_PROJECTION:
                case MatroskaExtractor.ID_SEEK_HEAD:
                case 357149030:
                case MatroskaExtractor.ID_TRACKS:
                case MatroskaExtractor.ID_SEGMENT:
                case MatroskaExtractor.ID_EBML:
                case MatroskaExtractor.ID_CUES:
                case MatroskaExtractor.ID_CLUSTER:
                    return 1;
                case 161:
                case 163:
                case MatroskaExtractor.ID_CONTENT_COMPRESSION_SETTINGS:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_KEY_ID:
                case MatroskaExtractor.ID_SEEK_ID:
                case MatroskaExtractor.ID_CODEC_PRIVATE:
                case MatroskaExtractor.ID_PROJECTION_PRIVATE:
                    return 4;
                case 181:
                case MatroskaExtractor.ID_DURATION:
                case MatroskaExtractor.ID_PRIMARY_R_CHROMATICITY_X:
                case MatroskaExtractor.ID_PRIMARY_R_CHROMATICITY_Y:
                case MatroskaExtractor.ID_PRIMARY_G_CHROMATICITY_X:
                case MatroskaExtractor.ID_PRIMARY_G_CHROMATICITY_Y:
                case MatroskaExtractor.ID_PRIMARY_B_CHROMATICITY_X:
                case MatroskaExtractor.ID_PRIMARY_B_CHROMATICITY_Y:
                case MatroskaExtractor.ID_WHITE_POINT_CHROMATICITY_X:
                case MatroskaExtractor.ID_WHITE_POINT_CHROMATICITY_Y:
                case MatroskaExtractor.ID_LUMNINANCE_MAX:
                case MatroskaExtractor.ID_LUMNINANCE_MIN:
                case MatroskaExtractor.ID_PROJECTION_POSE_YAW:
                case MatroskaExtractor.ID_PROJECTION_POSE_PITCH:
                case MatroskaExtractor.ID_PROJECTION_POSE_ROLL:
                    return 5;
                default:
                    return 0;
            }
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public boolean isLevel1Element(int i) {
            return i == 357149030 || i == MatroskaExtractor.ID_CLUSTER || i == MatroskaExtractor.ID_CUES || i == MatroskaExtractor.ID_TRACKS;
        }

        private InnerEbmlReaderOutput() {
            MatroskaExtractor.this = r1;
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public void startMasterElement(int i, long j, long j2) {
            MatroskaExtractor.this.startMasterElement(i, j, j2);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public void endMasterElement(int i) {
            MatroskaExtractor.this.endMasterElement(i);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public void integerElement(int i, long j) {
            MatroskaExtractor.this.integerElement(i, j);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public void floatElement(int i, double d) {
            MatroskaExtractor.this.floatElement(i, d);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public void stringElement(int i, String str) {
            MatroskaExtractor.this.stringElement(i, str);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public void binaryElement(int i, int i2, ExtractorInput extractorInput) {
            MatroskaExtractor.this.binaryElement(i, i2, extractorInput);
        }
    }

    public static final class TrueHdSampleRechunker {
        private int blockFlags;
        private int chunkSize;
        private boolean foundSyncframe;
        private int sampleCount;
        private final byte[] syncframePrefix = new byte[10];
        private long timeUs;

        public void reset() {
            this.foundSyncframe = false;
        }

        public void startSample(ExtractorInput extractorInput, int i, int i2) {
            if (!this.foundSyncframe) {
                extractorInput.peekFully(this.syncframePrefix, 0, 10);
                extractorInput.resetPeekPosition();
                if (Ac3Util.parseTrueHdSyncframeAudioSampleCount(this.syncframePrefix) != 0) {
                    this.foundSyncframe = true;
                    this.sampleCount = 0;
                } else {
                    return;
                }
            }
            if (this.sampleCount == 0) {
                this.blockFlags = i;
                this.chunkSize = 0;
            }
            this.chunkSize += i2;
        }

        public void sampleMetadata(Track track, long j) {
            if (this.foundSyncframe) {
                int i = this.sampleCount;
                this.sampleCount = i + 1;
                if (i == 0) {
                    this.timeUs = j;
                }
                if (this.sampleCount >= 16) {
                    track.output.sampleMetadata(this.timeUs, this.blockFlags, this.chunkSize, 0, track.cryptoData);
                    this.sampleCount = 0;
                }
            }
        }

        public void outputPendingSampleMetadata(Track track) {
            if (this.foundSyncframe && this.sampleCount > 0) {
                track.output.sampleMetadata(this.timeUs, this.blockFlags, this.chunkSize, 0, track.cryptoData);
                this.sampleCount = 0;
            }
        }
    }

    public static final class Track {
        private static final int DEFAULT_MAX_CLL;
        private static final int DEFAULT_MAX_FALL;
        private static final int DISPLAY_UNIT_PIXELS;
        private static final int MAX_CHROMATICITY;
        public int audioBitDepth;
        public int channelCount;
        public long codecDelayNs;
        public String codecId;
        public byte[] codecPrivate;
        public int colorRange;
        public int colorSpace;
        public int colorTransfer;
        public TrackOutput.CryptoData cryptoData;
        public int defaultSampleDurationNs;
        public int displayHeight;
        public int displayUnit;
        public int displayWidth;
        public DrmInitData drmInitData;
        public boolean flagDefault;
        public boolean flagForced;
        public boolean hasColorInfo;
        public boolean hasContentEncryption;
        public int height;
        private String language;
        public int maxContentLuminance;
        public int maxFrameAverageLuminance;
        public float maxMasteringLuminance;
        public float minMasteringLuminance;
        public int nalUnitLengthFieldLength;
        public String name;
        public int number;
        public TrackOutput output;
        public float primaryBChromaticityX;
        public float primaryBChromaticityY;
        public float primaryGChromaticityX;
        public float primaryGChromaticityY;
        public float primaryRChromaticityX;
        public float primaryRChromaticityY;
        public byte[] projectionData;
        public float projectionPosePitch;
        public float projectionPoseRoll;
        public float projectionPoseYaw;
        public int projectionType;
        public int sampleRate;
        public byte[] sampleStrippedBytes;
        public long seekPreRollNs;
        public int stereoMode;
        public TrueHdSampleRechunker trueHdSampleRechunker;
        public int type;
        public float whitePointChromaticityX;
        public float whitePointChromaticityY;
        public int width;

        private Track() {
            this.width = -1;
            this.height = -1;
            this.displayWidth = -1;
            this.displayHeight = -1;
            this.displayUnit = 0;
            this.projectionType = -1;
            this.projectionPoseYaw = 0.0f;
            this.projectionPosePitch = 0.0f;
            this.projectionPoseRoll = 0.0f;
            this.projectionData = null;
            this.stereoMode = -1;
            this.hasColorInfo = false;
            this.colorSpace = -1;
            this.colorTransfer = -1;
            this.colorRange = -1;
            this.maxContentLuminance = 1000;
            this.maxFrameAverageLuminance = 200;
            this.primaryRChromaticityX = -1.0f;
            this.primaryRChromaticityY = -1.0f;
            this.primaryGChromaticityX = -1.0f;
            this.primaryGChromaticityY = -1.0f;
            this.primaryBChromaticityX = -1.0f;
            this.primaryBChromaticityY = -1.0f;
            this.whitePointChromaticityX = -1.0f;
            this.whitePointChromaticityY = -1.0f;
            this.maxMasteringLuminance = -1.0f;
            this.minMasteringLuminance = -1.0f;
            this.channelCount = 1;
            this.audioBitDepth = -1;
            this.sampleRate = 8000;
            this.codecDelayNs = 0;
            this.seekPreRollNs = 0;
            this.flagDefault = true;
            this.language = "eng";
        }

        /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARNING: Removed duplicated region for block: B:140:0x0321  */
        /* JADX WARNING: Removed duplicated region for block: B:141:0x0323  */
        /* JADX WARNING: Removed duplicated region for block: B:144:0x032b  */
        /* JADX WARNING: Removed duplicated region for block: B:145:0x0350  */
        public void initializeOutput(ExtractorOutput extractorOutput, int i) {
            char c;
            int i2;
            int i3;
            List<byte[]> list;
            String str;
            Format format;
            int i4;
            int i5;
            int i6;
            List<byte[]> list2;
            String str2;
            int pcmEncoding;
            String str3 = this.codecId;
            int i7 = 3;
            switch (str3.hashCode()) {
                case -2095576542:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_MPEG4_AP)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -2095575984:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_MPEG4_SP)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1985379776:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_ACM)) {
                        c = 22;
                        break;
                    }
                    c = 65535;
                    break;
                case -1784763192:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_TRUEHD)) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case -1730367663:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_VORBIS)) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case -1482641358:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_MP2)) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case -1482641357:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_MP3)) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case -1373388978:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_FOURCC)) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case -933872740:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_DVBSUB)) {
                        c = 28;
                        break;
                    }
                    c = 65535;
                    break;
                case -538363189:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_MPEG4_ASP)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -538363109:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_H264)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -425012669:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_VOBSUB)) {
                        c = 26;
                        break;
                    }
                    c = 65535;
                    break;
                case -356037306:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_DTS_LOSSLESS)) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case 62923557:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_AAC)) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case 62923603:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_AC3)) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case 62927045:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_DTS)) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338133:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_VP8)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338134:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_VP9)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 99146302:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_PGS)) {
                        c = 27;
                        break;
                    }
                    c = 65535;
                    break;
                case 444813526:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_THEORA)) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 542569478:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_DTS_EXPRESS)) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case 725957860:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_PCM_INT_LIT)) {
                        c = 23;
                        break;
                    }
                    c = 65535;
                    break;
                case 738597099:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_ASS)) {
                        c = 25;
                        break;
                    }
                    c = 65535;
                    break;
                case 855502857:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_H265)) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1422270023:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_SUBRIP)) {
                        c = 24;
                        break;
                    }
                    c = 65535;
                    break;
                case 1809237540:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_MPEG2)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950749482:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_E_AC3)) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950789798:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_FLAC)) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case 1951062397:
                    if (str3.equals(MatroskaExtractor.CODEC_ID_OPUS)) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            ColorInfo colorInfo = null;
            switch (c) {
                case 0:
                    str = MimeTypes.VIDEO_VP8;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i8 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                        format = Format.createAudioSampleFormat(Integer.toString(i), str, null, -1, i3, this.channelCount, this.sampleRate, i2, list, this.drmInitData, i8, this.language);
                        i7 = 1;
                    } else if (MimeTypes.isVideo(str)) {
                        if (this.displayUnit == 0) {
                            int i9 = this.displayWidth;
                            if (i9 == -1) {
                                i9 = this.width;
                            }
                            this.displayWidth = i9;
                            int i10 = this.displayHeight;
                            if (i10 == -1) {
                                i10 = this.height;
                            }
                            this.displayHeight = i10;
                        }
                        int i11 = this.displayWidth;
                        float f = (i11 == -1 || (i6 = this.displayHeight) == -1) ? -1.0f : ((float) (this.height * i11)) / ((float) (this.width * i6));
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        }
                        if ("htc_video_rotA-000".equals(this.name)) {
                            i4 = 0;
                        } else if ("htc_video_rotA-090".equals(this.name)) {
                            i4 = 90;
                        } else if ("htc_video_rotA-180".equals(this.name)) {
                            i4 = 180;
                        } else {
                            i4 = "htc_video_rotA-270".equals(this.name) ? 270 : -1;
                        }
                        if (this.projectionType == 0 && Float.compare(this.projectionPoseYaw, 0.0f) == 0 && Float.compare(this.projectionPosePitch, 0.0f) == 0) {
                            if (Float.compare(this.projectionPoseRoll, 0.0f) == 0) {
                                i5 = 0;
                            } else if (Float.compare(this.projectionPosePitch, 90.0f) == 0) {
                                i5 = 90;
                            } else if (Float.compare(this.projectionPosePitch, -180.0f) == 0 || Float.compare(this.projectionPosePitch, 180.0f) == 0) {
                                i5 = 180;
                            } else if (Float.compare(this.projectionPosePitch, -90.0f) == 0) {
                                i5 = 270;
                            }
                            format = Format.createVideoSampleFormat(Integer.toString(i), str, null, -1, i3, this.width, this.height, -1.0f, list, i5, f, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i7 = 2;
                        }
                        i5 = i4;
                        format = Format.createVideoSampleFormat(Integer.toString(i), str, null, -1, i3, this.width, this.height, -1.0f, list, i5, f, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                        i7 = 2;
                    } else if (MimeTypes.APPLICATION_SUBRIP.equals(str)) {
                        format = Format.createTextSampleFormat(Integer.toString(i), str, i8, this.language, this.drmInitData);
                    } else if (MimeTypes.TEXT_SSA.equals(str)) {
                        ArrayList arrayList = new ArrayList(2);
                        arrayList.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                        arrayList.add(this.codecPrivate);
                        format = Format.createTextSampleFormat(Integer.toString(i), str, null, -1, i8, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList);
                    } else if (MimeTypes.APPLICATION_VOBSUB.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str)) {
                        format = Format.createImageSampleFormat(Integer.toString(i), str, null, -1, i8, list, this.language, this.drmInitData);
                    } else {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 1:
                    str = MimeTypes.VIDEO_VP9;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i82 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 2:
                    str = MimeTypes.VIDEO_MPEG2;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i822 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 3:
                case 4:
                case 5:
                    byte[] bArr = this.codecPrivate;
                    if (bArr == null) {
                        list2 = null;
                    } else {
                        list2 = Collections.singletonList(bArr);
                    }
                    str2 = MimeTypes.VIDEO_MP4V;
                    i3 = -1;
                    i2 = -1;
                    list = list2;
                    str = str2;
                    int i8222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 6:
                    AvcConfig parse = AvcConfig.parse(new ParsableByteArray(this.codecPrivate));
                    list = parse.initializationData;
                    this.nalUnitLengthFieldLength = parse.nalUnitLengthFieldLength;
                    str = "video/avc";
                    i3 = -1;
                    i2 = -1;
                    int i82222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 7:
                    HevcConfig parse2 = HevcConfig.parse(new ParsableByteArray(this.codecPrivate));
                    list = parse2.initializationData;
                    this.nalUnitLengthFieldLength = parse2.nalUnitLengthFieldLength;
                    str = MimeTypes.VIDEO_H265;
                    i3 = -1;
                    i2 = -1;
                    int i822222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case '\b':
                    Pair<String, List<byte[]>> parseFourCcPrivate = parseFourCcPrivate(new ParsableByteArray(this.codecPrivate));
                    str2 = (String) parseFourCcPrivate.first;
                    list2 = (List) parseFourCcPrivate.second;
                    i3 = -1;
                    i2 = -1;
                    list = list2;
                    str = str2;
                    int i8222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case '\t':
                    str = MimeTypes.VIDEO_UNKNOWN;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i82222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case '\n':
                    list = parseVorbisCodecPrivate(this.codecPrivate);
                    str = MimeTypes.AUDIO_VORBIS;
                    i3 = 8192;
                    i2 = -1;
                    int i822222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 11:
                    ArrayList arrayList2 = new ArrayList(3);
                    arrayList2.add(this.codecPrivate);
                    arrayList2.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.codecDelayNs).array());
                    arrayList2.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.seekPreRollNs).array());
                    str = MimeTypes.AUDIO_OPUS;
                    list = arrayList2;
                    i3 = MatroskaExtractor.OPUS_MAX_INPUT_SIZE;
                    i2 = -1;
                    int i8222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case '\f':
                    list2 = Collections.singletonList(this.codecPrivate);
                    str2 = MimeTypes.AUDIO_AAC;
                    i3 = -1;
                    i2 = -1;
                    list = list2;
                    str = str2;
                    int i82222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case '\r':
                    str = MimeTypes.AUDIO_MPEG_L2;
                    list = null;
                    i3 = 4096;
                    i2 = -1;
                    int i822222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 14:
                    str = MimeTypes.AUDIO_MPEG;
                    list = null;
                    i3 = 4096;
                    i2 = -1;
                    int i8222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 15:
                    str = MimeTypes.AUDIO_AC3;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i82222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 16:
                    str = MimeTypes.AUDIO_E_AC3;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i822222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 17:
                    this.trueHdSampleRechunker = new TrueHdSampleRechunker();
                    str = MimeTypes.AUDIO_TRUEHD;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i8222222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 18:
                case 19:
                    str = MimeTypes.AUDIO_DTS;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i82222222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 20:
                    str = MimeTypes.AUDIO_DTS_HD;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i822222222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 21:
                    list2 = Collections.singletonList(this.codecPrivate);
                    str2 = MimeTypes.AUDIO_FLAC;
                    i3 = -1;
                    i2 = -1;
                    list = list2;
                    str = str2;
                    int i8222222222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 22:
                    if (parseMsAcmCodecPrivate(new ParsableByteArray(this.codecPrivate))) {
                        pcmEncoding = Util.getPcmEncoding(this.audioBitDepth);
                        if (pcmEncoding == 0) {
                            Log.w(MatroskaExtractor.TAG, "Unsupported PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        }
                        i2 = pcmEncoding;
                        str = MimeTypes.AUDIO_RAW;
                        list = null;
                        i3 = -1;
                        int i82222222222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                        if (!MimeTypes.isAudio(str)) {
                        }
                        this.output = extractorOutput.track(this.number, i7);
                        this.output.format(format);
                        return;
                    }
                    Log.w(MatroskaExtractor.TAG, "Non-PCM MS/ACM is unsupported. Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                    str = MimeTypes.AUDIO_UNKNOWN;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i822222222222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 23:
                    pcmEncoding = Util.getPcmEncoding(this.audioBitDepth);
                    if (pcmEncoding == 0) {
                        Log.w(MatroskaExtractor.TAG, "Unsupported PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        str = MimeTypes.AUDIO_UNKNOWN;
                        list = null;
                        i3 = -1;
                        i2 = -1;
                        int i8222222222222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                        if (!MimeTypes.isAudio(str)) {
                        }
                        this.output = extractorOutput.track(this.number, i7);
                        this.output.format(format);
                        return;
                    }
                    i2 = pcmEncoding;
                    str = MimeTypes.AUDIO_RAW;
                    list = null;
                    i3 = -1;
                    int i82222222222222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 24:
                    str = MimeTypes.APPLICATION_SUBRIP;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i822222222222222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 25:
                    str = MimeTypes.TEXT_SSA;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i8222222222222222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 26:
                    list = Collections.singletonList(this.codecPrivate);
                    str = MimeTypes.APPLICATION_VOBSUB;
                    i3 = -1;
                    i2 = -1;
                    int i82222222222222222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 27:
                    str = MimeTypes.APPLICATION_PGS;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i822222222222222222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                case 28:
                    byte[] bArr2 = this.codecPrivate;
                    list2 = Collections.singletonList(new byte[]{bArr2[0], bArr2[1], bArr2[2], bArr2[3]});
                    str2 = MimeTypes.APPLICATION_DVBSUBS;
                    i3 = -1;
                    i2 = -1;
                    list = list2;
                    str = str2;
                    int i8222222222222222222222222222 = (this.flagDefault ? 1 : 0) | 0 | (!this.flagForced ? 2 : 0);
                    if (!MimeTypes.isAudio(str)) {
                    }
                    this.output = extractorOutput.track(this.number, i7);
                    this.output.format(format);
                    return;
                default:
                    throw new ParserException("Unrecognized codec identifier.");
            }
        }

        public void outputPendingSampleMetadata() {
            TrueHdSampleRechunker trueHdSampleRechunker2 = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker2 != null) {
                trueHdSampleRechunker2.outputPendingSampleMetadata(this);
            }
        }

        public void reset() {
            TrueHdSampleRechunker trueHdSampleRechunker2 = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker2 != null) {
                trueHdSampleRechunker2.reset();
            }
        }

        private byte[] getHdrStaticInfo() {
            if (this.primaryRChromaticityX == -1.0f || this.primaryRChromaticityY == -1.0f || this.primaryGChromaticityX == -1.0f || this.primaryGChromaticityY == -1.0f || this.primaryBChromaticityX == -1.0f || this.primaryBChromaticityY == -1.0f || this.whitePointChromaticityX == -1.0f || this.whitePointChromaticityY == -1.0f || this.maxMasteringLuminance == -1.0f || this.minMasteringLuminance == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.put((byte) 0);
            wrap.putShort((short) ((int) ((this.primaryRChromaticityX * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) ((this.primaryRChromaticityY * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) ((this.primaryGChromaticityX * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) ((this.primaryGChromaticityY * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) ((this.primaryBChromaticityX * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) ((this.primaryBChromaticityY * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) ((this.whitePointChromaticityX * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) ((this.whitePointChromaticityY * 50000.0f) + 0.5f)));
            wrap.putShort((short) ((int) (this.maxMasteringLuminance + 0.5f)));
            wrap.putShort((short) ((int) (this.minMasteringLuminance + 0.5f)));
            wrap.putShort((short) this.maxContentLuminance);
            wrap.putShort((short) this.maxFrameAverageLuminance);
            return bArr;
        }

        private static Pair<String, List<byte[]>> parseFourCcPrivate(ParsableByteArray parsableByteArray) {
            try {
                parsableByteArray.skipBytes(16);
                long readLittleEndianUnsignedInt = parsableByteArray.readLittleEndianUnsignedInt();
                if (readLittleEndianUnsignedInt == 1482049860) {
                    return new Pair<>(MimeTypes.VIDEO_H263, null);
                }
                if (readLittleEndianUnsignedInt == 826496599) {
                    byte[] bArr = parsableByteArray.data;
                    for (int position = parsableByteArray.getPosition() + 20; position < bArr.length - 4; position++) {
                        if (bArr[position] == 0 && bArr[position + 1] == 0 && bArr[position + 2] == 1 && bArr[position + 3] == 15) {
                            return new Pair<>(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArr, position, bArr.length)));
                        }
                    }
                    throw new ParserException("Failed to find FourCC VC1 initialization data");
                }
                Log.w(MatroskaExtractor.TAG, "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair<>(MimeTypes.VIDEO_UNKNOWN, null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing FourCC private data");
            }
        }

        private static List<byte[]> parseVorbisCodecPrivate(byte[] bArr) {
            try {
                if (bArr[0] == 2) {
                    int i = 1;
                    int i2 = 0;
                    while (bArr[i] == -1) {
                        i2 += 255;
                        i++;
                    }
                    int i3 = i + 1;
                    int i4 = i2 + bArr[i];
                    int i5 = 0;
                    while (bArr[i3] == -1) {
                        i5 += 255;
                        i3++;
                    }
                    int i6 = i3 + 1;
                    int i7 = i5 + bArr[i3];
                    if (bArr[i6] == 1) {
                        byte[] bArr2 = new byte[i4];
                        System.arraycopy(bArr, i6, bArr2, 0, i4);
                        int i8 = i6 + i4;
                        if (bArr[i8] == 3) {
                            int i9 = i8 + i7;
                            if (bArr[i9] == 5) {
                                byte[] bArr3 = new byte[(bArr.length - i9)];
                                System.arraycopy(bArr, i9, bArr3, 0, bArr.length - i9);
                                ArrayList arrayList = new ArrayList(2);
                                arrayList.add(bArr2);
                                arrayList.add(bArr3);
                                return arrayList;
                            }
                            throw new ParserException("Error parsing vorbis codec private");
                        }
                        throw new ParserException("Error parsing vorbis codec private");
                    }
                    throw new ParserException("Error parsing vorbis codec private");
                }
                throw new ParserException("Error parsing vorbis codec private");
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing vorbis codec private");
            }
        }

        private static boolean parseMsAcmCodecPrivate(ParsableByteArray parsableByteArray) {
            try {
                int readLittleEndianUnsignedShort = parsableByteArray.readLittleEndianUnsignedShort();
                if (readLittleEndianUnsignedShort == 1) {
                    return true;
                }
                if (readLittleEndianUnsignedShort != MatroskaExtractor.WAVE_FORMAT_EXTENSIBLE) {
                    return false;
                }
                parsableByteArray.setPosition(24);
                if (parsableByteArray.readLong() == MatroskaExtractor.WAVE_SUBFORMAT_PCM.getMostSignificantBits() && parsableByteArray.readLong() == MatroskaExtractor.WAVE_SUBFORMAT_PCM.getLeastSignificantBits()) {
                    return true;
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing MS/ACM codec private");
            }
        }
    }
}
