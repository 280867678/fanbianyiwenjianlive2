package com.niming.weipa.f.b.b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.a;
import com.niming.weipa.model.LabelModel;
import com.niming.weipa.ui.search.view.SearchLabelItemView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SearchLableAdapter.kt */
/* loaded from: classes2.dex */
public final class h extends a<LabelModel> {
    public h(@Nullable Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable LabelModel labelModel) {
        if (view instanceof SearchLabelItemView) {
            ((SearchLabelItemView) view).setData(labelModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        SearchLabelItemView searchLabelItemView = new SearchLabelItemView(context);
        searchLabelItemView.addAdapterReference(this);
        return searchLabelItemView;
    }
}
