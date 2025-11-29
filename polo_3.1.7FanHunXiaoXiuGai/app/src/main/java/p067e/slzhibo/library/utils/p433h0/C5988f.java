package p067e.slzhibo.library.utils.p433h0;

import com.slzhibo.library.utils.emoji.EmojiTrie;
import com.slzhibo.library.utils.emoji.Fitzpatrick;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: EmojiParser.java */
/* renamed from: e.t.a.i.h0.f */
/* loaded from: classes2.dex */
public class C5988f {

    /* compiled from: EmojiParser.java */
    /* renamed from: e.t.a.i.h0.f$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5989a {
        /* renamed from: a */
        String mo1501a(C5990b bVar);
    }

    /* compiled from: EmojiParser.java */
    /* renamed from: e.t.a.i.h0.f$b */
    /* loaded from: classes2.dex */
    public static class C5990b {

        /* renamed from: a */
        public final Emoji f20086a;

        /* renamed from: b */
        public final Fitzpatrick f20087b;

        /* renamed from: c */
        public final int f20088c;

        public /* synthetic */ C5990b(Emoji bVar, String str, int i, EmojiParser eVar) {
            this(bVar, str, i);
        }

        /* renamed from: a */
        public int m1500a() {
            return this.f20088c + this.f20086a.m1514c().length();
        }

        /* renamed from: b */
        public int m1499b() {
            return this.f20088c;
        }

        /* renamed from: c */
        public int m1498c() {
            return m1500a() + (this.f20087b != null ? 2 : 0);
        }

        public C5990b(Emoji bVar, String str, int i) {
            this.f20086a = bVar;
            this.f20087b = Fitzpatrick.fitzpatrickFromUnicode(str);
            this.f20088c = i;
        }
    }

    static {
        Pattern.compile("(?<=:)\\+?(\\w|\\||\\-)+(?=:)");
    }

    /* renamed from: a */
    public static /* synthetic */ String m1507a(C5990b bVar) {
        return "";
    }

    /* renamed from: a */
    public static String m1505a(String str, AbstractC5989a aVar) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (C5990b bVar : m1506a(str)) {
            sb.append(str.substring(i, bVar.m1499b()));
            sb.append(aVar.mo1501a(bVar));
            i = bVar.m1498c();
        }
        sb.append(str.substring(i));
        return sb.toString();
    }

    /* renamed from: b */
    public static String m1503b(String str) {
        return m1505a(str, C5987a.f20075a);
    }

    /* renamed from: b */
    public static C5990b m1502b(char[] cArr, int i) {
        while (i < cArr.length) {
            int a = m1504a(cArr, i);
            if (a != -1) {
                return new C5990b(EmojiManager.m1509a(new String(cArr, i, a - i)), a + 2 <= cArr.length ? new String(cArr, a, 2) : null, i, null);
            }
            i++;
        }
        return null;
    }

    /* renamed from: a */
    public static List<C5990b> m1506a(String str) {
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            C5990b b = m1502b(charArray, i);
            if (b == null) {
                return arrayList;
            }
            arrayList.add(b);
            i = b.m1498c();
        }
    }

    /* renamed from: a */
    public static int m1504a(char[] cArr, int i) {
        int i2 = -1;
        for (int i3 = i + 1; i3 <= cArr.length; i3++) {
            EmojiTrie.Matches a = EmojiManager.m1508a(Arrays.copyOfRange(cArr, i, i3));
            if (a.exactMatch()) {
                i2 = i3;
            } else if (a.impossibleMatch()) {
                return i2;
            }
        }
        return i2;
    }
}
