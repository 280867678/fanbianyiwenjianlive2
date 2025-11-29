package kotlin.text;

import com.one.cucumber.constants.C8903d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.AbstractC19741t;
import kotlin.collections.AbstractC19202a;
import kotlin.collections.AbstractC19255d;
import kotlin.collections.C19309u;
import kotlin.internal.C19484l;
import kotlin.jvm.internal.C19563ae;
import kotlin.p505i.C19448k;
import kotlin.sequences.C19713p;
import kotlin.text.AbstractC19761k;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\n\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m10020e = {"Lkotlin/text/MatcherMatchResult;", "Lkotlin/text/MatchResult;", "matcher", "Ljava/util/regex/Matcher;", "input", "", "(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V", "groupValues", "", "", "getGroupValues", "()Ljava/util/List;", "groupValues_", "groups", "Lkotlin/text/MatchGroupCollection;", "getGroups", "()Lkotlin/text/MatchGroupCollection;", "matchResult", "Ljava/util/regex/MatchResult;", "getMatchResult", "()Ljava/util/regex/MatchResult;", "range", "Lkotlin/ranges/IntRange;", "getRange", "()Lkotlin/ranges/IntRange;", "value", "getValue", "()Ljava/lang/String;", "next", "kotlin-stdlib"})
/* renamed from: kotlin.text.l */
/* loaded from: classes.dex */
public final class C19764l implements AbstractC19761k {
    @AbstractC21186d

    /* renamed from: a */
    private final AbstractC19759i f60400a = new C19766b();

    /* renamed from: b */
    private List<String> f60401b;

    /* renamed from: c */
    private final Matcher f60402c;

    /* renamed from: d */
    private final CharSequence f60403d;

    public C19764l(@AbstractC21186d Matcher matcher, @AbstractC21186d CharSequence input) {
        C19563ae.m10736f(matcher, "matcher");
        C19563ae.m10736f(input, "input");
        this.f60402c = matcher;
        this.f60403d = input;
    }

    @Override // kotlin.text.AbstractC19761k
    @AbstractC21186d
    /* renamed from: e */
    public AbstractC19761k.C19763b mo9915e() {
        return AbstractC19761k.C19762a.m9933a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public final MatchResult m9913g() {
        return this.f60402c;
    }

    @Override // kotlin.text.AbstractC19761k
    @AbstractC21186d
    /* renamed from: a */
    public C19448k mo9920a() {
        C19448k b;
        b = C19767m.m9896b(m9913g());
        return b;
    }

    @Override // kotlin.text.AbstractC19761k
    @AbstractC21186d
    /* renamed from: b */
    public String mo9918b() {
        String group = m9913g().group();
        C19563ae.m10749b(group, "matchResult.group()");
        return group;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002J\u0013\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0005H\u0096\u0002J\u0013\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\u0011\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000fH\u0096\u0002R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m10020e = {"kotlin/text/MatcherMatchResult$groups$1", "Lkotlin/text/MatchNamedGroupCollection;", "Lkotlin/collections/AbstractCollection;", "Lkotlin/text/MatchGroup;", "size", "", "getSize", "()I", "get", C8903d.f28972f, "name", "", "isEmpty", "", "iterator", "", "kotlin-stdlib"})
    /* renamed from: kotlin.text.l$b */
    /* loaded from: classes.dex */
    public static final class C19766b extends AbstractC19202a<C19758h> implements AbstractC19760j {
        @Override // kotlin.collections.AbstractC19202a, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        C19766b() {
        }

        /* renamed from: a */
        public boolean m9905a(C19758h hVar) {
            return super.contains(hVar);
        }

        @Override // kotlin.collections.AbstractC19202a, java.util.Collection
        public final boolean contains(Object obj) {
            if (obj != null ? obj instanceof C19758h : true) {
                return m9905a((C19758h) obj);
            }
            return false;
        }

        @Override // kotlin.collections.AbstractC19202a
        /* renamed from: a */
        public int mo9908a() {
            return C19764l.this.m9913g().groupCount() + 1;
        }

        @Override // kotlin.collections.AbstractC19202a, java.util.Collection, java.lang.Iterable
        @AbstractC21186d
        public Iterator<C19758h> iterator() {
            return C19713p.m10067u(C19309u.m13992J(C19309u.m11546a((Collection<?>) this)), new MatcherMatchResult$groups$1$iterator$1(this)).mo9448a();
        }

        @Override // kotlin.text.AbstractC19759i
        @AbstractC21187e
        /* renamed from: a */
        public C19758h mo9907a(int i) {
            C19448k b;
            b = C19767m.m9895b(C19764l.this.m9913g(), i);
            if (b.mo11033g().intValue() < 0) {
                return null;
            }
            String group = C19764l.this.m9913g().group(i);
            C19563ae.m10749b(group, "matchResult.group(index)");
            return new C19758h(group, b);
        }

        @Override // kotlin.text.AbstractC19760j
        @AbstractC21187e
        /* renamed from: a */
        public C19758h mo9906a(@AbstractC21186d String name) {
            C19563ae.m10736f(name, "name");
            return C19484l.f60043a.m10988a(C19764l.this.m9913g(), name);
        }
    }

