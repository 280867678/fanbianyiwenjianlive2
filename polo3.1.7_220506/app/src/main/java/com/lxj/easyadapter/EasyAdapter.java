package com.lxj.easyadapter;

import com.lzy.okgo.cache.CacheEntity;
import java.util.List;
import p067e.p273q.p274a.ItemDelegate;
import p509g.p514i.p516b.Intrinsics;

/* compiled from: EasyAdapter.kt */
/* loaded from: classes.dex */
public abstract class EasyAdapter<T> extends MultiItemTypeAdapter<T> {

    /* renamed from: f */
    public int f4018f;

    /* compiled from: EasyAdapter.kt */
    /* renamed from: com.lxj.easyadapter.EasyAdapter$a */
    /* loaded from: classes.dex */
    public static final class C1719a implements ItemDelegate<T> {
        public C1719a() {
        }

        @Override // p067e.p273q.p274a.ItemDelegate
        /* renamed from: a */
        public int mo4907a() {
            return EasyAdapter.this.m18686f();
        }

        @Override // p067e.p273q.p274a.ItemDelegate
        /* renamed from: a */
        public boolean mo4905a(T t, int i) {
            return true;
        }

        @Override // p067e.p273q.p274a.ItemDelegate
        /* renamed from: a */
        public void mo4906a(ViewHolder viewHolder, T t, int i) {
            Intrinsics.m373b(viewHolder, "holder");
            EasyAdapter.this.mo18596a(viewHolder, (ViewHolder) t, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EasyAdapter(List<? extends T> list, int i) {
        super(list);
        Intrinsics.m373b(list, CacheEntity.DATA);
        this.f4018f = i;
        m18677a(new C1719a());
    }

    /* renamed from: a */
    public abstract void mo18596a(ViewHolder viewHolder, T t, int i);

    /* renamed from: f */
    public final int m18686f() {
        return this.f4018f;
    }
}
