package tencent.p465o7;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.c8 */
/* loaded from: classes.dex */
public class C3705c8 extends IOException {

    /* renamed from: a */
    public static final /* synthetic */ int f15585a = 0;

    public C3705c8(String str) {
        super(str);
    }

    /* renamed from: a */
    public static C3705c8 m6311a() {
        return new C3705c8("Protocol message had invalid UTF-8.");
    }

    /* renamed from: b */
    public static C3705c8 m6310b() {
        return new C3705c8("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* renamed from: c */
    public static C3705c8 m6309c() {
        return new C3705c8("Failed to parse the message.");
    }

    /* renamed from: d */
    public static C3705c8 m6308d() {
        return new C3705c8("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
