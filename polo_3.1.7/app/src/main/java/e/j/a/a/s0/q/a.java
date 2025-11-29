package e.j.a.a.s0.q;

import android.support.transition.Transition;
import android.text.Layout;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.luck.picture.lib.config.PictureConfig;
import com.lzy.okgo.cache.CacheEntity;
import com.slzhibo.library.utils.ConstantUtils;
import e.j.a.a.w0.i;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.j0;
import e.j.a.a.w0.o;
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
public final class a extends e.j.a.a.s0.c {
    public static final Pattern o = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern p = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern q = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern r = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    public static final Pattern s = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    public static final Pattern t = Pattern.compile("^(\\d+) (\\d+)$");
    public static final b u = new b(30.0f, 1, 1);
    public static final C0107a v = new C0107a(32, 15);
    public final XmlPullParserFactory n;

    /* compiled from: TtmlDecoder.java */
    /* renamed from: e.j.a.a.s0.q.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0107a {

        /* renamed from: a  reason: collision with root package name */
        public final int f10499a;

        public C0107a(int i2, int i3) {
            this.f10499a = i3;
        }
    }

    /* compiled from: TtmlDecoder.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final float f10500a;

        /* renamed from: b  reason: collision with root package name */
        public final int f10501b;

        /* renamed from: c  reason: collision with root package name */
        public final int f10502c;

        public b(float f2, int i2, int i3) {
            this.f10500a = f2;
            this.f10501b = i2;
            this.f10502c = i3;
        }
    }

    /* compiled from: TtmlDecoder.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f10503a;

        /* renamed from: b  reason: collision with root package name */
        public final int f10504b;

        public c(int i2, int i3) {
            this.f10503a = i2;
            this.f10504b = i3;
        }
    }

    public a() {
        super("TtmlDecoder");
        try {
            this.n = XmlPullParserFactory.newInstance();
            this.n.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    public final c b(XmlPullParser xmlPullParser) {
        String a2 = j0.a(xmlPullParser, "extent");
        if (a2 == null) {
            return null;
        }
        Matcher matcher = s.matcher(a2);
        if (!matcher.matches()) {
            o.d("TtmlDecoder", "Ignoring non-pixel tts extent: " + a2);
            return null;
        }
        try {
            return new c(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)));
        } catch (NumberFormatException unused) {
            o.d("TtmlDecoder", "Ignoring malformed tts extent: " + a2);
            return null;
        }
    }

    @Override // e.j.a.a.s0.c
    public f a(byte[] bArr, int i2, boolean z) throws SubtitleDecoderException {
        b bVar;
        try {
            XmlPullParser newPullParser = this.n.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            c cVar = null;
            hashMap2.put("", new e.j.a.a.s0.q.c(null));
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i2), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            b bVar2 = u;
            C0107a aVar = v;
            f fVar = null;
            int i3 = 0;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                e.j.a.a.s0.q.b bVar3 = (e.j.a.a.s0.q.b) arrayDeque.peek();
                if (i3 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            b a2 = a(newPullParser);
                            aVar = a(newPullParser, v);
                            cVar = b(newPullParser);
                            bVar = a2;
                        } else {
                            cVar = cVar;
                            bVar = bVar2;
                            aVar = aVar;
                        }
                        if (!b(name)) {
                            o.c("TtmlDecoder", "Ignoring unsupported tag: " + newPullParser.getName());
                            i3++;
                            bVar2 = bVar;
                        } else if (CacheEntity.HEAD.equals(name)) {
                            fVar = fVar;
                            bVar2 = bVar;
                            a(newPullParser, hashMap, aVar, cVar, hashMap2, hashMap3);
                        } else {
                            fVar = fVar;
                            bVar2 = bVar;
                            try {
                                e.j.a.a.s0.q.b a3 = a(newPullParser, bVar3, hashMap2, bVar2);
                                arrayDeque.push(a3);
                                if (bVar3 != null) {
                                    bVar3.a(a3);
                                }
                            } catch (SubtitleDecoderException e2) {
                                o.b("TtmlDecoder", "Suppressing parser error", e2);
                                i3++;
                            }
                        }
                    } else {
                        if (eventType == 4) {
                            bVar3.a(e.j.a.a.s0.q.b.a(newPullParser.getText()));
                        } else if (eventType == 3) {
                            fVar = newPullParser.getName().equals("tt") ? new f((e.j.a.a.s0.q.b) arrayDeque.peek(), hashMap, hashMap2, hashMap3) : fVar;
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
                        i3++;
                    } else if (eventType == 3) {
                        i3--;
                    }
                    fVar = fVar;
                }
                newPullParser.next();
            }
            return fVar;
        } catch (IOException e3) {
            throw new IllegalStateException("Unexpected error when reading input.", e3);
        } catch (XmlPullParserException e4) {
            throw new SubtitleDecoderException("Unable to decode source", e4);
        }
    }

    public static boolean b(String str) {
        return str.equals("tt") || str.equals(CacheEntity.HEAD) || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals(PictureConfig.IMAGE) || str.equals(CacheEntity.DATA) || str.equals("information");
    }

    public final b a(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        float f2 = 1.0f;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] a2 = i0.a(attributeValue2, ConstantUtils.PLACEHOLDER_STR_ONE);
            if (a2.length == 2) {
                f2 = Integer.parseInt(a2[0]) / Integer.parseInt(a2[1]);
            } else {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
        }
        int i2 = u.f10501b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        int i3 = u.f10502c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i3 = Integer.parseInt(attributeValue4);
        }
        return new b(parseInt * f2, i2, i3);
    }

    public final C0107a a(XmlPullParser xmlPullParser, C0107a aVar) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = t.matcher(attributeValue);
        if (!matcher.matches()) {
            o.d("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
        try {
            int parseInt = Integer.parseInt(matcher.group(1));
            int parseInt2 = Integer.parseInt(matcher.group(2));
            if (parseInt != 0 && parseInt2 != 0) {
                return new C0107a(parseInt, parseInt2);
            }
            throw new SubtitleDecoderException("Invalid cell resolution " + parseInt + ConstantUtils.PLACEHOLDER_STR_ONE + parseInt2);
        } catch (NumberFormatException unused) {
            o.d("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
    }

    public final Map<String, e> a(XmlPullParser xmlPullParser, Map<String, e> map, C0107a aVar, c cVar, Map<String, e.j.a.a.s0.q.c> map2, Map<String, String> map3) throws IOException, XmlPullParserException {
        do {
            xmlPullParser.next();
            if (j0.d(xmlPullParser, "style")) {
                String a2 = j0.a(xmlPullParser, "style");
                e a3 = a(xmlPullParser, new e());
                if (a2 != null) {
                    for (String str : a(a2)) {
                        a3.a(map.get(str));
                    }
                }
                if (a3.f() != null) {
                    map.put(a3.f(), a3);
                }
            } else if (j0.d(xmlPullParser, "region")) {
                e.j.a.a.s0.q.c a4 = a(xmlPullParser, aVar, cVar);
                if (a4 != null) {
                    map2.put(a4.f10514a, a4);
                }
            } else if (j0.d(xmlPullParser, "metadata")) {
                a(xmlPullParser, map3);
            }
        } while (!j0.c(xmlPullParser, CacheEntity.HEAD));
        return map;
    }

    public final void a(XmlPullParser xmlPullParser, Map<String, String> map) throws IOException, XmlPullParserException {
        String a2;
        do {
            xmlPullParser.next();
            if (j0.d(xmlPullParser, PictureConfig.IMAGE) && (a2 = j0.a(xmlPullParser, Transition.MATCH_ID_STR)) != null) {
                map.put(a2, xmlPullParser.nextText());
            }
        } while (!j0.c(xmlPullParser, "metadata"));
    }

    public final e.j.a.a.s0.q.c a(XmlPullParser xmlPullParser, C0107a aVar, c cVar) {
        float parseFloat;
        float parseFloat2;
        float parseFloat3;
        float parseFloat4;
        int i2;
        String a2 = j0.a(xmlPullParser, Transition.MATCH_ID_STR);
        if (a2 == null) {
            return null;
        }
        String a3 = j0.a(xmlPullParser, "origin");
        if (a3 != null) {
            Matcher matcher = r.matcher(a3);
            Matcher matcher2 = s.matcher(a3);
            if (matcher.matches()) {
                try {
                    parseFloat2 = Float.parseFloat(matcher.group(1)) / 100.0f;
                    parseFloat = Float.parseFloat(matcher.group(2)) / 100.0f;
                } catch (NumberFormatException unused) {
                    o.d("TtmlDecoder", "Ignoring region with malformed origin: " + a3);
                    return null;
                }
            } else if (!matcher2.matches()) {
                o.d("TtmlDecoder", "Ignoring region with unsupported origin: " + a3);
                return null;
            } else if (cVar == null) {
                o.d("TtmlDecoder", "Ignoring region with missing tts:extent: " + a3);
                return null;
            } else {
                try {
                    int parseInt = Integer.parseInt(matcher2.group(1));
                    int parseInt2 = Integer.parseInt(matcher2.group(2));
                    parseFloat2 = parseInt / cVar.f10503a;
                    parseFloat = parseInt2 / cVar.f10504b;
                } catch (NumberFormatException unused2) {
                    o.d("TtmlDecoder", "Ignoring region with malformed origin: " + a3);
                    return null;
                }
            }
            String a4 = j0.a(xmlPullParser, "extent");
            if (a4 != null) {
                Matcher matcher3 = r.matcher(a4);
                Matcher matcher4 = s.matcher(a4);
                if (matcher3.matches()) {
                    try {
                        parseFloat4 = Float.parseFloat(matcher3.group(1)) / 100.0f;
                        parseFloat3 = Float.parseFloat(matcher3.group(2)) / 100.0f;
                    } catch (NumberFormatException unused3) {
                        o.d("TtmlDecoder", "Ignoring region with malformed extent: " + a3);
                        return null;
                    }
                } else if (!matcher4.matches()) {
                    o.d("TtmlDecoder", "Ignoring region with unsupported extent: " + a3);
                    return null;
                } else if (cVar == null) {
                    o.d("TtmlDecoder", "Ignoring region with missing tts:extent: " + a3);
                    return null;
                } else {
                    try {
                        int parseInt3 = Integer.parseInt(matcher4.group(1));
                        int parseInt4 = Integer.parseInt(matcher4.group(2));
                        parseFloat4 = parseInt3 / cVar.f10503a;
                        parseFloat3 = parseInt4 / cVar.f10504b;
                    } catch (NumberFormatException unused4) {
                        o.d("TtmlDecoder", "Ignoring region with malformed extent: " + a3);
                        return null;
                    }
                }
                String a5 = j0.a(xmlPullParser, "displayAlign");
                if (a5 != null) {
                    String j = i0.j(a5);
                    char c2 = 65535;
                    int hashCode = j.hashCode();
                    if (hashCode != -1364013995) {
                        if (hashCode == 92734940 && j.equals("after")) {
                            c2 = 1;
                        }
                    } else if (j.equals("center")) {
                        c2 = 0;
                    }
                    if (c2 == 0) {
                        parseFloat += parseFloat3 / 2.0f;
                        i2 = 1;
                    } else if (c2 == 1) {
                        parseFloat += parseFloat3;
                        i2 = 2;
                    }
                    return new e.j.a.a.s0.q.c(a2, parseFloat2, parseFloat, 0, i2, parseFloat4, 1, 1.0f / aVar.f10499a);
                }
                i2 = 0;
                return new e.j.a.a.s0.q.c(a2, parseFloat2, parseFloat, 0, i2, parseFloat4, 1, 1.0f / aVar.f10499a);
            }
            o.d("TtmlDecoder", "Ignoring region without an extent");
            return null;
        }
        o.d("TtmlDecoder", "Ignoring region without an origin");
        return null;
    }

    public final String[] a(String str) {
        String trim = str.trim();
        return trim.isEmpty() ? new String[0] : i0.a(trim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final e a(XmlPullParser xmlPullParser, e eVar) {
        char c2;
        int attributeCount = xmlPullParser.getAttributeCount();
        e eVar2 = eVar;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            String attributeValue = xmlPullParser.getAttributeValue(i2);
            String attributeName = xmlPullParser.getAttributeName(i2);
            char c3 = 65535;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals("fontStyle")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3355:
                    if (attributeName.equals(Transition.MATCH_ID_STR)) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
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
                        eVar2 = a(eVar2);
                        eVar2.b(attributeValue);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    eVar2 = a(eVar2);
                    try {
                        eVar2.a(i.b(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        o.d("TtmlDecoder", "Failed parsing background value: " + attributeValue);
                        break;
                    }
                case 2:
                    eVar2 = a(eVar2);
                    try {
                        eVar2.b(i.b(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused2) {
                        o.d("TtmlDecoder", "Failed parsing color value: " + attributeValue);
                        break;
                    }
                case 3:
                    eVar2 = a(eVar2);
                    eVar2.a(attributeValue);
                    break;
                case 4:
                    try {
                        eVar2 = a(eVar2);
                        a(attributeValue, eVar2);
                        break;
                    } catch (SubtitleDecoderException unused3) {
                        o.d("TtmlDecoder", "Failed parsing fontSize value: " + attributeValue);
                        break;
                    }
                case 5:
                    eVar2 = a(eVar2);
                    eVar2.a("bold".equalsIgnoreCase(attributeValue));
                    break;
                case 6:
                    eVar2 = a(eVar2);
                    eVar2.b("italic".equalsIgnoreCase(attributeValue));
                    break;
                case 7:
                    String j = i0.j(attributeValue);
                    switch (j.hashCode()) {
                        case -1364013995:
                            if (j.equals("center")) {
                                c3 = 4;
                                break;
                            }
                            break;
                        case 100571:
                            if (j.equals("end")) {
                                c3 = 3;
                                break;
                            }
                            break;
                        case 3317767:
                            if (j.equals("left")) {
                                c3 = 0;
                                break;
                            }
                            break;
                        case 108511772:
                            if (j.equals("right")) {
                                c3 = 2;
                                break;
                            }
                            break;
                        case 109757538:
                            if (j.equals("start")) {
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
                                        eVar2 = a(eVar2);
                                        eVar2.a(Layout.Alignment.ALIGN_CENTER);
                                        break;
                                    }
                                } else {
                                    eVar2 = a(eVar2);
                                    eVar2.a(Layout.Alignment.ALIGN_OPPOSITE);
                                    break;
                                }
                            } else {
                                eVar2 = a(eVar2);
                                eVar2.a(Layout.Alignment.ALIGN_OPPOSITE);
                                break;
                            }
                        } else {
                            eVar2 = a(eVar2);
                            eVar2.a(Layout.Alignment.ALIGN_NORMAL);
                            break;
                        }
                    } else {
                        eVar2 = a(eVar2);
                        eVar2.a(Layout.Alignment.ALIGN_NORMAL);
                        break;
                    }
                case '\b':
                    String j2 = i0.j(attributeValue);
                    switch (j2.hashCode()) {
                        case -1461280213:
                            if (j2.equals("nounderline")) {
                                c3 = 3;
                                break;
                            }
                            break;
                        case -1026963764:
                            if (j2.equals("underline")) {
                                c3 = 2;
                                break;
                            }
                            break;
                        case 913457136:
                            if (j2.equals("nolinethrough")) {
                                c3 = 1;
                                break;
                            }
                            break;
                        case 1679736913:
                            if (j2.equals("linethrough")) {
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
                                    eVar2 = a(eVar2);
                                    eVar2.d(false);
                                    break;
                                }
                            } else {
                                eVar2 = a(eVar2);
                                eVar2.d(true);
                                break;
                            }
                        } else {
                            eVar2 = a(eVar2);
                            eVar2.c(false);
                            break;
                        }
                    } else {
                        eVar2 = a(eVar2);
                        eVar2.c(true);
                        break;
                    }
            }
        }
        return eVar2;
    }

    public final e a(e eVar) {
        return eVar == null ? new e() : eVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final e.j.a.a.s0.q.b a(XmlPullParser xmlPullParser, e.j.a.a.s0.q.b bVar, Map<String, e.j.a.a.s0.q.c> map, b bVar2) throws SubtitleDecoderException {
        long j;
        long j2;
        char c2;
        int attributeCount = xmlPullParser.getAttributeCount();
        e a2 = a(xmlPullParser, (e) null);
        String str = "";
        String str2 = null;
        String[] strArr = null;
        long j3 = -9223372036854775807L;
        long j4 = -9223372036854775807L;
        long j5 = -9223372036854775807L;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            String attributeName = xmlPullParser.getAttributeName(i2);
            String attributeValue = xmlPullParser.getAttributeValue(i2);
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals("region")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 99841:
                    if (attributeName.equals("dur")) {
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
                    if (attributeName.equals("begin")) {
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
                case 1292595405:
                    if (attributeName.equals("backgroundImage")) {
                        c2 = 5;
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
                String[] a3 = a(attributeValue);
                if (a3.length > 0) {
                    strArr = a3;
                }
            } else if (c2 != 4) {
                if (c2 == 5 && attributeValue.startsWith("#")) {
                    str2 = attributeValue.substring(1);
                }
            } else if (map.containsKey(attributeValue)) {
                str = attributeValue;
            }
        }
        if (bVar != null) {
            long j6 = bVar.f10508d;
            j = -9223372036854775807L;
            if (j6 != -9223372036854775807L) {
                if (j3 != -9223372036854775807L) {
                    j3 += j6;
                }
                if (j4 != -9223372036854775807L) {
                    j4 += bVar.f10508d;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        if (j4 == j) {
            if (j5 != j) {
                j2 = j5 + j3;
            } else if (bVar != null) {
                long j7 = bVar.f10509e;
                if (j7 != j) {
                    j2 = j7;
                }
            }
            return e.j.a.a.s0.q.b.a(xmlPullParser.getName(), j3, j2, a2, strArr, str, str2);
        }
        j2 = j4;
        return e.j.a.a.s0.q.b.a(xmlPullParser.getName(), j3, j2, a2, strArr, str, str2);
    }

    public static void a(String str, e eVar) throws SubtitleDecoderException {
        Matcher matcher;
        String[] a2 = i0.a(str, "\\s+");
        if (a2.length == 1) {
            matcher = q.matcher(str);
        } else if (a2.length == 2) {
            matcher = q.matcher(a2[1]);
            o.d("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + a2.length + InstructionFileId.DOT);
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
                eVar.c(1);
            } else if (c2 == 1) {
                eVar.c(2);
            } else if (c2 == 2) {
                eVar.c(3);
            } else {
                throw new SubtitleDecoderException("Invalid unit for fontSize: '" + group + "'.");
            }
            eVar.a(Float.valueOf(matcher.group(1)).floatValue());
            return;
        }
        throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long a(java.lang.String r14, e.j.a.a.s0.q.a.b r15) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.s0.q.a.a(java.lang.String, e.j.a.a.s0.q.a$b):long");
    }
}
