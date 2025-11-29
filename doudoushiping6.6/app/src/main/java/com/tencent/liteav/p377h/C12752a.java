package com.tencent.liteav.p377h;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.liteav.audio.AbstractC12335d;
import com.tencent.liteav.audio.C12333b;
import com.tencent.liteav.audio.impl.Record.C12347e;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p365g.C12455b;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.muxer.C12833c;
import com.tencent.liteav.videoencoder.AbstractC13034d;
import com.tencent.liteav.videoencoder.C13016a;
import com.tencent.liteav.videoencoder.TXSVideoEncoderParam;
import java.io.File;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: com.tencent.liteav.h.a */
/* loaded from: classes5.dex */
public class C12752a implements AbstractC12335d, AbstractC13034d {

    /* renamed from: c */
    private C12833c f44309c;

    /* renamed from: d */
    private C12754a f44310d;

    /* renamed from: e */
    private AbstractC12755b f44311e;

    /* renamed from: f */
    private long f44312f = 0;

    /* renamed from: g */
    private long f44313g = -1;

    /* renamed from: h */
    private boolean f44314h = false;

    /* renamed from: i */
    private Handler f44315i = new Handler(Looper.getMainLooper()) { // from class: com.tencent.liteav.h.a.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (C12752a.this.f44311e != null) {
                int i = message.what;
                if (i == 1) {
                    C12752a.this.f44311e.mo28455a(((Long) message.obj).longValue());
                } else if (i == 2) {
                    TXCLog.m29917d("TXCStreamRecord", "record complete. errcode = " + message.arg1 + ", errmsg = " + ((String) message.obj) + ", outputPath = " + C12752a.this.f44310d.f44322f + ", coverImage = " + C12752a.this.f44310d.f44323g);
                    if (message.arg1 == 0 && C12752a.this.f44310d.f44323g != null && !C12752a.this.f44310d.f44323g.isEmpty() && !C12462b.m29889a(C12752a.this.f44310d.f44322f, C12752a.this.f44310d.f44323g)) {
                        TXCLog.m29916e("TXCStreamRecord", "saveVideoThumb error. sourcePath = " + C12752a.this.f44310d.f44322f + ", coverImagePath = " + C12752a.this.f44310d.f44323g);
                    }
                    if (message.arg1 != 0) {
                        try {
                            File file = new File(C12752a.this.f44310d.f44322f);
                            if (file.exists()) {
                                file.delete();
                            }
                        } catch (Exception unused) {
                        }
                    }
                    C12752a.this.f44311e.mo28456a(message.arg1, (String) message.obj, C12752a.this.f44310d.f44322f, C12752a.this.f44310d.f44323g);
                }
            }
        }
    };

    /* renamed from: a */
    private C12347e f44307a = new C12347e();

    /* renamed from: b */
    private C13016a f44308b = new C13016a();

    /* renamed from: com.tencent.liteav.h.a$b */
    /* loaded from: classes5.dex */
    public interface AbstractC12755b {
        /* renamed from: a */
        void mo28456a(int i, String str, String str2, String str3);

        /* renamed from: a */
        void mo28455a(long j);
    }

    @Override // com.tencent.liteav.audio.AbstractC12335d
    public void onRecordError(int i, String str) {
    }

    @Override // com.tencent.liteav.audio.AbstractC12335d
    public void onRecordPcmData(byte[] bArr, long j, int i, int i2, int i3) {
    }

    @Override // com.tencent.liteav.audio.AbstractC12335d
    public void onRecordRawPcmData(byte[] bArr, long j, int i, int i2, int i3, boolean z) {
    }

    /* renamed from: com.tencent.liteav.h.a$a */
    /* loaded from: classes5.dex */
    public static class C12754a {

        /* renamed from: e */
        public EGLContext f44321e;

        /* renamed from: f */
        public String f44322f;

        /* renamed from: g */
        public String f44323g;

        /* renamed from: a */
        public int f44317a = 544;

        /* renamed from: b */
        public int f44318b = 960;

        /* renamed from: c */
        public int f44319c = 20;

        /* renamed from: d */
        public int f44320d = 1000;

        /* renamed from: h */
        public int f44324h = 0;

        /* renamed from: i */
        public int f44325i = 0;

        /* renamed from: j */
        public int f44326j = 16;

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("TXCStreamRecordParams: [width=" + this.f44317a);
            sb.append("; height=" + this.f44318b);
            sb.append("; fps=" + this.f44319c);
            sb.append("; bitrate=" + this.f44320d);
            sb.append("; channels=" + this.f44324h);
            sb.append("; samplerate=" + this.f44325i);
            sb.append("; bits=" + this.f44326j);
            sb.append("; EGLContext=" + this.f44321e);
            sb.append("; coveriamge=" + this.f44323g);
            sb.append("; outputpath=" + this.f44322f + "]");
            return sb.toString();
        }
    }

    public C12752a(Context context) {
        this.f44309c = new C12833c(context, 2);
    }

    /* renamed from: a */
    public void m28460a(AbstractC12755b bVar) {
        this.f44311e = bVar;
    }

    /* renamed from: a */
    public void m28461a(C12754a aVar) {
        this.f44310d = aVar;
        this.f44312f = 0L;
        this.f44313g = -1L;
        this.f44309c.mo28233a(this.f44310d.f44322f);
        if (aVar.f44324h > 0 && aVar.f44325i > 0 && aVar.f44326j > 0) {
            this.f44307a.m30394a(C12333b.f42035f, aVar.f44325i, aVar.f44324h, aVar.f44326j, new WeakReference<>(this));
            this.f44309c.mo28228b(C12462b.m29894a(this.f44310d.f44325i, this.f44310d.f44324h, 2));
            this.f44314h = true;
        }
        this.f44308b.setListener(this);
        TXSVideoEncoderParam tXSVideoEncoderParam = new TXSVideoEncoderParam();
        tXSVideoEncoderParam.width = this.f44310d.f44317a;
        tXSVideoEncoderParam.height = this.f44310d.f44318b;
        tXSVideoEncoderParam.fps = this.f44310d.f44319c;
        tXSVideoEncoderParam.glContext = this.f44310d.f44321e;
        tXSVideoEncoderParam.annexb = true;
        tXSVideoEncoderParam.appendSpsPps = false;
        this.f44308b.setBitrate(this.f44310d.f44320d);
        this.f44308b.start(tXSVideoEncoderParam);
    }

    /* renamed from: a */
    public void m28466a() {
        this.f44314h = false;
        this.f44307a.m30395a();
        this.f44308b.stop();
        if (this.f44309c.mo28229b() < 0) {
            Handler handler = this.f44315i;
            handler.sendMessage(Message.obtain(handler, 2, 1, 0, "mp4合成失败"));
            return;
        }
        Handler handler2 = this.f44315i;
        handler2.sendMessage(Message.obtain(handler2, 2, 0, 0, ""));
    }

    /* renamed from: a */
    public void m28464a(int i, long j) {
        this.f44308b.pushVideoFrame(i, this.f44310d.f44317a, this.f44310d.f44318b, j);
    }

    /* renamed from: a */
    public void m28458a(byte[] bArr, long j) {
        if (this.f44314h) {
            this.f44307a.m30391a(bArr, j);
        } else {
            TXCLog.m29916e("TXCStreamRecord", "drainAudio fail because of not init yet!");
        }
    }

    /* renamed from: a */
    public static String m28462a(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            String valueOf = String.valueOf(System.currentTimeMillis() / 1000);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
            String format = simpleDateFormat.format(new Date(Long.valueOf(valueOf + "000").longValue()));
            String a = m28463a(context);
            return new File(a, String.format("TXUGC_%s" + str, format)).getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static String m28463a(Context context) {
        if ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) {
            return context.getExternalFilesDir(Environment.DIRECTORY_MOVIES).getPath();
        }
        return context.getFilesDir().getPath();
    }

    /* renamed from: a */
    private String m28465a(int i) {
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
        Handler handler = this.f44315i;
        handler.sendMessage(Message.obtain(handler, 2, 1, 0, str));
        return str;
    }

    @Override // com.tencent.liteav.audio.AbstractC12335d
    public void onRecordEncData(byte[] bArr, long j, int i, int i2, int i3) {
        this.f44309c.mo28230a(bArr, 0, bArr.length, j * 1000, 1);
    }

    @Override // com.tencent.liteav.videoencoder.AbstractC13034d
    public void onEncodeNAL(C12455b bVar, int i) {
        if (i == 0) {
            this.f44309c.mo28226b(bVar.nalData, 0, bVar.nalData.length, bVar.pts * 1000, bVar.info.flags);
            if (this.f44313g < 0) {
                this.f44313g = bVar.pts;
            }
            if (bVar.pts > this.f44312f + 500) {
                Handler handler = this.f44315i;
                handler.sendMessage(Message.obtain(handler, 1, new Long(bVar.pts - this.f44313g)));
                this.f44312f = bVar.pts;
                return;
            }
            return;
        }
        String a = m28465a(i);
        TXCLog.m29916e("TXCStreamRecord", "video encode error! errmsg: " + a);
    }

    @Override // com.tencent.liteav.videoencoder.AbstractC13034d
    public void onEncodeFormat(MediaFormat mediaFormat) {
        this.f44309c.mo28234a(mediaFormat);
        if (this.f44309c.mo28225c() && this.f44309c.mo28237a() < 0) {
            Handler handler = this.f44315i;
            handler.sendMessage(Message.obtain(handler, 2, 1, 0, "mp4封装器启动失败"));
        }
    }
}
