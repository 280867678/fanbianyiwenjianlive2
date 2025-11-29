package tencent.p587s5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import tencent.p525q5.Metadata;
import tencent.p679v4.Format;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.s5.a */
/* loaded from: classes.dex */
public final class EventMessage implements Metadata.AbstractC4477b {
    public static final Parcelable.Creator<EventMessage> CREATOR = new C5256a();

    /* renamed from: g */
    public static final Format f20111g;

    /* renamed from: h */
    public static final Format f20112h;

    /* renamed from: a */
    public final String f20113a;

    /* renamed from: b */
    public final String f20114b;

    /* renamed from: c */
    public final long f20115c;

    /* renamed from: d */
    public final long f20116d;

    /* renamed from: e */
    public final byte[] f20117e;

    /* renamed from: f */
    public int f20118f;

    /* compiled from: EventMessage.java */
    /* renamed from: tencent.s5.a$a */
    /* loaded from: classes.dex */
    public class C5256a implements Parcelable.Creator<EventMessage> {
        @Override // android.os.Parcelable.Creator
        public EventMessage createFromParcel(Parcel parcel) {
            return new EventMessage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public EventMessage[] newArray(int i) {
            return new EventMessage[i];
        }
    }

    static {
        Format.C5784b bVar = new Format.C5784b();
        bVar.f22234k = "application/id3";
        f20111g = bVar.m2579a();
        Format.C5784b bVar2 = new Format.C5784b();
        bVar2.f22234k = "application/x-scte35";
        f20112h = bVar2.m2579a();
    }

    public EventMessage(String str, String str2, long j, long j2, byte[] bArr) {
        this.f20113a = str;
        this.f20114b = str2;
        this.f20115c = j;
        this.f20116d = j2;
        this.f20117e = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EventMessage.class != obj.getClass()) {
            return false;
        }
        EventMessage aVar = (EventMessage) obj;
        return this.f20115c == aVar.f20115c && this.f20116d == aVar.f20116d && C6958m0.m628a(this.f20113a, aVar.f20113a) && C6958m0.m628a(this.f20114b, aVar.f20114b) && Arrays.equals(this.f20117e, aVar.f20117e);
    }

    public int hashCode() {
        if (this.f20118f == 0) {
            String str = this.f20113a;
            int i = 0;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f20114b;
            if (str2 != null) {
                i = str2.hashCode();
            }
            long j = this.f20115c;
            long j2 = this.f20116d;
            this.f20118f = Arrays.hashCode(this.f20117e) + ((((((hashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        }
        return this.f20118f;
    }

    @Override // tencent.p525q5.Metadata.AbstractC4477b
    /* renamed from: m */
    public Format mo3585m() {
        String str = this.f20113a;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1468477611:
                if (str.equals("urn:scte:scte35:2014:bin")) {
                    c = 0;
                    break;
                }
                break;
            case -795945609:
                if (str.equals("https://aomedia.org/emsg/ID3")) {
                    c = 1;
                    break;
                }
                break;
            case 1303648457:
                if (str.equals("https://developer.apple.com/streaming/emsg-id3")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return f20112h;
            case 1:
            case 2:
                return f20111g;
            default:
                return null;
        }
    }

    @Override // tencent.p525q5.Metadata.AbstractC4477b
    /* renamed from: r */
    public byte[] mo3584r() {
        if (mo3585m() != null) {
            return this.f20117e;
        }
        return null;
    }

    public String toString() {
        String str = this.f20113a;
        long j = this.f20116d;
        long j2 = this.f20115c;
        String str2 = this.f20114b;
        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + String.valueOf(str).length() + 79);
        sb.append("EMSG: scheme=");
        sb.append(str);
        sb.append(", id=");
        sb.append(j);
        sb.append(", durationMs=");
        sb.append(j2);
        sb.append(", value=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f20113a);
        parcel.writeString(this.f20114b);
        parcel.writeLong(this.f20115c);
        parcel.writeLong(this.f20116d);
        parcel.writeByteArray(this.f20117e);
    }

    public EventMessage(Parcel parcel) {
        String readString = parcel.readString();
        int i = C6958m0.f26345a;
        this.f20113a = readString;
        this.f20114b = parcel.readString();
        this.f20115c = parcel.readLong();
        this.f20116d = parcel.readLong();
        this.f20117e = parcel.createByteArray();
    }
}
