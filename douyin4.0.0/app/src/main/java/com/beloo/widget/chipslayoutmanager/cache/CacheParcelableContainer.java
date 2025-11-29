package com.beloo.widget.chipslayoutmanager.cache;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedList;
import java.util.NavigableSet;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class CacheParcelableContainer implements Parcelable {
    public static final Parcelable.Creator<CacheParcelableContainer> CREATOR = new Parcelable.Creator<CacheParcelableContainer>() { // from class: com.beloo.widget.chipslayoutmanager.cache.CacheParcelableContainer.1
        /* renamed from: a */
        public CacheParcelableContainer createFromParcel(Parcel parcel) {
            return new CacheParcelableContainer(parcel);
        }

        /* renamed from: a */
        public CacheParcelableContainer[] newArray(int i) {
            return new CacheParcelableContainer[i];
        }
    };

    /* renamed from: a */
    private NavigableSet<Integer> f11897a;

    /* renamed from: b */
    private NavigableSet<Integer> f11898b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CacheParcelableContainer(NavigableSet<Integer> navigableSet, NavigableSet<Integer> navigableSet2) {
        this.f11897a = new TreeSet();
        this.f11898b = new TreeSet();
        this.f11897a = navigableSet;
        this.f11898b = navigableSet2;
    }

    private CacheParcelableContainer(Parcel parcel) {
        this.f11897a = new TreeSet();
        this.f11898b = new TreeSet();
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        parcel.readList(linkedList, Integer.class.getClassLoader());
        parcel.readList(linkedList2, Integer.class.getClassLoader());
        this.f11897a = new TreeSet(linkedList);
        this.f11898b = new TreeSet(linkedList2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        LinkedList linkedList = new LinkedList(this.f11897a);
        LinkedList linkedList2 = new LinkedList(this.f11898b);
        parcel.writeList(linkedList);
        parcel.writeList(linkedList2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public NavigableSet<Integer> m32018a() {
        return this.f11897a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public NavigableSet<Integer> m32017b() {
        return this.f11898b;
    }
}
