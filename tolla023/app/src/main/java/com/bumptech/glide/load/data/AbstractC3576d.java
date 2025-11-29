package com.bumptech.glide.load.data;

import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.EnumC3568a;

/* renamed from: com.bumptech.glide.load.data.d */
/* loaded from: classes.dex */
public interface AbstractC3576d<T> {

    /* renamed from: com.bumptech.glide.load.data.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC3577a<T> {
        /* renamed from: c */
        void mo14503c(Exception exc);

        /* renamed from: d */
        void mo14502d(T t);
    }

    /* renamed from: a */
    Class<T> mo8356a();

    /* renamed from: b */
    void mo8355b();

    void cancel();

    /* renamed from: e */
    void mo8354e(EnumC3521h enumC3521h, AbstractC3577a<? super T> abstractC3577a);

    EnumC3568a getDataSource();
}
