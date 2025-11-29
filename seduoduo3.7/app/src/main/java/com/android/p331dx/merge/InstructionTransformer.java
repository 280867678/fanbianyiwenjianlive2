package com.android.p331dx.merge;

import com.android.p331dx.p334io.CodeReader;

/* renamed from: com.android.dx.merge.InstructionTransformer */
/* loaded from: classes.dex */
public final class InstructionTransformer {

    /* renamed from: a */
    public final CodeReader f10459a = new CodeReader();

    /* renamed from: com.android.dx.merge.InstructionTransformer$CallSiteVisitor */
    /* loaded from: classes.dex */
    private class CallSiteVisitor implements CodeReader.Visitor {
        public CallSiteVisitor() {
        }
    }

    /* renamed from: com.android.dx.merge.InstructionTransformer$FieldVisitor */
    /* loaded from: classes.dex */
    private class FieldVisitor implements CodeReader.Visitor {
        public FieldVisitor() {
        }
    }

    /* renamed from: com.android.dx.merge.InstructionTransformer$GenericVisitor */
    /* loaded from: classes.dex */
    private class GenericVisitor implements CodeReader.Visitor {
        public GenericVisitor() {
        }
    }

    /* renamed from: com.android.dx.merge.InstructionTransformer$MethodAndProtoVisitor */
    /* loaded from: classes.dex */
    private class MethodAndProtoVisitor implements CodeReader.Visitor {
        public MethodAndProtoVisitor() {
        }
    }

    /* renamed from: com.android.dx.merge.InstructionTransformer$MethodVisitor */
    /* loaded from: classes.dex */
    private class MethodVisitor implements CodeReader.Visitor {
        public MethodVisitor() {
        }
    }

    /* renamed from: com.android.dx.merge.InstructionTransformer$StringVisitor */
    /* loaded from: classes.dex */
    private class StringVisitor implements CodeReader.Visitor {
        public StringVisitor() {
        }
    }

    /* renamed from: com.android.dx.merge.InstructionTransformer$TypeVisitor */
    /* loaded from: classes.dex */
    private class TypeVisitor implements CodeReader.Visitor {
        public TypeVisitor() {
        }
    }

    public InstructionTransformer() {
        this.f10459a.m34093a(new GenericVisitor());
        this.f10459a.m34088f(new StringVisitor());
        this.f10459a.m34087g(new TypeVisitor());
        this.f10459a.m34091c(new FieldVisitor());
        this.f10459a.m34089e(new MethodVisitor());
        this.f10459a.m34090d(new MethodAndProtoVisitor());
        this.f10459a.m34092b(new CallSiteVisitor());
    }
}
