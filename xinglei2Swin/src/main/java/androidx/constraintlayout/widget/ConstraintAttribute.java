package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.Debug;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

public class ConstraintAttribute {
    private static final String TAG = "TransitionLayout";
    boolean mBooleanValue;
    private int mColorValue;
    private float mFloatValue;
    private int mIntegerValue;
    String mName;
    private String mStringValue;
    private AttributeType mType;

    /* renamed from: androidx.constraintlayout.widget.ConstraintAttribute$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType = new int[AttributeType.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = androidx.constraintlayout.widget.ConstraintAttribute.AttributeType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType = r0;
            r0 = $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = androidx.constraintlayout.widget.ConstraintAttribute.AttributeType.COLOR_TYPE;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = androidx.constraintlayout.widget.ConstraintAttribute.AttributeType.COLOR_DRAWABLE_TYPE;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = androidx.constraintlayout.widget.ConstraintAttribute.AttributeType.INT_TYPE;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = androidx.constraintlayout.widget.ConstraintAttribute.AttributeType.FLOAT_TYPE;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = androidx.constraintlayout.widget.ConstraintAttribute.AttributeType.STRING_TYPE;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r0 = $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = androidx.constraintlayout.widget.ConstraintAttribute.AttributeType.BOOLEAN_TYPE;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            r0 = $SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = androidx.constraintlayout.widget.ConstraintAttribute.AttributeType.DIMENSION_TYPE;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0056 }
            r2 = 7;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0056 }
        L_0x0056:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintAttribute.1.<clinit>():void");
        }
    }

    public enum AttributeType {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE
    }

    private static int clamp(int i) {
        i = (i & ((i >> 31) ^ -1)) - 255;
        return (i & (i >> 31)) + 255;
    }

    public AttributeType getType() {
        return this.mType;
    }

    public void setFloatValue(float f) {
        this.mFloatValue = f;
    }

    public void setColorValue(int i) {
        this.mColorValue = i;
    }

    public void setIntValue(int i) {
        this.mIntegerValue = i;
    }

    public void setStringValue(String str) {
        this.mStringValue = str;
    }

    public int noOfInterpValues() {
        int i = AnonymousClass1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()];
        return (i == 1 || i == 2) ? 4 : 1;
    }

    public float getValueToInterpolate() {
        switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()]) {
            case 1:
            case 2:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 3:
                return (float) this.mIntegerValue;
            case 4:
                return this.mFloatValue;
            case 5:
                throw new RuntimeException("Cannot interpolate String");
            case 6:
                return this.mBooleanValue ? 0.0f : 1.0f;
            case 7:
                return this.mFloatValue;
            default:
                return Float.NaN;
        }
    }

    public void getValuesToInterpolate(float[] fArr) {
        switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()]) {
            case 1:
            case 2:
                int i = this.mColorValue;
                int i2 = (i >> 24) & 255;
                float pow = (float) Math.pow((double) (((float) ((i >> 16) & 255)) / 255.0f), 2.2d);
                float pow2 = (float) Math.pow((double) (((float) ((i >> 8) & 255)) / 255.0f), 2.2d);
                float pow3 = (float) Math.pow((double) (((float) (i & 255)) / 255.0f), 2.2d);
                fArr[0] = pow;
                fArr[1] = pow2;
                fArr[2] = pow3;
                fArr[3] = ((float) i2) / 255.0f;
                return;
            case 3:
                fArr[0] = (float) this.mIntegerValue;
                return;
            case 4:
                fArr[0] = this.mFloatValue;
                return;
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                fArr[0] = this.mBooleanValue ? 0.0f : 1.0f;
                return;
            case 7:
                fArr[0] = this.mFloatValue;
                return;
            default:
                return;
        }
    }

    public void setValue(float[] fArr) {
        boolean z = false;
        switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()]) {
            case 1:
            case 2:
                this.mColorValue = Color.HSVToColor(fArr);
                this.mColorValue = (clamp((int) (fArr[3] * 255.0f)) << 24) | (this.mColorValue & 16777215);
                return;
            case 3:
                this.mIntegerValue = (int) fArr[0];
                return;
            case 4:
                this.mFloatValue = fArr[0];
                return;
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                if (((double) fArr[0]) > 0.5d) {
                    z = true;
                }
                this.mBooleanValue = z;
                return;
            case 7:
                this.mFloatValue = fArr[0];
                return;
            default:
                return;
        }
    }

    public boolean diff(ConstraintAttribute constraintAttribute) {
        boolean z = false;
        if (constraintAttribute != null) {
            Enum enumR = this.mType;
            if (enumR == constraintAttribute.mType) {
                switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[enumR.ordinal()]) {
                    case 1:
                    case 2:
                        if (this.mColorValue == constraintAttribute.mColorValue) {
                            z = true;
                            break;
                        }
                        break;
                    case 3:
                        if (this.mIntegerValue == constraintAttribute.mIntegerValue) {
                            z = true;
                        }
                        return z;
                    case 4:
                        if (this.mFloatValue == constraintAttribute.mFloatValue) {
                            z = true;
                        }
                        return z;
                    case 5:
                        if (this.mIntegerValue == constraintAttribute.mIntegerValue) {
                            z = true;
                        }
                        return z;
                    case 6:
                        if (this.mBooleanValue == constraintAttribute.mBooleanValue) {
                            z = true;
                        }
                        return z;
                    case 7:
                        if (this.mFloatValue == constraintAttribute.mFloatValue) {
                            z = true;
                        }
                        return z;
                    default:
                        return false;
                }
            }
        }
        return z;
    }

    public ConstraintAttribute(String str, AttributeType attributeType) {
        this.mName = str;
        this.mType = attributeType;
    }

    public ConstraintAttribute(String str, AttributeType attributeType, Object obj) {
        this.mName = str;
        this.mType = attributeType;
        setValue(obj);
    }

    public ConstraintAttribute(ConstraintAttribute constraintAttribute, Object obj) {
        this.mName = constraintAttribute.mName;
        this.mType = constraintAttribute.mType;
        setValue(obj);
    }

    public void setValue(Object obj) {
        switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()]) {
            case 1:
            case 2:
                this.mColorValue = ((Integer) obj).intValue();
                return;
            case 3:
                this.mIntegerValue = ((Integer) obj).intValue();
                return;
            case 4:
                this.mFloatValue = ((Float) obj).floatValue();
                return;
            case 5:
                this.mStringValue = (String) obj;
                return;
            case 6:
                this.mBooleanValue = ((Boolean) obj).booleanValue();
                return;
            case 7:
                this.mFloatValue = ((Float) obj).floatValue();
                return;
            default:
                return;
        }
    }

    public static HashMap<String, ConstraintAttribute> extractAttributes(HashMap<String, ConstraintAttribute> hashMap, View view) {
        HashMap<String, ConstraintAttribute> hashMap2 = new HashMap();
        Class cls = view.getClass();
        for (String str : hashMap.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) hashMap.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    hashMap2.put(str, new ConstraintAttribute(constraintAttribute, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("getMap");
                    stringBuilder.append(str);
                    hashMap2.put(str, new ConstraintAttribute(constraintAttribute, cls.getMethod(stringBuilder.toString(), new Class[0]).invoke(view, new Object[0])));
                }
            } catch (NoSuchMethodException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
        }
        return hashMap2;
    }

    public static void setAttributes(View view, HashMap<String, ConstraintAttribute> hashMap) {
        String str = "\" not found on ";
        String str2 = " Custom Attribute \"";
        String str3 = TAG;
        Class cls = view.getClass();
        for (String str4 : hashMap.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) hashMap.get(str4);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("set");
            stringBuilder.append(str4);
            String stringBuilder2 = stringBuilder.toString();
            try {
                switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[constraintAttribute.mType.ordinal()]) {
                    case 1:
                        cls.getMethod(stringBuilder2, new Class[]{Integer.TYPE}).invoke(view, new Object[]{Integer.valueOf(constraintAttribute.mColorValue)});
                        break;
                    case 2:
                        Method method = cls.getMethod(stringBuilder2, new Class[]{Drawable.class});
                        new ColorDrawable().setColor(constraintAttribute.mColorValue);
                        method.invoke(view, new Object[]{r11});
                        break;
                    case 3:
                        cls.getMethod(stringBuilder2, new Class[]{Integer.TYPE}).invoke(view, new Object[]{Integer.valueOf(constraintAttribute.mIntegerValue)});
                        break;
                    case 4:
                        cls.getMethod(stringBuilder2, new Class[]{Float.TYPE}).invoke(view, new Object[]{Float.valueOf(constraintAttribute.mFloatValue)});
                        break;
                    case 5:
                        cls.getMethod(stringBuilder2, new Class[]{CharSequence.class}).invoke(view, new Object[]{constraintAttribute.mStringValue});
                        break;
                    case 6:
                        cls.getMethod(stringBuilder2, new Class[]{Boolean.TYPE}).invoke(view, new Object[]{Boolean.valueOf(constraintAttribute.mBooleanValue)});
                        break;
                    case 7:
                        cls.getMethod(stringBuilder2, new Class[]{Float.TYPE}).invoke(view, new Object[]{Float.valueOf(constraintAttribute.mFloatValue)});
                        break;
                    default:
                        break;
                }
            } catch (NoSuchMethodException e) {
                Log.e(str3, e.getMessage());
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str2);
                stringBuilder3.append(str4);
                stringBuilder3.append(str);
                stringBuilder3.append(cls.getName());
                Log.e(str3, stringBuilder3.toString());
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append(cls.getName());
                stringBuilder4.append(" must have a method ");
                stringBuilder4.append(stringBuilder2);
                Log.e(str3, stringBuilder4.toString());
            } catch (IllegalAccessException e2) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(str4);
                stringBuilder.append(str);
                stringBuilder.append(cls.getName());
                Log.e(str3, stringBuilder.toString());
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(str4);
                stringBuilder.append(str);
                stringBuilder.append(cls.getName());
                Log.e(str3, stringBuilder.toString());
                e3.printStackTrace();
            }
        }
    }

    public void setInterpolatedValue(View view, float[] fArr) {
        View view2 = view;
        String str = "\"";
        String str2 = "on View \"";
        String str3 = TAG;
        Class cls = view.getClass();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("set");
        stringBuilder.append(this.mName);
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3;
        try {
            boolean z = true;
            Method method;
            int clamp;
            switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[r1.mType.ordinal()]) {
                case 1:
                    method = cls.getMethod(stringBuilder2, new Class[]{Integer.TYPE});
                    clamp = clamp((int) (((float) Math.pow((double) fArr[0], 0.45454545454545453d)) * 255.0f));
                    int clamp2 = clamp((int) (((float) Math.pow((double) fArr[1], 0.45454545454545453d)) * 255.0f));
                    clamp = (((clamp << 16) | (clamp((int) (fArr[3] * 255.0f)) << 24)) | (clamp2 << 8)) | clamp((int) (((float) Math.pow((double) fArr[2], 0.45454545454545453d)) * 255.0f));
                    method.invoke(view2, new Object[]{Integer.valueOf(clamp)});
                    return;
                case 2:
                    method = cls.getMethod(stringBuilder2, new Class[]{Drawable.class});
                    clamp = clamp((int) (((float) Math.pow((double) fArr[0], 0.45454545454545453d)) * 255.0f));
                    int clamp3 = clamp((int) (((float) Math.pow((double) fArr[1], 0.45454545454545453d)) * 255.0f));
                    clamp = (((clamp << 16) | (clamp((int) (fArr[3] * 255.0f)) << 24)) | (clamp3 << 8)) | clamp((int) (((float) Math.pow((double) fArr[2], 0.45454545454545453d)) * 255.0f));
                    new ColorDrawable().setColor(clamp);
                    method.invoke(view2, new Object[]{r8});
                    return;
                case 3:
                    cls.getMethod(stringBuilder2, new Class[]{Integer.TYPE}).invoke(view2, new Object[]{Integer.valueOf((int) fArr[0])});
                    return;
                case 4:
                    cls.getMethod(stringBuilder2, new Class[]{Float.TYPE}).invoke(view2, new Object[]{Float.valueOf(fArr[0])});
                    return;
                case 5:
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("unable to interpolate strings ");
                    stringBuilder3.append(r1.mName);
                    throw new RuntimeException(stringBuilder3.toString());
                case 6:
                    method = cls.getMethod(stringBuilder2, new Class[]{Boolean.TYPE});
                    Object[] objArr = new Object[1];
                    if (fArr[0] <= 0.5f) {
                        z = false;
                    }
                    objArr[0] = Boolean.valueOf(z);
                    method.invoke(view2, objArr);
                    return;
                case 7:
                    cls.getMethod(stringBuilder2, new Class[]{Float.TYPE}).invoke(view2, new Object[]{Float.valueOf(fArr[0])});
                    return;
                default:
                    return;
            }
        } catch (NoSuchMethodException e) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("no method ");
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(str2);
            stringBuilder3.append(Debug.getName(view));
            stringBuilder3.append(str);
            Log.e(str3, stringBuilder3.toString());
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("cannot access method ");
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(str2);
            stringBuilder3.append(Debug.getName(view));
            stringBuilder3.append(str);
            Log.e(str3, stringBuilder3.toString());
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }

    public static void parse(Context context, XmlPullParser xmlPullParser, HashMap<String, ConstraintAttribute> hashMap) {
        xmlPullParser = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.CustomAttribute);
        int indexCount = xmlPullParser.getIndexCount();
        String str = null;
        Object obj = str;
        AttributeType attributeType = obj;
        for (int i = 0; i < indexCount; i++) {
            int index = xmlPullParser.getIndex(i);
            if (index == R.styleable.CustomAttribute_attributeName) {
                str = xmlPullParser.getString(index);
                if (str != null && str.length() > 0) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(Character.toUpperCase(str.charAt(0)));
                    stringBuilder.append(str.substring(1));
                    str = stringBuilder.toString();
                }
            } else if (index == R.styleable.CustomAttribute_customBoolean) {
                obj = Boolean.valueOf(xmlPullParser.getBoolean(index, false));
                attributeType = AttributeType.BOOLEAN_TYPE;
            } else {
                AttributeType attributeType2;
                Integer valueOf;
                if (index == R.styleable.CustomAttribute_customColorValue) {
                    attributeType2 = AttributeType.COLOR_TYPE;
                    valueOf = Integer.valueOf(xmlPullParser.getColor(index, 0));
                } else if (index == R.styleable.CustomAttribute_customColorDrawableValue) {
                    attributeType2 = AttributeType.COLOR_DRAWABLE_TYPE;
                    valueOf = Integer.valueOf(xmlPullParser.getColor(index, 0));
                } else if (index == R.styleable.CustomAttribute_customPixelDimension) {
                    attributeType2 = AttributeType.DIMENSION_TYPE;
                    valueOf = Float.valueOf(TypedValue.applyDimension(1, xmlPullParser.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == R.styleable.CustomAttribute_customDimension) {
                    attributeType2 = AttributeType.DIMENSION_TYPE;
                    valueOf = Float.valueOf(xmlPullParser.getDimension(index, 0.0f));
                } else if (index == R.styleable.CustomAttribute_customFloatValue) {
                    attributeType2 = AttributeType.FLOAT_TYPE;
                    valueOf = Float.valueOf(xmlPullParser.getFloat(index, Float.NaN));
                } else if (index == R.styleable.CustomAttribute_customIntegerValue) {
                    attributeType2 = AttributeType.INT_TYPE;
                    valueOf = Integer.valueOf(xmlPullParser.getInteger(index, -1));
                } else if (index == R.styleable.CustomAttribute_customStringValue) {
                    attributeType2 = AttributeType.STRING_TYPE;
                    valueOf = xmlPullParser.getString(index);
                }
                Integer num = valueOf;
                attributeType = attributeType2;
                obj = num;
            }
        }
        if (!(str == null || obj == null)) {
            hashMap.put(str, new ConstraintAttribute(str, attributeType, obj));
        }
        xmlPullParser.recycle();
    }
}
