package com.seven.movie.home.mvp.ui.adapter;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.rep.UpFilePoster;
import com.seven.movie.commondata.entity.rep.UpFilePoster.UpIdInfoBean;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub.UP_PLAYER;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.home.R;
import com.seven.movie.home.mvp.listener.UpPlayerOperaListener;
import com.seven.movie.home.mvp.ui.view.VideoPlayerView;
import com.seven.movie.player.mvp.model.entity.req.HistoryInfoq;
import com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView;
import com.seven.movie.player.mvp.ui.widget.player.VideoOperationListener;
import com.seven.movie.player.mvp.ui.widget.player.VideoOperationListener$DefaultImpls;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0011\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J$\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0014H\u0016J\u0018\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0014H\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0007¨\u0006\u001f"}, d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/UpItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "listener", "Lcom/seven/movie/home/mvp/listener/UpPlayerOperaListener;", "(Lcom/seven/movie/home/mvp/listener/UpPlayerOperaListener;)V", "operaListener", "getOperaListener", "()Lcom/seven/movie/home/mvp/listener/UpPlayerOperaListener;", "setOperaListener", "buyComplete", "", "videoView", "Landroid/view/View;", "convert", "viewHolder", "item", "position", "", "goUpUserInfo", "model", "Lcom/seven/movie/commondata/entity/rep/UpFilePoster;", "layout", "onClosePlay", "id", "", "onFullScreen", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "viewType", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UpItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> implements VideoOperationListener {
    @Nullable
    private UpPlayerOperaListener operaListener;

    public int viewType() {
        return 21;
    }

    public void onPlay() {
        VideoOperationListener$DefaultImpls.onPlay(this);
    }

    @Nullable
    public final UpPlayerOperaListener getOperaListener() {
        return this.operaListener;
    }

    public final void setOperaListener(@Nullable UpPlayerOperaListener upPlayerOperaListener) {
        this.operaListener = upPlayerOperaListener;
    }

    public UpItemProvider(@Nullable UpPlayerOperaListener upPlayerOperaListener) {
        this.operaListener = upPlayerOperaListener;
    }

    public int layout() {
        return R.layout.item_home_up_video;
    }

    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable MultiTypeItem multiTypeItem, int i) {
        ObjectRef objectRef = new ObjectRef();
        VideoPlayerView videoPlayerView = null;
        objectRef.element = multiTypeItem != null ? (UpFilePoster) multiTypeItem.getData() : null;
        if (((UpFilePoster) objectRef.element) != null) {
            int id;
            ImageView ivUp;
            if (hLWBaseViewHolder != null) {
                videoPlayerView = (VideoPlayerView) hLWBaseViewHolder.getView(R.id.vp_home_up);
            }
            VideoPlayerView videoPlayerView2 = videoPlayerView;
            if (videoPlayerView2 != null) {
                videoPlayerView2.bindData((UpFilePoster) objectRef.element);
            }
            if (videoPlayerView2 != null) {
                videoPlayerView2.setPosition(i);
            }
            if (videoPlayerView2 != null) {
                videoPlayerView2.setOperationListener(this);
            }
            if (videoPlayerView2 != null) {
                ImageView ivPoster = videoPlayerView2.getIvPoster();
                if (ivPoster != null) {
                    id = ivPoster.getId();
                    if (hLWBaseViewHolder != null) {
                        hLWBaseViewHolder.addOnClickListener(new int[]{id});
                    }
                }
            }
            if (videoPlayerView2 != null) {
                TextView tvFellow = videoPlayerView2.getTvFellow();
                if (tvFellow != null) {
                    id = tvFellow.getId();
                    if (hLWBaseViewHolder != null) {
                        hLWBaseViewHolder.addOnClickListener(new int[]{id});
                    }
                }
            }
            if (videoPlayerView2 != null) {
                UpIdInfoBean upIdInfo = ((UpFilePoster) objectRef.element).getUpIdInfo();
                videoPlayerView2.setUserType(upIdInfo != null ? upIdInfo.getUserType() : 0);
            }
            if (videoPlayerView2 != null) {
                ivUp = videoPlayerView2.getIvUp();
                if (ivUp != null) {
                    ivUp.setOnClickListener(new UpItemProvider$convert$$inlined$let$lambda$1(1000, this, hLWBaseViewHolder, objectRef, i));
                }
            }
            if (videoPlayerView2 != null) {
                TextView tvUpName = videoPlayerView2.getTvUpName();
                if (tvUpName != null) {
                    tvUpName.setOnClickListener(new UpItemProvider$convert$$inlined$let$lambda$2(1000, this, hLWBaseViewHolder, objectRef, i));
                }
            }
            if (videoPlayerView2 != null) {
                ivUp = videoPlayerView2.getIvComment();
                if (ivUp != null) {
                    ivUp.setOnClickListener(new UpItemProvider$convert$$inlined$let$lambda$3(1000, this, hLWBaseViewHolder, objectRef, i));
                }
            }
            if (videoPlayerView2 != null) {
                videoPlayerView2.setOnClickListener(new UpItemProvider$convert$$inlined$let$lambda$4(1000, this, hLWBaseViewHolder, objectRef, i));
            }
            if (videoPlayerView2 != null) {
                multiTypeItem = videoPlayerView2.getIvShare();
                if (multiTypeItem != null) {
                    multiTypeItem = multiTypeItem.getId();
                    if (hLWBaseViewHolder != null) {
                        hLWBaseViewHolder.addOnClickListener(new int[]{multiTypeItem});
                    }
                }
            }
        }
    }

    private final void goUpUserInfo(UpFilePoster upFilePoster) {
        Bundle bundle = new Bundle();
        UpIdInfoBean upIdInfo = upFilePoster.getUpIdInfo();
        String str = "model.upIdInfo";
        Intrinsics.checkNotNullExpressionValue(upIdInfo, str);
        String upAvatar = upIdInfo.getUpAvatar();
        UpIdInfoBean upIdInfo2 = upFilePoster.getUpIdInfo();
        Intrinsics.checkNotNullExpressionValue(upIdInfo2, str);
        int upUid = upIdInfo2.getUpUid();
        upFilePoster = upFilePoster.getUpIdInfo();
        Intrinsics.checkNotNullExpressionValue(upFilePoster, str);
        bundle.putParcelable(ApiConstant.DATA, new ShortAuthorRep(upAvatar, upUid, upFilePoster.getUpName()));
        bundle.putInt("type", 1);
        StartActivityUtils.upInfo(bundle);
    }

    public void onFullScreen(@NotNull UpPlayerVideoView upPlayerVideoView) {
        Intrinsics.checkNotNullParameter(upPlayerVideoView, "videoView");
        EventBus.getDefault().post(upPlayerVideoView, UP_PLAYER.FULL_SCREEN);
    }

    public void onClosePlay(int i, long j) {
        HistoryInfoq historyInfoq = new HistoryInfoq();
        historyInfoq.setId(i);
        historyInfoq.setPosition((int) (j / ((long) 1000)));
        historyInfoq.setType(2);
        i = this.operaListener;
        if (i != 0) {
            i.uploadHistory(historyInfoq);
        }
    }

    public void buyComplete(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "videoView");
        UpPlayerOperaListener upPlayerOperaListener = this.operaListener;
        if (upPlayerOperaListener != null) {
            upPlayerOperaListener.buyComplete((VideoPlayerView) view);
        }
    }
}
