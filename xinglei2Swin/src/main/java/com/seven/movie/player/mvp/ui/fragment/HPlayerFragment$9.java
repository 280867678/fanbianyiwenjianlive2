package com.seven.movie.player.mvp.ui.fragment;

import android.os.Bundle;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonres.adapter.MovieTypeTagAdapter.ItemClickListener;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_CONTAINER;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.TypeBean;
import org.simple.eventbus.EventBus;

class HPlayerFragment$9 implements ItemClickListener {
    final /* synthetic */ HPlayerFragment this$0;

    HPlayerFragment$9(HPlayerFragment hPlayerFragment) {
        this.this$0 = hPlayerFragment;
    }

    public void onTypeItemClick(TypeBean typeBean, int i) {
        i = new Bundle();
        i.putString(EventBusHub.SEARCH_TAG, typeBean.getName());
        i.putString(EventBusHub.SEARCH_TITLE, typeBean.getName());
        i.putBoolean(EventBusHub.SEARCH_AS_ACTIVITY, true);
        if (this.this$0.playerIsActivity == null) {
            typeBean = new PagerData(RouterHub.SEARCH_RESULT, i);
            if (this.this$0.playerIsActivity != 0) {
                typeBean.setPageType(5);
            } else {
                typeBean.setPageType(-1);
            }
            String str = "key";
            if (this.this$0.videoDetail != 0) {
                SessionManager.getDefault().putCommonCache(str, this.this$0.videoDetail.getType());
            } else {
                SessionManager.getDefault().putCommonCache(str, 0);
            }
            EventBus.getDefault().post(typeBean, PLAYER_CONTAINER.INTO_ACTIVITY);
            typeBean = this.this$0;
            if (typeBean.playerIsActivity != 0) {
                typeBean.getActivity().finish();
            }
        }
    }
}
