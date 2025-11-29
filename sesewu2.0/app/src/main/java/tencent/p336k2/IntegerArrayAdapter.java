package tencent.p336k2;

/* renamed from: tencent.k2.h */
/* loaded from: classes.dex */
public final class IntegerArrayAdapter implements ArrayAdapterInterface<int[]> {
    @Override // tencent.p336k2.ArrayAdapterInterface
    /* renamed from: a */
    public String mo7544a() {
        return "IntegerArrayPool";
    }

    @Override // tencent.p336k2.ArrayAdapterInterface
    /* renamed from: b */
    public int mo7543b(int[] iArr) {
        return iArr.length;
    }

    @Override // tencent.p336k2.ArrayAdapterInterface
    /* renamed from: c */
    public int mo7542c() {
        return 4;
    }

    @Override // tencent.p336k2.ArrayAdapterInterface
    public int[] newArray(int i) {
        return new int[i];
    }
}
