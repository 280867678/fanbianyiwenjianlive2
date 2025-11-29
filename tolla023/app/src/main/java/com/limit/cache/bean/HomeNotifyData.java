package com.limit.cache.bean;

import android.os.Parcel;
import android.os.Parcelable;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes.dex */
public final class HomeNotifyData implements Parcelable {
    public static final Parcelable.Creator<HomeNotifyData> CREATOR = new Creator();

    /* renamed from: id */
    private final String f23090id;
    private final String msg;
    private final String url;

    /* loaded from: classes.dex */
    public static final class Creator implements Parcelable.Creator<HomeNotifyData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: createFromParcel */
        public final HomeNotifyData mo27685createFromParcel(Parcel parcel) {
            C7603l.m1980e(parcel, "parcel");
            return new HomeNotifyData(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: newArray */
        public final HomeNotifyData[] mo27686newArray(int i) {
            return new HomeNotifyData[i];
        }
    }

    public HomeNotifyData(String str, String str2, String str3) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7603l.m1980e(str3, "msg");
        this.f23090id = str;
        this.url = str2;
        this.msg = str3;
    }

    public static /* synthetic */ HomeNotifyData copy$default(HomeNotifyData homeNotifyData, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = homeNotifyData.f23090id;
        }
        if ((i & 2) != 0) {
            str2 = homeNotifyData.url;
        }
        if ((i & 4) != 0) {
            str3 = homeNotifyData.msg;
        }
        return homeNotifyData.copy(str, str2, str3);
    }

    public final String component1() {
        return this.f23090id;
    }

    public final String component2() {
        return this.url;
    }

    public final String component3() {
        return this.msg;
    }

    public final HomeNotifyData copy(String str, String str2, String str3) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7603l.m1980e(str3, "msg");
        return new HomeNotifyData(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeNotifyData)) {
            return false;
        }
        HomeNotifyData homeNotifyData = (HomeNotifyData) obj;
        return C7603l.m1984a(this.f23090id, homeNotifyData.f23090id) && C7603l.m1984a(this.url, homeNotifyData.url) && C7603l.m1984a(this.msg, homeNotifyData.msg);
    }

    public final String getId() {
        return this.f23090id;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((this.f23090id.hashCode() * 31) + this.url.hashCode()) * 31) + this.msg.hashCode();
    }

    public String toString() {
        return "HomeNotifyData(id=" + this.f23090id + ", url=" + this.url + ", msg=" + this.msg + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C7603l.m1980e(parcel, "out");
        parcel.writeString(this.f23090id);
        parcel.writeString(this.url);
        parcel.writeString(this.msg);
    }
}
