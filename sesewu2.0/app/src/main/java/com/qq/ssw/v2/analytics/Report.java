package com.qq.ssw.v2.analytics;

import android.os.Parcel;
import android.os.Parcelable;
import com.umeng.commonsdk.UMLHelper;
import java.util.Objects;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p159ec.InMemoryRepo;
import tencent.p332jt.AbstractC2797k0;
import tencent.p362ks.Schedulers;
import tencent.p578rr.AbstractC5237j;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GsonUtil;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;

/* renamed from: com.qq.ssw.v2.analytics.Report */
/* loaded from: classes.dex */
public class Report {
    private static final String TAG = "Report";

    public static void videoReport(VideoTrackingModel videoTrackingModel) {
        InMemoryRepo a = InMemoryRepo.m8890a();
        boolean z = false;
        if (a.f8457i == 1 && !a.f8456h.isEmpty()) {
            z = true;
        }
        if (z) {
            AppApiService.C1054a aVar = AppApiService.f6004a;
            Objects.requireNonNull(aVar);
            if (AppApiService.C1054a.f6006b != null) {
                Objects.requireNonNull(aVar);
                AppApiService dVar = AppApiService.C1054a.f6006b;
                String str = InMemoryRepo.m8890a().f8456h;
                AppApiRequestBuilder cVar = AppApiRequestBuilder.f6002a;
                C5964j.m2153e(videoTrackingModel, "video");
                byte[] makeRequest = UMLHelper.makeRequest(GsonUtil.m2229c(videoTrackingModel));
                C5964j.m2154d(makeRequest, "makeRequest(GsonUtil.toJson(video))");
                Single<AbstractC2797k0> f = dVar.m9690f(str, cVar.m9696f(makeRequest));
                AbstractC5237j jVar = Schedulers.f12965b;
                f.m3707h(jVar).m3710e(jVar).m3709f(C6840a.f25596c, C6840a.f25597d);
            }
        }
    }

    /* renamed from: com.qq.ssw.v2.analytics.Report$VideoTrackingModel */
    /* loaded from: classes.dex */
    public static class VideoTrackingModel implements Parcelable {
        public static final Parcelable.Creator<VideoTrackingModel> CREATOR = new Parcelable.Creator<VideoTrackingModel>() { // from class: com.qq.ssw.v2.analytics.Report.VideoTrackingModel.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public VideoTrackingModel createFromParcel(Parcel parcel) {
                return new VideoTrackingModel(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public VideoTrackingModel[] newArray(int i) {
                return new VideoTrackingModel[i];
            }
        };
        public int appId;
        public String category;
        public String cover;
        public String movieId;
        public String title;
        public String url;

        public VideoTrackingModel(int i, String str, String str2, String str3, String str4, String str5) {
            this.appId = i;
            this.title = XJUtil.m3473e(str);
            this.cover = XJUtil.m3473e(str2);
            this.movieId = XJUtil.m3473e(str3);
            this.url = XJUtil.m3473e(str4);
            this.category = XJUtil.m3473e(str5);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public void readFromParcel(Parcel parcel) {
            this.title = parcel.readString();
            this.cover = parcel.readString();
            this.appId = parcel.readInt();
            this.movieId = parcel.readString();
            this.url = parcel.readString();
            this.category = parcel.readString();
        }

        public String toString() {
            StringBuilder T = outline.m3646T("VideoTrackingModel{title='");
            outline.m3604r0(T, this.title, '\'', ", cover='");
            outline.m3604r0(T, this.cover, '\'', ", appId=");
            T.append(this.appId);
            T.append(", movieId='");
            outline.m3604r0(T, this.movieId, '\'', ", url='");
            outline.m3604r0(T, this.url, '\'', ", category='");
            T.append(this.category);
            T.append('\'');
            T.append('}');
            return T.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.title);
            parcel.writeString(this.cover);
            parcel.writeInt(this.appId);
            parcel.writeString(this.movieId);
            parcel.writeString(this.url);
            parcel.writeString(this.category);
        }

        public VideoTrackingModel() {
        }

        public VideoTrackingModel(Parcel parcel) {
            this.title = parcel.readString();
            this.cover = parcel.readString();
            this.appId = parcel.readInt();
            this.movieId = parcel.readString();
            this.url = parcel.readString();
            this.category = parcel.readString();
        }
    }
}
