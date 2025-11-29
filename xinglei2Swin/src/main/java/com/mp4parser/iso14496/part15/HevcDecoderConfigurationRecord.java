package com.mp4parser.iso14496.part15;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.zip.UnixStat;

public class HevcDecoderConfigurationRecord {
    List<Array> arrays = new ArrayList();
    int avgFrameRate;
    int bitDepthChromaMinus8;
    int bitDepthLumaMinus8;
    int chromaFormat;
    int configurationVersion;
    int constantFrameRate;
    boolean frame_only_constraint_flag;
    long general_constraint_indicator_flags;
    int general_level_idc;
    long general_profile_compatibility_flags;
    int general_profile_idc;
    int general_profile_space;
    boolean general_tier_flag;
    boolean interlaced_source_flag;
    int lengthSizeMinusOne;
    int min_spatial_segmentation_idc;
    boolean non_packed_constraint_flag;
    int numTemporalLayers;
    int parallelismType;
    boolean progressive_source_flag;
    int reserved1 = 15;
    int reserved2 = 63;
    int reserved3 = 63;
    int reserved4 = 31;
    int reserved5 = 31;
    boolean temporalIdNested;

    public static class Array {
        public boolean array_completeness;
        public List<byte[]> nalUnits;
        public int nal_unit_type;
        public boolean reserved;

        public boolean equals(Object obj) {
            boolean z = true;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                if (Array.class == obj.getClass()) {
                    Array array = (Array) obj;
                    if (this.array_completeness != array.array_completeness || this.nal_unit_type != array.nal_unit_type || this.reserved != array.reserved) {
                        return false;
                    }
                    ListIterator listIterator = this.nalUnits.listIterator();
                    obj = array.nalUnits.listIterator();
                    while (listIterator.hasNext() && obj.hasNext()) {
                        byte[] bArr = (byte[]) listIterator.next();
                        byte[] bArr2 = (byte[]) obj.next();
                        if (bArr == null) {
                            if (bArr2 == null) {
                            }
                        } else if (Arrays.equals(bArr, bArr2)) {
                        }
                        return false;
                    }
                    if (listIterator.hasNext() || obj.hasNext() != null) {
                        z = false;
                    }
                    return z;
                }
            }
            return false;
        }

