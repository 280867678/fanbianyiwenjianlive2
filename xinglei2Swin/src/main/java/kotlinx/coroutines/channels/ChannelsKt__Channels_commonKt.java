package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.ObsoleteCoroutinesApi;
import kotlinx.coroutines.channels.ReceiveChannel.DefaultImpls;
import kotlinx.coroutines.selects.SelectClause1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ø\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\b\u0011\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0006\u001aJ\u0010\u0002\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003j\u0002`\t2\u001a\u0010\n\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\f0\u000b\"\u0006\u0012\u0002\b\u00030\fH\u0007¢\u0006\u0002\u0010\r\u001a5\u0010\u000e\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a!\u0010\u0013\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a5\u0010\u0013\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aY\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u0016\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u0004\b\u0002\u0010\u0018*\b\u0012\u0004\u0012\u0002H\u00100\f2\u001e\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u0002H\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u001a0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aG\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00100\u0016\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aa\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u0016\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u0004\b\u0002\u0010\u0018*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u00032\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00180\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u001e\u001a]\u0010\u001f\u001a\u0002H \"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u0018\b\u0002\u0010 *\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0017\u0012\u0006\b\u0000\u0012\u0002H\u00100!*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002H 2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u0003HHø\u0001\u0000¢\u0006\u0002\u0010#\u001aw\u0010\u001f\u001a\u0002H \"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u0004\b\u0002\u0010\u0018\"\u0018\b\u0003\u0010 *\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0017\u0012\u0006\b\u0000\u0012\u0002H\u00180!*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002H 2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u00032\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00180\u0003HHø\u0001\u0000¢\u0006\u0002\u0010$\u001ao\u0010%\u001a\u0002H \"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u0004\b\u0002\u0010\u0018\"\u0018\b\u0003\u0010 *\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0017\u0012\u0006\b\u0000\u0012\u0002H\u00180!*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002H 2\u001e\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u0002H\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u001a0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010#\u001a\u001a\u0010&\u001a\u00020\b*\u0006\u0012\u0002\b\u00030\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0001\u001aC\u0010'\u001a\u0002H(\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100)2\u001d\u0010*\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100\f\u0012\u0004\u0012\u0002H(0\u0003¢\u0006\u0002\b+H\b¢\u0006\u0002\u0010,\u001aC\u0010'\u001a\u0002H(\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100\f2\u001d\u0010*\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100\f\u0012\u0004\u0012\u0002H(0\u0003¢\u0006\u0002\b+H\b¢\u0006\u0002\u0010-\u001a5\u0010.\u001a\u00020\b\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100)2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\b0\u0003HHø\u0001\u0000¢\u0006\u0002\u00100\u001a5\u0010.\u001a\u00020\b\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\b0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a;\u00101\u001a\u00020\b\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0018\u0010/\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001002\u0012\u0004\u0012\u00020\b0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a1\u00103\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003j\u0002`\t*\u0006\u0012\u0002\b\u00030\fH\u0007\u001a!\u00104\u001a\u000205\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a5\u00104\u001a\u000205\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a\u001e\u00106\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0007\u001aZ\u00107\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092\"\u0010:\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001a0\u0010?\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010@\u001a\u0002052\b\b\u0002\u00108\u001a\u000209H\u0007\u001aT\u0010A\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001a)\u0010B\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010C\u001a\u000205H@ø\u0001\u0000¢\u0006\u0002\u0010D\u001a=\u0010E\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010C\u001a\u0002052\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u0002H\u00100\u0003HHø\u0001\u0000¢\u0006\u0002\u0010G\u001a+\u0010H\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010C\u001a\u000205H@ø\u0001\u0000¢\u0006\u0002\u0010D\u001aT\u0010I\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001ai\u0010J\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u00020927\u0010\u0011\u001a3\b\u0001\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0<\u0012\u0006\u0012\u0004\u0018\u00010=0KH\u0007ø\u0001\u0000¢\u0006\u0002\u0010L\u001ad\u0010M\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0010\b\u0001\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H\u00100O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2'\u0010\u0011\u001a#\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0;HHø\u0001\u0000¢\u0006\u0002\u0010P\u001ab\u0010M\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u000e\b\u0001\u0010N*\b\u0012\u0004\u0012\u0002H\u00100Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2'\u0010\u0011\u001a#\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0;HHø\u0001\u0000¢\u0006\u0002\u0010R\u001aT\u0010S\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001a$\u0010T\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\b\b\u0000\u0010\u0010*\u00020=*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00100\fH\u0007\u001aA\u0010U\u001a\u0002HN\"\b\b\u0000\u0010\u0010*\u00020=\"\u0010\b\u0001\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H\u00100O*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00100\f2\u0006\u0010\"\u001a\u0002HNH@ø\u0001\u0000¢\u0006\u0002\u0010V\u001a?\u0010U\u001a\u0002HN\"\b\b\u0000\u0010\u0010*\u00020=\"\u000e\b\u0001\u0010N*\b\u0012\u0004\u0012\u0002H\u00100Q*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00100\f2\u0006\u0010\"\u001a\u0002HNH@ø\u0001\u0000¢\u0006\u0002\u0010W\u001aO\u0010X\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0010\b\u0001\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H\u00100O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010Y\u001aM\u0010X\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u000e\b\u0001\u0010N*\b\u0012\u0004\u0012\u0002H\u00100Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010Z\u001aO\u0010[\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0010\b\u0001\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H\u00100O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010Y\u001aM\u0010[\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u000e\b\u0001\u0010N*\b\u0012\u0004\u0012\u0002H\u00100Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010Z\u001a7\u0010\\\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a7\u0010]\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a!\u0010^\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a5\u0010^\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a#\u0010_\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a7\u0010_\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a`\u0010`\u001a\b\u0012\u0004\u0012\u0002H(0\f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092(\u0010\u0019\u001a$\b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H(0\f0<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001aX\u0010a\u001a\u0002H(\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010b\u001a\u0002H(2'\u0010c\u001a#\u0012\u0013\u0012\u0011H(¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(d\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0;HHø\u0001\u0000¢\u0006\u0002\u0010e\u001am\u0010f\u001a\u0002H(\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010b\u001a\u0002H(2<\u0010c\u001a8\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0013\u0012\u0011H(¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(d\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0KHHø\u0001\u0000¢\u0006\u0002\u0010g\u001aM\u0010h\u001a\u0014\u0012\u0004\u0012\u0002H\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100i0\u0016\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001ag\u0010h\u001a\u0014\u0012\u0004\u0012\u0002H\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180i0\u0016\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u0004\b\u0002\u0010\u0018*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u00032\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00180\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u001e\u001aa\u0010j\u001a\u0002H \"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u001c\b\u0002\u0010 *\u0016\u0012\u0006\b\u0000\u0012\u0002H\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100k0!*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002H 2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u0003HHø\u0001\u0000¢\u0006\u0002\u0010#\u001a{\u0010j\u001a\u0002H \"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u0004\b\u0002\u0010\u0018\"\u001c\b\u0003\u0010 *\u0016\u0012\u0006\b\u0000\u0012\u0002H\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180k0!*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002H 2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u00032\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00180\u0003HHø\u0001\u0000¢\u0006\u0002\u0010$\u001a)\u0010l\u001a\u000205\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010m\u001a\u0002H\u0010H@ø\u0001\u0000¢\u0006\u0002\u0010n\u001a5\u0010o\u001a\u000205\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a5\u0010p\u001a\u000205\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a!\u0010q\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a5\u0010q\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a)\u0010r\u001a\u000205\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010m\u001a\u0002H\u0010H@ø\u0001\u0000¢\u0006\u0002\u0010n\u001a#\u0010s\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a7\u0010s\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aZ\u0010t\u001a\b\u0012\u0004\u0012\u0002H(0\f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H(0<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001ao\u0010u\u001a\b\u0012\u0004\u0012\u0002H(0\f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u00020927\u0010\u0019\u001a3\b\u0001\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H(0<\u0012\u0006\u0012\u0004\u0018\u00010=0KH\u0007ø\u0001\u0000¢\u0006\u0002\u0010L\u001au\u0010v\u001a\b\u0012\u0004\u0012\u0002H(0\f\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010(*\u00020=*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u00020929\u0010\u0019\u001a5\b\u0001\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H(0<\u0012\u0006\u0012\u0004\u0018\u00010=0KH\u0007ø\u0001\u0000¢\u0006\u0002\u0010L\u001ap\u0010w\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010(*\u00020=\"\u0010\b\u0002\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H(0O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2)\u0010\u0019\u001a%\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\u0006\u0012\u0004\u0018\u0001H(0;HHø\u0001\u0000¢\u0006\u0002\u0010P\u001an\u0010w\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010(*\u00020=\"\u000e\b\u0002\u0010N*\b\u0012\u0004\u0012\u0002H(0Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2)\u0010\u0019\u001a%\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\u0006\u0012\u0004\u0018\u0001H(0;HHø\u0001\u0000¢\u0006\u0002\u0010R\u001aj\u0010x\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(\"\u0010\b\u0002\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H(0O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2'\u0010\u0019\u001a#\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0;HHø\u0001\u0000¢\u0006\u0002\u0010P\u001ah\u0010x\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(\"\u000e\b\u0002\u0010N*\b\u0012\u0004\u0012\u0002H(0Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2'\u0010\u0019\u001a#\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0;HHø\u0001\u0000¢\u0006\u0002\u0010R\u001a`\u0010y\u001a\b\u0012\u0004\u0012\u0002H(0\f\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010(*\u00020=*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092$\u0010\u0019\u001a \b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H(0<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001a[\u0010z\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010(*\u00020=\"\u0010\b\u0002\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H(0O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u0002H\u0010\u0012\u0006\u0012\u0004\u0018\u0001H(0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010Y\u001aY\u0010z\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010(*\u00020=\"\u000e\b\u0002\u0010N*\b\u0012\u0004\u0012\u0002H(0Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u0002H\u0010\u0012\u0006\u0012\u0004\u0018\u0001H(0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010Z\u001aU\u0010{\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(\"\u0010\b\u0002\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H(0O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010Y\u001aS\u0010{\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(\"\u000e\b\u0002\u0010N*\b\u0012\u0004\u0012\u0002H(0Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010Z\u001aG\u0010|\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010\"\u000e\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H(0}*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aB\u0010~\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u001c\u0010\u001a\u0018\u0012\u0006\b\u0000\u0012\u0002H\u00100\u0001j\u000b\u0012\u0006\b\u0000\u0012\u0002H\u0010`\u0001H@ø\u0001\u0000¢\u0006\u0003\u0010\u0001\u001aH\u0010\u0001\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010\"\u000e\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H(0}*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aC\u0010\u0001\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u001c\u0010\u001a\u0018\u0012\u0006\b\u0000\u0012\u0002H\u00100\u0001j\u000b\u0012\u0006\b\u0000\u0012\u0002H\u0010`\u0001H@ø\u0001\u0000¢\u0006\u0003\u0010\u0001\u001a\"\u0010\u0001\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a6\u0010\u0001\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a&\u0010\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001H\u00100\u0001\"\b\b\u0000\u0010\u0010*\u00020=*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0007\u001aN\u0010\u0001\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100i\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100i0\u001a\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a(\u0010\u0001\u001a\u0004\u0018\u0001H\u0010\"\b\b\u0000\u0010\u0010*\u00020=*\b\u0012\u0004\u0012\u0002H\u00100\fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a[\u0010\u0001\u001a\u0003H\u0001\"\u0005\b\u0000\u0010\u0001\"\t\b\u0001\u0010\u0010*\u0003H\u0001*\b\u0012\u0004\u0012\u0002H\u00100\f2)\u0010c\u001a%\u0012\u0014\u0012\u0012H\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(d\u0012\u0004\u0012\u0002H\u0010\u0012\u0005\u0012\u0003H\u00010;HHø\u0001\u0000¢\u0006\u0003\u0010\u0001\u001ap\u0010\u0001\u001a\u0003H\u0001\"\u0005\b\u0000\u0010\u0001\"\t\b\u0001\u0010\u0010*\u0003H\u0001*\b\u0012\u0004\u0012\u0002H\u00100\f2>\u0010c\u001a:\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0014\u0012\u0012H\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(d\u0012\u0004\u0012\u0002H\u0010\u0012\u0005\u0012\u0003H\u00010KHHø\u0001\u0000¢\u0006\u0003\u0010\u0001\u001a%\u0010\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\b\b\u0000\u0010\u0010*\u00020=*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00100\fH\u0007\u001a\"\u0010\u0001\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a6\u0010\u0001\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a$\u0010\u0001\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a8\u0010\u0001\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a6\u0010\u0001\u001a\u000205\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002050\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a8\u0010\u0001\u001a\u00030\u0001\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0013\u0010:\u001a\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\u0005\u0012\u00030\u00010\u0003HHø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a1\u0010\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010@\u001a\u0002052\b\b\u0002\u00108\u001a\u000209H\u0007\u001aU\u0010\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001a:\u0010\u0001\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u000e\b\u0001\u0010N*\b\u0012\u0004\u0012\u0002H\u00100Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HNH@ø\u0001\u0000¢\u0006\u0002\u0010W\u001a<\u0010\u0001\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0010\b\u0001\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H\u00100O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HNH@ø\u0001\u0000¢\u0006\u0002\u0010V\u001a(\u0010\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00100i\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a@\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u0016\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u0018*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u001a0\fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001aW\u0010\u0001\u001a\u0002H \"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u0018\"\u0018\b\u0002\u0010 *\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0017\u0012\u0006\b\u0000\u0012\u0002H\u00180!*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u001a0\f2\u0006\u0010\"\u001a\u0002H H@ø\u0001\u0000¢\u0006\u0003\u0010\u0001\u001a(\u0010\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00100k\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a)\u0010\u0001\u001a\t\u0012\u0004\u0012\u0002H\u00100\u0001\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a)\u0010\u0001\u001a\t\u0012\u0004\u0012\u0002H\u00100 \u0001\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a/\u0010¡\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u0010020\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u000209H\u0007\u001aA\u0010¢\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0\u001a0\f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100\f2\r\u0010£\u0001\u001a\b\u0012\u0004\u0012\u0002H(0\fH\u0004\u001a~\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00180\f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(\"\u0004\b\u0002\u0010\u0018*\b\u0012\u0004\u0012\u0002H\u00100\f2\r\u0010£\u0001\u001a\b\u0012\u0004\u0012\u0002H(0\f2\b\b\u0002\u00108\u001a\u00020928\u0010\u0019\u001a4\u0012\u0014\u0012\u0012H\u0010¢\u0006\r\b\u0005\u0012\t\b\u0006\u0012\u0005\b\b(¤\u0001\u0012\u0014\u0012\u0012H(¢\u0006\r\b\u0005\u0012\t\b\u0006\u0012\u0005\b\b(¥\u0001\u0012\u0004\u0012\u0002H\u00180;H\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\u0002\u0004\n\u0002\b\u0019¨\u0006¦\u0001"}, d2 = {"DEFAULT_CLOSE_MESSAGE", "", "consumesAll", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "", "Lkotlinx/coroutines/CompletionHandler;", "channels", "", "Lkotlinx/coroutines/channels/ReceiveChannel;", "([Lkotlinx/coroutines/channels/ReceiveChannel;)Lkotlin/jvm/functions/Function1;", "all", "", "E", "predicate", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "any", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "associate", "", "K", "V", "transform", "Lkotlin/Pair;", "associateBy", "keySelector", "valueTransform", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "associateByTo", "M", "", "destination", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "associateTo", "cancelConsumed", "consume", "R", "Lkotlinx/coroutines/channels/BroadcastChannel;", "block", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/channels/BroadcastChannel;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "consumeEach", "action", "(Lkotlinx/coroutines/channels/BroadcastChannel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeEachIndexed", "Lkotlin/collections/IndexedValue;", "consumes", "count", "", "distinct", "distinctBy", "context", "Lkotlin/coroutines/CoroutineContext;", "selector", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/ReceiveChannel;", "drop", "n", "dropWhile", "elementAt", "index", "(Lkotlinx/coroutines/channels/ReceiveChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "elementAtOrElse", "defaultValue", "(Lkotlinx/coroutines/channels/ReceiveChannel;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "elementAtOrNull", "filter", "filterIndexed", "Lkotlin/Function3;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/channels/ReceiveChannel;", "filterIndexedTo", "C", "", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Collection;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/SendChannel;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filterNot", "filterNotNull", "filterNotNullTo", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filterNotTo", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filterTo", "find", "findLast", "first", "firstOrNull", "flatMap", "fold", "initial", "operation", "acc", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foldIndexed", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "groupBy", "", "groupByTo", "", "indexOf", "element", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "indexOfFirst", "indexOfLast", "last", "lastIndexOf", "lastOrNull", "map", "mapIndexed", "mapIndexedNotNull", "mapIndexedNotNullTo", "mapIndexedTo", "mapNotNull", "mapNotNullTo", "mapTo", "maxBy", "", "maxWith", "comparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Comparator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "minBy", "minWith", "none", "onReceiveOrNull", "Lkotlinx/coroutines/selects/SelectClause1;", "partition", "receiveOrNull", "reduce", "S", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reduceIndexed", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requireNoNulls", "single", "singleOrNull", "sumBy", "sumByDouble", "", "take", "takeWhile", "toChannel", "toCollection", "toList", "toMap", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toMutableList", "toMutableSet", "", "toSet", "", "withIndex", "zip", "other", "a", "b", "kotlinx-coroutines-core"}, k = 5, mv = {1, 1, 16}, xs = "kotlinx/coroutines/channels/ChannelsKt")
final /* synthetic */ class ChannelsKt__Channels_commonKt {
    @ObsoleteCoroutinesApi
    public static final <E, R> R consume(@NotNull BroadcastChannel<E> broadcastChannel, @NotNull Function1<? super ReceiveChannel<? extends E>, ? extends R> function1) {
        ReceiveChannel openSubscription = broadcastChannel.openSubscription();
        try {
            function1 = function1.invoke(openSubscription);
            return function1;
        } finally {
            InlineMarker.finallyStart(1);
            DefaultImpls.cancel$default(openSubscription, null, 1, null);
            InlineMarker.finallyEnd(1);
        }
    }

    @Nullable
    @ExperimentalCoroutinesApi
    public static final <E> Object receiveOrNull(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super E> continuation) {
        if (receiveChannel != null) {
            return receiveChannel.receiveOrNull(continuation);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E?>");
    }

    @NotNull
    @ExperimentalCoroutinesApi
    public static final <E> SelectClause1<E> onReceiveOrNull(@NotNull ReceiveChannel<? extends E> receiveChannel) {
        if (receiveChannel != null) {
            return receiveChannel.getOnReceiveOrNull();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E?>");
    }

    @org.jetbrains.annotations.Nullable
    @kotlinx.coroutines.ObsoleteCoroutinesApi
    public static final <E> java.lang.Object consumeEach(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.BroadcastChannel<E> r9, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, kotlin.Unit> r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r11 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r11;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$1;
        r0.<init>(r11);
    L_0x0018:
        r11 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 0;
        r4 = 1;
        if (r2 == 0) goto L_0x004f;
    L_0x0024:
        if (r2 != r4) goto L_0x0047;
    L_0x0026:
        r9 = r0.L$5;
        r9 = (kotlinx.coroutines.channels.ChannelIterator) r9;
        r10 = r0.L$4;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r2 = r0.L$3;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r5 = r0.L$2;
        r5 = (kotlinx.coroutines.channels.BroadcastChannel) r5;
        r6 = r0.L$1;
        r6 = (kotlin.jvm.functions.Function1) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.BroadcastChannel) r7;
        kotlin.ResultKt.throwOnFailure(r11);	 Catch:{ all -> 0x0097 }
        r8 = r5;
        r5 = r10;
        r10 = r7;
        r7 = r1;
        r1 = r8;
        goto L_0x0079;
    L_0x0047:
        r9 = new java.lang.IllegalStateException;
        r10 = "call to 'resume' before 'invoke' with coroutine";
        r9.<init>(r10);
        throw r9;
    L_0x004f:
        kotlin.ResultKt.throwOnFailure(r11);
        r2 = r9.openSubscription();
        r11 = r2.iterator();	 Catch:{ all -> 0x0097 }
        r6 = r1;	 Catch:{ all -> 0x0097 }
        r5 = r2;	 Catch:{ all -> 0x0097 }
        r1 = r9;	 Catch:{ all -> 0x0097 }
        r9 = r11;	 Catch:{ all -> 0x0097 }
        r11 = r10;	 Catch:{ all -> 0x0097 }
        r10 = r1;	 Catch:{ all -> 0x0097 }
    L_0x0060:
        r0.L$0 = r10;	 Catch:{ all -> 0x0097 }
        r0.L$1 = r11;	 Catch:{ all -> 0x0097 }
        r0.L$2 = r1;	 Catch:{ all -> 0x0097 }
        r0.L$3 = r2;	 Catch:{ all -> 0x0097 }
        r0.L$4 = r5;	 Catch:{ all -> 0x0097 }
        r0.L$5 = r9;	 Catch:{ all -> 0x0097 }
        r0.label = r4;	 Catch:{ all -> 0x0097 }
        r7 = r9.hasNext(r0);	 Catch:{ all -> 0x0097 }
        if (r7 != r6) goto L_0x0075;	 Catch:{ all -> 0x0097 }
    L_0x0074:
        return r6;	 Catch:{ all -> 0x0097 }
    L_0x0075:
        r8 = r6;	 Catch:{ all -> 0x0097 }
        r6 = r11;	 Catch:{ all -> 0x0097 }
        r11 = r7;	 Catch:{ all -> 0x0097 }
        r7 = r8;	 Catch:{ all -> 0x0097 }
    L_0x0079:
        r11 = (java.lang.Boolean) r11;	 Catch:{ all -> 0x0097 }
        r11 = r11.booleanValue();	 Catch:{ all -> 0x0097 }
        if (r11 == 0) goto L_0x008b;	 Catch:{ all -> 0x0097 }
    L_0x0081:
        r11 = r9.next();	 Catch:{ all -> 0x0097 }
        r6.invoke(r11);	 Catch:{ all -> 0x0097 }
        r11 = r6;	 Catch:{ all -> 0x0097 }
        r6 = r7;	 Catch:{ all -> 0x0097 }
        goto L_0x0060;	 Catch:{ all -> 0x0097 }
    L_0x008b:
        r9 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0097 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ReceiveChannel.DefaultImpls.cancel$default(r2, r3, r4, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        return r9;
    L_0x0097:
        r9 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ReceiveChannel.DefaultImpls.cancel$default(r2, r3, r4, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x00a3;
    L_0x00a2:
        throw r9;
    L_0x00a3:
        goto L_0x00a2;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.consumeEach(kotlinx.coroutines.channels.BroadcastChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final Function1<Throwable, Unit> consumes(@NotNull ReceiveChannel<?> receiveChannel) {
        return new ChannelsKt__Channels_commonKt$consumes$1(receiveChannel);
    }

    @PublishedApi
    public static final void cancelConsumed(@NotNull ReceiveChannel<?> receiveChannel, @Nullable Throwable th) {
        CancellationException cancellationException = null;
        if (th != null) {
            if (th instanceof CancellationException) {
                cancellationException = th;
            }
            cancellationException = cancellationException;
            if (cancellationException == null) {
                cancellationException = ExceptionsKt.CancellationException("Channel was consumed, consumer had failed", th);
            }
        }
        receiveChannel.cancel(cancellationException);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final Function1<Throwable, Unit> consumesAll(@NotNull ReceiveChannel<?>... receiveChannelArr) {
        return new ChannelsKt__Channels_commonKt$consumesAll$1(receiveChannelArr);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlinx.coroutines.ExperimentalCoroutinesApi
    public static final <E, R> R consume(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r2, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlinx.coroutines.channels.ReceiveChannel<? extends E>, ? extends R> r3) {
        /*
        r0 = 1;
        r3 = r3.invoke(r2);	 Catch:{ all -> 0x0010 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r1 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r3;
    L_0x0010:
        r3 = move-exception;
        throw r3;	 Catch:{ all -> 0x0012 }
    L_0x0012:
        r1 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.consume(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1):R");
    }

    @org.jetbrains.annotations.Nullable
    @kotlinx.coroutines.ExperimentalCoroutinesApi
    public static final <E> java.lang.Object consumeEach(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, kotlin.Unit> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r10 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$3;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r10;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$3;
        r0.<init>(r10);
    L_0x0018:
        r10 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0051;
    L_0x0023:
        if (r2 != r3) goto L_0x0049;
    L_0x0025:
        r8 = r0.L$5;
        r8 = (kotlinx.coroutines.channels.ChannelIterator) r8;
        r9 = r0.L$4;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r2 = r0.L$3;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$2;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$1;
        r5 = (kotlin.jvm.functions.Function1) r5;
        r6 = r0.L$0;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        kotlin.ResultKt.throwOnFailure(r10);	 Catch:{ all -> 0x0046 }
        r7 = r4;
        r4 = r9;
        r9 = r6;
        r6 = r1;
        r1 = r7;
        goto L_0x0079;
    L_0x0046:
        r8 = move-exception;
        r1 = r4;
        goto L_0x009c;
    L_0x0049:
        r8 = new java.lang.IllegalStateException;
        r9 = "call to 'resume' before 'invoke' with coroutine";
        r8.<init>(r9);
        throw r8;
    L_0x0051:
        kotlin.ResultKt.throwOnFailure(r10);
        r10 = 0;
        r2 = r8.iterator();	 Catch:{ all -> 0x0099 }
        r4 = r8;
        r5 = r1;
        r1 = r4;
        r8 = r2;
        r2 = r10;
        r10 = r9;
        r9 = r1;
    L_0x0060:
        r0.L$0 = r9;	 Catch:{ all -> 0x0097 }
        r0.L$1 = r10;	 Catch:{ all -> 0x0097 }
        r0.L$2 = r1;	 Catch:{ all -> 0x0097 }
        r0.L$3 = r2;	 Catch:{ all -> 0x0097 }
        r0.L$4 = r4;	 Catch:{ all -> 0x0097 }
        r0.L$5 = r8;	 Catch:{ all -> 0x0097 }
        r0.label = r3;	 Catch:{ all -> 0x0097 }
        r6 = r8.hasNext(r0);	 Catch:{ all -> 0x0097 }
        if (r6 != r5) goto L_0x0075;	 Catch:{ all -> 0x0097 }
    L_0x0074:
        return r5;	 Catch:{ all -> 0x0097 }
    L_0x0075:
        r7 = r5;	 Catch:{ all -> 0x0097 }
        r5 = r10;	 Catch:{ all -> 0x0097 }
        r10 = r6;	 Catch:{ all -> 0x0097 }
        r6 = r7;	 Catch:{ all -> 0x0097 }
    L_0x0079:
        r10 = (java.lang.Boolean) r10;	 Catch:{ all -> 0x0097 }
        r10 = r10.booleanValue();	 Catch:{ all -> 0x0097 }
        if (r10 == 0) goto L_0x008b;	 Catch:{ all -> 0x0097 }
    L_0x0081:
        r10 = r8.next();	 Catch:{ all -> 0x0097 }
        r5.invoke(r10);	 Catch:{ all -> 0x0097 }
        r10 = r5;	 Catch:{ all -> 0x0097 }
        r5 = r6;	 Catch:{ all -> 0x0097 }
        goto L_0x0060;	 Catch:{ all -> 0x0097 }
    L_0x008b:
        r8 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0097 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r1, r2);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        return r8;
    L_0x0097:
        r8 = move-exception;
        goto L_0x009c;
    L_0x0099:
        r9 = move-exception;
        r1 = r8;
        r8 = r9;
    L_0x009c:
        throw r8;	 Catch:{ all -> 0x009d }
    L_0x009d:
        r9 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r1, r8);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00a9;
    L_0x00a8:
        throw r9;
    L_0x00a9:
        goto L_0x00a8;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.consumeEach(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.Nullable
    @kotlinx.coroutines.ExperimentalCoroutinesApi
    private static final java.lang.Object consumeEach$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r3, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r5) {
        /*
        r0 = 1;
        r1 = r3.iterator();	 Catch:{ all -> 0x002d }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x002d }
        r2 = r1.hasNext(r5);	 Catch:{ all -> 0x002d }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x002d }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x002d }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x002d }
        if (r2 == 0) goto L_0x0020;
    L_0x0018:
        r2 = r1.next();	 Catch:{ all -> 0x002d }
        r4.invoke(r2);	 Catch:{ all -> 0x002d }
        goto L_0x0005;
    L_0x0020:
        r4 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x002d }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r5 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r4;
    L_0x002d:
        r4 = move-exception;
        throw r4;	 Catch:{ all -> 0x002f }
    L_0x002f:
        r5 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x003b;
    L_0x003a:
        throw r5;
    L_0x003b:
        goto L_0x003a;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.consumeEach$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object consumeEachIndexed(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r18, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.collections.IndexedValue<? extends E>, kotlin.Unit> r19, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r20;
        r1 = r0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEachIndexed$1;
        if (r1 == 0) goto L_0x0015;
    L_0x0006:
        r1 = r0;
        r1 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEachIndexed$1) r1;
        r2 = r1.label;
        r3 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r4 = r2 & r3;
        if (r4 == 0) goto L_0x0015;
    L_0x0011:
        r2 = r2 - r3;
        r1.label = r2;
        goto L_0x001a;
    L_0x0015:
        r1 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEachIndexed$1;
        r1.<init>(r0);
    L_0x001a:
        r0 = r1.result;
        r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r3 = r1.label;
        r4 = 1;
        if (r3 == 0) goto L_0x0065;
    L_0x0025:
        if (r3 != r4) goto L_0x005d;
    L_0x0027:
        r3 = r1.L$7;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r5 = r1.L$6;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r1.L$5;
        r6 = (java.lang.Throwable) r6;
        r7 = r1.L$4;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r1.L$3;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$2;
        r9 = (kotlin.jvm.internal.Ref.IntRef) r9;
        r10 = r1.L$1;
        r10 = (kotlin.jvm.functions.Function1) r10;
        r11 = r1.L$0;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x0058 }
        r15 = r10;
        r10 = r2;
        r2 = r15;
        r16 = r8;
        r8 = r5;
        r5 = r16;
        r17 = r7;
        r7 = r6;
        r6 = r17;
        goto L_0x009c;
    L_0x0058:
        r0 = move-exception;
        r1 = r0;
        r6 = r7;
        goto L_0x00cc;
    L_0x005d:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x0065:
        kotlin.ResultKt.throwOnFailure(r0);
        r0 = new kotlin.jvm.internal.Ref$IntRef;
        r0.<init>();
        r3 = 0;
        r0.element = r3;
        r3 = 0;
        r5 = r18.iterator();	 Catch:{ all -> 0x00c8 }
        r6 = r18;
        r8 = r6;
        r9 = r0;
        r10 = r2;
        r7 = r3;
        r3 = r5;
        r0 = r8;
        r5 = r0;
        r2 = r19;
    L_0x0080:
        r1.L$0 = r0;	 Catch:{ all -> 0x00c6 }
        r1.L$1 = r2;	 Catch:{ all -> 0x00c6 }
        r1.L$2 = r9;	 Catch:{ all -> 0x00c6 }
        r1.L$3 = r5;	 Catch:{ all -> 0x00c6 }
        r1.L$4 = r6;	 Catch:{ all -> 0x00c6 }
        r1.L$5 = r7;	 Catch:{ all -> 0x00c6 }
        r1.L$6 = r8;	 Catch:{ all -> 0x00c6 }
        r1.L$7 = r3;	 Catch:{ all -> 0x00c6 }
        r1.label = r4;	 Catch:{ all -> 0x00c6 }
        r11 = r3.hasNext(r1);	 Catch:{ all -> 0x00c6 }
        if (r11 != r10) goto L_0x0099;	 Catch:{ all -> 0x00c6 }
    L_0x0098:
        return r10;	 Catch:{ all -> 0x00c6 }
    L_0x0099:
        r15 = r11;	 Catch:{ all -> 0x00c6 }
        r11 = r0;	 Catch:{ all -> 0x00c6 }
        r0 = r15;	 Catch:{ all -> 0x00c6 }
    L_0x009c:
        r0 = (java.lang.Boolean) r0;	 Catch:{ all -> 0x00c6 }
        r0 = r0.booleanValue();	 Catch:{ all -> 0x00c6 }
        if (r0 == 0) goto L_0x00b8;	 Catch:{ all -> 0x00c6 }
    L_0x00a4:
        r0 = r3.next();	 Catch:{ all -> 0x00c6 }
        r12 = new kotlin.collections.IndexedValue;	 Catch:{ all -> 0x00c6 }
        r13 = r9.element;	 Catch:{ all -> 0x00c6 }
        r14 = r13 + 1;	 Catch:{ all -> 0x00c6 }
        r9.element = r14;	 Catch:{ all -> 0x00c6 }
        r12.<init>(r13, r0);	 Catch:{ all -> 0x00c6 }
        r2.invoke(r12);	 Catch:{ all -> 0x00c6 }
        r0 = r11;	 Catch:{ all -> 0x00c6 }
        goto L_0x0080;	 Catch:{ all -> 0x00c6 }
    L_0x00b8:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00c6 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        r0 = kotlin.Unit.INSTANCE;
        return r0;
    L_0x00c6:
        r0 = move-exception;
        goto L_0x00cb;
    L_0x00c8:
        r0 = move-exception;
        r6 = r18;
    L_0x00cb:
        r1 = r0;
    L_0x00cc:
        throw r1;	 Catch:{ all -> 0x00cd }
    L_0x00cd:
        r0 = move-exception;
        r2 = r0;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x00da;
    L_0x00d9:
        throw r2;
    L_0x00da:
        goto L_0x00d9;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.consumeEachIndexed(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object elementAt(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r16, int r17, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r18) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r17;
        r1 = r18;
        r2 = r1 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$elementAt$1;
        if (r2 == 0) goto L_0x0017;
    L_0x0008:
        r2 = r1;
        r2 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$elementAt$1) r2;
        r3 = r2.label;
        r4 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r5 = r3 & r4;
        if (r5 == 0) goto L_0x0017;
    L_0x0013:
        r3 = r3 - r4;
        r2.label = r3;
        goto L_0x001c;
    L_0x0017:
        r2 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$elementAt$1;
        r2.<init>(r1);
    L_0x001c:
        r1 = r2.result;
        r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r4 = r2.label;
        r5 = 46;
        r6 = "ReceiveChannel doesn't contain element at index ";
        r7 = 1;
        if (r4 == 0) goto L_0x0061;
    L_0x002b:
        if (r4 != r7) goto L_0x0059;
    L_0x002d:
        r0 = r2.I$1;
        r4 = r2.L$5;
        r4 = (kotlinx.coroutines.channels.ChannelIterator) r4;
        r8 = r2.L$4;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r2.L$3;
        r9 = (java.lang.Throwable) r9;
        r10 = r2.L$2;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r11 = r2.L$1;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r12 = r2.I$0;
        r13 = r2.L$0;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        kotlin.ResultKt.throwOnFailure(r1);	 Catch:{ all -> 0x0055 }
        r15 = r13;
        r13 = r1;
        r1 = r12;
        r12 = r3;
        r3 = r11;
        r11 = r8;
        r8 = r2;
        r2 = r15;
        goto L_0x0095;
    L_0x0055:
        r0 = move-exception;
    L_0x0056:
        r1 = r0;
        goto L_0x00f5;
    L_0x0059:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x0061:
        kotlin.ResultKt.throwOnFailure(r1);
        r1 = 0;
        if (r0 < 0) goto L_0x00d6;
    L_0x0067:
        r4 = 0;
        r8 = r16.iterator();	 Catch:{ all -> 0x00d2 }
        r10 = r16;
        r9 = r1;
        r12 = r3;
        r4 = r8;
        r11 = 0;
        r3 = r10;
        r8 = r3;
        r1 = r0;
        r0 = r8;
    L_0x0076:
        r2.L$0 = r0;	 Catch:{ all -> 0x00ce }
        r2.I$0 = r1;	 Catch:{ all -> 0x00ce }
        r2.L$1 = r3;	 Catch:{ all -> 0x00ce }
        r2.L$2 = r8;	 Catch:{ all -> 0x00ce }
        r2.L$3 = r9;	 Catch:{ all -> 0x00ce }
        r2.L$4 = r10;	 Catch:{ all -> 0x00ce }
        r2.L$5 = r4;	 Catch:{ all -> 0x00ce }
        r2.I$1 = r11;	 Catch:{ all -> 0x00ce }
        r2.label = r7;	 Catch:{ all -> 0x00ce }
        r13 = r4.hasNext(r2);	 Catch:{ all -> 0x00ce }
        if (r13 != r12) goto L_0x008f;
    L_0x008e:
        return r12;
    L_0x008f:
        r15 = r2;
        r2 = r0;
        r0 = r11;
        r11 = r10;
        r10 = r8;
        r8 = r15;
    L_0x0095:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x0055 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x0055 }
        if (r13 == 0) goto L_0x00af;	 Catch:{ all -> 0x0055 }
    L_0x009d:
        r13 = r4.next();	 Catch:{ all -> 0x0055 }
        r14 = r0 + 1;
        if (r1 != r0) goto L_0x00a9;
    L_0x00a5:
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r10, r9);
        return r13;
    L_0x00a9:
        r0 = r2;
        r2 = r8;
        r8 = r10;
        r10 = r11;
        r11 = r14;
        goto L_0x0076;
    L_0x00af:
        r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1);	 Catch:{ all -> 0x0055 }
        r0.intValue();	 Catch:{ all -> 0x0055 }
        r0 = new java.lang.IndexOutOfBoundsException;	 Catch:{ all -> 0x0055 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0055 }
        r2.<init>();	 Catch:{ all -> 0x0055 }
        r2.append(r6);	 Catch:{ all -> 0x0055 }
        r2.append(r1);	 Catch:{ all -> 0x0055 }
        r2.append(r5);	 Catch:{ all -> 0x0055 }
        r1 = r2.toString();	 Catch:{ all -> 0x0055 }
        r0.<init>(r1);	 Catch:{ all -> 0x0055 }
        throw r0;	 Catch:{ all -> 0x0055 }
    L_0x00ce:
        r0 = move-exception;
        r1 = r0;
        r10 = r8;
        goto L_0x00f5;
    L_0x00d2:
        r0 = move-exception;
        r10 = r16;
        goto L_0x0056;
    L_0x00d6:
        r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r17);	 Catch:{ all -> 0x00d2 }
        r1.intValue();	 Catch:{ all -> 0x00d2 }
        r1 = new java.lang.IndexOutOfBoundsException;	 Catch:{ all -> 0x00d2 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00d2 }
        r2.<init>();	 Catch:{ all -> 0x00d2 }
        r2.append(r6);	 Catch:{ all -> 0x00d2 }
        r2.append(r0);	 Catch:{ all -> 0x00d2 }
        r2.append(r5);	 Catch:{ all -> 0x00d2 }
        r0 = r2.toString();	 Catch:{ all -> 0x00d2 }
        r1.<init>(r0);	 Catch:{ all -> 0x00d2 }
        throw r1;	 Catch:{ all -> 0x00d2 }
    L_0x00f5:
        throw r1;	 Catch:{ all -> 0x00f6 }
    L_0x00f6:
        r0 = move-exception;
        r2 = r0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r10, r1);
        goto L_0x00fd;
    L_0x00fc:
        throw r2;
    L_0x00fd:
        goto L_0x00fc;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.elementAt(kotlinx.coroutines.channels.ReceiveChannel, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object elementAtOrElse(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r10, int r11, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends E> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r13) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r13 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$elementAtOrElse$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r13;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$elementAtOrElse$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$elementAtOrElse$1;
        r0.<init>(r13);
    L_0x0018:
        r13 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0056;
    L_0x0023:
        if (r2 != r3) goto L_0x004e;
    L_0x0025:
        r10 = r0.L$5;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.I$1;
        r12 = r0.L$4;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r2 = r0.L$3;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$2;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$1;
        r5 = (kotlin.jvm.functions.Function1) r5;
        r6 = r0.I$0;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r13);	 Catch:{ all -> 0x004a }
        r9 = r4;
        r4 = r12;
        r12 = r6;
        r6 = r1;
        r1 = r9;
        goto L_0x009b;
    L_0x004a:
        r10 = move-exception;
        r1 = r4;
        goto L_0x00d2;
    L_0x004e:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x0056:
        kotlin.ResultKt.throwOnFailure(r13);
        r13 = 0;
        if (r11 >= 0) goto L_0x006f;
    L_0x005c:
        r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r11);	 Catch:{ all -> 0x00cf }
        r11 = r12.invoke(r11);	 Catch:{ all -> 0x00cf }
        r12 = 4;
        kotlin.jvm.internal.InlineMarker.finallyStart(r12);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r10, r13);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r12);
        return r11;
    L_0x006f:
        r2 = 0;
        r4 = r10.iterator();	 Catch:{ all -> 0x00cf }
        r2 = r13;
        r6 = r1;
        r5 = 0;
        r1 = r10;
        r13 = r12;
        r12 = r11;
        r11 = r1;
        r10 = r4;
        r4 = r11;
    L_0x007d:
        r0.L$0 = r11;	 Catch:{ all -> 0x00cd }
        r0.I$0 = r12;	 Catch:{ all -> 0x00cd }
        r0.L$1 = r13;	 Catch:{ all -> 0x00cd }
        r0.L$2 = r1;	 Catch:{ all -> 0x00cd }
        r0.L$3 = r2;	 Catch:{ all -> 0x00cd }
        r0.L$4 = r4;	 Catch:{ all -> 0x00cd }
        r0.I$1 = r5;	 Catch:{ all -> 0x00cd }
        r0.L$5 = r10;	 Catch:{ all -> 0x00cd }
        r0.label = r3;	 Catch:{ all -> 0x00cd }
        r7 = r10.hasNext(r0);	 Catch:{ all -> 0x00cd }
        if (r7 != r6) goto L_0x0096;	 Catch:{ all -> 0x00cd }
    L_0x0095:
        return r6;	 Catch:{ all -> 0x00cd }
    L_0x0096:
        r9 = r7;	 Catch:{ all -> 0x00cd }
        r7 = r11;	 Catch:{ all -> 0x00cd }
        r11 = r5;	 Catch:{ all -> 0x00cd }
        r5 = r13;	 Catch:{ all -> 0x00cd }
        r13 = r9;	 Catch:{ all -> 0x00cd }
    L_0x009b:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x00cd }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x00cd }
        if (r13 == 0) goto L_0x00ba;	 Catch:{ all -> 0x00cd }
    L_0x00a3:
        r13 = r10.next();	 Catch:{ all -> 0x00cd }
        r8 = r11 + 1;
        if (r12 != r11) goto L_0x00b6;
    L_0x00ab:
        r10 = 3;
        kotlin.jvm.internal.InlineMarker.finallyStart(r10);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r1, r2);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r10);
        return r13;
    L_0x00b6:
        r13 = r5;
        r11 = r7;
        r5 = r8;
        goto L_0x007d;
    L_0x00ba:
        r10 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r12);	 Catch:{ all -> 0x00cd }
        r10 = r5.invoke(r10);	 Catch:{ all -> 0x00cd }
        r11 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r11);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r1, r2);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r11);
        return r10;
    L_0x00cd:
        r10 = move-exception;
        goto L_0x00d2;
    L_0x00cf:
        r11 = move-exception;
        r1 = r10;
        r10 = r11;
    L_0x00d2:
        throw r10;	 Catch:{ all -> 0x00d3 }
    L_0x00d3:
        r11 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r1, r10);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00df;
    L_0x00de:
        throw r11;
    L_0x00df:
        goto L_0x00de;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.elementAtOrElse(kotlinx.coroutines.channels.ReceiveChannel, int, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object elementAtOrElse$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r7, int r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r10) {
        /*
        r0 = 1;
        r1 = 0;
        if (r8 >= 0) goto L_0x0017;
    L_0x0004:
        r8 = java.lang.Integer.valueOf(r8);	 Catch:{ all -> 0x0051 }
        r8 = r9.invoke(r8);	 Catch:{ all -> 0x0051 }
        r9 = 4;
        kotlin.jvm.internal.InlineMarker.finallyStart(r9);
    L_0x0010:
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r9);
        return r8;
    L_0x0017:
        r2 = r7.iterator();	 Catch:{ all -> 0x0051 }
        r3 = 0;
        r4 = 0;
    L_0x001d:
        kotlin.jvm.internal.InlineMarker.mark(r3);	 Catch:{ all -> 0x0051 }
        r5 = r2.hasNext(r10);	 Catch:{ all -> 0x0051 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0051 }
        r5 = (java.lang.Boolean) r5;	 Catch:{ all -> 0x0051 }
        r5 = r5.booleanValue();	 Catch:{ all -> 0x0051 }
        if (r5 == 0) goto L_0x0044;
    L_0x002f:
        r5 = r2.next();	 Catch:{ all -> 0x0051 }
        r6 = r4 + 1;
        if (r8 != r4) goto L_0x0042;
    L_0x0037:
        r8 = 3;
        kotlin.jvm.internal.InlineMarker.finallyStart(r8);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r8);
        return r5;
    L_0x0042:
        r4 = r6;
        goto L_0x001d;
    L_0x0044:
        r8 = java.lang.Integer.valueOf(r8);	 Catch:{ all -> 0x0051 }
        r8 = r9.invoke(r8);	 Catch:{ all -> 0x0051 }
        r9 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r9);
        goto L_0x0010;
    L_0x0051:
        r8 = move-exception;
        throw r8;	 Catch:{ all -> 0x0053 }
    L_0x0053:
        r9 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r8);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x005f;
    L_0x005e:
        throw r9;
    L_0x005f:
        goto L_0x005e;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.elementAtOrElse$$forInline(kotlinx.coroutines.channels.ReceiveChannel, int, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object elementAtOrNull(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r12, int r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r14) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r14 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$elementAtOrNull$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r14;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$elementAtOrNull$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$elementAtOrNull$1;
        r0.<init>(r14);
    L_0x0018:
        r14 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 0;
        r4 = 1;
        if (r2 == 0) goto L_0x0054;
    L_0x0024:
        if (r2 != r4) goto L_0x004c;
    L_0x0026:
        r12 = r0.L$4;
        r12 = (kotlinx.coroutines.channels.ChannelIterator) r12;
        r13 = r0.I$1;
        r2 = r0.L$3;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r5 = r0.L$2;
        r5 = (java.lang.Throwable) r5;
        r6 = r0.L$1;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r0.I$0;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r14);	 Catch:{ all -> 0x0048 }
        r10 = r6;
        r6 = r1;
        r1 = r10;
        r11 = r5;
        r5 = r2;
        r2 = r11;
        goto L_0x0087;
    L_0x0048:
        r12 = move-exception;
        r1 = r6;
        goto L_0x00a9;
    L_0x004c:
        r12 = new java.lang.IllegalStateException;
        r13 = "call to 'resume' before 'invoke' with coroutine";
        r12.<init>(r13);
        throw r12;
    L_0x0054:
        kotlin.ResultKt.throwOnFailure(r14);
        if (r13 >= 0) goto L_0x005d;
    L_0x0059:
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r12, r3);
        return r3;
    L_0x005d:
        r14 = 0;
        r2 = r12.iterator();	 Catch:{ all -> 0x00a6 }
        r5 = r12;
        r14 = r13;
        r7 = r1;
        r6 = 0;
        r13 = r5;
        r1 = r13;
        r12 = r2;
        r2 = r3;
    L_0x006a:
        r0.L$0 = r13;	 Catch:{ all -> 0x00a4 }
        r0.I$0 = r14;	 Catch:{ all -> 0x00a4 }
        r0.L$1 = r1;	 Catch:{ all -> 0x00a4 }
        r0.L$2 = r2;	 Catch:{ all -> 0x00a4 }
        r0.L$3 = r5;	 Catch:{ all -> 0x00a4 }
        r0.I$1 = r6;	 Catch:{ all -> 0x00a4 }
        r0.L$4 = r12;	 Catch:{ all -> 0x00a4 }
        r0.label = r4;	 Catch:{ all -> 0x00a4 }
        r8 = r12.hasNext(r0);	 Catch:{ all -> 0x00a4 }
        if (r8 != r7) goto L_0x0081;	 Catch:{ all -> 0x00a4 }
    L_0x0080:
        return r7;	 Catch:{ all -> 0x00a4 }
    L_0x0081:
        r10 = r8;	 Catch:{ all -> 0x00a4 }
        r8 = r13;	 Catch:{ all -> 0x00a4 }
        r13 = r6;	 Catch:{ all -> 0x00a4 }
        r6 = r7;	 Catch:{ all -> 0x00a4 }
        r7 = r14;	 Catch:{ all -> 0x00a4 }
        r14 = r10;	 Catch:{ all -> 0x00a4 }
    L_0x0087:
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x00a4 }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x00a4 }
        if (r14 == 0) goto L_0x00a0;	 Catch:{ all -> 0x00a4 }
    L_0x008f:
        r14 = r12.next();	 Catch:{ all -> 0x00a4 }
        r9 = r13 + 1;
        if (r7 != r13) goto L_0x009b;
    L_0x0097:
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r1, r2);
        return r14;
    L_0x009b:
        r14 = r7;
        r13 = r8;
        r7 = r6;
        r6 = r9;
        goto L_0x006a;
    L_0x00a0:
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r1, r2);
        return r3;
    L_0x00a4:
        r12 = move-exception;
        goto L_0x00a9;
    L_0x00a6:
        r13 = move-exception;
        r1 = r12;
        r12 = r13;
    L_0x00a9:
        throw r12;	 Catch:{ all -> 0x00aa }
    L_0x00aa:
        r13 = move-exception;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r1, r12);
        goto L_0x00b0;
    L_0x00af:
        throw r13;
    L_0x00b0:
        goto L_0x00af;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.elementAtOrNull(kotlinx.coroutines.channels.ReceiveChannel, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object find(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r15) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r15 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$find$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r15;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$find$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$find$1;
        r0.<init>(r15);
    L_0x0018:
        r15 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 0;
        r4 = 1;
        if (r2 == 0) goto L_0x005d;
    L_0x0024:
        if (r2 != r4) goto L_0x0055;
    L_0x0026:
        r13 = r0.L$7;
        r13 = (kotlinx.coroutines.channels.ChannelIterator) r13;
        r14 = r0.L$6;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        r2 = r0.L$5;
        r2 = (java.lang.Throwable) r2;
        r5 = r0.L$4;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$3;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r0.L$2;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r0.L$1;
        r8 = (kotlin.jvm.functions.Function1) r8;
        r9 = r0.L$0;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        kotlin.ResultKt.throwOnFailure(r15);	 Catch:{ all -> 0x0052 }
        r11 = r7;
        r7 = r14;
        r14 = r9;
        r9 = r1;
        r1 = r11;
        r12 = r6;
        r6 = r2;
        r2 = r12;
        goto L_0x008a;
    L_0x0052:
        r13 = move-exception;
        goto L_0x00c0;
    L_0x0055:
        r13 = new java.lang.IllegalStateException;
        r14 = "call to 'resume' before 'invoke' with coroutine";
        r13.<init>(r14);
        throw r13;
    L_0x005d:
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = r13.iterator();	 Catch:{ all -> 0x00bd }
        r2 = r13;
        r5 = r2;
        r7 = r5;
        r8 = r1;
        r6 = r3;
        r1 = r7;
        r13 = r15;
        r15 = r14;
        r14 = r1;
    L_0x006d:
        r0.L$0 = r14;	 Catch:{ all -> 0x0052 }
        r0.L$1 = r15;	 Catch:{ all -> 0x0052 }
        r0.L$2 = r1;	 Catch:{ all -> 0x0052 }
        r0.L$3 = r2;	 Catch:{ all -> 0x0052 }
        r0.L$4 = r5;	 Catch:{ all -> 0x0052 }
        r0.L$5 = r6;	 Catch:{ all -> 0x0052 }
        r0.L$6 = r7;	 Catch:{ all -> 0x0052 }
        r0.L$7 = r13;	 Catch:{ all -> 0x0052 }
        r0.label = r4;	 Catch:{ all -> 0x0052 }
        r9 = r13.hasNext(r0);	 Catch:{ all -> 0x0052 }
        if (r9 != r8) goto L_0x0086;	 Catch:{ all -> 0x0052 }
    L_0x0085:
        return r8;	 Catch:{ all -> 0x0052 }
    L_0x0086:
        r11 = r8;	 Catch:{ all -> 0x0052 }
        r8 = r15;	 Catch:{ all -> 0x0052 }
        r15 = r9;	 Catch:{ all -> 0x0052 }
        r9 = r11;	 Catch:{ all -> 0x0052 }
    L_0x008a:
        r15 = (java.lang.Boolean) r15;	 Catch:{ all -> 0x0052 }
        r15 = r15.booleanValue();	 Catch:{ all -> 0x0052 }
        if (r15 == 0) goto L_0x00b0;	 Catch:{ all -> 0x0052 }
    L_0x0092:
        r15 = r13.next();	 Catch:{ all -> 0x0052 }
        r10 = r8.invoke(r15);	 Catch:{ all -> 0x0052 }
        r10 = (java.lang.Boolean) r10;	 Catch:{ all -> 0x0052 }
        r10 = r10.booleanValue();	 Catch:{ all -> 0x0052 }
        if (r10 == 0) goto L_0x00ad;
    L_0x00a2:
        r13 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r13);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r13);
        goto L_0x00bc;
    L_0x00ad:
        r15 = r8;
        r8 = r9;
        goto L_0x006d;
    L_0x00b0:
        r13 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0052 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        r15 = r3;
    L_0x00bc:
        return r15;
    L_0x00bd:
        r14 = move-exception;
        r5 = r13;
        r13 = r14;
    L_0x00c0:
        throw r13;	 Catch:{ all -> 0x00c1 }
    L_0x00c1:
        r14 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r13);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x00cd;
    L_0x00cc:
        throw r14;
    L_0x00cd:
        goto L_0x00cc;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.find(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object findLast(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r15) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r15 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$findLast$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r15;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$findLast$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$findLast$1;
        r0.<init>(r15);
    L_0x0018:
        r15 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 0;
        r4 = 1;
        if (r2 == 0) goto L_0x0061;
    L_0x0024:
        if (r2 != r4) goto L_0x0059;
    L_0x0026:
        r13 = r0.L$8;
        r13 = (kotlinx.coroutines.channels.ChannelIterator) r13;
        r14 = r0.L$7;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        r2 = r0.L$6;
        r2 = (java.lang.Throwable) r2;
        r3 = r0.L$5;
        r3 = (kotlinx.coroutines.channels.ReceiveChannel) r3;
        r5 = r0.L$4;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$3;
        r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6;
        r7 = r0.L$2;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r0.L$1;
        r8 = (kotlin.jvm.functions.Function1) r8;
        r9 = r0.L$0;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        kotlin.ResultKt.throwOnFailure(r15);	 Catch:{ all -> 0x0056 }
        r11 = r7;
        r7 = r14;
        r14 = r9;
        r9 = r1;
        r1 = r11;
        r12 = r5;
        r5 = r2;
        r2 = r12;
        goto L_0x0098;
    L_0x0056:
        r13 = move-exception;
        goto L_0x00c6;
    L_0x0059:
        r13 = new java.lang.IllegalStateException;
        r14 = "call to 'resume' before 'invoke' with coroutine";
        r13.<init>(r14);
        throw r13;
    L_0x0061:
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = new kotlin.jvm.internal.Ref$ObjectRef;
        r15.<init>();
        r15.element = r3;
        r2 = r13.iterator();	 Catch:{ all -> 0x00c3 }
        r7 = r13;
        r6 = r15;
        r8 = r1;
        r5 = r3;
        r1 = r7;
        r3 = r1;
        r15 = r14;
        r13 = r2;
        r14 = r3;
        r2 = r14;
    L_0x0079:
        r0.L$0 = r14;	 Catch:{ all -> 0x0056 }
        r0.L$1 = r15;	 Catch:{ all -> 0x0056 }
        r0.L$2 = r1;	 Catch:{ all -> 0x0056 }
        r0.L$3 = r6;	 Catch:{ all -> 0x0056 }
        r0.L$4 = r2;	 Catch:{ all -> 0x0056 }
        r0.L$5 = r3;	 Catch:{ all -> 0x0056 }
        r0.L$6 = r5;	 Catch:{ all -> 0x0056 }
        r0.L$7 = r7;	 Catch:{ all -> 0x0056 }
        r0.L$8 = r13;	 Catch:{ all -> 0x0056 }
        r0.label = r4;	 Catch:{ all -> 0x0056 }
        r9 = r13.hasNext(r0);	 Catch:{ all -> 0x0056 }
        if (r9 != r8) goto L_0x0094;	 Catch:{ all -> 0x0056 }
    L_0x0093:
        return r8;	 Catch:{ all -> 0x0056 }
    L_0x0094:
        r11 = r8;	 Catch:{ all -> 0x0056 }
        r8 = r15;	 Catch:{ all -> 0x0056 }
        r15 = r9;	 Catch:{ all -> 0x0056 }
        r9 = r11;	 Catch:{ all -> 0x0056 }
    L_0x0098:
        r15 = (java.lang.Boolean) r15;	 Catch:{ all -> 0x0056 }
        r15 = r15.booleanValue();	 Catch:{ all -> 0x0056 }
        if (r15 == 0) goto L_0x00b5;	 Catch:{ all -> 0x0056 }
    L_0x00a0:
        r15 = r13.next();	 Catch:{ all -> 0x0056 }
        r10 = r8.invoke(r15);	 Catch:{ all -> 0x0056 }
        r10 = (java.lang.Boolean) r10;	 Catch:{ all -> 0x0056 }
        r10 = r10.booleanValue();	 Catch:{ all -> 0x0056 }
        if (r10 == 0) goto L_0x00b2;	 Catch:{ all -> 0x0056 }
    L_0x00b0:
        r6.element = r15;	 Catch:{ all -> 0x0056 }
    L_0x00b2:
        r15 = r8;	 Catch:{ all -> 0x0056 }
        r8 = r9;	 Catch:{ all -> 0x0056 }
        goto L_0x0079;	 Catch:{ all -> 0x0056 }
    L_0x00b5:
        r13 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0056 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        r13 = r6.element;
        return r13;
    L_0x00c3:
        r14 = move-exception;
        r3 = r13;
        r13 = r14;
    L_0x00c6:
        throw r13;	 Catch:{ all -> 0x00c7 }
    L_0x00c7:
        r14 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r13);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x00d3;
    L_0x00d2:
        throw r14;
    L_0x00d3:
        goto L_0x00d2;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.findLast(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    public static final <E> Object first(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super E> continuation) {
        Continuation continuation2;
        Continuation<? super E> coroutine_suspended;
        int i;
        ChannelIterator it;
        Continuation<? super E> hasNext;
        Throwable th;
        ReceiveChannel receiveChannel2;
        if (continuation instanceof ChannelsKt__Channels_commonKt$first$1) {
            continuation2 = (ChannelsKt__Channels_commonKt$first$1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    try {
                        it = receiveChannel.iterator();
                        continuation2.L$0 = receiveChannel;
                        continuation2.L$1 = receiveChannel;
                        continuation2.L$2 = null;
                        continuation2.L$3 = receiveChannel;
                        continuation2.L$4 = it;
                        continuation2.label = 1;
                        hasNext = it.hasNext(continuation2);
                        if (hasNext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        th = null;
                        continuation = hasNext;
                        ChannelIterator channelIterator = it;
                        receiveChannel2 = receiveChannel;
                        receiveChannel = channelIterator;
                    } catch (Continuation<? super E> continuation3) {
                        receiveChannel2 = receiveChannel;
                        receiveChannel = continuation3;
                        throw receiveChannel;
                    }
                } else if (i != 1) {
                    receiveChannel = (ChannelIterator) continuation2.L$4;
                    ReceiveChannel receiveChannel3 = (ReceiveChannel) continuation2.L$3;
                    th = (Throwable) continuation2.L$2;
                    receiveChannel2 = (ReceiveChannel) continuation2.L$1;
                    ReceiveChannel receiveChannel4 = (ReceiveChannel) continuation2.L$0;
                    try {
                        ResultKt.throwOnFailure(continuation3);
                    } catch (Throwable th2) {
                        receiveChannel = th2;
                        try {
                            throw receiveChannel;
                        } catch (Throwable th3) {
                            ChannelsKt.cancelConsumed(receiveChannel2, receiveChannel);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((Boolean) continuation3).booleanValue() == null) {
                    receiveChannel = receiveChannel.next();
                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                    return receiveChannel;
                }
                throw new NoSuchElementException("ReceiveChannel is empty.");
            }
        }
        continuation2 = new ChannelsKt__Channels_commonKt$first$1(continuation3);
        continuation3 = continuation2.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation3);
            it = receiveChannel.iterator();
            continuation2.L$0 = receiveChannel;
            continuation2.L$1 = receiveChannel;
            continuation2.L$2 = null;
            continuation2.L$3 = receiveChannel;
            continuation2.L$4 = it;
            continuation2.label = 1;
            hasNext = it.hasNext(continuation2);
            if (hasNext == coroutine_suspended) {
                return coroutine_suspended;
            }
            th = null;
            continuation3 = hasNext;
            ChannelIterator channelIterator2 = it;
            receiveChannel2 = receiveChannel;
            receiveChannel = channelIterator2;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            receiveChannel = (ChannelIterator) continuation2.L$4;
            ReceiveChannel receiveChannel32 = (ReceiveChannel) continuation2.L$3;
            th = (Throwable) continuation2.L$2;
            receiveChannel2 = (ReceiveChannel) continuation2.L$1;
            ReceiveChannel receiveChannel42 = (ReceiveChannel) continuation2.L$0;
            ResultKt.throwOnFailure(continuation3);
        }
        if (((Boolean) continuation3).booleanValue() == null) {
            throw new NoSuchElementException("ReceiveChannel is empty.");
        }
        receiveChannel = receiveChannel.next();
        ChannelsKt.cancelConsumed(receiveChannel2, th);
        return receiveChannel;
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object first(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r11, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r13) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r13 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$first$3;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r13;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$first$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$first$3;
        r0.<init>(r13);
    L_0x0018:
        r13 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0059;
    L_0x0023:
        if (r2 != r3) goto L_0x0051;
    L_0x0025:
        r11 = r0.L$6;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r0.L$5;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r2 = r0.L$4;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$2;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$1;
        r6 = (kotlin.jvm.functions.Function1) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r13);	 Catch:{ all -> 0x004d }
        r9 = r5;
        r5 = r12;
        r12 = r7;
        r7 = r1;
        r1 = r9;
        r10 = r4;
        r4 = r2;
        r2 = r10;
        goto L_0x0084;
    L_0x004d:
        r11 = move-exception;
        r2 = r4;
        goto L_0x00c2;
    L_0x0051:
        r11 = new java.lang.IllegalStateException;
        r12 = "call to 'resume' before 'invoke' with coroutine";
        r11.<init>(r12);
        throw r11;
    L_0x0059:
        kotlin.ResultKt.throwOnFailure(r13);
        r13 = 0;
        r2 = r11.iterator();	 Catch:{ all -> 0x00bf }
        r5 = r11;
        r4 = r13;
        r6 = r1;
        r1 = r5;
        r13 = r12;
        r11 = r2;
        r12 = r1;
        r2 = r12;
    L_0x0069:
        r0.L$0 = r12;	 Catch:{ all -> 0x00bd }
        r0.L$1 = r13;	 Catch:{ all -> 0x00bd }
        r0.L$2 = r1;	 Catch:{ all -> 0x00bd }
        r0.L$3 = r2;	 Catch:{ all -> 0x00bd }
        r0.L$4 = r4;	 Catch:{ all -> 0x00bd }
        r0.L$5 = r5;	 Catch:{ all -> 0x00bd }
        r0.L$6 = r11;	 Catch:{ all -> 0x00bd }
        r0.label = r3;	 Catch:{ all -> 0x00bd }
        r7 = r11.hasNext(r0);	 Catch:{ all -> 0x00bd }
        if (r7 != r6) goto L_0x0080;	 Catch:{ all -> 0x00bd }
    L_0x007f:
        return r6;	 Catch:{ all -> 0x00bd }
    L_0x0080:
        r9 = r6;	 Catch:{ all -> 0x00bd }
        r6 = r13;	 Catch:{ all -> 0x00bd }
        r13 = r7;	 Catch:{ all -> 0x00bd }
        r7 = r9;	 Catch:{ all -> 0x00bd }
    L_0x0084:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x00bd }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x00bd }
        if (r13 == 0) goto L_0x00aa;	 Catch:{ all -> 0x00bd }
    L_0x008c:
        r13 = r11.next();	 Catch:{ all -> 0x00bd }
        r8 = r6.invoke(r13);	 Catch:{ all -> 0x00bd }
        r8 = (java.lang.Boolean) r8;	 Catch:{ all -> 0x00bd }
        r8 = r8.booleanValue();	 Catch:{ all -> 0x00bd }
        if (r8 == 0) goto L_0x00a7;
    L_0x009c:
        r11 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r11);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r11);
        return r13;
    L_0x00a7:
        r13 = r6;
        r6 = r7;
        goto L_0x0069;
    L_0x00aa:
        r11 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00bd }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        r11 = new java.util.NoSuchElementException;
        r12 = "ReceiveChannel contains no element matching the predicate.";
        r11.<init>(r12);
        throw r11;
    L_0x00bd:
        r11 = move-exception;
        goto L_0x00c2;
    L_0x00bf:
        r12 = move-exception;
        r2 = r11;
        r11 = r12;
    L_0x00c2:
        throw r11;	 Catch:{ all -> 0x00c3 }
    L_0x00c3:
        r12 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r11);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00cf;
    L_0x00ce:
        throw r12;
    L_0x00cf:
        goto L_0x00ce;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.first(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    public static final <E> Object firstOrNull(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super E> continuation) {
        Continuation continuation2;
        Continuation<? super E> coroutine_suspended;
        int i;
        Continuation<? super E> hasNext;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        if (continuation instanceof ChannelsKt__Channels_commonKt$firstOrNull$1) {
            continuation2 = (ChannelsKt__Channels_commonKt$firstOrNull$1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    try {
                        continuation = receiveChannel.iterator();
                        continuation2.L$0 = receiveChannel;
                        continuation2.L$1 = receiveChannel;
                        continuation2.L$2 = null;
                        continuation2.L$3 = receiveChannel;
                        continuation2.L$4 = continuation;
                        continuation2.label = 1;
                        hasNext = continuation.hasNext(continuation2);
                        if (hasNext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel2 = receiveChannel;
                        receiveChannel = continuation;
                        continuation = hasNext;
                        th = null;
                    } catch (Throwable th2) {
                        continuation = th2;
                        throw continuation;
                    }
                } else if (i != 1) {
                    receiveChannel = (ChannelIterator) continuation2.L$4;
                    ReceiveChannel receiveChannel3 = (ReceiveChannel) continuation2.L$3;
                    th = (Throwable) continuation2.L$2;
                    receiveChannel2 = (ReceiveChannel) continuation2.L$1;
                    ReceiveChannel receiveChannel4 = (ReceiveChannel) continuation2.L$0;
                    try {
                        ResultKt.throwOnFailure(continuation);
                    } catch (ReceiveChannel<? extends E> receiveChannel5) {
                        continuation = receiveChannel5;
                        receiveChannel5 = receiveChannel2;
                        try {
                            throw continuation;
                        } catch (Throwable th3) {
                            ChannelsKt.cancelConsumed(receiveChannel5, continuation);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((Boolean) continuation).booleanValue() != null) {
                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                    return null;
                }
                receiveChannel5 = receiveChannel5.next();
                ChannelsKt.cancelConsumed(receiveChannel2, th);
                return receiveChannel5;
            }
        }
        continuation2 = new ChannelsKt__Channels_commonKt$firstOrNull$1(continuation);
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            continuation = receiveChannel5.iterator();
            continuation2.L$0 = receiveChannel5;
            continuation2.L$1 = receiveChannel5;
            continuation2.L$2 = null;
            continuation2.L$3 = receiveChannel5;
            continuation2.L$4 = continuation;
            continuation2.label = 1;
            hasNext = continuation.hasNext(continuation2);
            if (hasNext == coroutine_suspended) {
                return coroutine_suspended;
            }
            receiveChannel2 = receiveChannel5;
            receiveChannel5 = continuation;
            continuation = hasNext;
            th = null;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            receiveChannel5 = (ChannelIterator) continuation2.L$4;
            ReceiveChannel receiveChannel32 = (ReceiveChannel) continuation2.L$3;
            th = (Throwable) continuation2.L$2;
            receiveChannel2 = (ReceiveChannel) continuation2.L$1;
            ReceiveChannel receiveChannel42 = (ReceiveChannel) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        if (((Boolean) continuation).booleanValue() != null) {
            receiveChannel5 = receiveChannel5.next();
            ChannelsKt.cancelConsumed(receiveChannel2, th);
            return receiveChannel5;
        }
        ChannelsKt.cancelConsumed(receiveChannel2, th);
        return null;
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object firstOrNull(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r14) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r14 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$firstOrNull$3;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r14;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$firstOrNull$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$firstOrNull$3;
        r0.<init>(r14);
    L_0x0018:
        r14 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 0;
        r4 = 1;
        if (r2 == 0) goto L_0x005a;
    L_0x0024:
        if (r2 != r4) goto L_0x0052;
    L_0x0026:
        r12 = r0.L$6;
        r12 = (kotlinx.coroutines.channels.ChannelIterator) r12;
        r13 = r0.L$5;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        r2 = r0.L$4;
        r2 = (java.lang.Throwable) r2;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$2;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r0.L$1;
        r7 = (kotlin.jvm.functions.Function1) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r14);	 Catch:{ all -> 0x004e }
        r10 = r6;
        r6 = r13;
        r13 = r8;
        r8 = r1;
        r1 = r10;
        r11 = r5;
        r5 = r2;
        r2 = r11;
        goto L_0x0084;
    L_0x004e:
        r12 = move-exception;
        r2 = r5;
        goto L_0x00bb;
    L_0x0052:
        r12 = new java.lang.IllegalStateException;
        r13 = "call to 'resume' before 'invoke' with coroutine";
        r12.<init>(r13);
        throw r12;
    L_0x005a:
        kotlin.ResultKt.throwOnFailure(r14);
        r14 = r12.iterator();	 Catch:{ all -> 0x00b8 }
        r2 = r12;
        r6 = r2;
        r7 = r1;
        r5 = r3;
        r1 = r6;
        r12 = r14;
        r14 = r13;
        r13 = r1;
    L_0x0069:
        r0.L$0 = r13;	 Catch:{ all -> 0x00b6 }
        r0.L$1 = r14;	 Catch:{ all -> 0x00b6 }
        r0.L$2 = r1;	 Catch:{ all -> 0x00b6 }
        r0.L$3 = r2;	 Catch:{ all -> 0x00b6 }
        r0.L$4 = r5;	 Catch:{ all -> 0x00b6 }
        r0.L$5 = r6;	 Catch:{ all -> 0x00b6 }
        r0.L$6 = r12;	 Catch:{ all -> 0x00b6 }
        r0.label = r4;	 Catch:{ all -> 0x00b6 }
        r8 = r12.hasNext(r0);	 Catch:{ all -> 0x00b6 }
        if (r8 != r7) goto L_0x0080;	 Catch:{ all -> 0x00b6 }
    L_0x007f:
        return r7;	 Catch:{ all -> 0x00b6 }
    L_0x0080:
        r10 = r7;	 Catch:{ all -> 0x00b6 }
        r7 = r14;	 Catch:{ all -> 0x00b6 }
        r14 = r8;	 Catch:{ all -> 0x00b6 }
        r8 = r10;	 Catch:{ all -> 0x00b6 }
    L_0x0084:
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x00b6 }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x00b6 }
        if (r14 == 0) goto L_0x00aa;	 Catch:{ all -> 0x00b6 }
    L_0x008c:
        r14 = r12.next();	 Catch:{ all -> 0x00b6 }
        r9 = r7.invoke(r14);	 Catch:{ all -> 0x00b6 }
        r9 = (java.lang.Boolean) r9;	 Catch:{ all -> 0x00b6 }
        r9 = r9.booleanValue();	 Catch:{ all -> 0x00b6 }
        if (r9 == 0) goto L_0x00a7;
    L_0x009c:
        r12 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r12);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r12);
        return r14;
    L_0x00a7:
        r14 = r7;
        r7 = r8;
        goto L_0x0069;
    L_0x00aa:
        r12 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00b6 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        return r3;
    L_0x00b6:
        r12 = move-exception;
        goto L_0x00bb;
    L_0x00b8:
        r13 = move-exception;
        r2 = r12;
        r12 = r13;
    L_0x00bb:
        throw r12;	 Catch:{ all -> 0x00bc }
    L_0x00bc:
        r13 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r12);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x00c8;
    L_0x00c7:
        throw r13;
    L_0x00c8:
        goto L_0x00c7;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.firstOrNull(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object indexOf(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r11, E r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Integer> r13) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r13 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$indexOf$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r13;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$indexOf$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$indexOf$1;
        r0.<init>(r13);
    L_0x0018:
        r13 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x005b;
    L_0x0023:
        if (r2 != r3) goto L_0x0053;
    L_0x0025:
        r11 = r0.L$7;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r0.L$6;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r2 = r0.L$5;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$4;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$2;
        r6 = (kotlin.jvm.internal.Ref.IntRef) r6;
        r7 = r0.L$1;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r13);	 Catch:{ all -> 0x004f }
        r9 = r5;
        r5 = r12;
        r12 = r8;
        r8 = r1;
        r1 = r9;
        r10 = r4;
        r4 = r2;
        r2 = r10;
        goto L_0x0091;
    L_0x004f:
        r11 = move-exception;
        r2 = r4;
        goto L_0x00c5;
    L_0x0053:
        r11 = new java.lang.IllegalStateException;
        r12 = "call to 'resume' before 'invoke' with coroutine";
        r11.<init>(r12);
        throw r11;
    L_0x005b:
        kotlin.ResultKt.throwOnFailure(r13);
        r13 = new kotlin.jvm.internal.Ref$IntRef;
        r13.<init>();
        r2 = 0;
        r13.element = r2;
        r2 = 0;
        r4 = r11.iterator();	 Catch:{ all -> 0x00c2 }
        r5 = r11;
        r6 = r13;
        r7 = r1;
        r1 = r5;
        r13 = r12;
        r11 = r4;
        r12 = r1;
        r4 = r2;
        r2 = r12;
    L_0x0074:
        r0.L$0 = r12;	 Catch:{ all -> 0x00c0 }
        r0.L$1 = r13;	 Catch:{ all -> 0x00c0 }
        r0.L$2 = r6;	 Catch:{ all -> 0x00c0 }
        r0.L$3 = r1;	 Catch:{ all -> 0x00c0 }
        r0.L$4 = r2;	 Catch:{ all -> 0x00c0 }
        r0.L$5 = r4;	 Catch:{ all -> 0x00c0 }
        r0.L$6 = r5;	 Catch:{ all -> 0x00c0 }
        r0.L$7 = r11;	 Catch:{ all -> 0x00c0 }
        r0.label = r3;	 Catch:{ all -> 0x00c0 }
        r8 = r11.hasNext(r0);	 Catch:{ all -> 0x00c0 }
        if (r8 != r7) goto L_0x008d;	 Catch:{ all -> 0x00c0 }
    L_0x008c:
        return r7;	 Catch:{ all -> 0x00c0 }
    L_0x008d:
        r9 = r7;	 Catch:{ all -> 0x00c0 }
        r7 = r13;	 Catch:{ all -> 0x00c0 }
        r13 = r8;	 Catch:{ all -> 0x00c0 }
        r8 = r9;	 Catch:{ all -> 0x00c0 }
    L_0x0091:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x00c0 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x00c0 }
        if (r13 == 0) goto L_0x00b5;	 Catch:{ all -> 0x00c0 }
    L_0x0099:
        r13 = r11.next();	 Catch:{ all -> 0x00c0 }
        r13 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r13);	 Catch:{ all -> 0x00c0 }
        if (r13 == 0) goto L_0x00ad;	 Catch:{ all -> 0x00c0 }
    L_0x00a3:
        r11 = r6.element;	 Catch:{ all -> 0x00c0 }
        r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r11);	 Catch:{ all -> 0x00c0 }
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        return r11;
    L_0x00ad:
        r13 = r6.element;	 Catch:{ all -> 0x00c0 }
        r13 = r13 + r3;	 Catch:{ all -> 0x00c0 }
        r6.element = r13;	 Catch:{ all -> 0x00c0 }
        r13 = r7;	 Catch:{ all -> 0x00c0 }
        r7 = r8;	 Catch:{ all -> 0x00c0 }
        goto L_0x0074;	 Catch:{ all -> 0x00c0 }
    L_0x00b5:
        r11 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00c0 }
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        r11 = -1;
        r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r11);
        return r11;
    L_0x00c0:
        r11 = move-exception;
        goto L_0x00c5;
    L_0x00c2:
        r12 = move-exception;
        r2 = r11;
        r11 = r12;
    L_0x00c5:
        throw r11;	 Catch:{ all -> 0x00c6 }
    L_0x00c6:
        r12 = move-exception;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r11);
        goto L_0x00cc;
    L_0x00cb:
        throw r12;
    L_0x00cc:
        goto L_0x00cb;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.indexOf(kotlinx.coroutines.channels.ReceiveChannel, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object indexOfFirst(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r11, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Integer> r13) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r13 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$indexOfFirst$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r13;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$indexOfFirst$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$indexOfFirst$1;
        r0.<init>(r13);
    L_0x0018:
        r13 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x005b;
    L_0x0023:
        if (r2 != r3) goto L_0x0053;
    L_0x0025:
        r11 = r0.L$7;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r0.L$6;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r2 = r0.L$5;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$4;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$2;
        r6 = (kotlin.jvm.internal.Ref.IntRef) r6;
        r7 = r0.L$1;
        r7 = (kotlin.jvm.functions.Function1) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r13);	 Catch:{ all -> 0x004f }
        r9 = r8;
        r8 = r12;
        r12 = r9;
        r10 = r4;
        r4 = r2;
        r2 = r10;
        goto L_0x0093;
    L_0x004f:
        r11 = move-exception;
        r2 = r4;
        goto L_0x00dc;
    L_0x0053:
        r11 = new java.lang.IllegalStateException;
        r12 = "call to 'resume' before 'invoke' with coroutine";
        r11.<init>(r12);
        throw r11;
    L_0x005b:
        kotlin.ResultKt.throwOnFailure(r13);
        r13 = new kotlin.jvm.internal.Ref$IntRef;
        r13.<init>();
        r2 = 0;
        r13.element = r2;
        r2 = 0;
        r4 = r11.iterator();	 Catch:{ all -> 0x00d9 }
        r5 = r11;
        r6 = r13;
        r7 = r1;
        r1 = r5;
        r13 = r12;
        r11 = r4;
        r12 = r1;
        r4 = r2;
        r2 = r12;
    L_0x0074:
        r0.L$0 = r12;	 Catch:{ all -> 0x00d7 }
        r0.L$1 = r13;	 Catch:{ all -> 0x00d7 }
        r0.L$2 = r6;	 Catch:{ all -> 0x00d7 }
        r0.L$3 = r1;	 Catch:{ all -> 0x00d7 }
        r0.L$4 = r2;	 Catch:{ all -> 0x00d7 }
        r0.L$5 = r4;	 Catch:{ all -> 0x00d7 }
        r0.L$6 = r5;	 Catch:{ all -> 0x00d7 }
        r0.L$7 = r11;	 Catch:{ all -> 0x00d7 }
        r0.label = r3;	 Catch:{ all -> 0x00d7 }
        r8 = r11.hasNext(r0);	 Catch:{ all -> 0x00d7 }
        if (r8 != r7) goto L_0x008d;	 Catch:{ all -> 0x00d7 }
    L_0x008c:
        return r7;	 Catch:{ all -> 0x00d7 }
    L_0x008d:
        r9 = r7;	 Catch:{ all -> 0x00d7 }
        r7 = r13;	 Catch:{ all -> 0x00d7 }
        r13 = r8;	 Catch:{ all -> 0x00d7 }
        r8 = r5;	 Catch:{ all -> 0x00d7 }
        r5 = r1;	 Catch:{ all -> 0x00d7 }
        r1 = r9;	 Catch:{ all -> 0x00d7 }
    L_0x0093:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x00d7 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x00d7 }
        if (r13 == 0) goto L_0x00c6;	 Catch:{ all -> 0x00d7 }
    L_0x009b:
        r13 = r11.next();	 Catch:{ all -> 0x00d7 }
        r13 = r7.invoke(r13);	 Catch:{ all -> 0x00d7 }
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x00d7 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x00d7 }
        if (r13 == 0) goto L_0x00bc;	 Catch:{ all -> 0x00d7 }
    L_0x00ab:
        r11 = r6.element;	 Catch:{ all -> 0x00d7 }
        r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r11);	 Catch:{ all -> 0x00d7 }
        r12 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r12);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r12);
        return r11;
    L_0x00bc:
        r13 = r6.element;	 Catch:{ all -> 0x00d7 }
        r13 = r13 + r3;	 Catch:{ all -> 0x00d7 }
        r6.element = r13;	 Catch:{ all -> 0x00d7 }
        r13 = r7;	 Catch:{ all -> 0x00d7 }
        r7 = r1;	 Catch:{ all -> 0x00d7 }
        r1 = r5;	 Catch:{ all -> 0x00d7 }
        r5 = r8;	 Catch:{ all -> 0x00d7 }
        goto L_0x0074;	 Catch:{ all -> 0x00d7 }
    L_0x00c6:
        r11 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00d7 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        r11 = -1;
        r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r11);
        return r11;
    L_0x00d7:
        r11 = move-exception;
        goto L_0x00dc;
    L_0x00d9:
        r12 = move-exception;
        r2 = r11;
        r11 = r12;
    L_0x00dc:
        throw r11;	 Catch:{ all -> 0x00dd }
    L_0x00dd:
        r12 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r11);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00e9;
    L_0x00e8:
        throw r12;
    L_0x00e9:
        goto L_0x00e8;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.indexOfFirst(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object indexOfLast(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Integer> r14) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r14 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$indexOfLast$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r14;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$indexOfLast$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$indexOfLast$1;
        r0.<init>(r14);
    L_0x0018:
        r14 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0061;
    L_0x0023:
        if (r2 != r3) goto L_0x0059;
    L_0x0025:
        r12 = r0.L$8;
        r12 = (kotlinx.coroutines.channels.ChannelIterator) r12;
        r13 = r0.L$7;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        r2 = r0.L$6;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$5;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$4;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$3;
        r6 = (kotlin.jvm.internal.Ref.IntRef) r6;
        r7 = r0.L$2;
        r7 = (kotlin.jvm.internal.Ref.IntRef) r7;
        r8 = r0.L$1;
        r8 = (kotlin.jvm.functions.Function1) r8;
        r9 = r0.L$0;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        kotlin.ResultKt.throwOnFailure(r14);	 Catch:{ all -> 0x0055 }
        r10 = r5;
        r5 = r13;
        r13 = r9;
        r9 = r1;
        r1 = r10;
        r11 = r4;
        r4 = r2;
        r2 = r11;
        goto L_0x00a1;
    L_0x0055:
        r12 = move-exception;
        r2 = r4;
        goto L_0x00dc;
    L_0x0059:
        r12 = new java.lang.IllegalStateException;
        r13 = "call to 'resume' before 'invoke' with coroutine";
        r12.<init>(r13);
        throw r12;
    L_0x0061:
        kotlin.ResultKt.throwOnFailure(r14);
        r14 = new kotlin.jvm.internal.Ref$IntRef;
        r14.<init>();
        r2 = -1;
        r14.element = r2;
        r2 = new kotlin.jvm.internal.Ref$IntRef;
        r2.<init>();
        r4 = 0;
        r2.element = r4;
        r4 = 0;
        r5 = r12.iterator();	 Catch:{ all -> 0x00d9 }
        r7 = r14;
        r8 = r1;
        r6 = r2;
        r1 = r12;
        r2 = r1;
        r14 = r13;
        r13 = r2;
        r12 = r5;
        r5 = r13;
    L_0x0082:
        r0.L$0 = r13;	 Catch:{ all -> 0x00d7 }
        r0.L$1 = r14;	 Catch:{ all -> 0x00d7 }
        r0.L$2 = r7;	 Catch:{ all -> 0x00d7 }
        r0.L$3 = r6;	 Catch:{ all -> 0x00d7 }
        r0.L$4 = r1;	 Catch:{ all -> 0x00d7 }
        r0.L$5 = r2;	 Catch:{ all -> 0x00d7 }
        r0.L$6 = r4;	 Catch:{ all -> 0x00d7 }
        r0.L$7 = r5;	 Catch:{ all -> 0x00d7 }
        r0.L$8 = r12;	 Catch:{ all -> 0x00d7 }
        r0.label = r3;	 Catch:{ all -> 0x00d7 }
        r9 = r12.hasNext(r0);	 Catch:{ all -> 0x00d7 }
        if (r9 != r8) goto L_0x009d;	 Catch:{ all -> 0x00d7 }
    L_0x009c:
        return r8;	 Catch:{ all -> 0x00d7 }
    L_0x009d:
        r10 = r8;	 Catch:{ all -> 0x00d7 }
        r8 = r14;	 Catch:{ all -> 0x00d7 }
        r14 = r9;	 Catch:{ all -> 0x00d7 }
        r9 = r10;	 Catch:{ all -> 0x00d7 }
    L_0x00a1:
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x00d7 }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x00d7 }
        if (r14 == 0) goto L_0x00c5;	 Catch:{ all -> 0x00d7 }
    L_0x00a9:
        r14 = r12.next();	 Catch:{ all -> 0x00d7 }
        r14 = r8.invoke(r14);	 Catch:{ all -> 0x00d7 }
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x00d7 }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x00d7 }
        if (r14 == 0) goto L_0x00bd;	 Catch:{ all -> 0x00d7 }
    L_0x00b9:
        r14 = r6.element;	 Catch:{ all -> 0x00d7 }
        r7.element = r14;	 Catch:{ all -> 0x00d7 }
    L_0x00bd:
        r14 = r6.element;	 Catch:{ all -> 0x00d7 }
        r14 = r14 + r3;	 Catch:{ all -> 0x00d7 }
        r6.element = r14;	 Catch:{ all -> 0x00d7 }
        r14 = r8;	 Catch:{ all -> 0x00d7 }
        r8 = r9;	 Catch:{ all -> 0x00d7 }
        goto L_0x0082;	 Catch:{ all -> 0x00d7 }
    L_0x00c5:
        r12 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00d7 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        r12 = r7.element;
        r12 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r12);
        return r12;
    L_0x00d7:
        r12 = move-exception;
        goto L_0x00dc;
    L_0x00d9:
        r13 = move-exception;
        r2 = r12;
        r12 = r13;
    L_0x00dc:
        throw r12;	 Catch:{ all -> 0x00dd }
    L_0x00dd:
        r13 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r12);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00e9;
    L_0x00e8:
        throw r13;
    L_0x00e9:
        goto L_0x00e8;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.indexOfLast(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object last(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r10) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r10 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$last$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r10;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$last$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$last$1;
        r0.<init>(r10);
    L_0x0018:
        r10 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 2;
        r4 = 1;
        if (r2 == 0) goto L_0x006d;
    L_0x0024:
        if (r2 == r4) goto L_0x0050;
    L_0x0026:
        if (r2 != r3) goto L_0x0048;
    L_0x0028:
        r9 = r0.L$5;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ChannelIterator) r2;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$2;
        r5 = (java.lang.Throwable) r5;
        r6 = r0.L$1;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r10);	 Catch:{ all -> 0x0043 }
        goto L_0x00ba;
    L_0x0043:
        r9 = move-exception;
        r10 = r9;
        r9 = r6;
        goto L_0x00d5;
    L_0x0048:
        r9 = new java.lang.IllegalStateException;
        r10 = "call to 'resume' before 'invoke' with coroutine";
        r9.<init>(r10);
        throw r9;
    L_0x0050:
        r9 = r0.L$4;
        r9 = (kotlinx.coroutines.channels.ChannelIterator) r9;
        r2 = r0.L$3;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r4 = r0.L$2;
        r4 = (java.lang.Throwable) r4;
        r5 = r0.L$1;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$0;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        kotlin.ResultKt.throwOnFailure(r10);	 Catch:{ all -> 0x0068 }
        goto L_0x008f;
    L_0x0068:
        r9 = move-exception;
        r10 = r9;
        r9 = r5;
        goto L_0x00d5;
    L_0x006d:
        kotlin.ResultKt.throwOnFailure(r10);
        r10 = 0;
        r2 = r9.iterator();	 Catch:{ all -> 0x00d4 }
        r0.L$0 = r9;	 Catch:{ all -> 0x00d4 }
        r0.L$1 = r9;	 Catch:{ all -> 0x00d4 }
        r0.L$2 = r10;	 Catch:{ all -> 0x00d4 }
        r0.L$3 = r9;	 Catch:{ all -> 0x00d4 }
        r0.L$4 = r2;	 Catch:{ all -> 0x00d4 }
        r0.label = r4;	 Catch:{ all -> 0x00d4 }
        r4 = r2.hasNext(r0);	 Catch:{ all -> 0x00d4 }
        if (r4 != r1) goto L_0x0088;
    L_0x0087:
        return r1;
    L_0x0088:
        r5 = r9;
        r6 = r5;
        r9 = r2;
        r2 = r6;
        r8 = r4;
        r4 = r10;
        r10 = r8;
    L_0x008f:
        r10 = (java.lang.Boolean) r10;	 Catch:{ all -> 0x0068 }
        r10 = r10.booleanValue();	 Catch:{ all -> 0x0068 }
        if (r10 == 0) goto L_0x00cc;	 Catch:{ all -> 0x0068 }
    L_0x0097:
        r10 = r9.next();	 Catch:{ all -> 0x0068 }
        r7 = r6;
        r8 = r2;
        r2 = r9;
        r9 = r5;
        r5 = r4;
        r4 = r8;
    L_0x00a1:
        r0.L$0 = r7;	 Catch:{ all -> 0x00d4 }
        r0.L$1 = r9;	 Catch:{ all -> 0x00d4 }
        r0.L$2 = r5;	 Catch:{ all -> 0x00d4 }
        r0.L$3 = r4;	 Catch:{ all -> 0x00d4 }
        r0.L$4 = r2;	 Catch:{ all -> 0x00d4 }
        r0.L$5 = r10;	 Catch:{ all -> 0x00d4 }
        r0.label = r3;	 Catch:{ all -> 0x00d4 }
        r6 = r2.hasNext(r0);	 Catch:{ all -> 0x00d4 }
        if (r6 != r1) goto L_0x00b6;
    L_0x00b5:
        return r1;
    L_0x00b6:
        r8 = r6;
        r6 = r9;
        r9 = r10;
        r10 = r8;
    L_0x00ba:
        r10 = (java.lang.Boolean) r10;	 Catch:{ all -> 0x0043 }
        r10 = r10.booleanValue();	 Catch:{ all -> 0x0043 }
        if (r10 == 0) goto L_0x00c8;	 Catch:{ all -> 0x0043 }
    L_0x00c2:
        r10 = r2.next();	 Catch:{ all -> 0x0043 }
        r9 = r6;
        goto L_0x00a1;
    L_0x00c8:
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r5);
        return r9;
    L_0x00cc:
        r9 = new java.util.NoSuchElementException;	 Catch:{ all -> 0x0068 }
        r10 = "ReceiveChannel is empty.";	 Catch:{ all -> 0x0068 }
        r9.<init>(r10);	 Catch:{ all -> 0x0068 }
        throw r9;	 Catch:{ all -> 0x0068 }
    L_0x00d4:
        r10 = move-exception;
    L_0x00d5:
        throw r10;	 Catch:{ all -> 0x00d6 }
    L_0x00d6:
        r0 = move-exception;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r9, r10);
        goto L_0x00dc;
    L_0x00db:
        throw r0;
    L_0x00dc:
        goto L_0x00db;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.last(kotlinx.coroutines.channels.ReceiveChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object last(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r15) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r15 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$last$3;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r15;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$last$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$last$3;
        r0.<init>(r15);
    L_0x0018:
        r15 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 0;
        r4 = 1;
        if (r2 == 0) goto L_0x0062;
    L_0x0024:
        if (r2 != r4) goto L_0x005a;
    L_0x0026:
        r13 = r0.L$8;
        r13 = (kotlinx.coroutines.channels.ChannelIterator) r13;
        r14 = r0.L$7;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        r2 = r0.L$6;
        r2 = (java.lang.Throwable) r2;
        r3 = r0.L$5;
        r3 = (kotlinx.coroutines.channels.ReceiveChannel) r3;
        r5 = r0.L$4;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$3;
        r6 = (kotlin.jvm.internal.Ref.BooleanRef) r6;
        r7 = r0.L$2;
        r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7;
        r8 = r0.L$1;
        r8 = (kotlin.jvm.functions.Function1) r8;
        r9 = r0.L$0;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        kotlin.ResultKt.throwOnFailure(r15);	 Catch:{ all -> 0x0056 }
        r11 = r5;
        r5 = r14;
        r14 = r9;
        r9 = r1;
        r1 = r11;
        r12 = r3;
        r3 = r2;
        r2 = r12;
        goto L_0x00a0;
    L_0x0056:
        r13 = move-exception;
        r2 = r3;
        goto L_0x00de;
    L_0x005a:
        r13 = new java.lang.IllegalStateException;
        r14 = "call to 'resume' before 'invoke' with coroutine";
        r13.<init>(r14);
        throw r13;
    L_0x0062:
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = new kotlin.jvm.internal.Ref$ObjectRef;
        r15.<init>();
        r15.element = r3;
        r2 = new kotlin.jvm.internal.Ref$BooleanRef;
        r2.<init>();
        r5 = 0;
        r2.element = r5;
        r5 = r13.iterator();	 Catch:{ all -> 0x00db }
        r7 = r15;
        r8 = r1;
        r6 = r2;
        r1 = r13;
        r2 = r1;
        r15 = r14;
        r14 = r2;
        r13 = r5;
        r5 = r14;
    L_0x0081:
        r0.L$0 = r14;	 Catch:{ all -> 0x00d9 }
        r0.L$1 = r15;	 Catch:{ all -> 0x00d9 }
        r0.L$2 = r7;	 Catch:{ all -> 0x00d9 }
        r0.L$3 = r6;	 Catch:{ all -> 0x00d9 }
        r0.L$4 = r1;	 Catch:{ all -> 0x00d9 }
        r0.L$5 = r2;	 Catch:{ all -> 0x00d9 }
        r0.L$6 = r3;	 Catch:{ all -> 0x00d9 }
        r0.L$7 = r5;	 Catch:{ all -> 0x00d9 }
        r0.L$8 = r13;	 Catch:{ all -> 0x00d9 }
        r0.label = r4;	 Catch:{ all -> 0x00d9 }
        r9 = r13.hasNext(r0);	 Catch:{ all -> 0x00d9 }
        if (r9 != r8) goto L_0x009c;	 Catch:{ all -> 0x00d9 }
    L_0x009b:
        return r8;	 Catch:{ all -> 0x00d9 }
    L_0x009c:
        r11 = r8;	 Catch:{ all -> 0x00d9 }
        r8 = r15;	 Catch:{ all -> 0x00d9 }
        r15 = r9;	 Catch:{ all -> 0x00d9 }
        r9 = r11;	 Catch:{ all -> 0x00d9 }
    L_0x00a0:
        r15 = (java.lang.Boolean) r15;	 Catch:{ all -> 0x00d9 }
        r15 = r15.booleanValue();	 Catch:{ all -> 0x00d9 }
        if (r15 == 0) goto L_0x00bf;	 Catch:{ all -> 0x00d9 }
    L_0x00a8:
        r15 = r13.next();	 Catch:{ all -> 0x00d9 }
        r10 = r8.invoke(r15);	 Catch:{ all -> 0x00d9 }
        r10 = (java.lang.Boolean) r10;	 Catch:{ all -> 0x00d9 }
        r10 = r10.booleanValue();	 Catch:{ all -> 0x00d9 }
        if (r10 == 0) goto L_0x00bc;	 Catch:{ all -> 0x00d9 }
    L_0x00b8:
        r7.element = r15;	 Catch:{ all -> 0x00d9 }
        r6.element = r4;	 Catch:{ all -> 0x00d9 }
    L_0x00bc:
        r15 = r8;	 Catch:{ all -> 0x00d9 }
        r8 = r9;	 Catch:{ all -> 0x00d9 }
        goto L_0x0081;	 Catch:{ all -> 0x00d9 }
    L_0x00bf:
        r13 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00d9 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        r13 = r6.element;
        if (r13 == 0) goto L_0x00d1;
    L_0x00ce:
        r13 = r7.element;
        return r13;
    L_0x00d1:
        r13 = new java.util.NoSuchElementException;
        r14 = "ReceiveChannel contains no element matching the predicate.";
        r13.<init>(r14);
        throw r13;
    L_0x00d9:
        r13 = move-exception;
        goto L_0x00de;
    L_0x00db:
        r14 = move-exception;
        r2 = r13;
        r13 = r14;
    L_0x00de:
        throw r13;	 Catch:{ all -> 0x00df }
    L_0x00df:
        r14 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r13);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x00eb;
    L_0x00ea:
        throw r14;
    L_0x00eb:
        goto L_0x00ea;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.last(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object lastIndexOf(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r12, E r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Integer> r14) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r14 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$lastIndexOf$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r14;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$lastIndexOf$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$lastIndexOf$1;
        r0.<init>(r14);
    L_0x0018:
        r14 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x005f;
    L_0x0023:
        if (r2 != r3) goto L_0x0057;
    L_0x0025:
        r12 = r0.L$8;
        r12 = (kotlinx.coroutines.channels.ChannelIterator) r12;
        r13 = r0.L$7;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        r2 = r0.L$6;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$5;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$4;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$3;
        r6 = (kotlin.jvm.internal.Ref.IntRef) r6;
        r7 = r0.L$2;
        r7 = (kotlin.jvm.internal.Ref.IntRef) r7;
        r8 = r0.L$1;
        r9 = r0.L$0;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        kotlin.ResultKt.throwOnFailure(r14);	 Catch:{ all -> 0x0053 }
        r10 = r5;
        r5 = r13;
        r13 = r9;
        r9 = r1;
        r1 = r10;
        r11 = r4;
        r4 = r2;
        r2 = r11;
        goto L_0x009f;
    L_0x0053:
        r12 = move-exception;
        r2 = r4;
        goto L_0x00ce;
    L_0x0057:
        r12 = new java.lang.IllegalStateException;
        r13 = "call to 'resume' before 'invoke' with coroutine";
        r12.<init>(r13);
        throw r12;
    L_0x005f:
        kotlin.ResultKt.throwOnFailure(r14);
        r14 = new kotlin.jvm.internal.Ref$IntRef;
        r14.<init>();
        r2 = -1;
        r14.element = r2;
        r2 = new kotlin.jvm.internal.Ref$IntRef;
        r2.<init>();
        r4 = 0;
        r2.element = r4;
        r4 = 0;
        r5 = r12.iterator();	 Catch:{ all -> 0x00cb }
        r7 = r14;
        r8 = r1;
        r6 = r2;
        r1 = r12;
        r2 = r1;
        r14 = r13;
        r13 = r2;
        r12 = r5;
        r5 = r13;
    L_0x0080:
        r0.L$0 = r13;	 Catch:{ all -> 0x00c9 }
        r0.L$1 = r14;	 Catch:{ all -> 0x00c9 }
        r0.L$2 = r7;	 Catch:{ all -> 0x00c9 }
        r0.L$3 = r6;	 Catch:{ all -> 0x00c9 }
        r0.L$4 = r1;	 Catch:{ all -> 0x00c9 }
        r0.L$5 = r2;	 Catch:{ all -> 0x00c9 }
        r0.L$6 = r4;	 Catch:{ all -> 0x00c9 }
        r0.L$7 = r5;	 Catch:{ all -> 0x00c9 }
        r0.L$8 = r12;	 Catch:{ all -> 0x00c9 }
        r0.label = r3;	 Catch:{ all -> 0x00c9 }
        r9 = r12.hasNext(r0);	 Catch:{ all -> 0x00c9 }
        if (r9 != r8) goto L_0x009b;	 Catch:{ all -> 0x00c9 }
    L_0x009a:
        return r8;	 Catch:{ all -> 0x00c9 }
    L_0x009b:
        r10 = r8;	 Catch:{ all -> 0x00c9 }
        r8 = r14;	 Catch:{ all -> 0x00c9 }
        r14 = r9;	 Catch:{ all -> 0x00c9 }
        r9 = r10;	 Catch:{ all -> 0x00c9 }
    L_0x009f:
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x00c9 }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x00c9 }
        if (r14 == 0) goto L_0x00bd;	 Catch:{ all -> 0x00c9 }
    L_0x00a7:
        r14 = r12.next();	 Catch:{ all -> 0x00c9 }
        r14 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r14);	 Catch:{ all -> 0x00c9 }
        if (r14 == 0) goto L_0x00b5;	 Catch:{ all -> 0x00c9 }
    L_0x00b1:
        r14 = r6.element;	 Catch:{ all -> 0x00c9 }
        r7.element = r14;	 Catch:{ all -> 0x00c9 }
    L_0x00b5:
        r14 = r6.element;	 Catch:{ all -> 0x00c9 }
        r14 = r14 + r3;	 Catch:{ all -> 0x00c9 }
        r6.element = r14;	 Catch:{ all -> 0x00c9 }
        r14 = r8;	 Catch:{ all -> 0x00c9 }
        r8 = r9;	 Catch:{ all -> 0x00c9 }
        goto L_0x0080;	 Catch:{ all -> 0x00c9 }
    L_0x00bd:
        r12 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00c9 }
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        r12 = r7.element;
        r12 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r12);
        return r12;
    L_0x00c9:
        r12 = move-exception;
        goto L_0x00ce;
    L_0x00cb:
        r13 = move-exception;
        r2 = r12;
        r12 = r13;
    L_0x00ce:
        throw r12;	 Catch:{ all -> 0x00cf }
    L_0x00cf:
        r13 = move-exception;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r12);
        goto L_0x00d5;
    L_0x00d4:
        throw r13;
    L_0x00d5:
        goto L_0x00d4;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.lastIndexOf(kotlinx.coroutines.channels.ReceiveChannel, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object lastOrNull(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r10) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r10 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$lastOrNull$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r10;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$lastOrNull$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$lastOrNull$1;
        r0.<init>(r10);
    L_0x0018:
        r10 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 0;
        r4 = 2;
        r5 = 1;
        if (r2 == 0) goto L_0x0069;
    L_0x0025:
        if (r2 == r5) goto L_0x004c;
    L_0x0027:
        if (r2 != r4) goto L_0x0044;
    L_0x0029:
        r9 = r0.L$5;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ChannelIterator) r2;
        r3 = r0.L$3;
        r3 = (kotlinx.coroutines.channels.ReceiveChannel) r3;
        r5 = r0.L$2;
        r5 = (java.lang.Throwable) r5;
        r6 = r0.L$1;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r10);	 Catch:{ all -> 0x0064 }
        goto L_0x00b5;
    L_0x0044:
        r9 = new java.lang.IllegalStateException;
        r10 = "call to 'resume' before 'invoke' with coroutine";
        r9.<init>(r10);
        throw r9;
    L_0x004c:
        r9 = r0.L$4;
        r9 = (kotlinx.coroutines.channels.ChannelIterator) r9;
        r2 = r0.L$3;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r5 = r0.L$2;
        r5 = (java.lang.Throwable) r5;
        r6 = r0.L$1;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r10);	 Catch:{ all -> 0x0064 }
        goto L_0x0089;
    L_0x0064:
        r9 = move-exception;
        r10 = r9;
        r9 = r6;
        goto L_0x00c7;
    L_0x0069:
        kotlin.ResultKt.throwOnFailure(r10);
        r10 = r9.iterator();	 Catch:{ all -> 0x00c6 }
        r0.L$0 = r9;	 Catch:{ all -> 0x00c6 }
        r0.L$1 = r9;	 Catch:{ all -> 0x00c6 }
        r0.L$2 = r3;	 Catch:{ all -> 0x00c6 }
        r0.L$3 = r9;	 Catch:{ all -> 0x00c6 }
        r0.L$4 = r10;	 Catch:{ all -> 0x00c6 }
        r0.label = r5;	 Catch:{ all -> 0x00c6 }
        r2 = r10.hasNext(r0);	 Catch:{ all -> 0x00c6 }
        if (r2 != r1) goto L_0x0083;
    L_0x0082:
        return r1;
    L_0x0083:
        r6 = r9;
        r7 = r6;
        r5 = r3;
        r9 = r10;
        r10 = r2;
        r2 = r7;
    L_0x0089:
        r10 = (java.lang.Boolean) r10;	 Catch:{ all -> 0x0064 }
        r10 = r10.booleanValue();	 Catch:{ all -> 0x0064 }
        if (r10 != 0) goto L_0x0095;
    L_0x0091:
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r5);
        return r3;
    L_0x0095:
        r10 = r9.next();	 Catch:{ all -> 0x0064 }
        r3 = r2;
        r2 = r9;
    L_0x009b:
        r9 = r6;
        r0.L$0 = r7;	 Catch:{ all -> 0x00c6 }
        r0.L$1 = r9;	 Catch:{ all -> 0x00c6 }
        r0.L$2 = r5;	 Catch:{ all -> 0x00c6 }
        r0.L$3 = r3;	 Catch:{ all -> 0x00c6 }
        r0.L$4 = r2;	 Catch:{ all -> 0x00c6 }
        r0.L$5 = r10;	 Catch:{ all -> 0x00c6 }
        r0.label = r4;	 Catch:{ all -> 0x00c6 }
        r6 = r2.hasNext(r0);	 Catch:{ all -> 0x00c6 }
        if (r6 != r1) goto L_0x00b1;
    L_0x00b0:
        return r1;
    L_0x00b1:
        r8 = r6;
        r6 = r9;
        r9 = r10;
        r10 = r8;
    L_0x00b5:
        r10 = (java.lang.Boolean) r10;	 Catch:{ all -> 0x0064 }
        r10 = r10.booleanValue();	 Catch:{ all -> 0x0064 }
        if (r10 == 0) goto L_0x00c2;	 Catch:{ all -> 0x0064 }
    L_0x00bd:
        r10 = r2.next();	 Catch:{ all -> 0x0064 }
        goto L_0x009b;
    L_0x00c2:
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r5);
        return r9;
    L_0x00c6:
        r10 = move-exception;
    L_0x00c7:
        throw r10;	 Catch:{ all -> 0x00c8 }
    L_0x00c8:
        r0 = move-exception;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r9, r10);
        goto L_0x00ce;
    L_0x00cd:
        throw r0;
    L_0x00ce:
        goto L_0x00cd;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.lastOrNull(kotlinx.coroutines.channels.ReceiveChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object lastOrNull(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r14) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r14 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$lastOrNull$3;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r14;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$lastOrNull$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$lastOrNull$3;
        r0.<init>(r14);
    L_0x0018:
        r14 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 0;
        r4 = 1;
        if (r2 == 0) goto L_0x005e;
    L_0x0024:
        if (r2 != r4) goto L_0x0056;
    L_0x0026:
        r12 = r0.L$7;
        r12 = (kotlinx.coroutines.channels.ChannelIterator) r12;
        r13 = r0.L$6;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        r2 = r0.L$5;
        r2 = (java.lang.Throwable) r2;
        r3 = r0.L$4;
        r3 = (kotlinx.coroutines.channels.ReceiveChannel) r3;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$2;
        r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6;
        r7 = r0.L$1;
        r7 = (kotlin.jvm.functions.Function1) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r14);	 Catch:{ all -> 0x0052 }
        r10 = r5;
        r5 = r13;
        r13 = r8;
        r8 = r1;
        r1 = r10;
        r11 = r3;
        r3 = r2;
        r2 = r11;
        goto L_0x0091;
    L_0x0052:
        r12 = move-exception;
        r2 = r3;
        goto L_0x00c1;
    L_0x0056:
        r12 = new java.lang.IllegalStateException;
        r13 = "call to 'resume' before 'invoke' with coroutine";
        r12.<init>(r13);
        throw r12;
    L_0x005e:
        kotlin.ResultKt.throwOnFailure(r14);
        r14 = new kotlin.jvm.internal.Ref$ObjectRef;
        r14.<init>();
        r14.element = r3;
        r2 = r12.iterator();	 Catch:{ all -> 0x00be }
        r5 = r12;
        r6 = r14;
        r7 = r1;
        r1 = r5;
        r14 = r13;
        r12 = r2;
        r13 = r1;
        r2 = r13;
    L_0x0074:
        r0.L$0 = r13;	 Catch:{ all -> 0x00bc }
        r0.L$1 = r14;	 Catch:{ all -> 0x00bc }
        r0.L$2 = r6;	 Catch:{ all -> 0x00bc }
        r0.L$3 = r1;	 Catch:{ all -> 0x00bc }
        r0.L$4 = r2;	 Catch:{ all -> 0x00bc }
        r0.L$5 = r3;	 Catch:{ all -> 0x00bc }
        r0.L$6 = r5;	 Catch:{ all -> 0x00bc }
        r0.L$7 = r12;	 Catch:{ all -> 0x00bc }
        r0.label = r4;	 Catch:{ all -> 0x00bc }
        r8 = r12.hasNext(r0);	 Catch:{ all -> 0x00bc }
        if (r8 != r7) goto L_0x008d;	 Catch:{ all -> 0x00bc }
    L_0x008c:
        return r7;	 Catch:{ all -> 0x00bc }
    L_0x008d:
        r10 = r7;	 Catch:{ all -> 0x00bc }
        r7 = r14;	 Catch:{ all -> 0x00bc }
        r14 = r8;	 Catch:{ all -> 0x00bc }
        r8 = r10;	 Catch:{ all -> 0x00bc }
    L_0x0091:
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x00bc }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x00bc }
        if (r14 == 0) goto L_0x00ae;	 Catch:{ all -> 0x00bc }
    L_0x0099:
        r14 = r12.next();	 Catch:{ all -> 0x00bc }
        r9 = r7.invoke(r14);	 Catch:{ all -> 0x00bc }
        r9 = (java.lang.Boolean) r9;	 Catch:{ all -> 0x00bc }
        r9 = r9.booleanValue();	 Catch:{ all -> 0x00bc }
        if (r9 == 0) goto L_0x00ab;	 Catch:{ all -> 0x00bc }
    L_0x00a9:
        r6.element = r14;	 Catch:{ all -> 0x00bc }
    L_0x00ab:
        r14 = r7;	 Catch:{ all -> 0x00bc }
        r7 = r8;	 Catch:{ all -> 0x00bc }
        goto L_0x0074;	 Catch:{ all -> 0x00bc }
    L_0x00ae:
        r12 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00bc }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        r12 = r6.element;
        return r12;
    L_0x00bc:
        r12 = move-exception;
        goto L_0x00c1;
    L_0x00be:
        r13 = move-exception;
        r2 = r12;
        r12 = r13;
    L_0x00c1:
        throw r12;	 Catch:{ all -> 0x00c2 }
    L_0x00c2:
        r13 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r12);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x00ce;
    L_0x00cd:
        throw r13;
    L_0x00ce:
        goto L_0x00cd;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.lastOrNull(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    public static final <E> Object single(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super E> continuation) {
        Continuation continuation2;
        ReceiveChannel<? extends E> coroutine_suspended;
        int i;
        ChannelIterator it;
        ReceiveChannel<? extends E> hasNext;
        ReceiveChannel receiveChannel2;
        Object obj;
        Object obj2;
        Continuation<? super E> continuation3;
        Throwable th;
        Throwable th2;
        ReceiveChannel receiveChannel3;
        if (continuation instanceof ChannelsKt__Channels_commonKt$single$1) {
            continuation2 = (ChannelsKt__Channels_commonKt$single$1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    try {
                        it = receiveChannel.iterator();
                        continuation2.L$0 = receiveChannel;
                        continuation2.L$1 = receiveChannel;
                        continuation2.L$2 = null;
                        continuation2.L$3 = receiveChannel;
                        continuation2.L$4 = it;
                        continuation2.label = 1;
                        hasNext = it.hasNext(continuation2);
                        if (hasNext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel2 = receiveChannel;
                        obj = receiveChannel2;
                        receiveChannel = it;
                        obj2 = obj;
                        continuation3 = hasNext;
                        th = null;
                        continuation = continuation3;
                    } catch (Continuation<? super E> continuation4) {
                        receiveChannel2 = receiveChannel;
                        receiveChannel = continuation4;
                        throw receiveChannel;
                    }
                } else if (i != 1) {
                    receiveChannel = (ChannelIterator) continuation2.L$4;
                    obj2 = (ReceiveChannel) continuation2.L$3;
                    th = (Throwable) continuation2.L$2;
                    receiveChannel2 = (ReceiveChannel) continuation2.L$1;
                    obj = (ReceiveChannel) continuation2.L$0;
                    try {
                        ResultKt.throwOnFailure(continuation4);
                    } catch (Throwable th3) {
                        receiveChannel = th3;
                        throw receiveChannel;
                    }
                } else if (i != 2) {
                    receiveChannel = continuation2.L$5;
                    ChannelIterator channelIterator = (ChannelIterator) continuation2.L$4;
                    ReceiveChannel receiveChannel4 = (ReceiveChannel) continuation2.L$3;
                    th2 = (Throwable) continuation2.L$2;
                    receiveChannel3 = (ReceiveChannel) continuation2.L$1;
                    ReceiveChannel receiveChannel5 = (ReceiveChannel) continuation2.L$0;
                    try {
                        ResultKt.throwOnFailure(continuation4);
                        continuation3 = continuation4;
                        continuation4 = receiveChannel;
                        receiveChannel = continuation3;
                        if (((Boolean) receiveChannel).booleanValue() != null) {
                            ChannelsKt.cancelConsumed(receiveChannel3, th2);
                            return continuation4;
                        }
                        throw new IllegalArgumentException("ReceiveChannel has more than one element.");
                    } catch (Throwable th4) {
                        receiveChannel = th4;
                        receiveChannel2 = receiveChannel3;
                        try {
                            throw receiveChannel;
                        } catch (Throwable th5) {
                            ChannelsKt.cancelConsumed(receiveChannel2, receiveChannel);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((Boolean) continuation4).booleanValue() == null) {
                    continuation4 = receiveChannel.next();
                    continuation2.L$0 = obj;
                    continuation2.L$1 = receiveChannel2;
                    continuation2.L$2 = th;
                    continuation2.L$3 = obj2;
                    continuation2.L$4 = receiveChannel;
                    continuation2.L$5 = continuation4;
                    continuation2.label = 2;
                    receiveChannel = receiveChannel.hasNext(continuation2);
                    if (receiveChannel == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    th2 = th;
                    receiveChannel3 = receiveChannel2;
                    if (((Boolean) receiveChannel).booleanValue() != null) {
                        throw new IllegalArgumentException("ReceiveChannel has more than one element.");
                    }
                    ChannelsKt.cancelConsumed(receiveChannel3, th2);
                    return continuation4;
                }
                throw new NoSuchElementException("ReceiveChannel is empty.");
            }
        }
        continuation2 = new ChannelsKt__Channels_commonKt$single$1(continuation4);
        continuation4 = continuation2.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation4);
            it = receiveChannel.iterator();
            continuation2.L$0 = receiveChannel;
            continuation2.L$1 = receiveChannel;
            continuation2.L$2 = null;
            continuation2.L$3 = receiveChannel;
            continuation2.L$4 = it;
            continuation2.label = 1;
            hasNext = it.hasNext(continuation2);
            if (hasNext == coroutine_suspended) {
                return coroutine_suspended;
            }
            receiveChannel2 = receiveChannel;
            obj = receiveChannel2;
            receiveChannel = it;
            obj2 = obj;
            continuation3 = hasNext;
            th = null;
            continuation4 = continuation3;
        } else if (i != 1) {
            receiveChannel = (ChannelIterator) continuation2.L$4;
            obj2 = (ReceiveChannel) continuation2.L$3;
            th = (Throwable) continuation2.L$2;
            receiveChannel2 = (ReceiveChannel) continuation2.L$1;
            obj = (ReceiveChannel) continuation2.L$0;
            ResultKt.throwOnFailure(continuation4);
        } else if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            receiveChannel = continuation2.L$5;
            ChannelIterator channelIterator2 = (ChannelIterator) continuation2.L$4;
            ReceiveChannel receiveChannel42 = (ReceiveChannel) continuation2.L$3;
            th2 = (Throwable) continuation2.L$2;
            receiveChannel3 = (ReceiveChannel) continuation2.L$1;
            ReceiveChannel receiveChannel52 = (ReceiveChannel) continuation2.L$0;
            ResultKt.throwOnFailure(continuation4);
            continuation3 = continuation4;
            continuation4 = receiveChannel;
            receiveChannel = continuation3;
            if (((Boolean) receiveChannel).booleanValue() != null) {
                ChannelsKt.cancelConsumed(receiveChannel3, th2);
                return continuation4;
            }
            throw new IllegalArgumentException("ReceiveChannel has more than one element.");
        }
        if (((Boolean) continuation4).booleanValue() == null) {
            throw new NoSuchElementException("ReceiveChannel is empty.");
        }
        continuation4 = receiveChannel.next();
        continuation2.L$0 = obj;
        continuation2.L$1 = receiveChannel2;
        continuation2.L$2 = th;
        continuation2.L$3 = obj2;
        continuation2.L$4 = receiveChannel;
        continuation2.L$5 = continuation4;
        continuation2.label = 2;
        receiveChannel = receiveChannel.hasNext(continuation2);
        if (receiveChannel == coroutine_suspended) {
            return coroutine_suspended;
        }
        th2 = th;
        receiveChannel3 = receiveChannel2;
        if (((Boolean) receiveChannel).booleanValue() != null) {
            throw new IllegalArgumentException("ReceiveChannel has more than one element.");
        }
        ChannelsKt.cancelConsumed(receiveChannel3, th2);
        return continuation4;
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object single(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r15) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r15 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$single$3;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r15;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$single$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$single$3;
        r0.<init>(r15);
    L_0x0018:
        r15 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 0;
        r4 = 1;
        if (r2 == 0) goto L_0x0060;
    L_0x0024:
        if (r2 != r4) goto L_0x0058;
    L_0x0026:
        r13 = r0.L$8;
        r13 = (kotlinx.coroutines.channels.ChannelIterator) r13;
        r14 = r0.L$7;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        r2 = r0.L$6;
        r2 = (java.lang.Throwable) r2;
        r3 = r0.L$5;
        r3 = (kotlinx.coroutines.channels.ReceiveChannel) r3;
        r5 = r0.L$4;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$3;
        r6 = (kotlin.jvm.internal.Ref.BooleanRef) r6;
        r7 = r0.L$2;
        r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7;
        r8 = r0.L$1;
        r8 = (kotlin.jvm.functions.Function1) r8;
        r9 = r0.L$0;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        kotlin.ResultKt.throwOnFailure(r15);	 Catch:{ all -> 0x0054 }
        r11 = r9;
        r9 = r14;
        r14 = r11;
        r12 = r3;
        r3 = r2;
        r2 = r12;
        goto L_0x00a0;
    L_0x0054:
        r13 = move-exception;
        r2 = r3;
        goto L_0x00ed;
    L_0x0058:
        r13 = new java.lang.IllegalStateException;
        r14 = "call to 'resume' before 'invoke' with coroutine";
        r13.<init>(r14);
        throw r13;
    L_0x0060:
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = new kotlin.jvm.internal.Ref$ObjectRef;
        r15.<init>();
        r15.element = r3;
        r2 = new kotlin.jvm.internal.Ref$BooleanRef;
        r2.<init>();
        r5 = 0;
        r2.element = r5;
        r5 = r13.iterator();	 Catch:{ all -> 0x00ea }
        r7 = r15;
        r8 = r1;
        r6 = r2;
        r1 = r13;
        r2 = r1;
        r15 = r14;
        r14 = r2;
        r13 = r5;
        r5 = r14;
    L_0x007f:
        r0.L$0 = r14;	 Catch:{ all -> 0x00e8 }
        r0.L$1 = r15;	 Catch:{ all -> 0x00e8 }
        r0.L$2 = r7;	 Catch:{ all -> 0x00e8 }
        r0.L$3 = r6;	 Catch:{ all -> 0x00e8 }
        r0.L$4 = r1;	 Catch:{ all -> 0x00e8 }
        r0.L$5 = r2;	 Catch:{ all -> 0x00e8 }
        r0.L$6 = r3;	 Catch:{ all -> 0x00e8 }
        r0.L$7 = r5;	 Catch:{ all -> 0x00e8 }
        r0.L$8 = r13;	 Catch:{ all -> 0x00e8 }
        r0.label = r4;	 Catch:{ all -> 0x00e8 }
        r9 = r13.hasNext(r0);	 Catch:{ all -> 0x00e8 }
        if (r9 != r8) goto L_0x009a;	 Catch:{ all -> 0x00e8 }
    L_0x0099:
        return r8;	 Catch:{ all -> 0x00e8 }
    L_0x009a:
        r11 = r8;	 Catch:{ all -> 0x00e8 }
        r8 = r15;	 Catch:{ all -> 0x00e8 }
        r15 = r9;	 Catch:{ all -> 0x00e8 }
        r9 = r5;	 Catch:{ all -> 0x00e8 }
        r5 = r1;	 Catch:{ all -> 0x00e8 }
        r1 = r11;	 Catch:{ all -> 0x00e8 }
    L_0x00a0:
        r15 = (java.lang.Boolean) r15;	 Catch:{ all -> 0x00e8 }
        r15 = r15.booleanValue();	 Catch:{ all -> 0x00e8 }
        if (r15 == 0) goto L_0x00ce;	 Catch:{ all -> 0x00e8 }
    L_0x00a8:
        r15 = r13.next();	 Catch:{ all -> 0x00e8 }
        r10 = r8.invoke(r15);	 Catch:{ all -> 0x00e8 }
        r10 = (java.lang.Boolean) r10;	 Catch:{ all -> 0x00e8 }
        r10 = r10.booleanValue();	 Catch:{ all -> 0x00e8 }
        if (r10 == 0) goto L_0x00c9;	 Catch:{ all -> 0x00e8 }
    L_0x00b8:
        r10 = r6.element;	 Catch:{ all -> 0x00e8 }
        if (r10 != 0) goto L_0x00c1;	 Catch:{ all -> 0x00e8 }
    L_0x00bc:
        r7.element = r15;	 Catch:{ all -> 0x00e8 }
        r6.element = r4;	 Catch:{ all -> 0x00e8 }
        goto L_0x00c9;	 Catch:{ all -> 0x00e8 }
    L_0x00c1:
        r13 = new java.lang.IllegalArgumentException;	 Catch:{ all -> 0x00e8 }
        r14 = "ReceiveChannel contains more than one matching element.";	 Catch:{ all -> 0x00e8 }
        r13.<init>(r14);	 Catch:{ all -> 0x00e8 }
        throw r13;	 Catch:{ all -> 0x00e8 }
    L_0x00c9:
        r15 = r8;	 Catch:{ all -> 0x00e8 }
        r8 = r1;	 Catch:{ all -> 0x00e8 }
        r1 = r5;	 Catch:{ all -> 0x00e8 }
        r5 = r9;	 Catch:{ all -> 0x00e8 }
        goto L_0x007f;	 Catch:{ all -> 0x00e8 }
    L_0x00ce:
        r13 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00e8 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        r13 = r6.element;
        if (r13 == 0) goto L_0x00e0;
    L_0x00dd:
        r13 = r7.element;
        return r13;
    L_0x00e0:
        r13 = new java.util.NoSuchElementException;
        r14 = "ReceiveChannel contains no element matching the predicate.";
        r13.<init>(r14);
        throw r13;
    L_0x00e8:
        r13 = move-exception;
        goto L_0x00ed;
    L_0x00ea:
        r14 = move-exception;
        r2 = r13;
        r13 = r14;
    L_0x00ed:
        throw r13;	 Catch:{ all -> 0x00ee }
    L_0x00ee:
        r14 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r13);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x00fa;
    L_0x00f9:
        throw r14;
    L_0x00fa:
        goto L_0x00f9;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.single(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    public static final <E> Object singleOrNull(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super E> continuation) {
        Continuation continuation2;
        ReceiveChannel<? extends E> coroutine_suspended;
        int i;
        Continuation<? super E> hasNext;
        ReceiveChannel receiveChannel2;
        Object obj;
        Throwable th;
        Object obj2;
        Throwable th2;
        ReceiveChannel receiveChannel3;
        if (continuation instanceof ChannelsKt__Channels_commonKt$singleOrNull$1) {
            continuation2 = (ChannelsKt__Channels_commonKt$singleOrNull$1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    try {
                        continuation = receiveChannel.iterator();
                        continuation2.L$0 = receiveChannel;
                        continuation2.L$1 = receiveChannel;
                        continuation2.L$2 = null;
                        continuation2.L$3 = receiveChannel;
                        continuation2.L$4 = continuation;
                        continuation2.label = 1;
                        hasNext = continuation.hasNext(continuation2);
                        if (hasNext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel2 = receiveChannel;
                        obj = receiveChannel2;
                        th = null;
                        receiveChannel = continuation;
                        continuation = hasNext;
                        obj2 = obj;
                    } catch (Continuation<? super E> continuation3) {
                        receiveChannel2 = receiveChannel;
                        receiveChannel = continuation3;
                        throw receiveChannel;
                    }
                } else if (i != 1) {
                    receiveChannel = (ChannelIterator) continuation2.L$4;
                    obj2 = (ReceiveChannel) continuation2.L$3;
                    th = (Throwable) continuation2.L$2;
                    receiveChannel2 = (ReceiveChannel) continuation2.L$1;
                    obj = (ReceiveChannel) continuation2.L$0;
                    try {
                        ResultKt.throwOnFailure(continuation3);
                    } catch (Throwable th3) {
                        receiveChannel = th3;
                        throw receiveChannel;
                    }
                } else if (i != 2) {
                    receiveChannel = continuation2.L$5;
                    ChannelIterator channelIterator = (ChannelIterator) continuation2.L$4;
                    ReceiveChannel receiveChannel4 = (ReceiveChannel) continuation2.L$3;
                    th2 = (Throwable) continuation2.L$2;
                    receiveChannel3 = (ReceiveChannel) continuation2.L$1;
                    ReceiveChannel receiveChannel5 = (ReceiveChannel) continuation2.L$0;
                    try {
                        ResultKt.throwOnFailure(continuation3);
                        Continuation<? super E> continuation4 = continuation3;
                        continuation3 = receiveChannel;
                        receiveChannel = continuation4;
                        if (((Boolean) receiveChannel).booleanValue() == null) {
                            ChannelsKt.cancelConsumed(receiveChannel3, th2);
                            return null;
                        }
                        ChannelsKt.cancelConsumed(receiveChannel3, th2);
                        return continuation3;
                    } catch (Throwable th4) {
                        receiveChannel = th4;
                        receiveChannel2 = receiveChannel3;
                        try {
                            throw receiveChannel;
                        } catch (Throwable th5) {
                            ChannelsKt.cancelConsumed(receiveChannel2, receiveChannel);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((Boolean) continuation3).booleanValue() != null) {
                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                    return null;
                }
                continuation3 = receiveChannel.next();
                continuation2.L$0 = obj;
                continuation2.L$1 = receiveChannel2;
                continuation2.L$2 = th;
                continuation2.L$3 = obj2;
                continuation2.L$4 = receiveChannel;
                continuation2.L$5 = continuation3;
                continuation2.label = 2;
                receiveChannel = receiveChannel.hasNext(continuation2);
                if (receiveChannel == coroutine_suspended) {
                    return coroutine_suspended;
                }
                th2 = th;
                receiveChannel3 = receiveChannel2;
                if (((Boolean) receiveChannel).booleanValue() == null) {
                    ChannelsKt.cancelConsumed(receiveChannel3, th2);
                    return continuation3;
                }
                ChannelsKt.cancelConsumed(receiveChannel3, th2);
                return null;
            }
        }
        continuation2 = new ChannelsKt__Channels_commonKt$singleOrNull$1(continuation3);
        continuation3 = continuation2.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation3);
            continuation3 = receiveChannel.iterator();
            continuation2.L$0 = receiveChannel;
            continuation2.L$1 = receiveChannel;
            continuation2.L$2 = null;
            continuation2.L$3 = receiveChannel;
            continuation2.L$4 = continuation3;
            continuation2.label = 1;
            hasNext = continuation3.hasNext(continuation2);
            if (hasNext == coroutine_suspended) {
                return coroutine_suspended;
            }
            receiveChannel2 = receiveChannel;
            obj = receiveChannel2;
            th = null;
            receiveChannel = continuation3;
            continuation3 = hasNext;
            obj2 = obj;
        } else if (i != 1) {
            receiveChannel = (ChannelIterator) continuation2.L$4;
            obj2 = (ReceiveChannel) continuation2.L$3;
            th = (Throwable) continuation2.L$2;
            receiveChannel2 = (ReceiveChannel) continuation2.L$1;
            obj = (ReceiveChannel) continuation2.L$0;
            ResultKt.throwOnFailure(continuation3);
        } else if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            receiveChannel = continuation2.L$5;
            ChannelIterator channelIterator2 = (ChannelIterator) continuation2.L$4;
            ReceiveChannel receiveChannel42 = (ReceiveChannel) continuation2.L$3;
            th2 = (Throwable) continuation2.L$2;
            receiveChannel3 = (ReceiveChannel) continuation2.L$1;
            ReceiveChannel receiveChannel52 = (ReceiveChannel) continuation2.L$0;
            ResultKt.throwOnFailure(continuation3);
            Continuation<? super E> continuation42 = continuation3;
            continuation3 = receiveChannel;
            receiveChannel = continuation42;
            if (((Boolean) receiveChannel).booleanValue() == null) {
                ChannelsKt.cancelConsumed(receiveChannel3, th2);
                return null;
            }
            ChannelsKt.cancelConsumed(receiveChannel3, th2);
            return continuation3;
        }
        if (((Boolean) continuation3).booleanValue() != null) {
            continuation3 = receiveChannel.next();
            continuation2.L$0 = obj;
            continuation2.L$1 = receiveChannel2;
            continuation2.L$2 = th;
            continuation2.L$3 = obj2;
            continuation2.L$4 = receiveChannel;
            continuation2.L$5 = continuation3;
            continuation2.label = 2;
            receiveChannel = receiveChannel.hasNext(continuation2);
            if (receiveChannel == coroutine_suspended) {
                return coroutine_suspended;
            }
            th2 = th;
            receiveChannel3 = receiveChannel2;
            if (((Boolean) receiveChannel).booleanValue() == null) {
                ChannelsKt.cancelConsumed(receiveChannel3, th2);
                return continuation3;
            }
            ChannelsKt.cancelConsumed(receiveChannel3, th2);
            return null;
        }
        ChannelsKt.cancelConsumed(receiveChannel2, th);
        return null;
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object singleOrNull(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r19, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r21) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r21;
        r1 = r0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$singleOrNull$3;
        if (r1 == 0) goto L_0x0015;
    L_0x0006:
        r1 = r0;
        r1 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$singleOrNull$3) r1;
        r2 = r1.label;
        r3 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r4 = r2 & r3;
        if (r4 == 0) goto L_0x0015;
    L_0x0011:
        r2 = r2 - r3;
        r1.label = r2;
        goto L_0x001a;
    L_0x0015:
        r1 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$singleOrNull$3;
        r1.<init>(r0);
    L_0x001a:
        r0 = r1.result;
        r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r3 = r1.label;
        r4 = 0;
        r5 = 1;
        if (r3 == 0) goto L_0x006f;
    L_0x0026:
        if (r3 != r5) goto L_0x0067;
    L_0x0028:
        r3 = r1.L$8;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r6 = r1.L$7;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r1.L$6;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$5;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$4;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r10 = r1.L$3;
        r10 = (kotlin.jvm.internal.Ref.BooleanRef) r10;
        r11 = r1.L$2;
        r11 = (kotlin.jvm.internal.Ref.ObjectRef) r11;
        r12 = r1.L$1;
        r12 = (kotlin.jvm.functions.Function1) r12;
        r13 = r1.L$0;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x0062 }
        r15 = r13;
        r13 = r0;
        r0 = r15;
        r16 = r12;
        r12 = r2;
        r2 = r16;
        r17 = r9;
        r9 = r6;
        r6 = r17;
        r18 = r8;
        r8 = r7;
        r7 = r18;
        goto L_0x00ac;
    L_0x0062:
        r0 = move-exception;
        r1 = r0;
        r7 = r8;
        goto L_0x00f1;
    L_0x0067:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x006f:
        kotlin.ResultKt.throwOnFailure(r0);
        r0 = new kotlin.jvm.internal.Ref$ObjectRef;
        r0.<init>();
        r0.element = r4;
        r3 = new kotlin.jvm.internal.Ref$BooleanRef;
        r3.<init>();
        r6 = 0;
        r3.element = r6;
        r6 = r19.iterator();	 Catch:{ all -> 0x00ed }
        r7 = r19;
        r9 = r7;
        r11 = r0;
        r12 = r2;
        r10 = r3;
        r8 = r4;
        r3 = r6;
        r0 = r9;
        r6 = r0;
        r2 = r20;
    L_0x0091:
        r1.L$0 = r0;	 Catch:{ all -> 0x00eb }
        r1.L$1 = r2;	 Catch:{ all -> 0x00eb }
        r1.L$2 = r11;	 Catch:{ all -> 0x00eb }
        r1.L$3 = r10;	 Catch:{ all -> 0x00eb }
        r1.L$4 = r6;	 Catch:{ all -> 0x00eb }
        r1.L$5 = r7;	 Catch:{ all -> 0x00eb }
        r1.L$6 = r8;	 Catch:{ all -> 0x00eb }
        r1.L$7 = r9;	 Catch:{ all -> 0x00eb }
        r1.L$8 = r3;	 Catch:{ all -> 0x00eb }
        r1.label = r5;	 Catch:{ all -> 0x00eb }
        r13 = r3.hasNext(r1);	 Catch:{ all -> 0x00eb }
        if (r13 != r12) goto L_0x00ac;	 Catch:{ all -> 0x00eb }
    L_0x00ab:
        return r12;	 Catch:{ all -> 0x00eb }
    L_0x00ac:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x00eb }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x00eb }
        if (r13 == 0) goto L_0x00d8;	 Catch:{ all -> 0x00eb }
    L_0x00b4:
        r13 = r3.next();	 Catch:{ all -> 0x00eb }
        r14 = r2.invoke(r13);	 Catch:{ all -> 0x00eb }
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x00eb }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x00eb }
        if (r14 == 0) goto L_0x0091;	 Catch:{ all -> 0x00eb }
    L_0x00c4:
        r14 = r10.element;	 Catch:{ all -> 0x00eb }
        if (r14 == 0) goto L_0x00d3;
    L_0x00c8:
        r0 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r8);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r4;
    L_0x00d3:
        r11.element = r13;	 Catch:{ all -> 0x00eb }
        r10.element = r5;	 Catch:{ all -> 0x00eb }
        goto L_0x0091;	 Catch:{ all -> 0x00eb }
    L_0x00d8:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00eb }
        kotlin.jvm.internal.InlineMarker.finallyStart(r5);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r8);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r5);
        r0 = r10.element;
        if (r0 != 0) goto L_0x00e8;
    L_0x00e7:
        return r4;
    L_0x00e8:
        r0 = r11.element;
        return r0;
    L_0x00eb:
        r0 = move-exception;
        goto L_0x00f0;
    L_0x00ed:
        r0 = move-exception;
        r7 = r19;
    L_0x00f0:
        r1 = r0;
    L_0x00f1:
        throw r1;	 Catch:{ all -> 0x00f2 }
    L_0x00f2:
        r0 = move-exception;
        r2 = r0;
        kotlin.jvm.internal.InlineMarker.finallyStart(r5);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r5);
        goto L_0x00ff;
    L_0x00fe:
        throw r2;
    L_0x00ff:
        goto L_0x00fe;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.singleOrNull(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ ReceiveChannel drop$default(ReceiveChannel receiveChannel, int i, CoroutineContext coroutineContext, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.drop(receiveChannel, i, coroutineContext);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E> ReceiveChannel<E> drop(@NotNull ReceiveChannel<? extends E> receiveChannel, int i, @NotNull CoroutineContext coroutineContext) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$drop$1(receiveChannel, i, null), 6, null);
    }

    public static /* synthetic */ ReceiveChannel dropWhile$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.dropWhile(receiveChannel, coroutineContext, function2);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E> ReceiveChannel<E> dropWhile(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$dropWhile$1(receiveChannel, function2, null), 6, null);
    }

    public static /* synthetic */ ReceiveChannel filter$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.filter(receiveChannel, coroutineContext, function2);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E> ReceiveChannel<E> filter(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$filter$1(receiveChannel, function2, null), 6, null);
    }

    public static /* synthetic */ ReceiveChannel filterIndexed$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function3 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.filterIndexed(receiveChannel, coroutineContext, function3);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E> ReceiveChannel<E> filterIndexed(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function3<? super Integer, ? super E, ? super Continuation<? super Boolean>, ? extends Object> function3) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$filterIndexed$1(receiveChannel, function3, null), 6, null);
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, C extends java.util.Collection<? super E>> java.lang.Object filterIndexedTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r21, @org.jetbrains.annotations.NotNull C r22, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super E, java.lang.Boolean> r23, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r24) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r24;
        r1 = r0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterIndexedTo$1;
        if (r1 == 0) goto L_0x0015;
    L_0x0006:
        r1 = r0;
        r1 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterIndexedTo$1) r1;
        r2 = r1.label;
        r3 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r4 = r2 & r3;
        if (r4 == 0) goto L_0x0015;
    L_0x0011:
        r2 = r2 - r3;
        r1.label = r2;
        goto L_0x001a;
    L_0x0015:
        r1 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterIndexedTo$1;
        r1.<init>(r0);
    L_0x001a:
        r0 = r1.result;
        r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r3 = r1.label;
        r4 = 1;
        if (r3 == 0) goto L_0x0079;
    L_0x0025:
        if (r3 != r4) goto L_0x0071;
    L_0x0027:
        r3 = r1.L$9;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r5 = r1.L$8;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r1.L$7;
        r6 = (java.lang.Throwable) r6;
        r7 = r1.L$6;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r1.L$5;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$4;
        r9 = (kotlin.jvm.internal.Ref.IntRef) r9;
        r10 = r1.L$3;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r11 = r1.L$2;
        r11 = (kotlin.jvm.functions.Function2) r11;
        r12 = r1.L$1;
        r12 = (java.util.Collection) r12;
        r13 = r1.L$0;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x006c }
        r16 = r13;
        r13 = r0;
        r0 = r16;
        r17 = r12;
        r12 = r2;
        r2 = r17;
        r18 = r11;
        r11 = r5;
        r5 = r18;
        r19 = r10;
        r10 = r6;
        r6 = r19;
        r20 = r8;
        r8 = r7;
        r7 = r20;
        goto L_0x00b4;
    L_0x006c:
        r0 = move-exception;
        r1 = r0;
        r8 = r7;
        goto L_0x00fb;
    L_0x0071:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x0079:
        kotlin.ResultKt.throwOnFailure(r0);
        r0 = new kotlin.jvm.internal.Ref$IntRef;
        r0.<init>();
        r3 = 0;
        r0.element = r3;
        r3 = 0;
        r5 = r21.iterator();	 Catch:{ all -> 0x00f7 }
        r6 = r21;
        r7 = r6;
        r8 = r7;
        r11 = r8;
        r9 = r0;
        r12 = r2;
        r10 = r3;
        r3 = r5;
        r0 = r11;
        r2 = r22;
        r5 = r23;
    L_0x0097:
        r1.L$0 = r0;	 Catch:{ all -> 0x00f5 }
        r1.L$1 = r2;	 Catch:{ all -> 0x00f5 }
        r1.L$2 = r5;	 Catch:{ all -> 0x00f5 }
        r1.L$3 = r6;	 Catch:{ all -> 0x00f5 }
        r1.L$4 = r9;	 Catch:{ all -> 0x00f5 }
        r1.L$5 = r7;	 Catch:{ all -> 0x00f5 }
        r1.L$6 = r8;	 Catch:{ all -> 0x00f5 }
        r1.L$7 = r10;	 Catch:{ all -> 0x00f5 }
        r1.L$8 = r11;	 Catch:{ all -> 0x00f5 }
        r1.L$9 = r3;	 Catch:{ all -> 0x00f5 }
        r1.label = r4;	 Catch:{ all -> 0x00f5 }
        r13 = r3.hasNext(r1);	 Catch:{ all -> 0x00f5 }
        if (r13 != r12) goto L_0x00b4;	 Catch:{ all -> 0x00f5 }
    L_0x00b3:
        return r12;	 Catch:{ all -> 0x00f5 }
    L_0x00b4:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x00f5 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x00f5 }
        if (r13 == 0) goto L_0x00e8;	 Catch:{ all -> 0x00f5 }
    L_0x00bc:
        r13 = r3.next();	 Catch:{ all -> 0x00f5 }
        r14 = new kotlin.collections.IndexedValue;	 Catch:{ all -> 0x00f5 }
        r15 = r9.element;	 Catch:{ all -> 0x00f5 }
        r4 = r15 + 1;	 Catch:{ all -> 0x00f5 }
        r9.element = r4;	 Catch:{ all -> 0x00f5 }
        r14.<init>(r15, r13);	 Catch:{ all -> 0x00f5 }
        r4 = r14.component1();	 Catch:{ all -> 0x00f5 }
        r13 = r14.component2();	 Catch:{ all -> 0x00f5 }
        r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4);	 Catch:{ all -> 0x00f5 }
        r4 = r5.invoke(r4, r13);	 Catch:{ all -> 0x00f5 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x00f5 }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x00f5 }
        if (r4 == 0) goto L_0x00e6;	 Catch:{ all -> 0x00f5 }
    L_0x00e3:
        r2.add(r13);	 Catch:{ all -> 0x00f5 }
    L_0x00e6:
        r4 = 1;	 Catch:{ all -> 0x00f5 }
        goto L_0x0097;	 Catch:{ all -> 0x00f5 }
    L_0x00e8:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00f5 }
        r1 = 1;
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r10);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        return r2;
    L_0x00f5:
        r0 = move-exception;
        goto L_0x00fa;
    L_0x00f7:
        r0 = move-exception;
        r8 = r21;
    L_0x00fa:
        r1 = r0;
    L_0x00fb:
        throw r1;	 Catch:{ all -> 0x00fc }
    L_0x00fc:
        r0 = move-exception;
        r2 = r0;
        r3 = 1;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x010a;
    L_0x0109:
        throw r2;
    L_0x010a:
        goto L_0x0109;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.filterIndexedTo(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, C extends kotlinx.coroutines.channels.SendChannel<? super E>> java.lang.Object filterIndexedTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r20, @org.jetbrains.annotations.NotNull C r21, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super E, java.lang.Boolean> r22, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r23) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r23;
        r1 = r0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterIndexedTo$3;
        if (r1 == 0) goto L_0x0015;
    L_0x0006:
        r1 = r0;
        r1 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterIndexedTo$3) r1;
        r2 = r1.label;
        r3 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r4 = r2 & r3;
        if (r4 == 0) goto L_0x0015;
    L_0x0011:
        r2 = r2 - r3;
        r1.label = r2;
        goto L_0x001a;
    L_0x0015:
        r1 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterIndexedTo$3;
        r1.<init>(r0);
    L_0x001a:
        r0 = r1.result;
        r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r3 = r1.label;
        r4 = 2;
        r5 = 1;
        if (r3 == 0) goto L_0x00a1;
    L_0x0026:
        if (r3 == r5) goto L_0x006d;
    L_0x0028:
        if (r3 != r4) goto L_0x0065;
    L_0x002a:
        r3 = r1.L$13;
        r3 = r1.I$0;
        r3 = r1.L$12;
        r3 = (kotlin.collections.IndexedValue) r3;
        r3 = r1.L$11;
        r3 = r1.L$10;
        r3 = r1.L$9;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r6 = r1.L$8;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r1.L$7;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$6;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$5;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r10 = r1.L$4;
        r10 = (kotlin.jvm.internal.Ref.IntRef) r10;
        r11 = r1.L$3;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r12 = r1.L$2;
        r12 = (kotlin.jvm.functions.Function2) r12;
        r13 = r1.L$1;
        r13 = (kotlinx.coroutines.channels.SendChannel) r13;
        r14 = r1.L$0;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x009e }
        r5 = r2;
        r2 = 2;
        goto L_0x014c;
    L_0x0065:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x006d:
        r3 = r1.L$9;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r6 = r1.L$8;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r1.L$7;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$6;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$5;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r10 = r1.L$4;
        r10 = (kotlin.jvm.internal.Ref.IntRef) r10;
        r11 = r1.L$3;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r12 = r1.L$2;
        r12 = (kotlin.jvm.functions.Function2) r12;
        r13 = r1.L$1;
        r13 = (kotlinx.coroutines.channels.SendChannel) r13;
        r14 = r1.L$0;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x009e }
        r16 = r14;
        r14 = r0;
        r0 = r16;
        goto L_0x00f0;
    L_0x009e:
        r0 = move-exception;
        goto L_0x017c;
    L_0x00a1:
        kotlin.ResultKt.throwOnFailure(r0);
        r0 = new kotlin.jvm.internal.Ref$IntRef;
        r0.<init>();
        r3 = 0;
        r0.element = r3;
        r3 = 0;
        r6 = r20.iterator();	 Catch:{ all -> 0x0179 }
        r7 = r20;
        r9 = r7;
        r10 = r9;
        r12 = r10;
        r8 = r0;
        r13 = r2;
        r11 = r3;
        r0 = r12;
        r2 = r21;
        r3 = r22;
    L_0x00be:
        r1.L$0 = r0;	 Catch:{ all -> 0x0175 }
        r1.L$1 = r2;	 Catch:{ all -> 0x0175 }
        r1.L$2 = r3;	 Catch:{ all -> 0x0175 }
        r1.L$3 = r7;	 Catch:{ all -> 0x0175 }
        r1.L$4 = r8;	 Catch:{ all -> 0x0175 }
        r1.L$5 = r9;	 Catch:{ all -> 0x0175 }
        r1.L$6 = r10;	 Catch:{ all -> 0x0175 }
        r1.L$7 = r11;	 Catch:{ all -> 0x0175 }
        r1.L$8 = r12;	 Catch:{ all -> 0x0175 }
        r1.L$9 = r6;	 Catch:{ all -> 0x0175 }
        r1.label = r5;	 Catch:{ all -> 0x0175 }
        r14 = r6.hasNext(r1);	 Catch:{ all -> 0x0175 }
        if (r14 != r13) goto L_0x00db;
    L_0x00da:
        return r13;
    L_0x00db:
        r16 = r13;
        r13 = r2;
        r2 = r16;
        r17 = r12;
        r12 = r3;
        r3 = r6;
        r6 = r17;
        r18 = r11;
        r11 = r7;
        r7 = r18;
        r19 = r10;
        r10 = r8;
        r8 = r19;
    L_0x00f0:
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x009e }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x009e }
        if (r14 == 0) goto L_0x0168;	 Catch:{ all -> 0x009e }
    L_0x00f8:
        r14 = r3.next();	 Catch:{ all -> 0x009e }
        r15 = new kotlin.collections.IndexedValue;	 Catch:{ all -> 0x009e }
        r5 = r10.element;	 Catch:{ all -> 0x009e }
        r4 = r5 + 1;	 Catch:{ all -> 0x009e }
        r10.element = r4;	 Catch:{ all -> 0x009e }
        r15.<init>(r5, r14);	 Catch:{ all -> 0x009e }
        r4 = r15.component1();	 Catch:{ all -> 0x009e }
        r5 = r15.component2();	 Catch:{ all -> 0x009e }
        r20 = r2;	 Catch:{ all -> 0x009e }
        r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4);	 Catch:{ all -> 0x009e }
        r2 = r12.invoke(r2, r5);	 Catch:{ all -> 0x009e }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x009e }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x009e }
        if (r2 == 0) goto L_0x015e;	 Catch:{ all -> 0x009e }
    L_0x0121:
        r1.L$0 = r0;	 Catch:{ all -> 0x009e }
        r1.L$1 = r13;	 Catch:{ all -> 0x009e }
        r1.L$2 = r12;	 Catch:{ all -> 0x009e }
        r1.L$3 = r11;	 Catch:{ all -> 0x009e }
        r1.L$4 = r10;	 Catch:{ all -> 0x009e }
        r1.L$5 = r9;	 Catch:{ all -> 0x009e }
        r1.L$6 = r8;	 Catch:{ all -> 0x009e }
        r1.L$7 = r7;	 Catch:{ all -> 0x009e }
        r1.L$8 = r6;	 Catch:{ all -> 0x009e }
        r1.L$9 = r3;	 Catch:{ all -> 0x009e }
        r1.L$10 = r14;	 Catch:{ all -> 0x009e }
        r1.L$11 = r14;	 Catch:{ all -> 0x009e }
        r1.L$12 = r15;	 Catch:{ all -> 0x009e }
        r1.I$0 = r4;	 Catch:{ all -> 0x009e }
        r1.L$13 = r5;	 Catch:{ all -> 0x009e }
        r2 = 2;	 Catch:{ all -> 0x009e }
        r1.label = r2;	 Catch:{ all -> 0x009e }
        r4 = r13.send(r5, r1);	 Catch:{ all -> 0x009e }
        r5 = r20;	 Catch:{ all -> 0x009e }
        if (r4 != r5) goto L_0x014b;	 Catch:{ all -> 0x009e }
    L_0x014a:
        return r5;	 Catch:{ all -> 0x009e }
    L_0x014b:
        r14 = r0;	 Catch:{ all -> 0x009e }
    L_0x014c:
        r0 = r14;	 Catch:{ all -> 0x009e }
    L_0x014d:
        r16 = r6;	 Catch:{ all -> 0x009e }
        r6 = r3;	 Catch:{ all -> 0x009e }
        r3 = r12;	 Catch:{ all -> 0x009e }
        r12 = r16;	 Catch:{ all -> 0x009e }
        r17 = r11;	 Catch:{ all -> 0x009e }
        r11 = r7;	 Catch:{ all -> 0x009e }
        r7 = r17;	 Catch:{ all -> 0x009e }
        r18 = r10;	 Catch:{ all -> 0x009e }
        r10 = r8;	 Catch:{ all -> 0x009e }
        r8 = r18;	 Catch:{ all -> 0x009e }
        goto L_0x0162;	 Catch:{ all -> 0x009e }
    L_0x015e:
        r5 = r20;	 Catch:{ all -> 0x009e }
        r2 = 2;	 Catch:{ all -> 0x009e }
        goto L_0x014d;	 Catch:{ all -> 0x009e }
    L_0x0162:
        r2 = r13;	 Catch:{ all -> 0x009e }
        r4 = 2;	 Catch:{ all -> 0x009e }
        r13 = r5;	 Catch:{ all -> 0x009e }
        r5 = 1;	 Catch:{ all -> 0x009e }
        goto L_0x00be;	 Catch:{ all -> 0x009e }
    L_0x0168:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x009e }
        r1 = 1;
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        return r13;
    L_0x0175:
        r0 = move-exception;
        r1 = r0;
        r8 = r10;
        goto L_0x017d;
    L_0x0179:
        r0 = move-exception;
        r8 = r20;
    L_0x017c:
        r1 = r0;
    L_0x017d:
        throw r1;	 Catch:{ all -> 0x017e }
    L_0x017e:
        r0 = move-exception;
        r2 = r0;
        r3 = 1;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x018c;
    L_0x018b:
        throw r2;
    L_0x018c:
        goto L_0x018b;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.filterIndexedTo(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ ReceiveChannel filterNot$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.filterNot(receiveChannel, coroutineContext, function2);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E> ReceiveChannel<E> filterNot(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return ChannelsKt.filter(receiveChannel, coroutineContext, new ChannelsKt__Channels_commonKt$filterNot$1(function2, null));
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E> ReceiveChannel<E> filterNotNull(@NotNull ReceiveChannel<? extends E> receiveChannel) {
        receiveChannel = filter$default(receiveChannel, null, new ChannelsKt__Channels_commonKt$filterNotNull$1(null), 1, null);
        if (receiveChannel != null) {
            return receiveChannel;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E>");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, C extends java.util.Collection<? super E>> java.lang.Object filterNotNullTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r10, @org.jetbrains.annotations.NotNull C r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r12) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r12 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterNotNullTo$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r12;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterNotNullTo$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterNotNullTo$1;
        r0.<init>(r12);
    L_0x0018:
        r12 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0058;
    L_0x0023:
        if (r2 != r3) goto L_0x0050;
    L_0x0025:
        r10 = r0.L$6;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.L$5;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r2 = r0.L$4;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$2;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$1;
        r6 = (java.util.Collection) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x004d }
        r8 = r5;
        r5 = r11;
        r11 = r7;
        r7 = r1;
        r1 = r8;
        r9 = r4;
        r4 = r2;
        r2 = r9;
        goto L_0x0083;
    L_0x004d:
        r10 = move-exception;
        r2 = r4;
        goto L_0x00a2;
    L_0x0050:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x0058:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = 0;
        r2 = r10.iterator();	 Catch:{ all -> 0x009f }
        r5 = r10;
        r4 = r12;
        r6 = r1;
        r1 = r5;
        r12 = r11;
        r10 = r2;
        r11 = r1;
        r2 = r11;
    L_0x0068:
        r0.L$0 = r11;	 Catch:{ all -> 0x009d }
        r0.L$1 = r12;	 Catch:{ all -> 0x009d }
        r0.L$2 = r1;	 Catch:{ all -> 0x009d }
        r0.L$3 = r2;	 Catch:{ all -> 0x009d }
        r0.L$4 = r4;	 Catch:{ all -> 0x009d }
        r0.L$5 = r5;	 Catch:{ all -> 0x009d }
        r0.L$6 = r10;	 Catch:{ all -> 0x009d }
        r0.label = r3;	 Catch:{ all -> 0x009d }
        r7 = r10.hasNext(r0);	 Catch:{ all -> 0x009d }
        if (r7 != r6) goto L_0x007f;	 Catch:{ all -> 0x009d }
    L_0x007e:
        return r6;	 Catch:{ all -> 0x009d }
    L_0x007f:
        r8 = r6;	 Catch:{ all -> 0x009d }
        r6 = r12;	 Catch:{ all -> 0x009d }
        r12 = r7;	 Catch:{ all -> 0x009d }
        r7 = r8;	 Catch:{ all -> 0x009d }
    L_0x0083:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x009d }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x009d }
        if (r12 == 0) goto L_0x0097;	 Catch:{ all -> 0x009d }
    L_0x008b:
        r12 = r10.next();	 Catch:{ all -> 0x009d }
        if (r12 == 0) goto L_0x0094;	 Catch:{ all -> 0x009d }
    L_0x0091:
        r6.add(r12);	 Catch:{ all -> 0x009d }
    L_0x0094:
        r12 = r6;	 Catch:{ all -> 0x009d }
        r6 = r7;	 Catch:{ all -> 0x009d }
        goto L_0x0068;	 Catch:{ all -> 0x009d }
    L_0x0097:
        r10 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x009d }
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        return r6;
    L_0x009d:
        r10 = move-exception;
        goto L_0x00a2;
    L_0x009f:
        r11 = move-exception;
        r2 = r10;
        r10 = r11;
    L_0x00a2:
        throw r10;	 Catch:{ all -> 0x00a3 }
    L_0x00a3:
        r11 = move-exception;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r10);
        goto L_0x00a9;
    L_0x00a8:
        throw r11;
    L_0x00a9:
        goto L_0x00a8;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.filterNotNullTo(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, C extends kotlinx.coroutines.channels.SendChannel<? super E>> java.lang.Object filterNotNullTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r11, @org.jetbrains.annotations.NotNull C r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r13) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r13 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterNotNullTo$3;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r13;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterNotNullTo$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterNotNullTo$3;
        r0.<init>(r13);
    L_0x0018:
        r13 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 2;
        r4 = 1;
        if (r2 == 0) goto L_0x008a;
    L_0x0024:
        if (r2 == r4) goto L_0x005c;
    L_0x0026:
        if (r2 != r3) goto L_0x0054;
    L_0x0028:
        r11 = r0.L$8;
        r11 = r0.L$7;
        r11 = r0.L$6;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r0.L$5;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r2 = r0.L$4;
        r2 = (java.lang.Throwable) r2;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$2;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r0.L$1;
        r7 = (kotlinx.coroutines.channels.SendChannel) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r13);	 Catch:{ all -> 0x0086 }
        r13 = r6;
        r6 = r12;
        r12 = r7;
        r7 = r1;
        r1 = r5;
        r5 = r2;
        r2 = r11;
        r11 = r8;
        goto L_0x0097;
    L_0x0054:
        r11 = new java.lang.IllegalStateException;
        r12 = "call to 'resume' before 'invoke' with coroutine";
        r11.<init>(r12);
        throw r11;
    L_0x005c:
        r11 = r0.L$6;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r0.L$5;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r2 = r0.L$4;
        r2 = (java.lang.Throwable) r2;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$2;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r0.L$1;
        r7 = (kotlinx.coroutines.channels.SendChannel) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r13);	 Catch:{ all -> 0x0086 }
        r9 = r2;
        r2 = r11;
        r11 = r8;
        r8 = r1;
        r1 = r5;
        r5 = r9;
        r10 = r0;
        r0 = r12;
        r12 = r7;
        r7 = r10;
        goto L_0x00b4;
    L_0x0086:
        r11 = move-exception;
        r1 = r5;
        goto L_0x00ed;
    L_0x008a:
        kotlin.ResultKt.throwOnFailure(r13);
        r13 = 0;
        r2 = r11.iterator();	 Catch:{ all -> 0x00ea }
        r6 = r11;
        r5 = r13;
        r7 = r1;
        r13 = r6;
        r1 = r13;
    L_0x0097:
        r0.L$0 = r11;	 Catch:{ all -> 0x00e8 }
        r0.L$1 = r12;	 Catch:{ all -> 0x00e8 }
        r0.L$2 = r13;	 Catch:{ all -> 0x00e8 }
        r0.L$3 = r1;	 Catch:{ all -> 0x00e8 }
        r0.L$4 = r5;	 Catch:{ all -> 0x00e8 }
        r0.L$5 = r6;	 Catch:{ all -> 0x00e8 }
        r0.L$6 = r2;	 Catch:{ all -> 0x00e8 }
        r0.label = r4;	 Catch:{ all -> 0x00e8 }
        r8 = r2.hasNext(r0);	 Catch:{ all -> 0x00e8 }
        if (r8 != r7) goto L_0x00ae;	 Catch:{ all -> 0x00e8 }
    L_0x00ad:
        return r7;	 Catch:{ all -> 0x00e8 }
    L_0x00ae:
        r9 = r6;	 Catch:{ all -> 0x00e8 }
        r6 = r13;	 Catch:{ all -> 0x00e8 }
        r13 = r8;	 Catch:{ all -> 0x00e8 }
        r8 = r7;	 Catch:{ all -> 0x00e8 }
        r7 = r0;	 Catch:{ all -> 0x00e8 }
        r0 = r9;	 Catch:{ all -> 0x00e8 }
    L_0x00b4:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x00e8 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x00e8 }
        if (r13 == 0) goto L_0x00e2;	 Catch:{ all -> 0x00e8 }
    L_0x00bc:
        r13 = r2.next();	 Catch:{ all -> 0x00e8 }
        if (r13 == 0) goto L_0x00dd;	 Catch:{ all -> 0x00e8 }
    L_0x00c2:
        r7.L$0 = r11;	 Catch:{ all -> 0x00e8 }
        r7.L$1 = r12;	 Catch:{ all -> 0x00e8 }
        r7.L$2 = r6;	 Catch:{ all -> 0x00e8 }
        r7.L$3 = r1;	 Catch:{ all -> 0x00e8 }
        r7.L$4 = r5;	 Catch:{ all -> 0x00e8 }
        r7.L$5 = r0;	 Catch:{ all -> 0x00e8 }
        r7.L$6 = r2;	 Catch:{ all -> 0x00e8 }
        r7.L$7 = r13;	 Catch:{ all -> 0x00e8 }
        r7.L$8 = r13;	 Catch:{ all -> 0x00e8 }
        r7.label = r3;	 Catch:{ all -> 0x00e8 }
        r13 = r12.send(r13, r7);	 Catch:{ all -> 0x00e8 }
        if (r13 != r8) goto L_0x00dd;	 Catch:{ all -> 0x00e8 }
    L_0x00dc:
        return r8;	 Catch:{ all -> 0x00e8 }
    L_0x00dd:
        r13 = r6;	 Catch:{ all -> 0x00e8 }
        r6 = r0;	 Catch:{ all -> 0x00e8 }
        r0 = r7;	 Catch:{ all -> 0x00e8 }
        r7 = r8;	 Catch:{ all -> 0x00e8 }
        goto L_0x0097;	 Catch:{ all -> 0x00e8 }
    L_0x00e2:
        r11 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00e8 }
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r1, r5);
        return r12;
    L_0x00e8:
        r11 = move-exception;
        goto L_0x00ed;
    L_0x00ea:
        r12 = move-exception;
        r1 = r11;
        r11 = r12;
    L_0x00ed:
        throw r11;	 Catch:{ all -> 0x00ee }
    L_0x00ee:
        r12 = move-exception;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r1, r11);
        goto L_0x00f4;
    L_0x00f3:
        throw r12;
    L_0x00f4:
        goto L_0x00f3;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.filterNotNullTo(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, C extends java.util.Collection<? super E>> java.lang.Object filterNotTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r10, @org.jetbrains.annotations.NotNull C r11, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r13) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r13 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterNotTo$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r13;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterNotTo$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterNotTo$1;
        r0.<init>(r13);
    L_0x0018:
        r13 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x005b;
    L_0x0023:
        if (r2 != r3) goto L_0x0053;
    L_0x0025:
        r10 = r0.L$7;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.L$6;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r12 = r0.L$5;
        r12 = (java.lang.Throwable) r12;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$2;
        r5 = (kotlin.jvm.functions.Function1) r5;
        r6 = r0.L$1;
        r6 = (java.util.Collection) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r13);	 Catch:{ all -> 0x0050 }
        r9 = r6;
        r6 = r11;
        r11 = r7;
        r7 = r1;
        r1 = r4;
        r4 = r12;
        r12 = r9;
        goto L_0x008a;
    L_0x0050:
        r10 = move-exception;
        goto L_0x00b8;
    L_0x0053:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x005b:
        kotlin.ResultKt.throwOnFailure(r13);
        r13 = 0;
        r2 = r10.iterator();	 Catch:{ all -> 0x00b5 }
        r5 = r10;
        r4 = r13;
        r6 = r1;
        r1 = r5;
        r13 = r12;
        r10 = r2;
        r2 = r1;
        r12 = r11;
        r11 = r2;
    L_0x006c:
        r0.L$0 = r11;	 Catch:{ all -> 0x0050 }
        r0.L$1 = r12;	 Catch:{ all -> 0x0050 }
        r0.L$2 = r13;	 Catch:{ all -> 0x0050 }
        r0.L$3 = r1;	 Catch:{ all -> 0x0050 }
        r0.L$4 = r2;	 Catch:{ all -> 0x0050 }
        r0.L$5 = r4;	 Catch:{ all -> 0x0050 }
        r0.L$6 = r5;	 Catch:{ all -> 0x0050 }
        r0.L$7 = r10;	 Catch:{ all -> 0x0050 }
        r0.label = r3;	 Catch:{ all -> 0x0050 }
        r7 = r10.hasNext(r0);	 Catch:{ all -> 0x0050 }
        if (r7 != r6) goto L_0x0085;	 Catch:{ all -> 0x0050 }
    L_0x0084:
        return r6;	 Catch:{ all -> 0x0050 }
    L_0x0085:
        r9 = r5;	 Catch:{ all -> 0x0050 }
        r5 = r13;	 Catch:{ all -> 0x0050 }
        r13 = r7;	 Catch:{ all -> 0x0050 }
        r7 = r6;	 Catch:{ all -> 0x0050 }
        r6 = r9;	 Catch:{ all -> 0x0050 }
    L_0x008a:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x0050 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x0050 }
        if (r13 == 0) goto L_0x00a9;	 Catch:{ all -> 0x0050 }
    L_0x0092:
        r13 = r10.next();	 Catch:{ all -> 0x0050 }
        r8 = r5.invoke(r13);	 Catch:{ all -> 0x0050 }
        r8 = (java.lang.Boolean) r8;	 Catch:{ all -> 0x0050 }
        r8 = r8.booleanValue();	 Catch:{ all -> 0x0050 }
        if (r8 != 0) goto L_0x00a5;	 Catch:{ all -> 0x0050 }
    L_0x00a2:
        r12.add(r13);	 Catch:{ all -> 0x0050 }
    L_0x00a5:
        r13 = r5;	 Catch:{ all -> 0x0050 }
        r5 = r6;	 Catch:{ all -> 0x0050 }
        r6 = r7;	 Catch:{ all -> 0x0050 }
        goto L_0x006c;	 Catch:{ all -> 0x0050 }
    L_0x00a9:
        r10 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0050 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        return r12;
    L_0x00b5:
        r11 = move-exception;
        r2 = r10;
        r10 = r11;
    L_0x00b8:
        throw r10;	 Catch:{ all -> 0x00b9 }
    L_0x00b9:
        r11 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r10);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00c5;
    L_0x00c4:
        throw r11;
    L_0x00c5:
        goto L_0x00c4;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.filterNotTo(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, C extends kotlinx.coroutines.channels.SendChannel<? super E>> java.lang.Object filterNotTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r18, @org.jetbrains.annotations.NotNull C r19, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r21) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r21;
        r1 = r0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterNotTo$3;
        if (r1 == 0) goto L_0x0015;
    L_0x0006:
        r1 = r0;
        r1 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterNotTo$3) r1;
        r2 = r1.label;
        r3 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r4 = r2 & r3;
        if (r4 == 0) goto L_0x0015;
    L_0x0011:
        r2 = r2 - r3;
        r1.label = r2;
        goto L_0x001a;
    L_0x0015:
        r1 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterNotTo$3;
        r1.<init>(r0);
    L_0x001a:
        r0 = r1.result;
        r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r3 = r1.label;
        r4 = 2;
        r5 = 1;
        if (r3 == 0) goto L_0x009d;
    L_0x0026:
        if (r3 == r5) goto L_0x0066;
    L_0x0028:
        if (r3 != r4) goto L_0x005e;
    L_0x002a:
        r3 = r1.L$9;
        r3 = r1.L$8;
        r3 = r1.L$7;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r6 = r1.L$6;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r1.L$5;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$4;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$3;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r10 = r1.L$2;
        r10 = (kotlin.jvm.functions.Function1) r10;
        r11 = r1.L$1;
        r11 = (kotlinx.coroutines.channels.SendChannel) r11;
        r12 = r1.L$0;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x009a }
        r0 = r12;
        r14 = r11;
        r11 = r2;
        r2 = r14;
        r15 = r10;
        r10 = r6;
        r6 = r15;
        r16 = r9;
        r9 = r7;
        r7 = r16;
        goto L_0x00b0;
    L_0x005e:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x0066:
        r3 = r1.L$7;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r6 = r1.L$6;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r1.L$5;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$4;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$3;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r10 = r1.L$2;
        r10 = (kotlin.jvm.functions.Function1) r10;
        r11 = r1.L$1;
        r11 = (kotlinx.coroutines.channels.SendChannel) r11;
        r12 = r1.L$0;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x009a }
        r14 = r12;
        r12 = r0;
        r0 = r14;
        r15 = r11;
        r11 = r2;
        r2 = r15;
        r16 = r10;
        r10 = r6;
        r6 = r16;
        r17 = r9;
        r9 = r7;
        r7 = r17;
        goto L_0x00c9;
    L_0x009a:
        r0 = move-exception;
        goto L_0x010d;
    L_0x009d:
        kotlin.ResultKt.throwOnFailure(r0);
        r0 = 0;
        r3 = r18.iterator();	 Catch:{ all -> 0x010a }
        r7 = r18;
        r8 = r7;
        r10 = r8;
        r6 = r20;
        r9 = r0;
        r11 = r2;
        r0 = r10;
        r2 = r19;
    L_0x00b0:
        r1.L$0 = r0;	 Catch:{ all -> 0x009a }
        r1.L$1 = r2;	 Catch:{ all -> 0x009a }
        r1.L$2 = r6;	 Catch:{ all -> 0x009a }
        r1.L$3 = r7;	 Catch:{ all -> 0x009a }
        r1.L$4 = r8;	 Catch:{ all -> 0x009a }
        r1.L$5 = r9;	 Catch:{ all -> 0x009a }
        r1.L$6 = r10;	 Catch:{ all -> 0x009a }
        r1.L$7 = r3;	 Catch:{ all -> 0x009a }
        r1.label = r5;	 Catch:{ all -> 0x009a }
        r12 = r3.hasNext(r1);	 Catch:{ all -> 0x009a }
        if (r12 != r11) goto L_0x00c9;	 Catch:{ all -> 0x009a }
    L_0x00c8:
        return r11;	 Catch:{ all -> 0x009a }
    L_0x00c9:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x009a }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x009a }
        if (r12 == 0) goto L_0x00fe;	 Catch:{ all -> 0x009a }
    L_0x00d1:
        r12 = r3.next();	 Catch:{ all -> 0x009a }
        r13 = r6.invoke(r12);	 Catch:{ all -> 0x009a }
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x009a }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x009a }
        if (r13 != 0) goto L_0x00b0;	 Catch:{ all -> 0x009a }
    L_0x00e1:
        r1.L$0 = r0;	 Catch:{ all -> 0x009a }
        r1.L$1 = r2;	 Catch:{ all -> 0x009a }
        r1.L$2 = r6;	 Catch:{ all -> 0x009a }
        r1.L$3 = r7;	 Catch:{ all -> 0x009a }
        r1.L$4 = r8;	 Catch:{ all -> 0x009a }
        r1.L$5 = r9;	 Catch:{ all -> 0x009a }
        r1.L$6 = r10;	 Catch:{ all -> 0x009a }
        r1.L$7 = r3;	 Catch:{ all -> 0x009a }
        r1.L$8 = r12;	 Catch:{ all -> 0x009a }
        r1.L$9 = r12;	 Catch:{ all -> 0x009a }
        r1.label = r4;	 Catch:{ all -> 0x009a }
        r12 = r2.send(r12, r1);	 Catch:{ all -> 0x009a }
        if (r12 != r11) goto L_0x00b0;	 Catch:{ all -> 0x009a }
    L_0x00fd:
        return r11;	 Catch:{ all -> 0x009a }
    L_0x00fe:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x009a }
        kotlin.jvm.internal.InlineMarker.finallyStart(r5);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r9);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r5);
        return r2;
    L_0x010a:
        r0 = move-exception;
        r8 = r18;
    L_0x010d:
        r1 = r0;
        throw r1;	 Catch:{ all -> 0x010f }
    L_0x010f:
        r0 = move-exception;
        r2 = r0;
        kotlin.jvm.internal.InlineMarker.finallyStart(r5);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r5);
        goto L_0x011c;
    L_0x011b:
        throw r2;
    L_0x011c:
        goto L_0x011b;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.filterNotTo(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, C extends java.util.Collection<? super E>> java.lang.Object filterTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r10, @org.jetbrains.annotations.NotNull C r11, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r13) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r13 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterTo$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r13;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterTo$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterTo$1;
        r0.<init>(r13);
    L_0x0018:
        r13 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x005b;
    L_0x0023:
        if (r2 != r3) goto L_0x0053;
    L_0x0025:
        r10 = r0.L$7;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.L$6;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r12 = r0.L$5;
        r12 = (java.lang.Throwable) r12;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$2;
        r5 = (kotlin.jvm.functions.Function1) r5;
        r6 = r0.L$1;
        r6 = (java.util.Collection) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r13);	 Catch:{ all -> 0x0050 }
        r9 = r6;
        r6 = r11;
        r11 = r7;
        r7 = r1;
        r1 = r4;
        r4 = r12;
        r12 = r9;
        goto L_0x008a;
    L_0x0050:
        r10 = move-exception;
        goto L_0x00b8;
    L_0x0053:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x005b:
        kotlin.ResultKt.throwOnFailure(r13);
        r13 = 0;
        r2 = r10.iterator();	 Catch:{ all -> 0x00b5 }
        r5 = r10;
        r4 = r13;
        r6 = r1;
        r1 = r5;
        r13 = r12;
        r10 = r2;
        r2 = r1;
        r12 = r11;
        r11 = r2;
    L_0x006c:
        r0.L$0 = r11;	 Catch:{ all -> 0x0050 }
        r0.L$1 = r12;	 Catch:{ all -> 0x0050 }
        r0.L$2 = r13;	 Catch:{ all -> 0x0050 }
        r0.L$3 = r1;	 Catch:{ all -> 0x0050 }
        r0.L$4 = r2;	 Catch:{ all -> 0x0050 }
        r0.L$5 = r4;	 Catch:{ all -> 0x0050 }
        r0.L$6 = r5;	 Catch:{ all -> 0x0050 }
        r0.L$7 = r10;	 Catch:{ all -> 0x0050 }
        r0.label = r3;	 Catch:{ all -> 0x0050 }
        r7 = r10.hasNext(r0);	 Catch:{ all -> 0x0050 }
        if (r7 != r6) goto L_0x0085;	 Catch:{ all -> 0x0050 }
    L_0x0084:
        return r6;	 Catch:{ all -> 0x0050 }
    L_0x0085:
        r9 = r5;	 Catch:{ all -> 0x0050 }
        r5 = r13;	 Catch:{ all -> 0x0050 }
        r13 = r7;	 Catch:{ all -> 0x0050 }
        r7 = r6;	 Catch:{ all -> 0x0050 }
        r6 = r9;	 Catch:{ all -> 0x0050 }
    L_0x008a:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x0050 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x0050 }
        if (r13 == 0) goto L_0x00a9;	 Catch:{ all -> 0x0050 }
    L_0x0092:
        r13 = r10.next();	 Catch:{ all -> 0x0050 }
        r8 = r5.invoke(r13);	 Catch:{ all -> 0x0050 }
        r8 = (java.lang.Boolean) r8;	 Catch:{ all -> 0x0050 }
        r8 = r8.booleanValue();	 Catch:{ all -> 0x0050 }
        if (r8 == 0) goto L_0x00a5;	 Catch:{ all -> 0x0050 }
    L_0x00a2:
        r12.add(r13);	 Catch:{ all -> 0x0050 }
    L_0x00a5:
        r13 = r5;	 Catch:{ all -> 0x0050 }
        r5 = r6;	 Catch:{ all -> 0x0050 }
        r6 = r7;	 Catch:{ all -> 0x0050 }
        goto L_0x006c;	 Catch:{ all -> 0x0050 }
    L_0x00a9:
        r10 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0050 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        return r12;
    L_0x00b5:
        r11 = move-exception;
        r2 = r10;
        r10 = r11;
    L_0x00b8:
        throw r10;	 Catch:{ all -> 0x00b9 }
    L_0x00b9:
        r11 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r10);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00c5;
    L_0x00c4:
        throw r11;
    L_0x00c5:
        goto L_0x00c4;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.filterTo(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, C extends kotlinx.coroutines.channels.SendChannel<? super E>> java.lang.Object filterTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r18, @org.jetbrains.annotations.NotNull C r19, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r21) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r21;
        r1 = r0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterTo$3;
        if (r1 == 0) goto L_0x0015;
    L_0x0006:
        r1 = r0;
        r1 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterTo$3) r1;
        r2 = r1.label;
        r3 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r4 = r2 & r3;
        if (r4 == 0) goto L_0x0015;
    L_0x0011:
        r2 = r2 - r3;
        r1.label = r2;
        goto L_0x001a;
    L_0x0015:
        r1 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterTo$3;
        r1.<init>(r0);
    L_0x001a:
        r0 = r1.result;
        r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r3 = r1.label;
        r4 = 2;
        r5 = 1;
        if (r3 == 0) goto L_0x009d;
    L_0x0026:
        if (r3 == r5) goto L_0x0066;
    L_0x0028:
        if (r3 != r4) goto L_0x005e;
    L_0x002a:
        r3 = r1.L$9;
        r3 = r1.L$8;
        r3 = r1.L$7;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r6 = r1.L$6;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r1.L$5;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$4;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$3;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r10 = r1.L$2;
        r10 = (kotlin.jvm.functions.Function1) r10;
        r11 = r1.L$1;
        r11 = (kotlinx.coroutines.channels.SendChannel) r11;
        r12 = r1.L$0;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x009a }
        r0 = r12;
        r14 = r11;
        r11 = r2;
        r2 = r14;
        r15 = r10;
        r10 = r6;
        r6 = r15;
        r16 = r9;
        r9 = r7;
        r7 = r16;
        goto L_0x00b0;
    L_0x005e:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x0066:
        r3 = r1.L$7;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r6 = r1.L$6;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r1.L$5;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$4;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$3;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r10 = r1.L$2;
        r10 = (kotlin.jvm.functions.Function1) r10;
        r11 = r1.L$1;
        r11 = (kotlinx.coroutines.channels.SendChannel) r11;
        r12 = r1.L$0;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x009a }
        r14 = r12;
        r12 = r0;
        r0 = r14;
        r15 = r11;
        r11 = r2;
        r2 = r15;
        r16 = r10;
        r10 = r6;
        r6 = r16;
        r17 = r9;
        r9 = r7;
        r7 = r17;
        goto L_0x00c9;
    L_0x009a:
        r0 = move-exception;
        goto L_0x010d;
    L_0x009d:
        kotlin.ResultKt.throwOnFailure(r0);
        r0 = 0;
        r3 = r18.iterator();	 Catch:{ all -> 0x010a }
        r7 = r18;
        r8 = r7;
        r10 = r8;
        r6 = r20;
        r9 = r0;
        r11 = r2;
        r0 = r10;
        r2 = r19;
    L_0x00b0:
        r1.L$0 = r0;	 Catch:{ all -> 0x009a }
        r1.L$1 = r2;	 Catch:{ all -> 0x009a }
        r1.L$2 = r6;	 Catch:{ all -> 0x009a }
        r1.L$3 = r7;	 Catch:{ all -> 0x009a }
        r1.L$4 = r8;	 Catch:{ all -> 0x009a }
        r1.L$5 = r9;	 Catch:{ all -> 0x009a }
        r1.L$6 = r10;	 Catch:{ all -> 0x009a }
        r1.L$7 = r3;	 Catch:{ all -> 0x009a }
        r1.label = r5;	 Catch:{ all -> 0x009a }
        r12 = r3.hasNext(r1);	 Catch:{ all -> 0x009a }
        if (r12 != r11) goto L_0x00c9;	 Catch:{ all -> 0x009a }
    L_0x00c8:
        return r11;	 Catch:{ all -> 0x009a }
    L_0x00c9:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x009a }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x009a }
        if (r12 == 0) goto L_0x00fe;	 Catch:{ all -> 0x009a }
    L_0x00d1:
        r12 = r3.next();	 Catch:{ all -> 0x009a }
        r13 = r6.invoke(r12);	 Catch:{ all -> 0x009a }
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x009a }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x009a }
        if (r13 == 0) goto L_0x00b0;	 Catch:{ all -> 0x009a }
    L_0x00e1:
        r1.L$0 = r0;	 Catch:{ all -> 0x009a }
        r1.L$1 = r2;	 Catch:{ all -> 0x009a }
        r1.L$2 = r6;	 Catch:{ all -> 0x009a }
        r1.L$3 = r7;	 Catch:{ all -> 0x009a }
        r1.L$4 = r8;	 Catch:{ all -> 0x009a }
        r1.L$5 = r9;	 Catch:{ all -> 0x009a }
        r1.L$6 = r10;	 Catch:{ all -> 0x009a }
        r1.L$7 = r3;	 Catch:{ all -> 0x009a }
        r1.L$8 = r12;	 Catch:{ all -> 0x009a }
        r1.L$9 = r12;	 Catch:{ all -> 0x009a }
        r1.label = r4;	 Catch:{ all -> 0x009a }
        r12 = r2.send(r12, r1);	 Catch:{ all -> 0x009a }
        if (r12 != r11) goto L_0x00b0;	 Catch:{ all -> 0x009a }
    L_0x00fd:
        return r11;	 Catch:{ all -> 0x009a }
    L_0x00fe:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x009a }
        kotlin.jvm.internal.InlineMarker.finallyStart(r5);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r9);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r5);
        return r2;
    L_0x010a:
        r0 = move-exception;
        r8 = r18;
    L_0x010d:
        r1 = r0;
        throw r1;	 Catch:{ all -> 0x010f }
    L_0x010f:
        r0 = move-exception;
        r2 = r0;
        kotlin.jvm.internal.InlineMarker.finallyStart(r5);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r5);
        goto L_0x011c;
    L_0x011b:
        throw r2;
    L_0x011c:
        goto L_0x011b;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.filterTo(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ ReceiveChannel take$default(ReceiveChannel receiveChannel, int i, CoroutineContext coroutineContext, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.take(receiveChannel, i, coroutineContext);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E> ReceiveChannel<E> take(@NotNull ReceiveChannel<? extends E> receiveChannel, int i, @NotNull CoroutineContext coroutineContext) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$take$1(receiveChannel, i, null), 6, null);
    }

    public static /* synthetic */ ReceiveChannel takeWhile$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.takeWhile(receiveChannel, coroutineContext, function2);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E> ReceiveChannel<E> takeWhile(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$takeWhile$1(receiveChannel, function2, null), 6, null);
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, K, V> java.lang.Object associate(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends kotlin.Pair<? extends K, ? extends V>> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Map<K, ? extends V>> r15) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r15 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associate$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r15;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associate$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associate$1;
        r0.<init>(r15);
    L_0x0018:
        r15 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0060;
    L_0x0023:
        if (r2 != r3) goto L_0x0058;
    L_0x0025:
        r13 = r0.L$8;
        r13 = (kotlinx.coroutines.channels.ChannelIterator) r13;
        r14 = r0.L$7;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        r2 = r0.L$6;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$5;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$4;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$3;
        r6 = (java.util.Map) r6;
        r7 = r0.L$2;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r0.L$1;
        r8 = (kotlin.jvm.functions.Function1) r8;
        r9 = r0.L$0;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        kotlin.ResultKt.throwOnFailure(r15);	 Catch:{ all -> 0x0055 }
        r11 = r7;
        r7 = r14;
        r14 = r9;
        r9 = r1;
        r1 = r11;
        r12 = r5;
        r5 = r2;
        r2 = r12;
        goto L_0x0096;
    L_0x0055:
        r13 = move-exception;
        goto L_0x00c5;
    L_0x0058:
        r13 = new java.lang.IllegalStateException;
        r14 = "call to 'resume' before 'invoke' with coroutine";
        r13.<init>(r14);
        throw r13;
    L_0x0060:
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = new java.util.LinkedHashMap;
        r15.<init>();
        r2 = 0;
        r4 = r13.iterator();	 Catch:{ all -> 0x00c2 }
        r7 = r13;
        r6 = r15;
        r8 = r1;
        r5 = r2;
        r1 = r7;
        r2 = r1;
        r15 = r14;
        r13 = r4;
        r14 = r2;
        r4 = r14;
    L_0x0077:
        r0.L$0 = r14;	 Catch:{ all -> 0x0055 }
        r0.L$1 = r15;	 Catch:{ all -> 0x0055 }
        r0.L$2 = r1;	 Catch:{ all -> 0x0055 }
        r0.L$3 = r6;	 Catch:{ all -> 0x0055 }
        r0.L$4 = r2;	 Catch:{ all -> 0x0055 }
        r0.L$5 = r4;	 Catch:{ all -> 0x0055 }
        r0.L$6 = r5;	 Catch:{ all -> 0x0055 }
        r0.L$7 = r7;	 Catch:{ all -> 0x0055 }
        r0.L$8 = r13;	 Catch:{ all -> 0x0055 }
        r0.label = r3;	 Catch:{ all -> 0x0055 }
        r9 = r13.hasNext(r0);	 Catch:{ all -> 0x0055 }
        if (r9 != r8) goto L_0x0092;	 Catch:{ all -> 0x0055 }
    L_0x0091:
        return r8;	 Catch:{ all -> 0x0055 }
    L_0x0092:
        r11 = r8;	 Catch:{ all -> 0x0055 }
        r8 = r15;	 Catch:{ all -> 0x0055 }
        r15 = r9;	 Catch:{ all -> 0x0055 }
        r9 = r11;	 Catch:{ all -> 0x0055 }
    L_0x0096:
        r15 = (java.lang.Boolean) r15;	 Catch:{ all -> 0x0055 }
        r15 = r15.booleanValue();	 Catch:{ all -> 0x0055 }
        if (r15 == 0) goto L_0x00b6;	 Catch:{ all -> 0x0055 }
    L_0x009e:
        r15 = r13.next();	 Catch:{ all -> 0x0055 }
        r15 = r8.invoke(r15);	 Catch:{ all -> 0x0055 }
        r15 = (kotlin.Pair) r15;	 Catch:{ all -> 0x0055 }
        r10 = r15.getFirst();	 Catch:{ all -> 0x0055 }
        r15 = r15.getSecond();	 Catch:{ all -> 0x0055 }
        r6.put(r10, r15);	 Catch:{ all -> 0x0055 }
        r15 = r8;	 Catch:{ all -> 0x0055 }
        r8 = r9;	 Catch:{ all -> 0x0055 }
        goto L_0x0077;	 Catch:{ all -> 0x0055 }
    L_0x00b6:
        r13 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0055 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        return r6;
    L_0x00c2:
        r14 = move-exception;
        r4 = r13;
        r13 = r14;
    L_0x00c5:
        throw r13;	 Catch:{ all -> 0x00c6 }
    L_0x00c6:
        r14 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r13);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00d2;
    L_0x00d1:
        throw r14;
    L_0x00d2:
        goto L_0x00d1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.associate(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object associate$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = new java.util.LinkedHashMap;
        r0.<init>();
        r1 = 1;
        r2 = r5.iterator();	 Catch:{ all -> 0x0040 }
    L_0x000a:
        r3 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r3);	 Catch:{ all -> 0x0040 }
        r3 = r2.hasNext(r7);	 Catch:{ all -> 0x0040 }
        kotlin.jvm.internal.InlineMarker.mark(r1);	 Catch:{ all -> 0x0040 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x0040 }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x0040 }
        if (r3 == 0) goto L_0x0033;
    L_0x001d:
        r3 = r2.next();	 Catch:{ all -> 0x0040 }
        r3 = r6.invoke(r3);	 Catch:{ all -> 0x0040 }
        r3 = (kotlin.Pair) r3;	 Catch:{ all -> 0x0040 }
        r4 = r3.getFirst();	 Catch:{ all -> 0x0040 }
        r3 = r3.getSecond();	 Catch:{ all -> 0x0040 }
        r0.put(r4, r3);	 Catch:{ all -> 0x0040 }
        goto L_0x000a;
    L_0x0033:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0040 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        r6 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        return r0;
    L_0x0040:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x0042 }
    L_0x0042:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        goto L_0x004e;
    L_0x004d:
        throw r7;
    L_0x004e:
        goto L_0x004d;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.associate$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, K> java.lang.Object associateBy(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends K> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Map<K, ? extends E>> r15) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r15 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associateBy$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r15;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associateBy$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associateBy$1;
        r0.<init>(r15);
    L_0x0018:
        r15 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0060;
    L_0x0023:
        if (r2 != r3) goto L_0x0058;
    L_0x0025:
        r13 = r0.L$8;
        r13 = (kotlinx.coroutines.channels.ChannelIterator) r13;
        r14 = r0.L$7;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        r2 = r0.L$6;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$5;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$4;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$3;
        r6 = (java.util.Map) r6;
        r7 = r0.L$2;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r0.L$1;
        r8 = (kotlin.jvm.functions.Function1) r8;
        r9 = r0.L$0;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        kotlin.ResultKt.throwOnFailure(r15);	 Catch:{ all -> 0x0055 }
        r11 = r7;
        r7 = r14;
        r14 = r9;
        r9 = r1;
        r1 = r11;
        r12 = r5;
        r5 = r2;
        r2 = r12;
        goto L_0x0096;
    L_0x0055:
        r13 = move-exception;
        goto L_0x00bb;
    L_0x0058:
        r13 = new java.lang.IllegalStateException;
        r14 = "call to 'resume' before 'invoke' with coroutine";
        r13.<init>(r14);
        throw r13;
    L_0x0060:
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = new java.util.LinkedHashMap;
        r15.<init>();
        r2 = 0;
        r4 = r13.iterator();	 Catch:{ all -> 0x00b8 }
        r7 = r13;
        r6 = r15;
        r8 = r1;
        r5 = r2;
        r1 = r7;
        r2 = r1;
        r15 = r14;
        r13 = r4;
        r14 = r2;
        r4 = r14;
    L_0x0077:
        r0.L$0 = r14;	 Catch:{ all -> 0x0055 }
        r0.L$1 = r15;	 Catch:{ all -> 0x0055 }
        r0.L$2 = r1;	 Catch:{ all -> 0x0055 }
        r0.L$3 = r6;	 Catch:{ all -> 0x0055 }
        r0.L$4 = r2;	 Catch:{ all -> 0x0055 }
        r0.L$5 = r4;	 Catch:{ all -> 0x0055 }
        r0.L$6 = r5;	 Catch:{ all -> 0x0055 }
        r0.L$7 = r7;	 Catch:{ all -> 0x0055 }
        r0.L$8 = r13;	 Catch:{ all -> 0x0055 }
        r0.label = r3;	 Catch:{ all -> 0x0055 }
        r9 = r13.hasNext(r0);	 Catch:{ all -> 0x0055 }
        if (r9 != r8) goto L_0x0092;	 Catch:{ all -> 0x0055 }
    L_0x0091:
        return r8;	 Catch:{ all -> 0x0055 }
    L_0x0092:
        r11 = r8;	 Catch:{ all -> 0x0055 }
        r8 = r15;	 Catch:{ all -> 0x0055 }
        r15 = r9;	 Catch:{ all -> 0x0055 }
        r9 = r11;	 Catch:{ all -> 0x0055 }
    L_0x0096:
        r15 = (java.lang.Boolean) r15;	 Catch:{ all -> 0x0055 }
        r15 = r15.booleanValue();	 Catch:{ all -> 0x0055 }
        if (r15 == 0) goto L_0x00ac;	 Catch:{ all -> 0x0055 }
    L_0x009e:
        r15 = r13.next();	 Catch:{ all -> 0x0055 }
        r10 = r8.invoke(r15);	 Catch:{ all -> 0x0055 }
        r6.put(r10, r15);	 Catch:{ all -> 0x0055 }
        r15 = r8;	 Catch:{ all -> 0x0055 }
        r8 = r9;	 Catch:{ all -> 0x0055 }
        goto L_0x0077;	 Catch:{ all -> 0x0055 }
    L_0x00ac:
        r13 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0055 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        return r6;
    L_0x00b8:
        r14 = move-exception;
        r4 = r13;
        r13 = r14;
    L_0x00bb:
        throw r13;	 Catch:{ all -> 0x00bc }
    L_0x00bc:
        r14 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r13);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00c8;
    L_0x00c7:
        throw r14;
    L_0x00c8:
        goto L_0x00c7;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.associateBy(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object associateBy$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = new java.util.LinkedHashMap;
        r0.<init>();
        r1 = 1;
        r2 = r5.iterator();	 Catch:{ all -> 0x0036 }
    L_0x000a:
        r3 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r3);	 Catch:{ all -> 0x0036 }
        r3 = r2.hasNext(r7);	 Catch:{ all -> 0x0036 }
        kotlin.jvm.internal.InlineMarker.mark(r1);	 Catch:{ all -> 0x0036 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x0036 }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x0036 }
        if (r3 == 0) goto L_0x0029;
    L_0x001d:
        r3 = r2.next();	 Catch:{ all -> 0x0036 }
        r4 = r6.invoke(r3);	 Catch:{ all -> 0x0036 }
        r0.put(r4, r3);	 Catch:{ all -> 0x0036 }
        goto L_0x000a;
    L_0x0029:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0036 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        r6 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        return r0;
    L_0x0036:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x0038 }
    L_0x0038:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        goto L_0x0044;
    L_0x0043:
        throw r7;
    L_0x0044:
        goto L_0x0043;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.associateBy$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, K, V> java.lang.Object associateBy(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r20, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends K> r21, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends V> r22, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Map<K, ? extends V>> r23) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r23;
        r1 = r0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associateBy$2;
        if (r1 == 0) goto L_0x0015;
    L_0x0006:
        r1 = r0;
        r1 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associateBy$2) r1;
        r2 = r1.label;
        r3 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r4 = r2 & r3;
        if (r4 == 0) goto L_0x0015;
    L_0x0011:
        r2 = r2 - r3;
        r1.label = r2;
        goto L_0x001a;
    L_0x0015:
        r1 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associateBy$2;
        r1.<init>(r0);
    L_0x001a:
        r0 = r1.result;
        r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r3 = r1.label;
        r4 = 1;
        if (r3 == 0) goto L_0x0077;
    L_0x0025:
        if (r3 != r4) goto L_0x006f;
    L_0x0027:
        r3 = r1.L$9;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r5 = r1.L$8;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r1.L$7;
        r6 = (java.lang.Throwable) r6;
        r7 = r1.L$6;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r1.L$5;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$4;
        r9 = (java.util.Map) r9;
        r10 = r1.L$3;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r11 = r1.L$2;
        r11 = (kotlin.jvm.functions.Function1) r11;
        r12 = r1.L$1;
        r12 = (kotlin.jvm.functions.Function1) r12;
        r13 = r1.L$0;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x006a }
        r15 = r13;
        r13 = r0;
        r0 = r15;
        r16 = r12;
        r12 = r2;
        r2 = r16;
        r17 = r11;
        r11 = r5;
        r5 = r17;
        r18 = r10;
        r10 = r6;
        r6 = r18;
        r19 = r8;
        r8 = r7;
        r7 = r19;
        goto L_0x00af;
    L_0x006a:
        r0 = move-exception;
        r1 = r0;
        r8 = r7;
        goto L_0x00d9;
    L_0x006f:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x0077:
        kotlin.ResultKt.throwOnFailure(r0);
        r0 = new java.util.LinkedHashMap;
        r0.<init>();
        r3 = 0;
        r5 = r20.iterator();	 Catch:{ all -> 0x00d5 }
        r6 = r20;
        r7 = r6;
        r8 = r7;
        r11 = r8;
        r9 = r0;
        r12 = r2;
        r10 = r3;
        r3 = r5;
        r0 = r11;
        r2 = r21;
        r5 = r22;
    L_0x0092:
        r1.L$0 = r0;	 Catch:{ all -> 0x00d3 }
        r1.L$1 = r2;	 Catch:{ all -> 0x00d3 }
        r1.L$2 = r5;	 Catch:{ all -> 0x00d3 }
        r1.L$3 = r6;	 Catch:{ all -> 0x00d3 }
        r1.L$4 = r9;	 Catch:{ all -> 0x00d3 }
        r1.L$5 = r7;	 Catch:{ all -> 0x00d3 }
        r1.L$6 = r8;	 Catch:{ all -> 0x00d3 }
        r1.L$7 = r10;	 Catch:{ all -> 0x00d3 }
        r1.L$8 = r11;	 Catch:{ all -> 0x00d3 }
        r1.L$9 = r3;	 Catch:{ all -> 0x00d3 }
        r1.label = r4;	 Catch:{ all -> 0x00d3 }
        r13 = r3.hasNext(r1);	 Catch:{ all -> 0x00d3 }
        if (r13 != r12) goto L_0x00af;	 Catch:{ all -> 0x00d3 }
    L_0x00ae:
        return r12;	 Catch:{ all -> 0x00d3 }
    L_0x00af:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x00d3 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x00d3 }
        if (r13 == 0) goto L_0x00c7;	 Catch:{ all -> 0x00d3 }
    L_0x00b7:
        r13 = r3.next();	 Catch:{ all -> 0x00d3 }
        r14 = r2.invoke(r13);	 Catch:{ all -> 0x00d3 }
        r13 = r5.invoke(r13);	 Catch:{ all -> 0x00d3 }
        r9.put(r14, r13);	 Catch:{ all -> 0x00d3 }
        goto L_0x0092;	 Catch:{ all -> 0x00d3 }
    L_0x00c7:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00d3 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r10);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        return r9;
    L_0x00d3:
        r0 = move-exception;
        goto L_0x00d8;
    L_0x00d5:
        r0 = move-exception;
        r8 = r20;
    L_0x00d8:
        r1 = r0;
    L_0x00d9:
        throw r1;	 Catch:{ all -> 0x00da }
    L_0x00da:
        r0 = move-exception;
        r2 = r0;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x00e7;
    L_0x00e6:
        throw r2;
    L_0x00e7:
        goto L_0x00e6;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.associateBy(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object associateBy$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
        /*
        r0 = new java.util.LinkedHashMap;
        r0.<init>();
        r1 = 1;
        r2 = r5.iterator();	 Catch:{ all -> 0x003a }
    L_0x000a:
        r3 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r3);	 Catch:{ all -> 0x003a }
        r3 = r2.hasNext(r8);	 Catch:{ all -> 0x003a }
        kotlin.jvm.internal.InlineMarker.mark(r1);	 Catch:{ all -> 0x003a }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x003a }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x003a }
        if (r3 == 0) goto L_0x002d;
    L_0x001d:
        r3 = r2.next();	 Catch:{ all -> 0x003a }
        r4 = r6.invoke(r3);	 Catch:{ all -> 0x003a }
        r3 = r7.invoke(r3);	 Catch:{ all -> 0x003a }
        r0.put(r4, r3);	 Catch:{ all -> 0x003a }
        goto L_0x000a;
    L_0x002d:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x003a }
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        r6 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        return r0;
    L_0x003a:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x003c }
    L_0x003c:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        goto L_0x0048;
    L_0x0047:
        throw r7;
    L_0x0048:
        goto L_0x0047;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.associateBy$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, K, M extends java.util.Map<? super K, ? super E>> java.lang.Object associateByTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r10, @org.jetbrains.annotations.NotNull M r11, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends K> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super M> r13) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r13 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associateByTo$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r13;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associateByTo$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associateByTo$1;
        r0.<init>(r13);
    L_0x0018:
        r13 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x005b;
    L_0x0023:
        if (r2 != r3) goto L_0x0053;
    L_0x0025:
        r10 = r0.L$7;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.L$6;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r12 = r0.L$5;
        r12 = (java.lang.Throwable) r12;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$2;
        r5 = (kotlin.jvm.functions.Function1) r5;
        r6 = r0.L$1;
        r6 = (java.util.Map) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r13);	 Catch:{ all -> 0x0050 }
        r9 = r6;
        r6 = r11;
        r11 = r7;
        r7 = r1;
        r1 = r4;
        r4 = r12;
        r12 = r9;
        goto L_0x008a;
    L_0x0050:
        r10 = move-exception;
        goto L_0x00b0;
    L_0x0053:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x005b:
        kotlin.ResultKt.throwOnFailure(r13);
        r13 = 0;
        r2 = r10.iterator();	 Catch:{ all -> 0x00ad }
        r5 = r10;
        r4 = r13;
        r6 = r1;
        r1 = r5;
        r13 = r12;
        r10 = r2;
        r2 = r1;
        r12 = r11;
        r11 = r2;
    L_0x006c:
        r0.L$0 = r11;	 Catch:{ all -> 0x0050 }
        r0.L$1 = r12;	 Catch:{ all -> 0x0050 }
        r0.L$2 = r13;	 Catch:{ all -> 0x0050 }
        r0.L$3 = r1;	 Catch:{ all -> 0x0050 }
        r0.L$4 = r2;	 Catch:{ all -> 0x0050 }
        r0.L$5 = r4;	 Catch:{ all -> 0x0050 }
        r0.L$6 = r5;	 Catch:{ all -> 0x0050 }
        r0.L$7 = r10;	 Catch:{ all -> 0x0050 }
        r0.label = r3;	 Catch:{ all -> 0x0050 }
        r7 = r10.hasNext(r0);	 Catch:{ all -> 0x0050 }
        if (r7 != r6) goto L_0x0085;	 Catch:{ all -> 0x0050 }
    L_0x0084:
        return r6;	 Catch:{ all -> 0x0050 }
    L_0x0085:
        r9 = r5;	 Catch:{ all -> 0x0050 }
        r5 = r13;	 Catch:{ all -> 0x0050 }
        r13 = r7;	 Catch:{ all -> 0x0050 }
        r7 = r6;	 Catch:{ all -> 0x0050 }
        r6 = r9;	 Catch:{ all -> 0x0050 }
    L_0x008a:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x0050 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x0050 }
        if (r13 == 0) goto L_0x00a1;	 Catch:{ all -> 0x0050 }
    L_0x0092:
        r13 = r10.next();	 Catch:{ all -> 0x0050 }
        r8 = r5.invoke(r13);	 Catch:{ all -> 0x0050 }
        r12.put(r8, r13);	 Catch:{ all -> 0x0050 }
        r13 = r5;	 Catch:{ all -> 0x0050 }
        r5 = r6;	 Catch:{ all -> 0x0050 }
        r6 = r7;	 Catch:{ all -> 0x0050 }
        goto L_0x006c;	 Catch:{ all -> 0x0050 }
    L_0x00a1:
        r10 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0050 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        return r12;
    L_0x00ad:
        r11 = move-exception;
        r2 = r10;
        r10 = r11;
    L_0x00b0:
        throw r10;	 Catch:{ all -> 0x00b1 }
    L_0x00b1:
        r11 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r10);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00bd;
    L_0x00bc:
        throw r11;
    L_0x00bd:
        goto L_0x00bc;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.associateByTo(kotlinx.coroutines.channels.ReceiveChannel, java.util.Map, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, K, V, M extends java.util.Map<? super K, ? super V>> java.lang.Object associateByTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r10, @org.jetbrains.annotations.NotNull M r11, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends K> r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends V> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super M> r14) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r14 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associateByTo$3;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r14;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associateByTo$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associateByTo$3;
        r0.<init>(r14);
    L_0x0018:
        r14 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0062;
    L_0x0023:
        if (r2 != r3) goto L_0x005a;
    L_0x0025:
        r10 = r0.L$8;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.L$7;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r12 = r0.L$6;
        r12 = (java.lang.Throwable) r12;
        r13 = r0.L$5;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r4 = r0.L$3;
        r4 = (kotlin.jvm.functions.Function1) r4;
        r5 = r0.L$2;
        r5 = (kotlin.jvm.functions.Function1) r5;
        r6 = r0.L$1;
        r6 = (java.util.Map) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r14);	 Catch:{ all -> 0x0056 }
        r9 = r5;
        r5 = r11;
        r11 = r4;
        r4 = r12;
        r12 = r6;
        r6 = r1;
        r1 = r2;
        r2 = r13;
        r13 = r9;
        goto L_0x0093;
    L_0x0056:
        r10 = move-exception;
        r2 = r13;
        goto L_0x00be;
    L_0x005a:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x0062:
        kotlin.ResultKt.throwOnFailure(r14);
        r14 = 0;
        r2 = r10.iterator();	 Catch:{ all -> 0x00bb }
        r5 = r10;
        r4 = r14;
        r6 = r1;
        r1 = r5;
        r14 = r13;
        r10 = r2;
        r2 = r1;
        r13 = r12;
        r12 = r11;
        r11 = r2;
    L_0x0074:
        r0.L$0 = r11;	 Catch:{ all -> 0x00b9 }
        r0.L$1 = r12;	 Catch:{ all -> 0x00b9 }
        r0.L$2 = r13;	 Catch:{ all -> 0x00b9 }
        r0.L$3 = r14;	 Catch:{ all -> 0x00b9 }
        r0.L$4 = r1;	 Catch:{ all -> 0x00b9 }
        r0.L$5 = r2;	 Catch:{ all -> 0x00b9 }
        r0.L$6 = r4;	 Catch:{ all -> 0x00b9 }
        r0.L$7 = r5;	 Catch:{ all -> 0x00b9 }
        r0.L$8 = r10;	 Catch:{ all -> 0x00b9 }
        r0.label = r3;	 Catch:{ all -> 0x00b9 }
        r7 = r10.hasNext(r0);	 Catch:{ all -> 0x00b9 }
        if (r7 != r6) goto L_0x008f;	 Catch:{ all -> 0x00b9 }
    L_0x008e:
        return r6;	 Catch:{ all -> 0x00b9 }
    L_0x008f:
        r9 = r7;	 Catch:{ all -> 0x00b9 }
        r7 = r11;	 Catch:{ all -> 0x00b9 }
        r11 = r14;	 Catch:{ all -> 0x00b9 }
        r14 = r9;	 Catch:{ all -> 0x00b9 }
    L_0x0093:
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x00b9 }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x00b9 }
        if (r14 == 0) goto L_0x00ad;	 Catch:{ all -> 0x00b9 }
    L_0x009b:
        r14 = r10.next();	 Catch:{ all -> 0x00b9 }
        r8 = r13.invoke(r14);	 Catch:{ all -> 0x00b9 }
        r14 = r11.invoke(r14);	 Catch:{ all -> 0x00b9 }
        r12.put(r8, r14);	 Catch:{ all -> 0x00b9 }
        r14 = r11;	 Catch:{ all -> 0x00b9 }
        r11 = r7;	 Catch:{ all -> 0x00b9 }
        goto L_0x0074;	 Catch:{ all -> 0x00b9 }
    L_0x00ad:
        r10 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00b9 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        return r12;
    L_0x00b9:
        r10 = move-exception;
        goto L_0x00be;
    L_0x00bb:
        r11 = move-exception;
        r2 = r10;
        r10 = r11;
    L_0x00be:
        throw r10;	 Catch:{ all -> 0x00bf }
    L_0x00bf:
        r11 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r10);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00cb;
    L_0x00ca:
        throw r11;
    L_0x00cb:
        goto L_0x00ca;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.associateByTo(kotlinx.coroutines.channels.ReceiveChannel, java.util.Map, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, K, V, M extends java.util.Map<? super K, ? super V>> java.lang.Object associateTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r10, @org.jetbrains.annotations.NotNull M r11, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends kotlin.Pair<? extends K, ? extends V>> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super M> r13) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r13 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associateTo$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r13;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associateTo$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$associateTo$1;
        r0.<init>(r13);
    L_0x0018:
        r13 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x005b;
    L_0x0023:
        if (r2 != r3) goto L_0x0053;
    L_0x0025:
        r10 = r0.L$7;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.L$6;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r12 = r0.L$5;
        r12 = (java.lang.Throwable) r12;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$2;
        r5 = (kotlin.jvm.functions.Function1) r5;
        r6 = r0.L$1;
        r6 = (java.util.Map) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r13);	 Catch:{ all -> 0x0050 }
        r9 = r6;
        r6 = r11;
        r11 = r7;
        r7 = r1;
        r1 = r4;
        r4 = r12;
        r12 = r9;
        goto L_0x008a;
    L_0x0050:
        r10 = move-exception;
        goto L_0x00ba;
    L_0x0053:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x005b:
        kotlin.ResultKt.throwOnFailure(r13);
        r13 = 0;
        r2 = r10.iterator();	 Catch:{ all -> 0x00b7 }
        r5 = r10;
        r4 = r13;
        r6 = r1;
        r1 = r5;
        r13 = r12;
        r10 = r2;
        r2 = r1;
        r12 = r11;
        r11 = r2;
    L_0x006c:
        r0.L$0 = r11;	 Catch:{ all -> 0x0050 }
        r0.L$1 = r12;	 Catch:{ all -> 0x0050 }
        r0.L$2 = r13;	 Catch:{ all -> 0x0050 }
        r0.L$3 = r1;	 Catch:{ all -> 0x0050 }
        r0.L$4 = r2;	 Catch:{ all -> 0x0050 }
        r0.L$5 = r4;	 Catch:{ all -> 0x0050 }
        r0.L$6 = r5;	 Catch:{ all -> 0x0050 }
        r0.L$7 = r10;	 Catch:{ all -> 0x0050 }
        r0.label = r3;	 Catch:{ all -> 0x0050 }
        r7 = r10.hasNext(r0);	 Catch:{ all -> 0x0050 }
        if (r7 != r6) goto L_0x0085;	 Catch:{ all -> 0x0050 }
    L_0x0084:
        return r6;	 Catch:{ all -> 0x0050 }
    L_0x0085:
        r9 = r5;	 Catch:{ all -> 0x0050 }
        r5 = r13;	 Catch:{ all -> 0x0050 }
        r13 = r7;	 Catch:{ all -> 0x0050 }
        r7 = r6;	 Catch:{ all -> 0x0050 }
        r6 = r9;	 Catch:{ all -> 0x0050 }
    L_0x008a:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x0050 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x0050 }
        if (r13 == 0) goto L_0x00ab;	 Catch:{ all -> 0x0050 }
    L_0x0092:
        r13 = r10.next();	 Catch:{ all -> 0x0050 }
        r13 = r5.invoke(r13);	 Catch:{ all -> 0x0050 }
        r13 = (kotlin.Pair) r13;	 Catch:{ all -> 0x0050 }
        r8 = r13.getFirst();	 Catch:{ all -> 0x0050 }
        r13 = r13.getSecond();	 Catch:{ all -> 0x0050 }
        r12.put(r8, r13);	 Catch:{ all -> 0x0050 }
        r13 = r5;	 Catch:{ all -> 0x0050 }
        r5 = r6;	 Catch:{ all -> 0x0050 }
        r6 = r7;	 Catch:{ all -> 0x0050 }
        goto L_0x006c;	 Catch:{ all -> 0x0050 }
    L_0x00ab:
        r10 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0050 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        return r12;
    L_0x00b7:
        r11 = move-exception;
        r2 = r10;
        r10 = r11;
    L_0x00ba:
        throw r10;	 Catch:{ all -> 0x00bb }
    L_0x00bb:
        r11 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r10);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00c7;
    L_0x00c6:
        throw r11;
    L_0x00c7:
        goto L_0x00c6;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.associateTo(kotlinx.coroutines.channels.ReceiveChannel, java.util.Map, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, C extends kotlinx.coroutines.channels.SendChannel<? super E>> java.lang.Object toChannel(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r10, @org.jetbrains.annotations.NotNull C r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r12) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r12 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$toChannel$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r12;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$toChannel$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$toChannel$1;
        r0.<init>(r12);
    L_0x0018:
        r12 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 2;
        r4 = 1;
        if (r2 == 0) goto L_0x0079;
    L_0x0024:
        if (r2 == r4) goto L_0x0057;
    L_0x0026:
        if (r2 != r3) goto L_0x004f;
    L_0x0028:
        r10 = r0.L$8;
        r10 = r0.L$7;
        r10 = r0.L$6;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.L$5;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r2 = r0.L$4;
        r2 = (java.lang.Throwable) r2;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$2;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r0.L$1;
        r7 = (kotlinx.coroutines.channels.SendChannel) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x0077 }
    L_0x004b:
        r12 = r2;
        r2 = r10;
        r10 = r5;
        goto L_0x0085;
    L_0x004f:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x0057:
        r10 = r0.L$6;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.L$5;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r2 = r0.L$4;
        r2 = (java.lang.Throwable) r2;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$2;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r0.L$1;
        r7 = (kotlinx.coroutines.channels.SendChannel) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x0077 }
        goto L_0x00a1;
    L_0x0077:
        r10 = move-exception;
        goto L_0x00d1;
    L_0x0079:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = 0;
        r2 = r10.iterator();	 Catch:{ all -> 0x00ce }
        r6 = r10;	 Catch:{ all -> 0x00ce }
        r8 = r6;	 Catch:{ all -> 0x00ce }
        r7 = r11;	 Catch:{ all -> 0x00ce }
        r11 = r8;	 Catch:{ all -> 0x00ce }
    L_0x0085:
        r0.L$0 = r8;	 Catch:{ all -> 0x00ce }
        r0.L$1 = r7;	 Catch:{ all -> 0x00ce }
        r0.L$2 = r6;	 Catch:{ all -> 0x00ce }
        r0.L$3 = r10;	 Catch:{ all -> 0x00ce }
        r0.L$4 = r12;	 Catch:{ all -> 0x00ce }
        r0.L$5 = r11;	 Catch:{ all -> 0x00ce }
        r0.L$6 = r2;	 Catch:{ all -> 0x00ce }
        r0.label = r4;	 Catch:{ all -> 0x00ce }
        r5 = r2.hasNext(r0);	 Catch:{ all -> 0x00ce }
        if (r5 != r1) goto L_0x009c;
    L_0x009b:
        return r1;
    L_0x009c:
        r9 = r5;
        r5 = r10;
        r10 = r2;
        r2 = r12;
        r12 = r9;
    L_0x00a1:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x0077 }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x0077 }
        if (r12 == 0) goto L_0x00c8;	 Catch:{ all -> 0x0077 }
    L_0x00a9:
        r12 = r10.next();	 Catch:{ all -> 0x0077 }
        r0.L$0 = r8;	 Catch:{ all -> 0x0077 }
        r0.L$1 = r7;	 Catch:{ all -> 0x0077 }
        r0.L$2 = r6;	 Catch:{ all -> 0x0077 }
        r0.L$3 = r5;	 Catch:{ all -> 0x0077 }
        r0.L$4 = r2;	 Catch:{ all -> 0x0077 }
        r0.L$5 = r11;	 Catch:{ all -> 0x0077 }
        r0.L$6 = r10;	 Catch:{ all -> 0x0077 }
        r0.L$7 = r12;	 Catch:{ all -> 0x0077 }
        r0.L$8 = r12;	 Catch:{ all -> 0x0077 }
        r0.label = r3;	 Catch:{ all -> 0x0077 }
        r12 = r7.send(r12, r0);	 Catch:{ all -> 0x0077 }
        if (r12 != r1) goto L_0x004b;	 Catch:{ all -> 0x0077 }
    L_0x00c7:
        return r1;	 Catch:{ all -> 0x0077 }
    L_0x00c8:
        r10 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0077 }
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r2);
        return r7;
    L_0x00ce:
        r11 = move-exception;
        r5 = r10;
        r10 = r11;
    L_0x00d1:
        throw r10;	 Catch:{ all -> 0x00d2 }
    L_0x00d2:
        r11 = move-exception;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r10);
        goto L_0x00d8;
    L_0x00d7:
        throw r11;
    L_0x00d8:
        goto L_0x00d7;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.toChannel(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, C extends java.util.Collection<? super E>> java.lang.Object toCollection(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r10, @org.jetbrains.annotations.NotNull C r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r12) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r12 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$toCollection$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r12;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$toCollection$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$toCollection$1;
        r0.<init>(r12);
    L_0x0018:
        r12 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0058;
    L_0x0023:
        if (r2 != r3) goto L_0x0050;
    L_0x0025:
        r10 = r0.L$6;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.L$5;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r2 = r0.L$4;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$2;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$1;
        r6 = (java.util.Collection) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x004d }
        r8 = r5;
        r5 = r11;
        r11 = r7;
        r7 = r1;
        r1 = r8;
        r9 = r4;
        r4 = r2;
        r2 = r9;
        goto L_0x0083;
    L_0x004d:
        r10 = move-exception;
        r2 = r4;
        goto L_0x00a0;
    L_0x0050:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x0058:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = 0;
        r2 = r10.iterator();	 Catch:{ all -> 0x009d }
        r5 = r10;
        r4 = r12;
        r6 = r1;
        r1 = r5;
        r12 = r11;
        r10 = r2;
        r11 = r1;
        r2 = r11;
    L_0x0068:
        r0.L$0 = r11;	 Catch:{ all -> 0x009b }
        r0.L$1 = r12;	 Catch:{ all -> 0x009b }
        r0.L$2 = r1;	 Catch:{ all -> 0x009b }
        r0.L$3 = r2;	 Catch:{ all -> 0x009b }
        r0.L$4 = r4;	 Catch:{ all -> 0x009b }
        r0.L$5 = r5;	 Catch:{ all -> 0x009b }
        r0.L$6 = r10;	 Catch:{ all -> 0x009b }
        r0.label = r3;	 Catch:{ all -> 0x009b }
        r7 = r10.hasNext(r0);	 Catch:{ all -> 0x009b }
        if (r7 != r6) goto L_0x007f;	 Catch:{ all -> 0x009b }
    L_0x007e:
        return r6;	 Catch:{ all -> 0x009b }
    L_0x007f:
        r8 = r6;	 Catch:{ all -> 0x009b }
        r6 = r12;	 Catch:{ all -> 0x009b }
        r12 = r7;	 Catch:{ all -> 0x009b }
        r7 = r8;	 Catch:{ all -> 0x009b }
    L_0x0083:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x009b }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x009b }
        if (r12 == 0) goto L_0x0095;	 Catch:{ all -> 0x009b }
    L_0x008b:
        r12 = r10.next();	 Catch:{ all -> 0x009b }
        r6.add(r12);	 Catch:{ all -> 0x009b }
        r12 = r6;	 Catch:{ all -> 0x009b }
        r6 = r7;	 Catch:{ all -> 0x009b }
        goto L_0x0068;	 Catch:{ all -> 0x009b }
    L_0x0095:
        r10 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x009b }
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        return r6;
    L_0x009b:
        r10 = move-exception;
        goto L_0x00a0;
    L_0x009d:
        r11 = move-exception;
        r2 = r10;
        r10 = r11;
    L_0x00a0:
        throw r10;	 Catch:{ all -> 0x00a1 }
    L_0x00a1:
        r11 = move-exception;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r10);
        goto L_0x00a7;
    L_0x00a6:
        throw r11;
    L_0x00a7:
        goto L_0x00a6;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.toCollection(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public static final <E> Object toList(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super List<? extends E>> continuation) {
        return ChannelsKt.toMutableList(receiveChannel, continuation);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    public static final <K, V> Object toMap(@NotNull ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel, @NotNull Continuation<? super Map<K, ? extends V>> continuation) {
        return ChannelsKt.toMap(receiveChannel, new LinkedHashMap(), continuation);
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <K, V, M extends java.util.Map<? super K, ? super V>> java.lang.Object toMap(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends kotlin.Pair<? extends K, ? extends V>> r11, @org.jetbrains.annotations.NotNull M r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super M> r13) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r13 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$toMap$2;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r13;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$toMap$2) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$toMap$2;
        r0.<init>(r13);
    L_0x0018:
        r13 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0059;
    L_0x0023:
        if (r2 != r3) goto L_0x0051;
    L_0x0025:
        r11 = r0.L$6;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r0.L$5;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r2 = r0.L$4;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$2;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$1;
        r6 = (java.util.Map) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r13);	 Catch:{ all -> 0x004d }
        r9 = r5;
        r5 = r12;
        r12 = r7;
        r7 = r1;
        r1 = r9;
        r10 = r4;
        r4 = r2;
        r2 = r10;
        goto L_0x0084;
    L_0x004d:
        r11 = move-exception;
        r2 = r4;
        goto L_0x00ab;
    L_0x0051:
        r11 = new java.lang.IllegalStateException;
        r12 = "call to 'resume' before 'invoke' with coroutine";
        r11.<init>(r12);
        throw r11;
    L_0x0059:
        kotlin.ResultKt.throwOnFailure(r13);
        r13 = 0;
        r2 = r11.iterator();	 Catch:{ all -> 0x00a8 }
        r5 = r11;
        r4 = r13;
        r6 = r1;
        r1 = r5;
        r13 = r12;
        r11 = r2;
        r12 = r1;
        r2 = r12;
    L_0x0069:
        r0.L$0 = r12;	 Catch:{ all -> 0x00a6 }
        r0.L$1 = r13;	 Catch:{ all -> 0x00a6 }
        r0.L$2 = r1;	 Catch:{ all -> 0x00a6 }
        r0.L$3 = r2;	 Catch:{ all -> 0x00a6 }
        r0.L$4 = r4;	 Catch:{ all -> 0x00a6 }
        r0.L$5 = r5;	 Catch:{ all -> 0x00a6 }
        r0.L$6 = r11;	 Catch:{ all -> 0x00a6 }
        r0.label = r3;	 Catch:{ all -> 0x00a6 }
        r7 = r11.hasNext(r0);	 Catch:{ all -> 0x00a6 }
        if (r7 != r6) goto L_0x0080;	 Catch:{ all -> 0x00a6 }
    L_0x007f:
        return r6;	 Catch:{ all -> 0x00a6 }
    L_0x0080:
        r9 = r6;	 Catch:{ all -> 0x00a6 }
        r6 = r13;	 Catch:{ all -> 0x00a6 }
        r13 = r7;	 Catch:{ all -> 0x00a6 }
        r7 = r9;	 Catch:{ all -> 0x00a6 }
    L_0x0084:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x00a6 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x00a6 }
        if (r13 == 0) goto L_0x00a0;	 Catch:{ all -> 0x00a6 }
    L_0x008c:
        r13 = r11.next();	 Catch:{ all -> 0x00a6 }
        r13 = (kotlin.Pair) r13;	 Catch:{ all -> 0x00a6 }
        r8 = r13.getFirst();	 Catch:{ all -> 0x00a6 }
        r13 = r13.getSecond();	 Catch:{ all -> 0x00a6 }
        r6.put(r8, r13);	 Catch:{ all -> 0x00a6 }
        r13 = r6;	 Catch:{ all -> 0x00a6 }
        r6 = r7;	 Catch:{ all -> 0x00a6 }
        goto L_0x0069;	 Catch:{ all -> 0x00a6 }
    L_0x00a0:
        r11 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00a6 }
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        return r6;
    L_0x00a6:
        r11 = move-exception;
        goto L_0x00ab;
    L_0x00a8:
        r12 = move-exception;
        r2 = r11;
        r11 = r12;
    L_0x00ab:
        throw r11;	 Catch:{ all -> 0x00ac }
    L_0x00ac:
        r12 = move-exception;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r11);
        goto L_0x00b2;
    L_0x00b1:
        throw r12;
    L_0x00b2:
        goto L_0x00b1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.toMap(kotlinx.coroutines.channels.ReceiveChannel, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    public static final <E> Object toMutableList(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super List<E>> continuation) {
        return ChannelsKt.toCollection(receiveChannel, new ArrayList(), continuation);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    public static final <E> Object toSet(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super Set<? extends E>> continuation) {
        return ChannelsKt.toMutableSet(receiveChannel, continuation);
    }

    public static /* synthetic */ ReceiveChannel flatMap$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.flatMap(receiveChannel, coroutineContext, function2);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E, R> ReceiveChannel<R> flatMap(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super ReceiveChannel<? extends R>>, ? extends Object> function2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$flatMap$1(receiveChannel, function2, null), 6, null);
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, K> java.lang.Object groupBy(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r18, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends K> r19, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Map<K, ? extends java.util.List<? extends E>>> r20) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r20;
        r1 = r0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$groupBy$1;
        if (r1 == 0) goto L_0x0015;
    L_0x0006:
        r1 = r0;
        r1 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$groupBy$1) r1;
        r2 = r1.label;
        r3 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r4 = r2 & r3;
        if (r4 == 0) goto L_0x0015;
    L_0x0011:
        r2 = r2 - r3;
        r1.label = r2;
        goto L_0x001a;
    L_0x0015:
        r1 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$groupBy$1;
        r1.<init>(r0);
    L_0x001a:
        r0 = r1.result;
        r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r3 = r1.label;
        r4 = 1;
        if (r3 == 0) goto L_0x0067;
    L_0x0025:
        if (r3 != r4) goto L_0x005f;
    L_0x0027:
        r3 = r1.L$8;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r5 = r1.L$7;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r1.L$6;
        r6 = (java.lang.Throwable) r6;
        r7 = r1.L$5;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r1.L$4;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$3;
        r9 = (java.util.Map) r9;
        r10 = r1.L$2;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r11 = r1.L$1;
        r11 = (kotlin.jvm.functions.Function1) r11;
        r12 = r1.L$0;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x005c }
        r15 = r11;
        r11 = r2;
        r2 = r15;
        r16 = r10;
        r10 = r5;
        r5 = r16;
        r17 = r8;
        r8 = r6;
        r6 = r17;
        goto L_0x009e;
    L_0x005c:
        r0 = move-exception;
        goto L_0x00d2;
    L_0x005f:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x0067:
        kotlin.ResultKt.throwOnFailure(r0);
        r0 = new java.util.LinkedHashMap;
        r0.<init>();
        r3 = 0;
        r5 = r18.iterator();	 Catch:{ all -> 0x00cf }
        r6 = r18;
        r7 = r6;
        r10 = r7;
        r9 = r0;
        r11 = r2;
        r8 = r3;
        r3 = r5;
        r0 = r10;
        r5 = r0;
        r2 = r19;
    L_0x0080:
        r1.L$0 = r0;	 Catch:{ all -> 0x005c }
        r1.L$1 = r2;	 Catch:{ all -> 0x005c }
        r1.L$2 = r5;	 Catch:{ all -> 0x005c }
        r1.L$3 = r9;	 Catch:{ all -> 0x005c }
        r1.L$4 = r6;	 Catch:{ all -> 0x005c }
        r1.L$5 = r7;	 Catch:{ all -> 0x005c }
        r1.L$6 = r8;	 Catch:{ all -> 0x005c }
        r1.L$7 = r10;	 Catch:{ all -> 0x005c }
        r1.L$8 = r3;	 Catch:{ all -> 0x005c }
        r1.label = r4;	 Catch:{ all -> 0x005c }
        r12 = r3.hasNext(r1);	 Catch:{ all -> 0x005c }
        if (r12 != r11) goto L_0x009b;	 Catch:{ all -> 0x005c }
    L_0x009a:
        return r11;	 Catch:{ all -> 0x005c }
    L_0x009b:
        r15 = r12;	 Catch:{ all -> 0x005c }
        r12 = r0;	 Catch:{ all -> 0x005c }
        r0 = r15;	 Catch:{ all -> 0x005c }
    L_0x009e:
        r0 = (java.lang.Boolean) r0;	 Catch:{ all -> 0x005c }
        r0 = r0.booleanValue();	 Catch:{ all -> 0x005c }
        if (r0 == 0) goto L_0x00c3;	 Catch:{ all -> 0x005c }
    L_0x00a6:
        r0 = r3.next();	 Catch:{ all -> 0x005c }
        r13 = r2.invoke(r0);	 Catch:{ all -> 0x005c }
        r14 = r9.get(r13);	 Catch:{ all -> 0x005c }
        if (r14 != 0) goto L_0x00bc;	 Catch:{ all -> 0x005c }
    L_0x00b4:
        r14 = new java.util.ArrayList;	 Catch:{ all -> 0x005c }
        r14.<init>();	 Catch:{ all -> 0x005c }
        r9.put(r13, r14);	 Catch:{ all -> 0x005c }
    L_0x00bc:
        r14 = (java.util.List) r14;	 Catch:{ all -> 0x005c }
        r14.add(r0);	 Catch:{ all -> 0x005c }
        r0 = r12;	 Catch:{ all -> 0x005c }
        goto L_0x0080;	 Catch:{ all -> 0x005c }
    L_0x00c3:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x005c }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r8);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        return r9;
    L_0x00cf:
        r0 = move-exception;
        r7 = r18;
    L_0x00d2:
        r1 = r0;
        throw r1;	 Catch:{ all -> 0x00d4 }
    L_0x00d4:
        r0 = move-exception;
        r2 = r0;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x00e1;
    L_0x00e0:
        throw r2;
    L_0x00e1:
        goto L_0x00e0;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.groupBy(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object groupBy$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
        /*
        r0 = new java.util.LinkedHashMap;
        r0.<init>();
        r1 = 1;
        r2 = r6.iterator();	 Catch:{ all -> 0x0046 }
    L_0x000a:
        r3 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r3);	 Catch:{ all -> 0x0046 }
        r3 = r2.hasNext(r8);	 Catch:{ all -> 0x0046 }
        kotlin.jvm.internal.InlineMarker.mark(r1);	 Catch:{ all -> 0x0046 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x0046 }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x0046 }
        if (r3 == 0) goto L_0x0039;
    L_0x001d:
        r3 = r2.next();	 Catch:{ all -> 0x0046 }
        r4 = r7.invoke(r3);	 Catch:{ all -> 0x0046 }
        r5 = r0.get(r4);	 Catch:{ all -> 0x0046 }
        if (r5 != 0) goto L_0x0033;
    L_0x002b:
        r5 = new java.util.ArrayList;	 Catch:{ all -> 0x0046 }
        r5.<init>();	 Catch:{ all -> 0x0046 }
        r0.put(r4, r5);	 Catch:{ all -> 0x0046 }
    L_0x0033:
        r5 = (java.util.List) r5;	 Catch:{ all -> 0x0046 }
        r5.add(r3);	 Catch:{ all -> 0x0046 }
        goto L_0x000a;
    L_0x0039:
        r7 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0046 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        r7 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        return r0;
    L_0x0046:
        r7 = move-exception;
        throw r7;	 Catch:{ all -> 0x0048 }
    L_0x0048:
        r8 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        goto L_0x0054;
    L_0x0053:
        throw r8;
    L_0x0054:
        goto L_0x0053;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.groupBy$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, K, V> java.lang.Object groupBy(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r21, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends K> r22, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends V> r23, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Map<K, ? extends java.util.List<? extends V>>> r24) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r24;
        r1 = r0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$groupBy$2;
        if (r1 == 0) goto L_0x0015;
    L_0x0006:
        r1 = r0;
        r1 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$groupBy$2) r1;
        r2 = r1.label;
        r3 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r4 = r2 & r3;
        if (r4 == 0) goto L_0x0015;
    L_0x0011:
        r2 = r2 - r3;
        r1.label = r2;
        goto L_0x001a;
    L_0x0015:
        r1 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$groupBy$2;
        r1.<init>(r0);
    L_0x001a:
        r0 = r1.result;
        r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r3 = r1.label;
        r4 = 1;
        if (r3 == 0) goto L_0x0079;
    L_0x0025:
        if (r3 != r4) goto L_0x0071;
    L_0x0027:
        r3 = r1.L$9;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r5 = r1.L$8;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r1.L$7;
        r6 = (java.lang.Throwable) r6;
        r7 = r1.L$6;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r1.L$5;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$4;
        r9 = (java.util.Map) r9;
        r10 = r1.L$3;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r11 = r1.L$2;
        r11 = (kotlin.jvm.functions.Function1) r11;
        r12 = r1.L$1;
        r12 = (kotlin.jvm.functions.Function1) r12;
        r13 = r1.L$0;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x006c }
        r16 = r13;
        r13 = r0;
        r0 = r16;
        r17 = r12;
        r12 = r2;
        r2 = r17;
        r18 = r11;
        r11 = r5;
        r5 = r18;
        r19 = r10;
        r10 = r6;
        r6 = r19;
        r20 = r8;
        r8 = r7;
        r7 = r20;
        goto L_0x00b1;
    L_0x006c:
        r0 = move-exception;
        r1 = r0;
        r8 = r7;
        goto L_0x00eb;
    L_0x0071:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x0079:
        kotlin.ResultKt.throwOnFailure(r0);
        r0 = new java.util.LinkedHashMap;
        r0.<init>();
        r3 = 0;
        r5 = r21.iterator();	 Catch:{ all -> 0x00e7 }
        r6 = r21;
        r7 = r6;
        r8 = r7;
        r11 = r8;
        r9 = r0;
        r12 = r2;
        r10 = r3;
        r3 = r5;
        r0 = r11;
        r2 = r22;
        r5 = r23;
    L_0x0094:
        r1.L$0 = r0;	 Catch:{ all -> 0x00e5 }
        r1.L$1 = r2;	 Catch:{ all -> 0x00e5 }
        r1.L$2 = r5;	 Catch:{ all -> 0x00e5 }
        r1.L$3 = r6;	 Catch:{ all -> 0x00e5 }
        r1.L$4 = r9;	 Catch:{ all -> 0x00e5 }
        r1.L$5 = r7;	 Catch:{ all -> 0x00e5 }
        r1.L$6 = r8;	 Catch:{ all -> 0x00e5 }
        r1.L$7 = r10;	 Catch:{ all -> 0x00e5 }
        r1.L$8 = r11;	 Catch:{ all -> 0x00e5 }
        r1.L$9 = r3;	 Catch:{ all -> 0x00e5 }
        r1.label = r4;	 Catch:{ all -> 0x00e5 }
        r13 = r3.hasNext(r1);	 Catch:{ all -> 0x00e5 }
        if (r13 != r12) goto L_0x00b1;	 Catch:{ all -> 0x00e5 }
    L_0x00b0:
        return r12;	 Catch:{ all -> 0x00e5 }
    L_0x00b1:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x00e5 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x00e5 }
        if (r13 == 0) goto L_0x00d9;	 Catch:{ all -> 0x00e5 }
    L_0x00b9:
        r13 = r3.next();	 Catch:{ all -> 0x00e5 }
        r14 = r2.invoke(r13);	 Catch:{ all -> 0x00e5 }
        r15 = r9.get(r14);	 Catch:{ all -> 0x00e5 }
        if (r15 != 0) goto L_0x00cf;	 Catch:{ all -> 0x00e5 }
    L_0x00c7:
        r15 = new java.util.ArrayList;	 Catch:{ all -> 0x00e5 }
        r15.<init>();	 Catch:{ all -> 0x00e5 }
        r9.put(r14, r15);	 Catch:{ all -> 0x00e5 }
    L_0x00cf:
        r15 = (java.util.List) r15;	 Catch:{ all -> 0x00e5 }
        r13 = r5.invoke(r13);	 Catch:{ all -> 0x00e5 }
        r15.add(r13);	 Catch:{ all -> 0x00e5 }
        goto L_0x0094;	 Catch:{ all -> 0x00e5 }
    L_0x00d9:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00e5 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r10);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        return r9;
    L_0x00e5:
        r0 = move-exception;
        goto L_0x00ea;
    L_0x00e7:
        r0 = move-exception;
        r8 = r21;
    L_0x00ea:
        r1 = r0;
    L_0x00eb:
        throw r1;	 Catch:{ all -> 0x00ec }
    L_0x00ec:
        r0 = move-exception;
        r2 = r0;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x00f9;
    L_0x00f8:
        throw r2;
    L_0x00f9:
        goto L_0x00f8;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.groupBy(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object groupBy$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r7, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r9) {
        /*
        r0 = new java.util.LinkedHashMap;
        r0.<init>();
        r1 = 1;
        r2 = r6.iterator();	 Catch:{ all -> 0x004a }
    L_0x000a:
        r3 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r3);	 Catch:{ all -> 0x004a }
        r3 = r2.hasNext(r9);	 Catch:{ all -> 0x004a }
        kotlin.jvm.internal.InlineMarker.mark(r1);	 Catch:{ all -> 0x004a }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x004a }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x004a }
        if (r3 == 0) goto L_0x003d;
    L_0x001d:
        r3 = r2.next();	 Catch:{ all -> 0x004a }
        r4 = r7.invoke(r3);	 Catch:{ all -> 0x004a }
        r5 = r0.get(r4);	 Catch:{ all -> 0x004a }
        if (r5 != 0) goto L_0x0033;
    L_0x002b:
        r5 = new java.util.ArrayList;	 Catch:{ all -> 0x004a }
        r5.<init>();	 Catch:{ all -> 0x004a }
        r0.put(r4, r5);	 Catch:{ all -> 0x004a }
    L_0x0033:
        r5 = (java.util.List) r5;	 Catch:{ all -> 0x004a }
        r3 = r8.invoke(r3);	 Catch:{ all -> 0x004a }
        r5.add(r3);	 Catch:{ all -> 0x004a }
        goto L_0x000a;
    L_0x003d:
        r7 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x004a }
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        r7 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        return r0;
    L_0x004a:
        r7 = move-exception;
        throw r7;	 Catch:{ all -> 0x004c }
    L_0x004c:
        r8 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        goto L_0x0058;
    L_0x0057:
        throw r8;
    L_0x0058:
        goto L_0x0057;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.groupBy$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, K, M extends java.util.Map<? super K, java.util.List<E>>> java.lang.Object groupByTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r12, @org.jetbrains.annotations.NotNull M r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends K> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super M> r15) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r15 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$groupByTo$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r15;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$groupByTo$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$groupByTo$1;
        r0.<init>(r15);
    L_0x0018:
        r15 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x005c;
    L_0x0023:
        if (r2 != r3) goto L_0x0054;
    L_0x0025:
        r12 = r0.L$7;
        r12 = (kotlinx.coroutines.channels.ChannelIterator) r12;
        r13 = r0.L$6;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        r14 = r0.L$5;
        r14 = (java.lang.Throwable) r14;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$2;
        r5 = (kotlin.jvm.functions.Function1) r5;
        r6 = r0.L$1;
        r6 = (java.util.Map) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r15);	 Catch:{ all -> 0x0051 }
        r10 = r7;
        r7 = r13;
        r13 = r10;
        r11 = r4;
        r4 = r14;
        r14 = r6;
        r6 = r1;
        r1 = r11;
        goto L_0x008a;
    L_0x0051:
        r12 = move-exception;
        goto L_0x00bf;
    L_0x0054:
        r12 = new java.lang.IllegalStateException;
        r13 = "call to 'resume' before 'invoke' with coroutine";
        r12.<init>(r13);
        throw r12;
    L_0x005c:
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = 0;
        r2 = r12.iterator();	 Catch:{ all -> 0x00bc }
        r5 = r12;
        r4 = r15;
        r6 = r1;
        r1 = r5;
        r15 = r14;
        r12 = r2;
        r2 = r1;
        r14 = r13;
        r13 = r2;
    L_0x006d:
        r0.L$0 = r13;	 Catch:{ all -> 0x0051 }
        r0.L$1 = r14;	 Catch:{ all -> 0x0051 }
        r0.L$2 = r15;	 Catch:{ all -> 0x0051 }
        r0.L$3 = r1;	 Catch:{ all -> 0x0051 }
        r0.L$4 = r2;	 Catch:{ all -> 0x0051 }
        r0.L$5 = r4;	 Catch:{ all -> 0x0051 }
        r0.L$6 = r5;	 Catch:{ all -> 0x0051 }
        r0.L$7 = r12;	 Catch:{ all -> 0x0051 }
        r0.label = r3;	 Catch:{ all -> 0x0051 }
        r7 = r12.hasNext(r0);	 Catch:{ all -> 0x0051 }
        if (r7 != r6) goto L_0x0086;	 Catch:{ all -> 0x0051 }
    L_0x0085:
        return r6;	 Catch:{ all -> 0x0051 }
    L_0x0086:
        r10 = r5;	 Catch:{ all -> 0x0051 }
        r5 = r15;	 Catch:{ all -> 0x0051 }
        r15 = r7;	 Catch:{ all -> 0x0051 }
        r7 = r10;	 Catch:{ all -> 0x0051 }
    L_0x008a:
        r15 = (java.lang.Boolean) r15;	 Catch:{ all -> 0x0051 }
        r15 = r15.booleanValue();	 Catch:{ all -> 0x0051 }
        if (r15 == 0) goto L_0x00b0;	 Catch:{ all -> 0x0051 }
    L_0x0092:
        r15 = r12.next();	 Catch:{ all -> 0x0051 }
        r8 = r5.invoke(r15);	 Catch:{ all -> 0x0051 }
        r9 = r14.get(r8);	 Catch:{ all -> 0x0051 }
        if (r9 != 0) goto L_0x00a8;	 Catch:{ all -> 0x0051 }
    L_0x00a0:
        r9 = new java.util.ArrayList;	 Catch:{ all -> 0x0051 }
        r9.<init>();	 Catch:{ all -> 0x0051 }
        r14.put(r8, r9);	 Catch:{ all -> 0x0051 }
    L_0x00a8:
        r9 = (java.util.List) r9;	 Catch:{ all -> 0x0051 }
        r9.add(r15);	 Catch:{ all -> 0x0051 }
        r15 = r5;	 Catch:{ all -> 0x0051 }
        r5 = r7;	 Catch:{ all -> 0x0051 }
        goto L_0x006d;	 Catch:{ all -> 0x0051 }
    L_0x00b0:
        r12 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0051 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        return r14;
    L_0x00bc:
        r13 = move-exception;
        r2 = r12;
        r12 = r13;
    L_0x00bf:
        throw r12;	 Catch:{ all -> 0x00c0 }
    L_0x00c0:
        r13 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r12);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00cc;
    L_0x00cb:
        throw r13;
    L_0x00cc:
        goto L_0x00cb;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.groupByTo(kotlinx.coroutines.channels.ReceiveChannel, java.util.Map, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, K, V, M extends java.util.Map<? super K, java.util.List<V>>> java.lang.Object groupByTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r11, @org.jetbrains.annotations.NotNull M r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends K> r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends V> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super M> r15) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r15 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$groupByTo$3;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r15;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$groupByTo$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$groupByTo$3;
        r0.<init>(r15);
    L_0x0018:
        r15 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0062;
    L_0x0023:
        if (r2 != r3) goto L_0x005a;
    L_0x0025:
        r11 = r0.L$8;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r0.L$7;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r13 = r0.L$6;
        r13 = (java.lang.Throwable) r13;
        r14 = r0.L$5;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r4 = r0.L$3;
        r4 = (kotlin.jvm.functions.Function1) r4;
        r5 = r0.L$2;
        r5 = (kotlin.jvm.functions.Function1) r5;
        r6 = r0.L$1;
        r6 = (java.util.Map) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r15);	 Catch:{ all -> 0x0056 }
        r10 = r5;
        r5 = r12;
        r12 = r4;
        r4 = r13;
        r13 = r6;
        r6 = r1;
        r1 = r2;
        r2 = r14;
        r14 = r10;
        goto L_0x0093;
    L_0x0056:
        r11 = move-exception;
        r2 = r14;
        goto L_0x00ce;
    L_0x005a:
        r11 = new java.lang.IllegalStateException;
        r12 = "call to 'resume' before 'invoke' with coroutine";
        r11.<init>(r12);
        throw r11;
    L_0x0062:
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = 0;
        r2 = r11.iterator();	 Catch:{ all -> 0x00cb }
        r5 = r11;
        r4 = r15;
        r6 = r1;
        r1 = r5;
        r15 = r14;
        r11 = r2;
        r2 = r1;
        r14 = r13;
        r13 = r12;
        r12 = r2;
    L_0x0074:
        r0.L$0 = r12;	 Catch:{ all -> 0x00c9 }
        r0.L$1 = r13;	 Catch:{ all -> 0x00c9 }
        r0.L$2 = r14;	 Catch:{ all -> 0x00c9 }
        r0.L$3 = r15;	 Catch:{ all -> 0x00c9 }
        r0.L$4 = r1;	 Catch:{ all -> 0x00c9 }
        r0.L$5 = r2;	 Catch:{ all -> 0x00c9 }
        r0.L$6 = r4;	 Catch:{ all -> 0x00c9 }
        r0.L$7 = r5;	 Catch:{ all -> 0x00c9 }
        r0.L$8 = r11;	 Catch:{ all -> 0x00c9 }
        r0.label = r3;	 Catch:{ all -> 0x00c9 }
        r7 = r11.hasNext(r0);	 Catch:{ all -> 0x00c9 }
        if (r7 != r6) goto L_0x008f;	 Catch:{ all -> 0x00c9 }
    L_0x008e:
        return r6;	 Catch:{ all -> 0x00c9 }
    L_0x008f:
        r10 = r7;	 Catch:{ all -> 0x00c9 }
        r7 = r12;	 Catch:{ all -> 0x00c9 }
        r12 = r15;	 Catch:{ all -> 0x00c9 }
        r15 = r10;	 Catch:{ all -> 0x00c9 }
    L_0x0093:
        r15 = (java.lang.Boolean) r15;	 Catch:{ all -> 0x00c9 }
        r15 = r15.booleanValue();	 Catch:{ all -> 0x00c9 }
        if (r15 == 0) goto L_0x00bd;	 Catch:{ all -> 0x00c9 }
    L_0x009b:
        r15 = r11.next();	 Catch:{ all -> 0x00c9 }
        r8 = r14.invoke(r15);	 Catch:{ all -> 0x00c9 }
        r9 = r13.get(r8);	 Catch:{ all -> 0x00c9 }
        if (r9 != 0) goto L_0x00b1;	 Catch:{ all -> 0x00c9 }
    L_0x00a9:
        r9 = new java.util.ArrayList;	 Catch:{ all -> 0x00c9 }
        r9.<init>();	 Catch:{ all -> 0x00c9 }
        r13.put(r8, r9);	 Catch:{ all -> 0x00c9 }
    L_0x00b1:
        r9 = (java.util.List) r9;	 Catch:{ all -> 0x00c9 }
        r15 = r12.invoke(r15);	 Catch:{ all -> 0x00c9 }
        r9.add(r15);	 Catch:{ all -> 0x00c9 }
        r15 = r12;	 Catch:{ all -> 0x00c9 }
        r12 = r7;	 Catch:{ all -> 0x00c9 }
        goto L_0x0074;	 Catch:{ all -> 0x00c9 }
    L_0x00bd:
        r11 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00c9 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        return r13;
    L_0x00c9:
        r11 = move-exception;
        goto L_0x00ce;
    L_0x00cb:
        r12 = move-exception;
        r2 = r11;
        r11 = r12;
    L_0x00ce:
        throw r11;	 Catch:{ all -> 0x00cf }
    L_0x00cf:
        r12 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r11);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00db;
    L_0x00da:
        throw r12;
    L_0x00db:
        goto L_0x00da;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.groupByTo(kotlinx.coroutines.channels.ReceiveChannel, java.util.Map, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ ReceiveChannel map$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.map(receiveChannel, coroutineContext, function2);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E, R> ReceiveChannel<R> map(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super R>, ? extends Object> function2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$map$1(receiveChannel, function2, null), 6, null);
    }

    public static /* synthetic */ ReceiveChannel mapIndexed$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function3 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.mapIndexed(receiveChannel, coroutineContext, function3);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E, R> ReceiveChannel<R> mapIndexed(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function3<? super Integer, ? super E, ? super Continuation<? super R>, ? extends Object> function3) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$mapIndexed$1(receiveChannel, function3, null), 6, null);
    }

    public static /* synthetic */ ReceiveChannel mapIndexedNotNull$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function3 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.mapIndexedNotNull(receiveChannel, coroutineContext, function3);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E, R> ReceiveChannel<R> mapIndexedNotNull(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function3<? super Integer, ? super E, ? super Continuation<? super R>, ? extends Object> function3) {
        return ChannelsKt.filterNotNull(ChannelsKt.mapIndexed(receiveChannel, coroutineContext, function3));
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, R, C extends java.util.Collection<? super R>> java.lang.Object mapIndexedNotNullTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r21, @org.jetbrains.annotations.NotNull C r22, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super E, ? extends R> r23, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r24) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r24;
        r1 = r0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapIndexedNotNullTo$1;
        if (r1 == 0) goto L_0x0015;
    L_0x0006:
        r1 = r0;
        r1 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapIndexedNotNullTo$1) r1;
        r2 = r1.label;
        r3 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r4 = r2 & r3;
        if (r4 == 0) goto L_0x0015;
    L_0x0011:
        r2 = r2 - r3;
        r1.label = r2;
        goto L_0x001a;
    L_0x0015:
        r1 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapIndexedNotNullTo$1;
        r1.<init>(r0);
    L_0x001a:
        r0 = r1.result;
        r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r3 = r1.label;
        r4 = 1;
        if (r3 == 0) goto L_0x0079;
    L_0x0025:
        if (r3 != r4) goto L_0x0071;
    L_0x0027:
        r3 = r1.L$9;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r5 = r1.L$8;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r1.L$7;
        r6 = (java.lang.Throwable) r6;
        r7 = r1.L$6;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r1.L$5;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$4;
        r9 = (kotlin.jvm.internal.Ref.IntRef) r9;
        r10 = r1.L$3;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r11 = r1.L$2;
        r11 = (kotlin.jvm.functions.Function2) r11;
        r12 = r1.L$1;
        r12 = (java.util.Collection) r12;
        r13 = r1.L$0;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x006c }
        r16 = r13;
        r13 = r0;
        r0 = r16;
        r17 = r12;
        r12 = r2;
        r2 = r17;
        r18 = r11;
        r11 = r5;
        r5 = r18;
        r19 = r10;
        r10 = r6;
        r6 = r19;
        r20 = r8;
        r8 = r7;
        r7 = r20;
        goto L_0x00b4;
    L_0x006c:
        r0 = move-exception;
        r1 = r0;
        r8 = r7;
        goto L_0x00f9;
    L_0x0071:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x0079:
        kotlin.ResultKt.throwOnFailure(r0);
        r0 = new kotlin.jvm.internal.Ref$IntRef;
        r0.<init>();
        r3 = 0;
        r0.element = r3;
        r3 = 0;
        r5 = r21.iterator();	 Catch:{ all -> 0x00f5 }
        r6 = r21;
        r7 = r6;
        r8 = r7;
        r11 = r8;
        r9 = r0;
        r12 = r2;
        r10 = r3;
        r3 = r5;
        r0 = r11;
        r2 = r22;
        r5 = r23;
    L_0x0097:
        r1.L$0 = r0;	 Catch:{ all -> 0x00f3 }
        r1.L$1 = r2;	 Catch:{ all -> 0x00f3 }
        r1.L$2 = r5;	 Catch:{ all -> 0x00f3 }
        r1.L$3 = r6;	 Catch:{ all -> 0x00f3 }
        r1.L$4 = r9;	 Catch:{ all -> 0x00f3 }
        r1.L$5 = r7;	 Catch:{ all -> 0x00f3 }
        r1.L$6 = r8;	 Catch:{ all -> 0x00f3 }
        r1.L$7 = r10;	 Catch:{ all -> 0x00f3 }
        r1.L$8 = r11;	 Catch:{ all -> 0x00f3 }
        r1.L$9 = r3;	 Catch:{ all -> 0x00f3 }
        r1.label = r4;	 Catch:{ all -> 0x00f3 }
        r13 = r3.hasNext(r1);	 Catch:{ all -> 0x00f3 }
        if (r13 != r12) goto L_0x00b4;	 Catch:{ all -> 0x00f3 }
    L_0x00b3:
        return r12;	 Catch:{ all -> 0x00f3 }
    L_0x00b4:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x00f3 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x00f3 }
        if (r13 == 0) goto L_0x00e6;	 Catch:{ all -> 0x00f3 }
    L_0x00bc:
        r13 = r3.next();	 Catch:{ all -> 0x00f3 }
        r14 = new kotlin.collections.IndexedValue;	 Catch:{ all -> 0x00f3 }
        r15 = r9.element;	 Catch:{ all -> 0x00f3 }
        r4 = r15 + 1;	 Catch:{ all -> 0x00f3 }
        r9.element = r4;	 Catch:{ all -> 0x00f3 }
        r14.<init>(r15, r13);	 Catch:{ all -> 0x00f3 }
        r4 = r14.component1();	 Catch:{ all -> 0x00f3 }
        r13 = r14.component2();	 Catch:{ all -> 0x00f3 }
        r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4);	 Catch:{ all -> 0x00f3 }
        r4 = r5.invoke(r4, r13);	 Catch:{ all -> 0x00f3 }
        if (r4 == 0) goto L_0x00e4;	 Catch:{ all -> 0x00f3 }
    L_0x00dd:
        r4 = r2.add(r4);	 Catch:{ all -> 0x00f3 }
        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4);	 Catch:{ all -> 0x00f3 }
    L_0x00e4:
        r4 = 1;	 Catch:{ all -> 0x00f3 }
        goto L_0x0097;	 Catch:{ all -> 0x00f3 }
    L_0x00e6:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00f3 }
        r1 = 1;
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r10);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        return r2;
    L_0x00f3:
        r0 = move-exception;
        goto L_0x00f8;
    L_0x00f5:
        r0 = move-exception;
        r8 = r21;
    L_0x00f8:
        r1 = r0;
    L_0x00f9:
        throw r1;	 Catch:{ all -> 0x00fa }
    L_0x00fa:
        r0 = move-exception;
        r2 = r0;
        r3 = 1;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x0108;
    L_0x0107:
        throw r2;
    L_0x0108:
        goto L_0x0107;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapIndexedNotNullTo(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, R, C extends kotlinx.coroutines.channels.SendChannel<? super R>> java.lang.Object mapIndexedNotNullTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r20, @org.jetbrains.annotations.NotNull C r21, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super E, ? extends R> r22, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r23) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r23;
        r1 = r0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapIndexedNotNullTo$3;
        if (r1 == 0) goto L_0x0015;
    L_0x0006:
        r1 = r0;
        r1 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapIndexedNotNullTo$3) r1;
        r2 = r1.label;
        r3 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r4 = r2 & r3;
        if (r4 == 0) goto L_0x0015;
    L_0x0011:
        r2 = r2 - r3;
        r1.label = r2;
        goto L_0x001a;
    L_0x0015:
        r1 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapIndexedNotNullTo$3;
        r1.<init>(r0);
    L_0x001a:
        r0 = r1.result;
        r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r3 = r1.label;
        r4 = 2;
        r5 = 1;
        if (r3 == 0) goto L_0x00a1;
    L_0x0026:
        if (r3 == r5) goto L_0x006d;
    L_0x0028:
        if (r3 != r4) goto L_0x0065;
    L_0x002a:
        r3 = r1.L$14;
        r3 = r1.L$13;
        r3 = r1.I$0;
        r3 = r1.L$12;
        r3 = (kotlin.collections.IndexedValue) r3;
        r3 = r1.L$11;
        r3 = r1.L$10;
        r3 = r1.L$9;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r6 = r1.L$8;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r1.L$7;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$6;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$5;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r10 = r1.L$4;
        r10 = (kotlin.jvm.internal.Ref.IntRef) r10;
        r11 = r1.L$3;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r12 = r1.L$2;
        r12 = (kotlin.jvm.functions.Function2) r12;
        r13 = r1.L$1;
        r13 = (kotlinx.coroutines.channels.SendChannel) r13;
        r14 = r1.L$0;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x009e }
        goto L_0x0149;
    L_0x0065:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x006d:
        r3 = r1.L$9;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r6 = r1.L$8;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r1.L$7;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$6;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$5;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r10 = r1.L$4;
        r10 = (kotlin.jvm.internal.Ref.IntRef) r10;
        r11 = r1.L$3;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r12 = r1.L$2;
        r12 = (kotlin.jvm.functions.Function2) r12;
        r13 = r1.L$1;
        r13 = (kotlinx.coroutines.channels.SendChannel) r13;
        r14 = r1.L$0;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x009e }
        r16 = r14;
        r14 = r0;
        r0 = r16;
        goto L_0x00f0;
    L_0x009e:
        r0 = move-exception;
        goto L_0x018c;
    L_0x00a1:
        kotlin.ResultKt.throwOnFailure(r0);
        r0 = new kotlin.jvm.internal.Ref$IntRef;
        r0.<init>();
        r3 = 0;
        r0.element = r3;
        r3 = 0;
        r6 = r20.iterator();	 Catch:{ all -> 0x0189 }
        r7 = r20;
        r9 = r7;
        r10 = r9;
        r12 = r10;
        r8 = r0;
        r13 = r2;
        r11 = r3;
        r0 = r12;
        r2 = r21;
        r3 = r22;
    L_0x00be:
        r1.L$0 = r0;	 Catch:{ all -> 0x0185 }
        r1.L$1 = r2;	 Catch:{ all -> 0x0185 }
        r1.L$2 = r3;	 Catch:{ all -> 0x0185 }
        r1.L$3 = r7;	 Catch:{ all -> 0x0185 }
        r1.L$4 = r8;	 Catch:{ all -> 0x0185 }
        r1.L$5 = r9;	 Catch:{ all -> 0x0185 }
        r1.L$6 = r10;	 Catch:{ all -> 0x0185 }
        r1.L$7 = r11;	 Catch:{ all -> 0x0185 }
        r1.L$8 = r12;	 Catch:{ all -> 0x0185 }
        r1.L$9 = r6;	 Catch:{ all -> 0x0185 }
        r1.label = r5;	 Catch:{ all -> 0x0185 }
        r14 = r6.hasNext(r1);	 Catch:{ all -> 0x0185 }
        if (r14 != r13) goto L_0x00db;
    L_0x00da:
        return r13;
    L_0x00db:
        r16 = r13;
        r13 = r2;
        r2 = r16;
        r17 = r12;
        r12 = r3;
        r3 = r6;
        r6 = r17;
        r18 = r11;
        r11 = r7;
        r7 = r18;
        r19 = r10;
        r10 = r8;
        r8 = r19;
    L_0x00f0:
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x009e }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x009e }
        if (r14 == 0) goto L_0x0178;	 Catch:{ all -> 0x009e }
    L_0x00f8:
        r14 = r3.next();	 Catch:{ all -> 0x009e }
        r15 = new kotlin.collections.IndexedValue;	 Catch:{ all -> 0x009e }
        r5 = r10.element;	 Catch:{ all -> 0x009e }
        r4 = r5 + 1;	 Catch:{ all -> 0x009e }
        r10.element = r4;	 Catch:{ all -> 0x009e }
        r15.<init>(r5, r14);	 Catch:{ all -> 0x009e }
        r4 = r15.component1();	 Catch:{ all -> 0x009e }
        r5 = r15.component2();	 Catch:{ all -> 0x009e }
        r20 = r2;	 Catch:{ all -> 0x009e }
        r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4);	 Catch:{ all -> 0x009e }
        r2 = r12.invoke(r2, r5);	 Catch:{ all -> 0x009e }
        if (r2 == 0) goto L_0x0160;	 Catch:{ all -> 0x009e }
    L_0x011b:
        r1.L$0 = r0;	 Catch:{ all -> 0x009e }
        r1.L$1 = r13;	 Catch:{ all -> 0x009e }
        r1.L$2 = r12;	 Catch:{ all -> 0x009e }
        r1.L$3 = r11;	 Catch:{ all -> 0x009e }
        r1.L$4 = r10;	 Catch:{ all -> 0x009e }
        r1.L$5 = r9;	 Catch:{ all -> 0x009e }
        r1.L$6 = r8;	 Catch:{ all -> 0x009e }
        r1.L$7 = r7;	 Catch:{ all -> 0x009e }
        r1.L$8 = r6;	 Catch:{ all -> 0x009e }
        r1.L$9 = r3;	 Catch:{ all -> 0x009e }
        r1.L$10 = r14;	 Catch:{ all -> 0x009e }
        r1.L$11 = r14;	 Catch:{ all -> 0x009e }
        r1.L$12 = r15;	 Catch:{ all -> 0x009e }
        r1.I$0 = r4;	 Catch:{ all -> 0x009e }
        r1.L$13 = r5;	 Catch:{ all -> 0x009e }
        r1.L$14 = r2;	 Catch:{ all -> 0x009e }
        r4 = 2;	 Catch:{ all -> 0x009e }
        r1.label = r4;	 Catch:{ all -> 0x009e }
        r2 = r13.send(r2, r1);	 Catch:{ all -> 0x009e }
        r5 = r20;	 Catch:{ all -> 0x009e }
        if (r2 != r5) goto L_0x0147;	 Catch:{ all -> 0x009e }
    L_0x0146:
        return r5;	 Catch:{ all -> 0x009e }
    L_0x0147:
        r14 = r0;	 Catch:{ all -> 0x009e }
        r2 = r5;	 Catch:{ all -> 0x009e }
    L_0x0149:
        r0 = r14;	 Catch:{ all -> 0x009e }
        r16 = r13;	 Catch:{ all -> 0x009e }
        r13 = r2;	 Catch:{ all -> 0x009e }
        r2 = r16;	 Catch:{ all -> 0x009e }
        r17 = r6;	 Catch:{ all -> 0x009e }
        r6 = r3;	 Catch:{ all -> 0x009e }
        r3 = r12;	 Catch:{ all -> 0x009e }
        r12 = r17;	 Catch:{ all -> 0x009e }
        r18 = r11;	 Catch:{ all -> 0x009e }
        r11 = r7;	 Catch:{ all -> 0x009e }
        r7 = r18;	 Catch:{ all -> 0x009e }
        r19 = r10;	 Catch:{ all -> 0x009e }
        r10 = r8;	 Catch:{ all -> 0x009e }
        r8 = r19;	 Catch:{ all -> 0x009e }
        goto L_0x0175;	 Catch:{ all -> 0x009e }
    L_0x0160:
        r5 = r20;	 Catch:{ all -> 0x009e }
        r4 = 2;	 Catch:{ all -> 0x009e }
        r2 = r13;	 Catch:{ all -> 0x009e }
        r13 = r5;	 Catch:{ all -> 0x009e }
        r16 = r6;	 Catch:{ all -> 0x009e }
        r6 = r3;	 Catch:{ all -> 0x009e }
        r3 = r12;	 Catch:{ all -> 0x009e }
        r12 = r16;	 Catch:{ all -> 0x009e }
        r17 = r11;	 Catch:{ all -> 0x009e }
        r11 = r7;	 Catch:{ all -> 0x009e }
        r7 = r17;	 Catch:{ all -> 0x009e }
        r18 = r10;	 Catch:{ all -> 0x009e }
        r10 = r8;	 Catch:{ all -> 0x009e }
        r8 = r18;	 Catch:{ all -> 0x009e }
    L_0x0175:
        r5 = 1;	 Catch:{ all -> 0x009e }
        goto L_0x00be;	 Catch:{ all -> 0x009e }
    L_0x0178:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x009e }
        r1 = 1;
        kotlin.jvm.internal.InlineMarker.finallyStart(r1);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r1);
        return r13;
    L_0x0185:
        r0 = move-exception;
        r1 = r0;
        r8 = r10;
        goto L_0x018d;
    L_0x0189:
        r0 = move-exception;
        r8 = r20;
    L_0x018c:
        r1 = r0;
    L_0x018d:
        throw r1;	 Catch:{ all -> 0x018e }
    L_0x018e:
        r0 = move-exception;
        r2 = r0;
        r3 = 1;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x019c;
    L_0x019b:
        throw r2;
    L_0x019c:
        goto L_0x019b;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapIndexedNotNullTo(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, R, C extends java.util.Collection<? super R>> java.lang.Object mapIndexedTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r12, @org.jetbrains.annotations.NotNull C r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super E, ? extends R> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r15) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r15 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapIndexedTo$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r15;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapIndexedTo$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapIndexedTo$1;
        r0.<init>(r15);
    L_0x0018:
        r15 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x005f;
    L_0x0023:
        if (r2 != r3) goto L_0x0057;
    L_0x0025:
        r12 = r0.L$8;
        r12 = (kotlinx.coroutines.channels.ChannelIterator) r12;
        r13 = r0.L$7;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        r14 = r0.L$6;
        r14 = (java.lang.Throwable) r14;
        r2 = r0.L$5;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r4 = r0.L$4;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$3;
        r5 = (kotlin.jvm.internal.Ref.IntRef) r5;
        r6 = r0.L$2;
        r6 = (kotlin.jvm.functions.Function2) r6;
        r7 = r0.L$1;
        r7 = (java.util.Collection) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r15);	 Catch:{ all -> 0x0054 }
        r11 = r7;
        r7 = r13;
        r13 = r8;
        r8 = r1;
        r1 = r4;
        r4 = r14;
        r14 = r11;
        goto L_0x0099;
    L_0x0054:
        r12 = move-exception;
        goto L_0x00c9;
    L_0x0057:
        r12 = new java.lang.IllegalStateException;
        r13 = "call to 'resume' before 'invoke' with coroutine";
        r12.<init>(r13);
        throw r12;
    L_0x005f:
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = new kotlin.jvm.internal.Ref$IntRef;
        r15.<init>();
        r2 = 0;
        r15.element = r2;
        r2 = 0;
        r4 = r12.iterator();	 Catch:{ all -> 0x00c6 }
        r6 = r12;
        r5 = r15;
        r7 = r1;
        r1 = r6;
        r15 = r14;
        r12 = r4;
        r14 = r13;
        r4 = r2;
        r13 = r1;
        r2 = r13;
    L_0x0079:
        r0.L$0 = r13;	 Catch:{ all -> 0x0054 }
        r0.L$1 = r14;	 Catch:{ all -> 0x0054 }
        r0.L$2 = r15;	 Catch:{ all -> 0x0054 }
        r0.L$3 = r5;	 Catch:{ all -> 0x0054 }
        r0.L$4 = r1;	 Catch:{ all -> 0x0054 }
        r0.L$5 = r2;	 Catch:{ all -> 0x0054 }
        r0.L$6 = r4;	 Catch:{ all -> 0x0054 }
        r0.L$7 = r6;	 Catch:{ all -> 0x0054 }
        r0.L$8 = r12;	 Catch:{ all -> 0x0054 }
        r0.label = r3;	 Catch:{ all -> 0x0054 }
        r8 = r12.hasNext(r0);	 Catch:{ all -> 0x0054 }
        if (r8 != r7) goto L_0x0094;	 Catch:{ all -> 0x0054 }
    L_0x0093:
        return r7;	 Catch:{ all -> 0x0054 }
    L_0x0094:
        r11 = r6;	 Catch:{ all -> 0x0054 }
        r6 = r15;	 Catch:{ all -> 0x0054 }
        r15 = r8;	 Catch:{ all -> 0x0054 }
        r8 = r7;	 Catch:{ all -> 0x0054 }
        r7 = r11;	 Catch:{ all -> 0x0054 }
    L_0x0099:
        r15 = (java.lang.Boolean) r15;	 Catch:{ all -> 0x0054 }
        r15 = r15.booleanValue();	 Catch:{ all -> 0x0054 }
        if (r15 == 0) goto L_0x00ba;	 Catch:{ all -> 0x0054 }
    L_0x00a1:
        r15 = r12.next();	 Catch:{ all -> 0x0054 }
        r9 = r5.element;	 Catch:{ all -> 0x0054 }
        r10 = r9 + 1;	 Catch:{ all -> 0x0054 }
        r5.element = r10;	 Catch:{ all -> 0x0054 }
        r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r9);	 Catch:{ all -> 0x0054 }
        r15 = r6.invoke(r9, r15);	 Catch:{ all -> 0x0054 }
        r14.add(r15);	 Catch:{ all -> 0x0054 }
        r15 = r6;	 Catch:{ all -> 0x0054 }
        r6 = r7;	 Catch:{ all -> 0x0054 }
        r7 = r8;	 Catch:{ all -> 0x0054 }
        goto L_0x0079;	 Catch:{ all -> 0x0054 }
    L_0x00ba:
        r12 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0054 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        return r14;
    L_0x00c6:
        r13 = move-exception;
        r2 = r12;
        r12 = r13;
    L_0x00c9:
        throw r12;	 Catch:{ all -> 0x00ca }
    L_0x00ca:
        r13 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r12);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00d6;
    L_0x00d5:
        throw r13;
    L_0x00d6:
        goto L_0x00d5;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapIndexedTo(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, R, C extends kotlinx.coroutines.channels.SendChannel<? super R>> java.lang.Object mapIndexedTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r18, @org.jetbrains.annotations.NotNull C r19, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super E, ? extends R> r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r21) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r21;
        r1 = r0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapIndexedTo$3;
        if (r1 == 0) goto L_0x0015;
    L_0x0006:
        r1 = r0;
        r1 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapIndexedTo$3) r1;
        r2 = r1.label;
        r3 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r4 = r2 & r3;
        if (r4 == 0) goto L_0x0015;
    L_0x0011:
        r2 = r2 - r3;
        r1.label = r2;
        goto L_0x001a;
    L_0x0015:
        r1 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapIndexedTo$3;
        r1.<init>(r0);
    L_0x001a:
        r0 = r1.result;
        r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r3 = r1.label;
        r4 = 2;
        r5 = 1;
        if (r3 == 0) goto L_0x009c;
    L_0x0026:
        if (r3 == r5) goto L_0x006a;
    L_0x0028:
        if (r3 != r4) goto L_0x0062;
    L_0x002a:
        r3 = r1.L$10;
        r3 = r1.L$9;
        r3 = r1.L$8;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r6 = r1.L$7;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r1.L$6;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$5;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$4;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r10 = r1.L$3;
        r10 = (kotlin.jvm.internal.Ref.IntRef) r10;
        r11 = r1.L$2;
        r11 = (kotlin.jvm.functions.Function2) r11;
        r12 = r1.L$1;
        r12 = (kotlinx.coroutines.channels.SendChannel) r12;
        r13 = r1.L$0;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x0097 }
        r0 = r10;
        r16 = r8;
        r8 = r2;
        r2 = r16;
        r17 = r6;
        r6 = r3;
        r3 = r7;
        r7 = r17;
        goto L_0x00b6;
    L_0x0062:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x006a:
        r3 = r1.L$8;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r6 = r1.L$7;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r1.L$6;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$5;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$4;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r10 = r1.L$3;
        r10 = (kotlin.jvm.internal.Ref.IntRef) r10;
        r11 = r1.L$2;
        r11 = (kotlin.jvm.functions.Function2) r11;
        r12 = r1.L$1;
        r12 = (kotlinx.coroutines.channels.SendChannel) r12;
        r13 = r1.L$0;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x0097 }
        r16 = r8;
        r8 = r2;
        r2 = r16;
        goto L_0x00dc;
    L_0x0097:
        r0 = move-exception;
        r1 = r0;
        r2 = r8;
        goto L_0x012f;
    L_0x009c:
        kotlin.ResultKt.throwOnFailure(r0);
        r0 = new kotlin.jvm.internal.Ref$IntRef;
        r0.<init>();
        r3 = 0;
        r0.element = r3;
        r3 = 0;
        r6 = r18.iterator();	 Catch:{ all -> 0x012b }
        r7 = r18;
        r9 = r7;
        r13 = r9;
        r12 = r19;
        r11 = r20;
        r8 = r2;
        r2 = r13;
    L_0x00b6:
        r1.L$0 = r13;	 Catch:{ all -> 0x0129 }
        r1.L$1 = r12;	 Catch:{ all -> 0x0129 }
        r1.L$2 = r11;	 Catch:{ all -> 0x0129 }
        r1.L$3 = r0;	 Catch:{ all -> 0x0129 }
        r1.L$4 = r9;	 Catch:{ all -> 0x0129 }
        r1.L$5 = r2;	 Catch:{ all -> 0x0129 }
        r1.L$6 = r3;	 Catch:{ all -> 0x0129 }
        r1.L$7 = r7;	 Catch:{ all -> 0x0129 }
        r1.L$8 = r6;	 Catch:{ all -> 0x0129 }
        r1.label = r5;	 Catch:{ all -> 0x0129 }
        r10 = r6.hasNext(r1);	 Catch:{ all -> 0x0129 }
        if (r10 != r8) goto L_0x00d1;	 Catch:{ all -> 0x0129 }
    L_0x00d0:
        return r8;	 Catch:{ all -> 0x0129 }
    L_0x00d1:
        r16 = r10;	 Catch:{ all -> 0x0129 }
        r10 = r0;	 Catch:{ all -> 0x0129 }
        r0 = r16;	 Catch:{ all -> 0x0129 }
        r17 = r7;	 Catch:{ all -> 0x0129 }
        r7 = r3;	 Catch:{ all -> 0x0129 }
        r3 = r6;	 Catch:{ all -> 0x0129 }
        r6 = r17;	 Catch:{ all -> 0x0129 }
    L_0x00dc:
        r0 = (java.lang.Boolean) r0;	 Catch:{ all -> 0x0129 }
        r0 = r0.booleanValue();	 Catch:{ all -> 0x0129 }
        if (r0 == 0) goto L_0x011d;	 Catch:{ all -> 0x0129 }
    L_0x00e4:
        r0 = r3.next();	 Catch:{ all -> 0x0129 }
        r14 = r10.element;	 Catch:{ all -> 0x0129 }
        r15 = r14 + 1;	 Catch:{ all -> 0x0129 }
        r10.element = r15;	 Catch:{ all -> 0x0129 }
        r14 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r14);	 Catch:{ all -> 0x0129 }
        r14 = r11.invoke(r14, r0);	 Catch:{ all -> 0x0129 }
        r1.L$0 = r13;	 Catch:{ all -> 0x0129 }
        r1.L$1 = r12;	 Catch:{ all -> 0x0129 }
        r1.L$2 = r11;	 Catch:{ all -> 0x0129 }
        r1.L$3 = r10;	 Catch:{ all -> 0x0129 }
        r1.L$4 = r9;	 Catch:{ all -> 0x0129 }
        r1.L$5 = r2;	 Catch:{ all -> 0x0129 }
        r1.L$6 = r7;	 Catch:{ all -> 0x0129 }
        r1.L$7 = r6;	 Catch:{ all -> 0x0129 }
        r1.L$8 = r3;	 Catch:{ all -> 0x0129 }
        r1.L$9 = r0;	 Catch:{ all -> 0x0129 }
        r1.L$10 = r0;	 Catch:{ all -> 0x0129 }
        r1.label = r4;	 Catch:{ all -> 0x0129 }
        r0 = r12.send(r14, r1);	 Catch:{ all -> 0x0129 }
        if (r0 != r8) goto L_0x0115;	 Catch:{ all -> 0x0129 }
    L_0x0114:
        return r8;	 Catch:{ all -> 0x0129 }
    L_0x0115:
        r0 = r10;	 Catch:{ all -> 0x0129 }
        r16 = r6;	 Catch:{ all -> 0x0129 }
        r6 = r3;	 Catch:{ all -> 0x0129 }
        r3 = r7;	 Catch:{ all -> 0x0129 }
        r7 = r16;	 Catch:{ all -> 0x0129 }
        goto L_0x00b6;	 Catch:{ all -> 0x0129 }
    L_0x011d:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0129 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r5);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r5);
        return r12;
    L_0x0129:
        r0 = move-exception;
        goto L_0x012e;
    L_0x012b:
        r0 = move-exception;
        r2 = r18;
    L_0x012e:
        r1 = r0;
    L_0x012f:
        throw r1;	 Catch:{ all -> 0x0130 }
    L_0x0130:
        r0 = move-exception;
        r3 = r0;
        kotlin.jvm.internal.InlineMarker.finallyStart(r5);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r5);
        goto L_0x013d;
    L_0x013c:
        throw r3;
    L_0x013d:
        goto L_0x013c;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapIndexedTo(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ ReceiveChannel mapNotNull$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.mapNotNull(receiveChannel, coroutineContext, function2);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E, R> ReceiveChannel<R> mapNotNull(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super R>, ? extends Object> function2) {
        return ChannelsKt.filterNotNull(ChannelsKt.map(receiveChannel, coroutineContext, function2));
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, R, C extends java.util.Collection<? super R>> java.lang.Object mapNotNullTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r9, @org.jetbrains.annotations.NotNull C r10, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends R> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r12) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r12 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapNotNullTo$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r12;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapNotNullTo$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapNotNullTo$1;
        r0.<init>(r12);
    L_0x0018:
        r12 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x005b;
    L_0x0023:
        if (r2 != r3) goto L_0x0053;
    L_0x0025:
        r9 = r0.L$7;
        r9 = (kotlinx.coroutines.channels.ChannelIterator) r9;
        r10 = r0.L$6;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r11 = r0.L$5;
        r11 = (java.lang.Throwable) r11;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$2;
        r5 = (kotlin.jvm.functions.Function1) r5;
        r6 = r0.L$1;
        r6 = (java.util.Collection) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x0050 }
        r8 = r6;
        r6 = r10;
        r10 = r7;
        r7 = r1;
        r1 = r4;
        r4 = r11;
        r11 = r8;
        goto L_0x008a;
    L_0x0050:
        r9 = move-exception;
        goto L_0x00b6;
    L_0x0053:
        r9 = new java.lang.IllegalStateException;
        r10 = "call to 'resume' before 'invoke' with coroutine";
        r9.<init>(r10);
        throw r9;
    L_0x005b:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = 0;
        r2 = r9.iterator();	 Catch:{ all -> 0x00b3 }
        r5 = r9;
        r4 = r12;
        r6 = r1;
        r1 = r5;
        r12 = r11;
        r9 = r2;
        r2 = r1;
        r11 = r10;
        r10 = r2;
    L_0x006c:
        r0.L$0 = r10;	 Catch:{ all -> 0x0050 }
        r0.L$1 = r11;	 Catch:{ all -> 0x0050 }
        r0.L$2 = r12;	 Catch:{ all -> 0x0050 }
        r0.L$3 = r1;	 Catch:{ all -> 0x0050 }
        r0.L$4 = r2;	 Catch:{ all -> 0x0050 }
        r0.L$5 = r4;	 Catch:{ all -> 0x0050 }
        r0.L$6 = r5;	 Catch:{ all -> 0x0050 }
        r0.L$7 = r9;	 Catch:{ all -> 0x0050 }
        r0.label = r3;	 Catch:{ all -> 0x0050 }
        r7 = r9.hasNext(r0);	 Catch:{ all -> 0x0050 }
        if (r7 != r6) goto L_0x0085;	 Catch:{ all -> 0x0050 }
    L_0x0084:
        return r6;	 Catch:{ all -> 0x0050 }
    L_0x0085:
        r8 = r5;	 Catch:{ all -> 0x0050 }
        r5 = r12;	 Catch:{ all -> 0x0050 }
        r12 = r7;	 Catch:{ all -> 0x0050 }
        r7 = r6;	 Catch:{ all -> 0x0050 }
        r6 = r8;	 Catch:{ all -> 0x0050 }
    L_0x008a:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x0050 }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x0050 }
        if (r12 == 0) goto L_0x00a7;	 Catch:{ all -> 0x0050 }
    L_0x0092:
        r12 = r9.next();	 Catch:{ all -> 0x0050 }
        r12 = r5.invoke(r12);	 Catch:{ all -> 0x0050 }
        if (r12 == 0) goto L_0x00a3;	 Catch:{ all -> 0x0050 }
    L_0x009c:
        r12 = r11.add(r12);	 Catch:{ all -> 0x0050 }
        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r12);	 Catch:{ all -> 0x0050 }
    L_0x00a3:
        r12 = r5;	 Catch:{ all -> 0x0050 }
        r5 = r6;	 Catch:{ all -> 0x0050 }
        r6 = r7;	 Catch:{ all -> 0x0050 }
        goto L_0x006c;	 Catch:{ all -> 0x0050 }
    L_0x00a7:
        r9 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0050 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        return r11;
    L_0x00b3:
        r10 = move-exception;
        r2 = r9;
        r9 = r10;
    L_0x00b6:
        throw r9;	 Catch:{ all -> 0x00b7 }
    L_0x00b7:
        r10 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r9);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00c3;
    L_0x00c2:
        throw r10;
    L_0x00c3:
        goto L_0x00c2;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapNotNullTo(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, R, C extends kotlinx.coroutines.channels.SendChannel<? super R>> java.lang.Object mapNotNullTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r11, @org.jetbrains.annotations.NotNull C r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends R> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r14) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r14 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapNotNullTo$3;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r14;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapNotNullTo$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapNotNullTo$3;
        r0.<init>(r14);
    L_0x0018:
        r14 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 2;
        r4 = 1;
        if (r2 == 0) goto L_0x0089;
    L_0x0024:
        if (r2 == r4) goto L_0x005e;
    L_0x0026:
        if (r2 != r3) goto L_0x0056;
    L_0x0028:
        r11 = r0.L$10;
        r11 = r0.L$9;
        r11 = r0.L$8;
        r11 = r0.L$7;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r0.L$6;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r13 = r0.L$5;
        r13 = (java.lang.Throwable) r13;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$2;
        r6 = (kotlin.jvm.functions.Function1) r6;
        r7 = r0.L$1;
        r7 = (kotlinx.coroutines.channels.SendChannel) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r14);	 Catch:{ all -> 0x0085 }
        r10 = r2;
        r2 = r1;
        r1 = r10;
        goto L_0x00ea;
    L_0x0056:
        r11 = new java.lang.IllegalStateException;
        r12 = "call to 'resume' before 'invoke' with coroutine";
        r11.<init>(r12);
        throw r11;
    L_0x005e:
        r11 = r0.L$7;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r0.L$6;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r13 = r0.L$5;
        r13 = (java.lang.Throwable) r13;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$2;
        r6 = (kotlin.jvm.functions.Function1) r6;
        r7 = r0.L$1;
        r7 = (kotlinx.coroutines.channels.SendChannel) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r14);	 Catch:{ all -> 0x0085 }
        r10 = r2;
        r2 = r1;
        r1 = r10;
        goto L_0x00b9;
    L_0x0085:
        r11 = move-exception;
        r1 = r2;
        goto L_0x0104;
    L_0x0089:
        kotlin.ResultKt.throwOnFailure(r14);
        r14 = 0;
        r2 = r11.iterator();	 Catch:{ all -> 0x0101 }
        r6 = r11;
        r5 = r14;
        r7 = r1;
        r14 = r6;
        r1 = r14;
    L_0x0096:
        r0.L$0 = r11;	 Catch:{ all -> 0x00ff }
        r0.L$1 = r12;	 Catch:{ all -> 0x00ff }
        r0.L$2 = r13;	 Catch:{ all -> 0x00ff }
        r0.L$3 = r14;	 Catch:{ all -> 0x00ff }
        r0.L$4 = r1;	 Catch:{ all -> 0x00ff }
        r0.L$5 = r5;	 Catch:{ all -> 0x00ff }
        r0.L$6 = r6;	 Catch:{ all -> 0x00ff }
        r0.L$7 = r2;	 Catch:{ all -> 0x00ff }
        r0.label = r4;	 Catch:{ all -> 0x00ff }
        r8 = r2.hasNext(r0);	 Catch:{ all -> 0x00ff }
        if (r8 != r7) goto L_0x00af;	 Catch:{ all -> 0x00ff }
    L_0x00ae:
        return r7;	 Catch:{ all -> 0x00ff }
    L_0x00af:
        r10 = r8;	 Catch:{ all -> 0x00ff }
        r8 = r11;	 Catch:{ all -> 0x00ff }
        r11 = r2;	 Catch:{ all -> 0x00ff }
        r2 = r7;	 Catch:{ all -> 0x00ff }
        r7 = r12;	 Catch:{ all -> 0x00ff }
        r12 = r6;	 Catch:{ all -> 0x00ff }
        r6 = r13;	 Catch:{ all -> 0x00ff }
        r13 = r5;	 Catch:{ all -> 0x00ff }
        r5 = r14;	 Catch:{ all -> 0x00ff }
        r14 = r10;	 Catch:{ all -> 0x00ff }
    L_0x00b9:
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x00ff }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x00ff }
        if (r14 == 0) goto L_0x00f3;	 Catch:{ all -> 0x00ff }
    L_0x00c1:
        r14 = r11.next();	 Catch:{ all -> 0x00ff }
        r9 = r6.invoke(r14);	 Catch:{ all -> 0x00ff }
        if (r9 == 0) goto L_0x00ea;	 Catch:{ all -> 0x00ff }
    L_0x00cb:
        r0.L$0 = r8;	 Catch:{ all -> 0x00ff }
        r0.L$1 = r7;	 Catch:{ all -> 0x00ff }
        r0.L$2 = r6;	 Catch:{ all -> 0x00ff }
        r0.L$3 = r5;	 Catch:{ all -> 0x00ff }
        r0.L$4 = r1;	 Catch:{ all -> 0x00ff }
        r0.L$5 = r13;	 Catch:{ all -> 0x00ff }
        r0.L$6 = r12;	 Catch:{ all -> 0x00ff }
        r0.L$7 = r11;	 Catch:{ all -> 0x00ff }
        r0.L$8 = r14;	 Catch:{ all -> 0x00ff }
        r0.L$9 = r14;	 Catch:{ all -> 0x00ff }
        r0.L$10 = r9;	 Catch:{ all -> 0x00ff }
        r0.label = r3;	 Catch:{ all -> 0x00ff }
        r14 = r7.send(r9, r0);	 Catch:{ all -> 0x00ff }
        if (r14 != r2) goto L_0x00ea;	 Catch:{ all -> 0x00ff }
    L_0x00e9:
        return r2;	 Catch:{ all -> 0x00ff }
    L_0x00ea:
        r14 = r5;	 Catch:{ all -> 0x00ff }
        r5 = r13;	 Catch:{ all -> 0x00ff }
        r13 = r6;	 Catch:{ all -> 0x00ff }
        r6 = r12;	 Catch:{ all -> 0x00ff }
        r12 = r7;	 Catch:{ all -> 0x00ff }
        r7 = r2;	 Catch:{ all -> 0x00ff }
        r2 = r11;	 Catch:{ all -> 0x00ff }
        r11 = r8;	 Catch:{ all -> 0x00ff }
        goto L_0x0096;	 Catch:{ all -> 0x00ff }
    L_0x00f3:
        r11 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00ff }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r1, r13);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        return r7;
    L_0x00ff:
        r11 = move-exception;
        goto L_0x0104;
    L_0x0101:
        r12 = move-exception;
        r1 = r11;
        r11 = r12;
    L_0x0104:
        throw r11;	 Catch:{ all -> 0x0105 }
    L_0x0105:
        r12 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r1, r11);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x0111;
    L_0x0110:
        throw r12;
    L_0x0111:
        goto L_0x0110;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapNotNullTo(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, R, C extends java.util.Collection<? super R>> java.lang.Object mapTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r9, @org.jetbrains.annotations.NotNull C r10, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends R> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r12) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r12 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapTo$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r12;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapTo$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapTo$1;
        r0.<init>(r12);
    L_0x0018:
        r12 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x005b;
    L_0x0023:
        if (r2 != r3) goto L_0x0053;
    L_0x0025:
        r9 = r0.L$7;
        r9 = (kotlinx.coroutines.channels.ChannelIterator) r9;
        r10 = r0.L$6;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r11 = r0.L$5;
        r11 = (java.lang.Throwable) r11;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$2;
        r5 = (kotlin.jvm.functions.Function1) r5;
        r6 = r0.L$1;
        r6 = (java.util.Collection) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x0050 }
        r8 = r6;
        r6 = r10;
        r10 = r7;
        r7 = r1;
        r1 = r4;
        r4 = r11;
        r11 = r8;
        goto L_0x008a;
    L_0x0050:
        r9 = move-exception;
        goto L_0x00b0;
    L_0x0053:
        r9 = new java.lang.IllegalStateException;
        r10 = "call to 'resume' before 'invoke' with coroutine";
        r9.<init>(r10);
        throw r9;
    L_0x005b:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = 0;
        r2 = r9.iterator();	 Catch:{ all -> 0x00ad }
        r5 = r9;
        r4 = r12;
        r6 = r1;
        r1 = r5;
        r12 = r11;
        r9 = r2;
        r2 = r1;
        r11 = r10;
        r10 = r2;
    L_0x006c:
        r0.L$0 = r10;	 Catch:{ all -> 0x0050 }
        r0.L$1 = r11;	 Catch:{ all -> 0x0050 }
        r0.L$2 = r12;	 Catch:{ all -> 0x0050 }
        r0.L$3 = r1;	 Catch:{ all -> 0x0050 }
        r0.L$4 = r2;	 Catch:{ all -> 0x0050 }
        r0.L$5 = r4;	 Catch:{ all -> 0x0050 }
        r0.L$6 = r5;	 Catch:{ all -> 0x0050 }
        r0.L$7 = r9;	 Catch:{ all -> 0x0050 }
        r0.label = r3;	 Catch:{ all -> 0x0050 }
        r7 = r9.hasNext(r0);	 Catch:{ all -> 0x0050 }
        if (r7 != r6) goto L_0x0085;	 Catch:{ all -> 0x0050 }
    L_0x0084:
        return r6;	 Catch:{ all -> 0x0050 }
    L_0x0085:
        r8 = r5;	 Catch:{ all -> 0x0050 }
        r5 = r12;	 Catch:{ all -> 0x0050 }
        r12 = r7;	 Catch:{ all -> 0x0050 }
        r7 = r6;	 Catch:{ all -> 0x0050 }
        r6 = r8;	 Catch:{ all -> 0x0050 }
    L_0x008a:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x0050 }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x0050 }
        if (r12 == 0) goto L_0x00a1;	 Catch:{ all -> 0x0050 }
    L_0x0092:
        r12 = r9.next();	 Catch:{ all -> 0x0050 }
        r12 = r5.invoke(r12);	 Catch:{ all -> 0x0050 }
        r11.add(r12);	 Catch:{ all -> 0x0050 }
        r12 = r5;	 Catch:{ all -> 0x0050 }
        r5 = r6;	 Catch:{ all -> 0x0050 }
        r6 = r7;	 Catch:{ all -> 0x0050 }
        goto L_0x006c;	 Catch:{ all -> 0x0050 }
    L_0x00a1:
        r9 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0050 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        return r11;
    L_0x00ad:
        r10 = move-exception;
        r2 = r9;
        r9 = r10;
    L_0x00b0:
        throw r9;	 Catch:{ all -> 0x00b1 }
    L_0x00b1:
        r10 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r9);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00bd;
    L_0x00bc:
        throw r10;
    L_0x00bd:
        goto L_0x00bc;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapTo(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, R, C extends kotlinx.coroutines.channels.SendChannel<? super R>> java.lang.Object mapTo(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r11, @org.jetbrains.annotations.NotNull C r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends R> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r14) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r14 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapTo$3;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r14;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapTo$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapTo$3;
        r0.<init>(r14);
    L_0x0018:
        r14 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 2;
        r4 = 1;
        if (r2 == 0) goto L_0x0085;
    L_0x0024:
        if (r2 == r4) goto L_0x005c;
    L_0x0026:
        if (r2 != r3) goto L_0x0054;
    L_0x0028:
        r11 = r0.L$9;
        r11 = r0.L$8;
        r11 = r0.L$7;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r0.L$6;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r13 = r0.L$5;
        r13 = (java.lang.Throwable) r13;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$2;
        r6 = (kotlin.jvm.functions.Function1) r6;
        r7 = r0.L$1;
        r7 = (kotlinx.coroutines.channels.SendChannel) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r14);	 Catch:{ all -> 0x0083 }
        r14 = r13;
    L_0x0050:
        r10 = r2;
        r2 = r11;
        r11 = r10;
        goto L_0x0092;
    L_0x0054:
        r11 = new java.lang.IllegalStateException;
        r12 = "call to 'resume' before 'invoke' with coroutine";
        r11.<init>(r12);
        throw r11;
    L_0x005c:
        r11 = r0.L$7;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r0.L$6;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r13 = r0.L$5;
        r13 = (java.lang.Throwable) r13;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$2;
        r6 = (kotlin.jvm.functions.Function1) r6;
        r7 = r0.L$1;
        r7 = (kotlinx.coroutines.channels.SendChannel) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r14);	 Catch:{ all -> 0x0083 }
        r10 = r14;
        r14 = r13;
        r13 = r10;
        goto L_0x00ae;
    L_0x0083:
        r11 = move-exception;
        goto L_0x00ea;
    L_0x0085:
        kotlin.ResultKt.throwOnFailure(r14);
        r14 = 0;
        r2 = r11.iterator();	 Catch:{ all -> 0x00e7 }
        r5 = r11;	 Catch:{ all -> 0x00e7 }
        r8 = r5;	 Catch:{ all -> 0x00e7 }
        r7 = r12;	 Catch:{ all -> 0x00e7 }
        r6 = r13;	 Catch:{ all -> 0x00e7 }
        r12 = r8;	 Catch:{ all -> 0x00e7 }
    L_0x0092:
        r0.L$0 = r8;	 Catch:{ all -> 0x00e7 }
        r0.L$1 = r7;	 Catch:{ all -> 0x00e7 }
        r0.L$2 = r6;	 Catch:{ all -> 0x00e7 }
        r0.L$3 = r5;	 Catch:{ all -> 0x00e7 }
        r0.L$4 = r11;	 Catch:{ all -> 0x00e7 }
        r0.L$5 = r14;	 Catch:{ all -> 0x00e7 }
        r0.L$6 = r12;	 Catch:{ all -> 0x00e7 }
        r0.L$7 = r2;	 Catch:{ all -> 0x00e7 }
        r0.label = r4;	 Catch:{ all -> 0x00e7 }
        r13 = r2.hasNext(r0);	 Catch:{ all -> 0x00e7 }
        if (r13 != r1) goto L_0x00ab;
    L_0x00aa:
        return r1;
    L_0x00ab:
        r10 = r2;
        r2 = r11;
        r11 = r10;
    L_0x00ae:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x0083 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x0083 }
        if (r13 == 0) goto L_0x00db;	 Catch:{ all -> 0x0083 }
    L_0x00b6:
        r13 = r11.next();	 Catch:{ all -> 0x0083 }
        r9 = r6.invoke(r13);	 Catch:{ all -> 0x0083 }
        r0.L$0 = r8;	 Catch:{ all -> 0x0083 }
        r0.L$1 = r7;	 Catch:{ all -> 0x0083 }
        r0.L$2 = r6;	 Catch:{ all -> 0x0083 }
        r0.L$3 = r5;	 Catch:{ all -> 0x0083 }
        r0.L$4 = r2;	 Catch:{ all -> 0x0083 }
        r0.L$5 = r14;	 Catch:{ all -> 0x0083 }
        r0.L$6 = r12;	 Catch:{ all -> 0x0083 }
        r0.L$7 = r11;	 Catch:{ all -> 0x0083 }
        r0.L$8 = r13;	 Catch:{ all -> 0x0083 }
        r0.L$9 = r13;	 Catch:{ all -> 0x0083 }
        r0.label = r3;	 Catch:{ all -> 0x0083 }
        r13 = r7.send(r9, r0);	 Catch:{ all -> 0x0083 }
        if (r13 != r1) goto L_0x0050;	 Catch:{ all -> 0x0083 }
    L_0x00da:
        return r1;	 Catch:{ all -> 0x0083 }
    L_0x00db:
        r11 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0083 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r14);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        return r7;
    L_0x00e7:
        r12 = move-exception;
        r2 = r11;
        r11 = r12;
    L_0x00ea:
        throw r11;	 Catch:{ all -> 0x00eb }
    L_0x00eb:
        r12 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r11);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x00f7;
    L_0x00f6:
        throw r12;
    L_0x00f7:
        goto L_0x00f6;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapTo(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ ReceiveChannel withIndex$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.withIndex(receiveChannel, coroutineContext);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E> ReceiveChannel<IndexedValue<E>> withIndex(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$withIndex$1(receiveChannel, null), 6, null);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E> ReceiveChannel<E> distinct(@NotNull ReceiveChannel<? extends E> receiveChannel) {
        return distinctBy$default(receiveChannel, null, new ChannelsKt__Channels_commonKt$distinct$1(null), 1, null);
    }

    public static /* synthetic */ ReceiveChannel distinctBy$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.distinctBy(receiveChannel, coroutineContext, function2);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E, K> ReceiveChannel<E> distinctBy(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super K>, ? extends Object> function2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$distinctBy$1(receiveChannel, function2, null), 6, null);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    public static final <E> Object toMutableSet(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super Set<E>> continuation) {
        return ChannelsKt.toCollection(receiveChannel, new LinkedHashSet(), continuation);
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object all(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r10, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r12 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$all$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r12;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$all$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$all$1;
        r0.<init>(r12);
    L_0x0018:
        r12 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0059;
    L_0x0023:
        if (r2 != r3) goto L_0x0051;
    L_0x0025:
        r10 = r0.L$6;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.L$5;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r2 = r0.L$4;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$2;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$1;
        r6 = (kotlin.jvm.functions.Function1) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x004d }
        r8 = r5;
        r5 = r11;
        r11 = r7;
        r7 = r1;
        r1 = r8;
        r9 = r4;
        r4 = r2;
        r2 = r9;
        goto L_0x0084;
    L_0x004d:
        r10 = move-exception;
        r2 = r4;
        goto L_0x00c4;
    L_0x0051:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x0059:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = 0;
        r2 = r10.iterator();	 Catch:{ all -> 0x00c1 }
        r5 = r10;
        r4 = r12;
        r6 = r1;
        r1 = r5;
        r12 = r11;
        r10 = r2;
        r11 = r1;
        r2 = r11;
    L_0x0069:
        r0.L$0 = r11;	 Catch:{ all -> 0x00bf }
        r0.L$1 = r12;	 Catch:{ all -> 0x00bf }
        r0.L$2 = r1;	 Catch:{ all -> 0x00bf }
        r0.L$3 = r2;	 Catch:{ all -> 0x00bf }
        r0.L$4 = r4;	 Catch:{ all -> 0x00bf }
        r0.L$5 = r5;	 Catch:{ all -> 0x00bf }
        r0.L$6 = r10;	 Catch:{ all -> 0x00bf }
        r0.label = r3;	 Catch:{ all -> 0x00bf }
        r7 = r10.hasNext(r0);	 Catch:{ all -> 0x00bf }
        if (r7 != r6) goto L_0x0080;	 Catch:{ all -> 0x00bf }
    L_0x007f:
        return r6;	 Catch:{ all -> 0x00bf }
    L_0x0080:
        r8 = r6;	 Catch:{ all -> 0x00bf }
        r6 = r12;	 Catch:{ all -> 0x00bf }
        r12 = r7;	 Catch:{ all -> 0x00bf }
        r7 = r8;	 Catch:{ all -> 0x00bf }
    L_0x0084:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x00bf }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x00bf }
        if (r12 == 0) goto L_0x00af;	 Catch:{ all -> 0x00bf }
    L_0x008c:
        r12 = r10.next();	 Catch:{ all -> 0x00bf }
        r12 = r6.invoke(r12);	 Catch:{ all -> 0x00bf }
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x00bf }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x00bf }
        if (r12 != 0) goto L_0x00ac;	 Catch:{ all -> 0x00bf }
    L_0x009c:
        r10 = 0;	 Catch:{ all -> 0x00bf }
        r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r10);	 Catch:{ all -> 0x00bf }
        r11 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r11);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r11);
        return r10;
    L_0x00ac:
        r12 = r6;
        r6 = r7;
        goto L_0x0069;
    L_0x00af:
        r10 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00bf }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3);
        return r10;
    L_0x00bf:
        r10 = move-exception;
        goto L_0x00c4;
    L_0x00c1:
        r11 = move-exception;
        r2 = r10;
        r10 = r11;
    L_0x00c4:
        throw r10;	 Catch:{ all -> 0x00c5 }
    L_0x00c5:
        r11 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r10);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00d1;
    L_0x00d0:
        throw r11;
    L_0x00d1:
        goto L_0x00d0;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.all(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    public static final <E> Object any(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super Boolean> continuation) {
        Continuation continuation2;
        Continuation<? super Boolean> coroutine_suspended;
        int i;
        Continuation<? super Boolean> hasNext;
        Throwable th;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel2;
        if (continuation instanceof ChannelsKt__Channels_commonKt$any$1) {
            continuation2 = (ChannelsKt__Channels_commonKt$any$1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    try {
                        ChannelIterator it = receiveChannel.iterator();
                        continuation2.L$0 = receiveChannel;
                        continuation2.L$1 = receiveChannel;
                        continuation2.L$2 = null;
                        continuation2.L$3 = receiveChannel;
                        continuation2.label = 1;
                        hasNext = it.hasNext(continuation2);
                        if (hasNext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Continuation<? super Boolean> continuation3 = hasNext;
                        th = null;
                        continuation = continuation3;
                    } catch (Throwable th3) {
                        continuation = th3;
                        throw continuation;
                    }
                } else if (i != 1) {
                    receiveChannel = continuation2.L$3;
                    th2 = (Throwable) continuation2.L$2;
                    receiveChannel2 = (ReceiveChannel) continuation2.L$1;
                    ReceiveChannel receiveChannel3 = (ReceiveChannel) continuation2.L$0;
                    try {
                        ResultKt.throwOnFailure(continuation);
                        th = th2;
                        receiveChannel = receiveChannel2;
                    } catch (ReceiveChannel<? extends E> receiveChannel4) {
                        continuation = receiveChannel4;
                        receiveChannel4 = receiveChannel2;
                        try {
                            throw continuation;
                        } catch (Throwable th4) {
                            ChannelsKt.cancelConsumed(receiveChannel4, continuation);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ChannelsKt.cancelConsumed(receiveChannel4, th);
                return continuation;
            }
        }
        continuation2 = new ChannelsKt__Channels_commonKt$any$1(continuation);
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            ChannelIterator it2 = receiveChannel4.iterator();
            continuation2.L$0 = receiveChannel4;
            continuation2.L$1 = receiveChannel4;
            continuation2.L$2 = null;
            continuation2.L$3 = receiveChannel4;
            continuation2.label = 1;
            hasNext = it2.hasNext(continuation2);
            if (hasNext == coroutine_suspended) {
                return coroutine_suspended;
            }
            Continuation<? super Boolean> continuation32 = hasNext;
            th = null;
            continuation = continuation32;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            receiveChannel4 = continuation2.L$3;
            th2 = (Throwable) continuation2.L$2;
            receiveChannel2 = (ReceiveChannel) continuation2.L$1;
            ReceiveChannel receiveChannel32 = (ReceiveChannel) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
            th = th2;
            receiveChannel4 = receiveChannel2;
        }
        ChannelsKt.cancelConsumed(receiveChannel4, th);
        return continuation;
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object any(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r10, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r12 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$any$3;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r12;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$any$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$any$3;
        r0.<init>(r12);
    L_0x0018:
        r12 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0059;
    L_0x0023:
        if (r2 != r3) goto L_0x0051;
    L_0x0025:
        r10 = r0.L$6;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.L$5;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r2 = r0.L$4;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$2;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$1;
        r6 = (kotlin.jvm.functions.Function1) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x004d }
        r8 = r5;
        r5 = r11;
        r11 = r7;
        r7 = r1;
        r1 = r8;
        r9 = r4;
        r4 = r2;
        r2 = r9;
        goto L_0x0084;
    L_0x004d:
        r10 = move-exception;
        r2 = r4;
        goto L_0x00c4;
    L_0x0051:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x0059:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = 0;
        r2 = r10.iterator();	 Catch:{ all -> 0x00c1 }
        r5 = r10;
        r4 = r12;
        r6 = r1;
        r1 = r5;
        r12 = r11;
        r10 = r2;
        r11 = r1;
        r2 = r11;
    L_0x0069:
        r0.L$0 = r11;	 Catch:{ all -> 0x00bf }
        r0.L$1 = r12;	 Catch:{ all -> 0x00bf }
        r0.L$2 = r1;	 Catch:{ all -> 0x00bf }
        r0.L$3 = r2;	 Catch:{ all -> 0x00bf }
        r0.L$4 = r4;	 Catch:{ all -> 0x00bf }
        r0.L$5 = r5;	 Catch:{ all -> 0x00bf }
        r0.L$6 = r10;	 Catch:{ all -> 0x00bf }
        r0.label = r3;	 Catch:{ all -> 0x00bf }
        r7 = r10.hasNext(r0);	 Catch:{ all -> 0x00bf }
        if (r7 != r6) goto L_0x0080;	 Catch:{ all -> 0x00bf }
    L_0x007f:
        return r6;	 Catch:{ all -> 0x00bf }
    L_0x0080:
        r8 = r6;	 Catch:{ all -> 0x00bf }
        r6 = r12;	 Catch:{ all -> 0x00bf }
        r12 = r7;	 Catch:{ all -> 0x00bf }
        r7 = r8;	 Catch:{ all -> 0x00bf }
    L_0x0084:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x00bf }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x00bf }
        if (r12 == 0) goto L_0x00ae;	 Catch:{ all -> 0x00bf }
    L_0x008c:
        r12 = r10.next();	 Catch:{ all -> 0x00bf }
        r12 = r6.invoke(r12);	 Catch:{ all -> 0x00bf }
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x00bf }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x00bf }
        if (r12 == 0) goto L_0x00ab;	 Catch:{ all -> 0x00bf }
    L_0x009c:
        r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3);	 Catch:{ all -> 0x00bf }
        r11 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r11);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r11);
        return r10;
    L_0x00ab:
        r12 = r6;
        r6 = r7;
        goto L_0x0069;
    L_0x00ae:
        r10 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00bf }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        r10 = 0;
        r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r10);
        return r10;
    L_0x00bf:
        r10 = move-exception;
        goto L_0x00c4;
    L_0x00c1:
        r11 = move-exception;
        r2 = r10;
        r10 = r11;
    L_0x00c4:
        throw r10;	 Catch:{ all -> 0x00c5 }
    L_0x00c5:
        r11 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r10);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00d1;
    L_0x00d0:
        throw r11;
    L_0x00d1:
        goto L_0x00d0;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.any(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object count(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Integer> r12) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r12 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$count$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r12;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$count$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$count$1;
        r0.<init>(r12);
    L_0x0018:
        r12 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0057;
    L_0x0023:
        if (r2 != r3) goto L_0x004f;
    L_0x0025:
        r11 = r0.L$6;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r2 = r0.L$5;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r4 = r0.L$4;
        r4 = (java.lang.Throwable) r4;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$2;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r0.L$1;
        r7 = (kotlin.jvm.internal.Ref.IntRef) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x004b }
        r9 = r6;
        r6 = r1;
        r1 = r9;
        r10 = r5;
        r5 = r2;
        r2 = r10;
        goto L_0x0089;
    L_0x004b:
        r11 = move-exception;
        r2 = r5;
        goto L_0x00ac;
    L_0x004f:
        r11 = new java.lang.IllegalStateException;
        r12 = "call to 'resume' before 'invoke' with coroutine";
        r11.<init>(r12);
        throw r11;
    L_0x0057:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = new kotlin.jvm.internal.Ref$IntRef;
        r12.<init>();
        r2 = 0;
        r12.element = r2;
        r2 = 0;
        r4 = r11.iterator();	 Catch:{ all -> 0x00a9 }
        r5 = r11;
        r7 = r12;
        r6 = r1;
        r12 = r5;
        r1 = r12;
        r11 = r4;
        r4 = r2;
        r2 = r1;
    L_0x006f:
        r0.L$0 = r12;	 Catch:{ all -> 0x00a7 }
        r0.L$1 = r7;	 Catch:{ all -> 0x00a7 }
        r0.L$2 = r1;	 Catch:{ all -> 0x00a7 }
        r0.L$3 = r2;	 Catch:{ all -> 0x00a7 }
        r0.L$4 = r4;	 Catch:{ all -> 0x00a7 }
        r0.L$5 = r5;	 Catch:{ all -> 0x00a7 }
        r0.L$6 = r11;	 Catch:{ all -> 0x00a7 }
        r0.label = r3;	 Catch:{ all -> 0x00a7 }
        r8 = r11.hasNext(r0);	 Catch:{ all -> 0x00a7 }
        if (r8 != r6) goto L_0x0086;	 Catch:{ all -> 0x00a7 }
    L_0x0085:
        return r6;	 Catch:{ all -> 0x00a7 }
    L_0x0086:
        r9 = r8;	 Catch:{ all -> 0x00a7 }
        r8 = r12;	 Catch:{ all -> 0x00a7 }
        r12 = r9;	 Catch:{ all -> 0x00a7 }
    L_0x0089:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x00a7 }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x00a7 }
        if (r12 == 0) goto L_0x009b;	 Catch:{ all -> 0x00a7 }
    L_0x0091:
        r11.next();	 Catch:{ all -> 0x00a7 }
        r12 = r7.element;	 Catch:{ all -> 0x00a7 }
        r12 = r12 + r3;	 Catch:{ all -> 0x00a7 }
        r7.element = r12;	 Catch:{ all -> 0x00a7 }
        r12 = r8;	 Catch:{ all -> 0x00a7 }
        goto L_0x006f;	 Catch:{ all -> 0x00a7 }
    L_0x009b:
        r11 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00a7 }
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        r11 = r7.element;
        r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r11);
        return r11;
    L_0x00a7:
        r11 = move-exception;
        goto L_0x00ac;
    L_0x00a9:
        r12 = move-exception;
        r2 = r11;
        r11 = r12;
    L_0x00ac:
        throw r11;	 Catch:{ all -> 0x00ad }
    L_0x00ad:
        r12 = move-exception;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r11);
        goto L_0x00b3;
    L_0x00b2:
        throw r12;
    L_0x00b3:
        goto L_0x00b2;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.count(kotlinx.coroutines.channels.ReceiveChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object count(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r11, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Integer> r13) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r13 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$count$3;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r13;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$count$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$count$3;
        r0.<init>(r13);
    L_0x0018:
        r13 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x005b;
    L_0x0023:
        if (r2 != r3) goto L_0x0053;
    L_0x0025:
        r11 = r0.L$7;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r0.L$6;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r2 = r0.L$5;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$4;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$2;
        r6 = (kotlin.jvm.internal.Ref.IntRef) r6;
        r7 = r0.L$1;
        r7 = (kotlin.jvm.functions.Function1) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r13);	 Catch:{ all -> 0x004f }
        r9 = r8;
        r8 = r12;
        r12 = r9;
        r10 = r4;
        r4 = r2;
        r2 = r10;
        goto L_0x0093;
    L_0x004f:
        r11 = move-exception;
        r2 = r4;
        goto L_0x00cc;
    L_0x0053:
        r11 = new java.lang.IllegalStateException;
        r12 = "call to 'resume' before 'invoke' with coroutine";
        r11.<init>(r12);
        throw r11;
    L_0x005b:
        kotlin.ResultKt.throwOnFailure(r13);
        r13 = new kotlin.jvm.internal.Ref$IntRef;
        r13.<init>();
        r2 = 0;
        r13.element = r2;
        r2 = 0;
        r4 = r11.iterator();	 Catch:{ all -> 0x00c9 }
        r5 = r11;
        r6 = r13;
        r7 = r1;
        r1 = r5;
        r13 = r12;
        r11 = r4;
        r12 = r1;
        r4 = r2;
        r2 = r12;
    L_0x0074:
        r0.L$0 = r12;	 Catch:{ all -> 0x00c7 }
        r0.L$1 = r13;	 Catch:{ all -> 0x00c7 }
        r0.L$2 = r6;	 Catch:{ all -> 0x00c7 }
        r0.L$3 = r1;	 Catch:{ all -> 0x00c7 }
        r0.L$4 = r2;	 Catch:{ all -> 0x00c7 }
        r0.L$5 = r4;	 Catch:{ all -> 0x00c7 }
        r0.L$6 = r5;	 Catch:{ all -> 0x00c7 }
        r0.L$7 = r11;	 Catch:{ all -> 0x00c7 }
        r0.label = r3;	 Catch:{ all -> 0x00c7 }
        r8 = r11.hasNext(r0);	 Catch:{ all -> 0x00c7 }
        if (r8 != r7) goto L_0x008d;	 Catch:{ all -> 0x00c7 }
    L_0x008c:
        return r7;	 Catch:{ all -> 0x00c7 }
    L_0x008d:
        r9 = r7;	 Catch:{ all -> 0x00c7 }
        r7 = r13;	 Catch:{ all -> 0x00c7 }
        r13 = r8;	 Catch:{ all -> 0x00c7 }
        r8 = r5;	 Catch:{ all -> 0x00c7 }
        r5 = r1;	 Catch:{ all -> 0x00c7 }
        r1 = r9;	 Catch:{ all -> 0x00c7 }
    L_0x0093:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x00c7 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x00c7 }
        if (r13 == 0) goto L_0x00b5;	 Catch:{ all -> 0x00c7 }
    L_0x009b:
        r13 = r11.next();	 Catch:{ all -> 0x00c7 }
        r13 = r7.invoke(r13);	 Catch:{ all -> 0x00c7 }
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x00c7 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x00c7 }
        if (r13 == 0) goto L_0x00b0;	 Catch:{ all -> 0x00c7 }
    L_0x00ab:
        r13 = r6.element;	 Catch:{ all -> 0x00c7 }
        r13 = r13 + r3;	 Catch:{ all -> 0x00c7 }
        r6.element = r13;	 Catch:{ all -> 0x00c7 }
    L_0x00b0:
        r13 = r7;	 Catch:{ all -> 0x00c7 }
        r7 = r1;	 Catch:{ all -> 0x00c7 }
        r1 = r5;	 Catch:{ all -> 0x00c7 }
        r5 = r8;	 Catch:{ all -> 0x00c7 }
        goto L_0x0074;	 Catch:{ all -> 0x00c7 }
    L_0x00b5:
        r11 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00c7 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        r11 = r6.element;
        r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r11);
        return r11;
    L_0x00c7:
        r11 = move-exception;
        goto L_0x00cc;
    L_0x00c9:
        r12 = move-exception;
        r2 = r11;
        r11 = r12;
    L_0x00cc:
        throw r11;	 Catch:{ all -> 0x00cd }
    L_0x00cd:
        r12 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r11);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00d9;
    L_0x00d8:
        throw r12;
    L_0x00d9:
        goto L_0x00d8;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.count(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, R> java.lang.Object fold(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r11, R r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super R, ? super E, ? extends R> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super R> r14) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r14 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$fold$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r14;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$fold$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$fold$1;
        r0.<init>(r14);
    L_0x0018:
        r14 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x005d;
    L_0x0023:
        if (r2 != r3) goto L_0x0055;
    L_0x0025:
        r11 = r0.L$8;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r0.L$7;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r13 = r0.L$6;
        r13 = (java.lang.Throwable) r13;
        r2 = r0.L$5;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r4 = r0.L$4;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$3;
        r5 = (kotlin.jvm.internal.Ref.ObjectRef) r5;
        r6 = r0.L$2;
        r6 = (kotlin.jvm.functions.Function2) r6;
        r7 = r0.L$1;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r14);	 Catch:{ all -> 0x0052 }
        r10 = r7;
        r7 = r12;
        r12 = r8;
        r8 = r1;
        r1 = r4;
        r4 = r13;
        r13 = r10;
        goto L_0x0096;
    L_0x0052:
        r11 = move-exception;
        goto L_0x00bf;
    L_0x0055:
        r11 = new java.lang.IllegalStateException;
        r12 = "call to 'resume' before 'invoke' with coroutine";
        r11.<init>(r12);
        throw r11;
    L_0x005d:
        kotlin.ResultKt.throwOnFailure(r14);
        r14 = new kotlin.jvm.internal.Ref$ObjectRef;
        r14.<init>();
        r14.element = r12;
        r2 = 0;
        r4 = r11.iterator();	 Catch:{ all -> 0x00bc }
        r6 = r11;
        r5 = r14;
        r7 = r1;
        r1 = r6;
        r14 = r13;
        r11 = r4;
        r13 = r12;
        r4 = r2;
        r12 = r1;
        r2 = r12;
    L_0x0076:
        r0.L$0 = r12;	 Catch:{ all -> 0x0052 }
        r0.L$1 = r13;	 Catch:{ all -> 0x0052 }
        r0.L$2 = r14;	 Catch:{ all -> 0x0052 }
        r0.L$3 = r5;	 Catch:{ all -> 0x0052 }
        r0.L$4 = r1;	 Catch:{ all -> 0x0052 }
        r0.L$5 = r2;	 Catch:{ all -> 0x0052 }
        r0.L$6 = r4;	 Catch:{ all -> 0x0052 }
        r0.L$7 = r6;	 Catch:{ all -> 0x0052 }
        r0.L$8 = r11;	 Catch:{ all -> 0x0052 }
        r0.label = r3;	 Catch:{ all -> 0x0052 }
        r8 = r11.hasNext(r0);	 Catch:{ all -> 0x0052 }
        if (r8 != r7) goto L_0x0091;	 Catch:{ all -> 0x0052 }
    L_0x0090:
        return r7;	 Catch:{ all -> 0x0052 }
    L_0x0091:
        r10 = r6;	 Catch:{ all -> 0x0052 }
        r6 = r14;	 Catch:{ all -> 0x0052 }
        r14 = r8;	 Catch:{ all -> 0x0052 }
        r8 = r7;	 Catch:{ all -> 0x0052 }
        r7 = r10;	 Catch:{ all -> 0x0052 }
    L_0x0096:
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x0052 }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x0052 }
        if (r14 == 0) goto L_0x00ae;	 Catch:{ all -> 0x0052 }
    L_0x009e:
        r14 = r11.next();	 Catch:{ all -> 0x0052 }
        r9 = r5.element;	 Catch:{ all -> 0x0052 }
        r14 = r6.invoke(r9, r14);	 Catch:{ all -> 0x0052 }
        r5.element = r14;	 Catch:{ all -> 0x0052 }
        r14 = r6;	 Catch:{ all -> 0x0052 }
        r6 = r7;	 Catch:{ all -> 0x0052 }
        r7 = r8;	 Catch:{ all -> 0x0052 }
        goto L_0x0076;	 Catch:{ all -> 0x0052 }
    L_0x00ae:
        r11 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0052 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        r11 = r5.element;
        return r11;
    L_0x00bc:
        r12 = move-exception;
        r2 = r11;
        r11 = r12;
    L_0x00bf:
        throw r11;	 Catch:{ all -> 0x00c0 }
    L_0x00c0:
        r12 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r11);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00cc;
    L_0x00cb:
        throw r12;
    L_0x00cc:
        goto L_0x00cb;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.fold(kotlinx.coroutines.channels.ReceiveChannel, java.lang.Object, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, R> java.lang.Object foldIndexed(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r19, R r20, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super R, ? super E, ? extends R> r21, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super R> r22) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r22;
        r1 = r0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$foldIndexed$1;
        if (r1 == 0) goto L_0x0015;
    L_0x0006:
        r1 = r0;
        r1 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$foldIndexed$1) r1;
        r2 = r1.label;
        r3 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r4 = r2 & r3;
        if (r4 == 0) goto L_0x0015;
    L_0x0011:
        r2 = r2 - r3;
        r1.label = r2;
        goto L_0x001a;
    L_0x0015:
        r1 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$foldIndexed$1;
        r1.<init>(r0);
    L_0x001a:
        r0 = r1.result;
        r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r3 = r1.label;
        r4 = 1;
        if (r3 == 0) goto L_0x006d;
    L_0x0025:
        if (r3 != r4) goto L_0x0065;
    L_0x0027:
        r3 = r1.L$9;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r5 = r1.L$8;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r1.L$7;
        r6 = (java.lang.Throwable) r6;
        r7 = r1.L$6;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r1.L$5;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$4;
        r9 = (kotlin.jvm.internal.Ref.ObjectRef) r9;
        r10 = r1.L$3;
        r10 = (kotlin.jvm.internal.Ref.IntRef) r10;
        r11 = r1.L$2;
        r11 = (kotlin.jvm.functions.Function3) r11;
        r12 = r1.L$1;
        r13 = r1.L$0;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x0062 }
        r16 = r13;
        r13 = r0;
        r0 = r16;
        r17 = r12;
        r12 = r2;
        r2 = r11;
        r11 = r5;
        r5 = r17;
        r18 = r8;
        r8 = r6;
        r6 = r18;
        goto L_0x00af;
    L_0x0062:
        r0 = move-exception;
        goto L_0x00df;
    L_0x0065:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x006d:
        kotlin.ResultKt.throwOnFailure(r0);
        r0 = new kotlin.jvm.internal.Ref$IntRef;
        r0.<init>();
        r3 = 0;
        r0.element = r3;
        r3 = new kotlin.jvm.internal.Ref$ObjectRef;
        r3.<init>();
        r5 = r20;
        r3.element = r5;
        r6 = 0;
        r7 = r19.iterator();	 Catch:{ all -> 0x00dc }
        r11 = r19;
        r10 = r0;
        r12 = r2;
        r9 = r3;
        r8 = r6;
        r3 = r7;
        r0 = r11;
        r6 = r0;
        r7 = r6;
        r2 = r21;
    L_0x0092:
        r1.L$0 = r0;	 Catch:{ all -> 0x0062 }
        r1.L$1 = r5;	 Catch:{ all -> 0x0062 }
        r1.L$2 = r2;	 Catch:{ all -> 0x0062 }
        r1.L$3 = r10;	 Catch:{ all -> 0x0062 }
        r1.L$4 = r9;	 Catch:{ all -> 0x0062 }
        r1.L$5 = r6;	 Catch:{ all -> 0x0062 }
        r1.L$6 = r7;	 Catch:{ all -> 0x0062 }
        r1.L$7 = r8;	 Catch:{ all -> 0x0062 }
        r1.L$8 = r11;	 Catch:{ all -> 0x0062 }
        r1.L$9 = r3;	 Catch:{ all -> 0x0062 }
        r1.label = r4;	 Catch:{ all -> 0x0062 }
        r13 = r3.hasNext(r1);	 Catch:{ all -> 0x0062 }
        if (r13 != r12) goto L_0x00af;	 Catch:{ all -> 0x0062 }
    L_0x00ae:
        return r12;	 Catch:{ all -> 0x0062 }
    L_0x00af:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x0062 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x0062 }
        if (r13 == 0) goto L_0x00ce;	 Catch:{ all -> 0x0062 }
    L_0x00b7:
        r13 = r3.next();	 Catch:{ all -> 0x0062 }
        r14 = r10.element;	 Catch:{ all -> 0x0062 }
        r15 = r14 + 1;	 Catch:{ all -> 0x0062 }
        r10.element = r15;	 Catch:{ all -> 0x0062 }
        r14 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r14);	 Catch:{ all -> 0x0062 }
        r15 = r9.element;	 Catch:{ all -> 0x0062 }
        r13 = r2.invoke(r14, r15, r13);	 Catch:{ all -> 0x0062 }
        r9.element = r13;	 Catch:{ all -> 0x0062 }
        goto L_0x0092;	 Catch:{ all -> 0x0062 }
    L_0x00ce:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0062 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r8);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        r0 = r9.element;
        return r0;
    L_0x00dc:
        r0 = move-exception;
        r7 = r19;
    L_0x00df:
        r1 = r0;
        throw r1;	 Catch:{ all -> 0x00e1 }
    L_0x00e1:
        r0 = move-exception;
        r2 = r0;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x00ee;
    L_0x00ed:
        throw r2;
    L_0x00ee:
        goto L_0x00ed;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.foldIndexed(kotlinx.coroutines.channels.ReceiveChannel, java.lang.Object, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, R extends java.lang.Comparable<? super R>> java.lang.Object maxBy(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends R> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r15) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r15 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$maxBy$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r15;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$maxBy$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$maxBy$1;
        r0.<init>(r15);
    L_0x0018:
        r15 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 0;
        r4 = 2;
        r5 = 1;
        if (r2 == 0) goto L_0x0082;
    L_0x0025:
        if (r2 == r5) goto L_0x005e;
    L_0x0027:
        if (r2 != r4) goto L_0x0056;
    L_0x0029:
        r13 = r0.L$7;
        r13 = (java.lang.Comparable) r13;
        r14 = r0.L$6;
        r2 = r0.L$5;
        r2 = (kotlinx.coroutines.channels.ChannelIterator) r2;
        r3 = r0.L$4;
        r3 = (kotlinx.coroutines.channels.ReceiveChannel) r3;
        r6 = r0.L$3;
        r6 = (java.lang.Throwable) r6;
        r7 = r0.L$2;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r0.L$1;
        r8 = (kotlin.jvm.functions.Function1) r8;
        r9 = r0.L$0;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        kotlin.ResultKt.throwOnFailure(r15);	 Catch:{ all -> 0x0051 }
        r12 = r0;
        r0 = r13;
        r13 = r7;
    L_0x004d:
        r7 = r1;
        r1 = r12;
        goto L_0x00e8;
    L_0x0051:
        r13 = move-exception;
        r14 = r13;
        r13 = r7;
        goto L_0x0112;
    L_0x0056:
        r13 = new java.lang.IllegalStateException;
        r14 = "call to 'resume' before 'invoke' with coroutine";
        r13.<init>(r14);
        throw r13;
    L_0x005e:
        r13 = r0.L$5;
        r13 = (kotlinx.coroutines.channels.ChannelIterator) r13;
        r14 = r0.L$4;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        r2 = r0.L$3;
        r2 = (java.lang.Throwable) r2;
        r6 = r0.L$2;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r0.L$1;
        r7 = (kotlin.jvm.functions.Function1) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r15);	 Catch:{ all -> 0x007d }
        r12 = r7;
        r7 = r14;
        r14 = r12;
        goto L_0x00a4;
    L_0x007d:
        r13 = move-exception;
        r14 = r13;
        r13 = r6;
        goto L_0x0112;
    L_0x0082:
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = r13.iterator();	 Catch:{ all -> 0x0111 }
        r0.L$0 = r13;	 Catch:{ all -> 0x0111 }
        r0.L$1 = r14;	 Catch:{ all -> 0x0111 }
        r0.L$2 = r13;	 Catch:{ all -> 0x0111 }
        r0.L$3 = r3;	 Catch:{ all -> 0x0111 }
        r0.L$4 = r13;	 Catch:{ all -> 0x0111 }
        r0.L$5 = r15;	 Catch:{ all -> 0x0111 }
        r0.label = r5;	 Catch:{ all -> 0x0111 }
        r2 = r15.hasNext(r0);	 Catch:{ all -> 0x0111 }
        if (r2 != r1) goto L_0x009e;
    L_0x009d:
        return r1;
    L_0x009e:
        r6 = r13;
        r7 = r6;
        r8 = r7;
        r13 = r15;
        r15 = r2;
        r2 = r3;
    L_0x00a4:
        r15 = (java.lang.Boolean) r15;	 Catch:{ all -> 0x007d }
        r15 = r15.booleanValue();	 Catch:{ all -> 0x007d }
        if (r15 != 0) goto L_0x00b7;
    L_0x00ac:
        r13 = 3;
        kotlin.jvm.internal.InlineMarker.finallyStart(r13);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r2);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r13);
        return r3;
    L_0x00b7:
        r15 = r13.next();	 Catch:{ all -> 0x007d }
        r3 = r14.invoke(r15);	 Catch:{ all -> 0x007d }
        r3 = (java.lang.Comparable) r3;	 Catch:{ all -> 0x007d }
        r9 = r8;
        r8 = r14;
        r14 = r15;
        r15 = r3;
        r3 = r7;
        r12 = r2;
        r2 = r13;
        r13 = r6;
        r6 = r12;
    L_0x00ca:
        r0.L$0 = r9;	 Catch:{ all -> 0x0111 }
        r0.L$1 = r8;	 Catch:{ all -> 0x0111 }
        r0.L$2 = r13;	 Catch:{ all -> 0x0111 }
        r0.L$3 = r6;	 Catch:{ all -> 0x0111 }
        r0.L$4 = r3;	 Catch:{ all -> 0x0111 }
        r0.L$5 = r2;	 Catch:{ all -> 0x0111 }
        r0.L$6 = r14;	 Catch:{ all -> 0x0111 }
        r0.L$7 = r15;	 Catch:{ all -> 0x0111 }
        r0.label = r4;	 Catch:{ all -> 0x0111 }
        r7 = r2.hasNext(r0);	 Catch:{ all -> 0x0111 }
        if (r7 != r1) goto L_0x00e3;	 Catch:{ all -> 0x0111 }
    L_0x00e2:
        return r1;	 Catch:{ all -> 0x0111 }
    L_0x00e3:
        r12 = r0;	 Catch:{ all -> 0x0111 }
        r0 = r15;	 Catch:{ all -> 0x0111 }
        r15 = r7;	 Catch:{ all -> 0x0111 }
        goto L_0x004d;	 Catch:{ all -> 0x0111 }
    L_0x00e8:
        r15 = (java.lang.Boolean) r15;	 Catch:{ all -> 0x0111 }
        r15 = r15.booleanValue();	 Catch:{ all -> 0x0111 }
        if (r15 == 0) goto L_0x0107;	 Catch:{ all -> 0x0111 }
    L_0x00f0:
        r15 = r2.next();	 Catch:{ all -> 0x0111 }
        r10 = r8.invoke(r15);	 Catch:{ all -> 0x0111 }
        r10 = (java.lang.Comparable) r10;	 Catch:{ all -> 0x0111 }
        r11 = r0.compareTo(r10);	 Catch:{ all -> 0x0111 }
        if (r11 >= 0) goto L_0x0103;
    L_0x0100:
        r14 = r15;
        r15 = r10;
        goto L_0x0104;
    L_0x0103:
        r15 = r0;
    L_0x0104:
        r0 = r1;
        r1 = r7;
        goto L_0x00ca;
    L_0x0107:
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r13, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        return r14;
    L_0x0111:
        r14 = move-exception;
    L_0x0112:
        throw r14;	 Catch:{ all -> 0x0113 }
    L_0x0113:
        r15 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r5);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r13, r14);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r5);
        goto L_0x011f;
    L_0x011e:
        throw r15;
    L_0x011f:
        goto L_0x011e;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.maxBy(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object maxBy$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r9, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r11) {
        /*
        r0 = 1;
        r1 = r9.iterator();	 Catch:{ all -> 0x005e }
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x005e }
        r3 = r1.hasNext(r11);	 Catch:{ all -> 0x005e }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x005e }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x005e }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x005e }
        r4 = 0;
        if (r3 != 0) goto L_0x0024;
    L_0x0019:
        r10 = 3;
        kotlin.jvm.internal.InlineMarker.finallyStart(r10);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r9, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r10);
        return r4;
    L_0x0024:
        r3 = r1.next();	 Catch:{ all -> 0x005e }
        r5 = r10.invoke(r3);	 Catch:{ all -> 0x005e }
        r5 = (java.lang.Comparable) r5;	 Catch:{ all -> 0x005e }
    L_0x002e:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x005e }
        r6 = r1.hasNext(r11);	 Catch:{ all -> 0x005e }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x005e }
        r6 = (java.lang.Boolean) r6;	 Catch:{ all -> 0x005e }
        r6 = r6.booleanValue();	 Catch:{ all -> 0x005e }
        if (r6 == 0) goto L_0x0053;
    L_0x0040:
        r6 = r1.next();	 Catch:{ all -> 0x005e }
        r7 = r10.invoke(r6);	 Catch:{ all -> 0x005e }
        r7 = (java.lang.Comparable) r7;	 Catch:{ all -> 0x005e }
        r8 = r5.compareTo(r7);	 Catch:{ all -> 0x005e }
        if (r8 >= 0) goto L_0x002e;
    L_0x0050:
        r3 = r6;
        r5 = r7;
        goto L_0x002e;
    L_0x0053:
        r10 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r10);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r9, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r10);
        return r3;
    L_0x005e:
        r10 = move-exception;
        throw r10;	 Catch:{ all -> 0x0060 }
    L_0x0060:
        r11 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r9, r10);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x006c;
    L_0x006b:
        throw r11;
    L_0x006c:
        goto L_0x006b;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.maxBy$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object maxWith(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r10, @org.jetbrains.annotations.NotNull java.util.Comparator<? super E> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r12) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r12 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$maxWith$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r12;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$maxWith$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$maxWith$1;
        r0.<init>(r12);
    L_0x0018:
        r12 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 0;
        r4 = 2;
        r5 = 1;
        if (r2 == 0) goto L_0x0074;
    L_0x0025:
        if (r2 == r5) goto L_0x0050;
    L_0x0027:
        if (r2 != r4) goto L_0x0048;
    L_0x0029:
        r10 = r0.L$6;
        r11 = r0.L$5;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r3 = r0.L$3;
        r3 = (java.lang.Throwable) r3;
        r5 = r0.L$2;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$1;
        r6 = (java.util.Comparator) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x006f }
        goto L_0x00c6;
    L_0x0048:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x0050:
        r10 = r0.L$5;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.L$4;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r2 = r0.L$3;
        r2 = (java.lang.Throwable) r2;
        r5 = r0.L$2;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$1;
        r6 = (java.util.Comparator) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x006f }
        r9 = r6;
        r6 = r11;
        r11 = r9;
        goto L_0x0096;
    L_0x006f:
        r10 = move-exception;
        r11 = r10;
        r10 = r5;
        goto L_0x00e0;
    L_0x0074:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = r10.iterator();	 Catch:{ all -> 0x00df }
        r0.L$0 = r10;	 Catch:{ all -> 0x00df }
        r0.L$1 = r11;	 Catch:{ all -> 0x00df }
        r0.L$2 = r10;	 Catch:{ all -> 0x00df }
        r0.L$3 = r3;	 Catch:{ all -> 0x00df }
        r0.L$4 = r10;	 Catch:{ all -> 0x00df }
        r0.L$5 = r12;	 Catch:{ all -> 0x00df }
        r0.label = r5;	 Catch:{ all -> 0x00df }
        r2 = r12.hasNext(r0);	 Catch:{ all -> 0x00df }
        if (r2 != r1) goto L_0x0090;
    L_0x008f:
        return r1;
    L_0x0090:
        r5 = r10;
        r6 = r5;
        r7 = r6;
        r10 = r12;
        r12 = r2;
        r2 = r3;
    L_0x0096:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x006f }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x006f }
        if (r12 != 0) goto L_0x00a2;
    L_0x009e:
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r2);
        return r3;
    L_0x00a2:
        r12 = r10.next();	 Catch:{ all -> 0x006f }
        r3 = r2;
        r2 = r6;
        r6 = r11;
        r11 = r10;
    L_0x00aa:
        r10 = r5;
        r0.L$0 = r7;	 Catch:{ all -> 0x00df }
        r0.L$1 = r6;	 Catch:{ all -> 0x00df }
        r0.L$2 = r10;	 Catch:{ all -> 0x00df }
        r0.L$3 = r3;	 Catch:{ all -> 0x00df }
        r0.L$4 = r2;	 Catch:{ all -> 0x00df }
        r0.L$5 = r11;	 Catch:{ all -> 0x00df }
        r0.L$6 = r12;	 Catch:{ all -> 0x00df }
        r0.label = r4;	 Catch:{ all -> 0x00df }
        r5 = r11.hasNext(r0);	 Catch:{ all -> 0x00df }
        if (r5 != r1) goto L_0x00c2;
    L_0x00c1:
        return r1;
    L_0x00c2:
        r9 = r5;
        r5 = r10;
        r10 = r12;
        r12 = r9;
    L_0x00c6:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x006f }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x006f }
        if (r12 == 0) goto L_0x00db;	 Catch:{ all -> 0x006f }
    L_0x00ce:
        r12 = r11.next();	 Catch:{ all -> 0x006f }
        r8 = r6.compare(r10, r12);	 Catch:{ all -> 0x006f }
        if (r8 >= 0) goto L_0x00d9;
    L_0x00d8:
        goto L_0x00aa;
    L_0x00d9:
        r12 = r10;
        goto L_0x00aa;
    L_0x00db:
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r3);
        return r10;
    L_0x00df:
        r11 = move-exception;
    L_0x00e0:
        throw r11;	 Catch:{ all -> 0x00e1 }
    L_0x00e1:
        r12 = move-exception;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r10, r11);
        goto L_0x00e7;
    L_0x00e6:
        throw r12;
    L_0x00e7:
        goto L_0x00e6;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.maxWith(kotlinx.coroutines.channels.ReceiveChannel, java.util.Comparator, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E, R extends java.lang.Comparable<? super R>> java.lang.Object minBy(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, ? extends R> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r15) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r15 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$minBy$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r15;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$minBy$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$minBy$1;
        r0.<init>(r15);
    L_0x0018:
        r15 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 0;
        r4 = 2;
        r5 = 1;
        if (r2 == 0) goto L_0x0082;
    L_0x0025:
        if (r2 == r5) goto L_0x005e;
    L_0x0027:
        if (r2 != r4) goto L_0x0056;
    L_0x0029:
        r13 = r0.L$7;
        r13 = (java.lang.Comparable) r13;
        r14 = r0.L$6;
        r2 = r0.L$5;
        r2 = (kotlinx.coroutines.channels.ChannelIterator) r2;
        r3 = r0.L$4;
        r3 = (kotlinx.coroutines.channels.ReceiveChannel) r3;
        r6 = r0.L$3;
        r6 = (java.lang.Throwable) r6;
        r7 = r0.L$2;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r0.L$1;
        r8 = (kotlin.jvm.functions.Function1) r8;
        r9 = r0.L$0;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        kotlin.ResultKt.throwOnFailure(r15);	 Catch:{ all -> 0x0051 }
        r12 = r0;
        r0 = r13;
        r13 = r7;
    L_0x004d:
        r7 = r1;
        r1 = r12;
        goto L_0x00e8;
    L_0x0051:
        r13 = move-exception;
        r14 = r13;
        r13 = r7;
        goto L_0x0112;
    L_0x0056:
        r13 = new java.lang.IllegalStateException;
        r14 = "call to 'resume' before 'invoke' with coroutine";
        r13.<init>(r14);
        throw r13;
    L_0x005e:
        r13 = r0.L$5;
        r13 = (kotlinx.coroutines.channels.ChannelIterator) r13;
        r14 = r0.L$4;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        r2 = r0.L$3;
        r2 = (java.lang.Throwable) r2;
        r6 = r0.L$2;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r0.L$1;
        r7 = (kotlin.jvm.functions.Function1) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r15);	 Catch:{ all -> 0x007d }
        r12 = r7;
        r7 = r14;
        r14 = r12;
        goto L_0x00a4;
    L_0x007d:
        r13 = move-exception;
        r14 = r13;
        r13 = r6;
        goto L_0x0112;
    L_0x0082:
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = r13.iterator();	 Catch:{ all -> 0x0111 }
        r0.L$0 = r13;	 Catch:{ all -> 0x0111 }
        r0.L$1 = r14;	 Catch:{ all -> 0x0111 }
        r0.L$2 = r13;	 Catch:{ all -> 0x0111 }
        r0.L$3 = r3;	 Catch:{ all -> 0x0111 }
        r0.L$4 = r13;	 Catch:{ all -> 0x0111 }
        r0.L$5 = r15;	 Catch:{ all -> 0x0111 }
        r0.label = r5;	 Catch:{ all -> 0x0111 }
        r2 = r15.hasNext(r0);	 Catch:{ all -> 0x0111 }
        if (r2 != r1) goto L_0x009e;
    L_0x009d:
        return r1;
    L_0x009e:
        r6 = r13;
        r7 = r6;
        r8 = r7;
        r13 = r15;
        r15 = r2;
        r2 = r3;
    L_0x00a4:
        r15 = (java.lang.Boolean) r15;	 Catch:{ all -> 0x007d }
        r15 = r15.booleanValue();	 Catch:{ all -> 0x007d }
        if (r15 != 0) goto L_0x00b7;
    L_0x00ac:
        r13 = 3;
        kotlin.jvm.internal.InlineMarker.finallyStart(r13);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r2);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r13);
        return r3;
    L_0x00b7:
        r15 = r13.next();	 Catch:{ all -> 0x007d }
        r3 = r14.invoke(r15);	 Catch:{ all -> 0x007d }
        r3 = (java.lang.Comparable) r3;	 Catch:{ all -> 0x007d }
        r9 = r8;
        r8 = r14;
        r14 = r15;
        r15 = r3;
        r3 = r7;
        r12 = r2;
        r2 = r13;
        r13 = r6;
        r6 = r12;
    L_0x00ca:
        r0.L$0 = r9;	 Catch:{ all -> 0x0111 }
        r0.L$1 = r8;	 Catch:{ all -> 0x0111 }
        r0.L$2 = r13;	 Catch:{ all -> 0x0111 }
        r0.L$3 = r6;	 Catch:{ all -> 0x0111 }
        r0.L$4 = r3;	 Catch:{ all -> 0x0111 }
        r0.L$5 = r2;	 Catch:{ all -> 0x0111 }
        r0.L$6 = r14;	 Catch:{ all -> 0x0111 }
        r0.L$7 = r15;	 Catch:{ all -> 0x0111 }
        r0.label = r4;	 Catch:{ all -> 0x0111 }
        r7 = r2.hasNext(r0);	 Catch:{ all -> 0x0111 }
        if (r7 != r1) goto L_0x00e3;	 Catch:{ all -> 0x0111 }
    L_0x00e2:
        return r1;	 Catch:{ all -> 0x0111 }
    L_0x00e3:
        r12 = r0;	 Catch:{ all -> 0x0111 }
        r0 = r15;	 Catch:{ all -> 0x0111 }
        r15 = r7;	 Catch:{ all -> 0x0111 }
        goto L_0x004d;	 Catch:{ all -> 0x0111 }
    L_0x00e8:
        r15 = (java.lang.Boolean) r15;	 Catch:{ all -> 0x0111 }
        r15 = r15.booleanValue();	 Catch:{ all -> 0x0111 }
        if (r15 == 0) goto L_0x0107;	 Catch:{ all -> 0x0111 }
    L_0x00f0:
        r15 = r2.next();	 Catch:{ all -> 0x0111 }
        r10 = r8.invoke(r15);	 Catch:{ all -> 0x0111 }
        r10 = (java.lang.Comparable) r10;	 Catch:{ all -> 0x0111 }
        r11 = r0.compareTo(r10);	 Catch:{ all -> 0x0111 }
        if (r11 <= 0) goto L_0x0103;
    L_0x0100:
        r14 = r15;
        r15 = r10;
        goto L_0x0104;
    L_0x0103:
        r15 = r0;
    L_0x0104:
        r0 = r1;
        r1 = r7;
        goto L_0x00ca;
    L_0x0107:
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r13, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        return r14;
    L_0x0111:
        r14 = move-exception;
    L_0x0112:
        throw r14;	 Catch:{ all -> 0x0113 }
    L_0x0113:
        r15 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r5);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r13, r14);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r5);
        goto L_0x011f;
    L_0x011e:
        throw r15;
    L_0x011f:
        goto L_0x011e;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.minBy(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object minBy$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r9, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r11) {
        /*
        r0 = 1;
        r1 = r9.iterator();	 Catch:{ all -> 0x005e }
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x005e }
        r3 = r1.hasNext(r11);	 Catch:{ all -> 0x005e }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x005e }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x005e }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x005e }
        r4 = 0;
        if (r3 != 0) goto L_0x0024;
    L_0x0019:
        r10 = 3;
        kotlin.jvm.internal.InlineMarker.finallyStart(r10);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r9, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r10);
        return r4;
    L_0x0024:
        r3 = r1.next();	 Catch:{ all -> 0x005e }
        r5 = r10.invoke(r3);	 Catch:{ all -> 0x005e }
        r5 = (java.lang.Comparable) r5;	 Catch:{ all -> 0x005e }
    L_0x002e:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x005e }
        r6 = r1.hasNext(r11);	 Catch:{ all -> 0x005e }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x005e }
        r6 = (java.lang.Boolean) r6;	 Catch:{ all -> 0x005e }
        r6 = r6.booleanValue();	 Catch:{ all -> 0x005e }
        if (r6 == 0) goto L_0x0053;
    L_0x0040:
        r6 = r1.next();	 Catch:{ all -> 0x005e }
        r7 = r10.invoke(r6);	 Catch:{ all -> 0x005e }
        r7 = (java.lang.Comparable) r7;	 Catch:{ all -> 0x005e }
        r8 = r5.compareTo(r7);	 Catch:{ all -> 0x005e }
        if (r8 <= 0) goto L_0x002e;
    L_0x0050:
        r3 = r6;
        r5 = r7;
        goto L_0x002e;
    L_0x0053:
        r10 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r10);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r9, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r10);
        return r3;
    L_0x005e:
        r10 = move-exception;
        throw r10;	 Catch:{ all -> 0x0060 }
    L_0x0060:
        r11 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r9, r10);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x006c;
    L_0x006b:
        throw r11;
    L_0x006c:
        goto L_0x006b;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.minBy$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object minWith(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r10, @org.jetbrains.annotations.NotNull java.util.Comparator<? super E> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r12) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r12 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$minWith$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r12;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$minWith$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$minWith$1;
        r0.<init>(r12);
    L_0x0018:
        r12 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 0;
        r4 = 2;
        r5 = 1;
        if (r2 == 0) goto L_0x0074;
    L_0x0025:
        if (r2 == r5) goto L_0x0050;
    L_0x0027:
        if (r2 != r4) goto L_0x0048;
    L_0x0029:
        r10 = r0.L$6;
        r11 = r0.L$5;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r3 = r0.L$3;
        r3 = (java.lang.Throwable) r3;
        r5 = r0.L$2;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$1;
        r6 = (java.util.Comparator) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x006f }
        goto L_0x00c6;
    L_0x0048:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x0050:
        r10 = r0.L$5;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.L$4;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r2 = r0.L$3;
        r2 = (java.lang.Throwable) r2;
        r5 = r0.L$2;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$1;
        r6 = (java.util.Comparator) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x006f }
        r9 = r6;
        r6 = r11;
        r11 = r9;
        goto L_0x0096;
    L_0x006f:
        r10 = move-exception;
        r11 = r10;
        r10 = r5;
        goto L_0x00e0;
    L_0x0074:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = r10.iterator();	 Catch:{ all -> 0x00df }
        r0.L$0 = r10;	 Catch:{ all -> 0x00df }
        r0.L$1 = r11;	 Catch:{ all -> 0x00df }
        r0.L$2 = r10;	 Catch:{ all -> 0x00df }
        r0.L$3 = r3;	 Catch:{ all -> 0x00df }
        r0.L$4 = r10;	 Catch:{ all -> 0x00df }
        r0.L$5 = r12;	 Catch:{ all -> 0x00df }
        r0.label = r5;	 Catch:{ all -> 0x00df }
        r2 = r12.hasNext(r0);	 Catch:{ all -> 0x00df }
        if (r2 != r1) goto L_0x0090;
    L_0x008f:
        return r1;
    L_0x0090:
        r5 = r10;
        r6 = r5;
        r7 = r6;
        r10 = r12;
        r12 = r2;
        r2 = r3;
    L_0x0096:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x006f }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x006f }
        if (r12 != 0) goto L_0x00a2;
    L_0x009e:
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r2);
        return r3;
    L_0x00a2:
        r12 = r10.next();	 Catch:{ all -> 0x006f }
        r3 = r2;
        r2 = r6;
        r6 = r11;
        r11 = r10;
    L_0x00aa:
        r10 = r5;
        r0.L$0 = r7;	 Catch:{ all -> 0x00df }
        r0.L$1 = r6;	 Catch:{ all -> 0x00df }
        r0.L$2 = r10;	 Catch:{ all -> 0x00df }
        r0.L$3 = r3;	 Catch:{ all -> 0x00df }
        r0.L$4 = r2;	 Catch:{ all -> 0x00df }
        r0.L$5 = r11;	 Catch:{ all -> 0x00df }
        r0.L$6 = r12;	 Catch:{ all -> 0x00df }
        r0.label = r4;	 Catch:{ all -> 0x00df }
        r5 = r11.hasNext(r0);	 Catch:{ all -> 0x00df }
        if (r5 != r1) goto L_0x00c2;
    L_0x00c1:
        return r1;
    L_0x00c2:
        r9 = r5;
        r5 = r10;
        r10 = r12;
        r12 = r9;
    L_0x00c6:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x006f }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x006f }
        if (r12 == 0) goto L_0x00db;	 Catch:{ all -> 0x006f }
    L_0x00ce:
        r12 = r11.next();	 Catch:{ all -> 0x006f }
        r8 = r6.compare(r10, r12);	 Catch:{ all -> 0x006f }
        if (r8 <= 0) goto L_0x00d9;
    L_0x00d8:
        goto L_0x00aa;
    L_0x00d9:
        r12 = r10;
        goto L_0x00aa;
    L_0x00db:
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r3);
        return r10;
    L_0x00df:
        r11 = move-exception;
    L_0x00e0:
        throw r11;	 Catch:{ all -> 0x00e1 }
    L_0x00e1:
        r12 = move-exception;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r10, r11);
        goto L_0x00e7;
    L_0x00e6:
        throw r12;
    L_0x00e7:
        goto L_0x00e6;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.minWith(kotlinx.coroutines.channels.ReceiveChannel, java.util.Comparator, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    public static final <E> Object none(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super Boolean> continuation) {
        Continuation continuation2;
        Continuation<? super Boolean> coroutine_suspended;
        int i;
        boolean z;
        Continuation<? super Boolean> hasNext;
        Throwable th;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel2;
        if (continuation instanceof ChannelsKt__Channels_commonKt$none$1) {
            continuation2 = (ChannelsKt__Channels_commonKt$none$1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                z = true;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    try {
                        ChannelIterator it = receiveChannel.iterator();
                        continuation2.L$0 = receiveChannel;
                        continuation2.L$1 = receiveChannel;
                        continuation2.L$2 = null;
                        continuation2.L$3 = receiveChannel;
                        continuation2.label = 1;
                        hasNext = it.hasNext(continuation2);
                        if (hasNext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Continuation<? super Boolean> continuation3 = hasNext;
                        th = null;
                        continuation = continuation3;
                    } catch (Throwable th3) {
                        continuation = th3;
                        throw continuation;
                    }
                } else if (i != 1) {
                    receiveChannel = continuation2.L$3;
                    th2 = (Throwable) continuation2.L$2;
                    receiveChannel2 = (ReceiveChannel) continuation2.L$1;
                    ReceiveChannel receiveChannel3 = (ReceiveChannel) continuation2.L$0;
                    try {
                        ResultKt.throwOnFailure(continuation);
                        th = th2;
                        receiveChannel = receiveChannel2;
                    } catch (ReceiveChannel<? extends E> receiveChannel4) {
                        continuation = receiveChannel4;
                        receiveChannel4 = receiveChannel2;
                        try {
                            throw continuation;
                        } catch (Throwable th4) {
                            ChannelsKt.cancelConsumed(receiveChannel4, continuation);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((Boolean) continuation).booleanValue() == null) {
                    z = false;
                }
                continuation = Boxing.boxBoolean(z);
                ChannelsKt.cancelConsumed(receiveChannel4, th);
                return continuation;
            }
        }
        continuation2 = new ChannelsKt__Channels_commonKt$none$1(continuation);
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        z = true;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            ChannelIterator it2 = receiveChannel4.iterator();
            continuation2.L$0 = receiveChannel4;
            continuation2.L$1 = receiveChannel4;
            continuation2.L$2 = null;
            continuation2.L$3 = receiveChannel4;
            continuation2.label = 1;
            hasNext = it2.hasNext(continuation2);
            if (hasNext == coroutine_suspended) {
                return coroutine_suspended;
            }
            Continuation<? super Boolean> continuation32 = hasNext;
            th = null;
            continuation = continuation32;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            receiveChannel4 = continuation2.L$3;
            th2 = (Throwable) continuation2.L$2;
            receiveChannel2 = (ReceiveChannel) continuation2.L$1;
            ReceiveChannel receiveChannel32 = (ReceiveChannel) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
            th = th2;
            receiveChannel4 = receiveChannel2;
        }
        if (((Boolean) continuation).booleanValue() == null) {
            z = false;
        }
        continuation = Boxing.boxBoolean(z);
        ChannelsKt.cancelConsumed(receiveChannel4, th);
        return continuation;
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object none(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r10, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r12 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$none$3;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r12;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$none$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$none$3;
        r0.<init>(r12);
    L_0x0018:
        r12 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0059;
    L_0x0023:
        if (r2 != r3) goto L_0x0051;
    L_0x0025:
        r10 = r0.L$6;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.L$5;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r2 = r0.L$4;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$2;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$1;
        r6 = (kotlin.jvm.functions.Function1) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x004d }
        r8 = r5;
        r5 = r11;
        r11 = r7;
        r7 = r1;
        r1 = r8;
        r9 = r4;
        r4 = r2;
        r2 = r9;
        goto L_0x0084;
    L_0x004d:
        r10 = move-exception;
        r2 = r4;
        goto L_0x00c4;
    L_0x0051:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x0059:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = 0;
        r2 = r10.iterator();	 Catch:{ all -> 0x00c1 }
        r5 = r10;
        r4 = r12;
        r6 = r1;
        r1 = r5;
        r12 = r11;
        r10 = r2;
        r11 = r1;
        r2 = r11;
    L_0x0069:
        r0.L$0 = r11;	 Catch:{ all -> 0x00bf }
        r0.L$1 = r12;	 Catch:{ all -> 0x00bf }
        r0.L$2 = r1;	 Catch:{ all -> 0x00bf }
        r0.L$3 = r2;	 Catch:{ all -> 0x00bf }
        r0.L$4 = r4;	 Catch:{ all -> 0x00bf }
        r0.L$5 = r5;	 Catch:{ all -> 0x00bf }
        r0.L$6 = r10;	 Catch:{ all -> 0x00bf }
        r0.label = r3;	 Catch:{ all -> 0x00bf }
        r7 = r10.hasNext(r0);	 Catch:{ all -> 0x00bf }
        if (r7 != r6) goto L_0x0080;	 Catch:{ all -> 0x00bf }
    L_0x007f:
        return r6;	 Catch:{ all -> 0x00bf }
    L_0x0080:
        r8 = r6;	 Catch:{ all -> 0x00bf }
        r6 = r12;	 Catch:{ all -> 0x00bf }
        r12 = r7;	 Catch:{ all -> 0x00bf }
        r7 = r8;	 Catch:{ all -> 0x00bf }
    L_0x0084:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x00bf }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x00bf }
        if (r12 == 0) goto L_0x00af;	 Catch:{ all -> 0x00bf }
    L_0x008c:
        r12 = r10.next();	 Catch:{ all -> 0x00bf }
        r12 = r6.invoke(r12);	 Catch:{ all -> 0x00bf }
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x00bf }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x00bf }
        if (r12 == 0) goto L_0x00ac;	 Catch:{ all -> 0x00bf }
    L_0x009c:
        r10 = 0;	 Catch:{ all -> 0x00bf }
        r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r10);	 Catch:{ all -> 0x00bf }
        r11 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r11);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r11);
        return r10;
    L_0x00ac:
        r12 = r6;
        r6 = r7;
        goto L_0x0069;
    L_0x00af:
        r10 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00bf }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3);
        return r10;
    L_0x00bf:
        r10 = move-exception;
        goto L_0x00c4;
    L_0x00c1:
        r11 = move-exception;
        r2 = r10;
        r10 = r11;
    L_0x00c4:
        throw r10;	 Catch:{ all -> 0x00c5 }
    L_0x00c5:
        r11 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r10);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00d1;
    L_0x00d0:
        throw r11;
    L_0x00d1:
        goto L_0x00d0;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.none(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <S, E extends S> java.lang.Object reduce(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r10, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super S, ? super E, ? extends S> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super S> r12) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r12 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$reduce$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r12;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$reduce$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$reduce$1;
        r0.<init>(r12);
    L_0x0018:
        r12 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 2;
        r4 = 1;
        if (r2 == 0) goto L_0x0078;
    L_0x0024:
        if (r2 == r4) goto L_0x0054;
    L_0x0026:
        if (r2 != r3) goto L_0x004c;
    L_0x0028:
        r10 = r0.L$6;
        r11 = r0.L$5;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r2 = r0.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r5 = r0.L$3;
        r5 = (java.lang.Throwable) r5;
        r6 = r0.L$2;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r0.L$1;
        r7 = (kotlin.jvm.functions.Function2) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x0047 }
        goto L_0x00c7;
    L_0x0047:
        r10 = move-exception;
        r11 = r10;
        r10 = r6;
        goto L_0x00ec;
    L_0x004c:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x0054:
        r10 = r0.L$5;
        r10 = (kotlinx.coroutines.channels.ChannelIterator) r10;
        r11 = r0.L$4;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r2 = r0.L$3;
        r2 = (java.lang.Throwable) r2;
        r5 = r0.L$2;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$1;
        r6 = (kotlin.jvm.functions.Function2) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r12);	 Catch:{ all -> 0x0073 }
        r9 = r6;
        r6 = r11;
        r11 = r9;
        goto L_0x009a;
    L_0x0073:
        r10 = move-exception;
        r11 = r10;
        r10 = r5;
        goto L_0x00ec;
    L_0x0078:
        kotlin.ResultKt.throwOnFailure(r12);
        r2 = 0;
        r12 = r10.iterator();	 Catch:{ all -> 0x00eb }
        r0.L$0 = r10;	 Catch:{ all -> 0x00eb }
        r0.L$1 = r11;	 Catch:{ all -> 0x00eb }
        r0.L$2 = r10;	 Catch:{ all -> 0x00eb }
        r0.L$3 = r2;	 Catch:{ all -> 0x00eb }
        r0.L$4 = r10;	 Catch:{ all -> 0x00eb }
        r0.L$5 = r12;	 Catch:{ all -> 0x00eb }
        r0.label = r4;	 Catch:{ all -> 0x00eb }
        r5 = r12.hasNext(r0);	 Catch:{ all -> 0x00eb }
        if (r5 != r1) goto L_0x0095;
    L_0x0094:
        return r1;
    L_0x0095:
        r6 = r10;
        r7 = r6;
        r10 = r12;
        r12 = r5;
        r5 = r7;
    L_0x009a:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x0073 }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x0073 }
        if (r12 == 0) goto L_0x00e3;	 Catch:{ all -> 0x0073 }
    L_0x00a2:
        r12 = r10.next();	 Catch:{ all -> 0x0073 }
        r8 = r7;
        r7 = r11;
        r11 = r10;
        r10 = r5;
        r5 = r2;
        r2 = r6;
    L_0x00ac:
        r0.L$0 = r8;	 Catch:{ all -> 0x00eb }
        r0.L$1 = r7;	 Catch:{ all -> 0x00eb }
        r0.L$2 = r10;	 Catch:{ all -> 0x00eb }
        r0.L$3 = r5;	 Catch:{ all -> 0x00eb }
        r0.L$4 = r2;	 Catch:{ all -> 0x00eb }
        r0.L$5 = r11;	 Catch:{ all -> 0x00eb }
        r0.L$6 = r12;	 Catch:{ all -> 0x00eb }
        r0.label = r3;	 Catch:{ all -> 0x00eb }
        r6 = r11.hasNext(r0);	 Catch:{ all -> 0x00eb }
        if (r6 != r1) goto L_0x00c3;
    L_0x00c2:
        return r1;
    L_0x00c3:
        r9 = r6;
        r6 = r10;
        r10 = r12;
        r12 = r9;
    L_0x00c7:
        r12 = (java.lang.Boolean) r12;	 Catch:{ all -> 0x0047 }
        r12 = r12.booleanValue();	 Catch:{ all -> 0x0047 }
        if (r12 == 0) goto L_0x00d9;	 Catch:{ all -> 0x0047 }
    L_0x00cf:
        r12 = r11.next();	 Catch:{ all -> 0x0047 }
        r12 = r7.invoke(r10, r12);	 Catch:{ all -> 0x0047 }
        r10 = r6;
        goto L_0x00ac;
    L_0x00d9:
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        return r10;
    L_0x00e3:
        r10 = new java.lang.UnsupportedOperationException;	 Catch:{ all -> 0x0073 }
        r11 = "Empty channel can't be reduced.";	 Catch:{ all -> 0x0073 }
        r10.<init>(r11);	 Catch:{ all -> 0x0073 }
        throw r10;	 Catch:{ all -> 0x0073 }
    L_0x00eb:
        r11 = move-exception;
    L_0x00ec:
        throw r11;	 Catch:{ all -> 0x00ed }
    L_0x00ed:
        r12 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r10, r11);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x00f9;
    L_0x00f8:
        throw r12;
    L_0x00f9:
        goto L_0x00f8;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.reduce(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object reduce$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = 1;
        r1 = r5.iterator();	 Catch:{ all -> 0x004b }
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x004b }
        r3 = r1.hasNext(r7);	 Catch:{ all -> 0x004b }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x004b }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x004b }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x004b }
        if (r3 == 0) goto L_0x0043;
    L_0x0018:
        r3 = r1.next();	 Catch:{ all -> 0x004b }
    L_0x001c:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x004b }
        r4 = r1.hasNext(r7);	 Catch:{ all -> 0x004b }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x004b }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x004b }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x004b }
        if (r4 == 0) goto L_0x0037;
    L_0x002e:
        r4 = r1.next();	 Catch:{ all -> 0x004b }
        r3 = r6.invoke(r3, r4);	 Catch:{ all -> 0x004b }
        goto L_0x001c;
    L_0x0037:
        r6 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r6);
        r7 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r6);
        return r3;
    L_0x0043:
        r6 = new java.lang.UnsupportedOperationException;	 Catch:{ all -> 0x004b }
        r7 = "Empty channel can't be reduced.";
        r6.<init>(r7);	 Catch:{ all -> 0x004b }
        throw r6;	 Catch:{ all -> 0x004b }
    L_0x004b:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x004d }
    L_0x004d:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0059;
    L_0x0058:
        throw r7;
    L_0x0059:
        goto L_0x0058;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.reduce$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <S, E extends S> java.lang.Object reduceIndexed(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super S, ? super E, ? extends S> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super S> r14) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r14 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$reduceIndexed$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r14;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$reduceIndexed$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$reduceIndexed$1;
        r0.<init>(r14);
    L_0x0018:
        r14 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 2;
        r4 = 1;
        if (r2 == 0) goto L_0x007a;
    L_0x0024:
        if (r2 == r4) goto L_0x0056;
    L_0x0026:
        if (r2 != r3) goto L_0x004e;
    L_0x0028:
        r12 = r0.L$6;
        r13 = r0.I$0;
        r2 = r0.L$5;
        r2 = (kotlinx.coroutines.channels.ChannelIterator) r2;
        r5 = r0.L$4;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$3;
        r6 = (java.lang.Throwable) r6;
        r7 = r0.L$2;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r0.L$1;
        r8 = (kotlin.jvm.functions.Function3) r8;
        r9 = r0.L$0;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        kotlin.ResultKt.throwOnFailure(r14);	 Catch:{ all -> 0x0049 }
        goto L_0x00cd;
    L_0x0049:
        r12 = move-exception;
        r13 = r12;
        r12 = r7;
        goto L_0x00f8;
    L_0x004e:
        r12 = new java.lang.IllegalStateException;
        r13 = "call to 'resume' before 'invoke' with coroutine";
        r12.<init>(r13);
        throw r12;
    L_0x0056:
        r12 = r0.L$5;
        r12 = (kotlinx.coroutines.channels.ChannelIterator) r12;
        r13 = r0.L$4;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        r2 = r0.L$3;
        r2 = (java.lang.Throwable) r2;
        r5 = r0.L$2;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$1;
        r6 = (kotlin.jvm.functions.Function3) r6;
        r7 = r0.L$0;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        kotlin.ResultKt.throwOnFailure(r14);	 Catch:{ all -> 0x0075 }
        r11 = r6;
        r6 = r13;
        r13 = r11;
        goto L_0x009c;
    L_0x0075:
        r12 = move-exception;
        r13 = r12;
        r12 = r5;
        goto L_0x00f8;
    L_0x007a:
        kotlin.ResultKt.throwOnFailure(r14);
        r2 = 0;
        r14 = r12.iterator();	 Catch:{ all -> 0x00f7 }
        r0.L$0 = r12;	 Catch:{ all -> 0x00f7 }
        r0.L$1 = r13;	 Catch:{ all -> 0x00f7 }
        r0.L$2 = r12;	 Catch:{ all -> 0x00f7 }
        r0.L$3 = r2;	 Catch:{ all -> 0x00f7 }
        r0.L$4 = r12;	 Catch:{ all -> 0x00f7 }
        r0.L$5 = r14;	 Catch:{ all -> 0x00f7 }
        r0.label = r4;	 Catch:{ all -> 0x00f7 }
        r5 = r14.hasNext(r0);	 Catch:{ all -> 0x00f7 }
        if (r5 != r1) goto L_0x0097;
    L_0x0096:
        return r1;
    L_0x0097:
        r6 = r12;
        r7 = r6;
        r12 = r14;
        r14 = r5;
        r5 = r7;
    L_0x009c:
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x0075 }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x0075 }
        if (r14 == 0) goto L_0x00ef;	 Catch:{ all -> 0x0075 }
    L_0x00a4:
        r14 = r12.next();	 Catch:{ all -> 0x0075 }
        r8 = r13;
        r9 = r7;
        r13 = 1;
        r11 = r2;
        r2 = r12;
        r12 = r5;
        r5 = r6;
        r6 = r11;
    L_0x00b0:
        r0.L$0 = r9;	 Catch:{ all -> 0x00f7 }
        r0.L$1 = r8;	 Catch:{ all -> 0x00f7 }
        r0.L$2 = r12;	 Catch:{ all -> 0x00f7 }
        r0.L$3 = r6;	 Catch:{ all -> 0x00f7 }
        r0.L$4 = r5;	 Catch:{ all -> 0x00f7 }
        r0.L$5 = r2;	 Catch:{ all -> 0x00f7 }
        r0.I$0 = r13;	 Catch:{ all -> 0x00f7 }
        r0.L$6 = r14;	 Catch:{ all -> 0x00f7 }
        r0.label = r3;	 Catch:{ all -> 0x00f7 }
        r7 = r2.hasNext(r0);	 Catch:{ all -> 0x00f7 }
        if (r7 != r1) goto L_0x00c9;
    L_0x00c8:
        return r1;
    L_0x00c9:
        r11 = r7;
        r7 = r12;
        r12 = r14;
        r14 = r11;
    L_0x00cd:
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x0049 }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x0049 }
        if (r14 == 0) goto L_0x00e5;	 Catch:{ all -> 0x0049 }
    L_0x00d5:
        r14 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r13);	 Catch:{ all -> 0x0049 }
        r13 = r13 + 1;	 Catch:{ all -> 0x0049 }
        r10 = r2.next();	 Catch:{ all -> 0x0049 }
        r14 = r8.invoke(r14, r12, r10);	 Catch:{ all -> 0x0049 }
        r12 = r7;
        goto L_0x00b0;
    L_0x00e5:
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        return r12;
    L_0x00ef:
        r12 = new java.lang.UnsupportedOperationException;	 Catch:{ all -> 0x0075 }
        r13 = "Empty channel can't be reduced.";	 Catch:{ all -> 0x0075 }
        r12.<init>(r13);	 Catch:{ all -> 0x0075 }
        throw r12;	 Catch:{ all -> 0x0075 }
    L_0x00f7:
        r13 = move-exception;
    L_0x00f8:
        throw r13;	 Catch:{ all -> 0x00f9 }
    L_0x00f9:
        r14 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r12, r13);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x0105;
    L_0x0104:
        throw r14;
    L_0x0105:
        goto L_0x0104;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.reduceIndexed(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object reduceIndexed$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r7, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3 r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r9) {
        /*
        r0 = 1;
        r1 = r7.iterator();	 Catch:{ all -> 0x0052 }
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0052 }
        r3 = r1.hasNext(r9);	 Catch:{ all -> 0x0052 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0052 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x0052 }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x0052 }
        if (r3 == 0) goto L_0x004a;
    L_0x0018:
        r3 = r1.next();	 Catch:{ all -> 0x0052 }
        r4 = 1;
    L_0x001d:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0052 }
        r5 = r1.hasNext(r9);	 Catch:{ all -> 0x0052 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0052 }
        r5 = (java.lang.Boolean) r5;	 Catch:{ all -> 0x0052 }
        r5 = r5.booleanValue();	 Catch:{ all -> 0x0052 }
        if (r5 == 0) goto L_0x003e;
    L_0x002f:
        r5 = java.lang.Integer.valueOf(r4);	 Catch:{ all -> 0x0052 }
        r4 = r4 + 1;
        r6 = r1.next();	 Catch:{ all -> 0x0052 }
        r3 = r8.invoke(r5, r3, r6);	 Catch:{ all -> 0x0052 }
        goto L_0x001d;
    L_0x003e:
        r8 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r8);
        r9 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r9);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r8);
        return r3;
    L_0x004a:
        r8 = new java.lang.UnsupportedOperationException;	 Catch:{ all -> 0x0052 }
        r9 = "Empty channel can't be reduced.";
        r8.<init>(r9);	 Catch:{ all -> 0x0052 }
        throw r8;	 Catch:{ all -> 0x0052 }
    L_0x0052:
        r8 = move-exception;
        throw r8;	 Catch:{ all -> 0x0054 }
    L_0x0054:
        r9 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r8);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0060;
    L_0x005f:
        throw r9;
    L_0x0060:
        goto L_0x005f;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.reduceIndexed$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object sumBy(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Integer> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Integer> r14) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r14 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$sumBy$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r14;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$sumBy$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$sumBy$1;
        r0.<init>(r14);
    L_0x0018:
        r14 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x005d;
    L_0x0023:
        if (r2 != r3) goto L_0x0055;
    L_0x0025:
        r12 = r0.L$7;
        r12 = (kotlinx.coroutines.channels.ChannelIterator) r12;
        r13 = r0.L$6;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        r2 = r0.L$5;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$4;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$2;
        r6 = (kotlin.jvm.internal.Ref.IntRef) r6;
        r7 = r0.L$1;
        r7 = (kotlin.jvm.functions.Function1) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        kotlin.ResultKt.throwOnFailure(r14);	 Catch:{ all -> 0x0051 }
        r10 = r5;
        r5 = r13;
        r13 = r8;
        r8 = r1;
        r1 = r10;
        r11 = r4;
        r4 = r2;
        r2 = r11;
        goto L_0x0093;
    L_0x0051:
        r12 = move-exception;
        r2 = r4;
        goto L_0x00c8;
    L_0x0055:
        r12 = new java.lang.IllegalStateException;
        r13 = "call to 'resume' before 'invoke' with coroutine";
        r12.<init>(r13);
        throw r12;
    L_0x005d:
        kotlin.ResultKt.throwOnFailure(r14);
        r14 = new kotlin.jvm.internal.Ref$IntRef;
        r14.<init>();
        r2 = 0;
        r14.element = r2;
        r2 = 0;
        r4 = r12.iterator();	 Catch:{ all -> 0x00c5 }
        r5 = r12;
        r6 = r14;
        r7 = r1;
        r1 = r5;
        r14 = r13;
        r12 = r4;
        r13 = r1;
        r4 = r2;
        r2 = r13;
    L_0x0076:
        r0.L$0 = r13;	 Catch:{ all -> 0x00c3 }
        r0.L$1 = r14;	 Catch:{ all -> 0x00c3 }
        r0.L$2 = r6;	 Catch:{ all -> 0x00c3 }
        r0.L$3 = r1;	 Catch:{ all -> 0x00c3 }
        r0.L$4 = r2;	 Catch:{ all -> 0x00c3 }
        r0.L$5 = r4;	 Catch:{ all -> 0x00c3 }
        r0.L$6 = r5;	 Catch:{ all -> 0x00c3 }
        r0.L$7 = r12;	 Catch:{ all -> 0x00c3 }
        r0.label = r3;	 Catch:{ all -> 0x00c3 }
        r8 = r12.hasNext(r0);	 Catch:{ all -> 0x00c3 }
        if (r8 != r7) goto L_0x008f;	 Catch:{ all -> 0x00c3 }
    L_0x008e:
        return r7;	 Catch:{ all -> 0x00c3 }
    L_0x008f:
        r10 = r7;	 Catch:{ all -> 0x00c3 }
        r7 = r14;	 Catch:{ all -> 0x00c3 }
        r14 = r8;	 Catch:{ all -> 0x00c3 }
        r8 = r10;	 Catch:{ all -> 0x00c3 }
    L_0x0093:
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x00c3 }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x00c3 }
        if (r14 == 0) goto L_0x00b1;	 Catch:{ all -> 0x00c3 }
    L_0x009b:
        r14 = r12.next();	 Catch:{ all -> 0x00c3 }
        r9 = r6.element;	 Catch:{ all -> 0x00c3 }
        r14 = r7.invoke(r14);	 Catch:{ all -> 0x00c3 }
        r14 = (java.lang.Number) r14;	 Catch:{ all -> 0x00c3 }
        r14 = r14.intValue();	 Catch:{ all -> 0x00c3 }
        r9 = r9 + r14;	 Catch:{ all -> 0x00c3 }
        r6.element = r9;	 Catch:{ all -> 0x00c3 }
        r14 = r7;	 Catch:{ all -> 0x00c3 }
        r7 = r8;	 Catch:{ all -> 0x00c3 }
        goto L_0x0076;	 Catch:{ all -> 0x00c3 }
    L_0x00b1:
        r12 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00c3 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        r12 = r6.element;
        r12 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r12);
        return r12;
    L_0x00c3:
        r12 = move-exception;
        goto L_0x00c8;
    L_0x00c5:
        r13 = move-exception;
        r2 = r12;
        r12 = r13;
    L_0x00c8:
        throw r12;	 Catch:{ all -> 0x00c9 }
    L_0x00c9:
        r13 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r12);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00d5;
    L_0x00d4:
        throw r13;
    L_0x00d5:
        goto L_0x00d4;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.sumBy(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object sumByDouble(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r19, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Double> r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Double> r21) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r21;
        r1 = r0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$sumByDouble$1;
        if (r1 == 0) goto L_0x0015;
    L_0x0006:
        r1 = r0;
        r1 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$sumByDouble$1) r1;
        r2 = r1.label;
        r3 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r4 = r2 & r3;
        if (r4 == 0) goto L_0x0015;
    L_0x0011:
        r2 = r2 - r3;
        r1.label = r2;
        goto L_0x001a;
    L_0x0015:
        r1 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$sumByDouble$1;
        r1.<init>(r0);
    L_0x001a:
        r0 = r1.result;
        r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r3 = r1.label;
        r4 = 1;
        if (r3 == 0) goto L_0x0067;
    L_0x0025:
        if (r3 != r4) goto L_0x005f;
    L_0x0027:
        r3 = r1.L$7;
        r3 = (kotlinx.coroutines.channels.ChannelIterator) r3;
        r5 = r1.L$6;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r1.L$5;
        r6 = (java.lang.Throwable) r6;
        r7 = r1.L$4;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r1.L$3;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$2;
        r9 = (kotlin.jvm.internal.Ref.DoubleRef) r9;
        r10 = r1.L$1;
        r10 = (kotlin.jvm.functions.Function1) r10;
        r11 = r1.L$0;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        kotlin.ResultKt.throwOnFailure(r0);	 Catch:{ all -> 0x005a }
        r16 = r10;
        r10 = r2;
        r2 = r16;
        r17 = r8;
        r8 = r5;
        r5 = r17;
        r18 = r7;
        r7 = r6;
        r6 = r18;
        goto L_0x00a1;
    L_0x005a:
        r0 = move-exception;
        r1 = r0;
        r6 = r7;
        goto L_0x00d6;
    L_0x005f:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x0067:
        kotlin.ResultKt.throwOnFailure(r0);
        r0 = new kotlin.jvm.internal.Ref$DoubleRef;
        r0.<init>();
        r5 = 0;
        r0.element = r5;
        r3 = 0;
        r5 = r19.iterator();	 Catch:{ all -> 0x00d2 }
        r6 = r19;
        r8 = r6;
        r9 = r0;
        r10 = r2;
        r7 = r3;
        r3 = r5;
        r0 = r8;
        r5 = r0;
        r2 = r20;
    L_0x0083:
        r1.L$0 = r0;	 Catch:{ all -> 0x00d0 }
        r1.L$1 = r2;	 Catch:{ all -> 0x00d0 }
        r1.L$2 = r9;	 Catch:{ all -> 0x00d0 }
        r1.L$3 = r5;	 Catch:{ all -> 0x00d0 }
        r1.L$4 = r6;	 Catch:{ all -> 0x00d0 }
        r1.L$5 = r7;	 Catch:{ all -> 0x00d0 }
        r1.L$6 = r8;	 Catch:{ all -> 0x00d0 }
        r1.L$7 = r3;	 Catch:{ all -> 0x00d0 }
        r1.label = r4;	 Catch:{ all -> 0x00d0 }
        r11 = r3.hasNext(r1);	 Catch:{ all -> 0x00d0 }
        if (r11 != r10) goto L_0x009c;	 Catch:{ all -> 0x00d0 }
    L_0x009b:
        return r10;	 Catch:{ all -> 0x00d0 }
    L_0x009c:
        r16 = r11;	 Catch:{ all -> 0x00d0 }
        r11 = r0;	 Catch:{ all -> 0x00d0 }
        r0 = r16;	 Catch:{ all -> 0x00d0 }
    L_0x00a1:
        r0 = (java.lang.Boolean) r0;	 Catch:{ all -> 0x00d0 }
        r0 = r0.booleanValue();	 Catch:{ all -> 0x00d0 }
        if (r0 == 0) goto L_0x00be;	 Catch:{ all -> 0x00d0 }
    L_0x00a9:
        r0 = r3.next();	 Catch:{ all -> 0x00d0 }
        r12 = r9.element;	 Catch:{ all -> 0x00d0 }
        r0 = r2.invoke(r0);	 Catch:{ all -> 0x00d0 }
        r0 = (java.lang.Number) r0;	 Catch:{ all -> 0x00d0 }
        r14 = r0.doubleValue();	 Catch:{ all -> 0x00d0 }
        r12 = r12 + r14;	 Catch:{ all -> 0x00d0 }
        r9.element = r12;	 Catch:{ all -> 0x00d0 }
        r0 = r11;	 Catch:{ all -> 0x00d0 }
        goto L_0x0083;	 Catch:{ all -> 0x00d0 }
    L_0x00be:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00d0 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        r0 = r9.element;
        r0 = kotlin.coroutines.jvm.internal.Boxing.boxDouble(r0);
        return r0;
    L_0x00d0:
        r0 = move-exception;
        goto L_0x00d5;
    L_0x00d2:
        r0 = move-exception;
        r6 = r19;
    L_0x00d5:
        r1 = r0;
    L_0x00d6:
        throw r1;	 Catch:{ all -> 0x00d7 }
    L_0x00d7:
        r0 = move-exception;
        r2 = r0;
        kotlin.jvm.internal.InlineMarker.finallyStart(r4);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r1);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r4);
        goto L_0x00e4;
    L_0x00e3:
        throw r2;
    L_0x00e4:
        goto L_0x00e3;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.sumByDouble(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E> ReceiveChannel<E> requireNoNulls(@NotNull ReceiveChannel<? extends E> receiveChannel) {
        return map$default(receiveChannel, null, new ChannelsKt__Channels_commonKt$requireNoNulls$1(receiveChannel, null), 1, null);
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    public static final <E> java.lang.Object partition(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel<? extends E> r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Pair<? extends java.util.List<? extends E>, ? extends java.util.List<? extends E>>> r15) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r15 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$partition$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r15;
        r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$partition$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$partition$1;
        r0.<init>(r15);
    L_0x0018:
        r15 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0061;
    L_0x0023:
        if (r2 != r3) goto L_0x0059;
    L_0x0025:
        r13 = r0.L$8;
        r13 = (kotlinx.coroutines.channels.ChannelIterator) r13;
        r14 = r0.L$7;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        r2 = r0.L$6;
        r2 = (java.lang.Throwable) r2;
        r4 = r0.L$5;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r0.L$4;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r0.L$3;
        r6 = (java.util.ArrayList) r6;
        r7 = r0.L$2;
        r7 = (java.util.ArrayList) r7;
        r8 = r0.L$1;
        r8 = (kotlin.jvm.functions.Function1) r8;
        r9 = r0.L$0;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        kotlin.ResultKt.throwOnFailure(r15);	 Catch:{ all -> 0x0055 }
        r11 = r5;
        r5 = r14;
        r14 = r9;
        r9 = r1;
        r1 = r11;
        r12 = r4;
        r4 = r2;
        r2 = r12;
        goto L_0x009b;
    L_0x0055:
        r13 = move-exception;
        r2 = r4;
        goto L_0x00d3;
    L_0x0059:
        r13 = new java.lang.IllegalStateException;
        r14 = "call to 'resume' before 'invoke' with coroutine";
        r13.<init>(r14);
        throw r13;
    L_0x0061:
        kotlin.ResultKt.throwOnFailure(r15);
        r15 = new java.util.ArrayList;
        r15.<init>();
        r2 = new java.util.ArrayList;
        r2.<init>();
        r4 = 0;
        r5 = r13.iterator();	 Catch:{ all -> 0x00d0 }
        r7 = r15;
        r8 = r1;
        r6 = r2;
        r1 = r13;
        r2 = r1;
        r15 = r14;
        r14 = r2;
        r13 = r5;
        r5 = r14;
    L_0x007c:
        r0.L$0 = r14;	 Catch:{ all -> 0x00ce }
        r0.L$1 = r15;	 Catch:{ all -> 0x00ce }
        r0.L$2 = r7;	 Catch:{ all -> 0x00ce }
        r0.L$3 = r6;	 Catch:{ all -> 0x00ce }
        r0.L$4 = r1;	 Catch:{ all -> 0x00ce }
        r0.L$5 = r2;	 Catch:{ all -> 0x00ce }
        r0.L$6 = r4;	 Catch:{ all -> 0x00ce }
        r0.L$7 = r5;	 Catch:{ all -> 0x00ce }
        r0.L$8 = r13;	 Catch:{ all -> 0x00ce }
        r0.label = r3;	 Catch:{ all -> 0x00ce }
        r9 = r13.hasNext(r0);	 Catch:{ all -> 0x00ce }
        if (r9 != r8) goto L_0x0097;	 Catch:{ all -> 0x00ce }
    L_0x0096:
        return r8;	 Catch:{ all -> 0x00ce }
    L_0x0097:
        r11 = r8;	 Catch:{ all -> 0x00ce }
        r8 = r15;	 Catch:{ all -> 0x00ce }
        r15 = r9;	 Catch:{ all -> 0x00ce }
        r9 = r11;	 Catch:{ all -> 0x00ce }
    L_0x009b:
        r15 = (java.lang.Boolean) r15;	 Catch:{ all -> 0x00ce }
        r15 = r15.booleanValue();	 Catch:{ all -> 0x00ce }
        if (r15 == 0) goto L_0x00bd;	 Catch:{ all -> 0x00ce }
    L_0x00a3:
        r15 = r13.next();	 Catch:{ all -> 0x00ce }
        r10 = r8.invoke(r15);	 Catch:{ all -> 0x00ce }
        r10 = (java.lang.Boolean) r10;	 Catch:{ all -> 0x00ce }
        r10 = r10.booleanValue();	 Catch:{ all -> 0x00ce }
        if (r10 == 0) goto L_0x00b7;	 Catch:{ all -> 0x00ce }
    L_0x00b3:
        r7.add(r15);	 Catch:{ all -> 0x00ce }
        goto L_0x00ba;	 Catch:{ all -> 0x00ce }
    L_0x00b7:
        r6.add(r15);	 Catch:{ all -> 0x00ce }
    L_0x00ba:
        r15 = r8;	 Catch:{ all -> 0x00ce }
        r8 = r9;	 Catch:{ all -> 0x00ce }
        goto L_0x007c;	 Catch:{ all -> 0x00ce }
    L_0x00bd:
        r13 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00ce }
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        r13 = new kotlin.Pair;
        r13.<init>(r7, r6);
        return r13;
    L_0x00ce:
        r13 = move-exception;
        goto L_0x00d3;
    L_0x00d0:
        r14 = move-exception;
        r2 = r13;
        r13 = r14;
    L_0x00d3:
        throw r13;	 Catch:{ all -> 0x00d4 }
    L_0x00d4:
        r14 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r3);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r2, r13);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r3);
        goto L_0x00e0;
    L_0x00df:
        throw r14;
    L_0x00e0:
        goto L_0x00df;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.partition(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object partition$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
        /*
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = new java.util.ArrayList;
        r1.<init>();
        r2 = 1;
        r3 = r6.iterator();	 Catch:{ all -> 0x004c }
    L_0x000f:
        r4 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r4);	 Catch:{ all -> 0x004c }
        r4 = r3.hasNext(r8);	 Catch:{ all -> 0x004c }
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x004c }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x004c }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x004c }
        if (r4 == 0) goto L_0x003a;
    L_0x0022:
        r4 = r3.next();	 Catch:{ all -> 0x004c }
        r5 = r7.invoke(r4);	 Catch:{ all -> 0x004c }
        r5 = (java.lang.Boolean) r5;	 Catch:{ all -> 0x004c }
        r5 = r5.booleanValue();	 Catch:{ all -> 0x004c }
        if (r5 == 0) goto L_0x0036;
    L_0x0032:
        r0.add(r4);	 Catch:{ all -> 0x004c }
        goto L_0x000f;
    L_0x0036:
        r1.add(r4);	 Catch:{ all -> 0x004c }
        goto L_0x000f;
    L_0x003a:
        r7 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x004c }
        kotlin.jvm.internal.InlineMarker.finallyStart(r2);
        r7 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r2);
        r6 = new kotlin.Pair;
        r6.<init>(r0, r1);
        return r6;
    L_0x004c:
        r7 = move-exception;
        throw r7;	 Catch:{ all -> 0x004e }
    L_0x004e:
        r8 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r2);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r2);
        goto L_0x005a;
    L_0x0059:
        throw r8;
    L_0x005a:
        goto L_0x0059;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.partition$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E, R> ReceiveChannel<Pair<E, R>> zip(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull ReceiveChannel<? extends R> receiveChannel2) {
        return zip$default(receiveChannel, receiveChannel2, null, ChannelsKt__Channels_commonKt$zip$1.INSTANCE, 2, null);
    }

    public static /* synthetic */ ReceiveChannel zip$default(ReceiveChannel receiveChannel, ReceiveChannel receiveChannel2, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.zip(receiveChannel, receiveChannel2, coroutineContext, function2);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    public static final <E, R, V> ReceiveChannel<V> zip(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull ReceiveChannel<? extends R> receiveChannel2, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super R, ? extends V> function2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumesAll(receiveChannel, receiveChannel2), new ChannelsKt__Channels_commonKt$zip$2(receiveChannel, receiveChannel2, function2, null), 6, null);
    }

    @Nullable
    @ObsoleteCoroutinesApi
    private static final Object consumeEach$$forInline(@NotNull BroadcastChannel broadcastChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        ReceiveChannel openSubscription = broadcastChannel.openSubscription();
        try {
            ChannelIterator it = openSubscription.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it.hasNext(continuation);
                InlineMarker.mark(1);
                if (!((Boolean) hasNext).booleanValue()) {
                    break;
                }
                function1.invoke(it.next());
            }
            function1 = Unit.INSTANCE;
            return function1;
        } finally {
            InlineMarker.finallyStart(1);
            DefaultImpls.cancel$default(openSubscription, null, 1, null);
            InlineMarker.finallyEnd(1);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object consumeEachIndexed$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r7, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r9) {
        /*
        r0 = 1;
        r1 = r7.iterator();	 Catch:{ all -> 0x0038 }
        r2 = 0;
        r3 = 0;
    L_0x0007:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0038 }
        r4 = r1.hasNext(r9);	 Catch:{ all -> 0x0038 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0038 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x0038 }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x0038 }
        if (r4 == 0) goto L_0x0029;
    L_0x0019:
        r4 = r1.next();	 Catch:{ all -> 0x0038 }
        r5 = new kotlin.collections.IndexedValue;	 Catch:{ all -> 0x0038 }
        r6 = r3 + 1;
        r5.<init>(r3, r4);	 Catch:{ all -> 0x0038 }
        r8.invoke(r5);	 Catch:{ all -> 0x0038 }
        r3 = r6;
        goto L_0x0007;
    L_0x0029:
        r8 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0038 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r8 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r8);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        r7 = kotlin.Unit.INSTANCE;
        return r7;
    L_0x0038:
        r8 = move-exception;
        throw r8;	 Catch:{ all -> 0x003a }
    L_0x003a:
        r9 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r8);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0046;
    L_0x0045:
        throw r9;
    L_0x0046:
        goto L_0x0045;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.consumeEachIndexed$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object find$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = 1;
        r1 = r5.iterator();	 Catch:{ all -> 0x0041 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0041 }
        r2 = r1.hasNext(r7);	 Catch:{ all -> 0x0041 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0041 }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x0041 }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x0041 }
        r3 = 0;
        if (r2 == 0) goto L_0x0034;
    L_0x0019:
        r2 = r1.next();	 Catch:{ all -> 0x0041 }
        r4 = r6.invoke(r2);	 Catch:{ all -> 0x0041 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x0041 }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x0041 }
        if (r4 == 0) goto L_0x0005;
    L_0x0029:
        r6 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r6);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r6);
        goto L_0x0040;
    L_0x0034:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0041 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        r2 = r3;
    L_0x0040:
        return r2;
    L_0x0041:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x0043 }
    L_0x0043:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x004f;
    L_0x004e:
        throw r7;
    L_0x004f:
        goto L_0x004e;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.find$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object findLast$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
        /*
        r0 = 1;
        r1 = r6.iterator();	 Catch:{ all -> 0x0038 }
        r2 = 0;
        r3 = r2;
    L_0x0007:
        r4 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r4);	 Catch:{ all -> 0x0038 }
        r4 = r1.hasNext(r8);	 Catch:{ all -> 0x0038 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0038 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x0038 }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x0038 }
        if (r4 == 0) goto L_0x002c;
    L_0x001a:
        r4 = r1.next();	 Catch:{ all -> 0x0038 }
        r5 = r7.invoke(r4);	 Catch:{ all -> 0x0038 }
        r5 = (java.lang.Boolean) r5;	 Catch:{ all -> 0x0038 }
        r5 = r5.booleanValue();	 Catch:{ all -> 0x0038 }
        if (r5 == 0) goto L_0x0007;
    L_0x002a:
        r3 = r4;
        goto L_0x0007;
    L_0x002c:
        r7 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0038 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r2);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r3;
    L_0x0038:
        r7 = move-exception;
        throw r7;	 Catch:{ all -> 0x003a }
    L_0x003a:
        r8 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0046;
    L_0x0045:
        throw r8;
    L_0x0046:
        goto L_0x0045;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.findLast$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object first$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = 1;
        r1 = r5.iterator();	 Catch:{ all -> 0x0047 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0047 }
        r2 = r1.hasNext(r7);	 Catch:{ all -> 0x0047 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0047 }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x0047 }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x0047 }
        r3 = 0;
        if (r2 == 0) goto L_0x0034;
    L_0x0019:
        r2 = r1.next();	 Catch:{ all -> 0x0047 }
        r4 = r6.invoke(r2);	 Catch:{ all -> 0x0047 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x0047 }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x0047 }
        if (r4 == 0) goto L_0x0005;
    L_0x0029:
        r6 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r6);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r6);
        return r2;
    L_0x0034:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0047 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        r5 = new java.util.NoSuchElementException;
        r6 = "ReceiveChannel contains no element matching the predicate.";
        r5.<init>(r6);
        throw r5;
    L_0x0047:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x0049 }
    L_0x0049:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0055;
    L_0x0054:
        throw r7;
    L_0x0055:
        goto L_0x0054;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.first$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object firstOrNull$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = 1;
        r1 = r5.iterator();	 Catch:{ all -> 0x0040 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0040 }
        r2 = r1.hasNext(r7);	 Catch:{ all -> 0x0040 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0040 }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x0040 }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x0040 }
        r3 = 0;
        if (r2 == 0) goto L_0x0034;
    L_0x0019:
        r2 = r1.next();	 Catch:{ all -> 0x0040 }
        r4 = r6.invoke(r2);	 Catch:{ all -> 0x0040 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x0040 }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x0040 }
        if (r4 == 0) goto L_0x0005;
    L_0x0029:
        r6 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r6);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r6);
        return r2;
    L_0x0034:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0040 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r3;
    L_0x0040:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x0042 }
    L_0x0042:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x004e;
    L_0x004d:
        throw r7;
    L_0x004e:
        goto L_0x004d;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.firstOrNull$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object indexOfFirst$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
        /*
        r0 = 1;
        r1 = r6.iterator();	 Catch:{ all -> 0x004d }
        r2 = 0;
        r3 = 0;
    L_0x0007:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x004d }
        r4 = r1.hasNext(r8);	 Catch:{ all -> 0x004d }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x004d }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x004d }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x004d }
        r5 = 0;
        if (r4 == 0) goto L_0x003c;
    L_0x001a:
        r4 = r1.next();	 Catch:{ all -> 0x004d }
        r4 = r7.invoke(r4);	 Catch:{ all -> 0x004d }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x004d }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x004d }
        if (r4 == 0) goto L_0x0039;
    L_0x002a:
        r7 = java.lang.Integer.valueOf(r3);	 Catch:{ all -> 0x004d }
        r8 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r8);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r8);
        return r7;
    L_0x0039:
        r3 = r3 + 1;
        goto L_0x0007;
    L_0x003c:
        r7 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x004d }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        r6 = -1;
        r6 = java.lang.Integer.valueOf(r6);
        return r6;
    L_0x004d:
        r7 = move-exception;
        throw r7;	 Catch:{ all -> 0x004f }
    L_0x004f:
        r8 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x005b;
    L_0x005a:
        throw r8;
    L_0x005b:
        goto L_0x005a;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.indexOfFirst$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object indexOfLast$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
        /*
        r0 = 1;
        r1 = r6.iterator();	 Catch:{ all -> 0x003f }
        r2 = 0;
        r3 = -1;
        r4 = 0;
    L_0x0008:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x003f }
        r5 = r1.hasNext(r8);	 Catch:{ all -> 0x003f }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x003f }
        r5 = (java.lang.Boolean) r5;	 Catch:{ all -> 0x003f }
        r5 = r5.booleanValue();	 Catch:{ all -> 0x003f }
        if (r5 == 0) goto L_0x002e;
    L_0x001a:
        r5 = r1.next();	 Catch:{ all -> 0x003f }
        r5 = r7.invoke(r5);	 Catch:{ all -> 0x003f }
        r5 = (java.lang.Boolean) r5;	 Catch:{ all -> 0x003f }
        r5 = r5.booleanValue();	 Catch:{ all -> 0x003f }
        if (r5 == 0) goto L_0x002b;
    L_0x002a:
        r3 = r4;
    L_0x002b:
        r4 = r4 + 1;
        goto L_0x0008;
    L_0x002e:
        r7 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x003f }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r7 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        r6 = java.lang.Integer.valueOf(r3);
        return r6;
    L_0x003f:
        r7 = move-exception;
        throw r7;	 Catch:{ all -> 0x0041 }
    L_0x0041:
        r8 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x004d;
    L_0x004c:
        throw r8;
    L_0x004d:
        goto L_0x004c;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.indexOfLast$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object last$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r10) {
        /*
        r0 = 1;
        r1 = r8.iterator();	 Catch:{ all -> 0x0044 }
        r2 = 0;
        r3 = 0;
        r5 = r3;
        r4 = 0;
    L_0x0009:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0044 }
        r6 = r1.hasNext(r10);	 Catch:{ all -> 0x0044 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0044 }
        r6 = (java.lang.Boolean) r6;	 Catch:{ all -> 0x0044 }
        r6 = r6.booleanValue();	 Catch:{ all -> 0x0044 }
        if (r6 == 0) goto L_0x002e;
    L_0x001b:
        r6 = r1.next();	 Catch:{ all -> 0x0044 }
        r7 = r9.invoke(r6);	 Catch:{ all -> 0x0044 }
        r7 = (java.lang.Boolean) r7;	 Catch:{ all -> 0x0044 }
        r7 = r7.booleanValue();	 Catch:{ all -> 0x0044 }
        if (r7 == 0) goto L_0x0009;
    L_0x002b:
        r5 = r6;
        r4 = 1;
        goto L_0x0009;
    L_0x002e:
        r9 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0044 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        if (r4 == 0) goto L_0x003c;
    L_0x003b:
        return r5;
    L_0x003c:
        r8 = new java.util.NoSuchElementException;
        r9 = "ReceiveChannel contains no element matching the predicate.";
        r8.<init>(r9);
        throw r8;
    L_0x0044:
        r9 = move-exception;
        throw r9;	 Catch:{ all -> 0x0046 }
    L_0x0046:
        r10 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r9);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0052;
    L_0x0051:
        throw r10;
    L_0x0052:
        goto L_0x0051;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.last$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object lastOrNull$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
        /*
        r0 = 1;
        r1 = r6.iterator();	 Catch:{ all -> 0x0038 }
        r2 = 0;
        r3 = r2;
    L_0x0007:
        r4 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r4);	 Catch:{ all -> 0x0038 }
        r4 = r1.hasNext(r8);	 Catch:{ all -> 0x0038 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0038 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x0038 }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x0038 }
        if (r4 == 0) goto L_0x002c;
    L_0x001a:
        r4 = r1.next();	 Catch:{ all -> 0x0038 }
        r5 = r7.invoke(r4);	 Catch:{ all -> 0x0038 }
        r5 = (java.lang.Boolean) r5;	 Catch:{ all -> 0x0038 }
        r5 = r5.booleanValue();	 Catch:{ all -> 0x0038 }
        if (r5 == 0) goto L_0x0007;
    L_0x002a:
        r3 = r4;
        goto L_0x0007;
    L_0x002c:
        r7 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0038 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r2);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r3;
    L_0x0038:
        r7 = move-exception;
        throw r7;	 Catch:{ all -> 0x003a }
    L_0x003a:
        r8 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0046;
    L_0x0045:
        throw r8;
    L_0x0046:
        goto L_0x0045;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.lastOrNull$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object single$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r10) {
        /*
        r0 = 1;
        r1 = r8.iterator();	 Catch:{ all -> 0x004e }
        r2 = 0;
        r3 = 0;
        r5 = r3;
        r4 = 0;
    L_0x0009:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x004e }
        r6 = r1.hasNext(r10);	 Catch:{ all -> 0x004e }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x004e }
        r6 = (java.lang.Boolean) r6;	 Catch:{ all -> 0x004e }
        r6 = r6.booleanValue();	 Catch:{ all -> 0x004e }
        if (r6 == 0) goto L_0x0038;
    L_0x001b:
        r6 = r1.next();	 Catch:{ all -> 0x004e }
        r7 = r9.invoke(r6);	 Catch:{ all -> 0x004e }
        r7 = (java.lang.Boolean) r7;	 Catch:{ all -> 0x004e }
        r7 = r7.booleanValue();	 Catch:{ all -> 0x004e }
        if (r7 == 0) goto L_0x0009;
    L_0x002b:
        if (r4 != 0) goto L_0x0030;
    L_0x002d:
        r5 = r6;
        r4 = 1;
        goto L_0x0009;
    L_0x0030:
        r9 = new java.lang.IllegalArgumentException;	 Catch:{ all -> 0x004e }
        r10 = "ReceiveChannel contains more than one matching element.";
        r9.<init>(r10);	 Catch:{ all -> 0x004e }
        throw r9;	 Catch:{ all -> 0x004e }
    L_0x0038:
        r9 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x004e }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        if (r4 == 0) goto L_0x0046;
    L_0x0045:
        return r5;
    L_0x0046:
        r8 = new java.util.NoSuchElementException;
        r9 = "ReceiveChannel contains no element matching the predicate.";
        r8.<init>(r9);
        throw r8;
    L_0x004e:
        r9 = move-exception;
        throw r9;	 Catch:{ all -> 0x0050 }
    L_0x0050:
        r10 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r9);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x005c;
    L_0x005b:
        throw r10;
    L_0x005c:
        goto L_0x005b;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.single$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object singleOrNull$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r10) {
        /*
        r0 = 1;
        r1 = r8.iterator();	 Catch:{ all -> 0x004a }
        r2 = 0;
        r3 = 0;
        r5 = r3;
        r4 = 0;
    L_0x0009:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x004a }
        r6 = r1.hasNext(r10);	 Catch:{ all -> 0x004a }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x004a }
        r6 = (java.lang.Boolean) r6;	 Catch:{ all -> 0x004a }
        r6 = r6.booleanValue();	 Catch:{ all -> 0x004a }
        if (r6 == 0) goto L_0x003b;
    L_0x001b:
        r6 = r1.next();	 Catch:{ all -> 0x004a }
        r7 = r9.invoke(r6);	 Catch:{ all -> 0x004a }
        r7 = (java.lang.Boolean) r7;	 Catch:{ all -> 0x004a }
        r7 = r7.booleanValue();	 Catch:{ all -> 0x004a }
        if (r7 == 0) goto L_0x0009;
    L_0x002b:
        if (r4 == 0) goto L_0x0038;
    L_0x002d:
        r9 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r9);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r9);
        return r3;
    L_0x0038:
        r5 = r6;
        r4 = 1;
        goto L_0x0009;
    L_0x003b:
        r9 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x004a }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r3);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        if (r4 != 0) goto L_0x0049;
    L_0x0048:
        return r3;
    L_0x0049:
        return r5;
    L_0x004a:
        r9 = move-exception;
        throw r9;	 Catch:{ all -> 0x004c }
    L_0x004c:
        r10 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r9);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0058;
    L_0x0057:
        throw r10;
    L_0x0058:
        goto L_0x0057;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.singleOrNull$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object filterIndexedTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r7, @org.jetbrains.annotations.NotNull java.util.Collection r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2 r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r10) {
        /*
        r0 = 1;
        r1 = r7.iterator();	 Catch:{ all -> 0x004e }
        r2 = 0;
        r3 = 0;
    L_0x0007:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x004e }
        r4 = r1.hasNext(r10);	 Catch:{ all -> 0x004e }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x004e }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x004e }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x004e }
        if (r4 == 0) goto L_0x0041;
    L_0x0019:
        r4 = r1.next();	 Catch:{ all -> 0x004e }
        r5 = new kotlin.collections.IndexedValue;	 Catch:{ all -> 0x004e }
        r6 = r3 + 1;
        r5.<init>(r3, r4);	 Catch:{ all -> 0x004e }
        r3 = r5.component1();	 Catch:{ all -> 0x004e }
        r4 = r5.component2();	 Catch:{ all -> 0x004e }
        r3 = java.lang.Integer.valueOf(r3);	 Catch:{ all -> 0x004e }
        r3 = r9.invoke(r3, r4);	 Catch:{ all -> 0x004e }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x004e }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x004e }
        if (r3 == 0) goto L_0x003f;
    L_0x003c:
        r8.add(r4);	 Catch:{ all -> 0x004e }
    L_0x003f:
        r3 = r6;
        goto L_0x0007;
    L_0x0041:
        r9 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x004e }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r9 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r9);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r8;
    L_0x004e:
        r8 = move-exception;
        throw r8;	 Catch:{ all -> 0x0050 }
    L_0x0050:
        r9 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r8);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x005c;
    L_0x005b:
        throw r9;
    L_0x005c:
        goto L_0x005b;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.filterIndexedTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object filterIndexedTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r7, @org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.SendChannel r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2 r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r10) {
        /*
        r0 = 1;
        r1 = r7.iterator();	 Catch:{ all -> 0x0058 }
        r2 = 0;
        r3 = 0;
    L_0x0007:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0058 }
        r4 = r1.hasNext(r10);	 Catch:{ all -> 0x0058 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0058 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x0058 }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x0058 }
        if (r4 == 0) goto L_0x004b;
    L_0x0019:
        r4 = r1.next();	 Catch:{ all -> 0x0058 }
        r5 = new kotlin.collections.IndexedValue;	 Catch:{ all -> 0x0058 }
        r6 = r3 + 1;
        r5.<init>(r3, r4);	 Catch:{ all -> 0x0058 }
        r3 = r5.component1();	 Catch:{ all -> 0x0058 }
        r4 = r5.component2();	 Catch:{ all -> 0x0058 }
        r3 = java.lang.Integer.valueOf(r3);	 Catch:{ all -> 0x0058 }
        r3 = r9.invoke(r3, r4);	 Catch:{ all -> 0x0058 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x0058 }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x0058 }
        if (r3 == 0) goto L_0x0049;
    L_0x003c:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0058 }
        r8.send(r4, r10);	 Catch:{ all -> 0x0058 }
        r3 = 2;
        kotlin.jvm.internal.InlineMarker.mark(r3);	 Catch:{ all -> 0x0058 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0058 }
    L_0x0049:
        r3 = r6;
        goto L_0x0007;
    L_0x004b:
        r9 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0058 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r9 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r9);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r8;
    L_0x0058:
        r8 = move-exception;
        throw r8;	 Catch:{ all -> 0x005a }
    L_0x005a:
        r9 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r8);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0066;
    L_0x0065:
        throw r9;
    L_0x0066:
        goto L_0x0065;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.filterIndexedTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object filterNotTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r4, @org.jetbrains.annotations.NotNull java.util.Collection r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = 1;
        r1 = r4.iterator();	 Catch:{ all -> 0x0039 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0039 }
        r2 = r1.hasNext(r7);	 Catch:{ all -> 0x0039 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0039 }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x0039 }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x0039 }
        if (r2 == 0) goto L_0x002c;
    L_0x0018:
        r2 = r1.next();	 Catch:{ all -> 0x0039 }
        r3 = r6.invoke(r2);	 Catch:{ all -> 0x0039 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x0039 }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x0039 }
        if (r3 != 0) goto L_0x0005;
    L_0x0028:
        r5.add(r2);	 Catch:{ all -> 0x0039 }
        goto L_0x0005;
    L_0x002c:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0039 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r6 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r5;
    L_0x0039:
        r5 = move-exception;
        throw r5;	 Catch:{ all -> 0x003b }
    L_0x003b:
        r6 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0047;
    L_0x0046:
        throw r6;
    L_0x0047:
        goto L_0x0046;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.filterNotTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object filterNotTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.SendChannel r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
        /*
        r0 = 1;
        r1 = r5.iterator();	 Catch:{ all -> 0x0043 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0043 }
        r3 = r1.hasNext(r8);	 Catch:{ all -> 0x0043 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0043 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x0043 }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x0043 }
        if (r3 == 0) goto L_0x0036;
    L_0x0018:
        r3 = r1.next();	 Catch:{ all -> 0x0043 }
        r4 = r7.invoke(r3);	 Catch:{ all -> 0x0043 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x0043 }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x0043 }
        if (r4 != 0) goto L_0x0005;
    L_0x0028:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0043 }
        r6.send(r3, r8);	 Catch:{ all -> 0x0043 }
        r2 = 2;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0043 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0043 }
        goto L_0x0005;
    L_0x0036:
        r7 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0043 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r7 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r6;
    L_0x0043:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x0045 }
    L_0x0045:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0051;
    L_0x0050:
        throw r7;
    L_0x0051:
        goto L_0x0050;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.filterNotTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object filterTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r4, @org.jetbrains.annotations.NotNull java.util.Collection r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = 1;
        r1 = r4.iterator();	 Catch:{ all -> 0x0039 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0039 }
        r2 = r1.hasNext(r7);	 Catch:{ all -> 0x0039 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0039 }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x0039 }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x0039 }
        if (r2 == 0) goto L_0x002c;
    L_0x0018:
        r2 = r1.next();	 Catch:{ all -> 0x0039 }
        r3 = r6.invoke(r2);	 Catch:{ all -> 0x0039 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x0039 }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x0039 }
        if (r3 == 0) goto L_0x0005;
    L_0x0028:
        r5.add(r2);	 Catch:{ all -> 0x0039 }
        goto L_0x0005;
    L_0x002c:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0039 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r6 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r5;
    L_0x0039:
        r5 = move-exception;
        throw r5;	 Catch:{ all -> 0x003b }
    L_0x003b:
        r6 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0047;
    L_0x0046:
        throw r6;
    L_0x0047:
        goto L_0x0046;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.filterTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object filterTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.SendChannel r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
        /*
        r0 = 1;
        r1 = r5.iterator();	 Catch:{ all -> 0x0043 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0043 }
        r3 = r1.hasNext(r8);	 Catch:{ all -> 0x0043 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0043 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x0043 }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x0043 }
        if (r3 == 0) goto L_0x0036;
    L_0x0018:
        r3 = r1.next();	 Catch:{ all -> 0x0043 }
        r4 = r7.invoke(r3);	 Catch:{ all -> 0x0043 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x0043 }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x0043 }
        if (r4 == 0) goto L_0x0005;
    L_0x0028:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0043 }
        r6.send(r3, r8);	 Catch:{ all -> 0x0043 }
        r2 = 2;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0043 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0043 }
        goto L_0x0005;
    L_0x0036:
        r7 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0043 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r7 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r6;
    L_0x0043:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x0045 }
    L_0x0045:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0051;
    L_0x0050:
        throw r7;
    L_0x0051:
        goto L_0x0050;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.filterTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object associateByTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r4, @org.jetbrains.annotations.NotNull java.util.Map r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = 1;
        r1 = r4.iterator();	 Catch:{ all -> 0x0031 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0031 }
        r2 = r1.hasNext(r7);	 Catch:{ all -> 0x0031 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0031 }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x0031 }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x0031 }
        if (r2 == 0) goto L_0x0024;
    L_0x0018:
        r2 = r1.next();	 Catch:{ all -> 0x0031 }
        r3 = r6.invoke(r2);	 Catch:{ all -> 0x0031 }
        r5.put(r3, r2);	 Catch:{ all -> 0x0031 }
        goto L_0x0005;
    L_0x0024:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0031 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r6 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r5;
    L_0x0031:
        r5 = move-exception;
        throw r5;	 Catch:{ all -> 0x0033 }
    L_0x0033:
        r6 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x003f;
    L_0x003e:
        throw r6;
    L_0x003f:
        goto L_0x003e;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.associateByTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, java.util.Map, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object associateByTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r4, @org.jetbrains.annotations.NotNull java.util.Map r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
        /*
        r0 = 1;
        r1 = r4.iterator();	 Catch:{ all -> 0x0035 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0035 }
        r2 = r1.hasNext(r8);	 Catch:{ all -> 0x0035 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0035 }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x0035 }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x0035 }
        if (r2 == 0) goto L_0x0028;
    L_0x0018:
        r2 = r1.next();	 Catch:{ all -> 0x0035 }
        r3 = r6.invoke(r2);	 Catch:{ all -> 0x0035 }
        r2 = r7.invoke(r2);	 Catch:{ all -> 0x0035 }
        r5.put(r3, r2);	 Catch:{ all -> 0x0035 }
        goto L_0x0005;
    L_0x0028:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0035 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r6 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r5;
    L_0x0035:
        r5 = move-exception;
        throw r5;	 Catch:{ all -> 0x0037 }
    L_0x0037:
        r6 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0043;
    L_0x0042:
        throw r6;
    L_0x0043:
        goto L_0x0042;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.associateByTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, java.util.Map, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object associateTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r4, @org.jetbrains.annotations.NotNull java.util.Map r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = 1;
        r1 = r4.iterator();	 Catch:{ all -> 0x003b }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x003b }
        r2 = r1.hasNext(r7);	 Catch:{ all -> 0x003b }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x003b }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x003b }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x003b }
        if (r2 == 0) goto L_0x002e;
    L_0x0018:
        r2 = r1.next();	 Catch:{ all -> 0x003b }
        r2 = r6.invoke(r2);	 Catch:{ all -> 0x003b }
        r2 = (kotlin.Pair) r2;	 Catch:{ all -> 0x003b }
        r3 = r2.getFirst();	 Catch:{ all -> 0x003b }
        r2 = r2.getSecond();	 Catch:{ all -> 0x003b }
        r5.put(r3, r2);	 Catch:{ all -> 0x003b }
        goto L_0x0005;
    L_0x002e:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x003b }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r6 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r5;
    L_0x003b:
        r5 = move-exception;
        throw r5;	 Catch:{ all -> 0x003d }
    L_0x003d:
        r6 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0049;
    L_0x0048:
        throw r6;
    L_0x0049:
        goto L_0x0048;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.associateTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, java.util.Map, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object groupByTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull java.util.Map r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
        /*
        r0 = 1;
        r1 = r5.iterator();	 Catch:{ all -> 0x0041 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0041 }
        r2 = r1.hasNext(r8);	 Catch:{ all -> 0x0041 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0041 }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x0041 }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x0041 }
        if (r2 == 0) goto L_0x0034;
    L_0x0018:
        r2 = r1.next();	 Catch:{ all -> 0x0041 }
        r3 = r7.invoke(r2);	 Catch:{ all -> 0x0041 }
        r4 = r6.get(r3);	 Catch:{ all -> 0x0041 }
        if (r4 != 0) goto L_0x002e;
    L_0x0026:
        r4 = new java.util.ArrayList;	 Catch:{ all -> 0x0041 }
        r4.<init>();	 Catch:{ all -> 0x0041 }
        r6.put(r3, r4);	 Catch:{ all -> 0x0041 }
    L_0x002e:
        r4 = (java.util.List) r4;	 Catch:{ all -> 0x0041 }
        r4.add(r2);	 Catch:{ all -> 0x0041 }
        goto L_0x0005;
    L_0x0034:
        r7 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0041 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r7 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r6;
    L_0x0041:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x0043 }
    L_0x0043:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x004f;
    L_0x004e:
        throw r7;
    L_0x004f:
        goto L_0x004e;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.groupByTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, java.util.Map, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object groupByTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull java.util.Map r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r7, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r9) {
        /*
        r0 = 1;
        r1 = r5.iterator();	 Catch:{ all -> 0x0045 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0045 }
        r2 = r1.hasNext(r9);	 Catch:{ all -> 0x0045 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0045 }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x0045 }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x0045 }
        if (r2 == 0) goto L_0x0038;
    L_0x0018:
        r2 = r1.next();	 Catch:{ all -> 0x0045 }
        r3 = r7.invoke(r2);	 Catch:{ all -> 0x0045 }
        r4 = r6.get(r3);	 Catch:{ all -> 0x0045 }
        if (r4 != 0) goto L_0x002e;
    L_0x0026:
        r4 = new java.util.ArrayList;	 Catch:{ all -> 0x0045 }
        r4.<init>();	 Catch:{ all -> 0x0045 }
        r6.put(r3, r4);	 Catch:{ all -> 0x0045 }
    L_0x002e:
        r4 = (java.util.List) r4;	 Catch:{ all -> 0x0045 }
        r2 = r8.invoke(r2);	 Catch:{ all -> 0x0045 }
        r4.add(r2);	 Catch:{ all -> 0x0045 }
        goto L_0x0005;
    L_0x0038:
        r7 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0045 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r7 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r6;
    L_0x0045:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x0047 }
    L_0x0047:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0053;
    L_0x0052:
        throw r7;
    L_0x0053:
        goto L_0x0052;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.groupByTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, java.util.Map, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object mapIndexedNotNullTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r7, @org.jetbrains.annotations.NotNull java.util.Collection r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2 r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r10) {
        /*
        r0 = 1;
        r1 = r7.iterator();	 Catch:{ all -> 0x0048 }
        r2 = 0;
        r3 = 0;
    L_0x0007:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0048 }
        r4 = r1.hasNext(r10);	 Catch:{ all -> 0x0048 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0048 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x0048 }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x0048 }
        if (r4 == 0) goto L_0x003b;
    L_0x0019:
        r4 = r1.next();	 Catch:{ all -> 0x0048 }
        r5 = new kotlin.collections.IndexedValue;	 Catch:{ all -> 0x0048 }
        r6 = r3 + 1;
        r5.<init>(r3, r4);	 Catch:{ all -> 0x0048 }
        r3 = r5.component1();	 Catch:{ all -> 0x0048 }
        r4 = r5.component2();	 Catch:{ all -> 0x0048 }
        r3 = java.lang.Integer.valueOf(r3);	 Catch:{ all -> 0x0048 }
        r3 = r9.invoke(r3, r4);	 Catch:{ all -> 0x0048 }
        if (r3 == 0) goto L_0x0039;
    L_0x0036:
        r8.add(r3);	 Catch:{ all -> 0x0048 }
    L_0x0039:
        r3 = r6;
        goto L_0x0007;
    L_0x003b:
        r9 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0048 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r9 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r9);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r8;
    L_0x0048:
        r8 = move-exception;
        throw r8;	 Catch:{ all -> 0x004a }
    L_0x004a:
        r9 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r8);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0056;
    L_0x0055:
        throw r9;
    L_0x0056:
        goto L_0x0055;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapIndexedNotNullTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object mapIndexedNotNullTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r7, @org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.SendChannel r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2 r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r10) {
        /*
        r0 = 1;
        r1 = r7.iterator();	 Catch:{ all -> 0x0052 }
        r2 = 0;
        r3 = 0;
    L_0x0007:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0052 }
        r4 = r1.hasNext(r10);	 Catch:{ all -> 0x0052 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0052 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x0052 }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x0052 }
        if (r4 == 0) goto L_0x0045;
    L_0x0019:
        r4 = r1.next();	 Catch:{ all -> 0x0052 }
        r5 = new kotlin.collections.IndexedValue;	 Catch:{ all -> 0x0052 }
        r6 = r3 + 1;
        r5.<init>(r3, r4);	 Catch:{ all -> 0x0052 }
        r3 = r5.component1();	 Catch:{ all -> 0x0052 }
        r4 = r5.component2();	 Catch:{ all -> 0x0052 }
        r3 = java.lang.Integer.valueOf(r3);	 Catch:{ all -> 0x0052 }
        r3 = r9.invoke(r3, r4);	 Catch:{ all -> 0x0052 }
        if (r3 == 0) goto L_0x0043;
    L_0x0036:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0052 }
        r8.send(r3, r10);	 Catch:{ all -> 0x0052 }
        r3 = 2;
        kotlin.jvm.internal.InlineMarker.mark(r3);	 Catch:{ all -> 0x0052 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0052 }
    L_0x0043:
        r3 = r6;
        goto L_0x0007;
    L_0x0045:
        r9 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0052 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r9 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r9);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r8;
    L_0x0052:
        r8 = move-exception;
        throw r8;	 Catch:{ all -> 0x0054 }
    L_0x0054:
        r9 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r8);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0060;
    L_0x005f:
        throw r9;
    L_0x0060:
        goto L_0x005f;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapIndexedNotNullTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object mapIndexedTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r6, @org.jetbrains.annotations.NotNull java.util.Collection r7, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2 r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r9) {
        /*
        r0 = 1;
        r1 = r6.iterator();	 Catch:{ all -> 0x0039 }
        r2 = 0;
        r3 = 0;
    L_0x0007:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0039 }
        r4 = r1.hasNext(r9);	 Catch:{ all -> 0x0039 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0039 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x0039 }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x0039 }
        if (r4 == 0) goto L_0x002c;
    L_0x0019:
        r4 = r1.next();	 Catch:{ all -> 0x0039 }
        r5 = r3 + 1;
        r3 = java.lang.Integer.valueOf(r3);	 Catch:{ all -> 0x0039 }
        r3 = r8.invoke(r3, r4);	 Catch:{ all -> 0x0039 }
        r7.add(r3);	 Catch:{ all -> 0x0039 }
        r3 = r5;
        goto L_0x0007;
    L_0x002c:
        r8 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0039 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r8 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r8);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r7;
    L_0x0039:
        r7 = move-exception;
        throw r7;	 Catch:{ all -> 0x003b }
    L_0x003b:
        r8 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0047;
    L_0x0046:
        throw r8;
    L_0x0047:
        goto L_0x0046;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapIndexedTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object mapIndexedTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r6, @org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.SendChannel r7, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2 r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r9) {
        /*
        r0 = 1;
        r1 = r6.iterator();	 Catch:{ all -> 0x0043 }
        r2 = 0;
        r3 = 0;
    L_0x0007:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0043 }
        r4 = r1.hasNext(r9);	 Catch:{ all -> 0x0043 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0043 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x0043 }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x0043 }
        if (r4 == 0) goto L_0x0036;
    L_0x0019:
        r4 = r1.next();	 Catch:{ all -> 0x0043 }
        r5 = r3 + 1;
        r3 = java.lang.Integer.valueOf(r3);	 Catch:{ all -> 0x0043 }
        r3 = r8.invoke(r3, r4);	 Catch:{ all -> 0x0043 }
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0043 }
        r7.send(r3, r9);	 Catch:{ all -> 0x0043 }
        r3 = 2;
        kotlin.jvm.internal.InlineMarker.mark(r3);	 Catch:{ all -> 0x0043 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0043 }
        r3 = r5;
        goto L_0x0007;
    L_0x0036:
        r8 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0043 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r8 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r8);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r7;
    L_0x0043:
        r7 = move-exception;
        throw r7;	 Catch:{ all -> 0x0045 }
    L_0x0045:
        r8 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0051;
    L_0x0050:
        throw r8;
    L_0x0051:
        goto L_0x0050;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapIndexedTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object mapNotNullTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r3, @org.jetbrains.annotations.NotNull java.util.Collection r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
        /*
        r0 = 1;
        r1 = r3.iterator();	 Catch:{ all -> 0x0033 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0033 }
        r2 = r1.hasNext(r6);	 Catch:{ all -> 0x0033 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0033 }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x0033 }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x0033 }
        if (r2 == 0) goto L_0x0026;
    L_0x0018:
        r2 = r1.next();	 Catch:{ all -> 0x0033 }
        r2 = r5.invoke(r2);	 Catch:{ all -> 0x0033 }
        if (r2 == 0) goto L_0x0005;
    L_0x0022:
        r4.add(r2);	 Catch:{ all -> 0x0033 }
        goto L_0x0005;
    L_0x0026:
        r5 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0033 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r5 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r4;
    L_0x0033:
        r4 = move-exception;
        throw r4;	 Catch:{ all -> 0x0035 }
    L_0x0035:
        r5 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0041;
    L_0x0040:
        throw r5;
    L_0x0041:
        goto L_0x0040;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapNotNullTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object mapNotNullTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r4, @org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.SendChannel r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = 1;
        r1 = r4.iterator();	 Catch:{ all -> 0x003d }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x003d }
        r3 = r1.hasNext(r7);	 Catch:{ all -> 0x003d }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x003d }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x003d }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x003d }
        if (r3 == 0) goto L_0x0030;
    L_0x0018:
        r3 = r1.next();	 Catch:{ all -> 0x003d }
        r3 = r6.invoke(r3);	 Catch:{ all -> 0x003d }
        if (r3 == 0) goto L_0x0005;
    L_0x0022:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x003d }
        r5.send(r3, r7);	 Catch:{ all -> 0x003d }
        r2 = 2;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x003d }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x003d }
        goto L_0x0005;
    L_0x0030:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x003d }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r6 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r5;
    L_0x003d:
        r5 = move-exception;
        throw r5;	 Catch:{ all -> 0x003f }
    L_0x003f:
        r6 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x004b;
    L_0x004a:
        throw r6;
    L_0x004b:
        goto L_0x004a;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapNotNullTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object mapTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r3, @org.jetbrains.annotations.NotNull java.util.Collection r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
        /*
        r0 = 1;
        r1 = r3.iterator();	 Catch:{ all -> 0x0031 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0031 }
        r2 = r1.hasNext(r6);	 Catch:{ all -> 0x0031 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0031 }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x0031 }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x0031 }
        if (r2 == 0) goto L_0x0024;
    L_0x0018:
        r2 = r1.next();	 Catch:{ all -> 0x0031 }
        r2 = r5.invoke(r2);	 Catch:{ all -> 0x0031 }
        r4.add(r2);	 Catch:{ all -> 0x0031 }
        goto L_0x0005;
    L_0x0024:
        r5 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0031 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r5 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r4;
    L_0x0031:
        r4 = move-exception;
        throw r4;	 Catch:{ all -> 0x0033 }
    L_0x0033:
        r5 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x003f;
    L_0x003e:
        throw r5;
    L_0x003f:
        goto L_0x003e;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object mapTo$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r4, @org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.SendChannel r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = 1;
        r1 = r4.iterator();	 Catch:{ all -> 0x003b }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x003b }
        r3 = r1.hasNext(r7);	 Catch:{ all -> 0x003b }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x003b }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x003b }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x003b }
        if (r3 == 0) goto L_0x002e;
    L_0x0018:
        r3 = r1.next();	 Catch:{ all -> 0x003b }
        r3 = r6.invoke(r3);	 Catch:{ all -> 0x003b }
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x003b }
        r5.send(r3, r7);	 Catch:{ all -> 0x003b }
        r2 = 2;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x003b }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x003b }
        goto L_0x0005;
    L_0x002e:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x003b }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r6 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r5;
    L_0x003b:
        r5 = move-exception;
        throw r5;	 Catch:{ all -> 0x003d }
    L_0x003d:
        r6 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0049;
    L_0x0048:
        throw r6;
    L_0x0049:
        goto L_0x0048;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.mapTo$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object all$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = 1;
        r1 = r5.iterator();	 Catch:{ all -> 0x0048 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0048 }
        r3 = r1.hasNext(r7);	 Catch:{ all -> 0x0048 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0048 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x0048 }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x0048 }
        r4 = 0;
        if (r3 == 0) goto L_0x0038;
    L_0x0019:
        r3 = r1.next();	 Catch:{ all -> 0x0048 }
        r3 = r6.invoke(r3);	 Catch:{ all -> 0x0048 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x0048 }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x0048 }
        if (r3 != 0) goto L_0x0005;
    L_0x0029:
        r6 = java.lang.Boolean.valueOf(r2);	 Catch:{ all -> 0x0048 }
        r7 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r7);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r7);
        return r6;
    L_0x0038:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0048 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        r5 = java.lang.Boolean.valueOf(r0);
        return r5;
    L_0x0048:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x004a }
    L_0x004a:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0056;
    L_0x0055:
        throw r7;
    L_0x0056:
        goto L_0x0055;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.all$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object any$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = 1;
        r1 = r5.iterator();	 Catch:{ all -> 0x0048 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0048 }
        r3 = r1.hasNext(r7);	 Catch:{ all -> 0x0048 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0048 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x0048 }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x0048 }
        r4 = 0;
        if (r3 == 0) goto L_0x0038;
    L_0x0019:
        r2 = r1.next();	 Catch:{ all -> 0x0048 }
        r2 = r6.invoke(r2);	 Catch:{ all -> 0x0048 }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x0048 }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x0048 }
        if (r2 == 0) goto L_0x0005;
    L_0x0029:
        r6 = java.lang.Boolean.valueOf(r0);	 Catch:{ all -> 0x0048 }
        r7 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r7);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r7);
        return r6;
    L_0x0038:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0048 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        r5 = java.lang.Boolean.valueOf(r2);
        return r5;
    L_0x0048:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x004a }
    L_0x004a:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0056;
    L_0x0055:
        throw r7;
    L_0x0056:
        goto L_0x0055;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.any$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object count$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = 1;
        r1 = r5.iterator();	 Catch:{ all -> 0x003d }
        r2 = 0;
        r3 = 0;
    L_0x0007:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x003d }
        r4 = r1.hasNext(r7);	 Catch:{ all -> 0x003d }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x003d }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x003d }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x003d }
        if (r4 == 0) goto L_0x002c;
    L_0x0019:
        r4 = r1.next();	 Catch:{ all -> 0x003d }
        r4 = r6.invoke(r4);	 Catch:{ all -> 0x003d }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x003d }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x003d }
        if (r4 == 0) goto L_0x0007;
    L_0x0029:
        r3 = r3 + 1;
        goto L_0x0007;
    L_0x002c:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x003d }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r6 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        r5 = java.lang.Integer.valueOf(r3);
        return r5;
    L_0x003d:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x003f }
    L_0x003f:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x004b;
    L_0x004a:
        throw r7;
    L_0x004b:
        goto L_0x004a;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.count$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object fold$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r3, java.lang.Object r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2 r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
        /*
        r0 = 1;
        r1 = r3.iterator();	 Catch:{ all -> 0x002e }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x002e }
        r2 = r1.hasNext(r6);	 Catch:{ all -> 0x002e }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x002e }
        r2 = (java.lang.Boolean) r2;	 Catch:{ all -> 0x002e }
        r2 = r2.booleanValue();	 Catch:{ all -> 0x002e }
        if (r2 == 0) goto L_0x0021;
    L_0x0018:
        r2 = r1.next();	 Catch:{ all -> 0x002e }
        r4 = r5.invoke(r4, r2);	 Catch:{ all -> 0x002e }
        goto L_0x0005;
    L_0x0021:
        r5 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x002e }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r5 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r5);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r4;
    L_0x002e:
        r4 = move-exception;
        throw r4;	 Catch:{ all -> 0x0030 }
    L_0x0030:
        r5 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x003c;
    L_0x003b:
        throw r5;
    L_0x003c:
        goto L_0x003b;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.fold$$forInline(kotlinx.coroutines.channels.ReceiveChannel, java.lang.Object, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object foldIndexed$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r6, java.lang.Object r7, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3 r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r9) {
        /*
        r0 = 1;
        r1 = r6.iterator();	 Catch:{ all -> 0x0037 }
        r2 = 0;
        r3 = r7;
        r7 = 0;
    L_0x0008:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0037 }
        r4 = r1.hasNext(r9);	 Catch:{ all -> 0x0037 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0037 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x0037 }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x0037 }
        if (r4 == 0) goto L_0x002a;
    L_0x001a:
        r4 = r1.next();	 Catch:{ all -> 0x0037 }
        r5 = r7 + 1;
        r7 = java.lang.Integer.valueOf(r7);	 Catch:{ all -> 0x0037 }
        r3 = r8.invoke(r7, r3, r4);	 Catch:{ all -> 0x0037 }
        r7 = r5;
        goto L_0x0008;
    L_0x002a:
        r7 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0037 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r7 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r3;
    L_0x0037:
        r7 = move-exception;
        throw r7;	 Catch:{ all -> 0x0039 }
    L_0x0039:
        r8 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0045;
    L_0x0044:
        throw r8;
    L_0x0045:
        goto L_0x0044;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.foldIndexed$$forInline(kotlinx.coroutines.channels.ReceiveChannel, java.lang.Object, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object none$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = 1;
        r1 = r5.iterator();	 Catch:{ all -> 0x0048 }
    L_0x0005:
        r2 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x0048 }
        r3 = r1.hasNext(r7);	 Catch:{ all -> 0x0048 }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x0048 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x0048 }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x0048 }
        r4 = 0;
        if (r3 == 0) goto L_0x0038;
    L_0x0019:
        r3 = r1.next();	 Catch:{ all -> 0x0048 }
        r3 = r6.invoke(r3);	 Catch:{ all -> 0x0048 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ all -> 0x0048 }
        r3 = r3.booleanValue();	 Catch:{ all -> 0x0048 }
        if (r3 == 0) goto L_0x0005;
    L_0x0029:
        r6 = java.lang.Boolean.valueOf(r2);	 Catch:{ all -> 0x0048 }
        r7 = 2;
        kotlin.jvm.internal.InlineMarker.finallyStart(r7);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r7);
        return r6;
    L_0x0038:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0048 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r4);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        r5 = java.lang.Boolean.valueOf(r0);
        return r5;
    L_0x0048:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x004a }
    L_0x004a:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0056;
    L_0x0055:
        throw r7;
    L_0x0056:
        goto L_0x0055;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.none$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object sumBy$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
        /*
        r0 = 1;
        r1 = r5.iterator();	 Catch:{ all -> 0x003a }
        r2 = 0;
        r3 = 0;
    L_0x0007:
        kotlin.jvm.internal.InlineMarker.mark(r2);	 Catch:{ all -> 0x003a }
        r4 = r1.hasNext(r7);	 Catch:{ all -> 0x003a }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x003a }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x003a }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x003a }
        if (r4 == 0) goto L_0x0029;
    L_0x0019:
        r4 = r1.next();	 Catch:{ all -> 0x003a }
        r4 = r6.invoke(r4);	 Catch:{ all -> 0x003a }
        r4 = (java.lang.Number) r4;	 Catch:{ all -> 0x003a }
        r4 = r4.intValue();	 Catch:{ all -> 0x003a }
        r3 = r3 + r4;
        goto L_0x0007;
    L_0x0029:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x003a }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r6 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        r5 = java.lang.Integer.valueOf(r3);
        return r5;
    L_0x003a:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x003c }
    L_0x003c:
        r7 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r5, r6);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0048;
    L_0x0047:
        throw r7;
    L_0x0048:
        goto L_0x0047;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.sumBy$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @org.jetbrains.annotations.Nullable
    private static final java.lang.Object sumByDouble$$forInline(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ReceiveChannel r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1 r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
        /*
        r0 = 1;
        r1 = r6.iterator();	 Catch:{ all -> 0x003b }
        r2 = 0;
    L_0x0007:
        r4 = 0;
        kotlin.jvm.internal.InlineMarker.mark(r4);	 Catch:{ all -> 0x003b }
        r4 = r1.hasNext(r8);	 Catch:{ all -> 0x003b }
        kotlin.jvm.internal.InlineMarker.mark(r0);	 Catch:{ all -> 0x003b }
        r4 = (java.lang.Boolean) r4;	 Catch:{ all -> 0x003b }
        r4 = r4.booleanValue();	 Catch:{ all -> 0x003b }
        if (r4 == 0) goto L_0x002a;
    L_0x001a:
        r4 = r1.next();	 Catch:{ all -> 0x003b }
        r4 = r7.invoke(r4);	 Catch:{ all -> 0x003b }
        r4 = (java.lang.Number) r4;	 Catch:{ all -> 0x003b }
        r4 = r4.doubleValue();	 Catch:{ all -> 0x003b }
        r2 = r2 + r4;
        goto L_0x0007;
    L_0x002a:
        r7 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x003b }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r7 = 0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        r6 = java.lang.Double.valueOf(r2);
        return r6;
    L_0x003b:
        r7 = move-exception;
        throw r7;	 Catch:{ all -> 0x003d }
    L_0x003d:
        r8 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r7);
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        goto L_0x0049;
    L_0x0048:
        throw r8;
    L_0x0049:
        goto L_0x0048;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.sumByDouble$$forInline(kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
