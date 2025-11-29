package com.googlecode.mp4parser.p249d.p250a;

import com.googlecode.mp4parser.p249d.p251b.C7457b;
import com.googlecode.mp4parser.p249d.p252c.C7460b;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* renamed from: com.googlecode.mp4parser.d.a.e */
/* loaded from: classes4.dex */
public class C7448e extends AbstractC7445b {

    /* renamed from: a */
    public boolean f24812a;

    /* renamed from: b */
    public int f24813b;

    /* renamed from: c */
    public int f24814c;

    /* renamed from: d */
    public int f24815d;

    /* renamed from: e */
    public int f24816e;

    /* renamed from: f */
    public int f24817f;

    /* renamed from: g */
    public boolean f24818g;

    /* renamed from: h */
    public int f24819h;

    /* renamed from: i */
    public int f24820i;

    /* renamed from: j */
    public boolean f24821j;

    /* renamed from: k */
    public int f24822k;

    /* renamed from: l */
    public int f24823l;

    /* renamed from: m */
    public int f24824m;

    /* renamed from: n */
    public int f24825n;

    /* renamed from: o */
    public boolean f24826o;

    /* renamed from: p */
    public boolean f24827p;

    /* renamed from: q */
    public boolean f24828q;

    /* renamed from: r */
    public int[] f24829r;

    /* renamed from: s */
    public int[] f24830s;

    /* renamed from: t */
    public int[] f24831t;

    /* renamed from: u */
    public boolean f24832u;

    /* renamed from: v */
    public int[] f24833v;

    /* renamed from: w */
    public C7449a f24834w;

    /* renamed from: com.googlecode.mp4parser.d.a.e$a */
    /* loaded from: classes4.dex */
    public static class C7449a {

        /* renamed from: a */
        public boolean f24835a;

        /* renamed from: b */
        public C7451g f24836b = new C7451g();

        /* renamed from: c */
        public int f24837c;

        /* renamed from: d */
        public boolean[] f24838d;

        public String toString() {
            return "PPSExt{transform_8x8_mode_flag=" + this.f24835a + ", scalindMatrix=" + this.f24836b + ", second_chroma_qp_index_offset=" + this.f24837c + ", pic_scaling_list_present_flag=" + this.f24838d + '}';
        }
    }

    /* renamed from: a */
    public static C7448e m45204a(byte[] bArr) throws IOException {
        return m45205a(new ByteArrayInputStream(bArr));
    }

    /* renamed from: a */
    public static C7448e m45205a(InputStream inputStream) throws IOException {
        C7457b bVar = new C7457b(inputStream);
        C7448e eVar = new C7448e();
        eVar.f24816e = bVar.m45176a("PPS: pic_parameter_set_id");
        eVar.f24817f = bVar.m45176a("PPS: seq_parameter_set_id");
        eVar.f24812a = bVar.m45171c("PPS: entropy_coding_mode_flag");
        eVar.f24818g = bVar.m45171c("PPS: pic_order_present_flag");
        eVar.f24819h = bVar.m45176a("PPS: num_slice_groups_minus1");
        if (eVar.f24819h > 0) {
            eVar.f24820i = bVar.m45176a("PPS: slice_group_map_type");
            int i = eVar.f24819h;
            eVar.f24829r = new int[i + 1];
            eVar.f24830s = new int[i + 1];
            eVar.f24831t = new int[i + 1];
            int i2 = eVar.f24820i;
            if (i2 == 0) {
                for (int i3 = 0; i3 <= eVar.f24819h; i3++) {
                    eVar.f24831t[i3] = bVar.m45176a("PPS: run_length_minus1");
                }
            } else if (i2 == 2) {
                for (int i4 = 0; i4 < eVar.f24819h; i4++) {
                    eVar.f24829r[i4] = bVar.m45176a("PPS: top_left");
                    eVar.f24830s[i4] = bVar.m45176a("PPS: bottom_right");
                }
            } else {
                int i5 = 3;
                if (i2 == 3 || i2 == 4 || i2 == 5) {
                    eVar.f24832u = bVar.m45171c("PPS: slice_group_change_direction_flag");
                    eVar.f24815d = bVar.m45176a("PPS: slice_group_change_rate_minus1");
                } else if (i2 == 6) {
                    if (i + 1 <= 4) {
                        i5 = i + 1 > 2 ? 2 : 1;
                    }
                    int a = bVar.m45176a("PPS: pic_size_in_map_units_minus1");
                    eVar.f24833v = new int[a + 1];
                    for (int i6 = 0; i6 <= a; i6++) {
                        int[] iArr = eVar.f24833v;
                        iArr[i6] = bVar.m45174b(i5, "PPS: slice_group_id [" + i6 + "]f");
                    }
                }
            }
        }
        eVar.f24813b = bVar.m45176a("PPS: num_ref_idx_l0_active_minus1");
        eVar.f24814c = bVar.m45176a("PPS: num_ref_idx_l1_active_minus1");
        eVar.f24821j = bVar.m45171c("PPS: weighted_pred_flag");
        eVar.f24822k = (int) bVar.m45178a(2, "PPS: weighted_bipred_idc");
        eVar.f24823l = bVar.m45173b("PPS: pic_init_qp_minus26");
        eVar.f24824m = bVar.m45173b("PPS: pic_init_qs_minus26");
        eVar.f24825n = bVar.m45173b("PPS: chroma_qp_index_offset");
        eVar.f24826o = bVar.m45171c("PPS: deblocking_filter_control_present_flag");
        eVar.f24827p = bVar.m45171c("PPS: constrained_intra_pred_flag");
        eVar.f24828q = bVar.m45171c("PPS: redundant_pic_cnt_present_flag");
        if (bVar.m45185d()) {
            eVar.f24834w = new C7449a();
            eVar.f24834w.f24835a = bVar.m45171c("PPS: transform_8x8_mode_flag");
            if (bVar.m45171c("PPS: pic_scaling_matrix_present_flag")) {
                for (int i7 = 0; i7 < ((eVar.f24834w.f24835a ? 1 : 0) * 2) + 6; i7++) {
                    if (bVar.m45171c("PPS: pic_scaling_list_present_flag")) {
                        eVar.f24834w.f24836b.f24841a = new C7450f[8];
                        eVar.f24834w.f24836b.f24842b = new C7450f[8];
                        if (i7 < 6) {
                            eVar.f24834w.f24836b.f24841a[i7] = C7450f.m45203a(bVar, 16);
                        } else {
                            eVar.f24834w.f24836b.f24842b[i7 - 6] = C7450f.m45203a(bVar, 64);
                        }
                    }
                }
            }
            eVar.f24834w.f24837c = bVar.m45173b("PPS: second_chroma_qp_index_offset");
        }
        bVar.m45165l();
        return eVar;
    }

