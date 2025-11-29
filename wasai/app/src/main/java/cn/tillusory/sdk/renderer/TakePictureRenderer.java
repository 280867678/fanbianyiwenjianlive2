package cn.tillusory.sdk.renderer;

import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.annotation.Keep;
import cn.tillusory.sdk.common.C1547a;
import cn.tillusory.sdk.gles.TiGLUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

@Keep
/* loaded from: classes.dex */
public class TakePictureRenderer {
    private int imageHeight;
    private int imageWidth;
    private IntBuffer indicesBuffer;
    private int mvpMatrixLocation;
    private int positionLocation;
    private int program;
    private FloatBuffer textureBuffer;
    private int textureCoordLocation;
    private int textureLocation;
    private int textureMatrixLocation;
    private FloatBuffer vertexBuffer;
    private String TAG = getClass().getSimpleName();
    private String vertexShaderSource = "#version 100\n\n                attribute vec4 aPosition;\n                attribute vec4 aTextureCoord;\n                uniform mat4 uMvpMatrix;\n                uniform mat4 uTextureMatrix;\n\n                varying vec2 vTextureCoord;\n                void main() {\n                    gl_Position = uMvpMatrix * aPosition;\n                    vTextureCoord = (uTextureMatrix * aTextureCoord).xy;\n                }";
    private String fragmentShaderSource = "#version 100\n\n                precision mediump float;\n                varying vec2 vTextureCoord;\n                uniform sampler2D uTexture;\n                void main() {\n                    gl_FragColor = texture2D(uTexture, vTextureCoord);\n                }";
    private float[] vertex = {-1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, 1.0f, -1.0f};
    private float[] frontTexture = {1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    private float[] backTexture = {0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f};
    private int[] indices = {0, 1, 2, 0, 2, 3};
    private int[] frameBufferId = new int[1];
    private int[] frameBufferTextureId = new int[1];
    private float[] mvpMatrix = new float[16];
    private float[] textureMatrix = new float[16];
    private boolean isCreate = false;

    public TakePictureRenderer(int i, int i2) {
        this.imageWidth = i;
        this.imageHeight = i2;
    }

    public void create(boolean z) {
        FloatBuffer floatBuffer;
        float[] fArr;
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(this.vertex.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.vertexBuffer = asFloatBuffer;
        asFloatBuffer.put(this.vertex).position(0);
        if (z) {
            floatBuffer = ByteBuffer.allocateDirect(this.frontTexture.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.textureBuffer = floatBuffer;
            fArr = this.frontTexture;
        } else {
            floatBuffer = ByteBuffer.allocateDirect(this.backTexture.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.textureBuffer = floatBuffer;
            fArr = this.backTexture;
        }
        floatBuffer.put(fArr).position(0);
        IntBuffer asIntBuffer = ByteBuffer.allocateDirect(this.indices.length * 4).order(ByteOrder.nativeOrder()).asIntBuffer();
        this.indicesBuffer = asIntBuffer;
        asIntBuffer.put(this.indices).position(0);
        int loadProgram = TiGLUtils.loadProgram(this.vertexShaderSource, this.fragmentShaderSource);
        this.program = loadProgram;
        GLES20.glUseProgram(loadProgram);
        this.positionLocation = GLES20.glGetAttribLocation(this.program, "aPosition");
        this.textureCoordLocation = GLES20.glGetAttribLocation(this.program, "aTextureCoord");
        this.mvpMatrixLocation = GLES20.glGetUniformLocation(this.program, "uMvpMatrix");
        this.textureMatrixLocation = GLES20.glGetUniformLocation(this.program, "uTextureMatrix");
        this.textureLocation = GLES20.glGetUniformLocation(this.program, "uTexture");
        GLES20.glGenFramebuffers(1, this.frameBufferId, 0);
        GLES20.glBindFramebuffer(36160, this.frameBufferId[0]);
        GLES20.glGenTextures(1, this.frameBufferTextureId, 0);
        GLES20.glBindTexture(3553, this.frameBufferTextureId[0]);
        GLES20.glTexImage2D(3553, 0, 6408, this.imageWidth, this.imageHeight, 0, 6408, 5121, null);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.frameBufferTextureId[0], 0);
        Matrix.setIdentityM(this.mvpMatrix, 0);
        GLES20.glUniformMatrix4fv(this.mvpMatrixLocation, 1, false, this.mvpMatrix, 0);
        Matrix.setIdentityM(this.textureMatrix, 0);
        GLES20.glUniformMatrix4fv(this.textureMatrixLocation, 1, false, this.textureMatrix, 0);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glUseProgram(0);
        this.isCreate = true;
    }

    public void destroy() {
        this.isCreate = false;
        GLES20.glDeleteProgram(this.program);
        GLES20.glDeleteFramebuffers(1, this.frameBufferId, 0);
    }

    public void setTextureMatrix(float[] fArr) {
        GLES20.glUseProgram(this.program);
        this.textureMatrix = fArr;
        GLES20.glUseProgram(0);
    }

    public void takePicture(int i, ByteBuffer byteBuffer) {
        if (i == 0 || !this.isCreate) {
            C1547a.m17467a(this.TAG, "input valid textureId or create first");
        }
        GLES20.glBindFramebuffer(36160, this.frameBufferId[0]);
        GLES20.glUseProgram(this.program);
        GLES20.glClearColor(1.0f, 1.0f, 1.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glViewport(0, 0, this.imageWidth, this.imageHeight);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i);
        GLES20.glUniform1i(this.textureLocation, 0);
        this.vertexBuffer.position(0);
        GLES20.glVertexAttribPointer(this.positionLocation, 2, 5126, false, 0, (Buffer) this.vertexBuffer);
        GLES20.glEnableVertexAttribArray(this.positionLocation);
        this.textureBuffer.position(0);
        GLES20.glVertexAttribPointer(this.textureCoordLocation, 2, 5126, false, 0, (Buffer) this.textureBuffer);
        GLES20.glEnableVertexAttribArray(this.textureCoordLocation);
        GLES20.glDrawArrays(6, 0, 4);
        GLES20.glReadPixels(0, 0, this.imageWidth, this.imageHeight, 6408, 5121, byteBuffer);
        GLES20.glDisableVertexAttribArray(this.positionLocation);
        GLES20.glDisableVertexAttribArray(this.textureCoordLocation);
        GLES20.glBindTexture(3553, 0);
        GLES20.glUseProgram(0);
        GLES20.glBindFramebuffer(36160, 0);
    }
}
