package com.niming.weipa.ui.main;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.a;
import com.niming.weipa.model.SignInModel;
import com.niming.weipa.ui.main.widget.SignInHistoryItemView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SignInDetailAdapter.kt */
/* loaded from: classes2.dex */
public final class b extends a<SignInModel.SignIniBean.IniBean> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable SignInModel.SignIniBean.IniBean iniBean) {
        if (view instanceof SignInHistoryItemView) {
            ((SignInHistoryItemView) view).setData(iniBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new SignInHistoryItemView(context);
    }
}
