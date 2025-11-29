package okhttp3.internal.cache2;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.ByteString;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 :2\u00020\u0001:\u0002:;B3\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bJ\u000e\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\b\u00105\u001a\u0004\u0018\u00010\u0005J \u00106\u001a\u0002032\u0006\u00107\u001a\u00020\t2\u0006\u00104\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u0007H\u0002J\u0010\u00109\u001a\u0002032\u0006\u00104\u001a\u00020\u0007H\u0002R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0015R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u001eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u0006<"}, d2 = {"Lokhttp3/internal/cache2/Relay;", "", "file", "Ljava/io/RandomAccessFile;", "upstream", "Lokio/Source;", "upstreamPos", "", "metadata", "Lokio/ByteString;", "bufferMaxSize", "(Ljava/io/RandomAccessFile;Lokio/Source;JLokio/ByteString;J)V", "buffer", "Lokio/Buffer;", "getBuffer", "()Lokio/Buffer;", "getBufferMaxSize", "()J", "complete", "", "getComplete", "()Z", "setComplete", "(Z)V", "getFile", "()Ljava/io/RandomAccessFile;", "setFile", "(Ljava/io/RandomAccessFile;)V", "isClosed", "sourceCount", "", "getSourceCount", "()I", "setSourceCount", "(I)V", "getUpstream", "()Lokio/Source;", "setUpstream", "(Lokio/Source;)V", "upstreamBuffer", "getUpstreamBuffer", "getUpstreamPos", "setUpstreamPos", "(J)V", "upstreamReader", "Ljava/lang/Thread;", "getUpstreamReader", "()Ljava/lang/Thread;", "setUpstreamReader", "(Ljava/lang/Thread;)V", "commit", "", "upstreamSize", "newSource", "writeHeader", "prefix", "metadataSize", "writeMetadata", "Companion", "RelaySource", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Relay {
    public static final Companion Companion = new Companion();
    private static final long FILE_HEADER_SIZE = 32;
    @NotNull
    @JvmField
    public static final ByteString PREFIX_CLEAN = ByteString.Companion.encodeUtf8("OkHttp cache v1\n");
    @NotNull
    @JvmField
    public static final ByteString PREFIX_DIRTY = ByteString.Companion.encodeUtf8("OkHttp DIRTY :(\n");
    private static final int SOURCE_FILE = 2;
    private static final int SOURCE_UPSTREAM = 1;
    @NotNull
    private final Buffer buffer;
    private final long bufferMaxSize;
    private boolean complete;
    @Nullable
    private RandomAccessFile file;
    private final ByteString metadata;
    private int sourceCount;
    @Nullable
    private Source upstream;
    @NotNull
    private final Buffer upstreamBuffer;
    private long upstreamPos;
    @Nullable
    private Thread upstreamReader;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0004J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00068\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tXT¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lokhttp3/internal/cache2/Relay$Companion;", "", "()V", "FILE_HEADER_SIZE", "", "PREFIX_CLEAN", "Lokio/ByteString;", "PREFIX_DIRTY", "SOURCE_FILE", "", "SOURCE_UPSTREAM", "edit", "Lokhttp3/internal/cache2/Relay;", "file", "Ljava/io/File;", "upstream", "Lokio/Source;", "metadata", "bufferMaxSize", "read", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Relay edit(@NotNull File file, @NotNull Source source, @NotNull ByteString byteString, long j) throws IOException {
            Intrinsics.checkParameterIsNotNull(file, "file");
            Intrinsics.checkParameterIsNotNull(source, "upstream");
            Intrinsics.checkParameterIsNotNull(byteString, TtmlNode.TAG_METADATA);
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            File relay = new Relay(randomAccessFile, source, 0, byteString, j);
            randomAccessFile.setLength(null);
            relay.writeHeader(Relay.PREFIX_DIRTY, -1, -1);
            return relay;
        }

        @NotNull
        public final Relay read(@NotNull File file) throws IOException {
            Intrinsics.checkParameterIsNotNull(file, "file");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            FileChannel channel = randomAccessFile.getChannel();
            Intrinsics.checkExpressionValueIsNotNull(channel, "randomAccessFile.channel");
            file = new FileOperator(channel);
            Buffer buffer = new Buffer();
            file.read(0, buffer, 32);
            if ((Intrinsics.areEqual(buffer.readByteString((long) Relay.PREFIX_CLEAN.size()), Relay.PREFIX_CLEAN) ^ 1) == 0) {
                long readLong = buffer.readLong();
                long readLong2 = buffer.readLong();
                buffer = new Buffer();
                file.read(readLong + 32, buffer, readLong2);
                return new Relay(randomAccessFile, null, readLong, buffer.readByteString(), 0);
            }
            throw new IOException("unreadable cache file");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lokhttp3/internal/cache2/Relay$RelaySource;", "Lokio/Source;", "(Lokhttp3/internal/cache2/Relay;)V", "fileOperator", "Lokhttp3/internal/cache2/FileOperator;", "sourcePos", "", "timeout", "Lokio/Timeout;", "close", "", "read", "sink", "Lokio/Buffer;", "byteCount", "okhttp"}, k = 1, mv = {1, 1, 15})
    public final class RelaySource implements Source {
        private FileOperator fileOperator;
        private long sourcePos;
        private final Timeout timeout = new Timeout();

        public RelaySource() {
            Relay file = Relay.this.getFile();
            if (file == null) {
                Intrinsics.throwNpe();
            }
            file = file.getChannel();
            Intrinsics.checkExpressionValueIsNotNull(file, "file!!.channel");
            this.fileOperator = new FileOperator(file);
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public long read(@org.jetbrains.annotations.NotNull okio.Buffer r20, long r21) throws java.io.IOException {
            /*
            r19 = this;
            r1 = r19;
            r2 = r21;
            r0 = "sink";
            r5 = r20;
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0);
            r0 = r1.fileOperator;
            r4 = 1;
            if (r0 == 0) goto L_0x0012;
        L_0x0010:
            r0 = 1;
            goto L_0x0013;
        L_0x0012:
            r0 = 0;
        L_0x0013:
            if (r0 == 0) goto L_0x01c0;
        L_0x0015:
            r8 = okhttp3.internal.cache2.Relay.this;
            monitor-enter(r8);
        L_0x0018:
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x01bd }
            r6 = r0.getUpstreamPos();	 Catch:{ all -> 0x01bd }
            r9 = r1.sourcePos;	 Catch:{ all -> 0x01bd }
            r0 = 2;
            r11 = -1;
            r13 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1));
            if (r13 == 0) goto L_0x0065;
        L_0x0027:
            r4 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x01bd }
            r6 = r4.getUpstreamPos();	 Catch:{ all -> 0x01bd }
            r4 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x01bd }
            r4 = r4.getBuffer();	 Catch:{ all -> 0x01bd }
            r9 = r4.size();	 Catch:{ all -> 0x01bd }
            r6 = r6 - r9;
            r9 = r1.sourcePos;	 Catch:{ all -> 0x01bd }
            r4 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1));
            if (r4 >= 0) goto L_0x0040;
        L_0x003e:
            r4 = 2;
            goto L_0x0088;
        L_0x0040:
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x01bd }
            r9 = r0.getUpstreamPos();	 Catch:{ all -> 0x01bd }
            r11 = r1.sourcePos;	 Catch:{ all -> 0x01bd }
            r9 = r9 - r11;
            r9 = java.lang.Math.min(r2, r9);	 Catch:{ all -> 0x01bd }
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x01bd }
            r2 = r0.getBuffer();	 Catch:{ all -> 0x01bd }
            r3 = r1.sourcePos;	 Catch:{ all -> 0x01bd }
            r6 = r3 - r6;
            r3 = r20;
            r4 = r6;
            r6 = r9;
            r2.copyTo(r3, r4, r6);	 Catch:{ all -> 0x01bd }
            r2 = r1.sourcePos;	 Catch:{ all -> 0x01bd }
            r2 = r2 + r9;
            r1.sourcePos = r2;	 Catch:{ all -> 0x01bd }
            monitor-exit(r8);
            return r9;
        L_0x0065:
            r6 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x01bd }
            r6 = r6.getComplete();	 Catch:{ all -> 0x01bd }
            if (r6 == 0) goto L_0x006f;
        L_0x006d:
            monitor-exit(r8);
            return r11;
        L_0x006f:
            r6 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x01bd }
            r6 = r6.getUpstreamReader();	 Catch:{ all -> 0x01bd }
            if (r6 == 0) goto L_0x007f;
        L_0x0077:
            r0 = r1.timeout;	 Catch:{ all -> 0x01bd }
            r6 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x01bd }
            r0.waitUntilNotified(r6);	 Catch:{ all -> 0x01bd }
            goto L_0x0018;
        L_0x007f:
            r6 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x01bd }
            r7 = java.lang.Thread.currentThread();	 Catch:{ all -> 0x01bd }
            r6.setUpstreamReader(r7);	 Catch:{ all -> 0x01bd }
        L_0x0088:
            monitor-exit(r8);
            r8 = 32;
            if (r4 != r0) goto L_0x00b0;
        L_0x008d:
            r0 = okhttp3.internal.cache2.Relay.this;
            r6 = r0.getUpstreamPos();
            r10 = r1.sourcePos;
            r6 = r6 - r10;
            r10 = java.lang.Math.min(r2, r6);
            r2 = r1.fileOperator;
            if (r2 != 0) goto L_0x00a1;
        L_0x009e:
            kotlin.jvm.internal.Intrinsics.throwNpe();
        L_0x00a1:
            r3 = r1.sourcePos;
            r3 = r3 + r8;
            r5 = r20;
            r6 = r10;
            r2.read(r3, r5, r6);
            r2 = r1.sourcePos;
            r2 = r2 + r10;
            r1.sourcePos = r2;
            return r10;
        L_0x00b0:
            r10 = 0;
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019e }
            r0 = r0.getUpstream();	 Catch:{ all -> 0x019e }
            if (r0 != 0) goto L_0x00bc;
        L_0x00b9:
            kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x019e }
        L_0x00bc:
            r4 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019e }
            r4 = r4.getUpstreamBuffer();	 Catch:{ all -> 0x019e }
            r6 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019e }
            r6 = r6.getBufferMaxSize();	 Catch:{ all -> 0x019e }
            r14 = r0.read(r4, r6);	 Catch:{ all -> 0x019e }
            r0 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1));
            if (r0 != 0) goto L_0x00f9;
        L_0x00d0:
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019e }
            r2 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019e }
            r2 = r2.getUpstreamPos();	 Catch:{ all -> 0x019e }
            r0.commit(r2);	 Catch:{ all -> 0x019e }
            r2 = okhttp3.internal.cache2.Relay.this;
            monitor-enter(r2);
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x00f6 }
            r0.setUpstreamReader(r10);	 Catch:{ all -> 0x00f6 }
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x00f6 }
            if (r0 == 0) goto L_0x00ee;
        L_0x00e7:
            r0.notifyAll();	 Catch:{ all -> 0x00f6 }
            r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00f6 }
            monitor-exit(r2);
            return r11;
        L_0x00ee:
            r0 = new kotlin.TypeCastException;	 Catch:{ all -> 0x00f6 }
            r3 = "null cannot be cast to non-null type java.lang.Object";
            r0.<init>(r3);	 Catch:{ all -> 0x00f6 }
            throw r0;	 Catch:{ all -> 0x00f6 }
        L_0x00f6:
            r0 = move-exception;
            monitor-exit(r2);
            throw r0;
        L_0x00f9:
            r11 = java.lang.Math.min(r14, r2);	 Catch:{ all -> 0x019e }
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019e }
            r2 = r0.getUpstreamBuffer();	 Catch:{ all -> 0x019e }
            r6 = 0;
            r3 = r20;
            r4 = r6;
            r6 = r11;
            r2.copyTo(r3, r4, r6);	 Catch:{ all -> 0x019e }
            r2 = r1.sourcePos;	 Catch:{ all -> 0x019e }
            r2 = r2 + r11;
            r1.sourcePos = r2;	 Catch:{ all -> 0x019e }
            r13 = r1.fileOperator;	 Catch:{ all -> 0x019e }
            if (r13 != 0) goto L_0x0118;
        L_0x0115:
            kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x019e }
        L_0x0118:
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019e }
            r2 = r0.getUpstreamPos();	 Catch:{ all -> 0x019e }
            r2 = r2 + r8;
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019e }
            r0 = r0.getUpstreamBuffer();	 Catch:{ all -> 0x019e }
            r16 = r0.clone();	 Catch:{ all -> 0x019e }
            r4 = r14;
            r14 = r2;
            r17 = r4;
            r13.write(r14, r16, r17);	 Catch:{ all -> 0x019e }
            r2 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019e }
            monitor-enter(r2);	 Catch:{ all -> 0x019e }
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019b }
            r0 = r0.getBuffer();	 Catch:{ all -> 0x019b }
            r3 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019b }
            r3 = r3.getUpstreamBuffer();	 Catch:{ all -> 0x019b }
            r0.write(r3, r4);	 Catch:{ all -> 0x019b }
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019b }
            r0 = r0.getBuffer();	 Catch:{ all -> 0x019b }
            r6 = r0.size();	 Catch:{ all -> 0x019b }
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019b }
            r8 = r0.getBufferMaxSize();	 Catch:{ all -> 0x019b }
            r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1));
            if (r0 <= 0) goto L_0x0170;
        L_0x0156:
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019b }
            r0 = r0.getBuffer();	 Catch:{ all -> 0x019b }
            r3 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019b }
            r3 = r3.getBuffer();	 Catch:{ all -> 0x019b }
            r6 = r3.size();	 Catch:{ all -> 0x019b }
            r3 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019b }
            r8 = r3.getBufferMaxSize();	 Catch:{ all -> 0x019b }
            r6 = r6 - r8;
            r0.skip(r6);	 Catch:{ all -> 0x019b }
        L_0x0170:
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x019b }
            r6 = r0.getUpstreamPos();	 Catch:{ all -> 0x019b }
            r6 = r6 + r4;
            r0.setUpstreamPos(r6);	 Catch:{ all -> 0x019b }
            r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x019b }
            monitor-exit(r2);	 Catch:{ all -> 0x019e }
            r2 = okhttp3.internal.cache2.Relay.this;
            monitor-enter(r2);
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x0198 }
            r0.setUpstreamReader(r10);	 Catch:{ all -> 0x0198 }
            r0 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x0198 }
            if (r0 == 0) goto L_0x0190;
        L_0x0189:
            r0.notifyAll();	 Catch:{ all -> 0x0198 }
            r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0198 }
            monitor-exit(r2);
            return r11;
        L_0x0190:
            r0 = new kotlin.TypeCastException;	 Catch:{ all -> 0x0198 }
            r3 = "null cannot be cast to non-null type java.lang.Object";
            r0.<init>(r3);	 Catch:{ all -> 0x0198 }
            throw r0;	 Catch:{ all -> 0x0198 }
        L_0x0198:
            r0 = move-exception;
            monitor-exit(r2);
            throw r0;
        L_0x019b:
            r0 = move-exception;
            monitor-exit(r2);	 Catch:{ all -> 0x019e }
            throw r0;	 Catch:{ all -> 0x019e }
        L_0x019e:
            r0 = move-exception;
            r2 = okhttp3.internal.cache2.Relay.this;
            monitor-enter(r2);
            r3 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x01ba }
            r3.setUpstreamReader(r10);	 Catch:{ all -> 0x01ba }
            r3 = okhttp3.internal.cache2.Relay.this;	 Catch:{ all -> 0x01ba }
            if (r3 != 0) goto L_0x01b3;
        L_0x01ab:
            r0 = new kotlin.TypeCastException;	 Catch:{ all -> 0x01ba }
            r3 = "null cannot be cast to non-null type java.lang.Object";
            r0.<init>(r3);	 Catch:{ all -> 0x01ba }
            throw r0;	 Catch:{ all -> 0x01ba }
        L_0x01b3:
            r3.notifyAll();	 Catch:{ all -> 0x01ba }
            r3 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x01ba }
            monitor-exit(r2);
            throw r0;
        L_0x01ba:
            r0 = move-exception;
            monitor-exit(r2);
            throw r0;
        L_0x01bd:
            r0 = move-exception;
            monitor-exit(r8);
            throw r0;
        L_0x01c0:
            r0 = new java.lang.IllegalStateException;
            r2 = "Check failed.";
            r2 = r2.toString();
            r0.<init>(r2);
            goto L_0x01cd;
        L_0x01cc:
            throw r0;
        L_0x01cd:
            goto L_0x01cc;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache2.Relay.RelaySource.read(okio.Buffer, long):long");
        }

        @NotNull
        public Timeout timeout() {
            return this.timeout;
        }

        public void close() throws IOException {
            if (this.fileOperator != null) {
                Closeable closeable = null;
                this.fileOperator = null;
                synchronized (Relay.this) {
                    Relay relay = Relay.this;
                    relay.setSourceCount(relay.getSourceCount() - 1);
                    if (Relay.this.getSourceCount() == 0) {
                        RandomAccessFile file = Relay.this.getFile();
                        Relay.this.setFile(null);
                        closeable = file;
                    }
                    Unit unit = Unit.INSTANCE;
                }
                if (closeable != null) {
                    Util.closeQuietly(closeable);
                }
            }
        }
    }

    private Relay(RandomAccessFile randomAccessFile, Source source, long j, ByteString byteString, long j2) {
        this.file = randomAccessFile;
        this.upstream = source;
        this.upstreamPos = j;
        this.metadata = byteString;
        this.bufferMaxSize = j2;
        this.upstreamBuffer = new Buffer();
        this.complete = this.upstream == null ? true : null;
        this.buffer = new Buffer();
    }

    @Nullable
    public final RandomAccessFile getFile() {
        return this.file;
    }

    public final void setFile(@Nullable RandomAccessFile randomAccessFile) {
        this.file = randomAccessFile;
    }

    @Nullable
    public final Source getUpstream() {
        return this.upstream;
    }

    public final void setUpstream(@Nullable Source source) {
        this.upstream = source;
    }

    public final long getUpstreamPos() {
        return this.upstreamPos;
    }

    public final void setUpstreamPos(long j) {
        this.upstreamPos = j;
    }

    public final long getBufferMaxSize() {
        return this.bufferMaxSize;
    }

    @Nullable
    public final Thread getUpstreamReader() {
        return this.upstreamReader;
    }

    public final void setUpstreamReader(@Nullable Thread thread) {
        this.upstreamReader = thread;
    }

    @NotNull
    public final Buffer getUpstreamBuffer() {
        return this.upstreamBuffer;
    }

    public final boolean getComplete() {
        return this.complete;
    }

    public final void setComplete(boolean z) {
        this.complete = z;
    }

    @NotNull
    public final Buffer getBuffer() {
        return this.buffer;
    }

    public final int getSourceCount() {
        return this.sourceCount;
    }

    public final void setSourceCount(int i) {
        this.sourceCount = i;
    }

    public final boolean isClosed() {
        return this.file == null;
    }

    private final void writeHeader(ByteString byteString, long j, long j2) throws IOException {
        Buffer buffer = new Buffer();
        buffer.write(byteString);
        buffer.writeLong(j);
        buffer.writeLong(j2);
        if ((buffer.size() == 32 ? true : null) != null) {
            byteString = this.file;
            if (byteString == null) {
                Intrinsics.throwNpe();
            }
            byteString = byteString.getChannel();
            Intrinsics.checkExpressionValueIsNotNull(byteString, "file!!.channel");
            new FileOperator(byteString).write(0, buffer, 32);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private final void writeMetadata(long j) throws IOException {
        Buffer buffer = new Buffer();
        buffer.write(this.metadata);
        RandomAccessFile randomAccessFile = this.file;
        if (randomAccessFile == null) {
            Intrinsics.throwNpe();
        }
        FileChannel channel = randomAccessFile.getChannel();
        Intrinsics.checkExpressionValueIsNotNull(channel, "file!!.channel");
        new FileOperator(channel).write(32 + j, buffer, (long) this.metadata.size());
    }

    public final void commit(long j) throws IOException {
        writeMetadata(j);
        RandomAccessFile randomAccessFile = this.file;
        if (randomAccessFile == null) {
            Intrinsics.throwNpe();
        }
        randomAccessFile.getChannel().force(false);
        writeHeader(PREFIX_CLEAN, j, (long) this.metadata.size());
        j = this.file;
        if (j == null) {
            Intrinsics.throwNpe();
        }
        j.getChannel().force(false);
        synchronized (this) {
            this.complete = 1;
            j = Unit.INSTANCE;
        }
        Closeable closeable = this.upstream;
        if (closeable != null) {
            Util.closeQuietly(closeable);
        }
        this.upstream = 0;
    }

    @NotNull
    public final ByteString metadata() {
        return this.metadata;
    }

    @Nullable
    public final Source newSource() {
        synchronized (this) {
            if (this.file == null) {
                return null;
            }
            this.sourceCount++;
            return new RelaySource();
        }
    }
}
