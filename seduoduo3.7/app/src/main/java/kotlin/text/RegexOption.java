package kotlin.text;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: Regex.kt */
/* loaded from: classes.dex */
public enum RegexOption implements FlagEnum {
    IGNORE_CASE(2, 0, 2, null),
    MULTILINE(8, 0, 2, null),
    LITERAL(16, 0, 2, null),
    UNIX_LINES(1, 0, 2, null),
    COMMENTS(4, 0, 2, null),
    DOT_MATCHES_ALL(32, 0, 2, null),
    CANON_EQ(128, 0, 2, null);
    

    /* renamed from: i */
    public final int f40943i;

    /* renamed from: j */
    public final int f40944j;

    RegexOption(int i, int i2) {
        this.f40943i = i;
        this.f40944j = i2;
    }

    @Override // kotlin.text.FlagEnum
    /* renamed from: c */
    public int mo3716c() {
        return this.f40944j;
    }

    @Override // kotlin.text.FlagEnum
    public int getValue() {
        return this.f40943i;
    }

    /* synthetic */ RegexOption(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? i : i2);
    }
}
