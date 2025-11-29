package com.seven.movie.player.mvp.presenter;

import com.common.use.util.ToastUtils;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.dlna.upnp.IDeviceListener;
import com.dlna.upnp.UpnpControl;
import com.dlna.upnp.entity.ClingDevice;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.player.mvp.presenter.ClingDeviceCtl.IScreenCtlListener;
import com.seven.movie.player.mvp.ui.widget.TVCastView;
import com.seven.movie.player.mvp.ui.widget.TVCastView$ITVCastListener;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.meta.DeviceDetails;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;
import timber.log.Timber.Tree;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class ClingDeviceCtl$showCastView$1 implements Runnable {
    final /* synthetic */ ClingDeviceCtl this$0;

    ClingDeviceCtl$showCastView$1(ClingDeviceCtl clingDeviceCtl) {
        this.this$0 = clingDeviceCtl;
    }

    public final void run() {
        if (this.this$0.isFullscreen) {
            ArmsUtils.hideNavKey(this.this$0.mContext);
        }
        ClingDeviceCtl clingDeviceCtl = this.this$0;
        clingDeviceCtl.setTvCastView(new TVCastView(clingDeviceCtl.mContext));
        this.this$0.castContainer.setVisibility(0);
        ClingDevice selectDevice = this.this$0.getSelectDevice();
        if (selectDevice != null) {
            Device device = selectDevice.getDevice();
            if (device != null) {
                DeviceDetails details = device.getDetails();
                if (details != null) {
                    String friendlyName = details.getFriendlyName();
                    if (friendlyName != null) {
                        TVCastView tvCastView = this.this$0.getTvCastView();
                        if (tvCastView != null) {
                            tvCastView.setDeviceName(friendlyName);
                        }
                    }
                }
            }
        }
        TVCastView tvCastView2 = this.this$0.getTvCastView();
        if (tvCastView2 != null) {
            String videoName = this.this$0.getVideoName();
            if (videoName == null) {
                videoName = "";
            }
            tvCastView2.setVideoName(videoName);
        }
        tvCastView2 = this.this$0.getTvCastView();
        if (tvCastView2 != null) {
            tvCastView2.setResourceList(this.this$0.videoView.resourceList);
        }
        tvCastView2 = this.this$0.getTvCastView();
        if (tvCastView2 != null) {
            tvCastView2.setTvCastListener(new TVCastView$ITVCastListener() {
                public void exitDevice() {
                    this.this$0.setPhoneReplay(true);
                    UpnpControl access$getMUpnpControl$p = this.this$0.mUpnpControl;
                    if (access$getMUpnpControl$p != null) {
                        access$getMUpnpControl$p.onStop();
                    }
                }

                public void disconnectedDevice() {
                    IDeviceListener deviceListener = this.this$0.getDeviceListener();
                    if (deviceListener != null) {
                        deviceListener.onStop(11);
                    }
                }

                public void changeDevice() {
                    ClingDeviceCtl clingDeviceCtl = this.this$0;
                    clingDeviceCtl.showConnectView(clingDeviceCtl.isFullscreen);
                }

                public void onPlay() {
                    UpnpControl access$getMUpnpControl$p = this.this$0.mUpnpControl;
                    if (access$getMUpnpControl$p != null) {
                        access$getMUpnpControl$p.onPlay();
                    }
                }

                public void onPause() {
                    UpnpControl access$getMUpnpControl$p = this.this$0.mUpnpControl;
                    if (access$getMUpnpControl$p != null) {
                        access$getMUpnpControl$p.onPause();
                    }
                }

                public void onSeekTo(int i) {
                    UpnpControl access$getMUpnpControl$p = this.this$0.mUpnpControl;
                    if (access$getMUpnpControl$p != null) {
                        access$getMUpnpControl$p.seekTo(i);
                    }
                }

                public void rePlay() {
                    UpnpControl access$getMUpnpControl$p = this.this$0.mUpnpControl;
                    if (access$getMUpnpControl$p != null) {
                        access$getMUpnpControl$p.seekTo(1);
                    }
                }

                public void addVolume() {
                    UpnpControl access$getMUpnpControl$p = this.this$0.mUpnpControl;
                    if (access$getMUpnpControl$p != null) {
                        access$getMUpnpControl$p.addVolume();
                    }
                }

                public void minVolume() {
                    UpnpControl access$getMUpnpControl$p = this.this$0.mUpnpControl;
                    if (access$getMUpnpControl$p != null) {
                        access$getMUpnpControl$p.minusVolume();
                    }
                }

                public void toFullScreen() {
                    IScreenCtlListener screenCtlListener = this.this$0.getScreenCtlListener();
                    if (screenCtlListener != null) {
                        screenCtlListener.toFullScreen();
                    }
                }

                public void toBack() {
                    this.this$0.isFullscreen = false;
                    IScreenCtlListener screenCtlListener = this.this$0.getScreenCtlListener();
                    if (screenCtlListener != null) {
                        screenCtlListener.toBack();
                    }
                }

                public void toFull() {
                    this.this$0.isFullscreen = true;
                    GSYVideoControlView access$getVideoView$p = this.this$0.videoView;
                    (access$getVideoView$p != null ? access$getVideoView$p.getFullscreenButton() : null).performClick();
                }

                public int getResolutionPosition() {
                    return this.this$0.videoView.getResolutionPosition();
                }

                public void playFormResolution(@NotNull ResourceEntity resourceEntity) {
                    Intrinsics.checkNotNullParameter(resourceEntity, "model");
                    if (this.this$0.videoView.mStatesListener != null && this.this$0.videoView.mStatesListener.onCheckClarity(resourceEntity)) {
                        this.this$0.videoView.setResolutionPosition(resourceEntity.getResolution());
                        SessionManager.getDefault().putCommonCache(VideoType.CACHE_RESOLUTION_TYPE, resourceEntity.getResolution());
                        String provideResource = this.this$0.videoView.mStatesListener.provideResource(resourceEntity.getResolution());
                        Intrinsics.checkNotNullExpressionValue(provideResource, "videoView.mStatesListene…esource(model.resolution)");
                        TVCastView tvCastView = this.this$0.getTvCastView();
                        if (tvCastView != null) {
                            String name = resourceEntity.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "model.name");
                            tvCastView.setResolutionSelectName(name);
                        }
                        String proxyUrlForIP = ProxyCacheDefaultManager.getInstance().getProxyUrlForIP(this.this$0.mContext.getApplicationContext(), provideResource);
                        Tree tag = Timber.tag("Cast");
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("mVideoUrl:");
                        stringBuilder.append(provideResource);
                        stringBuilder.append(", proxyUrl: ");
                        stringBuilder.append(proxyUrlForIP);
                        stringBuilder.append(",videoName:");
                        stringBuilder.append(this.this$0.getVideoName());
                        tag.i(stringBuilder.toString(), new Object[0]);
                        UpnpControl access$getMUpnpControl$p = this.this$0.mUpnpControl;
                        if (access$getMUpnpControl$p != null) {
                            access$getMUpnpControl$p.play(proxyUrlForIP, this.this$0.getVideoName());
                        }
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        Object[] objArr = new Object[]{resourceEntity.getName()};
                        resourceEntity = String.format("已成功切换到%s", Arrays.copyOf(objArr, objArr.length));
                        Intrinsics.checkNotNullExpressionValue(resourceEntity, "java.lang.String.format(format, *args)");
                        ToastUtils.showShort(resourceEntity);
                    }
                }
            });
        }
        this.this$0.castContainer.addView(this.this$0.getTvCastView());
        if (this.this$0.isFullscreen) {
            tvCastView2 = this.this$0.getTvCastView();
            if (tvCastView2 != null) {
                tvCastView2.showHorizontalView();
                return;
            }
            return;
        }
        tvCastView2 = this.this$0.getTvCastView();
        if (tvCastView2 != null) {
            tvCastView2.showVerticalView();
        }
    }
}
