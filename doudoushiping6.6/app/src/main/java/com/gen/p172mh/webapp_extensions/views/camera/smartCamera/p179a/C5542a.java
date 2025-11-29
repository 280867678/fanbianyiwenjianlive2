package com.gen.p172mh.webapp_extensions.views.camera.smartCamera.p179a;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.support.p019v4.util.SparseArrayCompat;
import android.view.SurfaceHolder;
import com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a;
import com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5550b;
import com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5553d;
import com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AspectRatio;
import com.gen.p172mh.webapp_extensions.views.camera.smartCamera.C5555e;
import com.gen.p172mh.webapp_extensions.views.camera.smartCamera.C5556f;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.a.a */
/* loaded from: classes4.dex */
public class C5542a extends AbstractC5540a {

    /* renamed from: d */
    private static final SparseArrayCompat<String> f16123d = new SparseArrayCompat<>();

    /* renamed from: c */
    Camera f16124c;

    /* renamed from: e */
    private int f16125e;

    /* renamed from: g */
    private Camera.Parameters f16127g;

    /* renamed from: k */
    private AspectRatio f16131k;

    /* renamed from: l */
    private boolean f16132l;

    /* renamed from: m */
    private boolean f16133m;

    /* renamed from: n */
    private int f16134n;

    /* renamed from: o */
    private int f16135o;

    /* renamed from: p */
    private int f16136p;

    /* renamed from: f */
    private final AtomicBoolean f16126f = new AtomicBoolean(false);

    /* renamed from: h */
    private final Camera.CameraInfo f16128h = new Camera.CameraInfo();

    /* renamed from: i */
    private final C5556f f16129i = new C5556f();

    /* renamed from: j */
    private final C5556f f16130j = new C5556f();

    /* renamed from: f */
    private boolean m51930f(int i) {
        return i == 90 || i == 270;
    }

    static {
        f16123d.put(0, "off");
        f16123d.put(1, "on");
        f16123d.put(2, "torch");
        f16123d.put(3, "auto");
        f16123d.put(4, "red-eye");
    }

