package com.google.android.material.datepicker;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.C3162R;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;

/* loaded from: classes.dex */
public abstract class DateFormatTextWatcher extends TextWatcherAdapter {
    @NonNull

    /* renamed from: a */
    public final TextInputLayout f22678a;

    /* renamed from: b */
    public final DateFormat f22679b;

    /* renamed from: c */
    public final CalendarConstraints f22680c;

    /* renamed from: d */
    public final String f22681d;

    /* renamed from: e */
    public final Runnable f22682e;

    /* renamed from: f */
    public Runnable f22683f;

    public DateFormatTextWatcher(final String str, DateFormat dateFormat, @NonNull TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f22679b = dateFormat;
        this.f22678a = textInputLayout;
        this.f22680c = calendarConstraints;
        this.f22681d = textInputLayout.getContext().getString(C3162R.string.mtrl_picker_out_of_range);
        this.f22682e = new Runnable() { // from class: com.google.android.material.datepicker.DateFormatTextWatcher.1
            @Override // java.lang.Runnable
            public void run() {
                TextInputLayout textInputLayout2 = DateFormatTextWatcher.this.f22678a;
                DateFormat dateFormat2 = DateFormatTextWatcher.this.f22679b;
                Context context = textInputLayout2.getContext();
                String string = context.getString(C3162R.string.mtrl_picker_invalid_format);
                String format = String.format(context.getString(C3162R.string.mtrl_picker_invalid_format_use), str);
                String format2 = String.format(context.getString(C3162R.string.mtrl_picker_invalid_format_example), dateFormat2.format(new Date(UtcDates.m20886d().getTimeInMillis())));
                textInputLayout2.setError(string + "\n" + format + "\n" + format2);
                DateFormatTextWatcher.this.mo20907a();
            }
        };
    }

    /* renamed from: a */
    public void mo20907a() {
    }

    /* renamed from: a */
    public abstract void mo20906a(@Nullable Long l);

    @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
    public void onTextChanged(@NonNull CharSequence charSequence, int i, int i2, int i3) {
        this.f22678a.removeCallbacks(this.f22682e);
        this.f22678a.removeCallbacks(this.f22683f);
        this.f22678a.setError(null);
        mo20906a((Long) null);
        if (!TextUtils.isEmpty(charSequence)) {
            try {
                Date parse = this.f22679b.parse(charSequence.toString());
                this.f22678a.setError(null);
                long time = parse.getTime();
                if (!this.f22680c.m21052a().mo21013a(time) || !this.f22680c.m21047c(time)) {
                    this.f22683f = m21031a(time);
                    m21030a(this.f22678a, this.f22683f);
                    return;
                }
                mo20906a(Long.valueOf(parse.getTime()));
            } catch (ParseException unused) {
                m21030a(this.f22678a, this.f22682e);
            }
        }
    }

    /* renamed from: a */
    public final Runnable m21031a(final long j) {
        return new Runnable() { // from class: com.google.android.material.datepicker.DateFormatTextWatcher.2
            @Override // java.lang.Runnable
            public void run() {
                DateFormatTextWatcher.this.f22678a.setError(String.format(DateFormatTextWatcher.this.f22681d, DateStrings.m21026a(j)));
                DateFormatTextWatcher.this.mo20907a();
            }
        };
    }

    /* renamed from: a */
    public void m21030a(View view, Runnable runnable) {
        view.postDelayed(runnable, 1000L);
    }
}
