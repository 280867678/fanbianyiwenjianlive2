package androidx.core.content.p005d;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import androidx.core.content.p005d.C0458c;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p028g.p029d.C1004d;
import p006b.p028g.p037k.C1063h;

/* renamed from: androidx.core.content.d.f */
/* loaded from: classes.dex */
public final class C0466f {

    /* renamed from: androidx.core.content.d.f$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0467a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.core.content.d.f$a$a */
        /* loaded from: classes.dex */
        public class RunnableC0468a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ Typeface f2804a;

            RunnableC0468a(Typeface typeface) {
                this.f2804a = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC0467a.this.mo1814d(this.f2804a);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.core.content.d.f$a$b */
        /* loaded from: classes.dex */
        public class RunnableC0469b implements Runnable {

            /* renamed from: a */
            final /* synthetic */ int f2806a;

            RunnableC0469b(int i) {
                this.f2806a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC0467a.this.mo1813c(this.f2806a);
            }
        }

        /* renamed from: a */
        public final void mo2696a(int i, Handler handler) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new RunnableC0469b(i));
        }

        /* renamed from: b */
        public final void mo2697b(Typeface typeface, Handler handler) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new RunnableC0468a(typeface));
        }

        /* renamed from: c */
        public abstract void mo1813c(int i);

        /* renamed from: d */
        public abstract void mo1814d(Typeface typeface);
    }

    /* renamed from: androidx.core.content.d.f$b */
    /* loaded from: classes.dex */
    public static final class C0470b {

        /* renamed from: androidx.core.content.d.f$b$a */
        /* loaded from: classes.dex */
        static class C0471a {

            /* renamed from: a */
            private static final Object f2808a = new Object();

            /* renamed from: b */
            private static Method f2809b;

            /* renamed from: c */
            private static boolean f2810c;

            /* renamed from: a */
            static void m2531a(Resources.Theme theme) {
                synchronized (f2808a) {
                    if (!f2810c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                            f2809b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e);
                        }
                        f2810c = true;
                    }
                    Method method = f2809b;
                    if (method != null) {
                        try {
                            method.invoke(theme, new Object[0]);
                        } catch (IllegalAccessException | InvocationTargetException e2) {
                            Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e2);
                            f2809b = null;
                        }
                    }
                }
            }
        }

        /* renamed from: androidx.core.content.d.f$b$b */
        /* loaded from: classes.dex */
        static class C0472b {
            /* renamed from: a */
            static void m2532a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        /* renamed from: a */
        public static void m2530a(Resources.Theme theme) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                C0472b.m2532a(theme);
            } else if (i < 23) {
            } else {
                C0471a.m2531a(theme);
            }
        }
    }

    /* renamed from: a */
    public static Drawable m2520a(Resources resources, int i, Resources.Theme theme) {
        return Build.VERSION.SDK_INT >= 21 ? resources.getDrawable(i, theme) : resources.getDrawable(i);
    }

    /* renamed from: b */
    public static Typeface m2521b(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return m2524e(context, i, new TypedValue(), 0, null, null, false);
    }

    /* renamed from: c */
    public static Typeface m2522c(Context context, int i, TypedValue typedValue, int i2, AbstractC0467a abstractC0467a) {
        if (context.isRestricted()) {
            return null;
        }
        return m2524e(context, i, typedValue, i2, abstractC0467a, null, true);
    }

    /* renamed from: d */
    public static void m2523d(Context context, int i, AbstractC0467a abstractC0467a, Handler handler) {
        C1063h.m5965c(abstractC0467a);
        if (context.isRestricted()) {
            abstractC0467a.mo2696a(-4, handler);
        } else {
            m2524e(context, i, new TypedValue(), 0, abstractC0467a, handler, false);
        }
    }

    /* renamed from: e */
    private static Typeface m2524e(Context context, int i, TypedValue typedValue, int i2, AbstractC0467a abstractC0467a, Handler handler, boolean z) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface m2525f = m2525f(context, resources, typedValue, i, i2, abstractC0467a, handler, z);
        if (m2525f == null && abstractC0467a == null) {
            throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
        }
        return m2525f;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0096  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Typeface m2525f(Context context, Resources resources, TypedValue typedValue, int i, int i2, AbstractC0467a abstractC0467a, Handler handler, boolean z) {
        StringBuilder sb;
        String str;
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String charSequence2 = charSequence.toString();
        if (!charSequence2.startsWith("res/")) {
            if (abstractC0467a != null) {
                abstractC0467a.mo2696a(-3, handler);
            }
            return null;
        }
        Typeface m5787f = C1004d.m5787f(resources, i, i2);
        if (m5787f != null) {
            if (abstractC0467a != null) {
                abstractC0467a.mo2697b(m5787f, handler);
            }
            return m5787f;
        }
        try {
            if (!charSequence2.toLowerCase().endsWith(".xml")) {
                Typeface m5785d = C1004d.m5785d(context, resources, i, charSequence2, i2);
                if (abstractC0467a != null) {
                    if (m5785d != null) {
                        abstractC0467a.mo2697b(m5785d, handler);
                    } else {
                        abstractC0467a.mo2696a(-3, handler);
                    }
                }
                return m5785d;
            }
            C0458c.AbstractC0459a m2496b = C0458c.m2496b(resources.getXml(i), resources);
            if (m2496b != null) {
                return C1004d.m5784c(context, m2496b, resources, i, i2, abstractC0467a, handler, z);
            }
            Log.e("ResourcesCompat", "Failed to find font-family tag");
            if (abstractC0467a != null) {
                abstractC0467a.mo2696a(-3, handler);
            }
            return null;
        } catch (IOException e) {
            e = e;
            sb = new StringBuilder();
            str = "Failed to read xml resource ";
            sb.append(str);
            sb.append(charSequence2);
            Log.e("ResourcesCompat", sb.toString(), e);
            if (abstractC0467a != null) {
                abstractC0467a.mo2696a(-3, handler);
            }
            return null;
        } catch (XmlPullParserException e2) {
            e = e2;
            sb = new StringBuilder();
            str = "Failed to parse xml resource ";
            sb.append(str);
            sb.append(charSequence2);
            Log.e("ResourcesCompat", sb.toString(), e);
            if (abstractC0467a != null) {
            }
            return null;
        }
    }
}
