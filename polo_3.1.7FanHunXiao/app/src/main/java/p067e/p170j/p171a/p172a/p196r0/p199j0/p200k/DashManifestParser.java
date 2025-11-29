package p067e.p170j.p171a.p172a.p196r0.p199j0.p200k;

import android.net.Uri;
import android.support.transition.Transition;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Xml;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.SegmentBase;
import p067e.p170j.p171a.p172a.p217v0.ParsingLoadable;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;
import p067e.p170j.p171a.p172a.p219w0.UriUtil;
import p067e.p170j.p171a.p172a.p219w0.XmlPullParserUtil;
import p067e.p304t.p305a.p316h.p328f.p352k.p402w.p406e.p412d.PhotoMetadataUtils;

/* renamed from: e.j.a.a.r0.j0.k.c */
/* loaded from: classes.dex */
public class DashManifestParser extends DefaultHandler implements ParsingLoadable.AbstractC4630a<DashManifest> {

    /* renamed from: d */
    public static final Pattern f15207d = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* renamed from: e */
    public static final Pattern f15208e = Pattern.compile("CC([1-4])=.*");

    /* renamed from: f */
    public static final Pattern f15209f = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: b */
    public final String f15210b;

    /* renamed from: c */
    public final XmlPullParserFactory f15211c;

    /* compiled from: DashManifestParser.java */
    /* renamed from: e.j.a.a.r0.j0.k.c$a */
    /* loaded from: classes.dex */
    public static final class C4527a {

        /* renamed from: a */
        public final Format f15212a;

        /* renamed from: b */
        public final String f15213b;

        /* renamed from: c */
        public final SegmentBase f15214c;

        /* renamed from: d */
        public final String f15215d;

        /* renamed from: e */
        public final ArrayList<DrmInitData.SchemeData> f15216e;

        /* renamed from: f */
        public final ArrayList<Descriptor> f15217f;

        /* renamed from: g */
        public final long f15218g;

        public C4527a(Format format, String str, SegmentBase jVar, String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<Descriptor> arrayList2, long j) {
            this.f15212a = format;
            this.f15213b = str;
            this.f15214c = jVar;
            this.f15215d = str2;
            this.f15216e = arrayList;
            this.f15217f = arrayList2;
            this.f15218g = j;
        }
    }

    public DashManifestParser() {
        this(null);
    }

