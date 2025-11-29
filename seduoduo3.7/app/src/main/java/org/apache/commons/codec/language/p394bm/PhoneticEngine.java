package org.apache.commons.codec.language.p394bm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.apache.commons.codec.language.p394bm.Languages;
import org.apache.commons.codec.language.p394bm.Rule;

/* renamed from: org.apache.commons.codec.language.bm.PhoneticEngine */
/* loaded from: classes3.dex */
public class PhoneticEngine {

    /* renamed from: a */
    public static final Map<NameType, Set<String>> f42419a = new EnumMap(NameType.class);

    /* renamed from: b */
    public final Lang f42420b;

    /* renamed from: c */
    public final NameType f42421c;

    /* renamed from: d */
    public final RuleType f42422d;

    /* renamed from: e */
    public final boolean f42423e;

    /* renamed from: f */
    public final int f42424f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.apache.commons.codec.language.bm.PhoneticEngine$1 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C52771 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f42425a = new int[NameType.values().length];

        static {
            try {
                f42425a[NameType.SEPHARDIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42425a[NameType.ASHKENAZI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42425a[NameType.GENERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.apache.commons.codec.language.bm.PhoneticEngine$PhonemeBuilder */
    /* loaded from: classes3.dex */
    public static final class PhonemeBuilder {

        /* renamed from: a */
        public final Set<Rule.Phoneme> f42426a;

        public /* synthetic */ PhonemeBuilder(Set set, C52771 r2) {
            this(set);
        }

        /* renamed from: a */
        public static PhonemeBuilder m2265a(Languages.LanguageSet languageSet) {
            return new PhonemeBuilder(new Rule.Phoneme("", languageSet));
        }

        /* renamed from: b */
        public String m2263b() {
            StringBuilder sb = new StringBuilder();
            for (Rule.Phoneme phoneme : this.f42426a) {
                if (sb.length() > 0) {
                    sb.append("|");
                }
                sb.append(phoneme.m2235c());
            }
            return sb.toString();
        }

        public PhonemeBuilder(Rule.Phoneme phoneme) {
            this.f42426a = new LinkedHashSet();
            this.f42426a.add(phoneme);
        }

        /* renamed from: a */
        public void m2266a(CharSequence charSequence) {
            for (Rule.Phoneme phoneme : this.f42426a) {
                phoneme.m2239a(charSequence);
            }
        }

        /* renamed from: a */
        public void m2264a(Rule.PhonemeExpr phonemeExpr, int i) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(i);
            loop0: for (Rule.Phoneme phoneme : this.f42426a) {
                for (Rule.Phoneme phoneme2 : phonemeExpr.mo2233a()) {
                    Languages.LanguageSet b = phoneme.m2236b().mo2273b(phoneme2.m2236b());
                    if (!b.mo2274b()) {
                        Rule.Phoneme phoneme3 = new Rule.Phoneme(phoneme, phoneme2, b);
                        if (linkedHashSet.size() < i) {
                            linkedHashSet.add(phoneme3);
                            if (linkedHashSet.size() >= i) {
                                break loop0;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            this.f42426a.clear();
            this.f42426a.addAll(linkedHashSet);
        }

        public PhonemeBuilder(Set<Rule.Phoneme> set) {
            this.f42426a = set;
        }

        /* renamed from: a */
        public Set<Rule.Phoneme> m2267a() {
            return this.f42426a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.apache.commons.codec.language.bm.PhoneticEngine$RulesApplication */
    /* loaded from: classes3.dex */
    public static final class RulesApplication {

        /* renamed from: a */
        public final Map<String, List<Rule>> f42427a;

        /* renamed from: b */
        public final CharSequence f42428b;

        /* renamed from: c */
        public final PhonemeBuilder f42429c;

        /* renamed from: d */
        public int f42430d;

        /* renamed from: e */
        public final int f42431e;

        /* renamed from: f */
        public boolean f42432f;

        public RulesApplication(Map<String, List<Rule>> map, CharSequence charSequence, PhonemeBuilder phonemeBuilder, int i, int i2) {
            if (map != null) {
                this.f42427a = map;
                this.f42429c = phonemeBuilder;
                this.f42428b = charSequence;
                this.f42430d = i;
                this.f42431e = i2;
                return;
            }
            throw new NullPointerException("The finalRules argument must not be null");
        }

        /* renamed from: a */
        public int m2262a() {
            return this.f42430d;
        }

        /* renamed from: b */
        public PhonemeBuilder m2261b() {
            return this.f42429c;
        }

        /* renamed from: c */
        public RulesApplication m2260c() {
            int i;
            this.f42432f = false;
            Map<String, List<Rule>> map = this.f42427a;
            CharSequence charSequence = this.f42428b;
            int i2 = this.f42430d;
            List<Rule> list = map.get(charSequence.subSequence(i2, i2 + 1));
            int i3 = 1;
            if (list != null) {
                Iterator<Rule> it = list.iterator();
                i = 1;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Rule next = it.next();
                    int length = next.m2258a().length();
                    if (next.m2256a(this.f42428b, this.f42430d)) {
                        this.f42429c.m2264a(next.m2250b(), this.f42431e);
                        this.f42432f = true;
                        i = length;
                        break;
                    }
                    i = length;
                }
            } else {
                i = 1;
            }
            if (this.f42432f) {
                i3 = i;
            }
            this.f42430d += i3;
            return this;
        }

        /* renamed from: d */
        public boolean m2259d() {
            return this.f42432f;
        }
    }

    static {
        f42419a.put(NameType.ASHKENAZI, Collections.unmodifiableSet(new HashSet(Arrays.asList("bar", "ben", "da", "de", "van", "von"))));
        f42419a.put(NameType.SEPHARDIC, Collections.unmodifiableSet(new HashSet(Arrays.asList("al", "el", "da", "dal", "de", "del", "dela", "de la", "della", "des", "di", "do", "dos", "du", "van", "von"))));
        f42419a.put(NameType.GENERIC, Collections.unmodifiableSet(new HashSet(Arrays.asList("da", "dal", "de", "del", "dela", "de la", "della", "des", "di", "do", "dos", "du", "van", "von"))));
    }

    public PhoneticEngine(NameType nameType, RuleType ruleType, boolean z) {
        this(nameType, ruleType, z, 20);
    }

    /* renamed from: a */
    public static String m2271a(Iterable<String> iterable, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = iterable.iterator();
        if (it.hasNext()) {
            sb.append(it.next());
        }
        while (it.hasNext()) {
            sb.append(str);
            sb.append(it.next());
        }
        return sb.toString();
    }

    public PhoneticEngine(NameType nameType, RuleType ruleType, boolean z, int i) {
        if (ruleType != RuleType.RULES) {
            this.f42421c = nameType;
            this.f42422d = ruleType;
            this.f42423e = z;
            this.f42420b = Lang.m2285a(nameType);
            this.f42424f = i;
            return;
        }
        throw new IllegalArgumentException("ruleType must not be " + RuleType.RULES);
    }

    /* renamed from: a */
    public final PhonemeBuilder m2268a(PhonemeBuilder phonemeBuilder, Map<String, List<Rule>> map) {
        if (map == null) {
            throw new NullPointerException("finalRules can not be null");
        } else if (map.isEmpty()) {
            return phonemeBuilder;
        } else {
            TreeMap treeMap = new TreeMap(Rule.Phoneme.f42457a);
            for (Rule.Phoneme phoneme : phonemeBuilder.m2267a()) {
                PhonemeBuilder a = PhonemeBuilder.m2265a(phoneme.m2236b());
                String charSequence = phoneme.m2235c().toString();
                int i = 0;
                while (i < charSequence.length()) {
                    RulesApplication c = new RulesApplication(map, charSequence, a, i, this.f42424f).m2260c();
                    boolean d = c.m2259d();
                    a = c.m2261b();
                    if (!d) {
                        a.m2266a(charSequence.subSequence(i, i + 1));
                    }
                    i = c.m2262a();
                }
                for (Rule.Phoneme phoneme2 : a.m2267a()) {
                    if (treeMap.containsKey(phoneme2)) {
                        Rule.Phoneme a2 = ((Rule.Phoneme) treeMap.remove(phoneme2)).m2238a(phoneme2.m2236b());
                        treeMap.put(a2, a2);
                    } else {
                        treeMap.put(phoneme2, phoneme2);
                    }
                }
            }
            return new PhonemeBuilder(treeMap.keySet(), null);
        }
    }

    /* renamed from: a */
    public String m2270a(String str) {
        return m2269a(str, this.f42420b.m2287a(str));
    }

    /* renamed from: a */
    public String m2269a(String str, Languages.LanguageSet languageSet) {
        String str2;
        String substring;
        String substring2;
        Map<String, List<Rule>> a = Rule.m2251a(this.f42421c, RuleType.RULES, languageSet);
        Map<String, List<Rule>> c = Rule.m2243c(this.f42421c, this.f42422d, "common");
        Map<String, List<Rule>> a2 = Rule.m2251a(this.f42421c, this.f42422d, languageSet);
        String trim = str.toLowerCase(Locale.ENGLISH).replace('-', ' ').trim();
        if (this.f42421c == NameType.GENERIC) {
            if (trim.length() < 2 || !trim.substring(0, 2).equals("d'")) {
                for (String str3 : f42419a.get(this.f42421c)) {
                    if (trim.startsWith(str3 + " ")) {
                        String str4 = str3 + trim.substring(str3.length() + 1);
                        return "(" + m2270a(substring) + ")-(" + m2270a(str4) + ")";
                    }
                }
            } else {
                String str5 = "d" + trim.substring(2);
                return "(" + m2270a(substring2) + ")-(" + m2270a(str5) + ")";
            }
        }
        List<String> asList = Arrays.asList(trim.split("\\s+"));
        ArrayList<String> arrayList = new ArrayList();
        int i = C52771.f42425a[this.f42421c.ordinal()];
        if (i == 1) {
            for (String str6 : asList) {
                String[] split = str6.split("'");
                arrayList.add(split[split.length - 1]);
            }
            arrayList.removeAll(f42419a.get(this.f42421c));
        } else if (i == 2) {
            arrayList.addAll(asList);
            arrayList.removeAll(f42419a.get(this.f42421c));
        } else if (i == 3) {
            arrayList.addAll(asList);
        } else {
            throw new IllegalStateException("Unreachable case: " + this.f42421c);
        }
        if (this.f42423e) {
            str2 = m2271a(arrayList, " ");
        } else if (arrayList.size() == 1) {
            str2 = (String) asList.iterator().next();
        } else {
            StringBuilder sb = new StringBuilder();
            for (String str7 : arrayList) {
                sb.append("-");
                sb.append(m2270a(str7));
            }
            return sb.substring(1);
        }
        PhonemeBuilder a3 = PhonemeBuilder.m2265a(languageSet);
        int i2 = 0;
        while (i2 < str2.length()) {
            RulesApplication c2 = new RulesApplication(a, str2, a3, i2, this.f42424f).m2260c();
            i2 = c2.m2262a();
            a3 = c2.m2261b();
        }
        return m2268a(m2268a(a3, c), a2).m2263b();
    }
}
