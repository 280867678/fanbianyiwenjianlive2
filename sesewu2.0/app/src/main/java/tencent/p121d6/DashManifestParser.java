package tencent.p121d6;

import android.net.Uri;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import tencent.p056b5.DrmInitData;
import tencent.p121d6.SegmentBase;
import tencent.p679v4.C;
import tencent.p679v4.Format;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.ParsingLoadable;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.d6.c */
/* loaded from: classes.dex */
public class DashManifestParser extends DefaultHandler implements ParsingLoadable.AbstractC6151a<DashManifest> {

    /* renamed from: b */
    public static final Pattern f7333b = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* renamed from: c */
    public static final Pattern f7334c = Pattern.compile("CC([1-4])=.*");

    /* renamed from: d */
    public static final Pattern f7335d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: e */
    public static final int[] f7336e = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* renamed from: a */
    public final XmlPullParserFactory f7337a;

    /* compiled from: DashManifestParser.java */
    /* renamed from: tencent.d6.c$a */
    /* loaded from: classes.dex */
    public static final class C1495a {

        /* renamed from: a */
        public final Format f7338a;

        /* renamed from: b */
        public final String f7339b;

        /* renamed from: c */
        public final SegmentBase f7340c;

        /* renamed from: d */
        public final String f7341d;

        /* renamed from: e */
        public final ArrayList<DrmInitData.C1027b> f7342e;

        /* renamed from: f */
        public final ArrayList<Descriptor> f7343f;

        /* renamed from: g */
        public final long f7344g;

        public C1495a(Format y0Var, String str, SegmentBase jVar, String str2, ArrayList<DrmInitData.C1027b> arrayList, ArrayList<Descriptor> arrayList2, long j) {
            this.f7338a = y0Var;
            this.f7339b = str;
            this.f7340c = jVar;
            this.f7341d = str2;
            this.f7342e = arrayList;
            this.f7343f = arrayList2;
            this.f7344g = j;
        }
    }

