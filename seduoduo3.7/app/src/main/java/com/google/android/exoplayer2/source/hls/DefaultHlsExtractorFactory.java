package com.google.android.exoplayer2.source.hls;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.p337ts.Ac3Extractor;
import com.google.android.exoplayer2.extractor.p337ts.Ac4Extractor;
import com.google.android.exoplayer2.extractor.p337ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.p337ts.DefaultTsPayloadReaderFactory;
import com.google.android.exoplayer2.extractor.p337ts.TsExtractor;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.FileTypes;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.common.primitives.Ints;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class DefaultHlsExtractorFactory implements HlsExtractorFactory {

    /* renamed from: a */
    public static final int[] f17253a = {8, 13, 11, 2, 0, 1, 7};

    /* renamed from: b */
    public final int f17254b;

    /* renamed from: c */
    public final boolean f17255c;

    public DefaultHlsExtractorFactory() {
        this(0, true);
    }

    public DefaultHlsExtractorFactory(int i, boolean z) {
        this.f17254b = i;
        this.f17255c = z;
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsExtractorFactory
    /* renamed from: a */
    public BundledHlsMediaChunkExtractor mo27581a(Uri uri, Format format, @Nullable List<Format> list, TimestampAdjuster timestampAdjuster, Map<String, List<String>> map, ExtractorInput extractorInput) throws IOException {
        int a = FileTypes.m25632a(format.f13932l);
        int a2 = FileTypes.m25631a(map);
        int a3 = FileTypes.m25633a(uri);
        ArrayList arrayList = new ArrayList(f17253a.length);
        m27614a(a, arrayList);
        m27614a(a2, arrayList);
        m27614a(a3, arrayList);
        for (int i : f17253a) {
            m27614a(i, arrayList);
        }
        Extractor extractor = null;
        extractorInput.mo29319e();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            int intValue = ((Integer) arrayList.get(i2)).intValue();
            Extractor a4 = m27615a(intValue, format, list, timestampAdjuster);
            Assertions.m25717a(a4);
            Extractor extractor2 = a4;
            if (m27611a(extractor2, extractorInput)) {
                return new BundledHlsMediaChunkExtractor(extractor2, format, timestampAdjuster);
            }
            if (extractor == null && (intValue == a || intValue == a2 || intValue == a3 || intValue == 11)) {
                extractor = extractor2;
            }
        }
        Assertions.m25717a(extractor);
        return new BundledHlsMediaChunkExtractor(extractor, format, timestampAdjuster);
    }

    /* renamed from: a */
    public static void m27614a(int i, List<Integer> list) {
        if (Ints.m17126a(f17253a, i) != -1 && !list.contains(Integer.valueOf(i))) {
            list.add(Integer.valueOf(i));
        }
    }

    @Nullable
    @SuppressLint({"SwitchIntDef"})
    /* renamed from: a */
    public final Extractor m27615a(int i, Format format, @Nullable List<Format> list, TimestampAdjuster timestampAdjuster) {
        if (i == 0) {
            return new Ac3Extractor();
        }
        if (i == 1) {
            return new Ac4Extractor();
        }
        if (i == 2) {
            return new AdtsExtractor();
        }
        if (i == 7) {
            return new Mp3Extractor(0, 0L);
        }
        if (i == 8) {
            return m27610a(timestampAdjuster, format, list);
        }
        if (i == 11) {
            return m27613a(this.f17254b, this.f17255c, format, list, timestampAdjuster);
        }
        if (i != 13) {
            return null;
        }
        return new WebvttExtractor(format.f13923c, timestampAdjuster);
    }

    /* renamed from: a */
    public static TsExtractor m27613a(int i, boolean z, Format format, @Nullable List<Format> list, TimestampAdjuster timestampAdjuster) {
        int i2 = i | 16;
        if (list != null) {
            i2 |= 32;
        } else if (z) {
            list = Collections.singletonList(new Format.Builder().m30504f("application/cea-608").m30531a());
        } else {
            list = Collections.emptyList();
        }
        String str = format.f13929i;
        if (!TextUtils.isEmpty(str)) {
            if (!MimeTypes.m25578b(str, "audio/mp4a-latm")) {
                i2 |= 2;
            }
            if (!MimeTypes.m25578b(str, "video/avc")) {
                i2 |= 4;
            }
        }
        return new TsExtractor(2, timestampAdjuster, new DefaultTsPayloadReaderFactory(i2, list));
    }

    /* renamed from: a */
    public static FragmentedMp4Extractor m27610a(TimestampAdjuster timestampAdjuster, Format format, @Nullable List<Format> list) {
        int i = m27612a(format) ? 4 : 0;
        if (list == null) {
            list = Collections.emptyList();
        }
        return new FragmentedMp4Extractor(i, timestampAdjuster, null, list);
    }

    /* renamed from: a */
    public static boolean m27612a(Format format) {
        Metadata metadata = format.f13930j;
        if (metadata == null) {
            return false;
        }
        for (int i = 0; i < metadata.m28504a(); i++) {
            Metadata.Entry a = metadata.m28503a(i);
            if (a instanceof HlsTrackMetadataEntry) {
                return !((HlsTrackMetadataEntry) a).f17434c.isEmpty();
            }
        }
        return false;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public static boolean m27611a(Extractor extractor, ExtractorInput extractorInput) throws IOException {
        try {
            boolean a = extractor.mo27316a(extractorInput);
            extractorInput.mo29319e();
            return a;
        } catch (EOFException unused) {
            extractorInput.mo29319e();
            return false;
        } catch (Throwable th) {
            extractorInput.mo29319e();
            throw th;
        }
    }
}
