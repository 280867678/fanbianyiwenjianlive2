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
    private NavigableSet<Integer> f10367a;

    /* renamed from: b */
    private NavigableSet<Integer> f10368b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CacheParcelableContainer(NavigableSet<Integer> navigableSet, NavigableSet<Integer> navigableSet2) {
        this.f10367a = new TreeSet();
        this.f10368b = new TreeSet();
        this.f10367a = navigableSet;
        this.f10368b = navigableSet2;
    }

    private CacheParcelableContainer(Parcel parcel) {
        this.f10367a = new TreeSet();
        this.f10368b = new TreeSet();
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        parcel.readList(linkedList, Integer.class.getClassLoader());
        parcel.readList(linkedList2, Integer.class.getClassLoader());
        this.f10367a = new TreeSet(linkedList);
        this.f10368b = new TreeSet(linkedList2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        LinkedList linkedList = new LinkedList(this.f10367a);
        LinkedList linkedList2 = new LinkedList(this.f10368b);
        parcel.writeList(linkedList);
        parcel.writeList(linkedList2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public NavigableSet<Integer> m28169a() {
        return this.f10367a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public NavigableSet<Integer> m28168b() {
        return this.f10368b;
    }
}
