package com.google.android.exoplayer2.source.dash.p319l;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import com.google.android.exoplayer2.source.dash.p319l.AbstractC4295j;
import com.google.android.exoplayer2.upstream.C4529h0;
import com.just.agentweb.AgentWebPermissions;
import com.p380uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1953l;
import p063c.p118i.p119a.p120a.p142k2.p144j.C2124a;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2474o0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2478q0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2488x;
import p063c.p118i.p182b.p183a.C2641c;
import p063c.p118i.p182b.p184b.AbstractC2734q;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.source.dash.l.c */
/* loaded from: classes.dex */
public class C4284c extends DefaultHandler implements C4529h0.AbstractC4530a<C4283b> {

    /* renamed from: a */
    private static final Pattern f16066a = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* renamed from: b */
    private static final Pattern f16067b = Pattern.compile("CC([1-4])=.*");

    /* renamed from: c */
    private static final Pattern f16068c = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: d */
    private static final int[] f16069d = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* renamed from: e */
    private final XmlPullParserFactory f16070e;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.exoplayer2.source.dash.l.c$a */
    /* loaded from: classes.dex */
    public static final class C4285a {

        /* renamed from: a */
        public final C2521v0 f16071a;

        /* renamed from: b */
        public final String f16072b;

        /* renamed from: c */
        public final AbstractC4295j f16073c;

        /* renamed from: d */
        public final String f16074d;

        /* renamed from: e */
        public final ArrayList<C1836t.C1838b> f16075e;

        /* renamed from: f */
        public final ArrayList<C4286d> f16076f;

        /* renamed from: g */
        public final long f16077g;

        public C4285a(C2521v0 c2521v0, String str, AbstractC4295j abstractC4295j, String str2, ArrayList<C1836t.C1838b> arrayList, ArrayList<C4286d> arrayList2, long j) {
            this.f16071a = c2521v0;
            this.f16072b = str;
            this.f16073c = abstractC4295j;
            this.f16074d = str2;
            this.f16075e = arrayList;
            this.f16076f = arrayList2;
            this.f16077g = j;
        }
    }

    public C4284c() {
        try {
            this.f16070e = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: B */
    protected static int m12123B(List<C4286d> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            C4286d c4286d = list.get(i);
            if ("urn:scte:dash:cc:cea-608:2015".equals(c4286d.f16078a) && (str = c4286d.f16079b) != null) {
                Matcher matcher = f16067b.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                String valueOf = String.valueOf(c4286d.f16079b);
                C2485u.m17296h("MpdParser", valueOf.length() != 0 ? "Unable to parse CEA-608 channel number from: ".concat(valueOf) : new String("Unable to parse CEA-608 channel number from: "));
            }
        }
        return -1;
    }

    /* renamed from: C */
    protected static int m12122C(List<C4286d> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            C4286d c4286d = list.get(i);
            if ("urn:scte:dash:cc:cea-708:2015".equals(c4286d.f16078a) && (str = c4286d.f16079b) != null) {
                Matcher matcher = f16068c.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                String valueOf = String.valueOf(c4286d.f16079b);
                C2485u.m17296h("MpdParser", valueOf.length() != 0 ? "Unable to parse CEA-708 service block number from: ".concat(valueOf) : new String("Unable to parse CEA-708 service block number from: "));
            }
        }
        return -1;
    }

    /* renamed from: G */
    protected static long m12118G(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : C2476p0.m17448D0(attributeValue);
    }

