package c.g.a.a;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CdnModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private int f2828a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f2829b;

    public a(int i, @NotNull String ts) {
        Intrinsics.checkParameterIsNotNull(ts, "ts");
        this.f2828a = i;
        this.f2829b = ts;
    }

    public static /* synthetic */ a a(a aVar, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = aVar.f2828a;
        }
        if ((i2 & 2) != 0) {
            str = aVar.f2829b;
        }
        return aVar.a(i, str);
    }

    public final int a() {
        return this.f2828a;
    }

    @NotNull
    public final a a(int i, @NotNull String ts) {
        Intrinsics.checkParameterIsNotNull(ts, "ts");
        return new a(i, ts);
    }

    public final void a(int i) {
        this.f2828a = i;
    }

    @NotNull
    public final String b() {
        return this.f2829b;
    }

    public final int c() {
        return this.f2828a;
    }

    @NotNull
    public final String d() {
        return this.f2829b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (!(this.f2828a == aVar.f2828a) || !Intrinsics.areEqual(this.f2829b, aVar.f2829b)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.f2828a * 31;
        String str = this.f2829b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CdnModel(id=" + this.f2828a + ", ts=" + this.f2829b + ")";
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f2829b = str;
    }
}
