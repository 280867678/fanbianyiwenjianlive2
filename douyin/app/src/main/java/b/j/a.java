package b.j;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.PrintManager;
import android.print.pdf.PrintedPdfDocument;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: PrintHelper.java */
/* loaded from: classes.dex */
public final class a {
    private static final String g = "PrintHelper";
    private static final int h = 3500;
    static final boolean i;
    static final boolean j;
    public static final int k = 1;
    public static final int l = 2;
    @SuppressLint({"InlinedApi"})
    public static final int m = 1;
    @SuppressLint({"InlinedApi"})
    public static final int n = 2;
    public static final int o = 1;
    public static final int p = 2;

    /* renamed from: a  reason: collision with root package name */
    final Context f2521a;

    /* renamed from: b  reason: collision with root package name */
    BitmapFactory.Options f2522b = null;

    /* renamed from: c  reason: collision with root package name */
    final Object f2523c = new Object();

    /* renamed from: d  reason: collision with root package name */
    int f2524d = 2;
    int e = 2;
    int f = 1;

    /* compiled from: PrintHelper.java */
    /* loaded from: classes.dex */
    public interface b {
        void onFinish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PrintHelper.java */
    @RequiresApi(19)
    /* loaded from: classes.dex */
    public class c extends PrintDocumentAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final String f2529a;

        /* renamed from: b  reason: collision with root package name */
        private final int f2530b;

        /* renamed from: c  reason: collision with root package name */
        private final Bitmap f2531c;

        /* renamed from: d  reason: collision with root package name */
        private final b f2532d;
        private PrintAttributes e;

