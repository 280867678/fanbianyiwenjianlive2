package kotlin.text;

import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.p505i.C19448k;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0001\u0017J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0000H&R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0013\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m10020e = {"Lkotlin/text/MatchResult;", "", "destructured", "Lkotlin/text/MatchResult$Destructured;", "getDestructured", "()Lkotlin/text/MatchResult$Destructured;", "groupValues", "", "", "getGroupValues", "()Ljava/util/List;", "groups", "Lkotlin/text/MatchGroupCollection;", "getGroups", "()Lkotlin/text/MatchGroupCollection;", "range", "Lkotlin/ranges/IntRange;", "getRange", "()Lkotlin/ranges/IntRange;", "value", "getValue", "()Ljava/lang/String;", "next", "Destructured", "kotlin-stdlib"})
/* renamed from: kotlin.text.k */
/* loaded from: classes.dex */
public interface AbstractC19761k {
    @AbstractC21186d
    /* renamed from: a */
    C19448k mo9920a();

    @AbstractC21186d
    /* renamed from: b */
    String mo9918b();

    @AbstractC21186d
    /* renamed from: c */
    AbstractC19759i mo9917c();

    @AbstractC21186d
    /* renamed from: d */
    List<String> mo9916d();

    @AbstractC21186d
    /* renamed from: e */
    C19763b mo9915e();

    @AbstractC21187e
    /* renamed from: f */
    AbstractC19761k mo9914f();

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3})
    /* renamed from: kotlin.text.k$a */
    /* loaded from: classes.dex */
    public static final class C19762a {
        @AbstractC21186d
        /* renamed from: a */
        public static C19763b m9933a(AbstractC19761k kVar) {
            return new C19763b(kVar);
        }
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bH\u0087\nJ\t\u0010\t\u001a\u00020\bH\u0087\nJ\t\u0010\n\u001a\u00020\bH\u0087\nJ\t\u0010\u000b\u001a\u00020\bH\u0087\nJ\t\u0010\f\u001a\u00020\bH\u0087\nJ\t\u0010\r\u001a\u00020\bH\u0087\nJ\t\u0010\u000e\u001a\u00020\bH\u0087\nJ\t\u0010\u000f\u001a\u00020\bH\u0087\nJ\t\u0010\u0010\u001a\u00020\bH\u0087\nJ\t\u0010\u0011\u001a\u00020\bH\u0087\nJ\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, m10020e = {"Lkotlin/text/MatchResult$Destructured;", "", "match", "Lkotlin/text/MatchResult;", "(Lkotlin/text/MatchResult;)V", "getMatch", "()Lkotlin/text/MatchResult;", "component1", "", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "toList", "", "kotlin-stdlib"})
    /* renamed from: kotlin.text.k$b */
    /* loaded from: classes.dex */
    public static final class C19763b {
        @AbstractC21186d

        /* renamed from: a */
        private final AbstractC19761k f60399a;

        public C19763b(@AbstractC21186d AbstractC19761k match) {
            C19563ae.m10736f(match, "match");
            this.f60399a = match;
        }

        @AbstractC21186d
        /* renamed from: b */
        public final AbstractC19761k m9931b() {
            return this.f60399a;
        }

        @AbstractC19477f
        /* renamed from: c */
        private final String m9930c() {
            return m9931b().mo9916d().get(1);
        }

        @AbstractC19477f
        /* renamed from: d */
        private final String m9929d() {
            return m9931b().mo9916d().get(2);
        }

        @AbstractC19477f
        /* renamed from: e */
        private final String m9928e() {
            return m9931b().mo9916d().get(3);
        }

        @AbstractC19477f
        /* renamed from: f */
        private final String m9927f() {
            return m9931b().mo9916d().get(4);
        }

        @AbstractC19477f
        /* renamed from: g */
        private final String m9926g() {
            return m9931b().mo9916d().get(5);
        }

        @AbstractC19477f
        /* renamed from: h */
        private final String m9925h() {
            return m9931b().mo9916d().get(6);
        }

        @AbstractC19477f
        /* renamed from: i */
        private final String m9924i() {
            return m9931b().mo9916d().get(7);
        }

        @AbstractC19477f
        /* renamed from: j */
        private final String m9923j() {
            return m9931b().mo9916d().get(8);
        }

        @AbstractC19477f
        /* renamed from: k */
        private final String m9922k() {
            return m9931b().mo9916d().get(9);
        }

        @AbstractC19477f
        /* renamed from: l */
        private final String m9921l() {
            return m9931b().mo9916d().get(10);
        }

        @AbstractC21186d
        /* renamed from: a */
        public final List<String> m9932a() {
            return this.f60399a.mo9916d().subList(1, this.f60399a.mo9916d().size());
        }
    }
}
