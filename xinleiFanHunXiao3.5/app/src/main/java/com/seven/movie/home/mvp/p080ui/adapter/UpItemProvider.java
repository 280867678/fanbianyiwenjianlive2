package com.seven.movie.home.mvp.p080ui.adapter;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.delayclick.HOnClickListener;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.rep.UpFilePoster;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.listener.UpPlayerOperaListener;
import com.seven.movie.home.mvp.p080ui.view.VideoPlayerView;
import com.seven.movie.player.mvp.model.entity.req.HistoryInfoq;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView;
import com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0011\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J$\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0014H\u0016J\u0018\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0014H\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0007¨\u0006\u001f"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/UpItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "listener", "Lcom/seven/movie/home/mvp/listener/UpPlayerOperaListener;", "(Lcom/seven/movie/home/mvp/listener/UpPlayerOperaListener;)V", "operaListener", "getOperaListener", "()Lcom/seven/movie/home/mvp/listener/UpPlayerOperaListener;", "setOperaListener", "buyComplete", "", "videoView", "Landroid/view/View;", "convert", "viewHolder", "item", "position", "", "goUpUserInfo", "model", "Lcom/seven/movie/commondata/entity/rep/UpFilePoster;", TtmlNode.TAG_LAYOUT, "onClosePlay", "id", "", "onFullScreen", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "viewType", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.UpItemProvider */
/* loaded from: classes12.dex */
public final class UpItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> implements VideoOperationListener {
    @Nullable
    private UpPlayerOperaListener operaListener;

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 21;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener
    public void onPlay() {
        VideoOperationListener.DefaultImpls.onPlay(this);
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

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4541R.C4548layout.item_home_up_video;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void convert(@Nullable final HLWBaseViewHolder hLWBaseViewHolder, @Nullable MultiTypeItem multiTypeItem, final int i) {
        ImageView ivShare;
        ImageView ivComment;
        TextView tvUpName;
        ImageView ivUp;
        TextView tvFellow;
        ImageView ivPoster;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        VideoPlayerView videoPlayerView = null;
        objectRef.element = multiTypeItem != null ? (UpFilePoster) multiTypeItem.getData() : 0;
        if (((UpFilePoster) objectRef.element) != null) {
            if (hLWBaseViewHolder != null) {
                videoPlayerView = (VideoPlayerView) hLWBaseViewHolder.getView(C4541R.C4546id.vp_home_up);
            }
            if (videoPlayerView != null) {
                videoPlayerView.bindData((UpFilePoster) objectRef.element);
            }
            if (videoPlayerView != null) {
                videoPlayerView.setPosition(i);
            }
            if (videoPlayerView != null) {
                videoPlayerView.setOperationListener(this);
            }
            if (!(videoPlayerView == null || (ivPoster = videoPlayerView.getIvPoster()) == null)) {
                int id = ivPoster.getId();
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.addOnClickListener(id);
                }
            }
            if (!(videoPlayerView == null || (tvFellow = videoPlayerView.getTvFellow()) == null)) {
                int id2 = tvFellow.getId();
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.addOnClickListener(id2);
                }
            }
            if (videoPlayerView != null) {
                UpFilePoster.UpIdInfoBean upIdInfo = ((UpFilePoster) objectRef.element).getUpIdInfo();
                videoPlayerView.setUserType(upIdInfo != null ? upIdInfo.getUserType() : 0);
            }
            if (!(videoPlayerView == null || (ivUp = videoPlayerView.getIvUp()) == null)) {
                ivUp.setOnClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.home.mvp.ui.adapter.UpItemProvider$convert$$inlined$let$lambda$1
                    @Override // com.common.use.delayclick.HOnClickListener
                    public void onMultiClick(@Nullable View view) {
                        this.goUpUserInfo((UpFilePoster) objectRef.element);
                    }
                });
            }
            if (!(videoPlayerView == null || (tvUpName = videoPlayerView.getTvUpName()) == null)) {
                tvUpName.setOnClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.home.mvp.ui.adapter.UpItemProvider$convert$$inlined$let$lambda$2
                    @Override // com.common.use.delayclick.HOnClickListener
                    public void onMultiClick(@Nullable View view) {
                        this.goUpUserInfo((UpFilePoster) objectRef.element);
                    }
                });
            }
            if (!(videoPlayerView == null || (ivComment = videoPlayerView.getIvComment()) == null)) {
                ivComment.setOnClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.home.mvp.ui.adapter.UpItemProvider$convert$$inlined$let$lambda$3
                    @Override // com.common.use.delayclick.HOnClickListener
                    public void onMultiClick(@Nullable View view) {
                        UpPlayerOperaListener operaListener = this.getOperaListener();
                        if (operaListener != null) {
                            operaListener.goDetail(((UpFilePoster) objectRef.element).getId(), true, i);
                        }
                    }
                });
            }
            if (videoPlayerView != null) {
                videoPlayerView.setOnClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.home.mvp.ui.adapter.UpItemProvider$convert$$inlined$let$lambda$4
                    @Override // com.common.use.delayclick.HOnClickListener
                    public void onMultiClick(@Nullable View view) {
                        UpPlayerOperaListener operaListener = this.getOperaListener();
                        if (operaListener != null) {
                            operaListener.goDetail(((UpFilePoster) objectRef.element).getId(), false, i);
                        }
                    }
                });
            }
            if (videoPlayerView != null && (ivShare = videoPlayerView.getIvShare()) != null) {
                int id3 = ivShare.getId();
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.addOnClickListener(id3);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goUpUserInfo(UpFilePoster upFilePoster) {
        Bundle bundle = new Bundle();
        UpFilePoster.UpIdInfoBean upIdInfo = upFilePoster.getUpIdInfo();
        Intrinsics.checkNotNullExpressionValue(upIdInfo, "model.upIdInfo");
        String upAvatar = upIdInfo.getUpAvatar();
        UpFilePoster.UpIdInfoBean upIdInfo2 = upFilePoster.getUpIdInfo();
        Intrinsics.checkNotNullExpressionValue(upIdInfo2, "model.upIdInfo");
        int upUid = upIdInfo2.getUpUid();
        UpFilePoster.UpIdInfoBean upIdInfo3 = upFilePoster.getUpIdInfo();
        Intrinsics.checkNotNullExpressionValue(upIdInfo3, "model.upIdInfo");
        bundle.putParcelable(ApiConstant.DATA, new ShortAuthorRep(upAvatar, upUid, upIdInfo3.getUpName()));
        bundle.putInt("type", 1);
        StartActivityUtils.upInfo(bundle);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener
    public void onFullScreen(@NotNull UpPlayerVideoView videoView) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        EventBus.getDefault().post(videoView, EventBusHub.UP_PLAYER.FULL_SCREEN);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener
    public void onClosePlay(int i, long j) {
        HistoryInfoq historyInfoq = new HistoryInfoq();
        historyInfoq.setId(i);
        historyInfoq.setPosition((int) (j / 1000));
        historyInfoq.setType(2);
        UpPlayerOperaListener upPlayerOperaListener = this.operaListener;
        if (upPlayerOperaListener != null) {
            upPlayerOperaListener.uploadHistory(historyInfoq);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener
    public void buyComplete(@NotNull View videoView) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        UpPlayerOperaListener upPlayerOperaListener = this.operaListener;
        if (upPlayerOperaListener != null) {
            upPlayerOperaListener.buyComplete((VideoPlayerView) videoView);
        }
    }
}
