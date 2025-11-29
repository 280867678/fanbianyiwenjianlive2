package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.measurement.a.a;
import com.lzy.okgo.cache.CacheEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.j;
import kotlinx.coroutines.internal.k;
import kotlinx.coroutines.internal.s;
import kotlinx.coroutines.internal.z;
import kotlinx.coroutines.selects.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: JobSupport.kt */
@Deprecated(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0006Ð\u0001Ñ\u0001Ò\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u0004\u0018\u00010\tH\u0080@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u0004\u0018\u00010\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b$\u0010\"J\u0019\u0010&\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b&\u0010'J\u001f\u0010&\u001a\u00020\u00152\u000e\u0010%\u001a\n\u0018\u00010(j\u0004\u0018\u0001`)H\u0016¢\u0006\u0004\b&\u0010*J\u0017\u0010+\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b+\u0010'J\u0019\u0010.\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b/\u0010'J\u0019\u00100\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b0\u0010-J\u0017\u00101\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0011H\u0002¢\u0006\u0004\b1\u0010'J\u0017\u00102\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0011H\u0016¢\u0006\u0004\b2\u0010'J)\u00105\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b5\u00106J)\u0010;\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u0002072\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u0004\u0018\u0001082\u0006\u0010\u0018\u001a\u000203H\u0002¢\u0006\u0004\bB\u0010CJ\u0011\u0010D\u001a\u00060(j\u0002`)¢\u0006\u0004\bD\u0010EJ\u0013\u0010F\u001a\u00060(j\u0002`)H\u0016¢\u0006\u0004\bF\u0010EJ\u0011\u0010I\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\bG\u0010HJ\u000f\u0010J\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bJ\u0010KJ'\u0010L\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0018\u001a\u0002072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0002¢\u0006\u0004\bL\u0010MJ\u0019\u0010N\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u000203H\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u0011H\u0014¢\u0006\u0004\bQ\u0010'J\u0017\u0010T\u001a\u00020\u00152\u0006\u0010P\u001a\u00020\u0011H\u0010¢\u0006\u0004\bR\u0010SJ\u0019\u0010X\u001a\u00020\u00152\b\u0010U\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\bV\u0010WJF\u0010a\u001a\u00020`2\u0006\u0010Y\u001a\u00020\u00052\u0006\u0010Z\u001a\u00020\u00052'\u0010_\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00150[j\u0002`^¢\u0006\u0004\ba\u0010bJ6\u0010a\u001a\u00020`2'\u0010_\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00150[j\u0002`^¢\u0006\u0004\ba\u0010cJ\u0013\u0010d\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\bd\u0010\"J\u000f\u0010e\u001a\u00020\u0005H\u0002¢\u0006\u0004\be\u0010fJ\u0013\u0010g\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0004\bg\u0010\"J&\u0010j\u001a\u00020i2\u0014\u0010h\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00150[H\u0082\b¢\u0006\u0004\bj\u0010kJ\u0019\u0010l\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bl\u0010-J\u0019\u0010n\u001a\u00020\u00052\b\u0010:\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\bm\u0010-J!\u0010q\u001a\u00020\u00052\b\u0010:\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\bo\u0010pJD\u0010r\u001a\u0006\u0012\u0002\b\u00030\r2'\u0010_\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00150[j\u0002`^2\u0006\u0010Y\u001a\u00020\u0005H\u0002¢\u0006\u0004\br\u0010sJ\u000f\u0010w\u001a\u00020tH\u0010¢\u0006\u0004\bu\u0010vJ\u001f\u0010x\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0011H\u0002¢\u0006\u0004\bx\u0010yJ2\u0010{\u001a\u00020\u0015\"\u000e\b\u0000\u0010z\u0018\u0001*\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0082\b¢\u0006\u0004\b{\u0010yJ\u0019\u0010Y\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\bY\u0010SJ\u0019\u0010|\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b|\u0010}J\u0010\u0010\u0080\u0001\u001a\u00020\u0015H\u0010¢\u0006\u0004\b~\u0010\u007fJ\u0019\u0010\u0082\u0001\u001a\u00020\u00152\u0007\u0010\u0081\u0001\u001a\u00020\u0003¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001b\u0010\u0085\u0001\u001a\u00020\u00152\u0007\u0010\u0018\u001a\u00030\u0084\u0001H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001e\u0010\u0087\u0001\u001a\u00020\u00152\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001JI\u0010\u008d\u0001\u001a\u00020\u0015\"\u0005\b\u0000\u0010\u0089\u00012\u000e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u008a\u00012\u001d\u0010h\u001a\u0019\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000\u008c\u0001\u0012\u0006\u0012\u0004\u0018\u00010\t0[ø\u0001\u0000¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001JX\u0010\u0092\u0001\u001a\u00020\u0015\"\u0004\b\u0000\u0010z\"\u0005\b\u0001\u0010\u0089\u00012\u000e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u008a\u00012$\u0010h\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u008c\u0001\u0012\u0006\u0012\u0004\u0018\u00010\t0\u008f\u0001H\u0000ø\u0001\u0000¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001e\u0010\u0094\u0001\u001a\u00020\u00152\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0000¢\u0006\u0006\b\u0093\u0001\u0010\u0088\u0001JX\u0010\u0096\u0001\u001a\u00020\u0015\"\u0004\b\u0000\u0010z\"\u0005\b\u0001\u0010\u0089\u00012\u000e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u008a\u00012$\u0010h\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u008c\u0001\u0012\u0006\u0012\u0004\u0018\u00010\t0\u008f\u0001H\u0000ø\u0001\u0000¢\u0006\u0006\b\u0095\u0001\u0010\u0091\u0001J\u000f\u0010\u0097\u0001\u001a\u00020\u0005¢\u0006\u0005\b\u0097\u0001\u0010fJ\u001c\u0010\u0098\u0001\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001c\u0010\u009a\u0001\u001a\u00020t2\b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0011\u0010\u009c\u0001\u001a\u00020tH\u0007¢\u0006\u0005\b\u009c\u0001\u0010vJ\u0011\u0010\u009d\u0001\u001a\u00020tH\u0016¢\u0006\u0005\b\u009d\u0001\u0010vJ,\u0010\u009e\u0001\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J,\u0010 \u0001\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J\"\u0010¢\u0001\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u0002032\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J.\u0010¤\u0001\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\b\u0010:\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J,\u0010¦\u0001\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u0002032\b\u0010:\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J-\u0010¨\u0001\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u0002072\u0006\u0010\u001d\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\tH\u0082\u0010¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0019\u0010«\u0001\u001a\u0004\u0018\u000108*\u00030ª\u0001H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001f\u0010\u00ad\u0001\u001a\u00020\u0015*\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0005\b\u00ad\u0001\u0010yJ'\u0010¯\u0001\u001a\u00060(j\u0002`)*\u00020\u00112\u000b\b\u0002\u0010®\u0001\u001a\u0004\u0018\u00010tH\u0004¢\u0006\u0006\b¯\u0001\u0010°\u0001R\u001d\u0010´\u0001\u001a\t\u0012\u0004\u0012\u00020\u00010±\u00018F@\u0006¢\u0006\b\u001a\u0006\b²\u0001\u0010³\u0001R\u001a\u0010¶\u0001\u001a\u0004\u0018\u00010\u00118D@\u0004X\u0084\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010KR\u0018\u0010¸\u0001\u001a\u00020\u00058D@\u0004X\u0084\u0004¢\u0006\u0007\u001a\u0005\b·\u0001\u0010fR\u0018\u0010º\u0001\u001a\u00020\u00058P@\u0010X\u0090\u0004¢\u0006\u0007\u001a\u0005\b¹\u0001\u0010fR\u0018\u0010»\u0001\u001a\u00020\u00058V@\u0016X\u0096\u0004¢\u0006\u0007\u001a\u0005\b»\u0001\u0010fR\u0015\u0010¼\u0001\u001a\u00020\u00058F@\u0006¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010fR\u0015\u0010½\u0001\u001a\u00020\u00058F@\u0006¢\u0006\u0007\u001a\u0005\b½\u0001\u0010fR\u0015\u0010¾\u0001\u001a\u00020\u00058F@\u0006¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010fR\u0018\u0010¿\u0001\u001a\u00020\u00058T@\u0014X\u0094\u0004¢\u0006\u0007\u001a\u0005\b¿\u0001\u0010fR\u001b\u0010Ã\u0001\u001a\u0007\u0012\u0002\b\u00030À\u00018F@\u0006¢\u0006\b\u001a\u0006\bÁ\u0001\u0010Â\u0001R\u0018\u0010Å\u0001\u001a\u00020\u00058P@\u0010X\u0090\u0004¢\u0006\u0007\u001a\u0005\bÄ\u0001\u0010fR\u0016\u0010È\u0001\u001a\u00020\u00048F@\u0006¢\u0006\b\u001a\u0006\bÆ\u0001\u0010Ç\u0001R\u001b\u0010É\u0001\u001a\u0004\u0018\u00010\u001e8\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\t8@@\u0000X\u0080\u0004¢\u0006\u0007\u001a\u0005\bË\u0001\u0010HR \u0010Í\u0001\u001a\u0004\u0018\u00010\u0011*\u0004\u0018\u00010\t8B@\u0002X\u0082\u0004¢\u0006\u0007\u001a\u0005\bÌ\u0001\u0010>R\u001d\u0010Î\u0001\u001a\u00020\u0005*\u0002038B@\u0002X\u0082\u0004¢\u0006\b\u001a\u0006\bÎ\u0001\u0010Ï\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006Ó\u0001"}, d2 = {"Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/ChildJob;", "Lkotlinx/coroutines/ParentJob;", "Lkotlinx/coroutines/selects/SelectClause0;", "", a.C0232a.n, "<init>", "(Z)V", "", "expect", "Lkotlinx/coroutines/NodeList;", "list", "Lkotlinx/coroutines/JobNode;", "node", "addLastAtomic", "(Ljava/lang/Object;Lkotlinx/coroutines/NodeList;Lkotlinx/coroutines/JobNode;)Z", "", "rootCause", "", "exceptions", "", "addSuppressedExceptions", "(Ljava/lang/Throwable;Ljava/util/List;)V", "state", "", "mode", "afterCompletionInternal", "(Ljava/lang/Object;I)V", "child", "Lkotlinx/coroutines/ChildHandle;", "attachChild", "(Lkotlinx/coroutines/ChildJob;)Lkotlinx/coroutines/ChildHandle;", "awaitInternal$kotlinx_coroutines_core", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitInternal", "awaitSuspend", "cause", "cancel", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "(Ljava/util/concurrent/CancellationException;)V", "cancelCoroutine", "cancelImpl$kotlinx_coroutines_core", "(Ljava/lang/Object;)Z", "cancelImpl", "cancelInternal", "cancelMakeCompleting", "cancelParent", "childCancelled", "Lkotlinx/coroutines/Incomplete;", "update", "completeStateFinalization", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;I)V", "Lkotlinx/coroutines/JobSupport$Finishing;", "Lkotlinx/coroutines/ChildHandleNode;", "lastChild", "proposedUpdate", "continueCompleting", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "createCauseException", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "Lkotlinx/coroutines/JobCancellationException;", "createJobCancellationException", "()Lkotlinx/coroutines/JobCancellationException;", "firstChild", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/ChildHandleNode;", "getCancellationException", "()Ljava/util/concurrent/CancellationException;", "getChildJobCancellationCause", "getCompletedInternal$kotlinx_coroutines_core", "()Ljava/lang/Object;", "getCompletedInternal", "getCompletionExceptionOrNull", "()Ljava/lang/Throwable;", "getFinalRootCause", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/util/List;)Ljava/lang/Throwable;", "getOrPromoteCancellingList", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/NodeList;", "exception", "handleJobException", "handleOnCompletionException$kotlinx_coroutines_core", "(Ljava/lang/Throwable;)V", "handleOnCompletionException", "parent", "initParentJobInternal$kotlinx_coroutines_core", "(Lkotlinx/coroutines/Job;)V", "initParentJobInternal", "onCancelling", "invokeImmediately", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lkotlinx/coroutines/DisposableHandle;", "invokeOnCompletion", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "join", "joinInternal", "()Z", "joinSuspend", "block", "", "loopOnState", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Void;", "makeCancelling", "makeCompleting$kotlinx_coroutines_core", "makeCompleting", "makeCompletingOnce$kotlinx_coroutines_core", "(Ljava/lang/Object;I)Z", "makeCompletingOnce", "makeNode", "(Lkotlin/jvm/functions/Function1;Z)Lkotlinx/coroutines/JobNode;", "", "nameString$kotlinx_coroutines_core", "()Ljava/lang/String;", "nameString", "notifyCancelling", "(Lkotlinx/coroutines/NodeList;Ljava/lang/Throwable;)V", ExifInterface.d5, "notifyHandlers", "onCompletionInternal", "(Ljava/lang/Object;)V", "onStartInternal$kotlinx_coroutines_core", "()V", "onStartInternal", "parentJob", "parentCancelled", "(Lkotlinx/coroutines/ParentJob;)V", "Lkotlinx/coroutines/Empty;", "promoteEmptyToNodeList", "(Lkotlinx/coroutines/Empty;)V", "promoteSingleToNodeList", "(Lkotlinx/coroutines/JobNode;)V", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/coroutines/Continuation;", "registerSelectClause0", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "registerSelectClause1Internal$kotlinx_coroutines_core", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "registerSelectClause1Internal", "removeNode$kotlinx_coroutines_core", "removeNode", "selectAwaitCompletion$kotlinx_coroutines_core", "selectAwaitCompletion", com.google.android.exoplayer2.text.ttml.b.W, "startInternal", "(Ljava/lang/Object;)I", "stateString", "(Ljava/lang/Object;)Ljava/lang/String;", "toDebugString", "toString", "tryFinalizeFinishingState", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/lang/Object;I)Z", "tryFinalizeSimpleState", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;I)Z", "tryMakeCancelling", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Throwable;)Z", "tryMakeCompleting", "(Ljava/lang/Object;Ljava/lang/Object;I)I", "tryMakeCompletingSlowPath", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;I)I", "tryWaitForChild", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "nextChild", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/ChildHandleNode;", "notifyCompletion", "message", "toCancellationException", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlin/sequences/Sequence;", "getChildren", "()Lkotlin/sequences/Sequence;", "children", "getCompletionCause", "completionCause", "getCompletionCauseHandled", "completionCauseHandled", "getHandlesException$kotlinx_coroutines_core", "handlesException", "isActive", "isCancelled", "isCompleted", "isCompletedExceptionally", "isScopedCoroutine", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", CacheEntity.KEY, "getOnCancelComplete$kotlinx_coroutines_core", "onCancelComplete", "getOnJoin", "()Lkotlinx/coroutines/selects/SelectClause0;", "onJoin", "parentHandle", "Lkotlinx/coroutines/ChildHandle;", "getState$kotlinx_coroutines_core", "getExceptionOrNull", "exceptionOrNull", "isCancelling", "(Lkotlinx/coroutines/Incomplete;)Z", "AwaitContinuation", "ChildCompletion", "Finishing", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public class k2 implements d2, v, t2, kotlinx.coroutines.selects.c {
    private static final AtomicReferenceFieldUpdater o0 = AtomicReferenceFieldUpdater.newUpdater(k2.class, Object.class, "_state");
    private volatile Object _state;
    @JvmField
    @Nullable
    public volatile t parentHandle;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JobSupport.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> extends o<T> {
        private final k2 v0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Continuation<? super T> delegate, @NotNull k2 job) {
            super(delegate, 1);
            Intrinsics.checkParameterIsNotNull(delegate, "delegate");
            Intrinsics.checkParameterIsNotNull(job, "job");
            this.v0 = job;
        }

        @Override // kotlinx.coroutines.o
        @NotNull
        public Throwable a(@NotNull d2 parent) {
            Throwable th;
            Intrinsics.checkParameterIsNotNull(parent, "parent");
            Object q = this.v0.q();
            return (!(q instanceof c) || (th = ((c) q).rootCause) == null) ? q instanceof b0 ? ((b0) q).f9837a : parent.T() : th;
        }

        @Override // kotlinx.coroutines.o
        @NotNull
        protected String g() {
            return "AwaitContinuation";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JobSupport.kt */
    /* loaded from: classes2.dex */
    public static final class b extends j2<d2> {
        private final k2 s0;
        private final c t0;
        private final u u0;
        private final Object v0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull k2 parent, @NotNull c state, @NotNull u child, @Nullable Object obj) {
            super(child.s0);
            Intrinsics.checkParameterIsNotNull(parent, "parent");
            Intrinsics.checkParameterIsNotNull(state, "state");
            Intrinsics.checkParameterIsNotNull(child, "child");
            this.s0 = parent;
            this.t0 = state;
            this.u0 = child;
            this.v0 = obj;
        }

        @Override // kotlinx.coroutines.f0
        public void e(@Nullable Throwable th) {
            this.s0.a(this.t0, this.u0, this.v0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            e(th);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.internal.k
        @NotNull
        public String toString() {
            return "ChildCompletion[" + this.u0 + ", " + this.v0 + ']';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JobSupport.kt */
    /* loaded from: classes2.dex */
    public static final class c implements y1 {
        private volatile Object _exceptionsHolder;
        @JvmField
        public volatile boolean isCompleting;
        @NotNull
        private final p2 o0;
        @JvmField
        @Nullable
        public volatile Throwable rootCause;

        public c(@NotNull p2 list, boolean z, @Nullable Throwable th) {
            Intrinsics.checkParameterIsNotNull(list, "list");
            this.o0 = list;
            this.isCompleting = z;
            this.rootCause = th;
        }

        private final ArrayList<Throwable> d() {
            return new ArrayList<>(4);
        }

        public final boolean a() {
            return this.rootCause != null;
        }

        public final boolean b() {
            a0 a0Var;
            Object obj = this._exceptionsHolder;
            a0Var = l2.h;
            return obj == a0Var;
        }

        @Override // kotlinx.coroutines.y1
        @NotNull
        public p2 c() {
            return this.o0;
        }

        @Override // kotlinx.coroutines.y1
        public boolean isActive() {
            return this.rootCause == null;
        }

        @NotNull
        public String toString() {
            return "Finishing[cancelling=" + a() + ", completing=" + this.isCompleting + ", rootCause=" + this.rootCause + ", exceptions=" + this._exceptionsHolder + ", list=" + c() + ']';
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object] */
        /* JADX WARN: Unknown variable types count: 1 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void a(@org.jetbrains.annotations.NotNull java.lang.Throwable r3) {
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
                java.util.ArrayList r1 = r2.d()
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
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.k2.c.a(java.lang.Throwable):void");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
        /* JADX WARN: Unknown variable types count: 1 */
        @org.jetbrains.annotations.NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.util.List<java.lang.Throwable> b(@org.jetbrains.annotations.Nullable java.lang.Throwable r4) {
            /*
                r3 = this;
                java.lang.Object r0 = r3._exceptionsHolder
                if (r0 != 0) goto L_0x0009
                java.util.ArrayList r0 = r3.d()
                goto L_0x001c
            L_0x0009:
                boolean r1 = r0 instanceof java.lang.Throwable
                if (r1 == 0) goto L_0x0016
                java.util.ArrayList r1 = r3.d()
                r1.add(r0)
                r0 = r1
                goto L_0x001c
            L_0x0016:
                boolean r1 = r0 instanceof java.util.ArrayList
                if (r1 == 0) goto L_0x0038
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
                kotlinx.coroutines.internal.a0 r4 = kotlinx.coroutines.l2.f()
                r3._exceptionsHolder = r4
                return r0
            L_0x0038:
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r1 = "State is "
                r4.append(r1)
                r4.append(r0)
                java.lang.String r4 = r4.toString()
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.k2.c.b(java.lang.Throwable):java.util.List");
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    /* loaded from: classes2.dex */
    public static final class d extends k.c {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ k f10215d;
        final /* synthetic */ k2 e;
        final /* synthetic */ Object f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(k kVar, k kVar2, k2 k2Var, Object obj) {
            super(kVar2);
            this.f10215d = kVar;
            this.e = k2Var;
            this.f = obj;
        }

        @Nullable
        /* renamed from: a */
        public Object b(@NotNull k affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (this.e.q() == this.f) {
                return null;
            }
            return j.i();
        }
    }

    /* compiled from: JobSupport.kt */
    @DebugMetadata(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", i = {0, 0, 1, 1, 1, 1, 1, 1}, l = {897, 899}, m = "invokeSuspend", n = {"$this$sequence", "state", "$this$sequence", "state", "list", "this_$iv", "cur$iv", "it"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    /* loaded from: classes2.dex */
    static final class e extends RestrictedSuspendLambda implements Function2<SequenceScope<? super v>, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        private SequenceScope p$;

        e(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            e eVar = new e(completion);
            eVar.p$ = (SequenceScope) obj;
            return eVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super v> sequenceScope, Continuation<? super Unit> continuation) {
            return ((e) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007f -> B:29:0x009b). Please submit an issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0098 -> B:29:0x009b). Please submit an issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x003b
                if (r1 == r3) goto L_0x0032
                if (r1 != r2) goto L_0x002a
                java.lang.Object r1 = r10.L$5
                kotlinx.coroutines.u r1 = (kotlinx.coroutines.u) r1
                java.lang.Object r1 = r10.L$4
                kotlinx.coroutines.internal.k r1 = (kotlinx.coroutines.internal.k) r1
                java.lang.Object r4 = r10.L$3
                kotlinx.coroutines.p2 r4 = (kotlinx.coroutines.p2) r4
                java.lang.Object r5 = r10.L$2
                kotlinx.coroutines.p2 r5 = (kotlinx.coroutines.p2) r5
                java.lang.Object r6 = r10.L$1
                java.lang.Object r7 = r10.L$0
                kotlin.sequences.SequenceScope r7 = (kotlin.sequences.SequenceScope) r7
                kotlin.ResultKt.throwOnFailure(r11)
                r11 = r10
                goto L_0x009b
            L_0x002a:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L_0x0032:
                java.lang.Object r0 = r10.L$0
                kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
                kotlin.ResultKt.throwOnFailure(r11)
                goto L_0x00a8
            L_0x003b:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlin.sequences.SequenceScope r11 = r10.p$
                kotlinx.coroutines.k2 r1 = kotlinx.coroutines.k2.this
                java.lang.Object r1 = r1.q()
                boolean r4 = r1 instanceof kotlinx.coroutines.u
                if (r4 == 0) goto L_0x005c
                r2 = r1
                kotlinx.coroutines.u r2 = (kotlinx.coroutines.u) r2
                kotlinx.coroutines.v r2 = r2.s0
                r10.L$0 = r11
                r10.L$1 = r1
                r10.label = r3
                java.lang.Object r11 = r11.yield(r2, r10)
                if (r11 != r0) goto L_0x00a8
                return r0
            L_0x005c:
                boolean r4 = r1 instanceof kotlinx.coroutines.y1
                if (r4 == 0) goto L_0x00a8
                r4 = r1
                kotlinx.coroutines.y1 r4 = (kotlinx.coroutines.y1) r4
                kotlinx.coroutines.p2 r4 = r4.c()
                if (r4 == 0) goto L_0x00a8
                java.lang.Object r5 = r4.h()
                if (r5 == 0) goto L_0x00a0
                kotlinx.coroutines.internal.k r5 = (kotlinx.coroutines.internal.k) r5
                r7 = r11
                r6 = r1
                r1 = r5
                r11 = r10
                r5 = r4
            L_0x0076:
                boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                r8 = r8 ^ r3
                if (r8 == 0) goto L_0x00a8
                boolean r8 = r1 instanceof kotlinx.coroutines.u
                if (r8 == 0) goto L_0x009b
                r8 = r1
                kotlinx.coroutines.u r8 = (kotlinx.coroutines.u) r8
                kotlinx.coroutines.v r9 = r8.s0
                r11.L$0 = r7
                r11.L$1 = r6
                r11.L$2 = r5
                r11.L$3 = r4
                r11.L$4 = r1
                r11.L$5 = r8
                r11.label = r2
                java.lang.Object r8 = r7.yield(r9, r11)
                if (r8 != r0) goto L_0x009b
                return r0
            L_0x009b:
                kotlinx.coroutines.internal.k r1 = r1.i()
                goto L_0x0076
            L_0x00a0:
                kotlin.TypeCastException r11 = new kotlin.TypeCastException
            */
            //  java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
            /*
                r11.<init>(r0)
                throw r11
            L_0x00a8:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.k2.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public k2(boolean z) {
        this._state = z ? l2.j : l2.i;
    }

    private final Void d(Function1<Object, Unit> function1) {
        while (true) {
            function1.invoke(q());
        }
    }

    private final Throwable h(@Nullable Object obj) {
        if (!(obj instanceof b0)) {
            obj = null;
        }
        b0 b0Var = (b0) obj;
        if (b0Var != null) {
            return b0Var.f9837a;
        }
        return null;
    }

    private final int j(Object obj) {
        l1 l1Var;
        if (obj instanceof l1) {
            if (((l1) obj).isActive()) {
                return 0;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o0;
            l1Var = l2.j;
            if (!atomicReferenceFieldUpdater.compareAndSet(this, obj, l1Var)) {
                return -1;
            }
            u();
            return 1;
        } else if (!(obj instanceof x1)) {
            return 0;
        } else {
            if (!o0.compareAndSet(this, obj, ((x1) obj).c())) {
                return -1;
            }
            u();
            return 1;
        }
    }

    private final boolean k(Throwable th) {
        if (s()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        t tVar = this.parentHandle;
        return (tVar == null || tVar == r2.o0) ? z : tVar.c(th) || z;
    }

    private final JobCancellationException w() {
        return new JobCancellationException("Job was cancelled", null, this);
    }

    private final boolean x() {
        Object q;
        do {
            q = q();
            if (!(q instanceof y1)) {
                return false;
            }
        } while (j(q) < 0);
        return true;
    }

    @Override // kotlinx.coroutines.d2
    public final boolean Q() {
        return !(q() instanceof y1);
    }

    @Override // kotlinx.coroutines.d2
    @NotNull
    public final Sequence<d2> R() {
        Sequence<d2> sequence;
        sequence = SequencesKt__SequenceBuilderKt.sequence(new e(null));
        return sequence;
    }

    @Override // kotlinx.coroutines.d2
    @NotNull
    public final CancellationException T() {
        Object q = q();
        if (q instanceof c) {
            Throwable th = ((c) q).rootCause;
            if (th != null) {
                CancellationException a2 = a(th, t0.a(this) + " is cancelling");
                if (a2 != null) {
                    return a2;
                }
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (q instanceof y1) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (q instanceof b0) {
            return a(this, ((b0) q).f9837a, null, 1, null);
        } else {
            return new JobCancellationException(t0.a(this) + " has completed normally", null, this);
        }
    }

    @Override // kotlinx.coroutines.d2
    @NotNull
    public final kotlinx.coroutines.selects.c U() {
        return this;
    }

    @Nullable
    public final Throwable X() {
        Object q = q();
        if (!(q instanceof y1)) {
            return h(q);
        }
        throw new IllegalStateException("This job has not completed yet".toString());
    }

    @Override // kotlinx.coroutines.t2
    @NotNull
    public CancellationException Y() {
        Throwable th;
        Object q = q();
        CancellationException cancellationException = null;
        if (q instanceof c) {
            th = ((c) q).rootCause;
        } else if (q instanceof b0) {
            th = ((b0) q).f9837a;
        } else if (!(q instanceof y1)) {
            th = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + q).toString());
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        CancellationException cancellationException2 = cancellationException;
        if (cancellationException2 != null) {
            return cancellationException2;
        }
        return new JobCancellationException("Parent job is " + k(q), th, this);
    }

    protected void a(@Nullable Object obj, int i) {
    }

    public final void b(@Nullable d2 d2Var) {
        if (s0.a()) {
            if (!(this.parentHandle == null)) {
                throw new AssertionError();
            }
        }
        if (d2Var == null) {
            this.parentHandle = r2.o0;
            return;
        }
        d2Var.start();
        t a2 = d2Var.a((v) this);
        this.parentHandle = a2;
        if (Q()) {
            a2.b();
            this.parentHandle = r2.o0;
        }
    }

    public final boolean c(@Nullable Object obj) {
        if (!p() || !f(obj)) {
            return i(obj);
        }
        return true;
    }

    @Override // kotlinx.coroutines.d2, kotlinx.coroutines.channels.c0
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        a((CancellationException) null);
    }

    protected void e(@Nullable Object obj) {
    }

    public final boolean e(@Nullable Throwable th) {
        return c(th);
    }

    /* renamed from: f */
    public boolean a(@Nullable Throwable th) {
        return c(th) && o();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <R> R fold(R r, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
        Intrinsics.checkParameterIsNotNull(operation, "operation");
        return (R) d2.a.a(this, r, operation);
    }

    public boolean g(@NotNull Throwable cause) {
        Intrinsics.checkParameterIsNotNull(cause, "cause");
        if (cause instanceof CancellationException) {
            return true;
        }
        return c(cause) && o();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @Nullable
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.Key<E> key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return (E) d2.a.a(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public final CoroutineContext.Key<?> getKey() {
        return d2.y;
    }

    protected boolean h(@NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        return false;
    }

    public void i(@NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        throw exception;
    }

    @Override // kotlinx.coroutines.d2
    public boolean isActive() {
        Object q = q();
        return (q instanceof y1) && ((y1) q).isActive();
    }

    @Override // kotlinx.coroutines.d2
    public final boolean isCancelled() {
        Object q = q();
        return (q instanceof b0) || ((q instanceof c) && ((c) q).a());
    }

    protected void j(@Nullable Throwable th) {
    }

    @Nullable
    public final Object l() {
        Object q = q();
        if (!(!(q instanceof y1))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        } else if (!(q instanceof b0)) {
            return l2.b(q);
        } else {
            throw ((b0) q).f9837a;
        }
    }

    @Nullable
    protected final Throwable m() {
        Object q = q();
        if (q instanceof c) {
            Throwable th = ((c) q).rootCause;
            if (th != null) {
                return th;
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (q instanceof y1) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (q instanceof b0) {
            return ((b0) q).f9837a;
        } else {
            return null;
        }
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.Key<?> key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return d2.a.b(this, key);
    }

    protected final boolean n() {
        Object q = q();
        return (q instanceof b0) && ((b0) q).a();
    }

    public boolean o() {
        return true;
    }

    public boolean p() {
        return false;
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return d2.a.a(this, context);
    }

    @Nullable
    public final Object q() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof s)) {
                return obj;
            }
            ((s) obj).a(this);
        }
    }

    public final boolean r() {
        return q() instanceof b0;
    }

    protected boolean s() {
        return false;
    }

    @Override // kotlinx.coroutines.d2
    public final boolean start() {
        int j;
        do {
            j = j(q());
            if (j == 0) {
                return false;
            }
        } while (j != 1);
        return true;
    }

    @NotNull
    public String t() {
        return t0.a(this);
    }

    @NotNull
    public String toString() {
        return v() + '@' + t0.b(this);
    }

    public void u() {
    }

    @InternalCoroutinesApi
    @NotNull
    public final String v() {
        return t() + '{' + k(q()) + '}';
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0086, code lost:
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean i(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 0
            r1 = r0
        L_0x0002:
            java.lang.Object r2 = r7.q()
            boolean r3 = r2 instanceof kotlinx.coroutines.k2.c
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L_0x004b
            monitor-enter(r2)
            r3 = r2
            kotlinx.coroutines.k2$c r3 = (kotlinx.coroutines.k2.c) r3     // Catch: all -> 0x0048
            boolean r3 = r3.b()     // Catch: all -> 0x0048
            if (r3 == 0) goto L_0x0018
            monitor-exit(r2)
            return r4
        L_0x0018:
            r3 = r2
            kotlinx.coroutines.k2$c r3 = (kotlinx.coroutines.k2.c) r3     // Catch: all -> 0x0048
            boolean r3 = r3.a()     // Catch: all -> 0x0048
            if (r8 != 0) goto L_0x0023
            if (r3 != 0) goto L_0x0030
        L_0x0023:
            if (r1 == 0) goto L_0x0026
            goto L_0x002a
        L_0x0026:
            java.lang.Throwable r1 = r7.g(r8)     // Catch: all -> 0x0048
        L_0x002a:
            r8 = r2
            kotlinx.coroutines.k2$c r8 = (kotlinx.coroutines.k2.c) r8     // Catch: all -> 0x0048
            r8.a(r1)     // Catch: all -> 0x0048
        L_0x0030:
            r8 = r2
            kotlinx.coroutines.k2$c r8 = (kotlinx.coroutines.k2.c) r8     // Catch: all -> 0x0048
            java.lang.Throwable r8 = r8.rootCause     // Catch: all -> 0x0048
            r1 = r3 ^ 1
            if (r1 == 0) goto L_0x003a
            goto L_0x003b
        L_0x003a:
            r8 = r0
        L_0x003b:
            monitor-exit(r2)
            if (r8 == 0) goto L_0x0047
            kotlinx.coroutines.k2$c r2 = (kotlinx.coroutines.k2.c) r2
            kotlinx.coroutines.p2 r0 = r2.c()
            r7.a(r0, r8)
        L_0x0047:
            return r5
        L_0x0048:
            r8 = move-exception
            monitor-exit(r2)
            throw r8
        L_0x004b:
            boolean r3 = r2 instanceof kotlinx.coroutines.y1
            if (r3 == 0) goto L_0x00a2
            if (r1 == 0) goto L_0x0052
            goto L_0x0056
        L_0x0052:
            java.lang.Throwable r1 = r7.g(r8)
        L_0x0056:
            r3 = r2
            kotlinx.coroutines.y1 r3 = (kotlinx.coroutines.y1) r3
            boolean r6 = r3.isActive()
            if (r6 == 0) goto L_0x0066
            boolean r2 = r7.a(r3, r1)
            if (r2 == 0) goto L_0x0002
            return r5
        L_0x0066:
            kotlinx.coroutines.b0 r3 = new kotlinx.coroutines.b0
            r6 = 2
            r3.<init>(r1, r4, r6, r0)
            int r3 = r7.a(r2, r3, r4)
            if (r3 == 0) goto L_0x0087
            if (r3 == r5) goto L_0x0086
            if (r3 == r6) goto L_0x0086
            r2 = 3
            if (r3 != r2) goto L_0x007a
            goto L_0x0002
        L_0x007a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "unexpected result"
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L_0x0086:
            return r5
        L_0x0087:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = "Cannot happen in "
            r8.append(r0)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
        L_0x00a2:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.k2.i(java.lang.Object):boolean");
    }

    @Override // kotlinx.coroutines.d2
    @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    @NotNull
    public d2 a(@NotNull d2 other) {
        Intrinsics.checkParameterIsNotNull(other, "other");
        return d2.a.a((d2) this, other);
    }

    public final boolean d(@Nullable Object obj) {
        int a2;
        do {
            boolean z = false;
            a2 = a(q(), obj, 0);
            if (a2 != 0) {
                z = true;
                if (!(a2 == 1 || a2 == 2)) {
                }
            }
            return z;
        } while (a2 == 3);
        throw new IllegalStateException("unexpected result".toString());
    }

    @Nullable
    public final Object f(@NotNull Continuation<Object> continuation) {
        Object q;
        do {
            q = q();
            if (!(q instanceof y1)) {
                if (!(q instanceof b0)) {
                    return l2.b(q);
                }
                Throwable th = ((b0) q).f9837a;
                if (s0.d()) {
                    InlineMarker.mark(0);
                    if (!(continuation instanceof CoroutineStackFrame)) {
                        throw th;
                    }
                    throw z.b(th, (CoroutineStackFrame) continuation);
                }
                throw th;
            }
        } while (j(q) < 0);
        return g(continuation);
    }

    @Nullable
    final /* synthetic */ Object h(@NotNull Continuation<? super Unit> continuation) {
        Continuation intercepted;
        Object coroutine_suspended;
        intercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation);
        o oVar = new o(intercepted, 1);
        q.a(oVar, b((Function1<? super Throwable, Unit>) new y2(this, oVar)));
        Object e2 = oVar.e();
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (e2 == coroutine_suspended) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return e2;
    }

    private final boolean a(c cVar, Object obj, int i) {
        boolean a2;
        Throwable a3;
        boolean z = false;
        if (!(q() == cVar)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (!(!cVar.b())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (cVar.isCompleting) {
            b0 b0Var = (b0) (!(obj instanceof b0) ? null : obj);
            Throwable th = b0Var != null ? b0Var.f9837a : null;
            synchronized (cVar) {
                a2 = cVar.a();
                List<Throwable> b2 = cVar.b(th);
                a3 = a(cVar, b2);
                if (a3 != null) {
                    a(a3, b2);
                }
            }
            if (!(a3 == null || a3 == th)) {
                obj = new b0(a3, false, 2, null);
            }
            if (a3 != null) {
                if (k(a3) || h(a3)) {
                    z = true;
                }
                if (z) {
                    if (obj != null) {
                        ((b0) obj).b();
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                    }
                }
            }
            if (!a2) {
                j(a3);
            }
            e(obj);
            if (o0.compareAndSet(this, cVar, l2.a(obj))) {
                a((y1) cVar, obj, i);
                return true;
            }
            throw new IllegalArgumentException(("Unexpected state: " + this._state + ", expected: " + cVar + ", update: " + obj).toString());
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    private final Throwable g(Object obj) {
        if (obj != null ? obj instanceof Throwable : true) {
            return obj != null ? (Throwable) obj : w();
        }
        if (obj != null) {
            return ((t2) obj).Y();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    }

    private final int c(y1 y1Var, Object obj, int i) {
        p2 b2 = b(y1Var);
        if (b2 == null) {
            return 3;
        }
        Throwable th = null;
        c cVar = (c) (!(y1Var instanceof c) ? null : y1Var);
        if (cVar == null) {
            cVar = new c(b2, false, null);
        }
        synchronized (cVar) {
            if (cVar.isCompleting) {
                return 0;
            }
            cVar.isCompleting = true;
            if (cVar != y1Var && !o0.compareAndSet(this, y1Var, cVar)) {
                return 3;
            }
            if (!cVar.b()) {
                boolean a2 = cVar.a();
                b0 b0Var = (b0) (!(obj instanceof b0) ? null : obj);
                if (b0Var != null) {
                    cVar.a(b0Var.f9837a);
                }
                Throwable th2 = cVar.rootCause;
                if (!a2) {
                    th = th2;
                }
                Unit unit = Unit.INSTANCE;
                if (th != null) {
                    a(b2, th);
                }
                u a3 = a(y1Var);
                if (a3 == null || !b(cVar, a3, obj)) {
                    return a(cVar, obj, i) ? 1 : 3;
                }
                return 2;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    @Nullable
    final /* synthetic */ Object g(@NotNull Continuation<Object> continuation) {
        Continuation intercepted;
        Object coroutine_suspended;
        intercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation);
        a aVar = new a(intercepted, this);
        q.a(aVar, b((Function1<? super Throwable, Unit>) new w2(this, aVar)));
        Object e2 = aVar.e();
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (e2 == coroutine_suspended) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return e2;
    }

    private final String k(Object obj) {
        if (!(obj instanceof c)) {
            return obj instanceof y1 ? ((y1) obj).isActive() ? "Active" : "New" : obj instanceof b0 ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        return cVar.a() ? "Cancelling" : cVar.isCompleting ? "Completing" : "Active";
    }

    private final boolean b(y1 y1Var, Object obj, int i) {
        if (s0.a()) {
            if (!((y1Var instanceof l1) || (y1Var instanceof j2))) {
                throw new AssertionError();
            }
        }
        if (s0.a() && !(!(obj instanceof b0))) {
            throw new AssertionError();
        } else if (!o0.compareAndSet(this, y1Var, l2.a(obj))) {
            return false;
        } else {
            j((Throwable) null);
            e(obj);
            a(y1Var, obj, i);
            return true;
        }
    }

    private final boolean f(Object obj) {
        int a2;
        do {
            Object q = q();
            if (!(q instanceof y1) || (((q instanceof c) && ((c) q).isCompleting) || (a2 = a(q, new b0(g(obj), false, 2, null), 0)) == 0)) {
                return false;
            }
            if (a2 == 1 || a2 == 2) {
                return true;
            }
        } while (a2 == 3);
        throw new IllegalStateException("unexpected result".toString());
    }

    @Override // kotlinx.coroutines.d2
    @NotNull
    public final i1 b(@NotNull Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        return a(false, true, handler);
    }

    private final void b(j2<?> j2Var) {
        j2Var.b(new p2());
        o0.compareAndSet(this, j2Var, j2Var.i());
    }

    private final p2 b(y1 y1Var) {
        p2 c2 = y1Var.c();
        if (c2 != null) {
            return c2;
        }
        if (y1Var instanceof l1) {
            return new p2();
        }
        if (y1Var instanceof j2) {
            b((j2) y1Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + y1Var).toString());
    }

    private final boolean c(@NotNull y1 y1Var) {
        return (y1Var instanceof c) && ((c) y1Var).a();
    }

    public final <T, R> void c(@NotNull f<? super R> select, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        Intrinsics.checkParameterIsNotNull(block, "block");
        Object q = q();
        if (q instanceof b0) {
            select.d(((b0) q).f9837a);
        } else {
            kotlinx.coroutines.u3.a.a(block, l2.b(q), select.f());
        }
    }

    private final boolean b(c cVar, u uVar, Object obj) {
        while (d2.a.a(uVar.s0, false, false, new b(this, cVar, uVar, obj), 1, null) == r2.o0) {
            uVar = a((k) uVar);
            if (uVar == null) {
                return false;
            }
        }
        return true;
    }

    private final Throwable a(c cVar, List<? extends Throwable> list) {
        Object obj;
        if (!list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (!(((Throwable) obj) instanceof CancellationException)) {
                    break;
                }
            }
            Throwable th = (Throwable) obj;
            return th != null ? th : (Throwable) list.get(0);
        } else if (cVar.a()) {
            return w();
        } else {
            return null;
        }
    }

    private final /* synthetic */ <T extends j2<?>> void c(p2 p2Var, Throwable th) {
        Object h = p2Var.h();
        if (h != null) {
            CompletionHandlerException completionHandlerException = null;
            for (k kVar = (k) h; !Intrinsics.areEqual(kVar, p2Var); kVar = kVar.i()) {
                Intrinsics.reifiedOperationMarker(3, ExifInterface.d5);
                if (kVar instanceof k) {
                    j2 j2Var = (j2) kVar;
                    try {
                        j2Var.e(th);
                    } catch (Throwable th2) {
                        if (completionHandlerException != null) {
                            ExceptionsKt__ExceptionsKt.addSuppressed(completionHandlerException, th2);
                            if (completionHandlerException != null) {
                            }
                        }
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + j2Var + " for " + this, th2);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
            if (completionHandlerException != null) {
                i((Throwable) completionHandlerException);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    private final void b(@NotNull p2 p2Var, Throwable th) {
        Object h = p2Var.h();
        if (h != null) {
            CompletionHandlerException completionHandlerException = null;
            for (k kVar = (k) h; !Intrinsics.areEqual(kVar, p2Var); kVar = kVar.i()) {
                if (kVar instanceof j2) {
                    j2 j2Var = (j2) kVar;
                    try {
                        j2Var.e(th);
                    } catch (Throwable th2) {
                        if (completionHandlerException != null) {
                            ExceptionsKt__ExceptionsKt.addSuppressed(completionHandlerException, th2);
                            if (completionHandlerException != null) {
                            }
                        }
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + j2Var + " for " + this, th2);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
            if (completionHandlerException != null) {
                i((Throwable) completionHandlerException);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    private final void a(Throwable th, List<? extends Throwable> list) {
        if (list.size() > 1) {
            Set a2 = kotlinx.coroutines.internal.e.a(list.size());
            Throwable d2 = z.d(th);
            for (Throwable th2 : list) {
                Throwable d3 = z.d(th2);
                if (d3 != th && d3 != d2 && !(d3 instanceof CancellationException) && a2.add(d3)) {
                    ExceptionsKt__ExceptionsKt.addSuppressed(th, d3);
                }
            }
        }
    }

    private final void a(y1 y1Var, Object obj, int i) {
        t tVar = this.parentHandle;
        if (tVar != null) {
            tVar.b();
            this.parentHandle = r2.o0;
        }
        Throwable th = null;
        b0 b0Var = (b0) (!(obj instanceof b0) ? null : obj);
        if (b0Var != null) {
            th = b0Var.f9837a;
        }
        if (y1Var instanceof j2) {
            try {
                ((j2) y1Var).e(th);
            } catch (Throwable th2) {
                i((Throwable) new CompletionHandlerException("Exception in completion handler " + y1Var + " for " + this, th2));
            }
        } else {
            p2 c2 = y1Var.c();
            if (c2 != null) {
                b(c2, th);
            }
        }
        a(obj, i);
    }

    public final boolean b(@Nullable Object obj, int i) {
        int a2;
        do {
            a2 = a(q(), obj, i);
            if (a2 == 0) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, h(obj));
            } else if (a2 == 1) {
                return true;
            } else {
                if (a2 == 2) {
                    return false;
                }
            }
        } while (a2 == 3);
        throw new IllegalStateException("unexpected result".toString());
    }

    public final <T, R> void b(@NotNull f<? super R> select, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> block) {
        Object q;
        Intrinsics.checkParameterIsNotNull(select, "select");
        Intrinsics.checkParameterIsNotNull(block, "block");
        do {
            q = q();
            if (!select.e()) {
                if (!(q instanceof y1)) {
                    if (!select.b(null)) {
                        return;
                    }
                    if (q instanceof b0) {
                        select.d(((b0) q).f9837a);
                        return;
                    } else {
                        kotlinx.coroutines.u3.b.b(block, l2.b(q), select.f());
                        return;
                    }
                }
            } else {
                return;
            }
        } while (j(q) != 0);
        select.a(b((Function1<? super Throwable, Unit>) new c3(this, select, block)));
    }

    private final void a(p2 p2Var, Throwable th) {
        j(th);
        Object h = p2Var.h();
        if (h != null) {
            CompletionHandlerException completionHandlerException = null;
            for (k kVar = (k) h; !Intrinsics.areEqual(kVar, p2Var); kVar = kVar.i()) {
                if (kVar instanceof e2) {
                    j2 j2Var = (j2) kVar;
                    try {
                        j2Var.e(th);
                    } catch (Throwable th2) {
                        if (completionHandlerException != null) {
                            ExceptionsKt__ExceptionsKt.addSuppressed(completionHandlerException, th2);
                            if (completionHandlerException != null) {
                            }
                        }
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + j2Var + " for " + this, th2);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
            if (completionHandlerException != null) {
                i((Throwable) completionHandlerException);
            }
            k(th);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    public static /* synthetic */ CancellationException a(k2 k2Var, Throwable th, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = null;
            }
            return k2Var.a(th, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
    }

    @NotNull
    protected final CancellationException a(@NotNull Throwable toCancellationException, @Nullable String str) {
        Intrinsics.checkParameterIsNotNull(toCancellationException, "$this$toCancellationException");
        CancellationException cancellationException = (CancellationException) (!(toCancellationException instanceof CancellationException) ? null : toCancellationException);
        if (cancellationException == null) {
            if (str == null) {
                str = t0.a(toCancellationException) + " was cancelled";
            }
            cancellationException = new JobCancellationException(str, toCancellationException, this);
        }
        return cancellationException;
    }

    private final j2<?> a(Function1<? super Throwable, Unit> function1, boolean z) {
        boolean z2 = true;
        e2 e2Var = null;
        if (z) {
            if (function1 instanceof e2) {
                e2Var = function1;
            }
            e2 e2Var2 = e2Var;
            if (e2Var2 != null) {
                if (e2Var2.r0 != this) {
                    z2 = false;
                }
                if (!z2) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                } else if (e2Var2 != null) {
                    return e2Var2;
                }
            }
            return new b2(this, function1);
        }
        if (function1 instanceof j2) {
            e2Var = function1;
        }
        j2<?> j2Var = e2Var;
        if (j2Var != null) {
            if (j2Var.r0 != this || (j2Var instanceof e2)) {
                z2 = false;
            }
            if (!z2) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            } else if (j2Var != null) {
                return j2Var;
            }
        }
        return new c2(this, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlinx.coroutines.x1] */
    private final void a(l1 l1Var) {
        p2 p2Var = new p2();
        p2 p2Var2 = p2Var;
        if (!l1Var.isActive()) {
            p2Var2 = new x1(p2Var);
        }
        o0.compareAndSet(this, l1Var, p2Var2);
    }

    @Override // kotlinx.coroutines.d2
    @Nullable
    public final Object a(@NotNull Continuation<? super Unit> continuation) {
        if (x()) {
            return h(continuation);
        }
        t3.a(continuation.getContext());
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.d2, kotlinx.coroutines.channels.i
    public void a(@Nullable CancellationException cancellationException) {
        a((Throwable) cancellationException);
    }

    @Override // kotlinx.coroutines.v
    public final void a(@NotNull t2 parentJob) {
        Intrinsics.checkParameterIsNotNull(parentJob, "parentJob");
        c(parentJob);
    }

    private final boolean a(y1 y1Var, Throwable th) {
        if (s0.a() && !(!(y1Var instanceof c))) {
            throw new AssertionError();
        } else if (!s0.a() || y1Var.isActive()) {
            p2 b2 = b(y1Var);
            if (b2 == null) {
                return false;
            }
            if (!o0.compareAndSet(this, y1Var, new c(b2, false, th))) {
                return false;
            }
            a(b2, th);
            return true;
        } else {
            throw new AssertionError();
        }
    }

    private final int a(Object obj, Object obj2, int i) {
        if (!(obj instanceof y1)) {
            return 0;
        }
        if (((obj instanceof l1) || (obj instanceof j2)) && !(obj instanceof u) && !(obj2 instanceof b0)) {
            return !b((y1) obj, obj2, i) ? 3 : 1;
        }
        return c((y1) obj, obj2, i);
    }

    private final u a(y1 y1Var) {
        u uVar = (u) (!(y1Var instanceof u) ? null : y1Var);
        if (uVar != null) {
            return uVar;
        }
        p2 c2 = y1Var.c();
        if (c2 != null) {
            return a((k) c2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(c cVar, u uVar, Object obj) {
        if (q() == cVar) {
            u a2 = a((k) uVar);
            if ((a2 == null || !b(cVar, a2, obj)) && a(cVar, obj, 0)) {
            }
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private final u a(@NotNull k kVar) {
        while (kVar.n()) {
            kVar = kVar.k();
        }
        while (true) {
            kVar = kVar.i();
            if (!kVar.n()) {
                if (kVar instanceof u) {
                    return (u) kVar;
                }
                if (kVar instanceof p2) {
                    return null;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.d2
    @NotNull
    public final t a(@NotNull v child) {
        Intrinsics.checkParameterIsNotNull(child, "child");
        i1 a2 = d2.a.a(this, true, false, new u(this, child), 2, null);
        if (a2 != null) {
            return (t) a2;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
    }

    @Override // kotlinx.coroutines.d2
    @NotNull
    public final i1 a(boolean z, boolean z2, @NotNull Function1<? super Throwable, Unit> handler) {
        Throwable th;
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        Throwable th2 = null;
        j2<?> j2Var = null;
        while (true) {
            Object q = q();
            if (q instanceof l1) {
                l1 l1Var = (l1) q;
                if (l1Var.isActive()) {
                    if (j2Var == null) {
                        j2Var = a(handler, z);
                    }
                    if (o0.compareAndSet(this, q, j2Var)) {
                        return j2Var;
                    }
                } else {
                    a(l1Var);
                }
            } else if (q instanceof y1) {
                p2 c2 = ((y1) q).c();
                if (c2 != null) {
                    i1 i1Var = r2.o0;
                    if (!z || !(q instanceof c)) {
                        th = null;
                    } else {
                        synchronized (q) {
                            th = ((c) q).rootCause;
                            if (th == null || ((handler instanceof u) && !((c) q).isCompleting)) {
                                if (j2Var == null) {
                                    j2Var = a(handler, z);
                                }
                                if (a(q, c2, j2Var)) {
                                    if (th == null) {
                                        return j2Var;
                                    }
                                    i1Var = j2Var;
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                    if (th != null) {
                        if (z2) {
                            handler.invoke(th);
                        }
                        return i1Var;
                    }
                    if (j2Var == null) {
                        j2Var = a(handler, z);
                    }
                    if (a(q, c2, j2Var)) {
                        return j2Var;
                    }
                } else if (q != null) {
                    b((j2) q);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.JobNode<*>");
                }
            } else {
                if (z2) {
                    if (!(q instanceof b0)) {
                        q = null;
                    }
                    b0 b0Var = (b0) q;
                    if (b0Var != null) {
                        th2 = b0Var.f9837a;
                    }
                    handler.invoke(th2);
                }
                return r2.o0;
            }
        }
    }

    private final boolean a(Object obj, p2 p2Var, j2<?> j2Var) {
        int a2;
        d dVar = new d(j2Var, j2Var, this, obj);
        do {
            Object j = p2Var.j();
            if (j != null) {
                a2 = ((k) j).a((k) j2Var, (k) p2Var, (k.c) dVar);
                if (a2 == 1) {
                    return true;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (a2 != 2);
        return false;
    }

    @Override // kotlinx.coroutines.selects.c
    public final <R> void a(@NotNull f<? super R> select, @NotNull Function1<? super Continuation<? super R>, ? extends Object> block) {
        Object q;
        Intrinsics.checkParameterIsNotNull(select, "select");
        Intrinsics.checkParameterIsNotNull(block, "block");
        do {
            q = q();
            if (!select.e()) {
                if (!(q instanceof y1)) {
                    if (select.b(null)) {
                        kotlinx.coroutines.u3.b.b(block, select.f());
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        } while (j(q) != 0);
        select.a(b((Function1<? super Throwable, Unit>) new d3(this, select, block)));
    }

    public final void a(@NotNull j2<?> node) {
        Object q;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        l1 l1Var;
        Intrinsics.checkParameterIsNotNull(node, "node");
        do {
            q = q();
            if (q instanceof j2) {
                if (q == node) {
                    atomicReferenceFieldUpdater = o0;
                    l1Var = l2.j;
                } else {
                    return;
                }
            } else if ((q instanceof y1) && ((y1) q).c() != null) {
                node.o();
                return;
            } else {
                return;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, q, l1Var));
    }
}
