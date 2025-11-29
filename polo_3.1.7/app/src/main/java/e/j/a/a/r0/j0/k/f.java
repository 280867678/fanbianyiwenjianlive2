package e.j.a.a.r0.j0.k;

import android.support.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* compiled from: Period.java */
/* loaded from: classes.dex */
public class f {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final String f10086a;

    /* renamed from: b  reason: collision with root package name */
    public final long f10087b;

    /* renamed from: c  reason: collision with root package name */
    public final List<a> f10088c;

    /* renamed from: d  reason: collision with root package name */
    public final List<e> f10089d;

    public f(@Nullable String str, long j, List<a> list, List<e> list2) {
        this.f10086a = str;
        this.f10087b = j;
        this.f10088c = Collections.unmodifiableList(list);
        this.f10089d = Collections.unmodifiableList(list2);
    }

    public int a(int i2) {
        int size = this.f10088c.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.f10088c.get(i3).f10053b == i2) {
                return i3;
            }
        }
        return -1;
    }
}
