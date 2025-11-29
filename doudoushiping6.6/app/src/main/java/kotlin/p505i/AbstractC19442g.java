package kotlin.p505i;

import android.support.p014f.C0460a;
import com.google.android.exoplayer2.text.p214f.C6639b;
import java.lang.Comparable;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\nH\u0016R\u0012\u0010\u0004\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\u000e"}, m10020e = {"Lkotlin/ranges/ClosedRange;", C0460a.f1912er, "", "", "endInclusive", "getEndInclusive", "()Ljava/lang/Comparable;", C6639b.f21503L, "getStart", "contains", "", "value", "(Ljava/lang/Comparable;)Z", "isEmpty", "kotlin-stdlib"})
/* renamed from: kotlin.i.g */
/* loaded from: classes.dex */
public interface AbstractC19442g<T extends Comparable<? super T>> {
    /* renamed from: a */
    boolean mo11036a(@AbstractC21186d T t);

    /* renamed from: e */
    boolean mo11035e();

    @AbstractC21186d
    /* renamed from: g */
    T mo11033g();

    @AbstractC21186d
    /* renamed from: i */
    T mo11031i();

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3})
    /* renamed from: kotlin.i.g$a */
    /* loaded from: classes.dex */
    public static final class C19443a {
        /* renamed from: a */
        public static <T extends Comparable<? super T>> boolean m11200a(AbstractC19442g<T> gVar, @AbstractC21186d T value) {
            C19563ae.m10736f(value, "value");
            return value.compareTo(gVar.mo11033g()) >= 0 && value.compareTo(gVar.mo11031i()) <= 0;
        }

        /* renamed from: a */
        public static <T extends Comparable<? super T>> boolean m11201a(AbstractC19442g<T> gVar) {
            return gVar.mo11033g().compareTo(gVar.mo11031i()) > 0;
        }
    }
}
