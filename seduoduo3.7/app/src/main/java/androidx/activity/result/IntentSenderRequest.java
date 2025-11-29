package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class IntentSenderRequest implements Parcelable {
    @NonNull
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new Parcelable.Creator<IntentSenderRequest>() { // from class: androidx.activity.result.IntentSenderRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IntentSenderRequest createFromParcel(Parcel parcel) {
            return new IntentSenderRequest(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IntentSenderRequest[] newArray(int i) {
            return new IntentSenderRequest[i];
        }
    };
    @NonNull

    /* renamed from: a */
    public final IntentSender f78a;
    @Nullable

    /* renamed from: b */
    public final Intent f79b;

    /* renamed from: c */
    public final int f80c;

    /* renamed from: d */
    public final int f81d;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public IntentSender f82a;

        /* renamed from: b */
        public Intent f83b;

        /* renamed from: c */
        public int f84c;

        /* renamed from: d */
        public int f85d;

        public Builder(@NonNull IntentSender intentSender) {
            this.f82a = intentSender;
        }

        @NonNull
        /* renamed from: a */
        public Builder m42753a(@Nullable Intent intent) {
            this.f83b = intent;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Builder m42754a(int i, int i2) {
            this.f85d = i;
            this.f84c = i2;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public IntentSenderRequest m42755a() {
            return new IntentSenderRequest(this.f82a, this.f83b, this.f84c, this.f85d);
        }
    }

    public IntentSenderRequest(@NonNull IntentSender intentSender, @Nullable Intent intent, int i, int i2) {
        this.f78a = intentSender;
        this.f79b = intent;
        this.f80c = i;
        this.f81d = i2;
    }

    @Nullable
    /* renamed from: a */
    public Intent m42759a() {
        return this.f79b;
    }

    /* renamed from: b */
    public int m42758b() {
        return this.f80c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: k */
    public int m42757k() {
        return this.f81d;
    }

    @NonNull
    /* renamed from: l */
    public IntentSender m42756l() {
        return this.f78a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeParcelable(this.f78a, i);
        parcel.writeParcelable(this.f79b, i);
        parcel.writeInt(this.f80c);
        parcel.writeInt(this.f81d);
    }

    public IntentSenderRequest(@NonNull Parcel parcel) {
        this.f78a = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f79b = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f80c = parcel.readInt();
        this.f81d = parcel.readInt();
    }
}
