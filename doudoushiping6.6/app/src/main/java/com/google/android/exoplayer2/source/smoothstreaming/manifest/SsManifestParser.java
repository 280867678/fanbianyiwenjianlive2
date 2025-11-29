package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.C6225g;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.C6563a;
import com.google.android.exoplayer2.upstream.C6800t;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6818d;
import com.google.android.exoplayer2.util.C6828n;
import com.googlecode.mp4parser.p235b.C7316a;
import com.googlecode.mp4parser.p235b.C7378e;
import com.p117c.p118a.p119a.p124e.C3885c;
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

/* loaded from: classes4.dex */
public class SsManifestParser implements C6800t.AbstractC6801a<C6563a> {

    /* renamed from: a */
    private final XmlPullParserFactory f20881a;

    public SsManifestParser() {
        try {
            this.f20881a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: a */
    public C6563a mo47853b(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser newPullParser = this.f20881a.newPullParser();
            newPullParser.setInput(inputStream, null);
            return (C6563a) new C6561d(null, uri.toString()).m48904a(newPullParser);
        } catch (XmlPullParserException e) {
            throw new ParserException(e);
        }
    }

    /* loaded from: classes4.dex */
    public static class MissingFieldException extends ParserException {
        public MissingFieldException(String str) {
            super("Missing required field: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$a */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC6558a {

        /* renamed from: a */
        private final String f20882a;

        /* renamed from: b */
        private final String f20883b;

        /* renamed from: c */
        private final AbstractC6558a f20884c;

        /* renamed from: d */
        private final List<Pair<String, Object>> f20885d = new LinkedList();

        /* renamed from: a */
        protected abstract Object mo48892a();

        /* renamed from: a */
        protected void mo48891a(Object obj) {
        }

        /* renamed from: b */
        protected void mo48889b(XmlPullParser xmlPullParser) throws ParserException {
        }

        /* renamed from: b */
        protected boolean mo48890b(String str) {
            return false;
        }

        /* renamed from: c */
        protected void mo48896c(XmlPullParser xmlPullParser) {
        }

        /* renamed from: d */
        protected void mo48895d(XmlPullParser xmlPullParser) {
        }

        public AbstractC6558a(AbstractC6558a aVar, String str, String str2) {
            this.f20884c = aVar;
            this.f20882a = str;
            this.f20883b = str2;
        }

        /* renamed from: a */
        public final Object m48904a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            boolean z = false;
            int i = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                if (eventType == 1) {
                    return null;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (this.f20883b.equals(name)) {
                        mo48889b(xmlPullParser);
                        z = true;
                    } else if (z) {
                        if (i > 0) {
                            i++;
                        } else if (mo48890b(name)) {
                            mo48889b(xmlPullParser);
                        } else {
                            AbstractC6558a a = m48907a(this, name, this.f20882a);
                            if (a == null) {
                                i = 1;
                            } else {
                                mo48891a(a.m48904a(xmlPullParser));
                            }
                        }
                    }
                } else if (eventType != 3) {
                    if (eventType == 4 && z && i == 0) {
                        mo48896c(xmlPullParser);
                    }
                } else if (!z) {
                    continue;
                } else if (i > 0) {
                    i--;
                } else {
                    String name2 = xmlPullParser.getName();
                    mo48895d(xmlPullParser);
                    if (!mo48890b(name2)) {
                        return mo48892a();
                    }
                }
                xmlPullParser.next();
            }
        }

        /* renamed from: a */
        private AbstractC6558a m48907a(AbstractC6558a aVar, String str, String str2) {
            if (C6560c.f20892a.equals(str)) {
                return new C6560c(aVar, str2);
            }
            if (C6559b.f20886a.equals(str)) {
                return new C6559b(aVar, str2);
            }
            if (C6562e.f20921a.equals(str)) {
                return new C6562e(aVar, str2);
            }
            return null;
        }

        /* renamed from: a */
        protected final void m48905a(String str, Object obj) {
            this.f20885d.add(Pair.create(str, obj));
        }

        /* renamed from: a */
        protected final Object m48906a(String str) {
            for (int i = 0; i < this.f20885d.size(); i++) {
                Pair<String, Object> pair = this.f20885d.get(i);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            AbstractC6558a aVar = this.f20884c;
            if (aVar == null) {
                return null;
            }
            return aVar.m48906a(str);
        }

        /* renamed from: a */
        protected final String m48903a(XmlPullParser xmlPullParser, String str) throws MissingFieldException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new MissingFieldException(str);
        }

        /* renamed from: a */
        protected final int m48902a(XmlPullParser xmlPullParser, String str, int i) throws ParserException {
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
        protected final int m48899b(XmlPullParser xmlPullParser, String str) throws ParserException {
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
        protected final long m48901a(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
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
        protected final long m48898c(XmlPullParser xmlPullParser, String str) throws ParserException {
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
        protected final boolean m48900a(XmlPullParser xmlPullParser, String str, boolean z) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$d */
    /* loaded from: classes4.dex */
    public static class C6561d extends AbstractC6558a {

        /* renamed from: a */
        public static final String f20904a = "SmoothStreamingMedia";

        /* renamed from: b */
        private static final String f20905b = "MajorVersion";

        /* renamed from: c */
        private static final String f20906c = "MinorVersion";

        /* renamed from: d */
        private static final String f20907d = "TimeScale";

        /* renamed from: e */
        private static final String f20908e = "DVRWindowLength";

        /* renamed from: f */
        private static final String f20909f = "Duration";

        /* renamed from: g */
        private static final String f20910g = "LookaheadCount";

        /* renamed from: h */
        private static final String f20911h = "IsLive";

        /* renamed from: j */
        private int f20913j;

        /* renamed from: k */
        private int f20914k;

        /* renamed from: l */
        private long f20915l;

        /* renamed from: m */
        private long f20916m;

        /* renamed from: n */
        private long f20917n;

        /* renamed from: p */
        private boolean f20919p;

        /* renamed from: o */
        private int f20918o = -1;

        /* renamed from: q */
        private C6563a.C6564a f20920q = null;

        /* renamed from: i */
        private final List<C6563a.C6565b> f20912i = new LinkedList();

        public C6561d(AbstractC6558a aVar, String str) {
            super(aVar, str, f20904a);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC6558a
        /* renamed from: b */
        public void mo48889b(XmlPullParser xmlPullParser) throws ParserException {
            this.f20913j = m48899b(xmlPullParser, f20905b);
            this.f20914k = m48899b(xmlPullParser, f20906c);
            this.f20915l = m48901a(xmlPullParser, f20907d, 10000000L);
            this.f20916m = m48898c(xmlPullParser, f20909f);
            this.f20917n = m48901a(xmlPullParser, f20908e, 0L);
            this.f20918o = m48902a(xmlPullParser, f20910g, -1);
            this.f20919p = m48900a(xmlPullParser, f20911h, false);
            m48905a(f20907d, Long.valueOf(this.f20915l));
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC6558a
        /* renamed from: a */
        public void mo48891a(Object obj) {
            if (obj instanceof C6563a.C6565b) {
                this.f20912i.add((C6563a.C6565b) obj);
            } else if (obj instanceof C6563a.C6564a) {
                C6808a.m47822b(this.f20920q == null);
                this.f20920q = (C6563a.C6564a) obj;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC6558a
        /* renamed from: a */
        public Object mo48892a() {
            C6563a.C6565b[] bVarArr = new C6563a.C6565b[this.f20912i.size()];
            this.f20912i.toArray(bVarArr);
            C6563a.C6564a aVar = this.f20920q;
            if (aVar != null) {
                DrmInitData drmInitData = new DrmInitData(new DrmInitData.SchemeData(aVar.f20962a, "video/mp4", this.f20920q.f20963b));
                for (C6563a.C6565b bVar : bVarArr) {
                    for (int i = 0; i < bVar.f20977j.length; i++) {
                        bVar.f20977j[i] = bVar.f20977j[i].m51141a(drmInitData);
                    }
                }
            }
            return new C6563a(this.f20913j, this.f20914k, this.f20915l, this.f20916m, this.f20917n, this.f20918o, this.f20919p, this.f20920q, bVarArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$b */
    /* loaded from: classes4.dex */
    public static class C6559b extends AbstractC6558a {

        /* renamed from: a */
        public static final String f20886a = "Protection";

        /* renamed from: b */
        public static final String f20887b = "ProtectionHeader";

        /* renamed from: c */
        public static final String f20888c = "SystemID";

        /* renamed from: d */
        private boolean f20889d;

        /* renamed from: e */
        private UUID f20890e;

        /* renamed from: f */
        private byte[] f20891f;

        public C6559b(AbstractC6558a aVar, String str) {
            super(aVar, str, f20886a);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC6558a
        /* renamed from: b */
        public boolean mo48890b(String str) {
            return f20887b.equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC6558a
        /* renamed from: b */
        public void mo48889b(XmlPullParser xmlPullParser) {
            if (f20887b.equals(xmlPullParser.getName())) {
                this.f20889d = true;
                this.f20890e = UUID.fromString(m48897c(xmlPullParser.getAttributeValue(null, f20888c)));
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC6558a
        /* renamed from: c */
        public void mo48896c(XmlPullParser xmlPullParser) {
            if (this.f20889d) {
                this.f20891f = Base64.decode(xmlPullParser.getText(), 0);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC6558a
        /* renamed from: d */
        public void mo48895d(XmlPullParser xmlPullParser) {
            if (f20887b.equals(xmlPullParser.getName())) {
                this.f20889d = false;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC6558a
        /* renamed from: a */
        public Object mo48892a() {
            UUID uuid = this.f20890e;
            return new C6563a.C6564a(uuid, C6225g.m50173a(uuid, this.f20891f));
        }

        /* renamed from: c */
        private static String m48897c(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$e */
    /* loaded from: classes4.dex */
    public static class C6562e extends AbstractC6558a {

        /* renamed from: a */
        public static final String f20921a = "StreamIndex";

        /* renamed from: b */
        private static final String f20922b = "c";

        /* renamed from: c */
        private static final String f20923c = "Type";

        /* renamed from: d */
        private static final String f20924d = "audio";

        /* renamed from: e */
        private static final String f20925e = "video";

        /* renamed from: f */
        private static final String f20926f = "text";

        /* renamed from: g */
        private static final String f20927g = "Subtype";

        /* renamed from: h */
        private static final String f20928h = "Name";

        /* renamed from: i */
        private static final String f20929i = "Url";

        /* renamed from: j */
        private static final String f20930j = "MaxWidth";

        /* renamed from: k */
        private static final String f20931k = "MaxHeight";

        /* renamed from: l */
        private static final String f20932l = "DisplayWidth";

        /* renamed from: m */
        private static final String f20933m = "DisplayHeight";

        /* renamed from: n */
        private static final String f20934n = "Language";

        /* renamed from: o */
        private static final String f20935o = "TimeScale";

        /* renamed from: p */
        private static final String f20936p = "d";

        /* renamed from: q */
        private static final String f20937q = "t";

        /* renamed from: r */
        private static final String f20938r = "r";

        /* renamed from: A */
        private int f20939A;

        /* renamed from: B */
        private int f20940B;

        /* renamed from: C */
        private int f20941C;

        /* renamed from: D */
        private String f20942D;

        /* renamed from: E */
        private ArrayList<Long> f20943E;

        /* renamed from: F */
        private long f20944F;

        /* renamed from: s */
        private final String f20945s;

        /* renamed from: t */
        private final List<Format> f20946t = new LinkedList();

        /* renamed from: u */
        private int f20947u;

        /* renamed from: v */
        private String f20948v;

        /* renamed from: w */
        private long f20949w;

        /* renamed from: x */
        private String f20950x;

        /* renamed from: y */
        private String f20951y;

        /* renamed from: z */
        private int f20952z;

        public C6562e(AbstractC6558a aVar, String str) {
            super(aVar, str, f20921a);
            this.f20945s = str;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC6558a
        /* renamed from: b */
        public boolean mo48890b(String str) {
            return "c".equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC6558a
        /* renamed from: b */
        public void mo48889b(XmlPullParser xmlPullParser) throws ParserException {
            if ("c".equals(xmlPullParser.getName())) {
                m48888e(xmlPullParser);
            } else {
                m48887f(xmlPullParser);
            }
        }

        /* renamed from: e */
        private void m48888e(XmlPullParser xmlPullParser) throws ParserException {
            int size = this.f20943E.size();
            long a = m48901a(xmlPullParser, f20937q, C6011c.f17743b);
            int i = 1;
            if (a == C6011c.f17743b) {
                if (size == 0) {
                    a = 0;
                } else if (this.f20944F != -1) {
                    a = this.f20943E.get(size - 1).longValue() + this.f20944F;
                } else {
                    throw new ParserException("Unable to infer start time");
                }
            }
            this.f20943E.add(Long.valueOf(a));
            this.f20944F = m48901a(xmlPullParser, "d", C6011c.f17743b);
            long a2 = m48901a(xmlPullParser, f20938r, 1L);
            if (a2 <= 1 || this.f20944F != C6011c.f17743b) {
                while (true) {
                    long j = i;
                    if (j < a2) {
                        this.f20943E.add(Long.valueOf((this.f20944F * j) + a));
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
        private void m48887f(XmlPullParser xmlPullParser) throws ParserException {
            this.f20947u = m48886g(xmlPullParser);
            m48905a(f20923c, Integer.valueOf(this.f20947u));
            if (this.f20947u == 3) {
                this.f20948v = m48903a(xmlPullParser, f20927g);
            } else {
                this.f20948v = xmlPullParser.getAttributeValue(null, f20927g);
            }
            this.f20950x = xmlPullParser.getAttributeValue(null, f20928h);
            this.f20951y = m48903a(xmlPullParser, f20929i);
            this.f20952z = m48902a(xmlPullParser, f20930j, -1);
            this.f20939A = m48902a(xmlPullParser, f20931k, -1);
            this.f20940B = m48902a(xmlPullParser, f20932l, -1);
            this.f20941C = m48902a(xmlPullParser, f20933m, -1);
            this.f20942D = xmlPullParser.getAttributeValue(null, f20934n);
            m48905a(f20934n, this.f20942D);
            this.f20949w = m48902a(xmlPullParser, f20935o, -1);
            if (this.f20949w == -1) {
                this.f20949w = ((Long) m48906a(f20935o)).longValue();
            }
            this.f20943E = new ArrayList<>();
        }

        /* renamed from: g */
        private int m48886g(XmlPullParser xmlPullParser) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, f20923c);
            if (attributeValue == null) {
                throw new MissingFieldException(f20923c);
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

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC6558a
        /* renamed from: a */
        public void mo48891a(Object obj) {
            if (obj instanceof Format) {
                this.f20946t.add((Format) obj);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC6558a
        /* renamed from: a */
        public Object mo48892a() {
            Format[] formatArr = new Format[this.f20946t.size()];
            this.f20946t.toArray(formatArr);
            return new C6563a.C6565b(this.f20945s, this.f20951y, this.f20947u, this.f20948v, this.f20949w, this.f20950x, this.f20952z, this.f20939A, this.f20940B, this.f20941C, this.f20942D, formatArr, this.f20943E, this.f20944F);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$c */
    /* loaded from: classes4.dex */
    public static class C6560c extends AbstractC6558a {

        /* renamed from: a */
        public static final String f20892a = "QualityLevel";

        /* renamed from: b */
        private static final String f20893b = "Index";

        /* renamed from: c */
        private static final String f20894c = "Bitrate";

        /* renamed from: d */
        private static final String f20895d = "CodecPrivateData";

        /* renamed from: e */
        private static final String f20896e = "SamplingRate";

        /* renamed from: f */
        private static final String f20897f = "Channels";

        /* renamed from: g */
        private static final String f20898g = "FourCC";

        /* renamed from: h */
        private static final String f20899h = "Type";

        /* renamed from: i */
        private static final String f20900i = "Language";

        /* renamed from: j */
        private static final String f20901j = "MaxWidth";

        /* renamed from: k */
        private static final String f20902k = "MaxHeight";

        /* renamed from: l */
        private Format f20903l;

        public C6560c(AbstractC6558a aVar, String str) {
            super(aVar, str, f20892a);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC6558a
        /* renamed from: b */
        public void mo48889b(XmlPullParser xmlPullParser) throws ParserException {
            int intValue = ((Integer) m48906a(f20899h)).intValue();
            String attributeValue = xmlPullParser.getAttributeValue(null, f20893b);
            int b = m48899b(xmlPullParser, f20894c);
            String d = m48893d(m48903a(xmlPullParser, f20898g));
            if (intValue == 2) {
                this.f20903l = Format.m51124a(attributeValue, "video/mp4", d, (String) null, b, m48899b(xmlPullParser, f20901j), m48899b(xmlPullParser, f20902k), -1.0f, m48894c(xmlPullParser.getAttributeValue(null, f20895d)), 0);
            } else if (intValue == 1) {
                if (d == null) {
                    d = C6828n.f22589r;
                }
                int b2 = m48899b(xmlPullParser, f20897f);
                int b3 = m48899b(xmlPullParser, f20896e);
                List<byte[]> c = m48894c(xmlPullParser.getAttributeValue(null, f20895d));
                if (c.isEmpty() && C6828n.f22589r.equals(d)) {
                    c = Collections.singletonList(C6818d.m47710a(b3, b2));
                }
                this.f20903l = Format.m51123a(attributeValue, "audio/mp4", d, (String) null, b, b2, b3, c, 0, (String) m48906a(f20900i));
            } else if (intValue == 3) {
                this.f20903l = Format.m51122a(attributeValue, C6828n.f22550Q, d, null, b, 0, (String) m48906a(f20900i));
            } else {
                this.f20903l = Format.m51118b(attributeValue, C6828n.f22550Q, d, null, b, 0, null);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC6558a
        /* renamed from: a */
        public Object mo48892a() {
            return this.f20903l;
        }

        /* renamed from: c */
        private static List<byte[]> m48894c(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] i = C6812ad.m47728i(str);
                byte[][] b = C6818d.m47701b(i);
                if (b == null) {
                    arrayList.add(i);
                } else {
                    Collections.addAll(arrayList, b);
                }
            }
            return arrayList;
        }

        /* renamed from: d */
        private static String m48893d(String str) {
            if (str.equalsIgnoreCase("H264") || str.equalsIgnoreCase("X264") || str.equalsIgnoreCase("AVC1") || str.equalsIgnoreCase("DAVC")) {
                return "video/avc";
            }
            if (str.equalsIgnoreCase("AAC") || str.equalsIgnoreCase("AACL") || str.equalsIgnoreCase("AACH") || str.equalsIgnoreCase("AACP")) {
                return C6828n.f22589r;
            }
            if (str.equalsIgnoreCase("TTML")) {
                return C6828n.f22559Z;
            }
            if (str.equalsIgnoreCase(C3885c.f11431h) || str.equalsIgnoreCase(C7316a.f24387a)) {
                return C6828n.f22597z;
            }
            if (str.equalsIgnoreCase(C3885c.f11432i) || str.equalsIgnoreCase(C7378e.f24520a)) {
                return C6828n.f22534A;
            }
            if (str.equalsIgnoreCase("dtsc")) {
                return C6828n.f22537D;
            }
            if (str.equalsIgnoreCase(C3885c.f11435l) || str.equalsIgnoreCase(C3885c.f11434k)) {
                return C6828n.f22538E;
            }
            if (str.equalsIgnoreCase(C3885c.f11436m)) {
                return C6828n.f22539F;
            }
            if (str.equalsIgnoreCase("opus")) {
                return C6828n.f22541H;
            }
            return null;
        }
    }
}
