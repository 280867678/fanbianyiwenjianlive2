package e.j.a.a.r0.j0.k;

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
import e.j.a.a.r0.j0.k.j;
import e.j.a.a.v0.x;
import e.j.a.a.w0.e;
import e.j.a.a.w0.h0;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.j0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.r;
import e.t.a.h.f.k.w.e.d.d;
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

/* compiled from: DashManifestParser.java */
/* loaded from: classes.dex */
public class c extends DefaultHandler implements x.a<b> {

    /* renamed from: d  reason: collision with root package name */
    public static final Pattern f10066d = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* renamed from: e  reason: collision with root package name */
    public static final Pattern f10067e = Pattern.compile("CC([1-4])=.*");

    /* renamed from: f  reason: collision with root package name */
    public static final Pattern f10068f = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: b  reason: collision with root package name */
    public final String f10069b;

    /* renamed from: c  reason: collision with root package name */
    public final XmlPullParserFactory f10070c;

    /* compiled from: DashManifestParser.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Format f10071a;

        /* renamed from: b  reason: collision with root package name */
        public final String f10072b;

        /* renamed from: c  reason: collision with root package name */
        public final j f10073c;

        /* renamed from: d  reason: collision with root package name */
        public final String f10074d;

        /* renamed from: e  reason: collision with root package name */
        public final ArrayList<DrmInitData.SchemeData> f10075e;

        /* renamed from: f  reason: collision with root package name */
        public final ArrayList<d> f10076f;

        /* renamed from: g  reason: collision with root package name */
        public final long f10077g;

