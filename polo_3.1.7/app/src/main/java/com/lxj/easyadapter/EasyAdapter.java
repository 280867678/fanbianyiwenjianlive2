package com.lxj.easyadapter;

import com.lzy.okgo.cache.CacheEntity;
import g.i.b.d;
import java.util.List;

/* compiled from: EasyAdapter.kt */
/* loaded from: classes.dex */
public abstract class EasyAdapter<T> extends MultiItemTypeAdapter<T> {

    /* renamed from: f  reason: collision with root package name */
    public int f2818f;

    /* compiled from: EasyAdapter.kt */
    /* loaded from: classes.dex */
    public static final class a implements e.q.a.a<T> {
        public a() {
        }

        @Override // e.q.a.a
        public int a() {
            return EasyAdapter.this.f();
        }

        @Override // e.q.a.a
        public boolean a(T t, int i2) {
            return true;
        }

        @Override // e.q.a.a
        public void a(ViewHolder viewHolder, T t, int i2) {
            d.b(viewHolder, "holder");
            EasyAdapter.this.a(viewHolder, (ViewHolder) t, i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EasyAdapter(List<? extends T> list, int i2) {
        super(list);
        d.b(list, CacheEntity.DATA);
        this.f2818f = i2;
        a(new a());
    }

    public abstract void a(ViewHolder viewHolder, T t, int i2);

    public final int f() {
        return this.f2818f;
    }
}
