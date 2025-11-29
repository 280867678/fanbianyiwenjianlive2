package com.airbnb.lottie.model;

import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0236j;
import android.support.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.airbnb.lottie.model.e */
/* loaded from: classes2.dex */
public class C2591e {

    /* renamed from: a */
    private final List<String> f5047a;
    @AbstractC0209ag

    /* renamed from: b */
    private AbstractC2592f f5048b;

    public C2591e(String... strArr) {
        this.f5047a = Arrays.asList(strArr);
    }

    private C2591e(C2591e eVar) {
        this.f5047a = new ArrayList(eVar.f5047a);
        this.f5048b = eVar.f5048b;
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    @AbstractC0236j
    /* renamed from: a */
    public C2591e m67269a(String str) {
        C2591e eVar = new C2591e(this);
        eVar.f5047a.add(str);
        return eVar;
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public C2591e m67270a(AbstractC2592f fVar) {
        C2591e eVar = new C2591e(this);
        eVar.f5048b = fVar;
        return eVar;
    }

    @AbstractC0209ag
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public AbstractC2592f m67271a() {
        return this.f5048b;
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public boolean m67268a(String str, int i) {
        if (m67266b(str)) {
            return true;
        }
        if (i >= this.f5047a.size()) {
            return false;
        }
        return this.f5047a.get(i).equals(str) || this.f5047a.get(i).equals("**") || this.f5047a.get(i).equals("*");
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: b */
    public int m67265b(String str, int i) {
        if (m67266b(str)) {
            return 0;
        }
        if (!this.f5047a.get(i).equals("**")) {
            return 1;
        }
        return (i != this.f5047a.size() - 1 && this.f5047a.get(i + 1).equals(str)) ? 2 : 0;
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: c */
    public boolean m67263c(String str, int i) {
        if (i >= this.f5047a.size()) {
            return false;
        }
        boolean z = i == this.f5047a.size() - 1;
        String str2 = this.f5047a.get(i);
        if (!str2.equals("**")) {
            return (z || (i == this.f5047a.size() + (-2) && m67264c())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z && this.f5047a.get(i + 1).equals(str)) {
            return i == this.f5047a.size() + (-2) || (i == this.f5047a.size() + (-3) && m67264c());
        }
        if (z) {
            return true;
        }
        int i2 = i + 1;
        if (i2 < this.f5047a.size() - 1) {
            return false;
        }
        return this.f5047a.get(i2).equals(str);
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: d */
    public boolean m67262d(String str, int i) {
        return str.equals("__container") || i < this.f5047a.size() - 1 || this.f5047a.get(i).equals("**");
    }

    /* renamed from: b */
    private boolean m67266b(String str) {
        return str.equals("__container");
    }

    /* renamed from: c */
    private boolean m67264c() {
        List<String> list = this.f5047a;
        return list.get(list.size() - 1).equals("**");
    }

    /* renamed from: b */
    public String m67267b() {
        return this.f5047a.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.f5047a);
        sb.append(",resolved=");
        sb.append(this.f5048b != null);
        sb.append('}');
        return sb.toString();
    }
}
