package androidx.p042g;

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

/* renamed from: androidx.g.a */
/* loaded from: classes.dex */
public final class PrintHelper {

    /* renamed from: a */
    static final boolean f5257a;

    /* renamed from: b */
    static final boolean f5258b;

    /* renamed from: c */
    public static final int f5259c = 1;

    /* renamed from: d */
    public static final int f5260d = 2;
    @SuppressLint({"InlinedApi"})

    /* renamed from: e */
    public static final int f5261e = 1;
    @SuppressLint({"InlinedApi"})

    /* renamed from: f */
    public static final int f5262f = 2;

    /* renamed from: g */
    public static final int f5263g = 1;

    /* renamed from: h */
    public static final int f5264h = 2;

    /* renamed from: o */
    private static final String f5265o = "PrintHelper";

    /* renamed from: p */
    private static final int f5266p = 3500;

    /* renamed from: i */
    final Context f5267i;

    /* renamed from: j */
    BitmapFactory.Options f5268j = null;

    /* renamed from: k */
    final Object f5269k = new Object();

    /* renamed from: l */
    int f5270l = 2;

    /* renamed from: m */
    int f5271m = 2;

    /* renamed from: n */
    int f5272n = 1;

    /* compiled from: PrintHelper.java */
    /* renamed from: androidx.g.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0610a {
        /* renamed from: a */
        void m33741a();
    }

    static {
        boolean z = false;
        f5257a = Build.VERSION.SDK_INT < 20 || Build.VERSION.SDK_INT > 23;
        if (Build.VERSION.SDK_INT != 23) {
            z = true;
        }
        f5258b = z;
    }

    /* renamed from: a */
    public static boolean m33761a() {
        return Build.VERSION.SDK_INT >= 19;
    }

    public PrintHelper(@NonNull Context context) {
        this.f5267i = context;
    }

    /* renamed from: a */
    public void m33760a(int i) {
        this.f5270l = i;
    }

    /* renamed from: b */
    public int m33748b() {
        return this.f5270l;
    }

    /* renamed from: b */
    public void m33747b(int i) {
        this.f5271m = i;
    }

    /* renamed from: c */
    public int m33746c() {
        return this.f5271m;
    }

    /* renamed from: c */
    public void m33745c(int i) {
        this.f5272n = i;
    }

    /* renamed from: d */
    public int m33744d() {
        if (Build.VERSION.SDK_INT < 19 || this.f5272n != 0) {
            return this.f5272n;
        }
        return 1;
    }

    /* renamed from: a */
    public void m33752a(@NonNull String str, @NonNull Bitmap bitmap) {
        m33751a(str, bitmap, (AbstractC0610a) null);
    }

    /* renamed from: a */
    public void m33751a(@NonNull String str, @NonNull Bitmap bitmap, @Nullable AbstractC0610a aVar) {
        PrintAttributes.MediaSize mediaSize;
        if (Build.VERSION.SDK_INT >= 19 && bitmap != null) {
            PrintManager printManager = (PrintManager) this.f5267i.getSystemService("print");
            if (m33758a(bitmap)) {
                mediaSize = PrintAttributes.MediaSize.UNKNOWN_PORTRAIT;
            } else {
                mediaSize = PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE;
            }
            printManager.print(str, new C0611b(str, this.f5270l, bitmap, aVar), new PrintAttributes.Builder().setMediaSize(mediaSize).setColorMode(this.f5271m).build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PrintHelper.java */
    @RequiresApi(19)
    /* renamed from: androidx.g.a$b */
    /* loaded from: classes.dex */
    public class C0611b extends PrintDocumentAdapter {

        /* renamed from: b */
        private final String f5282b;

        /* renamed from: c */
        private final int f5283c;

        /* renamed from: d */
        private final Bitmap f5284d;

        /* renamed from: e */
        private final AbstractC0610a f5285e;

        /* renamed from: f */
        private PrintAttributes f5286f;

        C0611b(String str, int i, Bitmap bitmap, AbstractC0610a aVar) {
            this.f5282b = str;
            this.f5283c = i;
            this.f5284d = bitmap;
            this.f5285e = aVar;
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            this.f5286f = printAttributes2;
            layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.f5282b).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            PrintHelper.this.m33753a(this.f5286f, this.f5283c, this.f5284d, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            AbstractC0610a aVar = this.f5285e;
            if (aVar != null) {
                aVar.m33741a();
            }
        }
    }

    /* renamed from: a */
    public void m33750a(@NonNull String str, @NonNull Uri uri) throws FileNotFoundException {
        m33749a(str, uri, (AbstractC0610a) null);
    }

    /* renamed from: a */
    public void m33749a(@NonNull String str, @NonNull Uri uri, @Nullable AbstractC0610a aVar) throws FileNotFoundException {
        if (Build.VERSION.SDK_INT >= 19) {
            C0612c cVar = new C0612c(str, uri, aVar, this.f5270l);
            PrintManager printManager = (PrintManager) this.f5267i.getSystemService("print");
            PrintAttributes.Builder builder = new PrintAttributes.Builder();
            builder.setColorMode(this.f5271m);
            int i = this.f5272n;
            if (i == 1 || i == 0) {
                builder.setMediaSize(PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE);
            } else if (i == 2) {
                builder.setMediaSize(PrintAttributes.MediaSize.UNKNOWN_PORTRAIT);
            }
            printManager.print(str, cVar, builder.build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PrintHelper.java */
    @RequiresApi(19)
    /* renamed from: androidx.g.a$c */
    /* loaded from: classes.dex */
    public class C0612c extends PrintDocumentAdapter {

        /* renamed from: a */
        final String f5287a;

        /* renamed from: b */
        final Uri f5288b;

        /* renamed from: c */
        final AbstractC0610a f5289c;

        /* renamed from: d */
        final int f5290d;

        /* renamed from: e */
        PrintAttributes f5291e;

        /* renamed from: f */
        AsyncTask<Uri, Boolean, Bitmap> f5292f;

        /* renamed from: g */
        Bitmap f5293g = null;

        C0612c(String str, Uri uri, AbstractC0610a aVar, int i) {
            this.f5287a = str;
            this.f5288b = uri;
            this.f5289c = aVar;
            this.f5290d = i;
        }

        /* JADX WARN: Type inference failed for: r11v3, types: [androidx.g.a$c$1] */
        @Override // android.print.PrintDocumentAdapter
        public void onLayout(final PrintAttributes printAttributes, final PrintAttributes printAttributes2, final CancellationSignal cancellationSignal, final PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            synchronized (this) {
                this.f5291e = printAttributes2;
            }
            if (cancellationSignal.isCanceled()) {
                layoutResultCallback.onLayoutCancelled();
            } else if (this.f5293g != null) {
                layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.f5287a).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
            } else {
                this.f5292f = new AsyncTask<Uri, Boolean, Bitmap>() { // from class: androidx.g.a.c.1
                    @Override // android.os.AsyncTask
                    protected void onPreExecute() {
                        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.g.a.c.1.1
                            @Override // android.os.CancellationSignal.OnCancelListener
                            public void onCancel() {
                                C0612c.this.m33740a();
                                cancel(false);
                            }
                        });
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    /* renamed from: a */
                    public Bitmap doInBackground(Uri... uriArr) {
                        try {
                            return PrintHelper.this.m33756a(C0612c.this.f5288b);
                        } catch (FileNotFoundException unused) {
                            return null;
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    /* renamed from: a */
                    public void onPostExecute(Bitmap bitmap) {
                        PrintAttributes.MediaSize mediaSize;
                        super.onPostExecute(bitmap);
                        if (bitmap != null && (!PrintHelper.f5257a || PrintHelper.this.f5272n == 0)) {
                            synchronized (this) {
                                mediaSize = C0612c.this.f5291e.getMediaSize();
                            }
                            if (!(mediaSize == null || mediaSize.isPortrait() == PrintHelper.m33758a(bitmap))) {
                                Matrix matrix = new Matrix();
                                matrix.postRotate(90.0f);
                                bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                            }
                        }
                        C0612c cVar = C0612c.this;
                        cVar.f5293g = bitmap;
                        if (bitmap != null) {
                            layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(cVar.f5287a).setContentType(1).setPageCount(1).build(), true ^ printAttributes2.equals(printAttributes));
                        } else {
                            layoutResultCallback.onLayoutFailed(null);
                        }
                        C0612c.this.f5292f = null;
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    /* renamed from: b */
                    public void onCancelled(Bitmap bitmap) {
                        layoutResultCallback.onLayoutCancelled();
                        C0612c.this.f5292f = null;
                    }
                }.execute(new Uri[0]);
            }
        }

        /* renamed from: a */
        void m33740a() {
            synchronized (PrintHelper.this.f5269k) {
                if (PrintHelper.this.f5268j != null) {
                    if (Build.VERSION.SDK_INT < 24) {
                        PrintHelper.this.f5268j.requestCancelDecode();
                    }
                    PrintHelper.this.f5268j = null;
                }
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            super.onFinish();
            m33740a();
            AsyncTask<Uri, Boolean, Bitmap> asyncTask = this.f5292f;
            if (asyncTask != null) {
                asyncTask.cancel(true);
            }
            AbstractC0610a aVar = this.f5289c;
            if (aVar != null) {
                aVar.m33741a();
            }
            Bitmap bitmap = this.f5293g;
            if (bitmap != null) {
                bitmap.recycle();
                this.f5293g = null;
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            PrintHelper.this.m33753a(this.f5291e, this.f5290d, this.f5293g, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    /* renamed from: a */
    static boolean m33758a(Bitmap bitmap) {
        return bitmap.getWidth() <= bitmap.getHeight();
    }

    @RequiresApi(19)
    /* renamed from: a */
    private static PrintAttributes.Builder m33754a(PrintAttributes printAttributes) {
        PrintAttributes.Builder minMargins = new PrintAttributes.Builder().setMediaSize(printAttributes.getMediaSize()).setResolution(printAttributes.getResolution()).setMinMargins(printAttributes.getMinMargins());
        if (printAttributes.getColorMode() != 0) {
            minMargins.setColorMode(printAttributes.getColorMode());
        }
        if (Build.VERSION.SDK_INT >= 23 && printAttributes.getDuplexMode() != 0) {
            minMargins.setDuplexMode(printAttributes.getDuplexMode());
        }
        return minMargins;
    }

    /* renamed from: a */
    static Matrix m33759a(int i, int i2, RectF rectF, int i3) {
        float f;
        Matrix matrix = new Matrix();
        float f2 = i;
        float width = rectF.width() / f2;
        if (i3 == 2) {
            f = Math.max(width, rectF.height() / i2);
        } else {
            f = Math.min(width, rectF.height() / i2);
        }
        matrix.postScale(f, f);
        matrix.postTranslate((rectF.width() - (f2 * f)) / 2.0f, (rectF.height() - (i2 * f)) / 2.0f);
        return matrix;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.g.a$1] */
    @RequiresApi(19)
    /* renamed from: a */
    void m33753a(final PrintAttributes printAttributes, final int i, final Bitmap bitmap, final ParcelFileDescriptor parcelFileDescriptor, final CancellationSignal cancellationSignal, final PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        final PrintAttributes build = f5258b ? printAttributes : m33754a(printAttributes).setMinMargins(new PrintAttributes.Margins(0, 0, 0, 0)).build();
        new AsyncTask<Void, Void, Throwable>() { // from class: androidx.g.a.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public Throwable doInBackground(Void... voidArr) {
                RectF rectF;
                try {
                    if (cancellationSignal.isCanceled()) {
                        return null;
                    }
                    PrintedPdfDocument printedPdfDocument = new PrintedPdfDocument(PrintHelper.this.f5267i, build);
                    Bitmap a = PrintHelper.m33757a(bitmap, build.getColorMode());
                    if (cancellationSignal.isCanceled()) {
                        return null;
                    }
                    PdfDocument.Page startPage = printedPdfDocument.startPage(1);
                    if (PrintHelper.f5258b) {
                        rectF = new RectF(startPage.getInfo().getContentRect());
                    } else {
                        PrintedPdfDocument printedPdfDocument2 = new PrintedPdfDocument(PrintHelper.this.f5267i, printAttributes);
                        PdfDocument.Page startPage2 = printedPdfDocument2.startPage(1);
                        RectF rectF2 = new RectF(startPage2.getInfo().getContentRect());
                        printedPdfDocument2.finishPage(startPage2);
                        printedPdfDocument2.close();
                        rectF = rectF2;
                    }
                    Matrix a2 = PrintHelper.m33759a(a.getWidth(), a.getHeight(), rectF, i);
                    if (!PrintHelper.f5258b) {
                        a2.postTranslate(rectF.left, rectF.top);
                        startPage.getCanvas().clipRect(rectF);
                    }
                    startPage.getCanvas().drawBitmap(a, a2, null);
                    printedPdfDocument.finishPage(startPage);
                    if (cancellationSignal.isCanceled()) {
                        printedPdfDocument.close();
                        if (parcelFileDescriptor != null) {
                            try {
                                parcelFileDescriptor.close();
                            } catch (IOException unused) {
                            }
                        }
                        if (a != bitmap) {
                            a.recycle();
                        }
                        return null;
                    }
                    printedPdfDocument.writeTo(new FileOutputStream(parcelFileDescriptor.getFileDescriptor()));
                    printedPdfDocument.close();
                    if (parcelFileDescriptor != null) {
                        try {
                            parcelFileDescriptor.close();
                        } catch (IOException unused2) {
                        }
                    }
                    if (a != bitmap) {
                        a.recycle();
                    }
                    return null;
                } catch (Throwable th) {
                    return th;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void onPostExecute(Throwable th) {
                if (cancellationSignal.isCanceled()) {
                    writeResultCallback.onWriteCancelled();
                } else if (th == null) {
                    writeResultCallback.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
                } else {
                    Log.e(PrintHelper.f5265o, "Error writing printed content", th);
                    writeResultCallback.onWriteFailed(null);
                }
            }
        }.execute(new Void[0]);
    }

    /* renamed from: a */
    Bitmap m33756a(Uri uri) throws FileNotFoundException {
        BitmapFactory.Options options;
        if (uri == null || this.f5267i == null) {
            throw new IllegalArgumentException("bad argument to getScaledBitmap");
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inJustDecodeBounds = true;
        m33755a(uri, options2);
        int i = options2.outWidth;
        int i2 = options2.outHeight;
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        int max = Math.max(i, i2);
        int i3 = 1;
        while (max > f5266p) {
            max >>>= 1;
            i3 <<= 1;
        }
        if (i3 <= 0 || Math.min(i, i2) / i3 <= 0) {
            return null;
        }
        synchronized (this.f5269k) {
            this.f5268j = new BitmapFactory.Options();
            this.f5268j.inMutable = true;
            this.f5268j.inSampleSize = i3;
            options = this.f5268j;
        }
        try {
            Bitmap a = m33755a(uri, options);
            synchronized (this.f5269k) {
                this.f5268j = null;
            }
            return a;
        } catch (Throwable th) {
            synchronized (this.f5269k) {
                this.f5268j = null;
                throw th;
            }
        }
    }

    /* renamed from: a */
    private Bitmap m33755a(Uri uri, BitmapFactory.Options options) throws FileNotFoundException {
        Context context;
        Throwable th;
        if (uri == null || (context = this.f5267i) == null) {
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
                        Log.w(f5265o, "close fail ", e);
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
                        Log.w(f5265o, "close fail ", e2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    static Bitmap m33757a(Bitmap bitmap, int i) {
        if (i != 1) {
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
