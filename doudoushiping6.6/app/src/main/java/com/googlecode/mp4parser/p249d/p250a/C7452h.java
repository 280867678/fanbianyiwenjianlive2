package com.googlecode.mp4parser.p249d.p250a;

import com.googlecode.mp4parser.p249d.p250a.C7453i;
import com.googlecode.mp4parser.p249d.p251b.C7457b;
import com.googlecode.mp4parser.p249d.p252c.C7460b;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.googlecode.mp4parser.d.a.h */
/* loaded from: classes4.dex */
public class C7452h extends AbstractC7445b {

    /* renamed from: A */
    public boolean f24843A;

    /* renamed from: B */
    public int f24844B;

    /* renamed from: C */
    public int f24845C;

    /* renamed from: D */
    public int f24846D;

    /* renamed from: E */
    public boolean f24847E;

    /* renamed from: F */
    public boolean f24848F;

    /* renamed from: G */
    public boolean f24849G;

    /* renamed from: H */
    public int f24850H;

    /* renamed from: I */
    public int f24851I;

    /* renamed from: J */
    public int f24852J;

    /* renamed from: K */
    public int f24853K;

    /* renamed from: L */
    public int[] f24854L;

    /* renamed from: M */
    public C7453i f24855M;

    /* renamed from: N */
    public C7451g f24856N;

    /* renamed from: O */
    public int f24857O;

    /* renamed from: a */
    public int f24858a;

    /* renamed from: b */
    public boolean f24859b;

    /* renamed from: c */
    public boolean f24860c;

    /* renamed from: d */
    public boolean f24861d;

    /* renamed from: e */
    public int f24862e;

    /* renamed from: f */
    public boolean f24863f;

    /* renamed from: g */
    public boolean f24864g;

    /* renamed from: h */
    public boolean f24865h;

    /* renamed from: i */
    public C7446c f24866i;

    /* renamed from: j */
    public int f24867j;

    /* renamed from: k */
    public int f24868k;

    /* renamed from: l */
    public int f24869l;

    /* renamed from: m */
    public int f24870m;

    /* renamed from: n */
    public int f24871n;

    /* renamed from: o */
    public int f24872o;

    /* renamed from: p */
    public boolean f24873p;

    /* renamed from: q */
    public int f24874q;

    /* renamed from: r */
    public long f24875r;

    /* renamed from: s */
    public boolean f24876s;

    /* renamed from: t */
    public boolean f24877t;

    /* renamed from: u */
    public boolean f24878u;

    /* renamed from: v */
    public boolean f24879v;

    /* renamed from: w */
    public boolean f24880w;

    /* renamed from: x */
    public boolean f24881x;

    /* renamed from: y */
    public int f24882y;

    /* renamed from: z */
    public int f24883z;

