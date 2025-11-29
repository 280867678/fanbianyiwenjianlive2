package org.apache.commons.codec.language.p394bm;

import java.io.InputStream;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Set;

/* renamed from: org.apache.commons.codec.language.bm.Languages */
/* loaded from: classes3.dex */
public class Languages {

    /* renamed from: a */
    public static final Map<NameType, Languages> f42409a = new EnumMap(NameType.class);

    /* renamed from: b */
    public static final LanguageSet f42410b;

    /* renamed from: c */
    public static final LanguageSet f42411c;

    /* renamed from: d */
    public final Set<String> f42412d;

    /* renamed from: org.apache.commons.codec.language.bm.Languages$LanguageSet */
    /* loaded from: classes3.dex */
    public static abstract class LanguageSet {
        /* renamed from: a */
        public static LanguageSet m2277a(Set<String> set) {
            return set.isEmpty() ? Languages.f42410b : new SomeLanguages(set);
        }

        /* renamed from: a */
        public abstract String mo2276a();

        /* renamed from: a */
        public abstract LanguageSet mo2275a(LanguageSet languageSet);

        /* renamed from: b */
        public abstract LanguageSet mo2273b(LanguageSet languageSet);

        /* renamed from: b */
        public abstract boolean mo2274b();

        /* renamed from: c */
        public abstract boolean mo2272c();
    }

    /* renamed from: org.apache.commons.codec.language.bm.Languages$SomeLanguages */
    /* loaded from: classes3.dex */
    public static final class SomeLanguages extends LanguageSet {

        /* renamed from: a */
        public final Set<String> f42413a;

        @Override // org.apache.commons.codec.language.p394bm.Languages.LanguageSet
        /* renamed from: a */
        public String mo2276a() {
            return this.f42413a.iterator().next();
        }

        @Override // org.apache.commons.codec.language.p394bm.Languages.LanguageSet
        /* renamed from: b */
        public boolean mo2274b() {
            return this.f42413a.isEmpty();
        }

        @Override // org.apache.commons.codec.language.p394bm.Languages.LanguageSet
        /* renamed from: c */
        public boolean mo2272c() {
            return this.f42413a.size() == 1;
        }

        public String toString() {
            return "Languages(" + this.f42413a.toString() + ")";
        }

        public SomeLanguages(Set<String> set) {
            this.f42413a = Collections.unmodifiableSet(set);
        }

        @Override // org.apache.commons.codec.language.p394bm.Languages.LanguageSet
        /* renamed from: a */
        public LanguageSet mo2275a(LanguageSet languageSet) {
            if (languageSet == Languages.f42410b) {
                return this;
            }
            if (languageSet == Languages.f42411c) {
                return languageSet;
            }
            HashSet hashSet = new HashSet(this.f42413a);
            for (String str : ((SomeLanguages) languageSet).f42413a) {
                hashSet.add(str);
            }
            return LanguageSet.m2277a(hashSet);
        }

        @Override // org.apache.commons.codec.language.p394bm.Languages.LanguageSet
        /* renamed from: b */
        public LanguageSet mo2273b(LanguageSet languageSet) {
            if (languageSet == Languages.f42410b) {
                return languageSet;
            }
            if (languageSet == Languages.f42411c) {
                return this;
            }
            SomeLanguages someLanguages = (SomeLanguages) languageSet;
            HashSet hashSet = new HashSet(Math.min(this.f42413a.size(), someLanguages.f42413a.size()));
            for (String str : this.f42413a) {
                if (someLanguages.f42413a.contains(str)) {
                    hashSet.add(str);
                }
            }
            return LanguageSet.m2277a(hashSet);
        }
    }

    static {
        NameType[] values;
        for (NameType nameType : NameType.values()) {
            f42409a.put(nameType, m2280a(m2278b(nameType)));
        }
        f42410b = new LanguageSet() { // from class: org.apache.commons.codec.language.bm.Languages.1
            @Override // org.apache.commons.codec.language.p394bm.Languages.LanguageSet
            /* renamed from: a */
            public String mo2276a() {
                throw new NoSuchElementException("Can't fetch any language from the empty language set.");
            }

            @Override // org.apache.commons.codec.language.p394bm.Languages.LanguageSet
            /* renamed from: a */
            public LanguageSet mo2275a(LanguageSet languageSet) {
                return languageSet;
            }

            @Override // org.apache.commons.codec.language.p394bm.Languages.LanguageSet
            /* renamed from: b */
            public LanguageSet mo2273b(LanguageSet languageSet) {
                return this;
            }

            @Override // org.apache.commons.codec.language.p394bm.Languages.LanguageSet
            /* renamed from: b */
            public boolean mo2274b() {
                return true;
            }

            @Override // org.apache.commons.codec.language.p394bm.Languages.LanguageSet
            /* renamed from: c */
            public boolean mo2272c() {
                return false;
            }

            public String toString() {
                return "NO_LANGUAGES";
            }
        };
        f42411c = new LanguageSet() { // from class: org.apache.commons.codec.language.bm.Languages.2
            @Override // org.apache.commons.codec.language.p394bm.Languages.LanguageSet
            /* renamed from: a */
            public String mo2276a() {
                throw new NoSuchElementException("Can't fetch any language from the any language set.");
            }

            @Override // org.apache.commons.codec.language.p394bm.Languages.LanguageSet
            /* renamed from: a */
            public LanguageSet mo2275a(LanguageSet languageSet) {
                return languageSet;
            }

            @Override // org.apache.commons.codec.language.p394bm.Languages.LanguageSet
            /* renamed from: b */
            public LanguageSet mo2273b(LanguageSet languageSet) {
                return languageSet;
            }

            @Override // org.apache.commons.codec.language.p394bm.Languages.LanguageSet
            /* renamed from: b */
            public boolean mo2274b() {
                return false;
            }

            @Override // org.apache.commons.codec.language.p394bm.Languages.LanguageSet
            /* renamed from: c */
            public boolean mo2272c() {
                return false;
            }

            public String toString() {
                return "ANY_LANGUAGE";
            }
        };
    }

    public Languages(Set<String> set) {
        this.f42412d = set;
    }

    /* renamed from: a */
    public static Languages m2279a(NameType nameType) {
        return f42409a.get(nameType);
    }

    /* renamed from: b */
    public static String m2278b(NameType nameType) {
        return String.format("org/apache/commons/codec/language/bm/%s_languages.txt", nameType.getName());
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public static Languages m2280a(String str) {
        HashSet hashSet = new HashSet();
        InputStream resourceAsStream = Languages.class.getClassLoader().getResourceAsStream(str);
        if (resourceAsStream != null) {
            Scanner scanner = new Scanner(resourceAsStream, "UTF-8");
            while (true) {
                boolean z = false;
                while (scanner.hasNextLine()) {
                    try {
                        String trim = scanner.nextLine().trim();
                        if (z) {
                            if (trim.endsWith("*/")) {
                                break;
                            }
                        } else if (trim.startsWith("/*")) {
                            z = true;
                        } else if (trim.length() > 0) {
                            hashSet.add(trim);
                        }
                    } catch (Throwable th) {
                        scanner.close();
                        throw th;
                    }
                }
                scanner.close();
                return new Languages(Collections.unmodifiableSet(hashSet));
            }
        }
        throw new IllegalArgumentException("Unable to resolve required resource: " + str);
    }

    /* renamed from: a */
    public Set<String> m2281a() {
        return this.f42412d;
    }
}
