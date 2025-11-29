package jonathanfinerty.once;

/* loaded from: classes2.dex */
public class Amount {

    /* renamed from: jonathanfinerty.once.Amount$1 */
    /* loaded from: classes2.dex */
    public final class C51721 implements CountChecker {

        /* renamed from: a */
        public final /* synthetic */ int f40142a;

        @Override // jonathanfinerty.once.CountChecker
        /* renamed from: a */
        public boolean mo4446a(int i) {
            return this.f40142a == i;
        }
    }

    /* renamed from: jonathanfinerty.once.Amount$3 */
    /* loaded from: classes2.dex */
    public final class C51743 implements CountChecker {

        /* renamed from: a */
        public final /* synthetic */ int f40144a;

        @Override // jonathanfinerty.once.CountChecker
        /* renamed from: a */
        public boolean mo4446a(int i) {
            return i < this.f40144a;
        }
    }

    /* renamed from: a */
    public static CountChecker m4450a(final int i) {
        return new CountChecker() { // from class: jonathanfinerty.once.Amount.2
            @Override // jonathanfinerty.once.CountChecker
            /* renamed from: a */
            public boolean mo4446a(int i2) {
                return i2 > i;
            }
        };
    }
}
