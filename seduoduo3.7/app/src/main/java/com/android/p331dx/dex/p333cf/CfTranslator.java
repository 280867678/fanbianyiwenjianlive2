package com.android.p331dx.dex.p333cf;

import com.android.dex.util.ExceptionWithContext;
import com.android.p331dx.command.dexer.DxContext;
import com.android.p331dx.dex.DexOptions;
import com.android.p331dx.dex.code.DalvCode;
import com.android.p331dx.dex.code.RopTranslator;
import com.android.p331dx.dex.file.CallSiteIdsSection;
import com.android.p331dx.dex.file.ClassDefItem;
import com.android.p331dx.dex.file.DexFile;
import com.android.p331dx.dex.file.EncodedField;
import com.android.p331dx.dex.file.FieldIdsSection;
import com.android.p331dx.dex.file.MethodHandlesSection;
import com.android.p331dx.dex.file.MethodIdsSection;
import com.android.p331dx.p332cf.code.BootstrapMethodsList;
import com.android.p331dx.p332cf.direct.DirectClassFile;
import com.android.p331dx.p332cf.iface.Field;
import com.android.p331dx.p332cf.iface.FieldList;
import com.android.p331dx.rop.annotation.Annotations;
import com.android.p331dx.rop.code.AccessFlags;
import com.android.p331dx.rop.code.LocalVariableInfo;
import com.android.p331dx.rop.code.RopMethod;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.ConstantPool;
import com.android.p331dx.rop.cst.CstBaseMethodRef;
import com.android.p331dx.rop.cst.CstBoolean;
import com.android.p331dx.rop.cst.CstByte;
import com.android.p331dx.rop.cst.CstCallSite;
import com.android.p331dx.rop.cst.CstCallSiteRef;
import com.android.p331dx.rop.cst.CstChar;
import com.android.p331dx.rop.cst.CstEnumRef;
import com.android.p331dx.rop.cst.CstFieldRef;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.cst.CstInterfaceMethodRef;
import com.android.p331dx.rop.cst.CstInvokeDynamic;
import com.android.p331dx.rop.cst.CstMethodHandle;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstShort;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.cst.TypedConstant;
import com.android.p331dx.rop.type.Type;

/* renamed from: com.android.dx.dex.cf.CfTranslator */
/* loaded from: classes.dex */
public class CfTranslator {
    /* renamed from: a */
    public static ClassDefItem m34584a(DxContext dxContext, DirectClassFile directClassFile, byte[] bArr, CfOptions cfOptions, DexOptions dexOptions, DexFile dexFile) {
        try {
            return m34581b(dxContext, directClassFile, bArr, cfOptions, dexOptions, dexFile);
        } catch (RuntimeException e) {
            throw ExceptionWithContext.m35147a(e, "...while processing " + directClassFile.m34705h());
        }
    }

