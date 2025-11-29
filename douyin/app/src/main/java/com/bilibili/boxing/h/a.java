package com.bilibili.boxing.h;

import android.content.ContentResolver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.AlbumEntity;
import com.bilibili.boxing.model.entity.BaseMedia;
import java.util.List;

/* compiled from: PickerContract.java */
/* loaded from: classes.dex */
public interface a {

    /* compiled from: PickerContract.java */
    /* renamed from: com.bilibili.boxing.h.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0127a {
        void a(int i, String str);

        void a(List<BaseMedia> list, List<BaseMedia> list2);

        boolean a();

        void b();

        boolean c();

        void d();

        void e();
    }

    /* compiled from: PickerContract.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(@NonNull AbstractC0127a aVar);

        void a(BoxingConfig boxingConfig);

        void a(@NonNull BaseMedia baseMedia, int i);

        void a(@NonNull List<BaseMedia> list);

        void a(@Nullable List<BaseMedia> list, int i);

        void b(@Nullable List<AlbumEntity> list);

        void e();

        @NonNull
        ContentResolver f();
    }
}
