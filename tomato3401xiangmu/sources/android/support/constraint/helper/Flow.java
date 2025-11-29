package android.support.constraint.helper;

import android.content.Context;
import android.support.constraint.VirtualLayout;
import android.util.AttributeSet;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* loaded from: classes5.dex */
public class Flow extends VirtualLayout {
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static final int HORIZONTAL = 0;
    public static final int HORIZONTAL_ALIGN_CENTER = 2;
    public static final int HORIZONTAL_ALIGN_END = 1;
    public static final int HORIZONTAL_ALIGN_START = 0;
    private static final String TAG = "Flow";
    public static final int VERTICAL = 1;
    public static final int VERTICAL_ALIGN_BASELINE = 3;
    public static final int VERTICAL_ALIGN_BOTTOM = 1;
    public static final int VERTICAL_ALIGN_CENTER = 2;
    public static final int VERTICAL_ALIGN_TOP = 0;
    public static final int WRAP_ALIGNED = 2;
    public static final int WRAP_CHAIN = 1;
    public static final int WRAP_NONE = 0;
    private android.support.constraint.solver.widgets.Flow mFlow;

    /*  JADX ERROR: Failed to decode insn: 0x0009: UNKNOWN(0x31E3), method: android.support.constraint.helper.Flow.loadParameters(android.support.constraint.ConstraintSet$Constraint, android.support.constraint.solver.widgets.HelperWidget, android.support.constraint.ConstraintLayout$LayoutParams, android.util.SparseArray<android.support.constraint.solver.widgets.ConstraintWidget>):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0009: UNKNOWN(0x31E3)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x000E: UNKNOWN(0x20E9), method: android.support.constraint.helper.Flow.loadParameters(android.support.constraint.ConstraintSet$Constraint, android.support.constraint.solver.widgets.HelperWidget, android.support.constraint.ConstraintLayout$LayoutParams, android.util.SparseArray<android.support.constraint.solver.widgets.ConstraintWidget>):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000E: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.support.constraint.ConstraintHelper
    public void loadParameters(android.support.constraint.ConstraintSet.Constraint r1, android.support.constraint.solver.widgets.HelperWidget r2, android.support.constraint.ConstraintLayout.LayoutParams r3, android.util.SparseArray<android.support.constraint.solver.widgets.ConstraintWidget> r4) {
        /*
            r0 = this;
            super.loadParameters(r1, r2, r3, r4)
            boolean r1 = r2 instanceof android.support.constraint.solver.widgets.Flow
            if (r1 == 0) goto L11
            // decode failed: Unknown instruction: '0x0009: UNKNOWN(0x31E3)'
            float r0 = r18 * r243
            if (r1 == r3) goto L11
            // decode failed: Unknown instruction: '0x000E: UNKNOWN(0x20E9)'
            long r0 = r18 >>> r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.helper.Flow.loadParameters(android.support.constraint.ConstraintSet$Constraint, android.support.constraint.solver.widgets.HelperWidget, android.support.constraint.ConstraintLayout$LayoutParams, android.util.SparseArray):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x10E5), method: android.support.constraint.helper.Flow.onMeasure(int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x40E9), method: android.support.constraint.helper.Flow.onMeasure(int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x40E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.support.constraint.ConstraintHelper, android.view.View
    @android.annotation.SuppressLint({"WrongCall"})
    protected void onMeasure(int r2, int r3) {
        /*
            r1 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x10E5)'
            float r1 = r1 * r0
            // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x40E9)'
            int r2 = r1 / 50
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.helper.Flow.onMeasure(int, int):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0012: UNKNOWN(0x55E9), method: android.support.constraint.helper.Flow.onMeasure(android.support.constraint.solver.widgets.VirtualLayout, int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0012: UNKNOWN(0x55E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0022: UNKNOWN(0x30E9), method: android.support.constraint.helper.Flow.onMeasure(android.support.constraint.solver.widgets.VirtualLayout, int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0022: UNKNOWN(0x30E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0025: UNKNOWN(0x0073), method: android.support.constraint.helper.Flow.onMeasure(android.support.constraint.solver.widgets.VirtualLayout, int, int):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0025: UNKNOWN(0x0073)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.support.constraint.VirtualLayout
    public void onMeasure(android.support.constraint.solver.widgets.VirtualLayout r3, int r4, int r5) {
        /*
            r2 = this;
            android.view.View.MeasureSpec.getMode(r4)
            r0 = move-result
            android.view.View.MeasureSpec.getSize(r4)
            r4 = move-result
            android.view.View.MeasureSpec.getMode(r5)
            r1 = move-result
            android.view.View.MeasureSpec.getSize(r5)
            r5 = move-result
            if (r3 == 0) goto L21
            // decode failed: Unknown instruction: '0x0012: UNKNOWN(0x55E9)'
            long r0 = (long) r0
            r4329 = r134
            r1034 = r4329
            float r0 = (float) r0
            r778 = r12521
            int r2 = android.support.constraint.R.attr.layout_goneMarginLeft
            goto L25
            r3 = 0
            // decode failed: Unknown instruction: '0x0022: UNKNOWN(0x30E9)'
            int r2 = android.support.constraint.R.attr.layout_constraintTag
            // decode failed: Unknown instruction: '0x0025: UNKNOWN(0x0073)'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.helper.Flow.onMeasure(android.support.constraint.solver.widgets.VirtualLayout, int, int):void");
    }

    /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x01E5), method: android.support.constraint.helper.Flow.resolveRtl(android.support.constraint.solver.widgets.ConstraintWidget, boolean):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x01E5)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x20E9), method: android.support.constraint.helper.Flow.resolveRtl(android.support.constraint.solver.widgets.ConstraintWidget, boolean):void
        jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x20E9)'
        	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
        	at jadx.core.ProcessClass.process(ProcessClass.java:67)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
        */
    @Override // android.support.constraint.ConstraintHelper
    public void resolveRtl(android.support.constraint.solver.widgets.ConstraintWidget r1, boolean r2) {
        /*
            r0 = this;
            // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x01E5)'
            float r1 = r1 * r0
            // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x20E9)'
            double r0 = (double) r0
            int r0 = r0.length
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.helper.Flow.resolveRtl(android.support.constraint.solver.widgets.ConstraintWidget, boolean):void");
    }

    public Flow(Context context) {
        super(context);
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
