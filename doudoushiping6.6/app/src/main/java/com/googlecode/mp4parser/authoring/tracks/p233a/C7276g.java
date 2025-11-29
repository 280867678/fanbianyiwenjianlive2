package com.googlecode.mp4parser.authoring.tracks.p233a;

import com.googlecode.mp4parser.p249d.p251b.C7457b;
import com.googlecode.mp4parser.p254f.C7465b;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.a.g */
/* loaded from: classes4.dex */
public class C7276g {

    /* renamed from: a */
    ByteBuffer f24187a;

    /* renamed from: b */
    int f24188b;

    public C7276g(ByteBuffer byteBuffer) throws IOException {
        this.f24187a = byteBuffer;
        C7457b bVar = new C7457b(Channels.newInputStream(new C7465b((ByteBuffer) byteBuffer.position(0))));
        this.f24188b = bVar.m45174b(4, "vps_parameter_set_id");
        bVar.m45174b(2, "vps_reserved_three_2bits");
        bVar.m45174b(6, "vps_max_layers_minus1");
        int b = bVar.m45174b(3, "vps_max_sub_layers_minus1");
        bVar.m45171c("vps_temporal_id_nesting_flag");
        bVar.m45174b(16, "vps_reserved_0xffff_16bits");
        m45811a(b, bVar);
        boolean c = bVar.m45171c("vps_sub_layer_ordering_info_present_flag");
        int[] iArr = new int[c ? 1 : b + 1];
        int[] iArr2 = new int[c ? 1 : b + 1];
        int[] iArr3 = new int[c ? 1 : b + 1];
        for (int i = c ? 0 : b; i <= b; i++) {
            iArr[i] = bVar.m45176a("vps_max_dec_pic_buffering_minus1[" + i + "]");
            iArr2[i] = bVar.m45176a("vps_max_dec_pic_buffering_minus1[" + i + "]");
            iArr3[i] = bVar.m45176a("vps_max_dec_pic_buffering_minus1[" + i + "]");
        }
        int b2 = bVar.m45174b(6, "vps_max_layer_id");
        int a = bVar.m45176a("vps_num_layer_sets_minus1");
        boolean[][] zArr = (boolean[][]) Array.newInstance(boolean.class, a, b2);
        for (int i2 = 1; i2 <= a; i2++) {
            for (int i3 = 0; i3 <= b2; i3++) {
                boolean[] zArr2 = zArr[i2];
                zArr2[i3] = bVar.m45171c("layer_id_included_flag[" + i2 + "][" + i3 + "]");
            }
        }
        if (bVar.m45171c("vps_timing_info_present_flag")) {
            bVar.m45174b(32, "vps_num_units_in_tick");
            bVar.m45174b(32, "vps_time_scale");
            if (bVar.m45171c("vps_poc_proportional_to_timing_flag")) {
                bVar.m45176a("vps_num_ticks_poc_diff_one_minus1");
            }
            int a2 = bVar.m45176a("vps_num_hrd_parameters");
            int[] iArr4 = new int[a2];
            boolean[] zArr3 = new boolean[a2];
            for (int i4 = 0; i4 < a2; i4++) {
                iArr4[i4] = bVar.m45176a("hrd_layer_set_idx[" + i4 + "]");
                if (i4 > 0) {
                    zArr3[i4] = bVar.m45171c("cprms_present_flag[" + i4 + "]");
                } else {
                    zArr3[0] = true;
                }
                m45810a(zArr3[i4], b, bVar);
            }
        }
        if (bVar.m45171c("vps_extension_flag")) {
            while (bVar.m45185d()) {
                bVar.m45171c("vps_extension_data_flag");
            }
        }
        bVar.m45165l();
    }

