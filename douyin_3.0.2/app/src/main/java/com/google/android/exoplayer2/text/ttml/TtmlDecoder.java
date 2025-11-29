package com.google.android.exoplayer2.text.ttml;

import android.util.Log;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.XmlPullParserUtil;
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

/* renamed from: com.google.android.exoplayer2.text.ttml.a */
/* loaded from: classes.dex */
public final class TtmlDecoder extends SimpleSubtitleDecoder {

    /* renamed from: a */
    private static final String f17400a = "TtmlDecoder";

    /* renamed from: b */
    private static final String f17401b = "http://www.w3.org/ns/ttml#parameter";

    /* renamed from: c */
    private static final String f17402c = "begin";

    /* renamed from: d */
    private static final String f17403d = "dur";

    /* renamed from: e */
    private static final String f17404e = "end";

    /* renamed from: f */
    private static final String f17405f = "style";

    /* renamed from: g */
    private static final String f17406g = "region";

    /* renamed from: m */
    private static final int f17412m = 30;

    /* renamed from: p */
    private final XmlPullParserFactory f17415p;

    /* renamed from: h */
    private static final Pattern f17407h = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: i */
    private static final Pattern f17408i = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: j */
    private static final Pattern f17409j = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: k */
    private static final Pattern f17410k = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: l */
    private static final Pattern f17411l = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: n */
    private static final C2421b f17413n = new C2421b(30.0f, 1, 1);

    /* renamed from: o */
    private static final C2420a f17414o = new C2420a(32, 15);

    public TtmlDecoder() {
        super(f17400a);
        try {
            this.f17415p = XmlPullParserFactory.newInstance();
            this.f17415p.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public TtmlSubtitle mo21028a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        try {
            XmlPullParser newPullParser = this.f17415p.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            TtmlSubtitle eVar = null;
            hashMap2.put("", new TtmlRegion(null));
            int i2 = 0;
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            C2421b bVar = f17413n;
            C2420a aVar = f17414o;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                TtmlNode bVar2 = (TtmlNode) arrayDeque.peek();
                if (i2 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if (TtmlNode.f17434a.equals(name)) {
                            bVar = m21134a(newPullParser);
                            aVar = m21132a(newPullParser, f17414o);
                        }
                        if (!m21129b(name)) {
                            Log.i(f17400a, "Ignoring unsupported tag: " + newPullParser.getName());
                            i2++;
                        } else if ("head".equals(name)) {
                            m21130a(newPullParser, hashMap, hashMap2, aVar);
                        } else {
                            try {
                                TtmlNode a = m21131a(newPullParser, bVar2, hashMap2, bVar);
                                arrayDeque.push(a);
                                if (bVar2 != null) {
                                    bVar2.m21120a(a);
                                }
                            } catch (SubtitleDecoderException e) {
                                Log.w(f17400a, "Suppressing parser error", e);
                                i2++;
                            }
                        }
                    } else if (eventType == 4) {
                        bVar2.m21120a(TtmlNode.m21119a(newPullParser.getText()));
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals(TtmlNode.f17434a)) {
                            eVar = new TtmlSubtitle((TtmlNode) arrayDeque.peek(), hashMap, hashMap2);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i2++;
                } else if (eventType == 3) {
                    i2--;
                }
                newPullParser.next();
            }
            return eVar;
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new SubtitleDecoderException("Unable to decode source", e3);
        }
    }

