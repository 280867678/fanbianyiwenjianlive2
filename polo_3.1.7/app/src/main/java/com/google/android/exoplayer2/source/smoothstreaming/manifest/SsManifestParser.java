package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.m0.v.j;
import e.j.a.a.r0.l0.f.a;
import e.j.a.a.v0.x;
import e.j.a.a.w0.h;
import e.j.a.a.w0.i0;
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
public class SsManifestParser implements x.a<e.j.a.a.r0.l0.f.a> {

    /* renamed from: b  reason: collision with root package name */
    public final XmlPullParserFactory f2525b;

    /* loaded from: classes.dex */
    public static class MissingFieldException extends ParserException {
        public MissingFieldException(String str) {
            super("Missing required field: " + str);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends a {

        /* renamed from: e  reason: collision with root package name */
        public boolean f2530e;

        /* renamed from: f  reason: collision with root package name */
        public UUID f2531f;

        /* renamed from: g  reason: collision with root package name */
        public byte[] f2532g;

        public b(a aVar, String str) {
            super(aVar, str, "Protection");
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.a
        public Object a() {
            UUID uuid = this.f2531f;
            return new a.C0102a(uuid, j.a(uuid, this.f2532g));
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.a
        public boolean b(String str) {
            return "ProtectionHeader".equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.a
        public void c(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f2530e = true;
                this.f2531f = UUID.fromString(c(xmlPullParser.getAttributeValue(null, "SystemID")));
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.a
        public void d(XmlPullParser xmlPullParser) {
            if (this.f2530e) {
                this.f2532g = Base64.decode(xmlPullParser.getText(), 0);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.a
        public void b(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f2530e = false;
            }
        }

        public static String c(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }
    }

    public SsManifestParser() {
        try {
            this.f2525b = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    /* loaded from: classes.dex */
    public static class e extends a {

        /* renamed from: e  reason: collision with root package name */
        public final String f2539e;

        /* renamed from: f  reason: collision with root package name */
        public final List<Format> f2540f = new LinkedList();

        /* renamed from: g  reason: collision with root package name */
        public int f2541g;

        /* renamed from: h  reason: collision with root package name */
        public String f2542h;

        /* renamed from: i  reason: collision with root package name */
        public long f2543i;
        public String j;
        public String k;
        public int l;
        public int m;
        public int n;
        public int o;
        public String p;
        public ArrayList<Long> q;
        public long r;

        public e(a aVar, String str) {
            super(aVar, str, "StreamIndex");
            this.f2539e = str;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.a
        public void a(Object obj) {
            if (obj instanceof Format) {
                this.f2540f.add((Format) obj);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.a
        public boolean b(String str) {
            return "c".equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.a
        public void c(XmlPullParser xmlPullParser) throws ParserException {
            if ("c".equals(xmlPullParser.getName())) {
                f(xmlPullParser);
            } else {
                e(xmlPullParser);
            }
        }

        public final void e(XmlPullParser xmlPullParser) throws ParserException {
            this.f2541g = g(xmlPullParser);
            a("Type", Integer.valueOf(this.f2541g));
            if (this.f2541g == 3) {
                this.f2542h = c(xmlPullParser, "Subtype");
            } else {
                this.f2542h = xmlPullParser.getAttributeValue(null, "Subtype");
            }
            this.j = xmlPullParser.getAttributeValue(null, "Name");
            this.k = c(xmlPullParser, "Url");
            this.l = a(xmlPullParser, "MaxWidth", -1);
            this.m = a(xmlPullParser, "MaxHeight", -1);
            this.n = a(xmlPullParser, "DisplayWidth", -1);
            this.o = a(xmlPullParser, "DisplayHeight", -1);
            this.p = xmlPullParser.getAttributeValue(null, "Language");
            a("Language", this.p);
            this.f2543i = a(xmlPullParser, "TimeScale", -1);
            if (this.f2543i == -1) {
                this.f2543i = ((Long) a("TimeScale")).longValue();
            }
            this.q = new ArrayList<>();
        }

        public final void f(XmlPullParser xmlPullParser) throws ParserException {
            int size = this.q.size();
            long a2 = a(xmlPullParser, "t", -9223372036854775807L);
            int i2 = 1;
            if (a2 == -9223372036854775807L) {
                if (size == 0) {
                    a2 = 0;
                } else if (this.r != -1) {
                    a2 = this.q.get(size - 1).longValue() + this.r;
                } else {
                    throw new ParserException("Unable to infer start time");
                }
            }
            this.q.add(Long.valueOf(a2));
            this.r = a(xmlPullParser, e.t.a.h.f.k.w.e.d.d.f13663a, -9223372036854775807L);
            long a3 = a(xmlPullParser, "r", 1L);
            if (a3 <= 1 || this.r != -9223372036854775807L) {
                while (true) {
                    long j = i2;
                    if (j < a3) {
                        this.q.add(Long.valueOf((this.r * j) + a2));
                        i2++;
                    } else {
                        return;
                    }
                }
            } else {
                throw new ParserException("Repeated chunk with unspecified duration");
            }
        }

        public final int g(XmlPullParser xmlPullParser) throws ParserException {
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

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.a
        public Object a() {
            Format[] formatArr = new Format[this.f2540f.size()];
            this.f2540f.toArray(formatArr);
            return new a.b(this.f2539e, this.k, this.f2541g, this.f2542h, this.f2543i, this.j, this.l, this.m, this.n, this.o, this.p, formatArr, this.q, this.r);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.j.a.a.v0.x.a
    public e.j.a.a.r0.l0.f.a a(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser newPullParser = this.f2525b.newPullParser();
            newPullParser.setInput(inputStream, null);
            return (e.j.a.a.r0.l0.f.a) new d(null, uri.toString()).a(newPullParser);
        } catch (XmlPullParserException e2) {
            throw new ParserException(e2);
        }
    }

    /* loaded from: classes.dex */
    public static class d extends a {

        /* renamed from: f  reason: collision with root package name */
        public int f2535f;

        /* renamed from: g  reason: collision with root package name */
        public int f2536g;

        /* renamed from: h  reason: collision with root package name */
        public long f2537h;

        /* renamed from: i  reason: collision with root package name */
        public long f2538i;
        public long j;
        public boolean l;
        public int k = -1;
        public a.C0102a m = null;

        /* renamed from: e  reason: collision with root package name */
        public final List<a.b> f2534e = new LinkedList();

        public d(a aVar, String str) {
            super(aVar, str, "SmoothStreamingMedia");
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.a
        public void a(Object obj) {
            if (obj instanceof a.b) {
                this.f2534e.add((a.b) obj);
            } else if (obj instanceof a.C0102a) {
                e.j.a.a.w0.e.b(this.m == null);
                this.m = (a.C0102a) obj;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.a
        public void c(XmlPullParser xmlPullParser) throws ParserException {
            this.f2535f = a(xmlPullParser, "MajorVersion");
            this.f2536g = a(xmlPullParser, "MinorVersion");
            this.f2537h = a(xmlPullParser, "TimeScale", 10000000L);
            this.f2538i = b(xmlPullParser, "Duration");
            this.j = a(xmlPullParser, "DVRWindowLength", 0L);
            this.k = a(xmlPullParser, "LookaheadCount", -1);
            this.l = a(xmlPullParser, "IsLive", false);
            a("TimeScale", Long.valueOf(this.f2537h));
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.a
        public Object a() {
            a.b[] bVarArr = new a.b[this.f2534e.size()];
            this.f2534e.toArray(bVarArr);
            a.C0102a aVar = this.m;
            if (aVar != null) {
                DrmInitData drmInitData = new DrmInitData(new DrmInitData.SchemeData(aVar.f10283a, "video/mp4", aVar.f10284b));
                for (a.b bVar : bVarArr) {
                    int i2 = bVar.f10285a;
                    if (i2 == 2 || i2 == 1) {
                        Format[] formatArr = bVar.j;
                        for (int i3 = 0; i3 < formatArr.length; i3++) {
                            formatArr[i3] = formatArr[i3].a(drmInitData);
                        }
                    }
                }
            }
            return new e.j.a.a.r0.l0.f.a(this.f2535f, this.f2536g, this.f2537h, this.f2538i, this.j, this.k, this.l, this.m, bVarArr);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f2526a;

        /* renamed from: b  reason: collision with root package name */
        public final String f2527b;

        /* renamed from: c  reason: collision with root package name */
        public final a f2528c;

        /* renamed from: d  reason: collision with root package name */
        public final List<Pair<String, Object>> f2529d = new LinkedList();

        public a(a aVar, String str, String str2) {
            this.f2528c = aVar;
            this.f2526a = str;
            this.f2527b = str2;
        }

        public abstract Object a();

        public final Object a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            boolean z = false;
            int i2 = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                if (eventType == 1) {
                    return null;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (this.f2527b.equals(name)) {
                        c(xmlPullParser);
                        z = true;
                    } else if (z) {
                        if (i2 > 0) {
                            i2++;
                        } else if (b(name)) {
                            c(xmlPullParser);
                        } else {
                            a a2 = a(this, name, this.f2526a);
                            if (a2 == null) {
                                i2 = 1;
                            } else {
                                a(a2.a(xmlPullParser));
                            }
                        }
                    }
                } else if (eventType != 3) {
                    if (eventType == 4 && z && i2 == 0) {
                        d(xmlPullParser);
                    }
                } else if (!z) {
                    continue;
                } else if (i2 > 0) {
                    i2--;
                } else {
                    String name2 = xmlPullParser.getName();
                    b(xmlPullParser);
                    if (!b(name2)) {
                        return a();
                    }
                }
                xmlPullParser.next();
            }
        }

        public void a(Object obj) {
        }

        public final long b(XmlPullParser xmlPullParser, String str) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Long.parseLong(attributeValue);
                } catch (NumberFormatException e2) {
                    throw new ParserException(e2);
                }
            } else {
                throw new MissingFieldException(str);
            }
        }

        public void b(XmlPullParser xmlPullParser) {
        }

        public boolean b(String str) {
            return false;
        }

        public final String c(XmlPullParser xmlPullParser, String str) throws MissingFieldException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new MissingFieldException(str);
        }

        public abstract void c(XmlPullParser xmlPullParser) throws ParserException;

        public void d(XmlPullParser xmlPullParser) {
        }

        public final a a(a aVar, String str, String str2) {
            if ("QualityLevel".equals(str)) {
                return new c(aVar, str2);
            }
            if ("Protection".equals(str)) {
                return new b(aVar, str2);
            }
            if ("StreamIndex".equals(str)) {
                return new e(aVar, str2);
            }
            return null;
        }

        public final void a(String str, Object obj) {
            this.f2529d.add(Pair.create(str, obj));
        }

        public final Object a(String str) {
            for (int i2 = 0; i2 < this.f2529d.size(); i2++) {
                Pair<String, Object> pair = this.f2529d.get(i2);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            a aVar = this.f2528c;
            if (aVar == null) {
                return null;
            }
            return aVar.a(str);
        }

        public final int a(XmlPullParser xmlPullParser, String str, int i2) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return i2;
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e2) {
                throw new ParserException(e2);
            }
        }

        public final int a(XmlPullParser xmlPullParser, String str) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Integer.parseInt(attributeValue);
                } catch (NumberFormatException e2) {
                    throw new ParserException(e2);
                }
            } else {
                throw new MissingFieldException(str);
            }
        }

        public final long a(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return j;
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e2) {
                throw new ParserException(e2);
            }
        }

        public final boolean a(XmlPullParser xmlPullParser, String str, boolean z) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z;
        }
    }

    /* loaded from: classes.dex */
    public static class c extends a {

        /* renamed from: e  reason: collision with root package name */
        public Format f2533e;

        public c(a aVar, String str) {
            super(aVar, str, "QualityLevel");
        }

        public static String d(String str) {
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

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.a
        public Object a() {
            return this.f2533e;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.a
        public void c(XmlPullParser xmlPullParser) throws ParserException {
            int intValue = ((Integer) a("Type")).intValue();
            String attributeValue = xmlPullParser.getAttributeValue(null, "Index");
            String str = (String) a("Name");
            int a2 = a(xmlPullParser, "Bitrate");
            String d2 = d(c(xmlPullParser, "FourCC"));
            if (intValue == 2) {
                this.f2533e = Format.a(attributeValue, str, "video/mp4", d2, (String) null, a2, a(xmlPullParser, "MaxWidth"), a(xmlPullParser, "MaxHeight"), -1.0f, c(xmlPullParser.getAttributeValue(null, "CodecPrivateData")), 0);
            } else if (intValue == 1) {
                if (d2 == null) {
                    d2 = "audio/mp4a-latm";
                }
                int a3 = a(xmlPullParser, "Channels");
                int a4 = a(xmlPullParser, "SamplingRate");
                List<byte[]> c2 = c(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                if (c2.isEmpty() && "audio/mp4a-latm".equals(d2)) {
                    c2 = Collections.singletonList(h.a(a4, a3));
                }
                this.f2533e = Format.a(attributeValue, str, "audio/mp4", d2, (String) null, a2, a3, a4, c2, 0, (String) a("Language"));
            } else if (intValue == 3) {
                this.f2533e = Format.b(attributeValue, str, "application/mp4", d2, null, a2, 0, (String) a("Language"));
            } else {
                this.f2533e = Format.a(attributeValue, str, "application/mp4", d2, (String) null, a2, 0, (String) null);
            }
        }

        public static List<byte[]> c(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] a2 = i0.a(str);
                byte[][] b2 = h.b(a2);
                if (b2 == null) {
                    arrayList.add(a2);
                } else {
                    Collections.addAll(arrayList, b2);
                }
            }
            return arrayList;
        }
    }
}
