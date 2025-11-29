package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.RopMethod;
import com.android.p331dx.rop.code.TranslationAdvice;
import com.android.p331dx.ssa.back.LivenessAnalyzer;
import com.android.p331dx.ssa.back.SsaToRop;
import java.util.EnumSet;

/* renamed from: com.android.dx.ssa.Optimizer */
/* loaded from: classes.dex */
public class Optimizer {

    /* renamed from: a */
    public static boolean f10992a = true;

    /* renamed from: b */
    public static TranslationAdvice f10993b;

    /* renamed from: com.android.dx.ssa.Optimizer$OptionalStep */
    /* loaded from: classes.dex */
    public enum OptionalStep {
        MOVE_PARAM_COMBINER,
        SCCP,
        LITERAL_UPGRADE,
        CONST_COLLECTOR,
        ESCAPE_ANALYSIS
    }

    /* renamed from: a */
    public static TranslationAdvice m33629a() {
        return f10993b;
    }

    /* renamed from: b */
    public static boolean m33624b() {
        return f10992a;
    }

    /* renamed from: c */
    public static SsaMethod m33621c(RopMethod ropMethod, int i, boolean z, boolean z2, TranslationAdvice translationAdvice) {
        f10992a = z2;
        f10993b = translationAdvice;
        return SsaConverter.m33538c(ropMethod, i, z);
    }

    /* renamed from: d */
    public static SsaMethod m33620d(RopMethod ropMethod, int i, boolean z, boolean z2, TranslationAdvice translationAdvice) {
        f10992a = z2;
        f10993b = translationAdvice;
        return SsaConverter.m33546a(ropMethod, i, z);
    }

    /* renamed from: e */
    public static RopMethod m33619e(RopMethod ropMethod, int i, boolean z, boolean z2, TranslationAdvice translationAdvice) {
        return m33622b(ropMethod, i, z, z2, translationAdvice, EnumSet.allOf(OptionalStep.class));
    }

    /* renamed from: a */
    public static RopMethod m33628a(RopMethod ropMethod, int i, boolean z, EnumSet<OptionalStep> enumSet) {
        SsaMethod a = SsaConverter.m33546a(ropMethod, i, z);
        EnumSet<OptionalStep> clone = enumSet.clone();
        clone.remove(OptionalStep.CONST_COLLECTOR);
        m33625a(a, clone);
        return SsaToRop.m33386a(a, true);
    }

    /* renamed from: b */
    public static RopMethod m33622b(RopMethod ropMethod, int i, boolean z, boolean z2, TranslationAdvice translationAdvice, EnumSet<OptionalStep> enumSet) {
        f10992a = z2;
        f10993b = translationAdvice;
        SsaMethod a = SsaConverter.m33546a(ropMethod, i, z);
        m33625a(a, enumSet);
        RopMethod a2 = SsaToRop.m33386a(a, false);
        return a2.m33909b().m34033x() > f10993b.mo33846a() ? m33628a(ropMethod, i, z, enumSet) : a2;
    }

    /* renamed from: a */
    public static void m33625a(SsaMethod ssaMethod, EnumSet<OptionalStep> enumSet) {
        boolean z;
        if (enumSet.contains(OptionalStep.MOVE_PARAM_COMBINER)) {
            MoveParamCombiner.m33633a(ssaMethod);
        }
        if (enumSet.contains(OptionalStep.SCCP)) {
            SCCP.m33597a(ssaMethod);
            DeadCodeRemover.m33693a(ssaMethod);
            z = false;
        } else {
            z = true;
        }
        if (enumSet.contains(OptionalStep.LITERAL_UPGRADE)) {
            LiteralOpUpgrader.m33648a(ssaMethod);
            DeadCodeRemover.m33693a(ssaMethod);
            z = false;
        }
        enumSet.remove(OptionalStep.ESCAPE_ANALYSIS);
        if (enumSet.contains(OptionalStep.ESCAPE_ANALYSIS)) {
            EscapeAnalysis.m33667a(ssaMethod);
            DeadCodeRemover.m33693a(ssaMethod);
            z = false;
        }
        if (enumSet.contains(OptionalStep.CONST_COLLECTOR)) {
            ConstCollector.m33700a(ssaMethod);
            DeadCodeRemover.m33693a(ssaMethod);
            z = false;
        }
        if (z) {
            DeadCodeRemover.m33693a(ssaMethod);
        }
        PhiTypeResolver.m33607a(ssaMethod);
    }

    /* renamed from: b */
    public static SsaMethod m33623b(RopMethod ropMethod, int i, boolean z, boolean z2, TranslationAdvice translationAdvice) {
        f10992a = z2;
        f10993b = translationAdvice;
        return SsaConverter.m33540b(ropMethod, i, z);
    }

    /* renamed from: a */
    public static SsaMethod m33627a(RopMethod ropMethod, int i, boolean z, boolean z2, TranslationAdvice translationAdvice) {
        f10992a = z2;
        f10993b = translationAdvice;
        SsaMethod a = SsaConverter.m33546a(ropMethod, i, z);
        DeadCodeRemover.m33693a(a);
        return a;
    }

    /* renamed from: a */
    public static SsaMethod m33626a(RopMethod ropMethod, int i, boolean z, boolean z2, TranslationAdvice translationAdvice, EnumSet<OptionalStep> enumSet) {
        f10992a = z2;
        f10993b = translationAdvice;
        SsaMethod a = SsaConverter.m33546a(ropMethod, i, z);
        m33625a(a, enumSet);
        LivenessAnalyzer.m33397a(a);
        return a;
    }
}
