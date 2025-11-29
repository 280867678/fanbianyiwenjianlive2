package com.google.android.exoplayer2.extractor.mkv;

import android.util.SparseArray;
import com.facebook.stetho.dumpapp.Framer;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmInitData.SchemeData;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekMap$Unseekable;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.TrackOutput.CryptoData;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.eclipse.jetty.http.HttpTokens;

public final class MatroskaExtractor implements Extractor {
    private static final int BLOCK_STATE_DATA = 2;
    private static final int BLOCK_STATE_HEADER = 1;
    private static final int BLOCK_STATE_START = 0;
    private static final String CODEC_ID_AAC = "A_AAC";
    private static final String CODEC_ID_AC3 = "A_AC3";
    private static final String CODEC_ID_ACM = "A_MS/ACM";
    private static final String CODEC_ID_ASS = "S_TEXT/ASS";
    private static final String CODEC_ID_DTS = "A_DTS";
    private static final String CODEC_ID_DTS_EXPRESS = "A_DTS/EXPRESS";
    private static final String CODEC_ID_DTS_LOSSLESS = "A_DTS/LOSSLESS";
    private static final String CODEC_ID_DVBSUB = "S_DVBSUB";
    private static final String CODEC_ID_E_AC3 = "A_EAC3";
    private static final String CODEC_ID_FLAC = "A_FLAC";
    private static final String CODEC_ID_FOURCC = "V_MS/VFW/FOURCC";
    private static final String CODEC_ID_H264 = "V_MPEG4/ISO/AVC";
    private static final String CODEC_ID_H265 = "V_MPEGH/ISO/HEVC";
    private static final String CODEC_ID_MP2 = "A_MPEG/L2";
    private static final String CODEC_ID_MP3 = "A_MPEG/L3";
    private static final String CODEC_ID_MPEG2 = "V_MPEG2";
    private static final String CODEC_ID_MPEG4_AP = "V_MPEG4/ISO/AP";
    private static final String CODEC_ID_MPEG4_ASP = "V_MPEG4/ISO/ASP";
    private static final String CODEC_ID_MPEG4_SP = "V_MPEG4/ISO/SP";
    private static final String CODEC_ID_OPUS = "A_OPUS";
    private static final String CODEC_ID_PCM_INT_LIT = "A_PCM/INT/LIT";
    private static final String CODEC_ID_PGS = "S_HDMV/PGS";
    private static final String CODEC_ID_SUBRIP = "S_TEXT/UTF8";
    private static final String CODEC_ID_THEORA = "V_THEORA";
    private static final String CODEC_ID_TRUEHD = "A_TRUEHD";
    private static final String CODEC_ID_VOBSUB = "S_VOBSUB";
    private static final String CODEC_ID_VORBIS = "A_VORBIS";
    private static final String CODEC_ID_VP8 = "V_VP8";
    private static final String CODEC_ID_VP9 = "V_VP9";
    private static final String DOC_TYPE_MATROSKA = "matroska";
    private static final String DOC_TYPE_WEBM = "webm";
    private static final int ENCRYPTION_IV_SIZE = 8;
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory() {
        public Extractor[] createExtractors() {
            return new Extractor[]{new MatroskaExtractor()};
        }
    };
    public static final int FLAG_DISABLE_SEEK_FOR_CUES = 1;
    private static final int FOURCC_COMPRESSION_DIVX = 1482049860;
    private static final int FOURCC_COMPRESSION_VC1 = 826496599;
    private static final int ID_AUDIO = 225;
    private static final int ID_AUDIO_BIT_DEPTH = 25188;
    private static final int ID_BLOCK = 161;
    private static final int ID_BLOCK_DURATION = 155;
    private static final int ID_BLOCK_GROUP = 160;
    private static final int ID_CHANNELS = 159;
    private static final int ID_CLUSTER = 524531317;
    private static final int ID_CODEC_DELAY = 22186;
    private static final int ID_CODEC_ID = 134;
    private static final int ID_CODEC_PRIVATE = 25506;
    private static final int ID_COLOUR = 21936;
    private static final int ID_COLOUR_PRIMARIES = 21947;
    private static final int ID_COLOUR_RANGE = 21945;
    private static final int ID_COLOUR_TRANSFER = 21946;
    private static final int ID_CONTENT_COMPRESSION = 20532;
    private static final int ID_CONTENT_COMPRESSION_ALGORITHM = 16980;
    private static final int ID_CONTENT_COMPRESSION_SETTINGS = 16981;
    private static final int ID_CONTENT_ENCODING = 25152;
    private static final int ID_CONTENT_ENCODINGS = 28032;
    private static final int ID_CONTENT_ENCODING_ORDER = 20529;
    private static final int ID_CONTENT_ENCODING_SCOPE = 20530;
    private static final int ID_CONTENT_ENCRYPTION = 20533;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS = 18407;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE = 18408;
    private static final int ID_CONTENT_ENCRYPTION_ALGORITHM = 18401;
    private static final int ID_CONTENT_ENCRYPTION_KEY_ID = 18402;
    private static final int ID_CUES = 475249515;
    private static final int ID_CUE_CLUSTER_POSITION = 241;
    private static final int ID_CUE_POINT = 187;
    private static final int ID_CUE_TIME = 179;
    private static final int ID_CUE_TRACK_POSITIONS = 183;
    private static final int ID_DEFAULT_DURATION = 2352003;
    private static final int ID_DISPLAY_HEIGHT = 21690;
    private static final int ID_DISPLAY_UNIT = 21682;
    private static final int ID_DISPLAY_WIDTH = 21680;
    private static final int ID_DOC_TYPE = 17026;
    private static final int ID_DOC_TYPE_READ_VERSION = 17029;
    private static final int ID_DURATION = 17545;
    private static final int ID_EBML = 440786851;
    private static final int ID_EBML_READ_VERSION = 17143;
    private static final int ID_FLAG_DEFAULT = 136;
    private static final int ID_FLAG_FORCED = 21930;
    private static final int ID_INFO = 357149030;
    private static final int ID_LANGUAGE = 2274716;
    private static final int ID_LUMNINANCE_MAX = 21977;
    private static final int ID_LUMNINANCE_MIN = 21978;
    private static final int ID_MASTERING_METADATA = 21968;
    private static final int ID_MAX_CLL = 21948;
    private static final int ID_MAX_FALL = 21949;
    private static final int ID_PIXEL_HEIGHT = 186;
    private static final int ID_PIXEL_WIDTH = 176;
    private static final int ID_PRIMARY_B_CHROMATICITY_X = 21973;
    private static final int ID_PRIMARY_B_CHROMATICITY_Y = 21974;
    private static final int ID_PRIMARY_G_CHROMATICITY_X = 21971;
    private static final int ID_PRIMARY_G_CHROMATICITY_Y = 21972;
    private static final int ID_PRIMARY_R_CHROMATICITY_X = 21969;
    private static final int ID_PRIMARY_R_CHROMATICITY_Y = 21970;
    private static final int ID_PROJECTION = 30320;
    private static final int ID_PROJECTION_PRIVATE = 30322;
    private static final int ID_REFERENCE_BLOCK = 251;
    private static final int ID_SAMPLING_FREQUENCY = 181;
    private static final int ID_SEEK = 19899;
    private static final int ID_SEEK_HEAD = 290298740;
    private static final int ID_SEEK_ID = 21419;
    private static final int ID_SEEK_POSITION = 21420;
    private static final int ID_SEEK_PRE_ROLL = 22203;
    private static final int ID_SEGMENT = 408125543;
    private static final int ID_SEGMENT_INFO = 357149030;
    private static final int ID_SIMPLE_BLOCK = 163;
    private static final int ID_STEREO_MODE = 21432;
    private static final int ID_TIMECODE_SCALE = 2807729;
    private static final int ID_TIME_CODE = 231;
    private static final int ID_TRACKS = 374648427;
    private static final int ID_TRACK_ENTRY = 174;
    private static final int ID_TRACK_NUMBER = 215;
    private static final int ID_TRACK_TYPE = 131;
    private static final int ID_VIDEO = 224;
    private static final int ID_WHITE_POINT_CHROMATICITY_X = 21975;
    private static final int ID_WHITE_POINT_CHROMATICITY_Y = 21976;
    private static final int LACING_EBML = 3;
    private static final int LACING_FIXED_SIZE = 2;
    private static final int LACING_NONE = 0;
    private static final int LACING_XIPH = 1;
    private static final int OPUS_MAX_INPUT_SIZE = 5760;
    private static final byte[] SSA_DIALOGUE_FORMAT = Util.getUtf8Bytes("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] SSA_PREFIX = new byte[]{(byte) 68, (byte) 105, (byte) 97, (byte) 108, (byte) 111, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) 117, (byte) 101, HttpTokens.COLON, HttpTokens.SPACE, TarConstants.LF_NORMAL, HttpTokens.COLON, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, HttpTokens.COLON, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, HttpTokens.COLON, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, (byte) 44, TarConstants.LF_NORMAL, HttpTokens.COLON, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, HttpTokens.COLON, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, HttpTokens.COLON, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, (byte) 44};
    private static final int SSA_PREFIX_END_TIMECODE_OFFSET = 21;
    private static final byte[] SSA_TIMECODE_EMPTY = new byte[]{HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE};
    private static final String SSA_TIMECODE_FORMAT = "%01d:%02d:%02d:%02d";
    private static final long SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR = 10000;
    private static final byte[] SUBRIP_PREFIX = new byte[]{(byte) 49, (byte) 10, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, HttpTokens.COLON, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, HttpTokens.COLON, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, (byte) 44, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, HttpTokens.SPACE, Framer.STDIN_FRAME_PREFIX, Framer.STDIN_FRAME_PREFIX, (byte) 62, HttpTokens.SPACE, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, HttpTokens.COLON, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, HttpTokens.COLON, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, (byte) 44, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, TarConstants.LF_NORMAL, (byte) 10};
    private static final int SUBRIP_PREFIX_END_TIMECODE_OFFSET = 19;
    private static final byte[] SUBRIP_TIMECODE_EMPTY = new byte[]{HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE, HttpTokens.SPACE};
    private static final String SUBRIP_TIMECODE_FORMAT = "%02d:%02d:%02d,%03d";
    private static final long SUBRIP_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000;
    private static final String TAG = "MatroskaExtractor";
    private static final int TRACK_TYPE_AUDIO = 2;
    private static final int UNSET_ENTRY_ID = -1;
    private static final int VORBIS_MAX_INPUT_SIZE = 8192;
    private static final int WAVE_FORMAT_EXTENSIBLE = 65534;
    private static final int WAVE_FORMAT_PCM = 1;
    private static final int WAVE_FORMAT_SIZE = 18;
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
    private MatroskaExtractor$Track currentTrack;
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
    private final SparseArray<MatroskaExtractor$Track> tracks;
    private final VarintReader varintReader;
    private final ParsableByteArray vorbisNumPageSamples;

    private final class InnerEbmlReaderOutput implements EbmlReaderOutput {
        public int getElementType(int i) {
            switch (i) {
                case MatroskaExtractor.ID_TRACK_TYPE /*131*/:
                case MatroskaExtractor.ID_FLAG_DEFAULT /*136*/:
                case 155:
                case MatroskaExtractor.ID_CHANNELS /*159*/:
                case 176:
                case MatroskaExtractor.ID_CUE_TIME /*179*/:
                case MatroskaExtractor.ID_PIXEL_HEIGHT /*186*/:
                case 215:
                case 231:
                case 241:
                case MatroskaExtractor.ID_REFERENCE_BLOCK /*251*/:
                case MatroskaExtractor.ID_CONTENT_COMPRESSION_ALGORITHM /*16980*/:
                case MatroskaExtractor.ID_DOC_TYPE_READ_VERSION /*17029*/:
                case MatroskaExtractor.ID_EBML_READ_VERSION /*17143*/:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_ALGORITHM /*18401*/:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /*18408*/:
                case MatroskaExtractor.ID_CONTENT_ENCODING_ORDER /*20529*/:
                case MatroskaExtractor.ID_CONTENT_ENCODING_SCOPE /*20530*/:
                case MatroskaExtractor.ID_SEEK_POSITION /*21420*/:
                case MatroskaExtractor.ID_STEREO_MODE /*21432*/:
                case MatroskaExtractor.ID_DISPLAY_WIDTH /*21680*/:
                case MatroskaExtractor.ID_DISPLAY_UNIT /*21682*/:
                case MatroskaExtractor.ID_DISPLAY_HEIGHT /*21690*/:
                case MatroskaExtractor.ID_FLAG_FORCED /*21930*/:
                case MatroskaExtractor.ID_COLOUR_RANGE /*21945*/:
                case MatroskaExtractor.ID_COLOUR_TRANSFER /*21946*/:
                case MatroskaExtractor.ID_COLOUR_PRIMARIES /*21947*/:
                case MatroskaExtractor.ID_MAX_CLL /*21948*/:
                case MatroskaExtractor.ID_MAX_FALL /*21949*/:
                case MatroskaExtractor.ID_CODEC_DELAY /*22186*/:
                case MatroskaExtractor.ID_SEEK_PRE_ROLL /*22203*/:
                case MatroskaExtractor.ID_AUDIO_BIT_DEPTH /*25188*/:
                case MatroskaExtractor.ID_DEFAULT_DURATION /*2352003*/:
                case MatroskaExtractor.ID_TIMECODE_SCALE /*2807729*/:
                    return 2;
                case 134:
                case MatroskaExtractor.ID_DOC_TYPE /*17026*/:
                case MatroskaExtractor.ID_LANGUAGE /*2274716*/:
                    return 3;
                case 160:
                case 174:
                case MatroskaExtractor.ID_CUE_TRACK_POSITIONS /*183*/:
                case MatroskaExtractor.ID_CUE_POINT /*187*/:
                case 224:
                case 225:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_AES_SETTINGS /*18407*/:
                case MatroskaExtractor.ID_SEEK /*19899*/:
                case MatroskaExtractor.ID_CONTENT_COMPRESSION /*20532*/:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION /*20533*/:
                case MatroskaExtractor.ID_COLOUR /*21936*/:
                case MatroskaExtractor.ID_MASTERING_METADATA /*21968*/:
                case MatroskaExtractor.ID_CONTENT_ENCODING /*25152*/:
                case MatroskaExtractor.ID_CONTENT_ENCODINGS /*28032*/:
                case MatroskaExtractor.ID_PROJECTION /*30320*/:
                case MatroskaExtractor.ID_SEEK_HEAD /*290298740*/:
                case 357149030:
                case MatroskaExtractor.ID_TRACKS /*374648427*/:
                case MatroskaExtractor.ID_SEGMENT /*408125543*/:
                case MatroskaExtractor.ID_EBML /*440786851*/:
                case MatroskaExtractor.ID_CUES /*475249515*/:
                case MatroskaExtractor.ID_CLUSTER /*524531317*/:
                    return 1;
                case 161:
                case 163:
                case MatroskaExtractor.ID_CONTENT_COMPRESSION_SETTINGS /*16981*/:
                case MatroskaExtractor.ID_CONTENT_ENCRYPTION_KEY_ID /*18402*/:
                case MatroskaExtractor.ID_SEEK_ID /*21419*/:
                case MatroskaExtractor.ID_CODEC_PRIVATE /*25506*/:
                case MatroskaExtractor.ID_PROJECTION_PRIVATE /*30322*/:
                    return 4;
                case MatroskaExtractor.ID_SAMPLING_FREQUENCY /*181*/:
                case MatroskaExtractor.ID_DURATION /*17545*/:
                case MatroskaExtractor.ID_PRIMARY_R_CHROMATICITY_X /*21969*/:
                case MatroskaExtractor.ID_PRIMARY_R_CHROMATICITY_Y /*21970*/:
                case MatroskaExtractor.ID_PRIMARY_G_CHROMATICITY_X /*21971*/:
                case MatroskaExtractor.ID_PRIMARY_G_CHROMATICITY_Y /*21972*/:
                case MatroskaExtractor.ID_PRIMARY_B_CHROMATICITY_X /*21973*/:
                case MatroskaExtractor.ID_PRIMARY_B_CHROMATICITY_Y /*21974*/:
                case MatroskaExtractor.ID_WHITE_POINT_CHROMATICITY_X /*21975*/:
                case MatroskaExtractor.ID_WHITE_POINT_CHROMATICITY_Y /*21976*/:
                case MatroskaExtractor.ID_LUMNINANCE_MAX /*21977*/:
                case MatroskaExtractor.ID_LUMNINANCE_MIN /*21978*/:
                    return 5;
                default:
                    return 0;
            }
        }

        public boolean isLevel1Element(int i) {
            if (!(i == 357149030 || i == MatroskaExtractor.ID_CLUSTER || i == MatroskaExtractor.ID_CUES)) {
                if (i != MatroskaExtractor.ID_TRACKS) {
                    return false;
                }
            }
            return true;
        }

        private InnerEbmlReaderOutput() {
        }

        public void startMasterElement(int i, long j, long j2) throws ParserException {
            MatroskaExtractor.this.startMasterElement(i, j, j2);
        }

        public void endMasterElement(int i) throws ParserException {
            MatroskaExtractor.this.endMasterElement(i);
        }

        public void integerElement(int i, long j) throws ParserException {
            MatroskaExtractor.this.integerElement(i, j);
        }

        public void floatElement(int i, double d) throws ParserException {
            MatroskaExtractor.this.floatElement(i, d);
        }

        public void stringElement(int i, String str) throws ParserException {
            MatroskaExtractor.this.stringElement(i, str);
        }

        public void binaryElement(int i, int i2, ExtractorInput extractorInput) throws IOException, InterruptedException {
            MatroskaExtractor.this.binaryElement(i, i2, extractorInput);
        }
    }

    public void release() {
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
        ebmlReader = true;
        if ((i & 1) != 0) {
            ebmlReader = null;
        }
        this.seekForCuesEnabled = ebmlReader;
        this.varintReader = new VarintReader();
        this.tracks = new SparseArray();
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

    public boolean sniff(ExtractorInput extractorInput) throws IOException, InterruptedException {
        return new Sniffer().sniff(extractorInput);
    }

    public void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
    }

    public void seek(long j, long j2) {
        this.clusterTimecodeUs = C.TIME_UNSET;
        j = null;
        this.blockState = 0;
        this.reader.reset();
        this.varintReader.reset();
        resetSample();
        while (j < this.tracks.size()) {
            ((MatroskaExtractor$Track) this.tracks.valueAt(j)).reset();
            j++;
        }
    }

    public int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        int i = 0;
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
        while (i < this.tracks.size()) {
            ((MatroskaExtractor$Track) this.tracks.valueAt(i)).outputPendingSampleMetadata();
            i++;
        }
        return -1;
    }

