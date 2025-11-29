package com.niming.weipa.ui.focus_on.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.a;
import com.niming.weipa.ui.focus_on.widget.FloorLabelItemView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FloorLabelAdapter.kt */
/* loaded from: classes2.dex */
public final class h extends a<String> {
    private boolean o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.o0 = z;
    }

    public final void a(boolean z) {
        this.o0 = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        FloorLabelItemView floorLabelItemView = new FloorLabelItemView(context);
        floorLabelItemView.setServing(this.o0);
        return floorLabelItemView;
    }

    public final boolean d() {
        return this.o0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable String str) {
        if (view instanceof FloorLabelItemView) {
            ((FloorLabelItemView) view).setData(str);
        }
    }
}
