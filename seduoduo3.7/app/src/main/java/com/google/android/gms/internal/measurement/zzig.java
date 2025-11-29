package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public class zzig extends IOException {

    /* renamed from: a */
    public zzjg f20674a = null;

    public zzig(String str) {
        super(str);
    }

    /* renamed from: b */
    public static zzig m23525b() {
        return new zzig("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* renamed from: c */
    public static zzig m23524c() {
        return new zzig("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* renamed from: d */
    public static zzig m23523d() {
        return new zzig("CodedInputStream encountered a malformed varint.");
    }

    /* renamed from: e */
    public static zzig m23522e() {
        return new zzig("Protocol message contained an invalid tag (zero).");
    }

    /* renamed from: f */
    public static zzig m23521f() {
        return new zzig("Protocol message end-group tag did not match expected tag.");
    }

    /* renamed from: g */
    public static zzif m23520g() {
        return new zzif("Protocol message tag had invalid wire type.");
    }

    /* renamed from: h */
    public static zzig m23519h() {
        return new zzig("Failed to parse the message.");
    }

    /* renamed from: i */
    public static zzig m23518i() {
        return new zzig("Protocol message had invalid UTF-8.");
    }
}
