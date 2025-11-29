package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.view.menu.r;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class BottomNavigationPresenter implements m {
    private f o0;
    private BottomNavigationMenuView p0;
    private boolean q0 = false;
    private int r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int o0;

        /* loaded from: classes.dex */
        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            parcel.writeInt(this.o0);
        }

        SavedState(Parcel parcel) {
            this.o0 = parcel.readInt();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(f fVar, boolean z) {
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(m.a aVar) {
    }

    public void a(BottomNavigationMenuView bottomNavigationMenuView) {
        this.p0 = bottomNavigationMenuView;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean a(f fVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean a(r rVar) {
        return false;
    }

    public void b(boolean z) {
        this.q0 = z;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean b(f fVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable c() {
        SavedState savedState = new SavedState();
        savedState.o0 = this.p0.getSelectedItemId();
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(Context context, f fVar) {
        this.o0 = fVar;
        this.p0.a(this.o0);
    }

    @Override // androidx.appcompat.view.menu.m
    public n a(ViewGroup viewGroup) {
        return this.p0;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(boolean z) {
        if (!this.q0) {
            if (z) {
                this.p0.a();
            } else {
                this.p0.c();
            }
        }
    }

    public void a(int i) {
        this.r0 = i;
    }

    @Override // androidx.appcompat.view.menu.m
    public int a() {
        return this.r0;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.p0.b(((SavedState) parcelable).o0);
        }
    }
}
