package com.bilibili.boxing.model.p127b;

import android.content.ContentResolver;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.p126a.IMediaTaskCallback;

/* renamed from: com.bilibili.boxing.model.b.a */
/* loaded from: classes.dex */
public interface IMediaTask<T extends BaseMedia> {

    /* renamed from: a */
    public static final int f10443a = 1000;

    /* renamed from: a */
    void mo27998a(ContentResolver contentResolver, int i, String str, IMediaTaskCallback<T> bVar);
}
