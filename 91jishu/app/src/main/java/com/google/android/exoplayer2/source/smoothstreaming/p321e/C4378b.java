package com.google.android.exoplayer2.source.smoothstreaming.p321e;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.source.smoothstreaming.p321e.C4375a;
import com.google.android.exoplayer2.upstream.C4529h0;
import com.umeng.analytics.pro.C6475am;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.C1704k;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1953l;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1959p;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2458i;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b */
/* loaded from: classes.dex */
public class C4378b implements C4529h0.AbstractC4530a<C4375a> {

    /* renamed from: a */
    private final XmlPullParserFactory f16585a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4379a {

        /* renamed from: a */
        private final String f16586a;

        /* renamed from: b */
        private final String f16587b;

        /* renamed from: c */
        private final AbstractC4379a f16588c;

        /* renamed from: d */
        private final List<Pair<String, Object>> f16589d = new LinkedList();

        public AbstractC4379a(AbstractC4379a abstractC4379a, String str, String str2) {
            this.f16588c = abstractC4379a;
            this.f16586a = str;
            this.f16587b = str2;
        }

        /* renamed from: e */
        private AbstractC4379a m11696e(AbstractC4379a abstractC4379a, String str, String str2) {
            if ("QualityLevel".equals(str)) {
                return new C4382d(abstractC4379a, str2);
            }
            if ("Protection".equals(str)) {
                return new C4381c(abstractC4379a, str2);
            }
            if (!"StreamIndex".equals(str)) {
                return null;
            }
            return new C4384f(abstractC4379a, str2);
        }

        /* renamed from: a */
        protected void mo11679a(Object obj) {
        }

        /* renamed from: b */
        protected abstract Object mo11678b();

        /* renamed from: c */
        protected final Object m11697c(String str) {
            for (int i = 0; i < this.f16589d.size(); i++) {
                Pair<String, Object> pair = this.f16589d.get(i);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            AbstractC4379a abstractC4379a = this.f16588c;
            if (abstractC4379a == null) {
                return null;
            }
            return abstractC4379a.m11697c(str);
        }

        /* renamed from: d */
        protected boolean mo11677d(String str) {
            return false;
        }

        /* renamed from: f */
        public final Object m11695f(XmlPullParser xmlPullParser) {
            boolean z = false;
            int i = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                if (eventType != 1) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        if (this.f16587b.equals(name)) {
                            mo11676n(xmlPullParser);
                            z = true;
                        } else if (z) {
                            if (i > 0) {
                                i++;
                            } else if (mo11677d(name)) {
                                mo11676n(xmlPullParser);
                            } else {
                                AbstractC4379a m11696e = m11696e(this, name, this.f16586a);
                                if (m11696e == null) {
                                    i = 1;
                                } else {
                                    mo11679a(m11696e.m11695f(xmlPullParser));
                                }
                            }
                        }
                    } else if (eventType != 3) {
                        if (eventType == 4 && z && i == 0) {
                            mo11686o(xmlPullParser);
                        }
                    } else if (!z) {
                        continue;
                    } else if (i > 0) {
                        i--;
                    } else {
                        String name2 = xmlPullParser.getName();
                        mo11687h(xmlPullParser);
                        if (!mo11677d(name2)) {
                            return mo11678b();
                        }
                    }
                    xmlPullParser.next();
                } else {
                    return null;
                }
            }
        }

        /* renamed from: g */
        protected final boolean m11694g(XmlPullParser xmlPullParser, String str, boolean z) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z;
        }

        /* renamed from: h */
        protected void mo11687h(XmlPullParser xmlPullParser) {
        }

        /* renamed from: i */
        protected final int m11693i(XmlPullParser xmlPullParser, String str, int i) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Integer.parseInt(attributeValue);
                } catch (NumberFormatException e) {
                    throw new C1852h1(e);
                }
            }
            return i;
        }

        /* renamed from: j */
        protected final long m11692j(XmlPullParser xmlPullParser, String str, long j) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Long.parseLong(attributeValue);
                } catch (NumberFormatException e) {
                    throw new C1852h1(e);
                }
            }
            return j;
        }

        /* renamed from: k */
        protected final int m11691k(XmlPullParser xmlPullParser, String str) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Integer.parseInt(attributeValue);
                } catch (NumberFormatException e) {
                    throw new C1852h1(e);
                }
            }
            throw new C4380b(str);
        }

        /* renamed from: l */
        protected final long m11690l(XmlPullParser xmlPullParser, String str) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Long.parseLong(attributeValue);
                } catch (NumberFormatException e) {
                    throw new C1852h1(e);
                }
            }
            throw new C4380b(str);
        }

        /* renamed from: m */
        protected final String m11689m(XmlPullParser xmlPullParser, String str) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new C4380b(str);
        }

        /* renamed from: n */
        protected abstract void mo11676n(XmlPullParser xmlPullParser);

        /* renamed from: o */
        protected void mo11686o(XmlPullParser xmlPullParser) {
        }

        /* renamed from: p */
        protected final void m11688p(String str, Object obj) {
            this.f16589d.add(Pair.create(str, obj));
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$b */
    /* loaded from: classes.dex */
    public static class C4380b extends C1852h1 {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C4380b(String str) {
            super(r3.length() != 0 ? "Missing required field: ".concat(r3) : new String("Missing required field: "));
            String valueOf = String.valueOf(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$c */
    /* loaded from: classes.dex */
    public static class C4381c extends AbstractC4379a {

        /* renamed from: e */
        private boolean f16590e;

        /* renamed from: f */
        private UUID f16591f;

        /* renamed from: g */
        private byte[] f16592g;

        public C4381c(AbstractC4379a abstractC4379a, String str) {
            super(abstractC4379a, str, "Protection");
        }

        /* renamed from: q */
        private static C1959p[] m11685q(byte[] bArr) {
            return new C1959p[]{new C1959p(true, null, 8, m11684r(bArr), 0, 0, null)};
        }

        /* renamed from: r */
        private static byte[] m11684r(byte[] bArr) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < bArr.length; i += 2) {
                sb.append((char) bArr[i]);
            }
            String sb2 = sb.toString();
            byte[] decode = Base64.decode(sb2.substring(sb2.indexOf("<KID>") + 5, sb2.indexOf("</KID>")), 0);
            m11682t(decode, 0, 3);
            m11682t(decode, 1, 2);
            m11682t(decode, 4, 5);
            m11682t(decode, 6, 7);
            return decode;
        }

        /* renamed from: s */
        private static String m11683s(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }

        /* renamed from: t */
        private static void m11682t(byte[] bArr, int i, int i2) {
            byte b = bArr[i];
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p321e.C4378b.AbstractC4379a
        /* renamed from: b */
        public Object mo11678b() {
            UUID uuid = this.f16591f;
            return new C4375a.C4376a(uuid, C1953l.m19221a(uuid, this.f16592g), m11685q(this.f16592g));
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p321e.C4378b.AbstractC4379a
        /* renamed from: d */
        public boolean mo11677d(String str) {
            return "ProtectionHeader".equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p321e.C4378b.AbstractC4379a
        /* renamed from: h */
        public void mo11687h(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f16590e = false;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p321e.C4378b.AbstractC4379a
        /* renamed from: n */
        public void mo11676n(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f16590e = true;
                this.f16591f = UUID.fromString(m11683s(xmlPullParser.getAttributeValue(null, "SystemID")));
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p321e.C4378b.AbstractC4379a
        /* renamed from: o */
        public void mo11686o(XmlPullParser xmlPullParser) {
            if (this.f16590e) {
                this.f16592g = Base64.decode(xmlPullParser.getText(), 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$d */
    /* loaded from: classes.dex */
    public static class C4382d extends AbstractC4379a {

        /* renamed from: e */
        private C2521v0 f16593e;

        public C4382d(AbstractC4379a abstractC4379a, String str) {
            super(abstractC4379a, str, "QualityLevel");
        }

        /* renamed from: q */
        private static List<byte[]> m11681q(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] m17441H = C2476p0.m17441H(str);
                byte[][] m17518i = C2458i.m17518i(m17441H);
                if (m17518i == null) {
                    arrayList.add(m17441H);
                } else {
                    Collections.addAll(arrayList, m17518i);
                }
            }
            return arrayList;
        }

        /* renamed from: r */
        private static String m11680r(String str) {
            if (str.equalsIgnoreCase("H264") || str.equalsIgnoreCase("X264") || str.equalsIgnoreCase("AVC1") || str.equalsIgnoreCase("DAVC")) {
                return "video/avc";
            }
            if (str.equalsIgnoreCase("AAC") || str.equalsIgnoreCase("AACL") || str.equalsIgnoreCase("AACH") || str.equalsIgnoreCase("AACP")) {
                return "audio/mp4a-latm";
            }
            if (str.equalsIgnoreCase("TTML") || str.equalsIgnoreCase("DFXP")) {
                return "application/ttml+xml";
            }
            if (str.equalsIgnoreCase("ac-3") || str.equalsIgnoreCase("dac3")) {
                return "audio/ac3";
            }
            if (str.equalsIgnoreCase("ec-3") || str.equalsIgnoreCase("dec3")) {
                return "audio/eac3";
            }
            if (str.equalsIgnoreCase("dtsc")) {
                return "audio/vnd.dts";
            }
            if (str.equalsIgnoreCase("dtsh") || str.equalsIgnoreCase("dtsl")) {
                return "audio/vnd.dts.hd";
            }
            if (str.equalsIgnoreCase("dtse")) {
                return "audio/vnd.dts.hd;profile=lbr";
            }
            if (!str.equalsIgnoreCase("opus")) {
                return null;
            }
            return "audio/opus";
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p321e.C4378b.AbstractC4379a
        /* renamed from: b */
        public Object mo11678b() {
            return this.f16593e;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p321e.C4378b.AbstractC4379a
        /* renamed from: n */
        public void mo11676n(XmlPullParser xmlPullParser) {
            C2521v0.C2523b c2523b = new C2521v0.C2523b();
            String m11680r = m11680r(m11689m(xmlPullParser, "FourCC"));
            int intValue = ((Integer) m11697c("Type")).intValue();
            if (intValue == 2) {
                c2523b.m17032K("video/mp4").m16997j0(m11691k(xmlPullParser, "MaxWidth")).m17026Q(m11691k(xmlPullParser, "MaxHeight")).m17023T(m11681q(xmlPullParser.getAttributeValue(null, "CodecPrivateData")));
            } else if (intValue == 1) {
                if (m11680r == null) {
                    m11680r = "audio/mp4a-latm";
                }
                int m11691k = m11691k(xmlPullParser, "Channels");
                int m11691k2 = m11691k(xmlPullParser, "SamplingRate");
                List<byte[]> m11681q = m11681q(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                if (m11681q.isEmpty() && "audio/mp4a-latm".equals(m11680r)) {
                    m11681q = Collections.singletonList(C1704k.m20112a(m11691k2, m11691k));
                }
                c2523b.m17032K("audio/mp4").m17035H(m11691k).m17005f0(m11691k2).m17023T(m11681q);
            } else if (intValue == 3) {
                int i = 0;
                String str = (String) m11697c("Subtype");
                if (str != null) {
                    if (str.equals("CAPT")) {
                        i = 64;
                    } else if (str.equals("DESC")) {
                        i = 1024;
                    }
                }
                c2523b.m17032K("application/mp4").m17011c0(i);
            } else {
                c2523b.m17032K("application/mp4");
            }
            this.f16593e = c2523b.m17024S(xmlPullParser.getAttributeValue(null, "Index")).m17022U((String) m11697c("Name")).m17007e0(m11680r).m17036G(m11691k(xmlPullParser, "Bitrate")).m17021V((String) m11697c("Language")).m17038E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$e */
    /* loaded from: classes.dex */
    public static class C4383e extends AbstractC4379a {

        /* renamed from: f */
        private int f16595f;

        /* renamed from: g */
        private int f16596g;

        /* renamed from: h */
        private long f16597h;

        /* renamed from: i */
        private long f16598i;

        /* renamed from: j */
        private long f16599j;

        /* renamed from: l */
        private boolean f16601l;

        /* renamed from: k */
        private int f16600k = -1;

        /* renamed from: m */
        private C4375a.C4376a f16602m = null;

        /* renamed from: e */
        private final List<C4375a.C4377b> f16594e = new LinkedList();

        public C4383e(AbstractC4379a abstractC4379a, String str) {
            super(abstractC4379a, str, "SmoothStreamingMedia");
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p321e.C4378b.AbstractC4379a
        /* renamed from: a */
        public void mo11679a(Object obj) {
            if (obj instanceof C4375a.C4377b) {
                this.f16594e.add((C4375a.C4377b) obj);
            } else if (!(obj instanceof C4375a.C4376a)) {
            } else {
                C2445f.m17559f(this.f16602m == null);
                this.f16602m = (C4375a.C4376a) obj;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p321e.C4378b.AbstractC4379a
        /* renamed from: b */
        public Object mo11678b() {
            int size = this.f16594e.size();
            C4375a.C4377b[] c4377bArr = new C4375a.C4377b[size];
            this.f16594e.toArray(c4377bArr);
            if (this.f16602m != null) {
                C4375a.C4376a c4376a = this.f16602m;
                C1836t c1836t = new C1836t(new C1836t.C1838b(c4376a.f16566a, "video/mp4", c4376a.f16567b));
                for (int i = 0; i < size; i++) {
                    C4375a.C4377b c4377b = c4377bArr[i];
                    int i2 = c4377b.f16569a;
                    if (i2 == 2 || i2 == 1) {
                        C2521v0[] c2521v0Arr = c4377b.f16578j;
                        for (int i3 = 0; i3 < c2521v0Arr.length; i3++) {
                            c2521v0Arr[i3] = c2521v0Arr[i3].m17045l().m17031L(c1836t).m17038E();
                        }
                    }
                }
            }
            return new C4375a(this.f16595f, this.f16596g, this.f16597h, this.f16598i, this.f16599j, this.f16600k, this.f16601l, this.f16602m, c4377bArr);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p321e.C4378b.AbstractC4379a
        /* renamed from: n */
        public void mo11676n(XmlPullParser xmlPullParser) {
            this.f16595f = m11691k(xmlPullParser, "MajorVersion");
            this.f16596g = m11691k(xmlPullParser, "MinorVersion");
            this.f16597h = m11692j(xmlPullParser, "TimeScale", 10000000L);
            this.f16598i = m11690l(xmlPullParser, "Duration");
            this.f16599j = m11692j(xmlPullParser, "DVRWindowLength", 0L);
            this.f16600k = m11693i(xmlPullParser, "LookaheadCount", -1);
            this.f16601l = m11694g(xmlPullParser, "IsLive", false);
            m11688p("TimeScale", Long.valueOf(this.f16597h));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$f */
    /* loaded from: classes.dex */
    public static class C4384f extends AbstractC4379a {

        /* renamed from: e */
        private final String f16603e;

        /* renamed from: f */
        private final List<C2521v0> f16604f = new LinkedList();

        /* renamed from: g */
        private int f16605g;

        /* renamed from: h */
        private String f16606h;

        /* renamed from: i */
        private long f16607i;

        /* renamed from: j */
        private String f16608j;

        /* renamed from: k */
        private String f16609k;

        /* renamed from: l */
        private int f16610l;

        /* renamed from: m */
        private int f16611m;

        /* renamed from: n */
        private int f16612n;

        /* renamed from: o */
        private int f16613o;

        /* renamed from: p */
        private String f16614p;

        /* renamed from: q */
        private ArrayList<Long> f16615q;

        /* renamed from: r */
        private long f16616r;

        public C4384f(AbstractC4379a abstractC4379a, String str) {
            super(abstractC4379a, str, "StreamIndex");
            this.f16603e = str;
        }

        /* renamed from: q */
        private void m11675q(XmlPullParser xmlPullParser) {
            int m11673s = m11673s(xmlPullParser);
            this.f16605g = m11673s;
            m11688p("Type", Integer.valueOf(m11673s));
            this.f16606h = this.f16605g == 3 ? m11689m(xmlPullParser, "Subtype") : xmlPullParser.getAttributeValue(null, "Subtype");
            m11688p("Subtype", this.f16606h);
            this.f16608j = xmlPullParser.getAttributeValue(null, "Name");
            this.f16609k = m11689m(xmlPullParser, "Url");
            this.f16610l = m11693i(xmlPullParser, "MaxWidth", -1);
            this.f16611m = m11693i(xmlPullParser, "MaxHeight", -1);
            this.f16612n = m11693i(xmlPullParser, "DisplayWidth", -1);
            this.f16613o = m11693i(xmlPullParser, "DisplayHeight", -1);
            String attributeValue = xmlPullParser.getAttributeValue(null, "Language");
            this.f16614p = attributeValue;
            m11688p("Language", attributeValue);
            long m11693i = m11693i(xmlPullParser, "TimeScale", -1);
            this.f16607i = m11693i;
            if (m11693i == -1) {
                this.f16607i = ((Long) m11697c("TimeScale")).longValue();
            }
            this.f16615q = new ArrayList<>();
        }

        /* renamed from: r */
        private void m11674r(XmlPullParser xmlPullParser) {
            int size = this.f16615q.size();
            long m11692j = m11692j(xmlPullParser, C6475am.f26140aH, -9223372036854775807L);
            int i = 1;
            if (m11692j == -9223372036854775807L) {
                if (size == 0) {
                    m11692j = 0;
                } else if (this.f16616r == -1) {
                    throw new C1852h1("Unable to infer start time");
                } else {
                    m11692j = this.f16615q.get(size - 1).longValue() + this.f16616r;
                }
            }
            this.f16615q.add(Long.valueOf(m11692j));
            this.f16616r = m11692j(xmlPullParser, "d", -9223372036854775807L);
            long m11692j2 = m11692j(xmlPullParser, "r", 1L);
            if (m11692j2 <= 1 || this.f16616r != -9223372036854775807L) {
                while (true) {
                    long j = i;
                    if (j >= m11692j2) {
                        return;
                    }
                    this.f16615q.add(Long.valueOf((this.f16616r * j) + m11692j));
                    i++;
                }
            } else {
                throw new C1852h1("Repeated chunk with unspecified duration");
            }
        }

        /* renamed from: s */
        private int m11673s(XmlPullParser xmlPullParser) {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue != null) {
                if ("audio".equalsIgnoreCase(attributeValue)) {
                    return 1;
                }
                if ("video".equalsIgnoreCase(attributeValue)) {
                    return 2;
                }
                if ("text".equalsIgnoreCase(attributeValue)) {
                    return 3;
                }
                StringBuilder sb = new StringBuilder(attributeValue.length() + 19);
                sb.append("Invalid key value[");
                sb.append(attributeValue);
                sb.append("]");
                throw new C1852h1(sb.toString());
            }
            throw new C4380b("Type");
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p321e.C4378b.AbstractC4379a
        /* renamed from: a */
        public void mo11679a(Object obj) {
            if (obj instanceof C2521v0) {
                this.f16604f.add((C2521v0) obj);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p321e.C4378b.AbstractC4379a
        /* renamed from: b */
        public Object mo11678b() {
            C2521v0[] c2521v0Arr = new C2521v0[this.f16604f.size()];
            this.f16604f.toArray(c2521v0Arr);
            return new C4375a.C4377b(this.f16603e, this.f16609k, this.f16605g, this.f16606h, this.f16607i, this.f16608j, this.f16610l, this.f16611m, this.f16612n, this.f16613o, this.f16614p, c2521v0Arr, this.f16615q, this.f16616r);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p321e.C4378b.AbstractC4379a
        /* renamed from: d */
        public boolean mo11677d(String str) {
            return C6475am.f26138aF.equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p321e.C4378b.AbstractC4379a
        /* renamed from: n */
        public void mo11676n(XmlPullParser xmlPullParser) {
            if (C6475am.f26138aF.equals(xmlPullParser.getName())) {
                m11674r(xmlPullParser);
            } else {
                m11675q(xmlPullParser);
            }
        }
    }

    public C4378b() {
        try {
            this.f16585a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4529h0.AbstractC4530a
    /* renamed from: b */
    public C4375a mo11193a(Uri uri, InputStream inputStream) {
        try {
            XmlPullParser newPullParser = this.f16585a.newPullParser();
            newPullParser.setInput(inputStream, null);
            return (C4375a) new C4383e(null, uri.toString()).m11695f(newPullParser);
        } catch (XmlPullParserException e) {
            throw new C1852h1(e);
        }
    }
}
