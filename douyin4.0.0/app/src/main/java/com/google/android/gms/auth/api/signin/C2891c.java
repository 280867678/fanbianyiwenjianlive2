package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.auth.api.signin.c */
/* loaded from: classes.dex */
public final class C2891c implements Parcelable.Creator<GoogleSignInAccount> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleSignInAccount[] newArray(int i) {
        return new GoogleSignInAccount[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleSignInAccount createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m21381b(parcel);
        String str = null;
        long j = 0;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Uri uri = null;
        String str5 = null;
        String str6 = null;
        ArrayList arrayList = null;
        String str7 = null;
        String str8 = null;
        int i = 0;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m21387a(parcel);
            switch (SafeParcelReader.m21388a(a)) {
                case 1:
                    i = SafeParcelReader.m21371h(parcel, a);
                    break;
                case 2:
                    str = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 3:
                    str2 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 4:
                    str3 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 5:
                    str4 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 6:
                    uri = (Uri) SafeParcelReader.m21383a(parcel, a, Uri.CREATOR);
                    break;
                case 7:
                    str5 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 8:
                    j = SafeParcelReader.m21369j(parcel, a);
                    break;
                case 9:
                    str6 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 10:
                    arrayList = SafeParcelReader.m21375d(parcel, a, Scope.CREATOR);
                    break;
                case 11:
                    str7 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 12:
                    str8 = SafeParcelReader.m21361r(parcel, a);
                    break;
                default:
                    SafeParcelReader.m21380b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m21389Z(parcel, b);
        return new GoogleSignInAccount(i, str, str2, str3, str4, uri, str5, j, str6, arrayList, str7, str8);
    }
}
