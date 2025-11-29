package com.google.android.material.bottomnavigation;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.customview.view.AbsSavedState;

class BottomNavigationView$SavedState extends AbsSavedState {
    public static final Creator<BottomNavigationView$SavedState> CREATOR = new BottomNavigationView$SavedState$1();
    @Nullable
    Bundle menuPresenterState;

    public BottomNavigationView$SavedState(Parcelable parcelable) {
        super(parcelable);
    }

    public BottomNavigationView$SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            classLoader = BottomNavigationView$SavedState.class.getClassLoader();
        }
        readFromParcel(parcel, classLoader);
    }

    public void writeToParcel(@NonNull Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeBundle(this.menuPresenterState);
    }

    private void readFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
        this.menuPresenterState = parcel.readBundle(classLoader);
    }
}
