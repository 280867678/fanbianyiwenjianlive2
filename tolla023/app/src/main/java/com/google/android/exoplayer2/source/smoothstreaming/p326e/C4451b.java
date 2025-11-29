package com.google.android.exoplayer2.source.smoothstreaming.p326e;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.source.smoothstreaming.p326e.C4448a;
import com.google.android.exoplayer2.upstream.C4602h0;
import com.umeng.analytics.pro.C6817am;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.C1728k;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p131i2.p138k0.C1977l;
import p063c.p120j.p121a.p122a.p131i2.p138k0.C1983p;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2482i;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b */
/* loaded from: classes.dex */
public class C4451b implements C4602h0.AbstractC4603a<C4448a> {

    /* renamed from: a */
    private final XmlPullParserFactory f16758a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4452a {

        /* renamed from: a */
        private final String f16759a;

        /* renamed from: b */
        private final String f16760b;

        /* renamed from: c */
        private final AbstractC4452a f16761c;

        /* renamed from: d */
        private final List<Pair<String, Object>> f16762d = new LinkedList();

        public AbstractC4452a(AbstractC4452a abstractC4452a, String str, String str2) {
            this.f16761c = abstractC4452a;
            this.f16759a = str;
            this.f16760b = str2;
        }

        /* renamed from: e */
        private AbstractC4452a m12606e(AbstractC4452a abstractC4452a, String str, String str2) {
            if ("QualityLevel".equals(str)) {
                return new C4455d(abstractC4452a, str2);
            }
            if ("Protection".equals(str)) {
                return new C4454c(abstractC4452a, str2);
            }
            if (!"StreamIndex".equals(str)) {
                return null;
            }
            return new C4457f(abstractC4452a, str2);
        }

        /* renamed from: a */
        protected void mo12589a(Object obj) {
        }

        /* renamed from: b */
        protected abstract Object mo12588b();

        /* renamed from: c */
        protected final Object m12607c(String str) {
            for (int i = 0; i < this.f16762d.size(); i++) {
                Pair<String, Object> pair = this.f16762d.get(i);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            AbstractC4452a abstractC4452a = this.f16761c;
            if (abstractC4452a == null) {
                return null;
            }
            return abstractC4452a.m12607c(str);
        }

        /* renamed from: d */
        protected boolean mo12587d(String str) {
            return false;
        }

        /* renamed from: f */
        public final Object m12605f(XmlPullParser xmlPullParser) {
            boolean z = false;
            int i = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                if (eventType != 1) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        if (this.f16760b.equals(name)) {
                            mo12586n(xmlPullParser);
                            z = true;
                        } else if (z) {
                            if (i > 0) {
                                i++;
                            } else if (mo12587d(name)) {
                                mo12586n(xmlPullParser);
                            } else {
                                AbstractC4452a m12606e = m12606e(this, name, this.f16759a);
                                if (m12606e == null) {
                                    i = 1;
                                } else {
                                    mo12589a(m12606e.m12605f(xmlPullParser));
                                }
                            }
                        }
                    } else if (eventType != 3) {
                        if (eventType == 4 && z && i == 0) {
                            mo12596o(xmlPullParser);
                        }
                    } else if (!z) {
                        continue;
                    } else if (i > 0) {
                        i--;
                    } else {
                        String name2 = xmlPullParser.getName();
                        mo12597h(xmlPullParser);
                        if (!mo12587d(name2)) {
                            return mo12588b();
                        }
                    }
                    xmlPullParser.next();
                } else {
                    return null;
                }
            }
        }

        /* renamed from: g */
        protected final boolean m12604g(XmlPullParser xmlPullParser, String str, boolean z) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z;
        }

        /* renamed from: h */
        protected void mo12597h(XmlPullParser xmlPullParser) {
        }

        /* renamed from: i */
        protected final int m12603i(XmlPullParser xmlPullParser, String str, int i) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Integer.parseInt(attributeValue);
                } catch (NumberFormatException e) {
                    throw new C1876h1(e);
                }
            }
            return i;
        }

        /* renamed from: j */
        protected final long m12602j(XmlPullParser xmlPullParser, String str, long j) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Long.parseLong(attributeValue);
                } catch (NumberFormatException e) {
                    throw new C1876h1(e);
                }
            }
            return j;
        }

        /* renamed from: k */
        protected final int m12601k(XmlPullParser xmlPullParser, String str) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Integer.parseInt(attributeValue);
                } catch (NumberFormatException e) {
                    throw new C1876h1(e);
                }
            }
            throw new C4453b(str);
        }

        /* renamed from: l */
        protected final long m12600l(XmlPullParser xmlPullParser, String str) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Long.parseLong(attributeValue);
                } catch (NumberFormatException e) {
                    throw new C1876h1(e);
                }
            }
            throw new C4453b(str);
        }

        /* renamed from: m */
        protected final String m12599m(XmlPullParser xmlPullParser, String str) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new C4453b(str);
        }

        /* renamed from: n */
        protected abstract void mo12586n(XmlPullParser xmlPullParser);

        /* renamed from: o */
        protected void mo12596o(XmlPullParser xmlPullParser) {
        }

        /* renamed from: p */
        protected final void m12598p(String str, Object obj) {
            this.f16762d.add(Pair.create(str, obj));
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$b */
    /* loaded from: classes.dex */
    public static class C4453b extends C1876h1 {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C4453b(String str) {
            super(r3.length() != 0 ? "Missing required field: ".concat(r3) : new String("Missing required field: "));
            String valueOf = String.valueOf(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$c */
    /* loaded from: classes.dex */
    public static class C4454c extends AbstractC4452a {

        /* renamed from: e */
        private boolean f16763e;

        /* renamed from: f */
        private UUID f16764f;

        /* renamed from: g */
        private byte[] f16765g;

        public C4454c(AbstractC4452a abstractC4452a, String str) {
            super(abstractC4452a, str, "Protection");
        }

        /* renamed from: q */
        private static C1983p[] m12595q(byte[] bArr) {
            return new C1983p[]{new C1983p(true, null, 8, m12594r(bArr), 0, 0, null)};
        }

        /* renamed from: r */
        private static byte[] m12594r(byte[] bArr) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < bArr.length; i += 2) {
                sb.append((char) bArr[i]);
            }
            String sb2 = sb.toString();
            byte[] decode = Base64.decode(sb2.substring(sb2.indexOf("<KID>") + 5, sb2.indexOf("</KID>")), 0);
            m12592t(decode, 0, 3);
            m12592t(decode, 1, 2);
            m12592t(decode, 4, 5);
            m12592t(decode, 6, 7);
            return decode;
        }

        /* renamed from: s */
        private static String m12593s(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }

        /* renamed from: t */
        private static void m12592t(byte[] bArr, int i, int i2) {
            byte b = bArr[i];
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p326e.C4451b.AbstractC4452a
        /* renamed from: b */
        public Object mo12588b() {
            UUID uuid = this.f16764f;
            return new C4448a.C4449a(uuid, C1977l.m20228a(uuid, this.f16765g), m12595q(this.f16765g));
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p326e.C4451b.AbstractC4452a
        /* renamed from: d */
        public boolean mo12587d(String str) {
            return "ProtectionHeader".equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p326e.C4451b.AbstractC4452a
        /* renamed from: h */
        public void mo12597h(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f16763e = false;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p326e.C4451b.AbstractC4452a
        /* renamed from: n */
        public void mo12586n(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f16763e = true;
                this.f16764f = UUID.fromString(m12593s(xmlPullParser.getAttributeValue(null, "SystemID")));
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p326e.C4451b.AbstractC4452a
        /* renamed from: o */
        public void mo12596o(XmlPullParser xmlPullParser) {
            if (this.f16763e) {
                this.f16765g = Base64.decode(xmlPullParser.getText(), 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$d */
    /* loaded from: classes.dex */
    public static class C4455d extends AbstractC4452a {

        /* renamed from: e */
        private C2545v0 f16766e;

        public C4455d(AbstractC4452a abstractC4452a, String str) {
            super(abstractC4452a, str, "QualityLevel");
        }

        /* renamed from: q */
        private static List<byte[]> m12591q(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] m18448H = C2500p0.m18448H(str);
                byte[][] m18525i = C2482i.m18525i(m18448H);
                if (m18525i == null) {
                    arrayList.add(m18448H);
                } else {
                    Collections.addAll(arrayList, m18525i);
                }
            }
            return arrayList;
        }

        /* renamed from: r */
        private static String m12590r(String str) {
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

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p326e.C4451b.AbstractC4452a
        /* renamed from: b */
        public Object mo12588b() {
            return this.f16766e;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p326e.C4451b.AbstractC4452a
        /* renamed from: n */
        public void mo12586n(XmlPullParser xmlPullParser) {
            C2545v0.C2547b c2547b = new C2545v0.C2547b();
            String m12590r = m12590r(m12599m(xmlPullParser, "FourCC"));
            int intValue = ((Integer) m12607c("Type")).intValue();
            if (intValue == 2) {
                c2547b.m18039K("video/mp4").m18004j0(m12601k(xmlPullParser, "MaxWidth")).m18033Q(m12601k(xmlPullParser, "MaxHeight")).m18030T(m12591q(xmlPullParser.getAttributeValue(null, "CodecPrivateData")));
            } else if (intValue == 1) {
                if (m12590r == null) {
                    m12590r = "audio/mp4a-latm";
                }
                int m12601k = m12601k(xmlPullParser, "Channels");
                int m12601k2 = m12601k(xmlPullParser, "SamplingRate");
                List<byte[]> m12591q = m12591q(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                if (m12591q.isEmpty() && "audio/mp4a-latm".equals(m12590r)) {
                    m12591q = Collections.singletonList(C1728k.m21119a(m12601k2, m12601k));
                }
                c2547b.m18039K("audio/mp4").m18042H(m12601k).m18012f0(m12601k2).m18030T(m12591q);
            } else if (intValue == 3) {
                int i = 0;
                String str = (String) m12607c("Subtype");
                if (str != null) {
                    if (str.equals("CAPT")) {
                        i = 64;
                    } else if (str.equals("DESC")) {
                        i = 1024;
                    }
                }
                c2547b.m18039K("application/mp4").m18018c0(i);
            } else {
                c2547b.m18039K("application/mp4");
            }
            this.f16766e = c2547b.m18031S(xmlPullParser.getAttributeValue(null, "Index")).m18029U((String) m12607c("Name")).m18014e0(m12590r).m18043G(m12601k(xmlPullParser, "Bitrate")).m18028V((String) m12607c("Language")).m18045E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$e */
    /* loaded from: classes.dex */
    public static class C4456e extends AbstractC4452a {

        /* renamed from: f */
        private int f16768f;

        /* renamed from: g */
        private int f16769g;

        /* renamed from: h */
        private long f16770h;

        /* renamed from: i */
        private long f16771i;

        /* renamed from: j */
        private long f16772j;

        /* renamed from: l */
        private boolean f16774l;

        /* renamed from: k */
        private int f16773k = -1;

        /* renamed from: m */
        private C4448a.C4449a f16775m = null;

        /* renamed from: e */
        private final List<C4448a.C4450b> f16767e = new LinkedList();

        public C4456e(AbstractC4452a abstractC4452a, String str) {
            super(abstractC4452a, str, "SmoothStreamingMedia");
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p326e.C4451b.AbstractC4452a
        /* renamed from: a */
        public void mo12589a(Object obj) {
            if (obj instanceof C4448a.C4450b) {
                this.f16767e.add((C4448a.C4450b) obj);
            } else if (!(obj instanceof C4448a.C4449a)) {
            } else {
                C2469f.m18566f(this.f16775m == null);
                this.f16775m = (C4448a.C4449a) obj;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p326e.C4451b.AbstractC4452a
        /* renamed from: b */
        public Object mo12588b() {
            int size = this.f16767e.size();
            C4448a.C4450b[] c4450bArr = new C4448a.C4450b[size];
            this.f16767e.toArray(c4450bArr);
            if (this.f16775m != null) {
                C4448a.C4449a c4449a = this.f16775m;
                C1860t c1860t = new C1860t(new C1860t.C1862b(c4449a.f16739a, "video/mp4", c4449a.f16740b));
                for (int i = 0; i < size; i++) {
                    C4448a.C4450b c4450b = c4450bArr[i];
                    int i2 = c4450b.f16742a;
                    if (i2 == 2 || i2 == 1) {
                        C2545v0[] c2545v0Arr = c4450b.f16751j;
                        for (int i3 = 0; i3 < c2545v0Arr.length; i3++) {
                            c2545v0Arr[i3] = c2545v0Arr[i3].m18052n().m18038L(c1860t).m18045E();
                        }
                    }
                }
            }
            return new C4448a(this.f16768f, this.f16769g, this.f16770h, this.f16771i, this.f16772j, this.f16773k, this.f16774l, this.f16775m, c4450bArr);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p326e.C4451b.AbstractC4452a
        /* renamed from: n */
        public void mo12586n(XmlPullParser xmlPullParser) {
            this.f16768f = m12601k(xmlPullParser, "MajorVersion");
            this.f16769g = m12601k(xmlPullParser, "MinorVersion");
            this.f16770h = m12602j(xmlPullParser, "TimeScale", 10000000L);
            this.f16771i = m12600l(xmlPullParser, "Duration");
            this.f16772j = m12602j(xmlPullParser, "DVRWindowLength", 0L);
            this.f16773k = m12603i(xmlPullParser, "LookaheadCount", -1);
            this.f16774l = m12604g(xmlPullParser, "IsLive", false);
            m12598p("TimeScale", Long.valueOf(this.f16770h));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$f */
    /* loaded from: classes.dex */
    public static class C4457f extends AbstractC4452a {

        /* renamed from: e */
        private final String f16776e;

        /* renamed from: f */
        private final List<C2545v0> f16777f = new LinkedList();

        /* renamed from: g */
        private int f16778g;

        /* renamed from: h */
        private String f16779h;

        /* renamed from: i */
        private long f16780i;

        /* renamed from: j */
        private String f16781j;

        /* renamed from: k */
        private String f16782k;

        /* renamed from: l */
        private int f16783l;

        /* renamed from: m */
        private int f16784m;

        /* renamed from: n */
        private int f16785n;

        /* renamed from: o */
        private int f16786o;

        /* renamed from: p */
        private String f16787p;

        /* renamed from: q */
        private ArrayList<Long> f16788q;

        /* renamed from: r */
        private long f16789r;

        public C4457f(AbstractC4452a abstractC4452a, String str) {
            super(abstractC4452a, str, "StreamIndex");
            this.f16776e = str;
        }

        /* renamed from: q */
        private void m12585q(XmlPullParser xmlPullParser) {
            int m12583s = m12583s(xmlPullParser);
            this.f16778g = m12583s;
            m12598p("Type", Integer.valueOf(m12583s));
            this.f16779h = this.f16778g == 3 ? m12599m(xmlPullParser, "Subtype") : xmlPullParser.getAttributeValue(null, "Subtype");
            m12598p("Subtype", this.f16779h);
            this.f16781j = xmlPullParser.getAttributeValue(null, "Name");
            this.f16782k = m12599m(xmlPullParser, "Url");
            this.f16783l = m12603i(xmlPullParser, "MaxWidth", -1);
            this.f16784m = m12603i(xmlPullParser, "MaxHeight", -1);
            this.f16785n = m12603i(xmlPullParser, "DisplayWidth", -1);
            this.f16786o = m12603i(xmlPullParser, "DisplayHeight", -1);
            String attributeValue = xmlPullParser.getAttributeValue(null, "Language");
            this.f16787p = attributeValue;
            m12598p("Language", attributeValue);
            long m12603i = m12603i(xmlPullParser, "TimeScale", -1);
            this.f16780i = m12603i;
            if (m12603i == -1) {
                this.f16780i = ((Long) m12607c("TimeScale")).longValue();
            }
            this.f16788q = new ArrayList<>();
        }

        /* renamed from: r */
        private void m12584r(XmlPullParser xmlPullParser) {
            int size = this.f16788q.size();
            long m12602j = m12602j(xmlPullParser, C6817am.f26898aH, -9223372036854775807L);
            int i = 1;
            if (m12602j == -9223372036854775807L) {
                if (size == 0) {
                    m12602j = 0;
                } else if (this.f16789r == -1) {
                    throw new C1876h1("Unable to infer start time");
                } else {
                    m12602j = this.f16788q.get(size - 1).longValue() + this.f16789r;
                }
            }
            this.f16788q.add(Long.valueOf(m12602j));
            this.f16789r = m12602j(xmlPullParser, "d", -9223372036854775807L);
            long m12602j2 = m12602j(xmlPullParser, "r", 1L);
            if (m12602j2 <= 1 || this.f16789r != -9223372036854775807L) {
                while (true) {
                    long j = i;
                    if (j >= m12602j2) {
                        return;
                    }
                    this.f16788q.add(Long.valueOf((this.f16789r * j) + m12602j));
                    i++;
                }
            } else {
                throw new C1876h1("Repeated chunk with unspecified duration");
            }
        }

        /* renamed from: s */
        private int m12583s(XmlPullParser xmlPullParser) {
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
                throw new C1876h1(sb.toString());
            }
            throw new C4453b("Type");
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p326e.C4451b.AbstractC4452a
        /* renamed from: a */
        public void mo12589a(Object obj) {
            if (obj instanceof C2545v0) {
                this.f16777f.add((C2545v0) obj);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p326e.C4451b.AbstractC4452a
        /* renamed from: b */
        public Object mo12588b() {
            C2545v0[] c2545v0Arr = new C2545v0[this.f16777f.size()];
            this.f16777f.toArray(c2545v0Arr);
            return new C4448a.C4450b(this.f16776e, this.f16782k, this.f16778g, this.f16779h, this.f16780i, this.f16781j, this.f16783l, this.f16784m, this.f16785n, this.f16786o, this.f16787p, c2545v0Arr, this.f16788q, this.f16789r);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p326e.C4451b.AbstractC4452a
        /* renamed from: d */
        public boolean mo12587d(String str) {
            return C6817am.f26896aF.equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p326e.C4451b.AbstractC4452a
        /* renamed from: n */
        public void mo12586n(XmlPullParser xmlPullParser) {
            if (C6817am.f26896aF.equals(xmlPullParser.getName())) {
                m12584r(xmlPullParser);
            } else {
                m12585q(xmlPullParser);
            }
        }
    }

    public C4451b() {
        try {
            this.f16758a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4602h0.AbstractC4603a
    /* renamed from: b */
    public C4448a mo12103a(Uri uri, InputStream inputStream) {
        try {
            XmlPullParser newPullParser = this.f16758a.newPullParser();
            newPullParser.setInput(inputStream, null);
            return (C4448a) new C4456e(null, uri.toString()).m12605f(newPullParser);
        } catch (XmlPullParserException e) {
            throw new C1876h1(e);
        }
    }
}
