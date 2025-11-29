package com.googlecode.mp4parser.h264.model;

import com.googlecode.mp4parser.h264.read.BitstreamReader;
import com.googlecode.mp4parser.h264.read.CAVLCReader;
import com.googlecode.mp4parser.h264.write.CAVLCWriter;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

public class PictureParameterSet extends BitstreamElement {
    public boolean bottom_field_pic_order_in_frame_present_flag;
    public int[] bottom_right;
    public int chroma_qp_index_offset;
    public boolean constrained_intra_pred_flag;
    public boolean deblocking_filter_control_present_flag;
    public boolean entropy_coding_mode_flag;
    public PictureParameterSet$PPSExt extended;
    public int num_ref_idx_l0_active_minus1;
    public int num_ref_idx_l1_active_minus1;
    public int num_slice_groups_minus1;
    public int pic_init_qp_minus26;
    public int pic_init_qs_minus26;
    public int pic_parameter_set_id;
    public boolean redundant_pic_cnt_present_flag;
    public int[] run_length_minus1;
    public int seq_parameter_set_id;
    public boolean slice_group_change_direction_flag;
    public int slice_group_change_rate_minus1;
    public int[] slice_group_id;
    public int slice_group_map_type;
    public int[] top_left;
    public int weighted_bipred_idc;
    public boolean weighted_pred_flag;

    public static PictureParameterSet read(byte[] bArr) throws IOException {
        return read(new ByteArrayInputStream(bArr));
    }

