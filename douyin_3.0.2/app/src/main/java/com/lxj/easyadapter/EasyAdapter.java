package com.lxj.easyadapter;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EasyAdapter.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J%\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0006H$¢\u0006\u0002\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0013"}, m3936d2 = {"Lcom/lxj/easyadapter/EasyAdapter;", ExifInterface.f4753er, "Lcom/lxj/easyadapter/MultiItemTypeAdapter;", "data", "", "mLayoutId", "", "(Ljava/util/List;I)V", "getMLayoutId", "()I", "setMLayoutId", "(I)V", "bind", "", "holder", "Lcom/lxj/easyadapter/ViewHolder;", "t", "position", "(Lcom/lxj/easyadapter/ViewHolder;Ljava/lang/Object;I)V", "easy-adapter_release"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.lxj.easyadapter.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class EasyAdapter<T> extends MultiItemTypeAdapter<T> {

    /* renamed from: b */
    private int f25492b;

    /* renamed from: a */
    protected abstract void mo10557a(@NotNull ViewHolder fVar, T t, int i);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EasyAdapter(@NotNull List<? extends T> data, int i) {
        super(data);
        Intrinsics.checkParameterIsNotNull(data, "data");
        this.f25492b = i;
        m10878a(new ItemDelegate<T>() { // from class: com.lxj.easyadapter.b.1
            @Override // com.lxj.easyadapter.ItemDelegate
            /* renamed from: a */
            public boolean mo10895a(T t, int i2) {
                return true;
            }

            @Override // com.lxj.easyadapter.ItemDelegate
            /* renamed from: a */
            public int mo10897a() {
                return EasyAdapter.this.m10899a();
            }

            @Override // com.lxj.easyadapter.ItemDelegate
            /* renamed from: a */
            public void mo10896a(@NotNull ViewHolder holder, T t, int i2) {
                Intrinsics.checkParameterIsNotNull(holder, "holder");
                EasyAdapter.this.mo10557a(holder, (ViewHolder) t, i2);
            }
        });
    }

    /* renamed from: a */
    protected final int m10899a() {
        return this.f25492b;
    }

    /* renamed from: a */
    protected final void m10898a(int i) {
        this.f25492b = i;
    }
}
