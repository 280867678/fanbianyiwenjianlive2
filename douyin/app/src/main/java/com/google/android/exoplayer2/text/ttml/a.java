package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import android.util.Log;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.c0;
import com.google.android.exoplayer2.util.e;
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

/* compiled from: TtmlDecoder.java */
/* loaded from: classes.dex */
public final class a extends com.google.android.exoplayer2.text.a {
    private static final int B = 30;
    private static final String p = "TtmlDecoder";
    private static final String q = "http://www.w3.org/ns/ttml#parameter";
    private static final String r = "begin";
    private static final String s = "dur";
    private static final String t = "end";
    private static final String u = "style";
    private static final String v = "region";
    private final XmlPullParserFactory o;
    private static final Pattern w = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern x = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern y = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    private static final Pattern z = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    private static final Pattern A = Pattern.compile("^(\\d+) (\\d+)$");
    private static final b C = new b(30.0f, 1, 1);
    private static final C0207a D = new C0207a(32, 15);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TtmlDecoder.java */
    /* renamed from: com.google.android.exoplayer2.text.ttml.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0207a {

        /* renamed from: a  reason: collision with root package name */
        final int f5403a;

        /* renamed from: b  reason: collision with root package name */
        final int f5404b;

        C0207a(int i, int i2) {
            this.f5403a = i;
            this.f5404b = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TtmlDecoder.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        final float f5405a;

        /* renamed from: b  reason: collision with root package name */
        final int f5406b;

        /* renamed from: c  reason: collision with root package name */
        final int f5407c;

        b(float f, int i, int i2) {
            this.f5405a = f;
            this.f5406b = i;
            this.f5407c = i2;
        }
    }

