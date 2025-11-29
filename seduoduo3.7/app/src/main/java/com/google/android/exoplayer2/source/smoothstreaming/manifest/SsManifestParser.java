package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Util;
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
public class SsManifestParser implements ParsingLoadable.Parser<SsManifest> {

    /* renamed from: a */
    public final XmlPullParserFactory f17978a;

    /* loaded from: classes.dex */
    public static class MissingFieldException extends ParserException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public MissingFieldException(java.lang.String r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.MissingFieldException.<init>(java.lang.String):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ProtectionParser extends ElementParser {

        /* renamed from: e */
        public boolean f17983e;

        /* renamed from: f */
        public UUID f17984f;

        /* renamed from: g */
        public byte[] f17985g;

        public ProtectionParser(ElementParser elementParser, String str) {
            super(elementParser, str, "Protection");
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* renamed from: a */
        public Object mo26986a() {
            UUID uuid = this.f17984f;
            return new SsManifest.ProtectionElement(uuid, PsshAtomUtil.m29003a(uuid, this.f17985g), m26994a(this.f17985g));
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* renamed from: b */
        public boolean mo26984b(String str) {
            return "ProtectionHeader".equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* renamed from: c */
        public void mo26983c(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f17983e = true;
                this.f17984f = UUID.fromString(m26990c(xmlPullParser.getAttributeValue(null, "SystemID")));
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* renamed from: d */
        public void mo26989d(XmlPullParser xmlPullParser) {
            if (this.f17983e) {
                this.f17985g = Base64.decode(xmlPullParser.getText(), 0);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* renamed from: b */
        public void mo26992b(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f17983e = false;
            }
        }

        /* renamed from: a */
        public static TrackEncryptionBox[] m26994a(byte[] bArr) {
            return new TrackEncryptionBox[]{new TrackEncryptionBox(true, null, 8, m26991b(bArr), 0, 0, null)};
        }

        /* renamed from: b */
        public static byte[] m26991b(byte[] bArr) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < bArr.length; i += 2) {
                sb.append((char) bArr[i]);
            }
            String sb2 = sb.toString();
            byte[] decode = Base64.decode(sb2.substring(sb2.indexOf("<KID>") + 5, sb2.indexOf("</KID>")), 0);
            m26993a(decode, 0, 3);
            m26993a(decode, 1, 2);
            m26993a(decode, 4, 5);
            m26993a(decode, 6, 7);
            return decode;
        }

        /* renamed from: a */
        public static void m26993a(byte[] bArr, int i, int i2) {
            byte b = bArr[i];
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }

        /* renamed from: c */
        public static String m26990c(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }
    }

    public SsManifestParser() {
        try {
            this.f17978a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class StreamIndexParser extends ElementParser {

        /* renamed from: e */
        public final String f17996e;

        /* renamed from: f */
        public final List<Format> f17997f = new LinkedList();

        /* renamed from: g */
        public int f17998g;

        /* renamed from: h */
        public String f17999h;

        /* renamed from: i */
        public long f18000i;

        /* renamed from: j */
        public String f18001j;

        /* renamed from: k */
        public String f18002k;

        /* renamed from: l */
        public int f18003l;

        /* renamed from: m */
        public int f18004m;

        /* renamed from: n */
        public int f18005n;

        /* renamed from: o */
        public int f18006o;

        /* renamed from: p */
        public String f18007p;

        /* renamed from: q */
        public ArrayList<Long> f18008q;

        /* renamed from: r */
        public long f18009r;

        public StreamIndexParser(ElementParser elementParser, String str) {
            super(elementParser, str, "StreamIndex");
            this.f17996e = str;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* renamed from: a */
        public void mo26985a(Object obj) {
            if (obj instanceof Format) {
                this.f17997f.add((Format) obj);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* renamed from: b */
        public boolean mo26984b(String str) {
            return "c".equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* renamed from: c */
        public void mo26983c(XmlPullParser xmlPullParser) throws ParserException {
            if ("c".equals(xmlPullParser.getName())) {
                m26981f(xmlPullParser);
            } else {
                m26982e(xmlPullParser);
            }
        }

        /* renamed from: e */
        public final void m26982e(XmlPullParser xmlPullParser) throws ParserException {
            this.f17998g = m26980g(xmlPullParser);
            m27002a("Type", Integer.valueOf(this.f17998g));
            if (this.f17998g == 3) {
                this.f17999h = m26995c(xmlPullParser, "Subtype");
            } else {
                this.f17999h = xmlPullParser.getAttributeValue(null, "Subtype");
            }
            m27002a("Subtype", this.f17999h);
            this.f18001j = xmlPullParser.getAttributeValue(null, "Name");
            this.f18002k = m26995c(xmlPullParser, "Url");
            this.f18003l = m26999a(xmlPullParser, "MaxWidth", -1);
            this.f18004m = m26999a(xmlPullParser, "MaxHeight", -1);
            this.f18005n = m26999a(xmlPullParser, "DisplayWidth", -1);
            this.f18006o = m26999a(xmlPullParser, "DisplayHeight", -1);
            this.f18007p = xmlPullParser.getAttributeValue(null, "Language");
            m27002a("Language", this.f18007p);
            this.f18000i = m26999a(xmlPullParser, "TimeScale", -1);
            if (this.f18000i == -1) {
                this.f18000i = ((Long) m27003a("TimeScale")).longValue();
            }
            this.f18008q = new ArrayList<>();
        }

        /* renamed from: f */
        public final void m26981f(XmlPullParser xmlPullParser) throws ParserException {
            int size = this.f18008q.size();
            long a = m26998a(xmlPullParser, "t", -9223372036854775807L);
            int i = 1;
            if (a == -9223372036854775807L) {
                if (size == 0) {
                    a = 0;
                } else if (this.f18009r != -1) {
                    a = this.f18008q.get(size - 1).longValue() + this.f18009r;
                } else {
                    throw new ParserException("Unable to infer start time");
                }
            }
            this.f18008q.add(Long.valueOf(a));
            this.f18009r = m26998a(xmlPullParser, "d", -9223372036854775807L);
            long a2 = m26998a(xmlPullParser, "r", 1L);
            if (a2 <= 1 || this.f18009r != -9223372036854775807L) {
                while (true) {
                    long j = i;
                    if (j < a2) {
                        this.f18008q.add(Long.valueOf((this.f18009r * j) + a));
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
        public final int m26980g(XmlPullParser xmlPullParser) throws ParserException {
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
                StringBuilder sb = new StringBuilder(String.valueOf(attributeValue).length() + 19);
                sb.append("Invalid key value[");
                sb.append(attributeValue);
                sb.append("]");
                throw new ParserException(sb.toString());
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* renamed from: a */
        public Object mo26986a() {
            Format[] formatArr = new Format[this.f17997f.size()];
            this.f17997f.toArray(formatArr);
            return new SsManifest.StreamElement(this.f17996e, this.f18002k, this.f17998g, this.f17999h, this.f18000i, this.f18001j, this.f18003l, this.f18004m, this.f18005n, this.f18006o, this.f18007p, formatArr, this.f18008q, this.f18009r);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    /* renamed from: a */
    public SsManifest mo12153a(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser newPullParser = this.f17978a.newPullParser();
            newPullParser.setInput(inputStream, null);
            return (SsManifest) new SmoothStreamingMediaParser(null, uri.toString()).m27001a(newPullParser);
        } catch (XmlPullParserException e) {
            throw new ParserException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SmoothStreamingMediaParser extends ElementParser {

        /* renamed from: f */
        public int f17988f;

        /* renamed from: g */
        public int f17989g;

        /* renamed from: h */
        public long f17990h;

        /* renamed from: i */
        public long f17991i;

        /* renamed from: j */
        public long f17992j;

        /* renamed from: l */
        public boolean f17994l;

        /* renamed from: k */
        public int f17993k = -1;
        @Nullable

        /* renamed from: m */
        public SsManifest.ProtectionElement f17995m = null;

        /* renamed from: e */
        public final List<SsManifest.StreamElement> f17987e = new LinkedList();

        public SmoothStreamingMediaParser(ElementParser elementParser, String str) {
            super(elementParser, str, "SmoothStreamingMedia");
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* renamed from: a */
        public void mo26985a(Object obj) {
            if (obj instanceof SsManifest.StreamElement) {
                this.f17987e.add((SsManifest.StreamElement) obj);
            } else if (obj instanceof SsManifest.ProtectionElement) {
                Assertions.m25710b(this.f17995m == null);
                this.f17995m = (SsManifest.ProtectionElement) obj;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* renamed from: c */
        public void mo26983c(XmlPullParser xmlPullParser) throws ParserException {
            this.f17988f = m27000a(xmlPullParser, "MajorVersion");
            this.f17989g = m27000a(xmlPullParser, "MinorVersion");
            this.f17990h = m26998a(xmlPullParser, "TimeScale", 10000000L);
            this.f17991i = m26996b(xmlPullParser, "Duration");
            this.f17992j = m26998a(xmlPullParser, "DVRWindowLength", 0L);
            this.f17993k = m26999a(xmlPullParser, "LookaheadCount", -1);
            this.f17994l = m26997a(xmlPullParser, "IsLive", false);
            m27002a("TimeScale", Long.valueOf(this.f17990h));
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* renamed from: a */
        public Object mo26986a() {
            SsManifest.StreamElement[] streamElementArr = new SsManifest.StreamElement[this.f17987e.size()];
            this.f17987e.toArray(streamElementArr);
            SsManifest.ProtectionElement protectionElement = this.f17995m;
            if (protectionElement != null) {
                DrmInitData drmInitData = new DrmInitData(new DrmInitData.SchemeData(protectionElement.f17959a, "video/mp4", protectionElement.f17960b));
                for (SsManifest.StreamElement streamElement : streamElementArr) {
                    int i = streamElement.f17962a;
                    if (i == 2 || i == 1) {
                        Format[] formatArr = streamElement.f17971j;
                        for (int i2 = 0; i2 < formatArr.length; i2++) {
                            formatArr[i2] = formatArr[i2].m30541a().m30526a(drmInitData).m30531a();
                        }
                    }
                }
            }
            return new SsManifest(this.f17988f, this.f17989g, this.f17990h, this.f17991i, this.f17992j, this.f17993k, this.f17994l, this.f17995m, streamElementArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class ElementParser {

        /* renamed from: a */
        public final String f17979a;

        /* renamed from: b */
        public final String f17980b;
        @Nullable

        /* renamed from: c */
        public final ElementParser f17981c;

        /* renamed from: d */
        public final List<Pair<String, Object>> f17982d = new LinkedList();

        public ElementParser(@Nullable ElementParser elementParser, String str, String str2) {
            this.f17981c = elementParser;
            this.f17979a = str;
            this.f17980b = str2;
        }

        /* renamed from: a */
        public abstract Object mo26986a();

        /* renamed from: a */
        public final Object m27001a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            boolean z = false;
            int i = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                if (eventType == 1) {
                    return null;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (this.f17980b.equals(name)) {
                        mo26983c(xmlPullParser);
                        z = true;
                    } else if (z) {
                        if (i > 0) {
                            i++;
                        } else if (mo26984b(name)) {
                            mo26983c(xmlPullParser);
                        } else {
                            ElementParser a = m27004a(this, name, this.f17979a);
                            if (a == null) {
                                i = 1;
                            } else {
                                mo26985a(a.m27001a(xmlPullParser));
                            }
                        }
                    }
                } else if (eventType != 3) {
                    if (eventType == 4 && z && i == 0) {
                        mo26989d(xmlPullParser);
                    }
                } else if (!z) {
                    continue;
                } else if (i > 0) {
                    i--;
                } else {
                    String name2 = xmlPullParser.getName();
                    mo26992b(xmlPullParser);
                    if (!mo26984b(name2)) {
                        return mo26986a();
                    }
                }
                xmlPullParser.next();
            }
        }

        /* renamed from: a */
        public void mo26985a(Object obj) {
        }

        /* renamed from: b */
        public final long m26996b(XmlPullParser xmlPullParser, String str) throws ParserException {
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
        public void mo26992b(XmlPullParser xmlPullParser) {
        }

        /* renamed from: b */
        public boolean mo26984b(String str) {
            return false;
        }

        /* renamed from: c */
        public final String m26995c(XmlPullParser xmlPullParser, String str) throws MissingFieldException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new MissingFieldException(str);
        }

        /* renamed from: c */
        public void mo26983c(XmlPullParser xmlPullParser) throws ParserException {
        }

        /* renamed from: d */
        public void mo26989d(XmlPullParser xmlPullParser) {
        }

        /* renamed from: a */
        public final ElementParser m27004a(ElementParser elementParser, String str, String str2) {
            if ("QualityLevel".equals(str)) {
                return new QualityLevelParser(elementParser, str2);
            }
            if ("Protection".equals(str)) {
                return new ProtectionParser(elementParser, str2);
            }
            if ("StreamIndex".equals(str)) {
                return new StreamIndexParser(elementParser, str2);
            }
            return null;
        }

        /* renamed from: a */
        public final void m27002a(String str, @Nullable Object obj) {
            this.f17982d.add(Pair.create(str, obj));
        }

        @Nullable
        /* renamed from: a */
        public final Object m27003a(String str) {
            for (int i = 0; i < this.f17982d.size(); i++) {
                Pair<String, Object> pair = this.f17982d.get(i);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            ElementParser elementParser = this.f17981c;
            if (elementParser == null) {
                return null;
            }
            return elementParser.m27003a(str);
        }

        /* renamed from: a */
        public final int m26999a(XmlPullParser xmlPullParser, String str, int i) throws ParserException {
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
        public final int m27000a(XmlPullParser xmlPullParser, String str) throws ParserException {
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
        public final long m26998a(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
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
        public final boolean m26997a(XmlPullParser xmlPullParser, String str, boolean z) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class QualityLevelParser extends ElementParser {

        /* renamed from: e */
        public Format f17986e;

        public QualityLevelParser(ElementParser elementParser, String str) {
            super(elementParser, str, "QualityLevel");
        }

        @Nullable
        /* renamed from: d */
        public static String m26987d(String str) {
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

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* renamed from: a */
        public Object mo26986a() {
            return this.f17986e;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* renamed from: c */
        public void mo26983c(XmlPullParser xmlPullParser) throws ParserException {
            Format.Builder builder = new Format.Builder();
            String d = m26987d(m26995c(xmlPullParser, "FourCC"));
            int intValue = ((Integer) m27003a("Type")).intValue();
            if (intValue == 2) {
                builder.m30516b("video/mp4").m30485p(m27000a(xmlPullParser, "MaxWidth")).m30506f(m27000a(xmlPullParser, "MaxHeight")).m30521a(m26988c(xmlPullParser.getAttributeValue(null, "CodecPrivateData")));
            } else if (intValue == 1) {
                if (d == null) {
                    d = "audio/mp4a-latm";
                }
                int a = m27000a(xmlPullParser, "Channels");
                int a2 = m27000a(xmlPullParser, "SamplingRate");
                List<byte[]> c = m26988c(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                if (c.isEmpty() && "audio/mp4a-latm".equals(d)) {
                    c = Collections.singletonList(AacUtil.m29911a(a2, a));
                }
                builder.m30516b("audio/mp4").m30515c(a).m30491m(a2).m30521a(c);
            } else if (intValue == 3) {
                String str = (String) m27003a("Subtype");
                int i = 0;
                if (str != null) {
                    char c2 = 65535;
                    int hashCode = str.hashCode();
                    if (hashCode != 2061026) {
                        if (hashCode == 2094737 && str.equals("DESC")) {
                            c2 = 1;
                        }
                    } else if (str.equals("CAPT")) {
                        c2 = 0;
                    }
                    if (c2 == 0) {
                        i = 64;
                    } else if (c2 == 1) {
                        i = 1024;
                    }
                }
                builder.m30516b("application/mp4").m30495k(i);
            } else {
                builder.m30516b("application/mp4");
            }
            this.f17986e = builder.m30513c(xmlPullParser.getAttributeValue(null, "Index")).m30510d((String) m27003a("Name")).m30504f(d).m30518b(m27000a(xmlPullParser, "Bitrate")).m30507e((String) m27003a("Language")).m30531a();
        }

        /* renamed from: c */
        public static List<byte[]> m26988c(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] a = Util.m25333a(str);
                byte[][] b = CodecSpecificDataUtil.m25695b(a);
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
