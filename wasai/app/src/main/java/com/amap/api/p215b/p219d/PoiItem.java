package com.amap.api.p215b.p219d;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p225j.IndoorData;
import com.amap.api.p215b.p225j.Photo;
import com.amap.api.p215b.p225j.PoiItemExtension;
import com.amap.api.p215b.p225j.SubPoiItem;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.d.c */
/* loaded from: classes.dex */
public class PoiItem implements Parcelable {
    public static final Parcelable.Creator<PoiItem> CREATOR = new Parcelable.Creator<PoiItem>() { // from class: com.amap.api.b.d.c.1
        /* renamed from: a */
        public PoiItem createFromParcel(Parcel parcel) {
            return new PoiItem(parcel);
        }

        /* renamed from: a */
        public PoiItem[] newArray(int i) {
            return new PoiItem[i];
        }
    };

    /* renamed from: A */
    private String f11482A;

    /* renamed from: B */
    private String f11483B;

    /* renamed from: a */
    private String f11484a;

    /* renamed from: b */
    private String f11485b;

    /* renamed from: c */
    private String f11486c;

    /* renamed from: d */
    private String f11487d;

    /* renamed from: e */
    private String f11488e;

    /* renamed from: f */
    private int f11489f;

    /* renamed from: g */
    private final LatLonPoint f11490g;

    /* renamed from: h */
    private final String f11491h;

    /* renamed from: i */
    private final String f11492i;

    /* renamed from: j */
    private LatLonPoint f11493j;

    /* renamed from: k */
    private LatLonPoint f11494k;

    /* renamed from: l */
    private String f11495l;

    /* renamed from: m */
    private String f11496m;

    /* renamed from: n */
    private String f11497n;

    /* renamed from: o */
    private String f11498o;

    /* renamed from: p */
    private String f11499p;

    /* renamed from: q */
    private String f11500q;

    /* renamed from: r */
    private String f11501r;

    /* renamed from: s */
    private boolean f11502s;

    /* renamed from: t */
    private IndoorData f11503t;

    /* renamed from: u */
    private String f11504u;

    /* renamed from: v */
    private String f11505v;

    /* renamed from: w */
    private String f11506w;

    /* renamed from: x */
    private List<SubPoiItem> f11507x;

    /* renamed from: y */
    private List<Photo> f11508y;

    /* renamed from: z */
    private PoiItemExtension f11509z;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PoiItem(String str, LatLonPoint bVar, String str2, String str3) {
        this.f11488e = "";
        this.f11489f = -1;
        this.f11507x = new ArrayList();
        this.f11508y = new ArrayList();
        this.f11484a = str;
        this.f11490g = bVar;
        this.f11491h = str2;
        this.f11492i = str3;
    }

    /* renamed from: a */
    public void m13031a(String str) {
        this.f11505v = str;
    }

    /* renamed from: b */
    public void m13026b(String str) {
        this.f11501r = str;
    }

    /* renamed from: a */
    public String m13036a() {
        return this.f11500q;
    }

    /* renamed from: c */
    public void m13023c(String str) {
        this.f11500q = str;
    }

    /* renamed from: d */
    public void m13022d(String str) {
        this.f11499p = str;
    }

    /* renamed from: e */
    public void m13021e(String str) {
        this.f11488e = str;
    }

    /* renamed from: f */
    public void m13020f(String str) {
        this.f11485b = str;
    }

    /* renamed from: g */
    public void m13019g(String str) {
        this.f11486c = str;
    }

    /* renamed from: a */
    public void m13035a(int i) {
        this.f11489f = i;
    }

    /* renamed from: b */
    public String m13028b() {
        return this.f11491h;
    }

    /* renamed from: c */
    public String m13024c() {
        return this.f11492i;
    }

    /* renamed from: h */
    public void m13018h(String str) {
        this.f11487d = str;
    }

    /* renamed from: a */
    public void m13034a(LatLonPoint bVar) {
        this.f11493j = bVar;
    }

    /* renamed from: b */
    public void m13027b(LatLonPoint bVar) {
        this.f11494k = bVar;
    }

    /* renamed from: i */
    public void m13017i(String str) {
        this.f11495l = str;
    }

