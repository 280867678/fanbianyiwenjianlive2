package com.qq.ssw.v2.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: ReportResponse.kt */
/* renamed from: com.qq.ssw.v2.api.model.ReportResponse */
/* loaded from: classes.dex */
public final class ReportResponse {
    private final int expired;
    private int ifNeedReportVideo;
    private final String inviteBanner;
    private final String inviteUrl;
    private final int regAward;
    private final int switchTimes;
    private String videoReportUrl;

    public ReportResponse(int i, String str, int i2, int i3, String str2, String str3, int i4) {
        outline.m3612n0(str, "inviteUrl", str2, "inviteBanner", str3, "videoReportUrl");
        this.expired = i;
        this.inviteUrl = str;
        this.switchTimes = i2;
        this.regAward = i3;
        this.inviteBanner = str2;
        this.videoReportUrl = str3;
        this.ifNeedReportVideo = i4;
    }

    public static /* synthetic */ ReportResponse copy$default(ReportResponse reportResponse, int i, String str, int i2, int i3, String str2, String str3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = reportResponse.expired;
        }
        if ((i5 & 2) != 0) {
            str = reportResponse.inviteUrl;
        }
        String str4 = str;
        if ((i5 & 4) != 0) {
            i2 = reportResponse.switchTimes;
        }
        int i6 = i2;
        if ((i5 & 8) != 0) {
            i3 = reportResponse.regAward;
        }
        int i7 = i3;
        if ((i5 & 16) != 0) {
            str2 = reportResponse.inviteBanner;
        }
        String str5 = str2;
        if ((i5 & 32) != 0) {
            str3 = reportResponse.videoReportUrl;
        }
        String str6 = str3;
        if ((i5 & 64) != 0) {
            i4 = reportResponse.ifNeedReportVideo;
        }
        return reportResponse.copy(i, str4, i6, i7, str5, str6, i4);
    }

    public final int component1() {
        return this.expired;
    }

    public final String component2() {
        return this.inviteUrl;
    }

    public final int component3() {
        return this.switchTimes;
    }

    public final int component4() {
        return this.regAward;
    }

    public final String component5() {
        return this.inviteBanner;
    }

    public final String component6() {
        return this.videoReportUrl;
    }

    public final int component7() {
        return this.ifNeedReportVideo;
    }

    public final ReportResponse copy(int i, String str, int i2, int i3, String str2, String str3, int i4) {
        C5964j.m2153e(str, "inviteUrl");
        C5964j.m2153e(str2, "inviteBanner");
        C5964j.m2153e(str3, "videoReportUrl");
        return new ReportResponse(i, str, i2, i3, str2, str3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportResponse)) {
            return false;
        }
        ReportResponse reportResponse = (ReportResponse) obj;
        return this.expired == reportResponse.expired && C5964j.m2157a(this.inviteUrl, reportResponse.inviteUrl) && this.switchTimes == reportResponse.switchTimes && this.regAward == reportResponse.regAward && C5964j.m2157a(this.inviteBanner, reportResponse.inviteBanner) && C5964j.m2157a(this.videoReportUrl, reportResponse.videoReportUrl) && this.ifNeedReportVideo == reportResponse.ifNeedReportVideo;
    }

    public final int getExpired() {
        return this.expired;
    }

    public final int getIfNeedReportVideo() {
        return this.ifNeedReportVideo;
    }

    public final String getInviteBanner() {
        return this.inviteBanner;
    }

    public final String getInviteUrl() {
        return this.inviteUrl;
    }

    public final int getRegAward() {
        return this.regAward;
    }

    public final int getSwitchTimes() {
        return this.switchTimes;
    }

    public final String getVideoReportUrl() {
        return this.videoReportUrl;
    }

    public int hashCode() {
        return Integer.hashCode(this.ifNeedReportVideo) + outline.m3647S(this.videoReportUrl, outline.m3647S(this.inviteBanner, outline.m3637b(this.regAward, outline.m3637b(this.switchTimes, outline.m3647S(this.inviteUrl, Integer.hashCode(this.expired) * 31, 31), 31), 31), 31), 31);
    }

    public final void setIfNeedReportVideo(int i) {
        this.ifNeedReportVideo = i;
    }

    public final void setVideoReportUrl(String str) {
        C5964j.m2153e(str, "<set-?>");
        this.videoReportUrl = str;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ReportResponse(expired=");
        T.append(this.expired);
        T.append(", inviteUrl=");
        T.append(this.inviteUrl);
        T.append(", switchTimes=");
        T.append(this.switchTimes);
        T.append(", regAward=");
        T.append(this.regAward);
        T.append(", inviteBanner=");
        T.append(this.inviteBanner);
        T.append(", videoReportUrl=");
        T.append(this.videoReportUrl);
        T.append(", ifNeedReportVideo=");
        return outline.m3658H(T, this.ifNeedReportVideo, ')');
    }

    public /* synthetic */ ReportResponse(int i, String str, int i2, int i3, String str2, String str3, int i4, int i5, DefaultConstructorMarker fVar) {
        this(i, str, i2, i3, str2, (i5 & 32) != 0 ? "" : str3, (i5 & 64) != 0 ? -1 : i4);
    }
}
