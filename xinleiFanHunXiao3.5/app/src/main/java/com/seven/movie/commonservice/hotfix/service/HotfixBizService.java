package com.seven.movie.commonservice.hotfix.service;

import com.seven.movie.commonservice.common.BizCallback;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\nH&J\u0018\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH&J\b\u0010\r\u001a\u00020\nH&¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/commonservice/hotfix/service/HotfixBizService;", "", "checkUpdatePatch", "", "hasNewPatch", "", "patchName", "", "hasUpdatePatch", "loadHotfix", "", "bizCallback", "Lcom/seven/movie/commonservice/common/BizCallback;", "rollbackPatch", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface HotfixBizService {
    int checkUpdatePatch();

    boolean hasNewPatch(@NotNull String str);

    boolean hasUpdatePatch();

    void loadHotfix();

    void loadHotfix(@Nullable BizCallback<Object> bizCallback);

    void rollbackPatch();
}
