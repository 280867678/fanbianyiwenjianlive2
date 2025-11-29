package com.google.android.exoplayer2.source.dash.p324l;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import com.google.android.exoplayer2.source.dash.p324l.AbstractC4368j;
import com.google.android.exoplayer2.upstream.C4602h0;
import com.just.agentweb.AgentWebPermissions;
import com.p385uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6817am;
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
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p131i2.p138k0.C1977l;
import p063c.p120j.p121a.p122a.p144k2.p146j.C2148a;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2498o0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2502q0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.C2512x;
import p063c.p120j.p184b.p185a.C2665c;
import p063c.p120j.p184b.p186b.AbstractC2758q;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.source.dash.l.c */
/* loaded from: classes.dex */
public class C4357c extends DefaultHandler implements C4602h0.AbstractC4603a<C4356b> {

    /* renamed from: a */
    private static final Pattern f16239a = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* renamed from: b */
    private static final Pattern f16240b = Pattern.compile("CC([1-4])=.*");

    /* renamed from: c */
    private static final Pattern f16241c = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: d */
    private static final int[] f16242d = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* renamed from: e */
    private final XmlPullParserFactory f16243e;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.exoplayer2.source.dash.l.c$a */
    /* loaded from: classes.dex */
    public static final class C4358a {

        /* renamed from: a */
        public final C2545v0 f16244a;

        /* renamed from: b */
        public final String f16245b;

        /* renamed from: c */
        public final AbstractC4368j f16246c;

        /* renamed from: d */
        public final String f16247d;

        /* renamed from: e */
        public final ArrayList<C1860t.C1862b> f16248e;

        /* renamed from: f */
        public final ArrayList<C4359d> f16249f;

        /* renamed from: g */
        public final long f16250g;

        public C4358a(C2545v0 c2545v0, String str, AbstractC4368j abstractC4368j, String str2, ArrayList<C1860t.C1862b> arrayList, ArrayList<C4359d> arrayList2, long j) {
            this.f16244a = c2545v0;
            this.f16245b = str;
            this.f16246c = abstractC4368j;
            this.f16247d = str2;
            this.f16248e = arrayList;
            this.f16249f = arrayList2;
            this.f16250g = j;
        }
    }

    public C4357c() {
        try {
            this.f16243e = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: B */
    protected static int m13033B(List<C4359d> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            C4359d c4359d = list.get(i);
            if ("urn:scte:dash:cc:cea-608:2015".equals(c4359d.f16251a) && (str = c4359d.f16252b) != null) {
                Matcher matcher = f16240b.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                String valueOf = String.valueOf(c4359d.f16252b);
                C2509u.m18303h("MpdParser", valueOf.length() != 0 ? "Unable to parse CEA-608 channel number from: ".concat(valueOf) : new String("Unable to parse CEA-608 channel number from: "));
            }
        }
        return -1;
    }

    /* renamed from: C */
    protected static int m13032C(List<C4359d> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            C4359d c4359d = list.get(i);
            if ("urn:scte:dash:cc:cea-708:2015".equals(c4359d.f16251a) && (str = c4359d.f16252b) != null) {
                Matcher matcher = f16241c.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                String valueOf = String.valueOf(c4359d.f16252b);
                C2509u.m18303h("MpdParser", valueOf.length() != 0 ? "Unable to parse CEA-708 service block number from: ".concat(valueOf) : new String("Unable to parse CEA-708 service block number from: "));
            }
        }
        return -1;
    }

    /* renamed from: G */
    protected static long m13028G(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : C2500p0.m18455D0(attributeValue);
    }

