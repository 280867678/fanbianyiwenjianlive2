package p067e.p273q.p276c.p281f;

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
import com.amazonaws.services.p010s3.model.InstructionFileId;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.core.DrawerPopupView;
import com.lxj.xpopup.enums.ImageType;
import com.lxj.xpopup.impl.FullScreenPopupView;
import com.lxj.xpopup.impl.PartShadowPopupView;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p067e.p273q.p276c.p279d.XPopupImageLoader;

/* renamed from: e.q.c.f.c */
/* loaded from: classes.dex */
public class XPopupUtils {

    /* renamed from: a */
    public static int f17349a;

    /* renamed from: b */
    public static Context f17350b;

    /* compiled from: XPopupUtils.java */
    /* renamed from: e.q.c.f.c$a */
    /* loaded from: classes.dex */
    public static class RunnableC4760a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ ViewGroup f17351b;

        /* renamed from: c */
        public final /* synthetic */ int f17352c;

        /* renamed from: d */
        public final /* synthetic */ int f17353d;

        /* renamed from: e */
        public final /* synthetic */ Runnable f17354e;

        public RunnableC4760a(ViewGroup viewGroup, int i, int i2, Runnable runnable) {
            this.f17351b = viewGroup;
            this.f17352c = i;
            this.f17353d = i2;
            this.f17354e = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup.LayoutParams layoutParams = this.f17351b.getLayoutParams();
            View childAt = this.f17351b.getChildAt(0);
            ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
            int measuredWidth = this.f17351b.getMeasuredWidth();
            if (layoutParams2.width == -2) {
                measuredWidth = Math.min(measuredWidth, childAt.getMeasuredWidth());
            }
            int i = this.f17352c;
            if (i != 0) {
                layoutParams.width = Math.min(measuredWidth, i);
            }
            int measuredHeight = this.f17351b.getMeasuredHeight();
            if (layoutParams2.height == -1) {
                measuredHeight = ((ViewGroup) this.f17351b.getParent()).getMeasuredHeight();
                layoutParams.height = measuredHeight;
            }
            if (this.f17353d != 0) {
                int i2 = layoutParams.height;
                if (i2 == -1 || i2 == XPopupUtils.m4759b(this.f17351b.getContext()) + XPopupUtils.m4755c()) {
                    layoutParams2.height = Math.min(childAt.getMeasuredHeight(), this.f17353d);
                    childAt.setLayoutParams(layoutParams2);
                } else {
                    layoutParams.height = Math.min(measuredHeight, this.f17353d);
                }
            }
            this.f17351b.setLayoutParams(layoutParams);
            Runnable runnable = this.f17354e;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* compiled from: XPopupUtils.java */
    /* renamed from: e.q.c.f.c$b */
    /* loaded from: classes.dex */
    public static class RunnableC4761b implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ XPopupImageLoader f17355b;

        /* renamed from: c */
        public final /* synthetic */ Object f17356c;

        /* renamed from: d */
        public final /* synthetic */ Handler f17357d;

        /* compiled from: XPopupUtils.java */
        /* renamed from: e.q.c.f.c$b$a */
        /* loaded from: classes.dex */
        public class RunnableC4762a implements Runnable {
            public RunnableC4762a(RunnableC4761b bVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(XPopupUtils.f17350b, "图片不存在！", 0).show();
                Context unused = XPopupUtils.f17350b = null;
            }
        }

        /* compiled from: XPopupUtils.java */
        /* renamed from: e.q.c.f.c$b$b */
        /* loaded from: classes.dex */
        public class C4763b implements MediaScannerConnection.OnScanCompletedListener {

            /* compiled from: XPopupUtils.java */
            /* renamed from: e.q.c.f.c$b$b$a */
            /* loaded from: classes.dex */
            public class RunnableC4764a implements Runnable {
                public RunnableC4764a(C4763b bVar) {
                }

                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(XPopupUtils.f17350b, "已保存到相册！", 0).show();
                    Context unused = XPopupUtils.f17350b = null;
                }
            }

            public C4763b() {
            }

            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public void onScanCompleted(String str, Uri uri) {
                RunnableC4761b.this.f17357d.post(new RunnableC4764a(this));
            }
        }

        /* compiled from: XPopupUtils.java */
        /* renamed from: e.q.c.f.c$b$c */
        /* loaded from: classes.dex */
        public class RunnableC4765c implements Runnable {
            public RunnableC4765c(RunnableC4761b bVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(XPopupUtils.f17350b, "没有保存权限，保存功能无法使用！", 0).show();
                Context unused = XPopupUtils.f17350b = null;
            }
        }

