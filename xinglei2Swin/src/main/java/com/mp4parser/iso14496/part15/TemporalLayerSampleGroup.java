package com.mp4parser.iso14496.part15;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import java.nio.ByteBuffer;

public class TemporalLayerSampleGroup extends GroupEntry {
    public static final String TYPE = "tscl";
    int temporalLayerId;
    int tlAvgBitRate;
    int tlAvgFrameRate;
    int tlConstantFrameRate;
    int tlMaxBitRate;
    long tlconstraint_indicator_flags;
    int tllevel_idc;
    long tlprofile_compatibility_flags;
    int tlprofile_idc;
    int tlprofile_space;
    boolean tltier_flag;

    public String getType() {
        return TYPE;
    }

    public int size() {
        return 20;
    }

    public int getTemporalLayerId() {
        return this.temporalLayerId;
    }

    public void setTemporalLayerId(int i) {
        this.temporalLayerId = i;
    }

    public int getTlprofile_space() {
        return this.tlprofile_space;
    }

    public void setTlprofile_space(int i) {
        this.tlprofile_space = i;
    }

    public boolean isTltier_flag() {
        return this.tltier_flag;
    }

    public void setTltier_flag(boolean z) {
        this.tltier_flag = z;
    }

    public int getTlprofile_idc() {
        return this.tlprofile_idc;
    }

    public void setTlprofile_idc(int i) {
        this.tlprofile_idc = i;
    }

    public long getTlprofile_compatibility_flags() {
        return this.tlprofile_compatibility_flags;
    }

    public void setTlprofile_compatibility_flags(long j) {
        this.tlprofile_compatibility_flags = j;
    }

    public long getTlconstraint_indicator_flags() {
        return this.tlconstraint_indicator_flags;
    }

    public void setTlconstraint_indicator_flags(long j) {
        this.tlconstraint_indicator_flags = j;
    }

    public int getTllevel_idc() {
        return this.tllevel_idc;
    }

    public void setTllevel_idc(int i) {
        this.tllevel_idc = i;
    }

    public int getTlMaxBitRate() {
        return this.tlMaxBitRate;
    }

    public void setTlMaxBitRate(int i) {
        this.tlMaxBitRate = i;
    }

    public int getTlAvgBitRate() {
        return this.tlAvgBitRate;
    }

    public void setTlAvgBitRate(int i) {
        this.tlAvgBitRate = i;
    }

    public int getTlConstantFrameRate() {
        return this.tlConstantFrameRate;
    }

    public void setTlConstantFrameRate(int i) {
        this.tlConstantFrameRate = i;
    }

    public int getTlAvgFrameRate() {
        return this.tlAvgFrameRate;
    }

    public void setTlAvgFrameRate(int i) {
        this.tlAvgFrameRate = i;
    }

    public void parse(ByteBuffer byteBuffer) {
        this.temporalLayerId = IsoTypeReader.readUInt8(byteBuffer);
        int readUInt8 = IsoTypeReader.readUInt8(byteBuffer);
        this.tlprofile_space = (readUInt8 & 192) >> 6;
        this.tltier_flag = (readUInt8 & 32) > 0;
        this.tlprofile_idc = readUInt8 & 31;
        this.tlprofile_compatibility_flags = IsoTypeReader.readUInt32(byteBuffer);
        this.tlconstraint_indicator_flags = IsoTypeReader.readUInt48(byteBuffer);
        this.tllevel_idc = IsoTypeReader.readUInt8(byteBuffer);
        this.tlMaxBitRate = IsoTypeReader.readUInt16(byteBuffer);
        this.tlAvgBitRate = IsoTypeReader.readUInt16(byteBuffer);
        this.tlConstantFrameRate = IsoTypeReader.readUInt8(byteBuffer);
        this.tlAvgFrameRate = IsoTypeReader.readUInt16(byteBuffer);
    }