        public a(Format format, String str, j jVar, String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<d> arrayList2, long j) {
            this.f10071a = format;
            this.f10072b = str;
            this.f10073c = jVar;
            this.f10074d = str2;
            this.f10075e = arrayList;
            this.f10076f = arrayList2;
            this.f10077g = j;
        }
    }

    public c() {
        this(null);
    }

    public static void l(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        if (j0.b(xmlPullParser)) {
            int i2 = 1;
            while (i2 != 0) {
                xmlPullParser.next();
                if (j0.b(xmlPullParser)) {
                    i2++;
                } else if (j0.a(xmlPullParser)) {
                    i2--;
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int m(XmlPullParser xmlPullParser) {
        char c2;
        String j = i0.j(xmlPullParser.getAttributeValue(null, LitePalParser.ATTR_VALUE));
        if (j == null) {
            return -1;
        }
        switch (j.hashCode()) {
            case 1596796:
                if (j.equals("4000")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 2937391:
                if (j.equals("a000")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 3094035:
                if (j.equals("f801")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 3133436:
                if (j.equals("fa01")) {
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
            return 1;
        }
        if (c2 == 1) {
            return 2;
        }
        if (c2 != 2) {
            return c2 != 3 ? -1 : 8;
        }
        return 6;
    }

    public int b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b2 = b(xmlPullParser, "schemeIdUri", (String) null);
        int i2 = -1;
        if ("urn:mpeg:dash:23003:3:audio_channel_configuration:2011".equals(b2)) {
            i2 = a(xmlPullParser, LitePalParser.ATTR_VALUE, -1);
        } else if ("tag:dolby.com,2014:dash:audio_channel_configuration:2011".equals(b2)) {
            i2 = m(xmlPullParser);
        }
        do {
            xmlPullParser.next();
        } while (!j0.c(xmlPullParser, "AudioChannelConfiguration"));
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013f A[LOOP:1: B:37:0x009d->B:77:0x013f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012e A[EDGE_INSN: B:79:0x012e->B:72:0x012e ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData.SchemeData> c(org.xmlpull.v1.XmlPullParser r17) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.r0.j0.k.c.c(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    public int d(XmlPullParser xmlPullParser) {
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

    public e e(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b2 = b(xmlPullParser, "schemeIdUri", "");
        String b3 = b(xmlPullParser, LitePalParser.ATTR_VALUE, "");
        long d2 = d(xmlPullParser, "timescale", 1L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        do {
            xmlPullParser.next();
            if (j0.d(xmlPullParser, "Event")) {
                arrayList.add(a(xmlPullParser, b2, b3, d2, byteArrayOutputStream));
            } else {
                l(xmlPullParser);
            }
        } while (!j0.c(xmlPullParser, "EventStream"));
        long[] jArr = new long[arrayList.size()];
        EventMessage[] eventMessageArr = new EventMessage[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            EventMessage eventMessage = (EventMessage) arrayList.get(i2);
            jArr[i2] = eventMessage.f2438e;
            eventMessageArr[i2] = eventMessage;
        }
        return a(b2, b3, d2, jArr, eventMessageArr);
    }

    public h f(XmlPullParser xmlPullParser) {
        return a(xmlPullParser, "sourceURL", "range");
    }

    public g g(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        String str = null;
        String b2 = b(xmlPullParser, "moreInformationURL", (String) null);
        String b3 = b(xmlPullParser, "lang", (String) null);
        String str2 = null;
        String str3 = null;
        while (true) {
            xmlPullParser.next();
            if (j0.d(xmlPullParser, "Title")) {
                str = xmlPullParser.nextText();
            } else if (j0.d(xmlPullParser, "Source")) {
                str2 = xmlPullParser.nextText();
            } else if (j0.d(xmlPullParser, "Copyright")) {
                str3 = xmlPullParser.nextText();
            } else {
                l(xmlPullParser);
            }
            if (j0.c(xmlPullParser, "ProgramInformation")) {
                return new g(str, str2, str3, b2, b3);
            }
            str3 = str3;
        }
    }

    public int h(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b2 = b(xmlPullParser, "schemeIdUri", (String) null);
        String b3 = b(xmlPullParser, LitePalParser.ATTR_VALUE, (String) null);
        do {
            xmlPullParser.next();
        } while (!j0.c(xmlPullParser, "Role"));
        return (!"urn:mpeg:dash:role:2011".equals(b2) || !"main".equals(b3)) ? 0 : 1;
    }

    public List<j.d> i(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long j = 0;
        do {
            xmlPullParser.next();
            if (j0.d(xmlPullParser, "S")) {
                j = d(xmlPullParser, "t", j);
                long d2 = d(xmlPullParser, d.f13663a, -9223372036854775807L);
                int a2 = a(xmlPullParser, "r", 0) + 1;
                for (int i2 = 0; i2 < a2; i2++) {
                    arrayList.add(a(j, d2));
                    j += d2;
                }
            } else {
                l(xmlPullParser);
            }
        } while (!j0.c(xmlPullParser, "SegmentTimeline"));
        return arrayList;
    }

    public h j(XmlPullParser xmlPullParser) {
        return a(xmlPullParser, PictureConfig.EXTRA_MEDIA, "mediaRange");
    }

    public m k(XmlPullParser xmlPullParser) {
        return a(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, LitePalParser.ATTR_VALUE));
    }

    public c(String str) {
        this.f10069b = str;
        try {
            this.f10070c = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.j.a.a.v0.x.a
    public b a(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser newPullParser = this.f10070c.newPullParser();
            newPullParser.setInput(inputStream, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return a(newPullParser, uri.toString());
            }
            throw new ParserException("inputStream does not contain a valid media presentation description");
        } catch (XmlPullParserException e2) {
            throw new ParserException(e2);
        }
    }

    public static long d(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Long.parseLong(attributeValue);
    }

    public static String b(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        e.b(str.equals(str2));
        return str;
    }

    public static int b(List<d> list) {
        String str;
        for (int i2 = 0; i2 < list.size(); i2++) {
            d dVar = list.get(i2);
            if ("urn:scte:dash:cc:cea-708:2015".equals(dVar.f10078a) && (str = dVar.f10079b) != null) {
                Matcher matcher = f10068f.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                o.d("MpdParser", "Unable to parse CEA-708 service block number from: " + dVar.f10079b);
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0179 A[LOOP:0: B:22:0x006c->B:69:0x0179, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public e.j.a.a.r0.j0.k.b a(org.xmlpull.v1.XmlPullParser r33, java.lang.String r34) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.r0.j0.k.c.a(org.xmlpull.v1.XmlPullParser, java.lang.String):e.j.a.a.r0.j0.k.b");
    }

    public static long b(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : i0.g(attributeValue);
    }

    public static String b(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        xmlPullParser.next();
        return h0.a(str, xmlPullParser.getText());
    }

    public static String b(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    public static String c(String str, String str2) {
        if (r.j(str)) {
            return r.a(str2);
        }
        if (r.l(str)) {
            return r.i(str2);
        }
        if (a(str)) {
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

    public b a(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, g gVar, m mVar, Uri uri, List<f> list) {
        return new b(j, j2, j3, z, j4, j5, j6, j7, gVar, mVar, uri, list);
    }

    public m a(String str, String str2) {
        return new m(str, str2);
    }

    public Pair<f, Long> a(XmlPullParser xmlPullParser, String str, long j) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, Transition.MATCH_ID_STR);
        long c2 = c(xmlPullParser, "start", j);
        long c3 = c(xmlPullParser, LocalMediaLoader.DURATION, -9223372036854775807L);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = false;
        j jVar = null;
        do {
            xmlPullParser.next();
            if (j0.d(xmlPullParser, "BaseURL")) {
                if (!z) {
                    str = b(xmlPullParser, str);
                    z = true;
                }
            } else if (j0.d(xmlPullParser, "AdaptationSet")) {
                arrayList.add(a(xmlPullParser, str, jVar));
            } else if (j0.d(xmlPullParser, "EventStream")) {
                arrayList2.add(e(xmlPullParser));
            } else if (j0.d(xmlPullParser, "SegmentBase")) {
                jVar = a(xmlPullParser, (j.e) null);
            } else if (j0.d(xmlPullParser, "SegmentList")) {
                jVar = a(xmlPullParser, (j.b) null);
            } else if (j0.d(xmlPullParser, "SegmentTemplate")) {
                jVar = a(xmlPullParser, (j.c) null);
            } else {
                l(xmlPullParser);
            }
        } while (!j0.c(xmlPullParser, "Period"));
        return Pair.create(a(attributeValue, c2, arrayList, arrayList2), Long.valueOf(c3));
    }

    public static d c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String b2 = b(xmlPullParser, "schemeIdUri", "");
        String b3 = b(xmlPullParser, LitePalParser.ATTR_VALUE, (String) null);
        String b4 = b(xmlPullParser, Transition.MATCH_ID_STR, (String) null);
        do {
            xmlPullParser.next();
        } while (!j0.c(xmlPullParser, str));
        return new d(b2, b3, b4);
    }

    public static String c(List<d> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            d dVar = list.get(i2);
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(dVar.f10078a) && "ec+3".equals(dVar.f10079b)) {
                return "audio/eac3-joc";
            }
        }
        return "audio/eac3";
    }

    public static long c(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : i0.h(attributeValue);
    }

    public f a(String str, long j, List<e.j.a.a.r0.j0.k.a> list, List<e> list2) {
        return new f(str, j, list, list2);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x023c A[LOOP:0: B:3:0x0069->B:61:0x023c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0203 A[EDGE_INSN: B:62:0x0203->B:55:0x0203 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.lang.Object] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public e.j.a.a.r0.j0.k.a a(org.xmlpull.v1.XmlPullParser r41, java.lang.String r42, e.j.a.a.r0.j0.k.j r43) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.r0.j0.k.c.a(org.xmlpull.v1.XmlPullParser, java.lang.String, e.j.a.a.r0.j0.k.j):e.j.a.a.r0.j0.k.a");
    }

    public e.j.a.a.r0.j0.k.a a(int i2, int i3, List<i> list, List<d> list2, List<d> list3) {
        return new e.j.a.a.r0.j0.k.a(i2, i3, list, list2, list3);
    }

    public int a(Format format) {
        String str = format.f2379h;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (r.l(str)) {
            return 2;
        }
        if (r.j(str)) {
            return 1;
        }
        return a(str) ? 3 : -1;
    }

    public void a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        l(xmlPullParser);
    }

    public a a(XmlPullParser xmlPullParser, String str, String str2, String str3, String str4, int i2, int i3, float f2, int i4, int i5, String str5, int i6, List<d> list, j jVar) throws XmlPullParserException, IOException {
        int i7;
        String attributeValue = xmlPullParser.getAttributeValue(null, Transition.MATCH_ID_STR);
        int a2 = a(xmlPullParser, "bandwidth", -1);
        String b2 = b(xmlPullParser, "mimeType", str3);
        String b3 = b(xmlPullParser, "codecs", str4);
        int a3 = a(xmlPullParser, "width", i2);
        int a4 = a(xmlPullParser, "height", i3);
        float a5 = a(xmlPullParser, f2);
        int a6 = a(xmlPullParser, "audioSamplingRate", i5);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        boolean z = false;
        int i8 = i4;
        j jVar2 = jVar;
        String str6 = null;
        String str7 = str;
        while (true) {
            xmlPullParser.next();
            if (j0.d(xmlPullParser, "BaseURL")) {
                if (!z) {
                    str7 = b(xmlPullParser, str7);
                    z = true;
                    i7 = i8;
                    str6 = str6;
                } else {
                    str7 = str7;
                    i7 = i8;
                }
            } else if (j0.d(xmlPullParser, "AudioChannelConfiguration")) {
                i7 = b(xmlPullParser);
                str7 = str7;
                str6 = str6;
            } else {
                if (j0.d(xmlPullParser, "SegmentBase")) {
                    jVar2 = a(xmlPullParser, (j.e) jVar2);
                } else if (j0.d(xmlPullParser, "SegmentList")) {
                    jVar2 = a(xmlPullParser, (j.b) jVar2);
                } else if (j0.d(xmlPullParser, "SegmentTemplate")) {
                    jVar2 = a(xmlPullParser, (j.c) jVar2);
                } else {
                    if (j0.d(xmlPullParser, "ContentProtection")) {
                        Pair<String, DrmInitData.SchemeData> c2 = c(xmlPullParser);
                        str7 = str7;
                        Object obj = c2.first;
                        if (obj != null) {
                            str6 = (String) obj;
                        }
                        Object obj2 = c2.second;
                        if (obj2 != null) {
                            arrayList.add(obj2);
                        }
                    } else {
                        str7 = str7;
                        if (j0.d(xmlPullParser, "InbandEventStream")) {
                            arrayList2.add(c(xmlPullParser, "InbandEventStream"));
                        } else if (j0.d(xmlPullParser, "SupplementalProperty")) {
                            arrayList3.add(c(xmlPullParser, "SupplementalProperty"));
                        } else {
                            l(xmlPullParser);
                        }
                    }
                    i7 = i8;
                }
                i7 = i8;
                str6 = str6;
            }
            if (j0.c(xmlPullParser, "Representation")) {
                break;
            }
            str7 = str7;
            jVar2 = jVar2;
            str6 = str6;
            i8 = i7;
            b3 = b3;
        }
        return new a(a(attributeValue, str2, b2, a3, a4, a5, i7, a6, a2, str5, i6, list, b3, arrayList3), str7, jVar2 != null ? jVar2 : new j.e(), str6, arrayList, arrayList2, -1L);
    }

    public Format a(String str, String str2, String str3, int i2, int i3, float f2, int i4, int i5, int i6, String str4, int i7, List<d> list, String str5, List<d> list2) {
        int i8;
        String c2 = c(str3, str5);
        if (c2 != null) {
            if ("audio/eac3".equals(c2)) {
                c2 = c(list2);
            }
            if (r.l(c2)) {
                return Format.a(str, str2, str3, c2, str5, i6, i2, i3, f2, (List<byte[]>) null, i7);
            }
            if (r.j(c2)) {
                return Format.a(str, str2, str3, c2, str5, i6, i4, i5, (List<byte[]>) null, i7, str4);
            }
            if (a(c2)) {
                if ("application/cea-608".equals(c2)) {
                    i8 = a(list);
                } else if ("application/cea-708".equals(c2)) {
                    i8 = b(list);
                } else {
                    i8 = -1;
                    return Format.a(str, str2, str3, c2, str5, i6, i7, str4, i8);
                }
                return Format.a(str, str2, str3, c2, str5, i6, i7, str4, i8);
            }
        } else {
            c2 = c2;
        }
        return Format.a(str, str2, str3, c2, str5, i6, i7, str4);
    }

    public i a(a aVar, String str, String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<d> arrayList2) {
        Format format = aVar.f10071a;
        String str3 = aVar.f10074d;
        if (str3 != null) {
            str2 = str3;
        }
        ArrayList<DrmInitData.SchemeData> arrayList3 = aVar.f10075e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            a(arrayList3);
            format = format.a(new DrmInitData(str2, arrayList3));
        }
        ArrayList<d> arrayList4 = aVar.f10076f;
        arrayList4.addAll(arrayList2);
        return i.a(str, aVar.f10077g, format, aVar.f10072b, aVar.f10073c, arrayList4);
    }

    public j.e a(XmlPullParser xmlPullParser, j.e eVar) throws XmlPullParserException, IOException {
        long d2 = d(xmlPullParser, "timescale", eVar != null ? eVar.f10109b : 1L);
        long j = 0;
        long d3 = d(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.f10110c : 0L);
        long j2 = eVar != null ? eVar.f10119d : 0L;
        if (eVar != null) {
            j = eVar.f10120e;
        }
        h hVar = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] split = attributeValue.split("-");
            long parseLong = Long.parseLong(split[0]);
            j = (Long.parseLong(split[1]) - parseLong) + 1;
            j2 = parseLong;
        }
        if (eVar != null) {
            hVar = eVar.f10108a;
        }
        do {
            xmlPullParser.next();
            if (j0.d(xmlPullParser, "Initialization")) {
                hVar = f(xmlPullParser);
            } else {
                l(xmlPullParser);
            }
        } while (!j0.c(xmlPullParser, "SegmentBase"));
        return a(hVar, d2, d3, j2, j);
    }

    public j.e a(h hVar, long j, long j2, long j3, long j4) {
        return new j.e(hVar, j, j2, j3, j4);
    }

    public j.b a(XmlPullParser xmlPullParser, j.b bVar) throws XmlPullParserException, IOException {
        long j = 1;
        long d2 = d(xmlPullParser, "timescale", bVar != null ? bVar.f10109b : 1L);
        long d3 = d(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.f10110c : 0L);
        long d4 = d(xmlPullParser, LocalMediaLoader.DURATION, bVar != null ? bVar.f10112e : -9223372036854775807L);
        if (bVar != null) {
            j = bVar.f10111d;
        }
        long d5 = d(xmlPullParser, "startNumber", j);
        List<h> list = null;
        h hVar = null;
        List<j.d> list2 = null;
        do {
            xmlPullParser.next();
            if (j0.d(xmlPullParser, "Initialization")) {
                hVar = f(xmlPullParser);
            } else if (j0.d(xmlPullParser, "SegmentTimeline")) {
                list2 = i(xmlPullParser);
            } else if (j0.d(xmlPullParser, "SegmentURL")) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(j(xmlPullParser));
            } else {
                l(xmlPullParser);
            }
        } while (!j0.c(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (hVar == null) {
                hVar = bVar.f10108a;
            }
            if (list2 == null) {
                list2 = bVar.f10113f;
            }
            if (list == null) {
                list = bVar.f10114g;
            }
        }
        return a(hVar, d2, d3, d5, d4, list2, list);
    }

    public j.b a(h hVar, long j, long j2, long j3, long j4, List<j.d> list, List<h> list2) {
        return new j.b(hVar, j, j2, j3, j4, list, list2);
    }

    public j.c a(XmlPullParser xmlPullParser, j.c cVar) throws XmlPullParserException, IOException {
        long j = 1;
        long d2 = d(xmlPullParser, "timescale", cVar != null ? cVar.f10109b : 1L);
        long d3 = d(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.f10110c : 0L);
        long d4 = d(xmlPullParser, LocalMediaLoader.DURATION, cVar != null ? cVar.f10112e : -9223372036854775807L);
        if (cVar != null) {
            j = cVar.f10111d;
        }
        long d5 = d(xmlPullParser, "startNumber", j);
        h hVar = null;
        l a2 = a(xmlPullParser, PictureConfig.EXTRA_MEDIA, cVar != null ? cVar.f10116h : null);
        l a3 = a(xmlPullParser, "initialization", cVar != null ? cVar.f10115g : null);
        List<j.d> list = null;
        do {
            xmlPullParser.next();
            if (j0.d(xmlPullParser, "Initialization")) {
                hVar = f(xmlPullParser);
            } else if (j0.d(xmlPullParser, "SegmentTimeline")) {
                list = i(xmlPullParser);
            } else {
                l(xmlPullParser);
            }
        } while (!j0.c(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (hVar == null) {
                hVar = cVar.f10108a;
            }
            if (list == null) {
                list = cVar.f10113f;
            }
        }
        return a(hVar, d2, d3, d5, d4, list, a3, a2);
    }

    public j.c a(h hVar, long j, long j2, long j3, long j4, List<j.d> list, l lVar, l lVar2) {
        return new j.c(hVar, j, j2, j3, j4, list, lVar, lVar2);
    }

    public e a(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        return new e(str, str2, j, jArr, eventMessageArr);
    }

    public EventMessage a(XmlPullParser xmlPullParser, String str, String str2, long j, ByteArrayOutputStream byteArrayOutputStream) throws IOException, XmlPullParserException {
        long d2 = d(xmlPullParser, Transition.MATCH_ID_STR, 0L);
        long d3 = d(xmlPullParser, LocalMediaLoader.DURATION, -9223372036854775807L);
        long d4 = d(xmlPullParser, "presentationTime", 0L);
        long c2 = i0.c(d3, 1000L, j);
        long c3 = i0.c(d4, 1000000L, j);
        String b2 = b(xmlPullParser, "messageData", (String) null);
        byte[] a2 = a(xmlPullParser, byteArrayOutputStream);
        if (b2 != null) {
            a2 = i0.c(b2);
        }
        return a(str, str2, d2, c2, a2, c3);
    }

    public byte[] a(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer newSerializer = Xml.newSerializer();
        newSerializer.setOutput(byteArrayOutputStream, "UTF-8");
        xmlPullParser.nextToken();
        while (!j0.c(xmlPullParser, "Event")) {
            switch (xmlPullParser.getEventType()) {
                case 0:
                    newSerializer.startDocument(null, false);
                    break;
                case 1:
                    newSerializer.endDocument();
                    break;
                case 2:
                    newSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    for (int i2 = 0; i2 < xmlPullParser.getAttributeCount(); i2++) {
                        newSerializer.attribute(xmlPullParser.getAttributeNamespace(i2), xmlPullParser.getAttributeName(i2), xmlPullParser.getAttributeValue(i2));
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

    public EventMessage a(String str, String str2, long j, long j2, byte[] bArr, long j3) {
        return new EventMessage(str, str2, j2, j, bArr, j3);
    }

    public j.d a(long j, long j2) {
        return new j.d(j, j2);
    }

    public l a(XmlPullParser xmlPullParser, String str, l lVar) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? l.a(attributeValue) : lVar;
    }

    public h a(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        long j2 = -1;
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j = Long.parseLong(split[0]);
            if (split.length == 2) {
                j2 = (Long.parseLong(split[1]) - j) + 1;
                return a(attributeValue, j, j2);
            }
        } else {
            j = 0;
        }
        return a(attributeValue, j, j2);
    }

    public h a(String str, long j, long j2) {
        return new h(str, j, j2);
    }

    public static void a(ArrayList<DrmInitData.SchemeData> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = arrayList.get(size);
            if (!schemeData.n()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    } else if (arrayList.get(i2).a(schemeData)) {
                        arrayList.remove(size);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
    }

    public static boolean a(String str) {
        return r.k(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/cea-708".equals(str) || "application/cea-608".equals(str);
    }

    public static int a(int i2, int i3) {
        if (i2 == -1) {
            return i3;
        }
        if (i3 == -1) {
            return i2;
        }
        e.b(i2 == i3);
        return i2;
    }

    public static int a(List<d> list) {
        String str;
        for (int i2 = 0; i2 < list.size(); i2++) {
            d dVar = list.get(i2);
            if ("urn:scte:dash:cc:cea-608:2015".equals(dVar.f10078a) && (str = dVar.f10079b) != null) {
                Matcher matcher = f10067e.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                o.d("MpdParser", "Unable to parse CEA-608 channel number from: " + dVar.f10079b);
            }
        }
        return -1;
    }

    public static float a(XmlPullParser xmlPullParser, float f2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f2;
        }
        Matcher matcher = f10066d.matcher(attributeValue);
        if (!matcher.matches()) {
            return f2;
        }
        int parseInt = Integer.parseInt(matcher.group(1));
        String group = matcher.group(2);
        return !TextUtils.isEmpty(group) ? parseInt / Integer.parseInt(group) : parseInt;
    }

    public static int a(XmlPullParser xmlPullParser, String str, int i2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i2 : Integer.parseInt(attributeValue);
    }
}
