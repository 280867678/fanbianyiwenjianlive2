package com.slzhibo.library.slwebsocket.dispatch.queue;

import com.slzhibo.library.slwebsocket.dispatch.message.Message;
import java.util.concurrent.DelayQueue;

public class MessageQueue<E extends Message> implements Queue<E> {
    private DelayQueue<E> queue = new DelayQueue();

    public void offer(E e) {
        offer((Message) e, 0);
    }

    public void offer(E e, long j) {
        e.setDelay(j);
        this.queue.put(e);
    }

    public E poll() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r1 = this;
        r0 = r1.queue;	 Catch:{ InterruptedException -> 0x0009 }
        r0 = r0.take();	 Catch:{ InterruptedException -> 0x0009 }
        r0 = (com.slzhibo.library.slwebsocket.dispatch.message.Message) r0;	 Catch:{ InterruptedException -> 0x0009 }
        return r0;
    L_0x0009:
        r0 = "message queue loop stop";
        com.slzhibo.library.utils.LogManager.t(r0);
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.slwebsocket.dispatch.queue.MessageQueue.poll():E");
    }
}
