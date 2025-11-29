package com.niming.weipa.ui.record_video.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.a;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.ui.record_video.widget.PostVideoLabelItemView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PostVideoLabelAdapter.kt */
/* loaded from: classes2.dex */
public final class b extends a<LabelTagInfoModel> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable LabelTagInfoModel labelTagInfoModel) {
        if (view instanceof PostVideoLabelItemView) {
            ((PostVideoLabelItemView) view).setData(labelTagInfoModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new PostVideoLabelItemView(context);
    }
}
