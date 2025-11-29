package org.aspectj.p539a.p540a.p542b;

import com.xiaomi.mipush.sdk.C16737c;
import java.util.StringTokenizer;
import org.aspectj.lang.reflect.AbstractC20330aa;
import org.aspectj.lang.reflect.AbstractC20334c;
import org.aspectj.lang.reflect.AbstractC20341j;

/* renamed from: org.aspectj.a.a.b.f */
/* loaded from: classes.dex */
public class C20250f implements AbstractC20341j {

    /* renamed from: a */
    private AbstractC20334c<?> f62528a;

    /* renamed from: b */
    private AbstractC20330aa[] f62529b;

    /* renamed from: c */
    private String f62530c;

    public C20250f(String str, AbstractC20334c cVar) {
        this.f62528a = cVar;
        this.f62530c = str;
        StringTokenizer stringTokenizer = new StringTokenizer(str.startsWith("(") ? str.substring(1, str.length() - 1) : str, C16737c.f52602r);
        this.f62529b = new AbstractC20330aa[stringTokenizer.countTokens()];
        int i = 0;
        while (true) {
            AbstractC20330aa[] aaVarArr = this.f62529b;
            if (i < aaVarArr.length) {
                aaVarArr[i] = new C20265s(stringTokenizer.nextToken().trim());
                i++;
            } else {
                return;
            }
        }
    }

    @Override // org.aspectj.lang.reflect.AbstractC20341j
    /* renamed from: a */
    public AbstractC20334c mo6934a() {
        return this.f62528a;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20341j
    /* renamed from: b */
    public AbstractC20330aa[] mo6933b() {
        return this.f62529b;
    }

    public String toString() {
        return "declare precedence : " + this.f62530c;
    }
}
