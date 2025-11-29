package com.google.android.exoplayer2.source.smoothstreaming.p322e;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.source.smoothstreaming.p322e.C4353a;
import com.google.android.exoplayer2.upstream.C4507h0;
import com.umeng.analytics.pro.C6448am;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.C1686k;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1935l;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1941p;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2440i;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b */
/* loaded from: classes.dex */
public class C4356b implements C4507h0.AbstractC4508a<C4353a> {

    /* renamed from: a */
    private final XmlPullParserFactory f16572a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4357a {

        /* renamed from: a */
        private final String f16573a;

        /* renamed from: b */
        private final String f16574b;

        /* renamed from: c */
        private final AbstractC4357a f16575c;

        /* renamed from: d */
        private final List<Pair<String, Object>> f16576d = new LinkedList();

        public AbstractC4357a(AbstractC4357a abstractC4357a, String str, String str2) {
            this.f16575c = abstractC4357a;
            this.f16573a = str;
            this.f16574b = str2;
        }

        /* renamed from: e */
        private AbstractC4357a m18938e(AbstractC4357a abstractC4357a, String str, String str2) {
            if ("QualityLevel".equals(str)) {
                return new C4360d(abstractC4357a, str2);
            }
            if ("Protection".equals(str)) {
                return new C4359c(abstractC4357a, str2);
            }
            if (!"StreamIndex".equals(str)) {
                return null;
            }
            return new C4362f(abstractC4357a, str2);
        }

        /* renamed from: a */
        protected void mo15328a(Object obj) {
        }

        /* renamed from: b */
        protected abstract Object mo15329b();

        /* renamed from: c */
        protected final Object mo15330c(String str) {
            for (int i = 0; i < this.f16576d.size(); i++) {
                Pair<String, Object> pair = this.f16576d.get(i);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            AbstractC4357a abstractC4357a = this.f16575c;
            if (abstractC4357a == null) {
                return null;
            }
            return abstractC4357a.mo15330c(str);
        }

        /* renamed from: d */
        protected boolean mo15331d(String str) {
            return false;
        }

        /* renamed from: f */
        public final Object mo15332f(XmlPullParser xmlPullParser) {
            boolean z = false;
            int i = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                if (eventType != 1) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        if (this.f16574b.equals(name)) {
                            mo15340n(xmlPullParser);
                            z = true;
                        } else if (z) {
                            if (i > 0) {
                                i++;
                            } else if (mo15331d(name)) {
                                mo15340n(xmlPullParser);
                            } else {
                                AbstractC4357a m18938e = m18938e(this, name, this.f16573a);
                                if (m18938e == null) {
                                    i = 1;
                                } else {
                                    mo15328a(m18938e.mo15332f(xmlPullParser));
                                }
                            }
                        }
                    } else if (eventType != 3) {
                        if (eventType == 4 && z && i == 0) {
                            mo15341o(xmlPullParser);
                        }
                    } else if (!z) {
                        continue;
                    } else if (i > 0) {
                        i--;
                    } else {
                        String name2 = xmlPullParser.getName();
                        mo15334h(xmlPullParser);
                        if (!mo15331d(name2)) {
                            return mo15329b();
                        }
                    }
                    xmlPullParser.next();
                } else {
                    return null;
                }
            }
        }

        /* renamed from: g */
        protected final boolean mo15333g(XmlPullParser xmlPullParser, String str, boolean z) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z;
        }

        /* renamed from: h */
        protected void mo15334h(XmlPullParser xmlPullParser) {
        }

        /* renamed from: i */
        protected final int mo15335i(XmlPullParser xmlPullParser, String str, int i) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Integer.parseInt(attributeValue);
                } catch (NumberFormatException e) {
                    throw new C1834h1(e);
                }
            }
            return i;
        }

        /* renamed from: j */
        protected final long mo15336j(XmlPullParser xmlPullParser, String str, long j) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Long.parseLong(attributeValue);
                } catch (NumberFormatException e) {
                    throw new C1834h1(e);
                }
            }
            return j;
        }

        /* renamed from: k */
        protected final int mo15337k(XmlPullParser xmlPullParser, String str) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Integer.parseInt(attributeValue);
                } catch (NumberFormatException e) {
                    throw new C1834h1(e);
                }
            }
            throw new C4358b(str);
        }

        /* renamed from: l */
        protected final long mo15338l(XmlPullParser xmlPullParser, String str) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Long.parseLong(attributeValue);
                } catch (NumberFormatException e) {
                    throw new C1834h1(e);
                }
            }
            throw new C4358b(str);
        }

        /* renamed from: m */
        protected final String mo15339m(XmlPullParser xmlPullParser, String str) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new C4358b(str);
        }

        /* renamed from: n */
        protected abstract void mo15340n(XmlPullParser xmlPullParser);

        /* renamed from: o */
        protected void mo15341o(XmlPullParser xmlPullParser) {
        }

        /* renamed from: p */
        protected final void mo15342p(String str, Object obj) {
            this.f16576d.add(Pair.create(str, obj));
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$b */
    /* loaded from: classes.dex */
    public static class C4358b extends C1834h1 {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C4358b(String str) {
            super(r3.length() != 0 ? "Missing required field: ".concat(r3) : new String("Missing required field: "));
            String valueOf = String.valueOf(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$c */
    /* loaded from: classes.dex */
    public static class C4359c extends AbstractC4357a {

        /* renamed from: e */
        private boolean f16577e;

        /* renamed from: f */
        private UUID f16578f;

        /* renamed from: g */
        private byte[] f16579g;

        public C4359c(AbstractC4357a abstractC4357a, String str) {
            super(abstractC4357a, str, "Protection");
        }

        /* renamed from: q */
        private static C1941p[] m18954q(byte[] bArr) {
            return new C1941p[]{new C1941p(true, null, 8, m18955r(bArr), 0, 0, null)};
        }

        /* renamed from: r */
        private static byte[] m18955r(byte[] bArr) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < bArr.length; i += 2) {
                sb.append((char) bArr[i]);
            }
            String sb2 = sb.toString();
            byte[] decode = Base64.decode(sb2.substring(sb2.indexOf("<KID>") + 5, sb2.indexOf("</KID>")), 0);
            m18957t(decode, 0, 3);
            m18957t(decode, 1, 2);
            m18957t(decode, 4, 5);
            m18957t(decode, 6, 7);
            return decode;
        }

        /* renamed from: s */
        private static String m18956s(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }

        /* renamed from: t */
        private static void m18957t(byte[] bArr, int i, int i2) {
            byte b = bArr[i];
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p322e.C4356b.AbstractC4357a
        /* renamed from: b */
        public Object mo15329b() {
            UUID uuid = this.f16578f;
            return new C4353a.C4354a(uuid, C1935l.m9356a(uuid, this.f16579g), m18954q(this.f16579g));
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p322e.C4356b.AbstractC4357a
        /* renamed from: d */
        public boolean mo15331d(String str) {
            return "ProtectionHeader".equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p322e.C4356b.AbstractC4357a
        /* renamed from: h */
        public void mo15334h(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f16577e = false;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p322e.C4356b.AbstractC4357a
        /* renamed from: n */
        public void mo15340n(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f16577e = true;
                this.f16578f = UUID.fromString(m18956s(xmlPullParser.getAttributeValue(null, "SystemID")));
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p322e.C4356b.AbstractC4357a
        /* renamed from: o */
        public void mo15341o(XmlPullParser xmlPullParser) {
            if (this.f16577e) {
                this.f16579g = Base64.decode(xmlPullParser.getText(), 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$d */
    /* loaded from: classes.dex */
    public static class C4360d extends AbstractC4357a {

        /* renamed from: e */
        private C2503v0 f16580e;

        public C4360d(AbstractC4357a abstractC4357a, String str) {
            super(abstractC4357a, str, "QualityLevel");
        }

        /* renamed from: q */
        private static List<byte[]> m18963q(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] m11908H = C2458p0.m11908H(str);
                byte[][] m11818i = C2440i.m11818i(m11908H);
                if (m11818i == null) {
                    arrayList.add(m11908H);
                } else {
                    Collections.addAll(arrayList, m11818i);
                }
            }
            return arrayList;
        }

        /* renamed from: r */
        private static String m18964r(String str) {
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

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p322e.C4356b.AbstractC4357a
        /* renamed from: b */
        public Object mo15329b() {
            return this.f16580e;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p322e.C4356b.AbstractC4357a
        /* renamed from: n */
        public void mo15340n(XmlPullParser xmlPullParser) {
            C2503v0.C2505b c2505b = new C2503v0.C2505b();
            String m18964r = m18964r(mo15339m(xmlPullParser, "FourCC"));
            int intValue = ((Integer) mo15330c("Type")).intValue();
            if (intValue == 2) {
                c2505b.mo9056K("video/mp4").mo9081j0(mo15337k(xmlPullParser, "MaxWidth")).mo9062Q(mo15337k(xmlPullParser, "MaxHeight")).mo9065T(m18963q(xmlPullParser.getAttributeValue(null, "CodecPrivateData")));
            } else if (intValue == 1) {
                if (m18964r == null) {
                    m18964r = "audio/mp4a-latm";
                }
                int mo15337k = mo15337k(xmlPullParser, "Channels");
                int mo15337k2 = mo15337k(xmlPullParser, "SamplingRate");
                List<byte[]> m18963q = m18963q(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                if (m18963q.isEmpty() && "audio/mp4a-latm".equals(m18964r)) {
                    m18963q = Collections.singletonList(C1686k.m8122a(mo15337k2, mo15337k));
                }
                c2505b.mo9056K("audio/mp4").mo9053H(mo15337k).mo9077f0(mo15337k2).mo9065T(m18963q);
            } else if (intValue == 3) {
                int i = 0;
                String str = (String) mo15330c("Subtype");
                if (str != null) {
                    if (str.equals("CAPT")) {
                        i = 64;
                    } else if (str.equals("DESC")) {
                        i = 1024;
                    }
                }
                c2505b.mo9056K("application/mp4").mo9074c0(i);
            } else {
                c2505b.mo9056K("application/mp4");
            }
            this.f16580e = c2505b.mo9064S(xmlPullParser.getAttributeValue(null, "Index")).mo9066U((String) mo15330c("Name")).mo9076e0(m18964r).mo9052G(mo15337k(xmlPullParser, "Bitrate")).mo9067V((String) mo15330c("Language")).mo9050E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$e */
    /* loaded from: classes.dex */
    public static class C4361e extends AbstractC4357a {

        /* renamed from: f */
        private int f16582f;

        /* renamed from: g */
        private int f16583g;

        /* renamed from: h */
        private long f16584h;

        /* renamed from: i */
        private long f16585i;

        /* renamed from: j */
        private long f16586j;

        /* renamed from: l */
        private boolean f16588l;

        /* renamed from: k */
        private int f16587k = -1;

        /* renamed from: m */
        private C4353a.C4354a f16589m = null;

        /* renamed from: e */
        private final List<C4353a.C4355b> f16581e = new LinkedList();

        public C4361e(AbstractC4357a abstractC4357a, String str) {
            super(abstractC4357a, str, "SmoothStreamingMedia");
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p322e.C4356b.AbstractC4357a
        /* renamed from: a */
        public void mo15328a(Object obj) {
            if (obj instanceof C4353a.C4355b) {
                this.f16581e.add((C4353a.C4355b) obj);
            } else if (!(obj instanceof C4353a.C4354a)) {
            } else {
                C2427f.m11767f(this.f16589m == null);
                this.f16589m = (C4353a.C4354a) obj;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p322e.C4356b.AbstractC4357a
        /* renamed from: b */
        public Object mo15329b() {
            int size = this.f16581e.size();
            C4353a.C4355b[] c4355bArr = new C4353a.C4355b[size];
            this.f16581e.toArray(c4355bArr);
            if (this.f16589m != null) {
                C4353a.C4354a c4354a = this.f16589m;
                C1818t c1818t = new C1818t(new C1818t.C1820b(c4354a.f16553a, "video/mp4", c4354a.f16554b));
                for (int i = 0; i < size; i++) {
                    C4353a.C4355b c4355b = c4355bArr[i];
                    int i2 = c4355b.f16556a;
                    if (i2 == 2 || i2 == 1) {
                        C2503v0[] c2503v0Arr = c4355b.f16565j;
                        for (int i3 = 0; i3 < c2503v0Arr.length; i3++) {
                            c2503v0Arr[i3] = c2503v0Arr[i3].mo9043l().mo9057L(c1818t).mo9050E();
                        }
                    }
                }
            }
            return new C4353a(this.f16582f, this.f16583g, this.f16584h, this.f16585i, this.f16586j, this.f16587k, this.f16588l, this.f16589m, c4355bArr);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p322e.C4356b.AbstractC4357a
        /* renamed from: n */
        public void mo15340n(XmlPullParser xmlPullParser) {
            this.f16582f = mo15337k(xmlPullParser, "MajorVersion");
            this.f16583g = mo15337k(xmlPullParser, "MinorVersion");
            this.f16584h = mo15336j(xmlPullParser, "TimeScale", 10000000L);
            this.f16585i = mo15338l(xmlPullParser, "Duration");
            this.f16586j = mo15336j(xmlPullParser, "DVRWindowLength", 0L);
            this.f16587k = mo15335i(xmlPullParser, "LookaheadCount", -1);
            this.f16588l = mo15333g(xmlPullParser, "IsLive", false);
            mo15342p("TimeScale", Long.valueOf(this.f16584h));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.b$f */
    /* loaded from: classes.dex */
    public static class C4362f extends AbstractC4357a {

        /* renamed from: e */
        private final String f16590e;

        /* renamed from: f */
        private final List<C2503v0> f16591f = new LinkedList();

        /* renamed from: g */
        private int f16592g;

        /* renamed from: h */
        private String f16593h;

        /* renamed from: i */
        private long f16594i;

        /* renamed from: j */
        private String f16595j;

        /* renamed from: k */
        private String f16596k;

        /* renamed from: l */
        private int f16597l;

        /* renamed from: m */
        private int f16598m;

        /* renamed from: n */
        private int f16599n;

        /* renamed from: o */
        private int f16600o;

        /* renamed from: p */
        private String f16601p;

        /* renamed from: q */
        private ArrayList<Long> f16602q;

        /* renamed from: r */
        private long f16603r;

        public C4362f(AbstractC4357a abstractC4357a, String str) {
            super(abstractC4357a, str, "StreamIndex");
            this.f16590e = str;
        }

        /* renamed from: q */
        private void m18970q(XmlPullParser xmlPullParser) {
            int m18972s = m18972s(xmlPullParser);
            this.f16592g = m18972s;
            mo15342p("Type", Integer.valueOf(m18972s));
            this.f16593h = this.f16592g == 3 ? mo15339m(xmlPullParser, "Subtype") : xmlPullParser.getAttributeValue(null, "Subtype");
            mo15342p("Subtype", this.f16593h);
            this.f16595j = xmlPullParser.getAttributeValue(null, "Name");
            this.f16596k = mo15339m(xmlPullParser, "Url");
            this.f16597l = mo15335i(xmlPullParser, "MaxWidth", -1);
            this.f16598m = mo15335i(xmlPullParser, "MaxHeight", -1);
            this.f16599n = mo15335i(xmlPullParser, "DisplayWidth", -1);
            this.f16600o = mo15335i(xmlPullParser, "DisplayHeight", -1);
            String attributeValue = xmlPullParser.getAttributeValue(null, "Language");
            this.f16601p = attributeValue;
            mo15342p("Language", attributeValue);
            long mo15335i = mo15335i(xmlPullParser, "TimeScale", -1);
            this.f16594i = mo15335i;
            if (mo15335i == -1) {
                this.f16594i = ((Long) mo15330c("TimeScale")).longValue();
            }
            this.f16602q = new ArrayList<>();
        }

        /* renamed from: r */
        private void m18971r(XmlPullParser xmlPullParser) {
            int size = this.f16602q.size();
            long mo15336j = mo15336j(xmlPullParser, C6448am.f23979aH, -9223372036854775807L);
            int i = 1;
            if (mo15336j == -9223372036854775807L) {
                if (size == 0) {
                    mo15336j = 0;
                } else if (this.f16603r == -1) {
                    throw new C1834h1("Unable to infer start time");
                } else {
                    mo15336j = this.f16602q.get(size - 1).longValue() + this.f16603r;
                }
            }
            this.f16602q.add(Long.valueOf(mo15336j));
            this.f16603r = mo15336j(xmlPullParser, "d", -9223372036854775807L);
            long mo15336j2 = mo15336j(xmlPullParser, "r", 1L);
            if (mo15336j2 <= 1 || this.f16603r != -9223372036854775807L) {
                while (true) {
                    long j = i;
                    if (j >= mo15336j2) {
                        return;
                    }
                    this.f16602q.add(Long.valueOf((this.f16603r * j) + mo15336j));
                    i++;
                }
            } else {
                throw new C1834h1("Repeated chunk with unspecified duration");
            }
        }

        /* renamed from: s */
        private int m18972s(XmlPullParser xmlPullParser) {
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
                throw new C1834h1(sb.toString());
            }
            throw new C4358b("Type");
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p322e.C4356b.AbstractC4357a
        /* renamed from: a */
        public void mo15328a(Object obj) {
            if (obj instanceof C2503v0) {
                this.f16591f.add((C2503v0) obj);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p322e.C4356b.AbstractC4357a
        /* renamed from: b */
        public Object mo15329b() {
            C2503v0[] c2503v0Arr = new C2503v0[this.f16591f.size()];
            this.f16591f.toArray(c2503v0Arr);
            return new C4353a.C4355b(this.f16590e, this.f16596k, this.f16592g, this.f16593h, this.f16594i, this.f16595j, this.f16597l, this.f16598m, this.f16599n, this.f16600o, this.f16601p, c2503v0Arr, this.f16602q, this.f16603r);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p322e.C4356b.AbstractC4357a
        /* renamed from: d */
        public boolean mo15331d(String str) {
            return C6448am.f23977aF.equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.p322e.C4356b.AbstractC4357a
        /* renamed from: n */
        public void mo15340n(XmlPullParser xmlPullParser) {
            if (C6448am.f23977aF.equals(xmlPullParser.getName())) {
                m18971r(xmlPullParser);
            } else {
                m18970q(xmlPullParser);
            }
        }
    }

    public C4356b() {
        try {
            this.f16572a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4507h0.AbstractC4508a
    /* renamed from: b */
    public C4353a mo8204a(Uri uri, InputStream inputStream) {
        try {
            XmlPullParser newPullParser = this.f16572a.newPullParser();
            newPullParser.setInput(inputStream, null);
            return (C4353a) new C4361e(null, uri.toString()).mo15332f(newPullParser);
        } catch (XmlPullParserException e) {
            throw new C1834h1(e);
        }
    }
}
