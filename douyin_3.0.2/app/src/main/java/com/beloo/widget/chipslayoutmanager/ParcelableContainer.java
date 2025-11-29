package com.beloo.widget.chipslayoutmanager;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.cache.CacheParcelableContainer;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ParcelableContainer implements Parcelable {
    public static final Parcelable.Creator<ParcelableContainer> CREATOR = new Parcelable.Creator<ParcelableContainer>() { // from class: com.beloo.widget.chipslayoutmanager.ParcelableContainer.1
        /* renamed from: a */
        public ParcelableContainer createFromParcel(Parcel parcel) {
            return new ParcelableContainer(parcel);
        }

        /* renamed from: a */
        public ParcelableContainer[] newArray(int i) {
            return new ParcelableContainer[i];
        }
    };

    /* renamed from: a */
    private AnchorViewState f10214a;

    /* renamed from: b */
    private SparseArray<Object> f10215b;

    /* renamed from: c */
    private SparseArray<Object> f10216c;

    /* renamed from: d */
    private int f10217d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ParcelableContainer() {
        this.f10215b = new SparseArray<>();
        this.f10216c = new SparseArray<>();
        this.f10216c.put(1, 0);
        this.f10216c.put(2, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28406a(AnchorViewState anchorViewState) {
        this.f10214a = anchorViewState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AnchorViewState m28410a() {
        return this.f10214a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m28405b() {
        return this.f10217d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28409a(int i) {
        this.f10217d = i;
    }

    private ParcelableContainer(Parcel parcel) {
        this.f10215b = new SparseArray<>();
        this.f10216c = new SparseArray<>();
        this.f10214a = AnchorViewState.CREATOR.createFromParcel(parcel);
        this.f10215b = parcel.readSparseArray(CacheParcelableContainer.class.getClassLoader());
        this.f10216c = parcel.readSparseArray(Integer.class.getClassLoader());
        this.f10217d = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        this.f10214a.writeToParcel(parcel, i);
        parcel.writeSparseArray(this.f10215b);
        parcel.writeSparseArray(this.f10216c);
        parcel.writeInt(this.f10217d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28408a(int i, Parcelable parcelable) {
        this.f10215b.put(i, parcelable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28407a(int i, @Nullable Integer num) {
        this.f10216c.put(i, num);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: b */
    public Parcelable m28404b(int i) {
        return (Parcelable) this.f10215b.get(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @IntRange(from = 0)
    @Nullable
    /* renamed from: c */
    public Integer m28403c(int i) {
        return (Integer) this.f10216c.get(i);
    }
}
