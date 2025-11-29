package p067e.p170j.p171a.p172a.p196r0.p201k0.p202q;

import android.net.Uri;
import android.support.annotation.Nullable;
import android.util.Base64;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.shuyu.gsyvideoplayer.utils.NetInfoModule;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.p179m0.p184v.PsshAtomUtil;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsMasterPlaylist;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsMediaPlaylist;
import p067e.p170j.p171a.p172a.p217v0.ParsingLoadable;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;

/* renamed from: e.j.a.a.r0.k0.q.g */
/* loaded from: classes.dex */
public final class HlsPlaylistParser implements ParsingLoadable.AbstractC4630a<HlsPlaylist> {

    /* renamed from: b */
    public final HlsMasterPlaylist f15518b;

    /* renamed from: c */
    public static final Pattern f15494c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: d */
    public static final Pattern f15495d = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: e */
    public static final Pattern f15496e = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: f */
    public static final Pattern f15497f = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: g */
    public static final Pattern f15498g = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: h */
    public static final Pattern f15499h = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: i */
    public static final Pattern f15500i = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: j */
    public static final Pattern f15501j = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: k */
    public static final Pattern f15502k = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: l */
    public static final Pattern f15503l = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: m */
    public static final Pattern f15504m = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: n */
    public static final Pattern f15505n = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: o */
    public static final Pattern f15506o = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: p */
    public static final Pattern f15507p = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: q */
    public static final Pattern f15508q = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: r */
    public static final Pattern f15509r = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: s */
    public static final Pattern f15510s = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: t */
    public static final Pattern f15511t = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* renamed from: u */
    public static final Pattern f15512u = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: v */
    public static final Pattern f15513v = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: w */
    public static final Pattern f15514w = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: x */
    public static final Pattern f15515x = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: y */
    public static final Pattern f15516y = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: z */
    public static final Pattern f15517z = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: A */
    public static final Pattern f15487A = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: B */
    public static final Pattern f15488B = m7171a("AUTOSELECT");

    /* renamed from: C */
    public static final Pattern f15489C = m7171a("DEFAULT");

    /* renamed from: D */
    public static final Pattern f15490D = m7171a("FORCED");

    /* renamed from: E */
    public static final Pattern f15491E = Pattern.compile("VALUE=\"(.+?)\"");

    /* renamed from: F */
    public static final Pattern f15492F = Pattern.compile("IMPORT=\"(.+?)\"");

    /* renamed from: G */
    public static final Pattern f15493G = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* compiled from: HlsPlaylistParser.java */
    /* renamed from: e.j.a.a.r0.k0.q.g$a */
    /* loaded from: classes.dex */
    public static class C4551a {

        /* renamed from: a */
        public final BufferedReader f15519a;

        /* renamed from: b */
        public final Queue<String> f15520b;

        /* renamed from: c */
        public String f15521c;

        public C4551a(Queue<String> queue, BufferedReader bufferedReader) {
            this.f15520b = queue;
            this.f15519a = bufferedReader;
        }

