package com.limit.cache.p348ui.page.chat.emoji;

/* renamed from: com.limit.cache.ui.page.chat.emoji.a */
/* loaded from: classes.dex */
public class C5981a {

    /* renamed from: a */
    private int f24259a;

    /* renamed from: b */
    private int f24260b;

    /* renamed from: a */
    public static String m6807a(int i) {
        return new String(Character.toChars(i));
    }

    /* renamed from: b */
    public int m6806b() {
        return this.f24259a;
    }

    /* renamed from: c */
    public String m6805c() {
        return m6807a(this.f24260b);
    }

    /* renamed from: d */
    public void m6804d(int i) {
        this.f24259a = i;
    }

    /* renamed from: e */
    public void m6803e(int i) {
        this.f24260b = i;
    }

    public String toString() {
        return "EmojiBean{id=" + this.f24259a + ", unicodeInt=" + this.f24260b + '}';
    }
}
