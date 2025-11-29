package com.google.android.exoplayer2.transformer;

import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSortedMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class SegmentSpeedProvider implements SpeedProvider {

    /* renamed from: a */
    public final ImmutableSortedMap<Long, Float> f18625a;

    /* renamed from: b */
    public final float f18626b;

    public SegmentSpeedProvider(Format format) {
        float b = m26453b(format);
        this.f18626b = b == -3.4028235E38f ? 1.0f : b / 30.0f;
        this.f18625a = m26454a(format, this.f18626b);
    }

    /* renamed from: b */
    public static float m26453b(Format format) {
        Metadata metadata = format.f13930j;
        if (metadata == null) {
            return -3.4028235E38f;
        }
        for (int i = 0; i < metadata.m28504a(); i++) {
            Metadata.Entry a = metadata.m28503a(i);
            if (a instanceof SmtaMetadataEntry) {
                return ((SmtaMetadataEntry) a).f16301a;
            }
        }
        return -3.4028235E38f;
    }

    @Override // com.google.android.exoplayer2.transformer.SpeedProvider
    /* renamed from: a */
    public float mo26452a(long j) {
        Assertions.m25714a(j >= 0);
        Map.Entry<Long, Float> floorEntry = this.f18625a.floorEntry(Long.valueOf(j));
        return floorEntry != null ? floorEntry.getValue().floatValue() : this.f18626b;
    }

    /* renamed from: a */
    public static ImmutableSortedMap<Long, Float> m26454a(Format format, float f) {
        ImmutableList<SlowMotionData.Segment> a = m26455a(format);
        if (a.isEmpty()) {
            return ImmutableSortedMap.m18341j();
        }
        TreeMap treeMap = new TreeMap();
        for (int i = 0; i < a.size(); i++) {
            SlowMotionData.Segment segment = a.get(i);
            treeMap.put(Long.valueOf(C2980C.m30775a(segment.f16298b)), Float.valueOf(f / segment.f16300d));
        }
        for (int i2 = 0; i2 < a.size(); i2++) {
            SlowMotionData.Segment segment2 = a.get(i2);
            if (!treeMap.containsKey(Long.valueOf(C2980C.m30775a(segment2.f16299c)))) {
                treeMap.put(Long.valueOf(C2980C.m30775a(segment2.f16299c)), Float.valueOf(f));
            }
        }
        return ImmutableSortedMap.m18345a((Map) treeMap);
    }

    /* renamed from: a */
    public static ImmutableList<SlowMotionData.Segment> m26455a(Format format) {
        ArrayList arrayList = new ArrayList();
        Metadata metadata = format.f13930j;
        if (metadata != null) {
            for (int i = 0; i < metadata.m28504a(); i++) {
                Metadata.Entry a = metadata.m28503a(i);
                if (a instanceof SlowMotionData) {
                    arrayList.addAll(((SlowMotionData) a).f16296a);
                }
            }
        }
        return ImmutableList.m18420a((Comparator) SlowMotionData.Segment.f16297a, (Iterable) arrayList);
    }
}
