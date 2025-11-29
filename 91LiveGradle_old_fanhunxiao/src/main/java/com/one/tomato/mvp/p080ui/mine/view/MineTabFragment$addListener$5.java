package com.one.tomato.mvp.p080ui.mine.view;

import android.content.Context;
import android.view.View;
import com.one.tomato.mvp.p080ui.login.view.LoginActivity;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$5 */
/* compiled from: MineTabFragment.kt */
public final class MineTabFragment$addListener$5 implements View.OnClickListener {
    final /* synthetic */ MineTabFragment this$0;

    MineTabFragment$addListener$5(MineTabFragment mineTabFragment) {
        this.this$0 = mineTabFragment;
    }

    public final void onClick(View view) {
        LoginActivity.Companion companion = LoginActivity.Companion;
        Context context = this.this$0.getMContext();
        if (context != null) {
            companion.startActivity(context);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