    /* renamed from: a */
    public static C7452h m45197a(InputStream inputStream) throws IOException {
        C7457b bVar = new C7457b(inputStream);
        C7452h hVar = new C7452h();
        hVar.f24874q = (int) bVar.m45178a(8, "SPS: profile_idc");
        hVar.f24876s = bVar.m45171c("SPS: constraint_set_0_flag");
        hVar.f24877t = bVar.m45171c("SPS: constraint_set_1_flag");
        hVar.f24878u = bVar.m45171c("SPS: constraint_set_2_flag");
        hVar.f24879v = bVar.m45171c("SPS: constraint_set_3_flag");
        hVar.f24880w = bVar.m45171c("SPS: constraint_set_4_flag");
        hVar.f24881x = bVar.m45171c("SPS: constraint_set_5_flag");
        hVar.f24875r = bVar.m45178a(2, "SPS: reserved_zero_2bits");
        hVar.f24882y = (int) bVar.m45178a(8, "SPS: level_idc");
        hVar.f24883z = bVar.m45176a("SPS: seq_parameter_set_id");
        int i = hVar.f24874q;
        if (i == 100 || i == 110 || i == 122 || i == 144) {
            hVar.f24866i = C7446c.m45208a(bVar.m45176a("SPS: chroma_format_idc"));
            if (hVar.f24866i == C7446c.f24798d) {
                hVar.f24843A = bVar.m45171c("SPS: residual_color_transform_flag");
            }
            hVar.f24871n = bVar.m45176a("SPS: bit_depth_luma_minus8");
            hVar.f24872o = bVar.m45176a("SPS: bit_depth_chroma_minus8");
            hVar.f24873p = bVar.m45171c("SPS: qpprime_y_zero_transform_bypass_flag");
            if (bVar.m45171c("SPS: seq_scaling_matrix_present_lag")) {
                m45198a(bVar, hVar);
            }
        } else {
            hVar.f24866i = C7446c.f24796b;
        }
        hVar.f24867j = bVar.m45176a("SPS: log2_max_frame_num_minus4");
        hVar.f24858a = bVar.m45176a("SPS: pic_order_cnt_type");
        int i2 = hVar.f24858a;
        if (i2 == 0) {
            hVar.f24868k = bVar.m45176a("SPS: log2_max_pic_order_cnt_lsb_minus4");
        } else if (i2 == 1) {
            hVar.f24860c = bVar.m45171c("SPS: delta_pic_order_always_zero_flag");
            hVar.f24844B = bVar.m45173b("SPS: offset_for_non_ref_pic");
            hVar.f24845C = bVar.m45173b("SPS: offset_for_top_to_bottom_field");
            hVar.f24857O = bVar.m45176a("SPS: num_ref_frames_in_pic_order_cnt_cycle");
            hVar.f24854L = new int[hVar.f24857O];
            for (int i3 = 0; i3 < hVar.f24857O; i3++) {
                int[] iArr = hVar.f24854L;
                iArr[i3] = bVar.m45173b("SPS: offsetForRefFrame [" + i3 + "]");
            }
        }
        hVar.f24846D = bVar.m45176a("SPS: num_ref_frames");
        hVar.f24847E = bVar.m45171c("SPS: gaps_in_frame_num_value_allowed_flag");
        hVar.f24870m = bVar.m45176a("SPS: pic_width_in_mbs_minus1");
        hVar.f24869l = bVar.m45176a("SPS: pic_height_in_map_units_minus1");
        hVar.f24848F = bVar.m45171c("SPS: frame_mbs_only_flag");
        if (!hVar.f24848F) {
            hVar.f24864g = bVar.m45171c("SPS: mb_adaptive_frame_field_flag");
        }
        hVar.f24865h = bVar.m45171c("SPS: direct_8x8_inference_flag");
        hVar.f24849G = bVar.m45171c("SPS: frame_cropping_flag");
        if (hVar.f24849G) {
            hVar.f24850H = bVar.m45176a("SPS: frame_crop_left_offset");
            hVar.f24851I = bVar.m45176a("SPS: frame_crop_right_offset");
            hVar.f24852J = bVar.m45176a("SPS: frame_crop_top_offset");
            hVar.f24853K = bVar.m45176a("SPS: frame_crop_bottom_offset");
        }
        if (bVar.m45171c("SPS: vui_parameters_present_flag")) {
            hVar.f24855M = m45199a(bVar);
        }
        bVar.m45165l();
        return hVar;
    }

    /* renamed from: a */
    private static void m45198a(C7457b bVar, C7452h hVar) throws IOException {
        hVar.f24856N = new C7451g();
        for (int i = 0; i < 8; i++) {
            if (bVar.m45171c("SPS: seqScalingListPresentFlag")) {
                C7451g gVar = hVar.f24856N;
                gVar.f24841a = new C7450f[8];
                gVar.f24842b = new C7450f[8];
                if (i < 6) {
                    gVar.f24841a[i] = C7450f.m45203a(bVar, 16);
                } else {
                    gVar.f24842b[i - 6] = C7450f.m45203a(bVar, 64);
                }
            }
        }
    }

