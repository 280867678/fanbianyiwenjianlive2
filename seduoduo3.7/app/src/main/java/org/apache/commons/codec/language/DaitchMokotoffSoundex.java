package org.apache.commons.codec.language;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* loaded from: classes3.dex */
public class DaitchMokotoffSoundex implements StringEncoder {

    /* renamed from: a */
    public static final Map<Character, List<Rule>> f42355a = new HashMap();

    /* renamed from: b */
    public static final Map<Character, Character> f42356b = new HashMap();

    /* renamed from: c */
    public final boolean f42357c;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class Branch {

        /* renamed from: a */
        public final StringBuilder f42358a;

        /* renamed from: b */
        public String f42359b;

        /* renamed from: c */
        public String f42360c;

        /* renamed from: a */
        public Branch m2361a() {
            Branch branch = new Branch();
            branch.f42358a.append(toString());
            branch.f42360c = this.f42360c;
            return branch;
        }

        /* renamed from: b */
        public void m2359b() {
            while (this.f42358a.length() < 6) {
                this.f42358a.append('0');
                this.f42359b = null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Branch)) {
                return false;
            }
            return toString().equals(((Branch) obj).toString());
        }

        public int hashCode() {
            return toString().hashCode();
        }

        public String toString() {
            if (this.f42359b == null) {
                this.f42359b = this.f42358a.toString();
            }
            return this.f42359b;
        }

        public Branch() {
            this.f42358a = new StringBuilder();
            this.f42360c = null;
            this.f42359b = null;
        }

