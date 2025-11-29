package com.seven.movie.community.app.service;

import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.SessionPosts;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0004J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/community/app/service/PostsSessionSingleton;", "", "()V", "POSTS_KEY", "", "cleanSession", "", "generateKey", "id", "getSessionData", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "getUsefulSessionList", "", "putSessionData", "", "data", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class PostsSessionSingleton {
    public static final PostsSessionSingleton INSTANCE = new PostsSessionSingleton();
    private static final String POSTS_KEY = "POSTS_KEY_";

    @Nullable
    public final PageResponse getSessionData(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return null;
    }

    public final boolean putSessionData(@NotNull PageResponse data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return false;
    }

    private PostsSessionSingleton() {
    }

    @NotNull
    public final List<PageResponse> getUsefulSessionList() {
        return new ArrayList();
    }

    public final void cleanSession() {
        SessionManager sessionManager = SessionManager.getDefault();
        Set<String> postKeys = sessionManager.fetchCommonKey(POSTS_KEY);
        Intrinsics.checkNotNullExpressionValue(postKeys, "postKeys");
        for (String str : postKeys) {
            SessionPosts sessionPosts = (SessionPosts) sessionManager.getCommonCache(str, SessionPosts.class, null);
            if (sessionPosts != null && !sessionPosts.checkTime()) {
                sessionManager.clearCommonKey(str);
            }
        }
    }

    private final String generateKey(String str) {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        int userId = sessionManager.getUserId();
        return "POSTS_KEY__" + str + '_' + userId;
    }
}
