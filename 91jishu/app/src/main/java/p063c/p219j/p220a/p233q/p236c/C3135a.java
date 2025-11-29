package p063c.p219j.p220a.p233q.p236c;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p006b.p047k.p048a.C1216a;
import p063c.p219j.p220a.C3104b;
import p063c.p219j.p220a.p224n.p226b.p227b.C3124c;
import p063c.p219j.p220a.p233q.p241h.C3151a;

/* renamed from: c.j.a.q.c.a */
/* loaded from: classes.dex */
public class C3135a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.q.c.a$a */
    /* loaded from: classes.dex */
    public static class RunnableC3136a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f13142a;

        /* renamed from: b */
        final /* synthetic */ String f13143b;

        /* renamed from: c */
        final /* synthetic */ String f13144c;

        /* renamed from: d */
        final /* synthetic */ Bitmap f13145d;

        /* renamed from: e */
        final /* synthetic */ boolean f13146e;

        /* renamed from: f */
        final /* synthetic */ AbstractC3143b f13147f;

        /* renamed from: c.j.a.q.c.a$a$a */
        /* loaded from: classes.dex */
        class RunnableC3137a implements Runnable {
            RunnableC3137a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3136a.this.f13147f.mo5656c();
            }
        }

        /* renamed from: c.j.a.q.c.a$a$b */
        /* loaded from: classes.dex */
        class RunnableC3138b implements Runnable {

            /* renamed from: a */
            final /* synthetic */ File f13149a;

            RunnableC3138b(File file) {
                this.f13149a = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3136a.this.f13147f.mo5657b(this.f13149a);
            }
        }

        /* renamed from: c.j.a.q.c.a$a$c */
        /* loaded from: classes.dex */
        class RunnableC3139c implements Runnable {

            /* renamed from: a */
            final /* synthetic */ IOException f13151a;

            RunnableC3139c(IOException iOException) {
                this.f13151a = iOException;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3136a.this.f13147f.mo5658a(this.f13151a);
            }
        }

        RunnableC3136a(Activity activity, String str, String str2, Bitmap bitmap, boolean z, AbstractC3143b abstractC3143b) {
            this.f13142a = activity;
            this.f13143b = str;
            this.f13144c = str2;
            this.f13145d = bitmap;
            this.f13146e = z;
            this.f13147f = abstractC3143b;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT > 28) {
                C3135a.m14986g(this.f13142a, this.f13143b, this.f13144c, this.f13145d, this.f13146e, this.f13147f);
                return;
            }
            File file = new File(this.f13143b);
            if ((!file.exists() || !file.isDirectory()) && !file.mkdirs()) {
                this.f13142a.runOnUiThread(new RunnableC3137a());
                return;
            }
            try {
                File createTempFile = File.createTempFile(this.f13144c, ".png", file);
                FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                this.f13145d.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                if (this.f13146e) {
                    C3104b.m15048d(this.f13142a, createTempFile);
                }
                this.f13142a.runOnUiThread(new RunnableC3138b(createTempFile));
            } catch (IOException e) {
                this.f13142a.runOnUiThread(new RunnableC3139c(e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.q.c.a$b */
    /* loaded from: classes.dex */
    public static class RunnableC3140b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC3143b f13153a;

        RunnableC3140b(AbstractC3143b abstractC3143b) {
            this.f13153a = abstractC3143b;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13153a.mo5656c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.q.c.a$c */
    /* loaded from: classes.dex */
    public static class RunnableC3141c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f13154a;

        /* renamed from: b */
        final /* synthetic */ Uri f13155b;

        /* renamed from: c */
        final /* synthetic */ AbstractC3143b f13156c;

        RunnableC3141c(Activity activity, Uri uri, AbstractC3143b abstractC3143b) {
            this.f13154a = activity;
            this.f13155b = uri;
            this.f13156c = abstractC3143b;
        }

        @Override // java.lang.Runnable
        public void run() {
            String m14955b = C3151a.m14955b(this.f13154a, this.f13155b);
            if (m14955b == null) {
                this.f13156c.mo5656c();
            } else {
                this.f13156c.mo5657b(new File(m14955b));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.q.c.a$d */
    /* loaded from: classes.dex */
    public static class RunnableC3142d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC3143b f13157a;

        /* renamed from: b */
        final /* synthetic */ IOException f13158b;

        RunnableC3142d(AbstractC3143b abstractC3143b, IOException iOException) {
            this.f13157a = abstractC3143b;
            this.f13158b = iOException;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13157a.mo5658a(this.f13158b);
        }
    }

    /* renamed from: b */
    public static void m14991b(Context context, C3124c c3124c) {
        InputStream openInputStream;
        InputStream inputStream = null;
        try {
            openInputStream = context.getContentResolver().openInputStream(c3124c.f13093a);
        } catch (FileNotFoundException unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(openInputStream, null, options);
            c3124c.f13097e = options.outWidth;
            c3124c.f13098f = options.outHeight;
            if (openInputStream == null) {
                return;
            }
            openInputStream.close();
        } catch (FileNotFoundException unused2) {
            inputStream = openInputStream;
            if (inputStream == null) {
                return;
            }
            inputStream.close();
        } catch (Throwable th2) {
            th = th2;
            inputStream = openInputStream;
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    /* renamed from: c */
    public static Bitmap m14990c(View view) {
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    /* renamed from: d */
    public static Boolean m14989d(Context context, C3124c c3124c) {
        InputStream inputStream = null;
        try {
            try {
                try {
                    InputStream openInputStream = context.getContentResolver().openInputStream(c3124c.f13093a);
                    if (openInputStream == null) {
                        Boolean bool = Boolean.FALSE;
                        if (openInputStream != null) {
                            openInputStream.close();
                        }
                        return bool;
                    }
                    boolean z = true;
                    int m21258f = new C1216a(openInputStream).m21258f("Orientation", 1);
                    if (m21258f != 6 && m21258f != 8) {
                        z = false;
                    }
                    Boolean valueOf = Boolean.valueOf(z);
                    openInputStream.close();
                    return valueOf;
                } catch (IOException unused) {
                    Boolean bool2 = Boolean.FALSE;
                    if (0 != 0) {
                        inputStream.close();
                    }
                    return bool2;
                }
            } catch (FileNotFoundException unused2) {
                Boolean bool3 = Boolean.FALSE;
                if (0 != 0) {
                    inputStream.close();
                }
                return bool3;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                inputStream.close();
            }
            throw th;
        }
    }

    /* renamed from: e */
    public static void m14988e(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        System.gc();
    }

    /* renamed from: f */
    public static void m14987f(Activity activity, String str, String str2, Bitmap bitmap, boolean z, AbstractC3143b abstractC3143b) {
        new Thread(new RunnableC3136a(activity, str, str2, bitmap, z, abstractC3143b)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static void m14986g(Activity activity, String str, String str2, Bitmap bitmap, boolean z, AbstractC3143b abstractC3143b) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str2 + System.currentTimeMillis() + ".png");
        contentValues.put("mime_type", "image/png");
        int lastIndexOf = str.lastIndexOf("/");
        if (lastIndexOf == str.length()) {
            lastIndexOf = str.substring(0, lastIndexOf - 1).lastIndexOf("/");
        }
        contentValues.put("relative_path", "DCIM/" + str.substring(lastIndexOf + 1));
        ContentResolver contentResolver = activity.getContentResolver();
        Uri insert = contentResolver.insert(Environment.getExternalStorageState().equals("mounted") ? MediaStore.Images.Media.EXTERNAL_CONTENT_URI : MediaStore.Images.Media.INTERNAL_CONTENT_URI, contentValues);
        if (insert == null) {
            activity.runOnUiThread(new RunnableC3140b(abstractC3143b));
            return;
        }
        try {
            OutputStream openOutputStream = contentResolver.openOutputStream(insert);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, openOutputStream);
            if (openOutputStream != null) {
                openOutputStream.flush();
                openOutputStream.close();
            }
            activity.runOnUiThread(new RunnableC3141c(activity, insert, abstractC3143b));
        } catch (IOException e) {
            e.printStackTrace();
            activity.runOnUiThread(new RunnableC3142d(abstractC3143b, e));
        }
    }
}
