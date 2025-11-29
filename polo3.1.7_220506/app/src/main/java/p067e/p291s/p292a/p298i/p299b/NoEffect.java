package p067e.p291s.p292a.p298i.p299b;

import android.opengl.GLSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* renamed from: e.s.a.i.b.a */
/* loaded from: classes2.dex */
public class NoEffect implements GSYVideoGLView.AbstractC1838c {
    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.AbstractC1838c
    /* renamed from: a */
    public String mo4613a(GLSurfaceView gLSurfaceView) {
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
    }
}