        /* renamed from: a */
        public void m2360a(String str, boolean z) {
            String str2 = this.f42360c;
            if ((str2 == null || !str2.endsWith(str) || z) && this.f42358a.length() < 6) {
                this.f42358a.append(str);
                if (this.f42358a.length() > 6) {
                    StringBuilder sb = this.f42358a;
                    sb.delete(6, sb.length());
                }
                this.f42359b = null;
            }
            this.f42360c = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class Rule {

        /* renamed from: a */
        public final String f42361a;

        /* renamed from: b */
        public final String[] f42362b;

        /* renamed from: c */
        public final String[] f42363c;

        /* renamed from: d */
        public final String[] f42364d;

        public Rule(String str, String str2, String str3, String str4) {
            this.f42361a = str;
            this.f42362b = str2.split("\\|");
            this.f42363c = str3.split("\\|");
            this.f42364d = str4.split("\\|");
        }

        /* renamed from: a */
        public final boolean m2357a(char c) {
            return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
        }

        public String toString() {
            return String.format("%s=(%s,%s,%s)", this.f42361a, Arrays.asList(this.f42362b), Arrays.asList(this.f42363c), Arrays.asList(this.f42364d));
        }

        /* renamed from: a */
        public int m2358a() {
            return this.f42361a.length();
        }

        /* renamed from: a */
        public String[] m2355a(String str, boolean z) {
            if (z) {
                return this.f42362b;
            }
            int a = m2358a();
            if (a < str.length() ? m2357a(str.charAt(a)) : false) {
                return this.f42363c;
            }
            return this.f42364d;
        }

        /* renamed from: a */
        public boolean m2356a(String str) {
            return str.startsWith(this.f42361a);
        }
    }

    /* JADX WARN: Finally extract failed */
    static {
        InputStream resourceAsStream = DaitchMokotoffSoundex.class.getClassLoader().getResourceAsStream("org/apache/commons/codec/language/dmrules.txt");
        if (resourceAsStream != null) {
            Scanner scanner = new Scanner(resourceAsStream, "UTF-8");
            try {
                m2365a(scanner, "org/apache/commons/codec/language/dmrules.txt", f42355a, f42356b);
                scanner.close();
                for (Map.Entry<Character, List<Rule>> entry : f42355a.entrySet()) {
                    Collections.sort(entry.getValue(), new Comparator<Rule>() { // from class: org.apache.commons.codec.language.DaitchMokotoffSoundex.1
                        /* renamed from: a */
                        public int compare(Rule rule, Rule rule2) {
                            return rule2.m2358a() - rule.m2358a();
                        }
                    });
                }
            } catch (Throwable th) {
                scanner.close();
                throw th;
            }
        } else {
            throw new IllegalArgumentException("Unable to load resource: org/apache/commons/codec/language/dmrules.txt");
        }
    }

    public DaitchMokotoffSoundex() {
        this(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0091, code lost:
        throw new java.lang.IllegalArgumentException("Malformed folding statement - patterns are not single characters: " + r4 + " in " + r12);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m2365a(java.util.Scanner r11, java.lang.String r12, java.util.Map<java.lang.Character, java.util.List<org.apache.commons.codec.language.DaitchMokotoffSoundex.Rule>> r13, java.util.Map<java.lang.Character, java.lang.Character> r14) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.DaitchMokotoffSoundex.m2365a(java.util.Scanner, java.lang.String, java.util.Map, java.util.Map):void");
    }

    /* renamed from: c */
    public static String m2363c(String str) {
        if (str.startsWith("\"")) {
            str = str.substring(1);
        }
        return str.endsWith("\"") ? str.substring(0, str.length() - 1) : str;
    }

    /* renamed from: b */
    public final String m2364b(String str) {
        char[] charArray;
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (!Character.isWhitespace(c)) {
                char lowerCase = Character.toLowerCase(c);
                if (this.f42357c && f42356b.containsKey(Character.valueOf(lowerCase))) {
                    lowerCase = f42356b.get(Character.valueOf(lowerCase)).charValue();
                }
                sb.append(lowerCase);
            }
        }
        return sb.toString();
    }

    public DaitchMokotoffSoundex(boolean z) {
        this.f42357c = z;
    }

    @Override // org.apache.commons.codec.Encoder
    /* renamed from: a */
    public Object mo2214a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return mo2213a((String) obj);
        }
        throw new EncoderException("Parameter supplied to DaitchMokotoffSoundex encode is not of type java.lang.String");
    }

    @Override // org.apache.commons.codec.StringEncoder
    /* renamed from: a */
    public String mo2213a(String str) {
        if (str == null) {
            return null;
        }
        return m2366a(str, false)[0];
    }

    /* renamed from: a */
    public final String[] m2366a(String str, boolean z) {
        String str2;
        int i;
        String str3;
        if (str == null) {
            return null;
        }
        String b = m2364b(str);
        LinkedHashSet<Branch> linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new Branch());
        int i2 = 0;
        char c = 0;
        while (i2 < b.length()) {
            char charAt = b.charAt(i2);
            if (!Character.isWhitespace(charAt)) {
                String substring = b.substring(i2);
                List<Rule> list = f42355a.get(Character.valueOf(charAt));
                if (list != null) {
                    List arrayList = z ? new ArrayList() : Collections.EMPTY_LIST;
                    Iterator<Rule> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str2 = b;
                            i = 1;
                            break;
                        }
                        Rule next = it.next();
                        if (next.m2356a(substring)) {
                            if (z) {
                                arrayList.clear();
                            }
                            String[] a = next.m2355a(substring, c == 0);
                            boolean z2 = a.length > 1 && z;
                            for (Branch branch : linkedHashSet) {
                                int length = a.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= length) {
                                        str3 = b;
                                        break;
                                    }
                                    String str4 = a[i3];
                                    Branch a2 = z2 ? branch.m2361a() : branch;
                                    str3 = b;
                                    a2.m2360a(str4, (c == 'm' && charAt == 'n') || (c == 'n' && charAt == 'm'));
                                    if (z) {
                                        arrayList.add(a2);
                                        i3++;
                                        b = str3;
                                    }
                                }
                                b = str3;
                            }
                            str2 = b;
                            if (z) {
                                linkedHashSet.clear();
                                linkedHashSet.addAll(arrayList);
                            }
                            i = 1;
                            i2 += next.m2358a() - 1;
                        }
                    }
                    c = charAt;
                    i2 += i;
                    b = str2;
                }
            }
            str2 = b;
            i = 1;
            i2 += i;
            b = str2;
        }
        String[] strArr = new String[linkedHashSet.size()];
        int i4 = 0;
        for (Branch branch2 : linkedHashSet) {
            branch2.m2359b();
            i4++;
            strArr[i4] = branch2.toString();
        }
        return strArr;
    }
}
