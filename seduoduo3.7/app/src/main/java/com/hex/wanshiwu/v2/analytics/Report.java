package com.hex.wanshiwu.v2.analytics;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.hex.wanshiwu.http.RetrofitClient;
import com.hex.wanshiwu.v2.core.cache.InMemoryRepo;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.hex.wanshiwu.v2.util.SafeUtil;
import com.hex.wanshiwu.util.MD5;
import com.lody.virtual.server.p371pm.VUserManagerService;
import io.reactivex.schedulers.Schedulers;

/* renamed from: com.hex.wanshiwu.v2.analytics.Report */
/* loaded from: classes2.dex */
public class Report {
    /* renamed from: a */
    public static void m14677a(VideoTrackingModel videoTrackingModel) {
        if (InMemoryRepo.m14647c().m14646d()) {
            String b = InMemoryRepo.m14647c().m14648b();
            JsonObject jsonObject = new JsonObject();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            String lowerCase = MD5.m14692a((currentTimeMillis + "") + "+1+dfgk5lkjlkerf+_)(*&^%").toLowerCase();
            jsonObject.m15405a("timestamp", Long.valueOf(currentTimeMillis));
            jsonObject.m15404a("check", lowerCase);
            JsonArray jsonArray = new JsonArray();
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.m15404a(VUserManagerService.ATTR_ID, videoTrackingModel.f28750d);
            jsonObject2.m15404a(NiDongDeListActivity.TITLE, videoTrackingModel.f28747a);
            jsonObject2.m15404a("cover", videoTrackingModel.f28748b);
            jsonObject2.m15404a("url", videoTrackingModel.f28751e);
            jsonObject2.m15405a("appid", Integer.valueOf(videoTrackingModel.f28749c));
            jsonObject2.m15404a("catname", videoTrackingModel.f28752f);
            jsonObject2.m15404a("exdata", "");
            jsonObject2.m15404a("lastinfo", "");
            jsonObject2.m15404a("danmaku", "");
            jsonObject2.m15404a("memo", "");
            jsonArray.m15414a(jsonObject2);
            jsonObject.m15406a("videoes", jsonArray);
            RetrofitClient.m14846a().m14837a(b, jsonObject).m5688b(Schedulers.m4529b()).m5703a(Schedulers.m4529b()).m5675j();
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.analytics.Report$VideoTrackingModel */
    /* loaded from: classes2.dex */
    public static class VideoTrackingModel implements Parcelable {
        public static final Parcelable.Creator<VideoTrackingModel> CREATOR = new Parcelable.Creator<VideoTrackingModel>() { // from class: com.hex.wanshiwu.v2.analytics.Report.VideoTrackingModel.1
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

        /* renamed from: a */
        public String f28747a;

        /* renamed from: b */
        public String f28748b;

        /* renamed from: c */
        public int f28749c;

        /* renamed from: d */
        public String f28750d;

        /* renamed from: e */
        public String f28751e;

        /* renamed from: f */
        public String f28752f;

        public VideoTrackingModel(int i, String str, String str2, String str3, String str4, String str5) {
            this.f28749c = i;
            this.f28747a = SafeUtil.m8907a(str);
            this.f28748b = SafeUtil.m8907a(str2);
            this.f28750d = SafeUtil.m8907a(str3);
            this.f28751e = SafeUtil.m8907a(str4);
            this.f28752f = SafeUtil.m8907a(str5);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "VideoTrackingModel{title='" + this.f28747a + "', cover='" + this.f28748b + "', appId=" + this.f28749c + ", movieId='" + this.f28750d + "', url='" + this.f28751e + "', category='" + this.f28752f + "'}";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f28747a);
            parcel.writeString(this.f28748b);
            parcel.writeInt(this.f28749c);
            parcel.writeString(this.f28750d);
            parcel.writeString(this.f28751e);
            parcel.writeString(this.f28752f);
        }

        public VideoTrackingModel() {
        }

        public VideoTrackingModel(Parcel parcel) {
            this.f28747a = parcel.readString();
            this.f28748b = parcel.readString();
            this.f28749c = parcel.readInt();
            this.f28750d = parcel.readString();
            this.f28751e = parcel.readString();
            this.f28752f = parcel.readString();
        }
    }
}
