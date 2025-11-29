package com.tencent.liteav.h;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.liteav.audio.d;
import com.tencent.liteav.audio.impl.Record.e;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.muxer.c;
import com.tencent.liteav.videoencoder.TXSVideoEncoderParam;
import java.io.File;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.microedition.khronos.egl.EGLContext;

/* compiled from: TXCStreamRecord.java */
/* loaded from: classes3.dex */
public class a implements d, com.tencent.liteav.videoencoder.d {
    private c c;
    private C0082a d;
    private b e;
    private long f = 0;
    private long g = -1;
    private boolean h = false;
    private Handler i = new Handler(Looper.getMainLooper()) { // from class: com.tencent.liteav.h.a.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (a.this.e != null) {
                int i = message.what;
                if (i == 1) {
                    a.this.e.a(((Long) message.obj).longValue());
                } else if (i == 2) {
                    TXCLog.d("TXCStreamRecord", "record complete. errcode = " + message.arg1 + ", errmsg = " + ((String) message.obj) + ", outputPath = " + a.this.d.f + ", coverImage = " + a.this.d.g);
                    if (message.arg1 == 0 && a.this.d.g != null && !a.this.d.g.isEmpty() && !com.tencent.liteav.basic.util.b.a(a.this.d.f, a.this.d.g)) {
                        TXCLog.e("TXCStreamRecord", "saveVideoThumb error. sourcePath = " + a.this.d.f + ", coverImagePath = " + a.this.d.g);
                    }
                    if (message.arg1 != 0) {
                        try {
                            File file = new File(a.this.d.f);
                            if (file.exists()) {
                                file.delete();
                            }
                        } catch (Exception unused) {
                        }
                    }
                    a.this.e.a(message.arg1, (String) message.obj, a.this.d.f, a.this.d.g);
                }
            }
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private e f1194a = new e();

    /* renamed from: b  reason: collision with root package name */
    private com.tencent.liteav.videoencoder.a f1195b = new com.tencent.liteav.videoencoder.a();

    /* compiled from: TXCStreamRecord.java */
    /* loaded from: classes3.dex */
    public interface b {
        void a(int i, String str, String str2, String str3);

        void a(long j);
    }

    @Override // com.tencent.liteav.audio.d
    public void onRecordError(int i, String str) {
    }

    @Override // com.tencent.liteav.audio.d
    public void onRecordPcmData(byte[] bArr, long j, int i, int i2, int i3) {
    }

    @Override // com.tencent.liteav.audio.d
    public void onRecordRawPcmData(byte[] bArr, long j, int i, int i2, int i3, boolean z) {
    }

    /* compiled from: TXCStreamRecord.java */
    /* renamed from: com.tencent.liteav.h.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0082a {
        public EGLContext e;
        public String f;
        public String g;

        /* renamed from: a  reason: collision with root package name */
        public int f1197a = 544;

