package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Joiner;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.UnmodifiableIterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class RtspMessageUtil {

    /* renamed from: a */
    public static final Pattern f17802a = Pattern.compile("([A-Z_]+) (.*) RTSP/1\\.0");

    /* renamed from: b */
    public static final Pattern f17803b = Pattern.compile("RTSP/1\\.0 (\\d+) (.+)");

    /* renamed from: c */
    public static final Pattern f17804c = Pattern.compile("Content-Length:\\s?(\\d+)", 2);

    /* renamed from: d */
    public static final Pattern f17805d = Pattern.compile("(\\w+)(?:;\\s?timeout=(\\d+))?");

    /* renamed from: e */
    public static final Pattern f17806e = Pattern.compile("Digest realm=\"([\\w\\s@.]+)\",\\s?(?:domain=\"(.+)\",\\s?)?nonce=\"(\\w+)\"(?:,\\s?opaque=\"(\\w+)\")?");

    /* renamed from: f */
    public static final Pattern f17807f = Pattern.compile("Basic realm=\"([\\w\\s@.]+)\"");

    /* renamed from: g */
    public static final String f17808g = new String(new byte[]{10});

    /* renamed from: h */
    public static final String f17809h = new String(new byte[]{13, 10});

    /* loaded from: classes.dex */
    public static final class RtspAuthUserInfo {

        /* renamed from: a */
        public final String f17810a;

        /* renamed from: b */
        public final String f17811b;

        public RtspAuthUserInfo(String str, String str2) {
            this.f17810a = str;
            this.f17811b = str2;
        }
    }

    /* loaded from: classes.dex */
    public static final class RtspSessionHeader {

        /* renamed from: a */
        public final String f17812a;

        /* renamed from: b */
        public final long f17813b;

        public RtspSessionHeader(String str, long j) {
            this.f17812a = str;
            this.f17813b = j;
        }
    }

    /* renamed from: a */
    public static ImmutableList<String> m27121a(RtspRequest rtspRequest) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        builder.mo18319a((ImmutableList.Builder) Util.m25329a("%s %s %s", m27123a(rtspRequest.f17820b), rtspRequest.f17819a, "RTSP/1.0"));
        ImmutableListMultimap<String, String> a = rtspRequest.f17821c.m27227a();
        UnmodifiableIterator<String> it = a.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            ImmutableList<String> immutableList = a.get((ImmutableListMultimap<String, String>) next);
            for (int i = 0; i < immutableList.size(); i++) {
                builder.mo18319a((ImmutableList.Builder) Util.m25329a("%s: %s", next, immutableList.get(i)));
            }
        }
        builder.mo18319a((ImmutableList.Builder) "");
        builder.mo18319a((ImmutableList.Builder) rtspRequest.f17822d);
        return builder.m18411a();
    }

    /* renamed from: b */
    public static Uri m27118b(Uri uri) {
        if (uri.getUserInfo() == null) {
            return uri;
        }
        String authority = uri.getAuthority();
        Assertions.m25717a(authority);
        String str = authority;
        Assertions.m25714a(str.contains("@"));
        return uri.buildUpon().encodedAuthority(Util.m25330a(str, "@")[1]).build();
    }

    /* renamed from: c */
    public static long m27115c(String str) throws ParserException {
        try {
            Matcher matcher = f17804c.matcher(str);
            if (!matcher.find()) {
                return -1L;
            }
            String group = matcher.group(1);
            Assertions.m25717a(group);
            return Long.parseLong(group);
        } catch (NumberFormatException e) {
            throw new ParserException(e);
        }
    }

    /* renamed from: d */
    public static int m27114d(String str) throws ParserException {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            throw new ParserException(e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: e */
    public static int m27113e(String str) {
        char c;
        switch (str.hashCode()) {
            case -1881579439:
                if (str.equals("RECORD")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -880847356:
                if (str.equals("TEARDOWN")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -702888512:
                if (str.equals("GET_PARAMETER")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -531492226:
                if (str.equals("OPTIONS")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -84360524:
                if (str.equals("PLAY_NOTIFY")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 2458420:
                if (str.equals("PLAY")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 6481884:
                if (str.equals("REDIRECT")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 71242700:
                if (str.equals("SET_PARAMETER")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 75902422:
                if (str.equals("PAUSE")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 78791261:
                if (str.equals("SETUP")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 133006441:
                if (str.equals("ANNOUNCE")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1800840907:
                if (str.equals("DESCRIBE")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case '\b':
                return 9;
            case '\t':
                return 10;
            case '\n':
                return 11;
            case 11:
                return 12;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* renamed from: f */
    public static ImmutableList<Integer> m27112f(@Nullable String str) {
        if (str == null) {
            return ImmutableList.m18412o();
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (String str2 : Util.m25330a(str, ",\\s?")) {
            builder.mo18319a((ImmutableList.Builder) Integer.valueOf(m27113e(str2)));
        }
        return builder.m18411a();
    }

    /* renamed from: g */
    public static RtspSessionHeader m27111g(String str) throws ParserException {
        Matcher matcher = f17805d.matcher(str);
        if (matcher.matches()) {
            String group = matcher.group(1);
            Assertions.m25717a(group);
            String str2 = group;
            long j = 60000;
            String group2 = matcher.group(2);
            if (group2 != null) {
                try {
                    j = Integer.parseInt(group2) * 1000;
                } catch (NumberFormatException e) {
                    throw new ParserException(e);
                }
            }
            return new RtspSessionHeader(str2, j);
        }
        throw new ParserException(str);
    }

    /* renamed from: h */
    public static RtspAuthenticationInfo m27110h(String str) throws ParserException {
        Matcher matcher = f17806e.matcher(str);
        if (matcher.find()) {
            String group = matcher.group(1);
            Assertions.m25717a(group);
            String group2 = matcher.group(3);
            Assertions.m25717a(group2);
            return new RtspAuthenticationInfo(2, group, group2, Strings.m18959a(matcher.group(4)));
        }
        Matcher matcher2 = f17807f.matcher(str);
        if (matcher2.matches()) {
            String group3 = matcher2.group(1);
            Assertions.m25717a(group3);
            return new RtspAuthenticationInfo(1, group3, "", "");
        }
        String valueOf = String.valueOf(str);
        throw new ParserException(valueOf.length() != 0 ? "Invalid WWW-Authenticate header ".concat(valueOf) : new String("Invalid WWW-Authenticate header "));
    }

    /* renamed from: i */
    public static String[] m27109i(String str) {
        return Util.m25330a(str, str.contains(f17809h) ? f17809h : f17808g);
    }

    /* renamed from: b */
    public static RtspResponse m27116b(List<String> list) {
        boolean z = false;
        Matcher matcher = f17803b.matcher(list.get(0));
        Assertions.m25714a(matcher.matches());
        String group = matcher.group(1);
        Assertions.m25717a(group);
        int parseInt = Integer.parseInt(group);
        int indexOf = list.indexOf("");
        if (indexOf > 0) {
            z = true;
        }
        Assertions.m25714a(z);
        return new RtspResponse(parseInt, new RtspHeaders.Builder().m27221a(list.subList(1, indexOf)).m27224a(), Joiner.m19075a(f17809h).m19076a((Iterable<?>) list.subList(indexOf + 1, list.size())));
    }

    /* renamed from: a */
    public static byte[] m27119a(List<String> list) {
        return Joiner.m19075a(f17809h).m19076a((Iterable<?>) list).getBytes(RtspMessageChannel.f17786a);
    }

    @Nullable
    /* renamed from: a */
    public static RtspAuthUserInfo m27122a(Uri uri) {
        String userInfo = uri.getUserInfo();
        if (userInfo == null || !userInfo.contains(":")) {
            return null;
        }
        String[] b = Util.m25294b(userInfo, ":");
        return new RtspAuthUserInfo(b[0], b[1]);
    }

    /* renamed from: b */
    public static boolean m27117b(String str) {
        return f17802a.matcher(str).matches() || f17803b.matcher(str).matches();
    }

    /* renamed from: a */
    public static byte[] m27120a(String str) {
        return str.getBytes(RtspMessageChannel.f17786a);
    }

    /* renamed from: a */
    public static String m27123a(int i) {
        switch (i) {
            case 1:
                return "ANNOUNCE";
            case 2:
                return "DESCRIBE";
            case 3:
                return "GET_PARAMETER";
            case 4:
                return "OPTIONS";
            case 5:
                return "PAUSE";
            case 6:
                return "PLAY";
            case 7:
                return "PLAY_NOTIFY";
            case 8:
                return "RECORD";
            case 9:
                return "REDIRECT";
            case 10:
                return "SETUP";
            case 11:
                return "SET_PARAMETER";
            case 12:
                return "TEARDOWN";
            default:
                throw new IllegalStateException();
        }
    }
}
