package com.cjt2325.cameralibrary.p262b;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.cjt2325.cameralibrary.CameraInterface;
import com.cjt2325.cameralibrary.p263c.LogUtil;

/* renamed from: com.cjt2325.cameralibrary.b.b */
/* loaded from: classes.dex */
public class BorrowVideoState implements State {

    /* renamed from: a */
    private final String f14532a = "BorrowVideoState";

    /* renamed from: b */
    private CameraMachine f14533b;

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

    public BorrowVideoState(CameraMachine cVar) {
        this.f14533b = cVar;
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10293a(SurfaceHolder surfaceHolder, float f) {
        CameraInterface.m10364a().m10343b(surfaceHolder, f);
        CameraMachine cVar = this.f14533b;
        cVar.m10306a(cVar.m10301g());
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: c */
    public void mo10288c(SurfaceHolder surfaceHolder, float f) {
        this.f14533b.m10305c().mo10267a(2);
        CameraMachine cVar = this.f14533b;
        cVar.m10306a(cVar.m10301g());
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: b */
    public void mo10290b() {
        this.f14533b.m10305c().mo10264b(2);
        CameraMachine cVar = this.f14533b;
        cVar.m10306a(cVar.m10301g());
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10295a(float f, int i) {
        LogUtil.m10271a("BorrowVideoState", "zoom");
    }
}
