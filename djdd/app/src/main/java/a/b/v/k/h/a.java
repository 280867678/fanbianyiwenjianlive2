package a.b.v.k.h;

import a.b.a.o0;
import a.b.a.w0;
import java.util.Locale;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: FindAddress.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
class a {

    /* renamed from: a  reason: collision with root package name */
    private static final int f557a = 4;

    /* renamed from: b  reason: collision with root package name */
    private static final int f558b = 14;

    /* renamed from: c  reason: collision with root package name */
    private static final int f559c = 5;

    /* renamed from: d  reason: collision with root package name */
    private static final int f560d = 25;

    /* renamed from: e  reason: collision with root package name */
    private static final int f561e = 5;

    /* renamed from: g  reason: collision with root package name */
    private static final String f563g = "\n\u000b\f\r\u0085\u2028\u2029";

    /* renamed from: h  reason: collision with root package name */
    private static final String f564h = "\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000";

    /* renamed from: i  reason: collision with root package name */
    private static final String f565i = "\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";

    /* renamed from: j  reason: collision with root package name */
    private static final String f566j = ",*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";

    /* renamed from: k  reason: collision with root package name */
    private static final String f567k = "(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)";
    private static final String m = ",\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";
    private static final String n = "(?=[,\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)";
    private static final String o = ":,\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";
    private static final String p = "(?:one|\\d+([a-z](?=[^a-z]|$)|st|nd|rd|th)?)";

