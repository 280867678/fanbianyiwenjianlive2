package com.bilibili.boxing.p132b;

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
    public interface AbstractC1801a {
        /* renamed from: a */
        void mo31897a();

        /* renamed from: a */
        void mo31896a(int i, String str);

        /* renamed from: a */
        void mo31892a(List<BaseMedia> list, List<BaseMedia> list2);

        /* renamed from: b */
        void mo31891b();

        /* renamed from: c */
        boolean mo31890c();

        /* renamed from: d */
        boolean mo31889d();

        /* renamed from: e */
        void mo31888e();
    }

    /* compiled from: PickerContract.java */
    /* renamed from: com.bilibili.boxing.b.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC1802b {
        /* renamed from: a */
        void mo31902a(@NonNull AbstractC1801a aVar);

        /* renamed from: a */
        void mo31901a(BoxingConfig boxingConfig);

        /* renamed from: a */
        void mo31900a(@NonNull BaseMedia baseMedia, int i);

        /* renamed from: a */
        void mo31618a(@Nullable List<AlbumEntity> list);

        /* renamed from: a */
        void mo6687a(@Nullable List<BaseMedia> list, int i);

        /* renamed from: b */
        void mo31615b();

        /* renamed from: b */
        void mo31899b(@NonNull List<BaseMedia> list);

        @NonNull
        /* renamed from: c */
        ContentResolver mo31898c();
    }
}
