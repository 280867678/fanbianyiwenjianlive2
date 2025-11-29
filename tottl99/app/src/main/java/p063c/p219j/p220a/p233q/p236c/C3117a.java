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
import p006b.p047k.p048a.C1198a;
import p063c.p219j.p220a.C3086b;
import p063c.p219j.p220a.p224n.p226b.p227b.C3106c;
import p063c.p219j.p220a.p233q.p241h.C3133a;

/* renamed from: c.j.a.q.c.a */
/* loaded from: classes.dex */
public class C3117a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.q.c.a$a */
    /* loaded from: classes.dex */
    public static class RunnableC3118a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f13136a;

        /* renamed from: b */
        final /* synthetic */ String f13137b;

        /* renamed from: c */
        final /* synthetic */ String f13138c;

        /* renamed from: d */
        final /* synthetic */ Bitmap f13139d;

        /* renamed from: e */
        final /* synthetic */ boolean f13140e;

        /* renamed from: f */
        final /* synthetic */ AbstractC3125b f13141f;

        /* renamed from: c.j.a.q.c.a$a$a */
        /* loaded from: classes.dex */
        class RunnableC3119a implements Runnable {
            RunnableC3119a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3118a.this.f13141f.mo10561c();
            }
        }

        /* renamed from: c.j.a.q.c.a$a$b */
        /* loaded from: classes.dex */
        class RunnableC3120b implements Runnable {

            /* renamed from: a */
            final /* synthetic */ File f13143a;

            RunnableC3120b(File file) {
                this.f13143a = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3118a.this.f13141f.mo10560b(this.f13143a);
            }
        }

        /* renamed from: c.j.a.q.c.a$a$c */
        /* loaded from: classes.dex */
        class RunnableC3121c implements Runnable {

            /* renamed from: a */
            final /* synthetic */ IOException f13145a;

            RunnableC3121c(IOException iOException) {
                this.f13145a = iOException;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3118a.this.f13141f.mo10559a(this.f13145a);
            }
        }

        RunnableC3118a(Activity activity, String str, String str2, Bitmap bitmap, boolean z, AbstractC3125b abstractC3125b) {
            this.f13136a = activity;
            this.f13137b = str;
            this.f13138c = str2;
            this.f13139d = bitmap;
            this.f13140e = z;
            this.f13141f = abstractC3125b;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT > 28) {
                C3117a.m14778g(this.f13136a, this.f13137b, this.f13138c, this.f13139d, this.f13140e, this.f13141f);
                return;
            }
            File file = new File(this.f13137b);
            if ((!file.exists() || !file.isDirectory()) && !file.mkdirs()) {
                this.f13136a.runOnUiThread(new RunnableC3119a());
                return;
            }
            try {
                File createTempFile = File.createTempFile(this.f13138c, ".png", file);
                FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                this.f13139d.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                if (this.f13140e) {
                    C3086b.m14711d(this.f13136a, createTempFile);
                }
                this.f13136a.runOnUiThread(new RunnableC3120b(createTempFile));
            } catch (IOException e) {
                this.f13136a.runOnUiThread(new RunnableC3121c(e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.q.c.a$b */
    /* loaded from: classes.dex */
    public static class RunnableC3122b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC3125b f13147a;

        RunnableC3122b(AbstractC3125b abstractC3125b) {
            this.f13147a = abstractC3125b;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13147a.mo10561c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.q.c.a$c */
    /* loaded from: classes.dex */
    public static class RunnableC3123c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f13148a;

        /* renamed from: b */
        final /* synthetic */ Uri f13149b;

        /* renamed from: c */
        final /* synthetic */ AbstractC3125b f13150c;

        RunnableC3123c(Activity activity, Uri uri, AbstractC3125b abstractC3125b) {
            this.f13148a = activity;
            this.f13149b = uri;
            this.f13150c = abstractC3125b;
        }

        @Override // java.lang.Runnable
        public void run() {
            String m14815b = C3133a.m14815b(this.f13148a, this.f13149b);
            if (m14815b == null) {
                this.f13150c.mo10561c();
            } else {
                this.f13150c.mo10560b(new File(m14815b));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.q.c.a$d */
    /* loaded from: classes.dex */
    public static class RunnableC3124d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC3125b f13151a;

        /* renamed from: b */
        final /* synthetic */ IOException f13152b;

        RunnableC3124d(AbstractC3125b abstractC3125b, IOException iOException) {
            this.f13151a = abstractC3125b;
            this.f13152b = iOException;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13151a.mo10559a(this.f13152b);
        }
    }

    /* renamed from: b */
    public static void m14773b(Context context, C3106c c3106c) {
        InputStream openInputStream;
        InputStream inputStream = null;
        try {
            openInputStream = context.getContentResolver().openInputStream(c3106c.f13087a);
        } catch (FileNotFoundException unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(openInputStream, null, options);
            c3106c.f13091e = options.outWidth;
            c3106c.f13092f = options.outHeight;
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
    public static Bitmap m14774c(View view) {
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    /* renamed from: d */
    public static Boolean m14775d(Context context, C3106c c3106c) {
        InputStream inputStream = null;
        try {
            try {
                try {
                    InputStream openInputStream = context.getContentResolver().openInputStream(c3106c.f13087a);
                    if (openInputStream == null) {
                        Boolean bool = Boolean.FALSE;
                        if (openInputStream != null) {
                            openInputStream.close();
                        }
                        return bool;
                    }
                    boolean z = true;
                    int mo6257f = new C1198a(openInputStream).mo6257f("Orientation", 1);
                    if (mo6257f != 6 && mo6257f != 8) {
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
    public static void m14776e(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        System.gc();
    }

    /* renamed from: f */
    public static void m14777f(Activity activity, String str, String str2, Bitmap bitmap, boolean z, AbstractC3125b abstractC3125b) {
        new Thread(new RunnableC3118a(activity, str, str2, bitmap, z, abstractC3125b)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static void m14778g(Activity activity, String str, String str2, Bitmap bitmap, boolean z, AbstractC3125b abstractC3125b) {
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
            activity.runOnUiThread(new RunnableC3122b(abstractC3125b));
            return;
        }
        try {
            OutputStream openOutputStream = contentResolver.openOutputStream(insert);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, openOutputStream);
            if (openOutputStream != null) {
                openOutputStream.flush();
                openOutputStream.close();
            }
            activity.runOnUiThread(new RunnableC3123c(activity, insert, abstractC3125b));
        } catch (IOException e) {
            e.printStackTrace();
            activity.runOnUiThread(new RunnableC3124d(abstractC3125b, e));
        }
    }
}
