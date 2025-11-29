package com.umeng.socialize.media;

import android.os.Parcel;
import android.text.TextUtils;

/* renamed from: com.umeng.socialize.media.c */
/* loaded from: classes5.dex */
public abstract class AbstractC16378c implements UMediaObject {

    /* renamed from: a */
    public String f51195a;

    /* renamed from: b */
    protected String f51196b;

    /* renamed from: c */
    protected String f51197c;

    /* renamed from: d */
    protected String f51198d;

    /* renamed from: e */
    protected UMImage f51199e;

    public AbstractC16378c() {
        this.f51195a = null;
        this.f51196b = "";
        this.f51197c = "";
        this.f51198d = "";
    }

    /* renamed from: a */
    public void mo23077a(UMImage uMImage) {
        this.f51199e = uMImage;
    }

    public AbstractC16378c(String str) {
        this.f51195a = null;
        this.f51196b = "";
        this.f51197c = "";
        this.f51198d = "";
        this.f51196b = str;
    }

    /* renamed from: a */
    public String m23078a() {
        return this.f51198d;
    }

    /* renamed from: a */
    public void m23076a(String str) {
        this.f51198d = str;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    /* renamed from: b */
    public String mo23075b() {
        return this.f51196b;
    }

    /* renamed from: c */
    public UMImage mo23018c() {
        return this.f51199e;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    /* renamed from: d */
    public boolean mo23073d() {
        return !TextUtils.isEmpty(this.f51196b);
    }

    /* renamed from: e */
    public String m23072e() {
        return this.f51197c;
    }

    /* renamed from: b */
    public void m23074b(String str) {
        this.f51197c = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC16378c(Parcel parcel) {
        this.f51195a = null;
        this.f51196b = "";
        this.f51197c = "";
        this.f51198d = "";
        if (parcel != null) {
            this.f51196b = parcel.readString();
            this.f51197c = parcel.readString();
        }
    }

    public String toString() {
        return "BaseMediaObject [media_url=" + this.f51196b + ", qzone_title=" + this.f51197c + ", qzone_thumb=]";
    }
}
