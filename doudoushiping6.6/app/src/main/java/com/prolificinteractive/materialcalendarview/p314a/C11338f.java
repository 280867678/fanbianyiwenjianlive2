package com.prolificinteractive.materialcalendarview.p314a;

import android.text.SpannableStringBuilder;
import com.prolificinteractive.materialcalendarview.CalendarDay;
import com.tomatolive.library.utils.ConstantUtils;

/* renamed from: com.prolificinteractive.materialcalendarview.a.f */
/* loaded from: classes4.dex */
public class C11338f implements AbstractC11339g {

    /* renamed from: a */
    private final CharSequence[] f38849a;

    public C11338f(CharSequence[] charSequenceArr) {
        if (charSequenceArr == null) {
            throw new IllegalArgumentException("Label array cannot be null");
        } else if (charSequenceArr.length >= 12) {
            this.f38849a = charSequenceArr;
        } else {
            throw new IllegalArgumentException("Label array is too short");
        }
    }

    @Override // com.prolificinteractive.materialcalendarview.p314a.AbstractC11339g
    /* renamed from: a */
    public CharSequence mo33825a(CalendarDay calendarDay) {
        return new SpannableStringBuilder().append(this.f38849a[calendarDay.m33943c()]).append((CharSequence) ConstantUtils.PLACEHOLDER_STR_ONE).append((CharSequence) String.valueOf(calendarDay.m33947b()));
    }
}
