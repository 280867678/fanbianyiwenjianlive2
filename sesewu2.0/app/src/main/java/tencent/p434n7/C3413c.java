package tencent.p434n7;

import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.n7.c */
/* loaded from: classes.dex */
public final class C3413c {

    /* renamed from: a */
    public static final /* synthetic */ int f14670a = 0;

    static {
        C3413c.class.getClassLoader();
    }

    /* renamed from: a */
    public static <T extends Parcelable> T m6823a(Parcel parcel, Parcelable.Creator<T> creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return creator.createFromParcel(parcel);
    }

    /* renamed from: b */
    public static void m6822b(Parcel parcel, IInterface iInterface) {
        if (iInterface == null) {
            parcel.writeStrongBinder(null);
        } else {
            parcel.writeStrongBinder(iInterface.asBinder());
        }
    }
}