        /* renamed from: a */
        public boolean m7159a() throws IOException {
            if (this.f15521c != null) {
                return true;
            }
            if (!this.f15520b.isEmpty()) {
                this.f15521c = this.f15520b.poll();
                return true;
            }
            do {
                String readLine = this.f15519a.readLine();
                this.f15521c = readLine;
                if (readLine == null) {
                    return false;
                }
                this.f15521c = this.f15521c.trim();
            } while (this.f15521c.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String m7158b() throws IOException {
            if (!m7159a()) {
                return null;
            }
            String str = this.f15521c;
            this.f15521c = null;
            return str;
        }
    }

    public HlsPlaylistParser() {
        this(HlsMasterPlaylist.f15451j);
    }

    /* renamed from: b */
    public static int m7164b(String str) {
        int i = m7165a(str, f15489C, false) ? 1 : 0;
        if (m7165a(str, f15490D, false)) {
            i |= 2;
        }
        return m7165a(str, f15488B, false) ? i | 4 : i;
    }

    /* renamed from: c */
    public static long m7160c(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(m7161b(str, pattern, Collections.emptyMap()));
    }

    public HlsPlaylistParser(HlsMasterPlaylist dVar) {
        this.f15518b = dVar;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p067e.p170j.p171a.p172a.p217v0.ParsingLoadable.AbstractC4630a
    /* renamed from: a */
    public HlsPlaylist mo6405a(Uri uri, InputStream inputStream) throws IOException {
        String trim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (m7173a(bufferedReader)) {
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        trim = readLine.trim();
                        if (!trim.isEmpty()) {
                            if (!trim.startsWith("#EXT-X-STREAM-INF")) {
                                if (trim.startsWith("#EXT-X-TARGETDURATION") || trim.startsWith("#EXT-X-MEDIA-SEQUENCE") || trim.startsWith("#EXTINF") || trim.startsWith("#EXT-X-KEY") || trim.startsWith("#EXT-X-BYTERANGE") || trim.equals("#EXT-X-DISCONTINUITY") || trim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || trim.equals("#EXT-X-ENDLIST")) {
                                    break;
                                }
                                arrayDeque.add(trim);
                            } else {
                                arrayDeque.add(trim);
                                return m7174a(new C4551a(arrayDeque, bufferedReader), uri.toString());
                            }
                        }
                    } else {
                        C4643i0.m6266a((Closeable) bufferedReader);
                        throw new ParserException("Failed to parse the playlist, could not identify any tags.");
                    }
                }
                arrayDeque.add(trim);
                return m7175a(this.f15518b, new C4551a(arrayDeque, bufferedReader), uri.toString());
            }
            throw new UnrecognizedInputFormatException("Input does not start with the #EXTM3U header.", uri);
        } finally {
            C4643i0.m6266a((Closeable) bufferedReader);
        }
    }

