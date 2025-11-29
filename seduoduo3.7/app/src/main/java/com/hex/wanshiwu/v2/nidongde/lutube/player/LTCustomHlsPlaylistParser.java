package com.hex.wanshiwu.v2.nidongde.lutube.player;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceInputStream;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.Iterables;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.Lutube;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHKeyUtil;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.shuyu.gsyvideoplayer.utils.NetInfoModule;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.player.LTCustomHlsPlaylistParser */
/* loaded from: classes2.dex */
public final class LTCustomHlsPlaylistParser implements ParsingLoadable.Parser<HlsPlaylist> {

    /* renamed from: Z */
    public final HlsMasterPlaylist f30752Z;
    @Nullable

    /* renamed from: aa */
    public final HlsMediaPlaylist f30753aa;

    /* renamed from: ba */
    public String f30754ba;

    /* renamed from: a */
    public static final Pattern f30726a = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: b */
    public static final Pattern f30727b = Pattern.compile("VIDEO=\"(.+?)\"");

    /* renamed from: c */
    public static final Pattern f30728c = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: d */
    public static final Pattern f30729d = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* renamed from: e */
    public static final Pattern f30730e = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* renamed from: f */
    public static final Pattern f30731f = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: g */
    public static final Pattern f30732g = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* renamed from: h */
    public static final Pattern f30733h = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: i */
    public static final Pattern f30734i = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: j */
    public static final Pattern f30735j = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: k */
    public static final Pattern f30736k = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: l */
    public static final Pattern f30737l = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: m */
    public static final Pattern f30738m = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: n */
    public static final Pattern f30739n = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: o */
    public static final Pattern f30740o = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: p */
    public static final Pattern f30741p = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: q */
    public static final Pattern f30742q = m12303a("CAN-SKIP-DATERANGES");

    /* renamed from: r */
    public static final Pattern f30743r = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: s */
    public static final Pattern f30744s = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: t */
    public static final Pattern f30745t = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: u */
    public static final Pattern f30746u = m12303a("CAN-BLOCK-RELOAD");

    /* renamed from: v */
    public static final Pattern f30747v = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: w */
    public static final Pattern f30748w = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: x */
    public static final Pattern f30749x = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: y */
    public static final Pattern f30750y = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: z */
    public static final Pattern f30751z = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: A */
    public static final Pattern f30701A = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: B */
    public static final Pattern f30702B = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: C */
    public static final Pattern f30703C = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: D */
    public static final Pattern f30704D = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: E */
    public static final Pattern f30705E = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: F */
    public static final Pattern f30706F = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: G */
    public static final Pattern f30707G = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: H */
    public static final Pattern f30708H = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* renamed from: I */
    public static final Pattern f30709I = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: J */
    public static final Pattern f30710J = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: K */
    public static final Pattern f30711K = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: L */
    public static final Pattern f30712L = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: M */
    public static final Pattern f30713M = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: N */
    public static final Pattern f30714N = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: O */
    public static final Pattern f30715O = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: P */
    public static final Pattern f30716P = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* renamed from: Q */
    public static final Pattern f30717Q = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: R */
    public static final Pattern f30718R = m12303a("AUTOSELECT");

    /* renamed from: S */
    public static final Pattern f30719S = m12303a("DEFAULT");

    /* renamed from: T */
    public static final Pattern f30720T = m12303a("FORCED");

    /* renamed from: U */
    public static final Pattern f30721U = m12303a("INDEPENDENT");

    /* renamed from: V */
    public static final Pattern f30722V = m12303a("GAP");

    /* renamed from: W */
    public static final Pattern f30723W = Pattern.compile("VALUE=\"(.+?)\"");

    /* renamed from: X */
    public static final Pattern f30724X = Pattern.compile("IMPORT=\"(.+?)\"");

    /* renamed from: Y */
    public static final Pattern f30725Y = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.player.LTCustomHlsPlaylistParser$DeltaUpdateException */
    /* loaded from: classes2.dex */
    public static final class DeltaUpdateException extends IOException {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.player.LTCustomHlsPlaylistParser$LineIterator */
    /* loaded from: classes2.dex */
    public static class LineIterator {

        /* renamed from: a */
        public final BufferedReader f30755a;

        /* renamed from: b */
        public final Queue<String> f30756b;
        @Nullable

        /* renamed from: c */
        public String f30757c;

        public LineIterator(Queue<String> queue, BufferedReader bufferedReader) {
            this.f30756b = queue;
            this.f30755a = bufferedReader;
        }

