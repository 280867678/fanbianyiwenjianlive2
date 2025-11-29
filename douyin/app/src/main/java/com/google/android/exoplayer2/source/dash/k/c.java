package com.google.android.exoplayer2.source.dash.k;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.Xml;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.source.dash.k.j;
import com.google.android.exoplayer2.text.ttml.b;
import com.google.android.exoplayer2.upstream.s;
import com.google.android.exoplayer2.util.a0;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.c0;
import com.google.android.exoplayer2.util.n;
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
public class c extends DefaultHandler implements s.a<b> {

    /* renamed from: c  reason: collision with root package name */
    private static final String f5154c = "MpdParser";

    /* renamed from: d  reason: collision with root package name */
    private static final Pattern f5155d = Pattern.compile("(\\d+)(?:/(\\d+))?");
    private static final Pattern e = Pattern.compile("CC([1-4])=.*");
    private static final Pattern f = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: a  reason: collision with root package name */
    private final String f5156a;

    /* renamed from: b  reason: collision with root package name */
    private final XmlPullParserFactory f5157b;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: DashManifestParser.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Format f5158a;

        /* renamed from: b  reason: collision with root package name */
        public final String f5159b;

        /* renamed from: c  reason: collision with root package name */
        public final j f5160c;

        /* renamed from: d  reason: collision with root package name */
        public final String f5161d;
        public final ArrayList<DrmInitData.SchemeData> e;
        public final ArrayList<d> f;
        public final long g;