    /* renamed from: j */
    public void m13016j(String str) {
        this.f11496m = str;
    }

    /* renamed from: k */
    public void m13015k(String str) {
        this.f11497n = str;
    }

    /* renamed from: l */
    public void m13014l(String str) {
        this.f11498o = str;
    }

    /* renamed from: a */
    public void m13029a(boolean z) {
        this.f11502s = z;
    }

    /* renamed from: m */
    public void m13013m(String str) {
        this.f11504u = str;
    }

    /* renamed from: n */
    public void m13012n(String str) {
        this.f11506w = str;
    }

    /* renamed from: a */
    public void m13030a(List<SubPoiItem> list) {
        this.f11507x = list;
    }

    /* renamed from: a */
    public void m13033a(IndoorData aVar) {
        this.f11503t = aVar;
    }

    /* renamed from: b */
    public void m13025b(List<Photo> list) {
        this.f11508y = list;
    }

    /* renamed from: a */
    public void m13032a(PoiItemExtension cVar) {
        this.f11509z = cVar;
    }

    /* renamed from: o */
    public void m13011o(String str) {
        this.f11482A = str;
    }

    /* renamed from: p */
    public void m13010p(String str) {
        this.f11483B = str;
    }

    protected PoiItem(Parcel parcel) {
        this.f11488e = "";
        this.f11489f = -1;
        this.f11507x = new ArrayList();
        this.f11508y = new ArrayList();
        this.f11484a = parcel.readString();
        this.f11486c = parcel.readString();
        this.f11485b = parcel.readString();
        this.f11488e = parcel.readString();
        this.f11489f = parcel.readInt();
        this.f11490g = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f11491h = parcel.readString();
        this.f11492i = parcel.readString();
        this.f11487d = parcel.readString();
        this.f11493j = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f11494k = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f11495l = parcel.readString();
        this.f11496m = parcel.readString();
        this.f11497n = parcel.readString();
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.f11502s = zArr[0];
        this.f11498o = parcel.readString();
        this.f11499p = parcel.readString();
        this.f11500q = parcel.readString();
        this.f11501r = parcel.readString();
        this.f11504u = parcel.readString();
        this.f11505v = parcel.readString();
        this.f11506w = parcel.readString();
        this.f11507x = parcel.readArrayList(SubPoiItem.class.getClassLoader());
        this.f11503t = (IndoorData) parcel.readValue(IndoorData.class.getClassLoader());
        this.f11508y = parcel.createTypedArrayList(Photo.CREATOR);
        this.f11509z = (PoiItemExtension) parcel.readParcelable(PoiItemExtension.class.getClassLoader());
        this.f11482A = parcel.readString();
        this.f11483B = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11484a);
        parcel.writeString(this.f11486c);
        parcel.writeString(this.f11485b);
        parcel.writeString(this.f11488e);
        parcel.writeInt(this.f11489f);
        parcel.writeValue(this.f11490g);
        parcel.writeString(this.f11491h);
        parcel.writeString(this.f11492i);
        parcel.writeString(this.f11487d);
        parcel.writeValue(this.f11493j);
        parcel.writeValue(this.f11494k);
        parcel.writeString(this.f11495l);
        parcel.writeString(this.f11496m);
        parcel.writeString(this.f11497n);
        parcel.writeBooleanArray(new boolean[]{this.f11502s});
        parcel.writeString(this.f11498o);
        parcel.writeString(this.f11499p);
        parcel.writeString(this.f11500q);
        parcel.writeString(this.f11501r);
        parcel.writeString(this.f11504u);
        parcel.writeString(this.f11505v);
        parcel.writeString(this.f11506w);
        parcel.writeList(this.f11507x);
        parcel.writeValue(this.f11503t);
        parcel.writeTypedList(this.f11508y);
        parcel.writeParcelable(this.f11509z, i);
        parcel.writeString(this.f11482A);
        parcel.writeString(this.f11483B);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PoiItem cVar = (PoiItem) obj;
        String str = this.f11484a;
        if (str == null) {
            if (cVar.f11484a != null) {
                return false;
            }
        } else if (!str.equals(cVar.f11484a)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.f11484a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return this.f11491h;
    }
}
