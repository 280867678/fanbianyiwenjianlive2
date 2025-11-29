package com.google.android.exoplayer2.text.p214f;

import android.text.Layout;
import android.util.Log;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.text.AbstractC6625c;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6814ae;
import com.google.android.exoplayer2.util.C6819e;
import com.tomatolive.library.utils.ConstantUtils;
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

/* renamed from: com.google.android.exoplayer2.text.f.a */
/* loaded from: classes4.dex */
public final class C6636a extends AbstractC6625c {

    /* renamed from: a */
    private static final String f21471a = "TtmlDecoder";

    /* renamed from: b */
    private static final String f21472b = "http://www.w3.org/ns/ttml#parameter";

    /* renamed from: c */
    private static final String f21473c = "begin";

    /* renamed from: d */
    private static final String f21474d = "dur";

    /* renamed from: e */
    private static final String f21475e = "end";

    /* renamed from: f */
    private static final String f21476f = "style";

    /* renamed from: g */
    private static final String f21477g = "region";

    /* renamed from: m */
    private static final int f21483m = 30;

    /* renamed from: p */
    private final XmlPullParserFactory f21486p;

    /* renamed from: h */
    private static final Pattern f21478h = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: i */
    private static final Pattern f21479i = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: j */
    private static final Pattern f21480j = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: k */
    private static final Pattern f21481k = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: l */
    private static final Pattern f21482l = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: n */
    private static final C6638b f21484n = new C6638b(30.0f, 1, 1);

    /* renamed from: o */
    private static final C6637a f21485o = new C6637a(32, 15);

