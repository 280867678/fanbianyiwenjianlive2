package com.android.p331dx.p332cf.direct;

import com.android.p331dx.p332cf.iface.AttributeList;
import com.android.p331dx.p332cf.iface.Member;
import com.android.p331dx.p332cf.iface.Method;
import com.android.p331dx.p332cf.iface.StdMethod;
import com.android.p331dx.p332cf.iface.StdMethodList;
import com.android.p331dx.rop.code.AccessFlags;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstType;

/* renamed from: com.android.dx.cf.direct.MethodListParser */
/* loaded from: classes.dex */
public final class MethodListParser extends MemberListParser {

    /* renamed from: g */
    public final StdMethodList f9473g = new StdMethodList(m34690b());

    public MethodListParser(DirectClassFile directClassFile, CstType cstType, int i, AttributeFactory attributeFactory) {
        super(directClassFile, cstType, i, attributeFactory);
    }

    @Override // com.android.p331dx.p332cf.direct.MemberListParser
    /* renamed from: a */
    public int mo34685a() {
        return 2;
    }

    @Override // com.android.p331dx.p332cf.direct.MemberListParser
    /* renamed from: a */
    public String mo34684a(int i) {
        return AccessFlags.m34050j(i);
    }

    @Override // com.android.p331dx.p332cf.direct.MemberListParser
    /* renamed from: e */
    public String mo34682e() {
        return "method";
    }

    /* renamed from: h */
    public StdMethodList m34681h() {
        m34686g();
        return this.f9473g;
    }

    @Override // com.android.p331dx.p332cf.direct.MemberListParser
    /* renamed from: a */
    public Member mo34683a(int i, int i2, CstNat cstNat, AttributeList attributeList) {
        StdMethod stdMethod = new StdMethod(m34689c(), i2, cstNat, attributeList);
        this.f9473g.m34640a(i, (Method) stdMethod);
        return stdMethod;
    }
}
