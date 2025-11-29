package com.bilibili.boxing.p125b;

import android.content.ContentResolver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.AlbumEntity;
import com.bilibili.boxing.model.entity.BaseMedia;
import java.util.List;

/* renamed from: com.bilibili.boxing.b.a */
/* loaded from: classes.dex */
public interface PickerContract {

    /* compiled from: PickerContract.java */
    /* renamed from: com.bilibili.boxing.b.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1589a {
        /* renamed from: a */
        void mo28047a();

        /* renamed from: a */
        void mo28046a(int i, String str);

        /* renamed from: a */
        void mo28042a(List<BaseMedia> list, List<BaseMedia> list2);

        /* renamed from: b */
        void mo28041b();

        /* renamed from: c */
        boolean mo28040c();

        /* renamed from: d */
        boolean mo28039d();

        /* renamed from: e */
        void mo28038e();
    }

    /* compiled from: PickerContract.java */
    /* renamed from: com.bilibili.boxing.b.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC1590b {
        /* renamed from: a */
        void mo28052a(@NonNull AbstractC1589a aVar);

        /* renamed from: a */
        void mo28051a(BoxingConfig boxingConfig);

        /* renamed from: a */
        void mo28050a(@NonNull BaseMedia baseMedia, int i);

        /* renamed from: a */
        void mo27739a(@Nullable List<AlbumEntity> list);

        /* renamed from: a */
        void mo6512a(@Nullable List<BaseMedia> list, int i);

        /* renamed from: b */
        void mo27736b();

        /* renamed from: b */
        void mo28049b(@NonNull List<BaseMedia> list);

        @NonNull
        /* renamed from: c */
        ContentResolver mo28048c();
    }
}
