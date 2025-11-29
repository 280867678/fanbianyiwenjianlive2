package com.seven.movie.lvideo.mvp.model.api;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.launcher.ARouter;
import com.seven.movie.commonsdk.core.EventBusHub.Community;
import com.seven.movie.commonsdk.core.RouterHub.CommunityComponent;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.lvideo.mvp.ui.fragment.LVAttentionFragment;
import com.seven.movie.lvideo.mvp.ui.fragment.LVHotFragment;
import com.seven.movie.lvideo.mvp.ui.fragment.LVRecommendFragment;
import com.seven.movie.lvideo.mvp.ui.fragment.LittleVideoTab;
import java.util.ArrayList;
import java.util.List;

public class MultiBrandCtl {
    public boolean hasHotHeader() {
        return true;
    }

    public int providerShowTabPosition() {
        return 2;
    }

    public List<LittleVideoTab> providerLVideoModel() {
        List<LittleVideoTab> arrayList = new ArrayList();
        LittleVideoTab littleVideoTab = new LittleVideoTab();
        littleVideoTab.title = "热门";
        littleVideoTab.tabFragment = LVHotFragment.newInstance();
        arrayList.add(littleVideoTab);
        littleVideoTab = new LittleVideoTab();
        littleVideoTab.title = "关注";
        littleVideoTab.tabFragment = LVAttentionFragment.newInstance();
        arrayList.add(littleVideoTab);
        littleVideoTab = new LittleVideoTab();
        littleVideoTab.title = "推荐";
        littleVideoTab.tabFragment = LVRecommendFragment.newInstance();
        arrayList.add(littleVideoTab);
        return arrayList;
    }

    public String[] getTitles() {
        return new String[]{"帖子", "长视频", "短视频"};
    }

    public List<Fragment> getFragments(int i) {
        List<Fragment> arrayList = new ArrayList();
        Bundle bundle = new Bundle();
        bundle.putInt(Community.QUERY_TYPE, 1);
        bundle.putInt(Community.UP_ID, i);
        Fragment fragment = (Fragment) ARouter.getInstance().build(CommunityComponent.COMMUNITY_QUERY_POSTS).navigation();
        fragment.setArguments(bundle);
        arrayList.add(fragment);
        arrayList.add(createFragment(LVideo.LVIDEO_LONG_UP_FRAGMENT, 1, i, null));
        arrayList.add(createFragment(LVideo.LVIDEO_LISTINFO_FRAGMENT, 3, i, "worksVideoList"));
        return arrayList;
    }

    public Fragment createFragment(String str, int i, int i2, String str2) {
        Fragment fragment = (Fragment) ARouter.getInstance().build(str).navigation();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putInt(ApiConstant.DATA, i2);
        if (str2 != null) {
            bundle.putString("title", str2);
        }
        fragment.setArguments(bundle);
        return fragment;
    }
}