    /* renamed from: a */
    public void m45811a(int i, C7457b bVar) throws IOException {
        boolean[] zArr;
        int i2 = i;
        bVar.m45174b(2, "general_profile_space ");
        bVar.m45171c("general_tier_flag");
        bVar.m45174b(5, "general_profile_idc");
        boolean[] zArr2 = new boolean[32];
        for (int i3 = 0; i3 < 32; i3++) {
            zArr2[i3] = bVar.m45171c("general_profile_compatibility_flag[" + i3 + "]");
        }
        bVar.m45171c("general_progressive_source_flag");
        bVar.m45171c("general_interlaced_source_flag");
        bVar.m45171c("general_non_packed_constraint_flag");
        bVar.m45171c("general_frame_only_constraint_flag");
        bVar.m45174b(44, "general_reserved_zero_44bits");
        bVar.m45174b(8, "general_level_idc");
        boolean[] zArr3 = new boolean[i2];
        boolean[] zArr4 = new boolean[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            zArr3[i4] = bVar.m45171c("sub_layer_profile_present_flag[" + i4 + "]");
            zArr4[i4] = bVar.m45171c("sub_layer_level_present_flag[" + i4 + "]");
        }
        if (i2 > 0) {
            for (int i5 = i2; i5 < 8; i5++) {
                bVar.m45174b(2, "reserved_zero_2bits");
            }
        }
        int[] iArr = new int[i2];
        boolean[] zArr5 = new boolean[i2];
        int[] iArr2 = new int[i2];
        boolean[][] zArr6 = (boolean[][]) Array.newInstance(boolean.class, i2, 32);
        boolean[] zArr7 = new boolean[i2];
        boolean[] zArr8 = new boolean[i2];
        boolean[] zArr9 = new boolean[i2];
        boolean[] zArr10 = new boolean[i2];
        int[] iArr3 = new int[i2];
        int i6 = 0;
        while (i6 < i2) {
            if (zArr3[i6]) {
                iArr[i6] = bVar.m45174b(2, "sub_layer_profile_space[" + i6 + "]");
                zArr5[i6] = bVar.m45171c("sub_layer_tier_flag[" + i6 + "]");
                iArr2[i6] = bVar.m45174b(5, "sub_layer_profile_idc[" + i6 + "]");
                for (int i7 = 0; i7 < 32; i7++) {
                    boolean[] zArr11 = zArr6[i6];
                    StringBuilder sb = new StringBuilder();
                    zArr3 = zArr3;
                    sb.append("sub_layer_profile_compatibility_flag[");
                    sb.append(i6);
                    sb.append("][");
                    sb.append(i7);
                    sb.append("]");
                    zArr11[i7] = bVar.m45171c(sb.toString());
                }
                zArr = zArr3;
                zArr7[i6] = bVar.m45171c("sub_layer_progressive_source_flag[" + i6 + "]");
                zArr8[i6] = bVar.m45171c("sub_layer_interlaced_source_flag[" + i6 + "]");
                zArr9[i6] = bVar.m45171c("sub_layer_non_packed_constraint_flag[" + i6 + "]");
                zArr10[i6] = bVar.m45171c("sub_layer_frame_only_constraint_flag[" + i6 + "]");
                bVar.m45178a(44, "reserved");
            } else {
                zArr = zArr3;
            }
            if (zArr4[i6]) {
                iArr3[i6] = bVar.m45174b(8, "sub_layer_level_idc");
            }
            i6++;
            i2 = i;
            zArr3 = zArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m45810a(boolean r12, int r13, com.googlecode.mp4parser.p249d.p251b.C7457b r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.googlecode.mp4parser.authoring.tracks.p233a.C7276g.m45810a(boolean, int, com.googlecode.mp4parser.d.b.b):void");
    }

    /* renamed from: a */
    void m45812a(int i, int i2, boolean z, C7457b bVar) throws IOException {
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        int[] iArr3 = new int[i2];
        int[] iArr4 = new int[i2];
        boolean[] zArr = new boolean[i2];
        for (int i3 = 0; i3 <= i2; i3++) {
            iArr[i3] = bVar.m45176a("bit_rate_value_minus1[" + i3 + "]");
            iArr2[i3] = bVar.m45176a("cpb_size_value_minus1[" + i3 + "]");
            if (z) {
                iArr3[i3] = bVar.m45176a("cpb_size_du_value_minus1[" + i3 + "]");
                iArr4[i3] = bVar.m45176a("bit_rate_du_value_minus1[" + i3 + "]");
            }
            zArr[i3] = bVar.m45171c("cbr_flag[" + i3 + "]");
        }
    }

    /* renamed from: a */
    public ByteBuffer m45813a() {
        return this.f24187a;
    }
}
