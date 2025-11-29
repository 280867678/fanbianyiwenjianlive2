package com.google.android.exoplayer2.source.hls.playlist;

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
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.Iterables;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.shuyu.gsyvideoplayer.utils.NetInfoModule;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class HlsPlaylistParser implements ParsingLoadable.Parser<HlsPlaylist> {

    /* renamed from: aa */
    public final HlsMasterPlaylist f17606aa;
    @Nullable

    /* renamed from: ba */
    public final HlsMediaPlaylist f17607ba;

    /* renamed from: a */
    public static final Pattern f17580a = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: b */
    public static final Pattern f17581b = Pattern.compile("VIDEO=\"(.+?)\"");

    /* renamed from: c */
    public static final Pattern f17582c = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: d */
    public static final Pattern f17583d = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* renamed from: e */
    public static final Pattern f17584e = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* renamed from: f */
    public static final Pattern f17585f = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: g */
    public static final Pattern f17586g = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* renamed from: h */
    public static final Pattern f17587h = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: i */
    public static final Pattern f17588i = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: j */
    public static final Pattern f17589j = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: k */
    public static final Pattern f17590k = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: l */
    public static final Pattern f17591l = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: m */
    public static final Pattern f17592m = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: n */
    public static final Pattern f17593n = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: o */
    public static final Pattern f17594o = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: p */
    public static final Pattern f17595p = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: q */
    public static final Pattern f17596q = m27399a("CAN-SKIP-DATERANGES");

    /* renamed from: r */
    public static final Pattern f17597r = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: s */
    public static final Pattern f17598s = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: t */
    public static final Pattern f17599t = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: u */
    public static final Pattern f17600u = m27399a("CAN-BLOCK-RELOAD");

    /* renamed from: v */
    public static final Pattern f17601v = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: w */
    public static final Pattern f17602w = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: x */
    public static final Pattern f17603x = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: y */
    public static final Pattern f17604y = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: z */
    public static final Pattern f17605z = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: A */
    public static final Pattern f17554A = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: B */
    public static final Pattern f17555B = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: C */
    public static final Pattern f17556C = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: D */
    public static final Pattern f17557D = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: E */
    public static final Pattern f17558E = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: F */
    public static final Pattern f17559F = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: G */
    public static final Pattern f17560G = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: H */
    public static final Pattern f17561H = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* renamed from: I */
    public static final Pattern f17562I = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: J */
    public static final Pattern f17563J = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: K */
    public static final Pattern f17564K = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: L */
    public static final Pattern f17565L = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: M */
    public static final Pattern f17566M = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: N */
    public static final Pattern f17567N = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: O */
    public static final Pattern f17568O = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: P */
    public static final Pattern f17569P = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* renamed from: Q */
    public static final Pattern f17570Q = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: R */
    public static final Pattern f17571R = m27399a("AUTOSELECT");

    /* renamed from: S */
    public static final Pattern f17572S = m27399a("DEFAULT");

    /* renamed from: T */
    public static final Pattern f17573T = m27399a("FORCED");

    /* renamed from: U */
    public static final Pattern f17574U = m27399a("INDEPENDENT");

    /* renamed from: V */
    public static final Pattern f17575V = m27399a("GAP");

    /* renamed from: W */
    public static final Pattern f17576W = m27399a("PRECISE");

    /* renamed from: X */
    public static final Pattern f17577X = Pattern.compile("VALUE=\"(.+?)\"");

    /* renamed from: Y */
    public static final Pattern f17578Y = Pattern.compile("IMPORT=\"(.+?)\"");

    /* renamed from: Z */
    public static final Pattern f17579Z = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* loaded from: classes.dex */
    public static final class DeltaUpdateException extends IOException {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class LineIterator {

        /* renamed from: a */
        public final BufferedReader f17608a;

        /* renamed from: b */
        public final Queue<String> f17609b;
        @Nullable

        /* renamed from: c */
        public String f17610c;

        public LineIterator(Queue<String> queue, BufferedReader bufferedReader) {
            this.f17609b = queue;
            this.f17608a = bufferedReader;
        }

        /* renamed from: a */
        public boolean m27378a() throws IOException {
            if (this.f17610c != null) {
                return true;
            }
            if (!this.f17609b.isEmpty()) {
                String poll = this.f17609b.poll();
                Assertions.m25717a(poll);
                this.f17610c = poll;
                return true;
            }
            do {
                String readLine = this.f17608a.readLine();
                this.f17610c = readLine;
                if (readLine == null) {
                    return false;
                }
                this.f17610c = this.f17610c.trim();
            } while (this.f17610c.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String m27377b() throws IOException {
            if (m27378a()) {
                String str = this.f17610c;
                this.f17610c = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public HlsPlaylistParser() {
        this(HlsMasterPlaylist.f17488d, null);
    }

    @Nullable
    /* renamed from: b */
    public static HlsMasterPlaylist.Variant m27383b(ArrayList<HlsMasterPlaylist.Variant> arrayList, String str) {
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
    public static HlsMasterPlaylist.Variant m27380c(ArrayList<HlsMasterPlaylist.Variant> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            HlsMasterPlaylist.Variant variant = arrayList.get(i);
            if (str.equals(variant.f17505c)) {
                return variant;
            }
        }
        return null;
    }

    /* renamed from: d */
    public static HlsMediaPlaylist.ServerControl m27379d(String str) {
        double a = m27395a(str, f17595p, -9.223372036854776E18d);
        long j = -9223372036854775807L;
        long j2 = a == -9.223372036854776E18d ? -9223372036854775807L : (long) (a * 1000000.0d);
        boolean a2 = m27390a(str, f17596q, false);
        double a3 = m27395a(str, f17598s, -9.223372036854776E18d);
        long j3 = a3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (a3 * 1000000.0d);
        double a4 = m27395a(str, f17599t, -9.223372036854776E18d);
        if (a4 != -9.223372036854776E18d) {
            j = (long) (a4 * 1000000.0d);
        }
        return new HlsMediaPlaylist.ServerControl(j2, a2, j3, j, m27390a(str, f17600u, false));
    }

    public HlsPlaylistParser(HlsMasterPlaylist hlsMasterPlaylist, @Nullable HlsMediaPlaylist hlsMediaPlaylist) {
        this.f17606aa = hlsMasterPlaylist;
        this.f17607ba = hlsMediaPlaylist;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    /* renamed from: a */
    public HlsPlaylist mo12153a(Uri uri, InputStream inputStream) throws IOException {
        String trim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (m27401a(bufferedReader)) {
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
                                return m27402a(new LineIterator(arrayDeque, bufferedReader), uri.toString());
                            }
                        }
                    } else {
                        Util.m25338a((Closeable) bufferedReader);
                        throw new ParserException("Failed to parse the playlist, could not identify any tags.");
                    }
                }
                arrayDeque.add(trim);
                return m27403a(this.f17606aa, this.f17607ba, new LineIterator(arrayDeque, bufferedReader), uri.toString());
            }
            throw new UnrecognizedInputFormatException("Input does not start with the #EXTM3U header.", uri);
        } finally {
            Util.m25338a((Closeable) bufferedReader);
        }
    }

    /* renamed from: b */
    public static String m27387b(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    /* renamed from: c */
    public static int m27382c(String str) {
        int i = m27390a(str, f17572S, false) ? 1 : 0;
        if (m27390a(str, f17573T, false)) {
            i |= 2;
        }
        return m27390a(str, f17571R, false) ? i | 4 : i;
    }

    /* renamed from: b */
    public static int m27385b(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(m27384b(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: b */
    public static String m27384b(String str, Pattern pattern, Map<String, String> map) throws ParserException {
        String a = m27391a(str, pattern, map);
        if (a != null) {
            return a;
        }
        String pattern2 = pattern.pattern();
        StringBuilder sb = new StringBuilder(String.valueOf(pattern2).length() + 19 + String.valueOf(str).length());
        sb.append("Couldn't match ");
        sb.append(pattern2);
        sb.append(" in ");
        sb.append(str);
        throw new ParserException(sb.toString());
    }

    /* renamed from: c */
    public static long m27381c(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(m27384b(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: b */
    public static String m27386b(String str, Map<String, String> map) {
        Matcher matcher = f17579Z.matcher(str);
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
    public static boolean m27401a(BufferedReader bufferedReader) throws IOException {
        int read = bufferedReader.read();
        if (read == 239) {
            if (!(bufferedReader.read() == 187 && bufferedReader.read() == 191)) {
                return false;
            }
            read = bufferedReader.read();
        }
        int a = m27400a(bufferedReader, true, read);
        for (int i = 0; i < 7; i++) {
            if (a != "#EXTM3U".charAt(i)) {
                return false;
            }
            a = bufferedReader.read();
        }
        return Util.m25269f(m27400a(bufferedReader, false, a));
    }

    /* renamed from: a */
    public static int m27400a(BufferedReader bufferedReader, boolean z, int i) throws IOException {
        while (i != -1 && Character.isWhitespace(i) && (z || !Util.m25269f(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* renamed from: a */
    public static HlsMasterPlaylist m27402a(LineIterator lineIterator, String str) throws IOException {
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
            if (lineIterator.m27378a()) {
                String b = lineIterator.m27377b();
                if (b.startsWith("#EXT")) {
                    arrayList19.add(b);
                }
                boolean startsWith = b.startsWith("#EXT-X-I-FRAME-STREAM-INF");
                boolean z4 = z3;
                if (b.startsWith("#EXT-X-DEFINE")) {
                    hashMap3.put(m27384b(b, f17567N, hashMap3), m27384b(b, f17577X, hashMap3));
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
                        DrmInitData.SchemeData a = m27398a(b, m27392a(b, f17560G, "identity", hashMap3), hashMap3);
                        if (a != null) {
                            arrayList18.add(new DrmInitData(m27387b(m27384b(b, f17559F, hashMap3)), a));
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
                        int b2 = m27385b(b, f17585f);
                        arrayList11 = arrayList18;
                        arrayList10 = arrayList16;
                        int a2 = m27394a(b, f17580a, -1);
                        String a3 = m27391a(b, f17587h, hashMap3);
                        arrayList9 = arrayList19;
                        String a4 = m27391a(b, f17588i, hashMap3);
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
                        String a6 = m27391a(b, f17589j, hashMap3);
                        if (a6 != null) {
                            arrayList6 = arrayList15;
                            f = Float.parseFloat(a6);
                        } else {
                            arrayList6 = arrayList15;
                            f = -1.0f;
                        }
                        String a7 = m27391a(b, f17581b, hashMap3);
                        arrayList5 = arrayList17;
                        String a8 = m27391a(b, f17582c, hashMap3);
                        hashMap = hashMap2;
                        String a9 = m27391a(b, f17583d, hashMap3);
                        String a10 = m27391a(b, f17584e, hashMap3);
                        if (startsWith) {
                            uri2 = UriUtil.m25366b(str5, m27384b(b, f17562I, hashMap3));
                        } else if (lineIterator.m27378a()) {
                            uri2 = UriUtil.m25366b(str5, m27386b(lineIterator.m27377b(), hashMap3));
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
                        ArrayList arrayList29 = (ArrayList) hashMap4.get(variant.f17503a);
                        Assertions.m25717a(arrayList29);
                        arrayList28.add(variant.m27412a(variant.f17504b.m30541a().m30525a(new Metadata(new HlsTrackMetadataEntry(null, null, arrayList29))).m30531a()));
                    }
                    i6++;
                }
                ArrayList arrayList30 = null;
                Format format = null;
                int i7 = 0;
                while (i7 < arrayList21.size()) {
                    ArrayList arrayList31 = arrayList21;
                    String str7 = (String) arrayList31.get(i7);
                    String b3 = m27384b(str7, f17568O, hashMap3);
                    String b4 = m27384b(str7, f17567N, hashMap3);
                    Format.Builder builder = new Format.Builder();
                    StringBuilder sb = new StringBuilder(String.valueOf(b3).length() + 1 + String.valueOf(b4).length());
                    sb.append(b3);
                    sb.append(":");
                    sb.append(b4);
                    Format.Builder e = builder.m30513c(sb.toString()).m30510d(b4).m30516b(str6).m30489n(m27382c(str7)).m30495k(m27397a(str7, hashMap3)).m30507e(m27391a(str7, f17566M, hashMap3));
                    String a11 = m27391a(str7, f17562I, hashMap3);
                    Uri b5 = a11 == null ? uri : UriUtil.m25366b(str, a11);
                    arrayList21 = arrayList31;
                    str6 = str6;
                    Metadata metadata = new Metadata(new HlsTrackMetadataEntry(b3, b4, Collections.emptyList()));
                    String b6 = m27384b(str7, f17564K, hashMap3);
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
                        arrayList4 = arrayList30;
                        arrayList2 = arrayList23;
                        arrayList = arrayList24;
                        HlsMasterPlaylist.Variant c2 = m27380c(arrayList12, b3);
                        if (c2 != null) {
                            Format format2 = c2.f17504b;
                            String b7 = Util.m25295b(format2.f13929i, 2);
                            e.m30522a(b7).m30504f(MimeTypes.m25577c(b7)).m30485p(format2.f13937q).m30506f(format2.f13938r).m30530a(format2.f13939s);
                        }
                        if (b5 != null) {
                            e.m30525a(metadata);
                            arrayList3 = arrayList22;
                            arrayList3.add(new HlsMasterPlaylist.Rendition(b5, e.m30531a(), b3, b4));
                            arrayList30 = arrayList4;
                        }
                        arrayList3 = arrayList22;
                        arrayList30 = arrayList4;
                    } else if (c != 1) {
                        if (c == 2) {
                            HlsMasterPlaylist.Variant b8 = m27383b(arrayList12, b3);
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
                            arrayList4 = arrayList30;
                            arrayList3 = arrayList22;
                            arrayList2 = arrayList23;
                        } else if (c != 3) {
                            arrayList4 = arrayList30;
                            arrayList3 = arrayList22;
                            arrayList2 = arrayList23;
                            arrayList = arrayList24;
                        } else {
                            String b10 = m27384b(str7, f17570Q, hashMap3);
                            if (b10.startsWith("CC")) {
                                i = Integer.parseInt(b10.substring(2));
                                str4 = "application/cea-608";
                            } else {
                                i = Integer.parseInt(b10.substring(7));
                                str4 = "application/cea-708";
                            }
                            if (arrayList30 == null) {
                                arrayList30 = new ArrayList();
                            }
                            e.m30504f(str4).m30529a(i);
                            arrayList30.add(e.m30531a());
                            arrayList3 = arrayList22;
                            arrayList2 = arrayList23;
                            arrayList = arrayList24;
                        }
                        arrayList30 = arrayList4;
                    } else {
                        arrayList = arrayList24;
                        HlsMasterPlaylist.Variant a12 = m27388a(arrayList12, b3);
                        if (a12 != null) {
                            arrayList4 = arrayList30;
                            String b11 = Util.m25295b(a12.f17504b.f13929i, 1);
                            e.m30522a(b11);
                            str2 = MimeTypes.m25577c(b11);
                        } else {
                            arrayList4 = arrayList30;
                            str2 = null;
                        }
                        String a13 = m27391a(str7, f17586g, hashMap3);
                        if (a13 != null) {
                            e.m30515c(Integer.parseInt(Util.m25294b(a13, "/")[0]));
                            if ("audio/eac3".equals(str2) && a13.endsWith("/JOC")) {
                                e.m30522a("ec+3");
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
                                arrayList30 = arrayList4;
                                arrayList3 = arrayList22;
                            }
                        }
                        arrayList3 = arrayList22;
                        arrayList30 = arrayList4;
                    }
                    i7++;
                    arrayList22 = arrayList3;
                    arrayList23 = arrayList2;
                    arrayList24 = arrayList;
                    uri = null;
                }
                ArrayList arrayList32 = arrayList30;
                ArrayList arrayList33 = arrayList22;
                ArrayList arrayList34 = arrayList23;
                ArrayList arrayList35 = arrayList24;
                if (z2) {
                    arrayList32 = Collections.emptyList();
                }
                return new HlsMasterPlaylist(str, arrayList26, arrayList28, arrayList33, arrayList34, arrayList35, arrayList25, format, arrayList32, z5, hashMap3, arrayList27);
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public static HlsMasterPlaylist.Variant m27388a(ArrayList<HlsMasterPlaylist.Variant> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            HlsMasterPlaylist.Variant variant = arrayList.get(i);
            if (str.equals(variant.f17506d)) {
                return variant;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static HlsMediaPlaylist m27403a(HlsMasterPlaylist hlsMasterPlaylist, @Nullable HlsMediaPlaylist hlsMediaPlaylist, LineIterator lineIterator, String str) throws IOException {
        String str2;
        HashMap hashMap;
        HashMap hashMap2;
        ArrayList arrayList;
        String str3;
        String str4;
        long j;
        HashMap hashMap3;
        long j2;
        long j3;
        long j4;
        HashMap hashMap4;
        DrmInitData drmInitData;
        String str5;
        HlsMasterPlaylist hlsMasterPlaylist2 = hlsMasterPlaylist;
        HlsMediaPlaylist hlsMediaPlaylist2 = hlsMediaPlaylist;
        boolean z = hlsMasterPlaylist2.f17553c;
        HashMap hashMap5 = new HashMap();
        HashMap hashMap6 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        HashMap hashMap7 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        HlsMediaPlaylist.ServerControl serverControl = new HlsMediaPlaylist.ServerControl(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        String str6 = "";
        boolean z2 = z;
        HlsMediaPlaylist.ServerControl serverControl2 = serverControl;
        String str7 = str6;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        HlsMediaPlaylist.Part part = null;
        DrmInitData drmInitData2 = null;
        DrmInitData drmInitData3 = null;
        boolean z3 = false;
        boolean z4 = false;
        int i = 0;
        long j13 = -9223372036854775807L;
        int i2 = 1;
        long j14 = -9223372036854775807L;
        long j15 = -9223372036854775807L;
        boolean z5 = false;
        boolean z6 = false;
        int i3 = 0;
        long j16 = -1;
        String str8 = null;
        String str9 = null;
        int i4 = 0;
        boolean z7 = false;
        HlsMediaPlaylist.Segment segment = null;
        ArrayList arrayList5 = arrayList3;
        String str10 = null;
        while (lineIterator.m27378a()) {
            String b = lineIterator.m27377b();
            if (b.startsWith("#EXT")) {
                arrayList4.add(b);
            }
            if (b.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String b2 = m27384b(b, f17594o, hashMap5);
                if ("VOD".equals(b2)) {
                    i = 1;
                } else if ("EVENT".equals(b2)) {
                    i = 2;
                }
            } else if (b.equals("#EXT-X-I-FRAMES-ONLY")) {
                z7 = true;
            } else if (b.startsWith("#EXT-X-START")) {
                j13 = (long) (m27396a(b, f17554A) * 1000000.0d);
                z4 = m27390a(b, f17576W, false);
            } else if (b.startsWith("#EXT-X-SERVER-CONTROL")) {
                serverControl2 = m27379d(b);
            } else if (b.startsWith("#EXT-X-PART-INF")) {
                j15 = (long) (m27396a(b, f17592m) * 1000000.0d);
            } else if (b.startsWith("#EXT-X-MAP")) {
                String b3 = m27384b(b, f17562I, hashMap5);
                String a = m27391a(b, f17556C, hashMap5);
                if (a != null) {
                    String[] a2 = Util.m25330a(a, "@");
                    j16 = Long.parseLong(a2[0]);
                    if (a2.length > 1) {
                        j5 = Long.parseLong(a2[1]);
                    }
                }
                int i5 = (j16 > (-1L) ? 1 : (j16 == (-1L) ? 0 : -1));
                if (i5 == 0) {
                    j5 = 0;
                }
                if (str10 != null) {
                    str2 = str8;
                    if (str2 == null) {
                        throw new ParserException("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                    }
                } else {
                    str2 = str8;
                }
                segment = new HlsMediaPlaylist.Segment(b3, j5, j16, str10, str2);
                if (i5 != 0) {
                    j5 += j16;
                }
                str8 = str2;
                j16 = -1;
            } else {
                String str11 = str8;
                if (b.startsWith("#EXT-X-TARGETDURATION")) {
                    j14 = m27385b(b, f17590k) * 1000000;
                } else if (b.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                    j10 = m27381c(b, f17601v);
                    str8 = str11;
                    j8 = j10;
                } else if (b.startsWith("#EXT-X-VERSION")) {
                    i2 = m27385b(b, f17593n);
                } else {
                    if (b.startsWith("#EXT-X-DEFINE")) {
                        String a3 = m27391a(b, f17578Y, hashMap5);
                        if (a3 != null) {
                            String str12 = hlsMasterPlaylist2.f17497m.get(a3);
                            if (str12 != null) {
                                hashMap5.put(a3, str12);
                            }
                        } else {
                            hashMap5.put(m27384b(b, f17567N, hashMap5), m27384b(b, f17577X, hashMap5));
                        }
                        hashMap = hashMap5;
                        hashMap2 = hashMap6;
                        arrayList = arrayList4;
                        str3 = str6;
                        str4 = str9;
                        j = j10;
                        hashMap3 = hashMap7;
                    } else if (b.startsWith("#EXTINF")) {
                        hashMap6 = hashMap6;
                        str10 = str10;
                        j11 = (long) (m27396a(b, f17602w) * 1000000.0d);
                        str7 = m27392a(b, f17603x, str6, hashMap5);
                    } else {
                        HashMap hashMap8 = hashMap6;
                        String str13 = str10;
                        if (b.startsWith("#EXT-X-SKIP")) {
                            int b4 = m27385b(b, f17597r);
                            Assertions.m25710b(hlsMediaPlaylist2 != null && arrayList2.isEmpty());
                            Util.m25335a(hlsMediaPlaylist);
                            int i6 = (int) (j8 - hlsMediaPlaylist2.f17516k);
                            int i7 = b4 + i6;
                            if (i6 < 0 || i7 > hlsMediaPlaylist2.f17523r.size()) {
                                throw new DeltaUpdateException();
                            }
                            String str14 = str11;
                            long j17 = j9;
                            while (i6 < i7) {
                                HlsMediaPlaylist.Segment segment2 = hlsMediaPlaylist2.f17523r.get(i6);
                                arrayList4 = arrayList4;
                                str6 = str6;
                                if (j8 != hlsMediaPlaylist2.f17516k) {
                                    segment2 = segment2.m27406a(j17, (hlsMediaPlaylist2.f17515j - i3) + segment2.f17538d);
                                }
                                arrayList2.add(segment2);
                                j6 = j17 + segment2.f17537c;
                                long j18 = segment2.f17544j;
                                if (j18 != -1) {
                                    j5 = segment2.f17543i + j18;
                                }
                                int i8 = segment2.f17538d;
                                HlsMediaPlaylist.Segment segment3 = segment2.f17536b;
                                DrmInitData drmInitData4 = segment2.f17540f;
                                String str15 = segment2.f17541g;
                                String str16 = segment2.f17542h;
                                if (str16 == null || !str16.equals(Long.toHexString(j10))) {
                                    str14 = segment2.f17542h;
                                }
                                j10++;
                                i6++;
                                hlsMediaPlaylist2 = hlsMediaPlaylist;
                                i4 = i8;
                                segment = segment3;
                                drmInitData2 = drmInitData4;
                                str13 = str15;
                                j17 = j6;
                            }
                            hlsMasterPlaylist2 = hlsMasterPlaylist;
                            hlsMediaPlaylist2 = hlsMediaPlaylist;
                            j9 = j17;
                            hashMap6 = hashMap8;
                            str10 = str13;
                            str8 = str14;
                        } else {
                            arrayList = arrayList4;
                            str3 = str6;
                            if (b.startsWith("#EXT-X-KEY")) {
                                String b5 = m27384b(b, f17559F, hashMap5);
                                String a4 = m27392a(b, f17560G, "identity", hashMap5);
                                if (NetInfoModule.CONNECTION_TYPE_NONE.equals(b5)) {
                                    treeMap.clear();
                                    str5 = null;
                                } else {
                                    String a5 = m27391a(b, f17563J, hashMap5);
                                    if (!"identity".equals(a4)) {
                                        String str17 = str9;
                                        str9 = str17 == null ? m27387b(b5) : str17;
                                        DrmInitData.SchemeData a6 = m27398a(b, a4, hashMap5);
                                        if (a6 != null) {
                                            treeMap.put(a4, a6);
                                            str5 = a5;
                                        }
                                    } else if ("AES-128".equals(b5)) {
                                        str10 = m27384b(b, f17562I, hashMap5);
                                        str5 = a5;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        hashMap6 = hashMap8;
                                        arrayList4 = arrayList;
                                        str6 = str3;
                                        str8 = str5;
                                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                                    }
                                    str5 = a5;
                                    str10 = null;
                                    hlsMediaPlaylist2 = hlsMediaPlaylist;
                                    hashMap6 = hashMap8;
                                    arrayList4 = arrayList;
                                    str6 = str3;
                                    str8 = str5;
                                    hlsMasterPlaylist2 = hlsMasterPlaylist;
                                }
                                str10 = null;
                                drmInitData2 = null;
                                hlsMediaPlaylist2 = hlsMediaPlaylist;
                                hashMap6 = hashMap8;
                                arrayList4 = arrayList;
                                str6 = str3;
                                str8 = str5;
                                hlsMasterPlaylist2 = hlsMasterPlaylist;
                            } else {
                                str4 = str9;
                                if (b.startsWith("#EXT-X-BYTERANGE")) {
                                    String[] a7 = Util.m25330a(m27384b(b, f17555B, hashMap5), "@");
                                    j16 = Long.parseLong(a7[0]);
                                    if (a7.length > 1) {
                                        j5 = Long.parseLong(a7[1]);
                                    }
                                } else if (b.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                    i3 = Integer.parseInt(b.substring(b.indexOf(58) + 1));
                                    hlsMasterPlaylist2 = hlsMasterPlaylist;
                                    hlsMediaPlaylist2 = hlsMediaPlaylist;
                                    str9 = str4;
                                    hashMap6 = hashMap8;
                                    str10 = str13;
                                    arrayList4 = arrayList;
                                    str6 = str3;
                                    z6 = true;
                                } else if (b.equals("#EXT-X-DISCONTINUITY")) {
                                    i4++;
                                } else {
                                    if (b.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                        if (j7 == 0) {
                                            j7 = C2980C.m30775a(Util.m25265h(b.substring(b.indexOf(58) + 1))) - j9;
                                        }
                                    } else if (b.equals("#EXT-X-GAP")) {
                                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        str9 = str4;
                                        hashMap6 = hashMap8;
                                        str10 = str13;
                                        arrayList4 = arrayList;
                                        str6 = str3;
                                        z3 = true;
                                    } else if (b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        str9 = str4;
                                        hashMap6 = hashMap8;
                                        str10 = str13;
                                        arrayList4 = arrayList;
                                        str6 = str3;
                                        z2 = true;
                                    } else if (b.equals("#EXT-X-ENDLIST")) {
                                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        str9 = str4;
                                        hashMap6 = hashMap8;
                                        str10 = str13;
                                        arrayList4 = arrayList;
                                        str6 = str3;
                                        z5 = true;
                                    } else if (b.startsWith("#EXT-X-RENDITION-REPORT")) {
                                        long a8 = m27393a(b, f17604y, (j8 + arrayList2.size()) - (arrayList5.isEmpty() ? 1L : 0L));
                                        int a9 = m27394a(b, f17605z, j15 != -9223372036854775807L ? (arrayList5.isEmpty() ? ((HlsMediaPlaylist.Segment) Iterables.m18298b(arrayList2)).f17534m : arrayList5).size() - 1 : -1);
                                        Uri parse = Uri.parse(UriUtil.m25368a(str, m27384b(b, f17562I, hashMap5)));
                                        hashMap7.put(parse, new HlsMediaPlaylist.RenditionReport(parse, a8, a9));
                                    } else if (!b.startsWith("#EXT-X-PRELOAD-HINT")) {
                                        j = j10;
                                        str10 = str13;
                                        if (b.startsWith("#EXT-X-PART")) {
                                            String a10 = m27404a(j, str10, str11);
                                            String b6 = m27384b(b, f17562I, hashMap5);
                                            long a11 = (long) (m27396a(b, f17591l) * 1000000.0d);
                                            hashMap7 = hashMap7;
                                            boolean a12 = m27390a(b, f17574U, false) | (z2 && arrayList5.isEmpty());
                                            boolean a13 = m27390a(b, f17575V, false);
                                            String a14 = m27391a(b, f17556C, hashMap5);
                                            if (a14 != null) {
                                                String[] a15 = Util.m25330a(a14, "@");
                                                j2 = Long.parseLong(a15[0]);
                                                if (a15.length > 1) {
                                                    j12 = Long.parseLong(a15[1]);
                                                }
                                                j3 = -1;
                                            } else {
                                                j3 = -1;
                                                j2 = -1;
                                            }
                                            int i9 = (j2 > j3 ? 1 : (j2 == j3 ? 0 : -1));
                                            if (i9 == 0) {
                                                j12 = 0;
                                            }
                                            if (drmInitData2 == null && !treeMap.isEmpty()) {
                                                DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                DrmInitData drmInitData5 = new DrmInitData(str4, schemeDataArr);
                                                if (drmInitData3 == null) {
                                                    drmInitData3 = m27389a(str4, schemeDataArr);
                                                }
                                                drmInitData2 = drmInitData5;
                                            }
                                            arrayList5.add(new HlsMediaPlaylist.Part(b6, segment, a11, i4, j6, drmInitData2, str10, a10, j12, j2, a13, a12, false));
                                            j6 += a11;
                                            if (i9 != 0) {
                                                j12 += j2;
                                            }
                                            hlsMasterPlaylist2 = hlsMasterPlaylist;
                                            hlsMediaPlaylist2 = hlsMediaPlaylist;
                                            j10 = j;
                                            arrayList4 = arrayList;
                                            str6 = str3;
                                            str9 = str4;
                                            hashMap6 = hashMap8;
                                        } else {
                                            hashMap3 = hashMap7;
                                            if (!b.startsWith("#")) {
                                                String a16 = m27404a(j, str10, str11);
                                                j10 = j + 1;
                                                String b7 = m27386b(b, hashMap5);
                                                hashMap2 = hashMap8;
                                                HlsMediaPlaylist.Segment segment4 = (HlsMediaPlaylist.Segment) hashMap2.get(b7);
                                                int i10 = (j16 > (-1L) ? 1 : (j16 == (-1L) ? 0 : -1));
                                                if (i10 == 0) {
                                                    j4 = 0;
                                                } else {
                                                    if (z7 && segment == null && segment4 == null) {
                                                        segment4 = new HlsMediaPlaylist.Segment(b7, 0L, j5, null, null);
                                                        hashMap2.put(b7, segment4);
                                                    }
                                                    j4 = j5;
                                                }
                                                if (drmInitData2 != null || treeMap.isEmpty()) {
                                                    hashMap4 = hashMap5;
                                                    drmInitData = drmInitData2;
                                                } else {
                                                    hashMap4 = hashMap5;
                                                    DrmInitData.SchemeData[] schemeDataArr2 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                    drmInitData = new DrmInitData(str4, schemeDataArr2);
                                                    if (drmInitData3 == null) {
                                                        drmInitData3 = m27389a(str4, schemeDataArr2);
                                                    }
                                                }
                                                drmInitData3 = drmInitData3;
                                                arrayList2.add(new HlsMediaPlaylist.Segment(b7, segment != null ? segment : segment4, str7, j11, i4, j9, drmInitData, str10, a16, j4, j16, z3, arrayList5));
                                                j6 = j9 + j11;
                                                arrayList5 = new ArrayList();
                                                if (i10 != 0) {
                                                    j4 += j16;
                                                }
                                                j5 = j4;
                                                hlsMasterPlaylist2 = hlsMasterPlaylist;
                                                hlsMediaPlaylist2 = hlsMediaPlaylist;
                                                str8 = str11;
                                                drmInitData2 = drmInitData;
                                                j11 = 0;
                                                j9 = j6;
                                                hashMap5 = hashMap4;
                                                hashMap7 = hashMap3;
                                                arrayList4 = arrayList;
                                                str6 = str3;
                                                str7 = str6;
                                                z3 = false;
                                                j16 = -1;
                                                str9 = str4;
                                                hashMap6 = hashMap2;
                                            } else {
                                                hashMap = hashMap5;
                                                hashMap2 = hashMap8;
                                            }
                                        }
                                    } else if (part == null && "PART".equals(m27384b(b, f17565L, hashMap5))) {
                                        String b8 = m27384b(b, f17562I, hashMap5);
                                        long a17 = m27393a(b, f17557D, -1L);
                                        long a18 = m27393a(b, f17558E, -1L);
                                        long j19 = j10;
                                        str10 = str13;
                                        String a19 = m27404a(j19, str10, str11);
                                        if (drmInitData2 == null && !treeMap.isEmpty()) {
                                            DrmInitData.SchemeData[] schemeDataArr3 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                            DrmInitData drmInitData6 = new DrmInitData(str4, schemeDataArr3);
                                            if (drmInitData3 == null) {
                                                drmInitData3 = m27389a(str4, schemeDataArr3);
                                            }
                                            drmInitData2 = drmInitData6;
                                        }
                                        int i11 = (a17 > (-1L) ? 1 : (a17 == (-1L) ? 0 : -1));
                                        if (i11 == 0 || a18 != -1) {
                                            part = new HlsMediaPlaylist.Part(b8, segment, 0L, i4, j6, drmInitData2, str10, a19, i11 != 0 ? a17 : 0L, a18, false, false, true);
                                        }
                                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        str9 = str4;
                                        j10 = j19;
                                        hashMap6 = hashMap8;
                                        arrayList4 = arrayList;
                                        str6 = str3;
                                    }
                                    hashMap = hashMap5;
                                    hashMap3 = hashMap7;
                                    hashMap2 = hashMap8;
                                    j = j10;
                                    str10 = str13;
                                }
                                hlsMasterPlaylist2 = hlsMasterPlaylist;
                                hlsMediaPlaylist2 = hlsMediaPlaylist;
                                str9 = str4;
                                hashMap6 = hashMap8;
                                str10 = str13;
                                arrayList4 = arrayList;
                                str6 = str3;
                            }
                        }
                    }
                    hlsMasterPlaylist2 = hlsMasterPlaylist;
                    hlsMediaPlaylist2 = hlsMediaPlaylist;
                    j10 = j;
                    str8 = str11;
                    hashMap5 = hashMap;
                    hashMap7 = hashMap3;
                    arrayList4 = arrayList;
                    str6 = str3;
                    str9 = str4;
                    hashMap6 = hashMap2;
                }
                str8 = str11;
            }
        }
        ArrayList arrayList6 = arrayList4;
        HashMap hashMap9 = hashMap7;
        if (part != null) {
            arrayList5.add(part);
        }
        return new HlsMediaPlaylist(i, str, arrayList6, j13, z4, j7, z6, i3, j8, i2, j14, j15, z2, z5, j7 != 0, drmInitData3, arrayList2, arrayList5, serverControl2, hashMap9);
    }

    /* renamed from: a */
    public static DrmInitData m27389a(@Nullable String str, DrmInitData.SchemeData[] schemeDataArr) {
        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
        for (int i = 0; i < schemeDataArr.length; i++) {
            schemeDataArr2[i] = schemeDataArr[i].m29484a((byte[]) null);
        }
        return new DrmInitData(str, schemeDataArr2);
    }

    @Nullable
    /* renamed from: a */
    public static String m27404a(long j, @Nullable String str, @Nullable String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j);
    }

    /* renamed from: a */
    public static int m27397a(String str, Map<String, String> map) {
        String a = m27391a(str, f17569P, map);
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
    public static DrmInitData.SchemeData m27398a(String str, String str2, Map<String, String> map) throws ParserException {
        String a = m27392a(str, f17561H, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String b = m27384b(str, f17562I, map);
            return new DrmInitData.SchemeData(C2980C.f13731d, "video/mp4", Base64.decode(b.substring(b.indexOf(44)), 0));
        } else if ("com.widevine".equals(str2)) {
            return new DrmInitData.SchemeData(C2980C.f13731d, "hls", Util.m25278c(str));
        } else {
            if (!"com.microsoft.playready".equals(str2) || !"1".equals(a)) {
                return null;
            }
            String b2 = m27384b(str, f17562I, map);
            return new DrmInitData.SchemeData(C2980C.f13732e, "video/mp4", PsshAtomUtil.m29003a(C2980C.f13732e, Base64.decode(b2.substring(b2.indexOf(44)), 0)));
        }
    }

    /* renamed from: a */
    public static int m27394a(String str, Pattern pattern, int i) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return i;
        }
        String group = matcher.group(1);
        Assertions.m25717a(group);
        return Integer.parseInt(group);
    }

    /* renamed from: a */
    public static long m27393a(String str, Pattern pattern, long j) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return j;
        }
        String group = matcher.group(1);
        Assertions.m25717a(group);
        return Long.parseLong(group);
    }

    /* renamed from: a */
    public static double m27396a(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(m27384b(str, pattern, Collections.emptyMap()));
    }

    @Nullable
    /* renamed from: a */
    public static String m27391a(String str, Pattern pattern, Map<String, String> map) {
        return m27392a(str, pattern, (String) null, map);
    }

    /* renamed from: a */
    public static String m27392a(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            String group = matcher.group(1);
            Assertions.m25717a(group);
            str2 = group;
        }
        return (map.isEmpty() || str2 == null) ? str2 : m27386b(str2, map);
    }

    /* renamed from: a */
    public static double m27395a(String str, Pattern pattern, double d) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return d;
        }
        String group = matcher.group(1);
        Assertions.m25717a(group);
        return Double.parseDouble(group);
    }

    /* renamed from: a */
    public static boolean m27390a(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z;
    }

    /* renamed from: a */
    public static Pattern m27399a(String str) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 9);
        sb.append(str);
        sb.append("=(");
        sb.append("NO");
        sb.append("|");
        sb.append("YES");
        sb.append(")");
        return Pattern.compile(sb.toString());
    }
}
