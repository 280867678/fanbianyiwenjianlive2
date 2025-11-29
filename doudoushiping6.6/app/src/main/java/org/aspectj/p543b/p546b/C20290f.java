package org.aspectj.p543b.p546b;

import com.tomatolive.library.utils.ConstantUtils;
import java.lang.reflect.Field;
import org.aspectj.lang.reflect.AbstractC20343l;

/* renamed from: org.aspectj.b.b.f */
/* loaded from: classes.dex */
public class C20290f extends AbstractC20296j implements AbstractC20343l {

    /* renamed from: a */
    Class f62603a;

    /* renamed from: b */
    private Field f62604b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20290f(int i, String str, Class cls, Class cls2) {
        super(i, str, cls);
        this.f62603a = cls2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20290f(String str) {
        super(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20343l
    /* renamed from: g */
    public Class mo6929g() {
        if (this.f62603a == null) {
            this.f62603a = m7133c(3);
        }
        return this.f62603a;
    }

    @Override // org.aspectj.p543b.p546b.AbstractC20298l
    /* renamed from: a */
    protected String mo7114a(C20302n nVar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(nVar.m7123a(mo7033d()));
        if (nVar.f62638b) {
            stringBuffer.append(nVar.m7122a(mo6929g()));
        }
        if (nVar.f62638b) {
            stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        stringBuffer.append(nVar.m7121a(mo7032e(), mo7031f()));
        stringBuffer.append(".");
        stringBuffer.append(mo7034c());
        return stringBuffer.toString();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20343l
    /* renamed from: h */
    public Field mo6928h() {
        if (this.f62604b == null) {
            try {
                this.f62604b = mo7032e().getDeclaredField(mo7034c());
            } catch (Exception unused) {
            }
        }
        return this.f62604b;
    }
}
