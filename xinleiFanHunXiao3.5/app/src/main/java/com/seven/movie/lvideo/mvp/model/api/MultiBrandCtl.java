package com.seven.movie.lvideo.mvp.model.api;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.launcher.ARouter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVAttentionFragment;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVHotFragment;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVRecommendFragment;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LittleVideoTab;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public class MultiBrandCtl {
    public boolean hasHotHeader() {
        return true;
    }

    public int providerShowTabPosition() {
        return 2;
    }

    public List<LittleVideoTab> providerLVideoModel() {
        ArrayList arrayList = new ArrayList();
        LittleVideoTab littleVideoTab = new LittleVideoTab();
        littleVideoTab.title = "热门";
        littleVideoTab.tabFragment = LVHotFragment.newInstance();
        arrayList.add(littleVideoTab);
        LittleVideoTab littleVideoTab2 = new LittleVideoTab();
        littleVideoTab2.title = "关注";
        littleVideoTab2.tabFragment = LVAttentionFragment.newInstance();
        arrayList.add(littleVideoTab2);
        LittleVideoTab littleVideoTab3 = new LittleVideoTab();
        littleVideoTab3.title = "推荐";
        littleVideoTab3.tabFragment = LVRecommendFragment.newInstance();
        arrayList.add(littleVideoTab3);
        return arrayList;
    }

    public String[] getTitles() {
        return new String[]{"帖子", "长视频", "短视频"};
    }

    public List<Fragment> getFragments(int i) {
        ArrayList arrayList = new ArrayList();
        Bundle bundle = new Bundle();
        bundle.putInt(EventBusHub.Community.QUERY_TYPE, 1);
        bundle.putInt(EventBusHub.Community.UP_ID, i);
        Fragment fragment = (Fragment) ARouter.getInstance().build(RouterHub.CommunityComponent.COMMUNITY_QUERY_POSTS).navigation();
        fragment.setArguments(bundle);
        arrayList.add(fragment);
        arrayList.add(createFragment(RouterHub.LVideo.LVIDEO_LONG_UP_FRAGMENT, 1, i, null));
        arrayList.add(createFragment(RouterHub.LVideo.LVIDEO_LISTINFO_FRAGMENT, 3, i, "worksVideoList"));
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
