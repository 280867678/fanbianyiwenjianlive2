package com.google.android.exoplayer2.source.dash.p170a;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.Xml;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.source.dash.p170a.SegmentBase;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.XmlPullParserUtil;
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

/* renamed from: com.google.android.exoplayer2.source.dash.a.c */
/* loaded from: classes.dex */
public class DashManifestParser extends DefaultHandler implements ParsingLoadable.AbstractC2491a<DashManifest> {

    /* renamed from: a */
    private static final String f16007a = "MpdParser";

    /* renamed from: b */
    private static final Pattern f16008b = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* renamed from: c */
    private static final Pattern f16009c = Pattern.compile("CC([1-4])=.*");

    /* renamed from: d */
    private static final Pattern f16010d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: e */
    private final String f16011e;

    /* renamed from: f */
    private final XmlPullParserFactory f16012f;

    /* renamed from: e */
    protected void m22008e(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
    }

    public DashManifestParser() {
        this(null);
    }

    public DashManifestParser(String str) {
        this.f16011e = str;
        try {
            this.f16012f = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: a */
    public DashManifest mo20431b(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser newPullParser = this.f16012f.newPullParser();
            newPullParser.setInput(inputStream, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return m22029a(newPullParser, uri.toString());
            }
            throw new ParserException("inputStream does not contain a valid media presentation description");
        } catch (XmlPullParserException e) {
            throw new ParserException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x016d A[LOOP:0: B:22:0x0069->B:65:0x016d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012d A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.google.android.exoplayer2.source.dash.p170a.DashManifest m22029a(org.xmlpull.v1.XmlPullParser r34, java.lang.String r35) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.p170a.DashManifestParser.m22029a(org.xmlpull.v1.XmlPullParser, java.lang.String):com.google.android.exoplayer2.source.dash.a.b");
    }

    /* renamed from: a */
    protected DashManifest m22051a(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, UtcTimingElement mVar, Uri uri, List<Period> list) {
        return new DashManifest(j, j2, j3, z, j4, j5, j6, j7, mVar, uri, list);
    }

    /* renamed from: a */
    protected UtcTimingElement m22035a(XmlPullParser xmlPullParser) {
        return m22041a(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    /* renamed from: a */
    protected UtcTimingElement m22041a(String str, String str2) {
        return new UtcTimingElement(str, str2);
    }

    /* renamed from: a */
    protected Pair<Period, Long> m22027a(XmlPullParser xmlPullParser, String str, long j) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        long b = m22017b(xmlPullParser, TtmlNode.f17432L, j);
        long b2 = m22017b(xmlPullParser, "duration", (long) C2061C.f13111b);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = false;
        SegmentBase jVar = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m20311b(xmlPullParser, "BaseURL")) {
                if (!z) {
                    str = m22012c(xmlPullParser, str);
                    z = true;
                }
            } else if (XmlPullParserUtil.m20311b(xmlPullParser, "AdaptationSet")) {
                arrayList.add(m22026a(xmlPullParser, str, jVar));
            } else if (XmlPullParserUtil.m20311b(xmlPullParser, "EventStream")) {
                arrayList2.add(m22007f(xmlPullParser));
            } else if (XmlPullParserUtil.m20311b(xmlPullParser, "SegmentBase")) {
                jVar = m22031a(xmlPullParser, (SegmentBase.C2306e) null);
            } else if (XmlPullParserUtil.m20311b(xmlPullParser, "SegmentList")) {
                jVar = m22033a(xmlPullParser, (SegmentBase.C2303b) null);
            } else if (XmlPullParserUtil.m20311b(xmlPullParser, "SegmentTemplate")) {
                jVar = m22032a(xmlPullParser, (SegmentBase.C2304c) null);
            }
        } while (!XmlPullParserUtil.m20313a(xmlPullParser, "Period"));
        return Pair.create(m22042a(attributeValue, b, arrayList, arrayList2), Long.valueOf(b2));
    }

    /* renamed from: a */
    protected Period m22042a(String str, long j, List<AdaptationSet> list, List<EventStream> list2) {
        return new Period(str, j, list, list2);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0280 A[LOOP:0: B:3:0x0063->B:59:0x0280, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0247 A[EDGE_INSN: B:60:0x0247->B:53:0x0247 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v59, types: [java.lang.Object] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.google.android.exoplayer2.source.dash.p170a.AdaptationSet m22026a(org.xmlpull.v1.XmlPullParser r38, java.lang.String r39, com.google.android.exoplayer2.source.dash.p170a.SegmentBase r40) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.p170a.DashManifestParser.m22026a(org.xmlpull.v1.XmlPullParser, java.lang.String, com.google.android.exoplayer2.source.dash.a.j):com.google.android.exoplayer2.source.dash.a.a");
    }

    /* renamed from: a */
    protected AdaptationSet m22053a(int i, int i2, List<Representation> list, List<Descriptor> list2, List<Descriptor> list3) {
        return new AdaptationSet(i, i2, list, list2, list3);
    }

    /* renamed from: b */
    protected int m22019b(XmlPullParser xmlPullParser) {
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
        return MimeTypes.f18429c.equals(attributeValue) ? 3 : -1;
    }

    /* renamed from: a */
    protected int m22049a(Format format) {
        String str = format.f13187h;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (MimeTypes.m20246b(str)) {
            return 2;
        }
        if (MimeTypes.m20248a(str)) {
            return 1;
        }
        return m22044a(str) ? 3 : -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014f A[LOOP:1: B:35:0x00a1->B:71:0x014f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013e A[SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected android.util.Pair<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData.SchemeData> m22013c(org.xmlpull.v1.XmlPullParser r17) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.p170a.DashManifestParser.m22013c(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    /* renamed from: d */
    protected int m22010d(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b = m22016b(xmlPullParser, "schemeIdUri", (String) null);
        String b2 = m22016b(xmlPullParser, "value", (String) null);
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.m20313a(xmlPullParser, "Role"));
        return (!"urn:mpeg:dash:role:2011".equals(b) || !"main".equals(b2)) ? 0 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x016f A[LOOP:0: B:3:0x0058->B:44:0x016f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0134 A[EDGE_INSN: B:45:0x0134->B:38:0x0134 ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.google.android.exoplayer2.source.dash.p170a.DashManifestParser.C2298a m22022a(org.xmlpull.v1.XmlPullParser r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, int r26, int r27, float r28, int r29, int r30, java.lang.String r31, int r32, java.util.List<com.google.android.exoplayer2.source.dash.p170a.Descriptor> r33, com.google.android.exoplayer2.source.dash.p170a.SegmentBase r34) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.p170a.DashManifestParser.m22022a(org.xmlpull.v1.XmlPullParser, java.lang.String, java.lang.String, java.lang.String, int, int, float, int, int, java.lang.String, int, java.util.List, com.google.android.exoplayer2.source.dash.a.j):com.google.android.exoplayer2.source.dash.a.c$a");
    }

    /* renamed from: a */
    protected Format m22040a(String str, String str2, int i, int i2, float f, int i3, int i4, int i5, String str3, int i6, List<Descriptor> list, String str4, List<Descriptor> list2) {
        String str5;
        int i7;
        String b = m22021b(str2, str4);
        if (b != null) {
            str5 = MimeTypes.f18389A.equals(b) ? m22014c(list2) : b;
            if (MimeTypes.m20246b(str5)) {
                return Format.m23774a(str, str2, str5, str4, i5, i, i2, f, (List<byte[]>) null, i6);
            }
            if (MimeTypes.m20248a(str5)) {
                return Format.m23773a(str, str2, str5, str4, i5, i3, i4, (List<byte[]>) null, i6, str3);
            }
            if (m22044a(str5)) {
                if (MimeTypes.f18411W.equals(str5)) {
                    i7 = m22036a(list);
                } else {
                    i7 = MimeTypes.f18412X.equals(str5) ? m22020b(list) : -1;
                }
                return Format.m23771a(str, str2, str5, str4, i5, i6, str3, i7);
            }
        } else {
            str5 = b;
        }
        return Format.m23768b(str, str2, str5, str4, i5, i6, str3);
    }

    /* renamed from: a */
    protected Representation m22048a(C2298a aVar, String str, String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<Descriptor> arrayList2) {
        Format format;
        Format format2 = aVar.f16013a;
        if (aVar.f16016d != null) {
            str2 = aVar.f16016d;
        }
        ArrayList<DrmInitData.SchemeData> arrayList3 = aVar.f16017e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            m22037a(arrayList3);
            format = format2.m23791a(new DrmInitData(str2, arrayList3));
        } else {
            format = format2;
        }
        ArrayList<Descriptor> arrayList4 = aVar.f16018f;
        arrayList4.addAll(arrayList2);
        return Representation.m21995a(str, aVar.f16019g, format, aVar.f16014b, aVar.f16015c, arrayList4);
    }

    /* renamed from: a */
    protected SegmentBase.C2306e m22031a(XmlPullParser xmlPullParser, SegmentBase.C2306e eVar) throws XmlPullParserException, IOException {
        long d = m22009d(xmlPullParser, "timescale", eVar != null ? eVar.f16054b : 1L);
        long j = 0;
        long d2 = m22009d(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.f16055c : 0L);
        long j2 = eVar != null ? eVar.f16064d : 0L;
        if (eVar != null) {
            j = eVar.f16065e;
        }
        RangedUri gVar = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] split = attributeValue.split("-");
            j2 = Long.parseLong(split[0]);
            j = (Long.parseLong(split[1]) - j2) + 1;
        }
        if (eVar != null) {
            gVar = eVar.f16053a;
        }
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m20311b(xmlPullParser, "Initialization")) {
                gVar = m22005h(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m20313a(xmlPullParser, "SegmentBase"));
        return m22047a(gVar, d, d2, j2, j);
    }

    /* renamed from: a */
    protected SegmentBase.C2306e m22047a(RangedUri gVar, long j, long j2, long j3, long j4) {
        return new SegmentBase.C2306e(gVar, j, j2, j3, j4);
    }

    /* renamed from: a */
    protected SegmentBase.C2303b m22033a(XmlPullParser xmlPullParser, SegmentBase.C2303b bVar) throws XmlPullParserException, IOException {
        long j = 1;
        long d = m22009d(xmlPullParser, "timescale", bVar != null ? bVar.f16054b : 1L);
        long d2 = m22009d(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.f16055c : 0L);
        long d3 = m22009d(xmlPullParser, "duration", bVar != null ? bVar.f16057e : C2061C.f13111b);
        if (bVar != null) {
            j = bVar.f16056d;
        }
        long d4 = m22009d(xmlPullParser, "startNumber", j);
        List<RangedUri> list = null;
        RangedUri gVar = null;
        List<SegmentBase.C2305d> list2 = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m20311b(xmlPullParser, "Initialization")) {
                gVar = m22005h(xmlPullParser);
            } else if (XmlPullParserUtil.m20311b(xmlPullParser, "SegmentTimeline")) {
                list2 = m22006g(xmlPullParser);
            } else if (XmlPullParserUtil.m20311b(xmlPullParser, "SegmentURL")) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(m22004i(xmlPullParser));
            }
        } while (!XmlPullParserUtil.m20313a(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (gVar == null) {
                gVar = bVar.f16053a;
            }
            if (list2 == null) {
                list2 = bVar.f16058f;
            }
            if (list == null) {
                list = bVar.f16059g;
            }
        } else {
            list = list;
            gVar = gVar;
            list2 = list2;
        }
        return m22045a(gVar, d, d2, d4, d3, list2, list);
    }

    /* renamed from: a */
    protected SegmentBase.C2303b m22045a(RangedUri gVar, long j, long j2, long j3, long j4, List<SegmentBase.C2305d> list, List<RangedUri> list2) {
        return new SegmentBase.C2303b(gVar, j, j2, j3, j4, list, list2);
    }

    /* renamed from: a */
    protected SegmentBase.C2304c m22032a(XmlPullParser xmlPullParser, SegmentBase.C2304c cVar) throws XmlPullParserException, IOException {
        long j = 1;
        long d = m22009d(xmlPullParser, "timescale", cVar != null ? cVar.f16054b : 1L);
        long d2 = m22009d(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.f16055c : 0L);
        long d3 = m22009d(xmlPullParser, "duration", cVar != null ? cVar.f16057e : C2061C.f13111b);
        if (cVar != null) {
            j = cVar.f16056d;
        }
        long d4 = m22009d(xmlPullParser, "startNumber", j);
        RangedUri gVar = null;
        UrlTemplate a = m22025a(xmlPullParser, "media", cVar != null ? cVar.f16061h : null);
        UrlTemplate a2 = m22025a(xmlPullParser, "initialization", cVar != null ? cVar.f16060g : null);
        List<SegmentBase.C2305d> list = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m20311b(xmlPullParser, "Initialization")) {
                gVar = m22005h(xmlPullParser);
            } else if (XmlPullParserUtil.m20311b(xmlPullParser, "SegmentTimeline")) {
                list = m22006g(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m20313a(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (gVar == null) {
                gVar = cVar.f16053a;
            }
            if (list == null) {
                list = cVar.f16058f;
            }
        } else {
            list = list;
            gVar = gVar;
        }
        return m22046a(gVar, d, d2, d4, d3, list, a2, a);
    }

    /* renamed from: a */
    protected SegmentBase.C2304c m22046a(RangedUri gVar, long j, long j2, long j3, long j4, List<SegmentBase.C2305d> list, UrlTemplate lVar, UrlTemplate lVar2) {
        return new SegmentBase.C2304c(gVar, j, j2, j3, j4, list, lVar, lVar2);
    }

    /* renamed from: f */
    protected EventStream m22007f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b = m22016b(xmlPullParser, "schemeIdUri", "");
        String b2 = m22016b(xmlPullParser, "value", "");
        long d = m22009d(xmlPullParser, "timescale", 1L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m20311b(xmlPullParser, "Event")) {
                arrayList.add(m22023a(xmlPullParser, b, b2, d, byteArrayOutputStream));
            }
        } while (!XmlPullParserUtil.m20313a(xmlPullParser, "EventStream"));
        long[] jArr = new long[arrayList.size()];
        EventMessage[] eventMessageArr = new EventMessage[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            EventMessage eventMessage = (EventMessage) arrayList.get(i);
            jArr[i] = eventMessage.f15413d;
            eventMessageArr[i] = eventMessage;
        }
        return m22038a(b, b2, d, jArr, eventMessageArr);
    }

    /* renamed from: a */
    protected EventStream m22038a(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        return new EventStream(str, str2, j, jArr, eventMessageArr);
    }

    /* renamed from: a */
    protected EventMessage m22023a(XmlPullParser xmlPullParser, String str, String str2, long j, ByteArrayOutputStream byteArrayOutputStream) throws IOException, XmlPullParserException {
        long d = m22009d(xmlPullParser, "id", 0L);
        long d2 = m22009d(xmlPullParser, "duration", C2061C.f13111b);
        long d3 = m22009d(xmlPullParser, "presentationTime", 0L);
        return m22039a(str, str2, d, C2493ab.m20331d(d2, 1000L, j), m22030a(xmlPullParser, byteArrayOutputStream), C2493ab.m20331d(d3, 1000000L, j));
    }

    /* renamed from: a */
    protected byte[] m22030a(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer newSerializer = Xml.newSerializer();
        newSerializer.setOutput(byteArrayOutputStream, null);
        xmlPullParser.nextToken();
        while (!XmlPullParserUtil.m20313a(xmlPullParser, "Event")) {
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
    protected EventMessage m22039a(String str, String str2, long j, long j2, byte[] bArr, long j3) {
        return new EventMessage(str, str2, j2, j, bArr, j3);
    }

    /* renamed from: g */
    protected List<SegmentBase.C2305d> m22006g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long j = 0;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m20311b(xmlPullParser, ExifInterface.f4741ef)) {
                j = m22009d(xmlPullParser, "t", j);
                long d = m22009d(xmlPullParser, "d", C2061C.f13111b);
                int a = m22028a(xmlPullParser, "r", 0) + 1;
                for (int i = 0; i < a; i++) {
                    arrayList.add(m22052a(j, d));
                    j += d;
                }
            }
        } while (!XmlPullParserUtil.m20313a(xmlPullParser, "SegmentTimeline"));
        return arrayList;
    }

    /* renamed from: a */
    protected SegmentBase.C2305d m22052a(long j, long j2) {
        return new SegmentBase.C2305d(j, j2);
    }

    /* renamed from: a */
    protected UrlTemplate m22025a(XmlPullParser xmlPullParser, String str, UrlTemplate lVar) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? UrlTemplate.m21977a(attributeValue) : lVar;
    }

    /* renamed from: h */
    protected RangedUri m22005h(XmlPullParser xmlPullParser) {
        return m22024a(xmlPullParser, "sourceURL", "range");
    }

    /* renamed from: i */
    protected RangedUri m22004i(XmlPullParser xmlPullParser) {
        return m22024a(xmlPullParser, "media", "mediaRange");
    }

    /* renamed from: a */
    protected RangedUri m22024a(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        long j2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            long parseLong = Long.parseLong(split[0]);
            if (split.length == 2) {
                j = (Long.parseLong(split[1]) - parseLong) + 1;
                j2 = parseLong;
            } else {
                j = -1;
                j2 = parseLong;
            }
        } else {
            j2 = 0;
            j = -1;
        }
        return m22043a(attributeValue, j2, j);
    }

