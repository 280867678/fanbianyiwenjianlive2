package com.seven.movie.search.mvp.p101ui.activity;

import com.seven.movie.search.mvp.p101ui.adapter.SearchContentAdapter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "Lcom/seven/movie/search/mvp/ui/adapter/SearchContentAdapter;", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.search.mvp.ui.activity.ApplyMovieSearchActivity$searchContentAdapter$2 */
/* loaded from: classes3.dex */
final class ApplyMovieSearchActivity$searchContentAdapter$2 extends Lambda implements Function0<SearchContentAdapter> {
    public static final ApplyMovieSearchActivity$searchContentAdapter$2 INSTANCE = new ApplyMovieSearchActivity$searchContentAdapter$2();

    ApplyMovieSearchActivity$searchContentAdapter$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final SearchContentAdapter invoke() {
        return new SearchContentAdapter();
    }
}
