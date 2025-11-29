package p063c.p120j.p121a.p122a.p144k2.p148l;

import android.os.Parcel;
import android.os.Parcelable;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2137b;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.j.a.a.k2.l.b */
/* loaded from: classes.dex */
public final class C2157b implements C2134a.AbstractC2136b {
    public static final Parcelable.Creator<C2157b> CREATOR = new C2158a();

    /* renamed from: a */
    public final int f9275a;

    /* renamed from: b */
    public final String f9276b;

    /* renamed from: c */
    public final String f9277c;

    /* renamed from: d */
    public final String f9278d;

    /* renamed from: e */
    public final boolean f9279e;

    /* renamed from: f */
    public final int f9280f;

    /* renamed from: c.j.a.a.k2.l.b$a */
    /* loaded from: classes.dex */
    class C2158a implements Parcelable.Creator<C2157b> {
        C2158a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2157b createFromParcel(Parcel parcel) {
            return new C2157b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2157b[] newArray(int i) {
            return new C2157b[i];
        }
    }

    public C2157b(int i, String str, String str2, String str3, boolean z, int i2) {
        C2469f.m18571a(i2 == -1 || i2 > 0);
        this.f9275a = i;
        this.f9276b = str;
        this.f9277c = str2;
        this.f9278d = str3;
        this.f9279e = z;
        this.f9280f = i2;
    }

    C2157b(Parcel parcel) {
        this.f9275a = parcel.readInt();
        this.f9276b = parcel.readString();
        this.f9277c = parcel.readString();
        this.f9278d = parcel.readString();
        this.f9279e = C2500p0.m18449G0(parcel);
        this.f9280f = parcel.readInt();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0074  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2157b m19618n(Map<String, List<String>> map) {
        boolean z;
        int i;
        List<String> list;
        String str;
        List<String> list2;
        String str2;
        List<String> list3;
        String str3;
        List<String> list4;
        boolean z2;
        List<String> list5;
        int i2;
        List<String> list6 = map.get("icy-br");
        int i3 = -1;
        boolean z3 = true;
        if (list6 != null) {
            String str4 = list6.get(0);
            try {
                i2 = Integer.parseInt(str4) * IjkMediaCodecInfo.RANK_MAX;
                if (i2 > 0) {
                    z = true;
                } else {
                    try {
                        String valueOf = String.valueOf(str4);
                        C2509u.m18303h("IcyHeaders", valueOf.length() != 0 ? "Invalid bitrate: ".concat(valueOf) : new String("Invalid bitrate: "));
                        z = false;
                        i2 = -1;
                    } catch (NumberFormatException unused) {
                        String valueOf2 = String.valueOf(str4);
                        C2509u.m18303h("IcyHeaders", valueOf2.length() != 0 ? "Invalid bitrate header: ".concat(valueOf2) : new String("Invalid bitrate header: "));
                        i = i2;
                        z = false;
                        list = map.get("icy-genre");
                        if (list == null) {
                        }
                        list2 = map.get("icy-name");
                        if (list2 == null) {
                        }
                        list3 = map.get("icy-url");
                        if (list3 == null) {
                        }
                        list4 = map.get("icy-pub");
                        if (list4 == null) {
                        }
                        list5 = map.get("icy-metaint");
                        if (list5 != null) {
                        }
                        if (z) {
                        }
                    }
                }
                i = i2;
            } catch (NumberFormatException unused2) {
                i2 = -1;
            }
        } else {
            z = false;
            i = -1;
        }
        list = map.get("icy-genre");
        if (list == null) {
            str = list.get(0);
            z = true;
        } else {
            str = null;
        }
        list2 = map.get("icy-name");
        if (list2 == null) {
            str2 = list2.get(0);
            z = true;
        } else {
            str2 = null;
        }
        list3 = map.get("icy-url");
        if (list3 == null) {
            str3 = list3.get(0);
            z = true;
        } else {
            str3 = null;
        }
        list4 = map.get("icy-pub");
        if (list4 == null) {
            z2 = list4.get(0).equals(SdkVersion.MINI_VERSION);
            z = true;
        } else {
            z2 = false;
        }
        list5 = map.get("icy-metaint");
        if (list5 != null) {
            String str5 = list5.get(0);
            try {
                int parseInt = Integer.parseInt(str5);
                if (parseInt > 0) {
                    i3 = parseInt;
                } else {
                    try {
                        String valueOf3 = String.valueOf(str5);
                        C2509u.m18303h("IcyHeaders", valueOf3.length() != 0 ? "Invalid metadata interval: ".concat(valueOf3) : new String("Invalid metadata interval: "));
                        z3 = z;
                    } catch (NumberFormatException unused3) {
                        i3 = parseInt;
                        String valueOf4 = String.valueOf(str5);
                        C2509u.m18303h("IcyHeaders", valueOf4.length() != 0 ? "Invalid metadata interval: ".concat(valueOf4) : new String("Invalid metadata interval: "));
                        if (z) {
                        }
                    }
                }
                z = z3;
            } catch (NumberFormatException unused4) {
            }
        }
        if (z) {
            return new C2157b(i, str, str2, str3, z2, i3);
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2157b.class != obj.getClass()) {
            return false;
        }
        C2157b c2157b = (C2157b) obj;
        return this.f9275a == c2157b.f9275a && C2500p0.m18408b(this.f9276b, c2157b.f9276b) && C2500p0.m18408b(this.f9277c, c2157b.f9277c) && C2500p0.m18408b(this.f9278d, c2157b.f9278d) && this.f9279e == c2157b.f9279e && this.f9280f == c2157b.f9280f;
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: f */
    public /* synthetic */ C2545v0 mo12780f() {
        return C2137b.m19640b(this);
    }

    public int hashCode() {
        int i = (527 + this.f9275a) * 31;
        String str = this.f9276b;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9277c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9278d;
        if (str3 != null) {
            i2 = str3.hashCode();
        }
        return ((((hashCode2 + i2) * 31) + (this.f9279e ? 1 : 0)) * 31) + this.f9280f;
    }

    public String toString() {
        String str = this.f9277c;
        String str2 = this.f9276b;
        int i = this.f9275a;
        int i2 = this.f9280f;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 80 + String.valueOf(str2).length());
        sb.append("IcyHeaders: name=\"");
        sb.append(str);
        sb.append("\", genre=\"");
        sb.append(str2);
        sb.append("\", bitrate=");
        sb.append(i);
        sb.append(", metadataInterval=");
        sb.append(i2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9275a);
        parcel.writeString(this.f9276b);
        parcel.writeString(this.f9277c);
        parcel.writeString(this.f9278d);
        C2500p0.m18411Z0(parcel, this.f9279e);
        parcel.writeInt(this.f9280f);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: z */
    public /* synthetic */ byte[] mo12779z() {
        return C2137b.m19641a(this);
    }
}
