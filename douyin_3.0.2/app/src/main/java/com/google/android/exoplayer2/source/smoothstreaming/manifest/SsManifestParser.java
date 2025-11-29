package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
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
public class SsManifestParser implements ParsingLoadable.AbstractC2491a<SsManifest> {

    /* renamed from: a */
    private final XmlPullParserFactory f16732a;

    public SsManifestParser() {
        try {
            this.f16732a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: a */
    public SsManifest mo20431b(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser newPullParser = this.f16732a.newPullParser();
            newPullParser.setInput(inputStream, null);
            return (SsManifest) new C2379d(null, uri.toString()).m21479a(newPullParser);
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
    public static abstract class AbstractC2376a {

        /* renamed from: a */
        private final String f16733a;

        /* renamed from: b */
        private final String f16734b;

        /* renamed from: c */
        private final AbstractC2376a f16735c;

        /* renamed from: d */
        private final List<Pair<String, Object>> f16736d = new LinkedList();

        /* renamed from: a */
        protected abstract Object mo21467a();

        /* renamed from: a */
        protected void mo21466a(Object obj) {
        }

        /* renamed from: b */
        protected void mo21464b(XmlPullParser xmlPullParser) throws ParserException {
        }

        /* renamed from: b */
        protected boolean mo21465b(String str) {
            return false;
        }

        /* renamed from: c */
        protected void mo21471c(XmlPullParser xmlPullParser) {
        }

        /* renamed from: d */
        protected void mo21470d(XmlPullParser xmlPullParser) {
        }

        public AbstractC2376a(AbstractC2376a aVar, String str, String str2) {
            this.f16735c = aVar;
            this.f16733a = str;
            this.f16734b = str2;
        }

        /* renamed from: a */
        public final Object m21479a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            boolean z = false;
            int i = 0;
            while (true) {
                switch (xmlPullParser.getEventType()) {
                    case 1:
                        return null;
                    case 2:
                        String name = xmlPullParser.getName();
                        if (!this.f16734b.equals(name)) {
                            if (z) {
                                if (i <= 0) {
                                    if (!mo21465b(name)) {
                                        AbstractC2376a a = m21482a(this, name, this.f16733a);
                                        if (a != null) {
                                            mo21466a(a.m21479a(xmlPullParser));
                                            break;
                                        } else {
                                            i = 1;
                                            break;
                                        }
                                    } else {
                                        mo21464b(xmlPullParser);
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
                            mo21464b(xmlPullParser);
                            z = true;
                            break;
                        }
                    case 3:
                        if (z) {
                            if (i <= 0) {
                                String name2 = xmlPullParser.getName();
                                mo21470d(xmlPullParser);
                                if (mo21465b(name2)) {
                                    break;
                                } else {
                                    return mo21467a();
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
                            mo21471c(xmlPullParser);
                            break;
                        }
                        break;
                }
                xmlPullParser.next();
            }
        }

        /* renamed from: a */
        private AbstractC2376a m21482a(AbstractC2376a aVar, String str, String str2) {
            if (C2378c.f16743a.equals(str)) {
                return new C2378c(aVar, str2);
            }
            if (C2377b.f16737a.equals(str)) {
                return new C2377b(aVar, str2);
            }
            if (C2380e.f16772a.equals(str)) {
                return new C2380e(aVar, str2);
            }
            return null;
        }

        /* renamed from: a */
        protected final void m21480a(String str, Object obj) {
            this.f16736d.add(Pair.create(str, obj));
        }

        /* renamed from: a */
        protected final Object m21481a(String str) {
            for (int i = 0; i < this.f16736d.size(); i++) {
                Pair<String, Object> pair = this.f16736d.get(i);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            AbstractC2376a aVar = this.f16735c;
            if (aVar == null) {
                return null;
            }
            return aVar.m21481a(str);
        }

        /* renamed from: a */
        protected final String m21478a(XmlPullParser xmlPullParser, String str) throws MissingFieldException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new MissingFieldException(str);
        }

        /* renamed from: a */
        protected final int m21477a(XmlPullParser xmlPullParser, String str, int i) throws ParserException {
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
        protected final int m21474b(XmlPullParser xmlPullParser, String str) throws ParserException {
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
        protected final long m21476a(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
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
        protected final long m21473c(XmlPullParser xmlPullParser, String str) throws ParserException {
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
        protected final boolean m21475a(XmlPullParser xmlPullParser, String str, boolean z) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$d */
    /* loaded from: classes.dex */
    public static class C2379d extends AbstractC2376a {

        /* renamed from: a */
        public static final String f16755a = "SmoothStreamingMedia";

        /* renamed from: b */
        private static final String f16756b = "MajorVersion";

        /* renamed from: c */
        private static final String f16757c = "MinorVersion";

        /* renamed from: d */
        private static final String f16758d = "TimeScale";

        /* renamed from: e */
        private static final String f16759e = "DVRWindowLength";

        /* renamed from: f */
        private static final String f16760f = "Duration";

        /* renamed from: g */
        private static final String f16761g = "LookaheadCount";

        /* renamed from: h */
        private static final String f16762h = "IsLive";

        /* renamed from: j */
        private int f16764j;

        /* renamed from: k */
        private int f16765k;

        /* renamed from: l */
        private long f16766l;

        /* renamed from: m */
        private long f16767m;

        /* renamed from: n */
        private long f16768n;

        /* renamed from: p */
        private boolean f16770p;

        /* renamed from: o */
        private int f16769o = -1;

        /* renamed from: q */
        private SsManifest.C2381a f16771q = null;

        /* renamed from: i */
        private final List<SsManifest.C2382b> f16763i = new LinkedList();

        public C2379d(AbstractC2376a aVar, String str) {
            super(aVar, str, f16755a);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2376a
        /* renamed from: b */
        public void mo21464b(XmlPullParser xmlPullParser) throws ParserException {
            this.f16764j = m21474b(xmlPullParser, f16756b);
            this.f16765k = m21474b(xmlPullParser, f16757c);
            this.f16766l = m21476a(xmlPullParser, f16758d, 10000000L);
            this.f16767m = m21473c(xmlPullParser, f16760f);
            this.f16768n = m21476a(xmlPullParser, f16759e, 0L);
            this.f16769o = m21477a(xmlPullParser, f16761g, -1);
            this.f16770p = m21475a(xmlPullParser, f16762h, false);
            m21480a(f16758d, Long.valueOf(this.f16766l));
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2376a
        /* renamed from: a */
        public void mo21466a(Object obj) {
            if (obj instanceof SsManifest.C2382b) {
                this.f16763i.add((SsManifest.C2382b) obj);
            } else if (obj instanceof SsManifest.C2381a) {
                Assertions.m20400b(this.f16771q == null);
                this.f16771q = (SsManifest.C2381a) obj;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2376a
        /* renamed from: a */
        public Object mo21467a() {
            SsManifest.C2382b[] bVarArr = new SsManifest.C2382b[this.f16763i.size()];
            this.f16763i.toArray(bVarArr);
            SsManifest.C2381a aVar = this.f16771q;
            if (aVar != null) {
                DrmInitData drmInitData = new DrmInitData(new DrmInitData.SchemeData(aVar.f16813a, MimeTypes.f18431e, this.f16771q.f16814b));
                for (SsManifest.C2382b bVar : bVarArr) {
                    for (int i = 0; i < bVar.f16828j.length; i++) {
                        bVar.f16828j[i] = bVar.f16828j[i].m23791a(drmInitData);
                    }
                }
            }
            return new SsManifest(this.f16764j, this.f16765k, this.f16766l, this.f16767m, this.f16768n, this.f16769o, this.f16770p, this.f16771q, bVarArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$b */
    /* loaded from: classes.dex */
    public static class C2377b extends AbstractC2376a {

        /* renamed from: a */
        public static final String f16737a = "Protection";

        /* renamed from: b */
        public static final String f16738b = "ProtectionHeader";

        /* renamed from: c */
        public static final String f16739c = "SystemID";

        /* renamed from: d */
        private boolean f16740d;

        /* renamed from: e */
        private UUID f16741e;

        /* renamed from: f */
        private byte[] f16742f;

        public C2377b(AbstractC2376a aVar, String str) {
            super(aVar, str, f16737a);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2376a
        /* renamed from: b */
        public boolean mo21465b(String str) {
            return f16738b.equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2376a
        /* renamed from: b */
        public void mo21464b(XmlPullParser xmlPullParser) {
            if (f16738b.equals(xmlPullParser.getName())) {
                this.f16740d = true;
                this.f16741e = UUID.fromString(m21472c(xmlPullParser.getAttributeValue(null, f16739c)));
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2376a
        /* renamed from: c */
        public void mo21471c(XmlPullParser xmlPullParser) {
            if (this.f16740d) {
                this.f16742f = Base64.decode(xmlPullParser.getText(), 0);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2376a
        /* renamed from: d */
        public void mo21470d(XmlPullParser xmlPullParser) {
            if (f16738b.equals(xmlPullParser.getName())) {
                this.f16740d = false;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2376a
        /* renamed from: a */
        public Object mo21467a() {
            UUID uuid = this.f16741e;
            return new SsManifest.C2381a(uuid, PsshAtomUtil.m22918a(uuid, this.f16742f));
        }

        /* renamed from: c */
        private static String m21472c(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$e */
    /* loaded from: classes.dex */
    public static class C2380e extends AbstractC2376a {

        /* renamed from: a */
        public static final String f16772a = "StreamIndex";

        /* renamed from: b */
        private static final String f16773b = "c";

        /* renamed from: c */
        private static final String f16774c = "Type";

        /* renamed from: d */
        private static final String f16775d = "audio";

        /* renamed from: e */
        private static final String f16776e = "video";

        /* renamed from: f */
        private static final String f16777f = "text";

        /* renamed from: g */
        private static final String f16778g = "Subtype";

        /* renamed from: h */
        private static final String f16779h = "Name";

        /* renamed from: i */
        private static final String f16780i = "Url";

        /* renamed from: j */
        private static final String f16781j = "MaxWidth";

        /* renamed from: k */
        private static final String f16782k = "MaxHeight";

        /* renamed from: l */
        private static final String f16783l = "DisplayWidth";

        /* renamed from: m */
        private static final String f16784m = "DisplayHeight";

        /* renamed from: n */
        private static final String f16785n = "Language";

        /* renamed from: o */
        private static final String f16786o = "TimeScale";

        /* renamed from: p */
        private static final String f16787p = "d";

        /* renamed from: q */
        private static final String f16788q = "t";

        /* renamed from: r */
        private static final String f16789r = "r";

        /* renamed from: A */
        private int f16790A;

        /* renamed from: B */
        private int f16791B;

        /* renamed from: C */
        private int f16792C;

        /* renamed from: D */
        private String f16793D;

        /* renamed from: E */
        private ArrayList<Long> f16794E;

        /* renamed from: F */
        private long f16795F;

        /* renamed from: s */
        private final String f16796s;

        /* renamed from: t */
        private final List<Format> f16797t = new LinkedList();

        /* renamed from: u */
        private int f16798u;

        /* renamed from: v */
        private String f16799v;

        /* renamed from: w */
        private long f16800w;

        /* renamed from: x */
        private String f16801x;

        /* renamed from: y */
        private String f16802y;

        /* renamed from: z */
        private int f16803z;

        public C2380e(AbstractC2376a aVar, String str) {
            super(aVar, str, f16772a);
            this.f16796s = str;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2376a
        /* renamed from: b */
        public boolean mo21465b(String str) {
            return f16773b.equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2376a
        /* renamed from: b */
        public void mo21464b(XmlPullParser xmlPullParser) throws ParserException {
            if (f16773b.equals(xmlPullParser.getName())) {
                m21463e(xmlPullParser);
            } else {
                m21462f(xmlPullParser);
            }
        }

        /* renamed from: e */
        private void m21463e(XmlPullParser xmlPullParser) throws ParserException {
            int size = this.f16794E.size();
            long a = m21476a(xmlPullParser, f16788q, C2061C.f13111b);
            int i = 1;
            if (a == C2061C.f13111b) {
                if (size == 0) {
                    a = 0;
                } else if (this.f16795F != -1) {
                    a = this.f16794E.get(size - 1).longValue() + this.f16795F;
                } else {
                    throw new ParserException("Unable to infer start time");
                }
            }
            this.f16794E.add(Long.valueOf(a));
            this.f16795F = m21476a(xmlPullParser, f16787p, C2061C.f13111b);
            long a2 = m21476a(xmlPullParser, f16789r, 1L);
            if (a2 <= 1 || this.f16795F != C2061C.f13111b) {
                while (true) {
                    long j = i;
                    if (j < a2) {
                        this.f16794E.add(Long.valueOf((this.f16795F * j) + a));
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
        private void m21462f(XmlPullParser xmlPullParser) throws ParserException {
            this.f16798u = m21461g(xmlPullParser);
            m21480a(f16774c, Integer.valueOf(this.f16798u));
            if (this.f16798u == 3) {
                this.f16799v = m21478a(xmlPullParser, f16778g);
            } else {
                this.f16799v = xmlPullParser.getAttributeValue(null, f16778g);
            }
            this.f16801x = xmlPullParser.getAttributeValue(null, f16779h);
            this.f16802y = m21478a(xmlPullParser, f16780i);
            this.f16803z = m21477a(xmlPullParser, f16781j, -1);
            this.f16790A = m21477a(xmlPullParser, f16782k, -1);
            this.f16791B = m21477a(xmlPullParser, f16783l, -1);
            this.f16792C = m21477a(xmlPullParser, f16784m, -1);
            this.f16793D = xmlPullParser.getAttributeValue(null, f16785n);
            m21480a(f16785n, this.f16793D);
            this.f16800w = m21477a(xmlPullParser, f16786o, -1);
            if (this.f16800w == -1) {
                this.f16800w = ((Long) m21481a(f16786o)).longValue();
            }
            this.f16794E = new ArrayList<>();
        }

        /* renamed from: g */
        private int m21461g(XmlPullParser xmlPullParser) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, f16774c);
            if (attributeValue == null) {
                throw new MissingFieldException(f16774c);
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

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2376a
        /* renamed from: a */
        public void mo21466a(Object obj) {
            if (obj instanceof Format) {
                this.f16797t.add((Format) obj);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2376a
        /* renamed from: a */
        public Object mo21467a() {
            Format[] formatArr = new Format[this.f16797t.size()];
            this.f16797t.toArray(formatArr);
            return new SsManifest.C2382b(this.f16796s, this.f16802y, this.f16798u, this.f16799v, this.f16800w, this.f16801x, this.f16803z, this.f16790A, this.f16791B, this.f16792C, this.f16793D, formatArr, this.f16794E, this.f16795F);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$c */
    /* loaded from: classes.dex */
    public static class C2378c extends AbstractC2376a {

        /* renamed from: a */
        public static final String f16743a = "QualityLevel";

        /* renamed from: b */
        private static final String f16744b = "Index";

        /* renamed from: c */
        private static final String f16745c = "Bitrate";

        /* renamed from: d */
        private static final String f16746d = "CodecPrivateData";

        /* renamed from: e */
        private static final String f16747e = "SamplingRate";

        /* renamed from: f */
        private static final String f16748f = "Channels";

        /* renamed from: g */
        private static final String f16749g = "FourCC";

        /* renamed from: h */
        private static final String f16750h = "Type";

        /* renamed from: i */
        private static final String f16751i = "Language";

        /* renamed from: j */
        private static final String f16752j = "MaxWidth";

        /* renamed from: k */
        private static final String f16753k = "MaxHeight";

        /* renamed from: l */
        private Format f16754l;

        public C2378c(AbstractC2376a aVar, String str) {
            super(aVar, str, f16743a);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2376a
        /* renamed from: b */
        public void mo21464b(XmlPullParser xmlPullParser) throws ParserException {
            int intValue = ((Integer) m21481a(f16750h)).intValue();
            String attributeValue = xmlPullParser.getAttributeValue(null, f16744b);
            int b = m21474b(xmlPullParser, f16745c);
            String d = m21468d(m21478a(xmlPullParser, f16749g));
            if (intValue == 2) {
                this.f16754l = Format.m23774a(attributeValue, MimeTypes.f18431e, d, (String) null, b, m21474b(xmlPullParser, f16752j), m21474b(xmlPullParser, f16753k), -1.0f, m21469c(xmlPullParser.getAttributeValue(null, f16746d)), 0);
            } else if (intValue == 1) {
                if (d == null) {
                    d = MimeTypes.f18444r;
                }
                int b2 = m21474b(xmlPullParser, f16748f);
                int b3 = m21474b(xmlPullParser, f16747e);
                List<byte[]> c = m21469c(xmlPullParser.getAttributeValue(null, f16746d));
                this.f16754l = Format.m23773a(attributeValue, MimeTypes.f18443q, d, (String) null, b, b2, b3, (!c.isEmpty() || !MimeTypes.f18444r.equals(d)) ? c : Collections.singletonList(CodecSpecificDataUtil.m20302a(b3, b2)), 0, (String) m21481a(f16751i));
            } else if (intValue == 3) {
                this.f16754l = Format.m23772a(attributeValue, MimeTypes.f18405Q, d, null, b, 0, (String) m21481a(f16751i));
            } else {
                this.f16754l = Format.m23768b(attributeValue, MimeTypes.f18405Q, d, null, b, 0, null);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.AbstractC2376a
        /* renamed from: a */
        public Object mo21467a() {
            return this.f16754l;
        }

        /* renamed from: c */
        private static List<byte[]> m21469c(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] i = C2493ab.m20320i(str);
                byte[][] b = CodecSpecificDataUtil.m20293b(i);
                if (b == null) {
                    arrayList.add(i);
                } else {
                    Collections.addAll(arrayList, b);
                }
            }
            return arrayList;
        }

        /* renamed from: d */
        private static String m21468d(String str) {
            if (str.equalsIgnoreCase("H264") || str.equalsIgnoreCase("X264") || str.equalsIgnoreCase("AVC1") || str.equalsIgnoreCase("DAVC")) {
                return MimeTypes.f18434h;
            }
            if (str.equalsIgnoreCase("AAC") || str.equalsIgnoreCase("AACL") || str.equalsIgnoreCase("AACH") || str.equalsIgnoreCase("AACP")) {
                return MimeTypes.f18444r;
            }
            if (str.equalsIgnoreCase("TTML")) {
                return MimeTypes.f18414Z;
            }
            if (str.equalsIgnoreCase("ac-3") || str.equalsIgnoreCase("dac3")) {
                return MimeTypes.f18452z;
            }
            if (str.equalsIgnoreCase("ec-3") || str.equalsIgnoreCase("dec3")) {
                return MimeTypes.f18389A;
            }
            if (str.equalsIgnoreCase("dtsc")) {
                return MimeTypes.f18392D;
            }
            if (str.equalsIgnoreCase("dtsh") || str.equalsIgnoreCase("dtsl")) {
                return MimeTypes.f18393E;
            }
            if (str.equalsIgnoreCase("dtse")) {
                return MimeTypes.f18394F;
            }
            if (str.equalsIgnoreCase("opus")) {
                return MimeTypes.f18396H;
            }
            return null;
        }
    }
}
