package p063c.p221k.p222a.p235q.p238c;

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
import p006b.p047k.p048a.C1224a;
import p063c.p221k.p222a.C3128b;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;
import p063c.p221k.p222a.p235q.p243h.C3175a;

/* renamed from: c.k.a.q.c.a */
/* loaded from: classes.dex */
public class C3159a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.k.a.q.c.a$a */
    /* loaded from: classes.dex */
    public static class RunnableC3160a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f13170a;

        /* renamed from: b */
        final /* synthetic */ String f13171b;

        /* renamed from: c */
        final /* synthetic */ String f13172c;

        /* renamed from: d */
        final /* synthetic */ Bitmap f13173d;

        /* renamed from: e */
        final /* synthetic */ boolean f13174e;

        /* renamed from: f */
        final /* synthetic */ AbstractC3167b f13175f;

        /* renamed from: c.k.a.q.c.a$a$a */
        /* loaded from: classes.dex */
        class RunnableC3161a implements Runnable {
            RunnableC3161a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3160a.this.f13175f.mo5922e();
            }
        }

        /* renamed from: c.k.a.q.c.a$a$b */
        /* loaded from: classes.dex */
        class RunnableC3162b implements Runnable {

            /* renamed from: a */
            final /* synthetic */ File f13177a;

            RunnableC3162b(File file) {
                this.f13177a = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3160a.this.f13175f.mo5924c(this.f13177a);
            }
        }

        /* renamed from: c.k.a.q.c.a$a$c */
        /* loaded from: classes.dex */
        class RunnableC3163c implements Runnable {

            /* renamed from: a */
            final /* synthetic */ IOException f13179a;

            RunnableC3163c(IOException iOException) {
                this.f13179a = iOException;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3160a.this.f13175f.mo5923d(this.f13179a);
            }
        }

        RunnableC3160a(Activity activity, String str, String str2, Bitmap bitmap, boolean z, AbstractC3167b abstractC3167b) {
            this.f13170a = activity;
            this.f13171b = str;
            this.f13172c = str2;
            this.f13173d = bitmap;
            this.f13174e = z;
            this.f13175f = abstractC3167b;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT > 28) {
                C3159a.m15987g(this.f13170a, this.f13171b, this.f13172c, this.f13173d, this.f13174e, this.f13175f);
                return;
            }
            File file = new File(this.f13171b);
            if ((!file.exists() || !file.isDirectory()) && !file.mkdirs()) {
                this.f13170a.runOnUiThread(new RunnableC3161a());
                return;
            }
            try {
                File createTempFile = File.createTempFile(this.f13172c, ".png", file);
                FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                this.f13173d.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                if (this.f13174e) {
                    C3128b.m16049e(this.f13170a, createTempFile);
                }
                this.f13170a.runOnUiThread(new RunnableC3162b(createTempFile));
            } catch (IOException e) {
                this.f13170a.runOnUiThread(new RunnableC3163c(e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.k.a.q.c.a$b */
    /* loaded from: classes.dex */
    public static class RunnableC3164b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC3167b f13181a;

        RunnableC3164b(AbstractC3167b abstractC3167b) {
            this.f13181a = abstractC3167b;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13181a.mo5922e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.k.a.q.c.a$c */
    /* loaded from: classes.dex */
    public static class RunnableC3165c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f13182a;

        /* renamed from: b */
        final /* synthetic */ Uri f13183b;

        /* renamed from: c */
        final /* synthetic */ AbstractC3167b f13184c;

        RunnableC3165c(Activity activity, Uri uri, AbstractC3167b abstractC3167b) {
            this.f13182a = activity;
            this.f13183b = uri;
            this.f13184c = abstractC3167b;
        }

        @Override // java.lang.Runnable
        public void run() {
            String m15956b = C3175a.m15956b(this.f13182a, this.f13183b);
            if (m15956b == null) {
                this.f13184c.mo5922e();
            } else {
                this.f13184c.mo5924c(new File(m15956b));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.k.a.q.c.a$d */
    /* loaded from: classes.dex */
    public static class RunnableC3166d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC3167b f13185a;

        /* renamed from: b */
        final /* synthetic */ IOException f13186b;

        RunnableC3166d(AbstractC3167b abstractC3167b, IOException iOException) {
            this.f13185a = abstractC3167b;
            this.f13186b = iOException;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13185a.mo5923d(this.f13186b);
        }
    }

    /* renamed from: b */
    public static void m15992b(Context context, C3148c c3148c) {
        InputStream openInputStream;
        InputStream inputStream = null;
        try {
            openInputStream = context.getContentResolver().openInputStream(c3148c.f13121a);
        } catch (FileNotFoundException unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(openInputStream, null, options);
            c3148c.f13125e = options.outWidth;
            c3148c.f13126f = options.outHeight;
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
    public static Bitmap m15991c(View view) {
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    /* renamed from: d */
    public static Boolean m15990d(Context context, C3148c c3148c) {
        InputStream inputStream = null;
        try {
            try {
                try {
                    InputStream openInputStream = context.getContentResolver().openInputStream(c3148c.f13121a);
                    if (openInputStream == null) {
                        Boolean bool = Boolean.FALSE;
                        if (openInputStream != null) {
                            openInputStream.close();
                        }
                        return bool;
                    }
                    boolean z = true;
                    int m22303f = new C1224a(openInputStream).m22303f("Orientation", 1);
                    if (m22303f != 6 && m22303f != 8) {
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
    public static void m15989e(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        System.gc();
    }

    /* renamed from: f */
    public static void m15988f(Activity activity, String str, String str2, Bitmap bitmap, boolean z, AbstractC3167b abstractC3167b) {
        new Thread(new RunnableC3160a(activity, str, str2, bitmap, z, abstractC3167b)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static void m15987g(Activity activity, String str, String str2, Bitmap bitmap, boolean z, AbstractC3167b abstractC3167b) {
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
            activity.runOnUiThread(new RunnableC3164b(abstractC3167b));
            return;
        }
        try {
            OutputStream openOutputStream = contentResolver.openOutputStream(insert);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, openOutputStream);
            if (openOutputStream != null) {
                openOutputStream.flush();
                openOutputStream.close();
            }
            activity.runOnUiThread(new RunnableC3165c(activity, insert, abstractC3167b));
        } catch (IOException e) {
            e.printStackTrace();
            activity.runOnUiThread(new RunnableC3166d(abstractC3167b, e));
        }
    }
}
