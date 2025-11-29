package p044b.p052f;

import p044b.p047c.p049b.DefaultConstructorMarker;

/* compiled from: Regex.kt */
/* renamed from: b.f.g */
/* loaded from: classes.dex */
public enum EnumC0822g implements Regex {
    IGNORE_CASE(2, 0, 2, null),
    MULTILINE(8, 0, 2, null),
    LITERAL(16, 0, 2, null),
    UNIX_LINES(1, 0, 2, null),
    COMMENTS(4, 0, 2, null),
    DOT_MATCHES_ALL(32, 0, 2, null),
    CANON_EQ(128, 0, 2, null);
    

    /* renamed from: i */
    private final int f4394i;

    /* renamed from: j */
    private final int f4395j;

    EnumC0822g(int i, int i2) {
        this.f4394i = i;
        this.f4395j = i2;
    }

    /* synthetic */ EnumC0822g(int i, int i2, int i3, DefaultConstructorMarker bVar) {
        this(i, (i3 & 2) != 0 ? i : i2);
    }

    @Override // p044b.p052f.Regex
    /* renamed from: a */
    public int mo21598a() {
        return this.f4394i;
    }

    @Override // p044b.p052f.Regex
    /* renamed from: b */
    public int mo21597b() {
        return this.f4395j;
    }
}
