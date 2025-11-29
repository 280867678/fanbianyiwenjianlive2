package com.robinhood.ticker;

import com.robinhood.ticker.TickerView;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.robinhood.ticker.c */
/* loaded from: classes.dex */
class TickerCharacterList {

    /* renamed from: a */
    private final int f17524a;

    /* renamed from: b */
    private final char[] f17525b;

    /* renamed from: c */
    private final Map<Character, Integer> f17526c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TickerCharacterList(String str) {
        int i = 0;
        if (!str.contains(Character.toString((char) 0))) {
            char[] charArray = str.toCharArray();
            int length = charArray.length;
            this.f17524a = length;
            this.f17526c = new HashMap(length);
            for (int i2 = 0; i2 < length; i2++) {
                this.f17526c.put(Character.valueOf(charArray[i2]), Integer.valueOf(i2));
            }
            this.f17525b = new char[(length * 2) + 1];
            this.f17525b[0] = 0;
            while (i < length) {
                char[] cArr = this.f17525b;
                int i3 = i + 1;
                cArr[i3] = charArray[i];
                cArr[length + 1 + i] = charArray[i];
                i = i3;
            }
            return;
        }
        throw new IllegalArgumentException("You cannot include TickerUtils.EMPTY_CHAR in the character list.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C3768a m6609a(char c, char c2, TickerView.EnumC3763a aVar) {
        int a = m6610a(c);
        int a2 = m6610a(c2);
        if (a < 0 || a2 < 0) {
            return null;
        }
        switch (aVar) {
            case DOWN:
                if (c2 != 0) {
                    if (a2 < a) {
                        a2 += this.f17524a;
                        break;
                    }
                } else {
                    a2 = this.f17525b.length;
                    break;
                }
                break;
            case UP:
                if (a < a2) {
                    a += this.f17524a;
                    break;
                }
                break;
            case ANY:
                if (!(c == 0 || c2 == 0)) {
                    if (a2 >= a) {
                        if (a < a2) {
                            int i = a2 - a;
                            int i2 = this.f17524a;
                            if ((i2 - a2) + a < i) {
                                a += i2;
                                break;
                            }
                        }
                    } else {
                        int i3 = a - a2;
                        int i4 = this.f17524a;
                        if ((i4 - a) + a2 < i3) {
                            a2 += i4;
                            break;
                        }
                    }
                }
                break;
        }
        return new C3768a(a, a2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Set<Character> m6611a() {
        return this.f17526c.keySet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public char[] m6608b() {
        return this.f17525b;
    }

    /* renamed from: a */
    private int m6610a(char c) {
        if (c == 0) {
            return 0;
        }
        if (this.f17526c.containsKey(Character.valueOf(c))) {
            return this.f17526c.get(Character.valueOf(c)).intValue() + 1;
        }
        return -1;
    }

    /* compiled from: TickerCharacterList.java */
    /* renamed from: com.robinhood.ticker.c$a */
    /* loaded from: classes.dex */
    class C3768a {

        /* renamed from: a */
        final int f17528a;

        /* renamed from: b */
        final int f17529b;

        public C3768a(int i, int i2) {
            this.f17528a = i;
            this.f17529b = i2;
        }
    }
}