    void startMasterElement(int i, long j, long j2) throws ParserException {
        if (i == 160) {
            this.sampleSeenReferenceBlock = false;
        } else if (i == 174) {
            this.currentTrack = new MatroskaExtractor$Track(0);
        } else if (i == ID_CUE_POINT) {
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
                if (j3 != -1) {
                    if (j3 != j) {
                        throw new ParserException("Multiple Segment elements not supported");
                    }
                }
                this.segmentContentPosition = j;
                this.segmentContentSize = j2;
            } else if (i == 475249515) {
                this.cueTimesUs = new LongArray();
                this.cueClusterPositions = new LongArray();
            } else if (i == 524531317) {
                if (this.sentSeekMap != 0) {
                    return;
                }
                if (this.seekForCuesEnabled == 0 || this.cuesContentPosition == -1) {
                    this.extractorOutput.seekMap(new SeekMap$Unseekable(this.durationUs));
                    this.sentSeekMap = true;
                    return;
                }
                this.seekForCues = true;
            }
        }
    }

    void endMasterElement(int i) throws ParserException {
        if (i != 160) {
            if (i == 174) {
                if (isCodecSupported(this.currentTrack.codecId) != 0) {
                    i = this.currentTrack;
                    i.initializeOutput(this.extractorOutput, i.number);
                    i = this.tracks;
                    MatroskaExtractor$Track matroskaExtractor$Track = this.currentTrack;
                    i.put(matroskaExtractor$Track.number, matroskaExtractor$Track);
                }
                this.currentTrack = 0;
            } else if (i == ID_SEEK) {
                i = this.seekEntryId;
                if (i != -1) {
                    r0 = this.seekEntryPosition;
                    if (r0 != -1) {
                        if (i == ID_CUES) {
                            this.cuesContentPosition = r0;
                        }
                    }
                }
                throw new ParserException("Mandatory element SeekID or SeekPosition not found");
            } else if (i == ID_CONTENT_ENCODING) {
                i = this.currentTrack;
                if (i.hasContentEncryption) {
                    CryptoData cryptoData = i.cryptoData;
                    if (cryptoData != null) {
                        SchemeData[] schemeDataArr = new SchemeData[1];
                        schemeDataArr[0] = new SchemeData(C.UUID_NIL, MimeTypes.VIDEO_WEBM, cryptoData.encryptionKey);
                        i.drmInitData = new DrmInitData(schemeDataArr);
                    } else {
                        throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
                    }
                }
            } else if (i == ID_CONTENT_ENCODINGS) {
                i = this.currentTrack;
                if (i.hasContentEncryption) {
                    if (i.sampleStrippedBytes != 0) {
                        throw new ParserException("Combining encryption and compression is not supported");
                    }
                }
            } else if (i == 357149030) {
                if (this.timecodeScale == C.TIME_UNSET) {
                    this.timecodeScale = 1000000;
                }
                r0 = this.durationTimecode;
                if (r0 != C.TIME_UNSET) {
                    this.durationUs = scaleTimecodeToUs(r0);
                }
            } else if (i != ID_TRACKS) {
                if (i == ID_CUES) {
                    if (this.sentSeekMap == 0) {
                        this.extractorOutput.seekMap(buildSeekMap());
                        this.sentSeekMap = true;
                    }
                }
            } else if (this.tracks.size() != 0) {
                this.extractorOutput.endTracks();
            } else {
                throw new ParserException("No valid tracks were found");
            }
        } else if (this.blockState == 2) {
            if (this.sampleSeenReferenceBlock == 0) {
                this.blockFlags |= 1;
            }
            commitSampleToOutput((MatroskaExtractor$Track) this.tracks.get(this.blockTrackNumber), this.blockTimeUs);
            this.blockState = 0;
        }
    }

    void integerElement(int i, long j) throws ParserException {
        String str = " not supported";
        StringBuilder stringBuilder;
        if (i != ID_CONTENT_ENCODING_ORDER) {
            if (i != ID_CONTENT_ENCODING_SCOPE) {
                boolean z = false;
                switch (i) {
                    case ID_TRACK_TYPE /*131*/:
                        this.currentTrack.type = (int) j;
                        return;
                    case ID_FLAG_DEFAULT /*136*/:
                        i = this.currentTrack;
                        if (j == 1) {
                            z = true;
                        }
                        i.flagDefault = z;
                        return;
                    case 155:
                        this.blockDurationUs = scaleTimecodeToUs(j);
                        return;
                    case ID_CHANNELS /*159*/:
                        this.currentTrack.channelCount = (int) j;
                        return;
                    case 176:
                        this.currentTrack.width = (int) j;
                        return;
                    case ID_CUE_TIME /*179*/:
                        this.cueTimesUs.add(scaleTimecodeToUs(j));
                        return;
                    case ID_PIXEL_HEIGHT /*186*/:
                        this.currentTrack.height = (int) j;
                        return;
                    case 215:
                        this.currentTrack.number = (int) j;
                        return;
                    case 231:
                        this.clusterTimecodeUs = scaleTimecodeToUs(j);
                        return;
                    case 241:
                        if (this.seenClusterPositionForCurrentCuePoint == 0) {
                            this.cueClusterPositions.add(j);
                            this.seenClusterPositionForCurrentCuePoint = true;
                            return;
                        }
                        return;
                    case ID_REFERENCE_BLOCK /*251*/:
                        this.sampleSeenReferenceBlock = true;
                        return;
                    case ID_CONTENT_COMPRESSION_ALGORITHM /*16980*/:
                        if (j != 3) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("ContentCompAlgo ");
                            stringBuilder.append(j);
                            stringBuilder.append(str);
                            throw new ParserException(stringBuilder.toString());
                        }
                        return;
                    case ID_DOC_TYPE_READ_VERSION /*17029*/:
                        if (j < 1 || j > 2) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("DocTypeReadVersion ");
                            stringBuilder.append(j);
                            stringBuilder.append(str);
                            throw new ParserException(stringBuilder.toString());
                        }
                        return;
                    case ID_EBML_READ_VERSION /*17143*/:
                        if (j != 1) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("EBMLReadVersion ");
                            stringBuilder.append(j);
                            stringBuilder.append(str);
                            throw new ParserException(stringBuilder.toString());
                        }
                        return;
                    case ID_CONTENT_ENCRYPTION_ALGORITHM /*18401*/:
                        if (j != 5) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("ContentEncAlgo ");
                            stringBuilder.append(j);
                            stringBuilder.append(str);
                            throw new ParserException(stringBuilder.toString());
                        }
                        return;
                    case ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /*18408*/:
                        if (j != 1) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("AESSettingsCipherMode ");
                            stringBuilder.append(j);
                            stringBuilder.append(str);
                            throw new ParserException(stringBuilder.toString());
                        }
                        return;
                    case ID_SEEK_POSITION /*21420*/:
                        this.seekEntryPosition = j + this.segmentContentPosition;
                        return;
                    case ID_STEREO_MODE /*21432*/:
                        i = (int) j;
                        if (i == 0) {
                            this.currentTrack.stereoMode = 0;
                            return;
                        } else if (i == 1) {
                            this.currentTrack.stereoMode = 2;
                            return;
                        } else if (i == 3) {
                            this.currentTrack.stereoMode = 1;
                            return;
                        } else if (i == 15) {
                            this.currentTrack.stereoMode = 3;
                            return;
                        } else {
                            return;
                        }
                    case ID_DISPLAY_WIDTH /*21680*/:
                        this.currentTrack.displayWidth = (int) j;
                        return;
                    case ID_DISPLAY_UNIT /*21682*/:
                        this.currentTrack.displayUnit = (int) j;
                        return;
                    case ID_DISPLAY_HEIGHT /*21690*/:
                        this.currentTrack.displayHeight = (int) j;
                        return;
                    case ID_FLAG_FORCED /*21930*/:
                        i = this.currentTrack;
                        if (j == 1) {
                            z = true;
                        }
                        i.flagForced = z;
                        return;
                    case ID_CODEC_DELAY /*22186*/:
                        this.currentTrack.codecDelayNs = j;
                        return;
                    case ID_SEEK_PRE_ROLL /*22203*/:
                        this.currentTrack.seekPreRollNs = j;
                        return;
                    case ID_AUDIO_BIT_DEPTH /*25188*/:
                        this.currentTrack.audioBitDepth = (int) j;
                        return;
                    case ID_DEFAULT_DURATION /*2352003*/:
                        this.currentTrack.defaultSampleDurationNs = (int) j;
                        return;
                    case ID_TIMECODE_SCALE /*2807729*/:
                        this.timecodeScale = j;
                        return;
                    default:
                        switch (i) {
                            case ID_COLOUR_RANGE /*21945*/:
                                i = (int) j;
                                if (i == 1) {
                                    this.currentTrack.colorRange = 2;
                                    return;
                                } else if (i == 2) {
                                    this.currentTrack.colorRange = 1;
                                    return;
                                } else {
                                    return;
                                }
                            case ID_COLOUR_TRANSFER /*21946*/:
                                i = (int) j;
                                if (i != 1) {
                                    if (i == 16) {
                                        this.currentTrack.colorTransfer = 6;
                                        return;
                                    } else if (i == 18) {
                                        this.currentTrack.colorTransfer = 7;
                                        return;
                                    } else if (!(i == 6 || i == 7)) {
                                        return;
                                    }
                                }
                                this.currentTrack.colorTransfer = 3;
                                return;
                            case ID_COLOUR_PRIMARIES /*21947*/:
                                i = this.currentTrack;
                                i.hasColorInfo = true;
                                int i2 = (int) j;
                                if (i2 == 1) {
                                    i.colorSpace = 1;
                                    return;
                                } else if (i2 == 9) {
                                    i.colorSpace = 6;
                                    return;
                                } else if (i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                                    this.currentTrack.colorSpace = 2;
                                    return;
                                } else {
                                    return;
                                }
                            case ID_MAX_CLL /*21948*/:
                                this.currentTrack.maxContentLuminance = (int) j;
                                return;
                            case ID_MAX_FALL /*21949*/:
                                this.currentTrack.maxFrameAverageLuminance = (int) j;
                                return;
                            default:
                                return;
                        }
                }
            } else if (j != 1) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("ContentEncodingScope ");
                stringBuilder.append(j);
                stringBuilder.append(str);
                throw new ParserException(stringBuilder.toString());
            }
        } else if (j != 0) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("ContentEncodingOrder ");
            stringBuilder.append(j);
            stringBuilder.append(str);
            throw new ParserException(stringBuilder.toString());
        }
    }

    void floatElement(int i, double d) {
        if (i == ID_SAMPLING_FREQUENCY) {
            this.currentTrack.sampleRate = (int) d;
        } else if (i != ID_DURATION) {
            switch (i) {
                case ID_PRIMARY_R_CHROMATICITY_X /*21969*/:
                    this.currentTrack.primaryRChromaticityX = (float) d;
                    return;
                case ID_PRIMARY_R_CHROMATICITY_Y /*21970*/:
                    this.currentTrack.primaryRChromaticityY = (float) d;
                    return;
                case ID_PRIMARY_G_CHROMATICITY_X /*21971*/:
                    this.currentTrack.primaryGChromaticityX = (float) d;
                    return;
                case ID_PRIMARY_G_CHROMATICITY_Y /*21972*/:
                    this.currentTrack.primaryGChromaticityY = (float) d;
                    return;
                case ID_PRIMARY_B_CHROMATICITY_X /*21973*/:
                    this.currentTrack.primaryBChromaticityX = (float) d;
                    return;
                case ID_PRIMARY_B_CHROMATICITY_Y /*21974*/:
                    this.currentTrack.primaryBChromaticityY = (float) d;
                    return;
                case ID_WHITE_POINT_CHROMATICITY_X /*21975*/:
                    this.currentTrack.whitePointChromaticityX = (float) d;
                    return;
                case ID_WHITE_POINT_CHROMATICITY_Y /*21976*/:
                    this.currentTrack.whitePointChromaticityY = (float) d;
                    return;
                case ID_LUMNINANCE_MAX /*21977*/:
                    this.currentTrack.maxMasteringLuminance = (float) d;
                    return;
                case ID_LUMNINANCE_MIN /*21978*/:
                    this.currentTrack.minMasteringLuminance = (float) d;
                    return;
                default:
                    return;
            }
        } else {
            this.durationTimecode = (long) d;
        }
    }

    void stringElement(int i, String str) throws ParserException {
        if (i == 134) {
            this.currentTrack.codecId = str;
        } else if (i != ID_DOC_TYPE) {
            if (i == ID_LANGUAGE) {
                MatroskaExtractor$Track.access$202(this.currentTrack, str);
            }
        } else if (DOC_TYPE_WEBM.equals(str) != 0) {
        } else {
            if (DOC_TYPE_MATROSKA.equals(str) == 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("DocType ");
                stringBuilder.append(str);
                stringBuilder.append(" not supported");
                throw new ParserException(stringBuilder.toString());
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    void binaryElement(int r20, int r21, com.google.android.exoplayer2.extractor.ExtractorInput r22) throws java.io.IOException, java.lang.InterruptedException {
        /*
        r19 = this;
        r0 = r19;
        r1 = r20;
        r2 = r21;
        r3 = r22;
        r4 = 161; // 0xa1 float:2.26E-43 double:7.95E-322;
        r5 = 163; // 0xa3 float:2.28E-43 double:8.05E-322;
        r6 = 4;
        r7 = 0;
        r8 = 1;
        if (r1 == r4) goto L_0x0094;
    L_0x0011:
        if (r1 == r5) goto L_0x0094;
    L_0x0013:
        r4 = 16981; // 0x4255 float:2.3795E-41 double:8.3897E-320;
        if (r1 == r4) goto L_0x0087;
    L_0x0017:
        r4 = 18402; // 0x47e2 float:2.5787E-41 double:9.092E-320;
        if (r1 == r4) goto L_0x0077;
    L_0x001b:
        r4 = 21419; // 0x53ab float:3.0014E-41 double:1.05824E-319;
        if (r1 == r4) goto L_0x0058;
    L_0x001f:
        r4 = 25506; // 0x63a2 float:3.5742E-41 double:1.26016E-319;
        if (r1 == r4) goto L_0x004b;
    L_0x0023:
        r4 = 30322; // 0x7672 float:4.249E-41 double:1.4981E-319;
        if (r1 != r4) goto L_0x0034;
    L_0x0027:
        r1 = r0.currentTrack;
        r4 = new byte[r2];
        r1.projectionData = r4;
        r1 = r1.projectionData;
        r3.readFully(r1, r7, r2);
        goto L_0x02b4;
    L_0x0034:
        r2 = new com.google.android.exoplayer2.ParserException;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "Unexpected id: ";
        r3.append(r4);
        r3.append(r1);
        r1 = r3.toString();
        r2.<init>(r1);
        throw r2;
    L_0x004b:
        r1 = r0.currentTrack;
        r4 = new byte[r2];
        r1.codecPrivate = r4;
        r1 = r1.codecPrivate;
        r3.readFully(r1, r7, r2);
        goto L_0x02b4;
    L_0x0058:
        r1 = r0.seekEntryIdBytes;
        r1 = r1.data;
        java.util.Arrays.fill(r1, r7);
        r1 = r0.seekEntryIdBytes;
        r1 = r1.data;
        r6 = r6 - r2;
        r3.readFully(r1, r6, r2);
        r1 = r0.seekEntryIdBytes;
        r1.setPosition(r7);
        r1 = r0.seekEntryIdBytes;
        r1 = r1.readUnsignedInt();
        r2 = (int) r1;
        r0.seekEntryId = r2;
        goto L_0x02b4;
    L_0x0077:
        r1 = new byte[r2];
        r3.readFully(r1, r7, r2);
        r2 = r0.currentTrack;
        r3 = new com.google.android.exoplayer2.extractor.TrackOutput$CryptoData;
        r3.<init>(r8, r1, r7, r7);
        r2.cryptoData = r3;
        goto L_0x02b4;
    L_0x0087:
        r1 = r0.currentTrack;
        r4 = new byte[r2];
        r1.sampleStrippedBytes = r4;
        r1 = r1.sampleStrippedBytes;
        r3.readFully(r1, r7, r2);
        goto L_0x02b4;
    L_0x0094:
        r4 = r0.blockState;
        r9 = 8;
        if (r4 != 0) goto L_0x00b9;
    L_0x009a:
        r4 = r0.varintReader;
        r10 = r4.readUnsignedVarint(r3, r7, r8, r9);
        r4 = (int) r10;
        r0.blockTrackNumber = r4;
        r4 = r0.varintReader;
        r4 = r4.getLastLength();
        r0.blockTrackNumberLength = r4;
        r10 = -9223372036854775807; // 0x8000000000000001 float:1.4E-45 double:-4.9E-324;
        r0.blockDurationUs = r10;
        r0.blockState = r8;
        r4 = r0.scratch;
        r4.reset();
    L_0x00b9:
        r4 = r0.tracks;
        r10 = r0.blockTrackNumber;
        r4 = r4.get(r10);
        r4 = (com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track) r4;
        if (r4 != 0) goto L_0x00cf;
    L_0x00c5:
        r1 = r0.blockTrackNumberLength;
        r1 = r2 - r1;
        r3.skipFully(r1);
        r0.blockState = r7;
        return;
    L_0x00cf:
        r10 = r0.blockState;
        if (r10 != r8) goto L_0x0281;
    L_0x00d3:
        r10 = 3;
        r0.readScratch(r3, r10);
        r11 = r0.scratch;
        r11 = r11.data;
        r12 = 2;
        r11 = r11[r12];
        r11 = r11 & 6;
        r11 = r11 >> r8;
        r13 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        if (r11 != 0) goto L_0x00fa;
    L_0x00e5:
        r0.blockLacingSampleCount = r8;
        r6 = r0.blockLacingSampleSizes;
        r6 = ensureArrayCapacity(r6, r8);
        r0.blockLacingSampleSizes = r6;
        r6 = r0.blockLacingSampleSizes;
        r11 = r0.blockTrackNumberLength;
        r2 = r2 - r11;
        r2 = r2 - r10;
        r6[r7] = r2;
    L_0x00f7:
        r6 = 1;
        goto L_0x0214;
    L_0x00fa:
        if (r1 != r5) goto L_0x0279;
    L_0x00fc:
        r0.readScratch(r3, r6);
        r14 = r0.scratch;
        r14 = r14.data;
        r14 = r14[r10];
        r14 = r14 & r13;
        r14 = r14 + r8;
        r0.blockLacingSampleCount = r14;
        r14 = r0.blockLacingSampleSizes;
        r15 = r0.blockLacingSampleCount;
        r14 = ensureArrayCapacity(r14, r15);
        r0.blockLacingSampleSizes = r14;
        if (r11 != r12) goto L_0x0122;
    L_0x0115:
        r10 = r0.blockTrackNumberLength;
        r2 = r2 - r10;
        r2 = r2 - r6;
        r6 = r0.blockLacingSampleCount;
        r2 = r2 / r6;
        r10 = r0.blockLacingSampleSizes;
        java.util.Arrays.fill(r10, r7, r6, r2);
        goto L_0x00f7;
    L_0x0122:
        if (r11 != r8) goto L_0x0159;
    L_0x0124:
        r6 = 0;
        r10 = 4;
        r11 = 0;
    L_0x0127:
        r14 = r0.blockLacingSampleCount;
        r15 = r14 + -1;
        if (r6 >= r15) goto L_0x014e;
    L_0x012d:
        r14 = r0.blockLacingSampleSizes;
        r14[r6] = r7;
    L_0x0131:
        r10 = r10 + r8;
        r0.readScratch(r3, r10);
        r14 = r0.scratch;
        r14 = r14.data;
        r15 = r10 + -1;
        r14 = r14[r15];
        r14 = r14 & r13;
        r15 = r0.blockLacingSampleSizes;
        r16 = r15[r6];
        r16 = r16 + r14;
        r15[r6] = r16;
        if (r14 == r13) goto L_0x0131;
    L_0x0148:
        r14 = r15[r6];
        r11 = r11 + r14;
        r6 = r6 + 1;
        goto L_0x0127;
    L_0x014e:
        r6 = r0.blockLacingSampleSizes;
        r14 = r14 - r8;
        r15 = r0.blockTrackNumberLength;
        r2 = r2 - r15;
        r2 = r2 - r10;
        r2 = r2 - r11;
        r6[r14] = r2;
        goto L_0x00f7;
    L_0x0159:
        if (r11 != r10) goto L_0x0262;
    L_0x015b:
        r6 = 0;
        r10 = 4;
        r11 = 0;
    L_0x015e:
        r14 = r0.blockLacingSampleCount;
        r15 = r14 + -1;
        if (r6 >= r15) goto L_0x0209;
    L_0x0164:
        r14 = r0.blockLacingSampleSizes;
        r14[r6] = r7;
        r10 = r10 + 1;
        r0.readScratch(r3, r10);
        r14 = r0.scratch;
        r14 = r14.data;
        r15 = r10 + -1;
        r14 = r14[r15];
        if (r14 == 0) goto L_0x0201;
    L_0x0177:
        r16 = 0;
        r14 = 0;
    L_0x017a:
        if (r14 >= r9) goto L_0x01cc;
    L_0x017c:
        r18 = 7 - r14;
        r18 = r8 << r18;
        r5 = r0.scratch;
        r5 = r5.data;
        r5 = r5[r15];
        r5 = r5 & r18;
        if (r5 == 0) goto L_0x01c2;
    L_0x018a:
        r10 = r10 + r14;
        r0.readScratch(r3, r10);
        r5 = r0.scratch;
        r5 = r5.data;
        r16 = r15 + 1;
        r5 = r5[r15];
        r5 = r5 & r13;
        r15 = r18 ^ -1;
        r5 = r5 & r15;
        r7 = (long) r5;
        r5 = r16;
    L_0x019d:
        r16 = r7;
        if (r5 >= r10) goto L_0x01b4;
    L_0x01a1:
        r7 = r16 << r9;
        r15 = r0.scratch;
        r15 = r15.data;
        r16 = r5 + 1;
        r5 = r15[r5];
        r5 = r5 & r13;
        r12 = (long) r5;
        r7 = r7 | r12;
        r5 = r16;
        r12 = 2;
        r13 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        goto L_0x019d;
    L_0x01b4:
        if (r6 <= 0) goto L_0x01cc;
    L_0x01b6:
        r14 = r14 * 7;
        r14 = r14 + 6;
        r7 = 1;
        r12 = r7 << r14;
        r12 = r12 - r7;
        r16 = r16 - r12;
        goto L_0x01cc;
    L_0x01c2:
        r14 = r14 + 1;
        r5 = 163; // 0xa3 float:2.28E-43 double:8.05E-322;
        r7 = 0;
        r8 = 1;
        r12 = 2;
        r13 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        goto L_0x017a;
    L_0x01cc:
        r7 = r16;
        r12 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r5 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1));
        if (r5 < 0) goto L_0x01f9;
    L_0x01d5:
        r12 = 2147483647; // 0x7fffffff float:NaN double:1.060997895E-314;
        r5 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1));
        if (r5 > 0) goto L_0x01f9;
    L_0x01dc:
        r5 = (int) r7;
        r7 = r0.blockLacingSampleSizes;
        if (r6 != 0) goto L_0x01e2;
    L_0x01e1:
        goto L_0x01e7;
    L_0x01e2:
        r8 = r6 + -1;
        r8 = r7[r8];
        r5 = r5 + r8;
    L_0x01e7:
        r7[r6] = r5;
        r5 = r0.blockLacingSampleSizes;
        r5 = r5[r6];
        r11 = r11 + r5;
        r6 = r6 + 1;
        r5 = 163; // 0xa3 float:2.28E-43 double:8.05E-322;
        r7 = 0;
        r8 = 1;
        r12 = 2;
        r13 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        goto L_0x015e;
    L_0x01f9:
        r1 = new com.google.android.exoplayer2.ParserException;
        r2 = "EBML lacing sample size out of range.";
        r1.<init>(r2);
        throw r1;
    L_0x0201:
        r1 = new com.google.android.exoplayer2.ParserException;
        r2 = "No valid varint length mask found";
        r1.<init>(r2);
        throw r1;
    L_0x0209:
        r5 = r0.blockLacingSampleSizes;
        r6 = 1;
        r14 = r14 - r6;
        r7 = r0.blockTrackNumberLength;
        r2 = r2 - r7;
        r2 = r2 - r10;
        r2 = r2 - r11;
        r5[r14] = r2;
    L_0x0214:
        r2 = r0.scratch;
        r2 = r2.data;
        r5 = 0;
        r7 = r2[r5];
        r5 = r7 << 8;
        r2 = r2[r6];
        r6 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        r2 = r2 & r6;
        r2 = r2 | r5;
        r5 = r0.clusterTimecodeUs;
        r7 = (long) r2;
        r7 = r0.scaleTimecodeToUs(r7);
        r5 = r5 + r7;
        r0.blockTimeUs = r5;
        r2 = r0.scratch;
        r2 = r2.data;
        r5 = 2;
        r2 = r2[r5];
        r2 = r2 & r9;
        if (r2 != r9) goto L_0x0239;
    L_0x0237:
        r2 = 1;
        goto L_0x023a;
    L_0x0239:
        r2 = 0;
    L_0x023a:
        r6 = r4.type;
        if (r6 == r5) goto L_0x0250;
    L_0x023e:
        r6 = 163; // 0xa3 float:2.28E-43 double:8.05E-322;
        if (r1 != r6) goto L_0x024e;
    L_0x0242:
        r6 = r0.scratch;
        r6 = r6.data;
        r6 = r6[r5];
        r5 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        r6 = r6 & r5;
        if (r6 != r5) goto L_0x024e;
    L_0x024d:
        goto L_0x0250;
    L_0x024e:
        r5 = 0;
        goto L_0x0251;
    L_0x0250:
        r5 = 1;
    L_0x0251:
        if (r2 == 0) goto L_0x0256;
    L_0x0253:
        r7 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        goto L_0x0257;
    L_0x0256:
        r7 = 0;
    L_0x0257:
        r2 = r5 | r7;
        r0.blockFlags = r2;
        r2 = 2;
        r0.blockState = r2;
        r2 = 0;
        r0.blockLacingSampleIndex = r2;
        goto L_0x0281;
    L_0x0262:
        r1 = new com.google.android.exoplayer2.ParserException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Unexpected lacing value: ";
        r2.append(r3);
        r2.append(r11);
        r2 = r2.toString();
        r1.<init>(r2);
        throw r1;
    L_0x0279:
        r1 = new com.google.android.exoplayer2.ParserException;
        r2 = "Lacing only supported in SimpleBlocks.";
        r1.<init>(r2);
        throw r1;
    L_0x0281:
        r2 = 163; // 0xa3 float:2.28E-43 double:8.05E-322;
        if (r1 != r2) goto L_0x02ac;
    L_0x0285:
        r1 = r0.blockLacingSampleIndex;
        r2 = r0.blockLacingSampleCount;
        if (r1 >= r2) goto L_0x02a8;
    L_0x028b:
        r2 = r0.blockLacingSampleSizes;
        r1 = r2[r1];
        r0.writeSampleData(r3, r4, r1);
        r1 = r0.blockTimeUs;
        r5 = r0.blockLacingSampleIndex;
        r6 = r4.defaultSampleDurationNs;
        r5 = r5 * r6;
        r5 = r5 / 1000;
        r5 = (long) r5;
        r1 = r1 + r5;
        r0.commitSampleToOutput(r4, r1);
        r1 = r0.blockLacingSampleIndex;
        r2 = 1;
        r1 = r1 + r2;
        r0.blockLacingSampleIndex = r1;
        goto L_0x0285;
    L_0x02a8:
        r1 = 0;
        r0.blockState = r1;
        goto L_0x02b4;
    L_0x02ac:
        r1 = 0;
        r2 = r0.blockLacingSampleSizes;
        r1 = r2[r1];
        r0.writeSampleData(r3, r4, r1);
    L_0x02b4:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.binaryElement(int, int, com.google.android.exoplayer2.extractor.ExtractorInput):void");
    }

    private void commitSampleToOutput(MatroskaExtractor$Track matroskaExtractor$Track, long j) {
        MatroskaExtractor matroskaExtractor = this;
        MatroskaExtractor$Track matroskaExtractor$Track2 = matroskaExtractor$Track;
        MatroskaExtractor$TrueHdSampleRechunker matroskaExtractor$TrueHdSampleRechunker = matroskaExtractor$Track2.trueHdSampleRechunker;
        if (matroskaExtractor$TrueHdSampleRechunker != null) {
            matroskaExtractor$TrueHdSampleRechunker.sampleMetadata(matroskaExtractor$Track2, j);
        } else {
            long j2 = j;
            MatroskaExtractor$Track matroskaExtractor$Track3;
            if (CODEC_ID_SUBRIP.equals(matroskaExtractor$Track2.codecId)) {
                matroskaExtractor$Track3 = matroskaExtractor$Track;
                commitSubtitleSample(matroskaExtractor$Track3, SUBRIP_TIMECODE_FORMAT, 19, 1000, SUBRIP_TIMECODE_EMPTY);
            } else {
                if (CODEC_ID_ASS.equals(matroskaExtractor$Track2.codecId)) {
                    matroskaExtractor$Track3 = matroskaExtractor$Track;
                    commitSubtitleSample(matroskaExtractor$Track3, SSA_TIMECODE_FORMAT, 21, SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR, SSA_TIMECODE_EMPTY);
                }
            }
            matroskaExtractor$Track2.output.sampleMetadata(j, matroskaExtractor.blockFlags, matroskaExtractor.sampleBytesWritten, 0, matroskaExtractor$Track2.cryptoData);
        }
        matroskaExtractor.sampleRead = true;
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
        this.sampleSignalByte = (byte) 0;
        this.sampleInitializationVectorRead = false;
        this.sampleStrippedBytes.reset();
    }

    private void readScratch(ExtractorInput extractorInput, int i) throws IOException, InterruptedException {
        if (this.scratch.limit() < i) {
            ParsableByteArray parsableByteArray;
            if (this.scratch.capacity() < i) {
                parsableByteArray = this.scratch;
                byte[] bArr = parsableByteArray.data;
                parsableByteArray.reset(Arrays.copyOf(bArr, Math.max(bArr.length * 2, i)), this.scratch.limit());
            }
            parsableByteArray = this.scratch;
            extractorInput.readFully(parsableByteArray.data, parsableByteArray.limit(), i - this.scratch.limit());
            this.scratch.setLimit(i);
        }
    }

    private void writeSampleData(ExtractorInput extractorInput, MatroskaExtractor$Track matroskaExtractor$Track, int i) throws IOException, InterruptedException {
        if (CODEC_ID_SUBRIP.equals(matroskaExtractor$Track.codecId)) {
            writeSubtitleSampleData(extractorInput, SUBRIP_PREFIX, i);
            return;
        }
        if (CODEC_ID_ASS.equals(matroskaExtractor$Track.codecId)) {
            writeSubtitleSampleData(extractorInput, SSA_PREFIX, i);
            return;
        }
        int i2;
        byte[] bArr;
        int i3;
        TrackOutput trackOutput = matroskaExtractor$Track.output;
        boolean z = true;
        if (!this.sampleEncodingHandled) {
            if (matroskaExtractor$Track.hasContentEncryption) {
                this.blockFlags &= -1073741825;
                i2 = 128;
                if (!this.sampleSignalByteRead) {
                    extractorInput.readFully(this.scratch.data, 0, 1);
                    this.sampleBytesRead++;
                    bArr = this.scratch.data;
                    if ((bArr[0] & 128) != 128) {
                        this.sampleSignalByte = bArr[0];
                        this.sampleSignalByteRead = true;
                    } else {
                        throw new ParserException("Extension bit is set in signal byte");
                    }
                }
                if (((this.sampleSignalByte & 1) == 1 ? 1 : null) != null) {
                    Object obj = (this.sampleSignalByte & 2) == 2 ? 1 : null;
                    this.blockFlags |= 1073741824;
                    if (!this.sampleInitializationVectorRead) {
                        extractorInput.readFully(this.encryptionInitializationVector.data, 0, 8);
                        this.sampleBytesRead += 8;
                        this.sampleInitializationVectorRead = true;
                        byte[] bArr2 = this.scratch.data;
                        if (obj == null) {
                            i2 = 0;
                        }
                        bArr2[0] = (byte) (i2 | 8);
                        this.scratch.setPosition(0);
                        trackOutput.sampleData(this.scratch, 1);
                        this.sampleBytesWritten++;
                        this.encryptionInitializationVector.setPosition(0);
                        trackOutput.sampleData(this.encryptionInitializationVector, 8);
                        this.sampleBytesWritten += 8;
                    }
                    if (obj != null) {
                        int i4;
                        if (!this.samplePartitionCountRead) {
                            extractorInput.readFully(this.scratch.data, 0, 1);
                            this.sampleBytesRead++;
                            this.scratch.setPosition(0);
                            this.samplePartitionCount = this.scratch.readUnsignedByte();
                            this.samplePartitionCountRead = true;
                        }
                        i3 = this.samplePartitionCount * 4;
                        this.scratch.reset(i3);
                        extractorInput.readFully(this.scratch.data, 0, i3);
                        this.sampleBytesRead += i3;
                        short s = (short) ((this.samplePartitionCount / 2) + 1);
                        i2 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.encryptionSubsampleDataBuffer;
                        if (byteBuffer == null || byteBuffer.capacity() < i2) {
                            this.encryptionSubsampleDataBuffer = ByteBuffer.allocate(i2);
                        }
                        this.encryptionSubsampleDataBuffer.position(0);
                        this.encryptionSubsampleDataBuffer.putShort(s);
                        i3 = 0;
                        int i5 = 0;
                        while (true) {
                            i4 = this.samplePartitionCount;
                            if (i3 >= i4) {
                                break;
                            }
                            i4 = this.scratch.readUnsignedIntToInt();
                            if (i3 % 2 == 0) {
                                this.encryptionSubsampleDataBuffer.putShort((short) (i4 - i5));
                            } else {
                                this.encryptionSubsampleDataBuffer.putInt(i4 - i5);
                            }
                            i3++;
                            i5 = i4;
                        }
                        i3 = (i - this.sampleBytesRead) - i5;
                        if (i4 % 2 == 1) {
                            this.encryptionSubsampleDataBuffer.putInt(i3);
                        } else {
                            this.encryptionSubsampleDataBuffer.putShort((short) i3);
                            this.encryptionSubsampleDataBuffer.putInt(0);
                        }
                        this.encryptionSubsampleData.reset(this.encryptionSubsampleDataBuffer.array(), i2);
                        trackOutput.sampleData(this.encryptionSubsampleData, i2);
                        this.sampleBytesWritten += i2;
                    }
                }
            } else {
                bArr = matroskaExtractor$Track.sampleStrippedBytes;
                if (bArr != null) {
                    this.sampleStrippedBytes.reset(bArr, bArr.length);
                }
            }
            this.sampleEncodingHandled = true;
        }
        i += this.sampleStrippedBytes.limit();
        if (!CODEC_ID_H264.equals(matroskaExtractor$Track.codecId)) {
            if (!CODEC_ID_H265.equals(matroskaExtractor$Track.codecId)) {
                if (matroskaExtractor$Track.trueHdSampleRechunker != null) {
                    if (this.sampleStrippedBytes.limit() != 0) {
                        z = false;
                    }
                    Assertions.checkState(z);
                    matroskaExtractor$Track.trueHdSampleRechunker.startSample(extractorInput, this.blockFlags, i);
                }
                while (true) {
                    i3 = this.sampleBytesRead;
                    if (i3 >= i) {
                        break;
                    }
                    readToOutput(extractorInput, trackOutput, i - i3);
                }
                if (CODEC_ID_VORBIS.equals(matroskaExtractor$Track.codecId) != null) {
                    this.vorbisNumPageSamples.setPosition(0);
                    trackOutput.sampleData(this.vorbisNumPageSamples, 4);
                    this.sampleBytesWritten += 4;
                }
            }
        }
        bArr = this.nalLength.data;
        bArr[0] = (byte) 0;
        bArr[1] = (byte) 0;
        bArr[2] = (byte) 0;
        int i6 = matroskaExtractor$Track.nalUnitLengthFieldLength;
        int i7 = 4 - i6;
        while (this.sampleBytesRead < i) {
            i2 = this.sampleCurrentNalBytesRemaining;
            if (i2 == 0) {
                readToTarget(extractorInput, bArr, i7, i6);
                this.nalLength.setPosition(0);
                this.sampleCurrentNalBytesRemaining = this.nalLength.readUnsignedIntToInt();
                this.nalStartCode.setPosition(0);
                trackOutput.sampleData(this.nalStartCode, 4);
                this.sampleBytesWritten += 4;
            } else {
                this.sampleCurrentNalBytesRemaining = i2 - readToOutput(extractorInput, trackOutput, i2);
            }
        }
        if (CODEC_ID_VORBIS.equals(matroskaExtractor$Track.codecId) != null) {
            this.vorbisNumPageSamples.setPosition(0);
            trackOutput.sampleData(this.vorbisNumPageSamples, 4);
            this.sampleBytesWritten += 4;
        }
    }

    private void writeSubtitleSampleData(ExtractorInput extractorInput, byte[] bArr, int i) throws IOException, InterruptedException {
        int length = bArr.length + i;
        if (this.subtitleSample.capacity() < length) {
            this.subtitleSample.data = Arrays.copyOf(bArr, length + i);
        } else {
            System.arraycopy(bArr, 0, this.subtitleSample.data, 0, bArr.length);
        }
        extractorInput.readFully(this.subtitleSample.data, bArr.length, i);
        this.subtitleSample.reset(length);
    }

    private void commitSubtitleSample(MatroskaExtractor$Track matroskaExtractor$Track, String str, int i, long j, byte[] bArr) {
        setSampleDuration(this.subtitleSample.data, this.blockDurationUs, str, i, j, bArr);
        matroskaExtractor$Track = matroskaExtractor$Track.output;
        str = this.subtitleSample;
        matroskaExtractor$Track.sampleData(str, str.limit());
        this.sampleBytesWritten += this.subtitleSample.limit();
    }

    private static void setSampleDuration(byte[] bArr, long j, String str, int i, long j2, byte[] bArr2) {
        Object obj;
        Object obj2;
        int i2;
        if (j == C.TIME_UNSET) {
            obj = bArr2;
            obj2 = obj;
        } else {
            long j3 = j - (((long) (((int) (j / 3600000000L)) * 3600)) * 1000000);
            j3 -= ((long) (((int) (j3 / 60000000)) * 60)) * 1000000;
            i2 = (int) ((j3 - (((long) ((int) (j3 / 1000000))) * 1000000)) / j2);
            Object[] objArr = new Object[]{Integer.valueOf(r2), Integer.valueOf(r1), Integer.valueOf(r8), Integer.valueOf(i2)};
            String str2 = str;
            obj2 = Util.getUtf8Bytes(String.format(Locale.US, str, objArr));
            obj = bArr2;
        }
        byte[] bArr3 = bArr;
        i2 = i;
        System.arraycopy(obj2, 0, bArr, i, obj.length);
    }

    private void readToTarget(ExtractorInput extractorInput, byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        int min = Math.min(i2, this.sampleStrippedBytes.bytesLeft());
        extractorInput.readFully(bArr, i + min, i2 - min);
        if (min > 0) {
            this.sampleStrippedBytes.readBytes(bArr, i, min);
        }
        this.sampleBytesRead += i2;
    }

    private int readToOutput(ExtractorInput extractorInput, TrackOutput trackOutput, int i) throws IOException, InterruptedException {
        int bytesLeft = this.sampleStrippedBytes.bytesLeft();
        if (bytesLeft > 0) {
            extractorInput = Math.min(i, bytesLeft);
            trackOutput.sampleData(this.sampleStrippedBytes, extractorInput);
        } else {
            extractorInput = trackOutput.sampleData(extractorInput, i, false);
        }
        this.sampleBytesRead += extractorInput;
        this.sampleBytesWritten += extractorInput;
        return extractorInput;
    }

    private SeekMap buildSeekMap() {
        if (!(this.segmentContentPosition == -1 || this.durationUs == C.TIME_UNSET)) {
            LongArray longArray = this.cueTimesUs;
            if (!(longArray == null || longArray.size() == 0)) {
                longArray = this.cueClusterPositions;
                if (longArray != null) {
                    if (longArray.size() == this.cueTimesUs.size()) {
                        int i;
                        int size = this.cueTimesUs.size();
                        int[] iArr = new int[size];
                        long[] jArr = new long[size];
                        long[] jArr2 = new long[size];
                        long[] jArr3 = new long[size];
                        int i2 = 0;
                        for (i = 0; i < size; i++) {
                            jArr3[i] = this.cueTimesUs.get(i);
                            jArr[i] = this.segmentContentPosition + this.cueClusterPositions.get(i);
                        }
                        while (true) {
                            i = size - 1;
                            if (i2 < i) {
                                i = i2 + 1;
                                iArr[i2] = (int) (jArr[i] - jArr[i2]);
                                jArr2[i2] = jArr3[i] - jArr3[i2];
                                i2 = i;
                            } else {
                                iArr[i] = (int) ((this.segmentContentPosition + this.segmentContentSize) - jArr[i]);
                                jArr2[i] = this.durationUs - jArr3[i];
                                this.cueTimesUs = null;
                                this.cueClusterPositions = null;
                                return new ChunkIndex(iArr, jArr, jArr2, jArr3);
                            }
                        }
                    }
                }
            }
        }
        this.cueTimesUs = null;
        this.cueClusterPositions = null;
        return new SeekMap$Unseekable(this.durationUs);
    }

    private boolean maybeSeekForCues(PositionHolder positionHolder, long j) {
        if (this.seekForCues) {
            this.seekPositionAfterBuildingCues = j;
            positionHolder.position = this.cuesContentPosition;
            this.seekForCues = false;
            return true;
        }
        if (this.sentSeekMap != null) {
            j = this.seekPositionAfterBuildingCues;
            if (j != -1) {
                positionHolder.position = j;
                this.seekPositionAfterBuildingCues = -1;
                return true;
            }
        }
        return false;
    }

    private long scaleTimecodeToUs(long j) throws ParserException {
        long j2 = this.timecodeScale;
        if (j2 != C.TIME_UNSET) {
            return Util.scaleLargeTimestamp(j, j2, 1000);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    private static boolean isCodecSupported(String str) {
        if (!(CODEC_ID_VP8.equals(str) || CODEC_ID_VP9.equals(str) || CODEC_ID_MPEG2.equals(str) || CODEC_ID_MPEG4_SP.equals(str) || CODEC_ID_MPEG4_ASP.equals(str) || CODEC_ID_MPEG4_AP.equals(str) || CODEC_ID_H264.equals(str) || CODEC_ID_H265.equals(str) || CODEC_ID_FOURCC.equals(str) || CODEC_ID_THEORA.equals(str) || CODEC_ID_OPUS.equals(str) || CODEC_ID_VORBIS.equals(str) || CODEC_ID_AAC.equals(str) || CODEC_ID_MP2.equals(str) || CODEC_ID_MP3.equals(str) || CODEC_ID_AC3.equals(str) || CODEC_ID_E_AC3.equals(str) || CODEC_ID_TRUEHD.equals(str) || CODEC_ID_DTS.equals(str) || CODEC_ID_DTS_EXPRESS.equals(str) || CODEC_ID_DTS_LOSSLESS.equals(str) || CODEC_ID_FLAC.equals(str) || CODEC_ID_ACM.equals(str) || CODEC_ID_PCM_INT_LIT.equals(str) || CODEC_ID_SUBRIP.equals(str) || CODEC_ID_ASS.equals(str) || CODEC_ID_VOBSUB.equals(str) || CODEC_ID_PGS.equals(str))) {
            if (CODEC_ID_DVBSUB.equals(str) == null) {
                return null;
            }
        }
        return true;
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
}
