package tencent.p153e6;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: tencent.e6.h */
/* loaded from: classes.dex */
public final class FullSegmentEncryptionKeyCache {

    /* renamed from: a */
    public final LinkedHashMap<Uri, byte[]> f8271a;

    /* compiled from: FullSegmentEncryptionKeyCache.java */
    /* renamed from: tencent.e6.h$a */
    /* loaded from: classes.dex */
    public class C1712a extends LinkedHashMap<Uri, byte[]> {
        public final /* synthetic */ int val$maxSize;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1712a(int i, float f, boolean z, int i2) {
            super(i, f, z);
            this.val$maxSize = i2;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<Uri, byte[]> entry) {
            return size() > this.val$maxSize;
        }
    }

    public FullSegmentEncryptionKeyCache(int i) {
        this.f8271a = new C1712a(i + 1, 1.0f, false, i);
    }
}