        public RunnableC4761b(XPopupImageLoader iVar, Object obj, Handler handler) {
            this.f17355b = iVar;
            this.f17356c = obj;
            this.f17357d = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            File a = this.f17355b.m4867a(XPopupUtils.f17350b, this.f17356c);
            if (a == null) {
                this.f17357d.post(new RunnableC4762a(this));
                return;
            }
            String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + Environment.DIRECTORY_PICTURES;
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            try {
                String b = XPopupUtils.m4757b(ImageHeaderParser.m4789a(new FileInputStream(a)));
                File file2 = new File(str, System.currentTimeMillis() + InstructionFileId.DOT + b);
                if (file2.exists()) {
                    file2.delete();
                }
                file2.createNewFile();
                XPopupUtils.m4756b(file2, new FileInputStream(a));
                MediaScannerConnection.scanFile(XPopupUtils.f17350b, new String[]{file2.getAbsolutePath()}, new String[]{"image/" + b}, new C4763b());
            } catch (IOException e) {
                e.printStackTrace();
                this.f17357d.post(new RunnableC4765c(this));
            }
        }
    }

    /* compiled from: XPopupUtils.java */
    /* renamed from: e.q.c.f.c$c */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4766c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17359a = new int[ImageType.values().length];

        static {
            try {
                f17359a[ImageType.GIF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17359a[ImageType.PNG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17359a[ImageType.PNG_A.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17359a[ImageType.WEBP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17359a[ImageType.WEBP_A.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17359a[ImageType.JPEG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: a */
    public static void m4765a(EditText editText, int i) {
    }

    /* renamed from: b */
    public static int m4759b(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getHeight();
    }

    /* renamed from: c */
    public static int m4754c(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth();
    }

    /* renamed from: d */
    public static boolean m4753d(Context context) {
        boolean z;
        ViewGroup viewGroup = (ViewGroup) ((Activity) context).getWindow().getDecorView();
        int childCount = viewGroup.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                z = false;
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            int id = childAt.getId();
            if (id != -1 && "navigationBarBackground".equals(context.getResources().getResourceEntryName(id)) && childAt.getVisibility() == 0) {
                z = true;
                break;
            }
            i++;
        }
        return z ? (viewGroup.getSystemUiVisibility() & 2) == 0 : z;
    }

    /* renamed from: b */
    public static int m4760b() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: c */
    public static int m4755c() {
        Resources system = Resources.getSystem();
        return system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME));
    }

    /* renamed from: a */
    public static int m4772a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public static void m4758b(BasePopupView basePopupView) {
        boolean z = basePopupView instanceof PartShadowPopupView;
        if (!z && (basePopupView instanceof AttachPopupView)) {
            return;
        }
        if (!z || m4764a(basePopupView)) {
            basePopupView.getPopupContentView().animate().translationY(0.0f).setInterpolator(new OvershootInterpolator(0.0f)).setDuration(200L).start();
        }
    }

    /* renamed from: a */
    public static void m4768a(View view, int i, int i2) {
        if (i > 0 || i2 > 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (i > 0) {
                layoutParams.width = i;
            }
            if (i2 > 0) {
                layoutParams.height = i2;
            }
            view.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public static void m4767a(ViewGroup viewGroup, int i, int i2) {
        m4766a(viewGroup, i, i2, null);
    }

    /* renamed from: b */
    public static String m4757b(ImageType imageType) {
        switch (C4766c.f17359a[imageType.ordinal()]) {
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

    /* renamed from: a */
    public static void m4766a(ViewGroup viewGroup, int i, int i2, Runnable runnable) {
        viewGroup.post(new RunnableC4760a(viewGroup, i, i2, runnable));
    }

    /* renamed from: b */
    public static boolean m4756b(File file, InputStream inputStream) {
        Throwable th;
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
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
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            try {
                bufferedOutputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            return true;
        } catch (IOException e5) {
            e = e5;
            bufferedOutputStream2 = bufferedOutputStream;
            e.printStackTrace();
            try {
                inputStream.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            try {
                inputStream.close();
            } catch (IOException e8) {
                e8.printStackTrace();
            }
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e9) {
                    e9.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static BitmapDrawable m4770a(Resources resources, int i, int i2) {
        Bitmap createBitmap = Bitmap.createBitmap(i, 20, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColor(i2);
        canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), 4.0f, paint);
        paint.setColor(0);
        canvas.drawRect(0.0f, 4.0f, createBitmap.getWidth(), 20.0f, paint);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, createBitmap);
        bitmapDrawable.setGravity(80);
        return bitmapDrawable;
    }

    /* renamed from: a */
    public static StateListDrawable m4769a(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842908}, drawable2);
        stateListDrawable.addState(new int[0], drawable);
        return stateListDrawable;
    }

    /* renamed from: a */
    public static boolean m4776a(float f, float f2, Rect rect) {
        return f >= ((float) rect.left) && f <= ((float) rect.right) && f2 >= ((float) rect.top) && f2 <= ((float) rect.bottom);
    }

    /* renamed from: a */
    public static int m4774a(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int abs = Math.abs(decorView.getBottom() - rect.bottom);
        if (abs > m4760b()) {
            return abs - f17349a;
        }
        f17349a = abs;
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e5, code lost:
        if (r10 > 0) goto L_0x00e9;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ec  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m4775a(int i, BasePopupView basePopupView) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (basePopupView.f4068b.f17264o.booleanValue()) {
            ArrayList arrayList = new ArrayList();
            m4761a(arrayList, basePopupView);
            EditText editText = null;
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                EditText editText2 = (EditText) it.next();
                if (editText2.isFocused()) {
                    editText = editText2;
                    break;
                }
            }
            int height = basePopupView.getPopupContentView().getHeight();
            int width = basePopupView.getPopupContentView().getWidth();
            if (basePopupView.getPopupImplView() != null) {
                height = Math.min(height, basePopupView.getPopupImplView().getMeasuredHeight());
                width = Math.min(width, basePopupView.getPopupImplView().getMeasuredWidth());
            }
            int b = m4759b(basePopupView.getContext());
            if (editText != null) {
                int[] iArr = new int[2];
                editText.getLocationInWindow(iArr);
                i3 = iArr[1];
                i2 = editText.getMeasuredHeight() + i3;
            } else {
                i3 = 0;
                i2 = 0;
            }
            if ((basePopupView instanceof PartShadowPopupView) || !(basePopupView instanceof AttachPopupView)) {
                boolean z = basePopupView instanceof FullScreenPopupView;
                if ((!z && (width != m4754c(basePopupView.getContext()) || height != m4759b(basePopupView.getContext()) + m4755c())) || i2 + i >= b) {
                    if (z) {
                        int i6 = (i2 + i) - b;
                        if (editText != null && i6 > 0) {
                            i = i6;
                            if (i == 0 || basePopupView.getPopupContentView().getTranslationY() == 0.0f) {
                                basePopupView.getPopupContentView().animate().translationY(-i).setDuration(200L).setInterpolator(new OvershootInterpolator(0.0f)).start();
                            }
                            return;
                        }
                        i = 0;
                        if (i == 0) {
                        }
                        basePopupView.getPopupContentView().animate().translationY(-i).setDuration(200L).setInterpolator(new OvershootInterpolator(0.0f)).start();
                    }
                    if (basePopupView instanceof CenterPopupView) {
                        int c = i - (((b - height) + m4755c()) / 2);
                        if (editText != null && (i5 = i3 - c) < 0) {
                            c += i5 - m4755c();
                        }
                        i = Math.max(0, c);
                    } else if (!(basePopupView instanceof BottomPopupView)) {
                        if (m4764a(basePopupView) || (basePopupView instanceof DrawerPopupView)) {
                            i = (i2 + i) - b;
                            if (editText != null) {
                            }
                        }
                        i = 0;
                    } else if (editText != null && (i4 = i3 - i) < 0) {
                        i += i4 - m4755c();
                    }
                    if (i == 0) {
                    }
                    basePopupView.getPopupContentView().animate().translationY(-i).setDuration(200L).setInterpolator(new OvershootInterpolator(0.0f)).start();
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m4764a(BasePopupView basePopupView) {
        return (basePopupView instanceof PartShadowPopupView) && ((PartShadowPopupView) basePopupView).f4056r;
    }

    /* renamed from: a */
    public static void m4761a(ArrayList<EditText> arrayList, ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof EditText) && childAt.getVisibility() == 0) {
                arrayList.add((EditText) childAt);
            } else if (childAt instanceof ViewGroup) {
                m4761a(arrayList, (ViewGroup) childAt);
            }
        }
    }

    /* renamed from: a */
    public static void m4771a(Context context, XPopupImageLoader iVar, Object obj) {
        Handler handler = new Handler(Looper.getMainLooper());
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        f17350b = context;
        newSingleThreadExecutor.execute(new RunnableC4761b(iVar, obj, handler));
    }
}
