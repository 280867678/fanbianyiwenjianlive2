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
    public static final Parcelable.Creator<ParcelableContainer> CREATOR = new a();
    private AnchorViewState o0;
    private SparseArray<Object> p0;
    private SparseArray<Object> q0;
    private int r0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<ParcelableContainer> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParcelableContainer createFromParcel(Parcel parcel) {
            return new ParcelableContainer(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParcelableContainer[] newArray(int i) {
            return new ParcelableContainer[i];
        }
    }

    /* synthetic */ ParcelableContainer(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(AnchorViewState anchorViewState) {
        this.o0 = anchorViewState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.r0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(int i) {
        this.r0 = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        this.o0.writeToParcel(parcel, i);
        parcel.writeSparseArray(this.p0);
        parcel.writeSparseArray(this.q0);
        parcel.writeInt(this.r0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ParcelableContainer() {
        this.p0 = new SparseArray<>();
        this.q0 = new SparseArray<>();
        this.q0.put(1, 0);
        this.q0.put(2, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AnchorViewState a() {
        return this.o0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public Parcelable b(int i) {
        return (Parcelable) this.p0.get(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, Parcelable parcelable) {
        this.p0.put(i, parcelable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, @Nullable Integer num) {
        this.q0.put(i, num);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @IntRange(from = 0)
    @Nullable
    public Integer a(int i) {
        return (Integer) this.q0.get(i);
    }

    private ParcelableContainer(Parcel parcel) {
        this.p0 = new SparseArray<>();
        this.q0 = new SparseArray<>();
        this.o0 = AnchorViewState.CREATOR.createFromParcel(parcel);
        this.p0 = parcel.readSparseArray(CacheParcelableContainer.class.getClassLoader());
        this.q0 = parcel.readSparseArray(Integer.class.getClassLoader());
        this.r0 = parcel.readInt();
    }
}
