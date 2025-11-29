package com.niming.weipa.ui.focus_on.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.a;
import com.niming.weipa.model.FloorFeelModel;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.ui.focus_on.widget.YuePaoTiYanItemView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YuePaoTiYanAdapter.kt */
/* loaded from: classes2.dex */
public final class f0 extends a<FloorFeelModel> {
    private boolean o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(@NotNull Context context, boolean z) {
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
        return new YuePaoTiYanItemView(context, this.o0);
    }

    public final boolean d() {
        return this.o0;
    }

    public /* synthetic */ f0(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable FloorFeelModel floorFeelModel) {
        if (view instanceof YuePaoTiYanItemView) {
            ((YuePaoTiYanItemView) view).setData(floorFeelModel);
        } else if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("空空乳液～");
        }
    }

    @Nullable
    protected final View a(@Nullable Context context, int i, @Nullable ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }
}
