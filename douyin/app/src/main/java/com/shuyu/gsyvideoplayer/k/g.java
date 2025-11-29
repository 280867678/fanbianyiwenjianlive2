package com.shuyu.gsyvideoplayer.k;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ThumbnailUtils;
import com.shuyu.gsyvideoplayer.g.f;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: GifCreateHelper.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private boolean f9530a;

    /* renamed from: b  reason: collision with root package name */
    private StandardGSYVideoPlayer f9531b;

    /* renamed from: c  reason: collision with root package name */
    private c f9532c;

    /* renamed from: d  reason: collision with root package name */
    private Timer f9533d;
    private List<String> e;
    private File f;
    private com.shuyu.gsyvideoplayer.g.c g;
    private int h;
    private int i;
    private int j;
    private int k;

    /* compiled from: GifCreateHelper.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        final /* synthetic */ File o0;

        a(File file) {
            this.o0 = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.e.size() > 2) {
                g gVar = g.this;
                gVar.a(this.o0, gVar.e, g.this.h, g.this.i, g.this.j, g.this.g);
                return;
            }
            g.this.g.a(false, (File) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifCreateHelper.java */
    /* loaded from: classes2.dex */
    public class b implements f {
        b() {
        }

        @Override // com.shuyu.gsyvideoplayer.g.f
        public void a(boolean z, File file) {
            g.this.f9530a = true;
            if (z) {
                com.shuyu.gsyvideoplayer.k.c.a(" SUCCESS CREATE FILE " + file.getAbsolutePath());
                g.this.e.add(file.getAbsolutePath());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GifCreateHelper.java */
    /* loaded from: classes2.dex */
    public class c extends TimerTask {
        private c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (g.this.f9530a) {
                g.this.f9530a = false;
                g.this.b();
            }
        }

        /* synthetic */ c(g gVar, a aVar) {
            this();
        }
    }

    public g(StandardGSYVideoPlayer standardGSYVideoPlayer, com.shuyu.gsyvideoplayer.g.c cVar) {
        this(standardGSYVideoPlayer, cVar, 0, 1, 5, 50);
    }

    public g(StandardGSYVideoPlayer standardGSYVideoPlayer, com.shuyu.gsyvideoplayer.g.c cVar, int i, int i2, int i3, int i4) {
        this.f9530a = true;
        this.f9533d = new Timer();
        this.e = new ArrayList();
        this.h = 0;
        this.i = 1;
        this.j = 5;
        this.k = 50;
        this.f9531b = standardGSYVideoPlayer;
        this.g = cVar;
        this.h = i;
        this.i = i2;
        this.j = i3;
        this.k = i4;
    }

    public void b(File file) {
        a();
        this.f9530a = true;
        new Thread(new a(file)).start();
    }

    public void a(File file) {
        this.f = file;
        a();
        this.e.clear();
        this.f9532c = new c(this, null);
        this.f9533d.schedule(this.f9532c, 0L, this.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        File file = this.f;
        this.f9531b.a(new File(file, "GSY-TMP-FRAME" + System.currentTimeMillis() + ".tmp"), new b());
    }

    public void a() {
        c cVar = this.f9532c;
        if (cVar != null) {
            cVar.cancel();
            this.f9532c = null;
        }
    }

    public void a(File file, List<String> list, int i, int i2, int i3, com.shuyu.gsyvideoplayer.g.c cVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        com.shuyu.gsyvideoplayer.k.a aVar = new com.shuyu.gsyvideoplayer.k.a();
        aVar.a(byteArrayOutputStream);
        aVar.e(0);
        aVar.b(i);
        int i4 = 0;
        while (i4 < list.size()) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = i2;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(list.get(i4), options);
            double d2 = i3;
            double d3 = options.outWidth / d2;
            double d4 = options.outHeight / d2;
            options.inJustDecodeBounds = false;
            Bitmap decodeFile = BitmapFactory.decodeFile(list.get(i4), options);
            Bitmap extractThumbnail = ThumbnailUtils.extractThumbnail(decodeFile, (int) d3, (int) d4);
            aVar.a(extractThumbnail);
            decodeFile.recycle();
            extractThumbnail.recycle();
            i4++;
            cVar.a(i4, list.size());
        }
        aVar.b();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file.getPath());
            byteArrayOutputStream.writeTo(fileOutputStream);
            byteArrayOutputStream.flush();
            fileOutputStream.flush();
            byteArrayOutputStream.close();
            fileOutputStream.close();
            cVar.a(true, file);
        } catch (IOException e) {
            e.printStackTrace();
            cVar.a(false, file);
        }
    }
}
