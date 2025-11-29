package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.SubMenuBuilder;
import com.google.android.material.badge.BadgeUtils;
import com.google.android.material.internal.ParcelableSparseArray;

/* loaded from: classes.dex */
public class NavigationBarPresenter implements MenuPresenter {

    /* renamed from: a */
    public MenuBuilder f23165a;

    /* renamed from: b */
    public NavigationBarMenuView f23166b;

    /* renamed from: c */
    public boolean f23167c = false;

    /* renamed from: d */
    public int f23168d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.material.navigation.NavigationBarPresenter.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NonNull
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NonNull
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        public int f23169a;
        @Nullable

        /* renamed from: b */
        public ParcelableSparseArray f23170b;

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            parcel.writeInt(this.f23169a);
            parcel.writeParcelable(this.f23170b, 0);
        }

        public SavedState(@NonNull Parcel parcel) {
            this.f23169a = parcel.readInt();
            this.f23170b = (ParcelableSparseArray) parcel.readParcelable(SavedState.class.getClassLoader());
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20434a(@Nullable MenuBuilder menuBuilder, boolean z) {
    }

    /* renamed from: a */
    public void m20432a(@NonNull NavigationBarMenuView navigationBarMenuView) {
        this.f23166b = navigationBarMenuView;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo20435a(@Nullable MenuBuilder menuBuilder, @Nullable MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo20433a(@Nullable SubMenuBuilder subMenuBuilder) {
        return false;
    }

    /* renamed from: b */
    public void m20428b(boolean z) {
        this.f23167c = z;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo20430b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo20429b(@Nullable MenuBuilder menuBuilder, @Nullable MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
        return this.f23168d;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20437a(@NonNull Context context, @NonNull MenuBuilder menuBuilder) {
        this.f23165a = menuBuilder;
        this.f23166b.mo20446a(this.f23165a);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20431a(boolean z) {
        if (!this.f23167c) {
            if (z) {
                this.f23166b.m20449a();
            } else {
                this.f23166b.m20441c();
            }
        }
    }

    /* renamed from: a */
    public void m20438a(int i) {
        this.f23168d = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    @NonNull
    /* renamed from: a */
    public Parcelable mo20439a() {
        SavedState savedState = new SavedState();
        savedState.f23169a = this.f23166b.getSelectedItemId();
        savedState.f23170b = BadgeUtils.m21618a(this.f23166b.getBadgeDrawables());
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20436a(@NonNull Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f23166b.m20440c(savedState.f23169a);
            this.f23166b.setBadgeDrawables(BadgeUtils.m21620a(this.f23166b.getContext(), savedState.f23170b));
        }
    }
}
