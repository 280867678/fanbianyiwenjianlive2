package com.google.android.exoplayer2.util;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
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

/* renamed from: com.google.android.exoplayer2.util.i3 */
/* loaded from: classes3.dex */
public class C1486i3 implements ParsingLoadable.Parser<HlsPlaylist> {
    public final HlsMasterPlaylist OooO00o;
    public static final Pattern OooO0O0 = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern OooO0OO = Pattern.compile("VIDEO=\"(.+?)\"");
    public static final Pattern OooO0Oo = Pattern.compile("AUDIO=\"(.+?)\"");
    public static final Pattern OooO0o0 = Pattern.compile("SUBTITLES=\"(.+?)\"");
    public static final Pattern OooO0o = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");
    public static final Pattern OooO0oO = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    public static final Pattern OooO0oo = Pattern.compile("CHANNELS=\"(.+?)\"");
    public static final Pattern OooO = Pattern.compile("CODECS=\"(.+?)\"");
    public static final Pattern OooOO0 = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern OooOO0O = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    public static final Pattern OooOO0o = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern OooOOO0 = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern OooOOO = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern OooOOOO = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern OooOOOo = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern OooOOo0 = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern OooOOo = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern OooOOoo = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern OooOo00 = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern OooOo0 = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern OooOo0O = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    public static final Pattern OooOo0o = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
    public static final Pattern OooOo = Pattern.compile("URI=\"(.+?)\"");
    public static final Pattern OooOoO0 = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern OooOoO = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern OooOoOO = Pattern.compile("LANGUAGE=\"(.+?)\"");
    public static final Pattern OooOoo0 = Pattern.compile("NAME=\"(.+?)\"");
    public static final Pattern OooOoo = Pattern.compile("GROUP-ID=\"(.+?)\"");
    public static final Pattern OooOooO = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
    public static final Pattern OooOooo = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern Oooo000 = OooO0O0("AUTOSELECT");
    public static final Pattern Oooo00O = OooO0O0("DEFAULT");
    public static final Pattern Oooo00o = OooO0O0("FORCED");
    public static final Pattern Oooo0 = Pattern.compile("VALUE=\"(.+?)\"");
    public static final Pattern Oooo0O0 = Pattern.compile("IMPORT=\"(.+?)\"");
    public static final Pattern Oooo0OO = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* renamed from: com.google.android.exoplayer2.util.i3$OooO00o */
    /* loaded from: classes3.dex */
    public static class OooO00o {
        public final BufferedReader OooO00o;
        public final Queue<String> OooO0O0;
        @Nullable
        public String OooO0OO;

        public OooO00o(Queue<String> queue, BufferedReader bufferedReader) {
            this.OooO0O0 = queue;
            this.OooO00o = bufferedReader;
        }

        public boolean OooO00o() throws IOException {
            String trim;
            if (this.OooO0OO != null) {
                return true;
            }
            if (!this.OooO0O0.isEmpty()) {
                this.OooO0OO = (String) Assertions.checkNotNull(this.OooO0O0.poll());
                return true;
            }
            do {
                String readLine = this.OooO00o.readLine();
                this.OooO0OO = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.OooO0OO = trim;
            } while (trim.isEmpty());
            return true;
        }

        public String OooO0O0() throws IOException {
            if (OooO00o()) {
                String str = this.OooO0OO;
                this.OooO0OO = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public C1486i3() {
        this(HlsMasterPlaylist.EMPTY);
    }

    public static String OooO(String str) {
        return (HlsPlaylistParser.METHOD_SAMPLE_AES_CENC.equals(str) || HlsPlaylistParser.METHOD_SAMPLE_AES_CTR.equals(str)) ? "cenc" : C1080C.CENC_TYPE_cbcs;
    }

    public static boolean OooO00o(BufferedReader bufferedReader) throws IOException {
        int read = bufferedReader.read();
        if (read == 239) {
            if (!(bufferedReader.read() == 187 && bufferedReader.read() == 191)) {
                return false;
            }
            read = bufferedReader.read();
        }
        int OooOo0O2 = OooOo0O(bufferedReader, true, read);
        for (int i = 0; i < 7; i++) {
            if (OooOo0O2 != HlsPlaylistParser.PLAYLIST_HEADER.charAt(i)) {
                return false;
            }
            OooOo0O2 = bufferedReader.read();
        }
        return Util.isLinebreak(OooOo0O(bufferedReader, false, OooOo0O2));
    }

    public static Pattern OooO0O0(String str) {
        return Pattern.compile(str + "=(" + HlsPlaylistParser.BOOLEAN_FALSE + "|" + HlsPlaylistParser.BOOLEAN_TRUE + ")");
    }

    @Nullable
    public static HlsMasterPlaylist.Variant OooO0OO(ArrayList<HlsMasterPlaylist.Variant> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            HlsMasterPlaylist.Variant variant = arrayList.get(i);
            if (str.equals(variant.audioGroupId)) {
                return variant;
            }
        }
        return null;
    }

    @Nullable
    public static HlsMasterPlaylist.Variant OooO0Oo(ArrayList<HlsMasterPlaylist.Variant> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            HlsMasterPlaylist.Variant variant = arrayList.get(i);
            if (str.equals(variant.videoGroupId)) {
                return variant;
            }
        }
        return null;
    }

