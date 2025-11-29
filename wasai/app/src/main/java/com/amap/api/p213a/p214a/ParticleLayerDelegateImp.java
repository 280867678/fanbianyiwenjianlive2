package com.amap.api.p213a.p214a;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Build;
import android.os.RemoteException;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.particle.ColorGenerate;
import com.amap.api.maps.model.particle.ParticleEmissionModule;
import com.amap.api.maps.model.particle.ParticleOverLifeModule;
import com.amap.api.maps.model.particle.ParticleOverlayOptions;
import com.amap.api.maps.model.particle.ParticleShapeModule;
import com.amap.api.maps.model.particle.VelocityGenerate;
import com.autonavi.amap.mapcore.AMapNativeParticleSystem;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.a.a.cs */
/* loaded from: classes.dex */
public class ParticleLayerDelegateImp implements IParticleLatyer {

    /* renamed from: e */
    private GlShaderManager f8993e;

    /* renamed from: f */
    private GlOverlayLayer f8994f;

    /* renamed from: i */
    private String f8997i;

    /* renamed from: j */
    private BitmapDescriptor f8998j;

    /* renamed from: d */
    private long f8992d = 0;

    /* renamed from: g */
    private boolean f8995g = true;

    /* renamed from: h */
    private float f8996h = 1.0f;

    /* renamed from: k */
    private boolean f8999k = false;

    /* renamed from: l */
    private List<OverlayTextureItem> f9000l = new ArrayList();

    /* renamed from: m */
    private int f9001m = 0;

    /* renamed from: n */
    private ParticleOverlayOptions f9002n = new ParticleOverlayOptions();

    /* renamed from: o */
    private boolean f9003o = false;

    /* renamed from: a */
    float f8989a = 1.0f;

    /* renamed from: b */
    int f8990b = 0;

    /* renamed from: c */
    int f8991c = 0;

    /* renamed from: p */
    private float f9004p = -1.0f;

    /* renamed from: q */
    private float f9005q = -1.0f;

    /* renamed from: r */
    private float[] f9006r = new float[16];

    /* renamed from: s */
    private float[] f9007s = new float[16];

