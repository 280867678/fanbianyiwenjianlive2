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
    private AnchorViewState f11744a;

    /* renamed from: b */
    private SparseArray<Object> f11745b;

    /* renamed from: c */
    private SparseArray<Object> f11746c;

    /* renamed from: d */
    private int f11747d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ParcelableContainer() {
        this.f11745b = new SparseArray<>();
        this.f11746c = new SparseArray<>();
        this.f11746c.put(1, 0);
        this.f11746c.put(2, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32254a(AnchorViewState anchorViewState) {
        this.f11744a = anchorViewState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AnchorViewState m32258a() {
        return this.f11744a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m32253b() {
        return this.f11747d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32257a(int i) {
        this.f11747d = i;
    }

    private ParcelableContainer(Parcel parcel) {
        this.f11745b = new SparseArray<>();
        this.f11746c = new SparseArray<>();
        this.f11744a = AnchorViewState.CREATOR.createFromParcel(parcel);
        this.f11745b = parcel.readSparseArray(CacheParcelableContainer.class.getClassLoader());
        this.f11746c = parcel.readSparseArray(Integer.class.getClassLoader());
        this.f11747d = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        this.f11744a.writeToParcel(parcel, i);
        parcel.writeSparseArray(this.f11745b);
        parcel.writeSparseArray(this.f11746c);
        parcel.writeInt(this.f11747d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32256a(int i, Parcelable parcelable) {
        this.f11745b.put(i, parcelable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32255a(int i, @Nullable Integer num) {
        this.f11746c.put(i, num);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: b */
    public Parcelable m32252b(int i) {
        return (Parcelable) this.f11745b.get(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @IntRange(from = 0)
    @Nullable
    /* renamed from: c */
    public Integer m32251c(int i) {
        return (Integer) this.f11746c.get(i);
    }
}
