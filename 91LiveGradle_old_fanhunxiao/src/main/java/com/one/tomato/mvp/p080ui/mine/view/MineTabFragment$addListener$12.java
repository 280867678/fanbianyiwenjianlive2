package com.one.tomato.mvp.p080ui.mine.view;

import android.content.Context;
import android.view.View;
import com.one.tomato.mvp.p080ui.vip.p081ui.VipActivity;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$12 */
/* compiled from: MineTabFragment.kt */
public final class MineTabFragment$addListener$12 implements View.OnClickListener {
    final /* synthetic */ MineTabFragment this$0;

    MineTabFragment$addListener$12(MineTabFragment mineTabFragment) {
        this.this$0 = mineTabFragment;
    }

    public final void onClick(View view) {
        VipActivity.Companion companion = VipActivity.Companion;
        Context context = this.this$0.getMContext();
        if (context != null) {
            companion.startActivity(context);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