    public C6636a() {
        super(f21471a);
        try {
            this.f21486p = XmlPullParserFactory.newInstance();
            this.f21486p.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C6645f mo48463a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        try {
            XmlPullParser newPullParser = this.f21486p.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            C6645f fVar = null;
            hashMap2.put("", new C6640c(null));
            int i2 = 0;
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            C6638b bVar = f21484n;
            C6637a aVar = f21485o;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                C6639b bVar2 = (C6639b) arrayDeque.peek();
                if (i2 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if (C6639b.f21505a.equals(name)) {
                            bVar = m48604a(newPullParser);
                            aVar = m48603a(newPullParser, f21485o);
                        }
                        if (!m48599b(name)) {
                            Log.i(f21471a, "Ignoring unsupported tag: " + newPullParser.getName());
                        } else if (C6639b.f21506b.equals(name)) {
                            m48600a(newPullParser, hashMap, hashMap2, aVar);
                        } else {
                            try {
                                C6639b a = m48602a(newPullParser, bVar2, hashMap2, bVar);
                                arrayDeque.push(a);
                                if (bVar2 != null) {
                                    bVar2.m48590a(a);
                                }
                            } catch (SubtitleDecoderException e) {
                                Log.w(f21471a, "Suppressing parser error", e);
                            }
                        }
                        i2++;
                    } else if (eventType == 4) {
                        bVar2.m48590a(C6639b.m48589a(newPullParser.getText()));
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals(C6639b.f21505a)) {
                            fVar = new C6645f((C6639b) arrayDeque.peek(), hashMap, hashMap2);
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
            return fVar;
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new SubtitleDecoderException("Unable to decode source", e3);
        }
    }

    /* renamed from: a */
    private C6638b m48604a(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue(f21472b, "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        float f = 1.0f;
        String attributeValue2 = xmlPullParser.getAttributeValue(f21472b, "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] a = C6812ad.m47775a(attributeValue2, ConstantUtils.PLACEHOLDER_STR_ONE);
            if (a.length == 2) {
                f = Integer.parseInt(a[0]) / Integer.parseInt(a[1]);
            } else {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
        }
        int i = f21484n.f21490b;
        String attributeValue3 = xmlPullParser.getAttributeValue(f21472b, "subFrameRate");
        if (attributeValue3 != null) {
            i = Integer.parseInt(attributeValue3);
        }
        int i2 = f21484n.f21491c;
        String attributeValue4 = xmlPullParser.getAttributeValue(f21472b, "tickRate");
        if (attributeValue4 != null) {
            i2 = Integer.parseInt(attributeValue4);
        }
        return new C6638b(parseInt * f, i, i2);
    }

    /* renamed from: a */
    private C6637a m48603a(XmlPullParser xmlPullParser, C6637a aVar) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue(f21472b, "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = f21482l.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w(f21471a, "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
        try {
            int parseInt = Integer.parseInt(matcher.group(1));
            int parseInt2 = Integer.parseInt(matcher.group(2));
            if (parseInt != 0 && parseInt2 != 0) {
                return new C6637a(parseInt, parseInt2);
            }
            throw new SubtitleDecoderException("Invalid cell resolution " + parseInt + ConstantUtils.PLACEHOLDER_STR_ONE + parseInt2);
        } catch (NumberFormatException unused) {
            Log.w(f21471a, "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
    }

    /* renamed from: a */
    private Map<String, C6642e> m48600a(XmlPullParser xmlPullParser, Map<String, C6642e> map, Map<String, C6640c> map2, C6637a aVar) throws IOException, XmlPullParserException {
        C6640c b;
        do {
            xmlPullParser.next();
            if (C6814ae.m47719b(xmlPullParser, "style")) {
                String d = C6814ae.m47717d(xmlPullParser, "style");
                C6642e a = m48601a(xmlPullParser, new C6642e());
                if (d != null) {
                    for (String str : m48607a(d)) {
                        a.m48567b(map.get(str));
                    }
                }
                if (a.m48555i() != null) {
                    map.put(a.m48555i(), a);
                }
            } else if (C6814ae.m47719b(xmlPullParser, "region") && (b = m48598b(xmlPullParser, aVar)) != null) {
                map2.put(b.f21542a, b);
            }
        } while (!C6814ae.m47721a(xmlPullParser, C6639b.f21506b));
        return map;
    }

    /* renamed from: b */
    private C6640c m48598b(XmlPullParser xmlPullParser, C6637a aVar) {
        String d = C6814ae.m47717d(xmlPullParser, "id");
        if (d == null) {
            return null;
        }
        String d2 = C6814ae.m47717d(xmlPullParser, C6639b.f21522r);
        if (d2 != null) {
            Matcher matcher = f21481k.matcher(d2);
            if (matcher.matches()) {
                try {
                    float parseFloat = Float.parseFloat(matcher.group(1)) / 100.0f;
                    int i = 2;
                    float parseFloat2 = Float.parseFloat(matcher.group(2)) / 100.0f;
                    String d3 = C6814ae.m47717d(xmlPullParser, C6639b.f21523s);
                    if (d3 != null) {
                        Matcher matcher2 = f21481k.matcher(d3);
                        if (matcher2.matches()) {
                            try {
                                float parseFloat3 = Float.parseFloat(matcher2.group(1)) / 100.0f;
                                float parseFloat4 = Float.parseFloat(matcher2.group(2)) / 100.0f;
                                String d4 = C6814ae.m47717d(xmlPullParser, C6639b.f21524t);
                                if (d4 != null) {
                                    String d5 = C6812ad.m47737d(d4);
                                    char c = 65535;
                                    int hashCode = d5.hashCode();
                                    if (hashCode != -1364013995) {
                                        if (hashCode == 92734940 && d5.equals("after")) {
                                            c = 1;
                                        }
                                    } else if (d5.equals(C6639b.f21501J)) {
                                        c = 0;
                                    }
                                    if (c == 0) {
                                        parseFloat2 += parseFloat4 / 2.0f;
                                        i = 1;
                                    } else if (c == 1) {
                                        parseFloat2 += parseFloat4;
                                    }
                                    return new C6640c(d, parseFloat, parseFloat2, 0, i, parseFloat3, 1, 1.0f / aVar.f21488b);
                                }
                                i = 0;
                                return new C6640c(d, parseFloat, parseFloat2, 0, i, parseFloat3, 1, 1.0f / aVar.f21488b);
                            } catch (NumberFormatException unused) {
                                Log.w(f21471a, "Ignoring region with malformed extent: " + d2);
                                return null;
                            }
                        } else {
                            Log.w(f21471a, "Ignoring region with unsupported extent: " + d2);
                            return null;
                        }
                    } else {
                        Log.w(f21471a, "Ignoring region without an extent");
                        return null;
                    }
                } catch (NumberFormatException unused2) {
                    Log.w(f21471a, "Ignoring region with malformed origin: " + d2);
                    return null;
                }
            } else {
                Log.w(f21471a, "Ignoring region with unsupported origin: " + d2);
                return null;
            }
        } else {
            Log.w(f21471a, "Ignoring region without an origin");
            return null;
        }
    }

    /* renamed from: a */
    private String[] m48607a(String str) {
        String trim = str.trim();
        return trim.isEmpty() ? new String[0] : C6812ad.m47775a(trim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private C6642e m48601a(XmlPullParser xmlPullParser, C6642e eVar) {
        char c;
        int attributeCount = xmlPullParser.getAttributeCount();
        C6642e eVar2 = eVar;
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            char c2 = 65535;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals(C6639b.f21526v)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -1224696685:
                    if (attributeName.equals(C6639b.f21528x)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1065511464:
                    if (attributeName.equals(C6639b.f21493B)) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case -879295043:
                    if (attributeName.equals(C6639b.f21492A)) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case -734428249:
                    if (attributeName.equals(C6639b.f21529y)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 94842723:
                    if (attributeName.equals(C6639b.f21530z)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 365601008:
                    if (attributeName.equals(C6639b.f21527w)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1287124693:
                    if (attributeName.equals(C6639b.f21525u)) {
                        c = 1;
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
                        eVar2 = m48608a(eVar2).m48566b(attributeValue);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    eVar2 = m48608a(eVar2);
                    try {
                        eVar2.m48568b(C6819e.m47697a(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        Log.w(f21471a, "Failed parsing background value: " + attributeValue);
                        break;
                    }
                case 2:
                    eVar2 = m48608a(eVar2);
                    try {
                        eVar2.m48575a(C6819e.m47697a(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused2) {
                        Log.w(f21471a, "Failed parsing color value: " + attributeValue);
                        break;
                    }
                case 3:
                    eVar2 = m48608a(eVar2).m48571a(attributeValue);
                    break;
                case 4:
                    try {
                        eVar2 = m48608a(eVar2);
                        m48605a(attributeValue, eVar2);
                        break;
                    } catch (SubtitleDecoderException unused3) {
                        Log.w(f21471a, "Failed parsing fontSize value: " + attributeValue);
                        break;
                    }
                case 5:
                    eVar2 = m48608a(eVar2).m48562c(C6639b.f21499H.equalsIgnoreCase(attributeValue));
                    break;
                case 6:
                    eVar2 = m48608a(eVar2).m48560d(C6639b.f21498G.equalsIgnoreCase(attributeValue));
                    break;
                case 7:
                    String d = C6812ad.m47737d(attributeValue);
                    switch (d.hashCode()) {
                        case -1364013995:
                            if (d.equals(C6639b.f21501J)) {
                                c2 = 4;
                                break;
                            }
                            break;
                        case 100571:
                            if (d.equals("end")) {
                                c2 = 3;
                                break;
                            }
                            break;
                        case 3317767:
                            if (d.equals(C6639b.f21500I)) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case 108511772:
                            if (d.equals(C6639b.f21502K)) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case 109757538:
                            if (d.equals(C6639b.f21503L)) {
                                c2 = 1;
                                break;
                            }
                            break;
                    }
                    if (c2 != 0) {
                        if (c2 != 1) {
                            if (c2 != 2) {
                                if (c2 != 3) {
                                    if (c2 != 4) {
                                        break;
                                    } else {
                                        eVar2 = m48608a(eVar2).m48574a(Layout.Alignment.ALIGN_CENTER);
                                        break;
                                    }
                                } else {
                                    eVar2 = m48608a(eVar2).m48574a(Layout.Alignment.ALIGN_OPPOSITE);
                                    break;
                                }
                            } else {
                                eVar2 = m48608a(eVar2).m48574a(Layout.Alignment.ALIGN_OPPOSITE);
                                break;
                            }
                        } else {
                            eVar2 = m48608a(eVar2).m48574a(Layout.Alignment.ALIGN_NORMAL);
                            break;
                        }
                    } else {
                        eVar2 = m48608a(eVar2).m48574a(Layout.Alignment.ALIGN_NORMAL);
                        break;
                    }
                case '\b':
                    String d2 = C6812ad.m47737d(attributeValue);
                    switch (d2.hashCode()) {
                        case -1461280213:
                            if (d2.equals(C6639b.f21497F)) {
                                c2 = 3;
                                break;
                            }
                            break;
                        case -1026963764:
                            if (d2.equals(C6639b.f21496E)) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case 913457136:
                            if (d2.equals(C6639b.f21495D)) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case 1679736913:
                            if (d2.equals(C6639b.f21494C)) {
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
                                    eVar2 = m48608a(eVar2).m48565b(false);
                                    break;
                                }
                            } else {
                                eVar2 = m48608a(eVar2).m48565b(true);
                                break;
                            }
                        } else {
                            eVar2 = m48608a(eVar2).m48570a(false);
                            break;
                        }
                    } else {
                        eVar2 = m48608a(eVar2).m48570a(true);
                        break;
                    }
            }
        }
        return eVar2;
    }

    /* renamed from: a */
    private C6642e m48608a(C6642e eVar) {
        return eVar == null ? new C6642e() : eVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private C6639b m48602a(XmlPullParser xmlPullParser, C6639b bVar, Map<String, C6640c> map, C6638b bVar2) throws SubtitleDecoderException {
        long j;
        long j2;
        char c;
        int attributeCount = xmlPullParser.getAttributeCount();
        C6642e a = m48601a(xmlPullParser, (C6642e) null);
        String str = "";
        String[] strArr = null;
        long j3 = C6011c.f17743b;
        long j4 = C6011c.f17743b;
        long j5 = C6011c.f17743b;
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
                    if (attributeName.equals(f21474d)) {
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
                    if (attributeName.equals(f21473c)) {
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
            if (c == 0) {
                j3 = m48606a(attributeValue, bVar2);
            } else if (c == 1) {
                j4 = m48606a(attributeValue, bVar2);
            } else if (c == 2) {
                j5 = m48606a(attributeValue, bVar2);
            } else if (c == 3) {
                String[] a2 = m48607a(attributeValue);
                if (a2.length > 0) {
                    strArr = a2;
                }
            } else if (c == 4 && map.containsKey(attributeValue)) {
                str = attributeValue;
            }
        }
        if (bVar != null) {
            long j6 = bVar.f21534Q;
            j = C6011c.f17743b;
            if (j6 != C6011c.f17743b) {
                if (j3 != C6011c.f17743b) {
                    j3 += bVar.f21534Q;
                }
                if (j4 != C6011c.f17743b) {
                    j4 += bVar.f21534Q;
                }
            }
        } else {
            j = C6011c.f17743b;
        }
        long j7 = j3;
        if (j4 == j) {
            if (j5 != j) {
                j2 = j5 + j7;
            } else if (!(bVar == null || bVar.f21535R == j)) {
                j2 = bVar.f21535R;
            }
            return C6639b.m48588a(xmlPullParser.getName(), j7, j2, a, strArr, str);
        }
        j2 = j4;
        return C6639b.m48588a(xmlPullParser.getName(), j7, j2, a, strArr, str);
    }

    /* renamed from: b */
    private static boolean m48599b(String str) {
        return str.equals(C6639b.f21505a) || str.equals(C6639b.f21506b) || str.equals(C6639b.f21507c) || str.equals(C6639b.f21508d) || str.equals("p") || str.equals(C6639b.f21510f) || str.equals(C6639b.f21511g) || str.equals("style") || str.equals(C6639b.f21513i) || str.equals(C6639b.f21514j) || str.equals("region") || str.equals(C6639b.f21516l) || str.equals(C6639b.f21517m) || str.equals(C6639b.f21518n) || str.equals(C6639b.f21519o);
    }

    /* renamed from: a */
    private static void m48605a(String str, C6642e eVar) throws SubtitleDecoderException {
        Matcher matcher;
        String[] a = C6812ad.m47775a(str, "\\s+");
        if (a.length == 1) {
            matcher = f21480j.matcher(str);
        } else if (a.length == 2) {
            matcher = f21480j.matcher(a[1]);
            Log.w(f21471a, "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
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
            if (c == 0) {
                eVar.m48563c(1);
            } else if (c == 1) {
                eVar.m48563c(2);
            } else if (c == 2) {
                eVar.m48563c(3);
            } else {
                throw new SubtitleDecoderException("Invalid unit for fontSize: '" + group + "'.");
            }
            eVar.m48576a(Float.valueOf(matcher.group(1)).floatValue());
            return;
        }
        throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0120  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long m48606a(java.lang.String r14, com.google.android.exoplayer2.text.p214f.C6636a.C6638b r15) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.p214f.C6636a.m48606a(java.lang.String, com.google.android.exoplayer2.text.f.a$b):long");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.f.a$b */
    /* loaded from: classes4.dex */
    public static final class C6638b {

        /* renamed from: a */
        final float f21489a;

        /* renamed from: b */
        final int f21490b;

        /* renamed from: c */
        final int f21491c;

        C6638b(float f, int i, int i2) {
            this.f21489a = f;
            this.f21490b = i;
            this.f21491c = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.f.a$a */
    /* loaded from: classes4.dex */
    public static final class C6637a {

        /* renamed from: a */
        final int f21487a;

        /* renamed from: b */
        final int f21488b;

        C6637a(int i, int i2) {
            this.f21487a = i;
            this.f21488b = i2;
        }
    }
}
