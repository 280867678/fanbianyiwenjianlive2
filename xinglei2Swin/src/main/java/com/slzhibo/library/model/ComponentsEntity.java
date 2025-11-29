package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.blankj.utilcode.util.RegexUtils;

public class ComponentsEntity implements Parcelable {
    public static final Creator<ComponentsEntity> CREATOR = new Creator<ComponentsEntity>() {
        public ComponentsEntity createFromParcel(Parcel parcel) {
            return new ComponentsEntity(parcel);
        }

        public ComponentsEntity[] newArray(int i) {
            return new ComponentsEntity[i];
        }
    };
    public int callType;
    public String gameId;
    public int height;
    public String id;
    public String imgUrl;
    public String isPartRecommend;
    public String isRecommend;
    public boolean isRedDot;
    public String name;
    public String ratio;
    public String targetUrl;
    public int width;

    public int describeContents() {
        return 0;
    }

    public ComponentsEntity() {
        this.gameId = "";
        this.width = 0;
        this.height = 0;
        this.ratio = "0";
        this.isRedDot = false;
    }

    public boolean isCacheLotteryComponents() {
        return this.callType == 2 && TextUtils.equals(this.gameId, "1");
    }

    public boolean isRecommendComponents() {
        return TextUtils.equals("1", this.isRecommend);
    }

    public double getHeightProportion() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r7 = this;
        r0 = 4607182418800017408; // 0x3ff0000000000000 float:0.0 double:1.0;
        r2 = new java.math.BigDecimal;	 Catch:{ Exception -> 0x002d }
        r3 = r7.width;	 Catch:{ Exception -> 0x002d }
        r3 = (double) r3;	 Catch:{ Exception -> 0x002d }
        r3 = java.lang.Double.toString(r3);	 Catch:{ Exception -> 0x002d }
        r2.<init>(r3);	 Catch:{ Exception -> 0x002d }
        r3 = new java.math.BigDecimal;	 Catch:{ Exception -> 0x002d }
        r4 = r7.height;	 Catch:{ Exception -> 0x002d }
        r4 = (double) r4;	 Catch:{ Exception -> 0x002d }
        r4 = java.lang.Double.toString(r4);	 Catch:{ Exception -> 0x002d }
        r3.<init>(r4);	 Catch:{ Exception -> 0x002d }
        r4 = 6;	 Catch:{ Exception -> 0x002d }
        r5 = java.math.RoundingMode.HALF_UP;	 Catch:{ Exception -> 0x002d }
        r2 = r2.divide(r3, r4, r5);	 Catch:{ Exception -> 0x002d }
        r2 = r2.doubleValue();	 Catch:{ Exception -> 0x002d }
        r4 = 0;
        r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1));
        if (r6 > 0) goto L_0x002c;
    L_0x002b:
        goto L_0x002d;
    L_0x002c:
        r0 = r2;
    L_0x002d:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.model.ComponentsEntity.getHeightProportion():double");
    }

    public boolean isCorrectLink() {
        return !TextUtils.isEmpty(this.targetUrl) && RegexUtils.isURL(this.targetUrl);
    }

    public boolean isPartRecommendFlag() {
        return TextUtils.equals(this.isPartRecommend, "1");
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.imgUrl);
        parcel.writeInt(this.callType);
        parcel.writeString(this.targetUrl);
        parcel.writeString(this.gameId);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.isRecommend);
        parcel.writeString(this.ratio);
        parcel.writeString(this.isPartRecommend);
        parcel.writeByte(this.isRedDot);
    }

    protected ComponentsEntity(Parcel parcel) {
        this.gameId = "";
        boolean z = false;
        this.width = 0;
        this.height = 0;
        this.ratio = "0";
        this.isRedDot = false;
        this.id = parcel.readString();
        this.name = parcel.readString();
        this.imgUrl = parcel.readString();
        this.callType = parcel.readInt();
        this.targetUrl = parcel.readString();
        this.gameId = parcel.readString();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.isRecommend = parcel.readString();
        this.ratio = parcel.readString();
        this.isPartRecommend = parcel.readString();
        if (parcel.readByte() != null) {
            z = true;
        }
        this.isRedDot = z;
    }
}
