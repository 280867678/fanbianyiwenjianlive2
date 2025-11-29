package tencent.p090c7;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.util.Arrays;
import tencent.p186f7.C1883i;
import tencent.p217g7.AbstractC2140a;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.b */
/* loaded from: classes.dex */
public final class C1255b extends AbstractC2140a {

    /* renamed from: a */
    public final int f6595a;

    /* renamed from: b */
    public final int f6596b;

    /* renamed from: c */
    public final PendingIntent f6597c;

    /* renamed from: d */
    public final String f6598d;

    /* renamed from: e */
    public static final C1255b f6594e = new C1255b(0);
    public static final Parcelable.Creator<C1255b> CREATOR = new C1261h();

    public C1255b(int i) {
        this.f6595a = 1;
        this.f6596b = i;
        this.f6597c = null;
        this.f6598d = null;
    }

    public C1255b(int i, int i2, PendingIntent pendingIntent, String str) {
        this.f6595a = i;
        this.f6596b = i2;
        this.f6597c = pendingIntent;
        this.f6598d = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1255b)) {
            return false;
        }
        C1255b bVar = (C1255b) obj;
        return this.f6596b == bVar.f6596b && C5817h0.m2515G(this.f6597c, bVar.f6597c) && C5817h0.m2515G(this.f6598d, bVar.f6598d);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6596b), this.f6597c, this.f6598d});
    }

    public String toString() {
        String str;
        C1883i iVar = new C1883i(this);
        int i = this.f6596b;
        if (i == 99) {
            str = "UNFINISHED";
        } else if (i != 1500) {
            switch (i) {
                case -1:
                    str = "UNKNOWN";
                    break;
                case 0:
                    str = "SUCCESS";
                    break;
                case 1:
                    str = "SERVICE_MISSING";
                    break;
                case 2:
                    str = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    str = "SERVICE_DISABLED";
                    break;
                case 4:
                    str = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    str = "INVALID_ACCOUNT";
                    break;
                case 6:
                    str = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    str = "NETWORK_ERROR";
                    break;
                case 8:
                    str = "INTERNAL_ERROR";
                    break;
                case 9:
                    str = "SERVICE_INVALID";
                    break;
                case 10:
                    str = "DEVELOPER_ERROR";
                    break;
                case 11:
                    str = "LICENSE_CHECK_FAILED";
                    break;
                default:
                    switch (i) {
                        case 13:
                            str = "CANCELED";
                            break;
                        case 14:
                            str = "TIMEOUT";
                            break;
                        case 15:
                            str = "INTERRUPTED";
                            break;
                        case 16:
                            str = "API_UNAVAILABLE";
                            break;
                        case 17:
                            str = "SIGN_IN_FAILED";
                            break;
                        case 18:
                            str = "SERVICE_UPDATING";
                            break;
                        case 19:
                            str = "SERVICE_MISSING_PERMISSION";
                            break;
                        case 20:
                            str = "RESTRICTED_PROFILE";
                            break;
                        case 21:
                            str = "API_VERSION_UPDATE_REQUIRED";
                            break;
                        case 22:
                            str = "RESOLUTION_ACTIVITY_NOT_FOUND";
                            break;
                        case 23:
                            str = "API_DISABLED";
                            break;
                        case 24:
                            str = "API_DISABLED_FOR_CONNECTION";
                            break;
                        default:
                            StringBuilder sb = new StringBuilder(31);
                            sb.append("UNKNOWN_ERROR_CODE(");
                            sb.append(i);
                            sb.append(")");
                            str = sb.toString();
                            break;
                    }
            }
        } else {
            str = "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        iVar.m8668a("statusCode", str);
        iVar.m8668a(UMCommonContent.f4387y, this.f6597c);
        iVar.m8668a("message", this.f6598d);
        return iVar.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        int i2 = this.f6595a;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        int i3 = this.f6596b;
        parcel.writeInt(262146);
        parcel.writeInt(i3);
        C5817h0.m2435n0(parcel, 3, this.f6597c, i, false);
        C5817h0.m2432o0(parcel, 4, this.f6598d, false);
        C5817h0.m2508J0(parcel, r0);
    }

    public C1255b(int i, PendingIntent pendingIntent) {
        this.f6595a = 1;
        this.f6596b = i;
        this.f6597c = pendingIntent;
        this.f6598d = null;
    }
}
