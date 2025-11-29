package j.a.i;

import android.graphics.drawable.Drawable;
import java.lang.reflect.Method;

/* compiled from: SkinCompatVersionUtils.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f12854a = "SkinCompatUtils";

    /* renamed from: b  reason: collision with root package name */
    private static Class<?> f12855b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f12856c;

    /* renamed from: d  reason: collision with root package name */
    private static Method f12857d;

    /* renamed from: e  reason: collision with root package name */
    private static Class<?> f12858e;

    /* renamed from: f  reason: collision with root package name */
    private static Method f12859f;

    /* renamed from: g  reason: collision with root package name */
    private static Method f12860g;

    static {
        try {
            f12858e = Class.forName("android.support.v4.graphics.drawable.f");
        } catch (ClassNotFoundException unused) {
            if (f.DEBUG) {
                f.a(f12854a, "hasWrappedDrawable = false");
            }
        }
        try {
            f12855b = Class.forName("android.support.v4.graphics.drawable.DrawableWrapper");
        } catch (ClassNotFoundException unused2) {
            if (f.DEBUG) {
                f.a(f12854a, "hasDrawableWrapper = false");
            }
        }
    }

    public static boolean a() {
        return f12855b != null;
    }

    public static boolean b() {
        return f12858e != null;
    }

    public static boolean c(Drawable drawable) {
        Class<?> cls = f12855b;
        return cls != null && cls.isAssignableFrom(drawable.getClass());
    }

    public static boolean d(Drawable drawable) {
        Class<?> cls = f12858e;
        return cls != null && cls.isAssignableFrom(drawable.getClass());
    }

    public static Drawable a(Drawable drawable) {
        Class<?> cls = f12855b;
        if (cls != null) {
            if (f12856c == null) {
                try {
                    f12856c = cls.getDeclaredMethod("getWrappedDrawable", new Class[0]);
                    f12856c.setAccessible(true);
                } catch (Exception unused) {
                    if (f.DEBUG) {
                        f.a(f12854a, "getV4DrawableWrapperWrappedDrawable No Such Method");
                    }
                }
            }
            Method method = f12856c;
            if (method != null) {
                try {
                    return (Drawable) method.invoke(drawable, new Object[0]);
                } catch (Exception e2) {
                    if (f.DEBUG) {
                        f.a(f12854a, "getV4DrawableWrapperWrappedDrawable invoke error: " + e2);
                    }
                }
            }
        }
        return drawable;
    }

    public static Drawable b(Drawable drawable) {
        Class<?> cls = f12858e;
        if (cls != null) {
            if (f12859f == null) {
                try {
                    f12859f = cls.getDeclaredMethod("getWrappedDrawable", new Class[0]);
                    f12859f.setAccessible(true);
                } catch (Exception unused) {
                    if (f.DEBUG) {
                        f.a(f12854a, "getV4WrappedDrawableWrappedDrawable No Such Method");
                    }
                }
            }
            Method method = f12859f;
            if (method != null) {
                try {
                    return (Drawable) method.invoke(drawable, new Object[0]);
                } catch (Exception e2) {
                    if (f.DEBUG) {
                        f.a(f12854a, "getV4WrappedDrawableWrappedDrawable invoke error: " + e2);
                    }
                }
            }
        }
        return drawable;
    }

    public static void a(Drawable drawable, Drawable drawable2) {
        Class<?> cls = f12855b;
        if (cls != null) {
            if (f12857d == null) {
                try {
                    f12857d = cls.getDeclaredMethod("setWrappedDrawable", Drawable.class);
                    f12857d.setAccessible(true);
                } catch (Exception unused) {
                    if (f.DEBUG) {
                        f.a(f12854a, "setV4DrawableWrapperWrappedDrawable No Such Method");
                    }
                }
            }
            Method method = f12857d;
            if (method != null) {
                try {
                    method.invoke(drawable, drawable2);
                } catch (Exception e2) {
                    if (f.DEBUG) {
                        f.a(f12854a, "setV4DrawableWrapperWrappedDrawable invoke error: " + e2);
                    }
                }
            }
        }
    }

    public static void b(Drawable drawable, Drawable drawable2) {
        Class<?> cls = f12858e;
        if (cls != null) {
            if (f12860g == null) {
                try {
                    f12860g = cls.getDeclaredMethod("setWrappedDrawable", Drawable.class);
                    f12860g.setAccessible(true);
                } catch (Exception unused) {
                    if (f.DEBUG) {
                        f.a(f12854a, "setV4WrappedDrawableWrappedDrawable No Such Method");
                    }
                }
            }
            Method method = f12860g;
            if (method != null) {
                try {
                    method.invoke(drawable, drawable2);
                } catch (Exception e2) {
                    if (f.DEBUG) {
                        f.a(f12854a, "setV4WrappedDrawableWrappedDrawable invoke error: " + e2);
                    }
                }
            }
        }
    }
}
