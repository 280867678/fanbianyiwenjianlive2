package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Xml;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.source.dash.manifest.SegmentBase;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.XmlPullParserUtil;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.lody.virtual.server.p371pm.VUserManagerService;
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

/* loaded from: classes.dex */
public class DashManifestParser extends DefaultHandler implements ParsingLoadable.Parser<DashManifest> {

    /* renamed from: a */
    public static final Pattern f17166a = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* renamed from: b */
    public static final Pattern f17167b = Pattern.compile("CC([1-4])=.*");

    /* renamed from: c */
    public static final Pattern f17168c = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: d */
    public static final int[] f17169d = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* renamed from: e */
    public final XmlPullParserFactory f17170e;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class RepresentationInfo {

        /* renamed from: a */
        public final Format f17171a;

        /* renamed from: b */
        public final String f17172b;

        /* renamed from: c */
        public final SegmentBase f17173c;
        @Nullable

        /* renamed from: d */
        public final String f17174d;

        /* renamed from: e */
        public final ArrayList<DrmInitData.SchemeData> f17175e;

        /* renamed from: f */
        public final ArrayList<Descriptor> f17176f;

        /* renamed from: g */
        public final long f17177g;

        public RepresentationInfo(Format format, String str, SegmentBase segmentBase, @Nullable String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<Descriptor> arrayList2, long j) {
            this.f17171a = format;
            this.f17172b = str;
            this.f17173c = segmentBase;
            this.f17174d = str2;
            this.f17175e = arrayList;
            this.f17176f = arrayList2;
            this.f17177g = j;
        }
    }

    public DashManifestParser() {
        try {
            this.f17170e = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: b */
    public static long m27688b(long j, long j2) {
        if (j2 != -9223372036854775807L) {
            j = j2;
        }
        if (j == Long.MAX_VALUE) {
            return -9223372036854775807L;
        }
        return j;
    }

    /* renamed from: j */
    public static int m27662j(XmlPullParser xmlPullParser) {
        int a = m27696a(xmlPullParser, "value", -1);
        if (a < 0) {
            return -1;
        }
        int[] iArr = f17169d;
        if (a < iArr.length) {
            return iArr[a];
        }
        return -1;
    }

    /* renamed from: b */
    public void m27684b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        m27706a(xmlPullParser);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a0 A[LOOP:0: B:20:0x0076->B:71:0x01a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015a A[SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.exoplayer2.source.dash.manifest.DashManifest m27676c(org.xmlpull.v1.XmlPullParser r43, java.lang.String r44) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.manifest.DashManifestParser.m27676c(org.xmlpull.v1.XmlPullParser, java.lang.String):com.google.android.exoplayer2.source.dash.manifest.DashManifest");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData.SchemeData> m27673d(org.xmlpull.v1.XmlPullParser r10) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.manifest.DashManifestParser.m27673d(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    /* renamed from: e */
    public int m27670e(XmlPullParser xmlPullParser) {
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

    /* renamed from: f */
    public int m27669f(List<Descriptor> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (Ascii.m19141a("http://dashif.org/guidelines/trickmode", list.get(i2).f17178a)) {
                i |= SKWinNTUtils.MEM_DECOMMIT;
            }
        }
        return i;
    }

    /* renamed from: g */
    public EventStream m27666g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String b = m27681b(xmlPullParser, "schemeIdUri", "");
        String b2 = m27681b(xmlPullParser, "value", "");
        long c = m27675c(xmlPullParser, "timescale", 1L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m25255d(xmlPullParser, "Event")) {
                arrayList.add(m27690a(xmlPullParser, b, b2, c, byteArrayOutputStream));
            } else {
                m27706a(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m25256c(xmlPullParser, "EventStream"));
        long[] jArr = new long[arrayList.size()];
        EventMessage[] eventMessageArr = new EventMessage[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            Pair pair = (Pair) arrayList.get(i);
            jArr[i] = ((Long) pair.first).longValue();
            eventMessageArr[i] = (EventMessage) pair.second;
        }
        return m27710a(b, b2, c, jArr, eventMessageArr);
    }

    /* renamed from: h */
    public RangedUri m27664h(XmlPullParser xmlPullParser) {
        return m27691a(xmlPullParser, "sourceURL", "range");
    }

    /* renamed from: i */
    public String m27663i(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return m27672d(xmlPullParser, "Label");
    }

    /* renamed from: k */
    public ProgramInformation m27661k(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        String str = null;
        String b = m27681b(xmlPullParser, "moreInformationURL", (String) null);
        String b2 = m27681b(xmlPullParser, "lang", (String) null);
        String str2 = null;
        String str3 = null;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.m25255d(xmlPullParser, "Title")) {
                str = xmlPullParser.nextText();
            } else if (XmlPullParserUtil.m25255d(xmlPullParser, "Source")) {
                str2 = xmlPullParser.nextText();
            } else if (XmlPullParserUtil.m25255d(xmlPullParser, "Copyright")) {
                str3 = xmlPullParser.nextText();
            } else {
                m27706a(xmlPullParser);
            }
            String str4 = str3;
            if (XmlPullParserUtil.m25256c(xmlPullParser, "ProgramInformation")) {
                return new ProgramInformation(str, str2, str4, b, b2);
            }
            str3 = str4;
        }
    }

    /* renamed from: l */
    public RangedUri m27660l(XmlPullParser xmlPullParser) {
        return m27691a(xmlPullParser, "media", "mediaRange");
    }

    /* renamed from: m */
    public ServiceDescriptionElement m27659m(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        long j = -9223372036854775807L;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        float f = -3.4028235E38f;
        float f2 = -3.4028235E38f;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.m25255d(xmlPullParser, "Latency")) {
                j = m27675c(xmlPullParser, "target", -9223372036854775807L);
                j2 = m27675c(xmlPullParser, "min", -9223372036854775807L);
                j3 = m27675c(xmlPullParser, "max", -9223372036854775807L);
            } else if (XmlPullParserUtil.m25255d(xmlPullParser, "PlaybackRate")) {
                f = m27697a(xmlPullParser, "min", -3.4028235E38f);
                f2 = m27697a(xmlPullParser, "max", -3.4028235E38f);
            }
            long j4 = j;
            long j5 = j2;
            long j6 = j3;
            float f3 = f;
            float f4 = f2;
            if (XmlPullParserUtil.m25256c(xmlPullParser, "ServiceDescription")) {
                return new ServiceDescriptionElement(j4, j5, j6, f3, f4);
            }
            j = j4;
            j2 = j5;
            j3 = j6;
            f = f3;
            f2 = f4;
        }
    }

