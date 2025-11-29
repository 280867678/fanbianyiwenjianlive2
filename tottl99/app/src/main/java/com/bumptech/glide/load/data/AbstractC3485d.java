package com.bumptech.glide.load.data;

import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.EnumC3477a;

/* renamed from: com.bumptech.glide.load.data.d */
/* loaded from: classes.dex */
public interface AbstractC3485d<T> {

    /* renamed from: com.bumptech.glide.load.data.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC3486a<T> {
        /* renamed from: c */
        void mo12965c(Exception exc);

        /* renamed from: d */
        void mo12966d(T t);
    }

    /* renamed from: a */
    Class<T> mo12949a();

    /* renamed from: b */
    void mo12954b();

    void cancel();

    /* renamed from: e */
    void mo12958e(EnumC3430h enumC3430h, AbstractC3486a<? super T> abstractC3486a);

    EnumC3477a getDataSource();
}
