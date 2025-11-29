package com.huawei.hms.common.internal;

import android.app.Activity;
import com.huawei.hms.support.api.p337a.SubAppInfo;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: com.huawei.hms.common.internal.d */
/* loaded from: classes.dex */
public class ClientSettings {

    /* renamed from: a */
    private String f15495a;

    /* renamed from: b */
    private String f15496b;

    /* renamed from: c */
    private List<Object> f15497c;

    /* renamed from: d */
    private String f15498d;

    /* renamed from: e */
    private List<String> f15499e;

    /* renamed from: f */
    private String f15500f;

    /* renamed from: g */
    private SubAppInfo f15501g;

    /* renamed from: h */
    private WeakReference<Activity> f15502h;

    /* renamed from: i */
    private boolean f15503i;

    public ClientSettings(String str, String str2, List<Object> list, String str3, List<String> list2) {
        this.f15495a = str;
        this.f15496b = str2;
        this.f15497c = list;
        this.f15498d = str3;
        this.f15499e = list2;
    }

    public ClientSettings(String str, String str2, List<Object> list, String str3, List<String> list2, SubAppInfo iVar) {
        this(str, str2, list, str3, list2);
        m9137a(iVar);
    }

    /* renamed from: a */
    public String m9139a() {
        return this.f15495a;
    }

    /* renamed from: b */
    public String m9134b() {
        return this.f15498d;
    }

    /* renamed from: c */
    public SubAppInfo m9133c() {
        return this.f15501g;
    }

    /* renamed from: a */
    public void m9137a(SubAppInfo iVar) {
        this.f15501g = iVar;
    }

    /* renamed from: a */
    public void m9135a(List<String> list) {
        this.f15499e = list;
    }

    /* renamed from: d */
    public String m9132d() {
        return this.f15500f;
    }

    /* renamed from: a */
    public void m9136a(String str) {
        this.f15500f = str;
    }

    /* renamed from: e */
    public Activity m9131e() {
        WeakReference<Activity> weakReference = this.f15502h;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: a */
    public void m9138a(Activity activity) {
        this.f15502h = new WeakReference<>(activity);
        this.f15503i = true;
    }

    /* renamed from: f */
    public boolean m9130f() {
        return this.f15503i;
    }
}
