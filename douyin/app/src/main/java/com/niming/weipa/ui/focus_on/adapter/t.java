package com.niming.weipa.ui.focus_on.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.a;
import com.niming.weipa.model.LouFengDetailModel;
import com.niming.weipa.ui.focus_on.widget.LouFengDetailEnvironmentItemview;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengDetailChildEnvironmentAdapter.kt */
/* loaded from: classes2.dex */
public final class t extends a<LouFengDetailModel> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable LouFengDetailModel louFengDetailModel) {
        if (view instanceof LouFengDetailEnvironmentItemview) {
            ((LouFengDetailEnvironmentItemview) view).setData(louFengDetailModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new LouFengDetailEnvironmentItemview(context);
    }
}
