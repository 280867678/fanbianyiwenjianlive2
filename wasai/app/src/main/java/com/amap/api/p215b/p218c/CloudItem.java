package com.amap.api.p215b.p218c;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.amap.api.b.c.a */
/* loaded from: classes.dex */
public class CloudItem implements Parcelable {
    public static final Parcelable.Creator<CloudItem> CREATOR = new Parcelable.Creator<CloudItem>() { // from class: com.amap.api.b.c.a.1
        /* renamed from: a */
        public CloudItem createFromParcel(Parcel parcel) {
            return new CloudItem(parcel);
        }

        /* renamed from: a */
        public CloudItem[] newArray(int i) {
            return new CloudItem[i];
        }
    };

    /* renamed from: a */
    protected final LatLonPoint f11467a;

    /* renamed from: b */
    protected final String f11468b;

    /* renamed from: c */
    protected final String f11469c;

    /* renamed from: d */
    private String f11470d;

    /* renamed from: e */
    private int f11471e;

    /* renamed from: f */
    private String f11472f;

    /* renamed from: g */
    private String f11473g;

    /* renamed from: h */
    private HashMap<String, String> f11474h = new HashMap<>();

    /* renamed from: i */
    private List<Object> f11475i = new ArrayList();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CloudItem(Parcel parcel) {
        this.f11471e = -1;
        this.f11470d = parcel.readString();
        this.f11471e = parcel.readInt();
        this.f11467a = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f11468b = parcel.readString();
        this.f11469c = parcel.readString();
        this.f11472f = parcel.readString();
        this.f11473g = parcel.readString();
        parcel.readMap(this.f11474h, HashMap.class.getClassLoader());
        parcel.readList(this.f11475i, getClass().getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11470d);
        parcel.writeInt(this.f11471e);
        parcel.writeValue(this.f11467a);
        parcel.writeString(this.f11468b);
        parcel.writeString(this.f11469c);
        parcel.writeString(this.f11472f);
        parcel.writeString(this.f11473g);
        parcel.writeMap(this.f11474h);
        parcel.writeList(this.f11475i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CloudItem)) {
            return false;
        }
        CloudItem aVar = (CloudItem) obj;
        String str = this.f11470d;
        if (str == null) {
            if (aVar.f11470d != null) {
                return false;
            }
        } else if (!str.equals(aVar.f11470d)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.f11470d;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return this.f11468b;
    }
}
