package com.xiaomi.mipush.sdk;

import com.xiaomi.mipush.sdk.PushMessageHandler;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.mipush.sdk.o */
/* loaded from: classes2.dex */
public class C6279o implements PushMessageHandler.AbstractC6215a {

    /* renamed from: a */
    private String f23928a;

    /* renamed from: b */
    private int f23929b;

    /* renamed from: c */
    private String f23930c;

    /* renamed from: d */
    private String f23931d;

    /* renamed from: e */
    private String f23932e;

    /* renamed from: f */
    private String f23933f;

    /* renamed from: g */
    private int f23934g;

    /* renamed from: h */
    private int f23935h;

    /* renamed from: i */
    private int f23936i;

    /* renamed from: j */
    private boolean f23937j;

    /* renamed from: k */
    private String f23938k;

    /* renamed from: l */
    private String f23939l;

    /* renamed from: m */
    private String f23940m;

    /* renamed from: n */
    private boolean f23941n = false;

    /* renamed from: o */
    private HashMap<String, String> f23942o = new HashMap<>();

    /* renamed from: a */
    public String m2780a() {
        return this.f23928a;
    }

    /* renamed from: a */
    public void m2779a(int i) {
        this.f23929b = i;
    }

    /* renamed from: a */
    public void m2778a(String str) {
        this.f23928a = str;
    }

    /* renamed from: a */
    public void m2777a(Map<String, String> map) {
        this.f23942o.clear();
        if (map != null) {
            this.f23942o.putAll(map);
        }
    }

    /* renamed from: a */
    public void m2776a(boolean z) {
        this.f23941n = z;
    }

    /* renamed from: b */
    public void m2774b(int i) {
        this.f23935h = i;
    }

    /* renamed from: b */
    public void m2773b(String str) {
        this.f23930c = str;
    }

    /* renamed from: b */
    public void m2772b(boolean z) {
        this.f23937j = z;
    }

    /* renamed from: b */
    public boolean m2775b() {
        return this.f23941n;
    }

    /* renamed from: c */
    public String m2771c() {
        return this.f23930c;
    }

    /* renamed from: c */
    public void m2770c(int i) {
        this.f23936i = i;
    }

    /* renamed from: c */
    public void m2769c(String str) {
        this.f23931d = str;
    }

    /* renamed from: d */
    public String m2768d() {
        return this.f23931d;
    }

    /* renamed from: d */
    public void m2767d(int i) {
        this.f23934g = i;
    }

    /* renamed from: d */
    public void m2766d(String str) {
        this.f23933f = str;
    }

    /* renamed from: e */
    public String m2765e() {
        return this.f23932e;
    }

    /* renamed from: e */
    public void m2764e(String str) {
        this.f23932e = str;
    }

    /* renamed from: f */
    public int m2763f() {
        return this.f23936i;
    }

    /* renamed from: f */
    public void m2762f(String str) {
        this.f23938k = str;
    }

    /* renamed from: g */
    public void m2760g(String str) {
        this.f23939l = str;
    }

    /* renamed from: g */
    public boolean m2761g() {
        return this.f23937j;
    }

    /* renamed from: h */
    public String m2759h() {
        return this.f23940m;
    }

    /* renamed from: h */
    public void m2758h(String str) {
        this.f23940m = str;
    }

    /* renamed from: i */
    public int m2757i() {
        return this.f23934g;
    }

    /* renamed from: j */
    public Map<String, String> m2756j() {
        return this.f23942o;
    }

    public String toString() {
        return "messageId={" + this.f23928a + "},passThrough={" + this.f23934g + "},alias={" + this.f23931d + "},topic={" + this.f23932e + "},userAccount={" + this.f23933f + "},content={" + this.f23930c + "},description={" + this.f23938k + "},title={" + this.f23939l + "},isNotified={" + this.f23937j + "},notifyId={" + this.f23936i + "},notifyType={" + this.f23935h + "}, category={" + this.f23940m + "}, extra={" + this.f23942o + "}";
    }
}