    /* renamed from: f  reason: collision with root package name */
    private static final C0032a[] f562f = {new C0032a(99, 99, -1, -1), new C0032a(35, 36, -1, -1), new C0032a(71, 72, -1, -1), new C0032a(96, 96, -1, -1), new C0032a(85, 86, -1, -1), new C0032a(90, 96, -1, -1), new C0032a(80, 81, -1, -1), new C0032a(6, 6, -1, -1), new C0032a(20, 20, -1, -1), new C0032a(19, 19, -1, -1), new C0032a(32, 34, -1, -1), new C0032a(96, 96, -1, -1), new C0032a(30, 31, -1, -1), new C0032a(96, 96, -1, -1), new C0032a(96, 96, -1, -1), new C0032a(50, 52, -1, -1), new C0032a(83, 83, -1, -1), new C0032a(60, 62, -1, -1), new C0032a(46, 47, -1, -1), new C0032a(66, 67, 73, -1), new C0032a(40, 42, -1, -1), new C0032a(70, 71, -1, -1), new C0032a(1, 2, -1, -1), new C0032a(20, 21, -1, -1), new C0032a(3, 4, -1, -1), new C0032a(96, 96, -1, -1), new C0032a(48, 49, -1, -1), new C0032a(55, 56, -1, -1), new C0032a(63, 65, -1, -1), new C0032a(96, 96, -1, -1), new C0032a(38, 39, -1, -1), new C0032a(55, 56, -1, -1), new C0032a(27, 28, -1, -1), new C0032a(58, 58, -1, -1), new C0032a(68, 69, -1, -1), new C0032a(3, 4, -1, -1), new C0032a(7, 8, -1, -1), new C0032a(87, 88, 86, -1), new C0032a(88, 89, 96, -1), new C0032a(10, 14, 0, 6), new C0032a(43, 45, -1, -1), new C0032a(73, 74, -1, -1), new C0032a(97, 97, -1, -1), new C0032a(15, 19, -1, -1), new C0032a(6, 6, 0, 9), new C0032a(96, 96, -1, -1), new C0032a(2, 2, -1, -1), new C0032a(29, 29, -1, -1), new C0032a(57, 57, -1, -1), new C0032a(37, 38, -1, -1), new C0032a(75, 79, 87, 88), new C0032a(84, 84, -1, -1), new C0032a(22, 24, 20, -1), new C0032a(6, 9, -1, -1), new C0032a(5, 5, -1, -1), new C0032a(98, 99, -1, -1), new C0032a(53, 54, -1, -1), new C0032a(24, 26, -1, -1), new C0032a(82, 83, -1, -1)};
    private static final Pattern l = Pattern.compile("[^,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]+(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);
    private static final Pattern q = Pattern.compile("(?:one|\\d+([a-z](?=[^a-z]|$)|st|nd|rd|th)?)(?:-(?:one|\\d+([a-z](?=[^a-z]|$)|st|nd|rd|th)?))*(?=[,\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);
    private static final Pattern r = Pattern.compile("(?:(ak|alaska)|(al|alabama)|(ar|arkansas)|(as|american[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+samoa)|(az|arizona)|(ca|california)|(co|colorado)|(ct|connecticut)|(dc|district[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+of[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+columbia)|(de|delaware)|(fl|florida)|(fm|federated[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+states[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+of[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+micronesia)|(ga|georgia)|(gu|guam)|(hi|hawaii)|(ia|iowa)|(id|idaho)|(il|illinois)|(in|indiana)|(ks|kansas)|(ky|kentucky)|(la|louisiana)|(ma|massachusetts)|(md|maryland)|(me|maine)|(mh|marshall[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+islands)|(mi|michigan)|(mn|minnesota)|(mo|missouri)|(mp|northern[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+mariana[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+islands)|(ms|mississippi)|(mt|montana)|(nc|north[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+carolina)|(nd|north[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+dakota)|(ne|nebraska)|(nh|new[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+hampshire)|(nj|new[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+jersey)|(nm|new[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+mexico)|(nv|nevada)|(ny|new[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+york)|(oh|ohio)|(ok|oklahoma)|(or|oregon)|(pa|pennsylvania)|(pr|puerto[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+rico)|(pw|palau)|(ri|rhode[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+island)|(sc|south[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+carolina)|(sd|south[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+dakota)|(tn|tennessee)|(tx|texas)|(ut|utah)|(va|virginia)|(vi|virgin[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+islands)|(vt|vermont)|(wa|washington)|(wi|wisconsin)|(wv|west[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+virginia)|(wy|wyoming))(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);
    private static final Pattern s = Pattern.compile("(?:alley|annex|arcade|ave[.]?|avenue|alameda|bayou|beach|bend|bluffs?|bottom|boulevard|branch|bridge|brooks?|burgs?|bypass|broadway|camino|camp|canyon|cape|causeway|centers?|circles?|cliffs?|club|common|corners?|course|courts?|coves?|creek|crescent|crest|crossing|crossroad|curve|circulo|dale|dam|divide|drives?|estates?|expressway|extensions?|falls?|ferry|fields?|flats?|fords?|forest|forges?|forks?|fort|freeway|gardens?|gateway|glens?|greens?|groves?|harbors?|haven|heights|highway|hills?|hollow|inlet|islands?|isle|junctions?|keys?|knolls?|lakes?|land|landing|lane|lights?|loaf|locks?|lodge|loop|mall|manors?|meadows?|mews|mills?|mission|motorway|mount|mountains?|neck|orchard|oval|overpass|parks?|parkways?|pass|passage|path|pike|pines?|plains?|plaza|points?|ports?|prairie|privada|radial|ramp|ranch|rapids?|rd[.]?|rest|ridges?|river|roads?|route|row|rue|run|shoals?|shores?|skyway|springs?|spurs?|squares?|station|stravenue|stream|st[.]?|streets?|summit|speedway|terrace|throughway|trace|track|trafficway|trail|tunnel|turnpike|underpass|unions?|valleys?|viaduct|views?|villages?|ville|vista|walks?|wall|ways?|wells?|xing|xrd)(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);
    private static final Pattern t = Pattern.compile("(\\d+)(st|nd|rd|th)", 2);
    private static final Pattern u = Pattern.compile("(?:\\d{5}(?:-\\d{4})?)(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FindAddress.java */
    /* renamed from: a.b.v.k.h.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0032a {

        /* renamed from: a  reason: collision with root package name */
        int f568a;

        /* renamed from: b  reason: collision with root package name */
        int f569b;

        /* renamed from: c  reason: collision with root package name */
        int f570c;

        /* renamed from: d  reason: collision with root package name */
        int f571d;

        C0032a(int i2, int i3, int i4, int i5) {
            this.f568a = i2;
            this.f569b = i3;
            this.f570c = i4;
            this.f571d = i4;
        }

        boolean a(String str) {
            int parseInt = Integer.parseInt(str.substring(0, 2));
            return (this.f568a <= parseInt && parseInt <= this.f569b) || parseInt == this.f570c || parseInt == this.f571d;
        }
    }

    private a() {
    }

    private static boolean a(String str) {
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (Character.isDigit(str.charAt(i3))) {
                i2++;
            }
        }
        if (i2 > 5) {
            return false;
        }
        Matcher matcher = t.matcher(str);
        if (!matcher.find()) {
            return true;
        }
        int parseInt = Integer.parseInt(matcher.group(1));
        if (parseInt == 0) {
            return false;
        }
        String lowerCase = matcher.group(2).toLowerCase(Locale.getDefault());
        int i4 = parseInt % 10;
        String str2 = "th";
        if (i4 == 1) {
            if (parseInt % 100 != 11) {
                str2 = "st";
            }
            return lowerCase.equals(str2);
        } else if (i4 == 2) {
            if (parseInt % 100 != 12) {
                str2 = "nd";
            }
            return lowerCase.equals(str2);
        } else if (i4 != 3) {
            return lowerCase.equals(str2);
        } else {
            if (parseInt % 100 != 13) {
                str2 = "rd";
            }
            return lowerCase.equals(str2);
        }
    }

    @w0
    public static MatchResult b(String str, int i2) {
        if (i2 > 0 && f566j.indexOf(str.charAt(i2 - 1)) == -1) {
            return null;
        }
        Matcher region = r.matcher(str).region(i2, str.length());
        if (region.lookingAt()) {
            return region.toMatchResult();
        }
        return null;
    }

    @w0
    public static boolean c(String str) {
        return s.matcher(str).matches();
    }

    @w0
    public static boolean d(String str) {
        return u.matcher(str).matches();
    }

    private static boolean b(String str, MatchResult matchResult) {
        if (matchResult == null) {
            return false;
        }
        int groupCount = matchResult.groupCount();
        while (true) {
            if (groupCount <= 0) {
                break;
            }
            int i2 = groupCount - 1;
            if (matchResult.group(groupCount) != null) {
                groupCount = i2;
                break;
            }
            groupCount = i2;
        }
        return u.matcher(str).matches() && f562f[groupCount].a(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String b(String str) {
        Matcher matcher = q.matcher(str);
        int i2 = 0;
        while (matcher.find(i2)) {
            if (a(matcher.group(0))) {
                int start = matcher.start();
                int a2 = a(str, matcher);
                if (a2 > 0) {
                    return str.substring(start, a2);
                }
                i2 = -a2;
            } else {
                i2 = matcher.end();
            }
        }
        return null;
    }

    @w0
    public static MatchResult a(String str, int i2) {
        if (i2 > 0 && o.indexOf(str.charAt(i2 - 1)) == -1) {
            return null;
        }
        Matcher region = q.matcher(str).region(i2, str.length());
        if (region.lookingAt()) {
            MatchResult matchResult = region.toMatchResult();
            if (a(matchResult.group(0))) {
                return matchResult;
            }
        }
        return null;
    }

    @w0
    public static boolean a(String str, String str2) {
        return b(str, b(str2, 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
        return -r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int a(java.lang.String r13, java.util.regex.MatchResult r14) {
        /*
            int r14 = r14.end()
            java.util.regex.Pattern r0 = a.b.v.k.h.a.l
            java.util.regex.Matcher r0 = r0.matcher(r13)
            r1 = -1
            r2 = 0
            r3 = 1
            java.lang.String r4 = ""
            r9 = r4
            r4 = 1
            r5 = 1
            r6 = 1
            r7 = 0
            r8 = -1
            r10 = -1
        L_0x0016:
            int r11 = r13.length()
            if (r14 >= r11) goto L_0x00d7
            boolean r11 = r0.find(r14)
            if (r11 != 0) goto L_0x0028
            int r13 = r13.length()
        L_0x0026:
            int r13 = -r13
            return r13
        L_0x0028:
            int r11 = r0.end()
            int r12 = r0.start()
            int r11 = r11 - r12
            r12 = 25
            if (r11 <= r12) goto L_0x003a
            int r13 = r0.end()
            goto L_0x0026
        L_0x003a:
            int r11 = r0.start()
            if (r14 >= r11) goto L_0x0052
            int r11 = r14 + 1
            char r14 = r13.charAt(r14)
            java.lang.String r12 = "\n\u000b\f\r\u0085\u2028\u2029"
            int r14 = r12.indexOf(r14)
            if (r14 == r1) goto L_0x0050
            int r4 = r4 + 1
        L_0x0050:
            r14 = r11
            goto L_0x003a
        L_0x0052:
            r11 = 5
            if (r4 <= r11) goto L_0x0057
            goto L_0x00d7
        L_0x0057:
            int r5 = r5 + r3
            r12 = 14
            if (r5 <= r12) goto L_0x005e
            goto L_0x00d7
        L_0x005e:
            java.util.regex.MatchResult r12 = a(r13, r14)
            if (r12 == 0) goto L_0x006e
            if (r6 == 0) goto L_0x006a
            if (r4 <= r3) goto L_0x006a
            int r13 = -r14
            return r13
        L_0x006a:
            if (r8 != r1) goto L_0x00cd
            r8 = r14
            goto L_0x00cd
        L_0x006e:
            java.lang.String r6 = r0.group(r2)
            boolean r6 = c(r6)
            if (r6 == 0) goto L_0x007b
            r6 = 0
            r7 = 1
            goto L_0x00cd
        L_0x007b:
            if (r5 != r11) goto L_0x0084
            if (r7 != 0) goto L_0x0084
            int r14 = r0.end()
            goto L_0x00d7
        L_0x0084:
            if (r7 == 0) goto L_0x00cc
            r6 = 4
            if (r5 <= r6) goto L_0x00cc
            java.util.regex.MatchResult r14 = b(r13, r14)
            if (r14 == 0) goto L_0x00cc
            java.lang.String r6 = "et"
            boolean r6 = r9.equals(r6)
            if (r6 == 0) goto L_0x00a8
            java.lang.String r6 = r14.group(r2)
            java.lang.String r9 = "al"
            boolean r6 = r6.equals(r9)
            if (r6 == 0) goto L_0x00a8
            int r14 = r14.end()
            goto L_0x00d7
        L_0x00a8:
            java.util.regex.Pattern r6 = a.b.v.k.h.a.l
            java.util.regex.Matcher r6 = r6.matcher(r13)
            int r9 = r14.end()
            boolean r9 = r6.find(r9)
            if (r9 == 0) goto L_0x00c7
            java.lang.String r9 = r6.group(r2)
            boolean r14 = b(r9, r14)
            if (r14 == 0) goto L_0x00cc
            int r13 = r6.end()
            return r13
        L_0x00c7:
            int r14 = r14.end()
            r10 = r14
        L_0x00cc:
            r6 = 0
        L_0x00cd:
            java.lang.String r9 = r0.group(r2)
            int r14 = r0.end()
            goto L_0x0016
        L_0x00d7:
            if (r10 <= 0) goto L_0x00da
            return r10
        L_0x00da:
            if (r8 <= 0) goto L_0x00dd
            r14 = r8
        L_0x00dd:
            int r13 = -r14
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.v.k.h.a.a(java.lang.String, java.util.regex.MatchResult):int");
    }
}
