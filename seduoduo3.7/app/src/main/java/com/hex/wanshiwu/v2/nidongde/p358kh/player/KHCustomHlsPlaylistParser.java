package com.hex.wanshiwu.v2.nidongde.p358kh.player;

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
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.Iterables;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHKeyUtil;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHM3U8Encrypt;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHPlayerListDecryptUtil;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.shuyu.gsyvideoplayer.utils.NetInfoModule;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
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

/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.player.KHCustomHlsPlaylistParser */
/* loaded from: classes2.dex */
public final class KHCustomHlsPlaylistParser implements ParsingLoadable.Parser<HlsPlaylist> {

    /* renamed from: Z */
    public final HlsMasterPlaylist f30129Z;
    @Nullable

    /* renamed from: aa */
    public final HlsMediaPlaylist f30130aa;

    /* renamed from: ba */
    public String f30131ba;

    /* renamed from: a */
    public static final Pattern f30103a = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: b */
    public static final Pattern f30104b = Pattern.compile("VIDEO=\"(.+?)\"");

    /* renamed from: c */
    public static final Pattern f30105c = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: d */
    public static final Pattern f30106d = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* renamed from: e */
    public static final Pattern f30107e = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* renamed from: f */
    public static final Pattern f30108f = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: g */
    public static final Pattern f30109g = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* renamed from: h */
    public static final Pattern f30110h = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: i */
    public static final Pattern f30111i = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: j */
    public static final Pattern f30112j = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: k */
    public static final Pattern f30113k = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: l */
    public static final Pattern f30114l = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: m */
    public static final Pattern f30115m = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: n */
    public static final Pattern f30116n = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: o */
    public static final Pattern f30117o = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: p */
    public static final Pattern f30118p = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: q */
    public static final Pattern f30119q = m13150a("CAN-SKIP-DATERANGES");

    /* renamed from: r */
    public static final Pattern f30120r = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: s */
    public static final Pattern f30121s = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: t */
    public static final Pattern f30122t = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: u */
    public static final Pattern f30123u = m13150a("CAN-BLOCK-RELOAD");

    /* renamed from: v */
    public static final Pattern f30124v = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: w */
    public static final Pattern f30125w = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: x */
    public static final Pattern f30126x = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: y */
    public static final Pattern f30127y = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: z */
    public static final Pattern f30128z = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: A */
    public static final Pattern f30078A = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: B */
    public static final Pattern f30079B = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: C */
    public static final Pattern f30080C = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: D */
    public static final Pattern f30081D = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: E */
    public static final Pattern f30082E = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: F */
    public static final Pattern f30083F = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: G */
    public static final Pattern f30084G = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: H */
    public static final Pattern f30085H = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* renamed from: I */
    public static final Pattern f30086I = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: J */
    public static final Pattern f30087J = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: K */
    public static final Pattern f30088K = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: L */
    public static final Pattern f30089L = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: M */
    public static final Pattern f30090M = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: N */
    public static final Pattern f30091N = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: O */
    public static final Pattern f30092O = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: P */
    public static final Pattern f30093P = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* renamed from: Q */
    public static final Pattern f30094Q = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: R */
    public static final Pattern f30095R = m13150a("AUTOSELECT");

    /* renamed from: S */
    public static final Pattern f30096S = m13150a("DEFAULT");

    /* renamed from: T */
    public static final Pattern f30097T = m13150a("FORCED");

    /* renamed from: U */
    public static final Pattern f30098U = m13150a("INDEPENDENT");

    /* renamed from: V */
    public static final Pattern f30099V = m13150a("GAP");

    /* renamed from: W */
    public static final Pattern f30100W = Pattern.compile("VALUE=\"(.+?)\"");

    /* renamed from: X */
    public static final Pattern f30101X = Pattern.compile("IMPORT=\"(.+?)\"");

    /* renamed from: Y */
    public static final Pattern f30102Y = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.player.KHCustomHlsPlaylistParser$DeltaUpdateException */
    /* loaded from: classes2.dex */
    public static final class DeltaUpdateException extends IOException {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.player.KHCustomHlsPlaylistParser$LineIterator */
    /* loaded from: classes2.dex */
    public static class LineIterator {

        /* renamed from: a */
        public final BufferedReader f30132a;

        /* renamed from: b */
        public final Queue<String> f30133b;
        @Nullable

        /* renamed from: c */
        public String f30134c;

        public LineIterator(Queue<String> queue, BufferedReader bufferedReader) {
            this.f30133b = queue;
            this.f30132a = bufferedReader;
        }

