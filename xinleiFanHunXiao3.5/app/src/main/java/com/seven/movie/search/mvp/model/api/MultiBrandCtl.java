package com.seven.movie.search.mvp.model.api;

import com.seven.movie.commonsdk.core.RouterHub;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b"}, m104d2 = {"Lcom/seven/movie/search/mvp/model/api/MultiBrandCtl;", "", "()V", "hasLongVideo", "", "provideSearchFragmentRouters", "", "", "provideSearchTitles", "", "()[Ljava/lang/String;", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes3.dex */
public class MultiBrandCtl {
    public boolean hasLongVideo() {
        return true;
    }

    @NotNull
    public List<String> provideSearchFragmentRouters() {
        List<String> listOf;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/svideo/SearchResultLongVideoFilterFragment", "/little_video/SearchResultShortVideoFragment", RouterHub.SearchResultGroup.SEARCH_RESULT_USER});
        return listOf;
    }

    @NotNull
    public String[] provideSearchTitles() {
        return new String[]{"长视频", "短视频", "用户"};
    }
}
