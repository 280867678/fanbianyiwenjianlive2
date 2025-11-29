package com.google.android.exoplayer2.source.dash.p320l;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import com.google.android.exoplayer2.source.dash.p320l.AbstractC4273j;
import com.google.android.exoplayer2.upstream.C4507h0;
import com.just.agentweb.AgentWebPermissions;
import com.p381uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6448am;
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
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1935l;
import p063c.p118i.p119a.p120a.p142k2.p144j.C2106a;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2456o0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2460q0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.C2470x;
import p063c.p118i.p182b.p183a.C2623c;
import p063c.p118i.p182b.p184b.AbstractC2716q;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.source.dash.l.c */
/* loaded from: classes.dex */
public class C4262c extends DefaultHandler implements C4507h0.AbstractC4508a<C4261b> {

    /* renamed from: a */
    private static final Pattern f16053a = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* renamed from: b */
    private static final Pattern f16054b = Pattern.compile("CC([1-4])=.*");

    /* renamed from: c */
    private static final Pattern f16055c = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: d */
    private static final int[] f16056d = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* renamed from: e */
    private final XmlPullParserFactory f16057e;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.exoplayer2.source.dash.l.c$a */
    /* loaded from: classes.dex */
    public static final class C4263a {

        /* renamed from: a */
        public final C2503v0 f16058a;

        /* renamed from: b */
        public final String f16059b;

        /* renamed from: c */
        public final AbstractC4273j f16060c;

        /* renamed from: d */
        public final String f16061d;

        /* renamed from: e */
        public final ArrayList<C1818t.C1820b> f16062e;

        /* renamed from: f */
        public final ArrayList<C4264d> f16063f;

        /* renamed from: g */
        public final long f16064g;

        public C4263a(C2503v0 c2503v0, String str, AbstractC4273j abstractC4273j, String str2, ArrayList<C1818t.C1820b> arrayList, ArrayList<C4264d> arrayList2, long j) {
            this.f16058a = c2503v0;
            this.f16059b = str;
            this.f16060c = abstractC4273j;
            this.f16061d = str2;
            this.f16062e = arrayList;
            this.f16063f = arrayList2;
            this.f16064g = j;
        }
    }

    public C4262c() {
        try {
            this.f16057e = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: B */
    protected static int m18409B(List<C4264d> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            C4264d c4264d = list.get(i);
            if ("urn:scte:dash:cc:cea-608:2015".equals(c4264d.f16065a) && (str = c4264d.f16066b) != null) {
                Matcher matcher = f16054b.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                String valueOf = String.valueOf(c4264d.f16066b);
                C2467u.m12054h("MpdParser", valueOf.length() != 0 ? "Unable to parse CEA-608 channel number from: ".concat(valueOf) : new String("Unable to parse CEA-608 channel number from: "));
            }
        }
        return -1;
    }

    /* renamed from: C */
    protected static int m18410C(List<C4264d> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            C4264d c4264d = list.get(i);
            if ("urn:scte:dash:cc:cea-708:2015".equals(c4264d.f16065a) && (str = c4264d.f16066b) != null) {
                Matcher matcher = f16055c.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                String valueOf = String.valueOf(c4264d.f16066b);
                C2467u.m12054h("MpdParser", valueOf.length() != 0 ? "Unable to parse CEA-708 service block number from: ".concat(valueOf) : new String("Unable to parse CEA-708 service block number from: "));
            }
        }
        return -1;
    }

    /* renamed from: G */
    protected static long m18411G(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : C2458p0.m11901D0(attributeValue);
    }

