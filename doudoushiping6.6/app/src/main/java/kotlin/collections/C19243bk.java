package kotlin.collections;

import android.support.p014f.C0460a;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.sequences.AbstractC19710m;
import kotlin.sequences.C19713p;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001aH\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u00070\u0006\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\u00062\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0000\u001aD\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u00070\u000e\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¨\u0006\u000f"}, m10020e = {"checkWindowSizeStep", "", "size", "", "step", "windowedIterator", "", "", C0460a.f1912er, "iterator", "partialWindows", "", "reuseBuffer", "windowedSequence", "Lkotlin/sequences/Sequence;", "kotlin-stdlib"})
/* renamed from: kotlin.collections.bk */
/* loaded from: classes.dex */
public final class C19243bk {
    /* renamed from: a */
    public static final void m13628a(int i, int i2) {
        String str;
        if (!(i > 0 && i2 > 0)) {
            if (i != i2) {
                str = "Both size " + i + " and step " + i2 + " must be greater than zero.";
            } else {
                str = "size " + i + " must be greater than zero.";
            }
            throw new IllegalArgumentException(str.toString());
        }
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¨\u0006\u0004¸\u0006\u0000"}, m10020e = {"kotlin/sequences/SequencesKt__SequencesKt$Sequence$1", "Lkotlin/sequences/Sequence;", "iterator", "", "kotlin-stdlib"})
    /* renamed from: kotlin.collections.bk$a */
    /* loaded from: classes.dex */
    public static final class C19244a implements AbstractC19710m<List<? extends T>> {

        /* renamed from: a */
        final /* synthetic */ AbstractC19710m f59843a;

        /* renamed from: b */
        final /* synthetic */ int f59844b;

        /* renamed from: c */
        final /* synthetic */ int f59845c;

        /* renamed from: d */
        final /* synthetic */ boolean f59846d;

        /* renamed from: e */
        final /* synthetic */ boolean f59847e;

        public C19244a(AbstractC19710m mVar, int i, int i2, boolean z, boolean z2) {
            this.f59843a = mVar;
            this.f59844b = i;
            this.f59845c = i2;
            this.f59846d = z;
            this.f59847e = z2;
        }

        @Override // kotlin.sequences.AbstractC19710m
        @AbstractC21186d
        /* renamed from: a */
        public Iterator<List<? extends T>> mo9448a() {
            return C19243bk.m13627a(this.f59843a.mo9448a(), this.f59844b, this.f59845c, this.f59846d, this.f59847e);
        }
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19710m<List<T>> m13626a(@AbstractC21186d AbstractC19710m<? extends T> windowedSequence, int i, int i2, boolean z, boolean z2) {
        C19563ae.m10736f(windowedSequence, "$this$windowedSequence");
        m13628a(i, i2);
        return new C19244a(windowedSequence, i, i2, z, z2);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Iterator<List<T>> m13627a(@AbstractC21186d Iterator<? extends T> iterator, int i, int i2, boolean z, boolean z2) {
        C19563ae.m10736f(iterator, "iterator");
        return !iterator.hasNext() ? C19211ag.f59818a : C19713p.m10217b(new SlidingWindowKt$windowedIterator$1(i2, i, iterator, z2, z, null));
    }
}
