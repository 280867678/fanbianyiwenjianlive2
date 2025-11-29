package com.gen.p172mh.webapp_extensions.views.camera.smartCamera.p179a;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5553d;

@TargetApi(14)
/* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.a.c */
/* loaded from: classes4.dex */
public class C5548c extends AbstractC5553d {

    /* renamed from: a */
    private final TextureView f16142a;

    /* renamed from: b */
    private int f16143b;

    public C5548c(Context context, ViewGroup viewGroup) {
        this.f16142a = (TextureView) View.inflate(context, C5201R.C5205layout.web_sdk_texture_view, viewGroup).findViewById(C5201R.C5204id.texture_view);
        this.f16142a.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.gen.mh.webapp_extensions.views.camera.smartCamera.a.c.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                C5548c.this.m51906a(i, i2);
                C5548c.this.m51913j();
                C5548c.this.m51902d();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                C5548c.this.m51906a(i, i2);
                C5548c.this.m51913j();
                C5548c.this.m51902d();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                C5548c.this.m51906a(0, 0);
                return true;
            }
        });
    }

    /* renamed from: i */
    public SurfaceTexture mo51900f() {
        return this.f16142a.getSurfaceTexture();
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5553d
    /* renamed from: a */
    public View mo51907a() {
        return this.f16142a;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5553d
    /* renamed from: b */
    public Class mo51904b() {
        return SurfaceTexture.class;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5553d
    /* renamed from: c */
    public boolean mo51903c() {
        return this.f16142a.getSurfaceTexture() != null;
    }

    /* renamed from: j */
    void m51913j() {
        Matrix matrix = new Matrix();
        int i = this.f16143b;
        if (i % 180 == 90) {
            float g = m51899g();
            float h = m51898h();
            matrix.setPolyToPoly(new float[]{0.0f, 0.0f, g, 0.0f, 0.0f, h, g, h}, 0, this.f16143b == 90 ? new float[]{0.0f, h, 0.0f, 0.0f, g, h, g, 0.0f} : new float[]{g, 0.0f, g, h, 0.0f, 0.0f, 0.0f, h}, 0, 4);
        } else if (i == 180) {
            matrix.postRotate(180.0f, m51899g() / 2, m51898h() / 2);
        }
        this.f16142a.setTransform(matrix);
    }
}
