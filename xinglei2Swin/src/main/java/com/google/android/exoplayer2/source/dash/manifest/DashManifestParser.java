package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.util.Xml;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmInitData.SchemeData;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.source.dash.manifest.SegmentBase.SegmentTimelineElement;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.XmlPullParserUtil;
import com.mp4parser.iso14496.part30.WebVTTSampleEntry;
import com.mp4parser.iso14496.part30.XMLSubtitleSampleEntry;
import com.mp4parser.iso23001.part7.ProtectionSystemSpecificHeaderBox;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.cli.HelpFormatter;
import org.aspectj.lang.JoinPoint;
import org.bouncycastle.cms.CMSAttributeTableGenerator;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

public class DashManifestParser extends DefaultHandler implements ParsingLoadable$Parser<DashManifest> {
    private static final Pattern CEA_608_ACCESSIBILITY_PATTERN = Pattern.compile("CC([1-4])=.*");
    private static final Pattern CEA_708_ACCESSIBILITY_PATTERN = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    private static final Pattern FRAME_RATE_PATTERN = Pattern.compile("(\\d+)(?:/(\\d+))?");
    private static final String TAG = "MpdParser";
    private final String contentId;
    private final XmlPullParserFactory xmlParserFactory;

    protected void parseAdaptationSetChild(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
    }

    public DashManifestParser() {
        this(null);
    }

    public DashManifestParser(String str) {
        this.contentId = str;
        try {
            this.xmlParserFactory = XmlPullParserFactory.newInstance();
        } catch (String str2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", str2);
        }
    }

