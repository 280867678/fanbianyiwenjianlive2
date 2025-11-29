package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ColorParser;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.XmlPullParserUtil;
import com.google.common.base.Ascii;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes.dex */
public final class TtmlDecoder extends SimpleSubtitleDecoder {

    /* renamed from: o */
    public static final Pattern f18290o = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: p */
    public static final Pattern f18291p = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: q */
    public static final Pattern f18292q = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: r */
    public static final Pattern f18293r = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: s */
    public static final Pattern f18294s = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: t */
    public static final Pattern f18295t = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* renamed from: u */
    public static final Pattern f18296u = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: v */
    public static final FrameAndTickRate f18297v = new FrameAndTickRate(30.0f, 1, 1);

    /* renamed from: w */
    public static final CellResolution f18298w = new CellResolution(32, 15);

    /* renamed from: x */
    public final XmlPullParserFactory f18299x;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class CellResolution {

        /* renamed from: a */
        public final int f18300a;

        /* renamed from: b */
        public final int f18301b;

        public CellResolution(int i, int i2) {
            this.f18300a = i;
            this.f18301b = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class FrameAndTickRate {

        /* renamed from: a */
        public final float f18302a;

        /* renamed from: b */
        public final int f18303b;

        /* renamed from: c */
        public final int f18304c;

        public FrameAndTickRate(float f, int i, int i2) {
            this.f18302a = f;
            this.f18303b = i;
            this.f18304c = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class TtsExtent {

        /* renamed from: a */
        public final int f18305a;

        /* renamed from: b */
        public final int f18306b;

        public TtsExtent(int i, int i2) {
            this.f18305a = i;
            this.f18306b = i2;
        }
    }

    public TtmlDecoder() {
        super("TtmlDecoder");
        try {
            this.f18299x = XmlPullParserFactory.newInstance();
            this.f18299x.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    @Nullable
    /* renamed from: b */
    public static TtsExtent m26769b(XmlPullParser xmlPullParser) {
        String a = XmlPullParserUtil.m25259a(xmlPullParser, "extent");
        if (a == null) {
            return null;
        }
        Matcher matcher = f18295t.matcher(a);
        if (!matcher.matches()) {
            String valueOf = String.valueOf(a);
            Log.m25592d("TtmlDecoder", valueOf.length() != 0 ? "Ignoring non-pixel tts extent: ".concat(valueOf) : new String("Ignoring non-pixel tts extent: "));
            return null;
        }
        try {
            String group = matcher.group(1);
            Assertions.m25717a(group);
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            Assertions.m25717a(group2);
            return new TtsExtent(parseInt, Integer.parseInt(group2));
        } catch (NumberFormatException unused) {
            String valueOf2 = String.valueOf(a);
            Log.m25592d("TtmlDecoder", valueOf2.length() != 0 ? "Ignoring malformed tts extent: ".concat(valueOf2) : new String("Ignoring malformed tts extent: "));
            return null;
        }
    }

    /* renamed from: c */
    public static float m26768c(String str) {
        Matcher matcher = f18293r.matcher(str);
        if (!matcher.matches()) {
            String valueOf = String.valueOf(str);
            Log.m25592d("TtmlDecoder", valueOf.length() != 0 ? "Invalid value for shear: ".concat(valueOf) : new String("Invalid value for shear: "));
            return Float.MAX_VALUE;
        }
        try {
            String group = matcher.group(1);
            Assertions.m25717a(group);
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(group)));
        } catch (NumberFormatException e) {
            String valueOf2 = String.valueOf(str);
            Log.m25595b("TtmlDecoder", valueOf2.length() != 0 ? "Failed to parse shear: ".concat(valueOf2) : new String("Failed to parse shear: "), e);
            return Float.MAX_VALUE;
        }
    }

    /* renamed from: d */
    public static String[] m26767d(String str) {
        String trim = str.trim();
        return trim.isEmpty() ? new String[0] : Util.m25330a(trim, "\\s+");
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* renamed from: a */
    public Subtitle mo26623a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        TtsExtent ttsExtent;
        CellResolution cellResolution;
        FrameAndTickRate frameAndTickRate;
        FrameAndTickRate frameAndTickRate2;
        try {
            XmlPullParser newPullParser = this.f18299x.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new TtmlRegion(""));
            TtsExtent ttsExtent2 = null;
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            FrameAndTickRate frameAndTickRate3 = f18297v;
            CellResolution cellResolution2 = f18298w;
            TtmlSubtitle ttmlSubtitle = null;
            int i2 = 0;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                TtmlNode ttmlNode = (TtmlNode) arrayDeque.peek();
                if (i2 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            FrameAndTickRate a = m26777a(newPullParser);
                            cellResolution = m26776a(newPullParser, f18298w);
                            ttsExtent = m26769b(newPullParser);
                            frameAndTickRate2 = a;
                        } else {
                            ttsExtent = ttsExtent2;
                            frameAndTickRate2 = frameAndTickRate3;
                            cellResolution = cellResolution2;
                        }
                        if (!m26780a(name)) {
                            String valueOf = String.valueOf(newPullParser.getName());
                            Log.m25593c("TtmlDecoder", valueOf.length() != 0 ? "Ignoring unsupported tag: ".concat(valueOf) : new String("Ignoring unsupported tag: "));
                            i2++;
                            frameAndTickRate = frameAndTickRate2;
                        } else if ("head".equals(name)) {
                            frameAndTickRate = frameAndTickRate2;
                            m26771a(newPullParser, hashMap, cellResolution, ttsExtent, hashMap2, hashMap3);
                        } else {
                            frameAndTickRate = frameAndTickRate2;
                            try {
                                TtmlNode a2 = m26774a(newPullParser, ttmlNode, hashMap2, frameAndTickRate);
                                arrayDeque.push(a2);
                                if (ttmlNode != null) {
                                    ttmlNode.m26758a(a2);
                                }
                            } catch (SubtitleDecoderException e) {
                                Log.m25595b("TtmlDecoder", "Suppressing parser error", e);
                                i2++;
                            }
                        }
                    } else {
                        if (eventType == 4) {
                            Assertions.m25717a(ttmlNode);
                            ttmlNode.m26758a(TtmlNode.m26757a(newPullParser.getText()));
                        } else if (eventType == 3) {
                            if (newPullParser.getName().equals("tt")) {
                                TtmlNode ttmlNode2 = (TtmlNode) arrayDeque.peek();
                                Assertions.m25717a(ttmlNode2);
                                ttmlSubtitle = new TtmlSubtitle(ttmlNode2, hashMap, hashMap2, hashMap3);
                            }
                            arrayDeque.pop();
                        }
                        ttsExtent = ttsExtent2;
                        frameAndTickRate = frameAndTickRate3;
                        cellResolution = cellResolution2;
                    }
                    frameAndTickRate3 = frameAndTickRate;
                    cellResolution2 = cellResolution;
                    ttsExtent2 = ttsExtent;
                } else if (eventType == 2) {
                    i2++;
                } else if (eventType == 3) {
                    i2--;
                }
                newPullParser.next();
            }
            if (ttmlSubtitle != null) {
                return ttmlSubtitle;
            }
            throw new SubtitleDecoderException("No TTML subtitles found");
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new SubtitleDecoderException("Unable to decode source", e3);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Nullable
    /* renamed from: b */
    public static Layout.Alignment m26770b(String str) {
        char c;
        String a = Ascii.m19140a(str);
        switch (a.hashCode()) {
            case -1364013995:
                if (a.equals("center")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 100571:
                if (a.equals("end")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 3317767:
                if (a.equals("left")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 108511772:
                if (a.equals("right")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 109757538:
                if (a.equals("start")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0 || c == 1) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (c == 2 || c == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        if (c != 4) {
            return null;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    /* renamed from: a */
    public static FrameAndTickRate m26777a(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        float f = 1.0f;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] a = Util.m25330a(attributeValue2, " ");
            if (a.length == 2) {
                f = Integer.parseInt(a[0]) / Integer.parseInt(a[1]);
            } else {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
        }
        int i = f18297v.f18303b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i = Integer.parseInt(attributeValue3);
        }
        int i2 = f18297v.f18304c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i2 = Integer.parseInt(attributeValue4);
        }
        return new FrameAndTickRate(parseInt * f, i, i2);
    }

    /* renamed from: a */
    public static CellResolution m26776a(XmlPullParser xmlPullParser, CellResolution cellResolution) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return cellResolution;
        }
        Matcher matcher = f18296u.matcher(attributeValue);
        if (!matcher.matches()) {
            String valueOf = String.valueOf(attributeValue);
            Log.m25592d("TtmlDecoder", valueOf.length() != 0 ? "Ignoring malformed cell resolution: ".concat(valueOf) : new String("Ignoring malformed cell resolution: "));
            return cellResolution;
        }
        try {
            String group = matcher.group(1);
            Assertions.m25717a(group);
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            Assertions.m25717a(group2);
            int parseInt2 = Integer.parseInt(group2);
            if (parseInt != 0 && parseInt2 != 0) {
                return new CellResolution(parseInt, parseInt2);
            }
            StringBuilder sb = new StringBuilder(47);
            sb.append("Invalid cell resolution ");
            sb.append(parseInt);
            sb.append(" ");
            sb.append(parseInt2);
            throw new SubtitleDecoderException(sb.toString());
        } catch (NumberFormatException unused) {
            String valueOf2 = String.valueOf(attributeValue);
            Log.m25592d("TtmlDecoder", valueOf2.length() != 0 ? "Ignoring malformed cell resolution: ".concat(valueOf2) : new String("Ignoring malformed cell resolution: "));
            return cellResolution;
        }
    }

    /* renamed from: a */
    public static Map<String, TtmlStyle> m26771a(XmlPullParser xmlPullParser, Map<String, TtmlStyle> map, CellResolution cellResolution, @Nullable TtsExtent ttsExtent, Map<String, TtmlRegion> map2, Map<String, String> map3) throws IOException, XmlPullParserException {
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m25255d(xmlPullParser, "style")) {
                String a = XmlPullParserUtil.m25259a(xmlPullParser, "style");
                TtmlStyle a2 = m26773a(xmlPullParser, new TtmlStyle());
                if (a != null) {
                    for (String str : m26767d(a)) {
                        a2.m26739a(map.get(str));
                    }
                }
                String f = a2.m26720f();
                if (f != null) {
                    map.put(f, a2);
                }
            } else if (XmlPullParserUtil.m25255d(xmlPullParser, "region")) {
                TtmlRegion a3 = m26775a(xmlPullParser, cellResolution, ttsExtent);
                if (a3 != null) {
                    map2.put(a3.f18320a, a3);
                }
            } else if (XmlPullParserUtil.m25255d(xmlPullParser, "metadata")) {
                m26772a(xmlPullParser, map3);
            }
        } while (!XmlPullParserUtil.m25256c(xmlPullParser, "head"));
        return map;
    }

    /* renamed from: a */
    public static void m26772a(XmlPullParser xmlPullParser, Map<String, String> map) throws IOException, XmlPullParserException {
        String a;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m25255d(xmlPullParser, "image") && (a = XmlPullParserUtil.m25259a(xmlPullParser, VUserManagerService.ATTR_ID)) != null) {
                map.put(a, xmlPullParser.nextText());
            }
        } while (!XmlPullParserUtil.m25256c(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01d6, code lost:
        if (r2 != 2) goto L90;
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019e  */
    @androidx.annotation.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.text.ttml.TtmlRegion m26775a(org.xmlpull.v1.XmlPullParser r17, com.google.android.exoplayer2.text.ttml.TtmlDecoder.CellResolution r18, @androidx.annotation.Nullable com.google.android.exoplayer2.text.ttml.TtmlDecoder.TtsExtent r19) {
        /*
            Method dump skipped, instructions count: 605
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.ttml.TtmlDecoder.m26775a(org.xmlpull.v1.XmlPullParser, com.google.android.exoplayer2.text.ttml.TtmlDecoder$CellResolution, com.google.android.exoplayer2.text.ttml.TtmlDecoder$TtsExtent):com.google.android.exoplayer2.text.ttml.TtmlRegion");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static TtmlStyle m26773a(XmlPullParser xmlPullParser, TtmlStyle ttmlStyle) {
        char c;
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle ttmlStyle2 = ttmlStyle;
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            char c2 = 65535;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals("fontStyle")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 3355:
                    if (attributeName.equals(VUserManagerService.ATTR_ID)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 109403361:
                    if (attributeName.equals("shear")) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    if ("style".equals(xmlPullParser.getName())) {
                        ttmlStyle2 = m26781a(ttmlStyle2).m26731b(attributeValue);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    ttmlStyle2 = m26781a(ttmlStyle2);
                    try {
                        ttmlStyle2.m26742a(ColorParser.m25691b(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        String valueOf = String.valueOf(attributeValue);
                        Log.m25592d("TtmlDecoder", valueOf.length() != 0 ? "Failed parsing background value: ".concat(valueOf) : new String("Failed parsing background value: "));
                        break;
                    }
                case 2:
                    ttmlStyle2 = m26781a(ttmlStyle2);
                    try {
                        ttmlStyle2.m26733b(ColorParser.m25691b(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused2) {
                        String valueOf2 = String.valueOf(attributeValue);
                        Log.m25592d("TtmlDecoder", valueOf2.length() != 0 ? "Failed parsing color value: ".concat(valueOf2) : new String("Failed parsing color value: "));
                        break;
                    }
                case 3:
                    ttmlStyle2 = m26781a(ttmlStyle2).m26737a(attributeValue);
                    break;
                case 4:
                    try {
                        ttmlStyle2 = m26781a(ttmlStyle2);
                        m26778a(attributeValue, ttmlStyle2);
                        break;
                    } catch (SubtitleDecoderException unused3) {
                        String valueOf3 = String.valueOf(attributeValue);
                        Log.m25592d("TtmlDecoder", valueOf3.length() != 0 ? "Failed parsing fontSize value: ".concat(valueOf3) : new String("Failed parsing fontSize value: "));
                        break;
                    }
                case 5:
                    ttmlStyle2 = m26781a(ttmlStyle2).m26736a("bold".equalsIgnoreCase(attributeValue));
                    break;
                case 6:
                    ttmlStyle2 = m26781a(ttmlStyle2).m26730b("italic".equalsIgnoreCase(attributeValue));
                    break;
                case 7:
                    ttmlStyle2 = m26781a(ttmlStyle2).m26732b(m26770b(attributeValue));
                    break;
                case '\b':
                    ttmlStyle2 = m26781a(ttmlStyle2).m26741a(m26770b(attributeValue));
                    break;
                case '\t':
                    String a = Ascii.m19140a(attributeValue);
                    int hashCode = a.hashCode();
                    if (hashCode != 96673) {
                        if (hashCode == 3387192 && a.equals("none")) {
                            c2 = 0;
                        }
                    } else if (a.equals("all")) {
                        c2 = 1;
                    }
                    if (c2 != 0) {
                        if (c2 != 1) {
                            break;
                        } else {
                            ttmlStyle2 = m26781a(ttmlStyle2).m26724d(true);
                            break;
                        }
                    } else {
                        ttmlStyle2 = m26781a(ttmlStyle2).m26724d(false);
                        break;
                    }
                case '\n':
                    String a2 = Ascii.m19140a(attributeValue);
                    switch (a2.hashCode()) {
                        case -618561360:
                            if (a2.equals("baseContainer")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case -410956671:
                            if (a2.equals("container")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case -250518009:
                            if (a2.equals("delimiter")) {
                                c2 = 5;
                                break;
                            }
                            break;
                        case -136074796:
                            if (a2.equals("textContainer")) {
                                c2 = 4;
                                break;
                            }
                            break;
                        case 3016401:
                            if (a2.equals("base")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case 3556653:
                            if (a2.equals("text")) {
                                c2 = 3;
                                break;
                            }
                            break;
                    }
                    if (c2 != 0) {
                        if (c2 != 1 && c2 != 2) {
                            if (c2 != 3 && c2 != 4) {
                                if (c2 != 5) {
                                    break;
                                } else {
                                    ttmlStyle2 = m26781a(ttmlStyle2).m26722e(4);
                                    break;
                                }
                            } else {
                                ttmlStyle2 = m26781a(ttmlStyle2).m26722e(3);
                                break;
                            }
                        } else {
                            ttmlStyle2 = m26781a(ttmlStyle2).m26722e(2);
                            break;
                        }
                    } else {
                        ttmlStyle2 = m26781a(ttmlStyle2).m26722e(1);
                        break;
                    }
                case 11:
                    String a3 = Ascii.m19140a(attributeValue);
                    int hashCode2 = a3.hashCode();
                    if (hashCode2 != -1392885889) {
                        if (hashCode2 == 92734940 && a3.equals("after")) {
                            c2 = 1;
                        }
                    } else if (a3.equals("before")) {
                        c2 = 0;
                    }
                    if (c2 != 0) {
                        if (c2 != 1) {
                            break;
                        } else {
                            ttmlStyle2 = m26781a(ttmlStyle2).m26725d(2);
                            break;
                        }
                    } else {
                        ttmlStyle2 = m26781a(ttmlStyle2).m26725d(1);
                        break;
                    }
                case '\f':
                    String a4 = Ascii.m19140a(attributeValue);
                    switch (a4.hashCode()) {
                        case -1461280213:
                            if (a4.equals("nounderline")) {
                                c2 = 3;
                                break;
                            }
                            break;
                        case -1026963764:
                            if (a4.equals("underline")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case 913457136:
                            if (a4.equals("nolinethrough")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case 1679736913:
                            if (a4.equals("linethrough")) {
                                c2 = 0;
                                break;
                            }
                            break;
                    }
                    if (c2 != 0) {
                        if (c2 != 1) {
                            if (c2 != 2) {
                                if (c2 != 3) {
                                    break;
                                } else {
                                    ttmlStyle2 = m26781a(ttmlStyle2).m26721e(false);
                                    break;
                                }
                            } else {
                                ttmlStyle2 = m26781a(ttmlStyle2).m26721e(true);
                                break;
                            }
                        } else {
                            ttmlStyle2 = m26781a(ttmlStyle2).m26727c(false);
                            break;
                        }
                    } else {
                        ttmlStyle2 = m26781a(ttmlStyle2).m26727c(true);
                        break;
                    }
                case '\r':
                    ttmlStyle2 = m26781a(ttmlStyle2).m26740a(TextEmphasis.m26782a(attributeValue));
                    break;
                case 14:
                    ttmlStyle2 = m26781a(ttmlStyle2).m26734b(m26768c(attributeValue));
                    break;
            }
        }
        return ttmlStyle2;
    }

    /* renamed from: a */
    public static TtmlStyle m26781a(@Nullable TtmlStyle ttmlStyle) {
        return ttmlStyle == null ? new TtmlStyle() : ttmlStyle;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static TtmlNode m26774a(XmlPullParser xmlPullParser, @Nullable TtmlNode ttmlNode, Map<String, TtmlRegion> map, FrameAndTickRate frameAndTickRate) throws SubtitleDecoderException {
        long j;
        long j2;
        char c;
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle a = m26773a(xmlPullParser, (TtmlStyle) null);
        String str = "";
        String str2 = null;
        String[] strArr = null;
        long j3 = -9223372036854775807L;
        long j4 = -9223372036854775807L;
        long j5 = -9223372036854775807L;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals("region")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 99841:
                    if (attributeName.equals("dur")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 100571:
                    if (attributeName.equals("end")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 93616297:
                    if (attributeName.equals("begin")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 109780401:
                    if (attributeName.equals("style")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1292595405:
                    if (attributeName.equals("backgroundImage")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                j3 = m26779a(attributeValue, frameAndTickRate);
            } else if (c == 1) {
                j4 = m26779a(attributeValue, frameAndTickRate);
            } else if (c == 2) {
                j5 = m26779a(attributeValue, frameAndTickRate);
            } else if (c == 3) {
                String[] d = m26767d(attributeValue);
                if (d.length > 0) {
                    strArr = d;
                }
            } else if (c != 4) {
                if (c == 5 && attributeValue.startsWith("#")) {
                    str2 = attributeValue.substring(1);
                }
            } else if (map.containsKey(attributeValue)) {
                str = attributeValue;
            }
        }
        if (ttmlNode != null) {
            long j6 = ttmlNode.f18310d;
            j = -9223372036854775807L;
            if (j6 != -9223372036854775807L) {
                if (j3 != -9223372036854775807L) {
                    j3 += j6;
                }
                if (j4 != -9223372036854775807L) {
                    j4 += ttmlNode.f18310d;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        long j7 = j3;
        if (j4 == j) {
            if (j5 != j) {
                j2 = j5 + j7;
            } else if (ttmlNode != null) {
                long j8 = ttmlNode.f18311e;
                if (j8 != j) {
                    j2 = j8;
                }
            }
            return TtmlNode.m26756a(xmlPullParser.getName(), j7, j2, a, strArr, str, str2, ttmlNode);
        }
        j2 = j4;
        return TtmlNode.m26756a(xmlPullParser.getName(), j7, j2, a, strArr, str, str2, ttmlNode);
    }

    /* renamed from: a */
    public static boolean m26780a(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    /* renamed from: a */
    public static void m26778a(String str, TtmlStyle ttmlStyle) throws SubtitleDecoderException {
        Matcher matcher;
        String[] a = Util.m25330a(str, "\\s+");
        if (a.length == 1) {
            matcher = f18292q.matcher(str);
        } else if (a.length == 2) {
            matcher = f18292q.matcher(a[1]);
            Log.m25592d("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            int length = a.length;
            StringBuilder sb = new StringBuilder(52);
            sb.append("Invalid number of entries for fontSize: ");
            sb.append(length);
            sb.append(".");
            throw new SubtitleDecoderException(sb.toString());
        }
        if (matcher.matches()) {
            String group = matcher.group(3);
            Assertions.m25717a(group);
            String str2 = group;
            char c = 65535;
            int hashCode = str2.hashCode();
            if (hashCode != 37) {
                if (hashCode != 3240) {
                    if (hashCode == 3592 && str2.equals("px")) {
                        c = 0;
                    }
                } else if (str2.equals("em")) {
                    c = 1;
                }
            } else if (str2.equals("%")) {
                c = 2;
            }
            if (c == 0) {
                ttmlStyle.m26728c(1);
            } else if (c == 1) {
                ttmlStyle.m26728c(2);
            } else if (c == 2) {
                ttmlStyle.m26728c(3);
            } else {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 30);
                sb2.append("Invalid unit for fontSize: '");
                sb2.append(str2);
                sb2.append("'.");
                throw new SubtitleDecoderException(sb2.toString());
            }
            String group2 = matcher.group(1);
            Assertions.m25717a(group2);
            ttmlStyle.m26743a(Float.parseFloat(group2));
            return;
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 36);
        sb3.append("Invalid expression for fontSize: '");
        sb3.append(str);
        sb3.append("'.");
        throw new SubtitleDecoderException(sb3.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0121  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long m26779a(java.lang.String r14, com.google.android.exoplayer2.text.ttml.TtmlDecoder.FrameAndTickRate r15) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.ttml.TtmlDecoder.m26779a(java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlDecoder$FrameAndTickRate):long");
    }
}
