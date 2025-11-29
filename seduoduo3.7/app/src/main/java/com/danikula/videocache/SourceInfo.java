package com.danikula.videocache;

import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class SourceInfo {

    /* renamed from: a */
    public final String f12604a;

    /* renamed from: b */
    public final long f12605b;

    /* renamed from: c */
    public final String f12606c;

    public SourceInfo(String str, long j, String str2) {
        this.f12604a = str;
        this.f12605b = j;
        this.f12606c = str2;
    }

    @NonNull
    public String toString() {
        return "SourceInfo{url='" + this.f12604a + "', length=" + this.f12605b + ", mime='" + this.f12606c + "'}";
    }
}
