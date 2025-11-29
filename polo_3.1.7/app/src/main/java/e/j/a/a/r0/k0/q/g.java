package e.j.a.a.r0.k0.q;

import android.net.Uri;
import android.support.annotation.Nullable;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.shuyu.gsyvideoplayer.utils.NetInfoModule;
import e.j.a.a.d;
import e.j.a.a.m0.v.j;
import e.j.a.a.r0.k0.q.e;
import e.j.a.a.v0.x;
import e.j.a.a.w0.i0;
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
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: HlsPlaylistParser.java */
/* loaded from: classes.dex */
public final class g implements x.a<f> {

    /* renamed from: b  reason: collision with root package name */
    public final d f10242b;

    /* renamed from: c  reason: collision with root package name */
    public static final Pattern f10235c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: d  reason: collision with root package name */
    public static final Pattern f10236d = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: e  reason: collision with root package name */
    public static final Pattern f10237e = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: f  reason: collision with root package name */
    public static final Pattern f10238f = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: g  reason: collision with root package name */
    public static final Pattern f10239g = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: h  reason: collision with root package name */
    public static final Pattern f10240h = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: i  reason: collision with root package name */
    public static final Pattern f10241i = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern j = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern k = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern l = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern m = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern n = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern o = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern p = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern q = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern r = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern s = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    public static final Pattern t = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
    public static final Pattern u = Pattern.compile("URI=\"(.+?)\"");
    public static final Pattern v = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern w = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern x = Pattern.compile("LANGUAGE=\"(.+?)\"");
    public static final Pattern y = Pattern.compile("NAME=\"(.+?)\"");
    public static final Pattern z = Pattern.compile("GROUP-ID=\"(.+?)\"");
    public static final Pattern A = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern B = a("AUTOSELECT");
    public static final Pattern C = a("DEFAULT");
    public static final Pattern D = a("FORCED");
    public static final Pattern E = Pattern.compile("VALUE=\"(.+?)\"");
    public static final Pattern F = Pattern.compile("IMPORT=\"(.+?)\"");
    public static final Pattern G = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* compiled from: HlsPlaylistParser.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final BufferedReader f10243a;

        /* renamed from: b  reason: collision with root package name */
        public final Queue<String> f10244b;

        /* renamed from: c  reason: collision with root package name */
        public String f10245c;

        public a(Queue<String> queue, BufferedReader bufferedReader) {
            this.f10244b = queue;
            this.f10243a = bufferedReader;
        }

        public boolean a() throws IOException {
            if (this.f10245c != null) {
                return true;
            }
            if (!this.f10244b.isEmpty()) {
                this.f10245c = this.f10244b.poll();
                return true;
            }
            do {
                String readLine = this.f10243a.readLine();
                this.f10245c = readLine;
                if (readLine == null) {
                    return false;
                }
                this.f10245c = this.f10245c.trim();
            } while (this.f10245c.isEmpty());
            return true;
        }

