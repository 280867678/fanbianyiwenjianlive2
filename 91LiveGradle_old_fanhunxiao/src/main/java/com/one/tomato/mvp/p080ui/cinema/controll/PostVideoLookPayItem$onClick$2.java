package com.one.tomato.mvp.p080ui.cinema.controll;

import android.content.Context;
import android.view.View;
import com.one.tomato.mvp.p080ui.vip.p081ui.VipActivity;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.controll.PostVideoLookPayItem$onClick$2 */
/* compiled from: PostVideoLookPayItem.kt */
public final class PostVideoLookPayItem$onClick$2 implements View.OnClickListener {
    final /* synthetic */ PostVideoLookPayItem this$0;

    PostVideoLookPayItem$onClick$2(PostVideoLookPayItem postVideoLookPayItem) {
        this.this$0 = postVideoLookPayItem;
    }

    public final void onClick(View view) {
        VipActivity.Companion companion = VipActivity.Companion;
        Context context = this.this$0.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        companion.startActivity(context);
    }
}
