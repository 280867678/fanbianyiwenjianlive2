package org.fourthline.cling.support.model;

import java.util.Map;
import org.fourthline.cling.model.ModelUtil;
import org.fourthline.cling.model.action.ActionArgumentValue;
import org.fourthline.cling.model.types.UnsignedIntegerFourBytes;

public class PositionInfo {
    private int absCount;
    private String absTime;
    private int relCount;
    private String relTime;
    private UnsignedIntegerFourBytes track;
    private String trackDuration;
    private String trackMetaData;
    private String trackURI;

    public PositionInfo() {
        this.track = new UnsignedIntegerFourBytes(0);
        String str = "00:00:00";
        this.trackDuration = str;
        this.trackMetaData = "NOT_IMPLEMENTED";
        this.trackURI = "";
        this.relTime = str;
        this.absTime = str;
        this.relCount = Integer.MAX_VALUE;
        this.absCount = Integer.MAX_VALUE;
    }

    public PositionInfo(Map<String, ActionArgumentValue> map) {
        this(((UnsignedIntegerFourBytes) ((ActionArgumentValue) map.get("Track")).getValue()).getValue().longValue(), (String) ((ActionArgumentValue) map.get("TrackDuration")).getValue(), (String) ((ActionArgumentValue) map.get("TrackMetaData")).getValue(), (String) ((ActionArgumentValue) map.get("TrackURI")).getValue(), (String) ((ActionArgumentValue) map.get("RelTime")).getValue(), (String) ((ActionArgumentValue) map.get("AbsTime")).getValue(), ((Integer) ((ActionArgumentValue) map.get("RelCount")).getValue()).intValue(), ((Integer) ((ActionArgumentValue) map.get("AbsCount")).getValue()).intValue());
    }

    public PositionInfo(PositionInfo positionInfo, String str, String str2) {
        this.track = new UnsignedIntegerFourBytes(0);
        String str3 = "00:00:00";
        this.trackDuration = str3;
        this.trackMetaData = "NOT_IMPLEMENTED";
        this.trackURI = "";
        this.relTime = str3;
        this.absTime = str3;
        this.relCount = Integer.MAX_VALUE;
        this.absCount = Integer.MAX_VALUE;
        this.track = positionInfo.track;
        this.trackDuration = positionInfo.trackDuration;
        this.trackMetaData = positionInfo.trackMetaData;
        this.trackURI = positionInfo.trackURI;
        this.relTime = str;
        this.absTime = str2;
        this.relCount = positionInfo.relCount;
        this.absCount = positionInfo.absCount;
    }

    public PositionInfo(PositionInfo positionInfo, long j, long j2) {
        this.track = new UnsignedIntegerFourBytes(0);
        String str = "00:00:00";
        this.trackDuration = str;
        this.trackMetaData = "NOT_IMPLEMENTED";
        this.trackURI = "";
        this.relTime = str;
        this.absTime = str;
        this.relCount = Integer.MAX_VALUE;
        this.absCount = Integer.MAX_VALUE;
        this.track = positionInfo.track;
        this.trackDuration = positionInfo.trackDuration;
        this.trackMetaData = positionInfo.trackMetaData;
        this.trackURI = positionInfo.trackURI;
        this.relTime = ModelUtil.toTimeString(j);
        this.absTime = ModelUtil.toTimeString(j2);
        this.relCount = positionInfo.relCount;
        this.absCount = positionInfo.absCount;
    }

    public PositionInfo(long j, String str, String str2, String str3, String str4) {
        this.track = new UnsignedIntegerFourBytes(0);
        String str5 = "00:00:00";
        this.trackDuration = str5;
        this.trackMetaData = "NOT_IMPLEMENTED";
        this.trackURI = "";
        this.relTime = str5;
        this.absTime = str5;
        this.relCount = Integer.MAX_VALUE;
        this.absCount = Integer.MAX_VALUE;
        this.track = new UnsignedIntegerFourBytes(j);
        this.trackDuration = str;
        this.trackURI = str2;
        this.relTime = str3;
        this.absTime = str4;
    }

    public PositionInfo(long j, String str, String str2, String str3, String str4, String str5, int i, int i2) {
        this.track = new UnsignedIntegerFourBytes(0);
        String str6 = "00:00:00";
        this.trackDuration = str6;
        this.trackMetaData = "NOT_IMPLEMENTED";
        this.trackURI = "";
        this.relTime = str6;
        this.absTime = str6;
        this.relCount = Integer.MAX_VALUE;
        this.absCount = Integer.MAX_VALUE;
        this.track = new UnsignedIntegerFourBytes(j);
        this.trackDuration = str;
        this.trackMetaData = str2;
        this.trackURI = str3;
        this.relTime = str4;
        this.absTime = str5;
        this.relCount = i;
        this.absCount = i2;
    }

    public PositionInfo(long j, String str, String str2) {
        this.track = new UnsignedIntegerFourBytes(0);
        String str3 = "00:00:00";
        this.trackDuration = str3;
        this.trackMetaData = "NOT_IMPLEMENTED";
        this.trackURI = "";
        this.relTime = str3;
        this.absTime = str3;
        this.relCount = Integer.MAX_VALUE;
        this.absCount = Integer.MAX_VALUE;
        this.track = new UnsignedIntegerFourBytes(j);
        this.trackMetaData = str;
        this.trackURI = str2;
    }

    public UnsignedIntegerFourBytes getTrack() {
        return this.track;
    }

    public String getTrackDuration() {
        return this.trackDuration;
    }

    public String getTrackMetaData() {
        return this.trackMetaData;
    }

    public String getTrackURI() {
        return this.trackURI;
    }

    public String getRelTime() {
        return this.relTime;
    }

    public String getAbsTime() {
        return this.absTime;
    }

    public int getRelCount() {
        return this.relCount;
    }

    public int getAbsCount() {
        return this.absCount;
    }

    public void setTrackDuration(String str) {
        this.trackDuration = str;
    }

    public void setRelTime(String str) {
        this.relTime = str;
    }

    public long getTrackDurationSeconds() {
        return getTrackDuration() == null ? 0 : ModelUtil.fromTimeString(getTrackDuration());
    }

    public long getTrackElapsedSeconds() {
        if (getRelTime() != null) {
            if (!getRelTime().equals("NOT_IMPLEMENTED")) {
                return ModelUtil.fromTimeString(getRelTime());
            }
        }
        return 0;
    }

    public long getTrackRemainingSeconds() {
        return getTrackDurationSeconds() - getTrackElapsedSeconds();
    }

    public int getElapsedPercent() {
        long trackElapsedSeconds = getTrackElapsedSeconds();
        long trackDurationSeconds = getTrackDurationSeconds();
        if (trackElapsedSeconds != 0) {
            if (trackDurationSeconds != 0) {
                double d = (double) trackElapsedSeconds;
                double d2 = (double) trackDurationSeconds;
                Double.isNaN(d2);
                d2 /= 100.0d;
                Double.isNaN(d);
                return new Double(d / d2).intValue();
            }
        }
        return 0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(PositionInfo) Track: ");
        stringBuilder.append(getTrack());
        stringBuilder.append(" RelTime: ");
        stringBuilder.append(getRelTime());
        stringBuilder.append(" Duration: ");
        stringBuilder.append(getTrackDuration());
        stringBuilder.append(" Percent: ");
        stringBuilder.append(getElapsedPercent());
        return stringBuilder.toString();
    }
}