        /* renamed from: a */
        public boolean m13129a() throws IOException {
            if (this.f30134c != null) {
                return true;
            }
            if (!this.f30133b.isEmpty()) {
                String poll = this.f30133b.poll();
                Assertions.m25717a(poll);
                this.f30134c = poll;
                return true;
            }
            do {
                String readLine = this.f30132a.readLine();
                this.f30134c = readLine;
                if (readLine == null) {
                    return false;
                }
                this.f30134c = this.f30134c.trim();
            } while (this.f30134c.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String m13128b() throws IOException {
            if (m13129a()) {
                String str = this.f30134c;
                this.f30134c = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public KHCustomHlsPlaylistParser() {
        this(HlsMasterPlaylist.f17488d, null);
    }

    @Nullable
    /* renamed from: b */
    public static HlsMasterPlaylist.Variant m13134b(ArrayList<HlsMasterPlaylist.Variant> arrayList, String str) {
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
    public static HlsMasterPlaylist.Variant m13131c(ArrayList<HlsMasterPlaylist.Variant> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            HlsMasterPlaylist.Variant variant = arrayList.get(i);
            if (str.equals(variant.f17505c)) {
                return variant;
            }
        }
        return null;
    }

    /* renamed from: d */
    public static HlsMediaPlaylist.ServerControl m13130d(String str) {
        double a = m13146a(str, f30118p, -9.223372036854776E18d);
        long j = -9223372036854775807L;
        long j2 = a == -9.223372036854776E18d ? -9223372036854775807L : (long) (a * 1000000.0d);
        boolean a2 = m13141a(str, f30119q, false);
        double a3 = m13146a(str, f30121s, -9.223372036854776E18d);
        long j3 = a3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (a3 * 1000000.0d);
        double a4 = m13146a(str, f30122t, -9.223372036854776E18d);
        if (a4 != -9.223372036854776E18d) {
            j = (long) (a4 * 1000000.0d);
        }
        return new HlsMediaPlaylist.ServerControl(j2, a2, j3, j, m13141a(str, f30123u, false));
    }

    public KHCustomHlsPlaylistParser(HlsMasterPlaylist hlsMasterPlaylist, @Nullable HlsMediaPlaylist hlsMediaPlaylist) {
        this.f30131ba = "";
        this.f30129Z = hlsMasterPlaylist;
        this.f30130aa = hlsMediaPlaylist;
        this.f30131ba = KHKeyUtil.f30147a.m13078c();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    /* renamed from: a */
    public HlsPlaylist mo12153a(Uri uri, InputStream inputStream) throws IOException {
        String trim;
        BufferedReader a = KHPlayerListDecryptUtil.m13061a(inputStream);
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (m13152a(a)) {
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
                                return m13153a(new LineIterator(arrayDeque, a), uri.toString());
                            }
                        }
                    } else {
                        Util.m25338a((Closeable) a);
                        throw new ParserException("Failed to parse the playlist, could not identify any tags.");
                    }
                }
                arrayDeque.add(trim);
                return m13154a(this.f30129Z, this.f30130aa, new LineIterator(arrayDeque, a), uri.toString());
            }
            throw new UnrecognizedInputFormatException("Input does not start with the #EXTM3U header.", uri);
        } finally {
            Util.m25338a((Closeable) a);
        }
    }