    /* renamed from: a */
    private C2421b m21134a(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue(f17401b, "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        float f = 1.0f;
        String attributeValue2 = xmlPullParser.getAttributeValue(f17401b, "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] a = C2493ab.m20367a(attributeValue2, " ");
            if (a.length == 2) {
                f = Integer.parseInt(a[0]) / Integer.parseInt(a[1]);
            } else {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
        }
        int i = f17413n.f17419b;
        String attributeValue3 = xmlPullParser.getAttributeValue(f17401b, "subFrameRate");
        if (attributeValue3 != null) {
            i = Integer.parseInt(attributeValue3);
        }
        int i2 = f17413n.f17420c;
        String attributeValue4 = xmlPullParser.getAttributeValue(f17401b, "tickRate");
        if (attributeValue4 != null) {
            i2 = Integer.parseInt(attributeValue4);
        }
        return new C2421b(parseInt * f, i, i2);
    }

    /* renamed from: a */
    private C2420a m21132a(XmlPullParser xmlPullParser, C2420a aVar) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue(f17401b, "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = f17411l.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w(f17400a, "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
        try {
            int parseInt = Integer.parseInt(matcher.group(1));
            int parseInt2 = Integer.parseInt(matcher.group(2));
            if (parseInt != 0 && parseInt2 != 0) {
                return new C2420a(parseInt, parseInt2);
            }
            throw new SubtitleDecoderException("Invalid cell resolution " + parseInt + " " + parseInt2);
        } catch (NumberFormatException unused) {
            Log.w(f17400a, "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
    }

    /* renamed from: a */
    private Map<String, TtmlStyle> m21130a(XmlPullParser xmlPullParser, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2, C2420a aVar) throws IOException, XmlPullParserException {
        TtmlRegion b;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m20311b(xmlPullParser, "style")) {
                String d = XmlPullParserUtil.m20309d(xmlPullParser, "style");
                TtmlStyle a = m21133a(xmlPullParser, new TtmlStyle());
                if (d != null) {
                    for (String str : m21137a(d)) {
                        a.m21154b(map.get(str));
                    }
                }
                if (a.m21142i() != null) {
                    map.put(a.m21142i(), a);
                }
            } else if (XmlPullParserUtil.m20311b(xmlPullParser, "region") && (b = m21128b(xmlPullParser, aVar)) != null) {
                map2.put(b.f17471a, b);
            }
        } while (!XmlPullParserUtil.m20313a(xmlPullParser, "head"));
        return map;
    }

    /* renamed from: b */
    private TtmlRegion m21128b(XmlPullParser xmlPullParser, C2420a aVar) {
        int i;
        float f;
        String d = XmlPullParserUtil.m20309d(xmlPullParser, "id");
        if (d == null) {
            return null;
        }
        String d2 = XmlPullParserUtil.m20309d(xmlPullParser, "origin");
        if (d2 != null) {
            Matcher matcher = f17410k.matcher(d2);
            if (matcher.matches()) {
                try {
                    float parseFloat = Float.parseFloat(matcher.group(1)) / 100.0f;
                    float parseFloat2 = Float.parseFloat(matcher.group(2)) / 100.0f;
                    String d3 = XmlPullParserUtil.m20309d(xmlPullParser, TtmlNode.f17452s);
                    if (d3 != null) {
                        Matcher matcher2 = f17410k.matcher(d3);
                        if (matcher2.matches()) {
                            try {
                                float parseFloat3 = Float.parseFloat(matcher2.group(1)) / 100.0f;
                                float parseFloat4 = Float.parseFloat(matcher2.group(2)) / 100.0f;
                                String d4 = XmlPullParserUtil.m20309d(xmlPullParser, TtmlNode.f17453t);
                                if (d4 != null) {
                                    String d5 = C2493ab.m20329d(d4);
                                    char c = 65535;
                                    int hashCode = d5.hashCode();
                                    if (hashCode != -1364013995) {
                                        if (hashCode == 92734940 && d5.equals("after")) {
                                            c = 1;
                                        }
                                    } else if (d5.equals(TtmlNode.f17430J)) {
                                        c = 0;
                                    }
                                    switch (c) {
                                        case 0:
                                            f = parseFloat2 + (parseFloat4 / 2.0f);
                                            i = 1;
                                            break;
                                        case 1:
                                            f = parseFloat2 + parseFloat4;
                                            i = 2;
                                            break;
                                    }
                                    return new TtmlRegion(d, parseFloat, f, 0, i, parseFloat3, 1, 1.0f / aVar.f17417b);
                                }
                                f = parseFloat2;
                                i = 0;
                                return new TtmlRegion(d, parseFloat, f, 0, i, parseFloat3, 1, 1.0f / aVar.f17417b);
                            } catch (NumberFormatException unused) {
                                Log.w(f17400a, "Ignoring region with malformed extent: " + d2);
                                return null;
                            }
                        } else {
                            Log.w(f17400a, "Ignoring region with unsupported extent: " + d2);
                            return null;
                        }
                    } else {
                        Log.w(f17400a, "Ignoring region without an extent");
                        return null;
                    }
                } catch (NumberFormatException unused2) {
                    Log.w(f17400a, "Ignoring region with malformed origin: " + d2);
                    return null;
                }
            } else {
                Log.w(f17400a, "Ignoring region with unsupported origin: " + d2);
                return null;
            }
        } else {
            Log.w(f17400a, "Ignoring region without an origin");
            return null;
        }
    }

    /* renamed from: a */
    private String[] m21137a(String str) {
        String trim = str.trim();
        return trim.isEmpty() ? new String[0] : C2493ab.m20367a(trim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b6, code lost:
        if (r3.equals(com.google.android.exoplayer2.text.ttml.TtmlNode.f17425E) != false) goto L_0x00c4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x012b, code lost:
        if (r3.equals(com.google.android.exoplayer2.text.ttml.TtmlNode.f17430J) != false) goto L_0x012f;
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0213 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e7  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.google.android.exoplayer2.text.ttml.TtmlStyle m21133a(org.xmlpull.v1.XmlPullParser r12, com.google.android.exoplayer2.text.ttml.TtmlStyle r13) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.ttml.TtmlDecoder.m21133a(org.xmlpull.v1.XmlPullParser, com.google.android.exoplayer2.text.ttml.TtmlStyle):com.google.android.exoplayer2.text.ttml.TtmlStyle");
    }

    /* renamed from: a */
    private TtmlStyle m21138a(TtmlStyle ttmlStyle) {
        return ttmlStyle == null ? new TtmlStyle() : ttmlStyle;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private TtmlNode m21131a(XmlPullParser xmlPullParser, TtmlNode bVar, Map<String, TtmlRegion> map, C2421b bVar2) throws SubtitleDecoderException {
        long j;
        char c;
        String str = "";
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle a = m21133a(xmlPullParser, (TtmlStyle) null);
        String[] strArr = null;
        long j2 = C2061C.f13111b;
        long j3 = C2061C.f13111b;
        long j4 = C2061C.f13111b;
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
                    if (attributeName.equals(f17403d)) {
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
                    if (attributeName.equals(f17402c)) {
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
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    j2 = m21135a(attributeValue, bVar2);
                    break;
                case 1:
                    j3 = m21135a(attributeValue, bVar2);
                    break;
                case 2:
                    j4 = m21135a(attributeValue, bVar2);
                    break;
                case 3:
                    String[] a2 = m21137a(attributeValue);
                    if (a2.length > 0) {
                        strArr = a2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        break;
                    } else {
                        break;
                    }
            }
        }
        if (bVar != null) {
            long j5 = bVar.f17463Q;
            j = C2061C.f13111b;
            if (j5 != C2061C.f13111b) {
                if (j2 != C2061C.f13111b) {
                    j2 += bVar.f17463Q;
                }
                if (j3 != C2061C.f13111b) {
                    j3 += bVar.f17463Q;
                }
            }
        } else {
            j = C2061C.f13111b;
        }
        if (j3 == j) {
            if (j4 != j) {
                j3 = j4 + j2;
            } else if (!(bVar == null || bVar.f17464R == j)) {
                j3 = bVar.f17464R;
            }
        }
        return TtmlNode.m21118a(xmlPullParser.getName(), j2, j3, a, strArr, str);
    }

    /* renamed from: b */
    private static boolean m21129b(String str) {
        return str.equals(TtmlNode.f17434a) || str.equals("head") || str.equals(TtmlNode.f17436c) || str.equals(TtmlNode.f17437d) || str.equals(TtmlNode.f17438e) || str.equals(TtmlNode.f17439f) || str.equals(TtmlNode.f17440g) || str.equals("style") || str.equals(TtmlNode.f17442i) || str.equals(TtmlNode.f17443j) || str.equals("region") || str.equals(TtmlNode.f17445l) || str.equals(TtmlNode.f17446m) || str.equals(TtmlNode.f17447n) || str.equals(TtmlNode.f17448o);
    }

    /* renamed from: a */
    private static void m21136a(String str, TtmlStyle ttmlStyle) throws SubtitleDecoderException {
        Matcher matcher;
        String[] a = C2493ab.m20367a(str, "\\s+");
        if (a.length == 1) {
            matcher = f17409j.matcher(str);
        } else if (a.length == 2) {
            matcher = f17409j.matcher(a[1]);
            Log.w(f17400a, "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + a.length + ".");
        }
        if (matcher.matches()) {
            String group = matcher.group(3);
            char c = 65535;
            int hashCode = group.hashCode();
            if (hashCode != 37) {
                if (hashCode != 3240) {
                    if (hashCode == 3592 && group.equals("px")) {
                        c = 0;
                    }
                } else if (group.equals("em")) {
                    c = 1;
                }
            } else if (group.equals("%")) {
                c = 2;
            }
            switch (c) {
                case 0:
                    ttmlStyle.m21150c(1);
                    break;
                case 1:
                    ttmlStyle.m21150c(2);
                    break;
                case 2:
                    ttmlStyle.m21150c(3);
                    break;
                default:
                    throw new SubtitleDecoderException("Invalid unit for fontSize: '" + group + "'.");
            }
            ttmlStyle.m21163a(Float.valueOf(matcher.group(1)).floatValue());
            return;
        }
        throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ad, code lost:
        if (r14.equals("t") != false) goto L_0x00e3;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fd  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long m21135a(java.lang.String r14, com.google.android.exoplayer2.text.ttml.TtmlDecoder.C2421b r15) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.ttml.TtmlDecoder.m21135a(java.lang.String, com.google.android.exoplayer2.text.ttml.a$b):long");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TtmlDecoder.java */
    /* renamed from: com.google.android.exoplayer2.text.ttml.a$b */
    /* loaded from: classes.dex */
    public static final class C2421b {

        /* renamed from: a */
        final float f17418a;

        /* renamed from: b */
        final int f17419b;

        /* renamed from: c */
        final int f17420c;

        C2421b(float f, int i, int i2) {
            this.f17418a = f;
            this.f17419b = i;
            this.f17420c = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TtmlDecoder.java */
    /* renamed from: com.google.android.exoplayer2.text.ttml.a$a */
    /* loaded from: classes.dex */
    public static final class C2420a {

        /* renamed from: a */
        final int f17416a;

        /* renamed from: b */
        final int f17417b;

        C2420a(int i, int i2) {
            this.f17416a = i;
            this.f17417b = i2;
        }
    }
}
