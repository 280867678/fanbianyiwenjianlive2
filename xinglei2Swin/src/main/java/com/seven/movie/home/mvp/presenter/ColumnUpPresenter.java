package com.seven.movie.home.mvp.presenter;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commondata.entity.rep.UpFilePoster;
import com.seven.movie.commondata.entity.rep.UpFilePoster.UpIdInfoBean;
import com.seven.movie.commonres.adapter.multihelper.BaseTypeItemHelper;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonres.utils.VideoBuyTipsManager;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonsdk.core.RouterHub.ContentComponent;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.PlayerComponent;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.commonservice.ad.service.PlayerModelService;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.cache.entity.ISessionSysConfig;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.content.bean.VideoSize;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.dialog.service.PaymentListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.operation.bean.ShareModule;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.home.R;
import com.seven.movie.home.mvp.contract.ColumnUpContract$Model;
import com.seven.movie.home.mvp.contract.ColumnUpContract$View;
import com.seven.movie.home.mvp.listener.UpPlayerOperaListener;
import com.seven.movie.home.mvp.ui.adapter.MultiTypeItemAdapter;
import com.seven.movie.home.mvp.ui.adapter.oldmulti.MultiTypeItemHelper;
import com.seven.movie.home.mvp.ui.utils.PlayerTransform;
import com.seven.movie.home.mvp.ui.view.VideoPlayerView;
import com.seven.movie.player.mvp.model.PreviewBean;
import com.seven.movie.player.mvp.model.entity.req.HistoryInfoq;
import com.seven.movie.player.mvp.ui.widget.player.HVideoView;
import com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView;
import com.seven.movie.player.mvp.uitls.PlayerShareUtils;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000×\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000*\u0001\u001e\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00012\u00020\u0006B\u0017\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\b\u0010F\u001a\u00020GH\u0002J\u0018\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020%2\u0006\u0010J\u001a\u00020%H\u0002J\b\u0010K\u001a\u00020GH\u0002J\b\u0010L\u001a\u00020GH\u0002J\u0006\u0010M\u001a\u00020GJ\u0010\u0010N\u001a\u00020G2\u0006\u0010O\u001a\u00020'H\u0016J\u0018\u0010P\u001a\u00020G2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020%H\u0002J\b\u0010R\u001a\u00020\u0011H\u0002J,\u0010S\u001a\u00020G2\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020W0U2\u0006\u0010X\u001a\u0002012\u0006\u0010J\u001a\u00020%H\u0002J \u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Z0\u00042\u000e\u0010[\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\u0016\u0010\\\u001a\u00020G2\u0006\u0010]\u001a\u00020\u00112\u0006\u0010^\u001a\u00020%J\u0018\u0010_\u001a\u00020G2\u0006\u0010`\u001a\u00020\u00112\u0006\u0010a\u001a\u00020'H\u0002J \u0010b\u001a\u00020G2\u0006\u0010I\u001a\u00020%2\u0006\u0010D\u001a\u00020E2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010c\u001a\u00020G2\u0006\u0010D\u001a\u00020EH\u0002J\u000e\u0010d\u001a\b\u0012\u0002\b\u0003\u0018\u00010eH\u0014J\u0010\u0010f\u001a\u00020+2\u0006\u0010g\u001a\u00020hH\u0002J\b\u0010i\u001a\u0004\u0018\u000107J \u0010j\u001a\u00020G2\u0006\u0010I\u001a\u00020%2\u0006\u0010k\u001a\u00020%2\u0006\u0010Q\u001a\u00020%H\u0002J\u0018\u0010l\u001a\u00020G2\u0006\u0010k\u001a\u00020%2\u0006\u0010m\u001a\u00020\u0011H\u0002J\u0018\u0010n\u001a\u00020G2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010o\u001a\u00020\u0011H\u0002J \u0010n\u001a\u00020G2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010o\u001a\u00020\u00112\u0006\u0010p\u001a\u00020\u0011H\u0002J\u0010\u0010q\u001a\u00020h2\u0006\u0010I\u001a\u00020%H\u0002J\u0010\u0010r\u001a\u00020h2\u0006\u0010I\u001a\u00020%H\u0002J\b\u0010s\u001a\u00020GH\u0002J \u0010t\u001a\u00020G2\u0006\u0010I\u001a\u00020%2\u0006\u0010u\u001a\u00020\u00112\u0006\u0010J\u001a\u00020%H\u0016J\u0012\u0010v\u001a\u00020G2\b\u0010w\u001a\u0004\u0018\u00010xH\u0014J\b\u0010y\u001a\u00020GH\u0016J\b\u0010z\u001a\u00020GH\u0014J\u0010\u0010{\u001a\u00020G2\u0006\u0010O\u001a\u00020'H\u0002J\b\u0010|\u001a\u00020GH\u0016J\u0010\u0010}\u001a\u00020G2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0018\u0010}\u001a\u00020G2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010~\u001a\u00020\u0011H\u0002J\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030UH\u0014J\u001f\u0010\u0001\u001a\u00020G2\t\u0010\u0001\u001a\u0004\u0018\u00010h2\t\u0010\u0001\u001a\u0004\u0018\u00010hH\u0002J$\u0010\u0001\u001a\u00020G2\u0007\u0010\u0001\u001a\u00020%2\u0007\u0010\u0001\u001a\u00020%2\u0007\u0010\u0001\u001a\u00020%H\u0002J\u0012\u0010\u0001\u001a\u00020G2\u0007\u0010\u0001\u001a\u00020%H\u0007J\t\u0010\u0001\u001a\u00020GH\u0002J\u0007\u0010\u0001\u001a\u00020GJ\u0007\u0010\u0001\u001a\u00020GJ\u0019\u0010\u0001\u001a\u00020G2\u0006\u0010m\u001a\u00020\u00112\u0006\u0010k\u001a\u00020%H\u0002J\u0012\u0010\u0001\u001a\u00020G2\u0007\u0010\u0001\u001a\u00020+H\u0002J\t\u0010\u0001\u001a\u00020GH\u0002J!\u0010\u0001\u001a\u00020G2\u0006\u0010I\u001a\u00020%2\u0006\u0010k\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0012\u0010\u0001\u001a\u00020G2\u0007\u0010\u0001\u001a\u00020hH\u0007J\u0013\u0010\u0001\u001a\u00020G2\b\u0010\u0001\u001a\u00030\u0001H\u0016R\u001b\u0010\n\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0018X.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u00020\u001eX\u000e¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010*\u001a\u0004\u0018\u00010+X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00100\u001a\u0004\u0018\u000101X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0010\u00106\u001a\u0004\u0018\u000107X\u000e¢\u0006\u0002\n\u0000R\u001c\u00108\u001a\u0004\u0018\u000109X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX.¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010EX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0001"}, d2 = {"Lcom/seven/movie/home/mvp/presenter/ColumnUpPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/home/mvp/contract/ColumnUpContract$Model;", "Lcom/seven/movie/home/mvp/contract/ColumnUpContract$View;", "", "Lcom/seven/movie/commondata/entity/rep/UpFilePoster;", "Lcom/seven/movie/home/mvp/listener/UpPlayerOperaListener;", "model", "rootView", "(Lcom/seven/movie/home/mvp/contract/ColumnUpContract$Model;Lcom/seven/movie/home/mvp/contract/ColumnUpContract$View;)V", "feedBackServiceBizService", "Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "getFeedBackServiceBizService", "()Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "feedBackServiceBizService$delegate", "Lkotlin/Lazy;", "isCanPlay", "", "()Z", "setCanPlay", "(Z)V", "lVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listener", "com/seven/movie/home/mvp/presenter/ColumnUpPresenter$listener$1", "Lcom/seven/movie/home/mvp/presenter/ColumnUpPresenter$listener$1;", "mADService", "Lcom/seven/movie/commonservice/ad/service/ADBizService;", "mContentModelService", "Lcom/seven/movie/commonservice/content/service/ContentModelService;", "mPosition", "", "mVideoView", "Lcom/seven/movie/home/mvp/ui/view/VideoPlayerView;", "mWalletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "pVideoAddr", "Lcom/seven/movie/commonservice/ad/bean/PVideoAddr;", "getPVideoAddr", "()Lcom/seven/movie/commonservice/ad/bean/PVideoAddr;", "setPVideoAddr", "(Lcom/seven/movie/commonservice/ad/bean/PVideoAddr;)V", "payLongDialog", "Landroid/view/View;", "getPayLongDialog", "()Landroid/view/View;", "setPayLongDialog", "(Landroid/view/View;)V", "plateColumn", "Lcom/seven/movie/commondata/entity/rep/PlateColumn;", "playBean", "Lcom/seven/movie/commonservice/content/bean/VideoListBean;", "getPlayBean", "()Lcom/seven/movie/commonservice/content/bean/VideoListBean;", "setPlayBean", "(Lcom/seven/movie/commonservice/content/bean/VideoListBean;)V", "playerService", "Lcom/seven/movie/commonservice/ad/service/PlayerModelService;", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "typeHelper", "Lcom/seven/movie/home/mvp/ui/adapter/oldmulti/MultiTypeItemHelper;", "videoDetail", "Lcom/seven/movie/commonservice/ad/bean/PVideoDetail;", "addBanner", "", "addHistory", "id", "position", "addOtherItem", "addTopAd", "back2Portrait", "buyComplete", "videoView", "buyVideo", "playType", "checkRight", "clickItem", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "convertPageData", "", "l", "doCollect", "isCollect", "type", "doFellow", "isFellow", "videoPosterView", "doPlay", "doShare", "exePageRequest", "Lio/reactivex/Observable;", "freeWatch", "freeAddress", "", "getPlateColumn", "getPlayAddress", "playPosition", "getPlayAddressSuccess", "isFree", "getVideoDetail", "isShare", "showLoading", "getVideoId", "getVideoKey", "goCharge", "goDetail", "boolean", "initParameter", "dataBundle", "Landroid/os/Bundle;", "loadFirstData", "loadPageEnd", "onPlay", "onRefresh", "pay2Play", "useTips", "providerAdapter", "queryShareAddr", "url", "name", "refreshPlayerStatus", "firstPosition", "lastPosition", "newState", "refreshUPUI", "videoId", "refreshUserInfoFromKd", "resetPlayer", "resumePlayer", "setPlayerListener", "setpVideoAddr", "pVideoAddress", "showShareTips", "toPlayCheck", "upBackPressed", "msg", "uploadHistory", "history", "Lcom/seven/movie/player/mvp/model/entity/req/HistoryInfoq;", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class ColumnUpPresenter extends HLWBasePagePresenter<ColumnUpContract$Model, ColumnUpContract$View, List<? extends UpFilePoster>> implements UpPlayerOperaListener {
    private final Lazy feedBackServiceBizService$delegate = LazyKt.lazy(ColumnUpPresenter$feedBackServiceBizService$2.INSTANCE);
    private boolean isCanPlay;
    private LVideoModelService lVideoModelService;
    @NotNull
    public LinearLayoutManager layoutManager;
    private ColumnUpPresenter$listener$1 listener;
    private ADBizService mADService;
    private ContentModelService mContentModelService;
    private int mPosition;
    private VideoPlayerView mVideoView;
    private WalletModelService mWalletModelService;
    @Nullable
    private PVideoAddr pVideoAddr;
    @Nullable
    private View payLongDialog;
    private PlateColumn plateColumn;
    @Nullable
    private VideoListBean playBean;
    private PlayerModelService playerService;
    private PopupWindowService popupWindowService;
    private MultiTypeItemHelper typeHelper;
    private PVideoDetail videoDetail;

    private final FeedBackServiceBizService getFeedBackServiceBizService() {
        return (FeedBackServiceBizService) this.feedBackServiceBizService$delegate.getValue();
    }

    @Inject
    public ColumnUpPresenter(@NotNull ColumnUpContract$Model columnUpContract$Model, @NotNull ColumnUpContract$View columnUpContract$View) {
        Intrinsics.checkNotNullParameter(columnUpContract$Model, "model");
        Intrinsics.checkNotNullParameter(columnUpContract$View, "rootView");
        super(columnUpContract$Model, columnUpContract$View);
        this.mPageEngine.newBuilder().setPageSize(10).builder();
        columnUpContract$Model = ARouterUtils.convertServiceForUri(ADComponent.FETCH_AD_SERVICE);
        Intrinsics.checkNotNullExpressionValue(columnUpContract$Model, "ARouterUtils.convertServ…mponent.FETCH_AD_SERVICE)");
        this.mADService = (ADBizService) columnUpContract$Model;
        this.mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE);
        this.playerService = (PlayerModelService) ARouterUtils.convertServiceForUri(PlayerComponent.PLAYER_SERVICE);
        this.mContentModelService = (ContentModelService) ARouterUtils.convertServiceForUri(ContentComponent.CONTENT_SERVICE);
        this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        this.lVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        this.listener = new ColumnUpPresenter$listener$1(this);
    }

    @Nullable
    public final View getPayLongDialog() {
        return this.payLongDialog;
    }

    public final void setPayLongDialog(@Nullable View view) {
        this.payLongDialog = view;
    }

    @NotNull
    public final LinearLayoutManager getLayoutManager() {
        LinearLayoutManager linearLayoutManager = this.layoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
        }
        return linearLayoutManager;
    }

    public final void setLayoutManager(@NotNull LinearLayoutManager linearLayoutManager) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "<set-?>");
        this.layoutManager = linearLayoutManager;
    }

    protected void initParameter(@Nullable Bundle bundle) {
        super.initParameter(bundle);
        String str = null;
        this.plateColumn = bundle != null ? (PlateColumn) bundle.getParcelable("args_column_item") : null;
        ColumnUpContract$View columnUpContract$View = (ColumnUpContract$View) this.mRootView;
        PlateColumn plateColumn = this.plateColumn;
        if (plateColumn != null) {
            str = plateColumn.getPlateName();
        }
        columnUpContract$View.updateTitle(str);
        this.typeHelper = new MultiTypeItemHelper();
    }

    @NotNull
    protected List<Object> convertPageData(@Nullable List<? extends UpFilePoster> list) {
        int i = this.requestDataType;
        if (i == 2 || i == 1) {
            addOtherItem();
        }
        BaseTypeItemHelper baseTypeItemHelper = this.typeHelper;
        String str = "typeHelper";
        if (baseTypeItemHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        baseTypeItemHelper.addList(list, 21);
        list = this.typeHelper;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        return list.getTypeItemLinkedList();
    }

    private final void addOtherItem() {
        addBanner();
        addTopAd();
    }

    private final void addBanner() {
        Object obj;
        ADBizService aDBizService = this.mADService;
        PlateColumn plateColumn = this.plateColumn;
        Collection collection = null;
        List fetchADByKey = aDBizService.fetchADByKey(plateColumn != null ? plateColumn.getBannerAdKey() : null);
        Intrinsics.checkNotNullExpressionValue(fetchADByKey, "mADService.fetchADByKey(plateColumn?.bannerAdKey)");
        plateColumn = this.plateColumn;
        if (plateColumn != null) {
            collection = plateColumn.filterOperationAD(fetchADByKey);
        }
        if (collection != null) {
            if (!collection.isEmpty()) {
                obj = null;
                if (obj != null) {
                    BaseTypeItemHelper baseTypeItemHelper;
                    baseTypeItemHelper = this.typeHelper;
                    if (baseTypeItemHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
                    }
                    baseTypeItemHelper.addItem(collection, 22);
                }
            }
        }
        obj = 1;
        if (obj != null) {
            baseTypeItemHelper = this.typeHelper;
            if (baseTypeItemHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
            }
            baseTypeItemHelper.addItem(collection, 22);
        }
    }

    private final void addTopAd() {
        ADBizService aDBizService = this.mADService;
        PlateColumn plateColumn = this.plateColumn;
        Object obj = null;
        PBootADs fetchOrderADByKey = aDBizService.fetchOrderADByKey(plateColumn != null ? plateColumn.getTopAdKey() : null);
        plateColumn = this.plateColumn;
        if (plateColumn != null) {
            obj = plateColumn.filterOperationAD(fetchOrderADByKey);
        }
        if (obj != null) {
            BaseTypeItemHelper baseTypeItemHelper = this.typeHelper;
            if (baseTypeItemHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
            }
            baseTypeItemHelper.addItem(obj, 23);
        }
    }

    public final void resetPlayer() {
        VideoPlayerView videoPlayerView = this.mVideoView;
        if (videoPlayerView != null) {
            if (videoPlayerView != null) {
                videoPlayerView.finishPlay();
            }
            this.mVideoView = null;
        }
    }

    public final void back2Portrait() {
        VideoPlayerView videoPlayerView = this.mVideoView;
        if (videoPlayerView != null) {
            if (!videoPlayerView.checkParent()) {
                videoPlayerView.getVideoView().goBackPortrait();
            }
            videoPlayerView.getVideoView().getBackButton().postDelayed(new ColumnUpPresenter$back2Portrait$$inlined$let$lambda$1(this), 100);
        }
    }

    public void onRefresh() {
        BaseTypeItemHelper baseTypeItemHelper = this.typeHelper;
        if (baseTypeItemHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        baseTypeItemHelper.initLoader();
        resetPlayer();
        super.onRefresh();
    }

    public void loadFirstData() {
        BaseTypeItemHelper baseTypeItemHelper = this.typeHelper;
        if (baseTypeItemHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        baseTypeItemHelper.initLoader();
        super.loadFirstData();
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter == null) {
            return;
        }
        if (baseQuickAdapter != null) {
            RecyclerView recyclerView = ((MultiTypeItemAdapter) baseQuickAdapter).getRecyclerView();
            recyclerView.removeOnScrollListener(this.listener);
            resetPlayer();
            Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
            LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                this.layoutManager = (LinearLayoutManager) layoutManager;
                recyclerView.addOnScrollListener(this.listener);
                this.mAdapter.setOnItemChildClickListener(new ColumnUpPresenter$loadFirstData$$inlined$let$lambda$1(this));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.home.mvp.ui.adapter.MultiTypeItemAdapter");
    }

    private final void refreshPlayerStatus(int i, int i2, int i3) {
        VideoPlayerView videoPlayerView = this.mVideoView;
        if (videoPlayerView != null) {
            int position = videoPlayerView.getPosition();
            if (i <= position) {
                if (i2 >= position && i3 != 2) {
                    return;
                }
            }
            resetPlayer();
        }
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        BaseTypeItemHelper baseTypeItemHelper = this.typeHelper;
        if (baseTypeItemHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        baseTypeItemHelper.initLoader();
    }

    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new MultiTypeItemAdapter(this);
    }

    @Nullable
    protected Observable<?> exePageRequest() {
        if (this.plateColumn == null) {
            return null;
        }
        ColumnUpContract$Model columnUpContract$Model = (ColumnUpContract$Model) this.mModel;
        BasePageReq basePageReq = this.mPageEngine.getmPage();
        Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
        return columnUpContract$Model.queryUpFilmFlow(basePageReq);
    }

    private final void clickItem(BaseQuickAdapter<MultiTypeItem, BaseViewHolder> baseQuickAdapter, View view, int i) {
        baseQuickAdapter = baseQuickAdapter.getViewByPosition(i, R.id.vp_home_up);
        if (baseQuickAdapter != null) {
            VideoPlayerView videoPlayerView = (VideoPlayerView) baseQuickAdapter;
            view = view.getId();
            if (view == videoPlayerView.getTvFellow().getId()) {
                doFellow(videoPlayerView.isFellow(), videoPlayerView);
                return;
            } else if (view == videoPlayerView.getIvPoster().getId()) {
                onPlay(videoPlayerView);
                return;
            } else if (view == videoPlayerView.getIvShare().getId()) {
                getVideoDetail(videoPlayerView.getModel(), true);
                return;
            } else {
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.home.mvp.ui.view.VideoPlayerView");
    }

    private final void doFellow(boolean z, VideoPlayerView videoPlayerView) {
        UpFilePoster model = videoPlayerView.getModel();
        UpIdInfoBean upIdInfo = model.getUpIdInfo();
        String str = "poster.upIdInfo";
        Intrinsics.checkNotNullExpressionValue(upIdInfo, str);
        String upAvatar = upIdInfo.getUpAvatar();
        UpIdInfoBean upIdInfo2 = model.getUpIdInfo();
        Intrinsics.checkNotNullExpressionValue(upIdInfo2, str);
        int upUid = upIdInfo2.getUpUid();
        UpIdInfoBean upIdInfo3 = model.getUpIdInfo();
        Intrinsics.checkNotNullExpressionValue(upIdInfo3, str);
        ShortAuthorRep shortAuthorRep = new ShortAuthorRep(upAvatar, upUid, upIdInfo3.getUpName());
        upIdInfo = model.getUpIdInfo();
        shortAuthorRep.setRelation(upIdInfo != null ? upIdInfo.getRelation() : 0);
        LVideoModelService lVideoModelService = this.lVideoModelService;
        if (lVideoModelService != null) {
            lVideoModelService.subscribeUpUser(composeHasLoading(this.mRootView), shortAuthorRep, new ColumnUpPresenter$doFellow$1(this, z, model, videoPlayerView));
        }
    }

    private final void onPlay(VideoPlayerView videoPlayerView) {
        UpFilePoster model = videoPlayerView.getModel();
        VideoPlayerView videoPlayerView2 = this.mVideoView;
        if (videoPlayerView2 != null) {
            videoPlayerView2.finishPlay();
        }
        PlayerManager.getInstance().onRelease();
        EventBus.getDefault().post("", PLAY_SCREEN.CLOSE_VIDEO);
        this.mVideoView = videoPlayerView;
        if (model.getIsFree() != 1) {
            getVideoDetail(model, false);
        } else {
            getVideoDetail(model, false);
        }
    }

    private final void pay2Play(UpFilePoster upFilePoster) {
        pay2Play(upFilePoster, true);
    }

    private final void pay2Play(UpFilePoster upFilePoster, boolean z) {
        if (VideoBuyTipsManager.INSTANCE.getVideoBuyTips() || !z) {
            buyVideo(upFilePoster, true);
            return;
        }
        PopupWindowService popupWindowService = this.popupWindowService;
        if (popupWindowService != null) {
            boolean isIfCurrentIsFullscreen;
            z = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(z, "mRootView");
            Context hActivity = ((ColumnUpContract$View) z).getHActivity();
            z = upFilePoster.getUpIdInfo();
            Intrinsics.checkNotNullExpressionValue(z, "model.upIdInfo");
            String upName = z.getUpName();
            Double valueOf = Double.valueOf((double) upFilePoster.getPrice());
            PaymentListener columnUpPresenter$pay2Play$1 = new ColumnUpPresenter$pay2Play$1(this, upFilePoster);
            upFilePoster = this.mVideoView;
            if (upFilePoster != null) {
                upFilePoster = upFilePoster.getVideoView();
                if (upFilePoster != null) {
                    isIfCurrentIsFullscreen = upFilePoster.isIfCurrentIsFullscreen();
                    upFilePoster = popupWindowService.paymentLongVideoView(hActivity, upName, valueOf, columnUpPresenter$pay2Play$1, isIfCurrentIsFullscreen);
                }
            }
            isIfCurrentIsFullscreen = false;
            upFilePoster = popupWindowService.paymentLongVideoView(hActivity, upName, valueOf, columnUpPresenter$pay2Play$1, isIfCurrentIsFullscreen);
        } else {
            upFilePoster = null;
        }
        this.payLongDialog = upFilePoster;
    }

    private final void buyVideo(UpFilePoster upFilePoster, int i) {
        AddressInfoq addressInfoq = new AddressInfoq(0, 0, null, 7, null);
        addressInfoq.setVodId(upFilePoster.getId());
        addressInfoq.setPlayType(i);
        i = this.lVideoModelService;
        if (i != 0) {
            i.buyLongVideo(compose(this.mApplication, this.mRootView), addressInfoq, new ColumnUpPresenter$buyVideo$1(this, upFilePoster));
        }
    }

    private final void showShareTips() {
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        ObjectRef objectRef = new ObjectRef();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = this.mApplication.getString(com.seven.movie.player.R.string.ready_play_no_count);
        Intrinsics.checkNotNullExpressionValue(string, "mApplication.getString(c…ring.ready_play_no_count)");
        Object[] objArr = new Object[0];
        string = String.format(string, Arrays.copyOf(objArr, objArr.length));
        String str = "java.lang.String.format(format, *args)";
        Intrinsics.checkNotNullExpressionValue(string, str);
        objectRef.element = string;
        if (sessionUser != null && sessionUser.isPromoteVipSwitch()) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string2 = this.mApplication.getString(com.seven.movie.player.R.string.ready_play_no_count_send_vip);
            Intrinsics.checkNotNullExpressionValue(string2, "mApplication.getString(c…y_play_no_count_send_vip)");
            Object[] objArr2 = new Object[]{Integer.valueOf(sessionUser.getPromoteNum1()), Integer.valueOf(sessionUser.getPromoteNum2())};
            String format = String.format(string2, Arrays.copyOf(objArr2, objArr2.length));
            Intrinsics.checkNotNullExpressionValue(format, str);
            objectRef.element = format;
        }
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        Context hActivity = ((ColumnUpContract$View) iView).getHActivity();
        if (hActivity != null) {
            Dialog jumpDialog = new JumpDialog(hActivity, true, false);
            jumpDialog.setContent((String) objectRef.element);
            jumpDialog.setLeftText("充值VIP");
            jumpDialog.setRightText("立即分享");
            jumpDialog.onCancelClickListener(new ColumnUpPresenter$showShareTips$$inlined$let$lambda$1(this, objectRef));
            jumpDialog.onConfirmClickListener(ColumnUpPresenter$showShareTips$1$1$2.INSTANCE);
            jumpDialog.show();
        }
    }

    private final void goCharge() {
        if (ChannelInfoMgr.getPaySwitch()) {
            refreshUserInfoFromKd();
            StartActivityUtils.promotionVIPBuy();
            return;
        }
        ToastUtils.showShort("功能正在维护中，请稍后尝试");
    }

    private final void refreshUserInfoFromKd() {
        WalletModelService walletModelService = this.mWalletModelService;
        if (walletModelService != null) {
            walletModelService.reflushUserInfoFromKd(composeNoLoading(), new ColumnUpPresenter$refreshUserInfoFromKd$1());
        }
    }

    private final void setpVideoAddr(PVideoAddr pVideoAddr) {
        this.pVideoAddr = pVideoAddr;
    }

    @Nullable
    public final VideoListBean getPlayBean() {
        return this.playBean;
    }

    public final void setPlayBean(@Nullable VideoListBean videoListBean) {
        this.playBean = videoListBean;
    }

    public final boolean isCanPlay() {
        return this.isCanPlay;
    }

    public final void setCanPlay(boolean z) {
        this.isCanPlay = z;
    }

    @Nullable
    public final PVideoAddr getPVideoAddr() {
        return this.pVideoAddr;
    }

    public final void setPVideoAddr(@Nullable PVideoAddr pVideoAddr) {
        this.pVideoAddr = pVideoAddr;
    }

    private final void getVideoDetail(UpFilePoster upFilePoster, boolean z) {
        getVideoDetail(upFilePoster, z, true);
    }

    private final void getVideoDetail(UpFilePoster upFilePoster, boolean z, boolean z2) {
        IntRef intRef = new IntRef();
        intRef.element = upFilePoster.getId();
        if (z2) {
            PopupWindowService popupWindowService = this.popupWindowService;
            if (popupWindowService != null) {
                IView iView = this.mRootView;
                Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
                popupWindowService.showLoading(((ColumnUpContract$View) iView).getHActivity());
            }
        }
        PlayerModelService playerModelService = this.playerService;
        if (playerModelService != null) {
            Observable videoDetail = playerModelService.getVideoDetail(intRef.element);
            if (videoDetail != null) {
                Observable compose = videoDetail.compose(composeNoLoading());
                if (compose != null) {
                    compose.subscribe(new ColumnUpPresenter$getVideoDetail$1(this, z2, z, intRef, upFilePoster, this.mApplication));
                }
            }
        }
    }

    private final void doShare(PVideoDetail pVideoDetail) {
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        Intrinsics.checkNotNull(sessionUser);
        Intrinsics.checkNotNullExpressionValue(sessionUser, "SessionManager.getDefault().sessionUser!!");
        String invitationCode = sessionUser.getInvitationCode();
        String shareHtmlAddr = pVideoDetail.getShareHtmlAddr();
        int id = pVideoDetail.getId();
        int type = pVideoDetail.getType();
        ClientIdentity clientIdentity = ClientIdentity.getDefault();
        Intrinsics.checkNotNullExpressionValue(clientIdentity, "ClientIdentity.getDefault()");
        queryShareAddr(ShareUtils.getShareHandleContent(shareHtmlAddr, id, type, 0, clientIdentity.getChannel(), invitationCode), pVideoDetail.getName());
        new ShareModule(pVideoDetail.getId(), StringUtils.emptyString(pVideoDetail.getName()), 0, pVideoDetail.getType()).record();
    }

    private final void queryShareAddr(String str, String str2) {
        if (str != null) {
            PlayerModelService playerModelService = this.playerService;
            if (playerModelService != null) {
                str = playerModelService.queryShareAddr(str);
                if (str != null) {
                    str = str.compose(composeHasLoading(this.mApplication, this.mRootView));
                    if (str != null) {
                        str.subscribe(new ColumnUpPresenter$queryShareAddr$$inlined$let$lambda$1(this, str2));
                    }
                }
            }
        }
    }

    private final void doPlay(int i, PVideoDetail pVideoDetail, UpFilePoster upFilePoster) {
        this.videoDetail = pVideoDetail;
        Iterable episodeList = pVideoDetail.getEpisodeList();
        if (episodeList != null) {
            Iterable<VideoListBean> arrayList = new ArrayList();
            for (Object next : episodeList) {
                VideoListBean videoListBean = (VideoListBean) next;
                Intrinsics.checkNotNullExpressionValue(videoListBean, "it");
                if (videoListBean.isIsHighlight()) {
                    arrayList.add(next);
                }
            }
            for (VideoListBean videoListBean2 : arrayList) {
                this.playBean = videoListBean2;
            }
        }
        this.isCanPlay = pVideoDetail.isCanPlay();
        String commonCache = SessionManager.getDefault().getCommonCache(getVideoKey(i));
        if (commonCache == null) {
            commonCache = "0";
        }
        toPlayCheck(i, PlayerTransform.INSTANCE.getPosition(commonCache, (pVideoDetail != null ? Integer.valueOf(pVideoDetail.getPosition()) : null).intValue()), upFilePoster);
    }

    private final void toPlayCheck(int i, int i2, UpFilePoster upFilePoster) {
        PVideoDetail pVideoDetail = this.videoDetail;
        if (pVideoDetail == null) {
            return;
        }
        if (pVideoDetail.isCanPlay()) {
            getPlayAddress(i, i2, 6);
        } else if (upFilePoster.getIsFree() != 1) {
            if (pVideoDetail.isNeedPay() != 0) {
                if (upFilePoster.getFreeDuration() != 0) {
                    i = pVideoDetail.getFreeAddr();
                    if (i != 0) {
                        if (i.length() != 0) {
                            i = 0;
                            if (i != 0) {
                                i = pVideoDetail.getFreeAddr();
                                Intrinsics.checkNotNullExpressionValue(i, "freeAddr");
                                setpVideoAddr(freeWatch(i));
                                getPlayAddressSuccess(0, true);
                                return;
                            }
                        }
                    }
                    i = 1;
                    if (i != 0) {
                        i = pVideoDetail.getFreeAddr();
                        Intrinsics.checkNotNullExpressionValue(i, "freeAddr");
                        setpVideoAddr(freeWatch(i));
                        getPlayAddressSuccess(0, true);
                        return;
                    }
                }
                pay2Play(upFilePoster);
            }
        } else if (checkRight() != null) {
            getPlayAddress(i, i2, 6);
        } else {
            showShareTips();
        }
    }

    private final PVideoAddr freeWatch(String str) {
        PVideoAddr pVideoAddr = new PVideoAddr();
        VideoType videoType = new VideoType();
        videoType.setFree(str);
        pVideoAddr.setM3u8FormatMap(videoType);
        str = new VideoSize();
        str.setFree(Integer.valueOf(0));
        pVideoAddr.setSizeMap(str);
        return pVideoAddr;
    }

    private final boolean checkRight() {
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "mSessionUser");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        Intrinsics.checkNotNull(sessionUser);
        String str = "mSessionUser.sessionUser!!";
        Intrinsics.checkNotNullExpressionValue(sessionUser, str);
        if (sessionUser.isViewNoLimit()) {
            return true;
        }
        SessionUser sessionUser2 = iSessionUser.getSessionUser();
        Intrinsics.checkNotNull(sessionUser2);
        Intrinsics.checkNotNullExpressionValue(sessionUser2, str);
        if (sessionUser2.getViewElse() >= 1) {
            return true;
        }
        return false;
    }

    private final void getPlayAddress(int i, int i2, int i3) {
        ObjectRef objectRef = new ObjectRef();
        objectRef.element = new AddressInfoq(0, 0, null, 7, null);
        ((AddressInfoq) objectRef.element).setPlayType(i3);
        ((AddressInfoq) objectRef.element).setVodId(i);
        PVideoDetail pVideoDetail = this.videoDetail;
        if (pVideoDetail != null) {
            i = this.playerService;
            if (i != 0) {
                i = i.getPlayAddress((AddressInfoq) objectRef.element);
                if (i != 0) {
                    i = i.compose(composeNoLoading());
                    if (i != 0) {
                        i.subscribe(new ColumnUpPresenter$getPlayAddress$$inlined$let$lambda$1(pVideoDetail, this.mApplication, this, objectRef, i2));
                    }
                }
            }
        }
    }

    private final void addHistory(int i, int i2) {
        HistoryInfoq historyInfoq = new HistoryInfoq();
        historyInfoq.setId(i);
        historyInfoq.setType(2);
        historyInfoq.setPosition(i2);
        uploadHistory(historyInfoq);
    }

    private final void getPlayAddressSuccess(int i, boolean z) {
        PVideoAddr pVideoAddr = this.pVideoAddr;
        if (pVideoAddr != null) {
            VideoPlayerView videoPlayerView = this.mVideoView;
            if (videoPlayerView != null) {
                PreviewBean previewBean;
                setPlayerListener(z, i);
                HVideoView videoView = videoPlayerView.getVideoView();
                if (i > 0) {
                    videoView.setLastPosition(i);
                }
                videoView.setIpfsMapBean(pVideoAddr.getIpfsMap());
                videoView.setVideoDetail(this.videoDetail);
                i = pVideoAddr.getVideoRes();
                if (z) {
                    ISessionSysConfig iSessionSysConfig = SessionManager.getDefault();
                    VideoType m3u8FormatMap = pVideoAddr.getM3u8FormatMap();
                    Intrinsics.checkNotNullExpressionValue(m3u8FormatMap, "address.m3u8FormatMap");
                    i.add(new ResourceEntity("试看", iSessionSysConfig.getVideoHost(m3u8FormatMap.getFree()), 0, 5));
                }
                z = this.videoDetail;
                if (z) {
                    z = z.getName();
                    if (z) {
                        videoView.setResourceAndPlay(i, z);
                        i = this.videoDetail;
                        if (i != 0) {
                            z = videoView.getVideoInfo();
                            Intrinsics.checkNotNullExpressionValue(z, "videoInfo");
                            previewBean = new PreviewBean();
                            previewBean.setpVideoAddr(this.pVideoAddr);
                            z.setLike(i.isIsLike());
                            previewBean.setVideoId(getVideoId(i.getId()));
                            i = Unit.INSTANCE;
                            z.setPreviewBean(previewBean);
                        }
                    }
                }
                z = "";
                videoView.setResourceAndPlay(i, z);
                i = this.videoDetail;
                if (i != 0) {
                    z = videoView.getVideoInfo();
                    Intrinsics.checkNotNullExpressionValue(z, "videoInfo");
                    previewBean = new PreviewBean();
                    previewBean.setpVideoAddr(this.pVideoAddr);
                    z.setLike(i.isIsLike());
                    previewBean.setVideoId(getVideoId(i.getId()));
                    i = Unit.INSTANCE;
                    z.setPreviewBean(previewBean);
                }
            }
        }
    }

    private final String getVideoKey(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("vrecord_");
        stringBuilder.append(getVideoId(i));
        return stringBuilder.toString();
    }

    private final String getVideoId(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        stringBuilder.append("_0");
        return stringBuilder.toString();
    }

    private final void setPlayerListener(boolean z, int i) {
        VideoPlayerView videoPlayerView = this.mVideoView;
        if (videoPlayerView != null) {
            videoPlayerView.getVideoView().closeAds();
            videoPlayerView.setStatusListener(new ColumnUpPresenter$setPlayerListener$$inlined$apply$lambda$1(videoPlayerView, this, z, i));
        }
    }

    public final void doCollect(boolean z, int i) {
        PVideoDetail pVideoDetail = this.videoDetail;
        if (pVideoDetail != null) {
            int id = pVideoDetail.getId();
            ContentModelService contentModelService;
            if (z) {
                DeleteLikeq deleteLikeq = new DeleteLikeq();
                deleteLikeq.setId(CollectionsKt.listOf(Integer.valueOf(id)));
                deleteLikeq.setLikesType(i);
                contentModelService = this.mContentModelService;
                Intrinsics.checkNotNull(contentModelService);
                contentModelService.deleteCollect(composeHasLoading(this.mApplication, this.mRootView), new ColumnUpPresenter$doCollect$$inlined$let$lambda$1(deleteLikeq, this, z, i), deleteLikeq);
                return;
            }
            Likeq likeq = new Likeq();
            likeq.setId(Integer.valueOf(id));
            likeq.setLikesType(i);
            contentModelService = this.mContentModelService;
            Intrinsics.checkNotNull(contentModelService);
            contentModelService.addCollect(composeHasLoading(this.mApplication, this.mRootView), new ColumnUpPresenter$doCollect$$inlined$let$lambda$2(likeq, this, z, i), likeq);
        }
    }

    public void uploadHistory(@NotNull HistoryInfoq historyInfoq) {
        Intrinsics.checkNotNullParameter(historyInfoq, Gamep.HISTORY);
        VideoPlayerView videoPlayerView = this.mVideoView;
        if (videoPlayerView != null) {
            UpPlayerVideoView videoView = videoPlayerView.getVideoView();
            if (videoView != null && videoView.isFree()) {
                return;
            }
        }
        SessionManager.getDefault().putCommonCache(getVideoKey(historyInfoq.getId()), String.valueOf(historyInfoq.getPosition() * 1000));
        videoPlayerView = this.mVideoView;
        if (videoPlayerView != null && videoPlayerView.getVideoView() != null) {
            ColumnUpContract$Model columnUpContract$Model = (ColumnUpContract$Model) this.mModel;
            if (columnUpContract$Model != null) {
                Observable addHistory = columnUpContract$Model.addHistory(historyInfoq);
                if (addHistory != null) {
                    addHistory = addHistory.compose(Transformer.getInstance().composeNoLoading());
                    if (addHistory != null) {
                        addHistory.subscribe(new ColumnUpPresenter$uploadHistory$$inlined$let$lambda$1(this, historyInfoq));
                    }
                }
            }
        }
    }

    public void goDetail(int i, boolean z, int i2) {
        ViewParent parent;
        this.mPosition = i2;
        i2 = this.mVideoView;
        if (i2 != 0) {
            i2 = i2.getVideoView();
            if (i2 != 0 && i2.isPlaying()) {
                PVideoDetail pVideoDetail = this.videoDetail;
                if (pVideoDetail != null && pVideoDetail.getId() == i && i2.isFree() == 0) {
                    i2 = 1;
                    if (i2 == 0) {
                        i2 = this.videoDetail;
                        if (i2 != 0) {
                            i2.setCanPlay(true);
                        }
                        i2 = this.mVideoView;
                        if (i2 != 0) {
                            i2 = i2.getVideoView();
                            if (i2 != 0) {
                                parent = i2.getParent();
                                if (parent == null) {
                                    ((ViewGroup) parent).removeView(i2);
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                                }
                            }
                        }
                        i2 = PlayerShareUtils.INSTANCE;
                        VideoPlayerView videoPlayerView = this.mVideoView;
                        i2.setMPlayer(videoPlayerView == null ? videoPlayerView.getVideoView() : null);
                        StartActivityUtils.playerActivity(i, z, this.videoDetail, this.pVideoAddr, 6);
                    }
                    StartActivityUtils.playerActivity(i, z, 0, 6);
                    return;
                }
            }
        }
        i2 = 0;
        if (i2 == 0) {
            StartActivityUtils.playerActivity(i, z, 0, 6);
            return;
        }
        i2 = this.videoDetail;
        if (i2 != 0) {
            i2.setCanPlay(true);
        }
        i2 = this.mVideoView;
        if (i2 != 0) {
            i2 = i2.getVideoView();
            if (i2 != 0) {
                parent = i2.getParent();
                if (parent == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                }
                ((ViewGroup) parent).removeView(i2);
            }
        }
        i2 = PlayerShareUtils.INSTANCE;
        VideoPlayerView videoPlayerView2 = this.mVideoView;
        if (videoPlayerView2 == null) {
        }
        i2.setMPlayer(videoPlayerView2 == null ? videoPlayerView2.getVideoView() : null);
        StartActivityUtils.playerActivity(i, z, this.videoDetail, this.pVideoAddr, 6);
    }

    public final void resumePlayer() {
        View mPlayer = PlayerShareUtils.INSTANCE.getMPlayer();
        if (mPlayer != null) {
            ViewParent parent = mPlayer.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(mPlayer);
                VideoPlayerView videoPlayerView = this.mVideoView;
                if (videoPlayerView != null) {
                    videoPlayerView.addPlayerView();
                    videoPlayerView.getVideoView().setPlayerModel(2);
                    setPlayerListener(false, videoPlayerView.getPlayPosition());
                    if (!(PlayerShareUtils.INSTANCE.isPlaying() && videoPlayerView.getVideoView().isPlaying())) {
                        resetPlayer();
                    }
                    PlayerShareUtils.INSTANCE.remove();
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    public void buyComplete(@NotNull VideoPlayerView videoPlayerView) {
        Intrinsics.checkNotNullParameter(videoPlayerView, "videoView");
        if (this.mVideoView == null) {
            this.mVideoView = videoPlayerView;
        }
        videoPlayerView = this.mVideoView;
        if (videoPlayerView != null) {
            pay2Play(videoPlayerView.getModel());
        }
    }

    @Subscriber(tag = "up_player_back_pressed")
    public final void upBackPressed(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        str = this.mVideoView;
        if (str != null) {
            str = str.getVideoView();
            if (str != null && !str.isLockLand() && str.isIfCurrentIsFullscreen()) {
                str.getBackButton().callOnClick();
            }
        }
    }

    @Subscriber(tag = "up_player_refresh_up_ui")
    public final void refreshUPUI(int i) {
        i = this.mPosition;
        if (i >= 0) {
            i = this.mAdapter.getViewByPosition(i, R.id.vp_home_up);
            if (i != 0) {
                VideoPlayerView videoPlayerView = (VideoPlayerView) i;
                videoPlayerView.getModel().setHasBuy(true);
                videoPlayerView.changeBuyStatus();
                if (videoPlayerView.getVideoView().isFree()) {
                    videoPlayerView.changeUrl();
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.home.mvp.ui.view.VideoPlayerView");
        }
    }

    @Nullable
    public final PlateColumn getPlateColumn() {
        return this.plateColumn;
    }
}
