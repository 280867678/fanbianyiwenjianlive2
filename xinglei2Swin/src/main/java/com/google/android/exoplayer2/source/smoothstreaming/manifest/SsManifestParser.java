package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmInitData.SchemeData;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.googlecode.mp4parser.boxes.AC3SpecificBox;
import com.googlecode.mp4parser.boxes.EC3SpecificBox;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

public class SsManifestParser implements ParsingLoadable$Parser<SsManifest> {
    private final XmlPullParserFactory xmlParserFactory;

    public static class MissingFieldException extends ParserException {
        public MissingFieldException(String str) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Missing required field: ");
            stringBuilder.append(str);
            super(stringBuilder.toString());
        }
    }

    private static class ProtectionParser extends SsManifestParser$ElementParser {
        public static final String KEY_SYSTEM_ID = "SystemID";
        public static final String TAG = "Protection";
        public static final String TAG_PROTECTION_HEADER = "ProtectionHeader";
        private boolean inProtectionHeader;
        private byte[] initData;
        private UUID uuid;

        public ProtectionParser(SsManifestParser$ElementParser ssManifestParser$ElementParser, String str) {
            super(ssManifestParser$ElementParser, str, TAG);
        }

        public boolean handleChildInline(String str) {
            return TAG_PROTECTION_HEADER.equals(str);
        }

        public void parseStartTag(XmlPullParser xmlPullParser) {
            if (TAG_PROTECTION_HEADER.equals(xmlPullParser.getName())) {
                this.inProtectionHeader = true;
                this.uuid = UUID.fromString(stripCurlyBraces(xmlPullParser.getAttributeValue(null, KEY_SYSTEM_ID)));
            }
        }

        public void parseText(XmlPullParser xmlPullParser) {
            if (this.inProtectionHeader) {
                this.initData = Base64.decode(xmlPullParser.getText(), 0);
            }
        }

        public void parseEndTag(XmlPullParser xmlPullParser) {
            if (TAG_PROTECTION_HEADER.equals(xmlPullParser.getName()) != null) {
                this.inProtectionHeader = null;
            }
        }

        public Object build() {
            UUID uuid = this.uuid;
            return new SsManifest$ProtectionElement(uuid, PsshAtomUtil.buildPsshAtom(uuid, this.initData));
        }

        private static String stripCurlyBraces(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }
    }

    private static class QualityLevelParser extends SsManifestParser$ElementParser {
        private static final String KEY_BITRATE = "Bitrate";
        private static final String KEY_CHANNELS = "Channels";
        private static final String KEY_CODEC_PRIVATE_DATA = "CodecPrivateData";
        private static final String KEY_FOUR_CC = "FourCC";
        private static final String KEY_INDEX = "Index";
        private static final String KEY_LANGUAGE = "Language";
        private static final String KEY_MAX_HEIGHT = "MaxHeight";
        private static final String KEY_MAX_WIDTH = "MaxWidth";
        private static final String KEY_SAMPLING_RATE = "SamplingRate";
        private static final String KEY_TYPE = "Type";
        public static final String TAG = "QualityLevel";
        private Format format;

        public QualityLevelParser(SsManifestParser$ElementParser ssManifestParser$ElementParser, String str) {
            super(ssManifestParser$ElementParser, str, TAG);
        }

        public void parseStartTag(XmlPullParser xmlPullParser) throws ParserException {
            int intValue = ((Integer) getNormalizedAttribute(KEY_TYPE)).intValue();
            String attributeValue = xmlPullParser.getAttributeValue(null, KEY_INDEX);
            int parseRequiredInt = parseRequiredInt(xmlPullParser, KEY_BITRATE);
            String fourCCToMimeType = fourCCToMimeType(parseRequiredString(xmlPullParser, KEY_FOUR_CC));
            String str = KEY_CODEC_PRIVATE_DATA;
            if (intValue == 2) {
                this.format = Format.createVideoContainerFormat(attributeValue, "video/mp4", fourCCToMimeType, null, parseRequiredInt, parseRequiredInt(xmlPullParser, KEY_MAX_WIDTH), parseRequiredInt(xmlPullParser, KEY_MAX_HEIGHT), -1.0f, buildCodecSpecificData(xmlPullParser.getAttributeValue(null, str)), 0);
                return;
            }
            String str2 = KEY_LANGUAGE;
            if (intValue == 1) {
                String str3 = MimeTypes.AUDIO_AAC;
                if (fourCCToMimeType == null) {
                    fourCCToMimeType = str3;
                }
                int parseRequiredInt2 = parseRequiredInt(xmlPullParser, KEY_CHANNELS);
                int parseRequiredInt3 = parseRequiredInt(xmlPullParser, KEY_SAMPLING_RATE);
                xmlPullParser = buildCodecSpecificData(xmlPullParser.getAttributeValue(null, str));
                if (xmlPullParser.isEmpty() && str3.equals(fourCCToMimeType)) {
                    xmlPullParser = Collections.singletonList(CodecSpecificDataUtil.buildAacLcAudioSpecificConfig(parseRequiredInt3, parseRequiredInt2));
                }
                this.format = Format.createAudioContainerFormat(attributeValue, "audio/mp4", fourCCToMimeType, null, parseRequiredInt, parseRequiredInt2, parseRequiredInt3, xmlPullParser, 0, (String) getNormalizedAttribute(str2));
            } else if (intValue == 3) {
                this.format = Format.createTextContainerFormat(attributeValue, MimeTypes.APPLICATION_MP4, fourCCToMimeType, null, parseRequiredInt, 0, (String) getNormalizedAttribute(str2));
            } else {
                this.format = Format.createContainerFormat(attributeValue, MimeTypes.APPLICATION_MP4, fourCCToMimeType, null, parseRequiredInt, 0, null);
            }
        }

        public Object build() {
            return this.format;
        }

        private static List<byte[]> buildCodecSpecificData(String str) {
            Object arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                str = Util.getBytesFromHexString(str);
                Object[] splitNalUnits = CodecSpecificDataUtil.splitNalUnits(str);
                if (splitNalUnits == null) {
                    arrayList.add(str);
                } else {
                    Collections.addAll(arrayList, splitNalUnits);
                }
            }
            return arrayList;
        }

        private static String fourCCToMimeType(String str) {
            if (!(str.equalsIgnoreCase("H264") || str.equalsIgnoreCase("X264") || str.equalsIgnoreCase("AVC1"))) {
                if (!str.equalsIgnoreCase("DAVC")) {
                    if (!(str.equalsIgnoreCase("AAC") || str.equalsIgnoreCase("AACL") || str.equalsIgnoreCase("AACH"))) {
                        if (!str.equalsIgnoreCase("AACP")) {
                            if (str.equalsIgnoreCase("TTML")) {
                                return MimeTypes.APPLICATION_TTML;
                            }
                            if (!str.equalsIgnoreCase(AudioSampleEntry.TYPE8)) {
                                if (!str.equalsIgnoreCase(AC3SpecificBox.TYPE)) {
                                    if (!str.equalsIgnoreCase(AudioSampleEntry.TYPE9)) {
                                        if (!str.equalsIgnoreCase(EC3SpecificBox.TYPE)) {
                                            if (str.equalsIgnoreCase("dtsc")) {
                                                return MimeTypes.AUDIO_DTS;
                                            }
                                            if (!str.equalsIgnoreCase(AudioSampleEntry.TYPE12)) {
                                                if (!str.equalsIgnoreCase(AudioSampleEntry.TYPE11)) {
                                                    if (str.equalsIgnoreCase(AudioSampleEntry.TYPE13)) {
                                                        return MimeTypes.AUDIO_DTS_EXPRESS;
                                                    }
                                                    return str.equalsIgnoreCase("opus") != null ? MimeTypes.AUDIO_OPUS : null;
                                                }
                                            }
                                            return MimeTypes.AUDIO_DTS_HD;
                                        }
                                    }
                                    return MimeTypes.AUDIO_E_AC3;
                                }
                            }
                            return MimeTypes.AUDIO_AC3;
                        }
                    }
                    return MimeTypes.AUDIO_AAC;
                }
            }
            return "video/avc";
        }
    }

    private static class SmoothStreamingMediaParser extends SsManifestParser$ElementParser {
        private static final String KEY_DURATION = "Duration";
        private static final String KEY_DVR_WINDOW_LENGTH = "DVRWindowLength";
        private static final String KEY_IS_LIVE = "IsLive";
        private static final String KEY_LOOKAHEAD_COUNT = "LookaheadCount";
        private static final String KEY_MAJOR_VERSION = "MajorVersion";
        private static final String KEY_MINOR_VERSION = "MinorVersion";
        private static final String KEY_TIME_SCALE = "TimeScale";
        public static final String TAG = "SmoothStreamingMedia";
        private long duration;
        private long dvrWindowLength;
        private boolean isLive;
        private int lookAheadCount = -1;
        private int majorVersion;
        private int minorVersion;
        private SsManifest$ProtectionElement protectionElement = null;
        private final List<SsManifest$StreamElement> streamElements = new LinkedList();
        private long timescale;

        public SmoothStreamingMediaParser(SsManifestParser$ElementParser ssManifestParser$ElementParser, String str) {
            super(ssManifestParser$ElementParser, str, TAG);
        }

        public void parseStartTag(XmlPullParser xmlPullParser) throws ParserException {
            this.majorVersion = parseRequiredInt(xmlPullParser, KEY_MAJOR_VERSION);
            this.minorVersion = parseRequiredInt(xmlPullParser, KEY_MINOR_VERSION);
            String str = KEY_TIME_SCALE;
            this.timescale = parseLong(xmlPullParser, str, 10000000);
            this.duration = parseRequiredLong(xmlPullParser, KEY_DURATION);
            this.dvrWindowLength = parseLong(xmlPullParser, KEY_DVR_WINDOW_LENGTH, 0);
            this.lookAheadCount = parseInt(xmlPullParser, KEY_LOOKAHEAD_COUNT, -1);
            this.isLive = parseBoolean(xmlPullParser, KEY_IS_LIVE, false);
            putNormalizedAttribute(str, Long.valueOf(this.timescale));
        }

        public void addChild(Object obj) {
            if (obj instanceof SsManifest$StreamElement) {
                this.streamElements.add((SsManifest$StreamElement) obj);
            } else if (obj instanceof SsManifest$ProtectionElement) {
                Assertions.checkState(this.protectionElement == null);
                this.protectionElement = (SsManifest$ProtectionElement) obj;
            }
        }

        public Object build() {
            SsManifest$StreamElement[] ssManifest$StreamElementArr = new SsManifest$StreamElement[this.streamElements.size()];
            this.streamElements.toArray(ssManifest$StreamElementArr);
            SsManifest$ProtectionElement ssManifest$ProtectionElement = this.protectionElement;
            if (ssManifest$ProtectionElement != null) {
                SchemeData[] schemeDataArr = new SchemeData[1];
                schemeDataArr[0] = new SchemeData(ssManifest$ProtectionElement.uuid, "video/mp4", ssManifest$ProtectionElement.data);
                DrmInitData drmInitData = new DrmInitData(schemeDataArr);
                for (SsManifest$StreamElement ssManifest$StreamElement : ssManifest$StreamElementArr) {
                    int i = 0;
                    while (true) {
                        Format[] formatArr = ssManifest$StreamElement.formats;
                        if (i >= formatArr.length) {
                            break;
                        }
                        formatArr[i] = formatArr[i].copyWithDrmInitData(drmInitData);
                        i++;
                    }
                }
            }
            return new SsManifest(this.majorVersion, this.minorVersion, this.timescale, this.duration, this.dvrWindowLength, this.lookAheadCount, this.isLive, this.protectionElement, ssManifest$StreamElementArr);
        }
    }

    private static class StreamIndexParser extends SsManifestParser$ElementParser {
        private static final String KEY_DISPLAY_HEIGHT = "DisplayHeight";
        private static final String KEY_DISPLAY_WIDTH = "DisplayWidth";
        private static final String KEY_FRAGMENT_DURATION = "d";
        private static final String KEY_FRAGMENT_REPEAT_COUNT = "r";
        private static final String KEY_FRAGMENT_START_TIME = "t";
        private static final String KEY_LANGUAGE = "Language";
        private static final String KEY_MAX_HEIGHT = "MaxHeight";
        private static final String KEY_MAX_WIDTH = "MaxWidth";
        private static final String KEY_NAME = "Name";
        private static final String KEY_SUB_TYPE = "Subtype";
        private static final String KEY_TIME_SCALE = "TimeScale";
        private static final String KEY_TYPE = "Type";
        private static final String KEY_TYPE_AUDIO = "audio";
        private static final String KEY_TYPE_TEXT = "text";
        private static final String KEY_TYPE_VIDEO = "video";
        private static final String KEY_URL = "Url";
        public static final String TAG = "StreamIndex";
        private static final String TAG_STREAM_FRAGMENT = "c";
        private final String baseUri;
        private int displayHeight;
        private int displayWidth;
        private final List<Format> formats = new LinkedList();
        private String language;
        private long lastChunkDuration;
        private int maxHeight;
        private int maxWidth;
        private String name;
        private ArrayList<Long> startTimes;
        private String subType;
        private long timescale;
        private int type;
        private String url;

        public StreamIndexParser(SsManifestParser$ElementParser ssManifestParser$ElementParser, String str) {
            super(ssManifestParser$ElementParser, str, TAG);
            this.baseUri = str;
        }

        public boolean handleChildInline(String str) {
            return TAG_STREAM_FRAGMENT.equals(str);
        }

        public void parseStartTag(XmlPullParser xmlPullParser) throws ParserException {
            if (TAG_STREAM_FRAGMENT.equals(xmlPullParser.getName())) {
                parseStreamFragmentStartTag(xmlPullParser);
            } else {
                parseStreamElementStartTag(xmlPullParser);
            }
        }

        private void parseStreamFragmentStartTag(XmlPullParser xmlPullParser) throws ParserException {
            int size = this.startTimes.size();
            long parseLong = parseLong(xmlPullParser, KEY_FRAGMENT_START_TIME, C.TIME_UNSET);
            int i = 1;
            if (parseLong == C.TIME_UNSET) {
                if (size == 0) {
                    parseLong = 0;
                } else if (this.lastChunkDuration != -1) {
                    parseLong = ((Long) this.startTimes.get(size - 1)).longValue() + this.lastChunkDuration;
                } else {
                    throw new ParserException("Unable to infer start time");
                }
            }
            this.startTimes.add(Long.valueOf(parseLong));
            this.lastChunkDuration = parseLong(xmlPullParser, KEY_FRAGMENT_DURATION, C.TIME_UNSET);
            long parseLong2 = parseLong(xmlPullParser, KEY_FRAGMENT_REPEAT_COUNT, 1);
            if (parseLong2 > 1) {
                if (this.lastChunkDuration == C.TIME_UNSET) {
                    throw new ParserException("Repeated chunk with unspecified duration");
                }
            }
            while (true) {
                long j = (long) i;
                if (j < parseLong2) {
                    this.startTimes.add(Long.valueOf((this.lastChunkDuration * j) + parseLong));
                    i++;
                } else {
                    return;
                }
            }
        }

        private void parseStreamElementStartTag(XmlPullParser xmlPullParser) throws ParserException {
            this.type = parseType(xmlPullParser);
            putNormalizedAttribute(KEY_TYPE, Integer.valueOf(this.type));
            int i = this.type;
            String str = KEY_SUB_TYPE;
            if (i == 3) {
                this.subType = parseRequiredString(xmlPullParser, str);
            } else {
                this.subType = xmlPullParser.getAttributeValue(null, str);
            }
            this.name = xmlPullParser.getAttributeValue(null, KEY_NAME);
            this.url = parseRequiredString(xmlPullParser, KEY_URL);
            this.maxWidth = parseInt(xmlPullParser, KEY_MAX_WIDTH, -1);
            this.maxHeight = parseInt(xmlPullParser, KEY_MAX_HEIGHT, -1);
            this.displayWidth = parseInt(xmlPullParser, KEY_DISPLAY_WIDTH, -1);
            this.displayHeight = parseInt(xmlPullParser, KEY_DISPLAY_HEIGHT, -1);
            str = KEY_LANGUAGE;
            this.language = xmlPullParser.getAttributeValue(null, str);
            putNormalizedAttribute(str, this.language);
            str = KEY_TIME_SCALE;
            this.timescale = (long) parseInt(xmlPullParser, str, -1);
            if (this.timescale == -1) {
                this.timescale = ((Long) getNormalizedAttribute(str)).longValue();
            }
            this.startTimes = new ArrayList();
        }

        private int parseType(XmlPullParser xmlPullParser) throws ParserException {
            String str = KEY_TYPE;
            xmlPullParser = xmlPullParser.getAttributeValue(null, str);
            if (xmlPullParser == null) {
                throw new MissingFieldException(str);
            } else if ("audio".equalsIgnoreCase(xmlPullParser)) {
                return 1;
            } else {
                if ("video".equalsIgnoreCase(xmlPullParser)) {
                    return 2;
                }
                if ("text".equalsIgnoreCase(xmlPullParser)) {
                    return 3;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid key value[");
                stringBuilder.append(xmlPullParser);
                stringBuilder.append("]");
                throw new ParserException(stringBuilder.toString());
            }
        }

        public void addChild(Object obj) {
            if (obj instanceof Format) {
                this.formats.add((Format) obj);
            }
        }

        public Object build() {
            Format[] formatArr = new Format[this.formats.size()];
            Format[] formatArr2 = formatArr;
            this.formats.toArray(formatArr);
            SsManifest$StreamElement ssManifest$StreamElement = r2;
            SsManifest$StreamElement ssManifest$StreamElement2 = new SsManifest$StreamElement(this.baseUri, this.url, this.type, this.subType, this.timescale, this.name, this.maxWidth, this.maxHeight, this.displayWidth, this.displayHeight, this.language, formatArr2, this.startTimes, this.lastChunkDuration);
            return ssManifest$StreamElement;
        }
    }

    public SsManifestParser() {
        try {
            this.xmlParserFactory = XmlPullParserFactory.newInstance();
        } catch (Throwable e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    public SsManifest parse(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser newPullParser = this.xmlParserFactory.newPullParser();
            newPullParser.setInput(inputStream, null);
            return (SsManifest) new SmoothStreamingMediaParser(null, uri.toString()).parse(newPullParser);
        } catch (Uri uri2) {
            throw new ParserException(uri2);
        }
    }
}
