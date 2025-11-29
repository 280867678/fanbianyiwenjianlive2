package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import java.lang.Comparable;
import java.util.Map;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public interface RangeMap<K extends Comparable, V> {
    /* renamed from: b */
    Map<Range<K>, V> mo17552b();
}
