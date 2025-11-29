package b.b.a.c.b;

import com.koushikdutta.async.http.filter.ChunkedInputFilter;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public /* synthetic */ class a {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f78a = new int[ChunkedInputFilter.State.values().length];

    static {
        try {
            f78a[ChunkedInputFilter.State.CHUNK_LEN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f78a[ChunkedInputFilter.State.CHUNK_LEN_CR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f78a[ChunkedInputFilter.State.CHUNK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f78a[ChunkedInputFilter.State.CHUNK_CR.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f78a[ChunkedInputFilter.State.CHUNK_CRLF.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f78a[ChunkedInputFilter.State.COMPLETE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
