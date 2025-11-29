package p044b.p052f;

import p044b.p047c.p048a.Functions;
import p044b.p047c.p049b.Lambda;

/* compiled from: Regex.kt */
/* renamed from: b.f.f */
/* loaded from: classes.dex */
public final class C0820f {

    /* compiled from: Regex.kt */
    /* renamed from: b.f.f$a */
    /* loaded from: classes.dex */
    public static final class C0821a extends Lambda implements Functions<T, Boolean> {

        /* renamed from: a */
        final /* synthetic */ int f4385a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0821a(int i) {
            super(1);
            this.f4385a = i;
        }

        @Override // p044b.p047c.p048a.Functions
        /* renamed from: a */
        public /* synthetic */ Boolean mo6853a(Object obj) {
            return Boolean.valueOf(m21599a((Enum) obj));
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Z */
        /* renamed from: a */
        public final boolean m21599a(Enum r3) {
            Regex dVar = (Regex) r3;
            return (this.f4385a & dVar.mo21597b()) == dVar.mo21598a();
        }
    }
}
