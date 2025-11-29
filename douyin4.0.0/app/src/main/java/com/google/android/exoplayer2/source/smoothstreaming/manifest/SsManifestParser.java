package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.MimeTypes;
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

/* loaded from: classes.dex */
public class SsManifestParser implements ParsingLoadable.AbstractC2853a<SsManifest> {

    /* renamed from: a */
    private final XmlPullParserFactory f18758a;

    public SsManifestParser() {
        try {
            this.f18758a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: a */
    public SsManifest mo23016b(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser newPullParser = this.f18758a.newPullParser();
            newPullParser.setInput(inputStream, null);
            return (SsManifest) new C2741d(null, uri.toString()).m24064a(newPullParser);
        } catch (XmlPullParserException e) {
            throw new ParserException(e);
        }
    }

    /* loaded from: classes.dex */
    public static class MissingFieldException extends ParserException {
        public MissingFieldException(String str) {
            super("Missing required field: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2738a {

        /* renamed from: a */
        private final String f18759a;

        /* renamed from: b */
        private final String f18760b;

        /* renamed from: c */
        private final AbstractC2738a f18761c;

        /* renamed from: d */
        private final List<Pair<String, Object>> f18762d = new LinkedList();

        /* renamed from: a */
        protected abstract Object mo24052a();

        /* renamed from: a */
        protected void mo24051a(Object obj) {
        }

        /* renamed from: b */
        protected void mo24049b(XmlPullParser xmlPullParser) throws ParserException {
        }

        /* renamed from: b */
        protected boolean mo24050b(String str) {
            return false;
        }

        /* renamed from: c */
        protected void mo24056c(XmlPullParser xmlPullParser) {
        }

        /* renamed from: d */
        protected void mo24055d(XmlPullParser xmlPullParser) {
        }

        public AbstractC2738a(AbstractC2738a aVar, String str, String str2) {
            this.f18761c = aVar;
            this.f18759a = str;
            this.f18760b = str2;
        }

        /* renamed from: a */
        public final Object m24064a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            boolean z = false;
            int i = 0;
            while (true) {
                switch (xmlPullParser.getEventType()) {
                    case 1:
                        return null;
                    case 2:
                        String name = xmlPullParser.getName();
                        if (!this.f18760b.equals(name)) {
                            if (z) {
                                if (i <= 0) {
                                    if (!mo24050b(name)) {
                                        AbstractC2738a a = m24067a(this, name, this.f18759a);
                                        if (a != null) {
                                            mo24051a(a.m24064a(xmlPullParser));
                                            break;
                                        } else {
                                            i = 1;
                                            break;
                                        }
                                    } else {
                                        mo24049b(xmlPullParser);
                                        break;
                                    }
                                } else {
                                    i++;
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            mo24049b(xmlPullParser);
                            z = true;
                            break;
                        }
                    case 3:
                        if (z) {
                            if (i <= 0) {
                                String name2 = xmlPullParser.getName();
                                mo24055d(xmlPullParser);
                                if (mo24050b(name2)) {
                                    break;
                                } else {
                                    return mo24052a();
                                }
                            } else {
                                i--;
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 4:
                        if (z && i == 0) {
                            mo24056c(xmlPullParser);
                            break;
                        }
                        break;
                }
                xmlPullParser.next();
            }
        }

        /* renamed from: a */
        private AbstractC2738a m24067a(AbstractC2738a aVar, String str, String str2) {
            if (C2740c.f18769a.equals(str)) {
                return new C2740c(aVar, str2);
            }
            if (C2739b.f18763a.equals(str)) {
                return new C2739b(aVar, str2);
            }
            if (C2742e.f18798a.equals(str)) {
                return new C2742e(aVar, str2);
            }
            return null;
        }

        /* renamed from: a */
        protected final void m24065a(String str, Object obj) {
            this.f18762d.add(Pair.create(str, obj));
        }

        /* renamed from: a */
        protected final Object m24066a(String str) {
            for (int i = 0; i < this.f18762d.size(); i++) {
                Pair<String, Object> pair = this.f18762d.get(i);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            AbstractC2738a aVar = this.f18761c;
            if (aVar == null) {
                return null;
            }
            return aVar.m24066a(str);
        }

        /* renamed from: a */
        protected final String m24063a(XmlPullParser xmlPullParser, String str) throws MissingFieldException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new MissingFieldException(str);
        }

        /* renamed from: a */
        protected final int m24062a(XmlPullParser xmlPullParser, String str, int i) throws ParserException {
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

        /* renamed from: b */
        protected final int m24059b(XmlPullParser xmlPullParser, String str) throws ParserException {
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
        protected final long m24061a(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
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

        /* renamed from: c */
        protected final long m24058c(XmlPullParser xmlPullParser, String str) throws ParserException {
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

        /* renamed from: a */
        protected final boolean m24060a(XmlPullParser xmlPullParser, String str, boolean z) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$d */
    /* loaded from: classes.dex */
    public static class C2741d extends AbstractC2738a {

        /* renamed from: a */
        public static final String f18781a = "SmoothStreamingMedia";

        /* renamed from: b */
        private static final String f18782b = "MajorVersion";

        /* renamed from: c */
        private static final String f18783c = "MinorVersion";

        /* renamed from: d */
        private static final String f18784d = "TimeScale";

        /* renamed from: e */
        private static final String f18785e = "DVRWindowLength";

        /* renamed from: f */
        private static final String f18786f = "Duration";

        /* renamed from: g */
        private static final String f18787g = "LookaheadCount";

        /* renamed from: h */
        private static final String f18788h = "IsLive";

        /* renamed from: j */
        private int f18790j;

        /* renamed from: k */
        private int f18791k;

        /* renamed from: l */
        private long f18792l;

        /* renamed from: m */
        private long f18793m;

        /* renamed from: n */
        private long f18794n;

        /* renamed from: p */
        private boolean f18796p;

        /* renamed from: o */
        private int f18795o = -1;

        /* renamed from: q */
        private SsManifest.C2743a f18797q = null;

        /* renamed from: i */
        private final List<SsManifest.C2744b> f18789i = new LinkedList();

        public C2741d(AbstractC2738a aVar, String str) {
            super(aVar, str, f18781a);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2738a
        /* renamed from: b */
        public void mo24049b(XmlPullParser xmlPullParser) throws ParserException {
            this.f18790j = m24059b(xmlPullParser, f18782b);
            this.f18791k = m24059b(xmlPullParser, f18783c);
            this.f18792l = m24061a(xmlPullParser, f18784d, 10000000L);
            this.f18793m = m24058c(xmlPullParser, f18786f);
            this.f18794n = m24061a(xmlPullParser, f18785e, 0L);
            this.f18795o = m24062a(xmlPullParser, f18787g, -1);
            this.f18796p = m24060a(xmlPullParser, f18788h, false);
            m24065a(f18784d, Long.valueOf(this.f18792l));
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2738a
        /* renamed from: a */
        public void mo24051a(Object obj) {
            if (obj instanceof SsManifest.C2744b) {
                this.f18789i.add((SsManifest.C2744b) obj);
            } else if (obj instanceof SsManifest.C2743a) {
                Assertions.m22985b(this.f18797q == null);
                this.f18797q = (SsManifest.C2743a) obj;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2738a
        /* renamed from: a */
        public Object mo24052a() {
            SsManifest.C2744b[] bVarArr = new SsManifest.C2744b[this.f18789i.size()];
            this.f18789i.toArray(bVarArr);
            SsManifest.C2743a aVar = this.f18797q;
            if (aVar != null) {
                DrmInitData drmInitData = new DrmInitData(new DrmInitData.SchemeData(aVar.f18839a, MimeTypes.f20457e, this.f18797q.f18840b));
                for (SsManifest.C2744b bVar : bVarArr) {
                    for (int i = 0; i < bVar.f18854j.length; i++) {
                        bVar.f18854j[i] = bVar.f18854j[i].m26376a(drmInitData);
                    }
                }
            }
            return new SsManifest(this.f18790j, this.f18791k, this.f18792l, this.f18793m, this.f18794n, this.f18795o, this.f18796p, this.f18797q, bVarArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$b */
    /* loaded from: classes.dex */
    public static class C2739b extends AbstractC2738a {

        /* renamed from: a */
        public static final String f18763a = "Protection";

        /* renamed from: b */
        public static final String f18764b = "ProtectionHeader";

        /* renamed from: c */
        public static final String f18765c = "SystemID";

        /* renamed from: d */
        private boolean f18766d;

        /* renamed from: e */
        private UUID f18767e;

        /* renamed from: f */
        private byte[] f18768f;

        public C2739b(AbstractC2738a aVar, String str) {
            super(aVar, str, f18763a);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2738a
        /* renamed from: b */
        public boolean mo24050b(String str) {
            return f18764b.equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2738a
        /* renamed from: b */
        public void mo24049b(XmlPullParser xmlPullParser) {
            if (f18764b.equals(xmlPullParser.getName())) {
                this.f18766d = true;
                this.f18767e = UUID.fromString(m24057c(xmlPullParser.getAttributeValue(null, f18765c)));
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2738a
        /* renamed from: c */
        public void mo24056c(XmlPullParser xmlPullParser) {
            if (this.f18766d) {
                this.f18768f = Base64.decode(xmlPullParser.getText(), 0);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2738a
        /* renamed from: d */
        public void mo24055d(XmlPullParser xmlPullParser) {
            if (f18764b.equals(xmlPullParser.getName())) {
                this.f18766d = false;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2738a
        /* renamed from: a */
        public Object mo24052a() {
            UUID uuid = this.f18767e;
            return new SsManifest.C2743a(uuid, PsshAtomUtil.m25503a(uuid, this.f18768f));
        }

        /* renamed from: c */
        private static String m24057c(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$e */
    /* loaded from: classes.dex */
    public static class C2742e extends AbstractC2738a {

        /* renamed from: a */
        public static final String f18798a = "StreamIndex";

        /* renamed from: b */
        private static final String f18799b = "c";

        /* renamed from: c */
        private static final String f18800c = "Type";

        /* renamed from: d */
        private static final String f18801d = "audio";

        /* renamed from: e */
        private static final String f18802e = "video";

        /* renamed from: f */
        private static final String f18803f = "text";

        /* renamed from: g */
        private static final String f18804g = "Subtype";

        /* renamed from: h */
        private static final String f18805h = "Name";

        /* renamed from: i */
        private static final String f18806i = "Url";

        /* renamed from: j */
        private static final String f18807j = "MaxWidth";

        /* renamed from: k */
        private static final String f18808k = "MaxHeight";

        /* renamed from: l */
        private static final String f18809l = "DisplayWidth";

        /* renamed from: m */
        private static final String f18810m = "DisplayHeight";

        /* renamed from: n */
        private static final String f18811n = "Language";

        /* renamed from: o */
        private static final String f18812o = "TimeScale";

        /* renamed from: p */
        private static final String f18813p = "d";

        /* renamed from: q */
        private static final String f18814q = "t";

        /* renamed from: r */
        private static final String f18815r = "r";

        /* renamed from: A */
        private int f18816A;

        /* renamed from: B */
        private int f18817B;

        /* renamed from: C */
        private int f18818C;

        /* renamed from: D */
        private String f18819D;

        /* renamed from: E */
        private ArrayList<Long> f18820E;

        /* renamed from: F */
        private long f18821F;

        /* renamed from: s */
        private final String f18822s;

        /* renamed from: t */
        private final List<Format> f18823t = new LinkedList();

        /* renamed from: u */
        private int f18824u;

        /* renamed from: v */
        private String f18825v;

        /* renamed from: w */
        private long f18826w;

        /* renamed from: x */
        private String f18827x;

        /* renamed from: y */
        private String f18828y;

        /* renamed from: z */
        private int f18829z;

        public C2742e(AbstractC2738a aVar, String str) {
            super(aVar, str, f18798a);
            this.f18822s = str;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2738a
        /* renamed from: b */
        public boolean mo24050b(String str) {
            return f18799b.equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2738a
        /* renamed from: b */
        public void mo24049b(XmlPullParser xmlPullParser) throws ParserException {
            if (f18799b.equals(xmlPullParser.getName())) {
                m24048e(xmlPullParser);
            } else {
                m24047f(xmlPullParser);
            }
        }

        /* renamed from: e */
        private void m24048e(XmlPullParser xmlPullParser) throws ParserException {
            int size = this.f18820E.size();
            long a = m24061a(xmlPullParser, f18814q, C2423C.f15137b);
            int i = 1;
            if (a == C2423C.f15137b) {
                if (size == 0) {
                    a = 0;
                } else if (this.f18821F != -1) {
                    a = this.f18820E.get(size - 1).longValue() + this.f18821F;
                } else {
                    throw new ParserException("Unable to infer start time");
                }
            }
            this.f18820E.add(Long.valueOf(a));
            this.f18821F = m24061a(xmlPullParser, f18813p, C2423C.f15137b);
            long a2 = m24061a(xmlPullParser, f18815r, 1L);
            if (a2 <= 1 || this.f18821F != C2423C.f15137b) {
                while (true) {
                    long j = i;
                    if (j < a2) {
                        this.f18820E.add(Long.valueOf((this.f18821F * j) + a));
                        i++;
                    } else {
                        return;
                    }
                }
            } else {
                throw new ParserException("Repeated chunk with unspecified duration");
            }
        }

        /* renamed from: f */
        private void m24047f(XmlPullParser xmlPullParser) throws ParserException {
            this.f18824u = m24046g(xmlPullParser);
            m24065a(f18800c, Integer.valueOf(this.f18824u));
            if (this.f18824u == 3) {
                this.f18825v = m24063a(xmlPullParser, f18804g);
            } else {
                this.f18825v = xmlPullParser.getAttributeValue(null, f18804g);
            }
            this.f18827x = xmlPullParser.getAttributeValue(null, f18805h);
            this.f18828y = m24063a(xmlPullParser, f18806i);
            this.f18829z = m24062a(xmlPullParser, f18807j, -1);
            this.f18816A = m24062a(xmlPullParser, f18808k, -1);
            this.f18817B = m24062a(xmlPullParser, f18809l, -1);
            this.f18818C = m24062a(xmlPullParser, f18810m, -1);
            this.f18819D = xmlPullParser.getAttributeValue(null, f18811n);
            m24065a(f18811n, this.f18819D);
            this.f18826w = m24062a(xmlPullParser, f18812o, -1);
            if (this.f18826w == -1) {
                this.f18826w = ((Long) m24066a(f18812o)).longValue();
            }
            this.f18820E = new ArrayList<>();
        }

        /* renamed from: g */
        private int m24046g(XmlPullParser xmlPullParser) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, f18800c);
            if (attributeValue == null) {
                throw new MissingFieldException(f18800c);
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

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2738a
        /* renamed from: a */
        public void mo24051a(Object obj) {
            if (obj instanceof Format) {
                this.f18823t.add((Format) obj);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2738a
        /* renamed from: a */
        public Object mo24052a() {
            Format[] formatArr = new Format[this.f18823t.size()];
            this.f18823t.toArray(formatArr);
            return new SsManifest.C2744b(this.f18822s, this.f18828y, this.f18824u, this.f18825v, this.f18826w, this.f18827x, this.f18829z, this.f18816A, this.f18817B, this.f18818C, this.f18819D, formatArr, this.f18820E, this.f18821F);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$c */
    /* loaded from: classes.dex */
    public static class C2740c extends AbstractC2738a {

        /* renamed from: a */
        public static final String f18769a = "QualityLevel";

        /* renamed from: b */
        private static final String f18770b = "Index";

        /* renamed from: c */
        private static final String f18771c = "Bitrate";

        /* renamed from: d */
        private static final String f18772d = "CodecPrivateData";

        /* renamed from: e */
        private static final String f18773e = "SamplingRate";

        /* renamed from: f */
        private static final String f18774f = "Channels";

        /* renamed from: g */
        private static final String f18775g = "FourCC";

        /* renamed from: h */
        private static final String f18776h = "Type";

        /* renamed from: i */
        private static final String f18777i = "Language";

        /* renamed from: j */
        private static final String f18778j = "MaxWidth";

        /* renamed from: k */
        private static final String f18779k = "MaxHeight";

        /* renamed from: l */
        private Format f18780l;

        public C2740c(AbstractC2738a aVar, String str) {
            super(aVar, str, f18769a);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2738a
        /* renamed from: b */
        public void mo24049b(XmlPullParser xmlPullParser) throws ParserException {
            int intValue = ((Integer) m24066a(f18776h)).intValue();
            String attributeValue = xmlPullParser.getAttributeValue(null, f18770b);
            int b = m24059b(xmlPullParser, f18771c);
            String d = m24053d(m24063a(xmlPullParser, f18775g));
            if (intValue == 2) {
                this.f18780l = Format.m26359a(attributeValue, MimeTypes.f20457e, d, (String) null, b, m24059b(xmlPullParser, f18778j), m24059b(xmlPullParser, f18779k), -1.0f, m24054c(xmlPullParser.getAttributeValue(null, f18772d)), 0);
            } else if (intValue == 1) {
                if (d == null) {
                    d = MimeTypes.f20470r;
                }
                int b2 = m24059b(xmlPullParser, f18774f);
                int b3 = m24059b(xmlPullParser, f18773e);
                List<byte[]> c = m24054c(xmlPullParser.getAttributeValue(null, f18772d));
                this.f18780l = Format.m26358a(attributeValue, MimeTypes.f20469q, d, (String) null, b, b2, b3, (!c.isEmpty() || !MimeTypes.f20470r.equals(d)) ? c : Collections.singletonList(CodecSpecificDataUtil.m22887a(b3, b2)), 0, (String) m24066a(f18777i));
            } else if (intValue == 3) {
                this.f18780l = Format.m26357a(attributeValue, MimeTypes.f20431Q, d, null, b, 0, (String) m24066a(f18777i));
            } else {
                this.f18780l = Format.m26353b(attributeValue, MimeTypes.f20431Q, d, null, b, 0, null);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2738a
        /* renamed from: a */
        public Object mo24052a() {
            return this.f18780l;
        }

        /* renamed from: c */
        private static List<byte[]> m24054c(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] i = C2855ab.m22905i(str);
                byte[][] b = CodecSpecificDataUtil.m22878b(i);
                if (b == null) {
                    arrayList.add(i);
                } else {
                    Collections.addAll(arrayList, b);
                }
            }
            return arrayList;
        }

        /* renamed from: d */
        private static String m24053d(String str) {
            if (str.equalsIgnoreCase("H264") || str.equalsIgnoreCase("X264") || str.equalsIgnoreCase("AVC1") || str.equalsIgnoreCase("DAVC")) {
                return MimeTypes.f20460h;
            }
            if (str.equalsIgnoreCase("AAC") || str.equalsIgnoreCase("AACL") || str.equalsIgnoreCase("AACH") || str.equalsIgnoreCase("AACP")) {
                return MimeTypes.f20470r;
            }
            if (str.equalsIgnoreCase("TTML")) {
                return MimeTypes.f20440Z;
            }
            if (str.equalsIgnoreCase("ac-3") || str.equalsIgnoreCase("dac3")) {
                return MimeTypes.f20478z;
            }
            if (str.equalsIgnoreCase("ec-3") || str.equalsIgnoreCase("dec3")) {
                return MimeTypes.f20415A;
            }
            if (str.equalsIgnoreCase("dtsc")) {
                return MimeTypes.f20418D;
            }
            if (str.equalsIgnoreCase("dtsh") || str.equalsIgnoreCase("dtsl")) {
                return MimeTypes.f20419E;
            }
            if (str.equalsIgnoreCase("dtse")) {
                return MimeTypes.f20420F;
            }
            if (str.equalsIgnoreCase("opus")) {
                return MimeTypes.f20422H;
            }
            return null;
        }
    }
}