    /* renamed from: a */
    private static C7453i m45199a(C7457b bVar) throws IOException {
        C7453i iVar = new C7453i();
        iVar.f24884a = bVar.m45171c("VUI: aspect_ratio_info_present_flag");
        if (iVar.f24884a) {
            iVar.f24908y = C7444a.m45210a((int) bVar.m45178a(8, "VUI: aspect_ratio"));
            if (iVar.f24908y == C7444a.f24793a) {
                iVar.f24885b = (int) bVar.m45178a(16, "VUI: sar_width");
                iVar.f24886c = (int) bVar.m45178a(16, "VUI: sar_height");
            }
        }
        iVar.f24887d = bVar.m45171c("VUI: overscan_info_present_flag");
        if (iVar.f24887d) {
            iVar.f24888e = bVar.m45171c("VUI: overscan_appropriate_flag");
        }
        iVar.f24889f = bVar.m45171c("VUI: video_signal_type_present_flag");
        if (iVar.f24889f) {
            iVar.f24890g = (int) bVar.m45178a(3, "VUI: video_format");
            iVar.f24891h = bVar.m45171c("VUI: video_full_range_flag");
            iVar.f24892i = bVar.m45171c("VUI: colour_description_present_flag");
            if (iVar.f24892i) {
                iVar.f24893j = (int) bVar.m45178a(8, "VUI: colour_primaries");
                iVar.f24894k = (int) bVar.m45178a(8, "VUI: transfer_characteristics");
                iVar.f24895l = (int) bVar.m45178a(8, "VUI: matrix_coefficients");
            }
        }
        iVar.f24896m = bVar.m45171c("VUI: chroma_loc_info_present_flag");
        if (iVar.f24896m) {
            iVar.f24897n = bVar.m45176a("VUI chroma_sample_loc_type_top_field");
            iVar.f24898o = bVar.m45176a("VUI chroma_sample_loc_type_bottom_field");
        }
        iVar.f24899p = bVar.m45171c("VUI: timing_info_present_flag");
        if (iVar.f24899p) {
            iVar.f24900q = (int) bVar.m45178a(32, "VUI: num_units_in_tick");
            iVar.f24901r = (int) bVar.m45178a(32, "VUI: time_scale");
            iVar.f24902s = bVar.m45171c("VUI: fixed_frame_rate_flag");
        }
        boolean c = bVar.m45171c("VUI: nal_hrd_parameters_present_flag");
        if (c) {
            iVar.f24905v = m45195b(bVar);
        }
        boolean c2 = bVar.m45171c("VUI: vcl_hrd_parameters_present_flag");
        if (c2) {
            iVar.f24906w = m45195b(bVar);
        }
        if (c || c2) {
            iVar.f24903t = bVar.m45171c("VUI: low_delay_hrd_flag");
        }
        iVar.f24904u = bVar.m45171c("VUI: pic_struct_present_flag");
        if (bVar.m45171c("VUI: bitstream_restriction_flag")) {
            iVar.f24907x = new C7453i.C7454a();
            iVar.f24907x.f24909a = bVar.m45171c("VUI: motion_vectors_over_pic_boundaries_flag");
            iVar.f24907x.f24910b = bVar.m45176a("VUI max_bytes_per_pic_denom");
            iVar.f24907x.f24911c = bVar.m45176a("VUI max_bits_per_mb_denom");
            iVar.f24907x.f24912d = bVar.m45176a("VUI log2_max_mv_length_horizontal");
            iVar.f24907x.f24913e = bVar.m45176a("VUI log2_max_mv_length_vertical");
            iVar.f24907x.f24914f = bVar.m45176a("VUI num_reorder_frames");
            iVar.f24907x.f24915g = bVar.m45176a("VUI max_dec_frame_buffering");
        }
        return iVar;
    }

    /* renamed from: b */
    private static C7447d m45195b(C7457b bVar) throws IOException {
        C7447d dVar = new C7447d();
        dVar.f24802a = bVar.m45176a("SPS: cpb_cnt_minus1");
        dVar.f24803b = (int) bVar.m45178a(4, "HRD: bit_rate_scale");
        dVar.f24804c = (int) bVar.m45178a(4, "HRD: cpb_size_scale");
        dVar.f24805d = new int[dVar.f24802a + 1];
        dVar.f24806e = new int[dVar.f24802a + 1];
        dVar.f24807f = new boolean[dVar.f24802a + 1];
        for (int i = 0; i <= dVar.f24802a; i++) {
            dVar.f24805d[i] = bVar.m45176a("HRD: bit_rate_value_minus1");
            dVar.f24806e[i] = bVar.m45176a("HRD: cpb_size_value_minus1");
            dVar.f24807f[i] = bVar.m45171c("HRD: cbr_flag");
        }
        dVar.f24808g = (int) bVar.m45178a(5, "HRD: initial_cpb_removal_delay_length_minus1");
        dVar.f24809h = (int) bVar.m45178a(5, "HRD: cpb_removal_delay_length_minus1");
        dVar.f24810i = (int) bVar.m45178a(5, "HRD: dpb_output_delay_length_minus1");
        dVar.f24811j = (int) bVar.m45178a(5, "HRD: time_offset_length");
        return dVar;
    }