    /* renamed from: b */
    public static ClassDefItem m34581b(DxContext dxContext, DirectClassFile directClassFile, byte[] bArr, CfOptions cfOptions, DexOptions dexOptions, DexFile dexFile) {
        dxContext.f9489b.m34576a(cfOptions.f9597e, cfOptions.f9598f);
        ClassDefItem classDefItem = new ClassDefItem(directClassFile.m34697p(), directClassFile.mo34653a() & (-33), directClassFile.m34698o(), directClassFile.m34704i(), cfOptions.f9593a == 1 ? null : directClassFile.mo34652g());
        Annotations a = AttributeTranslator.m34596a(directClassFile, cfOptions);
        if (a.size() != 0) {
            classDefItem.m34299a(a, dexFile);
        }
        FieldIdsSection f = dexFile.m34234f();
        MethodIdsSection l = dexFile.m34228l();
        MethodHandlesSection k = dexFile.m34229k();
        CallSiteIdsSection b = dexFile.m34240b();
        m34586a(directClassFile, classDefItem, dexFile);
        m34585a(dxContext, directClassFile, cfOptions, dexOptions, classDefItem, dexFile);
        ConstantPool e = directClassFile.m34707e();
        int size = e.size();
        for (int i = 0; i < size; i++) {
            Constant a2 = e.mo33758a(i);
            if (a2 instanceof CstMethodRef) {
                l.m34176b((CstBaseMethodRef) a2);
            } else if (a2 instanceof CstInterfaceMethodRef) {
                l.m34176b(((CstInterfaceMethodRef) a2).m33815s());
            } else if (a2 instanceof CstFieldRef) {
                f.m34203b((CstFieldRef) a2);
            } else if (a2 instanceof CstEnumRef) {
                f.m34203b(((CstEnumRef) a2).m33820k());
            } else if (a2 instanceof CstMethodHandle) {
                k.m34182b((CstMethodHandle) a2);
            } else if (a2 instanceof CstInvokeDynamic) {
                CstInvokeDynamic cstInvokeDynamic = (CstInvokeDynamic) a2;
                BootstrapMethodsList.Item item = directClassFile.m34709c().get(cstInvokeDynamic.m33810j());
                CstCallSite a3 = CstCallSite.m33827a(item.m34992b(), cstInvokeDynamic.m33807q(), item.m34993a());
                cstInvokeDynamic.m33812a(directClassFile.m34697p());
                cstInvokeDynamic.m33813a(a3);
                for (CstCallSiteRef cstCallSiteRef : cstInvokeDynamic.m33805s()) {
                    b.m34323a(cstCallSiteRef);
                }
            }
        }
        return classDefItem;
    }

    /* renamed from: a */
    public static void m34586a(DirectClassFile directClassFile, ClassDefItem classDefItem, DexFile dexFile) {
        CstType p = directClassFile.m34697p();
        FieldList f = directClassFile.m34706f();
        int size = f.size();
        for (int i = 0; i < size; i++) {
            Field field = f.get(i);
            try {
                CstFieldRef cstFieldRef = new CstFieldRef(p, field.mo34643c());
                int a = field.mo34645a();
                if (AccessFlags.m34052h(a)) {
                    TypedConstant f2 = field.mo34647f();
                    EncodedField encodedField = new EncodedField(cstFieldRef, a);
                    if (f2 != null) {
                        f2 = m34582a(f2, cstFieldRef.getType());
                    }
                    classDefItem.m34301a(encodedField, f2);
                } else {
                    classDefItem.m34302a(new EncodedField(cstFieldRef, a));
                }
                Annotations a2 = AttributeTranslator.m34595a(field.getAttributes());
                if (a2.size() != 0) {
                    classDefItem.m34298a(cstFieldRef, a2, dexFile);
                }
                dexFile.m34234f().m34203b(cstFieldRef);
            } catch (RuntimeException e) {
                throw ExceptionWithContext.m35147a(e, "...while processing " + field.getName().mo33264c() + " " + field.mo34642d().mo33264c());
            }
        }
    }

