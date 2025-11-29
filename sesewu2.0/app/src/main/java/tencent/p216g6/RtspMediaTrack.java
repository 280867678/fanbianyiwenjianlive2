package tencent.p216g6;

import android.net.Uri;
import android.util.Base64;
import tencent.p774y6.NalUnitUtil;

/* renamed from: tencent.g6.t */
/* loaded from: classes.dex */
public final class RtspMediaTrack {

    /* renamed from: a */
    public final RtpPayloadFormat f9822a;

    /* renamed from: b */
    public final Uri f9823b;

    /* JADX WARN: Removed duplicated region for block: B:102:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public RtspMediaTrack(tencent.p216g6.MediaDescription r21, android.net.Uri r22) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p216g6.RtspMediaTrack.<init>(tencent.g6.i, android.net.Uri):void");
    }

    /* renamed from: a */
    public static byte[] m8449a(String str) {
        byte[] decode = Base64.decode(str, 0);
        int length = decode.length;
        byte[] bArr = NalUnitUtil.f26397a;
        byte[] bArr2 = new byte[length + bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        System.arraycopy(decode, 0, bArr2, bArr.length, decode.length);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RtspMediaTrack.class != obj.getClass()) {
            return false;
        }
        RtspMediaTrack tVar = (RtspMediaTrack) obj;
        return this.f9822a.equals(tVar.f9822a) && this.f9823b.equals(tVar.f9823b);
    }

    public int hashCode() {
        return this.f9823b.hashCode() + ((this.f9822a.hashCode() + 217) * 31);
    }
}
