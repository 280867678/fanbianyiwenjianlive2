package com.kwad.sdk.contentalliance.kwai.kwai;

import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.VideoPlayerStatus;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a */
    public AdTemplate f3147a;

    /* renamed from: b */
    public String f3148b;
    public String c;
    public VideoPlayerStatus d;
    public com.kwad.sdk.contentalliance.kwai.kwai.a e;
    public boolean f;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        private AdTemplate f3149a;

        /* renamed from: b */
        private String f3150b;
        private String c;
        private VideoPlayerStatus d;
        private com.kwad.sdk.contentalliance.kwai.kwai.a e;
        private boolean f = false;

        public a(AdTemplate adTemplate) {
            this.f3149a = adTemplate;
        }

        public final a a(com.kwad.sdk.contentalliance.kwai.kwai.a aVar) {
            this.e = aVar;
            return this;
        }

        public final a a(VideoPlayerStatus videoPlayerStatus) {
            this.d = videoPlayerStatus;
            return this;
        }

        public final a a(String str) {
            this.f3150b = str;
            return this;
        }

        public final a a(boolean z) {
            this.f = z;
            return this;
        }

        public final b a() {
            return new b(this, (byte) 0);
        }

        public final a b(String str) {
            this.c = str;
            return this;
        }
    }

    private b(a aVar) {
        this.e = new com.kwad.sdk.contentalliance.kwai.kwai.a();
        this.f = false;
        this.f3147a = aVar.f3149a;
        this.f3148b = aVar.f3150b;
        this.c = aVar.c;
        this.d = aVar.d;
        if (aVar.e != null) {
            this.e.f3145a = aVar.e.f3145a;
            this.e.f3146b = aVar.e.f3146b;
            this.e.c = aVar.e.c;
            this.e.d = aVar.e.d;
        }
        this.f = aVar.f;
    }

    /* synthetic */ b(a aVar, byte b2) {
        this(aVar);
    }
}
