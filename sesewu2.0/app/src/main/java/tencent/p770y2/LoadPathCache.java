package tencent.p770y2;

import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p118d3.MultiClassKey;
import tencent.p305j2.DecodePath;
import tencent.p305j2.LoadPath;
import tencent.p643u.ArrayMap;
import tencent.p677v2.UnitTranscoder;

/* renamed from: tencent.y2.c */
/* loaded from: classes.dex */
public class LoadPathCache {

    /* renamed from: c */
    public static final LoadPath<?, ?, ?> f26249c = new LoadPath<>(Object.class, Object.class, Object.class, Collections.singletonList(new DecodePath(Object.class, Object.class, Object.class, Collections.emptyList(), new UnitTranscoder(), null)), null);

    /* renamed from: a */
    public final ArrayMap<MultiClassKey, LoadPath<?, ?, ?>> f26250a = new ArrayMap<>();

    /* renamed from: b */
    public final AtomicReference<MultiClassKey> f26251b = new AtomicReference<>();
}
