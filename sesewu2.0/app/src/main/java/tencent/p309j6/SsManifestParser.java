package tencent.p309j6;

import android.net.Uri;
import android.util.Base64;
import android.util.Pair;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import tencent.p056b5.DrmInitData;
import tencent.p195fg.KHUtil;
import tencent.p309j6.SsManifest;
import tencent.p339k5.TrackEncryptionBox;
import tencent.p583s1.outline;
import tencent.p676v1.C5708a;
import tencent.p679v4.Format;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p712w6.ParsingLoadable;
import tencent.p741x4.AacUtil;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.j6.b */
/* loaded from: classes.dex */
public class SsManifestParser implements ParsingLoadable.AbstractC6151a<SsManifest> {

    /* renamed from: a */
    public final XmlPullParserFactory f11564a;

    /* compiled from: SsManifestParser.java */
    /* renamed from: tencent.j6.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2594a {

        /* renamed from: a */
        public final String f11565a;

        /* renamed from: b */
        public final String f11566b;

        /* renamed from: c */
        public final AbstractC2594a f11567c;

        /* renamed from: d */
        public final List<Pair<String, Object>> f11568d = new LinkedList();

        public AbstractC2594a(AbstractC2594a aVar, String str, String str2) {
            this.f11567c = aVar;
            this.f11565a = str;
            this.f11566b = str2;
        }

        /* renamed from: a */
        public void mo7808a(Object obj) {
        }

        /* renamed from: b */
        public abstract Object mo7807b();

        /* renamed from: c */
        public final Object m7818c(String str) {
            for (int i = 0; i < this.f11568d.size(); i++) {
                Pair<String, Object> pair = this.f11568d.get(i);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            AbstractC2594a aVar = this.f11567c;
            if (aVar == null) {
                return null;
            }
            return aVar.m7818c(str);
        }

        /* renamed from: d */
        public boolean mo7806d(String str) {
            return false;
        }

        /* renamed from: e */
        public final Object m7817e(XmlPullParser xmlPullParser) {
            boolean z = false;
            int i = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                AbstractC2594a aVar = null;
                if (eventType == 1) {
                    return null;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (this.f11566b.equals(name)) {
                        mo7805k(xmlPullParser);
                        z = true;
                    } else if (z) {
                        if (i > 0) {
                            i++;
                        } else if (mo7806d(name)) {
                            mo7805k(xmlPullParser);
                        } else {
                            String str = this.f11565a;
                            if ("QualityLevel".equals(name)) {
                                aVar = new C2597d(this, str);
                            } else if ("Protection".equals(name)) {
                                aVar = new C2596c(this, str);
                            } else if ("StreamIndex".equals(name)) {
                                aVar = new C2599f(this, str);
                            }
                            if (aVar == null) {
                                i = 1;
                            } else {
                                mo7808a(aVar.m7817e(xmlPullParser));
                            }
                        }
                    }
                } else if (eventType != 3) {
                    if (eventType == 4 && z && i == 0) {
                        mo7811l(xmlPullParser);
                    }
                } else if (!z) {
                    continue;
                } else if (i > 0) {
                    i--;
                } else {
                    String name2 = xmlPullParser.getName();
                    mo7812f(xmlPullParser);
                    if (!mo7806d(name2)) {
                        return mo7807b();
                    }
                }
                xmlPullParser.next();
            }
        }

        /* renamed from: f */
        public void mo7812f(XmlPullParser xmlPullParser) {
        }

