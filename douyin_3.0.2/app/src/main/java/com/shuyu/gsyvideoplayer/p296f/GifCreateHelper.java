package com.shuyu.gsyvideoplayer.p296f;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ThumbnailUtils;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoGifSaveListener;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoShotSaveListener;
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
    private boolean f30173a;

    /* renamed from: b */
    private StandardGSYVideoPlayer f30174b;

    /* renamed from: c */
    private C5660a f30175c;

    /* renamed from: d */
    private Timer f30176d;

    /* renamed from: e */
    private List<String> f30177e;

    /* renamed from: f */
    private File f30178f;

    /* renamed from: g */
    private GSYVideoGifSaveListener f30179g;

    /* renamed from: h */
    private int f30180h;

    /* renamed from: i */
    private int f30181i;

    /* renamed from: j */
    private int f30182j;

    /* renamed from: k */
    private int f30183k;

    public GifCreateHelper(StandardGSYVideoPlayer standardGSYVideoPlayer, GSYVideoGifSaveListener cVar) {
        this(standardGSYVideoPlayer, cVar, 0, 1, 5, 50);
    }

    public GifCreateHelper(StandardGSYVideoPlayer standardGSYVideoPlayer, GSYVideoGifSaveListener cVar, int i, int i2, int i3, int i4) {
        this.f30173a = true;
        this.f30176d = new Timer();
        this.f30177e = new ArrayList();
        this.f30180h = 0;
        this.f30181i = 1;
        this.f30182j = 5;
        this.f30183k = 50;
        this.f30174b = standardGSYVideoPlayer;
        this.f30179g = cVar;
        this.f30180h = i;
        this.f30181i = i2;
        this.f30182j = i3;
        this.f30183k = i4;
    }

    /* renamed from: a */
    public void m5463a(File file) {
        this.f30178f = file;
        m5466a();
        this.f30177e.clear();
        this.f30175c = new C5660a();
        this.f30176d.schedule(this.f30175c, 0L, this.f30183k);
    }

    /* renamed from: b */
    public void m5459b(final File file) {
        m5466a();
        this.f30173a = true;
        new Thread(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.g.1
            @Override // java.lang.Runnable
            public void run() {
                if (GifCreateHelper.this.f30177e.size() > 2) {
                    GifCreateHelper gVar = GifCreateHelper.this;
                    gVar.m5462a(file, gVar.f30177e, GifCreateHelper.this.f30180h, GifCreateHelper.this.f30181i, GifCreateHelper.this.f30182j, GifCreateHelper.this.f30179g);
                    return;
                }
                GifCreateHelper.this.f30179g.m5691a(false, (File) null);
            }
        }).start();
    }

    /* renamed from: a */
    public void m5466a() {
        C5660a aVar = this.f30175c;
        if (aVar != null) {
            aVar.cancel();
            this.f30175c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m5461b() {
        File file = this.f30178f;
        this.f30174b.m5179a(new File(file, "GSY-TMP-FRAME" + System.currentTimeMillis() + ".tmp"), new GSYVideoShotSaveListener() { // from class: com.shuyu.gsyvideoplayer.f.g.2
            @Override // com.shuyu.gsyvideoplayer.p293c.GSYVideoShotSaveListener
            /* renamed from: a */
            public void mo5453a(boolean z, File file2) {
                GifCreateHelper.this.f30173a = true;
                if (z) {
                    Debuger.m5571c(" SUCCESS CREATE FILE " + file2.getAbsolutePath());
                    GifCreateHelper.this.f30177e.add(file2.getAbsolutePath());
                }
            }
        });
    }

    /* renamed from: a */
    public void m5462a(File file, List<String> list, int i, int i2, int i3, GSYVideoGifSaveListener cVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        AnimatedGifEncoder aVar = new AnimatedGifEncoder();
        aVar.m5616a(byteArrayOutputStream);
        aVar.m5609c(0);
        aVar.m5619a(i);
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
            aVar.m5617a(extractThumbnail);
            decodeFile.recycle();
            extractThumbnail.recycle();
            i4++;
            cVar.m5692a(i4, list.size());
        }
        aVar.m5621a();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file.getPath());
            byteArrayOutputStream.writeTo(fileOutputStream);
            byteArrayOutputStream.flush();
            fileOutputStream.flush();
            byteArrayOutputStream.close();
            fileOutputStream.close();
            cVar.m5691a(true, file);
        } catch (IOException e) {
            e.printStackTrace();
            cVar.m5691a(false, file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GifCreateHelper.java */
    /* renamed from: com.shuyu.gsyvideoplayer.f.g$a */
    /* loaded from: classes2.dex */
    public class C5660a extends TimerTask {
        private C5660a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (GifCreateHelper.this.f30173a) {
                GifCreateHelper.this.f30173a = false;
                GifCreateHelper.this.m5461b();
            }
        }
    }
}
