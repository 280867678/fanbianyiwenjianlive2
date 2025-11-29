package tencent.p557r6;

import android.text.Layout;
import android.util.Log;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import tencent.p340k6.SimpleSubtitleDecoder;
import tencent.p340k6.Subtitle;
import tencent.p340k6.SubtitleDecoderException;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.r6.c */
/* loaded from: classes.dex */
public final class TtmlDecoder extends SimpleSubtitleDecoder {

    /* renamed from: o */
    public static final Pattern f18568o = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: p */
    public static final Pattern f18569p = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: q */
    public static final Pattern f18570q = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: r */
    public static final Pattern f18571r = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: s */
    public static final Pattern f18572s = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: t */
    public static final Pattern f18573t = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* renamed from: u */
    public static final Pattern f18574u = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: v */
    public static final C4761b f18575v = new C4761b(30.0f, 1, 1);

    /* renamed from: w */
    public static final C4760a f18576w = new C4760a(32, 15);

    /* renamed from: n */
    public final XmlPullParserFactory f18577n;

    /* compiled from: TtmlDecoder.java */
    /* renamed from: tencent.r6.c$a */
    /* loaded from: classes.dex */
    public static final class C4760a {

        /* renamed from: a */
        public final int f18578a;

        public C4760a(int i, int i2) {
            this.f18578a = i2;
        }
    }

    /* compiled from: TtmlDecoder.java */
    /* renamed from: tencent.r6.c$b */
    /* loaded from: classes.dex */
    public static final class C4761b {

        /* renamed from: a */
        public final float f18579a;

        /* renamed from: b */
        public final int f18580b;

        /* renamed from: c */
        public final int f18581c;

        public C4761b(float f, int i, int i2) {
            this.f18579a = f;
            this.f18580b = i;
            this.f18581c = i2;
        }
    }

    /* compiled from: TtmlDecoder.java */
    /* renamed from: tencent.r6.c$c */
    /* loaded from: classes.dex */
    public static final class C4762c {

        /* renamed from: a */
        public final int f18582a;

        /* renamed from: b */
        public final int f18583b;

        public C4762c(int i, int i2) {
            this.f18582a = i;
            this.f18583b = i2;
        }
    }

    public TtmlDecoder() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.f18577n = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: k */
    public static TtmlStyle m4409k(TtmlStyle fVar) {
        return fVar == null ? new TtmlStyle() : fVar;
    }

