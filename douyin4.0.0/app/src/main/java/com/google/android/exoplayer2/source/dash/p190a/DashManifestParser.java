package com.google.android.exoplayer2.source.dash.p190a;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.Xml;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.source.dash.p190a.SegmentBase;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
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
public class DashManifestParser extends DefaultHandler implements ParsingLoadable.AbstractC2853a<DashManifest> {

    /* renamed from: a */
    private static final String f18033a = "MpdParser";

    /* renamed from: b */
    private static final Pattern f18034b = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* renamed from: c */
    private static final Pattern f18035c = Pattern.compile("CC([1-4])=.*");

    /* renamed from: d */
    private static final Pattern f18036d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: e */
    private final String f18037e;

    /* renamed from: f */
    private final XmlPullParserFactory f18038f;

    /* renamed from: e */
    protected void m24593e(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
    }

    public DashManifestParser() {
        this(null);
    }

    public DashManifestParser(String str) {
        this.f18037e = str;
        try {
            this.f18038f = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: a */
    public DashManifest mo23016b(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser newPullParser = this.f18038f.newPullParser();
            newPullParser.setInput(inputStream, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return m24614a(newPullParser, uri.toString());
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
    protected com.google.android.exoplayer2.source.dash.p190a.DashManifest m24614a(org.xmlpull.v1.XmlPullParser r34, java.lang.String r35) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.p190a.DashManifestParser.m24614a(org.xmlpull.v1.XmlPullParser, java.lang.String):com.google.android.exoplayer2.source.dash.a.b");
    }

    /* renamed from: a */
    protected DashManifest m24636a(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, UtcTimingElement mVar, Uri uri, List<Period> list) {
        return new DashManifest(j, j2, j3, z, j4, j5, j6, j7, mVar, uri, list);
    }

    /* renamed from: a */
    protected UtcTimingElement m24620a(XmlPullParser xmlPullParser) {
        return m24626a(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    /* renamed from: a */
    protected UtcTimingElement m24626a(String str, String str2) {
        return new UtcTimingElement(str, str2);
    }

    /* renamed from: a */
    protected Pair<Period, Long> m24612a(XmlPullParser xmlPullParser, String str, long j) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        long b = m24602b(xmlPullParser, TtmlNode.f19458L, j);
        long b2 = m24602b(xmlPullParser, "duration", (long) C2423C.f15137b);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = false;
        SegmentBase jVar = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m22896b(xmlPullParser, "BaseURL")) {
                if (!z) {
                    str = m24597c(xmlPullParser, str);
                    z = true;
                }
            } else if (XmlPullParserUtil.m22896b(xmlPullParser, "AdaptationSet")) {
                arrayList.add(m24611a(xmlPullParser, str, jVar));
            } else if (XmlPullParserUtil.m22896b(xmlPullParser, "EventStream")) {
                arrayList2.add(m24592f(xmlPullParser));
            } else if (XmlPullParserUtil.m22896b(xmlPullParser, "SegmentBase")) {
                jVar = m24616a(xmlPullParser, (SegmentBase.C2668e) null);
            } else if (XmlPullParserUtil.m22896b(xmlPullParser, "SegmentList")) {
                jVar = m24618a(xmlPullParser, (SegmentBase.C2665b) null);
            } else if (XmlPullParserUtil.m22896b(xmlPullParser, "SegmentTemplate")) {
                jVar = m24617a(xmlPullParser, (SegmentBase.C2666c) null);
            }
        } while (!XmlPullParserUtil.m22898a(xmlPullParser, "Period"));
        return Pair.create(m24627a(attributeValue, b, arrayList, arrayList2), Long.valueOf(b2));
    }

    /* renamed from: a */
    protected Period m24627a(String str, long j, List<AdaptationSet> list, List<EventStream> list2) {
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
    protected com.google.android.exoplayer2.source.dash.p190a.AdaptationSet m24611a(org.xmlpull.v1.XmlPullParser r38, java.lang.String r39, com.google.android.exoplayer2.source.dash.p190a.SegmentBase r40) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.p190a.DashManifestParser.m24611a(org.xmlpull.v1.XmlPullParser, java.lang.String, com.google.android.exoplayer2.source.dash.a.j):com.google.android.exoplayer2.source.dash.a.a");
    }

    /* renamed from: a */
    protected AdaptationSet m24638a(int i, int i2, List<Representation> list, List<Descriptor> list2, List<Descriptor> list3) {
        return new AdaptationSet(i, i2, list, list2, list3);
    }

    /* renamed from: b */
    protected int m24604b(XmlPullParser xmlPullParser) {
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

    /* renamed from: a */
    protected int m24634a(Format format) {
        String str = format.f15213h;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (MimeTypes.m22831b(str)) {
            return 2;
        }
        if (MimeTypes.m22833a(str)) {
            return 1;
        }
        return m24629a(str) ? 3 : -1;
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
    protected android.util.Pair<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData.SchemeData> m24598c(org.xmlpull.v1.XmlPullParser r17) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.p190a.DashManifestParser.m24598c(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    /* renamed from: d */
    protected int m24595d(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b = m24601b(xmlPullParser, "schemeIdUri", (String) null);
        String b2 = m24601b(xmlPullParser, "value", (String) null);
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.m22898a(xmlPullParser, "Role"));
        return (!"urn:mpeg:dash:role:2011".equals(b) || !"main".equals(b2)) ? 0 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x016f A[LOOP:0: B:3:0x0058->B:44:0x016f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0134 A[EDGE_INSN: B:45:0x0134->B:38:0x0134 ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.google.android.exoplayer2.source.dash.p190a.DashManifestParser.C2660a m24607a(org.xmlpull.v1.XmlPullParser r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, int r26, int r27, float r28, int r29, int r30, java.lang.String r31, int r32, java.util.List<com.google.android.exoplayer2.source.dash.p190a.Descriptor> r33, com.google.android.exoplayer2.source.dash.p190a.SegmentBase r34) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.p190a.DashManifestParser.m24607a(org.xmlpull.v1.XmlPullParser, java.lang.String, java.lang.String, java.lang.String, int, int, float, int, int, java.lang.String, int, java.util.List, com.google.android.exoplayer2.source.dash.a.j):com.google.android.exoplayer2.source.dash.a.c$a");
    }

    /* renamed from: a */
    protected Format m24625a(String str, String str2, int i, int i2, float f, int i3, int i4, int i5, String str3, int i6, List<Descriptor> list, String str4, List<Descriptor> list2) {
        String str5;
        int i7;
        String b = m24606b(str2, str4);
        if (b != null) {
            str5 = MimeTypes.f20415A.equals(b) ? m24599c(list2) : b;
            if (MimeTypes.m22831b(str5)) {
                return Format.m26359a(str, str2, str5, str4, i5, i, i2, f, (List<byte[]>) null, i6);
            }
            if (MimeTypes.m22833a(str5)) {
                return Format.m26358a(str, str2, str5, str4, i5, i3, i4, (List<byte[]>) null, i6, str3);
            }
            if (m24629a(str5)) {
                if (MimeTypes.f20437W.equals(str5)) {
                    i7 = m24621a(list);
                } else {
                    i7 = MimeTypes.f20438X.equals(str5) ? m24605b(list) : -1;
                }
                return Format.m26356a(str, str2, str5, str4, i5, i6, str3, i7);
            }
        } else {
            str5 = b;
        }
        return Format.m26353b(str, str2, str5, str4, i5, i6, str3);
    }

    /* renamed from: a */
    protected Representation m24633a(C2660a aVar, String str, String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<Descriptor> arrayList2) {
        Format format;
        Format format2 = aVar.f18039a;
        if (aVar.f18042d != null) {
            str2 = aVar.f18042d;
        }
        ArrayList<DrmInitData.SchemeData> arrayList3 = aVar.f18043e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            m24622a(arrayList3);
            format = format2.m26376a(new DrmInitData(str2, arrayList3));
        } else {
            format = format2;
        }
        ArrayList<Descriptor> arrayList4 = aVar.f18044f;
        arrayList4.addAll(arrayList2);
        return Representation.m24580a(str, aVar.f18045g, format, aVar.f18040b, aVar.f18041c, arrayList4);
    }

    /* renamed from: a */
    protected SegmentBase.C2668e m24616a(XmlPullParser xmlPullParser, SegmentBase.C2668e eVar) throws XmlPullParserException, IOException {
        long d = m24594d(xmlPullParser, "timescale", eVar != null ? eVar.f18080b : 1L);
        long j = 0;
        long d2 = m24594d(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.f18081c : 0L);
        long j2 = eVar != null ? eVar.f18090d : 0L;
        if (eVar != null) {
            j = eVar.f18091e;
        }
        RangedUri gVar = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] split = attributeValue.split("-");
            j2 = Long.parseLong(split[0]);
            j = (Long.parseLong(split[1]) - j2) + 1;
        }
        if (eVar != null) {
            gVar = eVar.f18079a;
        }
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m22896b(xmlPullParser, "Initialization")) {
                gVar = m24590h(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m22898a(xmlPullParser, "SegmentBase"));
        return m24632a(gVar, d, d2, j2, j);
    }

    /* renamed from: a */
    protected SegmentBase.C2668e m24632a(RangedUri gVar, long j, long j2, long j3, long j4) {
        return new SegmentBase.C2668e(gVar, j, j2, j3, j4);
    }

    /* renamed from: a */
    protected SegmentBase.C2665b m24618a(XmlPullParser xmlPullParser, SegmentBase.C2665b bVar) throws XmlPullParserException, IOException {
        long j = 1;
        long d = m24594d(xmlPullParser, "timescale", bVar != null ? bVar.f18080b : 1L);
        long d2 = m24594d(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.f18081c : 0L);
        long d3 = m24594d(xmlPullParser, "duration", bVar != null ? bVar.f18083e : C2423C.f15137b);
        if (bVar != null) {
            j = bVar.f18082d;
        }
        long d4 = m24594d(xmlPullParser, "startNumber", j);
        List<RangedUri> list = null;
        RangedUri gVar = null;
        List<SegmentBase.C2667d> list2 = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m22896b(xmlPullParser, "Initialization")) {
                gVar = m24590h(xmlPullParser);
            } else if (XmlPullParserUtil.m22896b(xmlPullParser, "SegmentTimeline")) {
                list2 = m24591g(xmlPullParser);
            } else if (XmlPullParserUtil.m22896b(xmlPullParser, "SegmentURL")) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(m24589i(xmlPullParser));
            }
        } while (!XmlPullParserUtil.m22898a(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (gVar == null) {
                gVar = bVar.f18079a;
            }
            if (list2 == null) {
                list2 = bVar.f18084f;
            }
            if (list == null) {
                list = bVar.f18085g;
            }
        } else {
            list = list;
            gVar = gVar;
            list2 = list2;
        }
        return m24630a(gVar, d, d2, d4, d3, list2, list);
    }

    /* renamed from: a */
    protected SegmentBase.C2665b m24630a(RangedUri gVar, long j, long j2, long j3, long j4, List<SegmentBase.C2667d> list, List<RangedUri> list2) {
        return new SegmentBase.C2665b(gVar, j, j2, j3, j4, list, list2);
    }

    /* renamed from: a */
    protected SegmentBase.C2666c m24617a(XmlPullParser xmlPullParser, SegmentBase.C2666c cVar) throws XmlPullParserException, IOException {
        long j = 1;
        long d = m24594d(xmlPullParser, "timescale", cVar != null ? cVar.f18080b : 1L);
        long d2 = m24594d(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.f18081c : 0L);
        long d3 = m24594d(xmlPullParser, "duration", cVar != null ? cVar.f18083e : C2423C.f15137b);
        if (cVar != null) {
            j = cVar.f18082d;
        }
        long d4 = m24594d(xmlPullParser, "startNumber", j);
        RangedUri gVar = null;
        UrlTemplate a = m24610a(xmlPullParser, "media", cVar != null ? cVar.f18087h : null);
        UrlTemplate a2 = m24610a(xmlPullParser, "initialization", cVar != null ? cVar.f18086g : null);
        List<SegmentBase.C2667d> list = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m22896b(xmlPullParser, "Initialization")) {
                gVar = m24590h(xmlPullParser);
            } else if (XmlPullParserUtil.m22896b(xmlPullParser, "SegmentTimeline")) {
                list = m24591g(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m22898a(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (gVar == null) {
                gVar = cVar.f18079a;
            }
            if (list == null) {
                list = cVar.f18084f;
            }
        } else {
            list = list;
            gVar = gVar;
        }
        return m24631a(gVar, d, d2, d4, d3, list, a2, a);
    }

    /* renamed from: a */
    protected SegmentBase.C2666c m24631a(RangedUri gVar, long j, long j2, long j3, long j4, List<SegmentBase.C2667d> list, UrlTemplate lVar, UrlTemplate lVar2) {
        return new SegmentBase.C2666c(gVar, j, j2, j3, j4, list, lVar, lVar2);
    }

    /* renamed from: f */
    protected EventStream m24592f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b = m24601b(xmlPullParser, "schemeIdUri", "");
        String b2 = m24601b(xmlPullParser, "value", "");
        long d = m24594d(xmlPullParser, "timescale", 1L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m22896b(xmlPullParser, "Event")) {
                arrayList.add(m24608a(xmlPullParser, b, b2, d, byteArrayOutputStream));
            }
        } while (!XmlPullParserUtil.m22898a(xmlPullParser, "EventStream"));
        long[] jArr = new long[arrayList.size()];
        EventMessage[] eventMessageArr = new EventMessage[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            EventMessage eventMessage = (EventMessage) arrayList.get(i);
            jArr[i] = eventMessage.f17439d;
            eventMessageArr[i] = eventMessage;
        }
        return m24623a(b, b2, d, jArr, eventMessageArr);
    }

