package com.google.android.material.textfield;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.customview.view.AbsSavedState;
import com.alipay.sdk.util.i;

class TextInputLayout$SavedState extends AbsSavedState {
    public static final Creator<TextInputLayout$SavedState> CREATOR = new TextInputLayout$SavedState$1();
    @Nullable
    CharSequence error;
    boolean isEndIconChecked;

    TextInputLayout$SavedState(Parcelable parcelable) {
        super(parcelable);
    }

    TextInputLayout$SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.error = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        classLoader = true;
        if (parcel.readInt() != 1) {
            classLoader = null;
        }
        this.isEndIconChecked = classLoader;
    }

    public void writeToParcel(@NonNull Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        TextUtils.writeToParcel(this.error, parcel, i);
        parcel.writeInt(this.isEndIconChecked);
    }

    @NonNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TextInputLayout.SavedState{");
        stringBuilder.append(Integer.toHexString(System.identityHashCode(this)));
        stringBuilder.append(" error=");
        stringBuilder.append(this.error);
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }
}