    @Override // com.googlecode.mp4parser.p249d.p250a.AbstractC7445b
    /* renamed from: a */
    public void mo45196a(OutputStream outputStream) throws IOException {
        C7460b bVar = new C7460b(outputStream);
        bVar.m45146a(this.f24874q, 8, "SPS: profile_idc");
        bVar.m45145a(this.f24876s, "SPS: constraint_set_0_flag");
        bVar.m45145a(this.f24877t, "SPS: constraint_set_1_flag");
        bVar.m45145a(this.f24878u, "SPS: constraint_set_2_flag");
        bVar.m45145a(this.f24879v, "SPS: constraint_set_3_flag");
        bVar.m45146a(0L, 4, "SPS: reserved");
        bVar.m45146a(this.f24882y, 8, "SPS: level_idc");
        bVar.m45147a(this.f24883z, "SPS: seq_parameter_set_id");
        int i = this.f24874q;
        boolean z = false;
        if (i == 100 || i == 110 || i == 122 || i == 144) {
            bVar.m45147a(this.f24866i.m45209a(), "SPS: chroma_format_idc");
            if (this.f24866i == C7446c.f24798d) {
                bVar.m45145a(this.f24843A, "SPS: residual_color_transform_flag");
            }
            bVar.m45147a(this.f24871n, "SPS: ");
            bVar.m45147a(this.f24872o, "SPS: ");
            bVar.m45145a(this.f24873p, "SPS: qpprime_y_zero_transform_bypass_flag");
            bVar.m45145a(this.f24856N != null, "SPS: ");
            if (this.f24856N != null) {
                for (int i2 = 0; i2 < 8; i2++) {
                    if (i2 < 6) {
                        bVar.m45145a(this.f24856N.f24841a[i2] != null, "SPS: ");
                        if (this.f24856N.f24841a[i2] != null) {
                            this.f24856N.f24841a[i2].m45202a(bVar);
                        }
                    } else {
                        int i3 = i2 - 6;
                        bVar.m45145a(this.f24856N.f24842b[i3] != null, "SPS: ");
                        if (this.f24856N.f24842b[i3] != null) {
                            this.f24856N.f24842b[i3].m45202a(bVar);
                        }
                    }
                }
            }
        }
        bVar.m45147a(this.f24867j, "SPS: log2_max_frame_num_minus4");
        bVar.m45147a(this.f24858a, "SPS: pic_order_cnt_type");
        int i4 = this.f24858a;
        if (i4 == 0) {
            bVar.m45147a(this.f24868k, "SPS: log2_max_pic_order_cnt_lsb_minus4");
        } else if (i4 == 1) {
            bVar.m45145a(this.f24860c, "SPS: delta_pic_order_always_zero_flag");
            bVar.m45144b(this.f24844B, "SPS: offset_for_non_ref_pic");
            bVar.m45144b(this.f24845C, "SPS: offset_for_top_to_bottom_field");
            bVar.m45147a(this.f24854L.length, "SPS: ");
            int i5 = 0;
            while (true) {
                int[] iArr = this.f24854L;
                if (i5 >= iArr.length) {
                    break;
                }
                bVar.m45144b(iArr[i5], "SPS: ");
                i5++;
            }
        }
        bVar.m45147a(this.f24846D, "SPS: num_ref_frames");
        bVar.m45145a(this.f24847E, "SPS: gaps_in_frame_num_value_allowed_flag");
        bVar.m45147a(this.f24870m, "SPS: pic_width_in_mbs_minus1");
        bVar.m45147a(this.f24869l, "SPS: pic_height_in_map_units_minus1");
        bVar.m45145a(this.f24848F, "SPS: frame_mbs_only_flag");
        if (!this.f24848F) {
            bVar.m45145a(this.f24864g, "SPS: mb_adaptive_frame_field_flag");
        }
        bVar.m45145a(this.f24865h, "SPS: direct_8x8_inference_flag");
        bVar.m45145a(this.f24849G, "SPS: frame_cropping_flag");
        if (this.f24849G) {
            bVar.m45147a(this.f24850H, "SPS: frame_crop_left_offset");
            bVar.m45147a(this.f24851I, "SPS: frame_crop_right_offset");
            bVar.m45147a(this.f24852J, "SPS: frame_crop_top_offset");
            bVar.m45147a(this.f24853K, "SPS: frame_crop_bottom_offset");
        }
        if (this.f24855M != null) {
            z = true;
        }
        bVar.m45145a(z, "SPS: ");
        C7453i iVar = this.f24855M;
        if (iVar != null) {
            m45200a(iVar, bVar);
        }
        bVar.m45143c();
    }

