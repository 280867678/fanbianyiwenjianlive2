package com.bumptech.glide.load.p243a;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* renamed from: com.bumptech.glide.load.a.d */
/* loaded from: classes.dex */
public interface DataFetcher<T> {

    /* compiled from: DataFetcher.java */
    /* renamed from: com.bumptech.glide.load.a.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC2739a<T> {
        /* renamed from: a */
        void mo10727a(Exception exc);

        /* renamed from: a */
        void mo10726a(T t);
    }

    /* renamed from: a */
    Class<T> mo10704a();

    /* renamed from: a */
    void mo10703a(Priority gVar, AbstractC2739a<? super T> aVar);

    /* renamed from: b */
    void mo10702b();

    /* renamed from: c */
    void mo10701c();

    /* renamed from: d */
    DataSource mo10700d();
}
