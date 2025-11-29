package defpackage;

import kotlin.jvm.internal.f;

/* compiled from: Ranges.kt */
/* renamed from: gu  reason: default package */
/* loaded from: classes2.dex */
public final class gu extends eu implements du<Integer> {
    public static final a f = new a(null);
    private static final gu e = new gu(1, 0);

    /* compiled from: Ranges.kt */
    /* renamed from: gu$a */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final gu a() {
            return gu.e;
        }

        public /* synthetic */ a(f fVar) {
            this();
        }
    }

    public gu(int i, int i2) {
        super(i, i2, 1);
    }

    public Integer b() {
        return Integer.valueOf(getLast());
    }

    public Integer c() {
        return Integer.valueOf(getFirst());
    }

    @Override // defpackage.eu
    public boolean equals(Object obj) {
        if (obj instanceof gu) {
            if (!isEmpty() || !((gu) obj).isEmpty()) {
                gu guVar = (gu) obj;
                if (!(getFirst() == guVar.getFirst() && getLast() == guVar.getLast())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.eu
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (getFirst() * 31) + getLast();
    }

    @Override // defpackage.eu
    public boolean isEmpty() {
        return getFirst() > getLast();
    }

    @Override // defpackage.eu
    public String toString() {
        return getFirst() + ".." + getLast();
    }
}