    /* renamed from: H */
    protected static C4264d m18412H(XmlPullParser xmlPullParser, String str) {
        String m18423l0 = m18423l0(xmlPullParser, "schemeIdUri", "");
        String m18423l02 = m18423l0(xmlPullParser, "value", null);
        String m18423l03 = m18423l0(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!C2460q0.m12011d(xmlPullParser, str));
        return new C4264d(m18423l0, m18423l02, m18423l03);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: I */
    protected static int m18413I(XmlPullParser xmlPullParser) {
        char c;
        String m11935U0 = C2458p0.m11935U0(xmlPullParser.getAttributeValue(null, "value"));
        if (m11935U0 == null) {
            return -1;
        }
        switch (m11935U0.hashCode()) {
            case 1596796:
                if (m11935U0.equals("4000")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 2937391:
                if (m11935U0.equals("a000")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 3094035:
                if (m11935U0.equals("f801")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 3133436:
                if (m11935U0.equals("fa01")) {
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
    protected static long m18414J(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : C2458p0.m11903E0(attributeValue);
    }

    /* renamed from: K */
    protected static String m18415K(List<C4264d> list) {
        for (int i = 0; i < list.size(); i++) {
            C4264d c4264d = list.get(i);
            String str = c4264d.f16065a;
            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) && "JOC".equals(c4264d.f16066b)) {
                return "audio/eac3-joc";
            }
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && "ec+3".equals(c4264d.f16066b)) {
                return "audio/eac3-joc";
            }
        }
        return "audio/eac3";
    }

    /* renamed from: O */
    protected static float m18416O(XmlPullParser xmlPullParser, String str, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? f : Float.parseFloat(attributeValue);
    }

    /* renamed from: P */
    protected static float m18417P(XmlPullParser xmlPullParser, float f) {
        String group;
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = f16053a.matcher(attributeValue);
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
    protected static int m18418R(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i : Integer.parseInt(attributeValue);
    }

    /* renamed from: T */
    protected static long m18419T(List<C4264d> list) {
        for (int i = 0; i < list.size(); i++) {
            C4264d c4264d = list.get(i);
            if ("http://dashif.org/guidelines/last-segment-number".equalsIgnoreCase(c4264d.f16065a)) {
                return Long.parseLong(c4264d.f16066b);
            }
        }
        return -1L;
    }

    /* renamed from: U */
    protected static long m18420U(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Long.parseLong(attributeValue);
    }

    /* renamed from: W */
    protected static int m18421W(XmlPullParser xmlPullParser) {
        int m18418R = m18418R(xmlPullParser, "value", -1);
        if (m18418R >= 0) {
            int[] iArr = f16056d;
            if (m18418R >= iArr.length) {
                return -1;
            }
            return iArr[m18418R];
        }
        return -1;
    }

    /* renamed from: b */
    private long m18422b(List<AbstractC4273j.C4277d> list, long j, long j2, int i, long j3) {
        int m11968l = i >= 0 ? i + 1 : (int) C2458p0.m11968l(j3 - j, j2);
        for (int i2 = 0; i2 < m11968l; i2++) {
            list.add(mo15131m(j, j2));
            j += j2;
        }
        return j;
    }

    /* renamed from: l0 */
    protected static String m18423l0(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    /* renamed from: m0 */
    protected static String m18424m0(XmlPullParser xmlPullParser, String str) {
        String str2 = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                str2 = xmlPullParser.getText();
            } else {
                m18430u(xmlPullParser);
            }
        } while (!C2460q0.m12011d(xmlPullParser, str));
        return str2;
    }

    /* renamed from: p */
    private static int m18425p(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        C2427f.m11767f(i == i2);
        return i;
    }

    /* renamed from: q */
    private static String m18426q(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        C2427f.m11767f(str.equals(str2));
        return str;
    }

    /* renamed from: r */
    private static void m18427r(ArrayList<C1818t.C1820b> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C1818t.C1820b c1820b = arrayList.get(size);
            if (!c1820b.mo7534D()) {
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    } else if (arrayList.get(i).mo7539l(c1820b)) {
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
    private static long m18428s(long j, long j2) {
        if (j2 != -9223372036854775807L) {
            j = j2;
        }
        if (j == Long.MAX_VALUE) {
            return -9223372036854775807L;
        }
        return j;
    }

    /* renamed from: t */
    private static String m18429t(String str, String str2) {
        if (C2470x.m12078p(str)) {
            return C2470x.m12065c(str2);
        }
        if (C2470x.m12081s(str)) {
            return C2470x.m12077o(str2);
        }
        if (C2470x.m12080r(str)) {
            return "application/x-rawcc".equals(str) ? C2470x.m12072j(str2) : str;
        } else if (!"application/mp4".equals(str)) {
            return null;
        } else {
            String m12069g = C2470x.m12069g(str2);
            return "text/vtt".equals(m12069g) ? "application/x-mp4-vtt" : m12069g;
        }
    }

    /* renamed from: u */
    public static void m18430u(XmlPullParser xmlPullParser) {
        if (!C2460q0.m12012e(xmlPullParser)) {
            return;
        }
        int i = 1;
        while (i != 0) {
            xmlPullParser.next();
            if (C2460q0.m12012e(xmlPullParser)) {
                i++;
            } else if (C2460q0.m12010c(xmlPullParser)) {
                i--;
            }
        }
    }

    /* renamed from: A */
    protected String mo15097A(XmlPullParser xmlPullParser, String str) {
        return C2456o0.m11889c(str, m18424m0(xmlPullParser, "BaseURL"));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0098  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Pair<String, C1818t.C1820b> mo15098D(XmlPullParser xmlPullParser) {
        String str;
        UUID uuid;
        UUID uuid2;
        byte[] bArr;
        byte[] bArr2;
        C1818t.C1820b c1820b = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue != null) {
            String m11935U0 = C2458p0.m11935U0(attributeValue);
            m11935U0.hashCode();
            char c = 65535;
            switch (m11935U0.hashCode()) {
                case 489446379:
                    if (m11935U0.equals("urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95")) {
                        c = 0;
                        break;
                    }
                    break;
                case 755418770:
                    if (m11935U0.equals("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1812765994:
                    if (m11935U0.equals("urn:mpeg:dash:mp4protection:2011")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    uuid = C1838i0.f7947e;
                    str = null;
                    uuid2 = null;
                    bArr = uuid2;
                    bArr2 = uuid2;
                    break;
                case 1:
                    uuid = C1838i0.f7946d;
                    str = null;
                    uuid2 = null;
                    bArr = uuid2;
                    bArr2 = uuid2;
                    break;
                case 2:
                    str = xmlPullParser.getAttributeValue(null, "value");
                    String m12009b = C2460q0.m12009b(xmlPullParser, "default_KID");
                    if (!TextUtils.isEmpty(m12009b) && !"00000000-0000-0000-0000-000000000000".equals(m12009b)) {
                        String[] split = m12009b.split("\\s+");
                        UUID[] uuidArr = new UUID[split.length];
                        for (int i = 0; i < split.length; i++) {
                            uuidArr[i] = UUID.fromString(split[i]);
                        }
                        uuid = C1838i0.f7944b;
                        bArr = null;
                        bArr2 = C1935l.m9357b(uuid, uuidArr, null);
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
                if (!C2460q0.m12013f(xmlPullParser, "ms:laurl")) {
                    bArr = xmlPullParser.getAttributeValue(null, "licenseUrl");
                    bArr2 = bArr2;
                } else if (bArr2 == null && C2460q0.m12014g(xmlPullParser, "pssh") && xmlPullParser.next() == 4) {
                    byte[] decode = Base64.decode(xmlPullParser.getText(), 0);
                    UUID m9361f = C1935l.m9361f(decode);
                    if (m9361f == null) {
                        C2467u.m12054h("MpdParser", "Skipping malformed cenc:pssh data");
                        uuid = m9361f;
                        bArr2 = null;
                    } else {
                        bArr2 = decode;
                        uuid = m9361f;
                    }
                } else {
                    if (bArr2 == null) {
                        UUID uuid3 = C1838i0.f7947e;
                        if (uuid3.equals(uuid) && C2460q0.m12013f(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                            bArr2 = C1935l.m9356a(uuid3, Base64.decode(xmlPullParser.getText(), 0));
                        }
                    }
                    m18430u(xmlPullParser);
                    bArr2 = bArr2;
                }
            } while (!C2460q0.m12011d(xmlPullParser, "ContentProtection"));
            if (uuid != null) {
                c1820b = new C1818t.C1820b(uuid, bArr, "video/mp4", bArr2);
            }
            return Pair.create(str, c1820b);
        }
        str = null;
        uuid = null;
        uuid2 = uuid;
        bArr = uuid2;
        bArr2 = uuid2;
        do {
            xmlPullParser.next();
            if (!C2460q0.m12013f(xmlPullParser, "ms:laurl")) {
            }
        } while (!C2460q0.m12011d(xmlPullParser, "ContentProtection"));
        if (uuid != null) {
        }
        return Pair.create(str, c1820b);
    }

    /* renamed from: E */
    protected int mo15099E(XmlPullParser xmlPullParser) {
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
    protected int mo15100F(String str) {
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
    protected Pair<Long, C2106a> mo15101L(XmlPullParser xmlPullParser, String str, String str2, long j, ByteArrayOutputStream byteArrayOutputStream) {
        long m18420U = m18420U(xmlPullParser, "id", 0L);
        long m18420U2 = m18420U(xmlPullParser, "duration", -9223372036854775807L);
        long m18420U3 = m18420U(xmlPullParser, "presentationTime", 0L);
        long m11911I0 = C2458p0.m11911I0(m18420U2, 1000L, j);
        long m11911I02 = C2458p0.m11911I0(m18420U3, 1000000L, j);
        String m18423l0 = m18423l0(xmlPullParser, "messageData", null);
        byte[] mo15102M = mo15102M(xmlPullParser, byteArrayOutputStream);
        Long valueOf = Long.valueOf(m11911I02);
        if (m18423l0 != null) {
            mo15102M = C2458p0.m11965j0(m18423l0);
        }
        return Pair.create(valueOf, mo15114d(str, str2, m18420U, m11911I0, mo15102M));
    }

    /* renamed from: M */
    protected byte[] mo15102M(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) {
        byteArrayOutputStream.reset();
        XmlSerializer newSerializer = Xml.newSerializer();
        newSerializer.setOutput(byteArrayOutputStream, C2623c.f11982c.name());
        while (true) {
            xmlPullParser.nextToken();
            if (C2460q0.m12011d(xmlPullParser, "Event")) {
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
    protected C4265e mo15103N(XmlPullParser xmlPullParser) {
        String m18423l0 = m18423l0(xmlPullParser, "schemeIdUri", "");
        String m18423l02 = m18423l0(xmlPullParser, "value", "");
        long m18420U = m18420U(xmlPullParser, "timescale", 1L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
        do {
            xmlPullParser.next();
            if (C2460q0.m12013f(xmlPullParser, "Event")) {
                arrayList.add(mo15101L(xmlPullParser, m18423l0, m18423l02, m18420U, byteArrayOutputStream));
            } else {
                m18430u(xmlPullParser);
            }
        } while (!C2460q0.m12011d(xmlPullParser, "EventStream"));
        long[] jArr = new long[arrayList.size()];
        C2106a[] c2106aArr = new C2106a[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            Pair pair = (Pair) arrayList.get(i);
            jArr[i] = ((Long) pair.first).longValue();
            c2106aArr[i] = (C2106a) pair.second;
        }
        return mo15116e(m18423l0, m18423l02, m18420U, jArr, c2106aArr);
    }

    /* renamed from: Q */
    protected C4268h mo15104Q(XmlPullParser xmlPullParser) {
        return mo15109Z(xmlPullParser, "sourceURL", "range");
    }

    /* renamed from: S */
    protected String mo15105S(XmlPullParser xmlPullParser) {
        return m18424m0(xmlPullParser, "Label");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0199  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected C4261b mo15106V(XmlPullParser xmlPullParser, String str) {
        long j;
        String str2;
        ArrayList arrayList;
        long j2;
        C4262c c4262c = this;
        long m18411G = m18411G(xmlPullParser, "availabilityStartTime", -9223372036854775807L);
        long m18414J = m18414J(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long m18414J2 = m18414J(xmlPullParser, "minBufferTime", -9223372036854775807L);
        boolean equals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long m18414J3 = equals ? m18414J(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long m18414J4 = equals ? m18414J(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long m18414J5 = equals ? m18414J(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        long m18411G2 = m18411G(xmlPullParser, "publishTime", -9223372036854775807L);
        long j3 = 0;
        long j4 = equals ? 0L : -9223372036854775807L;
        ArrayList arrayList2 = new ArrayList();
        if (equals) {
            j3 = -9223372036854775807L;
        }
        String str3 = str;
        C4267g c4267g = null;
        C4282n c4282n = null;
        Uri uri = null;
        C4279k c4279k = null;
        long j5 = j3;
        long j6 = j4;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            xmlPullParser.next();
            if (!C2460q0.m12013f(xmlPullParser, "BaseURL")) {
                if (C2460q0.m12013f(xmlPullParser, "ProgramInformation")) {
                    c4267g = mo15108Y(xmlPullParser);
                } else if (C2460q0.m12013f(xmlPullParser, "UTCTiming")) {
                    c4282n = mo15136p0(xmlPullParser);
                } else if (C2460q0.m12013f(xmlPullParser, AgentWebPermissions.ACTION_LOCATION)) {
                    uri = Uri.parse(xmlPullParser.nextText());
                } else if (C2460q0.m12013f(xmlPullParser, "ServiceDescription")) {
                    c4279k = mo15129k0(xmlPullParser);
                } else {
                    if (!C2460q0.m12013f(xmlPullParser, "Period") || z2) {
                        j = j6;
                        str2 = str3;
                        arrayList = arrayList2;
                        m18430u(xmlPullParser);
                    } else {
                        j = j6;
                        ArrayList arrayList3 = arrayList2;
                        str2 = str3;
                        Pair<C4266f, Long> mo15107X = mo15107X(xmlPullParser, str3, j5, j6, m18411G, m18414J4);
                        C4266f c4266f = (C4266f) mo15107X.first;
                        if (c4266f.f16074b != -9223372036854775807L) {
                            long longValue = ((Long) mo15107X.second).longValue();
                            if (longValue == -9223372036854775807L) {
                                arrayList = arrayList3;
                                j5 = -9223372036854775807L;
                            } else {
                                arrayList = arrayList3;
                                j5 = c4266f.f16074b + longValue;
                            }
                            arrayList.add(c4266f);
                        } else if (!equals) {
                            int size = arrayList3.size();
                            StringBuilder sb = new StringBuilder(47);
                            sb.append("Unable to determine start of period ");
                            sb.append(size);
                            throw new C1834h1(sb.toString());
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
                j6 = c4262c.mo15141z(xmlPullParser, j6);
                str2 = c4262c.mo15097A(xmlPullParser, str3);
                arrayList = arrayList2;
                z = true;
            } else {
                j = j6;
                str2 = str3;
                arrayList = arrayList2;
                j6 = j;
            }
            if (C2460q0.m12011d(xmlPullParser, "MPD")) {
                if (m18414J == -9223372036854775807L) {
                    if (j5 != -9223372036854775807L) {
                        j2 = j5;
                        if (!arrayList.isEmpty()) {
                            throw new C1834h1("No periods found.");
                        }
                        return mo15120g(m18411G, j2, m18414J2, equals, m18414J3, m18414J4, m18414J5, m18411G2, c4267g, c4282n, c4279k, uri, arrayList);
                    } else if (!equals) {
                        throw new C1834h1("Unable to determine duration of static manifest.");
                    }
                }
                j2 = m18414J;
                if (!arrayList.isEmpty()) {
                }
            } else {
                c4262c = this;
                arrayList2 = arrayList;
                str3 = str2;
            }
        }
    }

    /* renamed from: X */
    protected Pair<C4266f, Long> mo15107X(XmlPullParser xmlPullParser, String str, long j, long j2, long j3, long j4) {
        long j5;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Object obj;
        long j6;
        AbstractC4273j mo15121g0;
        C4262c c4262c = this;
        Object obj2 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        long m18414J = m18414J(xmlPullParser, "start", j);
        long j7 = -9223372036854775807L;
        long j8 = j3 != -9223372036854775807L ? j3 + m18414J : -9223372036854775807L;
        long m18414J2 = m18414J(xmlPullParser, "duration", -9223372036854775807L);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        String str3 = str;
        long j9 = j2;
        long j10 = -9223372036854775807L;
        AbstractC4273j.C4278e c4278e = null;
        C4264d c4264d = null;
        boolean z = false;
        while (true) {
            xmlPullParser.next();
            if (!C2460q0.m12013f(xmlPullParser, "BaseURL")) {
                if (C2460q0.m12013f(xmlPullParser, "AdaptationSet")) {
                    j5 = j9;
                    str2 = str3;
                    arrayList = arrayList3;
                    arrayList.add(mo15138w(xmlPullParser, str3, c4278e, m18414J2, j9, j10, j8, j4));
                    arrayList2 = arrayList4;
                } else {
                    j5 = j9;
                    ArrayList arrayList5 = arrayList4;
                    str2 = str3;
                    arrayList = arrayList3;
                    if (C2460q0.m12013f(xmlPullParser, "EventStream")) {
                        arrayList5.add(mo15103N(xmlPullParser));
                        arrayList2 = arrayList5;
                    } else {
                        arrayList2 = arrayList5;
                        if (C2460q0.m12013f(xmlPullParser, "SegmentBase")) {
                            c4278e = mo15117e0(xmlPullParser, null);
                            obj = null;
                            j9 = j5;
                            str3 = str2;
                            j6 = -9223372036854775807L;
                        } else {
                            if (C2460q0.m12013f(xmlPullParser, "SegmentList")) {
                                long mo15141z = mo15141z(xmlPullParser, -9223372036854775807L);
                                obj = null;
                                mo15121g0 = mo15119f0(xmlPullParser, null, j8, m18414J2, j5, mo15141z, j4);
                                j10 = mo15141z;
                                j9 = j5;
                                str3 = str2;
                                j6 = -9223372036854775807L;
                            } else {
                                obj = null;
                                if (C2460q0.m12013f(xmlPullParser, "SegmentTemplate")) {
                                    long mo15141z2 = mo15141z(xmlPullParser, -9223372036854775807L);
                                    j6 = -9223372036854775807L;
                                    mo15121g0 = mo15121g0(xmlPullParser, null, AbstractC2716q.m13328p(), j8, m18414J2, j5, mo15141z2, j4);
                                    j10 = mo15141z2;
                                    j9 = j5;
                                    str3 = str2;
                                } else {
                                    j6 = -9223372036854775807L;
                                    if (C2460q0.m12013f(xmlPullParser, "AssetIdentifier")) {
                                        c4264d = m18412H(xmlPullParser, "AssetIdentifier");
                                    } else {
                                        m18430u(xmlPullParser);
                                    }
                                    j9 = j5;
                                    str3 = str2;
                                }
                            }
                            c4278e = mo15121g0;
                        }
                    }
                }
                obj = null;
                j6 = -9223372036854775807L;
                j9 = j5;
                str3 = str2;
            } else if (!z) {
                j9 = c4262c.mo15141z(xmlPullParser, j9);
                str3 = c4262c.mo15097A(xmlPullParser, str3);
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
            if (C2460q0.m12011d(xmlPullParser, "Period")) {
                return Pair.create(mo15122h(attributeValue, m18414J, arrayList, arrayList2, c4264d), Long.valueOf(m18414J2));
            }
            arrayList3 = arrayList;
            obj2 = obj;
            arrayList4 = arrayList2;
            j7 = j6;
            c4262c = this;
        }
    }

    /* renamed from: Y */
    protected C4267g mo15108Y(XmlPullParser xmlPullParser) {
        String str = null;
        String m18423l0 = m18423l0(xmlPullParser, "moreInformationURL", null);
        String m18423l02 = m18423l0(xmlPullParser, "lang", null);
        String str2 = null;
        String str3 = null;
        while (true) {
            xmlPullParser.next();
            if (C2460q0.m12013f(xmlPullParser, "Title")) {
                str = xmlPullParser.nextText();
            } else if (C2460q0.m12013f(xmlPullParser, "Source")) {
                str2 = xmlPullParser.nextText();
            } else if (C2460q0.m12013f(xmlPullParser, "Copyright")) {
                str3 = xmlPullParser.nextText();
            } else {
                m18430u(xmlPullParser);
            }
            String str4 = str3;
            if (C2460q0.m12011d(xmlPullParser, "ProgramInformation")) {
                return new C4267g(str, str2, str4, m18423l0, m18423l02);
            }
            str3 = str4;
        }
    }

    /* renamed from: Z */
    protected C4268h mo15109Z(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        long j2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j = Long.parseLong(split[0]);
            if (split.length == 2) {
                j2 = (Long.parseLong(split[1]) - j) + 1;
                return mo15124i(attributeValue, j, j2);
            }
        } else {
            j = 0;
        }
        j2 = -1;
        return mo15124i(attributeValue, j, j2);
    }

    /* renamed from: a0 */
    protected C4263a mo15110a0(XmlPullParser xmlPullParser, String str, String str2, String str3, int i, int i2, float f, int i3, int i4, String str4, List<C4264d> list, List<C4264d> list2, List<C4264d> list3, List<C4264d> list4, AbstractC4273j abstractC4273j, long j, long j2, long j3, long j4, long j5) {
        long j6;
        String str5;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int i5;
        long mo15141z;
        AbstractC4273j.C4278e c4278e;
        C4262c c4262c = this;
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        int m18418R = m18418R(xmlPullParser, "bandwidth", -1);
        String m18423l0 = m18423l0(xmlPullParser, "mimeType", str2);
        String m18423l02 = m18423l0(xmlPullParser, "codecs", str3);
        int m18418R2 = m18418R(xmlPullParser, "width", i);
        int m18418R3 = m18418R(xmlPullParser, "height", i2);
        float m18417P = m18417P(xmlPullParser, f);
        int m18418R4 = m18418R(xmlPullParser, "audioSamplingRate", i4);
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
        AbstractC4273j abstractC4273j2 = abstractC4273j;
        while (true) {
            xmlPullParser.next();
            if (!C2460q0.m12013f(xmlPullParser, "BaseURL")) {
                if (C2460q0.m12013f(xmlPullParser, "AudioChannelConfiguration")) {
                    c4278e = abstractC4273j2;
                    str5 = str6;
                    arrayList4 = arrayList7;
                    i5 = mo15140y(xmlPullParser);
                } else if (C2460q0.m12013f(xmlPullParser, "SegmentBase")) {
                    AbstractC4273j.C4278e mo15117e0 = c4262c.mo15117e0(xmlPullParser, (AbstractC4273j.C4278e) abstractC4273j2);
                    str5 = str6;
                    arrayList4 = arrayList7;
                    i5 = i6;
                    c4278e = mo15117e0;
                } else {
                    if (C2460q0.m12013f(xmlPullParser, "SegmentList")) {
                        mo15141z = c4262c.mo15141z(xmlPullParser, j8);
                        j6 = j7;
                        str5 = str6;
                        arrayList = arrayList10;
                        arrayList2 = arrayList8;
                        arrayList3 = arrayList9;
                        abstractC4273j2 = mo15119f0(xmlPullParser, (AbstractC4273j.C4275b) abstractC4273j2, j, j2, j6, mo15141z, j5);
                        arrayList4 = arrayList7;
                    } else {
                        j6 = j7;
                        str5 = str6;
                        arrayList = arrayList10;
                        arrayList2 = arrayList8;
                        arrayList3 = arrayList9;
                        if (C2460q0.m12013f(xmlPullParser, "SegmentTemplate")) {
                            mo15141z = c4262c.mo15141z(xmlPullParser, j8);
                            arrayList4 = arrayList7;
                            abstractC4273j2 = mo15121g0(xmlPullParser, (AbstractC4273j.C4276c) abstractC4273j2, list4, j, j2, j6, mo15141z, j5);
                        } else {
                            arrayList4 = arrayList7;
                            if (C2460q0.m12013f(xmlPullParser, "ContentProtection")) {
                                Pair<String, C1818t.C1820b> mo15098D = mo15098D(xmlPullParser);
                                Object obj = mo15098D.first;
                                if (obj != null) {
                                    str7 = (String) obj;
                                }
                                Object obj2 = mo15098D.second;
                                if (obj2 != null) {
                                    arrayList4.add((C1818t.C1820b) obj2);
                                }
                                i5 = i6;
                                j7 = j6;
                                arrayList6 = arrayList;
                                arrayList5 = arrayList2;
                                arrayList9 = arrayList3;
                                c4278e = abstractC4273j2;
                            } else {
                                if (C2460q0.m12013f(xmlPullParser, "InbandEventStream")) {
                                    arrayList5 = arrayList2;
                                    arrayList5.add(m18412H(xmlPullParser, "InbandEventStream"));
                                    arrayList6 = arrayList;
                                    arrayList9 = arrayList3;
                                } else {
                                    arrayList5 = arrayList2;
                                    if (C2460q0.m12013f(xmlPullParser, "EssentialProperty")) {
                                        arrayList9 = arrayList3;
                                        arrayList9.add(m18412H(xmlPullParser, "EssentialProperty"));
                                        arrayList6 = arrayList;
                                    } else {
                                        arrayList9 = arrayList3;
                                        if (C2460q0.m12013f(xmlPullParser, "SupplementalProperty")) {
                                            arrayList6 = arrayList;
                                            arrayList6.add(m18412H(xmlPullParser, "SupplementalProperty"));
                                        } else {
                                            arrayList6 = arrayList;
                                            m18430u(xmlPullParser);
                                        }
                                    }
                                }
                                i5 = i6;
                                j7 = j6;
                                c4278e = abstractC4273j2;
                            }
                        }
                    }
                    i5 = i6;
                    j8 = mo15141z;
                    j7 = j6;
                    arrayList6 = arrayList;
                    arrayList5 = arrayList2;
                    arrayList9 = arrayList3;
                    c4278e = abstractC4273j2;
                }
                arrayList5 = arrayList8;
                arrayList6 = arrayList10;
            } else if (!z) {
                long mo15141z2 = c4262c.mo15141z(xmlPullParser, j7);
                str5 = c4262c.mo15097A(xmlPullParser, str6);
                arrayList4 = arrayList7;
                i5 = i6;
                z = true;
                c4278e = abstractC4273j2;
                j7 = mo15141z2;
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
                c4278e = abstractC4273j2;
            }
            if (C2460q0.m12011d(xmlPullParser, "Representation")) {
                break;
            }
            arrayList10 = arrayList6;
            arrayList8 = arrayList5;
            arrayList7 = arrayList4;
            abstractC4273j2 = c4278e;
            c4262c = this;
            i6 = i5;
            str6 = str5;
        }
        ArrayList arrayList11 = arrayList5;
        C2503v0 mo15118f = mo15118f(attributeValue, m18423l0, m18418R2, m18418R3, m18417P, i5, m18418R4, m18418R, str4, list, list2, m18423l02, arrayList9, arrayList6);
        if (c4278e == null) {
            c4278e = new AbstractC4273j.C4278e();
        }
        return new C4263a(mo15118f, str5, c4278e, str7, arrayList4, arrayList11, -1L);
    }

    /* renamed from: b0 */
    protected int mo15111b0(List<C4264d> list) {
        int mo15133n0;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            C4264d c4264d = list.get(i2);
            if ("urn:mpeg:dash:role:2011".equalsIgnoreCase(c4264d.f16065a)) {
                mo15133n0 = mo15100F(c4264d.f16066b);
            } else if ("urn:tva:metadata:cs:AudioPurposeCS:2007".equalsIgnoreCase(c4264d.f16065a)) {
                mo15133n0 = mo15133n0(c4264d.f16066b);
            }
            i |= mo15133n0;
        }
        return i;
    }

    /* renamed from: c */
    protected C4260a mo15112c(int i, int i2, List<AbstractC4269i> list, List<C4264d> list2, List<C4264d> list3, List<C4264d> list4) {
        return new C4260a(i, i2, list, list2, list3, list4);
    }

    /* renamed from: c0 */
    protected int mo15113c0(List<C4264d> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if ("http://dashif.org/guidelines/trickmode".equalsIgnoreCase(list.get(i2).f16065a)) {
                i |= 16384;
            }
        }
        return i;
    }

    /* renamed from: d */
    protected C2106a mo15114d(String str, String str2, long j, long j2, byte[] bArr) {
        return new C2106a(str, str2, j2, j, bArr);
    }

    /* renamed from: d0 */
    protected int mo15115d0(List<C4264d> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            C4264d c4264d = list.get(i2);
            if ("urn:mpeg:dash:role:2011".equalsIgnoreCase(c4264d.f16065a)) {
                i |= mo15100F(c4264d.f16066b);
            }
        }
        return i;
    }

    /* renamed from: e */
    protected C4265e mo15116e(String str, String str2, long j, long[] jArr, C2106a[] c2106aArr) {
        return new C4265e(str, str2, j, jArr, c2106aArr);
    }

    /* renamed from: e0 */
    protected AbstractC4273j.C4278e mo15117e0(XmlPullParser xmlPullParser, AbstractC4273j.C4278e c4278e) {
        long j;
        long j2;
        long m18420U = m18420U(xmlPullParser, "timescale", c4278e != null ? c4278e.f16100b : 1L);
        long j3 = 0;
        long m18420U2 = m18420U(xmlPullParser, "presentationTimeOffset", c4278e != null ? c4278e.f16101c : 0L);
        long j4 = c4278e != null ? c4278e.f16114d : 0L;
        if (c4278e != null) {
            j3 = c4278e.f16115e;
        }
        C4268h c4268h = null;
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
        if (c4278e != null) {
            c4268h = c4278e.f16099a;
        }
        do {
            xmlPullParser.next();
            if (C2460q0.m12013f(xmlPullParser, "Initialization")) {
                c4268h = mo15104Q(xmlPullParser);
            } else {
                m18430u(xmlPullParser);
            }
        } while (!C2460q0.m12011d(xmlPullParser, "SegmentBase"));
        return mo15132n(c4268h, m18420U, m18420U2, j2, j);
    }

    /* renamed from: f */
    protected C2503v0 mo15118f(String str, String str2, int i, int i2, float f, int i3, int i4, int i5, String str3, List<C4264d> list, List<C4264d> list2, String str4, List<C4264d> list3, List<C4264d> list4) {
        String m18429t = m18429t(str2, str4);
        if ("audio/eac3".equals(m18429t)) {
            m18429t = m18415K(list4);
        }
        int mo15127j0 = mo15127j0(list);
        C2503v0.C2505b mo9067V = new C2503v0.C2505b().mo9064S(str).mo9056K(str2).mo9076e0(m18429t).mo9054I(str4).mo9071Z(i5).mo9078g0(mo15127j0).mo9074c0(mo15115d0(list) | mo15111b0(list2) | mo15113c0(list3) | mo15113c0(list4)).mo9067V(str3);
        if (C2470x.m12081s(m18429t)) {
            mo9067V.mo9081j0(i).mo9062Q(i2).mo9061P(f);
        } else if (C2470x.m12078p(m18429t)) {
            mo9067V.mo9053H(i3).mo9077f0(i4);
        } else if (C2470x.m12080r(m18429t)) {
            int i6 = -1;
            if ("application/cea-608".equals(m18429t)) {
                i6 = m18409B(list2);
            } else if ("application/cea-708".equals(m18429t)) {
                i6 = m18410C(list2);
            }
            mo9067V.mo9051F(i6);
        }
        return mo9067V.mo9050E();
    }

    /* renamed from: f0 */
    protected AbstractC4273j.C4275b mo15119f0(XmlPullParser xmlPullParser, AbstractC4273j.C4275b c4275b, long j, long j2, long j3, long j4, long j5) {
        long j6 = 1;
        long m18420U = m18420U(xmlPullParser, "timescale", c4275b != null ? c4275b.f16100b : 1L);
        long m18420U2 = m18420U(xmlPullParser, "presentationTimeOffset", c4275b != null ? c4275b.f16101c : 0L);
        long m18420U3 = m18420U(xmlPullParser, "duration", c4275b != null ? c4275b.f16103e : -9223372036854775807L);
        if (c4275b != null) {
            j6 = c4275b.f16102d;
        }
        long m18420U4 = m18420U(xmlPullParser, "startNumber", j6);
        long m18428s = m18428s(j3, j4);
        List<AbstractC4273j.C4277d> list = null;
        List<C4268h> list2 = null;
        C4268h c4268h = null;
        do {
            xmlPullParser.next();
            if (C2460q0.m12013f(xmlPullParser, "Initialization")) {
                c4268h = mo15104Q(xmlPullParser);
            } else if (C2460q0.m12013f(xmlPullParser, "SegmentTimeline")) {
                list = mo15123h0(xmlPullParser, m18420U, j2);
            } else if (C2460q0.m12013f(xmlPullParser, "SegmentURL")) {
                if (list2 == null) {
                    list2 = new ArrayList<>();
                }
                list2.add(mo15125i0(xmlPullParser));
            } else {
                m18430u(xmlPullParser);
            }
        } while (!C2460q0.m12011d(xmlPullParser, "SegmentList"));
        if (c4275b != null) {
            if (c4268h == null) {
                c4268h = c4275b.f16099a;
            }
            if (list == null) {
                list = c4275b.f16104f;
            }
            if (list2 == null) {
                list2 = c4275b.f16108j;
            }
        }
        return mo15128k(c4268h, m18420U, m18420U2, m18420U4, m18420U3, list, m18428s, list2, j5, j);
    }

    /* renamed from: g */
    protected C4261b mo15120g(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, C4267g c4267g, C4282n c4282n, C4279k c4279k, Uri uri, List<C4266f> list) {
        return new C4261b(j, j2, j3, z, j4, j5, j6, j7, c4267g, c4282n, c4279k, uri, list);
    }

    /* renamed from: g0 */
    protected AbstractC4273j.C4276c mo15121g0(XmlPullParser xmlPullParser, AbstractC4273j.C4276c c4276c, List<C4264d> list, long j, long j2, long j3, long j4, long j5) {
        long j6 = 1;
        long m18420U = m18420U(xmlPullParser, "timescale", c4276c != null ? c4276c.f16100b : 1L);
        long m18420U2 = m18420U(xmlPullParser, "presentationTimeOffset", c4276c != null ? c4276c.f16101c : 0L);
        long m18420U3 = m18420U(xmlPullParser, "duration", c4276c != null ? c4276c.f16103e : -9223372036854775807L);
        if (c4276c != null) {
            j6 = c4276c.f16102d;
        }
        long m18420U4 = m18420U(xmlPullParser, "startNumber", j6);
        long m18419T = m18419T(list);
        long m18428s = m18428s(j3, j4);
        List<AbstractC4273j.C4277d> list2 = null;
        C4281m mo15135o0 = mo15135o0(xmlPullParser, "media", c4276c != null ? c4276c.f16110k : null);
        C4281m mo15135o02 = mo15135o0(xmlPullParser, "initialization", c4276c != null ? c4276c.f16109j : null);
        C4268h c4268h = null;
        while (true) {
            xmlPullParser.next();
            if (C2460q0.m12013f(xmlPullParser, "Initialization")) {
                c4268h = mo15104Q(xmlPullParser);
            } else if (C2460q0.m12013f(xmlPullParser, "SegmentTimeline")) {
                list2 = mo15123h0(xmlPullParser, m18420U, j2);
            } else {
                m18430u(xmlPullParser);
            }
            if (C2460q0.m12011d(xmlPullParser, "SegmentTemplate")) {
                break;
            }
        }
        if (c4276c != null) {
            if (c4268h == null) {
                c4268h = c4276c.f16099a;
            }
            if (list2 == null) {
                list2 = c4276c.f16104f;
            }
        }
        return mo15130l(c4268h, m18420U, m18420U2, m18420U4, m18419T, m18420U3, list2, m18428s, mo15135o02, mo15135o0, j5, j);
    }

    /* renamed from: h */
    protected C4266f mo15122h(String str, long j, List<C4260a> list, List<C4265e> list2, C4264d c4264d) {
        return new C4266f(str, j, list, list2, c4264d);
    }

    /* renamed from: h0 */
    protected List<AbstractC4273j.C4277d> mo15123h0(XmlPullParser xmlPullParser, long j, long j2) {
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        long j4 = -9223372036854775807L;
        boolean z = false;
        int i = 0;
        do {
            xmlPullParser.next();
            if (C2460q0.m12013f(xmlPullParser, "S")) {
                long m18420U = m18420U(xmlPullParser, C6448am.f23979aH, -9223372036854775807L);
                if (z) {
                    j3 = m18422b(arrayList, j3, j4, i, m18420U);
                }
                if (m18420U == -9223372036854775807L) {
                    m18420U = j3;
                }
                j4 = m18420U(xmlPullParser, "d", -9223372036854775807L);
                i = m18418R(xmlPullParser, "r", 0);
                j3 = m18420U;
                z = true;
            } else {
                m18430u(xmlPullParser);
            }
        } while (!C2460q0.m12011d(xmlPullParser, "SegmentTimeline"));
        if (z) {
            m18422b(arrayList, j3, j4, i, C2458p0.m11911I0(j2, j, 1000L));
        }
        return arrayList;
    }

    /* renamed from: i */
    protected C4268h mo15124i(String str, long j, long j2) {
        return new C4268h(str, j, j2);
    }

    /* renamed from: i0 */
    protected C4268h mo15125i0(XmlPullParser xmlPullParser) {
        return mo15109Z(xmlPullParser, "media", "mediaRange");
    }

    /* renamed from: j */
    protected AbstractC4269i mo15126j(C4263a c4263a, String str, String str2, ArrayList<C1818t.C1820b> arrayList, ArrayList<C4264d> arrayList2) {
        C2503v0.C2505b mo9043l = c4263a.f16058a.mo9043l();
        if (str != null) {
            mo9043l.mo9066U(str);
        }
        String str3 = c4263a.f16061d;
        if (str3 != null) {
            str2 = str3;
        }
        ArrayList<C1818t.C1820b> arrayList3 = c4263a.f16062e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            m18427r(arrayList3);
            mo9043l.mo9057L(new C1818t(str2, arrayList3));
        }
        ArrayList<C4264d> arrayList4 = c4263a.f16063f;
        arrayList4.addAll(arrayList2);
        return AbstractC4269i.m18482o(c4263a.f16064g, mo9043l.mo9050E(), c4263a.f16059b, c4263a.f16060c, arrayList4);
    }

    /* renamed from: j0 */
    protected int mo15127j0(List<C4264d> list) {
        for (int i = 0; i < list.size(); i++) {
            C4264d c4264d = list.get(i);
            if ("urn:mpeg:dash:role:2011".equalsIgnoreCase(c4264d.f16065a) && "main".equals(c4264d.f16066b)) {
                return 1;
            }
        }
        return 0;
    }

    /* renamed from: k */
    protected AbstractC4273j.C4275b mo15128k(C4268h c4268h, long j, long j2, long j3, long j4, List<AbstractC4273j.C4277d> list, long j5, List<C4268h> list2, long j6, long j7) {
        return new AbstractC4273j.C4275b(c4268h, j, j2, j3, j4, list, j5, list2, C1838i0.m8817c(j6), C1838i0.m8817c(j7));
    }

    /* renamed from: k0 */
    protected C4279k mo15129k0(XmlPullParser xmlPullParser) {
        long j = -9223372036854775807L;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        float f = -3.4028235E38f;
        float f2 = -3.4028235E38f;
        while (true) {
            xmlPullParser.next();
            if (C2460q0.m12013f(xmlPullParser, "Latency")) {
                j = m18420U(xmlPullParser, "target", -9223372036854775807L);
                j2 = m18420U(xmlPullParser, "min", -9223372036854775807L);
                j3 = m18420U(xmlPullParser, "max", -9223372036854775807L);
            } else if (C2460q0.m12013f(xmlPullParser, "PlaybackRate")) {
                f = m18416O(xmlPullParser, "min", -3.4028235E38f);
                f2 = m18416O(xmlPullParser, "max", -3.4028235E38f);
            }
            long j4 = j;
            long j5 = j2;
            long j6 = j3;
            float f3 = f;
            float f4 = f2;
            if (C2460q0.m12011d(xmlPullParser, "ServiceDescription")) {
                return new C4279k(j4, j5, j6, f3, f4);
            }
            j = j4;
            j2 = j5;
            j3 = j6;
            f = f3;
            f2 = f4;
        }
    }

    /* renamed from: l */
    protected AbstractC4273j.C4276c mo15130l(C4268h c4268h, long j, long j2, long j3, long j4, long j5, List<AbstractC4273j.C4277d> list, long j6, C4281m c4281m, C4281m c4281m2, long j7, long j8) {
        return new AbstractC4273j.C4276c(c4268h, j, j2, j3, j4, j5, list, j6, c4281m, c4281m2, C1838i0.m8817c(j7), C1838i0.m8817c(j8));
    }

    /* renamed from: m */
    protected AbstractC4273j.C4277d mo15131m(long j, long j2) {
        return new AbstractC4273j.C4277d(j, j2);
    }

    /* renamed from: n */
    protected AbstractC4273j.C4278e mo15132n(C4268h c4268h, long j, long j2, long j3, long j4) {
        return new AbstractC4273j.C4278e(c4268h, j, j2, j3, j4);
    }

    /* renamed from: n0 */
    protected int mo15133n0(String str) {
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
    protected C4282n mo15134o(String str, String str2) {
        return new C4282n(str, str2);
    }

    /* renamed from: o0 */
    protected C4281m mo15135o0(XmlPullParser xmlPullParser, String str, C4281m c4281m) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? C4281m.m18533b(attributeValue) : c4281m;
    }

    /* renamed from: p0 */
    protected C4282n mo15136p0(XmlPullParser xmlPullParser) {
        return mo15134o(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    @Override // com.google.android.exoplayer2.upstream.C4507h0.AbstractC4508a
    /* renamed from: v */
    public C4261b mo8204a(Uri uri, InputStream inputStream) {
        try {
            XmlPullParser newPullParser = this.f16057e.newPullParser();
            newPullParser.setInput(inputStream, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return mo15106V(newPullParser, uri.toString());
            }
            throw new C1834h1("inputStream does not contain a valid media presentation description");
        } catch (XmlPullParserException e) {
            throw new C1834h1(e);
        }
    }

    /* renamed from: w */
    protected C4260a mo15138w(XmlPullParser xmlPullParser, String str, AbstractC4273j abstractC4273j, long j, long j2, long j3, long j4, long j5) {
        String str2;
        long j6;
        String str3;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList<C1818t.C1820b> arrayList5;
        String str4;
        Object obj;
        ArrayList arrayList6;
        int i;
        ArrayList<C4264d> arrayList7;
        long mo15141z;
        C4262c c4262c = this;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int m18418R = m18418R(xmlPullParser2, "id", -1);
        int mo15099E = mo15099E(xmlPullParser);
        String attributeValue = xmlPullParser2.getAttributeValue(null, "mimeType");
        String attributeValue2 = xmlPullParser2.getAttributeValue(null, "codecs");
        int m18418R2 = m18418R(xmlPullParser2, "width", -1);
        int m18418R3 = m18418R(xmlPullParser2, "height", -1);
        float m18417P = m18417P(xmlPullParser2, -1.0f);
        int m18418R4 = m18418R(xmlPullParser2, "audioSamplingRate", -1);
        String str5 = "lang";
        String attributeValue3 = xmlPullParser2.getAttributeValue(null, str5);
        String attributeValue4 = xmlPullParser2.getAttributeValue(null, "label");
        ArrayList<C1818t.C1820b> arrayList8 = new ArrayList<>();
        ArrayList<C4264d> arrayList9 = new ArrayList<>();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        String str6 = str;
        AbstractC4273j.C4278e c4278e = abstractC4273j;
        int i2 = mo15099E;
        String str7 = attributeValue3;
        String str8 = attributeValue4;
        String str9 = null;
        int i3 = -1;
        boolean z = false;
        long j7 = j2;
        long j8 = j3;
        while (true) {
            xmlPullParser.next();
            if (C2460q0.m12013f(xmlPullParser2, "BaseURL")) {
                if (!z) {
                    j7 = c4262c.mo15141z(xmlPullParser2, j7);
                    str6 = c4262c.mo15097A(xmlPullParser2, str6);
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
            } else if (C2460q0.m12013f(xmlPullParser2, "ContentProtection")) {
                Pair<String, C1818t.C1820b> mo15098D = mo15098D(xmlPullParser);
                long j9 = j8;
                Object obj2 = mo15098D.first;
                if (obj2 != null) {
                    str9 = (String) obj2;
                }
                Object obj3 = mo15098D.second;
                if (obj3 != null) {
                    arrayList8.add((C1818t.C1820b) obj3);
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
                if (C2460q0.m12013f(xmlPullParser2, "ContentComponent")) {
                    str7 = m18426q(str7, xmlPullParser2.getAttributeValue(null, str5));
                    i2 = m18425p(i2, mo15099E(xmlPullParser));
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
                    if (C2460q0.m12013f(xmlPullParser2, "Role")) {
                        arrayList11.add(m18412H(xmlPullParser2, "Role"));
                    } else if (C2460q0.m12013f(xmlPullParser2, "AudioChannelConfiguration")) {
                        i3 = mo15140y(xmlPullParser);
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
                    } else if (C2460q0.m12013f(xmlPullParser2, "Accessibility")) {
                        arrayList10.add(m18412H(xmlPullParser2, "Accessibility"));
                    } else if (C2460q0.m12013f(xmlPullParser2, "EssentialProperty")) {
                        arrayList12.add(m18412H(xmlPullParser2, "EssentialProperty"));
                    } else if (C2460q0.m12013f(xmlPullParser2, "SupplementalProperty")) {
                        arrayList13.add(m18412H(xmlPullParser2, "SupplementalProperty"));
                    } else if (C2460q0.m12013f(xmlPullParser2, "Representation")) {
                        j6 = j7;
                        arrayList = arrayList13;
                        arrayList2 = arrayList12;
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList10;
                        arrayList5 = arrayList8;
                        str4 = str5;
                        obj = null;
                        C4263a mo15110a0 = mo15110a0(xmlPullParser, str6, attributeValue, attributeValue2, m18418R2, m18418R3, m18417P, i3, m18418R4, str10, arrayList3, arrayList4, arrayList2, arrayList, c4278e, j4, j, j6, j10, j5);
                        int m18425p = m18425p(i4, C2470x.m12074l(mo15110a0.f16058a.f10662l));
                        arrayList6 = arrayList14;
                        arrayList6.add(mo15110a0);
                        xmlPullParser2 = xmlPullParser;
                        str6 = str6;
                        arrayList7 = arrayList9;
                        str7 = str10;
                        i2 = m18425p;
                        j8 = j10;
                    } else {
                        str2 = str10;
                        j6 = j7;
                        str3 = str6;
                        arrayList = arrayList13;
                        arrayList2 = arrayList12;
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList10;
                        ArrayList<C4264d> arrayList15 = arrayList9;
                        arrayList5 = arrayList8;
                        str4 = str5;
                        obj = null;
                        arrayList6 = arrayList14;
                        if (C2460q0.m12013f(xmlPullParser, "SegmentBase")) {
                            c4278e = mo15117e0(xmlPullParser, (AbstractC4273j.C4278e) c4278e);
                            str6 = str3;
                            arrayList7 = arrayList15;
                            j8 = j10;
                            str7 = str2;
                            i2 = i4;
                            xmlPullParser2 = xmlPullParser;
                        } else {
                            if (C2460q0.m12013f(xmlPullParser, "SegmentList")) {
                                mo15141z = mo15141z(xmlPullParser, j10);
                                i = i4;
                                c4278e = mo15119f0(xmlPullParser, (AbstractC4273j.C4275b) c4278e, j4, j, j6, mo15141z, j5);
                                xmlPullParser2 = xmlPullParser;
                            } else {
                                j8 = j10;
                                i = i4;
                                if (C2460q0.m12013f(xmlPullParser, "SegmentTemplate")) {
                                    mo15141z = mo15141z(xmlPullParser, j8);
                                    xmlPullParser2 = xmlPullParser;
                                    c4278e = mo15121g0(xmlPullParser, (AbstractC4273j.C4276c) c4278e, arrayList, j4, j, j6, mo15141z, j5);
                                } else {
                                    xmlPullParser2 = xmlPullParser;
                                    if (C2460q0.m12013f(xmlPullParser2, "InbandEventStream")) {
                                        arrayList7 = arrayList15;
                                        arrayList7.add(m18412H(xmlPullParser2, "InbandEventStream"));
                                    } else {
                                        arrayList7 = arrayList15;
                                        if (C2460q0.m12013f(xmlPullParser2, "Label")) {
                                            str8 = mo15105S(xmlPullParser);
                                        } else if (C2460q0.m12012e(xmlPullParser)) {
                                            mo15139x(xmlPullParser);
                                        }
                                    }
                                    str6 = str3;
                                    str7 = str2;
                                    i2 = i;
                                }
                            }
                            j8 = mo15141z;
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
            if (C2460q0.m12011d(xmlPullParser2, "AdaptationSet")) {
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
            c4262c = this;
        }
        ArrayList arrayList16 = new ArrayList(arrayList6.size());
        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
            arrayList16.add(mo15126j((C4263a) arrayList6.get(i5), str8, str9, arrayList5, arrayList7));
        }
        return mo15112c(m18418R, i2, arrayList16, arrayList4, arrayList2, arrayList);
    }

    /* renamed from: x */
    protected void mo15139x(XmlPullParser xmlPullParser) {
        m18430u(xmlPullParser);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: y */
    protected int mo15140y(XmlPullParser xmlPullParser) {
        char c;
        String m18423l0 = m18423l0(xmlPullParser, "schemeIdUri", null);
        m18423l0.hashCode();
        int i = -1;
        switch (m18423l0.hashCode()) {
            case -1352850286:
                if (m18423l0.equals("urn:mpeg:dash:23003:3:audio_channel_configuration:2011")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1138141449:
                if (m18423l0.equals("tag:dolby.com,2014:dash:audio_channel_configuration:2011")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -986633423:
                if (m18423l0.equals("urn:mpeg:mpegB:cicp:ChannelConfiguration")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 2036691300:
                if (m18423l0.equals("urn:dolby:dash:audio_channel_configuration:2011")) {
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
                i = m18418R(xmlPullParser, "value", -1);
                break;
            case 1:
            case 3:
                i = m18413I(xmlPullParser);
                break;
            case 2:
                i = m18421W(xmlPullParser);
                break;
        }
        do {
            xmlPullParser.next();
        } while (!C2460q0.m12011d(xmlPullParser, "AudioChannelConfiguration"));
        return i;
    }

    /* renamed from: z */
    protected long mo15141z(XmlPullParser xmlPullParser, long j) {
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
