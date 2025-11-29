package d.l.c;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class p3 {

    /* renamed from: g  reason: collision with root package name */
    private static volatile p3 f10723g;

    /* renamed from: a  reason: collision with root package name */
    private Context f10724a;

    /* renamed from: b  reason: collision with root package name */
    private HashMap<r3, s3> f10725b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private String f10726c;

    /* renamed from: d  reason: collision with root package name */
    private String f10727d;

    /* renamed from: e  reason: collision with root package name */
    private int f10728e;

    /* renamed from: f  reason: collision with root package name */
    private t3 f10729f;

    private p3(Context context) {
        this.f10724a = context;
        this.f10725b.put(r3.SERVICE_ACTION, new v3());
        this.f10725b.put(r3.SERVICE_COMPONENT, new w3());
        this.f10725b.put(r3.ACTIVITY, new n3());
        this.f10725b.put(r3.PROVIDER, new u3());
    }

    public static p3 a(Context context) {
        if (f10723g == null) {
            synchronized (p3.class) {
                if (f10723g == null) {
                    f10723g = new p3(context);
                }
            }
        }
        return f10723g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(r3 r3Var, Context context, o3 o3Var) {
        this.f10725b.get(r3Var).a(context, o3Var);
    }

    public int a() {
        return this.f10728e;
    }

    /* renamed from: a  reason: collision with other method in class */
    public t3 m5874a() {
        return this.f10729f;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5875a() {
        return this.f10726c;
    }

    public void a(int i2) {
        this.f10728e = i2;
    }

    public void a(Context context, String str, int i2, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            l3.a(context, "" + str, 1008, "A receive a incorrect message");
            return;
        }
        a(i2);
        j.a(this.f10724a).a(new q3(this, str, context, str2, str3));
    }

    public void a(r3 r3Var, Context context, Intent intent, String str) {
        if (r3Var != null) {
            this.f10725b.get(r3Var).a(context, intent, str);
        } else {
            l3.a(context, "null", 1008, "A receive a incorrect message with empty type");
        }
    }

    public void a(t3 t3Var) {
        this.f10729f = t3Var;
    }

    public void a(String str) {
        this.f10726c = str;
    }

    public void a(String str, String str2, int i2, t3 t3Var) {
        a(str);
        b(str2);
        a(i2);
        a(t3Var);
    }

    public String b() {
        return this.f10727d;
    }

    public void b(String str) {
        this.f10727d = str;
    }
}
