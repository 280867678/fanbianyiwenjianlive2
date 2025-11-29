package tencent.p523q3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tencent.p554r3.IVideo;

/* renamed from: tencent.q3.d */
/* loaded from: classes.dex */
public class VideoHome implements Parcelable {
    public static final Parcelable.Creator<VideoHome> CREATOR = new C4455a();

    /* renamed from: a */
    public boolean f17660a;

    /* renamed from: b */
    public String f17661b;

    /* renamed from: c */
    public List<Video> f17662c;

    /* compiled from: VideoHome.java */
    /* renamed from: tencent.q3.d$a */
    /* loaded from: classes.dex */
    public class C4455a implements Parcelable.Creator<VideoHome> {
        @Override // android.os.Parcelable.Creator
        public VideoHome createFromParcel(Parcel parcel) {
            return new VideoHome(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public VideoHome[] newArray(int i) {
            return new VideoHome[i];
        }
    }

    public VideoHome() {
    }

    /* renamed from: a */
    public void m4734a(List<IVideo> list) {
        try {
            if (this.f17662c == null) {
                this.f17662c = new ArrayList();
            }
            Iterator<IVideo> it = list.iterator();
            while (it.hasNext()) {
                this.f17662c.add((Video) it.next());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.f17660a ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f17661b);
    }

    public VideoHome(Parcel parcel) {
        this.f17660a = parcel.readByte() != 0;
        this.f17661b = parcel.readString();
    }
}
