package com.basics.frame.bean;

import android.os.Parcel;
import android.os.Parcelable;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class UserAvatar implements Parcelable {
    public static final Parcelable.Creator<UserAvatar> CREATOR = new Creator();
    private final String avatar;

    /* loaded from: classes.dex */
    public static final class Creator implements Parcelable.Creator<UserAvatar> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: createFromParcel */
        public final UserAvatar mo33083createFromParcel(Parcel parcel) {
            C7234l.m30617e(parcel, "parcel");
            return new UserAvatar(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: newArray */
        public final UserAvatar[] mo33084newArray(int i) {
            return new UserAvatar[i];
        }
    }

    public UserAvatar(String str) {
        C7234l.m30617e(str, "avatar");
        this.avatar = str;
    }

    public static /* synthetic */ UserAvatar copy$default(UserAvatar userAvatar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userAvatar.avatar;
        }
        return userAvatar.copy(str);
    }

    public final String component1() {
        return this.avatar;
    }

    public final UserAvatar copy(String str) {
        C7234l.m30617e(str, "avatar");
        return new UserAvatar(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UserAvatar) && C7234l.m30613a(this.avatar, ((UserAvatar) obj).avatar);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public int hashCode() {
        return this.avatar.hashCode();
    }

    public String toString() {
        return "UserAvatar(avatar=" + this.avatar + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C7234l.m30617e(parcel, "out");
        parcel.writeString(this.avatar);
    }
}
