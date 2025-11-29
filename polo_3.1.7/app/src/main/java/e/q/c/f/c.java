package e.q.c.f;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.EditText;
import android.widget.Toast;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.enums.ImageType;
import com.lxj.xpopup.impl.PartShadowPopupView;
import e.q.c.d.i;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: XPopupUtils.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static int f11601a;

    /* renamed from: b  reason: collision with root package name */
    public static Context f11602b;

    /* compiled from: XPopupUtils.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ViewGroup f11603b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f11604c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ int f11605d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ Runnable f11606e;

        public a(ViewGroup viewGroup, int i2, int i3, Runnable runnable) {
            this.f11603b = viewGroup;
            this.f11604c = i2;
            this.f11605d = i3;
            this.f11606e = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup.LayoutParams layoutParams = this.f11603b.getLayoutParams();
            View childAt = this.f11603b.getChildAt(0);
            ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
            int measuredWidth = this.f11603b.getMeasuredWidth();
            if (layoutParams2.width == -2) {
                measuredWidth = Math.min(measuredWidth, childAt.getMeasuredWidth());
            }
            int i2 = this.f11604c;
            if (i2 != 0) {
                layoutParams.width = Math.min(measuredWidth, i2);
            }
            int measuredHeight = this.f11603b.getMeasuredHeight();
            if (layoutParams2.height == -1) {
                measuredHeight = ((ViewGroup) this.f11603b.getParent()).getMeasuredHeight();
                layoutParams.height = measuredHeight;
            }
            if (this.f11605d != 0) {
                int i3 = layoutParams.height;
                if (i3 == -1 || i3 == c.b(this.f11603b.getContext()) + c.c()) {
                    layoutParams2.height = Math.min(childAt.getMeasuredHeight(), this.f11605d);
                    childAt.setLayoutParams(layoutParams2);
                } else {
                    layoutParams.height = Math.min(measuredHeight, this.f11605d);
                }
            }
            this.f11603b.setLayoutParams(layoutParams);
            Runnable runnable = this.f11606e;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* compiled from: XPopupUtils.java */
    /* loaded from: classes.dex */
    public static class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ i f11607b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Object f11608c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ Handler f11609d;

        /* compiled from: XPopupUtils.java */
        /* loaded from: classes.dex */
        public class a implements Runnable {
            public a(b bVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(c.f11602b, "图片不存在！", 0).show();
                Context unused = c.f11602b = null;
            }
        }

        /* compiled from: XPopupUtils.java */
        /* renamed from: e.q.c.f.c$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0118b implements MediaScannerConnection.OnScanCompletedListener {

            /* compiled from: XPopupUtils.java */
            /* renamed from: e.q.c.f.c$b$b$a */
            /* loaded from: classes.dex */
            public class a implements Runnable {
                public a(C0118b bVar) {
                }

                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(c.f11602b, "已保存到相册！", 0).show();
                    Context unused = c.f11602b = null;
                }
            }

            public C0118b() {
            }

            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public void onScanCompleted(String str, Uri uri) {
                b.this.f11609d.post(new a(this));
            }
        }

        /* compiled from: XPopupUtils.java */
        /* renamed from: e.q.c.f.c$b$c  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class RunnableC0119c implements Runnable {
            public RunnableC0119c(b bVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(c.f11602b, "没有保存权限，保存功能无法使用！", 0).show();
                Context unused = c.f11602b = null;
            }
        }

        public b(i iVar, Object obj, Handler handler) {
            this.f11607b = iVar;
            this.f11608c = obj;
            this.f11609d = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            File a2 = this.f11607b.a(c.f11602b, this.f11608c);
            if (a2 == null) {
                this.f11609d.post(new a(this));
                return;
            }
            String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + Environment.DIRECTORY_PICTURES;
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            try {
                String b2 = c.b(e.q.c.f.a.a(new FileInputStream(a2)));
                File file2 = new File(str, System.currentTimeMillis() + InstructionFileId.DOT + b2);
                if (file2.exists()) {
                    file2.delete();
                }
                file2.createNewFile();
                c.b(file2, new FileInputStream(a2));
                MediaScannerConnection.scanFile(c.f11602b, new String[]{file2.getAbsolutePath()}, new String[]{"image/" + b2}, new C0118b());
            } catch (IOException e2) {
                e2.printStackTrace();
                this.f11609d.post(new RunnableC0119c(this));
            }
        }
    }

    /* compiled from: XPopupUtils.java */
    /* renamed from: e.q.c.f.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0120c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11611a = new int[ImageType.values().length];

        static {
            try {
                f11611a[ImageType.GIF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11611a[ImageType.PNG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11611a[ImageType.PNG_A.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11611a[ImageType.WEBP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11611a[ImageType.WEBP_A.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11611a[ImageType.JPEG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static void a(EditText editText, int i2) {
    }

    public static int b(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getHeight();
    }

    public static int c(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth();
    }

    public static boolean d(Context context) {
        boolean z;
        ViewGroup viewGroup = (ViewGroup) ((Activity) context).getWindow().getDecorView();
        int childCount = viewGroup.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                z = false;
                break;
            }
            View childAt = viewGroup.getChildAt(i2);
            int id = childAt.getId();
            if (id != -1 && "navigationBarBackground".equals(context.getResources().getResourceEntryName(id)) && childAt.getVisibility() == 0) {
                z = true;
                break;
            }
            i2++;
        }
        return z ? (viewGroup.getSystemUiVisibility() & 2) == 0 : z;
    }

    public static int b() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static int c() {
        Resources system = Resources.getSystem();
        return system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME));
    }

    public static int a(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void b(BasePopupView basePopupView) {
        boolean z = basePopupView instanceof PartShadowPopupView;
        if (!z && (basePopupView instanceof AttachPopupView)) {
            return;
        }
        if (!z || a(basePopupView)) {
            basePopupView.getPopupContentView().animate().translationY(0.0f).setInterpolator(new OvershootInterpolator(0.0f)).setDuration(200L).start();
        }
    }

    public static void a(View view, int i2, int i3) {
        if (i2 > 0 || i3 > 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (i2 > 0) {
                layoutParams.width = i2;
            }
            if (i3 > 0) {
                layoutParams.height = i3;
            }
            view.setLayoutParams(layoutParams);
        }
    }

    public static void a(ViewGroup viewGroup, int i2, int i3) {
        a(viewGroup, i2, i3, null);
    }

    public static String b(ImageType imageType) {
        switch (C0120c.f11611a[imageType.ordinal()]) {
            case 1:
                return "gif";
            case 2:
            case 3:
                return "png";
            case 4:
            case 5:
                return "webp";
            case 6:
            default:
                return "jpeg";
        }
    }

    public static void a(ViewGroup viewGroup, int i2, int i3, Runnable runnable) {
        viewGroup.post(new a(viewGroup, i2, i3, runnable));
    }

    public static boolean b(File file, InputStream inputStream) {
        Throwable th;
        IOException e2;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e2 = e3;
        }
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int read = inputStream.read(bArr, 0, 8192);
                if (read == -1) {
                    break;
                }
                bufferedOutputStream.write(bArr, 0, read);
            }
            try {
                inputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            try {
                bufferedOutputStream.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            return true;
        } catch (IOException e6) {
            e2 = e6;
            bufferedOutputStream2 = bufferedOutputStream;
            e2.printStackTrace();
            try {
                inputStream.close();
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            try {
                inputStream.close();
            } catch (IOException e9) {
                e9.printStackTrace();
            }
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static BitmapDrawable a(Resources resources, int i2, int i3) {
        Bitmap createBitmap = Bitmap.createBitmap(i2, 20, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColor(i3);
        canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), 4.0f, paint);
        paint.setColor(0);
        canvas.drawRect(0.0f, 4.0f, createBitmap.getWidth(), 20.0f, paint);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, createBitmap);
        bitmapDrawable.setGravity(80);
        return bitmapDrawable;
    }

    public static StateListDrawable a(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842908}, drawable2);
        stateListDrawable.addState(new int[0], drawable);
        return stateListDrawable;
    }

    public static boolean a(float f2, float f3, Rect rect) {
        return f2 >= ((float) rect.left) && f2 <= ((float) rect.right) && f3 >= ((float) rect.top) && f3 <= ((float) rect.bottom);
    }

    public static int a(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int abs = Math.abs(decorView.getBottom() - rect.bottom);
        if (abs > b()) {
            return abs - f11601a;
        }
        f11601a = abs;
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e5, code lost:
        if (r10 > 0) goto L_0x00e9;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(int r10, com.lxj.xpopup.core.BasePopupView r11) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.q.c.f.c.a(int, com.lxj.xpopup.core.BasePopupView):void");
    }

    public static boolean a(BasePopupView basePopupView) {
        return (basePopupView instanceof PartShadowPopupView) && ((PartShadowPopupView) basePopupView).r;
    }

    public static void a(ArrayList<EditText> arrayList, ViewGroup viewGroup) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof EditText) && childAt.getVisibility() == 0) {
                arrayList.add((EditText) childAt);
            } else if (childAt instanceof ViewGroup) {
                a(arrayList, (ViewGroup) childAt);
            }
        }
    }

    public static void a(Context context, i iVar, Object obj) {
        Handler handler = new Handler(Looper.getMainLooper());
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        f11602b = context;
        newSingleThreadExecutor.execute(new b(iVar, obj, handler));
    }
}
