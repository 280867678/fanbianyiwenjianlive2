package mtopsdk.network.domain;

import java.util.List;
import java.util.Map;

/* compiled from: Response.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final d f12957a;

    /* renamed from: b  reason: collision with root package name */
    public final int f12958b;

    /* renamed from: c  reason: collision with root package name */
    public final String f12959c;

    /* renamed from: d  reason: collision with root package name */
    public final Map<String, List<String>> f12960d;

    /* renamed from: e  reason: collision with root package name */
    public final i f12961e;

    /* renamed from: f  reason: collision with root package name */
    public final mtopsdk.network.domain.a f12962f;

    /* compiled from: Response.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        d f12963a;

        /* renamed from: b  reason: collision with root package name */
        int f12964b = -1;

        /* renamed from: c  reason: collision with root package name */
        String f12965c;

        /* renamed from: d  reason: collision with root package name */
        Map<String, List<String>> f12966d;

        /* renamed from: e  reason: collision with root package name */
        i f12967e;

        /* renamed from: f  reason: collision with root package name */
        mtopsdk.network.domain.a f12968f;

        public a a(d dVar) {
            this.f12963a = dVar;
            return this;
        }

        public a a(int i2) {
            this.f12964b = i2;
            return this;
        }

        public a a(String str) {
            this.f12965c = str;
            return this;
        }

        public a a(Map<String, List<String>> map) {
            this.f12966d = map;
            return this;
        }

        public a a(i iVar) {
            this.f12967e = iVar;
            return this;
        }

        public a a(mtopsdk.network.domain.a aVar) {
            this.f12968f = aVar;
            return this;
        }

        public h a() {
            if (this.f12963a != null) {
                return new h(this);
            }
            throw new IllegalStateException("request == null");
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("Response{ code=");
        sb.append(this.f12958b);
        sb.append(", message=");
        sb.append(this.f12959c);
        sb.append(", headers");
        sb.append(this.f12960d);
        sb.append(", body");
        sb.append(this.f12961e);
        sb.append(", request");
        sb.append(this.f12957a);
        sb.append(", stat");
        sb.append(this.f12962f);
        sb.append("}");
        return sb.toString();
    }

    private h(a aVar) {
        this.f12957a = aVar.f12963a;
        this.f12958b = aVar.f12964b;
        this.f12959c = aVar.f12965c;
        this.f12960d = aVar.f12966d;
        this.f12961e = aVar.f12967e;
        this.f12962f = aVar.f12968f;
    }
}
