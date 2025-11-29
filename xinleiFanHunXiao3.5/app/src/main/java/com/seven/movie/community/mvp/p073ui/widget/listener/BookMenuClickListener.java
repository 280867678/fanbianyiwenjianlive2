package com.seven.movie.community.mvp.p073ui.widget.listener;

import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/listener/BookMenuClickListener;", "", "onMenuClick", "", "postsMenuRep", "Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "onNextClick", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.widget.listener.BookMenuClickListener */
/* loaded from: classes11.dex */
public interface BookMenuClickListener {
    void onMenuClick(@NotNull PostsMenuRep postsMenuRep);

    void onNextClick(@NotNull PostsMenuRep postsMenuRep);
}
