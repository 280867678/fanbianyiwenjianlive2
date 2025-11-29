package com.prolificinteractive.materialcalendarview.p314a;

/* renamed from: com.prolificinteractive.materialcalendarview.a.a */
/* loaded from: classes4.dex */
public class C11333a implements AbstractC11340h {

    /* renamed from: b */
    private final CharSequence[] f38844b;

    public C11333a(CharSequence[] charSequenceArr) {
        if (charSequenceArr == null) {
            throw new IllegalArgumentException("Cannot be null");
        } else if (charSequenceArr.length == 7) {
            this.f38844b = charSequenceArr;
        } else {
            throw new IllegalArgumentException("Array must contain exactly 7 elements");
        }
    }

    @Override // com.prolificinteractive.materialcalendarview.p314a.AbstractC11340h
    /* renamed from: a */
    public CharSequence mo33824a(int i) {
        return this.f38844b[i - 1];
    }
}