    public static double OooO0oO(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(OooOo00(str, pattern, Collections.emptyMap()));
    }

    @Nullable
    public static DrmInitData.SchemeData OooO0oo(String str, String str2, Map<String, String> map) throws ParserException {
        String OooOOOo2 = OooOOOo(str, OooOo0o, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String OooOo002 = OooOo00(str, OooOo, map);
            return new DrmInitData.SchemeData(C1080C.WIDEVINE_UUID, MimeTypes.VIDEO_MP4, Base64.decode(OooOo002.substring(OooOo002.indexOf(44)), 0));
        } else if (HlsPlaylistParser.KEYFORMAT_WIDEVINE_PSSH_JSON.equals(str2)) {
            return new DrmInitData.SchemeData(C1080C.WIDEVINE_UUID, DownloadRequest.TYPE_HLS, Util.getUtf8Bytes(str));
        } else {
            if (!HlsPlaylistParser.KEYFORMAT_PLAYREADY.equals(str2) || !"1".equals(OooOOOo2)) {
                return null;
            }
            String OooOo003 = OooOo00(str, OooOo, map);
            return new DrmInitData.SchemeData(C1080C.PLAYREADY_UUID, MimeTypes.VIDEO_MP4, PsshAtomUtil.buildPsshAtom(C1080C.PLAYREADY_UUID, Base64.decode(OooOo003.substring(OooOo003.indexOf(44)), 0)));
        }
    }

    public static int OooOO0(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(OooOo00(str, pattern, Collections.emptyMap()));
    }

