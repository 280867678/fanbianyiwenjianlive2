package com.shuyu.gsyvideoplayer.p325f;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ThumbnailUtils;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoGifSaveListener;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.shuyu.gsyvideoplayer.f.g */
/* loaded from: classes2.dex */
public class GifCreateHelper {

    /* renamed from: a */
    private boolean f33806a;

    /* renamed from: b */
    private StandardGSYVideoPlayer f33807b;

    /* renamed from: c */
    private C6732a f33808c;

    /* renamed from: d */
    private Timer f33809d;

    /* renamed from: e */
    private List<String> f33810e;

    /* renamed from: f */
    private File f33811f;

    /* renamed from: g */
    private GSYVideoGifSaveListener f33812g;

    /* renamed from: h */
    private int f33813h;

    /* renamed from: i */
    private int f33814i;

    /* renamed from: j */
    private int f33815j;

    /* renamed from: k */
    private int f33816k;

    public GifCreateHelper(StandardGSYVideoPlayer standardGSYVideoPlayer, GSYVideoGifSaveListener cVar) {
        this(standardGSYVideoPlayer, cVar, 0, 1, 5, 50);
    }

    public GifCreateHelper(StandardGSYVideoPlayer standardGSYVideoPlayer, GSYVideoGifSaveListener cVar, int i, int i2, int i3, int i4) {
        this.f33806a = true;
        this.f33809d = new Timer();
        this.f33810e = new ArrayList();
        this.f33813h = 0;
        this.f33814i = 1;
        this.f33815j = 5;
        this.f33816k = 50;
        this.f33807b = standardGSYVideoPlayer;
        this.f33812g = cVar;
        this.f33813h = i;
        this.f33814i = i2;
        this.f33815j = i3;
        this.f33816k = i4;
    }

    /* renamed from: a */
    public void m5384a(File file) {
        this.f33811f = file;
        m5387a();
        this.f33810e.clear();
        this.f33808c = new C6732a();
        this.f33809d.schedule(this.f33808c, 0L, this.f33816k);
    }

    /* renamed from: b */
    public void m5380b(final File file) {
        m5387a();
        this.f33806a = true;
        new Thread(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.g.1
            @Override // java.lang.Runnable
            public void run() {
                if (GifCreateHelper.this.f33810e.size() > 2) {
                    GifCreateHelper gVar = GifCreateHelper.this;
                    gVar.m5383a(file, gVar.f33810e, GifCreateHelper.this.f33813h, GifCreateHelper.this.f33814i, GifCreateHelper.this.f33815j, GifCreateHelper.this.f33812g);
                    return;
                }
                GifCreateHelper.this.f33812g.m5612a(false, (File) null);
            }
        }).start();
    }

    /* renamed from: a */
    public void m5387a() {
        C6732a aVar = this.f33808c;
        if (aVar != null) {
            aVar.cancel();
            this.f33808c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m5382b() {
        File file = this.f33811f;
        this.f33807b.m5100a(new File(file, "GSY-TMP-FRAME" + System.currentTimeMillis() + ".tmp"), new GSYVideoShotSaveListener() { // from class: com.shuyu.gsyvideoplayer.f.g.2
            @Override // com.shuyu.gsyvideoplayer.p322c.GSYVideoShotSaveListener
            /* renamed from: a */
            public void mo5374a(boolean z, File file2) {
                GifCreateHelper.this.f33806a = true;
                if (z) {
                    Debuger.m5492c(" SUCCESS CREATE FILE " + file2.getAbsolutePath());
                    GifCreateHelper.this.f33810e.add(file2.getAbsolutePath());
                }
            }
        });
    }

    /* renamed from: a */
    public void m5383a(File file, List<String> list, int i, int i2, int i3, GSYVideoGifSaveListener cVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        AnimatedGifEncoder aVar = new AnimatedGifEncoder();
        aVar.m5537a(byteArrayOutputStream);
        aVar.m5530c(0);
        aVar.m5540a(i);
        int i4 = 0;
        while (i4 < list.size()) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = i2;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(list.get(i4), options);
            double d = i3;
            double d2 = options.outWidth / d;
            double d3 = options.outHeight / d;
            options.inJustDecodeBounds = false;
            Bitmap decodeFile = BitmapFactory.decodeFile(list.get(i4), options);
            Bitmap extractThumbnail = ThumbnailUtils.extractThumbnail(decodeFile, (int) d2, (int) d3);
            aVar.m5538a(extractThumbnail);
            decodeFile.recycle();
            extractThumbnail.recycle();
            i4++;
            cVar.m5613a(i4, list.size());
        }
        aVar.m5542a();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file.getPath());
            byteArrayOutputStream.writeTo(fileOutputStream);
            byteArrayOutputStream.flush();
            fileOutputStream.flush();
            byteArrayOutputStream.close();
            fileOutputStream.close();
            cVar.m5612a(true, file);
        } catch (IOException e) {
            e.printStackTrace();
            cVar.m5612a(false, file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GifCreateHelper.java */
    /* renamed from: com.shuyu.gsyvideoplayer.f.g$a */
    /* loaded from: classes2.dex */
    public class C6732a extends TimerTask {
        private C6732a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (GifCreateHelper.this.f33806a) {
                GifCreateHelper.this.f33806a = false;
                GifCreateHelper.this.m5382b();
            }
        }
    }
}
