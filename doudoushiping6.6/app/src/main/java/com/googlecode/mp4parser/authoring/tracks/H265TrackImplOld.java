package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.C7482g;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.C7258g;
import com.googlecode.mp4parser.p249d.p251b.C7457b;
import com.googlecode.mp4parser.p254f.C7465b;
import com.p117c.p118a.C3928g;
import com.p137d.p138a.p140b.C4328d;
import java.io.EOFException;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes4.dex */
public class H265TrackImplOld {

    /* renamed from: A */
    private static final int f24046A = 4;

    /* renamed from: B */
    private static final int f24047B = 5;

    /* renamed from: C */
    private static final int f24048C = 6;

    /* renamed from: D */
    private static final int f24049D = 7;

    /* renamed from: E */
    private static final int f24050E = 8;

    /* renamed from: F */
    private static final int f24051F = 9;

    /* renamed from: G */
    private static final int f24052G = 16;

    /* renamed from: H */
    private static final int f24053H = 17;

    /* renamed from: I */
    private static final int f24054I = 18;

    /* renamed from: J */
    private static final int f24055J = 19;

    /* renamed from: K */
    private static final int f24056K = 20;

    /* renamed from: L */
    private static final int f24057L = 21;

    /* renamed from: M */
    private static final long f24058M = 1048576;

    /* renamed from: a */
    public static final int f24059a = 32;

    /* renamed from: b */
    public static final int f24060b = 33;

    /* renamed from: c */
    public static final int f24061c = 34;

    /* renamed from: d */
    public static final int f24062d = 35;

    /* renamed from: e */
    public static final int f24063e = 39;

    /* renamed from: f */
    public static final int f24064f = 41;

    /* renamed from: g */
    public static final int f24065g = 42;

    /* renamed from: h */
    public static final int f24066h = 43;

    /* renamed from: i */
    public static final int f24067i = 44;

    /* renamed from: j */
    public static final int f24068j = 48;

    /* renamed from: k */
    public static final int f24069k = 49;

    /* renamed from: l */
    public static final int f24070l = 50;

    /* renamed from: m */
    public static final int f24071m = 51;

    /* renamed from: n */
    public static final int f24072n = 52;

    /* renamed from: o */
    public static final int f24073o = 53;

    /* renamed from: p */
    public static final int f24074p = 54;

    /* renamed from: q */
    public static final int f24075q = 55;

    /* renamed from: w */
    private static final int f24076w = 0;

    /* renamed from: x */
    private static final int f24077x = 1;

    /* renamed from: y */
    private static final int f24078y = 2;

    /* renamed from: z */
    private static final int f24079z = 3;

    /* renamed from: r */
    LinkedHashMap<Long, ByteBuffer> f24080r = new LinkedHashMap<>();

    /* renamed from: s */
    LinkedHashMap<Long, ByteBuffer> f24081s = new LinkedHashMap<>();

    /* renamed from: t */
    LinkedHashMap<Long, ByteBuffer> f24082t = new LinkedHashMap<>();

    /* renamed from: u */
    List<Long> f24083u = new ArrayList();

    /* renamed from: v */
    List<AbstractC7257f> f24084v = new ArrayList();

    /* loaded from: classes4.dex */
    public enum PARSE_STATE {
        AUD_SEI_SLICE,
        SEI_SLICE,
        SLICE_OES_EOB
    }

    /* renamed from: com.googlecode.mp4parser.authoring.tracks.H265TrackImplOld$b */
    /* loaded from: classes4.dex */
    public static class C7266b {

        /* renamed from: a */
        int f24092a;

        /* renamed from: b */
        int f24093b;

        /* renamed from: c */
        int f24094c;

        /* renamed from: d */
        int f24095d;
    }

