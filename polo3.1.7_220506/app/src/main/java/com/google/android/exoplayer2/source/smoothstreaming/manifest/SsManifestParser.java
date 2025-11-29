package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p067e.p170j.p171a.p172a.p179m0.p184v.PsshAtomUtil;
import p067e.p170j.p171a.p172a.p196r0.p203l0.p204f.SsManifest;
import p067e.p170j.p171a.p172a.p217v0.ParsingLoadable;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.CodecSpecificDataUtil;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.PhotoMetadataUtils;

/* loaded from: classes.dex */
public class SsManifestParser implements ParsingLoadable.AbstractC4630a<SsManifest> {

    /* renamed from: b */
    public final XmlPullParserFactory f3521b;

    /* loaded from: classes.dex */
    public static class MissingFieldException extends ParserException {
        public MissingFieldException(String str) {
            super("Missing required field: " + str);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$b */
    /* loaded from: classes.dex */
    public static class C1482b extends AbstractC1481a {

        /* renamed from: e */
        public boolean f3526e;

        /* renamed from: f */
        public UUID f3527f;

        /* renamed from: g */
        public byte[] f3528g;

        public C1482b(AbstractC1481a aVar, String str) {
            super(aVar, str, "Protection");
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC1481a
        /* renamed from: a */
        public Object mo19075a() {
            UUID uuid = this.f3527f;
            return new SsManifest.C4559a(uuid, PsshAtomUtil.m8065a(uuid, this.f3528g));
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC1481a
        /* renamed from: b */
        public boolean mo19073b(String str) {
            return "ProtectionHeader".equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC1481a
        /* renamed from: c */
        public void mo19072c(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f3526e = true;
                this.f3527f = UUID.fromString(m19079c(xmlPullParser.getAttributeValue(null, "SystemID")));
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC1481a
        /* renamed from: d */
        public void mo19078d(XmlPullParser xmlPullParser) {
            if (this.f3526e) {
                this.f3528g = Base64.decode(xmlPullParser.getText(), 0);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC1481a
        /* renamed from: b */
        public void mo19080b(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f3526e = false;
            }
        }

        /* renamed from: c */
        public static String m19079c(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }
    }

    public SsManifestParser() {
        try {
            this.f3521b = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$e */
    /* loaded from: classes.dex */
    public static class C1485e extends AbstractC1481a {

        /* renamed from: e */
        public final String f3539e;

        /* renamed from: f */
        public final List<Format> f3540f = new LinkedList();

        /* renamed from: g */
        public int f3541g;

        /* renamed from: h */
        public String f3542h;

        /* renamed from: i */
        public long f3543i;

        /* renamed from: j */
        public String f3544j;

        /* renamed from: k */
        public String f3545k;

        /* renamed from: l */
        public int f3546l;

        /* renamed from: m */
        public int f3547m;

        /* renamed from: n */
        public int f3548n;

        /* renamed from: o */
        public int f3549o;

        /* renamed from: p */
        public String f3550p;

        /* renamed from: q */
        public ArrayList<Long> f3551q;

        /* renamed from: r */
        public long f3552r;

        public C1485e(AbstractC1481a aVar, String str) {
            super(aVar, str, "StreamIndex");
            this.f3539e = str;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC1481a
        /* renamed from: a */
        public void mo19074a(Object obj) {
            if (obj instanceof Format) {
                this.f3540f.add((Format) obj);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC1481a
        /* renamed from: b */
        public boolean mo19073b(String str) {
            return "c".equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC1481a
        /* renamed from: c */
        public void mo19072c(XmlPullParser xmlPullParser) throws ParserException {
            if ("c".equals(xmlPullParser.getName())) {
                m19070f(xmlPullParser);
            } else {
                m19071e(xmlPullParser);
            }
        }

        /* renamed from: e */
        public final void m19071e(XmlPullParser xmlPullParser) throws ParserException {
            this.f3541g = m19069g(xmlPullParser);
            m19088a("Type", Integer.valueOf(this.f3541g));
            if (this.f3541g == 3) {
                this.f3542h = m19081c(xmlPullParser, "Subtype");
            } else {
                this.f3542h = xmlPullParser.getAttributeValue(null, "Subtype");
            }
            this.f3544j = xmlPullParser.getAttributeValue(null, "Name");
            this.f3545k = m19081c(xmlPullParser, "Url");
            this.f3546l = m19085a(xmlPullParser, "MaxWidth", -1);
            this.f3547m = m19085a(xmlPullParser, "MaxHeight", -1);
            this.f3548n = m19085a(xmlPullParser, "DisplayWidth", -1);
            this.f3549o = m19085a(xmlPullParser, "DisplayHeight", -1);
            this.f3550p = xmlPullParser.getAttributeValue(null, "Language");
            m19088a("Language", this.f3550p);
            this.f3543i = m19085a(xmlPullParser, "TimeScale", -1);
            if (this.f3543i == -1) {
                this.f3543i = ((Long) m19089a("TimeScale")).longValue();
            }
            this.f3551q = new ArrayList<>();
        }

        /* renamed from: f */
        public final void m19070f(XmlPullParser xmlPullParser) throws ParserException {
            int size = this.f3551q.size();
            long a = m19084a(xmlPullParser, "t", -9223372036854775807L);
            int i = 1;
            if (a == -9223372036854775807L) {
                if (size == 0) {
                    a = 0;
                } else if (this.f3552r != -1) {
                    a = this.f3551q.get(size - 1).longValue() + this.f3552r;
                } else {
                    throw new ParserException("Unable to infer start time");
                }
            }
            this.f3551q.add(Long.valueOf(a));
            this.f3552r = m19084a(xmlPullParser, PhotoMetadataUtils.f19744a, -9223372036854775807L);
            long a2 = m19084a(xmlPullParser, "r", 1L);
            if (a2 <= 1 || this.f3552r != -9223372036854775807L) {
                while (true) {
                    long j = i;
                    if (j < a2) {
                        this.f3551q.add(Long.valueOf((this.f3552r * j) + a));
                        i++;
                    } else {
                        return;
                    }
                }
            } else {
                throw new ParserException("Repeated chunk with unspecified duration");
            }
        }

        /* renamed from: g */
        public final int m19069g(XmlPullParser xmlPullParser) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue == null) {
                throw new MissingFieldException("Type");
            } else if ("audio".equalsIgnoreCase(attributeValue)) {
                return 1;
            } else {
                if ("video".equalsIgnoreCase(attributeValue)) {
                    return 2;
                }
                if ("text".equalsIgnoreCase(attributeValue)) {
                    return 3;
                }
                throw new ParserException("Invalid key value[" + attributeValue + "]");
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC1481a
        /* renamed from: a */
        public Object mo19075a() {
            Format[] formatArr = new Format[this.f3540f.size()];
            this.f3540f.toArray(formatArr);
            return new SsManifest.C4560b(this.f3539e, this.f3545k, this.f3541g, this.f3542h, this.f3543i, this.f3544j, this.f3546l, this.f3547m, this.f3548n, this.f3549o, this.f3550p, formatArr, this.f3551q, this.f3552r);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p067e.p170j.p171a.p172a.p217v0.ParsingLoadable.AbstractC4630a
    /* renamed from: a */
    public SsManifest mo6405a(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser newPullParser = this.f3521b.newPullParser();
            newPullParser.setInput(inputStream, null);
            return (SsManifest) new C1484d(null, uri.toString()).m19087a(newPullParser);
        } catch (XmlPullParserException e) {
            throw new ParserException(e);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$d */
    /* loaded from: classes.dex */
    public static class C1484d extends AbstractC1481a {

        /* renamed from: f */
        public int f3531f;

        /* renamed from: g */
        public int f3532g;

        /* renamed from: h */
        public long f3533h;

        /* renamed from: i */
        public long f3534i;

        /* renamed from: j */
        public long f3535j;

        /* renamed from: l */
        public boolean f3537l;

        /* renamed from: k */
        public int f3536k = -1;

        /* renamed from: m */
        public SsManifest.C4559a f3538m = null;

        /* renamed from: e */
        public final List<SsManifest.C4560b> f3530e = new LinkedList();

        public C1484d(AbstractC1481a aVar, String str) {
            super(aVar, str, "SmoothStreamingMedia");
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC1481a
        /* renamed from: a */
        public void mo19074a(Object obj) {
            if (obj instanceof SsManifest.C4560b) {
                this.f3530e.add((SsManifest.C4560b) obj);
            } else if (obj instanceof SsManifest.C4559a) {
                Assertions.m6341b(this.f3538m == null);
                this.f3538m = (SsManifest.C4559a) obj;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC1481a
        /* renamed from: c */
        public void mo19072c(XmlPullParser xmlPullParser) throws ParserException {
            this.f3531f = m19086a(xmlPullParser, "MajorVersion");
            this.f3532g = m19086a(xmlPullParser, "MinorVersion");
            this.f3533h = m19084a(xmlPullParser, "TimeScale", 10000000L);
            this.f3534i = m19082b(xmlPullParser, "Duration");
            this.f3535j = m19084a(xmlPullParser, "DVRWindowLength", 0L);
            this.f3536k = m19085a(xmlPullParser, "LookaheadCount", -1);
            this.f3537l = m19083a(xmlPullParser, "IsLive", false);
            m19088a("TimeScale", Long.valueOf(this.f3533h));
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC1481a
        /* renamed from: a */
        public Object mo19075a() {
            SsManifest.C4560b[] bVarArr = new SsManifest.C4560b[this.f3530e.size()];
            this.f3530e.toArray(bVarArr);
            SsManifest.C4559a aVar = this.f3538m;
            if (aVar != null) {
                DrmInitData drmInitData = new DrmInitData(new DrmInitData.SchemeData(aVar.f15580a, "video/mp4", aVar.f15581b));
                for (SsManifest.C4560b bVar : bVarArr) {
                    int i = bVar.f15582a;
                    if (i == 2 || i == 1) {
                        Format[] formatArr = bVar.f15591j;
                        for (int i2 = 0; i2 < formatArr.length; i2++) {
                            formatArr[i2] = formatArr[i2].m19270a(drmInitData);
                        }
                    }
                }
            }
            return new SsManifest(this.f3531f, this.f3532g, this.f3533h, this.f3534i, this.f3535j, this.f3536k, this.f3537l, this.f3538m, bVarArr);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1481a {

        /* renamed from: a */
        public final String f3522a;

        /* renamed from: b */
        public final String f3523b;

        /* renamed from: c */
        public final AbstractC1481a f3524c;

        /* renamed from: d */
        public final List<Pair<String, Object>> f3525d = new LinkedList();

        public AbstractC1481a(AbstractC1481a aVar, String str, String str2) {
            this.f3524c = aVar;
            this.f3522a = str;
            this.f3523b = str2;
        }

        /* renamed from: a */
        public abstract Object mo19075a();

        /* renamed from: a */
        public final Object m19087a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            boolean z = false;
            int i = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                if (eventType == 1) {
                    return null;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (this.f3523b.equals(name)) {
                        mo19072c(xmlPullParser);
                        z = true;
                    } else if (z) {
                        if (i > 0) {
                            i++;
                        } else if (mo19073b(name)) {
                            mo19072c(xmlPullParser);
                        } else {
                            AbstractC1481a a = m19090a(this, name, this.f3522a);
                            if (a == null) {
                                i = 1;
                            } else {
                                mo19074a(a.m19087a(xmlPullParser));
                            }
                        }
                    }
                } else if (eventType != 3) {
                    if (eventType == 4 && z && i == 0) {
                        mo19078d(xmlPullParser);
                    }
                } else if (!z) {
                    continue;
                } else if (i > 0) {
                    i--;
                } else {
                    String name2 = xmlPullParser.getName();
                    mo19080b(xmlPullParser);
                    if (!mo19073b(name2)) {
                        return mo19075a();
                    }
                }
                xmlPullParser.next();
            }
        }

        /* renamed from: a */
        public void mo19074a(Object obj) {
        }

        /* renamed from: b */
        public final long m19082b(XmlPullParser xmlPullParser, String str) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Long.parseLong(attributeValue);
                } catch (NumberFormatException e) {
                    throw new ParserException(e);
                }
            } else {
                throw new MissingFieldException(str);
            }
        }

        /* renamed from: b */
        public void mo19080b(XmlPullParser xmlPullParser) {
        }

        /* renamed from: b */
        public boolean mo19073b(String str) {
            return false;
        }

        /* renamed from: c */
        public final String m19081c(XmlPullParser xmlPullParser, String str) throws MissingFieldException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new MissingFieldException(str);
        }

        /* renamed from: c */
        public abstract void mo19072c(XmlPullParser xmlPullParser) throws ParserException;

        /* renamed from: d */
        public void mo19078d(XmlPullParser xmlPullParser) {
        }

        /* renamed from: a */
        public final AbstractC1481a m19090a(AbstractC1481a aVar, String str, String str2) {
            if ("QualityLevel".equals(str)) {
                return new C1483c(aVar, str2);
            }
            if ("Protection".equals(str)) {
                return new C1482b(aVar, str2);
            }
            if ("StreamIndex".equals(str)) {
                return new C1485e(aVar, str2);
            }
            return null;
        }

        /* renamed from: a */
        public final void m19088a(String str, Object obj) {
            this.f3525d.add(Pair.create(str, obj));
        }

        /* renamed from: a */
        public final Object m19089a(String str) {
            for (int i = 0; i < this.f3525d.size(); i++) {
                Pair<String, Object> pair = this.f3525d.get(i);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            AbstractC1481a aVar = this.f3524c;
            if (aVar == null) {
                return null;
            }
            return aVar.m19089a(str);
        }

        /* renamed from: a */
        public final int m19085a(XmlPullParser xmlPullParser, String str, int i) throws ParserException {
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

        /* renamed from: a */
        public final int m19086a(XmlPullParser xmlPullParser, String str) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Integer.parseInt(attributeValue);
                } catch (NumberFormatException e) {
                    throw new ParserException(e);
                }
            } else {
                throw new MissingFieldException(str);
            }
        }

        /* renamed from: a */
        public final long m19084a(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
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

        /* renamed from: a */
        public final boolean m19083a(XmlPullParser xmlPullParser, String str, boolean z) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$c */
    /* loaded from: classes.dex */
    public static class C1483c extends AbstractC1481a {

        /* renamed from: e */
        public Format f3529e;

        public C1483c(AbstractC1481a aVar, String str) {
            super(aVar, str, "QualityLevel");
        }

        /* renamed from: d */
        public static String m19076d(String str) {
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
            if (str.equalsIgnoreCase("opus")) {
                return "audio/opus";
            }
            return null;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC1481a
        /* renamed from: a */
        public Object mo19075a() {
            return this.f3529e;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC1481a
        /* renamed from: c */
        public void mo19072c(XmlPullParser xmlPullParser) throws ParserException {
            int intValue = ((Integer) m19089a("Type")).intValue();
            String attributeValue = xmlPullParser.getAttributeValue(null, "Index");
            String str = (String) m19089a("Name");
            int a = m19086a(xmlPullParser, "Bitrate");
            String d = m19076d(m19081c(xmlPullParser, "FourCC"));
            if (intValue == 2) {
                this.f3529e = Format.m19255a(attributeValue, str, "video/mp4", d, (String) null, a, m19086a(xmlPullParser, "MaxWidth"), m19086a(xmlPullParser, "MaxHeight"), -1.0f, m19077c(xmlPullParser.getAttributeValue(null, "CodecPrivateData")), 0);
            } else if (intValue == 1) {
                if (d == null) {
                    d = "audio/mp4a-latm";
                }
                int a2 = m19086a(xmlPullParser, "Channels");
                int a3 = m19086a(xmlPullParser, "SamplingRate");
                List<byte[]> c = m19077c(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                if (c.isEmpty() && "audio/mp4a-latm".equals(d)) {
                    c = Collections.singletonList(CodecSpecificDataUtil.m6308a(a3, a2));
                }
                this.f3529e = Format.m19254a(attributeValue, str, "audio/mp4", d, (String) null, a, a2, a3, c, 0, (String) m19089a("Language"));
            } else if (intValue == 3) {
                this.f3529e = Format.m19250b(attributeValue, str, "application/mp4", d, null, a, 0, (String) m19089a("Language"));
            } else {
                this.f3529e = Format.m19253a(attributeValue, str, "application/mp4", d, (String) null, a, 0, (String) null);
            }
        }

        /* renamed from: c */
        public static List<byte[]> m19077c(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] a = C4643i0.m6263a(str);
                byte[][] b = CodecSpecificDataUtil.m6298b(a);
                if (b == null) {
                    arrayList.add(a);
                } else {
                    Collections.addAll(arrayList, b);
                }
            }
            return arrayList;
        }
    }
}
