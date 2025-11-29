package com.seven.movie.agent.mvp.p063ui.fragment;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m231d2 = {"<anonymous>", "Landroidx/recyclerview/widget/LinearLayoutManager;", "invoke"}, m230k = 3, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.agent.mvp.ui.fragment.GameCenterKFragment$mLayoutManager$2 */
/* loaded from: classes9.dex */
public final class GameCenterKFragment$mLayoutManager$2 extends Lambda implements Function0<LinearLayoutManager> {
    final /* synthetic */ GameCenterKFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameCenterKFragment$mLayoutManager$2(GameCenterKFragment gameCenterKFragment) {
        super(0);
        this.this$0 = gameCenterKFragment;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final LinearLayoutManager invoke() {
        return new LinearLayoutManager(this.this$0.getActivity());
    }
}
