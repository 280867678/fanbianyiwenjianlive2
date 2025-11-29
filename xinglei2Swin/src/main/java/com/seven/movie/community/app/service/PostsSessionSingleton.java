package com.seven.movie.community.app.service;

import com.seven.movie.commonservice.cache.entity.ISessionSysConfig;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.SessionPosts;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0004J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/seven/movie/community/app/service/PostsSessionSingleton;", "", "()V", "POSTS_KEY", "", "cleanSession", "", "generateKey", "id", "getSessionData", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "getUsefulSessionList", "", "putSessionData", "", "data", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PostsSessionSingleton {
    public static final PostsSessionSingleton INSTANCE = new PostsSessionSingleton();
    private static final String POSTS_KEY = "POSTS_KEY_";

    @Nullable
    public final PageResponse getSessionData(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        return null;
    }

    public final boolean putSessionData(@NotNull PageResponse pageResponse) {
        Intrinsics.checkNotNullParameter(pageResponse, "data");
        return false;
    }

    private PostsSessionSingleton() {
    }

    @NotNull
    public final List<PageResponse> getUsefulSessionList() {
        return new ArrayList();
    }

    public final void cleanSession() {
        ISessionSysConfig iSessionSysConfig = SessionManager.getDefault();
        Iterable<String> fetchCommonKey = iSessionSysConfig.fetchCommonKey(POSTS_KEY);
        Intrinsics.checkNotNullExpressionValue(fetchCommonKey, "postKeys");
        for (String str : fetchCommonKey) {
            SessionPosts sessionPosts = (SessionPosts) iSessionSysConfig.getCommonCache(str, SessionPosts.class, null);
            if (!(sessionPosts == null || sessionPosts.checkTime())) {
                iSessionSysConfig.clearCommonKey(str);
            }
        }
    }

    private final String generateKey(String str) {
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        int userId = iSessionUser.getUserId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("POSTS_KEY__");
        stringBuilder.append(str);
        stringBuilder.append('_');
        stringBuilder.append(userId);
        return stringBuilder.toString();
    }
}
