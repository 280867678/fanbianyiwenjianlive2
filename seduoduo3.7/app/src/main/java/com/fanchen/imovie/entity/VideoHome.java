package com.fanchen.imovie.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanchen.imovie.entity.face.IRoot;
import com.fanchen.imovie.entity.face.IVideo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class VideoHome implements IRoot, Parcelable {
    public static final Parcelable.Creator<VideoHome> CREATOR = new Parcelable.Creator<VideoHome>() { // from class: com.fanchen.imovie.entity.VideoHome.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VideoHome createFromParcel(Parcel parcel) {
            return new VideoHome(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VideoHome[] newArray(int i) {
            return new VideoHome[i];
        }
    };

    /* renamed from: a */
    public boolean f12823a;

    /* renamed from: b */
    public String f12824b;

    /* renamed from: c */
    public List<Video> f12825c;

    public VideoHome() {
    }

    /* renamed from: a */
    public List<Video> m31564a() {
        ArrayList arrayList = new ArrayList();
        List<Video> list = this.f12825c;
        if (list != null && list.size() > 0) {
            arrayList.addAll(this.f12825c);
        }
        return arrayList;
    }

    /* renamed from: b */
    public List<Video> m31561b() {
        return this.f12825c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: k */
    public boolean m31560k() {
        return this.f12823a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.f12823a ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f12824b);
    }

    public VideoHome(Parcel parcel) {
        this.f12823a = parcel.readByte() != 0;
        this.f12824b = parcel.readString();
    }

    /* renamed from: a */
    public void m31562a(boolean z) {
        this.f12823a = z;
    }

    /* renamed from: a */
    public void m31563a(List<IVideo> list) {
        try {
            if (this.f12825c == null) {
                this.f12825c = new ArrayList();
            }
            Iterator<IVideo> it = list.iterator();
            while (it.hasNext()) {
                this.f12825c.add((Video) it.next());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
