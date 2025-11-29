package kotlin.ranges;

import java.lang.Comparable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.Range;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Ranges.kt */
/* loaded from: classes.dex */
public class ComparableRange<T extends Comparable<? super T>> implements Range<T> {
    @NotNull

    /* renamed from: a */
    public final T f40635a;
    @NotNull

    /* renamed from: b */
    public final T f40636b;

    @Override // kotlin.ranges.Range
    @NotNull
    /* renamed from: a */
    public T mo3832a() {
        return this.f40635a;
    }

    /* renamed from: b */
    public boolean m3850b() {
        return Range.DefaultImpls.m3851a(this);
    }

    @Override // kotlin.ranges.Range
    @NotNull
    /* renamed from: e */
    public T mo3831e() {
        return this.f40636b;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof ComparableRange) {
            if (!m3850b() || !((ComparableRange) obj).m3850b()) {
                ComparableRange comparableRange = (ComparableRange) obj;
                if (!Intrinsics.m3933a(mo3832a(), comparableRange.mo3832a()) || !Intrinsics.m3933a(mo3831e(), comparableRange.mo3831e())) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (m3850b()) {
            return -1;
        }
        return (mo3832a().hashCode() * 31) + mo3831e().hashCode();
    }

    @NotNull
    public String toString() {
        return mo3832a() + ".." + mo3831e();
    }
}