    /* renamed from: a */
    public static TypedConstant m34582a(TypedConstant typedConstant, Type type) {
        if (typedConstant.getType().equals(type)) {
            return typedConstant;
        }
        int d = type.mo33709d();
        if (d == 1) {
            return CstBoolean.m33832a(((CstInteger) typedConstant).m33816r());
        }
        if (d == 2) {
            return CstByte.m33828a(((CstInteger) typedConstant).m33816r());
        }
        if (d == 3) {
            return CstChar.m33822a(((CstInteger) typedConstant).m33816r());
        }
        if (d == 8) {
            return CstShort.m33779a(((CstInteger) typedConstant).m33816r());
        }
        throw new UnsupportedOperationException("can't coerce " + typedConstant + " to " + type);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb A[Catch: RuntimeException -> 0x0165, TryCatch #0 {RuntimeException -> 0x0165, blocks: (B:5:0x001f, B:7:0x0043, B:15:0x0055, B:19:0x005d, B:21:0x009c, B:23:0x00a4, B:25:0x00ae, B:28:0x00b7, B:30:0x00bb, B:32:0x00c2, B:35:0x00ce), top: B:71:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0109 A[Catch: RuntimeException -> 0x0163, TryCatch #1 {RuntimeException -> 0x0163, blocks: (B:37:0x00ea, B:41:0x0103, B:43:0x0109, B:45:0x010f, B:47:0x0113, B:48:0x0117, B:50:0x0128, B:55:0x0133, B:56:0x0137, B:57:0x013a, B:59:0x0144, B:60:0x0147, B:62:0x0151, B:63:0x0154), top: B:73:0x00ea }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0113 A[Catch: RuntimeException -> 0x0163, TryCatch #1 {RuntimeException -> 0x0163, blocks: (B:37:0x00ea, B:41:0x0103, B:43:0x0109, B:45:0x010f, B:47:0x0113, B:48:0x0117, B:50:0x0128, B:55:0x0133, B:56:0x0137, B:57:0x013a, B:59:0x0144, B:60:0x0147, B:62:0x0151, B:63:0x0154), top: B:73:0x00ea }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0128 A[Catch: RuntimeException -> 0x0163, TryCatch #1 {RuntimeException -> 0x0163, blocks: (B:37:0x00ea, B:41:0x0103, B:43:0x0109, B:45:0x010f, B:47:0x0113, B:48:0x0117, B:50:0x0128, B:55:0x0133, B:56:0x0137, B:57:0x013a, B:59:0x0144, B:60:0x0147, B:62:0x0151, B:63:0x0154), top: B:73:0x00ea }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0144 A[Catch: RuntimeException -> 0x0163, TryCatch #1 {RuntimeException -> 0x0163, blocks: (B:37:0x00ea, B:41:0x0103, B:43:0x0109, B:45:0x010f, B:47:0x0113, B:48:0x0117, B:50:0x0128, B:55:0x0133, B:56:0x0137, B:57:0x013a, B:59:0x0144, B:60:0x0147, B:62:0x0151, B:63:0x0154), top: B:73:0x00ea }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0151 A[Catch: RuntimeException -> 0x0163, TryCatch #1 {RuntimeException -> 0x0163, blocks: (B:37:0x00ea, B:41:0x0103, B:43:0x0109, B:45:0x010f, B:47:0x0113, B:48:0x0117, B:50:0x0128, B:55:0x0133, B:56:0x0137, B:57:0x013a, B:59:0x0144, B:60:0x0147, B:62:0x0151, B:63:0x0154), top: B:73:0x00ea }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m34585a(com.android.p331dx.command.dexer.DxContext r28, com.android.p331dx.p332cf.direct.DirectClassFile r29, com.android.p331dx.dex.p333cf.CfOptions r30, com.android.p331dx.dex.DexOptions r31, com.android.p331dx.dex.file.ClassDefItem r32, com.android.p331dx.dex.file.DexFile r33) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.p331dx.dex.p333cf.CfTranslator.m34585a(com.android.dx.command.dexer.DxContext, com.android.dx.cf.direct.DirectClassFile, com.android.dx.dex.cf.CfOptions, com.android.dx.dex.DexOptions, com.android.dx.dex.file.ClassDefItem, com.android.dx.dex.file.DexFile):void");
    }

    /* renamed from: a */
    public static void m34583a(DxContext dxContext, CfOptions cfOptions, DexOptions dexOptions, RopMethod ropMethod, RopMethod ropMethod2, LocalVariableInfo localVariableInfo, int i, int i2) {
        DalvCode a = RopTranslator.m34397a(ropMethod, cfOptions.f9593a, localVariableInfo, i, dexOptions);
        DalvCode a2 = RopTranslator.m34397a(ropMethod2, cfOptions.f9593a, localVariableInfo, i, dexOptions);
        DalvCode.AssignIndicesCallback assignIndicesCallback = new DalvCode.AssignIndicesCallback() { // from class: com.android.dx.dex.cf.CfTranslator.1
            @Override // com.android.p331dx.dex.code.DalvCode.AssignIndicesCallback
            /* renamed from: a */
            public int mo34278a(Constant constant) {
                return 0;
            }
        };
        a.m34549a(assignIndicesCallback);
        a2.m34549a(assignIndicesCallback);
        dxContext.f9488a.m34579a(a2, a);
        dxContext.f9488a.m34580a(i2);
    }
}
