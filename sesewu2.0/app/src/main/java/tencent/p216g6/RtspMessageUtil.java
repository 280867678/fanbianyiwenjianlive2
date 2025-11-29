package tencent.p216g6;

import com.umeng.commonsdk.proguard.TType;
import java.util.Arrays;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableCollection;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.RegularImmutableList;
import tencent.p679v4.ParserException;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.g6.v */
/* loaded from: classes.dex */
public final class RtspMessageUtil {

    /* renamed from: a */
    public static final Pattern f9840a = Pattern.compile("([A-Z_]+) (.*) RTSP/1\\.0");

    /* renamed from: b */
    public static final Pattern f9841b = Pattern.compile("RTSP/1\\.0 (\\d+) (.+)");

    /* renamed from: c */
    public static final Pattern f9842c = Pattern.compile("Content-Length:\\s?(\\d+)", 2);

    /* renamed from: d */
    public static final Pattern f9843d = Pattern.compile("(\\w+)(?:;\\s?timeout=(\\d+))?");

    /* renamed from: e */
    public static final Pattern f9844e = Pattern.compile("Digest realm=\"([\\w\\s@.]+)\",\\s?(?:domain=\"(.+)\",\\s?)?nonce=\"(\\w+)\"(?:,\\s?opaque=\"(\\w+)\")?");

    /* renamed from: f */
    public static final Pattern f9845f = Pattern.compile("Basic realm=\"([\\w\\s@.]+)\"");

    /* renamed from: g */
    public static final String f9846g = new String(new byte[]{10});

    /* renamed from: h */
    public static final String f9847h = new String(new byte[]{TType.f4283k, 10});

    /* compiled from: RtspMessageUtil.java */
    /* renamed from: tencent.g6.v$a */
    /* loaded from: classes.dex */
    public static final class C2138a {

        /* renamed from: a */
        public final String f9848a;

        /* renamed from: b */
        public final String f9849b;

        public C2138a(String str, String str2) {
            this.f9848a = str;
            this.f9849b = str2;
        }
    }

    /* compiled from: RtspMessageUtil.java */
    /* renamed from: tencent.g6.v$b */
    /* loaded from: classes.dex */
    public static final class C2139b {

        /* renamed from: a */
        public final String f9850a;

        public C2139b(String str, long j) {
            this.f9850a = str;
        }
    }

    /* renamed from: a */
    public static byte[] m8444a(String str) {
        return str.getBytes(RtspMessageChannel.f9824g);
    }

    /* renamed from: b */
    public static int m8443b(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            throw new ParserException(e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: c */
    public static ImmutableList<Integer> m8442c(String str) {
        String[] split;
        boolean z;
        if (str == null) {
            AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
            return RegularImmutableList.f6711e;
        }
        AnimatorSetCompat.m2334k(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i = C6958m0.f26345a;
        int i2 = 0;
        boolean z2 = false;
        for (String str2 : str.split(",\\s?", -1)) {
            str2.hashCode();
            int i3 = 2;
            switch (str2.hashCode()) {
                case -1881579439:
                    if (str2.equals("RECORD")) {
                        z = false;
                        break;
                    }
                    z = true;
                    break;
                case -880847356:
                    if (str2.equals("TEARDOWN")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case -702888512:
                    if (str2.equals("GET_PARAMETER")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case -531492226:
                    if (str2.equals("OPTIONS")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case -84360524:
                    if (str2.equals("PLAY_NOTIFY")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case 2458420:
                    if (str2.equals("PLAY")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case 6481884:
                    if (str2.equals("REDIRECT")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case 71242700:
                    if (str2.equals("SET_PARAMETER")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case 75902422:
                    if (str2.equals("PAUSE")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case 78791261:
                    if (str2.equals("SETUP")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case 133006441:
                    if (str2.equals("ANNOUNCE")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case 1800840907:
                    if (str2.equals("DESCRIBE")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                default:
                    z = true;
                    break;
            }
            switch (z) {
                case false:
                    i3 = 8;
                    break;
                case true:
                    i3 = 12;
                    break;
                case true:
                    i3 = 3;
                    break;
                case true:
                    i3 = 4;
                    break;
                case true:
                    i3 = 7;
                    break;
                case true:
                    i3 = 6;
                    break;
                case true:
                    i3 = 9;
                    break;
                case true:
                    i3 = 11;
                    break;
                case true:
                    i3 = 5;
                    break;
                case true:
                    i3 = 10;
                    break;
                case true:
                    i3 = 1;
                    break;
                case true:
                    break;
                default:
                    throw new IllegalArgumentException();
            }
            Integer valueOf = Integer.valueOf(i3);
            Objects.requireNonNull(valueOf);
            int i4 = i2 + 1;
            if (objArr.length < i4) {
                objArr = Arrays.copyOf(objArr, ImmutableCollection.AbstractC1319b.m9432a(objArr.length, i4));
            } else if (z2) {
                objArr = (Object[]) objArr.clone();
            } else {
                i2++;
                objArr[i2] = valueOf;
            }
            z2 = false;
            i2++;
            objArr[i2] = valueOf;
        }
        return ImmutableList.m9429p(objArr, i2);
    }

    /* renamed from: d */
    public static C2139b m8441d(String str) {
        Matcher matcher = f9843d.matcher(str);
        if (matcher.matches()) {
            String group = matcher.group(1);
            Objects.requireNonNull(group);
            long j = 60000;
            String group2 = matcher.group(2);
            if (group2 != null) {
                try {
                    j = Integer.parseInt(group2) * 1000;
                } catch (NumberFormatException e) {
                    throw new ParserException(e);
                }
            }
            return new C2139b(group, j);
        }
        throw new ParserException(str);
    }

    /* renamed from: e */
    public static RtspAuthenticationInfo m8440e(String str) {
        Matcher matcher = f9844e.matcher(str);
        if (matcher.find()) {
            String group = matcher.group(1);
            Objects.requireNonNull(group);
            String group2 = matcher.group(3);
            Objects.requireNonNull(group2);
            return new RtspAuthenticationInfo(2, group, group2, AnimatorSetCompat.m2337i0(matcher.group(4)));
        }
        Matcher matcher2 = f9845f.matcher(str);
        if (matcher2.matches()) {
            String group3 = matcher2.group(1);
            Objects.requireNonNull(group3);
            return new RtspAuthenticationInfo(1, group3, "", "");
        }
        throw new ParserException(str.length() != 0 ? "Invalid WWW-Authenticate header ".concat(str) : new String("Invalid WWW-Authenticate header "));
    }

    /* renamed from: f */
    public static String m8439f(int i) {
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
