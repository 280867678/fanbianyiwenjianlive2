package kotlin.collections;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8903d;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\r\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\nJ(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m10020e = {"Lkotlin/collections/IndexedValue;", C0460a.f1912er, "", C8903d.f28972f, "", "value", "(ILjava/lang/Object;)V", "getIndex", "()I", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(ILjava/lang/Object;)Lkotlin/collections/IndexedValue;", "equals", "", "other", "hashCode", "toString", "", "kotlin-stdlib"})
/* renamed from: kotlin.collections.am */
/* loaded from: classes.dex */
public final class C19217am<T> {

    /* renamed from: a */
    private final int f59819a;

    /* renamed from: b */
    private final T f59820b;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ C19217am m13792a(C19217am amVar, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = amVar.f59819a;
        }
        if ((i2 & 2) != 0) {
            obj = amVar.f59820b;
        }
        return amVar.m13793a(i, obj);
    }

    @AbstractC21186d
    /* renamed from: a */
    public final C19217am<T> m13793a(int i, T t) {
        return new C19217am<>(i, t);
    }

    /* renamed from: c */
    public final int m13790c() {
        return this.f59819a;
    }

    /* renamed from: d */
    public final T m13789d() {
        return this.f59820b;
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (this != obj) {
            if (obj instanceof C19217am) {
                C19217am amVar = (C19217am) obj;
                if (!(this.f59819a == amVar.f59819a) || !C19563ae.m10758a(this.f59820b, amVar.f59820b)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.f59819a * 31;
        T t = this.f59820b;
        return i + (t != null ? t.hashCode() : 0);
    }

    @AbstractC21186d
    public String toString() {
        return "IndexedValue(index=" + this.f59819a + ", value=" + this.f59820b + ")";
    }

    public C19217am(int i, T t) {
        this.f59819a = i;
        this.f59820b = t;
    }

    /* renamed from: a */
    public final int m13794a() {
        return this.f59819a;
    }

    /* renamed from: b */
    public final T m13791b() {
        return this.f59820b;
    }
}
