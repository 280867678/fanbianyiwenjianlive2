package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class OggPacket {

    /* renamed from: a */
    public final OggPageHeader f15588a = new OggPageHeader();

    /* renamed from: b */
    public final ParsableByteArray f15589b = new ParsableByteArray(new byte[65025], 0);

    /* renamed from: c */
    public int f15590c = -1;

    /* renamed from: d */
    public int f15591d;

    /* renamed from: e */
    public boolean f15592e;

    /* renamed from: a */
    public boolean m28955a(ExtractorInput extractorInput) throws IOException {
        int i;
        Assertions.m25710b(extractorInput != null);
        if (this.f15592e) {
            this.f15592e = false;
            this.f15589b.m25503d(0);
        }
        while (!this.f15592e) {
            if (this.f15590c < 0) {
                if (!this.f15588a.m28950a(extractorInput) || !this.f15588a.m28948a(extractorInput, true)) {
                    return false;
                }
                OggPageHeader oggPageHeader = this.f15588a;
                int i2 = oggPageHeader.f15600h;
                if ((oggPageHeader.f15594b & 1) == 1 && this.f15589b.m25502e() == 0) {
                    i2 += m28956a(0);
                    i = this.f15591d + 0;
                } else {
                    i = 0;
                }
                if (!ExtractorUtil.m29366a(extractorInput, i2)) {
                    return false;
                }
                this.f15590c = i;
            }
            int a = m28956a(this.f15590c);
            int i3 = this.f15590c + this.f15591d;
            if (a > 0) {
                ParsableByteArray parsableByteArray = this.f15589b;
                parsableByteArray.m25514a(parsableByteArray.m25502e() + a);
                if (!ExtractorUtil.m29363b(extractorInput, this.f15589b.m25506c(), this.f15589b.m25502e(), a)) {
                    return false;
                }
                ParsableByteArray parsableByteArray2 = this.f15589b;
                parsableByteArray2.m25501e(parsableByteArray2.m25502e() + a);
                this.f15592e = this.f15588a.f15602j[i3 + (-1)] != 255;
            }
            if (i3 == this.f15588a.f15599g) {
                i3 = -1;
            }
            this.f15590c = i3;
        }
        return true;
    }

    /* renamed from: b */
    public ParsableByteArray m28954b() {
        return this.f15589b;
    }

    /* renamed from: c */
    public void m28953c() {
        this.f15588a.m28951a();
        this.f15589b.m25503d(0);
        this.f15590c = -1;
        this.f15592e = false;
    }

    /* renamed from: d */
    public void m28952d() {
        if (this.f15589b.m25506c().length != 65025) {
            ParsableByteArray parsableByteArray = this.f15589b;
            parsableByteArray.m25510a(Arrays.copyOf(parsableByteArray.m25506c(), Math.max(65025, this.f15589b.m25502e())), this.f15589b.m25502e());
        }
    }

    /* renamed from: a */
    public OggPageHeader m28957a() {
        return this.f15588a;
    }

    /* renamed from: a */
    public final int m28956a(int i) {
        int i2;
        int i3 = 0;
        this.f15591d = 0;
        do {
            int i4 = this.f15591d;
            int i5 = i + i4;
            OggPageHeader oggPageHeader = this.f15588a;
            if (i5 >= oggPageHeader.f15599g) {
                break;
            }
            int[] iArr = oggPageHeader.f15602j;
            this.f15591d = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }
}
