package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.core.view.ViewCompat;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class ConstraintAttribute {

    /* renamed from: c */
    private static final String f3441c = "TransitionLayout";

    /* renamed from: a */
    String f3442a;

    /* renamed from: b */
    boolean f3443b;

    /* renamed from: d */
    private AttributeType f3444d;

    /* renamed from: e */
    private int f3445e;

    /* renamed from: f */
    private float f3446f;

    /* renamed from: g */
    private String f3447g;

    /* renamed from: h */
    private int f3448h;

    /* loaded from: classes.dex */
    public enum AttributeType {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE
    }

    /* renamed from: c */
    private static int m40713c(int i) {
        int i2 = (i & (~(i >> 31))) - 255;
        return (i2 & (i2 >> 31)) + 255;
    }

    /* renamed from: a */
    public AttributeType m40728a() {
        return this.f3444d;
    }

    /* renamed from: a */
    public void m40727a(float f) {
        this.f3446f = f;
    }

    /* renamed from: a */
    public void m40726a(int i) {
        this.f3448h = i;
    }

    /* renamed from: b */
    public void m40716b(int i) {
        this.f3445e = i;
    }

    /* renamed from: a */
    public void m40720a(String str) {
        this.f3447g = str;
    }

    /* renamed from: b */
    public int m40717b() {
        switch (this.f3444d) {
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                return 4;
            default:
                return 1;
        }
    }

    /* renamed from: c */
    public float m40714c() {
        switch (this.f3444d) {
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case INT_TYPE:
                return this.f3445e;
            case FLOAT_TYPE:
                return this.f3446f;
            case STRING_TYPE:
                throw new RuntimeException("Cannot interpolate String");
            case BOOLEAN_TYPE:
                return this.f3443b ? 1.0f : 0.0f;
            case DIMENSION_TYPE:
                return this.f3446f;
            default:
                return Float.NaN;
        }
    }

    /* renamed from: a */
    public void m40718a(float[] fArr) {
        switch (this.f3444d) {
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                int i = this.f3448h;
                float pow = (float) Math.pow(((i >> 16) & 255) / 255.0f, 2.2d);
                float pow2 = (float) Math.pow(((i >> 8) & 255) / 255.0f, 2.2d);
                fArr[0] = pow;
                fArr[1] = pow2;
                fArr[2] = (float) Math.pow((i & 255) / 255.0f, 2.2d);
                fArr[3] = ((i >> 24) & 255) / 255.0f;
                return;
            case INT_TYPE:
                fArr[0] = this.f3445e;
                return;
            case FLOAT_TYPE:
                fArr[0] = this.f3446f;
                return;
            case STRING_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case BOOLEAN_TYPE:
                fArr[0] = this.f3443b ? 1.0f : 0.0f;
                return;
            case DIMENSION_TYPE:
                fArr[0] = this.f3446f;
                return;
            default:
                return;
        }
    }

    /* renamed from: b */
    public void m40715b(float[] fArr) {
        boolean z = false;
        switch (this.f3444d) {
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                this.f3448h = Color.HSVToColor(fArr);
                this.f3448h = (m40713c((int) (fArr[3] * 255.0f)) << 24) | (this.f3448h & ViewCompat.f5178r);
                return;
            case INT_TYPE:
                this.f3445e = (int) fArr[0];
                return;
            case FLOAT_TYPE:
                this.f3446f = fArr[0];
                return;
            case STRING_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case BOOLEAN_TYPE:
                if (fArr[0] > 0.5d) {
                    z = true;
                }
                this.f3443b = z;
                return;
            case DIMENSION_TYPE:
                this.f3446f = fArr[0];
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    public boolean m40722a(ConstraintAttribute constraintAttribute) {
        if (constraintAttribute == null || this.f3444d != constraintAttribute.f3444d) {
            return false;
        }
        switch (this.f3444d) {
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                return this.f3448h == constraintAttribute.f3448h;
            case INT_TYPE:
                return this.f3445e == constraintAttribute.f3445e;
            case FLOAT_TYPE:
                return this.f3446f == constraintAttribute.f3446f;
            case STRING_TYPE:
                return this.f3445e == constraintAttribute.f3445e;
            case BOOLEAN_TYPE:
                return this.f3443b == constraintAttribute.f3443b;
            case DIMENSION_TYPE:
                return this.f3446f == constraintAttribute.f3446f;
            default:
                return false;
        }
    }

    public ConstraintAttribute(String str, AttributeType attributeType) {
        this.f3442a = str;
        this.f3444d = attributeType;
    }

    public ConstraintAttribute(String str, AttributeType attributeType, Object obj) {
        this.f3442a = str;
        this.f3444d = attributeType;
        m40721a(obj);
    }

    public ConstraintAttribute(ConstraintAttribute constraintAttribute, Object obj) {
        this.f3442a = constraintAttribute.f3442a;
        this.f3444d = constraintAttribute.f3444d;
        m40721a(obj);
    }

    /* renamed from: a */
    public void m40721a(Object obj) {
        switch (this.f3444d) {
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                this.f3448h = ((Integer) obj).intValue();
                return;
            case INT_TYPE:
                this.f3445e = ((Integer) obj).intValue();
                return;
            case FLOAT_TYPE:
                this.f3446f = ((Float) obj).floatValue();
                return;
            case STRING_TYPE:
                this.f3447g = (String) obj;
                return;
            case BOOLEAN_TYPE:
                this.f3443b = ((Boolean) obj).booleanValue();
                return;
            case DIMENSION_TYPE:
                this.f3446f = ((Float) obj).floatValue();
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    public static HashMap<String, ConstraintAttribute> m40719a(HashMap<String, ConstraintAttribute> hashMap, View view) {
        HashMap<String, ConstraintAttribute> hashMap2 = new HashMap<>();
        Class<?> cls = view.getClass();
        for (String str : hashMap.keySet()) {
            ConstraintAttribute constraintAttribute = hashMap.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    hashMap2.put(str, new ConstraintAttribute(constraintAttribute, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    hashMap2.put(str, new ConstraintAttribute(constraintAttribute, cls.getMethod("getMap" + str, new Class[0]).invoke(view, new Object[0])));
                }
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

    /* renamed from: a */
    public static void m40724a(View view, HashMap<String, ConstraintAttribute> hashMap) {
        Class<?> cls = view.getClass();
        for (String str : hashMap.keySet()) {
            ConstraintAttribute constraintAttribute = hashMap.get(str);
            String str2 = "set" + str;
            try {
                switch (constraintAttribute.f3444d) {
                    case COLOR_TYPE:
                        cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(constraintAttribute.f3448h));
                        break;
                    case COLOR_DRAWABLE_TYPE:
                        Method method = cls.getMethod(str2, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(constraintAttribute.f3448h);
                        method.invoke(view, colorDrawable);
                        break;
                    case INT_TYPE:
                        cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(constraintAttribute.f3445e));
                        break;
                    case FLOAT_TYPE:
                        cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(constraintAttribute.f3446f));
                        break;
                    case STRING_TYPE:
                        cls.getMethod(str2, CharSequence.class).invoke(view, constraintAttribute.f3447g);
                        break;
                    case BOOLEAN_TYPE:
                        cls.getMethod(str2, Boolean.TYPE).invoke(view, Boolean.valueOf(constraintAttribute.f3443b));
                        break;
                    case DIMENSION_TYPE:
                        cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(constraintAttribute.f3446f));
                        break;
                }
            } catch (IllegalAccessException e) {
                Log.e(f3441c, " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                Log.e(f3441c, e2.getMessage());
                Log.e(f3441c, " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                StringBuilder sb = new StringBuilder();
                sb.append(cls.getName());
                sb.append(" must have a method ");
                sb.append(str2);
                Log.e(f3441c, sb.toString());
            } catch (InvocationTargetException e3) {
                Log.e(f3441c, " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e3.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m40723a(View view, float[] fArr) {
        Class<?> cls = view.getClass();
        String str = "set" + this.f3442a;
        try {
            boolean z = true;
            switch (this.f3444d) {
                case COLOR_TYPE:
                    cls.getMethod(str, Integer.TYPE).invoke(view, Integer.valueOf((m40713c((int) (fArr[3] * 255.0f)) << 24) | (m40713c((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (m40713c((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | m40713c((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case COLOR_DRAWABLE_TYPE:
                    Method method = cls.getMethod(str, Drawable.class);
                    int c = m40713c((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f));
                    int c2 = m40713c((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f));
                    int c3 = m40713c((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor((m40713c((int) (fArr[3] * 255.0f)) << 24) | (c << 16) | (c2 << 8) | c3);
                    method.invoke(view, colorDrawable);
                    return;
                case INT_TYPE:
                    cls.getMethod(str, Integer.TYPE).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case FLOAT_TYPE:
                    cls.getMethod(str, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case STRING_TYPE:
                    throw new RuntimeException("unable to interpolate strings " + this.f3442a);
                case BOOLEAN_TYPE:
                    Method method2 = cls.getMethod(str, Boolean.TYPE);
                    Object[] objArr = new Object[1];
                    if (fArr[0] <= 0.5f) {
                        z = false;
                    }
                    objArr[0] = Boolean.valueOf(z);
                    method2.invoke(view, objArr);
                    return;
                case DIMENSION_TYPE:
                    cls.getMethod(str, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e) {
            Log.e(f3441c, "cannot access method " + str + "on View \"" + Debug.m41906a(view) + "\"");
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            Log.e(f3441c, "no method " + str + "on View \"" + Debug.m41906a(view) + "\"");
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m40725a(Context context, XmlPullParser xmlPullParser, HashMap<String, ConstraintAttribute> hashMap) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0416R.styleable.CustomAttribute);
        int indexCount = obtainStyledAttributes.getIndexCount();
        String str = null;
        Object obj = null;
        AttributeType attributeType = null;
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == C0416R.styleable.CustomAttribute_attributeName) {
                str = obtainStyledAttributes.getString(index);
                if (str != null && str.length() > 0) {
                    str = Character.toUpperCase(str.charAt(0)) + str.substring(1);
                }
            } else if (index == C0416R.styleable.CustomAttribute_customBoolean) {
                obj = Boolean.valueOf(obtainStyledAttributes.getBoolean(index, false));
                attributeType = AttributeType.BOOLEAN_TYPE;
            } else if (index == C0416R.styleable.CustomAttribute_customColorValue) {
                AttributeType attributeType2 = AttributeType.COLOR_TYPE;
                obj = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                attributeType = attributeType2;
            } else if (index == C0416R.styleable.CustomAttribute_customColorDrawableValue) {
                AttributeType attributeType3 = AttributeType.COLOR_DRAWABLE_TYPE;
                obj = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                attributeType = attributeType3;
            } else if (index == C0416R.styleable.CustomAttribute_customPixelDimension) {
                AttributeType attributeType4 = AttributeType.DIMENSION_TYPE;
                obj = Float.valueOf(TypedValue.applyDimension(1, obtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                attributeType = attributeType4;
            } else if (index == C0416R.styleable.CustomAttribute_customDimension) {
                AttributeType attributeType5 = AttributeType.DIMENSION_TYPE;
                obj = Float.valueOf(obtainStyledAttributes.getDimension(index, 0.0f));
                attributeType = attributeType5;
            } else if (index == C0416R.styleable.CustomAttribute_customFloatValue) {
                AttributeType attributeType6 = AttributeType.FLOAT_TYPE;
                obj = Float.valueOf(obtainStyledAttributes.getFloat(index, Float.NaN));
                attributeType = attributeType6;
            } else if (index == C0416R.styleable.CustomAttribute_customIntegerValue) {
                AttributeType attributeType7 = AttributeType.INT_TYPE;
                obj = Integer.valueOf(obtainStyledAttributes.getInteger(index, -1));
                attributeType = attributeType7;
            } else if (index == C0416R.styleable.CustomAttribute_customStringValue) {
                attributeType = AttributeType.STRING_TYPE;
                obj = obtainStyledAttributes.getString(index);
            }
        }
        if (!(str == null || obj == null)) {
            hashMap.put(str, new ConstraintAttribute(str, attributeType, obj));
        }
        obtainStyledAttributes.recycle();
    }
}
