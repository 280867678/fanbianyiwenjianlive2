package okio;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"okio/AsyncTimeout$source$1", "Lokio/Source;", "close", "", "read", "", "sink", "Lokio/Buffer;", "byteCount", "timeout", "Lokio/AsyncTimeout;", "toString", "", "okio"}, k = 1, mv = {1, 1, 16})
public final class AsyncTimeout$source$1 implements Source {
    final /* synthetic */ Source $source;
    final /* synthetic */ AsyncTimeout this$0;

    public void close() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 2, insn: 0x0020: IF  (r2 ?[int, OBJECT, ARRAY, boolean, byte, short, char]) != (0 ?[int, OBJECT, ARRAY, boolean, byte, short, char])  -> B:13:0x0023, block:B:11:0x0020, method: okio.AsyncTimeout$source$1.close():void
	at jadx.core.dex.visitors.ssa.SSATransform.renameVar(SSATransform.java:168)
	at jadx.core.dex.visitors.ssa.SSATransform.renameVar(SSATransform.java:197)
	at jadx.core.dex.visitors.ssa.SSATransform.renameVar(SSATransform.java:197)
	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:132)
	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:52)
	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:42)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r0 = r3.this$0;
        r0.enter();
        r1 = r3.$source;	 Catch:{ IOException -> 0x001b, all -> 0x0019 }
        r1.close();	 Catch:{ IOException -> 0x001b, all -> 0x0019 }
        r1 = kotlin.Unit.INSTANCE;	 Catch:{ IOException -> 0x001b, all -> 0x0019 }
        r1 = r0.exit();
        if (r1 != 0) goto L_0x0013;
    L_0x0012:
        return;
    L_0x0013:
        r1 = 0;
        r0 = r0.access$newTimeoutException(r1);
        throw r0;
    L_0x0019:
        r1 = move-exception;
        goto L_0x0028;
    L_0x001b:
        r1 = move-exception;
        r2 = r0.exit();
        if (r2 != 0) goto L_0x0023;	 Catch:{ IOException -> 0x001b, all -> 0x0019 }
    L_0x0022:
        goto L_0x0027;	 Catch:{ IOException -> 0x001b, all -> 0x0019 }
    L_0x0023:
        r1 = r0.access$newTimeoutException(r1);	 Catch:{ IOException -> 0x001b, all -> 0x0019 }
    L_0x0027:
        throw r1;	 Catch:{ IOException -> 0x001b, all -> 0x0019 }
    L_0x0028:
        r0 = r0.exit();
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.AsyncTimeout$source$1.close():void");
    }

    public long read(@org.jetbrains.annotations.NotNull okio.Buffer r3, long r4) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 5, insn: 0x0014: IF  (r5 ?[int, OBJECT, ARRAY, boolean, byte, short, char]) != (0 ?[int, OBJECT, ARRAY, boolean, byte, short, char])  -> B:5:0x0017, block:B:3:0x0014, method: okio.AsyncTimeout$source$1.read(okio.Buffer, long):long
	at jadx.core.dex.visitors.ssa.SSATransform.renameVar(SSATransform.java:168)
	at jadx.core.dex.visitors.ssa.SSATransform.renameVar(SSATransform.java:197)
	at jadx.core.dex.visitors.ssa.SSATransform.renameVar(SSATransform.java:197)
	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:132)
	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:52)
	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:42)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = "sink";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0);
        r0 = r2.this$0;
        r0.enter();
        r1 = r2.$source;	 Catch:{ IOException -> 0x001f, all -> 0x001d }
        r3 = r1.read(r3, r4);	 Catch:{ IOException -> 0x001f, all -> 0x001d }
        r5 = r0.exit();
        if (r5 != 0) goto L_0x0017;
    L_0x0016:
        return r3;
    L_0x0017:
        r3 = 0;
        r3 = r0.access$newTimeoutException(r3);
        throw r3;
    L_0x001d:
        r3 = move-exception;
        goto L_0x002c;
    L_0x001f:
        r3 = move-exception;
        r4 = r0.exit();
        if (r4 != 0) goto L_0x0027;	 Catch:{ IOException -> 0x001f, all -> 0x001d }
    L_0x0026:
        goto L_0x002b;	 Catch:{ IOException -> 0x001f, all -> 0x001d }
    L_0x0027:
        r3 = r0.access$newTimeoutException(r3);	 Catch:{ IOException -> 0x001f, all -> 0x001d }
    L_0x002b:
        throw r3;	 Catch:{ IOException -> 0x001f, all -> 0x001d }
    L_0x002c:
        r4 = r0.exit();
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.AsyncTimeout$source$1.read(okio.Buffer, long):long");
    }

    AsyncTimeout$source$1(AsyncTimeout asyncTimeout, Source source) {
        this.this$0 = asyncTimeout;
        this.$source = source;
    }

    @NotNull
    public AsyncTimeout timeout() {
        return this.this$0;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AsyncTimeout.source(");
        stringBuilder.append(this.$source);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}