    /* renamed from: n */
    public UtcTimingElement m27658n(XmlPullParser xmlPullParser) {
        return m27713a(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    /* renamed from: a */
    public DashManifest mo12153a(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser newPullParser = this.f17170e.newPullParser();
            newPullParser.setInput(inputStream, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return m27676c(newPullParser, uri.toString());
            }
            throw new ParserException("inputStream does not contain a valid media presentation description");
        } catch (XmlPullParserException e) {
            throw new ParserException(e);
        }
    }

    /* renamed from: b */
    public int m27687b(@Nullable String str) {
        if (str == null) {
            return 0;
        }
        char c = 65535;
        int hashCode = str.hashCode();
        if (hashCode != -1574842690) {
            if (hashCode == 3343801 && str.equals("main")) {
                c = 0;
            }
        } else if (str.equals("forced_subtitle")) {
            c = 1;
        }
        if (c != 0) {
            return c != 1 ? 0 : 2;
        }
        return 1;
    }

    /* renamed from: h */
    public int m27665h(List<Descriptor> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Descriptor descriptor = list.get(i2);
            if (Ascii.m19141a("urn:mpeg:dash:role:2011", descriptor.f17178a)) {
                i |= m27687b(descriptor.f17179b);
            }
        }
        return i;
    }

    @Nullable
    /* renamed from: b */
    public static String m27686b(@Nullable String str, @Nullable String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        Assertions.m25710b(str.equals(str2));
        return str;
    }

