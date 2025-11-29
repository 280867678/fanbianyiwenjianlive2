package com.seven.movie.common.hview.precache;

import com.seven.movie.commonservice.player.bean.PreVideo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0004J\u001c\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000fJ\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0016\u0010\u0016\u001a\u00020\n2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/common/hview/precache/PreVideoCache;", "", "()V", "CACHE_EXPIRATION", "", "CACHE_KEY_PRE_VIDEO", "", "CACHE_PRE_VIDEO_CLEAN", "MAX_SEARCH_ID_NUM", "cleanCache", "", "fetchPreVideoById", "Lcom/seven/movie/commonservice/player/bean/PreVideo;", "id", "filterData", "", "preVideoIds", "generateKey", "isExpVideo", "", "videoExp", "", "putData", "preVideoList", "Common_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class PreVideoCache {
    private static final int CACHE_EXPIRATION = 33960000;
    private static final String CACHE_KEY_PRE_VIDEO = "k_p_v_";
    private static final int CACHE_PRE_VIDEO_CLEAN = 34560000;
    public static final PreVideoCache INSTANCE = new PreVideoCache();
    private static final int MAX_SEARCH_ID_NUM = 30;

    private PreVideoCache() {
    }

    public final void putData(@Nullable List<PreVideo> list) {
        if (list != null) {
            Iterator<PreVideo> it2 = list.iterator();
            while (it2.hasNext()) {
                PreVideo next = it2.next();
                int vodId = next.getVodId();
                PreVideo fetchPreVideoById = fetchPreVideoById(vodId);
                String generateKey = generateKey(vodId);
                if (fetchPreVideoById == null) {
                    next.setExpiration(System.currentTimeMillis() + ((long) CACHE_EXPIRATION));
                    PreDB.INSTANCE.putCommonCache(generateKey, next);
                } else {
                    if (INSTANCE.isExpVideo((next != null ? Long.valueOf(next.getExpiration()) : null).longValue())) {
                        next.setExpiration(System.currentTimeMillis() + ((long) CACHE_EXPIRATION));
                        PreDB.INSTANCE.putCommonCache(generateKey, next);
                    }
                }
            }
        }
    }

    @Nullable
    public final PreVideo fetchPreVideoById(int i) {
        return (PreVideo) PreDB.INSTANCE.getCommonCache(generateKey(i), PreVideo.class, null);
    }

    @Nullable
    public final List<Integer> filterData(@NotNull List<Integer> preVideoIds) {
        Intrinsics.checkNotNullParameter(preVideoIds, "preVideoIds");
        if (preVideoIds.isEmpty()) {
            return null;
        }
        ArrayList<Number> arrayList = new ArrayList();
        for (Integer num : preVideoIds) {
            int intValue = num.intValue();
            PreVideo fetchPreVideoById = fetchPreVideoById(intValue);
            if (fetchPreVideoById == null) {
                arrayList.add(Integer.valueOf(intValue));
            } else {
                if (INSTANCE.isExpVideo(fetchPreVideoById.getExpiration())) {
                    arrayList.add(Integer.valueOf(intValue));
                }
            }
        }
        if (arrayList.size() <= 30) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Number number : arrayList) {
            int intValue2 = number.intValue();
            i++;
            if (i <= 30) {
                arrayList2.add(Integer.valueOf(intValue2));
            }
        }
        return arrayList2;
    }

    private final boolean isExpVideo(long j) {
        return j - System.currentTimeMillis() < 0;
    }

    private final String generateKey(int i) {
        return CACHE_KEY_PRE_VIDEO + i;
    }

    public final void cleanCache() {
        Set<String> fetchCommonKey = PreDB.INSTANCE.fetchCommonKey(CACHE_KEY_PRE_VIDEO);
        if (fetchCommonKey == null) {
            fetchCommonKey = new LinkedHashSet<>();
        }
        for (String str : fetchCommonKey) {
            Long l = null;
            PreVideo preVideo = (PreVideo) PreDB.INSTANCE.getCommonCache(str, PreVideo.class, null);
            if (preVideo != null) {
                if (preVideo != null) {
                    l = Long.valueOf(preVideo.getExpiration());
                }
                long longValue = l.longValue();
                if ((longValue + ((long) CACHE_PRE_VIDEO_CLEAN)) - System.currentTimeMillis() < 0) {
                    PreDB.INSTANCE.clearCommonKey(str);
                }
            }
        }
    }
}