    public H265TrackImplOld(AbstractC7461e eVar) throws IOException {
        C7265a aVar = new C7265a(eVar);
        ArrayList arrayList = new ArrayList();
        char c = 0;
        long j = 1;
        int i = 0;
        while (true) {
            ByteBuffer a = m45836a(aVar);
            if (a != null) {
                C7266b b = m45831b(a);
                switch (b.f24093b) {
                    case 32:
                        this.f24080r.put(Long.valueOf(j), a);
                        break;
                    case 33:
                        this.f24081s.put(Long.valueOf(j), a);
                        break;
                    case 34:
                        this.f24082t.put(Long.valueOf(j), a);
                        break;
                }
                i = b.f24093b < 32 ? b.f24093b : i;
                if (m45837a(b.f24093b, a, arrayList) && !arrayList.isEmpty()) {
                    System.err.println("##########################");
                    for (ByteBuffer byteBuffer : arrayList) {
                        C7266b b2 = m45831b(byteBuffer);
                        PrintStream printStream = System.err;
                        Object[] objArr = new Object[4];
                        objArr[c] = Integer.valueOf(b2.f24093b);
                        objArr[1] = Integer.valueOf(b2.f24094c);
                        objArr[2] = Integer.valueOf(b2.f24095d);
                        objArr[3] = Integer.valueOf(byteBuffer.limit());
                        printStream.println(String.format("type: %3d - layer: %3d - tempId: %3d - size: %3d", objArr));
                        c = 0;
                    }
                    System.err.println("                          ##########################");
                    this.f24084v.add(m45834a(arrayList));
                    arrayList.clear();
                    j++;
                }
                arrayList.add(a);
                if (i >= 16 && i <= 21) {
                    this.f24083u.add(Long.valueOf(j));
                }
                c = 0;
            } else {
                System.err.println("");
                C4328d dVar = new C4328d();
                dVar.m56156a(m45840a());
                dVar.m56130j(0);
                return;
            }
        }
    }

    /* renamed from: a */
    public static void m45832a(String[] strArr) throws IOException {
        new H265TrackImplOld(new C7482g("c:\\content\\test-UHD-HEVC_01_FMV_Med_track1.hvc"));
    }

    /* renamed from: a */
    private ByteBuffer m45836a(C7265a aVar) throws IOException {
        while (!aVar.m45829b()) {
            try {
                aVar.m45827d();
            } catch (EOFException unused) {
                return null;
            }
        }
        aVar.m45826e();
        while (!aVar.m45828c()) {
            aVar.m45827d();
        }
        return aVar.m45825f();
    }

    /* renamed from: a */
    public void m45838a(int i, C7457b bVar) throws IOException {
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

    /* renamed from: a */
    public int m45835a(ByteBuffer byteBuffer) throws IOException {
        C7457b bVar = new C7457b(Channels.newInputStream(new C7465b((ByteBuffer) byteBuffer.position(0))));
        bVar.m45174b(4, "vps_parameter_set_id");
        bVar.m45174b(2, "vps_reserved_three_2bits");
        bVar.m45174b(6, "vps_max_layers_minus1");
        int b = bVar.m45174b(3, "vps_max_sub_layers_minus1");
        bVar.m45171c("vps_temporal_id_nesting_flag");
        bVar.m45174b(16, "vps_reserved_0xffff_16bits");
        m45838a(b, bVar);
        boolean c = bVar.m45171c("vps_sub_layer_ordering_info_present_flag");
        int[] iArr = new int[c ? 0 : b];
        int[] iArr2 = new int[c ? 0 : b];
        int[] iArr3 = new int[c ? 0 : b];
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
                m45833a(zArr3[i4], b, bVar);
            }
        }
        if (bVar.m45171c("vps_extension_flag")) {
            while (bVar.m45185d()) {
                bVar.m45171c("vps_extension_data_flag");
            }
        }
        bVar.m45165l();
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m45833a(boolean r12, int r13, com.googlecode.mp4parser.p249d.p251b.C7457b r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.googlecode.mp4parser.authoring.tracks.H265TrackImplOld.m45833a(boolean, int, com.googlecode.mp4parser.d.b.b):void");
    }

    /* renamed from: a */
    void m45839a(int i, int i2, boolean z, C7457b bVar) throws IOException {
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
    private List<C4328d.C4329a> m45840a() {
        C4328d.C4329a aVar = new C4328d.C4329a();
        aVar.f12686a = true;
        aVar.f12688c = 32;
        aVar.f12689d = new ArrayList();
        for (ByteBuffer byteBuffer : this.f24080r.values()) {
            byte[] bArr = new byte[byteBuffer.limit()];
            byteBuffer.position(0);
            byteBuffer.get(bArr);
            aVar.f12689d.add(bArr);
        }
        C4328d.C4329a aVar2 = new C4328d.C4329a();
        aVar2.f12686a = true;
        aVar2.f12688c = 33;
        aVar2.f12689d = new ArrayList();
        for (ByteBuffer byteBuffer2 : this.f24081s.values()) {
            byte[] bArr2 = new byte[byteBuffer2.limit()];
            byteBuffer2.position(0);
            byteBuffer2.get(bArr2);
            aVar2.f12689d.add(bArr2);
        }
        C4328d.C4329a aVar3 = new C4328d.C4329a();
        aVar3.f12686a = true;
        aVar3.f12688c = 33;
        aVar3.f12689d = new ArrayList();
        for (ByteBuffer byteBuffer3 : this.f24082t.values()) {
            byte[] bArr3 = new byte[byteBuffer3.limit()];
            byteBuffer3.position(0);
            byteBuffer3.get(bArr3);
            aVar3.f12689d.add(bArr3);
        }
        return Arrays.asList(aVar, aVar2, aVar3);
    }

    /* renamed from: a */
    boolean m45837a(int i, ByteBuffer byteBuffer, List<ByteBuffer> list) {
        if (list.isEmpty()) {
            return true;
        }
        boolean z = m45831b(list.get(list.size() - 1)).f24093b <= 31;
        switch (i) {
            case 32:
            case 33:
            case 34:
            case 35:
            case 39:
            case 41:
            case 42:
            case 43:
            case 44:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
                if (z) {
                    return true;
                }
                break;
        }
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                break;
            default:
                switch (i) {
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                        break;
                    default:
                        return false;
                }
        }
        byteBuffer.position(0);
        byteBuffer.get(new byte[50]);
        byteBuffer.position(2);
        return z && (C3928g.m57276f(byteBuffer) & 128) > 0;
    }