    /* renamed from: H */
    protected static C4359d m13027H(XmlPullParser xmlPullParser, String str) {
        String m12986l0 = m12986l0(xmlPullParser, "schemeIdUri", "");
        String m12986l02 = m12986l0(xmlPullParser, "value", null);
        String m12986l03 = m12986l0(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!C2502q0.m18345d(xmlPullParser, str));
        return new C4359d(m12986l0, m12986l02, m12986l03);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: I */
    protected static int m13026I(XmlPullParser xmlPullParser) {
        char c;
        String m18421U0 = C2500p0.m18421U0(xmlPullParser.getAttributeValue(null, "value"));
        if (m18421U0 == null) {
            return -1;
        }
        switch (m18421U0.hashCode()) {
            case 1596796:
                if (m18421U0.equals("4000")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 2937391:
                if (m18421U0.equals("a000")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 3094035:
                if (m18421U0.equals("f801")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 3133436:
                if (m18421U0.equals("fa01")) {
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
    protected static long m13025J(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : C2500p0.m18453E0(attributeValue);
    }

    /* renamed from: K */
    protected static String m13024K(List<C4359d> list) {
        for (int i = 0; i < list.size(); i++) {
            C4359d c4359d = list.get(i);
            String str = c4359d.f16251a;
            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) && "JOC".equals(c4359d.f16252b)) {
                return "audio/eac3-joc";
            }
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && "ec+3".equals(c4359d.f16252b)) {
                return "audio/eac3-joc";
            }
        }
        return "audio/eac3";
    }

    /* renamed from: O */
    protected static float m13020O(XmlPullParser xmlPullParser, String str, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? f : Float.parseFloat(attributeValue);
    }

    /* renamed from: P */
    protected static float m13019P(XmlPullParser xmlPullParser, float f) {
        String group;
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = f16239a.matcher(attributeValue);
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
    protected static int m13017R(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i : Integer.parseInt(attributeValue);
    }

    /* renamed from: T */
    protected static long m13015T(List<C4359d> list) {
        for (int i = 0; i < list.size(); i++) {
            C4359d c4359d = list.get(i);
            if ("http://dashif.org/guidelines/last-segment-number".equalsIgnoreCase(c4359d.f16251a)) {
                return Long.parseLong(c4359d.f16252b);
            }
        }
        return -1L;
    }

    /* renamed from: U */
    protected static long m13014U(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Long.parseLong(attributeValue);
    }

    /* renamed from: W */
    protected static int m13012W(XmlPullParser xmlPullParser) {
        int m13017R = m13017R(xmlPullParser, "value", -1);
        if (m13017R >= 0) {
            int[] iArr = f16242d;
            if (m13017R >= iArr.length) {
                return -1;
            }
            return iArr[m13017R];
        }
        return -1;
    }

    /* renamed from: b */
    private long m13007b(List<AbstractC4368j.C4372d> list, long j, long j2, int i, long j3) {
        int m18388l = i >= 0 ? i + 1 : (int) C2500p0.m18388l(j3 - j, j2);
        for (int i2 = 0; i2 < m18388l; i2++) {
            list.add(m12985m(j, j2));
            j += j2;
        }
        return j;
    }

    /* renamed from: l0 */
    protected static String m12986l0(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    /* renamed from: m0 */
    protected static String m12984m0(XmlPullParser xmlPullParser, String str) {
        String str2 = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                str2 = xmlPullParser.getText();
            } else {
                m12973u(xmlPullParser);
            }
        } while (!C2502q0.m18345d(xmlPullParser, str));
        return str2;
    }

    /* renamed from: p */
    private static int m12979p(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        C2469f.m18566f(i == i2);
        return i;
    }

    /* renamed from: q */
    private static String m12977q(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        C2469f.m18566f(str.equals(str2));
        return str;
    }

    /* renamed from: r */
    private static void m12976r(ArrayList<C1860t.C1862b> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C1860t.C1862b c1862b = arrayList.get(size);
            if (!c1862b.m20657D()) {
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    } else if (arrayList.get(i).m20655n(c1862b)) {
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
    private static long m12975s(long j, long j2) {
        if (j2 != -9223372036854775807L) {
            j = j2;
        }
        if (j == Long.MAX_VALUE) {
            return -9223372036854775807L;
        }
        return j;
    }

    /* renamed from: t */
    private static String m12974t(String str, String str2) {
        if (C2512x.m18279p(str)) {
            return C2512x.m18292c(str2);
        }
        if (C2512x.m18276s(str)) {
            return C2512x.m18280o(str2);
        }
        if (C2512x.m18277r(str)) {
            return "application/x-rawcc".equals(str) ? C2512x.m18285j(str2) : str;
        } else if (!"application/mp4".equals(str)) {
            return null;
        } else {
            String m18288g = C2512x.m18288g(str2);
            return "text/vtt".equals(m18288g) ? "application/x-mp4-vtt" : m18288g;
        }
    }

    /* renamed from: u */
    public static void m12973u(XmlPullParser xmlPullParser) {
        if (!C2502q0.m18344e(xmlPullParser)) {
            return;
        }
        int i = 1;
        while (i != 0) {
            xmlPullParser.next();
            if (C2502q0.m18344e(xmlPullParser)) {
                i++;
            } else if (C2502q0.m18346c(xmlPullParser)) {
                i--;
            }
        }
    }

    /* renamed from: A */
    protected String m13034A(XmlPullParser xmlPullParser, String str) {
        return C2498o0.m18467c(str, m12984m0(xmlPullParser, "BaseURL"));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0098  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Pair<String, C1860t.C1862b> m13031D(XmlPullParser xmlPullParser) {
        String str;
        UUID uuid;
        UUID uuid2;
        byte[] bArr;
        byte[] bArr2;
        C1860t.C1862b c1862b = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue != null) {
            String m18421U0 = C2500p0.m18421U0(attributeValue);
            m18421U0.hashCode();
            char c = 65535;
            switch (m18421U0.hashCode()) {
                case 489446379:
                    if (m18421U0.equals("urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95")) {
                        c = 0;
                        break;
                    }
                    break;
                case 755418770:
                    if (m18421U0.equals("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1812765994:
                    if (m18421U0.equals("urn:mpeg:dash:mp4protection:2011")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    uuid = C1880i0.f7981e;
                    str = null;
                    uuid2 = null;
                    bArr = uuid2;
                    bArr2 = uuid2;
                    break;
                case 1:
                    uuid = C1880i0.f7980d;
                    str = null;
                    uuid2 = null;
                    bArr = uuid2;
                    bArr2 = uuid2;
                    break;
                case 2:
                    str = xmlPullParser.getAttributeValue(null, "value");
                    String m18347b = C2502q0.m18347b(xmlPullParser, "default_KID");
                    if (!TextUtils.isEmpty(m18347b) && !"00000000-0000-0000-0000-000000000000".equals(m18347b)) {
                        String[] split = m18347b.split("\\s+");
                        UUID[] uuidArr = new UUID[split.length];
                        for (int i = 0; i < split.length; i++) {
                            uuidArr[i] = UUID.fromString(split[i]);
                        }
                        uuid = C1880i0.f7978b;
                        bArr = null;
                        bArr2 = C1977l.m20227b(uuid, uuidArr, null);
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
                if (!C2502q0.m18343f(xmlPullParser, "ms:laurl")) {
                    bArr = xmlPullParser.getAttributeValue(null, "licenseUrl");
                    bArr2 = bArr2;
                } else if (bArr2 == null && C2502q0.m18342g(xmlPullParser, "pssh") && xmlPullParser.next() == 4) {
                    byte[] decode = Base64.decode(xmlPullParser.getText(), 0);
                    UUID m20223f = C1977l.m20223f(decode);
                    if (m20223f == null) {
                        C2509u.m18303h("MpdParser", "Skipping malformed cenc:pssh data");
                        uuid = m20223f;
                        bArr2 = null;
                    } else {
                        bArr2 = decode;
                        uuid = m20223f;
                    }
                } else {
                    if (bArr2 == null) {
                        UUID uuid3 = C1880i0.f7981e;
                        if (uuid3.equals(uuid) && C2502q0.m18343f(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                            bArr2 = C1977l.m20228a(uuid3, Base64.decode(xmlPullParser.getText(), 0));
                        }
                    }
                    m12973u(xmlPullParser);
                    bArr2 = bArr2;
                }
            } while (!C2502q0.m18345d(xmlPullParser, "ContentProtection"));
            if (uuid != null) {
                c1862b = new C1860t.C1862b(uuid, bArr, "video/mp4", bArr2);
            }
            return Pair.create(str, c1862b);
        }
        str = null;
        uuid = null;
        uuid2 = uuid;
        bArr = uuid2;
        bArr2 = uuid2;
        do {
            xmlPullParser.next();
            if (!C2502q0.m18343f(xmlPullParser, "ms:laurl")) {
            }
        } while (!C2502q0.m18345d(xmlPullParser, "ContentProtection"));
        if (uuid != null) {
        }
        return Pair.create(str, c1862b);
    }

    /* renamed from: E */
    protected int m13030E(XmlPullParser xmlPullParser) {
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
    protected int m13029F(String str) {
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
    protected Pair<Long, C2148a> m13023L(XmlPullParser xmlPullParser, String str, String str2, long j, ByteArrayOutputStream byteArrayOutputStream) {
        long m13014U = m13014U(xmlPullParser, "id", 0L);
        long m13014U2 = m13014U(xmlPullParser, "duration", -9223372036854775807L);
        long m13014U3 = m13014U(xmlPullParser, "presentationTime", 0L);
        long m18445I0 = C2500p0.m18445I0(m13014U2, 1000L, j);
        long m18445I02 = C2500p0.m18445I0(m13014U3, 1000000L, j);
        String m12986l0 = m12986l0(xmlPullParser, "messageData", null);
        byte[] m13022M = m13022M(xmlPullParser, byteArrayOutputStream);
        Long valueOf = Long.valueOf(m18445I02);
        if (m12986l0 != null) {
            m13022M = C2500p0.m18391j0(m12986l0);
        }
        return Pair.create(valueOf, m13003d(str, str2, m13014U, m18445I0, m13022M));
    }

    /* renamed from: M */
    protected byte[] m13022M(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) {
        byteArrayOutputStream.reset();
        XmlSerializer newSerializer = Xml.newSerializer();
        newSerializer.setOutput(byteArrayOutputStream, C2665c.f12016c.name());
        while (true) {
            xmlPullParser.nextToken();
            if (C2502q0.m18345d(xmlPullParser, "Event")) {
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
    protected C4360e m13021N(XmlPullParser xmlPullParser) {
        String m12986l0 = m12986l0(xmlPullParser, "schemeIdUri", "");
        String m12986l02 = m12986l0(xmlPullParser, "value", "");
        long m13014U = m13014U(xmlPullParser, "timescale", 1L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
        do {
            xmlPullParser.next();
            if (C2502q0.m18343f(xmlPullParser, "Event")) {
                arrayList.add(m13023L(xmlPullParser, m12986l0, m12986l02, m13014U, byteArrayOutputStream));
            } else {
                m12973u(xmlPullParser);
            }
        } while (!C2502q0.m18345d(xmlPullParser, "EventStream"));
        long[] jArr = new long[arrayList.size()];
        C2148a[] c2148aArr = new C2148a[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            Pair pair = (Pair) arrayList.get(i);
            jArr[i] = ((Long) pair.first).longValue();
            c2148aArr[i] = (C2148a) pair.second;
        }
        return m13001e(m12986l0, m12986l02, m13014U, jArr, c2148aArr);
    }

    /* renamed from: Q */
    protected C4363h m13018Q(XmlPullParser xmlPullParser) {
        return m13009Z(xmlPullParser, "sourceURL", "range");
    }

    /* renamed from: S */
    protected String m13016S(XmlPullParser xmlPullParser) {
        return m12984m0(xmlPullParser, "Label");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0199  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected C4356b m13013V(XmlPullParser xmlPullParser, String str) {
        long j;
        String str2;
        ArrayList arrayList;
        long j2;
        C4357c c4357c = this;
        long m13028G = m13028G(xmlPullParser, "availabilityStartTime", -9223372036854775807L);
        long m13025J = m13025J(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long m13025J2 = m13025J(xmlPullParser, "minBufferTime", -9223372036854775807L);
        boolean equals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long m13025J3 = equals ? m13025J(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long m13025J4 = equals ? m13025J(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long m13025J5 = equals ? m13025J(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        long m13028G2 = m13028G(xmlPullParser, "publishTime", -9223372036854775807L);
        long j3 = 0;
        long j4 = equals ? 0L : -9223372036854775807L;
        ArrayList arrayList2 = new ArrayList();
        if (equals) {
            j3 = -9223372036854775807L;
        }
        String str3 = str;
        C4362g c4362g = null;
        C4377n c4377n = null;
        Uri uri = null;
        C4374k c4374k = null;
        long j5 = j3;
        long j6 = j4;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            xmlPullParser.next();
            if (!C2502q0.m18343f(xmlPullParser, "BaseURL")) {
                if (C2502q0.m18343f(xmlPullParser, "ProgramInformation")) {
                    c4362g = m13010Y(xmlPullParser);
                } else if (C2502q0.m18343f(xmlPullParser, "UTCTiming")) {
                    c4377n = m12978p0(xmlPullParser);
                } else if (C2502q0.m18343f(xmlPullParser, AgentWebPermissions.ACTION_LOCATION)) {
                    uri = Uri.parse(xmlPullParser.nextText());
                } else if (C2502q0.m18343f(xmlPullParser, "ServiceDescription")) {
                    c4374k = m12988k0(xmlPullParser);
                } else {
                    if (!C2502q0.m18343f(xmlPullParser, "Period") || z2) {
                        j = j6;
                        str2 = str3;
                        arrayList = arrayList2;
                        m12973u(xmlPullParser);
                    } else {
                        j = j6;
                        ArrayList arrayList3 = arrayList2;
                        str2 = str3;
                        Pair<C4361f, Long> m13011X = m13011X(xmlPullParser, str3, j5, j6, m13028G, m13025J4);
                        C4361f c4361f = (C4361f) m13011X.first;
                        if (c4361f.f16260b != -9223372036854775807L) {
                            long longValue = ((Long) m13011X.second).longValue();
                            if (longValue == -9223372036854775807L) {
                                arrayList = arrayList3;
                                j5 = -9223372036854775807L;
                            } else {
                                arrayList = arrayList3;
                                j5 = c4361f.f16260b + longValue;
                            }
                            arrayList.add(c4361f);
                        } else if (!equals) {
                            int size = arrayList3.size();
                            StringBuilder sb = new StringBuilder(47);
                            sb.append("Unable to determine start of period ");
                            sb.append(size);
                            throw new C1876h1(sb.toString());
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
                j6 = c4357c.m12968z(xmlPullParser, j6);
                str2 = c4357c.m13034A(xmlPullParser, str3);
                arrayList = arrayList2;
                z = true;
            } else {
                j = j6;
                str2 = str3;
                arrayList = arrayList2;
                j6 = j;
            }
            if (C2502q0.m18345d(xmlPullParser, "MPD")) {
                if (m13025J == -9223372036854775807L) {
                    if (j5 != -9223372036854775807L) {
                        j2 = j5;
                        if (!arrayList.isEmpty()) {
                            throw new C1876h1("No periods found.");
                        }
                        return m12997g(m13028G, j2, m13025J2, equals, m13025J3, m13025J4, m13025J5, m13028G2, c4362g, c4377n, c4374k, uri, arrayList);
                    } else if (!equals) {
                        throw new C1876h1("Unable to determine duration of static manifest.");
                    }
                }
                j2 = m13025J;
                if (!arrayList.isEmpty()) {
                }
            } else {
                c4357c = this;
                arrayList2 = arrayList;
                str3 = str2;
            }
        }
    }

    /* renamed from: X */
    protected Pair<C4361f, Long> m13011X(XmlPullParser xmlPullParser, String str, long j, long j2, long j3, long j4) {
        long j5;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Object obj;
        long j6;
        AbstractC4368j m12996g0;
        C4357c c4357c = this;
        Object obj2 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        long m13025J = m13025J(xmlPullParser, "start", j);
        long j7 = -9223372036854775807L;
        long j8 = j3 != -9223372036854775807L ? j3 + m13025J : -9223372036854775807L;
        long m13025J2 = m13025J(xmlPullParser, "duration", -9223372036854775807L);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        String str3 = str;
        long j9 = j2;
        long j10 = -9223372036854775807L;
        AbstractC4368j.C4373e c4373e = null;
        C4359d c4359d = null;
        boolean z = false;
        while (true) {
            xmlPullParser.next();
            if (!C2502q0.m18343f(xmlPullParser, "BaseURL")) {
                if (C2502q0.m18343f(xmlPullParser, "AdaptationSet")) {
                    j5 = j9;
                    str2 = str3;
                    arrayList = arrayList3;
                    arrayList.add(m12971w(xmlPullParser, str3, c4373e, m13025J2, j9, j10, j8, j4));
                    arrayList2 = arrayList4;
                } else {
                    j5 = j9;
                    ArrayList arrayList5 = arrayList4;
                    str2 = str3;
                    arrayList = arrayList3;
                    if (C2502q0.m18343f(xmlPullParser, "EventStream")) {
                        arrayList5.add(m13021N(xmlPullParser));
                        arrayList2 = arrayList5;
                    } else {
                        arrayList2 = arrayList5;
                        if (C2502q0.m18343f(xmlPullParser, "SegmentBase")) {
                            c4373e = m13000e0(xmlPullParser, null);
                            obj = null;
                            j9 = j5;
                            str3 = str2;
                            j6 = -9223372036854775807L;
                        } else {
                            if (C2502q0.m18343f(xmlPullParser, "SegmentList")) {
                                long m12968z = m12968z(xmlPullParser, -9223372036854775807L);
                                obj = null;
                                m12996g0 = m12998f0(xmlPullParser, null, j8, m13025J2, j5, m12968z, j4);
                                j10 = m12968z;
                                j9 = j5;
                                str3 = str2;
                                j6 = -9223372036854775807L;
                            } else {
                                obj = null;
                                if (C2502q0.m18343f(xmlPullParser, "SegmentTemplate")) {
                                    long m12968z2 = m12968z(xmlPullParser, -9223372036854775807L);
                                    j6 = -9223372036854775807L;
                                    m12996g0 = m12996g0(xmlPullParser, null, AbstractC2758q.m17206p(), j8, m13025J2, j5, m12968z2, j4);
                                    j10 = m12968z2;
                                    j9 = j5;
                                    str3 = str2;
                                } else {
                                    j6 = -9223372036854775807L;
                                    if (C2502q0.m18343f(xmlPullParser, "AssetIdentifier")) {
                                        c4359d = m13027H(xmlPullParser, "AssetIdentifier");
                                    } else {
                                        m12973u(xmlPullParser);
                                    }
                                    j9 = j5;
                                    str3 = str2;
                                }
                            }
                            c4373e = m12996g0;
                        }
                    }
                }
                obj = null;
                j6 = -9223372036854775807L;
                j9 = j5;
                str3 = str2;
            } else if (!z) {
                j9 = c4357c.m12968z(xmlPullParser, j9);
                str3 = c4357c.m13034A(xmlPullParser, str3);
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
            if (C2502q0.m18345d(xmlPullParser, "Period")) {
                return Pair.create(m12995h(attributeValue, m13025J, arrayList, arrayList2, c4359d), Long.valueOf(m13025J2));
            }
            arrayList3 = arrayList;
            obj2 = obj;
            arrayList4 = arrayList2;
            j7 = j6;
            c4357c = this;
        }
    }

    /* renamed from: Y */
    protected C4362g m13010Y(XmlPullParser xmlPullParser) {
        String str = null;
        String m12986l0 = m12986l0(xmlPullParser, "moreInformationURL", null);
        String m12986l02 = m12986l0(xmlPullParser, "lang", null);
        String str2 = null;
        String str3 = null;
        while (true) {
            xmlPullParser.next();
            if (C2502q0.m18343f(xmlPullParser, "Title")) {
                str = xmlPullParser.nextText();
            } else if (C2502q0.m18343f(xmlPullParser, "Source")) {
                str2 = xmlPullParser.nextText();
            } else if (C2502q0.m18343f(xmlPullParser, "Copyright")) {
                str3 = xmlPullParser.nextText();
            } else {
                m12973u(xmlPullParser);
            }
            String str4 = str3;
            if (C2502q0.m18345d(xmlPullParser, "ProgramInformation")) {
                return new C4362g(str, str2, str4, m12986l0, m12986l02);
            }
            str3 = str4;
        }
    }

    /* renamed from: Z */
    protected C4363h m13009Z(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        long j2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j = Long.parseLong(split[0]);
            if (split.length == 2) {
                j2 = (Long.parseLong(split[1]) - j) + 1;
                return m12993i(attributeValue, j, j2);
            }
        } else {
            j = 0;
        }
        j2 = -1;
        return m12993i(attributeValue, j, j2);
    }

    /* renamed from: a0 */
    protected C4358a m13008a0(XmlPullParser xmlPullParser, String str, String str2, String str3, int i, int i2, float f, int i3, int i4, String str4, List<C4359d> list, List<C4359d> list2, List<C4359d> list3, List<C4359d> list4, AbstractC4368j abstractC4368j, long j, long j2, long j3, long j4, long j5) {
        long j6;
        String str5;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int i5;
        long m12968z;
        AbstractC4368j.C4373e c4373e;
        C4357c c4357c = this;
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        int m13017R = m13017R(xmlPullParser, "bandwidth", -1);
        String m12986l0 = m12986l0(xmlPullParser, "mimeType", str2);
        String m12986l02 = m12986l0(xmlPullParser, "codecs", str3);
        int m13017R2 = m13017R(xmlPullParser, "width", i);
        int m13017R3 = m13017R(xmlPullParser, "height", i2);
        float m13019P = m13019P(xmlPullParser, f);
        int m13017R4 = m13017R(xmlPullParser, "audioSamplingRate", i4);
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
        AbstractC4368j abstractC4368j2 = abstractC4368j;
        while (true) {
            xmlPullParser.next();
            if (!C2502q0.m18343f(xmlPullParser, "BaseURL")) {
                if (C2502q0.m18343f(xmlPullParser, "AudioChannelConfiguration")) {
                    c4373e = abstractC4368j2;
                    str5 = str6;
                    arrayList4 = arrayList7;
                    i5 = m12969y(xmlPullParser);
                } else if (C2502q0.m18343f(xmlPullParser, "SegmentBase")) {
                    AbstractC4368j.C4373e m13000e0 = c4357c.m13000e0(xmlPullParser, (AbstractC4368j.C4373e) abstractC4368j2);
                    str5 = str6;
                    arrayList4 = arrayList7;
                    i5 = i6;
                    c4373e = m13000e0;
                } else {
                    if (C2502q0.m18343f(xmlPullParser, "SegmentList")) {
                        m12968z = c4357c.m12968z(xmlPullParser, j8);
                        j6 = j7;
                        str5 = str6;
                        arrayList = arrayList10;
                        arrayList2 = arrayList8;
                        arrayList3 = arrayList9;
                        abstractC4368j2 = m12998f0(xmlPullParser, (AbstractC4368j.C4370b) abstractC4368j2, j, j2, j6, m12968z, j5);
                        arrayList4 = arrayList7;
                    } else {
                        j6 = j7;
                        str5 = str6;
                        arrayList = arrayList10;
                        arrayList2 = arrayList8;
                        arrayList3 = arrayList9;
                        if (C2502q0.m18343f(xmlPullParser, "SegmentTemplate")) {
                            m12968z = c4357c.m12968z(xmlPullParser, j8);
                            arrayList4 = arrayList7;
                            abstractC4368j2 = m12996g0(xmlPullParser, (AbstractC4368j.C4371c) abstractC4368j2, list4, j, j2, j6, m12968z, j5);
                        } else {
                            arrayList4 = arrayList7;
                            if (C2502q0.m18343f(xmlPullParser, "ContentProtection")) {
                                Pair<String, C1860t.C1862b> m13031D = m13031D(xmlPullParser);
                                Object obj = m13031D.first;
                                if (obj != null) {
                                    str7 = (String) obj;
                                }
                                Object obj2 = m13031D.second;
                                if (obj2 != null) {
                                    arrayList4.add((C1860t.C1862b) obj2);
                                }
                                i5 = i6;
                                j7 = j6;
                                arrayList6 = arrayList;
                                arrayList5 = arrayList2;
                                arrayList9 = arrayList3;
                                c4373e = abstractC4368j2;
                            } else {
                                if (C2502q0.m18343f(xmlPullParser, "InbandEventStream")) {
                                    arrayList5 = arrayList2;
                                    arrayList5.add(m13027H(xmlPullParser, "InbandEventStream"));
                                    arrayList6 = arrayList;
                                    arrayList9 = arrayList3;
                                } else {
                                    arrayList5 = arrayList2;
                                    if (C2502q0.m18343f(xmlPullParser, "EssentialProperty")) {
                                        arrayList9 = arrayList3;
                                        arrayList9.add(m13027H(xmlPullParser, "EssentialProperty"));
                                        arrayList6 = arrayList;
                                    } else {
                                        arrayList9 = arrayList3;
                                        if (C2502q0.m18343f(xmlPullParser, "SupplementalProperty")) {
                                            arrayList6 = arrayList;
                                            arrayList6.add(m13027H(xmlPullParser, "SupplementalProperty"));
                                        } else {
                                            arrayList6 = arrayList;
                                            m12973u(xmlPullParser);
                                        }
                                    }
                                }
                                i5 = i6;
                                j7 = j6;
                                c4373e = abstractC4368j2;
                            }
                        }
                    }
                    i5 = i6;
                    j8 = m12968z;
                    j7 = j6;
                    arrayList6 = arrayList;
                    arrayList5 = arrayList2;
                    arrayList9 = arrayList3;
                    c4373e = abstractC4368j2;
                }
                arrayList5 = arrayList8;
                arrayList6 = arrayList10;
            } else if (!z) {
                long m12968z2 = c4357c.m12968z(xmlPullParser, j7);
                str5 = c4357c.m13034A(xmlPullParser, str6);
                arrayList4 = arrayList7;
                i5 = i6;
                z = true;
                c4373e = abstractC4368j2;
                j7 = m12968z2;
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
                c4373e = abstractC4368j2;
            }
            if (C2502q0.m18345d(xmlPullParser, "Representation")) {
                break;
            }
            arrayList10 = arrayList6;
            arrayList8 = arrayList5;
            arrayList7 = arrayList4;
            abstractC4368j2 = c4373e;
            c4357c = this;
            i6 = i5;
            str6 = str5;
        }
        ArrayList arrayList11 = arrayList5;
        C2545v0 m12999f = m12999f(attributeValue, m12986l0, m13017R2, m13017R3, m13019P, i5, m13017R4, m13017R, str4, list, list2, m12986l02, arrayList9, arrayList6);
        if (c4373e == null) {
            c4373e = new AbstractC4368j.C4373e();
        }
        return new C4358a(m12999f, str5, c4373e, str7, arrayList4, arrayList11, -1L);
    }

    /* renamed from: b0 */
    protected int m13006b0(List<C4359d> list) {
        int m12982n0;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            C4359d c4359d = list.get(i2);
            if ("urn:mpeg:dash:role:2011".equalsIgnoreCase(c4359d.f16251a)) {
                m12982n0 = m13029F(c4359d.f16252b);
            } else if ("urn:tva:metadata:cs:AudioPurposeCS:2007".equalsIgnoreCase(c4359d.f16251a)) {
                m12982n0 = m12982n0(c4359d.f16252b);
            }
            i |= m12982n0;
        }
        return i;
    }

    /* renamed from: c */
    protected C4355a m13005c(int i, int i2, List<AbstractC4364i> list, List<C4359d> list2, List<C4359d> list3, List<C4359d> list4) {
        return new C4355a(i, i2, list, list2, list3, list4);
    }

    /* renamed from: c0 */
    protected int m13004c0(List<C4359d> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if ("http://dashif.org/guidelines/trickmode".equalsIgnoreCase(list.get(i2).f16251a)) {
                i |= 16384;
            }
        }
        return i;
    }

    /* renamed from: d */
    protected C2148a m13003d(String str, String str2, long j, long j2, byte[] bArr) {
        return new C2148a(str, str2, j2, j, bArr);
    }

    /* renamed from: d0 */
    protected int m13002d0(List<C4359d> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            C4359d c4359d = list.get(i2);
            if ("urn:mpeg:dash:role:2011".equalsIgnoreCase(c4359d.f16251a)) {
                i |= m13029F(c4359d.f16252b);
            }
        }
        return i;
    }

    /* renamed from: e */
    protected C4360e m13001e(String str, String str2, long j, long[] jArr, C2148a[] c2148aArr) {
        return new C4360e(str, str2, j, jArr, c2148aArr);
    }

    /* renamed from: e0 */
    protected AbstractC4368j.C4373e m13000e0(XmlPullParser xmlPullParser, AbstractC4368j.C4373e c4373e) {
        long j;
        long j2;
        long m13014U = m13014U(xmlPullParser, "timescale", c4373e != null ? c4373e.f16286b : 1L);
        long j3 = 0;
        long m13014U2 = m13014U(xmlPullParser, "presentationTimeOffset", c4373e != null ? c4373e.f16287c : 0L);
        long j4 = c4373e != null ? c4373e.f16300d : 0L;
        if (c4373e != null) {
            j3 = c4373e.f16301e;
        }
        C4363h c4363h = null;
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
        if (c4373e != null) {
            c4363h = c4373e.f16285a;
        }
        do {
            xmlPullParser.next();
            if (C2502q0.m18343f(xmlPullParser, "Initialization")) {
                c4363h = m13018Q(xmlPullParser);
            } else {
                m12973u(xmlPullParser);
            }
        } while (!C2502q0.m18345d(xmlPullParser, "SegmentBase"));
        return m12983n(c4363h, m13014U, m13014U2, j2, j);
    }

    /* renamed from: f */
    protected C2545v0 m12999f(String str, String str2, int i, int i2, float f, int i3, int i4, int i5, String str3, List<C4359d> list, List<C4359d> list2, String str4, List<C4359d> list3, List<C4359d> list4) {
        String m12974t = m12974t(str2, str4);
        if ("audio/eac3".equals(m12974t)) {
            m12974t = m13024K(list4);
        }
        int m12990j0 = m12990j0(list);
        C2545v0.C2547b m18028V = new C2545v0.C2547b().m18031S(str).m18039K(str2).m18014e0(m12974t).m18041I(str4).m18024Z(i5).m18010g0(m12990j0).m18018c0(m13002d0(list) | m13006b0(list2) | m13004c0(list3) | m13004c0(list4)).m18028V(str3);
        if (C2512x.m18276s(m12974t)) {
            m18028V.m18004j0(i).m18033Q(i2).m18034P(f);
        } else if (C2512x.m18279p(m12974t)) {
            m18028V.m18042H(i3).m18012f0(i4);
        } else if (C2512x.m18277r(m12974t)) {
            int i6 = -1;
            if ("application/cea-608".equals(m12974t)) {
                i6 = m13033B(list2);
            } else if ("application/cea-708".equals(m12974t)) {
                i6 = m13032C(list2);
            }
            m18028V.m18044F(i6);
        }
        return m18028V.m18045E();
    }

    /* renamed from: f0 */
    protected AbstractC4368j.C4370b m12998f0(XmlPullParser xmlPullParser, AbstractC4368j.C4370b c4370b, long j, long j2, long j3, long j4, long j5) {
        long j6 = 1;
        long m13014U = m13014U(xmlPullParser, "timescale", c4370b != null ? c4370b.f16286b : 1L);
        long m13014U2 = m13014U(xmlPullParser, "presentationTimeOffset", c4370b != null ? c4370b.f16287c : 0L);
        long m13014U3 = m13014U(xmlPullParser, "duration", c4370b != null ? c4370b.f16289e : -9223372036854775807L);
        if (c4370b != null) {
            j6 = c4370b.f16288d;
        }
        long m13014U4 = m13014U(xmlPullParser, "startNumber", j6);
        long m12975s = m12975s(j3, j4);
        List<AbstractC4368j.C4372d> list = null;
        List<C4363h> list2 = null;
        C4363h c4363h = null;
        do {
            xmlPullParser.next();
            if (C2502q0.m18343f(xmlPullParser, "Initialization")) {
                c4363h = m13018Q(xmlPullParser);
            } else if (C2502q0.m18343f(xmlPullParser, "SegmentTimeline")) {
                list = m12994h0(xmlPullParser, m13014U, j2);
            } else if (C2502q0.m18343f(xmlPullParser, "SegmentURL")) {
                if (list2 == null) {
                    list2 = new ArrayList<>();
                }
                list2.add(m12992i0(xmlPullParser));
            } else {
                m12973u(xmlPullParser);
            }
        } while (!C2502q0.m18345d(xmlPullParser, "SegmentList"));
        if (c4370b != null) {
            if (c4363h == null) {
                c4363h = c4370b.f16285a;
            }
            if (list == null) {
                list = c4370b.f16290f;
            }
            if (list2 == null) {
                list2 = c4370b.f16294j;
            }
        }
        return m12989k(c4363h, m13014U, m13014U2, m13014U4, m13014U3, list, m12975s, list2, j5, j);
    }

    /* renamed from: g */
    protected C4356b m12997g(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, C4362g c4362g, C4377n c4377n, C4374k c4374k, Uri uri, List<C4361f> list) {
        return new C4356b(j, j2, j3, z, j4, j5, j6, j7, c4362g, c4377n, c4374k, uri, list);
    }

    /* renamed from: g0 */
    protected AbstractC4368j.C4371c m12996g0(XmlPullParser xmlPullParser, AbstractC4368j.C4371c c4371c, List<C4359d> list, long j, long j2, long j3, long j4, long j5) {
        long j6 = 1;
        long m13014U = m13014U(xmlPullParser, "timescale", c4371c != null ? c4371c.f16286b : 1L);
        long m13014U2 = m13014U(xmlPullParser, "presentationTimeOffset", c4371c != null ? c4371c.f16287c : 0L);
        long m13014U3 = m13014U(xmlPullParser, "duration", c4371c != null ? c4371c.f16289e : -9223372036854775807L);
        if (c4371c != null) {
            j6 = c4371c.f16288d;
        }
        long m13014U4 = m13014U(xmlPullParser, "startNumber", j6);
        long m13015T = m13015T(list);
        long m12975s = m12975s(j3, j4);
        List<AbstractC4368j.C4372d> list2 = null;
        C4376m m12980o0 = m12980o0(xmlPullParser, "media", c4371c != null ? c4371c.f16296k : null);
        C4376m m12980o02 = m12980o0(xmlPullParser, "initialization", c4371c != null ? c4371c.f16295j : null);
        C4363h c4363h = null;
        while (true) {
            xmlPullParser.next();
            if (C2502q0.m18343f(xmlPullParser, "Initialization")) {
                c4363h = m13018Q(xmlPullParser);
            } else if (C2502q0.m18343f(xmlPullParser, "SegmentTimeline")) {
                list2 = m12994h0(xmlPullParser, m13014U, j2);
            } else {
                m12973u(xmlPullParser);
            }
            if (C2502q0.m18345d(xmlPullParser, "SegmentTemplate")) {
                break;
            }
        }
        if (c4371c != null) {
            if (c4363h == null) {
                c4363h = c4371c.f16285a;
            }
            if (list2 == null) {
                list2 = c4371c.f16290f;
            }
        }
        return m12987l(c4363h, m13014U, m13014U2, m13014U4, m13015T, m13014U3, list2, m12975s, m12980o02, m12980o0, j5, j);
    }

    /* renamed from: h */
    protected C4361f m12995h(String str, long j, List<C4355a> list, List<C4360e> list2, C4359d c4359d) {
        return new C4361f(str, j, list, list2, c4359d);
    }

    /* renamed from: h0 */
    protected List<AbstractC4368j.C4372d> m12994h0(XmlPullParser xmlPullParser, long j, long j2) {
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        long j4 = -9223372036854775807L;
        boolean z = false;
        int i = 0;
        do {
            xmlPullParser.next();
            if (C2502q0.m18343f(xmlPullParser, "S")) {
                long m13014U = m13014U(xmlPullParser, C6817am.f26898aH, -9223372036854775807L);
                if (z) {
                    j3 = m13007b(arrayList, j3, j4, i, m13014U);
                }
                if (m13014U == -9223372036854775807L) {
                    m13014U = j3;
                }
                j4 = m13014U(xmlPullParser, "d", -9223372036854775807L);
                i = m13017R(xmlPullParser, "r", 0);
                j3 = m13014U;
                z = true;
            } else {
                m12973u(xmlPullParser);
            }
        } while (!C2502q0.m18345d(xmlPullParser, "SegmentTimeline"));
        if (z) {
            m13007b(arrayList, j3, j4, i, C2500p0.m18445I0(j2, j, 1000L));
        }
        return arrayList;
    }

    /* renamed from: i */
    protected C4363h m12993i(String str, long j, long j2) {
        return new C4363h(str, j, j2);
    }

    /* renamed from: i0 */
    protected C4363h m12992i0(XmlPullParser xmlPullParser) {
        return m13009Z(xmlPullParser, "media", "mediaRange");
    }

    /* renamed from: j */
    protected AbstractC4364i m12991j(C4358a c4358a, String str, String str2, ArrayList<C1860t.C1862b> arrayList, ArrayList<C4359d> arrayList2) {
        C2545v0.C2547b m18052n = c4358a.f16244a.m18052n();
        if (str != null) {
            m18052n.m18029U(str);
        }
        String str3 = c4358a.f16247d;
        if (str3 != null) {
            str2 = str3;
        }
        ArrayList<C1860t.C1862b> arrayList3 = c4358a.f16248e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            m12976r(arrayList3);
            m18052n.m18038L(new C1860t(str2, arrayList3));
        }
        ArrayList<C4359d> arrayList4 = c4358a.f16249f;
        arrayList4.addAll(arrayList2);
        return AbstractC4364i.m12961o(c4358a.f16250g, m18052n.m18045E(), c4358a.f16245b, c4358a.f16246c, arrayList4);
    }

    /* renamed from: j0 */
    protected int m12990j0(List<C4359d> list) {
        for (int i = 0; i < list.size(); i++) {
            C4359d c4359d = list.get(i);
            if ("urn:mpeg:dash:role:2011".equalsIgnoreCase(c4359d.f16251a) && "main".equals(c4359d.f16252b)) {
                return 1;
            }
        }
        return 0;
    }

    /* renamed from: k */
    protected AbstractC4368j.C4370b m12989k(C4363h c4363h, long j, long j2, long j3, long j4, List<AbstractC4368j.C4372d> list, long j5, List<C4363h> list2, long j6, long j7) {
        return new AbstractC4368j.C4370b(c4363h, j, j2, j3, j4, list, j5, list2, C1880i0.m20606c(j6), C1880i0.m20606c(j7));
    }

    /* renamed from: k0 */
    protected C4374k m12988k0(XmlPullParser xmlPullParser) {
        long j = -9223372036854775807L;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        float f = -3.4028235E38f;
        float f2 = -3.4028235E38f;
        while (true) {
            xmlPullParser.next();
            if (C2502q0.m18343f(xmlPullParser, "Latency")) {
                j = m13014U(xmlPullParser, "target", -9223372036854775807L);
                j2 = m13014U(xmlPullParser, "min", -9223372036854775807L);
                j3 = m13014U(xmlPullParser, "max", -9223372036854775807L);
            } else if (C2502q0.m18343f(xmlPullParser, "PlaybackRate")) {
                f = m13020O(xmlPullParser, "min", -3.4028235E38f);
                f2 = m13020O(xmlPullParser, "max", -3.4028235E38f);
            }
            long j4 = j;
            long j5 = j2;
            long j6 = j3;
            float f3 = f;
            float f4 = f2;
            if (C2502q0.m18345d(xmlPullParser, "ServiceDescription")) {
                return new C4374k(j4, j5, j6, f3, f4);
            }
            j = j4;
            j2 = j5;
            j3 = j6;
            f = f3;
            f2 = f4;
        }
    }

    /* renamed from: l */
    protected AbstractC4368j.C4371c m12987l(C4363h c4363h, long j, long j2, long j3, long j4, long j5, List<AbstractC4368j.C4372d> list, long j6, C4376m c4376m, C4376m c4376m2, long j7, long j8) {
        return new AbstractC4368j.C4371c(c4363h, j, j2, j3, j4, j5, list, j6, c4376m, c4376m2, C1880i0.m20606c(j7), C1880i0.m20606c(j8));
    }

    /* renamed from: m */
    protected AbstractC4368j.C4372d m12985m(long j, long j2) {
        return new AbstractC4368j.C4372d(j, j2);
    }

    /* renamed from: n */
    protected AbstractC4368j.C4373e m12983n(C4363h c4363h, long j, long j2, long j3, long j4) {
        return new AbstractC4368j.C4373e(c4363h, j, j2, j3, j4);
    }

    /* renamed from: n0 */
    protected int m12982n0(String str) {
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
    protected C4377n m12981o(String str, String str2) {
        return new C4377n(str, str2);
    }

    /* renamed from: o0 */
    protected C4376m m12980o0(XmlPullParser xmlPullParser, String str, C4376m c4376m) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? C4376m.m12932b(attributeValue) : c4376m;
    }

    /* renamed from: p0 */
    protected C4377n m12978p0(XmlPullParser xmlPullParser) {
        return m12981o(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    @Override // com.google.android.exoplayer2.upstream.C4602h0.AbstractC4603a
    /* renamed from: v */
    public C4356b mo12103a(Uri uri, InputStream inputStream) {
        try {
            XmlPullParser newPullParser = this.f16243e.newPullParser();
            newPullParser.setInput(inputStream, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return m13013V(newPullParser, uri.toString());
            }
            throw new C1876h1("inputStream does not contain a valid media presentation description");
        } catch (XmlPullParserException e) {
            throw new C1876h1(e);
        }
    }

    /* renamed from: w */
    protected C4355a m12971w(XmlPullParser xmlPullParser, String str, AbstractC4368j abstractC4368j, long j, long j2, long j3, long j4, long j5) {
        String str2;
        long j6;
        String str3;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList<C1860t.C1862b> arrayList5;
        String str4;
        Object obj;
        ArrayList arrayList6;
        int i;
        ArrayList<C4359d> arrayList7;
        long m12968z;
        C4357c c4357c = this;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int m13017R = m13017R(xmlPullParser2, "id", -1);
        int m13030E = m13030E(xmlPullParser);
        String attributeValue = xmlPullParser2.getAttributeValue(null, "mimeType");
        String attributeValue2 = xmlPullParser2.getAttributeValue(null, "codecs");
        int m13017R2 = m13017R(xmlPullParser2, "width", -1);
        int m13017R3 = m13017R(xmlPullParser2, "height", -1);
        float m13019P = m13019P(xmlPullParser2, -1.0f);
        int m13017R4 = m13017R(xmlPullParser2, "audioSamplingRate", -1);
        String str5 = "lang";
        String attributeValue3 = xmlPullParser2.getAttributeValue(null, str5);
        String attributeValue4 = xmlPullParser2.getAttributeValue(null, "label");
        ArrayList<C1860t.C1862b> arrayList8 = new ArrayList<>();
        ArrayList<C4359d> arrayList9 = new ArrayList<>();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        String str6 = str;
        AbstractC4368j.C4373e c4373e = abstractC4368j;
        int i2 = m13030E;
        String str7 = attributeValue3;
        String str8 = attributeValue4;
        String str9 = null;
        int i3 = -1;
        boolean z = false;
        long j7 = j2;
        long j8 = j3;
        while (true) {
            xmlPullParser.next();
            if (C2502q0.m18343f(xmlPullParser2, "BaseURL")) {
                if (!z) {
                    j7 = c4357c.m12968z(xmlPullParser2, j7);
                    str6 = c4357c.m13034A(xmlPullParser2, str6);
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
            } else if (C2502q0.m18343f(xmlPullParser2, "ContentProtection")) {
                Pair<String, C1860t.C1862b> m13031D = m13031D(xmlPullParser);
                long j9 = j8;
                Object obj2 = m13031D.first;
                if (obj2 != null) {
                    str9 = (String) obj2;
                }
                Object obj3 = m13031D.second;
                if (obj3 != null) {
                    arrayList8.add((C1860t.C1862b) obj3);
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
                if (C2502q0.m18343f(xmlPullParser2, "ContentComponent")) {
                    str7 = m12977q(str7, xmlPullParser2.getAttributeValue(null, str5));
                    i2 = m12979p(i2, m13030E(xmlPullParser));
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
                    if (C2502q0.m18343f(xmlPullParser2, "Role")) {
                        arrayList11.add(m13027H(xmlPullParser2, "Role"));
                    } else if (C2502q0.m18343f(xmlPullParser2, "AudioChannelConfiguration")) {
                        i3 = m12969y(xmlPullParser);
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
                    } else if (C2502q0.m18343f(xmlPullParser2, "Accessibility")) {
                        arrayList10.add(m13027H(xmlPullParser2, "Accessibility"));
                    } else if (C2502q0.m18343f(xmlPullParser2, "EssentialProperty")) {
                        arrayList12.add(m13027H(xmlPullParser2, "EssentialProperty"));
                    } else if (C2502q0.m18343f(xmlPullParser2, "SupplementalProperty")) {
                        arrayList13.add(m13027H(xmlPullParser2, "SupplementalProperty"));
                    } else if (C2502q0.m18343f(xmlPullParser2, "Representation")) {
                        j6 = j7;
                        arrayList = arrayList13;
                        arrayList2 = arrayList12;
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList10;
                        arrayList5 = arrayList8;
                        str4 = str5;
                        obj = null;
                        C4358a m13008a0 = m13008a0(xmlPullParser, str6, attributeValue, attributeValue2, m13017R2, m13017R3, m13019P, i3, m13017R4, str10, arrayList3, arrayList4, arrayList2, arrayList, c4373e, j4, j, j6, j10, j5);
                        int m12979p = m12979p(i4, C2512x.m18283l(m13008a0.f16244a.f10696l));
                        arrayList6 = arrayList14;
                        arrayList6.add(m13008a0);
                        xmlPullParser2 = xmlPullParser;
                        str6 = str6;
                        arrayList7 = arrayList9;
                        str7 = str10;
                        i2 = m12979p;
                        j8 = j10;
                    } else {
                        str2 = str10;
                        j6 = j7;
                        str3 = str6;
                        arrayList = arrayList13;
                        arrayList2 = arrayList12;
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList10;
                        ArrayList<C4359d> arrayList15 = arrayList9;
                        arrayList5 = arrayList8;
                        str4 = str5;
                        obj = null;
                        arrayList6 = arrayList14;
                        if (C2502q0.m18343f(xmlPullParser, "SegmentBase")) {
                            c4373e = m13000e0(xmlPullParser, (AbstractC4368j.C4373e) c4373e);
                            str6 = str3;
                            arrayList7 = arrayList15;
                            j8 = j10;
                            str7 = str2;
                            i2 = i4;
                            xmlPullParser2 = xmlPullParser;
                        } else {
                            if (C2502q0.m18343f(xmlPullParser, "SegmentList")) {
                                m12968z = m12968z(xmlPullParser, j10);
                                i = i4;
                                c4373e = m12998f0(xmlPullParser, (AbstractC4368j.C4370b) c4373e, j4, j, j6, m12968z, j5);
                                xmlPullParser2 = xmlPullParser;
                            } else {
                                j8 = j10;
                                i = i4;
                                if (C2502q0.m18343f(xmlPullParser, "SegmentTemplate")) {
                                    m12968z = m12968z(xmlPullParser, j8);
                                    xmlPullParser2 = xmlPullParser;
                                    c4373e = m12996g0(xmlPullParser, (AbstractC4368j.C4371c) c4373e, arrayList, j4, j, j6, m12968z, j5);
                                } else {
                                    xmlPullParser2 = xmlPullParser;
                                    if (C2502q0.m18343f(xmlPullParser2, "InbandEventStream")) {
                                        arrayList7 = arrayList15;
                                        arrayList7.add(m13027H(xmlPullParser2, "InbandEventStream"));
                                    } else {
                                        arrayList7 = arrayList15;
                                        if (C2502q0.m18343f(xmlPullParser2, "Label")) {
                                            str8 = m13016S(xmlPullParser);
                                        } else if (C2502q0.m18344e(xmlPullParser)) {
                                            m12970x(xmlPullParser);
                                        }
                                    }
                                    str6 = str3;
                                    str7 = str2;
                                    i2 = i;
                                }
                            }
                            j8 = m12968z;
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
            if (C2502q0.m18345d(xmlPullParser2, "AdaptationSet")) {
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
            c4357c = this;
        }
        ArrayList arrayList16 = new ArrayList(arrayList6.size());
        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
            arrayList16.add(m12991j((C4358a) arrayList6.get(i5), str8, str9, arrayList5, arrayList7));
        }
        return m13005c(m13017R, i2, arrayList16, arrayList4, arrayList2, arrayList);
    }

    /* renamed from: x */
    protected void m12970x(XmlPullParser xmlPullParser) {
        m12973u(xmlPullParser);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: y */
    protected int m12969y(XmlPullParser xmlPullParser) {
        char c;
        String m12986l0 = m12986l0(xmlPullParser, "schemeIdUri", null);
        m12986l0.hashCode();
        int i = -1;
        switch (m12986l0.hashCode()) {
            case -1352850286:
                if (m12986l0.equals("urn:mpeg:dash:23003:3:audio_channel_configuration:2011")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1138141449:
                if (m12986l0.equals("tag:dolby.com,2014:dash:audio_channel_configuration:2011")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -986633423:
                if (m12986l0.equals("urn:mpeg:mpegB:cicp:ChannelConfiguration")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 2036691300:
                if (m12986l0.equals("urn:dolby:dash:audio_channel_configuration:2011")) {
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
                i = m13017R(xmlPullParser, "value", -1);
                break;
            case 1:
            case 3:
                i = m13026I(xmlPullParser);
                break;
            case 2:
                i = m13012W(xmlPullParser);
                break;
        }
        do {
            xmlPullParser.next();
        } while (!C2502q0.m18345d(xmlPullParser, "AudioChannelConfiguration"));
        return i;
    }

    /* renamed from: z */
    protected long m12968z(XmlPullParser xmlPullParser, long j) {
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
