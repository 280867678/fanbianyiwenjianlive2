package com.seven.movie.player.mvp.presenter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import com.common.use.util.ToastUtils;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.dlna.upnp.IDeviceListener;
import com.dlna.upnp.UpnpControl;
import com.dlna.upnp.entity.ClingDevice;
import com.dlna.upnp.entity.ClingDeviceList;
import com.dlna.upnp.entity.IDevice;
import com.dlna.upnp.service.manager.ClingManager;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupType;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.commonservice.p069ad.bean.VideoType;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.player.mvp.p099ui.widget.TVCastView;
import com.seven.movie.player.mvp.p099ui.widget.dialog.ClingCastConnectView;
import com.seven.movie.player.mvp.p099ui.widget.player.HVideoView;
import com.seven.movie.player.mvp.presenter.ClingDeviceCtl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.meta.DeviceDetails;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0003hijB\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010[\u001a\u00020\\H\u0002J\u0010\u0010]\u001a\u00020\\2\b\u0010^\u001a\u0004\u0018\u00010GJ\u0006\u0010_\u001a\u00020\\J\u0006\u0010`\u001a\u00020\\J\u0006\u0010a\u001a\u00020\\J\u0006\u0010b\u001a\u00020\\J\u000e\u0010c\u001a\u00020\\2\u0006\u0010d\u001a\u00020$J\u0006\u0010e\u001a\u00020\\J\b\u0010f\u001a\u00020\\H\u0002J\u0006\u0010g\u001a\u00020\\R\u001e\u0010\t\u001a\u00060\nR\u00020\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010%\"\u0004\b)\u0010'R\u000e\u0010*\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010%\"\u0004\b,\u0010'R\u001a\u0010-\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010%\"\u0004\b.\u0010'R\u000e\u0010/\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00104\u001a\u0004\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010:\u001a\u00020;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010@\u001a\u0004\u0018\u00010AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001c\u0010F\u001a\u0004\u0018\u00010GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010L\u001a\u00020MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001c\u0010R\u001a\u0004\u0018\u00010SX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001c\u0010X\u001a\u0004\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u00107\"\u0004\bZ\u00109R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006k"}, m104d2 = {"Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl;", "", "context", "Landroid/content/Context;", "castContainer", "Landroid/widget/FrameLayout;", "videoView", "Lcom/seven/movie/player/mvp/ui/widget/player/HVideoView;", "(Landroid/content/Context;Landroid/widget/FrameLayout;Lcom/seven/movie/player/mvp/ui/widget/player/HVideoView;)V", "cancelScanDevice", "Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$CancelScanDevice;", "getCancelScanDevice", "()Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$CancelScanDevice;", "setCancelScanDevice", "(Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$CancelScanDevice;)V", "clingCastConnectView", "Lcom/seven/movie/player/mvp/ui/widget/dialog/ClingCastConnectView;", "currentPlayTime", "", "getCurrentPlayTime", "()J", "setCurrentPlayTime", "(J)V", "deviceCtlListener", "Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IDeviceCtlListener;", "getDeviceCtlListener", "()Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IDeviceCtlListener;", "setDeviceCtlListener", "(Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IDeviceCtlListener;)V", "deviceListener", "Lcom/dlna/upnp/IDeviceListener;", "getDeviceListener", "()Lcom/dlna/upnp/IDeviceListener;", "setDeviceListener", "(Lcom/dlna/upnp/IDeviceListener;)V", "isChangeDevice", "", "()Z", "setChangeDevice", "(Z)V", "isConnectDevice", "setConnectDevice", "isFullscreen", "isPhoneReplay", "setPhoneReplay", "isScanDevice", "setScanDevice", "mContext", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mUpnpControl", "Lcom/dlna/upnp/UpnpControl;", "mVideoUrl", "", "getMVideoUrl", "()Ljava/lang/String;", "setMVideoUrl", "(Ljava/lang/String;)V", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "setMainHandler", "(Landroid/os/Handler;)V", "screenCtlListener", "Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IScreenCtlListener;", "getScreenCtlListener", "()Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IScreenCtlListener;", "setScreenCtlListener", "(Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IScreenCtlListener;)V", "selectDevice", "Lcom/dlna/upnp/entity/ClingDevice;", "getSelectDevice", "()Lcom/dlna/upnp/entity/ClingDevice;", "setSelectDevice", "(Lcom/dlna/upnp/entity/ClingDevice;)V", "totalTime", "", "getTotalTime", "()I", "setTotalTime", "(I)V", "tvCastView", "Lcom/seven/movie/player/mvp/ui/widget/TVCastView;", "getTvCastView", "()Lcom/seven/movie/player/mvp/ui/widget/TVCastView;", "setTvCastView", "(Lcom/seven/movie/player/mvp/ui/widget/TVCastView;)V", "videoName", "getVideoName", "setVideoName", "clearTVCastView", "", "connectDevice", "device", "initData", "release", "removeScanDeviceTimer", "showCastView", "showConnectView", "isHorizontal", "showHorizontalView", "showPopupWindow", "showVerticalView", "CancelScanDevice", "IDeviceCtlListener", "IScreenCtlListener", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class ClingDeviceCtl {
    private FrameLayout castContainer;
    private ClingCastConnectView clingCastConnectView;
    private long currentPlayTime;
    @Nullable
    private IDeviceCtlListener deviceCtlListener;
    @Nullable
    private IDeviceListener deviceListener;
    private boolean isChangeDevice;
    private boolean isConnectDevice;
    private boolean isFullscreen;
    private boolean isPhoneReplay;
    private boolean isScanDevice;
    private Context mContext;
    private UpnpControl mUpnpControl;
    @Nullable
    private String mVideoUrl;
    @Nullable
    private IScreenCtlListener screenCtlListener;
    @Nullable
    private ClingDevice selectDevice;
    private int totalTime;
    @Nullable
    private TVCastView tvCastView;
    private HVideoView videoView;
    @Nullable
    private String videoName = "";
    @NotNull
    private Handler mainHandler = new Handler(Looper.getMainLooper());
    @NotNull
    private CancelScanDevice cancelScanDevice = new CancelScanDevice();
    private PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IDeviceCtlListener;", "", "rePlay", "", "currentPlayPosition", "", "showCastView", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public interface IDeviceCtlListener {
        void rePlay(int i);

        void showCastView();
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IScreenCtlListener;", "", "toBack", "", "toFullScreen", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public interface IScreenCtlListener {
        void toBack();

        void toFullScreen();
    }

    @Nullable
    public final TVCastView getTvCastView() {
        return this.tvCastView;
    }

    public final void setTvCastView(@Nullable TVCastView tVCastView) {
        this.tvCastView = tVCastView;
    }

    @Nullable
    public final IDeviceCtlListener getDeviceCtlListener() {
        return this.deviceCtlListener;
    }

    public final void setDeviceCtlListener(@Nullable IDeviceCtlListener iDeviceCtlListener) {
        this.deviceCtlListener = iDeviceCtlListener;
    }

    @Nullable
    public final IScreenCtlListener getScreenCtlListener() {
        return this.screenCtlListener;
    }

    public final void setScreenCtlListener(@Nullable IScreenCtlListener iScreenCtlListener) {
        this.screenCtlListener = iScreenCtlListener;
    }

    @Nullable
    public final IDeviceListener getDeviceListener() {
        return this.deviceListener;
    }

    public final void setDeviceListener(@Nullable IDeviceListener iDeviceListener) {
        this.deviceListener = iDeviceListener;
    }

    @Nullable
    public final String getMVideoUrl() {
        return this.mVideoUrl;
    }

    public final void setMVideoUrl(@Nullable String str) {
        this.mVideoUrl = str;
    }

    public final long getCurrentPlayTime() {
        return this.currentPlayTime;
    }

    public final void setCurrentPlayTime(long j) {
        this.currentPlayTime = j;
    }

    @Nullable
    public final String getVideoName() {
        return this.videoName;
    }

    public final void setVideoName(@Nullable String str) {
        this.videoName = str;
    }

    public final int getTotalTime() {
        return this.totalTime;
    }

    public final void setTotalTime(int i) {
        this.totalTime = i;
    }

    @Nullable
    public final ClingDevice getSelectDevice() {
        return this.selectDevice;
    }

    public final void setSelectDevice(@Nullable ClingDevice clingDevice) {
        this.selectDevice = clingDevice;
    }

    public final boolean isScanDevice() {
        return this.isScanDevice;
    }

    public final void setScanDevice(boolean z) {
        this.isScanDevice = z;
    }

    public final boolean isPhoneReplay() {
        return this.isPhoneReplay;
    }

    public final void setPhoneReplay(boolean z) {
        this.isPhoneReplay = z;
    }

    public final boolean isConnectDevice() {
        return this.isConnectDevice;
    }

    public final void setConnectDevice(boolean z) {
        this.isConnectDevice = z;
    }

    public final boolean isChangeDevice() {
        return this.isChangeDevice;
    }

    public final void setChangeDevice(boolean z) {
        this.isChangeDevice = z;
    }

    @NotNull
    public final Handler getMainHandler() {
        return this.mainHandler;
    }

    public final void setMainHandler(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        this.mainHandler = handler;
    }

    @NotNull
    public final CancelScanDevice getCancelScanDevice() {
        return this.cancelScanDevice;
    }

    public final void setCancelScanDevice(@NotNull CancelScanDevice cancelScanDevice) {
        Intrinsics.checkNotNullParameter(cancelScanDevice, "<set-?>");
        this.cancelScanDevice = cancelScanDevice;
    }

    public ClingDeviceCtl(@NotNull Context context, @NotNull FrameLayout castContainer, @NotNull HVideoView videoView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(castContainer, "castContainer");
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        this.mContext = context;
        this.castContainer = castContainer;
        this.videoView = videoView;
        castContainer.removeAllViews();
        initData();
    }

    public final void initData() {
        this.mUpnpControl = new UpnpControl(this.mContext);
        UpnpControl upnpControl = this.mUpnpControl;
        if (upnpControl != null) {
            upnpControl.init();
        }
        this.deviceListener = new ClingDeviceCtl$initData$1(this);
        UpnpControl upnpControl2 = this.mUpnpControl;
        if (upnpControl2 != null) {
            upnpControl2.setDeviceListener(this.deviceListener);
        }
    }

    private final void showPopupWindow() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            popupWindowService.centerPopupChoose(this.mContext, "成为【超级VIP】即可使用投屏", "去购买", ClingDeviceCtl$showPopupWindow$1.INSTANCE, "取消", null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showConnectView(boolean z) {
        float f;
        Collection collection;
        List<ClingDevice> mutableList;
        this.isFullscreen = z;
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        if (sessionUser == null || sessionUser.getAuth("7")) {
            if (this.isFullscreen) {
                f = ArmsUtils.dip2px(this.mContext, 120.0f);
            } else {
                f = (DeviceUtils.getScreenWidth(this.mContext) * 10) / 16;
            }
            this.clingCastConnectView = new ClingCastConnectView(this.mContext);
            ClingCastConnectView clingCastConnectView = this.clingCastConnectView;
            if (clingCastConnectView != null) {
                clingCastConnectView.setMarginTopContainer((int) f);
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ClingDeviceList instance = ClingDeviceList.getInstance();
            Intrinsics.checkNotNullExpressionValue(instance, "ClingDeviceList.getInstance()");
            Collection<ClingDevice> clingDeviceList = instance.getClingDeviceList();
            T t = clingDeviceList;
            if (clingDeviceList == null) {
                t = new ArrayList();
            }
            objectRef.element = t;
            if ((((Collection) objectRef.element) != null ? Boolean.valueOf(!collection.isEmpty()) : null).booleanValue()) {
                this.isScanDevice = false;
                ClingCastConnectView clingCastConnectView2 = this.clingCastConnectView;
                if (clingCastConnectView2 != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ((Collection) objectRef.element));
                    clingCastConnectView2.addDeviceList(mutableList);
                }
            }
            ClingCastConnectView clingCastConnectView3 = this.clingCastConnectView;
            if (clingCastConnectView3 != null) {
                clingCastConnectView3.setCastConnectListener(new ClingCastConnectView.ICastConnectListener() { // from class: com.seven.movie.player.mvp.presenter.ClingDeviceCtl$showConnectView$1
                    @Override // com.seven.movie.player.mvp.p099ui.widget.dialog.ClingCastConnectView.ICastConnectListener
                    public void onClose() {
                    }

                    @Override // com.seven.movie.player.mvp.p099ui.widget.dialog.ClingCastConnectView.ICastConnectListener
                    public void searchDevice() {
                        UpnpControl upnpControl;
                        Collection collection2 = (Collection) objectRef.element;
                        if ((collection2 != null ? Boolean.valueOf(collection2.isEmpty()) : null).booleanValue()) {
                            ClingDeviceCtl.this.setScanDevice(true);
                            ClingDeviceCtl.this.getMainHandler().postDelayed(ClingDeviceCtl.this.getCancelScanDevice(), 30000L);
                        }
                        upnpControl = ClingDeviceCtl.this.mUpnpControl;
                        if (upnpControl != null) {
                            upnpControl.searchDevice();
                        }
                    }

                    @Override // com.seven.movie.player.mvp.p099ui.widget.dialog.ClingCastConnectView.ICastConnectListener
                    public void researchDevice() {
                        UpnpControl upnpControl;
                        UpnpControl upnpControl2;
                        List<ClingDevice> mutableList2;
                        if (ClingDeviceCtl.this.isConnectDevice()) {
                            ClingDeviceList instance2 = ClingDeviceList.getInstance();
                            Intrinsics.checkNotNullExpressionValue(instance2, "ClingDeviceList.getInstance()");
                            Collection<ClingDevice> clingDeviceList2 = instance2.getClingDeviceList();
                            if (clingDeviceList2 == null) {
                                clingDeviceList2 = new ArrayList<>();
                            }
                            if ((clingDeviceList2 != null ? Boolean.valueOf(!clingDeviceList2.isEmpty()) : null).booleanValue()) {
                                ClingDeviceCtl.this.setScanDevice(false);
                                ClingCastConnectView clingCastConnectView4 = ClingDeviceCtl.this.clingCastConnectView;
                                if (clingCastConnectView4 != null) {
                                    mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) clingDeviceList2);
                                    clingCastConnectView4.addDeviceList(mutableList2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        ClingManager instance3 = ClingManager.getInstance();
                        Intrinsics.checkNotNullExpressionValue(instance3, "ClingManager.getInstance()");
                        IDevice selectedDevice = instance3.getSelectedDevice();
                        if (selectedDevice != null) {
                            ClingDeviceCtl.this.setSelectDevice((ClingDevice) selectedDevice);
                        }
                        try {
                            upnpControl2 = ClingDeviceCtl.this.mUpnpControl;
                            if (upnpControl2 != null) {
                                upnpControl2.onDestroy();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        upnpControl = ClingDeviceCtl.this.mUpnpControl;
                        if (upnpControl != null) {
                            upnpControl.searchDevice();
                        }
                    }

                    @Override // com.seven.movie.player.mvp.p099ui.widget.dialog.ClingCastConnectView.ICastConnectListener
                    public void selectDevice(@NotNull ClingDevice device) {
                        UpnpControl upnpControl;
                        Intrinsics.checkNotNullParameter(device, "device");
                        if (ClingDeviceCtl.this.getSelectDevice() == null || !ClingDeviceCtl.this.isConnectDevice()) {
                            ClingDeviceCtl.this.connectDevice(device);
                            return;
                        }
                        ClingDeviceCtl.this.setSelectDevice(device);
                        ClingDeviceCtl.this.setChangeDevice(true);
                        upnpControl = ClingDeviceCtl.this.mUpnpControl;
                        if (upnpControl != null) {
                            upnpControl.onStop();
                        }
                    }
                });
            }
            new XPopup.Builder(this.mContext).popupType(PopupType.Bottom).asCustom(this.clingCastConnectView).show();
            return;
        }
        showPopupWindow();
    }

    public final void connectDevice(@Nullable ClingDevice clingDevice) {
        try {
            UpnpControl upnpControl = this.mUpnpControl;
            if (upnpControl != null) {
                upnpControl.connectDevice(clingDevice);
            }
            this.selectDevice = clingDevice;
            String proxyUrlForIP = ProxyCacheDefaultManager.getInstance().getProxyUrlForIP(this.mContext.getApplicationContext(), this.mVideoUrl);
            Timber.Tree tag = Timber.tag("Cast");
            tag.mo18i("mVideoUrl:" + this.mVideoUrl + ", proxyUrl: " + proxyUrlForIP + ",videoName:" + this.videoName, new Object[0]);
            IDeviceCtlListener iDeviceCtlListener = this.deviceCtlListener;
            if (iDeviceCtlListener != null) {
                iDeviceCtlListener.showCastView();
            }
            UpnpControl upnpControl2 = this.mUpnpControl;
            if (upnpControl2 != null) {
                upnpControl2.play(proxyUrlForIP, this.videoName);
            }
        } catch (Exception e) {
            e.printStackTrace();
            IDeviceListener iDeviceListener = this.deviceListener;
            if (iDeviceListener != null) {
                iDeviceListener.onDeviceError(100, "connect error!");
            }
        }
    }

    public final void removeScanDeviceTimer() {
        this.mainHandler.removeCallbacks(this.cancelScanDevice);
    }

    public final void showCastView() {
        this.mainHandler.post(new Runnable() { // from class: com.seven.movie.player.mvp.presenter.ClingDeviceCtl$showCastView$1
            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                Context context;
                FrameLayout frameLayout;
                FrameLayout frameLayout2;
                boolean z2;
                HVideoView hVideoView;
                Device device;
                DeviceDetails details;
                String friendlyName;
                TVCastView tvCastView;
                Context context2;
                z = ClingDeviceCtl.this.isFullscreen;
                if (z) {
                    context2 = ClingDeviceCtl.this.mContext;
                    ArmsUtils.hideNavKey(context2);
                }
                ClingDeviceCtl clingDeviceCtl = ClingDeviceCtl.this;
                context = clingDeviceCtl.mContext;
                clingDeviceCtl.setTvCastView(new TVCastView(context));
                frameLayout = ClingDeviceCtl.this.castContainer;
                frameLayout.setVisibility(0);
                ClingDevice selectDevice = ClingDeviceCtl.this.getSelectDevice();
                if (!(selectDevice == null || (device = selectDevice.getDevice()) == null || (details = device.getDetails()) == null || (friendlyName = details.getFriendlyName()) == null || (tvCastView = ClingDeviceCtl.this.getTvCastView()) == null)) {
                    tvCastView.setDeviceName(friendlyName);
                }
                TVCastView tvCastView2 = ClingDeviceCtl.this.getTvCastView();
                if (tvCastView2 != null) {
                    String videoName = ClingDeviceCtl.this.getVideoName();
                    if (videoName == null) {
                        videoName = "";
                    }
                    tvCastView2.setVideoName(videoName);
                }
                TVCastView tvCastView3 = ClingDeviceCtl.this.getTvCastView();
                if (tvCastView3 != null) {
                    hVideoView = ClingDeviceCtl.this.videoView;
                    tvCastView3.setResourceList(hVideoView.resourceList);
                }
                TVCastView tvCastView4 = ClingDeviceCtl.this.getTvCastView();
                if (tvCastView4 != null) {
                    tvCastView4.setTvCastListener(new TVCastView.ITVCastListener() { // from class: com.seven.movie.player.mvp.presenter.ClingDeviceCtl$showCastView$1.2
                        @Override // com.seven.movie.player.mvp.p099ui.widget.TVCastView.ITVCastListener
                        public void exitDevice() {
                            UpnpControl upnpControl;
                            ClingDeviceCtl.this.setPhoneReplay(true);
                            upnpControl = ClingDeviceCtl.this.mUpnpControl;
                            if (upnpControl != null) {
                                upnpControl.onStop();
                            }
                        }

                        @Override // com.seven.movie.player.mvp.p099ui.widget.TVCastView.ITVCastListener
                        public void disconnectedDevice() {
                            IDeviceListener deviceListener = ClingDeviceCtl.this.getDeviceListener();
                            if (deviceListener != null) {
                                deviceListener.onStop(11);
                            }
                        }

                        @Override // com.seven.movie.player.mvp.p099ui.widget.TVCastView.ITVCastListener
                        public void changeDevice() {
                            boolean z3;
                            ClingDeviceCtl clingDeviceCtl2 = ClingDeviceCtl.this;
                            z3 = clingDeviceCtl2.isFullscreen;
                            clingDeviceCtl2.showConnectView(z3);
                        }

                        @Override // com.seven.movie.player.mvp.p099ui.widget.TVCastView.ITVCastListener
                        public void onPlay() {
                            UpnpControl upnpControl;
                            upnpControl = ClingDeviceCtl.this.mUpnpControl;
                            if (upnpControl != null) {
                                upnpControl.onPlay();
                            }
                        }

                        @Override // com.seven.movie.player.mvp.p099ui.widget.TVCastView.ITVCastListener
                        public void onPause() {
                            UpnpControl upnpControl;
                            upnpControl = ClingDeviceCtl.this.mUpnpControl;
                            if (upnpControl != null) {
                                upnpControl.onPause();
                            }
                        }

                        @Override // com.seven.movie.player.mvp.p099ui.widget.TVCastView.ITVCastListener
                        public void onSeekTo(int i) {
                            UpnpControl upnpControl;
                            upnpControl = ClingDeviceCtl.this.mUpnpControl;
                            if (upnpControl != null) {
                                upnpControl.seekTo(i);
                            }
                        }

                        @Override // com.seven.movie.player.mvp.p099ui.widget.TVCastView.ITVCastListener
                        public void rePlay() {
                            UpnpControl upnpControl;
                            upnpControl = ClingDeviceCtl.this.mUpnpControl;
                            if (upnpControl != null) {
                                upnpControl.seekTo(1);
                            }
                        }

                        @Override // com.seven.movie.player.mvp.p099ui.widget.TVCastView.ITVCastListener
                        public void addVolume() {
                            UpnpControl upnpControl;
                            upnpControl = ClingDeviceCtl.this.mUpnpControl;
                            if (upnpControl != null) {
                                upnpControl.addVolume();
                            }
                        }

                        @Override // com.seven.movie.player.mvp.p099ui.widget.TVCastView.ITVCastListener
                        public void minVolume() {
                            UpnpControl upnpControl;
                            upnpControl = ClingDeviceCtl.this.mUpnpControl;
                            if (upnpControl != null) {
                                upnpControl.minusVolume();
                            }
                        }

                        @Override // com.seven.movie.player.mvp.p099ui.widget.TVCastView.ITVCastListener
                        public void toFullScreen() {
                            ClingDeviceCtl.IScreenCtlListener screenCtlListener = ClingDeviceCtl.this.getScreenCtlListener();
                            if (screenCtlListener != null) {
                                screenCtlListener.toFullScreen();
                            }
                        }

                        @Override // com.seven.movie.player.mvp.p099ui.widget.TVCastView.ITVCastListener
                        public void toBack() {
                            ClingDeviceCtl.this.isFullscreen = false;
                            ClingDeviceCtl.IScreenCtlListener screenCtlListener = ClingDeviceCtl.this.getScreenCtlListener();
                            if (screenCtlListener != null) {
                                screenCtlListener.toBack();
                            }
                        }

                        @Override // com.seven.movie.player.mvp.p099ui.widget.TVCastView.ITVCastListener
                        public void toFull() {
                            HVideoView hVideoView2;
                            ClingDeviceCtl.this.isFullscreen = true;
                            hVideoView2 = ClingDeviceCtl.this.videoView;
                            (hVideoView2 != null ? hVideoView2.getFullscreenButton() : null).performClick();
                        }

                        @Override // com.seven.movie.player.mvp.p099ui.widget.TVCastView.ITVCastListener
                        public int getResolutionPosition() {
                            HVideoView hVideoView2;
                            hVideoView2 = ClingDeviceCtl.this.videoView;
                            return hVideoView2.getResolutionPosition();
                        }

                        @Override // com.seven.movie.player.mvp.p099ui.widget.TVCastView.ITVCastListener
                        public void playFormResolution(@NotNull ResourceEntity model) {
                            HVideoView hVideoView2;
                            HVideoView hVideoView3;
                            HVideoView hVideoView4;
                            HVideoView hVideoView5;
                            Context context3;
                            UpnpControl upnpControl;
                            Intrinsics.checkNotNullParameter(model, "model");
                            hVideoView2 = ClingDeviceCtl.this.videoView;
                            if (hVideoView2.mStatesListener != null) {
                                hVideoView3 = ClingDeviceCtl.this.videoView;
                                if (hVideoView3.mStatesListener.onCheckClarity(model)) {
                                    hVideoView4 = ClingDeviceCtl.this.videoView;
                                    hVideoView4.setResolutionPosition(model.getResolution());
                                    SessionManager.getDefault().putCommonCache(VideoType.CACHE_RESOLUTION_TYPE, model.getResolution());
                                    hVideoView5 = ClingDeviceCtl.this.videoView;
                                    String provideResource = hVideoView5.mStatesListener.provideResource(model.getResolution());
                                    Intrinsics.checkNotNullExpressionValue(provideResource, "videoView.mStatesListene…esource(model.resolution)");
                                    TVCastView tvCastView5 = ClingDeviceCtl.this.getTvCastView();
                                    if (tvCastView5 != null) {
                                        String name = model.getName();
                                        Intrinsics.checkNotNullExpressionValue(name, "model.name");
                                        tvCastView5.setResolutionSelectName(name);
                                    }
                                    ProxyCacheDefaultManager instance = ProxyCacheDefaultManager.getInstance();
                                    context3 = ClingDeviceCtl.this.mContext;
                                    String proxyUrlForIP = instance.getProxyUrlForIP(context3.getApplicationContext(), provideResource);
                                    Timber.Tree tag = Timber.tag("Cast");
                                    tag.mo18i("mVideoUrl:" + provideResource + ", proxyUrl: " + proxyUrlForIP + ",videoName:" + ClingDeviceCtl.this.getVideoName(), new Object[0]);
                                    upnpControl = ClingDeviceCtl.this.mUpnpControl;
                                    if (upnpControl != null) {
                                        upnpControl.play(proxyUrlForIP, ClingDeviceCtl.this.getVideoName());
                                    }
                                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                    Object[] objArr = {model.getName()};
                                    String format = String.format("已成功切换到%s", Arrays.copyOf(objArr, objArr.length));
                                    Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
                                    ToastUtils.showShort(format);
                                }
                            }
                        }
                    });
                }
                frameLayout2 = ClingDeviceCtl.this.castContainer;
                frameLayout2.addView(ClingDeviceCtl.this.getTvCastView());
                z2 = ClingDeviceCtl.this.isFullscreen;
                if (z2) {
                    TVCastView tvCastView5 = ClingDeviceCtl.this.getTvCastView();
                    if (tvCastView5 != null) {
                        tvCastView5.showHorizontalView();
                        return;
                    }
                    return;
                }
                TVCastView tvCastView6 = ClingDeviceCtl.this.getTvCastView();
                if (tvCastView6 != null) {
                    tvCastView6.showVerticalView();
                }
            }
        });
    }

    public final void showVerticalView() {
        TVCastView tVCastView = this.tvCastView;
        if (tVCastView != null) {
            tVCastView.showVerticalView();
        }
    }

    public final void showHorizontalView() {
        TVCastView tVCastView = this.tvCastView;
        if (tVCastView != null) {
            tVCastView.showHorizontalView();
        }
    }

    public final void release() {
        UpnpControl upnpControl;
        if (this.isConnectDevice && (upnpControl = this.mUpnpControl) != null) {
            upnpControl.onStop();
        }
        this.mainHandler.post(new Runnable() { // from class: com.seven.movie.player.mvp.presenter.ClingDeviceCtl$release$1
            @Override // java.lang.Runnable
            public final void run() {
                UpnpControl upnpControl2;
                ClingCastConnectView clingCastConnectView;
                ClingDeviceCtl.this.clearTVCastView();
                ClingCastConnectView clingCastConnectView2 = ClingDeviceCtl.this.clingCastConnectView;
                if (!(clingCastConnectView2 == null || !clingCastConnectView2.isShow() || (clingCastConnectView = ClingDeviceCtl.this.clingCastConnectView) == null)) {
                    clingCastConnectView.dismiss();
                }
                try {
                    upnpControl2 = ClingDeviceCtl.this.mUpnpControl;
                    if (upnpControl2 != null) {
                        upnpControl2.onDestroy();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                ClingDeviceCtl.this.setConnectDevice(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearTVCastView() {
        removeScanDeviceTimer();
        TVCastView tVCastView = this.tvCastView;
        if (tVCastView != null) {
            tVCastView.cancelDismissControlViewTimer();
        }
        TVCastView tVCastView2 = this.tvCastView;
        if (tVCastView2 != null) {
            tVCastView2.release();
        }
        this.castContainer.setVisibility(8);
        this.castContainer.removeAllViews();
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$CancelScanDevice;", "Ljava/lang/Runnable;", "(Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl;)V", "run", "", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public final class CancelScanDevice implements Runnable {
        public CancelScanDevice() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ClingCastConnectView clingCastConnectView = ClingDeviceCtl.this.clingCastConnectView;
            if (clingCastConnectView != null) {
                clingCastConnectView.showNoDeviceView();
            }
        }
    }
}