    @Override // com.googlecode.mp4parser.p249d.p250a.AbstractC7445b
    /* renamed from: a */
    public void mo45196a(OutputStream outputStream) throws IOException {
        C7460b bVar = new C7460b(outputStream);
        bVar.m45147a(this.f24816e, "PPS: pic_parameter_set_id");
        bVar.m45147a(this.f24817f, "PPS: seq_parameter_set_id");
        bVar.m45145a(this.f24812a, "PPS: entropy_coding_mode_flag");
        bVar.m45145a(this.f24818g, "PPS: pic_order_present_flag");
        bVar.m45147a(this.f24819h, "PPS: num_slice_groups_minus1");
        if (this.f24819h > 0) {
            bVar.m45147a(this.f24820i, "PPS: slice_group_map_type");
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            int[] iArr3 = new int[1];
            int i = this.f24820i;
            if (i == 0) {
                for (int i2 = 0; i2 <= this.f24819h; i2++) {
                    bVar.m45147a(iArr3[i2], "PPS: ");
                }
            } else if (i == 2) {
                for (int i3 = 0; i3 < this.f24819h; i3++) {
                    bVar.m45147a(iArr[i3], "PPS: ");
                    bVar.m45147a(iArr2[i3], "PPS: ");
                }
            } else {
                int i4 = 3;
                if (i == 3 || i == 4 || i == 5) {
                    bVar.m45145a(this.f24832u, "PPS: slice_group_change_direction_flag");
                    bVar.m45147a(this.f24815d, "PPS: slice_group_change_rate_minus1");
                } else if (i == 6) {
                    int i5 = this.f24819h;
                    if (i5 + 1 <= 4) {
                        i4 = i5 + 1 > 2 ? 2 : 1;
                    }
                    bVar.m45147a(this.f24833v.length, "PPS: ");
                    int i6 = 0;
                    while (true) {
                        int[] iArr4 = this.f24833v;
                        if (i6 > iArr4.length) {
                            break;
                        }
                        bVar.m45149a(iArr4[i6], i4);
                        i6++;
                    }
                }
            }
        }
        bVar.m45147a(this.f24813b, "PPS: num_ref_idx_l0_active_minus1");
        bVar.m45147a(this.f24814c, "PPS: num_ref_idx_l1_active_minus1");
        bVar.m45145a(this.f24821j, "PPS: weighted_pred_flag");
        bVar.m45146a(this.f24822k, 2, "PPS: weighted_bipred_idc");
        bVar.m45144b(this.f24823l, "PPS: pic_init_qp_minus26");
        bVar.m45144b(this.f24824m, "PPS: pic_init_qs_minus26");
        bVar.m45144b(this.f24825n, "PPS: chroma_qp_index_offset");
        bVar.m45145a(this.f24826o, "PPS: deblocking_filter_control_present_flag");
        bVar.m45145a(this.f24827p, "PPS: constrained_intra_pred_flag");
        bVar.m45145a(this.f24828q, "PPS: redundant_pic_cnt_present_flag");
        C7449a aVar = this.f24834w;
        if (aVar != null) {
            bVar.m45145a(aVar.f24835a, "PPS: transform_8x8_mode_flag");
            bVar.m45145a(this.f24834w.f24836b != null, "PPS: scalindMatrix");
            if (this.f24834w.f24836b != null) {
                for (int i7 = 0; i7 < ((this.f24834w.f24835a ? 1 : 0) * 2) + 6; i7++) {
                    if (i7 < 6) {
                        bVar.m45145a(this.f24834w.f24836b.f24841a[i7] != null, "PPS: ");
                        if (this.f24834w.f24836b.f24841a[i7] != null) {
                            this.f24834w.f24836b.f24841a[i7].m45202a(bVar);
                        }
                    } else {
                        int i8 = i7 - 6;
                        bVar.m45145a(this.f24834w.f24836b.f24842b[i8] != null, "PPS: ");
                        if (this.f24834w.f24836b.f24842b[i8] != null) {
                            this.f24834w.f24836b.f24842b[i8].m45202a(bVar);
                        }
                    }
                }
            }
            bVar.m45144b(this.f24834w.f24837c, "PPS: ");
        }
        bVar.m45143c();
    }

