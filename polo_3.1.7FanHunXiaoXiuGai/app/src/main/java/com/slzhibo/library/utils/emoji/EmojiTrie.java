package com.slzhibo.library.utils.emoji;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import p067e.slzhibo.library.utils.p433h0.Emoji;

/* loaded from: classes2.dex */
public class EmojiTrie {

    /* renamed from: a */
    public C3141b f9735a = new C3141b();

    /* loaded from: classes2.dex */
    public enum Matches {
        EXACTLY,
        POSSIBLY,
        IMPOSSIBLE;

        public boolean exactMatch() {
            return this == EXACTLY;
        }

        public boolean impossibleMatch() {
            return this == IMPOSSIBLE;
        }
    }

    /* renamed from: com.slzhibo.library.utils.emoji.EmojiTrie$b */
    /* loaded from: classes2.dex */
    public class C3141b {

        /* renamed from: a */
        public Map<Character, C3141b> f9736a;

        /* renamed from: b */
        public Emoji f9737b;

        public C3141b() {
            this.f9736a = new HashMap();
        }

        /* renamed from: c */
        public final boolean m13136c(char c) {
            return this.f9736a.containsKey(Character.valueOf(c));
        }

        /* renamed from: b */
        public final C3141b m13139b(char c) {
            return this.f9736a.get(Character.valueOf(c));
        }

        /* renamed from: a */
        public final void m13141a(Emoji bVar) {
            this.f9737b = bVar;
        }

        /* renamed from: b */
        public final boolean m13140b() {
            return this.f9737b != null;
        }

        /* renamed from: a */
        public final Emoji m13146a() {
            return this.f9737b;
        }

        /* renamed from: a */
        public final void m13145a(char c) {
            this.f9736a.put(Character.valueOf(c), new C3141b());
        }
    }

    public EmojiTrie(Collection<Emoji> collection) {
        char[] charArray;
        for (Emoji bVar : collection) {
            C3141b bVar2 = this.f9735a;
            for (char c : bVar.m1514c().toCharArray()) {
                if (!bVar2.m13136c(c)) {
                    bVar2.m13145a(c);
                }
                bVar2 = bVar2.m13139b(c);
            }
            bVar2.m13141a(bVar);
        }
    }

    /* renamed from: a */
    public Matches m13147a(char[] cArr) {
        if (cArr == null) {
            return Matches.POSSIBLY;
        }
        C3141b bVar = this.f9735a;
        for (char c : cArr) {
            if (!bVar.m13136c(c)) {
                return Matches.IMPOSSIBLE;
            }
            bVar = bVar.m13139b(c);
        }
        return bVar.m13140b() ? Matches.EXACTLY : Matches.POSSIBLY;
    }

    /* renamed from: a */
    public Emoji m13148a(String str) {
        char[] charArray;
        C3141b bVar = this.f9735a;
        for (char c : str.toCharArray()) {
            if (!bVar.m13136c(c)) {
                return null;
            }
            bVar = bVar.m13139b(c);
        }
        return bVar.m13146a();
    }
}
