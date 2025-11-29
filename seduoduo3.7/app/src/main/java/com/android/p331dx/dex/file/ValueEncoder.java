package com.android.p331dx.dex.file;

import com.android.dex.EncodedValueCodec;
import com.android.p331dx.rop.annotation.Annotation;
import com.android.p331dx.rop.annotation.NameValuePair;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstAnnotation;
import com.android.p331dx.rop.cst.CstArray;
import com.android.p331dx.rop.cst.CstBaseMethodRef;
import com.android.p331dx.rop.cst.CstBoolean;
import com.android.p331dx.rop.cst.CstByte;
import com.android.p331dx.rop.cst.CstChar;
import com.android.p331dx.rop.cst.CstDouble;
import com.android.p331dx.rop.cst.CstEnumRef;
import com.android.p331dx.rop.cst.CstFieldRef;
import com.android.p331dx.rop.cst.CstFloat;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.cst.CstKnownNull;
import com.android.p331dx.rop.cst.CstLiteralBits;
import com.android.p331dx.rop.cst.CstLong;
import com.android.p331dx.rop.cst.CstMethodHandle;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstProtoRef;
import com.android.p331dx.rop.cst.CstShort;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.util.Collection;

/* renamed from: com.android.dx.dex.file.ValueEncoder */
/* loaded from: classes.dex */
public final class ValueEncoder {

    /* renamed from: a */
    public final DexFile f10157a;

    /* renamed from: b */
    public final AnnotatedOutput f10158b;

    public ValueEncoder(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        if (dexFile == null) {
            throw new NullPointerException("file == null");
        } else if (annotatedOutput != null) {
            this.f10157a = dexFile;
            this.f10158b = annotatedOutput;
        } else {
            throw new NullPointerException("out == null");
        }
    }

    /* renamed from: b */
    public static int m34095b(Constant constant) {
        if (constant instanceof CstByte) {
            return 0;
        }
        if (constant instanceof CstShort) {
            return 2;
        }
        if (constant instanceof CstChar) {
            return 3;
        }
        if (constant instanceof CstInteger) {
            return 4;
        }
        if (constant instanceof CstLong) {
            return 6;
        }
        if (constant instanceof CstFloat) {
            return 16;
        }
        if (constant instanceof CstDouble) {
            return 17;
        }
        if (constant instanceof CstProtoRef) {
            return 21;
        }
        if (constant instanceof CstMethodHandle) {
            return 22;
        }
        if (constant instanceof CstString) {
            return 23;
        }
        if (constant instanceof CstType) {
            return 24;
        }
        if (constant instanceof CstFieldRef) {
            return 25;
        }
        if (constant instanceof CstMethodRef) {
            return 26;
        }
        if (constant instanceof CstEnumRef) {
            return 27;
        }
        if (constant instanceof CstArray) {
            return 28;
        }
        if (constant instanceof CstAnnotation) {
            return 29;
        }
        if (constant instanceof CstKnownNull) {
            return 30;
        }
        if (constant instanceof CstBoolean) {
            return 31;
        }
        throw new RuntimeException("Shouldn't happen");
    }

    /* renamed from: a */
    public void m34096a(CstArray cstArray, boolean z) {
        boolean z2 = z && this.f10158b.mo33334e();
        CstArray.List i = cstArray.m33841i();
        int size = i.size();
        if (z2) {
            AnnotatedOutput annotatedOutput = this.f10158b;
            annotatedOutput.mo33339a("  size: " + Hex.m33305h(size));
        }
        this.f10158b.mo33267b(size);
        for (int i2 = 0; i2 < size; i2++) {
            Constant constant = i.get(i2);
            if (z2) {
                AnnotatedOutput annotatedOutput2 = this.f10158b;
                annotatedOutput2.mo33339a("  [" + Integer.toHexString(i2) + "] " + m34097a(constant));
            }
            m34094c(constant);
        }
        if (z2) {
            this.f10158b.mo33335d();
        }
    }