    /* renamed from: a */
    protected EventStream m24623a(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        return new EventStream(str, str2, j, jArr, eventMessageArr);
    }

    /* renamed from: a */
    protected EventMessage m24608a(XmlPullParser xmlPullParser, String str, String str2, long j, ByteArrayOutputStream byteArrayOutputStream) throws IOException, XmlPullParserException {
        long d = m24594d(xmlPullParser, "id", 0L);
        long d2 = m24594d(xmlPullParser, "duration", C2423C.f15137b);
        long d3 = m24594d(xmlPullParser, "presentationTime", 0L);
        return m24624a(str, str2, d, C2855ab.m22916d(d2, 1000L, j), m24615a(xmlPullParser, byteArrayOutputStream), C2855ab.m22916d(d3, 1000000L, j));
    }

    /* renamed from: a */
    protected byte[] m24615a(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer newSerializer = Xml.newSerializer();
        newSerializer.setOutput(byteArrayOutputStream, null);
        xmlPullParser.nextToken();
        while (!XmlPullParserUtil.m22898a(xmlPullParser, "Event")) {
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
    protected EventMessage m24624a(String str, String str2, long j, long j2, byte[] bArr, long j3) {
        return new EventMessage(str, str2, j2, j, bArr, j3);
    }

    /* renamed from: g */
    protected List<SegmentBase.C2667d> m24591g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long j = 0;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m22896b(xmlPullParser, ExifInterface.f6152el)) {
                j = m24594d(xmlPullParser, "t", j);
                long d = m24594d(xmlPullParser, "d", C2423C.f15137b);
                int a = m24613a(xmlPullParser, "r", 0) + 1;
                for (int i = 0; i < a; i++) {
                    arrayList.add(m24637a(j, d));
                    j += d;
                }
            }
        } while (!XmlPullParserUtil.m22898a(xmlPullParser, "SegmentTimeline"));
        return arrayList;
    }

    /* renamed from: a */
    protected SegmentBase.C2667d m24637a(long j, long j2) {
        return new SegmentBase.C2667d(j, j2);
    }

    /* renamed from: a */
    protected UrlTemplate m24610a(XmlPullParser xmlPullParser, String str, UrlTemplate lVar) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? UrlTemplate.m24562a(attributeValue) : lVar;
    }

    /* renamed from: h */
    protected RangedUri m24590h(XmlPullParser xmlPullParser) {
        return m24609a(xmlPullParser, "sourceURL", "range");
    }

    /* renamed from: i */
    protected RangedUri m24589i(XmlPullParser xmlPullParser) {
        return m24609a(xmlPullParser, "media", "mediaRange");
    }

    /* renamed from: a */
    protected RangedUri m24609a(XmlPullParser xmlPullParser, String str, String str2) {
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
        return m24628a(attributeValue, j2, j);
    }

    /* renamed from: a */
    protected RangedUri m24628a(String str, long j, long j2) {
        return new RangedUri(str, j, j2);
    }

    /* renamed from: j */
    protected int m24588j(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b = m24601b(xmlPullParser, "schemeIdUri", (String) null);
        int i = -1;
        if ("urn:mpeg:dash:23003:3:audio_channel_configuration:2011".equals(b)) {
            i = m24613a(xmlPullParser, "value", -1);
        } else if ("tag:dolby.com,2014:dash:audio_channel_configuration:2011".equals(b)) {
            i = m24587k(xmlPullParser);
        }
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.m22898a(xmlPullParser, "AudioChannelConfiguration"));
        return i;
    }

    /* renamed from: a */
    private static void m24622a(ArrayList<DrmInitData.SchemeData> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = arrayList.get(size);
            if (!schemeData.m25944a()) {
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    } else if (arrayList.get(i).m25943a(schemeData)) {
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
    private static String m24606b(String str, String str2) {
        if (MimeTypes.m22833a(str)) {
            return MimeTypes.m22827f(str2);
        }
        if (MimeTypes.m22831b(str)) {
            return MimeTypes.m22828e(str2);
        }
        if (m24629a(str)) {
            return str;
        }
        if (!MimeTypes.f20431Q.equals(str)) {
            if (MimeTypes.f20445ad.equals(str) && str2 != null) {
                if (str2.contains("cea708")) {
                    return MimeTypes.f20438X;
                }
                if (str2.contains("eia608") || str2.contains("cea608")) {
                    return MimeTypes.f20437W;
                }
            }
            return null;
        } else if ("stpp".equals(str2)) {
            return MimeTypes.f20440Z;
        } else {
            if ("wvtt".equals(str2)) {
                return MimeTypes.f20443ab;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m24629a(String str) {
        return MimeTypes.m22830c(str) || MimeTypes.f20440Z.equals(str) || MimeTypes.f20443ab.equals(str) || MimeTypes.f20438X.equals(str) || MimeTypes.f20437W.equals(str);
    }

    /* renamed from: c */
    private static String m24600c(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        Assertions.m22985b(str.equals(str2));
        return str;
    }

    /* renamed from: a */
    private static int m24639a(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        Assertions.m22985b(i == i2);
        return i;
    }

    /* renamed from: b */
    protected static Descriptor m24603b(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String b = m24601b(xmlPullParser, "schemeIdUri", "");
        String b2 = m24601b(xmlPullParser, "value", (String) null);
        String b3 = m24601b(xmlPullParser, "id", (String) null);
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.m22898a(xmlPullParser, str));
        return new Descriptor(b, b2, b3);
    }

    /* renamed from: a */
    protected static int m24621a(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor dVar = list.get(i);
            if ("urn:scte:dash:cc:cea-608:2015".equals(dVar.f18046a) && dVar.f18047b != null) {
                Matcher matcher = f18035c.matcher(dVar.f18047b);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                Log.w(f18033a, "Unable to parse CEA-608 channel number from: " + dVar.f18047b);
            }
        }
        return -1;
    }

    /* renamed from: b */
    protected static int m24605b(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor dVar = list.get(i);
            if ("urn:scte:dash:cc:cea-708:2015".equals(dVar.f18046a) && dVar.f18047b != null) {
                Matcher matcher = f18036d.matcher(dVar.f18047b);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                Log.w(f18033a, "Unable to parse CEA-708 service block number from: " + dVar.f18047b);
            }
        }
        return -1;
    }

    /* renamed from: c */
    protected static String m24599c(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor dVar = list.get(i);
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(dVar.f18046a) && "ec+3".equals(dVar.f18047b)) {
                return MimeTypes.f20416B;
            }
        }
        return MimeTypes.f20415A;
    }

    /* renamed from: a */
    protected static float m24619a(XmlPullParser xmlPullParser, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f;
        }
        Matcher matcher = f18034b.matcher(attributeValue);
        if (!matcher.matches()) {
            return f;
        }
        int parseInt = Integer.parseInt(matcher.group(1));
        String group = matcher.group(2);
        return !TextUtils.isEmpty(group) ? parseInt / Integer.parseInt(group) : parseInt;
    }

    /* renamed from: b */
    protected static long m24602b(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : C2855ab.m22910f(attributeValue);
    }

    /* renamed from: c */
    protected static long m24596c(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : C2855ab.m22908g(attributeValue);
    }

    /* renamed from: c */
    protected static String m24597c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        xmlPullParser.next();
        return UriUtil.m22979b(str, xmlPullParser.getText());
    }

    /* renamed from: a */
    protected static int m24613a(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i : Integer.parseInt(attributeValue);
    }

    /* renamed from: d */
    protected static long m24594d(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Long.parseLong(attributeValue);
    }

    /* renamed from: b */
    protected static String m24601b(XmlPullParser xmlPullParser, String str, String str2) {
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
    protected static int m24587k(org.xmlpull.v1.XmlPullParser r5) {
        /*
            java.lang.String r0 = "value"
            r1 = 0
            java.lang.String r5 = r5.getAttributeValue(r1, r0)
            java.lang.String r5 = com.google.android.exoplayer2.util.C2855ab.m22914d(r5)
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.p190a.DashManifestParser.m24587k(org.xmlpull.v1.XmlPullParser):int");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: DashManifestParser.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.c$a */
    /* loaded from: classes.dex */
    public static final class C2660a {

        /* renamed from: a */
        public final Format f18039a;

        /* renamed from: b */
        public final String f18040b;

        /* renamed from: c */
        public final SegmentBase f18041c;

        /* renamed from: d */
        public final String f18042d;

        /* renamed from: e */
        public final ArrayList<DrmInitData.SchemeData> f18043e;

        /* renamed from: f */
        public final ArrayList<Descriptor> f18044f;

        /* renamed from: g */
        public final long f18045g;

        public C2660a(Format format, String str, SegmentBase jVar, String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<Descriptor> arrayList2, long j) {
            this.f18039a = format;
            this.f18040b = str;
            this.f18041c = jVar;
            this.f18042d = str2;
            this.f18043e = arrayList;
            this.f18044f = arrayList2;
            this.f18045g = j;
        }
    }
}