    /* renamed from: H */
    protected static C4286d m12117H(XmlPullParser xmlPullParser, String str) {
        String m12076l0 = m12076l0(xmlPullParser, "schemeIdUri", "");
        String m12076l02 = m12076l0(xmlPullParser, "value", null);
        String m12076l03 = m12076l0(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!C2478q0.m17338d(xmlPullParser, str));
        return new C4286d(m12076l0, m12076l02, m12076l03);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: I */
    protected static int m12116I(XmlPullParser xmlPullParser) {
        char c;
        String m17414U0 = C2476p0.m17414U0(xmlPullParser.getAttributeValue(null, "value"));
        if (m17414U0 == null) {
            return -1;
        }
        switch (m17414U0.hashCode()) {
            case 1596796:
                if (m17414U0.equals("4000")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 2937391:
                if (m17414U0.equals("a000")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 3094035:
                if (m17414U0.equals("f801")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 3133436:
                if (m17414U0.equals("fa01")) {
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
                return 1;
            case 1:
                return 2;
            case 2:
                return 6;
            case 3:
                return 8;
            default:
                return -1;
        }
    }

    /* renamed from: J */
    protected static long m12115J(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : C2476p0.m17446E0(attributeValue);
    }

    /* renamed from: K */
    protected static String m12114K(List<C4286d> list) {
        for (int i = 0; i < list.size(); i++) {
            C4286d c4286d = list.get(i);
            String str = c4286d.f16078a;
            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) && "JOC".equals(c4286d.f16079b)) {
                return "audio/eac3-joc";
            }
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && "ec+3".equals(c4286d.f16079b)) {
                return "audio/eac3-joc";
            }
        }
        return "audio/eac3";
    }

    /* renamed from: O */
    protected static float m12110O(XmlPullParser xmlPullParser, String str, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? f : Float.parseFloat(attributeValue);
    }

    /* renamed from: P */
    protected static float m12109P(XmlPullParser xmlPullParser, float f) {
        String group;
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = f16066a.matcher(attributeValue);
            if (!matcher.matches()) {
                return f;
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            float f2 = parseInt;
            return !TextUtils.isEmpty(matcher.group(2)) ? f2 / Integer.parseInt(group) : f2;
        }
        return f;
    }

    /* renamed from: R */
    protected static int m12107R(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i : Integer.parseInt(attributeValue);
    }

    /* renamed from: T */
    protected static long m12105T(List<C4286d> list) {
        for (int i = 0; i < list.size(); i++) {
            C4286d c4286d = list.get(i);
            if ("http://dashif.org/guidelines/last-segment-number".equalsIgnoreCase(c4286d.f16078a)) {
                return Long.parseLong(c4286d.f16079b);
            }
        }
        return -1L;
    }

    /* renamed from: U */
    protected static long m12104U(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Long.parseLong(attributeValue);
    }

    /* renamed from: W */
    protected static int m12102W(XmlPullParser xmlPullParser) {
        int m12107R = m12107R(xmlPullParser, "value", -1);
        if (m12107R >= 0) {
            int[] iArr = f16069d;
            if (m12107R >= iArr.length) {
                return -1;
            }
            return iArr[m12107R];
        }
        return -1;
    }

    /* renamed from: b */
    private long m12097b(List<AbstractC4295j.C4299d> list, long j, long j2, int i, long j3) {
        int m17381l = i >= 0 ? i + 1 : (int) C2476p0.m17381l(j3 - j, j2);
        for (int i2 = 0; i2 < m17381l; i2++) {
            list.add(m12075m(j, j2));
            j += j2;
        }
        return j;
    }

    /* renamed from: l0 */
    protected static String m12076l0(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    /* renamed from: m0 */
    protected static String m12074m0(XmlPullParser xmlPullParser, String str) {
        String str2 = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                str2 = xmlPullParser.getText();
            } else {
                m12063u(xmlPullParser);
            }
        } while (!C2478q0.m17338d(xmlPullParser, str));
        return str2;
    }

    /* renamed from: p */
    private static int m12069p(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        C2445f.m17559f(i == i2);
        return i;
    }

    /* renamed from: q */
    private static String m12067q(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        C2445f.m17559f(str.equals(str2));
        return str;
    }

    /* renamed from: r */
    private static void m12066r(ArrayList<C1836t.C1838b> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C1836t.C1838b c1838b = arrayList.get(size);
            if (!c1838b.m19650D()) {
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    } else if (arrayList.get(i).m19648l(c1838b)) {
                        arrayList.remove(size);
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
    }

    /* renamed from: s */
    private static long m12065s(long j, long j2) {
        if (j2 != -9223372036854775807L) {
            j = j2;
        }
        if (j == Long.MAX_VALUE) {
            return -9223372036854775807L;
        }
        return j;
    }

    /* renamed from: t */
    private static String m12064t(String str, String str2) {
        if (C2488x.m17272p(str)) {
            return C2488x.m17285c(str2);
        }
        if (C2488x.m17269s(str)) {
            return C2488x.m17273o(str2);
        }
        if (C2488x.m17270r(str)) {
            return "application/x-rawcc".equals(str) ? C2488x.m17278j(str2) : str;
        } else if (!"application/mp4".equals(str)) {
            return null;
        } else {
            String m17281g = C2488x.m17281g(str2);
            return "text/vtt".equals(m17281g) ? "application/x-mp4-vtt" : m17281g;
        }
    }

    /* renamed from: u */
    public static void m12063u(XmlPullParser xmlPullParser) {
        if (!C2478q0.m17337e(xmlPullParser)) {
            return;
        }
        int i = 1;
        while (i != 0) {
            xmlPullParser.next();
            if (C2478q0.m17337e(xmlPullParser)) {
                i++;
            } else if (C2478q0.m17339c(xmlPullParser)) {
                i--;
            }
        }
    }

    /* renamed from: A */
    protected String m12124A(XmlPullParser xmlPullParser, String str) {
        return C2474o0.m17460c(str, m12074m0(xmlPullParser, "BaseURL"));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0098  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Pair<String, C1836t.C1838b> m12121D(XmlPullParser xmlPullParser) {
        String str;
        UUID uuid;
        UUID uuid2;
        byte[] bArr;
        byte[] bArr2;
        C1836t.C1838b c1838b = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue != null) {
            String m17414U0 = C2476p0.m17414U0(attributeValue);
            m17414U0.hashCode();
            char c = 65535;
            switch (m17414U0.hashCode()) {
                case 489446379:
                    if (m17414U0.equals("urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95")) {
                        c = 0;
                        break;
                    }
                    break;
                case 755418770:
                    if (m17414U0.equals("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1812765994:
                    if (m17414U0.equals("urn:mpeg:dash:mp4protection:2011")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    uuid = C1856i0.f7953e;
                    str = null;
                    uuid2 = null;
                    bArr = uuid2;
                    bArr2 = uuid2;
                    break;
                case 1:
                    uuid = C1856i0.f7952d;
                    str = null;
                    uuid2 = null;
                    bArr = uuid2;
                    bArr2 = uuid2;
                    break;
                case 2:
                    str = xmlPullParser.getAttributeValue(null, "value");
                    String m17340b = C2478q0.m17340b(xmlPullParser, "default_KID");
                    if (!TextUtils.isEmpty(m17340b) && !"00000000-0000-0000-0000-000000000000".equals(m17340b)) {
                        String[] split = m17340b.split("\\s+");
                        UUID[] uuidArr = new UUID[split.length];
                        for (int i = 0; i < split.length; i++) {
                            uuidArr[i] = UUID.fromString(split[i]);
                        }
                        uuid = C1856i0.f7950b;
                        bArr = null;
                        bArr2 = C1953l.m19220b(uuid, uuidArr, null);
                        break;
                    } else {
                        uuid = null;
                        uuid2 = uuid;
                        bArr = uuid2;
                        bArr2 = uuid2;
                        break;
                    }
            }
            do {
                xmlPullParser.next();
                if (!C2478q0.m17336f(xmlPullParser, "ms:laurl")) {
                    bArr = xmlPullParser.getAttributeValue(null, "licenseUrl");
                    bArr2 = bArr2;
                } else if (bArr2 == null && C2478q0.m17335g(xmlPullParser, "pssh") && xmlPullParser.next() == 4) {
                    byte[] decode = Base64.decode(xmlPullParser.getText(), 0);
                    UUID m19216f = C1953l.m19216f(decode);
                    if (m19216f == null) {
                        C2485u.m17296h("MpdParser", "Skipping malformed cenc:pssh data");
                        uuid = m19216f;
                        bArr2 = null;
                    } else {
                        bArr2 = decode;
                        uuid = m19216f;
                    }
                } else {
                    if (bArr2 == null) {
                        UUID uuid3 = C1856i0.f7953e;
                        if (uuid3.equals(uuid) && C2478q0.m17336f(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                            bArr2 = C1953l.m19221a(uuid3, Base64.decode(xmlPullParser.getText(), 0));
                        }
                    }
                    m12063u(xmlPullParser);
                    bArr2 = bArr2;
                }
            } while (!C2478q0.m17338d(xmlPullParser, "ContentProtection"));
            if (uuid != null) {
                c1838b = new C1836t.C1838b(uuid, bArr, "video/mp4", bArr2);
            }
            return Pair.create(str, c1838b);
        }
        str = null;
        uuid = null;
        uuid2 = uuid;
        bArr = uuid2;
        bArr2 = uuid2;
        do {
            xmlPullParser.next();
            if (!C2478q0.m17336f(xmlPullParser, "ms:laurl")) {
            }
        } while (!C2478q0.m17338d(xmlPullParser, "ContentProtection"));
        if (uuid != null) {
        }
        return Pair.create(str, c1838b);
    }

    /* renamed from: E */
    protected int m12120E(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        return "text".equals(attributeValue) ? 3 : -1;
    }

    /* renamed from: F */
    protected int m12119F(String str) {
        if (str == null) {
            return 0;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -2060497896:
                if (str.equals("subtitle")) {
                    c = 0;
                    break;
                }
                break;
            case -1724546052:
                if (str.equals("description")) {
                    c = 1;
                    break;
                }
                break;
            case -1580883024:
                if (str.equals("enhanced-audio-intelligibility")) {
                    c = 2;
                    break;
                }
                break;
            case -1408024454:
                if (str.equals("alternate")) {
                    c = 3;
                    break;
                }
                break;
            case 99825:
                if (str.equals("dub")) {
                    c = 4;
                    break;
                }
                break;
            case 3343801:
                if (str.equals("main")) {
                    c = 5;
                    break;
                }
                break;
            case 3530173:
                if (str.equals("sign")) {
                    c = 6;
                    break;
                }
                break;
            case 552573414:
                if (str.equals("caption")) {
                    c = 7;
                    break;
                }
                break;
            case 899152809:
                if (str.equals("commentary")) {
                    c = '\b';
                    break;
                }
                break;
            case 1629013393:
                if (str.equals("emergency")) {
                    c = '\t';
                    break;
                }
                break;
            case 1855372047:
                if (str.equals("supplementary")) {
                    c = '\n';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 128;
            case 1:
                return IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
            case 2:
                return IjkMediaMeta.FF_PROFILE_H264_INTRA;
            case 3:
                return 2;
            case 4:
                return 16;
            case 5:
                return 1;
            case 6:
                return LogType.UNEXP;
            case 7:
                return 64;
            case '\b':
                return 8;
            case '\t':
                return 32;
            case '\n':
                return 4;
            default:
                return 0;
        }
    }

    /* renamed from: L */
    protected Pair<Long, C2124a> m12113L(XmlPullParser xmlPullParser, String str, String str2, long j, ByteArrayOutputStream byteArrayOutputStream) {
        long m12104U = m12104U(xmlPullParser, "id", 0L);
        long m12104U2 = m12104U(xmlPullParser, "duration", -9223372036854775807L);
        long m12104U3 = m12104U(xmlPullParser, "presentationTime", 0L);
        long m17438I0 = C2476p0.m17438I0(m12104U2, 1000L, j);
        long m17438I02 = C2476p0.m17438I0(m12104U3, 1000000L, j);
        String m12076l0 = m12076l0(xmlPullParser, "messageData", null);
        byte[] m12112M = m12112M(xmlPullParser, byteArrayOutputStream);
        Long valueOf = Long.valueOf(m17438I02);
        if (m12076l0 != null) {
            m12112M = C2476p0.m17384j0(m12076l0);
        }
        return Pair.create(valueOf, m12093d(str, str2, m12104U, m17438I0, m12112M));
    }

    /* renamed from: M */
    protected byte[] m12112M(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) {
        byteArrayOutputStream.reset();
        XmlSerializer newSerializer = Xml.newSerializer();
        newSerializer.setOutput(byteArrayOutputStream, C2641c.f11988c.name());
        while (true) {
            xmlPullParser.nextToken();
            if (C2478q0.m17338d(xmlPullParser, "Event")) {
                newSerializer.flush();
                return byteArrayOutputStream.toByteArray();
            }
            switch (xmlPullParser.getEventType()) {
                case 0:
                    newSerializer.startDocument(null, Boolean.FALSE);
                    break;
                case 1:
                    newSerializer.endDocument();
                    break;
                case 2:
                    newSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
                        newSerializer.attribute(xmlPullParser.getAttributeNamespace(i), xmlPullParser.getAttributeName(i), xmlPullParser.getAttributeValue(i));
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
            }
        }
    }

    /* renamed from: N */
    protected C4287e m12111N(XmlPullParser xmlPullParser) {
        String m12076l0 = m12076l0(xmlPullParser, "schemeIdUri", "");
        String m12076l02 = m12076l0(xmlPullParser, "value", "");
        long m12104U = m12104U(xmlPullParser, "timescale", 1L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
        do {
            xmlPullParser.next();
            if (C2478q0.m17336f(xmlPullParser, "Event")) {
                arrayList.add(m12113L(xmlPullParser, m12076l0, m12076l02, m12104U, byteArrayOutputStream));
            } else {
                m12063u(xmlPullParser);
            }
        } while (!C2478q0.m17338d(xmlPullParser, "EventStream"));
        long[] jArr = new long[arrayList.size()];
        C2124a[] c2124aArr = new C2124a[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            Pair pair = (Pair) arrayList.get(i);
            jArr[i] = ((Long) pair.first).longValue();
            c2124aArr[i] = (C2124a) pair.second;
        }
        return m12091e(m12076l0, m12076l02, m12104U, jArr, c2124aArr);
    }

    /* renamed from: Q */
    protected C4290h m12108Q(XmlPullParser xmlPullParser) {
        return m12099Z(xmlPullParser, "sourceURL", "range");
    }

    /* renamed from: S */
    protected String m12106S(XmlPullParser xmlPullParser) {
        return m12074m0(xmlPullParser, "Label");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0199  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected C4283b m12103V(XmlPullParser xmlPullParser, String str) {
        long j;
        String str2;
        ArrayList arrayList;
        long j2;
        C4284c c4284c = this;
        long m12118G = m12118G(xmlPullParser, "availabilityStartTime", -9223372036854775807L);
        long m12115J = m12115J(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long m12115J2 = m12115J(xmlPullParser, "minBufferTime", -9223372036854775807L);
        boolean equals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long m12115J3 = equals ? m12115J(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long m12115J4 = equals ? m12115J(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long m12115J5 = equals ? m12115J(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        long m12118G2 = m12118G(xmlPullParser, "publishTime", -9223372036854775807L);
        long j3 = 0;
        long j4 = equals ? 0L : -9223372036854775807L;
        ArrayList arrayList2 = new ArrayList();
        if (equals) {
            j3 = -9223372036854775807L;
        }
        String str3 = str;
        C4289g c4289g = null;
        C4304n c4304n = null;
        Uri uri = null;
        C4301k c4301k = null;
        long j5 = j3;
        long j6 = j4;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            xmlPullParser.next();
            if (!C2478q0.m17336f(xmlPullParser, "BaseURL")) {
                if (C2478q0.m17336f(xmlPullParser, "ProgramInformation")) {
                    c4289g = m12100Y(xmlPullParser);
                } else if (C2478q0.m17336f(xmlPullParser, "UTCTiming")) {
                    c4304n = m12068p0(xmlPullParser);
                } else if (C2478q0.m17336f(xmlPullParser, AgentWebPermissions.ACTION_LOCATION)) {
                    uri = Uri.parse(xmlPullParser.nextText());
                } else if (C2478q0.m17336f(xmlPullParser, "ServiceDescription")) {
                    c4301k = m12078k0(xmlPullParser);
                } else {
                    if (!C2478q0.m17336f(xmlPullParser, "Period") || z2) {
                        j = j6;
                        str2 = str3;
                        arrayList = arrayList2;
                        m12063u(xmlPullParser);
                    } else {
                        j = j6;
                        ArrayList arrayList3 = arrayList2;
                        str2 = str3;
                        Pair<C4288f, Long> m12101X = m12101X(xmlPullParser, str3, j5, j6, m12118G, m12115J4);
                        C4288f c4288f = (C4288f) m12101X.first;
                        if (c4288f.f16087b != -9223372036854775807L) {
                            long longValue = ((Long) m12101X.second).longValue();
                            if (longValue == -9223372036854775807L) {
                                arrayList = arrayList3;
                                j5 = -9223372036854775807L;
                            } else {
                                arrayList = arrayList3;
                                j5 = c4288f.f16087b + longValue;
                            }
                            arrayList.add(c4288f);
                        } else if (!equals) {
                            int size = arrayList3.size();
                            StringBuilder sb = new StringBuilder(47);
                            sb.append("Unable to determine start of period ");
                            sb.append(size);
                            throw new C1852h1(sb.toString());
                        } else {
                            arrayList = arrayList3;
                            z2 = true;
                        }
                    }
                    j6 = j;
                }
                str2 = str3;
                arrayList = arrayList2;
            } else if (!z) {
                j6 = c4284c.m12058z(xmlPullParser, j6);
                str2 = c4284c.m12124A(xmlPullParser, str3);
                arrayList = arrayList2;
                z = true;
            } else {
                j = j6;
                str2 = str3;
                arrayList = arrayList2;
                j6 = j;
            }
            if (C2478q0.m17338d(xmlPullParser, "MPD")) {
                if (m12115J == -9223372036854775807L) {
                    if (j5 != -9223372036854775807L) {
                        j2 = j5;
                        if (!arrayList.isEmpty()) {
                            throw new C1852h1("No periods found.");
                        }
                        return m12087g(m12118G, j2, m12115J2, equals, m12115J3, m12115J4, m12115J5, m12118G2, c4289g, c4304n, c4301k, uri, arrayList);
                    } else if (!equals) {
                        throw new C1852h1("Unable to determine duration of static manifest.");
                    }
                }
                j2 = m12115J;
                if (!arrayList.isEmpty()) {
                }
            } else {
                c4284c = this;
                arrayList2 = arrayList;
                str3 = str2;
            }
        }
    }

    /* renamed from: X */
    protected Pair<C4288f, Long> m12101X(XmlPullParser xmlPullParser, String str, long j, long j2, long j3, long j4) {
        long j5;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Object obj;
        long j6;
        AbstractC4295j m12086g0;
        C4284c c4284c = this;
        Object obj2 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        long m12115J = m12115J(xmlPullParser, "start", j);
        long j7 = -9223372036854775807L;
        long j8 = j3 != -9223372036854775807L ? j3 + m12115J : -9223372036854775807L;
        long m12115J2 = m12115J(xmlPullParser, "duration", -9223372036854775807L);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        String str3 = str;
        long j9 = j2;
        long j10 = -9223372036854775807L;
        AbstractC4295j.C4300e c4300e = null;
        C4286d c4286d = null;
        boolean z = false;
        while (true) {
            xmlPullParser.next();
            if (!C2478q0.m17336f(xmlPullParser, "BaseURL")) {
                if (C2478q0.m17336f(xmlPullParser, "AdaptationSet")) {
                    j5 = j9;
                    str2 = str3;
                    arrayList = arrayList3;
                    arrayList.add(m12061w(xmlPullParser, str3, c4300e, m12115J2, j9, j10, j8, j4));
                    arrayList2 = arrayList4;
                } else {
                    j5 = j9;
                    ArrayList arrayList5 = arrayList4;
                    str2 = str3;
                    arrayList = arrayList3;
                    if (C2478q0.m17336f(xmlPullParser, "EventStream")) {
                        arrayList5.add(m12111N(xmlPullParser));
                        arrayList2 = arrayList5;
                    } else {
                        arrayList2 = arrayList5;
                        if (C2478q0.m17336f(xmlPullParser, "SegmentBase")) {
                            c4300e = m12090e0(xmlPullParser, null);
                            obj = null;
                            j9 = j5;
                            str3 = str2;
                            j6 = -9223372036854775807L;
                        } else {
                            if (C2478q0.m17336f(xmlPullParser, "SegmentList")) {
                                long m12058z = m12058z(xmlPullParser, -9223372036854775807L);
                                obj = null;
                                m12086g0 = m12088f0(xmlPullParser, null, j8, m12115J2, j5, m12058z, j4);
                                j10 = m12058z;
                                j9 = j5;
                                str3 = str2;
                                j6 = -9223372036854775807L;
                            } else {
                                obj = null;
                                if (C2478q0.m17336f(xmlPullParser, "SegmentTemplate")) {
                                    long m12058z2 = m12058z(xmlPullParser, -9223372036854775807L);
                                    j6 = -9223372036854775807L;
                                    m12086g0 = m12086g0(xmlPullParser, null, AbstractC2734q.m16199p(), j8, m12115J2, j5, m12058z2, j4);
                                    j10 = m12058z2;
                                    j9 = j5;
                                    str3 = str2;
                                } else {
                                    j6 = -9223372036854775807L;
                                    if (C2478q0.m17336f(xmlPullParser, "AssetIdentifier")) {
                                        c4286d = m12117H(xmlPullParser, "AssetIdentifier");
                                    } else {
                                        m12063u(xmlPullParser);
                                    }
                                    j9 = j5;
                                    str3 = str2;
                                }
                            }
                            c4300e = m12086g0;
                        }
                    }
                }
                obj = null;
                j6 = -9223372036854775807L;
                j9 = j5;
                str3 = str2;
            } else if (!z) {
                j9 = c4284c.m12058z(xmlPullParser, j9);
                str3 = c4284c.m12124A(xmlPullParser, str3);
                arrayList2 = arrayList4;
                j6 = j7;
                obj = obj2;
                arrayList = arrayList3;
                z = true;
            } else {
                j5 = j9;
                arrayList2 = arrayList4;
                str2 = str3;
                j6 = j7;
                obj = obj2;
                arrayList = arrayList3;
                j9 = j5;
                str3 = str2;
            }
            if (C2478q0.m17338d(xmlPullParser, "Period")) {
                return Pair.create(m12085h(attributeValue, m12115J, arrayList, arrayList2, c4286d), Long.valueOf(m12115J2));
            }
            arrayList3 = arrayList;
            obj2 = obj;
            arrayList4 = arrayList2;
            j7 = j6;
            c4284c = this;
        }
    }

    /* renamed from: Y */
    protected C4289g m12100Y(XmlPullParser xmlPullParser) {
        String str = null;
        String m12076l0 = m12076l0(xmlPullParser, "moreInformationURL", null);
        String m12076l02 = m12076l0(xmlPullParser, "lang", null);
        String str2 = null;
        String str3 = null;
        while (true) {
            xmlPullParser.next();
            if (C2478q0.m17336f(xmlPullParser, "Title")) {
                str = xmlPullParser.nextText();
            } else if (C2478q0.m17336f(xmlPullParser, "Source")) {
                str2 = xmlPullParser.nextText();
            } else if (C2478q0.m17336f(xmlPullParser, "Copyright")) {
                str3 = xmlPullParser.nextText();
            } else {
                m12063u(xmlPullParser);
            }
            String str4 = str3;
            if (C2478q0.m17338d(xmlPullParser, "ProgramInformation")) {
                return new C4289g(str, str2, str4, m12076l0, m12076l02);
            }
            str3 = str4;
        }
    }

    /* renamed from: Z */
    protected C4290h m12099Z(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        long j2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j = Long.parseLong(split[0]);
            if (split.length == 2) {
                j2 = (Long.parseLong(split[1]) - j) + 1;
                return m12083i(attributeValue, j, j2);
            }
        } else {
            j = 0;
        }
        j2 = -1;
        return m12083i(attributeValue, j, j2);
    }

    /* renamed from: a0 */
    protected C4285a m12098a0(XmlPullParser xmlPullParser, String str, String str2, String str3, int i, int i2, float f, int i3, int i4, String str4, List<C4286d> list, List<C4286d> list2, List<C4286d> list3, List<C4286d> list4, AbstractC4295j abstractC4295j, long j, long j2, long j3, long j4, long j5) {
        long j6;
        String str5;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int i5;
        long m12058z;
        AbstractC4295j.C4300e c4300e;
        C4284c c4284c = this;
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        int m12107R = m12107R(xmlPullParser, "bandwidth", -1);
        String m12076l0 = m12076l0(xmlPullParser, "mimeType", str2);
        String m12076l02 = m12076l0(xmlPullParser, "codecs", str3);
        int m12107R2 = m12107R(xmlPullParser, "width", i);
        int m12107R3 = m12107R(xmlPullParser, "height", i2);
        float m12109P = m12109P(xmlPullParser, f);
        int m12107R4 = m12107R(xmlPullParser, "audioSamplingRate", i4);
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList(list3);
        ArrayList arrayList10 = new ArrayList(list4);
        String str6 = str;
        int i6 = i3;
        long j7 = j3;
        long j8 = j4;
        String str7 = null;
        boolean z = false;
        AbstractC4295j abstractC4295j2 = abstractC4295j;
        while (true) {
            xmlPullParser.next();
            if (!C2478q0.m17336f(xmlPullParser, "BaseURL")) {
                if (C2478q0.m17336f(xmlPullParser, "AudioChannelConfiguration")) {
                    c4300e = abstractC4295j2;
                    str5 = str6;
                    arrayList4 = arrayList7;
                    i5 = m12059y(xmlPullParser);
                } else if (C2478q0.m17336f(xmlPullParser, "SegmentBase")) {
                    AbstractC4295j.C4300e m12090e0 = c4284c.m12090e0(xmlPullParser, (AbstractC4295j.C4300e) abstractC4295j2);
                    str5 = str6;
                    arrayList4 = arrayList7;
                    i5 = i6;
                    c4300e = m12090e0;
                } else {
                    if (C2478q0.m17336f(xmlPullParser, "SegmentList")) {
                        m12058z = c4284c.m12058z(xmlPullParser, j8);
                        j6 = j7;
                        str5 = str6;
                        arrayList = arrayList10;
                        arrayList2 = arrayList8;
                        arrayList3 = arrayList9;
                        abstractC4295j2 = m12088f0(xmlPullParser, (AbstractC4295j.C4297b) abstractC4295j2, j, j2, j6, m12058z, j5);
                        arrayList4 = arrayList7;
                    } else {
                        j6 = j7;
                        str5 = str6;
                        arrayList = arrayList10;
                        arrayList2 = arrayList8;
                        arrayList3 = arrayList9;
                        if (C2478q0.m17336f(xmlPullParser, "SegmentTemplate")) {
                            m12058z = c4284c.m12058z(xmlPullParser, j8);
                            arrayList4 = arrayList7;
                            abstractC4295j2 = m12086g0(xmlPullParser, (AbstractC4295j.C4298c) abstractC4295j2, list4, j, j2, j6, m12058z, j5);
                        } else {
                            arrayList4 = arrayList7;
                            if (C2478q0.m17336f(xmlPullParser, "ContentProtection")) {
                                Pair<String, C1836t.C1838b> m12121D = m12121D(xmlPullParser);
                                Object obj = m12121D.first;
                                if (obj != null) {
                                    str7 = (String) obj;
                                }
                                Object obj2 = m12121D.second;
                                if (obj2 != null) {
                                    arrayList4.add((C1836t.C1838b) obj2);
                                }
                                i5 = i6;
                                j7 = j6;
                                arrayList6 = arrayList;
                                arrayList5 = arrayList2;
                                arrayList9 = arrayList3;
                                c4300e = abstractC4295j2;
                            } else {
                                if (C2478q0.m17336f(xmlPullParser, "InbandEventStream")) {
                                    arrayList5 = arrayList2;
                                    arrayList5.add(m12117H(xmlPullParser, "InbandEventStream"));
                                    arrayList6 = arrayList;
                                    arrayList9 = arrayList3;
                                } else {
                                    arrayList5 = arrayList2;
                                    if (C2478q0.m17336f(xmlPullParser, "EssentialProperty")) {
                                        arrayList9 = arrayList3;
                                        arrayList9.add(m12117H(xmlPullParser, "EssentialProperty"));
                                        arrayList6 = arrayList;
                                    } else {
                                        arrayList9 = arrayList3;
                                        if (C2478q0.m17336f(xmlPullParser, "SupplementalProperty")) {
                                            arrayList6 = arrayList;
                                            arrayList6.add(m12117H(xmlPullParser, "SupplementalProperty"));
                                        } else {
                                            arrayList6 = arrayList;
                                            m12063u(xmlPullParser);
                                        }
                                    }
                                }
                                i5 = i6;
                                j7 = j6;
                                c4300e = abstractC4295j2;
                            }
                        }
                    }
                    i5 = i6;
                    j8 = m12058z;
                    j7 = j6;
                    arrayList6 = arrayList;
                    arrayList5 = arrayList2;
                    arrayList9 = arrayList3;
                    c4300e = abstractC4295j2;
                }
                arrayList5 = arrayList8;
                arrayList6 = arrayList10;
            } else if (!z) {
                long m12058z2 = c4284c.m12058z(xmlPullParser, j7);
                str5 = c4284c.m12124A(xmlPullParser, str6);
                arrayList4 = arrayList7;
                i5 = i6;
                z = true;
                c4300e = abstractC4295j2;
                j7 = m12058z2;
                arrayList5 = arrayList8;
                arrayList6 = arrayList10;
            } else {
                j6 = j7;
                str5 = str6;
                arrayList4 = arrayList7;
                arrayList5 = arrayList8;
                arrayList6 = arrayList10;
                i5 = i6;
                j7 = j6;
                c4300e = abstractC4295j2;
            }
            if (C2478q0.m17338d(xmlPullParser, "Representation")) {
                break;
            }
            arrayList10 = arrayList6;
            arrayList8 = arrayList5;
            arrayList7 = arrayList4;
            abstractC4295j2 = c4300e;
            c4284c = this;
            i6 = i5;
            str6 = str5;
        }
        ArrayList arrayList11 = arrayList5;
        C2521v0 m12089f = m12089f(attributeValue, m12076l0, m12107R2, m12107R3, m12109P, i5, m12107R4, m12107R, str4, list, list2, m12076l02, arrayList9, arrayList6);
        if (c4300e == null) {
            c4300e = new AbstractC4295j.C4300e();
        }
        return new C4285a(m12089f, str5, c4300e, str7, arrayList4, arrayList11, -1L);
    }

    /* renamed from: b0 */
    protected int m12096b0(List<C4286d> list) {
        int m12072n0;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            C4286d c4286d = list.get(i2);
            if ("urn:mpeg:dash:role:2011".equalsIgnoreCase(c4286d.f16078a)) {
                m12072n0 = m12119F(c4286d.f16079b);
            } else if ("urn:tva:metadata:cs:AudioPurposeCS:2007".equalsIgnoreCase(c4286d.f16078a)) {
                m12072n0 = m12072n0(c4286d.f16079b);
            }
            i |= m12072n0;
        }
        return i;
    }

    /* renamed from: c */
    protected C4282a m12095c(int i, int i2, List<AbstractC4291i> list, List<C4286d> list2, List<C4286d> list3, List<C4286d> list4) {
        return new C4282a(i, i2, list, list2, list3, list4);
    }

    /* renamed from: c0 */
    protected int m12094c0(List<C4286d> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if ("http://dashif.org/guidelines/trickmode".equalsIgnoreCase(list.get(i2).f16078a)) {
                i |= 16384;
            }
        }
        return i;
    }

    /* renamed from: d */
    protected C2124a m12093d(String str, String str2, long j, long j2, byte[] bArr) {
        return new C2124a(str, str2, j2, j, bArr);
    }

    /* renamed from: d0 */
    protected int m12092d0(List<C4286d> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            C4286d c4286d = list.get(i2);
            if ("urn:mpeg:dash:role:2011".equalsIgnoreCase(c4286d.f16078a)) {
                i |= m12119F(c4286d.f16079b);
            }
        }
        return i;
    }

    /* renamed from: e */
    protected C4287e m12091e(String str, String str2, long j, long[] jArr, C2124a[] c2124aArr) {
        return new C4287e(str, str2, j, jArr, c2124aArr);
    }

    /* renamed from: e0 */
    protected AbstractC4295j.C4300e m12090e0(XmlPullParser xmlPullParser, AbstractC4295j.C4300e c4300e) {
        long j;
        long j2;
        long m12104U = m12104U(xmlPullParser, "timescale", c4300e != null ? c4300e.f16113b : 1L);
        long j3 = 0;
        long m12104U2 = m12104U(xmlPullParser, "presentationTimeOffset", c4300e != null ? c4300e.f16114c : 0L);
        long j4 = c4300e != null ? c4300e.f16127d : 0L;
        if (c4300e != null) {
            j3 = c4300e.f16128e;
        }
        C4290h c4290h = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] split = attributeValue.split("-");
            long parseLong = Long.parseLong(split[0]);
            j = (Long.parseLong(split[1]) - parseLong) + 1;
            j2 = parseLong;
        } else {
            j = j3;
            j2 = j4;
        }
        if (c4300e != null) {
            c4290h = c4300e.f16112a;
        }
        do {
            xmlPullParser.next();
            if (C2478q0.m17336f(xmlPullParser, "Initialization")) {
                c4290h = m12108Q(xmlPullParser);
            } else {
                m12063u(xmlPullParser);
            }
        } while (!C2478q0.m17338d(xmlPullParser, "SegmentBase"));
        return m12073n(c4290h, m12104U, m12104U2, j2, j);
    }

    /* renamed from: f */
    protected C2521v0 m12089f(String str, String str2, int i, int i2, float f, int i3, int i4, int i5, String str3, List<C4286d> list, List<C4286d> list2, String str4, List<C4286d> list3, List<C4286d> list4) {
        String m12064t = m12064t(str2, str4);
        if ("audio/eac3".equals(m12064t)) {
            m12064t = m12114K(list4);
        }
        int m12080j0 = m12080j0(list);
        C2521v0.C2523b m17021V = new C2521v0.C2523b().m17024S(str).m17032K(str2).m17007e0(m12064t).m17034I(str4).m17017Z(i5).m17003g0(m12080j0).m17011c0(m12092d0(list) | m12096b0(list2) | m12094c0(list3) | m12094c0(list4)).m17021V(str3);
        if (C2488x.m17269s(m12064t)) {
            m17021V.m16997j0(i).m17026Q(i2).m17027P(f);
        } else if (C2488x.m17272p(m12064t)) {
            m17021V.m17035H(i3).m17005f0(i4);
        } else if (C2488x.m17270r(m12064t)) {
            int i6 = -1;
            if ("application/cea-608".equals(m12064t)) {
                i6 = m12123B(list2);
            } else if ("application/cea-708".equals(m12064t)) {
                i6 = m12122C(list2);
            }
            m17021V.m17037F(i6);
        }
        return m17021V.m17038E();
    }

    /* renamed from: f0 */
    protected AbstractC4295j.C4297b m12088f0(XmlPullParser xmlPullParser, AbstractC4295j.C4297b c4297b, long j, long j2, long j3, long j4, long j5) {
        long j6 = 1;
        long m12104U = m12104U(xmlPullParser, "timescale", c4297b != null ? c4297b.f16113b : 1L);
        long m12104U2 = m12104U(xmlPullParser, "presentationTimeOffset", c4297b != null ? c4297b.f16114c : 0L);
        long m12104U3 = m12104U(xmlPullParser, "duration", c4297b != null ? c4297b.f16116e : -9223372036854775807L);
        if (c4297b != null) {
            j6 = c4297b.f16115d;
        }
        long m12104U4 = m12104U(xmlPullParser, "startNumber", j6);
        long m12065s = m12065s(j3, j4);
        List<AbstractC4295j.C4299d> list = null;
        List<C4290h> list2 = null;
        C4290h c4290h = null;
        do {
            xmlPullParser.next();
            if (C2478q0.m17336f(xmlPullParser, "Initialization")) {
                c4290h = m12108Q(xmlPullParser);
            } else if (C2478q0.m17336f(xmlPullParser, "SegmentTimeline")) {
                list = m12084h0(xmlPullParser, m12104U, j2);
            } else if (C2478q0.m17336f(xmlPullParser, "SegmentURL")) {
                if (list2 == null) {
                    list2 = new ArrayList<>();
                }
                list2.add(m12082i0(xmlPullParser));
            } else {
                m12063u(xmlPullParser);
            }
        } while (!C2478q0.m17338d(xmlPullParser, "SegmentList"));
        if (c4297b != null) {
            if (c4290h == null) {
                c4290h = c4297b.f16112a;
            }
            if (list == null) {
                list = c4297b.f16117f;
            }
            if (list2 == null) {
                list2 = c4297b.f16121j;
            }
        }
        return m12079k(c4290h, m12104U, m12104U2, m12104U4, m12104U3, list, m12065s, list2, j5, j);
    }

    /* renamed from: g */
    protected C4283b m12087g(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, C4289g c4289g, C4304n c4304n, C4301k c4301k, Uri uri, List<C4288f> list) {
        return new C4283b(j, j2, j3, z, j4, j5, j6, j7, c4289g, c4304n, c4301k, uri, list);
    }

    /* renamed from: g0 */
    protected AbstractC4295j.C4298c m12086g0(XmlPullParser xmlPullParser, AbstractC4295j.C4298c c4298c, List<C4286d> list, long j, long j2, long j3, long j4, long j5) {
        long j6 = 1;
        long m12104U = m12104U(xmlPullParser, "timescale", c4298c != null ? c4298c.f16113b : 1L);
        long m12104U2 = m12104U(xmlPullParser, "presentationTimeOffset", c4298c != null ? c4298c.f16114c : 0L);
        long m12104U3 = m12104U(xmlPullParser, "duration", c4298c != null ? c4298c.f16116e : -9223372036854775807L);
        if (c4298c != null) {
            j6 = c4298c.f16115d;
        }
        long m12104U4 = m12104U(xmlPullParser, "startNumber", j6);
        long m12105T = m12105T(list);
        long m12065s = m12065s(j3, j4);
        List<AbstractC4295j.C4299d> list2 = null;
        C4303m m12070o0 = m12070o0(xmlPullParser, "media", c4298c != null ? c4298c.f16123k : null);
        C4303m m12070o02 = m12070o0(xmlPullParser, "initialization", c4298c != null ? c4298c.f16122j : null);
        C4290h c4290h = null;
        while (true) {
            xmlPullParser.next();
            if (C2478q0.m17336f(xmlPullParser, "Initialization")) {
                c4290h = m12108Q(xmlPullParser);
            } else if (C2478q0.m17336f(xmlPullParser, "SegmentTimeline")) {
                list2 = m12084h0(xmlPullParser, m12104U, j2);
            } else {
                m12063u(xmlPullParser);
            }
            if (C2478q0.m17338d(xmlPullParser, "SegmentTemplate")) {
                break;
            }
        }
        if (c4298c != null) {
            if (c4290h == null) {
                c4290h = c4298c.f16112a;
            }
            if (list2 == null) {
                list2 = c4298c.f16117f;
            }
        }
        return m12077l(c4290h, m12104U, m12104U2, m12104U4, m12105T, m12104U3, list2, m12065s, m12070o02, m12070o0, j5, j);
    }

    /* renamed from: h */
    protected C4288f m12085h(String str, long j, List<C4282a> list, List<C4287e> list2, C4286d c4286d) {
        return new C4288f(str, j, list, list2, c4286d);
    }

    /* renamed from: h0 */
    protected List<AbstractC4295j.C4299d> m12084h0(XmlPullParser xmlPullParser, long j, long j2) {
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        long j4 = -9223372036854775807L;
        boolean z = false;
        int i = 0;
        do {
            xmlPullParser.next();
            if (C2478q0.m17336f(xmlPullParser, "S")) {
                long m12104U = m12104U(xmlPullParser, C6475am.f26140aH, -9223372036854775807L);
                if (z) {
                    j3 = m12097b(arrayList, j3, j4, i, m12104U);
                }
                if (m12104U == -9223372036854775807L) {
                    m12104U = j3;
                }
                j4 = m12104U(xmlPullParser, "d", -9223372036854775807L);
                i = m12107R(xmlPullParser, "r", 0);
                j3 = m12104U;
                z = true;
            } else {
                m12063u(xmlPullParser);
            }
        } while (!C2478q0.m17338d(xmlPullParser, "SegmentTimeline"));
        if (z) {
            m12097b(arrayList, j3, j4, i, C2476p0.m17438I0(j2, j, 1000L));
        }
        return arrayList;
    }

    /* renamed from: i */
    protected C4290h m12083i(String str, long j, long j2) {
        return new C4290h(str, j, j2);
    }

    /* renamed from: i0 */
    protected C4290h m12082i0(XmlPullParser xmlPullParser) {
        return m12099Z(xmlPullParser, "media", "mediaRange");
    }

    /* renamed from: j */
    protected AbstractC4291i m12081j(C4285a c4285a, String str, String str2, ArrayList<C1836t.C1838b> arrayList, ArrayList<C4286d> arrayList2) {
        C2521v0.C2523b m17045l = c4285a.f16071a.m17045l();
        if (str != null) {
            m17045l.m17022U(str);
        }
        String str3 = c4285a.f16074d;
        if (str3 != null) {
            str2 = str3;
        }
        ArrayList<C1836t.C1838b> arrayList3 = c4285a.f16075e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            m12066r(arrayList3);
            m17045l.m17031L(new C1836t(str2, arrayList3));
        }
        ArrayList<C4286d> arrayList4 = c4285a.f16076f;
        arrayList4.addAll(arrayList2);
        return AbstractC4291i.m12051o(c4285a.f16077g, m17045l.m17038E(), c4285a.f16072b, c4285a.f16073c, arrayList4);
    }

    /* renamed from: j0 */
    protected int m12080j0(List<C4286d> list) {
        for (int i = 0; i < list.size(); i++) {
            C4286d c4286d = list.get(i);
            if ("urn:mpeg:dash:role:2011".equalsIgnoreCase(c4286d.f16078a) && "main".equals(c4286d.f16079b)) {
                return 1;
            }
        }
        return 0;
    }

    /* renamed from: k */
    protected AbstractC4295j.C4297b m12079k(C4290h c4290h, long j, long j2, long j3, long j4, List<AbstractC4295j.C4299d> list, long j5, List<C4290h> list2, long j6, long j7) {
        return new AbstractC4295j.C4297b(c4290h, j, j2, j3, j4, list, j5, list2, C1856i0.m19599c(j6), C1856i0.m19599c(j7));
    }

    /* renamed from: k0 */
    protected C4301k m12078k0(XmlPullParser xmlPullParser) {
        long j = -9223372036854775807L;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        float f = -3.4028235E38f;
        float f2 = -3.4028235E38f;
        while (true) {
            xmlPullParser.next();
            if (C2478q0.m17336f(xmlPullParser, "Latency")) {
                j = m12104U(xmlPullParser, "target", -9223372036854775807L);
                j2 = m12104U(xmlPullParser, "min", -9223372036854775807L);
                j3 = m12104U(xmlPullParser, "max", -9223372036854775807L);
            } else if (C2478q0.m17336f(xmlPullParser, "PlaybackRate")) {
                f = m12110O(xmlPullParser, "min", -3.4028235E38f);
                f2 = m12110O(xmlPullParser, "max", -3.4028235E38f);
            }
            long j4 = j;
            long j5 = j2;
            long j6 = j3;
            float f3 = f;
            float f4 = f2;
            if (C2478q0.m17338d(xmlPullParser, "ServiceDescription")) {
                return new C4301k(j4, j5, j6, f3, f4);
            }
            j = j4;
            j2 = j5;
            j3 = j6;
            f = f3;
            f2 = f4;
        }
    }

    /* renamed from: l */
    protected AbstractC4295j.C4298c m12077l(C4290h c4290h, long j, long j2, long j3, long j4, long j5, List<AbstractC4295j.C4299d> list, long j6, C4303m c4303m, C4303m c4303m2, long j7, long j8) {
        return new AbstractC4295j.C4298c(c4290h, j, j2, j3, j4, j5, list, j6, c4303m, c4303m2, C1856i0.m19599c(j7), C1856i0.m19599c(j8));
    }

    /* renamed from: m */
    protected AbstractC4295j.C4299d m12075m(long j, long j2) {
        return new AbstractC4295j.C4299d(j, j2);
    }

    /* renamed from: n */
    protected AbstractC4295j.C4300e m12073n(C4290h c4290h, long j, long j2, long j3, long j4) {
        return new AbstractC4295j.C4300e(c4290h, j, j2, j3, j4);
    }

    /* renamed from: n0 */
    protected int m12072n0(String str) {
        if (str == null) {
            return 0;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case 49:
                if (str.equals(SdkVersion.MINI_VERSION)) {
                    c = 0;
                    break;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    c = 1;
                    break;
                }
                break;
            case 51:
                if (str.equals("3")) {
                    c = 2;
                    break;
                }
                break;
            case 52:
                if (str.equals("4")) {
                    c = 3;
                    break;
                }
                break;
            case 54:
                if (str.equals("6")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
            case 1:
                return IjkMediaMeta.FF_PROFILE_H264_INTRA;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 1;
            default:
                return 0;
        }
    }

    /* renamed from: o */
    protected C4304n m12071o(String str, String str2) {
        return new C4304n(str, str2);
    }

    /* renamed from: o0 */
    protected C4303m m12070o0(XmlPullParser xmlPullParser, String str, C4303m c4303m) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? C4303m.m12022b(attributeValue) : c4303m;
    }

    /* renamed from: p0 */
    protected C4304n m12068p0(XmlPullParser xmlPullParser) {
        return m12071o(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    @Override // com.google.android.exoplayer2.upstream.C4529h0.AbstractC4530a
    /* renamed from: v */
    public C4283b mo11193a(Uri uri, InputStream inputStream) {
        try {
            XmlPullParser newPullParser = this.f16070e.newPullParser();
            newPullParser.setInput(inputStream, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return m12103V(newPullParser, uri.toString());
            }
            throw new C1852h1("inputStream does not contain a valid media presentation description");
        } catch (XmlPullParserException e) {
            throw new C1852h1(e);
        }
    }

    /* renamed from: w */
    protected C4282a m12061w(XmlPullParser xmlPullParser, String str, AbstractC4295j abstractC4295j, long j, long j2, long j3, long j4, long j5) {
        String str2;
        long j6;
        String str3;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList<C1836t.C1838b> arrayList5;
        String str4;
        Object obj;
        ArrayList arrayList6;
        int i;
        ArrayList<C4286d> arrayList7;
        long m12058z;
        C4284c c4284c = this;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int m12107R = m12107R(xmlPullParser2, "id", -1);
        int m12120E = m12120E(xmlPullParser);
        String attributeValue = xmlPullParser2.getAttributeValue(null, "mimeType");
        String attributeValue2 = xmlPullParser2.getAttributeValue(null, "codecs");
        int m12107R2 = m12107R(xmlPullParser2, "width", -1);
        int m12107R3 = m12107R(xmlPullParser2, "height", -1);
        float m12109P = m12109P(xmlPullParser2, -1.0f);
        int m12107R4 = m12107R(xmlPullParser2, "audioSamplingRate", -1);
        String str5 = "lang";
        String attributeValue3 = xmlPullParser2.getAttributeValue(null, str5);
        String attributeValue4 = xmlPullParser2.getAttributeValue(null, "label");
        ArrayList<C1836t.C1838b> arrayList8 = new ArrayList<>();
        ArrayList<C4286d> arrayList9 = new ArrayList<>();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        String str6 = str;
        AbstractC4295j.C4300e c4300e = abstractC4295j;
        int i2 = m12120E;
        String str7 = attributeValue3;
        String str8 = attributeValue4;
        String str9 = null;
        int i3 = -1;
        boolean z = false;
        long j7 = j2;
        long j8 = j3;
        while (true) {
            xmlPullParser.next();
            if (C2478q0.m17336f(xmlPullParser2, "BaseURL")) {
                if (!z) {
                    j7 = c4284c.m12058z(xmlPullParser2, j7);
                    str6 = c4284c.m12124A(xmlPullParser2, str6);
                    z = true;
                    j6 = j7;
                    arrayList6 = arrayList14;
                    arrayList = arrayList13;
                    arrayList2 = arrayList12;
                    arrayList3 = arrayList11;
                    arrayList4 = arrayList10;
                    arrayList7 = arrayList9;
                    arrayList5 = arrayList8;
                    str4 = str5;
                    obj = null;
                } else {
                    j6 = j7;
                    arrayList6 = arrayList14;
                    arrayList = arrayList13;
                    arrayList2 = arrayList12;
                    arrayList3 = arrayList11;
                    arrayList4 = arrayList10;
                    arrayList7 = arrayList9;
                    arrayList5 = arrayList8;
                    str4 = str5;
                    i = i2;
                    str2 = str7;
                    obj = null;
                    str3 = str6;
                    str6 = str3;
                    str7 = str2;
                    i2 = i;
                }
            } else if (C2478q0.m17336f(xmlPullParser2, "ContentProtection")) {
                Pair<String, C1836t.C1838b> m12121D = m12121D(xmlPullParser);
                long j9 = j8;
                Object obj2 = m12121D.first;
                if (obj2 != null) {
                    str9 = (String) obj2;
                }
                Object obj3 = m12121D.second;
                if (obj3 != null) {
                    arrayList8.add((C1836t.C1838b) obj3);
                }
                j8 = j9;
                j6 = j7;
                arrayList6 = arrayList14;
                arrayList = arrayList13;
                arrayList2 = arrayList12;
                arrayList3 = arrayList11;
                arrayList4 = arrayList10;
                arrayList7 = arrayList9;
                arrayList5 = arrayList8;
                str4 = str5;
                obj = null;
            } else {
                long j10 = j8;
                if (C2478q0.m17336f(xmlPullParser2, "ContentComponent")) {
                    str7 = m12067q(str7, xmlPullParser2.getAttributeValue(null, str5));
                    i2 = m12069p(i2, m12120E(xmlPullParser));
                    j6 = j7;
                    arrayList6 = arrayList14;
                    arrayList = arrayList13;
                    arrayList2 = arrayList12;
                    arrayList3 = arrayList11;
                    arrayList4 = arrayList10;
                    arrayList7 = arrayList9;
                    arrayList5 = arrayList8;
                    str4 = str5;
                    obj = null;
                    j8 = j10;
                } else {
                    int i4 = i2;
                    String str10 = str7;
                    if (C2478q0.m17336f(xmlPullParser2, "Role")) {
                        arrayList11.add(m12117H(xmlPullParser2, "Role"));
                    } else if (C2478q0.m17336f(xmlPullParser2, "AudioChannelConfiguration")) {
                        i3 = m12059y(xmlPullParser);
                        str7 = str10;
                        j6 = j7;
                        arrayList = arrayList13;
                        arrayList2 = arrayList12;
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList10;
                        arrayList7 = arrayList9;
                        arrayList5 = arrayList8;
                        str4 = str5;
                        obj = null;
                        i2 = i4;
                        j8 = j10;
                        arrayList6 = arrayList14;
                    } else if (C2478q0.m17336f(xmlPullParser2, "Accessibility")) {
                        arrayList10.add(m12117H(xmlPullParser2, "Accessibility"));
                    } else if (C2478q0.m17336f(xmlPullParser2, "EssentialProperty")) {
                        arrayList12.add(m12117H(xmlPullParser2, "EssentialProperty"));
                    } else if (C2478q0.m17336f(xmlPullParser2, "SupplementalProperty")) {
                        arrayList13.add(m12117H(xmlPullParser2, "SupplementalProperty"));
                    } else if (C2478q0.m17336f(xmlPullParser2, "Representation")) {
                        j6 = j7;
                        arrayList = arrayList13;
                        arrayList2 = arrayList12;
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList10;
                        arrayList5 = arrayList8;
                        str4 = str5;
                        obj = null;
                        C4285a m12098a0 = m12098a0(xmlPullParser, str6, attributeValue, attributeValue2, m12107R2, m12107R3, m12109P, i3, m12107R4, str10, arrayList3, arrayList4, arrayList2, arrayList, c4300e, j4, j, j6, j10, j5);
                        int m12069p = m12069p(i4, C2488x.m17276l(m12098a0.f16071a.f10668l));
                        arrayList6 = arrayList14;
                        arrayList6.add(m12098a0);
                        xmlPullParser2 = xmlPullParser;
                        str6 = str6;
                        arrayList7 = arrayList9;
                        str7 = str10;
                        i2 = m12069p;
                        j8 = j10;
                    } else {
                        str2 = str10;
                        j6 = j7;
                        str3 = str6;
                        arrayList = arrayList13;
                        arrayList2 = arrayList12;
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList10;
                        ArrayList<C4286d> arrayList15 = arrayList9;
                        arrayList5 = arrayList8;
                        str4 = str5;
                        obj = null;
                        arrayList6 = arrayList14;
                        if (C2478q0.m17336f(xmlPullParser, "SegmentBase")) {
                            c4300e = m12090e0(xmlPullParser, (AbstractC4295j.C4300e) c4300e);
                            str6 = str3;
                            arrayList7 = arrayList15;
                            j8 = j10;
                            str7 = str2;
                            i2 = i4;
                            xmlPullParser2 = xmlPullParser;
                        } else {
                            if (C2478q0.m17336f(xmlPullParser, "SegmentList")) {
                                m12058z = m12058z(xmlPullParser, j10);
                                i = i4;
                                c4300e = m12088f0(xmlPullParser, (AbstractC4295j.C4297b) c4300e, j4, j, j6, m12058z, j5);
                                xmlPullParser2 = xmlPullParser;
                            } else {
                                j8 = j10;
                                i = i4;
                                if (C2478q0.m17336f(xmlPullParser, "SegmentTemplate")) {
                                    m12058z = m12058z(xmlPullParser, j8);
                                    xmlPullParser2 = xmlPullParser;
                                    c4300e = m12086g0(xmlPullParser, (AbstractC4295j.C4298c) c4300e, arrayList, j4, j, j6, m12058z, j5);
                                } else {
                                    xmlPullParser2 = xmlPullParser;
                                    if (C2478q0.m17336f(xmlPullParser2, "InbandEventStream")) {
                                        arrayList7 = arrayList15;
                                        arrayList7.add(m12117H(xmlPullParser2, "InbandEventStream"));
                                    } else {
                                        arrayList7 = arrayList15;
                                        if (C2478q0.m17336f(xmlPullParser2, "Label")) {
                                            str8 = m12106S(xmlPullParser);
                                        } else if (C2478q0.m17337e(xmlPullParser)) {
                                            m12060x(xmlPullParser);
                                        }
                                    }
                                    str6 = str3;
                                    str7 = str2;
                                    i2 = i;
                                }
                            }
                            j8 = m12058z;
                            str6 = str3;
                            arrayList7 = arrayList15;
                            str7 = str2;
                            i2 = i;
                        }
                    }
                    str2 = str10;
                    j6 = j7;
                    str3 = str6;
                    arrayList = arrayList13;
                    arrayList2 = arrayList12;
                    arrayList3 = arrayList11;
                    arrayList4 = arrayList10;
                    arrayList7 = arrayList9;
                    arrayList5 = arrayList8;
                    str4 = str5;
                    obj = null;
                    i = i4;
                    j8 = j10;
                    arrayList6 = arrayList14;
                    str6 = str3;
                    str7 = str2;
                    i2 = i;
                }
            }
            if (C2478q0.m17338d(xmlPullParser2, "AdaptationSet")) {
                break;
            }
            arrayList9 = arrayList7;
            arrayList14 = arrayList6;
            j7 = j6;
            arrayList13 = arrayList;
            arrayList12 = arrayList2;
            arrayList11 = arrayList3;
            arrayList10 = arrayList4;
            arrayList8 = arrayList5;
            str5 = str4;
            c4284c = this;
        }
        ArrayList arrayList16 = new ArrayList(arrayList6.size());
        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
            arrayList16.add(m12081j((C4285a) arrayList6.get(i5), str8, str9, arrayList5, arrayList7));
        }
        return m12095c(m12107R, i2, arrayList16, arrayList4, arrayList2, arrayList);
    }

    /* renamed from: x */
    protected void m12060x(XmlPullParser xmlPullParser) {
        m12063u(xmlPullParser);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: y */
    protected int m12059y(XmlPullParser xmlPullParser) {
        char c;
        String m12076l0 = m12076l0(xmlPullParser, "schemeIdUri", null);
        m12076l0.hashCode();
        int i = -1;
        switch (m12076l0.hashCode()) {
            case -1352850286:
                if (m12076l0.equals("urn:mpeg:dash:23003:3:audio_channel_configuration:2011")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1138141449:
                if (m12076l0.equals("tag:dolby.com,2014:dash:audio_channel_configuration:2011")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -986633423:
                if (m12076l0.equals("urn:mpeg:mpegB:cicp:ChannelConfiguration")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 2036691300:
                if (m12076l0.equals("urn:dolby:dash:audio_channel_configuration:2011")) {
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
                i = m12107R(xmlPullParser, "value", -1);
                break;
            case 1:
            case 3:
                i = m12116I(xmlPullParser);
                break;
            case 2:
                i = m12102W(xmlPullParser);
                break;
        }
        do {
            xmlPullParser.next();
        } while (!C2478q0.m17338d(xmlPullParser, "AudioChannelConfiguration"));
        return i;
    }

    /* renamed from: z */
    protected long m12058z(XmlPullParser xmlPullParser, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j;
        }
        if (!"INF".equals(attributeValue)) {
            return Float.parseFloat(attributeValue) * 1000000.0f;
        }
        return Long.MAX_VALUE;
    }
}