    @Override // kotlin.text.AbstractC19761k
    @AbstractC21186d
    /* renamed from: c */
    public AbstractC19759i mo9917c() {
        return this.f60400a;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0011\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0004H\u0096\u0002R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m10020e = {"kotlin/text/MatcherMatchResult$groupValues$1", "Lkotlin/collections/AbstractList;", "", "size", "", "getSize", "()I", "get", C8903d.f28972f, "kotlin-stdlib"})
    /* renamed from: kotlin.text.l$a */
    /* loaded from: classes.dex */
    public static final class C19765a extends AbstractC19255d<String> {
        C19765a() {
        }

        /* renamed from: a */
        public int m9911a(String str) {
            return super.indexOf(str);
        }

        /* renamed from: b */
        public int m9910b(String str) {
            return super.lastIndexOf(str);
        }

        /* renamed from: c */
        public boolean m9909c(String str) {
            return super.contains(str);
        }

        @Override // kotlin.collections.AbstractC19202a, java.util.Collection
        public final boolean contains(Object obj) {
            if (obj instanceof String) {
                return m9909c((String) obj);
            }
            return false;
        }

        @Override // kotlin.collections.AbstractC19255d, java.util.List
        public final int indexOf(Object obj) {
            if (obj instanceof String) {
                return m9911a((String) obj);
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC19255d, java.util.List
        public final int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return m9910b((String) obj);
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC19255d, kotlin.collections.AbstractC19202a
        /* renamed from: a */
        public int mo9908a() {
            return C19764l.this.m9913g().groupCount() + 1;
        }

        @AbstractC21186d
        /* renamed from: a */
        public String get(int i) {
            String group = C19764l.this.m9913g().group(i);
            return group != null ? group : "";
        }
    }

    @Override // kotlin.text.AbstractC19761k
    @AbstractC21186d
    /* renamed from: d */
    public List<String> mo9916d() {
        if (this.f60401b == null) {
            this.f60401b = new C19765a();
        }
        List<String> list = this.f60401b;
        if (list == null) {
            C19563ae.m10770a();
        }
        return list;
    }

    @Override // kotlin.text.AbstractC19761k
    @AbstractC21187e
    /* renamed from: f */
    public AbstractC19761k mo9914f() {
        AbstractC19761k b;
        int end = m9913g().end() + (m9913g().end() == m9913g().start() ? 1 : 0);
        if (end > this.f60403d.length()) {
            return null;
        }
        Matcher matcher = this.f60402c.pattern().matcher(this.f60403d);
        C19563ae.m10749b(matcher, "matcher.pattern().matcher(input)");
        b = C19767m.m9894b(matcher, end, this.f60403d);
        return b;
    }
}
