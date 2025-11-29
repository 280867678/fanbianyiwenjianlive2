package com.google.android.exoplayer2.source.dash.p205a;

import android.net.Uri;
import android.support.p014f.C0460a;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.Xml;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.source.dash.p205a.AbstractC6419j;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.android.exoplayer2.upstream.C6800t;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6811ac;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6814ae;
import com.google.android.exoplayer2.util.C6828n;
import com.p137d.p138a.p141c.C4338b;
import com.p137d.p138a.p141c.C4341e;
import com.umeng.socialize.p418c.C16310c;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.aspectj.lang.AbstractC20324c;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* renamed from: com.google.android.exoplayer2.source.dash.a.c */
/* loaded from: classes4.dex */
public class C6408c extends DefaultHandler implements C6800t.AbstractC6801a<C6407b> {

    /* renamed from: a */
    private static final String f20126a = "MpdParser";

    /* renamed from: b */
    private static final Pattern f20127b = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* renamed from: c */
    private static final Pattern f20128c = Pattern.compile("CC([1-4])=.*");

    /* renamed from: d */
    private static final Pattern f20129d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: e */
    private final String f20130e;

    /* renamed from: f */
    private final XmlPullParserFactory f20131f;

    /* renamed from: e */
    protected void m49455e(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
    }

    public C6408c() {
        this(null);
    }