    public ByteBuffer get() {
        ByteBuffer allocate = ByteBuffer.allocate(20);
        IsoTypeWriter.writeUInt8(allocate, this.temporalLayerId);
        IsoTypeWriter.writeUInt8(allocate, ((this.tlprofile_space << 6) + (this.tltier_flag ? 32 : 0)) + this.tlprofile_idc);
        IsoTypeWriter.writeUInt32(allocate, this.tlprofile_compatibility_flags);
        IsoTypeWriter.writeUInt48(allocate, this.tlconstraint_indicator_flags);
        IsoTypeWriter.writeUInt8(allocate, this.tllevel_idc);
        IsoTypeWriter.writeUInt16(allocate, this.tlMaxBitRate);
        IsoTypeWriter.writeUInt16(allocate, this.tlAvgBitRate);
        IsoTypeWriter.writeUInt8(allocate, this.tlConstantFrameRate);
        IsoTypeWriter.writeUInt16(allocate, this.tlAvgFrameRate);
        return (ByteBuffer) allocate.rewind();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (TemporalLayerSampleGroup.class == obj.getClass()) {
                TemporalLayerSampleGroup temporalLayerSampleGroup = (TemporalLayerSampleGroup) obj;
                return this.temporalLayerId == temporalLayerSampleGroup.temporalLayerId && this.tlAvgBitRate == temporalLayerSampleGroup.tlAvgBitRate && this.tlAvgFrameRate == temporalLayerSampleGroup.tlAvgFrameRate && this.tlConstantFrameRate == temporalLayerSampleGroup.tlConstantFrameRate && this.tlMaxBitRate == temporalLayerSampleGroup.tlMaxBitRate && this.tlconstraint_indicator_flags == temporalLayerSampleGroup.tlconstraint_indicator_flags && this.tllevel_idc == temporalLayerSampleGroup.tllevel_idc && this.tlprofile_compatibility_flags == temporalLayerSampleGroup.tlprofile_compatibility_flags && this.tlprofile_idc == temporalLayerSampleGroup.tlprofile_idc && this.tlprofile_space == temporalLayerSampleGroup.tlprofile_space && this.tltier_flag == temporalLayerSampleGroup.tltier_flag;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = ((((((this.temporalLayerId * 31) + this.tlprofile_space) * 31) + this.tltier_flag) * 31) + this.tlprofile_idc) * 31;
        long j = this.tlprofile_compatibility_flags;
        i = (i + ((int) (j ^ (j >>> 32)))) * 31;
        j = this.tlconstraint_indicator_flags;
        return ((((((((((i + ((int) (j ^ (j >>> 32)))) * 31) + this.tllevel_idc) * 31) + this.tlMaxBitRate) * 31) + this.tlAvgBitRate) * 31) + this.tlConstantFrameRate) * 31) + this.tlAvgFrameRate;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TemporalLayerSampleGroup{temporalLayerId=");
        stringBuilder.append(this.temporalLayerId);
        stringBuilder.append(", tlprofile_space=");
        stringBuilder.append(this.tlprofile_space);
        stringBuilder.append(", tltier_flag=");
        stringBuilder.append(this.tltier_flag);
        stringBuilder.append(", tlprofile_idc=");
        stringBuilder.append(this.tlprofile_idc);
        stringBuilder.append(", tlprofile_compatibility_flags=");
        stringBuilder.append(this.tlprofile_compatibility_flags);
        stringBuilder.append(", tlconstraint_indicator_flags=");
        stringBuilder.append(this.tlconstraint_indicator_flags);
        stringBuilder.append(", tllevel_idc=");
        stringBuilder.append(this.tllevel_idc);
        stringBuilder.append(", tlMaxBitRate=");
        stringBuilder.append(this.tlMaxBitRate);
        stringBuilder.append(", tlAvgBitRate=");
        stringBuilder.append(this.tlAvgBitRate);
        stringBuilder.append(", tlConstantFrameRate=");
        stringBuilder.append(this.tlConstantFrameRate);
        stringBuilder.append(", tlAvgFrameRate=");
        stringBuilder.append(this.tlAvgFrameRate);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
