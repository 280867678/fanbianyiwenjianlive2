package com.amap.api.p213a.p214a;

import java.util.Locale;
import java.util.Random;

/* renamed from: com.amap.api.a.a.ee */
/* loaded from: classes.dex */
public class RandomUtil {

    /* renamed from: a */
    private static String f9428a = "0123456789";

    /* renamed from: a */
    public static String m15480a() {
        Random random = new Random();
        String format = String.format(Locale.US, "%05d", Integer.valueOf(random.nextInt(10)));
        int nextInt = random.nextInt(10);
        int nextInt2 = random.nextInt(100);
        String a = new C2043a(f9428a, nextInt2).m15477a(nextInt, format);
        return a + String.format(Locale.US, "%01d", Integer.valueOf(nextInt)) + String.format(Locale.US, "%02d", Integer.valueOf(nextInt2));
    }

    /* compiled from: RandomUtil.java */
    /* renamed from: com.amap.api.a.a.ee$a */
    /* loaded from: classes.dex */
    static class C2043a {

        /* renamed from: a */
        private String f9429a;

        /* renamed from: b */
        private int f9430b;

        /* renamed from: c */
        private int f9431c;

        public C2043a(String str, int i) {
            this.f9430b = 1103515245;
            this.f9431c = 12345;
            this.f9429a = m15475a(str, i, str.length());
        }

        public C2043a() {
            this(11);
        }

        public C2043a(int i) {
            this("ABCDEFGHIJKLMNOPQRSTUVWXYZ", i);
        }

        /* renamed from: a */
        public char m15476a(int i, boolean z) {
            int length = this.f9429a.length();
            if (z) {
                i = length - i;
            }
            return this.f9429a.charAt(i);
        }

        /* renamed from: a */
        public int m15479a(char c, boolean z) {
            int length = this.f9429a.length();
            int indexOf = this.f9429a.indexOf(c);
            return z ? length - indexOf : indexOf;
        }

        /* renamed from: a */
        public int m15478a(int i) {
            return (int) (((i * this.f9430b) + this.f9431c) & 2147483647L);
        }

        /* renamed from: a */
        public String m15475a(String str, int i, int i2) {
            StringBuffer stringBuffer = new StringBuffer(str);
            int length = str.length();
            for (int i3 = 0; i3 < i2; i3++) {
                int a = m15478a(i);
                int i4 = a % length;
                i = m15478a(a);
                int i5 = i % length;
                char charAt = stringBuffer.charAt(i4);
                stringBuffer.setCharAt(i4, stringBuffer.charAt(i5));
                stringBuffer.setCharAt(i5, charAt);
            }
            return stringBuffer.toString();
        }

        /* renamed from: a */
        public String m15474a(boolean z, int i, String str) {
            StringBuilder sb = new StringBuilder();
            int length = this.f9429a.length();
            int length2 = str.length();
            for (int i2 = 0; i2 < length2; i2++) {
                int a = m15479a(str.charAt(i2), z);
                if (a < 0) {
                    break;
                }
                sb.append(m15476a(((a + i) + i2) % length, z));
            }
            if (sb.length() == length2) {
                return sb.toString();
            }
            return null;
        }

        /* renamed from: a */
        public String m15477a(int i, String str) {
            return m15474a(false, i, str);
        }
    }
}
