package com.one.tomato.mvp.p080ui.mine.view;

import android.content.Context;
import android.view.View;
import com.one.tomato.mvp.p080ui.agent.view.AgentHtmlActivity;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$14 */
/* compiled from: MineTabFragment.kt */
public final class MineTabFragment$addListener$14 implements View.OnClickListener {
    final /* synthetic */ MineTabFragment this$0;

    MineTabFragment$addListener$14(MineTabFragment mineTabFragment) {
        this.this$0 = mineTabFragment;
    }

    public final void onClick(View view) {
        AgentHtmlActivity.Companion companion = AgentHtmlActivity.Companion;
        Context context = this.this$0.getMContext();
        if (context != null) {
            companion.startAct(context);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
