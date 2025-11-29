package com.seven.movie.user.mvp.p113ui.fragment;

import com.seven.movie.user.mvp.adapter.QuestionAdapter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m231d2 = {"<anonymous>", "Lcom/seven/movie/user/mvp/adapter/QuestionAdapter;", "invoke"}, m230k = 3, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.fragment.FeedBackNewFragment$questionAdapter$2 */
/* loaded from: classes6.dex */
public final class FeedBackNewFragment$questionAdapter$2 extends Lambda implements Function0<QuestionAdapter> {
    public static final FeedBackNewFragment$questionAdapter$2 INSTANCE = new FeedBackNewFragment$questionAdapter$2();

    FeedBackNewFragment$questionAdapter$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final QuestionAdapter invoke() {
        return new QuestionAdapter();
    }
}