    /* renamed from: l */
    public static void m7360l(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        if (XmlPullParserUtil.m6210b(xmlPullParser)) {
            int i = 1;
            while (i != 0) {
                xmlPullParser.next();
                if (XmlPullParserUtil.m6210b(xmlPullParser)) {
                    i++;
                } else if (XmlPullParserUtil.m6212a(xmlPullParser)) {
                    i--;
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: m */
    public static int m7359m(XmlPullParser xmlPullParser) {
        char c;
        String j = C4643i0.m6219j(xmlPullParser.getAttributeValue(null, LitePalParser.ATTR_VALUE));
        if (j == null) {
            return -1;
        }
        switch (j.hashCode()) {
            case 1596796:
                if (j.equals("4000")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 2937391:
                if (j.equals("a000")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 3094035:
                if (j.equals("f801")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 3133436:
                if (j.equals("fa01")) {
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
            return 1;
        }
        if (c == 1) {
            return 2;
        }
        if (c != 2) {
            return c != 3 ? -1 : 8;
        }
        return 6;
    }

    /* renamed from: b */
    public int m7378b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b = m7375b(xmlPullParser, "schemeIdUri", (String) null);
        int i = -1;
        if ("urn:mpeg:dash:23003:3:audio_channel_configuration:2011".equals(b)) {
            i = m7387a(xmlPullParser, LitePalParser.ATTR_VALUE, -1);
        } else if ("tag:dolby.com,2014:dash:audio_channel_configuration:2011".equals(b)) {
            i = m7359m(xmlPullParser);
        }
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.m6208c(xmlPullParser, "AudioChannelConfiguration"));
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013f A[LOOP:1: B:37:0x009d->B:77:0x013f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012e A[EDGE_INSN: B:79:0x012e->B:72:0x012e ?: BREAK  , SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData.SchemeData> m7372c(org.xmlpull.v1.XmlPullParser r17) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.DashManifestParser.m7372c(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    /* renamed from: d */
    public int m7369d(XmlPullParser xmlPullParser) {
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

    /* renamed from: e */
    public EventStream m7367e(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b = m7375b(xmlPullParser, "schemeIdUri", "");
        String b2 = m7375b(xmlPullParser, LitePalParser.ATTR_VALUE, "");
        long d = m7368d(xmlPullParser, "timescale", 1L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m6207d(xmlPullParser, "Event")) {
                arrayList.add(m7382a(xmlPullParser, b, b2, d, byteArrayOutputStream));
            } else {
                m7360l(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m6208c(xmlPullParser, "EventStream"));
        long[] jArr = new long[arrayList.size()];
        EventMessage[] eventMessageArr = new EventMessage[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            EventMessage eventMessage = (EventMessage) arrayList.get(i);
            jArr[i] = eventMessage.f3425e;
            eventMessageArr[i] = eventMessage;
        }
        return m7398a(b, b2, d, jArr, eventMessageArr);
    }

    /* renamed from: f */
    public RangedUri m7366f(XmlPullParser xmlPullParser) {
        return m7383a(xmlPullParser, "sourceURL", "range");
    }

    /* renamed from: g */
    public ProgramInformation m7365g(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        String str = null;
        String b = m7375b(xmlPullParser, "moreInformationURL", (String) null);
        String b2 = m7375b(xmlPullParser, "lang", (String) null);
        String str2 = null;
        String str3 = null;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.m6207d(xmlPullParser, "Title")) {
                str = xmlPullParser.nextText();
            } else if (XmlPullParserUtil.m6207d(xmlPullParser, "Source")) {
                str2 = xmlPullParser.nextText();
            } else if (XmlPullParserUtil.m6207d(xmlPullParser, "Copyright")) {
                str3 = xmlPullParser.nextText();
            } else {
                m7360l(xmlPullParser);
            }
            if (XmlPullParserUtil.m6208c(xmlPullParser, "ProgramInformation")) {
                return new ProgramInformation(str, str2, str3, b, b2);
            }
            str3 = str3;
        }
    }

    /* renamed from: h */
    public int m7364h(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b = m7375b(xmlPullParser, "schemeIdUri", (String) null);
        String b2 = m7375b(xmlPullParser, LitePalParser.ATTR_VALUE, (String) null);
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.m6208c(xmlPullParser, "Role"));
        return (!"urn:mpeg:dash:role:2011".equals(b) || !"main".equals(b2)) ? 0 : 1;
    }

    /* renamed from: i */
    public List<SegmentBase.C4534d> m7363i(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long j = 0;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m6207d(xmlPullParser, "S")) {
                j = m7368d(xmlPullParser, "t", j);
                long d = m7368d(xmlPullParser, PhotoMetadataUtils.f19744a, -9223372036854775807L);
                int a = m7387a(xmlPullParser, "r", 0) + 1;
                for (int i = 0; i < a; i++) {
                    arrayList.add(m7410a(j, d));
                    j += d;
                }
            } else {
                m7360l(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m6208c(xmlPullParser, "SegmentTimeline"));
        return arrayList;
    }

    /* renamed from: j */
    public RangedUri m7362j(XmlPullParser xmlPullParser) {
        return m7383a(xmlPullParser, PictureConfig.EXTRA_MEDIA, "mediaRange");
    }

    /* renamed from: k */
    public UtcTimingElement m7361k(XmlPullParser xmlPullParser) {
        return m7400a(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, LitePalParser.ATTR_VALUE));
    }

    public DashManifestParser(String str) {
        this.f15210b = str;
        try {
            this.f15211c = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p067e.p170j.p171a.p172a.p217v0.ParsingLoadable.AbstractC4630a
    /* renamed from: a */
    public DashManifest mo6405a(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser newPullParser = this.f15211c.newPullParser();
            newPullParser.setInput(inputStream, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return m7388a(newPullParser, uri.toString());
            }
            throw new ParserException("inputStream does not contain a valid media presentation description");
        } catch (XmlPullParserException e) {
            throw new ParserException(e);
        }
    }

    /* renamed from: d */
    public static long m7368d(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Long.parseLong(attributeValue);
    }

    /* renamed from: b */
    public static String m7380b(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        Assertions.m6341b(str.equals(str2));
        return str;
    }

    /* renamed from: b */
    public static int m7379b(List<Descriptor> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            Descriptor dVar = list.get(i);
            if ("urn:scte:dash:cc:cea-708:2015".equals(dVar.f15219a) && (str = dVar.f15220b) != null) {
                Matcher matcher = f15209f.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                C4646o.m6182d("MpdParser", "Unable to parse CEA-708 service block number from: " + dVar.f15220b);
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0179 A[LOOP:0: B:22:0x006c->B:69:0x0179, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013d A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.DashManifest m7388a(org.xmlpull.v1.XmlPullParser r33, java.lang.String r34) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.DashManifestParser.m7388a(org.xmlpull.v1.XmlPullParser, java.lang.String):e.j.a.a.r0.j0.k.b");
    }

    /* renamed from: b */
    public static long m7376b(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : C4643i0.m6222g(attributeValue);
    }

    /* renamed from: b */
    public static String m7377b(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        xmlPullParser.next();
        return UriUtil.m6295a(str, xmlPullParser.getText());
    }

    /* renamed from: b */
    public static String m7375b(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    /* renamed from: c */
    public static String m7374c(String str, String str2) {
        if (MimeTypes.m6164j(str)) {
            return MimeTypes.m6173a(str2);
        }
        if (MimeTypes.m6162l(str)) {
            return MimeTypes.m6165i(str2);
        }
        if (m7403a(str)) {
            return str;
        }
        if ("application/mp4".equals(str)) {
            if (str2 != null) {
                if (str2.startsWith("stpp")) {
                    return "application/ttml+xml";
                }
                if (str2.startsWith("wvtt")) {
                    return "application/x-mp4-vtt";
                }
            }
        } else if ("application/x-rawcc".equals(str) && str2 != null) {
            if (str2.contains("cea708")) {
                return "application/cea-708";
            }
            if (str2.contains("eia608") || str2.contains("cea608")) {
                return "application/cea-608";
            }
        }
        return null;
    }

    /* renamed from: a */
    public DashManifest m7409a(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, ProgramInformation gVar, UtcTimingElement mVar, Uri uri, List<Period> list) {
        return new DashManifest(j, j2, j3, z, j4, j5, j6, j7, gVar, mVar, uri, list);
    }

    /* renamed from: a */
    public UtcTimingElement m7400a(String str, String str2) {
        return new UtcTimingElement(str, str2);
    }

    /* renamed from: a */
    public Pair<Period, Long> m7386a(XmlPullParser xmlPullParser, String str, long j) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, Transition.MATCH_ID_STR);
        long c = m7370c(xmlPullParser, "start", j);
        long c2 = m7370c(xmlPullParser, LocalMediaLoader.DURATION, -9223372036854775807L);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = false;
        SegmentBase jVar = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m6207d(xmlPullParser, "BaseURL")) {
                if (!z) {
                    str = m7377b(xmlPullParser, str);
                    z = true;
                }
            } else if (XmlPullParserUtil.m6207d(xmlPullParser, "AdaptationSet")) {
                arrayList.add(m7385a(xmlPullParser, str, jVar));
            } else if (XmlPullParserUtil.m6207d(xmlPullParser, "EventStream")) {
                arrayList2.add(m7367e(xmlPullParser));
            } else if (XmlPullParserUtil.m6207d(xmlPullParser, "SegmentBase")) {
                jVar = m7390a(xmlPullParser, (SegmentBase.C4535e) null);
            } else if (XmlPullParserUtil.m6207d(xmlPullParser, "SegmentList")) {
                jVar = m7392a(xmlPullParser, (SegmentBase.C4532b) null);
            } else if (XmlPullParserUtil.m6207d(xmlPullParser, "SegmentTemplate")) {
                jVar = m7391a(xmlPullParser, (SegmentBase.C4533c) null);
            } else {
                m7360l(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m6208c(xmlPullParser, "Period"));
        return Pair.create(m7401a(attributeValue, c, arrayList, arrayList2), Long.valueOf(c2));
    }

    /* renamed from: c */
    public static Descriptor m7371c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String b = m7375b(xmlPullParser, "schemeIdUri", "");
        String b2 = m7375b(xmlPullParser, LitePalParser.ATTR_VALUE, (String) null);
        String b3 = m7375b(xmlPullParser, Transition.MATCH_ID_STR, (String) null);
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.m6208c(xmlPullParser, str));
        return new Descriptor(b, b2, b3);
    }

    /* renamed from: c */
    public static String m7373c(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor dVar = list.get(i);
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(dVar.f15219a) && "ec+3".equals(dVar.f15220b)) {
                return "audio/eac3-joc";
            }
        }
        return "audio/eac3";
    }

    /* renamed from: c */
    public static long m7370c(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : C4643i0.m6221h(attributeValue);
    }

    /* renamed from: a */
    public Period m7401a(String str, long j, List<AdaptationSet> list, List<EventStream> list2) {
        return new Period(str, j, list, list2);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x023c A[LOOP:0: B:3:0x0069->B:61:0x023c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0203 A[EDGE_INSN: B:62:0x0203->B:55:0x0203 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.lang.Object] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.AdaptationSet m7385a(org.xmlpull.v1.XmlPullParser r41, java.lang.String r42, p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.SegmentBase r43) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.DashManifestParser.m7385a(org.xmlpull.v1.XmlPullParser, java.lang.String, e.j.a.a.r0.j0.k.j):e.j.a.a.r0.j0.k.a");
    }

    /* renamed from: a */
    public AdaptationSet m7411a(int i, int i2, List<Representation> list, List<Descriptor> list2, List<Descriptor> list3) {
        return new AdaptationSet(i, i2, list, list2, list3);
    }

    /* renamed from: a */
    public int m7408a(Format format) {
        String str = format.f3250h;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (MimeTypes.m6162l(str)) {
            return 2;
        }
        if (MimeTypes.m6164j(str)) {
            return 1;
        }
        return m7403a(str) ? 3 : -1;
    }

    /* renamed from: a */
    public void m7394a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        m7360l(xmlPullParser);
    }

    /* renamed from: a */
    public C4527a m7381a(XmlPullParser xmlPullParser, String str, String str2, String str3, String str4, int i, int i2, float f, int i3, int i4, String str5, int i5, List<Descriptor> list, SegmentBase jVar) throws XmlPullParserException, IOException {
        int i6;
        String attributeValue = xmlPullParser.getAttributeValue(null, Transition.MATCH_ID_STR);
        int a = m7387a(xmlPullParser, "bandwidth", -1);
        String b = m7375b(xmlPullParser, "mimeType", str3);
        String b2 = m7375b(xmlPullParser, "codecs", str4);
        int a2 = m7387a(xmlPullParser, "width", i);
        int a3 = m7387a(xmlPullParser, "height", i2);
        float a4 = m7393a(xmlPullParser, f);
        int a5 = m7387a(xmlPullParser, "audioSamplingRate", i4);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        boolean z = false;
        int i7 = i3;
        SegmentBase jVar2 = jVar;
        String str6 = null;
        String str7 = str;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.m6207d(xmlPullParser, "BaseURL")) {
                if (!z) {
                    str7 = m7377b(xmlPullParser, str7);
                    z = true;
                    i6 = i7;
                    str6 = str6;
                } else {
                    str7 = str7;
                    i6 = i7;
                }
            } else if (XmlPullParserUtil.m6207d(xmlPullParser, "AudioChannelConfiguration")) {
                i6 = m7378b(xmlPullParser);
                str7 = str7;
                str6 = str6;
            } else {
                if (XmlPullParserUtil.m6207d(xmlPullParser, "SegmentBase")) {
                    jVar2 = m7390a(xmlPullParser, (SegmentBase.C4535e) jVar2);
                } else if (XmlPullParserUtil.m6207d(xmlPullParser, "SegmentList")) {
                    jVar2 = m7392a(xmlPullParser, (SegmentBase.C4532b) jVar2);
                } else if (XmlPullParserUtil.m6207d(xmlPullParser, "SegmentTemplate")) {
                    jVar2 = m7391a(xmlPullParser, (SegmentBase.C4533c) jVar2);
                } else {
                    if (XmlPullParserUtil.m6207d(xmlPullParser, "ContentProtection")) {
                        Pair<String, DrmInitData.SchemeData> c = m7372c(xmlPullParser);
                        str7 = str7;
                        Object obj = c.first;
                        if (obj != null) {
                            str6 = (String) obj;
                        }
                        Object obj2 = c.second;
                        if (obj2 != null) {
                            arrayList.add(obj2);
                        }
                    } else {
                        str7 = str7;
                        if (XmlPullParserUtil.m6207d(xmlPullParser, "InbandEventStream")) {
                            arrayList2.add(m7371c(xmlPullParser, "InbandEventStream"));
                        } else if (XmlPullParserUtil.m6207d(xmlPullParser, "SupplementalProperty")) {
                            arrayList3.add(m7371c(xmlPullParser, "SupplementalProperty"));
                        } else {
                            m7360l(xmlPullParser);
                        }
                    }
                    i6 = i7;
                }
                i6 = i7;
                str6 = str6;
            }
            if (XmlPullParserUtil.m6208c(xmlPullParser, "Representation")) {
                break;
            }
            str7 = str7;
            jVar2 = jVar2;
            str6 = str6;
            i7 = i6;
            b2 = b2;
        }
        return new C4527a(m7397a(attributeValue, str2, b, a2, a3, a4, i6, a5, a, str5, i5, list, b2, arrayList3), str7, jVar2 != null ? jVar2 : new SegmentBase.C4535e(), str6, arrayList, arrayList2, -1L);
    }

    /* renamed from: a */
    public Format m7397a(String str, String str2, String str3, int i, int i2, float f, int i3, int i4, int i5, String str4, int i6, List<Descriptor> list, String str5, List<Descriptor> list2) {
        int i7;
        String c = m7374c(str3, str5);
        if (c != null) {
            if ("audio/eac3".equals(c)) {
                c = m7373c(list2);
            }
            if (MimeTypes.m6162l(c)) {
                return Format.m19255a(str, str2, str3, c, str5, i5, i, i2, f, (List<byte[]>) null, i6);
            }
            if (MimeTypes.m6164j(c)) {
                return Format.m19254a(str, str2, str3, c, str5, i5, i3, i4, (List<byte[]>) null, i6, str4);
            }
            if (m7403a(c)) {
                if ("application/cea-608".equals(c)) {
                    i7 = m7395a(list);
                } else if ("application/cea-708".equals(c)) {
                    i7 = m7379b(list);
                } else {
                    i7 = -1;
                    return Format.m19252a(str, str2, str3, c, str5, i5, i6, str4, i7);
                }
                return Format.m19252a(str, str2, str3, c, str5, i5, i6, str4, i7);
            }
        } else {
            c = c;
        }
        return Format.m19253a(str, str2, str3, c, str5, i5, i6, str4);
    }

    /* renamed from: a */
    public Representation m7407a(C4527a aVar, String str, String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<Descriptor> arrayList2) {
        Format format = aVar.f15212a;
        String str3 = aVar.f15215d;
        if (str3 != null) {
            str2 = str3;
        }
        ArrayList<DrmInitData.SchemeData> arrayList3 = aVar.f15216e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            m7396a(arrayList3);
            format = format.m19270a(new DrmInitData(str2, arrayList3));
        }
        ArrayList<Descriptor> arrayList4 = aVar.f15217f;
        arrayList4.addAll(arrayList2);
        return Representation.m7353a(str, aVar.f15218g, format, aVar.f15213b, aVar.f15214c, arrayList4);
    }

    /* renamed from: a */
    public SegmentBase.C4535e m7390a(XmlPullParser xmlPullParser, SegmentBase.C4535e eVar) throws XmlPullParserException, IOException {
        long d = m7368d(xmlPullParser, "timescale", eVar != null ? eVar.f15250b : 1L);
        long j = 0;
        long d2 = m7368d(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.f15251c : 0L);
        long j2 = eVar != null ? eVar.f15260d : 0L;
        if (eVar != null) {
            j = eVar.f15261e;
        }
        RangedUri hVar = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] split = attributeValue.split("-");
            long parseLong = Long.parseLong(split[0]);
            j = (Long.parseLong(split[1]) - parseLong) + 1;
            j2 = parseLong;
        }
        if (eVar != null) {
            hVar = eVar.f15249a;
        }
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m6207d(xmlPullParser, "Initialization")) {
                hVar = m7366f(xmlPullParser);
            } else {
                m7360l(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m6208c(xmlPullParser, "SegmentBase"));
        return m7406a(hVar, d, d2, j2, j);
    }

    /* renamed from: a */
    public SegmentBase.C4535e m7406a(RangedUri hVar, long j, long j2, long j3, long j4) {
        return new SegmentBase.C4535e(hVar, j, j2, j3, j4);
    }

    /* renamed from: a */
    public SegmentBase.C4532b m7392a(XmlPullParser xmlPullParser, SegmentBase.C4532b bVar) throws XmlPullParserException, IOException {
        long j = 1;
        long d = m7368d(xmlPullParser, "timescale", bVar != null ? bVar.f15250b : 1L);
        long d2 = m7368d(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.f15251c : 0L);
        long d3 = m7368d(xmlPullParser, LocalMediaLoader.DURATION, bVar != null ? bVar.f15253e : -9223372036854775807L);
        if (bVar != null) {
            j = bVar.f15252d;
        }
        long d4 = m7368d(xmlPullParser, "startNumber", j);
        List<RangedUri> list = null;
        RangedUri hVar = null;
        List<SegmentBase.C4534d> list2 = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m6207d(xmlPullParser, "Initialization")) {
                hVar = m7366f(xmlPullParser);
            } else if (XmlPullParserUtil.m6207d(xmlPullParser, "SegmentTimeline")) {
                list2 = m7363i(xmlPullParser);
            } else if (XmlPullParserUtil.m6207d(xmlPullParser, "SegmentURL")) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(m7362j(xmlPullParser));
            } else {
                m7360l(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m6208c(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (hVar == null) {
                hVar = bVar.f15249a;
            }
            if (list2 == null) {
                list2 = bVar.f15254f;
            }
            if (list == null) {
                list = bVar.f15255g;
            }
        }
        return m7404a(hVar, d, d2, d4, d3, list2, list);
    }

    /* renamed from: a */
    public SegmentBase.C4532b m7404a(RangedUri hVar, long j, long j2, long j3, long j4, List<SegmentBase.C4534d> list, List<RangedUri> list2) {
        return new SegmentBase.C4532b(hVar, j, j2, j3, j4, list, list2);
    }

    /* renamed from: a */
    public SegmentBase.C4533c m7391a(XmlPullParser xmlPullParser, SegmentBase.C4533c cVar) throws XmlPullParserException, IOException {
        long j = 1;
        long d = m7368d(xmlPullParser, "timescale", cVar != null ? cVar.f15250b : 1L);
        long d2 = m7368d(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.f15251c : 0L);
        long d3 = m7368d(xmlPullParser, LocalMediaLoader.DURATION, cVar != null ? cVar.f15253e : -9223372036854775807L);
        if (cVar != null) {
            j = cVar.f15252d;
        }
        long d4 = m7368d(xmlPullParser, "startNumber", j);
        RangedUri hVar = null;
        UrlTemplate a = m7384a(xmlPullParser, PictureConfig.EXTRA_MEDIA, cVar != null ? cVar.f15257h : null);
        UrlTemplate a2 = m7384a(xmlPullParser, "initialization", cVar != null ? cVar.f15256g : null);
        List<SegmentBase.C4534d> list = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m6207d(xmlPullParser, "Initialization")) {
                hVar = m7366f(xmlPullParser);
            } else if (XmlPullParserUtil.m6207d(xmlPullParser, "SegmentTimeline")) {
                list = m7363i(xmlPullParser);
            } else {
                m7360l(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m6208c(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (hVar == null) {
                hVar = cVar.f15249a;
            }
            if (list == null) {
                list = cVar.f15254f;
            }
        }
        return m7405a(hVar, d, d2, d4, d3, list, a2, a);
    }

    /* renamed from: a */
    public SegmentBase.C4533c m7405a(RangedUri hVar, long j, long j2, long j3, long j4, List<SegmentBase.C4534d> list, UrlTemplate lVar, UrlTemplate lVar2) {
        return new SegmentBase.C4533c(hVar, j, j2, j3, j4, list, lVar, lVar2);
    }

    /* renamed from: a */
    public EventStream m7398a(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        return new EventStream(str, str2, j, jArr, eventMessageArr);
    }

    /* renamed from: a */
    public EventMessage m7382a(XmlPullParser xmlPullParser, String str, String str2, long j, ByteArrayOutputStream byteArrayOutputStream) throws IOException, XmlPullParserException {
        long d = m7368d(xmlPullParser, Transition.MATCH_ID_STR, 0L);
        long d2 = m7368d(xmlPullParser, LocalMediaLoader.DURATION, -9223372036854775807L);
        long d3 = m7368d(xmlPullParser, "presentationTime", 0L);
        long c = C4643i0.m6232c(d2, 1000L, j);
        long c2 = C4643i0.m6232c(d3, 1000000L, j);
        String b = m7375b(xmlPullParser, "messageData", (String) null);
        byte[] a = m7389a(xmlPullParser, byteArrayOutputStream);
        if (b != null) {
            a = C4643i0.m6231c(b);
        }
        return m7399a(str, str2, d, c, a, c2);
    }

    /* renamed from: a */
    public byte[] m7389a(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer newSerializer = Xml.newSerializer();
        newSerializer.setOutput(byteArrayOutputStream, "UTF-8");
        xmlPullParser.nextToken();
        while (!XmlPullParserUtil.m6208c(xmlPullParser, "Event")) {
            switch (xmlPullParser.getEventType()) {
                case 0:
                    newSerializer.startDocument(null, false);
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
            xmlPullParser.nextToken();
        }
        newSerializer.flush();
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public EventMessage m7399a(String str, String str2, long j, long j2, byte[] bArr, long j3) {
        return new EventMessage(str, str2, j2, j, bArr, j3);
    }

    /* renamed from: a */
    public SegmentBase.C4534d m7410a(long j, long j2) {
        return new SegmentBase.C4534d(j, j2);
    }

    /* renamed from: a */
    public UrlTemplate m7384a(XmlPullParser xmlPullParser, String str, UrlTemplate lVar) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? UrlTemplate.m7330a(attributeValue) : lVar;
    }

    /* renamed from: a */
    public RangedUri m7383a(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        long j2 = -1;
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j = Long.parseLong(split[0]);
            if (split.length == 2) {
                j2 = (Long.parseLong(split[1]) - j) + 1;
                return m7402a(attributeValue, j, j2);
            }
        } else {
            j = 0;
        }
        return m7402a(attributeValue, j, j2);
    }

    /* renamed from: a */
    public RangedUri m7402a(String str, long j, long j2) {
        return new RangedUri(str, j, j2);
    }

    /* renamed from: a */
    public static void m7396a(ArrayList<DrmInitData.SchemeData> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = arrayList.get(size);
            if (!schemeData.m19178n()) {
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    } else if (arrayList.get(i).m19182a(schemeData)) {
                        arrayList.remove(size);
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m7403a(String str) {
        return MimeTypes.m6163k(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/cea-708".equals(str) || "application/cea-608".equals(str);
    }

    /* renamed from: a */
    public static int m7412a(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        Assertions.m6341b(i == i2);
        return i;
    }

    /* renamed from: a */
    public static int m7395a(List<Descriptor> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            Descriptor dVar = list.get(i);
            if ("urn:scte:dash:cc:cea-608:2015".equals(dVar.f15219a) && (str = dVar.f15220b) != null) {
                Matcher matcher = f15208e.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                C4646o.m6182d("MpdParser", "Unable to parse CEA-608 channel number from: " + dVar.f15220b);
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static float m7393a(XmlPullParser xmlPullParser, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f;
        }
        Matcher matcher = f15207d.matcher(attributeValue);
        if (!matcher.matches()) {
            return f;
        }
        int parseInt = Integer.parseInt(matcher.group(1));
        String group = matcher.group(2);
        return !TextUtils.isEmpty(group) ? parseInt / Integer.parseInt(group) : parseInt;
    }

    /* renamed from: a */
    public static int m7387a(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i : Integer.parseInt(attributeValue);
    }
}
