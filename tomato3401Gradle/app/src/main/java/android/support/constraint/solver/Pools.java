package android.support.constraint.solver;

/*  JADX ERROR: NullPointerException in pass: ExtractFieldInit
    java.lang.NullPointerException
    	at jadx.core.utils.BlockUtils.isAllBlocksEmpty(BlockUtils.java:956)
    	at jadx.core.dex.visitors.ExtractFieldInit.getConstructorsList(ExtractFieldInit.java:367)
    	at jadx.core.dex.visitors.ExtractFieldInit.moveCommonFieldsInit(ExtractFieldInit.java:119)
    	at jadx.core.dex.visitors.ExtractFieldInit.visit(ExtractFieldInit.java:49)
    	at jadx.core.dex.visitors.ExtractFieldInit.visit(ExtractFieldInit.java:46)
    */
/* loaded from: classes5.dex */
final class Pools {
    private static final boolean DEBUG = false;

    /* loaded from: classes5.dex */
    interface Pool<T> {
        T acquire();

        boolean release(T t);

        void releaseAll(T[] tArr, int i);
    }

    /*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:92)
        	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:83)
        */
    /* loaded from: classes5.dex */
    static class SimplePool<T> implements Pool<T> {
        private final Object[] mPool;
        private int mPoolSize;

        /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x12E8), method: android.support.constraint.solver.Pools.SimplePool.<init>(int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x12E8)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        SimplePool(int r2) {
            /*
                r1 = this;
                r1.<init>()
                if (r2 <= 0) goto La
                java.lang.Object[] r2 = new java.lang.Object[r2]
                // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x12E8)'
                r0 = r14
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "The max pool size must be > 0"
                r2.<init>(r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.solver.Pools.SimplePool.<init>(int):void");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x32E3), method: android.support.constraint.solver.Pools.SimplePool.isInPool(T):boolean
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x32E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0006: UNKNOWN(0x32E5), method: android.support.constraint.solver.Pools.SimplePool.isInPool(T):boolean
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0006: UNKNOWN(0x32E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        private boolean isInPool(T r4) {
            /*
                r3 = this;
                r0 = 0
                r1 = 0
                // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x32E3)'
                r0 = move-result
                if (r1 >= r2) goto L11
                // decode failed: Unknown instruction: '0x0006: UNKNOWN(0x32E5)'
                r0 = r582
                r1 = r16947
                r0 = r0
                r4 = 1
                return r4
                int r1 = r1 + 1
                goto L2
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.solver.Pools.SimplePool.isInPool(java.lang.Object):boolean");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x50E3), method: android.support.constraint.solver.Pools.SimplePool.acquire():T
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x50E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0007: UNKNOWN(0x53E5), method: android.support.constraint.solver.Pools.SimplePool.acquire():T
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0007: UNKNOWN(0x53E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000F: UNKNOWN(0x50E6), method: android.support.constraint.solver.Pools.SimplePool.acquire():T
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000F: UNKNOWN(0x50E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        @Override // android.support.constraint.solver.Pools.Pool
        public T acquire() {
            /*
                r5 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x50E3)'
                r0 = move-result
                r1 = 0
                if (r0 <= 0) goto L12
                int r2 = r0 + (-1)
                // decode failed: Unknown instruction: '0x0007: UNKNOWN(0x53E5)'
                r0 = r1094
                r333 = r515
                int r0 = r0 + (-1)
                // decode failed: Unknown instruction: '0x000F: UNKNOWN(0x50E6)'
                r0 = move-result
                return r4
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.solver.Pools.SimplePool.acquire():java.lang.Object");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0000: UNKNOWN(0x30E3), method: android.support.constraint.solver.Pools.SimplePool.release(T):boolean
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0000: UNKNOWN(0x30E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0002: UNKNOWN(0x31E5), method: android.support.constraint.solver.Pools.SimplePool.release(T):boolean
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0002: UNKNOWN(0x31E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000B: UNKNOWN(0x30E6), method: android.support.constraint.solver.Pools.SimplePool.release(T):boolean
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000B: UNKNOWN(0x30E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        @Override // android.support.constraint.solver.Pools.Pool
        public boolean release(T r4) {
            /*
                r3 = this;
                // decode failed: Unknown instruction: '0x0000: UNKNOWN(0x30E3)'
                r0 = move-result
                // decode failed: Unknown instruction: '0x0002: UNKNOWN(0x31E5)'
                r0 = r4641
                if (r0 >= r2) goto Le
                r1[r0] = r4
                r4 = 1
                int r0 = r0 + r4
                // decode failed: Unknown instruction: '0x000B: UNKNOWN(0x30E6)'
                r0 = move-result
                return r4
                r4 = 0
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.solver.Pools.SimplePool.release(java.lang.Object):boolean");
        }

        /*  JADX ERROR: Failed to decode insn: 0x0009: UNKNOWN(0x52E3), method: android.support.constraint.solver.Pools.SimplePool.releaseAll(T[], int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0009: UNKNOWN(0x52E3)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x000B: UNKNOWN(0x53E5), method: android.support.constraint.solver.Pools.SimplePool.releaseAll(T[], int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x000B: UNKNOWN(0x53E5)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        /*  JADX ERROR: Failed to decode insn: 0x0014: UNKNOWN(0x52E6), method: android.support.constraint.solver.Pools.SimplePool.releaseAll(T[], int):void
            jadx.core.utils.exceptions.DecodeException: Unknown instruction: '0x0014: UNKNOWN(0x52E6)'
            	at jadx.core.dex.instructions.InsnDecoder.decode(InsnDecoder.java:494)
            	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:85)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:45)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:144)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:401)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:407)
            	at jadx.core.ProcessClass.process(ProcessClass.java:67)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:111)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:381)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:307)
            */
        @Override // android.support.constraint.solver.Pools.Pool
        public void releaseAll(T[] r6, int r7) {
            /*
                r5 = this;
                int r0 = r6.length
                if (r7 <= r0) goto L4
                int r7 = r6.length
                r0 = 0
                if (r0 >= r7) goto L19
                r1 = r6[r0]
                // decode failed: Unknown instruction: '0x0009: UNKNOWN(0x52E3)'
                r0 = move-result
                // decode failed: Unknown instruction: '0x000B: UNKNOWN(0x53E5)'
                r0 = r13345
                if (r2 >= r4) goto L16
                r3[r2] = r1
                int r2 = r2 + 1
                // decode failed: Unknown instruction: '0x0014: UNKNOWN(0x52E6)'
                r0 = move-result
                int r0 = r0 + 1
                goto L5
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.solver.Pools.SimplePool.releaseAll(java.lang.Object[], int):void");
        }
    }

    private Pools() {
    }
}
