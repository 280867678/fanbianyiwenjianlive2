package com.android.p331dx.p332cf.direct;

import com.android.p331dx.p332cf.iface.AttributeList;
import com.android.p331dx.p332cf.iface.Field;
import com.android.p331dx.p332cf.iface.Member;
import com.android.p331dx.p332cf.iface.StdField;
import com.android.p331dx.p332cf.iface.StdFieldList;
import com.android.p331dx.rop.code.AccessFlags;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstType;

/* renamed from: com.android.dx.cf.direct.FieldListParser */
/* loaded from: classes.dex */
public final class FieldListParser extends MemberListParser {

    /* renamed from: g */
    public final StdFieldList f9466g = new StdFieldList(m34690b());

    public FieldListParser(DirectClassFile directClassFile, CstType cstType, int i, AttributeFactory attributeFactory) {
        super(directClassFile, cstType, i, attributeFactory);
    }

    @Override // com.android.p331dx.p332cf.direct.MemberListParser
    /* renamed from: a */
    public int mo34685a() {
        return 1;
    }

    @Override // com.android.p331dx.p332cf.direct.MemberListParser
    /* renamed from: a */
    public String mo34684a(int i) {
        return AccessFlags.m34058b(i);
    }

    @Override // com.android.p331dx.p332cf.direct.MemberListParser
    /* renamed from: e */
    public String mo34682e() {
        return "field";
    }

    /* renamed from: h */
    public StdFieldList m34692h() {
        m34686g();
        return this.f9466g;
    }

    @Override // com.android.p331dx.p332cf.direct.MemberListParser
    /* renamed from: a */
    public Member mo34683a(int i, int i2, CstNat cstNat, AttributeList attributeList) {
        StdField stdField = new StdField(m34689c(), i2, cstNat, attributeList);
        this.f9466g.m34646a(i, (Field) stdField);
        return stdField;
    }
}
