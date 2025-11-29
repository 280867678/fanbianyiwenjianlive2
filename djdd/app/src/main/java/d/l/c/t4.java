package d.l.c;

import java.util.Map;

/* loaded from: classes.dex */
public class t4 implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public static String f10869a = "wcc-ml-test10.bj";

    /* renamed from: b  reason: collision with root package name */
    public static final String f10870b = f.f10199a;

    /* renamed from: c  reason: collision with root package name */
    public static String f10871c;

    /* renamed from: d  reason: collision with root package name */
    private String f10872d;

    /* renamed from: e  reason: collision with root package name */
    private String f10873e;

    /* renamed from: f  reason: collision with root package name */
    private int f10874f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f10875g = s4.f10816a;

    /* renamed from: h  reason: collision with root package name */
    private boolean f10876h = true;

    /* renamed from: i  reason: collision with root package name */
    private String f10877i;

    /* renamed from: j  reason: collision with root package name */
    private w4 f10878j;

    public t4(Map<String, Integer> map, int i2, String str, w4 w4Var) {
        a(map, i2, str, w4Var);
    }

    public static final String a() {
        String str = f10871c;
        return str != null ? str : c.m5654a() ? "sandbox.xmpush.xiaomi.com" : c.b() ? f10870b : "app.chat.xiaomi.net";
    }

    private void a(Map<String, Integer> map, int i2, String str, w4 w4Var) {
        this.f10874f = i2;
        this.f10872d = str;
        this.f10878j = w4Var;
    }

    public static final void c(String str) {
        f10871c = str;
    }

    /* renamed from: a  reason: collision with other method in class */
    public int m5938a() {
        return this.f10874f;
    }

    public void a(String str) {
        this.f10877i = str;
    }

    public void a(boolean z) {
        this.f10875g = z;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5939a() {
        return this.f10875g;
    }

    /* renamed from: a  reason: collision with other method in class */
    public byte[] m5940a() {
        return null;
    }

    public String b() {
        return this.f10877i;
    }

    public void b(String str) {
        this.f10873e = str;
    }

    public String c() {
        if (this.f10873e == null) {
            this.f10873e = a();
        }
        return this.f10873e;
    }
}