        /* renamed from: b  reason: collision with root package name */
        public int f1198b = 960;
        public int c = 20;
        public int d = 1000;
        public int h = 0;
        public int i = 0;
        public int j = 16;

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("TXCStreamRecordParams: [width=" + this.f1197a);
            sb.append("; height=" + this.f1198b);
            sb.append("; fps=" + this.c);
            sb.append("; bitrate=" + this.d);
            sb.append("; channels=" + this.h);
            sb.append("; samplerate=" + this.i);
            sb.append("; bits=" + this.j);
            sb.append("; EGLContext=" + this.e);
            sb.append("; coveriamge=" + this.g);
            sb.append("; outputpath=" + this.f + "]");
            return sb.toString();
        }
    }

    public a(Context context) {
        this.c = new c(context, 2);
    }

    public void a(b bVar) {
        this.e = bVar;
    }

    public void a(C0082a aVar) {
        int i;
        int i2;
        this.d = aVar;
        this.f = 0L;
        this.g = -1L;
        this.c.a(this.d.f);
        int i3 = aVar.h;
        if (i3 > 0 && (i = aVar.i) > 0 && (i2 = aVar.j) > 0) {
            this.f1194a.a(com.tencent.liteav.audio.b.f, i, i3, i2, new WeakReference<>(this));
            C0082a aVar2 = this.d;
            this.c.b(com.tencent.liteav.basic.util.b.a(aVar2.i, aVar2.h, 2));
            this.h = true;
        }
        this.f1195b.setListener(this);
        TXSVideoEncoderParam tXSVideoEncoderParam = new TXSVideoEncoderParam();
        C0082a aVar3 = this.d;
        tXSVideoEncoderParam.width = aVar3.f1197a;
        tXSVideoEncoderParam.height = aVar3.f1198b;
        tXSVideoEncoderParam.fps = aVar3.c;
        tXSVideoEncoderParam.glContext = aVar3.e;
        tXSVideoEncoderParam.annexb = true;
        tXSVideoEncoderParam.appendSpsPps = false;
        this.f1195b.setBitrate(aVar3.d);
        this.f1195b.start(tXSVideoEncoderParam);
    }

    public void a() {
        this.h = false;
        this.f1194a.a();
        this.f1195b.stop();
        if (this.c.b() < 0) {
            Handler handler = this.i;
            handler.sendMessage(Message.obtain(handler, 2, 1, 0, "mp4合成失败"));
            return;
        }
        Handler handler2 = this.i;
        handler2.sendMessage(Message.obtain(handler2, 2, 0, 0, ""));
    }

    public void a(int i, long j) {
        com.tencent.liteav.videoencoder.a aVar = this.f1195b;
        C0082a aVar2 = this.d;
        aVar.pushVideoFrame(i, aVar2.f1197a, aVar2.f1198b, j);
    }

    public void a(byte[] bArr, long j) {
        if (this.h) {
            this.f1194a.a(bArr, j);
        } else {
            TXCLog.e("TXCStreamRecord", "drainAudio fail because of not init yet!");
        }
    }

    public static String a(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            String valueOf = String.valueOf(System.currentTimeMillis() / 1000);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
            String format = simpleDateFormat.format(new Date(Long.valueOf(valueOf + "000").longValue()));
            String a2 = a(context);
            return new File(a2, String.format("TXUGC_%s" + str, format)).getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String a(Context context) {
        if ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) {
            return context.getExternalFilesDir(Environment.DIRECTORY_MOVIES).getPath();
        }
        return context.getFilesDir().getPath();
    }

    private String a(int i) {
        String str;
        switch (i) {
            case 10000002:
                str = "未启动视频编码器";
                break;
            case 10000003:
                str = "非法视频输入参数";
                break;
            case 10000004:
                str = "视频编码初始化失败";
                break;
            case 10000005:
                str = "视频编码失败";
                break;
            default:
                str = "";
                break;
        }
        Handler handler = this.i;
        handler.sendMessage(Message.obtain(handler, 2, 1, 0, str));
        return str;
    }

    @Override // com.tencent.liteav.audio.d
    public void onRecordEncData(byte[] bArr, long j, int i, int i2, int i3) {
        this.c.a(bArr, 0, bArr.length, j * 1000, 1);
    }

    @Override // com.tencent.liteav.videoencoder.d
    public void onEncodeNAL(com.tencent.liteav.basic.g.b bVar, int i) {
        if (i == 0) {
            c cVar = this.c;
            byte[] bArr = bVar.nalData;
            cVar.b(bArr, 0, bArr.length, bVar.pts * 1000, bVar.info.flags);
            if (this.g < 0) {
                this.g = bVar.pts;
            }
            long j = bVar.pts;
            if (j > this.f + 500) {
                Handler handler = this.i;
                handler.sendMessage(Message.obtain(handler, 1, new Long(j - this.g)));
                this.f = bVar.pts;
                return;
            }
            return;
        }
        String a2 = a(i);
        TXCLog.e("TXCStreamRecord", "video encode error! errmsg: " + a2);
    }

    @Override // com.tencent.liteav.videoencoder.d
    public void onEncodeFormat(MediaFormat mediaFormat) {
        this.c.a(mediaFormat);
        if (this.c.c() && this.c.a() < 0) {
            Handler handler = this.i;
            handler.sendMessage(Message.obtain(handler, 2, 1, 0, "mp4封装器启动失败"));
        }
    }
}
