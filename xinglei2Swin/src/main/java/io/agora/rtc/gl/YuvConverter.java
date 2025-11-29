package io.agora.rtc.gl;

import android.opengl.GLES20;
import io.agora.rtc.gl.VideoFrame.I420Buffer;
import io.agora.rtc.gl.VideoFrame.TextureBuffer;
import io.agora.rtc.gl.VideoFrame.TextureBuffer.Type;
import io.agora.rtc.utils.ThreadUtils.ThreadChecker;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

public class YuvConverter {
    private static final FloatBuffer DEVICE_RECTANGLE = GlUtil.createFloatBuffer(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
    private static final String OES_FRAGMENT_SHADER = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 interp_tc;\n\nuniform samplerExternalOES tex;\nuniform vec2 xUnit;\nuniform vec4 coeffs;\n\nvoid main() {\n  gl_FragColor.r = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc - 1.5 * xUnit).rgb);\n  gl_FragColor.g = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc - 0.5 * xUnit).rgb);\n  gl_FragColor.b = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc + 0.5 * xUnit).rgb);\n  gl_FragColor.a = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc + 1.5 * xUnit).rgb);\n}\n";
    private static final String RGB_FRAGMENT_SHADER = "precision mediump float;\nvarying vec2 interp_tc;\n\nuniform sampler2D tex;\nuniform vec2 xUnit;\nuniform vec4 coeffs;\n\nvoid main() {\n  gl_FragColor.r = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc - 1.5 * xUnit).rgb);\n  gl_FragColor.g = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc - 0.5 * xUnit).rgb);\n  gl_FragColor.b = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc + 0.5 * xUnit).rgb);\n  gl_FragColor.a = coeffs.a + dot(coeffs.rgb,\n      texture2D(tex, interp_tc + 1.5 * xUnit).rgb);\n}\n";
    private static final FloatBuffer TEXTURE_RECTANGLE = GlUtil.createFloatBuffer(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
    private static final String VERTEX_SHADER = "varying vec2 interp_tc;\nattribute vec4 in_pos;\nattribute vec4 in_tc;\n\nuniform mat4 texMatrix;\n\nvoid main() {\n    gl_Position = in_pos;\n    interp_tc = (texMatrix * in_tc).xy;\n}\n";
    private int coeffsLoc;
    private boolean released = false;
    private GlShader shader;
    private Type shaderTextureType;
    private int texMatrixLoc;
    private final GlTextureFrameBuffer textureFrameBuffer;
    private final ThreadChecker threadChecker = new ThreadChecker();
    private int xUnitLoc;

    /* renamed from: io.agora.rtc.gl.YuvConverter$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$agora$rtc$gl$VideoFrame$TextureBuffer$Type = new int[Type.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = io.agora.rtc.gl.VideoFrame.TextureBuffer.Type.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$io$agora$rtc$gl$VideoFrame$TextureBuffer$Type = r0;
            r0 = $SwitchMap$io$agora$rtc$gl$VideoFrame$TextureBuffer$Type;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = io.agora.rtc.gl.VideoFrame.TextureBuffer.Type.OES;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$io$agora$rtc$gl$VideoFrame$TextureBuffer$Type;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = io.agora.rtc.gl.VideoFrame.TextureBuffer.Type.RGB;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.gl.YuvConverter.1.<clinit>():void");
        }
    }

    public YuvConverter() {
        this.threadChecker.checkIsOnValidThread();
        this.textureFrameBuffer = new GlTextureFrameBuffer(6408);
    }

    public I420Buffer convert(TextureBuffer textureBuffer) {
        int width = textureBuffer.getWidth();
        int height = textureBuffer.getHeight();
        int i = ((width + 7) / 8) * 8;
        int i2 = (height + 1) / 2;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((height + i2) + 1) * i);
        convert(allocateDirect, width, height, i, textureBuffer.getTextureId(), RendererCommon.convertMatrixFromAndroidGraphicsMatrix(textureBuffer.getTransformMatrix()), textureBuffer.getType());
        textureBuffer = (i * height) + null;
        int i3 = (i / 2) + textureBuffer;
        allocateDirect.position(0);
        allocateDirect.limit(textureBuffer);
        ByteBuffer slice = allocateDirect.slice();
        allocateDirect.position(textureBuffer);
        i2 *= i;
        allocateDirect.limit(textureBuffer + i2);
        ByteBuffer slice2 = allocateDirect.slice();
        allocateDirect.position(i3);
        allocateDirect.limit(i3 + i2);
        return JavaI420Buffer.wrap(width, height, slice, i, slice2, i, allocateDirect.slice(), i, null);
    }

    @Deprecated
    void convert(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, float[] fArr) {
        convert(byteBuffer, i, i2, i3, i4, fArr, Type.OES);
    }

    private void initShader(Type type) {
        String str;
        GlShader glShader = this.shader;
        if (glShader != null) {
            glShader.release();
        }
        int i = AnonymousClass1.$SwitchMap$io$agora$rtc$gl$VideoFrame$TextureBuffer$Type[type.ordinal()];
        if (i == 1) {
            str = OES_FRAGMENT_SHADER;
        } else if (i == 2) {
            str = RGB_FRAGMENT_SHADER;
        } else {
            throw new IllegalArgumentException("Unsupported texture type.");
        }
        this.shaderTextureType = type;
        this.shader = new GlShader(VERTEX_SHADER, str);
        this.shader.useProgram();
        this.texMatrixLoc = this.shader.getUniformLocation("texMatrix");
        this.xUnitLoc = this.shader.getUniformLocation("xUnit");
        this.coeffsLoc = this.shader.getUniformLocation("coeffs");
        GLES20.glUniform1i(this.shader.getUniformLocation("tex"), 0);
        GlUtil.checkNoGLES2Error("Initialize fragment shader uniform values.");
        this.shader.setVertexAttribArray("in_pos", 2, DEVICE_RECTANGLE);
        this.shader.setVertexAttribArray("in_tc", 2, TEXTURE_RECTANGLE);
    }

    private void convert(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, float[] fArr, Type type) {
        int i5 = i;
        int i6 = i2;
        int i7 = i3;
        Type type2 = type;
        this.threadChecker.checkIsOnValidThread();
        if (this.released) {
            throw new IllegalStateException("YuvConverter.convert called on released object");
        }
        if (type2 != r0.shaderTextureType) {
            initShader(type2);
        }
        r0.shader.useProgram();
        if (i7 % 8 != 0) {
            throw new IllegalArgumentException("Invalid stride, must be a multiple of 8");
        } else if (i7 >= i5) {
            int i8 = (i5 + 3) / 4;
            int i9 = (i5 + 7) / 8;
            int i10 = (i6 + 1) / 2;
            int i11 = i6 + i10;
            if (byteBuffer.capacity() >= i7 * i11) {
                float[] multiplyMatrices = RendererCommon.multiplyMatrices(fArr, RendererCommon.verticalFlipMatrix());
                int i12 = i7 / 4;
                r0.textureFrameBuffer.setSize(i12, i11);
                GLES20.glBindFramebuffer(36160, r0.textureFrameBuffer.getFrameBufferId());
                GlUtil.checkNoGLES2Error("glBindFramebuffer");
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(type.getGlTarget(), i4);
                GLES20.glUniformMatrix4fv(r0.texMatrixLoc, 1, false, multiplyMatrices, 0);
                GLES20.glViewport(0, 0, i8, i6);
                float f = (float) i5;
                GLES20.glUniform2f(r0.xUnitLoc, multiplyMatrices[0] / f, multiplyMatrices[1] / f);
                GLES20.glUniform4f(r0.coeffsLoc, 0.299f, 0.587f, 0.114f, 0.0f);
                GLES20.glDrawArrays(5, 0, 4);
                GLES20.glViewport(0, i6, i9, i10);
                GLES20.glUniform2f(r0.xUnitLoc, (multiplyMatrices[0] * 2.0f) / f, (multiplyMatrices[1] * 2.0f) / f);
                GLES20.glUniform4f(r0.coeffsLoc, -0.169f, -0.331f, 0.499f, 0.5f);
                GLES20.glDrawArrays(5, 0, 4);
                GLES20.glViewport(i7 / 8, i6, i9, i10);
                GLES20.glUniform4f(r0.coeffsLoc, 0.499f, -0.418f, -0.0813f, 0.5f);
                GLES20.glDrawArrays(5, 0, 4);
                GLES20.glReadPixels(0, 0, i12, i11, 6408, 5121, byteBuffer);
                GlUtil.checkNoGLES2Error("YuvConverter.convert");
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glBindTexture(3553, 0);
                GLES20.glBindTexture(type.getGlTarget(), 0);
                return;
            }
            throw new IllegalArgumentException("YuvConverter.convert called with too small buffer");
        } else {
            throw new IllegalArgumentException("Invalid stride, must >= width");
        }
    }

    public void release() {
        this.threadChecker.checkIsOnValidThread();
        this.released = true;
        GlShader glShader = this.shader;
        if (glShader != null) {
            glShader.release();
        }
        this.textureFrameBuffer.release();
    }
}
