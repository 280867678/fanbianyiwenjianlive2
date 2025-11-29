package com.google.android.gms.tagmanager;

import java.util.Arrays;

/* access modifiers changed from: package-private */
public final class zzay {
    final String zzbhb;
    final byte[] zzkfd;

    zzay(String str, byte[] bArr) {
        this.zzbhb = str;
        this.zzkfd = bArr;
    }

    public final String toString() {
        String str = this.zzbhb;
        int hashCode = Arrays.hashCode(this.zzkfd);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 54);
        sb.append("KeyAndSerialized: key = ");
        sb.append(str);
        sb.append(" serialized hash = ");
        sb.append(hashCode);
        return sb.toString();
    }
}
