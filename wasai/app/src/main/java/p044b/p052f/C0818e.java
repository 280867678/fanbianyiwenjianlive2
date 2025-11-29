package p044b.p052f;

import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import p044b.p045a.C0804a;
import p044b.p045a.C0805f;
import p044b.p047c.p049b.DefaultConstructorMarker;
import p044b.p047c.p049b.Intrinsics;
import p044b.p052f.C0820f;

/* compiled from: Regex.kt */
/* renamed from: b.f.e */
/* loaded from: classes.dex */
public final class C0818e {

    /* renamed from: a */
    public static final C0819a f4382a = new C0819a(null);

    /* renamed from: b */
    private final Set<EnumC0822g> f4383b;

    /* renamed from: c */
    private final Pattern f4384c;

    public C0818e(Pattern pattern) {
        Intrinsics.m21617b(pattern, "nativePattern");
        this.f4384c = pattern;
        int flags = this.f4384c.flags();
        EnumSet allOf = EnumSet.allOf(EnumC0822g.class);
        C0805f.m21646a(allOf, new C0820f.C0821a(flags));
        Set<EnumC0822g> unmodifiableSet = Collections.unmodifiableSet(allOf);
        Intrinsics.m21621a((Object) unmodifiableSet, "Collections.unmodifiable… == it.value }\n        })");
        this.f4383b = unmodifiableSet;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C0818e(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "pattern"
            p044b.p047c.p049b.Intrinsics.m21617b(r2, r0)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.lang.String r0 = "Pattern.compile(pattern)"
            p044b.p047c.p049b.Intrinsics.m21621a(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p044b.p052f.C0818e.<init>(java.lang.String):void");
    }

    /* renamed from: a */
    public final List<String> m21600a(CharSequence charSequence, int i) {
        Intrinsics.m21617b(charSequence, "input");
        if (i >= 0) {
            Pattern pattern = this.f4384c;
            if (i == 0) {
                i = -1;
            }
            return C0804a.m21654a(pattern.split(charSequence, i));
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i + ".").toString());
    }

    public String toString() {
        String pattern = this.f4384c.toString();
        Intrinsics.m21621a((Object) pattern, "nativePattern.toString()");
        return pattern;
    }

    /* compiled from: Regex.kt */
    /* renamed from: b.f.e$a */
    /* loaded from: classes.dex */
    public static final class C0819a {
        private C0819a() {
        }

        public /* synthetic */ C0819a(DefaultConstructorMarker bVar) {
            this();
        }
    }
}
