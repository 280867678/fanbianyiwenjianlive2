package androidx.core.text.util;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.util.Locale;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.text.util.a */
/* loaded from: classes.dex */
class FindAddress {

    /* renamed from: a */
    private static final int f5113a = 4;

    /* renamed from: b */
    private static final int f5114b = 14;

    /* renamed from: c */
    private static final int f5115c = 5;

    /* renamed from: d */
    private static final int f5116d = 25;

    /* renamed from: e */
    private static final int f5117e = 5;

    /* renamed from: g */
    private static final String f5119g = "\n\u000b\f\r\u0085\u2028\u2029";

    /* renamed from: h */
    private static final String f5120h = "\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000";

    /* renamed from: i */
    private static final String f5121i = "\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";

    /* renamed from: j */
    private static final String f5122j = ",*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";

    /* renamed from: k */
    private static final String f5123k = "(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)";

    /* renamed from: m */
    private static final String f5125m = ",\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";

    /* renamed from: n */
    private static final String f5126n = "(?=[,\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)";

    /* renamed from: o */
    private static final String f5127o = ":,\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";

    /* renamed from: p */
    private static final String f5128p = "(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?)";

    /* renamed from: f */
    private static final C0578a[] f5118f = {new C0578a(99, 99, -1, -1), new C0578a(35, 36, -1, -1), new C0578a(71, 72, -1, -1), new C0578a(96, 96, -1, -1), new C0578a(85, 86, -1, -1), new C0578a(90, 96, -1, -1), new C0578a(80, 81, -1, -1), new C0578a(6, 6, -1, -1), new C0578a(20, 20, -1, -1), new C0578a(19, 19, -1, -1), new C0578a(32, 34, -1, -1), new C0578a(96, 96, -1, -1), new C0578a(30, 31, -1, -1), new C0578a(96, 96, -1, -1), new C0578a(96, 96, -1, -1), new C0578a(50, 52, -1, -1), new C0578a(83, 83, -1, -1), new C0578a(60, 62, -1, -1), new C0578a(46, 47, -1, -1), new C0578a(66, 67, 73, -1), new C0578a(40, 42, -1, -1), new C0578a(70, 71, -1, -1), new C0578a(1, 2, -1, -1), new C0578a(20, 21, -1, -1), new C0578a(3, 4, -1, -1), new C0578a(96, 96, -1, -1), new C0578a(48, 49, -1, -1), new C0578a(55, 56, -1, -1), new C0578a(63, 65, -1, -1), new C0578a(96, 96, -1, -1), new C0578a(38, 39, -1, -1), new C0578a(55, 56, -1, -1), new C0578a(27, 28, -1, -1), new C0578a(58, 58, -1, -1), new C0578a(68, 69, -1, -1), new C0578a(3, 4, -1, -1), new C0578a(7, 8, -1, -1), new C0578a(87, 88, 86, -1), new C0578a(88, 89, 96, -1), new C0578a(10, 14, 0, 6), new C0578a(43, 45, -1, -1), new C0578a(73, 74, -1, -1), new C0578a(97, 97, -1, -1), new C0578a(15, 19, -1, -1), new C0578a(6, 6, 0, 9), new C0578a(96, 96, -1, -1), new C0578a(2, 2, -1, -1), new C0578a(29, 29, -1, -1), new C0578a(57, 57, -1, -1), new C0578a(37, 38, -1, -1), new C0578a(75, 79, 87, 88), new C0578a(84, 84, -1, -1), new C0578a(22, 24, 20, -1), new C0578a(6, 9, -1, -1), new C0578a(5, 5, -1, -1), new C0578a(98, 99, -1, -1), new C0578a(53, 54, -1, -1), new C0578a(24, 26, -1, -1), new C0578a(82, 83, -1, -1)};

