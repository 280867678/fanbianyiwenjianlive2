package org.apache.commons.codec.language.p394bm;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Pattern;
import org.apache.commons.codec.language.p394bm.Languages;

/* renamed from: org.apache.commons.codec.language.bm.Rule */
/* loaded from: classes3.dex */
public class Rule {

    /* renamed from: a */
    public static final RPattern f42433a = new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.1
        @Override // org.apache.commons.codec.language.p394bm.Rule.RPattern
        /* renamed from: a */
        public boolean mo2232a(CharSequence charSequence) {
            return true;
        }
    };

    /* renamed from: b */
    public static final Map<NameType, Map<RuleType, Map<String, Map<String, List<Rule>>>>> f42434b = new EnumMap(NameType.class);

    /* renamed from: c */
    public final RPattern f42435c;

    /* renamed from: d */
    public final String f42436d;

    /* renamed from: e */
    public final PhonemeExpr f42437e;

    /* renamed from: f */
    public final RPattern f42438f;

    /* renamed from: org.apache.commons.codec.language.bm.Rule$Phoneme */
    /* loaded from: classes3.dex */
    public static final class Phoneme implements PhonemeExpr {

        /* renamed from: a */
        public static final Comparator<Phoneme> f42457a = new Comparator<Phoneme>() { // from class: org.apache.commons.codec.language.bm.Rule.Phoneme.1
            /* renamed from: a */
            public int compare(Phoneme phoneme, Phoneme phoneme2) {
                for (int i = 0; i < phoneme.f42458b.length(); i++) {
                    if (i >= phoneme2.f42458b.length()) {
                        return 1;
                    }
                    int charAt = phoneme.f42458b.charAt(i) - phoneme2.f42458b.charAt(i);
                    if (charAt != 0) {
                        return charAt;
                    }
                }
                return phoneme.f42458b.length() < phoneme2.f42458b.length() ? -1 : 0;
            }
        };

        /* renamed from: b */
        public final StringBuilder f42458b;

        /* renamed from: c */
        public final Languages.LanguageSet f42459c;

        public Phoneme(CharSequence charSequence, Languages.LanguageSet languageSet) {
            this.f42458b = new StringBuilder(charSequence);
            this.f42459c = languageSet;
        }

        /* renamed from: b */
        public Languages.LanguageSet m2236b() {
            return this.f42459c;
        }

        /* renamed from: c */
        public CharSequence m2235c() {
            return this.f42458b;
        }

        public String toString() {
            return this.f42458b.toString() + "[" + this.f42459c + "]";
        }

        /* renamed from: a */
        public Phoneme m2239a(CharSequence charSequence) {
            this.f42458b.append(charSequence);
            return this;
        }

        @Override // org.apache.commons.codec.language.p394bm.Rule.PhonemeExpr
        /* renamed from: a */
        public Iterable<Phoneme> mo2233a() {
            return Collections.singleton(this);
        }

        public Phoneme(Phoneme phoneme, Phoneme phoneme2, Languages.LanguageSet languageSet) {
            this(phoneme.f42458b, languageSet);
            this.f42458b.append((CharSequence) phoneme2.f42458b);
        }

        /* renamed from: a */
        public Phoneme m2238a(Languages.LanguageSet languageSet) {
            return new Phoneme(this.f42458b.toString(), this.f42459c.mo2275a(languageSet));
        }
    }

    /* renamed from: org.apache.commons.codec.language.bm.Rule$PhonemeExpr */
    /* loaded from: classes3.dex */
    public interface PhonemeExpr {
        /* renamed from: a */
        Iterable<Phoneme> mo2233a();
    }

    /* renamed from: org.apache.commons.codec.language.bm.Rule$PhonemeList */
    /* loaded from: classes3.dex */
    public static final class PhonemeList implements PhonemeExpr {

        /* renamed from: a */
        public final List<Phoneme> f42460a;

        public PhonemeList(List<Phoneme> list) {
            this.f42460a = list;
        }

        @Override // org.apache.commons.codec.language.p394bm.Rule.PhonemeExpr
        /* renamed from: a */
        public List<Phoneme> mo2233a() {
            return this.f42460a;
        }
    }

    /* renamed from: org.apache.commons.codec.language.bm.Rule$RPattern */
    /* loaded from: classes3.dex */
    public interface RPattern {
        /* renamed from: a */
        boolean mo2232a(CharSequence charSequence);
    }

    static {
        NameType[] values;
        RuleType[] values2;
        for (NameType nameType : NameType.values()) {
            EnumMap enumMap = new EnumMap(RuleType.class);
            for (RuleType ruleType : RuleType.values()) {
                HashMap hashMap = new HashMap();
                for (String str : Languages.m2279a(nameType).m2281a()) {
                    try {
                        try {
                            hashMap.put(str, m2253a(m2246b(nameType, ruleType, str), m2252a(nameType, ruleType, str)));
                        } catch (IllegalStateException e) {
                            throw new IllegalStateException("Problem processing " + m2252a(nameType, ruleType, str), e);
                        }
                    } finally {
                    }
                }
                if (!ruleType.equals(RuleType.RULES)) {
                    try {
                        hashMap.put("common", m2253a(m2246b(nameType, ruleType, "common"), m2252a(nameType, ruleType, "common")));
                    } finally {
                    }
                }
                enumMap.put((EnumMap) ruleType, (RuleType) Collections.unmodifiableMap(hashMap));
            }
            f42434b.put(nameType, Collections.unmodifiableMap(enumMap));
        }
    }

    public Rule(String str, String str2, String str3, PhonemeExpr phonemeExpr) {
        this.f42436d = str;
        this.f42435c = m2241d(str2 + "$");
        this.f42438f = m2241d("^" + str3);
        this.f42437e = phonemeExpr;
    }

    /* renamed from: c */
    public static boolean m2245c(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        int length = charSequence.length() - 1;
        for (int length2 = charSequence2.length() - 1; length2 >= 0; length2--) {
            if (charSequence.charAt(length) != charSequence2.charAt(length2)) {
                return false;
            }
            length--;
        }
        return true;
    }

    /* renamed from: d */
    public static RPattern m2241d(final String str) {
        boolean startsWith = str.startsWith("^");
        boolean endsWith = str.endsWith("$");
        final String substring = str.substring(startsWith ? 1 : 0, endsWith ? str.length() - 1 : str.length());
        if (substring.contains("[")) {
            boolean startsWith2 = substring.startsWith("[");
            boolean endsWith2 = substring.endsWith("]");
            if (startsWith2 && endsWith2) {
                final String substring2 = substring.substring(1, substring.length() - 1);
                if (!substring2.contains("[")) {
                    boolean startsWith3 = substring2.startsWith("^");
                    if (startsWith3) {
                        substring2 = substring2.substring(1);
                    }
                    final boolean z = !startsWith3;
                    if (startsWith && endsWith) {
                        return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.7
                            @Override // org.apache.commons.codec.language.p394bm.Rule.RPattern
                            /* renamed from: a */
                            public boolean mo2232a(CharSequence charSequence) {
                                return charSequence.length() == 1 && Rule.m2249b(substring2, charSequence.charAt(0)) == z;
                            }
                        };
                    }
                    if (startsWith) {
                        return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.8
                            @Override // org.apache.commons.codec.language.p394bm.Rule.RPattern
                            /* renamed from: a */
                            public boolean mo2232a(CharSequence charSequence) {
                                return charSequence.length() > 0 && Rule.m2249b(substring2, charSequence.charAt(0)) == z;
                            }
                        };
                    }
                    if (endsWith) {
                        return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.9
                            @Override // org.apache.commons.codec.language.p394bm.Rule.RPattern
                            /* renamed from: a */
                            public boolean mo2232a(CharSequence charSequence) {
                                return charSequence.length() > 0 && Rule.m2249b(substring2, charSequence.charAt(charSequence.length() - 1)) == z;
                            }
                        };
                    }
                }
            }
        } else if (!startsWith || !endsWith) {
            if ((startsWith || endsWith) && substring.length() == 0) {
                return f42433a;
            }
            if (startsWith) {
                return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.5
                    @Override // org.apache.commons.codec.language.p394bm.Rule.RPattern
                    /* renamed from: a */
                    public boolean mo2232a(CharSequence charSequence) {
                        return Rule.m2242d(charSequence, substring);
                    }
                };
            }
            if (endsWith) {
                return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.6
                    @Override // org.apache.commons.codec.language.p394bm.Rule.RPattern
                    /* renamed from: a */
                    public boolean mo2232a(CharSequence charSequence) {
                        return Rule.m2245c(charSequence, substring);
                    }
                };
            }
        } else if (substring.length() == 0) {
            return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.3
                @Override // org.apache.commons.codec.language.p394bm.Rule.RPattern
                /* renamed from: a */
                public boolean mo2232a(CharSequence charSequence) {
                    return charSequence.length() == 0;
                }
            };
        } else {
            return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.4
                @Override // org.apache.commons.codec.language.p394bm.Rule.RPattern
                /* renamed from: a */
                public boolean mo2232a(CharSequence charSequence) {
                    return charSequence.equals(substring);
                }
            };
        }
        return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.10

            /* renamed from: a */
            public Pattern f42439a;

            {
                this.f42439a = Pattern.compile(str);
            }

            @Override // org.apache.commons.codec.language.p394bm.Rule.RPattern
            /* renamed from: a */
            public boolean mo2232a(CharSequence charSequence) {
                return this.f42439a.matcher(charSequence).find();
            }
        };
    }

    /* renamed from: e */
    public static String m2240e(String str) {
        if (str.startsWith("\"")) {
            str = str.substring(1);
        }
        return str.endsWith("\"") ? str.substring(0, str.length() - 1) : str;
    }

    /* renamed from: b */
    public static boolean m2249b(CharSequence charSequence, char c) {
        for (int i = 0; i < charSequence.length(); i++) {
            if (charSequence.charAt(i) == c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static String m2252a(NameType nameType, RuleType ruleType, String str) {
        return String.format("org/apache/commons/codec/language/bm/%s_%s_%s.txt", nameType.getName(), ruleType.getName(), str);
    }

    /* renamed from: b */
    public static Scanner m2246b(NameType nameType, RuleType ruleType, String str) {
        String a = m2252a(nameType, ruleType, str);
        InputStream resourceAsStream = Languages.class.getClassLoader().getResourceAsStream(a);
        if (resourceAsStream != null) {
            return new Scanner(resourceAsStream, "UTF-8");
        }
        throw new IllegalArgumentException("Unable to load resource: " + a);
    }

    /* renamed from: c */
    public static Map<String, List<Rule>> m2243c(NameType nameType, RuleType ruleType, String str) {
        Map<String, List<Rule>> map = f42434b.get(nameType).get(ruleType).get(str);
        if (map != null) {
            return map;
        }
        throw new IllegalArgumentException(String.format("No rules found for %s, %s, %s.", nameType.getName(), ruleType.getName(), str));
    }

    /* renamed from: a */
    public static Scanner m2254a(String str) {
        String format = String.format("org/apache/commons/codec/language/bm/%s.txt", str);
        InputStream resourceAsStream = Languages.class.getClassLoader().getResourceAsStream(format);
        if (resourceAsStream != null) {
            return new Scanner(resourceAsStream, "UTF-8");
        }
        throw new IllegalArgumentException("Unable to load resource: " + format);
    }

    /* renamed from: b */
    public static Phoneme m2247b(String str) {
        int indexOf = str.indexOf("[");
        if (indexOf < 0) {
            return new Phoneme(str, Languages.f42411c);
        }
        if (str.endsWith("]")) {
            return new Phoneme(str.substring(0, indexOf), Languages.LanguageSet.m2277a(new HashSet(Arrays.asList(str.substring(indexOf + 1, str.length() - 1).split("[+]")))));
        }
        throw new IllegalArgumentException("Phoneme expression contains a '[' but does not end in ']'");
    }

    /* renamed from: c */
    public static PhonemeExpr m2244c(String str) {
        if (!str.startsWith("(")) {
            return m2247b(str);
        }
        if (str.endsWith(")")) {
            ArrayList arrayList = new ArrayList();
            String substring = str.substring(1, str.length() - 1);
            for (String str2 : substring.split("[|]")) {
                arrayList.add(m2247b(str2));
            }
            if (substring.startsWith("|") || substring.endsWith("|")) {
                arrayList.add(new Phoneme("", Languages.f42411c));
            }
            return new PhonemeList(arrayList);
        }
        throw new IllegalArgumentException("Phoneme starts with '(' so must end with ')'");
    }

    /* renamed from: a */
    public static Map<String, List<Rule>> m2251a(NameType nameType, RuleType ruleType, Languages.LanguageSet languageSet) {
        return languageSet.mo2272c() ? m2243c(nameType, ruleType, languageSet.mo2276a()) : m2243c(nameType, ruleType, "any");
    }

    /* renamed from: a */
    public static Map<String, List<Rule>> m2253a(Scanner scanner, final String str) {
        String str2;
        IllegalArgumentException e;
        HashMap hashMap = new HashMap();
        int i = 0;
        int i2 = 0;
        boolean z = false;
        while (scanner.hasNextLine()) {
            final int i3 = i2 + 1;
            String nextLine = scanner.nextLine();
            if (z) {
                if (nextLine.endsWith("*/")) {
                    z = false;
                    i2 = i3;
                    i = 0;
                }
                i2 = i3;
                i = 0;
            } else {
                if (nextLine.startsWith("/*")) {
                    z = true;
                } else {
                    int indexOf = nextLine.indexOf("//");
                    String trim = (indexOf >= 0 ? nextLine.substring(i, indexOf) : nextLine).trim();
                    if (trim.length() == 0) {
                        i2 = i3;
                    } else if (trim.startsWith("#include")) {
                        String trim2 = trim.substring(8).trim();
                        if (!trim2.contains(" ")) {
                            Scanner a = m2254a(trim2);
                            try {
                                hashMap.putAll(m2253a(a, str + "->" + trim2));
                            } finally {
                                a.close();
                            }
                        } else {
                            throw new IllegalArgumentException("Malformed import statement '" + nextLine + "' in " + str);
                        }
                    } else {
                        String[] split = trim.split("\\s+");
                        if (split.length == 4) {
                            try {
                                final String e2 = m2240e(split[i]);
                                final String e3 = m2240e(split[1]);
                                final String e4 = m2240e(split[2]);
                                str2 = "' in ";
                                try {
                                    Rule rule = new Rule(e2, e3, e4, m2244c(m2240e(split[3]))) { // from class: org.apache.commons.codec.language.bm.Rule.2

                                        /* renamed from: g */
                                        public final int f42441g;

                                        /* renamed from: h */
                                        public final String f42442h;

                                        {
                                            this.f42441g = i3;
                                            this.f42442h = str;
                                        }

                                        public String toString() {
                                            return "Rule{line=" + this.f42441g + ", loc='" + this.f42442h + "', pat='" + e2 + "', lcon='" + e3 + "', rcon='" + e4 + "'}";
                                        }
                                    };
                                    String substring = rule.f42436d.substring(0, 1);
                                    List list = (List) hashMap.get(substring);
                                    if (list == null) {
                                        list = new ArrayList();
                                        hashMap.put(substring, list);
                                    }
                                    list.add(rule);
                                } catch (IllegalArgumentException e5) {
                                    e = e5;
                                    throw new IllegalStateException("Problem parsing line '" + i3 + str2 + str, e);
                                }
                            } catch (IllegalArgumentException e6) {
                                e = e6;
                                str2 = "' in ";
                            }
                        } else {
                            throw new IllegalArgumentException("Malformed rule statement split into " + split.length + " parts: " + nextLine + " in " + str);
                        }
                    }
                }
                i2 = i3;
                i = 0;
            }
        }
        return hashMap;
    }

    /* renamed from: b */
    public PhonemeExpr m2250b() {
        return this.f42437e;
    }

    /* renamed from: d */
    public static boolean m2242d(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        for (int i = 0; i < charSequence2.length(); i++) {
            if (charSequence.charAt(i) != charSequence2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public String m2258a() {
        return this.f42436d;
    }

    /* renamed from: a */
    public boolean m2256a(CharSequence charSequence, int i) {
        if (i >= 0) {
            int length = this.f42436d.length() + i;
            if (length <= charSequence.length() && charSequence.subSequence(i, length).equals(this.f42436d) && this.f42438f.mo2232a(charSequence.subSequence(length, charSequence.length()))) {
                return this.f42435c.mo2232a(charSequence.subSequence(0, i));
            }
            return false;
        }
        throw new IndexOutOfBoundsException("Can not match pattern at negative indexes");
    }
}
