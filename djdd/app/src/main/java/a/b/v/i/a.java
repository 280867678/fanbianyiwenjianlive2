package a.b.v.i;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.l0;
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
import com.yalantis.ucrop.view.CropImageView;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: PrintHelper.java */
/* loaded from: classes.dex */
public final class a {
    @SuppressLint({"InlinedApi"})
    public static final int COLOR_MODE_COLOR = 2;
    @SuppressLint({"InlinedApi"})
    public static final int COLOR_MODE_MONOCHROME = 1;
    public static final int ORIENTATION_LANDSCAPE = 1;
    public static final int ORIENTATION_PORTRAIT = 2;
    public static final int SCALE_MODE_FILL = 2;
    public static final int SCALE_MODE_FIT = 1;

    /* renamed from: g  reason: collision with root package name */
    private static final String f386g = "PrintHelper";

    /* renamed from: h  reason: collision with root package name */
    private static final int f387h = 3500;

    /* renamed from: i  reason: collision with root package name */
    static final boolean f388i;

    /* renamed from: j  reason: collision with root package name */
    static final boolean f389j;

    /* renamed from: a  reason: collision with root package name */
    final Context f390a;

    /* renamed from: b  reason: collision with root package name */
    BitmapFactory.Options f391b = null;

    /* renamed from: c  reason: collision with root package name */
    final Object f392c = new Object();

    /* renamed from: d  reason: collision with root package name */
    int f393d = 2;

    /* renamed from: e  reason: collision with root package name */
    int f394e = 2;

    /* renamed from: f  reason: collision with root package name */
    int f395f = 1;

    /* compiled from: PrintHelper.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PrintHelper.java */
    @l0(19)
    /* loaded from: classes.dex */
    public class c extends PrintDocumentAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final String f404a;

        /* renamed from: b  reason: collision with root package name */
        private final int f405b;

        /* renamed from: c  reason: collision with root package name */
        private final Bitmap f406c;

        /* renamed from: d  reason: collision with root package name */
        private final b f407d;

        /* renamed from: e  reason: collision with root package name */
        private PrintAttributes f408e;

