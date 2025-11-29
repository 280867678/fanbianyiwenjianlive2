package com.google.android.exoplayer2.extractor.p337ts;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.ts.TsPayloadReader */
/* loaded from: classes.dex */
public interface TsPayloadReader {

    /* renamed from: com.google.android.exoplayer2.extractor.ts.TsPayloadReader$DvbSubtitleInfo */
    /* loaded from: classes.dex */
    public static final class DvbSubtitleInfo {

        /* renamed from: a */
        public final String f15985a;

        /* renamed from: b */
        public final int f15986b;

        /* renamed from: c */
        public final byte[] f15987c;

        public DvbSubtitleInfo(String str, int i, byte[] bArr) {
            this.f15985a = str;
            this.f15986b = i;
            this.f15987c = bArr;
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.ts.TsPayloadReader$EsInfo */
    /* loaded from: classes.dex */
    public static final class EsInfo {

        /* renamed from: a */
        public final int f15988a;
        @Nullable

        /* renamed from: b */
        public final String f15989b;

        /* renamed from: c */
        public final List<DvbSubtitleInfo> f15990c;

        /* renamed from: d */
        public final byte[] f15991d;

        public EsInfo(int i, @Nullable String str, @Nullable List<DvbSubtitleInfo> list, byte[] bArr) {
            List<DvbSubtitleInfo> list2;
            this.f15988a = i;
            this.f15989b = str;
            if (list == null) {
                list2 = Collections.emptyList();
            } else {
                list2 = Collections.unmodifiableList(list);
            }
            this.f15990c = list2;
            this.f15991d = bArr;
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.ts.TsPayloadReader$Factory */
    /* loaded from: classes.dex */
    public interface Factory {
        /* renamed from: a */
        SparseArray<TsPayloadReader> mo28747a();

        @Nullable
        /* renamed from: a */
        TsPayloadReader mo28746a(int i, EsInfo esInfo);
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.extractor.ts.TsPayloadReader$Flags */
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    /* renamed from: com.google.android.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator */
    /* loaded from: classes.dex */
    public static final class TrackIdGenerator {

        /* renamed from: a */
        public final String f15992a;

        /* renamed from: b */
        public final int f15993b;

        /* renamed from: c */
        public final int f15994c;

        /* renamed from: d */
        public int f15995d;

        /* renamed from: e */
        public String f15996e;

        public TrackIdGenerator(int i, int i2) {
            this(Integer.MIN_VALUE, i, i2);
        }

        /* renamed from: a */
        public void m28745a() {
            int i = this.f15995d;
            this.f15995d = i == Integer.MIN_VALUE ? this.f15993b : i + this.f15994c;
            String str = this.f15992a;
            int i2 = this.f15995d;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11);
            sb.append(str);
            sb.append(i2);
            this.f15996e = sb.toString();
        }

        /* renamed from: b */
        public String m28744b() {
            m28742d();
            return this.f15996e;
        }

        /* renamed from: c */
        public int m28743c() {
            m28742d();
            return this.f15995d;
        }

        /* renamed from: d */
        public final void m28742d() {
            if (this.f15995d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public TrackIdGenerator(int i, int i2, int i3) {
            String str;
            if (i != Integer.MIN_VALUE) {
                StringBuilder sb = new StringBuilder(12);
                sb.append(i);
                sb.append("/");
                str = sb.toString();
            } else {
                str = "";
            }
            this.f15992a = str;
            this.f15993b = i2;
            this.f15994c = i3;
            this.f15995d = Integer.MIN_VALUE;
            this.f15996e = "";
        }
    }

    /* renamed from: a */
    void mo28750a();

    /* renamed from: a */
    void mo28749a(ParsableByteArray parsableByteArray, int i) throws ParserException;

    /* renamed from: a */
    void mo28748a(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TrackIdGenerator trackIdGenerator);
}
