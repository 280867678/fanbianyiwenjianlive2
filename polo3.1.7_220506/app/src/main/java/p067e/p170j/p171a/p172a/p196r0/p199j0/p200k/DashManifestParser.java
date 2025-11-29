package p067e.p170j.p171a.p172a.p196r0.p199j0.p200k;

import android.net.Uri;
import android.support.p001v4.app.NotificationCompatJellybean;
import android.support.transition.Transition;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.lzy.okgo.model.HttpHeaders;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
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
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.p179m0.p184v.PsshAtomUtil;
import p067e.p170j.p171a.p172a.p217v0.ParsingLoadable;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;
import p067e.p170j.p171a.p172a.p219w0.UriUtil;
import p067e.p170j.p171a.p172a.p219w0.XmlPullParserUtil;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.PhotoMetadataUtils;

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
    */
    public Pair<String, DrmInitData.SchemeData> m7372c(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        boolean z;
        String str;
        byte[] bArr;
        byte[] bArr2;
        UUID uuid;
        UUID uuid2;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue != null) {
            String j = C4643i0.m6219j(attributeValue);
            char c = 65535;
            int hashCode = j.hashCode();
            if (hashCode != 489446379) {
                if (hashCode != 755418770) {
                    if (hashCode == 1812765994 && j.equals("urn:mpeg:dash:mp4protection:2011")) {
                        c = 0;
                    }
                } else if (j.equals("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed")) {
                    c = 2;
                }
            } else if (j.equals("urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95")) {
                c = 1;
            }
            if (c != 0) {
                if (c == 1) {
                    uuid = C.f13364e;
                } else if (c == 2) {
                    uuid = C.f13363d;
                }
                bArr2 = null;
                bArr = bArr2;
                str = bArr;
                z = false;
                while (true) {
                    xmlPullParser.next();
                    if (XmlPullParserUtil.m6207d(xmlPullParser, "ms:laurl")) {
                        str = xmlPullParser.getAttributeValue(null, "licenseUrl");
                    } else if (XmlPullParserUtil.m6207d(xmlPullParser, "widevine:license")) {
                        String attributeValue2 = xmlPullParser.getAttributeValue(null, "robustness_level");
                        z = attributeValue2 != null && attributeValue2.startsWith("HW");
                    } else if (bArr2 == null && XmlPullParserUtil.m6206e(xmlPullParser, "pssh") && xmlPullParser.next() == 4) {
                        byte[] decode = Base64.decode(xmlPullParser.getText(), 0);
                        UUID b = PsshAtomUtil.m8062b(decode);
                        if (b == null) {
                            C4646o.m6182d("MpdParser", "Skipping malformed cenc:pssh data");
                            bArr2 = null;
                        } else {
                            bArr2 = decode;
                        }
                        uuid2 = b;
                        if (!XmlPullParserUtil.m6208c(xmlPullParser, "ContentProtection")) {
                            break;
                        }
                        uuid = uuid2;
                        str = str;
                        bArr2 = bArr2;
                        z = z;
                    } else if (bArr2 != null || !C.f13364e.equals(uuid) || !XmlPullParserUtil.m6207d(xmlPullParser, "mspr:pro") || xmlPullParser.next() != 4) {
                        m7360l(xmlPullParser);
                    } else {
                        bArr2 = PsshAtomUtil.m8065a(C.f13364e, Base64.decode(xmlPullParser.getText(), 0));
                    }
                    uuid2 = uuid;
                    if (!XmlPullParserUtil.m6208c(xmlPullParser, "ContentProtection")) {
                    }
                }
                return Pair.create(bArr, uuid2 != null ? new DrmInitData.SchemeData(uuid2, str, "video/mp4", bArr2, z) : null);
            }
            String attributeValue3 = xmlPullParser.getAttributeValue(null, LitePalParser.ATTR_VALUE);
            String b2 = XmlPullParserUtil.m6209b(xmlPullParser, "default_KID");
            if (TextUtils.isEmpty(b2) || "00000000-0000-0000-0000-000000000000".equals(b2)) {
                bArr2 = null;
                str = null;
                bArr = attributeValue3;
                z = false;
                uuid = null;
            } else {
                String[] split = b2.split("\\s+");
                UUID[] uuidArr = new UUID[split.length];
                for (int i = 0; i < split.length; i++) {
                    uuidArr[i] = UUID.fromString(split[i]);
                }
                bArr2 = PsshAtomUtil.m8064a(C.f13361b, uuidArr, null);
                str = null;
                z = false;
                bArr = attributeValue3;
                uuid = C.f13361b;
            }
            while (true) {
                xmlPullParser.next();
                if (XmlPullParserUtil.m6207d(xmlPullParser, "ms:laurl")) {
                }
                uuid2 = uuid;
                if (!XmlPullParserUtil.m6208c(xmlPullParser, "ContentProtection")) {
                }
                uuid = uuid2;
                str = str;
                bArr2 = bArr2;
                z = z;
            }
            return Pair.create(bArr, uuid2 != null ? new DrmInitData.SchemeData(uuid2, str, "video/mp4", bArr2, z) : null);
        }
        uuid = null;
        bArr2 = null;
        bArr = bArr2;
        str = bArr;
        z = false;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.m6207d(xmlPullParser, "ms:laurl")) {
            }
            uuid2 = uuid;
            if (!XmlPullParserUtil.m6208c(xmlPullParser, "ContentProtection")) {
            }
            uuid = uuid2;
            str = str;
            bArr2 = bArr2;
            z = z;
        }
        return Pair.create(bArr, uuid2 != null ? new DrmInitData.SchemeData(uuid2, str, "video/mp4", bArr2, z) : null);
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
    */
    public DashManifest m7388a(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        long j;
        long b = m7376b(xmlPullParser, "availabilityStartTime", -9223372036854775807L);
        long c = m7370c(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long c2 = m7370c(xmlPullParser, "minBufferTime", -9223372036854775807L);
        String attributeValue = xmlPullParser.getAttributeValue(null, "type");
        boolean z = false;
        boolean z2 = attributeValue != null && "dynamic".equals(attributeValue);
        long c3 = z2 ? m7370c(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long c4 = z2 ? m7370c(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long c5 = z2 ? m7370c(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        long b2 = m7376b(xmlPullParser, "publishTime", -9223372036854775807L);
        ArrayList arrayList = new ArrayList();
        long j2 = z2 ? -9223372036854775807L : 0L;
        ProgramInformation gVar = null;
        UtcTimingElement mVar = null;
        Uri uri = null;
        boolean z3 = false;
        String str2 = str;
        while (true) {
            xmlPullParser.next();
            if (!XmlPullParserUtil.m6207d(xmlPullParser, "BaseURL")) {
                if (XmlPullParserUtil.m6207d(xmlPullParser, "ProgramInformation")) {
                    gVar = m7365g(xmlPullParser);
                } else if (XmlPullParserUtil.m6207d(xmlPullParser, "UTCTiming")) {
                    mVar = m7361k(xmlPullParser);
                } else if (XmlPullParserUtil.m6207d(xmlPullParser, HttpHeaders.HEAD_KEY_LOCATION)) {
                    uri = Uri.parse(xmlPullParser.nextText());
                } else {
                    if (!XmlPullParserUtil.m6207d(xmlPullParser, "Period") || z3) {
                        j2 = j2;
                        z = z;
                        j = c3;
                        m7360l(xmlPullParser);
                    } else {
                        z = z;
                        Pair<Period, Long> a = m7386a(xmlPullParser, str2, j2);
                        j2 = j2;
                        Period fVar = (Period) a.first;
                        j = c3;
                        if (fVar.f15228b != -9223372036854775807L) {
                            long longValue = ((Long) a.second).longValue();
                            j2 = longValue == -9223372036854775807L ? -9223372036854775807L : fVar.f15228b + longValue;
                            arrayList.add(fVar);
                        } else if (z2) {
                            z3 = true;
                        } else {
                            throw new ParserException("Unable to determine start of period " + arrayList.size());
                        }
                    }
                    if (!XmlPullParserUtil.m6208c(xmlPullParser, "MPD")) {
                    }
                }
                j = c3;
                if (!XmlPullParserUtil.m6208c(xmlPullParser, "MPD")) {
                }
            } else if (!z) {
                str2 = m7377b(xmlPullParser, str2);
                j = c3;
                z = true;
                if (!XmlPullParserUtil.m6208c(xmlPullParser, "MPD")) {
                    if (c == -9223372036854775807L) {
                        if (j2 == -9223372036854775807L) {
                            if (!z2) {
                                throw new ParserException("Unable to determine duration of static manifest.");
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return m7409a(b, j2, c2, z2, j, c4, c5, b2, gVar, mVar, uri, arrayList);
                        }
                        throw new ParserException("No periods found.");
                    }
                    j2 = c;
                    if (arrayList.isEmpty()) {
                    }
                } else {
                    c3 = j;
                }
            } else {
                j2 = j2;
                z = z;
                j = c3;
                if (!XmlPullParserUtil.m6208c(xmlPullParser, "MPD")) {
                }
            }
        }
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
    */
    public AdaptationSet m7385a(XmlPullParser xmlPullParser, String str, SegmentBase jVar) throws XmlPullParserException, IOException {
        ArrayList<DrmInitData.SchemeData> arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i;
        ArrayList<Descriptor> arrayList4;
        ArrayList arrayList5;
        XmlPullParser xmlPullParser2;
        XmlPullParser xmlPullParser3 = xmlPullParser;
        int a = m7387a(xmlPullParser3, Transition.MATCH_ID_STR, -1);
        int d = m7369d(xmlPullParser);
        String str2 = null;
        String attributeValue = xmlPullParser3.getAttributeValue(null, "mimeType");
        String attributeValue2 = xmlPullParser3.getAttributeValue(null, "codecs");
        int a2 = m7387a(xmlPullParser3, "width", -1);
        int a3 = m7387a(xmlPullParser3, "height", -1);
        float a4 = m7393a(xmlPullParser3, -1.0f);
        int a5 = m7387a(xmlPullParser3, "audioSamplingRate", -1);
        String str3 = "lang";
        String attributeValue3 = xmlPullParser3.getAttributeValue(null, str3);
        String attributeValue4 = xmlPullParser3.getAttributeValue(null, NotificationCompatJellybean.KEY_LABEL);
        ArrayList<DrmInitData.SchemeData> arrayList6 = new ArrayList<>();
        ArrayList<Descriptor> arrayList7 = new ArrayList<>();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        String str4 = str;
        SegmentBase jVar2 = jVar;
        int i2 = d;
        String str5 = attributeValue3;
        String str6 = null;
        boolean z = false;
        int i3 = 0;
        int i4 = -1;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.m6207d(xmlPullParser3, "BaseURL")) {
                if (!z) {
                    str4 = m7377b(xmlPullParser3, str4);
                    arrayList5 = arrayList10;
                    arrayList3 = arrayList9;
                    arrayList2 = arrayList8;
                    arrayList4 = arrayList7;
                    arrayList = arrayList6;
                    str3 = str3;
                    str2 = str2;
                    xmlPullParser2 = xmlPullParser3;
                    z = true;
                    i = i2;
                    if (!XmlPullParserUtil.m6208c(xmlPullParser2, "AdaptationSet")) {
                        break;
                    }
                    xmlPullParser3 = xmlPullParser2;
                    arrayList7 = arrayList4;
                    i2 = i;
                    arrayList9 = arrayList3;
                    arrayList8 = arrayList2;
                    arrayList6 = arrayList;
                    arrayList10 = arrayList5;
                }
                i = i2;
                str5 = str5;
                str4 = str4;
                arrayList5 = arrayList10;
                arrayList3 = arrayList9;
                arrayList2 = arrayList8;
                arrayList4 = arrayList7;
                arrayList = arrayList6;
                str3 = str3;
                str2 = str2;
                xmlPullParser2 = xmlPullParser3;
                if (!XmlPullParserUtil.m6208c(xmlPullParser2, "AdaptationSet")) {
                }
            } else {
                if (XmlPullParserUtil.m6207d(xmlPullParser3, "ContentProtection")) {
                    Pair<String, DrmInitData.SchemeData> c = m7372c(xmlPullParser);
                    Object obj = c.first;
                    if (obj != null) {
                        str6 = (String) obj;
                    }
                    ?? r0 = c.second;
                    if (r0 != 0) {
                        arrayList6.add(r0);
                    }
                } else {
                    if (XmlPullParserUtil.m6207d(xmlPullParser3, "ContentComponent")) {
                        str5 = m7380b(str5, xmlPullParser3.getAttributeValue(str2, str3));
                        i = m7412a(i2, m7369d(xmlPullParser));
                        str4 = str4;
                        arrayList5 = arrayList10;
                        arrayList3 = arrayList9;
                        arrayList2 = arrayList8;
                        arrayList4 = arrayList7;
                        arrayList = arrayList6;
                        str3 = str3;
                        str2 = str2;
                        xmlPullParser2 = xmlPullParser3;
                    } else if (XmlPullParserUtil.m6207d(xmlPullParser3, "Role")) {
                        i3 |= m7364h(xmlPullParser);
                    } else if (XmlPullParserUtil.m6207d(xmlPullParser3, "AudioChannelConfiguration")) {
                        i4 = m7378b(xmlPullParser);
                    } else {
                        if (XmlPullParserUtil.m6207d(xmlPullParser3, "Accessibility")) {
                            arrayList8.add(m7371c(xmlPullParser3, "Accessibility"));
                        } else if (XmlPullParserUtil.m6207d(xmlPullParser3, "SupplementalProperty")) {
                            arrayList9.add(m7371c(xmlPullParser3, "SupplementalProperty"));
                        } else if (XmlPullParserUtil.m6207d(xmlPullParser3, "Representation")) {
                            str4 = str4;
                            arrayList3 = arrayList9;
                            arrayList2 = arrayList8;
                            arrayList = arrayList6;
                            str3 = str3;
                            str2 = str2;
                            C4527a a6 = m7381a(xmlPullParser, str4, attributeValue4, attributeValue, attributeValue2, a2, a3, a4, i4, a5, str5, i3, arrayList2, jVar2);
                            int a7 = m7412a(i2, m7408a(a6.f15212a));
                            arrayList5 = arrayList10;
                            arrayList5.add(a6);
                            i = a7;
                            str5 = str5;
                            arrayList4 = arrayList7;
                            xmlPullParser2 = xmlPullParser;
                        } else {
                            i = i2;
                            str5 = str5;
                            str4 = str4;
                            arrayList5 = arrayList10;
                            arrayList3 = arrayList9;
                            arrayList2 = arrayList8;
                            arrayList = arrayList6;
                            str3 = str3;
                            str2 = str2;
                            xmlPullParser2 = xmlPullParser;
                            if (XmlPullParserUtil.m6207d(xmlPullParser2, "SegmentBase")) {
                                jVar2 = m7390a(xmlPullParser2, (SegmentBase.C4535e) jVar2);
                            } else if (XmlPullParserUtil.m6207d(xmlPullParser2, "SegmentList")) {
                                jVar2 = m7392a(xmlPullParser2, (SegmentBase.C4532b) jVar2);
                            } else if (XmlPullParserUtil.m6207d(xmlPullParser2, "SegmentTemplate")) {
                                jVar2 = m7391a(xmlPullParser2, (SegmentBase.C4533c) jVar2);
                            } else if (XmlPullParserUtil.m6207d(xmlPullParser2, "InbandEventStream")) {
                                arrayList4 = arrayList7;
                                arrayList4.add(m7371c(xmlPullParser2, "InbandEventStream"));
                            } else {
                                arrayList4 = arrayList7;
                                if (XmlPullParserUtil.m6210b(xmlPullParser)) {
                                    m7394a(xmlPullParser);
                                }
                            }
                            i = i;
                            str5 = str5;
                            arrayList4 = arrayList7;
                        }
                        i = i2;
                        str5 = str5;
                        str4 = str4;
                        arrayList5 = arrayList10;
                        arrayList3 = arrayList9;
                        arrayList2 = arrayList8;
                        arrayList4 = arrayList7;
                        arrayList = arrayList6;
                        str3 = str3;
                        str2 = str2;
                        xmlPullParser2 = xmlPullParser3;
                    }
                    if (!XmlPullParserUtil.m6208c(xmlPullParser2, "AdaptationSet")) {
                    }
                }
                str4 = str4;
                arrayList5 = arrayList10;
                arrayList3 = arrayList9;
                arrayList2 = arrayList8;
                arrayList4 = arrayList7;
                arrayList = arrayList6;
                str3 = str3;
                str2 = str2;
                xmlPullParser2 = xmlPullParser3;
                i = i2;
                if (!XmlPullParserUtil.m6208c(xmlPullParser2, "AdaptationSet")) {
                }
            }
        }
        ArrayList arrayList11 = new ArrayList(arrayList5.size());
        for (int i5 = 0; i5 < arrayList5.size(); i5++) {
            arrayList11.add(m7407a((C4527a) arrayList5.get(i5), this.f15210b, str6, arrayList, arrayList4));
        }
        return m7411a(a, i, arrayList11, arrayList2, arrayList3);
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