        public int hashCode() {
            int i = ((((this.array_completeness * 31) + this.reserved) * 31) + this.nal_unit_type) * 31;
            List list = this.nalUnits;
            return i + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Array{nal_unit_type=");
            stringBuilder.append(this.nal_unit_type);
            stringBuilder.append(", reserved=");
            stringBuilder.append(this.reserved);
            stringBuilder.append(", array_completeness=");
            stringBuilder.append(this.array_completeness);
            stringBuilder.append(", num_nals=");
            stringBuilder.append(this.nalUnits.size());
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    public void parse(ByteBuffer byteBuffer) {
        this.configurationVersion = IsoTypeReader.readUInt8(byteBuffer);
        int readUInt8 = IsoTypeReader.readUInt8(byteBuffer);
        this.general_profile_space = (readUInt8 & 192) >> 6;
        this.general_tier_flag = (readUInt8 & 32) > 0;
        this.general_profile_idc = readUInt8 & 31;
        this.general_profile_compatibility_flags = IsoTypeReader.readUInt32(byteBuffer);
        this.general_constraint_indicator_flags = IsoTypeReader.readUInt48(byteBuffer);
        this.frame_only_constraint_flag = ((this.general_constraint_indicator_flags >> 44) & 8) > 0;
        this.non_packed_constraint_flag = ((this.general_constraint_indicator_flags >> 44) & 4) > 0;
        this.interlaced_source_flag = ((this.general_constraint_indicator_flags >> 44) & 2) > 0;
        this.progressive_source_flag = ((this.general_constraint_indicator_flags >> 44) & 1) > 0;
        this.general_constraint_indicator_flags &= 140737488355327L;
        this.general_level_idc = IsoTypeReader.readUInt8(byteBuffer);
        readUInt8 = IsoTypeReader.readUInt16(byteBuffer);
        this.reserved1 = (CpioConstants.S_IFMT & readUInt8) >> 12;
        this.min_spatial_segmentation_idc = readUInt8 & UnixStat.PERM_MASK;
        readUInt8 = IsoTypeReader.readUInt8(byteBuffer);
        this.reserved2 = (readUInt8 & 252) >> 2;
        this.parallelismType = readUInt8 & 3;
        readUInt8 = IsoTypeReader.readUInt8(byteBuffer);
        this.reserved3 = (readUInt8 & 252) >> 2;
        this.chromaFormat = readUInt8 & 3;
        readUInt8 = IsoTypeReader.readUInt8(byteBuffer);
        this.reserved4 = (readUInt8 & 248) >> 3;
        this.bitDepthLumaMinus8 = readUInt8 & 7;
        readUInt8 = IsoTypeReader.readUInt8(byteBuffer);
        this.reserved5 = (readUInt8 & 248) >> 3;
        this.bitDepthChromaMinus8 = readUInt8 & 7;
        this.avgFrameRate = IsoTypeReader.readUInt16(byteBuffer);
        readUInt8 = IsoTypeReader.readUInt8(byteBuffer);
        this.constantFrameRate = (readUInt8 & 192) >> 6;
        this.numTemporalLayers = (readUInt8 & 56) >> 3;
        this.temporalIdNested = (readUInt8 & 4) > 0;
        this.lengthSizeMinusOne = readUInt8 & 3;
        readUInt8 = IsoTypeReader.readUInt8(byteBuffer);
        this.arrays = new ArrayList();
        for (int i = 0; i < readUInt8; i++) {
            Array array = new Array();
            int readUInt82 = IsoTypeReader.readUInt8(byteBuffer);
            array.array_completeness = (readUInt82 & 128) > 0;
            array.reserved = (readUInt82 & 64) > 0;
            array.nal_unit_type = readUInt82 & 63;
            readUInt82 = IsoTypeReader.readUInt16(byteBuffer);
            array.nalUnits = new ArrayList();
            for (int i2 = 0; i2 < readUInt82; i2++) {
                Object obj = new byte[IsoTypeReader.readUInt16(byteBuffer)];
                byteBuffer.get(obj);
                array.nalUnits.add(obj);
            }
            this.arrays.add(array);
        }
    }

    public void write(ByteBuffer byteBuffer) {
        IsoTypeWriter.writeUInt8(byteBuffer, this.configurationVersion);
        IsoTypeWriter.writeUInt8(byteBuffer, ((this.general_profile_space << 6) + (this.general_tier_flag ? 32 : 0)) + this.general_profile_idc);
        IsoTypeWriter.writeUInt32(byteBuffer, this.general_profile_compatibility_flags);
        long j = this.general_constraint_indicator_flags;
        if (this.frame_only_constraint_flag) {
            j |= 140737488355328L;
        }
        if (this.non_packed_constraint_flag) {
            j |= 70368744177664L;
        }
        if (this.interlaced_source_flag) {
            j |= 35184372088832L;
        }
        if (this.progressive_source_flag) {
            j |= 17592186044416L;
        }
        IsoTypeWriter.writeUInt48(byteBuffer, j);
        IsoTypeWriter.writeUInt8(byteBuffer, this.general_level_idc);
        IsoTypeWriter.writeUInt16(byteBuffer, (this.reserved1 << 12) + this.min_spatial_segmentation_idc);
        IsoTypeWriter.writeUInt8(byteBuffer, (this.reserved2 << 2) + this.parallelismType);
        IsoTypeWriter.writeUInt8(byteBuffer, (this.reserved3 << 2) + this.chromaFormat);
        IsoTypeWriter.writeUInt8(byteBuffer, (this.reserved4 << 3) + this.bitDepthLumaMinus8);
        IsoTypeWriter.writeUInt8(byteBuffer, (this.reserved5 << 3) + this.bitDepthChromaMinus8);
        IsoTypeWriter.writeUInt16(byteBuffer, this.avgFrameRate);
        IsoTypeWriter.writeUInt8(byteBuffer, (((this.constantFrameRate << 6) + (this.numTemporalLayers << 3)) + (this.temporalIdNested ? 4 : 0)) + this.lengthSizeMinusOne);
        IsoTypeWriter.writeUInt8(byteBuffer, this.arrays.size());
        for (Array array : this.arrays) {
            IsoTypeWriter.writeUInt8(byteBuffer, ((array.array_completeness ? 128 : 0) + (array.reserved ? 64 : 0)) + array.nal_unit_type);
            IsoTypeWriter.writeUInt16(byteBuffer, array.nalUnits.size());
            for (byte[] bArr : array.nalUnits) {
                IsoTypeWriter.writeUInt16(byteBuffer, bArr.length);
                byteBuffer.put(bArr);
            }
        }
    }

    public int getSize() {
        int i = 23;
        for (Array array : this.arrays) {
            i += 3;
            for (byte[] length : array.nalUnits) {
                i = (i + 2) + length.length;
            }
        }
        return i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (HevcDecoderConfigurationRecord.class == obj.getClass()) {
                HevcDecoderConfigurationRecord hevcDecoderConfigurationRecord = (HevcDecoderConfigurationRecord) obj;
                if (this.avgFrameRate != hevcDecoderConfigurationRecord.avgFrameRate || this.bitDepthChromaMinus8 != hevcDecoderConfigurationRecord.bitDepthChromaMinus8 || this.bitDepthLumaMinus8 != hevcDecoderConfigurationRecord.bitDepthLumaMinus8 || this.chromaFormat != hevcDecoderConfigurationRecord.chromaFormat || this.configurationVersion != hevcDecoderConfigurationRecord.configurationVersion || this.constantFrameRate != hevcDecoderConfigurationRecord.constantFrameRate || this.general_constraint_indicator_flags != hevcDecoderConfigurationRecord.general_constraint_indicator_flags || this.general_level_idc != hevcDecoderConfigurationRecord.general_level_idc || this.general_profile_compatibility_flags != hevcDecoderConfigurationRecord.general_profile_compatibility_flags || this.general_profile_idc != hevcDecoderConfigurationRecord.general_profile_idc || this.general_profile_space != hevcDecoderConfigurationRecord.general_profile_space || this.general_tier_flag != hevcDecoderConfigurationRecord.general_tier_flag || this.lengthSizeMinusOne != hevcDecoderConfigurationRecord.lengthSizeMinusOne || this.min_spatial_segmentation_idc != hevcDecoderConfigurationRecord.min_spatial_segmentation_idc || this.numTemporalLayers != hevcDecoderConfigurationRecord.numTemporalLayers || this.parallelismType != hevcDecoderConfigurationRecord.parallelismType || this.reserved1 != hevcDecoderConfigurationRecord.reserved1 || this.reserved2 != hevcDecoderConfigurationRecord.reserved2 || this.reserved3 != hevcDecoderConfigurationRecord.reserved3 || this.reserved4 != hevcDecoderConfigurationRecord.reserved4 || this.reserved5 != hevcDecoderConfigurationRecord.reserved5 || this.temporalIdNested != hevcDecoderConfigurationRecord.temporalIdNested) {
                    return false;
                }
                List list = this.arrays;
                obj = hevcDecoderConfigurationRecord.arrays;
                if (list == null) {
                    return obj == null;
                } else {
                    if (list.equals(obj) == null) {
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int i = ((((((this.configurationVersion * 31) + this.general_profile_space) * 31) + this.general_tier_flag) * 31) + this.general_profile_idc) * 31;
        long j = this.general_profile_compatibility_flags;
        i = (i + ((int) (j ^ (j >>> 32)))) * 31;
        j = this.general_constraint_indicator_flags;
        i = (((((((((((((((((((((((((((((((((i + ((int) (j ^ (j >>> 32)))) * 31) + this.general_level_idc) * 31) + this.reserved1) * 31) + this.min_spatial_segmentation_idc) * 31) + this.reserved2) * 31) + this.parallelismType) * 31) + this.reserved3) * 31) + this.chromaFormat) * 31) + this.reserved4) * 31) + this.bitDepthLumaMinus8) * 31) + this.reserved5) * 31) + this.bitDepthChromaMinus8) * 31) + this.avgFrameRate) * 31) + this.constantFrameRate) * 31) + this.numTemporalLayers) * 31) + this.temporalIdNested) * 31) + this.lengthSizeMinusOne) * 31;
        List list = this.arrays;
        return i + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String stringBuilder;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("HEVCDecoderConfigurationRecord{configurationVersion=");
        stringBuilder2.append(this.configurationVersion);
        stringBuilder2.append(", general_profile_space=");
        stringBuilder2.append(this.general_profile_space);
        stringBuilder2.append(", general_tier_flag=");
        stringBuilder2.append(this.general_tier_flag);
        stringBuilder2.append(", general_profile_idc=");
        stringBuilder2.append(this.general_profile_idc);
        stringBuilder2.append(", general_profile_compatibility_flags=");
        stringBuilder2.append(this.general_profile_compatibility_flags);
        stringBuilder2.append(", general_constraint_indicator_flags=");
        stringBuilder2.append(this.general_constraint_indicator_flags);
        stringBuilder2.append(", general_level_idc=");
        stringBuilder2.append(this.general_level_idc);
        String str = "";
        if (this.reserved1 != 15) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(", reserved1=");
            stringBuilder3.append(this.reserved1);
            stringBuilder = stringBuilder3.toString();
        } else {
            stringBuilder = str;
        }
        stringBuilder2.append(stringBuilder);
        stringBuilder2.append(", min_spatial_segmentation_idc=");
        stringBuilder2.append(this.min_spatial_segmentation_idc);
        if (this.reserved2 != 63) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(", reserved2=");
            stringBuilder3.append(this.reserved2);
            stringBuilder = stringBuilder3.toString();
        } else {
            stringBuilder = str;
        }
        stringBuilder2.append(stringBuilder);
        stringBuilder2.append(", parallelismType=");
        stringBuilder2.append(this.parallelismType);
        if (this.reserved3 != 63) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(", reserved3=");
            stringBuilder3.append(this.reserved3);
            stringBuilder = stringBuilder3.toString();
        } else {
            stringBuilder = str;
        }
        stringBuilder2.append(stringBuilder);
        stringBuilder2.append(", chromaFormat=");
        stringBuilder2.append(this.chromaFormat);
        if (this.reserved4 != 31) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(", reserved4=");
            stringBuilder3.append(this.reserved4);
            stringBuilder = stringBuilder3.toString();
        } else {
            stringBuilder = str;
        }
        stringBuilder2.append(stringBuilder);
        stringBuilder2.append(", bitDepthLumaMinus8=");
        stringBuilder2.append(this.bitDepthLumaMinus8);
        if (this.reserved5 != 31) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(", reserved5=");
            stringBuilder3.append(this.reserved5);
            str = stringBuilder3.toString();
        }
        stringBuilder2.append(str);
        stringBuilder2.append(", bitDepthChromaMinus8=");
        stringBuilder2.append(this.bitDepthChromaMinus8);
        stringBuilder2.append(", avgFrameRate=");
        stringBuilder2.append(this.avgFrameRate);
        stringBuilder2.append(", constantFrameRate=");
        stringBuilder2.append(this.constantFrameRate);
        stringBuilder2.append(", numTemporalLayers=");
        stringBuilder2.append(this.numTemporalLayers);
        stringBuilder2.append(", temporalIdNested=");
        stringBuilder2.append(this.temporalIdNested);
        stringBuilder2.append(", lengthSizeMinusOne=");
        stringBuilder2.append(this.lengthSizeMinusOne);
        stringBuilder2.append(", arrays=");
        stringBuilder2.append(this.arrays);
        stringBuilder2.append('}');
        return stringBuilder2.toString();
    }