        /* renamed from: a */
        public boolean m12282a() throws IOException {
            if (this.f30757c != null) {
                return true;
            }
            if (!this.f30756b.isEmpty()) {
                String poll = this.f30756b.poll();
                Assertions.m25717a(poll);
                this.f30757c = poll;
                return true;
            }
            do {
                String readLine = this.f30755a.readLine();
                this.f30757c = readLine;
                if (readLine == null) {
                    return false;
                }
                this.f30757c = this.f30757c.trim();
            } while (this.f30757c.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String m12281b() throws IOException {
            if (m12282a()) {
                String str = this.f30757c;
                this.f30757c = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public LTCustomHlsPlaylistParser() {
        this(HlsMasterPlaylist.f17488d, null);
    }

    @Nullable
    /* renamed from: b */
    public static HlsMasterPlaylist.Variant m12287b(ArrayList<HlsMasterPlaylist.Variant> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            HlsMasterPlaylist.Variant variant = arrayList.get(i);
            if (str.equals(variant.f17507e)) {
                return variant;
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public static HlsMasterPlaylist.Variant m12284c(ArrayList<HlsMasterPlaylist.Variant> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            HlsMasterPlaylist.Variant variant = arrayList.get(i);
            if (str.equals(variant.f17505c)) {
                return variant;
            }
        }
        return null;
    }

    /* renamed from: d */
    public static HlsMediaPlaylist.ServerControl m12283d(String str) {
        double a = m12299a(str, f30741p, -9.223372036854776E18d);
        long j = -9223372036854775807L;
        long j2 = a == -9.223372036854776E18d ? -9223372036854775807L : (long) (a * 1000000.0d);
        boolean a2 = m12294a(str, f30742q, false);
        double a3 = m12299a(str, f30744s, -9.223372036854776E18d);
        long j3 = a3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (a3 * 1000000.0d);
        double a4 = m12299a(str, f30745t, -9.223372036854776E18d);
        if (a4 != -9.223372036854776E18d) {
            j = (long) (a4 * 1000000.0d);
        }
        return new HlsMediaPlaylist.ServerControl(j2, a2, j3, j, m12294a(str, f30746u, false));
    }

    public LTCustomHlsPlaylistParser(HlsMasterPlaylist hlsMasterPlaylist, @Nullable HlsMediaPlaylist hlsMediaPlaylist) {
        this.f30754ba = "";
        this.f30752Z = hlsMasterPlaylist;
        this.f30753aa = hlsMediaPlaylist;
        this.f30754ba = KHKeyUtil.f30147a.m13078c();
    }

    /* renamed from: a */
    public final BufferedReader m12304a(InputStream inputStream) {
        String str;
        DataSourceInputStream dataSourceInputStream = (DataSourceInputStream) inputStream;
        try {
            Field declaredField = dataSourceInputStream.getClass().getDeclaredField("dataSource");
            declaredField.setAccessible(true);
            DataSource dataSource = (DataSource) declaredField.get(dataSourceInputStream);
            dataSource.mo12515a();
            str = dataSource.mo12515a().get("X-VTag").get(0);
        } catch (Exception e) {
            e.printStackTrace();
            str = "";
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String str2 = null;
            try {
                str2 = bufferedReader.readLine();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            if (str2 == null) {
                return new BufferedReader(new InputStreamReader(new ByteArrayInputStream(Lutube.m13789a(str, sb.toString()).getBytes())));
            }
            sb.append(str2.trim());
        }
    }

    /* renamed from: b */
    public static String m12291b(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    /* renamed from: c */
    public static int m12286c(String str) {
        int i = m12294a(str, f30719S, false) ? 1 : 0;
        if (m12294a(str, f30720T, false)) {
            i |= 2;
        }
        return m12294a(str, f30718R, false) ? i | 4 : i;
    }

    /* renamed from: b */
    public static int m12289b(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(m12288b(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: b */
    public static String m12288b(String str, Pattern pattern, Map<String, String> map) throws ParserException {
        String a = m12295a(str, pattern, map);
        if (a != null) {
            return a;
        }
        throw new ParserException("Couldn't match " + pattern.pattern() + " in " + str);
    }

    /* renamed from: c */
    public static long m12285c(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(m12288b(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: b */
    public static String m12290b(String str, Map<String, String> map) {
        Matcher matcher = f30725Y.matcher(str);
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

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    /* renamed from: a */
    public HlsPlaylist mo12153a(Uri uri, InputStream inputStream) throws IOException {
        String trim;
        BufferedReader a = m12304a(inputStream);
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (m12306a(a)) {
                while (true) {
                    String readLine = a.readLine();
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
                                return m12307a(new LineIterator(arrayDeque, a), uri.toString());
                            }
                        }
                    } else {
                        Util.m25338a((Closeable) a);
                        throw new ParserException("Failed to parse the playlist, could not identify any tags.");
                    }
                }
                arrayDeque.add(trim);
                return m12308a(this.f30752Z, this.f30753aa, new LineIterator(arrayDeque, a), uri.toString());
            }
            throw new UnrecognizedInputFormatException("Input does not start with the #EXTM3U header.", uri);
        } finally {
            Util.m25338a((Closeable) a);
        }
    }

    /* renamed from: a */
    public static boolean m12306a(BufferedReader bufferedReader) throws IOException {
        int read = bufferedReader.read();
        if (read == 239) {
            if (!(bufferedReader.read() == 187 && bufferedReader.read() == 191)) {
                return false;
            }
            read = bufferedReader.read();
        }
        int a = m12305a(bufferedReader, true, read);
        for (int i = 0; i < 7; i++) {
            if (a != "#EXTM3U".charAt(i)) {
                return false;
            }
            a = bufferedReader.read();
        }
        return Util.m25269f(m12305a(bufferedReader, false, a));
    }

    /* renamed from: a */
    public static int m12305a(BufferedReader bufferedReader, boolean z, int i) throws IOException {
        while (i != -1 && Character.isWhitespace(i) && (z || !Util.m25269f(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* renamed from: a */
    public static HlsMasterPlaylist m12307a(LineIterator lineIterator, String str) throws IOException {
        Uri uri;
        char c;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str2;
        String str3;
        String str4;
        int i;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        HashMap hashMap;
        boolean z;
        int i2;
        int i3;
        int i4;
        float f;
        Uri uri2;
        int i5;
        String str5 = str;
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        ArrayList arrayList18 = new ArrayList();
        ArrayList arrayList19 = new ArrayList();
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            String str6 = "application/x-mpegURL";
            if (lineIterator.m12282a()) {
                String b = lineIterator.m12281b();
                if (b.startsWith("#EXT")) {
                    arrayList19.add(b);
                }
                boolean startsWith = b.startsWith("#EXT-X-I-FRAME-STREAM-INF");
                boolean z4 = z3;
                if (b.startsWith("#EXT-X-DEFINE")) {
                    hashMap3.put(m12288b(b, f30714N, hashMap3), m12288b(b, f30723W, hashMap3));
                } else {
                    if (b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                        hashMap = hashMap2;
                        arrayList5 = arrayList17;
                        arrayList8 = arrayList13;
                        arrayList7 = arrayList14;
                        arrayList6 = arrayList15;
                        arrayList10 = arrayList16;
                        arrayList9 = arrayList19;
                        arrayList11 = arrayList18;
                        z3 = true;
                    } else if (b.startsWith("#EXT-X-MEDIA")) {
                        arrayList17.add(b);
                    } else if (b.startsWith("#EXT-X-SESSION-KEY")) {
                        DrmInitData.SchemeData a = m12302a(b, m12296a(b, f30707G, "identity", hashMap3), hashMap3);
                        if (a != null) {
                            arrayList18.add(new DrmInitData(m12291b(m12288b(b, f30706F, hashMap3)), a));
                        }
                    } else if (b.startsWith("#EXT-X-STREAM-INF") || startsWith) {
                        boolean contains = z2 | b.contains("CLOSED-CAPTIONS=NONE");
                        if (startsWith) {
                            i2 = SKWinNTUtils.MEM_DECOMMIT;
                            z = contains;
                        } else {
                            z = contains;
                            i2 = 0;
                        }
                        int b2 = m12289b(b, f30731f);
                        arrayList11 = arrayList18;
                        arrayList10 = arrayList16;
                        int a2 = m12298a(b, f30726a, -1);
                        String a3 = m12295a(b, f30733h, hashMap3);
                        arrayList9 = arrayList19;
                        String a4 = m12295a(b, f30734i, hashMap3);
                        if (a4 != null) {
                            arrayList8 = arrayList13;
                            String[] a5 = Util.m25330a(a4, "x");
                            int parseInt = Integer.parseInt(a5[0]);
                            int parseInt2 = Integer.parseInt(a5[1]);
                            if (parseInt <= 0 || parseInt2 <= 0) {
                                parseInt2 = -1;
                                i5 = -1;
                            } else {
                                i5 = parseInt;
                            }
                            i3 = parseInt2;
                            i4 = i5;
                        } else {
                            arrayList8 = arrayList13;
                            i4 = -1;
                            i3 = -1;
                        }
                        arrayList7 = arrayList14;
                        String a6 = m12295a(b, f30735j, hashMap3);
                        if (a6 != null) {
                            arrayList6 = arrayList15;
                            f = Float.parseFloat(a6);
                        } else {
                            arrayList6 = arrayList15;
                            f = -1.0f;
                        }
                        String a7 = m12295a(b, f30727b, hashMap3);
                        arrayList5 = arrayList17;
                        String a8 = m12295a(b, f30728c, hashMap3);
                        hashMap = hashMap2;
                        String a9 = m12295a(b, f30729d, hashMap3);
                        String a10 = m12295a(b, f30730e, hashMap3);
                        if (startsWith) {
                            uri2 = UriUtil.m25366b(str5, m12288b(b, f30709I, hashMap3));
                        } else if (lineIterator.m12282a()) {
                            uri2 = UriUtil.m25366b(str5, m12290b(lineIterator.m12281b(), hashMap3));
                        } else {
                            throw new ParserException("#EXT-X-STREAM-INF must be followed by another line");
                        }
                        arrayList12.add(new HlsMasterPlaylist.Variant(uri2, new Format.Builder().m30503g(arrayList12.size()).m30516b(str6).m30522a(a3).m30518b(a2).m30497j(b2).m30485p(i4).m30506f(i3).m30530a(f).m30495k(i2).m30531a(), a7, a8, a9, a10));
                        ArrayList arrayList20 = (ArrayList) hashMap.get(uri2);
                        if (arrayList20 == null) {
                            arrayList20 = new ArrayList();
                            hashMap.put(uri2, arrayList20);
                        }
                        arrayList20.add(new HlsTrackMetadataEntry.VariantInfo(a2, b2, a7, a8, a9, a10));
                        z3 = z4;
                        z2 = z;
                    }
                    hashMap2 = hashMap;
                    arrayList18 = arrayList11;
                    arrayList16 = arrayList10;
                    arrayList19 = arrayList9;
                    arrayList13 = arrayList8;
                    arrayList14 = arrayList7;
                    arrayList15 = arrayList6;
                    arrayList17 = arrayList5;
                    str5 = str;
                }
                hashMap = hashMap2;
                arrayList5 = arrayList17;
                arrayList8 = arrayList13;
                arrayList7 = arrayList14;
                arrayList6 = arrayList15;
                arrayList10 = arrayList16;
                arrayList9 = arrayList19;
                arrayList11 = arrayList18;
                z3 = z4;
                hashMap2 = hashMap;
                arrayList18 = arrayList11;
                arrayList16 = arrayList10;
                arrayList19 = arrayList9;
                arrayList13 = arrayList8;
                arrayList14 = arrayList7;
                arrayList15 = arrayList6;
                arrayList17 = arrayList5;
                str5 = str;
            } else {
                HashMap hashMap4 = hashMap2;
                ArrayList arrayList21 = arrayList17;
                ArrayList arrayList22 = arrayList13;
                ArrayList arrayList23 = arrayList14;
                ArrayList arrayList24 = arrayList15;
                ArrayList arrayList25 = arrayList16;
                ArrayList arrayList26 = arrayList19;
                ArrayList arrayList27 = arrayList18;
                boolean z5 = z3;
                ArrayList arrayList28 = new ArrayList();
                HashSet hashSet = new HashSet();
                int i6 = 0;
                while (true) {
                    uri = null;
                    if (i6 >= arrayList12.size()) {
                        break;
                    }
                    HlsMasterPlaylist.Variant variant = (HlsMasterPlaylist.Variant) arrayList12.get(i6);
                    if (hashSet.add(variant.f17503a)) {
                        Assertions.m25710b(variant.f17504b.f13930j == null);
                        Object obj = hashMap4.get(variant.f17503a);
                        Assertions.m25717a(obj);
                        arrayList28.add(variant.m27412a(variant.f17504b.m30541a().m30525a(new Metadata(new HlsTrackMetadataEntry(null, null, (List) obj))).m30531a()));
                    }
                    i6++;
                }
                ArrayList arrayList29 = null;
                Format format = null;
                int i7 = 0;
                while (i7 < arrayList21.size()) {
                    ArrayList arrayList30 = arrayList21;
                    String str7 = (String) arrayList30.get(i7);
                    String b3 = m12288b(str7, f30715O, hashMap3);
                    String b4 = m12288b(str7, f30714N, hashMap3);
                    Format.Builder e = new Format.Builder().m30513c(b3 + ":" + b4).m30510d(b4).m30516b(str6).m30489n(m12286c(str7)).m30495k(m12301a(str7, hashMap3)).m30507e(m12295a(str7, f30713M, hashMap3));
                    String a11 = m12295a(str7, f30709I, hashMap3);
                    Uri b5 = a11 == null ? uri : UriUtil.m25366b(str, a11);
                    arrayList21 = arrayList30;
                    str6 = str6;
                    Metadata metadata = new Metadata(new HlsTrackMetadataEntry(b3, b4, Collections.emptyList()));
                    String b6 = m12288b(str7, f30711K, hashMap3);
                    switch (b6.hashCode()) {
                        case -959297733:
                            if (b6.equals("SUBTITLES")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case -333210994:
                            if (b6.equals("CLOSED-CAPTIONS")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case 62628790:
                            if (b6.equals("AUDIO")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case 81665115:
                            if (b6.equals("VIDEO")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    if (c == 0) {
                        arrayList4 = arrayList29;
                        arrayList2 = arrayList23;
                        arrayList = arrayList24;
                        HlsMasterPlaylist.Variant c2 = m12284c(arrayList12, b3);
                        if (c2 != null) {
                            Format format2 = c2.f17504b;
                            String b7 = Util.m25295b(format2.f13929i, 2);
                            e.m30522a(b7).m30504f(MimeTypes.m25577c(b7)).m30485p(format2.f13937q).m30506f(format2.f13938r).m30530a(format2.f13939s);
                        }
                        if (b5 != null) {
                            e.m30525a(metadata);
                            arrayList3 = arrayList22;
                            arrayList3.add(new HlsMasterPlaylist.Rendition(b5, e.m30531a(), b3, b4));
                            arrayList29 = arrayList4;
                        }
                        arrayList3 = arrayList22;
                        arrayList29 = arrayList4;
                    } else if (c != 1) {
                        if (c == 2) {
                            HlsMasterPlaylist.Variant b8 = m12287b(arrayList12, b3);
                            if (b8 != null) {
                                String b9 = Util.m25295b(b8.f17504b.f13929i, 3);
                                e.m30522a(b9);
                                str3 = MimeTypes.m25577c(b9);
                            } else {
                                str3 = null;
                            }
                            if (str3 == null) {
                                str3 = "text/vtt";
                            }
                            e.m30504f(str3).m30525a(metadata);
                            if (b5 != null) {
                                arrayList = arrayList24;
                                arrayList.add(new HlsMasterPlaylist.Rendition(b5, e.m30531a(), b3, b4));
                            } else {
                                arrayList = arrayList24;
                                Log.m25592d("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                            }
                            arrayList4 = arrayList29;
                            arrayList3 = arrayList22;
                            arrayList2 = arrayList23;
                        } else if (c != 3) {
                            arrayList4 = arrayList29;
                            arrayList3 = arrayList22;
                            arrayList2 = arrayList23;
                            arrayList = arrayList24;
                        } else {
                            String b10 = m12288b(str7, f30717Q, hashMap3);
                            if (b10.startsWith("CC")) {
                                i = Integer.parseInt(b10.substring(2));
                                str4 = "application/cea-608";
                            } else {
                                i = Integer.parseInt(b10.substring(7));
                                str4 = "application/cea-708";
                            }
                            if (arrayList29 == null) {
                                arrayList29 = new ArrayList();
                            }
                            e.m30504f(str4).m30529a(i);
                            arrayList29.add(e.m30531a());
                            arrayList3 = arrayList22;
                            arrayList2 = arrayList23;
                            arrayList = arrayList24;
                        }
                        arrayList29 = arrayList4;
                    } else {
                        arrayList = arrayList24;
                        HlsMasterPlaylist.Variant a12 = m12292a(arrayList12, b3);
                        if (a12 != null) {
                            arrayList4 = arrayList29;
                            String b11 = Util.m25295b(a12.f17504b.f13929i, 1);
                            e.m30522a(b11);
                            str2 = MimeTypes.m25577c(b11);
                        } else {
                            arrayList4 = arrayList29;
                            str2 = null;
                        }
                        String a13 = m12295a(str7, f30732g, hashMap3);
                        if (a13 != null) {
                            e.m30515c(Integer.parseInt(Util.m25294b(a13, "/")[0]));
                            if ("audio/eac3".equals(str2) && a13.endsWith("/JOC")) {
                                str2 = "audio/eac3-joc";
                            }
                        }
                        e.m30504f(str2);
                        if (b5 != null) {
                            e.m30525a(metadata);
                            arrayList2 = arrayList23;
                            arrayList2.add(new HlsMasterPlaylist.Rendition(b5, e.m30531a(), b3, b4));
                        } else {
                            arrayList2 = arrayList23;
                            if (a12 != null) {
                                format = e.m30531a();
                                arrayList29 = arrayList4;
                                arrayList3 = arrayList22;
                            }
                        }
                        arrayList3 = arrayList22;
                        arrayList29 = arrayList4;
                    }
                    i7++;
                    arrayList22 = arrayList3;
                    arrayList23 = arrayList2;
                    arrayList24 = arrayList;
                    uri = null;
                }
                ArrayList arrayList31 = arrayList29;
                ArrayList arrayList32 = arrayList22;
                ArrayList arrayList33 = arrayList23;
                ArrayList arrayList34 = arrayList24;
                if (z2) {
                    arrayList31 = Collections.emptyList();
                }
                return new HlsMasterPlaylist(str, arrayList26, arrayList28, arrayList32, arrayList33, arrayList34, arrayList25, format, arrayList31, z5, hashMap3, arrayList27);
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public static HlsMasterPlaylist.Variant m12292a(ArrayList<HlsMasterPlaylist.Variant> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            HlsMasterPlaylist.Variant variant = arrayList.get(i);
            if (str.equals(variant.f17506d)) {
                return variant;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final HlsMediaPlaylist m12308a(HlsMasterPlaylist hlsMasterPlaylist, @Nullable HlsMediaPlaylist hlsMediaPlaylist, LineIterator lineIterator, String str) throws IOException {
        long j;
        long j2;
        HashMap hashMap;
        HashMap hashMap2;
        TreeMap treeMap;
        String str2;
        String str3;
        HlsMediaPlaylist.Part part;
        HashMap hashMap3;
        long j3;
        HashMap hashMap4;
        String str4;
        long j4;
        long j5;
        TreeMap treeMap2;
        HashMap hashMap5;
        HlsMediaPlaylist.Segment segment;
        DrmInitData drmInitData;
        HlsMasterPlaylist hlsMasterPlaylist2 = hlsMasterPlaylist;
        HlsMediaPlaylist hlsMediaPlaylist2 = hlsMediaPlaylist;
        boolean z = hlsMasterPlaylist2.f17553c;
        HashMap hashMap6 = new HashMap();
        HashMap hashMap7 = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap8 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        HlsMediaPlaylist.ServerControl serverControl = new HlsMediaPlaylist.ServerControl(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap3 = new TreeMap();
        String str5 = "";
        boolean z2 = z;
        HlsMediaPlaylist.ServerControl serverControl2 = serverControl;
        String str6 = str5;
        HlsMediaPlaylist.Part part2 = null;
        String str7 = null;
        String str8 = null;
        DrmInitData drmInitData2 = null;
        DrmInitData drmInitData3 = null;
        HlsMediaPlaylist.Segment segment2 = null;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        boolean z3 = false;
        int i = 0;
        long j14 = -9223372036854775807L;
        int i2 = 1;
        long j15 = -9223372036854775807L;
        long j16 = -9223372036854775807L;
        boolean z4 = false;
        boolean z5 = false;
        int i3 = 0;
        long j17 = -1;
        int i4 = 0;
        boolean z6 = false;
        ArrayList arrayList4 = arrayList2;
        String str9 = null;
        while (lineIterator.m12282a()) {
            String b = lineIterator.m12281b();
            if (b.startsWith("#EXT")) {
                arrayList3.add(b);
            }
            if (b.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String b2 = m12288b(b, f30740o, hashMap6);
                if ("VOD".equals(b2)) {
                    i = 1;
                } else if ("EVENT".equals(b2)) {
                    i = 2;
                }
            } else if (b.equals("#EXT-X-I-FRAMES-ONLY")) {
                z6 = true;
            } else if (b.startsWith("#EXT-X-START")) {
                j14 = (long) (m12300a(b, f30701A) * 1000000.0d);
            } else if (b.startsWith("#EXT-X-SERVER-CONTROL")) {
                serverControl2 = m12283d(b);
            } else if (b.startsWith("#EXT-X-PART-INF")) {
                j16 = (long) (m12300a(b, f30738m) * 1000000.0d);
            } else {
                ArrayList arrayList5 = arrayList3;
                if (b.startsWith("#EXT-X-MAP")) {
                    String b3 = m12288b(b, f30709I, hashMap6);
                    String a = m12295a(b, f30703C, hashMap6);
                    if (a != null) {
                        String[] a2 = Util.m25330a(a, "@");
                        long parseLong = Long.parseLong(a2[0]);
                        if (a2.length > 1) {
                            j2 = Long.parseLong(a2[1]);
                            j = parseLong;
                        } else {
                            j = parseLong;
                            j2 = j6;
                        }
                    } else {
                        j2 = j6;
                        j = j17;
                    }
                    if (str9 == null || str7 != null) {
                        segment2 = new HlsMediaPlaylist.Segment(b3, j2, j, str9, str7);
                        j6 = 0;
                        arrayList3 = arrayList5;
                        j17 = -1;
                    } else {
                        throw new ParserException("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                    }
                } else {
                    if (b.startsWith("#EXT-X-TARGETDURATION")) {
                        j15 = m12289b(b, f30736k) * 1000000;
                    } else if (b.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        j11 = m12285c(b, f30747v);
                        j9 = j11;
                    } else if (b.startsWith("#EXT-X-VERSION")) {
                        i2 = m12289b(b, f30739n);
                    } else {
                        if (b.startsWith("#EXT-X-DEFINE")) {
                            String a3 = m12295a(b, f30724X, hashMap6);
                            if (a3 != null) {
                                String str10 = hlsMasterPlaylist2.f17497m.get(a3);
                                if (str10 != null) {
                                    hashMap6.put(a3, str10);
                                }
                            } else {
                                hashMap6.put(m12288b(b, f30714N, hashMap6), m12288b(b, f30723W, hashMap6));
                            }
                            hashMap = hashMap6;
                            hashMap2 = hashMap7;
                            treeMap = treeMap3;
                            str2 = str5;
                            str3 = str8;
                        } else if (b.startsWith("#EXTINF")) {
                            hashMap7 = hashMap7;
                            str9 = str9;
                            j12 = (long) (m12300a(b, f30748w) * 1000000.0d);
                            str6 = m12296a(b, f30749x, str5, hashMap6);
                            arrayList3 = arrayList5;
                        } else {
                            hashMap2 = hashMap7;
                            String str11 = str9;
                            if (b.startsWith("#EXT-X-SKIP")) {
                                int b4 = m12289b(b, f30743r);
                                Assertions.m25710b(hlsMediaPlaylist2 != null && arrayList.isEmpty());
                                Util.m25335a(hlsMediaPlaylist);
                                str2 = str5;
                                int i5 = (int) (j9 - hlsMediaPlaylist2.f17516k);
                                int i6 = b4 + i5;
                                if (i5 < 0 || i6 > hlsMediaPlaylist2.f17523r.size()) {
                                    throw new HlsPlaylistParser.DeltaUpdateException();
                                }
                                long j18 = j10;
                                while (i5 < i6) {
                                    HlsMediaPlaylist.Segment segment3 = hlsMediaPlaylist2.f17523r.get(i5);
                                    String str12 = str7;
                                    str8 = str8;
                                    if (j9 != hlsMediaPlaylist2.f17516k) {
                                        segment3 = segment3.m27406a(j18, (hlsMediaPlaylist2.f17515j - i3) + segment3.f17538d);
                                    }
                                    arrayList.add(segment3);
                                    j7 = j18 + segment3.f17537c;
                                    long j19 = segment3.f17544j;
                                    if (j19 != -1) {
                                        j6 = segment3.f17543i + j19;
                                    }
                                    int i7 = segment3.f17538d;
                                    HlsMediaPlaylist.Segment segment4 = segment3.f17536b;
                                    DrmInitData drmInitData4 = segment3.f17540f;
                                    String str13 = segment3.f17541g;
                                    String str14 = segment3.f17542h;
                                    if (str14 == null || !str14.equals(Long.toHexString(j11))) {
                                        str12 = segment3.f17542h;
                                    }
                                    j11++;
                                    i5++;
                                    hlsMediaPlaylist2 = hlsMediaPlaylist;
                                    i4 = i7;
                                    segment2 = segment4;
                                    drmInitData2 = drmInitData4;
                                    str11 = str13;
                                    j18 = j7;
                                    str7 = str12;
                                }
                                hlsMasterPlaylist2 = hlsMasterPlaylist;
                                hlsMediaPlaylist2 = hlsMediaPlaylist;
                                j10 = j18;
                                hashMap7 = hashMap2;
                                arrayList3 = arrayList5;
                                str9 = str11;
                            } else {
                                str2 = str5;
                                String str15 = str8;
                                if (b.startsWith("#EXT-X-KEY")) {
                                    String b5 = m12288b(b, f30706F, hashMap6);
                                    String a4 = m12296a(b, f30707G, "identity", hashMap6);
                                    if (NetInfoModule.CONNECTION_TYPE_NONE.equals(b5)) {
                                        treeMap3.clear();
                                        str9 = null;
                                        str7 = null;
                                        drmInitData2 = null;
                                    } else {
                                        String a5 = m12295a(b, f30710J, hashMap6);
                                        if (!"identity".equals(a4)) {
                                            str8 = str15 == null ? m12291b(b5) : str15;
                                            DrmInitData.SchemeData a6 = m12302a(b, a4, hashMap6);
                                            if (a6 != null) {
                                                treeMap3.put(a4, a6);
                                                str7 = a5;
                                                str9 = null;
                                                drmInitData2 = null;
                                            } else {
                                                str7 = a5;
                                                str9 = null;
                                            }
                                        } else if ("AES-128".equals(b5)) {
                                            str9 = m12288b(b, f30709I, hashMap6);
                                            str7 = a5;
                                            str8 = str15;
                                        } else {
                                            str7 = a5;
                                            str9 = null;
                                        }
                                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        hashMap7 = hashMap2;
                                        arrayList3 = arrayList5;
                                    }
                                    str8 = str15;
                                    hlsMasterPlaylist2 = hlsMasterPlaylist;
                                    hlsMediaPlaylist2 = hlsMediaPlaylist;
                                    hashMap7 = hashMap2;
                                    arrayList3 = arrayList5;
                                } else {
                                    if (b.startsWith("#EXT-X-BYTERANGE")) {
                                        String[] a7 = Util.m25330a(m12288b(b, f30702B, hashMap6), "@");
                                        j17 = Long.parseLong(a7[0]);
                                        if (a7.length > 1) {
                                            j6 = Long.parseLong(a7[1]);
                                        }
                                    } else if (b.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                        i3 = Integer.parseInt(b.substring(b.indexOf(58) + 1));
                                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        hashMap7 = hashMap2;
                                        arrayList3 = arrayList5;
                                        str9 = str11;
                                        str5 = str2;
                                        str8 = str15;
                                        z5 = true;
                                    } else if (b.equals("#EXT-X-DISCONTINUITY")) {
                                        i4++;
                                    } else if (b.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                        if (j8 == 0) {
                                            j8 = C2980C.m30775a(Util.m25265h(b.substring(b.indexOf(58) + 1))) - j10;
                                        } else {
                                            hashMap = hashMap6;
                                            treeMap = treeMap3;
                                            str9 = str11;
                                            str3 = str15;
                                        }
                                    } else if (b.equals("#EXT-X-GAP")) {
                                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        hashMap7 = hashMap2;
                                        arrayList3 = arrayList5;
                                        str9 = str11;
                                        str5 = str2;
                                        str8 = str15;
                                        z3 = true;
                                    } else if (b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        hashMap7 = hashMap2;
                                        arrayList3 = arrayList5;
                                        str9 = str11;
                                        str5 = str2;
                                        str8 = str15;
                                        z2 = true;
                                    } else if (b.equals("#EXT-X-ENDLIST")) {
                                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        hashMap7 = hashMap2;
                                        arrayList3 = arrayList5;
                                        str9 = str11;
                                        str5 = str2;
                                        str8 = str15;
                                        z4 = true;
                                    } else {
                                        if (b.startsWith("#EXT-X-RENDITION-REPORT")) {
                                            long a8 = m12297a(b, f30750y, (j9 + arrayList.size()) - (arrayList4.isEmpty() ? 1L : 0L));
                                            int a9 = m12298a(b, f30751z, j16 != -9223372036854775807L ? (arrayList4.isEmpty() ? ((HlsMediaPlaylist.Segment) Iterables.m18298b(arrayList)).f17534m : arrayList4).size() - 1 : -1);
                                            Uri parse = Uri.parse(UriUtil.m25368a(str, m12288b(b, f30709I, hashMap6)));
                                            hashMap8.put(parse, new HlsMediaPlaylist.RenditionReport(parse, a8, a9));
                                        } else if (!b.startsWith("#EXT-X-PRELOAD-HINT")) {
                                            str9 = str11;
                                            str3 = str15;
                                            j3 = j11;
                                            hashMap3 = hashMap8;
                                            if (b.startsWith("#EXT-X-PART")) {
                                                String a10 = m12309a(j3, str9, str7);
                                                String b6 = m12288b(b, f30709I, hashMap6);
                                                part = part2;
                                                long a11 = (long) (m12300a(b, f30737l) * 1000000.0d);
                                                boolean a12 = m12294a(b, f30721U, false) | (z2 && arrayList4.isEmpty());
                                                boolean a13 = m12294a(b, f30722V, false);
                                                String a14 = m12295a(b, f30703C, hashMap6);
                                                if (a14 != null) {
                                                    String[] a15 = Util.m25330a(a14, "@");
                                                    j4 = Long.parseLong(a15[0]);
                                                    if (a15.length > 1) {
                                                        j13 = Long.parseLong(a15[1]);
                                                    }
                                                } else {
                                                    j4 = -1;
                                                }
                                                int i8 = (j4 > (-1L) ? 1 : (j4 == (-1L) ? 0 : -1));
                                                if (i8 == 0) {
                                                    j13 = 0;
                                                }
                                                if (drmInitData2 == null && !treeMap3.isEmpty()) {
                                                    DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) treeMap3.values().toArray(new DrmInitData.SchemeData[0]);
                                                    DrmInitData drmInitData5 = new DrmInitData(str3, schemeDataArr);
                                                    if (drmInitData3 == null) {
                                                        drmInitData3 = m12293a(str3, schemeDataArr);
                                                    }
                                                    drmInitData2 = drmInitData5;
                                                }
                                                arrayList4.add(new HlsMediaPlaylist.Part(b6, segment2, a11, i4, j7, drmInitData2, str9, a10, j13, j4, a13, a12, false));
                                                j7 += a11;
                                                if (i8 != 0) {
                                                    j13 += j4;
                                                }
                                                hlsMediaPlaylist2 = hlsMediaPlaylist;
                                                hashMap7 = hashMap2;
                                                part2 = part;
                                                arrayList3 = arrayList5;
                                                str5 = str2;
                                                str8 = str3;
                                                hlsMasterPlaylist2 = hlsMasterPlaylist;
                                                j11 = j3;
                                                hashMap8 = hashMap3;
                                            } else {
                                                part = part2;
                                                if (!b.startsWith("#")) {
                                                    String a16 = m12309a(j3, str9, str7);
                                                    j11 = j3 + 1;
                                                    String b7 = m12290b(b, hashMap6);
                                                    HlsMediaPlaylist.Segment segment5 = (HlsMediaPlaylist.Segment) hashMap2.get(b7);
                                                    int i9 = (j17 > (-1L) ? 1 : (j17 == (-1L) ? 0 : -1));
                                                    if (i9 == 0) {
                                                        j5 = 0;
                                                    } else {
                                                        if (z6 && segment2 == null && segment5 == null) {
                                                            segment5 = new HlsMediaPlaylist.Segment(b7, 0L, j6, null, null);
                                                            hashMap2.put(b7, segment5);
                                                        }
                                                        j5 = j6;
                                                    }
                                                    if (drmInitData2 != null || treeMap3.isEmpty()) {
                                                        hashMap5 = hashMap6;
                                                        segment = segment5;
                                                        treeMap2 = treeMap3;
                                                        drmInitData = drmInitData2;
                                                    } else {
                                                        hashMap5 = hashMap6;
                                                        segment = segment5;
                                                        treeMap2 = treeMap3;
                                                        DrmInitData.SchemeData[] schemeDataArr2 = (DrmInitData.SchemeData[]) treeMap3.values().toArray(new DrmInitData.SchemeData[0]);
                                                        drmInitData = new DrmInitData(str3, schemeDataArr2);
                                                        if (drmInitData3 == null) {
                                                            drmInitData3 = m12293a(str3, schemeDataArr2);
                                                        }
                                                    }
                                                    drmInitData3 = drmInitData3;
                                                    arrayList.add(new HlsMediaPlaylist.Segment(b7, segment2 != null ? segment2 : segment, str6, j12, i4, j10, drmInitData, str9, a16, j5, j17, z3, arrayList4));
                                                    j7 = j10 + j12;
                                                    arrayList4 = new ArrayList();
                                                    if (i9 != 0) {
                                                        j5 += j17;
                                                    }
                                                    j6 = j5;
                                                    hlsMediaPlaylist2 = hlsMediaPlaylist;
                                                    str8 = str3;
                                                    drmInitData2 = drmInitData;
                                                    hashMap7 = hashMap2;
                                                    j12 = 0;
                                                    j10 = j7;
                                                    j17 = -1;
                                                    hashMap6 = hashMap5;
                                                    treeMap3 = treeMap2;
                                                    hashMap8 = hashMap3;
                                                    part2 = part;
                                                    str6 = str2;
                                                    z3 = false;
                                                    hlsMasterPlaylist2 = hlsMasterPlaylist;
                                                    arrayList3 = arrayList5;
                                                    str5 = str6;
                                                } else {
                                                    hashMap = hashMap6;
                                                    treeMap = treeMap3;
                                                    hlsMediaPlaylist2 = hlsMediaPlaylist;
                                                    hashMap7 = hashMap2;
                                                    hashMap6 = hashMap;
                                                    treeMap3 = treeMap;
                                                    part2 = part;
                                                    arrayList3 = arrayList5;
                                                    str5 = str2;
                                                    str8 = str3;
                                                    hlsMasterPlaylist2 = hlsMasterPlaylist;
                                                    j11 = j3;
                                                    hashMap8 = hashMap3;
                                                }
                                            }
                                        } else if (part2 == null && "PART".equals(m12288b(b, f30712L, hashMap6))) {
                                            String b8 = m12288b(b, f30709I, hashMap6);
                                            long a17 = m12297a(b, f30704D, -1L);
                                            long a18 = m12297a(b, f30705E, -1L);
                                            HashMap hashMap9 = hashMap8;
                                            long j20 = j11;
                                            str9 = str11;
                                            String a19 = m12309a(j20, str9, str7);
                                            if (drmInitData2 != null || treeMap3.isEmpty()) {
                                                hashMap4 = hashMap9;
                                                str4 = str15;
                                            } else {
                                                hashMap4 = hashMap9;
                                                DrmInitData.SchemeData[] schemeDataArr3 = (DrmInitData.SchemeData[]) treeMap3.values().toArray(new DrmInitData.SchemeData[0]);
                                                str4 = str15;
                                                DrmInitData drmInitData6 = new DrmInitData(str4, schemeDataArr3);
                                                if (drmInitData3 == null) {
                                                    drmInitData3 = m12293a(str4, schemeDataArr3);
                                                }
                                                drmInitData2 = drmInitData6;
                                            }
                                            int i10 = (a17 > (-1L) ? 1 : (a17 == (-1L) ? 0 : -1));
                                            if (i10 == 0 || a18 != -1) {
                                                part2 = new HlsMediaPlaylist.Part(b8, segment2, 0L, i4, j7, drmInitData2, str9, a19, i10 != 0 ? a17 : 0L, a18, false, false, true);
                                            }
                                            hlsMasterPlaylist2 = hlsMasterPlaylist;
                                            hlsMediaPlaylist2 = hlsMediaPlaylist;
                                            hashMap7 = hashMap2;
                                            arrayList3 = arrayList5;
                                            str5 = str2;
                                            str8 = str4;
                                            hashMap8 = hashMap4;
                                            j11 = j20;
                                        }
                                        hashMap = hashMap6;
                                        treeMap = treeMap3;
                                        str9 = str11;
                                        str3 = str15;
                                        j3 = j11;
                                        part = part2;
                                        hashMap3 = hashMap8;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        hashMap7 = hashMap2;
                                        hashMap6 = hashMap;
                                        treeMap3 = treeMap;
                                        part2 = part;
                                        arrayList3 = arrayList5;
                                        str5 = str2;
                                        str8 = str3;
                                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                                        j11 = j3;
                                        hashMap8 = hashMap3;
                                    }
                                    hlsMasterPlaylist2 = hlsMasterPlaylist;
                                    hlsMediaPlaylist2 = hlsMediaPlaylist;
                                    hashMap7 = hashMap2;
                                    arrayList3 = arrayList5;
                                    str9 = str11;
                                    str5 = str2;
                                    str8 = str15;
                                }
                            }
                            str5 = str2;
                        }
                        j3 = j11;
                        part = part2;
                        hashMap3 = hashMap8;
                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                        hashMap7 = hashMap2;
                        hashMap6 = hashMap;
                        treeMap3 = treeMap;
                        part2 = part;
                        arrayList3 = arrayList5;
                        str5 = str2;
                        str8 = str3;
                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                        j11 = j3;
                        hashMap8 = hashMap3;
                    }
                    arrayList3 = arrayList5;
                }
            }
        }
        HlsMediaPlaylist.Part part3 = part2;
        ArrayList arrayList6 = arrayList3;
        HashMap hashMap10 = hashMap8;
        if (part3 != null) {
            arrayList4.add(part3);
        }
        return new HlsMediaPlaylist(i, str, arrayList6, j14, false, j8, z5, i3, j9, i2, j15, j16, z2, z4, j8 != 0, drmInitData3, arrayList, arrayList4, serverControl2, hashMap10);
    }

    /* renamed from: a */
    public static DrmInitData m12293a(@Nullable String str, DrmInitData.SchemeData[] schemeDataArr) {
        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
        for (int i = 0; i < schemeDataArr.length; i++) {
            schemeDataArr2[i] = schemeDataArr[i].m29484a((byte[]) null);
        }
        return new DrmInitData(str, schemeDataArr2);
    }

    @Nullable
    /* renamed from: a */
    public static String m12309a(long j, @Nullable String str, @Nullable String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j);
    }

    /* renamed from: a */
    public static int m12301a(String str, Map<String, String> map) {
        String a = m12295a(str, f30716P, map);
        int i = 0;
        if (TextUtils.isEmpty(a)) {
            return 0;
        }
        String[] a2 = Util.m25330a(a, ",");
        if (Util.m25310a((Object[]) a2, (Object) "public.accessibility.describes-video")) {
            i = 512;
        }
        if (Util.m25310a((Object[]) a2, (Object) "public.accessibility.transcribes-spoken-dialog")) {
            i |= 4096;
        }
        if (Util.m25310a((Object[]) a2, (Object) "public.accessibility.describes-music-and-sound")) {
            i |= 1024;
        }
        return Util.m25310a((Object[]) a2, (Object) "public.easy-to-read") ? i | 8192 : i;
    }

    @Nullable
    /* renamed from: a */
    public static DrmInitData.SchemeData m12302a(String str, String str2, Map<String, String> map) throws ParserException {
        String a = m12296a(str, f30708H, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String b = m12288b(str, f30709I, map);
            return new DrmInitData.SchemeData(C2980C.f13731d, "video/mp4", Base64.decode(b.substring(b.indexOf(44)), 0));
        } else if ("com.widevine".equals(str2)) {
            return new DrmInitData.SchemeData(C2980C.f13731d, "hls", Util.m25278c(str));
        } else {
            if (!"com.microsoft.playready".equals(str2) || !"1".equals(a)) {
                return null;
            }
            String b2 = m12288b(str, f30709I, map);
            return new DrmInitData.SchemeData(C2980C.f13732e, "video/mp4", PsshAtomUtil.m29003a(C2980C.f13732e, Base64.decode(b2.substring(b2.indexOf(44)), 0)));
        }
    }

    /* renamed from: a */
    public static int m12298a(String str, Pattern pattern, int i) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return i;
        }
        String group = matcher.group(1);
        Assertions.m25717a(group);
        return Integer.parseInt(group);
    }

    /* renamed from: a */
    public static long m12297a(String str, Pattern pattern, long j) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return j;
        }
        String group = matcher.group(1);
        Assertions.m25717a(group);
        return Long.parseLong(group);
    }

    /* renamed from: a */
    public static double m12300a(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(m12288b(str, pattern, Collections.emptyMap()));
    }

    @Nullable
    /* renamed from: a */
    public static String m12295a(String str, Pattern pattern, Map<String, String> map) {
        return m12296a(str, pattern, (String) null, map);
    }

    /* renamed from: a */
    public static String m12296a(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            String group = matcher.group(1);
            Assertions.m25717a(group);
            str2 = group;
        }
        return (map.isEmpty() || str2 == null) ? str2 : m12290b(str2, map);
    }

    /* renamed from: a */
    public static double m12299a(String str, Pattern pattern, double d) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return d;
        }
        String group = matcher.group(1);
        Assertions.m25717a(group);
        return Double.parseDouble(group);
    }

    /* renamed from: a */
    public static boolean m12294a(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z;
    }

    /* renamed from: a */
    public static Pattern m12303a(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }
}
