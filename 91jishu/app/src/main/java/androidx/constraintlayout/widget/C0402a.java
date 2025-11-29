package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.C0316a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: androidx.constraintlayout.widget.a */
/* loaded from: classes.dex */
public class C0402a {

    /* renamed from: a */
    String f1999a;

    /* renamed from: b */
    private EnumC0404b f2000b;

    /* renamed from: c */
    private int f2001c;

    /* renamed from: d */
    private float f2002d;

    /* renamed from: e */
    private String f2003e;

    /* renamed from: f */
    boolean f2004f;

    /* renamed from: g */
    private int f2005g;

    /* renamed from: androidx.constraintlayout.widget.a$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0403a {

        /* renamed from: a */
        static final /* synthetic */ int[] f2006a;

        static {
            int[] iArr = new int[EnumC0404b.values().length];
            f2006a = iArr;
            try {
                iArr[EnumC0404b.COLOR_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2006a[EnumC0404b.COLOR_DRAWABLE_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2006a[EnumC0404b.INT_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2006a[EnumC0404b.FLOAT_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2006a[EnumC0404b.STRING_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2006a[EnumC0404b.BOOLEAN_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2006a[EnumC0404b.DIMENSION_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: androidx.constraintlayout.widget.a$b */
    /* loaded from: classes.dex */
    public enum EnumC0404b {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE
    }

    public C0402a(C0402a c0402a, Object obj) {
        this.f1999a = c0402a.f1999a;
        this.f2000b = c0402a.f2000b;
        m24889j(obj);
    }

    public C0402a(String str, EnumC0404b enumC0404b, Object obj) {
        this.f1999a = str;
        this.f2000b = enumC0404b;
        m24889j(obj);
    }

    /* renamed from: a */
    private static int m24898a(int i) {
        int i2 = (i & (~(i >> 31))) - 255;
        return (i2 & (i2 >> 31)) + 255;
    }

    /* renamed from: b */
    public static HashMap<String, C0402a> m24897b(HashMap<String, C0402a> hashMap, View view) {
        HashMap<String, C0402a> hashMap2 = new HashMap<>();
        Class<?> cls = view.getClass();
        for (String str : hashMap.keySet()) {
            C0402a c0402a = hashMap.get(str);
            try {
                hashMap2.put(str, str.equals("BackgroundColor") ? new C0402a(c0402a, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())) : new C0402a(c0402a, cls.getMethod("getMap" + str, new Class[0]).invoke(view, new Object[0])));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
        }
        return hashMap2;
    }

    /* renamed from: g */
    public static void m24892g(Context context, XmlPullParser xmlPullParser, HashMap<String, C0402a> hashMap) {
        EnumC0404b enumC0404b;
        Object string;
        int integer;
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0416f.f2395d3);
        int indexCount = obtainStyledAttributes.getIndexCount();
        String str = null;
        Object obj = null;
        EnumC0404b enumC0404b2 = null;
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == C0416f.f2405e3) {
                str = obtainStyledAttributes.getString(index);
                if (str != null && str.length() > 0) {
                    str = Character.toUpperCase(str.charAt(0)) + str.substring(1);
                }
            } else if (index == C0416f.f2415f3) {
                obj = Boolean.valueOf(obtainStyledAttributes.getBoolean(index, false));
                enumC0404b2 = EnumC0404b.BOOLEAN_TYPE;
            } else {
                if (index == C0416f.f2435h3) {
                    enumC0404b = EnumC0404b.COLOR_TYPE;
                } else if (index == C0416f.f2425g3) {
                    enumC0404b = EnumC0404b.COLOR_DRAWABLE_TYPE;
                } else {
                    if (index == C0416f.f2475l3) {
                        enumC0404b = EnumC0404b.DIMENSION_TYPE;
                        f = TypedValue.applyDimension(1, obtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics());
                    } else if (index == C0416f.f2445i3) {
                        enumC0404b = EnumC0404b.DIMENSION_TYPE;
                        f = obtainStyledAttributes.getDimension(index, 0.0f);
                    } else if (index == C0416f.f2455j3) {
                        enumC0404b = EnumC0404b.FLOAT_TYPE;
                        f = obtainStyledAttributes.getFloat(index, Float.NaN);
                    } else if (index == C0416f.f2465k3) {
                        enumC0404b = EnumC0404b.INT_TYPE;
                        integer = obtainStyledAttributes.getInteger(index, -1);
                        string = Integer.valueOf(integer);
                        Object obj2 = string;
                        enumC0404b2 = enumC0404b;
                        obj = obj2;
                    } else if (index == C0416f.f2485m3) {
                        enumC0404b = EnumC0404b.STRING_TYPE;
                        string = obtainStyledAttributes.getString(index);
                        Object obj22 = string;
                        enumC0404b2 = enumC0404b;
                        obj = obj22;
                    }
                    string = Float.valueOf(f);
                    Object obj222 = string;
                    enumC0404b2 = enumC0404b;
                    obj = obj222;
                }
                integer = obtainStyledAttributes.getColor(index, 0);
                string = Integer.valueOf(integer);
                Object obj2222 = string;
                enumC0404b2 = enumC0404b;
                obj = obj2222;
            }
        }
        if (str != null && obj != null) {
            hashMap.put(str, new C0402a(str, enumC0404b2, obj));
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: h */
    public static void m24891h(View view, HashMap<String, C0402a> hashMap) {
        Class<?> cls = view.getClass();
        for (String str : hashMap.keySet()) {
            C0402a c0402a = hashMap.get(str);
            String str2 = "set" + str;
            try {
                switch (C0403a.f2006a[c0402a.f2000b.ordinal()]) {
                    case 1:
                        cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(c0402a.f2005g));
                        break;
                    case 2:
                        Method method = cls.getMethod(str2, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(c0402a.f2005g);
                        method.invoke(view, colorDrawable);
                        break;
                    case 3:
                        cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(c0402a.f2001c));
                        break;
                    case 4:
                        cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(c0402a.f2002d));
                        break;
                    case 5:
                        cls.getMethod(str2, CharSequence.class).invoke(view, c0402a.f2003e);
                        break;
                    case 6:
                        cls.getMethod(str2, Boolean.TYPE).invoke(view, Boolean.valueOf(c0402a.f2004f));
                        break;
                    case 7:
                        cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(c0402a.f2002d));
                        break;
                }
            } catch (IllegalAccessException e) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                Log.e("TransitionLayout", e2.getMessage());
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                StringBuilder sb = new StringBuilder();
                sb.append(cls.getName());
                sb.append(" must have a method ");
                sb.append(str2);
                Log.e("TransitionLayout", sb.toString());
            } catch (InvocationTargetException e3) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e3.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public EnumC0404b m24896c() {
        return this.f2000b;
    }

    /* renamed from: d */
    public float m24895d() {
        switch (C0403a.f2006a[this.f2000b.ordinal()]) {
            case 1:
            case 2:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 3:
                return this.f2001c;
            case 4:
                return this.f2002d;
            case 5:
                throw new RuntimeException("Cannot interpolate String");
            case 6:
                return this.f2004f ? 1.0f : 0.0f;
            case 7:
                return this.f2002d;
            default:
                return Float.NaN;
        }
    }

    /* renamed from: e */
    public void m24894e(float[] fArr) {
        switch (C0403a.f2006a[this.f2000b.ordinal()]) {
            case 1:
            case 2:
                int i = this.f2005g;
                float pow = (float) Math.pow(((i >> 16) & 255) / 255.0f, 2.2d);
                float pow2 = (float) Math.pow(((i >> 8) & 255) / 255.0f, 2.2d);
                fArr[0] = pow;
                fArr[1] = pow2;
                fArr[2] = (float) Math.pow((i & 255) / 255.0f, 2.2d);
                fArr[3] = ((i >> 24) & 255) / 255.0f;
                return;
            case 3:
                fArr[0] = this.f2001c;
                return;
            case 4:
                fArr[0] = this.f2002d;
                return;
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                fArr[0] = this.f2004f ? 1.0f : 0.0f;
                return;
            case 7:
                fArr[0] = this.f2002d;
                return;
            default:
                return;
        }
    }

    /* renamed from: f */
    public int m24893f() {
        int i = C0403a.f2006a[this.f2000b.ordinal()];
        return (i == 1 || i == 2) ? 4 : 1;
    }

    /* renamed from: i */
    public void m24890i(View view, float[] fArr) {
        Class<?> cls = view.getClass();
        String str = "set" + this.f1999a;
        try {
            boolean z = true;
            switch (C0403a.f2006a[this.f2000b.ordinal()]) {
                case 1:
                    cls.getMethod(str, Integer.TYPE).invoke(view, Integer.valueOf((m24898a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (m24898a((int) (fArr[3] * 255.0f)) << 24) | (m24898a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | m24898a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 2:
                    Method method = cls.getMethod(str, Drawable.class);
                    int m24898a = m24898a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f));
                    int m24898a2 = m24898a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor((m24898a << 16) | (m24898a((int) (fArr[3] * 255.0f)) << 24) | (m24898a2 << 8) | m24898a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f)));
                    method.invoke(view, colorDrawable);
                    return;
                case 3:
                    cls.getMethod(str, Integer.TYPE).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 4:
                    cls.getMethod(str, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 5:
                    throw new RuntimeException("unable to interpolate strings " + this.f1999a);
                case 6:
                    Method method2 = cls.getMethod(str, Boolean.TYPE);
                    Object[] objArr = new Object[1];
                    if (fArr[0] <= 0.5f) {
                        z = false;
                    }
                    objArr[0] = Boolean.valueOf(z);
                    method2.invoke(view, objArr);
                    return;
                case 7:
                    cls.getMethod(str, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e) {
            Log.e("TransitionLayout", "cannot access method " + str + "on View \"" + C0316a.m25281c(view) + "\"");
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            Log.e("TransitionLayout", "no method " + str + "on View \"" + C0316a.m25281c(view) + "\"");
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }

    /* renamed from: j */
    public void m24889j(Object obj) {
        switch (C0403a.f2006a[this.f2000b.ordinal()]) {
            case 1:
            case 2:
                this.f2005g = ((Integer) obj).intValue();
                return;
            case 3:
                this.f2001c = ((Integer) obj).intValue();
                return;
            case 4:
            case 7:
                this.f2002d = ((Float) obj).floatValue();
                return;
            case 5:
                this.f2003e = (String) obj;
                return;
            case 6:
                this.f2004f = ((Boolean) obj).booleanValue();
                return;
            default:
                return;
        }
    }
}
