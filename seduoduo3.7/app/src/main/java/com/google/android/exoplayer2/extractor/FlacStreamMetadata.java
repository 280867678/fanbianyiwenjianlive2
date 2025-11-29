package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.flac.VorbisComment;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class FlacStreamMetadata {

    /* renamed from: a */
    public final int f15065a;

    /* renamed from: b */
    public final int f15066b;

    /* renamed from: c */
    public final int f15067c;

    /* renamed from: d */
    public final int f15068d;

    /* renamed from: e */
    public final int f15069e;

    /* renamed from: f */
    public final int f15070f;

    /* renamed from: g */
    public final int f15071g;

    /* renamed from: h */
    public final int f15072h;

    /* renamed from: i */
    public final int f15073i;

    /* renamed from: j */
    public final long f15074j;
    @Nullable

    /* renamed from: k */
    public final SeekTable f15075k;
    @Nullable

    /* renamed from: l */
    public final Metadata f15076l;

    /* loaded from: classes.dex */
    public static class SeekTable {

        /* renamed from: a */
        public final long[] f15077a;

        /* renamed from: b */
        public final long[] f15078b;

        public SeekTable(long[] jArr, long[] jArr2) {
            this.f15077a = jArr;
            this.f15078b = jArr2;
        }
    }

    public FlacStreamMetadata(byte[] bArr, int i) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr);
        parsableBitArray.m25527c(i * 8);
        this.f15065a = parsableBitArray.m25538a(16);
        this.f15066b = parsableBitArray.m25538a(16);
        this.f15067c = parsableBitArray.m25538a(24);
        this.f15068d = parsableBitArray.m25538a(24);
        this.f15069e = parsableBitArray.m25538a(20);
        this.f15070f = m29329b(this.f15069e);
        this.f15071g = parsableBitArray.m25538a(3) + 1;
        this.f15072h = parsableBitArray.m25538a(5) + 1;
        this.f15073i = m29337a(this.f15072h);
        this.f15074j = parsableBitArray.m25530b(36);
        this.f15075k = null;
        this.f15076l = null;
    }

    /* renamed from: a */
    public static int m29337a(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i != 20) {
            return i != 24 ? -1 : 6;
        }
        return 5;
    }

    /* renamed from: b */
    public static int m29329b(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    /* renamed from: a */
    public long m29336a(long j) {
        return Util.m25302b((j * this.f15069e) / 1000000, 0L, this.f15074j - 1);
    }

    /* renamed from: b */
    public long m29330b() {
        long j = this.f15074j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / this.f15069e;
    }

    /* renamed from: b */
    public FlacStreamMetadata m29328b(List<String> list) {
        return new FlacStreamMetadata(this.f15065a, this.f15066b, this.f15067c, this.f15068d, this.f15069e, this.f15071g, this.f15072h, this.f15074j, this.f15075k, m29334a(m29332a(list, Collections.emptyList())));
    }

    /* renamed from: a */
    public long m29338a() {
        long j;
        long j2;
        int i = this.f15068d;
        if (i > 0) {
            j = (i + this.f15067c) / 2;
            j2 = 1;
        } else {
            int i2 = this.f15065a;
            j = ((((i2 != this.f15066b || i2 <= 0) ? 4096L : i2) * this.f15071g) * this.f15072h) / 8;
            j2 = 64;
        }
        return j + j2;
    }

    /* renamed from: a */
    public Format m29331a(byte[] bArr, @Nullable Metadata metadata) {
        bArr[4] = Byte.MIN_VALUE;
        int i = this.f15068d;
        if (i <= 0) {
            i = -1;
        }
        return new Format.Builder().m30504f("audio/flac").m30501h(i).m30515c(this.f15071g).m30491m(this.f15069e).m30521a(Collections.singletonList(bArr)).m30525a(m29334a(metadata)).m30531a();
    }

    public FlacStreamMetadata(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, @Nullable SeekTable seekTable, @Nullable Metadata metadata) {
        this.f15065a = i;
        this.f15066b = i2;
        this.f15067c = i3;
        this.f15068d = i4;
        this.f15069e = i5;
        this.f15070f = m29329b(i5);
        this.f15071g = i6;
        this.f15072h = i7;
        this.f15073i = m29337a(i7);
        this.f15074j = j;
        this.f15075k = seekTable;
        this.f15076l = metadata;
    }

    @Nullable
    /* renamed from: a */
    public Metadata m29334a(@Nullable Metadata metadata) {
        Metadata metadata2 = this.f15076l;
        return metadata2 == null ? metadata : metadata2.m28502a(metadata);
    }

    /* renamed from: a */
    public FlacStreamMetadata m29335a(@Nullable SeekTable seekTable) {
        return new FlacStreamMetadata(this.f15065a, this.f15066b, this.f15067c, this.f15068d, this.f15069e, this.f15071g, this.f15072h, this.f15074j, seekTable, this.f15076l);
    }

    /* renamed from: a */
    public FlacStreamMetadata m29333a(List<PictureFrame> list) {
        return new FlacStreamMetadata(this.f15065a, this.f15066b, this.f15067c, this.f15068d, this.f15069e, this.f15071g, this.f15072h, this.f15074j, this.f15075k, m29334a(m29332a(Collections.emptyList(), list)));
    }

    @Nullable
    /* renamed from: a */
    public static Metadata m29332a(List<String> list, List<PictureFrame> list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            String[] b = Util.m25294b(str, "=");
            if (b.length != 2) {
                String valueOf = String.valueOf(str);
                Log.m25592d("FlacStreamMetadata", valueOf.length() != 0 ? "Failed to parse Vorbis comment: ".concat(valueOf) : new String("Failed to parse Vorbis comment: "));
            } else {
                arrayList.add(new VorbisComment(b[0], b[1]));
            }
        }
        arrayList.addAll(list2);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }
}
