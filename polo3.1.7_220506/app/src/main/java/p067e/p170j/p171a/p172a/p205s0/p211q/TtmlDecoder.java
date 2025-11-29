package p067e.p170j.p171a.p172a.p205s0.p211q;

import android.support.p001v4.graphics.PaintCompat;
import android.support.transition.Transition;
import android.text.Layout;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.luck.picture.lib.config.PictureConfig;
import com.lzy.okgo.cache.CacheEntity;
import com.slzhibo.library.utils.ConstantUtils;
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
import p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.ColorParser;
import p067e.p170j.p171a.p172a.p219w0.XmlPullParserUtil;

/* renamed from: e.j.a.a.s0.q.a */
/* loaded from: classes.dex */
public final class TtmlDecoder extends SimpleSubtitleDecoder {

    /* renamed from: o */
    public static final Pattern f15931o = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: p */
    public static final Pattern f15932p = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: q */
    public static final Pattern f15933q = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: r */
    public static final Pattern f15934r = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: s */
    public static final Pattern f15935s = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* renamed from: t */
    public static final Pattern f15936t = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: u */
    public static final C4594b f15937u = new C4594b(30.0f, 1, 1);

    /* renamed from: v */
    public static final C4593a f15938v = new C4593a(32, 15);

    /* renamed from: n */
    public final XmlPullParserFactory f15939n;

    /* compiled from: TtmlDecoder.java */
    /* renamed from: e.j.a.a.s0.q.a$a */
    /* loaded from: classes.dex */
    public static final class C4593a {

        /* renamed from: a */
        public final int f15940a;

        public C4593a(int i, int i2) {
            this.f15940a = i2;
        }
    }

    /* compiled from: TtmlDecoder.java */
    /* renamed from: e.j.a.a.s0.q.a$b */
    /* loaded from: classes.dex */
    public static final class C4594b {

        /* renamed from: a */
        public final float f15941a;

        /* renamed from: b */
        public final int f15942b;

        /* renamed from: c */
        public final int f15943c;

        public C4594b(float f, int i, int i2) {
            this.f15941a = f;
            this.f15942b = i;
            this.f15943c = i2;
        }
    }

    /* compiled from: TtmlDecoder.java */
    /* renamed from: e.j.a.a.s0.q.a$c */
    /* loaded from: classes.dex */
    public static final class C4595c {

        /* renamed from: a */
        public final int f15944a;

        /* renamed from: b */
        public final int f15945b;

        public C4595c(int i, int i2) {
            this.f15944a = i;
            this.f15945b = i2;
        }
    }

