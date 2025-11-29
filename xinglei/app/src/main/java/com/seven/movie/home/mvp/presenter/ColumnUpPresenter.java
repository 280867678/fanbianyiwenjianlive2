package com.seven.movie.home.mvp.presenter;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.widget.j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commondata.entity.rep.UpFilePoster;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonres.utils.VideoBuyTipsManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.commonservice.ad.service.PlayerModelService;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.content.bean.VideoSize;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.dialog.service.PaymentListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.operation.bean.ShareModule;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.home.R;
import com.seven.movie.home.mvp.contract.ColumnUpContract;
import com.seven.movie.home.mvp.listener.UpPlayerOperaListener;
import com.seven.movie.home.mvp.ui.adapter.MultiTypeItemAdapter;
import com.seven.movie.home.mvp.ui.adapter.oldmulti.MultiTypeItemHelper;
import com.seven.movie.home.mvp.ui.utils.PlayerTransform;
import com.seven.movie.home.mvp.ui.view.VideoPlayerView;
import com.seven.movie.player.mvp.model.PreviewBean;
import com.seven.movie.player.mvp.model.VideoInfo;
import com.seven.movie.player.mvp.model.entity.req.HistoryInfoq;
import com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesAdapter;
import com.seven.movie.player.mvp.ui.widget.log.RecordPlayerLog;
import com.seven.movie.player.mvp.ui.widget.player.FinishScreenListener;
import com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew;
import com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView;
import com.seven.movie.player.mvp.uitls.PlayerShareUtils;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000×\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000*\u0001\u001e\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00012\u00020\u0006B\u0017\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\b\u0010F\u001a\u00020GH\u0002J\u0018\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020%2\u0006\u0010J\u001a\u00020%H\u0002J\b\u0010K\u001a\u00020GH\u0002J\b\u0010L\u001a\u00020GH\u0002J\u0006\u0010M\u001a\u00020GJ\u0010\u0010N\u001a\u00020G2\u0006\u0010O\u001a\u00020'H\u0016J\u0018\u0010P\u001a\u00020G2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020%H\u0002J\b\u0010R\u001a\u00020\u0011H\u0002J,\u0010S\u001a\u00020G2\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020W0U2\u0006\u0010X\u001a\u0002012\u0006\u0010J\u001a\u00020%H\u0002J \u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Z0\u00042\u000e\u0010[\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\u0016\u0010\\\u001a\u00020G2\u0006\u0010]\u001a\u00020\u00112\u0006\u0010^\u001a\u00020%J\u0018\u0010_\u001a\u00020G2\u0006\u0010`\u001a\u00020\u00112\u0006\u0010a\u001a\u00020'H\u0002J \u0010b\u001a\u00020G2\u0006\u0010I\u001a\u00020%2\u0006\u0010D\u001a\u00020E2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010c\u001a\u00020G2\u0006\u0010D\u001a\u00020EH\u0002J\u000e\u0010d\u001a\b\u0012\u0002\b\u0003\u0018\u00010eH\u0014J\u0010\u0010f\u001a\u00020+2\u0006\u0010g\u001a\u00020hH\u0002J\b\u0010i\u001a\u0004\u0018\u000107J \u0010j\u001a\u00020G2\u0006\u0010I\u001a\u00020%2\u0006\u0010k\u001a\u00020%2\u0006\u0010Q\u001a\u00020%H\u0002J\u0018\u0010l\u001a\u00020G2\u0006\u0010k\u001a\u00020%2\u0006\u0010m\u001a\u00020\u0011H\u0002J\u0018\u0010n\u001a\u00020G2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010o\u001a\u00020\u0011H\u0002J \u0010n\u001a\u00020G2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010o\u001a\u00020\u00112\u0006\u0010p\u001a\u00020\u0011H\u0002J\u0010\u0010q\u001a\u00020h2\u0006\u0010I\u001a\u00020%H\u0002J\u0010\u0010r\u001a\u00020h2\u0006\u0010I\u001a\u00020%H\u0002J\b\u0010s\u001a\u00020GH\u0002J \u0010t\u001a\u00020G2\u0006\u0010I\u001a\u00020%2\u0006\u0010u\u001a\u00020\u00112\u0006\u0010J\u001a\u00020%H\u0016J\u0012\u0010v\u001a\u00020G2\b\u0010w\u001a\u0004\u0018\u00010xH\u0014J\b\u0010y\u001a\u00020GH\u0016J\b\u0010z\u001a\u00020GH\u0014J\u0010\u0010{\u001a\u00020G2\u0006\u0010O\u001a\u00020'H\u0002J\b\u0010|\u001a\u00020GH\u0016J\u0010\u0010}\u001a\u00020G2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0018\u0010}\u001a\u00020G2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010~\u001a\u00020\u0011H\u0002J\u0010\u0010\u007f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030UH\u0014J\u001f\u0010\u0080\u0001\u001a\u00020G2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010h2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010hH\u0002J$\u0010\u0083\u0001\u001a\u00020G2\u0007\u0010\u0084\u0001\u001a\u00020%2\u0007\u0010\u0085\u0001\u001a\u00020%2\u0007\u0010\u0086\u0001\u001a\u00020%H\u0002J\u0012\u0010\u0087\u0001\u001a\u00020G2\u0007\u0010\u0088\u0001\u001a\u00020%H\u0007J\t\u0010\u0089\u0001\u001a\u00020GH\u0002J\u0007\u0010\u008a\u0001\u001a\u00020GJ\u0007\u0010\u008b\u0001\u001a\u00020GJ\u0019\u0010\u008c\u0001\u001a\u00020G2\u0006\u0010m\u001a\u00020\u00112\u0006\u0010k\u001a\u00020%H\u0002J\u0012\u0010\u008d\u0001\u001a\u00020G2\u0007\u0010\u008e\u0001\u001a\u00020+H\u0002J\t\u0010\u008f\u0001\u001a\u00020GH\u0002J!\u0010\u0090\u0001\u001a\u00020G2\u0006\u0010I\u001a\u00020%2\u0006\u0010k\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0012\u0010\u0091\u0001\u001a\u00020G2\u0007\u0010\u0092\u0001\u001a\u00020hH\u0007J\u0013\u0010\u0093\u0001\u001a\u00020G2\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H\u0016R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00100\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00108\u001a\u0004\u0018\u000109X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0096\u0001"}, d2 = {"Lcom/seven/movie/home/mvp/presenter/ColumnUpPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/home/mvp/contract/ColumnUpContract$Model;", "Lcom/seven/movie/home/mvp/contract/ColumnUpContract$View;", "", "Lcom/seven/movie/commondata/entity/rep/UpFilePoster;", "Lcom/seven/movie/home/mvp/listener/UpPlayerOperaListener;", "model", "rootView", "(Lcom/seven/movie/home/mvp/contract/ColumnUpContract$Model;Lcom/seven/movie/home/mvp/contract/ColumnUpContract$View;)V", "feedBackServiceBizService", "Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "getFeedBackServiceBizService", "()Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "feedBackServiceBizService$delegate", "Lkotlin/Lazy;", "isCanPlay", "", "()Z", "setCanPlay", "(Z)V", "lVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listener", "com/seven/movie/home/mvp/presenter/ColumnUpPresenter$listener$1", "Lcom/seven/movie/home/mvp/presenter/ColumnUpPresenter$listener$1;", "mADService", "Lcom/seven/movie/commonservice/ad/service/ADBizService;", "mContentModelService", "Lcom/seven/movie/commonservice/content/service/ContentModelService;", "mPosition", "", "mVideoView", "Lcom/seven/movie/home/mvp/ui/view/VideoPlayerView;", "mWalletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "pVideoAddr", "Lcom/seven/movie/commonservice/ad/bean/PVideoAddr;", "getPVideoAddr", "()Lcom/seven/movie/commonservice/ad/bean/PVideoAddr;", "setPVideoAddr", "(Lcom/seven/movie/commonservice/ad/bean/PVideoAddr;)V", "payLongDialog", "Landroid/view/View;", "getPayLongDialog", "()Landroid/view/View;", "setPayLongDialog", "(Landroid/view/View;)V", "plateColumn", "Lcom/seven/movie/commondata/entity/rep/PlateColumn;", "playBean", "Lcom/seven/movie/commonservice/content/bean/VideoListBean;", "getPlayBean", "()Lcom/seven/movie/commonservice/content/bean/VideoListBean;", "setPlayBean", "(Lcom/seven/movie/commonservice/content/bean/VideoListBean;)V", "playerService", "Lcom/seven/movie/commonservice/ad/service/PlayerModelService;", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "typeHelper", "Lcom/seven/movie/home/mvp/ui/adapter/oldmulti/MultiTypeItemHelper;", "videoDetail", "Lcom/seven/movie/commonservice/ad/bean/PVideoDetail;", "addBanner", "", "addHistory", "id", "position", "addOtherItem", "addTopAd", "back2Portrait", "buyComplete", "videoView", "buyVideo", "playType", "checkRight", "clickItem", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "convertPageData", "", "l", "doCollect", "isCollect", "type", "doFellow", "isFellow", "videoPosterView", "doPlay", "doShare", "exePageRequest", "Lio/reactivex/Observable;", "freeWatch", "freeAddress", "", "getPlateColumn", "getPlayAddress", "playPosition", "getPlayAddressSuccess", "isFree", "getVideoDetail", "isShare", "showLoading", "getVideoId", "getVideoKey", "goCharge", "goDetail", "boolean", "initParameter", "dataBundle", "Landroid/os/Bundle;", "loadFirstData", "loadPageEnd", "onPlay", j.e, "pay2Play", "useTips", "providerAdapter", "queryShareAddr", "url", "name", "refreshPlayerStatus", "firstPosition", "lastPosition", "newState", "refreshUPUI", "videoId", "refreshUserInfoFromKd", "resetPlayer", "resumePlayer", "setPlayerListener", "setpVideoAddr", "pVideoAddress", "showShareTips", "toPlayCheck", "upBackPressed", "msg", "uploadHistory", Gamep.HISTORY, "Lcom/seven/movie/player/mvp/model/entity/req/HistoryInfoq;", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class ColumnUpPresenter extends HLWBasePagePresenter<ColumnUpContract.Model, ColumnUpContract.View, List<? extends UpFilePoster>> implements UpPlayerOperaListener {
    private final Lazy feedBackServiceBizService$delegate;
    private boolean isCanPlay;
    @NotNull
    public LinearLayoutManager layoutManager;
    private ADBizService mADService;
    private int mPosition;
    private VideoPlayerView mVideoView;
    @Nullable
    private PVideoAddr pVideoAddr;
    @Nullable
    private View payLongDialog;
    private PlateColumn plateColumn;
    @Nullable
    private VideoListBean playBean;
    private MultiTypeItemHelper typeHelper;
    private PVideoDetail videoDetail;
    private WalletModelService mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
    private PlayerModelService playerService = (PlayerModelService) ARouterUtils.convertServiceForUri(RouterHub.PlayerComponent.PLAYER_SERVICE);
    private ContentModelService mContentModelService = (ContentModelService) ARouterUtils.convertServiceForUri(RouterHub.ContentComponent.CONTENT_SERVICE);
    private PopupWindowService popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    private LVideoModelService lVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
    private ColumnUpPresenter$listener$1 listener = new RecyclerView.OnScrollListener() { // from class: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$listener$1
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i);
            ColumnUpPresenter.this.refreshPlayerStatus(ColumnUpPresenter.this.getLayoutManager().findFirstVisibleItemPosition(), ColumnUpPresenter.this.getLayoutManager().findLastVisibleItemPosition(), i);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public final FeedBackServiceBizService getFeedBackServiceBizService() {
        return (FeedBackServiceBizService) this.feedBackServiceBizService$delegate.getValue();
    }

    public static final /* synthetic */ ColumnUpContract.View access$getMRootView$p(ColumnUpPresenter columnUpPresenter) {
        return (ColumnUpContract.View) columnUpPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v24, types: [com.seven.movie.home.mvp.presenter.ColumnUpPresenter$listener$1] */
    @Inject
    public ColumnUpPresenter(@NotNull ColumnUpContract.Model model, @NotNull ColumnUpContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(ColumnUpPresenter$feedBackServiceBizService$2.INSTANCE);
        this.feedBackServiceBizService$delegate = lazy;
        this.mPageEngine.newBuilder().setPageSize(10).builder();
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_AD_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…mponent.FETCH_AD_SERVICE)");
        this.mADService = (ADBizService) convertServiceForUri;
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

    @Override // com.seven.movie.common.base.HLWBasePresenter
    protected void initParameter(@Nullable Bundle bundle) {
        super.initParameter(bundle);
        String str = null;
        this.plateColumn = bundle != null ? (PlateColumn) bundle.getParcelable("args_column_item") : null;
        ColumnUpContract.View view = (ColumnUpContract.View) this.mRootView;
        PlateColumn plateColumn = this.plateColumn;
        if (plateColumn != null) {
            str = plateColumn.getPlateName();
        }
        view.updateTitle(str);
        this.typeHelper = new MultiTypeItemHelper();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public List<Object> convertPageData(@Nullable List<? extends UpFilePoster> list) {
        int i = this.requestDataType;
        if (i == 2 || i == 1) {
            addOtherItem();
        }
        MultiTypeItemHelper multiTypeItemHelper = this.typeHelper;
        if (multiTypeItemHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiTypeItemHelper.addList(list, 21);
        MultiTypeItemHelper multiTypeItemHelper2 = this.typeHelper;
        if (multiTypeItemHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        return multiTypeItemHelper2.getTypeItemLinkedList();
    }

    private final void addOtherItem() {
        addBanner();
        addTopAd();
    }

    private final void addBanner() {
        ADBizService aDBizService = this.mADService;
        PlateColumn plateColumn = this.plateColumn;
        List<PBootADs> list = null;
        List<PBootADs> fetchADByKey = aDBizService.fetchADByKey(plateColumn != null ? plateColumn.getBannerAdKey() : null);
        Intrinsics.checkNotNullExpressionValue(fetchADByKey, "mADService.fetchADByKey(plateColumn?.bannerAdKey)");
        PlateColumn plateColumn2 = this.plateColumn;
        if (plateColumn2 != null) {
            list = plateColumn2.filterOperationAD(fetchADByKey);
        }
        if (!(list == null || list.isEmpty())) {
            MultiTypeItemHelper multiTypeItemHelper = this.typeHelper;
            if (multiTypeItemHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
            }
            multiTypeItemHelper.addItem(list, 22);
        }
    }

    private final void addTopAd() {
        ADBizService aDBizService = this.mADService;
        PlateColumn plateColumn = this.plateColumn;
        PBootADs pBootADs = null;
        PBootADs fetchOrderADByKey = aDBizService.fetchOrderADByKey(plateColumn != null ? plateColumn.getTopAdKey() : null);
        PlateColumn plateColumn2 = this.plateColumn;
        if (plateColumn2 != null) {
            pBootADs = plateColumn2.filterOperationAD(fetchOrderADByKey);
        }
        if (pBootADs != null) {
            MultiTypeItemHelper multiTypeItemHelper = this.typeHelper;
            if (multiTypeItemHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
            }
            multiTypeItemHelper.addItem(pBootADs, 23);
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
            videoPlayerView.getVideoView().getBackButton().postDelayed(new Runnable() { // from class: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$back2Portrait$$inlined$let$lambda$1
                @Override // java.lang.Runnable
                public final void run() {
                    ColumnUpPresenter.this.resetPlayer();
                }
            }, 100L);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        MultiTypeItemHelper multiTypeItemHelper = this.typeHelper;
        if (multiTypeItemHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiTypeItemHelper.initLoader();
        resetPlayer();
        super.onRefresh();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void loadFirstData() {
        MultiTypeItemHelper multiTypeItemHelper = this.typeHelper;
        if (multiTypeItemHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiTypeItemHelper.initLoader();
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
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                this.layoutManager = (LinearLayoutManager) layoutManager;
                recyclerView.addOnScrollListener(this.listener);
                this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$loadFirstData$$inlined$let$lambda$1
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                    public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter2, View view, int i) {
                        ColumnUpPresenter columnUpPresenter = ColumnUpPresenter.this;
                        if (baseQuickAdapter2 != null) {
                            Intrinsics.checkNotNullExpressionValue(view, "view");
                            columnUpPresenter.clickItem(baseQuickAdapter2, view, i);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.chad.library.adapter.base.BaseQuickAdapter<com.seven.movie.commonres.adapter.multihelper.MultiTypeItem, com.chad.library.adapter.base.BaseViewHolder>");
                    }
                });
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.home.mvp.ui.adapter.MultiTypeItemAdapter");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshPlayerStatus(int i, int i2, int i3) {
        VideoPlayerView videoPlayerView = this.mVideoView;
        if (videoPlayerView != null) {
            int position = videoPlayerView.getPosition();
            if (i > position || i2 < position || i3 == 2) {
                resetPlayer();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        MultiTypeItemHelper multiTypeItemHelper = this.typeHelper;
        if (multiTypeItemHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiTypeItemHelper.initLoader();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new MultiTypeItemAdapter(this);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        if (this.plateColumn == null) {
            return null;
        }
        BasePageReq<Object> basePageReq = this.mPageEngine.getmPage();
        Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
        return ((ColumnUpContract.Model) this.mModel).queryUpFilmFlow(basePageReq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clickItem(BaseQuickAdapter<MultiTypeItem, BaseViewHolder> baseQuickAdapter, View view, int i) {
        View viewByPosition = baseQuickAdapter.getViewByPosition(i, R.id.vp_home_up);
        if (viewByPosition != null) {
            VideoPlayerView videoPlayerView = (VideoPlayerView) viewByPosition;
            int id = view.getId();
            if (id == videoPlayerView.getTvFellow().getId()) {
                doFellow(videoPlayerView.isFellow(), videoPlayerView);
            } else if (id == videoPlayerView.getIvPoster().getId()) {
                onPlay(videoPlayerView);
            } else if (id == videoPlayerView.getIvShare().getId()) {
                getVideoDetail(videoPlayerView.getModel(), true);
            }
        } else {
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.home.mvp.ui.view.VideoPlayerView");
        }
    }

    private final void doFellow(final boolean z, final VideoPlayerView videoPlayerView) {
        final UpFilePoster model = videoPlayerView.getModel();
        UpFilePoster.UpIdInfoBean upIdInfo = model.getUpIdInfo();
        Intrinsics.checkNotNullExpressionValue(upIdInfo, "poster.upIdInfo");
        String upAvatar = upIdInfo.getUpAvatar();
        UpFilePoster.UpIdInfoBean upIdInfo2 = model.getUpIdInfo();
        Intrinsics.checkNotNullExpressionValue(upIdInfo2, "poster.upIdInfo");
        int upUid = upIdInfo2.getUpUid();
        UpFilePoster.UpIdInfoBean upIdInfo3 = model.getUpIdInfo();
        Intrinsics.checkNotNullExpressionValue(upIdInfo3, "poster.upIdInfo");
        ShortAuthorRep shortAuthorRep = new ShortAuthorRep(upAvatar, upUid, upIdInfo3.getUpName());
        UpFilePoster.UpIdInfoBean upIdInfo4 = model.getUpIdInfo();
        shortAuthorRep.setRelation(upIdInfo4 != null ? upIdInfo4.getRelation() : 0);
        LVideoModelService lVideoModelService = this.lVideoModelService;
        if (lVideoModelService != null) {
            lVideoModelService.subscribeUpUser(composeHasLoading(this.mRootView), shortAuthorRep, new NetModelCallback<ShortAuthorRep>() { // from class: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$doFellow$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                public void onSuccess(@Nullable ShortAuthorRep shortAuthorRep2) {
                    Application application;
                    String str = z ? "已取消关注" : "关注成功";
                    UpFilePoster.UpIdInfoBean upIdInfo5 = model.getUpIdInfo();
                    Intrinsics.checkNotNullExpressionValue(upIdInfo5, "poster.upIdInfo");
                    upIdInfo5.setRelation(!z ? 1 : 0);
                    application = ((HLWBasePresenter) ColumnUpPresenter.this).mApplication;
                    Toast.makeText(application, str, 0).show();
                    videoPlayerView.changeFellow();
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    Application application;
                    application = ((HLWBasePresenter) ColumnUpPresenter.this).mApplication;
                    Toast.makeText(application, str, 0).show();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPlay(VideoPlayerView videoPlayerView) {
        UpFilePoster model = videoPlayerView.getModel();
        VideoPlayerView videoPlayerView2 = this.mVideoView;
        if (videoPlayerView2 != null) {
            videoPlayerView2.finishPlay();
        }
        PlayerManager.getInstance().onRelease();
        EventBus.getDefault().post("", EventBusHub.PLAY_SCREEN.CLOSE_VIDEO);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void pay2Play(final UpFilePoster upFilePoster, boolean z) {
        View view;
        UpPlayerVideoView videoView;
        if (VideoBuyTipsManager.INSTANCE.getVideoBuyTips() || !z) {
            buyVideo(upFilePoster, 6);
            return;
        }
        PopupWindowService popupWindowService = this.popupWindowService;
        if (popupWindowService != null) {
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            Activity hActivity = ((ColumnUpContract.View) mRootView).getHActivity();
            UpFilePoster.UpIdInfoBean upIdInfo = upFilePoster.getUpIdInfo();
            Intrinsics.checkNotNullExpressionValue(upIdInfo, "model.upIdInfo");
            String upName = upIdInfo.getUpName();
            Double valueOf = Double.valueOf(upFilePoster.getPrice());
            PaymentListener columnUpPresenter$pay2Play$1 = new PaymentListener() { // from class: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$pay2Play$1
                @Override // com.seven.movie.commonservice.dialog.service.PaymentListener
                public void uploadVideo() {
                    PopupWindowService popupWindowService2;
                    popupWindowService2 = ColumnUpPresenter.this.popupWindowService;
                    if (popupWindowService2 != null) {
                        popupWindowService2.hiddenLoading();
                    }
                    StartActivityUtils.upload();
                }

                @Override // com.seven.movie.commonservice.dialog.service.PaymentListener
                public void payment() {
                    ColumnUpPresenter.this.buyVideo(upFilePoster, 6);
                }

                @Override // com.seven.movie.commonservice.dialog.service.PaymentListener
                public void agree(boolean z2) {
                    VideoBuyTipsManager.INSTANCE.setVideoBuyTips(z2);
                }
            };
            VideoPlayerView videoPlayerView = this.mVideoView;
            view = popupWindowService.paymentLongVideoView(hActivity, upName, valueOf, columnUpPresenter$pay2Play$1, (videoPlayerView == null || (videoView = videoPlayerView.getVideoView()) == null) ? false : videoView.isIfCurrentIsFullscreen());
        } else {
            view = null;
        }
        this.payLongDialog = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void buyVideo(UpFilePoster upFilePoster, int i) {
        AddressInfoq addressInfoq = new AddressInfoq(0, 0, null, 7, null);
        addressInfoq.setVodId(upFilePoster.getId());
        addressInfoq.setPlayType(i);
        LVideoModelService lVideoModelService = this.lVideoModelService;
        if (lVideoModelService != null) {
            lVideoModelService.buyLongVideo(compose(this.mApplication, this.mRootView), addressInfoq, new ColumnUpPresenter$buyVideo$1(this, upFilePoster));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Unknown variable types count: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void showShareTips() {
        /*
            r8 = this;
            com.seven.movie.commonservice.cache.session.SessionManager r0 = com.seven.movie.commonservice.cache.session.SessionManager.getDefault()
            java.lang.String r1 = "SessionManager.getDefault()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            com.seven.movie.commonservice.cache.entity.SessionUser r0 = r0.getSessionUser()
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            kotlin.jvm.internal.StringCompanionObject r2 = kotlin.jvm.internal.StringCompanionObject.INSTANCE
            android.app.Application r2 = r8.mApplication
            int r3 = com.seven.movie.player.R.string.ready_play_no_count
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "mApplication.getString(c…ring.ready_play_no_count)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r3 = 0
            java.lang.Object[] r4 = new java.lang.Object[r3]
            int r5 = r4.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r5)
            java.lang.String r2 = java.lang.String.format(r2, r4)
            java.lang.String r4 = "java.lang.String.format(format, *args)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            r1.element = r2
            r2 = 1
            if (r0 == 0) goto L_0x0071
            boolean r5 = r0.isPromoteVipSwitch()
            if (r5 != r2) goto L_0x0071
            kotlin.jvm.internal.StringCompanionObject r5 = kotlin.jvm.internal.StringCompanionObject.INSTANCE
            android.app.Application r5 = r8.mApplication
            int r6 = com.seven.movie.player.R.string.ready_play_no_count_send_vip
            java.lang.String r5 = r5.getString(r6)
            java.lang.String r6 = "mApplication.getString(c…y_play_no_count_send_vip)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]
            int r7 = r0.getPromoteNum1()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6[r3] = r7
            int r0 = r0.getPromoteNum2()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6[r2] = r0
            int r0 = r6.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r6, r0)
            java.lang.String r0 = java.lang.String.format(r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r1.element = r0
        L_0x0071:
            V extends com.jess.arms.mvp.IView r0 = r8.mRootView
            java.lang.String r4 = "mRootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            com.seven.movie.home.mvp.contract.ColumnUpContract$View r0 = (com.seven.movie.home.mvp.contract.ColumnUpContract.View) r0
            android.app.Activity r0 = r0.getHActivity()
            if (r0 == 0) goto L_0x00a8
            com.seven.movie.commonres.widget.dialog.JumpDialog r4 = new com.seven.movie.commonres.widget.dialog.JumpDialog
            r4.<init>(r0, r2, r3)
            T r0 = r1.element
            java.lang.String r0 = (java.lang.String) r0
            r4.setContent(r0)
            java.lang.String r0 = "充值VIP"
            r4.setLeftText(r0)
            java.lang.String r0 = "立即分享"
            r4.setRightText(r0)
            com.seven.movie.home.mvp.presenter.ColumnUpPresenter$showShareTips$$inlined$let$lambda$1 r0 = new com.seven.movie.home.mvp.presenter.ColumnUpPresenter$showShareTips$$inlined$let$lambda$1
            r0.<init>()
            r4.onCancelClickListener(r0)
            com.seven.movie.home.mvp.presenter.ColumnUpPresenter$showShareTips$1$1$2 r0 = com.seven.movie.home.mvp.presenter.ColumnUpPresenter$showShareTips$1$1$2.INSTANCE
            r4.onConfirmClickListener(r0)
            r4.show()
        L_0x00a8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.home.mvp.presenter.ColumnUpPresenter.showShareTips():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goCharge() {
        if (!ChannelInfoMgr.getPaySwitch()) {
            ToastUtils.showShort("功能正在维护中，请稍后尝试");
            return;
        }
        refreshUserInfoFromKd();
        StartActivityUtils.promotionVIPBuy();
    }

    private final void refreshUserInfoFromKd() {
        WalletModelService walletModelService = this.mWalletModelService;
        if (walletModelService != null) {
            walletModelService.reflushUserInfoFromKd(composeNoLoading(), new NetModelCallback<Object>() { // from class: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$refreshUserInfoFromKd$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onSuccess(@Nullable Object obj) {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setpVideoAddr(PVideoAddr pVideoAddr) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void getVideoDetail(final UpFilePoster upFilePoster, final boolean z, final boolean z2) {
        Observable<BaseRep<PVideoDetail>> videoDetail;
        ObservableSource compose;
        PopupWindowService popupWindowService;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = upFilePoster.getId();
        if (z2 && (popupWindowService = this.popupWindowService) != null) {
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            popupWindowService.showLoading(((ColumnUpContract.View) mRootView).getHActivity());
        }
        PlayerModelService playerModelService = this.playerService;
        if (playerModelService != null && (videoDetail = playerModelService.getVideoDetail(intRef.element)) != null && (compose = videoDetail.compose(composeNoLoading())) != null) {
            final Application application = this.mApplication;
            compose.subscribe(new ResultHandleSubscriber<PVideoDetail>(application) { // from class: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$getVideoDetail$1
                /* JADX WARN: Code restructure failed: missing block: B:4:0x0009, code lost:
                    r0 = r3.this$0.popupWindowService;
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void onSuccessHandler(@org.jetbrains.annotations.NotNull com.seven.movie.commonservice.ad.bean.PVideoDetail r4) {
                    /*
                        r3 = this;
                        java.lang.String r0 = "videoDetail"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                        boolean r0 = r2
                        if (r0 == 0) goto L_0x0014
                        com.seven.movie.home.mvp.presenter.ColumnUpPresenter r0 = com.seven.movie.home.mvp.presenter.ColumnUpPresenter.this
                        com.seven.movie.commonservice.dialog.service.PopupWindowService r0 = com.seven.movie.home.mvp.presenter.ColumnUpPresenter.access$getPopupWindowService$p(r0)
                        if (r0 == 0) goto L_0x0014
                        r0.hiddenLoading()
                    L_0x0014:
                        boolean r0 = r3
                        if (r0 == 0) goto L_0x001e
                        com.seven.movie.home.mvp.presenter.ColumnUpPresenter r0 = com.seven.movie.home.mvp.presenter.ColumnUpPresenter.this
                        com.seven.movie.home.mvp.presenter.ColumnUpPresenter.access$doShare(r0, r4)
                        goto L_0x0029
                    L_0x001e:
                        com.seven.movie.home.mvp.presenter.ColumnUpPresenter r0 = com.seven.movie.home.mvp.presenter.ColumnUpPresenter.this
                        kotlin.jvm.internal.Ref$IntRef r1 = r4
                        int r1 = r1.element
                        com.seven.movie.commondata.entity.rep.UpFilePoster r2 = r5
                        com.seven.movie.home.mvp.presenter.ColumnUpPresenter.access$doPlay(r0, r1, r4, r2)
                    L_0x0029:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$getVideoDetail$1.onSuccessHandler(com.seven.movie.commonservice.ad.bean.PVideoDetail):void");
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerMsg(@NotNull String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    ColumnUpContract.View mRootView2 = ColumnUpPresenter.access$getMRootView$p(ColumnUpPresenter.this);
                    Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
                    Toast.makeText(mRootView2.getHActivity(), msg, 0).show();
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(@NotNull String msg) {
                    PopupWindowService popupWindowService2;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    popupWindowService2 = ColumnUpPresenter.this.popupWindowService;
                    if (popupWindowService2 != null) {
                        popupWindowService2.hiddenLoading();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doShare(PVideoDetail pVideoDetail) {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "SessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        Intrinsics.checkNotNull(sessionUser);
        Intrinsics.checkNotNullExpressionValue(sessionUser, "SessionManager.getDefault().sessionUser!!");
        String invitationCode = sessionUser.getInvitationCode();
        String shareHtmlAddr = pVideoDetail.getShareHtmlAddr();
        int id = pVideoDetail.getId();
        int type = pVideoDetail.getType();
        ClientIdentity clientIdentity = ClientIdentity.getDefault();
        Intrinsics.checkNotNullExpressionValue(clientIdentity, "ClientIdentity.getDefault()");
        queryShareAddr(ShareUtils.getShareHandleContent(shareHtmlAddr, id, type, 0L, clientIdentity.getChannel(), invitationCode), pVideoDetail.getName());
        new ShareModule(pVideoDetail.getId(), StringUtils.emptyString(pVideoDetail.getName()), 0, pVideoDetail.getType()).record();
    }

    private final void queryShareAddr(String str, final String str2) {
        PlayerModelService playerModelService;
        Observable<BaseRep<Sharep>> queryShareAddr;
        ObservableSource compose;
        if (str != null && (playerModelService = this.playerService) != null && (queryShareAddr = playerModelService.queryShareAddr(str)) != null && (compose = queryShareAddr.compose(composeHasLoading(this.mApplication, this.mRootView))) != null) {
            compose.subscribe(new ResultHandleSubscriber<Sharep>() { // from class: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$queryShareAddr$$inlined$let$lambda$1
                public void onSuccessHandler(@Nullable Sharep sharep) {
                    if (sharep != null) {
                        ColumnUpContract.View access$getMRootView$p = ColumnUpPresenter.access$getMRootView$p(ColumnUpPresenter.this);
                        String resultShareContent = ShareUtils.getResultShareContent(StringUtils.emptyString(str2), StringUtils.emptyString(sharep.getShortAddr()));
                        Intrinsics.checkNotNullExpressionValue(resultShareContent, "ShareUtils.getResultShar…String(sharep.shortAddr))");
                        access$getMRootView$p.shareUrl(resultShareContent);
                        return;
                    }
                    ColumnUpPresenter.access$getMRootView$p(ColumnUpPresenter.this).showMessage("分享失败");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doPlay(int i, PVideoDetail pVideoDetail, UpFilePoster upFilePoster) {
        this.videoDetail = pVideoDetail;
        List<VideoListBean> episodeList = pVideoDetail.getEpisodeList();
        if (episodeList != null) {
            ArrayList<VideoListBean> arrayList = new ArrayList();
            for (Object obj : episodeList) {
                VideoListBean it2 = (VideoListBean) obj;
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                if (it2.isIsHighlight()) {
                    arrayList.add(obj);
                }
            }
            for (VideoListBean videoListBean : arrayList) {
                this.playBean = videoListBean;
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
            if (pVideoDetail.isNeedPay()) {
                if (upFilePoster.getFreeDuration() != 0) {
                    String freeAddr = pVideoDetail.getFreeAddr();
                    if (!(freeAddr == null || freeAddr.length() == 0)) {
                        String freeAddr2 = pVideoDetail.getFreeAddr();
                        Intrinsics.checkNotNullExpressionValue(freeAddr2, "freeAddr");
                        setpVideoAddr(freeWatch(freeAddr2));
                        getPlayAddressSuccess(0, true);
                        return;
                    }
                }
                pay2Play(upFilePoster);
            }
        } else if (checkRight()) {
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
        VideoSize videoSize = new VideoSize();
        videoSize.setFree(0);
        pVideoAddr.setSizeMap(videoSize);
        return pVideoAddr;
    }

    private final boolean checkRight() {
        SessionManager mSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(mSessionUser, "mSessionUser");
        SessionUser sessionUser = mSessionUser.getSessionUser();
        Intrinsics.checkNotNull(sessionUser);
        Intrinsics.checkNotNullExpressionValue(sessionUser, "mSessionUser.sessionUser!!");
        if (sessionUser.isViewNoLimit()) {
            return true;
        }
        SessionUser sessionUser2 = mSessionUser.getSessionUser();
        Intrinsics.checkNotNull(sessionUser2);
        Intrinsics.checkNotNullExpressionValue(sessionUser2, "mSessionUser.sessionUser!!");
        return sessionUser2.getViewElse() >= 1;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.seven.movie.commonservice.player.bean.AddressInfoq] */
    private final void getPlayAddress(int i, final int i2, int i3) {
        PlayerModelService playerModelService;
        Observable<BaseRep<PVideoAddr>> playAddress;
        ObservableSource compose;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new AddressInfoq(0, 0, null, 7, null);
        ((AddressInfoq) objectRef.element).setPlayType(i3);
        ((AddressInfoq) objectRef.element).setVodId(i);
        final PVideoDetail pVideoDetail = this.videoDetail;
        if (pVideoDetail != null && (playerModelService = this.playerService) != null && (playAddress = playerModelService.getPlayAddress((AddressInfoq) objectRef.element)) != null && (compose = playAddress.compose(composeNoLoading())) != null) {
            final Application application = this.mApplication;
            compose.subscribe(new ResultHandleSubscriber<PVideoAddr>(application) { // from class: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$getPlayAddress$$inlined$let$lambda$1
                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerMsg(@NotNull String msg) {
                    boolean contains$default;
                    Application application2;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    contains$default = StringsKt__StringsKt.contains$default((CharSequence) msg, (CharSequence) ResultCode.VOD_VIDEO_NO_WATCH, false, 2, (Object) null);
                    if (contains$default) {
                        this.showShareTips();
                    } else {
                        ColumnUpContract.View mRootView = ColumnUpPresenter.access$getMRootView$p(this);
                        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                        Activity hActivity = mRootView.getHActivity();
                        application2 = ((HLWBasePresenter) this).mApplication;
                        Toast.makeText(hActivity, application2.getString(com.seven.movie.player.R.string.hplayer_server_error), 0).show();
                    }
                    this.setCanPlay(false);
                }

                public void onSuccessHandler(@Nullable PVideoAddr pVideoAddr) {
                    if (pVideoAddr != null) {
                        this.setpVideoAddr(pVideoAddr);
                        this.setCanPlay(true);
                        int i4 = 0;
                        this.getPlayAddressSuccess(i2, false);
                        if (PVideoDetail.this.isNeedDeductTimes()) {
                            SessionManager sessionManager = SessionManager.getDefault();
                            Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
                            SessionUser sessionUser = sessionManager.getSessionUser();
                            if (sessionUser != null) {
                                i4 = sessionUser.getViewElse();
                            }
                            SessionManager.getDefault().setLongVideoCount(i4 - 1);
                            EventBus.getDefault().post(8, EventBusHub.REFRESH_USERINFO);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addHistory(int i, int i2) {
        HistoryInfoq historyInfoq = new HistoryInfoq();
        historyInfoq.setId(i);
        historyInfoq.setType(2);
        historyInfoq.setPosition(i2);
        uploadHistory(historyInfoq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getPlayAddressSuccess(int i, boolean z) {
        VideoPlayerView videoPlayerView;
        String str;
        PVideoAddr pVideoAddr = this.pVideoAddr;
        if (pVideoAddr != null && (videoPlayerView = this.mVideoView) != null) {
            setPlayerListener(z, i);
            UpPlayerVideoView videoView = videoPlayerView.getVideoView();
            if (i > 0) {
                videoView.setLastPosition(i);
            }
            videoView.setIpfsMapBean(pVideoAddr.getIpfsMap());
            videoView.setVideoDetail(this.videoDetail);
            List<ResourceEntity> videoRes = pVideoAddr.getVideoRes();
            if (z) {
                SessionManager sessionManager = SessionManager.getDefault();
                VideoType m3u8FormatMap = pVideoAddr.getM3u8FormatMap();
                Intrinsics.checkNotNullExpressionValue(m3u8FormatMap, "address.m3u8FormatMap");
                videoRes.add(new ResourceEntity("试看", sessionManager.getVideoHost(m3u8FormatMap.getFree()), 0L, 5));
            }
            PVideoDetail pVideoDetail = this.videoDetail;
            if (pVideoDetail == null || (str = pVideoDetail.getName()) == null) {
                str = "";
            }
            videoView.setResourceAndPlay(videoRes, str);
            PVideoDetail pVideoDetail2 = this.videoDetail;
            if (pVideoDetail2 != null) {
                VideoInfo videoInfo = videoView.getVideoInfo();
                Intrinsics.checkNotNullExpressionValue(videoInfo, "videoInfo");
                PreviewBean previewBean = new PreviewBean();
                previewBean.setpVideoAddr(this.pVideoAddr);
                videoInfo.setLike(pVideoDetail2.isIsLike());
                previewBean.setVideoId(getVideoId(pVideoDetail2.getId()));
                Unit unit = Unit.INSTANCE;
                videoInfo.setPreviewBean(previewBean);
            }
        }
    }

    private final String getVideoKey(int i) {
        return "vrecord_" + getVideoId(i);
    }

    private final String getVideoId(int i) {
        return i + "_0";
    }

    private final void setPlayerListener(final boolean z, final int i) {
        final VideoPlayerView videoPlayerView = this.mVideoView;
        if (videoPlayerView != null) {
            videoPlayerView.getVideoView().closeAds();
            videoPlayerView.setStatusListener(new PlayerStatesAdapter() { // from class: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$setPlayerListener$$inlined$apply$lambda$1
                @Override // com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesListener
                public boolean isCanPlay() {
                    return false;
                }

                @Override // com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesListener
                @NotNull
                public String provideResource(int i2) {
                    PVideoDetail pVideoDetail;
                    PlayerTransform playerTransform = PlayerTransform.INSTANCE;
                    PVideoAddr pVideoAddr = this.getPVideoAddr();
                    Intrinsics.checkNotNull(pVideoAddr);
                    String provideUrl = playerTransform.provideUrl(i2, pVideoAddr);
                    VideoPlayerView.this.doPlay(z);
                    pVideoDetail = this.videoDetail;
                    if (pVideoDetail != null) {
                        this.addHistory(pVideoDetail.getId(), i / 1000);
                    }
                    return provideUrl != null ? provideUrl : "";
                }

                @Override // com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesListener
                public boolean checkPlayerStateCanPlay() {
                    return isCanPlay() || z;
                }

                @Override // com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesListener
                @NotNull
                public String fetchVideoInfo() {
                    String pVideoAddr;
                    PVideoAddr pVideoAddr2 = this.getPVideoAddr();
                    return (pVideoAddr2 == null || (pVideoAddr = pVideoAddr2.toString()) == null) ? "" : pVideoAddr;
                }

                @Override // com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesAdapter, com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesListener
                public void onBackClick(boolean z2, boolean z3) {
                    if (!z3 && z2) {
                        UpPlayerVideoView videoView = VideoPlayerView.this.getVideoView();
                        if (videoView != null) {
                            videoView.setFinishScreen(new FinishScreenListener() { // from class: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$setPlayerListener$$inlined$apply$lambda$1.1
                                @Override // com.seven.movie.player.mvp.ui.widget.player.FinishScreenListener
                                public void finishScreen() {
                                    VideoPlayerView.this.addPlayerView();
                                }
                            });
                        }
                        EventBus.getDefault().post(VideoPlayerView.this.getVideoView(), EventBusHub.UP_PLAYER.FINISH_SCREEN);
                    }
                }

                @Override // com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesListener
                public boolean onCheckClarity(@Nullable ResourceEntity resourceEntity) {
                    UpPlayerVideoView videoView;
                    PlayerTransform playerTransform = PlayerTransform.INSTANCE;
                    Intrinsics.checkNotNull(resourceEntity);
                    boolean checkClarity = playerTransform.checkClarity(resourceEntity);
                    if (!checkClarity && (videoView = VideoPlayerView.this.getVideoView()) != null) {
                        videoView.showPromotionShareDialog("邀请好友注册解锁该画质影片");
                    }
                    return checkClarity;
                }

                @Override // com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesAdapter, com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesListener
                public void onRefresh() {
                    super.onRefresh();
                    this.onPlay(VideoPlayerView.this);
                }

                @Override // com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesAdapter, com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesListener
                public void onCollectClick() {
                    PVideoDetail pVideoDetail;
                    boolean z2;
                    PVideoDetail pVideoDetail2;
                    PVideoDetail pVideoDetail3;
                    PVideoDetail pVideoDetail4;
                    super.onCollectClick();
                    pVideoDetail = this.videoDetail;
                    if (pVideoDetail == null) {
                        z2 = false;
                    } else {
                        pVideoDetail4 = this.videoDetail;
                        Intrinsics.checkNotNull(pVideoDetail4);
                        z2 = pVideoDetail4.isIsLike();
                    }
                    SessionManager sessionManager = SessionManager.getDefault();
                    Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
                    SessionUser sessionUser = sessionManager.getSessionUser();
                    Intrinsics.checkNotNull(sessionUser);
                    Intrinsics.checkNotNullExpressionValue(sessionUser, "MMKVSessionManager.getDefault().sessionUser!!");
                    if (!sessionUser.isLogin()) {
                        UpPlayerVideoView videoView = VideoPlayerView.this.getVideoView();
                        if (videoView != null) {
                            videoView.showUserLoadingDialog();
                            return;
                        }
                        return;
                    }
                    pVideoDetail2 = this.videoDetail;
                    Intrinsics.checkNotNull(pVideoDetail2);
                    int type = pVideoDetail2.getType();
                    if (type >= 3) {
                        type++;
                    }
                    this.doCollect(z2, type);
                    pVideoDetail3 = this.videoDetail;
                    if (pVideoDetail3 != null) {
                        pVideoDetail3.setIsLike(!z2);
                    }
                }

                @Override // com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesAdapter, com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesListener
                public void onErrorClick() {
                    PVideoDetail pVideoDetail;
                    PVideoDetail pVideoDetail2;
                    FeedBackServiceBizService feedBackServiceBizService;
                    super.onErrorClick();
                    ColumnUpContract.View mRootView = ColumnUpPresenter.access$getMRootView$p(this);
                    Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                    if (mRootView.getHActivity() != null) {
                        pVideoDetail = this.videoDetail;
                        int id = pVideoDetail != null ? pVideoDetail.getId() : 0;
                        pVideoDetail2 = this.videoDetail;
                        String name = pVideoDetail2 != null ? pVideoDetail2.getName() : null;
                        feedBackServiceBizService = this.getFeedBackServiceBizService();
                        if (name == null) {
                            name = "";
                        }
                        FeedBackServiceBizService.DefaultImpls.validateWorkOrder$default(feedBackServiceBizService, 7, "影片", true, id, name, null, 0, RecordPlayerLog.INSTANCE.fetchPlayerLog(), 96, null);
                    }
                }

                @Override // com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesAdapter
                public boolean doCheckDoubleSpeed() {
                    SessionManager sessionManager = SessionManager.getDefault();
                    Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
                    SessionUser sessionUser = sessionManager.getSessionUser();
                    if (sessionUser != null && sessionUser.isDoubleSpeedPlay()) {
                        return true;
                    }
                    UpPlayerVideoView videoView = VideoPlayerView.this.getVideoView();
                    if (videoView == null) {
                        return false;
                    }
                    videoView.showPromotionShareDialog("邀请好友注册享受倍速播放视频");
                    return false;
                }

                @Override // com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesAdapter
                @Nullable
                public PlayLog getPlayLog() {
                    PVideoDetail pVideoDetail;
                    pVideoDetail = this.videoDetail;
                    if (pVideoDetail == null) {
                        return null;
                    }
                    PlayRecord playRecord = GSYVideoManager.instance().playRecord();
                    Intrinsics.checkNotNullExpressionValue(playRecord, "GSYVideoManager.instance().playRecord()");
                    long playDuration = playRecord.getPlayDuration();
                    PlayRecord playRecord2 = GSYVideoManager.instance().playRecord();
                    Intrinsics.checkNotNullExpressionValue(playRecord2, "GSYVideoManager.instance().playRecord()");
                    return pVideoDetail.toPlayLog(playDuration, playRecord2.getStartTime(), "");
                }

                @Override // com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesAdapter
                @NotNull
                public PVideoDetail getPlayerVideoDetail() {
                    PVideoDetail pVideoDetail;
                    pVideoDetail = this.videoDetail;
                    return pVideoDetail != null ? pVideoDetail : new PVideoDetail();
                }
            });
        }
    }

    public final void doCollect(final boolean z, final int i) {
        List<Integer> listOf;
        PVideoDetail pVideoDetail = this.videoDetail;
        if (pVideoDetail != null) {
            int id = pVideoDetail.getId();
            if (z) {
                final DeleteLikeq deleteLikeq = new DeleteLikeq();
                listOf = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(id));
                deleteLikeq.setId(listOf);
                deleteLikeq.setLikesType(i);
                ContentModelService contentModelService = this.mContentModelService;
                Intrinsics.checkNotNull(contentModelService);
                contentModelService.deleteCollect(composeHasLoading(this.mApplication, this.mRootView), new NetModelCallback<Boolean>() { // from class: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$doCollect$$inlined$let$lambda$1
                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onError(Throwable th) {
                        NetModelCallback.CC.$default$onError(this, th);
                    }

                    public void onSuccess(@Nullable Boolean bool) {
                        ColumnUpContract.View mRootView = ColumnUpPresenter.access$getMRootView$p(this);
                        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                        ToastUtils.showShort(mRootView.getHActivity().getString(com.seven.movie.player.R.string.collect_cancel_success));
                        EventBus.getDefault().post(Integer.valueOf(DeleteLikeq.this.getLikesType()), EventBusHub.COLLECT.COLLECT_ACTION_SVIDE_TYPE_PAGE);
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public void onFail(@NotNull String code) {
                        VideoPlayerView videoPlayerView;
                        UpPlayerVideoView videoView;
                        Intrinsics.checkNotNullParameter(code, "code");
                        videoPlayerView = this.mVideoView;
                        if (videoPlayerView != null && (videoView = videoPlayerView.getVideoView()) != null) {
                            videoView.resetCollectState();
                        }
                    }
                }, deleteLikeq);
                return;
            }
            final Likeq likeq = new Likeq();
            likeq.setId(Integer.valueOf(id));
            likeq.setLikesType(i);
            ContentModelService contentModelService2 = this.mContentModelService;
            Intrinsics.checkNotNull(contentModelService2);
            contentModelService2.addCollect(composeHasLoading(this.mApplication, this.mRootView), new NetModelCallback<Boolean>() { // from class: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$doCollect$$inlined$let$lambda$2
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                public void onSuccess(@Nullable Boolean bool) {
                    ColumnUpContract.View mRootView = ColumnUpPresenter.access$getMRootView$p(this);
                    Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                    ToastUtils.showShort(mRootView.getHActivity().getString(com.seven.movie.player.R.string.collect_success));
                    EventBus.getDefault().post(Integer.valueOf(Likeq.this.getLikesType()), EventBusHub.COLLECT.COLLECT_ACTION_SVIDE_TYPE_PAGE);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@NotNull String code) {
                    VideoPlayerView videoPlayerView;
                    UpPlayerVideoView videoView;
                    Intrinsics.checkNotNullParameter(code, "code");
                    videoPlayerView = this.mVideoView;
                    if (videoPlayerView != null && (videoView = videoPlayerView.getVideoView()) != null) {
                        videoView.resetCollectState();
                    }
                }
            }, likeq);
        }
    }

    @Override // com.seven.movie.home.mvp.listener.UpPlayerOperaListener
    public void uploadHistory(@NotNull final HistoryInfoq history) {
        ColumnUpContract.Model model;
        Observable<BaseRep<Object>> addHistory;
        ObservableSource compose;
        UpPlayerVideoView videoView;
        Intrinsics.checkNotNullParameter(history, "history");
        VideoPlayerView videoPlayerView = this.mVideoView;
        if (videoPlayerView == null || (videoView = videoPlayerView.getVideoView()) == null || !videoView.isFree()) {
            SessionManager.getDefault().putCommonCache(getVideoKey(history.getId()), String.valueOf(history.getPosition() * 1000));
            VideoPlayerView videoPlayerView2 = this.mVideoView;
            if (videoPlayerView2 != null && videoPlayerView2.getVideoView() != null && (model = (ColumnUpContract.Model) this.mModel) != null && (addHistory = model.addHistory(history)) != null && (compose = addHistory.compose(Transformer.getInstance().composeNoLoading())) != null) {
                compose.subscribe(new ResultHandleSubscriber<Object>() { // from class: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$uploadHistory$$inlined$let$lambda$1
                    @Override // com.seven.movie.common.net.ResultHandleSubscriber
                    public void onSuccessHandler(@Nullable Object obj) {
                    }

                    @Override // com.seven.movie.common.net.ResultHandleSubscriber
                    public void onErrorHandlerMsg(@NotNull String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ColumnUpContract.View mRootView = ColumnUpPresenter.access$getMRootView$p(ColumnUpPresenter.this);
                        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                        Toast.makeText(mRootView.getHActivity(), msg, 0).show();
                    }
                });
            }
        }
    }

    @Override // com.seven.movie.home.mvp.listener.UpPlayerOperaListener
    public void goDetail(int i, boolean z, int i2) {
        UpPlayerVideoView videoView;
        UpPlayerVideoView videoView2;
        PVideoDetail pVideoDetail;
        this.mPosition = i2;
        VideoPlayerView videoPlayerView = this.mVideoView;
        if (videoPlayerView != null && (videoView2 = videoPlayerView.getVideoView()) != null && videoView2.isPlaying() && (pVideoDetail = this.videoDetail) != null && pVideoDetail.getId() == i && !videoView2.isFree()) {
            PVideoDetail pVideoDetail2 = this.videoDetail;
            if (pVideoDetail2 != null) {
                pVideoDetail2.setCanPlay(true);
            }
            VideoPlayerView videoPlayerView2 = this.mVideoView;
            if (!(videoPlayerView2 == null || (videoView = videoPlayerView2.getVideoView()) == null)) {
                ViewParent parent = videoView.getParent();
                if (parent != null) {
                    ((ViewGroup) parent).removeView(videoView);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                }
            }
            PlayerShareUtils playerShareUtils = PlayerShareUtils.INSTANCE;
            VideoPlayerView videoPlayerView3 = this.mVideoView;
            playerShareUtils.setMPlayer(videoPlayerView3 != null ? videoPlayerView3.getVideoView() : null);
            StartActivityUtils.playerActivity(i, z, this.videoDetail, this.pVideoAddr, 6);
            return;
        }
        StartActivityUtils.playerActivity(i, z, 0, 6);
    }

    public final void resumePlayer() {
        HVideoViewNew mPlayer = PlayerShareUtils.INSTANCE.getMPlayer();
        if (mPlayer != null) {
            ViewParent parent = mPlayer.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(mPlayer);
                VideoPlayerView videoPlayerView = this.mVideoView;
                if (videoPlayerView != null) {
                    videoPlayerView.addPlayerView();
                    videoPlayerView.getVideoView().setPlayerModel(2);
                    setPlayerListener(false, videoPlayerView.getPlayPosition());
                    if (!PlayerShareUtils.INSTANCE.isPlaying() || !videoPlayerView.getVideoView().isPlaying()) {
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

    @Override // com.seven.movie.home.mvp.listener.UpPlayerOperaListener
    public void buyComplete(@NotNull VideoPlayerView videoView) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        if (this.mVideoView == null) {
            this.mVideoView = videoView;
        }
        VideoPlayerView videoPlayerView = this.mVideoView;
        if (videoPlayerView != null) {
            pay2Play(videoPlayerView.getModel());
        }
    }

    @Subscriber(tag = EventBusHub.UP_PLAYER.BACK_PRESSED)
    public final void upBackPressed(@NotNull String msg) {
        UpPlayerVideoView videoView;
        Intrinsics.checkNotNullParameter(msg, "msg");
        VideoPlayerView videoPlayerView = this.mVideoView;
        if (videoPlayerView != null && (videoView = videoPlayerView.getVideoView()) != null && !videoView.isLockLand() && videoView.isIfCurrentIsFullscreen()) {
            videoView.getBackButton().callOnClick();
        }
    }

    @Subscriber(tag = EventBusHub.UP_PLAYER.REFRESH_UP_UI)
    public final void refreshUPUI(int i) {
        int i2 = this.mPosition;
        if (i2 >= 0) {
            View viewByPosition = this.mAdapter.getViewByPosition(i2, R.id.vp_home_up);
            if (viewByPosition != null) {
                VideoPlayerView videoPlayerView = (VideoPlayerView) viewByPosition;
                videoPlayerView.getModel().setHasBuy(true);
                videoPlayerView.changeBuyStatus();
                if (videoPlayerView.getVideoView().isFree()) {
                    videoPlayerView.changeUrl();
                    return;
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
