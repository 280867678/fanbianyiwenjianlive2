package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.measurement.p199a.C3476a;
import com.lzy.okgo.cache.CacheEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Annotations;
import kotlin.DeprecationLevel;
import kotlin.Exceptions;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbes;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.Concurrent;
import kotlinx.coroutines.internal.LockFreeLinkedList;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OpDescriptor;
import kotlinx.coroutines.internal.StackTraceRecovery;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.p318a.C5942a;
import kotlinx.coroutines.p318a.Undispatched;
import kotlinx.coroutines.selects.SelectClause0;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: JobSupport.kt */
@Annotations(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0006Ð\u0001Ñ\u0001Ò\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u0004\u0018\u00010\tH\u0080@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u0004\u0018\u00010\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b$\u0010\"J\u0019\u0010&\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b&\u0010'J\u001f\u0010&\u001a\u00020\u00152\u000e\u0010%\u001a\n\u0018\u00010(j\u0004\u0018\u0001`)H\u0016¢\u0006\u0004\b&\u0010*J\u0017\u0010+\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b+\u0010'J\u0019\u0010.\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b/\u0010'J\u0019\u00100\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b0\u0010-J\u0017\u00101\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0011H\u0002¢\u0006\u0004\b1\u0010'J\u0017\u00102\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0011H\u0016¢\u0006\u0004\b2\u0010'J)\u00105\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b5\u00106J)\u0010;\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u0002072\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u0004\u0018\u0001082\u0006\u0010\u0018\u001a\u000203H\u0002¢\u0006\u0004\bB\u0010CJ\u0011\u0010D\u001a\u00060(j\u0002`)¢\u0006\u0004\bD\u0010EJ\u0013\u0010F\u001a\u00060(j\u0002`)H\u0016¢\u0006\u0004\bF\u0010EJ\u0011\u0010I\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\bG\u0010HJ\u000f\u0010J\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bJ\u0010KJ'\u0010L\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0018\u001a\u0002072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0002¢\u0006\u0004\bL\u0010MJ\u0019\u0010N\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u000203H\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u0011H\u0014¢\u0006\u0004\bQ\u0010'J\u0017\u0010T\u001a\u00020\u00152\u0006\u0010P\u001a\u00020\u0011H\u0010¢\u0006\u0004\bR\u0010SJ\u0019\u0010X\u001a\u00020\u00152\b\u0010U\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\bV\u0010WJF\u0010a\u001a\u00020`2\u0006\u0010Y\u001a\u00020\u00052\u0006\u0010Z\u001a\u00020\u00052'\u0010_\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00150[j\u0002`^¢\u0006\u0004\ba\u0010bJ6\u0010a\u001a\u00020`2'\u0010_\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00150[j\u0002`^¢\u0006\u0004\ba\u0010cJ\u0013\u0010d\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\bd\u0010\"J\u000f\u0010e\u001a\u00020\u0005H\u0002¢\u0006\u0004\be\u0010fJ\u0013\u0010g\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0004\bg\u0010\"J&\u0010j\u001a\u00020i2\u0014\u0010h\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00150[H\u0082\b¢\u0006\u0004\bj\u0010kJ\u0019\u0010l\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bl\u0010-J\u0019\u0010n\u001a\u00020\u00052\b\u0010:\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\bm\u0010-J!\u0010q\u001a\u00020\u00052\b\u0010:\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\bo\u0010pJD\u0010r\u001a\u0006\u0012\u0002\b\u00030\r2'\u0010_\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00150[j\u0002`^2\u0006\u0010Y\u001a\u00020\u0005H\u0002¢\u0006\u0004\br\u0010sJ\u000f\u0010w\u001a\u00020tH\u0010¢\u0006\u0004\bu\u0010vJ\u001f\u0010x\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0011H\u0002¢\u0006\u0004\bx\u0010yJ2\u0010{\u001a\u00020\u0015\"\u000e\b\u0000\u0010z\u0018\u0001*\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0082\b¢\u0006\u0004\b{\u0010yJ\u0019\u0010Y\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\bY\u0010SJ\u0019\u0010|\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b|\u0010}J\u0010\u0010\u0080\u0001\u001a\u00020\u0015H\u0010¢\u0006\u0004\b~\u0010\u007fJ\u0019\u0010\u0082\u0001\u001a\u00020\u00152\u0007\u0010\u0081\u0001\u001a\u00020\u0003¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001b\u0010\u0085\u0001\u001a\u00020\u00152\u0007\u0010\u0018\u001a\u00030\u0084\u0001H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001e\u0010\u0087\u0001\u001a\u00020\u00152\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001JI\u0010\u008d\u0001\u001a\u00020\u0015\"\u0005\b\u0000\u0010\u0089\u00012\u000e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u008a\u00012\u001d\u0010h\u001a\u0019\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000\u008c\u0001\u0012\u0006\u0012\u0004\u0018\u00010\t0[ø\u0001\u0000¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001JX\u0010\u0092\u0001\u001a\u00020\u0015\"\u0004\b\u0000\u0010z\"\u0005\b\u0001\u0010\u0089\u00012\u000e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u008a\u00012$\u0010h\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u008c\u0001\u0012\u0006\u0012\u0004\u0018\u00010\t0\u008f\u0001H\u0000ø\u0001\u0000¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001e\u0010\u0094\u0001\u001a\u00020\u00152\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0000¢\u0006\u0006\b\u0093\u0001\u0010\u0088\u0001JX\u0010\u0096\u0001\u001a\u00020\u0015\"\u0004\b\u0000\u0010z\"\u0005\b\u0001\u0010\u0089\u00012\u000e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u008a\u00012$\u0010h\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u008c\u0001\u0012\u0006\u0012\u0004\u0018\u00010\t0\u008f\u0001H\u0000ø\u0001\u0000¢\u0006\u0006\b\u0095\u0001\u0010\u0091\u0001J\u000f\u0010\u0097\u0001\u001a\u00020\u0005¢\u0006\u0005\b\u0097\u0001\u0010fJ\u001c\u0010\u0098\u0001\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001c\u0010\u009a\u0001\u001a\u00020t2\b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0011\u0010\u009c\u0001\u001a\u00020tH\u0007¢\u0006\u0005\b\u009c\u0001\u0010vJ\u0011\u0010\u009d\u0001\u001a\u00020tH\u0016¢\u0006\u0005\b\u009d\u0001\u0010vJ,\u0010\u009e\u0001\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J,\u0010 \u0001\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J\"\u0010¢\u0001\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u0002032\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J.\u0010¤\u0001\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\b\u0010:\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J,\u0010¦\u0001\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u0002032\b\u0010:\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J-\u0010¨\u0001\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u0002072\u0006\u0010\u001d\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\tH\u0082\u0010¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0019\u0010«\u0001\u001a\u0004\u0018\u000108*\u00030ª\u0001H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001f\u0010\u00ad\u0001\u001a\u00020\u0015*\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0005\b\u00ad\u0001\u0010yJ'\u0010¯\u0001\u001a\u00060(j\u0002`)*\u00020\u00112\u000b\b\u0002\u0010®\u0001\u001a\u0004\u0018\u00010tH\u0004¢\u0006\u0006\b¯\u0001\u0010°\u0001R\u001d\u0010´\u0001\u001a\t\u0012\u0004\u0012\u00020\u00010±\u00018F@\u0006¢\u0006\b\u001a\u0006\b²\u0001\u0010³\u0001R\u001a\u0010¶\u0001\u001a\u0004\u0018\u00010\u00118D@\u0004X\u0084\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010KR\u0018\u0010¸\u0001\u001a\u00020\u00058D@\u0004X\u0084\u0004¢\u0006\u0007\u001a\u0005\b·\u0001\u0010fR\u0018\u0010º\u0001\u001a\u00020\u00058P@\u0010X\u0090\u0004¢\u0006\u0007\u001a\u0005\b¹\u0001\u0010fR\u0018\u0010»\u0001\u001a\u00020\u00058V@\u0016X\u0096\u0004¢\u0006\u0007\u001a\u0005\b»\u0001\u0010fR\u0015\u0010¼\u0001\u001a\u00020\u00058F@\u0006¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010fR\u0015\u0010½\u0001\u001a\u00020\u00058F@\u0006¢\u0006\u0007\u001a\u0005\b½\u0001\u0010fR\u0015\u0010¾\u0001\u001a\u00020\u00058F@\u0006¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010fR\u0018\u0010¿\u0001\u001a\u00020\u00058T@\u0014X\u0094\u0004¢\u0006\u0007\u001a\u0005\b¿\u0001\u0010fR\u001b\u0010Ã\u0001\u001a\u0007\u0012\u0002\b\u00030À\u00018F@\u0006¢\u0006\b\u001a\u0006\bÁ\u0001\u0010Â\u0001R\u0018\u0010Å\u0001\u001a\u00020\u00058P@\u0010X\u0090\u0004¢\u0006\u0007\u001a\u0005\bÄ\u0001\u0010fR\u0016\u0010È\u0001\u001a\u00020\u00048F@\u0006¢\u0006\b\u001a\u0006\bÆ\u0001\u0010Ç\u0001R\u001b\u0010É\u0001\u001a\u0004\u0018\u00010\u001e8\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\t8@@\u0000X\u0080\u0004¢\u0006\u0007\u001a\u0005\bË\u0001\u0010HR \u0010Í\u0001\u001a\u0004\u0018\u00010\u0011*\u0004\u0018\u00010\t8B@\u0002X\u0082\u0004¢\u0006\u0007\u001a\u0005\bÌ\u0001\u0010>R\u001d\u0010Î\u0001\u001a\u00020\u0005*\u0002038B@\u0002X\u0082\u0004¢\u0006\b\u001a\u0006\bÎ\u0001\u0010Ï\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006Ó\u0001"}, m3936d2 = {"Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/ChildJob;", "Lkotlinx/coroutines/ParentJob;", "Lkotlinx/coroutines/selects/SelectClause0;", "", C3476a.C3477a.f20636n, "<init>", "(Z)V", "", "expect", "Lkotlinx/coroutines/NodeList;", "list", "Lkotlinx/coroutines/JobNode;", "node", "addLastAtomic", "(Ljava/lang/Object;Lkotlinx/coroutines/NodeList;Lkotlinx/coroutines/JobNode;)Z", "", "rootCause", "", "exceptions", "", "addSuppressedExceptions", "(Ljava/lang/Throwable;Ljava/util/List;)V", "state", "", "mode", "afterCompletionInternal", "(Ljava/lang/Object;I)V", "child", "Lkotlinx/coroutines/ChildHandle;", "attachChild", "(Lkotlinx/coroutines/ChildJob;)Lkotlinx/coroutines/ChildHandle;", "awaitInternal$kotlinx_coroutines_core", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitInternal", "awaitSuspend", "cause", "cancel", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "(Ljava/util/concurrent/CancellationException;)V", "cancelCoroutine", "cancelImpl$kotlinx_coroutines_core", "(Ljava/lang/Object;)Z", "cancelImpl", "cancelInternal", "cancelMakeCompleting", "cancelParent", "childCancelled", "Lkotlinx/coroutines/Incomplete;", "update", "completeStateFinalization", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;I)V", "Lkotlinx/coroutines/JobSupport$Finishing;", "Lkotlinx/coroutines/ChildHandleNode;", "lastChild", "proposedUpdate", "continueCompleting", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "createCauseException", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "Lkotlinx/coroutines/JobCancellationException;", "createJobCancellationException", "()Lkotlinx/coroutines/JobCancellationException;", "firstChild", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/ChildHandleNode;", "getCancellationException", "()Ljava/util/concurrent/CancellationException;", "getChildJobCancellationCause", "getCompletedInternal$kotlinx_coroutines_core", "()Ljava/lang/Object;", "getCompletedInternal", "getCompletionExceptionOrNull", "()Ljava/lang/Throwable;", "getFinalRootCause", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/util/List;)Ljava/lang/Throwable;", "getOrPromoteCancellingList", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/NodeList;", "exception", "handleJobException", "handleOnCompletionException$kotlinx_coroutines_core", "(Ljava/lang/Throwable;)V", "handleOnCompletionException", "parent", "initParentJobInternal$kotlinx_coroutines_core", "(Lkotlinx/coroutines/Job;)V", "initParentJobInternal", "onCancelling", "invokeImmediately", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lkotlinx/coroutines/DisposableHandle;", "invokeOnCompletion", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "join", "joinInternal", "()Z", "joinSuspend", "block", "", "loopOnState", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Void;", "makeCancelling", "makeCompleting$kotlinx_coroutines_core", "makeCompleting", "makeCompletingOnce$kotlinx_coroutines_core", "(Ljava/lang/Object;I)Z", "makeCompletingOnce", "makeNode", "(Lkotlin/jvm/functions/Function1;Z)Lkotlinx/coroutines/JobNode;", "", "nameString$kotlinx_coroutines_core", "()Ljava/lang/String;", "nameString", "notifyCancelling", "(Lkotlinx/coroutines/NodeList;Ljava/lang/Throwable;)V", ExifInterface.f4753er, "notifyHandlers", "onCompletionInternal", "(Ljava/lang/Object;)V", "onStartInternal$kotlinx_coroutines_core", "()V", "onStartInternal", "parentJob", "parentCancelled", "(Lkotlinx/coroutines/ParentJob;)V", "Lkotlinx/coroutines/Empty;", "promoteEmptyToNodeList", "(Lkotlinx/coroutines/Empty;)V", "promoteSingleToNodeList", "(Lkotlinx/coroutines/JobNode;)V", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/coroutines/Continuation;", "registerSelectClause0", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "registerSelectClause1Internal$kotlinx_coroutines_core", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "registerSelectClause1Internal", "removeNode$kotlinx_coroutines_core", "removeNode", "selectAwaitCompletion$kotlinx_coroutines_core", "selectAwaitCompletion", TtmlNode.f17432L, "startInternal", "(Ljava/lang/Object;)I", "stateString", "(Ljava/lang/Object;)Ljava/lang/String;", "toDebugString", "toString", "tryFinalizeFinishingState", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/lang/Object;I)Z", "tryFinalizeSimpleState", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;I)Z", "tryMakeCancelling", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Throwable;)Z", "tryMakeCompleting", "(Ljava/lang/Object;Ljava/lang/Object;I)I", "tryMakeCompletingSlowPath", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;I)I", "tryWaitForChild", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "nextChild", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/ChildHandleNode;", "notifyCompletion", "message", "toCancellationException", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlin/sequences/Sequence;", "getChildren", "()Lkotlin/sequences/Sequence;", "children", "getCompletionCause", "completionCause", "getCompletionCauseHandled", "completionCauseHandled", "getHandlesException$kotlinx_coroutines_core", "handlesException", "isActive", "isCancelled", "isCompleted", "isCompletedExceptionally", "isScopedCoroutine", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", CacheEntity.KEY, "getOnCancelComplete$kotlinx_coroutines_core", "onCancelComplete", "getOnJoin", "()Lkotlinx/coroutines/selects/SelectClause0;", "onJoin", "parentHandle", "Lkotlinx/coroutines/ChildHandle;", "getState$kotlinx_coroutines_core", "getExceptionOrNull", "exceptionOrNull", "isCancelling", "(Lkotlinx/coroutines/Incomplete;)Z", "AwaitContinuation", "ChildCompletion", "Finishing", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.ck  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class JobSupport implements Job, ParentJob, SelectClause0, ChildJob {

    /* renamed from: a */
    private static final AtomicReferenceFieldUpdater f32112a = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state");
    private volatile Object _state;
    @JvmPlatformAnnotations
    @Nullable
    public volatile ChildHandle parentHandle;

    /* renamed from: X_ */
    public void mo3078X_() {
    }

    /* renamed from: Y_ */
    public boolean mo1957Y_() {
        return false;
    }

    /* renamed from: a */
    protected void mo2259a(@Nullable Object obj, int i) {
    }

    /* renamed from: b */
    protected void mo3058b(@Nullable Object obj) {
    }

    /* renamed from: d */
    public boolean mo3041d() {
        return true;
    }

    /* renamed from: f */
    protected void mo3032f(@Nullable Throwable th) {
    }

    /* renamed from: g */
    protected boolean mo2962g(@NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        return false;
    }

    /* renamed from: i */
    protected boolean mo2257i() {
        return false;
    }

    public JobSupport(boolean z) {
        this._state = z ? C6077cl.f32132j : C6077cl.f32131i;
    }

    @Override // kotlinx.coroutines.Job
    @Annotations(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    @NotNull
    /* renamed from: a */
    public Job mo3003a(@NotNull Job other) {
        Intrinsics.checkParameterIsNotNull(other, "other");
        return Job.C5979a.m3685a((Job) this, other);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <R> R fold(R r, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
        Intrinsics.checkParameterIsNotNull(operation, "operation");
        return (R) Job.C5979a.m3690a(this, r, operation);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @Nullable
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.Key<E> key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return (E) Job.C5979a.m3687a(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.Key<?> key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return Job.C5979a.m3683b(this, key);
    }

    @Override // kotlinx.coroutines.Job, kotlinx.coroutines.channels.ReceiveChannel
    @Annotations(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* renamed from: o */
    public /* synthetic */ void mo2991o() {
        mo3004a((CancellationException) null);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return Job.C5979a.m3686a(this, context);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public final CoroutineContext.Key<?> getKey() {
        return Job.f31993b;
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016¨\u0006\u0007¸\u0006\u0000"}, m3936d2 = {"kotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "prepare", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.ck$d */
    /* loaded from: classes2.dex */
    public static final class C6075d extends LockFreeLinkedListNode.AbstractC6346c {

        /* renamed from: a */
        final /* synthetic */ LockFreeLinkedListNode f32119a;

        /* renamed from: b */
        final /* synthetic */ JobSupport f32120b;

        /* renamed from: c */
        final /* synthetic */ Object f32121c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6075d(LockFreeLinkedListNode lVar, LockFreeLinkedListNode lVar2, JobSupport ckVar, Object obj) {
            super(lVar2);
            this.f32119a = lVar;
            this.f32120b = ckVar;
            this.f32121c = obj;
        }

        @Nullable
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Object mo2030a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (this.f32120b.m3026r() == this.f32121c) {
                return null;
            }
            return LockFreeLinkedList.m2351e();
        }
    }

    /* renamed from: b */
    public final void m3053b(@Nullable Job cdVar) {
        if (Debug.m3839a()) {
            if (!(this.parentHandle == null)) {
                throw new AssertionError();
            }
        }
        if (cdVar == null) {
            this.parentHandle = NonDisposableHandle.f32136a;
            return;
        }
        cdVar.mo2992n();
        ChildHandle a = cdVar.mo3002a((ChildJob) this);
        this.parentHandle = a;
        if (am_()) {
            a.mo2037a();
            this.parentHandle = NonDisposableHandle.f32136a;
        }
    }

    /* renamed from: b */
    private final Void m3056b(Function1<Object, Unit> function1) {
        while (true) {
            function1.invoke(m3026r());
        }
    }

    @Override // kotlinx.coroutines.Job
    /* renamed from: c */
    public boolean mo2996c() {
        Object r = m3026r();
        return (r instanceof Incomplete) && ((Incomplete) r).aa_();
    }

    @Override // kotlinx.coroutines.Job
    public final boolean am_() {
        return !(m3026r() instanceof Incomplete);
    }

    @Override // kotlinx.coroutines.Job
    public final boolean an_() {
        Object r = m3026r();
        return (r instanceof CompletedExceptionally) || ((r instanceof C6074c) && ((C6074c) r).m3017d());
    }

    /* renamed from: a */
    private final boolean m3066a(C6074c cVar, Object obj, int i) {
        boolean d;
        Throwable a;
        boolean z = false;
        if (!(m3026r() == cVar)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (!(!cVar.m3018c())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (cVar.isCompleting) {
            CompletedExceptionally abVar = (CompletedExceptionally) (!(obj instanceof CompletedExceptionally) ? null : obj);
            Throwable th = abVar != null ? abVar.f31873a : null;
            synchronized (cVar) {
                d = cVar.m3017d();
                List<Throwable> a2 = cVar.m3020a(th);
                a = m3065a(cVar, a2);
                if (a != null) {
                    m3073a(a, a2);
                }
            }
            if (!(a == null || a == th)) {
                obj = new CompletedExceptionally(a, false, 2, null);
            }
            if (a != null) {
                if (m3028h(a) || mo2962g(a)) {
                    z = true;
                }
                if (z) {
                    if (obj != null) {
                        ((CompletedExceptionally) obj).m3890c();
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                    }
                }
            }
            if (!d) {
                mo3032f(a);
            }
            mo3058b(obj);
            if (f32112a.compareAndSet(this, cVar, C6077cl.m3013a(obj))) {
                m3054b(cVar, obj, i);
                return true;
            }
            throw new IllegalArgumentException(("Unexpected state: " + this._state + ", expected: " + cVar + ", update: " + obj).toString());
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    /* renamed from: a */
    private final Throwable m3065a(C6074c cVar, List<? extends Throwable> list) {
        Object obj;
        boolean z;
        if (!list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (!(((Throwable) obj) instanceof CancellationException)) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            Throwable th = (Throwable) obj;
            return th != null ? th : (Throwable) list.get(0);
        } else if (cVar.m3017d()) {
            return m3031g();
        } else {
            return null;
        }
    }

    /* renamed from: a */
    private final void m3073a(Throwable th, List<? extends Throwable> list) {
        if (list.size() > 1) {
            Set a = Concurrent.m2377a(list.size());
            Throwable b = StackTraceRecovery.m2445b(th);
            for (Throwable th2 : list) {
                Throwable b2 = StackTraceRecovery.m2445b(th2);
                if (b2 != th && b2 != b && !(b2 instanceof CancellationException) && a.add(b2)) {
                    Exceptions.addSuppressed(th, b2);
                }
            }
        }
    }

    /* renamed from: a */
    private final boolean m3069a(Incomplete byVar, Object obj, int i) {
        if (Debug.m3839a()) {
            if (!((byVar instanceof Empty) || (byVar instanceof JobNode))) {
                throw new AssertionError();
            }
        }
        if (Debug.m3839a()) {
            if (!(!(obj instanceof CompletedExceptionally))) {
                throw new AssertionError();
            }
        }
        if (!f32112a.compareAndSet(this, byVar, C6077cl.m3013a(obj))) {
            return false;
        }
        mo3032f((Throwable) null);
        mo3058b(obj);
        m3054b(byVar, obj, i);
        return true;
    }

    /* renamed from: b */
    private final void m3054b(Incomplete byVar, Object obj, int i) {
        ChildHandle tVar = this.parentHandle;
        if (tVar != null) {
            tVar.mo2037a();
            this.parentHandle = NonDisposableHandle.f32136a;
        }
        Throwable th = null;
        CompletedExceptionally abVar = (CompletedExceptionally) (!(obj instanceof CompletedExceptionally) ? null : obj);
        if (abVar != null) {
            th = abVar.f31873a;
        }
        if (byVar instanceof JobNode) {
            try {
                ((JobNode) byVar).mo1983a(th);
            } catch (Throwable th2) {
                mo3059a_(new CompletionHandlerException("Exception in completion handler " + byVar + " for " + this, th2));
            }
        } else {
            NodeList ab_ = byVar.ab_();
            if (ab_ != null) {
                m3050b(ab_, th);
            }
        }
        mo2259a(obj, i);
    }

    /* renamed from: a */
    private final void m3061a(NodeList cpVar, Throwable th) {
        mo3032f(th);
        CompletionHandlerException completionHandlerException = null;
        Object h = cpVar.m2324h();
        if (h != null) {
            for (LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) h; !Intrinsics.areEqual(lVar, cpVar); lVar = lVar.m2323i()) {
                if (lVar instanceof JobCancellingNode) {
                    JobNode cjVar = (JobNode) lVar;
                    try {
                        cjVar.mo1983a(th);
                    } catch (Throwable th2) {
                        if (completionHandlerException != null) {
                            Exceptions.addSuppressed(completionHandlerException, th2);
                            if (completionHandlerException != null) {
                            }
                        }
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + cjVar + " for " + this, th2);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
            if (completionHandlerException != null) {
                mo3059a_(completionHandlerException);
            }
            m3028h(th);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    /* renamed from: h */
    private final boolean m3028h(Throwable th) {
        if (mo2257i()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        ChildHandle tVar = this.parentHandle;
        return (tVar == null || tVar == NonDisposableHandle.f32136a) ? z : tVar.mo1982b(th) || z;
    }

    /* renamed from: c */
    private final /* synthetic */ <T extends JobNode<?>> void m3043c(NodeList cpVar, Throwable th) {
        CompletionHandlerException completionHandlerException = null;
        Object h = cpVar.m2324h();
        if (h != null) {
            for (LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) h; !Intrinsics.areEqual(lVar, cpVar); lVar = lVar.m2323i()) {
                Intrinsics.reifiedOperationMarker(3, ExifInterface.f4753er);
                if (lVar instanceof LockFreeLinkedListNode) {
                    JobNode cjVar = (JobNode) lVar;
                    try {
                        cjVar.mo1983a(th);
                    } catch (Throwable th2) {
                        if (completionHandlerException != null) {
                            Exceptions.addSuppressed(completionHandlerException, th2);
                            if (completionHandlerException != null) {
                            }
                        }
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + cjVar + " for " + this, th2);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
            if (completionHandlerException != null) {
                mo3059a_(completionHandlerException);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    /* renamed from: a */
    private final int m3077a(Object obj) {
        Empty blVar;
        if (obj instanceof Empty) {
            if (((Empty) obj).aa_()) {
                return 0;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32112a;
            blVar = C6077cl.f32132j;
            if (!atomicReferenceFieldUpdater.compareAndSet(this, obj, blVar)) {
                return -1;
            }
            mo3078X_();
            return 1;
        } else if (!(obj instanceof InactiveNodeList)) {
            return 0;
        } else {
            if (!f32112a.compareAndSet(this, obj, ((InactiveNodeList) obj).ab_())) {
                return -1;
            }
            mo3078X_();
            return 1;
        }
    }

    @Override // kotlinx.coroutines.Job
    @NotNull
    /* renamed from: m */
    public final CancellationException mo2993m() {
        Object r = m3026r();
        if (r instanceof C6074c) {
            Throwable th = ((C6074c) r).rootCause;
            if (th != null) {
                CancellationException a = m3074a(th, DebugStrings.m3831b(this) + " is cancelling");
                if (a != null) {
                    return a;
                }
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (r instanceof Incomplete) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (r instanceof CompletedExceptionally) {
            return m3063a(this, ((CompletedExceptionally) r).f31873a, null, 1, null);
        } else {
            return new JobCancellationException(DebugStrings.m3831b(this) + " has completed normally", null, this);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ CancellationException m3063a(JobSupport ckVar, Throwable th, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = null;
            }
            return ckVar.m3074a(th, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
    }

    @NotNull
    /* renamed from: a */
    protected final CancellationException m3074a(@NotNull Throwable toCancellationException, @Nullable String str) {
        Intrinsics.checkParameterIsNotNull(toCancellationException, "$this$toCancellationException");
        CancellationException cancellationException = (CancellationException) (!(toCancellationException instanceof CancellationException) ? null : toCancellationException);
        if (cancellationException != null) {
            return cancellationException;
        }
        if (str == null) {
            str = DebugStrings.m3831b(toCancellationException) + " was cancelled";
        }
        return new JobCancellationException(str, toCancellationException, this);
    }

    @Nullable
    /* renamed from: s */
    protected final Throwable m3025s() {
        Object r = m3026r();
        if (r instanceof C6074c) {
            Throwable th = ((C6074c) r).rootCause;
            if (th != null) {
                return th;
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (r instanceof Incomplete) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (r instanceof CompletedExceptionally) {
            return ((CompletedExceptionally) r).f31873a;
        } else {
            return null;
        }
    }

    /* renamed from: t */
    protected final boolean m3024t() {
        Object r = m3026r();
        return (r instanceof CompletedExceptionally) && ((CompletedExceptionally) r).m3891b();
    }

    @Override // kotlinx.coroutines.Job
    @NotNull
    /* renamed from: a_ */
    public final DisposableHandle mo3000a_(@NotNull Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        return mo3001a(false, true, handler);
    }

    @Override // kotlinx.coroutines.Job
    @NotNull
    /* renamed from: a */
    public final DisposableHandle mo3001a(boolean z, boolean z2, @NotNull Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        Throwable th = null;
        JobNode<?> cjVar = null;
        while (true) {
            Object r = m3026r();
            if (r instanceof Empty) {
                Empty blVar = (Empty) r;
                if (blVar.aa_()) {
                    if (cjVar == null) {
                        cjVar = m3072a(handler, z);
                    }
                    if (f32112a.compareAndSet(this, r, cjVar)) {
                        return cjVar;
                    }
                } else {
                    m3071a(blVar);
                }
            } else if (r instanceof Incomplete) {
                NodeList ab_ = ((Incomplete) r).ab_();
                if (ab_ != null) {
                    Throwable th2 = null;
                    JobNode<?> cjVar2 = NonDisposableHandle.f32136a;
                    if (z && (r instanceof C6074c)) {
                        synchronized (r) {
                            th2 = ((C6074c) r).rootCause;
                            if (th2 == null || ((handler instanceof ChildHandleNode) && !((C6074c) r).isCompleting)) {
                                if (cjVar == null) {
                                    cjVar = m3072a(handler, z);
                                }
                                if (m3075a(r, ab_, cjVar)) {
                                    if (th2 == null) {
                                        return cjVar;
                                    }
                                    cjVar2 = cjVar;
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                    if (th2 != null) {
                        if (z2) {
                            handler.invoke(th2);
                        }
                        return cjVar2;
                    }
                    if (cjVar == null) {
                        cjVar = m3072a(handler, z);
                    }
                    if (m3075a(r, ab_, cjVar)) {
                        return cjVar;
                    }
                } else if (r != null) {
                    m3052b((JobNode) r);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.JobNode<*>");
                }
            } else {
                if (z2) {
                    if (!(r instanceof CompletedExceptionally)) {
                        r = null;
                    }
                    CompletedExceptionally abVar = (CompletedExceptionally) r;
                    if (abVar != null) {
                        th = abVar.f31873a;
                    }
                    handler.invoke(th);
                }
                return NonDisposableHandle.f32136a;
            }
        }
    }

    /* renamed from: a */
    private final JobNode<?> m3072a(Function1<? super Throwable, Unit> function1, boolean z) {
        boolean z2 = true;
        JobCancellingNode ceVar = null;
        if (z) {
            if (function1 instanceof JobCancellingNode) {
                ceVar = function1;
            }
            JobCancellingNode ceVar2 = ceVar;
            if (ceVar2 != null) {
                if (ceVar2.f32111c != this) {
                    z2 = false;
                }
                if (!z2) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                } else if (ceVar2 != null) {
                    return ceVar2;
                }
            }
            return new InvokeOnCancelling(this, function1);
        }
        if (function1 instanceof JobNode) {
            ceVar = function1;
        }
        JobNode<?> cjVar = ceVar;
        if (cjVar != null) {
            if (cjVar.f32111c != this || (cjVar instanceof JobCancellingNode)) {
                z2 = false;
            }
            if (!z2) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            } else if (cjVar != null) {
                return cjVar;
            }
        }
        return new InvokeOnCompletion(this, function1);
    }

    /* renamed from: a */
    private final void m3071a(Empty blVar) {
        NodeList cpVar = new NodeList();
        f32112a.compareAndSet(this, blVar, blVar.aa_() ? cpVar : new InactiveNodeList(cpVar));
    }

    /* renamed from: b */
    private final void m3052b(JobNode<?> cjVar) {
        cjVar.m2345a(new NodeList());
        f32112a.compareAndSet(this, cjVar, cjVar.m2323i());
    }

    @Override // kotlinx.coroutines.Job
    @Nullable
    /* renamed from: b */
    public final Object mo2997b(@NotNull Continuation<? super Unit> continuation) {
        if (m3038e()) {
            return m3046c(continuation);
        }
        Yield.m2909a(continuation.getContext());
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.Job
    @NotNull
    /* renamed from: q */
    public final SelectClause0 mo2989q() {
        return this;
    }

    @Override // kotlinx.coroutines.Job, kotlinx.coroutines.channels.BroadcastChannel
    /* renamed from: a */
    public void mo3004a(@Nullable CancellationException cancellationException) {
        mo2998b((Throwable) cancellationException);
    }

    /* renamed from: c */
    public boolean mo2998b(@Nullable Throwable th) {
        return m3048c((Object) th) && mo3041d();
    }

    @Override // kotlinx.coroutines.ChildJob
    /* renamed from: a */
    public final void mo1981a(@NotNull ParentJob parentJob) {
        Intrinsics.checkParameterIsNotNull(parentJob, "parentJob");
        m3048c(parentJob);
    }

    /* renamed from: d */
    public boolean mo2698d(@NotNull Throwable cause) {
        Intrinsics.checkParameterIsNotNull(cause, "cause");
        if (cause instanceof CancellationException) {
            return true;
        }
        return m3048c((Object) cause) && mo3041d();
    }

    /* renamed from: e */
    public final boolean m3036e(@Nullable Throwable th) {
        return m3048c((Object) th);
    }

    /* renamed from: c */
    public final boolean m3048c(@Nullable Object obj) {
        if (!mo1957Y_() || !m3037e(obj)) {
            return m3030g(obj);
        }
        return true;
    }

    /* renamed from: g */
    private final JobCancellationException m3031g() {
        return new JobCancellationException("Job was cancelled", null, this);
    }

    @Override // kotlinx.coroutines.ParentJob
    @NotNull
    /* renamed from: u */
    public CancellationException mo2988u() {
        Throwable th;
        Object r = m3026r();
        CancellationException cancellationException = null;
        if (r instanceof C6074c) {
            th = ((C6074c) r).rootCause;
        } else if (r instanceof CompletedExceptionally) {
            th = ((CompletedExceptionally) r).f31873a;
        } else if (!(r instanceof Incomplete)) {
            th = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + r).toString());
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        CancellationException cancellationException2 = cancellationException;
        if (cancellationException2 != null) {
            return cancellationException2;
        }
        return new JobCancellationException("Parent job is " + m3027i(r), th, this);
    }

    /* renamed from: f */
    private final Throwable m3033f(Object obj) {
        if (obj != null ? obj instanceof Throwable : true) {
            if (obj == null) {
                obj = m3031g();
            }
            return (Throwable) obj;
        } else if (obj != null) {
            return ((ParentJob) obj).mo2988u();
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        }
    }

    /* renamed from: g */
    private final boolean m3030g(Object obj) {
        Throwable th = null;
        while (true) {
            Object r = m3026r();
            if (r instanceof C6074c) {
                synchronized (r) {
                    if (((C6074c) r).m3018c()) {
                        return false;
                    }
                    boolean d = ((C6074c) r).m3017d();
                    if (obj != null || !d) {
                        if (th == null) {
                            th = m3033f(obj);
                        }
                        ((C6074c) r).m3019b(th);
                    }
                    Throwable th2 = ((C6074c) r).rootCause;
                    if (!(!d)) {
                        th2 = null;
                    }
                    if (th2 != null) {
                        m3061a(((C6074c) r).ab_(), th2);
                    }
                    return true;
                }
            } else if (!(r instanceof Incomplete)) {
                return false;
            } else {
                if (th == null) {
                    th = m3033f(obj);
                }
                Incomplete byVar = (Incomplete) r;
                if (!byVar.aa_()) {
                    switch (m3076a(r, new CompletedExceptionally(th, false, 2, null), 0)) {
                        case 0:
                            throw new IllegalStateException(("Cannot happen in " + r).toString());
                        case 1:
                        case 2:
                            return true;
                        case 3:
                            break;
                        default:
                            throw new IllegalStateException("unexpected result".toString());
                    }
                } else if (m3068a(byVar, th)) {
                    return true;
                }
            }
        }
    }

    /* renamed from: a */
    private final NodeList m3070a(Incomplete byVar) {
        NodeList ab_ = byVar.ab_();
        if (ab_ != null) {
            return ab_;
        }
        if (byVar instanceof Empty) {
            return new NodeList();
        }
        if (byVar instanceof JobNode) {
            m3052b((JobNode) byVar);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + byVar).toString());
    }

    /* renamed from: a */
    private final boolean m3068a(Incomplete byVar, Throwable th) {
        if (Debug.m3839a()) {
            if (!(!(byVar instanceof C6074c))) {
                throw new AssertionError();
            }
        }
        if (!Debug.m3839a() || byVar.aa_()) {
            NodeList a = m3070a(byVar);
            if (a == null) {
                return false;
            }
            if (!f32112a.compareAndSet(this, byVar, new C6074c(a, false, th))) {
                return false;
            }
            m3061a(a, th);
            return true;
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    private final int m3076a(Object obj, Object obj2, int i) {
        if (!(obj instanceof Incomplete)) {
            return 0;
        }
        if (((obj instanceof Empty) || (obj instanceof JobNode)) && !(obj instanceof ChildHandleNode) && !(obj2 instanceof CompletedExceptionally)) {
            return !m3069a((Incomplete) obj, obj2, i) ? 3 : 1;
        }
        return m3044c((Incomplete) obj, obj2, i);
    }

    /* renamed from: c */
    private final int m3044c(Incomplete byVar, Object obj, int i) {
        NodeList a = m3070a(byVar);
        if (a == null) {
            return 3;
        }
        Throwable th = null;
        C6074c cVar = (C6074c) (!(byVar instanceof C6074c) ? null : byVar);
        if (cVar == null) {
            cVar = new C6074c(a, false, null);
        }
        synchronized (cVar) {
            if (cVar.isCompleting) {
                return 0;
            }
            cVar.isCompleting = true;
            if (cVar != byVar && !f32112a.compareAndSet(this, byVar, cVar)) {
                return 3;
            }
            if (!cVar.m3018c()) {
                boolean d = cVar.m3017d();
                CompletedExceptionally abVar = (CompletedExceptionally) (!(obj instanceof CompletedExceptionally) ? null : obj);
                if (abVar != null) {
                    cVar.m3019b(abVar.f31873a);
                }
                Throwable th2 = cVar.rootCause;
                if (!d) {
                    th = th2;
                }
                Unit unit = Unit.INSTANCE;
                if (th != null) {
                    m3061a(a, th);
                }
                ChildHandleNode b = m3055b(byVar);
                if (b == null || !m3064a(cVar, b, obj)) {
                    return m3066a(cVar, obj, i) ? 1 : 3;
                }
                return 2;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    /* renamed from: h */
    private final Throwable m3029h(@Nullable Object obj) {
        if (!(obj instanceof CompletedExceptionally)) {
            obj = null;
        }
        CompletedExceptionally abVar = (CompletedExceptionally) obj;
        if (abVar != null) {
            return abVar.f31873a;
        }
        return null;
    }

    /* renamed from: b */
    private final ChildHandleNode m3055b(Incomplete byVar) {
        ChildHandleNode uVar = (ChildHandleNode) (!(byVar instanceof ChildHandleNode) ? null : byVar);
        if (uVar != null) {
            return uVar;
        }
        NodeList ab_ = byVar.ab_();
        if (ab_ != null) {
            return m3060a((LockFreeLinkedListNode) ab_);
        }
        return null;
    }

    /* renamed from: a */
    private final boolean m3064a(C6074c cVar, ChildHandleNode uVar, Object obj) {
        while (Job.C5979a.m3684a(uVar.f32756a, false, false, new C6073b(this, cVar, uVar, obj), 1, null) == NonDisposableHandle.f32136a) {
            uVar = m3060a((LockFreeLinkedListNode) uVar);
            if (uVar == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m3051b(C6074c cVar, ChildHandleNode uVar, Object obj) {
        if (m3026r() == cVar) {
            ChildHandleNode a = m3060a((LockFreeLinkedListNode) uVar);
            if ((a != null && m3064a(cVar, a, obj)) || !m3066a(cVar, obj, 0)) {
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    /* renamed from: a */
    private final ChildHandleNode m3060a(@NotNull LockFreeLinkedListNode lVar) {
        while (lVar.m2325g()) {
            lVar = lVar.m2321k();
        }
        while (true) {
            lVar = lVar.m2323i();
            if (!lVar.m2325g()) {
                if (lVar instanceof ChildHandleNode) {
                    return (ChildHandleNode) lVar;
                }
                if (lVar instanceof NodeList) {
                    return null;
                }
            }
        }
    }

    /* compiled from: JobSupport.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m3936d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Lkotlinx/coroutines/ChildJob;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3935k = 3, m3934mv = {1, 1, 15})
    @DebugMetadata(m3928c = "kotlinx.coroutines.JobSupport$children$1", m3927f = "JobSupport.kt", m3926i = {0, 0, 1, 1, 1, 1, 1, 1}, m3925l = {897, 899}, m3924m = "invokeSuspend", m3923n = {"$this$sequence", "state", "$this$sequence", "state", "list", "this_$iv", "cur$iv", "it"}, m3922s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    /* renamed from: kotlinx.coroutines.ck$e */
    /* loaded from: classes2.dex */
    static final class C6076e extends RestrictedSuspendLambda implements Function2<SequenceScope<? super ChildJob>, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* renamed from: p$ */
        private SequenceScope f32122p$;

        C6076e(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C6076e eVar = new C6076e(completion);
            eVar.f32122p$ = (SequenceScope) obj;
            return eVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super ChildJob> sequenceScope, Continuation<? super Unit> continuation) {
            return ((C6076e) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0080 -> B:27:0x009d). Please submit an issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x009a -> B:27:0x009d). Please submit an issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 1
                switch(r1) {
                    case 0: goto L_0x0039;
                    case 1: goto L_0x002e;
                    case 2: goto L_0x0012;
                    default: goto L_0x000a;
                }
            L_0x000a:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L_0x0012:
                java.lang.Object r1 = r9.L$5
                kotlinx.coroutines.u r1 = (kotlinx.coroutines.ChildHandleNode) r1
                java.lang.Object r1 = r9.L$4
                kotlinx.coroutines.internal.l r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
                java.lang.Object r3 = r9.L$3
                kotlinx.coroutines.cp r3 = (kotlinx.coroutines.NodeList) r3
                java.lang.Object r4 = r9.L$2
                kotlinx.coroutines.cp r4 = (kotlinx.coroutines.NodeList) r4
                java.lang.Object r5 = r9.L$1
                java.lang.Object r6 = r9.L$0
                kotlin.sequences.SequenceScope r6 = (kotlin.sequences.SequenceScope) r6
                kotlin.ResultKt.throwOnFailure(r10)
                r10 = r9
                goto L_0x009d
            L_0x002e:
                java.lang.Object r0 = r9.L$1
                java.lang.Object r0 = r9.L$0
                kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
                kotlin.ResultKt.throwOnFailure(r10)
                goto L_0x00aa
            L_0x0039:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlin.sequences.SequenceScope r10 = r9.f32122p$
                kotlinx.coroutines.ck r1 = kotlinx.coroutines.JobSupport.this
                java.lang.Object r1 = r1.m3026r()
                boolean r3 = r1 instanceof kotlinx.coroutines.ChildHandleNode
                if (r3 == 0) goto L_0x005a
                r3 = r1
                kotlinx.coroutines.u r3 = (kotlinx.coroutines.ChildHandleNode) r3
                kotlinx.coroutines.v r3 = r3.f32756a
                r9.L$0 = r10
                r9.L$1 = r1
                r9.label = r2
                java.lang.Object r10 = r10.yield(r3, r9)
                if (r10 != r0) goto L_0x00aa
                return r0
            L_0x005a:
                boolean r3 = r1 instanceof kotlinx.coroutines.Incomplete
                if (r3 == 0) goto L_0x00aa
                r3 = r1
                kotlinx.coroutines.by r3 = (kotlinx.coroutines.Incomplete) r3
                kotlinx.coroutines.cp r3 = r3.ab_()
                if (r3 == 0) goto L_0x00aa
                java.lang.Object r4 = r3.m2324h()
                if (r4 == 0) goto L_0x00a2
                kotlinx.coroutines.internal.l r4 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r4
                r6 = r10
                r5 = r1
                r1 = r4
                r10 = r9
                r4 = r3
            L_0x0074:
                r7 = r3
                kotlinx.coroutines.internal.j r7 = (kotlinx.coroutines.internal.LockFreeLinkedListHead) r7
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
                r7 = r7 ^ r2
                if (r7 == 0) goto L_0x00aa
                boolean r7 = r1 instanceof kotlinx.coroutines.ChildHandleNode
                if (r7 == 0) goto L_0x009d
                r7 = r1
                kotlinx.coroutines.u r7 = (kotlinx.coroutines.ChildHandleNode) r7
                kotlinx.coroutines.v r8 = r7.f32756a
                r10.L$0 = r6
                r10.L$1 = r5
                r10.L$2 = r4
                r10.L$3 = r3
                r10.L$4 = r1
                r10.L$5 = r7
                r7 = 2
                r10.label = r7
                java.lang.Object r7 = r6.yield(r8, r10)
                if (r7 != r0) goto L_0x009d
                return r0
            L_0x009d:
                kotlinx.coroutines.internal.l r1 = r1.m2323i()
                goto L_0x0074
            L_0x00a2:
                kotlin.TypeCastException r10 = new kotlin.TypeCastException
            */
            //  java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
            /*
                r10.<init>(r0)
                throw r10
            L_0x00aa:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport.C6076e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.Job
    @NotNull
    /* renamed from: p */
    public final Sequence<Job> mo2990p() {
        return SequencesKt.sequence(new C6076e(null));
    }

    @Override // kotlinx.coroutines.Job
    @NotNull
    /* renamed from: a */
    public final ChildHandle mo3002a(@NotNull ChildJob child) {
        Intrinsics.checkParameterIsNotNull(child, "child");
        DisposableHandle a = Job.C5979a.m3684a(this, true, false, new ChildHandleNode(this, child), 2, null);
        if (a != null) {
            return (ChildHandle) a;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
    }

    /* renamed from: a_ */
    public void mo3059a_(@NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        throw exception;
    }

    @NotNull
    public String toString() {
        return m3023v() + '@' + DebugStrings.m3833a(this);
    }

    @InternalCoroutinesApi
    @NotNull
    /* renamed from: v */
    public final String m3023v() {
        return mo2916h() + '{' + m3027i(m3026r()) + '}';
    }

    @NotNull
    /* renamed from: h */
    public String mo2916h() {
        return DebugStrings.m3831b(this);
    }

    /* renamed from: i */
    private final String m3027i(Object obj) {
        if (!(obj instanceof C6074c)) {
            return obj instanceof Incomplete ? ((Incomplete) obj).aa_() ? "Active" : "New" : obj instanceof CompletedExceptionally ? "Cancelled" : "Completed";
        }
        C6074c cVar = (C6074c) obj;
        return cVar.m3017d() ? "Cancelling" : cVar.isCompleting ? "Completing" : "Active";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JobSupport.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tJ\u0018\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0016j\b\u0012\u0004\u0012\u00020\t`\u0017H\u0002J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\tJ\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\rR\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m3936d2 = {"Lkotlinx/coroutines/JobSupport$Finishing;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lkotlinx/coroutines/Incomplete;", "list", "Lkotlinx/coroutines/NodeList;", "isCompleting", "", "rootCause", "", "(Lkotlinx/coroutines/NodeList;ZLjava/lang/Throwable;)V", "_exceptionsHolder", "isActive", "()Z", "isCancelling", "isSealed", "getList", "()Lkotlinx/coroutines/NodeList;", "addExceptionLocked", "", "exception", "allocateList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "sealLocked", "", "proposedException", "toString", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.ck$c */
    /* loaded from: classes2.dex */
    public static final class C6074c implements Incomplete {
        private volatile Object _exceptionsHolder;
        @NotNull

        /* renamed from: a */
        private final NodeList f32118a;
        @JvmPlatformAnnotations
        public volatile boolean isCompleting;
        @JvmPlatformAnnotations
        @Nullable
        public volatile Throwable rootCause;

        @Override // kotlinx.coroutines.Incomplete
        @NotNull
        public NodeList ab_() {
            return this.f32118a;
        }

        public C6074c(@NotNull NodeList list, boolean z, @Nullable Throwable th) {
            Intrinsics.checkParameterIsNotNull(list, "list");
            this.f32118a = list;
            this.isCompleting = z;
            this.rootCause = th;
        }

        /* renamed from: c */
        public final boolean m3018c() {
            Symbol abVar;
            Object obj = this._exceptionsHolder;
            abVar = C6077cl.f32130h;
            return obj == abVar;
        }

        /* renamed from: d */
        public final boolean m3017d() {
            return this.rootCause != null;
        }

        @Override // kotlinx.coroutines.Incomplete
        public boolean aa_() {
            return this.rootCause == null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
        /* JADX WARN: Unknown variable types count: 1 */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.util.List<java.lang.Throwable> m3020a(@org.jetbrains.annotations.Nullable java.lang.Throwable r4) {
            /*
                r3 = this;
                java.lang.Object r0 = r3._exceptionsHolder
                if (r0 != 0) goto L_0x0009
                java.util.ArrayList r0 = r3.m3016e()
                goto L_0x001c
            L_0x0009:
                boolean r1 = r0 instanceof java.lang.Throwable
                if (r1 == 0) goto L_0x0016
                java.util.ArrayList r1 = r3.m3016e()
                r1.add(r0)
                r0 = r1
                goto L_0x001c
            L_0x0016:
                boolean r1 = r0 instanceof java.util.ArrayList
                if (r1 == 0) goto L_0x003a
                java.util.ArrayList r0 = (java.util.ArrayList) r0
            L_0x001c:
                java.lang.Throwable r1 = r3.rootCause
                if (r1 == 0) goto L_0x0024
                r2 = 0
                r0.add(r2, r1)
            L_0x0024:
                if (r4 == 0) goto L_0x0031
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
                r1 = r1 ^ 1
                if (r1 == 0) goto L_0x0031
                r0.add(r4)
            L_0x0031:
                kotlinx.coroutines.internal.ab r4 = kotlinx.coroutines.C6077cl.m3014a()
                r3._exceptionsHolder = r4
                java.util.List r0 = (java.util.List) r0
                return r0
            L_0x003a:
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r1 = "State is "
                r4.append(r1)
                r4.append(r0)
                java.lang.String r4 = r4.toString()
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport.C6074c.m3020a(java.lang.Throwable):java.util.List");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object] */
        /* JADX WARN: Unknown variable types count: 1 */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m3019b(@org.jetbrains.annotations.NotNull java.lang.Throwable r3) {
            /*
                r2 = this;
                java.lang.String r0 = "exception"
                kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0)
                java.lang.Throwable r0 = r2.rootCause
                if (r0 != 0) goto L_0x000c
                r2.rootCause = r3
                return
            L_0x000c:
                if (r3 != r0) goto L_0x000f
                return
            L_0x000f:
                java.lang.Object r0 = r2._exceptionsHolder
                if (r0 != 0) goto L_0x0016
                r2._exceptionsHolder = r3
                goto L_0x0033
            L_0x0016:
                boolean r1 = r0 instanceof java.lang.Throwable
                if (r1 == 0) goto L_0x002a
                if (r3 != r0) goto L_0x001d
                return
            L_0x001d:
                java.util.ArrayList r1 = r2.m3016e()
                r1.add(r0)
                r1.add(r3)
                r2._exceptionsHolder = r1
                goto L_0x0033
            L_0x002a:
                boolean r1 = r0 instanceof java.util.ArrayList
                if (r1 == 0) goto L_0x0034
                java.util.ArrayList r0 = (java.util.ArrayList) r0
                r0.add(r3)
            L_0x0033:
                return
            L_0x0034:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r1 = "State is "
                r3.append(r1)
                r3.append(r0)
                java.lang.String r3 = r3.toString()
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r3 = r3.toString()
                r0.<init>(r3)
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport.C6074c.m3019b(java.lang.Throwable):void");
        }

        /* renamed from: e */
        private final ArrayList<Throwable> m3016e() {
            return new ArrayList<>(4);
        }

        @NotNull
        public String toString() {
            return "Finishing[cancelling=" + m3017d() + ", completing=" + this.isCompleting + ", rootCause=" + this.rootCause + ", exceptions=" + this._exceptionsHolder + ", list=" + ab_() + ']';
        }
    }

    /* renamed from: c */
    private final boolean m3045c(@NotNull Incomplete byVar) {
        return (byVar instanceof C6074c) && ((C6074c) byVar).m3017d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JobSupport.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m3936d2 = {"Lkotlinx/coroutines/JobSupport$ChildCompletion;", "Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/Job;", "parent", "Lkotlinx/coroutines/JobSupport;", "state", "Lkotlinx/coroutines/JobSupport$Finishing;", "child", "Lkotlinx/coroutines/ChildHandleNode;", "proposedUpdate", "", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "invoke", "", "cause", "", "toString", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.ck$b */
    /* loaded from: classes2.dex */
    public static final class C6073b extends JobNode<Job> {

        /* renamed from: a */
        private final JobSupport f32114a;

        /* renamed from: b */
        private final C6074c f32115b;

        /* renamed from: d */
        private final ChildHandleNode f32116d;

        /* renamed from: g */
        private final Object f32117g;

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(Throwable th) {
            mo1983a(th);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6073b(@NotNull JobSupport parent, @NotNull C6074c state, @NotNull ChildHandleNode child, @Nullable Object obj) {
            super(child.f32756a);
            Intrinsics.checkParameterIsNotNull(parent, "parent");
            Intrinsics.checkParameterIsNotNull(state, "state");
            Intrinsics.checkParameterIsNotNull(child, "child");
            this.f32114a = parent;
            this.f32115b = state;
            this.f32116d = child;
            this.f32117g = obj;
        }

        @Override // kotlinx.coroutines.CompletionHandlerBase
        /* renamed from: a */
        public void mo1983a(@Nullable Throwable th) {
            this.f32114a.m3051b(this.f32115b, this.f32116d, this.f32117g);
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        @NotNull
        public String toString() {
            return "ChildCompletion[" + this.f32116d + ", " + this.f32117g + ']';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JobSupport.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m3936d2 = {"Lkotlinx/coroutines/JobSupport$AwaitContinuation;", ExifInterface.f4753er, "Lkotlinx/coroutines/CancellableContinuationImpl;", "delegate", "Lkotlin/coroutines/Continuation;", "job", "Lkotlinx/coroutines/JobSupport;", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/JobSupport;)V", "getContinuationCancellationCause", "", "parent", "Lkotlinx/coroutines/Job;", "nameString", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.ck$a */
    /* loaded from: classes2.dex */
    public static final class C6072a<T> extends CancellableContinuationImpl<T> {

        /* renamed from: a */
        private final JobSupport f32113a;

        @Override // kotlinx.coroutines.CancellableContinuationImpl
        @NotNull
        /* renamed from: h */
        protected String mo2215h() {
            return "AwaitContinuation";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6072a(@NotNull Continuation<? super T> delegate, @NotNull JobSupport job) {
            super(delegate, 1);
            Intrinsics.checkParameterIsNotNull(delegate, "delegate");
            Intrinsics.checkParameterIsNotNull(job, "job");
            this.f32113a = job;
        }

        @Override // kotlinx.coroutines.CancellableContinuationImpl
        @NotNull
        /* renamed from: a */
        public Throwable mo2226a(@NotNull Job parent) {
            Throwable th;
            Intrinsics.checkParameterIsNotNull(parent, "parent");
            Object r = this.f32113a.m3026r();
            return (!(r instanceof C6074c) || (th = ((C6074c) r).rootCause) == null) ? r instanceof CompletedExceptionally ? ((CompletedExceptionally) r).f31873a : parent.mo2993m() : th;
        }
    }

    /* renamed from: w */
    public final boolean m3022w() {
        return m3026r() instanceof CompletedExceptionally;
    }

    @Nullable
    /* renamed from: f */
    public final Throwable m3034f() {
        Object r = m3026r();
        if (!(r instanceof Incomplete)) {
            return m3029h(r);
        }
        throw new IllegalStateException("This job has not completed yet".toString());
    }

    @Nullable
    /* renamed from: x */
    public final Object m3021x() {
        Object r = m3026r();
        if (!(!(r instanceof Incomplete))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        } else if (!(r instanceof CompletedExceptionally)) {
            return C6077cl.m3011b(r);
        } else {
            throw ((CompletedExceptionally) r).f31873a;
        }
    }

    @Nullable
    /* renamed from: d */
    public final Object m3039d(@NotNull Continuation<Object> continuation) {
        Object r;
        do {
            r = m3026r();
            if (!(r instanceof Incomplete)) {
                if (!(r instanceof CompletedExceptionally)) {
                    return C6077cl.m3011b(r);
                }
                Throwable th = ((CompletedExceptionally) r).f31873a;
                if (Debug.m3836c()) {
                    InlineMarker.mark(0);
                    if (!(continuation instanceof CoroutineStackFrame)) {
                        throw th;
                    }
                    throw StackTraceRecovery.m2443b(th, (CoroutineStackFrame) continuation);
                }
                throw th;
            }
        } while (m3077a(r) < 0);
        return m3035e(continuation);
    }

    @Nullable
    /* renamed from: e */
    final /* synthetic */ Object m3035e(@NotNull Continuation<Object> continuation) {
        C6072a aVar = new C6072a(IntrinsicsKt.intercepted(continuation), this);
        C6354q.m2208a(aVar, mo3000a_(new ResumeAwaitOnCompletion(this, aVar)));
        Object g = aVar.m2216g();
        if (g == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(continuation);
        }
        return g;
    }

    /* renamed from: c */
    public final <T, R> void m3042c(@NotNull SelectInstance<? super R> select, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        Intrinsics.checkParameterIsNotNull(block, "block");
        Object r = m3026r();
        if (r instanceof CompletedExceptionally) {
            select.mo2079a(((CompletedExceptionally) r).f31873a);
        } else {
            C5942a.m3906a(block, C6077cl.m3011b(r), select.mo2081a());
        }
    }

    @Nullable
    /* renamed from: r */
    public final Object m3026r() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof OpDescriptor)) {
                return obj;
            }
            ((OpDescriptor) obj).mo2032c(this);
        }
    }

    /* renamed from: b */
    private final void m3050b(@NotNull NodeList cpVar, Throwable th) {
        CompletionHandlerException completionHandlerException = null;
        Object h = cpVar.m2324h();
        if (h != null) {
            for (LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) h; !Intrinsics.areEqual(lVar, cpVar); lVar = lVar.m2323i()) {
                if (lVar instanceof JobNode) {
                    JobNode cjVar = (JobNode) lVar;
                    try {
                        cjVar.mo1983a(th);
                    } catch (Throwable th2) {
                        if (completionHandlerException != null) {
                            Exceptions.addSuppressed(completionHandlerException, th2);
                            if (completionHandlerException != null) {
                            }
                        }
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + cjVar + " for " + this, th2);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
            if (completionHandlerException != null) {
                mo3059a_(completionHandlerException);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    @Override // kotlinx.coroutines.Job
    /* renamed from: n */
    public final boolean mo2992n() {
        while (true) {
            switch (m3077a(m3026r())) {
                case 0:
                    return false;
                case 1:
                    return true;
            }
        }
    }

    /* renamed from: a */
    private final boolean m3075a(Object obj, NodeList cpVar, JobNode<?> cjVar) {
        JobNode<?> cjVar2 = cjVar;
        C6075d dVar = new C6075d(cjVar2, cjVar2, this, obj);
        while (true) {
            Object j = cpVar.m2322j();
            if (j != null) {
                switch (((LockFreeLinkedListNode) j).m2340a((LockFreeLinkedListNode) cjVar2, (LockFreeLinkedListNode) cpVar, (LockFreeLinkedListNode.AbstractC6346c) dVar)) {
                    case 1:
                        return true;
                    case 2:
                        return false;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
    }

    /* renamed from: e */
    private final boolean m3038e() {
        Object r;
        do {
            r = m3026r();
            if (!(r instanceof Incomplete)) {
                return false;
            }
        } while (m3077a(r) < 0);
        return true;
    }

    @Nullable
    /* renamed from: c */
    final /* synthetic */ Object m3046c(@NotNull Continuation<? super Unit> continuation) {
        CancellableContinuationImpl oVar = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        CancellableContinuationImpl oVar2 = oVar;
        C6354q.m2208a(oVar2, mo3000a_(new ResumeOnCompletion(this, oVar2)));
        Object g = oVar.m2216g();
        if (g == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(continuation);
        }
        return g;
    }

    @Override // kotlinx.coroutines.selects.SelectClause0
    /* renamed from: a */
    public final <R> void mo2082a(@NotNull SelectInstance<? super R> select, @NotNull Function1<? super Continuation<? super R>, ? extends Object> block) {
        Object r;
        Intrinsics.checkParameterIsNotNull(select, "select");
        Intrinsics.checkParameterIsNotNull(block, "block");
        do {
            r = m3026r();
            if (!select.mo2076f()) {
                if (!(r instanceof Incomplete)) {
                    if (select.mo2080a((Object) null)) {
                        Undispatched.m3904a(block, select.mo2081a());
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        } while (m3077a(r) != 0);
        select.mo2078a(mo3000a_(new SelectJoinOnCompletion(this, select, block)));
    }

    /* renamed from: a */
    public final void m3067a(@NotNull JobNode<?> node) {
        Object r;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Empty blVar;
        Intrinsics.checkParameterIsNotNull(node, "node");
        do {
            r = m3026r();
            if (r instanceof JobNode) {
                if (r == node) {
                    atomicReferenceFieldUpdater = f32112a;
                    blVar = C6077cl.f32132j;
                } else {
                    return;
                }
            } else if ((r instanceof Incomplete) && ((Incomplete) r).ab_() != null) {
                node.ap_();
                return;
            } else {
                return;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, r, blVar));
    }

    /* renamed from: e */
    private final boolean m3037e(Object obj) {
        while (true) {
            Object r = m3026r();
            if ((r instanceof Incomplete) && (!(r instanceof C6074c) || !((C6074c) r).isCompleting)) {
                switch (m3076a(r, new CompletedExceptionally(m3033f(obj), false, 2, null), 0)) {
                    case 0:
                        return false;
                    case 1:
                    case 2:
                        return true;
                    case 3:
                        break;
                    default:
                        throw new IllegalStateException("unexpected result".toString());
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m3040d(@Nullable Object obj) {
        while (true) {
            switch (m3076a(m3026r(), obj, 0)) {
                case 0:
                    return false;
                case 1:
                case 2:
                    return true;
                case 3:
                    break;
                default:
                    throw new IllegalStateException("unexpected result".toString());
            }
        }
    }

    /* renamed from: b */
    public final boolean m3057b(@Nullable Object obj, int i) {
        while (true) {
            switch (m3076a(m3026r(), obj, i)) {
                case 0:
                    throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, m3029h(obj));
                case 1:
                    return true;
                case 2:
                    return false;
                case 3:
                    break;
                default:
                    throw new IllegalStateException("unexpected result".toString());
            }
        }
    }

    /* renamed from: b */
    public final <T, R> void m3049b(@NotNull SelectInstance<? super R> select, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> block) {
        Object r;
        Intrinsics.checkParameterIsNotNull(select, "select");
        Intrinsics.checkParameterIsNotNull(block, "block");
        do {
            r = m3026r();
            if (!select.mo2076f()) {
                if (!(r instanceof Incomplete)) {
                    if (!select.mo2080a((Object) null)) {
                        return;
                    }
                    if (r instanceof CompletedExceptionally) {
                        select.mo2079a(((CompletedExceptionally) r).f31873a);
                        return;
                    } else {
                        Undispatched.m3903a(block, C6077cl.m3011b(r), select.mo2081a());
                        return;
                    }
                }
            } else {
                return;
            }
        } while (m3077a(r) != 0);
        select.mo2078a(mo3000a_(new SelectAwaitOnCompletion(this, select, block)));
    }
}
