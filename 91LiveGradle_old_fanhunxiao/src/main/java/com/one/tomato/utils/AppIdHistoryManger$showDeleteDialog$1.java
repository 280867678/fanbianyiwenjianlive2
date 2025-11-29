package com.one.tomato.utils;

import android.app.Activity;
import android.view.View;
import kotlin.jvm.internal.Ref$ObjectRef;

/* access modifiers changed from: package-private */
/* compiled from: AppIdHistoryManger.kt */
public final class AppIdHistoryManger$showDeleteDialog$1 implements View.OnClickListener {
    final /* synthetic */ Activity $context;
    final /* synthetic */ Ref$ObjectRef $dialog;
    final /* synthetic */ String $packagename;

    AppIdHistoryManger$showDeleteDialog$1(Activity activity, String str, Ref$ObjectRef ref$ObjectRef) {
        this.$context = activity;
        this.$packagename = str;
        this.$dialog = ref$ObjectRef;
    }

    public final void onClick(View view) {
        AppIdHistoryManger.INSTANCE.deletePackage(this.$context, this.$packagename);
        this.$dialog.element.dismiss();
    }
}
