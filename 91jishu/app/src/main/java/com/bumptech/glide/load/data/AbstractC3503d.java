package com.bumptech.glide.load.data;

import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.EnumC3495a;

/* renamed from: com.bumptech.glide.load.data.d */
/* loaded from: classes.dex */
public interface AbstractC3503d<T> {

    /* renamed from: com.bumptech.glide.load.data.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC3504a<T> {
        /* renamed from: c */
        void mo13592c(Exception exc);

        /* renamed from: d */
        void mo13591d(T t);
    }

    /* renamed from: a */
    Class<T> mo7547a();

    /* renamed from: b */
    void mo7546b();

    void cancel();

    /* renamed from: e */
    void mo7545e(EnumC3448h enumC3448h, AbstractC3504a<? super T> abstractC3504a);

    EnumC3495a getDataSource();
}
