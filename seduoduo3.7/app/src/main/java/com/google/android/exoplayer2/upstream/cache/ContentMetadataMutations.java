package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class ContentMetadataMutations {

    /* renamed from: a */
    public final Map<String, Object> f19396a = new HashMap();

    /* renamed from: b */
    public final List<String> f19397b = new ArrayList();

    /* renamed from: a */
    public static ContentMetadataMutations m25790a(ContentMetadataMutations contentMetadataMutations, long j) {
        return contentMetadataMutations.m25787a("exo_len", j);
    }

    /* renamed from: b */
    public List<String> m25784b() {
        return Collections.unmodifiableList(new ArrayList(this.f19397b));
    }

    /* renamed from: a */
    public static ContentMetadataMutations m25789a(ContentMetadataMutations contentMetadataMutations, @Nullable Uri uri) {
        return uri == null ? contentMetadataMutations.m25788a("exo_redir") : contentMetadataMutations.m25785a("exo_redir", uri.toString());
    }

    /* renamed from: a */
    public ContentMetadataMutations m25785a(String str, String str2) {
        m25786a(str, (Object) str2);
        return this;
    }

    /* renamed from: a */
    public ContentMetadataMutations m25787a(String str, long j) {
        m25786a(str, Long.valueOf(j));
        return this;
    }

    /* renamed from: a */
    public ContentMetadataMutations m25788a(String str) {
        this.f19397b.add(str);
        this.f19396a.remove(str);
        return this;
    }

    /* renamed from: a */
    public Map<String, Object> m25791a() {
        HashMap hashMap = new HashMap(this.f19396a);
        for (Map.Entry entry : hashMap.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    /* renamed from: a */
    public final ContentMetadataMutations m25786a(String str, Object obj) {
        Map<String, Object> map = this.f19396a;
        Assertions.m25717a(str);
        Assertions.m25717a(obj);
        map.put(str, obj);
        this.f19397b.remove(str);
        return this;
    }
}
