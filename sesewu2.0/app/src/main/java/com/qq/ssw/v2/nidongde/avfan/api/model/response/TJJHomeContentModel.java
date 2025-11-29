package com.qq.ssw.v2.nidongde.avfan.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TJJHomeContentResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.response.TJJHomeContentModel */
/* loaded from: classes.dex */
public final class TJJHomeContentModel {
    private final List<AVFVideo> slideVideoList;
    private final List<AVFVideo> squareVideoList;
    private final int stationId;
    private final String stationName;
    private final int type;
    private final List<TJJZhuanTi> videoChoiceList;
    private final List<AVFVideo> videoList;

    public TJJHomeContentModel(int i, String str, int i2, List<TJJZhuanTi> list, List<AVFVideo> list2, List<AVFVideo> list3, List<AVFVideo> list4) {
        C5964j.m2153e(str, "stationName");
        this.stationId = i;
        this.stationName = str;
        this.type = i2;
        this.videoChoiceList = list;
        this.squareVideoList = list2;
        this.slideVideoList = list3;
        this.videoList = list4;
    }

    public static /* synthetic */ TJJHomeContentModel copy$default(TJJHomeContentModel tJJHomeContentModel, int i, String str, int i2, List list, List list2, List list3, List list4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = tJJHomeContentModel.stationId;
        }
        if ((i3 & 2) != 0) {
            str = tJJHomeContentModel.stationName;
        }
        String str2 = str;
        if ((i3 & 4) != 0) {
            i2 = tJJHomeContentModel.type;
        }
        int i4 = i2;
        List<TJJZhuanTi> list5 = list;
        if ((i3 & 8) != 0) {
            list5 = tJJHomeContentModel.videoChoiceList;
        }
        List list6 = list5;
        List<AVFVideo> list7 = list2;
        if ((i3 & 16) != 0) {
            list7 = tJJHomeContentModel.squareVideoList;
        }
        List list8 = list7;
        List<AVFVideo> list9 = list3;
        if ((i3 & 32) != 0) {
            list9 = tJJHomeContentModel.slideVideoList;
        }
        List list10 = list9;
        List<AVFVideo> list11 = list4;
        if ((i3 & 64) != 0) {
            list11 = tJJHomeContentModel.videoList;
        }
        return tJJHomeContentModel.copy(i, str2, i4, list6, list8, list10, list11);
    }

    public final int component1() {
        return this.stationId;
    }

    public final String component2() {
        return this.stationName;
    }

    public final int component3() {
        return this.type;
    }

    public final List<TJJZhuanTi> component4() {
        return this.videoChoiceList;
    }

    public final List<AVFVideo> component5() {
        return this.squareVideoList;
    }

    public final List<AVFVideo> component6() {
        return this.slideVideoList;
    }

    public final List<AVFVideo> component7() {
        return this.videoList;
    }

    public final TJJHomeContentModel copy(int i, String str, int i2, List<TJJZhuanTi> list, List<AVFVideo> list2, List<AVFVideo> list3, List<AVFVideo> list4) {
        C5964j.m2153e(str, "stationName");
        return new TJJHomeContentModel(i, str, i2, list, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TJJHomeContentModel)) {
            return false;
        }
        TJJHomeContentModel tJJHomeContentModel = (TJJHomeContentModel) obj;
        return this.stationId == tJJHomeContentModel.stationId && C5964j.m2157a(this.stationName, tJJHomeContentModel.stationName) && this.type == tJJHomeContentModel.type && C5964j.m2157a(this.videoChoiceList, tJJHomeContentModel.videoChoiceList) && C5964j.m2157a(this.squareVideoList, tJJHomeContentModel.squareVideoList) && C5964j.m2157a(this.slideVideoList, tJJHomeContentModel.slideVideoList) && C5964j.m2157a(this.videoList, tJJHomeContentModel.videoList);
    }

    public final List<AVFVideo> getSlideVideoList() {
        return this.slideVideoList;
    }

    public final List<AVFVideo> getSquareVideoList() {
        return this.squareVideoList;
    }

    public final int getStationId() {
        return this.stationId;
    }

    public final String getStationName() {
        return this.stationName;
    }

    public final int getType() {
        return this.type;
    }

    public final List<TJJZhuanTi> getVideoChoiceList() {
        return this.videoChoiceList;
    }

    public final List<AVFVideo> getVideoList() {
        return this.videoList;
    }

    public int hashCode() {
        int b = outline.m3637b(this.type, outline.m3647S(this.stationName, Integer.hashCode(this.stationId) * 31, 31), 31);
        List<TJJZhuanTi> list = this.videoChoiceList;
        int i = 0;
        int hashCode = (b + (list == null ? 0 : list.hashCode())) * 31;
        List<AVFVideo> list2 = this.squareVideoList;
        int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<AVFVideo> list3 = this.slideVideoList;
        int hashCode3 = (hashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<AVFVideo> list4 = this.videoList;
        if (list4 != null) {
            i = list4.hashCode();
        }
        return hashCode3 + i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TJJHomeContentModel(stationId=");
        T.append(this.stationId);
        T.append(", stationName=");
        T.append(this.stationName);
        T.append(", type=");
        T.append(this.type);
        T.append(", videoChoiceList=");
        T.append(this.videoChoiceList);
        T.append(", squareVideoList=");
        T.append(this.squareVideoList);
        T.append(", slideVideoList=");
        T.append(this.slideVideoList);
        T.append(", videoList=");
        return outline.m3651O(T, this.videoList, ')');
    }
}
