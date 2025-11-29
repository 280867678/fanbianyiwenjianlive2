package com.seven.movie.home.mvp.ui.adapter;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.COLLECT;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.event.CollectEvent;
import com.seven.movie.home.R;
import com.seven.movie.home.mvp.ui.view.AvatarView;
import java.util.List;
import org.simple.eventbus.EventBus;

public class ActressAdapter extends HLWBaseAdapter<PActress, HLWBaseViewHolder> {
    public static final String EVENT_ATTENTION_ACTRESS_FAIL = "event_attention_actress_fail";

    public ActressAdapter(int i) {
        super(i);
    }

    public ActressAdapter(int i, @Nullable List<PActress> list) {
        super(i, list);
    }

    protected void convert(final HLWBaseViewHolder hLWBaseViewHolder, final PActress pActress) {
        hLWBaseViewHolder.getmHImageConfig().providerPlaceholderAvatar();
        final AvatarView avatarView = (AvatarView) hLWBaseViewHolder.getView(R.id.movie_avatar_view);
        if (pActress != null) {
            avatarView.bindData(pActress.getHeadImg(), pActress.getName(), pActress.getVodNum(), pActress.isIsLike());
            avatarView.onAttentionClick(new HOnClickListener() {
                public void onMultiClick(View view) {
                    if (SessionManager.getDefault().isLogin() == null) {
                        EventBus.getDefault().post("", EventBusHub.OPEN_LOGIN_DIALOG);
                        return;
                    }
                    view = new Likeq();
                    view.setId(Integer.valueOf(pActress.getId()));
                    view.setLikesType(3);
                    CollectEvent collectEvent = new CollectEvent();
                    collectEvent.setPosition(hLWBaseViewHolder.getLayoutPosition());
                    collectEvent.setLikeq(view);
                    collectEvent.setEventTag(ActressAdapter.EVENT_ATTENTION_ACTRESS_FAIL);
                    if (pActress.isIsLike() != null) {
                        EventBus.getDefault().post(collectEvent, COLLECT.COLLECT_ACTION_REMOVE);
                    } else {
                        EventBus.getDefault().post(collectEvent, COLLECT.COLLECT_ACTION_ADD);
                    }
                    view = pActress;
                    view.setIsLike(view.isIsLike() ^ 1);
                    avatarView.attentionActress();
                }
            });
            avatarView.setOnClickListener(new HOnClickListener() {
                public void onMultiClick(View view) {
                    view = new Bundle();
                    pActress.setModuleType(2);
                    view.putParcelable(EventBusHub.ARGS_ACTRESS_INFO, pActress);
                    StartActivityUtils.startActressDetail(view);
                }
            });
        }
    }
}
