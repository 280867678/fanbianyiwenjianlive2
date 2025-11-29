package com.android.p331dx.p332cf.code;

import com.android.p331dx.p332cf.attrib.AttCode;
import com.android.p331dx.p332cf.attrib.AttLineNumberTable;
import com.android.p331dx.p332cf.attrib.AttLocalVariableTable;
import com.android.p331dx.p332cf.attrib.AttLocalVariableTypeTable;
import com.android.p331dx.p332cf.iface.AttributeList;
import com.android.p331dx.p332cf.iface.ClassFile;
import com.android.p331dx.p332cf.iface.Method;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Prototype;

/* renamed from: com.android.dx.cf.code.ConcreteMethod */
/* loaded from: classes.dex */
public final class ConcreteMethod implements Method {

    /* renamed from: a */
    public final Method f9345a;

    /* renamed from: b */
    public final ClassFile f9346b;

    /* renamed from: c */
    public final AttCode f9347c;

    /* renamed from: d */
    public final LineNumberList f9348d;

    /* renamed from: e */
    public final LocalVariableList f9349e;

    public ConcreteMethod(Method method, ClassFile classFile, boolean z, boolean z2) {
        this.f9345a = method;
        this.f9346b = classFile;
        this.f9347c = (AttCode) method.getAttributes().mo34648a("Code");
        AttributeList b = this.f9347c.m35041b();
        LineNumberList lineNumberList = LineNumberList.f9356c;
        if (z) {
            for (AttLineNumberTable attLineNumberTable = (AttLineNumberTable) b.mo34648a("LineNumberTable"); attLineNumberTable != null; attLineNumberTable = (AttLineNumberTable) b.mo34649a(attLineNumberTable)) {
                lineNumberList = LineNumberList.m34920a(lineNumberList, attLineNumberTable.m35031b());
            }
        }
        this.f9348d = lineNumberList;
        LocalVariableList localVariableList = LocalVariableList.f9359c;
        if (z2) {
            for (AttLocalVariableTable attLocalVariableTable = (AttLocalVariableTable) b.mo34648a("LocalVariableTable"); attLocalVariableTable != null; attLocalVariableTable = (AttLocalVariableTable) b.mo34649a(attLocalVariableTable)) {
                localVariableList = LocalVariableList.m34912a(localVariableList, attLocalVariableTable.m35026b());
            }
            LocalVariableList localVariableList2 = LocalVariableList.f9359c;
            for (AttLocalVariableTypeTable attLocalVariableTypeTable = (AttLocalVariableTypeTable) b.mo34648a("LocalVariableTypeTable"); attLocalVariableTypeTable != null; attLocalVariableTypeTable = (AttLocalVariableTypeTable) b.mo34649a(attLocalVariableTypeTable)) {
                localVariableList2 = LocalVariableList.m34912a(localVariableList2, attLocalVariableTypeTable.m35026b());
            }
            if (localVariableList2.size() != 0) {
                localVariableList = LocalVariableList.m34911b(localVariableList, localVariableList2);
            }
        }
        this.f9349e = localVariableList;
    }

    @Override // com.android.p331dx.p332cf.iface.Member
    /* renamed from: a */
    public int mo34645a() {
        return this.f9345a.mo34645a();
    }

    @Override // com.android.p331dx.p332cf.iface.Member
    /* renamed from: b */
    public CstType mo34644b() {
        return this.f9345a.mo34644b();
    }

    @Override // com.android.p331dx.p332cf.iface.Member
    /* renamed from: c */
    public CstNat mo34643c() {
        return this.f9345a.mo34643c();
    }

    @Override // com.android.p331dx.p332cf.iface.Member
    /* renamed from: d */
    public CstString mo34642d() {
        return this.f9345a.mo34642d();
    }

    @Override // com.android.p331dx.p332cf.iface.Method
    /* renamed from: e */
    public Prototype mo34641e() {
        return this.f9345a.mo34641e();
    }

    /* renamed from: f */
    public ByteCatchList m34959f() {
        return this.f9347c.m35040c();
    }

    /* renamed from: g */
    public BytecodeArray m34958g() {
        return this.f9347c.m35039d();
    }

    @Override // com.android.p331dx.p332cf.iface.Member
    public AttributeList getAttributes() {
        return this.f9345a.getAttributes();
    }

    @Override // com.android.p331dx.p332cf.iface.Member
    public CstString getName() {
        return this.f9345a.getName();
    }

    /* renamed from: h */
    public LocalVariableList m34957h() {
        return this.f9349e;
    }

    /* renamed from: i */
    public int m34956i() {
        return this.f9347c.m35038e();
    }

    /* renamed from: j */
    public int m34955j() {
        return this.f9347c.m35037f();
    }

    /* renamed from: k */
    public CstString m34954k() {
        return this.f9346b.mo34652g();
    }

    /* renamed from: l */
    public final boolean m34953l() {
        return (this.f9346b.mo34653a() & 512) != 0 && !mo34643c().m33783p();
    }

    /* renamed from: m */
    public final boolean m34952m() {
        return (mo34645a() & 8) != 0;
    }

    /* renamed from: a */
    public SourcePosition m34960a(int i) {
        return new SourcePosition(m34954k(), i, this.f9348d.m34919f(i));
    }
}
