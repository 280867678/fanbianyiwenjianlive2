package com.efs.sdk.p313pa.p314a;

import android.util.Log;
import com.efs.sdk.p313pa.C4198b;
import com.efs.sdk.p313pa.PAMsgListener;
import java.io.BufferedOutputStream;

/* renamed from: com.efs.sdk.pa.a.f */
/* loaded from: classes.dex */
final class C4195f implements AbstractC4193d {

    /* renamed from: a */
    PAMsgListener f15520a;

    /* renamed from: b */
    boolean f15521b;

    /* renamed from: c */
    String f15522c;

    /* renamed from: d */
    BufferedOutputStream f15523d;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0089 A[Catch: Exception -> 0x00ac, TryCatch #0 {Exception -> 0x00ac, blocks: (B:7:0x000f, B:11:0x001c, B:13:0x0022, B:14:0x002c, B:17:0x0036, B:19:0x003c, B:22:0x0048, B:25:0x0052, B:26:0x007f, B:28:0x0089, B:30:0x008f, B:32:0x0095, B:34:0x009d, B:35:0x00a5, B:40:0x0057, B:42:0x005d, B:44:0x0063, B:47:0x006f, B:50:0x0079), top: B:6:0x000f }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C4198b m12444b(String str, long j, long j2) {
        String str2;
        int indexOf;
        int indexOf2;
        int i;
        String substring;
        int lastIndexOf;
        int i2;
        int i3;
        if (str == null) {
            return null;
        }
        C4198b c4198b = new C4198b();
        try {
            int indexOf3 = str.indexOf(":");
            String str3 = "";
            if (indexOf3 != -1) {
                int i4 = indexOf3 + 2;
                if (i4 < str.length()) {
                    str2 = str.substring(i4, str.length());
                    c4198b.f15527a = str2;
                    if (!str.contains("(") && str.contains(")")) {
                        int indexOf4 = str.indexOf("(");
                        int indexOf5 = str.indexOf(")");
                        if (indexOf4 != -1 && indexOf5 != -1 && (i3 = indexOf4 + 1) < str.length() && indexOf5 > i3) {
                            substring = str.substring(i3, indexOf5);
                            c4198b.f15528b = substring;
                            if (!str.contains("null")) {
                            }
                            c4198b.f15529c = str3;
                            c4198b.f15530d = j;
                            c4198b.f15531e = j2;
                            return c4198b;
                        }
                        substring = str3;
                        c4198b.f15528b = substring;
                        if (!str.contains("null")) {
                        }
                        c4198b.f15529c = str3;
                        c4198b.f15530d = j;
                        c4198b.f15531e = j2;
                        return c4198b;
                    }
                    if (str.contains("{") && str.contains("}")) {
                        indexOf = str.indexOf("{");
                        indexOf2 = str.indexOf("}");
                        if (indexOf != -1 && indexOf2 != -1 && (i = indexOf + 1) < str.length() && indexOf2 > i) {
                            substring = str.substring(i, indexOf2);
                            c4198b.f15528b = substring;
                            if (!str.contains("null") && str.contains("}") && (lastIndexOf = str.lastIndexOf("}")) != -1 && (i2 = lastIndexOf + 1) < str.length()) {
                                str3 = str.substring(i2, str.length());
                            }
                            c4198b.f15529c = str3;
                            c4198b.f15530d = j;
                            c4198b.f15531e = j2;
                            return c4198b;
                        }
                    }
                    substring = str3;
                    c4198b.f15528b = substring;
                    if (!str.contains("null")) {
                        str3 = str.substring(i2, str.length());
                    }
                    c4198b.f15529c = str3;
                    c4198b.f15530d = j;
                    c4198b.f15531e = j2;
                    return c4198b;
                }
            }
            str2 = str3;
            c4198b.f15527a = str2;
            if (!str.contains("(")) {
            }
            if (str.contains("{")) {
                indexOf = str.indexOf("{");
                indexOf2 = str.indexOf("}");
                if (indexOf != -1) {
                    substring = str.substring(i, indexOf2);
                    c4198b.f15528b = substring;
                    if (!str.contains("null")) {
                    }
                    c4198b.f15529c = str3;
                    c4198b.f15530d = j;
                    c4198b.f15531e = j2;
                    return c4198b;
                }
            }
            substring = str3;
            c4198b.f15528b = substring;
            if (!str.contains("null")) {
            }
            c4198b.f15529c = str3;
            c4198b.f15530d = j;
            c4198b.f15531e = j2;
            return c4198b;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.efs.sdk.p313pa.p314a.AbstractC4193d
    /* renamed from: a */
    public final void mo12445a(String str, long j, long j2) {
        C4198b m12444b = m12444b(str, j, j2);
        if (m12444b != null) {
            if (this.f15521b) {
                Log.e("PerformanceAnalyze", m12444b.toString());
            }
            if (this.f15522c != null) {
                try {
                    BufferedOutputStream bufferedOutputStream = this.f15523d;
                    bufferedOutputStream.write((m12444b.toString() + "\n").getBytes());
                } catch (Exception unused) {
                }
            }
            this.f15520a.msg(m12444b);
        }
    }
}
