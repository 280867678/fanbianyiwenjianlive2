package com.googlecode.mp4parser.authoring.tracks.p233a;

import com.googlecode.mp4parser.p249d.p251b.C7457b;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.a.f */
/* loaded from: classes4.dex */
public class C7275f {
    public C7275f(InputStream inputStream) throws IOException {
        C7457b bVar = new C7457b(inputStream);
        bVar.m45178a(4, "sps_video_parameter_set_id");
        int a = (int) bVar.m45178a(3, "sps_max_sub_layers_minus1");
        bVar.m45171c("sps_temporal_id_nesting_flag");
        m45815a(a, bVar);
        bVar.m45176a("sps_seq_parameter_set_id");
        if (bVar.m45176a("chroma_format_idc") == 3) {
            bVar.m45188b();
            bVar.m45176a("pic_width_in_luma_samples");
            bVar.m45176a("pic_width_in_luma_samples");
            if (bVar.m45171c("conformance_window_flag")) {
                bVar.m45176a("conf_win_left_offset");
                bVar.m45176a("conf_win_right_offset");
                bVar.m45176a("conf_win_top_offset");
                bVar.m45176a("conf_win_bottom_offset");
            }
        }
        bVar.m45176a("bit_depth_luma_minus8");
        bVar.m45176a("bit_depth_chroma_minus8");
        bVar.m45176a("log2_max_pic_order_cnt_lsb_minus4");
        boolean c = bVar.m45171c("sps_sub_layer_ordering_info_present_flag");
        int i = 0;
        int i2 = (a - (c ? 0 : a)) + 1;
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        int[] iArr3 = new int[i2];
        for (i = !c ? a : i; i <= a; i++) {
            iArr[i] = bVar.m45176a("sps_max_dec_pic_buffering_minus1[" + i + "]");
            iArr2[i] = bVar.m45176a("sps_max_num_reorder_pics[" + i + "]");
            iArr3[i] = bVar.m45176a("sps_max_latency_increase_plus1[" + i + "]");
        }
        bVar.m45176a("log2_min_luma_coding_block_size_minus3");
        bVar.m45176a("log2_diff_max_min_luma_coding_block_size");
        bVar.m45176a("log2_min_transform_block_size_minus2");
        bVar.m45176a("log2_diff_max_min_transform_block_size");
        bVar.m45176a("max_transform_hierarchy_depth_inter");
        bVar.m45176a("max_transform_hierarchy_depth_intra");
        if (bVar.m45171c("scaling_list_enabled_flag") && bVar.m45171c("sps_scaling_list_data_present_flag")) {
            m45814a(bVar);
        }
        bVar.m45171c("amp_enabled_flag");
        bVar.m45171c("sample_adaptive_offset_enabled_flag");
        if (bVar.m45171c("pcm_enabled_flag")) {
            bVar.m45178a(4, "pcm_sample_bit_depth_luma_minus1");
            bVar.m45178a(4, "pcm_sample_bit_depth_chroma_minus1");
            bVar.m45176a("log2_min_pcm_luma_coding_block_size_minus3");
        }
    }

    /* renamed from: a */
    private void m45814a(C7457b bVar) throws IOException {
        int i = 4;
        boolean[][] zArr = new boolean[4];
        int[][] iArr = new int[4];
        int[][] iArr2 = new int[2];
        int[][][] iArr3 = new int[4][];
        int i2 = 0;
        while (i2 < i) {
            int i3 = 0;
            while (true) {
                int i4 = 6;
                if (i3 < (i2 == 3 ? 2 : 6)) {
                    zArr[i2] = new boolean[i2 == 3 ? 2 : 6];
                    iArr[i2] = new int[i2 == 3 ? 2 : 6];
                    if (i2 == 3) {
                        i4 = 2;
                    }
                    iArr3[i2] = new int[i4];
                    zArr[i2][i3] = bVar.m45190a();
                    if (!zArr[i2][i3]) {
                        iArr[i2][i3] = bVar.m45176a("scaling_list_pred_matrix_id_delta[" + i2 + "][" + i3 + "]");
                    } else {
                        int min = Math.min(64, 1 << ((i2 << 1) + i));
                        int i5 = 8;
                        if (i2 > 1) {
                            int i6 = i2 - 2;
                            iArr2[i6][i3] = bVar.m45173b("scaling_list_dc_coef_minus8[" + i2 + "- 2][" + i3 + "]");
                            i5 = 8 + iArr2[i6][i3];
                        }
                        iArr3[i2][i3] = new int[min];
                        for (int i7 = 0; i7 < min; i7++) {
                            i5 = ((i5 + bVar.m45173b("scaling_list_delta_coef ")) + 256) % 256;
                            iArr3[i2][i3][i7] = i5;
                        }
                    }
                    i3++;
                    i = 4;
                }
            }
            i2++;
            i = 4;
        }
    }

