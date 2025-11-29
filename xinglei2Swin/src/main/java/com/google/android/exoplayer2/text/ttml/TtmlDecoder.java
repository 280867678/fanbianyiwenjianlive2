package com.google.android.exoplayer2.text.ttml;

import android.util.Log;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.XmlPullParserUtil;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.fourthline.cling.support.messagebox.parser.MessageElement;
import org.seamless.xhtml.XHTMLElement;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public final class TtmlDecoder extends SimpleSubtitleDecoder {
    private static final String ATTR_BEGIN = "begin";
    private static final String ATTR_DURATION = "dur";
    private static final String ATTR_END = "end";
    private static final String ATTR_REGION = "region";
    private static final String ATTR_STYLE = "style";
    private static final Pattern CELL_RESOLUTION = Pattern.compile("^(\\d+) (\\d+)$");
    private static final Pattern CLOCK_TIME = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final TtmlDecoder$CellResolution DEFAULT_CELL_RESOLUTION = new TtmlDecoder$CellResolution(32, 15);
    private static final TtmlDecoder$FrameAndTickRate DEFAULT_FRAME_AND_TICK_RATE = new TtmlDecoder$FrameAndTickRate(30.0f, 1, 1);
    private static final int DEFAULT_FRAME_RATE = 30;
    private static final Pattern FONT_SIZE = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    private static final Pattern OFFSET_TIME = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern PERCENTAGE_COORDINATES = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    private static final String TAG = "TtmlDecoder";
    private static final String TTP = "http://www.w3.org/ns/ttml#parameter";
    private final XmlPullParserFactory xmlParserFactory;

    public TtmlDecoder() {
        super(TAG);
        try {
            this.xmlParserFactory = XmlPullParserFactory.newInstance();
            this.xmlParserFactory.setNamespaceAware(true);
        } catch (Throwable e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    protected TtmlSubtitle decode(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        try {
            z = this.xmlParserFactory.newPullParser();
            Map hashMap = new HashMap();
            Map hashMap2 = new HashMap();
            TtmlSubtitle ttmlSubtitle = null;
            hashMap2.put("", new TtmlRegion(null));
            int i2 = 0;
            z.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            bArr = new ArrayDeque();
            TtmlDecoder$FrameAndTickRate ttmlDecoder$FrameAndTickRate = DEFAULT_FRAME_AND_TICK_RATE;
            TtmlDecoder$CellResolution ttmlDecoder$CellResolution = DEFAULT_CELL_RESOLUTION;
            for (i = z.getEventType(); i != 1; i = z.getEventType()) {
                TtmlNode ttmlNode = (TtmlNode) bArr.peek();
                if (i2 == 0) {
                    String name = z.getName();
                    String str = TtmlNode.TAG_TT;
                    if (i == 2) {
                        if (str.equals(name) != 0) {
                            ttmlDecoder$FrameAndTickRate = parseFrameAndTickRates(z);
                            ttmlDecoder$CellResolution = parseCellResolution(z, DEFAULT_CELL_RESOLUTION);
                        }
                        i = isSupportedTag(name);
                        String str2 = TAG;
                        if (i == 0) {
                            i = new StringBuilder();
                            i.append("Ignoring unsupported tag: ");
                            i.append(z.getName());
                            Log.i(str2, i.toString());
                        } else if (TtmlNode.TAG_HEAD.equals(name) != 0) {
                            parseHeader(z, hashMap, hashMap2, ttmlDecoder$CellResolution);
                        } else {
                            try {
                                i = parseNode(z, ttmlNode, hashMap2, ttmlDecoder$FrameAndTickRate);
                                bArr.push(i);
                                if (ttmlNode != null) {
                                    ttmlNode.addChild(i);
                                }
                            } catch (int i3) {
                                Log.w(str2, "Suppressing parser error", i3);
                            }
                        }
                    } else if (i3 == 4) {
                        ttmlNode.addChild(TtmlNode.buildTextNode(z.getText()));
                    } else if (i3 == 3) {
                        if (z.getName().equals(str) != 0) {
                            ttmlSubtitle = new TtmlSubtitle((TtmlNode) bArr.peek(), hashMap, hashMap2);
                        }
                        bArr.pop();
                    }
                    z.next();
                } else if (i3 != 2) {
                    if (i3 == 3) {
                        i2--;
                    }
                    z.next();
                }
                i2++;
                z.next();
            }
            return ttmlSubtitle;
        } catch (byte[] bArr2) {
            throw new SubtitleDecoderException("Unable to decode source", bArr2);
        } catch (byte[] bArr22) {
            throw new IllegalStateException("Unexpected error when reading input.", bArr22);
        }
    }

    private TtmlDecoder$FrameAndTickRate parseFrameAndTickRates(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        String str = TTP;
        String attributeValue = xmlPullParser.getAttributeValue(str, "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        float f = 1.0f;
        String attributeValue2 = xmlPullParser.getAttributeValue(str, "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] split = Util.split(attributeValue2, ConstantUtils.PLACEHOLDER_STR_ONE);
            if (split.length == 2) {
                f = ((float) Integer.parseInt(split[0])) / ((float) Integer.parseInt(split[1]));
            } else {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
        }
        int i = DEFAULT_FRAME_AND_TICK_RATE.subFrameRate;
        String attributeValue3 = xmlPullParser.getAttributeValue(str, "subFrameRate");
        if (attributeValue3 != null) {
            i = Integer.parseInt(attributeValue3);
        }
        int i2 = DEFAULT_FRAME_AND_TICK_RATE.tickRate;
        xmlPullParser = xmlPullParser.getAttributeValue(str, "tickRate");
        if (xmlPullParser != null) {
            i2 = Integer.parseInt(xmlPullParser);
        }
        return new TtmlDecoder$FrameAndTickRate(((float) parseInt) * f, i, i2);
    }

    private com.google.android.exoplayer2.text.ttml.TtmlDecoder$CellResolution parseCellResolution(org.xmlpull.v1.XmlPullParser r8, com.google.android.exoplayer2.text.ttml.TtmlDecoder$CellResolution r9) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = "http://www.w3.org/ns/ttml#parameter";
        r1 = "cellResolution";
        r8 = r8.getAttributeValue(r0, r1);
        if (r8 != 0) goto L_0x000b;
    L_0x000a:
        return r9;
    L_0x000b:
        r0 = CELL_RESOLUTION;
        r0 = r0.matcher(r8);
        r1 = r0.matches();
        r2 = "Ignoring malformed cell resolution: ";
        r3 = "TtmlDecoder";
        if (r1 != 0) goto L_0x002e;
    L_0x001b:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r0.append(r2);
        r0.append(r8);
        r8 = r0.toString();
        android.util.Log.w(r3, r8);
        return r9;
    L_0x002e:
        r1 = 1;
        r1 = r0.group(r1);	 Catch:{ NumberFormatException -> 0x0069 }
        r1 = java.lang.Integer.parseInt(r1);	 Catch:{ NumberFormatException -> 0x0069 }
        r4 = 2;	 Catch:{ NumberFormatException -> 0x0069 }
        r0 = r0.group(r4);	 Catch:{ NumberFormatException -> 0x0069 }
        r0 = java.lang.Integer.parseInt(r0);	 Catch:{ NumberFormatException -> 0x0069 }
        if (r1 == 0) goto L_0x004a;	 Catch:{ NumberFormatException -> 0x0069 }
    L_0x0042:
        if (r0 == 0) goto L_0x004a;	 Catch:{ NumberFormatException -> 0x0069 }
    L_0x0044:
        r4 = new com.google.android.exoplayer2.text.ttml.TtmlDecoder$CellResolution;	 Catch:{ NumberFormatException -> 0x0069 }
        r4.<init>(r1, r0);	 Catch:{ NumberFormatException -> 0x0069 }
        return r4;	 Catch:{ NumberFormatException -> 0x0069 }
    L_0x004a:
        r4 = new com.google.android.exoplayer2.text.SubtitleDecoderException;	 Catch:{ NumberFormatException -> 0x0069 }
        r5 = new java.lang.StringBuilder;	 Catch:{ NumberFormatException -> 0x0069 }
        r5.<init>();	 Catch:{ NumberFormatException -> 0x0069 }
        r6 = "Invalid cell resolution ";	 Catch:{ NumberFormatException -> 0x0069 }
        r5.append(r6);	 Catch:{ NumberFormatException -> 0x0069 }
        r5.append(r1);	 Catch:{ NumberFormatException -> 0x0069 }
        r1 = " ";	 Catch:{ NumberFormatException -> 0x0069 }
        r5.append(r1);	 Catch:{ NumberFormatException -> 0x0069 }
        r5.append(r0);	 Catch:{ NumberFormatException -> 0x0069 }
        r0 = r5.toString();	 Catch:{ NumberFormatException -> 0x0069 }
        r4.<init>(r0);	 Catch:{ NumberFormatException -> 0x0069 }
        throw r4;	 Catch:{ NumberFormatException -> 0x0069 }
    L_0x0069:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r0.append(r2);
        r0.append(r8);
        r8 = r0.toString();
        android.util.Log.w(r3, r8);
        return r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.ttml.TtmlDecoder.parseCellResolution(org.xmlpull.v1.XmlPullParser, com.google.android.exoplayer2.text.ttml.TtmlDecoder$CellResolution):com.google.android.exoplayer2.text.ttml.TtmlDecoder$CellResolution");
    }

    private Map<String, TtmlStyle> parseHeader(XmlPullParser xmlPullParser, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2, TtmlDecoder$CellResolution ttmlDecoder$CellResolution) throws IOException, XmlPullParserException {
        do {
            xmlPullParser.next();
            String str = "style";
            if (XmlPullParserUtil.isStartTag(xmlPullParser, str)) {
                str = XmlPullParserUtil.getAttributeValue(xmlPullParser, str);
                TtmlStyle parseStyleAttributes = parseStyleAttributes(xmlPullParser, new TtmlStyle());
                if (str != null) {
                    for (Object obj : parseStyleIds(str)) {
                        parseStyleAttributes.chain((TtmlStyle) map.get(obj));
                    }
                }
                if (parseStyleAttributes.getId() != null) {
                    map.put(parseStyleAttributes.getId(), parseStyleAttributes);
                }
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "region")) {
                TtmlRegion parseRegionAttributes = parseRegionAttributes(xmlPullParser, ttmlDecoder$CellResolution);
                if (parseRegionAttributes != null) {
                    map2.put(parseRegionAttributes.id, parseRegionAttributes);
                }
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, TtmlNode.TAG_HEAD));
        return map;
    }

    private com.google.android.exoplayer2.text.ttml.TtmlRegion parseRegionAttributes(org.xmlpull.v1.XmlPullParser r12, com.google.android.exoplayer2.text.ttml.TtmlDecoder$CellResolution r13) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r11 = this;
        r0 = "id";
        r2 = com.google.android.exoplayer2.util.XmlPullParserUtil.getAttributeValue(r12, r0);
        r0 = 0;
        if (r2 != 0) goto L_0x000a;
    L_0x0009:
        return r0;
    L_0x000a:
        r1 = "origin";
        r1 = com.google.android.exoplayer2.util.XmlPullParserUtil.getAttributeValue(r12, r1);
        r3 = "TtmlDecoder";
        if (r1 == 0) goto L_0x0108;
    L_0x0014:
        r4 = PERCENTAGE_COORDINATES;
        r4 = r4.matcher(r1);
        r5 = r4.matches();
        if (r5 == 0) goto L_0x00f3;
    L_0x0020:
        r5 = 1;
        r6 = r4.group(r5);	 Catch:{ NumberFormatException -> 0x00de }
        r6 = java.lang.Float.parseFloat(r6);	 Catch:{ NumberFormatException -> 0x00de }
        r7 = 1120403456; // 0x42c80000 float:100.0 double:5.53552857E-315;	 Catch:{ NumberFormatException -> 0x00de }
        r6 = r6 / r7;	 Catch:{ NumberFormatException -> 0x00de }
        r8 = 2;	 Catch:{ NumberFormatException -> 0x00de }
        r4 = r4.group(r8);	 Catch:{ NumberFormatException -> 0x00de }
        r4 = java.lang.Float.parseFloat(r4);	 Catch:{ NumberFormatException -> 0x00de }
        r4 = r4 / r7;
        r9 = "extent";
        r9 = com.google.android.exoplayer2.util.XmlPullParserUtil.getAttributeValue(r12, r9);
        if (r9 == 0) goto L_0x00d8;
    L_0x003e:
        r10 = PERCENTAGE_COORDINATES;
        r9 = r10.matcher(r9);
        r10 = r9.matches();
        if (r10 == 0) goto L_0x00c3;
    L_0x004a:
        r10 = r9.group(r5);	 Catch:{ NumberFormatException -> 0x00ae }
        r10 = java.lang.Float.parseFloat(r10);	 Catch:{ NumberFormatException -> 0x00ae }
        r10 = r10 / r7;	 Catch:{ NumberFormatException -> 0x00ae }
        r9 = r9.group(r8);	 Catch:{ NumberFormatException -> 0x00ae }
        r0 = java.lang.Float.parseFloat(r9);	 Catch:{ NumberFormatException -> 0x00ae }
        r0 = r0 / r7;
        r1 = "displayAlign";
        r12 = com.google.android.exoplayer2.util.XmlPullParserUtil.getAttributeValue(r12, r1);
        r1 = 0;
        if (r12 == 0) goto L_0x0099;
    L_0x0065:
        r12 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r12);
        r3 = -1;
        r7 = r12.hashCode();
        r9 = -1364013995; // 0xffffffffaeb2cc55 float:-8.1307995E-11 double:NaN;
        if (r7 == r9) goto L_0x0083;
    L_0x0073:
        r9 = 92734940; // 0x58705dc float:1.2697491E-35 double:4.5817148E-316;
        if (r7 == r9) goto L_0x0079;
    L_0x0078:
        goto L_0x008c;
    L_0x0079:
        r7 = "after";
        r12 = r12.equals(r7);
        if (r12 == 0) goto L_0x008c;
    L_0x0081:
        r3 = 1;
        goto L_0x008c;
    L_0x0083:
        r7 = "center";
        r12 = r12.equals(r7);
        if (r12 == 0) goto L_0x008c;
    L_0x008b:
        r3 = 0;
    L_0x008c:
        if (r3 == 0) goto L_0x0093;
    L_0x008e:
        if (r3 == r5) goto L_0x0091;
    L_0x0090:
        goto L_0x0099;
    L_0x0091:
        r4 = r4 + r0;
        goto L_0x009a;
    L_0x0093:
        r12 = 1073741824; // 0x40000000 float:2.0 double:5.304989477E-315;
        r0 = r0 / r12;
        r4 = r4 + r0;
        r8 = 1;
        goto L_0x009a;
    L_0x0099:
        r8 = 0;
    L_0x009a:
        r12 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r13 = r13.rows;
        r13 = (float) r13;
        r9 = r12 / r13;
        r12 = new com.google.android.exoplayer2.text.ttml.TtmlRegion;
        r5 = 0;
        r13 = 1;
        r1 = r12;
        r3 = r6;
        r6 = r8;
        r7 = r10;
        r8 = r13;
        r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9);
        return r12;
    L_0x00ae:
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r13 = "Ignoring region with malformed extent: ";
        r12.append(r13);
        r12.append(r1);
        r12 = r12.toString();
        android.util.Log.w(r3, r12);
        return r0;
    L_0x00c3:
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r13 = "Ignoring region with unsupported extent: ";
        r12.append(r13);
        r12.append(r1);
        r12 = r12.toString();
        android.util.Log.w(r3, r12);
        return r0;
    L_0x00d8:
        r12 = "Ignoring region without an extent";
        android.util.Log.w(r3, r12);
        return r0;
    L_0x00de:
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r13 = "Ignoring region with malformed origin: ";
        r12.append(r13);
        r12.append(r1);
        r12 = r12.toString();
        android.util.Log.w(r3, r12);
        return r0;
    L_0x00f3:
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r13 = "Ignoring region with unsupported origin: ";
        r12.append(r13);
        r12.append(r1);
        r12 = r12.toString();
        android.util.Log.w(r3, r12);
        return r0;
    L_0x0108:
        r12 = "Ignoring region without an origin";
        android.util.Log.w(r3, r12);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.ttml.TtmlDecoder.parseRegionAttributes(org.xmlpull.v1.XmlPullParser, com.google.android.exoplayer2.text.ttml.TtmlDecoder$CellResolution):com.google.android.exoplayer2.text.ttml.TtmlRegion");
    }

    private String[] parseStyleIds(String str) {
        str = str.trim();
        return str.isEmpty() ? new String[null] : Util.split(str, "\\s+");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.google.android.exoplayer2.text.ttml.TtmlStyle parseStyleAttributes(org.xmlpull.v1.XmlPullParser r12, com.google.android.exoplayer2.text.ttml.TtmlStyle r13) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r11 = this;
        r0 = r12.getAttributeCount();
        r1 = 0;
        r2 = r13;
        r13 = 0;
    L_0x0007:
        if (r13 >= r0) goto L_0x020c;
    L_0x0009:
        r3 = r12.getAttributeValue(r13);
        r4 = r12.getAttributeName(r13);
        r5 = r4.hashCode();
        r6 = 4;
        r7 = -1;
        r8 = 2;
        r9 = 3;
        r10 = 1;
        switch(r5) {
            case -1550943582: goto L_0x006f;
            case -1224696685: goto L_0x0065;
            case -1065511464: goto L_0x005b;
            case -879295043: goto L_0x0050;
            case -734428249: goto L_0x0046;
            case 3355: goto L_0x003c;
            case 94842723: goto L_0x0032;
            case 365601008: goto L_0x0028;
            case 1287124693: goto L_0x001e;
            default: goto L_0x001d;
        };
    L_0x001d:
        goto L_0x0079;
    L_0x001e:
        r5 = "backgroundColor";
        r4 = r4.equals(r5);
        if (r4 == 0) goto L_0x0079;
    L_0x0026:
        r4 = 1;
        goto L_0x007a;
    L_0x0028:
        r5 = "fontSize";
        r4 = r4.equals(r5);
        if (r4 == 0) goto L_0x0079;
    L_0x0030:
        r4 = 4;
        goto L_0x007a;
    L_0x0032:
        r5 = "color";
        r4 = r4.equals(r5);
        if (r4 == 0) goto L_0x0079;
    L_0x003a:
        r4 = 2;
        goto L_0x007a;
    L_0x003c:
        r5 = "id";
        r4 = r4.equals(r5);
        if (r4 == 0) goto L_0x0079;
    L_0x0044:
        r4 = 0;
        goto L_0x007a;
    L_0x0046:
        r5 = "fontWeight";
        r4 = r4.equals(r5);
        if (r4 == 0) goto L_0x0079;
    L_0x004e:
        r4 = 5;
        goto L_0x007a;
    L_0x0050:
        r5 = "textDecoration";
        r4 = r4.equals(r5);
        if (r4 == 0) goto L_0x0079;
    L_0x0058:
        r4 = 8;
        goto L_0x007a;
    L_0x005b:
        r5 = "textAlign";
        r4 = r4.equals(r5);
        if (r4 == 0) goto L_0x0079;
    L_0x0063:
        r4 = 7;
        goto L_0x007a;
    L_0x0065:
        r5 = "fontFamily";
        r4 = r4.equals(r5);
        if (r4 == 0) goto L_0x0079;
    L_0x006d:
        r4 = 3;
        goto L_0x007a;
    L_0x006f:
        r5 = "fontStyle";
        r4 = r4.equals(r5);
        if (r4 == 0) goto L_0x0079;
    L_0x0077:
        r4 = 6;
        goto L_0x007a;
    L_0x0079:
        r4 = -1;
    L_0x007a:
        r5 = "TtmlDecoder";
        switch(r4) {
            case 0: goto L_0x01f4;
            case 1: goto L_0x01d3;
            case 2: goto L_0x01b2;
            case 3: goto L_0x01a9;
            case 4: goto L_0x018b;
            case 5: goto L_0x017b;
            case 6: goto L_0x016b;
            case 7: goto L_0x00e6;
            case 8: goto L_0x0081;
            default: goto L_0x007f;
        };
    L_0x007f:
        goto L_0x0208;
    L_0x0081:
        r3 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r3);
        r4 = r3.hashCode();
        switch(r4) {
            case -1461280213: goto L_0x00ab;
            case -1026963764: goto L_0x00a1;
            case 913457136: goto L_0x0097;
            case 1679736913: goto L_0x008d;
            default: goto L_0x008c;
        };
    L_0x008c:
        goto L_0x00b4;
    L_0x008d:
        r4 = "linethrough";
        r3 = r3.equals(r4);
        if (r3 == 0) goto L_0x00b4;
    L_0x0095:
        r7 = 0;
        goto L_0x00b4;
    L_0x0097:
        r4 = "nolinethrough";
        r3 = r3.equals(r4);
        if (r3 == 0) goto L_0x00b4;
    L_0x009f:
        r7 = 1;
        goto L_0x00b4;
    L_0x00a1:
        r4 = "underline";
        r3 = r3.equals(r4);
        if (r3 == 0) goto L_0x00b4;
    L_0x00a9:
        r7 = 2;
        goto L_0x00b4;
    L_0x00ab:
        r4 = "nounderline";
        r3 = r3.equals(r4);
        if (r3 == 0) goto L_0x00b4;
    L_0x00b3:
        r7 = 3;
    L_0x00b4:
        if (r7 == 0) goto L_0x00dc;
    L_0x00b6:
        if (r7 == r10) goto L_0x00d2;
    L_0x00b8:
        if (r7 == r8) goto L_0x00c8;
    L_0x00ba:
        if (r7 == r9) goto L_0x00be;
    L_0x00bc:
        goto L_0x0208;
    L_0x00be:
        r2 = r11.createIfNull(r2);
        r2 = r2.setUnderline(r1);
        goto L_0x0208;
    L_0x00c8:
        r2 = r11.createIfNull(r2);
        r2 = r2.setUnderline(r10);
        goto L_0x0208;
    L_0x00d2:
        r2 = r11.createIfNull(r2);
        r2 = r2.setLinethrough(r1);
        goto L_0x0208;
    L_0x00dc:
        r2 = r11.createIfNull(r2);
        r2 = r2.setLinethrough(r10);
        goto L_0x0208;
    L_0x00e6:
        r3 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r3);
        r4 = r3.hashCode();
        switch(r4) {
            case -1364013995: goto L_0x011a;
            case 100571: goto L_0x0110;
            case 3317767: goto L_0x0106;
            case 108511772: goto L_0x00fc;
            case 109757538: goto L_0x00f2;
            default: goto L_0x00f1;
        };
    L_0x00f1:
        goto L_0x0123;
    L_0x00f2:
        r4 = "start";
        r3 = r3.equals(r4);
        if (r3 == 0) goto L_0x0123;
    L_0x00fa:
        r7 = 1;
        goto L_0x0123;
    L_0x00fc:
        r4 = "right";
        r3 = r3.equals(r4);
        if (r3 == 0) goto L_0x0123;
    L_0x0104:
        r7 = 2;
        goto L_0x0123;
    L_0x0106:
        r4 = "left";
        r3 = r3.equals(r4);
        if (r3 == 0) goto L_0x0123;
    L_0x010e:
        r7 = 0;
        goto L_0x0123;
    L_0x0110:
        r4 = "end";
        r3 = r3.equals(r4);
        if (r3 == 0) goto L_0x0123;
    L_0x0118:
        r7 = 3;
        goto L_0x0123;
    L_0x011a:
        r4 = "center";
        r3 = r3.equals(r4);
        if (r3 == 0) goto L_0x0123;
    L_0x0122:
        r7 = 4;
    L_0x0123:
        if (r7 == 0) goto L_0x015f;
    L_0x0125:
        if (r7 == r10) goto L_0x0153;
    L_0x0127:
        if (r7 == r8) goto L_0x0147;
    L_0x0129:
        if (r7 == r9) goto L_0x013b;
    L_0x012b:
        if (r7 == r6) goto L_0x012f;
    L_0x012d:
        goto L_0x0208;
    L_0x012f:
        r2 = r11.createIfNull(r2);
        r3 = android.text.Layout.Alignment.ALIGN_CENTER;
        r2 = r2.setTextAlign(r3);
        goto L_0x0208;
    L_0x013b:
        r2 = r11.createIfNull(r2);
        r3 = android.text.Layout.Alignment.ALIGN_OPPOSITE;
        r2 = r2.setTextAlign(r3);
        goto L_0x0208;
    L_0x0147:
        r2 = r11.createIfNull(r2);
        r3 = android.text.Layout.Alignment.ALIGN_OPPOSITE;
        r2 = r2.setTextAlign(r3);
        goto L_0x0208;
    L_0x0153:
        r2 = r11.createIfNull(r2);
        r3 = android.text.Layout.Alignment.ALIGN_NORMAL;
        r2 = r2.setTextAlign(r3);
        goto L_0x0208;
    L_0x015f:
        r2 = r11.createIfNull(r2);
        r3 = android.text.Layout.Alignment.ALIGN_NORMAL;
        r2 = r2.setTextAlign(r3);
        goto L_0x0208;
    L_0x016b:
        r2 = r11.createIfNull(r2);
        r4 = "italic";
        r3 = r4.equalsIgnoreCase(r3);
        r2 = r2.setItalic(r3);
        goto L_0x0208;
    L_0x017b:
        r2 = r11.createIfNull(r2);
        r4 = "bold";
        r3 = r4.equalsIgnoreCase(r3);
        r2 = r2.setBold(r3);
        goto L_0x0208;
    L_0x018b:
        r2 = r11.createIfNull(r2);	 Catch:{ SubtitleDecoderException -> 0x0194 }
        parseFontSize(r3, r2);	 Catch:{ SubtitleDecoderException -> 0x0194 }
        goto L_0x0208;
    L_0x0194:
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r6 = "Failed parsing fontSize value: ";
        r4.append(r6);
        r4.append(r3);
        r3 = r4.toString();
        android.util.Log.w(r5, r3);
        goto L_0x0208;
    L_0x01a9:
        r2 = r11.createIfNull(r2);
        r2 = r2.setFontFamily(r3);
        goto L_0x0208;
    L_0x01b2:
        r2 = r11.createIfNull(r2);
        r4 = com.google.android.exoplayer2.util.ColorParser.parseTtmlColor(r3);	 Catch:{ IllegalArgumentException -> 0x01be }
        r2.setFontColor(r4);	 Catch:{ IllegalArgumentException -> 0x01be }
        goto L_0x0208;
    L_0x01be:
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r6 = "Failed parsing color value: ";
        r4.append(r6);
        r4.append(r3);
        r3 = r4.toString();
        android.util.Log.w(r5, r3);
        goto L_0x0208;
    L_0x01d3:
        r2 = r11.createIfNull(r2);
        r4 = com.google.android.exoplayer2.util.ColorParser.parseTtmlColor(r3);	 Catch:{ IllegalArgumentException -> 0x01df }
        r2.setBackgroundColor(r4);	 Catch:{ IllegalArgumentException -> 0x01df }
        goto L_0x0208;
    L_0x01df:
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r6 = "Failed parsing background value: ";
        r4.append(r6);
        r4.append(r3);
        r3 = r4.toString();
        android.util.Log.w(r5, r3);
        goto L_0x0208;
    L_0x01f4:
        r4 = r12.getName();
        r5 = "style";
        r4 = r5.equals(r4);
        if (r4 == 0) goto L_0x0208;
    L_0x0200:
        r2 = r11.createIfNull(r2);
        r2 = r2.setId(r3);
    L_0x0208:
        r13 = r13 + 1;
        goto L_0x0007;
    L_0x020c:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.ttml.TtmlDecoder.parseStyleAttributes(org.xmlpull.v1.XmlPullParser, com.google.android.exoplayer2.text.ttml.TtmlStyle):com.google.android.exoplayer2.text.ttml.TtmlStyle");
    }

    private TtmlStyle createIfNull(TtmlStyle ttmlStyle) {
        return ttmlStyle == null ? new TtmlStyle() : ttmlStyle;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.google.android.exoplayer2.text.ttml.TtmlNode parseNode(org.xmlpull.v1.XmlPullParser r20, com.google.android.exoplayer2.text.ttml.TtmlNode r21, java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlRegion> r22, com.google.android.exoplayer2.text.ttml.TtmlDecoder$FrameAndTickRate r23) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
        /*
        r19 = this;
        r0 = r19;
        r1 = r20;
        r2 = r21;
        r3 = r23;
        r4 = r20.getAttributeCount();
        r5 = 0;
        r11 = r0.parseStyleAttributes(r1, r5);
        r9 = "";
        r17 = r5;
        r16 = r9;
        r5 = 0;
        r9 = -9223372036854775807; // 0x8000000000000001 float:1.4E-45 double:-4.9E-324;
        r12 = -9223372036854775807; // 0x8000000000000001 float:1.4E-45 double:-4.9E-324;
        r14 = -9223372036854775807; // 0x8000000000000001 float:1.4E-45 double:-4.9E-324;
    L_0x0027:
        if (r5 >= r4) goto L_0x00af;
    L_0x0029:
        r6 = r1.getAttributeName(r5);
        r7 = r1.getAttributeValue(r5);
        r18 = r6.hashCode();
        switch(r18) {
            case -934795532: goto L_0x0061;
            case 99841: goto L_0x0057;
            case 100571: goto L_0x004d;
            case 93616297: goto L_0x0043;
            case 109780401: goto L_0x0039;
            default: goto L_0x0038;
        };
    L_0x0038:
        goto L_0x006b;
    L_0x0039:
        r8 = "style";
        r6 = r6.equals(r8);
        if (r6 == 0) goto L_0x006b;
    L_0x0041:
        r6 = 3;
        goto L_0x006c;
    L_0x0043:
        r8 = "begin";
        r6 = r6.equals(r8);
        if (r6 == 0) goto L_0x006b;
    L_0x004b:
        r6 = 0;
        goto L_0x006c;
    L_0x004d:
        r8 = "end";
        r6 = r6.equals(r8);
        if (r6 == 0) goto L_0x006b;
    L_0x0055:
        r6 = 1;
        goto L_0x006c;
    L_0x0057:
        r8 = "dur";
        r6 = r6.equals(r8);
        if (r6 == 0) goto L_0x006b;
    L_0x005f:
        r6 = 2;
        goto L_0x006c;
    L_0x0061:
        r8 = "region";
        r6 = r6.equals(r8);
        if (r6 == 0) goto L_0x006b;
    L_0x0069:
        r6 = 4;
        goto L_0x006c;
    L_0x006b:
        r6 = -1;
    L_0x006c:
        if (r6 == 0) goto L_0x00a4;
    L_0x006e:
        r8 = 1;
        if (r6 == r8) goto L_0x009c;
    L_0x0071:
        r8 = 2;
        if (r6 == r8) goto L_0x0094;
    L_0x0074:
        r8 = 3;
        if (r6 == r8) goto L_0x0088;
    L_0x0077:
        r8 = 4;
        if (r6 == r8) goto L_0x007d;
    L_0x007a:
        r6 = r22;
        goto L_0x00ab;
    L_0x007d:
        r6 = r22;
        r8 = r6.containsKey(r7);
        if (r8 == 0) goto L_0x00ab;
    L_0x0085:
        r16 = r7;
        goto L_0x00ab;
    L_0x0088:
        r6 = r22;
        r7 = r0.parseStyleIds(r7);
        r8 = r7.length;
        if (r8 <= 0) goto L_0x00ab;
    L_0x0091:
        r17 = r7;
        goto L_0x00ab;
    L_0x0094:
        r6 = r22;
        r7 = parseTimeExpression(r7, r3);
        r14 = r7;
        goto L_0x00ab;
    L_0x009c:
        r6 = r22;
        r7 = parseTimeExpression(r7, r3);
        r12 = r7;
        goto L_0x00ab;
    L_0x00a4:
        r6 = r22;
        r7 = parseTimeExpression(r7, r3);
        r9 = r7;
    L_0x00ab:
        r5 = r5 + 1;
        goto L_0x0027;
    L_0x00af:
        if (r2 == 0) goto L_0x00c9;
    L_0x00b1:
        r3 = r2.startTimeUs;
        r5 = -9223372036854775807; // 0x8000000000000001 float:1.4E-45 double:-4.9E-324;
        r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1));
        if (r7 == 0) goto L_0x00ce;
    L_0x00bc:
        r7 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1));
        if (r7 == 0) goto L_0x00c1;
    L_0x00c0:
        r9 = r9 + r3;
    L_0x00c1:
        r3 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1));
        if (r3 == 0) goto L_0x00ce;
    L_0x00c5:
        r3 = r2.startTimeUs;
        r12 = r12 + r3;
        goto L_0x00ce;
    L_0x00c9:
        r5 = -9223372036854775807; // 0x8000000000000001 float:1.4E-45 double:-4.9E-324;
    L_0x00ce:
        r7 = r9;
        r3 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1));
        if (r3 != 0) goto L_0x00e4;
    L_0x00d3:
        r3 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1));
        if (r3 == 0) goto L_0x00da;
    L_0x00d7:
        r14 = r14 + r7;
        r9 = r14;
        goto L_0x00e5;
    L_0x00da:
        if (r2 == 0) goto L_0x00e4;
    L_0x00dc:
        r2 = r2.endTimeUs;
        r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1));
        if (r4 == 0) goto L_0x00e4;
    L_0x00e2:
        r9 = r2;
        goto L_0x00e5;
    L_0x00e4:
        r9 = r12;
    L_0x00e5:
        r6 = r20.getName();
        r12 = r17;
        r13 = r16;
        r1 = com.google.android.exoplayer2.text.ttml.TtmlNode.buildNode(r6, r7, r9, r11, r12, r13);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.ttml.TtmlDecoder.parseNode(org.xmlpull.v1.XmlPullParser, com.google.android.exoplayer2.text.ttml.TtmlNode, java.util.Map, com.google.android.exoplayer2.text.ttml.TtmlDecoder$FrameAndTickRate):com.google.android.exoplayer2.text.ttml.TtmlNode");
    }

    private static boolean isSupportedTag(String str) {
        if (!(str.equals(TtmlNode.TAG_TT) || str.equals(TtmlNode.TAG_HEAD) || str.equals(TtmlNode.TAG_BODY) || str.equals(TtmlNode.TAG_DIV) || str.equals("p") || str.equals(TtmlNode.TAG_SPAN) || str.equals(TtmlNode.TAG_BR) || str.equals("style") || str.equals(TtmlNode.TAG_STYLING) || str.equals(TtmlNode.TAG_LAYOUT) || str.equals("region") || str.equals(TtmlNode.TAG_METADATA) || str.equals(TtmlNode.TAG_SMPTE_IMAGE) || str.equals(TtmlNode.TAG_SMPTE_DATA))) {
            if (str.equals(TtmlNode.TAG_SMPTE_INFORMATION) == null) {
                return null;
            }
        }
        return true;
    }

    private static void parseFontSize(String str, TtmlStyle ttmlStyle) throws SubtitleDecoderException {
        Matcher matcher;
        String[] split = Util.split(str, "\\s+");
        if (split.length == 1) {
            matcher = FONT_SIZE.matcher(str);
        } else if (split.length == 2) {
            matcher = FONT_SIZE.matcher(split[1]);
            Log.w(TAG, "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            ttmlStyle = new StringBuilder();
            ttmlStyle.append("Invalid number of entries for fontSize: ");
            ttmlStyle.append(split.length);
            ttmlStyle.append(".");
            throw new SubtitleDecoderException(ttmlStyle.toString());
        }
        String str2 = "'.";
        if (matcher.matches()) {
            String group = matcher.group(3);
            Object obj = -1;
            int hashCode = group.hashCode();
            if (hashCode != 37) {
                if (hashCode != 3240) {
                    if (hashCode == 3592) {
                        if (group.equals("px")) {
                            obj = null;
                        }
                    }
                } else if (group.equals("em")) {
                    obj = 1;
                }
            } else if (group.equals("%")) {
                obj = 2;
            }
            if (obj == null) {
                ttmlStyle.setFontSizeUnit(1);
            } else if (obj == 1) {
                ttmlStyle.setFontSizeUnit(2);
            } else if (obj == 2) {
                ttmlStyle.setFontSizeUnit(3);
            } else {
                ttmlStyle = new StringBuilder();
                ttmlStyle.append("Invalid unit for fontSize: '");
                ttmlStyle.append(group);
                ttmlStyle.append(str2);
                throw new SubtitleDecoderException(ttmlStyle.toString());
            }
            ttmlStyle.setFontSize(Float.valueOf(matcher.group(1)).floatValue());
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid expression for fontSize: '");
        stringBuilder.append(str);
        stringBuilder.append(str2);
        throw new SubtitleDecoderException(stringBuilder.toString());
    }

    private static long parseTimeExpression(String str, TtmlDecoder$FrameAndTickRate ttmlDecoder$FrameAndTickRate) throws SubtitleDecoderException {
        Matcher matcher = CLOCK_TIME.matcher(str);
        if (matcher.matches()) {
            double parseLong = (double) (Long.parseLong(matcher.group(1)) * 3600);
            double parseLong2 = (double) (Long.parseLong(matcher.group(2)) * 60);
            Double.isNaN(parseLong);
            Double.isNaN(parseLong2);
            parseLong += parseLong2;
            double parseLong3 = (double) Long.parseLong(matcher.group(3));
            Double.isNaN(parseLong3);
            parseLong += parseLong3;
            str = matcher.group(4);
            double d = 0.0d;
            parseLong += str != null ? Double.parseDouble(str) : 0.0d;
            str = matcher.group(5);
            parseLong += str != null ? (double) (((float) Long.parseLong(str)) / ttmlDecoder$FrameAndTickRate.effectiveFrameRate) : 0.0d;
            str = matcher.group(6);
            if (str != null) {
                double parseLong4 = (double) Long.parseLong(str);
                double d2 = (double) ttmlDecoder$FrameAndTickRate.subFrameRate;
                Double.isNaN(parseLong4);
                Double.isNaN(d2);
                parseLong4 /= d2;
                str = (double) ttmlDecoder$FrameAndTickRate.effectiveFrameRate;
                Double.isNaN(str);
                d = parseLong4 / str;
            }
            return (long) ((parseLong + d) * 1000000.0d);
        }
        matcher = OFFSET_TIME.matcher(str);
        if (matcher.matches()) {
            double parseDouble = Double.parseDouble(matcher.group(1));
            str = matcher.group(2);
            int hashCode = str.hashCode();
            if (hashCode != 102) {
                if (hashCode != 104) {
                    if (hashCode != 109) {
                        if (hashCode != 3494) {
                            if (hashCode != 115) {
                                if (hashCode == 116) {
                                    if (str.equals("t") != null) {
                                        str = 5;
                                        if (str != null) {
                                            str = 0;
                                        } else if (str != 1) {
                                            if (str != 2) {
                                                if (str != 3) {
                                                    str = 0;
                                                } else if (str != 4) {
                                                    str = (double) ttmlDecoder$FrameAndTickRate.effectiveFrameRate;
                                                    Double.isNaN(str);
                                                } else if (str != 5) {
                                                    str = (double) ttmlDecoder$FrameAndTickRate.tickRate;
                                                    Double.isNaN(str);
                                                }
                                                parseDouble /= str;
                                            }
                                            return (long) (parseDouble * 1000000.0d);
                                        } else {
                                            str = 0;
                                        }
                                        parseDouble *= str;
                                        return (long) (parseDouble * 1000000.0d);
                                    }
                                }
                            } else if (str.equals("s") != null) {
                                str = 2;
                                if (str != null) {
                                    str = 0;
                                } else if (str != 1) {
                                    str = 0;
                                } else {
                                    if (str != 2) {
                                        if (str != 3) {
                                            str = 0;
                                        } else if (str != 4) {
                                            str = (double) ttmlDecoder$FrameAndTickRate.effectiveFrameRate;
                                            Double.isNaN(str);
                                        } else if (str != 5) {
                                            str = (double) ttmlDecoder$FrameAndTickRate.tickRate;
                                            Double.isNaN(str);
                                        }
                                        parseDouble /= str;
                                    }
                                    return (long) (parseDouble * 1000000.0d);
                                }
                                parseDouble *= str;
                                return (long) (parseDouble * 1000000.0d);
                            }
                        } else if (str.equals("ms") != null) {
                            str = 3;
                            if (str != null) {
                                str = 0;
                            } else if (str != 1) {
                                if (str != 2) {
                                    if (str != 3) {
                                        str = 0;
                                    } else if (str != 4) {
                                        str = (double) ttmlDecoder$FrameAndTickRate.effectiveFrameRate;
                                        Double.isNaN(str);
                                    } else if (str != 5) {
                                        str = (double) ttmlDecoder$FrameAndTickRate.tickRate;
                                        Double.isNaN(str);
                                    }
                                    parseDouble /= str;
                                }
                                return (long) (parseDouble * 1000000.0d);
                            } else {
                                str = 0;
                            }
                            parseDouble *= str;
                            return (long) (parseDouble * 1000000.0d);
                        }
                    } else if (str.equals(MessageElement.XPATH_PREFIX) != null) {
                        str = true;
                        if (str != null) {
                            str = 0;
                        } else if (str != 1) {
                            str = 0;
                        } else {
                            if (str != 2) {
                                if (str != 3) {
                                    str = 0;
                                } else if (str != 4) {
                                    str = (double) ttmlDecoder$FrameAndTickRate.effectiveFrameRate;
                                    Double.isNaN(str);
                                } else if (str != 5) {
                                    str = (double) ttmlDecoder$FrameAndTickRate.tickRate;
                                    Double.isNaN(str);
                                }
                                parseDouble /= str;
                            }
                            return (long) (parseDouble * 1000000.0d);
                        }
                        parseDouble *= str;
                        return (long) (parseDouble * 1000000.0d);
                    }
                } else if (str.equals(XHTMLElement.XPATH_PREFIX) != null) {
                    str = null;
                    if (str != null) {
                        str = 0;
                    } else if (str != 1) {
                        if (str != 2) {
                            if (str != 3) {
                                str = 0;
                            } else if (str != 4) {
                                str = (double) ttmlDecoder$FrameAndTickRate.effectiveFrameRate;
                                Double.isNaN(str);
                            } else if (str != 5) {
                                str = (double) ttmlDecoder$FrameAndTickRate.tickRate;
                                Double.isNaN(str);
                            }
                            parseDouble /= str;
                        }
                        return (long) (parseDouble * 1000000.0d);
                    } else {
                        str = 0;
                    }
                    parseDouble *= str;
                    return (long) (parseDouble * 1000000.0d);
                }
            } else if (str.equals("f") != null) {
                str = 4;
                if (str != null) {
                    str = 0;
                } else if (str != 1) {
                    str = 0;
                } else {
                    if (str != 2) {
                        if (str != 3) {
                            str = 0;
                        } else if (str != 4) {
                            str = (double) ttmlDecoder$FrameAndTickRate.effectiveFrameRate;
                            Double.isNaN(str);
                        } else if (str != 5) {
                            str = (double) ttmlDecoder$FrameAndTickRate.tickRate;
                            Double.isNaN(str);
                        }
                        parseDouble /= str;
                    }
                    return (long) (parseDouble * 1000000.0d);
                }
                parseDouble *= str;
                return (long) (parseDouble * 1000000.0d);
            }
            str = -1;
            if (str != null) {
                str = 0;
            } else if (str != 1) {
                if (str != 2) {
                    if (str != 3) {
                        str = 0;
                    } else if (str != 4) {
                        str = (double) ttmlDecoder$FrameAndTickRate.effectiveFrameRate;
                        Double.isNaN(str);
                    } else if (str != 5) {
                        str = (double) ttmlDecoder$FrameAndTickRate.tickRate;
                        Double.isNaN(str);
                    }
                    parseDouble /= str;
                }
                return (long) (parseDouble * 1000000.0d);
            } else {
                str = 0;
            }
            parseDouble *= str;
            return (long) (parseDouble * 1000000.0d);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Malformed time expression: ");
        stringBuilder.append(str);
        throw new SubtitleDecoderException(stringBuilder.toString());
    }
}
