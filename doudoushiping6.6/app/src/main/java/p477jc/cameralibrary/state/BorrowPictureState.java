package p477jc.cameralibrary.state;

import android.view.Surface;
import android.view.SurfaceHolder;
import p477jc.cameralibrary.CameraInterface;
import p477jc.cameralibrary.util.LogUtil;

/* renamed from: jc.cameralibrary.state.BorrowPictureState */
/* loaded from: classes.dex */
public class BorrowPictureState implements State {
    private final String TAG = "BorrowPictureState";
    private CameraMachine machine;

    @Override // p477jc.cameralibrary.state.State
    public void capture() {
    }

    @Override // p477jc.cameralibrary.state.State
    public void flash(String str) {
    }

    @Override // p477jc.cameralibrary.state.State
    public void foucs(float f, float f2, CameraInterface.FocusCallback focusCallback) {
    }

    @Override // p477jc.cameralibrary.state.State
    public void record(Surface surface, float f) {
    }

    @Override // p477jc.cameralibrary.state.State
    public void restart() {
    }

    @Override // p477jc.cameralibrary.state.State
    public void stop() {
    }

    @Override // p477jc.cameralibrary.state.State
    public void stopRecord(boolean z, long j) {
    }

    @Override // p477jc.cameralibrary.state.State
    public void swtich(SurfaceHolder surfaceHolder, float f) {
    }

    public BorrowPictureState(CameraMachine cameraMachine) {
        this.machine = cameraMachine;
    }

    @Override // p477jc.cameralibrary.state.State
    public void start(SurfaceHolder surfaceHolder, float f) {
        CameraInterface.getInstance().doStartPreview(surfaceHolder, f);
        CameraMachine cameraMachine = this.machine;
        cameraMachine.setState(cameraMachine.getPreviewState());
    }

    @Override // p477jc.cameralibrary.state.State
    public void cancle(SurfaceHolder surfaceHolder, float f) {
        CameraInterface.getInstance().doStartPreview(surfaceHolder, f);
        this.machine.getView().resetState(1);
        CameraMachine cameraMachine = this.machine;
        cameraMachine.setState(cameraMachine.getPreviewState());
    }

    @Override // p477jc.cameralibrary.state.State
    public void confirm() {
        this.machine.getView().confirmState(1);
        CameraMachine cameraMachine = this.machine;
        cameraMachine.setState(cameraMachine.getPreviewState());
    }

    @Override // p477jc.cameralibrary.state.State
    public void zoom(float f, int i) {
        LogUtil.m14704i("BorrowPictureState", "zoom");
    }
}
