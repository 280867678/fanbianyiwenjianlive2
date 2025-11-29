package tencent.p057b6;

import java.util.NoSuchElementException;

/* renamed from: tencent.b6.o */
/* loaded from: classes.dex */
public interface MediaChunkIterator {

    /* renamed from: a */
    public static final MediaChunkIterator f5935a = new C1040a();

    /* compiled from: MediaChunkIterator.java */
    /* renamed from: tencent.b6.o$a */
    /* loaded from: classes.dex */
    public class C1040a implements MediaChunkIterator {
        @Override // tencent.p057b6.MediaChunkIterator
        /* renamed from: a */
        public long mo8138a() {
            throw new NoSuchElementException();
        }

        @Override // tencent.p057b6.MediaChunkIterator
        /* renamed from: b */
        public long mo8137b() {
            throw new NoSuchElementException();
        }

        @Override // tencent.p057b6.MediaChunkIterator
        public boolean next() {
            return false;
        }
    }

    /* renamed from: a */
    long mo8138a();

    /* renamed from: b */
    long mo8137b();

    boolean next();
}
