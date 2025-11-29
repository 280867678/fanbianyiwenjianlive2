package com.tencent.liteav.p379j;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.os.Environment;
import com.tencent.liteav.basic.p363e.C12431g;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.tencent.liteav.j.d */
/* loaded from: classes5.dex */
public class C12782d {

    /* renamed from: d */
    private static final String f44417d = Environment.getExternalStorageDirectory().getPath();

    /* renamed from: e */
    private static final String f44418e = f44417d + File.separator + "src.h264";

    /* renamed from: f */
    private static final String f44419f = f44417d + File.separator + "src.aac";

    /* renamed from: g */
    private static final String f44420g = f44417d + File.separator + "src.pcm";

    /* renamed from: a */
    public static FileOutputStream f44414a = null;

    /* renamed from: b */
    public static FileOutputStream f44415b = null;

    /* renamed from: c */
    public static FileOutputStream f44416c = null;

    /* renamed from: a */
    public static Bitmap m28432a(int i, int i2, int i3) {
        Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        ByteBuffer order = ByteBuffer.allocate(i2 * i3 * 4).order(ByteOrder.nativeOrder());
        order.position(0);
        C12431g gVar = new C12431g();
        gVar.mo29655c();
        GLES20.glViewport(0, 0, i2, i3);
        gVar.m30027b(i);
        GLES20.glReadPixels(0, 0, i2, i3, 6408, 5121, order);
        createBitmap.copyPixelsFromBuffer(order);
        gVar.mo28353e();
        return createBitmap;
    }
}