    public static PictureParameterSet read(InputStream inputStream) throws IOException {
        BitstreamReader cAVLCReader = new CAVLCReader(inputStream);
        inputStream = new PictureParameterSet();
        inputStream.pic_parameter_set_id = cAVLCReader.readUE("PPS: pic_parameter_set_id");
        inputStream.seq_parameter_set_id = cAVLCReader.readUE("PPS: seq_parameter_set_id");
        inputStream.entropy_coding_mode_flag = cAVLCReader.readBool("PPS: entropy_coding_mode_flag");
        inputStream.bottom_field_pic_order_in_frame_present_flag = cAVLCReader.readBool("PPS: pic_order_present_flag");
        inputStream.num_slice_groups_minus1 = cAVLCReader.readUE("PPS: num_slice_groups_minus1");
        if (inputStream.num_slice_groups_minus1 > 0) {
            inputStream.slice_group_map_type = cAVLCReader.readUE("PPS: slice_group_map_type");
            int i = inputStream.num_slice_groups_minus1;
            inputStream.top_left = new int[(i + 1)];
            inputStream.bottom_right = new int[(i + 1)];
            inputStream.run_length_minus1 = new int[(i + 1)];
            int i2 = inputStream.slice_group_map_type;
            if (i2 == 0) {
                for (i = 0; i <= inputStream.num_slice_groups_minus1; i++) {
                    inputStream.run_length_minus1[i] = cAVLCReader.readUE("PPS: run_length_minus1");
                }
            } else if (i2 == 2) {
                for (i = 0; i < inputStream.num_slice_groups_minus1; i++) {
                    inputStream.top_left[i] = cAVLCReader.readUE("PPS: top_left");
                    inputStream.bottom_right[i] = cAVLCReader.readUE("PPS: bottom_right");
                }
            } else {
                int i3 = 3;
                if (!(i2 == 3 || i2 == 4)) {
                    if (i2 != 5) {
                        if (i2 == 6) {
                            if (i + 1 <= 4) {
                                i3 = i + 1 > 2 ? 2 : 1;
                            }
                            i = cAVLCReader.readUE("PPS: pic_size_in_map_units_minus1");
                            inputStream.slice_group_id = new int[(i + 1)];
                            for (i2 = 0; i2 <= i; i2++) {
                                int[] iArr = inputStream.slice_group_id;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("PPS: slice_group_id [");
                                stringBuilder.append(i2);
                                stringBuilder.append("]f");
                                iArr[i2] = cAVLCReader.readU(i3, stringBuilder.toString());
                            }
                        }
                    }
                }
                inputStream.slice_group_change_direction_flag = cAVLCReader.readBool("PPS: slice_group_change_direction_flag");
                inputStream.slice_group_change_rate_minus1 = cAVLCReader.readUE("PPS: slice_group_change_rate_minus1");
            }
        }
        inputStream.num_ref_idx_l0_active_minus1 = cAVLCReader.readUE("PPS: num_ref_idx_l0_active_minus1");
        inputStream.num_ref_idx_l1_active_minus1 = cAVLCReader.readUE("PPS: num_ref_idx_l1_active_minus1");
        inputStream.weighted_pred_flag = cAVLCReader.readBool("PPS: weighted_pred_flag");
        inputStream.weighted_bipred_idc = (int) cAVLCReader.readNBit(2, "PPS: weighted_bipred_idc");
        inputStream.pic_init_qp_minus26 = cAVLCReader.readSE("PPS: pic_init_qp_minus26");
        inputStream.pic_init_qs_minus26 = cAVLCReader.readSE("PPS: pic_init_qs_minus26");
        inputStream.chroma_qp_index_offset = cAVLCReader.readSE("PPS: chroma_qp_index_offset");
        inputStream.deblocking_filter_control_present_flag = cAVLCReader.readBool("PPS: deblocking_filter_control_present_flag");
        inputStream.constrained_intra_pred_flag = cAVLCReader.readBool("PPS: constrained_intra_pred_flag");
        inputStream.redundant_pic_cnt_present_flag = cAVLCReader.readBool("PPS: redundant_pic_cnt_present_flag");
        if (cAVLCReader.moreRBSPData()) {
            inputStream.extended = new PictureParameterSet$PPSExt();
            inputStream.extended.transform_8x8_mode_flag = cAVLCReader.readBool("PPS: transform_8x8_mode_flag");
            if (cAVLCReader.readBool("PPS: pic_scaling_matrix_present_flag")) {
                for (int i4 = 0; i4 < (inputStream.extended.transform_8x8_mode_flag * 2) + 6; i4++) {
                    if (cAVLCReader.readBool("PPS: pic_scaling_list_present_flag")) {
                        ScalingMatrix scalingMatrix = inputStream.extended.scalindMatrix;
                        scalingMatrix.ScalingList4x4 = new ScalingList[8];
                        scalingMatrix.ScalingList8x8 = new ScalingList[8];
                        if (i4 < 6) {
                            scalingMatrix.ScalingList4x4[i4] = ScalingList.read(cAVLCReader, 16);
                        } else {
                            scalingMatrix.ScalingList8x8[i4 - 6] = ScalingList.read(cAVLCReader, 64);
                        }
                    }
                }
            }
            inputStream.extended.second_chroma_qp_index_offset = cAVLCReader.readSE("PPS: second_chroma_qp_index_offset");
        }
        cAVLCReader.readTrailingBits();
        return inputStream;
    }

