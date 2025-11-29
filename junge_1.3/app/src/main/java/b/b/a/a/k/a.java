package b.b.a.a.k;

import a.b.i.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import b.b.a.a.b;
import b.b.a.a.r.o;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class a extends g {

    /* renamed from: g  reason: collision with root package name */
    public static final int[][] f2128g = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: e  reason: collision with root package name */
    public ColorStateList f2129e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2130f;

    public a(Context context, AttributeSet attributeSet) {
        super(b.b.a.a.c0.a.a.a(context, attributeSet, R.attr.checkboxStyle, 2131821215), attributeSet, R.attr.checkboxStyle);
        Context context2 = getContext();
        TypedArray d2 = o.d(context2, attributeSet, b.o, R.attr.checkboxStyle, 2131821215, new int[0]);
        if (d2.hasValue(0)) {
            a.h.b.g.M(this, b.b.a.a.a.w(context2, d2, 0));
        }
        this.f2130f = d2.getBoolean(1, false);
        d2.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f2129e == null) {
            int[][] iArr = f2128g;
            int[] iArr2 = new int[iArr.length];
            int v = b.b.a.a.a.v(this, R.attr.colorControlActivated);
            int v2 = b.b.a.a.a.v(this, R.attr.colorSurface);
            int v3 = b.b.a.a.a.v(this, R.attr.colorOnSurface);
            iArr2[0] = b.b.a.a.a.E(v2, v, 1.0f);
            iArr2[1] = b.b.a.a.a.E(v2, v3, 0.54f);
            iArr2[2] = b.b.a.a.a.E(v2, v3, 0.38f);
            iArr2[3] = b.b.a.a.a.E(v2, v3, 0.38f);
            this.f2129e = new ColorStateList(iArr, iArr2);
        }
        return this.f2129e;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2130f && a.h.b.g.u(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f2130f = z;
        a.h.b.g.M(this, z ? getMaterialThemeColorsTintList() : null);
    }
}