    /* renamed from: c */
    public void m34094c(Constant constant) {
        int b = m34095b(constant);
        if (!(b == 0 || b == 6 || b == 2)) {
            if (b == 3) {
                EncodedValueCodec.m35168c(this.f10158b, b, ((CstLiteralBits) constant).mo33799q());
                return;
            } else if (b != 4) {
                if (b == 16) {
                    EncodedValueCodec.m35170a(this.f10158b, b, ((CstFloat) constant).mo33799q() << 32);
                    return;
                } else if (b != 17) {
                    switch (b) {
                        case 21:
                            EncodedValueCodec.m35168c(this.f10158b, b, this.f10157a.m34227m().m34154a(((CstProtoRef) constant).m33780i()));
                            return;
                        case 22:
                            EncodedValueCodec.m35168c(this.f10158b, b, this.f10157a.m34229k().m34183a((CstMethodHandle) constant));
                            return;
                        case 23:
                            EncodedValueCodec.m35168c(this.f10158b, b, this.f10157a.m34224p().m34128a((CstString) constant));
                            return;
                        case 24:
                            EncodedValueCodec.m35168c(this.f10158b, b, this.f10157a.m34223q().m34122a((CstType) constant));
                            return;
                        case 25:
                            EncodedValueCodec.m35168c(this.f10158b, b, this.f10157a.m34234f().m34204a((CstFieldRef) constant));
                            return;
                        case 26:
                            EncodedValueCodec.m35168c(this.f10158b, b, this.f10157a.m34228l().m34177a((CstBaseMethodRef) ((CstMethodRef) constant)));
                            return;
                        case 27:
                            EncodedValueCodec.m35168c(this.f10158b, b, this.f10157a.m34234f().m34204a(((CstEnumRef) constant).m33820k()));
                            return;
                        case 28:
                            this.f10158b.writeByte(b);
                            m34096a((CstArray) constant, false);
                            return;
                        case 29:
                            this.f10158b.writeByte(b);
                            m34098a(((CstAnnotation) constant).m33842i(), false);
                            return;
                        case 30:
                            this.f10158b.writeByte(b);
                            return;
                        case 31:
                            this.f10158b.writeByte((((CstBoolean) constant).mo33800p() << 5) | b);
                            return;
                        default:
                            throw new RuntimeException("Shouldn't happen");
                    }
                } else {
                    EncodedValueCodec.m35170a(this.f10158b, b, ((CstDouble) constant).mo33799q());
                    return;
                }
            }
        }
        EncodedValueCodec.m35169b(this.f10158b, b, ((CstLiteralBits) constant).mo33799q());
    }

    /* renamed from: a */
    public void m34098a(Annotation annotation, boolean z) {
        boolean z2 = z && this.f10158b.mo33334e();
        StringIdsSection p = this.f10157a.m34224p();
        TypeIdsSection q = this.f10157a.m34223q();
        CstType type = annotation.getType();
        int a = q.m34122a(type);
        if (z2) {
            AnnotatedOutput annotatedOutput = this.f10158b;
            annotatedOutput.mo33339a("  type_idx: " + Hex.m33305h(a) + " // " + type.mo33264c());
        }
        this.f10158b.mo33267b(q.m34122a(annotation.getType()));
        Collection<NameValuePair> q2 = annotation.m34073q();
        int size = q2.size();
        if (z2) {
            AnnotatedOutput annotatedOutput2 = this.f10158b;
            annotatedOutput2.mo33339a("  size: " + Hex.m33305h(size));
        }
        this.f10158b.mo33267b(size);
        int i = 0;
        for (NameValuePair nameValuePair : q2) {
            CstString a2 = nameValuePair.m34063a();
            int a3 = p.m34128a(a2);
            Constant c = nameValuePair.m34061c();
            if (z2) {
                AnnotatedOutput annotatedOutput3 = this.f10158b;
                annotatedOutput3.mo33342a(0, "  elements[" + i + "]:");
                i++;
                AnnotatedOutput annotatedOutput4 = this.f10158b;
                annotatedOutput4.mo33339a("    name_idx: " + Hex.m33305h(a3) + " // " + a2.mo33264c());
            }
            this.f10158b.mo33267b(a3);
            if (z2) {
                AnnotatedOutput annotatedOutput5 = this.f10158b;
                annotatedOutput5.mo33339a("    value: " + m34097a(c));
            }
            m34094c(c);
        }
        if (z2) {
            this.f10158b.mo33335d();
        }
    }

    /* renamed from: a */
    public static String m34097a(Constant constant) {
        if (m34095b(constant) == 30) {
            return "null";
        }
        return constant.mo33763h() + ' ' + constant.mo33264c();
    }

    /* renamed from: a */
    public static void m34100a(DexFile dexFile, Annotation annotation) {
        TypeIdsSection q = dexFile.m34223q();
        StringIdsSection p = dexFile.m34224p();
        q.m34120b(annotation.getType());
        for (NameValuePair nameValuePair : annotation.m34073q()) {
            p.m34127b(nameValuePair.m34063a());
            m34099a(dexFile, nameValuePair.m34061c());
        }
    }

    /* renamed from: a */
    public static void m34099a(DexFile dexFile, Constant constant) {
        if (constant instanceof CstAnnotation) {
            m34100a(dexFile, ((CstAnnotation) constant).m33842i());
        } else if (constant instanceof CstArray) {
            CstArray.List i = ((CstArray) constant).m33841i();
            int size = i.size();
            for (int i2 = 0; i2 < size; i2++) {
                m34099a(dexFile, i.get(i2));
            }
        } else {
            dexFile.m34239b(constant);
        }
    }
}
