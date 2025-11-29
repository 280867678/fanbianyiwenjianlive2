package com.one.tomato.mvp.p080ui.login.view;

import android.view.View;
import android.widget.ImageView;
import com.one.tomato.R$id;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.RegisterActivity$addListener$14 */
/* compiled from: RegisterActivity.kt */
public final class RegisterActivity$addListener$14 implements View.OnClickListener {
    final /* synthetic */ RegisterActivity this$0;

    RegisterActivity$addListener$14(RegisterActivity registerActivity) {
        this.this$0 = registerActivity;
    }

    public final void onClick(View view) {
        ImageView imageView = (ImageView) this.this$0._$_findCachedViewById(R$id.iv_select_protocol);
        Intrinsics.checkExpressionValueIsNotNull(imageView, "iv_select_protocol");
        ImageView imageView2 = (ImageView) this.this$0._$_findCachedViewById(R$id.iv_select_protocol);
        Intrinsics.checkExpressionValueIsNotNull(imageView2, "iv_select_protocol");
        imageView.setSelected(!imageView2.isSelected());
    }
}