    /* renamed from: b */
    public C7266b m45831b(ByteBuffer byteBuffer) {
        byteBuffer.position(0);
        int d = C3928g.m57278d(byteBuffer);
        C7266b bVar = new C7266b();
        bVar.f24092a = (32768 & d) >> 15;
        bVar.f24093b = (d & 32256) >> 9;
        bVar.f24094c = (d & 504) >> 3;
        bVar.f24095d = d & 7;
        return bVar;
    }

    /* renamed from: a */
    protected AbstractC7257f m45834a(List<ByteBuffer> list) {
        byte[] bArr = new byte[list.size() * 4];
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        for (ByteBuffer byteBuffer : list) {
            wrap.putInt(byteBuffer.remaining());
        }
        ByteBuffer[] byteBufferArr = new ByteBuffer[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            int i2 = i * 2;
            byteBufferArr[i2] = ByteBuffer.wrap(bArr, i * 4, 4);
            byteBufferArr[i2 + 1] = list.get(i);
        }
        return new C7258g(byteBufferArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.googlecode.mp4parser.authoring.tracks.H265TrackImplOld$a */
    /* loaded from: classes4.dex */
    public class C7265a {

        /* renamed from: a */
        long f24086a = 0;

        /* renamed from: b */
        int f24087b = 0;

        /* renamed from: c */
        AbstractC7461e f24088c;

        /* renamed from: d */
        ByteBuffer f24089d;

        /* renamed from: e */
        long f24090e;

        C7265a(AbstractC7461e eVar) throws IOException {
            this.f24088c = eVar;
            m45830a();
        }

        /* renamed from: a */
        public void m45830a() throws IOException {
            AbstractC7461e eVar = this.f24088c;
            this.f24089d = eVar.mo45080a(this.f24086a, Math.min(eVar.mo45082a() - this.f24086a, 1048576L));
        }

        /* renamed from: b */
        boolean m45829b() throws IOException {
            int limit = this.f24089d.limit();
            int i = this.f24087b;
            if (limit - i >= 3) {
                return this.f24089d.get(i) == 0 && this.f24089d.get(this.f24087b + 1) == 0 && this.f24089d.get(this.f24087b + 2) == 1;
            }
            if (this.f24086a + i == this.f24088c.mo45082a()) {
                throw new EOFException();
            }
            throw new RuntimeException("buffer repositioning require");
        }

        /* renamed from: c */
        boolean m45828c() throws IOException {
            int limit = this.f24089d.limit();
            int i = this.f24087b;
            if (limit - i >= 3) {
                if (this.f24089d.get(i) == 0 && this.f24089d.get(this.f24087b + 1) == 0) {
                    return this.f24089d.get(this.f24087b + 2) == 0 || this.f24089d.get(this.f24087b + 2) == 1;
                }
                return false;
            } else if (this.f24086a + i + 3 > this.f24088c.mo45082a()) {
                return this.f24086a + ((long) this.f24087b) == this.f24088c.mo45082a();
            } else {
                this.f24086a = this.f24090e;
                this.f24087b = 0;
                m45830a();
                return m45828c();
            }
        }

        /* renamed from: d */
        void m45827d() {
            this.f24087b++;
        }

        /* renamed from: e */
        void m45826e() {
            this.f24087b += 3;
            this.f24090e = this.f24086a + this.f24087b;
        }

        /* renamed from: f */
        public ByteBuffer m45825f() {
            long j = this.f24090e;
            long j2 = this.f24086a;
            if (j >= j2) {
                this.f24089d.position((int) (j - j2));
                ByteBuffer slice = this.f24089d.slice();
                slice.limit((int) (this.f24087b - (this.f24090e - this.f24086a)));
                return slice;
            }
            throw new RuntimeException("damn! NAL exceeds buffer");
        }
    }
}