        c(String str, int i2, Bitmap bitmap, b bVar) {
            this.f404a = str;
            this.f405b = i2;
            this.f406c = bitmap;
            this.f407d = bVar;
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            b bVar = this.f407d;
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            this.f408e = printAttributes2;
            layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.f404a).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            a.this.a(this.f408e, this.f405b, this.f406c, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PrintHelper.java */
    @l0(19)
    /* loaded from: classes.dex */
    public class d extends PrintDocumentAdapter {

        /* renamed from: a  reason: collision with root package name */
        final String f410a;

        /* renamed from: b  reason: collision with root package name */
        final Uri f411b;

        /* renamed from: c  reason: collision with root package name */
        final b f412c;

        /* renamed from: d  reason: collision with root package name */
        final int f413d;

        /* renamed from: e  reason: collision with root package name */
        PrintAttributes f414e;

        /* renamed from: f  reason: collision with root package name */
        AsyncTask<Uri, Boolean, Bitmap> f415f;

        /* renamed from: g  reason: collision with root package name */
        Bitmap f416g = null;

        /* compiled from: PrintHelper.java */
        /* renamed from: a.b.v.i.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class AsyncTaskC0025a extends AsyncTask<Uri, Boolean, Bitmap> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CancellationSignal f418a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ PrintAttributes f419b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ PrintAttributes f420c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ PrintDocumentAdapter.LayoutResultCallback f421d;

            /* compiled from: PrintHelper.java */
            /* renamed from: a.b.v.i.a$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class C0026a implements CancellationSignal.OnCancelListener {
                C0026a() {
                }

                @Override // android.os.CancellationSignal.OnCancelListener
                public void onCancel() {
                    d.this.a();
                    AsyncTaskC0025a.this.cancel(false);
                }
            }

            AsyncTaskC0025a(CancellationSignal cancellationSignal, PrintAttributes printAttributes, PrintAttributes printAttributes2, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback) {
                this.f418a = cancellationSignal;
                this.f419b = printAttributes;
                this.f420c = printAttributes2;
                this.f421d = layoutResultCallback;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public Bitmap doInBackground(Uri... uriArr) {
                try {
                    return a.this.a(d.this.f411b);
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: b */
            public void onPostExecute(Bitmap bitmap) {
                PrintAttributes.MediaSize mediaSize;
                super.onPostExecute(bitmap);
                if (bitmap != null && (!a.f388i || a.this.f395f == 0)) {
                    synchronized (this) {
                        mediaSize = d.this.f414e.getMediaSize();
                    }
                    if (!(mediaSize == null || mediaSize.isPortrait() == a.a(bitmap))) {
                        Matrix matrix = new Matrix();
                        matrix.postRotate(90.0f);
                        bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    }
                }
                d dVar = d.this;
                dVar.f416g = bitmap;
                if (bitmap != null) {
                    this.f421d.onLayoutFinished(new PrintDocumentInfo.Builder(dVar.f410a).setContentType(1).setPageCount(1).build(), true ^ this.f419b.equals(this.f420c));
                } else {
                    this.f421d.onLayoutFailed(null);
                }
                d.this.f415f = null;
            }

            @Override // android.os.AsyncTask
            protected void onPreExecute() {
                this.f418a.setOnCancelListener(new C0026a());
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void onCancelled(Bitmap bitmap) {
                this.f421d.onLayoutCancelled();
                d.this.f415f = null;
            }
        }

        d(String str, Uri uri, b bVar, int i2) {
            this.f410a = str;
            this.f411b = uri;
            this.f412c = bVar;
            this.f413d = i2;
        }

        void a() {
            synchronized (a.this.f392c) {
                if (a.this.f391b != null) {
                    if (Build.VERSION.SDK_INT < 24) {
                        a.this.f391b.requestCancelDecode();
                    }
                    a.this.f391b = null;
                }
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            super.onFinish();
            a();
            AsyncTask<Uri, Boolean, Bitmap> asyncTask = this.f415f;
            if (asyncTask != null) {
                asyncTask.cancel(true);
            }
            b bVar = this.f412c;
            if (bVar != null) {
                bVar.a();
            }
            Bitmap bitmap = this.f416g;
            if (bitmap != null) {
                bitmap.recycle();
                this.f416g = null;
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            synchronized (this) {
                this.f414e = printAttributes2;
            }
            if (cancellationSignal.isCanceled()) {
                layoutResultCallback.onLayoutCancelled();
            } else if (this.f416g != null) {
                layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.f410a).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
            } else {
                this.f415f = new AsyncTaskC0025a(cancellationSignal, printAttributes2, printAttributes, layoutResultCallback).execute(new Uri[0]);
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            a.this.a(this.f414e, this.f413d, this.f416g, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        boolean z = false;
        f388i = i2 < 20 || i2 > 23;
        if (Build.VERSION.SDK_INT != 23) {
            z = true;
        }
        f389j = z;
    }

    public a(@g0 Context context) {
        this.f390a = context;
    }

    public static boolean d() {
        return Build.VERSION.SDK_INT >= 19;
    }

    public void a(int i2) {
        this.f394e = i2;
    }

    public void b(int i2) {
        this.f395f = i2;
    }

    public void c(int i2) {
        this.f393d = i2;
    }

    public int a() {
        return this.f394e;
    }

    public int b() {
        if (Build.VERSION.SDK_INT < 19 || this.f395f != 0) {
            return this.f395f;
        }
        return 1;
    }

    public int c() {
        return this.f393d;
    }

    public void a(@g0 String str, @g0 Bitmap bitmap) {
        a(str, bitmap, (b) null);
    }

    public void a(@g0 String str, @g0 Bitmap bitmap, @h0 b bVar) {
        PrintAttributes.MediaSize mediaSize;
        if (Build.VERSION.SDK_INT >= 19 && bitmap != null) {
            PrintManager printManager = (PrintManager) this.f390a.getSystemService("print");
            if (a(bitmap)) {
                mediaSize = PrintAttributes.MediaSize.UNKNOWN_PORTRAIT;
            } else {
                mediaSize = PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE;
            }
            printManager.print(str, new c(str, this.f393d, bitmap, bVar), new PrintAttributes.Builder().setMediaSize(mediaSize).setColorMode(this.f394e).build());
        }
    }

    public void a(@g0 String str, @g0 Uri uri) throws FileNotFoundException {
        a(str, uri, (b) null);
    }

    public void a(@g0 String str, @g0 Uri uri, @h0 b bVar) throws FileNotFoundException {
        if (Build.VERSION.SDK_INT >= 19) {
            d dVar = new d(str, uri, bVar, this.f393d);
            PrintManager printManager = (PrintManager) this.f390a.getSystemService("print");
            PrintAttributes.Builder builder = new PrintAttributes.Builder();
            builder.setColorMode(this.f394e);
            int i2 = this.f395f;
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

    @l0(19)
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
        float f2;
        Matrix matrix = new Matrix();
        float f3 = i2;
        float width = rectF.width() / f3;
        if (i4 == 2) {
            f2 = Math.max(width, rectF.height() / i3);
        } else {
            f2 = Math.min(width, rectF.height() / i3);
        }
        matrix.postScale(f2, f2);
        matrix.postTranslate((rectF.width() - (f3 * f2)) / 2.0f, (rectF.height() - (i3 * f2)) / 2.0f);
        return matrix;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrintHelper.java */
    /* renamed from: a.b.v.i.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class AsyncTaskC0024a extends AsyncTask<Void, Void, Throwable> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CancellationSignal f396a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PrintAttributes f397b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Bitmap f398c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ PrintAttributes f399d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f400e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ ParcelFileDescriptor f401f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ PrintDocumentAdapter.WriteResultCallback f402g;

        AsyncTaskC0024a(CancellationSignal cancellationSignal, PrintAttributes printAttributes, Bitmap bitmap, PrintAttributes printAttributes2, int i2, ParcelFileDescriptor parcelFileDescriptor, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            this.f396a = cancellationSignal;
            this.f397b = printAttributes;
            this.f398c = bitmap;
            this.f399d = printAttributes2;
            this.f400e = i2;
            this.f401f = parcelFileDescriptor;
            this.f402g = writeResultCallback;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Throwable doInBackground(Void... voidArr) {
            RectF rectF;
            try {
                if (this.f396a.isCanceled()) {
                    return null;
                }
                PrintedPdfDocument printedPdfDocument = new PrintedPdfDocument(a.this.f390a, this.f397b);
                Bitmap a2 = a.a(this.f398c, this.f397b.getColorMode());
                if (this.f396a.isCanceled()) {
                    return null;
                }
                PdfDocument.Page startPage = printedPdfDocument.startPage(1);
                if (a.f389j) {
                    rectF = new RectF(startPage.getInfo().getContentRect());
                } else {
                    PrintedPdfDocument printedPdfDocument2 = new PrintedPdfDocument(a.this.f390a, this.f399d);
                    PdfDocument.Page startPage2 = printedPdfDocument2.startPage(1);
                    RectF rectF2 = new RectF(startPage2.getInfo().getContentRect());
                    printedPdfDocument2.finishPage(startPage2);
                    printedPdfDocument2.close();
                    rectF = rectF2;
                }
                Matrix a3 = a.a(a2.getWidth(), a2.getHeight(), rectF, this.f400e);
                if (!a.f389j) {
                    a3.postTranslate(rectF.left, rectF.top);
                    startPage.getCanvas().clipRect(rectF);
                }
                startPage.getCanvas().drawBitmap(a2, a3, null);
                printedPdfDocument.finishPage(startPage);
                if (this.f396a.isCanceled()) {
                    printedPdfDocument.close();
                    if (this.f401f != null) {
                        try {
                            this.f401f.close();
                        } catch (IOException unused) {
                        }
                    }
                    if (a2 != this.f398c) {
                        a2.recycle();
                    }
                    return null;
                }
                printedPdfDocument.writeTo(new FileOutputStream(this.f401f.getFileDescriptor()));
                printedPdfDocument.close();
                if (this.f401f != null) {
                    try {
                        this.f401f.close();
                    } catch (IOException unused2) {
                    }
                }
                if (a2 != this.f398c) {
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
            if (this.f396a.isCanceled()) {
                this.f402g.onWriteCancelled();
            } else if (th == null) {
                this.f402g.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
            } else {
                Log.e(a.f386g, "Error writing printed content", th);
                this.f402g.onWriteFailed(null);
            }
        }
    }

    @l0(19)
    void a(PrintAttributes printAttributes, int i2, Bitmap bitmap, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        new AsyncTaskC0024a(cancellationSignal, f389j ? printAttributes : a(printAttributes).setMinMargins(new PrintAttributes.Margins(0, 0, 0, 0)).build(), bitmap, printAttributes, i2, parcelFileDescriptor, writeResultCallback).execute(new Void[0]);
    }

    Bitmap a(Uri uri) throws FileNotFoundException {
        BitmapFactory.Options options;
        if (uri == null || this.f390a == null) {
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
            while (max > f387h) {
                max >>>= 1;
                i4 <<= 1;
            }
            if (i4 > 0 && Math.min(i2, i3) / i4 > 0) {
                synchronized (this.f392c) {
                    this.f391b = new BitmapFactory.Options();
                    this.f391b.inMutable = true;
                    this.f391b.inSampleSize = i4;
                    options = this.f391b;
                }
                try {
                    Bitmap a2 = a(uri, options);
                    synchronized (this.f392c) {
                        this.f391b = null;
                    }
                    return a2;
                } catch (Throwable th) {
                    synchronized (this.f392c) {
                        this.f391b = null;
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
        if (uri == null || (context = this.f390a) == null) {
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
                    } catch (IOException e2) {
                        Log.w(f386g, "close fail ", e2);
                    }
                }
                return decodeStream;
            } catch (Throwable th2) {
                th = th2;
                inputStream = openInputStream;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e3) {
                        Log.w(f386g, "close fail ", e3);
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
        colorMatrix.setSaturation(CropImageView.DEFAULT_ASPECT_RATIO);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }
}
