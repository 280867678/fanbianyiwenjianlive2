package com.seven.movie.content.mvp.model.api;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.launcher.ARouter;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonsdk.core.EventBusHub.Community;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.CommunityComponent;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import java.util.ArrayList;
import java.util.List;

public class MultiBrandCtl {
    public boolean providerHasTab() {
        return true;
    }

    public String[] providerTitles() {
        return new String[]{"帖子", "长视频", "短视频", "女优"};
    }

    public List<Fragment> providerTabFragments() {
        List<Fragment> arrayList = new ArrayList();
        Fragment fragment = (Fragment) ARouter.getInstance().build(CommunityComponent.COMMUNITY_QUERY_POSTS).navigation();
        Bundle bundle = new Bundle();
        bundle.putInt(Community.QUERY_TYPE, 2);
        fragment.setArguments(bundle);
        HLWBasePageFragment hLWBasePageFragment = (HLWBasePageFragment) ARouter.getInstance().build(RouterHub.SVIDEO_COLLECT_FRAGMENT).navigation();
        HLWBasePageFragment hLWBasePageFragment2 = (HLWBasePageFragment) ARouter.getInstance().build(LVideo.MY_LIKE_LVIDEO).navigation();
        HLWBasePageFragment hLWBasePageFragment3 = (HLWBasePageFragment) ARouter.getInstance().build(RouterHub.ACTRESS_COLLECT_FRAGMENT).navigation();
        arrayList.add(fragment);
        arrayList.add(hLWBasePageFragment);
        arrayList.add(hLWBasePageFragment2);
        arrayList.add(hLWBasePageFragment3);
        return arrayList;
    }
}
