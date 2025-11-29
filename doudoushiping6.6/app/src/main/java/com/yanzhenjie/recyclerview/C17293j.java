package com.yanzhenjie.recyclerview;

import android.support.annotation.AbstractC0243q;
import android.support.annotation.AbstractC0250x;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.yanzhenjie.recyclerview.j */
/* loaded from: classes5.dex */
public class C17293j {

    /* renamed from: a */
    public static final int f54958a = 0;

    /* renamed from: b */
    public static final int f54959b = 1;

    /* renamed from: c */
    private SwipeMenuLayout f54960c;

    /* renamed from: d */
    private int f54961d = 0;

    /* renamed from: e */
    private List<C17297m> f54962e = new ArrayList(2);

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.yanzhenjie.recyclerview.j$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC17294a {
    }

    public C17293j(SwipeMenuLayout swipeMenuLayout) {
        this.f54960c = swipeMenuLayout;
    }

    /* renamed from: a */
    public void m18920a(@AbstractC0243q(m72211a = 0.1d, m72210b = 1.0d) float f) {
        this.f54960c.setOpenPercent(f);
    }

    /* renamed from: a */
    public void m18919a(@AbstractC0250x(m72204a = 1) int i) {
        this.f54960c.setScrollerDuration(i);
    }

    /* renamed from: b */
    public void m18916b(int i) {
        this.f54961d = i;
    }

    /* renamed from: a */
    public int m18921a() {
        return this.f54961d;
    }

    /* renamed from: a */
    public void m18918a(C17297m mVar) {
        this.f54962e.add(mVar);
    }

    /* renamed from: b */
    public void m18915b(C17297m mVar) {
        this.f54962e.remove(mVar);
    }

    /* renamed from: b */
    public List<C17297m> m18917b() {
        return this.f54962e;
    }

    /* renamed from: c */
    public boolean m18914c() {
        return !this.f54962e.isEmpty();
    }
}
