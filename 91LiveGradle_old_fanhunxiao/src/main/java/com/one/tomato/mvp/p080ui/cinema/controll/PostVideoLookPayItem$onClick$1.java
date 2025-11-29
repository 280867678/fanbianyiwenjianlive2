package com.one.tomato.mvp.p080ui.cinema.controll;

import android.view.View;
import com.one.tomato.p083ui.mine.MyShareActivity;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.controll.PostVideoLookPayItem$onClick$1 */
/* compiled from: PostVideoLookPayItem.kt */
public final class PostVideoLookPayItem$onClick$1 implements View.OnClickListener {
    final /* synthetic */ PostVideoLookPayItem this$0;

    PostVideoLookPayItem$onClick$1(PostVideoLookPayItem postVideoLookPayItem) {
        this.this$0 = postVideoLookPayItem;
    }

    public final void onClick(View view) {
        MyShareActivity.startActivity(this.this$0.getContext());
    }
}
