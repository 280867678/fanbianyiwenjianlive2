package com.niming.weipa.ui.focus_on.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.a;
import com.niming.baseadapter.c;
import com.niming.weipa.R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.ui.focus_on.widget.VipTypeTopActivityItemView;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VipTypeTopAdAdapter.kt */
/* loaded from: classes2.dex */
public final class d0 extends a<Ad2> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable Ad2 ad2) {
        if (view instanceof VipTypeTopActivityItemView) {
            ((VipTypeTopActivityItemView) view).setData(ad2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new VipTypeTopActivityItemView(context);
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull c holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        if (!com.niming.weipa.c.a.a((Activity) getContext()) && (holder.itemView instanceof VipTypeTopActivityItemView)) {
            LogUtils.b("onViewRecycled  VipTypeTopAdAdapter ");
            View view = holder.itemView;
            if (view != null) {
                com.niming.framework.image.a.c(getContext()).a((View) ((ImageView) ((VipTypeTopActivityItemView) view).a(R.id.ivCopy)));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.VipTypeTopActivityItemView");
        }
    }
}
