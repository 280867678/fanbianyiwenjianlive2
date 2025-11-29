package com.one.tomato.mvp.p080ui.main;

import android.view.View;
import com.one.tomato.R$id;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.main.MainTabActivity$addListener$7 */
/* compiled from: MainTabActivity.kt */
public final class MainTabActivity$addListener$7 implements View.OnClickListener {
    final /* synthetic */ MainTabActivity this$0;

    MainTabActivity$addListener$7(MainTabActivity mainTabActivity) {
        this.this$0 = mainTabActivity;
    }

    public final void onClick(View view) {
        View _$_findCachedViewById = this.this$0._$_findCachedViewById(R$id.main_red_point);
        Intrinsics.checkExpressionValueIsNotNull(_$_findCachedViewById, "main_red_point");
        _$_findCachedViewById.setVisibility(8);
        this.this$0.selectTab(MainTabActivity.Companion.getTAB_ITEM_MINE());
    }
}
