package kotlin.p507io;

import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import kotlin.sequences.AbstractC19710m;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0096\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m10020e = {"Lkotlin/io/LinesSequence;", "Lkotlin/sequences/Sequence;", "", "reader", "Ljava/io/BufferedReader;", "(Ljava/io/BufferedReader;)V", "iterator", "", "kotlin-stdlib"})
/* renamed from: kotlin.io.n */
/* loaded from: classes.dex */
public final class C19509n implements AbstractC19710m<String> {

    /* renamed from: a */
    private final BufferedReader f60080a;

    public C19509n(@AbstractC21186d BufferedReader reader) {
        C19563ae.m10736f(reader, "reader");
        this.f60080a = reader;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0017\n\u0000\n\u0002\u0010(\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\u0006\u001a\u00020\u0004H\u0096\u0002J\t\u0010\u0007\u001a\u00020\u0002H\u0096\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, m10020e = {"kotlin/io/LinesSequence$iterator$1", "", "", "done", "", "nextValue", "hasNext", "next", "kotlin-stdlib"})
    /* renamed from: kotlin.io.n$a */
    /* loaded from: classes.dex */
    public static final class C19510a implements Iterator<String>, AbstractC19550a {

        /* renamed from: b */
        private String f60082b;

        /* renamed from: c */
        private boolean f60083c;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        C19510a() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f60082b == null && !this.f60083c) {
                this.f60082b = C19509n.this.f60080a.readLine();
                if (this.f60082b == null) {
                    this.f60083c = true;
                }
            }
            return this.f60082b != null;
        }

        @AbstractC21186d
        /* renamed from: a */
        public String next() {
            if (hasNext()) {
                String str = this.f60082b;
                this.f60082b = null;
                if (str == null) {
                    C19563ae.m10770a();
                }
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    @Override // kotlin.sequences.AbstractC19710m
    @AbstractC21186d
    /* renamed from: a */
    public Iterator<String> mo9448a() {
        return new C19510a();
    }
}
