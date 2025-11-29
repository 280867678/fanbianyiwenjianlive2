package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class RtspRequest {

    /* renamed from: a */
    public final Uri f17819a;

    /* renamed from: b */
    public final int f17820b;

    /* renamed from: c */
    public final RtspHeaders f17821c;

    /* renamed from: d */
    public final String f17822d;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Method {
    }

    public RtspRequest(Uri uri, int i, RtspHeaders rtspHeaders, String str) {
        this.f17819a = uri;
        this.f17820b = i;
        this.f17821c = rtspHeaders;
        this.f17822d = str;
    }
}