    public int getConfigurationVersion() {
        return this.configurationVersion;
    }

    public void setConfigurationVersion(int i) {
        this.configurationVersion = i;
    }

    public int getGeneral_profile_space() {
        return this.general_profile_space;
    }

    public void setGeneral_profile_space(int i) {
        this.general_profile_space = i;
    }

    public boolean isGeneral_tier_flag() {
        return this.general_tier_flag;
    }

    public void setGeneral_tier_flag(boolean z) {
        this.general_tier_flag = z;
    }

    public int getGeneral_profile_idc() {
        return this.general_profile_idc;
    }

    public void setGeneral_profile_idc(int i) {
        this.general_profile_idc = i;
    }

    public long getGeneral_profile_compatibility_flags() {
        return this.general_profile_compatibility_flags;
    }

    public void setGeneral_profile_compatibility_flags(long j) {
        this.general_profile_compatibility_flags = j;
    }

    public long getGeneral_constraint_indicator_flags() {
        return this.general_constraint_indicator_flags;
    }

    public void setGeneral_constraint_indicator_flags(long j) {
        this.general_constraint_indicator_flags = j;
    }

    public int getGeneral_level_idc() {
        return this.general_level_idc;
    }

    public void setGeneral_level_idc(int i) {
        this.general_level_idc = i;
    }

