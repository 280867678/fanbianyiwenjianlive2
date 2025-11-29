package kotlin.text;

import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.p505i.C19448k;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m10020e = {"Lkotlin/text/MatchGroup;", "", "value", "", "range", "Lkotlin/ranges/IntRange;", "(Ljava/lang/String;Lkotlin/ranges/IntRange;)V", "getRange", "()Lkotlin/ranges/IntRange;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "kotlin-stdlib"})
/* renamed from: kotlin.text.h */
/* loaded from: classes.dex */
public final class C19758h {
    @AbstractC21186d

    /* renamed from: a */
    private final String f60397a;
    @AbstractC21186d

    /* renamed from: b */
    private final C19448k f60398b;

    /* renamed from: a */
    public static /* synthetic */ C19758h m9937a(C19758h hVar, String str, C19448k kVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hVar.f60397a;
        }
        if ((i & 2) != 0) {
            kVar = hVar.f60398b;
        }
        return hVar.m9938a(str, kVar);
    }

    @AbstractC21186d
    /* renamed from: a */
    public final C19758h m9938a(@AbstractC21186d String value, @AbstractC21186d C19448k range) {
        C19563ae.m10736f(value, "value");
        C19563ae.m10736f(range, "range");
        return new C19758h(value, range);
    }

    @AbstractC21186d
    /* renamed from: c */
    public final String m9935c() {
        return this.f60397a;
    }

    @AbstractC21186d
    /* renamed from: d */
    public final C19448k m9934d() {
        return this.f60398b;
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19758h)) {
            return false;
        }
        C19758h hVar = (C19758h) obj;
        return C19563ae.m10758a((Object) this.f60397a, (Object) hVar.f60397a) && C19563ae.m10758a(this.f60398b, hVar.f60398b);
    }

    public int hashCode() {
        String str = this.f60397a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        C19448k kVar = this.f60398b;
        if (kVar != null) {
            i = kVar.hashCode();
        }
        return hashCode + i;
    }

    @AbstractC21186d
    public String toString() {
        return "MatchGroup(value=" + this.f60397a + ", range=" + this.f60398b + ")";
    }

    public C19758h(@AbstractC21186d String value, @AbstractC21186d C19448k range) {
        C19563ae.m10736f(value, "value");
        C19563ae.m10736f(range, "range");
        this.f60397a = value;
        this.f60398b = range;
    }

    @AbstractC21186d
    /* renamed from: a */
    public final String m9939a() {
        return this.f60397a;
    }

    @AbstractC21186d
    /* renamed from: b */
    public final C19448k m9936b() {
        return this.f60398b;
    }
}
