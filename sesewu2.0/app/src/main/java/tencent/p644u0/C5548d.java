package tencent.p644u0;

import android.graphics.Rect;
import java.util.Comparator;
import tencent.p644u0.ExploreByTouchHelper;

/* compiled from: FocusStrategy.java */
/* renamed from: tencent.u0.d */
/* loaded from: classes.dex */
public class C5548d<T> implements Comparator<T> {

    /* renamed from: a */
    public final Rect f20951a = new Rect();

    /* renamed from: b */
    public final Rect f20952b = new Rect();

    /* renamed from: c */
    public final boolean f20953c;

    /* renamed from: d */
    public final FocusStrategy<T> f20954d;

    public C5548d(boolean z, FocusStrategy<T> bVar) {
        this.f20953c = z;
        this.f20954d = bVar;
    }

    @Override // java.util.Comparator
    public int compare(T t, T t2) {
        Rect rect = this.f20951a;
        Rect rect2 = this.f20952b;
        ((ExploreByTouchHelper.C5544a) this.f20954d).m3198a(t, rect);
        ((ExploreByTouchHelper.C5544a) this.f20954d).m3198a(t2, rect2);
        int i = rect.top;
        int i2 = rect2.top;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        int i3 = rect.left;
        int i4 = rect2.left;
        if (i3 < i4) {
            return this.f20953c ? 1 : -1;
        }
        if (i3 > i4) {
            return this.f20953c ? -1 : 1;
        }
        int i5 = rect.bottom;
        int i6 = rect2.bottom;
        if (i5 < i6) {
            return -1;
        }
        if (i5 > i6) {
            return 1;
        }
        int i7 = rect.right;
        int i8 = rect2.right;
        if (i7 < i8) {
            return this.f20953c ? 1 : -1;
        }
        if (i7 > i8) {
            return this.f20953c ? -1 : 1;
        }
        return 0;
    }
}