    public a() {
        super(p);
        try {
            this.o = XmlPullParserFactory.newInstance();
            this.o.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    private c b(XmlPullParser xmlPullParser, C0207a aVar) {
        String a2 = c0.a(xmlPullParser, "id");
        if (a2 == null) {
            return null;
        }
        String a3 = c0.a(xmlPullParser, "origin");
        if (a3 != null) {
            Matcher matcher = z.matcher(a3);
            if (matcher.matches()) {
                try {
                    float parseFloat = Float.parseFloat(matcher.group(1)) / 100.0f;
                    int i = 2;
                    float parseFloat2 = Float.parseFloat(matcher.group(2)) / 100.0f;
                    String a4 = c0.a(xmlPullParser, com.google.android.exoplayer2.text.ttml.b.D);
                    if (a4 != null) {
                        Matcher matcher2 = z.matcher(a4);
                        if (matcher2.matches()) {
                            try {
                                float parseFloat3 = Float.parseFloat(matcher2.group(1)) / 100.0f;
                                float parseFloat4 = Float.parseFloat(matcher2.group(2)) / 100.0f;
                                String a5 = c0.a(xmlPullParser, com.google.android.exoplayer2.text.ttml.b.E);
                                if (a5 != null) {
                                    String k = b0.k(a5);
                                    char c2 = 65535;
                                    int hashCode = k.hashCode();
                                    if (hashCode != -1364013995) {
                                        if (hashCode == 92734940 && k.equals("after")) {
                                            c2 = 1;
                                        }
                                    } else if (k.equals(com.google.android.exoplayer2.text.ttml.b.U)) {
                                        c2 = 0;
                                    }
                                    if (c2 == 0) {
                                        parseFloat2 += parseFloat4 / 2.0f;
                                        i = 1;
                                    } else if (c2 == 1) {
                                        parseFloat2 += parseFloat4;
                                    }
                                    return new c(a2, parseFloat, parseFloat2, 0, i, parseFloat3, 1, 1.0f / aVar.f5404b);
                                }
                                i = 0;
                                return new c(a2, parseFloat, parseFloat2, 0, i, parseFloat3, 1, 1.0f / aVar.f5404b);
                            } catch (NumberFormatException unused) {
                                Log.w(p, "Ignoring region with malformed extent: " + a3);
                                return null;
                            }
                        } else {
                            Log.w(p, "Ignoring region with unsupported extent: " + a3);
                            return null;
                        }
                    } else {
                        Log.w(p, "Ignoring region without an extent");
                        return null;
                    }
                } catch (NumberFormatException unused2) {
                    Log.w(p, "Ignoring region with malformed origin: " + a3);
                    return null;
                }
            } else {
                Log.w(p, "Ignoring region with unsupported origin: " + a3);
                return null;
            }
        } else {
            Log.w(p, "Ignoring region without an origin");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.text.a
    public e a(byte[] bArr, int i, boolean z2) throws SubtitleDecoderException {
        try {
            XmlPullParser newPullParser = this.o.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            e eVar = null;
            hashMap2.put("", new c(null));
            int i2 = 0;
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            b bVar = C;
            C0207a aVar = D;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                com.google.android.exoplayer2.text.ttml.b bVar2 = (com.google.android.exoplayer2.text.ttml.b) arrayDeque.peek();
                if (i2 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if (com.google.android.exoplayer2.text.ttml.b.l.equals(name)) {
                            bVar = a(newPullParser);
                            aVar = a(newPullParser, D);
                        }
                        if (!a(name)) {
                            Log.i(p, "Ignoring unsupported tag: " + newPullParser.getName());
                        } else if ("head".equals(name)) {
                            a(newPullParser, hashMap, hashMap2, aVar);
                        } else {
                            try {
                                com.google.android.exoplayer2.text.ttml.b a2 = a(newPullParser, bVar2, hashMap2, bVar);
                                arrayDeque.push(a2);
                                if (bVar2 != null) {
                                    bVar2.a(a2);
                                }
                            } catch (SubtitleDecoderException e) {
                                Log.w(p, "Suppressing parser error", e);
                            }
                        }
                        i2++;
                    } else if (eventType == 4) {
                        bVar2.a(com.google.android.exoplayer2.text.ttml.b.a(newPullParser.getText()));
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals(com.google.android.exoplayer2.text.ttml.b.l)) {
                            eVar = new e((com.google.android.exoplayer2.text.ttml.b) arrayDeque.peek(), hashMap, hashMap2);
                        }
                        arrayDeque.pop();
                    }
                } else {
                    if (eventType != 2) {
                        if (eventType == 3) {
                            i2--;
                        }
                    }
                    i2++;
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

    private String[] b(String str) {
        String trim = str.trim();
        return trim.isEmpty() ? new String[0] : b0.a(trim, "\\s+");
    }

    private b a(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue(q, "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        float f = 1.0f;
        String attributeValue2 = xmlPullParser.getAttributeValue(q, "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] a2 = b0.a(attributeValue2, " ");
            if (a2.length == 2) {
                f = Integer.parseInt(a2[0]) / Integer.parseInt(a2[1]);
            } else {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
        }
        int i = C.f5406b;
        String attributeValue3 = xmlPullParser.getAttributeValue(q, "subFrameRate");
        if (attributeValue3 != null) {
            i = Integer.parseInt(attributeValue3);
        }
        int i2 = C.f5407c;
        String attributeValue4 = xmlPullParser.getAttributeValue(q, "tickRate");
        if (attributeValue4 != null) {
            i2 = Integer.parseInt(attributeValue4);
        }
        return new b(parseInt * f, i, i2);
    }

    private C0207a a(XmlPullParser xmlPullParser, C0207a aVar) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue(q, "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = A.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w(p, "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
        try {
            int parseInt = Integer.parseInt(matcher.group(1));
            int parseInt2 = Integer.parseInt(matcher.group(2));
            if (parseInt != 0 && parseInt2 != 0) {
                return new C0207a(parseInt, parseInt2);
            }
            throw new SubtitleDecoderException("Invalid cell resolution " + parseInt + " " + parseInt2);
        } catch (NumberFormatException unused) {
            Log.w(p, "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
    }

    private Map<String, TtmlStyle> a(XmlPullParser xmlPullParser, Map<String, TtmlStyle> map, Map<String, c> map2, C0207a aVar) throws IOException, XmlPullParserException {
        c b2;
        do {
            xmlPullParser.next();
            if (c0.d(xmlPullParser, "style")) {
                String a2 = c0.a(xmlPullParser, "style");
                TtmlStyle a3 = a(xmlPullParser, new TtmlStyle());
                if (a2 != null) {
                    for (String str : b(a2)) {
                        a3.a(map.get(str));
                    }
                }
                if (a3.f() != null) {
                    map.put(a3.f(), a3);
                }
            } else if (c0.d(xmlPullParser, "region") && (b2 = b(xmlPullParser, aVar)) != null) {
                map2.put(b2.f5412a, b2);
            }
        } while (!c0.c(xmlPullParser, "head"));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private TtmlStyle a(XmlPullParser xmlPullParser, TtmlStyle ttmlStyle) {
        char c2;
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle ttmlStyle2 = ttmlStyle;
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            char c3 = 65535;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals(com.google.android.exoplayer2.text.ttml.b.G)) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1224696685:
                    if (attributeName.equals(com.google.android.exoplayer2.text.ttml.b.I)) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1065511464:
                    if (attributeName.equals(com.google.android.exoplayer2.text.ttml.b.M)) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -879295043:
                    if (attributeName.equals(com.google.android.exoplayer2.text.ttml.b.L)) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -734428249:
                    if (attributeName.equals(com.google.android.exoplayer2.text.ttml.b.J)) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 94842723:
                    if (attributeName.equals(com.google.android.exoplayer2.text.ttml.b.K)) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 365601008:
                    if (attributeName.equals(com.google.android.exoplayer2.text.ttml.b.H)) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1287124693:
                    if (attributeName.equals(com.google.android.exoplayer2.text.ttml.b.F)) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    if ("style".equals(xmlPullParser.getName())) {
                        ttmlStyle2 = a(ttmlStyle2).b(attributeValue);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    ttmlStyle2 = a(ttmlStyle2);
                    try {
                        ttmlStyle2.a(e.b(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        Log.w(p, "Failed parsing background value: " + attributeValue);
                        break;
                    }
                case 2:
                    ttmlStyle2 = a(ttmlStyle2);
                    try {
                        ttmlStyle2.b(e.b(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused2) {
                        Log.w(p, "Failed parsing color value: " + attributeValue);
                        break;
                    }
                case 3:
                    ttmlStyle2 = a(ttmlStyle2).a(attributeValue);
                    break;
                case 4:
                    try {
                        ttmlStyle2 = a(ttmlStyle2);
                        a(attributeValue, ttmlStyle2);
                        break;
                    } catch (SubtitleDecoderException unused3) {
                        Log.w(p, "Failed parsing fontSize value: " + attributeValue);
                        break;
                    }
                case 5:
                    ttmlStyle2 = a(ttmlStyle2).a(com.google.android.exoplayer2.text.ttml.b.S.equalsIgnoreCase(attributeValue));
                    break;
                case 6:
                    ttmlStyle2 = a(ttmlStyle2).b(com.google.android.exoplayer2.text.ttml.b.R.equalsIgnoreCase(attributeValue));
                    break;
                case 7:
                    String k = b0.k(attributeValue);
                    switch (k.hashCode()) {
                        case -1364013995:
                            if (k.equals(com.google.android.exoplayer2.text.ttml.b.U)) {
                                c3 = 4;
                                break;
                            }
                            break;
                        case 100571:
                            if (k.equals("end")) {
                                c3 = 3;
                                break;
                            }
                            break;
                        case 3317767:
                            if (k.equals(com.google.android.exoplayer2.text.ttml.b.T)) {
                                c3 = 0;
                                break;
                            }
                            break;
                        case 108511772:
                            if (k.equals(com.google.android.exoplayer2.text.ttml.b.V)) {
                                c3 = 2;
                                break;
                            }
                            break;
                        case 109757538:
                            if (k.equals(com.google.android.exoplayer2.text.ttml.b.W)) {
                                c3 = 1;
                                break;
                            }
                            break;
                    }
                    if (c3 != 0) {
                        if (c3 != 1) {
                            if (c3 != 2) {
                                if (c3 != 3) {
                                    if (c3 != 4) {
                                        break;
                                    } else {
                                        ttmlStyle2 = a(ttmlStyle2).a(Layout.Alignment.ALIGN_CENTER);
                                        break;
                                    }
                                } else {
                                    ttmlStyle2 = a(ttmlStyle2).a(Layout.Alignment.ALIGN_OPPOSITE);
                                    break;
                                }
                            } else {
                                ttmlStyle2 = a(ttmlStyle2).a(Layout.Alignment.ALIGN_OPPOSITE);
                                break;
                            }
                        } else {
                            ttmlStyle2 = a(ttmlStyle2).a(Layout.Alignment.ALIGN_NORMAL);
                            break;
                        }
                    } else {
                        ttmlStyle2 = a(ttmlStyle2).a(Layout.Alignment.ALIGN_NORMAL);
                        break;
                    }
                case '\b':
                    String k2 = b0.k(attributeValue);
                    switch (k2.hashCode()) {
                        case -1461280213:
                            if (k2.equals(com.google.android.exoplayer2.text.ttml.b.Q)) {
                                c3 = 3;
                                break;
                            }
                            break;
                        case -1026963764:
                            if (k2.equals(com.google.android.exoplayer2.text.ttml.b.P)) {
                                c3 = 2;
                                break;
                            }
                            break;
                        case 913457136:
                            if (k2.equals(com.google.android.exoplayer2.text.ttml.b.O)) {
                                c3 = 1;
                                break;
                            }
                            break;
                        case 1679736913:
                            if (k2.equals(com.google.android.exoplayer2.text.ttml.b.N)) {
                                c3 = 0;
                                break;
                            }
                            break;
                    }
                    if (c3 != 0) {
                        if (c3 != 1) {
                            if (c3 != 2) {
                                if (c3 != 3) {
                                    break;
                                } else {
                                    ttmlStyle2 = a(ttmlStyle2).d(false);
                                    break;
                                }
                            } else {
                                ttmlStyle2 = a(ttmlStyle2).d(true);
                                break;
                            }
                        } else {
                            ttmlStyle2 = a(ttmlStyle2).c(false);
                            break;
                        }
                    } else {
                        ttmlStyle2 = a(ttmlStyle2).c(true);
                        break;
                    }
            }
        }
        return ttmlStyle2;
    }

    private TtmlStyle a(TtmlStyle ttmlStyle) {
        return ttmlStyle == null ? new TtmlStyle() : ttmlStyle;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private com.google.android.exoplayer2.text.ttml.b a(XmlPullParser xmlPullParser, com.google.android.exoplayer2.text.ttml.b bVar, Map<String, c> map, b bVar2) throws SubtitleDecoderException {
        long j;
        long j2;
        char c2;
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle a2 = a(xmlPullParser, (TtmlStyle) null);
        String str = "";
        String[] strArr = null;
        long j3 = C.f4435b;
        long j4 = C.f4435b;
        long j5 = C.f4435b;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals("region")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 99841:
                    if (attributeName.equals(s)) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 100571:
                    if (attributeName.equals("end")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 93616297:
                    if (attributeName.equals(r)) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 109780401:
                    if (attributeName.equals("style")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            if (c2 == 0) {
                j3 = a(attributeValue, bVar2);
            } else if (c2 == 1) {
                j4 = a(attributeValue, bVar2);
            } else if (c2 == 2) {
                j5 = a(attributeValue, bVar2);
            } else if (c2 == 3) {
                String[] b2 = b(attributeValue);
                if (b2.length > 0) {
                    strArr = b2;
                }
            } else if (c2 == 4 && map.containsKey(attributeValue)) {
                str = attributeValue;
            }
        }
        if (bVar != null) {
            long j6 = bVar.f5411d;
            j = C.f4435b;
            if (j6 != C.f4435b) {
                if (j3 != C.f4435b) {
                    j3 += j6;
                }
                if (j4 != C.f4435b) {
                    j4 += bVar.f5411d;
                }
            }
        } else {
            j = C.f4435b;
        }
        if (j4 == j) {
            if (j5 != j) {
                j2 = j5 + j3;
            } else if (bVar != null) {
                long j7 = bVar.e;
                if (j7 != j) {
                    j2 = j7;
                }
            }
            return com.google.android.exoplayer2.text.ttml.b.a(xmlPullParser.getName(), j3, j2, a2, strArr, str);
        }
        j2 = j4;
        return com.google.android.exoplayer2.text.ttml.b.a(xmlPullParser.getName(), j3, j2, a2, strArr, str);
    }

    private static boolean a(String str) {
        return str.equals(com.google.android.exoplayer2.text.ttml.b.l) || str.equals("head") || str.equals(com.google.android.exoplayer2.text.ttml.b.n) || str.equals(com.google.android.exoplayer2.text.ttml.b.o) || str.equals(com.google.android.exoplayer2.text.ttml.b.p) || str.equals(com.google.android.exoplayer2.text.ttml.b.q) || str.equals(com.google.android.exoplayer2.text.ttml.b.r) || str.equals("style") || str.equals(com.google.android.exoplayer2.text.ttml.b.t) || str.equals(com.google.android.exoplayer2.text.ttml.b.u) || str.equals("region") || str.equals(com.google.android.exoplayer2.text.ttml.b.w) || str.equals(com.google.android.exoplayer2.text.ttml.b.x) || str.equals(com.google.android.exoplayer2.text.ttml.b.y) || str.equals(com.google.android.exoplayer2.text.ttml.b.z);
    }

    private static void a(String str, TtmlStyle ttmlStyle) throws SubtitleDecoderException {
        Matcher matcher;
        String[] a2 = b0.a(str, "\\s+");
        if (a2.length == 1) {
            matcher = y.matcher(str);
        } else if (a2.length == 2) {
            matcher = y.matcher(a2[1]);
            Log.w(p, "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + a2.length + ".");
        }
        if (matcher.matches()) {
            String group = matcher.group(3);
            char c2 = 65535;
            int hashCode = group.hashCode();
            if (hashCode != 37) {
                if (hashCode != 3240) {
                    if (hashCode == 3592 && group.equals("px")) {
                        c2 = 0;
                    }
                } else if (group.equals("em")) {
                    c2 = 1;
                }
            } else if (group.equals("%")) {
                c2 = 2;
            }
            if (c2 == 0) {
                ttmlStyle.c(1);
            } else if (c2 == 1) {
                ttmlStyle.c(2);
            } else if (c2 == 2) {
                ttmlStyle.c(3);
            } else {
                throw new SubtitleDecoderException("Invalid unit for fontSize: '" + group + "'.");
            }
            ttmlStyle.a(Float.valueOf(matcher.group(1)).floatValue());
            return;
        }
        throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long a(java.lang.String r14, com.google.android.exoplayer2.text.ttml.a.b r15) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.ttml.a.a(java.lang.String, com.google.android.exoplayer2.text.ttml.a$b):long");
    }
}
