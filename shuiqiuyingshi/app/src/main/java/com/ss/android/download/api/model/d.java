package com.ss.android.download.api.model;

/* compiled from: QuickAppModel.java */
/* loaded from: classes6.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private String f4137a;

    /* renamed from: b  reason: collision with root package name */
    private String f4138b;

    public d(a aVar) {
        this.f4137a = aVar.f4139a;
        this.f4138b = aVar.f4140b;
    }

    public String a() {
        return this.f4137a;
    }

    /* compiled from: QuickAppModel.java */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f4139a;

        /* renamed from: b  reason: collision with root package name */
        private String f4140b;

        public a a(String str) {
            this.f4139a = str;
            return this;
        }

        public d a() {
            return new d(this);
        }
    }
}
