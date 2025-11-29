package e.t.a.i.h0;

import com.slzhibo.library.utils.emoji.EmojiTrie;
import com.slzhibo.library.utils.emoji.Fitzpatrick;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: EmojiParser.java */
/* loaded from: classes2.dex */
public class f {

    /* compiled from: EmojiParser.java */
    /* loaded from: classes2.dex */
    public interface a {
        String a(b bVar);
    }

    /* compiled from: EmojiParser.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final e.t.a.i.h0.b f13884a;

        /* renamed from: b  reason: collision with root package name */
        public final Fitzpatrick f13885b;

        /* renamed from: c  reason: collision with root package name */
        public final int f13886c;

        public /* synthetic */ b(e.t.a.i.h0.b bVar, String str, int i2, e eVar) {
            this(bVar, str, i2);
        }

        public int a() {
            return this.f13886c + this.f13884a.c().length();
        }

        public int b() {
            return this.f13886c;
        }

        public int c() {
            return a() + (this.f13885b != null ? 2 : 0);
        }

        public b(e.t.a.i.h0.b bVar, String str, int i2) {
            this.f13884a = bVar;
            this.f13885b = Fitzpatrick.fitzpatrickFromUnicode(str);
            this.f13886c = i2;
        }
    }

    static {
        Pattern.compile("(?<=:)\\+?(\\w|\\||\\-)+(?=:)");
    }

    public static /* synthetic */ String a(b bVar) {
        return "";
    }

    public static String a(String str, a aVar) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (b bVar : a(str)) {
            sb.append(str.substring(i2, bVar.b()));
            sb.append(aVar.a(bVar));
            i2 = bVar.c();
        }
        sb.append(str.substring(i2));
        return sb.toString();
    }

    public static String b(String str) {
        return a(str, e.t.a.i.h0.a.f13873a);
    }

    public static b b(char[] cArr, int i2) {
        while (i2 < cArr.length) {
            int a2 = a(cArr, i2);
            if (a2 != -1) {
                return new b(d.a(new String(cArr, i2, a2 - i2)), a2 + 2 <= cArr.length ? new String(cArr, a2, 2) : null, i2, null);
            }
            i2++;
        }
        return null;
    }

    public static List<b> a(String str) {
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            b b2 = b(charArray, i2);
            if (b2 == null) {
                return arrayList;
            }
            arrayList.add(b2);
            i2 = b2.c();
        }
    }

    public static int a(char[] cArr, int i2) {
        int i3 = -1;
        for (int i4 = i2 + 1; i4 <= cArr.length; i4++) {
            EmojiTrie.Matches a2 = d.a(Arrays.copyOfRange(cArr, i2, i4));
            if (a2.exactMatch()) {
                i3 = i4;
            } else if (a2.impossibleMatch()) {
                return i3;
            }
        }
        return i3;
    }
}
