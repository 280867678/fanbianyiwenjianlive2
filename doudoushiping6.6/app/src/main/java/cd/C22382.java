package cd;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.p019v4.util.ArrayMap;
import android.util.AttributeSet;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̖̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22382 {
    int mChangingConfigurations;

    /* renamed from: ̖̖̗̖̗̗  reason: not valid java name and contains not printable characters */
    private float f67959;

    /* renamed from: ̖̖̗̖̗̙  reason: not valid java name and contains not printable characters */
    private int[] f67960;

    /* renamed from: ̖̙̖̗̖̖  reason: not valid java name and contains not printable characters */
    private float f67961;

    /* renamed from: ̖̙̖̗̗̙  reason: not valid java name and contains not printable characters */
    private float f67962;

    /* renamed from: ̖̙̖̙̗̖  reason: not valid java name and contains not printable characters */
    private final Matrix f67963;

    /* renamed from: ̖̙̙̗̖̖  reason: not valid java name and contains not printable characters */
    private String f67964;

    /* renamed from: ̙̖̗̖̖̖  reason: not valid java name and contains not printable characters */
    private final Matrix f67965;

    /* renamed from: ̙̖̗̖̖̗  reason: not valid java name and contains not printable characters */
    private float f67966;

    /* renamed from: ̙̖̗̖̖̙  reason: not valid java name and contains not printable characters */
    private float f67967;

    /* renamed from: ̙̖̗̖̙̙  reason: not valid java name and contains not printable characters */
    float f67968;

    /* renamed from: ̙̖̗̙̖̗  reason: not valid java name and contains not printable characters */
    private float f67969;

    /* renamed from: ̙̙̖̙̖̖  reason: not valid java name and contains not printable characters */
    final ArrayList<Object> f67970;

    public C22382(C22382 r5, ArrayMap<String, Object> arrayMap) {
        C22378 r2;
        this.f67963 = new Matrix();
        this.f67970 = new ArrayList<>();
        this.f67968 = 0.0f;
        this.f67962 = 0.0f;
        this.f67969 = 0.0f;
        this.f67961 = 1.0f;
        this.f67967 = 1.0f;
        this.f67966 = 0.0f;
        this.f67959 = 0.0f;
        this.f67965 = new Matrix();
        this.f67964 = null;
        this.f67968 = r5.f67968;
        this.f67962 = r5.f67962;
        this.f67969 = r5.f67969;
        this.f67961 = r5.f67961;
        this.f67967 = r5.f67967;
        this.f67966 = r5.f67966;
        this.f67959 = r5.f67959;
        this.f67960 = r5.f67960;
        this.f67964 = r5.f67964;
        this.mChangingConfigurations = r5.mChangingConfigurations;
        String str = this.f67964;
        if (str != null) {
            arrayMap.put(str, this);
        }
        this.f67965.set(r5.f67965);
        ArrayList<Object> arrayList = r5.f67970;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof C22382) {
                this.f67970.add(new C22382((C22382) obj, arrayMap));
            } else {
                if (obj instanceof C22386) {
                    r2 = new C22386((C22386) obj);
                } else if (obj instanceof C22365) {
                    r2 = new C22365((C22365) obj);
                } else {
                    throw new IllegalStateException(CryptoBox.decrypt("21A6F323B289DBFFE45ADABFC69D49CBD47A1043DC52CFCF76EC4F14AC00EDD3"));
                }
                this.f67970.add(r2);
                if (r2.f67950 != null) {
                    arrayMap.put(r2.f67950, r2);
                }
            }
        }
    }

    public C22382() {
        this.f67963 = new Matrix();
        this.f67970 = new ArrayList<>();
        this.f67968 = 0.0f;
        this.f67962 = 0.0f;
        this.f67969 = 0.0f;
        this.f67961 = 1.0f;
        this.f67967 = 1.0f;
        this.f67966 = 0.0f;
        this.f67959 = 0.0f;
        this.f67965 = new Matrix();
        this.f67964 = null;
    }

    public String getGroupName() {
        return this.f67964;
    }

    public Matrix getLocalMatrix() {
        return this.f67965;
    }

    /* renamed from: ̗ */
    public void m69588(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
        TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, C22490.f68286);
        m69590(obtainAttributes, xmlPullParser);
        obtainAttributes.recycle();
    }

    /* renamed from: ̖ */
    private void m69590(TypedArray typedArray, XmlPullParser xmlPullParser) {
        this.f67960 = null;
        this.f67968 = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("00C6F430A49AE6CBC9CC7F298AB8A111"), 5, this.f67968);
        this.f67962 = typedArray.getFloat(1, this.f67962);
        this.f67969 = typedArray.getFloat(2, this.f67969);
        this.f67961 = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("B9DE4B3653639CC6"), 3, this.f67961);
        this.f67967 = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("D4B85F0D499F4BF3"), 4, this.f67967);
        this.f67966 = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("7CF95DF31822A0B531C5291E3F6C5CD0"), 6, this.f67966);
        this.f67959 = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("7CF95DF31822A0B5F91EEB4F4735D4E1"), 7, this.f67959);
        String string = typedArray.getString(0);
        if (string != null) {
            this.f67964 = string;
        }
        m72686();
    }

    /* renamed from: ̖̙̙̗̗  reason: not valid java name and contains not printable characters */
    private void m72686() {
        this.f67965.reset();
        this.f67965.postTranslate(-this.f67962, -this.f67969);
        this.f67965.postScale(this.f67961, this.f67967);
        this.f67965.postRotate(this.f67968, 0.0f, 0.0f);
        this.f67965.postTranslate(this.f67966 + this.f67962, this.f67959 + this.f67969);
    }

    public float getRotation() {
        return this.f67968;
    }

    public void setRotation(float f) {
        if (f != this.f67968) {
            this.f67968 = f;
            m72686();
        }
    }

    public float getPivotX() {
        return this.f67962;
    }

    public void setPivotX(float f) {
        if (f != this.f67962) {
            this.f67962 = f;
            m72686();
        }
    }

    public float getPivotY() {
        return this.f67969;
    }

    public void setPivotY(float f) {
        if (f != this.f67969) {
            this.f67969 = f;
            m72686();
        }
    }

    public float getScaleX() {
        return this.f67961;
    }

    public void setScaleX(float f) {
        if (f != this.f67961) {
            this.f67961 = f;
            m72686();
        }
    }

    public float getScaleY() {
        return this.f67967;
    }

    public void setScaleY(float f) {
        if (f != this.f67967) {
            this.f67967 = f;
            m72686();
        }
    }

    public float getTranslateX() {
        return this.f67966;
    }

    public void setTranslateX(float f) {
        if (f != this.f67966) {
            this.f67966 = f;
            m72686();
        }
    }

    public float getTranslateY() {
        return this.f67959;
    }

    public void setTranslateY(float f) {
        if (f != this.f67959) {
            this.f67959 = f;
            m72686();
        }
    }
}