    public C6408c(String str) {
        this.f20130e = str;
        try {
            this.f20131f = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: a */
    public C6407b mo47853b(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser newPullParser = this.f20131f.newPullParser();
            newPullParser.setInput(inputStream, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return m49476a(newPullParser, uri.toString());
            }
            throw new ParserException("inputStream does not contain a valid media presentation description");
        } catch (XmlPullParserException e) {
            throw new ParserException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0164 A[LOOP:0: B:22:0x006a->B:65:0x0164, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0123 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.google.android.exoplayer2.source.dash.p205a.C6407b m49476a(org.xmlpull.v1.XmlPullParser r32, java.lang.String r33) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.p205a.C6408c.m49476a(org.xmlpull.v1.XmlPullParser, java.lang.String):com.google.android.exoplayer2.source.dash.a.b");
    }

    /* renamed from: a */
    protected C6407b m49498a(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, C6427m mVar, Uri uri, List<C6412f> list) {
        return new C6407b(j, j2, j3, z, j4, j5, j6, j7, mVar, uri, list);
    }

    /* renamed from: a */
    protected C6427m m49482a(XmlPullParser xmlPullParser) {
        return m49488a(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    /* renamed from: a */
    protected C6427m m49488a(String str, String str2) {
        return new C6427m(str, str2);
    }

    /* renamed from: a */
    protected Pair<C6412f, Long> m49474a(XmlPullParser xmlPullParser, String str, long j) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        long b = m49464b(xmlPullParser, C6639b.f21503L, j);
        long b2 = m49464b(xmlPullParser, "duration", (long) C6011c.f17743b);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = false;
        AbstractC6419j jVar = null;
        do {
            xmlPullParser.next();
            if (C6814ae.m47719b(xmlPullParser, "BaseURL")) {
                if (!z) {
                    str = m49459c(xmlPullParser, str);
                    z = true;
                }
            } else if (C6814ae.m47719b(xmlPullParser, "AdaptationSet")) {
                arrayList.add(m49473a(xmlPullParser, str, jVar));
            } else if (C6814ae.m47719b(xmlPullParser, "EventStream")) {
                arrayList2.add(m49454f(xmlPullParser));
            } else if (C6814ae.m47719b(xmlPullParser, "SegmentBase")) {
                jVar = m49478a(xmlPullParser, (AbstractC6419j.C6424e) null);
            } else if (C6814ae.m47719b(xmlPullParser, "SegmentList")) {
                jVar = m49480a(xmlPullParser, (AbstractC6419j.C6421b) null);
            } else if (C6814ae.m47719b(xmlPullParser, "SegmentTemplate")) {
                jVar = m49479a(xmlPullParser, (AbstractC6419j.C6422c) null);
            }
        } while (!C6814ae.m47721a(xmlPullParser, "Period"));
        return Pair.create(m49489a(attributeValue, b, arrayList, arrayList2), Long.valueOf(b2));
    }

    /* renamed from: a */
    protected C6412f m49489a(String str, long j, List<C6406a> list, List<C6411e> list2) {
        return new C6412f(str, j, list, list2);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0236 A[LOOP:0: B:3:0x0063->B:61:0x0236, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01fd A[EDGE_INSN: B:62:0x01fd->B:55:0x01fd ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.lang.Object] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.google.android.exoplayer2.source.dash.p205a.C6406a m49473a(org.xmlpull.v1.XmlPullParser r39, java.lang.String r40, com.google.android.exoplayer2.source.dash.p205a.AbstractC6419j r41) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 584
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.p205a.C6408c.m49473a(org.xmlpull.v1.XmlPullParser, java.lang.String, com.google.android.exoplayer2.source.dash.a.j):com.google.android.exoplayer2.source.dash.a.a");
    }

    /* renamed from: a */
    protected C6406a m49500a(int i, int i2, List<AbstractC6414h> list, List<C6410d> list2, List<C6410d> list3) {
        return new C6406a(i, i2, list, list2, list3);
    }

    /* renamed from: b */
    protected int m49466b(XmlPullParser xmlPullParser) {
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
    protected int m49496a(Format format) {
        String str = format.f17199h;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (C6828n.m47654b(str)) {
            return 2;
        }
        if (C6828n.m47656a(str)) {
            return 1;
        }
        return m49491a(str) ? 3 : -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0139 A[LOOP:1: B:37:0x009d->B:74:0x0139, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0128 A[EDGE_INSN: B:76:0x0128->B:69:0x0128 ?: BREAK  , SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected android.util.Pair<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData.SchemeData> m49460c(org.xmlpull.v1.XmlPullParser r17) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.p205a.C6408c.m49460c(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    /* renamed from: d */
    protected int m49457d(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b = m49463b(xmlPullParser, "schemeIdUri", (String) null);
        String b2 = m49463b(xmlPullParser, "value", (String) null);
        do {
            xmlPullParser.next();
        } while (!C6814ae.m47721a(xmlPullParser, "Role"));
        return (!"urn:mpeg:dash:role:2011".equals(b) || !"main".equals(b2)) ? 0 : 1;
    }

    /* renamed from: a */
    protected C6409a m49469a(XmlPullParser xmlPullParser, String str, String str2, String str3, int i, int i2, float f, int i3, int i4, String str4, int i5, List<C6410d> list, AbstractC6419j jVar) throws XmlPullParserException, IOException {
        String str5;
        String str6;
        String str7;
        int i6;
        AbstractC6419j jVar2;
        String str8;
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        int a = m49475a(xmlPullParser, "bandwidth", -1);
        String b = m49463b(xmlPullParser, "mimeType", str2);
        String b2 = m49463b(xmlPullParser, "codecs", str3);
        int a2 = m49475a(xmlPullParser, "width", i);
        int a3 = m49475a(xmlPullParser, "height", i2);
        float a4 = m49481a(xmlPullParser, f);
        int a5 = m49475a(xmlPullParser, "audioSamplingRate", i4);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        boolean z = false;
        int i7 = i3;
        AbstractC6419j jVar3 = jVar;
        String str9 = null;
        String str10 = str;
        while (true) {
            xmlPullParser.next();
            str5 = b2;
            if (C6814ae.m47719b(xmlPullParser, "BaseURL")) {
                if (!z) {
                    str10 = m49459c(xmlPullParser, str10);
                    z = true;
                    i6 = i7;
                    str6 = str9;
                    str7 = str10;
                } else {
                    str8 = str10;
                    i6 = i7;
                    str6 = str9;
                    str7 = str8;
                }
            } else if (C6814ae.m47719b(xmlPullParser, "AudioChannelConfiguration")) {
                i6 = m49450j(xmlPullParser);
                str7 = str10;
                str6 = str9;
            } else {
                if (C6814ae.m47719b(xmlPullParser, "SegmentBase")) {
                    jVar3 = m49478a(xmlPullParser, (AbstractC6419j.C6424e) jVar3);
                } else if (C6814ae.m47719b(xmlPullParser, "SegmentList")) {
                    jVar3 = m49480a(xmlPullParser, (AbstractC6419j.C6421b) jVar3);
                } else if (C6814ae.m47719b(xmlPullParser, "SegmentTemplate")) {
                    jVar3 = m49479a(xmlPullParser, (AbstractC6419j.C6422c) jVar3);
                } else {
                    if (C6814ae.m47719b(xmlPullParser, "ContentProtection")) {
                        Pair<String, DrmInitData.SchemeData> c = m49460c(xmlPullParser);
                        str8 = str10;
                        if (c.first != null) {
                            str9 = (String) c.first;
                        }
                        if (c.second != null) {
                            arrayList.add(c.second);
                        }
                    } else {
                        str8 = str10;
                        if (C6814ae.m47719b(xmlPullParser, "InbandEventStream")) {
                            arrayList2.add(m49465b(xmlPullParser, "InbandEventStream"));
                        } else if (C6814ae.m47719b(xmlPullParser, "SupplementalProperty")) {
                            arrayList3.add(m49465b(xmlPullParser, "SupplementalProperty"));
                        }
                    }
                    i6 = i7;
                    str6 = str9;
                    str7 = str8;
                }
                i6 = i7;
                str6 = str9;
                str7 = str10;
            }
            jVar2 = jVar3;
            if (C6814ae.m47721a(xmlPullParser, "Representation")) {
                break;
            }
            str10 = str7;
            jVar3 = jVar2;
            str9 = str6;
            i7 = i6;
            b2 = str5;
        }
        return new C6409a(m49487a(attributeValue, b, a2, a3, a4, i6, a5, a, str4, i5, list, str5, arrayList3), str7, jVar2 != null ? jVar2 : new AbstractC6419j.C6424e(), str6, arrayList, arrayList2, -1L);
    }

    /* renamed from: a */
    protected Format m49487a(String str, String str2, int i, int i2, float f, int i3, int i4, int i5, String str3, int i6, List<C6410d> list, String str4, List<C6410d> list2) {
        String str5;
        int i7;
        int b;
        String b2 = m49468b(str2, str4);
        if (b2 != null) {
            if (C6828n.f22534A.equals(b2)) {
                b2 = m49461c(list2);
            }
            str5 = b2;
            if (C6828n.m47654b(str5)) {
                return Format.m51124a(str, str2, str5, str4, i5, i, i2, f, (List<byte[]>) null, i6);
            }
            if (C6828n.m47656a(str5)) {
                return Format.m51123a(str, str2, str5, str4, i5, i3, i4, (List<byte[]>) null, i6, str3);
            }
            if (m49491a(str5)) {
                if (C6828n.f22556W.equals(str5)) {
                    b = m49483a(list);
                } else if (C6828n.f22557X.equals(str5)) {
                    b = m49467b(list);
                } else {
                    i7 = -1;
                    return Format.m51121a(str, str2, str5, str4, i5, i6, str3, i7);
                }
                i7 = b;
                return Format.m51121a(str, str2, str5, str4, i5, i6, str3, i7);
            }
        } else {
            str5 = b2;
        }
        return Format.m51118b(str, str2, str5, str4, i5, i6, str3);
    }

    /* renamed from: a */
    protected AbstractC6414h m49495a(C6409a aVar, String str, String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<C6410d> arrayList2) {
        Format format = aVar.f20132a;
        if (aVar.f20135d != null) {
            str2 = aVar.f20135d;
        }
        ArrayList<DrmInitData.SchemeData> arrayList3 = aVar.f20136e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            m49484a(arrayList3);
            format = format.m51141a(new DrmInitData(str2, arrayList3));
        }
        ArrayList<C6410d> arrayList4 = aVar.f20137f;
        arrayList4.addAll(arrayList2);
        return AbstractC6414h.m49442a(str, aVar.f20138g, format, aVar.f20133b, aVar.f20134c, arrayList4);
    }

    /* renamed from: a */
    protected AbstractC6419j.C6424e m49478a(XmlPullParser xmlPullParser, AbstractC6419j.C6424e eVar) throws XmlPullParserException, IOException {
        long j;
        long j2;
        long d = m49456d(xmlPullParser, "timescale", eVar != null ? eVar.f20173b : 1L);
        long j3 = 0;
        long d2 = m49456d(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.f20174c : 0L);
        long j4 = eVar != null ? eVar.f20183d : 0L;
        if (eVar != null) {
            j3 = eVar.f20184e;
        }
        C6413g gVar = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] split = attributeValue.split(C16737c.f52603s);
            long parseLong = Long.parseLong(split[0]);
            j = (Long.parseLong(split[1]) - parseLong) + 1;
            j2 = parseLong;
        } else {
            j = j3;
            j2 = j4;
        }
        if (eVar != null) {
            gVar = eVar.f20172a;
        }
        do {
            xmlPullParser.next();
            if (C6814ae.m47719b(xmlPullParser, "Initialization")) {
                gVar = m49452h(xmlPullParser);
            }
        } while (!C6814ae.m47721a(xmlPullParser, "SegmentBase"));
        return m49494a(gVar, d, d2, j2, j);
    }

    /* renamed from: a */
    protected AbstractC6419j.C6424e m49494a(C6413g gVar, long j, long j2, long j3, long j4) {
        return new AbstractC6419j.C6424e(gVar, j, j2, j3, j4);
    }

    /* renamed from: a */
    protected AbstractC6419j.C6421b m49480a(XmlPullParser xmlPullParser, AbstractC6419j.C6421b bVar) throws XmlPullParserException, IOException {
        long j = 1;
        long d = m49456d(xmlPullParser, "timescale", bVar != null ? bVar.f20173b : 1L);
        long d2 = m49456d(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.f20174c : 0L);
        long d3 = m49456d(xmlPullParser, "duration", bVar != null ? bVar.f20176e : C6011c.f17743b);
        if (bVar != null) {
            j = bVar.f20175d;
        }
        long d4 = m49456d(xmlPullParser, "startNumber", j);
        List<C6413g> list = null;
        C6413g gVar = null;
        List<AbstractC6419j.C6423d> list2 = null;
        do {
            xmlPullParser.next();
            if (C6814ae.m47719b(xmlPullParser, "Initialization")) {
                gVar = m49452h(xmlPullParser);
            } else if (C6814ae.m47719b(xmlPullParser, "SegmentTimeline")) {
                list2 = m49453g(xmlPullParser);
            } else if (C6814ae.m47719b(xmlPullParser, "SegmentURL")) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(m49451i(xmlPullParser));
            }
        } while (!C6814ae.m47721a(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (gVar == null) {
                gVar = bVar.f20172a;
            }
            if (list2 == null) {
                list2 = bVar.f20177f;
            }
            if (list == null) {
                list = bVar.f20178g;
            }
        }
        return m49492a(gVar, d, d2, d4, d3, list2, list);
    }

    /* renamed from: a */
    protected AbstractC6419j.C6421b m49492a(C6413g gVar, long j, long j2, long j3, long j4, List<AbstractC6419j.C6423d> list, List<C6413g> list2) {
        return new AbstractC6419j.C6421b(gVar, j, j2, j3, j4, list, list2);
    }

    /* renamed from: a */
    protected AbstractC6419j.C6422c m49479a(XmlPullParser xmlPullParser, AbstractC6419j.C6422c cVar) throws XmlPullParserException, IOException {
        long j = 1;
        long d = m49456d(xmlPullParser, "timescale", cVar != null ? cVar.f20173b : 1L);
        long d2 = m49456d(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.f20174c : 0L);
        long d3 = m49456d(xmlPullParser, "duration", cVar != null ? cVar.f20176e : C6011c.f17743b);
        if (cVar != null) {
            j = cVar.f20175d;
        }
        long d4 = m49456d(xmlPullParser, "startNumber", j);
        C6413g gVar = null;
        C6426l a = m49472a(xmlPullParser, C16310c.f50904r, cVar != null ? cVar.f20180h : null);
        C6426l a2 = m49472a(xmlPullParser, AbstractC20324c.f62671i, cVar != null ? cVar.f20179g : null);
        List<AbstractC6419j.C6423d> list = null;
        do {
            xmlPullParser.next();
            if (C6814ae.m47719b(xmlPullParser, "Initialization")) {
                gVar = m49452h(xmlPullParser);
            } else if (C6814ae.m47719b(xmlPullParser, "SegmentTimeline")) {
                list = m49453g(xmlPullParser);
            }
        } while (!C6814ae.m47721a(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (gVar == null) {
                gVar = cVar.f20172a;
            }
            if (list == null) {
                list = cVar.f20177f;
            }
        }
        return m49493a(gVar, d, d2, d4, d3, list, a2, a);
    }

    /* renamed from: a */
    protected AbstractC6419j.C6422c m49493a(C6413g gVar, long j, long j2, long j3, long j4, List<AbstractC6419j.C6423d> list, C6426l lVar, C6426l lVar2) {
        return new AbstractC6419j.C6422c(gVar, j, j2, j3, j4, list, lVar, lVar2);
    }

    /* renamed from: f */
    protected C6411e m49454f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b = m49463b(xmlPullParser, "schemeIdUri", "");
        String b2 = m49463b(xmlPullParser, "value", "");
        long d = m49456d(xmlPullParser, "timescale", 1L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        do {
            xmlPullParser.next();
            if (C6814ae.m47719b(xmlPullParser, "Event")) {
                arrayList.add(m49470a(xmlPullParser, b, b2, d, byteArrayOutputStream));
            }
        } while (!C6814ae.m47721a(xmlPullParser, "EventStream"));
        long[] jArr = new long[arrayList.size()];
        EventMessage[] eventMessageArr = new EventMessage[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            EventMessage eventMessage = (EventMessage) arrayList.get(i);
            jArr[i] = eventMessage.f19566d;
            eventMessageArr[i] = eventMessage;
        }
        return m49485a(b, b2, d, jArr, eventMessageArr);
    }

    /* renamed from: a */
    protected C6411e m49485a(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        return new C6411e(str, str2, j, jArr, eventMessageArr);
    }

    /* renamed from: a */
    protected EventMessage m49470a(XmlPullParser xmlPullParser, String str, String str2, long j, ByteArrayOutputStream byteArrayOutputStream) throws IOException, XmlPullParserException {
        long d = m49456d(xmlPullParser, "id", 0L);
        long d2 = m49456d(xmlPullParser, "duration", C6011c.f17743b);
        long d3 = m49456d(xmlPullParser, "presentationTime", 0L);
        return m49486a(str, str2, d, C6812ad.m47739d(d2, 1000L, j), m49477a(xmlPullParser, byteArrayOutputStream), C6812ad.m47739d(d3, 1000000L, j));
    }

    /* renamed from: a */
    protected byte[] m49477a(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer newSerializer = Xml.newSerializer();
        newSerializer.setOutput(byteArrayOutputStream, null);
        xmlPullParser.nextToken();
        while (!C6814ae.m47721a(xmlPullParser, "Event")) {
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
    protected EventMessage m49486a(String str, String str2, long j, long j2, byte[] bArr, long j3) {
        return new EventMessage(str, str2, j2, j, bArr, j3);
    }

    /* renamed from: g */
    protected List<AbstractC6419j.C6423d> m49453g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long j = 0;
        do {
            xmlPullParser.next();
            if (C6814ae.m47719b(xmlPullParser, C0460a.f1900ef)) {
                j = m49456d(xmlPullParser, "t", j);
                long d = m49456d(xmlPullParser, "d", C6011c.f17743b);
                int a = m49475a(xmlPullParser, "r", 0) + 1;
                for (int i = 0; i < a; i++) {
                    arrayList.add(m49499a(j, d));
                    j += d;
                }
            }
        } while (!C6814ae.m47721a(xmlPullParser, "SegmentTimeline"));
        return arrayList;
    }

    /* renamed from: a */
    protected AbstractC6419j.C6423d m49499a(long j, long j2) {
        return new AbstractC6419j.C6423d(j, j2);
    }

    /* renamed from: a */
    protected C6426l m49472a(XmlPullParser xmlPullParser, String str, C6426l lVar) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? C6426l.m49424a(attributeValue) : lVar;
    }

    /* renamed from: h */
    protected C6413g m49452h(XmlPullParser xmlPullParser) {
        return m49471a(xmlPullParser, "sourceURL", "range");
    }

    /* renamed from: i */
    protected C6413g m49451i(XmlPullParser xmlPullParser) {
        return m49471a(xmlPullParser, C16310c.f50904r, "mediaRange");
    }

    /* renamed from: a */
    protected C6413g m49471a(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        long j2 = -1;
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split(C16737c.f52603s);
            j = Long.parseLong(split[0]);
            if (split.length == 2) {
                j2 = (Long.parseLong(split[1]) - j) + 1;
                return m49490a(attributeValue, j, j2);
            }
        } else {
            j = 0;
        }
        return m49490a(attributeValue, j, j2);
    }

    /* renamed from: a */
    protected C6413g m49490a(String str, long j, long j2) {
        return new C6413g(str, j, j2);
    }

    /* renamed from: j */
    protected int m49450j(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b = m49463b(xmlPullParser, "schemeIdUri", (String) null);
        int i = -1;
        if ("urn:mpeg:dash:23003:3:audio_channel_configuration:2011".equals(b)) {
            i = m49475a(xmlPullParser, "value", -1);
        } else if ("tag:dolby.com,2014:dash:audio_channel_configuration:2011".equals(b)) {
            i = m49449k(xmlPullParser);
        }
        do {
            xmlPullParser.next();
        } while (!C6814ae.m47721a(xmlPullParser, "AudioChannelConfiguration"));
        return i;
    }

    /* renamed from: a */
    private static void m49484a(ArrayList<DrmInitData.SchemeData> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = arrayList.get(size);
            if (!schemeData.m50722a()) {
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    } else if (arrayList.get(i).m50721a(schemeData)) {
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
    private static String m49468b(String str, String str2) {
        if (C6828n.m47656a(str)) {
            return C6828n.m47650f(str2);
        }
        if (C6828n.m47654b(str)) {
            return C6828n.m47651e(str2);
        }
        if (m49491a(str)) {
            return str;
        }
        if (C6828n.f22550Q.equals(str)) {
            if (C4341e.f12740b.equals(str2)) {
                return C6828n.f22559Z;
            }
            if (C4338b.f12734b.equals(str2)) {
                return C6828n.f22562ab;
            }
        } else if (C6828n.f22564ad.equals(str) && str2 != null) {
            if (str2.contains("cea708")) {
                return C6828n.f22557X;
            }
            if (str2.contains("eia608") || str2.contains("cea608")) {
                return C6828n.f22556W;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m49491a(String str) {
        return C6828n.m47653c(str) || C6828n.f22559Z.equals(str) || C6828n.f22562ab.equals(str) || C6828n.f22557X.equals(str) || C6828n.f22556W.equals(str);
    }

    /* renamed from: c */
    private static String m49462c(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        C6808a.m47822b(str.equals(str2));
        return str;
    }

    /* renamed from: a */
    private static int m49501a(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        C6808a.m47822b(i == i2);
        return i;
    }

    /* renamed from: b */
    protected static C6410d m49465b(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String b = m49463b(xmlPullParser, "schemeIdUri", "");
        String b2 = m49463b(xmlPullParser, "value", (String) null);
        String b3 = m49463b(xmlPullParser, "id", (String) null);
        do {
            xmlPullParser.next();
        } while (!C6814ae.m47721a(xmlPullParser, str));
        return new C6410d(b, b2, b3);
    }

    /* renamed from: a */
    protected static int m49483a(List<C6410d> list) {
        for (int i = 0; i < list.size(); i++) {
            C6410d dVar = list.get(i);
            if ("urn:scte:dash:cc:cea-608:2015".equals(dVar.f20139a) && dVar.f20140b != null) {
                Matcher matcher = f20128c.matcher(dVar.f20140b);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                Log.w(f20126a, "Unable to parse CEA-608 channel number from: " + dVar.f20140b);
            }
        }
        return -1;
    }

    /* renamed from: b */
    protected static int m49467b(List<C6410d> list) {
        for (int i = 0; i < list.size(); i++) {
            C6410d dVar = list.get(i);
            if ("urn:scte:dash:cc:cea-708:2015".equals(dVar.f20139a) && dVar.f20140b != null) {
                Matcher matcher = f20129d.matcher(dVar.f20140b);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                Log.w(f20126a, "Unable to parse CEA-708 service block number from: " + dVar.f20140b);
            }
        }
        return -1;
    }

    /* renamed from: c */
    protected static String m49461c(List<C6410d> list) {
        for (int i = 0; i < list.size(); i++) {
            C6410d dVar = list.get(i);
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(dVar.f20139a) && "ec+3".equals(dVar.f20140b)) {
                return C6828n.f22535B;
            }
        }
        return C6828n.f22534A;
    }

    /* renamed from: a */
    protected static float m49481a(XmlPullParser xmlPullParser, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f;
        }
        Matcher matcher = f20127b.matcher(attributeValue);
        if (!matcher.matches()) {
            return f;
        }
        int parseInt = Integer.parseInt(matcher.group(1));
        String group = matcher.group(2);
        return !TextUtils.isEmpty(group) ? parseInt / Integer.parseInt(group) : parseInt;
    }

    /* renamed from: b */
    protected static long m49464b(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : C6812ad.m47733f(attributeValue);
    }

    /* renamed from: c */
    protected static long m49458c(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : C6812ad.m47731g(attributeValue);
    }

    /* renamed from: c */
    protected static String m49459c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        xmlPullParser.next();
        return C6811ac.m47802b(str, xmlPullParser.getText());
    }

    /* renamed from: a */
    protected static int m49475a(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i : Integer.parseInt(attributeValue);
    }

    /* renamed from: d */
    protected static long m49456d(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Long.parseLong(attributeValue);
    }

    /* renamed from: b */
    protected static String m49463b(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: k */
    protected static int m49449k(XmlPullParser xmlPullParser) {
        char c;
        String d = C6812ad.m47737d(xmlPullParser.getAttributeValue(null, "value"));
        if (d == null) {
            return -1;
        }
        switch (d.hashCode()) {
            case 1596796:
                if (d.equals("4000")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 2937391:
                if (d.equals("a000")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 3094035:
                if (d.equals("f801")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 3133436:
                if (d.equals("fa01")) {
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

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.c$a */
    /* loaded from: classes4.dex */
    public static final class C6409a {

        /* renamed from: a */
        public final Format f20132a;

        /* renamed from: b */
        public final String f20133b;

        /* renamed from: c */
        public final AbstractC6419j f20134c;

        /* renamed from: d */
        public final String f20135d;

        /* renamed from: e */
        public final ArrayList<DrmInitData.SchemeData> f20136e;

        /* renamed from: f */
        public final ArrayList<C6410d> f20137f;

        /* renamed from: g */
        public final long f20138g;

        public C6409a(Format format, String str, AbstractC6419j jVar, String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<C6410d> arrayList2, long j) {
            this.f20132a = format;
            this.f20133b = str;
            this.f20134c = jVar;
            this.f20135d = str2;
            this.f20136e = arrayList;
            this.f20137f = arrayList2;
            this.f20138g = j;
        }
    }
}
