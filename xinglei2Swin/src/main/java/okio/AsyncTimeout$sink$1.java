package okio;

import com.slzhibo.library.utils.LogConstants;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"okio/AsyncTimeout$sink$1", "Lokio/Sink;", "close", "", "flush", "timeout", "Lokio/AsyncTimeout;", "toString", "", "write", "source", "Lokio/Buffer;", "byteCount", "", "okio"}, k = 1, mv = {1, 1, 16})
public final class AsyncTimeout$sink$1 implements Sink {
    final /* synthetic */ Sink $sink;
    final /* synthetic */ AsyncTimeout this$0;

    public void close() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 2, insn: 0x0020: IF  (r2 ?[int, OBJECT, ARRAY, boolean, byte, short, char]) != (0 ?[int, OBJECT, ARRAY, boolean, byte, short, char])  -> B:13:0x0023, block:B:11:0x0020, method: okio.AsyncTimeout$sink$1.close():void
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
        r1 = r3.$sink;	 Catch:{ IOException -> 0x001b, all -> 0x0019 }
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
        throw new UnsupportedOperationException("Method not decompiled: okio.AsyncTimeout$sink$1.close():void");
    }

    public void flush() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 2, insn: 0x0020: IF  (r2 ?[int, OBJECT, ARRAY, boolean, byte, short, char]) != (0 ?[int, OBJECT, ARRAY, boolean, byte, short, char])  -> B:13:0x0023, block:B:11:0x0020, method: okio.AsyncTimeout$sink$1.flush():void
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
        r1 = r3.$sink;	 Catch:{ IOException -> 0x001b, all -> 0x0019 }
        r1.flush();	 Catch:{ IOException -> 0x001b, all -> 0x0019 }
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
        throw new UnsupportedOperationException("Method not decompiled: okio.AsyncTimeout$sink$1.flush():void");
    }

    AsyncTimeout$sink$1(AsyncTimeout asyncTimeout, Sink sink) {
        this.this$0 = asyncTimeout;
        this.$sink = sink;
    }

    public void write(@NotNull Buffer buffer, long j) {
        AsyncTimeout asyncTimeout;
        Intrinsics.checkParameterIsNotNull(buffer, LogConstants.ENTER_SOURCE);
        -Util.checkOffsetAndCount(buffer.size(), 0, j);
        while (true) {
            long j2 = 0;
            if (j > 0) {
                Unit unit;
                Segment segment = buffer.head;
                if (segment == null) {
                    Intrinsics.throwNpe();
                }
                while (true) {
                    unit = (long) 65536;
                    if (j2 >= unit) {
                        break;
                    }
                    j2 += (long) (segment.limit - segment.pos);
                    unit = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                    if (unit >= 0) {
                        break;
                    }
                    segment = segment.next;
                    if (segment == null) {
                        Intrinsics.throwNpe();
                    }
                }
                j2 = j;
                asyncTimeout = this.this$0;
                asyncTimeout.enter();
                try {
                    this.$sink.write(buffer, j2);
                    unit = Unit.INSTANCE;
                    if (unit == null) {
                        j -= j2;
                    } else {
                        throw asyncTimeout.access$newTimeoutException(null);
                    }
                } catch (IOException e) {
                    buffer = e;
                    break;
                } finally {
                    j = asyncTimeout.exit();
                }
            } else {
                return;
            }
        }
        if (j != null) {
            buffer = asyncTimeout.access$newTimeoutException(buffer);
        }
        throw buffer;
    }

    @NotNull
    public AsyncTimeout timeout() {
        return this.this$0;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AsyncTimeout.sink(");
        stringBuilder.append(this.$sink);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}
