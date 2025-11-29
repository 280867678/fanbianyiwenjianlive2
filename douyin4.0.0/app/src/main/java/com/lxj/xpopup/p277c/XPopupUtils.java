package com.lxj.xpopup.p277c;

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
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.EditText;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.core.DrawerPopupView;
import com.lxj.xpopup.core.PositionPopupView;
import com.lxj.xpopup.enums.ImageType;
import com.lxj.xpopup.impl.FullScreenPopupView;
import com.lxj.xpopup.impl.PartShadowPopupView;
import com.lxj.xpopup.p276b.XPopupImageLoader;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executors;

/* renamed from: com.lxj.xpopup.c.c */
/* loaded from: classes2.dex */
public class XPopupUtils {

    /* renamed from: a */
    private static int f27821a;

    /* renamed from: b */
    private static Context f27822b;

    /* renamed from: a */
    public static void m13085a(EditText editText, int i) {
    }

    /* renamed from: a */
    public static int m13093a(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth();
    }

    /* renamed from: b */
    public static int m13078b(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getHeight();
    }

    /* renamed from: a */
    public static int m13092a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    public static int m13097a() {
        Resources system = Resources.getSystem();
        return system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* renamed from: b */
    public static int m13080b() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: a */
    public static void m13088a(View view, int i, int i2) {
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
    public static void m13087a(ViewGroup viewGroup, int i, int i2) {
        m13086a(viewGroup, i, i2, null);
    }

    /* renamed from: a */
    public static void m13086a(final ViewGroup viewGroup, final int i, final int i2, final Runnable runnable) {
        viewGroup.post(new Runnable() { // from class: com.lxj.xpopup.c.c.1
            @Override // java.lang.Runnable
            public void run() {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                View childAt = viewGroup.getChildAt(0);
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                int measuredWidth = viewGroup.getMeasuredWidth();
                int i3 = layoutParams2.width;
                int i4 = i;
                if (i4 != 0) {
                    layoutParams.width = Math.min(measuredWidth, i4);
                }
                int measuredHeight = viewGroup.getMeasuredHeight();
                if (layoutParams2.height == -1) {
                    measuredHeight = ((ViewGroup) viewGroup.getParent()).getMeasuredHeight();
                    layoutParams.height = measuredHeight;
                }
                if (i2 != 0) {
                    if (layoutParams.height == -1 || layoutParams.height == XPopupUtils.m13078b(viewGroup.getContext()) + XPopupUtils.m13097a()) {
                        layoutParams2.height = Math.min(childAt.getMeasuredHeight(), i2);
                        childAt.setLayoutParams(layoutParams2);
                    } else {
                        layoutParams.height = Math.min(measuredHeight, i2);
                    }
                }
                viewGroup.setLayoutParams(layoutParams);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }

    /* renamed from: a */
    public static BitmapDrawable m13090a(Resources resources, int i, int i2) {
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
    public static StateListDrawable m13089a(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842908}, drawable2);
        stateListDrawable.addState(new int[0], drawable);
        return stateListDrawable;
    }

    /* renamed from: a */
    public static boolean m13096a(float f, float f2, Rect rect) {
        return f >= ((float) rect.left) && f <= ((float) rect.right) && f2 >= ((float) rect.top) && f2 <= ((float) rect.bottom);
    }

    /* renamed from: a */
    public static boolean m13094a(Activity activity) {
        return m13079b(activity) > 0;
    }

    /* renamed from: b */
    public static int m13079b(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int abs = Math.abs(decorView.getBottom() - rect.bottom);
        if (abs > m13080b()) {
            return abs - f27821a;
        }
        f27821a = abs;
        return 0;
    }

    /* renamed from: a */
    public static void m13095a(int i, BasePopupView basePopupView) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (basePopupView.f27851k.f27982p.booleanValue() && !(basePopupView instanceof PositionPopupView)) {
            ArrayList arrayList = new ArrayList();
            m13081a(arrayList, basePopupView);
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
            int b = m13078b(basePopupView.getContext());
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
                if ((!z && (width != m13093a(basePopupView.getContext()) || height != m13078b(basePopupView.getContext()) + m13097a())) || i2 + i >= b) {
                    if (z) {
                        int i6 = (i2 + i) - b;
                        i = (editText == null || i6 <= 0) ? 0 : i6;
                    } else if (basePopupView instanceof CenterPopupView) {
                        int a = i - (((b - height) + m13097a()) / 2);
                        if (editText != null && (i5 = i3 - a) < 0) {
                            a += i5 - m13097a();
                        }
                        i = Math.max(0, a);
                    } else if (!(basePopupView instanceof BottomPopupView)) {
                        if (m13077b(basePopupView) || (basePopupView instanceof DrawerPopupView)) {
                            int i7 = (i2 + i) - b;
                            if (editText != null && i7 > 0) {
                                i = i7;
                            }
                        } else if (m13075c(basePopupView)) {
                            int i8 = (i2 + i) - b;
                            if (editText == null || i8 <= 0) {
                                i8 = 0;
                            }
                            if (i8 != 0) {
                                basePopupView.getPopupImplView().animate().translationY(-i8).setDuration(200L).setInterpolator(new OvershootInterpolator(0.0f)).start();
                                return;
                            }
                            return;
                        }
                        i = 0;
                    } else if (editText != null && (i4 = i3 - i) < 0) {
                        i += i4 - m13097a();
                    }
                    if (i != 0 || basePopupView.getPopupContentView().getTranslationY() == 0.0f) {
                        basePopupView.getPopupContentView().animate().translationY(-i).setDuration(200L).setInterpolator(new OvershootInterpolator(0.0f)).start();
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private static boolean m13077b(BasePopupView basePopupView) {
        return (basePopupView instanceof PartShadowPopupView) && ((PartShadowPopupView) basePopupView).f27831d;
    }

    /* renamed from: c */
    private static boolean m13075c(BasePopupView basePopupView) {
        return (basePopupView instanceof PartShadowPopupView) && !((PartShadowPopupView) basePopupView).f27831d;
    }

    /* renamed from: a */
    public static void m13084a(BasePopupView basePopupView) {
        if (!(basePopupView instanceof PositionPopupView)) {
            boolean z = basePopupView instanceof PartShadowPopupView;
            if (!z && (basePopupView instanceof AttachPopupView)) {
                return;
            }
            if (!z || m13077b(basePopupView)) {
                basePopupView.getPopupContentView().animate().translationY(0.0f).setInterpolator(new OvershootInterpolator(0.0f)).setDuration(200L).start();
            } else {
                basePopupView.getPopupImplView().animate().translationY(0.0f).setInterpolator(new OvershootInterpolator(0.0f)).setDuration(200L).start();
            }
        }
    }

    /* renamed from: c */
    public static boolean m13076c(Context context) {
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

    /* renamed from: a */
    public static void m13081a(ArrayList<EditText> arrayList, ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof EditText) && childAt.getVisibility() == 0) {
                arrayList.add((EditText) childAt);
            } else if (childAt instanceof ViewGroup) {
                m13081a(arrayList, (ViewGroup) childAt);
            }
        }
    }

    /* renamed from: a */
    public static void m13091a(Context context, XPopupImageLoader kVar, Object obj) {
        new Handler(Looper.getMainLooper());
        Executors.newSingleThreadExecutor();
        f27822b = context;
    }

    /* renamed from: a */
    private static String m13083a(ImageType imageType) {
        switch (imageType) {
            case GIF:
                return "gif";
            case PNG:
            case PNG_A:
                return "png";
            case WEBP:
            case WEBP_A:
                return "webp";
            case JPEG:
                return "jpeg";
            default:
                return "jpeg";
        }
    }

    /* renamed from: a */
    private static boolean m13082a(File file, InputStream inputStream) {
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
}