    /* renamed from: a */
    private void m45815a(int i, C7457b bVar) throws IOException {
        int[] iArr;
        boolean[] zArr;
        int i2 = i;
        bVar.m45174b(2, "general_profile_space");
        bVar.m45171c("general_tier_flag");
        bVar.m45174b(5, "general_profile_idc");
        boolean[] zArr2 = new boolean[32];
        for (int i3 = 0; i3 < 32; i3++) {
            zArr2[i3] = bVar.m45190a();
        }
        bVar.m45171c("general_progressive_source_flag");
        bVar.m45171c("general_interlaced_source_flag");
        bVar.m45171c("general_non_packed_constraint_flag");
        bVar.m45171c("general_frame_only_constraint_flag");
        bVar.m45178a(44, "general_reserved_zero_44bits");
        bVar.m45186c();
        boolean[] zArr3 = new boolean[i2];
        boolean[] zArr4 = new boolean[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            zArr3[i4] = bVar.m45171c("sub_layer_profile_present_flag[" + i4 + "]");
            zArr4[i4] = bVar.m45171c("sub_layer_level_present_flag[" + i4 + "]");
        }
        if (i2 > 0) {
            int[] iArr2 = new int[8];
            for (int i5 = i2; i5 < 8; i5++) {
                iArr2[i5] = bVar.m45174b(2, "reserved_zero_2bits[" + i5 + "]");
            }
        }
        int[] iArr3 = new int[i2];
        boolean[] zArr5 = new boolean[i2];
        int[] iArr4 = new int[i2];
        boolean[][] zArr6 = (boolean[][]) Array.newInstance(boolean.class, i2, 32);
        boolean[] zArr7 = new boolean[i2];
        boolean[] zArr8 = new boolean[i2];
        boolean[] zArr9 = new boolean[i2];
        boolean[] zArr10 = new boolean[i2];
        long[] jArr = new long[i2];
        int[] iArr5 = new int[i2];
        int i6 = 0;
        while (i6 < i2) {
            if (zArr3[i6]) {
                StringBuilder sb = new StringBuilder();
                zArr = zArr3;
                sb.append("sub_layer_profile_space[");
                sb.append(i6);
                sb.append("]");
                iArr3[i6] = bVar.m45174b(2, sb.toString());
                zArr5[i6] = bVar.m45171c("sub_layer_tier_flag[" + i6 + "]");
                iArr4[i6] = bVar.m45174b(5, "sub_layer_profile_idc[" + i6 + "]");
                for (int i7 = 0; i7 < 32; i7++) {
                    boolean[] zArr11 = zArr6[i6];
                    StringBuilder sb2 = new StringBuilder();
                    iArr3 = iArr3;
                    sb2.append("sub_layer_profile_compatibility_flag[");
                    sb2.append(i6);
                    sb2.append("][");
                    sb2.append(i7);
                    sb2.append("]");
                    zArr11[i7] = bVar.m45171c(sb2.toString());
                }
                iArr = iArr3;
                zArr7[i6] = bVar.m45171c("sub_layer_progressive_source_flag[" + i6 + "]");
                zArr8[i6] = bVar.m45171c("sub_layer_interlaced_source_flag[" + i6 + "]");
                zArr9[i6] = bVar.m45171c("sub_layer_non_packed_constraint_flag[" + i6 + "]");
                zArr10[i6] = bVar.m45171c("sub_layer_frame_only_constraint_flag[" + i6 + "]");
                jArr[i6] = bVar.m45189a(44);
            } else {
                zArr = zArr3;
                iArr = iArr3;
            }
            if (zArr4[i6]) {
                iArr5[i6] = bVar.m45174b(8, "sub_layer_level_idc[" + i6 + "]");
            }
            i6++;
            i2 = i;
            zArr3 = zArr;
            iArr3 = iArr;
        }
    }
}
