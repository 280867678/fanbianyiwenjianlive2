package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import io.reactivex.annotations.SchedulerSupport;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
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
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.ObsoleteCoroutinesApi;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.selects.SelectClause1;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000Ø\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\b\u0011\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0006\u001aJ\u0010\u0002\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003j\u0002`\t2\u001a\u0010\n\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\f0\u000b\"\u0006\u0012\u0002\b\u00030\fH\u0007¢\u0006\u0002\u0010\r\u001a5\u0010\u000e\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a!\u0010\u0013\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a5\u0010\u0013\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aY\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u0016\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u0004\b\u0002\u0010\u0018*\b\u0012\u0004\u0012\u0002H\u00100\f2\u001e\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u0002H\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u001a0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aG\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00100\u0016\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aa\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u0016\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u0004\b\u0002\u0010\u0018*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u00032\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00180\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u001e\u001a]\u0010\u001f\u001a\u0002H \"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u0018\b\u0002\u0010 *\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0017\u0012\u0006\b\u0000\u0012\u0002H\u00100!*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002H 2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010#\u001aw\u0010\u001f\u001a\u0002H \"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u0004\b\u0002\u0010\u0018\"\u0018\b\u0003\u0010 *\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0017\u0012\u0006\b\u0000\u0012\u0002H\u00180!*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002H 2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u00032\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00180\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010$\u001ao\u0010%\u001a\u0002H \"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u0004\b\u0002\u0010\u0018\"\u0018\b\u0003\u0010 *\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0017\u0012\u0006\b\u0000\u0012\u0002H\u00180!*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002H 2\u001e\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u0002H\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u001a0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010#\u001a\u001a\u0010&\u001a\u00020\b*\u0006\u0012\u0002\b\u00030\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0001\u001aC\u0010'\u001a\u0002H(\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100)2\u001d\u0010*\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100\f\u0012\u0004\u0012\u0002H(0\u0003¢\u0006\u0002\b+H\u0087\b¢\u0006\u0002\u0010,\u001aC\u0010'\u001a\u0002H(\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100\f2\u001d\u0010*\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100\f\u0012\u0004\u0012\u0002H(0\u0003¢\u0006\u0002\b+H\u0087\b¢\u0006\u0002\u0010-\u001a5\u0010.\u001a\u00020\b\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100)2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\b0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u00100\u001a5\u0010.\u001a\u00020\b\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\b0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a;\u00101\u001a\u00020\b\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0018\u0010/\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001002\u0012\u0004\u0012\u00020\b0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a1\u00103\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003j\u0002`\t*\u0006\u0012\u0002\b\u00030\fH\u0007\u001a!\u00104\u001a\u000205\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a5\u00104\u001a\u000205\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a\u001e\u00106\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0007\u001aZ\u00107\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092\"\u0010:\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001a0\u0010?\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010@\u001a\u0002052\b\b\u0002\u00108\u001a\u000209H\u0007\u001aT\u0010A\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001a)\u0010B\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010C\u001a\u000205H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010D\u001a=\u0010E\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010C\u001a\u0002052\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u0002H\u00100\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010G\u001a+\u0010H\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010C\u001a\u000205H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010D\u001aT\u0010I\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001ai\u0010J\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u00020927\u0010\u0011\u001a3\b\u0001\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0<\u0012\u0006\u0012\u0004\u0018\u00010=0KH\u0007ø\u0001\u0000¢\u0006\u0002\u0010L\u001ad\u0010M\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0010\b\u0001\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H\u00100O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2'\u0010\u0011\u001a#\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0;H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010P\u001ab\u0010M\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u000e\b\u0001\u0010N*\b\u0012\u0004\u0012\u0002H\u00100Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2'\u0010\u0011\u001a#\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0;H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010R\u001aT\u0010S\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001a$\u0010T\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\b\b\u0000\u0010\u0010*\u00020=*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00100\fH\u0007\u001aA\u0010U\u001a\u0002HN\"\b\b\u0000\u0010\u0010*\u00020=\"\u0010\b\u0001\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H\u00100O*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00100\f2\u0006\u0010\"\u001a\u0002HNH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010V\u001a?\u0010U\u001a\u0002HN\"\b\b\u0000\u0010\u0010*\u00020=\"\u000e\b\u0001\u0010N*\b\u0012\u0004\u0012\u0002H\u00100Q*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00100\f2\u0006\u0010\"\u001a\u0002HNH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010W\u001aO\u0010X\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0010\b\u0001\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H\u00100O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010Y\u001aM\u0010X\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u000e\b\u0001\u0010N*\b\u0012\u0004\u0012\u0002H\u00100Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010Z\u001aO\u0010[\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0010\b\u0001\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H\u00100O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010Y\u001aM\u0010[\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u000e\b\u0001\u0010N*\b\u0012\u0004\u0012\u0002H\u00100Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010Z\u001a7\u0010\\\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a7\u0010]\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a!\u0010^\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a5\u0010^\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a#\u0010_\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a7\u0010_\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a`\u0010`\u001a\b\u0012\u0004\u0012\u0002H(0\f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092(\u0010\u0019\u001a$\b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H(0\f0<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001aX\u0010a\u001a\u0002H(\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010b\u001a\u0002H(2'\u0010c\u001a#\u0012\u0013\u0012\u0011H(¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(d\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0;H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010e\u001am\u0010f\u001a\u0002H(\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010b\u001a\u0002H(2<\u0010c\u001a8\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0013\u0012\u0011H(¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(d\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0KH\u0087Hø\u0001\u0000¢\u0006\u0002\u0010g\u001aM\u0010h\u001a\u0014\u0012\u0004\u0012\u0002H\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100i0\u0016\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001ag\u0010h\u001a\u0014\u0012\u0004\u0012\u0002H\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180i0\u0016\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u0004\b\u0002\u0010\u0018*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u00032\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00180\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u001e\u001aa\u0010j\u001a\u0002H \"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u001c\b\u0002\u0010 *\u0016\u0012\u0006\b\u0000\u0012\u0002H\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100k0!*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002H 2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010#\u001a{\u0010j\u001a\u0002H \"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0017\"\u0004\b\u0002\u0010\u0018\"\u001c\b\u0003\u0010 *\u0016\u0012\u0006\b\u0000\u0012\u0002H\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180k0!*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002H 2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00170\u00032\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00180\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010$\u001a)\u0010l\u001a\u000205\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010m\u001a\u0002H\u0010H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010n\u001a5\u0010o\u001a\u000205\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a5\u0010p\u001a\u000205\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a!\u0010q\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a5\u0010q\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a)\u0010r\u001a\u000205\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010m\u001a\u0002H\u0010H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010n\u001a#\u0010s\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a7\u0010s\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aZ\u0010t\u001a\b\u0012\u0004\u0012\u0002H(0\f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H(0<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001ao\u0010u\u001a\b\u0012\u0004\u0012\u0002H(0\f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u00020927\u0010\u0019\u001a3\b\u0001\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H(0<\u0012\u0006\u0012\u0004\u0018\u00010=0KH\u0007ø\u0001\u0000¢\u0006\u0002\u0010L\u001au\u0010v\u001a\b\u0012\u0004\u0012\u0002H(0\f\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010(*\u00020=*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u00020929\u0010\u0019\u001a5\b\u0001\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H(0<\u0012\u0006\u0012\u0004\u0018\u00010=0KH\u0007ø\u0001\u0000¢\u0006\u0002\u0010L\u001ap\u0010w\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010(*\u00020=\"\u0010\b\u0002\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H(0O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2)\u0010\u0019\u001a%\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\u0006\u0012\u0004\u0018\u0001H(0;H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010P\u001an\u0010w\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010(*\u00020=\"\u000e\b\u0002\u0010N*\b\u0012\u0004\u0012\u0002H(0Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2)\u0010\u0019\u001a%\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\u0006\u0012\u0004\u0018\u0001H(0;H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010R\u001aj\u0010x\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(\"\u0010\b\u0002\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H(0O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2'\u0010\u0019\u001a#\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0;H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010P\u001ah\u0010x\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(\"\u000e\b\u0002\u0010N*\b\u0012\u0004\u0012\u0002H(0Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2'\u0010\u0019\u001a#\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0;H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010R\u001a`\u0010y\u001a\b\u0012\u0004\u0012\u0002H(0\f\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010(*\u00020=*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092$\u0010\u0019\u001a \b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H(0<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001a[\u0010z\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010(*\u00020=\"\u0010\b\u0002\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H(0O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u0002H\u0010\u0012\u0006\u0012\u0004\u0018\u0001H(0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010Y\u001aY\u0010z\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010(*\u00020=\"\u000e\b\u0002\u0010N*\b\u0012\u0004\u0012\u0002H(0Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u0002H\u0010\u0012\u0006\u0012\u0004\u0018\u0001H(0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010Z\u001aU\u0010{\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(\"\u0010\b\u0002\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H(0O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010Y\u001aS\u0010{\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(\"\u000e\b\u0002\u0010N*\b\u0012\u0004\u0012\u0002H(0Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HN2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010Z\u001aG\u0010|\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010\"\u000e\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H(0}*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aB\u0010~\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u001c\u0010\u007f\u001a\u0018\u0012\u0006\b\u0000\u0012\u0002H\u00100\u0080\u0001j\u000b\u0012\u0006\b\u0000\u0012\u0002H\u0010`\u0081\u0001H\u0087@ø\u0001\u0000¢\u0006\u0003\u0010\u0082\u0001\u001aH\u0010\u0083\u0001\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010\"\u000e\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H(0}*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aC\u0010\u0084\u0001\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u001c\u0010\u007f\u001a\u0018\u0012\u0006\b\u0000\u0012\u0002H\u00100\u0080\u0001j\u000b\u0012\u0006\b\u0000\u0012\u0002H\u0010`\u0081\u0001H\u0087@ø\u0001\u0000¢\u0006\u0003\u0010\u0082\u0001\u001a\"\u0010\u0085\u0001\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a6\u0010\u0085\u0001\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a&\u0010\u0086\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001H\u00100\u0087\u0001\"\b\b\u0000\u0010\u0010*\u00020=*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0007\u001aN\u0010\u0088\u0001\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100i\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100i0\u001a\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a(\u0010\u0089\u0001\u001a\u0004\u0018\u0001H\u0010\"\b\b\u0000\u0010\u0010*\u00020=*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a[\u0010\u008a\u0001\u001a\u0003H\u008b\u0001\"\u0005\b\u0000\u0010\u008b\u0001\"\t\b\u0001\u0010\u0010*\u0003H\u008b\u0001*\b\u0012\u0004\u0012\u0002H\u00100\f2)\u0010c\u001a%\u0012\u0014\u0012\u0012H\u008b\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(d\u0012\u0004\u0012\u0002H\u0010\u0012\u0005\u0012\u0003H\u008b\u00010;H\u0087Hø\u0001\u0000¢\u0006\u0003\u0010\u008c\u0001\u001ap\u0010\u008d\u0001\u001a\u0003H\u008b\u0001\"\u0005\b\u0000\u0010\u008b\u0001\"\t\b\u0001\u0010\u0010*\u0003H\u008b\u0001*\b\u0012\u0004\u0012\u0002H\u00100\f2>\u0010c\u001a:\u0012\u0013\u0012\u001105¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(C\u0012\u0014\u0012\u0012H\u008b\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(d\u0012\u0004\u0012\u0002H\u0010\u0012\u0005\u0012\u0003H\u008b\u00010KH\u0087Hø\u0001\u0000¢\u0006\u0003\u0010\u008e\u0001\u001a%\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\b\b\u0000\u0010\u0010*\u00020=*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00100\fH\u0007\u001a\"\u0010\u0090\u0001\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a6\u0010\u0090\u0001\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a$\u0010\u0091\u0001\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a8\u0010\u0091\u0001\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u000f0\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a6\u0010\u0092\u0001\u001a\u000205\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002050\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a8\u0010\u0093\u0001\u001a\u00030\u0094\u0001\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0013\u0010:\u001a\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\u0005\u0012\u00030\u0094\u00010\u0003H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a1\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010@\u001a\u0002052\b\b\u0002\u00108\u001a\u000209H\u0007\u001aU\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00100\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u0002092\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0<\u0012\u0006\u0012\u0004\u0018\u00010=0;H\u0007ø\u0001\u0000¢\u0006\u0002\u0010>\u001a:\u0010\u0097\u0001\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u000e\b\u0001\u0010N*\b\u0012\u0004\u0012\u0002H\u00100Q*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HNH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010W\u001a<\u0010\u0098\u0001\u001a\u0002HN\"\u0004\b\u0000\u0010\u0010\"\u0010\b\u0001\u0010N*\n\u0012\u0006\b\u0000\u0012\u0002H\u00100O*\b\u0012\u0004\u0012\u0002H\u00100\f2\u0006\u0010\"\u001a\u0002HNH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010V\u001a(\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00100i\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a@\u0010\u009a\u0001\u001a\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u0016\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u0018*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u001a0\fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001aW\u0010\u009a\u0001\u001a\u0002H \"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u0018\"\u0018\b\u0002\u0010 *\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0017\u0012\u0006\b\u0000\u0012\u0002H\u00180!*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u001a0\f2\u0006\u0010\"\u001a\u0002H H\u0087@ø\u0001\u0000¢\u0006\u0003\u0010\u009b\u0001\u001a(\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00100k\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a)\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u0002H\u00100\u009e\u0001\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a)\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u0002H\u00100 \u0001\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a/\u0010¡\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u0010020\f\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u00108\u001a\u000209H\u0007\u001aA\u0010¢\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H(0\u001a0\f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\u00100\f2\r\u0010£\u0001\u001a\b\u0012\u0004\u0012\u0002H(0\fH\u0087\u0004\u001a~\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00180\f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010(\"\u0004\b\u0002\u0010\u0018*\b\u0012\u0004\u0012\u0002H\u00100\f2\r\u0010£\u0001\u001a\b\u0012\u0004\u0012\u0002H(0\f2\b\b\u0002\u00108\u001a\u00020928\u0010\u0019\u001a4\u0012\u0014\u0012\u0012H\u0010¢\u0006\r\b\u0005\u0012\t\b\u0006\u0012\u0005\b\b(¤\u0001\u0012\u0014\u0012\u0012H(¢\u0006\r\b\u0005\u0012\t\b\u0006\u0012\u0005\b\b(¥\u0001\u0012\u0004\u0012\u0002H\u00180;H\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006¦\u0001"}, m104d2 = {"DEFAULT_CLOSE_MESSAGE", "", "consumesAll", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "", "Lkotlinx/coroutines/CompletionHandler;", "channels", "", "Lkotlinx/coroutines/channels/ReceiveChannel;", "([Lkotlinx/coroutines/channels/ReceiveChannel;)Lkotlin/jvm/functions/Function1;", "all", "", ExifInterface.LONGITUDE_EAST, "predicate", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "any", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "associate", "", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "transform", "Lkotlin/Pair;", "associateBy", "keySelector", "valueTransform", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "associateByTo", "M", "", "destination", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "associateTo", "cancelConsumed", "consume", "R", "Lkotlinx/coroutines/channels/BroadcastChannel;", "block", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/channels/BroadcastChannel;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "consumeEach", "action", "(Lkotlinx/coroutines/channels/BroadcastChannel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeEachIndexed", "Lkotlin/collections/IndexedValue;", "consumes", "count", "", "distinct", "distinctBy", "context", "Lkotlin/coroutines/CoroutineContext;", "selector", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/ReceiveChannel;", "drop", "n", "dropWhile", "elementAt", "index", "(Lkotlinx/coroutines/channels/ReceiveChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "elementAtOrElse", "defaultValue", "(Lkotlinx/coroutines/channels/ReceiveChannel;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "elementAtOrNull", "filter", "filterIndexed", "Lkotlin/Function3;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/channels/ReceiveChannel;", "filterIndexedTo", "C", "", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Collection;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/SendChannel;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filterNot", "filterNotNull", "filterNotNullTo", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filterNotTo", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filterTo", EventBusHub.RED.FIND, "findLast", "first", "firstOrNull", "flatMap", "fold", "initial", "operation", "acc", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foldIndexed", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "groupBy", "", "groupByTo", "", "indexOf", "element", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "indexOfFirst", "indexOfLast", "last", "lastIndexOf", "lastOrNull", "map", "mapIndexed", "mapIndexedNotNull", "mapIndexedNotNullTo", "mapIndexedTo", "mapNotNull", "mapNotNullTo", "mapTo", "maxBy", "", "maxWith", "comparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Comparator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "minBy", "minWith", SchedulerSupport.NONE, "onReceiveOrNull", "Lkotlinx/coroutines/selects/SelectClause1;", "partition", "receiveOrNull", "reduce", ExifInterface.LATITUDE_SOUTH, "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reduceIndexed", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requireNoNulls", "single", "singleOrNull", "sumBy", "sumByDouble", "", "take", "takeWhile", "toChannel", "toCollection", "toList", "toMap", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toMutableList", "toMutableSet", "", "toSet", "", "withIndex", ArchiveStreamFactory.ZIP, ApiConstant.SEARCH_RESULT.OTHER, "a", "b", "kotlinx-coroutines-core"}, m103k = 5, m102mv = {1, 1, 16}, m99xs = "kotlinx/coroutines/channels/ChannelsKt")
/* loaded from: classes.dex */
public final /* synthetic */ class ChannelsKt__Channels_commonKt {
    @ObsoleteCoroutinesApi
    public static final <E, R> R consume(@NotNull BroadcastChannel<E> broadcastChannel, @NotNull Function1<? super ReceiveChannel<? extends E>, ? extends R> function1) {
        ReceiveChannel<E> openSubscription = broadcastChannel.openSubscription();
        try {
            return (R) function1.invoke(openSubscription);
        } finally {
            InlineMarker.finallyStart(1);
            ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) openSubscription, (CancellationException) null, 1, (Object) null);
            InlineMarker.finallyEnd(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ExperimentalCoroutinesApi
    @Nullable
    public static final <E> Object receiveOrNull(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super E> continuation) {
        if (receiveChannel != null) {
            return receiveChannel.receiveOrNull(continuation);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E?>");
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <E> SelectClause1<E> onReceiveOrNull(@NotNull ReceiveChannel<? extends E> receiveChannel) {
        if (receiveChannel != null) {
            return (SelectClause1<? extends E>) receiveChannel.getOnReceiveOrNull();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E?>");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081 A[Catch: all -> 0x0097, TryCatch #0 {all -> 0x0097, blocks: (B:12:0x003e, B:17:0x0056, B:18:0x0060, B:22:0x0079, B:24:0x0081, B:25:0x008b), top: B:31:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b A[Catch: all -> 0x0097, TRY_LEAVE, TryCatch #0 {all -> 0x0097, blocks: (B:12:0x003e, B:17:0x0056, B:18:0x0060, B:22:0x0079, B:24:0x0081, B:25:0x008b), top: B:31:0x0022 }] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0075 -> B:22:0x0079). Please submit an issue!!! */
    @ObsoleteCoroutinesApi
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object consumeEach(@NotNull BroadcastChannel<E> broadcastChannel, @NotNull Function1<? super E, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        ChannelsKt__Channels_commonKt$consumeEach$1 channelsKt__Channels_commonKt$consumeEach$1;
        Object coroutine_suspended;
        ?? r2;
        BroadcastChannel<E> broadcastChannel2;
        ChannelIterator<E> channelIterator;
        ReceiveChannel<E> receiveChannel;
        BroadcastChannel<E> broadcastChannel3;
        Function1<? super E, Unit> function12;
        Object obj;
        ReceiveChannel<E> receiveChannel2;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$consumeEach$1) {
                channelsKt__Channels_commonKt$consumeEach$1 = (ChannelsKt__Channels_commonKt$consumeEach$1) continuation;
                int i = channelsKt__Channels_commonKt$consumeEach$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$consumeEach$1.label = i - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$consumeEach$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    r2 = channelsKt__Channels_commonKt$consumeEach$1.label;
                    if (r2 != 0) {
                        ResultKt.throwOnFailure(obj2);
                        ReceiveChannel<E> openSubscription = broadcastChannel.openSubscription();
                        obj = coroutine_suspended;
                        receiveChannel = openSubscription;
                        broadcastChannel3 = broadcastChannel;
                        channelIterator = openSubscription.iterator();
                        function12 = function1;
                        broadcastChannel2 = broadcastChannel3;
                        receiveChannel2 = openSubscription;
                        channelsKt__Channels_commonKt$consumeEach$1.L$0 = broadcastChannel2;
                        channelsKt__Channels_commonKt$consumeEach$1.L$1 = function12;
                        channelsKt__Channels_commonKt$consumeEach$1.L$2 = broadcastChannel3;
                        channelsKt__Channels_commonKt$consumeEach$1.L$3 = receiveChannel2;
                        channelsKt__Channels_commonKt$consumeEach$1.L$4 = receiveChannel;
                        channelsKt__Channels_commonKt$consumeEach$1.L$5 = channelIterator;
                        channelsKt__Channels_commonKt$consumeEach$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$consumeEach$1);
                        if (hasNext != obj) {
                        }
                    } else if (r2 == 1) {
                        channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$consumeEach$1.L$5;
                        receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$consumeEach$1.L$4;
                        ReceiveChannel<E> receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$consumeEach$1.L$3;
                        broadcastChannel3 = (BroadcastChannel) channelsKt__Channels_commonKt$consumeEach$1.L$2;
                        Function1<? super E, Unit> function13 = (Function1) channelsKt__Channels_commonKt$consumeEach$1.L$1;
                        broadcastChannel2 = (BroadcastChannel) channelsKt__Channels_commonKt$consumeEach$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        r2 = receiveChannel3;
                        if (!((Boolean) obj2).booleanValue()) {
                            function13.invoke((Object) channelIterator.next());
                            function12 = function13;
                            receiveChannel2 = r2;
                            channelsKt__Channels_commonKt$consumeEach$1.L$0 = broadcastChannel2;
                            channelsKt__Channels_commonKt$consumeEach$1.L$1 = function12;
                            channelsKt__Channels_commonKt$consumeEach$1.L$2 = broadcastChannel3;
                            channelsKt__Channels_commonKt$consumeEach$1.L$3 = receiveChannel2;
                            channelsKt__Channels_commonKt$consumeEach$1.L$4 = receiveChannel;
                            channelsKt__Channels_commonKt$consumeEach$1.L$5 = channelIterator;
                            channelsKt__Channels_commonKt$consumeEach$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$consumeEach$1);
                            if (hasNext != obj) {
                                return obj;
                            }
                            function13 = function12;
                            obj2 = hasNext;
                            obj = obj;
                            r2 = receiveChannel2;
                            if (!((Boolean) obj2).booleanValue()) {
                                return Unit.INSTANCE;
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            if (r2 != 0) {
            }
        } finally {
            InlineMarker.finallyStart(1);
            ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) r2, (CancellationException) null, 1, (Object) null);
            InlineMarker.finallyEnd(1);
        }
        channelsKt__Channels_commonKt$consumeEach$1 = new ChannelsKt__Channels_commonKt$consumeEach$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$consumeEach$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = channelsKt__Channels_commonKt$consumeEach$1.label;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final Function1<Throwable, Unit> consumes(@NotNull ReceiveChannel<?> receiveChannel) {
        return new ChannelsKt__Channels_commonKt$consumes$1(receiveChannel);
    }

    /* JADX WARN: Multi-variable type inference failed */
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

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final Function1<Throwable, Unit> consumesAll(@NotNull ReceiveChannel<?>... receiveChannelArr) {
        return new ChannelsKt__Channels_commonKt$consumesAll$1(receiveChannelArr);
    }

    @ExperimentalCoroutinesApi
    public static final <E, R> R consume(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super ReceiveChannel<? extends E>, ? extends R> function1) {
        try {
            R r = (R) function1.invoke(receiveChannel);
            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(receiveChannel, null);
            InlineMarker.finallyEnd(1);
            return r;
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081 A[Catch: all -> 0x0097, TryCatch #1 {all -> 0x0097, blocks: (B:21:0x0060, B:25:0x0079, B:27:0x0081, B:28:0x008b), top: B:40:0x0079 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b A[Catch: all -> 0x0097, TRY_LEAVE, TryCatch #1 {all -> 0x0097, blocks: (B:21:0x0060, B:25:0x0079, B:27:0x0081, B:28:0x008b), top: B:40:0x0079 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0075 -> B:40:0x0079). Please submit an issue!!! */
    @ExperimentalCoroutinesApi
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object consumeEach(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        ChannelsKt__Channels_commonKt$consumeEach$3 channelsKt__Channels_commonKt$consumeEach$3;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th2;
        Function1<? super E, Unit> function12;
        Object obj;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$consumeEach$3) {
                channelsKt__Channels_commonKt$consumeEach$3 = (ChannelsKt__Channels_commonKt$consumeEach$3) continuation;
                int i2 = channelsKt__Channels_commonKt$consumeEach$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$consumeEach$3.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$consumeEach$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$consumeEach$3.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        th2 = null;
                        try {
                            receiveChannel4 = receiveChannel;
                            obj = coroutine_suspended;
                            receiveChannel2 = receiveChannel4;
                            channelIterator = receiveChannel.iterator();
                            function12 = function1;
                            receiveChannel3 = receiveChannel2;
                            channelsKt__Channels_commonKt$consumeEach$3.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$consumeEach$3.L$1 = function12;
                            channelsKt__Channels_commonKt$consumeEach$3.L$2 = receiveChannel2;
                            channelsKt__Channels_commonKt$consumeEach$3.L$3 = th2;
                            channelsKt__Channels_commonKt$consumeEach$3.L$4 = receiveChannel4;
                            channelsKt__Channels_commonKt$consumeEach$3.L$5 = channelIterator;
                            channelsKt__Channels_commonKt$consumeEach$3.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$consumeEach$3);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$consumeEach$3.L$5;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$consumeEach$3.L$4;
                        th2 = (Throwable) channelsKt__Channels_commonKt$consumeEach$3.L$3;
                        ReceiveChannel<? extends E> receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$consumeEach$3.L$2;
                        Function1<? super E, Unit> function13 = (Function1) channelsKt__Channels_commonKt$consumeEach$3.L$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$consumeEach$3.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel2 = receiveChannel5;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            try {
                                if (!((Boolean) obj2).booleanValue()) {
                                    function13.invoke((Object) channelIterator3.next());
                                    function12 = function13;
                                    channelIterator = channelIterator3;
                                    channelsKt__Channels_commonKt$consumeEach$3.L$0 = receiveChannel3;
                                    channelsKt__Channels_commonKt$consumeEach$3.L$1 = function12;
                                    channelsKt__Channels_commonKt$consumeEach$3.L$2 = receiveChannel2;
                                    channelsKt__Channels_commonKt$consumeEach$3.L$3 = th2;
                                    channelsKt__Channels_commonKt$consumeEach$3.L$4 = receiveChannel4;
                                    channelsKt__Channels_commonKt$consumeEach$3.L$5 = channelIterator;
                                    channelsKt__Channels_commonKt$consumeEach$3.label = 1;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$consumeEach$3);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    function13 = function12;
                                    obj2 = hasNext;
                                    obj = obj;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj2).booleanValue()) {
                                        return Unit.INSTANCE;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            receiveChannel2 = receiveChannel5;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } finally {
            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(receiveChannel2, th);
            InlineMarker.finallyEnd(1);
        }
        channelsKt__Channels_commonKt$consumeEach$3 = new ChannelsKt__Channels_commonKt$consumeEach$3(continuation);
        Object obj22 = channelsKt__Channels_commonKt$consumeEach$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$consumeEach$3.label;
        if (i != 0) {
        }
    }

    @ExperimentalCoroutinesApi
    @Nullable
    private static final Object consumeEach$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    function1.invoke(it2.next());
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return unit;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0098 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a4 A[Catch: all -> 0x00c6, TryCatch #0 {all -> 0x00c6, blocks: (B:21:0x0080, B:25:0x009c, B:27:0x00a4, B:28:0x00b8), top: B:39:0x009c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b8 A[Catch: all -> 0x00c6, TRY_LEAVE, TryCatch #0 {all -> 0x00c6, blocks: (B:21:0x0080, B:25:0x009c, B:27:0x00a4, B:28:0x00b8), top: B:39:0x009c }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0099 -> B:39:0x009c). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object consumeEachIndexed(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super IndexedValue<? extends E>, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        ChannelsKt__Channels_commonKt$consumeEachIndexed$1 channelsKt__Channels_commonKt$consumeEachIndexed$1;
        Object coroutine_suspended;
        int i;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        Object obj;
        Ref.IntRef intRef;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Function1<? super IndexedValue<? extends E>, Unit> function12;
        ReceiveChannel<? extends E> receiveChannel5;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$consumeEachIndexed$1) {
            channelsKt__Channels_commonKt$consumeEachIndexed$1 = (ChannelsKt__Channels_commonKt$consumeEachIndexed$1) continuation;
            int i2 = channelsKt__Channels_commonKt$consumeEachIndexed$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$consumeEachIndexed$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$consumeEachIndexed$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$consumeEachIndexed$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    Ref.IntRef intRef2 = new Ref.IntRef();
                    intRef2.element = 0;
                    th2 = null;
                    try {
                        receiveChannel2 = receiveChannel;
                        receiveChannel3 = receiveChannel2;
                        intRef = intRef2;
                        obj = coroutine_suspended;
                        channelIterator = receiveChannel.iterator();
                        receiveChannel5 = receiveChannel3;
                        receiveChannel4 = receiveChannel5;
                        function12 = function1;
                        channelsKt__Channels_commonKt$consumeEachIndexed$1.L$0 = receiveChannel5;
                        channelsKt__Channels_commonKt$consumeEachIndexed$1.L$1 = function12;
                        channelsKt__Channels_commonKt$consumeEachIndexed$1.L$2 = intRef;
                        channelsKt__Channels_commonKt$consumeEachIndexed$1.L$3 = receiveChannel4;
                        channelsKt__Channels_commonKt$consumeEachIndexed$1.L$4 = receiveChannel2;
                        channelsKt__Channels_commonKt$consumeEachIndexed$1.L$5 = th2;
                        channelsKt__Channels_commonKt$consumeEachIndexed$1.L$6 = receiveChannel3;
                        channelsKt__Channels_commonKt$consumeEachIndexed$1.L$7 = channelIterator;
                        channelsKt__Channels_commonKt$consumeEachIndexed$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$consumeEachIndexed$1);
                        if (hasNext != obj) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$consumeEachIndexed$1.L$7;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$consumeEachIndexed$1.L$6;
                    th2 = (Throwable) channelsKt__Channels_commonKt$consumeEachIndexed$1.L$5;
                    ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$consumeEachIndexed$1.L$4;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$consumeEachIndexed$1.L$3;
                    intRef = (Ref.IntRef) channelsKt__Channels_commonKt$consumeEachIndexed$1.L$2;
                    function12 = (Function1) channelsKt__Channels_commonKt$consumeEachIndexed$1.L$1;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$consumeEachIndexed$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        receiveChannel2 = receiveChannel6;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        try {
                            if (!((Boolean) obj2).booleanValue()) {
                                Object next = channelIterator3.next();
                                int i3 = intRef.element;
                                intRef.element = i3 + 1;
                                function12.invoke(new IndexedValue(i3, next));
                                channelIterator = channelIterator3;
                                channelsKt__Channels_commonKt$consumeEachIndexed$1.L$0 = receiveChannel5;
                                channelsKt__Channels_commonKt$consumeEachIndexed$1.L$1 = function12;
                                channelsKt__Channels_commonKt$consumeEachIndexed$1.L$2 = intRef;
                                channelsKt__Channels_commonKt$consumeEachIndexed$1.L$3 = receiveChannel4;
                                channelsKt__Channels_commonKt$consumeEachIndexed$1.L$4 = receiveChannel2;
                                channelsKt__Channels_commonKt$consumeEachIndexed$1.L$5 = th2;
                                channelsKt__Channels_commonKt$consumeEachIndexed$1.L$6 = receiveChannel3;
                                channelsKt__Channels_commonKt$consumeEachIndexed$1.L$7 = channelIterator;
                                channelsKt__Channels_commonKt$consumeEachIndexed$1.label = 1;
                                hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$consumeEachIndexed$1);
                                if (hasNext != obj) {
                                    return obj;
                                }
                                receiveChannel5 = receiveChannel5;
                                obj2 = hasNext;
                                channelIterator3 = channelIterator;
                                if (!((Boolean) obj2).booleanValue()) {
                                    Unit unit = Unit.INSTANCE;
                                    InlineMarker.finallyStart(1);
                                    ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                    InlineMarker.finallyEnd(1);
                                    return Unit.INSTANCE;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                throw th;
                            } catch (Throwable th5) {
                                InlineMarker.finallyStart(1);
                                ChannelsKt.cancelConsumed(receiveChannel2, th);
                                InlineMarker.finallyEnd(1);
                                throw th5;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        receiveChannel2 = receiveChannel6;
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$consumeEachIndexed$1 = new ChannelsKt__Channels_commonKt$consumeEachIndexed$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$consumeEachIndexed$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$consumeEachIndexed$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #1 {all -> 0x0055, blocks: (B:12:0x0049, B:27:0x0095, B:29:0x009d, B:35:0x00af, B:36:0x00cd), top: B:48:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00af A[Catch: all -> 0x0055, TRY_ENTER, TryCatch #1 {all -> 0x0055, blocks: (B:12:0x0049, B:27:0x0095, B:29:0x009d, B:35:0x00af, B:36:0x00cd), top: B:48:0x0049 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008f -> B:27:0x0095). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object elementAt(@NotNull ReceiveChannel<? extends E> receiveChannel, int i, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$elementAt$1 channelsKt__Channels_commonKt$elementAt$1;
        Object coroutine_suspended;
        int i2;
        Object obj;
        int i3;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel3;
        ChannelIterator<? extends E> channelIterator;
        ReceiveChannel<? extends E> receiveChannel4;
        int i4;
        ReceiveChannel<? extends E> receiveChannel5;
        ReceiveChannel<? extends E> receiveChannel6;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$elementAt$1) {
            channelsKt__Channels_commonKt$elementAt$1 = (ChannelsKt__Channels_commonKt$elementAt$1) continuation;
            int i5 = channelsKt__Channels_commonKt$elementAt$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$elementAt$1.label = i5 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$elementAt$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = channelsKt__Channels_commonKt$elementAt$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj2);
                    th = null;
                    try {
                        if (i >= 0) {
                            receiveChannel2 = receiveChannel;
                            obj = coroutine_suspended;
                            channelIterator = receiveChannel.iterator();
                            i3 = 0;
                            receiveChannel4 = receiveChannel2;
                            receiveChannel3 = receiveChannel4;
                            i4 = i;
                            receiveChannel5 = receiveChannel3;
                            channelsKt__Channels_commonKt$elementAt$1.L$0 = receiveChannel5;
                            channelsKt__Channels_commonKt$elementAt$1.I$0 = i4;
                            channelsKt__Channels_commonKt$elementAt$1.L$1 = receiveChannel4;
                            channelsKt__Channels_commonKt$elementAt$1.L$2 = receiveChannel3;
                            channelsKt__Channels_commonKt$elementAt$1.L$3 = th;
                            channelsKt__Channels_commonKt$elementAt$1.L$4 = receiveChannel2;
                            channelsKt__Channels_commonKt$elementAt$1.L$5 = channelIterator;
                            channelsKt__Channels_commonKt$elementAt$1.I$1 = i3;
                            channelsKt__Channels_commonKt$elementAt$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$elementAt$1);
                            if (hasNext != obj) {
                            }
                        } else {
                            Boxing.boxInt(i).intValue();
                            throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + i + '.');
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        receiveChannel6 = receiveChannel;
                        throw th;
                    }
                } else if (i2 == 1) {
                    int i6 = channelsKt__Channels_commonKt$elementAt$1.I$1;
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$elementAt$1.L$5;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$elementAt$1.L$4;
                    th = (Throwable) channelsKt__Channels_commonKt$elementAt$1.L$3;
                    receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$elementAt$1.L$2;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$elementAt$1.L$1;
                    i4 = channelsKt__Channels_commonKt$elementAt$1.I$0;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$elementAt$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        hasNext = obj2;
                        obj = coroutine_suspended;
                        channelsKt__Channels_commonKt$elementAt$1 = channelsKt__Channels_commonKt$elementAt$1;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        if (!((Boolean) hasNext).booleanValue()) {
                            Object next = channelIterator3.next();
                            i3 = i6 + 1;
                            if (i4 == i6) {
                                return next;
                            }
                            receiveChannel3 = receiveChannel6;
                            channelIterator = channelIterator3;
                            try {
                                channelsKt__Channels_commonKt$elementAt$1.L$0 = receiveChannel5;
                                channelsKt__Channels_commonKt$elementAt$1.I$0 = i4;
                                channelsKt__Channels_commonKt$elementAt$1.L$1 = receiveChannel4;
                                channelsKt__Channels_commonKt$elementAt$1.L$2 = receiveChannel3;
                                channelsKt__Channels_commonKt$elementAt$1.L$3 = th;
                                channelsKt__Channels_commonKt$elementAt$1.L$4 = receiveChannel2;
                                channelsKt__Channels_commonKt$elementAt$1.L$5 = channelIterator;
                                channelsKt__Channels_commonKt$elementAt$1.I$1 = i3;
                                channelsKt__Channels_commonKt$elementAt$1.label = 1;
                                hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$elementAt$1);
                                if (hasNext != obj) {
                                    return obj;
                                }
                                receiveChannel5 = receiveChannel5;
                                i6 = i3;
                                receiveChannel2 = receiveChannel2;
                                receiveChannel6 = receiveChannel3;
                                channelsKt__Channels_commonKt$elementAt$1 = channelsKt__Channels_commonKt$elementAt$1;
                                channelIterator3 = channelIterator;
                                if (!((Boolean) hasNext).booleanValue()) {
                                    Boxing.boxInt(i4).intValue();
                                    throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + i4 + '.');
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                receiveChannel6 = receiveChannel3;
                                try {
                                    throw th;
                                } finally {
                                    ChannelsKt.cancelConsumed(receiveChannel6, th);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$elementAt$1 = new ChannelsKt__Channels_commonKt$elementAt$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$elementAt$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = channelsKt__Channels_commonKt$elementAt$1.label;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3 A[Catch: all -> 0x00cd, TRY_LEAVE, TryCatch #2 {all -> 0x00cd, blocks: (B:26:0x007d, B:30:0x009b, B:32:0x00a3, B:38:0x00ba), top: B:52:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ba A[Catch: all -> 0x00cd, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00cd, blocks: (B:26:0x007d, B:30:0x009b, B:32:0x00a3, B:38:0x00ba), top: B:52:0x007d }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0096 -> B:30:0x009b). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object elementAtOrElse(@NotNull ReceiveChannel<? extends E> receiveChannel, int i, @NotNull Function1<? super Integer, ? extends E> function1, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$elementAtOrElse$1 channelsKt__Channels_commonKt$elementAtOrElse$1;
        Object coroutine_suspended;
        int i2;
        int i3;
        Function1<? super Integer, ? extends E> function12;
        int i4;
        ReceiveChannel<? extends E> receiveChannel2;
        ChannelIterator<? extends E> channelIterator;
        Object obj;
        int i5;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel4;
        Object hasNext;
        Throwable th2;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$elementAtOrElse$1) {
                channelsKt__Channels_commonKt$elementAtOrElse$1 = (ChannelsKt__Channels_commonKt$elementAtOrElse$1) continuation;
                int i6 = channelsKt__Channels_commonKt$elementAtOrElse$1.label;
                if ((i6 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$elementAtOrElse$1.label = i6 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$elementAtOrElse$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i2 = channelsKt__Channels_commonKt$elementAtOrElse$1.label;
                    i3 = 1;
                    if (i2 != 0) {
                        ResultKt.throwOnFailure(obj2);
                        Throwable th3 = null;
                        try {
                            if (i < 0) {
                                Object invoke = function1.invoke(Boxing.boxInt(i));
                                int i7 = 4;
                                return invoke;
                            }
                            th = th3;
                            obj = coroutine_suspended;
                            i5 = 0;
                            receiveChannel4 = receiveChannel;
                            function12 = function1;
                            i4 = i;
                            receiveChannel2 = receiveChannel4;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel3 = receiveChannel2;
                            channelsKt__Channels_commonKt$elementAtOrElse$1.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$elementAtOrElse$1.I$0 = i4;
                            channelsKt__Channels_commonKt$elementAtOrElse$1.L$1 = function12;
                            channelsKt__Channels_commonKt$elementAtOrElse$1.L$2 = receiveChannel4;
                            channelsKt__Channels_commonKt$elementAtOrElse$1.L$3 = th;
                            channelsKt__Channels_commonKt$elementAtOrElse$1.L$4 = receiveChannel3;
                            channelsKt__Channels_commonKt$elementAtOrElse$1.I$1 = i5;
                            channelsKt__Channels_commonKt$elementAtOrElse$1.L$5 = channelIterator;
                            channelsKt__Channels_commonKt$elementAtOrElse$1.label = i3;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$elementAtOrElse$1);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            receiveChannel4 = receiveChannel;
                        }
                    } else if (i2 == i3) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$elementAtOrElse$1.L$5;
                        int i8 = channelsKt__Channels_commonKt$elementAtOrElse$1.I$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$elementAtOrElse$1.L$4;
                        th = (Throwable) channelsKt__Channels_commonKt$elementAtOrElse$1.L$3;
                        ReceiveChannel<? extends E> receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$elementAtOrElse$1.L$2;
                        Function1<? super Integer, ? extends E> function13 = (Function1) channelsKt__Channels_commonKt$elementAtOrElse$1.L$1;
                        i4 = channelsKt__Channels_commonKt$elementAtOrElse$1.I$0;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$elementAtOrElse$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel4 = receiveChannel5;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            if (!((Boolean) obj2).booleanValue()) {
                                Object next = channelIterator3.next();
                                i5 = i8 + 1;
                                if (i4 == i8) {
                                    int i9 = 3;
                                    return next;
                                }
                                function12 = function13;
                                channelIterator = channelIterator3;
                                try {
                                    channelsKt__Channels_commonKt$elementAtOrElse$1.L$0 = receiveChannel2;
                                    channelsKt__Channels_commonKt$elementAtOrElse$1.I$0 = i4;
                                    channelsKt__Channels_commonKt$elementAtOrElse$1.L$1 = function12;
                                    channelsKt__Channels_commonKt$elementAtOrElse$1.L$2 = receiveChannel4;
                                    channelsKt__Channels_commonKt$elementAtOrElse$1.L$3 = th;
                                    channelsKt__Channels_commonKt$elementAtOrElse$1.L$4 = receiveChannel3;
                                    channelsKt__Channels_commonKt$elementAtOrElse$1.I$1 = i5;
                                    channelsKt__Channels_commonKt$elementAtOrElse$1.L$5 = channelIterator;
                                    channelsKt__Channels_commonKt$elementAtOrElse$1.label = i3;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$elementAtOrElse$1);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    receiveChannel2 = receiveChannel2;
                                    i8 = i5;
                                    function13 = function12;
                                    obj2 = hasNext;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj2).booleanValue()) {
                                        int i10 = 2;
                                        return function13.invoke(Boxing.boxInt(i4));
                                    }
                                } catch (Throwable th5) {
                                    th2 = th5;
                                }
                            }
                        } catch (Throwable th6) {
                            th2 = th6;
                            receiveChannel4 = receiveChannel5;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th2;
                }
            }
            throw th2;
        } finally {
            InlineMarker.finallyStart(i3);
            ChannelsKt.cancelConsumed(receiveChannel4, th2);
            InlineMarker.finallyEnd(i3);
        }
        channelsKt__Channels_commonKt$elementAtOrElse$1 = new ChannelsKt__Channels_commonKt$elementAtOrElse$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$elementAtOrElse$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = channelsKt__Channels_commonKt$elementAtOrElse$1.label;
        i3 = 1;
        if (i2 != 0) {
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object elementAtOrElse$$forInline(@NotNull ReceiveChannel receiveChannel, int i, @NotNull Function1 function1, @NotNull Continuation continuation) {
        Object invoke;
        int i2;
        int i3 = 1;
        th = null;
        try {
            if (i >= 0) {
                ChannelIterator it2 = receiveChannel.iterator();
                int i4 = 0;
                while (true) {
                    InlineMarker.mark(0);
                    Object hasNext = it2.hasNext(continuation);
                    InlineMarker.mark(i3);
                    if (!((Boolean) hasNext).booleanValue()) {
                        invoke = function1.invoke(Integer.valueOf(i));
                        i2 = 2;
                        InlineMarker.finallyStart(2);
                        break;
                    }
                    Object next = it2.next();
                    i4++;
                    if (i == i4) {
                        i3 = 3;
                        return next;
                    }
                }
            } else {
                invoke = function1.invoke(Integer.valueOf(i));
                i2 = 4;
                InlineMarker.finallyStart(4);
            }
            ChannelsKt.cancelConsumed(receiveChannel, th);
            InlineMarker.finallyEnd(i2);
            return invoke;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #0 {all -> 0x00a4, blocks: (B:25:0x006a, B:29:0x0087, B:31:0x008f), top: B:46:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0 A[DONT_GENERATE] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0081 -> B:29:0x0087). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object elementAtOrNull(@NotNull ReceiveChannel<? extends E> receiveChannel, int i, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$elementAtOrNull$1 channelsKt__Channels_commonKt$elementAtOrNull$1;
        Object coroutine_suspended;
        int i2;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        int i3;
        ReceiveChannel<? extends E> receiveChannel3;
        ChannelIterator<? extends E> channelIterator;
        Object obj;
        int i4;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th2;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$elementAtOrNull$1) {
                channelsKt__Channels_commonKt$elementAtOrNull$1 = (ChannelsKt__Channels_commonKt$elementAtOrNull$1) continuation;
                int i5 = channelsKt__Channels_commonKt$elementAtOrNull$1.label;
                if ((i5 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$elementAtOrNull$1.label = i5 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$elementAtOrNull$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i2 = channelsKt__Channels_commonKt$elementAtOrNull$1.label;
                    Throwable th3 = null;
                    if (i2 != 0) {
                        ResultKt.throwOnFailure(obj2);
                        if (i < 0) {
                            return th3;
                        }
                        try {
                            receiveChannel4 = receiveChannel;
                            i3 = i;
                            obj = coroutine_suspended;
                            i4 = 0;
                            receiveChannel3 = receiveChannel4;
                            receiveChannel2 = receiveChannel3;
                            channelIterator = receiveChannel.iterator();
                            th2 = th3;
                            channelsKt__Channels_commonKt$elementAtOrNull$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$elementAtOrNull$1.I$0 = i3;
                            channelsKt__Channels_commonKt$elementAtOrNull$1.L$1 = receiveChannel2;
                            channelsKt__Channels_commonKt$elementAtOrNull$1.L$2 = th2;
                            channelsKt__Channels_commonKt$elementAtOrNull$1.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$elementAtOrNull$1.I$1 = i4;
                            channelsKt__Channels_commonKt$elementAtOrNull$1.L$4 = channelIterator;
                            channelsKt__Channels_commonKt$elementAtOrNull$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$elementAtOrNull$1);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            receiveChannel2 = receiveChannel;
                        }
                    } else if (i2 == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$elementAtOrNull$1.L$4;
                        int i6 = channelsKt__Channels_commonKt$elementAtOrNull$1.I$1;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$elementAtOrNull$1.L$3;
                        th2 = (Throwable) channelsKt__Channels_commonKt$elementAtOrNull$1.L$2;
                        ReceiveChannel<? extends E> receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$elementAtOrNull$1.L$1;
                        int i7 = channelsKt__Channels_commonKt$elementAtOrNull$1.I$0;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$elementAtOrNull$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel2 = receiveChannel5;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            if (!((Boolean) obj2).booleanValue()) {
                                Object next = channelIterator3.next();
                                i4 = i6 + 1;
                                if (i7 == i6) {
                                    return next;
                                }
                                i3 = i7;
                                channelIterator = channelIterator3;
                                try {
                                    channelsKt__Channels_commonKt$elementAtOrNull$1.L$0 = receiveChannel3;
                                    channelsKt__Channels_commonKt$elementAtOrNull$1.I$0 = i3;
                                    channelsKt__Channels_commonKt$elementAtOrNull$1.L$1 = receiveChannel2;
                                    channelsKt__Channels_commonKt$elementAtOrNull$1.L$2 = th2;
                                    channelsKt__Channels_commonKt$elementAtOrNull$1.L$3 = receiveChannel4;
                                    channelsKt__Channels_commonKt$elementAtOrNull$1.I$1 = i4;
                                    channelsKt__Channels_commonKt$elementAtOrNull$1.L$4 = channelIterator;
                                    channelsKt__Channels_commonKt$elementAtOrNull$1.label = 1;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$elementAtOrNull$1);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    receiveChannel3 = receiveChannel3;
                                    i6 = i4;
                                    obj = obj;
                                    i7 = i3;
                                    obj2 = hasNext;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj2).booleanValue()) {
                                        return th3;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            receiveChannel2 = receiveChannel5;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } finally {
            ChannelsKt.cancelConsumed(receiveChannel2, th);
        }
        channelsKt__Channels_commonKt$elementAtOrNull$1 = new ChannelsKt__Channels_commonKt$elementAtOrNull$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$elementAtOrNull$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = channelsKt__Channels_commonKt$elementAtOrNull$1.label;
        Throwable th32 = null;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #1 {all -> 0x0052, blocks: (B:12:0x0046, B:20:0x006d, B:24:0x008a, B:26:0x0092, B:30:0x00b0), top: B:41:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b0 A[Catch: all -> 0x0052, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0052, blocks: (B:12:0x0046, B:20:0x006d, B:24:0x008a, B:26:0x0092, B:30:0x00b0), top: B:41:0x0046 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0086 -> B:24:0x008a). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object find(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$find$1 channelsKt__Channels_commonKt$find$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel5;
        ReceiveChannel<? extends E> receiveChannel6;
        Function1<? super E, Boolean> function12;
        Object obj;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$find$1) {
            channelsKt__Channels_commonKt$find$1 = (ChannelsKt__Channels_commonKt$find$1) continuation;
            int i2 = channelsKt__Channels_commonKt$find$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$find$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$find$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$find$1.label;
                int i3 = 1;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    try {
                        receiveChannel5 = receiveChannel;
                        receiveChannel2 = receiveChannel5;
                        receiveChannel4 = receiveChannel2;
                        obj = coroutine_suspended;
                        th2 = null;
                        receiveChannel6 = receiveChannel4;
                        channelIterator = receiveChannel.iterator();
                        function12 = function1;
                        receiveChannel3 = receiveChannel6;
                        channelsKt__Channels_commonKt$find$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$find$1.L$1 = function12;
                        channelsKt__Channels_commonKt$find$1.L$2 = receiveChannel6;
                        channelsKt__Channels_commonKt$find$1.L$3 = receiveChannel5;
                        channelsKt__Channels_commonKt$find$1.L$4 = receiveChannel2;
                        channelsKt__Channels_commonKt$find$1.L$5 = th2;
                        channelsKt__Channels_commonKt$find$1.L$6 = receiveChannel4;
                        channelsKt__Channels_commonKt$find$1.L$7 = channelIterator;
                        channelsKt__Channels_commonKt$find$1.label = i3;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$find$1);
                        if (hasNext != obj) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == i3) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$find$1.L$7;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$find$1.L$6;
                    th2 = (Throwable) channelsKt__Channels_commonKt$find$1.L$5;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$find$1.L$4;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$find$1.L$3;
                    receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$find$1.L$2;
                    Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$find$1.L$1;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$find$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        if (!((Boolean) obj2).booleanValue()) {
                            Object obj3 = (Object) channelIterator3.next();
                            if (function13.invoke(obj3).booleanValue()) {
                                int i4 = 2;
                                return obj3;
                            }
                            function12 = function13;
                            channelIterator = channelIterator3;
                            channelsKt__Channels_commonKt$find$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$find$1.L$1 = function12;
                            channelsKt__Channels_commonKt$find$1.L$2 = receiveChannel6;
                            channelsKt__Channels_commonKt$find$1.L$3 = receiveChannel5;
                            channelsKt__Channels_commonKt$find$1.L$4 = receiveChannel2;
                            channelsKt__Channels_commonKt$find$1.L$5 = th2;
                            channelsKt__Channels_commonKt$find$1.L$6 = receiveChannel4;
                            channelsKt__Channels_commonKt$find$1.L$7 = channelIterator;
                            channelsKt__Channels_commonKt$find$1.label = i3;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$find$1);
                            if (hasNext != obj) {
                                return obj;
                            }
                            function13 = function12;
                            obj2 = hasNext;
                            obj = obj;
                            channelIterator3 = channelIterator;
                            if (!((Boolean) obj2).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                return null;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(i3);
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            InlineMarker.finallyEnd(i3);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$find$1 = new ChannelsKt__Channels_commonKt$find$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$find$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$find$1.label;
        int i32 = 1;
        if (i != 0) {
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0 A[Catch: all -> 0x0056, TryCatch #1 {all -> 0x0056, blocks: (B:12:0x004a, B:20:0x0079, B:24:0x0098, B:26:0x00a0, B:28:0x00b0, B:30:0x00b5), top: B:41:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b5 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #1 {all -> 0x0056, blocks: (B:12:0x004a, B:20:0x0079, B:24:0x0098, B:26:0x00a0, B:28:0x00b0, B:30:0x00b5), top: B:41:0x004a }] */
    /* JADX WARN: Type inference failed for: r15v5, types: [T, java.lang.Object] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0094 -> B:24:0x0098). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object findLast(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$findLast$1 channelsKt__Channels_commonKt$findLast$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        ReceiveChannel<? extends E> receiveChannel4;
        Ref.ObjectRef objectRef;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel5;
        ReceiveChannel<? extends E> receiveChannel6;
        Function1<? super E, Boolean> function12;
        Object obj;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$findLast$1) {
            channelsKt__Channels_commonKt$findLast$1 = (ChannelsKt__Channels_commonKt$findLast$1) continuation;
            int i2 = channelsKt__Channels_commonKt$findLast$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$findLast$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$findLast$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$findLast$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = null;
                    try {
                        receiveChannel4 = receiveChannel;
                        objectRef = objectRef2;
                        obj = coroutine_suspended;
                        th2 = null;
                        receiveChannel6 = receiveChannel4;
                        receiveChannel2 = receiveChannel6;
                        function12 = function1;
                        channelIterator = receiveChannel.iterator();
                        receiveChannel3 = receiveChannel2;
                        receiveChannel5 = receiveChannel3;
                        channelsKt__Channels_commonKt$findLast$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$findLast$1.L$1 = function12;
                        channelsKt__Channels_commonKt$findLast$1.L$2 = receiveChannel6;
                        channelsKt__Channels_commonKt$findLast$1.L$3 = objectRef;
                        channelsKt__Channels_commonKt$findLast$1.L$4 = receiveChannel5;
                        channelsKt__Channels_commonKt$findLast$1.L$5 = receiveChannel2;
                        channelsKt__Channels_commonKt$findLast$1.L$6 = th2;
                        channelsKt__Channels_commonKt$findLast$1.L$7 = receiveChannel4;
                        channelsKt__Channels_commonKt$findLast$1.L$8 = channelIterator;
                        channelsKt__Channels_commonKt$findLast$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$findLast$1);
                        if (hasNext != obj) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$findLast$1.L$8;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$findLast$1.L$7;
                    th2 = (Throwable) channelsKt__Channels_commonKt$findLast$1.L$6;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$findLast$1.L$5;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$findLast$1.L$4;
                    objectRef = (Ref.ObjectRef) channelsKt__Channels_commonKt$findLast$1.L$3;
                    receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$findLast$1.L$2;
                    Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$findLast$1.L$1;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$findLast$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        if (!((Boolean) obj2).booleanValue()) {
                            ?? r15 = (Object) channelIterator3.next();
                            if (function13.invoke(r15).booleanValue()) {
                                objectRef.element = r15;
                            }
                            function12 = function13;
                            channelIterator = channelIterator3;
                            channelsKt__Channels_commonKt$findLast$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$findLast$1.L$1 = function12;
                            channelsKt__Channels_commonKt$findLast$1.L$2 = receiveChannel6;
                            channelsKt__Channels_commonKt$findLast$1.L$3 = objectRef;
                            channelsKt__Channels_commonKt$findLast$1.L$4 = receiveChannel5;
                            channelsKt__Channels_commonKt$findLast$1.L$5 = receiveChannel2;
                            channelsKt__Channels_commonKt$findLast$1.L$6 = th2;
                            channelsKt__Channels_commonKt$findLast$1.L$7 = receiveChannel4;
                            channelsKt__Channels_commonKt$findLast$1.L$8 = channelIterator;
                            channelsKt__Channels_commonKt$findLast$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$findLast$1);
                            if (hasNext != obj) {
                                return obj;
                            }
                            function13 = function12;
                            obj2 = hasNext;
                            obj = obj;
                            channelIterator3 = channelIterator;
                            if (!((Boolean) obj2).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                InlineMarker.finallyStart(1);
                                ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                InlineMarker.finallyEnd(1);
                                return objectRef.element;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } catch (Throwable th5) {
                            InlineMarker.finallyStart(1);
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            InlineMarker.finallyEnd(1);
                            throw th5;
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$findLast$1 = new ChannelsKt__Channels_commonKt$findLast$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$findLast$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$findLast$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #1 {all -> 0x003d, blocks: (B:12:0x0039, B:21:0x0067, B:23:0x006f, B:26:0x0077, B:27:0x007e), top: B:36:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077 A[Catch: all -> 0x003d, TRY_ENTER, TryCatch #1 {all -> 0x003d, blocks: (B:12:0x0039, B:21:0x0067, B:23:0x006f, B:26:0x0077, B:27:0x007e), top: B:36:0x0039 }] */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object first(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$first$1 channelsKt__Channels_commonKt$first$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ChannelIterator channelIterator;
        Throwable th2;
        if (continuation instanceof ChannelsKt__Channels_commonKt$first$1) {
            channelsKt__Channels_commonKt$first$1 = (ChannelsKt__Channels_commonKt$first$1) continuation;
            int i2 = channelsKt__Channels_commonKt$first$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$first$1.label = i2 - Integer.MIN_VALUE;
                obj = channelsKt__Channels_commonKt$first$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$first$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        ChannelIterator<? extends E> it2 = receiveChannel.iterator();
                        channelsKt__Channels_commonKt$first$1.L$0 = receiveChannel;
                        channelsKt__Channels_commonKt$first$1.L$1 = receiveChannel;
                        channelsKt__Channels_commonKt$first$1.L$2 = null;
                        channelsKt__Channels_commonKt$first$1.L$3 = receiveChannel;
                        channelsKt__Channels_commonKt$first$1.L$4 = it2;
                        channelsKt__Channels_commonKt$first$1.label = 1;
                        Object hasNext = it2.hasNext(channelsKt__Channels_commonKt$first$1);
                        if (hasNext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        th2 = null;
                        obj = hasNext;
                        receiveChannel2 = receiveChannel;
                        channelIterator = it2;
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$first$1.L$4;
                    ReceiveChannel receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$first$1.L$3;
                    th2 = (Throwable) channelsKt__Channels_commonKt$first$1.L$2;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$first$1.L$1;
                    ReceiveChannel receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$first$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } finally {
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (!((Boolean) obj).booleanValue()) {
                    return channelIterator.next();
                }
                throw new NoSuchElementException("ReceiveChannel is empty.");
            }
        }
        channelsKt__Channels_commonKt$first$1 = new ChannelsKt__Channels_commonKt$first$1(continuation);
        obj = channelsKt__Channels_commonKt$first$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$first$1.label;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c A[Catch: all -> 0x00bd, TRY_LEAVE, TryCatch #1 {all -> 0x00bd, blocks: (B:21:0x0069, B:25:0x0084, B:27:0x008c, B:32:0x00aa), top: B:44:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa A[Catch: all -> 0x00bd, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00bd, blocks: (B:21:0x0069, B:25:0x0084, B:27:0x008c, B:32:0x00aa), top: B:44:0x0069 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0080 -> B:25:0x0084). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object first(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$first$3 channelsKt__Channels_commonKt$first$3;
        Object coroutine_suspended;
        int i;
        int i2;
        Function1<? super E, Boolean> function12;
        ReceiveChannel<? extends E> receiveChannel2;
        ChannelIterator<? extends E> channelIterator;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        Object hasNext;
        Throwable th2;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$first$3) {
                channelsKt__Channels_commonKt$first$3 = (ChannelsKt__Channels_commonKt$first$3) continuation;
                int i3 = channelsKt__Channels_commonKt$first$3.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$first$3.label = i3 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$first$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$first$3.label;
                    i2 = 1;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        th = null;
                        try {
                            receiveChannel3 = receiveChannel;
                            obj = coroutine_suspended;
                            receiveChannel5 = receiveChannel3;
                            function12 = function1;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel2 = receiveChannel5;
                            receiveChannel4 = receiveChannel2;
                            channelsKt__Channels_commonKt$first$3.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$first$3.L$1 = function12;
                            channelsKt__Channels_commonKt$first$3.L$2 = receiveChannel5;
                            channelsKt__Channels_commonKt$first$3.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$first$3.L$4 = th;
                            channelsKt__Channels_commonKt$first$3.L$5 = receiveChannel3;
                            channelsKt__Channels_commonKt$first$3.L$6 = channelIterator;
                            channelsKt__Channels_commonKt$first$3.label = i2;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$first$3);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            receiveChannel4 = receiveChannel;
                        }
                    } else if (i == i2) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$first$3.L$6;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$first$3.L$5;
                        th = (Throwable) channelsKt__Channels_commonKt$first$3.L$4;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$first$3.L$3;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$first$3.L$2;
                        Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$first$3.L$1;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$first$3.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel4 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            if (!((Boolean) obj2).booleanValue()) {
                                Object obj3 = (Object) channelIterator3.next();
                                if (function13.invoke(obj3).booleanValue()) {
                                    int i4 = 2;
                                    return obj3;
                                }
                                function12 = function13;
                                channelIterator = channelIterator3;
                                try {
                                    channelsKt__Channels_commonKt$first$3.L$0 = receiveChannel2;
                                    channelsKt__Channels_commonKt$first$3.L$1 = function12;
                                    channelsKt__Channels_commonKt$first$3.L$2 = receiveChannel5;
                                    channelsKt__Channels_commonKt$first$3.L$3 = receiveChannel4;
                                    channelsKt__Channels_commonKt$first$3.L$4 = th;
                                    channelsKt__Channels_commonKt$first$3.L$5 = receiveChannel3;
                                    channelsKt__Channels_commonKt$first$3.L$6 = channelIterator;
                                    channelsKt__Channels_commonKt$first$3.label = i2;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$first$3);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    function13 = function12;
                                    obj2 = hasNext;
                                    obj = obj;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj2).booleanValue()) {
                                        Unit unit = Unit.INSTANCE;
                                        InlineMarker.finallyStart(i2);
                                        ChannelsKt.cancelConsumed(receiveChannel4, th);
                                        InlineMarker.finallyEnd(i2);
                                        throw new NoSuchElementException("ReceiveChannel contains no element matching the predicate.");
                                    }
                                } catch (Throwable th4) {
                                    th2 = th4;
                                }
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                            receiveChannel4 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th2;
                }
            }
            throw th2;
        } finally {
            InlineMarker.finallyStart(i2);
            ChannelsKt.cancelConsumed(receiveChannel4, th2);
            InlineMarker.finallyEnd(i2);
        }
        channelsKt__Channels_commonKt$first$3 = new ChannelsKt__Channels_commonKt$first$3(continuation);
        Object obj22 = channelsKt__Channels_commonKt$first$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$first$3.label;
        i2 = 1;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074 A[Catch: all -> 0x003e, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x003e, blocks: (B:12:0x003a, B:22:0x0068, B:26:0x0074), top: B:38:0x003a }] */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object firstOrNull(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$firstOrNull$1 channelsKt__Channels_commonKt$firstOrNull$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ChannelIterator channelIterator;
        Throwable th2;
        if (continuation instanceof ChannelsKt__Channels_commonKt$firstOrNull$1) {
            channelsKt__Channels_commonKt$firstOrNull$1 = (ChannelsKt__Channels_commonKt$firstOrNull$1) continuation;
            int i2 = channelsKt__Channels_commonKt$firstOrNull$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$firstOrNull$1.label = i2 - Integer.MIN_VALUE;
                obj = channelsKt__Channels_commonKt$firstOrNull$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$firstOrNull$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        ChannelIterator<? extends E> it2 = receiveChannel.iterator();
                        channelsKt__Channels_commonKt$firstOrNull$1.L$0 = receiveChannel;
                        channelsKt__Channels_commonKt$firstOrNull$1.L$1 = receiveChannel;
                        channelsKt__Channels_commonKt$firstOrNull$1.L$2 = null;
                        channelsKt__Channels_commonKt$firstOrNull$1.L$3 = receiveChannel;
                        channelsKt__Channels_commonKt$firstOrNull$1.L$4 = it2;
                        channelsKt__Channels_commonKt$firstOrNull$1.label = 1;
                        Object hasNext = it2.hasNext(channelsKt__Channels_commonKt$firstOrNull$1);
                        if (hasNext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel = receiveChannel;
                        channelIterator = it2;
                        obj = hasNext;
                        th2 = null;
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                } else if (i == 1) {
                    channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$firstOrNull$1.L$4;
                    ReceiveChannel receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$firstOrNull$1.L$3;
                    th2 = (Throwable) channelsKt__Channels_commonKt$firstOrNull$1.L$2;
                    receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$firstOrNull$1.L$1;
                    ReceiveChannel receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$firstOrNull$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } finally {
                            ChannelsKt.cancelConsumed(receiveChannel, th);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((Boolean) obj).booleanValue()) {
                    return null;
                }
                return channelIterator.next();
            }
        }
        channelsKt__Channels_commonKt$firstOrNull$1 = new ChannelsKt__Channels_commonKt$firstOrNull$1(continuation);
        obj = channelsKt__Channels_commonKt$firstOrNull$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$firstOrNull$1.label;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c A[Catch: all -> 0x00b6, TRY_LEAVE, TryCatch #0 {all -> 0x00b6, blocks: (B:21:0x0069, B:25:0x0084, B:27:0x008c, B:32:0x00aa), top: B:42:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa A[Catch: all -> 0x00b6, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00b6, blocks: (B:21:0x0069, B:25:0x0084, B:27:0x008c, B:32:0x00aa), top: B:42:0x0069 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0080 -> B:25:0x0084). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object firstOrNull(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$firstOrNull$3 channelsKt__Channels_commonKt$firstOrNull$3;
        Object coroutine_suspended;
        int i;
        int i2;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        Function1<? super E, Boolean> function12;
        ReceiveChannel<? extends E> receiveChannel3;
        ChannelIterator<? extends E> channelIterator;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel5;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$firstOrNull$3) {
                channelsKt__Channels_commonKt$firstOrNull$3 = (ChannelsKt__Channels_commonKt$firstOrNull$3) continuation;
                int i3 = channelsKt__Channels_commonKt$firstOrNull$3.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$firstOrNull$3.label = i3 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$firstOrNull$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$firstOrNull$3.label;
                    i2 = 1;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        try {
                            receiveChannel2 = receiveChannel;
                            receiveChannel4 = receiveChannel2;
                            obj = coroutine_suspended;
                            th2 = null;
                            receiveChannel5 = receiveChannel4;
                            channelIterator = receiveChannel.iterator();
                            function12 = function1;
                            receiveChannel3 = receiveChannel5;
                            channelsKt__Channels_commonKt$firstOrNull$3.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$firstOrNull$3.L$1 = function12;
                            channelsKt__Channels_commonKt$firstOrNull$3.L$2 = receiveChannel5;
                            channelsKt__Channels_commonKt$firstOrNull$3.L$3 = receiveChannel2;
                            channelsKt__Channels_commonKt$firstOrNull$3.L$4 = th2;
                            channelsKt__Channels_commonKt$firstOrNull$3.L$5 = receiveChannel4;
                            channelsKt__Channels_commonKt$firstOrNull$3.L$6 = channelIterator;
                            channelsKt__Channels_commonKt$firstOrNull$3.label = i2;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$firstOrNull$3);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                        }
                    } else if (i == i2) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$firstOrNull$3.L$6;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$firstOrNull$3.L$5;
                        th2 = (Throwable) channelsKt__Channels_commonKt$firstOrNull$3.L$4;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$firstOrNull$3.L$3;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$firstOrNull$3.L$2;
                        Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$firstOrNull$3.L$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$firstOrNull$3.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel2 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            if (!((Boolean) obj2).booleanValue()) {
                                Object obj3 = (Object) channelIterator3.next();
                                if (function13.invoke(obj3).booleanValue()) {
                                    int i4 = 2;
                                    return obj3;
                                }
                                function12 = function13;
                                channelIterator = channelIterator3;
                                try {
                                    channelsKt__Channels_commonKt$firstOrNull$3.L$0 = receiveChannel3;
                                    channelsKt__Channels_commonKt$firstOrNull$3.L$1 = function12;
                                    channelsKt__Channels_commonKt$firstOrNull$3.L$2 = receiveChannel5;
                                    channelsKt__Channels_commonKt$firstOrNull$3.L$3 = receiveChannel2;
                                    channelsKt__Channels_commonKt$firstOrNull$3.L$4 = th2;
                                    channelsKt__Channels_commonKt$firstOrNull$3.L$5 = receiveChannel4;
                                    channelsKt__Channels_commonKt$firstOrNull$3.L$6 = channelIterator;
                                    channelsKt__Channels_commonKt$firstOrNull$3.label = i2;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$firstOrNull$3);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    function13 = function12;
                                    obj2 = hasNext;
                                    obj = obj;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj2).booleanValue()) {
                                        Unit unit = Unit.INSTANCE;
                                        return null;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            receiveChannel2 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } finally {
            InlineMarker.finallyStart(i2);
            ChannelsKt.cancelConsumed(receiveChannel2, th);
            InlineMarker.finallyEnd(i2);
        }
        channelsKt__Channels_commonKt$firstOrNull$3 = new ChannelsKt__Channels_commonKt$firstOrNull$3(continuation);
        Object obj22 = channelsKt__Channels_commonKt$firstOrNull$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$firstOrNull$3.label;
        i2 = 1;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0099 A[Catch: all -> 0x00c0, TryCatch #0 {all -> 0x00c0, blocks: (B:21:0x0074, B:25:0x0091, B:27:0x0099, B:29:0x00a3, B:32:0x00ad, B:33:0x00b5), top: B:43:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5 A[Catch: all -> 0x00c0, TRY_LEAVE, TryCatch #0 {all -> 0x00c0, blocks: (B:21:0x0074, B:25:0x0091, B:27:0x0099, B:29:0x00a3, B:32:0x00ad, B:33:0x00b5), top: B:43:0x0091 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008d -> B:43:0x0091). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object indexOf(@NotNull ReceiveChannel<? extends E> receiveChannel, E e, @NotNull Continuation<? super Integer> continuation) {
        ChannelsKt__Channels_commonKt$indexOf$1 channelsKt__Channels_commonKt$indexOf$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        Ref.IntRef intRef;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel5;
        Object obj;
        Object obj2;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$indexOf$1) {
                channelsKt__Channels_commonKt$indexOf$1 = (ChannelsKt__Channels_commonKt$indexOf$1) continuation;
                int i2 = channelsKt__Channels_commonKt$indexOf$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$indexOf$1.label = i2 - Integer.MIN_VALUE;
                    Object obj3 = channelsKt__Channels_commonKt$indexOf$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$indexOf$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj3);
                        Ref.IntRef intRef2 = new Ref.IntRef();
                        intRef2.element = 0;
                        th2 = null;
                        try {
                            receiveChannel4 = receiveChannel;
                            intRef = intRef2;
                            obj2 = coroutine_suspended;
                            receiveChannel5 = receiveChannel4;
                            obj = e;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel3 = receiveChannel5;
                            receiveChannel2 = receiveChannel3;
                            channelsKt__Channels_commonKt$indexOf$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$indexOf$1.L$1 = obj;
                            channelsKt__Channels_commonKt$indexOf$1.L$2 = intRef;
                            channelsKt__Channels_commonKt$indexOf$1.L$3 = receiveChannel5;
                            channelsKt__Channels_commonKt$indexOf$1.L$4 = receiveChannel2;
                            channelsKt__Channels_commonKt$indexOf$1.L$5 = th2;
                            channelsKt__Channels_commonKt$indexOf$1.L$6 = receiveChannel4;
                            channelsKt__Channels_commonKt$indexOf$1.L$7 = channelIterator;
                            channelsKt__Channels_commonKt$indexOf$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$indexOf$1);
                            if (hasNext != obj2) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$indexOf$1.L$7;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$indexOf$1.L$6;
                        th2 = (Throwable) channelsKt__Channels_commonKt$indexOf$1.L$5;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$indexOf$1.L$4;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$indexOf$1.L$3;
                        intRef = (Ref.IntRef) channelsKt__Channels_commonKt$indexOf$1.L$2;
                        Object obj4 = channelsKt__Channels_commonKt$indexOf$1.L$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$indexOf$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj3);
                            obj2 = coroutine_suspended;
                            receiveChannel2 = receiveChannel6;
                            Object obj5 = obj4;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            try {
                                if (!((Boolean) obj3).booleanValue()) {
                                    Unit unit = Unit.INSTANCE;
                                    ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                    return Boxing.boxInt(-1);
                                } else if (Intrinsics.areEqual(obj5, channelIterator3.next())) {
                                    return Boxing.boxInt(intRef.element);
                                } else {
                                    intRef.element++;
                                    obj = obj5;
                                    channelIterator = channelIterator3;
                                    channelsKt__Channels_commonKt$indexOf$1.L$0 = receiveChannel3;
                                    channelsKt__Channels_commonKt$indexOf$1.L$1 = obj;
                                    channelsKt__Channels_commonKt$indexOf$1.L$2 = intRef;
                                    channelsKt__Channels_commonKt$indexOf$1.L$3 = receiveChannel5;
                                    channelsKt__Channels_commonKt$indexOf$1.L$4 = receiveChannel2;
                                    channelsKt__Channels_commonKt$indexOf$1.L$5 = th2;
                                    channelsKt__Channels_commonKt$indexOf$1.L$6 = receiveChannel4;
                                    channelsKt__Channels_commonKt$indexOf$1.L$7 = channelIterator;
                                    channelsKt__Channels_commonKt$indexOf$1.label = 1;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$indexOf$1);
                                    if (hasNext != obj2) {
                                        return obj2;
                                    }
                                    obj5 = obj;
                                    obj3 = hasNext;
                                    obj2 = obj2;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj3).booleanValue()) {
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            receiveChannel2 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } finally {
            ChannelsKt.cancelConsumed(receiveChannel2, th);
        }
        channelsKt__Channels_commonKt$indexOf$1 = new ChannelsKt__Channels_commonKt$indexOf$1(continuation);
        Object obj32 = channelsKt__Channels_commonKt$indexOf$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$indexOf$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009b A[Catch: all -> 0x00d7, TryCatch #0 {all -> 0x00d7, blocks: (B:21:0x0074, B:25:0x0093, B:27:0x009b, B:29:0x00ab, B:32:0x00bc, B:33:0x00c6), top: B:43:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6 A[Catch: all -> 0x00d7, TRY_LEAVE, TryCatch #0 {all -> 0x00d7, blocks: (B:21:0x0074, B:25:0x0093, B:27:0x009b, B:29:0x00ab, B:32:0x00bc, B:33:0x00c6), top: B:43:0x0093 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008d -> B:43:0x0093). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object indexOfFirst(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Integer> continuation) {
        ChannelsKt__Channels_commonKt$indexOfFirst$1 channelsKt__Channels_commonKt$indexOfFirst$1;
        Object coroutine_suspended;
        int i;
        int i2;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        Ref.IntRef intRef;
        Throwable th2;
        Function1<? super E, Boolean> function12;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$indexOfFirst$1) {
                channelsKt__Channels_commonKt$indexOfFirst$1 = (ChannelsKt__Channels_commonKt$indexOfFirst$1) continuation;
                int i3 = channelsKt__Channels_commonKt$indexOfFirst$1.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$indexOfFirst$1.label = i3 - Integer.MIN_VALUE;
                    Object obj = channelsKt__Channels_commonKt$indexOfFirst$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$indexOfFirst$1.label;
                    i2 = 1;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        Ref.IntRef intRef2 = new Ref.IntRef();
                        intRef2.element = 0;
                        th2 = null;
                        try {
                            receiveChannel5 = receiveChannel;
                            intRef = intRef2;
                            coroutine_suspended = coroutine_suspended;
                            receiveChannel4 = receiveChannel5;
                            function12 = function1;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel3 = receiveChannel4;
                            receiveChannel2 = receiveChannel3;
                            channelsKt__Channels_commonKt$indexOfFirst$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$indexOfFirst$1.L$1 = function12;
                            channelsKt__Channels_commonKt$indexOfFirst$1.L$2 = intRef;
                            channelsKt__Channels_commonKt$indexOfFirst$1.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$indexOfFirst$1.L$4 = receiveChannel2;
                            channelsKt__Channels_commonKt$indexOfFirst$1.L$5 = th2;
                            channelsKt__Channels_commonKt$indexOfFirst$1.L$6 = receiveChannel5;
                            channelsKt__Channels_commonKt$indexOfFirst$1.L$7 = channelIterator;
                            channelsKt__Channels_commonKt$indexOfFirst$1.label = i2;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$indexOfFirst$1);
                            if (hasNext != coroutine_suspended) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                        }
                    } else if (i == i2) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$indexOfFirst$1.L$7;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$indexOfFirst$1.L$6;
                        th2 = (Throwable) channelsKt__Channels_commonKt$indexOfFirst$1.L$5;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$indexOfFirst$1.L$4;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$indexOfFirst$1.L$3;
                        intRef = (Ref.IntRef) channelsKt__Channels_commonKt$indexOfFirst$1.L$2;
                        Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$indexOfFirst$1.L$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$indexOfFirst$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            receiveChannel2 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            try {
                                if (!((Boolean) obj).booleanValue()) {
                                    Unit unit = Unit.INSTANCE;
                                    InlineMarker.finallyStart(i2);
                                    ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                    InlineMarker.finallyEnd(i2);
                                    return Boxing.boxInt(-1);
                                } else if (function13.invoke((Object) channelIterator3.next()).booleanValue()) {
                                    int i4 = 2;
                                    return Boxing.boxInt(intRef.element);
                                } else {
                                    intRef.element += i2;
                                    function12 = function13;
                                    channelIterator = channelIterator3;
                                    channelsKt__Channels_commonKt$indexOfFirst$1.L$0 = receiveChannel3;
                                    channelsKt__Channels_commonKt$indexOfFirst$1.L$1 = function12;
                                    channelsKt__Channels_commonKt$indexOfFirst$1.L$2 = intRef;
                                    channelsKt__Channels_commonKt$indexOfFirst$1.L$3 = receiveChannel4;
                                    channelsKt__Channels_commonKt$indexOfFirst$1.L$4 = receiveChannel2;
                                    channelsKt__Channels_commonKt$indexOfFirst$1.L$5 = th2;
                                    channelsKt__Channels_commonKt$indexOfFirst$1.L$6 = receiveChannel5;
                                    channelsKt__Channels_commonKt$indexOfFirst$1.L$7 = channelIterator;
                                    channelsKt__Channels_commonKt$indexOfFirst$1.label = i2;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$indexOfFirst$1);
                                    if (hasNext != coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    function13 = function12;
                                    obj = hasNext;
                                    receiveChannel5 = receiveChannel5;
                                    receiveChannel4 = receiveChannel4;
                                    coroutine_suspended = coroutine_suspended;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj).booleanValue()) {
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            receiveChannel2 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } finally {
            InlineMarker.finallyStart(i2);
            ChannelsKt.cancelConsumed(receiveChannel2, th);
            InlineMarker.finallyEnd(i2);
        }
        channelsKt__Channels_commonKt$indexOfFirst$1 = new ChannelsKt__Channels_commonKt$indexOfFirst$1(continuation);
        Object obj2 = channelsKt__Channels_commonKt$indexOfFirst$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$indexOfFirst$1.label;
        i2 = 1;
        if (i != 0) {
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9 A[Catch: all -> 0x00d7, TryCatch #1 {all -> 0x00d7, blocks: (B:21:0x0082, B:25:0x00a1, B:27:0x00a9, B:29:0x00b9, B:30:0x00bd, B:31:0x00c5), top: B:43:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c5 A[Catch: all -> 0x00d7, TRY_LEAVE, TryCatch #1 {all -> 0x00d7, blocks: (B:21:0x0082, B:25:0x00a1, B:27:0x00a9, B:29:0x00b9, B:30:0x00bd, B:31:0x00c5), top: B:43:0x00a1 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x009d -> B:43:0x00a1). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object indexOfLast(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Integer> continuation) {
        ChannelsKt__Channels_commonKt$indexOfLast$1 channelsKt__Channels_commonKt$indexOfLast$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        Ref.IntRef intRef;
        Ref.IntRef intRef2;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel5;
        Function1<? super E, Boolean> function12;
        Object obj;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$indexOfLast$1) {
                channelsKt__Channels_commonKt$indexOfLast$1 = (ChannelsKt__Channels_commonKt$indexOfLast$1) continuation;
                int i2 = channelsKt__Channels_commonKt$indexOfLast$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$indexOfLast$1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$indexOfLast$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$indexOfLast$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        Ref.IntRef intRef3 = new Ref.IntRef();
                        intRef3.element = -1;
                        Ref.IntRef intRef4 = new Ref.IntRef();
                        intRef4.element = 0;
                        th2 = null;
                        try {
                            intRef = intRef3;
                            obj = coroutine_suspended;
                            intRef2 = intRef4;
                            receiveChannel5 = receiveChannel;
                            receiveChannel2 = receiveChannel5;
                            function12 = function1;
                            receiveChannel3 = receiveChannel2;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel4 = receiveChannel3;
                            channelsKt__Channels_commonKt$indexOfLast$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$indexOfLast$1.L$1 = function12;
                            channelsKt__Channels_commonKt$indexOfLast$1.L$2 = intRef;
                            channelsKt__Channels_commonKt$indexOfLast$1.L$3 = intRef2;
                            channelsKt__Channels_commonKt$indexOfLast$1.L$4 = receiveChannel5;
                            channelsKt__Channels_commonKt$indexOfLast$1.L$5 = receiveChannel2;
                            channelsKt__Channels_commonKt$indexOfLast$1.L$6 = th2;
                            channelsKt__Channels_commonKt$indexOfLast$1.L$7 = receiveChannel4;
                            channelsKt__Channels_commonKt$indexOfLast$1.L$8 = channelIterator;
                            channelsKt__Channels_commonKt$indexOfLast$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$indexOfLast$1);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$indexOfLast$1.L$8;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$indexOfLast$1.L$7;
                        th2 = (Throwable) channelsKt__Channels_commonKt$indexOfLast$1.L$6;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$indexOfLast$1.L$5;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$indexOfLast$1.L$4;
                        intRef2 = (Ref.IntRef) channelsKt__Channels_commonKt$indexOfLast$1.L$3;
                        intRef = (Ref.IntRef) channelsKt__Channels_commonKt$indexOfLast$1.L$2;
                        Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$indexOfLast$1.L$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$indexOfLast$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel2 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            try {
                                if (!((Boolean) obj2).booleanValue()) {
                                    Unit unit = Unit.INSTANCE;
                                    InlineMarker.finallyStart(1);
                                    ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                    InlineMarker.finallyEnd(1);
                                    return Boxing.boxInt(intRef.element);
                                }
                                if (function13.invoke((Object) channelIterator3.next()).booleanValue()) {
                                    intRef.element = intRef2.element;
                                }
                                intRef2.element++;
                                function12 = function13;
                                channelIterator = channelIterator3;
                                channelsKt__Channels_commonKt$indexOfLast$1.L$0 = receiveChannel3;
                                channelsKt__Channels_commonKt$indexOfLast$1.L$1 = function12;
                                channelsKt__Channels_commonKt$indexOfLast$1.L$2 = intRef;
                                channelsKt__Channels_commonKt$indexOfLast$1.L$3 = intRef2;
                                channelsKt__Channels_commonKt$indexOfLast$1.L$4 = receiveChannel5;
                                channelsKt__Channels_commonKt$indexOfLast$1.L$5 = receiveChannel2;
                                channelsKt__Channels_commonKt$indexOfLast$1.L$6 = th2;
                                channelsKt__Channels_commonKt$indexOfLast$1.L$7 = receiveChannel4;
                                channelsKt__Channels_commonKt$indexOfLast$1.L$8 = channelIterator;
                                channelsKt__Channels_commonKt$indexOfLast$1.label = 1;
                                hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$indexOfLast$1);
                                if (hasNext != obj) {
                                    return obj;
                                }
                                function13 = function12;
                                obj2 = hasNext;
                                obj = obj;
                                channelIterator3 = channelIterator;
                                if (!((Boolean) obj2).booleanValue()) {
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            receiveChannel2 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } catch (Throwable th6) {
            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(receiveChannel2, th);
            InlineMarker.finallyEnd(1);
            throw th6;
        }
        channelsKt__Channels_commonKt$indexOfLast$1 = new ChannelsKt__Channels_commonKt$indexOfLast$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$indexOfLast$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$indexOfLast$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0097 A[Catch: all -> 0x0068, TRY_LEAVE, TryCatch #3 {all -> 0x0068, blocks: (B:19:0x0064, B:27:0x008f, B:29:0x0097, B:41:0x00cc, B:42:0x00d3), top: B:54:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c2 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:13:0x003e, B:35:0x00ba, B:37:0x00c2), top: B:48:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c8 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc A[Catch: all -> 0x0068, TRY_ENTER, TryCatch #3 {all -> 0x0068, blocks: (B:19:0x0064, B:27:0x008f, B:29:0x0097, B:41:0x00cc, B:42:0x00d3), top: B:54:0x0064 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00b6 -> B:35:0x00ba). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object last(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$last$1 channelsKt__Channels_commonKt$last$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        ChannelIterator channelIterator;
        Object next;
        Throwable th2;
        Object hasNext;
        ChannelIterator channelIterator2;
        if (continuation instanceof ChannelsKt__Channels_commonKt$last$1) {
            channelsKt__Channels_commonKt$last$1 = (ChannelsKt__Channels_commonKt$last$1) continuation;
            int i2 = channelsKt__Channels_commonKt$last$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$last$1.label = i2 - Integer.MIN_VALUE;
                obj = channelsKt__Channels_commonKt$last$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$last$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        ChannelIterator<? extends E> it2 = receiveChannel.iterator();
                        channelsKt__Channels_commonKt$last$1.L$0 = receiveChannel;
                        channelsKt__Channels_commonKt$last$1.L$1 = receiveChannel;
                        channelsKt__Channels_commonKt$last$1.L$2 = null;
                        channelsKt__Channels_commonKt$last$1.L$3 = receiveChannel;
                        channelsKt__Channels_commonKt$last$1.L$4 = it2;
                        channelsKt__Channels_commonKt$last$1.label = 1;
                        Object hasNext2 = it2.hasNext(channelsKt__Channels_commonKt$last$1);
                        if (hasNext2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel = receiveChannel;
                        receiveChannel2 = receiveChannel;
                        channelIterator2 = it2;
                        receiveChannel3 = receiveChannel2;
                        th2 = null;
                        obj = hasNext2;
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                } else if (i == 1) {
                    channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$last$1.L$4;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$last$1.L$3;
                    th2 = (Throwable) channelsKt__Channels_commonKt$last$1.L$2;
                    receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$last$1.L$1;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$last$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th4) {
                        th = th4;
                        receiveChannel = receiveChannel;
                        throw th;
                    }
                } else if (i == 2) {
                    Object obj2 = channelsKt__Channels_commonKt$last$1.L$5;
                    channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$last$1.L$4;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$last$1.L$3;
                    th2 = (Throwable) channelsKt__Channels_commonKt$last$1.L$2;
                    receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$last$1.L$1;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$last$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            next = channelIterator.next();
                            receiveChannel = receiveChannel;
                            channelsKt__Channels_commonKt$last$1.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$last$1.L$1 = receiveChannel;
                            channelsKt__Channels_commonKt$last$1.L$2 = th2;
                            channelsKt__Channels_commonKt$last$1.L$3 = receiveChannel3;
                            channelsKt__Channels_commonKt$last$1.L$4 = channelIterator;
                            channelsKt__Channels_commonKt$last$1.L$5 = next;
                            channelsKt__Channels_commonKt$last$1.label = 2;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$last$1);
                            if (hasNext != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            receiveChannel = receiveChannel;
                            obj2 = next;
                            obj = hasNext;
                            if (!((Boolean) obj).booleanValue()) {
                                return obj2;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        try {
                            throw th;
                        } finally {
                            ChannelsKt.cancelConsumed(receiveChannel, th);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (!((Boolean) obj).booleanValue()) {
                    next = channelIterator2.next();
                    channelIterator = channelIterator2;
                    channelsKt__Channels_commonKt$last$1.L$0 = receiveChannel2;
                    channelsKt__Channels_commonKt$last$1.L$1 = receiveChannel;
                    channelsKt__Channels_commonKt$last$1.L$2 = th2;
                    channelsKt__Channels_commonKt$last$1.L$3 = receiveChannel3;
                    channelsKt__Channels_commonKt$last$1.L$4 = channelIterator;
                    channelsKt__Channels_commonKt$last$1.L$5 = next;
                    channelsKt__Channels_commonKt$last$1.label = 2;
                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$last$1);
                    if (hasNext != coroutine_suspended) {
                    }
                } else {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
            }
        }
        channelsKt__Channels_commonKt$last$1 = new ChannelsKt__Channels_commonKt$last$1(continuation);
        obj = channelsKt__Channels_commonKt$last$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$last$1.label;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8 A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:21:0x0081, B:25:0x00a0, B:27:0x00a8, B:29:0x00b8, B:31:0x00bf), top: B:47:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf A[Catch: all -> 0x00d9, TRY_LEAVE, TryCatch #1 {all -> 0x00d9, blocks: (B:21:0x0081, B:25:0x00a0, B:27:0x00a8, B:29:0x00b8, B:31:0x00bf), top: B:47:0x0081 }] */
    /* JADX WARN: Type inference failed for: r15v7, types: [T, java.lang.Object] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x009c -> B:25:0x00a0). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object last(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$last$3 channelsKt__Channels_commonKt$last$3;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        Function1<? super E, Boolean> function12;
        ReceiveChannel<? extends E> receiveChannel3;
        ChannelIterator<? extends E> channelIterator;
        Object obj;
        Ref.ObjectRef objectRef;
        Ref.BooleanRef booleanRef;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$last$3) {
                channelsKt__Channels_commonKt$last$3 = (ChannelsKt__Channels_commonKt$last$3) continuation;
                int i2 = channelsKt__Channels_commonKt$last$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$last$3.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$last$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$last$3.label;
                    Throwable th2 = null;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        objectRef2.element = null;
                        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                        booleanRef2.element = false;
                        try {
                            objectRef = objectRef2;
                            obj = coroutine_suspended;
                            booleanRef = booleanRef2;
                            receiveChannel5 = receiveChannel;
                            receiveChannel2 = receiveChannel5;
                            function12 = function1;
                            receiveChannel3 = receiveChannel2;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel4 = receiveChannel3;
                            channelsKt__Channels_commonKt$last$3.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$last$3.L$1 = function12;
                            channelsKt__Channels_commonKt$last$3.L$2 = objectRef;
                            channelsKt__Channels_commonKt$last$3.L$3 = booleanRef;
                            channelsKt__Channels_commonKt$last$3.L$4 = receiveChannel5;
                            channelsKt__Channels_commonKt$last$3.L$5 = receiveChannel2;
                            channelsKt__Channels_commonKt$last$3.L$6 = th2;
                            channelsKt__Channels_commonKt$last$3.L$7 = receiveChannel4;
                            channelsKt__Channels_commonKt$last$3.L$8 = channelIterator;
                            channelsKt__Channels_commonKt$last$3.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$last$3);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$last$3.L$8;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$last$3.L$7;
                        th2 = (Throwable) channelsKt__Channels_commonKt$last$3.L$6;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$last$3.L$5;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$last$3.L$4;
                        booleanRef = (Ref.BooleanRef) channelsKt__Channels_commonKt$last$3.L$3;
                        objectRef = (Ref.ObjectRef) channelsKt__Channels_commonKt$last$3.L$2;
                        Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$last$3.L$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$last$3.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel2 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            if (!((Boolean) obj2).booleanValue()) {
                                try {
                                    ?? r15 = (Object) channelIterator3.next();
                                    if (function13.invoke(r15).booleanValue()) {
                                        objectRef.element = r15;
                                        booleanRef.element = true;
                                    }
                                    channelsKt__Channels_commonKt$last$3.L$0 = receiveChannel3;
                                    channelsKt__Channels_commonKt$last$3.L$1 = function12;
                                    channelsKt__Channels_commonKt$last$3.L$2 = objectRef;
                                    channelsKt__Channels_commonKt$last$3.L$3 = booleanRef;
                                    channelsKt__Channels_commonKt$last$3.L$4 = receiveChannel5;
                                    channelsKt__Channels_commonKt$last$3.L$5 = receiveChannel2;
                                    channelsKt__Channels_commonKt$last$3.L$6 = th2;
                                    channelsKt__Channels_commonKt$last$3.L$7 = receiveChannel4;
                                    channelsKt__Channels_commonKt$last$3.L$8 = channelIterator;
                                    channelsKt__Channels_commonKt$last$3.label = 1;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$last$3);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    function13 = function12;
                                    obj2 = hasNext;
                                    obj = obj;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj2).booleanValue()) {
                                        Unit unit = Unit.INSTANCE;
                                        InlineMarker.finallyStart(1);
                                        ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                        InlineMarker.finallyEnd(1);
                                        if (booleanRef.element) {
                                            return objectRef.element;
                                        }
                                        throw new NoSuchElementException("ReceiveChannel contains no element matching the predicate.");
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                                function12 = function13;
                                channelIterator = channelIterator3;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            receiveChannel2 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } catch (Throwable th6) {
            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(receiveChannel2, th);
            InlineMarker.finallyEnd(1);
            throw th6;
        }
        channelsKt__Channels_commonKt$last$3 = new ChannelsKt__Channels_commonKt$last$3(continuation);
        Object obj22 = channelsKt__Channels_commonKt$last$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$last$3.label;
        Throwable th22 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a7 A[Catch: all -> 0x00c9, TryCatch #1 {all -> 0x00c9, blocks: (B:21:0x0080, B:25:0x009f, B:27:0x00a7, B:29:0x00b1, B:30:0x00b5, B:31:0x00bd), top: B:43:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bd A[Catch: all -> 0x00c9, TRY_LEAVE, TryCatch #1 {all -> 0x00c9, blocks: (B:21:0x0080, B:25:0x009f, B:27:0x00a7, B:29:0x00b1, B:30:0x00b5, B:31:0x00bd), top: B:43:0x009f }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x009b -> B:43:0x009f). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object lastIndexOf(@NotNull ReceiveChannel<? extends E> receiveChannel, E e, @NotNull Continuation<? super Integer> continuation) {
        ChannelsKt__Channels_commonKt$lastIndexOf$1 channelsKt__Channels_commonKt$lastIndexOf$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        Ref.IntRef intRef;
        Ref.IntRef intRef2;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel5;
        Object obj;
        Object obj2;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$lastIndexOf$1) {
                channelsKt__Channels_commonKt$lastIndexOf$1 = (ChannelsKt__Channels_commonKt$lastIndexOf$1) continuation;
                int i2 = channelsKt__Channels_commonKt$lastIndexOf$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$lastIndexOf$1.label = i2 - Integer.MIN_VALUE;
                    Object obj3 = channelsKt__Channels_commonKt$lastIndexOf$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$lastIndexOf$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj3);
                        Ref.IntRef intRef3 = new Ref.IntRef();
                        intRef3.element = -1;
                        Ref.IntRef intRef4 = new Ref.IntRef();
                        intRef4.element = 0;
                        th2 = null;
                        try {
                            intRef = intRef3;
                            obj2 = coroutine_suspended;
                            intRef2 = intRef4;
                            receiveChannel5 = receiveChannel;
                            receiveChannel2 = receiveChannel5;
                            obj = e;
                            receiveChannel3 = receiveChannel2;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel4 = receiveChannel3;
                            channelsKt__Channels_commonKt$lastIndexOf$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$lastIndexOf$1.L$1 = obj;
                            channelsKt__Channels_commonKt$lastIndexOf$1.L$2 = intRef;
                            channelsKt__Channels_commonKt$lastIndexOf$1.L$3 = intRef2;
                            channelsKt__Channels_commonKt$lastIndexOf$1.L$4 = receiveChannel5;
                            channelsKt__Channels_commonKt$lastIndexOf$1.L$5 = receiveChannel2;
                            channelsKt__Channels_commonKt$lastIndexOf$1.L$6 = th2;
                            channelsKt__Channels_commonKt$lastIndexOf$1.L$7 = receiveChannel4;
                            channelsKt__Channels_commonKt$lastIndexOf$1.L$8 = channelIterator;
                            channelsKt__Channels_commonKt$lastIndexOf$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$lastIndexOf$1);
                            if (hasNext != obj2) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$lastIndexOf$1.L$8;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$lastIndexOf$1.L$7;
                        th2 = (Throwable) channelsKt__Channels_commonKt$lastIndexOf$1.L$6;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$lastIndexOf$1.L$5;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$lastIndexOf$1.L$4;
                        intRef2 = (Ref.IntRef) channelsKt__Channels_commonKt$lastIndexOf$1.L$3;
                        intRef = (Ref.IntRef) channelsKt__Channels_commonKt$lastIndexOf$1.L$2;
                        Object obj4 = channelsKt__Channels_commonKt$lastIndexOf$1.L$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$lastIndexOf$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj3);
                            obj2 = coroutine_suspended;
                            receiveChannel2 = receiveChannel6;
                            Object obj5 = obj4;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            try {
                                if (!((Boolean) obj3).booleanValue()) {
                                    Unit unit = Unit.INSTANCE;
                                    ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                    return Boxing.boxInt(intRef.element);
                                }
                                if (Intrinsics.areEqual(obj5, channelIterator3.next())) {
                                    intRef.element = intRef2.element;
                                }
                                intRef2.element++;
                                obj = obj5;
                                channelIterator = channelIterator3;
                                channelsKt__Channels_commonKt$lastIndexOf$1.L$0 = receiveChannel3;
                                channelsKt__Channels_commonKt$lastIndexOf$1.L$1 = obj;
                                channelsKt__Channels_commonKt$lastIndexOf$1.L$2 = intRef;
                                channelsKt__Channels_commonKt$lastIndexOf$1.L$3 = intRef2;
                                channelsKt__Channels_commonKt$lastIndexOf$1.L$4 = receiveChannel5;
                                channelsKt__Channels_commonKt$lastIndexOf$1.L$5 = receiveChannel2;
                                channelsKt__Channels_commonKt$lastIndexOf$1.L$6 = th2;
                                channelsKt__Channels_commonKt$lastIndexOf$1.L$7 = receiveChannel4;
                                channelsKt__Channels_commonKt$lastIndexOf$1.L$8 = channelIterator;
                                channelsKt__Channels_commonKt$lastIndexOf$1.label = 1;
                                hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$lastIndexOf$1);
                                if (hasNext != obj2) {
                                    return obj2;
                                }
                                obj5 = obj;
                                obj3 = hasNext;
                                obj2 = obj2;
                                channelIterator3 = channelIterator;
                                if (!((Boolean) obj3).booleanValue()) {
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            receiveChannel2 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } catch (Throwable th6) {
            ChannelsKt.cancelConsumed(receiveChannel2, th);
            throw th6;
        }
        channelsKt__Channels_commonKt$lastIndexOf$1 = new ChannelsKt__Channels_commonKt$lastIndexOf$1(continuation);
        Object obj32 = channelsKt__Channels_commonKt$lastIndexOf$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$lastIndexOf$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095 A[Catch: all -> 0x0064, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0064, blocks: (B:13:0x003f, B:17:0x0060, B:25:0x0089, B:29:0x0095, B:36:0x00b5, B:38:0x00bd), top: B:46:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bd A[Catch: all -> 0x0064, TRY_LEAVE, TryCatch #0 {all -> 0x0064, blocks: (B:13:0x003f, B:17:0x0060, B:25:0x0089, B:29:0x0095, B:36:0x00b5, B:38:0x00bd), top: B:46:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2 A[DONT_GENERATE] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b1 -> B:36:0x00b5). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object lastOrNull(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$lastOrNull$1 channelsKt__Channels_commonKt$lastOrNull$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        ChannelIterator channelIterator;
        Object next;
        Throwable th2;
        Object hasNext;
        ChannelIterator channelIterator2;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$lastOrNull$1) {
                channelsKt__Channels_commonKt$lastOrNull$1 = (ChannelsKt__Channels_commonKt$lastOrNull$1) continuation;
                int i2 = channelsKt__Channels_commonKt$lastOrNull$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$lastOrNull$1.label = i2 - Integer.MIN_VALUE;
                    obj = channelsKt__Channels_commonKt$lastOrNull$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$lastOrNull$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        try {
                            ChannelIterator<? extends E> it2 = receiveChannel.iterator();
                            channelsKt__Channels_commonKt$lastOrNull$1.L$0 = receiveChannel;
                            channelsKt__Channels_commonKt$lastOrNull$1.L$1 = receiveChannel;
                            channelsKt__Channels_commonKt$lastOrNull$1.L$2 = null;
                            channelsKt__Channels_commonKt$lastOrNull$1.L$3 = receiveChannel;
                            channelsKt__Channels_commonKt$lastOrNull$1.L$4 = it2;
                            channelsKt__Channels_commonKt$lastOrNull$1.label = 1;
                            Object hasNext2 = it2.hasNext(channelsKt__Channels_commonKt$lastOrNull$1);
                            if (hasNext2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            receiveChannel = receiveChannel;
                            receiveChannel2 = receiveChannel;
                            th2 = null;
                            channelIterator2 = it2;
                            obj = hasNext2;
                            receiveChannel3 = receiveChannel2;
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                throw th;
                            } finally {
                                ChannelsKt.cancelConsumed(receiveChannel, th);
                            }
                        }
                    } else if (i == 1) {
                        channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$lastOrNull$1.L$4;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$lastOrNull$1.L$3;
                        th2 = (Throwable) channelsKt__Channels_commonKt$lastOrNull$1.L$2;
                        receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$lastOrNull$1.L$1;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$lastOrNull$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else if (i == 2) {
                        Object obj2 = channelsKt__Channels_commonKt$lastOrNull$1.L$5;
                        channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$lastOrNull$1.L$4;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$lastOrNull$1.L$3;
                        th2 = (Throwable) channelsKt__Channels_commonKt$lastOrNull$1.L$2;
                        receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$lastOrNull$1.L$1;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$lastOrNull$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            next = channelIterator.next();
                            channelsKt__Channels_commonKt$lastOrNull$1.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$lastOrNull$1.L$1 = receiveChannel;
                            channelsKt__Channels_commonKt$lastOrNull$1.L$2 = th2;
                            channelsKt__Channels_commonKt$lastOrNull$1.L$3 = receiveChannel3;
                            channelsKt__Channels_commonKt$lastOrNull$1.L$4 = channelIterator;
                            channelsKt__Channels_commonKt$lastOrNull$1.L$5 = next;
                            channelsKt__Channels_commonKt$lastOrNull$1.label = 2;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$lastOrNull$1);
                            if (hasNext != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            receiveChannel = receiveChannel;
                            obj2 = next;
                            obj = hasNext;
                            if (!((Boolean) obj).booleanValue()) {
                                return obj2;
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    if (((Boolean) obj).booleanValue()) {
                        return null;
                    }
                    next = channelIterator2.next();
                    channelIterator = channelIterator2;
                    channelsKt__Channels_commonKt$lastOrNull$1.L$0 = receiveChannel2;
                    channelsKt__Channels_commonKt$lastOrNull$1.L$1 = receiveChannel;
                    channelsKt__Channels_commonKt$lastOrNull$1.L$2 = th2;
                    channelsKt__Channels_commonKt$lastOrNull$1.L$3 = receiveChannel3;
                    channelsKt__Channels_commonKt$lastOrNull$1.L$4 = channelIterator;
                    channelsKt__Channels_commonKt$lastOrNull$1.L$5 = next;
                    channelsKt__Channels_commonKt$lastOrNull$1.label = 2;
                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$lastOrNull$1);
                    if (hasNext != coroutine_suspended) {
                    }
                }
            }
            if (i != 0) {
            }
            if (((Boolean) obj).booleanValue()) {
            }
        } catch (Throwable th4) {
            th = th4;
            receiveChannel = receiveChannel;
        }
        channelsKt__Channels_commonKt$lastOrNull$1 = new ChannelsKt__Channels_commonKt$lastOrNull$1(continuation);
        obj = channelsKt__Channels_commonKt$lastOrNull$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$lastOrNull$1.label;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0099 A[Catch: all -> 0x00bc, TryCatch #2 {all -> 0x00bc, blocks: (B:21:0x0074, B:25:0x0091, B:27:0x0099, B:29:0x00a9, B:31:0x00ae), top: B:45:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae A[Catch: all -> 0x00bc, TRY_LEAVE, TryCatch #2 {all -> 0x00bc, blocks: (B:21:0x0074, B:25:0x0091, B:27:0x0099, B:29:0x00a9, B:31:0x00ae), top: B:45:0x0074 }] */
    /* JADX WARN: Type inference failed for: r14v7, types: [T, java.lang.Object] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008d -> B:25:0x0091). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object lastOrNull(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$lastOrNull$3 channelsKt__Channels_commonKt$lastOrNull$3;
        Object coroutine_suspended;
        int i;
        Function1<? super E, Boolean> function12;
        ReceiveChannel<? extends E> receiveChannel2;
        ChannelIterator<? extends E> channelIterator;
        Object obj;
        Ref.ObjectRef objectRef;
        ReceiveChannel<? extends E> receiveChannel3;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        Object hasNext;
        Throwable th;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$lastOrNull$3) {
                channelsKt__Channels_commonKt$lastOrNull$3 = (ChannelsKt__Channels_commonKt$lastOrNull$3) continuation;
                int i2 = channelsKt__Channels_commonKt$lastOrNull$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$lastOrNull$3.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$lastOrNull$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$lastOrNull$3.label;
                    Throwable th2 = null;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        objectRef2.element = null;
                        try {
                            receiveChannel3 = receiveChannel;
                            objectRef = objectRef2;
                            obj = coroutine_suspended;
                            receiveChannel5 = receiveChannel3;
                            function12 = function1;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel2 = receiveChannel5;
                            receiveChannel4 = receiveChannel2;
                            channelsKt__Channels_commonKt$lastOrNull$3.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$lastOrNull$3.L$1 = function12;
                            channelsKt__Channels_commonKt$lastOrNull$3.L$2 = objectRef;
                            channelsKt__Channels_commonKt$lastOrNull$3.L$3 = receiveChannel5;
                            channelsKt__Channels_commonKt$lastOrNull$3.L$4 = receiveChannel4;
                            channelsKt__Channels_commonKt$lastOrNull$3.L$5 = th2;
                            channelsKt__Channels_commonKt$lastOrNull$3.L$6 = receiveChannel3;
                            channelsKt__Channels_commonKt$lastOrNull$3.L$7 = channelIterator;
                            channelsKt__Channels_commonKt$lastOrNull$3.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$lastOrNull$3);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel4 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$lastOrNull$3.L$7;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$lastOrNull$3.L$6;
                        th2 = (Throwable) channelsKt__Channels_commonKt$lastOrNull$3.L$5;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$lastOrNull$3.L$4;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$lastOrNull$3.L$3;
                        objectRef = (Ref.ObjectRef) channelsKt__Channels_commonKt$lastOrNull$3.L$2;
                        Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$lastOrNull$3.L$1;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$lastOrNull$3.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel4 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            if (!((Boolean) obj2).booleanValue()) {
                                try {
                                    ?? r14 = (Object) channelIterator3.next();
                                    if (function13.invoke(r14).booleanValue()) {
                                        objectRef.element = r14;
                                    }
                                    channelsKt__Channels_commonKt$lastOrNull$3.L$0 = receiveChannel2;
                                    channelsKt__Channels_commonKt$lastOrNull$3.L$1 = function12;
                                    channelsKt__Channels_commonKt$lastOrNull$3.L$2 = objectRef;
                                    channelsKt__Channels_commonKt$lastOrNull$3.L$3 = receiveChannel5;
                                    channelsKt__Channels_commonKt$lastOrNull$3.L$4 = receiveChannel4;
                                    channelsKt__Channels_commonKt$lastOrNull$3.L$5 = th2;
                                    channelsKt__Channels_commonKt$lastOrNull$3.L$6 = receiveChannel3;
                                    channelsKt__Channels_commonKt$lastOrNull$3.L$7 = channelIterator;
                                    channelsKt__Channels_commonKt$lastOrNull$3.label = 1;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$lastOrNull$3);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    function13 = function12;
                                    obj2 = hasNext;
                                    obj = obj;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj2).booleanValue()) {
                                        Unit unit = Unit.INSTANCE;
                                        InlineMarker.finallyStart(1);
                                        ChannelsKt.cancelConsumed(receiveChannel4, th2);
                                        InlineMarker.finallyEnd(1);
                                        return objectRef.element;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                                function12 = function13;
                                channelIterator = channelIterator3;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            receiveChannel4 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } catch (Throwable th6) {
            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(receiveChannel4, th);
            InlineMarker.finallyEnd(1);
            throw th6;
        }
        channelsKt__Channels_commonKt$lastOrNull$3 = new ChannelsKt__Channels_commonKt$lastOrNull$3(continuation);
        Object obj22 = channelsKt__Channels_commonKt$lastOrNull$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$lastOrNull$3.label;
        Throwable th22 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0097 A[Catch: all -> 0x006a, TRY_LEAVE, TryCatch #2 {all -> 0x006a, blocks: (B:20:0x0066, B:27:0x008f, B:29:0x0097, B:39:0x00c6, B:40:0x00cd), top: B:51:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00be A[Catch: all -> 0x0046, TRY_ENTER, TryCatch #1 {all -> 0x0046, blocks: (B:13:0x003e, B:33:0x00b2, B:37:0x00be, B:38:0x00c5), top: B:49:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c6 A[Catch: all -> 0x006a, TRY_ENTER, TryCatch #2 {all -> 0x006a, blocks: (B:20:0x0066, B:27:0x008f, B:29:0x0097, B:39:0x00c6, B:40:0x00cd), top: B:51:0x0066 }] */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object single(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$single$1 channelsKt__Channels_commonKt$single$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        Object obj2;
        Object obj3;
        ChannelIterator channelIterator;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th3;
        if (continuation instanceof ChannelsKt__Channels_commonKt$single$1) {
            channelsKt__Channels_commonKt$single$1 = (ChannelsKt__Channels_commonKt$single$1) continuation;
            int i2 = channelsKt__Channels_commonKt$single$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$single$1.label = i2 - Integer.MIN_VALUE;
                obj = channelsKt__Channels_commonKt$single$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$single$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        ChannelIterator<? extends E> it2 = receiveChannel.iterator();
                        channelsKt__Channels_commonKt$single$1.L$0 = receiveChannel;
                        channelsKt__Channels_commonKt$single$1.L$1 = receiveChannel;
                        channelsKt__Channels_commonKt$single$1.L$2 = null;
                        channelsKt__Channels_commonKt$single$1.L$3 = receiveChannel;
                        channelsKt__Channels_commonKt$single$1.L$4 = it2;
                        channelsKt__Channels_commonKt$single$1.label = 1;
                        Object hasNext = it2.hasNext(channelsKt__Channels_commonKt$single$1);
                        if (hasNext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel2 = receiveChannel;
                        receiveChannel3 = receiveChannel2;
                        channelIterator = it2;
                        receiveChannel4 = receiveChannel3;
                        th2 = null;
                        obj = hasNext;
                    } catch (Throwable th4) {
                        th = th4;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$single$1.L$4;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$single$1.L$3;
                    th2 = (Throwable) channelsKt__Channels_commonKt$single$1.L$2;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$single$1.L$1;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$single$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th5) {
                        th = th5;
                        throw th;
                    }
                } else if (i == 2) {
                    obj2 = channelsKt__Channels_commonKt$single$1.L$5;
                    ChannelIterator channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$single$1.L$4;
                    ReceiveChannel receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$single$1.L$3;
                    th3 = (Throwable) channelsKt__Channels_commonKt$single$1.L$2;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$single$1.L$1;
                    ReceiveChannel receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$single$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        obj3 = obj;
                        if (((Boolean) obj3).booleanValue()) {
                            return obj2;
                        }
                        throw new IllegalArgumentException("ReceiveChannel has more than one element.");
                    } catch (Throwable th6) {
                        th = th6;
                        try {
                            throw th;
                        } finally {
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (!((Boolean) obj).booleanValue()) {
                    obj2 = channelIterator.next();
                    channelsKt__Channels_commonKt$single$1.L$0 = receiveChannel3;
                    channelsKt__Channels_commonKt$single$1.L$1 = receiveChannel2;
                    channelsKt__Channels_commonKt$single$1.L$2 = th2;
                    channelsKt__Channels_commonKt$single$1.L$3 = receiveChannel4;
                    channelsKt__Channels_commonKt$single$1.L$4 = channelIterator;
                    channelsKt__Channels_commonKt$single$1.L$5 = obj2;
                    channelsKt__Channels_commonKt$single$1.label = 2;
                    obj3 = channelIterator.hasNext(channelsKt__Channels_commonKt$single$1);
                    if (obj3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    th3 = th2;
                    receiveChannel2 = receiveChannel2;
                    if (((Boolean) obj3).booleanValue()) {
                    }
                } else {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
            }
        }
        channelsKt__Channels_commonKt$single$1 = new ChannelsKt__Channels_commonKt$single$1(continuation);
        obj = channelsKt__Channels_commonKt$single$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$single$1.label;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8 A[Catch: all -> 0x00e8, TryCatch #1 {all -> 0x00e8, blocks: (B:21:0x007f, B:25:0x00a0, B:27:0x00a8, B:29:0x00b8, B:31:0x00bc, B:32:0x00c1, B:33:0x00c8, B:35:0x00ce), top: B:51:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce A[Catch: all -> 0x00e8, TRY_LEAVE, TryCatch #1 {all -> 0x00e8, blocks: (B:21:0x007f, B:25:0x00a0, B:27:0x00a8, B:29:0x00b8, B:31:0x00bc, B:32:0x00c1, B:33:0x00c8, B:35:0x00ce), top: B:51:0x007f }] */
    /* JADX WARN: Type inference failed for: r15v7, types: [T, java.lang.Object] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x009a -> B:25:0x00a0). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object single(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$single$3 channelsKt__Channels_commonKt$single$3;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        Function1<? super E, Boolean> function12;
        ReceiveChannel<? extends E> receiveChannel3;
        ChannelIterator<? extends E> channelIterator;
        Ref.ObjectRef objectRef;
        Ref.BooleanRef booleanRef;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$single$3) {
                channelsKt__Channels_commonKt$single$3 = (ChannelsKt__Channels_commonKt$single$3) continuation;
                int i2 = channelsKt__Channels_commonKt$single$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$single$3.label = i2 - Integer.MIN_VALUE;
                    Object obj = channelsKt__Channels_commonKt$single$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$single$3.label;
                    Throwable th2 = null;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        objectRef2.element = null;
                        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                        booleanRef2.element = false;
                        try {
                            objectRef = objectRef2;
                            coroutine_suspended = coroutine_suspended;
                            booleanRef = booleanRef2;
                            receiveChannel5 = receiveChannel;
                            receiveChannel2 = receiveChannel5;
                            function12 = function1;
                            receiveChannel3 = receiveChannel2;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel4 = receiveChannel3;
                            channelsKt__Channels_commonKt$single$3.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$single$3.L$1 = function12;
                            channelsKt__Channels_commonKt$single$3.L$2 = objectRef;
                            channelsKt__Channels_commonKt$single$3.L$3 = booleanRef;
                            channelsKt__Channels_commonKt$single$3.L$4 = receiveChannel5;
                            channelsKt__Channels_commonKt$single$3.L$5 = receiveChannel2;
                            channelsKt__Channels_commonKt$single$3.L$6 = th2;
                            channelsKt__Channels_commonKt$single$3.L$7 = receiveChannel4;
                            channelsKt__Channels_commonKt$single$3.L$8 = channelIterator;
                            channelsKt__Channels_commonKt$single$3.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$single$3);
                            if (hasNext != coroutine_suspended) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$single$3.L$8;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$single$3.L$7;
                        th2 = (Throwable) channelsKt__Channels_commonKt$single$3.L$6;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$single$3.L$5;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$single$3.L$4;
                        booleanRef = (Ref.BooleanRef) channelsKt__Channels_commonKt$single$3.L$3;
                        objectRef = (Ref.ObjectRef) channelsKt__Channels_commonKt$single$3.L$2;
                        Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$single$3.L$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$single$3.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            receiveChannel2 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            if (!((Boolean) obj).booleanValue()) {
                                try {
                                    ?? r15 = (Object) channelIterator3.next();
                                    if (function13.invoke(r15).booleanValue()) {
                                        if (!booleanRef.element) {
                                            objectRef.element = r15;
                                            booleanRef.element = true;
                                        } else {
                                            throw new IllegalArgumentException("ReceiveChannel contains more than one matching element.");
                                        }
                                    }
                                    channelsKt__Channels_commonKt$single$3.L$0 = receiveChannel3;
                                    channelsKt__Channels_commonKt$single$3.L$1 = function12;
                                    channelsKt__Channels_commonKt$single$3.L$2 = objectRef;
                                    channelsKt__Channels_commonKt$single$3.L$3 = booleanRef;
                                    channelsKt__Channels_commonKt$single$3.L$4 = receiveChannel5;
                                    channelsKt__Channels_commonKt$single$3.L$5 = receiveChannel2;
                                    channelsKt__Channels_commonKt$single$3.L$6 = th2;
                                    channelsKt__Channels_commonKt$single$3.L$7 = receiveChannel4;
                                    channelsKt__Channels_commonKt$single$3.L$8 = channelIterator;
                                    channelsKt__Channels_commonKt$single$3.label = 1;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$single$3);
                                    if (hasNext != coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    function13 = function12;
                                    obj = hasNext;
                                    receiveChannel4 = receiveChannel4;
                                    receiveChannel5 = receiveChannel5;
                                    coroutine_suspended = coroutine_suspended;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj).booleanValue()) {
                                        Unit unit = Unit.INSTANCE;
                                        InlineMarker.finallyStart(1);
                                        ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                        InlineMarker.finallyEnd(1);
                                        if (booleanRef.element) {
                                            return objectRef.element;
                                        }
                                        throw new NoSuchElementException("ReceiveChannel contains no element matching the predicate.");
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                                function12 = function13;
                                channelIterator = channelIterator3;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            receiveChannel2 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } catch (Throwable th6) {
            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(receiveChannel2, th);
            InlineMarker.finallyEnd(1);
            throw th6;
        }
        channelsKt__Channels_commonKt$single$3 = new ChannelsKt__Channels_commonKt$single$3(continuation);
        Object obj2 = channelsKt__Channels_commonKt$single$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$single$3.label;
        Throwable th22 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0099 A[Catch: all -> 0x006b, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x006b, blocks: (B:20:0x0067, B:27:0x008d, B:31:0x0099), top: B:53:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0 A[DONT_GENERATE] */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object singleOrNull(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$singleOrNull$1 channelsKt__Channels_commonKt$singleOrNull$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        Object obj2;
        Object obj3;
        ChannelIterator channelIterator;
        ReceiveChannel<? extends E> receiveChannel3;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th2;
        Throwable th3;
        if (continuation instanceof ChannelsKt__Channels_commonKt$singleOrNull$1) {
            channelsKt__Channels_commonKt$singleOrNull$1 = (ChannelsKt__Channels_commonKt$singleOrNull$1) continuation;
            int i2 = channelsKt__Channels_commonKt$singleOrNull$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$singleOrNull$1.label = i2 - Integer.MIN_VALUE;
                obj = channelsKt__Channels_commonKt$singleOrNull$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$singleOrNull$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        ChannelIterator<? extends E> it2 = receiveChannel.iterator();
                        channelsKt__Channels_commonKt$singleOrNull$1.L$0 = receiveChannel;
                        channelsKt__Channels_commonKt$singleOrNull$1.L$1 = receiveChannel;
                        channelsKt__Channels_commonKt$singleOrNull$1.L$2 = null;
                        channelsKt__Channels_commonKt$singleOrNull$1.L$3 = receiveChannel;
                        channelsKt__Channels_commonKt$singleOrNull$1.L$4 = it2;
                        channelsKt__Channels_commonKt$singleOrNull$1.label = 1;
                        Object hasNext = it2.hasNext(channelsKt__Channels_commonKt$singleOrNull$1);
                        if (hasNext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel2 = receiveChannel;
                        receiveChannel3 = receiveChannel2;
                        th3 = null;
                        channelIterator = it2;
                        obj = hasNext;
                        receiveChannel4 = receiveChannel3;
                    } catch (Throwable th4) {
                        th = th4;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$singleOrNull$1.L$4;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$singleOrNull$1.L$3;
                    th3 = (Throwable) channelsKt__Channels_commonKt$singleOrNull$1.L$2;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$singleOrNull$1.L$1;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$singleOrNull$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th5) {
                        th = th5;
                        throw th;
                    }
                } else if (i == 2) {
                    obj2 = channelsKt__Channels_commonKt$singleOrNull$1.L$5;
                    ChannelIterator channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$singleOrNull$1.L$4;
                    ReceiveChannel receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$singleOrNull$1.L$3;
                    th2 = (Throwable) channelsKt__Channels_commonKt$singleOrNull$1.L$2;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$singleOrNull$1.L$1;
                    ReceiveChannel receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$singleOrNull$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        obj3 = obj;
                        if (!((Boolean) obj3).booleanValue()) {
                            return null;
                        }
                        return obj2;
                    } catch (Throwable th6) {
                        th = th6;
                        try {
                            throw th;
                        } finally {
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((Boolean) obj).booleanValue()) {
                    return null;
                }
                obj2 = channelIterator.next();
                channelsKt__Channels_commonKt$singleOrNull$1.L$0 = receiveChannel3;
                channelsKt__Channels_commonKt$singleOrNull$1.L$1 = receiveChannel2;
                channelsKt__Channels_commonKt$singleOrNull$1.L$2 = th;
                channelsKt__Channels_commonKt$singleOrNull$1.L$3 = receiveChannel4;
                channelsKt__Channels_commonKt$singleOrNull$1.L$4 = channelIterator;
                channelsKt__Channels_commonKt$singleOrNull$1.L$5 = obj2;
                channelsKt__Channels_commonKt$singleOrNull$1.label = 2;
                obj3 = channelIterator.hasNext(channelsKt__Channels_commonKt$singleOrNull$1);
                if (obj3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                th2 = th;
                receiveChannel2 = receiveChannel2;
                if (!((Boolean) obj3).booleanValue()) {
                }
            }
        }
        channelsKt__Channels_commonKt$singleOrNull$1 = new ChannelsKt__Channels_commonKt$singleOrNull$1(continuation);
        obj = channelsKt__Channels_commonKt$singleOrNull$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$singleOrNull$1.label;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b4 A[Catch: all -> 0x00eb, TryCatch #2 {all -> 0x00eb, blocks: (B:21:0x0091, B:24:0x00ac, B:26:0x00b4, B:28:0x00c4, B:32:0x00d3, B:33:0x00d8), top: B:51:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d8 A[Catch: all -> 0x00eb, TRY_LEAVE, TryCatch #2 {all -> 0x00eb, blocks: (B:21:0x0091, B:24:0x00ac, B:26:0x00b4, B:28:0x00c4, B:32:0x00d3, B:33:0x00d8), top: B:51:0x00ac }] */
    /* JADX WARN: Type inference failed for: r13v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int, boolean] */
    /* JADX WARN: Unknown variable types count: 2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00a9 -> B:51:0x00ac). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object singleOrNull(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$singleOrNull$3 channelsKt__Channels_commonKt$singleOrNull$3;
        Object coroutine_suspended;
        int i;
        Object obj;
        Object obj2;
        Ref.ObjectRef objectRef;
        Ref.BooleanRef booleanRef;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel3;
        ReceiveChannel<? extends E> receiveChannel4;
        ChannelIterator<? extends E> channelIterator;
        Function1<? super E, Boolean> function12;
        ReceiveChannel<? extends E> receiveChannel5;
        ChannelIterator<? extends E> channelIterator2;
        if (continuation instanceof ChannelsKt__Channels_commonKt$singleOrNull$3) {
            channelsKt__Channels_commonKt$singleOrNull$3 = (ChannelsKt__Channels_commonKt$singleOrNull$3) continuation;
            int i2 = channelsKt__Channels_commonKt$singleOrNull$3.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$singleOrNull$3.label = i2 - Integer.MIN_VALUE;
                Object obj3 = channelsKt__Channels_commonKt$singleOrNull$3.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$singleOrNull$3.label;
                ?? r5 = 1;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj3);
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = null;
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    booleanRef2.element = false;
                    try {
                        receiveChannel3 = receiveChannel;
                        receiveChannel2 = receiveChannel3;
                        objectRef = objectRef2;
                        obj2 = coroutine_suspended;
                        booleanRef = booleanRef2;
                        th = null;
                        channelIterator2 = receiveChannel.iterator();
                        receiveChannel5 = receiveChannel2;
                        receiveChannel4 = receiveChannel5;
                        function12 = function1;
                        channelsKt__Channels_commonKt$singleOrNull$3.L$0 = receiveChannel5;
                        channelsKt__Channels_commonKt$singleOrNull$3.L$1 = function12;
                        channelsKt__Channels_commonKt$singleOrNull$3.L$2 = objectRef;
                        channelsKt__Channels_commonKt$singleOrNull$3.L$3 = booleanRef;
                        channelsKt__Channels_commonKt$singleOrNull$3.L$4 = receiveChannel4;
                        channelsKt__Channels_commonKt$singleOrNull$3.L$5 = receiveChannel3;
                        channelsKt__Channels_commonKt$singleOrNull$3.L$6 = th;
                        channelsKt__Channels_commonKt$singleOrNull$3.L$7 = receiveChannel2;
                        channelsKt__Channels_commonKt$singleOrNull$3.L$8 = channelIterator2;
                        channelsKt__Channels_commonKt$singleOrNull$3.label = r5;
                        obj = channelIterator2.hasNext(channelsKt__Channels_commonKt$singleOrNull$3);
                        channelIterator = channelIterator2;
                        if (obj == obj2) {
                        }
                        if (((Boolean) obj).booleanValue()) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        receiveChannel3 = receiveChannel;
                        throw th;
                    }
                } else if (i == r5) {
                    ChannelIterator<? extends E> channelIterator3 = (ChannelIterator) channelsKt__Channels_commonKt$singleOrNull$3.L$8;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$singleOrNull$3.L$7;
                    th = (Throwable) channelsKt__Channels_commonKt$singleOrNull$3.L$6;
                    ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$singleOrNull$3.L$5;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$singleOrNull$3.L$4;
                    booleanRef = (Ref.BooleanRef) channelsKt__Channels_commonKt$singleOrNull$3.L$3;
                    objectRef = (Ref.ObjectRef) channelsKt__Channels_commonKt$singleOrNull$3.L$2;
                    function12 = (Function1) channelsKt__Channels_commonKt$singleOrNull$3.L$1;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$singleOrNull$3.L$0;
                    try {
                        ResultKt.throwOnFailure(obj3);
                        obj = obj3;
                        obj2 = coroutine_suspended;
                        receiveChannel3 = receiveChannel6;
                        channelIterator = channelIterator3;
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel3 = receiveChannel6;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(r5);
                            ChannelsKt.cancelConsumed(receiveChannel3, th);
                            InlineMarker.finallyEnd(r5);
                        }
                    }
                    try {
                        if (((Boolean) obj).booleanValue()) {
                            ?? r13 = (Object) channelIterator.next();
                            channelIterator2 = channelIterator;
                            if (function12.invoke(r13).booleanValue()) {
                                if (booleanRef.element) {
                                    int i3 = 2;
                                    return null;
                                }
                                objectRef.element = r13;
                                booleanRef.element = r5;
                                channelIterator2 = channelIterator;
                            }
                            channelsKt__Channels_commonKt$singleOrNull$3.L$0 = receiveChannel5;
                            channelsKt__Channels_commonKt$singleOrNull$3.L$1 = function12;
                            channelsKt__Channels_commonKt$singleOrNull$3.L$2 = objectRef;
                            channelsKt__Channels_commonKt$singleOrNull$3.L$3 = booleanRef;
                            channelsKt__Channels_commonKt$singleOrNull$3.L$4 = receiveChannel4;
                            channelsKt__Channels_commonKt$singleOrNull$3.L$5 = receiveChannel3;
                            channelsKt__Channels_commonKt$singleOrNull$3.L$6 = th;
                            channelsKt__Channels_commonKt$singleOrNull$3.L$7 = receiveChannel2;
                            channelsKt__Channels_commonKt$singleOrNull$3.L$8 = channelIterator2;
                            channelsKt__Channels_commonKt$singleOrNull$3.label = r5;
                            obj = channelIterator2.hasNext(channelsKt__Channels_commonKt$singleOrNull$3);
                            channelIterator = channelIterator2;
                            if (obj == obj2) {
                                return obj2;
                            }
                            if (((Boolean) obj).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                InlineMarker.finallyStart(r5 == true ? 1 : 0);
                                ChannelsKt.cancelConsumed(receiveChannel3, th);
                                InlineMarker.finallyEnd(r5);
                                if (!booleanRef.element) {
                                    return null;
                                }
                                return objectRef.element;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$singleOrNull$3 = new ChannelsKt__Channels_commonKt$singleOrNull$3(continuation);
        Object obj32 = channelsKt__Channels_commonKt$singleOrNull$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$singleOrNull$3.label;
        ?? r52 = 1;
        if (i != 0) {
        }
    }

    public static /* synthetic */ ReceiveChannel drop$default(ReceiveChannel receiveChannel, int i, CoroutineContext coroutineContext, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.drop(receiveChannel, i, coroutineContext);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E> ReceiveChannel<E> drop(@NotNull ReceiveChannel<? extends E> receiveChannel, int i, @NotNull CoroutineContext coroutineContext) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$drop$1(receiveChannel, i, null), 6, null);
    }

    public static /* synthetic */ ReceiveChannel dropWhile$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.dropWhile(receiveChannel, coroutineContext, function2);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E> ReceiveChannel<E> dropWhile(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$dropWhile$1(receiveChannel, function2, null), 6, null);
    }

    public static /* synthetic */ ReceiveChannel filter$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.filter(receiveChannel, coroutineContext, function2);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E> ReceiveChannel<E> filter(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$filter$1(receiveChannel, function2, null), 6, null);
    }

    public static /* synthetic */ ReceiveChannel filterIndexed$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function3 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.filterIndexed(receiveChannel, coroutineContext, function3);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E> ReceiveChannel<E> filterIndexed(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function3<? super Integer, ? super E, ? super Continuation<? super Boolean>, ? extends Object> function3) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$filterIndexed$1(receiveChannel, function3, null), 6, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bc A[Catch: all -> 0x00f5, TryCatch #0 {all -> 0x00f5, blocks: (B:21:0x0097, B:24:0x00b4, B:26:0x00bc, B:28:0x00e3, B:30:0x00e8), top: B:41:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e8 A[Catch: all -> 0x00f5, TRY_LEAVE, TryCatch #0 {all -> 0x00f5, blocks: (B:21:0x0097, B:24:0x00b4, B:26:0x00bc, B:28:0x00e3, B:30:0x00e8), top: B:41:0x0097 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00b1 -> B:24:0x00b4). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends Collection<? super E>> Object filterIndexedTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Function2<? super Integer, ? super E, Boolean> function2, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$filterIndexedTo$1 channelsKt__Channels_commonKt$filterIndexedTo$1;
        Object coroutine_suspended;
        int i;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        Ref.IntRef intRef;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        Function2<? super Integer, ? super E, Boolean> function22;
        ChannelIterator<? extends E> channelIterator;
        C c2;
        ReceiveChannel<? extends E> receiveChannel6;
        Object hasNext;
        ChannelIterator<? extends E> channelIterator2;
        Collection collection;
        if (continuation instanceof ChannelsKt__Channels_commonKt$filterIndexedTo$1) {
            channelsKt__Channels_commonKt$filterIndexedTo$1 = (ChannelsKt__Channels_commonKt$filterIndexedTo$1) continuation;
            int i2 = channelsKt__Channels_commonKt$filterIndexedTo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$filterIndexedTo$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$filterIndexedTo$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$filterIndexedTo$1.label;
                int i3 = 1;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    Ref.IntRef intRef2 = new Ref.IntRef();
                    intRef2.element = 0;
                    th2 = null;
                    try {
                        receiveChannel5 = receiveChannel;
                        receiveChannel4 = receiveChannel5;
                        receiveChannel2 = receiveChannel4;
                        receiveChannel3 = receiveChannel2;
                        intRef = intRef2;
                        obj = coroutine_suspended;
                        channelIterator = receiveChannel.iterator();
                        receiveChannel6 = receiveChannel3;
                        c2 = c;
                        function22 = function2;
                        channelsKt__Channels_commonKt$filterIndexedTo$1.L$0 = receiveChannel6;
                        channelsKt__Channels_commonKt$filterIndexedTo$1.L$1 = c2;
                        channelsKt__Channels_commonKt$filterIndexedTo$1.L$2 = function22;
                        channelsKt__Channels_commonKt$filterIndexedTo$1.L$3 = receiveChannel5;
                        channelsKt__Channels_commonKt$filterIndexedTo$1.L$4 = intRef;
                        channelsKt__Channels_commonKt$filterIndexedTo$1.L$5 = receiveChannel4;
                        channelsKt__Channels_commonKt$filterIndexedTo$1.L$6 = receiveChannel2;
                        channelsKt__Channels_commonKt$filterIndexedTo$1.L$7 = th2;
                        channelsKt__Channels_commonKt$filterIndexedTo$1.L$8 = receiveChannel3;
                        channelsKt__Channels_commonKt$filterIndexedTo$1.L$9 = channelIterator;
                        channelsKt__Channels_commonKt$filterIndexedTo$1.label = i3;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterIndexedTo$1);
                        collection = c2;
                        channelIterator2 = channelIterator;
                        if (hasNext == obj) {
                        }
                        if (((Boolean) hasNext).booleanValue()) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator3 = (ChannelIterator) channelsKt__Channels_commonKt$filterIndexedTo$1.L$9;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$filterIndexedTo$1.L$8;
                    th2 = (Throwable) channelsKt__Channels_commonKt$filterIndexedTo$1.L$7;
                    ReceiveChannel<? extends E> receiveChannel7 = (ReceiveChannel) channelsKt__Channels_commonKt$filterIndexedTo$1.L$6;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$filterIndexedTo$1.L$5;
                    intRef = (Ref.IntRef) channelsKt__Channels_commonKt$filterIndexedTo$1.L$4;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$filterIndexedTo$1.L$3;
                    function22 = (Function2) channelsKt__Channels_commonKt$filterIndexedTo$1.L$2;
                    Collection collection2 = (Collection) channelsKt__Channels_commonKt$filterIndexedTo$1.L$1;
                    receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$filterIndexedTo$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        hasNext = obj2;
                        obj = coroutine_suspended;
                        receiveChannel2 = receiveChannel7;
                        collection = collection2;
                        channelIterator2 = channelIterator3;
                        if (((Boolean) hasNext).booleanValue()) {
                            try {
                                Object next = channelIterator2.next();
                                int i4 = intRef.element;
                                intRef.element = i4 + 1;
                                IndexedValue indexedValue = new IndexedValue(i4, next);
                                int component1 = indexedValue.component1();
                                Object obj3 = (Object) indexedValue.component2();
                                if (function22.invoke(Boxing.boxInt(component1), obj3).booleanValue()) {
                                    collection.add(obj3);
                                }
                                channelsKt__Channels_commonKt$filterIndexedTo$1.L$0 = receiveChannel6;
                                channelsKt__Channels_commonKt$filterIndexedTo$1.L$1 = c2;
                                channelsKt__Channels_commonKt$filterIndexedTo$1.L$2 = function22;
                                channelsKt__Channels_commonKt$filterIndexedTo$1.L$3 = receiveChannel5;
                                channelsKt__Channels_commonKt$filterIndexedTo$1.L$4 = intRef;
                                channelsKt__Channels_commonKt$filterIndexedTo$1.L$5 = receiveChannel4;
                                channelsKt__Channels_commonKt$filterIndexedTo$1.L$6 = receiveChannel2;
                                channelsKt__Channels_commonKt$filterIndexedTo$1.L$7 = th2;
                                channelsKt__Channels_commonKt$filterIndexedTo$1.L$8 = receiveChannel3;
                                channelsKt__Channels_commonKt$filterIndexedTo$1.L$9 = channelIterator;
                                channelsKt__Channels_commonKt$filterIndexedTo$1.label = i3;
                                hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterIndexedTo$1);
                                collection = c2;
                                channelIterator2 = channelIterator;
                                if (hasNext == obj) {
                                    return obj;
                                }
                                if (((Boolean) hasNext).booleanValue()) {
                                    Unit unit = Unit.INSTANCE;
                                    return collection;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    throw th;
                                } finally {
                                    int i5 = 1;
                                    InlineMarker.finallyStart(i5);
                                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                                    InlineMarker.finallyEnd(i5);
                                }
                            }
                            i3 = 1;
                            c2 = collection;
                            channelIterator = channelIterator2;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        receiveChannel2 = receiveChannel7;
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$filterIndexedTo$1 = new ChannelsKt__Channels_commonKt$filterIndexedTo$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$filterIndexedTo$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$filterIndexedTo$1.label;
        int i32 = 1;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f8 A[Catch: all -> 0x009e, TryCatch #3 {all -> 0x009e, blocks: (B:13:0x005e, B:18:0x0095, B:28:0x00f0, B:30:0x00f8, B:32:0x0121, B:40:0x0168), top: B:58:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0168 A[Catch: all -> 0x009e, TRY_LEAVE, TryCatch #3 {all -> 0x009e, blocks: (B:13:0x005e, B:18:0x0095, B:28:0x00f0, B:30:0x00f8, B:32:0x0121, B:40:0x0168), top: B:58:0x0024 }] */
    /* JADX WARN: Type inference failed for: r13v10, types: [kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x014b -> B:36:0x014c). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x015e -> B:37:0x014d). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends SendChannel<? super E>> Object filterIndexedTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Function2<? super Integer, ? super E, Boolean> function2, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$filterIndexedTo$3 channelsKt__Channels_commonKt$filterIndexedTo$3;
        Object coroutine_suspended;
        int i;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Ref.IntRef intRef;
        ReceiveChannel<? extends E> receiveChannel5;
        ChannelIterator<? extends E> channelIterator;
        Function2<? super Integer, ? super E, Boolean> function22;
        C c2;
        ReceiveChannel<? extends E> receiveChannel6;
        Object hasNext;
        SendChannel sendChannel;
        C c3;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$filterIndexedTo$3) {
                channelsKt__Channels_commonKt$filterIndexedTo$3 = (ChannelsKt__Channels_commonKt$filterIndexedTo$3) continuation;
                int i2 = channelsKt__Channels_commonKt$filterIndexedTo$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$filterIndexedTo$3.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$filterIndexedTo$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$filterIndexedTo$3.label;
                    int i3 = 1;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        Ref.IntRef intRef2 = new Ref.IntRef();
                        intRef2.element = 0;
                        th2 = null;
                        try {
                            channelIterator = receiveChannel.iterator();
                            receiveChannel5 = receiveChannel;
                            receiveChannel4 = receiveChannel5;
                            receiveChannel2 = receiveChannel4;
                            receiveChannel3 = receiveChannel2;
                            intRef = intRef2;
                            obj = coroutine_suspended;
                            receiveChannel6 = receiveChannel3;
                            c2 = c;
                            function22 = function2;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$0 = receiveChannel6;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$1 = c2;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$2 = function22;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$3 = receiveChannel5;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$4 = intRef;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$5 = receiveChannel4;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$6 = receiveChannel2;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$7 = th2;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$8 = receiveChannel3;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$9 = channelIterator;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.label = i3;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterIndexedTo$3);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                            throw th;
                        }
                    } else if (i == 1) {
                        channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$filterIndexedTo$3.L$9;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$filterIndexedTo$3.L$8;
                        th2 = (Throwable) channelsKt__Channels_commonKt$filterIndexedTo$3.L$7;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$filterIndexedTo$3.L$6;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$filterIndexedTo$3.L$5;
                        intRef = (Ref.IntRef) channelsKt__Channels_commonKt$filterIndexedTo$3.L$4;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$filterIndexedTo$3.L$3;
                        function22 = (Function2) channelsKt__Channels_commonKt$filterIndexedTo$3.L$2;
                        SendChannel sendChannel2 = (SendChannel) channelsKt__Channels_commonKt$filterIndexedTo$3.L$1;
                        receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$filterIndexedTo$3.L$0;
                        ResultKt.throwOnFailure(obj2);
                        hasNext = obj2;
                        sendChannel = sendChannel2;
                        if (!((Boolean) hasNext).booleanValue()) {
                        }
                    } else if (i == 2) {
                        Object obj3 = channelsKt__Channels_commonKt$filterIndexedTo$3.L$13;
                        int i4 = channelsKt__Channels_commonKt$filterIndexedTo$3.I$0;
                        IndexedValue indexedValue = (IndexedValue) channelsKt__Channels_commonKt$filterIndexedTo$3.L$12;
                        Object obj4 = channelsKt__Channels_commonKt$filterIndexedTo$3.L$11;
                        Object obj5 = channelsKt__Channels_commonKt$filterIndexedTo$3.L$10;
                        channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$filterIndexedTo$3.L$9;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$filterIndexedTo$3.L$8;
                        th2 = (Throwable) channelsKt__Channels_commonKt$filterIndexedTo$3.L$7;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$filterIndexedTo$3.L$6;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$filterIndexedTo$3.L$5;
                        intRef = (Ref.IntRef) channelsKt__Channels_commonKt$filterIndexedTo$3.L$4;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$filterIndexedTo$3.L$3;
                        function22 = (Function2) channelsKt__Channels_commonKt$filterIndexedTo$3.L$2;
                        ?? r13 = (SendChannel) channelsKt__Channels_commonKt$filterIndexedTo$3.L$1;
                        receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$filterIndexedTo$3.L$0;
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        C c4 = r13;
                        try {
                            c3 = c4;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$0 = receiveChannel6;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$1 = c2;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$2 = function22;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$3 = receiveChannel5;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$4 = intRef;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$5 = receiveChannel4;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$6 = receiveChannel2;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$7 = th2;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$8 = receiveChannel3;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.L$9 = channelIterator;
                            channelsKt__Channels_commonKt$filterIndexedTo$3.label = i3;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterIndexedTo$3);
                            if (hasNext != obj) {
                                return obj;
                            }
                            sendChannel = c2;
                            coroutine_suspended = obj;
                            function22 = function22;
                            channelIterator = channelIterator;
                            receiveChannel3 = receiveChannel3;
                            receiveChannel5 = receiveChannel5;
                            th2 = th2;
                            intRef = intRef;
                            receiveChannel2 = receiveChannel2;
                            if (!((Boolean) hasNext).booleanValue()) {
                                Object next = channelIterator.next();
                                int i5 = intRef.element;
                                intRef.element = i5 + 1;
                                IndexedValue indexedValue2 = new IndexedValue(i5, next);
                                int component1 = indexedValue2.component1();
                                Object obj6 = (Object) indexedValue2.component2();
                                if (function22.invoke(Boxing.boxInt(component1), obj6).booleanValue()) {
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$0 = receiveChannel6;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$1 = sendChannel;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$2 = function22;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$3 = receiveChannel5;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$4 = intRef;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$5 = receiveChannel4;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$6 = receiveChannel2;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$7 = th2;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$8 = receiveChannel3;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$9 = channelIterator;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$10 = next;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$11 = next;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$12 = indexedValue2;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.I$0 = component1;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$13 = obj6;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.label = 2;
                                    Object send = sendChannel.send(obj6, channelsKt__Channels_commonKt$filterIndexedTo$3);
                                    obj = coroutine_suspended;
                                    if (send == obj) {
                                        return obj;
                                    }
                                    receiveChannel6 = receiveChannel6;
                                    c4 = sendChannel;
                                    c3 = c4;
                                    i3 = 1;
                                    c2 = c3;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$0 = receiveChannel6;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$1 = c2;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$2 = function22;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$3 = receiveChannel5;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$4 = intRef;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$5 = receiveChannel4;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$6 = receiveChannel2;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$7 = th2;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$8 = receiveChannel3;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$9 = channelIterator;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.label = i3;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterIndexedTo$3);
                                    if (hasNext != obj) {
                                    }
                                } else {
                                    obj = coroutine_suspended;
                                    c3 = sendChannel;
                                    i3 = 1;
                                    c2 = c3;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$0 = receiveChannel6;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$1 = c2;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$2 = function22;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$3 = receiveChannel5;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$4 = intRef;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$5 = receiveChannel4;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$6 = receiveChannel2;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$7 = th2;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$8 = receiveChannel3;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.L$9 = channelIterator;
                                    channelsKt__Channels_commonKt$filterIndexedTo$3.label = i3;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterIndexedTo$3);
                                    if (hasNext != obj) {
                                    }
                                }
                            } else {
                                Unit unit = Unit.INSTANCE;
                                return sendChannel;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            receiveChannel2 = receiveChannel2;
                            try {
                                throw th;
                            } finally {
                                int i6 = 1;
                                InlineMarker.finallyStart(i6);
                                ChannelsKt.cancelConsumed(receiveChannel2, th);
                                InlineMarker.finallyEnd(i6);
                            }
                        }
                        i3 = 1;
                        c2 = c3;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            if (i != 0) {
            }
        } catch (Throwable th5) {
            th = th5;
        }
        channelsKt__Channels_commonKt$filterIndexedTo$3 = new ChannelsKt__Channels_commonKt$filterIndexedTo$3(continuation);
        Object obj22 = channelsKt__Channels_commonKt$filterIndexedTo$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$filterIndexedTo$3.label;
        int i32 = 1;
    }

    public static /* synthetic */ ReceiveChannel filterNot$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.filterNot(receiveChannel, coroutineContext, function2);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E> ReceiveChannel<E> filterNot(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return ChannelsKt.filter(receiveChannel, coroutineContext, new ChannelsKt__Channels_commonKt$filterNot$1(function2, null));
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E> ReceiveChannel<E> filterNotNull(@NotNull ReceiveChannel<? extends E> receiveChannel) {
        ReceiveChannel<E> filter$default;
        filter$default = filter$default(receiveChannel, null, new ChannelsKt__Channels_commonKt$filterNotNull$1(null), 1, null);
        if (filter$default != null) {
            return filter$default;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E>");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b A[Catch: all -> 0x009d, TryCatch #1 {all -> 0x009d, blocks: (B:21:0x0068, B:25:0x0083, B:27:0x008b, B:29:0x0091, B:31:0x0097), top: B:43:0x0068 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097 A[Catch: all -> 0x009d, TRY_LEAVE, TryCatch #1 {all -> 0x009d, blocks: (B:21:0x0068, B:25:0x0083, B:27:0x008b, B:29:0x0091, B:31:0x0097), top: B:43:0x0068 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007f -> B:25:0x0083). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends Collection<? super E>> Object filterNotNullTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$filterNotNullTo$1 channelsKt__Channels_commonKt$filterNotNullTo$1;
        Object coroutine_suspended;
        int i;
        C c2;
        ReceiveChannel<? extends E> receiveChannel2;
        ChannelIterator<? extends E> channelIterator;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        Object hasNext;
        Throwable th2;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$filterNotNullTo$1) {
                channelsKt__Channels_commonKt$filterNotNullTo$1 = (ChannelsKt__Channels_commonKt$filterNotNullTo$1) continuation;
                int i2 = channelsKt__Channels_commonKt$filterNotNullTo$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$filterNotNullTo$1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$filterNotNullTo$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$filterNotNullTo$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        th = null;
                        try {
                            receiveChannel3 = receiveChannel;
                            obj = coroutine_suspended;
                            receiveChannel5 = receiveChannel3;
                            c2 = c;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel2 = receiveChannel5;
                            receiveChannel4 = receiveChannel2;
                            channelsKt__Channels_commonKt$filterNotNullTo$1.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$filterNotNullTo$1.L$1 = c2;
                            channelsKt__Channels_commonKt$filterNotNullTo$1.L$2 = receiveChannel5;
                            channelsKt__Channels_commonKt$filterNotNullTo$1.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$filterNotNullTo$1.L$4 = th;
                            channelsKt__Channels_commonKt$filterNotNullTo$1.L$5 = receiveChannel3;
                            channelsKt__Channels_commonKt$filterNotNullTo$1.L$6 = channelIterator;
                            channelsKt__Channels_commonKt$filterNotNullTo$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterNotNullTo$1);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            receiveChannel4 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$filterNotNullTo$1.L$6;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotNullTo$1.L$5;
                        th = (Throwable) channelsKt__Channels_commonKt$filterNotNullTo$1.L$4;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotNullTo$1.L$3;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotNullTo$1.L$2;
                        Collection collection = (Collection) channelsKt__Channels_commonKt$filterNotNullTo$1.L$1;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotNullTo$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel4 = receiveChannel6;
                            Collection collection2 = collection;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            if (!((Boolean) obj2).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                return collection2;
                            }
                            try {
                                Object next = channelIterator3.next();
                                if (next != null) {
                                    collection2.add(next);
                                }
                                channelsKt__Channels_commonKt$filterNotNullTo$1.L$0 = receiveChannel2;
                                channelsKt__Channels_commonKt$filterNotNullTo$1.L$1 = c2;
                                channelsKt__Channels_commonKt$filterNotNullTo$1.L$2 = receiveChannel5;
                                channelsKt__Channels_commonKt$filterNotNullTo$1.L$3 = receiveChannel4;
                                channelsKt__Channels_commonKt$filterNotNullTo$1.L$4 = th;
                                channelsKt__Channels_commonKt$filterNotNullTo$1.L$5 = receiveChannel3;
                                channelsKt__Channels_commonKt$filterNotNullTo$1.L$6 = channelIterator;
                                channelsKt__Channels_commonKt$filterNotNullTo$1.label = 1;
                                hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterNotNullTo$1);
                                if (hasNext != obj) {
                                    return obj;
                                }
                                collection2 = c2;
                                obj2 = hasNext;
                                obj = obj;
                                channelIterator3 = channelIterator;
                                if (!((Boolean) obj2).booleanValue()) {
                                }
                            } catch (Throwable th4) {
                                th2 = th4;
                            }
                            c2 = collection2;
                            channelIterator = channelIterator3;
                        } catch (Throwable th5) {
                            th2 = th5;
                            receiveChannel4 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th2;
                }
            }
            throw th2;
        } finally {
            ChannelsKt.cancelConsumed(receiveChannel4, th2);
        }
        channelsKt__Channels_commonKt$filterNotNullTo$1 = new ChannelsKt__Channels_commonKt$filterNotNullTo$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$filterNotNullTo$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$filterNotNullTo$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0087: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:21:0x0087 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bc A[Catch: all -> 0x00e8, TryCatch #1 {all -> 0x00e8, blocks: (B:25:0x0097, B:29:0x00b4, B:31:0x00bc, B:33:0x00c2, B:37:0x00e2), top: B:48:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e2 A[Catch: all -> 0x00e8, TRY_LEAVE, TryCatch #1 {all -> 0x00e8, blocks: (B:25:0x0097, B:29:0x00b4, B:31:0x00bc, B:33:0x00c2, B:37:0x00e2), top: B:48:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0024 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00dd -> B:48:0x0097). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends SendChannel<? super E>> Object filterNotNullTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$filterNotNullTo$3 channelsKt__Channels_commonKt$filterNotNullTo$3;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        SendChannel sendChannel;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th2;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        ReceiveChannel<? extends E> receiveChannel5;
        Object obj2;
        ChannelsKt__Channels_commonKt$filterNotNullTo$3 channelsKt__Channels_commonKt$filterNotNullTo$32;
        ReceiveChannel<? extends E> receiveChannel6;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$filterNotNullTo$3) {
                channelsKt__Channels_commonKt$filterNotNullTo$3 = (ChannelsKt__Channels_commonKt$filterNotNullTo$3) continuation;
                int i2 = channelsKt__Channels_commonKt$filterNotNullTo$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$filterNotNullTo$3.label = i2 - Integer.MIN_VALUE;
                    Object obj3 = channelsKt__Channels_commonKt$filterNotNullTo$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$filterNotNullTo$3.label;
                    if (i == 0) {
                        try {
                            if (i == 1) {
                                channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$filterNotNullTo$3.L$6;
                                receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotNullTo$3.L$5;
                                th2 = (Throwable) channelsKt__Channels_commonKt$filterNotNullTo$3.L$4;
                                receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotNullTo$3.L$3;
                                receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotNullTo$3.L$2;
                                sendChannel = (SendChannel) channelsKt__Channels_commonKt$filterNotNullTo$3.L$1;
                                receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotNullTo$3.L$0;
                                ResultKt.throwOnFailure(obj3);
                                obj2 = coroutine_suspended;
                                channelsKt__Channels_commonKt$filterNotNullTo$32 = channelsKt__Channels_commonKt$filterNotNullTo$3;
                                if (!((Boolean) obj3).booleanValue()) {
                                    Unit unit = Unit.INSTANCE;
                                    return sendChannel;
                                }
                                Object next = channelIterator.next();
                                if (next != null) {
                                    channelsKt__Channels_commonKt$filterNotNullTo$32.L$0 = receiveChannel;
                                    channelsKt__Channels_commonKt$filterNotNullTo$32.L$1 = sendChannel;
                                    channelsKt__Channels_commonKt$filterNotNullTo$32.L$2 = receiveChannel5;
                                    channelsKt__Channels_commonKt$filterNotNullTo$32.L$3 = receiveChannel2;
                                    channelsKt__Channels_commonKt$filterNotNullTo$32.L$4 = th2;
                                    channelsKt__Channels_commonKt$filterNotNullTo$32.L$5 = receiveChannel6;
                                    channelsKt__Channels_commonKt$filterNotNullTo$32.L$6 = channelIterator;
                                    channelsKt__Channels_commonKt$filterNotNullTo$32.L$7 = next;
                                    channelsKt__Channels_commonKt$filterNotNullTo$32.L$8 = next;
                                    channelsKt__Channels_commonKt$filterNotNullTo$32.label = 2;
                                    if (sendChannel.send(next, channelsKt__Channels_commonKt$filterNotNullTo$32) == obj2) {
                                        return obj2;
                                    }
                                }
                                receiveChannel3 = receiveChannel5;
                                receiveChannel4 = receiveChannel6;
                                channelsKt__Channels_commonKt$filterNotNullTo$3 = channelsKt__Channels_commonKt$filterNotNullTo$32;
                                obj = obj2;
                                sendChannel = sendChannel;
                            } else if (i == 2) {
                                Object obj4 = channelsKt__Channels_commonKt$filterNotNullTo$3.L$8;
                                Object obj5 = channelsKt__Channels_commonKt$filterNotNullTo$3.L$7;
                                channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$filterNotNullTo$3.L$6;
                                receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotNullTo$3.L$5;
                                th2 = (Throwable) channelsKt__Channels_commonKt$filterNotNullTo$3.L$4;
                                receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotNullTo$3.L$3;
                                receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotNullTo$3.L$2;
                                C c2 = (C) ((SendChannel) channelsKt__Channels_commonKt$filterNotNullTo$3.L$1);
                                receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotNullTo$3.L$0;
                                ResultKt.throwOnFailure(obj3);
                                obj = coroutine_suspended;
                                sendChannel = c2;
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                throw th;
                            } finally {
                                ChannelsKt.cancelConsumed(receiveChannel2, th);
                            }
                        }
                    } else {
                        ResultKt.throwOnFailure(obj3);
                        th2 = null;
                        try {
                            channelIterator = receiveChannel.iterator();
                            receiveChannel4 = receiveChannel;
                            obj = coroutine_suspended;
                            receiveChannel3 = receiveChannel4;
                            receiveChannel2 = receiveChannel3;
                            sendChannel = c;
                        } catch (Throwable th4) {
                            th = th4;
                            receiveChannel2 = receiveChannel;
                            throw th;
                        }
                    }
                    channelsKt__Channels_commonKt$filterNotNullTo$3.L$0 = receiveChannel;
                    channelsKt__Channels_commonKt$filterNotNullTo$3.L$1 = sendChannel;
                    channelsKt__Channels_commonKt$filterNotNullTo$3.L$2 = receiveChannel3;
                    channelsKt__Channels_commonKt$filterNotNullTo$3.L$3 = receiveChannel2;
                    channelsKt__Channels_commonKt$filterNotNullTo$3.L$4 = th2;
                    channelsKt__Channels_commonKt$filterNotNullTo$3.L$5 = receiveChannel4;
                    channelsKt__Channels_commonKt$filterNotNullTo$3.L$6 = channelIterator;
                    channelsKt__Channels_commonKt$filterNotNullTo$3.label = 1;
                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterNotNullTo$3);
                    if (hasNext != obj) {
                        return obj;
                    }
                    receiveChannel5 = receiveChannel3;
                    obj3 = hasNext;
                    obj2 = obj;
                    channelsKt__Channels_commonKt$filterNotNullTo$32 = channelsKt__Channels_commonKt$filterNotNullTo$3;
                    receiveChannel6 = receiveChannel4;
                    if (!((Boolean) obj3).booleanValue()) {
                    }
                }
            }
            channelsKt__Channels_commonKt$filterNotNullTo$3.L$0 = receiveChannel;
            channelsKt__Channels_commonKt$filterNotNullTo$3.L$1 = sendChannel;
            channelsKt__Channels_commonKt$filterNotNullTo$3.L$2 = receiveChannel3;
            channelsKt__Channels_commonKt$filterNotNullTo$3.L$3 = receiveChannel2;
            channelsKt__Channels_commonKt$filterNotNullTo$3.L$4 = th2;
            channelsKt__Channels_commonKt$filterNotNullTo$3.L$5 = receiveChannel4;
            channelsKt__Channels_commonKt$filterNotNullTo$3.L$6 = channelIterator;
            channelsKt__Channels_commonKt$filterNotNullTo$3.label = 1;
            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterNotNullTo$3);
            if (hasNext != obj) {
            }
        } catch (Throwable th5) {
            th = th5;
            throw th;
        }
        channelsKt__Channels_commonKt$filterNotNullTo$3 = new ChannelsKt__Channels_commonKt$filterNotNullTo$3(continuation);
        Object obj32 = channelsKt__Channels_commonKt$filterNotNullTo$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$filterNotNullTo$3.label;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:12:0x0045, B:20:0x006c, B:24:0x008a, B:26:0x0092, B:28:0x00a2, B:30:0x00a9), top: B:39:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:12:0x0045, B:20:0x006c, B:24:0x008a, B:26:0x0092, B:28:0x00a2, B:30:0x00a9), top: B:39:0x0045 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0085 -> B:24:0x008a). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends Collection<? super E>> Object filterNotTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$filterNotTo$1 channelsKt__Channels_commonKt$filterNotTo$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Function1<? super E, Boolean> function12;
        ReceiveChannel<? extends E> receiveChannel5;
        Object obj;
        C c2;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$filterNotTo$1) {
            channelsKt__Channels_commonKt$filterNotTo$1 = (ChannelsKt__Channels_commonKt$filterNotTo$1) continuation;
            int i2 = channelsKt__Channels_commonKt$filterNotTo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$filterNotTo$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$filterNotTo$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$filterNotTo$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    th2 = null;
                    try {
                        receiveChannel5 = receiveChannel;
                        obj = coroutine_suspended;
                        receiveChannel4 = receiveChannel5;
                        function12 = function1;
                        channelIterator = receiveChannel.iterator();
                        receiveChannel2 = receiveChannel4;
                        c2 = c;
                        receiveChannel3 = receiveChannel2;
                        channelsKt__Channels_commonKt$filterNotTo$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$filterNotTo$1.L$1 = c2;
                        channelsKt__Channels_commonKt$filterNotTo$1.L$2 = function12;
                        channelsKt__Channels_commonKt$filterNotTo$1.L$3 = receiveChannel4;
                        channelsKt__Channels_commonKt$filterNotTo$1.L$4 = receiveChannel2;
                        channelsKt__Channels_commonKt$filterNotTo$1.L$5 = th2;
                        channelsKt__Channels_commonKt$filterNotTo$1.L$6 = receiveChannel5;
                        channelsKt__Channels_commonKt$filterNotTo$1.L$7 = channelIterator;
                        channelsKt__Channels_commonKt$filterNotTo$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterNotTo$1);
                        if (hasNext != obj) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$filterNotTo$1.L$7;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotTo$1.L$6;
                    th2 = (Throwable) channelsKt__Channels_commonKt$filterNotTo$1.L$5;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotTo$1.L$4;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotTo$1.L$3;
                    Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$filterNotTo$1.L$2;
                    Collection collection = (Collection) channelsKt__Channels_commonKt$filterNotTo$1.L$1;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotTo$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        Collection collection2 = collection;
                        if (!((Boolean) obj2).booleanValue()) {
                            Object obj3 = (Object) channelIterator3.next();
                            if (!function13.invoke(obj3).booleanValue()) {
                                collection2.add(obj3);
                            }
                            function12 = function13;
                            channelIterator = channelIterator3;
                            c2 = collection2;
                            channelsKt__Channels_commonKt$filterNotTo$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$filterNotTo$1.L$1 = c2;
                            channelsKt__Channels_commonKt$filterNotTo$1.L$2 = function12;
                            channelsKt__Channels_commonKt$filterNotTo$1.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$filterNotTo$1.L$4 = receiveChannel2;
                            channelsKt__Channels_commonKt$filterNotTo$1.L$5 = th2;
                            channelsKt__Channels_commonKt$filterNotTo$1.L$6 = receiveChannel5;
                            channelsKt__Channels_commonKt$filterNotTo$1.L$7 = channelIterator;
                            channelsKt__Channels_commonKt$filterNotTo$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterNotTo$1);
                            if (hasNext != obj) {
                                return obj;
                            }
                            function13 = function12;
                            obj2 = hasNext;
                            obj = obj;
                            receiveChannel5 = receiveChannel5;
                            channelIterator3 = channelIterator;
                            collection2 = c2;
                            if (!((Boolean) obj2).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                return collection2;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(1);
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            InlineMarker.finallyEnd(1);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$filterNotTo$1 = new ChannelsKt__Channels_commonKt$filterNotTo$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$filterNotTo$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$filterNotTo$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d1 A[Catch: all -> 0x009a, TryCatch #1 {all -> 0x009a, blocks: (B:13:0x004e, B:18:0x0086, B:24:0x00b0, B:27:0x00c9, B:29:0x00d1, B:31:0x00e1, B:34:0x00fe), top: B:46:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fe A[Catch: all -> 0x009a, TRY_LEAVE, TryCatch #1 {all -> 0x009a, blocks: (B:13:0x004e, B:18:0x0086, B:24:0x00b0, B:27:0x00c9, B:29:0x00d1, B:31:0x00e1, B:34:0x00fe), top: B:46:0x0024 }] */
    /* JADX WARN: Type inference failed for: r2v6, types: [kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00df -> B:24:0x00b0). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00fb -> B:24:0x00b0). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends SendChannel<? super E>> Object filterNotTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$filterNotTo$3 channelsKt__Channels_commonKt$filterNotTo$3;
        Object coroutine_suspended;
        int i;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        Object obj;
        Object obj2;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Function1<? super E, Boolean> function12;
        ChannelIterator<? extends E> channelIterator;
        SendChannel sendChannel;
        ReceiveChannel<? extends E> receiveChannel5;
        C c2;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$filterNotTo$3) {
                channelsKt__Channels_commonKt$filterNotTo$3 = (ChannelsKt__Channels_commonKt$filterNotTo$3) continuation;
                int i2 = channelsKt__Channels_commonKt$filterNotTo$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$filterNotTo$3.label = i2 - Integer.MIN_VALUE;
                    Object obj3 = channelsKt__Channels_commonKt$filterNotTo$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$filterNotTo$3.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj3);
                        th2 = null;
                        try {
                            channelIterator = receiveChannel.iterator();
                            receiveChannel4 = receiveChannel;
                            receiveChannel2 = receiveChannel4;
                            receiveChannel3 = receiveChannel2;
                            function12 = function1;
                            obj2 = coroutine_suspended;
                            receiveChannel5 = receiveChannel3;
                            c2 = c;
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                            try {
                                throw th;
                            } finally {
                                InlineMarker.finallyStart(1);
                                ChannelsKt.cancelConsumed(receiveChannel2, th);
                                InlineMarker.finallyEnd(1);
                            }
                        }
                    } else if (i == 1) {
                        channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$filterNotTo$3.L$7;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotTo$3.L$6;
                        th2 = (Throwable) channelsKt__Channels_commonKt$filterNotTo$3.L$5;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotTo$3.L$4;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotTo$3.L$3;
                        function12 = (Function1) channelsKt__Channels_commonKt$filterNotTo$3.L$2;
                        SendChannel sendChannel2 = (SendChannel) channelsKt__Channels_commonKt$filterNotTo$3.L$1;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotTo$3.L$0;
                        ResultKt.throwOnFailure(obj3);
                        obj = obj3;
                        obj2 = coroutine_suspended;
                        sendChannel = sendChannel2;
                        if (((Boolean) obj).booleanValue()) {
                            Object obj4 = (Object) channelIterator.next();
                            c2 = sendChannel;
                            if (!function12.invoke(obj4).booleanValue()) {
                                channelsKt__Channels_commonKt$filterNotTo$3.L$0 = receiveChannel5;
                                channelsKt__Channels_commonKt$filterNotTo$3.L$1 = sendChannel;
                                channelsKt__Channels_commonKt$filterNotTo$3.L$2 = function12;
                                channelsKt__Channels_commonKt$filterNotTo$3.L$3 = receiveChannel4;
                                channelsKt__Channels_commonKt$filterNotTo$3.L$4 = receiveChannel2;
                                channelsKt__Channels_commonKt$filterNotTo$3.L$5 = th2;
                                channelsKt__Channels_commonKt$filterNotTo$3.L$6 = receiveChannel3;
                                channelsKt__Channels_commonKt$filterNotTo$3.L$7 = channelIterator;
                                channelsKt__Channels_commonKt$filterNotTo$3.L$8 = obj4;
                                channelsKt__Channels_commonKt$filterNotTo$3.L$9 = obj4;
                                channelsKt__Channels_commonKt$filterNotTo$3.label = 2;
                                Object send = sendChannel.send(obj4, channelsKt__Channels_commonKt$filterNotTo$3);
                                c2 = sendChannel;
                                if (send == obj2) {
                                    return obj2;
                                }
                            }
                        } else {
                            Unit unit = Unit.INSTANCE;
                            return sendChannel;
                        }
                    } else if (i == 2) {
                        Object obj5 = channelsKt__Channels_commonKt$filterNotTo$3.L$9;
                        Object obj6 = channelsKt__Channels_commonKt$filterNotTo$3.L$8;
                        channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$filterNotTo$3.L$7;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotTo$3.L$6;
                        th2 = (Throwable) channelsKt__Channels_commonKt$filterNotTo$3.L$5;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotTo$3.L$4;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotTo$3.L$3;
                        function12 = (Function1) channelsKt__Channels_commonKt$filterNotTo$3.L$2;
                        ?? r2 = (SendChannel) channelsKt__Channels_commonKt$filterNotTo$3.L$1;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$filterNotTo$3.L$0;
                        ResultKt.throwOnFailure(obj3);
                        obj2 = coroutine_suspended;
                        c2 = r2;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    channelsKt__Channels_commonKt$filterNotTo$3.L$0 = receiveChannel5;
                    channelsKt__Channels_commonKt$filterNotTo$3.L$1 = c2;
                    channelsKt__Channels_commonKt$filterNotTo$3.L$2 = function12;
                    channelsKt__Channels_commonKt$filterNotTo$3.L$3 = receiveChannel4;
                    channelsKt__Channels_commonKt$filterNotTo$3.L$4 = receiveChannel2;
                    channelsKt__Channels_commonKt$filterNotTo$3.L$5 = th2;
                    channelsKt__Channels_commonKt$filterNotTo$3.L$6 = receiveChannel3;
                    channelsKt__Channels_commonKt$filterNotTo$3.L$7 = channelIterator;
                    channelsKt__Channels_commonKt$filterNotTo$3.label = 1;
                    obj = channelIterator.hasNext(channelsKt__Channels_commonKt$filterNotTo$3);
                    sendChannel = c2;
                    if (obj == obj2) {
                        return obj2;
                    }
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
            channelsKt__Channels_commonKt$filterNotTo$3.L$0 = receiveChannel5;
            channelsKt__Channels_commonKt$filterNotTo$3.L$1 = c2;
            channelsKt__Channels_commonKt$filterNotTo$3.L$2 = function12;
            channelsKt__Channels_commonKt$filterNotTo$3.L$3 = receiveChannel4;
            channelsKt__Channels_commonKt$filterNotTo$3.L$4 = receiveChannel2;
            channelsKt__Channels_commonKt$filterNotTo$3.L$5 = th2;
            channelsKt__Channels_commonKt$filterNotTo$3.L$6 = receiveChannel3;
            channelsKt__Channels_commonKt$filterNotTo$3.L$7 = channelIterator;
            channelsKt__Channels_commonKt$filterNotTo$3.label = 1;
            obj = channelIterator.hasNext(channelsKt__Channels_commonKt$filterNotTo$3);
            sendChannel = c2;
            if (obj == obj2) {
            }
            if (((Boolean) obj).booleanValue()) {
            }
        } catch (Throwable th4) {
            th = th4;
        }
        channelsKt__Channels_commonKt$filterNotTo$3 = new ChannelsKt__Channels_commonKt$filterNotTo$3(continuation);
        Object obj32 = channelsKt__Channels_commonKt$filterNotTo$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$filterNotTo$3.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:12:0x0045, B:20:0x006c, B:24:0x008a, B:26:0x0092, B:28:0x00a2, B:30:0x00a9), top: B:39:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:12:0x0045, B:20:0x006c, B:24:0x008a, B:26:0x0092, B:28:0x00a2, B:30:0x00a9), top: B:39:0x0045 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0085 -> B:24:0x008a). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends Collection<? super E>> Object filterTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$filterTo$1 channelsKt__Channels_commonKt$filterTo$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Function1<? super E, Boolean> function12;
        ReceiveChannel<? extends E> receiveChannel5;
        Object obj;
        C c2;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$filterTo$1) {
            channelsKt__Channels_commonKt$filterTo$1 = (ChannelsKt__Channels_commonKt$filterTo$1) continuation;
            int i2 = channelsKt__Channels_commonKt$filterTo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$filterTo$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$filterTo$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$filterTo$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    th2 = null;
                    try {
                        receiveChannel5 = receiveChannel;
                        obj = coroutine_suspended;
                        receiveChannel4 = receiveChannel5;
                        function12 = function1;
                        channelIterator = receiveChannel.iterator();
                        receiveChannel2 = receiveChannel4;
                        c2 = c;
                        receiveChannel3 = receiveChannel2;
                        channelsKt__Channels_commonKt$filterTo$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$filterTo$1.L$1 = c2;
                        channelsKt__Channels_commonKt$filterTo$1.L$2 = function12;
                        channelsKt__Channels_commonKt$filterTo$1.L$3 = receiveChannel4;
                        channelsKt__Channels_commonKt$filterTo$1.L$4 = receiveChannel2;
                        channelsKt__Channels_commonKt$filterTo$1.L$5 = th2;
                        channelsKt__Channels_commonKt$filterTo$1.L$6 = receiveChannel5;
                        channelsKt__Channels_commonKt$filterTo$1.L$7 = channelIterator;
                        channelsKt__Channels_commonKt$filterTo$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterTo$1);
                        if (hasNext != obj) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$filterTo$1.L$7;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$filterTo$1.L$6;
                    th2 = (Throwable) channelsKt__Channels_commonKt$filterTo$1.L$5;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$filterTo$1.L$4;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$filterTo$1.L$3;
                    Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$filterTo$1.L$2;
                    Collection collection = (Collection) channelsKt__Channels_commonKt$filterTo$1.L$1;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$filterTo$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        Collection collection2 = collection;
                        if (!((Boolean) obj2).booleanValue()) {
                            Object obj3 = (Object) channelIterator3.next();
                            if (function13.invoke(obj3).booleanValue()) {
                                collection2.add(obj3);
                            }
                            function12 = function13;
                            channelIterator = channelIterator3;
                            c2 = collection2;
                            channelsKt__Channels_commonKt$filterTo$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$filterTo$1.L$1 = c2;
                            channelsKt__Channels_commonKt$filterTo$1.L$2 = function12;
                            channelsKt__Channels_commonKt$filterTo$1.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$filterTo$1.L$4 = receiveChannel2;
                            channelsKt__Channels_commonKt$filterTo$1.L$5 = th2;
                            channelsKt__Channels_commonKt$filterTo$1.L$6 = receiveChannel5;
                            channelsKt__Channels_commonKt$filterTo$1.L$7 = channelIterator;
                            channelsKt__Channels_commonKt$filterTo$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterTo$1);
                            if (hasNext != obj) {
                                return obj;
                            }
                            function13 = function12;
                            obj2 = hasNext;
                            obj = obj;
                            receiveChannel5 = receiveChannel5;
                            channelIterator3 = channelIterator;
                            collection2 = c2;
                            if (!((Boolean) obj2).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                return collection2;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(1);
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            InlineMarker.finallyEnd(1);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$filterTo$1 = new ChannelsKt__Channels_commonKt$filterTo$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$filterTo$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$filterTo$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d1 A[Catch: all -> 0x009a, TryCatch #1 {all -> 0x009a, blocks: (B:13:0x004e, B:18:0x0086, B:24:0x00b0, B:27:0x00c9, B:29:0x00d1, B:31:0x00e1, B:34:0x00fe), top: B:46:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fe A[Catch: all -> 0x009a, TRY_LEAVE, TryCatch #1 {all -> 0x009a, blocks: (B:13:0x004e, B:18:0x0086, B:24:0x00b0, B:27:0x00c9, B:29:0x00d1, B:31:0x00e1, B:34:0x00fe), top: B:46:0x0024 }] */
    /* JADX WARN: Type inference failed for: r2v6, types: [kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00df -> B:24:0x00b0). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00fb -> B:24:0x00b0). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends SendChannel<? super E>> Object filterTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$filterTo$3 channelsKt__Channels_commonKt$filterTo$3;
        Object coroutine_suspended;
        int i;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        Object obj;
        Object obj2;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Function1<? super E, Boolean> function12;
        ChannelIterator<? extends E> channelIterator;
        SendChannel sendChannel;
        ReceiveChannel<? extends E> receiveChannel5;
        C c2;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$filterTo$3) {
                channelsKt__Channels_commonKt$filterTo$3 = (ChannelsKt__Channels_commonKt$filterTo$3) continuation;
                int i2 = channelsKt__Channels_commonKt$filterTo$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$filterTo$3.label = i2 - Integer.MIN_VALUE;
                    Object obj3 = channelsKt__Channels_commonKt$filterTo$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$filterTo$3.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj3);
                        th2 = null;
                        try {
                            channelIterator = receiveChannel.iterator();
                            receiveChannel4 = receiveChannel;
                            receiveChannel2 = receiveChannel4;
                            receiveChannel3 = receiveChannel2;
                            function12 = function1;
                            obj2 = coroutine_suspended;
                            receiveChannel5 = receiveChannel3;
                            c2 = c;
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                            try {
                                throw th;
                            } finally {
                                InlineMarker.finallyStart(1);
                                ChannelsKt.cancelConsumed(receiveChannel2, th);
                                InlineMarker.finallyEnd(1);
                            }
                        }
                    } else if (i == 1) {
                        channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$filterTo$3.L$7;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$filterTo$3.L$6;
                        th2 = (Throwable) channelsKt__Channels_commonKt$filterTo$3.L$5;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$filterTo$3.L$4;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$filterTo$3.L$3;
                        function12 = (Function1) channelsKt__Channels_commonKt$filterTo$3.L$2;
                        SendChannel sendChannel2 = (SendChannel) channelsKt__Channels_commonKt$filterTo$3.L$1;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$filterTo$3.L$0;
                        ResultKt.throwOnFailure(obj3);
                        obj = obj3;
                        obj2 = coroutine_suspended;
                        sendChannel = sendChannel2;
                        if (((Boolean) obj).booleanValue()) {
                            Object obj4 = (Object) channelIterator.next();
                            c2 = sendChannel;
                            if (function12.invoke(obj4).booleanValue()) {
                                channelsKt__Channels_commonKt$filterTo$3.L$0 = receiveChannel5;
                                channelsKt__Channels_commonKt$filterTo$3.L$1 = sendChannel;
                                channelsKt__Channels_commonKt$filterTo$3.L$2 = function12;
                                channelsKt__Channels_commonKt$filterTo$3.L$3 = receiveChannel4;
                                channelsKt__Channels_commonKt$filterTo$3.L$4 = receiveChannel2;
                                channelsKt__Channels_commonKt$filterTo$3.L$5 = th2;
                                channelsKt__Channels_commonKt$filterTo$3.L$6 = receiveChannel3;
                                channelsKt__Channels_commonKt$filterTo$3.L$7 = channelIterator;
                                channelsKt__Channels_commonKt$filterTo$3.L$8 = obj4;
                                channelsKt__Channels_commonKt$filterTo$3.L$9 = obj4;
                                channelsKt__Channels_commonKt$filterTo$3.label = 2;
                                Object send = sendChannel.send(obj4, channelsKt__Channels_commonKt$filterTo$3);
                                c2 = sendChannel;
                                if (send == obj2) {
                                    return obj2;
                                }
                            }
                        } else {
                            Unit unit = Unit.INSTANCE;
                            return sendChannel;
                        }
                    } else if (i == 2) {
                        Object obj5 = channelsKt__Channels_commonKt$filterTo$3.L$9;
                        Object obj6 = channelsKt__Channels_commonKt$filterTo$3.L$8;
                        channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$filterTo$3.L$7;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$filterTo$3.L$6;
                        th2 = (Throwable) channelsKt__Channels_commonKt$filterTo$3.L$5;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$filterTo$3.L$4;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$filterTo$3.L$3;
                        function12 = (Function1) channelsKt__Channels_commonKt$filterTo$3.L$2;
                        ?? r2 = (SendChannel) channelsKt__Channels_commonKt$filterTo$3.L$1;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$filterTo$3.L$0;
                        ResultKt.throwOnFailure(obj3);
                        obj2 = coroutine_suspended;
                        c2 = r2;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    channelsKt__Channels_commonKt$filterTo$3.L$0 = receiveChannel5;
                    channelsKt__Channels_commonKt$filterTo$3.L$1 = c2;
                    channelsKt__Channels_commonKt$filterTo$3.L$2 = function12;
                    channelsKt__Channels_commonKt$filterTo$3.L$3 = receiveChannel4;
                    channelsKt__Channels_commonKt$filterTo$3.L$4 = receiveChannel2;
                    channelsKt__Channels_commonKt$filterTo$3.L$5 = th2;
                    channelsKt__Channels_commonKt$filterTo$3.L$6 = receiveChannel3;
                    channelsKt__Channels_commonKt$filterTo$3.L$7 = channelIterator;
                    channelsKt__Channels_commonKt$filterTo$3.label = 1;
                    obj = channelIterator.hasNext(channelsKt__Channels_commonKt$filterTo$3);
                    sendChannel = c2;
                    if (obj == obj2) {
                        return obj2;
                    }
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
            channelsKt__Channels_commonKt$filterTo$3.L$0 = receiveChannel5;
            channelsKt__Channels_commonKt$filterTo$3.L$1 = c2;
            channelsKt__Channels_commonKt$filterTo$3.L$2 = function12;
            channelsKt__Channels_commonKt$filterTo$3.L$3 = receiveChannel4;
            channelsKt__Channels_commonKt$filterTo$3.L$4 = receiveChannel2;
            channelsKt__Channels_commonKt$filterTo$3.L$5 = th2;
            channelsKt__Channels_commonKt$filterTo$3.L$6 = receiveChannel3;
            channelsKt__Channels_commonKt$filterTo$3.L$7 = channelIterator;
            channelsKt__Channels_commonKt$filterTo$3.label = 1;
            obj = channelIterator.hasNext(channelsKt__Channels_commonKt$filterTo$3);
            sendChannel = c2;
            if (obj == obj2) {
            }
            if (((Boolean) obj).booleanValue()) {
            }
        } catch (Throwable th4) {
            th = th4;
        }
        channelsKt__Channels_commonKt$filterTo$3 = new ChannelsKt__Channels_commonKt$filterTo$3(continuation);
        Object obj32 = channelsKt__Channels_commonKt$filterTo$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$filterTo$3.label;
    }

    public static /* synthetic */ ReceiveChannel take$default(ReceiveChannel receiveChannel, int i, CoroutineContext coroutineContext, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.take(receiveChannel, i, coroutineContext);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E> ReceiveChannel<E> take(@NotNull ReceiveChannel<? extends E> receiveChannel, int i, @NotNull CoroutineContext coroutineContext) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$take$1(receiveChannel, i, null), 6, null);
    }

    public static /* synthetic */ ReceiveChannel takeWhile$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.takeWhile(receiveChannel, coroutineContext, function2);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E> ReceiveChannel<E> takeWhile(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$takeWhile$1(receiveChannel, function2, null), 6, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009e A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:12:0x0049, B:20:0x0077, B:24:0x0096, B:26:0x009e, B:27:0x00b6), top: B:38:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b6 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #1 {all -> 0x0055, blocks: (B:12:0x0049, B:20:0x0077, B:24:0x0096, B:26:0x009e, B:27:0x00b6), top: B:38:0x0049 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0092 -> B:24:0x0096). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, K, V> Object associate(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, ? extends Pair<? extends K, ? extends V>> function1, @NotNull Continuation<? super Map<K, ? extends V>> continuation) {
        ChannelsKt__Channels_commonKt$associate$1 channelsKt__Channels_commonKt$associate$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel5;
        ReceiveChannel<? extends E> receiveChannel6;
        Function1<? super E, ? extends Pair<? extends K, ? extends V>> function12;
        Object obj;
        ChannelIterator<? extends E> channelIterator;
        LinkedHashMap linkedHashMap;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$associate$1) {
            channelsKt__Channels_commonKt$associate$1 = (ChannelsKt__Channels_commonKt$associate$1) continuation;
            int i2 = channelsKt__Channels_commonKt$associate$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$associate$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$associate$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$associate$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    th2 = null;
                    try {
                        receiveChannel4 = receiveChannel;
                        linkedHashMap = new LinkedHashMap();
                        obj = coroutine_suspended;
                        receiveChannel6 = receiveChannel4;
                        receiveChannel5 = receiveChannel6;
                        function12 = function1;
                        channelIterator = receiveChannel.iterator();
                        receiveChannel3 = receiveChannel5;
                        receiveChannel2 = receiveChannel3;
                        channelsKt__Channels_commonKt$associate$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$associate$1.L$1 = function12;
                        channelsKt__Channels_commonKt$associate$1.L$2 = receiveChannel6;
                        channelsKt__Channels_commonKt$associate$1.L$3 = linkedHashMap;
                        channelsKt__Channels_commonKt$associate$1.L$4 = receiveChannel5;
                        channelsKt__Channels_commonKt$associate$1.L$5 = receiveChannel2;
                        channelsKt__Channels_commonKt$associate$1.L$6 = th2;
                        channelsKt__Channels_commonKt$associate$1.L$7 = receiveChannel4;
                        channelsKt__Channels_commonKt$associate$1.L$8 = channelIterator;
                        channelsKt__Channels_commonKt$associate$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$associate$1);
                        if (hasNext != obj) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$associate$1.L$8;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$associate$1.L$7;
                    th2 = (Throwable) channelsKt__Channels_commonKt$associate$1.L$6;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$associate$1.L$5;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$associate$1.L$4;
                    Map map = (Map) channelsKt__Channels_commonKt$associate$1.L$3;
                    receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$associate$1.L$2;
                    Function1<? super E, ? extends Pair<? extends K, ? extends V>> function13 = (Function1) channelsKt__Channels_commonKt$associate$1.L$1;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$associate$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        Map map2 = map;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        if (!((Boolean) obj2).booleanValue()) {
                            Pair pair = (Pair) function13.invoke((Object) channelIterator3.next());
                            map2.put(pair.getFirst(), pair.getSecond());
                            function12 = function13;
                            linkedHashMap = map2;
                            channelIterator = channelIterator3;
                            channelsKt__Channels_commonKt$associate$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$associate$1.L$1 = function12;
                            channelsKt__Channels_commonKt$associate$1.L$2 = receiveChannel6;
                            channelsKt__Channels_commonKt$associate$1.L$3 = linkedHashMap;
                            channelsKt__Channels_commonKt$associate$1.L$4 = receiveChannel5;
                            channelsKt__Channels_commonKt$associate$1.L$5 = receiveChannel2;
                            channelsKt__Channels_commonKt$associate$1.L$6 = th2;
                            channelsKt__Channels_commonKt$associate$1.L$7 = receiveChannel4;
                            channelsKt__Channels_commonKt$associate$1.L$8 = channelIterator;
                            channelsKt__Channels_commonKt$associate$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$associate$1);
                            if (hasNext != obj) {
                                return obj;
                            }
                            function13 = function12;
                            obj2 = hasNext;
                            obj = obj;
                            map2 = linkedHashMap;
                            channelIterator3 = channelIterator;
                            if (!((Boolean) obj2).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                return map2;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(1);
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            InlineMarker.finallyEnd(1);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$associate$1 = new ChannelsKt__Channels_commonKt$associate$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$associate$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$associate$1.label;
        if (i != 0) {
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object associate$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Pair pair = (Pair) function1.invoke(it2.next());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return linkedHashMap;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009e A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:12:0x0049, B:20:0x0077, B:24:0x0096, B:26:0x009e, B:27:0x00ac), top: B:36:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #0 {all -> 0x0055, blocks: (B:12:0x0049, B:20:0x0077, B:24:0x0096, B:26:0x009e, B:27:0x00ac), top: B:36:0x0049 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0092 -> B:24:0x0096). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, K> Object associateBy(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, ? extends K> function1, @NotNull Continuation<? super Map<K, ? extends E>> continuation) {
        ChannelsKt__Channels_commonKt$associateBy$1 channelsKt__Channels_commonKt$associateBy$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel5;
        ReceiveChannel<? extends E> receiveChannel6;
        Function1<? super E, ? extends K> function12;
        Object obj;
        ChannelIterator<? extends E> channelIterator;
        LinkedHashMap linkedHashMap;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$associateBy$1) {
            channelsKt__Channels_commonKt$associateBy$1 = (ChannelsKt__Channels_commonKt$associateBy$1) continuation;
            int i2 = channelsKt__Channels_commonKt$associateBy$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$associateBy$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$associateBy$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$associateBy$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    th2 = null;
                    try {
                        receiveChannel4 = receiveChannel;
                        linkedHashMap = new LinkedHashMap();
                        obj = coroutine_suspended;
                        receiveChannel6 = receiveChannel4;
                        receiveChannel5 = receiveChannel6;
                        function12 = function1;
                        channelIterator = receiveChannel.iterator();
                        receiveChannel3 = receiveChannel5;
                        receiveChannel2 = receiveChannel3;
                        channelsKt__Channels_commonKt$associateBy$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$associateBy$1.L$1 = function12;
                        channelsKt__Channels_commonKt$associateBy$1.L$2 = receiveChannel6;
                        channelsKt__Channels_commonKt$associateBy$1.L$3 = linkedHashMap;
                        channelsKt__Channels_commonKt$associateBy$1.L$4 = receiveChannel5;
                        channelsKt__Channels_commonKt$associateBy$1.L$5 = receiveChannel2;
                        channelsKt__Channels_commonKt$associateBy$1.L$6 = th2;
                        channelsKt__Channels_commonKt$associateBy$1.L$7 = receiveChannel4;
                        channelsKt__Channels_commonKt$associateBy$1.L$8 = channelIterator;
                        channelsKt__Channels_commonKt$associateBy$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$associateBy$1);
                        if (hasNext != obj) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$associateBy$1.L$8;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$associateBy$1.L$7;
                    th2 = (Throwable) channelsKt__Channels_commonKt$associateBy$1.L$6;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$associateBy$1.L$5;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$associateBy$1.L$4;
                    Map map = (Map) channelsKt__Channels_commonKt$associateBy$1.L$3;
                    receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$associateBy$1.L$2;
                    Function1<? super E, ? extends K> function13 = (Function1) channelsKt__Channels_commonKt$associateBy$1.L$1;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$associateBy$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        Map map2 = map;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        if (!((Boolean) obj2).booleanValue()) {
                            Object obj3 = (Object) channelIterator3.next();
                            map2.put(function13.invoke(obj3), obj3);
                            function12 = function13;
                            linkedHashMap = map2;
                            channelIterator = channelIterator3;
                            channelsKt__Channels_commonKt$associateBy$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$associateBy$1.L$1 = function12;
                            channelsKt__Channels_commonKt$associateBy$1.L$2 = receiveChannel6;
                            channelsKt__Channels_commonKt$associateBy$1.L$3 = linkedHashMap;
                            channelsKt__Channels_commonKt$associateBy$1.L$4 = receiveChannel5;
                            channelsKt__Channels_commonKt$associateBy$1.L$5 = receiveChannel2;
                            channelsKt__Channels_commonKt$associateBy$1.L$6 = th2;
                            channelsKt__Channels_commonKt$associateBy$1.L$7 = receiveChannel4;
                            channelsKt__Channels_commonKt$associateBy$1.L$8 = channelIterator;
                            channelsKt__Channels_commonKt$associateBy$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$associateBy$1);
                            if (hasNext != obj) {
                                return obj;
                            }
                            function13 = function12;
                            obj2 = hasNext;
                            obj = obj;
                            map2 = linkedHashMap;
                            channelIterator3 = channelIterator;
                            if (!((Boolean) obj2).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                return map2;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(1);
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            InlineMarker.finallyEnd(1);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$associateBy$1 = new ChannelsKt__Channels_commonKt$associateBy$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$associateBy$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$associateBy$1.label;
        if (i != 0) {
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object associateBy$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    linkedHashMap.put(function1.invoke(next), next);
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return linkedHashMap;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b7 A[Catch: all -> 0x00d3, TryCatch #0 {all -> 0x00d3, blocks: (B:21:0x0092, B:24:0x00af, B:26:0x00b7, B:27:0x00c7), top: B:38:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c7 A[Catch: all -> 0x00d3, TRY_LEAVE, TryCatch #0 {all -> 0x00d3, blocks: (B:21:0x0092, B:24:0x00af, B:26:0x00b7, B:27:0x00c7), top: B:38:0x00af }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00ac -> B:38:0x00af). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, K, V> Object associateBy(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, ? extends K> function1, @NotNull Function1<? super E, ? extends V> function12, @NotNull Continuation<? super Map<K, ? extends V>> continuation) {
        ChannelsKt__Channels_commonKt$associateBy$2 channelsKt__Channels_commonKt$associateBy$2;
        Object coroutine_suspended;
        int i;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        Object obj;
        Object obj2;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        Map map;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        Function1<? super E, ? extends V> function13;
        ChannelIterator<? extends E> channelIterator;
        Function1<? super E, ? extends K> function14;
        ReceiveChannel<? extends E> receiveChannel6;
        LinkedHashMap linkedHashMap;
        ChannelIterator<? extends E> channelIterator2;
        if (continuation instanceof ChannelsKt__Channels_commonKt$associateBy$2) {
            channelsKt__Channels_commonKt$associateBy$2 = (ChannelsKt__Channels_commonKt$associateBy$2) continuation;
            int i2 = channelsKt__Channels_commonKt$associateBy$2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$associateBy$2.label = i2 - Integer.MIN_VALUE;
                Object obj3 = channelsKt__Channels_commonKt$associateBy$2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$associateBy$2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj3);
                    th2 = null;
                    try {
                        receiveChannel5 = receiveChannel;
                        receiveChannel4 = receiveChannel5;
                        receiveChannel2 = receiveChannel4;
                        receiveChannel3 = receiveChannel2;
                        linkedHashMap = new LinkedHashMap();
                        obj2 = coroutine_suspended;
                        channelIterator2 = receiveChannel.iterator();
                        receiveChannel6 = receiveChannel3;
                        function14 = function1;
                        function13 = function12;
                        channelsKt__Channels_commonKt$associateBy$2.L$0 = receiveChannel6;
                        channelsKt__Channels_commonKt$associateBy$2.L$1 = function14;
                        channelsKt__Channels_commonKt$associateBy$2.L$2 = function13;
                        channelsKt__Channels_commonKt$associateBy$2.L$3 = receiveChannel5;
                        channelsKt__Channels_commonKt$associateBy$2.L$4 = linkedHashMap;
                        channelsKt__Channels_commonKt$associateBy$2.L$5 = receiveChannel4;
                        channelsKt__Channels_commonKt$associateBy$2.L$6 = receiveChannel2;
                        channelsKt__Channels_commonKt$associateBy$2.L$7 = th2;
                        channelsKt__Channels_commonKt$associateBy$2.L$8 = receiveChannel3;
                        channelsKt__Channels_commonKt$associateBy$2.L$9 = channelIterator2;
                        channelsKt__Channels_commonKt$associateBy$2.label = 1;
                        obj = channelIterator2.hasNext(channelsKt__Channels_commonKt$associateBy$2);
                        channelIterator = channelIterator2;
                        map = linkedHashMap;
                        if (obj == obj2) {
                        }
                        if (((Boolean) obj).booleanValue()) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator3 = (ChannelIterator) channelsKt__Channels_commonKt$associateBy$2.L$9;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$associateBy$2.L$8;
                    th2 = (Throwable) channelsKt__Channels_commonKt$associateBy$2.L$7;
                    ReceiveChannel<? extends E> receiveChannel7 = (ReceiveChannel) channelsKt__Channels_commonKt$associateBy$2.L$6;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$associateBy$2.L$5;
                    Map map2 = (Map) channelsKt__Channels_commonKt$associateBy$2.L$4;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$associateBy$2.L$3;
                    function13 = (Function1) channelsKt__Channels_commonKt$associateBy$2.L$2;
                    function14 = (Function1) channelsKt__Channels_commonKt$associateBy$2.L$1;
                    receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$associateBy$2.L$0;
                    try {
                        ResultKt.throwOnFailure(obj3);
                        obj = obj3;
                        obj2 = coroutine_suspended;
                        receiveChannel2 = receiveChannel7;
                        channelIterator = channelIterator3;
                        map = map2;
                        try {
                            if (((Boolean) obj).booleanValue()) {
                                Object obj4 = (Object) channelIterator.next();
                                map.put(function14.invoke(obj4), function13.invoke(obj4));
                                channelIterator2 = channelIterator;
                                linkedHashMap = map;
                                channelsKt__Channels_commonKt$associateBy$2.L$0 = receiveChannel6;
                                channelsKt__Channels_commonKt$associateBy$2.L$1 = function14;
                                channelsKt__Channels_commonKt$associateBy$2.L$2 = function13;
                                channelsKt__Channels_commonKt$associateBy$2.L$3 = receiveChannel5;
                                channelsKt__Channels_commonKt$associateBy$2.L$4 = linkedHashMap;
                                channelsKt__Channels_commonKt$associateBy$2.L$5 = receiveChannel4;
                                channelsKt__Channels_commonKt$associateBy$2.L$6 = receiveChannel2;
                                channelsKt__Channels_commonKt$associateBy$2.L$7 = th2;
                                channelsKt__Channels_commonKt$associateBy$2.L$8 = receiveChannel3;
                                channelsKt__Channels_commonKt$associateBy$2.L$9 = channelIterator2;
                                channelsKt__Channels_commonKt$associateBy$2.label = 1;
                                obj = channelIterator2.hasNext(channelsKt__Channels_commonKt$associateBy$2);
                                channelIterator = channelIterator2;
                                map = linkedHashMap;
                                if (obj == obj2) {
                                    return obj2;
                                }
                                if (((Boolean) obj).booleanValue()) {
                                    Unit unit = Unit.INSTANCE;
                                    return map;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                throw th;
                            } finally {
                                InlineMarker.finallyStart(1);
                                ChannelsKt.cancelConsumed(receiveChannel2, th);
                                InlineMarker.finallyEnd(1);
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        receiveChannel2 = receiveChannel7;
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$associateBy$2 = new ChannelsKt__Channels_commonKt$associateBy$2(continuation);
        Object obj32 = channelsKt__Channels_commonKt$associateBy$2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$associateBy$2.label;
        if (i != 0) {
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object associateBy$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Function1 function12, @NotNull Continuation continuation) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    linkedHashMap.put(function1.invoke(next), function12.invoke(next));
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return linkedHashMap;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:12:0x0045, B:20:0x006c, B:24:0x008a, B:26:0x0092, B:27:0x00a1), top: B:36:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a1 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:12:0x0045, B:20:0x006c, B:24:0x008a, B:26:0x0092, B:27:0x00a1), top: B:36:0x0045 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0085 -> B:24:0x008a). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, K, M extends Map<? super K, ? super E>> Object associateByTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull M m, @NotNull Function1<? super E, ? extends K> function1, @NotNull Continuation<? super M> continuation) {
        ChannelsKt__Channels_commonKt$associateByTo$1 channelsKt__Channels_commonKt$associateByTo$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Function1<? super E, ? extends K> function12;
        ReceiveChannel<? extends E> receiveChannel5;
        Object obj;
        M m2;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$associateByTo$1) {
            channelsKt__Channels_commonKt$associateByTo$1 = (ChannelsKt__Channels_commonKt$associateByTo$1) continuation;
            int i2 = channelsKt__Channels_commonKt$associateByTo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$associateByTo$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$associateByTo$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$associateByTo$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    th2 = null;
                    try {
                        receiveChannel5 = receiveChannel;
                        obj = coroutine_suspended;
                        receiveChannel4 = receiveChannel5;
                        function12 = function1;
                        channelIterator = receiveChannel.iterator();
                        receiveChannel2 = receiveChannel4;
                        m2 = m;
                        receiveChannel3 = receiveChannel2;
                        channelsKt__Channels_commonKt$associateByTo$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$associateByTo$1.L$1 = m2;
                        channelsKt__Channels_commonKt$associateByTo$1.L$2 = function12;
                        channelsKt__Channels_commonKt$associateByTo$1.L$3 = receiveChannel4;
                        channelsKt__Channels_commonKt$associateByTo$1.L$4 = receiveChannel2;
                        channelsKt__Channels_commonKt$associateByTo$1.L$5 = th2;
                        channelsKt__Channels_commonKt$associateByTo$1.L$6 = receiveChannel5;
                        channelsKt__Channels_commonKt$associateByTo$1.L$7 = channelIterator;
                        channelsKt__Channels_commonKt$associateByTo$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$associateByTo$1);
                        if (hasNext != obj) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$associateByTo$1.L$7;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$associateByTo$1.L$6;
                    th2 = (Throwable) channelsKt__Channels_commonKt$associateByTo$1.L$5;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$associateByTo$1.L$4;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$associateByTo$1.L$3;
                    Function1<? super E, ? extends K> function13 = (Function1) channelsKt__Channels_commonKt$associateByTo$1.L$2;
                    Map map = (Map) channelsKt__Channels_commonKt$associateByTo$1.L$1;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$associateByTo$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        Map map2 = map;
                        if (!((Boolean) obj2).booleanValue()) {
                            Object obj3 = (Object) channelIterator3.next();
                            map2.put(function13.invoke(obj3), obj3);
                            function12 = function13;
                            channelIterator = channelIterator3;
                            m2 = map2;
                            channelsKt__Channels_commonKt$associateByTo$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$associateByTo$1.L$1 = m2;
                            channelsKt__Channels_commonKt$associateByTo$1.L$2 = function12;
                            channelsKt__Channels_commonKt$associateByTo$1.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$associateByTo$1.L$4 = receiveChannel2;
                            channelsKt__Channels_commonKt$associateByTo$1.L$5 = th2;
                            channelsKt__Channels_commonKt$associateByTo$1.L$6 = receiveChannel5;
                            channelsKt__Channels_commonKt$associateByTo$1.L$7 = channelIterator;
                            channelsKt__Channels_commonKt$associateByTo$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$associateByTo$1);
                            if (hasNext != obj) {
                                return obj;
                            }
                            function13 = function12;
                            obj2 = hasNext;
                            obj = obj;
                            receiveChannel5 = receiveChannel5;
                            channelIterator3 = channelIterator;
                            map2 = m2;
                            if (!((Boolean) obj2).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                return map2;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(1);
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            InlineMarker.finallyEnd(1);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$associateByTo$1 = new ChannelsKt__Channels_commonKt$associateByTo$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$associateByTo$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$associateByTo$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009b A[Catch: all -> 0x00b9, TryCatch #1 {all -> 0x00b9, blocks: (B:21:0x0074, B:25:0x0093, B:27:0x009b, B:28:0x00ad), top: B:40:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ad A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #1 {all -> 0x00b9, blocks: (B:21:0x0074, B:25:0x0093, B:27:0x009b, B:28:0x00ad), top: B:40:0x0093 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008f -> B:40:0x0093). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, K, V, M extends Map<? super K, ? super V>> Object associateByTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull M m, @NotNull Function1<? super E, ? extends K> function1, @NotNull Function1<? super E, ? extends V> function12, @NotNull Continuation<? super M> continuation) {
        ChannelsKt__Channels_commonKt$associateByTo$3 channelsKt__Channels_commonKt$associateByTo$3;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        Function1<? super E, ? extends K> function13;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Function1<? super E, ? extends V> function14;
        ReceiveChannel<? extends E> receiveChannel5;
        M m2;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$associateByTo$3) {
                channelsKt__Channels_commonKt$associateByTo$3 = (ChannelsKt__Channels_commonKt$associateByTo$3) continuation;
                int i2 = channelsKt__Channels_commonKt$associateByTo$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$associateByTo$3.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$associateByTo$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$associateByTo$3.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        th2 = null;
                        try {
                            receiveChannel3 = receiveChannel;
                            obj = coroutine_suspended;
                            receiveChannel4 = receiveChannel3;
                            function14 = function12;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel2 = receiveChannel4;
                            function13 = function1;
                            m2 = m;
                            receiveChannel5 = receiveChannel2;
                            channelsKt__Channels_commonKt$associateByTo$3.L$0 = receiveChannel5;
                            channelsKt__Channels_commonKt$associateByTo$3.L$1 = m2;
                            channelsKt__Channels_commonKt$associateByTo$3.L$2 = function13;
                            channelsKt__Channels_commonKt$associateByTo$3.L$3 = function14;
                            channelsKt__Channels_commonKt$associateByTo$3.L$4 = receiveChannel4;
                            channelsKt__Channels_commonKt$associateByTo$3.L$5 = receiveChannel2;
                            channelsKt__Channels_commonKt$associateByTo$3.L$6 = th2;
                            channelsKt__Channels_commonKt$associateByTo$3.L$7 = receiveChannel3;
                            channelsKt__Channels_commonKt$associateByTo$3.L$8 = channelIterator;
                            channelsKt__Channels_commonKt$associateByTo$3.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$associateByTo$3);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$associateByTo$3.L$8;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$associateByTo$3.L$7;
                        th2 = (Throwable) channelsKt__Channels_commonKt$associateByTo$3.L$6;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$associateByTo$3.L$5;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$associateByTo$3.L$4;
                        Function1<? super E, ? extends V> function15 = (Function1) channelsKt__Channels_commonKt$associateByTo$3.L$3;
                        function13 = (Function1) channelsKt__Channels_commonKt$associateByTo$3.L$2;
                        Map map = (Map) channelsKt__Channels_commonKt$associateByTo$3.L$1;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$associateByTo$3.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel2 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            Map map2 = map;
                            try {
                                if (!((Boolean) obj2).booleanValue()) {
                                    Object obj3 = (Object) channelIterator3.next();
                                    map2.put(function13.invoke(obj3), function15.invoke(obj3));
                                    function14 = function15;
                                    channelIterator = channelIterator3;
                                    m2 = map2;
                                    channelsKt__Channels_commonKt$associateByTo$3.L$0 = receiveChannel5;
                                    channelsKt__Channels_commonKt$associateByTo$3.L$1 = m2;
                                    channelsKt__Channels_commonKt$associateByTo$3.L$2 = function13;
                                    channelsKt__Channels_commonKt$associateByTo$3.L$3 = function14;
                                    channelsKt__Channels_commonKt$associateByTo$3.L$4 = receiveChannel4;
                                    channelsKt__Channels_commonKt$associateByTo$3.L$5 = receiveChannel2;
                                    channelsKt__Channels_commonKt$associateByTo$3.L$6 = th2;
                                    channelsKt__Channels_commonKt$associateByTo$3.L$7 = receiveChannel3;
                                    channelsKt__Channels_commonKt$associateByTo$3.L$8 = channelIterator;
                                    channelsKt__Channels_commonKt$associateByTo$3.label = 1;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$associateByTo$3);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    receiveChannel5 = receiveChannel5;
                                    function15 = function14;
                                    obj2 = hasNext;
                                    channelIterator3 = channelIterator;
                                    map2 = m2;
                                    if (!((Boolean) obj2).booleanValue()) {
                                        Unit unit = Unit.INSTANCE;
                                        return map2;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            receiveChannel2 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } finally {
            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(receiveChannel2, th);
            InlineMarker.finallyEnd(1);
        }
        channelsKt__Channels_commonKt$associateByTo$3 = new ChannelsKt__Channels_commonKt$associateByTo$3(continuation);
        Object obj22 = channelsKt__Channels_commonKt$associateByTo$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$associateByTo$3.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:12:0x0045, B:20:0x006c, B:24:0x008a, B:26:0x0092, B:27:0x00ab), top: B:36:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ab A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:12:0x0045, B:20:0x006c, B:24:0x008a, B:26:0x0092, B:27:0x00ab), top: B:36:0x0045 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0085 -> B:24:0x008a). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, K, V, M extends Map<? super K, ? super V>> Object associateTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull M m, @NotNull Function1<? super E, ? extends Pair<? extends K, ? extends V>> function1, @NotNull Continuation<? super M> continuation) {
        ChannelsKt__Channels_commonKt$associateTo$1 channelsKt__Channels_commonKt$associateTo$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Function1<? super E, ? extends Pair<? extends K, ? extends V>> function12;
        ReceiveChannel<? extends E> receiveChannel5;
        Object obj;
        M m2;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$associateTo$1) {
            channelsKt__Channels_commonKt$associateTo$1 = (ChannelsKt__Channels_commonKt$associateTo$1) continuation;
            int i2 = channelsKt__Channels_commonKt$associateTo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$associateTo$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$associateTo$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$associateTo$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    th2 = null;
                    try {
                        receiveChannel5 = receiveChannel;
                        obj = coroutine_suspended;
                        receiveChannel4 = receiveChannel5;
                        function12 = function1;
                        channelIterator = receiveChannel.iterator();
                        receiveChannel2 = receiveChannel4;
                        m2 = m;
                        receiveChannel3 = receiveChannel2;
                        channelsKt__Channels_commonKt$associateTo$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$associateTo$1.L$1 = m2;
                        channelsKt__Channels_commonKt$associateTo$1.L$2 = function12;
                        channelsKt__Channels_commonKt$associateTo$1.L$3 = receiveChannel4;
                        channelsKt__Channels_commonKt$associateTo$1.L$4 = receiveChannel2;
                        channelsKt__Channels_commonKt$associateTo$1.L$5 = th2;
                        channelsKt__Channels_commonKt$associateTo$1.L$6 = receiveChannel5;
                        channelsKt__Channels_commonKt$associateTo$1.L$7 = channelIterator;
                        channelsKt__Channels_commonKt$associateTo$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$associateTo$1);
                        if (hasNext != obj) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$associateTo$1.L$7;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$associateTo$1.L$6;
                    th2 = (Throwable) channelsKt__Channels_commonKt$associateTo$1.L$5;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$associateTo$1.L$4;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$associateTo$1.L$3;
                    Function1<? super E, ? extends Pair<? extends K, ? extends V>> function13 = (Function1) channelsKt__Channels_commonKt$associateTo$1.L$2;
                    Map map = (Map) channelsKt__Channels_commonKt$associateTo$1.L$1;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$associateTo$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        Map map2 = map;
                        if (!((Boolean) obj2).booleanValue()) {
                            Pair pair = (Pair) function13.invoke((Object) channelIterator3.next());
                            map2.put(pair.getFirst(), pair.getSecond());
                            function12 = function13;
                            channelIterator = channelIterator3;
                            m2 = map2;
                            channelsKt__Channels_commonKt$associateTo$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$associateTo$1.L$1 = m2;
                            channelsKt__Channels_commonKt$associateTo$1.L$2 = function12;
                            channelsKt__Channels_commonKt$associateTo$1.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$associateTo$1.L$4 = receiveChannel2;
                            channelsKt__Channels_commonKt$associateTo$1.L$5 = th2;
                            channelsKt__Channels_commonKt$associateTo$1.L$6 = receiveChannel5;
                            channelsKt__Channels_commonKt$associateTo$1.L$7 = channelIterator;
                            channelsKt__Channels_commonKt$associateTo$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$associateTo$1);
                            if (hasNext != obj) {
                                return obj;
                            }
                            function13 = function12;
                            obj2 = hasNext;
                            obj = obj;
                            receiveChannel5 = receiveChannel5;
                            channelIterator3 = channelIterator;
                            map2 = m2;
                            if (!((Boolean) obj2).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                return map2;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(1);
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            InlineMarker.finallyEnd(1);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$associateTo$1 = new ChannelsKt__Channels_commonKt$associateTo$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$associateTo$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$associateTo$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9 A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:13:0x0048, B:18:0x0073, B:26:0x00a1, B:28:0x00a9, B:31:0x00c8), top: B:42:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c8 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #1 {all -> 0x0077, blocks: (B:13:0x0048, B:18:0x0073, B:26:0x00a1, B:28:0x00a9, B:31:0x00c8), top: B:42:0x0022 }] */
    /* JADX WARN: Type inference failed for: r7v7, types: [kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00c5 -> B:14:0x004b). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends SendChannel<? super E>> Object toChannel(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$toChannel$1 channelsKt__Channels_commonKt$toChannel$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ChannelIterator channelIterator;
        ReceiveChannel<? extends E> receiveChannel3;
        SendChannel sendChannel;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th2;
        C c2;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$toChannel$1) {
                channelsKt__Channels_commonKt$toChannel$1 = (ChannelsKt__Channels_commonKt$toChannel$1) continuation;
                int i2 = channelsKt__Channels_commonKt$toChannel$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$toChannel$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = channelsKt__Channels_commonKt$toChannel$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$toChannel$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        th2 = null;
                        try {
                            channelIterator = receiveChannel.iterator();
                            receiveChannel4 = receiveChannel;
                            receiveChannel3 = receiveChannel4;
                            c2 = c;
                            receiveChannel2 = receiveChannel3;
                            channelsKt__Channels_commonKt$toChannel$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$toChannel$1.L$1 = c2;
                            channelsKt__Channels_commonKt$toChannel$1.L$2 = receiveChannel4;
                            channelsKt__Channels_commonKt$toChannel$1.L$3 = receiveChannel;
                            channelsKt__Channels_commonKt$toChannel$1.L$4 = th2;
                            channelsKt__Channels_commonKt$toChannel$1.L$5 = receiveChannel2;
                            channelsKt__Channels_commonKt$toChannel$1.L$6 = channelIterator;
                            channelsKt__Channels_commonKt$toChannel$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$toChannel$1);
                            if (hasNext == coroutine_suspended) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                throw th;
                            } finally {
                                ChannelsKt.cancelConsumed(receiveChannel, th);
                            }
                        }
                    } else if (i == 1) {
                        ChannelIterator channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$toChannel$1.L$6;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$toChannel$1.L$5;
                        th2 = (Throwable) channelsKt__Channels_commonKt$toChannel$1.L$4;
                        receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$toChannel$1.L$3;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$toChannel$1.L$2;
                        SendChannel sendChannel2 = (SendChannel) channelsKt__Channels_commonKt$toChannel$1.L$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$toChannel$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        sendChannel = sendChannel2;
                        channelIterator = channelIterator2;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    } else if (i == 2) {
                        Object obj2 = channelsKt__Channels_commonKt$toChannel$1.L$8;
                        Object obj3 = channelsKt__Channels_commonKt$toChannel$1.L$7;
                        channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$toChannel$1.L$6;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$toChannel$1.L$5;
                        th2 = (Throwable) channelsKt__Channels_commonKt$toChannel$1.L$4;
                        receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$toChannel$1.L$3;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$toChannel$1.L$2;
                        ?? r7 = (SendChannel) channelsKt__Channels_commonKt$toChannel$1.L$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$toChannel$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        C c3 = r7;
                        c2 = c3;
                        channelsKt__Channels_commonKt$toChannel$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$toChannel$1.L$1 = c2;
                        channelsKt__Channels_commonKt$toChannel$1.L$2 = receiveChannel4;
                        channelsKt__Channels_commonKt$toChannel$1.L$3 = receiveChannel;
                        channelsKt__Channels_commonKt$toChannel$1.L$4 = th2;
                        channelsKt__Channels_commonKt$toChannel$1.L$5 = receiveChannel2;
                        channelsKt__Channels_commonKt$toChannel$1.L$6 = channelIterator;
                        channelsKt__Channels_commonKt$toChannel$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$toChannel$1);
                        if (hasNext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel = receiveChannel;
                        channelIterator = channelIterator;
                        th2 = th2;
                        obj = hasNext;
                        sendChannel = c2;
                        if (!((Boolean) obj).booleanValue()) {
                            Object next = channelIterator.next();
                            channelsKt__Channels_commonKt$toChannel$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$toChannel$1.L$1 = sendChannel;
                            channelsKt__Channels_commonKt$toChannel$1.L$2 = receiveChannel4;
                            channelsKt__Channels_commonKt$toChannel$1.L$3 = receiveChannel;
                            channelsKt__Channels_commonKt$toChannel$1.L$4 = th2;
                            channelsKt__Channels_commonKt$toChannel$1.L$5 = receiveChannel2;
                            channelsKt__Channels_commonKt$toChannel$1.L$6 = channelIterator;
                            channelsKt__Channels_commonKt$toChannel$1.L$7 = next;
                            channelsKt__Channels_commonKt$toChannel$1.L$8 = next;
                            channelsKt__Channels_commonKt$toChannel$1.label = 2;
                            Object send = sendChannel.send(next, channelsKt__Channels_commonKt$toChannel$1);
                            c3 = sendChannel;
                            if (send == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            c2 = c3;
                            channelsKt__Channels_commonKt$toChannel$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$toChannel$1.L$1 = c2;
                            channelsKt__Channels_commonKt$toChannel$1.L$2 = receiveChannel4;
                            channelsKt__Channels_commonKt$toChannel$1.L$3 = receiveChannel;
                            channelsKt__Channels_commonKt$toChannel$1.L$4 = th2;
                            channelsKt__Channels_commonKt$toChannel$1.L$5 = receiveChannel2;
                            channelsKt__Channels_commonKt$toChannel$1.L$6 = channelIterator;
                            channelsKt__Channels_commonKt$toChannel$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$toChannel$1);
                            if (hasNext == coroutine_suspended) {
                            }
                        } else {
                            Unit unit = Unit.INSTANCE;
                            return sendChannel;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            if (i != 0) {
            }
        } catch (Throwable th4) {
            th = th4;
        }
        channelsKt__Channels_commonKt$toChannel$1 = new ChannelsKt__Channels_commonKt$toChannel$1(continuation);
        Object obj4 = channelsKt__Channels_commonKt$toChannel$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$toChannel$1.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b A[Catch: all -> 0x009b, TryCatch #1 {all -> 0x009b, blocks: (B:21:0x0068, B:25:0x0083, B:27:0x008b, B:28:0x0095), top: B:40:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095 A[Catch: all -> 0x009b, TRY_LEAVE, TryCatch #1 {all -> 0x009b, blocks: (B:21:0x0068, B:25:0x0083, B:27:0x008b, B:28:0x0095), top: B:40:0x0083 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007f -> B:40:0x0083). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends Collection<? super E>> Object toCollection(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$toCollection$1 channelsKt__Channels_commonKt$toCollection$1;
        Object coroutine_suspended;
        int i;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        C c2;
        Object obj;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$toCollection$1) {
                channelsKt__Channels_commonKt$toCollection$1 = (ChannelsKt__Channels_commonKt$toCollection$1) continuation;
                int i2 = channelsKt__Channels_commonKt$toCollection$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$toCollection$1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$toCollection$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$toCollection$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        th = null;
                        try {
                            receiveChannel3 = receiveChannel;
                            obj = coroutine_suspended;
                            receiveChannel5 = receiveChannel3;
                            c2 = c;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel2 = receiveChannel5;
                            receiveChannel4 = receiveChannel2;
                            channelsKt__Channels_commonKt$toCollection$1.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$toCollection$1.L$1 = c2;
                            channelsKt__Channels_commonKt$toCollection$1.L$2 = receiveChannel5;
                            channelsKt__Channels_commonKt$toCollection$1.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$toCollection$1.L$4 = th;
                            channelsKt__Channels_commonKt$toCollection$1.L$5 = receiveChannel3;
                            channelsKt__Channels_commonKt$toCollection$1.L$6 = channelIterator;
                            channelsKt__Channels_commonKt$toCollection$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$toCollection$1);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            receiveChannel4 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$toCollection$1.L$6;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$toCollection$1.L$5;
                        th = (Throwable) channelsKt__Channels_commonKt$toCollection$1.L$4;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$toCollection$1.L$3;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$toCollection$1.L$2;
                        Collection collection = (Collection) channelsKt__Channels_commonKt$toCollection$1.L$1;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$toCollection$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel4 = receiveChannel6;
                            Collection collection2 = collection;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            try {
                                if (!((Boolean) obj2).booleanValue()) {
                                    collection2.add(channelIterator3.next());
                                    c2 = collection2;
                                    channelIterator = channelIterator3;
                                    channelsKt__Channels_commonKt$toCollection$1.L$0 = receiveChannel2;
                                    channelsKt__Channels_commonKt$toCollection$1.L$1 = c2;
                                    channelsKt__Channels_commonKt$toCollection$1.L$2 = receiveChannel5;
                                    channelsKt__Channels_commonKt$toCollection$1.L$3 = receiveChannel4;
                                    channelsKt__Channels_commonKt$toCollection$1.L$4 = th;
                                    channelsKt__Channels_commonKt$toCollection$1.L$5 = receiveChannel3;
                                    channelsKt__Channels_commonKt$toCollection$1.L$6 = channelIterator;
                                    channelsKt__Channels_commonKt$toCollection$1.label = 1;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$toCollection$1);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    collection2 = c2;
                                    obj2 = hasNext;
                                    obj = obj;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj2).booleanValue()) {
                                        Unit unit = Unit.INSTANCE;
                                        return collection2;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            receiveChannel4 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } finally {
            ChannelsKt.cancelConsumed(receiveChannel4, th);
        }
        channelsKt__Channels_commonKt$toCollection$1 = new ChannelsKt__Channels_commonKt$toCollection$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$toCollection$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$toCollection$1.label;
        if (i != 0) {
        }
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

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c A[Catch: all -> 0x00a6, TryCatch #0 {all -> 0x00a6, blocks: (B:21:0x0069, B:25:0x0084, B:27:0x008c, B:28:0x00a0), top: B:38:0x0084 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0 A[Catch: all -> 0x00a6, TRY_LEAVE, TryCatch #0 {all -> 0x00a6, blocks: (B:21:0x0069, B:25:0x0084, B:27:0x008c, B:28:0x00a0), top: B:38:0x0084 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0080 -> B:38:0x0084). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <K, V, M extends Map<? super K, ? super V>> Object toMap(@NotNull ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel, @NotNull M m, @NotNull Continuation<? super M> continuation) {
        ChannelsKt__Channels_commonKt$toMap$2 channelsKt__Channels_commonKt$toMap$2;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel2;
        ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel3;
        ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel4;
        Throwable th2;
        ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel5;
        M m2;
        Object obj;
        ChannelIterator<? extends Pair<? extends K, ? extends V>> channelIterator;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$toMap$2) {
                channelsKt__Channels_commonKt$toMap$2 = (ChannelsKt__Channels_commonKt$toMap$2) continuation;
                int i2 = channelsKt__Channels_commonKt$toMap$2.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$toMap$2.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$toMap$2.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$toMap$2.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        th2 = null;
                        try {
                            receiveChannel4 = receiveChannel;
                            obj = coroutine_suspended;
                            receiveChannel5 = receiveChannel4;
                            m2 = m;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel3 = receiveChannel5;
                            receiveChannel2 = receiveChannel3;
                            channelsKt__Channels_commonKt$toMap$2.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$toMap$2.L$1 = m2;
                            channelsKt__Channels_commonKt$toMap$2.L$2 = receiveChannel5;
                            channelsKt__Channels_commonKt$toMap$2.L$3 = receiveChannel2;
                            channelsKt__Channels_commonKt$toMap$2.L$4 = th2;
                            channelsKt__Channels_commonKt$toMap$2.L$5 = receiveChannel4;
                            channelsKt__Channels_commonKt$toMap$2.L$6 = channelIterator;
                            channelsKt__Channels_commonKt$toMap$2.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$toMap$2);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends Pair<? extends K, ? extends V>> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$toMap$2.L$6;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$toMap$2.L$5;
                        th2 = (Throwable) channelsKt__Channels_commonKt$toMap$2.L$4;
                        ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$toMap$2.L$3;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$toMap$2.L$2;
                        Map map = (Map) channelsKt__Channels_commonKt$toMap$2.L$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$toMap$2.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel2 = receiveChannel6;
                            Map map2 = map;
                            ChannelIterator<? extends Pair<? extends K, ? extends V>> channelIterator3 = channelIterator2;
                            try {
                                if (!((Boolean) obj2).booleanValue()) {
                                    Pair pair = (Pair) channelIterator3.next();
                                    map2.put(pair.getFirst(), pair.getSecond());
                                    m2 = map2;
                                    channelIterator = channelIterator3;
                                    channelsKt__Channels_commonKt$toMap$2.L$0 = receiveChannel3;
                                    channelsKt__Channels_commonKt$toMap$2.L$1 = m2;
                                    channelsKt__Channels_commonKt$toMap$2.L$2 = receiveChannel5;
                                    channelsKt__Channels_commonKt$toMap$2.L$3 = receiveChannel2;
                                    channelsKt__Channels_commonKt$toMap$2.L$4 = th2;
                                    channelsKt__Channels_commonKt$toMap$2.L$5 = receiveChannel4;
                                    channelsKt__Channels_commonKt$toMap$2.L$6 = channelIterator;
                                    channelsKt__Channels_commonKt$toMap$2.label = 1;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$toMap$2);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    map2 = m2;
                                    obj2 = hasNext;
                                    obj = obj;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj2).booleanValue()) {
                                        Unit unit = Unit.INSTANCE;
                                        return map2;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            receiveChannel2 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } finally {
            ChannelsKt.cancelConsumed(receiveChannel2, th);
        }
        channelsKt__Channels_commonKt$toMap$2 = new ChannelsKt__Channels_commonKt$toMap$2(continuation);
        Object obj22 = channelsKt__Channels_commonKt$toMap$2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$toMap$2.label;
        if (i != 0) {
        }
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

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E, R> ReceiveChannel<R> flatMap(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super ReceiveChannel<? extends R>>, ? extends Object> function2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$flatMap$1(receiveChannel, function2, null), 6, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a6 A[Catch: all -> 0x005c, TryCatch #1 {all -> 0x005c, blocks: (B:12:0x004b, B:20:0x0080, B:24:0x009e, B:26:0x00a6, B:28:0x00b4, B:29:0x00bc, B:30:0x00c3), top: B:42:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3 A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #1 {all -> 0x005c, blocks: (B:12:0x004b, B:20:0x0080, B:24:0x009e, B:26:0x00a6, B:28:0x00b4, B:29:0x00bc, B:30:0x00c3), top: B:42:0x004b }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x009b -> B:24:0x009e). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, K> Object groupBy(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, ? extends K> function1, @NotNull Continuation<? super Map<K, ? extends List<? extends E>>> continuation) {
        ChannelsKt__Channels_commonKt$groupBy$1 channelsKt__Channels_commonKt$groupBy$1;
        Object coroutine_suspended;
        int i;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        Function1<? super E, ? extends K> function12;
        ReceiveChannel<? extends E> receiveChannel6;
        LinkedHashMap linkedHashMap;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$groupBy$1) {
            channelsKt__Channels_commonKt$groupBy$1 = (ChannelsKt__Channels_commonKt$groupBy$1) continuation;
            int i2 = channelsKt__Channels_commonKt$groupBy$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$groupBy$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$groupBy$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$groupBy$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    th2 = null;
                    try {
                        receiveChannel4 = receiveChannel;
                        receiveChannel2 = receiveChannel4;
                        receiveChannel3 = receiveChannel2;
                        linkedHashMap = new LinkedHashMap();
                        obj = coroutine_suspended;
                        channelIterator = receiveChannel.iterator();
                        receiveChannel6 = receiveChannel3;
                        receiveChannel5 = receiveChannel6;
                        function12 = function1;
                        channelsKt__Channels_commonKt$groupBy$1.L$0 = receiveChannel6;
                        channelsKt__Channels_commonKt$groupBy$1.L$1 = function12;
                        channelsKt__Channels_commonKt$groupBy$1.L$2 = receiveChannel5;
                        channelsKt__Channels_commonKt$groupBy$1.L$3 = linkedHashMap;
                        channelsKt__Channels_commonKt$groupBy$1.L$4 = receiveChannel4;
                        channelsKt__Channels_commonKt$groupBy$1.L$5 = receiveChannel2;
                        channelsKt__Channels_commonKt$groupBy$1.L$6 = th2;
                        channelsKt__Channels_commonKt$groupBy$1.L$7 = receiveChannel3;
                        channelsKt__Channels_commonKt$groupBy$1.L$8 = channelIterator;
                        channelsKt__Channels_commonKt$groupBy$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$groupBy$1);
                        if (hasNext != obj) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$groupBy$1.L$8;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$groupBy$1.L$7;
                    th2 = (Throwable) channelsKt__Channels_commonKt$groupBy$1.L$6;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$groupBy$1.L$5;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$groupBy$1.L$4;
                    Map map = (Map) channelsKt__Channels_commonKt$groupBy$1.L$3;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$groupBy$1.L$2;
                    function12 = (Function1) channelsKt__Channels_commonKt$groupBy$1.L$1;
                    receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$groupBy$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        Map map2 = map;
                        if (!((Boolean) obj2).booleanValue()) {
                            Unit unit = Unit.INSTANCE;
                            return map2;
                        }
                        Object obj3 = (Object) channelIterator3.next();
                        Object invoke = function12.invoke(obj3);
                        Object obj4 = map2.get(invoke);
                        if (obj4 == null) {
                            obj4 = new ArrayList();
                            map2.put(invoke, obj4);
                        }
                        ((List) obj4).add(obj3);
                        channelIterator = channelIterator3;
                        linkedHashMap = map2;
                        channelsKt__Channels_commonKt$groupBy$1.L$0 = receiveChannel6;
                        channelsKt__Channels_commonKt$groupBy$1.L$1 = function12;
                        channelsKt__Channels_commonKt$groupBy$1.L$2 = receiveChannel5;
                        channelsKt__Channels_commonKt$groupBy$1.L$3 = linkedHashMap;
                        channelsKt__Channels_commonKt$groupBy$1.L$4 = receiveChannel4;
                        channelsKt__Channels_commonKt$groupBy$1.L$5 = receiveChannel2;
                        channelsKt__Channels_commonKt$groupBy$1.L$6 = th2;
                        channelsKt__Channels_commonKt$groupBy$1.L$7 = receiveChannel3;
                        channelsKt__Channels_commonKt$groupBy$1.L$8 = channelIterator;
                        channelsKt__Channels_commonKt$groupBy$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$groupBy$1);
                        if (hasNext != obj) {
                            return obj;
                        }
                        receiveChannel6 = receiveChannel6;
                        obj2 = hasNext;
                        channelIterator3 = channelIterator;
                        map2 = linkedHashMap;
                        if (!((Boolean) obj2).booleanValue()) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(1);
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            InlineMarker.finallyEnd(1);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$groupBy$1 = new ChannelsKt__Channels_commonKt$groupBy$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$groupBy$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$groupBy$1.label;
        if (i != 0) {
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object groupBy$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    Object invoke = function1.invoke(next);
                    Object obj = linkedHashMap.get(invoke);
                    if (obj == null) {
                        obj = new ArrayList();
                        linkedHashMap.put(invoke, obj);
                    }
                    ((List) obj).add(next);
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return linkedHashMap;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b9 A[Catch: all -> 0x00e5, TryCatch #0 {all -> 0x00e5, blocks: (B:21:0x0094, B:24:0x00b1, B:26:0x00b9, B:28:0x00c7, B:29:0x00cf, B:30:0x00d9), top: B:41:0x00b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d9 A[Catch: all -> 0x00e5, TRY_LEAVE, TryCatch #0 {all -> 0x00e5, blocks: (B:21:0x0094, B:24:0x00b1, B:26:0x00b9, B:28:0x00c7, B:29:0x00cf, B:30:0x00d9), top: B:41:0x00b1 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00ae -> B:41:0x00b1). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, K, V> Object groupBy(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, ? extends K> function1, @NotNull Function1<? super E, ? extends V> function12, @NotNull Continuation<? super Map<K, ? extends List<? extends V>>> continuation) {
        ChannelsKt__Channels_commonKt$groupBy$2 channelsKt__Channels_commonKt$groupBy$2;
        Object coroutine_suspended;
        int i;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        Object obj;
        Object obj2;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        Map map;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        Function1<? super E, ? extends V> function13;
        ChannelIterator<? extends E> channelIterator;
        Function1<? super E, ? extends K> function14;
        ReceiveChannel<? extends E> receiveChannel6;
        LinkedHashMap linkedHashMap;
        ChannelIterator<? extends E> channelIterator2;
        if (continuation instanceof ChannelsKt__Channels_commonKt$groupBy$2) {
            channelsKt__Channels_commonKt$groupBy$2 = (ChannelsKt__Channels_commonKt$groupBy$2) continuation;
            int i2 = channelsKt__Channels_commonKt$groupBy$2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$groupBy$2.label = i2 - Integer.MIN_VALUE;
                Object obj3 = channelsKt__Channels_commonKt$groupBy$2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$groupBy$2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj3);
                    th2 = null;
                    try {
                        receiveChannel5 = receiveChannel;
                        receiveChannel4 = receiveChannel5;
                        receiveChannel2 = receiveChannel4;
                        receiveChannel3 = receiveChannel2;
                        linkedHashMap = new LinkedHashMap();
                        obj2 = coroutine_suspended;
                        channelIterator2 = receiveChannel.iterator();
                        receiveChannel6 = receiveChannel3;
                        function14 = function1;
                        function13 = function12;
                        channelsKt__Channels_commonKt$groupBy$2.L$0 = receiveChannel6;
                        channelsKt__Channels_commonKt$groupBy$2.L$1 = function14;
                        channelsKt__Channels_commonKt$groupBy$2.L$2 = function13;
                        channelsKt__Channels_commonKt$groupBy$2.L$3 = receiveChannel5;
                        channelsKt__Channels_commonKt$groupBy$2.L$4 = linkedHashMap;
                        channelsKt__Channels_commonKt$groupBy$2.L$5 = receiveChannel4;
                        channelsKt__Channels_commonKt$groupBy$2.L$6 = receiveChannel2;
                        channelsKt__Channels_commonKt$groupBy$2.L$7 = th2;
                        channelsKt__Channels_commonKt$groupBy$2.L$8 = receiveChannel3;
                        channelsKt__Channels_commonKt$groupBy$2.L$9 = channelIterator2;
                        channelsKt__Channels_commonKt$groupBy$2.label = 1;
                        obj = channelIterator2.hasNext(channelsKt__Channels_commonKt$groupBy$2);
                        channelIterator = channelIterator2;
                        map = linkedHashMap;
                        if (obj == obj2) {
                        }
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator3 = (ChannelIterator) channelsKt__Channels_commonKt$groupBy$2.L$9;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$groupBy$2.L$8;
                    th2 = (Throwable) channelsKt__Channels_commonKt$groupBy$2.L$7;
                    ReceiveChannel<? extends E> receiveChannel7 = (ReceiveChannel) channelsKt__Channels_commonKt$groupBy$2.L$6;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$groupBy$2.L$5;
                    Map map2 = (Map) channelsKt__Channels_commonKt$groupBy$2.L$4;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$groupBy$2.L$3;
                    function13 = (Function1) channelsKt__Channels_commonKt$groupBy$2.L$2;
                    function14 = (Function1) channelsKt__Channels_commonKt$groupBy$2.L$1;
                    receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$groupBy$2.L$0;
                    try {
                        ResultKt.throwOnFailure(obj3);
                        obj = obj3;
                        obj2 = coroutine_suspended;
                        receiveChannel2 = receiveChannel7;
                        channelIterator = channelIterator3;
                        map = map2;
                        try {
                            if (!((Boolean) obj).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                return map;
                            }
                            Object obj4 = (Object) channelIterator.next();
                            Object invoke = function14.invoke(obj4);
                            Object obj5 = map.get(invoke);
                            if (obj5 == null) {
                                obj5 = new ArrayList();
                                map.put(invoke, obj5);
                            }
                            ((List) obj5).add(function13.invoke(obj4));
                            channelIterator2 = channelIterator;
                            linkedHashMap = map;
                            channelsKt__Channels_commonKt$groupBy$2.L$0 = receiveChannel6;
                            channelsKt__Channels_commonKt$groupBy$2.L$1 = function14;
                            channelsKt__Channels_commonKt$groupBy$2.L$2 = function13;
                            channelsKt__Channels_commonKt$groupBy$2.L$3 = receiveChannel5;
                            channelsKt__Channels_commonKt$groupBy$2.L$4 = linkedHashMap;
                            channelsKt__Channels_commonKt$groupBy$2.L$5 = receiveChannel4;
                            channelsKt__Channels_commonKt$groupBy$2.L$6 = receiveChannel2;
                            channelsKt__Channels_commonKt$groupBy$2.L$7 = th2;
                            channelsKt__Channels_commonKt$groupBy$2.L$8 = receiveChannel3;
                            channelsKt__Channels_commonKt$groupBy$2.L$9 = channelIterator2;
                            channelsKt__Channels_commonKt$groupBy$2.label = 1;
                            obj = channelIterator2.hasNext(channelsKt__Channels_commonKt$groupBy$2);
                            channelIterator = channelIterator2;
                            map = linkedHashMap;
                            if (obj == obj2) {
                                return obj2;
                            }
                            if (!((Boolean) obj).booleanValue()) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                throw th;
                            } finally {
                                InlineMarker.finallyStart(1);
                                ChannelsKt.cancelConsumed(receiveChannel2, th);
                                InlineMarker.finallyEnd(1);
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        receiveChannel2 = receiveChannel7;
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$groupBy$2 = new ChannelsKt__Channels_commonKt$groupBy$2(continuation);
        Object obj32 = channelsKt__Channels_commonKt$groupBy$2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$groupBy$2.label;
        if (i != 0) {
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object groupBy$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Function1 function12, @NotNull Continuation continuation) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    Object invoke = function1.invoke(next);
                    Object obj = linkedHashMap.get(invoke);
                    if (obj == null) {
                        obj = new ArrayList();
                        linkedHashMap.put(invoke, obj);
                    }
                    ((List) obj).add(function12.invoke(next));
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return linkedHashMap;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092 A[Catch: all -> 0x0051, TryCatch #1 {all -> 0x0051, blocks: (B:12:0x0045, B:20:0x006d, B:24:0x008a, B:26:0x0092, B:28:0x00a0, B:29:0x00a8, B:30:0x00b0), top: B:41:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b0 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #1 {all -> 0x0051, blocks: (B:12:0x0045, B:20:0x006d, B:24:0x008a, B:26:0x0092, B:28:0x00a0, B:29:0x00a8, B:30:0x00b0), top: B:41:0x0045 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0086 -> B:24:0x008a). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, K, M extends Map<? super K, List<E>>> Object groupByTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull M m, @NotNull Function1<? super E, ? extends K> function1, @NotNull Continuation<? super M> continuation) {
        ChannelsKt__Channels_commonKt$groupByTo$1 channelsKt__Channels_commonKt$groupByTo$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        Object obj;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Function1<? super E, ? extends K> function12;
        ReceiveChannel<? extends E> receiveChannel5;
        M m2;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$groupByTo$1) {
            channelsKt__Channels_commonKt$groupByTo$1 = (ChannelsKt__Channels_commonKt$groupByTo$1) continuation;
            int i2 = channelsKt__Channels_commonKt$groupByTo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$groupByTo$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$groupByTo$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$groupByTo$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    th2 = null;
                    try {
                        receiveChannel5 = receiveChannel;
                        obj = coroutine_suspended;
                        receiveChannel4 = receiveChannel5;
                        function12 = function1;
                        channelIterator = receiveChannel.iterator();
                        receiveChannel2 = receiveChannel4;
                        m2 = m;
                        receiveChannel3 = receiveChannel2;
                        channelsKt__Channels_commonKt$groupByTo$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$groupByTo$1.L$1 = m2;
                        channelsKt__Channels_commonKt$groupByTo$1.L$2 = function12;
                        channelsKt__Channels_commonKt$groupByTo$1.L$3 = receiveChannel4;
                        channelsKt__Channels_commonKt$groupByTo$1.L$4 = receiveChannel2;
                        channelsKt__Channels_commonKt$groupByTo$1.L$5 = th2;
                        channelsKt__Channels_commonKt$groupByTo$1.L$6 = receiveChannel5;
                        channelsKt__Channels_commonKt$groupByTo$1.L$7 = channelIterator;
                        channelsKt__Channels_commonKt$groupByTo$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$groupByTo$1);
                        if (hasNext != obj) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$groupByTo$1.L$7;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$groupByTo$1.L$6;
                    th2 = (Throwable) channelsKt__Channels_commonKt$groupByTo$1.L$5;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$groupByTo$1.L$4;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$groupByTo$1.L$3;
                    Function1<? super E, ? extends K> function13 = (Function1) channelsKt__Channels_commonKt$groupByTo$1.L$2;
                    Map map = (Map) channelsKt__Channels_commonKt$groupByTo$1.L$1;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$groupByTo$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        Map map2 = map;
                        if (!((Boolean) obj2).booleanValue()) {
                            Unit unit = Unit.INSTANCE;
                            return map2;
                        }
                        Object obj3 = (Object) channelIterator3.next();
                        Object invoke = function13.invoke(obj3);
                        Object obj4 = map2.get(invoke);
                        if (obj4 == null) {
                            obj4 = new ArrayList();
                            map2.put(invoke, obj4);
                        }
                        ((List) obj4).add(obj3);
                        function12 = function13;
                        channelIterator = channelIterator3;
                        m2 = map2;
                        channelsKt__Channels_commonKt$groupByTo$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$groupByTo$1.L$1 = m2;
                        channelsKt__Channels_commonKt$groupByTo$1.L$2 = function12;
                        channelsKt__Channels_commonKt$groupByTo$1.L$3 = receiveChannel4;
                        channelsKt__Channels_commonKt$groupByTo$1.L$4 = receiveChannel2;
                        channelsKt__Channels_commonKt$groupByTo$1.L$5 = th2;
                        channelsKt__Channels_commonKt$groupByTo$1.L$6 = receiveChannel5;
                        channelsKt__Channels_commonKt$groupByTo$1.L$7 = channelIterator;
                        channelsKt__Channels_commonKt$groupByTo$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$groupByTo$1);
                        if (hasNext != obj) {
                            return obj;
                        }
                        function13 = function12;
                        obj2 = hasNext;
                        receiveChannel5 = receiveChannel5;
                        channelIterator3 = channelIterator;
                        map2 = m2;
                        if (!((Boolean) obj2).booleanValue()) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(1);
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            InlineMarker.finallyEnd(1);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$groupByTo$1 = new ChannelsKt__Channels_commonKt$groupByTo$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$groupByTo$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$groupByTo$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009b A[Catch: all -> 0x00c9, TryCatch #1 {all -> 0x00c9, blocks: (B:21:0x0074, B:25:0x0093, B:27:0x009b, B:29:0x00a9, B:30:0x00b1, B:31:0x00bd), top: B:43:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bd A[Catch: all -> 0x00c9, TRY_LEAVE, TryCatch #1 {all -> 0x00c9, blocks: (B:21:0x0074, B:25:0x0093, B:27:0x009b, B:29:0x00a9, B:30:0x00b1, B:31:0x00bd), top: B:43:0x0093 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008f -> B:43:0x0093). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, K, V, M extends Map<? super K, List<V>>> Object groupByTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull M m, @NotNull Function1<? super E, ? extends K> function1, @NotNull Function1<? super E, ? extends V> function12, @NotNull Continuation<? super M> continuation) {
        ChannelsKt__Channels_commonKt$groupByTo$3 channelsKt__Channels_commonKt$groupByTo$3;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        Function1<? super E, ? extends K> function13;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Function1<? super E, ? extends V> function14;
        ReceiveChannel<? extends E> receiveChannel5;
        M m2;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$groupByTo$3) {
                channelsKt__Channels_commonKt$groupByTo$3 = (ChannelsKt__Channels_commonKt$groupByTo$3) continuation;
                int i2 = channelsKt__Channels_commonKt$groupByTo$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$groupByTo$3.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$groupByTo$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$groupByTo$3.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        th2 = null;
                        try {
                            receiveChannel3 = receiveChannel;
                            obj = coroutine_suspended;
                            receiveChannel4 = receiveChannel3;
                            function14 = function12;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel2 = receiveChannel4;
                            function13 = function1;
                            m2 = m;
                            receiveChannel5 = receiveChannel2;
                            channelsKt__Channels_commonKt$groupByTo$3.L$0 = receiveChannel5;
                            channelsKt__Channels_commonKt$groupByTo$3.L$1 = m2;
                            channelsKt__Channels_commonKt$groupByTo$3.L$2 = function13;
                            channelsKt__Channels_commonKt$groupByTo$3.L$3 = function14;
                            channelsKt__Channels_commonKt$groupByTo$3.L$4 = receiveChannel4;
                            channelsKt__Channels_commonKt$groupByTo$3.L$5 = receiveChannel2;
                            channelsKt__Channels_commonKt$groupByTo$3.L$6 = th2;
                            channelsKt__Channels_commonKt$groupByTo$3.L$7 = receiveChannel3;
                            channelsKt__Channels_commonKt$groupByTo$3.L$8 = channelIterator;
                            channelsKt__Channels_commonKt$groupByTo$3.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$groupByTo$3);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$groupByTo$3.L$8;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$groupByTo$3.L$7;
                        th2 = (Throwable) channelsKt__Channels_commonKt$groupByTo$3.L$6;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$groupByTo$3.L$5;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$groupByTo$3.L$4;
                        Function1<? super E, ? extends V> function15 = (Function1) channelsKt__Channels_commonKt$groupByTo$3.L$3;
                        function13 = (Function1) channelsKt__Channels_commonKt$groupByTo$3.L$2;
                        Map map = (Map) channelsKt__Channels_commonKt$groupByTo$3.L$1;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$groupByTo$3.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel2 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            Map map2 = map;
                            try {
                                if (!((Boolean) obj2).booleanValue()) {
                                    Unit unit = Unit.INSTANCE;
                                    return map2;
                                }
                                Object obj3 = (Object) channelIterator3.next();
                                Object invoke = function13.invoke(obj3);
                                Object obj4 = map2.get(invoke);
                                if (obj4 == null) {
                                    obj4 = new ArrayList();
                                    map2.put(invoke, obj4);
                                }
                                ((List) obj4).add(function15.invoke(obj3));
                                function14 = function15;
                                channelIterator = channelIterator3;
                                m2 = map2;
                                channelsKt__Channels_commonKt$groupByTo$3.L$0 = receiveChannel5;
                                channelsKt__Channels_commonKt$groupByTo$3.L$1 = m2;
                                channelsKt__Channels_commonKt$groupByTo$3.L$2 = function13;
                                channelsKt__Channels_commonKt$groupByTo$3.L$3 = function14;
                                channelsKt__Channels_commonKt$groupByTo$3.L$4 = receiveChannel4;
                                channelsKt__Channels_commonKt$groupByTo$3.L$5 = receiveChannel2;
                                channelsKt__Channels_commonKt$groupByTo$3.L$6 = th2;
                                channelsKt__Channels_commonKt$groupByTo$3.L$7 = receiveChannel3;
                                channelsKt__Channels_commonKt$groupByTo$3.L$8 = channelIterator;
                                channelsKt__Channels_commonKt$groupByTo$3.label = 1;
                                hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$groupByTo$3);
                                if (hasNext != obj) {
                                    return obj;
                                }
                                receiveChannel5 = receiveChannel5;
                                function15 = function14;
                                obj2 = hasNext;
                                channelIterator3 = channelIterator;
                                map2 = m2;
                                if (!((Boolean) obj2).booleanValue()) {
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            receiveChannel2 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } finally {
            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(receiveChannel2, th);
            InlineMarker.finallyEnd(1);
        }
        channelsKt__Channels_commonKt$groupByTo$3 = new ChannelsKt__Channels_commonKt$groupByTo$3(continuation);
        Object obj22 = channelsKt__Channels_commonKt$groupByTo$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$groupByTo$3.label;
        if (i != 0) {
        }
    }

    public static /* synthetic */ ReceiveChannel map$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.map(receiveChannel, coroutineContext, function2);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E, R> ReceiveChannel<R> map(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super R>, ? extends Object> function2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$map$1(receiveChannel, function2, null), 6, null);
    }

    public static /* synthetic */ ReceiveChannel mapIndexed$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function3 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.mapIndexed(receiveChannel, coroutineContext, function3);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E, R> ReceiveChannel<R> mapIndexed(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function3<? super Integer, ? super E, ? super Continuation<? super R>, ? extends Object> function3) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$mapIndexed$1(receiveChannel, function3, null), 6, null);
    }

    public static /* synthetic */ ReceiveChannel mapIndexedNotNull$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function3 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.mapIndexedNotNull(receiveChannel, coroutineContext, function3);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E, R> ReceiveChannel<R> mapIndexedNotNull(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function3<? super Integer, ? super E, ? super Continuation<? super R>, ? extends Object> function3) {
        return ChannelsKt.filterNotNull(ChannelsKt.mapIndexed(receiveChannel, coroutineContext, function3));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bc A[Catch: all -> 0x00f3, TryCatch #0 {all -> 0x00f3, blocks: (B:21:0x0097, B:24:0x00b4, B:26:0x00bc, B:28:0x00dd, B:30:0x00e6), top: B:41:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e6 A[Catch: all -> 0x00f3, TRY_LEAVE, TryCatch #0 {all -> 0x00f3, blocks: (B:21:0x0097, B:24:0x00b4, B:26:0x00bc, B:28:0x00dd, B:30:0x00e6), top: B:41:0x0097 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00b1 -> B:24:0x00b4). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, R, C extends Collection<? super R>> Object mapIndexedNotNullTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Function2<? super Integer, ? super E, ? extends R> function2, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$mapIndexedNotNullTo$1 channelsKt__Channels_commonKt$mapIndexedNotNullTo$1;
        Object coroutine_suspended;
        int i;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        Ref.IntRef intRef;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        Function2<? super Integer, ? super E, ? extends R> function22;
        ChannelIterator<? extends E> channelIterator;
        C c2;
        ReceiveChannel<? extends E> receiveChannel6;
        Object hasNext;
        ChannelIterator<? extends E> channelIterator2;
        Collection collection;
        if (continuation instanceof ChannelsKt__Channels_commonKt$mapIndexedNotNullTo$1) {
            channelsKt__Channels_commonKt$mapIndexedNotNullTo$1 = (ChannelsKt__Channels_commonKt$mapIndexedNotNullTo$1) continuation;
            int i2 = channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.label;
                int i3 = 1;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    Ref.IntRef intRef2 = new Ref.IntRef();
                    intRef2.element = 0;
                    th2 = null;
                    try {
                        receiveChannel5 = receiveChannel;
                        receiveChannel4 = receiveChannel5;
                        receiveChannel2 = receiveChannel4;
                        receiveChannel3 = receiveChannel2;
                        intRef = intRef2;
                        obj = coroutine_suspended;
                        channelIterator = receiveChannel.iterator();
                        receiveChannel6 = receiveChannel3;
                        c2 = c;
                        function22 = function2;
                        channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$0 = receiveChannel6;
                        channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$1 = c2;
                        channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$2 = function22;
                        channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$3 = receiveChannel5;
                        channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$4 = intRef;
                        channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$5 = receiveChannel4;
                        channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$6 = receiveChannel2;
                        channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$7 = th2;
                        channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$8 = receiveChannel3;
                        channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$9 = channelIterator;
                        channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.label = i3;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapIndexedNotNullTo$1);
                        collection = c2;
                        channelIterator2 = channelIterator;
                        if (hasNext == obj) {
                        }
                        if (((Boolean) hasNext).booleanValue()) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator3 = (ChannelIterator) channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$9;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$8;
                    th2 = (Throwable) channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$7;
                    ReceiveChannel<? extends E> receiveChannel7 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$6;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$5;
                    intRef = (Ref.IntRef) channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$4;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$3;
                    function22 = (Function2) channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$2;
                    Collection collection2 = (Collection) channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$1;
                    receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        hasNext = obj2;
                        obj = coroutine_suspended;
                        receiveChannel2 = receiveChannel7;
                        collection = collection2;
                        channelIterator2 = channelIterator3;
                        if (((Boolean) hasNext).booleanValue()) {
                            try {
                                Object next = channelIterator2.next();
                                int i4 = intRef.element;
                                intRef.element = i4 + 1;
                                IndexedValue indexedValue = new IndexedValue(i4, next);
                                Object invoke = function22.invoke(Boxing.boxInt(indexedValue.component1()), (Object) indexedValue.component2());
                                if (invoke != null) {
                                    Boxing.boxBoolean(collection.add(invoke));
                                }
                                channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$0 = receiveChannel6;
                                channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$1 = c2;
                                channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$2 = function22;
                                channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$3 = receiveChannel5;
                                channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$4 = intRef;
                                channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$5 = receiveChannel4;
                                channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$6 = receiveChannel2;
                                channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$7 = th2;
                                channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$8 = receiveChannel3;
                                channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.L$9 = channelIterator;
                                channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.label = i3;
                                hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapIndexedNotNullTo$1);
                                collection = c2;
                                channelIterator2 = channelIterator;
                                if (hasNext == obj) {
                                    return obj;
                                }
                                if (((Boolean) hasNext).booleanValue()) {
                                    Unit unit = Unit.INSTANCE;
                                    return collection;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    throw th;
                                } finally {
                                    int i5 = 1;
                                    InlineMarker.finallyStart(i5);
                                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                                    InlineMarker.finallyEnd(i5);
                                }
                            }
                            i3 = 1;
                            c2 = collection;
                            channelIterator = channelIterator2;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        receiveChannel2 = receiveChannel7;
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$mapIndexedNotNullTo$1 = new ChannelsKt__Channels_commonKt$mapIndexedNotNullTo$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$mapIndexedNotNullTo$1.label;
        int i32 = 1;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f8 A[Catch: all -> 0x009e, TryCatch #3 {all -> 0x009e, blocks: (B:13:0x0060, B:17:0x0095, B:27:0x00f0, B:29:0x00f8, B:31:0x011b, B:38:0x0178), top: B:56:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0178 A[Catch: all -> 0x009e, TRY_LEAVE, TryCatch #3 {all -> 0x009e, blocks: (B:13:0x0060, B:17:0x0095, B:27:0x00f0, B:29:0x00f8, B:31:0x011b, B:38:0x0178), top: B:56:0x0024 }] */
    /* JADX WARN: Type inference failed for: r13v11, types: [kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0147 -> B:35:0x0149). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0160 -> B:37:0x0175). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, R, C extends SendChannel<? super R>> Object mapIndexedNotNullTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Function2<? super Integer, ? super E, ? extends R> function2, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$mapIndexedNotNullTo$3 channelsKt__Channels_commonKt$mapIndexedNotNullTo$3;
        Object coroutine_suspended;
        int i;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Ref.IntRef intRef;
        ReceiveChannel<? extends E> receiveChannel5;
        ChannelIterator<? extends E> channelIterator;
        Function2<? super Integer, ? super E, ? extends R> function22;
        C c2;
        ReceiveChannel<? extends E> receiveChannel6;
        Object hasNext;
        SendChannel sendChannel;
        C c3;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$mapIndexedNotNullTo$3) {
                channelsKt__Channels_commonKt$mapIndexedNotNullTo$3 = (ChannelsKt__Channels_commonKt$mapIndexedNotNullTo$3) continuation;
                int i2 = channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.label = i2 - Integer.MIN_VALUE;
                    Object obj = channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.label;
                    int i3 = 1;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        Ref.IntRef intRef2 = new Ref.IntRef();
                        intRef2.element = 0;
                        th2 = null;
                        try {
                            channelIterator = receiveChannel.iterator();
                            receiveChannel5 = receiveChannel;
                            receiveChannel4 = receiveChannel5;
                            receiveChannel2 = receiveChannel4;
                            receiveChannel3 = receiveChannel2;
                            intRef = intRef2;
                            coroutine_suspended = coroutine_suspended;
                            receiveChannel6 = receiveChannel3;
                            c2 = c;
                            function22 = function2;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$0 = receiveChannel6;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$1 = c2;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$2 = function22;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$3 = receiveChannel5;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$4 = intRef;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$5 = receiveChannel4;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$6 = receiveChannel2;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$7 = th2;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$8 = receiveChannel3;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$9 = channelIterator;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.label = i3;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapIndexedNotNullTo$3);
                            if (hasNext != coroutine_suspended) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                            throw th;
                        }
                    } else if (i == 1) {
                        channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$9;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$8;
                        th2 = (Throwable) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$7;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$6;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$5;
                        intRef = (Ref.IntRef) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$4;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$3;
                        function22 = (Function2) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$2;
                        SendChannel sendChannel2 = (SendChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$1;
                        receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$0;
                        ResultKt.throwOnFailure(obj);
                        hasNext = obj;
                        sendChannel = sendChannel2;
                        if (!((Boolean) hasNext).booleanValue()) {
                        }
                    } else if (i == 2) {
                        Object obj2 = channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$14;
                        Object obj3 = channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$13;
                        int i4 = channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.I$0;
                        IndexedValue indexedValue = (IndexedValue) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$12;
                        Object obj4 = channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$11;
                        Object obj5 = channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$10;
                        channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$9;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$8;
                        th2 = (Throwable) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$7;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$6;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$5;
                        intRef = (Ref.IntRef) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$4;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$3;
                        function22 = (Function2) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$2;
                        ?? r13 = (SendChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$1;
                        receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$0;
                        ResultKt.throwOnFailure(obj);
                        C c4 = r13;
                        try {
                            c3 = c4;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$0 = receiveChannel6;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$1 = c2;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$2 = function22;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$3 = receiveChannel5;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$4 = intRef;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$5 = receiveChannel4;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$6 = receiveChannel2;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$7 = th2;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$8 = receiveChannel3;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$9 = channelIterator;
                            channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.label = i3;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapIndexedNotNullTo$3);
                            if (hasNext != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            sendChannel = c2;
                            coroutine_suspended = coroutine_suspended;
                            function22 = function22;
                            channelIterator = channelIterator;
                            receiveChannel3 = receiveChannel3;
                            receiveChannel5 = receiveChannel5;
                            th2 = th2;
                            intRef = intRef;
                            receiveChannel2 = receiveChannel2;
                            if (!((Boolean) hasNext).booleanValue()) {
                                Object next = channelIterator.next();
                                int i5 = intRef.element;
                                intRef.element = i5 + 1;
                                IndexedValue indexedValue2 = new IndexedValue(i5, next);
                                int component1 = indexedValue2.component1();
                                Object obj6 = (Object) indexedValue2.component2();
                                Object invoke = function22.invoke(Boxing.boxInt(component1), obj6);
                                if (invoke != null) {
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$0 = receiveChannel6;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$1 = sendChannel;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$2 = function22;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$3 = receiveChannel5;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$4 = intRef;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$5 = receiveChannel4;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$6 = receiveChannel2;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$7 = th2;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$8 = receiveChannel3;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$9 = channelIterator;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$10 = next;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$11 = next;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$12 = indexedValue2;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.I$0 = component1;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$13 = obj6;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$14 = invoke;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.label = 2;
                                    if (sendChannel.send(invoke, channelsKt__Channels_commonKt$mapIndexedNotNullTo$3) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    receiveChannel6 = receiveChannel6;
                                    coroutine_suspended = coroutine_suspended;
                                    c4 = sendChannel;
                                    c3 = c4;
                                    i3 = 1;
                                    c2 = c3;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$0 = receiveChannel6;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$1 = c2;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$2 = function22;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$3 = receiveChannel5;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$4 = intRef;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$5 = receiveChannel4;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$6 = receiveChannel2;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$7 = th2;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$8 = receiveChannel3;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$9 = channelIterator;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.label = i3;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapIndexedNotNullTo$3);
                                    if (hasNext != coroutine_suspended) {
                                    }
                                } else {
                                    c3 = sendChannel;
                                    coroutine_suspended = coroutine_suspended;
                                    channelIterator = channelIterator;
                                    function22 = function22;
                                    receiveChannel3 = receiveChannel3;
                                    th2 = th2;
                                    receiveChannel5 = receiveChannel5;
                                    receiveChannel2 = receiveChannel2;
                                    intRef = intRef;
                                    i3 = 1;
                                    c2 = c3;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$0 = receiveChannel6;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$1 = c2;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$2 = function22;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$3 = receiveChannel5;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$4 = intRef;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$5 = receiveChannel4;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$6 = receiveChannel2;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$7 = th2;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$8 = receiveChannel3;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.L$9 = channelIterator;
                                    channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.label = i3;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapIndexedNotNullTo$3);
                                    if (hasNext != coroutine_suspended) {
                                    }
                                }
                            } else {
                                Unit unit = Unit.INSTANCE;
                                return sendChannel;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            receiveChannel2 = receiveChannel2;
                            try {
                                throw th;
                            } finally {
                                int i6 = 1;
                                InlineMarker.finallyStart(i6);
                                ChannelsKt.cancelConsumed(receiveChannel2, th);
                                InlineMarker.finallyEnd(i6);
                            }
                        }
                        i3 = 1;
                        c2 = c3;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            if (i != 0) {
            }
        } catch (Throwable th5) {
            th = th5;
        }
        channelsKt__Channels_commonKt$mapIndexedNotNullTo$3 = new ChannelsKt__Channels_commonKt$mapIndexedNotNullTo$3(continuation);
        Object obj7 = channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$mapIndexedNotNullTo$3.label;
        int i32 = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x0049, B:20:0x0079, B:24:0x0099, B:26:0x00a1, B:27:0x00ba), top: B:36:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ba A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x0049, B:20:0x0079, B:24:0x0099, B:26:0x00a1, B:27:0x00ba), top: B:36:0x0049 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0094 -> B:24:0x0099). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, R, C extends Collection<? super R>> Object mapIndexedTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Function2<? super Integer, ? super E, ? extends R> function2, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$mapIndexedTo$1 channelsKt__Channels_commonKt$mapIndexedTo$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        Ref.IntRef intRef;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Function2<? super Integer, ? super E, ? extends R> function22;
        ReceiveChannel<? extends E> receiveChannel5;
        Object obj;
        C c2;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$mapIndexedTo$1) {
            channelsKt__Channels_commonKt$mapIndexedTo$1 = (ChannelsKt__Channels_commonKt$mapIndexedTo$1) continuation;
            int i2 = channelsKt__Channels_commonKt$mapIndexedTo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$mapIndexedTo$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$mapIndexedTo$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$mapIndexedTo$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    Ref.IntRef intRef2 = new Ref.IntRef();
                    intRef2.element = 0;
                    th2 = null;
                    try {
                        receiveChannel5 = receiveChannel;
                        intRef = intRef2;
                        obj = coroutine_suspended;
                        receiveChannel4 = receiveChannel5;
                        function22 = function2;
                        channelIterator = receiveChannel.iterator();
                        c2 = c;
                        receiveChannel3 = receiveChannel4;
                        receiveChannel2 = receiveChannel3;
                        channelsKt__Channels_commonKt$mapIndexedTo$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$mapIndexedTo$1.L$1 = c2;
                        channelsKt__Channels_commonKt$mapIndexedTo$1.L$2 = function22;
                        channelsKt__Channels_commonKt$mapIndexedTo$1.L$3 = intRef;
                        channelsKt__Channels_commonKt$mapIndexedTo$1.L$4 = receiveChannel4;
                        channelsKt__Channels_commonKt$mapIndexedTo$1.L$5 = receiveChannel2;
                        channelsKt__Channels_commonKt$mapIndexedTo$1.L$6 = th2;
                        channelsKt__Channels_commonKt$mapIndexedTo$1.L$7 = receiveChannel5;
                        channelsKt__Channels_commonKt$mapIndexedTo$1.L$8 = channelIterator;
                        channelsKt__Channels_commonKt$mapIndexedTo$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapIndexedTo$1);
                        if (hasNext != obj) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$mapIndexedTo$1.L$8;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedTo$1.L$7;
                    th2 = (Throwable) channelsKt__Channels_commonKt$mapIndexedTo$1.L$6;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedTo$1.L$5;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedTo$1.L$4;
                    intRef = (Ref.IntRef) channelsKt__Channels_commonKt$mapIndexedTo$1.L$3;
                    Function2<? super Integer, ? super E, ? extends R> function23 = (Function2) channelsKt__Channels_commonKt$mapIndexedTo$1.L$2;
                    Collection collection = (Collection) channelsKt__Channels_commonKt$mapIndexedTo$1.L$1;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedTo$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        Collection collection2 = collection;
                        if (!((Boolean) obj2).booleanValue()) {
                            int i3 = intRef.element;
                            intRef.element = i3 + 1;
                            collection2.add(function23.invoke(Boxing.boxInt(i3), (Object) channelIterator3.next()));
                            function22 = function23;
                            channelIterator = channelIterator3;
                            c2 = collection2;
                            channelsKt__Channels_commonKt$mapIndexedTo$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$mapIndexedTo$1.L$1 = c2;
                            channelsKt__Channels_commonKt$mapIndexedTo$1.L$2 = function22;
                            channelsKt__Channels_commonKt$mapIndexedTo$1.L$3 = intRef;
                            channelsKt__Channels_commonKt$mapIndexedTo$1.L$4 = receiveChannel4;
                            channelsKt__Channels_commonKt$mapIndexedTo$1.L$5 = receiveChannel2;
                            channelsKt__Channels_commonKt$mapIndexedTo$1.L$6 = th2;
                            channelsKt__Channels_commonKt$mapIndexedTo$1.L$7 = receiveChannel5;
                            channelsKt__Channels_commonKt$mapIndexedTo$1.L$8 = channelIterator;
                            channelsKt__Channels_commonKt$mapIndexedTo$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapIndexedTo$1);
                            if (hasNext != obj) {
                                return obj;
                            }
                            function23 = function22;
                            obj2 = hasNext;
                            obj = obj;
                            receiveChannel5 = receiveChannel5;
                            channelIterator3 = channelIterator;
                            collection2 = c2;
                            if (!((Boolean) obj2).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                return collection2;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(1);
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            InlineMarker.finallyEnd(1);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$mapIndexedTo$1 = new ChannelsKt__Channels_commonKt$mapIndexedTo$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$mapIndexedTo$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$mapIndexedTo$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0099: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:21:0x0098 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e4 A[Catch: all -> 0x0129, TryCatch #2 {all -> 0x0129, blocks: (B:25:0x00b6, B:29:0x00dc, B:31:0x00e4, B:35:0x011d), top: B:49:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011d A[Catch: all -> 0x0129, TRY_LEAVE, TryCatch #2 {all -> 0x0129, blocks: (B:25:0x00b6, B:29:0x00dc, B:31:0x00e4, B:35:0x011d), top: B:49:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0026 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v2, types: [kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Type inference failed for: r12v4, types: [kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Unknown variable types count: 2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0115 -> B:49:0x00b6). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, R, C extends SendChannel<? super R>> Object mapIndexedTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Function2<? super Integer, ? super E, ? extends R> function2, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$mapIndexedTo$3 channelsKt__Channels_commonKt$mapIndexedTo$3;
        Object coroutine_suspended;
        int i;
        ReceiveChannel<? extends E> receiveChannel2;
        C c2;
        Function2<? super Integer, ? super E, ? extends R> function22;
        ReceiveChannel<? extends E> receiveChannel3;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel4;
        ChannelIterator<? extends E> channelIterator;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel5;
        Ref.IntRef intRef;
        Object hasNext;
        Ref.IntRef intRef2;
        Throwable th2;
        ChannelIterator<? extends E> channelIterator2;
        ReceiveChannel<? extends E> receiveChannel6;
        C c3;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$mapIndexedTo$3) {
                channelsKt__Channels_commonKt$mapIndexedTo$3 = (ChannelsKt__Channels_commonKt$mapIndexedTo$3) continuation;
                int i2 = channelsKt__Channels_commonKt$mapIndexedTo$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$mapIndexedTo$3.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$mapIndexedTo$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$mapIndexedTo$3.label;
                    if (i == 0) {
                        try {
                            if (i == 1) {
                                channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$mapIndexedTo$3.L$8;
                                receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedTo$3.L$7;
                                th2 = (Throwable) channelsKt__Channels_commonKt$mapIndexedTo$3.L$6;
                                receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedTo$3.L$5;
                                receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedTo$3.L$4;
                                intRef2 = (Ref.IntRef) channelsKt__Channels_commonKt$mapIndexedTo$3.L$3;
                                function22 = (Function2) channelsKt__Channels_commonKt$mapIndexedTo$3.L$2;
                                ?? r12 = (SendChannel) channelsKt__Channels_commonKt$mapIndexedTo$3.L$1;
                                receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedTo$3.L$0;
                                ResultKt.throwOnFailure(obj2);
                                obj = coroutine_suspended;
                                c3 = r12;
                                if (!((Boolean) obj2).booleanValue()) {
                                    Object obj3 = (Object) channelIterator2.next();
                                    int i3 = intRef2.element;
                                    intRef2.element = i3 + 1;
                                    Object invoke = function22.invoke(Boxing.boxInt(i3), obj3);
                                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$0 = receiveChannel2;
                                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$1 = c3;
                                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$2 = function22;
                                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$3 = intRef2;
                                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$4 = receiveChannel3;
                                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$5 = receiveChannel5;
                                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$6 = th2;
                                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$7 = receiveChannel6;
                                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$8 = channelIterator2;
                                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$9 = obj3;
                                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$10 = obj3;
                                    channelsKt__Channels_commonKt$mapIndexedTo$3.label = 2;
                                    if (c3.send(invoke, channelsKt__Channels_commonKt$mapIndexedTo$3) == obj) {
                                        return obj;
                                    }
                                    intRef = intRef2;
                                    channelIterator = channelIterator2;
                                    th = th2;
                                    receiveChannel4 = receiveChannel6;
                                    c2 = c3;
                                } else {
                                    Unit unit = Unit.INSTANCE;
                                    return c3;
                                }
                            } else if (i == 2) {
                                Object obj4 = channelsKt__Channels_commonKt$mapIndexedTo$3.L$10;
                                Object obj5 = channelsKt__Channels_commonKt$mapIndexedTo$3.L$9;
                                channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$mapIndexedTo$3.L$8;
                                receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedTo$3.L$7;
                                th = (Throwable) channelsKt__Channels_commonKt$mapIndexedTo$3.L$6;
                                receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedTo$3.L$5;
                                receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedTo$3.L$4;
                                intRef = (Ref.IntRef) channelsKt__Channels_commonKt$mapIndexedTo$3.L$3;
                                function22 = (Function2) channelsKt__Channels_commonKt$mapIndexedTo$3.L$2;
                                ?? r122 = (SendChannel) channelsKt__Channels_commonKt$mapIndexedTo$3.L$1;
                                receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$mapIndexedTo$3.L$0;
                                ResultKt.throwOnFailure(obj2);
                                obj = coroutine_suspended;
                                c2 = r122;
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                throw th;
                            } finally {
                                InlineMarker.finallyStart(1);
                                ChannelsKt.cancelConsumed(receiveChannel5, th);
                                InlineMarker.finallyEnd(1);
                            }
                        }
                    } else {
                        ResultKt.throwOnFailure(obj2);
                        intRef = new Ref.IntRef();
                        intRef.element = 0;
                        th = null;
                        try {
                            channelIterator = receiveChannel.iterator();
                            receiveChannel4 = receiveChannel;
                            receiveChannel3 = receiveChannel4;
                            receiveChannel2 = receiveChannel3;
                            c2 = c;
                            function22 = function2;
                            obj = coroutine_suspended;
                            receiveChannel5 = receiveChannel2;
                        } catch (Throwable th4) {
                            th = th4;
                            receiveChannel5 = receiveChannel;
                            throw th;
                        }
                    }
                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$0 = receiveChannel2;
                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$1 = c2;
                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$2 = function22;
                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$3 = intRef;
                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$4 = receiveChannel3;
                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$5 = receiveChannel5;
                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$6 = th;
                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$7 = receiveChannel4;
                    channelsKt__Channels_commonKt$mapIndexedTo$3.L$8 = channelIterator;
                    channelsKt__Channels_commonKt$mapIndexedTo$3.label = 1;
                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapIndexedTo$3);
                    if (hasNext != obj) {
                        return obj;
                    }
                    intRef2 = intRef;
                    obj2 = hasNext;
                    th2 = th;
                    channelIterator2 = channelIterator;
                    receiveChannel6 = receiveChannel4;
                    c3 = c2;
                    if (!((Boolean) obj2).booleanValue()) {
                    }
                }
            }
            channelsKt__Channels_commonKt$mapIndexedTo$3.L$0 = receiveChannel2;
            channelsKt__Channels_commonKt$mapIndexedTo$3.L$1 = c2;
            channelsKt__Channels_commonKt$mapIndexedTo$3.L$2 = function22;
            channelsKt__Channels_commonKt$mapIndexedTo$3.L$3 = intRef;
            channelsKt__Channels_commonKt$mapIndexedTo$3.L$4 = receiveChannel3;
            channelsKt__Channels_commonKt$mapIndexedTo$3.L$5 = receiveChannel5;
            channelsKt__Channels_commonKt$mapIndexedTo$3.L$6 = th;
            channelsKt__Channels_commonKt$mapIndexedTo$3.L$7 = receiveChannel4;
            channelsKt__Channels_commonKt$mapIndexedTo$3.L$8 = channelIterator;
            channelsKt__Channels_commonKt$mapIndexedTo$3.label = 1;
            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapIndexedTo$3);
            if (hasNext != obj) {
            }
        } catch (Throwable th5) {
            th = th5;
            throw th;
        }
        channelsKt__Channels_commonKt$mapIndexedTo$3 = new ChannelsKt__Channels_commonKt$mapIndexedTo$3(continuation);
        Object obj22 = channelsKt__Channels_commonKt$mapIndexedTo$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$mapIndexedTo$3.label;
        if (i == 0) {
        }
    }

    public static /* synthetic */ ReceiveChannel mapNotNull$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.mapNotNull(receiveChannel, coroutineContext, function2);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E, R> ReceiveChannel<R> mapNotNull(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super R>, ? extends Object> function2) {
        return ChannelsKt.filterNotNull(ChannelsKt.map(receiveChannel, coroutineContext, function2));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:12:0x0045, B:20:0x006c, B:24:0x008a, B:26:0x0092, B:28:0x009c, B:30:0x00a7), top: B:39:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:12:0x0045, B:20:0x006c, B:24:0x008a, B:26:0x0092, B:28:0x009c, B:30:0x00a7), top: B:39:0x0045 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0085 -> B:24:0x008a). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, R, C extends Collection<? super R>> Object mapNotNullTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$mapNotNullTo$1 channelsKt__Channels_commonKt$mapNotNullTo$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Function1<? super E, ? extends R> function12;
        ReceiveChannel<? extends E> receiveChannel5;
        Object obj;
        C c2;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$mapNotNullTo$1) {
            channelsKt__Channels_commonKt$mapNotNullTo$1 = (ChannelsKt__Channels_commonKt$mapNotNullTo$1) continuation;
            int i2 = channelsKt__Channels_commonKt$mapNotNullTo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$mapNotNullTo$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$mapNotNullTo$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$mapNotNullTo$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    th2 = null;
                    try {
                        receiveChannel5 = receiveChannel;
                        obj = coroutine_suspended;
                        receiveChannel4 = receiveChannel5;
                        function12 = function1;
                        channelIterator = receiveChannel.iterator();
                        receiveChannel2 = receiveChannel4;
                        c2 = c;
                        receiveChannel3 = receiveChannel2;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$1 = c2;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$2 = function12;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$3 = receiveChannel4;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$4 = receiveChannel2;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$5 = th2;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$6 = receiveChannel5;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$7 = channelIterator;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapNotNullTo$1);
                        if (hasNext != obj) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$mapNotNullTo$1.L$7;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$mapNotNullTo$1.L$6;
                    th2 = (Throwable) channelsKt__Channels_commonKt$mapNotNullTo$1.L$5;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$mapNotNullTo$1.L$4;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$mapNotNullTo$1.L$3;
                    Function1<? super E, ? extends R> function13 = (Function1) channelsKt__Channels_commonKt$mapNotNullTo$1.L$2;
                    Collection collection = (Collection) channelsKt__Channels_commonKt$mapNotNullTo$1.L$1;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$mapNotNullTo$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        Collection collection2 = collection;
                        if (!((Boolean) obj2).booleanValue()) {
                            Unit unit = Unit.INSTANCE;
                            return collection2;
                        }
                        Object invoke = function13.invoke((Object) channelIterator3.next());
                        if (invoke != null) {
                            Boxing.boxBoolean(collection2.add(invoke));
                        }
                        function12 = function13;
                        channelIterator = channelIterator3;
                        c2 = collection2;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$1 = c2;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$2 = function12;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$3 = receiveChannel4;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$4 = receiveChannel2;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$5 = th2;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$6 = receiveChannel5;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.L$7 = channelIterator;
                        channelsKt__Channels_commonKt$mapNotNullTo$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapNotNullTo$1);
                        if (hasNext != obj) {
                            return obj;
                        }
                        function13 = function12;
                        obj2 = hasNext;
                        obj = obj;
                        receiveChannel5 = receiveChannel5;
                        channelIterator3 = channelIterator;
                        collection2 = c2;
                        if (!((Boolean) obj2).booleanValue()) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(1);
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            InlineMarker.finallyEnd(1);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$mapNotNullTo$1 = new ChannelsKt__Channels_commonKt$mapNotNullTo$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$mapNotNullTo$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$mapNotNullTo$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c1 A[Catch: all -> 0x00ff, TryCatch #3 {all -> 0x00ff, blocks: (B:25:0x0096, B:29:0x00b9, B:31:0x00c1, B:33:0x00cb, B:37:0x00f3), top: B:52:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f3 A[Catch: all -> 0x00ff, TRY_LEAVE, TryCatch #3 {all -> 0x00ff, blocks: (B:25:0x0096, B:29:0x00b9, B:31:0x00c1, B:33:0x00cb, B:37:0x00f3), top: B:52:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0024 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00ea -> B:52:0x0096). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, R, C extends SendChannel<? super R>> Object mapNotNullTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$mapNotNullTo$3 channelsKt__Channels_commonKt$mapNotNullTo$3;
        Object coroutine_suspended;
        ?? r2;
        ReceiveChannel<? extends E> receiveChannel2;
        Object obj;
        Object obj2;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th;
        ChannelIterator<? extends E> channelIterator;
        ReceiveChannel<? extends E> receiveChannel4;
        Object hasNext;
        Object obj3;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$mapNotNullTo$3) {
                channelsKt__Channels_commonKt$mapNotNullTo$3 = (ChannelsKt__Channels_commonKt$mapNotNullTo$3) continuation;
                int i = channelsKt__Channels_commonKt$mapNotNullTo$3.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$mapNotNullTo$3.label = i - Integer.MIN_VALUE;
                    Object obj4 = channelsKt__Channels_commonKt$mapNotNullTo$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    r2 = channelsKt__Channels_commonKt$mapNotNullTo$3.label;
                    if (r2 == 0) {
                        try {
                            if (r2 == 1) {
                                channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$mapNotNullTo$3.L$7;
                                receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$mapNotNullTo$3.L$6;
                                th = (Throwable) channelsKt__Channels_commonKt$mapNotNullTo$3.L$5;
                                receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$mapNotNullTo$3.L$4;
                                receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$mapNotNullTo$3.L$3;
                                function1 = (Function1) channelsKt__Channels_commonKt$mapNotNullTo$3.L$2;
                                obj3 = (SendChannel) channelsKt__Channels_commonKt$mapNotNullTo$3.L$1;
                                receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$mapNotNullTo$3.L$0;
                                ResultKt.throwOnFailure(obj4);
                                obj2 = coroutine_suspended;
                                if (!((Boolean) obj4).booleanValue()) {
                                }
                            } else if (r2 == 2) {
                                Object obj5 = channelsKt__Channels_commonKt$mapNotNullTo$3.L$10;
                                Object obj6 = channelsKt__Channels_commonKt$mapNotNullTo$3.L$9;
                                Object obj7 = channelsKt__Channels_commonKt$mapNotNullTo$3.L$8;
                                channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$mapNotNullTo$3.L$7;
                                receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$mapNotNullTo$3.L$6;
                                th = (Throwable) channelsKt__Channels_commonKt$mapNotNullTo$3.L$5;
                                receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$mapNotNullTo$3.L$4;
                                receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$mapNotNullTo$3.L$3;
                                function1 = (Function1) channelsKt__Channels_commonKt$mapNotNullTo$3.L$2;
                                obj3 = (SendChannel) channelsKt__Channels_commonKt$mapNotNullTo$3.L$1;
                                receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$mapNotNullTo$3.L$0;
                                ResultKt.throwOnFailure(obj4);
                                obj2 = coroutine_suspended;
                                obj = obj3;
                                try {
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$0 = receiveChannel;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$1 = obj;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$2 = function1;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$3 = receiveChannel2;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$4 = receiveChannel4;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$5 = th;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$6 = receiveChannel3;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$7 = channelIterator;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.label = 1;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapNotNullTo$3);
                                    if (hasNext == obj2) {
                                        return obj2;
                                    }
                                    receiveChannel = receiveChannel;
                                    channelIterator = channelIterator;
                                    obj2 = obj2;
                                    obj3 = obj;
                                    receiveChannel3 = receiveChannel3;
                                    function1 = function1;
                                    th = th;
                                    receiveChannel2 = receiveChannel2;
                                    obj4 = hasNext;
                                    if (!((Boolean) obj4).booleanValue()) {
                                        Unit unit = Unit.INSTANCE;
                                        return obj3;
                                    }
                                    Object obj8 = (Object) channelIterator.next();
                                    Object invoke = function1.invoke(obj8);
                                    if (invoke != null) {
                                        channelsKt__Channels_commonKt$mapNotNullTo$3.L$0 = receiveChannel;
                                        channelsKt__Channels_commonKt$mapNotNullTo$3.L$1 = obj3;
                                        channelsKt__Channels_commonKt$mapNotNullTo$3.L$2 = function1;
                                        channelsKt__Channels_commonKt$mapNotNullTo$3.L$3 = receiveChannel2;
                                        channelsKt__Channels_commonKt$mapNotNullTo$3.L$4 = receiveChannel4;
                                        channelsKt__Channels_commonKt$mapNotNullTo$3.L$5 = th;
                                        channelsKt__Channels_commonKt$mapNotNullTo$3.L$6 = receiveChannel3;
                                        channelsKt__Channels_commonKt$mapNotNullTo$3.L$7 = channelIterator;
                                        channelsKt__Channels_commonKt$mapNotNullTo$3.L$8 = obj8;
                                        channelsKt__Channels_commonKt$mapNotNullTo$3.L$9 = obj8;
                                        channelsKt__Channels_commonKt$mapNotNullTo$3.L$10 = invoke;
                                        channelsKt__Channels_commonKt$mapNotNullTo$3.label = 2;
                                        if (((SendChannel) obj3).send(invoke, channelsKt__Channels_commonKt$mapNotNullTo$3) == obj2) {
                                            return obj2;
                                        }
                                    }
                                    obj = obj3;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$0 = receiveChannel;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$1 = obj;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$2 = function1;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$3 = receiveChannel2;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$4 = receiveChannel4;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$5 = th;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$6 = receiveChannel3;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.L$7 = channelIterator;
                                    channelsKt__Channels_commonKt$mapNotNullTo$3.label = 1;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapNotNullTo$3);
                                    if (hasNext == obj2) {
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel4 = r2;
                        }
                    } else {
                        ResultKt.throwOnFailure(obj4);
                        th = null;
                        try {
                            channelIterator = receiveChannel.iterator();
                            receiveChannel3 = receiveChannel;
                            obj2 = coroutine_suspended;
                            receiveChannel2 = receiveChannel3;
                            receiveChannel4 = receiveChannel2;
                            obj = c;
                            channelsKt__Channels_commonKt$mapNotNullTo$3.L$0 = receiveChannel;
                            channelsKt__Channels_commonKt$mapNotNullTo$3.L$1 = obj;
                            channelsKt__Channels_commonKt$mapNotNullTo$3.L$2 = function1;
                            channelsKt__Channels_commonKt$mapNotNullTo$3.L$3 = receiveChannel2;
                            channelsKt__Channels_commonKt$mapNotNullTo$3.L$4 = receiveChannel4;
                            channelsKt__Channels_commonKt$mapNotNullTo$3.L$5 = th;
                            channelsKt__Channels_commonKt$mapNotNullTo$3.L$6 = receiveChannel3;
                            channelsKt__Channels_commonKt$mapNotNullTo$3.L$7 = channelIterator;
                            channelsKt__Channels_commonKt$mapNotNullTo$3.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapNotNullTo$3);
                            if (hasNext == obj2) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            receiveChannel4 = receiveChannel;
                        }
                    }
                    throw th;
                }
            }
            throw th;
        } finally {
            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(receiveChannel4, th);
            InlineMarker.finallyEnd(1);
        }
        channelsKt__Channels_commonKt$mapNotNullTo$3 = new ChannelsKt__Channels_commonKt$mapNotNullTo$3(continuation);
        Object obj42 = channelsKt__Channels_commonKt$mapNotNullTo$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = channelsKt__Channels_commonKt$mapNotNullTo$3.label;
        if (r2 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:12:0x0045, B:20:0x006c, B:24:0x008a, B:26:0x0092, B:27:0x00a1), top: B:36:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a1 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:12:0x0045, B:20:0x006c, B:24:0x008a, B:26:0x0092, B:27:0x00a1), top: B:36:0x0045 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0085 -> B:24:0x008a). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, R, C extends Collection<? super R>> Object mapTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$mapTo$1 channelsKt__Channels_commonKt$mapTo$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Function1<? super E, ? extends R> function12;
        ReceiveChannel<? extends E> receiveChannel5;
        Object obj;
        C c2;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$mapTo$1) {
            channelsKt__Channels_commonKt$mapTo$1 = (ChannelsKt__Channels_commonKt$mapTo$1) continuation;
            int i2 = channelsKt__Channels_commonKt$mapTo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$mapTo$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$mapTo$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$mapTo$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    th2 = null;
                    try {
                        receiveChannel5 = receiveChannel;
                        obj = coroutine_suspended;
                        receiveChannel4 = receiveChannel5;
                        function12 = function1;
                        channelIterator = receiveChannel.iterator();
                        receiveChannel2 = receiveChannel4;
                        c2 = c;
                        receiveChannel3 = receiveChannel2;
                        channelsKt__Channels_commonKt$mapTo$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$mapTo$1.L$1 = c2;
                        channelsKt__Channels_commonKt$mapTo$1.L$2 = function12;
                        channelsKt__Channels_commonKt$mapTo$1.L$3 = receiveChannel4;
                        channelsKt__Channels_commonKt$mapTo$1.L$4 = receiveChannel2;
                        channelsKt__Channels_commonKt$mapTo$1.L$5 = th2;
                        channelsKt__Channels_commonKt$mapTo$1.L$6 = receiveChannel5;
                        channelsKt__Channels_commonKt$mapTo$1.L$7 = channelIterator;
                        channelsKt__Channels_commonKt$mapTo$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapTo$1);
                        if (hasNext != obj) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$mapTo$1.L$7;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$mapTo$1.L$6;
                    th2 = (Throwable) channelsKt__Channels_commonKt$mapTo$1.L$5;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$mapTo$1.L$4;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$mapTo$1.L$3;
                    Function1<? super E, ? extends R> function13 = (Function1) channelsKt__Channels_commonKt$mapTo$1.L$2;
                    Collection collection = (Collection) channelsKt__Channels_commonKt$mapTo$1.L$1;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$mapTo$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        Collection collection2 = collection;
                        if (!((Boolean) obj2).booleanValue()) {
                            collection2.add(function13.invoke((Object) channelIterator3.next()));
                            function12 = function13;
                            channelIterator = channelIterator3;
                            c2 = collection2;
                            channelsKt__Channels_commonKt$mapTo$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$mapTo$1.L$1 = c2;
                            channelsKt__Channels_commonKt$mapTo$1.L$2 = function12;
                            channelsKt__Channels_commonKt$mapTo$1.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$mapTo$1.L$4 = receiveChannel2;
                            channelsKt__Channels_commonKt$mapTo$1.L$5 = th2;
                            channelsKt__Channels_commonKt$mapTo$1.L$6 = receiveChannel5;
                            channelsKt__Channels_commonKt$mapTo$1.L$7 = channelIterator;
                            channelsKt__Channels_commonKt$mapTo$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$mapTo$1);
                            if (hasNext != obj) {
                                return obj;
                            }
                            function13 = function12;
                            obj2 = hasNext;
                            obj = obj;
                            receiveChannel5 = receiveChannel5;
                            channelIterator3 = channelIterator;
                            collection2 = c2;
                            if (!((Boolean) obj2).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                return collection2;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(1);
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            InlineMarker.finallyEnd(1);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$mapTo$1 = new ChannelsKt__Channels_commonKt$mapTo$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$mapTo$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$mapTo$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b6 A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:13:0x004c, B:19:0x007c, B:28:0x00ae, B:30:0x00b6, B:33:0x00db), top: B:42:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00db A[Catch: all -> 0x0083, TRY_LEAVE, TryCatch #0 {all -> 0x0083, blocks: (B:13:0x004c, B:19:0x007c, B:28:0x00ae, B:30:0x00b6, B:33:0x00db), top: B:42:0x0022 }] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlinx.coroutines.channels.ReceiveChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00d8 -> B:15:0x0050). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, R, C extends SendChannel<? super R>> Object mapTo(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super C> continuation) {
        ChannelsKt__Channels_commonKt$mapTo$3 channelsKt__Channels_commonKt$mapTo$3;
        Object coroutine_suspended;
        Throwable th;
        Throwable th2;
        Object obj;
        ReceiveChannel receiveChannel2;
        ChannelIterator channelIterator;
        ReceiveChannel receiveChannel3;
        SendChannel sendChannel;
        Function1<? super E, ? extends R> function12;
        ReceiveChannel receiveChannel4;
        C c2;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$mapTo$3) {
                channelsKt__Channels_commonKt$mapTo$3 = (ChannelsKt__Channels_commonKt$mapTo$3) continuation;
                int i = channelsKt__Channels_commonKt$mapTo$3.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$mapTo$3.label = i - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$mapTo$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    receiveChannel = channelsKt__Channels_commonKt$mapTo$3.label;
                    if (receiveChannel != 0) {
                        ResultKt.throwOnFailure(obj2);
                        th2 = null;
                        try {
                            channelIterator = receiveChannel.iterator();
                            receiveChannel4 = receiveChannel;
                            receiveChannel3 = receiveChannel4;
                            c2 = c;
                            function12 = function1;
                            receiveChannel2 = receiveChannel3;
                            receiveChannel = receiveChannel;
                            channelsKt__Channels_commonKt$mapTo$3.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$mapTo$3.L$1 = c2;
                            channelsKt__Channels_commonKt$mapTo$3.L$2 = function12;
                            channelsKt__Channels_commonKt$mapTo$3.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$mapTo$3.L$4 = receiveChannel;
                            channelsKt__Channels_commonKt$mapTo$3.L$5 = th2;
                            channelsKt__Channels_commonKt$mapTo$3.L$6 = receiveChannel2;
                            channelsKt__Channels_commonKt$mapTo$3.L$7 = channelIterator;
                            channelsKt__Channels_commonKt$mapTo$3.label = 1;
                            obj = channelIterator.hasNext(channelsKt__Channels_commonKt$mapTo$3);
                            if (obj == coroutine_suspended) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                throw th;
                            } finally {
                                InlineMarker.finallyStart(1);
                                ChannelsKt.cancelConsumed(receiveChannel, th);
                                InlineMarker.finallyEnd(1);
                            }
                        }
                    } else if (receiveChannel == 1) {
                        channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$mapTo$3.L$7;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$mapTo$3.L$6;
                        th2 = (Throwable) channelsKt__Channels_commonKt$mapTo$3.L$5;
                        ReceiveChannel receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$mapTo$3.L$4;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$mapTo$3.L$3;
                        function12 = (Function1) channelsKt__Channels_commonKt$mapTo$3.L$2;
                        SendChannel sendChannel2 = (SendChannel) channelsKt__Channels_commonKt$mapTo$3.L$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$mapTo$3.L$0;
                        ResultKt.throwOnFailure(obj2);
                        obj = obj2;
                        receiveChannel = receiveChannel5;
                        sendChannel = sendChannel2;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    } else if (receiveChannel == 2) {
                        Object obj3 = channelsKt__Channels_commonKt$mapTo$3.L$9;
                        Object obj4 = channelsKt__Channels_commonKt$mapTo$3.L$8;
                        channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$mapTo$3.L$7;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$mapTo$3.L$6;
                        th2 = (Throwable) channelsKt__Channels_commonKt$mapTo$3.L$5;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$mapTo$3.L$4;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$mapTo$3.L$3;
                        function12 = (Function1) channelsKt__Channels_commonKt$mapTo$3.L$2;
                        ?? r7 = (SendChannel) channelsKt__Channels_commonKt$mapTo$3.L$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$mapTo$3.L$0;
                        ResultKt.throwOnFailure(obj2);
                        ReceiveChannel<? extends E> receiveChannel7 = receiveChannel6;
                        C c3 = r7;
                        c2 = c3;
                        receiveChannel = receiveChannel7;
                        channelsKt__Channels_commonKt$mapTo$3.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$mapTo$3.L$1 = c2;
                        channelsKt__Channels_commonKt$mapTo$3.L$2 = function12;
                        channelsKt__Channels_commonKt$mapTo$3.L$3 = receiveChannel4;
                        channelsKt__Channels_commonKt$mapTo$3.L$4 = receiveChannel;
                        channelsKt__Channels_commonKt$mapTo$3.L$5 = th2;
                        channelsKt__Channels_commonKt$mapTo$3.L$6 = receiveChannel2;
                        channelsKt__Channels_commonKt$mapTo$3.L$7 = channelIterator;
                        channelsKt__Channels_commonKt$mapTo$3.label = 1;
                        obj = channelIterator.hasNext(channelsKt__Channels_commonKt$mapTo$3);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel = receiveChannel;
                        channelIterator = channelIterator;
                        sendChannel = c2;
                        if (!((Boolean) obj).booleanValue()) {
                            Object obj5 = (Object) channelIterator.next();
                            Object invoke = function12.invoke(obj5);
                            channelsKt__Channels_commonKt$mapTo$3.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$mapTo$3.L$1 = sendChannel;
                            channelsKt__Channels_commonKt$mapTo$3.L$2 = function12;
                            channelsKt__Channels_commonKt$mapTo$3.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$mapTo$3.L$4 = receiveChannel;
                            channelsKt__Channels_commonKt$mapTo$3.L$5 = th2;
                            channelsKt__Channels_commonKt$mapTo$3.L$6 = receiveChannel2;
                            channelsKt__Channels_commonKt$mapTo$3.L$7 = channelIterator;
                            channelsKt__Channels_commonKt$mapTo$3.L$8 = obj5;
                            channelsKt__Channels_commonKt$mapTo$3.L$9 = obj5;
                            channelsKt__Channels_commonKt$mapTo$3.label = 2;
                            Object send = sendChannel.send(invoke, channelsKt__Channels_commonKt$mapTo$3);
                            receiveChannel7 = receiveChannel;
                            c3 = sendChannel;
                            if (send == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            c2 = c3;
                            receiveChannel = receiveChannel7;
                            channelsKt__Channels_commonKt$mapTo$3.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$mapTo$3.L$1 = c2;
                            channelsKt__Channels_commonKt$mapTo$3.L$2 = function12;
                            channelsKt__Channels_commonKt$mapTo$3.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$mapTo$3.L$4 = receiveChannel;
                            channelsKt__Channels_commonKt$mapTo$3.L$5 = th2;
                            channelsKt__Channels_commonKt$mapTo$3.L$6 = receiveChannel2;
                            channelsKt__Channels_commonKt$mapTo$3.L$7 = channelIterator;
                            channelsKt__Channels_commonKt$mapTo$3.label = 1;
                            obj = channelIterator.hasNext(channelsKt__Channels_commonKt$mapTo$3);
                            if (obj == coroutine_suspended) {
                            }
                        } else {
                            Unit unit = Unit.INSTANCE;
                            return sendChannel;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            if (receiveChannel != 0) {
            }
        } catch (Throwable th4) {
            th = th4;
        }
        channelsKt__Channels_commonKt$mapTo$3 = new ChannelsKt__Channels_commonKt$mapTo$3(continuation);
        Object obj22 = channelsKt__Channels_commonKt$mapTo$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        receiveChannel = channelsKt__Channels_commonKt$mapTo$3.label;
    }

    public static /* synthetic */ ReceiveChannel withIndex$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.withIndex(receiveChannel, coroutineContext);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E> ReceiveChannel<IndexedValue<E>> withIndex(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$withIndex$1(receiveChannel, null), 6, null);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E> ReceiveChannel<E> distinct(@NotNull ReceiveChannel<? extends E> receiveChannel) {
        ReceiveChannel<E> distinctBy$default;
        distinctBy$default = distinctBy$default(receiveChannel, null, new ChannelsKt__Channels_commonKt$distinct$1(null), 1, null);
        return distinctBy$default;
    }

    public static /* synthetic */ ReceiveChannel distinctBy$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.distinctBy(receiveChannel, coroutineContext, function2);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E, K> ReceiveChannel<E> distinctBy(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super K>, ? extends Object> function2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumes(receiveChannel), new ChannelsKt__Channels_commonKt$distinctBy$1(receiveChannel, function2, null), 6, null);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    public static final <E> Object toMutableSet(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super Set<E>> continuation) {
        return ChannelsKt.toCollection(receiveChannel, new LinkedHashSet(), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c A[Catch: all -> 0x00bf, TryCatch #3 {all -> 0x00bf, blocks: (B:21:0x0069, B:25:0x0084, B:27:0x008c, B:29:0x009c, B:33:0x00af), top: B:49:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00af A[Catch: all -> 0x00bf, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x00bf, blocks: (B:21:0x0069, B:25:0x0084, B:27:0x008c, B:29:0x009c, B:33:0x00af), top: B:49:0x0069 }] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, boolean] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0080 -> B:25:0x0084). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object all(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Boolean> continuation) {
        ChannelsKt__Channels_commonKt$all$1 channelsKt__Channels_commonKt$all$1;
        Object coroutine_suspended;
        int i;
        ?? r3;
        Function1<? super E, Boolean> function12;
        ReceiveChannel<? extends E> receiveChannel2;
        ChannelIterator<? extends E> channelIterator;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$all$1) {
                channelsKt__Channels_commonKt$all$1 = (ChannelsKt__Channels_commonKt$all$1) continuation;
                int i2 = channelsKt__Channels_commonKt$all$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$all$1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$all$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$all$1.label;
                    r3 = 1;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        th = null;
                        try {
                            receiveChannel3 = receiveChannel;
                            obj = coroutine_suspended;
                            receiveChannel5 = receiveChannel3;
                            function12 = function1;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel2 = receiveChannel5;
                            receiveChannel4 = receiveChannel2;
                            channelsKt__Channels_commonKt$all$1.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$all$1.L$1 = function12;
                            channelsKt__Channels_commonKt$all$1.L$2 = receiveChannel5;
                            channelsKt__Channels_commonKt$all$1.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$all$1.L$4 = th;
                            channelsKt__Channels_commonKt$all$1.L$5 = receiveChannel3;
                            channelsKt__Channels_commonKt$all$1.L$6 = channelIterator;
                            channelsKt__Channels_commonKt$all$1.label = r3 == true ? 1 : 0;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$all$1);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            receiveChannel4 = receiveChannel;
                        }
                    } else if (i == r3) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$all$1.L$6;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$all$1.L$5;
                        th = (Throwable) channelsKt__Channels_commonKt$all$1.L$4;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$all$1.L$3;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$all$1.L$2;
                        Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$all$1.L$1;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$all$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel4 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            if (!((Boolean) obj2).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                InlineMarker.finallyStart(r3);
                                ChannelsKt.cancelConsumed(receiveChannel4, th);
                                InlineMarker.finallyEnd(r3);
                                return Boxing.boxBoolean(r3);
                            } else if (!function13.invoke((Object) channelIterator3.next()).booleanValue()) {
                                int i3 = 2;
                                return Boxing.boxBoolean(false);
                            } else {
                                function12 = function13;
                                channelIterator = channelIterator3;
                                try {
                                    channelsKt__Channels_commonKt$all$1.L$0 = receiveChannel2;
                                    channelsKt__Channels_commonKt$all$1.L$1 = function12;
                                    channelsKt__Channels_commonKt$all$1.L$2 = receiveChannel5;
                                    channelsKt__Channels_commonKt$all$1.L$3 = receiveChannel4;
                                    channelsKt__Channels_commonKt$all$1.L$4 = th;
                                    channelsKt__Channels_commonKt$all$1.L$5 = receiveChannel3;
                                    channelsKt__Channels_commonKt$all$1.L$6 = channelIterator;
                                    channelsKt__Channels_commonKt$all$1.label = r3 == true ? 1 : 0;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$all$1);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    function13 = function12;
                                    obj2 = hasNext;
                                    obj = obj;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj2).booleanValue()) {
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            receiveChannel4 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } finally {
            InlineMarker.finallyStart(r3);
            ChannelsKt.cancelConsumed(receiveChannel4, th);
            InlineMarker.finallyEnd(r3);
        }
        channelsKt__Channels_commonKt$all$1 = new ChannelsKt__Channels_commonKt$all$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$all$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$all$1.label;
        r3 = 1;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object any(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super Boolean> continuation) {
        ChannelsKt__Channels_commonKt$any$1 channelsKt__Channels_commonKt$any$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        Throwable th2;
        if (continuation instanceof ChannelsKt__Channels_commonKt$any$1) {
            channelsKt__Channels_commonKt$any$1 = (ChannelsKt__Channels_commonKt$any$1) continuation;
            int i2 = channelsKt__Channels_commonKt$any$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$any$1.label = i2 - Integer.MIN_VALUE;
                Object obj = channelsKt__Channels_commonKt$any$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$any$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        ChannelIterator<? extends E> it2 = receiveChannel.iterator();
                        channelsKt__Channels_commonKt$any$1.L$0 = receiveChannel;
                        channelsKt__Channels_commonKt$any$1.L$1 = receiveChannel;
                        channelsKt__Channels_commonKt$any$1.L$2 = null;
                        channelsKt__Channels_commonKt$any$1.L$3 = receiveChannel;
                        channelsKt__Channels_commonKt$any$1.label = 1;
                        Object hasNext = it2.hasNext(channelsKt__Channels_commonKt$any$1);
                        if (hasNext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        th2 = null;
                        obj = hasNext;
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                } else if (i == 1) {
                    ReceiveChannel receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$any$1.L$3;
                    th2 = (Throwable) channelsKt__Channels_commonKt$any$1.L$2;
                    ReceiveChannel<? extends E> receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$any$1.L$1;
                    ReceiveChannel receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$any$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        receiveChannel = receiveChannel3;
                    } catch (Throwable th4) {
                        th = th4;
                        receiveChannel = receiveChannel3;
                        try {
                            throw th;
                        } finally {
                            ChannelsKt.cancelConsumed(receiveChannel, th);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
            }
        }
        channelsKt__Channels_commonKt$any$1 = new ChannelsKt__Channels_commonKt$any$1(continuation);
        Object obj2 = channelsKt__Channels_commonKt$any$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$any$1.label;
        if (i != 0) {
        }
        return obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c A[Catch: all -> 0x00bf, TryCatch #3 {all -> 0x00bf, blocks: (B:21:0x0069, B:25:0x0084, B:27:0x008c, B:29:0x009c, B:33:0x00ae), top: B:49:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ae A[Catch: all -> 0x00bf, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x00bf, blocks: (B:21:0x0069, B:25:0x0084, B:27:0x008c, B:29:0x009c, B:33:0x00ae), top: B:49:0x0069 }] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, boolean] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0080 -> B:25:0x0084). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object any(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Boolean> continuation) {
        ChannelsKt__Channels_commonKt$any$3 channelsKt__Channels_commonKt$any$3;
        Object coroutine_suspended;
        int i;
        ?? r3;
        Function1<? super E, Boolean> function12;
        ReceiveChannel<? extends E> receiveChannel2;
        ChannelIterator<? extends E> channelIterator;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$any$3) {
                channelsKt__Channels_commonKt$any$3 = (ChannelsKt__Channels_commonKt$any$3) continuation;
                int i2 = channelsKt__Channels_commonKt$any$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$any$3.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$any$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$any$3.label;
                    r3 = 1;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        th = null;
                        try {
                            receiveChannel3 = receiveChannel;
                            obj = coroutine_suspended;
                            receiveChannel5 = receiveChannel3;
                            function12 = function1;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel2 = receiveChannel5;
                            receiveChannel4 = receiveChannel2;
                            channelsKt__Channels_commonKt$any$3.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$any$3.L$1 = function12;
                            channelsKt__Channels_commonKt$any$3.L$2 = receiveChannel5;
                            channelsKt__Channels_commonKt$any$3.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$any$3.L$4 = th;
                            channelsKt__Channels_commonKt$any$3.L$5 = receiveChannel3;
                            channelsKt__Channels_commonKt$any$3.L$6 = channelIterator;
                            channelsKt__Channels_commonKt$any$3.label = r3 == true ? 1 : 0;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$any$3);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            receiveChannel4 = receiveChannel;
                        }
                    } else if (i == r3) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$any$3.L$6;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$any$3.L$5;
                        th = (Throwable) channelsKt__Channels_commonKt$any$3.L$4;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$any$3.L$3;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$any$3.L$2;
                        Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$any$3.L$1;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$any$3.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel4 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            if (!((Boolean) obj2).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                InlineMarker.finallyStart(r3);
                                ChannelsKt.cancelConsumed(receiveChannel4, th);
                                InlineMarker.finallyEnd(r3);
                                return Boxing.boxBoolean(false);
                            } else if (function13.invoke((Object) channelIterator3.next()).booleanValue()) {
                                int i3 = 2;
                                return Boxing.boxBoolean(r3);
                            } else {
                                function12 = function13;
                                channelIterator = channelIterator3;
                                try {
                                    channelsKt__Channels_commonKt$any$3.L$0 = receiveChannel2;
                                    channelsKt__Channels_commonKt$any$3.L$1 = function12;
                                    channelsKt__Channels_commonKt$any$3.L$2 = receiveChannel5;
                                    channelsKt__Channels_commonKt$any$3.L$3 = receiveChannel4;
                                    channelsKt__Channels_commonKt$any$3.L$4 = th;
                                    channelsKt__Channels_commonKt$any$3.L$5 = receiveChannel3;
                                    channelsKt__Channels_commonKt$any$3.L$6 = channelIterator;
                                    channelsKt__Channels_commonKt$any$3.label = r3 == true ? 1 : 0;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$any$3);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    function13 = function12;
                                    obj2 = hasNext;
                                    obj = obj;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj2).booleanValue()) {
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            receiveChannel4 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } finally {
            InlineMarker.finallyStart(r3);
            ChannelsKt.cancelConsumed(receiveChannel4, th);
            InlineMarker.finallyEnd(r3);
        }
        channelsKt__Channels_commonKt$any$3 = new ChannelsKt__Channels_commonKt$any$3(continuation);
        Object obj22 = channelsKt__Channels_commonKt$any$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$any$3.label;
        r3 = 1;
        if (i != 0) {
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091 A[Catch: all -> 0x00a7, TryCatch #0 {all -> 0x00a7, blocks: (B:21:0x006f, B:25:0x0089, B:27:0x0091, B:28:0x009b), top: B:38:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b A[Catch: all -> 0x00a7, TRY_LEAVE, TryCatch #0 {all -> 0x00a7, blocks: (B:21:0x006f, B:25:0x0089, B:27:0x0091, B:28:0x009b), top: B:38:0x0089 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0086 -> B:38:0x0089). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object count(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super Integer> continuation) {
        ChannelsKt__Channels_commonKt$count$1 channelsKt__Channels_commonKt$count$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        Ref.IntRef intRef;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$count$1) {
                channelsKt__Channels_commonKt$count$1 = (ChannelsKt__Channels_commonKt$count$1) continuation;
                int i2 = channelsKt__Channels_commonKt$count$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$count$1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$count$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$count$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        Ref.IntRef intRef2 = new Ref.IntRef();
                        intRef2.element = 0;
                        th2 = null;
                        try {
                            receiveChannel3 = receiveChannel;
                            intRef = intRef2;
                            obj = coroutine_suspended;
                            receiveChannel5 = receiveChannel3;
                            receiveChannel4 = receiveChannel5;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel2 = receiveChannel4;
                            channelsKt__Channels_commonKt$count$1.L$0 = receiveChannel5;
                            channelsKt__Channels_commonKt$count$1.L$1 = intRef;
                            channelsKt__Channels_commonKt$count$1.L$2 = receiveChannel4;
                            channelsKt__Channels_commonKt$count$1.L$3 = receiveChannel2;
                            channelsKt__Channels_commonKt$count$1.L$4 = th2;
                            channelsKt__Channels_commonKt$count$1.L$5 = receiveChannel3;
                            channelsKt__Channels_commonKt$count$1.L$6 = channelIterator;
                            channelsKt__Channels_commonKt$count$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$count$1);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$count$1.L$6;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$count$1.L$5;
                        th2 = (Throwable) channelsKt__Channels_commonKt$count$1.L$4;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$count$1.L$3;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$count$1.L$2;
                        intRef = (Ref.IntRef) channelsKt__Channels_commonKt$count$1.L$1;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$count$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel2 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            try {
                                if (!((Boolean) obj2).booleanValue()) {
                                    channelIterator3.next();
                                    intRef.element++;
                                    channelIterator = channelIterator3;
                                    channelsKt__Channels_commonKt$count$1.L$0 = receiveChannel5;
                                    channelsKt__Channels_commonKt$count$1.L$1 = intRef;
                                    channelsKt__Channels_commonKt$count$1.L$2 = receiveChannel4;
                                    channelsKt__Channels_commonKt$count$1.L$3 = receiveChannel2;
                                    channelsKt__Channels_commonKt$count$1.L$4 = th2;
                                    channelsKt__Channels_commonKt$count$1.L$5 = receiveChannel3;
                                    channelsKt__Channels_commonKt$count$1.L$6 = channelIterator;
                                    channelsKt__Channels_commonKt$count$1.label = 1;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$count$1);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    receiveChannel5 = receiveChannel5;
                                    obj2 = hasNext;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj2).booleanValue()) {
                                        Unit unit = Unit.INSTANCE;
                                        ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                        return Boxing.boxInt(intRef.element);
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            receiveChannel2 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } catch (Throwable th6) {
            ChannelsKt.cancelConsumed(receiveChannel2, th);
            throw th6;
        }
        channelsKt__Channels_commonKt$count$1 = new ChannelsKt__Channels_commonKt$count$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$count$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$count$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009b A[Catch: all -> 0x00c7, TryCatch #0 {all -> 0x00c7, blocks: (B:21:0x0074, B:25:0x0093, B:27:0x009b, B:29:0x00ab, B:31:0x00b5), top: B:41:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b5 A[Catch: all -> 0x00c7, TRY_LEAVE, TryCatch #0 {all -> 0x00c7, blocks: (B:21:0x0074, B:25:0x0093, B:27:0x009b, B:29:0x00ab, B:31:0x00b5), top: B:41:0x0074 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008d -> B:25:0x0093). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object count(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Integer> continuation) {
        ChannelsKt__Channels_commonKt$count$3 channelsKt__Channels_commonKt$count$3;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        Function1<? super E, Boolean> function12;
        ReceiveChannel<? extends E> receiveChannel3;
        ChannelIterator<? extends E> channelIterator;
        Ref.IntRef intRef;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel5;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$count$3) {
                channelsKt__Channels_commonKt$count$3 = (ChannelsKt__Channels_commonKt$count$3) continuation;
                int i2 = channelsKt__Channels_commonKt$count$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$count$3.label = i2 - Integer.MIN_VALUE;
                    Object obj = channelsKt__Channels_commonKt$count$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$count$3.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        Ref.IntRef intRef2 = new Ref.IntRef();
                        intRef2.element = 0;
                        th2 = null;
                        try {
                            receiveChannel4 = receiveChannel;
                            intRef = intRef2;
                            coroutine_suspended = coroutine_suspended;
                            receiveChannel5 = receiveChannel4;
                            function12 = function1;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel3 = receiveChannel5;
                            receiveChannel2 = receiveChannel3;
                            channelsKt__Channels_commonKt$count$3.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$count$3.L$1 = function12;
                            channelsKt__Channels_commonKt$count$3.L$2 = intRef;
                            channelsKt__Channels_commonKt$count$3.L$3 = receiveChannel5;
                            channelsKt__Channels_commonKt$count$3.L$4 = receiveChannel2;
                            channelsKt__Channels_commonKt$count$3.L$5 = th2;
                            channelsKt__Channels_commonKt$count$3.L$6 = receiveChannel4;
                            channelsKt__Channels_commonKt$count$3.L$7 = channelIterator;
                            channelsKt__Channels_commonKt$count$3.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$count$3);
                            if (hasNext != coroutine_suspended) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$count$3.L$7;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$count$3.L$6;
                        th2 = (Throwable) channelsKt__Channels_commonKt$count$3.L$5;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$count$3.L$4;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$count$3.L$3;
                        intRef = (Ref.IntRef) channelsKt__Channels_commonKt$count$3.L$2;
                        Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$count$3.L$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$count$3.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            receiveChannel2 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            if (!((Boolean) obj).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                InlineMarker.finallyStart(1);
                                ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                InlineMarker.finallyEnd(1);
                                return Boxing.boxInt(intRef.element);
                            }
                            try {
                                if (function13.invoke((Object) channelIterator3.next()).booleanValue()) {
                                    intRef.element++;
                                }
                                channelsKt__Channels_commonKt$count$3.L$0 = receiveChannel3;
                                channelsKt__Channels_commonKt$count$3.L$1 = function12;
                                channelsKt__Channels_commonKt$count$3.L$2 = intRef;
                                channelsKt__Channels_commonKt$count$3.L$3 = receiveChannel5;
                                channelsKt__Channels_commonKt$count$3.L$4 = receiveChannel2;
                                channelsKt__Channels_commonKt$count$3.L$5 = th2;
                                channelsKt__Channels_commonKt$count$3.L$6 = receiveChannel4;
                                channelsKt__Channels_commonKt$count$3.L$7 = channelIterator;
                                channelsKt__Channels_commonKt$count$3.label = 1;
                                hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$count$3);
                                if (hasNext != coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                function13 = function12;
                                obj = hasNext;
                                receiveChannel4 = receiveChannel4;
                                receiveChannel5 = receiveChannel5;
                                coroutine_suspended = coroutine_suspended;
                                channelIterator3 = channelIterator;
                                if (!((Boolean) obj).booleanValue()) {
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                            function12 = function13;
                            channelIterator = channelIterator3;
                        } catch (Throwable th5) {
                            th = th5;
                            receiveChannel2 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } catch (Throwable th6) {
            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(receiveChannel2, th);
            InlineMarker.finallyEnd(1);
            throw th6;
        }
        channelsKt__Channels_commonKt$count$3 = new ChannelsKt__Channels_commonKt$count$3(continuation);
        Object obj2 = channelsKt__Channels_commonKt$count$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$count$3.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009e A[Catch: all -> 0x0052, TryCatch #1 {all -> 0x0052, blocks: (B:12:0x0047, B:20:0x0076, B:24:0x0096, B:26:0x009e, B:27:0x00ae), top: B:38:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #1 {all -> 0x0052, blocks: (B:12:0x0047, B:20:0x0076, B:24:0x0096, B:26:0x009e, B:27:0x00ae), top: B:38:0x0047 }] */
    /* JADX WARN: Type inference failed for: r14v6, types: [T, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0091 -> B:24:0x0096). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, R> Object fold(@NotNull ReceiveChannel<? extends E> receiveChannel, R r, @NotNull Function2<? super R, ? super E, ? extends R> function2, @NotNull Continuation<? super R> continuation) {
        ChannelsKt__Channels_commonKt$fold$1 channelsKt__Channels_commonKt$fold$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel3;
        Ref.ObjectRef objectRef;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Function2<? super R, ? super E, ? extends R> function22;
        ReceiveChannel<? extends E> receiveChannel5;
        Object obj2;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$fold$1) {
            channelsKt__Channels_commonKt$fold$1 = (ChannelsKt__Channels_commonKt$fold$1) continuation;
            int i2 = channelsKt__Channels_commonKt$fold$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$fold$1.label = i2 - Integer.MIN_VALUE;
                Object obj3 = channelsKt__Channels_commonKt$fold$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$fold$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj3);
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = r;
                    th2 = null;
                    try {
                        receiveChannel5 = receiveChannel;
                        objectRef = objectRef2;
                        obj2 = coroutine_suspended;
                        receiveChannel4 = receiveChannel5;
                        function22 = function2;
                        channelIterator = receiveChannel.iterator();
                        obj = r;
                        receiveChannel3 = receiveChannel4;
                        receiveChannel2 = receiveChannel3;
                        channelsKt__Channels_commonKt$fold$1.L$0 = receiveChannel3;
                        channelsKt__Channels_commonKt$fold$1.L$1 = obj;
                        channelsKt__Channels_commonKt$fold$1.L$2 = function22;
                        channelsKt__Channels_commonKt$fold$1.L$3 = objectRef;
                        channelsKt__Channels_commonKt$fold$1.L$4 = receiveChannel4;
                        channelsKt__Channels_commonKt$fold$1.L$5 = receiveChannel2;
                        channelsKt__Channels_commonKt$fold$1.L$6 = th2;
                        channelsKt__Channels_commonKt$fold$1.L$7 = receiveChannel5;
                        channelsKt__Channels_commonKt$fold$1.L$8 = channelIterator;
                        channelsKt__Channels_commonKt$fold$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$fold$1);
                        if (hasNext != obj2) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$fold$1.L$8;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$fold$1.L$7;
                    th2 = (Throwable) channelsKt__Channels_commonKt$fold$1.L$6;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$fold$1.L$5;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$fold$1.L$4;
                    objectRef = (Ref.ObjectRef) channelsKt__Channels_commonKt$fold$1.L$3;
                    Function2<? super R, ? super E, ? extends R> function23 = (Function2) channelsKt__Channels_commonKt$fold$1.L$2;
                    obj = channelsKt__Channels_commonKt$fold$1.L$1;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$fold$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj3);
                        obj2 = coroutine_suspended;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        if (!((Boolean) obj3).booleanValue()) {
                            objectRef.element = function23.invoke((Object) objectRef.element, (Object) channelIterator3.next());
                            function22 = function23;
                            channelIterator = channelIterator3;
                            channelsKt__Channels_commonKt$fold$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$fold$1.L$1 = obj;
                            channelsKt__Channels_commonKt$fold$1.L$2 = function22;
                            channelsKt__Channels_commonKt$fold$1.L$3 = objectRef;
                            channelsKt__Channels_commonKt$fold$1.L$4 = receiveChannel4;
                            channelsKt__Channels_commonKt$fold$1.L$5 = receiveChannel2;
                            channelsKt__Channels_commonKt$fold$1.L$6 = th2;
                            channelsKt__Channels_commonKt$fold$1.L$7 = receiveChannel5;
                            channelsKt__Channels_commonKt$fold$1.L$8 = channelIterator;
                            channelsKt__Channels_commonKt$fold$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$fold$1);
                            if (hasNext != obj2) {
                                return obj2;
                            }
                            function23 = function22;
                            obj3 = hasNext;
                            obj2 = obj2;
                            receiveChannel5 = receiveChannel5;
                            channelIterator3 = channelIterator;
                            if (!((Boolean) obj3).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                InlineMarker.finallyStart(1);
                                ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                InlineMarker.finallyEnd(1);
                                return objectRef.element;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } catch (Throwable th5) {
                            InlineMarker.finallyStart(1);
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            InlineMarker.finallyEnd(1);
                            throw th5;
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$fold$1 = new ChannelsKt__Channels_commonKt$fold$1(continuation);
        Object obj32 = channelsKt__Channels_commonKt$fold$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$fold$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b7 A[Catch: all -> 0x0062, TryCatch #1 {all -> 0x0062, blocks: (B:12:0x004d, B:20:0x0092, B:23:0x00af, B:25:0x00b7, B:26:0x00ce), top: B:38:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ce A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #1 {all -> 0x0062, blocks: (B:12:0x004d, B:20:0x0092, B:23:0x00af, B:25:0x00b7, B:26:0x00ce), top: B:38:0x004d }] */
    /* JADX WARN: Type inference failed for: r13v4, types: [T, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00ac -> B:23:0x00af). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, R> Object foldIndexed(@NotNull ReceiveChannel<? extends E> receiveChannel, R r, @NotNull Function3<? super Integer, ? super R, ? super E, ? extends R> function3, @NotNull Continuation<? super R> continuation) {
        ChannelsKt__Channels_commonKt$foldIndexed$1 channelsKt__Channels_commonKt$foldIndexed$1;
        Object coroutine_suspended;
        int i;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        Object obj;
        Object obj2;
        ReceiveChannel<? extends E> receiveChannel3;
        Ref.IntRef intRef;
        Ref.ObjectRef objectRef;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Object obj3;
        ChannelIterator<? extends E> channelIterator;
        Function3<? super Integer, ? super R, ? super E, ? extends R> function32;
        ReceiveChannel<? extends E> receiveChannel5;
        Object obj4;
        ChannelIterator<? extends E> channelIterator2;
        if (continuation instanceof ChannelsKt__Channels_commonKt$foldIndexed$1) {
            channelsKt__Channels_commonKt$foldIndexed$1 = (ChannelsKt__Channels_commonKt$foldIndexed$1) continuation;
            int i2 = channelsKt__Channels_commonKt$foldIndexed$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$foldIndexed$1.label = i2 - Integer.MIN_VALUE;
                Object obj5 = channelsKt__Channels_commonKt$foldIndexed$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$foldIndexed$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj5);
                    Ref.IntRef intRef2 = new Ref.IntRef();
                    intRef2.element = 0;
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    T t = r;
                    objectRef2.element = t;
                    th2 = null;
                    try {
                        receiveChannel3 = receiveChannel;
                        intRef = intRef2;
                        obj2 = coroutine_suspended;
                        objectRef = objectRef2;
                        channelIterator2 = receiveChannel.iterator();
                        receiveChannel5 = receiveChannel3;
                        receiveChannel4 = receiveChannel5;
                        receiveChannel2 = receiveChannel4;
                        function32 = function3;
                        obj4 = t;
                        channelsKt__Channels_commonKt$foldIndexed$1.L$0 = receiveChannel5;
                        channelsKt__Channels_commonKt$foldIndexed$1.L$1 = obj4;
                        channelsKt__Channels_commonKt$foldIndexed$1.L$2 = function32;
                        channelsKt__Channels_commonKt$foldIndexed$1.L$3 = intRef;
                        channelsKt__Channels_commonKt$foldIndexed$1.L$4 = objectRef;
                        channelsKt__Channels_commonKt$foldIndexed$1.L$5 = receiveChannel4;
                        channelsKt__Channels_commonKt$foldIndexed$1.L$6 = receiveChannel2;
                        channelsKt__Channels_commonKt$foldIndexed$1.L$7 = th2;
                        channelsKt__Channels_commonKt$foldIndexed$1.L$8 = receiveChannel3;
                        channelsKt__Channels_commonKt$foldIndexed$1.L$9 = channelIterator2;
                        channelsKt__Channels_commonKt$foldIndexed$1.label = 1;
                        obj = channelIterator2.hasNext(channelsKt__Channels_commonKt$foldIndexed$1);
                        channelIterator = channelIterator2;
                        obj3 = obj4;
                        if (obj == obj2) {
                        }
                        if (((Boolean) obj).booleanValue()) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator3 = (ChannelIterator) channelsKt__Channels_commonKt$foldIndexed$1.L$9;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$foldIndexed$1.L$8;
                    th2 = (Throwable) channelsKt__Channels_commonKt$foldIndexed$1.L$7;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$foldIndexed$1.L$6;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$foldIndexed$1.L$5;
                    objectRef = (Ref.ObjectRef) channelsKt__Channels_commonKt$foldIndexed$1.L$4;
                    intRef = (Ref.IntRef) channelsKt__Channels_commonKt$foldIndexed$1.L$3;
                    function32 = (Function3) channelsKt__Channels_commonKt$foldIndexed$1.L$2;
                    Object obj6 = channelsKt__Channels_commonKt$foldIndexed$1.L$1;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$foldIndexed$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj5);
                        obj = obj5;
                        obj2 = coroutine_suspended;
                        channelIterator = channelIterator3;
                        obj3 = obj6;
                        if (((Boolean) obj).booleanValue()) {
                            int i3 = intRef.element;
                            intRef.element = i3 + 1;
                            objectRef.element = function32.invoke(Boxing.boxInt(i3), (Object) objectRef.element, (Object) channelIterator.next());
                            channelIterator2 = channelIterator;
                            obj4 = obj3;
                            channelsKt__Channels_commonKt$foldIndexed$1.L$0 = receiveChannel5;
                            channelsKt__Channels_commonKt$foldIndexed$1.L$1 = obj4;
                            channelsKt__Channels_commonKt$foldIndexed$1.L$2 = function32;
                            channelsKt__Channels_commonKt$foldIndexed$1.L$3 = intRef;
                            channelsKt__Channels_commonKt$foldIndexed$1.L$4 = objectRef;
                            channelsKt__Channels_commonKt$foldIndexed$1.L$5 = receiveChannel4;
                            channelsKt__Channels_commonKt$foldIndexed$1.L$6 = receiveChannel2;
                            channelsKt__Channels_commonKt$foldIndexed$1.L$7 = th2;
                            channelsKt__Channels_commonKt$foldIndexed$1.L$8 = receiveChannel3;
                            channelsKt__Channels_commonKt$foldIndexed$1.L$9 = channelIterator2;
                            channelsKt__Channels_commonKt$foldIndexed$1.label = 1;
                            obj = channelIterator2.hasNext(channelsKt__Channels_commonKt$foldIndexed$1);
                            channelIterator = channelIterator2;
                            obj3 = obj4;
                            if (obj == obj2) {
                                return obj2;
                            }
                            if (((Boolean) obj).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                InlineMarker.finallyStart(1);
                                ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                InlineMarker.finallyEnd(1);
                                return objectRef.element;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            throw th;
                        } catch (Throwable th5) {
                            InlineMarker.finallyStart(1);
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            InlineMarker.finallyEnd(1);
                            throw th5;
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$foldIndexed$1 = new ChannelsKt__Channels_commonKt$foldIndexed$1(continuation);
        Object obj52 = channelsKt__Channels_commonKt$foldIndexed$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$foldIndexed$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7 A[Catch: all -> 0x007d, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x007d, blocks: (B:21:0x0076, B:30:0x00a4, B:34:0x00b7), top: B:60:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f0 A[Catch: all -> 0x0111, TRY_LEAVE, TryCatch #0 {all -> 0x0111, blocks: (B:26:0x0085, B:36:0x00ca, B:40:0x00e8, B:42:0x00f0), top: B:54:0x0085 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0107 A[DONT_GENERATE] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00e3 -> B:15:0x004d). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, R extends Comparable<? super R>> Object maxBy(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$maxBy$1 channelsKt__Channels_commonKt$maxBy$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        Throwable th;
        Comparable comparable;
        Object obj2;
        ReceiveChannel<? extends E> receiveChannel2;
        Function1<? super E, ? extends R> function12;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel3;
        ChannelIterator channelIterator;
        Object hasNext;
        ChannelIterator channelIterator2;
        Throwable th3;
        if (continuation instanceof ChannelsKt__Channels_commonKt$maxBy$1) {
            channelsKt__Channels_commonKt$maxBy$1 = (ChannelsKt__Channels_commonKt$maxBy$1) continuation;
            int i2 = channelsKt__Channels_commonKt$maxBy$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$maxBy$1.label = i2 - Integer.MIN_VALUE;
                obj = channelsKt__Channels_commonKt$maxBy$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$maxBy$1.label;
                int i3 = 2;
                i3 = 1;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        ChannelIterator<? extends E> it2 = receiveChannel.iterator();
                        channelsKt__Channels_commonKt$maxBy$1.L$0 = receiveChannel;
                        channelsKt__Channels_commonKt$maxBy$1.L$1 = function1;
                        channelsKt__Channels_commonKt$maxBy$1.L$2 = receiveChannel;
                        channelsKt__Channels_commonKt$maxBy$1.L$3 = null;
                        channelsKt__Channels_commonKt$maxBy$1.L$4 = receiveChannel;
                        channelsKt__Channels_commonKt$maxBy$1.L$5 = it2;
                        channelsKt__Channels_commonKt$maxBy$1.label = i3;
                        Object hasNext2 = it2.hasNext(channelsKt__Channels_commonKt$maxBy$1);
                        if (hasNext2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel = receiveChannel;
                        receiveChannel3 = receiveChannel;
                        receiveChannel2 = receiveChannel3;
                        channelIterator2 = it2;
                        obj = hasNext2;
                        th3 = null;
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                } else if (i == i3) {
                    channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$maxBy$1.L$5;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$maxBy$1.L$4;
                    th3 = (Throwable) channelsKt__Channels_commonKt$maxBy$1.L$3;
                    receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$maxBy$1.L$2;
                    function1 = (Function1) channelsKt__Channels_commonKt$maxBy$1.L$1;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$maxBy$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th5) {
                        th = th5;
                        throw th;
                    }
                } else if (i == i3) {
                    Comparable comparable2 = (Comparable) channelsKt__Channels_commonKt$maxBy$1.L$7;
                    obj2 = channelsKt__Channels_commonKt$maxBy$1.L$6;
                    channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$maxBy$1.L$5;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$maxBy$1.L$4;
                    th2 = (Throwable) channelsKt__Channels_commonKt$maxBy$1.L$3;
                    ReceiveChannel<? extends E> receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$maxBy$1.L$2;
                    function12 = (Function1) channelsKt__Channels_commonKt$maxBy$1.L$1;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$maxBy$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        channelsKt__Channels_commonKt$maxBy$1 = channelsKt__Channels_commonKt$maxBy$1;
                        receiveChannel = receiveChannel4;
                        if (!((Boolean) obj).booleanValue()) {
                            Object next = channelIterator.next();
                            Comparable comparable3 = (Comparable) function12.invoke(next);
                            if (comparable2.compareTo(comparable3) < 0) {
                                obj2 = next;
                                comparable = comparable3;
                            } else {
                                comparable = comparable2;
                            }
                            channelsKt__Channels_commonKt$maxBy$1.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$maxBy$1.L$1 = function12;
                            channelsKt__Channels_commonKt$maxBy$1.L$2 = receiveChannel;
                            channelsKt__Channels_commonKt$maxBy$1.L$3 = th2;
                            channelsKt__Channels_commonKt$maxBy$1.L$4 = receiveChannel3;
                            channelsKt__Channels_commonKt$maxBy$1.L$5 = channelIterator;
                            channelsKt__Channels_commonKt$maxBy$1.L$6 = obj2;
                            channelsKt__Channels_commonKt$maxBy$1.L$7 = comparable;
                            channelsKt__Channels_commonKt$maxBy$1.label = i3;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$maxBy$1);
                            if (hasNext != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            channelsKt__Channels_commonKt$maxBy$1 = channelsKt__Channels_commonKt$maxBy$1;
                            comparable2 = comparable;
                            obj = hasNext;
                            if (!((Boolean) obj).booleanValue()) {
                                return obj2;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        receiveChannel = receiveChannel4;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(i3);
                            ChannelsKt.cancelConsumed(receiveChannel, th);
                            InlineMarker.finallyEnd(i3);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((Boolean) obj).booleanValue()) {
                    i3 = 3;
                    return null;
                }
                Object next2 = channelIterator2.next();
                comparable = (Comparable) function1.invoke(next2);
                function12 = function1;
                obj2 = next2;
                channelIterator = channelIterator2;
                receiveChannel = receiveChannel;
                th2 = th;
                channelsKt__Channels_commonKt$maxBy$1.L$0 = receiveChannel2;
                channelsKt__Channels_commonKt$maxBy$1.L$1 = function12;
                channelsKt__Channels_commonKt$maxBy$1.L$2 = receiveChannel;
                channelsKt__Channels_commonKt$maxBy$1.L$3 = th2;
                channelsKt__Channels_commonKt$maxBy$1.L$4 = receiveChannel3;
                channelsKt__Channels_commonKt$maxBy$1.L$5 = channelIterator;
                channelsKt__Channels_commonKt$maxBy$1.L$6 = obj2;
                channelsKt__Channels_commonKt$maxBy$1.L$7 = comparable;
                channelsKt__Channels_commonKt$maxBy$1.label = i3;
                hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$maxBy$1);
                if (hasNext != coroutine_suspended) {
                }
            }
        }
        channelsKt__Channels_commonKt$maxBy$1 = new ChannelsKt__Channels_commonKt$maxBy$1(continuation);
        obj = channelsKt__Channels_commonKt$maxBy$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$maxBy$1.label;
        int i32 = 2;
        i32 = 1;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object maxBy$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        int i = 1;
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            InlineMarker.mark(0);
            Object hasNext = it2.hasNext(continuation);
            InlineMarker.mark(i);
            th = null;
            if (!((Boolean) hasNext).booleanValue()) {
                i = 3;
                return th;
            }
            Object next = it2.next();
            Comparable comparable = (Comparable) function1.invoke(next);
            while (true) {
                InlineMarker.mark(0);
                Object hasNext2 = it2.hasNext(continuation);
                InlineMarker.mark(i);
                if (((Boolean) hasNext2).booleanValue()) {
                    Object next2 = it2.next();
                    Comparable comparable2 = (Comparable) function1.invoke(next2);
                    if (comparable.compareTo(comparable2) < 0) {
                        next = next2;
                        comparable = comparable2;
                    }
                } else {
                    i = 2;
                    return next;
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2 A[Catch: all -> 0x006f, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x006f, blocks: (B:13:0x0043, B:17:0x0068, B:26:0x0096, B:30:0x00a2, B:37:0x00c6, B:39:0x00ce), top: B:53:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce A[Catch: all -> 0x006f, TRY_LEAVE, TryCatch #2 {all -> 0x006f, blocks: (B:13:0x0043, B:17:0x0068, B:26:0x0096, B:30:0x00a2, B:37:0x00c6, B:39:0x00ce), top: B:53:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00db A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r10v1, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c2 -> B:37:0x00c6). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object maxWith(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Comparator<? super E> comparator, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$maxWith$1 channelsKt__Channels_commonKt$maxWith$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ChannelIterator channelIterator;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel3;
        Object next;
        Object hasNext;
        ChannelIterator channelIterator2;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th3;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$maxWith$1) {
                channelsKt__Channels_commonKt$maxWith$1 = (ChannelsKt__Channels_commonKt$maxWith$1) continuation;
                int i2 = channelsKt__Channels_commonKt$maxWith$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$maxWith$1.label = i2 - Integer.MIN_VALUE;
                    obj = channelsKt__Channels_commonKt$maxWith$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$maxWith$1.label;
                    receiveChannel = 1;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        try {
                            ChannelIterator it2 = receiveChannel.iterator();
                            channelsKt__Channels_commonKt$maxWith$1.L$0 = receiveChannel;
                            channelsKt__Channels_commonKt$maxWith$1.L$1 = comparator;
                            channelsKt__Channels_commonKt$maxWith$1.L$2 = receiveChannel;
                            channelsKt__Channels_commonKt$maxWith$1.L$3 = null;
                            channelsKt__Channels_commonKt$maxWith$1.L$4 = receiveChannel;
                            channelsKt__Channels_commonKt$maxWith$1.L$5 = it2;
                            channelsKt__Channels_commonKt$maxWith$1.label = 1;
                            Object hasNext2 = it2.hasNext(channelsKt__Channels_commonKt$maxWith$1);
                            if (hasNext2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ReceiveChannel<? extends E> receiveChannel5 = receiveChannel;
                            receiveChannel3 = receiveChannel5;
                            receiveChannel2 = receiveChannel3;
                            channelIterator2 = it2;
                            obj = hasNext2;
                            th3 = null;
                            receiveChannel4 = receiveChannel5;
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                throw th;
                            } finally {
                                ChannelsKt.cancelConsumed(receiveChannel, th);
                            }
                        }
                    } else if (i == 1) {
                        channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$maxWith$1.L$5;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$maxWith$1.L$4;
                        th3 = (Throwable) channelsKt__Channels_commonKt$maxWith$1.L$3;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$maxWith$1.L$2;
                        comparator = (Comparator) channelsKt__Channels_commonKt$maxWith$1.L$1;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$maxWith$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        receiveChannel4 = receiveChannel6;
                    } else if (i == 2) {
                        Object obj2 = channelsKt__Channels_commonKt$maxWith$1.L$6;
                        channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$maxWith$1.L$5;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$maxWith$1.L$4;
                        th2 = (Throwable) channelsKt__Channels_commonKt$maxWith$1.L$3;
                        ReceiveChannel receiveChannel7 = (ReceiveChannel) channelsKt__Channels_commonKt$maxWith$1.L$2;
                        comparator = (Comparator) channelsKt__Channels_commonKt$maxWith$1.L$1;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$maxWith$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        receiveChannel = receiveChannel7;
                        if (!((Boolean) obj).booleanValue()) {
                            next = channelIterator.next();
                            receiveChannel = receiveChannel;
                            if (comparator.compare(obj2, next) >= 0) {
                                next = obj2;
                                receiveChannel = receiveChannel;
                            }
                            channelsKt__Channels_commonKt$maxWith$1.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$maxWith$1.L$1 = comparator;
                            channelsKt__Channels_commonKt$maxWith$1.L$2 = receiveChannel;
                            channelsKt__Channels_commonKt$maxWith$1.L$3 = th2;
                            channelsKt__Channels_commonKt$maxWith$1.L$4 = receiveChannel3;
                            channelsKt__Channels_commonKt$maxWith$1.L$5 = channelIterator;
                            channelsKt__Channels_commonKt$maxWith$1.L$6 = next;
                            channelsKt__Channels_commonKt$maxWith$1.label = 2;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$maxWith$1);
                            if (hasNext != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            receiveChannel = receiveChannel;
                            obj2 = next;
                            obj = hasNext;
                            if (!((Boolean) obj).booleanValue()) {
                                return obj2;
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    if (((Boolean) obj).booleanValue()) {
                        return null;
                    }
                    next = channelIterator2.next();
                    th2 = th3;
                    channelIterator = channelIterator2;
                    receiveChannel = receiveChannel4;
                    channelsKt__Channels_commonKt$maxWith$1.L$0 = receiveChannel2;
                    channelsKt__Channels_commonKt$maxWith$1.L$1 = comparator;
                    channelsKt__Channels_commonKt$maxWith$1.L$2 = receiveChannel;
                    channelsKt__Channels_commonKt$maxWith$1.L$3 = th2;
                    channelsKt__Channels_commonKt$maxWith$1.L$4 = receiveChannel3;
                    channelsKt__Channels_commonKt$maxWith$1.L$5 = channelIterator;
                    channelsKt__Channels_commonKt$maxWith$1.L$6 = next;
                    channelsKt__Channels_commonKt$maxWith$1.label = 2;
                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$maxWith$1);
                    if (hasNext != coroutine_suspended) {
                    }
                }
            }
            if (i != 0) {
            }
            if (((Boolean) obj).booleanValue()) {
            }
        } catch (Throwable th5) {
            th = th5;
        }
        channelsKt__Channels_commonKt$maxWith$1 = new ChannelsKt__Channels_commonKt$maxWith$1(continuation);
        obj = channelsKt__Channels_commonKt$maxWith$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$maxWith$1.label;
        receiveChannel = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7 A[Catch: all -> 0x007d, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x007d, blocks: (B:21:0x0076, B:30:0x00a4, B:34:0x00b7), top: B:60:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f0 A[Catch: all -> 0x0111, TRY_LEAVE, TryCatch #0 {all -> 0x0111, blocks: (B:26:0x0085, B:36:0x00ca, B:40:0x00e8, B:42:0x00f0), top: B:54:0x0085 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0107 A[DONT_GENERATE] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00e3 -> B:15:0x004d). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, R extends Comparable<? super R>> Object minBy(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$minBy$1 channelsKt__Channels_commonKt$minBy$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        Throwable th;
        Comparable comparable;
        Object obj2;
        ReceiveChannel<? extends E> receiveChannel2;
        Function1<? super E, ? extends R> function12;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel3;
        ChannelIterator channelIterator;
        Object hasNext;
        ChannelIterator channelIterator2;
        Throwable th3;
        if (continuation instanceof ChannelsKt__Channels_commonKt$minBy$1) {
            channelsKt__Channels_commonKt$minBy$1 = (ChannelsKt__Channels_commonKt$minBy$1) continuation;
            int i2 = channelsKt__Channels_commonKt$minBy$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$minBy$1.label = i2 - Integer.MIN_VALUE;
                obj = channelsKt__Channels_commonKt$minBy$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$minBy$1.label;
                int i3 = 2;
                i3 = 1;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        ChannelIterator<? extends E> it2 = receiveChannel.iterator();
                        channelsKt__Channels_commonKt$minBy$1.L$0 = receiveChannel;
                        channelsKt__Channels_commonKt$minBy$1.L$1 = function1;
                        channelsKt__Channels_commonKt$minBy$1.L$2 = receiveChannel;
                        channelsKt__Channels_commonKt$minBy$1.L$3 = null;
                        channelsKt__Channels_commonKt$minBy$1.L$4 = receiveChannel;
                        channelsKt__Channels_commonKt$minBy$1.L$5 = it2;
                        channelsKt__Channels_commonKt$minBy$1.label = i3;
                        Object hasNext2 = it2.hasNext(channelsKt__Channels_commonKt$minBy$1);
                        if (hasNext2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel = receiveChannel;
                        receiveChannel3 = receiveChannel;
                        receiveChannel2 = receiveChannel3;
                        channelIterator2 = it2;
                        obj = hasNext2;
                        th3 = null;
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                } else if (i == i3) {
                    channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$minBy$1.L$5;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$minBy$1.L$4;
                    th3 = (Throwable) channelsKt__Channels_commonKt$minBy$1.L$3;
                    receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$minBy$1.L$2;
                    function1 = (Function1) channelsKt__Channels_commonKt$minBy$1.L$1;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$minBy$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th5) {
                        th = th5;
                        throw th;
                    }
                } else if (i == i3) {
                    Comparable comparable2 = (Comparable) channelsKt__Channels_commonKt$minBy$1.L$7;
                    obj2 = channelsKt__Channels_commonKt$minBy$1.L$6;
                    channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$minBy$1.L$5;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$minBy$1.L$4;
                    th2 = (Throwable) channelsKt__Channels_commonKt$minBy$1.L$3;
                    ReceiveChannel<? extends E> receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$minBy$1.L$2;
                    function12 = (Function1) channelsKt__Channels_commonKt$minBy$1.L$1;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$minBy$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        channelsKt__Channels_commonKt$minBy$1 = channelsKt__Channels_commonKt$minBy$1;
                        receiveChannel = receiveChannel4;
                        if (!((Boolean) obj).booleanValue()) {
                            Object next = channelIterator.next();
                            Comparable comparable3 = (Comparable) function12.invoke(next);
                            if (comparable2.compareTo(comparable3) > 0) {
                                obj2 = next;
                                comparable = comparable3;
                            } else {
                                comparable = comparable2;
                            }
                            channelsKt__Channels_commonKt$minBy$1.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$minBy$1.L$1 = function12;
                            channelsKt__Channels_commonKt$minBy$1.L$2 = receiveChannel;
                            channelsKt__Channels_commonKt$minBy$1.L$3 = th2;
                            channelsKt__Channels_commonKt$minBy$1.L$4 = receiveChannel3;
                            channelsKt__Channels_commonKt$minBy$1.L$5 = channelIterator;
                            channelsKt__Channels_commonKt$minBy$1.L$6 = obj2;
                            channelsKt__Channels_commonKt$minBy$1.L$7 = comparable;
                            channelsKt__Channels_commonKt$minBy$1.label = i3;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$minBy$1);
                            if (hasNext != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            channelsKt__Channels_commonKt$minBy$1 = channelsKt__Channels_commonKt$minBy$1;
                            comparable2 = comparable;
                            obj = hasNext;
                            if (!((Boolean) obj).booleanValue()) {
                                return obj2;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        receiveChannel = receiveChannel4;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(i3);
                            ChannelsKt.cancelConsumed(receiveChannel, th);
                            InlineMarker.finallyEnd(i3);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((Boolean) obj).booleanValue()) {
                    i3 = 3;
                    return null;
                }
                Object next2 = channelIterator2.next();
                comparable = (Comparable) function1.invoke(next2);
                function12 = function1;
                obj2 = next2;
                channelIterator = channelIterator2;
                receiveChannel = receiveChannel;
                th2 = th;
                channelsKt__Channels_commonKt$minBy$1.L$0 = receiveChannel2;
                channelsKt__Channels_commonKt$minBy$1.L$1 = function12;
                channelsKt__Channels_commonKt$minBy$1.L$2 = receiveChannel;
                channelsKt__Channels_commonKt$minBy$1.L$3 = th2;
                channelsKt__Channels_commonKt$minBy$1.L$4 = receiveChannel3;
                channelsKt__Channels_commonKt$minBy$1.L$5 = channelIterator;
                channelsKt__Channels_commonKt$minBy$1.L$6 = obj2;
                channelsKt__Channels_commonKt$minBy$1.L$7 = comparable;
                channelsKt__Channels_commonKt$minBy$1.label = i3;
                hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$minBy$1);
                if (hasNext != coroutine_suspended) {
                }
            }
        }
        channelsKt__Channels_commonKt$minBy$1 = new ChannelsKt__Channels_commonKt$minBy$1(continuation);
        obj = channelsKt__Channels_commonKt$minBy$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$minBy$1.label;
        int i32 = 2;
        i32 = 1;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object minBy$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        int i = 1;
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            InlineMarker.mark(0);
            Object hasNext = it2.hasNext(continuation);
            InlineMarker.mark(i);
            th = null;
            if (!((Boolean) hasNext).booleanValue()) {
                i = 3;
                return th;
            }
            Object next = it2.next();
            Comparable comparable = (Comparable) function1.invoke(next);
            while (true) {
                InlineMarker.mark(0);
                Object hasNext2 = it2.hasNext(continuation);
                InlineMarker.mark(i);
                if (((Boolean) hasNext2).booleanValue()) {
                    Object next2 = it2.next();
                    Comparable comparable2 = (Comparable) function1.invoke(next2);
                    if (comparable.compareTo(comparable2) > 0) {
                        next = next2;
                        comparable = comparable2;
                    }
                } else {
                    i = 2;
                    return next;
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2 A[Catch: all -> 0x006f, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x006f, blocks: (B:13:0x0043, B:17:0x0068, B:26:0x0096, B:30:0x00a2, B:37:0x00c6, B:39:0x00ce), top: B:53:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce A[Catch: all -> 0x006f, TRY_LEAVE, TryCatch #2 {all -> 0x006f, blocks: (B:13:0x0043, B:17:0x0068, B:26:0x0096, B:30:0x00a2, B:37:0x00c6, B:39:0x00ce), top: B:53:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00db A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r10v1, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c2 -> B:37:0x00c6). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object minWith(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Comparator<? super E> comparator, @NotNull Continuation<? super E> continuation) {
        ChannelsKt__Channels_commonKt$minWith$1 channelsKt__Channels_commonKt$minWith$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ChannelIterator channelIterator;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel3;
        Object next;
        Object hasNext;
        ChannelIterator channelIterator2;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th3;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$minWith$1) {
                channelsKt__Channels_commonKt$minWith$1 = (ChannelsKt__Channels_commonKt$minWith$1) continuation;
                int i2 = channelsKt__Channels_commonKt$minWith$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$minWith$1.label = i2 - Integer.MIN_VALUE;
                    obj = channelsKt__Channels_commonKt$minWith$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$minWith$1.label;
                    receiveChannel = 1;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        try {
                            ChannelIterator it2 = receiveChannel.iterator();
                            channelsKt__Channels_commonKt$minWith$1.L$0 = receiveChannel;
                            channelsKt__Channels_commonKt$minWith$1.L$1 = comparator;
                            channelsKt__Channels_commonKt$minWith$1.L$2 = receiveChannel;
                            channelsKt__Channels_commonKt$minWith$1.L$3 = null;
                            channelsKt__Channels_commonKt$minWith$1.L$4 = receiveChannel;
                            channelsKt__Channels_commonKt$minWith$1.L$5 = it2;
                            channelsKt__Channels_commonKt$minWith$1.label = 1;
                            Object hasNext2 = it2.hasNext(channelsKt__Channels_commonKt$minWith$1);
                            if (hasNext2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ReceiveChannel<? extends E> receiveChannel5 = receiveChannel;
                            receiveChannel3 = receiveChannel5;
                            receiveChannel2 = receiveChannel3;
                            channelIterator2 = it2;
                            obj = hasNext2;
                            th3 = null;
                            receiveChannel4 = receiveChannel5;
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                throw th;
                            } finally {
                                ChannelsKt.cancelConsumed(receiveChannel, th);
                            }
                        }
                    } else if (i == 1) {
                        channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$minWith$1.L$5;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$minWith$1.L$4;
                        th3 = (Throwable) channelsKt__Channels_commonKt$minWith$1.L$3;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$minWith$1.L$2;
                        comparator = (Comparator) channelsKt__Channels_commonKt$minWith$1.L$1;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$minWith$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        receiveChannel4 = receiveChannel6;
                    } else if (i == 2) {
                        Object obj2 = channelsKt__Channels_commonKt$minWith$1.L$6;
                        channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$minWith$1.L$5;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$minWith$1.L$4;
                        th2 = (Throwable) channelsKt__Channels_commonKt$minWith$1.L$3;
                        ReceiveChannel receiveChannel7 = (ReceiveChannel) channelsKt__Channels_commonKt$minWith$1.L$2;
                        comparator = (Comparator) channelsKt__Channels_commonKt$minWith$1.L$1;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$minWith$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        receiveChannel = receiveChannel7;
                        if (!((Boolean) obj).booleanValue()) {
                            next = channelIterator.next();
                            receiveChannel = receiveChannel;
                            if (comparator.compare(obj2, next) <= 0) {
                                next = obj2;
                                receiveChannel = receiveChannel;
                            }
                            channelsKt__Channels_commonKt$minWith$1.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$minWith$1.L$1 = comparator;
                            channelsKt__Channels_commonKt$minWith$1.L$2 = receiveChannel;
                            channelsKt__Channels_commonKt$minWith$1.L$3 = th2;
                            channelsKt__Channels_commonKt$minWith$1.L$4 = receiveChannel3;
                            channelsKt__Channels_commonKt$minWith$1.L$5 = channelIterator;
                            channelsKt__Channels_commonKt$minWith$1.L$6 = next;
                            channelsKt__Channels_commonKt$minWith$1.label = 2;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$minWith$1);
                            if (hasNext != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            receiveChannel = receiveChannel;
                            obj2 = next;
                            obj = hasNext;
                            if (!((Boolean) obj).booleanValue()) {
                                return obj2;
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    if (((Boolean) obj).booleanValue()) {
                        return null;
                    }
                    next = channelIterator2.next();
                    th2 = th3;
                    channelIterator = channelIterator2;
                    receiveChannel = receiveChannel4;
                    channelsKt__Channels_commonKt$minWith$1.L$0 = receiveChannel2;
                    channelsKt__Channels_commonKt$minWith$1.L$1 = comparator;
                    channelsKt__Channels_commonKt$minWith$1.L$2 = receiveChannel;
                    channelsKt__Channels_commonKt$minWith$1.L$3 = th2;
                    channelsKt__Channels_commonKt$minWith$1.L$4 = receiveChannel3;
                    channelsKt__Channels_commonKt$minWith$1.L$5 = channelIterator;
                    channelsKt__Channels_commonKt$minWith$1.L$6 = next;
                    channelsKt__Channels_commonKt$minWith$1.label = 2;
                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$minWith$1);
                    if (hasNext != coroutine_suspended) {
                    }
                }
            }
            if (i != 0) {
            }
            if (((Boolean) obj).booleanValue()) {
            }
        } catch (Throwable th5) {
            th = th5;
        }
        channelsKt__Channels_commonKt$minWith$1 = new ChannelsKt__Channels_commonKt$minWith$1(continuation);
        obj = channelsKt__Channels_commonKt$minWith$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$minWith$1.label;
        receiveChannel = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object none(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Continuation<? super Boolean> continuation) {
        ChannelsKt__Channels_commonKt$none$1 channelsKt__Channels_commonKt$none$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        Throwable th;
        Throwable th2;
        if (continuation instanceof ChannelsKt__Channels_commonKt$none$1) {
            channelsKt__Channels_commonKt$none$1 = (ChannelsKt__Channels_commonKt$none$1) continuation;
            int i2 = channelsKt__Channels_commonKt$none$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$none$1.label = i2 - Integer.MIN_VALUE;
                obj = channelsKt__Channels_commonKt$none$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$none$1.label;
                boolean z = true;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        ChannelIterator<? extends E> it2 = receiveChannel.iterator();
                        channelsKt__Channels_commonKt$none$1.L$0 = receiveChannel;
                        channelsKt__Channels_commonKt$none$1.L$1 = receiveChannel;
                        channelsKt__Channels_commonKt$none$1.L$2 = null;
                        channelsKt__Channels_commonKt$none$1.L$3 = receiveChannel;
                        channelsKt__Channels_commonKt$none$1.label = 1;
                        Object hasNext = it2.hasNext(channelsKt__Channels_commonKt$none$1);
                        if (hasNext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        th2 = null;
                        obj = hasNext;
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                } else if (i == 1) {
                    ReceiveChannel receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$none$1.L$3;
                    th2 = (Throwable) channelsKt__Channels_commonKt$none$1.L$2;
                    ReceiveChannel<? extends E> receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$none$1.L$1;
                    ReceiveChannel receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$none$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        receiveChannel = receiveChannel3;
                    } catch (Throwable th4) {
                        th = th4;
                        receiveChannel = receiveChannel3;
                        try {
                            throw th;
                        } finally {
                            ChannelsKt.cancelConsumed(receiveChannel, th);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (!((Boolean) obj).booleanValue()) {
                    z = false;
                }
                return Boxing.boxBoolean(z);
            }
        }
        channelsKt__Channels_commonKt$none$1 = new ChannelsKt__Channels_commonKt$none$1(continuation);
        obj = channelsKt__Channels_commonKt$none$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$none$1.label;
        boolean z2 = true;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
        return Boxing.boxBoolean(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c A[Catch: all -> 0x00bf, TryCatch #3 {all -> 0x00bf, blocks: (B:21:0x0069, B:25:0x0084, B:27:0x008c, B:29:0x009c, B:33:0x00af), top: B:49:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00af A[Catch: all -> 0x00bf, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x00bf, blocks: (B:21:0x0069, B:25:0x0084, B:27:0x008c, B:29:0x009c, B:33:0x00af), top: B:49:0x0069 }] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, boolean] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0080 -> B:25:0x0084). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object none(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Boolean> continuation) {
        ChannelsKt__Channels_commonKt$none$3 channelsKt__Channels_commonKt$none$3;
        Object coroutine_suspended;
        int i;
        ?? r3;
        Function1<? super E, Boolean> function12;
        ReceiveChannel<? extends E> receiveChannel2;
        ChannelIterator<? extends E> channelIterator;
        Object obj;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$none$3) {
                channelsKt__Channels_commonKt$none$3 = (ChannelsKt__Channels_commonKt$none$3) continuation;
                int i2 = channelsKt__Channels_commonKt$none$3.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$none$3.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$none$3.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$none$3.label;
                    r3 = 1;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        th = null;
                        try {
                            receiveChannel3 = receiveChannel;
                            obj = coroutine_suspended;
                            receiveChannel5 = receiveChannel3;
                            function12 = function1;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel2 = receiveChannel5;
                            receiveChannel4 = receiveChannel2;
                            channelsKt__Channels_commonKt$none$3.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$none$3.L$1 = function12;
                            channelsKt__Channels_commonKt$none$3.L$2 = receiveChannel5;
                            channelsKt__Channels_commonKt$none$3.L$3 = receiveChannel4;
                            channelsKt__Channels_commonKt$none$3.L$4 = th;
                            channelsKt__Channels_commonKt$none$3.L$5 = receiveChannel3;
                            channelsKt__Channels_commonKt$none$3.L$6 = channelIterator;
                            channelsKt__Channels_commonKt$none$3.label = r3 == true ? 1 : 0;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$none$3);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            receiveChannel4 = receiveChannel;
                        }
                    } else if (i == r3) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$none$3.L$6;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$none$3.L$5;
                        th = (Throwable) channelsKt__Channels_commonKt$none$3.L$4;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$none$3.L$3;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$none$3.L$2;
                        Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$none$3.L$1;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$none$3.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel4 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            if (!((Boolean) obj2).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                InlineMarker.finallyStart(r3);
                                ChannelsKt.cancelConsumed(receiveChannel4, th);
                                InlineMarker.finallyEnd(r3);
                                return Boxing.boxBoolean(r3);
                            } else if (function13.invoke((Object) channelIterator3.next()).booleanValue()) {
                                int i3 = 2;
                                return Boxing.boxBoolean(false);
                            } else {
                                function12 = function13;
                                channelIterator = channelIterator3;
                                try {
                                    channelsKt__Channels_commonKt$none$3.L$0 = receiveChannel2;
                                    channelsKt__Channels_commonKt$none$3.L$1 = function12;
                                    channelsKt__Channels_commonKt$none$3.L$2 = receiveChannel5;
                                    channelsKt__Channels_commonKt$none$3.L$3 = receiveChannel4;
                                    channelsKt__Channels_commonKt$none$3.L$4 = th;
                                    channelsKt__Channels_commonKt$none$3.L$5 = receiveChannel3;
                                    channelsKt__Channels_commonKt$none$3.L$6 = channelIterator;
                                    channelsKt__Channels_commonKt$none$3.label = r3 == true ? 1 : 0;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$none$3);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    function13 = function12;
                                    obj2 = hasNext;
                                    obj = obj;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj2).booleanValue()) {
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            receiveChannel4 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } finally {
            InlineMarker.finallyStart(r3);
            ChannelsKt.cancelConsumed(receiveChannel4, th);
            InlineMarker.finallyEnd(r3);
        }
        channelsKt__Channels_commonKt$none$3 = new ChannelsKt__Channels_commonKt$none$3(continuation);
        Object obj22 = channelsKt__Channels_commonKt$none$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$none$3.label;
        r3 = 1;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2 A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #0 {all -> 0x0073, blocks: (B:19:0x006c, B:28:0x009a, B:30:0x00a2, B:42:0x00e3, B:43:0x00ea), top: B:49:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #1 {all -> 0x0047, blocks: (B:13:0x0042, B:36:0x00c7, B:38:0x00cf), top: B:50:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d9 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e3 A[Catch: all -> 0x0073, TRY_ENTER, TryCatch #0 {all -> 0x0073, blocks: (B:19:0x006c, B:28:0x009a, B:30:0x00a2, B:42:0x00e3, B:43:0x00ea), top: B:49:0x006c }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00c3 -> B:36:0x00c7). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <S, E extends S> Object reduce(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function2<? super S, ? super E, ? extends S> function2, @NotNull Continuation<? super S> continuation) {
        ChannelsKt__Channels_commonKt$reduce$1 channelsKt__Channels_commonKt$reduce$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ChannelIterator channelIterator;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel3;
        Object invoke;
        Object hasNext;
        ChannelIterator channelIterator2;
        if (continuation instanceof ChannelsKt__Channels_commonKt$reduce$1) {
            channelsKt__Channels_commonKt$reduce$1 = (ChannelsKt__Channels_commonKt$reduce$1) continuation;
            int i2 = channelsKt__Channels_commonKt$reduce$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$reduce$1.label = i2 - Integer.MIN_VALUE;
                obj = channelsKt__Channels_commonKt$reduce$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$reduce$1.label;
                int i3 = 2;
                int i4 = 1;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    th2 = null;
                    try {
                        ChannelIterator<? extends E> it2 = receiveChannel.iterator();
                        channelsKt__Channels_commonKt$reduce$1.L$0 = receiveChannel;
                        channelsKt__Channels_commonKt$reduce$1.L$1 = function2;
                        channelsKt__Channels_commonKt$reduce$1.L$2 = receiveChannel;
                        channelsKt__Channels_commonKt$reduce$1.L$3 = null;
                        channelsKt__Channels_commonKt$reduce$1.L$4 = receiveChannel;
                        channelsKt__Channels_commonKt$reduce$1.L$5 = it2;
                        channelsKt__Channels_commonKt$reduce$1.label = i4;
                        Object hasNext2 = it2.hasNext(channelsKt__Channels_commonKt$reduce$1);
                        if (hasNext2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel3 = receiveChannel;
                        receiveChannel2 = receiveChannel3;
                        channelIterator2 = it2;
                        obj = hasNext2;
                        receiveChannel = receiveChannel2;
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                } else if (i == i4) {
                    channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$reduce$1.L$5;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$reduce$1.L$4;
                    th2 = (Throwable) channelsKt__Channels_commonKt$reduce$1.L$3;
                    receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$reduce$1.L$2;
                    function2 = (Function2) channelsKt__Channels_commonKt$reduce$1.L$1;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$reduce$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th4) {
                        th = th4;
                        receiveChannel = receiveChannel;
                        throw th;
                    }
                } else if (i == i3) {
                    Object obj2 = channelsKt__Channels_commonKt$reduce$1.L$6;
                    channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$reduce$1.L$5;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$reduce$1.L$4;
                    th2 = (Throwable) channelsKt__Channels_commonKt$reduce$1.L$3;
                    receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$reduce$1.L$2;
                    function2 = (Function2) channelsKt__Channels_commonKt$reduce$1.L$1;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$reduce$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            invoke = function2.invoke(obj2, (Object) channelIterator.next());
                            receiveChannel = receiveChannel;
                            channelsKt__Channels_commonKt$reduce$1.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$reduce$1.L$1 = function2;
                            channelsKt__Channels_commonKt$reduce$1.L$2 = receiveChannel;
                            channelsKt__Channels_commonKt$reduce$1.L$3 = th2;
                            channelsKt__Channels_commonKt$reduce$1.L$4 = receiveChannel3;
                            channelsKt__Channels_commonKt$reduce$1.L$5 = channelIterator;
                            channelsKt__Channels_commonKt$reduce$1.L$6 = invoke;
                            channelsKt__Channels_commonKt$reduce$1.label = i3;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$reduce$1);
                            if (hasNext != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            receiveChannel = receiveChannel;
                            obj2 = invoke;
                            obj = hasNext;
                            if (!((Boolean) obj).booleanValue()) {
                                return obj2;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(i4);
                            ChannelsKt.cancelConsumed(receiveChannel, th);
                            InlineMarker.finallyEnd(i4);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (!((Boolean) obj).booleanValue()) {
                    invoke = channelIterator2.next();
                    channelIterator = channelIterator2;
                    channelsKt__Channels_commonKt$reduce$1.L$0 = receiveChannel2;
                    channelsKt__Channels_commonKt$reduce$1.L$1 = function2;
                    channelsKt__Channels_commonKt$reduce$1.L$2 = receiveChannel;
                    channelsKt__Channels_commonKt$reduce$1.L$3 = th2;
                    channelsKt__Channels_commonKt$reduce$1.L$4 = receiveChannel3;
                    channelsKt__Channels_commonKt$reduce$1.L$5 = channelIterator;
                    channelsKt__Channels_commonKt$reduce$1.L$6 = invoke;
                    channelsKt__Channels_commonKt$reduce$1.label = i3;
                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$reduce$1);
                    if (hasNext != coroutine_suspended) {
                    }
                } else {
                    throw new UnsupportedOperationException("Empty channel can't be reduced.");
                }
            }
        }
        channelsKt__Channels_commonKt$reduce$1 = new ChannelsKt__Channels_commonKt$reduce$1(continuation);
        obj = channelsKt__Channels_commonKt$reduce$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$reduce$1.label;
        int i32 = 2;
        int i42 = 1;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object reduce$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function2 function2, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            InlineMarker.mark(0);
            Object hasNext = it2.hasNext(continuation);
            InlineMarker.mark(1);
            if (((Boolean) hasNext).booleanValue()) {
                Object next = it2.next();
                while (true) {
                    InlineMarker.mark(0);
                    Object hasNext2 = it2.hasNext(continuation);
                    InlineMarker.mark(1);
                    if (((Boolean) hasNext2).booleanValue()) {
                        next = function2.invoke(next, it2.next());
                    } else {
                        InlineMarker.finallyStart(2);
                        ChannelsKt.cancelConsumed(receiveChannel, null);
                        InlineMarker.finallyEnd(2);
                        return next;
                    }
                }
            } else {
                throw new UnsupportedOperationException("Empty channel can't be reduced.");
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4 A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x006e, B:28:0x009c, B:30:0x00a4, B:42:0x00ef, B:43:0x00f6), top: B:49:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d5 A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #3 {all -> 0x0049, blocks: (B:13:0x0044, B:36:0x00cd, B:38:0x00d5), top: B:54:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e5 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ef A[Catch: all -> 0x0075, TRY_ENTER, TryCatch #0 {all -> 0x0075, blocks: (B:19:0x006e, B:28:0x009c, B:30:0x00a4, B:42:0x00ef, B:43:0x00f6), top: B:49:0x006e }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00c9 -> B:36:0x00cd). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <S, E extends S> Object reduceIndexed(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function3<? super Integer, ? super S, ? super E, ? extends S> function3, @NotNull Continuation<? super S> continuation) {
        ChannelsKt__Channels_commonKt$reduceIndexed$1 channelsKt__Channels_commonKt$reduceIndexed$1;
        Object obj;
        Object coroutine_suspended;
        int i;
        Throwable th;
        int i2;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel3;
        ChannelIterator channelIterator;
        Object invoke;
        Object hasNext;
        ChannelIterator channelIterator2;
        if (continuation instanceof ChannelsKt__Channels_commonKt$reduceIndexed$1) {
            channelsKt__Channels_commonKt$reduceIndexed$1 = (ChannelsKt__Channels_commonKt$reduceIndexed$1) continuation;
            int i3 = channelsKt__Channels_commonKt$reduceIndexed$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$reduceIndexed$1.label = i3 - Integer.MIN_VALUE;
                obj = channelsKt__Channels_commonKt$reduceIndexed$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$reduceIndexed$1.label;
                int i4 = 2;
                int i5 = 1;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    th2 = null;
                    try {
                        ChannelIterator<? extends E> it2 = receiveChannel.iterator();
                        channelsKt__Channels_commonKt$reduceIndexed$1.L$0 = receiveChannel;
                        channelsKt__Channels_commonKt$reduceIndexed$1.L$1 = function3;
                        channelsKt__Channels_commonKt$reduceIndexed$1.L$2 = receiveChannel;
                        channelsKt__Channels_commonKt$reduceIndexed$1.L$3 = null;
                        channelsKt__Channels_commonKt$reduceIndexed$1.L$4 = receiveChannel;
                        channelsKt__Channels_commonKt$reduceIndexed$1.L$5 = it2;
                        channelsKt__Channels_commonKt$reduceIndexed$1.label = i5;
                        Object hasNext2 = it2.hasNext(channelsKt__Channels_commonKt$reduceIndexed$1);
                        if (hasNext2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel3 = receiveChannel;
                        receiveChannel2 = receiveChannel3;
                        channelIterator2 = it2;
                        obj = hasNext2;
                        receiveChannel = receiveChannel2;
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                } else if (i == i5) {
                    channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$reduceIndexed$1.L$5;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$reduceIndexed$1.L$4;
                    th2 = (Throwable) channelsKt__Channels_commonKt$reduceIndexed$1.L$3;
                    receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$reduceIndexed$1.L$2;
                    function3 = (Function3) channelsKt__Channels_commonKt$reduceIndexed$1.L$1;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$reduceIndexed$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th4) {
                        th = th4;
                        receiveChannel = receiveChannel;
                        throw th;
                    }
                } else if (i == i4) {
                    Object obj2 = channelsKt__Channels_commonKt$reduceIndexed$1.L$6;
                    i2 = channelsKt__Channels_commonKt$reduceIndexed$1.I$0;
                    channelIterator = (ChannelIterator) channelsKt__Channels_commonKt$reduceIndexed$1.L$5;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$reduceIndexed$1.L$4;
                    th2 = (Throwable) channelsKt__Channels_commonKt$reduceIndexed$1.L$3;
                    receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$reduceIndexed$1.L$2;
                    function3 = (Function3) channelsKt__Channels_commonKt$reduceIndexed$1.L$1;
                    receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$reduceIndexed$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            Integer boxInt = Boxing.boxInt(i2);
                            i2++;
                            invoke = function3.invoke(boxInt, obj2, (Object) channelIterator.next());
                            receiveChannel = receiveChannel;
                            channelsKt__Channels_commonKt$reduceIndexed$1.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$reduceIndexed$1.L$1 = function3;
                            channelsKt__Channels_commonKt$reduceIndexed$1.L$2 = receiveChannel;
                            channelsKt__Channels_commonKt$reduceIndexed$1.L$3 = th2;
                            channelsKt__Channels_commonKt$reduceIndexed$1.L$4 = receiveChannel3;
                            channelsKt__Channels_commonKt$reduceIndexed$1.L$5 = channelIterator;
                            channelsKt__Channels_commonKt$reduceIndexed$1.I$0 = i2;
                            channelsKt__Channels_commonKt$reduceIndexed$1.L$6 = invoke;
                            channelsKt__Channels_commonKt$reduceIndexed$1.label = i4;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$reduceIndexed$1);
                            if (hasNext != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            receiveChannel = receiveChannel;
                            obj2 = invoke;
                            obj = hasNext;
                            if (!((Boolean) obj).booleanValue()) {
                                return obj2;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        try {
                            throw th;
                        } finally {
                            InlineMarker.finallyStart(i5);
                            ChannelsKt.cancelConsumed(receiveChannel, th);
                            InlineMarker.finallyEnd(i5);
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (!((Boolean) obj).booleanValue()) {
                    invoke = channelIterator2.next();
                    i2 = 1;
                    channelIterator = channelIterator2;
                    channelsKt__Channels_commonKt$reduceIndexed$1.L$0 = receiveChannel2;
                    channelsKt__Channels_commonKt$reduceIndexed$1.L$1 = function3;
                    channelsKt__Channels_commonKt$reduceIndexed$1.L$2 = receiveChannel;
                    channelsKt__Channels_commonKt$reduceIndexed$1.L$3 = th2;
                    channelsKt__Channels_commonKt$reduceIndexed$1.L$4 = receiveChannel3;
                    channelsKt__Channels_commonKt$reduceIndexed$1.L$5 = channelIterator;
                    channelsKt__Channels_commonKt$reduceIndexed$1.I$0 = i2;
                    channelsKt__Channels_commonKt$reduceIndexed$1.L$6 = invoke;
                    channelsKt__Channels_commonKt$reduceIndexed$1.label = i4;
                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$reduceIndexed$1);
                    if (hasNext != coroutine_suspended) {
                    }
                } else {
                    throw new UnsupportedOperationException("Empty channel can't be reduced.");
                }
            }
        }
        channelsKt__Channels_commonKt$reduceIndexed$1 = new ChannelsKt__Channels_commonKt$reduceIndexed$1(continuation);
        obj = channelsKt__Channels_commonKt$reduceIndexed$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$reduceIndexed$1.label;
        int i42 = 2;
        int i52 = 1;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object reduceIndexed$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function3 function3, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            InlineMarker.mark(0);
            Object hasNext = it2.hasNext(continuation);
            InlineMarker.mark(1);
            if (((Boolean) hasNext).booleanValue()) {
                Object next = it2.next();
                int i = 1;
                while (true) {
                    InlineMarker.mark(0);
                    Object hasNext2 = it2.hasNext(continuation);
                    InlineMarker.mark(1);
                    if (((Boolean) hasNext2).booleanValue()) {
                        Integer valueOf = Integer.valueOf(i);
                        i++;
                        next = function3.invoke(valueOf, next, it2.next());
                    } else {
                        InlineMarker.finallyStart(2);
                        ChannelsKt.cancelConsumed(receiveChannel, null);
                        InlineMarker.finallyEnd(2);
                        return next;
                    }
                }
            } else {
                throw new UnsupportedOperationException("Empty channel can't be reduced.");
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009b A[Catch: all -> 0x00c3, TryCatch #1 {all -> 0x00c3, blocks: (B:21:0x0076, B:25:0x0093, B:27:0x009b, B:28:0x00b1), top: B:40:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b1 A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #1 {all -> 0x00c3, blocks: (B:21:0x0076, B:25:0x0093, B:27:0x009b, B:28:0x00b1), top: B:40:0x0093 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008f -> B:40:0x0093). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object sumBy(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Integer> function1, @NotNull Continuation<? super Integer> continuation) {
        ChannelsKt__Channels_commonKt$sumBy$1 channelsKt__Channels_commonKt$sumBy$1;
        Object coroutine_suspended;
        int i;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel2;
        ReceiveChannel<? extends E> receiveChannel3;
        Ref.IntRef intRef;
        ReceiveChannel<? extends E> receiveChannel4;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel5;
        Function1<? super E, Integer> function12;
        Object obj;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$sumBy$1) {
                channelsKt__Channels_commonKt$sumBy$1 = (ChannelsKt__Channels_commonKt$sumBy$1) continuation;
                int i2 = channelsKt__Channels_commonKt$sumBy$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$sumBy$1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$sumBy$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$sumBy$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        Ref.IntRef intRef2 = new Ref.IntRef();
                        intRef2.element = 0;
                        th2 = null;
                        try {
                            receiveChannel4 = receiveChannel;
                            intRef = intRef2;
                            obj = coroutine_suspended;
                            receiveChannel5 = receiveChannel4;
                            function12 = function1;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel3 = receiveChannel5;
                            receiveChannel2 = receiveChannel3;
                            channelsKt__Channels_commonKt$sumBy$1.L$0 = receiveChannel3;
                            channelsKt__Channels_commonKt$sumBy$1.L$1 = function12;
                            channelsKt__Channels_commonKt$sumBy$1.L$2 = intRef;
                            channelsKt__Channels_commonKt$sumBy$1.L$3 = receiveChannel5;
                            channelsKt__Channels_commonKt$sumBy$1.L$4 = receiveChannel2;
                            channelsKt__Channels_commonKt$sumBy$1.L$5 = th2;
                            channelsKt__Channels_commonKt$sumBy$1.L$6 = receiveChannel4;
                            channelsKt__Channels_commonKt$sumBy$1.L$7 = channelIterator;
                            channelsKt__Channels_commonKt$sumBy$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$sumBy$1);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel2 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$sumBy$1.L$7;
                        receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$sumBy$1.L$6;
                        th2 = (Throwable) channelsKt__Channels_commonKt$sumBy$1.L$5;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$sumBy$1.L$4;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$sumBy$1.L$3;
                        intRef = (Ref.IntRef) channelsKt__Channels_commonKt$sumBy$1.L$2;
                        Function1<? super E, Integer> function13 = (Function1) channelsKt__Channels_commonKt$sumBy$1.L$1;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$sumBy$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel2 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            try {
                                if (!((Boolean) obj2).booleanValue()) {
                                    intRef.element += function13.invoke((Object) channelIterator3.next()).intValue();
                                    function12 = function13;
                                    channelIterator = channelIterator3;
                                    channelsKt__Channels_commonKt$sumBy$1.L$0 = receiveChannel3;
                                    channelsKt__Channels_commonKt$sumBy$1.L$1 = function12;
                                    channelsKt__Channels_commonKt$sumBy$1.L$2 = intRef;
                                    channelsKt__Channels_commonKt$sumBy$1.L$3 = receiveChannel5;
                                    channelsKt__Channels_commonKt$sumBy$1.L$4 = receiveChannel2;
                                    channelsKt__Channels_commonKt$sumBy$1.L$5 = th2;
                                    channelsKt__Channels_commonKt$sumBy$1.L$6 = receiveChannel4;
                                    channelsKt__Channels_commonKt$sumBy$1.L$7 = channelIterator;
                                    channelsKt__Channels_commonKt$sumBy$1.label = 1;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$sumBy$1);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    function13 = function12;
                                    obj2 = hasNext;
                                    obj = obj;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj2).booleanValue()) {
                                        Unit unit = Unit.INSTANCE;
                                        InlineMarker.finallyStart(1);
                                        ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                        InlineMarker.finallyEnd(1);
                                        return Boxing.boxInt(intRef.element);
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            receiveChannel2 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th;
                }
            }
            throw th;
        } catch (Throwable th6) {
            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(receiveChannel2, th);
            InlineMarker.finallyEnd(1);
            throw th6;
        }
        channelsKt__Channels_commonKt$sumBy$1 = new ChannelsKt__Channels_commonKt$sumBy$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$sumBy$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$sumBy$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:21:0x0083, B:25:0x00a1, B:27:0x00a9, B:28:0x00be), top: B:39:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00be A[Catch: all -> 0x00d0, TRY_LEAVE, TryCatch #0 {all -> 0x00d0, blocks: (B:21:0x0083, B:25:0x00a1, B:27:0x00a9, B:28:0x00be), top: B:39:0x00a1 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x009c -> B:39:0x00a1). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object sumByDouble(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Double> function1, @NotNull Continuation<? super Double> continuation) {
        ChannelsKt__Channels_commonKt$sumByDouble$1 channelsKt__Channels_commonKt$sumByDouble$1;
        Object coroutine_suspended;
        int i;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        Object obj;
        Ref.DoubleRef doubleRef;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th2;
        ReceiveChannel<? extends E> receiveChannel4;
        Function1<? super E, Double> function12;
        ReceiveChannel<? extends E> receiveChannel5;
        ChannelIterator<? extends E> channelIterator;
        Object hasNext;
        if (continuation instanceof ChannelsKt__Channels_commonKt$sumByDouble$1) {
            channelsKt__Channels_commonKt$sumByDouble$1 = (ChannelsKt__Channels_commonKt$sumByDouble$1) continuation;
            int i2 = channelsKt__Channels_commonKt$sumByDouble$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$sumByDouble$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = channelsKt__Channels_commonKt$sumByDouble$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = channelsKt__Channels_commonKt$sumByDouble$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    Ref.DoubleRef doubleRef2 = new Ref.DoubleRef();
                    doubleRef2.element = 0.0d;
                    th2 = null;
                    try {
                        receiveChannel2 = receiveChannel;
                        receiveChannel3 = receiveChannel2;
                        doubleRef = doubleRef2;
                        obj = coroutine_suspended;
                        channelIterator = receiveChannel.iterator();
                        receiveChannel5 = receiveChannel3;
                        receiveChannel4 = receiveChannel5;
                        function12 = function1;
                        channelsKt__Channels_commonKt$sumByDouble$1.L$0 = receiveChannel5;
                        channelsKt__Channels_commonKt$sumByDouble$1.L$1 = function12;
                        channelsKt__Channels_commonKt$sumByDouble$1.L$2 = doubleRef;
                        channelsKt__Channels_commonKt$sumByDouble$1.L$3 = receiveChannel4;
                        channelsKt__Channels_commonKt$sumByDouble$1.L$4 = receiveChannel2;
                        channelsKt__Channels_commonKt$sumByDouble$1.L$5 = th2;
                        channelsKt__Channels_commonKt$sumByDouble$1.L$6 = receiveChannel3;
                        channelsKt__Channels_commonKt$sumByDouble$1.L$7 = channelIterator;
                        channelsKt__Channels_commonKt$sumByDouble$1.label = 1;
                        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$sumByDouble$1);
                        if (hasNext != obj) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel;
                        throw th;
                    }
                } else if (i == 1) {
                    ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$sumByDouble$1.L$7;
                    receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$sumByDouble$1.L$6;
                    th2 = (Throwable) channelsKt__Channels_commonKt$sumByDouble$1.L$5;
                    ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$sumByDouble$1.L$4;
                    receiveChannel4 = (ReceiveChannel) channelsKt__Channels_commonKt$sumByDouble$1.L$3;
                    doubleRef = (Ref.DoubleRef) channelsKt__Channels_commonKt$sumByDouble$1.L$2;
                    function12 = (Function1) channelsKt__Channels_commonKt$sumByDouble$1.L$1;
                    receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$sumByDouble$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        obj = coroutine_suspended;
                        receiveChannel2 = receiveChannel6;
                        ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                        try {
                            if (!((Boolean) obj2).booleanValue()) {
                                doubleRef.element += function12.invoke((Object) channelIterator3.next()).doubleValue();
                                channelIterator = channelIterator3;
                                channelsKt__Channels_commonKt$sumByDouble$1.L$0 = receiveChannel5;
                                channelsKt__Channels_commonKt$sumByDouble$1.L$1 = function12;
                                channelsKt__Channels_commonKt$sumByDouble$1.L$2 = doubleRef;
                                channelsKt__Channels_commonKt$sumByDouble$1.L$3 = receiveChannel4;
                                channelsKt__Channels_commonKt$sumByDouble$1.L$4 = receiveChannel2;
                                channelsKt__Channels_commonKt$sumByDouble$1.L$5 = th2;
                                channelsKt__Channels_commonKt$sumByDouble$1.L$6 = receiveChannel3;
                                channelsKt__Channels_commonKt$sumByDouble$1.L$7 = channelIterator;
                                channelsKt__Channels_commonKt$sumByDouble$1.label = 1;
                                hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$sumByDouble$1);
                                if (hasNext != obj) {
                                    return obj;
                                }
                                receiveChannel5 = receiveChannel5;
                                obj2 = hasNext;
                                channelIterator3 = channelIterator;
                                if (!((Boolean) obj2).booleanValue()) {
                                    Unit unit = Unit.INSTANCE;
                                    InlineMarker.finallyStart(1);
                                    ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                    InlineMarker.finallyEnd(1);
                                    return Boxing.boxDouble(doubleRef.element);
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                throw th;
                            } catch (Throwable th5) {
                                InlineMarker.finallyStart(1);
                                ChannelsKt.cancelConsumed(receiveChannel2, th);
                                InlineMarker.finallyEnd(1);
                                throw th5;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        receiveChannel2 = receiveChannel6;
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        channelsKt__Channels_commonKt$sumByDouble$1 = new ChannelsKt__Channels_commonKt$sumByDouble$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$sumByDouble$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$sumByDouble$1.label;
        if (i != 0) {
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E> ReceiveChannel<E> requireNoNulls(@NotNull ReceiveChannel<? extends E> receiveChannel) {
        ReceiveChannel<E> map$default;
        map$default = map$default(receiveChannel, null, new ChannelsKt__Channels_commonKt$requireNoNulls$1(receiveChannel, null), 1, null);
        return map$default;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3 A[Catch: all -> 0x00ce, TryCatch #3 {all -> 0x00ce, blocks: (B:21:0x007c, B:25:0x009b, B:27:0x00a3, B:29:0x00b3, B:30:0x00b7, B:32:0x00bd), top: B:48:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bd A[Catch: all -> 0x00ce, TRY_LEAVE, TryCatch #3 {all -> 0x00ce, blocks: (B:21:0x007c, B:25:0x009b, B:27:0x00a3, B:29:0x00b3, B:30:0x00b7, B:32:0x00bd), top: B:48:0x007c }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0097 -> B:25:0x009b). Please submit an issue!!! */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object partition(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Pair<? extends List<? extends E>, ? extends List<? extends E>>> continuation) {
        ChannelsKt__Channels_commonKt$partition$1 channelsKt__Channels_commonKt$partition$1;
        Object coroutine_suspended;
        int i;
        Function1<? super E, Boolean> function12;
        ReceiveChannel<? extends E> receiveChannel2;
        ChannelIterator<? extends E> channelIterator;
        Object obj;
        ArrayList arrayList;
        ArrayList arrayList2;
        ReceiveChannel<? extends E> receiveChannel3;
        Throwable th;
        ReceiveChannel<? extends E> receiveChannel4;
        ReceiveChannel<? extends E> receiveChannel5;
        Object hasNext;
        Throwable th2;
        try {
            if (continuation instanceof ChannelsKt__Channels_commonKt$partition$1) {
                channelsKt__Channels_commonKt$partition$1 = (ChannelsKt__Channels_commonKt$partition$1) continuation;
                int i2 = channelsKt__Channels_commonKt$partition$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    channelsKt__Channels_commonKt$partition$1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = channelsKt__Channels_commonKt$partition$1.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = channelsKt__Channels_commonKt$partition$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        ArrayList arrayList3 = new ArrayList();
                        th = null;
                        try {
                            arrayList = arrayList3;
                            obj = coroutine_suspended;
                            arrayList2 = new ArrayList();
                            receiveChannel5 = receiveChannel;
                            receiveChannel4 = receiveChannel5;
                            function12 = function1;
                            receiveChannel2 = receiveChannel4;
                            channelIterator = receiveChannel.iterator();
                            receiveChannel3 = receiveChannel2;
                            channelsKt__Channels_commonKt$partition$1.L$0 = receiveChannel2;
                            channelsKt__Channels_commonKt$partition$1.L$1 = function12;
                            channelsKt__Channels_commonKt$partition$1.L$2 = arrayList;
                            channelsKt__Channels_commonKt$partition$1.L$3 = arrayList2;
                            channelsKt__Channels_commonKt$partition$1.L$4 = receiveChannel5;
                            channelsKt__Channels_commonKt$partition$1.L$5 = receiveChannel4;
                            channelsKt__Channels_commonKt$partition$1.L$6 = th;
                            channelsKt__Channels_commonKt$partition$1.L$7 = receiveChannel3;
                            channelsKt__Channels_commonKt$partition$1.L$8 = channelIterator;
                            channelsKt__Channels_commonKt$partition$1.label = 1;
                            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$partition$1);
                            if (hasNext != obj) {
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            receiveChannel4 = receiveChannel;
                        }
                    } else if (i == 1) {
                        ChannelIterator<? extends E> channelIterator2 = (ChannelIterator) channelsKt__Channels_commonKt$partition$1.L$8;
                        receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$partition$1.L$7;
                        th = (Throwable) channelsKt__Channels_commonKt$partition$1.L$6;
                        ReceiveChannel<? extends E> receiveChannel6 = (ReceiveChannel) channelsKt__Channels_commonKt$partition$1.L$5;
                        receiveChannel5 = (ReceiveChannel) channelsKt__Channels_commonKt$partition$1.L$4;
                        arrayList2 = (ArrayList) channelsKt__Channels_commonKt$partition$1.L$3;
                        arrayList = (ArrayList) channelsKt__Channels_commonKt$partition$1.L$2;
                        Function1<? super E, Boolean> function13 = (Function1) channelsKt__Channels_commonKt$partition$1.L$1;
                        receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$partition$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            obj = coroutine_suspended;
                            receiveChannel4 = receiveChannel6;
                            ChannelIterator<? extends E> channelIterator3 = channelIterator2;
                            if (!((Boolean) obj2).booleanValue()) {
                                try {
                                    Object obj3 = (Object) channelIterator3.next();
                                    if (function13.invoke(obj3).booleanValue()) {
                                        arrayList.add(obj3);
                                    } else {
                                        arrayList2.add(obj3);
                                    }
                                    channelsKt__Channels_commonKt$partition$1.L$0 = receiveChannel2;
                                    channelsKt__Channels_commonKt$partition$1.L$1 = function12;
                                    channelsKt__Channels_commonKt$partition$1.L$2 = arrayList;
                                    channelsKt__Channels_commonKt$partition$1.L$3 = arrayList2;
                                    channelsKt__Channels_commonKt$partition$1.L$4 = receiveChannel5;
                                    channelsKt__Channels_commonKt$partition$1.L$5 = receiveChannel4;
                                    channelsKt__Channels_commonKt$partition$1.L$6 = th;
                                    channelsKt__Channels_commonKt$partition$1.L$7 = receiveChannel3;
                                    channelsKt__Channels_commonKt$partition$1.L$8 = channelIterator;
                                    channelsKt__Channels_commonKt$partition$1.label = 1;
                                    hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$partition$1);
                                    if (hasNext != obj) {
                                        return obj;
                                    }
                                    function13 = function12;
                                    obj2 = hasNext;
                                    obj = obj;
                                    channelIterator3 = channelIterator;
                                    if (!((Boolean) obj2).booleanValue()) {
                                        Unit unit = Unit.INSTANCE;
                                        InlineMarker.finallyStart(1);
                                        ChannelsKt.cancelConsumed(receiveChannel4, th);
                                        InlineMarker.finallyEnd(1);
                                        return new Pair(arrayList, arrayList2);
                                    }
                                } catch (Throwable th4) {
                                    th2 = th4;
                                }
                                function12 = function13;
                                channelIterator = channelIterator3;
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                            receiveChannel4 = receiveChannel6;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw th2;
                }
            }
            throw th2;
        } catch (Throwable th6) {
            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(receiveChannel4, th2);
            InlineMarker.finallyEnd(1);
            throw th6;
        }
        channelsKt__Channels_commonKt$partition$1 = new ChannelsKt__Channels_commonKt$partition$1(continuation);
        Object obj22 = channelsKt__Channels_commonKt$partition$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = channelsKt__Channels_commonKt$partition$1.label;
        if (i != 0) {
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object partition$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    if (((Boolean) function1.invoke(next)).booleanValue()) {
                        arrayList.add(next);
                    } else {
                        arrayList2.add(next);
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return new Pair(arrayList, arrayList2);
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E, R> ReceiveChannel<Pair<E, R>> zip(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull ReceiveChannel<? extends R> receiveChannel2) {
        ReceiveChannel<Pair<E, R>> zip$default;
        zip$default = zip$default(receiveChannel, receiveChannel2, null, ChannelsKt__Channels_commonKt$zip$1.INSTANCE, 2, null);
        return zip$default;
    }

    public static /* synthetic */ ReceiveChannel zip$default(ReceiveChannel receiveChannel, ReceiveChannel receiveChannel2, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.zip(receiveChannel, receiveChannel2, coroutineContext, function2);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    public static final <E, R, V> ReceiveChannel<V> zip(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull ReceiveChannel<? extends R> receiveChannel2, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super R, ? extends V> function2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, coroutineContext, 0, null, ChannelsKt.consumesAll(receiveChannel, receiveChannel2), new ChannelsKt__Channels_commonKt$zip$2(receiveChannel, receiveChannel2, function2, null), 6, null);
    }

    @ObsoleteCoroutinesApi
    @Nullable
    private static final Object consumeEach$$forInline(@NotNull BroadcastChannel broadcastChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        ReceiveChannel openSubscription = broadcastChannel.openSubscription();
        try {
            ChannelIterator it2 = openSubscription.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (!((Boolean) hasNext).booleanValue()) {
                    return Unit.INSTANCE;
                }
                function1.invoke(it2.next());
            }
        } finally {
            InlineMarker.finallyStart(1);
            ReceiveChannel.DefaultImpls.cancel$default(openSubscription, (CancellationException) null, 1, (Object) null);
            InlineMarker.finallyEnd(1);
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object consumeEachIndexed$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            int i = 0;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    i++;
                    function1.invoke(new IndexedValue(i, it2.next()));
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return Unit.INSTANCE;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object find$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        Object next;
        int i = 1;
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            do {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(i);
                th = null;
                if (((Boolean) hasNext).booleanValue()) {
                    next = it2.next();
                } else {
                    Unit unit = Unit.INSTANCE;
                    return th;
                }
            } while (!((Boolean) function1.invoke(next)).booleanValue());
            i = 2;
            return next;
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                InlineMarker.finallyStart(i);
                ChannelsKt.cancelConsumed(receiveChannel, th);
                InlineMarker.finallyEnd(i);
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object findLast$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            th = null;
            Object obj = th;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    if (((Boolean) function1.invoke(next)).booleanValue()) {
                        obj = next;
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    return obj;
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object first$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        Object next;
        int i = 1;
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            do {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(i);
                th = null;
                if (((Boolean) hasNext).booleanValue()) {
                    next = it2.next();
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(i);
                    ChannelsKt.cancelConsumed(receiveChannel, th);
                    InlineMarker.finallyEnd(i);
                    throw new NoSuchElementException("ReceiveChannel contains no element matching the predicate.");
                }
            } while (!((Boolean) function1.invoke(next)).booleanValue());
            i = 2;
            return next;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object firstOrNull$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        Object next;
        int i = 1;
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            do {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(i);
                th = null;
                if (((Boolean) hasNext).booleanValue()) {
                    next = it2.next();
                } else {
                    Unit unit = Unit.INSTANCE;
                    return th;
                }
            } while (!((Boolean) function1.invoke(next)).booleanValue());
            i = 2;
            return next;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object indexOfFirst$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        int i = 1;
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            int i2 = 0;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(i);
                th = null;
                if (!((Boolean) hasNext).booleanValue()) {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(i);
                    ChannelsKt.cancelConsumed(receiveChannel, th);
                    InlineMarker.finallyEnd(i);
                    return -1;
                } else if (((Boolean) function1.invoke(it2.next())).booleanValue()) {
                    i = 2;
                    return Integer.valueOf(i2);
                } else {
                    i2++;
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object indexOfLast$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            int i = -1;
            int i2 = 0;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    if (((Boolean) function1.invoke(it2.next())).booleanValue()) {
                        i = i2;
                    }
                    i2++;
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return Integer.valueOf(i);
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object last$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            th = null;
            Object obj = th;
            boolean z = false;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (!((Boolean) hasNext).booleanValue()) {
                    break;
                }
                Object next = it2.next();
                if (((Boolean) function1.invoke(next)).booleanValue()) {
                    obj = next;
                    z = true;
                }
            }
            Unit unit = Unit.INSTANCE;
            if (z) {
                return obj;
            }
            throw new NoSuchElementException("ReceiveChannel contains no element matching the predicate.");
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object lastOrNull$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            th = null;
            Object obj = th;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    if (((Boolean) function1.invoke(next)).booleanValue()) {
                        obj = next;
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    return obj;
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object single$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            th = null;
            Object obj = th;
            boolean z = false;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    if (((Boolean) function1.invoke(next)).booleanValue()) {
                        if (!z) {
                            obj = next;
                            z = true;
                        } else {
                            throw new IllegalArgumentException("ReceiveChannel contains more than one matching element.");
                        }
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    if (z) {
                        return obj;
                    }
                    throw new NoSuchElementException("ReceiveChannel contains no element matching the predicate.");
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003b, code lost:
        r9 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
        if (r4 != false) goto L_0x0049;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
        return r5;
     */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final Object singleOrNull$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        int i = 1;
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            th = null;
            Object obj = th;
            boolean z = false;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(i);
                if (!((Boolean) hasNext).booleanValue()) {
                    break;
                }
                Object next = it2.next();
                if (((Boolean) function1.invoke(next)).booleanValue()) {
                    if (z) {
                        i = 2;
                        return th;
                    }
                    obj = next;
                    z = true;
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object filterIndexedTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Collection collection, @NotNull Function2 function2, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            int i = 0;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    i++;
                    IndexedValue indexedValue = new IndexedValue(i, it2.next());
                    int component1 = indexedValue.component1();
                    Object component2 = indexedValue.component2();
                    if (((Boolean) function2.invoke(Integer.valueOf(component1), component2)).booleanValue()) {
                        collection.add(component2);
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return collection;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object filterIndexedTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull SendChannel sendChannel, @NotNull Function2 function2, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            int i = 0;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    i++;
                    IndexedValue indexedValue = new IndexedValue(i, it2.next());
                    int component1 = indexedValue.component1();
                    Object component2 = indexedValue.component2();
                    if (((Boolean) function2.invoke(Integer.valueOf(component1), component2)).booleanValue()) {
                        InlineMarker.mark(0);
                        sendChannel.send(component2, continuation);
                        InlineMarker.mark(2);
                        InlineMarker.mark(1);
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return sendChannel;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object filterNotTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Collection collection, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    if (!((Boolean) function1.invoke(next)).booleanValue()) {
                        collection.add(next);
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return collection;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object filterNotTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull SendChannel sendChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    if (!((Boolean) function1.invoke(next)).booleanValue()) {
                        InlineMarker.mark(0);
                        sendChannel.send(next, continuation);
                        InlineMarker.mark(2);
                        InlineMarker.mark(1);
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return sendChannel;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object filterTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Collection collection, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    if (((Boolean) function1.invoke(next)).booleanValue()) {
                        collection.add(next);
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return collection;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object filterTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull SendChannel sendChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    if (((Boolean) function1.invoke(next)).booleanValue()) {
                        InlineMarker.mark(0);
                        sendChannel.send(next, continuation);
                        InlineMarker.mark(2);
                        InlineMarker.mark(1);
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return sendChannel;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object associateByTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Map map, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    map.put(function1.invoke(next), next);
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return map;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object associateByTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Map map, @NotNull Function1 function1, @NotNull Function1 function12, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    map.put(function1.invoke(next), function12.invoke(next));
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return map;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object associateTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Map map, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Pair pair = (Pair) function1.invoke(it2.next());
                    map.put(pair.getFirst(), pair.getSecond());
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return map;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object groupByTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Map map, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    Object invoke = function1.invoke(next);
                    Object obj = map.get(invoke);
                    if (obj == null) {
                        obj = new ArrayList();
                        map.put(invoke, obj);
                    }
                    ((List) obj).add(next);
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return map;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object groupByTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Map map, @NotNull Function1 function1, @NotNull Function1 function12, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object next = it2.next();
                    Object invoke = function1.invoke(next);
                    Object obj = map.get(invoke);
                    if (obj == null) {
                        obj = new ArrayList();
                        map.put(invoke, obj);
                    }
                    ((List) obj).add(function12.invoke(next));
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return map;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object mapIndexedNotNullTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Collection collection, @NotNull Function2 function2, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            int i = 0;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    i++;
                    IndexedValue indexedValue = new IndexedValue(i, it2.next());
                    int component1 = indexedValue.component1();
                    Object invoke = function2.invoke(Integer.valueOf(component1), indexedValue.component2());
                    if (invoke != null) {
                        collection.add(invoke);
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return collection;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object mapIndexedNotNullTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull SendChannel sendChannel, @NotNull Function2 function2, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            int i = 0;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    i++;
                    IndexedValue indexedValue = new IndexedValue(i, it2.next());
                    int component1 = indexedValue.component1();
                    Object invoke = function2.invoke(Integer.valueOf(component1), indexedValue.component2());
                    if (invoke != null) {
                        InlineMarker.mark(0);
                        sendChannel.send(invoke, continuation);
                        InlineMarker.mark(2);
                        InlineMarker.mark(1);
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return sendChannel;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object mapIndexedTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Collection collection, @NotNull Function2 function2, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            int i = 0;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    i++;
                    collection.add(function2.invoke(Integer.valueOf(i), it2.next()));
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return collection;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object mapIndexedTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull SendChannel sendChannel, @NotNull Function2 function2, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            int i = 0;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    i++;
                    Object invoke = function2.invoke(Integer.valueOf(i), it2.next());
                    InlineMarker.mark(0);
                    sendChannel.send(invoke, continuation);
                    InlineMarker.mark(2);
                    InlineMarker.mark(1);
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return sendChannel;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object mapNotNullTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Collection collection, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object invoke = function1.invoke(it2.next());
                    if (invoke != null) {
                        collection.add(invoke);
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return collection;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object mapNotNullTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull SendChannel sendChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object invoke = function1.invoke(it2.next());
                    if (invoke != null) {
                        InlineMarker.mark(0);
                        sendChannel.send(invoke, continuation);
                        InlineMarker.mark(2);
                        InlineMarker.mark(1);
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return sendChannel;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object mapTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Collection collection, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    collection.add(function1.invoke(it2.next()));
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return collection;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object mapTo$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull SendChannel sendChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    Object invoke = function1.invoke(it2.next());
                    InlineMarker.mark(0);
                    sendChannel.send(invoke, continuation);
                    InlineMarker.mark(2);
                    InlineMarker.mark(1);
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return sendChannel;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [int, boolean] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final Object all$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        Throwable th;
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            do {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (!((Boolean) hasNext).booleanValue()) {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return Boolean.valueOf(true);
                }
            } while (((Boolean) function1.invoke(it2.next())).booleanValue());
            return false;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [int, boolean] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final Object any$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        Throwable th;
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            do {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (!((Boolean) hasNext).booleanValue()) {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return false;
                }
            } while (!((Boolean) function1.invoke(it2.next())).booleanValue());
            return Boolean.valueOf(true);
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object count$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            int i = 0;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (!((Boolean) hasNext).booleanValue()) {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return Integer.valueOf(i);
                } else if (((Boolean) function1.invoke(it2.next())).booleanValue()) {
                    i++;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object fold$$forInline(@NotNull ReceiveChannel receiveChannel, Object obj, @NotNull Function2 function2, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    obj = function2.invoke(obj, it2.next());
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return obj;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object foldIndexed$$forInline(@NotNull ReceiveChannel receiveChannel, Object obj, @NotNull Function3 function3, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            Object obj2 = obj;
            int i = 0;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    i++;
                    obj2 = function3.invoke(Integer.valueOf(i), obj2, it2.next());
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return obj2;
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [int, boolean] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final Object none$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        Throwable th;
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            do {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (!((Boolean) hasNext).booleanValue()) {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return Boolean.valueOf(true);
                }
            } while (!((Boolean) function1.invoke(it2.next())).booleanValue());
            return false;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object sumBy$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            int i = 0;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    i += ((Number) function1.invoke(it2.next())).intValue();
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return Integer.valueOf(i);
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    private static final Object sumByDouble$$forInline(@NotNull ReceiveChannel receiveChannel, @NotNull Function1 function1, @NotNull Continuation continuation) {
        try {
            ChannelIterator it2 = receiveChannel.iterator();
            double d = 0.0d;
            while (true) {
                InlineMarker.mark(0);
                Object hasNext = it2.hasNext(continuation);
                InlineMarker.mark(1);
                if (((Boolean) hasNext).booleanValue()) {
                    d += ((Number) function1.invoke(it2.next())).doubleValue();
                } else {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannel, null);
                    InlineMarker.finallyEnd(1);
                    return Double.valueOf(d);
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }
}
