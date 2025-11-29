package com.cjt2325.cameralibrary.p262b;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.cjt2325.cameralibrary.CameraInterface;
import com.cjt2325.cameralibrary.p263c.LogUtil;

/* renamed from: com.cjt2325.cameralibrary.b.a */
/* loaded from: classes.dex */
public class BorrowPictureState implements State {

    /* renamed from: a */
    private final String f14530a = "BorrowPictureState";

    /* renamed from: b */
    private CameraMachine f14531b;

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10297a() {
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10296a(float f, float f2, CameraInterface.AbstractC2936c cVar) {
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10294a(Surface surface, float f) {
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10292a(String str) {
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10291a(boolean z, long j) {
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: b */
    public void mo10289b(SurfaceHolder surfaceHolder, float f) {
    }

    public BorrowPictureState(CameraMachine cVar) {
        this.f14531b = cVar;
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10293a(SurfaceHolder surfaceHolder, float f) {
        CameraInterface.m10364a().m10343b(surfaceHolder, f);
        CameraMachine cVar = this.f14531b;
        cVar.m10306a(cVar.m10301g());
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: c */
    public void mo10288c(SurfaceHolder surfaceHolder, float f) {
        CameraInterface.m10364a().m10343b(surfaceHolder, f);
        this.f14531b.m10305c().mo10267a(1);
        CameraMachine cVar = this.f14531b;
        cVar.m10306a(cVar.m10301g());
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: b */
    public void mo10290b() {
        this.f14531b.m10305c().mo10264b(1);
        CameraMachine cVar = this.f14531b;
        cVar.m10306a(cVar.m10301g());
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10295a(float f, int i) {
        LogUtil.m10271a("BorrowPictureState", "zoom");
    }
}