        public a(Format format, String str, j jVar, String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<d> arrayList2, long j) {
            this.f5158a = format;
            this.f5159b = str;
            this.f5160c = jVar;
            this.f5161d = str2;
            this.e = arrayList;
            this.f = arrayList2;
            this.g = j;
        }
    }

    public c() {
        this(null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    protected static int k(XmlPullParser xmlPullParser) {
        char c2;
        String k = b0.k(xmlPullParser.getAttributeValue(null, "value"));
        if (k == null) {
            return -1;
        }
        switch (k.hashCode()) {
            case 1596796:
                if (k.equals("4000")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 2937391:
                if (k.equals("a000")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 3094035:
                if (k.equals("f801")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 3133436:
                if (k.equals("fa01")) {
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

    protected void a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
    }

    protected int b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b2 = b(xmlPullParser, "schemeIdUri", (String) null);
        int i = -1;
        if ("urn:mpeg:dash:23003:3:audio_channel_configuration:2011".equals(b2)) {
            i = a(xmlPullParser, "value", -1);
        } else if ("tag:dolby.com,2014:dash:audio_channel_configuration:2011".equals(b2)) {
            i = k(xmlPullParser);
        }
        do {
            xmlPullParser.next();
        } while (!c0.c(xmlPullParser, "AudioChannelConfiguration"));
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0139 A[LOOP:1: B:37:0x009d->B:74:0x0139, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0128 A[EDGE_INSN: B:76:0x0128->B:69:0x0128 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected android.util.Pair<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData.SchemeData> c(org.xmlpull.v1.XmlPullParser r17) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.k.c.c(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    protected int d(XmlPullParser xmlPullParser) {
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

    protected e e(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b2 = b(xmlPullParser, "schemeIdUri", "");
        String b3 = b(xmlPullParser, "value", "");
        long d2 = d(xmlPullParser, "timescale", 1L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        do {
            xmlPullParser.next();
            if (c0.d(xmlPullParser, "Event")) {
                arrayList.add(a(xmlPullParser, b2, b3, d2, byteArrayOutputStream));
            }
        } while (!c0.c(xmlPullParser, "EventStream"));
        long[] jArr = new long[arrayList.size()];
        EventMessage[] eventMessageArr = new EventMessage[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            EventMessage eventMessage = (EventMessage) arrayList.get(i);
            jArr[i] = eventMessage.r0;
            eventMessageArr[i] = eventMessage;
        }
        return a(b2, b3, d2, jArr, eventMessageArr);
    }

    protected g f(XmlPullParser xmlPullParser) {
        return a(xmlPullParser, "sourceURL", "range");
    }

    protected int g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b2 = b(xmlPullParser, "schemeIdUri", (String) null);
        String b3 = b(xmlPullParser, "value", (String) null);
        do {
            xmlPullParser.next();
        } while (!c0.c(xmlPullParser, "Role"));
        return (!"urn:mpeg:dash:role:2011".equals(b2) || !"main".equals(b3)) ? 0 : 1;
    }

    protected List<j.d> h(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long j = 0;
        do {
            xmlPullParser.next();
            if (c0.d(xmlPullParser, ExifInterface.R4)) {
                j = d(xmlPullParser, "t", j);
                long d2 = d(xmlPullParser, "d", C.f4435b);
                int a2 = a(xmlPullParser, "r", 0) + 1;
                for (int i = 0; i < a2; i++) {
                    arrayList.add(a(j, d2));
                    j += d2;
                }
            }
        } while (!c0.c(xmlPullParser, "SegmentTimeline"));
        return arrayList;
    }

    protected g i(XmlPullParser xmlPullParser) {
        return a(xmlPullParser, "media", "mediaRange");
    }

    protected m j(XmlPullParser xmlPullParser) {
        return a(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    public c(String str) {
        this.f5156a = str;
        try {
            this.f5157b = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.upstream.s.a
    public b a(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser newPullParser = this.f5157b.newPullParser();
            newPullParser.setInput(inputStream, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return a(newPullParser, uri.toString());
            }
            throw new ParserException("inputStream does not contain a valid media presentation description");
        } catch (XmlPullParserException e2) {
            throw new ParserException(e2);
        }
    }

    protected static long d(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Long.parseLong(attributeValue);
    }

    private static String b(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        com.google.android.exoplayer2.util.a.b(str.equals(str2));
        return str;
    }

    protected static int b(List<d> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            d dVar = list.get(i);
            if ("urn:scte:dash:cc:cea-708:2015".equals(dVar.f5162a) && (str = dVar.f5163b) != null) {
                Matcher matcher = f.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                Log.w(f5154c, "Unable to parse CEA-708 service block number from: " + dVar.f5163b);
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0164 A[LOOP:0: B:22:0x006a->B:65:0x0164, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0123 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.google.android.exoplayer2.source.dash.k.b a(org.xmlpull.v1.XmlPullParser r32, java.lang.String r33) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.k.c.a(org.xmlpull.v1.XmlPullParser, java.lang.String):com.google.android.exoplayer2.source.dash.k.b");
    }

    protected static long b(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : b0.i(attributeValue);
    }

    protected static String b(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        xmlPullParser.next();
        return a0.a(str, xmlPullParser.getText());
    }

    protected static String b(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    private static String c(String str, String str2) {
        if (n.k(str)) {
            return n.a(str2);
        }
        if (n.m(str)) {
            return n.i(str2);
        }
        if (a(str)) {
            return str;
        }
        if (n.Q.equals(str)) {
            if ("stpp".equals(str2)) {
                return n.Z;
            }
            if ("wvtt".equals(str2)) {
                return n.b0;
            }
        } else if (n.d0.equals(str) && str2 != null) {
            if (str2.contains("cea708")) {
                return n.X;
            }
            if (str2.contains("eia608") || str2.contains("cea608")) {
                return n.W;
            }
        }
        return null;
    }

    protected b a(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, m mVar, Uri uri, List<f> list) {
        return new b(j, j2, j3, z, j4, j5, j6, j7, mVar, uri, list);
    }

    protected m a(String str, String str2) {
        return new m(str, str2);
    }

    protected Pair<f, Long> a(XmlPullParser xmlPullParser, String str, long j) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        long c2 = c(xmlPullParser, b.W, j);
        long c3 = c(xmlPullParser, "duration", C.f4435b);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = false;
        j jVar = null;
        do {
            xmlPullParser.next();
            if (c0.d(xmlPullParser, "BaseURL")) {
                if (!z) {
                    str = b(xmlPullParser, str);
                    z = true;
                }
            } else if (c0.d(xmlPullParser, "AdaptationSet")) {
                arrayList.add(a(xmlPullParser, str, jVar));
            } else if (c0.d(xmlPullParser, "EventStream")) {
                arrayList2.add(e(xmlPullParser));
            } else if (c0.d(xmlPullParser, "SegmentBase")) {
                jVar = a(xmlPullParser, (j.e) null);
            } else if (c0.d(xmlPullParser, "SegmentList")) {
                jVar = a(xmlPullParser, (j.b) null);
            } else if (c0.d(xmlPullParser, "SegmentTemplate")) {
                jVar = a(xmlPullParser, (j.c) null);
            }
        } while (!c0.c(xmlPullParser, "Period"));
        return Pair.create(a(attributeValue, c2, arrayList, arrayList2), Long.valueOf(c3));
    }

    protected static d c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String b2 = b(xmlPullParser, "schemeIdUri", "");
        String b3 = b(xmlPullParser, "value", (String) null);
        String b4 = b(xmlPullParser, "id", (String) null);
        do {
            xmlPullParser.next();
        } while (!c0.c(xmlPullParser, str));
        return new d(b2, b3, b4);
    }

    protected static String c(List<d> list) {
        for (int i = 0; i < list.size(); i++) {
            d dVar = list.get(i);
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(dVar.f5162a) && "ec+3".equals(dVar.f5163b)) {
                return n.B;
            }
        }
        return n.A;
    }

    protected static long c(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : b0.j(attributeValue);
    }

    protected f a(String str, long j, List<com.google.android.exoplayer2.source.dash.k.a> list, List<e> list2) {
        return new f(str, j, list, list2);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0232 A[LOOP:0: B:3:0x0063->B:61:0x0232, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f9 A[EDGE_INSN: B:62:0x01f9->B:55:0x01f9 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.lang.Object] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.google.android.exoplayer2.source.dash.k.a a(org.xmlpull.v1.XmlPullParser r39, java.lang.String r40, com.google.android.exoplayer2.source.dash.k.j r41) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.k.c.a(org.xmlpull.v1.XmlPullParser, java.lang.String, com.google.android.exoplayer2.source.dash.k.j):com.google.android.exoplayer2.source.dash.k.a");
    }

    protected com.google.android.exoplayer2.source.dash.k.a a(int i, int i2, List<h> list, List<d> list2, List<d> list3) {
        return new com.google.android.exoplayer2.source.dash.k.a(i, i2, list, list2, list3);
    }

    protected int a(Format format) {
        String str = format.t0;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (n.m(str)) {
            return 2;
        }
        if (n.k(str)) {
            return 1;
        }
        return a(str) ? 3 : -1;
    }

    protected a a(XmlPullParser xmlPullParser, String str, String str2, String str3, int i, int i2, float f2, int i3, int i4, String str4, int i5, List<d> list, j jVar) throws XmlPullParserException, IOException {
        int i6;
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        int a2 = a(xmlPullParser, "bandwidth", -1);
        String b2 = b(xmlPullParser, "mimeType", str2);
        String b3 = b(xmlPullParser, "codecs", str3);
        int a3 = a(xmlPullParser, "width", i);
        int a4 = a(xmlPullParser, "height", i2);
        float a5 = a(xmlPullParser, f2);
        int a6 = a(xmlPullParser, "audioSamplingRate", i4);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        boolean z = false;
        int i7 = i3;
        j jVar2 = jVar;
        String str5 = null;
        String str6 = str;
        while (true) {
            xmlPullParser.next();
            if (c0.d(xmlPullParser, "BaseURL")) {
                if (!z) {
                    str6 = b(xmlPullParser, str6);
                    z = true;
                    i6 = i7;
                    str5 = str5;
                } else {
                    str6 = str6;
                    i6 = i7;
                }
            } else if (c0.d(xmlPullParser, "AudioChannelConfiguration")) {
                i6 = b(xmlPullParser);
                str6 = str6;
                str5 = str5;
            } else {
                if (c0.d(xmlPullParser, "SegmentBase")) {
                    jVar2 = a(xmlPullParser, (j.e) jVar2);
                } else if (c0.d(xmlPullParser, "SegmentList")) {
                    jVar2 = a(xmlPullParser, (j.b) jVar2);
                } else if (c0.d(xmlPullParser, "SegmentTemplate")) {
                    jVar2 = a(xmlPullParser, (j.c) jVar2);
                } else {
                    if (c0.d(xmlPullParser, "ContentProtection")) {
                        Pair<String, DrmInitData.SchemeData> c2 = c(xmlPullParser);
                        str6 = str6;
                        Object obj = c2.first;
                        if (obj != null) {
                            str5 = (String) obj;
                        }
                        Object obj2 = c2.second;
                        if (obj2 != null) {
                            arrayList.add(obj2);
                        }
                    } else {
                        str6 = str6;
                        if (c0.d(xmlPullParser, "InbandEventStream")) {
                            arrayList2.add(c(xmlPullParser, "InbandEventStream"));
                        } else if (c0.d(xmlPullParser, "SupplementalProperty")) {
                            arrayList3.add(c(xmlPullParser, "SupplementalProperty"));
                        }
                    }
                    i6 = i7;
                }
                i6 = i7;
                str5 = str5;
            }
            if (c0.c(xmlPullParser, "Representation")) {
                break;
            }
            str6 = str6;
            jVar2 = jVar2;
            str5 = str5;
            i7 = i6;
            b3 = b3;
        }
        return new a(a(attributeValue, b2, a3, a4, a5, i6, a6, a2, str4, i5, list, b3, arrayList3), str6, jVar2 != null ? jVar2 : new j.e(), str5, arrayList, arrayList2, -1L);
    }

    protected Format a(String str, String str2, int i, int i2, float f2, int i3, int i4, int i5, String str3, int i6, List<d> list, String str4, List<d> list2) {
        int i7;
        String c2 = c(str2, str4);
        if (c2 != null) {
            if (n.A.equals(c2)) {
                c2 = c(list2);
            }
            if (n.m(c2)) {
                return Format.a(str, str2, c2, str4, i5, i, i2, f2, (List<byte[]>) null, i6);
            }
            if (n.k(c2)) {
                return Format.a(str, str2, c2, str4, i5, i3, i4, (List<byte[]>) null, i6, str3);
            }
            if (a(c2)) {
                if (n.W.equals(c2)) {
                    i7 = a(list);
                } else if (n.X.equals(c2)) {
                    i7 = b(list);
                } else {
                    i7 = -1;
                    return Format.a(str, str2, c2, str4, i5, i6, str3, i7);
                }
                return Format.a(str, str2, c2, str4, i5, i6, str3, i7);
            }
        } else {
            c2 = c2;
        }
        return Format.a(str, str2, c2, str4, i5, i6, str3);
    }

    protected h a(a aVar, String str, String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<d> arrayList2) {
        Format format = aVar.f5158a;
        String str3 = aVar.f5161d;
        if (str3 != null) {
            str2 = str3;
        }
        ArrayList<DrmInitData.SchemeData> arrayList3 = aVar.e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            a(arrayList3);
            format = format.a(new DrmInitData(str2, arrayList3));
        }
        ArrayList<d> arrayList4 = aVar.f;
        arrayList4.addAll(arrayList2);
        return h.a(str, aVar.g, format, aVar.f5159b, aVar.f5160c, arrayList4);
    }

    protected j.e a(XmlPullParser xmlPullParser, j.e eVar) throws XmlPullParserException, IOException {
        long d2 = d(xmlPullParser, "timescale", eVar != null ? eVar.f5181b : 1L);
        long j = 0;
        long d3 = d(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.f5182c : 0L);
        long j2 = eVar != null ? eVar.f5186d : 0L;
        if (eVar != null) {
            j = eVar.e;
        }
        g gVar = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] split = attributeValue.split("-");
            long parseLong = Long.parseLong(split[0]);
            j = (Long.parseLong(split[1]) - parseLong) + 1;
            j2 = parseLong;
        }
        if (eVar != null) {
            gVar = eVar.f5180a;
        }
        do {
            xmlPullParser.next();
            if (c0.d(xmlPullParser, "Initialization")) {
                gVar = f(xmlPullParser);
            }
        } while (!c0.c(xmlPullParser, "SegmentBase"));
        return a(gVar, d2, d3, j2, j);
    }

    protected j.e a(g gVar, long j, long j2, long j3, long j4) {
        return new j.e(gVar, j, j2, j3, j4);
    }

    protected j.b a(XmlPullParser xmlPullParser, j.b bVar) throws XmlPullParserException, IOException {
        long j = 1;
        long d2 = d(xmlPullParser, "timescale", bVar != null ? bVar.f5181b : 1L);
        long d3 = d(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.f5182c : 0L);
        long d4 = d(xmlPullParser, "duration", bVar != null ? bVar.e : C.f4435b);
        if (bVar != null) {
            j = bVar.f5183d;
        }
        long d5 = d(xmlPullParser, "startNumber", j);
        List<g> list = null;
        g gVar = null;
        List<j.d> list2 = null;
        do {
            xmlPullParser.next();
            if (c0.d(xmlPullParser, "Initialization")) {
                gVar = f(xmlPullParser);
            } else if (c0.d(xmlPullParser, "SegmentTimeline")) {
                list2 = h(xmlPullParser);
            } else if (c0.d(xmlPullParser, "SegmentURL")) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(i(xmlPullParser));
            }
        } while (!c0.c(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (gVar == null) {
                gVar = bVar.f5180a;
            }
            if (list2 == null) {
                list2 = bVar.f;
            }
            if (list == null) {
                list = bVar.g;
            }
        }
        return a(gVar, d2, d3, d5, d4, list2, list);
    }

    protected j.b a(g gVar, long j, long j2, long j3, long j4, List<j.d> list, List<g> list2) {
        return new j.b(gVar, j, j2, j3, j4, list, list2);
    }

    protected j.c a(XmlPullParser xmlPullParser, j.c cVar) throws XmlPullParserException, IOException {
        long j = 1;
        long d2 = d(xmlPullParser, "timescale", cVar != null ? cVar.f5181b : 1L);
        long d3 = d(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.f5182c : 0L);
        long d4 = d(xmlPullParser, "duration", cVar != null ? cVar.e : C.f4435b);
        if (cVar != null) {
            j = cVar.f5183d;
        }
        long d5 = d(xmlPullParser, "startNumber", j);
        g gVar = null;
        l a2 = a(xmlPullParser, "media", cVar != null ? cVar.h : null);
        l a3 = a(xmlPullParser, "initialization", cVar != null ? cVar.g : null);
        List<j.d> list = null;
        do {
            xmlPullParser.next();
            if (c0.d(xmlPullParser, "Initialization")) {
                gVar = f(xmlPullParser);
            } else if (c0.d(xmlPullParser, "SegmentTimeline")) {
                list = h(xmlPullParser);
            }
        } while (!c0.c(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (gVar == null) {
                gVar = cVar.f5180a;
            }
            if (list == null) {
                list = cVar.f;
            }
        }
        return a(gVar, d2, d3, d5, d4, list, a3, a2);
    }

    protected j.c a(g gVar, long j, long j2, long j3, long j4, List<j.d> list, l lVar, l lVar2) {
        return new j.c(gVar, j, j2, j3, j4, list, lVar, lVar2);
    }

    protected e a(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        return new e(str, str2, j, jArr, eventMessageArr);
    }

    protected EventMessage a(XmlPullParser xmlPullParser, String str, String str2, long j, ByteArrayOutputStream byteArrayOutputStream) throws IOException, XmlPullParserException {
        long d2 = d(xmlPullParser, "id", 0L);
        long d3 = d(xmlPullParser, "duration", C.f4435b);
        long d4 = d(xmlPullParser, "presentationTime", 0L);
        return a(str, str2, d2, b0.c(d3, 1000L, j), a(xmlPullParser, byteArrayOutputStream), b0.c(d4, 1000000L, j));
    }

    protected byte[] a(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer newSerializer = Xml.newSerializer();
        newSerializer.setOutput(byteArrayOutputStream, null);
        xmlPullParser.nextToken();
        while (!c0.c(xmlPullParser, "Event")) {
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

    protected EventMessage a(String str, String str2, long j, long j2, byte[] bArr, long j3) {
        return new EventMessage(str, str2, j2, j, bArr, j3);
    }

    protected j.d a(long j, long j2) {
        return new j.d(j, j2);
    }

    protected l a(XmlPullParser xmlPullParser, String str, l lVar) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? l.a(attributeValue) : lVar;
    }

    protected g a(XmlPullParser xmlPullParser, String str, String str2) {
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

    protected g a(String str, long j, long j2) {
        return new g(str, j, j2);
    }

    private static void a(ArrayList<DrmInitData.SchemeData> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = arrayList.get(size);
            if (!schemeData.a()) {
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    } else if (arrayList.get(i).a(schemeData)) {
                        arrayList.remove(size);
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
    }

    private static boolean a(String str) {
        return n.l(str) || n.Z.equals(str) || n.b0.equals(str) || n.X.equals(str) || n.W.equals(str);
    }

    private static int a(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        com.google.android.exoplayer2.util.a.b(i == i2);
        return i;
    }

    protected static int a(List<d> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            d dVar = list.get(i);
            if ("urn:scte:dash:cc:cea-608:2015".equals(dVar.f5162a) && (str = dVar.f5163b) != null) {
                Matcher matcher = e.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                Log.w(f5154c, "Unable to parse CEA-608 channel number from: " + dVar.f5163b);
            }
        }
        return -1;
    }

    protected static float a(XmlPullParser xmlPullParser, float f2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f2;
        }
        Matcher matcher = f5155d.matcher(attributeValue);
        if (!matcher.matches()) {
            return f2;
        }
        int parseInt = Integer.parseInt(matcher.group(1));
        String group = matcher.group(2);
        return !TextUtils.isEmpty(group) ? parseInt / Integer.parseInt(group) : parseInt;
    }

    protected static int a(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i : Integer.parseInt(attributeValue);
    }
}