    public void write(OutputStream outputStream) throws IOException {
        int i;
        CAVLCWriter cAVLCWriter = new CAVLCWriter(outputStream);
        cAVLCWriter.writeUE(this.pic_parameter_set_id, "PPS: pic_parameter_set_id");
        cAVLCWriter.writeUE(this.seq_parameter_set_id, "PPS: seq_parameter_set_id");
        cAVLCWriter.writeBool(this.entropy_coding_mode_flag, "PPS: entropy_coding_mode_flag");
        cAVLCWriter.writeBool(this.bottom_field_pic_order_in_frame_present_flag, "PPS: pic_order_present_flag");
        cAVLCWriter.writeUE(this.num_slice_groups_minus1, "PPS: num_slice_groups_minus1");
        String str = "PPS: ";
        if (this.num_slice_groups_minus1 > null) {
            cAVLCWriter.writeUE(this.slice_group_map_type, "PPS: slice_group_map_type");
            outputStream = new int[1];
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            int i2 = this.slice_group_map_type;
            if (i2 == 0) {
                for (outputStream = null; outputStream <= this.num_slice_groups_minus1; outputStream++) {
                    cAVLCWriter.writeUE(iArr2[outputStream], str);
                }
            } else if (i2 == 2) {
                for (i = 0; i < this.num_slice_groups_minus1; i++) {
                    cAVLCWriter.writeUE(outputStream[i], str);
                    cAVLCWriter.writeUE(iArr[i], str);
                }
            } else {
                outputStream = 3;
                if (!(i2 == 3 || i2 == 4)) {
                    if (i2 != 5) {
                        if (i2 == 6) {
                            i = this.num_slice_groups_minus1;
                            if (i + 1 <= 4) {
                                outputStream = i + 1 > 2 ? 2 : true;
                            }
                            cAVLCWriter.writeUE(this.slice_group_id.length, str);
                            int i3 = 0;
                            while (true) {
                                iArr2 = this.slice_group_id;
                                if (i3 > iArr2.length) {
                                    break;
                                }
                                cAVLCWriter.writeU(iArr2[i3], outputStream);
                                i3++;
                            }
                        }
                    }
                }
                cAVLCWriter.writeBool(this.slice_group_change_direction_flag, "PPS: slice_group_change_direction_flag");
                cAVLCWriter.writeUE(this.slice_group_change_rate_minus1, "PPS: slice_group_change_rate_minus1");
            }
        }
        cAVLCWriter.writeUE(this.num_ref_idx_l0_active_minus1, "PPS: num_ref_idx_l0_active_minus1");
        cAVLCWriter.writeUE(this.num_ref_idx_l1_active_minus1, "PPS: num_ref_idx_l1_active_minus1");
        cAVLCWriter.writeBool(this.weighted_pred_flag, "PPS: weighted_pred_flag");
        cAVLCWriter.writeNBit((long) this.weighted_bipred_idc, 2, "PPS: weighted_bipred_idc");
        cAVLCWriter.writeSE(this.pic_init_qp_minus26, "PPS: pic_init_qp_minus26");
        cAVLCWriter.writeSE(this.pic_init_qs_minus26, "PPS: pic_init_qs_minus26");
        cAVLCWriter.writeSE(this.chroma_qp_index_offset, "PPS: chroma_qp_index_offset");
        cAVLCWriter.writeBool(this.deblocking_filter_control_present_flag, "PPS: deblocking_filter_control_present_flag");
        cAVLCWriter.writeBool(this.constrained_intra_pred_flag, "PPS: constrained_intra_pred_flag");
        cAVLCWriter.writeBool(this.redundant_pic_cnt_present_flag, "PPS: redundant_pic_cnt_present_flag");
        outputStream = this.extended;
        if (outputStream != null) {
            cAVLCWriter.writeBool(outputStream.transform_8x8_mode_flag, "PPS: transform_8x8_mode_flag");
            cAVLCWriter.writeBool(this.extended.scalindMatrix != null ? true : null, "PPS: scalindMatrix");
            if (this.extended.scalindMatrix != null) {
                outputStream = null;
                while (true) {
                    PictureParameterSet$PPSExt pictureParameterSet$PPSExt = this.extended;
                    if (outputStream >= (pictureParameterSet$PPSExt.transform_8x8_mode_flag * 2) + 6) {
                        break;
                    }
                    ScalingList[] scalingListArr;
                    if (outputStream < 6) {
                        cAVLCWriter.writeBool(pictureParameterSet$PPSExt.scalindMatrix.ScalingList4x4[outputStream] != null, str);
                        scalingListArr = this.extended.scalindMatrix.ScalingList4x4;
                        if (scalingListArr[outputStream] != null) {
                            scalingListArr[outputStream].write(cAVLCWriter);
                        }
                    } else {
                        i = outputStream - 6;
                        cAVLCWriter.writeBool(pictureParameterSet$PPSExt.scalindMatrix.ScalingList8x8[i] != null, str);
                        scalingListArr = this.extended.scalindMatrix.ScalingList8x8;
                        if (scalingListArr[i] != null) {
                            scalingListArr[i].write(cAVLCWriter);
                        }
                    }
                    outputStream++;
                }
            }
            cAVLCWriter.writeSE(this.extended.second_chroma_qp_index_offset, str);
        }
        cAVLCWriter.writeTrailingBits();
    }