    /* renamed from: b */
    public static String m13138b(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    /* renamed from: c */
    public static int m13133c(String str) {
        int i = m13141a(str, f30096S, false) ? 1 : 0;
        if (m13141a(str, f30097T, false)) {
            i |= 2;
        }
        return m13141a(str, f30095R, false) ? i | 4 : i;
    }

    /* renamed from: b */
    public static int m13136b(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(m13135b(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: b */
    public static String m13135b(String str, Pattern pattern, Map<String, String> map) throws ParserException {
        String a = m13142a(str, pattern, map);
        if (a != null) {
            return a;
        }
        throw new ParserException("Couldn't match " + pattern.pattern() + " in " + str);
    }

    /* renamed from: c */
    public static long m13132c(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(m13135b(str, pattern, Collections.emptyMap()));
    }

    /* renamed from: b */
    public static String m13137b(String str, Map<String, String> map) {
        Matcher matcher = f30102Y.matcher(str);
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
    public static boolean m13152a(BufferedReader bufferedReader) throws IOException {
        int read = bufferedReader.read();
        if (read == 239) {
            if (!(bufferedReader.read() == 187 && bufferedReader.read() == 191)) {
                return false;
            }
            read = bufferedReader.read();
        }
        int a = m13151a(bufferedReader, true, read);
        for (int i = 0; i < 7; i++) {
            if (a != "#EXTM3U".charAt(i)) {
                return false;
            }
            a = bufferedReader.read();
        }
        return Util.m25269f(m13151a(bufferedReader, false, a));
    }

    /* renamed from: a */
    public static int m13151a(BufferedReader bufferedReader, boolean z, int i) throws IOException {
        while (i != -1 && Character.isWhitespace(i) && (z || !Util.m25269f(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* renamed from: a */
    public static HlsMasterPlaylist m13153a(LineIterator lineIterator, String str) throws IOException {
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
            if (lineIterator.m13129a()) {
                String b = lineIterator.m13128b();
                if (b.startsWith("#EXT")) {
                    arrayList19.add(b);
                }
                boolean startsWith = b.startsWith("#EXT-X-I-FRAME-STREAM-INF");
                boolean z4 = z3;
                if (b.startsWith("#EXT-X-DEFINE")) {
                    hashMap3.put(m13135b(b, f30091N, hashMap3), m13135b(b, f30100W, hashMap3));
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
                        DrmInitData.SchemeData a = m13149a(b, m13143a(b, f30084G, "identity", hashMap3), hashMap3);
                        if (a != null) {
                            arrayList18.add(new DrmInitData(m13138b(m13135b(b, f30083F, hashMap3)), a));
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
                        int b2 = m13136b(b, f30108f);
                        arrayList11 = arrayList18;
                        arrayList10 = arrayList16;
                        int a2 = m13145a(b, f30103a, -1);
                        String a3 = m13142a(b, f30110h, hashMap3);
                        arrayList9 = arrayList19;
                        String a4 = m13142a(b, f30111i, hashMap3);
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
                        String a6 = m13142a(b, f30112j, hashMap3);
                        if (a6 != null) {
                            arrayList6 = arrayList15;
                            f = Float.parseFloat(a6);
                        } else {
                            arrayList6 = arrayList15;
                            f = -1.0f;
                        }
                        String a7 = m13142a(b, f30104b, hashMap3);
                        arrayList5 = arrayList17;
                        String a8 = m13142a(b, f30105c, hashMap3);
                        hashMap = hashMap2;
                        String a9 = m13142a(b, f30106d, hashMap3);
                        String a10 = m13142a(b, f30107e, hashMap3);
                        if (startsWith) {
                            uri2 = UriUtil.m25366b(str5, m13135b(b, f30086I, hashMap3));
                        } else if (lineIterator.m13129a()) {
                            uri2 = UriUtil.m25366b(str5, m13137b(lineIterator.m13128b(), hashMap3));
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
                    String b3 = m13135b(str7, f30092O, hashMap3);
                    String b4 = m13135b(str7, f30091N, hashMap3);
                    Format.Builder e = new Format.Builder().m30513c(b3 + ":" + b4).m30510d(b4).m30516b(str6).m30489n(m13133c(str7)).m30495k(m13148a(str7, hashMap3)).m30507e(m13142a(str7, f30090M, hashMap3));
                    String a11 = m13142a(str7, f30086I, hashMap3);
                    Uri b5 = a11 == null ? uri : UriUtil.m25366b(str, a11);
                    arrayList21 = arrayList30;
                    str6 = str6;
                    Metadata metadata = new Metadata(new HlsTrackMetadataEntry(b3, b4, Collections.emptyList()));
                    String b6 = m13135b(str7, f30088K, hashMap3);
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
                        HlsMasterPlaylist.Variant c2 = m13131c(arrayList12, b3);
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
                            HlsMasterPlaylist.Variant b8 = m13134b(arrayList12, b3);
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
                            String b10 = m13135b(str7, f30094Q, hashMap3);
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
                        HlsMasterPlaylist.Variant a12 = m13139a(arrayList12, b3);
                        if (a12 != null) {
                            arrayList4 = arrayList29;
                            String b11 = Util.m25295b(a12.f17504b.f13929i, 1);
                            e.m30522a(b11);
                            str2 = MimeTypes.m25577c(b11);
                        } else {
                            arrayList4 = arrayList29;
                            str2 = null;
                        }
                        String a13 = m13142a(str7, f30109g, hashMap3);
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
    public static HlsMasterPlaylist.Variant m13139a(ArrayList<HlsMasterPlaylist.Variant> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            HlsMasterPlaylist.Variant variant = arrayList.get(i);
            if (str.equals(variant.f17506d)) {
                return variant;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11, types: [com.google.android.exoplayer2.drm.DrmInitData] */
    /* JADX WARN: Type inference failed for: r12v26, types: [com.google.android.exoplayer2.drm.DrmInitData] */
    /* JADX WARN: Type inference failed for: r3v72, types: [com.google.android.exoplayer2.drm.DrmInitData] */
    /* renamed from: a */
    public final HlsMediaPlaylist m13154a(HlsMasterPlaylist hlsMasterPlaylist, @Nullable HlsMediaPlaylist hlsMediaPlaylist, LineIterator lineIterator, String str) throws IOException {
        String str2;
        long j;
        long j2;
        HlsMediaPlaylist.Part part;
        String str3;
        HashMap hashMap;
        long j3;
        ArrayList arrayList;
        String str4;
        String str5;
        DrmInitData drmInitData;
        long j4;
        long j5;
        long j6;
        long j7;
        DrmInitData drmInitData2;
        HlsMasterPlaylist hlsMasterPlaylist2 = hlsMasterPlaylist;
        HlsMediaPlaylist hlsMediaPlaylist2 = hlsMediaPlaylist;
        String path = Uri.parse(str).getPath();
        String str6 = "/";
        String substring = path.substring(0, path.lastIndexOf(str6));
        boolean z = hlsMasterPlaylist2.f17553c;
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        HlsMediaPlaylist.ServerControl serverControl = new HlsMediaPlaylist.ServerControl(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        String str7 = "";
        HashMap hashMap5 = hashMap2;
        boolean z2 = z;
        HlsMediaPlaylist.ServerControl serverControl2 = serverControl;
        String str8 = str7;
        long j8 = -9223372036854775807L;
        long j9 = -9223372036854775807L;
        long j10 = -9223372036854775807L;
        HlsMediaPlaylist.Part part2 = null;
        String str9 = null;
        String str10 = null;
        DrmInitData drmInitData3 = null;
        DrmInitData drmInitData4 = null;
        HlsMediaPlaylist.Segment segment = null;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        boolean z3 = false;
        boolean z4 = false;
        int i = 0;
        int i2 = 0;
        int i3 = 1;
        boolean z5 = false;
        long j19 = -1;
        int i4 = 0;
        boolean z6 = false;
        ArrayList arrayList5 = arrayList3;
        String str11 = null;
        while (lineIterator.m13129a()) {
            String b = lineIterator.m13128b();
            String str12 = str6;
            if (b.startsWith("#EXT")) {
                arrayList4.add(b);
            }
            ArrayList arrayList6 = arrayList4;
            if (b.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                HashMap hashMap6 = hashMap5;
                String b2 = m13135b(b, f30117o, hashMap6);
                if ("VOD".equals(b2)) {
                    i2 = 1;
                } else if ("EVENT".equals(b2)) {
                    i2 = 2;
                }
                hashMap5 = hashMap6;
                str6 = str12;
            } else {
                HashMap hashMap7 = hashMap5;
                if (b.equals("#EXT-X-I-FRAMES-ONLY")) {
                    hashMap5 = hashMap7;
                    str6 = str12;
                    arrayList4 = arrayList6;
                    z6 = true;
                } else {
                    if (b.startsWith("#EXT-X-START")) {
                        str2 = substring;
                        j8 = (long) (m13147a(b, f30078A) * 1000000.0d);
                    } else {
                        str2 = substring;
                        if (b.startsWith("#EXT-X-SERVER-CONTROL")) {
                            serverControl2 = m13130d(b);
                        } else if (b.startsWith("#EXT-X-PART-INF")) {
                            j10 = (long) (m13147a(b, f30115m) * 1000000.0d);
                        } else {
                            if (b.startsWith("#EXT-X-MAP")) {
                                String b3 = m13135b(b, f30086I, hashMap7);
                                String a = m13142a(b, f30080C, hashMap7);
                                if (a != null) {
                                    String[] a2 = Util.m25330a(a, "@");
                                    long parseLong = Long.parseLong(a2[0]);
                                    if (a2.length > 1) {
                                        j2 = Long.parseLong(a2[1]);
                                        j = parseLong;
                                    } else {
                                        j = parseLong;
                                        j2 = j11;
                                    }
                                } else {
                                    j2 = j11;
                                    j = j19;
                                }
                                if (str11 == null || str9 != null) {
                                    segment = new HlsMediaPlaylist.Segment(b3, j2, j, str11, str9);
                                    substring = str2;
                                    j11 = 0;
                                    str6 = str12;
                                    j19 = -1;
                                    drmInitData3 = drmInitData3;
                                } else {
                                    throw new ParserException("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                                }
                            } else if (b.startsWith("#EXT-X-TARGETDURATION")) {
                                j9 = m13136b(b, f30113k) * 1000000;
                            } else if (b.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                j16 = m13132c(b, f30124v);
                                substring = str2;
                                j14 = j16;
                                str6 = str12;
                                drmInitData3 = drmInitData3;
                            } else if (b.startsWith("#EXT-X-VERSION")) {
                                i3 = m13136b(b, f30116n);
                            } else {
                                if (b.startsWith("#EXT-X-DEFINE")) {
                                    String a3 = m13142a(b, f30101X, hashMap7);
                                    if (a3 != null) {
                                        String str13 = hlsMasterPlaylist2.f17497m.get(a3);
                                        if (str13 != null) {
                                            hashMap7.put(a3, str13);
                                        }
                                    } else {
                                        hashMap7.put(m13135b(b, f30091N, hashMap7), m13135b(b, f30100W, hashMap7));
                                    }
                                    part = part2;
                                } else if (b.startsWith("#EXTINF")) {
                                    j17 = (long) (m13147a(b, f30125w) * 1000000.0d);
                                    str8 = m13143a(b, f30126x, str7, hashMap7);
                                    hlsMasterPlaylist2 = hlsMasterPlaylist;
                                } else if (b.startsWith("#EXT-X-SKIP")) {
                                    int b4 = m13136b(b, f30120r);
                                    Assertions.m25710b(hlsMediaPlaylist2 != null && arrayList2.isEmpty());
                                    Util.m25335a(hlsMediaPlaylist);
                                    int i5 = (int) (j14 - hlsMediaPlaylist2.f17516k);
                                    int i6 = b4 + i5;
                                    if (i5 < 0 || i6 > hlsMediaPlaylist2.f17523r.size()) {
                                        throw new DeltaUpdateException();
                                    }
                                    str7 = str7;
                                    long j20 = j15;
                                    String str14 = drmInitData3;
                                    while (i5 < i6) {
                                        HlsMediaPlaylist.Segment segment2 = hlsMediaPlaylist2.f17523r.get(i5);
                                        part2 = part2;
                                        String str15 = str9;
                                        if (j14 != hlsMediaPlaylist2.f17516k) {
                                            segment2 = segment2.m27406a(j20, (hlsMediaPlaylist2.f17515j - i) + segment2.f17538d);
                                        }
                                        arrayList2.add(segment2);
                                        j12 = j20 + segment2.f17537c;
                                        long j21 = segment2.f17544j;
                                        if (j21 != -1) {
                                            j11 = segment2.f17543i + j21;
                                        }
                                        int i7 = segment2.f17538d;
                                        HlsMediaPlaylist.Segment segment3 = segment2.f17536b;
                                        ?? r12 = segment2.f17540f;
                                        String str16 = segment2.f17541g;
                                        i6 = i6;
                                        String str17 = segment2.f17542h;
                                        if (str17 == null || !str17.equals(Long.toHexString(j16))) {
                                            str15 = segment2.f17542h;
                                        }
                                        j16++;
                                        i5++;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        i4 = i7;
                                        segment = segment3;
                                        str14 = r12;
                                        str11 = str16;
                                        j20 = j12;
                                        str9 = str15;
                                    }
                                    hlsMasterPlaylist2 = hlsMasterPlaylist;
                                    hlsMediaPlaylist2 = hlsMediaPlaylist;
                                    j15 = j20;
                                    str6 = str12;
                                    substring = str2;
                                    drmInitData3 = str14;
                                } else {
                                    part = part2;
                                    String str18 = str7;
                                    if (b.startsWith("#EXT-X-KEY")) {
                                        String b5 = m13135b(b, f30083F, hashMap7);
                                        String a4 = m13143a(b, f30084G, "identity", hashMap7);
                                        if (NetInfoModule.CONNECTION_TYPE_NONE.equals(b5)) {
                                            treeMap.clear();
                                            str9 = null;
                                            str11 = null;
                                        } else {
                                            String a5 = m13142a(b, f30087J, hashMap7);
                                            if (!"identity".equals(a4)) {
                                                if (str10 == null) {
                                                    str10 = m13138b(b5);
                                                }
                                                DrmInitData.SchemeData a6 = m13149a(b, a4, hashMap7);
                                                if (a6 != null) {
                                                    treeMap.put(a4, a6);
                                                    str9 = a5;
                                                    str11 = null;
                                                }
                                            } else if ("AES-128".equals(b5)) {
                                                str11 = m13135b(b, f30086I, hashMap7);
                                                str9 = a5;
                                                drmInitData = drmInitData3;
                                            }
                                            str9 = a5;
                                            str11 = null;
                                            drmInitData = drmInitData3;
                                        }
                                        drmInitData = str11;
                                    } else if (b.startsWith("#EXT-X-BYTERANGE")) {
                                        String[] a7 = Util.m25330a(m13135b(b, f30079B, hashMap7), "@");
                                        j19 = Long.parseLong(a7[0]);
                                        drmInitData = drmInitData3;
                                        if (a7.length > 1) {
                                            j11 = Long.parseLong(a7[1]);
                                            drmInitData = drmInitData3;
                                        }
                                    } else if (b.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                        i = Integer.parseInt(b.substring(b.indexOf(58) + 1));
                                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        str7 = str18;
                                        substring = str2;
                                        str6 = str12;
                                        part2 = part;
                                        z4 = true;
                                        drmInitData3 = drmInitData3;
                                    } else if (b.equals("#EXT-X-DISCONTINUITY")) {
                                        i4++;
                                        drmInitData = drmInitData3;
                                    } else if (b.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                        if (j13 == 0) {
                                            j13 = C2980C.m30775a(Util.m25265h(b.substring(b.indexOf(58) + 1))) - j15;
                                            drmInitData = drmInitData3;
                                        } else {
                                            str4 = str2;
                                            j3 = j16;
                                            str5 = str12;
                                            str3 = str18;
                                            hashMap = hashMap4;
                                            arrayList = arrayList2;
                                            str6 = str5;
                                            arrayList2 = arrayList;
                                            hashMap5 = hashMap7;
                                            hashMap4 = hashMap;
                                            str7 = str3;
                                            arrayList4 = arrayList6;
                                            part2 = part;
                                            hlsMasterPlaylist2 = hlsMasterPlaylist;
                                            substring = str4;
                                            j16 = j3;
                                            hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        }
                                    } else if (b.equals("#EXT-X-GAP")) {
                                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        str7 = str18;
                                        substring = str2;
                                        str6 = str12;
                                        part2 = part;
                                        z3 = true;
                                        drmInitData3 = drmInitData3;
                                    } else if (b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        str7 = str18;
                                        substring = str2;
                                        str6 = str12;
                                        part2 = part;
                                        z2 = true;
                                        drmInitData3 = drmInitData3;
                                    } else if (b.equals("#EXT-X-ENDLIST")) {
                                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                                        hlsMediaPlaylist2 = hlsMediaPlaylist;
                                        str7 = str18;
                                        substring = str2;
                                        str6 = str12;
                                        part2 = part;
                                        z5 = true;
                                        drmInitData3 = drmInitData3;
                                    } else if (b.startsWith("#EXT-X-RENDITION-REPORT")) {
                                        str7 = str18;
                                        long a8 = m13144a(b, f30127y, (j14 + arrayList2.size()) - (arrayList5.isEmpty() ? 1L : 0L));
                                        int a9 = m13145a(b, f30128z, j10 != -9223372036854775807L ? (arrayList5.isEmpty() ? ((HlsMediaPlaylist.Segment) Iterables.m18298b(arrayList2)).f17534m : arrayList5).size() - 1 : -1);
                                        Uri parse = Uri.parse(UriUtil.m25368a(str, m13135b(b, f30086I, hashMap7)));
                                        hashMap4.put(parse, new HlsMediaPlaylist.RenditionReport(parse, a8, a9));
                                    } else {
                                        str7 = str18;
                                        if (!b.startsWith("#EXT-X-PRELOAD-HINT")) {
                                            long j22 = j16;
                                            if (b.startsWith("#EXT-X-PART")) {
                                                String a10 = m13155a(j22, str11, str9);
                                                String b6 = m13135b(b, f30086I, hashMap7);
                                                hashMap4 = hashMap4;
                                                arrayList2 = arrayList2;
                                                long a11 = (long) (m13147a(b, f30114l) * 1000000.0d);
                                                boolean a12 = m13141a(b, f30098U, false) | (z2 && arrayList5.isEmpty());
                                                boolean a13 = m13141a(b, f30099V, false);
                                                String a14 = m13142a(b, f30080C, hashMap7);
                                                if (a14 != null) {
                                                    String[] a15 = Util.m25330a(a14, "@");
                                                    j4 = Long.parseLong(a15[0]);
                                                    if (a15.length > 1) {
                                                        j18 = Long.parseLong(a15[1]);
                                                    }
                                                    j5 = -1;
                                                } else {
                                                    j5 = -1;
                                                    j4 = -1;
                                                }
                                                int i8 = (j4 > j5 ? 1 : (j4 == j5 ? 0 : -1));
                                                if (i8 == 0) {
                                                    j18 = 0;
                                                }
                                                if (drmInitData3 == null && !treeMap.isEmpty()) {
                                                    DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                    ?? drmInitData5 = new DrmInitData(str10, schemeDataArr);
                                                    if (drmInitData4 == null) {
                                                        drmInitData4 = m13140a(str10, schemeDataArr);
                                                    }
                                                    drmInitData3 = drmInitData5;
                                                }
                                                arrayList5.add(new HlsMediaPlaylist.Part(b6, segment, a11, i4, j12, drmInitData3, str11, a10, j18, j4, a13, a12, false));
                                                j12 += a11;
                                                if (i8 != 0) {
                                                    j18 += j4;
                                                }
                                                substring = str2;
                                                str7 = str7;
                                                str6 = str12;
                                                part2 = part;
                                                j16 = j22;
                                                hashMap5 = hashMap7;
                                                arrayList4 = arrayList6;
                                                hlsMasterPlaylist2 = hlsMasterPlaylist;
                                                hlsMediaPlaylist2 = hlsMediaPlaylist;
                                            } else {
                                                str3 = str7;
                                                hashMap = hashMap4;
                                                arrayList = arrayList2;
                                                if (!b.startsWith("#")) {
                                                    String a16 = m13155a(j22, str11, str9);
                                                    long j23 = j22 + 1;
                                                    String b7 = m13137b(b, hashMap7);
                                                    HlsMediaPlaylist.Segment segment4 = (HlsMediaPlaylist.Segment) hashMap3.get(b7);
                                                    int i9 = (j19 > (-1L) ? 1 : (j19 == (-1L) ? 0 : -1));
                                                    if (i9 == 0) {
                                                        j6 = 0;
                                                    } else {
                                                        if (z6 && segment == null && segment4 == null) {
                                                            segment4 = new HlsMediaPlaylist.Segment(b7, 0L, j11, null, null);
                                                            hashMap3.put(b7, segment4);
                                                        }
                                                        j6 = j11;
                                                    }
                                                    if (drmInitData3 != null || treeMap.isEmpty()) {
                                                        j7 = j23;
                                                        drmInitData2 = drmInitData3;
                                                    } else {
                                                        j7 = j23;
                                                        DrmInitData.SchemeData[] schemeDataArr2 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                        drmInitData2 = new DrmInitData(str10, schemeDataArr2);
                                                        if (drmInitData4 == null) {
                                                            drmInitData4 = m13140a(str10, schemeDataArr2);
                                                        }
                                                    }
                                                    drmInitData4 = drmInitData4;
                                                    arrayList.add(new HlsMediaPlaylist.Segment(KHM3U8Encrypt.m13074a(AppConst.KHConfig.f28801c + str2 + str12 + b7, 2), segment != null ? segment : segment4, str8, j17, i4, j15, drmInitData2, "file://" + this.f30131ba + str11, a16, j6, j19, z3, arrayList5));
                                                    j12 = j15 + j17;
                                                    arrayList5 = new ArrayList();
                                                    if (i9 != 0) {
                                                        j6 += j19;
                                                    }
                                                    j11 = j6;
                                                    str6 = str12;
                                                    drmInitData3 = drmInitData2;
                                                    arrayList2 = arrayList;
                                                    substring = str2;
                                                    j17 = 0;
                                                    j15 = j12;
                                                    j19 = -1;
                                                    hashMap4 = hashMap;
                                                    str7 = str3;
                                                    str8 = str7;
                                                    part2 = part;
                                                    z3 = false;
                                                    hlsMasterPlaylist2 = hlsMasterPlaylist;
                                                    hlsMediaPlaylist2 = hlsMediaPlaylist;
                                                    hashMap5 = hashMap7;
                                                    j16 = j7;
                                                } else {
                                                    j3 = j22;
                                                    str4 = str2;
                                                    str5 = str12;
                                                    str6 = str5;
                                                    arrayList2 = arrayList;
                                                    hashMap5 = hashMap7;
                                                    hashMap4 = hashMap;
                                                    str7 = str3;
                                                    arrayList4 = arrayList6;
                                                    part2 = part;
                                                    hlsMasterPlaylist2 = hlsMasterPlaylist;
                                                    substring = str4;
                                                    j16 = j3;
                                                    hlsMediaPlaylist2 = hlsMediaPlaylist;
                                                }
                                            }
                                        } else if (part == null && "PART".equals(m13135b(b, f30089L, hashMap7))) {
                                            String b8 = m13135b(b, f30086I, hashMap7);
                                            long a17 = m13144a(b, f30081D, -1L);
                                            long a18 = m13144a(b, f30082E, -1L);
                                            long j24 = j16;
                                            String a19 = m13155a(j24, str11, str9);
                                            if (drmInitData3 == null && !treeMap.isEmpty()) {
                                                DrmInitData.SchemeData[] schemeDataArr3 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                ?? drmInitData6 = new DrmInitData(str10, schemeDataArr3);
                                                if (drmInitData4 == null) {
                                                    drmInitData4 = m13140a(str10, schemeDataArr3);
                                                }
                                                drmInitData3 = drmInitData6;
                                            }
                                            int i10 = (a17 > (-1L) ? 1 : (a17 == (-1L) ? 0 : -1));
                                            if (i10 == 0 || a18 != -1) {
                                                part = new HlsMediaPlaylist.Part(b8, segment, 0L, i4, j12, drmInitData3, str11, a19, i10 != 0 ? a17 : 0L, a18, false, false, true);
                                            }
                                            j16 = j24;
                                            substring = str2;
                                            str6 = str12;
                                            part2 = part;
                                            hlsMasterPlaylist2 = hlsMasterPlaylist;
                                            hlsMediaPlaylist2 = hlsMediaPlaylist;
                                            drmInitData3 = drmInitData3;
                                        }
                                    }
                                    hlsMasterPlaylist2 = hlsMasterPlaylist;
                                    hlsMediaPlaylist2 = hlsMediaPlaylist;
                                    str7 = str18;
                                    substring = str2;
                                    str6 = str12;
                                    part2 = part;
                                    drmInitData3 = drmInitData;
                                }
                                arrayList = arrayList2;
                                str4 = str2;
                                j3 = j16;
                                str5 = str12;
                                str3 = str7;
                                hashMap = hashMap4;
                                str6 = str5;
                                arrayList2 = arrayList;
                                hashMap5 = hashMap7;
                                hashMap4 = hashMap;
                                str7 = str3;
                                arrayList4 = arrayList6;
                                part2 = part;
                                hlsMasterPlaylist2 = hlsMasterPlaylist;
                                substring = str4;
                                j16 = j3;
                                hlsMediaPlaylist2 = hlsMediaPlaylist;
                            }
                            hashMap5 = hashMap7;
                        }
                    }
                    substring = str2;
                    str6 = str12;
                    drmInitData3 = drmInitData3;
                    hashMap5 = hashMap7;
                }
            }
            arrayList4 = arrayList6;
        }
        HlsMediaPlaylist.Part part3 = part2;
        ArrayList arrayList7 = arrayList4;
        HashMap hashMap8 = hashMap4;
        ArrayList arrayList8 = arrayList2;
        if (part3 != null) {
            arrayList5.add(part3);
        }
        return new HlsMediaPlaylist(i2, str, arrayList7, j8, false, j13, z4, i, j14, i3, j9, j10, z2, z5, j13 != 0, drmInitData4, arrayList8, arrayList5, serverControl2, hashMap8);
    }

    /* renamed from: a */
    public static DrmInitData m13140a(@Nullable String str, DrmInitData.SchemeData[] schemeDataArr) {
        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
        for (int i = 0; i < schemeDataArr.length; i++) {
            schemeDataArr2[i] = schemeDataArr[i].m29484a((byte[]) null);
        }
        return new DrmInitData(str, schemeDataArr2);
    }

    @Nullable
    /* renamed from: a */
    public static String m13155a(long j, @Nullable String str, @Nullable String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j);
    }

    /* renamed from: a */
    public static int m13148a(String str, Map<String, String> map) {
        String a = m13142a(str, f30093P, map);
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
    public static DrmInitData.SchemeData m13149a(String str, String str2, Map<String, String> map) throws ParserException {
        String a = m13143a(str, f30085H, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String b = m13135b(str, f30086I, map);
            return new DrmInitData.SchemeData(C2980C.f13731d, "video/mp4", Base64.decode(b.substring(b.indexOf(44)), 0));
        } else if ("com.widevine".equals(str2)) {
            return new DrmInitData.SchemeData(C2980C.f13731d, "hls", Util.m25278c(str));
        } else {
            if (!"com.microsoft.playready".equals(str2) || !"1".equals(a)) {
                return null;
            }
            String b2 = m13135b(str, f30086I, map);
            return new DrmInitData.SchemeData(C2980C.f13732e, "video/mp4", PsshAtomUtil.m29003a(C2980C.f13732e, Base64.decode(b2.substring(b2.indexOf(44)), 0)));
        }
    }

    /* renamed from: a */
    public static int m13145a(String str, Pattern pattern, int i) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return i;
        }
        String group = matcher.group(1);
        Assertions.m25717a(group);
        return Integer.parseInt(group);
    }

    /* renamed from: a */
    public static long m13144a(String str, Pattern pattern, long j) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return j;
        }
        String group = matcher.group(1);
        Assertions.m25717a(group);
        return Long.parseLong(group);
    }

    /* renamed from: a */
    public static double m13147a(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(m13135b(str, pattern, Collections.emptyMap()));
    }

    @Nullable
    /* renamed from: a */
    public static String m13142a(String str, Pattern pattern, Map<String, String> map) {
        return m13143a(str, pattern, (String) null, map);
    }

    /* renamed from: a */
    public static String m13143a(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            String group = matcher.group(1);
            Assertions.m25717a(group);
            str2 = group;
        }
        return (map.isEmpty() || str2 == null) ? str2 : m13137b(str2, map);
    }

    /* renamed from: a */
    public static double m13146a(String str, Pattern pattern, double d) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return d;
        }
        String group = matcher.group(1);
        Assertions.m25717a(group);
        return Double.parseDouble(group);
    }

    /* renamed from: a */
    public static boolean m13141a(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z;
    }

    /* renamed from: a */
    public static Pattern m13150a(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }
}