    /* renamed from: a */
    private void m45200a(C7453i iVar, C7460b bVar) throws IOException {
        bVar.m45145a(iVar.f24884a, "VUI: aspect_ratio_info_present_flag");
        if (iVar.f24884a) {
            bVar.m45146a(iVar.f24908y.m45211a(), 8, "VUI: aspect_ratio");
            if (iVar.f24908y == C7444a.f24793a) {
                bVar.m45146a(iVar.f24885b, 16, "VUI: sar_width");
                bVar.m45146a(iVar.f24886c, 16, "VUI: sar_height");
            }
        }
        bVar.m45145a(iVar.f24887d, "VUI: overscan_info_present_flag");
        if (iVar.f24887d) {
            bVar.m45145a(iVar.f24888e, "VUI: overscan_appropriate_flag");
        }
        bVar.m45145a(iVar.f24889f, "VUI: video_signal_type_present_flag");
        if (iVar.f24889f) {
            bVar.m45146a(iVar.f24890g, 3, "VUI: video_format");
            bVar.m45145a(iVar.f24891h, "VUI: video_full_range_flag");
            bVar.m45145a(iVar.f24892i, "VUI: colour_description_present_flag");
            if (iVar.f24892i) {
                bVar.m45146a(iVar.f24893j, 8, "VUI: colour_primaries");
                bVar.m45146a(iVar.f24894k, 8, "VUI: transfer_characteristics");
                bVar.m45146a(iVar.f24895l, 8, "VUI: matrix_coefficients");
            }
        }
        bVar.m45145a(iVar.f24896m, "VUI: chroma_loc_info_present_flag");
        if (iVar.f24896m) {
            bVar.m45147a(iVar.f24897n, "VUI: chroma_sample_loc_type_top_field");
            bVar.m45147a(iVar.f24898o, "VUI: chroma_sample_loc_type_bottom_field");
        }
        bVar.m45145a(iVar.f24899p, "VUI: timing_info_present_flag");
        if (iVar.f24899p) {
            bVar.m45146a(iVar.f24900q, 32, "VUI: num_units_in_tick");
            bVar.m45146a(iVar.f24901r, 32, "VUI: time_scale");
            bVar.m45145a(iVar.f24902s, "VUI: fixed_frame_rate_flag");
        }
        boolean z = true;
        bVar.m45145a(iVar.f24905v != null, "VUI: ");
        if (iVar.f24905v != null) {
            m45201a(iVar.f24905v, bVar);
        }
        bVar.m45145a(iVar.f24906w != null, "VUI: ");
        if (iVar.f24906w != null) {
            m45201a(iVar.f24906w, bVar);
        }
        if (!(iVar.f24905v == null && iVar.f24906w == null)) {
            bVar.m45145a(iVar.f24903t, "VUI: low_delay_hrd_flag");
        }
        bVar.m45145a(iVar.f24904u, "VUI: pic_struct_present_flag");
        if (iVar.f24907x == null) {
            z = false;
        }
        bVar.m45145a(z, "VUI: ");
        if (iVar.f24907x != null) {
            bVar.m45145a(iVar.f24907x.f24909a, "VUI: motion_vectors_over_pic_boundaries_flag");
            bVar.m45147a(iVar.f24907x.f24910b, "VUI: max_bytes_per_pic_denom");
            bVar.m45147a(iVar.f24907x.f24911c, "VUI: max_bits_per_mb_denom");
            bVar.m45147a(iVar.f24907x.f24912d, "VUI: log2_max_mv_length_horizontal");
            bVar.m45147a(iVar.f24907x.f24913e, "VUI: log2_max_mv_length_vertical");
            bVar.m45147a(iVar.f24907x.f24914f, "VUI: num_reorder_frames");
            bVar.m45147a(iVar.f24907x.f24915g, "VUI: max_dec_frame_buffering");
        }
    }

