package com;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import arm.o7;
import arm.o9;
import java.io.File;

/* compiled from: ۖۖۖۢۢۢۖۢۖۢۖۢۢۢۢۖۢۢۖۖۢۖۢۖۢۢۢۢۢۢ */
/* renamed from: com.nf */
/* loaded from: classes6.dex */
public class C8545nf implements o7<BitmapDrawable> {

    /* renamed from: a */
    public final AbstractC3942cI f27588a;

    /* renamed from: b */
    public final o7<Bitmap> f27589b;

    public C8545nf(o9 o9Var, o7<Bitmap> o7Var) {
        this.f27588a = o9Var;
        this.f27589b = o7Var;
    }

    /* renamed from: a */
    public EnumC4561eO m42163a(C7637iC iCVar) {
        return this.f27589b.m55346a(iCVar);
    }

    /* renamed from: a */
    public boolean m42162a(Object obj, File file, C7637iC iCVar) {
        return this.f27589b.m57223a(new C11209pF(((BitmapDrawable) ((AbstractC2394aN) obj).mo67801d()).getBitmap(), this.f27588a), file, iCVar);
    }
}