    public DashManifestParser() {
        try {
            this.f7337a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: c */
    public static int m9202c(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        C5817h0.m2426r(i == i2);
        return i;
    }

    /* renamed from: d */
    public static long m9201d(long j, long j2) {
        if (j2 != -9223372036854775807L) {
            j = j2;
        }
        if (j == RecyclerView.FOREVER_NS) {
            return -9223372036854775807L;
        }
        return j;
    }

    /* renamed from: e */
    public static void m9200e(XmlPullParser xmlPullParser) {
        if (C5817h0.m2493R(xmlPullParser)) {
            int i = 1;
            while (i != 0) {
                xmlPullParser.next();
                if (C5817h0.m2493R(xmlPullParser)) {
                    i++;
                } else {
                    if (xmlPullParser.getEventType() == 3) {
                        i--;
                    }
                }
            }
        }
    }

    /* renamed from: k */
    public static Descriptor m9194k(XmlPullParser xmlPullParser, String str) {
        String str2 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = "";
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue2 == null) {
            attributeValue2 = null;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "id");
        if (attributeValue3 != null) {
            str2 = attributeValue3;
        }
        do {
            xmlPullParser.next();
        } while (!C5817h0.m2499O(xmlPullParser, str));
        return new Descriptor(attributeValue, attributeValue2, str2);
    }

    /* renamed from: l */
    public static long m9193l(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j;
        }
        Matcher matcher = C6958m0.f26352h.matcher(attributeValue);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(attributeValue) * 3600.0d * 1000.0d);
        }
        boolean isEmpty = true ^ TextUtils.isEmpty(matcher.group(1));
        String group = matcher.group(3);
        double d = 0.0d;
        double parseDouble = group != null ? Double.parseDouble(group) * 3.1556908E7d : 0.0d;
        String group2 = matcher.group(5);
        double parseDouble2 = parseDouble + (group2 != null ? Double.parseDouble(group2) * 2629739.0d : 0.0d);
        String group3 = matcher.group(7);
        double parseDouble3 = parseDouble2 + (group3 != null ? Double.parseDouble(group3) * 86400.0d : 0.0d);
        String group4 = matcher.group(10);
        double parseDouble4 = parseDouble3 + (group4 != null ? Double.parseDouble(group4) * 3600.0d : 0.0d);
        String group5 = matcher.group(12);
        double parseDouble5 = parseDouble4 + (group5 != null ? Double.parseDouble(group5) * 60.0d : 0.0d);
        String group6 = matcher.group(14);
        if (group6 != null) {
            d = Double.parseDouble(group6);
        }
        long j2 = (long) ((parseDouble5 + d) * 1000.0d);
        return isEmpty ? -j2 : j2;
    }

    /* renamed from: m */
    public static float m9192m(XmlPullParser xmlPullParser, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f;
        }
        Matcher matcher = f7333b.matcher(attributeValue);
        if (!matcher.matches()) {
            return f;
        }
        int parseInt = Integer.parseInt(matcher.group(1));
        String group = matcher.group(2);
        return !TextUtils.isEmpty(group) ? parseInt / Integer.parseInt(group) : parseInt;
    }

    /* renamed from: n */
    public static int m9191n(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i : Integer.parseInt(attributeValue);
    }

    /* renamed from: o */
    public static long m9190o(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Long.parseLong(attributeValue);
    }

    /* renamed from: x */
    public static String m9181x(XmlPullParser xmlPullParser, String str) {
        String str2 = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                str2 = xmlPullParser.getText();
            } else {
                m9200e(xmlPullParser);
            }
        } while (!C5817h0.m2499O(xmlPullParser, str));
        return str2;
    }

    @Override // tencent.p712w6.ParsingLoadable.AbstractC6151a
    /* renamed from: a */
    public DashManifest mo752a(Uri uri, InputStream inputStream) {
        try {
            XmlPullParser newPullParser = this.f7337a.newPullParser();
            newPullParser.setInput(inputStream, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return m9189p(newPullParser, uri.toString());
            }
            throw new ParserException("inputStream does not contain a valid media presentation description");
        } catch (XmlPullParserException e) {
            throw new ParserException(e);
        }
    }

    /* renamed from: b */
    public final long m9203b(List<SegmentBase.C1502d> list, long j, long j2, int i, long j3) {
        int i2;
        if (i >= 0) {
            i2 = i + 1;
        } else {
            int i3 = C6958m0.f26345a;
            i2 = (int) ((((j3 - j) + j2) - 1) / j2);
        }
        for (int i4 = 0; i4 < i2; i4++) {
            list.add(new SegmentBase.C1502d(j, j2));
            j += j2;
        }
        return j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
        if (r1 != true) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a0, code lost:
        if (r0.equals("4000") == false) goto L34;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m9199f(org.xmlpull.v1.XmlPullParser r9) {
        /*
            r8 = this;
            r0 = 0
            java.lang.String r1 = "schemeIdUri"
            java.lang.String r1 = r9.getAttributeValue(r0, r1)
            if (r1 != 0) goto La
            r1 = r0
        La:
            r1.hashCode()
            int r2 = r1.hashCode()
            r3 = -1
            r4 = 0
            r5 = 1
            r6 = 2
            r7 = 3
            switch(r2) {
                case -1352850286: goto L3b;
                case -1138141449: goto L30;
                case -986633423: goto L25;
                case 2036691300: goto L1a;
                default: goto L19;
            }
        L19:
            goto L46
        L1a:
            java.lang.String r2 = "urn:dolby:dash:audio_channel_configuration:2011"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L23
            goto L46
        L23:
            r1 = r7
            goto L47
        L25:
            java.lang.String r2 = "urn:mpeg:mpegB:cicp:ChannelConfiguration"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L2e
            goto L46
        L2e:
            r1 = r6
            goto L47
        L30:
            java.lang.String r2 = "tag:dolby.com,2014:dash:audio_channel_configuration:2011"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L39
            goto L46
        L39:
            r1 = r5
            goto L47
        L3b:
            java.lang.String r2 = "urn:mpeg:dash:23003:3:audio_channel_configuration:2011"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L44
            goto L46
        L44:
            r1 = r4
            goto L47
        L46:
            r1 = r3
        L47:
            java.lang.String r2 = "value"
            if (r1 == 0) goto Lb1
            if (r1 == r5) goto L62
            if (r1 == r6) goto L53
            if (r1 == r7) goto L62
            goto Lb5
        L53:
            int r0 = m9191n(r9, r2, r3)
            if (r0 < 0) goto Lb5
            int[] r1 = tencent.p121d6.DashManifestParser.f7336e
            int r2 = r1.length
            if (r0 >= r2) goto Lb5
            r3 = r1[r0]
            goto Lb5
        L62:
            java.lang.String r0 = r9.getAttributeValue(r0, r2)
            if (r0 != 0) goto L69
            goto Lb5
        L69:
            java.lang.String r0 = tencent.p682v7.AnimatorSetCompat.m2309w0(r0)
            r0.hashCode()
            int r1 = r0.hashCode()
            switch(r1) {
                case 1596796: goto L9a;
                case 2937391: goto L8f;
                case 3094035: goto L84;
                case 3133436: goto L79;
                default: goto L77;
            }
        L77:
            r4 = r3
            goto La3
        L79:
            java.lang.String r1 = "fa01"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L82
            goto L77
        L82:
            r4 = r7
            goto La3
        L84:
            java.lang.String r1 = "f801"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L8d
            goto L77
        L8d:
            r4 = r6
            goto La3
        L8f:
            java.lang.String r1 = "a000"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L98
            goto L77
        L98:
            r4 = r5
            goto La3
        L9a:
            java.lang.String r1 = "4000"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La3
            goto L77
        La3:
            switch(r4) {
                case 0: goto Laf;
                case 1: goto Lad;
                case 2: goto Laa;
                case 3: goto La7;
                default: goto La6;
            }
        La6:
            goto Lb5
        La7:
            r0 = 8
            goto Lab
        Laa:
            r0 = 6
        Lab:
            r3 = r0
            goto Lb5
        Lad:
            r3 = r6
            goto Lb5
        Laf:
            r3 = r5
            goto Lb5
        Lb1:
            int r3 = m9191n(r9, r2, r3)
        Lb5:
            r9.next()
            java.lang.String r0 = "AudioChannelConfiguration"
            boolean r0 = tencent.p681v6.C5817h0.m2499O(r9, r0)
            if (r0 == 0) goto Lb5
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p121d6.DashManifestParser.m9199f(org.xmlpull.v1.XmlPullParser):int");
    }

    /* renamed from: g */
    public long m9198g(XmlPullParser xmlPullParser, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        return attributeValue == null ? j : "INF".equals(attributeValue) ? RecyclerView.FOREVER_NS : Float.parseFloat(attributeValue) * 1000000.0f;
    }

    /* renamed from: h */
    public String m9197h(XmlPullParser xmlPullParser, String str) {
        return C5817h0.m2465d0(str, m9181x(xmlPullParser, "BaseURL"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0140  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair<java.lang.String, tencent.p056b5.DrmInitData.C1027b> m9196i(org.xmlpull.v1.XmlPullParser r14) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p121d6.DashManifestParser.m9196i(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    /* renamed from: j */
    public int m9195j(XmlPullParser xmlPullParser) {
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0853, code lost:
        if ("audio/eac3-joc".equals(r0) != false) goto L246;
     */
    /* JADX WARN: Removed duplicated region for block: B:227:0x080d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0856  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0a92  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0a95  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0ace A[LOOP:5: B:151:0x0536->B:360:0x0ace, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0ccb A[LOOP:15: B:403:0x0c9e->B:416:0x0ccb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0d61 A[LOOP:4: B:100:0x0345->B:431:0x0d61, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:510:0x107a A[LOOP:3: B:92:0x023c->B:510:0x107a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:535:0x01d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:536:0x1019 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0c54 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:538:0x079f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0894 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0cc7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e0 A[LOOP:2: B:64:0x0165->B:83:0x01e0, LOOP_END] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p121d6.DashManifest m9189p(org.xmlpull.v1.XmlPullParser r136, java.lang.String r137) {
        /*
            Method dump skipped, instructions count: 4390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p121d6.DashManifestParser.m9189p(org.xmlpull.v1.XmlPullParser, java.lang.String):tencent.d6.b");
    }

    /* renamed from: q */
    public RangedUri m9188q(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        long j2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j = Long.parseLong(split[0]);
            if (split.length == 2) {
                j2 = (Long.parseLong(split[1]) - j) + 1;
                return new RangedUri(attributeValue, j, j2);
            }
        } else {
            j = 0;
        }
        j2 = -1;
        return new RangedUri(attributeValue, j, j2);
    }

    /* renamed from: r */
    public int m9187r(String str) {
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
            case -1574842690:
                if (str.equals("forced_subtitle")) {
                    c = 3;
                    break;
                }
                break;
            case -1408024454:
                if (str.equals("alternate")) {
                    c = 4;
                    break;
                }
                break;
            case 99825:
                if (str.equals("dub")) {
                    c = 5;
                    break;
                }
                break;
            case 3343801:
                if (str.equals("main")) {
                    c = 6;
                    break;
                }
                break;
            case 3530173:
                if (str.equals("sign")) {
                    c = 7;
                    break;
                }
                break;
            case 552573414:
                if (str.equals("caption")) {
                    c = '\b';
                    break;
                }
                break;
            case 899152809:
                if (str.equals("commentary")) {
                    c = '\t';
                    break;
                }
                break;
            case 1629013393:
                if (str.equals("emergency")) {
                    c = '\n';
                    break;
                }
                break;
            case 1855372047:
                if (str.equals("supplementary")) {
                    c = 11;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 3:
                return RecyclerView.AbstractC0155d0.FLAG_IGNORE;
            case 1:
                return 512;
            case 2:
                return 2048;
            case 4:
                return 2;
            case 5:
                return 16;
            case 6:
                return 1;
            case 7:
                return 256;
            case '\b':
                return 64;
            case '\t':
                return 8;
            case '\n':
                return 32;
            case 11:
                return 4;
            default:
                return 0;
        }
    }

    /* renamed from: s */
    public int m9186s(List<Descriptor> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (AnimatorSetCompat.m2378C("http://dashif.org/guidelines/trickmode", list.get(i2).f7345a)) {
                i |= 16384;
            }
        }
        return i;
    }

    /* renamed from: t */
    public SegmentBase.C1503e m9185t(XmlPullParser xmlPullParser, SegmentBase.C1503e eVar) {
        long j;
        long j2;
        long o = m9190o(xmlPullParser, "timescale", eVar != null ? eVar.f7375b : 1L);
        long j3 = 0;
        long o2 = m9190o(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.f7376c : 0L);
        long j4 = eVar != null ? eVar.f7389d : 0L;
        if (eVar != null) {
            j3 = eVar.f7390e;
        }
        RangedUri hVar = null;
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
        if (eVar != null) {
            hVar = eVar.f7374a;
        }
        do {
            xmlPullParser.next();
            if (C5817h0.m2491S(xmlPullParser, "Initialization")) {
                hVar = m9188q(xmlPullParser, "sourceURL", "range");
            } else {
                m9200e(xmlPullParser);
            }
        } while (!C5817h0.m2499O(xmlPullParser, "SegmentBase"));
        return new SegmentBase.C1503e(hVar, o, o2, j2, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public SegmentBase.C1500b m9184u(XmlPullParser xmlPullParser, SegmentBase.C1500b bVar, long j, long j2, long j3, long j4, long j5) {
        List list;
        List<SegmentBase.C1502d> list2;
        RangedUri hVar;
        long j6 = 1;
        long o = m9190o(xmlPullParser, "timescale", bVar != null ? bVar.f7375b : 1L);
        long o2 = m9190o(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.f7376c : 0L);
        long o3 = m9190o(xmlPullParser, "duration", bVar != null ? bVar.f7378e : -9223372036854775807L);
        if (bVar != null) {
            j6 = bVar.f7377d;
        }
        long o4 = m9190o(xmlPullParser, "startNumber", j6);
        long d = m9201d(j3, j4);
        List<SegmentBase.C1502d> list3 = null;
        List list4 = null;
        RangedUri hVar2 = null;
        do {
            xmlPullParser.next();
            if (C5817h0.m2491S(xmlPullParser, "Initialization")) {
                hVar2 = m9188q(xmlPullParser, "sourceURL", "range");
            } else if (C5817h0.m2491S(xmlPullParser, "SegmentTimeline")) {
                list3 = m9182w(xmlPullParser, o, j2);
            } else if (C5817h0.m2491S(xmlPullParser, "SegmentURL")) {
                if (list4 == null) {
                    list4 = new ArrayList();
                }
                List list5 = list4;
                list5.add(m9188q(xmlPullParser, "media", "mediaRange"));
                list4 = list5;
            } else {
                m9200e(xmlPullParser);
            }
        } while (!C5817h0.m2499O(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (hVar2 == null) {
                hVar2 = bVar.f7374a;
            }
            if (list3 == null) {
                list3 = bVar.f7379f;
            }
            if (list4 == null) {
                list2 = list3;
                hVar = hVar2;
                list = bVar.f7383j;
                return new SegmentBase.C1500b(hVar, o, o2, o4, o3, list2, d, list, C.m2788b(j5), C.m2788b(j));
            }
        }
        hVar = hVar2;
        list = list4;
        list2 = list3;
        return new SegmentBase.C1500b(hVar, o, o2, o4, o3, list2, d, list, C.m2788b(j5), C.m2788b(j));
    }

    /* renamed from: v */
    public SegmentBase.C1501c m9183v(XmlPullParser xmlPullParser, SegmentBase.C1501c cVar, List<Descriptor> list, long j, long j2, long j3, long j4, long j5) {
        long j6;
        long j7 = 1;
        long o = m9190o(xmlPullParser, "timescale", cVar != null ? cVar.f7375b : 1L);
        long o2 = m9190o(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.f7376c : 0L);
        long o3 = m9190o(xmlPullParser, "duration", cVar != null ? cVar.f7378e : -9223372036854775807L);
        if (cVar != null) {
            j7 = cVar.f7377d;
        }
        long o4 = m9190o(xmlPullParser, "startNumber", j7);
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                j6 = -1;
                break;
            }
            Descriptor dVar = list.get(i);
            if (AnimatorSetCompat.m2378C("http://dashif.org/guidelines/last-segment-number", dVar.f7345a)) {
                j6 = Long.parseLong(dVar.f7346b);
                break;
            }
            i++;
        }
        long j8 = j6;
        long d = m9201d(j3, j4);
        List<SegmentBase.C1502d> list2 = null;
        UrlTemplate y = m9180y(xmlPullParser, "media", cVar != null ? cVar.f7385k : null);
        UrlTemplate y2 = m9180y(xmlPullParser, "initialization", cVar != null ? cVar.f7384j : null);
        RangedUri hVar = null;
        do {
            xmlPullParser.next();
            if (C5817h0.m2491S(xmlPullParser, "Initialization")) {
                hVar = m9188q(xmlPullParser, "sourceURL", "range");
            } else if (C5817h0.m2491S(xmlPullParser, "SegmentTimeline")) {
                list2 = m9182w(xmlPullParser, o, j2);
            } else {
                m9200e(xmlPullParser);
            }
        } while (!C5817h0.m2499O(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (hVar == null) {
                hVar = cVar.f7374a;
            }
            if (list2 == null) {
                list2 = cVar.f7379f;
            }
        }
        return new SegmentBase.C1501c(hVar, o, o2, o4, j8, o3, list2, d, y2, y, C.m2788b(j5), C.m2788b(j));
    }

    /* renamed from: w */
    public List<SegmentBase.C1502d> m9182w(XmlPullParser xmlPullParser, long j, long j2) {
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        boolean z = false;
        int i = 0;
        long j4 = -9223372036854775807L;
        do {
            xmlPullParser.next();
            if (C5817h0.m2491S(xmlPullParser, "S")) {
                long o = m9190o(xmlPullParser, UMCommonContent.f4355ar, -9223372036854775807L);
                if (z) {
                    j3 = m9203b(arrayList, j3, j4, i, o);
                }
                if (o == -9223372036854775807L) {
                    o = j3;
                }
                z = true;
                j4 = m9190o(xmlPullParser, UMCommonContent.f4350am, -9223372036854775807L);
                i = m9191n(xmlPullParser, "r", 0);
                j3 = o;
            } else {
                m9200e(xmlPullParser);
            }
        } while (!C5817h0.m2499O(xmlPullParser, "SegmentTimeline"));
        if (z) {
            m9203b(arrayList, j3, j4, i, C6958m0.m637P(j2, j, 1000L));
        }
        return arrayList;
    }

    /* renamed from: y */
    public UrlTemplate m9180y(XmlPullParser xmlPullParser, String str, UrlTemplate mVar) {
        String str2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return mVar;
        }
        String[] strArr = new String[5];
        int[] iArr = new int[4];
        String[] strArr2 = new String[4];
        strArr[0] = "";
        int i = 0;
        int i2 = 0;
        while (i < attributeValue.length()) {
            int indexOf = attributeValue.indexOf("$", i);
            char c = 65535;
            if (indexOf == -1) {
                String valueOf = String.valueOf(strArr[i2]);
                String valueOf2 = String.valueOf(attributeValue.substring(i));
                strArr[i2] = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
                i = attributeValue.length();
            } else if (indexOf != i) {
                String valueOf3 = String.valueOf(strArr[i2]);
                String valueOf4 = String.valueOf(attributeValue.substring(i, indexOf));
                strArr[i2] = valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3);
                i = indexOf;
            } else if (attributeValue.startsWith("$$", i)) {
                strArr[i2] = String.valueOf(strArr[i2]).concat("$");
                i += 2;
            } else {
                int i3 = i + 1;
                int indexOf2 = attributeValue.indexOf("$", i3);
                String substring = attributeValue.substring(i3, indexOf2);
                if (substring.equals("RepresentationID")) {
                    iArr[i2] = 1;
                } else {
                    int indexOf3 = substring.indexOf("%0");
                    if (indexOf3 != -1) {
                        str2 = substring.substring(indexOf3);
                        if (!str2.endsWith(UMCommonContent.f4350am) && !str2.endsWith("x")) {
                            str2 = str2.concat(UMCommonContent.f4350am);
                        }
                        substring = substring.substring(0, indexOf3);
                    } else {
                        str2 = "%01d";
                    }
                    substring.hashCode();
                    switch (substring.hashCode()) {
                        case -1950496919:
                            if (substring.equals("Number")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 2606829:
                            if (substring.equals("Time")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 38199441:
                            if (substring.equals("Bandwidth")) {
                                c = 2;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            iArr[i2] = 2;
                            break;
                        case 1:
                            iArr[i2] = 4;
                            break;
                        case 2:
                            iArr[i2] = 3;
                            break;
                        default:
                            throw new IllegalArgumentException(attributeValue.length() != 0 ? "Invalid template: ".concat(attributeValue) : new String("Invalid template: "));
                    }
                    strArr2[i2] = str2;
                }
                i2++;
                strArr[i2] = "";
                i = indexOf2 + 1;
            }
        }
        return new UrlTemplate(strArr, iArr, strArr2, i2);
    }
}
