package androidx.p045g;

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
    static final boolean f6704a;

    /* renamed from: b */
    static final boolean f6705b;

    /* renamed from: c */
    public static final int f6706c = 1;

    /* renamed from: d */
    public static final int f6707d = 2;
    @SuppressLint({"InlinedApi"})

    /* renamed from: e */
    public static final int f6708e = 1;
    @SuppressLint({"InlinedApi"})

    /* renamed from: f */
    public static final int f6709f = 2;

    /* renamed from: g */
    public static final int f6710g = 1;

    /* renamed from: h */
    public static final int f6711h = 2;

    /* renamed from: o */
    private static final String f6712o = "PrintHelper";

    /* renamed from: p */
    private static final int f6713p = 3500;

    /* renamed from: i */
    final Context f6714i;

    /* renamed from: j */
    BitmapFactory.Options f6715j = null;

    /* renamed from: k */
    final Object f6716k = new Object();

    /* renamed from: l */
    int f6717l = 2;

    /* renamed from: m */
    int f6718m = 2;

    /* renamed from: n */
    int f6719n = 1;

    /* compiled from: PrintHelper.java */
    /* renamed from: androidx.g.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0745a {
        /* renamed from: a */
        void m37419a();
    }

    static {
        boolean z = false;
        f6704a = Build.VERSION.SDK_INT < 20 || Build.VERSION.SDK_INT > 23;
        if (Build.VERSION.SDK_INT != 23) {
            z = true;
        }
        f6705b = z;
    }

    /* renamed from: a */
    public static boolean m37439a() {
        return Build.VERSION.SDK_INT >= 19;
    }

    public PrintHelper(@NonNull Context context) {
        this.f6714i = context;
    }

    /* renamed from: a */
    public void m37438a(int i) {
        this.f6717l = i;
    }

    /* renamed from: b */
    public int m37426b() {
        return this.f6717l;
    }

    /* renamed from: b */
    public void m37425b(int i) {
        this.f6718m = i;
    }

    /* renamed from: c */
    public int m37424c() {
        return this.f6718m;
    }

    /* renamed from: c */
    public void m37423c(int i) {
        this.f6719n = i;
    }

    /* renamed from: d */
    public int m37422d() {
        if (Build.VERSION.SDK_INT < 19 || this.f6719n != 0) {
            return this.f6719n;
        }
        return 1;
    }

    /* renamed from: a */
    public void m37430a(@NonNull String str, @NonNull Bitmap bitmap) {
        m37429a(str, bitmap, (AbstractC0745a) null);
    }

    /* renamed from: a */
    public void m37429a(@NonNull String str, @NonNull Bitmap bitmap, @Nullable AbstractC0745a aVar) {
        PrintAttributes.MediaSize mediaSize;
        if (Build.VERSION.SDK_INT >= 19 && bitmap != null) {
            PrintManager printManager = (PrintManager) this.f6714i.getSystemService("print");
            if (m37436a(bitmap)) {
                mediaSize = PrintAttributes.MediaSize.UNKNOWN_PORTRAIT;
            } else {
                mediaSize = PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE;
            }
            printManager.print(str, new C0746b(str, this.f6717l, bitmap, aVar), new PrintAttributes.Builder().setMediaSize(mediaSize).setColorMode(this.f6718m).build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PrintHelper.java */
    @RequiresApi(19)
    /* renamed from: androidx.g.a$b */
    /* loaded from: classes.dex */
    public class C0746b extends PrintDocumentAdapter {

        /* renamed from: b */
        private final String f6729b;

        /* renamed from: c */
        private final int f6730c;

        /* renamed from: d */
        private final Bitmap f6731d;

        /* renamed from: e */
        private final AbstractC0745a f6732e;

        /* renamed from: f */
        private PrintAttributes f6733f;

        C0746b(String str, int i, Bitmap bitmap, AbstractC0745a aVar) {
            this.f6729b = str;
            this.f6730c = i;
            this.f6731d = bitmap;
            this.f6732e = aVar;
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            this.f6733f = printAttributes2;
            layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.f6729b).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            PrintHelper.this.m37431a(this.f6733f, this.f6730c, this.f6731d, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            AbstractC0745a aVar = this.f6732e;
            if (aVar != null) {
                aVar.m37419a();
            }
        }
    }

    /* renamed from: a */
    public void m37428a(@NonNull String str, @NonNull Uri uri) throws FileNotFoundException {
        m37427a(str, uri, (AbstractC0745a) null);
    }

    /* renamed from: a */
    public void m37427a(@NonNull String str, @NonNull Uri uri, @Nullable AbstractC0745a aVar) throws FileNotFoundException {
        if (Build.VERSION.SDK_INT >= 19) {
            C0747c cVar = new C0747c(str, uri, aVar, this.f6717l);
            PrintManager printManager = (PrintManager) this.f6714i.getSystemService("print");
            PrintAttributes.Builder builder = new PrintAttributes.Builder();
            builder.setColorMode(this.f6718m);
            int i = this.f6719n;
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
    public class C0747c extends PrintDocumentAdapter {

        /* renamed from: a */
        final String f6734a;

        /* renamed from: b */
        final Uri f6735b;

        /* renamed from: c */
        final AbstractC0745a f6736c;

        /* renamed from: d */
        final int f6737d;

        /* renamed from: e */
        PrintAttributes f6738e;

        /* renamed from: f */
        AsyncTask<Uri, Boolean, Bitmap> f6739f;

        /* renamed from: g */
        Bitmap f6740g = null;

        C0747c(String str, Uri uri, AbstractC0745a aVar, int i) {
            this.f6734a = str;
            this.f6735b = uri;
            this.f6736c = aVar;
            this.f6737d = i;
        }

        /* JADX WARN: Type inference failed for: r11v3, types: [androidx.g.a$c$1] */
        @Override // android.print.PrintDocumentAdapter
        public void onLayout(final PrintAttributes printAttributes, final PrintAttributes printAttributes2, final CancellationSignal cancellationSignal, final PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            synchronized (this) {
                this.f6738e = printAttributes2;
            }
            if (cancellationSignal.isCanceled()) {
                layoutResultCallback.onLayoutCancelled();
            } else if (this.f6740g != null) {
                layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.f6734a).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
            } else {
                this.f6739f = new AsyncTask<Uri, Boolean, Bitmap>() { // from class: androidx.g.a.c.1
                    @Override // android.os.AsyncTask
                    protected void onPreExecute() {
                        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.g.a.c.1.1
                            @Override // android.os.CancellationSignal.OnCancelListener
                            public void onCancel() {
                                C0747c.this.m37418a();
                                cancel(false);
                            }
                        });
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    /* renamed from: a */
                    public Bitmap doInBackground(Uri... uriArr) {
                        try {
                            return PrintHelper.this.m37434a(C0747c.this.f6735b);
                        } catch (FileNotFoundException unused) {
                            return null;
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    /* renamed from: a */
                    public void onPostExecute(Bitmap bitmap) {
                        PrintAttributes.MediaSize mediaSize;
                        super.onPostExecute(bitmap);
                        if (bitmap != null && (!PrintHelper.f6704a || PrintHelper.this.f6719n == 0)) {
                            synchronized (this) {
                                mediaSize = C0747c.this.f6738e.getMediaSize();
                            }
                            if (!(mediaSize == null || mediaSize.isPortrait() == PrintHelper.m37436a(bitmap))) {
                                Matrix matrix = new Matrix();
                                matrix.postRotate(90.0f);
                                bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                            }
                        }
                        C0747c cVar = C0747c.this;
                        cVar.f6740g = bitmap;
                        if (bitmap != null) {
                            layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(cVar.f6734a).setContentType(1).setPageCount(1).build(), true ^ printAttributes2.equals(printAttributes));
                        } else {
                            layoutResultCallback.onLayoutFailed(null);
                        }
                        C0747c.this.f6739f = null;
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    /* renamed from: b */
                    public void onCancelled(Bitmap bitmap) {
                        layoutResultCallback.onLayoutCancelled();
                        C0747c.this.f6739f = null;
                    }
                }.execute(new Uri[0]);
            }
        }

        /* renamed from: a */
        void m37418a() {
            synchronized (PrintHelper.this.f6716k) {
                if (PrintHelper.this.f6715j != null) {
                    if (Build.VERSION.SDK_INT < 24) {
                        PrintHelper.this.f6715j.requestCancelDecode();
                    }
                    PrintHelper.this.f6715j = null;
                }
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            super.onFinish();
            m37418a();
            AsyncTask<Uri, Boolean, Bitmap> asyncTask = this.f6739f;
            if (asyncTask != null) {
                asyncTask.cancel(true);
            }
            AbstractC0745a aVar = this.f6736c;
            if (aVar != null) {
                aVar.m37419a();
            }
            Bitmap bitmap = this.f6740g;
            if (bitmap != null) {
                bitmap.recycle();
                this.f6740g = null;
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            PrintHelper.this.m37431a(this.f6738e, this.f6737d, this.f6740g, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    /* renamed from: a */
    static boolean m37436a(Bitmap bitmap) {
        return bitmap.getWidth() <= bitmap.getHeight();
    }

    @RequiresApi(19)
    /* renamed from: a */
    private static PrintAttributes.Builder m37432a(PrintAttributes printAttributes) {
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
    static Matrix m37437a(int i, int i2, RectF rectF, int i3) {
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
    void m37431a(final PrintAttributes printAttributes, final int i, final Bitmap bitmap, final ParcelFileDescriptor parcelFileDescriptor, final CancellationSignal cancellationSignal, final PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        final PrintAttributes build = f6705b ? printAttributes : m37432a(printAttributes).setMinMargins(new PrintAttributes.Margins(0, 0, 0, 0)).build();
        new AsyncTask<Void, Void, Throwable>() { // from class: androidx.g.a.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public Throwable doInBackground(Void... voidArr) {
                RectF rectF;
                try {
                    if (cancellationSignal.isCanceled()) {
                        return null;
                    }
                    PrintedPdfDocument printedPdfDocument = new PrintedPdfDocument(PrintHelper.this.f6714i, build);
                    Bitmap a = PrintHelper.m37435a(bitmap, build.getColorMode());
                    if (cancellationSignal.isCanceled()) {
                        return null;
                    }
                    PdfDocument.Page startPage = printedPdfDocument.startPage(1);
                    if (PrintHelper.f6705b) {
                        rectF = new RectF(startPage.getInfo().getContentRect());
                    } else {
                        PrintedPdfDocument printedPdfDocument2 = new PrintedPdfDocument(PrintHelper.this.f6714i, printAttributes);
                        PdfDocument.Page startPage2 = printedPdfDocument2.startPage(1);
                        RectF rectF2 = new RectF(startPage2.getInfo().getContentRect());
                        printedPdfDocument2.finishPage(startPage2);
                        printedPdfDocument2.close();
                        rectF = rectF2;
                    }
                    Matrix a2 = PrintHelper.m37437a(a.getWidth(), a.getHeight(), rectF, i);
                    if (!PrintHelper.f6705b) {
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
                    Log.e(PrintHelper.f6712o, "Error writing printed content", th);
                    writeResultCallback.onWriteFailed(null);
                }
            }
        }.execute(new Void[0]);
    }

    /* renamed from: a */
    Bitmap m37434a(Uri uri) throws FileNotFoundException {
        BitmapFactory.Options options;
        if (uri == null || this.f6714i == null) {
            throw new IllegalArgumentException("bad argument to getScaledBitmap");
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inJustDecodeBounds = true;
        m37433a(uri, options2);
        int i = options2.outWidth;
        int i2 = options2.outHeight;
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        int max = Math.max(i, i2);
        int i3 = 1;
        while (max > f6713p) {
            max >>>= 1;
            i3 <<= 1;
        }
        if (i3 <= 0 || Math.min(i, i2) / i3 <= 0) {
            return null;
        }
        synchronized (this.f6716k) {
            this.f6715j = new BitmapFactory.Options();
            this.f6715j.inMutable = true;
            this.f6715j.inSampleSize = i3;
            options = this.f6715j;
        }
        try {
            Bitmap a = m37433a(uri, options);
            synchronized (this.f6716k) {
                this.f6715j = null;
            }
            return a;
        } catch (Throwable th) {
            synchronized (this.f6716k) {
                this.f6715j = null;
                throw th;
            }
        }
    }

    /* renamed from: a */
    private Bitmap m37433a(Uri uri, BitmapFactory.Options options) throws FileNotFoundException {
        Context context;
        Throwable th;
        if (uri == null || (context = this.f6714i) == null) {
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
                        Log.w(f6712o, "close fail ", e);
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
                        Log.w(f6712o, "close fail ", e2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    static Bitmap m37435a(Bitmap bitmap, int i) {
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