        /* renamed from: g */
        public final int m7816g(XmlPullParser xmlPullParser, String str, int i) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return i;
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e) {
                throw new ParserException(e);
            }
        }

        /* renamed from: h */
        public final long m7815h(XmlPullParser xmlPullParser, String str, long j) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return j;
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e) {
                throw new ParserException(e);
            }
        }

        /* renamed from: i */
        public final int m7814i(XmlPullParser xmlPullParser, String str) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Integer.parseInt(attributeValue);
                } catch (NumberFormatException e) {
                    throw new ParserException(e);
                }
            } else {
                throw new C2595b(str);
            }
        }

        /* renamed from: j */
        public final String m7813j(XmlPullParser xmlPullParser, String str) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new C2595b(str);
        }

        /* renamed from: k */
        public abstract void mo7805k(XmlPullParser xmlPullParser);

        /* renamed from: l */
        public void mo7811l(XmlPullParser xmlPullParser) {
        }
    }

    /* compiled from: SsManifestParser.java */
    /* renamed from: tencent.j6.b$b */
    /* loaded from: classes.dex */
    public static class C2595b extends ParserException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C2595b(java.lang.String r3) {
            /*
                r2 = this;
                java.lang.String r3 = java.lang.String.valueOf(r3)
                int r0 = r3.length()
                java.lang.String r1 = "Missing required field: "
                if (r0 == 0) goto L11
                java.lang.String r3 = r1.concat(r3)
                goto L16
            L11:
                java.lang.String r3 = new java.lang.String
                r3.<init>(r1)
            L16:
                r2.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p309j6.SsManifestParser.C2595b.<init>(java.lang.String):void");
        }
    }

    /* compiled from: SsManifestParser.java */
    /* renamed from: tencent.j6.b$c */
    /* loaded from: classes.dex */
    public static class C2596c extends AbstractC2594a {

        /* renamed from: e */
        public boolean f11569e;

        /* renamed from: f */
        public UUID f11570f;

        /* renamed from: g */
        public byte[] f11571g;

        public C2596c(AbstractC2594a aVar, String str) {
            super(aVar, str, "Protection");
        }

        /* renamed from: m */
        public static void m7810m(byte[] bArr, int i, int i2) {
            byte b = bArr[i];
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }

        @Override // tencent.p309j6.SsManifestParser.AbstractC2594a
        /* renamed from: b */
        public Object mo7807b() {
            UUID uuid = this.f11570f;
            byte[] C = C5708a.m2934C(uuid, this.f11571g);
            byte[] bArr = this.f11571g;
            TrackEncryptionBox[] nVarArr = new TrackEncryptionBox[1];
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < bArr.length; i += 2) {
                sb.append((char) bArr[i]);
            }
            String sb2 = sb.toString();
            byte[] decode = Base64.decode(sb2.substring(sb2.indexOf("<KID>") + 5, sb2.indexOf("</KID>")), 0);
            m7810m(decode, 0, 3);
            byte b = decode[1];
            decode[1] = decode[2];
            decode[2] = b;
            byte b2 = decode[4];
            decode[4] = decode[5];
            decode[5] = b2;
            byte b3 = decode[6];
            decode[6] = decode[7];
            decode[7] = b3;
            nVarArr[0] = new TrackEncryptionBox(true, null, 8, decode, 0, 0, null);
            return new SsManifest.C2592a(uuid, C, nVarArr);
        }

        @Override // tencent.p309j6.SsManifestParser.AbstractC2594a
        /* renamed from: d */
        public boolean mo7806d(String str) {
            return "ProtectionHeader".equals(str);
        }

        @Override // tencent.p309j6.SsManifestParser.AbstractC2594a
        /* renamed from: f */
        public void mo7812f(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f11569e = false;
            }
        }

        @Override // tencent.p309j6.SsManifestParser.AbstractC2594a
        /* renamed from: k */
        public void mo7805k(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f11569e = true;
                String attributeValue = xmlPullParser.getAttributeValue(null, "SystemID");
                if (attributeValue.charAt(0) == '{' && attributeValue.charAt(attributeValue.length() - 1) == '}') {
                    attributeValue = attributeValue.substring(1, attributeValue.length() - 1);
                }
                this.f11570f = UUID.fromString(attributeValue);
            }
        }

        @Override // tencent.p309j6.SsManifestParser.AbstractC2594a
        /* renamed from: l */
        public void mo7811l(XmlPullParser xmlPullParser) {
            if (this.f11569e) {
                this.f11571g = Base64.decode(xmlPullParser.getText(), 0);
            }
        }
    }

    /* compiled from: SsManifestParser.java */
    /* renamed from: tencent.j6.b$d */
    /* loaded from: classes.dex */
    public static class C2597d extends AbstractC2594a {

        /* renamed from: e */
        public Format f11572e;

        public C2597d(AbstractC2594a aVar, String str) {
            super(aVar, str, "QualityLevel");
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
            continue;
         */
        /* renamed from: m */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static java.util.List<byte[]> m7809m(java.lang.String r10) {
            /*
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                boolean r1 = android.text.TextUtils.isEmpty(r10)
                if (r1 != 0) goto La5
                int r1 = tencent.p774y6.C6958m0.f26345a
                int r1 = r10.length()
                int r1 = r1 / 2
                byte[] r2 = new byte[r1]
                r3 = 0
                r4 = r3
            L17:
                if (r4 >= r1) goto L38
                int r5 = r4 * 2
                char r6 = r10.charAt(r5)
                r7 = 16
                int r6 = java.lang.Character.digit(r6, r7)
                int r6 = r6 << 4
                int r5 = r5 + 1
                char r5 = r10.charAt(r5)
                int r5 = java.lang.Character.digit(r5, r7)
                int r5 = r5 + r6
                byte r5 = (byte) r5
                r2[r4] = r5
                int r4 = r4 + 1
                goto L17
            L38:
                boolean r10 = tencent.p774y6.CodecSpecificDataUtil.m679c(r2, r3)
                if (r10 != 0) goto L40
                r10 = 0
                goto L9c
            L40:
                java.util.ArrayList r10 = new java.util.ArrayList
                r10.<init>()
                r4 = r3
            L46:
                java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
                r10.add(r5)
                byte[] r5 = tencent.p774y6.CodecSpecificDataUtil.f26322a
                int r6 = r5.length
                int r4 = r4 + r6
                int r5 = r5.length
                int r5 = r1 - r5
            L54:
                r6 = -1
                if (r4 > r5) goto L61
                boolean r7 = tencent.p774y6.CodecSpecificDataUtil.m679c(r2, r4)
                if (r7 == 0) goto L5e
                goto L62
            L5e:
                int r4 = r4 + 1
                goto L54
            L61:
                r4 = r6
            L62:
                if (r4 != r6) goto L46
                int r4 = r10.size()
                byte[][] r4 = new byte[r4]
                r5 = r3
            L6b:
                int r7 = r10.size()
                if (r5 >= r7) goto L9b
                java.lang.Object r7 = r10.get(r5)
                java.lang.Integer r7 = (java.lang.Integer) r7
                int r7 = r7.intValue()
                int r8 = r10.size()
                int r8 = r8 + r6
                if (r5 >= r8) goto L8f
                int r8 = r5 + 1
                java.lang.Object r8 = r10.get(r8)
                java.lang.Integer r8 = (java.lang.Integer) r8
                int r8 = r8.intValue()
                goto L90
            L8f:
                r8 = r1
            L90:
                int r8 = r8 - r7
                byte[] r9 = new byte[r8]
                java.lang.System.arraycopy(r2, r7, r9, r3, r8)
                r4[r5] = r9
                int r5 = r5 + 1
                goto L6b
            L9b:
                r10 = r4
            L9c:
                if (r10 != 0) goto La2
                r0.add(r2)
                goto La5
            La2:
                java.util.Collections.addAll(r0, r10)
            La5:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p309j6.SsManifestParser.C2597d.m7809m(java.lang.String):java.util.List");
        }

        @Override // tencent.p309j6.SsManifestParser.AbstractC2594a
        /* renamed from: b */
        public Object mo7807b() {
            return this.f11572e;
        }

        @Override // tencent.p309j6.SsManifestParser.AbstractC2594a
        /* renamed from: k */
        public void mo7805k(XmlPullParser xmlPullParser) {
            String str;
            Format.C5784b bVar = new Format.C5784b();
            String j = m7813j(xmlPullParser, "FourCC");
            if (j.equalsIgnoreCase("H264") || j.equalsIgnoreCase("X264") || j.equalsIgnoreCase("AVC1") || j.equalsIgnoreCase("DAVC")) {
                str = "video/avc";
            } else if (j.equalsIgnoreCase("AAC") || j.equalsIgnoreCase("AACL") || j.equalsIgnoreCase("AACH") || j.equalsIgnoreCase("AACP")) {
                str = "audio/mp4a-latm";
            } else if (j.equalsIgnoreCase("TTML") || j.equalsIgnoreCase("DFXP")) {
                str = "application/ttml+xml";
            } else if (j.equalsIgnoreCase("ac-3") || j.equalsIgnoreCase("dac3")) {
                str = "audio/ac3";
            } else if (j.equalsIgnoreCase("ec-3") || j.equalsIgnoreCase("dec3")) {
                str = "audio/eac3";
            } else if (j.equalsIgnoreCase("dtsc")) {
                str = "audio/vnd.dts";
            } else if (j.equalsIgnoreCase("dtsh") || j.equalsIgnoreCase("dtsl")) {
                str = "audio/vnd.dts.hd";
            } else if (j.equalsIgnoreCase("dtse")) {
                str = "audio/vnd.dts.hd;profile=lbr";
            } else {
                str = j.equalsIgnoreCase("opus") ? "audio/opus" : null;
            }
            int intValue = ((Integer) m7818c("Type")).intValue();
            if (intValue == 2) {
                List<byte[]> m = m7809m(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                bVar.f22233j = "video/mp4";
                bVar.f22239p = m7814i(xmlPullParser, "MaxWidth");
                bVar.f22240q = m7814i(xmlPullParser, "MaxHeight");
                bVar.f22236m = m;
            } else if (intValue == 1) {
                if (str == null) {
                    str = "audio/mp4a-latm";
                }
                int i = m7814i(xmlPullParser, "Channels");
                int i2 = m7814i(xmlPullParser, "SamplingRate");
                List<byte[]> m2 = m7809m(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                if (((ArrayList) m2).isEmpty() && "audio/mp4a-latm".equals(str)) {
                    m2 = Collections.singletonList(AacUtil.m1438a(i2, i));
                }
                bVar.f22233j = "audio/mp4";
                bVar.f22247x = i;
                bVar.f22248y = i2;
                bVar.f22236m = m2;
            } else if (intValue == 3) {
                int i3 = 0;
                String str2 = (String) m7818c("Subtype");
                if (str2 != null) {
                    if (str2.equals("CAPT")) {
                        i3 = 64;
                    } else if (str2.equals("DESC")) {
                        i3 = 1024;
                    }
                }
                bVar.f22233j = "application/mp4";
                bVar.f22228e = i3;
            } else {
                bVar.f22233j = "application/mp4";
            }
            bVar.f22224a = xmlPullParser.getAttributeValue(null, "Index");
            bVar.f22225b = (String) m7818c("Name");
            bVar.f22234k = str;
            bVar.f22229f = m7814i(xmlPullParser, "Bitrate");
            bVar.f22226c = (String) m7818c("Language");
            this.f11572e = bVar.m2579a();
        }
    }

    /* compiled from: SsManifestParser.java */
    /* renamed from: tencent.j6.b$e */
    /* loaded from: classes.dex */
    public static class C2598e extends AbstractC2594a {

        /* renamed from: f */
        public int f11574f;

        /* renamed from: g */
        public int f11575g;

        /* renamed from: h */
        public long f11576h;

        /* renamed from: i */
        public long f11577i;

        /* renamed from: j */
        public long f11578j;

        /* renamed from: l */
        public boolean f11580l;

        /* renamed from: k */
        public int f11579k = -1;

        /* renamed from: m */
        public SsManifest.C2592a f11581m = null;

        /* renamed from: e */
        public final List<SsManifest.C2593b> f11573e = new LinkedList();

        public C2598e(AbstractC2594a aVar, String str) {
            super(null, str, "SmoothStreamingMedia");
        }

        @Override // tencent.p309j6.SsManifestParser.AbstractC2594a
        /* renamed from: a */
        public void mo7808a(Object obj) {
            if (obj instanceof SsManifest.C2593b) {
                this.f11573e.add((SsManifest.C2593b) obj);
            } else if (obj instanceof SsManifest.C2592a) {
                C5817h0.m2426r(this.f11581m == null);
                this.f11581m = (SsManifest.C2592a) obj;
            }
        }

        @Override // tencent.p309j6.SsManifestParser.AbstractC2594a
        /* renamed from: b */
        public Object mo7807b() {
            int size = this.f11573e.size();
            SsManifest.C2593b[] bVarArr = new SsManifest.C2593b[size];
            this.f11573e.toArray(bVarArr);
            SsManifest.C2592a aVar = this.f11581m;
            if (aVar != null) {
                DrmInitData uVar = new DrmInitData(null, true, new DrmInitData.C1027b(aVar.f11545a, null, "video/mp4", aVar.f11546b));
                for (int i = 0; i < size; i++) {
                    SsManifest.C2593b bVar = bVarArr[i];
                    int i2 = bVar.f11548a;
                    if (i2 == 2 || i2 == 1) {
                        Format[] y0VarArr = bVar.f11557j;
                        for (int i3 = 0; i3 < y0VarArr.length; i3++) {
                            Format.C5784b a = y0VarArr[i3].m2584a();
                            a.f22237n = uVar;
                            y0VarArr[i3] = a.m2579a();
                        }
                    }
                }
            }
            return new SsManifest(this.f11574f, this.f11575g, this.f11576h, this.f11577i, this.f11578j, this.f11579k, this.f11580l, this.f11581m, bVarArr);
        }

        @Override // tencent.p309j6.SsManifestParser.AbstractC2594a
        /* renamed from: k */
        public void mo7805k(XmlPullParser xmlPullParser) {
            this.f11574f = m7814i(xmlPullParser, "MajorVersion");
            this.f11575g = m7814i(xmlPullParser, "MinorVersion");
            this.f11576h = m7815h(xmlPullParser, "TimeScale", 10000000L);
            String attributeValue = xmlPullParser.getAttributeValue(null, "Duration");
            if (attributeValue != null) {
                try {
                    this.f11577i = Long.parseLong(attributeValue);
                    this.f11578j = m7815h(xmlPullParser, "DVRWindowLength", 0L);
                    this.f11579k = m7816g(xmlPullParser, "LookaheadCount", -1);
                    boolean z = false;
                    String attributeValue2 = xmlPullParser.getAttributeValue(null, "IsLive");
                    if (attributeValue2 != null) {
                        z = Boolean.parseBoolean(attributeValue2);
                    }
                    this.f11580l = z;
                    this.f11568d.add(Pair.create("TimeScale", Long.valueOf(this.f11576h)));
                } catch (NumberFormatException e) {
                    throw new ParserException(e);
                }
            } else {
                throw new C2595b("Duration");
            }
        }
    }

    /* compiled from: SsManifestParser.java */
    /* renamed from: tencent.j6.b$f */
    /* loaded from: classes.dex */
    public static class C2599f extends AbstractC2594a {

        /* renamed from: e */
        public final String f11582e;

        /* renamed from: f */
        public final List<Format> f11583f = new LinkedList();

        /* renamed from: g */
        public int f11584g;

        /* renamed from: h */
        public String f11585h;

        /* renamed from: i */
        public long f11586i;

        /* renamed from: j */
        public String f11587j;

        /* renamed from: k */
        public String f11588k;

        /* renamed from: l */
        public int f11589l;

        /* renamed from: m */
        public int f11590m;

        /* renamed from: n */
        public int f11591n;

        /* renamed from: o */
        public int f11592o;

        /* renamed from: p */
        public String f11593p;

        /* renamed from: q */
        public ArrayList<Long> f11594q;

        /* renamed from: r */
        public long f11595r;

        public C2599f(AbstractC2594a aVar, String str) {
            super(aVar, str, "StreamIndex");
            this.f11582e = str;
        }

        @Override // tencent.p309j6.SsManifestParser.AbstractC2594a
        /* renamed from: a */
        public void mo7808a(Object obj) {
            if (obj instanceof Format) {
                this.f11583f.add((Format) obj);
            }
        }

        @Override // tencent.p309j6.SsManifestParser.AbstractC2594a
        /* renamed from: b */
        public Object mo7807b() {
            String str;
            String str2;
            String str3;
            Format[] y0VarArr = new Format[this.f11583f.size()];
            this.f11583f.toArray(y0VarArr);
            String str4 = this.f11582e;
            String str5 = this.f11588k;
            int i = this.f11584g;
            String str6 = this.f11585h;
            long j = this.f11586i;
            String str7 = this.f11587j;
            int i2 = this.f11589l;
            int i3 = this.f11590m;
            int i4 = this.f11591n;
            int i5 = this.f11592o;
            String str8 = this.f11593p;
            ArrayList<Long> arrayList = this.f11594q;
            long j2 = this.f11595r;
            int i6 = C6958m0.f26345a;
            int size = arrayList.size();
            long[] jArr = new long[size];
            int i7 = (j > 1000000L ? 1 : (j == 1000000L ? 0 : -1));
            if (i7 < 0 || j % 1000000 != 0) {
                str = str7;
                if (i7 >= 0 || 1000000 % j != 0) {
                    str2 = str6;
                    str3 = str8;
                    double d = 1000000 / j;
                    for (int i8 = 0; i8 < size; i8++) {
                        arrayList = arrayList;
                        jArr[i8] = (long) (arrayList.get(i8).longValue() * d);
                    }
                    return new SsManifest.C2593b(str4, str5, i, str2, j, str, i2, i3, i4, i5, str3, y0VarArr, arrayList, jArr, C6958m0.m637P(j2, 1000000L, j));
                }
                long j3 = 1000000 / j;
                for (int i9 = 0; i9 < size; i9++) {
                    jArr[i9] = arrayList.get(i9).longValue() * j3;
                }
            } else {
                long j4 = j / 1000000;
                str = str7;
                for (int i10 = 0; i10 < size; i10++) {
                    jArr[i10] = arrayList.get(i10).longValue() / j4;
                }
            }
            str2 = str6;
            str3 = str8;
            return new SsManifest.C2593b(str4, str5, i, str2, j, str, i2, i3, i4, i5, str3, y0VarArr, arrayList, jArr, C6958m0.m637P(j2, 1000000L, j));
        }

        @Override // tencent.p309j6.SsManifestParser.AbstractC2594a
        /* renamed from: d */
        public boolean mo7806d(String str) {
            return KHUtil.f9281a.equals(str);
        }

        @Override // tencent.p309j6.SsManifestParser.AbstractC2594a
        /* renamed from: k */
        public void mo7805k(XmlPullParser xmlPullParser) {
            int i = 1;
            if (KHUtil.f9281a.equals(xmlPullParser.getName())) {
                int size = this.f11594q.size();
                long h = m7815h(xmlPullParser, UMCommonContent.f4355ar, -9223372036854775807L);
                if (h == -9223372036854775807L) {
                    if (size == 0) {
                        h = 0;
                    } else if (this.f11595r != -1) {
                        h = this.f11595r + this.f11594q.get(size - 1).longValue();
                    } else {
                        throw new ParserException("Unable to infer start time");
                    }
                }
                this.f11594q.add(Long.valueOf(h));
                this.f11595r = m7815h(xmlPullParser, UMCommonContent.f4350am, -9223372036854775807L);
                long h2 = m7815h(xmlPullParser, "r", 1L);
                if (h2 <= 1 || this.f11595r != -9223372036854775807L) {
                    while (true) {
                        long j = i;
                        if (j < h2) {
                            this.f11594q.add(Long.valueOf((this.f11595r * j) + h));
                            i++;
                        } else {
                            return;
                        }
                    }
                } else {
                    throw new ParserException("Repeated chunk with unspecified duration");
                }
            } else {
                String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
                if (attributeValue != null) {
                    if (!"audio".equalsIgnoreCase(attributeValue)) {
                        if ("video".equalsIgnoreCase(attributeValue)) {
                            i = 2;
                        } else if ("text".equalsIgnoreCase(attributeValue)) {
                            i = 3;
                        } else {
                            throw new ParserException(outline.m3603s(attributeValue.length() + 19, "Invalid key value[", attributeValue, "]"));
                        }
                    }
                    this.f11584g = i;
                    this.f11568d.add(Pair.create("Type", Integer.valueOf(i)));
                    if (this.f11584g == 3) {
                        this.f11585h = m7813j(xmlPullParser, "Subtype");
                    } else {
                        this.f11585h = xmlPullParser.getAttributeValue(null, "Subtype");
                    }
                    this.f11568d.add(Pair.create("Subtype", this.f11585h));
                    this.f11587j = xmlPullParser.getAttributeValue(null, "Name");
                    this.f11588k = m7813j(xmlPullParser, "Url");
                    this.f11589l = m7816g(xmlPullParser, "MaxWidth", -1);
                    this.f11590m = m7816g(xmlPullParser, "MaxHeight", -1);
                    this.f11591n = m7816g(xmlPullParser, "DisplayWidth", -1);
                    this.f11592o = m7816g(xmlPullParser, "DisplayHeight", -1);
                    String attributeValue2 = xmlPullParser.getAttributeValue(null, "Language");
                    this.f11593p = attributeValue2;
                    this.f11568d.add(Pair.create("Language", attributeValue2));
                    long g = m7816g(xmlPullParser, "TimeScale", -1);
                    this.f11586i = g;
                    if (g == -1) {
                        this.f11586i = ((Long) m7818c("TimeScale")).longValue();
                    }
                    this.f11594q = new ArrayList<>();
                    return;
                }
                throw new C2595b("Type");
            }
        }
    }

    public SsManifestParser() {
        try {
            this.f11564a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    @Override // tencent.p712w6.ParsingLoadable.AbstractC6151a
    /* renamed from: a */
    public SsManifest mo752a(Uri uri, InputStream inputStream) {
        try {
            XmlPullParser newPullParser = this.f11564a.newPullParser();
            newPullParser.setInput(inputStream, null);
            return (SsManifest) new C2598e(null, uri.toString()).m7817e(newPullParser);
        } catch (XmlPullParserException e) {
            throw new ParserException(e);
        }
    }
}