    public TtmlDecoder() {
        super("TtmlDecoder");
        try {
            this.f15939n = XmlPullParserFactory.newInstance();
            this.f15939n.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: b */
    public final C4595c m6817b(XmlPullParser xmlPullParser) {
        String a = XmlPullParserUtil.m6211a(xmlPullParser, "extent");
        if (a == null) {
            return null;
        }
        Matcher matcher = f15935s.matcher(a);
        if (!matcher.matches()) {
            C4646o.m6182d("TtmlDecoder", "Ignoring non-pixel tts extent: " + a);
            return null;
        }
        try {
            return new C4595c(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)));
        } catch (NumberFormatException unused) {
            C4646o.m6182d("TtmlDecoder", "Ignoring malformed tts extent: " + a);
            return null;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder
    /* renamed from: a */
    public TtmlSubtitle mo6694a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        C4594b bVar;
        try {
            XmlPullParser newPullParser = this.f15939n.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            C4595c cVar = null;
            hashMap2.put("", new TtmlRegion(null));
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            C4594b bVar2 = f15937u;
            C4593a aVar = f15938v;
            TtmlSubtitle fVar = null;
            int i2 = 0;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                TtmlNode bVar3 = (TtmlNode) arrayDeque.peek();
                if (i2 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            C4594b a = m6825a(newPullParser);
                            aVar = m6824a(newPullParser, f15938v);
                            cVar = m6817b(newPullParser);
                            bVar = a;
                        } else {
                            cVar = cVar;
                            bVar = bVar2;
                            aVar = aVar;
                        }
                        if (!m6818b(name)) {
                            C4646o.m6183c("TtmlDecoder", "Ignoring unsupported tag: " + newPullParser.getName());
                            i2++;
                            bVar2 = bVar;
                        } else if (CacheEntity.HEAD.equals(name)) {
                            fVar = fVar;
                            bVar2 = bVar;
                            m6819a(newPullParser, hashMap, aVar, cVar, hashMap2, hashMap3);
                        } else {
                            fVar = fVar;
                            bVar2 = bVar;
                            try {
                                TtmlNode a2 = m6822a(newPullParser, bVar3, hashMap2, bVar2);
                                arrayDeque.push(a2);
                                if (bVar3 != null) {
                                    bVar3.m6808a(a2);
                                }
                            } catch (SubtitleDecoderException e) {
                                C4646o.m6184b("TtmlDecoder", "Suppressing parser error", e);
                                i2++;
                            }
                        }
                    } else {
                        if (eventType == 4) {
                            bVar3.m6808a(TtmlNode.m6807a(newPullParser.getText()));
                        } else if (eventType == 3) {
                            fVar = newPullParser.getName().equals("tt") ? new TtmlSubtitle((TtmlNode) arrayDeque.peek(), hashMap, hashMap2, hashMap3) : fVar;
                            arrayDeque.pop();
                            cVar = cVar;
                            aVar = aVar;
                        }
                        fVar = fVar;
                        cVar = cVar;
                        aVar = aVar;
                    }
                } else {
                    if (eventType == 2) {
                        i2++;
                    } else if (eventType == 3) {
                        i2--;
                    }
                    fVar = fVar;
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

    /* renamed from: b */
    public static boolean m6818b(String str) {
        return str.equals("tt") || str.equals(CacheEntity.HEAD) || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals(PictureConfig.IMAGE) || str.equals(CacheEntity.DATA) || str.equals("information");
    }

    /* renamed from: a */
    public final C4594b m6825a(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        float f = 1.0f;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] a = C4643i0.m6260a(attributeValue2, ConstantUtils.PLACEHOLDER_STR_ONE);
            if (a.length == 2) {
                f = Integer.parseInt(a[0]) / Integer.parseInt(a[1]);
            } else {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
        }
        int i = f15937u.f15942b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i = Integer.parseInt(attributeValue3);
        }
        int i2 = f15937u.f15943c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i2 = Integer.parseInt(attributeValue4);
        }
        return new C4594b(parseInt * f, i, i2);
    }

    /* renamed from: a */
    public final C4593a m6824a(XmlPullParser xmlPullParser, C4593a aVar) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = f15936t.matcher(attributeValue);
        if (!matcher.matches()) {
            C4646o.m6182d("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
        try {
            int parseInt = Integer.parseInt(matcher.group(1));
            int parseInt2 = Integer.parseInt(matcher.group(2));
            if (parseInt != 0 && parseInt2 != 0) {
                return new C4593a(parseInt, parseInt2);
            }
            throw new SubtitleDecoderException("Invalid cell resolution " + parseInt + ConstantUtils.PLACEHOLDER_STR_ONE + parseInt2);
        } catch (NumberFormatException unused) {
            C4646o.m6182d("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
    }

    /* renamed from: a */
    public final Map<String, TtmlStyle> m6819a(XmlPullParser xmlPullParser, Map<String, TtmlStyle> map, C4593a aVar, C4595c cVar, Map<String, TtmlRegion> map2, Map<String, String> map3) throws IOException, XmlPullParserException {
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m6207d(xmlPullParser, "style")) {
                String a = XmlPullParserUtil.m6211a(xmlPullParser, "style");
                TtmlStyle a2 = m6821a(xmlPullParser, new TtmlStyle());
                if (a != null) {
                    for (String str : m6828a(a)) {
                        a2.m6793a(map.get(str));
                    }
                }
                if (a2.m6779f() != null) {
                    map.put(a2.m6779f(), a2);
                }
            } else if (XmlPullParserUtil.m6207d(xmlPullParser, "region")) {
                TtmlRegion a3 = m6823a(xmlPullParser, aVar, cVar);
                if (a3 != null) {
                    map2.put(a3.f15958a, a3);
                }
            } else if (XmlPullParserUtil.m6207d(xmlPullParser, "metadata")) {
                m6820a(xmlPullParser, map3);
            }
        } while (!XmlPullParserUtil.m6208c(xmlPullParser, CacheEntity.HEAD));
        return map;
    }

    /* renamed from: a */
    public final void m6820a(XmlPullParser xmlPullParser, Map<String, String> map) throws IOException, XmlPullParserException {
        String a;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m6207d(xmlPullParser, PictureConfig.IMAGE) && (a = XmlPullParserUtil.m6211a(xmlPullParser, Transition.MATCH_ID_STR)) != null) {
                map.put(a, xmlPullParser.nextText());
            }
        } while (!XmlPullParserUtil.m6208c(xmlPullParser, "metadata"));
    }

    /* renamed from: a */
    public final TtmlRegion m6823a(XmlPullParser xmlPullParser, C4593a aVar, C4595c cVar) {
        float parseFloat;
        float parseFloat2;
        float parseFloat3;
        float parseFloat4;
        int i;
        String a = XmlPullParserUtil.m6211a(xmlPullParser, Transition.MATCH_ID_STR);
        if (a == null) {
            return null;
        }
        String a2 = XmlPullParserUtil.m6211a(xmlPullParser, "origin");
        if (a2 != null) {
            Matcher matcher = f15934r.matcher(a2);
            Matcher matcher2 = f15935s.matcher(a2);
            if (matcher.matches()) {
                try {
                    parseFloat2 = Float.parseFloat(matcher.group(1)) / 100.0f;
                    parseFloat = Float.parseFloat(matcher.group(2)) / 100.0f;
                } catch (NumberFormatException unused) {
                    C4646o.m6182d("TtmlDecoder", "Ignoring region with malformed origin: " + a2);
                    return null;
                }
            } else if (!matcher2.matches()) {
                C4646o.m6182d("TtmlDecoder", "Ignoring region with unsupported origin: " + a2);
                return null;
            } else if (cVar == null) {
                C4646o.m6182d("TtmlDecoder", "Ignoring region with missing tts:extent: " + a2);
                return null;
            } else {
                try {
                    int parseInt = Integer.parseInt(matcher2.group(1));
                    int parseInt2 = Integer.parseInt(matcher2.group(2));
                    parseFloat2 = parseInt / cVar.f15944a;
                    parseFloat = parseInt2 / cVar.f15945b;
                } catch (NumberFormatException unused2) {
                    C4646o.m6182d("TtmlDecoder", "Ignoring region with malformed origin: " + a2);
                    return null;
                }
            }
            String a3 = XmlPullParserUtil.m6211a(xmlPullParser, "extent");
            if (a3 != null) {
                Matcher matcher3 = f15934r.matcher(a3);
                Matcher matcher4 = f15935s.matcher(a3);
                if (matcher3.matches()) {
                    try {
                        parseFloat4 = Float.parseFloat(matcher3.group(1)) / 100.0f;
                        parseFloat3 = Float.parseFloat(matcher3.group(2)) / 100.0f;
                    } catch (NumberFormatException unused3) {
                        C4646o.m6182d("TtmlDecoder", "Ignoring region with malformed extent: " + a2);
                        return null;
                    }
                } else if (!matcher4.matches()) {
                    C4646o.m6182d("TtmlDecoder", "Ignoring region with unsupported extent: " + a2);
                    return null;
                } else if (cVar == null) {
                    C4646o.m6182d("TtmlDecoder", "Ignoring region with missing tts:extent: " + a2);
                    return null;
                } else {
                    try {
                        int parseInt3 = Integer.parseInt(matcher4.group(1));
                        int parseInt4 = Integer.parseInt(matcher4.group(2));
                        parseFloat4 = parseInt3 / cVar.f15944a;
                        parseFloat3 = parseInt4 / cVar.f15945b;
                    } catch (NumberFormatException unused4) {
                        C4646o.m6182d("TtmlDecoder", "Ignoring region with malformed extent: " + a2);
                        return null;
                    }
                }
                String a4 = XmlPullParserUtil.m6211a(xmlPullParser, "displayAlign");
                if (a4 != null) {
                    String j = C4643i0.m6219j(a4);
                    char c = 65535;
                    int hashCode = j.hashCode();
                    if (hashCode != -1364013995) {
                        if (hashCode == 92734940 && j.equals("after")) {
                            c = 1;
                        }
                    } else if (j.equals("center")) {
                        c = 0;
                    }
                    if (c == 0) {
                        parseFloat += parseFloat3 / 2.0f;
                        i = 1;
                    } else if (c == 1) {
                        parseFloat += parseFloat3;
                        i = 2;
                    }
                    return new TtmlRegion(a, parseFloat2, parseFloat, 0, i, parseFloat4, 1, 1.0f / aVar.f15940a);
                }
                i = 0;
                return new TtmlRegion(a, parseFloat2, parseFloat, 0, i, parseFloat4, 1, 1.0f / aVar.f15940a);
            }
            C4646o.m6182d("TtmlDecoder", "Ignoring region without an extent");
            return null;
        }
        C4646o.m6182d("TtmlDecoder", "Ignoring region without an origin");
        return null;
    }

    /* renamed from: a */
    public final String[] m6828a(String str) {
        String trim = str.trim();
        return trim.isEmpty() ? new String[0] : C4643i0.m6260a(trim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final TtmlStyle m6821a(XmlPullParser xmlPullParser, TtmlStyle eVar) {
        char c;
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle eVar2 = eVar;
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
                        c = '\b';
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
                    if (attributeName.equals(Transition.MATCH_ID_STR)) {
                        c = 0;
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
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        c = 4;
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
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    if ("style".equals(xmlPullParser.getName())) {
                        eVar2 = m6829a(eVar2);
                        eVar2.m6787b(attributeValue);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    eVar2 = m6829a(eVar2);
                    try {
                        eVar2.m6795a(ColorParser.m6288b(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        C4646o.m6182d("TtmlDecoder", "Failed parsing background value: " + attributeValue);
                        break;
                    }
                case 2:
                    eVar2 = m6829a(eVar2);
                    try {
                        eVar2.m6788b(ColorParser.m6288b(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused2) {
                        C4646o.m6182d("TtmlDecoder", "Failed parsing color value: " + attributeValue);
                        break;
                    }
                case 3:
                    eVar2 = m6829a(eVar2);
                    eVar2.m6791a(attributeValue);
                    break;
                case 4:
                    try {
                        eVar2 = m6829a(eVar2);
                        m6826a(attributeValue, eVar2);
                        break;
                    } catch (SubtitleDecoderException unused3) {
                        C4646o.m6182d("TtmlDecoder", "Failed parsing fontSize value: " + attributeValue);
                        break;
                    }
                case 5:
                    eVar2 = m6829a(eVar2);
                    eVar2.m6790a("bold".equalsIgnoreCase(attributeValue));
                    break;
                case 6:
                    eVar2 = m6829a(eVar2);
                    eVar2.m6786b("italic".equalsIgnoreCase(attributeValue));
                    break;
                case 7:
                    String j = C4643i0.m6219j(attributeValue);
                    switch (j.hashCode()) {
                        case -1364013995:
                            if (j.equals("center")) {
                                c2 = 4;
                                break;
                            }
                            break;
                        case 100571:
                            if (j.equals("end")) {
                                c2 = 3;
                                break;
                            }
                            break;
                        case 3317767:
                            if (j.equals("left")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case 108511772:
                            if (j.equals("right")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case 109757538:
                            if (j.equals("start")) {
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
                                        eVar2 = m6829a(eVar2);
                                        eVar2.m6794a(Layout.Alignment.ALIGN_CENTER);
                                        break;
                                    }
                                } else {
                                    eVar2 = m6829a(eVar2);
                                    eVar2.m6794a(Layout.Alignment.ALIGN_OPPOSITE);
                                    break;
                                }
                            } else {
                                eVar2 = m6829a(eVar2);
                                eVar2.m6794a(Layout.Alignment.ALIGN_OPPOSITE);
                                break;
                            }
                        } else {
                            eVar2 = m6829a(eVar2);
                            eVar2.m6794a(Layout.Alignment.ALIGN_NORMAL);
                            break;
                        }
                    } else {
                        eVar2 = m6829a(eVar2);
                        eVar2.m6794a(Layout.Alignment.ALIGN_NORMAL);
                        break;
                    }
                case '\b':
                    String j2 = C4643i0.m6219j(attributeValue);
                    switch (j2.hashCode()) {
                        case -1461280213:
                            if (j2.equals("nounderline")) {
                                c2 = 3;
                                break;
                            }
                            break;
                        case -1026963764:
                            if (j2.equals("underline")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case 913457136:
                            if (j2.equals("nolinethrough")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case 1679736913:
                            if (j2.equals("linethrough")) {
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
                                    eVar2 = m6829a(eVar2);
                                    eVar2.m6781d(false);
                                    break;
                                }
                            } else {
                                eVar2 = m6829a(eVar2);
                                eVar2.m6781d(true);
                                break;
                            }
                        } else {
                            eVar2 = m6829a(eVar2);
                            eVar2.m6783c(false);
                            break;
                        }
                    } else {
                        eVar2 = m6829a(eVar2);
                        eVar2.m6783c(true);
                        break;
                    }
            }
        }
        return eVar2;
    }

    /* renamed from: a */
    public final TtmlStyle m6829a(TtmlStyle eVar) {
        return eVar == null ? new TtmlStyle() : eVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final TtmlNode m6822a(XmlPullParser xmlPullParser, TtmlNode bVar, Map<String, TtmlRegion> map, C4594b bVar2) throws SubtitleDecoderException {
        long j;
        long j2;
        char c;
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle a = m6821a(xmlPullParser, (TtmlStyle) null);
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
                j3 = m6827a(attributeValue, bVar2);
            } else if (c == 1) {
                j4 = m6827a(attributeValue, bVar2);
            } else if (c == 2) {
                j5 = m6827a(attributeValue, bVar2);
            } else if (c == 3) {
                String[] a2 = m6828a(attributeValue);
                if (a2.length > 0) {
                    strArr = a2;
                }
            } else if (c != 4) {
                if (c == 5 && attributeValue.startsWith("#")) {
                    str2 = attributeValue.substring(1);
                }
            } else if (map.containsKey(attributeValue)) {
                str = attributeValue;
            }
        }
        if (bVar != null) {
            long j6 = bVar.f15949d;
            j = -9223372036854775807L;
            if (j6 != -9223372036854775807L) {
                if (j3 != -9223372036854775807L) {
                    j3 += j6;
                }
                if (j4 != -9223372036854775807L) {
                    j4 += bVar.f15949d;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        if (j4 == j) {
            if (j5 != j) {
                j2 = j5 + j3;
            } else if (bVar != null) {
                long j7 = bVar.f15950e;
                if (j7 != j) {
                    j2 = j7;
                }
            }
            return TtmlNode.m6806a(xmlPullParser.getName(), j3, j2, a, strArr, str, str2);
        }
        j2 = j4;
        return TtmlNode.m6806a(xmlPullParser.getName(), j3, j2, a, strArr, str, str2);
    }

    /* renamed from: a */
    public static void m6826a(String str, TtmlStyle eVar) throws SubtitleDecoderException {
        Matcher matcher;
        String[] a = C4643i0.m6260a(str, "\\s+");
        if (a.length == 1) {
            matcher = f15933q.matcher(str);
        } else if (a.length == 2) {
            matcher = f15933q.matcher(a[1]);
            C4646o.m6182d("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + a.length + InstructionFileId.DOT);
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
                eVar.m6784c(1);
            } else if (c == 1) {
                eVar.m6784c(2);
            } else if (c == 2) {
                eVar.m6784c(3);
            } else {
                throw new SubtitleDecoderException("Invalid unit for fontSize: '" + group + "'.");
            }
            eVar.m6796a(Float.valueOf(matcher.group(1)).floatValue());
            return;
        }
        throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0120  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long m6827a(String str, C4594b bVar) throws SubtitleDecoderException {
        char c;
        double d;
        double d2;
        String group;
        Matcher matcher = f15931o.matcher(str);
        if (matcher.matches()) {
            double parseLong = Long.parseLong(matcher.group(1)) * 3600;
            double parseLong2 = Long.parseLong(matcher.group(2)) * 60;
            Double.isNaN(parseLong);
            Double.isNaN(parseLong2);
            double parseLong3 = Long.parseLong(matcher.group(3));
            Double.isNaN(parseLong3);
            double d3 = parseLong + parseLong2 + parseLong3;
            String group2 = matcher.group(4);
            double d4 = 0.0d;
            double parseDouble = d3 + (group2 != null ? Double.parseDouble(group2) : 0.0d) + (matcher.group(5) != null ? ((float) Long.parseLong(group)) / bVar.f15941a : 0.0d);
            String group3 = matcher.group(6);
            if (group3 != null) {
                double parseLong4 = Long.parseLong(group3);
                double d5 = bVar.f15942b;
                Double.isNaN(parseLong4);
                Double.isNaN(d5);
                double d6 = bVar.f15941a;
                Double.isNaN(d6);
                d4 = (parseLong4 / d5) / d6;
            }
            return (long) ((parseDouble + d4) * 1000000.0d);
        }
        Matcher matcher2 = f15932p.matcher(str);
        if (matcher2.matches()) {
            double parseDouble2 = Double.parseDouble(matcher2.group(1));
            String group4 = matcher2.group(2);
            int hashCode = group4.hashCode();
            if (hashCode == 102) {
                if (group4.equals("f")) {
                    c = 4;
                    if (c != 0) {
                    }
                    parseDouble2 *= d;
                    return (long) (parseDouble2 * 1000000.0d);
                }
                c = 65535;
                if (c != 0) {
                }
                parseDouble2 *= d;
                return (long) (parseDouble2 * 1000000.0d);
            } else if (hashCode == 104) {
                if (group4.equals("h")) {
                    c = 0;
                    if (c != 0) {
                    }
                    parseDouble2 *= d;
                    return (long) (parseDouble2 * 1000000.0d);
                }
                c = 65535;
                if (c != 0) {
                }
                parseDouble2 *= d;
                return (long) (parseDouble2 * 1000000.0d);
            } else if (hashCode == 109) {
                if (group4.equals(PaintCompat.EM_STRING)) {
                    c = 1;
                    if (c != 0) {
                    }
                    parseDouble2 *= d;
                    return (long) (parseDouble2 * 1000000.0d);
                }
                c = 65535;
                if (c != 0) {
                }
                parseDouble2 *= d;
                return (long) (parseDouble2 * 1000000.0d);
            } else if (hashCode == 3494) {
                if (group4.equals("ms")) {
                    c = 3;
                    if (c != 0) {
                    }
                    parseDouble2 *= d;
                    return (long) (parseDouble2 * 1000000.0d);
                }
                c = 65535;
                if (c != 0) {
                }
                parseDouble2 *= d;
                return (long) (parseDouble2 * 1000000.0d);
            } else if (hashCode != 115) {
                if (hashCode == 116 && group4.equals("t")) {
                    c = 5;
                    if (c != 0) {
                        d = 3600.0d;
                    } else if (c != 1) {
                        if (c != 2) {
                            if (c == 3) {
                                d2 = 1000.0d;
                            } else if (c == 4) {
                                d2 = bVar.f15941a;
                                Double.isNaN(d2);
                            } else if (c == 5) {
                                d2 = bVar.f15943c;
                                Double.isNaN(d2);
                            }
                            parseDouble2 /= d2;
                        }
                        return (long) (parseDouble2 * 1000000.0d);
                    } else {
                        d = 60.0d;
                    }
                    parseDouble2 *= d;
                    return (long) (parseDouble2 * 1000000.0d);
                }
                c = 65535;
                if (c != 0) {
                }
                parseDouble2 *= d;
                return (long) (parseDouble2 * 1000000.0d);
            } else {
                if (group4.equals("s")) {
                    c = 2;
                    if (c != 0) {
                    }
                    parseDouble2 *= d;
                    return (long) (parseDouble2 * 1000000.0d);
                }
                c = 65535;
                if (c != 0) {
                }
                parseDouble2 *= d;
                return (long) (parseDouble2 * 1000000.0d);
            }
        } else {
            throw new SubtitleDecoderException("Malformed time expression: " + str);
        }
    }
}