    /* renamed from: b */
    public static Descriptor m27683b(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String b = m27681b(xmlPullParser, "schemeIdUri", "");
        String b2 = m27681b(xmlPullParser, "value", (String) null);
        String b3 = m27681b(xmlPullParser, VUserManagerService.ATTR_ID, (String) null);
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.m25256c(xmlPullParser, str));
        return new Descriptor(b, b2, b3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: f */
    public static int m27668f(XmlPullParser xmlPullParser) {
        char c;
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null) {
            return -1;
        }
        String a = Ascii.m19140a(attributeValue);
        switch (a.hashCode()) {
            case 1596796:
                if (a.equals("4000")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 2937391:
                if (a.equals("a000")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 3094035:
                if (a.equals("f801")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 3133436:
                if (a.equals("fa01")) {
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

    /* renamed from: e */
    public int m27671e(List<Descriptor> list) {
        int c;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Descriptor descriptor = list.get(i2);
            if (Ascii.m19141a("urn:mpeg:dash:role:2011", descriptor.f17178a)) {
                c = m27716a(descriptor.f17179b);
            } else if (Ascii.m19141a("urn:tva:metadata:cs:AudioPurposeCS:2007", descriptor.f17178a)) {
                c = m27680c(descriptor.f17179b);
            }
            i |= c;
        }
        return i;
    }

    /* renamed from: a */
    public DashManifest m27721a(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, @Nullable ProgramInformation programInformation, @Nullable UtcTimingElement utcTimingElement, @Nullable ServiceDescriptionElement serviceDescriptionElement, @Nullable Uri uri, List<Period> list) {
        return new DashManifest(j, j2, j3, z, j4, j5, j6, j7, programInformation, utcTimingElement, serviceDescriptionElement, uri, list);
    }

    /* renamed from: b */
    public static int m27685b(List<Descriptor> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            Descriptor descriptor = list.get(i);
            if ("urn:scte:dash:cc:cea-708:2015".equals(descriptor.f17178a) && (str = descriptor.f17179b) != null) {
                Matcher matcher = f17168c.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                String valueOf = String.valueOf(descriptor.f17179b);
                Log.m25592d("MpdParser", valueOf.length() != 0 ? "Unable to parse CEA-708 service block number from: ".concat(valueOf) : new String("Unable to parse CEA-708 service block number from: "));
            }
        }
        return -1;
    }

    /* renamed from: a */
    public UtcTimingElement m27713a(String str, String str2) {
        return new UtcTimingElement(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0184 A[LOOP:0: B:7:0x0040->B:38:0x0184, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016b A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair<com.google.android.exoplayer2.source.dash.manifest.Period, java.lang.Long> m27694a(org.xmlpull.v1.XmlPullParser r36, java.lang.String r37, long r38, long r40, long r42, long r44) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.manifest.DashManifestParser.m27694a(org.xmlpull.v1.XmlPullParser, java.lang.String, long, long, long, long):android.util.Pair");
    }

    /* renamed from: b */
    public static long m27682b(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Util.m25264i(attributeValue);
    }

    /* renamed from: b */
    public static String m27681b(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    /* renamed from: g */
    public int m27667g(List<Descriptor> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Descriptor descriptor = list.get(i2);
            if (Ascii.m19141a("urn:mpeg:dash:role:2011", descriptor.f17178a)) {
                i |= m27716a(descriptor.f17179b);
            }
        }
        return i;
    }

    /* renamed from: d */
    public static String m27672d(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String str2 = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                str2 = xmlPullParser.getText();
            } else {
                m27706a(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m25256c(xmlPullParser, str));
        return str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: c */
    public int m27677c(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        char c;
        String b = m27681b(xmlPullParser, "schemeIdUri", (String) null);
        int i = -1;
        switch (b.hashCode()) {
            case -1352850286:
                if (b.equals("urn:mpeg:dash:23003:3:audio_channel_configuration:2011")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1138141449:
                if (b.equals("tag:dolby.com,2014:dash:audio_channel_configuration:2011")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -986633423:
                if (b.equals("urn:mpeg:mpegB:cicp:ChannelConfiguration")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 2036691300:
                if (b.equals("urn:dolby:dash:audio_channel_configuration:2011")) {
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
            i = m27696a(xmlPullParser, "value", -1);
        } else if (c == 1) {
            i = m27662j(xmlPullParser);
        } else if (c == 2 || c == 3) {
            i = m27668f(xmlPullParser);
        }
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.m25256c(xmlPullParser, "AudioChannelConfiguration"));
        return i;
    }

    /* renamed from: d */
    public static long m27674d(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor descriptor = list.get(i);
            if (Ascii.m19141a("http://dashif.org/guidelines/last-segment-number", descriptor.f17178a)) {
                return Long.parseLong(descriptor.f17179b);
            }
        }
        return -1L;
    }

    /* renamed from: a */
    public Period m27714a(@Nullable String str, long j, List<AdaptationSet> list, List<EventStream> list2, @Nullable Descriptor descriptor) {
        return new Period(str, j, list, list2, descriptor);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0316 A[LOOP:0: B:3:0x0077->B:72:0x0316, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02d7 A[EDGE_INSN: B:73:0x02d7->B:66:0x02d7 ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.exoplayer2.source.dash.manifest.AdaptationSet m27693a(org.xmlpull.v1.XmlPullParser r54, java.lang.String r55, @androidx.annotation.Nullable com.google.android.exoplayer2.source.dash.manifest.SegmentBase r56, long r57, long r59, long r61, long r63, long r65) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 814
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.manifest.DashManifestParser.m27693a(org.xmlpull.v1.XmlPullParser, java.lang.String, com.google.android.exoplayer2.source.dash.manifest.SegmentBase, long, long, long, long, long):com.google.android.exoplayer2.source.dash.manifest.AdaptationSet");
    }

    /* renamed from: c */
    public int m27680c(@Nullable String str) {
        if (str == null) {
            return 0;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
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
        if (c == 0) {
            return 512;
        }
        if (c == 1) {
            return 2048;
        }
        if (c == 2) {
            return 4;
        }
        if (c != 3) {
            return c != 4 ? 0 : 1;
        }
        return 8;
    }

    @Nullable
    /* renamed from: c */
    public static String m27679c(@Nullable String str, @Nullable String str2) {
        if (MimeTypes.m25567k(str)) {
            return MimeTypes.m25581a(str2);
        }
        if (MimeTypes.m25564n(str)) {
            return MimeTypes.m25568j(str2);
        }
        if (MimeTypes.m25565m(str)) {
            return "application/x-rawcc".equals(str) ? MimeTypes.m25573e(str2) : str;
        }
        if (!"application/mp4".equals(str)) {
            return null;
        }
        String c = MimeTypes.m25577c(str2);
        return "text/vtt".equals(c) ? "application/x-mp4-vtt" : c;
    }

    /* renamed from: c */
    public static String m27678c(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor descriptor = list.get(i);
            String str = descriptor.f17178a;
            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) && "JOC".equals(descriptor.f17179b)) {
                return "audio/eac3-joc";
            }
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && "ec+3".equals(descriptor.f17179b)) {
                return "audio/eac3-joc";
            }
        }
        return "audio/eac3";
    }

    /* renamed from: c */
    public static long m27675c(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Long.parseLong(attributeValue);
    }

    /* renamed from: a */
    public AdaptationSet m27723a(int i, int i2, List<Representation> list, List<Descriptor> list2, List<Descriptor> list3, List<Descriptor> list4) {
        return new AdaptationSet(i, i2, list, list2, list3, list4);
    }

    /* renamed from: a */
    public RepresentationInfo m27689a(XmlPullParser xmlPullParser, String str, @Nullable String str2, @Nullable String str3, int i, int i2, float f, int i3, int i4, @Nullable String str4, List<Descriptor> list, List<Descriptor> list2, List<Descriptor> list3, List<Descriptor> list4, @Nullable SegmentBase segmentBase, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        String str5;
        SegmentBase.SingleSegmentBase singleSegmentBase;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i5;
        long j6;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        DashManifestParser dashManifestParser = this;
        String attributeValue = xmlPullParser.getAttributeValue(null, VUserManagerService.ATTR_ID);
        int a = m27696a(xmlPullParser, "bandwidth", -1);
        String b = m27681b(xmlPullParser, "mimeType", str2);
        String b2 = m27681b(xmlPullParser, "codecs", str3);
        int a2 = m27696a(xmlPullParser, "width", i);
        int a3 = m27696a(xmlPullParser, "height", i2);
        float a4 = m27705a(xmlPullParser, f);
        int a5 = m27696a(xmlPullParser, "audioSamplingRate", i4);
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
        SegmentBase segmentBase2 = segmentBase;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.m25255d(xmlPullParser, "BaseURL")) {
                if (!z) {
                    j7 = dashManifestParser.m27704a(xmlPullParser, j7);
                    str5 = dashManifestParser.m27698a(xmlPullParser, str6);
                    arrayList = arrayList7;
                    i5 = i6;
                    z = true;
                    singleSegmentBase = segmentBase2;
                    arrayList2 = arrayList8;
                    arrayList3 = arrayList10;
                } else {
                    str5 = str6;
                    j6 = j7;
                    arrayList = arrayList7;
                    arrayList2 = arrayList8;
                    arrayList3 = arrayList10;
                    i5 = i6;
                    j7 = j6;
                    singleSegmentBase = segmentBase2;
                }
            } else if (XmlPullParserUtil.m25255d(xmlPullParser, "AudioChannelConfiguration")) {
                singleSegmentBase = segmentBase2;
                i5 = m27677c(xmlPullParser);
                str5 = str6;
                arrayList = arrayList7;
                arrayList2 = arrayList8;
                arrayList3 = arrayList10;
            } else if (XmlPullParserUtil.m25255d(xmlPullParser, "SegmentBase")) {
                segmentBase2 = dashManifestParser.m27700a(xmlPullParser, (SegmentBase.SingleSegmentBase) segmentBase2);
                str5 = str6;
                arrayList = arrayList7;
                i5 = i6;
                singleSegmentBase = segmentBase2;
                arrayList2 = arrayList8;
                arrayList3 = arrayList10;
            } else {
                if (XmlPullParserUtil.m25255d(xmlPullParser, "SegmentList")) {
                    long a6 = dashManifestParser.m27704a(xmlPullParser, j8);
                    str5 = str6;
                    arrayList4 = arrayList10;
                    arrayList5 = arrayList8;
                    arrayList6 = arrayList9;
                    segmentBase2 = m27702a(xmlPullParser, (SegmentBase.SegmentList) segmentBase2, j, j2, j7, a6, j5);
                    arrayList = arrayList7;
                    i5 = i6;
                    j8 = a6;
                } else {
                    str5 = str6;
                    j6 = j7;
                    arrayList4 = arrayList10;
                    arrayList5 = arrayList8;
                    arrayList6 = arrayList9;
                    if (XmlPullParserUtil.m25255d(xmlPullParser, "SegmentTemplate")) {
                        long a7 = dashManifestParser.m27704a(xmlPullParser, j8);
                        arrayList = arrayList7;
                        segmentBase2 = m27701a(xmlPullParser, (SegmentBase.SegmentTemplate) segmentBase2, list4, j, j2, j6, a7, j5);
                        i5 = i6;
                        j8 = a7;
                    } else {
                        arrayList = arrayList7;
                        if (XmlPullParserUtil.m25255d(xmlPullParser, "ContentProtection")) {
                            Pair<String, DrmInitData.SchemeData> d = m27673d(xmlPullParser);
                            Object obj = d.first;
                            if (obj != null) {
                                str7 = (String) obj;
                            }
                            Object obj2 = d.second;
                            if (obj2 != null) {
                                arrayList.add((DrmInitData.SchemeData) obj2);
                            }
                            i5 = i6;
                        } else {
                            if (XmlPullParserUtil.m25255d(xmlPullParser, "InbandEventStream")) {
                                arrayList2 = arrayList5;
                                arrayList2.add(m27683b(xmlPullParser, "InbandEventStream"));
                                arrayList3 = arrayList4;
                                arrayList9 = arrayList6;
                            } else {
                                arrayList2 = arrayList5;
                                if (XmlPullParserUtil.m25255d(xmlPullParser, "EssentialProperty")) {
                                    arrayList9 = arrayList6;
                                    arrayList9.add(m27683b(xmlPullParser, "EssentialProperty"));
                                    arrayList3 = arrayList4;
                                } else {
                                    arrayList9 = arrayList6;
                                    if (XmlPullParserUtil.m25255d(xmlPullParser, "SupplementalProperty")) {
                                        arrayList3 = arrayList4;
                                        arrayList3.add(m27683b(xmlPullParser, "SupplementalProperty"));
                                    } else {
                                        arrayList3 = arrayList4;
                                        m27706a(xmlPullParser);
                                    }
                                }
                            }
                            i5 = i6;
                            j7 = j6;
                            singleSegmentBase = segmentBase2;
                        }
                    }
                    j7 = j6;
                }
                arrayList3 = arrayList4;
                arrayList2 = arrayList5;
                arrayList9 = arrayList6;
                singleSegmentBase = segmentBase2;
            }
            if (XmlPullParserUtil.m25256c(xmlPullParser, "Representation")) {
                break;
            }
            arrayList10 = arrayList3;
            arrayList8 = arrayList2;
            arrayList7 = arrayList;
            segmentBase2 = singleSegmentBase;
            str6 = str5;
            dashManifestParser = this;
            i6 = i5;
        }
        ArrayList arrayList11 = arrayList2;
        Format a8 = m27712a(attributeValue, b, a2, a3, a4, i5, a5, a, str4, list, list2, b2, arrayList9, arrayList3);
        if (singleSegmentBase == null) {
            singleSegmentBase = new SegmentBase.SingleSegmentBase();
        }
        return new RepresentationInfo(a8, str5, singleSegmentBase, str7, arrayList, arrayList11, -1L);
    }

    /* renamed from: a */
    public Format m27712a(@Nullable String str, @Nullable String str2, int i, int i2, float f, int i3, int i4, int i5, @Nullable String str3, List<Descriptor> list, List<Descriptor> list2, @Nullable String str4, List<Descriptor> list3, List<Descriptor> list4) {
        String str5 = str4;
        String c = m27679c(str2, str5);
        if ("audio/eac3".equals(c)) {
            c = m27678c(list4);
            if ("audio/eac3-joc".equals(c)) {
                str5 = "ec+3";
            }
        }
        int h = m27665h(list);
        Format.Builder e = new Format.Builder().m30513c(str).m30516b(str2).m30504f(c).m30522a(str5).m30497j(i5).m30489n(h).m30495k(m27667g(list) | m27671e(list2) | m27669f(list3) | m27669f(list4)).m30507e(str3);
        if (MimeTypes.m25564n(c)) {
            e.m30485p(i).m30506f(i2).m30530a(f);
        } else if (MimeTypes.m25567k(c)) {
            e.m30515c(i3).m30491m(i4);
        } else if (MimeTypes.m25565m(c)) {
            int i6 = -1;
            if ("application/cea-608".equals(c)) {
                i6 = m27708a(list2);
            } else if ("application/cea-708".equals(c)) {
                i6 = m27685b(list2);
            }
            e.m30529a(i6);
        }
        return e.m30531a();
    }

    /* renamed from: a */
    public Representation m27720a(RepresentationInfo representationInfo, @Nullable String str, @Nullable String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<Descriptor> arrayList2) {
        Format.Builder a = representationInfo.f17171a.m30541a();
        if (str != null) {
            a.m30510d(str);
        }
        String str3 = representationInfo.f17174d;
        if (str3 == null) {
            str3 = str2;
        }
        ArrayList<DrmInitData.SchemeData> arrayList3 = representationInfo.f17175e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            m27709a(arrayList3);
            a.m30526a(new DrmInitData(str3, arrayList3));
        }
        ArrayList<Descriptor> arrayList4 = representationInfo.f17176f;
        arrayList4.addAll(arrayList2);
        return Representation.m27652a(representationInfo.f17177g, a.m30531a(), representationInfo.f17172b, representationInfo.f17173c, arrayList4);
    }

    /* renamed from: a */
    public SegmentBase.SingleSegmentBase m27700a(XmlPullParser xmlPullParser, @Nullable SegmentBase.SingleSegmentBase singleSegmentBase) throws XmlPullParserException, IOException {
        long j;
        long j2;
        long c = m27675c(xmlPullParser, "timescale", singleSegmentBase != null ? singleSegmentBase.f17213b : 1L);
        long j3 = 0;
        long c2 = m27675c(xmlPullParser, "presentationTimeOffset", singleSegmentBase != null ? singleSegmentBase.f17214c : 0L);
        long j4 = singleSegmentBase != null ? singleSegmentBase.f17227d : 0L;
        if (singleSegmentBase != null) {
            j3 = singleSegmentBase.f17228e;
        }
        RangedUri rangedUri = null;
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
        if (singleSegmentBase != null) {
            rangedUri = singleSegmentBase.f17212a;
        }
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m25255d(xmlPullParser, "Initialization")) {
                rangedUri = m27664h(xmlPullParser);
            } else {
                m27706a(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m25256c(xmlPullParser, "SegmentBase"));
        return m27719a(rangedUri, c, c2, j2, j);
    }

    /* renamed from: a */
    public SegmentBase.SingleSegmentBase m27719a(RangedUri rangedUri, long j, long j2, long j3, long j4) {
        return new SegmentBase.SingleSegmentBase(rangedUri, j, j2, j3, j4);
    }

    /* renamed from: a */
    public SegmentBase.SegmentList m27702a(XmlPullParser xmlPullParser, @Nullable SegmentBase.SegmentList segmentList, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        long j6 = 1;
        long c = m27675c(xmlPullParser, "timescale", segmentList != null ? segmentList.f17213b : 1L);
        long c2 = m27675c(xmlPullParser, "presentationTimeOffset", segmentList != null ? segmentList.f17214c : 0L);
        long c3 = m27675c(xmlPullParser, "duration", segmentList != null ? segmentList.f17216e : -9223372036854775807L);
        if (segmentList != null) {
            j6 = segmentList.f17215d;
        }
        long c4 = m27675c(xmlPullParser, "startNumber", j6);
        long b = m27688b(j3, j4);
        List<SegmentBase.SegmentTimelineElement> list = null;
        List<RangedUri> list2 = null;
        RangedUri rangedUri = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m25255d(xmlPullParser, "Initialization")) {
                rangedUri = m27664h(xmlPullParser);
            } else if (XmlPullParserUtil.m25255d(xmlPullParser, "SegmentTimeline")) {
                list = m27703a(xmlPullParser, c, j2);
            } else if (XmlPullParserUtil.m25255d(xmlPullParser, "SegmentURL")) {
                if (list2 == null) {
                    list2 = new ArrayList<>();
                }
                list2.add(m27660l(xmlPullParser));
            } else {
                m27706a(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m25256c(xmlPullParser, "SegmentList"));
        if (segmentList != null) {
            if (rangedUri == null) {
                rangedUri = segmentList.f17212a;
            }
            if (list == null) {
                list = segmentList.f17217f;
            }
            if (list2 == null) {
                list2 = segmentList.f17221j;
            }
        }
        return m27717a(rangedUri, c, c2, c4, c3, list, b, list2, j5, j);
    }

    /* renamed from: a */
    public SegmentBase.SegmentList m27717a(RangedUri rangedUri, long j, long j2, long j3, long j4, @Nullable List<SegmentBase.SegmentTimelineElement> list, long j5, @Nullable List<RangedUri> list2, long j6, long j7) {
        return new SegmentBase.SegmentList(rangedUri, j, j2, j3, j4, list, j5, list2, C2980C.m30775a(j6), C2980C.m30775a(j7));
    }

    /* renamed from: a */
    public SegmentBase.SegmentTemplate m27701a(XmlPullParser xmlPullParser, @Nullable SegmentBase.SegmentTemplate segmentTemplate, List<Descriptor> list, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        long j6 = 1;
        long c = m27675c(xmlPullParser, "timescale", segmentTemplate != null ? segmentTemplate.f17213b : 1L);
        long c2 = m27675c(xmlPullParser, "presentationTimeOffset", segmentTemplate != null ? segmentTemplate.f17214c : 0L);
        long c3 = m27675c(xmlPullParser, "duration", segmentTemplate != null ? segmentTemplate.f17216e : -9223372036854775807L);
        if (segmentTemplate != null) {
            j6 = segmentTemplate.f17215d;
        }
        long c4 = m27675c(xmlPullParser, "startNumber", j6);
        long d = m27674d(list);
        long b = m27688b(j3, j4);
        List<SegmentBase.SegmentTimelineElement> list2 = null;
        UrlTemplate a = m27692a(xmlPullParser, "media", segmentTemplate != null ? segmentTemplate.f17223k : null);
        UrlTemplate a2 = m27692a(xmlPullParser, "initialization", segmentTemplate != null ? segmentTemplate.f17222j : null);
        RangedUri rangedUri = null;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.m25255d(xmlPullParser, "Initialization")) {
                rangedUri = m27664h(xmlPullParser);
            } else if (XmlPullParserUtil.m25255d(xmlPullParser, "SegmentTimeline")) {
                list2 = m27703a(xmlPullParser, c, j2);
            } else {
                m27706a(xmlPullParser);
            }
            if (XmlPullParserUtil.m25256c(xmlPullParser, "SegmentTemplate")) {
                break;
            }
        }
        if (segmentTemplate != null) {
            if (rangedUri == null) {
                rangedUri = segmentTemplate.f17212a;
            }
            if (list2 == null) {
                list2 = segmentTemplate.f17217f;
            }
        }
        return m27718a(rangedUri, c, c2, c4, d, c3, list2, b, a2, a, j5, j);
    }

    /* renamed from: a */
    public SegmentBase.SegmentTemplate m27718a(RangedUri rangedUri, long j, long j2, long j3, long j4, long j5, List<SegmentBase.SegmentTimelineElement> list, long j6, @Nullable UrlTemplate urlTemplate, @Nullable UrlTemplate urlTemplate2, long j7, long j8) {
        return new SegmentBase.SegmentTemplate(rangedUri, j, j2, j3, j4, j5, list, j6, urlTemplate, urlTemplate2, C2980C.m30775a(j7), C2980C.m30775a(j8));
    }

    /* renamed from: a */
    public EventStream m27710a(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        return new EventStream(str, str2, j, jArr, eventMessageArr);
    }

    /* renamed from: a */
    public Pair<Long, EventMessage> m27690a(XmlPullParser xmlPullParser, String str, String str2, long j, ByteArrayOutputStream byteArrayOutputStream) throws IOException, XmlPullParserException {
        long c = m27675c(xmlPullParser, VUserManagerService.ATTR_ID, 0L);
        long c2 = m27675c(xmlPullParser, "duration", -9223372036854775807L);
        long c3 = m27675c(xmlPullParser, "presentationTime", 0L);
        long c4 = Util.m25282c(c2, 1000L, j);
        long c5 = Util.m25282c(c3, 1000000L, j);
        String b = m27681b(xmlPullParser, "messageData", (String) null);
        byte[] a = m27699a(xmlPullParser, byteArrayOutputStream);
        Long valueOf = Long.valueOf(c5);
        if (b != null) {
            a = Util.m25278c(b);
        }
        return Pair.create(valueOf, m27711a(str, str2, c, c4, a));
    }

    /* renamed from: a */
    public byte[] m27699a(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer newSerializer = Xml.newSerializer();
        newSerializer.setOutput(byteArrayOutputStream, Charsets.f24390c.name());
        xmlPullParser.nextToken();
        while (!XmlPullParserUtil.m25256c(xmlPullParser, "Event")) {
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
    public EventMessage m27711a(String str, String str2, long j, long j2, byte[] bArr) {
        return new EventMessage(str, str2, j2, j, bArr);
    }

    /* renamed from: a */
    public List<SegmentBase.SegmentTimelineElement> m27703a(XmlPullParser xmlPullParser, long j, long j2) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        long j4 = -9223372036854775807L;
        boolean z = false;
        int i = 0;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m25255d(xmlPullParser, "S")) {
                long c = m27675c(xmlPullParser, "t", -9223372036854775807L);
                if (z) {
                    j3 = m27707a(arrayList, j3, j4, i, c);
                }
                if (c == -9223372036854775807L) {
                    c = j3;
                }
                j4 = m27675c(xmlPullParser, "d", -9223372036854775807L);
                i = m27696a(xmlPullParser, "r", 0);
                j3 = c;
                z = true;
            } else {
                m27706a(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m25256c(xmlPullParser, "SegmentTimeline"));
        if (z) {
            m27707a(arrayList, j3, j4, i, Util.m25282c(j2, j, 1000L));
        }
        return arrayList;
    }

    /* renamed from: a */
    public final long m27707a(List<SegmentBase.SegmentTimelineElement> list, long j, long j2, int i, long j3) {
        int a = i >= 0 ? i + 1 : (int) Util.m25358a(j3 - j, j2);
        for (int i2 = 0; i2 < a; i2++) {
            list.add(m27722a(j, j2));
            j += j2;
        }
        return j;
    }

    /* renamed from: a */
    public SegmentBase.SegmentTimelineElement m27722a(long j, long j2) {
        return new SegmentBase.SegmentTimelineElement(j, j2);
    }

    @Nullable
    /* renamed from: a */
    public UrlTemplate m27692a(XmlPullParser xmlPullParser, String str, @Nullable UrlTemplate urlTemplate) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? UrlTemplate.m27623a(attributeValue) : urlTemplate;
    }

    /* renamed from: a */
    public RangedUri m27691a(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        long j2 = -1;
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j = Long.parseLong(split[0]);
            if (split.length == 2) {
                j2 = (Long.parseLong(split[1]) - j) + 1;
                return m27715a(attributeValue, j, j2);
            }
        } else {
            j = 0;
        }
        return m27715a(attributeValue, j, j2);
    }

    /* renamed from: a */
    public RangedUri m27715a(String str, long j, long j2) {
        return new RangedUri(str, j, j2);
    }

    /* renamed from: a */
    public String m27698a(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        return UriUtil.m25368a(str, m27672d(xmlPullParser, "BaseURL"));
    }

    /* renamed from: a */
    public long m27704a(XmlPullParser xmlPullParser, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return Float.parseFloat(attributeValue) * 1000000.0f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public int m27716a(@Nullable String str) {
        char c;
        if (str == null) {
            return 0;
        }
        switch (str.hashCode()) {
            case -2060497896:
                if (str.equals("subtitle")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -1724546052:
                if (str.equals("description")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -1580883024:
                if (str.equals("enhanced-audio-intelligibility")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -1574842690:
                if (str.equals("forced_subtitle")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -1408024454:
                if (str.equals("alternate")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 99825:
                if (str.equals("dub")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 3343801:
                if (str.equals("main")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 3530173:
                if (str.equals("sign")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 552573414:
                if (str.equals("caption")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 899152809:
                if (str.equals("commentary")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1629013393:
                if (str.equals("emergency")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1855372047:
                if (str.equals("supplementary")) {
                    c = 2;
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
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
            case '\b':
                return 128;
            case '\t':
                return 256;
            case '\n':
                return 512;
            case 11:
                return 2048;
            default:
                return 0;
        }
    }

    /* renamed from: a */
    public static void m27706a(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        if (XmlPullParserUtil.m25258b(xmlPullParser)) {
            int i = 1;
            while (i != 0) {
                xmlPullParser.next();
                if (XmlPullParserUtil.m25258b(xmlPullParser)) {
                    i++;
                } else if (XmlPullParserUtil.m25260a(xmlPullParser)) {
                    i--;
                }
            }
        }
    }

    /* renamed from: a */
    public static void m27709a(ArrayList<DrmInitData.SchemeData> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = arrayList.get(size);
            if (!schemeData.m29487a()) {
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    } else if (arrayList.get(i).m29486a(schemeData)) {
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
    public static int m27724a(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        Assertions.m25710b(i == i2);
        return i;
    }

    /* renamed from: a */
    public static int m27708a(List<Descriptor> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            Descriptor descriptor = list.get(i);
            if ("urn:scte:dash:cc:cea-608:2015".equals(descriptor.f17178a) && (str = descriptor.f17179b) != null) {
                Matcher matcher = f17167b.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                String valueOf = String.valueOf(descriptor.f17179b);
                Log.m25592d("MpdParser", valueOf.length() != 0 ? "Unable to parse CEA-608 channel number from: ".concat(valueOf) : new String("Unable to parse CEA-608 channel number from: "));
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static float m27705a(XmlPullParser xmlPullParser, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f;
        }
        Matcher matcher = f17166a.matcher(attributeValue);
        if (!matcher.matches()) {
            return f;
        }
        int parseInt = Integer.parseInt(matcher.group(1));
        String group = matcher.group(2);
        return !TextUtils.isEmpty(group) ? parseInt / Integer.parseInt(group) : parseInt;
    }

    /* renamed from: a */
    public static long m27695a(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Util.m25265h(attributeValue);
    }

    /* renamed from: a */
    public static int m27696a(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i : Integer.parseInt(attributeValue);
    }

    /* renamed from: a */
    public static float m27697a(XmlPullParser xmlPullParser, String str, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? f : Float.parseFloat(attributeValue);
    }
}
