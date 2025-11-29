package cd;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.support.p019v4.content.res.ResourcesCompat;
import android.util.AttributeSet;
import android.util.TypedValue;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̖̙̖̖̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22558 {
    private final Context mContext;

    /* renamed from: ̗̖̗̗̗̙̖  reason: not valid java name and contains not printable characters */
    private TypedValue f68402;

    /* renamed from: ̙̖̖̖̖̙̖  reason: not valid java name and contains not printable characters */
    private final TypedArray f68403;

    /* renamed from: ̗ */
    public static C22558 m69314(Context context, AttributeSet attributeSet, int[] iArr) {
        return new C22558(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* renamed from: ̗ */
    public static C22558 m69313(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new C22558(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* renamed from: ̗ */
    public static C22558 m69315(Context context, int i, int[] iArr) {
        return new C22558(context, context.obtainStyledAttributes(i, iArr));
    }

    private C22558(Context context, TypedArray typedArray) {
        this.mContext = context;
        this.f68403 = typedArray;
    }

    public Drawable getDrawable(int i) {
        int resourceId;
        if (!this.f68403.hasValue(i) || (resourceId = this.f68403.getResourceId(i, 0)) == 0) {
            return this.f68403.getDrawable(i);
        }
        return C22835.getDrawable(this.mContext, resourceId);
    }

    /* renamed from: ̗̖̙̖̗  reason: not valid java name and contains not printable characters */
    public Drawable m72930(int i) {
        int resourceId;
        if (!this.f68403.hasValue(i) || (resourceId = this.f68403.getResourceId(i, 0)) == 0) {
            return null;
        }
        return C22666.m73003().m69250(this.mContext, resourceId, true);
    }

    @AbstractC22926
    /* renamed from: ̗ */
    public Typeface m69316(@AbstractC22979 int i, int i2, @AbstractC22926 ResourcesCompat.FontCallback fontCallback) {
        int resourceId = this.f68403.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f68402 == null) {
            this.f68402 = new TypedValue();
        }
        return ResourcesCompat.getFont(this.mContext, resourceId, this.f68402, i2, fontCallback);
    }

    public int length() {
        return this.f68403.length();
    }

    public int getIndexCount() {
        return this.f68403.getIndexCount();
    }

    public int getIndex(int i) {
        return this.f68403.getIndex(i);
    }

    public Resources getResources() {
        return this.f68403.getResources();
    }

    public CharSequence getText(int i) {
        return this.f68403.getText(i);
    }

    public String getString(int i) {
        return this.f68403.getString(i);
    }

    public String getNonResourceString(int i) {
        return this.f68403.getNonResourceString(i);
    }

    public boolean getBoolean(int i, boolean z) {
        return this.f68403.getBoolean(i, z);
    }

    public int getInt(int i, int i2) {
        return this.f68403.getInt(i, i2);
    }

    public float getFloat(int i, float f) {
        return this.f68403.getFloat(i, f);
    }

    public int getColor(int i, int i2) {
        return this.f68403.getColor(i, i2);
    }

    public ColorStateList getColorStateList(int i) {
        int resourceId;
        ColorStateList colorStateList;
        return (!this.f68403.hasValue(i) || (resourceId = this.f68403.getResourceId(i, 0)) == 0 || (colorStateList = C22835.getColorStateList(this.mContext, resourceId)) == null) ? this.f68403.getColorStateList(i) : colorStateList;
    }

    public int getInteger(int i, int i2) {
        return this.f68403.getInteger(i, i2);
    }

    public float getDimension(int i, float f) {
        return this.f68403.getDimension(i, f);
    }

    public int getDimensionPixelOffset(int i, int i2) {
        return this.f68403.getDimensionPixelOffset(i, i2);
    }

    public int getDimensionPixelSize(int i, int i2) {
        return this.f68403.getDimensionPixelSize(i, i2);
    }

    public int getLayoutDimension(int i, String str) {
        return this.f68403.getLayoutDimension(i, str);
    }

    public int getLayoutDimension(int i, int i2) {
        return this.f68403.getLayoutDimension(i, i2);
    }

    public float getFraction(int i, int i2, int i3, float f) {
        return this.f68403.getFraction(i, i2, i3, f);
    }

    public int getResourceId(int i, int i2) {
        return this.f68403.getResourceId(i, i2);
    }

    public CharSequence[] getTextArray(int i) {
        return this.f68403.getTextArray(i);
    }

    public boolean getValue(int i, TypedValue typedValue) {
        return this.f68403.getValue(i, typedValue);
    }

    public int getType(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f68403.getType(i);
        }
        if (this.f68402 == null) {
            this.f68402 = new TypedValue();
        }
        this.f68403.getValue(i, this.f68402);
        return this.f68402.type;
    }

    public boolean hasValue(int i) {
        return this.f68403.hasValue(i);
    }

    public TypedValue peekValue(int i) {
        return this.f68403.peekValue(i);
    }

    public String getPositionDescription() {
        return this.f68403.getPositionDescription();
    }

    public void recycle() {
        this.f68403.recycle();
    }

    @AbstractC22935(21)
    public int getChangingConfigurations() {
        return this.f68403.getChangingConfigurations();
    }
}
