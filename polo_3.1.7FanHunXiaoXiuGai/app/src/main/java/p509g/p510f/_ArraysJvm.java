package p509g.p510f;

import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: g.f.d */
/* loaded from: classes2.dex */
public class _ArraysJvm extends Arrays {

    /* compiled from: _ArraysJvm.kt */
    /* renamed from: g.f.d$a */
    /* loaded from: classes2.dex */
    public static final class C6228a extends AbstractList<Byte> implements RandomAccess {

        /* renamed from: c */
        public final /* synthetic */ byte[] f20871c;

        public C6228a(byte[] bArr) {
            this.f20871c = bArr;
        }

        @Override // kotlin.collections.AbstractCollection
        /* renamed from: a */
        public int mo82a() {
            return this.f20871c.length;
        }

        /* renamed from: b */
        public int m425b(byte b) {
            return _Arrays.m419b(this.f20871c, b);
        }

        /* renamed from: c */
        public int m424c(byte b) {
            return _Arrays.m417c(this.f20871c, b);
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Byte) {
                return m426a(((Number) obj).byteValue());
            }
            return false;
        }

        @Override // p509g.p510f.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Byte) {
                return m425b(((Number) obj).byteValue());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f20871c.length == 0;
        }

        @Override // p509g.p510f.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Byte) {
                return m424c(((Number) obj).byteValue());
            }
            return -1;
        }

        /* renamed from: a */
        public boolean m426a(byte b) {
            return _Arrays.m423a(this.f20871c, b);
        }

        @Override // p509g.p510f.AbstractList, java.util.List
        public Byte get(int i) {
            return Byte.valueOf(this.f20871c[i]);
        }
    }

    /* renamed from: a */
    public static final <T> List<T> m427a(T[] tArr) {
        Intrinsics.m373b(tArr, "$this$asList");
        List<T> a = ArraysUtilJVM.m415a(tArr);
        Intrinsics.m377a((Object) a, "ArraysUtilJVM.asList(this)");
        return a;
    }

    /* renamed from: a */
    public static final List<Byte> m429a(byte[] bArr) {
        Intrinsics.m373b(bArr, "$this$asList");
        return new C6228a(bArr);
    }

    /* renamed from: a */
    public static final byte[] m428a(byte[] bArr, int i, int i2) {
        Intrinsics.m373b(bArr, "$this$copyOfRangeImpl");
        ArraysJVM.m430a(i2, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i, i2);
        Intrinsics.m377a((Object) copyOfRange, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
        return copyOfRange;
    }
}
