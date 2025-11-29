package com.seven.movie.user.mvp.presenter;

import com.seven.movie.user.mvp.adapter.FeedBackOrder2Adapter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/seven/movie/user/mvp/adapter/FeedBackOrder2Adapter;", "invoke"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class FeedBackOrder2Presenter$feedBackOrder2Adapter$2 extends Lambda implements Function0<FeedBackOrder2Adapter> {
    public static final FeedBackOrder2Presenter$feedBackOrder2Adapter$2 INSTANCE = new FeedBackOrder2Presenter$feedBackOrder2Adapter$2();

    FeedBackOrder2Presenter$feedBackOrder2Adapter$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final FeedBackOrder2Adapter invoke() {
        return new FeedBackOrder2Adapter();
    }
}
