package cn.jiguang.p134x;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: cn.jiguang.x.a */
/* loaded from: classes.dex */
public class C1272a {

    /* renamed from: a */
    private int f6397a;

    /* renamed from: b */
    private String f6398b;

    /* renamed from: c */
    private String f6399c;

    /* renamed from: d */
    private int f6400d;

    /* renamed from: e */
    private String f6401e;

    /* renamed from: f */
    private String f6402f;

    /* renamed from: g */
    private Map<String, String> f6403g = new HashMap();

    /* renamed from: h */
    private Map<String, String> f6404h = new HashMap();

    /* renamed from: i */
    private List<Map<String, String>> f6405i = new ArrayList();

    /* renamed from: a */
    public String m18942a() {
        return this.f6398b;
    }

    /* renamed from: a */
    public void m18941a(int i) {
        this.f6400d = i;
    }

    /* renamed from: a */
    public void m18940a(String str) {
        this.f6398b = str;
    }

    /* renamed from: a */
    public void m18939a(String str, String str2) {
        this.f6403g.put(str, str2);
    }

    /* renamed from: b */
    public String m18938b() {
        return this.f6399c;
    }

    /* renamed from: b */
    public void m18937b(int i) {
        this.f6397a = i;
    }

    /* renamed from: b */
    public void m18936b(String str) {
        this.f6399c = str;
    }

    /* renamed from: b */
    public void m18935b(String str, String str2) {
        this.f6404h.put(str, str2);
    }

    /* renamed from: c */
    public int m18934c() {
        return this.f6400d;
    }

    /* renamed from: c */
    public void m18933c(String str) {
        this.f6401e = str;
    }

    /* renamed from: c */
    public void m18932c(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put(str, str2);
        this.f6405i.add(hashMap);
    }

    /* renamed from: d */
    public String m18931d() {
        return this.f6401e;
    }

    /* renamed from: d */
    public void m18930d(String str) {
        this.f6402f = str;
    }

    /* renamed from: e */
    public String m18929e() {
        return this.f6402f;
    }

    /* renamed from: f */
    public Map<String, String> m18928f() {
        return this.f6403g;
    }

    /* renamed from: g */
    public Map<String, String> m18927g() {
        return this.f6404h;
    }

    /* renamed from: h */
    public List<Map<String, String>> m18926h() {
        return this.f6405i;
    }

    /* renamed from: i */
    public int m18925i() {
        return this.f6397a;
    }
}
