package com.bilibili.boxing.model.p134b;

import android.content.ContentResolver;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.p133a.IMediaTaskCallback;

/* renamed from: com.bilibili.boxing.model.b.a */
/* loaded from: classes.dex */
public interface IMediaTask<T extends BaseMedia> {

    /* renamed from: a */
    public static final int f11973a = 1000;

    /* renamed from: a */
    void mo31848a(ContentResolver contentResolver, int i, String str, IMediaTaskCallback<T> bVar);
}
