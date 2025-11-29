package com.google.android.exoplayer2.source.rtsp;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.Iterables;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class RtspHeaders {

    /* renamed from: a */
    public final ImmutableListMultimap<String, String> f17742a;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public final ImmutableListMultimap.Builder<String, String> f17743a = new ImmutableListMultimap.Builder<>();

        /* renamed from: a */
        public Builder m27222a(String str, String str2) {
            this.f17743a.mo18388a((ImmutableListMultimap.Builder<String, String>) Ascii.m19140a(str.trim()), str2.trim());
            return this;
        }

        /* renamed from: a */
        public Builder m27221a(List<String> list) {
            for (int i = 0; i < list.size(); i++) {
                String[] b = Util.m25294b(list.get(i), ":\\s?");
                if (b.length == 2) {
                    m27222a(b[0], b[1]);
                }
            }
            return this;
        }

        /* renamed from: a */
        public Builder m27220a(Map<String, String> map) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                m27222a(entry.getKey(), entry.getValue());
            }
            return this;
        }

        /* renamed from: a */
        public RtspHeaders m27224a() {
            return new RtspHeaders(this);
        }
    }

    /* renamed from: a */
    public ImmutableListMultimap<String, String> m27227a() {
        return this.f17742a;
    }

    /* renamed from: b */
    public ImmutableList<String> m27225b(String str) {
        return this.f17742a.get((ImmutableListMultimap<String, String>) Ascii.m19140a(str));
    }

    public RtspHeaders(Builder builder) {
        this.f17742a = builder.f17743a.mo18389a();
    }

    @Nullable
    /* renamed from: a */
    public String m27226a(String str) {
        ImmutableList<String> b = m27225b(str);
        if (b.isEmpty()) {
            return null;
        }
        return (String) Iterables.m18298b(b);
    }
}