    /* renamed from: t */
    private float[] f9008t = new float[16];

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    public boolean mo15766a() {
        return false;
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: c */
    public boolean mo15752c() {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay) throws RemoteException {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public int hashCodeRemote() throws RemoteException {
        return 0;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isAboveMaskLayer() {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void remove() throws RemoteException {
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setAboveMaskLayer(boolean z) {
    }

    public ParticleLayerDelegateImp(GlOverlayLayer lkVar) {
        this.f8994f = lkVar;
    }

    /* renamed from: a */
    public void m15830a(ParticleOverlayOptions particleOverlayOptions) {
        synchronized (this) {
            if (particleOverlayOptions != null) {
                m15834a(particleOverlayOptions.getIcon());
                this.f9002n.setMaxParticles(particleOverlayOptions.getMaxParticles());
                this.f9002n.setLoop(particleOverlayOptions.isLoop());
                this.f9002n.setDuration(particleOverlayOptions.getDuration());
                this.f9002n.setParticleLifeTime(particleOverlayOptions.getParticleLifeTime());
                this.f9002n.setParticleEmissionModule(particleOverlayOptions.getParticleEmissionModule());
                this.f9002n.setParticleShapeModule(particleOverlayOptions.getParticleShapeModule());
                this.f9002n.setParticleStartSpeed(particleOverlayOptions.getParticleStartSpeed());
                this.f9002n.setParticleStartColor(particleOverlayOptions.getParticleStartColor());
                this.f9002n.setParticleOverLifeModule(particleOverlayOptions.getParticleOverLifeModule());
                this.f9002n.setStartParticleSize(particleOverlayOptions.getStartParticleW(), particleOverlayOptions.getstartParticleH());
                this.f9002n.zIndex(particleOverlayOptions.getZIndex());
                this.f8996h = this.f9002n.getZIndex();
                this.f9002n.setVisible(particleOverlayOptions.isVisibile());
                this.f8995g = this.f9002n.isVisibile();
                this.f9003o = true;
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() throws RemoteException {
        if (this.f8997i == null) {
            this.f8997i = this.f8994f.m13975a("Particle");
        }
        return this.f8997i;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) throws RemoteException {
        this.f8996h = f;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() throws RemoteException {
        return this.f8996h;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) throws RemoteException {
        this.f8995g = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isVisible() throws RemoteException {
        return this.f8995g;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void destroy() {
        Bitmap bitmap;
        List<OverlayTextureItem> list = this.f9000l;
        if (list != null && list.size() > 0) {
            for (int i = 0; i < this.f9000l.size(); i++) {
                OverlayTextureItem dVar = this.f9000l.get(i);
                if (dVar != null) {
                    GlOverlayLayer lkVar = this.f8994f;
                    if (lkVar != null) {
                        lkVar.m13986a(dVar);
                    }
                    if (this.f8994f.m13964g() != null) {
                        this.f8994f.m13964g().mo13916c(dVar.m15652j());
                    }
                }
            }
            this.f9000l.clear();
        }
        BitmapDescriptor bitmapDescriptor = this.f8998j;
        if (!(bitmapDescriptor == null || (bitmap = bitmapDescriptor.getBitmap()) == null)) {
            bitmap.recycle();
            this.f8998j = null;
        }
        long j = this.f8992d;
        if (j != 0) {
            AMapNativeParticleSystem.nativeDestroy(j);
        }
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    public void mo15758a(MapConfig mapConfig) throws RemoteException {
        GlShaderManager czVar;
        if (this.f8993e == null) {
            this.f8993e = this.f8994f.m13972b();
        }
        if (this.f8993e != null) {
            if (this.f8992d == 0) {
                this.f8992d = AMapNativeParticleSystem.nativeCreate();
                long j = this.f8992d;
                if (!(j == 0 || (czVar = this.f8993e) == null)) {
                    AMapNativeParticleSystem.nativeSetGLShaderManager(j, czVar.m15675a());
                }
            }
            if (this.f8992d != 0) {
                synchronized (this) {
                    if (this.f9003o) {
                        m15819g();
                        this.f9003o = false;
                    }
                }
                this.f9001m = m15822d();
                int i = this.f9001m;
                if (i != 0) {
                    AMapNativeParticleSystem.nativeSetTextureId(this.f8992d, i);
                    GlOverlayLayer lkVar = this.f8994f;
                    if (lkVar != null) {
                        lkVar.m13974a(false);
                    }
                    if (!(this.f8990b == mapConfig.getMapWidth() && this.f8991c == mapConfig.getMapHeight())) {
                        this.f8990b = mapConfig.getMapWidth();
                        this.f8991c = mapConfig.getMapHeight();
                        int i2 = this.f8990b;
                        int i3 = this.f8991c;
                        this.f8989a = i2 > i3 ? i2 / i3 : i3 / i2;
                        if (this.f8990b > this.f8991c) {
                            this.f9004p = -this.f8989a;
                            this.f9005q = 1.0f;
                        } else {
                            this.f9004p = -1.0f;
                            this.f9005q = this.f8989a;
                        }
                        float[] fArr = this.f9006r;
                        float f = this.f9004p;
                        float f2 = this.f9005q;
                        Matrix.orthoM(fArr, 0, f, -f, -f2, f2, 3.0f, 7.0f);
                        Matrix.setLookAtM(this.f9007s, 0, 0.0f, 0.0f, 3.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
                    }
                    Matrix.multiplyMM(this.f9008t, 0, this.f9006r, 0, this.f9007s, 0);
                    Matrix.translateM(this.f9008t, 0, this.f9004p, this.f9005q, 0.0f);
                    Matrix.scaleM(this.f9008t, 0, Math.abs(this.f9004p * 2.0f) / this.f8990b, Math.abs(this.f9005q * 2.0f) / this.f8991c, 0.0f);
                    AMapNativeParticleSystem.nativeRender(this.f8992d, (float[]) this.f9008t.clone(), mapConfig.getProjectionMatrix(), mapConfig.getSX(), mapConfig.getSY(), mapConfig.getSZ(), this.f8990b, this.f8991c);
                }
            }
        }
    }

    /* renamed from: d */
    private int m15822d() {
        if (this.f8999k) {
            return this.f9001m;
        }
        int a = m15826a(Build.VERSION.SDK_INT >= 12, this.f8998j);
        this.f8999k = true;
        return a;
    }

    /* renamed from: e */
    private void m15821e() {
        GlOverlayLayer lkVar;
        List<OverlayTextureItem> list = this.f9000l;
        if (list != null) {
            for (OverlayTextureItem dVar : list) {
                if (!(dVar == null || (lkVar = this.f8994f) == null)) {
                    lkVar.m13986a(dVar);
                }
            }
            this.f9000l.clear();
        }
    }

    /* renamed from: a */
    private void m15835a(OverlayTextureItem dVar) {
        if (dVar != null) {
            this.f9000l.add(dVar);
            dVar.m15655g();
        }
    }

    /* renamed from: a */
    private int m15826a(boolean z, BitmapDescriptor bitmapDescriptor) {
        OverlayTextureItem dVar;
        m15821e();
        if (z) {
            dVar = this.f8994f.m13983a(bitmapDescriptor);
            if (dVar != null) {
                int f = dVar.m15656f();
                m15835a(dVar);
                return f;
            }
        } else {
            dVar = null;
        }
        int i = 0;
        if (dVar == null) {
            dVar = new OverlayTextureItem(bitmapDescriptor, 0);
        }
        Bitmap bitmap = bitmapDescriptor.getBitmap();
        if (bitmap != null && !bitmap.isRecycled()) {
            i = m15820f();
            dVar.m15664a(i);
            if (z) {
                this.f8994f.m13964g().mo13941a(dVar);
            }
            m15835a(dVar);
            C2044en.m15390b(i, bitmap, true);
        }
        return i;
    }

    /* renamed from: f */
    private int m15820f() {
        int[] iArr = {0};
        GLES20.glGenTextures(1, iArr, 0);
        return iArr[0];
    }

    /* renamed from: a */
    public void m15834a(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null) {
            synchronized (this) {
                if (!bitmapDescriptor.equals(this.f8998j)) {
                    this.f8999k = false;
                    this.f8998j = bitmapDescriptor;
                }
            }
        }
    }

    /* renamed from: g */
    private void m15819g() {
        if (this.f8992d != 0) {
            mo15838a(this.f9002n.getMaxParticles());
            mo15836a(this.f9002n.getDuration());
            mo15827a(this.f9002n.isLoop());
            m15823b(true);
            mo15824b(this.f9002n.getParticleLifeTime());
            mo15828a(this.f9002n.getParticleStartSpeed());
            if (this.f9002n.getParticleEmissionModule() != null) {
                mo15832a(this.f9002n.getParticleEmissionModule());
            }
            if (this.f9002n.getParticleShapeModule() != null) {
                mo15829a(this.f9002n.getParticleShapeModule());
            }
            if (this.f9002n.getParticleStartColor() != null) {
                mo15833a(this.f9002n.getParticleStartColor());
            }
            if (this.f9002n.getParticleOverLifeModule() != null) {
                mo15831a(this.f9002n.getParticleOverLifeModule());
            }
            mo15837a(this.f9002n.getStartParticleW(), this.f9002n.getstartParticleH());
        }
    }

    @Override // com.amap.api.p213a.p214a.IParticleLatyer
    /* renamed from: a */
    public void mo15837a(int i, int i2) {
        ParticleOverlayOptions particleOverlayOptions = this.f9002n;
        if (particleOverlayOptions != null) {
            particleOverlayOptions.setStartParticleSize(i, i2);
        }
        long j = this.f8992d;
        if (j != 0) {
            AMapNativeParticleSystem.setStartParticleSize(j, i, i2);
        }
    }

    @Override // com.amap.api.p213a.p214a.IParticleLatyer
    /* renamed from: a */
    public void mo15838a(int i) {
        ParticleOverlayOptions particleOverlayOptions = this.f9002n;
        if (particleOverlayOptions != null) {
            particleOverlayOptions.setMaxParticles(i);
        }
        long j = this.f8992d;
        if (j != 0) {
            AMapNativeParticleSystem.setMaxParticles(j, i);
        } else if (this.f9002n != null) {
            synchronized (this) {
                this.f9003o = true;
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IParticleLatyer
    /* renamed from: a */
    public void mo15836a(long j) {
        ParticleOverlayOptions particleOverlayOptions = this.f9002n;
        if (particleOverlayOptions != null) {
            particleOverlayOptions.setDuration(j);
        }
        long j2 = this.f8992d;
        if (j2 != 0) {
            AMapNativeParticleSystem.setDuration(j2, j);
        } else if (this.f9002n != null) {
            synchronized (this) {
                this.f9003o = true;
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IParticleLatyer
    /* renamed from: b */
    public void mo15824b(long j) {
        ParticleOverlayOptions particleOverlayOptions = this.f9002n;
        if (particleOverlayOptions != null) {
            particleOverlayOptions.setParticleLifeTime(j);
        }
        long j2 = this.f8992d;
        if (j2 != 0) {
            AMapNativeParticleSystem.setParticleLifeTime(j2, j);
        } else if (this.f9002n != null) {
            synchronized (this) {
                this.f9003o = true;
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IParticleLatyer
    /* renamed from: a */
    public void mo15828a(VelocityGenerate velocityGenerate) {
        ParticleOverlayOptions particleOverlayOptions = this.f9002n;
        if (particleOverlayOptions != null) {
            particleOverlayOptions.setParticleStartSpeed(velocityGenerate);
        }
        if (this.f8992d != 0 && velocityGenerate != null) {
            if (velocityGenerate.getNativeInstance() == 0) {
                velocityGenerate.createNativeInstace();
            }
            AMapNativeParticleSystem.setParticleStartSpeed(this.f8992d, velocityGenerate.getNativeInstance());
        } else if (this.f9002n != null) {
            synchronized (this) {
                this.f9003o = true;
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IParticleLatyer
    /* renamed from: a */
    public void mo15827a(boolean z) {
        ParticleOverlayOptions particleOverlayOptions = this.f9002n;
        if (particleOverlayOptions != null) {
            particleOverlayOptions.setLoop(z);
        }
        long j = this.f8992d;
        if (j != 0) {
            AMapNativeParticleSystem.setLoop(j, z);
        } else if (this.f9002n != null) {
            synchronized (this) {
                this.f9003o = true;
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IParticleLatyer
    /* renamed from: a */
    public void mo15829a(ParticleShapeModule particleShapeModule) {
        ParticleOverlayOptions particleOverlayOptions = this.f9002n;
        if (particleOverlayOptions != null) {
            particleOverlayOptions.setParticleShapeModule(particleShapeModule);
        }
        if (this.f8992d != 0 && particleShapeModule != null) {
            if (particleShapeModule.getNativeInstance() == 0) {
                particleShapeModule.createNativeInstace();
            }
            AMapNativeParticleSystem.setParticleShapeModule(this.f8992d, particleShapeModule.getNativeInstance());
        } else if (this.f9002n != null) {
            synchronized (this) {
                this.f9003o = true;
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IParticleLatyer
    /* renamed from: a */
    public void mo15832a(ParticleEmissionModule particleEmissionModule) {
        ParticleOverlayOptions particleOverlayOptions = this.f9002n;
        if (particleOverlayOptions != null) {
            particleOverlayOptions.setParticleEmissionModule(particleEmissionModule);
        }
        if (this.f8992d != 0 && particleEmissionModule != null) {
            if (particleEmissionModule.getNativeInstance() == 0) {
                particleEmissionModule.createNativeInstace();
            }
            AMapNativeParticleSystem.setParticleEmission(this.f8992d, particleEmissionModule.getNativeInstance());
        } else if (this.f9002n != null) {
            synchronized (this) {
                this.f9003o = true;
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IParticleLatyer
    /* renamed from: b */
    public int mo15825b() {
        long j = this.f8992d;
        if (j != 0) {
            return AMapNativeParticleSystem.getCurrentParticleNum(j);
        }
        return 0;
    }

    @Override // com.amap.api.p213a.p214a.IParticleLatyer
    /* renamed from: a */
    public void mo15831a(ParticleOverLifeModule particleOverLifeModule) {
        ParticleOverlayOptions particleOverlayOptions = this.f9002n;
        if (particleOverlayOptions != null) {
            particleOverlayOptions.setParticleOverLifeModule(particleOverLifeModule);
        }
        if (this.f8992d != 0 && particleOverLifeModule != null) {
            if (particleOverLifeModule.getNativeInstance() == 0) {
                particleOverLifeModule.createNativeInstace();
            }
            AMapNativeParticleSystem.setParticleOverLifeModule(this.f8992d, particleOverLifeModule.getNativeInstance());
        } else if (this.f9002n != null) {
            synchronized (this) {
                this.f9003o = true;
            }
        }
    }

    /* renamed from: b */
    public void m15823b(boolean z) {
        long j = this.f8992d;
        if (j != 0) {
            AMapNativeParticleSystem.setPreWram(j, z);
        }
    }

    @Override // com.amap.api.p213a.p214a.IParticleLatyer
    /* renamed from: a */
    public void mo15833a(ColorGenerate colorGenerate) {
        ParticleOverlayOptions particleOverlayOptions = this.f9002n;
        if (particleOverlayOptions != null) {
            particleOverlayOptions.setParticleStartColor(colorGenerate);
        }
        if (this.f8992d != 0 && colorGenerate != null) {
            if (colorGenerate.getNativeInstance() == 0) {
                colorGenerate.createNativeInstace();
            }
            AMapNativeParticleSystem.setStartColor(this.f8992d, colorGenerate.getNativeInstance());
        } else if (this.f9002n != null) {
            synchronized (this) {
                this.f9003o = true;
            }
        }
    }
}
