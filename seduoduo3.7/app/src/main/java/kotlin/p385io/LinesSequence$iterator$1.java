package kotlin.p385io;

import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReadWrite.kt */
/* renamed from: kotlin.io.LinesSequence$iterator$1 */
/* loaded from: classes.dex */
public final class LinesSequence$iterator$1 implements Iterator<String>, KMarkers {

    /* renamed from: a */
    public String f40511a;

    /* renamed from: b */
    public boolean f40512b;
    public final /* synthetic */ ReadWrite this$0;

    public LinesSequence$iterator$1(ReadWrite linesSequence) {
        this.this$0 = linesSequence;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        BufferedReader bufferedReader;
        if (this.f40511a == null && !this.f40512b) {
            bufferedReader = this.this$0.f40510a;
            this.f40511a = bufferedReader.readLine();
            if (this.f40511a == null) {
                this.f40512b = true;
            }
        }
        return this.f40511a != null;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    @NotNull
    public String next() {
        if (hasNext()) {
            String str = this.f40511a;
            this.f40511a = null;
            Intrinsics.m3934a((Object) str);
            return str;
        }
        throw new NoSuchElementException();
    }
}
