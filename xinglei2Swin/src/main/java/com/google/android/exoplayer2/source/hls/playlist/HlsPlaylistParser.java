package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmInitData.SchemeData;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class HlsPlaylistParser implements ParsingLoadable$Parser<HlsPlaylist> {
    private static final String ATTR_CLOSED_CAPTIONS_NONE = "CLOSED-CAPTIONS=NONE";
    private static final String BOOLEAN_FALSE = "NO";
    private static final String BOOLEAN_TRUE = "YES";
    private static final String KEYFORMAT_IDENTITY = "identity";
    private static final String KEYFORMAT_WIDEVINE_PSSH_BINARY = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed";
    private static final String KEYFORMAT_WIDEVINE_PSSH_JSON = "com.widevine";
    private static final String METHOD_AES_128 = "AES-128";
    private static final String METHOD_NONE = "NONE";
    private static final String METHOD_SAMPLE_AES = "SAMPLE-AES";
    private static final String METHOD_SAMPLE_AES_CENC = "SAMPLE-AES-CENC";
    private static final String METHOD_SAMPLE_AES_CTR = "SAMPLE-AES-CTR";
    private static final String PLAYLIST_HEADER = "#EXTM3U";
    private static final Pattern REGEX_ATTR_BYTERANGE = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    private static final Pattern REGEX_AUDIO = Pattern.compile("AUDIO=\"(.+?)\"");
    private static final Pattern REGEX_AUTOSELECT = compileBooleanAttrPattern("AUTOSELECT");
    private static final Pattern REGEX_AVERAGE_BANDWIDTH = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    private static final Pattern REGEX_BANDWIDTH = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    private static final Pattern REGEX_BYTERANGE = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    private static final Pattern REGEX_CODECS = Pattern.compile("CODECS=\"(.+?)\"");
    private static final Pattern REGEX_DEFAULT = compileBooleanAttrPattern("DEFAULT");
    private static final Pattern REGEX_FORCED = compileBooleanAttrPattern("FORCED");
    private static final Pattern REGEX_FRAME_RATE = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    private static final Pattern REGEX_GROUP_ID = Pattern.compile("GROUP-ID=\"(.+?)\"");
    private static final Pattern REGEX_INSTREAM_ID = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    private static final Pattern REGEX_IV = Pattern.compile("IV=([^,.*]+)");
    private static final Pattern REGEX_KEYFORMAT = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    private static final Pattern REGEX_LANGUAGE = Pattern.compile("LANGUAGE=\"(.+?)\"");
    private static final Pattern REGEX_MEDIA_DURATION = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    private static final Pattern REGEX_MEDIA_SEQUENCE = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    private static final Pattern REGEX_METHOD = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(,|$)");
    private static final Pattern REGEX_NAME = Pattern.compile("NAME=\"(.+?)\"");
    private static final Pattern REGEX_PLAYLIST_TYPE = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    private static final Pattern REGEX_RESOLUTION = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    private static final Pattern REGEX_TARGET_DURATION = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    private static final Pattern REGEX_TIME_OFFSET = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    private static final Pattern REGEX_TYPE = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    private static final Pattern REGEX_URI = Pattern.compile("URI=\"(.+?)\"");
    private static final Pattern REGEX_VERSION = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    private static final String TAG_BYTERANGE = "#EXT-X-BYTERANGE";
    private static final String TAG_DISCONTINUITY = "#EXT-X-DISCONTINUITY";
    private static final String TAG_DISCONTINUITY_SEQUENCE = "#EXT-X-DISCONTINUITY-SEQUENCE";
    private static final String TAG_ENDLIST = "#EXT-X-ENDLIST";
    private static final String TAG_GAP = "#EXT-X-GAP";
    private static final String TAG_INDEPENDENT_SEGMENTS = "#EXT-X-INDEPENDENT-SEGMENTS";
    private static final String TAG_INIT_SEGMENT = "#EXT-X-MAP";
    private static final String TAG_KEY = "#EXT-X-KEY";
    private static final String TAG_MEDIA = "#EXT-X-MEDIA";
    private static final String TAG_MEDIA_DURATION = "#EXTINF";
    private static final String TAG_MEDIA_SEQUENCE = "#EXT-X-MEDIA-SEQUENCE";
    private static final String TAG_PLAYLIST_TYPE = "#EXT-X-PLAYLIST-TYPE";
    private static final String TAG_PREFIX = "#EXT";
    private static final String TAG_PROGRAM_DATE_TIME = "#EXT-X-PROGRAM-DATE-TIME";
    private static final String TAG_START = "#EXT-X-START";
    private static final String TAG_STREAM_INF = "#EXT-X-STREAM-INF";
    private static final String TAG_TARGET_DURATION = "#EXT-X-TARGETDURATION";
    private static final String TAG_VERSION = "#EXT-X-VERSION";
    private static final String TYPE_AUDIO = "AUDIO";
    private static final String TYPE_CLOSED_CAPTIONS = "CLOSED-CAPTIONS";
    private static final String TYPE_SUBTITLES = "SUBTITLES";
    private static final String TYPE_VIDEO = "VIDEO";

    public HlsPlaylist parse(Uri uri, InputStream inputStream) throws IOException {
        Closeable bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        inputStream = new ArrayDeque();
        try {
            if (checkPlaylistHeader(bufferedReader)) {
                String readLine;
                while (true) {
                    readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        readLine = readLine.trim();
                        if (!readLine.isEmpty()) {
                            if (!readLine.startsWith(TAG_STREAM_INF)) {
                                if (readLine.startsWith(TAG_TARGET_DURATION) || readLine.startsWith(TAG_MEDIA_SEQUENCE) || readLine.startsWith(TAG_MEDIA_DURATION) || readLine.startsWith(TAG_KEY) || readLine.startsWith(TAG_BYTERANGE) || readLine.equals(TAG_DISCONTINUITY) || readLine.equals(TAG_DISCONTINUITY_SEQUENCE)) {
                                    break;
                                } else if (readLine.equals(TAG_ENDLIST)) {
                                    break;
                                } else {
                                    inputStream.add(readLine);
                                }
                            } else {
                                inputStream.add(readLine);
                                uri = parseMasterPlaylist(new HlsPlaylistParser$LineIterator(inputStream, bufferedReader), uri.toString());
                                Util.closeQuietly(bufferedReader);
                                return uri;
                            }
                        }
                    } else {
                        Util.closeQuietly(bufferedReader);
                        throw new ParserException("Failed to parse the playlist, could not identify any tags.");
                    }
                }
                inputStream.add(readLine);
                uri = parseMediaPlaylist(new HlsPlaylistParser$LineIterator(inputStream, bufferedReader), uri.toString());
                return uri;
            }
            throw new UnrecognizedInputFormatException("Input does not start with the #EXTM3U header.", uri);
        } finally {
            Util.closeQuietly(bufferedReader);
        }
    }

    private static boolean checkPlaylistHeader(BufferedReader bufferedReader) throws IOException {
        int read = bufferedReader.read();
        if (read == ErrorCode.DECOUPLE_TPATCH_FAIL) {
            if (bufferedReader.read() == 187) {
                if (bufferedReader.read() == 191) {
                    read = bufferedReader.read();
                }
            }
            return false;
        }
        char skipIgnorableWhitespace = skipIgnorableWhitespace(bufferedReader, true, read);
        for (read = 0; read < 7; read++) {
            if (skipIgnorableWhitespace != PLAYLIST_HEADER.charAt(read)) {
                return false;
            }
            skipIgnorableWhitespace = bufferedReader.read();
        }
        return Util.isLinebreak(skipIgnorableWhitespace(bufferedReader, false, skipIgnorableWhitespace));
    }

    private static int skipIgnorableWhitespace(BufferedReader bufferedReader, boolean z, int i) throws IOException {
        while (i != -1 && Character.isWhitespace(i) && (z || !Util.isLinebreak(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    private static HlsMasterPlaylist parseMasterPlaylist(HlsPlaylistParser$LineIterator hlsPlaylistParser$LineIterator, String str) throws IOException {
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        List arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        List arrayList5 = new ArrayList();
        int i = 0;
        while (hlsPlaylistParser$LineIterator.hasNext()) {
            String next = hlsPlaylistParser$LineIterator.next();
            if (next.startsWith(TAG_PREFIX)) {
                arrayList5.add(next);
            }
            if (next.startsWith(TAG_MEDIA)) {
                arrayList4.add(next);
            } else if (next.startsWith(TAG_STREAM_INF)) {
                int i2;
                int i3;
                i |= next.contains(ATTR_CLOSED_CAPTIONS_NONE);
                int parseIntAttr = parseIntAttr(next, REGEX_BANDWIDTH);
                String parseOptionalStringAttr = parseOptionalStringAttr(next, REGEX_AVERAGE_BANDWIDTH);
                if (parseOptionalStringAttr != null) {
                    parseIntAttr = Integer.parseInt(parseOptionalStringAttr);
                }
                int i4 = parseIntAttr;
                String parseOptionalStringAttr2 = parseOptionalStringAttr(next, REGEX_CODECS);
                parseOptionalStringAttr = parseOptionalStringAttr(next, REGEX_RESOLUTION);
                if (parseOptionalStringAttr != null) {
                    int i5;
                    String[] split = parseOptionalStringAttr.split("x");
                    int parseInt = Integer.parseInt(split[0]);
                    int parseInt2 = Integer.parseInt(split[1]);
                    if (parseInt > 0) {
                        if (parseInt2 > 0) {
                            i5 = parseInt;
                            i2 = i5;
                            i3 = parseInt2;
                        }
                    }
                    i5 = -1;
                    parseInt2 = -1;
                    i2 = i5;
                    i3 = parseInt2;
                } else {
                    i2 = -1;
                    i3 = -1;
                }
                parseOptionalStringAttr = parseOptionalStringAttr(next, REGEX_FRAME_RATE);
                float parseFloat = parseOptionalStringAttr != null ? Float.parseFloat(parseOptionalStringAttr) : -1.0f;
                next = parseOptionalStringAttr(next, REGEX_AUDIO);
                if (!(next == null || parseOptionalStringAttr2 == null)) {
                    hashMap.put(next, Util.getCodecsOfType(parseOptionalStringAttr2, 1));
                }
                next = hlsPlaylistParser$LineIterator.next();
                if (hashSet.add(next)) {
                    arrayList.add(new HlsMasterPlaylist$HlsUrl(next, Format.createVideoContainerFormat(Integer.toString(arrayList.size()), MimeTypes.APPLICATION_M3U8, null, parseOptionalStringAttr2, i4, i2, i3, parseFloat, null, 0)));
                }
            }
        }
        int i6 = 0;
        Format format = null;
        List list = null;
        while (i6 < arrayList4.size()) {
            int i7;
            String str2;
            Format createAudioContainerFormat;
            String parseStringAttr;
            int i8;
            String str3;
            String str4 = (String) arrayList4.get(i6);
            int parseSelectionFlags = parseSelectionFlags(str4);
            String parseOptionalStringAttr3 = parseOptionalStringAttr(str4, REGEX_URI);
            String parseStringAttr2 = parseStringAttr(str4, REGEX_NAME);
            String parseOptionalStringAttr4 = parseOptionalStringAttr(str4, REGEX_LANGUAGE);
            String parseOptionalStringAttr5 = parseOptionalStringAttr(str4, REGEX_GROUP_ID);
            String parseStringAttr3 = parseStringAttr(str4, REGEX_TYPE);
            int hashCode = parseStringAttr3.hashCode();
            ArrayList arrayList6 = arrayList4;
            String str5 = parseOptionalStringAttr3;
            if (hashCode != -959297733) {
                if (hashCode != -333210994) {
                    if (hashCode == 62628790) {
                        if (parseStringAttr3.equals(TYPE_AUDIO)) {
                            i7 = 0;
                            if (i7 == 0) {
                                parseStringAttr3 = str5;
                                str2 = (String) hashMap.get(parseOptionalStringAttr5);
                                createAudioContainerFormat = Format.createAudioContainerFormat(parseStringAttr2, MimeTypes.APPLICATION_M3U8, str2 == null ? MimeTypes.getMediaMimeType(str2) : null, str2, -1, -1, -1, null, parseSelectionFlags, parseOptionalStringAttr4);
                                if (parseStringAttr3 != null) {
                                    format = createAudioContainerFormat;
                                } else {
                                    arrayList2.add(new HlsMasterPlaylist$HlsUrl(parseStringAttr3, createAudioContainerFormat));
                                }
                            } else if (i7 == 1) {
                                arrayList3.add(new HlsMasterPlaylist$HlsUrl(str5, Format.createTextContainerFormat(parseStringAttr2, MimeTypes.APPLICATION_M3U8, MimeTypes.TEXT_VTT, null, -1, parseSelectionFlags, parseOptionalStringAttr4)));
                            } else if (i7 == 2) {
                                parseStringAttr = parseStringAttr(str4, REGEX_INSTREAM_ID);
                                if (parseStringAttr.startsWith("CC")) {
                                    i7 = Integer.parseInt(parseStringAttr.substring(7));
                                    parseOptionalStringAttr5 = MimeTypes.APPLICATION_CEA708;
                                } else {
                                    i7 = Integer.parseInt(parseStringAttr.substring(2));
                                    parseOptionalStringAttr5 = MimeTypes.APPLICATION_CEA608;
                                }
                                i8 = i7;
                                str3 = parseOptionalStringAttr5;
                                if (list == null) {
                                    list = new ArrayList();
                                }
                                list.add(Format.createTextContainerFormat(parseStringAttr2, null, str3, null, -1, parseSelectionFlags, parseOptionalStringAttr4, i8));
                            }
                            i6++;
                            arrayList4 = arrayList6;
                        }
                    }
                } else if (parseStringAttr3.equals(TYPE_CLOSED_CAPTIONS)) {
                    i7 = 2;
                    if (i7 == 0) {
                        parseStringAttr3 = str5;
                        str2 = (String) hashMap.get(parseOptionalStringAttr5);
                        if (str2 == null) {
                        }
                        createAudioContainerFormat = Format.createAudioContainerFormat(parseStringAttr2, MimeTypes.APPLICATION_M3U8, str2 == null ? MimeTypes.getMediaMimeType(str2) : null, str2, -1, -1, -1, null, parseSelectionFlags, parseOptionalStringAttr4);
                        if (parseStringAttr3 != null) {
                            arrayList2.add(new HlsMasterPlaylist$HlsUrl(parseStringAttr3, createAudioContainerFormat));
                        } else {
                            format = createAudioContainerFormat;
                        }
                    } else if (i7 == 1) {
                        arrayList3.add(new HlsMasterPlaylist$HlsUrl(str5, Format.createTextContainerFormat(parseStringAttr2, MimeTypes.APPLICATION_M3U8, MimeTypes.TEXT_VTT, null, -1, parseSelectionFlags, parseOptionalStringAttr4)));
                    } else if (i7 == 2) {
                        parseStringAttr = parseStringAttr(str4, REGEX_INSTREAM_ID);
                        if (parseStringAttr.startsWith("CC")) {
                            i7 = Integer.parseInt(parseStringAttr.substring(7));
                            parseOptionalStringAttr5 = MimeTypes.APPLICATION_CEA708;
                        } else {
                            i7 = Integer.parseInt(parseStringAttr.substring(2));
                            parseOptionalStringAttr5 = MimeTypes.APPLICATION_CEA608;
                        }
                        i8 = i7;
                        str3 = parseOptionalStringAttr5;
                        if (list == null) {
                            list = new ArrayList();
                        }
                        list.add(Format.createTextContainerFormat(parseStringAttr2, null, str3, null, -1, parseSelectionFlags, parseOptionalStringAttr4, i8));
                    }
                    i6++;
                    arrayList4 = arrayList6;
                }
            } else if (parseStringAttr3.equals(TYPE_SUBTITLES)) {
                i7 = 1;
                if (i7 == 0) {
                    parseStringAttr3 = str5;
                    str2 = (String) hashMap.get(parseOptionalStringAttr5);
                    if (str2 == null) {
                    }
                    createAudioContainerFormat = Format.createAudioContainerFormat(parseStringAttr2, MimeTypes.APPLICATION_M3U8, str2 == null ? MimeTypes.getMediaMimeType(str2) : null, str2, -1, -1, -1, null, parseSelectionFlags, parseOptionalStringAttr4);
                    if (parseStringAttr3 != null) {
                        format = createAudioContainerFormat;
                    } else {
                        arrayList2.add(new HlsMasterPlaylist$HlsUrl(parseStringAttr3, createAudioContainerFormat));
                    }
                } else if (i7 == 1) {
                    arrayList3.add(new HlsMasterPlaylist$HlsUrl(str5, Format.createTextContainerFormat(parseStringAttr2, MimeTypes.APPLICATION_M3U8, MimeTypes.TEXT_VTT, null, -1, parseSelectionFlags, parseOptionalStringAttr4)));
                } else if (i7 == 2) {
                    parseStringAttr = parseStringAttr(str4, REGEX_INSTREAM_ID);
                    if (parseStringAttr.startsWith("CC")) {
                        i7 = Integer.parseInt(parseStringAttr.substring(2));
                        parseOptionalStringAttr5 = MimeTypes.APPLICATION_CEA608;
                    } else {
                        i7 = Integer.parseInt(parseStringAttr.substring(7));
                        parseOptionalStringAttr5 = MimeTypes.APPLICATION_CEA708;
                    }
                    i8 = i7;
                    str3 = parseOptionalStringAttr5;
                    if (list == null) {
                        list = new ArrayList();
                    }
                    list.add(Format.createTextContainerFormat(parseStringAttr2, null, str3, null, -1, parseSelectionFlags, parseOptionalStringAttr4, i8));
                }
                i6++;
                arrayList4 = arrayList6;
            }
            i7 = -1;
            if (i7 == 0) {
                parseStringAttr3 = str5;
                str2 = (String) hashMap.get(parseOptionalStringAttr5);
                if (str2 == null) {
                }
                createAudioContainerFormat = Format.createAudioContainerFormat(parseStringAttr2, MimeTypes.APPLICATION_M3U8, str2 == null ? MimeTypes.getMediaMimeType(str2) : null, str2, -1, -1, -1, null, parseSelectionFlags, parseOptionalStringAttr4);
                if (parseStringAttr3 != null) {
                    arrayList2.add(new HlsMasterPlaylist$HlsUrl(parseStringAttr3, createAudioContainerFormat));
                } else {
                    format = createAudioContainerFormat;
                }
            } else if (i7 == 1) {
                arrayList3.add(new HlsMasterPlaylist$HlsUrl(str5, Format.createTextContainerFormat(parseStringAttr2, MimeTypes.APPLICATION_M3U8, MimeTypes.TEXT_VTT, null, -1, parseSelectionFlags, parseOptionalStringAttr4)));
            } else if (i7 == 2) {
                parseStringAttr = parseStringAttr(str4, REGEX_INSTREAM_ID);
                if (parseStringAttr.startsWith("CC")) {
                    i7 = Integer.parseInt(parseStringAttr.substring(7));
                    parseOptionalStringAttr5 = MimeTypes.APPLICATION_CEA708;
                } else {
                    i7 = Integer.parseInt(parseStringAttr.substring(2));
                    parseOptionalStringAttr5 = MimeTypes.APPLICATION_CEA608;
                }
                i8 = i7;
                str3 = parseOptionalStringAttr5;
                if (list == null) {
                    list = new ArrayList();
                }
                list.add(Format.createTextContainerFormat(parseStringAttr2, null, str3, null, -1, parseSelectionFlags, parseOptionalStringAttr4, i8));
            }
            i6++;
            arrayList4 = arrayList6;
        }
        return new HlsMasterPlaylist(str, arrayList5, arrayList, arrayList2, arrayList3, format, i != 0 ? Collections.emptyList() : list);
    }

    private static int parseSelectionFlags(String str) {
        int i = 0;
        int parseBooleanAttribute = parseBooleanAttribute(str, REGEX_DEFAULT, false) | (parseBooleanAttribute(str, REGEX_FORCED, false) ? 2 : 0);
        if (parseBooleanAttribute(str, REGEX_AUTOSELECT, false) != null) {
            i = 4;
        }
        return parseBooleanAttribute | i;
    }

    private static HlsMediaPlaylist parseMediaPlaylist(HlsPlaylistParser$LineIterator hlsPlaylistParser$LineIterator, String str) throws IOException {
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        long j = C.TIME_UNSET;
        long j2 = j;
        int i = 0;
        int i2 = 0;
        long j3 = 0;
        boolean z = false;
        int i3 = 0;
        long j4 = 0;
        int i4 = 1;
        boolean z2 = false;
        boolean z3 = false;
        DrmInitData drmInitData = null;
        long j5 = 0;
        long j6 = 0;
        boolean z4 = false;
        long j7 = -1;
        long j8 = 0;
        String str2 = null;
        String str3 = null;
        long j9 = 0;
        HlsMediaPlaylist$Segment hlsMediaPlaylist$Segment = null;
        while (hlsPlaylistParser$LineIterator.hasNext()) {
            String next = hlsPlaylistParser$LineIterator.next();
            if (next.startsWith(TAG_PREFIX)) {
                arrayList2.add(next);
            }
            if (next.startsWith(TAG_PLAYLIST_TYPE)) {
                next = parseStringAttr(next, REGEX_PLAYLIST_TYPE);
                if ("VOD".equals(next)) {
                    i2 = 1;
                } else if ("EVENT".equals(next)) {
                    i2 = 2;
                }
            } else if (next.startsWith(TAG_START)) {
                j = (long) (parseDoubleAttr(next, REGEX_TIME_OFFSET) * 1000000.0d);
            } else {
                String str4 = "@";
                String[] split;
                if (next.startsWith(TAG_INIT_SEGMENT)) {
                    String parseStringAttr = parseStringAttr(next, REGEX_URI);
                    next = parseOptionalStringAttr(next, REGEX_ATTR_BYTERANGE);
                    if (next != null) {
                        split = next.split(str4);
                        j7 = Long.parseLong(split[0]);
                        if (split.length > 1) {
                            j5 = Long.parseLong(split[1]);
                        }
                    }
                    hlsMediaPlaylist$Segment = new HlsMediaPlaylist$Segment(parseStringAttr, j5, j7);
                    j5 = 0;
                    j7 = -1;
                } else if (next.startsWith(TAG_TARGET_DURATION)) {
                    j2 = 1000000 * ((long) parseIntAttr(next, REGEX_TARGET_DURATION));
                } else if (next.startsWith(TAG_MEDIA_SEQUENCE)) {
                    j6 = parseLongAttr(next, REGEX_MEDIA_SEQUENCE);
                    j4 = j6;
                } else if (next.startsWith(TAG_VERSION)) {
                    i4 = parseIntAttr(next, REGEX_VERSION);
                } else if (next.startsWith(TAG_MEDIA_DURATION)) {
                    j9 = (long) (parseDoubleAttr(next, REGEX_MEDIA_DURATION) * 1000000.0d);
                } else if (next.startsWith(TAG_KEY)) {
                    String parseOptionalStringAttr = parseOptionalStringAttr(next, REGEX_METHOD);
                    str4 = parseOptionalStringAttr(next, REGEX_KEYFORMAT);
                    if ("NONE".equals(parseOptionalStringAttr)) {
                        str2 = null;
                        str3 = null;
                    } else {
                        String parseOptionalStringAttr2 = parseOptionalStringAttr(next, REGEX_IV);
                        if (!"identity".equals(str4)) {
                            if (str4 != null) {
                                if (!(parseOptionalStringAttr == null || parseWidevineSchemeData(next, str4) == null)) {
                                    if (!METHOD_SAMPLE_AES_CENC.equals(parseOptionalStringAttr)) {
                                        if (!METHOD_SAMPLE_AES_CTR.equals(parseOptionalStringAttr)) {
                                            parseOptionalStringAttr = C.CENC_TYPE_cbcs;
                                            drmInitData = new DrmInitData(parseOptionalStringAttr, new SchemeData[]{r2});
                                        }
                                    }
                                    parseOptionalStringAttr = C.CENC_TYPE_cenc;
                                    drmInitData = new DrmInitData(parseOptionalStringAttr, new SchemeData[]{r2});
                                }
                                str3 = parseOptionalStringAttr2;
                                str2 = null;
                            }
                        }
                        if (METHOD_AES_128.equals(parseOptionalStringAttr)) {
                            str2 = parseStringAttr(next, REGEX_URI);
                            str3 = parseOptionalStringAttr2;
                        }
                        str3 = parseOptionalStringAttr2;
                        str2 = null;
                    }
                } else if (next.startsWith(TAG_BYTERANGE)) {
                    split = parseStringAttr(next, REGEX_BYTERANGE).split(str4);
                    j7 = Long.parseLong(split[0]);
                    if (split.length > 1) {
                        j5 = Long.parseLong(split[1]);
                    }
                } else if (next.startsWith(TAG_DISCONTINUITY_SEQUENCE)) {
                    i3 = Integer.parseInt(next.substring(next.indexOf(58) + 1));
                    z = true;
                } else if (next.equals(TAG_DISCONTINUITY)) {
                    i++;
                } else if (next.startsWith(TAG_PROGRAM_DATE_TIME)) {
                    if (j3 == 0) {
                        j3 = C.msToUs(Util.parseXsDateTime(next.substring(next.indexOf(58) + 1))) - j8;
                    }
                } else if (next.equals(TAG_GAP)) {
                    z4 = true;
                } else if (next.equals(TAG_INDEPENDENT_SEGMENTS)) {
                    z2 = true;
                } else if (next.equals(TAG_ENDLIST)) {
                    z3 = true;
                } else if (!next.startsWith("#")) {
                    String toHexString = str2 == null ? null : str3 != null ? str3 : Long.toHexString(j6);
                    long j10 = j6 + 1;
                    if (j7 == -1) {
                        j5 = 0;
                    }
                    arrayList.add(new HlsMediaPlaylist$Segment(next, hlsMediaPlaylist$Segment, j9, i, j8, str2, toHexString, j5, j7, z4));
                    j8 += j9;
                    if (j7 != -1) {
                        j5 += j7;
                    }
                    j6 = j10;
                    j7 = -1;
                    z4 = false;
                    j9 = 0;
                }
            }
        }
        return new HlsMediaPlaylist(i2, str, arrayList2, j, j3, z, i3, j4, i4, j2, z2, z3, j3 != 0, drmInitData, arrayList);
    }

    private static SchemeData parseWidevineSchemeData(String str, String str2) throws ParserException {
        if (KEYFORMAT_WIDEVINE_PSSH_BINARY.equals(str2)) {
            str = parseStringAttr(str, REGEX_URI);
            return new SchemeData(C.WIDEVINE_UUID, "video/mp4", Base64.decode(str.substring(str.indexOf(44)), 0));
        } else if (KEYFORMAT_WIDEVINE_PSSH_JSON.equals(str2) == null) {
            return null;
        } else {
            try {
                return new SchemeData(C.WIDEVINE_UUID, "hls", str.getBytes("UTF-8"));
            } catch (String str3) {
                throw new ParserException(str3);
            }
        }
    }

    private static int parseIntAttr(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(parseStringAttr(str, pattern));
    }

    private static long parseLongAttr(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(parseStringAttr(str, pattern));
    }

    private static double parseDoubleAttr(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(parseStringAttr(str, pattern));
    }

    private static String parseOptionalStringAttr(String str, Pattern pattern) {
        str = pattern.matcher(str);
        return str.find() != null ? str.group(1) : null;
    }

    private static String parseStringAttr(String str, Pattern pattern) throws ParserException {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find() && matcher.groupCount() == 1) {
            return matcher.group(1);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Couldn't match ");
        stringBuilder.append(pattern.pattern());
        stringBuilder.append(" in ");
        stringBuilder.append(str);
        throw new ParserException(stringBuilder.toString());
    }

    private static boolean parseBooleanAttribute(String str, Pattern pattern, boolean z) {
        str = pattern.matcher(str);
        return str.find() != null ? str.group(1).equals(BOOLEAN_TRUE) : z;
    }

    private static Pattern compileBooleanAttrPattern(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("=(");
        stringBuilder.append(BOOLEAN_FALSE);
        stringBuilder.append("|");
        stringBuilder.append(BOOLEAN_TRUE);
        stringBuilder.append(")");
        return Pattern.compile(stringBuilder.toString());
    }
}