    /* renamed from: l */
    private static final Pattern f5124l = Pattern.compile("[^,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]+(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);

    /* renamed from: q */
    private static final Pattern f5129q = Pattern.compile("(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?)(?:-(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?))*(?=[,\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);

    /* renamed from: r */
    private static final Pattern f5130r = Pattern.compile("(?:(ak|alaska)|(al|alabama)|(ar|arkansas)|(as|american[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+samoa)|(az|arizona)|(ca|california)|(co|colorado)|(ct|connecticut)|(dc|district[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+of[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+columbia)|(de|delaware)|(fl|florida)|(fm|federated[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+states[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+of[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+micronesia)|(ga|georgia)|(gu|guam)|(hi|hawaii)|(ia|iowa)|(id|idaho)|(il|illinois)|(in|indiana)|(ks|kansas)|(ky|kentucky)|(la|louisiana)|(ma|massachusetts)|(md|maryland)|(me|maine)|(mh|marshall[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+islands)|(mi|michigan)|(mn|minnesota)|(mo|missouri)|(mp|northern[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+mariana[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+islands)|(ms|mississippi)|(mt|montana)|(nc|north[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+carolina)|(nd|north[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+dakota)|(ne|nebraska)|(nh|new[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+hampshire)|(nj|new[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+jersey)|(nm|new[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+mexico)|(nv|nevada)|(ny|new[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+york)|(oh|ohio)|(ok|oklahoma)|(or|oregon)|(pa|pennsylvania)|(pr|puerto[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+rico)|(pw|palau)|(ri|rhode[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+island)|(sc|south[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+carolina)|(sd|south[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+dakota)|(tn|tennessee)|(tx|texas)|(ut|utah)|(va|virginia)|(vi|virgin[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+islands)|(vt|vermont)|(wa|washington)|(wi|wisconsin)|(wv|west[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+virginia)|(wy|wyoming))(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);

    /* renamed from: s */
    private static final Pattern f5131s = Pattern.compile("(?:alley|annex|arcade|ave[.]?|avenue|alameda|bayou|beach|bend|bluffs?|bottom|boulevard|branch|bridge|brooks?|burgs?|bypass|broadway|camino|camp|canyon|cape|causeway|centers?|circles?|cliffs?|club|common|corners?|course|courts?|coves?|creek|crescent|crest|crossing|crossroad|curve|circulo|dale|dam|divide|drives?|estates?|expressway|extensions?|falls?|ferry|fields?|flats?|fords?|forest|forges?|forks?|fort|freeway|gardens?|gateway|glens?|greens?|groves?|harbors?|haven|heights|highway|hills?|hollow|inlet|islands?|isle|junctions?|keys?|knolls?|lakes?|land|landing|lane|lights?|loaf|locks?|lodge|loop|mall|manors?|meadows?|mews|mills?|mission|motorway|mount|mountains?|neck|orchard|oval|overpass|parks?|parkways?|pass|passage|path|pike|pines?|plains?|plaza|points?|ports?|prairie|privada|radial|ramp|ranch|rapids?|rd[.]?|rest|ridges?|river|roads?|route|row|rue|run|shoals?|shores?|skyway|springs?|spurs?|squares?|station|stravenue|stream|st[.]?|streets?|summit|speedway|terrace|throughway|trace|track|trafficway|trail|tunnel|turnpike|underpass|unions?|valleys?|viaduct|views?|villages?|ville|vista|walks?|wall|ways?|wells?|xing|xrd)(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);

    /* renamed from: t */
    private static final Pattern f5132t = Pattern.compile("([0-9]+)(st|nd|rd|th)", 2);

    /* renamed from: u */
    private static final Pattern f5133u = Pattern.compile("(?:[0-9]{5}(?:-[0-9]{4})?)(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FindAddress.java */
    /* renamed from: androidx.core.text.util.a$a */
    /* loaded from: classes.dex */
    public static class C0578a {

        /* renamed from: a */
        int f5134a;

        /* renamed from: b */
        int f5135b;

        /* renamed from: c */
        int f5136c;

        /* renamed from: d */
        int f5137d;

        C0578a(int i, int i2, int i3, int i4) {
            this.f5134a = i;
            this.f5135b = i2;
            this.f5136c = i3;
            this.f5137d = i4;
        }

        /* renamed from: a */
        boolean m39118a(String str) {
            int parseInt = Integer.parseInt(str.substring(0, 2));
            return (this.f5134a <= parseInt && parseInt <= this.f5135b) || parseInt == this.f5136c || parseInt == this.f5137d;
        }
    }

    /* renamed from: d */
    private static boolean m39119d(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (Character.isDigit(str.charAt(i2))) {
                i++;
            }
        }
        if (i > 5) {
            return false;
        }
        Matcher matcher = f5132t.matcher(str);
        if (!matcher.find()) {
            return true;
        }
        int parseInt = Integer.parseInt(matcher.group(1));
        if (parseInt == 0) {
            return false;
        }
        String lowerCase = matcher.group(2).toLowerCase(Locale.getDefault());
        switch (parseInt % 10) {
            case 1:
                return lowerCase.equals(parseInt % 100 == 11 ? "th" : "st");
            case 2:
                return lowerCase.equals(parseInt % 100 == 12 ? "th" : "nd");
            case 3:
                return lowerCase.equals(parseInt % 100 == 13 ? "th" : "rd");
            default:
                return lowerCase.equals("th");
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public static MatchResult m39126a(String str, int i) {
        if (i > 0 && f5127o.indexOf(str.charAt(i - 1)) == -1) {
            return null;
        }
        Matcher region = f5129q.matcher(str).region(i, str.length());
        if (region.lookingAt()) {
            MatchResult matchResult = region.toMatchResult();
            if (m39119d(matchResult.group(0))) {
                return matchResult;
            }
        }
        return null;
    }

    @VisibleForTesting
    /* renamed from: b */
    public static MatchResult m39122b(String str, int i) {
        if (i > 0 && f5122j.indexOf(str.charAt(i - 1)) == -1) {
            return null;
        }
        Matcher region = f5130r.matcher(str).region(i, str.length());
        if (region.lookingAt()) {
            return region.toMatchResult();
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m39124a(String str, MatchResult matchResult) {
        if (matchResult == null) {
            return false;
        }
        int groupCount = matchResult.groupCount();
        while (true) {
            if (groupCount <= 0) {
                break;
            }
            int i = groupCount - 1;
            if (matchResult.group(groupCount) != null) {
                groupCount = i;
                break;
            }
            groupCount = i;
        }
        return f5133u.matcher(str).matches() && f5118f[groupCount].m39118a(str);
    }

    @VisibleForTesting
    /* renamed from: a */
    public static boolean m39125a(String str, String str2) {
        return m39124a(str, m39122b(str2, 0));
    }

    @VisibleForTesting
    /* renamed from: a */
    public static boolean m39127a(String str) {
        return f5133u.matcher(str).matches();
    }

    @VisibleForTesting
    /* renamed from: b */
    public static boolean m39123b(String str) {
        return f5131s.matcher(str).matches();
    }

    /* renamed from: b */
    private static int m39121b(String str, MatchResult matchResult) {
        MatchResult b;
        int end = matchResult.end();
        String str2 = "";
        Matcher matcher = f5124l.matcher(str);
        int i = 1;
        int i2 = 1;
        boolean z = true;
        boolean z2 = false;
        int i3 = -1;
        int i4 = -1;
        while (true) {
            if (end < str.length()) {
                if (matcher.find(end)) {
                    if (matcher.end() - matcher.start() <= 25) {
                        while (end < matcher.start()) {
                            end++;
                            if (f5119g.indexOf(str.charAt(end)) != -1) {
                                i++;
                            }
                        }
                        if (i > 5 || (i2 = i2 + 1) > 14) {
                            break;
                        }
                        if (m39126a(str, end) == null) {
                            if (!m39123b(matcher.group(0))) {
                                if (i2 == 5 && !z2) {
                                    end = matcher.end();
                                    break;
                                }
                                if (z2 && i2 > 4 && (b = m39122b(str, end)) != null) {
                                    if (str2.equals("et") && b.group(0).equals("al")) {
                                        end = b.end();
                                        break;
                                    }
                                    Matcher matcher2 = f5124l.matcher(str);
                                    if (!matcher2.find(b.end())) {
                                        i4 = b.end();
                                        z = false;
                                    } else if (m39124a(matcher2.group(0), b)) {
                                        return matcher2.end();
                                    }
                                }
                                z = false;
                            } else {
                                z = false;
                                z2 = true;
                            }
                        } else if (z && i > 1) {
                            return -end;
                        } else {
                            if (i3 == -1) {
                                i3 = end;
                            }
                        }
                        str2 = matcher.group(0);
                        end = matcher.end();
                    } else {
                        return -matcher.end();
                    }
                } else {
                    return -str.length();
                }
            } else {
                break;
            }
        }
        if (i4 > 0) {
            return i4;
        }
        if (i3 > 0) {
            end = i3;
        }
        return -end;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static String m39120c(String str) {
        Matcher matcher = f5129q.matcher(str);
        int i = 0;
        while (matcher.find(i)) {
            if (m39119d(matcher.group(0))) {
                int start = matcher.start();
                int b = m39121b(str, matcher);
                if (b > 0) {
                    return str.substring(start, b);
                }
                i = -b;
            } else {
                i = matcher.end();
            }
        }
        return null;
    }

    private FindAddress() {
    }
}