    /* renamed from: b */
    public static int m7162b(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(m7161b(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: b */
    public static String m7161b(String str, Pattern pattern, Map<String, String> map) throws ParserException {
        String a = m7166a(str, pattern, map);
        if (a != null) {
            return a;
        }
        throw new ParserException("Couldn't match " + pattern.pattern() + " in " + str);
    }

    /* renamed from: b */
    public static String m7163b(String str, Map<String, String> map) {
        Matcher matcher = f15493G.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String group = matcher.group(1);
            if (map.containsKey(group)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(map.get(group)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static boolean m7173a(BufferedReader bufferedReader) throws IOException {
        int read = bufferedReader.read();
        if (read == 239) {
            if (!(bufferedReader.read() == 187 && bufferedReader.read() == 191)) {
                return false;
            }
            read = bufferedReader.read();
        }
        int a = m7172a(bufferedReader, true, read);
        for (int i = 0; i < 7; i++) {
            if (a != "#EXTM3U".charAt(i)) {
                return false;
            }
            a = bufferedReader.read();
        }
        return C4643i0.m6223g(m7172a(bufferedReader, false, a));
    }

    /* renamed from: a */
    public static int m7172a(BufferedReader bufferedReader, boolean z, int i) throws IOException {
        while (i != -1 && Character.isWhitespace(i) && (z || !C4643i0.m6223g(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0203  */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HlsMasterPlaylist m7174a(C4551a aVar, String str) throws IOException {
        char c;
        String str2;
        int i;
        int i2;
        int i3;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        boolean z = false;
        boolean z2 = false;
        while (aVar.m7159a()) {
            String b = aVar.m7158b();
            if (b.startsWith("#EXT")) {
                arrayList5.add(b);
            }
            if (b.startsWith("#EXT-X-DEFINE")) {
                hashMap2.put(m7161b(b, f15516y, hashMap2), m7161b(b, f15491E, hashMap2));
            } else if (b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                z2 = true;
            } else if (b.startsWith("#EXT-X-MEDIA")) {
                arrayList4.add(b);
            } else if (b.startsWith("#EXT-X-STREAM-INF")) {
                z |= b.contains("CLOSED-CAPTIONS=NONE");
                int b2 = m7162b(b, f15496e);
                String a = m7166a(b, f15494c, hashMap2);
                if (a != null) {
                    b2 = Integer.parseInt(a);
                }
                String a2 = m7166a(b, f15497f, hashMap2);
                String a3 = m7166a(b, f15498g, hashMap2);
                if (a3 != null) {
                    String[] split = a3.split("x");
                    int parseInt = Integer.parseInt(split[0]);
                    int parseInt2 = Integer.parseInt(split[1]);
                    if (parseInt <= 0 || parseInt2 <= 0) {
                        i3 = -1;
                        i2 = -1;
                    } else {
                        i2 = parseInt2;
                        i3 = parseInt;
                    }
                } else {
                    i3 = -1;
                    i2 = -1;
                }
                String a4 = m7166a(b, f15499h, hashMap2);
                float parseFloat = a4 != null ? Float.parseFloat(a4) : -1.0f;
                String a5 = m7166a(b, f15495d, hashMap2);
                if (!(a5 == null || a2 == null)) {
                    hashMap.put(a5, C4643i0.m6262a(a2, 1));
                }
                String b3 = m7163b(aVar.m7158b(), hashMap2);
                if (hashSet.add(b3)) {
                    arrayList.add(new HlsMasterPlaylist.C4549a(b3, Format.m19255a(Integer.toString(arrayList.size()), (String) null, "application/x-mpegURL", (String) null, a2, b2, i3, i2, parseFloat, (List<byte[]>) null, 0)));
                }
            }
        }
        int i4 = 0;
        Format format = null;
        ArrayList arrayList6 = null;
        while (i4 < arrayList4.size()) {
            String str3 = (String) arrayList4.get(i4);
            int b4 = m7164b(str3);
            String a6 = m7166a(str3, f15512u, hashMap2);
            String b5 = m7161b(str3, f15516y, hashMap2);
            String a7 = m7166a(str3, f15515x, hashMap2);
            String a8 = m7166a(str3, f15517z, hashMap2);
            String str4 = a8 + ":" + b5;
            String b6 = m7161b(str3, f15514w, hashMap2);
            int hashCode = b6.hashCode();
            if (hashCode == -959297733) {
                if (b6.equals("SUBTITLES")) {
                    c = 1;
                    if (c != 0) {
                    }
                    format = format;
                    i4++;
                    arrayList4 = arrayList4;
                    z2 = z2;
                    arrayList = arrayList;
                }
                c = 65535;
                if (c != 0) {
                }
                format = format;
                i4++;
                arrayList4 = arrayList4;
                z2 = z2;
                arrayList = arrayList;
            } else if (hashCode != -333210994) {
                if (hashCode == 62628790 && b6.equals("AUDIO")) {
                    c = 0;
                    if (c != 0) {
                        String str5 = (String) hashMap.get(a8);
                        format = Format.m19254a(str4, b5, "application/x-mpegURL", str5 != null ? MimeTypes.m6170d(str5) : null, str5, -1, -1, -1, (List<byte[]>) null, b4, a7);
                        if (a6 == null) {
                            i4++;
                            arrayList4 = arrayList4;
                            z2 = z2;
                            arrayList = arrayList;
                        } else {
                            arrayList2.add(new HlsMasterPlaylist.C4549a(a6, format));
                        }
                    } else if (c == 1) {
                        arrayList3.add(new HlsMasterPlaylist.C4549a(a6, Format.m19250b(str4, b5, "application/x-mpegURL", "text/vtt", null, -1, b4, a7)));
                    } else if (c == 2) {
                        String b7 = m7161b(str3, f15487A, hashMap2);
                        if (b7.startsWith("CC")) {
                            i = Integer.parseInt(b7.substring(2));
                            str2 = "application/cea-608";
                        } else {
                            i = Integer.parseInt(b7.substring(7));
                            str2 = "application/cea-708";
                        }
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                        }
                        arrayList6.add(Format.m19252a(str4, b5, (String) null, str2, (String) null, -1, b4, a7, i));
                    }
                    format = format;
                    i4++;
                    arrayList4 = arrayList4;
                    z2 = z2;
                    arrayList = arrayList;
                }
                c = 65535;
                if (c != 0) {
                }
                format = format;
                i4++;
                arrayList4 = arrayList4;
                z2 = z2;
                arrayList = arrayList;
            } else {
                if (b6.equals("CLOSED-CAPTIONS")) {
                    c = 2;
                    if (c != 0) {
                    }
                    format = format;
                    i4++;
                    arrayList4 = arrayList4;
                    z2 = z2;
                    arrayList = arrayList;
                }
                c = 65535;
                if (c != 0) {
                }
                format = format;
                i4++;
                arrayList4 = arrayList4;
                z2 = z2;
                arrayList = arrayList;
            }
        }
        return new HlsMasterPlaylist(str, arrayList5, arrayList, arrayList2, arrayList3, format, z ? Collections.emptyList() : arrayList6, z2, hashMap2);
    }

    /* renamed from: a */
    public static HlsMediaPlaylist m7175a(HlsMasterPlaylist dVar, C4551a aVar, String str) throws IOException {
        DrmInitData.SchemeData schemeData;
        String str2;
        DrmInitData drmInitData;
        HlsMasterPlaylist dVar2 = dVar;
        boolean z = dVar2.f15486c;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TreeMap treeMap = new TreeMap();
        long j = -9223372036854775807L;
        int i = 0;
        int i2 = 1;
        boolean z2 = z;
        long j2 = -9223372036854775807L;
        String str3 = "";
        boolean z3 = false;
        int i3 = 0;
        String str4 = null;
        long j3 = 0;
        int i4 = 0;
        long j4 = 0;
        int i5 = 1;
        boolean z4 = false;
        DrmInitData drmInitData2 = null;
        long j5 = 0;
        long j6 = 0;
        DrmInitData drmInitData3 = null;
        boolean z5 = false;
        long j7 = -1;
        int i6 = 0;
        long j8 = 0;
        String str5 = null;
        String str6 = null;
        HlsMediaPlaylist.C4550a aVar2 = null;
        long j9 = 0;
        while (aVar.m7159a()) {
            String b = aVar.m7158b();
            if (b.startsWith("#EXT")) {
                arrayList2.add(b);
            }
            if (b.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String b2 = m7161b(b, f15502k, hashMap);
                if ("VOD".equals(b2)) {
                    i3 = 1;
                } else if ("EVENT".equals(b2)) {
                    i3 = 2;
                }
            } else if (b.startsWith("#EXT-X-START")) {
                j = (long) (m7168a(b, f15506o) * 1000000.0d);
            } else if (b.startsWith("#EXT-X-MAP")) {
                String b3 = m7161b(b, f15512u, hashMap);
                String a = m7166a(b, f15508q, hashMap);
                if (a != null) {
                    String[] split = a.split("@");
                    j7 = Long.parseLong(split[i]);
                    if (split.length > i2) {
                        j5 = Long.parseLong(split[i2]);
                    }
                }
                aVar2 = new HlsMediaPlaylist.C4550a(b3, j5, j7);
                j5 = 0;
                j7 = -1;
            } else if (b.startsWith("#EXT-X-TARGETDURATION")) {
                j2 = 1000000 * m7162b(b, f15500i);
            } else if (b.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                j6 = m7160c(b, f15503l);
                j4 = j6;
            } else if (b.startsWith("#EXT-X-VERSION")) {
                i5 = m7162b(b, f15501j);
            } else {
                if (b.startsWith("#EXT-X-DEFINE")) {
                    String a2 = m7166a(b, f15492F, hashMap);
                    if (a2 != null) {
                        String str7 = dVar2.f15457i.get(a2);
                        if (str7 != null) {
                            hashMap.put(a2, str7);
                        }
                    } else {
                        hashMap.put(m7161b(b, f15516y, hashMap), m7161b(b, f15491E, hashMap));
                    }
                } else if (b.startsWith("#EXTINF")) {
                    j9 = (long) (m7168a(b, f15504m) * 1000000.0d);
                    str3 = m7167a(b, f15505n, "", hashMap);
                } else if (b.startsWith("#EXT-X-KEY")) {
                    String b4 = m7161b(b, f15509r, hashMap);
                    String a3 = m7167a(b, f15510s, "identity", hashMap);
                    if (NetInfoModule.CONNECTION_TYPE_NONE.equals(b4)) {
                        treeMap.clear();
                        drmInitData3 = null;
                        str5 = null;
                        str6 = null;
                    } else {
                        String a4 = m7166a(b, f15513v, hashMap);
                        if (!"identity".equals(a3)) {
                            if (str4 == null) {
                                str4 = ("SAMPLE-AES-CENC".equals(b4) || "SAMPLE-AES-CTR".equals(b4)) ? "cenc" : "cbcs";
                            }
                            if ("com.microsoft.playready".equals(a3)) {
                                schemeData = m7169a(b, hashMap);
                            } else {
                                schemeData = m7170a(b, a3, hashMap);
                            }
                            if (schemeData != null) {
                                treeMap.put(a3, schemeData);
                                str6 = a4;
                                drmInitData3 = null;
                                str5 = null;
                            }
                        } else if ("AES-128".equals(b4)) {
                            str5 = m7161b(b, f15512u, hashMap);
                            str6 = a4;
                        }
                        str6 = a4;
                        str5 = null;
                    }
                } else if (b.startsWith("#EXT-X-BYTERANGE")) {
                    String[] split2 = m7161b(b, f15507p, hashMap).split("@");
                    j7 = Long.parseLong(split2[i]);
                    if (split2.length > i2) {
                        j5 = Long.parseLong(split2[i2]);
                    }
                } else if (b.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                    i4 = Integer.parseInt(b.substring(b.indexOf(58) + i2));
                    z3 = true;
                } else if (b.equals("#EXT-X-DISCONTINUITY")) {
                    i6++;
                } else if (b.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                    if (j3 == 0) {
                        j3 = C.m8807a(C4643i0.m6222g(b.substring(b.indexOf(58) + i2))) - j8;
                    }
                } else if (b.equals("#EXT-X-GAP")) {
                    z5 = true;
                } else if (b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    z2 = true;
                } else if (b.equals("#EXT-X-ENDLIST")) {
                    z4 = true;
                } else if (!b.startsWith("#")) {
                    if (str5 == null) {
                        str2 = null;
                    } else {
                        str2 = str6 != null ? str6 : Long.toHexString(j6);
                    }
                    j6++;
                    if (j7 == -1) {
                        j5 = 0;
                    }
                    if (drmInitData3 != null || treeMap.isEmpty()) {
                        treeMap = treeMap;
                        drmInitData = drmInitData3;
                    } else {
                        DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[i]);
                        drmInitData = new DrmInitData(str4, schemeDataArr);
                        if (drmInitData2 == null) {
                            DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
                            int i7 = 0;
                            while (i7 < schemeDataArr.length) {
                                schemeDataArr2[i7] = schemeDataArr[i7].m19180a((byte[]) null);
                                i7++;
                                treeMap = treeMap;
                            }
                            treeMap = treeMap;
                            drmInitData2 = new DrmInitData(str4, schemeDataArr2);
                        } else {
                            treeMap = treeMap;
                        }
                    }
                    arrayList.add(new HlsMediaPlaylist.C4550a(m7163b(b, hashMap), aVar2, str3, j9, i6, j8, drmInitData, str5, str2, j5, j7, z5));
                    j8 += j9;
                    if (j7 != -1) {
                        j5 += j7;
                    }
                    i2 = 1;
                    z5 = false;
                    j9 = 0;
                    dVar2 = dVar;
                    str3 = "";
                    drmInitData3 = drmInitData;
                    j7 = -1;
                    i = 0;
                }
                i = 0;
                i2 = 1;
                dVar2 = dVar;
                treeMap = treeMap;
            }
        }
        return new HlsMediaPlaylist(i3, str, arrayList2, j, j3, z3, i4, j4, i5, j2, z2, z4, j3 != 0, drmInitData2, arrayList);
    }

    @Nullable
    /* renamed from: a */
    public static DrmInitData.SchemeData m7169a(String str, Map<String, String> map) throws ParserException {
        if (!"1".equals(m7167a(str, f15511t, "1", map))) {
            return null;
        }
        String b = m7161b(str, f15512u, map);
        return new DrmInitData.SchemeData(C.f13364e, "video/mp4", PsshAtomUtil.m8065a(C.f13364e, Base64.decode(b.substring(b.indexOf(44)), 0)));
    }

    @Nullable
    /* renamed from: a */
    public static DrmInitData.SchemeData m7170a(String str, String str2, Map<String, String> map) throws ParserException {
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String b = m7161b(str, f15512u, map);
            return new DrmInitData.SchemeData(C.f13363d, "video/mp4", Base64.decode(b.substring(b.indexOf(44)), 0));
        } else if (!"com.widevine".equals(str2)) {
            return null;
        } else {
            try {
                return new DrmInitData.SchemeData(C.f13363d, "hls", str.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e) {
                throw new ParserException(e);
            }
        }
    }

    /* renamed from: a */
    public static double m7168a(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(m7161b(str, pattern, Collections.emptyMap()));
    }

    @Nullable
    /* renamed from: a */
    public static String m7166a(String str, Pattern pattern, Map<String, String> map) {
        return m7167a(str, pattern, null, map);
    }

    /* renamed from: a */
    public static String m7167a(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
        }
        return (map.isEmpty() || str2 == null) ? str2 : m7163b(str2, map);
    }

    /* renamed from: a */
    public static boolean m7165a(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? matcher.group(1).equals("YES") : z;
    }

    /* renamed from: a */
    public static Pattern m7171a(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }
}