    /* renamed from: l */
    public static boolean m4408l(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals(UMCommonContent.f4352ao) || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    /* renamed from: m */
    public static Layout.Alignment m4407m(String str) {
        String w0 = AnimatorSetCompat.m2309w0(str);
        w0.hashCode();
        char c = 65535;
        switch (w0.hashCode()) {
            case -1364013995:
                if (w0.equals("center")) {
                    c = 0;
                    break;
                }
                break;
            case 100571:
                if (w0.equals("end")) {
                    c = 1;
                    break;
                }
                break;
            case 3317767:
                if (w0.equals("left")) {
                    c = 2;
                    break;
                }
                break;
            case 108511772:
                if (w0.equals("right")) {
                    c = 3;
                    break;
                }
                break;
            case 109757538:
                if (w0.equals("start")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return Layout.Alignment.ALIGN_CENTER;
            case 1:
            case 3:
                return Layout.Alignment.ALIGN_OPPOSITE;
            case 2:
            case 4:
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    /* renamed from: n */
    public static C4760a m4406n(XmlPullParser xmlPullParser, C4760a aVar) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = f18574u.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return aVar;
        }
        try {
            String group = matcher.group(1);
            Objects.requireNonNull(group);
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            Objects.requireNonNull(group2);
            int parseInt2 = Integer.parseInt(group2);
            if (parseInt != 0 && parseInt2 != 0) {
                return new C4760a(parseInt, parseInt2);
            }
            StringBuilder sb = new StringBuilder(47);
            sb.append("Invalid cell resolution ");
            sb.append(parseInt);
            sb.append(" ");
            sb.append(parseInt2);
            throw new SubtitleDecoderException(sb.toString());
        } catch (NumberFormatException unused) {
            Log.w("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return aVar;
        }
    }

    /* renamed from: o */
    public static void m4405o(String str, TtmlStyle fVar) {
        Matcher matcher;
        int i = C6958m0.f26345a;
        String[] split = str.split("\\s+", -1);
        if (split.length == 1) {
            matcher = f18570q.matcher(str);
        } else if (split.length == 2) {
            matcher = f18570q.matcher(split[1]);
            Log.w("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            int length = split.length;
            StringBuilder sb = new StringBuilder(52);
            sb.append("Invalid number of entries for fontSize: ");
            sb.append(length);
            sb.append(".");
            throw new SubtitleDecoderException(sb.toString());
        }
        if (matcher.matches()) {
            String group = matcher.group(3);
            Objects.requireNonNull(group);
            group.hashCode();
            char c = 65535;
            switch (group.hashCode()) {
                case 37:
                    if (group.equals("%")) {
                        c = 0;
                        break;
                    }
                    break;
                case 3240:
                    if (group.equals("em")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3592:
                    if (group.equals("px")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    fVar.f18616j = 3;
                    break;
                case 1:
                    fVar.f18616j = 2;
                    break;
                case 2:
                    fVar.f18616j = 1;
                    break;
                default:
                    throw new SubtitleDecoderException(outline.m3603s(group.length() + 30, "Invalid unit for fontSize: '", group, "'."));
            }
            String group2 = matcher.group(1);
            Objects.requireNonNull(group2);
            fVar.f18617k = Float.parseFloat(group2);
            return;
        }
        throw new SubtitleDecoderException(outline.m3603s(str.length() + 36, "Invalid expression for fontSize: '", str, "'."));
    }

    /* renamed from: p */
    public static C4761b m4404p(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        float f = 1.0f;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i = C6958m0.f26345a;
            String[] split = attributeValue2.split(" ", -1);
            if (split.length == 2) {
                f = Integer.parseInt(split[0]) / Integer.parseInt(split[1]);
            } else {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
        }
        C4761b bVar = f18575v;
        int i2 = bVar.f18580b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        int i3 = bVar.f18581c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i3 = Integer.parseInt(attributeValue4);
        }
        return new C4761b(parseInt * f, i2, i3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:112:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ae  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map<java.lang.String, tencent.p557r6.TtmlStyle> m4403q(org.xmlpull.v1.XmlPullParser r19, java.util.Map<java.lang.String, tencent.p557r6.TtmlStyle> r20, tencent.p557r6.TtmlDecoder.C4760a r21, tencent.p557r6.TtmlDecoder.C4762c r22, java.util.Map<java.lang.String, tencent.p557r6.TtmlRegion> r23, java.util.Map<java.lang.String, java.lang.String> r24) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p557r6.TtmlDecoder.m4403q(org.xmlpull.v1.XmlPullParser, java.util.Map, tencent.r6.c$a, tencent.r6.c$c, java.util.Map, java.util.Map):java.util.Map");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: r */
    public static TtmlNode m4402r(XmlPullParser xmlPullParser, TtmlNode dVar, Map<String, TtmlRegion> map, C4761b bVar) {
        long j;
        long j2;
        char c;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle s = m4401s(xmlPullParser2, null);
        String str = "";
        String str2 = null;
        long j3 = -9223372036854775807L;
        long j4 = -9223372036854775807L;
        long j5 = -9223372036854775807L;
        String[] strArr = null;
        int i = 0;
        while (i < attributeCount) {
            String attributeName = xmlPullParser2.getAttributeName(i);
            String attributeValue = xmlPullParser2.getAttributeValue(i);
            attributeName.hashCode();
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals("region")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 99841:
                    if (attributeName.equals("dur")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 100571:
                    if (attributeName.equals("end")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 93616297:
                    if (attributeName.equals("begin")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 109780401:
                    if (attributeName.equals("style")) {
                        c = 4;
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
            if (c != 0) {
                if (c == 1) {
                    j5 = m4399u(attributeValue, bVar);
                } else if (c == 2) {
                    j4 = m4399u(attributeValue, bVar);
                } else if (c == 3) {
                    j3 = m4399u(attributeValue, bVar);
                } else if (c == 4) {
                    String[] t = m4400t(attributeValue);
                    if (t.length > 0) {
                        strArr = t;
                    }
                } else if (c == 5 && attributeValue.startsWith("#")) {
                    str2 = attributeValue.substring(1);
                }
            } else if (map.containsKey(attributeValue)) {
                str = attributeValue;
            }
            i++;
            xmlPullParser2 = xmlPullParser;
        }
        if (dVar != null) {
            long j6 = dVar.f18587d;
            j = -9223372036854775807L;
            if (j6 != -9223372036854775807L) {
                if (j3 != -9223372036854775807L) {
                    j3 += j6;
                }
                if (j4 != -9223372036854775807L) {
                    j4 += j6;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        if (j4 == j) {
            if (j5 != j) {
                j2 = j3 + j5;
            } else if (dVar != null) {
                long j7 = dVar.f18588e;
                if (j7 != j) {
                    j2 = j7;
                }
            }
            return new TtmlNode(xmlPullParser.getName(), null, j3, j2, s, strArr, str, str2, dVar);
        }
        j2 = j4;
        return new TtmlNode(xmlPullParser.getName(), null, j3, j2, s, strArr, str, str2, dVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01e8, code lost:
        if (r5.equals("auto") != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x041c, code lost:
        if (r5.equals("linethrough") == false) goto L215;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c0  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p557r6.TtmlStyle m4401s(org.xmlpull.v1.XmlPullParser r16, tencent.p557r6.TtmlStyle r17) {
        /*
            Method dump skipped, instructions count: 1322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p557r6.TtmlDecoder.m4401s(org.xmlpull.v1.XmlPullParser, tencent.r6.f):tencent.r6.f");
    }

    /* renamed from: t */
    public static String[] m4400t(String str) {
        String trim = str.trim();
        if (trim.isEmpty()) {
            return new String[0];
        }
        int i = C6958m0.f26345a;
        return trim.split("\\s+", -1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00aa, code lost:
        if (r13.equals("ms") == false) goto L21;
     */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long m4399u(java.lang.String r13, tencent.p557r6.TtmlDecoder.C4761b r14) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p557r6.TtmlDecoder.m4399u(java.lang.String, tencent.r6.c$b):long");
    }

    /* renamed from: v */
    public static C4762c m4398v(XmlPullParser xmlPullParser) {
        String I = C5817h0.m2511I(xmlPullParser, "extent");
        if (I == null) {
            return null;
        }
        Matcher matcher = f18573t.matcher(I);
        if (!matcher.matches()) {
            Log.w("TtmlDecoder", I.length() != 0 ? "Ignoring non-pixel tts extent: ".concat(I) : new String("Ignoring non-pixel tts extent: "));
            return null;
        }
        try {
            String group = matcher.group(1);
            Objects.requireNonNull(group);
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            Objects.requireNonNull(group2);
            return new C4762c(parseInt, Integer.parseInt(group2));
        } catch (NumberFormatException unused) {
            Log.w("TtmlDecoder", I.length() != 0 ? "Ignoring malformed tts extent: ".concat(I) : new String("Ignoring malformed tts extent: "));
            return null;
        }
    }

    @Override // tencent.p340k6.SimpleSubtitleDecoder
    /* renamed from: j */
    public Subtitle mo3397j(byte[] bArr, int i, boolean z) {
        C4761b bVar;
        try {
            XmlPullParser newPullParser = this.f18577n.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new TtmlRegion("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            C4762c cVar = null;
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            C4761b bVar2 = f18575v;
            C4760a aVar = f18576w;
            int i2 = 0;
            TtmlSubtitle gVar = null;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                TtmlNode dVar = (TtmlNode) arrayDeque.peek();
                if (i2 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            bVar2 = m4404p(newPullParser);
                            aVar = m4406n(newPullParser, f18576w);
                            cVar = m4398v(newPullParser);
                        }
                        C4762c cVar2 = cVar;
                        C4761b bVar3 = bVar2;
                        C4760a aVar2 = aVar;
                        if (!m4408l(name)) {
                            String valueOf = String.valueOf(newPullParser.getName());
                            Log.i("TtmlDecoder", valueOf.length() != 0 ? "Ignoring unsupported tag: ".concat(valueOf) : new String("Ignoring unsupported tag: "));
                            i2++;
                            bVar = bVar3;
                        } else if ("head".equals(name)) {
                            bVar = bVar3;
                            m4403q(newPullParser, hashMap, aVar2, cVar2, hashMap2, hashMap3);
                        } else {
                            bVar = bVar3;
                            try {
                                TtmlNode r = m4402r(newPullParser, dVar, hashMap2, bVar);
                                arrayDeque.push(r);
                                if (dVar != null) {
                                    dVar.m4397a(r);
                                }
                            } catch (SubtitleDecoderException e) {
                                tencent.p774y6.Log.m583d("TtmlDecoder", "Suppressing parser error", e);
                                i2++;
                            }
                        }
                        bVar2 = bVar;
                        cVar = cVar2;
                        aVar = aVar2;
                    } else if (eventType == 4) {
                        Objects.requireNonNull(dVar);
                        TtmlNode b = TtmlNode.m4396b(newPullParser.getText());
                        if (dVar.f18596m == null) {
                            dVar.f18596m = new ArrayList();
                        }
                        dVar.f18596m.add(b);
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals("tt")) {
                            TtmlNode dVar2 = (TtmlNode) arrayDeque.peek();
                            Objects.requireNonNull(dVar2);
                            gVar = new TtmlSubtitle(dVar2, hashMap, hashMap2, hashMap3);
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
            if (gVar != null) {
                return gVar;
            }
            throw new SubtitleDecoderException("No TTML subtitles found");
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new SubtitleDecoderException("Unable to decode source", e3);
        }
    }
}
