package com.asha.vrlib;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import com.asha.vrlib.common.C3322a;
import com.asha.vrlib.common.C3323b;
import com.asha.vrlib.common.C3324c;
import com.asha.vrlib.p102d.p103a.C3332b;
import com.asha.vrlib.p102d.p105c.C3366h;
import com.asha.vrlib.plugins.AbstractC3429a;
import com.asha.vrlib.plugins.AbstractC3430b;
import com.asha.vrlib.plugins.C3431c;
import com.asha.vrlib.plugins.C3448i;
import java.util.List;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* renamed from: com.asha.vrlib.e */
/* loaded from: classes2.dex */
public class C3374e implements GLSurfaceView.Renderer {

    /* renamed from: a */
    private static final String f10034a = "MD360Renderer";

    /* renamed from: b */
    private C3332b f10035b;

    /* renamed from: c */
    private C3366h f10036c;

    /* renamed from: d */
    private C3448i f10037d;

    /* renamed from: e */
    private AbstractC3429a f10038e;

    /* renamed from: f */
    private C3324c f10039f;

    /* renamed from: g */
    private C3322a f10040g;

    /* renamed from: h */
    private int f10041h;

    /* renamed from: i */
    private int f10042i;

    /* renamed from: j */
    private final Context f10043j;

    private C3374e(C3376a aVar) {
        this.f10040g = new C3322a();
        this.f10043j = aVar.f10044a;
        this.f10035b = aVar.f10045b;
        this.f10036c = aVar.f10046c;
        this.f10037d = aVar.f10048e;
        this.f10039f = aVar.f10047d;
        this.f10038e = new C3431c(this.f10035b);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glEnable(2884);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        this.f10041h = i;
        this.f10042i = i2;
        this.f10039f.m60875a();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        this.f10039f.m60875a();
        GLES20.glClear(16640);
        C3323b.m60876a("MD360Renderer onDrawFrame begin. ");
        int e = this.f10035b.mo60834e();
        int i = (int) ((this.f10041h * 1.0f) / e);
        int i2 = this.f10042i;
        this.f10038e.m60473b(this.f10043j);
        this.f10038e.mo60469a(this.f10041h, this.f10042i, e);
        List<C3285b> f = this.f10036c.m60776f();
        AbstractC3430b e2 = this.f10036c.m60777e();
        if (e2 != null) {
            e2.m60472a(this.f10043j);
            e2.mo60446a(this.f10041h, this.f10042i);
        }
        for (AbstractC3430b bVar : this.f10037d.m60427a()) {
            bVar.m60472a(this.f10043j);
            bVar.mo60446a(this.f10041h, this.f10042i);
        }
        for (int i3 = 0; i3 < e && i3 < f.size(); i3++) {
            C3285b bVar2 = f.get(i3);
            int i4 = i * i3;
            GLES20.glViewport(i4, 0, i, i2);
            GLES20.glEnable(3089);
            GLES20.glScissor(i4, 0, i, i2);
            if (e2 != null) {
                e2.mo60433a(i3, i, i2, bVar2);
            }
            for (AbstractC3430b bVar3 : this.f10037d.m60427a()) {
                bVar3.mo60433a(i3, i, i2, bVar2);
            }
            GLES20.glDisable(3089);
        }
        this.f10038e.mo60466b(this.f10041h, this.f10042i, e);
        C3323b.m60876a("MD360Renderer onDrawFrame end. ");
    }

    /* renamed from: a */
    public static C3376a m60766a(Context context) {
        C3376a aVar = new C3376a();
        aVar.f10044a = context;
        return aVar;
    }

    /* renamed from: com.asha.vrlib.e$a */
    /* loaded from: classes2.dex */
    public static class C3376a {

        /* renamed from: a */
        private Context f10044a;

        /* renamed from: b */
        private C3332b f10045b;

        /* renamed from: c */
        private C3366h f10046c;

        /* renamed from: d */
        private C3324c f10047d;

        /* renamed from: e */
        private C3448i f10048e;

        private C3376a() {
        }

        /* renamed from: a */
        public C3374e m60765a() {
            return new C3374e(this);
        }

        /* renamed from: a */
        public C3376a m60763a(C3324c cVar) {
            this.f10047d = cVar;
            return this;
        }

        /* renamed from: a */
        public C3376a m60757a(C3448i iVar) {
            this.f10048e = iVar;
            return this;
        }

        /* renamed from: a */
        public C3376a m60762a(C3332b bVar) {
            this.f10045b = bVar;
            return this;
        }

        /* renamed from: a */
        public C3376a m60761a(C3366h hVar) {
            this.f10046c = hVar;
            return this;
        }
    }
}
