package defpackage;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.gen.mh.webapp_extensions.R$id;
import com.gen.mh.webapp_extensions.R$layout;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.e;

@TargetApi(14)
/* renamed from: g9  reason: default package */
/* loaded from: classes.dex */
public class g9 extends e {
    private final TextureView d;
    private int e;

    /* renamed from: g9$a */
    /* loaded from: classes.dex */
    class a implements TextureView.SurfaceTextureListener {
        a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            g9.this.a(i, i2);
            g9.this.j();
            g9.this.d();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            g9.this.a(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            g9.this.a(i, i2);
            g9.this.j();
            g9.this.d();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    public g9(Context context, ViewGroup viewGroup) {
        this.d = (TextureView) View.inflate(context, R$layout.web_sdk_texture_view, viewGroup).findViewById(R$id.texture_view);
        this.d.setSurfaceTextureListener(new a());
    }

    @Override // com.gen.mh.webapp_extensions.views.camera.smartCamera.e
    public View a() {
        return this.d;
    }

    @Override // com.gen.mh.webapp_extensions.views.camera.smartCamera.e
    public Class b() {
        return SurfaceTexture.class;
    }

    @Override // com.gen.mh.webapp_extensions.views.camera.smartCamera.e
    public boolean c() {
        return this.d.getSurfaceTexture() != null;
    }

    /* renamed from: i */
    public SurfaceTexture f() {
        return this.d.getSurfaceTexture();
    }

    void j() {
        Matrix matrix = new Matrix();
        int i = this.e;
        if (i % 180 == 90) {
            float g = g();
            float h = h();
            matrix.setPolyToPoly(new float[]{0.0f, 0.0f, g, 0.0f, 0.0f, h, g, h}, 0, this.e == 90 ? new float[]{0.0f, h, 0.0f, 0.0f, g, h, g, 0.0f} : new float[]{g, 0.0f, g, h, 0.0f, 0.0f, 0.0f, h}, 0, 4);
        } else if (i == 180) {
            matrix.postRotate(180.0f, g() / 2, h() / 2);
        }
        this.d.setTransform(matrix);
    }
}
