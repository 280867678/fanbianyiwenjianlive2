package com.seven.movie.home.mvp.p080ui.adapter;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.event.CollectEvent;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.p080ui.view.AvatarView;
import java.util.List;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.home.mvp.ui.adapter.ActressAdapter */
/* loaded from: classes12.dex */
public class ActressAdapter extends HLWBaseAdapter<PActress, HLWBaseViewHolder> {
    public static final String EVENT_ATTENTION_ACTRESS_FAIL = "event_attention_actress_fail";

    public ActressAdapter(int i) {
        super(i);
    }

    public ActressAdapter(int i, @Nullable List<PActress> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(final HLWBaseViewHolder hLWBaseViewHolder, final PActress pActress) {
        hLWBaseViewHolder.getmHImageConfig().providerPlaceholderAvatar();
        final AvatarView avatarView = (AvatarView) hLWBaseViewHolder.getView(C4541R.C4546id.movie_avatar_view);
        if (pActress != null) {
            avatarView.bindData(pActress.getHeadImg(), pActress.getName(), pActress.getVodNum(), pActress.isIsLike());
            avatarView.onAttentionClick(new HOnClickListener() { // from class: com.seven.movie.home.mvp.ui.adapter.ActressAdapter.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    if (!SessionManager.getDefault().isLogin()) {
                        EventBus.getDefault().post("", EventBusHub.OPEN_LOGIN_DIALOG);
                        return;
                    }
                    Likeq likeq = new Likeq();
                    likeq.setId(Integer.valueOf(pActress.getId()));
                    likeq.setLikesType(3);
                    CollectEvent collectEvent = new CollectEvent();
                    collectEvent.setPosition(hLWBaseViewHolder.getLayoutPosition());
                    collectEvent.setLikeq(likeq);
                    collectEvent.setEventTag(ActressAdapter.EVENT_ATTENTION_ACTRESS_FAIL);
                    if (pActress.isIsLike()) {
                        EventBus.getDefault().post(collectEvent, EventBusHub.COLLECT.COLLECT_ACTION_REMOVE);
                    } else {
                        EventBus.getDefault().post(collectEvent, EventBusHub.COLLECT.COLLECT_ACTION_ADD);
                    }
                    PActress pActress2 = pActress;
                    pActress2.setIsLike(!pActress2.isIsLike());
                    avatarView.attentionActress();
                }
            });
            avatarView.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.home.mvp.ui.adapter.ActressAdapter.2
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    Bundle bundle = new Bundle();
                    pActress.setModuleType(2);
                    bundle.putParcelable(EventBusHub.ARGS_ACTRESS_INFO, pActress);
                    StartActivityUtils.startActressDetail(bundle);
                }
            });
        }
    }
}
