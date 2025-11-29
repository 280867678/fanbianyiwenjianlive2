package kotlin.jvm.internal;

import android.support.p014f.C0460a;
import com.umeng.socialize.net.dplus.C16398a;
import kotlin.AbstractC19741t;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0002\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0004H\u0004J\u001d\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010\u0016J\u0011\u0010\u0017\u001a\u00020\u0004*\u00028\u0000H$¢\u0006\u0002\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0004X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000bX\u0082\u0004¢\u0006\n\n\u0002\u0010\u000e\u0012\u0004\b\f\u0010\r¨\u0006\u0019"}, m10020e = {"Lkotlin/jvm/internal/PrimitiveSpreadBuilder;", C0460a.f1912er, "", "size", "", "(I)V", C16398a.f51281O, "getPosition", "()I", "setPosition", "spreads", "", "spreads$annotations", "()V", "[Ljava/lang/Object;", "addSpread", "", "spreadArgument", "(Ljava/lang/Object;)V", "toArray", "values", "result", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "getSize", "(Ljava/lang/Object;)I", "kotlin-stdlib"})
/* renamed from: kotlin.jvm.internal.ak */
/* loaded from: classes.dex */
public abstract class AbstractC19569ak<T> {

    /* renamed from: a */
    private int f60102a;

    /* renamed from: b */
    private final T[] f60103b;

    /* renamed from: c */
    private final int f60104c;

    /* renamed from: a */
    private static /* synthetic */ void m10710a() {
    }

    /* renamed from: a */
    protected abstract int mo10557a(@AbstractC21186d T t);

    public AbstractC19569ak(int i) {
        this.f60104c = i;
        this.f60103b = (T[]) new Object[this.f60104c];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final int m10708b() {
        return this.f60102a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final void m10707b(int i) {
        this.f60102a = i;
    }

    /* renamed from: b */
    public final void m10706b(@AbstractC21186d T spreadArgument) {
        C19563ae.m10736f(spreadArgument, "spreadArgument");
        T[] tArr = this.f60103b;
        int i = this.f60102a;
        this.f60102a = i + 1;
        tArr[i] = spreadArgument;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final int m10705c() {
        int i = this.f60104c - 1;
        int i2 = 0;
        if (i >= 0) {
            int i3 = 0;
            while (true) {
                T t = this.f60103b[i3];
                i2 += t != null ? mo10557a(t) : 1;
                if (i3 == i) {
                    break;
                }
                i3++;
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @AbstractC21186d
    /* renamed from: a */
    public final T m10709a(@AbstractC21186d T values, @AbstractC21186d T result) {
        int i;
        C19563ae.m10736f(values, "values");
        C19563ae.m10736f(result, "result");
        int i2 = this.f60104c - 1;
        int i3 = 0;
        if (i2 >= 0) {
            int i4 = 0;
            int i5 = 0;
            i = 0;
            while (true) {
                T t = this.f60103b[i4];
                if (t != null) {
                    if (i5 < i4) {
                        int i6 = i4 - i5;
                        System.arraycopy(values, i5, result, i, i6);
                        i += i6;
                    }
                    int a = mo10557a(t);
                    System.arraycopy(t, 0, result, i, a);
                    i += a;
                    i5 = i4 + 1;
                }
                if (i4 == i2) {
                    break;
                }
                i4++;
            }
            i3 = i5;
        } else {
            i = 0;
        }
        int i7 = this.f60104c;
        if (i3 < i7) {
            System.arraycopy(values, i3, result, i, i7 - i3);
        }
        return result;
    }
}
