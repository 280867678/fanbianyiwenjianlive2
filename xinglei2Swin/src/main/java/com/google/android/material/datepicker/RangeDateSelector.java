package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.core.util.Pair;
import androidx.core.util.Preconditions;
import com.google.android.material.R;
import com.google.android.material.internal.ManufacturerUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.textfield.TextInputLayout;
import com.slzhibo.library.utils.ConstantUtils;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;

@RestrictTo({Scope.LIBRARY_GROUP})
public class RangeDateSelector implements DateSelector<Pair<Long, Long>> {
    public static final Creator<RangeDateSelector> CREATOR = new RangeDateSelector$3();
    private final String invalidRangeEndError = ConstantUtils.PLACEHOLDER_STR_ONE;
    private String invalidRangeStartError;
    @Nullable
    private Long proposedTextEnd = null;
    @Nullable
    private Long proposedTextStart = null;
    @Nullable
    private Long selectedEndItem = null;
    @Nullable
    private Long selectedStartItem = null;

    private boolean isValidRange(long j, long j2) {
        return j <= j2;
    }

    public int describeContents() {
        return 0;
    }

    public void select(long j) {
        Long l = this.selectedStartItem;
        if (l == null) {
            this.selectedStartItem = Long.valueOf(j);
        } else if (this.selectedEndItem == null && isValidRange(l.longValue(), j)) {
            this.selectedEndItem = Long.valueOf(j);
        } else {
            this.selectedEndItem = null;
            this.selectedStartItem = Long.valueOf(j);
        }
    }

    public boolean isSelectionComplete() {
        Long l = this.selectedStartItem;
        return (l == null || this.selectedEndItem == null || !isValidRange(l.longValue(), this.selectedEndItem.longValue())) ? false : true;
    }

    public void setSelection(@NonNull Pair<Long, Long> pair) {
        Long l;
        Object obj = pair.first;
        if (!(obj == null || pair.second == null)) {
            Preconditions.checkArgument(isValidRange(((Long) obj).longValue(), ((Long) pair.second).longValue()));
        }
        obj = pair.first;
        Long l2 = null;
        if (obj == null) {
            l = null;
        } else {
            l = Long.valueOf(UtcDates.canonicalYearMonthDay(((Long) obj).longValue()));
        }
        this.selectedStartItem = l;
        pair = pair.second;
        if (pair != null) {
            l2 = Long.valueOf(UtcDates.canonicalYearMonthDay(((Long) pair).longValue()));
        }
        this.selectedEndItem = l2;
    }

    @NonNull
    public Pair<Long, Long> getSelection() {
        return new Pair(this.selectedStartItem, this.selectedEndItem);
    }

    @NonNull
    public Collection<Pair<Long, Long>> getSelectedRanges() {
        if (this.selectedStartItem != null) {
            if (this.selectedEndItem != null) {
                Collection arrayList = new ArrayList();
                arrayList.add(new Pair(this.selectedStartItem, this.selectedEndItem));
                return arrayList;
            }
        }
        return new ArrayList();
    }

    @NonNull
    public Collection<Long> getSelectedDays() {
        Collection arrayList = new ArrayList();
        Long l = this.selectedStartItem;
        if (l != null) {
            arrayList.add(l);
        }
        l = this.selectedEndItem;
        if (l != null) {
            arrayList.add(l);
        }
        return arrayList;
    }

    public int getDefaultThemeResId(@NonNull Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return MaterialAttributes.resolveOrThrow(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(R.dimen.mtrl_calendar_maximum_default_fullscreen_minor_axis) ? R.attr.materialCalendarTheme : R.attr.materialCalendarFullscreenTheme, MaterialDatePicker.class.getCanonicalName());
    }

    @NonNull
    public String getSelectionDisplayString(@NonNull Context context) {
        context = context.getResources();
        if (this.selectedStartItem == null && this.selectedEndItem == null) {
            return context.getString(R.string.mtrl_picker_range_header_unselected);
        }
        Long l = this.selectedEndItem;
        if (l == null) {
            return context.getString(R.string.mtrl_picker_range_header_only_start_selected, new Object[]{DateStrings.getDateString(this.selectedStartItem.longValue())});
        }
        Long l2 = this.selectedStartItem;
        if (l2 == null) {
            return context.getString(R.string.mtrl_picker_range_header_only_end_selected, new Object[]{DateStrings.getDateString(l.longValue())});
        }
        Pair dateRangeString = DateStrings.getDateRangeString(l2, l);
        return context.getString(R.string.mtrl_picker_range_header_selected, new Object[]{dateRangeString.first, dateRangeString.second});
    }

