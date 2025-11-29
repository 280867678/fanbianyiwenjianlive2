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
import androidx.core.content.p005d.C0469c;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p028g.p029d.C1022d;
import p006b.p028g.p037k.C1081h;

/* renamed from: androidx.core.content.d.f */
/* loaded from: classes.dex */
public final class C0477f {

    /* renamed from: androidx.core.content.d.f$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0478a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.core.content.d.f$a$a */
        /* loaded from: classes.dex */
        public class RunnableC0479a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ Typeface f2804a;

            RunnableC0479a(Typeface typeface) {
                this.f2804a = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC0478a.this.mo16625d(this.f2804a);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.core.content.d.f$a$b */
        /* loaded from: classes.dex */
        public class RunnableC0480b implements Runnable {

            /* renamed from: a */
            final /* synthetic */ int f2806a;

            RunnableC0480b(int i) {
                this.f2806a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC0478a.this.mo16626c(this.f2806a);
            }
        }

        /* renamed from: a */
        public final void m24587a(int i, Handler handler) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new RunnableC0480b(i));
        }

        /* renamed from: b */
        public final void m24586b(Typeface typeface, Handler handler) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new RunnableC0479a(typeface));
        }

        /* renamed from: c */
        public abstract void mo16626c(int i);

        /* renamed from: d */
        public abstract void mo16625d(Typeface typeface);
    }

    /* renamed from: androidx.core.content.d.f$b */
    /* loaded from: classes.dex */
    public static final class C0481b {

        /* renamed from: androidx.core.content.d.f$b$a */
        /* loaded from: classes.dex */
        static class C0482a {

            /* renamed from: a */
            private static final Object f2808a = new Object();

            /* renamed from: b */
            private static Method f2809b;

            /* renamed from: c */
            private static boolean f2810c;

            /* renamed from: a */
            static void m24584a(Resources.Theme theme) {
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
        static class C0483b {
            /* renamed from: a */
            static void m24583a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        /* renamed from: a */
        public static void m24585a(Resources.Theme theme) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                C0483b.m24583a(theme);
            } else if (i < 23) {
            } else {
                C0482a.m24584a(theme);
            }
        }
    }

    /* renamed from: a */
    public static Drawable m24593a(Resources resources, int i, Resources.Theme theme) {
        return Build.VERSION.SDK_INT >= 21 ? resources.getDrawable(i, theme) : resources.getDrawable(i);
    }

    /* renamed from: b */
    public static Typeface m24592b(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return m24589e(context, i, new TypedValue(), 0, null, null, false);
    }

    /* renamed from: c */
    public static Typeface m24591c(Context context, int i, TypedValue typedValue, int i2, AbstractC0478a abstractC0478a) {
        if (context.isRestricted()) {
            return null;
        }
        return m24589e(context, i, typedValue, i2, abstractC0478a, null, true);
    }

    /* renamed from: d */
    public static void m24590d(Context context, int i, AbstractC0478a abstractC0478a, Handler handler) {
        C1081h.m21851c(abstractC0478a);
        if (context.isRestricted()) {
            abstractC0478a.m24587a(-4, handler);
        } else {
            m24589e(context, i, new TypedValue(), 0, abstractC0478a, handler, false);
        }
    }

    /* renamed from: e */
    private static Typeface m24589e(Context context, int i, TypedValue typedValue, int i2, AbstractC0478a abstractC0478a, Handler handler, boolean z) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface m24588f = m24588f(context, resources, typedValue, i, i2, abstractC0478a, handler, z);
        if (m24588f == null && abstractC0478a == null) {
            throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
        }
        return m24588f;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0096  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Typeface m24588f(Context context, Resources resources, TypedValue typedValue, int i, int i2, AbstractC0478a abstractC0478a, Handler handler, boolean z) {
        StringBuilder sb;
        String str;
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String charSequence2 = charSequence.toString();
        if (!charSequence2.startsWith("res/")) {
            if (abstractC0478a != null) {
                abstractC0478a.m24587a(-3, handler);
            }
            return null;
        }
        Typeface m21998f = C1022d.m21998f(resources, i, i2);
        if (m21998f != null) {
            if (abstractC0478a != null) {
                abstractC0478a.m24586b(m21998f, handler);
            }
            return m21998f;
        }
        try {
            if (!charSequence2.toLowerCase().endsWith(".xml")) {
                Typeface m22000d = C1022d.m22000d(context, resources, i, charSequence2, i2);
                if (abstractC0478a != null) {
                    if (m22000d != null) {
                        abstractC0478a.m24586b(m22000d, handler);
                    } else {
                        abstractC0478a.m24587a(-3, handler);
                    }
                }
                return m22000d;
            }
            C0469c.AbstractC0470a m24617b = C0469c.m24617b(resources.getXml(i), resources);
            if (m24617b != null) {
                return C1022d.m22001c(context, m24617b, resources, i, i2, abstractC0478a, handler, z);
            }
            Log.e("ResourcesCompat", "Failed to find font-family tag");
            if (abstractC0478a != null) {
                abstractC0478a.m24587a(-3, handler);
            }
            return null;
        } catch (IOException e) {
            e = e;
            sb = new StringBuilder();
            str = "Failed to read xml resource ";
            sb.append(str);
            sb.append(charSequence2);
            Log.e("ResourcesCompat", sb.toString(), e);
            if (abstractC0478a != null) {
                abstractC0478a.m24587a(-3, handler);
            }
            return null;
        } catch (XmlPullParserException e2) {
            e = e2;
            sb = new StringBuilder();
            str = "Failed to parse xml resource ";
            sb.append(str);
            sb.append(charSequence2);
            Log.e("ResourcesCompat", sb.toString(), e);
            if (abstractC0478a != null) {
            }
            return null;
        }
    }
}