    public DashManifest parse(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser newPullParser = this.xmlParserFactory.newPullParser();
            newPullParser.setInput(inputStream, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName()) != null) {
                return parseMediaPresentationDescription(newPullParser, uri.toString());
            }
            throw new ParserException("inputStream does not contain a valid media presentation description");
        } catch (Uri uri2) {
            throw new ParserException(uri2);
        }
    }

    protected DashManifest parseMediaPresentationDescription(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParser2 = xmlPullParser;
        long parseDateTime = parseDateTime(xmlPullParser2, "availabilityStartTime", C.TIME_UNSET);
        long parseDuration = parseDuration(xmlPullParser2, "mediaPresentationDuration", C.TIME_UNSET);
        long parseDuration2 = parseDuration(xmlPullParser2, "minBufferTime", C.TIME_UNSET);
        String attributeValue = xmlPullParser2.getAttributeValue(null, "type");
        String str2 = null;
        boolean z = attributeValue != null && "dynamic".equals(attributeValue);
        long parseDuration3 = z ? parseDuration(xmlPullParser2, "minimumUpdatePeriod", C.TIME_UNSET) : C.TIME_UNSET;
        long parseDuration4 = z ? parseDuration(xmlPullParser2, "timeShiftBufferDepth", C.TIME_UNSET) : C.TIME_UNSET;
        long parseDuration5 = z ? parseDuration(xmlPullParser2, "suggestedPresentationDelay", C.TIME_UNSET) : C.TIME_UNSET;
        long parseDateTime2 = parseDateTime(xmlPullParser2, "publishTime", C.TIME_UNSET);
        List arrayList = new ArrayList();
        String str3 = null;
        String str4 = str3;
        long j = z ? C.TIME_UNSET : 0;
        Object obj = null;
        String str5 = str;
        while (true) {
            long j2;
            xmlPullParser.next();
            if (!XmlPullParserUtil.isStartTag(xmlPullParser2, "BaseURL")) {
                if (!XmlPullParserUtil.isStartTag(xmlPullParser2, "UTCTiming")) {
                    if (!XmlPullParserUtil.isStartTag(xmlPullParser2, "Location")) {
                        if (XmlPullParserUtil.isStartTag(xmlPullParser2, "Period") && r22 == null) {
                            str = str2;
                            Pair parsePeriod = parsePeriod(xmlPullParser2, str5, j);
                            long j3 = j;
                            Period period = (Period) parsePeriod.first;
                            j2 = parseDuration3;
                            if (period.startMs != C.TIME_UNSET) {
                                long j4;
                                parseDuration3 = ((Long) parsePeriod.second).longValue();
                                if (parseDuration3 == C.TIME_UNSET) {
                                    j4 = C.TIME_UNSET;
                                } else {
                                    j4 = period.startMs + parseDuration3;
                                }
                                arrayList.add(period);
                                j = j4;
                                str2 = str;
                            } else if (z) {
                                str2 = str;
                                j = j3;
                                obj = 1;
                            } else {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Unable to determine start of period ");
                                stringBuilder.append(arrayList.size());
                                throw new ParserException(stringBuilder.toString());
                            }
                            if (!XmlPullParserUtil.isEndTag(xmlPullParser2, "MPD")) {
                                break;
                            }
                            parseDuration3 = j2;
                        }
                    } else {
                        Object parse = Uri.parse(xmlPullParser.nextText());
                    }
                } else {
                    str3 = parseUtcTiming(xmlPullParser);
                }
                j2 = parseDuration3;
                if (!XmlPullParserUtil.isEndTag(xmlPullParser2, "MPD")) {
                    break;
                }
                parseDuration3 = j2;
            } else if (str2 == null) {
                str5 = parseBaseUrl(xmlPullParser2, str5);
                j2 = parseDuration3;
                str2 = true;
                if (!XmlPullParserUtil.isEndTag(xmlPullParser2, "MPD")) {
                    break;
                }
                parseDuration3 = j2;
            }
            j2 = parseDuration3;
            str2 = str2;
            j = j;
            if (!XmlPullParserUtil.isEndTag(xmlPullParser2, "MPD")) {
                break;
            }
            parseDuration3 = j2;
        }
        if (parseDuration == C.TIME_UNSET) {
            if (j != C.TIME_UNSET) {
                if (!arrayList.isEmpty()) {
                    return buildMediaPresentationDescription(parseDateTime, j, parseDuration2, z, j2, parseDuration4, parseDuration5, parseDateTime2, str3, str4, arrayList);
                }
                throw new ParserException("No periods found.");
            } else if (!z) {
                throw new ParserException("Unable to determine duration of static manifest.");
            }
        }
        j = parseDuration;
        if (!arrayList.isEmpty()) {
            return buildMediaPresentationDescription(parseDateTime, j, parseDuration2, z, j2, parseDuration4, parseDuration5, parseDateTime2, str3, str4, arrayList);
        }
        throw new ParserException("No periods found.");
    }

    protected DashManifest buildMediaPresentationDescription(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, UtcTimingElement utcTimingElement, Uri uri, List<Period> list) {
        return new DashManifest(j, j2, j3, z, j4, j5, j6, j7, utcTimingElement, uri, list);
    }

    protected UtcTimingElement parseUtcTiming(XmlPullParser xmlPullParser) {
        return buildUtcTimingElement(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    protected UtcTimingElement buildUtcTimingElement(String str, String str2) {
        return new UtcTimingElement(str, str2);
    }

    protected Pair<Period, Long> parsePeriod(XmlPullParser xmlPullParser, String str, long j) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        long parseDuration = parseDuration(xmlPullParser, TtmlNode.START, j);
        j = parseDuration(xmlPullParser, "duration", C.TIME_UNSET);
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        Object obj = null;
        SegmentBase segmentBase = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, "BaseURL")) {
                if (obj == null) {
                    str = parseBaseUrl(xmlPullParser, str);
                    obj = 1;
                }
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "AdaptationSet")) {
                arrayList.add(parseAdaptationSet(xmlPullParser, str, segmentBase));
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "EventStream")) {
                arrayList2.add(parseEventStream(xmlPullParser));
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "SegmentBase")) {
                segmentBase = parseSegmentBase(xmlPullParser, null);
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "SegmentList")) {
                segmentBase = parseSegmentList(xmlPullParser, null);
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "SegmentTemplate")) {
                segmentBase = parseSegmentTemplate(xmlPullParser, null);
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, "Period"));
        return Pair.create(buildPeriod(attributeValue, parseDuration, arrayList, arrayList2), Long.valueOf(j));
    }

    protected Period buildPeriod(String str, long j, List<AdaptationSet> list, List<EventStream> list2) {
        return new Period(str, j, list, list2);
    }

    protected AdaptationSet parseAdaptationSet(XmlPullParser xmlPullParser, String str, SegmentBase segmentBase) throws XmlPullParserException, IOException {
        List list;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        DashManifestParser dashManifestParser = this;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int parseInt = parseInt(xmlPullParser2, "id", -1);
        int parseContentType = parseContentType(xmlPullParser);
        String str2 = null;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "mimeType");
        String attributeValue2 = xmlPullParser2.getAttributeValue(null, "codecs");
        int parseInt2 = parseInt(xmlPullParser2, "width", -1);
        int parseInt3 = parseInt(xmlPullParser2, "height", -1);
        float parseFrameRate = parseFrameRate(xmlPullParser2, -1.0f);
        int parseInt4 = parseInt(xmlPullParser2, "audioSamplingRate", -1);
        String str3 = "lang";
        String attributeValue3 = xmlPullParser2.getAttributeValue(null, str3);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        String str4 = str;
        SegmentBase segmentBase2 = segmentBase;
        int i2 = parseContentType;
        String str5 = attributeValue3;
        String str6 = null;
        Object obj = null;
        int i3 = 0;
        int i4 = -1;
        while (true) {
            String parseBaseUrl;
            ArrayList arrayList8;
            String str7;
            String str8;
            XmlPullParser xmlPullParser3;
            List list2;
            xmlPullParser.next();
            int i5;
            String str9;
            if (XmlPullParserUtil.isStartTag(xmlPullParser2, "BaseURL")) {
                if (obj == null) {
                    parseBaseUrl = parseBaseUrl(xmlPullParser2, str4);
                    list = arrayList7;
                    arrayList = arrayList6;
                    arrayList2 = arrayList5;
                    arrayList7 = arrayList4;
                    arrayList8 = arrayList3;
                    str7 = str3;
                    str8 = str2;
                    xmlPullParser3 = xmlPullParser2;
                    obj = 1;
                }
                i5 = i2;
                str9 = str5;
                parseBaseUrl = str4;
                list = arrayList7;
                arrayList = arrayList6;
                arrayList2 = arrayList5;
                arrayList7 = arrayList4;
                arrayList8 = arrayList3;
                str7 = str3;
                str8 = str2;
                xmlPullParser3 = xmlPullParser2;
                i = i5;
                str5 = str9;
                if (!XmlPullParserUtil.isEndTag(xmlPullParser3, "AdaptationSet")) {
                    break;
                }
                xmlPullParser2 = xmlPullParser3;
                arrayList4 = arrayList7;
                i2 = i;
                arrayList6 = arrayList;
                arrayList5 = arrayList2;
                arrayList3 = arrayList8;
                str3 = str7;
                str2 = str8;
                list2 = list;
                str4 = parseBaseUrl;
            } else {
                if (!XmlPullParserUtil.isStartTag(xmlPullParser2, "ContentProtection")) {
                    if (XmlPullParserUtil.isStartTag(xmlPullParser2, "ContentComponent")) {
                        str5 = checkLanguageConsistency(str5, xmlPullParser2.getAttributeValue(str2, str3));
                        parseBaseUrl = str4;
                        list = arrayList7;
                        arrayList = arrayList6;
                        arrayList2 = arrayList5;
                        arrayList7 = arrayList4;
                        arrayList8 = arrayList3;
                        str7 = str3;
                        str8 = str2;
                        xmlPullParser3 = xmlPullParser2;
                        i = checkContentTypeConsistency(i2, parseContentType(xmlPullParser));
                    } else if (XmlPullParserUtil.isStartTag(xmlPullParser2, "Role")) {
                        i3 |= parseRole(xmlPullParser);
                    } else if (XmlPullParserUtil.isStartTag(xmlPullParser2, "AudioChannelConfiguration")) {
                        i4 = parseAudioChannelConfiguration(xmlPullParser);
                    } else {
                        String str10 = "Accessibility";
                        if (XmlPullParserUtil.isStartTag(xmlPullParser2, str10)) {
                            arrayList5.add(parseDescriptor(xmlPullParser2, str10));
                        } else {
                            str10 = "SupplementalProperty";
                            if (XmlPullParserUtil.isStartTag(xmlPullParser2, str10)) {
                                arrayList6.add(parseDescriptor(xmlPullParser2, str10));
                            } else if (XmlPullParserUtil.isStartTag(xmlPullParser2, "Representation")) {
                                int i6 = i2;
                                str9 = str5;
                                parseBaseUrl = str4;
                                ArrayList arrayList9 = arrayList7;
                                arrayList = arrayList6;
                                arrayList2 = arrayList5;
                                r34 = arrayList4;
                                arrayList8 = arrayList3;
                                str7 = str3;
                                str8 = str2;
                                DashManifestParser$RepresentationInfo parseRepresentation = parseRepresentation(xmlPullParser, str4, attributeValue, attributeValue2, parseInt2, parseInt3, parseFrameRate, i4, parseInt4, str9, i3, arrayList2, segmentBase2);
                                parseContentType = checkContentTypeConsistency(i6, getContentType(parseRepresentation.format));
                                list = arrayList9;
                                list.add(parseRepresentation);
                                i = parseContentType;
                                str5 = str9;
                                arrayList7 = r34;
                                xmlPullParser3 = xmlPullParser;
                            } else {
                                SegmentBase parseSegmentBase;
                                str9 = str5;
                                parseBaseUrl = str4;
                                list = arrayList7;
                                arrayList = arrayList6;
                                arrayList2 = arrayList5;
                                r34 = arrayList4;
                                arrayList8 = arrayList3;
                                str7 = str3;
                                str8 = str2;
                                xmlPullParser3 = xmlPullParser;
                                i5 = i2;
                                if (XmlPullParserUtil.isStartTag(xmlPullParser3, "SegmentBase")) {
                                    parseSegmentBase = parseSegmentBase(xmlPullParser3, (SegmentBase$SingleSegmentBase) segmentBase2);
                                } else if (XmlPullParserUtil.isStartTag(xmlPullParser3, "SegmentList")) {
                                    parseSegmentBase = parseSegmentList(xmlPullParser3, (SegmentBase$SegmentList) segmentBase2);
                                } else if (XmlPullParserUtil.isStartTag(xmlPullParser3, "SegmentTemplate")) {
                                    parseSegmentBase = parseSegmentTemplate(xmlPullParser3, (SegmentBase$SegmentTemplate) segmentBase2);
                                } else {
                                    str10 = "InbandEventStream";
                                    if (XmlPullParserUtil.isStartTag(xmlPullParser3, str10)) {
                                        arrayList7 = r34;
                                        arrayList7.add(parseDescriptor(xmlPullParser3, str10));
                                    } else {
                                        arrayList7 = r34;
                                        if (XmlPullParserUtil.isStartTag(xmlPullParser)) {
                                            parseAdaptationSetChild(xmlPullParser);
                                        }
                                    }
                                    i = i5;
                                    str5 = str9;
                                }
                                segmentBase2 = parseSegmentBase;
                                i = i5;
                                str5 = str9;
                                arrayList7 = r34;
                            }
                        }
                        i5 = i2;
                        str9 = str5;
                        parseBaseUrl = str4;
                        list = arrayList7;
                        arrayList = arrayList6;
                        arrayList2 = arrayList5;
                        arrayList7 = arrayList4;
                        arrayList8 = arrayList3;
                        str7 = str3;
                        str8 = str2;
                        xmlPullParser3 = xmlPullParser2;
                        i = i5;
                        str5 = str9;
                    }
                    if (!XmlPullParserUtil.isEndTag(xmlPullParser3, "AdaptationSet")) {
                        break;
                    }
                    xmlPullParser2 = xmlPullParser3;
                    arrayList4 = arrayList7;
                    i2 = i;
                    arrayList6 = arrayList;
                    arrayList5 = arrayList2;
                    arrayList3 = arrayList8;
                    str3 = str7;
                    str2 = str8;
                    list2 = list;
                    str4 = parseBaseUrl;
                } else {
                    Pair parseContentProtection = parseContentProtection(xmlPullParser);
                    Object obj2 = parseContentProtection.first;
                    if (obj2 != null) {
                        str6 = (String) obj2;
                    }
                    Object obj3 = parseContentProtection.second;
                    if (obj3 != null) {
                        arrayList3.add(obj3);
                    }
                }
                parseBaseUrl = str4;
                Object obj4 = arrayList7;
                arrayList = arrayList6;
                arrayList2 = arrayList5;
                arrayList7 = arrayList4;
                arrayList8 = arrayList3;
                str7 = str3;
                str8 = str2;
                xmlPullParser3 = xmlPullParser2;
            }
            i = i2;
            if (!XmlPullParserUtil.isEndTag(xmlPullParser3, "AdaptationSet")) {
                break;
            }
            xmlPullParser2 = xmlPullParser3;
            arrayList4 = arrayList7;
            i2 = i;
            arrayList6 = arrayList;
            arrayList5 = arrayList2;
            arrayList3 = arrayList8;
            str3 = str7;
            str2 = str8;
            list2 = list;
            str4 = parseBaseUrl;
        }
        List arrayList10 = new ArrayList(list.size());
        for (int i7 = 0; i7 < list.size(); i7++) {
            arrayList10.add(buildRepresentation((DashManifestParser$RepresentationInfo) list.get(i7), dashManifestParser.contentId, str6, arrayList8, arrayList7));
        }
        return buildAdaptationSet(parseInt, i, arrayList10, arrayList2, arrayList);
    }

    protected AdaptationSet buildAdaptationSet(int i, int i2, List<Representation> list, List<Descriptor> list2, List<Descriptor> list3) {
        return new AdaptationSet(i, i2, list, list2, list3);
    }

    protected int parseContentType(XmlPullParser xmlPullParser) {
        xmlPullParser = xmlPullParser.getAttributeValue(null, CMSAttributeTableGenerator.CONTENT_TYPE);
        if (TextUtils.isEmpty(xmlPullParser)) {
            return -1;
        }
        if ("audio".equals(xmlPullParser)) {
            return 1;
        }
        if ("video".equals(xmlPullParser)) {
            return 2;
        }
        if ("text".equals(xmlPullParser) != null) {
            return 3;
        }
        return -1;
    }

    protected int getContentType(Format format) {
        format = format.sampleMimeType;
        if (TextUtils.isEmpty(format)) {
            return -1;
        }
        if (MimeTypes.isVideo(format)) {
            return 2;
        }
        if (MimeTypes.isAudio(format)) {
            return 1;
        }
        if (mimeTypeIsRawText(format) != null) {
            return 3;
        }
        return -1;
    }

    protected Pair<String, SchemeData> parseContentProtection(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        UUID uuid;
        byte[] bArr;
        Object obj;
        String str;
        boolean z;
        String attributeValue;
        byte[] bArr2;
        UUID uuid2;
        String str2;
        boolean z2;
        SchemeData schemeData;
        Object obj2;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        String attributeValue2 = xmlPullParser2.getAttributeValue(null, "schemeIdUri");
        if (attributeValue2 != null) {
            attributeValue2 = Util.toLowerInvariant(attributeValue2);
            int i = -1;
            int hashCode = attributeValue2.hashCode();
            if (hashCode != 489446379) {
                if (hashCode != 755418770) {
                    if (hashCode == 1812765994) {
                        if (attributeValue2.equals("urn:mpeg:dash:mp4protection:2011")) {
                            i = 0;
                        }
                    }
                } else if (attributeValue2.equals("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed")) {
                    i = 2;
                }
            } else if (attributeValue2.equals("urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95")) {
                i = 1;
            }
            if (i != 0) {
                if (i == 1) {
                    uuid = C.PLAYREADY_UUID;
                } else if (i == 2) {
                    uuid = C.WIDEVINE_UUID;
                }
                bArr = null;
                obj = bArr;
                str = obj;
                z = false;
                while (true) {
                    xmlPullParser.next();
                    if (!XmlPullParserUtil.isStartTag(xmlPullParser2, "ms:laurl")) {
                        str = xmlPullParser2.getAttributeValue(null, "licenseUrl");
                    } else if (!XmlPullParserUtil.isStartTag(xmlPullParser2, "widevine:license")) {
                        attributeValue = xmlPullParser2.getAttributeValue(null, "robustness_level");
                        z = attributeValue == null && attributeValue.startsWith("HW");
                    } else if (bArr == null) {
                        if (!XmlPullParserUtil.isStartTagIgnorePrefix(xmlPullParser2, ProtectionSystemSpecificHeaderBox.TYPE) && xmlPullParser.next() == 4) {
                            byte[] decode = Base64.decode(xmlPullParser.getText(), 0);
                            UUID parseUuid = PsshAtomUtil.parseUuid(decode);
                            if (parseUuid == null) {
                                Log.w(TAG, "Skipping malformed cenc:pssh data");
                                bArr2 = null;
                            } else {
                                bArr2 = decode;
                            }
                            uuid2 = parseUuid;
                            str2 = str;
                            z2 = z;
                            if (XmlPullParserUtil.isEndTag(xmlPullParser2, "ContentProtection")) {
                                break;
                            }
                            uuid = uuid2;
                            str = str2;
                            bArr = bArr2;
                            z = z2;
                        } else if (C.PLAYREADY_UUID.equals(uuid) && XmlPullParserUtil.isStartTag(xmlPullParser2, "mspr:pro") && xmlPullParser.next() == 4) {
                            bArr = PsshAtomUtil.buildPsshAtom(C.PLAYREADY_UUID, Base64.decode(xmlPullParser.getText(), 0));
                        }
                    }
                    uuid2 = uuid;
                    bArr2 = bArr;
                    str2 = str;
                    z2 = z;
                    if (XmlPullParserUtil.isEndTag(xmlPullParser2, "ContentProtection")) {
                        break;
                    }
                    uuid = uuid2;
                    str = str2;
                    bArr = bArr2;
                    z = z2;
                }
                if (uuid2 == null) {
                    schemeData = new SchemeData(uuid2, str2, "video/mp4", bArr2, z2);
                } else {
                    obj2 = null;
                }
                return Pair.create(obj, obj2);
            }
            attributeValue2 = xmlPullParser2.getAttributeValue(null, "value");
            Object attributeValueIgnorePrefix = XmlPullParserUtil.getAttributeValueIgnorePrefix(xmlPullParser2, "default_KID");
            if (TextUtils.isEmpty(attributeValueIgnorePrefix) || "00000000-0000-0000-0000-000000000000".equals(attributeValueIgnorePrefix)) {
                bArr = null;
                str = bArr;
                obj = attributeValue2;
                z = false;
                uuid = str;
                while (true) {
                    xmlPullParser.next();
                    if (!XmlPullParserUtil.isStartTag(xmlPullParser2, "ms:laurl")) {
                        str = xmlPullParser2.getAttributeValue(null, "licenseUrl");
                    } else if (!XmlPullParserUtil.isStartTag(xmlPullParser2, "widevine:license")) {
                        attributeValue = xmlPullParser2.getAttributeValue(null, "robustness_level");
                        if (attributeValue == null) {
                        }
                    } else if (bArr == null) {
                        if (!XmlPullParserUtil.isStartTagIgnorePrefix(xmlPullParser2, ProtectionSystemSpecificHeaderBox.TYPE)) {
                        }
                        bArr = PsshAtomUtil.buildPsshAtom(C.PLAYREADY_UUID, Base64.decode(xmlPullParser.getText(), 0));
                    }
                    uuid2 = uuid;
                    bArr2 = bArr;
                    str2 = str;
                    z2 = z;
                    if (XmlPullParserUtil.isEndTag(xmlPullParser2, "ContentProtection")) {
                        break;
                    }
                    uuid = uuid2;
                    str = str2;
                    bArr = bArr2;
                    z = z2;
                }
                if (uuid2 == null) {
                    obj2 = null;
                } else {
                    schemeData = new SchemeData(uuid2, str2, "video/mp4", bArr2, z2);
                }
                return Pair.create(obj, obj2);
            }
            String[] split = attributeValueIgnorePrefix.split("\\s+");
            UUID[] uuidArr = new UUID[split.length];
            for (int i2 = 0; i2 < split.length; i2++) {
                uuidArr[i2] = UUID.fromString(split[i2]);
            }
            bArr = PsshAtomUtil.buildPsshAtom(C.COMMON_PSSH_UUID, uuidArr, null);
            str = null;
            z = false;
            obj = attributeValue2;
            uuid = C.COMMON_PSSH_UUID;
            while (true) {
                xmlPullParser.next();
                if (!XmlPullParserUtil.isStartTag(xmlPullParser2, "ms:laurl")) {
                    str = xmlPullParser2.getAttributeValue(null, "licenseUrl");
                } else if (!XmlPullParserUtil.isStartTag(xmlPullParser2, "widevine:license")) {
                    attributeValue = xmlPullParser2.getAttributeValue(null, "robustness_level");
                    if (attributeValue == null) {
                    }
                } else if (bArr == null) {
                    if (!XmlPullParserUtil.isStartTagIgnorePrefix(xmlPullParser2, ProtectionSystemSpecificHeaderBox.TYPE)) {
                    }
                    bArr = PsshAtomUtil.buildPsshAtom(C.PLAYREADY_UUID, Base64.decode(xmlPullParser.getText(), 0));
                }
                uuid2 = uuid;
                bArr2 = bArr;
                str2 = str;
                z2 = z;
                if (XmlPullParserUtil.isEndTag(xmlPullParser2, "ContentProtection")) {
                    break;
                }
                uuid = uuid2;
                str = str2;
                bArr = bArr2;
                z = z2;
            }
            if (uuid2 == null) {
                schemeData = new SchemeData(uuid2, str2, "video/mp4", bArr2, z2);
            } else {
                obj2 = null;
            }
            return Pair.create(obj, obj2);
        }
        uuid = null;
        bArr = uuid;
        obj = bArr;
        str = obj;
        z = false;
        while (true) {
            xmlPullParser.next();
            if (!XmlPullParserUtil.isStartTag(xmlPullParser2, "ms:laurl")) {
                str = xmlPullParser2.getAttributeValue(null, "licenseUrl");
            } else if (!XmlPullParserUtil.isStartTag(xmlPullParser2, "widevine:license")) {
                attributeValue = xmlPullParser2.getAttributeValue(null, "robustness_level");
                if (attributeValue == null) {
                }
            } else if (bArr == null) {
                if (!XmlPullParserUtil.isStartTagIgnorePrefix(xmlPullParser2, ProtectionSystemSpecificHeaderBox.TYPE)) {
                }
                bArr = PsshAtomUtil.buildPsshAtom(C.PLAYREADY_UUID, Base64.decode(xmlPullParser.getText(), 0));
            }
            uuid2 = uuid;
            bArr2 = bArr;
            str2 = str;
            z2 = z;
            if (XmlPullParserUtil.isEndTag(xmlPullParser2, "ContentProtection")) {
                break;
            }
            uuid = uuid2;
            str = str2;
            bArr = bArr2;
            z = z2;
        }
        if (uuid2 == null) {
            obj2 = null;
        } else {
            schemeData = new SchemeData(uuid2, str2, "video/mp4", bArr2, z2);
        }
        return Pair.create(obj, obj2);
    }

    protected int parseRole(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String parseString = parseString(xmlPullParser, "schemeIdUri", null);
        String parseString2 = parseString(xmlPullParser, "value", null);
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, "Role"));
        return ("urn:mpeg:dash:role:2011".equals(parseString) == null || "main".equals(parseString2) == null) ? null : 1;
    }

    protected DashManifestParser$RepresentationInfo parseRepresentation(XmlPullParser xmlPullParser, String str, String str2, String str3, int i, int i2, float f, int i3, int i4, String str4, int i5, List<Descriptor> list, SegmentBase segmentBase) throws XmlPullParserException, IOException {
        int i6;
        String str5;
        String str6;
        SegmentBase$SingleSegmentBase segmentBase$SingleSegmentBase;
        DashManifestParser dashManifestParser = this;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "id");
        int parseInt = parseInt(xmlPullParser2, "bandwidth", -1);
        String parseString = parseString(xmlPullParser2, "mimeType", str2);
        String parseString2 = parseString(xmlPullParser2, "codecs", str3);
        int parseInt2 = parseInt(xmlPullParser2, "width", i);
        int parseInt3 = parseInt(xmlPullParser2, "height", i2);
        float parseFrameRate = parseFrameRate(xmlPullParser2, f);
        int parseInt4 = parseInt(xmlPullParser2, "audioSamplingRate", i4);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object obj = null;
        int i7 = i3;
        SegmentBase$SingleSegmentBase segmentBase$SingleSegmentBase2 = segmentBase;
        String str7 = null;
        String str8 = str;
        while (true) {
            SegmentBase$SingleSegmentBase segmentBase$SingleSegmentBase3;
            xmlPullParser.next();
            str2 = parseString2;
            if (XmlPullParserUtil.isStartTag(xmlPullParser2, "BaseURL")) {
                if (obj == null) {
                    str8 = parseBaseUrl(xmlPullParser2, str8);
                    obj = 1;
                } else {
                    str = str8;
                    i6 = i7;
                    str5 = str7;
                    str6 = str;
                    segmentBase$SingleSegmentBase3 = segmentBase$SingleSegmentBase2;
                    if (!XmlPullParserUtil.isEndTag(xmlPullParser2, "Representation")) {
                        break;
                    }
                    str8 = str6;
                    segmentBase$SingleSegmentBase2 = segmentBase$SingleSegmentBase3;
                    str7 = str5;
                    i7 = i6;
                    parseString2 = str2;
                }
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser2, "AudioChannelConfiguration")) {
                i6 = parseAudioChannelConfiguration(xmlPullParser);
                str6 = str8;
                str5 = str7;
                segmentBase$SingleSegmentBase3 = segmentBase$SingleSegmentBase2;
                if (!XmlPullParserUtil.isEndTag(xmlPullParser2, "Representation")) {
                    break;
                }
                str8 = str6;
                segmentBase$SingleSegmentBase2 = segmentBase$SingleSegmentBase3;
                str7 = str5;
                i7 = i6;
                parseString2 = str2;
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser2, "SegmentBase")) {
                segmentBase$SingleSegmentBase2 = parseSegmentBase(xmlPullParser2, segmentBase$SingleSegmentBase2);
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser2, "SegmentList")) {
                segmentBase$SingleSegmentBase2 = parseSegmentList(xmlPullParser2, (SegmentBase$SegmentList) segmentBase$SingleSegmentBase2);
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser2, "SegmentTemplate")) {
                segmentBase$SingleSegmentBase2 = parseSegmentTemplate(xmlPullParser2, (SegmentBase$SegmentTemplate) segmentBase$SingleSegmentBase2);
            } else {
                if (XmlPullParserUtil.isStartTag(xmlPullParser2, "ContentProtection")) {
                    Pair parseContentProtection = parseContentProtection(xmlPullParser);
                    str = str8;
                    Object obj2 = parseContentProtection.first;
                    if (obj2 != null) {
                        str7 = (String) obj2;
                    }
                    obj2 = parseContentProtection.second;
                    if (obj2 != null) {
                        arrayList.add(obj2);
                    }
                } else {
                    str = str8;
                    str8 = "InbandEventStream";
                    if (XmlPullParserUtil.isStartTag(xmlPullParser2, str8)) {
                        arrayList2.add(parseDescriptor(xmlPullParser2, str8));
                    } else {
                        str8 = "SupplementalProperty";
                        if (XmlPullParserUtil.isStartTag(xmlPullParser2, str8)) {
                            arrayList3.add(parseDescriptor(xmlPullParser2, str8));
                        }
                    }
                }
                i6 = i7;
                str5 = str7;
                str6 = str;
                segmentBase$SingleSegmentBase3 = segmentBase$SingleSegmentBase2;
                if (!XmlPullParserUtil.isEndTag(xmlPullParser2, "Representation")) {
                    break;
                }
                str8 = str6;
                segmentBase$SingleSegmentBase2 = segmentBase$SingleSegmentBase3;
                str7 = str5;
                i7 = i6;
                parseString2 = str2;
            }
            i6 = i7;
            str5 = str7;
            str6 = str8;
            segmentBase$SingleSegmentBase3 = segmentBase$SingleSegmentBase2;
            if (!XmlPullParserUtil.isEndTag(xmlPullParser2, "Representation")) {
                break;
            }
            str8 = str6;
            segmentBase$SingleSegmentBase2 = segmentBase$SingleSegmentBase3;
            str7 = str5;
            i7 = i6;
            parseString2 = str2;
        }
        ArrayList arrayList4 = arrayList2;
        Format buildFormat = buildFormat(attributeValue, parseString, parseInt2, parseInt3, parseFrameRate, i6, parseInt4, parseInt, str4, i5, list, str2, arrayList3);
        if (segmentBase$SingleSegmentBase3 != null) {
            segmentBase$SingleSegmentBase = segmentBase$SingleSegmentBase3;
        } else {
            segmentBase$SingleSegmentBase = new SegmentBase$SingleSegmentBase();
        }
        return new DashManifestParser$RepresentationInfo(buildFormat, str6, segmentBase$SingleSegmentBase, str5, arrayList, arrayList4, -1);
    }

    protected Format buildFormat(String str, String str2, int i, int i2, float f, int i3, int i4, int i5, String str3, int i6, List<Descriptor> list, String str4, List<Descriptor> list2) {
        String str5;
        String str6 = str2;
        String sampleMimeType = getSampleMimeType(str2, str4);
        if (sampleMimeType != null) {
            if (MimeTypes.AUDIO_E_AC3.equals(sampleMimeType)) {
                sampleMimeType = parseEac3SupplementalProperties(list2);
            }
            str5 = sampleMimeType;
            if (MimeTypes.isVideo(str5)) {
                return Format.createVideoContainerFormat(str, str2, str5, str4, i5, i, i2, f, null, i6);
            }
            if (MimeTypes.isAudio(str5)) {
                return Format.createAudioContainerFormat(str, str2, str5, str4, i5, i3, i4, null, i6, str3);
            }
            if (mimeTypeIsRawText(str5)) {
                int parseCea608AccessibilityChannel;
                int i7;
                if (MimeTypes.APPLICATION_CEA608.equals(str5)) {
                    parseCea608AccessibilityChannel = parseCea608AccessibilityChannel(list);
                } else if (MimeTypes.APPLICATION_CEA708.equals(str5)) {
                    parseCea608AccessibilityChannel = parseCea708AccessibilityChannel(list);
                } else {
                    i7 = -1;
                    return Format.createTextContainerFormat(str, str2, str5, str4, i5, i6, str3, i7);
                }
                i7 = parseCea608AccessibilityChannel;
                return Format.createTextContainerFormat(str, str2, str5, str4, i5, i6, str3, i7);
            }
        }
        str5 = sampleMimeType;
        return Format.createContainerFormat(str, str2, str5, str4, i5, i6, str3);
    }

    protected Representation buildRepresentation(DashManifestParser$RepresentationInfo dashManifestParser$RepresentationInfo, String str, String str2, ArrayList<SchemeData> arrayList, ArrayList<Descriptor> arrayList2) {
        Format format = dashManifestParser$RepresentationInfo.format;
        String str3 = dashManifestParser$RepresentationInfo.drmSchemeType;
        if (str3 != null) {
            str2 = str3;
        }
        List list = dashManifestParser$RepresentationInfo.drmSchemeDatas;
        list.addAll(arrayList);
        if (list.isEmpty() == null) {
            filterRedundantIncompleteSchemeDatas(list);
            format = format.copyWithDrmInitData(new DrmInitData(str2, list));
        }
        Format format2 = format;
        List list2 = dashManifestParser$RepresentationInfo.inbandEventStreams;
        list2.addAll(arrayList2);
        return Representation.newInstance(str, dashManifestParser$RepresentationInfo.revisionId, format2, dashManifestParser$RepresentationInfo.baseUrl, dashManifestParser$RepresentationInfo.segmentBase, list2);
    }

    protected SegmentBase$SingleSegmentBase parseSegmentBase(XmlPullParser xmlPullParser, SegmentBase$SingleSegmentBase segmentBase$SingleSegmentBase) throws XmlPullParserException, IOException {
        long parseLong;
        long j;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        SegmentBase segmentBase = segmentBase$SingleSegmentBase;
        long parseLong2 = parseLong(xmlPullParser2, "timescale", segmentBase != null ? segmentBase.timescale : 1);
        long j2 = 0;
        long parseLong3 = parseLong(xmlPullParser2, "presentationTimeOffset", segmentBase != null ? segmentBase.presentationTimeOffset : 0);
        long j3 = segmentBase != null ? segmentBase.indexStart : 0;
        if (segmentBase != null) {
            j2 = segmentBase.indexLength;
        }
        String str = null;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] split = attributeValue.split(HelpFormatter.DEFAULT_OPT_PREFIX);
            long parseLong4 = Long.parseLong(split[0]);
            parseLong = (Long.parseLong(split[1]) - parseLong4) + 1;
            j = parseLong4;
        } else {
            parseLong = j2;
            j = j3;
        }
        if (segmentBase != null) {
            str = segmentBase.initialization;
        }
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser2, "Initialization")) {
                str = parseInitialization(xmlPullParser);
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser2, "SegmentBase"));
        return buildSingleSegmentBase(str, parseLong2, parseLong3, j, parseLong);
    }

    protected SegmentBase$SingleSegmentBase buildSingleSegmentBase(RangedUri rangedUri, long j, long j2, long j3, long j4) {
        return new SegmentBase$SingleSegmentBase(rangedUri, j, j2, j3, j4);
    }

    protected SegmentBase$SegmentList parseSegmentList(XmlPullParser xmlPullParser, SegmentBase$SegmentList segmentBase$SegmentList) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParser2 = xmlPullParser;
        SegmentBase segmentBase = segmentBase$SegmentList;
        long j = 1;
        long parseLong = parseLong(xmlPullParser2, "timescale", segmentBase != null ? segmentBase.timescale : 1);
        long parseLong2 = parseLong(xmlPullParser2, "presentationTimeOffset", segmentBase != null ? segmentBase.presentationTimeOffset : 0);
        long parseLong3 = parseLong(xmlPullParser2, "duration", segmentBase != null ? segmentBase.duration : C.TIME_UNSET);
        if (segmentBase != null) {
            j = segmentBase.startNumber;
        }
        long parseLong4 = parseLong(xmlPullParser2, "startNumber", j);
        List list = null;
        RangedUri rangedUri = null;
        List list2 = rangedUri;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser2, "Initialization")) {
                rangedUri = parseInitialization(xmlPullParser);
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser2, "SegmentTimeline")) {
                list2 = parseSegmentTimeline(xmlPullParser);
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser2, "SegmentURL")) {
                if (list == null) {
                    list = new ArrayList();
                }
                list.add(parseSegmentUrl(xmlPullParser));
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser2, "SegmentList"));
        if (segmentBase != null) {
            if (rangedUri == null) {
                rangedUri = segmentBase.initialization;
            }
            if (list2 == null) {
                list2 = segmentBase.segmentTimeline;
            }
            if (list == null) {
                list = segmentBase.mediaSegments;
            }
        }
        return buildSegmentList(rangedUri, parseLong, parseLong2, parseLong4, parseLong3, list2, list);
    }

    protected SegmentBase$SegmentList buildSegmentList(RangedUri rangedUri, long j, long j2, long j3, long j4, List<SegmentTimelineElement> list, List<RangedUri> list2) {
        return new SegmentBase$SegmentList(rangedUri, j, j2, j3, j4, list, list2);
    }

    protected SegmentBase$SegmentTemplate parseSegmentTemplate(XmlPullParser xmlPullParser, SegmentBase$SegmentTemplate segmentBase$SegmentTemplate) throws XmlPullParserException, IOException {
        DashManifestParser dashManifestParser = this;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        SegmentBase segmentBase = segmentBase$SegmentTemplate;
        long j = 1;
        long parseLong = parseLong(xmlPullParser2, "timescale", segmentBase != null ? segmentBase.timescale : 1);
        long parseLong2 = parseLong(xmlPullParser2, "presentationTimeOffset", segmentBase != null ? segmentBase.presentationTimeOffset : 0);
        long parseLong3 = parseLong(xmlPullParser2, "duration", segmentBase != null ? segmentBase.duration : C.TIME_UNSET);
        if (segmentBase != null) {
            j = segmentBase.startNumber;
        }
        long parseLong4 = parseLong(xmlPullParser2, "startNumber", j);
        RangedUri rangedUri = null;
        UrlTemplate parseUrlTemplate = parseUrlTemplate(xmlPullParser2, "media", segmentBase != null ? segmentBase.mediaTemplate : null);
        UrlTemplate parseUrlTemplate2 = parseUrlTemplate(xmlPullParser2, JoinPoint.INITIALIZATION, segmentBase != null ? segmentBase.initializationTemplate : null);
        List list = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser2, "Initialization")) {
                rangedUri = parseInitialization(xmlPullParser);
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser2, "SegmentTimeline")) {
                list = parseSegmentTimeline(xmlPullParser);
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser2, "SegmentTemplate"));
        if (segmentBase != null) {
            if (rangedUri == null) {
                rangedUri = segmentBase.initialization;
            }
            if (list == null) {
                list = segmentBase.segmentTimeline;
            }
        }
        return buildSegmentTemplate(rangedUri, parseLong, parseLong2, parseLong4, parseLong3, list, parseUrlTemplate2, parseUrlTemplate);
    }

    protected SegmentBase$SegmentTemplate buildSegmentTemplate(RangedUri rangedUri, long j, long j2, long j3, long j4, List<SegmentTimelineElement> list, UrlTemplate urlTemplate, UrlTemplate urlTemplate2) {
        return new SegmentBase$SegmentTemplate(rangedUri, j, j2, j3, j4, list, urlTemplate, urlTemplate2);
    }

    protected EventStream parseEventStream(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str = "";
        String parseString = parseString(xmlPullParser, "schemeIdUri", str);
        str = parseString(xmlPullParser, "value", str);
        long parseLong = parseLong(xmlPullParser, "timescale", 1);
        List arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, "Event")) {
                arrayList.add(parseEvent(xmlPullParser, parseString, str, parseLong, byteArrayOutputStream));
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, "EventStream"));
        long[] jArr = new long[arrayList.size()];
        EventMessage[] eventMessageArr = new EventMessage[arrayList.size()];
        for (xmlPullParser = null; xmlPullParser < arrayList.size(); xmlPullParser++) {
            EventMessage eventMessage = (EventMessage) arrayList.get(xmlPullParser);
            jArr[xmlPullParser] = eventMessage.presentationTimeUs;
            eventMessageArr[xmlPullParser] = eventMessage;
        }
        return buildEventStream(parseString, str, parseLong, jArr, eventMessageArr);
    }

    protected EventStream buildEventStream(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        return new EventStream(str, str2, j, jArr, eventMessageArr);
    }

    protected EventMessage parseEvent(XmlPullParser xmlPullParser, String str, String str2, long j, ByteArrayOutputStream byteArrayOutputStream) throws IOException, XmlPullParserException {
        XmlPullParser xmlPullParser2 = xmlPullParser;
        long parseLong = parseLong(xmlPullParser2, "id", 0);
        long parseLong2 = parseLong(xmlPullParser2, "duration", C.TIME_UNSET);
        long parseLong3 = parseLong(xmlPullParser2, "presentationTime", 0);
        return buildEvent(str, str2, parseLong, Util.scaleLargeTimestamp(parseLong2, 1000, j), parseEventObject(xmlPullParser2, byteArrayOutputStream), Util.scaleLargeTimestamp(parseLong3, 1000000, j));
    }

    protected byte[] parseEventObject(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer newSerializer = Xml.newSerializer();
        newSerializer.setOutput(byteArrayOutputStream, null);
        xmlPullParser.nextToken();
        while (!XmlPullParserUtil.isEndTag(xmlPullParser, "Event")) {
            int i = 0;
            switch (xmlPullParser.getEventType()) {
                case 0:
                    newSerializer.startDocument(null, Boolean.valueOf(false));
                    break;
                case 1:
                    newSerializer.endDocument();
                    break;
                case 2:
                    newSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    while (i < xmlPullParser.getAttributeCount()) {
                        newSerializer.attribute(xmlPullParser.getAttributeNamespace(i), xmlPullParser.getAttributeName(i), xmlPullParser.getAttributeValue(i));
                        i++;
                    }
                    break;
                case 3:
                    newSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    break;
                case 4:
                    newSerializer.text(xmlPullParser.getText());
                    break;
                case 5:
                    newSerializer.cdsect(xmlPullParser.getText());
                    break;
                case 6:
                    newSerializer.entityRef(xmlPullParser.getText());
                    break;
                case 7:
                    newSerializer.ignorableWhitespace(xmlPullParser.getText());
                    break;
                case 8:
                    newSerializer.processingInstruction(xmlPullParser.getText());
                    break;
                case 9:
                    newSerializer.comment(xmlPullParser.getText());
                    break;
                case 10:
                    newSerializer.docdecl(xmlPullParser.getText());
                    break;
                default:
                    break;
            }
            xmlPullParser.nextToken();
        }
        newSerializer.flush();
        return byteArrayOutputStream.toByteArray();
    }

    protected EventMessage buildEvent(String str, String str2, long j, long j2, byte[] bArr, long j3) {
        return new EventMessage(str, str2, j2, j, bArr, j3);
    }

    protected List<SegmentTimelineElement> parseSegmentTimeline(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        List<SegmentTimelineElement> arrayList = new ArrayList();
        long j = 0;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, ExifInterface.LATITUDE_SOUTH)) {
                j = parseLong(xmlPullParser, "t", j);
                long parseLong = parseLong(xmlPullParser, "d", C.TIME_UNSET);
                int i = 0;
                int parseInt = parseInt(xmlPullParser, "r", 0) + 1;
                while (i < parseInt) {
                    arrayList.add(buildSegmentTimelineElement(j, parseLong));
                    j += parseLong;
                    i++;
                }
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, "SegmentTimeline"));
        return arrayList;
    }

    protected SegmentTimelineElement buildSegmentTimelineElement(long j, long j2) {
        return new SegmentTimelineElement(j, j2);
    }

    protected UrlTemplate parseUrlTemplate(XmlPullParser xmlPullParser, String str, UrlTemplate urlTemplate) {
        xmlPullParser = xmlPullParser.getAttributeValue(null, str);
        return xmlPullParser != null ? UrlTemplate.compile(xmlPullParser) : urlTemplate;
    }

    protected RangedUri parseInitialization(XmlPullParser xmlPullParser) {
        return parseRangedUrl(xmlPullParser, "sourceURL", "range");
    }

    protected RangedUri parseSegmentUrl(XmlPullParser xmlPullParser) {
        return parseRangedUrl(xmlPullParser, "media", "mediaRange");
    }

    protected RangedUri parseRangedUrl(XmlPullParser xmlPullParser, String str, String str2) {
        long parseLong;
        long parseLong2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        xmlPullParser = xmlPullParser.getAttributeValue(null, str2);
        if (xmlPullParser != null) {
            xmlPullParser = xmlPullParser.split(HelpFormatter.DEFAULT_OPT_PREFIX);
            parseLong = Long.parseLong(xmlPullParser[0]);
            if (xmlPullParser.length == 2) {
                parseLong2 = (Long.parseLong(xmlPullParser[1]) - parseLong) + 1;
                return buildRangedUri(attributeValue, parseLong, parseLong2);
            }
        }
        parseLong = 0;
        parseLong2 = -1;
        return buildRangedUri(attributeValue, parseLong, parseLong2);
    }

    protected RangedUri buildRangedUri(String str, long j, long j2) {
        return new RangedUri(str, j, j2);
    }

    protected int parseAudioChannelConfiguration(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String parseString = parseString(xmlPullParser, "schemeIdUri", null);
        int i = -1;
        if ("urn:mpeg:dash:23003:3:audio_channel_configuration:2011".equals(parseString)) {
            i = parseInt(xmlPullParser, "value", -1);
        } else if ("tag:dolby.com,2014:dash:audio_channel_configuration:2011".equals(parseString)) {
            i = parseDolbyChannelConfiguration(xmlPullParser);
        }
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, "AudioChannelConfiguration"));
        return i;
    }

    private static void filterRedundantIncompleteSchemeDatas(ArrayList<SchemeData> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            SchemeData schemeData = (SchemeData) arrayList.get(size);
            if (!schemeData.hasData()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (((SchemeData) arrayList.get(i)).canReplace(schemeData)) {
                        arrayList.remove(size);
                        break;
                    }
                }
            }
        }
    }

    private static String getSampleMimeType(String str, String str2) {
        if (MimeTypes.isAudio(str)) {
            return MimeTypes.getAudioMediaMimeType(str2);
        }
        if (MimeTypes.isVideo(str)) {
            return MimeTypes.getVideoMediaMimeType(str2);
        }
        if (mimeTypeIsRawText(str)) {
            return str;
        }
        if (MimeTypes.APPLICATION_MP4.equals(str)) {
            if (XMLSubtitleSampleEntry.TYPE.equals(str2) != null) {
                return MimeTypes.APPLICATION_TTML;
            }
            if (WebVTTSampleEntry.TYPE.equals(str2) != null) {
                return MimeTypes.APPLICATION_MP4VTT;
            }
        } else if (!(MimeTypes.APPLICATION_RAWCC.equals(str) == null || str2 == null)) {
            if (str2.contains("cea708") != null) {
                return MimeTypes.APPLICATION_CEA708;
            }
            if (!(str2.contains("eia608") == null && str2.contains("cea608") == null)) {
                return MimeTypes.APPLICATION_CEA608;
            }
        }
        return null;
    }

    private static boolean mimeTypeIsRawText(String str) {
        if (!(MimeTypes.isText(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str))) {
            if (MimeTypes.APPLICATION_CEA608.equals(str) == null) {
                return null;
            }
        }
        return true;
    }

    private static String checkLanguageConsistency(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        Assertions.checkState(str.equals(str2));
        return str;
    }

    private static int checkContentTypeConsistency(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        Assertions.checkState(i == i2 ? 1 : 0);
        return i;
    }

    protected static Descriptor parseDescriptor(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String parseString = parseString(xmlPullParser, "schemeIdUri", "");
        String parseString2 = parseString(xmlPullParser, "value", null);
        String parseString3 = parseString(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, str));
        return new Descriptor(parseString, parseString2, parseString3);
    }

    protected static int parseCea608AccessibilityChannel(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor descriptor = (Descriptor) list.get(i);
            if ("urn:scte:dash:cc:cea-608:2015".equals(descriptor.schemeIdUri)) {
                CharSequence charSequence = descriptor.value;
                if (charSequence != null) {
                    Matcher matcher = CEA_608_ACCESSIBILITY_PATTERN.matcher(charSequence);
                    if (matcher.matches()) {
                        return Integer.parseInt(matcher.group(1));
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to parse CEA-608 channel number from: ");
                    stringBuilder.append(descriptor.value);
                    Log.w(TAG, stringBuilder.toString());
                } else {
                    continue;
                }
            }
        }
        return -1;
    }

    protected static int parseCea708AccessibilityChannel(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor descriptor = (Descriptor) list.get(i);
            if ("urn:scte:dash:cc:cea-708:2015".equals(descriptor.schemeIdUri)) {
                CharSequence charSequence = descriptor.value;
                if (charSequence != null) {
                    Matcher matcher = CEA_708_ACCESSIBILITY_PATTERN.matcher(charSequence);
                    if (matcher.matches()) {
                        return Integer.parseInt(matcher.group(1));
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to parse CEA-708 service block number from: ");
                    stringBuilder.append(descriptor.value);
                    Log.w(TAG, stringBuilder.toString());
                } else {
                    continue;
                }
            }
        }
        return -1;
    }

    protected static String parseEac3SupplementalProperties(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor descriptor = (Descriptor) list.get(i);
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(descriptor.schemeIdUri)) {
                if ("ec+3".equals(descriptor.value)) {
                    return MimeTypes.AUDIO_E_AC3_JOC;
                }
            }
        }
        return MimeTypes.AUDIO_E_AC3;
    }

    protected static float parseFrameRate(XmlPullParser xmlPullParser, float f) {
        xmlPullParser = xmlPullParser.getAttributeValue(null, "frameRate");
        if (xmlPullParser == null) {
            return f;
        }
        xmlPullParser = FRAME_RATE_PATTERN.matcher(xmlPullParser);
        if (!xmlPullParser.matches()) {
            return f;
        }
        f = Integer.parseInt(xmlPullParser.group(Float.MIN_VALUE));
        xmlPullParser = xmlPullParser.group(2);
        return !TextUtils.isEmpty(xmlPullParser) ? ((float) f) / ((float) Integer.parseInt(xmlPullParser)) : (float) f;
    }

    protected static long parseDuration(XmlPullParser xmlPullParser, String str, long j) {
        xmlPullParser = xmlPullParser.getAttributeValue(null, str);
        if (xmlPullParser == null) {
            return j;
        }
        return Util.parseXsDuration(xmlPullParser);
    }

    protected static long parseDateTime(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
        xmlPullParser = xmlPullParser.getAttributeValue(null, str);
        if (xmlPullParser == null) {
            return j;
        }
        return Util.parseXsDateTime(xmlPullParser);
    }

    protected static String parseBaseUrl(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        xmlPullParser.next();
        return UriUtil.resolve(str, xmlPullParser.getText());
    }

    protected static int parseInt(XmlPullParser xmlPullParser, String str, int i) {
        xmlPullParser = xmlPullParser.getAttributeValue(null, str);
        return xmlPullParser == null ? i : Integer.parseInt(xmlPullParser);
    }

    protected static long parseLong(XmlPullParser xmlPullParser, String str, long j) {
        xmlPullParser = xmlPullParser.getAttributeValue(null, str);
        return xmlPullParser == null ? j : Long.parseLong(xmlPullParser);
    }

    protected static String parseString(XmlPullParser xmlPullParser, String str, String str2) {
        xmlPullParser = xmlPullParser.getAttributeValue(null, str);
        return xmlPullParser == null ? str2 : xmlPullParser;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected static int parseDolbyChannelConfiguration(org.xmlpull.v1.XmlPullParser r5) {
        /*
        r0 = 0;
        r1 = "value";
        r5 = r5.getAttributeValue(r0, r1);
        r5 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r5);
        r0 = -1;
        if (r5 != 0) goto L_0x000f;
    L_0x000e:
        return r0;
    L_0x000f:
        r1 = r5.hashCode();
        r2 = 3;
        r3 = 2;
        r4 = 1;
        switch(r1) {
            case 1596796: goto L_0x0038;
            case 2937391: goto L_0x002e;
            case 3094035: goto L_0x0024;
            case 3133436: goto L_0x001a;
            default: goto L_0x0019;
        };
    L_0x0019:
        goto L_0x0042;
    L_0x001a:
        r1 = "fa01";
        r5 = r5.equals(r1);
        if (r5 == 0) goto L_0x0042;
    L_0x0022:
        r5 = 3;
        goto L_0x0043;
    L_0x0024:
        r1 = "f801";
        r5 = r5.equals(r1);
        if (r5 == 0) goto L_0x0042;
    L_0x002c:
        r5 = 2;
        goto L_0x0043;
    L_0x002e:
        r1 = "a000";
        r5 = r5.equals(r1);
        if (r5 == 0) goto L_0x0042;
    L_0x0036:
        r5 = 1;
        goto L_0x0043;
    L_0x0038:
        r1 = "4000";
        r5 = r5.equals(r1);
        if (r5 == 0) goto L_0x0042;
    L_0x0040:
        r5 = 0;
        goto L_0x0043;
    L_0x0042:
        r5 = -1;
    L_0x0043:
        if (r5 == 0) goto L_0x0052;
    L_0x0045:
        if (r5 == r4) goto L_0x0051;
    L_0x0047:
        if (r5 == r3) goto L_0x004f;
    L_0x0049:
        if (r5 == r2) goto L_0x004c;
    L_0x004b:
        return r0;
    L_0x004c:
        r5 = 8;
        return r5;
    L_0x004f:
        r5 = 6;
        return r5;
    L_0x0051:
        return r3;
    L_0x0052:
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.manifest.DashManifestParser.parseDolbyChannelConfiguration(org.xmlpull.v1.XmlPullParser):int");
    }
}