    public int getMin_spatial_segmentation_idc() {
        return this.min_spatial_segmentation_idc;
    }

    public void setMin_spatial_segmentation_idc(int i) {
        this.min_spatial_segmentation_idc = i;
    }

    public int getParallelismType() {
        return this.parallelismType;
    }

    public void setParallelismType(int i) {
        this.parallelismType = i;
    }

    public int getChromaFormat() {
        return this.chromaFormat;
    }

    public void setChromaFormat(int i) {
        this.chromaFormat = i;
    }

    public int getBitDepthLumaMinus8() {
        return this.bitDepthLumaMinus8;
    }

    public void setBitDepthLumaMinus8(int i) {
        this.bitDepthLumaMinus8 = i;
    }

    public int getBitDepthChromaMinus8() {
        return this.bitDepthChromaMinus8;
    }

    public void setBitDepthChromaMinus8(int i) {
        this.bitDepthChromaMinus8 = i;
    }

    public int getAvgFrameRate() {
        return this.avgFrameRate;
    }

    public void setAvgFrameRate(int i) {
        this.avgFrameRate = i;
    }

    public int getNumTemporalLayers() {
        return this.numTemporalLayers;
    }

    public void setNumTemporalLayers(int i) {
        this.numTemporalLayers = i;
    }

