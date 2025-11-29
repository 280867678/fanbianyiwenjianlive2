package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.util.v70;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

/* loaded from: classes6.dex */
public final class t70 implements Closeable {
    public static final ExecutorService OooOoo0 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), j60.Oooo00o("OkHttp Http2Connection", true));
    public int OooO;
    public final boolean OooO0Oo;
    public final OooOOOO OooO0o0;
    public final String OooO0oO;
    public int OooO0oo;
    public boolean OooOO0;
    public final ScheduledExecutorService OooOO0O;
    public final ExecutorService OooOO0o;
    public final z70 OooOOO0;
    public final Socket OooOo;
    public long OooOo0;
    public final OooOo OooOoO;
    public final x70 OooOoO0;
    public final Map<Integer, w70> OooO0o = new LinkedHashMap();
    public long OooOOO = 0;
    public long OooOOOO = 0;
    public long OooOOOo = 0;
    public long OooOOo0 = 0;
    public long OooOOo = 0;
    public long OooOOoo = 0;
    public long OooOo00 = 0;
    public a80 OooOo0O = new a80();
    public final a80 OooOo0o = new a80();
    public final Set<Integer> OooOoOO = new LinkedHashSet();

    /* loaded from: classes6.dex */
    public class OooO extends i60 {
        public final /* synthetic */ List OooO0o;
        public final /* synthetic */ int OooO0o0;
        public final /* synthetic */ boolean OooO0oO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO(String str, Object[] objArr, int i, List list, boolean z) {
            super(str, objArr);
            this.OooO0o0 = i;
            this.OooO0o = list;
            this.OooO0oO = z;
        }

        @Override // com.google.android.exoplayer2.util.i60
        public void OooOO0O() {
            boolean OooO0O0 = t70.this.OooOOO0.OooO0O0(this.OooO0o0, this.OooO0o, this.OooO0oO);
            if (OooO0O0) {
                try {
                    t70.this.OooOoO0.OooOOOO(this.OooO0o0, p70.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (OooO0O0 || this.OooO0oO) {
                synchronized (t70.this) {
                    t70.this.OooOoOO.remove(Integer.valueOf(this.OooO0o0));
                }
            }
        }
    }

    /* loaded from: classes6.dex */
    public class OooO00o extends i60 {
        public final /* synthetic */ p70 OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(String str, Object[] objArr, int i, p70 p70Var) {
            super(str, objArr);
            this.OooO0o0 = i;
            this.OooO0o = p70Var;
        }

        @Override // com.google.android.exoplayer2.util.i60
        public void OooOO0O() {
            try {
                t70.this.Oooo0o0(this.OooO0o0, this.OooO0o);
            } catch (IOException e) {
                t70.this.OooOOo0(e);
            }
        }
    }

    /* loaded from: classes6.dex */
    public class OooO0O0 extends i60 {
        public final /* synthetic */ long OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(String str, Object[] objArr, int i, long j) {
            super(str, objArr);
            this.OooO0o0 = i;
            this.OooO0o = j;
        }

        @Override // com.google.android.exoplayer2.util.i60
        public void OooOO0O() {
            try {
                t70.this.OooOoO0.OooOOo0(this.OooO0o0, this.OooO0o);
            } catch (IOException e) {
                t70.this.OooOOo0(e);
            }
        }
    }

    /* loaded from: classes6.dex */
    public class OooO0OO extends i60 {
        public OooO0OO(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.google.android.exoplayer2.util.i60
        public void OooOO0O() {
            t70.this.Oooo0OO(false, 2, 0);
        }
    }

    /* loaded from: classes6.dex */
    public class OooO0o extends i60 {
        public final /* synthetic */ List OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(String str, Object[] objArr, int i, List list) {
            super(str, objArr);
            this.OooO0o0 = i;
            this.OooO0o = list;
        }

        @Override // com.google.android.exoplayer2.util.i60
        public void OooOO0O() {
            if (t70.this.OooOOO0.OooO00o(this.OooO0o0, this.OooO0o)) {
                try {
                    t70.this.OooOoO0.OooOOOO(this.OooO0o0, p70.CANCEL);
                    synchronized (t70.this) {
                        t70.this.OooOoOO.remove(Integer.valueOf(this.OooO0o0));
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    /* loaded from: classes6.dex */
    public class OooOO0 extends i60 {
        public final /* synthetic */ Buffer OooO0o;
        public final /* synthetic */ int OooO0o0;
        public final /* synthetic */ int OooO0oO;
        public final /* synthetic */ boolean OooO0oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0(String str, Object[] objArr, int i, Buffer buffer, int i2, boolean z) {
            super(str, objArr);
            this.OooO0o0 = i;
            this.OooO0o = buffer;
            this.OooO0oO = i2;
            this.OooO0oo = z;
        }

        @Override // com.google.android.exoplayer2.util.i60
        public void OooOO0O() {
            try {
                boolean OooO0Oo = t70.this.OooOOO0.OooO0Oo(this.OooO0o0, this.OooO0o, this.OooO0oO, this.OooO0oo);
                if (OooO0Oo) {
                    t70.this.OooOoO0.OooOOOO(this.OooO0o0, p70.CANCEL);
                }
                if (OooO0Oo || this.OooO0oo) {
                    synchronized (t70.this) {
                        t70.this.OooOoOO.remove(Integer.valueOf(this.OooO0o0));
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    /* loaded from: classes6.dex */
    public class OooOO0O extends i60 {
        public final /* synthetic */ p70 OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0O(String str, Object[] objArr, int i, p70 p70Var) {
            super(str, objArr);
            this.OooO0o0 = i;
            this.OooO0o = p70Var;
        }

        @Override // com.google.android.exoplayer2.util.i60
        public void OooOO0O() {
            t70.this.OooOOO0.OooO0OO(this.OooO0o0, this.OooO0o);
            synchronized (t70.this) {
                t70.this.OooOoOO.remove(Integer.valueOf(this.OooO0o0));
            }
        }
    }

    /* loaded from: classes6.dex */
    public final class OooOOO extends i60 {
        public OooOOO() {
            super("OkHttp %s ping", t70.this.OooO0oO);
        }

        @Override // com.google.android.exoplayer2.util.i60
        public void OooOO0O() {
            boolean z;
            synchronized (t70.this) {
                if (t70.this.OooOOOO < t70.this.OooOOO) {
                    z = true;
                } else {
                    t70.OooO0o0(t70.this);
                    z = false;
                }
            }
            if (z) {
                t70.this.OooOOo0(null);
            } else {
                t70.this.Oooo0OO(false, 1, 0);
            }
        }
    }

    /* loaded from: classes6.dex */
    public static class OooOOO0 {
        public Socket OooO00o;
        public String OooO0O0;
        public BufferedSource OooO0OO;
        public BufferedSink OooO0Oo;
        public boolean OooO0oO;
        public int OooO0oo;
        public OooOOOO OooO0o0 = OooOOOO.OooO00o;
        public z70 OooO0o = z70.OooO00o;

        public OooOOO0(boolean z) {
            this.OooO0oO = z;
        }

        public t70 OooO00o() {
            return new t70(this);
        }

        public OooOOO0 OooO0O0(OooOOOO oooOOOO) {
            this.OooO0o0 = oooOOOO;
            return this;
        }

        public OooOOO0 OooO0OO(int i) {
            this.OooO0oo = i;
            return this;
        }

        public OooOOO0 OooO0Oo(Socket socket, String str, BufferedSource bufferedSource, BufferedSink bufferedSink) {
            this.OooO00o = socket;
            this.OooO0O0 = str;
            this.OooO0OO = bufferedSource;
            this.OooO0Oo = bufferedSink;
            return this;
        }
    }

    /* loaded from: classes6.dex */
    public static abstract class OooOOOO {
        public static final OooOOOO OooO00o = new OooO00o();

        /* loaded from: classes6.dex */
        public class OooO00o extends OooOOOO {
            @Override // com.google.android.exoplayer2.util.t70.OooOOOO
            public void OooO0OO(w70 w70Var) throws IOException {
                w70Var.OooO0Oo(p70.REFUSED_STREAM, null);
            }
        }

        public void OooO0O0(t70 t70Var) {
        }

        public abstract void OooO0OO(w70 w70Var) throws IOException;
    }

    /* loaded from: classes6.dex */
    public class OooOo extends i60 implements v70.OooO0O0 {
        public final v70 OooO0o0;

        /* loaded from: classes6.dex */
        public class OooO00o extends i60 {
            public final /* synthetic */ w70 OooO0o0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(String str, Object[] objArr, w70 w70Var) {
                super(str, objArr);
                this.OooO0o0 = w70Var;
            }

            @Override // com.google.android.exoplayer2.util.i60
            public void OooOO0O() {
                try {
                    t70.this.OooO0o0.OooO0OO(this.OooO0o0);
                } catch (IOException e) {
                    i80 OooOOO0 = i80.OooOOO0();
                    OooOOO0.OooOo0(4, "Http2Connection.Listener failure for " + t70.this.OooO0oO, e);
                    try {
                        this.OooO0o0.OooO0Oo(p70.PROTOCOL_ERROR, e);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        /* loaded from: classes6.dex */
        public class OooO0O0 extends i60 {
            public final /* synthetic */ a80 OooO0o;
            public final /* synthetic */ boolean OooO0o0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO0O0(String str, Object[] objArr, boolean z, a80 a80Var) {
                super(str, objArr);
                this.OooO0o0 = z;
                this.OooO0o = a80Var;
            }

            @Override // com.google.android.exoplayer2.util.i60
            public void OooOO0O() {
                OooOo.this.OooOO0o(this.OooO0o0, this.OooO0o);
            }
        }

        /* loaded from: classes6.dex */
        public class OooO0OO extends i60 {
            public OooO0OO(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // com.google.android.exoplayer2.util.i60
            public void OooOO0O() {
                t70 t70Var = t70.this;
                t70Var.OooO0o0.OooO0O0(t70Var);
            }
        }

        public OooOo(v70 v70Var) {
            super("OkHttp %s", t70.this.OooO0oO);
            this.OooO0o0 = v70Var;
        }

        @Override // com.google.android.exoplayer2.util.v70.OooO0O0
        public void OooO(int i, int i2, List<q70> list) {
            t70.this.OooOoO(i2, list);
        }

        @Override // com.google.android.exoplayer2.util.v70.OooO0O0
        public void OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.v70.OooO0O0
        public void OooO0O0(boolean z, a80 a80Var) {
            try {
                t70.this.OooOO0O.execute(new OooO0O0("OkHttp %s ACK Settings", new Object[]{t70.this.OooO0oO}, z, a80Var));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // com.google.android.exoplayer2.util.v70.OooO0O0
        public void OooO0OO(boolean z, int i, int i2, List<q70> list) {
            if (t70.this.OooOoo0(i)) {
                t70.this.OooOoO0(i, list, z);
                return;
            }
            synchronized (t70.this) {
                w70 OooOOo = t70.this.OooOOo(i);
                if (OooOOo != null) {
                    OooOOo.OooOOO(j60.Oooo0O0(list), z);
                } else if (!t70.this.OooOO0) {
                    if (i > t70.this.OooO0oo) {
                        if (i % 2 != t70.this.OooO % 2) {
                            w70 w70Var = new w70(i, t70.this, false, z, j60.Oooo0O0(list));
                            t70.this.OooO0oo = i;
                            t70.this.OooO0o.put(Integer.valueOf(i), w70Var);
                            t70.OooOoo0.execute(new OooO00o("OkHttp %s stream %d", new Object[]{t70.this.OooO0oO, Integer.valueOf(i)}, w70Var));
                        }
                    }
                }
            }
        }

        @Override // com.google.android.exoplayer2.util.v70.OooO0O0
        public void OooO0Oo(int i, long j) {
            if (i == 0) {
                synchronized (t70.this) {
                    t70.this.OooOo0 += j;
                    t70.this.notifyAll();
                }
                return;
            }
            w70 OooOOo = t70.this.OooOOo(i);
            if (OooOOo != null) {
                synchronized (OooOOo) {
                    OooOOo.OooO00o(j);
                }
            }
        }

        @Override // com.google.android.exoplayer2.util.v70.OooO0O0
        public void OooO0o(boolean z, int i, int i2) {
            if (z) {
                synchronized (t70.this) {
                    try {
                        if (i == 1) {
                            t70.OooO0OO(t70.this);
                        } else if (i == 2) {
                            t70.OooOOO(t70.this);
                        } else if (i == 3) {
                            t70.OooOOOO(t70.this);
                            t70.this.notifyAll();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            try {
                t70.this.OooOO0O.execute(new OooOo00(true, i, i2));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // com.google.android.exoplayer2.util.v70.OooO0O0
        public void OooO0o0(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException {
            if (t70.this.OooOoo0(i)) {
                t70.this.OooOo0o(i, bufferedSource, i2, z);
                return;
            }
            w70 OooOOo = t70.this.OooOOo(i);
            if (OooOOo == null) {
                t70.this.Oooo0o(i, p70.PROTOCOL_ERROR);
                long j = i2;
                t70.this.Oooo00o(j);
                bufferedSource.skip(j);
                return;
            }
            OooOOo.OooOOO0(bufferedSource, i2);
            if (z) {
                OooOOo.OooOOO(j60.OooO0OO, true);
            }
        }

        @Override // com.google.android.exoplayer2.util.v70.OooO0O0
        public void OooO0oO(int i, int i2, int i3, boolean z) {
        }

        @Override // com.google.android.exoplayer2.util.v70.OooO0O0
        public void OooO0oo(int i, p70 p70Var) {
            if (t70.this.OooOoo0(i)) {
                t70.this.OooOoOO(i, p70Var);
                return;
            }
            w70 OooOoo = t70.this.OooOoo(i);
            if (OooOoo != null) {
                OooOoo.OooOOOO(p70Var);
            }
        }

        @Override // com.google.android.exoplayer2.util.v70.OooO0O0
        public void OooOO0(int i, p70 p70Var, ByteString byteString) {
            w70[] w70VarArr;
            byteString.size();
            synchronized (t70.this) {
                w70VarArr = (w70[]) t70.this.OooO0o.values().toArray(new w70[t70.this.OooO0o.size()]);
                t70.this.OooOO0 = true;
            }
            for (w70 w70Var : w70VarArr) {
                if (w70Var.OooO0oO() > i && w70Var.OooOO0()) {
                    w70Var.OooOOOO(p70.REFUSED_STREAM);
                    t70.this.OooOoo(w70Var.OooO0oO());
                }
            }
        }

        @Override // com.google.android.exoplayer2.util.i60
        public void OooOO0O() {
            Throwable th;
            p70 p70Var;
            p70 p70Var2;
            p70 p70Var3 = p70.INTERNAL_ERROR;
            IOException e = null;
            try {
                this.OooO0o0.OooO0OO(this);
                while (this.OooO0o0.OooO0O0(false, this)) {
                }
                p70Var = p70.NO_ERROR;
                try {
                    try {
                        p70Var2 = p70.CANCEL;
                    } catch (IOException e2) {
                        e = e2;
                        p70Var = p70.PROTOCOL_ERROR;
                        p70Var2 = p70.PROTOCOL_ERROR;
                        t70.this.OooOOOo(p70Var, p70Var2, e);
                        j60.OooO0o(this.OooO0o0);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    t70.this.OooOOOo(p70Var, p70Var3, e);
                    j60.OooO0o(this.OooO0o0);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th3) {
                th = th3;
                p70Var = p70Var3;
                t70.this.OooOOOo(p70Var, p70Var3, e);
                j60.OooO0o(this.OooO0o0);
                throw th;
            }
            t70.this.OooOOOo(p70Var, p70Var2, e);
            j60.OooO0o(this.OooO0o0);
        }

        public void OooOO0o(boolean z, a80 a80Var) {
            w70[] w70VarArr;
            long j;
            synchronized (t70.this.OooOoO0) {
                synchronized (t70.this) {
                    int OooO0Oo = t70.this.OooOo0o.OooO0Oo();
                    if (z) {
                        t70.this.OooOo0o.OooO00o();
                    }
                    t70.this.OooOo0o.OooO0oo(a80Var);
                    int OooO0Oo2 = t70.this.OooOo0o.OooO0Oo();
                    w70VarArr = null;
                    if (OooO0Oo2 == -1 || OooO0Oo2 == OooO0Oo) {
                        j = 0;
                    } else {
                        j = OooO0Oo2 - OooO0Oo;
                        if (!t70.this.OooO0o.isEmpty()) {
                            w70VarArr = (w70[]) t70.this.OooO0o.values().toArray(new w70[t70.this.OooO0o.size()]);
                        }
                    }
                }
                try {
                    t70.this.OooOoO0.OooO00o(t70.this.OooOo0o);
                } catch (IOException e) {
                    t70.this.OooOOo0(e);
                }
            }
            if (w70VarArr != null) {
                for (w70 w70Var : w70VarArr) {
                    synchronized (w70Var) {
                        w70Var.OooO00o(j);
                    }
                }
            }
            t70.OooOoo0.execute(new OooO0OO("OkHttp %s settings", t70.this.OooO0oO));
        }
    }

    /* loaded from: classes6.dex */
    public final class OooOo00 extends i60 {
        public final int OooO0o;
        public final boolean OooO0o0;
        public final int OooO0oO;

        public OooOo00(boolean z, int i, int i2) {
            super("OkHttp %s ping %08x%08x", t70.this.OooO0oO, Integer.valueOf(i), Integer.valueOf(i2));
            this.OooO0o0 = z;
            this.OooO0o = i;
            this.OooO0oO = i2;
        }

        @Override // com.google.android.exoplayer2.util.i60
        public void OooOO0O() {
            t70.this.Oooo0OO(this.OooO0o0, this.OooO0o, this.OooO0oO);
        }
    }

    public t70(OooOOO0 oooOOO0) {
        this.OooOOO0 = oooOOO0.OooO0o;
        boolean z = oooOOO0.OooO0oO;
        this.OooO0Oo = z;
        this.OooO0o0 = oooOOO0.OooO0o0;
        int i = z ? 1 : 2;
        this.OooO = i;
        if (oooOOO0.OooO0oO) {
            this.OooO = i + 2;
        }
        if (oooOOO0.OooO0oO) {
            this.OooOo0O.OooO(7, 16777216);
        }
        this.OooO0oO = oooOOO0.OooO0O0;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, j60.Oooo00o(j60.OooOOOo("OkHttp %s Writer", this.OooO0oO), false));
        this.OooOO0O = scheduledThreadPoolExecutor;
        if (oooOOO0.OooO0oo != 0) {
            OooOOO oooOOO = new OooOOO();
            int i2 = oooOOO0.OooO0oo;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(oooOOO, i2, i2, TimeUnit.MILLISECONDS);
        }
        this.OooOO0o = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), j60.Oooo00o(j60.OooOOOo("OkHttp %s Push Observer", this.OooO0oO), true));
        this.OooOo0o.OooO(7, 65535);
        this.OooOo0o.OooO(5, 16384);
        this.OooOo0 = this.OooOo0o.OooO0Oo();
        this.OooOo = oooOOO0.OooO00o;
        this.OooOoO0 = new x70(oooOOO0.OooO0Oo, this.OooO0Oo);
        this.OooOoO = new OooOo(new v70(oooOOO0.OooO0OO, this.OooO0Oo));
    }

    public static /* synthetic */ long OooO0OO(t70 t70Var) {
        long j = t70Var.OooOOOO;
        t70Var.OooOOOO = 1 + j;
        return j;
    }

    public static /* synthetic */ long OooO0o0(t70 t70Var) {
        long j = t70Var.OooOOO;
        t70Var.OooOOO = 1 + j;
        return j;
    }

    public static /* synthetic */ long OooOOO(t70 t70Var) {
        long j = t70Var.OooOOo0;
        t70Var.OooOOo0 = 1 + j;
        return j;
    }

    public static /* synthetic */ long OooOOOO(t70 t70Var) {
        long j = t70Var.OooOOo;
        t70Var.OooOOo = 1 + j;
        return j;
    }

    public void OooOOOo(p70 p70Var, p70 p70Var2, @Nullable IOException iOException) {
        try {
            OooOooo(p70Var);
        } catch (IOException unused) {
        }
        w70[] w70VarArr = null;
        synchronized (this) {
            if (!this.OooO0o.isEmpty()) {
                w70VarArr = (w70[]) this.OooO0o.values().toArray(new w70[this.OooO0o.size()]);
                this.OooO0o.clear();
            }
        }
        if (w70VarArr != null) {
            for (w70 w70Var : w70VarArr) {
                try {
                    w70Var.OooO0Oo(p70Var2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.OooOoO0.close();
        } catch (IOException unused3) {
        }
        try {
            this.OooOo.close();
        } catch (IOException unused4) {
        }
        this.OooOO0O.shutdown();
        this.OooOO0o.shutdown();
    }

    public synchronized w70 OooOOo(int i) {
        return this.OooO0o.get(Integer.valueOf(i));
    }

    public final void OooOOo0(@Nullable IOException iOException) {
        p70 p70Var = p70.PROTOCOL_ERROR;
        OooOOOo(p70Var, p70Var, iOException);
    }

    public synchronized boolean OooOOoo(long j) {
        if (this.OooOO0) {
            return false;
        }
        if (this.OooOOo0 < this.OooOOOo) {
            if (j >= this.OooOOoo) {
                return false;
            }
        }
        return true;
    }

    public final synchronized void OooOo(i60 i60Var) {
        if (!this.OooOO0) {
            this.OooOO0o.execute(i60Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043 A[Catch: all -> 0x0075, TryCatch #1 {, blocks: (B:4:0x0006, B:24:0x004f, B:25:0x0055, B:27:0x0059, B:28:0x005e, B:32:0x0067, B:33:0x006e, B:5:0x0007, B:7:0x000e, B:8:0x0013, B:10:0x0017, B:12:0x002b, B:14:0x0033, B:19:0x003d, B:21:0x0043, B:22:0x004c, B:34:0x006f, B:35:0x0074), top: B:39:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.exoplayer2.util.w70 OooOo0(int r11, java.util.List<com.google.android.exoplayer2.util.q70> r12, boolean r13) throws java.io.IOException {
        /*
            r10 = this;
            r6 = r13 ^ 1
            r4 = 0
            com.google.android.exoplayer2.util.x70 r7 = r10.OooOoO0
            monitor-enter(r7)
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L78
            int r0 = r10.OooO     // Catch: java.lang.Throwable -> L75
            r1 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 <= r1) goto L13
            com.google.android.exoplayer2.util.p70 r0 = com.google.android.exoplayer2.util.p70.REFUSED_STREAM     // Catch: java.lang.Throwable -> L75
            r10.OooOooo(r0)     // Catch: java.lang.Throwable -> L75
        L13:
            boolean r0 = r10.OooOO0     // Catch: java.lang.Throwable -> L75
            if (r0 != 0) goto L6f
            int r8 = r10.OooO     // Catch: java.lang.Throwable -> L75
            int r0 = r10.OooO     // Catch: java.lang.Throwable -> L75
            int r0 = r0 + 2
            r10.OooO = r0     // Catch: java.lang.Throwable -> L75
            com.google.android.exoplayer2.util.w70 r9 = new com.google.android.exoplayer2.util.w70     // Catch: java.lang.Throwable -> L75
            r5 = 0
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L75
            if (r13 == 0) goto L3c
            long r0 = r10.OooOo0     // Catch: java.lang.Throwable -> L75
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L3c
            long r0 = r9.OooO0O0     // Catch: java.lang.Throwable -> L75
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L3a
            goto L3c
        L3a:
            r13 = 0
            goto L3d
        L3c:
            r13 = 1
        L3d:
            boolean r0 = r9.OooOO0O()     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L4c
            java.util.Map<java.lang.Integer, com.google.android.exoplayer2.util.w70> r0 = r10.OooO0o     // Catch: java.lang.Throwable -> L75
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L75
            r0.put(r1, r9)     // Catch: java.lang.Throwable -> L75
        L4c:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L75
            if (r11 != 0) goto L55
            com.google.android.exoplayer2.util.x70 r11 = r10.OooOoO0     // Catch: java.lang.Throwable -> L78
            r11.OooOO0(r6, r8, r12)     // Catch: java.lang.Throwable -> L78
            goto L5e
        L55:
            boolean r0 = r10.OooO0Oo     // Catch: java.lang.Throwable -> L78
            if (r0 != 0) goto L67
            com.google.android.exoplayer2.util.x70 r0 = r10.OooOoO0     // Catch: java.lang.Throwable -> L78
            r0.OooOOO(r11, r8, r12)     // Catch: java.lang.Throwable -> L78
        L5e:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L78
            if (r13 == 0) goto L66
            com.google.android.exoplayer2.util.x70 r11 = r10.OooOoO0
            r11.flush()
        L66:
            return r9
        L67:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L78
            java.lang.String r12 = "client streams shouldn't have associated stream IDs"
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L78
            throw r11     // Catch: java.lang.Throwable -> L78
        L6f:
            com.google.android.exoplayer2.util.o70 r11 = new com.google.android.exoplayer2.util.o70     // Catch: java.lang.Throwable -> L75
            r11.<init>()     // Catch: java.lang.Throwable -> L75
            throw r11     // Catch: java.lang.Throwable -> L75
        L75:
            r11 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L75
            throw r11     // Catch: java.lang.Throwable -> L78
        L78:
            r11 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L78
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.t70.OooOo0(int, java.util.List, boolean):com.google.android.exoplayer2.util.w70");
    }

    public synchronized int OooOo00() {
        return this.OooOo0o.OooO0o0(Integer.MAX_VALUE);
    }

    public w70 OooOo0O(List<q70> list, boolean z) throws IOException {
        return OooOo0(0, list, z);
    }

    public void OooOo0o(int i, BufferedSource bufferedSource, int i2, boolean z) throws IOException {
        Buffer buffer = new Buffer();
        long j = i2;
        bufferedSource.require(j);
        bufferedSource.read(buffer, j);
        if (buffer.size() == j) {
            OooOo(new OooOO0("OkHttp %s Push Data[%s]", new Object[]{this.OooO0oO, Integer.valueOf(i)}, i, buffer, i2, z));
            return;
        }
        throw new IOException(buffer.size() + " != " + i2);
    }

    public void OooOoO(int i, List<q70> list) {
        synchronized (this) {
            if (this.OooOoOO.contains(Integer.valueOf(i))) {
                Oooo0o(i, p70.PROTOCOL_ERROR);
                return;
            }
            this.OooOoOO.add(Integer.valueOf(i));
            try {
                OooOo(new OooO0o("OkHttp %s Push Request[%s]", new Object[]{this.OooO0oO, Integer.valueOf(i)}, i, list));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    public void OooOoO0(int i, List<q70> list, boolean z) {
        try {
            OooOo(new OooO("OkHttp %s Push Headers[%s]", new Object[]{this.OooO0oO, Integer.valueOf(i)}, i, list, z));
        } catch (RejectedExecutionException unused) {
        }
    }

    public void OooOoOO(int i, p70 p70Var) {
        OooOo(new OooOO0O("OkHttp %s Push Reset[%s]", new Object[]{this.OooO0oO, Integer.valueOf(i)}, i, p70Var));
    }

    public synchronized w70 OooOoo(int i) {
        w70 remove;
        remove = this.OooO0o.remove(Integer.valueOf(i));
        notifyAll();
        return remove;
    }

    public boolean OooOoo0(int i) {
        return i != 0 && (i & 1) == 0;
    }

    public void OooOooO() {
        synchronized (this) {
            if (this.OooOOo0 >= this.OooOOOo) {
                this.OooOOOo++;
                this.OooOOoo = System.nanoTime() + C1080C.NANOS_PER_SECOND;
                try {
                    this.OooOO0O.execute(new OooO0OO("OkHttp %s ping", this.OooO0oO));
                } catch (RejectedExecutionException unused) {
                }
            }
        }
    }

    public void OooOooo(p70 p70Var) throws IOException {
        synchronized (this.OooOoO0) {
            synchronized (this) {
                if (!this.OooOO0) {
                    this.OooOO0 = true;
                    this.OooOoO0.OooO0oo(this.OooO0oo, p70Var, j60.OooO00o);
                }
            }
        }
    }

    public void Oooo0(int i, boolean z, Buffer buffer, long j) throws IOException {
        int min;
        long j2;
        if (j == 0) {
            this.OooOoO0.OooO0OO(z, i, buffer, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (this.OooOo0 <= 0) {
                    try {
                        if (this.OooO0o.containsKey(Integer.valueOf(i))) {
                            wait();
                        } else {
                            throw new IOException("stream closed");
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                min = Math.min((int) Math.min(j, this.OooOo0), this.OooOoO0.OooOO0o());
                j2 = min;
                this.OooOo0 -= j2;
            }
            j -= j2;
            this.OooOoO0.OooO0OO(z && j == 0, i, buffer, min);
        }
    }

    public void Oooo000() throws IOException {
        Oooo00O(true);
    }

    public void Oooo00O(boolean z) throws IOException {
        if (z) {
            this.OooOoO0.OooO0O0();
            this.OooOoO0.OooOOOo(this.OooOo0O);
            int OooO0Oo = this.OooOo0O.OooO0Oo();
            if (OooO0Oo != 65535) {
                this.OooOoO0.OooOOo0(0, OooO0Oo - 65535);
            }
        }
        new Thread(this.OooOoO).start();
    }

    public synchronized void Oooo00o(long j) {
        long j2 = this.OooOo00 + j;
        this.OooOo00 = j2;
        if (j2 >= this.OooOo0O.OooO0Oo() / 2) {
            Oooo0oO(0, this.OooOo00);
            this.OooOo00 = 0L;
        }
    }

    public void Oooo0O0(int i, boolean z, List<q70> list) throws IOException {
        this.OooOoO0.OooOO0(z, i, list);
    }

    public void Oooo0OO(boolean z, int i, int i2) {
        try {
            this.OooOoO0.OooOOO0(z, i, i2);
        } catch (IOException e) {
            OooOOo0(e);
        }
    }

    public void Oooo0o(int i, p70 p70Var) {
        try {
            this.OooOO0O.execute(new OooO00o("OkHttp %s stream %d", new Object[]{this.OooO0oO, Integer.valueOf(i)}, i, p70Var));
        } catch (RejectedExecutionException unused) {
        }
    }

    public void Oooo0o0(int i, p70 p70Var) throws IOException {
        this.OooOoO0.OooOOOO(i, p70Var);
    }

    public void Oooo0oO(int i, long j) {
        try {
            this.OooOO0O.execute(new OooO0O0("OkHttp Window Update %s stream %d", new Object[]{this.OooO0oO, Integer.valueOf(i)}, i, j));
        } catch (RejectedExecutionException unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        OooOOOo(p70.NO_ERROR, p70.CANCEL, null);
    }

    public void flush() throws IOException {
        this.OooOoO0.flush();
    }
}