    /* renamed from: a */
    protected RangedUri m22043a(String str, long j, long j2) {
        return new RangedUri(str, j, j2);
    }

    /* renamed from: j */
    protected int m22003j(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b = m22016b(xmlPullParser, "schemeIdUri", (String) null);
        int i = -1;
        if ("urn:mpeg:dash:23003:3:audio_channel_configuration:2011".equals(b)) {
            i = m22028a(xmlPullParser, "value", -1);
        } else if ("tag:dolby.com,2014:dash:audio_channel_configuration:2011".equals(b)) {
            i = m22002k(xmlPullParser);
        }
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.m20313a(xmlPullParser, "AudioChannelConfiguration"));
        return i;
    }

    /* renamed from: a */
    private static void m22037a(ArrayList<DrmInitData.SchemeData> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = arrayList.get(size);
            if (!schemeData.m23359a()) {
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    } else if (arrayList.get(i).m23358a(schemeData)) {
                        arrayList.remove(size);
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private static String m22021b(String str, String str2) {
        if (MimeTypes.m20248a(str)) {
            return MimeTypes.m20242f(str2);
        }
        if (MimeTypes.m20246b(str)) {
            return MimeTypes.m20243e(str2);
        }
        if (m22044a(str)) {
            return str;
        }
        if (!MimeTypes.f18405Q.equals(str)) {
            if (MimeTypes.f18419ad.equals(str) && str2 != null) {
                if (str2.contains("cea708")) {
                    return MimeTypes.f18412X;
                }
                if (str2.contains("eia608") || str2.contains("cea608")) {
                    return MimeTypes.f18411W;
                }
            }
            return null;
        } else if ("stpp".equals(str2)) {
            return MimeTypes.f18414Z;
        } else {
            if ("wvtt".equals(str2)) {
                return MimeTypes.f18417ab;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m22044a(String str) {
        return MimeTypes.m20245c(str) || MimeTypes.f18414Z.equals(str) || MimeTypes.f18417ab.equals(str) || MimeTypes.f18412X.equals(str) || MimeTypes.f18411W.equals(str);
    }

    /* renamed from: c */
    private static String m22015c(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        Assertions.m20400b(str.equals(str2));
        return str;
    }

    /* renamed from: a */
    private static int m22054a(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        Assertions.m20400b(i == i2);
        return i;
    }

    /* renamed from: b */
    protected static Descriptor m22018b(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String b = m22016b(xmlPullParser, "schemeIdUri", "");
        String b2 = m22016b(xmlPullParser, "value", (String) null);
        String b3 = m22016b(xmlPullParser, "id", (String) null);
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.m20313a(xmlPullParser, str));
        return new Descriptor(b, b2, b3);
    }

    /* renamed from: a */
    protected static int m22036a(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor dVar = list.get(i);
            if ("urn:scte:dash:cc:cea-608:2015".equals(dVar.f16020a) && dVar.f16021b != null) {
                Matcher matcher = f16009c.matcher(dVar.f16021b);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                Log.w(f16007a, "Unable to parse CEA-608 channel number from: " + dVar.f16021b);
            }
        }
        return -1;
    }

    /* renamed from: b */
    protected static int m22020b(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor dVar = list.get(i);
            if ("urn:scte:dash:cc:cea-708:2015".equals(dVar.f16020a) && dVar.f16021b != null) {
                Matcher matcher = f16010d.matcher(dVar.f16021b);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                Log.w(f16007a, "Unable to parse CEA-708 service block number from: " + dVar.f16021b);
            }
        }
        return -1;
    }

    /* renamed from: c */
    protected static String m22014c(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor dVar = list.get(i);
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(dVar.f16020a) && "ec+3".equals(dVar.f16021b)) {
                return MimeTypes.f18390B;
            }
        }
        return MimeTypes.f18389A;
    }

    /* renamed from: a */
    protected static float m22034a(XmlPullParser xmlPullParser, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f;
        }
        Matcher matcher = f16008b.matcher(attributeValue);
        if (!matcher.matches()) {
            return f;
        }
        int parseInt = Integer.parseInt(matcher.group(1));
        String group = matcher.group(2);
        return !TextUtils.isEmpty(group) ? parseInt / Integer.parseInt(group) : parseInt;
    }

    /* renamed from: b */
    protected static long m22017b(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : C2493ab.m20325f(attributeValue);
    }

    /* renamed from: c */
    protected static long m22011c(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : C2493ab.m20323g(attributeValue);
    }

    /* renamed from: c */
    protected static String m22012c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        xmlPullParser.next();
        return UriUtil.m20394b(str, xmlPullParser.getText());
    }

    /* renamed from: a */
    protected static int m22028a(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i : Integer.parseInt(attributeValue);
    }

    /* renamed from: d */
    protected static long m22009d(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Long.parseLong(attributeValue);
    }

    /* renamed from: b */
    protected static String m22016b(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d A[RETURN] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected static int m22002k(org.xmlpull.v1.XmlPullParser r5) {
        /*
            java.lang.String r0 = "value"
            r1 = 0
            java.lang.String r5 = r5.getAttributeValue(r1, r0)
            java.lang.String r5 = com.google.android.exoplayer2.util.C2493ab.m20329d(r5)
            r0 = -1
            if (r5 != 0) goto L_0x000f
            return r0
        L_0x000f:
            int r1 = r5.hashCode()
            r2 = 1596796(0x185d7c, float:2.237588E-39)
            r3 = 2
            r4 = 1
            if (r1 == r2) goto L_0x0048
            r2 = 2937391(0x2cd22f, float:4.116161E-39)
            if (r1 == r2) goto L_0x003e
            r2 = 3094035(0x2f3613, float:4.335666E-39)
            if (r1 == r2) goto L_0x0034
            r2 = 3133436(0x2fcffc, float:4.390879E-39)
            if (r1 == r2) goto L_0x002a
            goto L_0x0052
        L_0x002a:
            java.lang.String r1 = "fa01"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L_0x0052
            r5 = 3
            goto L_0x0053
        L_0x0034:
            java.lang.String r1 = "f801"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L_0x0052
            r5 = 2
            goto L_0x0053
        L_0x003e:
            java.lang.String r1 = "a000"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L_0x0052
            r5 = 1
            goto L_0x0053
        L_0x0048:
            java.lang.String r1 = "4000"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L_0x0052
            r5 = 0
            goto L_0x0053
        L_0x0052:
            r5 = -1
        L_0x0053:
            switch(r5) {
                case 0: goto L_0x005d;
                case 1: goto L_0x005c;
                case 2: goto L_0x005a;
                case 3: goto L_0x0057;
                default: goto L_0x0056;
            }
        L_0x0056:
            return r0
        L_0x0057:
            r5 = 8
            return r5
        L_0x005a:
            r5 = 6
            return r5
        L_0x005c:
            return r3
        L_0x005d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.p170a.DashManifestParser.m22002k(org.xmlpull.v1.XmlPullParser):int");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: DashManifestParser.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.c$a */
    /* loaded from: classes.dex */
    public static final class C2298a {

        /* renamed from: a */
        public final Format f16013a;

        /* renamed from: b */
        public final String f16014b;

        /* renamed from: c */
        public final SegmentBase f16015c;

        /* renamed from: d */
        public final String f16016d;

        /* renamed from: e */
        public final ArrayList<DrmInitData.SchemeData> f16017e;

        /* renamed from: f */
        public final ArrayList<Descriptor> f16018f;

        /* renamed from: g */
        public final long f16019g;

        public C2298a(Format format, String str, SegmentBase jVar, String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<Descriptor> arrayList2, long j) {
            this.f16013a = format;
            this.f16014b = str;
            this.f16015c = jVar;
            this.f16016d = str2;
            this.f16017e = arrayList;
            this.f16018f = arrayList2;
            this.f16019g = j;
        }
    }
}
