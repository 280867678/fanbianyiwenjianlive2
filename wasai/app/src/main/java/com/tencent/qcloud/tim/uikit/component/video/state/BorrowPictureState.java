package com.tencent.qcloud.tim.uikit.component.video.state;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.tencent.qcloud.tim.uikit.component.video.CameraInterface;
import com.tencent.qcloud.tim.uikit.utils.TUIKitLog;

/* loaded from: classes.dex */
public class BorrowPictureState implements State {
    private static final String TAG = "BorrowPictureState";
    private CameraMachine machine;

    @Override // com.tencent.qcloud.tim.uikit.component.video.state.State
    public void capture() {
    }

    @Override // com.tencent.qcloud.tim.uikit.component.video.state.State
    public void flash(String str) {
    }

    @Override // com.tencent.qcloud.tim.uikit.component.video.state.State
    public void foucs(float f, float f2, CameraInterface.FocusCallback focusCallback) {
    }

    @Override // com.tencent.qcloud.tim.uikit.component.video.state.State
    public void record(Surface surface, float f) {
    }

    @Override // com.tencent.qcloud.tim.uikit.component.video.state.State
    public void restart() {
    }

    @Override // com.tencent.qcloud.tim.uikit.component.video.state.State
    public void stop() {
    }

    @Override // com.tencent.qcloud.tim.uikit.component.video.state.State
    public void stopRecord(boolean z, long j) {
    }

    @Override // com.tencent.qcloud.tim.uikit.component.video.state.State
    public void swtich(SurfaceHolder surfaceHolder, float f) {
    }

    public BorrowPictureState(CameraMachine cameraMachine) {
        this.machine = cameraMachine;
    }

    @Override // com.tencent.qcloud.tim.uikit.component.video.state.State
    public void start(SurfaceHolder surfaceHolder, float f) {
        CameraInterface.getInstance().doStartPreview(surfaceHolder, f);
        CameraMachine cameraMachine = this.machine;
        cameraMachine.setState(cameraMachine.getPreviewState());
    }

    @Override // com.tencent.qcloud.tim.uikit.component.video.state.State
    public void cancle(SurfaceHolder surfaceHolder, float f) {
        CameraInterface.getInstance().doStartPreview(surfaceHolder, f);
        this.machine.getView().resetState(1);
        CameraMachine cameraMachine = this.machine;
        cameraMachine.setState(cameraMachine.getPreviewState());
    }

    @Override // com.tencent.qcloud.tim.uikit.component.video.state.State
    public void confirm() {
        this.machine.getView().confirmState(1);
        CameraMachine cameraMachine = this.machine;
        cameraMachine.setState(cameraMachine.getPreviewState());
    }

    @Override // com.tencent.qcloud.tim.uikit.component.video.state.State
    public void zoom(float f, int i) {
        TUIKitLog.m5412i(TAG, "zoom");
    }
}
