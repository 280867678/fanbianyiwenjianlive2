package g.f;

import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: _ArraysJvm.kt */
/* loaded from: classes2.dex */
public class d extends c {

    /* compiled from: _ArraysJvm.kt */
    /* loaded from: classes2.dex */
    public static final class a extends g.f.a<Byte> implements RandomAccess {

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ byte[] f14591c;

        public a(byte[] bArr) {
            this.f14591c = bArr;
        }

        @Override // kotlin.collections.AbstractCollection
        public int a() {
            return this.f14591c.length;
        }

        public int b(byte b2) {
            return e.b(this.f14591c, b2);
        }

        public int c(byte b2) {
            return e.c(this.f14591c, b2);
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Byte) {
                return a(((Number) obj).byteValue());
            }
            return false;
        }

        @Override // g.f.a, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Byte) {
                return b(((Number) obj).byteValue());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f14591c.length == 0;
        }

        @Override // g.f.a, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Byte) {
                return c(((Number) obj).byteValue());
            }
            return -1;
        }

        public boolean a(byte b2) {
            return e.a(this.f14591c, b2);
        }

        @Override // g.f.a, java.util.List
        public Byte get(int i2) {
            return Byte.valueOf(this.f14591c[i2]);
        }
    }

    public static final <T> List<T> a(T[] tArr) {
        g.i.b.d.b(tArr, "$this$asList");
        List<T> a2 = f.a(tArr);
        g.i.b.d.a((Object) a2, "ArraysUtilJVM.asList(this)");
        return a2;
    }

    public static final List<Byte> a(byte[] bArr) {
        g.i.b.d.b(bArr, "$this$asList");
        return new a(bArr);
    }

    public static final byte[] a(byte[] bArr, int i2, int i3) {
        g.i.b.d.b(bArr, "$this$copyOfRangeImpl");
        b.a(i3, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i2, i3);
        g.i.b.d.a((Object) copyOfRange, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
        return copyOfRange;
    }
}