    public static long OooOO0O(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(OooOo00(str, pattern, Collections.emptyMap()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static HlsMasterPlaylist OooOO0o(OooO00o oooO00o, String str) throws IOException {
        char c;
        float f;
        int i;
        int i2;
        String str2;
        int i3;
        String str3;
        String str4;
        int i4;
        HashSet hashSet;
        HashMap hashMap;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean z;
        int i5;
        int i6;
        String str5 = str;
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        boolean z2 = false;
        boolean z3 = false;
        while (oooO00o.OooO00o()) {
            String OooO0O02 = oooO00o.OooO0O0();
            if (OooO0O02.startsWith(HlsPlaylistParser.TAG_PREFIX)) {
                arrayList11.add(OooO0O02);
            }
            if (OooO0O02.startsWith(HlsPlaylistParser.TAG_DEFINE)) {
                hashMap3.put(OooOo00(OooO0O02, OooOoo0, hashMap3), OooOo00(OooO0O02, Oooo0, hashMap3));
            } else if (OooO0O02.equals(HlsPlaylistParser.TAG_INDEPENDENT_SEGMENTS)) {
                z2 = true;
            } else if (OooO0O02.startsWith(HlsPlaylistParser.TAG_MEDIA)) {
                arrayList9.add(OooO0O02);
            } else {
                if (OooO0O02.startsWith(HlsPlaylistParser.TAG_SESSION_KEY)) {
                    DrmInitData.SchemeData OooO0oo2 = OooO0oo(OooO0O02, OooOOOo(OooO0O02, OooOo0O, HlsPlaylistParser.KEYFORMAT_IDENTITY, hashMap3), hashMap3);
                    if (OooO0oo2 != null) {
                        arrayList3 = arrayList8;
                        z = z2;
                        arrayList10.add(new DrmInitData(OooO(OooOo00(OooO0O02, OooOo0, hashMap3)), OooO0oo2));
                    } else {
                        arrayList3 = arrayList8;
                        z = z2;
                    }
                } else {
                    arrayList3 = arrayList8;
                    z = z2;
                    if (OooO0O02.startsWith(HlsPlaylistParser.TAG_STREAM_INF)) {
                        z3 |= OooO0O02.contains(HlsPlaylistParser.ATTR_CLOSED_CAPTIONS_NONE);
                        int OooOO02 = OooOO0(OooO0O02, OooO0oO);
                        OooOOOO(OooO0O02, OooO0O0, -1);
                        String OooOOo02 = OooOOo0(OooO0O02, OooO, hashMap3);
                        String OooOOo03 = OooOOo0(OooO0O02, OooOO0, hashMap3);
                        if (OooOOo03 != null) {
                            String[] split = OooOOo03.split("x");
                            int parseInt = Integer.parseInt(split[0]);
                            int parseInt2 = Integer.parseInt(split[1]);
                            if (parseInt <= 0 || parseInt2 <= 0) {
                                parseInt2 = -1;
                                parseInt = -1;
                            }
                            i5 = parseInt2;
                            i6 = parseInt;
                        } else {
                            i6 = -1;
                            i5 = -1;
                        }
                        String OooOOo04 = OooOOo0(OooO0O02, OooOO0O, hashMap3);
                        float parseFloat = OooOOo04 != null ? Float.parseFloat(OooOOo04) : -1.0f;
                        String OooOOo05 = OooOOo0(OooO0O02, OooO0OO, hashMap3);
                        String OooOOo06 = OooOOo0(OooO0O02, OooO0Oo, hashMap3);
                        String OooOOo07 = OooOOo0(OooO0O02, OooO0o0, hashMap3);
                        String OooOOo08 = OooOOo0(OooO0O02, OooO0o, hashMap3);
                        if (oooO00o.OooO00o()) {
                            Uri resolveToUri = UriUtil.resolveToUri(str5, OooOo0(oooO00o.OooO0O0(), hashMap3));
                            arrayList2 = arrayList10;
                            arrayList4.add(new HlsMasterPlaylist.Variant(resolveToUri, Format.createVideoContainerFormat(Integer.toString(arrayList4.size()), null, MimeTypes.APPLICATION_M3U8, null, OooOOo02, null, OooOO02, i6, i5, parseFloat, null, 0, 0), OooOOo05, OooOOo06, OooOOo07, OooOOo08));
                            ArrayList arrayList12 = (ArrayList) hashMap2.get(resolveToUri);
                            if (arrayList12 == null) {
                                arrayList12 = new ArrayList();
                                hashMap2.put(resolveToUri, arrayList12);
                            }
                            arrayList = arrayList11;
                            arrayList12.add(new HlsTrackMetadataEntry.VariantInfo(OooOO02, OooOOo05, OooOOo06, OooOOo07, OooOOo08));
                            z2 = z;
                            arrayList8 = arrayList3;
                            arrayList10 = arrayList2;
                            arrayList11 = arrayList;
                        } else {
                            throw new ParserException("#EXT-X-STREAM-INF tag must be followed by another line");
                        }
                    }
                }
                arrayList = arrayList11;
                arrayList2 = arrayList10;
                z2 = z;
                arrayList8 = arrayList3;
                arrayList10 = arrayList2;
                arrayList11 = arrayList;
            }
            arrayList3 = arrayList8;
            arrayList = arrayList11;
            arrayList2 = arrayList10;
            z = z2;
            z2 = z;
            arrayList8 = arrayList3;
            arrayList10 = arrayList2;
            arrayList11 = arrayList;
        }
        ArrayList arrayList13 = arrayList8;
        ArrayList arrayList14 = arrayList11;
        ArrayList arrayList15 = arrayList10;
        boolean z4 = z2;
        ArrayList arrayList16 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        int i7 = 0;
        while (i7 < arrayList4.size()) {
            HlsMasterPlaylist.Variant variant = (HlsMasterPlaylist.Variant) arrayList4.get(i7);
            if (hashSet2.add(variant.url)) {
                Assertions.checkState(variant.format.metadata == null);
                hashMap = hashMap2;
                hashSet = hashSet2;
                arrayList16.add(variant.copyWithFormat(variant.format.copyWithMetadata(new Metadata(new HlsTrackMetadataEntry(null, null, (List) Assertions.checkNotNull(hashMap2.get(variant.url)))))));
            } else {
                hashMap = hashMap2;
                hashSet = hashSet2;
            }
            i7++;
            hashSet2 = hashSet;
            hashMap2 = hashMap;
        }
        List list = null;
        Format format = null;
        int i8 = 0;
        while (i8 < arrayList9.size()) {
            String str6 = (String) arrayList9.get(i8);
            String OooOo002 = OooOo00(str6, OooOoo, hashMap3);
            String OooOo003 = OooOo00(str6, OooOoo0, hashMap3);
            String OooOOo09 = OooOOo0(str6, OooOo, hashMap3);
            Uri resolveToUri2 = OooOOo09 == null ? null : UriUtil.resolveToUri(str5, OooOOo09);
            String OooOOo010 = OooOOo0(str6, OooOoOO, hashMap3);
            int OooOOoo2 = OooOOoo(str6);
            int OooOOo2 = OooOOo(str6, hashMap3);
            arrayList9 = arrayList9;
            StringBuilder sb = new StringBuilder();
            sb.append(OooOo002);
            Format format2 = format;
            sb.append(":");
            sb.append(OooOo003);
            String sb2 = sb.toString();
            arrayList16 = arrayList16;
            z3 = z3;
            Metadata metadata = new Metadata(new HlsTrackMetadataEntry(OooOo002, OooOo003, Collections.emptyList()));
            String OooOo004 = OooOo00(str6, OooOoO, hashMap3);
            switch (OooOo004.hashCode()) {
                case -959297733:
                    if (OooOo004.equals(HlsPlaylistParser.TYPE_SUBTITLES)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -333210994:
                    if (OooOo004.equals(HlsPlaylistParser.TYPE_CLOSED_CAPTIONS)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 62628790:
                    if (OooOo004.equals(HlsPlaylistParser.TYPE_AUDIO)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 81665115:
                    if (OooOo004.equals(HlsPlaylistParser.TYPE_VIDEO)) {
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
                HlsMasterPlaylist.Variant OooO0Oo2 = OooO0Oo(arrayList4, OooOo002);
                if (OooO0Oo2 != null) {
                    Format format3 = OooO0Oo2.format;
                    str2 = Util.getCodecsOfType(format3.codecs, 2);
                    int i9 = format3.width;
                    int i10 = format3.height;
                    f = format3.frameRate;
                    i2 = i9;
                    i = i10;
                } else {
                    str2 = null;
                    i2 = -1;
                    i = -1;
                    f = -1.0f;
                }
                Format copyWithMetadata = Format.createVideoContainerFormat(sb2, OooOo003, MimeTypes.APPLICATION_M3U8, str2 != null ? MimeTypes.getMediaMimeType(str2) : null, str2, null, -1, i2, i, f, null, OooOOoo2, OooOOo2).copyWithMetadata(metadata);
                if (resolveToUri2 != null) {
                    arrayList5.add(new HlsMasterPlaylist.Rendition(resolveToUri2, copyWithMetadata, OooOo002, OooOo003));
                }
            } else if (c == 1) {
                HlsMasterPlaylist.Variant OooO0OO2 = OooO0OO(arrayList4, OooOo002);
                String codecsOfType = OooO0OO2 != null ? Util.getCodecsOfType(OooO0OO2.format.codecs, 1) : null;
                String mediaMimeType = codecsOfType != null ? MimeTypes.getMediaMimeType(codecsOfType) : null;
                String OooOOo011 = OooOOo0(str6, OooO0oo, hashMap3);
                if (OooOOo011 != null) {
                    i3 = Integer.parseInt(Util.splitAtFirst(OooOOo011, "/")[0]);
                    if (MimeTypes.AUDIO_E_AC3.equals(mediaMimeType) && OooOOo011.endsWith("/JOC")) {
                        mediaMimeType = MimeTypes.AUDIO_E_AC3_JOC;
                    }
                    str3 = mediaMimeType;
                } else {
                    str3 = mediaMimeType;
                    i3 = -1;
                }
                Format createAudioContainerFormat = Format.createAudioContainerFormat(sb2, OooOo003, MimeTypes.APPLICATION_M3U8, str3, codecsOfType, null, -1, i3, -1, null, OooOOoo2, OooOOo2, OooOOo010);
                if (resolveToUri2 == null) {
                    format = createAudioContainerFormat;
                    i8++;
                    str5 = str;
                } else {
                    arrayList6.add(new HlsMasterPlaylist.Rendition(resolveToUri2, createAudioContainerFormat.copyWithMetadata(metadata), OooOo002, OooOo003));
                }
            } else if (c == 2) {
                arrayList7.add(new HlsMasterPlaylist.Rendition(resolveToUri2, Format.createTextContainerFormat(sb2, OooOo003, MimeTypes.APPLICATION_M3U8, MimeTypes.TEXT_VTT, null, -1, OooOOoo2, OooOOo2, OooOOo010).copyWithMetadata(metadata), OooOo002, OooOo003));
            } else if (c == 3) {
                String OooOo005 = OooOo00(str6, OooOooo, hashMap3);
                if (OooOo005.startsWith("CC")) {
                    i4 = Integer.parseInt(OooOo005.substring(2));
                    str4 = MimeTypes.APPLICATION_CEA608;
                } else {
                    i4 = Integer.parseInt(OooOo005.substring(7));
                    str4 = MimeTypes.APPLICATION_CEA708;
                }
                int i11 = i4;
                String str7 = str4;
                if (list == null) {
                    list = new ArrayList();
                }
                list.add(Format.createTextContainerFormat(sb2, OooOo003, null, str7, null, -1, OooOOoo2, OooOOo2, OooOOo010, i11));
                format = format2;
                i8++;
                str5 = str;
            }
            format = format2;
            i8++;
            str5 = str;
        }
        ArrayList arrayList17 = arrayList16;
        Format format4 = format;
        if (z3) {
            list = Collections.emptyList();
        }
        return new HlsMasterPlaylist(str, arrayList14, arrayList17, arrayList5, arrayList6, arrayList7, arrayList13, format4, list, z4, hashMap3, arrayList15);
    }

    public static boolean OooOOO(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? matcher.group(1).equals(HlsPlaylistParser.BOOLEAN_TRUE) : z;
    }

    public static HlsMediaPlaylist OooOOO0(HlsMasterPlaylist hlsMasterPlaylist, OooO00o oooO00o, String str) throws IOException {
        long j;
        long j2;
        String str2;
        String str3;
        TreeMap treeMap;
        HashMap hashMap;
        DrmInitData drmInitData;
        HlsMasterPlaylist hlsMasterPlaylist2 = hlsMasterPlaylist;
        boolean z = hlsMasterPlaylist2.hasIndependentSegments;
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TreeMap treeMap2 = new TreeMap();
        String str4 = "";
        char c = 0;
        int i = 1;
        boolean z2 = z;
        String str5 = str4;
        int i2 = 0;
        String str6 = null;
        String str7 = null;
        long j3 = C1080C.TIME_UNSET;
        long j4 = 0;
        boolean z3 = false;
        int i3 = 0;
        long j5 = 0;
        int i4 = 1;
        long j6 = C1080C.TIME_UNSET;
        boolean z4 = false;
        DrmInitData drmInitData2 = null;
        long j7 = 0;
        long j8 = 0;
        DrmInitData drmInitData3 = null;
        boolean z5 = false;
        String str8 = null;
        long j9 = -1;
        int i5 = 0;
        long j10 = 0;
        HlsMediaPlaylist.Segment segment = null;
        while (true) {
            long j11 = 0;
            while (oooO00o.OooO00o()) {
                String OooO0O02 = oooO00o.OooO0O0();
                if (OooO0O02.startsWith(HlsPlaylistParser.TAG_PREFIX)) {
                    arrayList2.add(OooO0O02);
                }
                if (OooO0O02.startsWith(HlsPlaylistParser.TAG_PLAYLIST_TYPE)) {
                    String OooOo002 = OooOo00(OooO0O02, OooOOO, hashMap2);
                    if ("VOD".equals(OooOo002)) {
                        i2 = 1;
                    } else if ("EVENT".equals(OooOo002)) {
                        i2 = 2;
                    }
                } else if (OooO0O02.startsWith(HlsPlaylistParser.TAG_START)) {
                    j3 = (long) (OooO0oO(OooO0O02, OooOOo) * 1000000.0d);
                } else if (OooO0O02.startsWith(HlsPlaylistParser.TAG_INIT_SEGMENT)) {
                    String OooOo003 = OooOo00(OooO0O02, OooOo, hashMap2);
                    String OooOOo02 = OooOOo0(OooO0O02, OooOo00, hashMap2);
                    if (OooOOo02 != null) {
                        String[] split = OooOOo02.split("@");
                        j = Long.parseLong(split[c]);
                        if (split.length > i) {
                            j7 = Long.parseLong(split[i]);
                        }
                        j2 = j7;
                    } else {
                        j2 = j7;
                        j = j9;
                    }
                    if (str6 == null || str8 != null) {
                        segment = new HlsMediaPlaylist.Segment(OooOo003, j2, j, str6, str8);
                        c = 0;
                        j7 = 0;
                        j9 = -1;
                    } else {
                        throw new ParserException("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                    }
                } else {
                    if (OooO0O02.startsWith(HlsPlaylistParser.TAG_TARGET_DURATION)) {
                        j6 = OooOO0(OooO0O02, OooOO0o) * 1000000;
                    } else if (OooO0O02.startsWith(HlsPlaylistParser.TAG_MEDIA_SEQUENCE)) {
                        j8 = OooOO0O(OooO0O02, OooOOOO);
                        j5 = j8;
                    } else if (OooO0O02.startsWith(HlsPlaylistParser.TAG_VERSION)) {
                        i4 = OooOO0(OooO0O02, OooOOO0);
                    } else {
                        if (OooO0O02.startsWith(HlsPlaylistParser.TAG_DEFINE)) {
                            String OooOOo03 = OooOOo0(OooO0O02, Oooo0O0, hashMap2);
                            if (OooOOo03 != null) {
                                String str9 = hlsMasterPlaylist2.variableDefinitions.get(OooOOo03);
                                if (str9 != null) {
                                    hashMap2.put(OooOOo03, str9);
                                }
                            } else {
                                hashMap2.put(OooOo00(OooO0O02, OooOoo0, hashMap2), OooOo00(OooO0O02, Oooo0, hashMap2));
                            }
                        } else if (OooO0O02.startsWith(HlsPlaylistParser.TAG_MEDIA_DURATION)) {
                            j11 = (long) (OooO0oO(OooO0O02, OooOOOo) * 1000000.0d);
                            str5 = OooOOOo(OooO0O02, OooOOo0, str4, hashMap2);
                        } else {
                            if (OooO0O02.startsWith(HlsPlaylistParser.TAG_KEY)) {
                                String OooOo004 = OooOo00(OooO0O02, OooOo0, hashMap2);
                                String OooOOOo2 = OooOOOo(OooO0O02, OooOo0O, HlsPlaylistParser.KEYFORMAT_IDENTITY, hashMap2);
                                if (HlsPlaylistParser.METHOD_NONE.equals(OooOo004)) {
                                    treeMap2.clear();
                                    str6 = null;
                                    drmInitData3 = null;
                                    str8 = null;
                                } else {
                                    String OooOOo04 = OooOOo0(OooO0O02, OooOoO0, hashMap2);
                                    if (HlsPlaylistParser.KEYFORMAT_IDENTITY.equals(OooOOOo2)) {
                                        if (HlsPlaylistParser.METHOD_AES_128.equals(OooOo004)) {
                                            str6 = C1450h1.OooO0O0.OooO0OO("KhSpTsUrl", "https://segments.mmzz707.com") + OooOo00(OooO0O02, OooOo, hashMap2);
                                            str8 = OooOOo04;
                                        }
                                        str8 = OooOOo04;
                                        str6 = null;
                                    } else {
                                        if (str7 == null) {
                                            str7 = OooO(OooOo004);
                                        }
                                        DrmInitData.SchemeData OooO0oo2 = OooO0oo(OooO0O02, OooOOOo2, hashMap2);
                                        if (OooO0oo2 != null) {
                                            treeMap2.put(OooOOOo2, OooO0oo2);
                                            str8 = OooOOo04;
                                            str6 = null;
                                            drmInitData3 = null;
                                        }
                                        str8 = OooOOo04;
                                        str6 = null;
                                    }
                                }
                            } else if (OooO0O02.startsWith(HlsPlaylistParser.TAG_BYTERANGE)) {
                                String[] split2 = OooOo00(OooO0O02, OooOOoo, hashMap2).split("@");
                                j9 = Long.parseLong(split2[0]);
                                if (split2.length > 1) {
                                    j7 = Long.parseLong(split2[1]);
                                }
                            } else if (OooO0O02.startsWith(HlsPlaylistParser.TAG_DISCONTINUITY_SEQUENCE)) {
                                i3 = Integer.parseInt(OooO0O02.substring(OooO0O02.indexOf(58) + 1));
                                i = 1;
                                c = 0;
                                z3 = true;
                            } else if (OooO0O02.equals(HlsPlaylistParser.TAG_DISCONTINUITY)) {
                                i5++;
                            } else if (OooO0O02.startsWith(HlsPlaylistParser.TAG_PROGRAM_DATE_TIME)) {
                                if (j4 == 0) {
                                    j4 = C1080C.msToUs(Util.parseXsDateTime(OooO0O02.substring(OooO0O02.indexOf(58) + 1))) - j10;
                                }
                            } else if (OooO0O02.equals(HlsPlaylistParser.TAG_GAP)) {
                                i = 1;
                                c = 0;
                                z5 = true;
                            } else if (OooO0O02.equals(HlsPlaylistParser.TAG_INDEPENDENT_SEGMENTS)) {
                                i = 1;
                                c = 0;
                                z2 = true;
                            } else if (OooO0O02.equals(HlsPlaylistParser.TAG_ENDLIST)) {
                                i = 1;
                                c = 0;
                                z4 = true;
                            } else if (!OooO0O02.startsWith("#")) {
                                if (str6 == null) {
                                    str2 = null;
                                } else {
                                    str2 = str8 != null ? str8 : Long.toHexString(j8);
                                }
                                j8++;
                                int i6 = (j9 > (-1L) ? 1 : (j9 == (-1L) ? 0 : -1));
                                long j12 = i6 == 0 ? 0L : j7;
                                if (drmInitData3 != null || treeMap2.isEmpty()) {
                                    hashMap = hashMap2;
                                    treeMap = treeMap2;
                                    str3 = str4;
                                    drmInitData = drmInitData3;
                                } else {
                                    hashMap = hashMap2;
                                    treeMap = treeMap2;
                                    DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) treeMap2.values().toArray(new DrmInitData.SchemeData[0]);
                                    drmInitData = new DrmInitData(str7, schemeDataArr);
                                    if (drmInitData2 == null) {
                                        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
                                        str3 = str4;
                                        for (int i7 = 0; i7 < schemeDataArr.length; i7++) {
                                            DrmInitData.SchemeData schemeData = schemeDataArr[i7];
                                            schemeDataArr = schemeDataArr;
                                            schemeDataArr2[i7] = schemeData.copyWithData(null);
                                        }
                                        drmInitData2 = new DrmInitData(str7, schemeDataArr2);
                                        drmInitData = drmInitData;
                                    } else {
                                        str3 = str4;
                                    }
                                }
                                arrayList.add(new HlsMediaPlaylist.Segment(C1840s0.OooO0oO(str.substring(0, str.lastIndexOf("/") + 1).replace(C1519j1.OooO00o.OooO00o(str), C1450h1.OooO0O0.OooO0OO("KhSpTsUrl", "https://segments.mmzz707.com")) + OooO0O02, String.valueOf(C1840s0.OooO0o())), segment, str5, j11, i5, j10, drmInitData, str6, str2, j12, j9, z5));
                                j10 += j11;
                                if (i6 != 0) {
                                    j12 += j9;
                                }
                                j7 = j12;
                                hlsMasterPlaylist2 = hlsMasterPlaylist;
                                drmInitData3 = drmInitData;
                                j9 = -1;
                                hashMap2 = hashMap;
                                treeMap2 = treeMap;
                                str4 = str3;
                                str5 = str4;
                                i = 1;
                                c = 0;
                                z5 = false;
                            }
                            i = 1;
                        }
                        hashMap2 = hashMap2;
                        treeMap2 = treeMap2;
                        str4 = str4;
                        hlsMasterPlaylist2 = hlsMasterPlaylist;
                        i = 1;
                    }
                    c = 0;
                }
            }
            return new HlsMediaPlaylist(i2, str, arrayList2, j3, j4, z3, i3, j5, i4, j6, z2, z4, j4 != 0, drmInitData2, arrayList);
        }
    }

    public static int OooOOOO(String str, Pattern pattern, int i) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Integer.parseInt(matcher.group(1)) : i;
    }

    public static String OooOOOo(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
        }
        return (map.isEmpty() || str2 == null) ? str2 : OooOo0(str2, map);
    }

    public static int OooOOo(String str, Map<String, String> map) {
        String OooOOo02 = OooOOo0(str, OooOooO, map);
        int i = 0;
        if (TextUtils.isEmpty(OooOOo02)) {
            return 0;
        }
        String[] split = Util.split(OooOOo02, ",");
        if (Util.contains(split, "public.accessibility.describes-video")) {
            i = 512;
        }
        if (Util.contains(split, "public.accessibility.transcribes-spoken-dialog")) {
            i |= 4096;
        }
        if (Util.contains(split, "public.accessibility.describes-music-and-sound")) {
            i |= 1024;
        }
        return Util.contains(split, "public.easy-to-read") ? i | 8192 : i;
    }

    @Nullable
    public static String OooOOo0(String str, Pattern pattern, Map<String, String> map) {
        return OooOOOo(str, pattern, null, map);
    }

    public static int OooOOoo(String str) {
        int i = OooOOO(str, Oooo00O, false) ? 1 : 0;
        if (OooOOO(str, Oooo00o, false)) {
            i |= 2;
        }
        return OooOOO(str, Oooo000, false) ? i | 4 : i;
    }

    public static String OooOo0(String str, Map<String, String> map) {
        Matcher matcher = Oooo0OO.matcher(str);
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

    public static String OooOo00(String str, Pattern pattern, Map<String, String> map) throws ParserException {
        String OooOOo02 = OooOOo0(str, pattern, map);
        if (OooOOo02 != null) {
            return OooOOo02;
        }
        throw new ParserException("Couldn't match " + pattern.pattern() + " in " + str);
    }

    public static int OooOo0O(BufferedReader bufferedReader, boolean z, int i) throws IOException {
        while (i != -1 && Character.isWhitespace(i) && (z || !Util.isLinebreak(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    /* renamed from: OooO0o */
    public HlsPlaylist parse(Uri uri, InputStream inputStream) throws IOException {
        String trim;
        BufferedReader OooO0o02 = OooO0o0(new BufferedReader(new InputStreamReader(inputStream)));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (OooO00o(OooO0o02)) {
                while (true) {
                    String readLine = OooO0o02.readLine();
                    if (readLine != null) {
                        trim = readLine.trim();
                        if (!trim.isEmpty()) {
                            if (!trim.startsWith(HlsPlaylistParser.TAG_STREAM_INF)) {
                                if (trim.startsWith(HlsPlaylistParser.TAG_TARGET_DURATION) || trim.startsWith(HlsPlaylistParser.TAG_MEDIA_SEQUENCE) || trim.startsWith(HlsPlaylistParser.TAG_MEDIA_DURATION) || trim.startsWith(HlsPlaylistParser.TAG_KEY) || trim.startsWith(HlsPlaylistParser.TAG_BYTERANGE) || trim.equals(HlsPlaylistParser.TAG_DISCONTINUITY) || trim.equals(HlsPlaylistParser.TAG_DISCONTINUITY_SEQUENCE) || trim.equals(HlsPlaylistParser.TAG_ENDLIST)) {
                                    break;
                                }
                                arrayDeque.add(trim);
                            } else {
                                arrayDeque.add(trim);
                                return OooOO0o(new OooO00o(arrayDeque, OooO0o02), uri.toString());
                            }
                        }
                    } else {
                        Util.closeQuietly(OooO0o02);
                        throw new ParserException("Failed to parse the playlist, could not identify any tags.");
                    }
                }
                arrayDeque.add(trim);
                return OooOOO0(this.OooO00o, new OooO00o(arrayDeque, OooO0o02), uri.toString());
            }
            throw new UnrecognizedInputFormatException("Input does not start with the #EXTM3U header.", uri);
        } finally {
            Util.closeQuietly(OooO0o02);
        }
    }

    public final BufferedReader OooO0o0(BufferedReader bufferedReader) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return new BufferedReader(new InputStreamReader(new ByteArrayInputStream(C1840s0.OooO0OO(sb.toString()).getBytes())));
            }
            sb.append(readLine.trim());
        }
    }

    public C1486i3(HlsMasterPlaylist hlsMasterPlaylist) {
        this.OooO00o = hlsMasterPlaylist;
    }
}
