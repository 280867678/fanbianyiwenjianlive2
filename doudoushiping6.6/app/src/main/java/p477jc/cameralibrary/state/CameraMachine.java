package p477jc.cameralibrary.state;

import android.content.Context;
import android.view.Surface;
import android.view.SurfaceHolder;
import p477jc.cameralibrary.CameraInterface;
import p477jc.cameralibrary.view.CameraView;

/* renamed from: jc.cameralibrary.state.CameraMachine */
/* loaded from: classes.dex */
public class CameraMachine implements State {
    private Context context;
    private CameraView view;
    private State previewState = new PreviewState(this);
    private State borrowPictureState = new BorrowPictureState(this);
    private State borrowVideoState = new BorrowVideoState(this);
    private State state = this.previewState;

    public CameraMachine(Context context, CameraView cameraView, CameraInterface.CameraOpenOverCallback cameraOpenOverCallback) {
        this.context = context;
        this.view = cameraView;
    }

    public CameraView getView() {
        return this.view;
    }

    public Context getContext() {
        return this.context;
    }

    public void setState(State state) {
        this.state = state;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public State getBorrowPictureState() {
        return this.borrowPictureState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public State getBorrowVideoState() {
        return this.borrowVideoState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public State getPreviewState() {
        return this.previewState;
    }

    @Override // p477jc.cameralibrary.state.State
    public void start(SurfaceHolder surfaceHolder, float f) {
        this.state.start(surfaceHolder, f);
    }

    @Override // p477jc.cameralibrary.state.State
    public void stop() {
        this.state.stop();
    }

    @Override // p477jc.cameralibrary.state.State
    public void foucs(float f, float f2, CameraInterface.FocusCallback focusCallback) {
        this.state.foucs(f, f2, focusCallback);
    }

    @Override // p477jc.cameralibrary.state.State
    public void swtich(SurfaceHolder surfaceHolder, float f) {
        this.state.swtich(surfaceHolder, f);
    }

    @Override // p477jc.cameralibrary.state.State
    public void restart() {
        this.state.restart();
    }

    @Override // p477jc.cameralibrary.state.State
    public void capture() {
        this.state.capture();
    }

    @Override // p477jc.cameralibrary.state.State
    public void record(Surface surface, float f) {
        this.state.record(surface, f);
    }

    @Override // p477jc.cameralibrary.state.State
    public void stopRecord(boolean z, long j) {
        this.state.stopRecord(z, j);
    }

    @Override // p477jc.cameralibrary.state.State
    public void cancle(SurfaceHolder surfaceHolder, float f) {
        this.state.cancle(surfaceHolder, f);
    }

    @Override // p477jc.cameralibrary.state.State
    public void confirm() {
        this.state.confirm();
    }

    @Override // p477jc.cameralibrary.state.State
    public void zoom(float f, int i) {
        this.state.zoom(f, i);
    }

    @Override // p477jc.cameralibrary.state.State
    public void flash(String str) {
        this.state.flash(str);
    }

    public State getState() {
        return this.state;
    }
}
