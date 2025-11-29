package com.cjt2325.cameralibrary.p262b;

import android.content.Context;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.cjt2325.cameralibrary.CameraInterface;
import com.cjt2325.cameralibrary.p264d.CameraView;

/* renamed from: com.cjt2325.cameralibrary.b.c */
/* loaded from: classes.dex */
public class CameraMachine implements State {

    /* renamed from: a */
    private Context f14534a;

    /* renamed from: c */
    private CameraView f14536c;

    /* renamed from: d */
    private State f14537d = new PreviewState(this);

    /* renamed from: e */
    private State f14538e = new BorrowPictureState(this);

    /* renamed from: f */
    private State f14539f = new BorrowVideoState(this);

    /* renamed from: b */
    private State f14535b = this.f14537d;

    public CameraMachine(Context context, CameraView aVar, CameraInterface.AbstractC2934a aVar2) {
        this.f14534a = context;
        this.f14536c = aVar;
    }

    /* renamed from: c */
    public CameraView m10305c() {
        return this.f14536c;
    }

    /* renamed from: d */
    public Context m10304d() {
        return this.f14534a;
    }

    /* renamed from: a */
    public void m10306a(State eVar) {
        this.f14535b = eVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public State m10303e() {
        return this.f14538e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public State m10302f() {
        return this.f14539f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public State m10301g() {
        return this.f14537d;
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10293a(SurfaceHolder surfaceHolder, float f) {
        this.f14535b.mo10293a(surfaceHolder, f);
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10296a(float f, float f2, CameraInterface.AbstractC2936c cVar) {
        this.f14535b.mo10296a(f, f2, cVar);
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: b */
    public void mo10289b(SurfaceHolder surfaceHolder, float f) {
        this.f14535b.mo10289b(surfaceHolder, f);
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10297a() {
        this.f14535b.mo10297a();
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10294a(Surface surface, float f) {
        this.f14535b.mo10294a(surface, f);
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10291a(boolean z, long j) {
        this.f14535b.mo10291a(z, j);
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: c */
    public void mo10288c(SurfaceHolder surfaceHolder, float f) {
        this.f14535b.mo10288c(surfaceHolder, f);
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: b */
    public void mo10290b() {
        this.f14535b.mo10290b();
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10295a(float f, int i) {
        this.f14535b.mo10295a(f, i);
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10292a(String str) {
        this.f14535b.mo10292a(str);
    }
}
