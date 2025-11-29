package com.lxj.easyadapter;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItemDelegate.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J%\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0004H&¢\u0006\u0002\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0004H&¢\u0006\u0002\u0010\u0011R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, m3940d2 = {"Lcom/lxj/easyadapter/ItemDelegate;", ExifInterface.f6164ex, "", "layoutId", "", "getLayoutId", "()I", "bind", "", "holder", "Lcom/lxj/easyadapter/ViewHolder;", "t", "position", "(Lcom/lxj/easyadapter/ViewHolder;Ljava/lang/Object;I)V", "isThisType", "", "item", "(Ljava/lang/Object;I)Z", "easy-adapter_release"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.lxj.easyadapter.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public interface ItemDelegate<T> {
    /* renamed from: a */
    int mo13299a();

    /* renamed from: a */
    void mo13298a(@NotNull ViewHolder fVar, T t, int i);

    /* renamed from: a */
    boolean mo13297a(T t, int i);
}
