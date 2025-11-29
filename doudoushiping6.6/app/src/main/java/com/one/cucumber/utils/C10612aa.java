package com.one.cucumber.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ThumbnailUtils;
import android.os.Environment;
import com.one.cucumber.C8607R;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11646c;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11649f;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import p477jc.glide.gifencoder.AnimatedGifEncoder;

/* renamed from: com.one.cucumber.utils.aa */
/* loaded from: classes4.dex */
public class C10612aa {

    /* renamed from: a */
    private static final int f36075a = 100;

    /* renamed from: b */
    private static final int f36076b = 1;

    /* renamed from: c */
    private static final int f36077c = 400;

    /* renamed from: d */
    private boolean f36078d;

    /* renamed from: e */
    private StandardGSYVideoPlayer f36079e;

    /* renamed from: f */
    private C10615a f36080f;

    /* renamed from: g */
    private Timer f36081g;

    /* renamed from: h */
    private List<String> f36082h;

    /* renamed from: i */
    private File f36083i;

    /* renamed from: j */
    private AbstractC11646c f36084j;

    /* renamed from: k */
    private int f36085k;

    /* renamed from: l */
    private int f36086l;

    /* renamed from: m */
    private int f36087m;

    /* renamed from: n */
    private Context f36088n;

    public C10612aa(StandardGSYVideoPlayer standardGSYVideoPlayer, AbstractC11646c cVar) {
        this(standardGSYVideoPlayer, cVar, 100, 1, 1);
    }

    public C10612aa(StandardGSYVideoPlayer standardGSYVideoPlayer, AbstractC11646c cVar, int i, int i2, int i3) {
        this.f36078d = true;
        this.f36081g = new Timer();
        this.f36082h = new ArrayList();
        this.f36085k = 100;
        this.f36086l = 1;
        this.f36087m = 100;
        this.f36079e = standardGSYVideoPlayer;
        this.f36084j = cVar;
        this.f36085k = i;
        this.f36086l = i2;
        this.f36087m = i3;
        this.f36088n = standardGSYVideoPlayer.getContext();
    }

    /* renamed from: a */
    public void m36703a(File file) {
        this.f36083i = file;
        m36701b();
        this.f36082h.clear();
        this.f36080f = new C10615a();
        this.f36081g.schedule(this.f36080f, 0L, this.f36087m);
    }

    /* renamed from: a */
    public void m36706a() {
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "video_gif_" + System.currentTimeMillis() + ".gif");
        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    m36699b(file);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    private void m36699b(final File file) {
        m36701b();
        this.f36078d = true;
        new Thread(new Runnable() { // from class: com.one.cucumber.utils.aa.1
            @Override // java.lang.Runnable
            public void run() {
                if (C10612aa.this.f36082h.size() > 2) {
                    C10612aa aaVar = C10612aa.this;
                    aaVar.m36702a(file, aaVar.f36082h, C10612aa.this.f36085k, C10612aa.this.f36086l, C10612aa.this.f36084j);
                    return;
                }
                C10612aa.this.f36084j.mo33105a(false, (File) null);
            }
        }).start();
    }

    /* renamed from: b */
    public void m36701b() {
        C10615a aVar = this.f36080f;
        if (aVar != null) {
            aVar.cancel();
            this.f36080f = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m36698c() {
        File file = this.f36083i;
        this.f36079e.saveFrame(new File(file, "GSY-TMP-FRAME" + System.currentTimeMillis() + ".tmp"), new AbstractC11649f() { // from class: com.one.cucumber.utils.aa.2
            @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11649f
            public void result(boolean z, File file2) {
                C10612aa.this.f36078d = true;
                if (z) {
                    C10612aa.this.f36082h.add(file2.getAbsolutePath());
                }
            }
        });
    }

    /* renamed from: a */
    public void m36702a(File file, List<String> list, int i, int i2, AbstractC11646c cVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        AnimatedGifEncoder animatedGifEncoder = new AnimatedGifEncoder();
        animatedGifEncoder.start(byteArrayOutputStream);
        boolean z = false;
        animatedGifEncoder.setRepeat(0);
        animatedGifEncoder.setDelay(i);
        Bitmap bitmap = null;
        String str = "";
        int i3 = 0;
        while (i3 < list.size()) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = i2;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(list.get(i3), options);
            double d = options.outHeight;
            Double.isNaN(d);
            double d2 = options.outWidth;
            Double.isNaN(d2);
            double d3 = (d * 400.0d) / d2;
            options.inJustDecodeBounds = z;
            if (bitmap == null) {
                bitmap = BitmapFactory.decodeResource(this.f36079e.getResources(), C8607R.C8609drawable.video_def_watermark_for_gif, options);
                str = "https://ding666.app";
            }
            Bitmap decodeFile = BitmapFactory.decodeFile(list.get(i3), options);
            int i4 = i3;
            Bitmap extractThumbnail = ThumbnailUtils.extractThumbnail(decodeFile, (int) 400.0d, (int) d3);
            Bitmap e = C10678bc.m36357e(str, extractThumbnail, bitmap, 5, 5);
            animatedGifEncoder.addFrame(e);
            decodeFile.recycle();
            extractThumbnail.recycle();
            e.recycle();
            i3 = i4 + 1;
            cVar.mo33106a(i3, list.size());
            z = false;
        }
        bitmap.recycle();
        animatedGifEncoder.finish();
        try {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file.getPath());
                    byteArrayOutputStream.writeTo(fileOutputStream);
                    byteArrayOutputStream.flush();
                    fileOutputStream.flush();
                    byteArrayOutputStream.close();
                    fileOutputStream.close();
                    cVar.mo33105a(true, file);
                    if (list.size() > 0) {
                        for (String str2 : list) {
                            File file2 = new File(str2);
                            if (file2.exists()) {
                                file2.delete();
                            }
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } catch (IOException e3) {
                e3.printStackTrace();
                cVar.mo33105a(false, file);
                if (list.size() > 0) {
                    for (String str3 : list) {
                        File file3 = new File(str3);
                        if (file3.exists()) {
                            file3.delete();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            try {
                if (list.size() > 0) {
                    for (String str4 : list) {
                        File file4 = new File(str4);
                        if (file4.exists()) {
                            file4.delete();
                        }
                    }
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.utils.aa$a */
    /* loaded from: classes4.dex */
    public class C10615a extends TimerTask {
        private C10615a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (C10612aa.this.f36078d) {
                C10612aa.this.f36078d = false;
                C10612aa.this.m36698c();
            }
        }
    }
}