    public int hashCode() {
        int i = 1231;
        int hashCode = (((((((((Arrays.hashCode(this.f24830s) + 31) * 31) + this.f24825n) * 31) + (this.f24827p ? 1231 : 1237)) * 31) + (this.f24826o ? 1231 : 1237)) * 31) + (this.f24812a ? 1231 : 1237)) * 31;
        C7449a aVar = this.f24834w;
        int hashCode2 = (((((((((((((((((((((((((((((((((hashCode + (aVar == null ? 0 : aVar.hashCode())) * 31) + this.f24813b) * 31) + this.f24814c) * 31) + this.f24819h) * 31) + this.f24823l) * 31) + this.f24824m) * 31) + (this.f24818g ? 1231 : 1237)) * 31) + this.f24816e) * 31) + (this.f24828q ? 1231 : 1237)) * 31) + Arrays.hashCode(this.f24831t)) * 31) + this.f24817f) * 31) + (this.f24832u ? 1231 : 1237)) * 31) + this.f24815d) * 31) + Arrays.hashCode(this.f24833v)) * 31) + this.f24820i) * 31) + Arrays.hashCode(this.f24829r)) * 31) + this.f24822k) * 31;
        if (!this.f24821j) {
            i = 1237;
        }
        return hashCode2 + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7448e eVar = (C7448e) obj;
        if (!Arrays.equals(this.f24830s, eVar.f24830s) || this.f24825n != eVar.f24825n || this.f24827p != eVar.f24827p || this.f24826o != eVar.f24826o || this.f24812a != eVar.f24812a) {
            return false;
        }
        C7449a aVar = this.f24834w;
        if (aVar == null) {
            if (eVar.f24834w != null) {
                return false;
            }
        } else if (!aVar.equals(eVar.f24834w)) {
            return false;
        }
        return this.f24813b == eVar.f24813b && this.f24814c == eVar.f24814c && this.f24819h == eVar.f24819h && this.f24823l == eVar.f24823l && this.f24824m == eVar.f24824m && this.f24818g == eVar.f24818g && this.f24816e == eVar.f24816e && this.f24828q == eVar.f24828q && Arrays.equals(this.f24831t, eVar.f24831t) && this.f24817f == eVar.f24817f && this.f24832u == eVar.f24832u && this.f24815d == eVar.f24815d && Arrays.equals(this.f24833v, eVar.f24833v) && this.f24820i == eVar.f24820i && Arrays.equals(this.f24829r, eVar.f24829r) && this.f24822k == eVar.f24822k && this.f24821j == eVar.f24821j;
    }

    public String toString() {
        return "PictureParameterSet{\n       entropy_coding_mode_flag=" + this.f24812a + ",\n       num_ref_idx_l0_active_minus1=" + this.f24813b + ",\n       num_ref_idx_l1_active_minus1=" + this.f24814c + ",\n       slice_group_change_rate_minus1=" + this.f24815d + ",\n       pic_parameter_set_id=" + this.f24816e + ",\n       seq_parameter_set_id=" + this.f24817f + ",\n       pic_order_present_flag=" + this.f24818g + ",\n       num_slice_groups_minus1=" + this.f24819h + ",\n       slice_group_map_type=" + this.f24820i + ",\n       weighted_pred_flag=" + this.f24821j + ",\n       weighted_bipred_idc=" + this.f24822k + ",\n       pic_init_qp_minus26=" + this.f24823l + ",\n       pic_init_qs_minus26=" + this.f24824m + ",\n       chroma_qp_index_offset=" + this.f24825n + ",\n       deblocking_filter_control_present_flag=" + this.f24826o + ",\n       constrained_intra_pred_flag=" + this.f24827p + ",\n       redundant_pic_cnt_present_flag=" + this.f24828q + ",\n       top_left=" + this.f24829r + ",\n       bottom_right=" + this.f24830s + ",\n       run_length_minus1=" + this.f24831t + ",\n       slice_group_change_direction_flag=" + this.f24832u + ",\n       slice_group_id=" + this.f24833v + ",\n       extended=" + this.f24834w + '}';
    }
}
