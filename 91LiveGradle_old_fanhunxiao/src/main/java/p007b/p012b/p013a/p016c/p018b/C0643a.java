package p007b.p012b.p013a.p016c.p018b;

import com.koushikdutta.async.http.filter.ChunkedInputFilter;

/* access modifiers changed from: package-private */
/* renamed from: b.b.a.c.b.a */
public /* synthetic */ class C0643a {

    /* renamed from: a */
    public static final /* synthetic */ int[] f214a = new int[ChunkedInputFilter.State.values().length];

    /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|(3:11|12|14)) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0040 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0035 */
    static {
        f214a[ChunkedInputFilter.State.CHUNK_LEN.ordinal()] = 1;
        f214a[ChunkedInputFilter.State.CHUNK_LEN_CR.ordinal()] = 2;
        f214a[ChunkedInputFilter.State.CHUNK.ordinal()] = 3;
        f214a[ChunkedInputFilter.State.CHUNK_CR.ordinal()] = 4;
        f214a[ChunkedInputFilter.State.CHUNK_CRLF.ordinal()] = 5;
        try {
            f214a[ChunkedInputFilter.State.COMPLETE.ordinal()] = 6;
        } catch (NoSuchFieldError unused) {
        }
    }
}
