package com.hjq.toast.style;

import android.content.Context;
import android.util.TypedValue;
import com.hjq.toast.IToastStyle;

/* loaded from: classes2.dex */
public abstract class BaseToastStyle implements IToastStyle {

    /* renamed from: a */
    public Context f32478a;

    public BaseToastStyle(Context context) {
        this.f32478a = context;
    }

    @Override // com.hjq.toast.IToastStyle
    /* renamed from: a */
    public int mo8711a() {
        return mo8703b();
    }

    /* renamed from: b */
    public int m8709b(float f) {
        return (int) TypedValue.applyDimension(2, f, this.f32478a.getResources().getDisplayMetrics());
    }

    @Override // com.hjq.toast.IToastStyle
    /* renamed from: c */
    public int mo8708c() {
        return mo8701g();
    }

    @Override // com.hjq.toast.IToastStyle
    /* renamed from: e */
    public int mo8707e() {
        return 5;
    }

    @Override // com.hjq.toast.IToastStyle
    /* renamed from: f */
    public int mo8702f() {
        return 30;
    }

    @Override // com.hjq.toast.IToastStyle
    /* renamed from: h */
    public int mo8705h() {
        return 17;
    }

    @Override // com.hjq.toast.IToastStyle
    /* renamed from: j */
    public int mo8706j() {
        return 0;
    }

    @Override // com.hjq.toast.IToastStyle
    /* renamed from: k */
    public int mo8704k() {
        return 0;
    }

    /* renamed from: a */
    public int m8710a(float f) {
        return (int) TypedValue.applyDimension(1, f, this.f32478a.getResources().getDisplayMetrics());
    }
}
