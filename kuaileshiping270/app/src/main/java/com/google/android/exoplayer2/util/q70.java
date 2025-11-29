package com.google.android.exoplayer2.util;

import okio.ByteString;

/* loaded from: classes6.dex */
public final class q70 {
    public final ByteString OooO00o;
    public final ByteString OooO0O0;
    public final int OooO0OO;
    public static final ByteString OooO0Oo = ByteString.encodeUtf8(":");
    public static final ByteString OooO0o0 = ByteString.encodeUtf8(":status");
    public static final ByteString OooO0o = ByteString.encodeUtf8(":method");
    public static final ByteString OooO0oO = ByteString.encodeUtf8(":path");
    public static final ByteString OooO0oo = ByteString.encodeUtf8(":scheme");
    public static final ByteString OooO = ByteString.encodeUtf8(":authority");

    public q70(String str, String str2) {
        this(ByteString.encodeUtf8(str), ByteString.encodeUtf8(str2));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q70)) {
            return false;
        }
        q70 q70Var = (q70) obj;
        return this.OooO00o.equals(q70Var.OooO00o) && this.OooO0O0.equals(q70Var.OooO0O0);
    }

    public int hashCode() {
        return ((527 + this.OooO00o.hashCode()) * 31) + this.OooO0O0.hashCode();
    }

    public String toString() {
        return j60.OooOOOo("%s: %s", this.OooO00o.utf8(), this.OooO0O0.utf8());
    }

    public q70(ByteString byteString, String str) {
        this(byteString, ByteString.encodeUtf8(str));
    }

    public q70(ByteString byteString, ByteString byteString2) {
        this.OooO00o = byteString;
        this.OooO0O0 = byteString2;
        this.OooO0OO = byteString.size() + 32 + byteString2.size();
    }
}
