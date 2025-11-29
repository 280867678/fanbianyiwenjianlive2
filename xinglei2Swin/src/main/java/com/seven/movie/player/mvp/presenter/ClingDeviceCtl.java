package com.seven.movie.player.mvp.presenter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.dlna.upnp.IDeviceListener;
import com.dlna.upnp.UpnpControl;
import com.dlna.upnp.entity.ClingDevice;
import com.dlna.upnp.entity.ClingDeviceList;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.XPopup.Builder;
import com.lxj.xpopup.enums.PopupType;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.player.mvp.ui.widget.TVCastView;
import com.seven.movie.player.mvp.ui.widget.dialog.ClingCastConnectView;
import com.seven.movie.player.mvp.ui.widget.player.HVideoView;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import timber.log.Timber;
import timber.log.Timber.Tree;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0003hijB\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010[\u001a\u00020\\H\u0002J\u0010\u0010]\u001a\u00020\\2\b\u0010^\u001a\u0004\u0018\u00010GJ\u0006\u0010_\u001a\u00020\\J\u0006\u0010`\u001a\u00020\\J\u0006\u0010a\u001a\u00020\\J\u0006\u0010b\u001a\u00020\\J\u000e\u0010c\u001a\u00020\\2\u0006\u0010d\u001a\u00020$J\u0006\u0010e\u001a\u00020\\J\b\u0010f\u001a\u00020\\H\u0002J\u0006\u0010g\u001a\u00020\\R\u001e\u0010\t\u001a\u00060\nR\u00020\u0000X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020$X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010%\"\u0004\b)\u0010'R\u000e\u0010*\u001a\u00020$X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u00020$X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010%\"\u0004\b,\u0010'R\u001a\u0010-\u001a\u00020$X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010%\"\u0004\b.\u0010'R\u000e\u0010/\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u000e¢\u0006\u0002\n\u0000R\u001c\u00104\u001a\u0004\u0018\u000105X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010:\u001a\u00020;X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010@\u001a\u0004\u0018\u00010AX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001c\u0010F\u001a\u0004\u0018\u00010GX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010L\u001a\u00020MX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001c\u0010R\u001a\u0004\u0018\u00010SX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001c\u0010X\u001a\u0004\u0018\u000105X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u00107\"\u0004\bZ\u00109R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006k"}, d2 = {"Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl;", "", "context", "Landroid/content/Context;", "castContainer", "Landroid/widget/FrameLayout;", "videoView", "Lcom/seven/movie/player/mvp/ui/widget/player/HVideoView;", "(Landroid/content/Context;Landroid/widget/FrameLayout;Lcom/seven/movie/player/mvp/ui/widget/player/HVideoView;)V", "cancelScanDevice", "Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$CancelScanDevice;", "getCancelScanDevice", "()Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$CancelScanDevice;", "setCancelScanDevice", "(Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$CancelScanDevice;)V", "clingCastConnectView", "Lcom/seven/movie/player/mvp/ui/widget/dialog/ClingCastConnectView;", "currentPlayTime", "", "getCurrentPlayTime", "()J", "setCurrentPlayTime", "(J)V", "deviceCtlListener", "Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IDeviceCtlListener;", "getDeviceCtlListener", "()Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IDeviceCtlListener;", "setDeviceCtlListener", "(Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IDeviceCtlListener;)V", "deviceListener", "Lcom/dlna/upnp/IDeviceListener;", "getDeviceListener", "()Lcom/dlna/upnp/IDeviceListener;", "setDeviceListener", "(Lcom/dlna/upnp/IDeviceListener;)V", "isChangeDevice", "", "()Z", "setChangeDevice", "(Z)V", "isConnectDevice", "setConnectDevice", "isFullscreen", "isPhoneReplay", "setPhoneReplay", "isScanDevice", "setScanDevice", "mContext", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mUpnpControl", "Lcom/dlna/upnp/UpnpControl;", "mVideoUrl", "", "getMVideoUrl", "()Ljava/lang/String;", "setMVideoUrl", "(Ljava/lang/String;)V", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "setMainHandler", "(Landroid/os/Handler;)V", "screenCtlListener", "Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IScreenCtlListener;", "getScreenCtlListener", "()Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IScreenCtlListener;", "setScreenCtlListener", "(Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IScreenCtlListener;)V", "selectDevice", "Lcom/dlna/upnp/entity/ClingDevice;", "getSelectDevice", "()Lcom/dlna/upnp/entity/ClingDevice;", "setSelectDevice", "(Lcom/dlna/upnp/entity/ClingDevice;)V", "totalTime", "", "getTotalTime", "()I", "setTotalTime", "(I)V", "tvCastView", "Lcom/seven/movie/player/mvp/ui/widget/TVCastView;", "getTvCastView", "()Lcom/seven/movie/player/mvp/ui/widget/TVCastView;", "setTvCastView", "(Lcom/seven/movie/player/mvp/ui/widget/TVCastView;)V", "videoName", "getVideoName", "setVideoName", "clearTVCastView", "", "connectDevice", "device", "initData", "release", "removeScanDeviceTimer", "showCastView", "showConnectView", "isHorizontal", "showHorizontalView", "showPopupWindow", "showVerticalView", "CancelScanDevice", "IDeviceCtlListener", "IScreenCtlListener", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ClingDeviceCtl {
    @NotNull
    private CancelScanDevice cancelScanDevice = new CancelScanDevice();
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
    private PopupWindowService mPopupWindowService;
    private UpnpControl mUpnpControl;
    @Nullable
    private String mVideoUrl;
    @NotNull
    private Handler mainHandler = new Handler(Looper.getMainLooper());
    @Nullable
    private IScreenCtlListener screenCtlListener;
    @Nullable
    private ClingDevice selectDevice;
    private int totalTime;
    @Nullable
    private TVCastView tvCastView;
    @Nullable
    private String videoName = "";
    private HVideoView videoView;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$CancelScanDevice;", "Ljava/lang/Runnable;", "(Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl;)V", "run", "", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public final class CancelScanDevice implements Runnable {
        public void run() {
            ClingCastConnectView access$getClingCastConnectView$p = ClingDeviceCtl.this.clingCastConnectView;
            if (access$getClingCastConnectView$p != null) {
                access$getClingCastConnectView$p.showNoDeviceView();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IDeviceCtlListener;", "", "rePlay", "", "currentPlayPosition", "", "showCastView", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public interface IDeviceCtlListener {
        void rePlay(int i);

        void showCastView();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/seven/movie/player/mvp/presenter/ClingDeviceCtl$IScreenCtlListener;", "", "toBack", "", "toFullScreen", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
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

    public ClingDeviceCtl(@NotNull Context context, @NotNull FrameLayout frameLayout, @NotNull HVideoView hVideoView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(frameLayout, "castContainer");
        Intrinsics.checkNotNullParameter(hVideoView, "videoView");
        this.mContext = context;
        this.castContainer = frameLayout;
        this.videoView = hVideoView;
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        frameLayout.removeAllViews();
        initData();
    }

    public final void initData() {
        this.mUpnpControl = new UpnpControl(this.mContext);
        UpnpControl upnpControl = this.mUpnpControl;
        if (upnpControl != null) {
            upnpControl.init();
        }
        this.deviceListener = new ClingDeviceCtl$initData$1(this);
        upnpControl = this.mUpnpControl;
        if (upnpControl != null) {
            upnpControl.setDeviceListener(this.deviceListener);
        }
    }

    private final void showPopupWindow() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            popupWindowService.centerPopupChoose(this.mContext, "成为【超级VIP】即可使用投屏", "去购买", ClingDeviceCtl$showPopupWindow$1.INSTANCE, "取消", null);
        }
    }

    public final void showConnectView(boolean z) {
        this.isFullscreen = z;
        z = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(z, "MMKVSessionManager.getDefault()");
        z = z.getSessionUser();
        if (!z || z.getAuth("7")) {
            if (this.isFullscreen) {
                z = (float) ArmsUtils.dip2px(this.mContext, 120.0f);
            } else {
                z = (DeviceUtils.getScreenWidth(this.mContext) * ((float) 10)) / ((float) 16);
            }
            this.clingCastConnectView = new ClingCastConnectView(this.mContext);
            ClingCastConnectView clingCastConnectView = this.clingCastConnectView;
            if (clingCastConnectView != null) {
                clingCastConnectView.setMarginTopContainer((int) z);
            }
            z = new ObjectRef();
            ClingDeviceList instance = ClingDeviceList.getInstance();
            Intrinsics.checkNotNullExpressionValue(instance, "ClingDeviceList.getInstance()");
            Object clingDeviceList = instance.getClingDeviceList();
            if (clingDeviceList == null) {
                clingDeviceList = new ArrayList();
            }
            z.element = clingDeviceList;
            Collection collection = (Collection) z.element;
            if ((collection != null ? Boolean.valueOf(collection.isEmpty() ^ 1) : null).booleanValue()) {
                this.isScanDevice = false;
                clingCastConnectView = this.clingCastConnectView;
                if (clingCastConnectView != null) {
                    clingCastConnectView.addDeviceList(CollectionsKt___CollectionsKt.toMutableList((Collection) z.element));
                }
            }
            clingCastConnectView = this.clingCastConnectView;
            if (clingCastConnectView != null) {
                clingCastConnectView.setCastConnectListener(new ClingDeviceCtl$showConnectView$1(this, z));
            }
            new Builder(this.mContext).popupType(PopupType.Bottom).asCustom(this.clingCastConnectView).show();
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
            clingDevice = ProxyCacheDefaultManager.getInstance().getProxyUrlForIP(this.mContext.getApplicationContext(), this.mVideoUrl);
            Tree tag = Timber.tag("Cast");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("mVideoUrl:");
            stringBuilder.append(this.mVideoUrl);
            stringBuilder.append(", proxyUrl: ");
            stringBuilder.append(clingDevice);
            stringBuilder.append(",videoName:");
            stringBuilder.append(this.videoName);
            tag.i(stringBuilder.toString(), new Object[0]);
            IDeviceCtlListener iDeviceCtlListener = this.deviceCtlListener;
            if (iDeviceCtlListener != null) {
                iDeviceCtlListener.showCastView();
            }
            upnpControl = this.mUpnpControl;
            if (upnpControl != null) {
                upnpControl.play(clingDevice, this.videoName);
            }
        } catch (ClingDevice clingDevice2) {
            clingDevice2.printStackTrace();
            clingDevice2 = this.deviceListener;
            if (clingDevice2 != null) {
                clingDevice2.onDeviceError(100, "connect error!");
            }
        }
    }

    public final void removeScanDeviceTimer() {
        this.mainHandler.removeCallbacks(this.cancelScanDevice);
    }

    public final void showCastView() {
        this.mainHandler.post(new ClingDeviceCtl$showCastView$1(this));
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
        if (this.isConnectDevice) {
            UpnpControl upnpControl = this.mUpnpControl;
            if (upnpControl != null) {
                upnpControl.onStop();
            }
        }
        this.mainHandler.post(new ClingDeviceCtl$release$1(this));
    }

    private final void clearTVCastView() {
        removeScanDeviceTimer();
        TVCastView tVCastView = this.tvCastView;
        if (tVCastView != null) {
            tVCastView.cancelDismissControlViewTimer();
        }
        tVCastView = this.tvCastView;
        if (tVCastView != null) {
            tVCastView.release();
        }
        this.castContainer.setVisibility(8);
        this.castContainer.removeAllViews();
    }
}
