package kotlin.p385io;

import java.io.BufferedInputStream;
import java.util.NoSuchElementException;
import kotlin.collections.ByteIterator;

/* compiled from: IOStreams.kt */
/* renamed from: kotlin.io.ByteStreamsKt$iterator$1 */
/* loaded from: classes.dex */
public final class ByteStreamsKt$iterator$1 extends ByteIterator {
    public final /* synthetic */ BufferedInputStream $this_iterator;

    /* renamed from: a */
    public int f40472a;

    /* renamed from: b */
    public boolean f40473b;

    /* renamed from: c */
    public boolean f40474c;

    @Override // kotlin.collections.ByteIterator
    /* renamed from: a */
    public byte mo3960a() {
        m3982c();
        if (!this.f40474c) {
            byte b = (byte) this.f40472a;
            this.f40473b = false;
            return b;
        }
        throw new NoSuchElementException("Input stream is over.");
    }

    /* renamed from: c */
    public final void m3982c() {
        if (!this.f40473b && !this.f40474c) {
            this.f40472a = this.$this_iterator.read();
            boolean z = true;
            this.f40473b = true;
            if (this.f40472a != -1) {
                z = false;
            }
            this.f40474c = z;
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        m3982c();
        return !this.f40474c;
    }
}