    public int getLengthSizeMinusOne() {
        return this.lengthSizeMinusOne;
    }

    public void setLengthSizeMinusOne(int i) {
        this.lengthSizeMinusOne = i;
    }

    public boolean isTemporalIdNested() {
        return this.temporalIdNested;
    }

    public void setTemporalIdNested(boolean z) {
        this.temporalIdNested = z;
    }

    public int getConstantFrameRate() {
        return this.constantFrameRate;
    }

    public void setConstantFrameRate(int i) {
        this.constantFrameRate = i;
    }

    public List<Array> getArrays() {
        return this.arrays;
    }

    public void setArrays(List<Array> list) {
        this.arrays = list;
    }

    public boolean isFrame_only_constraint_flag() {
        return this.frame_only_constraint_flag;
    }

    public void setFrame_only_constraint_flag(boolean z) {
        this.frame_only_constraint_flag = z;
    }

    public boolean isNon_packed_constraint_flag() {
        return this.non_packed_constraint_flag;
    }

    public void setNon_packed_constraint_flag(boolean z) {
        this.non_packed_constraint_flag = z;
    }

    public boolean isInterlaced_source_flag() {
        return this.interlaced_source_flag;
    }

    public void setInterlaced_source_flag(boolean z) {
        this.interlaced_source_flag = z;
    }

    public boolean isProgressive_source_flag() {
        return this.progressive_source_flag;
    }

    public void setProgressive_source_flag(boolean z) {
        this.progressive_source_flag = z;
    }
}
