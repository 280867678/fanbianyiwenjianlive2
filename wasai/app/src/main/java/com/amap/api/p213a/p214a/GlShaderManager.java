package com.amap.api.p213a.p214a;

import android.opengl.GLES20;
import com.autonavi.amap.mapcore.gles.AMapNativeGLShaderManager;

/* renamed from: com.amap.api.a.a.cz */
/* loaded from: classes.dex */
public class GlShaderManager {

    /* renamed from: a */
    private C2015d f9213a;

    /* renamed from: b */
    private C2017f f9214b;

    /* renamed from: c */
    private C2014c f9215c;

    /* renamed from: d */
    private C2016e f9216d;

    /* renamed from: e */
    private C2012a f9217e;

    /* renamed from: f */
    private C2013b f9218f;

    /* renamed from: g */
    private long f9219g;

    public GlShaderManager() {
        this.f9219g = 0L;
        this.f9219g = AMapNativeGLShaderManager.nativeCreateGLShaderManager();
    }

    /* renamed from: a */
    public long m15675a() {
        return this.f9219g;
    }

    /* renamed from: c */
    private synchronized GlShader m15672c() {
        if (this.f9213a == null) {
            this.f9213a = new C2015d("texture_normal.glsl");
        }
        return this.f9213a;
    }

    /* renamed from: d */
    private synchronized GlShader m15671d() {
        if (this.f9214b == null) {
            this.f9214b = new C2017f("texture.glsl");
        }
        return this.f9214b;
    }

    /* renamed from: e */
    private synchronized GlShader m15670e() {
        if (this.f9215c == null) {
            this.f9215c = new C2014c("texture_layer.glsl");
        }
        return this.f9215c;
    }

    /* renamed from: f */
    private synchronized GlShader m15669f() {
        if (this.f9216d == null) {
            this.f9216d = new C2016e("point.glsl");
        }
        return this.f9216d;
    }

    /* renamed from: g */
    private synchronized C2012a m15668g() {
        if (this.f9217e == null) {
            this.f9217e = new C2012a();
        }
        return this.f9217e;
    }

    /* renamed from: a */
    public GlShader m15674a(int i) {
        switch (i) {
            case 0:
                return m15671d();
            case 1:
                return m15672c();
            case 2:
                return m15670e();
            case 3:
                return m15669f();
            case 4:
                return m15668g();
            case 5:
                return m15667h();
            default:
                return null;
        }
    }

    /* renamed from: h */
    private synchronized GlShader m15667h() {
        if (this.f9218f == null) {
            this.f9218f = new C2013b();
        }
        return this.f9218f;
    }

    /* renamed from: b */
    public synchronized void m15673b() {
        if (this.f9213a != null) {
            this.f9213a.m15681b();
            this.f9213a = null;
        }
        if (this.f9214b != null) {
            this.f9214b.m15681b();
            this.f9214b = null;
        }
        if (this.f9215c != null) {
            this.f9215c.m15681b();
            this.f9215c = null;
        }
        if (this.f9216d != null) {
            this.f9216d.m15681b();
            this.f9216d = null;
        }
        if (this.f9219g != 0) {
            AMapNativeGLShaderManager.nativeDestroyGLShaderManager(this.f9219g);
            this.f9219g = 0L;
        }
    }

    /* compiled from: GlShaderManager.java */
    /* renamed from: com.amap.api.a.a.cz$e */
    /* loaded from: classes.dex */
    public static class C2016e extends GlShader {

        /* renamed from: a */
        public int f9243a;

        /* renamed from: b */
        public int f9244b;

        /* renamed from: c */
        public int f9245c;

        C2016e(String str) {
            if (m15683a(str)) {
                this.f9243a = m15677c("aMVPMatrix");
                this.f9245c = m15677c("aColor");
                this.f9244b = m15680b("aVertex");
            }
        }
    }

    /* compiled from: GlShaderManager.java */
    /* renamed from: com.amap.api.a.a.cz$c */
    /* loaded from: classes.dex */
    public static class C2014c extends GlShader {

        /* renamed from: a */
        public int f9233a;

        /* renamed from: b */
        public int f9234b;

        /* renamed from: c */
        public int f9235c;

        /* renamed from: g */
        public int f9236g;

        /* renamed from: h */
        public int f9237h;

        C2014c(String str) {
            if (m15683a(str)) {
                this.f9233a = m15677c("aMVP");
                this.f9234b = m15680b("aVertex");
                this.f9235c = m15680b("aTextureCoord");
                this.f9236g = m15677c("aTransform");
                this.f9237h = m15677c("aColor");
            }
        }
    }

    /* compiled from: GlShaderManager.java */
    /* renamed from: com.amap.api.a.a.cz$f */
    /* loaded from: classes.dex */
    public static class C2017f extends GlShader {

        /* renamed from: a */
        public int f9246a;

        /* renamed from: b */
        public int f9247b;

        /* renamed from: c */
        public int f9248c;

        C2017f(String str) {
            if (m15683a(str)) {
                this.f9246a = m15677c("aMVP");
                this.f9247b = m15680b("aVertex");
                this.f9248c = m15680b("aTextureCoord");
            }
        }
    }

    /* compiled from: GlShaderManager.java */
    /* renamed from: com.amap.api.a.a.cz$d */
    /* loaded from: classes.dex */
    public static class C2015d extends GlShader {

        /* renamed from: a */
        public int f9238a;

        /* renamed from: b */
        public int f9239b;

        /* renamed from: c */
        public int f9240c;

        /* renamed from: g */
        public int f9241g;