        c(String str, int i, Bitmap bitmap, b bVar) {
            this.f2529a = str;
            this.f2530b = i;
            this.f2531c = bitmap;
            this.f2532d = bVar;
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            b bVar = this.f2532d;
            if (bVar != null) {
                bVar.onFinish();
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            this.e = printAttributes2;
            layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.f2529a).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            a.this.a(this.e, this.f2530b, this.f2531c, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PrintHelper.java */
    @RequiresApi(19)
    /* loaded from: classes.dex */
    public class d extends PrintDocumentAdapter {

        /* renamed from: a  reason: collision with root package name */
        final String f2533a;

        /* renamed from: b  reason: collision with root package name */
        final Uri f2534b;

        /* renamed from: c  reason: collision with root package name */
        final b f2535c;

        /* renamed from: d  reason: collision with root package name */
        final int f2536d;
        PrintAttributes e;
        AsyncTask<Uri, Boolean, Bitmap> f;
        Bitmap g = null;

        /* compiled from: PrintHelper.java */
        /* renamed from: b.j.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class AsyncTaskC0084a extends AsyncTask<Uri, Boolean, Bitmap> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CancellationSignal f2537a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ PrintAttributes f2538b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ PrintAttributes f2539c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ PrintDocumentAdapter.LayoutResultCallback f2540d;

            /* compiled from: PrintHelper.java */
            /* renamed from: b.j.a$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class C0085a implements CancellationSignal.OnCancelListener {
                C0085a() {
                }

                @Override // android.os.CancellationSignal.OnCancelListener
                public void onCancel() {
                    d.this.a();
                    AsyncTaskC0084a.this.cancel(false);
                }
            }

            AsyncTaskC0084a(CancellationSignal cancellationSignal, PrintAttributes printAttributes, PrintAttributes printAttributes2, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback) {
                this.f2537a = cancellationSignal;
                this.f2538b = printAttributes;
                this.f2539c = printAttributes2;
                this.f2540d = layoutResultCallback;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public Bitmap doInBackground(Uri... uriArr) {
                try {
                    return a.this.a(d.this.f2534b);
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: b */
            public void onPostExecute(Bitmap bitmap) {
                PrintAttributes.MediaSize mediaSize;
                super.onPostExecute(bitmap);
                if (bitmap != null && (!a.i || a.this.f == 0)) {
                    synchronized (this) {
                        mediaSize = d.this.e.getMediaSize();
                    }
                    if (!(mediaSize == null || mediaSize.isPortrait() == a.a(bitmap))) {
                        Matrix matrix = new Matrix();
                        matrix.postRotate(90.0f);
                        bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    }
                }
                d dVar = d.this;
                dVar.g = bitmap;
                if (bitmap != null) {
                    this.f2540d.onLayoutFinished(new PrintDocumentInfo.Builder(dVar.f2533a).setContentType(1).setPageCount(1).build(), true ^ this.f2538b.equals(this.f2539c));
                } else {
                    this.f2540d.onLayoutFailed(null);
                }
                d.this.f = null;
            }

            @Override // android.os.AsyncTask
            protected void onPreExecute() {
                this.f2537a.setOnCancelListener(new C0085a());
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void onCancelled(Bitmap bitmap) {
                this.f2540d.onLayoutCancelled();
                d.this.f = null;
            }
        }

        d(String str, Uri uri, b bVar, int i) {
            this.f2533a = str;
            this.f2534b = uri;
            this.f2535c = bVar;
            this.f2536d = i;
        }

        void a() {
            synchronized (a.this.f2523c) {
                if (a.this.f2522b != null) {
                    if (Build.VERSION.SDK_INT < 24) {
                        a.this.f2522b.requestCancelDecode();
                    }
                    a.this.f2522b = null;
                }
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            super.onFinish();
            a();
            AsyncTask<Uri, Boolean, Bitmap> asyncTask = this.f;
            if (asyncTask != null) {
                asyncTask.cancel(true);
            }
            b bVar = this.f2535c;
            if (bVar != null) {
                bVar.onFinish();
            }
            Bitmap bitmap = this.g;
            if (bitmap != null) {
                bitmap.recycle();
                this.g = null;
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            synchronized (this) {
                this.e = printAttributes2;
            }
            if (cancellationSignal.isCanceled()) {
                layoutResultCallback.onLayoutCancelled();
            } else if (this.g != null) {
                layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.f2533a).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
            } else {
                this.f = new AsyncTaskC0084a(cancellationSignal, printAttributes2, printAttributes, layoutResultCallback).execute(new Uri[0]);
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            a.this.a(this.e, this.f2536d, this.g, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        boolean z = false;
        i = i2 < 20 || i2 > 23;
        if (Build.VERSION.SDK_INT != 23) {
            z = true;
        }
        j = z;
    }

    public a(@NonNull Context context) {
        this.f2521a = context;
    }

    public static boolean d() {
        return Build.VERSION.SDK_INT >= 19;
    }

    public void a(int i2) {
        this.e = i2;
    }

    public void b(int i2) {
        this.f = i2;
    }

    public void c(int i2) {
        this.f2524d = i2;
    }

    public int a() {
        return this.e;
    }

    public int b() {
        if (Build.VERSION.SDK_INT < 19 || this.f != 0) {
            return this.f;
        }
        return 1;
    }

    public int c() {
        return this.f2524d;
    }

    public void a(@NonNull String str, @NonNull Bitmap bitmap) {
        a(str, bitmap, (b) null);
    }

    public void a(@NonNull String str, @NonNull Bitmap bitmap, @Nullable b bVar) {
        PrintAttributes.MediaSize mediaSize;
        if (Build.VERSION.SDK_INT >= 19 && bitmap != null) {
            PrintManager printManager = (PrintManager) this.f2521a.getSystemService("print");
            if (a(bitmap)) {
                mediaSize = PrintAttributes.MediaSize.UNKNOWN_PORTRAIT;
            } else {
                mediaSize = PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE;
            }
            printManager.print(str, new c(str, this.f2524d, bitmap, bVar), new PrintAttributes.Builder().setMediaSize(mediaSize).setColorMode(this.e).build());
        }
    }

    public void a(@NonNull String str, @NonNull Uri uri) throws FileNotFoundException {
        a(str, uri, (b) null);
    }

    public void a(@NonNull String str, @NonNull Uri uri, @Nullable b bVar) throws FileNotFoundException {
        if (Build.VERSION.SDK_INT >= 19) {
            d dVar = new d(str, uri, bVar, this.f2524d);
            PrintManager printManager = (PrintManager) this.f2521a.getSystemService("print");
            PrintAttributes.Builder builder = new PrintAttributes.Builder();
            builder.setColorMode(this.e);
            int i2 = this.f;
            if (i2 == 1 || i2 == 0) {
                builder.setMediaSize(PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE);
            } else if (i2 == 2) {
                builder.setMediaSize(PrintAttributes.MediaSize.UNKNOWN_PORTRAIT);
            }
            printManager.print(str, dVar, builder.build());
        }
    }

    static boolean a(Bitmap bitmap) {
        return bitmap.getWidth() <= bitmap.getHeight();
    }

    @RequiresApi(19)
    private static PrintAttributes.Builder a(PrintAttributes printAttributes) {
        PrintAttributes.Builder minMargins = new PrintAttributes.Builder().setMediaSize(printAttributes.getMediaSize()).setResolution(printAttributes.getResolution()).setMinMargins(printAttributes.getMinMargins());
        if (printAttributes.getColorMode() != 0) {
            minMargins.setColorMode(printAttributes.getColorMode());
        }
        if (Build.VERSION.SDK_INT >= 23 && printAttributes.getDuplexMode() != 0) {
            minMargins.setDuplexMode(printAttributes.getDuplexMode());
        }
        return minMargins;
    }

    static Matrix a(int i2, int i3, RectF rectF, int i4) {
        float f;
        Matrix matrix = new Matrix();
        float f2 = i2;
        float width = rectF.width() / f2;
        if (i4 == 2) {
            f = Math.max(width, rectF.height() / i3);
        } else {
            f = Math.min(width, rectF.height() / i3);
        }
        matrix.postScale(f, f);
        matrix.postTranslate((rectF.width() - (f2 * f)) / 2.0f, (rectF.height() - (i3 * f)) / 2.0f);
        return matrix;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrintHelper.java */
    /* renamed from: b.j.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class AsyncTaskC0083a extends AsyncTask<Void, Void, Throwable> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CancellationSignal f2525a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PrintAttributes f2526b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Bitmap f2527c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ PrintAttributes f2528d;
        final /* synthetic */ int e;
        final /* synthetic */ ParcelFileDescriptor f;
        final /* synthetic */ PrintDocumentAdapter.WriteResultCallback g;

        AsyncTaskC0083a(CancellationSignal cancellationSignal, PrintAttributes printAttributes, Bitmap bitmap, PrintAttributes printAttributes2, int i, ParcelFileDescriptor parcelFileDescriptor, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            this.f2525a = cancellationSignal;
            this.f2526b = printAttributes;
            this.f2527c = bitmap;
            this.f2528d = printAttributes2;
            this.e = i;
            this.f = parcelFileDescriptor;
            this.g = writeResultCallback;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Throwable doInBackground(Void... voidArr) {
            RectF rectF;
            try {
                if (this.f2525a.isCanceled()) {
                    return null;
                }
                PrintedPdfDocument printedPdfDocument = new PrintedPdfDocument(a.this.f2521a, this.f2526b);
                Bitmap a2 = a.a(this.f2527c, this.f2526b.getColorMode());
                if (this.f2525a.isCanceled()) {
                    return null;
                }
                PdfDocument.Page startPage = printedPdfDocument.startPage(1);
                if (a.j) {
                    rectF = new RectF(startPage.getInfo().getContentRect());
                } else {
                    PrintedPdfDocument printedPdfDocument2 = new PrintedPdfDocument(a.this.f2521a, this.f2528d);
                    PdfDocument.Page startPage2 = printedPdfDocument2.startPage(1);
                    RectF rectF2 = new RectF(startPage2.getInfo().getContentRect());
                    printedPdfDocument2.finishPage(startPage2);
                    printedPdfDocument2.close();
                    rectF = rectF2;
                }
                Matrix a3 = a.a(a2.getWidth(), a2.getHeight(), rectF, this.e);
                if (!a.j) {
                    a3.postTranslate(rectF.left, rectF.top);
                    startPage.getCanvas().clipRect(rectF);
                }
                startPage.getCanvas().drawBitmap(a2, a3, null);
                printedPdfDocument.finishPage(startPage);
                if (this.f2525a.isCanceled()) {
                    printedPdfDocument.close();
                    if (this.f != null) {
                        try {
                            this.f.close();
                        } catch (IOException unused) {
                        }
                    }
                    if (a2 != this.f2527c) {
                        a2.recycle();
                    }
                    return null;
                }
                printedPdfDocument.writeTo(new FileOutputStream(this.f.getFileDescriptor()));
                printedPdfDocument.close();
                if (this.f != null) {
                    try {
                        this.f.close();
                    } catch (IOException unused2) {
                    }
                }
                if (a2 != this.f2527c) {
                    a2.recycle();
                }
                return null;
            } catch (Throwable th) {
                return th;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Throwable th) {
            if (this.f2525a.isCanceled()) {
                this.g.onWriteCancelled();
            } else if (th == null) {
                this.g.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
            } else {
                Log.e(a.g, "Error writing printed content", th);
                this.g.onWriteFailed(null);
            }
        }
    }

    @RequiresApi(19)
    void a(PrintAttributes printAttributes, int i2, Bitmap bitmap, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        new AsyncTaskC0083a(cancellationSignal, j ? printAttributes : a(printAttributes).setMinMargins(new PrintAttributes.Margins(0, 0, 0, 0)).build(), bitmap, printAttributes, i2, parcelFileDescriptor, writeResultCallback).execute(new Void[0]);
    }

    Bitmap a(Uri uri) throws FileNotFoundException {
        BitmapFactory.Options options;
        if (uri == null || this.f2521a == null) {
            throw new IllegalArgumentException("bad argument to getScaledBitmap");
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inJustDecodeBounds = true;
        a(uri, options2);
        int i2 = options2.outWidth;
        int i3 = options2.outHeight;
        if (i2 > 0 && i3 > 0) {
            int max = Math.max(i2, i3);
            int i4 = 1;
            while (max > h) {
                max >>>= 1;
                i4 <<= 1;
            }
            if (i4 > 0 && Math.min(i2, i3) / i4 > 0) {
                synchronized (this.f2523c) {
                    this.f2522b = new BitmapFactory.Options();
                    this.f2522b.inMutable = true;
                    this.f2522b.inSampleSize = i4;
                    options = this.f2522b;
                }
                try {
                    Bitmap a2 = a(uri, options);
                    synchronized (this.f2523c) {
                        this.f2522b = null;
                    }
                    return a2;
                } catch (Throwable th) {
                    synchronized (this.f2523c) {
                        this.f2522b = null;
                        throw th;
                    }
                }
            }
        }
        return null;
    }

    private Bitmap a(Uri uri, BitmapFactory.Options options) throws FileNotFoundException {
        Context context;
        Throwable th;
        if (uri == null || (context = this.f2521a) == null) {
            throw new IllegalArgumentException("bad argument to loadBitmap");
        }
        InputStream inputStream = null;
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, options);
                if (openInputStream != null) {
                    try {
                        openInputStream.close();
                    } catch (IOException e) {
                        Log.w(g, "close fail ", e);
                    }
                }
                return decodeStream;
            } catch (Throwable th2) {
                th = th2;
                inputStream = openInputStream;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                        Log.w(g, "close fail ", e2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    static Bitmap a(Bitmap bitmap, int i2) {
        if (i2 != 1) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }
}
