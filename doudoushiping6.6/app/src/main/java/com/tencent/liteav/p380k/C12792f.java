package com.tencent.liteav.p380k;

import android.opengl.GLES20;
import android.util.Log;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.p380k.C12802n;

/* renamed from: com.tencent.liteav.k.f */
/* loaded from: classes4.dex */
public class C12792f extends C12431g {

    /* renamed from: r */
    private static String f44488r = "attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n\nvarying vec2 textureCoordinate;\nvarying vec2 textureNoRotate; // 保证以中心点旋转\n\n// 旋转逻辑\nuniform mat4 textureTransform;\n\nvoid main() \n{ \n  gl_Position = position;\n  textureCoordinate = (textureTransform * inputTextureCoordinate).xy;\n  textureNoRotate = inputTextureCoordinate.xy;\n}\n";

    /* renamed from: s */
    private static String f44489s = "precision mediump float; \nvarying highp vec2 textureCoordinate;\nuniform sampler2D inputImageTexture; \n \n// x 轴竖条\nuniform float xOffset;\nuniform float xWidth;\nuniform float xStride;\n\n// y 轴竖条\nuniform float yOffset;\nuniform float yWidth;\nuniform float yStride;\n\n// 中心点\nuniform vec2 center;\n// 网格半径\nuniform float radius;\n// 宽高比\nuniform float aspectRatio;\n// 放大 或 缩小\nuniform int zoomModel;  // 0 放大，1缩小\n\nuniform float maxRadius;\n\nvoid drawGrid(){\n    // 第一步：画黑色矩形框\n    // 黑色竖条\n    float mx = mod(textureCoordinate.x + xOffset, xStride); \n    float my = mod(textureCoordinate.y + yOffset, yStride);\n\n    if(mx <= xWidth || my <= yWidth){ \n        gl_FragColor = vec4(1.0, 1.0, 1.0, 1.0); \n    }else{\n        gl_FragColor = vec4(0.0, 0.0, 0.0, 0.0);\n    }\n\n}\n\nvoid main()\n{ \n    highp vec2 textureCoordinateToUse = vec2(textureCoordinate.x, (textureCoordinate.y * aspectRatio + 0.5 - 0.5 * aspectRatio));\n    highp float cRadius = distance(center, textureCoordinateToUse);\n\n    // 如果是缩小模式\n    if (1 == zoomModel){\n        if (cRadius < maxRadius && cRadius > radius){\n            drawGrid();\n        }else{\n            gl_FragColor = vec4(0.0, 0.0, 0.0, 0.0);\n        }\n    }else{\n        if (cRadius < radius){\n            drawGrid();\n        }else{\n            gl_FragColor = vec4(0.0, 0.0, 0.0, 0.0);\n        }\n    }\n}\n";

    /* renamed from: t */
    private static String f44490t = "Diffuse";

    /* renamed from: u */
    private int f44499u = -1;

    /* renamed from: v */
    private int f44500v = -1;

    /* renamed from: w */
    private int f44501w = -1;

    /* renamed from: x */
    private int f44502x = -1;

    /* renamed from: y */
    private int f44503y = -1;

    /* renamed from: z */
    private int f44504z = -1;

    /* renamed from: A */
    private int f44491A = -1;

    /* renamed from: B */
    private int f44492B = -1;

    /* renamed from: C */
    private int f44493C = -1;

    /* renamed from: D */
    private int f44494D = -1;

    /* renamed from: E */
    private int f44495E = -1;

    /* renamed from: F */
    private int f44496F = -1;

    /* renamed from: G */
    private final float[] f44497G = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    /* renamed from: H */
    private float[] f44498H = (float[]) this.f44497G.clone();

    public C12792f() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", f44489s);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        if (!super.mo28323a()) {
            Log.e(f44490t, "super.onInit failed");
            return false;
        }
        this.f44499u = GLES20.glGetUniformLocation(m30013q(), "xOffset");
        this.f44500v = GLES20.glGetUniformLocation(m30013q(), "xWidth");
        this.f44501w = GLES20.glGetUniformLocation(m30013q(), "xStride");
        this.f44502x = GLES20.glGetUniformLocation(m30013q(), "yOffset");
        this.f44503y = GLES20.glGetUniformLocation(m30013q(), "yWidth");
        this.f44504z = GLES20.glGetUniformLocation(m30013q(), "yStride");
        this.f44491A = GLES20.glGetUniformLocation(m30013q(), "textureTransform");
        this.f44492B = GLES20.glGetUniformLocation(m30013q(), "radius");
        this.f44493C = GLES20.glGetUniformLocation(m30013q(), C6639b.f21501J);
        this.f44494D = GLES20.glGetUniformLocation(m30013q(), "aspectRatio");
        this.f44495E = GLES20.glGetUniformLocation(m30013q(), "zoomModel");
        this.f44496F = GLES20.glGetUniformLocation(m30013q(), "maxRadius");
        m30032a(this.f44493C, new float[]{0.5f, 0.5f});
        return true;
    }

    /* renamed from: a */
    public void m28344a(C12802n.C12806c cVar) {
        m30037a(this.f44499u, cVar.f44569a);
        m30037a(this.f44500v, cVar.f44570b);
        m30037a(this.f44501w, cVar.f44571c);
        m30037a(this.f44502x, cVar.f44569a);
        m30037a(this.f44503y, cVar.f44570b);
        m30037a(this.f44504z, cVar.f44571c);
        m30037a(this.f44492B, cVar.f44574f);
        m30026b(this.f44495E, cVar.f44575g.value);
        m30037a(this.f44496F, cVar.f44573e);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        if (this.f42605f != i2 || this.f42604e != i) {
            super.mo28335a(i, i2);
            m30037a(this.f44494D, (i2 * 1.0f) / i);
        }
    }
}
