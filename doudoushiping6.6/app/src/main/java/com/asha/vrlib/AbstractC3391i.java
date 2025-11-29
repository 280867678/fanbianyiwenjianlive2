package com.asha.vrlib;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.view.View;
import com.google.android.apps.muzei.render.GLTextureView;

/* renamed from: com.asha.vrlib.i */
/* loaded from: classes2.dex */
public abstract class AbstractC3391i {
    /* renamed from: a */
    public abstract View mo60666a();

    /* renamed from: a */
    public abstract void mo60665a(Context context);

    /* renamed from: a */
    public abstract void mo60664a(GLSurfaceView.Renderer renderer);

    /* renamed from: b */
    public abstract void mo60663b();

    /* renamed from: c */
    public abstract void mo60662c();

    /* renamed from: a */
    public static AbstractC3391i m60668a(GLSurfaceView gLSurfaceView) {
        return new C3393a(gLSurfaceView);
    }

    /* renamed from: a */
    public static AbstractC3391i m60667a(GLTextureView gLTextureView) {
        return new C3394b(gLTextureView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.asha.vrlib.i$b */
    /* loaded from: classes2.dex */
    public static class C3394b extends AbstractC3391i {

        /* renamed from: a */
        GLTextureView f10100a;

        public C3394b(GLTextureView gLTextureView) {
            this.f10100a = gLTextureView;
        }

        @Override // com.asha.vrlib.AbstractC3391i
        /* renamed from: a */
        public View mo60666a() {
            return this.f10100a;
        }

        @Override // com.asha.vrlib.AbstractC3391i
        /* renamed from: a */
        public void mo60664a(GLSurfaceView.Renderer renderer) {
            this.f10100a.setRenderer(renderer);
        }

        @Override // com.asha.vrlib.AbstractC3391i
        /* renamed from: a */
        public void mo60665a(Context context) {
            this.f10100a.setEGLContextClientVersion(2);
            this.f10100a.setPreserveEGLContextOnPause(true);
        }

        @Override // com.asha.vrlib.AbstractC3391i
        /* renamed from: b */
        public void mo60663b() {
            this.f10100a.m51205c();
        }

        @Override // com.asha.vrlib.AbstractC3391i
        /* renamed from: c */
        public void mo60662c() {
            this.f10100a.m51207b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.asha.vrlib.i$a */
    /* loaded from: classes2.dex */
    public static class C3393a extends AbstractC3391i {

        /* renamed from: a */
        GLSurfaceView f10099a;

        private C3393a(GLSurfaceView gLSurfaceView) {
            this.f10099a = gLSurfaceView;
        }

        @Override // com.asha.vrlib.AbstractC3391i
        /* renamed from: a */
        public View mo60666a() {
            return this.f10099a;
        }

        @Override // com.asha.vrlib.AbstractC3391i
        /* renamed from: a */
        public void mo60664a(GLSurfaceView.Renderer renderer) {
            this.f10099a.setRenderer(renderer);
        }

        @Override // com.asha.vrlib.AbstractC3391i
        /* renamed from: a */
        public void mo60665a(Context context) {
            this.f10099a.setEGLContextClientVersion(2);
            this.f10099a.setPreserveEGLContextOnPause(true);
        }

        @Override // com.asha.vrlib.AbstractC3391i
        /* renamed from: b */
        public void mo60663b() {
            this.f10099a.onResume();
        }

        @Override // com.asha.vrlib.AbstractC3391i
        /* renamed from: c */
        public void mo60662c() {
            this.f10099a.onPause();
        }
    }
}
