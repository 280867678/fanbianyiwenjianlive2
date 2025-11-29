package com;

import com.tomatolive.library.utils.ConstantUtils;

/* compiled from: ۢۖۖۖۢۢۢۖۢۖۢۖۢۢۖۢۖۢۖۢۢۢۢۢۢۢۢۢۢۢ */
/* renamed from: com.z */
/* loaded from: classes6.dex */
public final class C17368z implements Appendable {

    /* renamed from: a */
    public final Appendable f55184a;

    /* renamed from: b */
    public boolean f55185b = true;

    public C17368z(Appendable appendable) {
        this.f55184a = appendable;
    }

    @Override // java.lang.Appendable
    public Appendable append(char c) {
        boolean z = false;
        if (this.f55185b) {
            this.f55185b = false;
            this.f55184a.append(ConstantUtils.PLACEHOLDER_STR_TWO);
        }
        if (c == '\n') {
            z = true;
        }
        this.f55185b = z;
        this.f55184a.append(c);
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z = false;
        if (this.f55185b) {
            this.f55185b = false;
            this.f55184a.append(ConstantUtils.PLACEHOLDER_STR_TWO);
        }
        if (charSequence.length() > 0 && charSequence.charAt(i2 - 1) == '\n') {
            z = true;
        }
        this.f55185b = z;
        this.f55184a.append(charSequence, i, i2);
        return this;
    }
}
