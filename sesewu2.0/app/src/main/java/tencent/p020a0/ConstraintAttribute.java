package tencent.p020a0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import tencent.p581s.C5249a;
import tencent.p583s1.outline;

/* renamed from: tencent.a0.a */
/* loaded from: classes.dex */
public class ConstraintAttribute {

    /* renamed from: a */
    public String f5124a;

    /* renamed from: b */
    public EnumC0811a f5125b;

    /* renamed from: c */
    public int f5126c;

    /* renamed from: d */
    public float f5127d;

    /* renamed from: e */
    public String f5128e;

    /* renamed from: f */
    public boolean f5129f;

    /* renamed from: g */
    public int f5130g;

    /* compiled from: ConstraintAttribute.java */
    /* renamed from: tencent.a0.a$a */
    /* loaded from: classes.dex */
    public enum EnumC0811a {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE
    }

    public ConstraintAttribute(String str, EnumC0811a aVar, Object obj) {
        this.f5124a = str;
        this.f5125b = aVar;
        m9952h(obj);
    }

    /* renamed from: a */
    public static int m9959a(int i) {
        int i2 = (i & (~(i >> 31))) - 255;
        return (i2 & (i2 >> 31)) + NeuQuant.maxnetpos;
    }

    /* renamed from: e */
    public static void m9955e(Context context, XmlPullParser xmlPullParser, HashMap<String, ConstraintAttribute> hashMap) {
        Object obj;
        EnumC0811a aVar;
        EnumC0811a aVar2 = EnumC0811a.DIMENSION_TYPE;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0820f.f5259e);
        int indexCount = obtainStyledAttributes.getIndexCount();
        String str = null;
        Object obj2 = null;
        EnumC0811a aVar3 = null;
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 0) {
                str = obtainStyledAttributes.getString(index);
                if (str != null && str.length() > 0) {
                    str = Character.toUpperCase(str.charAt(0)) + str.substring(1);
                }
            } else if (index == 1) {
                obj2 = Boolean.valueOf(obtainStyledAttributes.getBoolean(index, false));
                aVar3 = EnumC0811a.BOOLEAN_TYPE;
            } else {
                if (index == 3) {
                    aVar = EnumC0811a.COLOR_TYPE;
                    obj = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                } else if (index == 2) {
                    aVar = EnumC0811a.COLOR_DRAWABLE_TYPE;
                    obj = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                } else {
                    if (index == 7) {
                        obj2 = Float.valueOf(TypedValue.applyDimension(1, obtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                    } else if (index == 4) {
                        obj2 = Float.valueOf(obtainStyledAttributes.getDimension(index, 0.0f));
                    } else if (index == 5) {
                        aVar = EnumC0811a.FLOAT_TYPE;
                        obj = Float.valueOf(obtainStyledAttributes.getFloat(index, Float.NaN));
                    } else if (index == 6) {
                        aVar = EnumC0811a.INT_TYPE;
                        obj = Integer.valueOf(obtainStyledAttributes.getInteger(index, -1));
                    } else if (index == 8) {
                        aVar = EnumC0811a.STRING_TYPE;
                        obj = obtainStyledAttributes.getString(index);
                    }
                    aVar3 = aVar2;
                }
                obj2 = obj;
                aVar3 = aVar;
            }
        }
        if (!(str == null || obj2 == null)) {
            hashMap.put(str, new ConstraintAttribute(str, aVar3, obj2));
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: f */
    public static void m9954f(View view, HashMap<String, ConstraintAttribute> hashMap) {
        Class<?> cls = view.getClass();
        for (String str : hashMap.keySet()) {
            ConstraintAttribute aVar = hashMap.get(str);
            String D = outline.m3662D("set", str);
            try {
                switch (aVar.f5125b.ordinal()) {
                    case 0:
                        cls.getMethod(D, Integer.TYPE).invoke(view, Integer.valueOf(aVar.f5126c));
                        break;
                    case 1:
                        cls.getMethod(D, Float.TYPE).invoke(view, Float.valueOf(aVar.f5127d));
                        break;
                    case 2:
                        cls.getMethod(D, Integer.TYPE).invoke(view, Integer.valueOf(aVar.f5130g));
                        break;
                    case 3:
                        Method method = cls.getMethod(D, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(aVar.f5130g);
                        method.invoke(view, colorDrawable);
                        break;
                    case 4:
                        cls.getMethod(D, CharSequence.class).invoke(view, aVar.f5128e);
                        break;
                    case 5:
                        cls.getMethod(D, Boolean.TYPE).invoke(view, Boolean.valueOf(aVar.f5129f));
                        break;
                    case 6:
                        cls.getMethod(D, Float.TYPE).invoke(view, Float.valueOf(aVar.f5127d));
                        break;
                }
            } catch (IllegalAccessException e) {
                StringBuilder W = outline.m3643W(" Custom Attribute \"", str, "\" not found on ");
                W.append(cls.getName());
                Log.e("TransitionLayout", W.toString());
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                Log.e("TransitionLayout", e2.getMessage());
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                StringBuilder sb = new StringBuilder();
                sb.append(cls.getName());
                sb.append(" must have a method ");
                sb.append(D);
                Log.e("TransitionLayout", sb.toString());
            } catch (InvocationTargetException e3) {
                StringBuilder W2 = outline.m3643W(" Custom Attribute \"", str, "\" not found on ");
                W2.append(cls.getName());
                Log.e("TransitionLayout", W2.toString());
                e3.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public float m9958b() {
        switch (this.f5125b.ordinal()) {
            case 0:
                return this.f5126c;
            case 1:
                return this.f5127d;
            case 2:
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
                throw new RuntimeException("Cannot interpolate String");
            case 5:
                return this.f5129f ? 0.0f : 1.0f;
            case 6:
                return this.f5127d;
            default:
                return Float.NaN;
        }
    }

    /* renamed from: c */
    public void m9957c(float[] fArr) {
        switch (this.f5125b.ordinal()) {
            case 0:
                fArr[0] = this.f5126c;
                return;
            case 1:
                fArr[0] = this.f5127d;
                return;
            case 2:
            case 3:
                int i = this.f5130g;
                int i2 = (i >> 24) & NeuQuant.maxnetpos;
                int i3 = (i >> 16) & NeuQuant.maxnetpos;
                int i4 = (i >> 8) & NeuQuant.maxnetpos;
                int i5 = i & NeuQuant.maxnetpos;
                float pow = (float) Math.pow(i3 / 255.0f, 2.2d);
                float pow2 = (float) Math.pow(i4 / 255.0f, 2.2d);
                fArr[0] = pow;
                fArr[1] = pow2;
                fArr[2] = (float) Math.pow(i5 / 255.0f, 2.2d);
                fArr[3] = i2 / 255.0f;
                return;
            case 4:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 5:
                fArr[0] = this.f5129f ? 0.0f : 1.0f;
                return;
            case 6:
                fArr[0] = this.f5127d;
                return;
            default:
                return;
        }
    }

    /* renamed from: d */
    public int m9956d() {
        int ordinal = this.f5125b.ordinal();
        return (ordinal == 2 || ordinal == 3) ? 4 : 1;
    }

    /* renamed from: g */
    public void m9953g(View view, float[] fArr) {
        Class<?> cls = view.getClass();
        StringBuilder T = outline.m3646T("set");
        T.append(this.f5124a);
        String sb = T.toString();
        try {
            boolean z = true;
            switch (this.f5125b.ordinal()) {
                case 0:
                    cls.getMethod(sb, Integer.TYPE).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 1:
                    cls.getMethod(sb, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 2:
                    cls.getMethod(sb, Integer.TYPE).invoke(view, Integer.valueOf((m9959a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (m9959a((int) (fArr[3] * 255.0f)) << 24) | (m9959a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | m9959a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 3:
                    Method method = cls.getMethod(sb, Drawable.class);
                    int a = m9959a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f));
                    int a2 = m9959a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor((a << 16) | (m9959a((int) (fArr[3] * 255.0f)) << 24) | (a2 << 8) | m9959a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f)));
                    method.invoke(view, colorDrawable);
                    return;
                case 4:
                    throw new RuntimeException("unable to interpolate strings " + this.f5124a);
                case 5:
                    Method method2 = cls.getMethod(sb, Boolean.TYPE);
                    Object[] objArr = new Object[1];
                    if (fArr[0] <= 0.5f) {
                        z = false;
                    }
                    objArr[0] = Boolean.valueOf(z);
                    method2.invoke(view, objArr);
                    return;
                case 6:
                    cls.getMethod(sb, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e) {
            StringBuilder W = outline.m3643W("cannot access method ", sb, "on View \"");
            W.append(C5249a.m3671d(view));
            W.append("\"");
            Log.e("TransitionLayout", W.toString());
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            StringBuilder W2 = outline.m3643W("no method ", sb, "on View \"");
            W2.append(C5249a.m3671d(view));
            W2.append("\"");
            Log.e("TransitionLayout", W2.toString());
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }

    /* renamed from: h */
    public void m9952h(Object obj) {
        switch (this.f5125b.ordinal()) {
            case 0:
                this.f5126c = ((Integer) obj).intValue();
                return;
            case 1:
                this.f5127d = ((Float) obj).floatValue();
                return;
            case 2:
            case 3:
                this.f5130g = ((Integer) obj).intValue();
                return;
            case 4:
                this.f5128e = (String) obj;
                return;
            case 5:
                this.f5129f = ((Boolean) obj).booleanValue();
                return;
            case 6:
                this.f5127d = ((Float) obj).floatValue();
                return;
            default:
                return;
        }
    }

    public ConstraintAttribute(ConstraintAttribute aVar, Object obj) {
        this.f5124a = aVar.f5124a;
        this.f5125b = aVar.f5125b;
        m9952h(obj);
    }
}
