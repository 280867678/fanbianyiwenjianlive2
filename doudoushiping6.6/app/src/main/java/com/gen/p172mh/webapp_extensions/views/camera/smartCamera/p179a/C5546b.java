package com.gen.p172mh.webapp_extensions.views.camera.smartCamera.p179a;

import android.content.Context;
import android.support.p019v4.view.ViewCompat;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5553d;

/* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.a.b */
/* loaded from: classes4.dex */
public class C5546b extends AbstractC5553d {

    /* renamed from: a */
    final SurfaceView f16140a;

    public C5546b(Context context, ViewGroup viewGroup) {
        this.f16140a = (SurfaceView) View.inflate(context, C5201R.C5205layout.web_sdk_surface_view, viewGroup).findViewById(C5201R.C5204id.surface_view);
        SurfaceHolder holder = this.f16140a.getHolder();
        holder.setType(3);
        holder.addCallback(new SurfaceHolder.Callback() { // from class: com.gen.mh.webapp_extensions.views.camera.smartCamera.a.b.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                C5546b.this.m51906a(i2, i3);
                if (!ViewCompat.isInLayout(C5546b.this.f16140a)) {
                    C5546b.this.m51902d();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                C5546b.this.m51906a(0, 0);
            }
        });
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5553d
    /* renamed from: e */
    public SurfaceHolder mo51901e() {
        return this.f16140a.getHolder();
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5553d
    /* renamed from: a */
    public View mo51907a() {
        return this.f16140a;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5553d
    /* renamed from: b */
    public Class mo51904b() {
        return SurfaceHolder.class;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5553d
    /* renamed from: c */
    public boolean mo51903c() {
        return (m51899g() == 0 || m51898h() == 0) ? false : true;
    }
}
