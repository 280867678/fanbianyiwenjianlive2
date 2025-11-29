package com.google.android.exoplayer2.source.dash.manifest;

/* loaded from: classes.dex */
public final class UtcTimingElement {

    /* renamed from: a */
    public final String f17239a;

    /* renamed from: b */
    public final String f17240b;

    public UtcTimingElement(String str, String str2) {
        this.f17239a = str;
        this.f17240b = str2;
    }

    public String toString() {
        String str = this.f17239a;
        String str2 = this.f17240b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        return sb.toString();
    }
}
