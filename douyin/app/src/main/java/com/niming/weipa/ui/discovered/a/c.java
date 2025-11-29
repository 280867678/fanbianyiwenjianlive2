package com.niming.weipa.ui.discovered.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.b;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.ui.discovered.widget.DiscoverSortOtherTypeViewItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoverTypeOtherAdapter.kt */
/* loaded from: classes2.dex */
public final class c extends b<VideoInfo> {
    private Function2<? super View, ? super Integer, Unit> q0;

    public c(@Nullable Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.b
    @NotNull
    protected View a(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new DiscoverSortOtherTypeViewItem(context);
    }

    @Override // com.niming.baseadapter.b
    @NotNull
    protected View b(@Nullable Context context, int i, @Nullable ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable VideoInfo videoInfo) {
        if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("空空乳液～～");
        } else {
            boolean z = view instanceof DiscoverSortOtherTypeViewItem;
        }
    }

    public final void a(@NotNull Function2<? super View, ? super Integer, Unit> method) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        this.q0 = method;
    }
}
