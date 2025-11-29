package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class ActivityResult implements Parcelable {
    @NonNull
    public static final Parcelable.Creator<ActivityResult> CREATOR = new Parcelable.Creator<ActivityResult>() { // from class: androidx.activity.result.ActivityResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ActivityResult createFromParcel(@NonNull Parcel parcel) {
            return new ActivityResult(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ActivityResult[] newArray(int i) {
            return new ActivityResult[i];
        }
    };

    /* renamed from: a */
    public final int f55a;
    @Nullable

    /* renamed from: b */
    public final Intent f56b;

    public ActivityResult(int i, @Nullable Intent intent) {
        this.f55a = i;
        this.f56b = intent;
    }

    @Nullable
    /* renamed from: a */
    public Intent m42777a() {
        return this.f56b;
    }

    /* renamed from: b */
    public int m42775b() {
        return this.f55a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + m42776a(this.f55a) + ", data=" + this.f56b + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeInt(this.f55a);
        parcel.writeInt(this.f56b == null ? 0 : 1);
        Intent intent = this.f56b;
        if (intent != null) {
            intent.writeToParcel(parcel, i);
        }
    }

    @NonNull
    /* renamed from: a */
    public static String m42776a(int i) {
        return i != -1 ? i != 0 ? String.valueOf(i) : "RESULT_CANCELED" : "RESULT_OK";
    }

    public ActivityResult(Parcel parcel) {
        this.f55a = parcel.readInt();
        this.f56b = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
