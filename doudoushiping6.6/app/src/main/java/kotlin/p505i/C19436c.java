package kotlin.p505i;

import com.google.android.exoplayer2.text.p214f.C6639b;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19599u;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0015B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0011\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0096\u0002J\u0013\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, m10020e = {"Lkotlin/ranges/CharRange;", "Lkotlin/ranges/CharProgression;", "Lkotlin/ranges/ClosedRange;", "", C6639b.f21503L, "endInclusive", "(CC)V", "getEndInclusive", "()Ljava/lang/Character;", "getStart", "contains", "", "value", "equals", "other", "", "hashCode", "", "isEmpty", "toString", "", "Companion", "kotlin-stdlib"})
/* renamed from: kotlin.i.c */
/* loaded from: classes.dex */
public final class C19436c extends C19433a implements AbstractC19442g<Character> {

    /* renamed from: b */
    public static final C19437a f59992b = new C19437a(null);
    @AbstractC21186d

    /* renamed from: c */
    private static final C19436c f59993c = new C19436c((char) 1, (char) 0);

    public C19436c(char c, char c2) {
        super(c, c2, 1);
    }

    @Override // kotlin.p505i.AbstractC19442g
    /* renamed from: a */
    public /* synthetic */ boolean mo11036a(Character ch) {
        return m11217a(ch.charValue());
    }

    @AbstractC21186d
    /* renamed from: f */
    public Character mo11033g() {
        return Character.valueOf(m11223a());
    }

    @AbstractC21186d
    /* renamed from: h */
    public Character mo11031i() {
        return Character.valueOf(m11222b());
    }

    /* renamed from: a */
    public boolean m11217a(char c) {
        return m11223a() <= c && c <= m11222b();
    }

    @Override // kotlin.p505i.C19433a, kotlin.p505i.AbstractC19442g
    /* renamed from: e */
    public boolean mo11035e() {
        return m11223a() > m11222b();
    }

    @Override // kotlin.p505i.C19433a
    public boolean equals(@AbstractC21187e Object obj) {
        if (obj instanceof C19436c) {
            if (!mo11035e() || !((C19436c) obj).mo11035e()) {
                C19436c cVar = (C19436c) obj;
                if (!(m11223a() == cVar.m11223a() && m11222b() == cVar.m11222b())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlin.p505i.C19433a
    public int hashCode() {
        if (mo11035e()) {
            return -1;
        }
        return (m11223a() * 31) + m11222b();
    }

    @Override // kotlin.p505i.C19433a
    @AbstractC21186d
    public String toString() {
        return m11223a() + ".." + m11222b();
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m10020e = {"Lkotlin/ranges/CharRange$Companion;", "", "()V", "EMPTY", "Lkotlin/ranges/CharRange;", "getEMPTY", "()Lkotlin/ranges/CharRange;", "kotlin-stdlib"})
    /* renamed from: kotlin.i.c$a */
    /* loaded from: classes.dex */
    public static final class C19437a {
        private C19437a() {
        }

        public /* synthetic */ C19437a(C19599u uVar) {
            this();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final C19436c m11213a() {
            return C19436c.f59993c;
        }
    }
}
