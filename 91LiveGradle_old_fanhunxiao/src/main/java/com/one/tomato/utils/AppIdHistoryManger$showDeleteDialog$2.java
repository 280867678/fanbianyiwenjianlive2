package com.one.tomato.utils;

import android.view.View;
import kotlin.jvm.internal.Ref$ObjectRef;

/* access modifiers changed from: package-private */
/* compiled from: AppIdHistoryManger.kt */
public final class AppIdHistoryManger$showDeleteDialog$2 implements View.OnClickListener {
    final /* synthetic */ Ref$ObjectRef $dialog;

    AppIdHistoryManger$showDeleteDialog$2(Ref$ObjectRef ref$ObjectRef) {
        this.$dialog = ref$ObjectRef;
    }

    public final void onClick(View view) {
        this.$dialog.element.dismiss();
    }
}