        /* renamed from: h */
        public int f9242h;

        C2015d(String str) {
            if (m15683a(str)) {
                this.f9238a = m15677c("aMVP");
                GlesUtility.m15547a("getUniform");
                this.f9242h = m15677c("aMapBearing");
                this.f9239b = m15680b("aVertex");
                this.f9240c = m15680b("aTextureCoord");
                this.f9241g = m15680b("aBearingTiltAlpha");
            }
        }
    }

    /* compiled from: GlShaderManager.java */
    /* renamed from: com.amap.api.a.a.cz$a */
    /* loaded from: classes.dex */
    public static class C2012a extends GlShader {

        /* renamed from: a */
        String f9220a = "precision highp float;\n        attribute vec4 aVertex;\n        attribute vec2 aTexture;\n        uniform vec4 aMapAttribute;\n        uniform mat4 aMVPMatrix;\n        uniform mat4 aProjection;\n        uniform vec3 aInstanceOffset[" + FakeInstanceMultiPoint.f8355a + "];\n        varying vec2 texture;\n        mat4 rotationMatrix(vec3 axis, float angle)\n        {\n           axis = normalize(axis);\n           float s = sin(angle);\n           float c = cos(angle);\n           float oc = 1.0 - c;\n           return mat4(oc * axis.x * axis.x + c,           oc * axis.x * axis.y - axis.z * s,  oc * axis.z * axis.x + axis.y * s,  0.0,\n                 oc * axis.x * axis.y + axis.z * s,  oc * axis.y * axis.y + c,           oc * axis.y * axis.z - axis.x * s,  0.0,\n                 oc * axis.z * axis.x - axis.y * s,  oc * axis.y * axis.z + axis.x * s,  oc * axis.z * axis.z + c,           0.0,\n                 0.0,                                0.0,                                0.0,                                1.0);\n        }\n        void main(){\n            int instance = int(aVertex.w);\n            vec3 offset_value = aInstanceOffset[instance];\n            mat4 marker_rotate_mat4 = rotationMatrix(vec3(0,0,1.0), offset_value.z * 0.01745);\n            float map_rotate = -aMapAttribute.z * 0.01745;\n            float map_tilt = aMapAttribute.w * 0.01745;\n            //tilt旋转矩阵\n            mat4 map_tilt_mat4 = rotationMatrix(vec3(1,0,0), map_tilt);\n            //bearing旋转矩阵\n            mat4 map_rotate_mat4 = rotationMatrix(vec3(0,0,1), map_rotate);\n                 \n            //旋转图片\n            vec4 pos_1 = marker_rotate_mat4 * vec4(aVertex.xy * aMapAttribute.xy, 0,1);\n                  \n            //让marker站立，tilt旋转之后z轴值有可能不是0\n            vec4 pos_2 =  map_tilt_mat4 * pos_1;\n                  \n            //旋转 bearing\n            vec4 pos_3 =  map_rotate_mat4 * pos_2;\n            gl_Position = aProjection * aMVPMatrix * vec4(pos_3.xy + offset_value.xy, pos_3.z, 1.0);\n            texture = aTexture;\n        }";

        /* renamed from: b */
        String f9221b = "        precision highp float;\n        varying vec2 texture;\n        uniform sampler2D aTextureUnit0;\n        void main(){\n            vec4 tempColor = texture2D(aTextureUnit0, texture);\n            gl_FragColor = tempColor;\n        }";

        /* renamed from: c */
        public int f9222c;

        /* renamed from: g */
        public int f9223g;

        /* renamed from: h */
        public int f9224h;

        /* renamed from: i */
        public int f9225i;

        /* renamed from: j */
        public int f9226j;

        /* renamed from: k */
        public int f9227k;

        public C2012a() {
            if (m15682a(this.f9220a, this.f9221b)) {
                this.f9223g = m15677c("aMVPMatrix");
                this.f9227k = m15677c("aProjection");
                this.f9225i = m15677c("aInstanceOffset");
                this.f9226j = m15677c("aMapAttribute");
                this.f9222c = m15680b("aVertex");
                this.f9224h = m15680b("aTexture");
            }
        }
    }

    /* compiled from: GlShaderManager.java */
    /* renamed from: com.amap.api.a.a.cz$b */
    /* loaded from: classes.dex */
    public static class C2013b extends GlShader {

        /* renamed from: a */
        String f9228a = "precision highp float;\n        attribute vec3 aVertex;//顶点数组,三维坐标\n        attribute vec2 aTexture;\n        uniform mat4 aMVPMatrix;//mvp矩阵\n        varying vec2 texture;//\n        void main(){\n            gl_Position = aMVPMatrix * vec4(aVertex, 1.0);\n            texture = aTexture;\n        }";

        /* renamed from: b */
        String f9229b = "        precision highp float;\n        varying vec2 texture;//\n        uniform sampler2D aTextureUnit0;//纹理id\n        void main(){\n            gl_FragColor = texture2D(aTextureUnit0, texture);\n        }";

        /* renamed from: c */
        public int f9230c;

        /* renamed from: g */
        public int f9231g;

        /* renamed from: h */
        public int f9232h;

        public C2013b() {
            if (m15682a(this.f9228a, this.f9229b)) {
                this.f9230c = GLES20.glGetAttribLocation(this.f9210d, "aVertex");
                this.f9232h = GLES20.glGetAttribLocation(this.f9210d, "aTexture");
                this.f9231g = GLES20.glGetUniformLocation(this.f9210d, "aMVPMatrix");
            }
        }
    }
}
