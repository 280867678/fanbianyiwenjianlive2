package tencent.p274i2;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import tencent.p085c2.Glide;
import tencent.p085c2.Priority;
import tencent.p212g2.DataSource;
import tencent.p243h2.DataFetcher;

/* renamed from: tencent.i2.b */
/* loaded from: classes.dex */
public class ThumbFetcher implements DataFetcher<InputStream> {

    /* renamed from: a */
    public final Uri f10494a;

    /* renamed from: b */
    public final ThumbnailStreamOpener f10495b;

    /* renamed from: c */
    public InputStream f10496c;

    /* compiled from: ThumbFetcher.java */
    /* renamed from: tencent.i2.b$a */
    /* loaded from: classes.dex */
    public static class C2353a implements ThumbnailQuery {

        /* renamed from: b */
        public static final String[] f10497b = {"_data"};

        /* renamed from: a */
        public final ContentResolver f10498a;

        public C2353a(ContentResolver contentResolver) {
            this.f10498a = contentResolver;
        }

        @Override // tencent.p274i2.ThumbnailQuery
        /* renamed from: a */
        public Cursor mo8207a(Uri uri) {
            return this.f10498a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f10497b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* compiled from: ThumbFetcher.java */
    /* renamed from: tencent.i2.b$b */
    /* loaded from: classes.dex */
    public static class C2354b implements ThumbnailQuery {

        /* renamed from: b */
        public static final String[] f10499b = {"_data"};

        /* renamed from: a */
        public final ContentResolver f10500a;

        public C2354b(ContentResolver contentResolver) {
            this.f10500a = contentResolver;
        }

        @Override // tencent.p274i2.ThumbnailQuery
        /* renamed from: a */
        public Cursor mo8207a(Uri uri) {
            return this.f10500a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f10499b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public ThumbFetcher(Uri uri, ThumbnailStreamOpener dVar) {
        this.f10494a = uri;
        this.f10495b = dVar;
    }

    /* renamed from: c */
    public static ThumbFetcher m8209c(Context context, Uri uri, ThumbnailQuery cVar) {
        return new ThumbFetcher(uri, new ThumbnailStreamOpener(Glide.m9552b(context).f6420d.m9544e(), cVar, Glide.m9552b(context).f6421e, context.getContentResolver()));
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: a */
    public Class<InputStream> mo102a() {
        return InputStream.class;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: b */
    public void mo101b() {
        InputStream inputStream = this.f10496c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
        if (r6 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
        if (r6 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
        r7 = null;
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: TypeSearchVarInfo not found in map for var: r5v2 java.lang.Object
    	at jadx.core.dex.visitors.typeinference.TypeSearchState.getVarInfo(TypeSearchState.java:34)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.lambda$resolveIndependentVariables$1(TypeSearch.java:174)
    	at java.util.stream.MatchOps$1MatchSink.accept(MatchOps.java:90)
    	at java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1382)
    	at java.util.stream.ReferencePipeline$Head.forEach(ReferencePipeline.java:580)
    	at java.util.stream.ReferencePipeline$7$1.accept(ReferencePipeline.java:270)
    	at java.util.ArrayList$ArrayListSpliterator.tryAdvance(ArrayList.java:1359)
    	at java.util.stream.ReferencePipeline.forEachWithCancel(ReferencePipeline.java:126)
    	at java.util.stream.AbstractPipeline.copyIntoWithCancel(AbstractPipeline.java:498)
    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:485)
    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:471)
    	at java.util.stream.MatchOps$MatchOp.evaluateSequential(MatchOps.java:230)
    	at java.util.stream.MatchOps$MatchOp.evaluateSequential(MatchOps.java:196)
    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.util.stream.ReferencePipeline.allMatch(ReferencePipeline.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.resolveIndependentVariables(TypeSearch.java:174)
    	at java.util.ArrayList.forEach(ArrayList.java:1257)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:63)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runMultiVariableSearch(TypeInferenceVisitor.java:158)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:109)
     */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00f2: MOVE  (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:55:0x00f2 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable, java.io.IOException] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.InputStream m8208d() {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p274i2.ThumbFetcher.m8208d():java.io.InputStream");
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super InputStream> aVar) {
        try {
            InputStream d = m8208d();
            this.f10496c = d;
            aVar.mo6886d(d);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
            }
            aVar.mo6887c(e);
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }
}
