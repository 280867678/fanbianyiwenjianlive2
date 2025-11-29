package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1601lc;
import com.google.android.exoplayer2.util.C1996wb;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: com.google.android.exoplayer2.util.qc */
/* loaded from: classes6.dex */
public abstract class AbstractC1781qc extends C2106zb implements AbstractC1601lc {
    public AbstractC1601lc OooOO0o;
    public Queue<AbstractC1499ig> OooOOO = new ConcurrentLinkedQueue();
    public volatile int OooOOO0;
    public AbstractC1636mc OooOOOO;

    /* renamed from: com.google.android.exoplayer2.util.qc$OooO00o */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[OooO0OO.OooO00o().length];
            OooO00o = iArr;
            try {
                iArr[OooO0OO.OooO0Oo - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[OooO0OO.OooO0oo - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[OooO0OO.OooO0o0 - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[OooO0OO.OooO0o - 1] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[OooO0OO.OooO0oO - 1] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.qc$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 implements AbstractC1636mc {

        /* renamed from: com.google.android.exoplayer2.util.qc$OooO0O0$OooO00o */
        /* loaded from: classes6.dex */
        public class OooO00o extends AbstractRunnableC1888tb {

            /* renamed from: com.google.android.exoplayer2.util.qc$OooO0O0$OooO00o$OooO00o  reason: collision with other inner class name */
            /* loaded from: classes6.dex */
            public class C3031OooO00o extends AbstractRunnableC1888tb {
                public C3031OooO00o() {
                }

                @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
                public final void OooO00o() {
                    AbstractC1636mc mcVar = AbstractC1781qc.this.OooOOOO;
                    if (mcVar != null) {
                        mcVar.mo957a();
                    }
                }
            }

            public OooO00o() {
            }

            @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
            public final void OooO00o() {
                AbstractC1781qc.this.OooOo00();
                AbstractC1781qc.this.OooOOO0 = OooO0OO.OooO0oO;
                AbstractC1781qc.this.OooOO0O(new C3031OooO00o());
            }
        }

        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1636mc
        /* renamed from: a */
        public final void mo957a() {
            AbstractC1781qc.this.OooOO0O(new OooO00o());
        }

        public /* synthetic */ OooO0O0(AbstractC1781qc qcVar, byte b) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* renamed from: com.google.android.exoplayer2.util.qc$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends Enum<OooO0OO> {
        public static final /* synthetic */ int[] OooO = {1, 2, 3, 4, 5};
        public static final int OooO0Oo = 1;
        public static final int OooO0o = 3;
        public static final int OooO0o0 = 2;
        public static final int OooO0oO = 4;
        public static final int OooO0oo = 5;

        public static int[] OooO00o() {
            return (int[]) OooO.clone();
        }
    }

    public AbstractC1781qc(String str, AbstractC1601lc lcVar) {
        super(str, C1996wb.OooO00o(C1996wb.OooO0O0.CORE));
        this.OooOOO0 = OooO0OO.OooO0Oo;
        this.OooOO0o = lcVar;
        this.OooOOO0 = OooO0OO.OooO0o0;
    }

    public abstract void OooO00o(AbstractC1499ig igVar);

    public AbstractC1601lc.OooO00o OooO0OO(AbstractC1499ig igVar) {
        AbstractC1601lc.OooO00o oooO00o = AbstractC1601lc.OooO00o.ERROR;
        AbstractC1601lc lcVar = this.OooOO0o;
        return lcVar != null ? lcVar.OooO0OO(igVar) : oooO00o;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1601lc
    public final void OooO0o(AbstractC1636mc mcVar) {
        this.OooOOO0 = OooO0OO.OooO0o;
        this.OooOOOO = mcVar;
        OooOOo();
        AbstractC1601lc lcVar = this.OooOO0o;
        if (lcVar != null) {
            lcVar.OooO0o(new OooO0O0(this, (byte) 0));
            return;
        }
        if (mcVar != null) {
            mcVar.mo957a();
        }
        this.OooOOO0 = OooO0OO.OooO0oO;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1601lc
    public final AbstractC1601lc.OooO00o OooO0oo(AbstractC1499ig igVar) {
        AbstractC1601lc.OooO00o oooO00o = AbstractC1601lc.OooO00o.ERROR;
        int i = OooO00o.OooO00o[this.OooOOO0 - 1];
        if (i == 3 || i == 4) {
            AbstractC1601lc.OooO00o oooO00o2 = AbstractC1601lc.OooO00o.DEFERRED;
            this.OooOOO.add(igVar);
            C1779qa.OooO0OO(4, "StreamingCoreModule", "Adding frame to deferred queue:" + igVar.OooO0O0());
            return oooO00o2;
        } else if (i != 5) {
            return oooO00o;
        } else {
            AbstractC1601lc.OooO00o oooO00o3 = AbstractC1601lc.OooO00o.QUEUED;
            OooO00o(igVar);
            return oooO00o3;
        }
    }

    public void OooOOo() {
    }

    public final void OooOo0(AbstractC1499ig igVar) {
        AbstractC1601lc lcVar = this.OooOO0o;
        if (lcVar != null) {
            AbstractC1601lc.OooO00o OooO0oo = lcVar.OooO0oo(igVar);
            C1779qa.OooO0OO(4, "StreamingCoreModule", "Enqueue message status for module: " + this.OooOO0o + " is: " + OooO0oo);
        }
    }

    public final void OooOo00() {
        while (this.OooOOO.peek() != null) {
            AbstractC1499ig poll = this.OooOOO.poll();
            C1779qa.OooO0OO(4, "StreamingCoreModule", "Processing deferred message status for module: " + poll.OooO0O0());
            OooO00o(poll);
        }
    }
}