    public int getDefaultTitleResId() {
        return R.string.mtrl_picker_range_header_title;
    }

    public View onCreateTextInputView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle, CalendarConstraints calendarConstraints, @NonNull OnSelectionChangedListener<Pair<Long, Long>> onSelectionChangedListener) {
        RangeDateSelector rangeDateSelector = this;
        View inflate = layoutInflater.inflate(R.layout.mtrl_picker_text_input_date_range, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(R.id.mtrl_picker_text_input_range_start);
        TextInputLayout textInputLayout2 = (TextInputLayout) inflate.findViewById(R.id.mtrl_picker_text_input_range_end);
        View editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (ManufacturerUtils.isLGEDevice() || ManufacturerUtils.isSamsungDevice()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        rangeDateSelector.invalidRangeStartError = inflate.getResources().getString(R.string.mtrl_picker_invalid_range);
        DateFormat textInputFormat = UtcDates.getTextInputFormat();
        Long l = rangeDateSelector.selectedStartItem;
        if (l != null) {
            editText.setText(textInputFormat.format(l));
            rangeDateSelector.proposedTextStart = rangeDateSelector.selectedStartItem;
        }
        l = rangeDateSelector.selectedEndItem;
        if (l != null) {
            editText2.setText(textInputFormat.format(l));
            rangeDateSelector.proposedTextEnd = rangeDateSelector.selectedEndItem;
        }
        String textInputHint = UtcDates.getTextInputHint(inflate.getResources(), textInputFormat);
        DateFormat dateFormat = textInputFormat;
        CalendarConstraints calendarConstraints2 = calendarConstraints;
        final TextInputLayout textInputLayout3 = textInputLayout;
        final TextInputLayout textInputLayout4 = textInputLayout2;
        AnonymousClass1 anonymousClass1 = r0;
        final OnSelectionChangedListener<Pair<Long, Long>> onSelectionChangedListener2 = onSelectionChangedListener;
        AnonymousClass1 anonymousClass12 = new DateFormatTextWatcher(textInputHint, dateFormat, textInputLayout, calendarConstraints2) {
            void onValidDate(@Nullable Long l) {
                RangeDateSelector.this.proposedTextStart = l;
                RangeDateSelector.this.updateIfValidTextProposal(textInputLayout3, textInputLayout4, onSelectionChangedListener2);
            }

            void onInvalidDate() {
                RangeDateSelector.this.proposedTextStart = null;
                RangeDateSelector.this.updateIfValidTextProposal(textInputLayout3, textInputLayout4, onSelectionChangedListener2);
            }
        };
        editText.addTextChangedListener(anonymousClass1);
        editText2.addTextChangedListener(new DateFormatTextWatcher(textInputHint, dateFormat, textInputLayout2, calendarConstraints2) {
            void onValidDate(@Nullable Long l) {
                RangeDateSelector.this.proposedTextEnd = l;
                RangeDateSelector.this.updateIfValidTextProposal(textInputLayout3, textInputLayout4, onSelectionChangedListener2);
            }

            void onInvalidDate() {
                RangeDateSelector.this.proposedTextEnd = null;
                RangeDateSelector.this.updateIfValidTextProposal(textInputLayout3, textInputLayout4, onSelectionChangedListener2);
            }
        });
        ViewUtils.requestFocusAndShowKeyboard(editText);
        return inflate;
    }

    private void updateIfValidTextProposal(@NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2, @NonNull OnSelectionChangedListener<Pair<Long, Long>> onSelectionChangedListener) {
        Long l = this.proposedTextStart;
        if (l != null) {
            if (this.proposedTextEnd != null) {
                if (isValidRange(l.longValue(), this.proposedTextEnd.longValue())) {
                    this.selectedStartItem = this.proposedTextStart;
                    this.selectedEndItem = this.proposedTextEnd;
                    onSelectionChangedListener.onSelectionChanged(getSelection());
                } else {
                    setInvalidRange(textInputLayout, textInputLayout2);
                }
                return;
            }
        }
        clearInvalidRange(textInputLayout, textInputLayout2);
    }

    private void clearInvalidRange(@NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.invalidRangeStartError.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() != null) {
            if (ConstantUtils.PLACEHOLDER_STR_ONE.contentEquals(textInputLayout2.getError()) != null) {
                textInputLayout2.setError(null);
            }
        }
    }

    private void setInvalidRange(@NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.invalidRangeStartError);
        textInputLayout2.setError(ConstantUtils.PLACEHOLDER_STR_ONE);
    }

    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeValue(this.selectedStartItem);
        parcel.writeValue(this.selectedEndItem);
    }
}
