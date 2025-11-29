package io.agora.rtc.video;

import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceHolder.Callback;
import android.view.SurfaceView;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

public class ViESurfaceRenderer implements Callback {
    private static final String TAG = "ViESurfaceRenderer";
    private Bitmap bitmap = null;
    private float bottomScale = 1.0f;
    private ByteBuffer byteBuffer = null;
    private Rect dest = new Rect();
    private float leftScale = 0.0f;
    private float rightScale = 1.0f;
    private Rect source = new Rect();
    private SurfaceHolder surfaceHolder;
    private float topScale = 0.0f;

    public ViESurfaceRenderer(SurfaceView surfaceView) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("surface view ");
        stringBuilder.append(surfaceView);
        Log.i(TAG, stringBuilder.toString());
        this.surfaceHolder = surfaceView.getHolder();
        surfaceView = this.surfaceHolder;
        if (surfaceView != null) {
            surfaceView.addCallback(this);
            surfaceCreated(this.surfaceHolder);
        }
    }

    private void changeDestRect(int i, int i2) {
        Rect rect = this.dest;
        rect.right = (int) (((float) rect.left) + (Math.abs(this.leftScale - this.rightScale) * ((float) i)));
        rect = this.dest;
        rect.bottom = (int) (((float) rect.top) + (Math.abs(this.topScale - this.bottomScale) * ((float) i2)));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ViESurfaceRender::surfaceChanged in_width:");
        stringBuilder.append(i);
        stringBuilder.append(" in_height:");
        stringBuilder.append(i2);
        stringBuilder.append(" source.left:");
        stringBuilder.append(this.source.left);
        stringBuilder.append(" source.top:");
        stringBuilder.append(this.source.top);
        stringBuilder.append(" source.dest:");
        stringBuilder.append(this.source.right);
        stringBuilder.append(" source.bottom:");
        stringBuilder.append(this.source.bottom);
        stringBuilder.append(" dest.left:");
        stringBuilder.append(this.dest.left);
        stringBuilder.append(" dest.top:");
        stringBuilder.append(this.dest.top);
        stringBuilder.append(" dest.dest:");
        stringBuilder.append(this.dest.right);
        stringBuilder.append(" dest.bottom:");
        stringBuilder.append(this.dest.bottom);
        stringBuilder.append(" dest scale ");
        stringBuilder.append(this.rightScale);
        stringBuilder.append(" bottom scale ");
        stringBuilder.append(this.bottomScale);
        Log.i(TAG, stringBuilder.toString());
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        changeDestRect(i2, i3);
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        surfaceHolder = this.surfaceHolder.lockCanvas();
        if (surfaceHolder != null) {
            Rect surfaceFrame = this.surfaceHolder.getSurfaceFrame();
            if (surfaceFrame != null) {
                changeDestRect(surfaceFrame.right - surfaceFrame.left, surfaceFrame.bottom - surfaceFrame.top);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ViESurfaceRender::surfaceCreated dst.left:");
                stringBuilder.append(surfaceFrame.left);
                stringBuilder.append(" dst.top:");
                stringBuilder.append(surfaceFrame.top);
                stringBuilder.append(" dst.dest:");
                stringBuilder.append(surfaceFrame.right);
                stringBuilder.append(" dst.bottom:");
                stringBuilder.append(surfaceFrame.bottom);
                stringBuilder.append(" source.left:");
                stringBuilder.append(this.source.left);
                stringBuilder.append(" source.top:");
                stringBuilder.append(this.source.top);
                stringBuilder.append(" source.dest:");
                stringBuilder.append(this.source.right);
                stringBuilder.append(" source.bottom:");
                stringBuilder.append(this.source.bottom);
                stringBuilder.append(" dest.left:");
                stringBuilder.append(this.dest.left);
                stringBuilder.append(" dest.top:");
                stringBuilder.append(this.dest.top);
                stringBuilder.append(" dest.dest:");
                stringBuilder.append(this.dest.right);
                stringBuilder.append(" dest.bottom:");
                stringBuilder.append(this.dest.bottom);
                Log.i(TAG, stringBuilder.toString());
            }
            this.surfaceHolder.unlockCanvasAndPost(surfaceHolder);
        }
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Log.d(TAG, "ViESurfaceRenderer::surfaceDestroyed");
        this.bitmap = null;
        this.byteBuffer = null;
    }

    public android.graphics.Bitmap CreateBitmap(int r3, int r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "CreateByteBitmap ";
        r0.append(r1);
        r0.append(r3);
        r1 = ":";
        r0.append(r1);
        r0.append(r4);
        r0 = r0.toString();
        r1 = "ViESurfaceRenderer";
        android.util.Log.d(r1, r0);
        r0 = r2.bitmap;
        if (r0 != 0) goto L_0x0026;
    L_0x0022:
        r0 = -4;
        android.os.Process.setThreadPriority(r0);	 Catch:{ Exception -> 0x0026 }
    L_0x0026:
        r2.changeDestRect(r3, r4);
        r0 = android.graphics.Bitmap.Config.RGB_565;
        r0 = android.graphics.Bitmap.createBitmap(r3, r4, r0);
        r2.bitmap = r0;
        r0 = r2.source;
        r1 = 0;
        r0.left = r1;
        r0.top = r1;
        r0.bottom = r4;
        r0.right = r3;
        r3 = r2.bitmap;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.ViESurfaceRenderer.CreateBitmap(int, int):android.graphics.Bitmap");
    }

    public ByteBuffer CreateByteBuffer(int i, int i2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CreateByteBuffer ");
        stringBuilder.append(i);
        stringBuilder.append(" * ");
        stringBuilder.append(i2);
        Log.i(TAG, stringBuilder.toString());
        this.bitmap = CreateBitmap(i, i2);
        this.byteBuffer = ByteBuffer.allocateDirect((i * i2) * 2);
        return this.byteBuffer;
    }

    public void SetCoordinates(float f, float f2, float f3, float f4) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SetCoordinates ");
        stringBuilder.append(f);
        String str = ",";
        stringBuilder.append(str);
        stringBuilder.append(f2);
        stringBuilder.append(" : ");
        stringBuilder.append(f3);
        stringBuilder.append(str);
        stringBuilder.append(f4);
        Log.i(TAG, stringBuilder.toString());
        this.leftScale = f;
        this.topScale = f2;
        this.rightScale = f3;
        this.bottomScale = f4;
    }

    private void saveBitmapToJPEG(int i, int i2) {
        i = TAG;
        i2 = new ByteArrayOutputStream();
        this.bitmap.compress(CompressFormat.JPEG, 100, i2);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(String.format("/sdcard/render_%d.jpg", new Object[]{Long.valueOf(System.currentTimeMillis())}));
            fileOutputStream.write(i2.toByteArray());
            fileOutputStream.flush();
            fileOutputStream.close();
            i2 = new StringBuilder();
            i2.append("saved jpg ");
            i2.append(fileOutputStream.toString());
            Log.i(i, i2.toString());
        } catch (int i22) {
            Log.w(i, "save jpg failed", i22);
        }
    }

    public void DrawByteBuffer() {
        ByteBuffer byteBuffer = this.byteBuffer;
        if (byteBuffer == null) {
            Log.w(TAG, "DrawByteBuffer null");
            return;
        }
        byteBuffer.rewind();
        this.bitmap.copyPixelsFromBuffer(this.byteBuffer);
        DrawBitmap();
    }

    public void DrawBitmap() {
        if (this.bitmap != null) {
            Canvas lockCanvas = this.surfaceHolder.lockCanvas();
            if (lockCanvas != null) {
                lockCanvas.drawBitmap(this.bitmap, this.source, this.dest, null);
                this.surfaceHolder.unlockCanvasAndPost(lockCanvas);
            }
        }
    }
}
