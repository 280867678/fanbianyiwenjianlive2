package com.tencent.avroom;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public class TXCAVRoomConfig {
    public static final int AVROOM_VIDEO_ASPECT_1_1 = 3;
    public static final int AVROOM_VIDEO_ASPECT_3_4 = 2;
    public static final int AVROOM_VIDEO_ASPECT_9_16 = 1;
    private static int LOCAL_RENDER_MODE;
    private static int REMOTE_RENDER_MODE;
    private boolean enableVideoHWAcceleration = true;
    private int homeOrientation = TXCAVRoomConstants.AVROOM_HOME_ORIENTATION_DOWN;
    private int captureFPS = 15;
    private int videoAspect = 1;
    private int videoBitrate = 600;
    private boolean frontCamera = true;
    private int pauseFps = 5;
    private Bitmap pauseImg = null;
    private int pauseFlag = 3;
    private boolean enablePureAudioPush = false;
    private boolean isHasVideo = false;

    public TXCAVRoomConfig VideoAspect(int i) {
        this.videoAspect = i;
        return this;
    }

    public TXCAVRoomConfig enablePureAudioPush(boolean z) {
        this.enablePureAudioPush = z;
        return this;
    }

    public TXCAVRoomConfig enableVideoHWAcceleration(boolean z) {
        this.enableVideoHWAcceleration = z;
        return this;
    }

    public TXCAVRoomConfig frontCamera(boolean z) {
        this.frontCamera = z;
        return this;
    }

    public int getCaptureVideoFPS() {
        return this.captureFPS;
    }

    public int getHomeOrientation() {
        return this.homeOrientation;
    }

    public int getLocalRenderMode() {
        return LOCAL_RENDER_MODE;
    }

    public int getPauseFlag() {
        return this.pauseFlag;
    }

    public int getPauseFps() {
        return this.pauseFps;
    }

    public Bitmap getPauseImg() {
        return this.pauseImg;
    }

    public int getRemoteRenderMode() {
        return REMOTE_RENDER_MODE;
    }

    public int getVideoAspect() {
        return this.videoAspect;
    }

    public int getVideoBitrate() {
        return this.videoBitrate;
    }

    public TXCAVRoomConfig homeOrientation(int i) {
        this.homeOrientation = i;
        return this;
    }

    public boolean isEnablePureAudioPush() {
        return this.enablePureAudioPush;
    }

    public boolean isEnableVideoHWAcceleration() {
        return this.enableVideoHWAcceleration;
    }

    public boolean isFrontCamera() {
        return this.frontCamera;
    }

    public boolean isHasVideo() {
        return this.isHasVideo;
    }

    public TXCAVRoomConfig pauseFps(int i) {
        this.pauseFps = i;
        return this;
    }

    public TXCAVRoomConfig pauseImg(Bitmap bitmap) {
        this.pauseImg = bitmap;
        return this;
    }

    public TXCAVRoomConfig setCaptureVideoFPS(int i) {
        this.captureFPS = i;
        return this;
    }

    public void setHasVideo(boolean z) {
        this.isHasVideo = z;
    }

    public TXCAVRoomConfig setLocalRenderMode(int i) {
        LOCAL_RENDER_MODE = i;
        return this;
    }

    public void setPauseFlag(int i) {
        this.pauseFlag = i;
    }

    public TXCAVRoomConfig setRemoteRenderMode(int i) {
        REMOTE_RENDER_MODE = i;
        return this;
    }

    public TXCAVRoomConfig videoBitrate(int i) {
        this.videoBitrate = i;
        return this;
    }
}
