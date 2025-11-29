package okio;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"okio/Pipe$sink$1", "Lokio/Sink;", "timeout", "Lokio/Timeout;", "close", "", "flush", "write", "source", "Lokio/Buffer;", "byteCount", "", "okio"}, k = 1, mv = {1, 1, 16})
public final class Pipe$sink$1 implements Sink {
    final /* synthetic */ Pipe this$0;
    private final Timeout timeout = new Timeout();

    public void flush() {
        /* JADX: method processing error */
/*
Error: java.util.NoSuchElementException
	at java.util.HashMap$HashIterator.nextNode(HashMap.java:1444)
	at java.util.HashMap$KeyIterator.next(HashMap.java:1466)
	at jadx.core.dex.visitors.blocksmaker.BlockFinallyExtract.applyRemove(BlockFinallyExtract.java:537)
	at jadx.core.dex.visitors.blocksmaker.BlockFinallyExtract.extractFinally(BlockFinallyExtract.java:176)
	at jadx.core.dex.visitors.blocksmaker.BlockFinallyExtract.processExceptionHandler(BlockFinallyExtract.java:81)
	at jadx.core.dex.visitors.blocksmaker.BlockFinallyExtract.visit(BlockFinallyExtract.java:52)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r11 = this;
        r0 = r11.this$0;
        r0 = r0.getBuffer$okio();
        monitor-enter(r0);
        r1 = r11.this$0;
        r1 = r1.getSinkClosed$okio();
        r1 = r1 ^ 1;
        if (r1 == 0) goto L_0x00d7;
    L_0x0011:
        r1 = r11.this$0;
        r1 = r1.getFoldedSink$okio();
        if (r1 == 0) goto L_0x001a;
    L_0x0019:
        goto L_0x003c;
    L_0x001a:
        r1 = r11.this$0;
        r1 = r1.getSourceClosed$okio();
        if (r1 == 0) goto L_0x003b;
    L_0x0022:
        r1 = r11.this$0;
        r1 = r1.getBuffer$okio();
        r1 = r1.size();
        r3 = 0;
        r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));
        if (r5 > 0) goto L_0x0033;
    L_0x0032:
        goto L_0x003b;
    L_0x0033:
        r1 = new java.io.IOException;
        r2 = "source is closed";
        r1.<init>(r2);
        throw r1;
    L_0x003b:
        r1 = 0;
    L_0x003c:
        r2 = kotlin.Unit.INSTANCE;
        monitor-exit(r0);
        if (r1 == 0) goto L_0x00d6;
    L_0x0041:
        r0 = r11.this$0;
        r2 = r1.timeout();
        r0 = r0.sink();
        r0 = r0.timeout();
        r3 = r2.timeoutNanos();
        r5 = okio.Timeout.Companion;
        r6 = r0.timeoutNanos();
        r8 = r2.timeoutNanos();
        r5 = r5.minTimeout(r6, r8);
        r7 = java.util.concurrent.TimeUnit.NANOSECONDS;
        r2.timeout(r5, r7);
        r5 = r2.hasDeadline();
        if (r5 == 0) goto L_0x00a7;
    L_0x006c:
        r5 = r2.deadlineNanoTime();
        r7 = r0.hasDeadline();
        if (r7 == 0) goto L_0x0085;
    L_0x0076:
        r7 = r2.deadlineNanoTime();
        r9 = r0.deadlineNanoTime();
        r7 = java.lang.Math.min(r7, r9);
        r2.deadlineNanoTime(r7);
    L_0x0085:
        r1.flush();	 Catch:{ all -> 0x0097 }
        r1 = java.util.concurrent.TimeUnit.NANOSECONDS;
        r2.timeout(r3, r1);
        r0 = r0.hasDeadline();
        if (r0 == 0) goto L_0x00d6;
    L_0x0093:
        r2.deadlineNanoTime(r5);
        goto L_0x00d6;
    L_0x0097:
        r1 = move-exception;
        r7 = java.util.concurrent.TimeUnit.NANOSECONDS;
        r2.timeout(r3, r7);
        r0 = r0.hasDeadline();
        if (r0 == 0) goto L_0x00a6;
    L_0x00a3:
        r2.deadlineNanoTime(r5);
    L_0x00a6:
        throw r1;
    L_0x00a7:
        r5 = r0.hasDeadline();
        if (r5 == 0) goto L_0x00b4;
    L_0x00ad:
        r5 = r0.deadlineNanoTime();
        r2.deadlineNanoTime(r5);
    L_0x00b4:
        r1.flush();	 Catch:{ all -> 0x00c6 }
        r1 = java.util.concurrent.TimeUnit.NANOSECONDS;
        r2.timeout(r3, r1);
        r0 = r0.hasDeadline();
        if (r0 == 0) goto L_0x00d6;
    L_0x00c2:
        r2.clearDeadline();
        goto L_0x00d6;
    L_0x00c6:
        r1 = move-exception;
        r5 = java.util.concurrent.TimeUnit.NANOSECONDS;
        r2.timeout(r3, r5);
        r0 = r0.hasDeadline();
        if (r0 == 0) goto L_0x00d5;
    L_0x00d2:
        r2.clearDeadline();
    L_0x00d5:
        throw r1;
    L_0x00d6:
        return;
    L_0x00d7:
        r1 = "closed";
        r2 = new java.lang.IllegalStateException;
        r1 = r1.toString();
        r2.<init>(r1);
        throw r2;
    L_0x00e3:
        r1 = move-exception;
        monitor-exit(r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Pipe$sink$1.flush():void");
    }

    public void write(@org.jetbrains.annotations.NotNull okio.Buffer r13, long r14) {
        /* JADX: method processing error */
/*
Error: java.util.NoSuchElementException
	at java.util.HashMap$HashIterator.nextNode(HashMap.java:1444)
	at java.util.HashMap$KeyIterator.next(HashMap.java:1466)
	at jadx.core.dex.visitors.blocksmaker.BlockFinallyExtract.applyRemove(BlockFinallyExtract.java:537)
	at jadx.core.dex.visitors.blocksmaker.BlockFinallyExtract.extractFinally(BlockFinallyExtract.java:176)
	at jadx.core.dex.visitors.blocksmaker.BlockFinallyExtract.processExceptionHandler(BlockFinallyExtract.java:81)
	at jadx.core.dex.visitors.blocksmaker.BlockFinallyExtract.visit(BlockFinallyExtract.java:52)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r12 = this;
        r0 = "source";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r13, r0);
        r0 = r12.this$0;
        r0 = r0.getBuffer$okio();
        monitor-enter(r0);
        r1 = r12.this$0;
        r1 = r1.getSinkClosed$okio();
        r1 = r1 ^ 1;
        if (r1 == 0) goto L_0x0114;
    L_0x0016:
        r1 = 0;
        r3 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1));
        if (r3 <= 0) goto L_0x0078;
    L_0x001c:
        r3 = r12.this$0;
        r3 = r3.getFoldedSink$okio();
        if (r3 == 0) goto L_0x0025;
    L_0x0024:
        goto L_0x0079;
    L_0x0025:
        r3 = r12.this$0;
        r3 = r3.getSourceClosed$okio();
        if (r3 != 0) goto L_0x0070;
    L_0x002d:
        r3 = r12.this$0;
        r3 = r3.getMaxBufferSize$okio();
        r5 = r12.this$0;
        r5 = r5.getBuffer$okio();
        r5 = r5.size();
        r3 = r3 - r5;
        r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1));
        if (r5 != 0) goto L_0x004e;
    L_0x0042:
        r1 = r12.timeout;
        r2 = r12.this$0;
        r2 = r2.getBuffer$okio();
        r1.waitUntilNotified(r2);
        goto L_0x0016;
    L_0x004e:
        r1 = java.lang.Math.min(r3, r14);
        r3 = r12.this$0;
        r3 = r3.getBuffer$okio();
        r3.write(r13, r1);
        r14 = r14 - r1;
        r1 = r12.this$0;
        r1 = r1.getBuffer$okio();
        if (r1 == 0) goto L_0x0068;
    L_0x0064:
        r1.notifyAll();
        goto L_0x0016;
    L_0x0068:
        r13 = new kotlin.TypeCastException;
        r14 = "null cannot be cast to non-null type java.lang.Object";
        r13.<init>(r14);
        throw r13;
    L_0x0070:
        r13 = new java.io.IOException;
        r14 = "source is closed";
        r13.<init>(r14);
        throw r13;
    L_0x0078:
        r3 = 0;
    L_0x0079:
        r1 = kotlin.Unit.INSTANCE;
        monitor-exit(r0);
        if (r3 == 0) goto L_0x0113;
    L_0x007e:
        r0 = r12.this$0;
        r1 = r3.timeout();
        r0 = r0.sink();
        r0 = r0.timeout();
        r4 = r1.timeoutNanos();
        r2 = okio.Timeout.Companion;
        r6 = r0.timeoutNanos();
        r8 = r1.timeoutNanos();
        r6 = r2.minTimeout(r6, r8);
        r2 = java.util.concurrent.TimeUnit.NANOSECONDS;
        r1.timeout(r6, r2);
        r2 = r1.hasDeadline();
        if (r2 == 0) goto L_0x00e4;
    L_0x00a9:
        r6 = r1.deadlineNanoTime();
        r2 = r0.hasDeadline();
        if (r2 == 0) goto L_0x00c2;
    L_0x00b3:
        r8 = r1.deadlineNanoTime();
        r10 = r0.deadlineNanoTime();
        r8 = java.lang.Math.min(r8, r10);
        r1.deadlineNanoTime(r8);
    L_0x00c2:
        r3.write(r13, r14);	 Catch:{ all -> 0x00d4 }
        r13 = java.util.concurrent.TimeUnit.NANOSECONDS;
        r1.timeout(r4, r13);
        r13 = r0.hasDeadline();
        if (r13 == 0) goto L_0x0113;
    L_0x00d0:
        r1.deadlineNanoTime(r6);
        goto L_0x0113;
    L_0x00d4:
        r13 = move-exception;
        r14 = java.util.concurrent.TimeUnit.NANOSECONDS;
        r1.timeout(r4, r14);
        r14 = r0.hasDeadline();
        if (r14 == 0) goto L_0x00e3;
    L_0x00e0:
        r1.deadlineNanoTime(r6);
    L_0x00e3:
        throw r13;
    L_0x00e4:
        r2 = r0.hasDeadline();
        if (r2 == 0) goto L_0x00f1;
    L_0x00ea:
        r6 = r0.deadlineNanoTime();
        r1.deadlineNanoTime(r6);
    L_0x00f1:
        r3.write(r13, r14);	 Catch:{ all -> 0x0103 }
        r13 = java.util.concurrent.TimeUnit.NANOSECONDS;
        r1.timeout(r4, r13);
        r13 = r0.hasDeadline();
        if (r13 == 0) goto L_0x0113;
    L_0x00ff:
        r1.clearDeadline();
        goto L_0x0113;
    L_0x0103:
        r13 = move-exception;
        r14 = java.util.concurrent.TimeUnit.NANOSECONDS;
        r1.timeout(r4, r14);
        r14 = r0.hasDeadline();
        if (r14 == 0) goto L_0x0112;
    L_0x010f:
        r1.clearDeadline();
    L_0x0112:
        throw r13;
    L_0x0113:
        return;
    L_0x0114:
        r13 = "closed";
        r14 = new java.lang.IllegalStateException;
        r13 = r13.toString();
        r14.<init>(r13);
        throw r14;
    L_0x0120:
        r13 = move-exception;
        monitor-exit(r0);
        goto L_0x0124;
    L_0x0123:
        throw r13;
    L_0x0124:
        goto L_0x0123;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Pipe$sink$1.write(okio.Buffer, long):void");
    }

    Pipe$sink$1(Pipe pipe) {
        this.this$0 = pipe;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void close() {
        /*
        r11 = this;
        r0 = r11.this$0;
        r0 = r0.getBuffer$okio();
        monitor-enter(r0);
        r1 = r11.this$0;	 Catch:{ all -> 0x00f0 }
        r1 = r1.getSinkClosed$okio();	 Catch:{ all -> 0x00f0 }
        if (r1 == 0) goto L_0x0011;
    L_0x000f:
        monitor-exit(r0);
        return;
    L_0x0011:
        r1 = r11.this$0;	 Catch:{ all -> 0x00f0 }
        r1 = r1.getFoldedSink$okio();	 Catch:{ all -> 0x00f0 }
        if (r1 == 0) goto L_0x001a;
    L_0x0019:
        goto L_0x004d;
    L_0x001a:
        r1 = r11.this$0;	 Catch:{ all -> 0x00f0 }
        r1 = r1.getSourceClosed$okio();	 Catch:{ all -> 0x00f0 }
        if (r1 == 0) goto L_0x003b;
    L_0x0022:
        r1 = r11.this$0;	 Catch:{ all -> 0x00f0 }
        r1 = r1.getBuffer$okio();	 Catch:{ all -> 0x00f0 }
        r1 = r1.size();	 Catch:{ all -> 0x00f0 }
        r3 = 0;
        r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));
        if (r5 > 0) goto L_0x0033;
    L_0x0032:
        goto L_0x003b;
    L_0x0033:
        r1 = new java.io.IOException;	 Catch:{ all -> 0x00f0 }
        r2 = "source is closed";
        r1.<init>(r2);	 Catch:{ all -> 0x00f0 }
        throw r1;	 Catch:{ all -> 0x00f0 }
    L_0x003b:
        r1 = r11.this$0;	 Catch:{ all -> 0x00f0 }
        r2 = 1;
        r1.setSinkClosed$okio(r2);	 Catch:{ all -> 0x00f0 }
        r1 = r11.this$0;	 Catch:{ all -> 0x00f0 }
        r1 = r1.getBuffer$okio();	 Catch:{ all -> 0x00f0 }
        if (r1 == 0) goto L_0x00e8;
    L_0x0049:
        r1.notifyAll();	 Catch:{ all -> 0x00f0 }
        r1 = 0;
    L_0x004d:
        r2 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00f0 }
        monitor-exit(r0);
        if (r1 == 0) goto L_0x00e7;
    L_0x0052:
        r0 = r11.this$0;
        r2 = r1.timeout();
        r0 = r0.sink();
        r0 = r0.timeout();
        r3 = r2.timeoutNanos();
        r5 = okio.Timeout.Companion;
        r6 = r0.timeoutNanos();
        r8 = r2.timeoutNanos();
        r5 = r5.minTimeout(r6, r8);
        r7 = java.util.concurrent.TimeUnit.NANOSECONDS;
        r2.timeout(r5, r7);
        r5 = r2.hasDeadline();
        if (r5 == 0) goto L_0x00b8;
    L_0x007d:
        r5 = r2.deadlineNanoTime();
        r7 = r0.hasDeadline();
        if (r7 == 0) goto L_0x0096;
    L_0x0087:
        r7 = r2.deadlineNanoTime();
        r9 = r0.deadlineNanoTime();
        r7 = java.lang.Math.min(r7, r9);
        r2.deadlineNanoTime(r7);
    L_0x0096:
        r1.close();	 Catch:{ all -> 0x00a8 }
        r1 = java.util.concurrent.TimeUnit.NANOSECONDS;
        r2.timeout(r3, r1);
        r0 = r0.hasDeadline();
        if (r0 == 0) goto L_0x00e7;
    L_0x00a4:
        r2.deadlineNanoTime(r5);
        goto L_0x00e7;
    L_0x00a8:
        r1 = move-exception;
        r7 = java.util.concurrent.TimeUnit.NANOSECONDS;
        r2.timeout(r3, r7);
        r0 = r0.hasDeadline();
        if (r0 == 0) goto L_0x00b7;
    L_0x00b4:
        r2.deadlineNanoTime(r5);
    L_0x00b7:
        throw r1;
    L_0x00b8:
        r5 = r0.hasDeadline();
        if (r5 == 0) goto L_0x00c5;
    L_0x00be:
        r5 = r0.deadlineNanoTime();
        r2.deadlineNanoTime(r5);
    L_0x00c5:
        r1.close();	 Catch:{ all -> 0x00d7 }
        r1 = java.util.concurrent.TimeUnit.NANOSECONDS;
        r2.timeout(r3, r1);
        r0 = r0.hasDeadline();
        if (r0 == 0) goto L_0x00e7;
    L_0x00d3:
        r2.clearDeadline();
        goto L_0x00e7;
    L_0x00d7:
        r1 = move-exception;
        r5 = java.util.concurrent.TimeUnit.NANOSECONDS;
        r2.timeout(r3, r5);
        r0 = r0.hasDeadline();
        if (r0 == 0) goto L_0x00e6;
    L_0x00e3:
        r2.clearDeadline();
    L_0x00e6:
        throw r1;
    L_0x00e7:
        return;
    L_0x00e8:
        r1 = new kotlin.TypeCastException;	 Catch:{ all -> 0x00f0 }
        r2 = "null cannot be cast to non-null type java.lang.Object";
        r1.<init>(r2);	 Catch:{ all -> 0x00f0 }
        throw r1;	 Catch:{ all -> 0x00f0 }
    L_0x00f0:
        r1 = move-exception;
        monitor-exit(r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Pipe$sink$1.close():void");
    }

    @NotNull
    public Timeout timeout() {
        return this.timeout;
    }
}