    /* renamed from: a */
    private void m45201a(C7447d dVar, C7460b bVar) throws IOException {
        bVar.m45147a(dVar.f24802a, "HRD: cpb_cnt_minus1");
        bVar.m45146a(dVar.f24803b, 4, "HRD: bit_rate_scale");
        bVar.m45146a(dVar.f24804c, 4, "HRD: cpb_size_scale");
        for (int i = 0; i <= dVar.f24802a; i++) {
            bVar.m45147a(dVar.f24805d[i], "HRD: ");
            bVar.m45147a(dVar.f24806e[i], "HRD: ");
            bVar.m45145a(dVar.f24807f[i], "HRD: ");
        }
        bVar.m45146a(dVar.f24808g, 5, "HRD: initial_cpb_removal_delay_length_minus1");
        bVar.m45146a(dVar.f24809h, 5, "HRD: cpb_removal_delay_length_minus1");
        bVar.m45146a(dVar.f24810i, 5, "HRD: dpb_output_delay_length_minus1");
        bVar.m45146a(dVar.f24811j, 5, "HRD: time_offset_length");
    }

    public String toString() {
        return "SeqParameterSet{ \n        pic_order_cnt_type=" + this.f24858a + ", \n        field_pic_flag=" + this.f24859b + ", \n        delta_pic_order_always_zero_flag=" + this.f24860c + ", \n        weighted_pred_flag=" + this.f24861d + ", \n        weighted_bipred_idc=" + this.f24862e + ", \n        entropy_coding_mode_flag=" + this.f24863f + ", \n        mb_adaptive_frame_field_flag=" + this.f24864g + ", \n        direct_8x8_inference_flag=" + this.f24865h + ", \n        chroma_format_idc=" + this.f24866i + ", \n        log2_max_frame_num_minus4=" + this.f24867j + ", \n        log2_max_pic_order_cnt_lsb_minus4=" + this.f24868k + ", \n        pic_height_in_map_units_minus1=" + this.f24869l + ", \n        pic_width_in_mbs_minus1=" + this.f24870m + ", \n        bit_depth_luma_minus8=" + this.f24871n + ", \n        bit_depth_chroma_minus8=" + this.f24872o + ", \n        qpprime_y_zero_transform_bypass_flag=" + this.f24873p + ", \n        profile_idc=" + this.f24874q + ", \n        constraint_set_0_flag=" + this.f24876s + ", \n        constraint_set_1_flag=" + this.f24877t + ", \n        constraint_set_2_flag=" + this.f24878u + ", \n        constraint_set_3_flag=" + this.f24879v + ", \n        constraint_set_4_flag=" + this.f24880w + ", \n        constraint_set_5_flag=" + this.f24881x + ", \n        level_idc=" + this.f24882y + ", \n        seq_parameter_set_id=" + this.f24883z + ", \n        residual_color_transform_flag=" + this.f24843A + ", \n        offset_for_non_ref_pic=" + this.f24844B + ", \n        offset_for_top_to_bottom_field=" + this.f24845C + ", \n        num_ref_frames=" + this.f24846D + ", \n        gaps_in_frame_num_value_allowed_flag=" + this.f24847E + ", \n        frame_mbs_only_flag=" + this.f24848F + ", \n        frame_cropping_flag=" + this.f24849G + ", \n        frame_crop_left_offset=" + this.f24850H + ", \n        frame_crop_right_offset=" + this.f24851I + ", \n        frame_crop_top_offset=" + this.f24852J + ", \n        frame_crop_bottom_offset=" + this.f24853K + ", \n        offsetForRefFrame=" + this.f24854L + ", \n        vuiParams=" + this.f24855M + ", \n        scalingMatrix=" + this.f24856N + ", \n        num_ref_frames_in_pic_order_cnt_cycle=" + this.f24857O + '}';
    }
}