        public String b() throws IOException {
            if (!a()) {
                return null;
            }
            String str = this.f10245c;
            this.f10245c = null;
            return str;
        }
    }

    public g() {
        this(d.j);
    }

    public static int b(String str) {
        int i2 = a(str, C, false) ? 1 : 0;
        if (a(str, D, false)) {
            i2 |= 2;
        }
        return a(str, B, false) ? i2 | 4 : i2;
    }

    public static long c(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(b(str, pattern, Collections.emptyMap()));
    }

    public g(d dVar) {
        this.f10242b = dVar;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.j.a.a.v0.x.a
    public f a(Uri uri, InputStream inputStream) throws IOException {
        String trim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (a(bufferedReader)) {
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
                                return a(new a(arrayDeque, bufferedReader), uri.toString());
                            }
                        }
                    } else {
                        i0.a((Closeable) bufferedReader);
                        throw new ParserException("Failed to parse the playlist, could not identify any tags.");
                    }
                }
                arrayDeque.add(trim);
                return a(this.f10242b, new a(arrayDeque, bufferedReader), uri.toString());
            }
            throw new UnrecognizedInputFormatException("Input does not start with the #EXTM3U header.", uri);
        } finally {
            i0.a((Closeable) bufferedReader);
        }
    }

    public static int b(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(b(str, pattern, Collections.emptyMap()));
    }

    public static String b(String str, Pattern pattern, Map<String, String> map) throws ParserException {
        String a2 = a(str, pattern, map);
        if (a2 != null) {
            return a2;
        }
        throw new ParserException("Couldn't match " + pattern.pattern() + " in " + str);
    }

    public static String b(String str, Map<String, String> map) {
        Matcher matcher = G.matcher(str);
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

    public static boolean a(BufferedReader bufferedReader) throws IOException {
        int read = bufferedReader.read();
        if (read == 239) {
            if (!(bufferedReader.read() == 187 && bufferedReader.read() == 191)) {
                return false;
            }
            read = bufferedReader.read();
        }
        int a2 = a(bufferedReader, true, read);
        for (int i2 = 0; i2 < 7; i2++) {
            if (a2 != "#EXTM3U".charAt(i2)) {
                return false;
            }
            a2 = bufferedReader.read();
        }
        return i0.g(a(bufferedReader, false, a2));
    }

    public static int a(BufferedReader bufferedReader, boolean z2, int i2) throws IOException {
        while (i2 != -1 && Character.isWhitespace(i2) && (z2 || !i0.g(i2))) {
            i2 = bufferedReader.read();
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0203  */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static e.j.a.a.r0.k0.q.d a(e.j.a.a.r0.k0.q.g.a r32, java.lang.String r33) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 606
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.r0.k0.q.g.a(e.j.a.a.r0.k0.q.g$a, java.lang.String):e.j.a.a.r0.k0.q.d");
    }

    public static e a(d dVar, a aVar, String str) throws IOException {
        DrmInitData.SchemeData schemeData;
        String str2;
        DrmInitData drmInitData;
        d dVar2 = dVar;
        boolean z2 = dVar2.f10234c;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TreeMap treeMap = new TreeMap();
        long j2 = -9223372036854775807L;
        int i2 = 0;
        int i3 = 1;
        boolean z3 = z2;
        long j3 = -9223372036854775807L;
        String str3 = "";
        boolean z4 = false;
        int i4 = 0;
        String str4 = null;
        long j4 = 0;
        int i5 = 0;
        long j5 = 0;
        int i6 = 1;
        boolean z5 = false;
        DrmInitData drmInitData2 = null;
        long j6 = 0;
        long j7 = 0;
        DrmInitData drmInitData3 = null;
        boolean z6 = false;
        long j8 = -1;
        int i7 = 0;
        long j9 = 0;
        String str5 = null;
        String str6 = null;
        e.a aVar2 = null;
        long j10 = 0;
        while (aVar.a()) {
            String b2 = aVar.b();
            if (b2.startsWith("#EXT")) {
                arrayList2.add(b2);
            }
            if (b2.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String b3 = b(b2, k, hashMap);
                if ("VOD".equals(b3)) {
                    i4 = 1;
                } else if ("EVENT".equals(b3)) {
                    i4 = 2;
                }
            } else if (b2.startsWith("#EXT-X-START")) {
                j2 = (long) (a(b2, o) * 1000000.0d);
            } else if (b2.startsWith("#EXT-X-MAP")) {
                String b4 = b(b2, u, hashMap);
                String a2 = a(b2, q, hashMap);
                if (a2 != null) {
                    String[] split = a2.split("@");
                    j8 = Long.parseLong(split[i2]);
                    if (split.length > i3) {
                        j6 = Long.parseLong(split[i3]);
                    }
                }
                aVar2 = new e.a(b4, j6, j8);
                j6 = 0;
                j8 = -1;
            } else if (b2.startsWith("#EXT-X-TARGETDURATION")) {
                j3 = 1000000 * b(b2, f10241i);
            } else if (b2.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                j7 = c(b2, l);
                j5 = j7;
            } else if (b2.startsWith("#EXT-X-VERSION")) {
                i6 = b(b2, j);
            } else {
                if (b2.startsWith("#EXT-X-DEFINE")) {
                    String a3 = a(b2, F, hashMap);
                    if (a3 != null) {
                        String str7 = dVar2.f10215i.get(a3);
                        if (str7 != null) {
                            hashMap.put(a3, str7);
                        }
                    } else {
                        hashMap.put(b(b2, y, hashMap), b(b2, E, hashMap));
                    }
                } else if (b2.startsWith("#EXTINF")) {
                    j10 = (long) (a(b2, m) * 1000000.0d);
                    str3 = a(b2, n, "", hashMap);
                } else if (b2.startsWith("#EXT-X-KEY")) {
                    String b5 = b(b2, r, hashMap);
                    String a4 = a(b2, s, "identity", hashMap);
                    if (NetInfoModule.CONNECTION_TYPE_NONE.equals(b5)) {
                        treeMap.clear();
                        drmInitData3 = null;
                        str5 = null;
                        str6 = null;
                    } else {
                        String a5 = a(b2, v, hashMap);
                        if (!"identity".equals(a4)) {
                            if (str4 == null) {
                                str4 = ("SAMPLE-AES-CENC".equals(b5) || "SAMPLE-AES-CTR".equals(b5)) ? "cenc" : "cbcs";
                            }
                            if ("com.microsoft.playready".equals(a4)) {
                                schemeData = a(b2, hashMap);
                            } else {
                                schemeData = a(b2, a4, hashMap);
                            }
                            if (schemeData != null) {
                                treeMap.put(a4, schemeData);
                                str6 = a5;
                                drmInitData3 = null;
                                str5 = null;
                            }
                        } else if ("AES-128".equals(b5)) {
                            str5 = b(b2, u, hashMap);
                            str6 = a5;
                        }
                        str6 = a5;
                        str5 = null;
                    }
                } else if (b2.startsWith("#EXT-X-BYTERANGE")) {
                    String[] split2 = b(b2, p, hashMap).split("@");
                    j8 = Long.parseLong(split2[i2]);
                    if (split2.length > i3) {
                        j6 = Long.parseLong(split2[i3]);
                    }
                } else if (b2.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                    i5 = Integer.parseInt(b2.substring(b2.indexOf(58) + i3));
                    z4 = true;
                } else if (b2.equals("#EXT-X-DISCONTINUITY")) {
                    i7++;
                } else if (b2.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                    if (j4 == 0) {
                        j4 = d.a(i0.g(b2.substring(b2.indexOf(58) + i3))) - j9;
                    }
                } else if (b2.equals("#EXT-X-GAP")) {
                    z6 = true;
                } else if (b2.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    z3 = true;
                } else if (b2.equals("#EXT-X-ENDLIST")) {
                    z5 = true;
                } else if (!b2.startsWith("#")) {
                    if (str5 == null) {
                        str2 = null;
                    } else {
                        str2 = str6 != null ? str6 : Long.toHexString(j7);
                    }
                    j7++;
                    if (j8 == -1) {
                        j6 = 0;
                    }
                    if (drmInitData3 != null || treeMap.isEmpty()) {
                        treeMap = treeMap;
                        drmInitData = drmInitData3;
                    } else {
                        DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[i2]);
                        drmInitData = new DrmInitData(str4, schemeDataArr);
                        if (drmInitData2 == null) {
                            DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
                            int i8 = 0;
                            while (i8 < schemeDataArr.length) {
                                schemeDataArr2[i8] = schemeDataArr[i8].a((byte[]) null);
                                i8++;
                                treeMap = treeMap;
                            }
                            treeMap = treeMap;
                            drmInitData2 = new DrmInitData(str4, schemeDataArr2);
                        } else {
                            treeMap = treeMap;
                        }
                    }
                    arrayList.add(new e.a(b(b2, hashMap), aVar2, str3, j10, i7, j9, drmInitData, str5, str2, j6, j8, z6));
                    j9 += j10;
                    if (j8 != -1) {
                        j6 += j8;
                    }
                    i3 = 1;
                    z6 = false;
                    j10 = 0;
                    dVar2 = dVar;
                    str3 = "";
                    drmInitData3 = drmInitData;
                    j8 = -1;
                    i2 = 0;
                }
                i2 = 0;
                i3 = 1;
                dVar2 = dVar;
                treeMap = treeMap;
            }
        }
        return new e(i4, str, arrayList2, j2, j4, z4, i5, j5, i6, j3, z3, z5, j4 != 0, drmInitData2, arrayList);
    }

    @Nullable
    public static DrmInitData.SchemeData a(String str, Map<String, String> map) throws ParserException {
        if (!"1".equals(a(str, t, "1", map))) {
            return null;
        }
        String b2 = b(str, u, map);
        return new DrmInitData.SchemeData(d.f8882e, "video/mp4", j.a(d.f8882e, Base64.decode(b2.substring(b2.indexOf(44)), 0)));
    }

    @Nullable
    public static DrmInitData.SchemeData a(String str, String str2, Map<String, String> map) throws ParserException {
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String b2 = b(str, u, map);
            return new DrmInitData.SchemeData(d.f8881d, "video/mp4", Base64.decode(b2.substring(b2.indexOf(44)), 0));
        } else if (!"com.widevine".equals(str2)) {
            return null;
        } else {
            try {
                return new DrmInitData.SchemeData(d.f8881d, "hls", str.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e2) {
                throw new ParserException(e2);
            }
        }
    }

    public static double a(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(b(str, pattern, Collections.emptyMap()));
    }

    @Nullable
    public static String a(String str, Pattern pattern, Map<String, String> map) {
        return a(str, pattern, null, map);
    }

    public static String a(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
        }
        return (map.isEmpty() || str2 == null) ? str2 : b(str2, map);
    }

    public static boolean a(String str, Pattern pattern, boolean z2) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? matcher.group(1).equals("YES") : z2;
    }

    public static Pattern a(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }
}
