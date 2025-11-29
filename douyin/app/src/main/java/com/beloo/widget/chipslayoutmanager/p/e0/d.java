package com.beloo.widget.chipslayoutmanager.p.e0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beloo.widget.chipslayoutmanager.cache.a;

/* compiled from: DecoratorBreakerFactory.java */
/* loaded from: classes.dex */
public class d implements g {

    /* renamed from: a  reason: collision with root package name */
    private g f3294a;

    /* renamed from: b  reason: collision with root package name */
    private a f3295b;

    /* renamed from: c  reason: collision with root package name */
    private i f3296c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Integer f3297d;

    public d(@NonNull a aVar, @NonNull i iVar, @Nullable Integer num, @NonNull g gVar) {
        this.f3295b = aVar;
        this.f3296c = iVar;
        this.f3297d = num;
        this.f3294a = gVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.e0.g
    public h a() {
        f fVar = new f(this.f3296c, this.f3294a.a());
        Integer num = this.f3297d;
        return num != null ? new o(num.intValue(), fVar) : fVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.e0.g
    public h b() {
        a aVar = new a(this.f3296c, new b(this.f3295b, this.f3294a.b()));
        Integer num = this.f3297d;
        return num != null ? new o(num.intValue(), aVar) : aVar;
    }
}
