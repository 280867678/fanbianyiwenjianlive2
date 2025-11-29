package com.cjt2325.cameralibrary.p262b;

import android.graphics.Bitmap;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.cjt2325.cameralibrary.CameraInterface;
import com.cjt2325.cameralibrary.p263c.LogUtil;

/* renamed from: com.cjt2325.cameralibrary.b.d */
/* loaded from: classes.dex */
class PreviewState implements State {

    /* renamed from: a */
    private CameraMachine f14540a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PreviewState(CameraMachine cVar) {
        this.f14540a = cVar;
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10293a(SurfaceHolder surfaceHolder, float f) {
        CameraInterface.m10364a().m10343b(surfaceHolder, f);
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10296a(float f, float f2, CameraInterface.AbstractC2936c cVar) {
        LogUtil.m10272a("preview state foucs");
        if (this.f14540a.m10305c().mo10268a(f, f2)) {
            CameraInterface.m10364a().m10358a(this.f14540a.m10304d(), f, f2, cVar);
        }
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: b */
    public void mo10289b(SurfaceHolder surfaceHolder, float f) {
        CameraInterface.m10364a().m10356a(surfaceHolder, f);
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10297a() {
        CameraInterface.m10364a().m10353a(new CameraInterface.AbstractC2938e() { // from class: com.cjt2325.cameralibrary.b.d.1
            @Override // com.cjt2325.cameralibrary.CameraInterface.AbstractC2938e
            /* renamed from: a */
            public void mo10299a(Bitmap bitmap, boolean z) {
                PreviewState.this.f14540a.m10305c().mo10265a(bitmap, z);
                PreviewState.this.f14540a.m10306a(PreviewState.this.f14540a.m10303e());
                LogUtil.m10272a("capture");
            }
        });
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10294a(Surface surface, float f) {
        CameraInterface.m10364a().m10357a(surface, f, (CameraInterface.AbstractC2935b) null);
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10291a(final boolean z, long j) {
        CameraInterface.m10364a().m10347a(z, new CameraInterface.AbstractC2937d() { // from class: com.cjt2325.cameralibrary.b.d.2
            @Override // com.cjt2325.cameralibrary.CameraInterface.AbstractC2937d
            /* renamed from: a */
            public void mo10298a(String str, Bitmap bitmap) {
                if (z) {
                    PreviewState.this.f14540a.m10305c().mo10267a(3);
                    return;
                }
                PreviewState.this.f14540a.m10305c().mo10266a(bitmap, str);
                PreviewState.this.f14540a.m10306a(PreviewState.this.f14540a.m10302f());
            }
        });
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: c */
    public void mo10288c(SurfaceHolder surfaceHolder, float f) {
        LogUtil.m10272a("浏览状态下,没有 cancle 事件");
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: b */
    public void mo10290b() {
        LogUtil.m10272a("浏览状态下,没有 confirm 事件");
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10295a(float f, int i) {
        LogUtil.m10271a(com.tencent.qcloud.tim.uikit.component.video.state.PreviewState.TAG, "zoom");
        CameraInterface.m10364a().m10362a(f, i);
    }

    @Override // com.cjt2325.cameralibrary.p262b.State
    /* renamed from: a */
    public void mo10292a(String str) {
        CameraInterface.m10364a().m10341b(str);
    }
}
