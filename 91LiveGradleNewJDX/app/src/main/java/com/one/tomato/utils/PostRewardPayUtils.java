package com.one.tomato.utils;

import com.one.tomato.entity.db.PostRewardId;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PostRewardPayUtils.kt */
/* loaded from: classes3.dex */
public final class PostRewardPayUtils {
    public static final PostRewardPayUtils INSTANCE = new PostRewardPayUtils();

    private PostRewardPayUtils() {
    }

    public final void setPayPost(int i) {
        List<PostRewardId> payPostId = DBUtil.getPayPostId();
        if (!(payPostId == null || payPostId.isEmpty())) {
            for (PostRewardId it2 : payPostId) {
                Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                if (i == it2.getPostId()) {
                    return;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        PostRewardId postRewardId = new PostRewardId();
        postRewardId.setMembeId(DBUtil.getMemberId());
        postRewardId.setPostId(i);
        arrayList.add(postRewardId);
        DBUtil.setPayPostId(arrayList);
    }

    public final boolean isAreadlyPay(int i) {
        List<PostRewardId> payPostId = DBUtil.getPayPostId();
        if (!(payPostId == null || payPostId.isEmpty())) {
            for (PostRewardId it2 : payPostId) {
                Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                if (i == it2.getPostId()) {
                    return true;
                }
            }
        }
        return false;
    }
}
