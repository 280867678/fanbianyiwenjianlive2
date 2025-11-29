package com.seven.movie.content.mvp.model.api;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.launcher.ARouter;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class MultiBrandCtl {
    public boolean providerHasTab() {
        return true;
    }

    public String[] providerTitles() {
        return new String[]{"帖子", "长视频", "短视频", "女优"};
    }

    public List<Fragment> providerTabFragments() {
        ArrayList arrayList = new ArrayList();
        Fragment fragment = (Fragment) ARouter.getInstance().build(RouterHub.CommunityComponent.COMMUNITY_QUERY_POSTS).navigation();
        Bundle bundle = new Bundle();
        bundle.putInt(EventBusHub.Community.QUERY_TYPE, 2);
        fragment.setArguments(bundle);
        arrayList.add(fragment);
        arrayList.add((HLWBasePageFragment) ARouter.getInstance().build(RouterHub.SVIDEO_COLLECT_FRAGMENT).navigation());
        arrayList.add((HLWBasePageFragment) ARouter.getInstance().build(RouterHub.LVideo.MY_LIKE_LVIDEO).navigation());
        arrayList.add((HLWBasePageFragment) ARouter.getInstance().build(RouterHub.ACTRESS_COLLECT_FRAGMENT).navigation());
        return arrayList;
    }
}
