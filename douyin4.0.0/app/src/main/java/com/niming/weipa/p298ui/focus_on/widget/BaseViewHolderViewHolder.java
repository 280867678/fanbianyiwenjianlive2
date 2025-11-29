package com.niming.weipa.p298ui.focus_on.widget;

import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseViewHolder.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0015\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\t¨\u0006\n"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", ExifInterface.f6164ex, "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "update", "", "t", "(Ljava/lang/Object;)V", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class BaseViewHolderViewHolder<T> extends RecyclerView.AbstractC0959t {
    /* renamed from: a */
    public abstract void mo7858a(T t);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewHolderViewHolder(@NotNull View itemView) {
        super(itemView);
        Intrinsics.checkParameterIsNotNull(itemView, "itemView");
    }
}