    public C5542a(AbstractC5540a.AbstractC5541a aVar, AbstractC5553d dVar) {
        super(aVar, dVar);
        dVar.m51905a(new AbstractC5553d.AbstractC5554a() { // from class: com.gen.mh.webapp_extensions.views.camera.smartCamera.a.a.1
            @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5553d.AbstractC5554a
            /* renamed from: a */
            public void mo51897a() {
                if (C5542a.this.f16124c != null) {
                    try {
                        C5542a.this.m51924k();
                        C5542a.this.m51922m();
                    } catch (RuntimeException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a
    /* renamed from: b */
    public boolean mo51941b() {
        m51921n();
        m51920o();
        if (this.f16122b.mo51903c()) {
            m51924k();
        }
        this.f16132l = true;
        this.f16124c.startPreview();
        return true;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a
    /* renamed from: c */
    public void mo51937c() {
        Camera camera = this.f16124c;
        if (camera != null) {
            camera.stopPreview();
        }
        this.f16132l = false;
        m51918q();
    }

    @SuppressLint({"NewApi"})
    /* renamed from: k */
    public void m51924k() throws RuntimeException {
        try {
            if (this.f16122b.mo51904b() == SurfaceHolder.class) {
                this.f16124c.setPreviewDisplay(this.f16122b.mo51901e());
            } else {
                this.f16124c.setPreviewTexture((SurfaceTexture) this.f16122b.mo51900f());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a
    /* renamed from: d */
    public boolean mo51935d() {
        return this.f16124c != null;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a
    /* renamed from: a */
    public void mo51948a(int i) {
        if (this.f16134n != i) {
            this.f16134n = i;
            if (mo51935d()) {
                mo51937c();
                mo51941b();
            }
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a
    /* renamed from: e */
    public int mo51933e() {
        return this.f16134n;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a
    /* renamed from: f */
    public Set<AspectRatio> mo51931f() {
        C5556f fVar = this.f16129i;
        for (AspectRatio aspectRatio : fVar.m51893a()) {
            if (this.f16130j.m51889b(aspectRatio) == null) {
                fVar.m51892a(aspectRatio);
            }
        }
        return fVar.m51893a();
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a
    /* renamed from: a */
    public boolean mo51947a(AspectRatio aspectRatio) {
        if (this.f16131k == null || !mo51935d()) {
            this.f16131k = aspectRatio;
            return true;
        } else if (this.f16131k.equals(aspectRatio)) {
            return false;
        } else {
            if (this.f16129i.m51889b(aspectRatio) != null) {
                this.f16131k = aspectRatio;
                m51922m();
                return true;
            }
            throw new UnsupportedOperationException(aspectRatio + " is not supported");
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a
    /* renamed from: g */
    public AspectRatio mo51929g() {
        return this.f16131k;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a
    /* renamed from: a */
    public void mo51944a(boolean z) {
        if (this.f16133m != z && m51938b(z)) {
            this.f16124c.setParameters(this.f16127g);
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a
    /* renamed from: h */
    public boolean mo51927h() {
        if (!mo51935d()) {
            return this.f16133m;
        }
        String focusMode = this.f16127g.getFocusMode();
        return focusMode != null && focusMode.contains("continuous");
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a
    /* renamed from: b */
    public void mo51940b(int i) {
        if (i != this.f16135o && m51928g(i)) {
            this.f16124c.setParameters(this.f16127g);
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a
    /* renamed from: i */
    public int mo51926i() {
        return this.f16135o;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a
    /* renamed from: j */
    public void mo51925j() {
        if (!mo51935d()) {
            throw new IllegalStateException("Camera is not ready. Call start() before takePicture().");
        } else if (mo51927h()) {
            this.f16124c.cancelAutoFocus();
            this.f16124c.autoFocus(new Camera.AutoFocusCallback() { // from class: com.gen.mh.webapp_extensions.views.camera.smartCamera.a.a.2
                @Override // android.hardware.Camera.AutoFocusCallback
                public void onAutoFocus(boolean z, Camera camera) {
                    C5542a.this.m51923l();
                }
            });
        } else {
            m51923l();
        }
    }

    /* renamed from: l */
    void m51923l() {
        if (!this.f16126f.getAndSet(true)) {
            this.f16124c.takePicture(null, null, null, new Camera.PictureCallback() { // from class: com.gen.mh.webapp_extensions.views.camera.smartCamera.a.a.3
                @Override // android.hardware.Camera.PictureCallback
                public void onPictureTaken(byte[] bArr, Camera camera) {
                    C5542a.this.f16126f.set(false);
                    C5542a.this.f16121a.mo51943a(bArr);
                    camera.cancelAutoFocus();
                    camera.startPreview();
                }
            });
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a
    /* renamed from: c */
    public void mo51936c(int i) {
        if (this.f16136p != i) {
            this.f16136p = i;
            if (mo51935d()) {
                this.f16127g.setRotation(m51932e(i));
                this.f16124c.setParameters(this.f16127g);
                this.f16124c.setDisplayOrientation(m51934d(i));
            }
        }
    }

    /* renamed from: n */
    private void m51921n() {
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i = 0; i < numberOfCameras; i++) {
            Camera.getCameraInfo(i, this.f16128h);
            if (this.f16128h.facing == this.f16134n) {
                this.f16125e = i;
                return;
            }
        }
        this.f16125e = -1;
    }

    /* renamed from: o */
    private void m51920o() {
        if (this.f16124c != null) {
            m51918q();
        }
        this.f16124c = Camera.open(this.f16125e);
        this.f16127g = this.f16124c.getParameters();
        this.f16129i.m51890b();
        for (Camera.Size size : this.f16127g.getSupportedPreviewSizes()) {
            this.f16129i.m51891a(new C5555e(size.width, size.height));
        }
        this.f16130j.m51890b();
        for (Camera.Size size2 : this.f16127g.getSupportedPictureSizes()) {
            this.f16130j.m51891a(new C5555e(size2.width, size2.height));
        }
        if (this.f16131k == null) {
            this.f16131k = AbstractC5550b.f16145a;
        }
        m51922m();
        this.f16124c.setDisplayOrientation(m51934d(this.f16136p));
        this.f16121a.mo51949a();
    }

    /* renamed from: p */
    private AspectRatio m51919p() {
        Iterator<AspectRatio> it2 = this.f16129i.m51893a().iterator();
        AspectRatio aspectRatio = null;
        while (it2.hasNext()) {
            aspectRatio = it2.next();
            if (aspectRatio.equals(AbstractC5550b.f16145a)) {
                break;
            }
        }
        return aspectRatio;
    }

    /* renamed from: m */
    void m51922m() {
        SortedSet<C5555e> b = this.f16129i.m51889b(this.f16131k);
        if (b == null) {
            this.f16131k = m51919p();
            b = this.f16129i.m51889b(this.f16131k);
        }
        C5555e a = m51945a(b);
        C5555e last = this.f16130j.m51889b(this.f16131k).last();
        if (this.f16132l) {
            this.f16124c.stopPreview();
        }
        this.f16127g.setPreviewSize(a.m51896a(), a.m51894b());
        this.f16127g.setPictureSize(last.m51896a(), last.m51894b());
        this.f16127g.setRotation(m51932e(this.f16136p));
        m51938b(this.f16133m);
        m51928g(this.f16135o);
        this.f16124c.setParameters(this.f16127g);
        if (this.f16132l) {
            this.f16124c.startPreview();
        }
    }

    /* renamed from: a */
    private C5555e m51945a(SortedSet<C5555e> sortedSet) {
        if (!this.f16122b.mo51903c()) {
            return sortedSet.first();
        }
        int g = this.f16122b.m51899g();
        int h = this.f16122b.m51898h();
        if (m51930f(this.f16136p)) {
            h = g;
            g = h;
        }
        C5555e eVar = null;
        Iterator<C5555e> it2 = sortedSet.iterator();
        while (it2.hasNext()) {
            eVar = it2.next();
            if (g <= eVar.m51896a() && h <= eVar.m51894b()) {
                break;
            }
        }
        return eVar;
    }

    /* renamed from: q */
    private void m51918q() {
        Camera camera = this.f16124c;
        if (camera != null) {
            camera.release();
            this.f16124c = null;
            this.f16121a.mo51942b();
        }
    }

    /* renamed from: d */
    private int m51934d(int i) {
        if (this.f16128h.facing == 1) {
            return (360 - ((this.f16128h.orientation + i) % 360)) % 360;
        }
        return ((this.f16128h.orientation - i) + 360) % 360;
    }

    /* renamed from: e */
    private int m51932e(int i) {
        if (this.f16128h.facing == 1) {
            return (this.f16128h.orientation + i) % 360;
        }
        return ((this.f16128h.orientation + i) + (m51930f(i) ? 180 : 0)) % 360;
    }

    /* renamed from: b */
    private boolean m51938b(boolean z) {
        this.f16133m = z;
        if (!mo51935d()) {
            return false;
        }
        List<String> supportedFocusModes = this.f16127g.getSupportedFocusModes();
        if (z && supportedFocusModes.contains("continuous-picture")) {
            this.f16127g.setFocusMode("continuous-picture");
            return true;
        } else if (supportedFocusModes.contains("fixed")) {
            this.f16127g.setFocusMode("fixed");
            return true;
        } else if (supportedFocusModes.contains("infinity")) {
            this.f16127g.setFocusMode("infinity");
            return true;
        } else {
            this.f16127g.setFocusMode(supportedFocusModes.get(0));
            return true;
        }
    }

    /* renamed from: g */
    private boolean m51928g(int i) {
        if (mo51935d()) {
            List<String> supportedFlashModes = this.f16127g.getSupportedFlashModes();
            String str = f16123d.get(i);
            if (supportedFlashModes == null || !supportedFlashModes.contains(str)) {
                String str2 = f16123d.get(this.f16135o);
                if (supportedFlashModes != null && supportedFlashModes.contains(str2)) {
                    return false;
                }
                this.f16127g.setFlashMode("off");
                this.f16135o = 0;
                return true;
            }
            this.f16127g.setFlashMode(str);
            this.f16135o = i;
            return true;
        }
        this.f16135o = i;
        return false;
    }
}