    public int hashCode() {
        int i;
        int i2 = 1231;
        int hashCode = (((((((((Arrays.hashCode(this.bottom_right) + 31) * 31) + this.chroma_qp_index_offset) * 31) + (this.constrained_intra_pred_flag ? 1231 : 1237)) * 31) + (this.deblocking_filter_control_present_flag ? 1231 : 1237)) * 31) + (this.entropy_coding_mode_flag ? 1231 : 1237)) * 31;
        PictureParameterSet$PPSExt pictureParameterSet$PPSExt = this.extended;
        if (pictureParameterSet$PPSExt == null) {
            i = 0;
        } else {
            i = pictureParameterSet$PPSExt.hashCode();
        }
        hashCode = (((((((((((((((((((((((((((((((((hashCode + i) * 31) + this.num_ref_idx_l0_active_minus1) * 31) + this.num_ref_idx_l1_active_minus1) * 31) + this.num_slice_groups_minus1) * 31) + this.pic_init_qp_minus26) * 31) + this.pic_init_qs_minus26) * 31) + (this.bottom_field_pic_order_in_frame_present_flag ? 1231 : 1237)) * 31) + this.pic_parameter_set_id) * 31) + (this.redundant_pic_cnt_present_flag ? 1231 : 1237)) * 31) + Arrays.hashCode(this.run_length_minus1)) * 31) + this.seq_parameter_set_id) * 31) + (this.slice_group_change_direction_flag ? 1231 : 1237)) * 31) + this.slice_group_change_rate_minus1) * 31) + Arrays.hashCode(this.slice_group_id)) * 31) + this.slice_group_map_type) * 31) + Arrays.hashCode(this.top_left)) * 31) + this.weighted_bipred_idc) * 31;
        if (!this.weighted_pred_flag) {
            i2 = 1237;
        }
        return hashCode + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PictureParameterSet.class != obj.getClass()) {
            return false;
        }
        PictureParameterSet pictureParameterSet = (PictureParameterSet) obj;
        if (!Arrays.equals(this.bottom_right, pictureParameterSet.bottom_right) || this.chroma_qp_index_offset != pictureParameterSet.chroma_qp_index_offset || this.constrained_intra_pred_flag != pictureParameterSet.constrained_intra_pred_flag || this.deblocking_filter_control_present_flag != pictureParameterSet.deblocking_filter_control_present_flag || this.entropy_coding_mode_flag != pictureParameterSet.entropy_coding_mode_flag) {
            return false;
        }
        PictureParameterSet$PPSExt pictureParameterSet$PPSExt = this.extended;
        if (pictureParameterSet$PPSExt == null) {
            if (pictureParameterSet.extended != null) {
                return false;
            }
        } else if (!pictureParameterSet$PPSExt.equals(pictureParameterSet.extended)) {
            return false;
        }
        return this.num_ref_idx_l0_active_minus1 == pictureParameterSet.num_ref_idx_l0_active_minus1 && this.num_ref_idx_l1_active_minus1 == pictureParameterSet.num_ref_idx_l1_active_minus1 && this.num_slice_groups_minus1 == pictureParameterSet.num_slice_groups_minus1 && this.pic_init_qp_minus26 == pictureParameterSet.pic_init_qp_minus26 && this.pic_init_qs_minus26 == pictureParameterSet.pic_init_qs_minus26 && this.bottom_field_pic_order_in_frame_present_flag == pictureParameterSet.bottom_field_pic_order_in_frame_present_flag && this.pic_parameter_set_id == pictureParameterSet.pic_parameter_set_id && this.redundant_pic_cnt_present_flag == pictureParameterSet.redundant_pic_cnt_present_flag && Arrays.equals(this.run_length_minus1, pictureParameterSet.run_length_minus1) && this.seq_parameter_set_id == pictureParameterSet.seq_parameter_set_id && this.slice_group_change_direction_flag == pictureParameterSet.slice_group_change_direction_flag && this.slice_group_change_rate_minus1 == pictureParameterSet.slice_group_change_rate_minus1 && Arrays.equals(this.slice_group_id, pictureParameterSet.slice_group_id) && this.slice_group_map_type == pictureParameterSet.slice_group_map_type && Arrays.equals(this.top_left, pictureParameterSet.top_left) && this.weighted_bipred_idc == pictureParameterSet.weighted_bipred_idc && this.weighted_pred_flag == pictureParameterSet.weighted_pred_flag;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PictureParameterSet{\n       entropy_coding_mode_flag=");
        stringBuilder.append(this.entropy_coding_mode_flag);
        stringBuilder.append(",\n       num_ref_idx_l0_active_minus1=");
        stringBuilder.append(this.num_ref_idx_l0_active_minus1);
        stringBuilder.append(",\n       num_ref_idx_l1_active_minus1=");
        stringBuilder.append(this.num_ref_idx_l1_active_minus1);
        stringBuilder.append(",\n       slice_group_change_rate_minus1=");
        stringBuilder.append(this.slice_group_change_rate_minus1);
        stringBuilder.append(",\n       pic_parameter_set_id=");
        stringBuilder.append(this.pic_parameter_set_id);
        stringBuilder.append(",\n       seq_parameter_set_id=");
        stringBuilder.append(this.seq_parameter_set_id);
        stringBuilder.append(",\n       pic_order_present_flag=");
        stringBuilder.append(this.bottom_field_pic_order_in_frame_present_flag);
        stringBuilder.append(",\n       num_slice_groups_minus1=");
        stringBuilder.append(this.num_slice_groups_minus1);
        stringBuilder.append(",\n       slice_group_map_type=");
        stringBuilder.append(this.slice_group_map_type);
        stringBuilder.append(",\n       weighted_pred_flag=");
        stringBuilder.append(this.weighted_pred_flag);
        stringBuilder.append(",\n       weighted_bipred_idc=");
        stringBuilder.append(this.weighted_bipred_idc);
        stringBuilder.append(",\n       pic_init_qp_minus26=");
        stringBuilder.append(this.pic_init_qp_minus26);
        stringBuilder.append(",\n       pic_init_qs_minus26=");
        stringBuilder.append(this.pic_init_qs_minus26);
        stringBuilder.append(",\n       chroma_qp_index_offset=");
        stringBuilder.append(this.chroma_qp_index_offset);
        stringBuilder.append(",\n       deblocking_filter_control_present_flag=");
        stringBuilder.append(this.deblocking_filter_control_present_flag);
        stringBuilder.append(",\n       constrained_intra_pred_flag=");
        stringBuilder.append(this.constrained_intra_pred_flag);
        stringBuilder.append(",\n       redundant_pic_cnt_present_flag=");
        stringBuilder.append(this.redundant_pic_cnt_present_flag);
        stringBuilder.append(",\n       top_left=");
        stringBuilder.append(this.top_left);
        stringBuilder.append(",\n       bottom_right=");
        stringBuilder.append(this.bottom_right);
        stringBuilder.append(",\n       run_length_minus1=");
        stringBuilder.append(this.run_length_minus1);
        stringBuilder.append(",\n       slice_group_change_direction_flag=");
        stringBuilder.append(this.slice_group_change_direction_flag);
        stringBuilder.append(",\n       slice_group_id=");
        stringBuilder.append(this.slice_group_id);
        stringBuilder.append(",\n       extended=");
        stringBuilder.append(this.extended);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
