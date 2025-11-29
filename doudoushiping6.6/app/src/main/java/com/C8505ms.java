package com;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import arm.f9;
import arm.l7;
import arm.n7;

/* compiled from: ۢۖۖۖۖۖۖۖۢۖۖۖۖۢۖۖۖۢۢۢۖۖۢۢۢۖۢۖۖۖ */
/* renamed from: com.ms */
/* loaded from: classes6.dex */
public class C8505ms<DataType> implements n7<DataType, BitmapDrawable> {

    /* renamed from: a */
    public final n7<DataType, Bitmap> f27485a;

    /* renamed from: b */
    public final Resources f27486b;

    public C8505ms(Resources resources, n7<DataType, Bitmap> n7Var) {
        C11458rl.m33503a(resources, "Argument must not be null");
        this.f27486b = resources;
        C11458rl.m33503a(n7Var, "Argument must not be null");
        this.f27485a = n7Var;
    }

    /* renamed from: a */
    public f9<BitmapDrawable> m42220a(DataType datatype, int i, int i2, l7 l7Var) {
        return C7684id.m44089a(this.f27486b, this.f27485a.m68442a(datatype, i, i2, l7Var));
    }

    /* renamed from: a */
    public boolean m42219a(DataType datatype, l7 l7Var) {
        return this.f27485a.m68441a(datatype, l7Var);
    }
}
