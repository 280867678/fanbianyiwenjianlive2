package d.l.c;

import java.net.InetSocketAddress;

/* loaded from: classes.dex */
public final class v1 {

    /* renamed from: a  reason: collision with root package name */
    private String f10934a;

    /* renamed from: b  reason: collision with root package name */
    private int f10935b;

    public v1(String str, int i2) {
        this.f10934a = str;
        this.f10935b = i2;
    }

    public static v1 a(String str, int i2) {
        String str2;
        int lastIndexOf = str.lastIndexOf(":");
        if (lastIndexOf != -1) {
            str2 = str.substring(0, lastIndexOf);
            try {
                int parseInt = Integer.parseInt(str.substring(lastIndexOf + 1));
                if (parseInt > 0) {
                    i2 = parseInt;
                }
            } catch (NumberFormatException unused) {
            }
        } else {
            str2 = str;
        }
        return new v1(str2, i2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public static InetSocketAddress m5955a(String str, int i2) {
        v1 a2 = a(str, i2);
        return new InetSocketAddress(a2.m5956a(), a2.a());
    }

    public int a() {
        return this.f10935b;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5956a() {
        return this.f10934a;
    }

    public String toString() {
        if (this.f10935b <= 0) {
            return this.f10934a;
        }
        return this.f10934a + ":" + this.f10935b;
    }
}
